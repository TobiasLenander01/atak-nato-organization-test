package com.atakmap.android.natoorganizationplugin.controllers;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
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

        Button buttonBack = view.findViewById(R.id.button_back);
        buttonBack.setOnClickListener(v -> plugin.showMainLayout());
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
        if (selectedRankId == -1) {
            Toast.makeText(plugin.getPluginContext(), "Please select a rank", Toast.LENGTH_SHORT).show();
            return;
        }
        RadioButton radioButtonRank = view.findViewById(selectedRankId);
        String rankString = radioButtonRank.getText().toString();
        Rank rank = Rank.valueOf(rankString);
        RadioGroup radioGroupUnit = view.findViewById(R.id.radioGroup_unit);
        int selectedUnitId = radioGroupUnit.getCheckedRadioButtonId();
        if (selectedUnitId == -1) {
            Toast.makeText(plugin.getPluginContext(), "Please select a unit", Toast.LENGTH_SHORT).show();
            return;
        }
        RadioButton radioButtonUnit = view.findViewById(selectedUnitId);
        Unit unit = organizationManager.findUnit((java.util.UUID) radioButtonUnit.getTag());
        if (name.isEmpty() || unit == null) {
            Toast.makeText(plugin.getPluginContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }
        Person person = new Person(name, rank, unit);
        organizationManager.addPersonToUnit(person, unit);
        plugin.showMainLayout("Person added successfully");
    }
}
