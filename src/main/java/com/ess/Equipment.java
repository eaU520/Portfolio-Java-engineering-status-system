package com.ess;

public class Equipment extends Asset {

    private EquipmentType type;
    private EquipmentStatus status;
    private boolean needsMaintenance;
    private int totalRunningHours;
    private int totalHours;

    public Equipment(int id, String name, EquipmentType type, String location){
        
        super(id, name, location);
        
        this.type = type;
        this.status = EquipmentStatus.OFFLINE;
        this.needsMaintenance = false;
        this.totalRunningHours = 0;
        this.totalHours = 0;
    }

    public void setEquipmentType (EquipmentType type){
        this.type = type;
    }

    public EquipmentType getEquipmentType (){
        return this.type;
    }
    
    public void setEquipmentStatus (EquipmentStatus status){
        this.status = status;
    }

    public EquipmentStatus getEquipmentStatus (){
        return this.status;
    }

    @Override
    public String getAssetCategory() {
        return "EQUIPMENT";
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