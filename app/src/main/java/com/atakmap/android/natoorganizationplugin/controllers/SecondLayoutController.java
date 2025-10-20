package com.atakmap.android.natoorganizationplugin.controllers;

import android.view.View;
import android.widget.Button;

import com.atakmap.android.natoorganizationplugin.NatoOrganizationPlugin;
import com.atakmap.android.natoorganizationplugin.R;

/**
 * Controller class to manage the business logic for the second plugin view.
 */
public class SecondLayoutController {

    private final NatoOrganizationPlugin plugin;
    private final View view;
    private Button backButton;

    public SecondLayoutController(NatoOrganizationPlugin plugin, View view) {
        this.plugin = plugin;
        this.view = view;

        initializeView();
    }

    private void initializeView() {
        // Find the back button and set its click listener
        backButton = view.findViewById(R.id.back_to_main_button);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Call the method in the main plugin class to show the first layout
                plugin.showMainLayout();
            }
        });
    }

    public void dispose() {
        if (backButton != null) {
            backButton.setOnClickListener(null);
        }
    }
}
