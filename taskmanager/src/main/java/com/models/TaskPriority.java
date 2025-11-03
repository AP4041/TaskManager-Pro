package com.models;


    public enum TaskPriority {
    HIGH("🟡high"),LOW("🔵low"),MEDIUM("🟢medium"),URGENT("🔴urgent");

    private final String label;

    TaskPriority( String lable){
        this.label = lable;
    }
    public String getLabel(){
        return label;
    }
}

    

