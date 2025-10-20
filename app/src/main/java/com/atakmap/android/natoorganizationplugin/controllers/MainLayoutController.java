package com.atakmap.android.natoorganizationplugin.controllers;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.atakmap.android.natoorganizationplugin.R;

/**
 * Controller class to manage the business logic for the main plugin view.
 */
public class MainLayoutController {

    private final Context pluginContext;
    private final View pluginView;

    private Button testButton;
    private TextView messageTextView;

    /**
     * Constructor for the controller.
     * @param pluginContext The context of the plugin.
     * @param pluginView The root view that this controller will manage. This view
     *                   is expected to contain the child views (e.g., buttons, text)
     *                   that the controller interacts with.
     */
    public MainLayoutController(Context pluginContext, View pluginView) {
        this.pluginContext = pluginContext;
        this.pluginView = pluginView;

        initializeView();
    }

    private void initializeView() {
        // Find the views from the inflated layout using their IDs
        testButton = pluginView.findViewById(R.id.test_controller_button);
        messageTextView = pluginView.findViewById(R.id.test_message_textview);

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
        String testMessage = "Controller test successful!";
        messageTextView.setText(testMessage);
        Toast.makeText(pluginContext, testMessage, Toast.LENGTH_SHORT).show();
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
