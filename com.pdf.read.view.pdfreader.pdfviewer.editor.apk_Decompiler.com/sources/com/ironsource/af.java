package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public enum af {
    SendEvent(0),
    NativeController(1);
    
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f4617b = null;
    private final int a;

    public static final class a {
        private a() {
        }

        @NotNull
        public final af a(int i) {
            af afVar;
            af[] values = af.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    afVar = null;
                    break;
                }
                afVar = values[i2];
                if (afVar.b() == i) {
                    break;
                }
                i2++;
            }
            return afVar == null ? af.SendEvent : afVar;
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    static {
        f4617b = new a((C8263OyIbF7L6XB) null);
    }

    private af(int i) {
        this.a = i;
    }

    public final int b() {
        return this.a;
    }
}
