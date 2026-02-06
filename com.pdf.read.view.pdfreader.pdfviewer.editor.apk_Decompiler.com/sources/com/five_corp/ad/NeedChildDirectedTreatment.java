package com.five_corp.ad;

public enum NeedChildDirectedTreatment {
    UNSPECIFIED(0),
    FALSE(1),
    TRUE(2);
    
    public final int value;

    /* access modifiers changed from: public */
    NeedChildDirectedTreatment(int i) {
        this.value = i;
    }
}
