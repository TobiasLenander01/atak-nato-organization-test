package com.atakmap.android.natoorganizationplugin.controllers;

import static com.atakmap.android.natoorganizationplugin.NatoOrganizationPlugin.ORGANIZATION_MANAGER;

import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.atakmap.android.natoorganizationplugin.NatoOrganizationPlugin;
import com.atakmap.android.natoorganizationplugin.R;
import com.atakmap.android.natoorganizationplugin.enums.Rank;
import com.atakmap.android.natoorganizationplugin.enums.UnitType;
import com.atakmap.android.natoorganizationplugin.models.Person;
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
    private Button buttonUnitDetails;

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
        buttonUnitDetails = view.findViewById(R.id.button_unit_details);
        setupButtons();
    }

    private void setupTreeView() {
        // Create a Base Tree Adapter
        BaseTreeAdapter<ViewHolder> adapter = new BaseTreeAdapter<ViewHolder>(plugin.getPluginContext(), R.layout.node) {

            @NonNull
            @Override
            public ViewHolder onCreateViewHolder(View view) {
                return new ViewHolder(view);
            }

            @Override
            public void onBindViewHolder(ViewHolder viewHolder, Object data, int position) {
                viewHolder.textView.setText(data.toString());
                if (data instanceof Unit) {
                    Unit unit = (Unit) data;
                    switch (unit.getUnitType()) {
                        case Brigade:
                            viewHolder.imageView.setImageResource(R.drawable.brigade);
                            break;
                        case Battalion:
                            viewHolder.imageView.setImageResource(R.drawable.battalion);
                            break;
                        case Company:
                            viewHolder.imageView.setImageResource(R.drawable.company);
                            break;
                        case Platoon:
                            viewHolder.imageView.setImageResource(R.drawable.platoon);
                            break;
                    }
                }
            }
        };

        // Check if treeView exists
        if (treeView == null) {
            Log.w("MainLayoutController", "treeView is null - check layout for R.id.tree_view");
            return;
        }


        // Create test data and add to static organization manager root node
        ORGANIZATION_MANAGER.setRootUnit(createTestData());

        adapter.setRootNode(ORGANIZATION_MANAGER.getRootUnit());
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
        
        buttonUnitDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                plugin.showUnitDetailsLayout();
            }
        });
    }

    private Unit createTestData() {
        // Create Units
        Unit brigadeNode = new Unit("7. Brigade", UnitType.Brigade);
        Unit battalionNode1 = new Unit("1. Battalion", UnitType.Battalion);
        Unit battalionNode2 = new Unit("2. Battalion", UnitType.Battalion);
        Unit companyNode1 = new Unit("1. Company", UnitType.Company);
        Unit companyNode2 = new Unit("2. Company", UnitType.Company);
        Unit companyNode3 = new Unit("3. Company", UnitType.Company);
        Unit companyNode4 = new Unit("4. Company", UnitType.Company);

        // Add battalions to brigade
        brigadeNode.addChild(battalionNode1);
        brigadeNode.addChild(battalionNode2);

        // Add companies to battalions
        battalionNode1.addChild(companyNode1);
        battalionNode1.addChild(companyNode2);
        battalionNode2.addChild(companyNode3);
        battalionNode2.addChild(companyNode4);

        // Create Persons
        Person p1 = new Person("Pvt. Ryan", Rank.Private, companyNode1);
        Person p2 = new Person("Cpt. Miller", Rank.Captain, companyNode1);
        Person p3 = new Person("Sgt. Horvath", Rank.Sergeant, companyNode1);

        // Add persons to unit
        companyNode1.addPerson(p1);
        companyNode1.addPerson(p2);
        companyNode1.addPerson(p3);

        return brigadeNode;
    }

    /**
     * Refresh the tree view to show updated organization structure
     */
    public void refreshTreeView() {
        if (treeView == null) {
            return;
        }

        BaseTreeAdapter<?> adapter = (BaseTreeAdapter<?>) treeView.getAdapter();
        if (adapter != null && ORGANIZATION_MANAGER.getRootUnit() != null) {
            adapter.setRootNode(ORGANIZATION_MANAGER.getRootUnit());
        }
    }

    public void showToast(String message) {
        Toast.makeText(plugin.getPluginContext(), message, Toast.LENGTH_SHORT).show();
    }
}
