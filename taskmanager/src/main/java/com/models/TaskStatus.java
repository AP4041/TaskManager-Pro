package com.models;

public enum TaskStatus {
    PENDING("⏳pending"),IN_PROGRESS("🛠️in progress"),COMPLETED("✅completed");

    private final String label;

    TaskStatus(String label){
        this.label = label;
    }
    public String getLabel(){
        return label;
    }
    
}
