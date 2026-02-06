package io.ktor.util.date;

import oOOO0O0O.oOo0o0oO.C9926R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

public enum WeekDay {
    MONDAY("Mon"),
    TUESDAY("Tue"),
    WEDNESDAY("Wed"),
    THURSDAY("Thu"),
    FRIDAY("Fri"),
    SATURDAY("Sat"),
    SUNDAY("Sun");
    
    @NotNull
    public static final C9926R7N8DF4OVS Companion = null;
    @NotNull
    private final String value;

    /* JADX WARNING: type inference failed for: r0v8, types: [java.lang.Object, oOOO0O0O.oOo0o0oO.R7N8DF4OVS] */
    static {
        Companion = new Object();
    }

    private WeekDay(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
