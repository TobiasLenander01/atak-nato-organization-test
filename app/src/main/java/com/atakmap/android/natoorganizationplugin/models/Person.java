package com.atakmap.android.natoorganizationplugin.models;

import com.atakmap.android.natoorganizationplugin.enums.Rank;

import java.util.UUID;

public class Person {
    private final UUID uuid;
    private String Name;
    private Rank rank;
    private Unit unit;

    public Person(String name, Rank rank, Unit unit) {
        this.uuid = UUID.randomUUID();
        this.Name = name;
        this.rank = rank;
        this.unit = unit;
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getName() {
        return Name;
    }

    public Rank getRank() {
        return rank;
    }

    public Unit getUnit() {
        return unit;
    }

    public void setRank(Rank rank) {
        this.rank = rank;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public void setName(String name) {
        this.Name = name;
    }
}
