package com.atakmap.android.natoorganizationplugin.models;

import com.atakmap.android.natoorganizationplugin.enums.UnitType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import de.blox.treeview.TreeNode;

public class Unit extends TreeNode {
    private final UUID uuid;
    private String name;
    private UnitType unitType;
    private List<Person> personnel;

    public Unit(String name, UnitType unitType) {
        super(name);
        this.uuid = UUID.randomUUID();
        this.name = name;
        this.unitType = unitType;
        this.personnel = new ArrayList<>();
    }

    public UUID getUuid() {
        return uuid;
    }

    public void addPerson(Person person) {
        personnel.add(person);
    }

    public void removePerson(Person person) {
        personnel.remove(person);
    }

    public List<Person> getPersonnel() {
        return personnel;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUnitType(UnitType unitType) {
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
