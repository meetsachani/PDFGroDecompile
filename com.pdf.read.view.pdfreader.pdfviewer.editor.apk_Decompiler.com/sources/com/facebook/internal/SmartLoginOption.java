package com.facebook.internal;

import java.util.EnumSet;
import java.util.Iterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public enum SmartLoginOption {
    None(0),
    Enabled(1),
    RequireConfirm(2);
    
    /* access modifiers changed from: private */
    @NotNull
    public static final EnumSet<SmartLoginOption> ALL = null;
    @NotNull
    public static final Companion Companion = null;
    private final long value;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public final EnumSet<SmartLoginOption> parseOptions(long j) {
            EnumSet<SmartLoginOption> noneOf = EnumSet.noneOf(SmartLoginOption.class);
            Iterator it2 = SmartLoginOption.ALL.iterator();
            while (it2.hasNext()) {
                SmartLoginOption smartLoginOption = (SmartLoginOption) it2.next();
                if ((smartLoginOption.getValue() & j) != 0) {
                    noneOf.add(smartLoginOption);
                }
            }
            C8255OooO0o0.OooOO0o(noneOf, "result");
            return noneOf;
        }
    }

    static {
        Companion = new Companion((C8263OyIbF7L6XB) null);
        EnumSet<SmartLoginOption> allOf = EnumSet.allOf(SmartLoginOption.class);
        C8255OooO0o0.OooOO0o(allOf, "allOf(SmartLoginOption::class.java)");
        ALL = allOf;
    }

    private SmartLoginOption(long j) {
        this.value = j;
    }

    @NotNull
    public static final EnumSet<SmartLoginOption> parseOptions(long j) {
        return Companion.parseOptions(j);
    }

    public final long getValue() {
        return this.value;
    }
}
