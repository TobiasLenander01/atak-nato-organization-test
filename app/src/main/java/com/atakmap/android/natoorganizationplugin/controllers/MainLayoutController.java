package com.atakmap.android.natoorganizationplugin.controllers;

import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;

import com.atakmap.android.natoorganizationplugin.NatoOrganizationPlugin;
import com.atakmap.android.natoorganizationplugin.R;
import com.atakmap.android.natoorganizationplugin.enums.UnitType;
import com.atakmap.android.natoorganizationplugin.models.Unit;
import com.atakmap.android.natoorganizationplugin.tree.ViewHolder;

import de.blox.treeview.BaseTreeAdapter;
import de.blox.treeview.TreeNode;
import de.blox.treeview.TreeView;

/**
 * Controller class to manage the business logic for the main plugin view.
 */
public class MainLayoutController {

    // CONTEXT
    private final NatoOrganizationPlugin plugin;
    private final View view;

    // CONTROLS
    private TreeView treeView;
    private Button buttonNewUnit;
    private Button buttonNewPerson;

    /**
     * Constructor for the controller.
     *
     * @param plugin The context of the plugin.
     * @param view   The root view that this controller will manage. This view
     *               is expected to contain the child views (e.g., buttons, text)
     *               that the controller interacts with.
     */
    public MainLayoutController(NatoOrganizationPlugin plugin, View view) {
        this.plugin = plugin;
        this.view = view;

        initializeView();
    }

    private void initializeView() {

        // Get the treeview from layout
        treeView = view.findViewById(R.id.tree_view);
        setupTreeView();

        // Get buttons from layout
        buttonNewUnit = view.findViewById(R.id.button_new_unit);
        buttonNewPerson = view.findViewById(R.id.button_new_person);
        setupButtons();
    }

    private void setupTreeView() {
        // Create a Base Tree Adapter
        BaseTreeAdapter<ViewHolder> adapter = new BaseTreeAdapter<>(plugin.getPluginContext(), R.layout.node) {

            @NonNull
            @Override
            public ViewHolder onCreateViewHolder(View view) {
                return new ViewHolder(view);
            }

            @Override
            public void onBindViewHolder(ViewHolder viewHolder, Object data, int position) {
                viewHolder.textView.setText(data.toString());
            }
        };

        // Check if treeView exists
        if (treeView == null) {
            Log.w("MainLayoutController", "treeView is null - check layout for R.id.tree_view");
            return;
        }

        // Create test data and set adapter
        TreeNode rootNode = createTestData();
        adapter.setRootNode(rootNode);
        treeView.setAdapter(adapter);
    }

    private void setupButtons() {
        buttonNewUnit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                plugin.showNewUnitLayout();
            }
        });

        buttonNewPerson.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                plugin.showNewPersonLayout();
            }
        });
    }

    private TreeNode createTestData() {
        // Create Units
        TreeNode brigadeNode = new Unit("7. Brigade", UnitType.Brigade);
        TreeNode battalionNode1 = new Unit("1. Battalion", UnitType.Battalion);
        TreeNode battalionNode2 = new Unit("2. Battalion", UnitType.Battalion);
        TreeNode companyNode1 = new Unit("1. Company", UnitType.Company);
        TreeNode companyNode2 = new Unit("2. Company", UnitType.Company);
        TreeNode companyNode3 = new Unit("3. Company", UnitType.Company);
        TreeNode companyNode4 = new Unit("4. Company", UnitType.Company);

        // Add battalions to brigade
        brigadeNode.addChild(battalionNode1);
        brigadeNode.addChild(battalionNode2);

        // Add companies to battalions
        battalionNode1.addChild(companyNode1);
        battalionNode1.addChild(companyNode2);
        battalionNode2.addChild(companyNode3);
        battalionNode2.addChild(companyNode4);

        return brigadeNode;
    }
}
