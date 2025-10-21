package com.atakmap.android.natoorganizationplugin.models;

import com.atakmap.android.natoorganizationplugin.enums.UnitType;

import java.util.ArrayList;

public class Unit {
    private int id;
    private String name;
    private String description;
    private UnitType unitType;
    private Unit parent;
    private ArrayList<Unit> children = new ArrayList<>();

    public Unit(int id, String name, String description, UnitType unitType, Unit parent) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.unitType = unitType;
        this.parent = parent;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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
