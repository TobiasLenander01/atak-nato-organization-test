package com.atakmap.android.natoorganizationplugin.controllers;

import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;

import com.atakmap.android.natoorganizationplugin.NatoOrganizationPlugin;
import com.atakmap.android.natoorganizationplugin.R;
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

        // Assign adapter to Tree View and add sample nodes for visibility during debugging
        if (treeView == null) {
            Log.w("MainLayoutController", "treeView is null - check layout for R.id.tree_view");
            return;
        }

        TreeNode rootNode = new Unit("Root");

        // Add a couple sample child nodes so the tree is visible when testing
        TreeNode child1 = new Unit("Child 1");
        TreeNode child2 = new Unit("Child 2");
        rootNode.addChild(child1);
        rootNode.addChild(child2);

        adapter.setRootNode(rootNode);
        treeView.setAdapter(adapter);

        Log.i("MainLayoutController", "TreeView adapter set and root node populated with 2 children");
    }

    private void createTestData() {

    }
}
