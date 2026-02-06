package com.moloco.sdk;

public enum IlrdRequest$ImpressionLevelRevenue$PlatformCase {
    MAX(3),
    LEVELPLAY(4),
    PLATFORM_NOT_SET(0);
    
    private final int value;

    private IlrdRequest$ImpressionLevelRevenue$PlatformCase(int i) {
        this.value = i;
    }

    public static IlrdRequest$ImpressionLevelRevenue$PlatformCase forNumber(int i) {
        if (i == 0) {
            return PLATFORM_NOT_SET;
        }
        if (i == 3) {
            return MAX;
        }
        if (i != 4) {
            return null;
        }
        return LEVELPLAY;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static IlrdRequest$ImpressionLevelRevenue$PlatformCase valueOf(int i) {
        return forNumber(i);
    }
}
