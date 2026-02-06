package io.ktor.util.date;

import oOOO0O0O.oOo0o0oO.C9923BsUTWEAMAI;
import org.jetbrains.annotations.NotNull;

public enum Month {
    JANUARY("Jan"),
    FEBRUARY("Feb"),
    MARCH("Mar"),
    APRIL("Apr"),
    MAY("May"),
    JUNE("Jun"),
    JULY("Jul"),
    AUGUST("Aug"),
    SEPTEMBER("Sep"),
    OCTOBER("Oct"),
    NOVEMBER("Nov"),
    DECEMBER("Dec");
    
    @NotNull
    public static final C9923BsUTWEAMAI Companion = null;
    @NotNull
    private final String value;

    /* JADX WARNING: type inference failed for: r0v13, types: [oOOO0O0O.oOo0o0oO.BsUTWEAMAI, java.lang.Object] */
    static {
        Companion = new Object();
    }

    private Month(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
