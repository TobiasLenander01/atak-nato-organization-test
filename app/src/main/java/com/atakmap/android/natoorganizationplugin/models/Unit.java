package com.atakmap.android.natoorganizationplugin.models;

import com.atakmap.android.natoorganizationplugin.enums.UnitType;

import de.blox.treeview.TreeNode;

public class Unit extends TreeNode {
    private String name;
    private UnitType unitType;

    public Unit(String name, UnitType unitType) {
        super(name);
        this.name = name;
        this.unitType = unitType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUnitType() {
        this.unitType = unitType;
    }

    public UnitType getUnitType() {
        return unitType;
    }

    @Override
    public String toString() {
        return name;
    }
}
