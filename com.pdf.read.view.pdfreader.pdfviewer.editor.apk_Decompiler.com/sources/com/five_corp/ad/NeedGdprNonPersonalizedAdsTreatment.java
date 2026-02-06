package com.five_corp.ad;

@Deprecated
public enum NeedGdprNonPersonalizedAdsTreatment {
    UNSPECIFIED(0),
    FALSE(1),
    TRUE(2);
    
    public final int value;

    /* access modifiers changed from: public */
    NeedGdprNonPersonalizedAdsTreatment(int i) {
        this.value = i;
    }
}
