package com.atakmap.android.natoorganizationplugin.controllers;

import android.view.View;
import android.widget.Button;

import com.atakmap.android.natoorganizationplugin.NatoOrganizationPlugin;
import com.atakmap.android.natoorganizationplugin.R;

/**
 * Controller class to manage the business logic for the main plugin view.
 */
public class MainLayoutController {

    private final NatoOrganizationPlugin plugin;
    private final View view;

    private Button testButton;

    /**
     * Constructor for the controller.
     * @param plugin The context of the plugin.
     * @param view The root view that this controller will manage. This view
     *                   is expected to contain the child views (e.g., buttons, text)
     *                   that the controller interacts with.
     */
    public MainLayoutController(NatoOrganizationPlugin plugin, View view) {
        this.plugin = plugin;
        this.view = view;

        initializeView();
    }

    private void initializeView() {
        // Find the views from the inflated layout using their IDs
        testButton = view.findViewById(R.id.test_controller_button);

        // Set up the listener for the button
        testButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onTestButtonPressed();
            }
        });
    }

    /**
     * Handles the logic when the test button is pressed.
     */
    private void onTestButtonPressed() {
        plugin.showSecondLayout();
    }

    /**
     * Optional: A method to clean up resources if needed when the view is destroyed.
     */
    public void dispose() {
        // Clean up listeners or other resources here if necessary
        if (testButton != null) {
            testButton.setOnClickListener(null);
        }
    }
}
