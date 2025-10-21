package com.atakmap.android.natoorganizationplugin.controllers;

import static com.atakmap.android.natoorganizationplugin.NatoOrganizationPlugin.ORGANIZATION_MANAGER;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import com.atakmap.android.natoorganizationplugin.NatoOrganizationPlugin;
import com.atakmap.android.natoorganizationplugin.R;
import com.atakmap.android.natoorganizationplugin.enums.UnitType;
import com.atakmap.android.natoorganizationplugin.models.Unit;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import de.blox.treeview.TreeNode;

public class NewUnitLayoutController {
    private final NatoOrganizationPlugin plugin;
    private final View view;

    // CONTROLS
    private EditText editUnitName;
    private RadioGroup radioGroupUnitType;
    private RadioGroup radioGroupParentUnit;
    private Button buttonBack;
    private Button buttonCreateUnit;

    // DATA
    private List<Unit> allUnits;

    public NewUnitLayoutController(NatoOrganizationPlugin plugin, View view) {
        this.plugin = plugin;
        this.view = view;

        initializeView();
    }

    private void initializeView() {
        // Get controls from layout
        editUnitName = view.findViewById(R.id.edit_unit_name);
        radioGroupUnitType = view.findViewById(R.id.radio_group_unit_type);
        radioGroupParentUnit = view.findViewById(R.id.radio_group_parent_unit);
        buttonBack = view.findViewById(R.id.button_back);
        buttonCreateUnit = view.findViewById(R.id.button_create_unit);

        setupRadioGroups();
        setupButtons();
    }

    private void setupRadioGroups() {
        // Setup Unit Type Radio Buttons
        UnitType[] unitTypes = UnitType.values();
        for (int i = 0; i < unitTypes.length; i++) {
            RadioButton radioButton = new RadioButton(plugin.getPluginContext());
            radioButton.setText(unitTypes[i].toString());
            radioButton.setId(View.generateViewId());
            radioButton.setTag(unitTypes[i]);
            radioGroupUnitType.addView(radioButton);
            
            // Select first option by default
            if (i == 0) {
                radioButton.setChecked(true);
            }
        }

        // Setup Parent Unit Radio Buttons
        allUnits = getAllUnits();
        
        // Add "None (Root Unit)" option
        RadioButton noneButton = new RadioButton(plugin.getPluginContext());
        noneButton.setText("None (Root Unit)");
        noneButton.setId(View.generateViewId());
        noneButton.setTag(null);
        radioGroupParentUnit.addView(noneButton);
        
        // Add radio button for each existing unit
        for (Unit unit : allUnits) {
            RadioButton radioButton = new RadioButton(plugin.getPluginContext());
            radioButton.setText(unit.getName());
            radioButton.setId(View.generateViewId());
            radioButton.setTag(unit);
            radioGroupParentUnit.addView(radioButton);
        }
        
        // Select "None" by default
        if (radioGroupParentUnit.getChildCount() > 0) {
            noneButton.setChecked(true);
        }
    }

    private void setupButtons() {
        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                plugin.showMainLayout();
            }
        });

        buttonCreateUnit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                createUnit();
            }
        });
    }

    private void createUnit() {
        // Get input values
        String unitName = editUnitName.getText().toString().trim();
        
        // Get selected unit type
        int selectedUnitTypeId = radioGroupUnitType.getCheckedRadioButtonId();
        UnitType unitType = null;
        if (selectedUnitTypeId != -1) {
            RadioButton selectedUnitTypeButton = view.findViewById(selectedUnitTypeId);
            unitType = (UnitType) selectedUnitTypeButton.getTag();
        }
        
        // Get selected parent unit
        int selectedParentId = radioGroupParentUnit.getCheckedRadioButtonId();
        Unit parentUnit = null;
        if (selectedParentId != -1) {
            RadioButton selectedParentButton = view.findViewById(selectedParentId);
            parentUnit = (Unit) selectedParentButton.getTag();
        }

        // Validate input
        if (unitName.isEmpty()) {
            Toast.makeText(plugin.getPluginContext(), "Please enter a unit name", Toast.LENGTH_SHORT).show();
            return;
        }

        if (unitType == null) {
            Toast.makeText(plugin.getPluginContext(), "Please select a unit type", Toast.LENGTH_SHORT).show();
            return;
        }

        // Create new unit
        Unit newUnit = new Unit(unitName, unitType);

        // Add unit to organization manager
        if (parentUnit != null) {
            ORGANIZATION_MANAGER.addUnitToParent(newUnit, parentUnit);
        } else {
            // If no parent is selected, add as root unit
            ORGANIZATION_MANAGER.addUnit(newUnit);
        }

        // Show success message
        Toast.makeText(plugin.getPluginContext(), "Unit created successfully", Toast.LENGTH_SHORT).show();

        // Navigate back to main layout
        plugin.showMainLayout();
    }

    private List<Unit> getAllUnits() {
        List<Unit> units = new ArrayList<>();
        
        Unit rootUnit = ORGANIZATION_MANAGER.getRootUnit();
        if (rootUnit == null) {
            return units;
        }

        // Use BFS to collect all units
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(rootUnit);

        while (!queue.isEmpty()) {
            Unit unit = (Unit) queue.poll();
            units.add(unit);
            queue.addAll(unit.getChildren());
        }

        return units;
    }
}
