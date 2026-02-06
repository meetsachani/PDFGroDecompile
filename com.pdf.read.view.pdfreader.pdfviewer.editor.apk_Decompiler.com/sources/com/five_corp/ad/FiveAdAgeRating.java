package com.five_corp.ad;

public enum FiveAdAgeRating {
    UNSPECIFIED(0),
    ALL_AGE(1),
    AGE_13_AND_OVER(2),
    AGE_15_AND_OVER(3),
    AGE_18_AND_OVER(4);
    
    public final int value;

    /* access modifiers changed from: public */
    FiveAdAgeRating(int i) {
        this.value = i;
    }
}
