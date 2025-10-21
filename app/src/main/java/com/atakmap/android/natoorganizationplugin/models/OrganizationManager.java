package com.atakmap.android.natoorganizationplugin.models;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.UUID;

import de.blox.treeview.TreeNode;

public class OrganizationManager {
    private Unit rootUnit;

    public OrganizationManager() {

    }


    public Unit getRootUnit() {
        return rootUnit;
    }

    public void setRootUnit(Unit rootUnit) {
        this.rootUnit = rootUnit;
    }

    public ArrayList<Unit> getAllUnits() {
        ArrayList<Unit> units = new ArrayList<>();
        if (rootUnit == null) {
            return units;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(rootUnit);

        while (!queue.isEmpty()) {
            TreeNode currentNode = queue.poll();
            if (currentNode instanceof Unit) {
                units.add((Unit) currentNode);
                queue.addAll(currentNode.getChildren());
            }
        }
        return units;
    }

    @Nullable
    public Unit findUnit(UUID unitId) {
        if (rootUnit.getUuid().equals(unitId)) {
            return rootUnit;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        for (TreeNode node : rootUnit.getChildren()) {
            queue.add(node);
        }

        while (!queue.isEmpty()) {
            Unit unit = (Unit) queue.poll();
            if (unit.getUuid().equals(unitId)) {
                return unit;
            }
            queue.addAll(unit.getChildren());
        }

        return null;
    }

    @Nullable
    public Person findPerson(UUID personId) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(rootUnit);

        while(!queue.isEmpty()) {
            Unit unit = (Unit) queue.poll();
            for (Person person : unit.getPersonnel()) {
                if (person.getUuid().equals(personId)) {
                    return person;
                }
            }
            queue.addAll(unit.getChildren());
        }

        return null;
    }

    public void addPersonToUnit(Person person, Unit unit) {
        unit.addPerson(person);
        person.setUnit(unit);
    }

    public void removePersonFromUnit(Person person, Unit unit) {
        unit.removePerson(person);
        person.setUnit(null);
    }

    public void deleteUnit(Unit unit) {
        if (unit.getParent() != null) {
            unit.getParent().removeChild(unit);
        }
    }

    public void addUnitToParent(Unit unit, Unit parent) {
        if (parent != null) {
            parent.addChild(unit);
        }
    }

    public void addUnit(Unit unit) {
        if (rootUnit == null) {
            rootUnit = unit;
        }
    }
}
