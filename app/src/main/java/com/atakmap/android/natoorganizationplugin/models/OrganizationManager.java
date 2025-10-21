package com.atakmap.android.natoorganizationplugin.models;

import java.util.ArrayList;

public class OrganizationManager {
    private ArrayList<Unit> units;
    private ArrayList<Person> personnel;

    public OrganizationManager() {
        units = new ArrayList<>();
        personnel = new ArrayList<>();
    }

    public void addUnit(Unit unit) {
        units.add(unit);
    }

    public void addPerson(Person person) {
        personnel.add(person);
    }

    public ArrayList<Unit> getUnits() {
        return units;
    }

    public ArrayList<Person> getPersonnel() {
        return personnel;
    }
}
