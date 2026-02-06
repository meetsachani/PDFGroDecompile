package com.google.android.datatransport.cct.internal;

import android.util.SparseArray;
import androidx.annotation.Nullable;

public enum ComplianceData$ProductIdOrigin {
    NOT_SET(0),
    EVENT_OVERRIDE(5);
    
    private static final SparseArray<ComplianceData$ProductIdOrigin> valueMap = null;
    private final int value;

    static {
        ComplianceData$ProductIdOrigin complianceData$ProductIdOrigin;
        ComplianceData$ProductIdOrigin complianceData$ProductIdOrigin2;
        SparseArray<ComplianceData$ProductIdOrigin> sparseArray = new SparseArray<>();
        valueMap = sparseArray;
        sparseArray.put(0, complianceData$ProductIdOrigin);
        sparseArray.put(5, complianceData$ProductIdOrigin2);
    }

    private ComplianceData$ProductIdOrigin(int i) {
        this.value = i;
    }

    @Nullable
    public static ComplianceData$ProductIdOrigin forNumber(int i) {
        return valueMap.get(i);
    }

    public int getValue() {
        return this.value;
    }
}
