package com.ess;

public abstract class Asset {

    private final int id;
    private final String name;
    private final String location;

    public Asset(int id, String name, String location){
        this.id = id;
        this.name = name;
        this.location = location;
    }

    public int getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public String getLocation(){
        return location;
    }

    public abstract String getAssetCategory();

}