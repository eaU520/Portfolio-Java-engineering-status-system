package com.ess;

public class Equipment{

    private int id; //May change to UUID if large enough system
    private String name;
    private EquipmentType type;
    private String location; //May be a different class or enum
    private EquipmentStatus status;
    private boolean needsMaintenance;
    private int totalRunningHours;
    private int totalHours;

    public Equipment(int id, String name, EquipmentType type, String location, EquipmentStatus status, boolean needsMaintenance){
        this.id = id;
        this.name = name;
        this.type = type;
        this.location = location;
        this.status = EquipmentStatus.OFFLINE;
        this.totalRunningHours = 0;
        this.totalHours = 0;
    }

    public void setId (int id){
        this.id = id;
    }

    public int getId (){
        return this.id;
    }

    public void setName (String name){
        this.name = name;
    }

    public String getName (String name){
        return this.name;
    }

    public void setEquipmentType (EquipmentType type){
        this.type = type;
    }

    public EquipmentType getEquipmentType (){
        return this.type;
    }

    public void setLocation (String location){
        this.location = location;
    }

    public String getLocation (){
        return this.location;
    }
    
    public void setEquipmentStatus (EquipmentStatus status){
        this.status = status;
    }

    public EquipmentStatus getEquipmentStatus (){
        return this.status;
    }

    public void setNeedsMaintenance (boolean needsMaintenance){
        this.needsMaintenance = needsMaintenance;
    }

    public boolean getNeedsMaintenance (){
        return this.needsMaintenance;
    }

    public void setTotalRunningHours (int totalRunningHours) {
        this.totalRunningHours = totalRunningHours;
    }

    public int getTotalRunningHours () {
        return this.totalRunningHours;
    }

    public void setTotalHours (int totalHours){
        this.totalHours = totalHours;
    }

    public int getTotalHours (){
        return this.totalHours;
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("NAME: "+this.getName());
        sb.append("\nTYPE: "+this.getEquipmentType());
        sb.append("\nSTATUS: "+this.getEquipmentStatus());
        sb.append("\nLOCATION: "+this.getLocation());
        return sb.toString();
    }

    public int hashCode(){
        return (int) this.id + 
        this.name.hashCode() + 
        this.type.hashCode() + 
        this.location.hashCode() + 
        this.status.hashCode() + 
        this.totalRunningHours +
        this.totalHours;
    }

    private boolean equals(Equipment eq1){
        if (eq1.hashCode() == this.hashCode()){
            if(eq1.name == this.name && 
            eq1.id == this.id &&
            eq1.location == this.location &&
            eq1.totalRunningHours == this.totalRunningHours &&
            eq1.totalHours == this.totalHours){

               return true; 
            }
        }
        return false;
    }

}