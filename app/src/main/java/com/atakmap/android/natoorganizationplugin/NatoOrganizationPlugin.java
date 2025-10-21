package com.atakmap.android.natoorganizationplugin;

import android.content.Context;
import android.view.View;
import com.atak.plugins.impl.PluginContextProvider;
import com.atak.plugins.impl.PluginLayoutInflater;
import com.atakmap.android.natoorganizationplugin.controllers.MainLayoutController;
import com.atakmap.android.natoorganizationplugin.controllers.NewPersonLayoutController;
import com.atakmap.android.natoorganizationplugin.controllers.NewUnitLayoutController;
import com.atakmap.android.natoorganizationplugin.controllers.UnitDetailsController;
import com.atakmap.android.natoorganizationplugin.models.OrganizationManager;
import gov.tak.api.plugin.IPlugin;
import gov.tak.api.plugin.IServiceController;
import gov.tak.api.ui.IHostUIService;
import gov.tak.api.ui.Pane;
import gov.tak.api.ui.PaneBuilder;
import gov.tak.api.ui.ToolbarItem;
import gov.tak.api.ui.ToolbarItemAdapter;
import gov.tak.platform.marshal.MarshalManager;

public class NatoOrganizationPlugin implements IPlugin {

    // ORGANIZATION MANAGER THAT STORES ALL THE DATA
    public final static OrganizationManager ORGANIZATION_MANAGER = new OrganizationManager();

    // PLUGIN VARIABLES
    IServiceController serviceController;
    Context pluginContext;
    IHostUIService uiService;
    ToolbarItem toolbarItem;

    // PANES
    Pane mainPane;
    Pane unitDetailsPane;
    Pane newPersonPane;
    Pane newUnitPane;

    // CONTROLLERS
    private MainLayoutController mainLayoutController;
    private UnitDetailsController unitDetailsController;
    private NewPersonLayoutController newPersonLayoutController;
    private NewUnitLayoutController newUnitLayoutController;

    // CONSTRUCTOR
    public NatoOrganizationPlugin(IServiceController serviceController) {

        // Set serviceController
        this.serviceController = serviceController;

        // Get contextProvider
        final PluginContextProvider ctxProvider = serviceController
                .getService(PluginContextProvider.class);
        if (ctxProvider != null) {
            pluginContext = ctxProvider.getPluginContext();
            pluginContext.setTheme(R.style.ATAKPluginTheme);
        }

        // Obtain the UI service
        uiService = serviceController.getService(IHostUIService.class);

        // Initialize the toolbar button for the plugin
        toolbarItem = new ToolbarItem.Builder(
                pluginContext.getString(R.string.app_name),
                MarshalManager.marshal(
                        pluginContext.getResources().getDrawable(R.drawable.ic_launcher),
                        android.graphics.drawable.Drawable.class,
                        gov.tak.api.commons.graphics.Bitmap.class))
                .setListener(new ToolbarItemAdapter() {
                    @Override
                    public void onClick(ToolbarItem item) {
                        showMainLayout();
                    }
                })
                .build();
    }

    @Override
    public void onStart() {
        // The plugin is starting, add the button to the toolbar
        if (uiService == null)
            return;

        uiService.addToolbarItem(toolbarItem);
    }

    @Override
    public void onStop() {
        // The plugin is stopping, remove the button from the toolbar
        if (uiService == null)
            return;

        uiService.removeToolbarItem(toolbarItem);
    }

    public Context getPluginContext() {
        return pluginContext;
    }

    public OrganizationManager getOrganizationManager() {
        return ORGANIZATION_MANAGER;
    }

    public void showMainLayout() {
        showMainLayout(null);
    }

    public void showMainLayout(String message) {
        // Create the pane and its controller if they don't exist already
        if (mainPane == null) {
            // 1. Inflate the layout
            View view = PluginLayoutInflater.inflate(pluginContext, R.layout.main_layout, null);

            // 2. Instantiate the controller
            mainLayoutController = new MainLayoutController(this, view);

            // 3. Build the pane
            mainPane = new PaneBuilder(view)
                    .setMetaValue(Pane.RELATIVE_LOCATION, Pane.Location.Default)
                    .setMetaValue(Pane.PREFERRED_WIDTH_RATIO, 0.5D)
                    .setMetaValue(Pane.PREFERRED_HEIGHT_RATIO, 0.5D)
                    .build();
        }

        // Refresh the tree view to show any newly added units
        if (mainLayoutController != null) {
            mainLayoutController.refreshTreeView();
            if (message != null) {
                mainLayoutController.showToast(message);
            }
        }

        // Show the pane if it isn't visible
        if (!uiService.isPaneVisible(mainPane)) {
            // This will automatically hide any other panes
            uiService.showPane(mainPane, null);
        }
    }

    public void showUnitDetailsLayout() {
        // Create the pane and its controller if they don't exist already
        if (unitDetailsPane == null) {
            // 1. Inflate the layout
            View view = PluginLayoutInflater.inflate(pluginContext, R.layout.unit_details_layout, null);

            // 2. Instantiate the controller
            unitDetailsController = new UnitDetailsController(this, view);
            unitDetailsController.setUnitData(ORGANIZATION_MANAGER.getRootUnit());

            // 3. Build the pane
            unitDetailsPane = new PaneBuilder(view)
                    .setMetaValue(Pane.RELATIVE_LOCATION, Pane.Location.Default)
                    .setMetaValue(Pane.PREFERRED_WIDTH_RATIO, 0.5D)
                    .setMetaValue(Pane.PREFERRED_HEIGHT_RATIO, 0.5D)
                    .build();
        }

        // Show the pane if it isn't visible
        if (!uiService.isPaneVisible(unitDetailsPane)) {
            // This will automatically hide any other panes
            uiService.showPane(unitDetailsPane, null);
        }
    }

    public void showNewPersonLayout() {
        // Always recreate the pane and controller to ensure fresh data
        // 1. Inflate the layout
        View view = PluginLayoutInflater.inflate(pluginContext, R.layout.new_person_layout, null);

        // 2. Instantiate the controller
        newPersonLayoutController = new NewPersonLayoutController(this, view);

        // 3. Build the pane
        newPersonPane = new PaneBuilder(view)
                .setMetaValue(Pane.RELATIVE_LOCATION, Pane.Location.Default)
                .setMetaValue(Pane.PREFERRED_WIDTH_RATIO, 0.5D)
                .setMetaValue(Pane.PREFERRED_HEIGHT_RATIO, 0.5D)
                .build();

        // Show the pane if it isn't visible
        if (!uiService.isPaneVisible(newPersonPane)) {
            // This will automatically hide any other panes
            uiService.showPane(newPersonPane, null);
        }
    }

    public void showNewUnitLayout() {
        // Always recreate the pane and controller to ensure fresh data
        // 1. Inflate the layout
        View view = PluginLayoutInflater.inflate(pluginContext, R.layout.new_unit_layout, null);

        // 2. Instantiate the controller
        newUnitLayoutController = new NewUnitLayoutController(this, view);

        // 3. Build the pane
        newUnitPane = new PaneBuilder(view)
                .setMetaValue(Pane.RELATIVE_LOCATION, Pane.Location.Default)
                .setMetaValue(Pane.PREFERRED_WIDTH_RATIO, 0.5D)
                .setMetaValue(Pane.PREFERRED_HEIGHT_RATIO, 0.5D)
                .build();

        // Show the pane (this will automatically hide any other panes)
        uiService.showPane(newUnitPane, null);
    }
}
