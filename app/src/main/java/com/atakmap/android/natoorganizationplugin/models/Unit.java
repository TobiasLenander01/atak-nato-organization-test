package com.atakmap.android.natoorganizationplugin.models;

import com.atakmap.android.natoorganizationplugin.enums.UnitType;

import java.util.ArrayList;

public class Unit {
    private String name;
    private UnitType unitType;
    private Unit parent;
    private ArrayList<Unit> children = new ArrayList<>();

    public Unit( String name, UnitType unitType, Unit parent) {

        this.name = name;
        this.unitType = unitType;
        this.parent = parent;
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public UnitType getUnitType() {
        return unitType;
    }

    public void setUnitType(UnitType unitType) {
        this.unitType = unitType;
    }

    public Unit getParent() {
        return parent;
    }

    public void setParent(Unit parent) {
        this.parent = parent;
    }

    public ArrayList<Unit> getChildren() {
        return children;
    }

    public void setChildren(ArrayList<Unit> children) {
        this.children = children;
    }
}
