package com.bytedance.adsdk.ugeno.yoga;

import com.facebook.appevents.codeless.internal.Constants;

public enum vZ {
    STATIC(0),
    RELATIVE(1),
    ABSOLUTE(2);
    
    private final int EM;

    private vZ(int i) {
        this.EM = i;
    }

    public int Is() {
        return this.EM;
    }

    public static vZ Is(int i) {
        if (i == 0) {
            return STATIC;
        }
        if (i == 1) {
            return RELATIVE;
        }
        if (i == 2) {
            return ABSOLUTE;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i)));
    }

    public static vZ Is(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -892481938:
                if (str.equals("static")) {
                    c = 0;
                    break;
                }
                break;
            case -554435892:
                if (str.equals(Constants.PATH_TYPE_RELATIVE)) {
                    c = 1;
                    break;
                }
                break;
            case 1728122231:
                if (str.equals(Constants.PATH_TYPE_ABSOLUTE)) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return STATIC;
            case 1:
                return RELATIVE;
            case 2:
                return ABSOLUTE;
            default:
                throw new IllegalArgumentException("Unknown enum value: ".concat(str));
        }
    }
}
