package com.ironsource;

public enum rq {
    PER_DAY("d"),
    PER_HOUR("h");
    
    public String a;

    private rq(String str) {
        this.a = str;
    }

    public String toString() {
        return this.a;
    }
}
