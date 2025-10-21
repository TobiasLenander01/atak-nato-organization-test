package com.atakmap.android.natoorganizationplugin.controllers;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;


import com.atakmap.android.natoorganizationplugin.NatoOrganizationPlugin;
import com.atakmap.android.natoorganizationplugin.R;
import com.atakmap.android.natoorganizationplugin.models.Unit;


public class UnitDetailsController {

    private final NatoOrganizationPlugin plugin;
    private final View rootView;

    private Button backButton;

    private final ImageView unitSymbolImageView;
    private final TextView unitNameTextView;
    private final TextView higherFormationTextView;
    private final TextView roleTextView;

    public UnitDetailsController(NatoOrganizationPlugin plugin, View view) {
        this.plugin = plugin;
        this.rootView = view;

        unitSymbolImageView = rootView.findViewById(R.id.unitSymbolImageView);
        unitNameTextView = rootView.findViewById(R.id.unitNameTextView);
        higherFormationTextView = rootView.findViewById(R.id.higherFormationTextView);
        roleTextView = rootView.findViewById(R.id.roleTextView);

        initializeView();
    }

    private void initializeView(){
        // Find the back button and set its click listener
        backButton = rootView.findViewById(R.id.button_unit_details_back);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Call the method in the main plugin class to show the first layout
                plugin.showMainLayout();
            }
        });


    }

    public View getRootView() {
        return rootView;
    }

    public void setUnitData(Unit data) {
        if (data == null) {
            clearFields();
            return;
        }

        unitNameTextView.setText(data.getName());
        if (data.getParent() != null) {
            higherFormationTextView.setText(((Unit) data.getParent()).getName());
        } else {
            higherFormationTextView.setText("");
        }
        if (data.getUnitType() != null) {
            roleTextView.setText(data.getUnitType().toString());
        } else {
            roleTextView.setText("");
        }

        // We will set a default icon for now
        unitSymbolImageView.setImageResource(android.R.drawable.ic_menu_gallery);
    }

    public void clearFields() {
        unitNameTextView.setText("");
        higherFormationTextView.setText("");
        roleTextView.setText("");
        unitSymbolImageView.setImageResource(android.R.drawable.ic_menu_gallery);
    }
}
