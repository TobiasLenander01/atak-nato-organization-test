package com.atakmap.android.natoorganizationplugin.controllers;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import com.atakmap.android.natoorganizationplugin.NatoOrganizationPlugin;
import com.atakmap.android.natoorganizationplugin.R;
import com.atakmap.android.natoorganizationplugin.enums.Rank;
import com.atakmap.android.natoorganizationplugin.models.OrganizationManager;
import com.atakmap.android.natoorganizationplugin.models.Person;
import com.atakmap.android.natoorganizationplugin.models.Unit;

import java.util.ArrayList;

public class NewPersonLayoutController {
    private final NatoOrganizationPlugin plugin;
    private final View view;
    private final OrganizationManager organizationManager;

    public NewPersonLayoutController(NatoOrganizationPlugin plugin, View view) {
        this.plugin = plugin;
        this.view = view;
        this.organizationManager = plugin.getOrganizationManager();

        setupRankRadioButtons();
        setupUnitRadioButtons();

        Button buttonAddPerson = view.findViewById(R.id.button_add_person);
        buttonAddPerson.setOnClickListener(v -> addPerson());

        updatePersonnelList();
    }

    private void setupRankRadioButtons() {
        RadioGroup radioGroupRank = view.findViewById(R.id.radioGroup_rank);

        for (Rank rank : Rank.values()) {
            RadioButton radioButton = new RadioButton(plugin.getPluginContext());
            radioButton.setText(rank.name());
            radioGroupRank.addView(radioButton);
        }
    }

    private void setupUnitRadioButtons() {
        RadioGroup radioGroupUnit = view.findViewById(R.id.radioGroup_unit);
        ArrayList<Unit> units = organizationManager.getAllUnits();

        for (Unit unit : units) {
            RadioButton radioButton = new RadioButton(plugin.getPluginContext());
            radioButton.setText(unit.getName());
            radioButton.setTag(unit.getUuid());
            radioGroupUnit.addView(radioButton);
        }
    }

    private void addPerson() {
        EditText editTextName = view.findViewById(R.id.editText_name);
        String name = editTextName.getText().toString();

        RadioGroup radioGroupRank = view.findViewById(R.id.radioGroup_rank);
        int selectedRankId = radioGroupRank.getCheckedRadioButtonId();
        RadioButton radioButtonRank = view.findViewById(selectedRankId);
        String rankString = radioButtonRank.getText().toString();
        Rank rank = Rank.valueOf(rankString);

        RadioGroup radioGroupUnit = view.findViewById(R.id.radioGroup_unit);
        int selectedUnitId = radioGroupUnit.getCheckedRadioButtonId();
        RadioButton radioButtonUnit = view.findViewById(selectedUnitId);
        Unit unit = organizationManager.findUnit((java.util.UUID) radioButtonUnit.getTag());

        Person person = new Person(name, rank, unit);
        organizationManager.addPersonToUnit(person, unit);

        updatePersonnelList();
    }

    private void updatePersonnelList() {
        LinearLayout linearLayoutPersons = view.findViewById(R.id.linearLayout_persons);
        linearLayoutPersons.removeAllViews();
        ArrayList<Unit> allUnits = organizationManager.getAllUnits();
        ArrayList<Person> personnel = new ArrayList<>();
        for (Unit unit : allUnits) {
            personnel.addAll(unit.getPersonnel());
        }

        for (Person person : personnel) {
            TextView personTextView = new TextView(plugin.getPluginContext());
            String unitName = person.getUnit() != null ? person.getUnit().getName() : "No Unit";
            personTextView.setText(person.getName() + " (" + person.getRank().name() + ") - " + unitName);
            linearLayoutPersons.addView(personTextView);
        }
    }
}
