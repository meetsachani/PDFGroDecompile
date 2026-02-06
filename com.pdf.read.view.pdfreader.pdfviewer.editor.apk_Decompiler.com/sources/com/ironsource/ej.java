package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public enum ej {
    NonBidder(1),
    Bidder(2),
    NotSupported(-1);
    
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f4733b = null;
    /* access modifiers changed from: private */
    public final int a;

    public static final class a {
        private a() {
        }

        @NotNull
        public final ej a(int i) {
            ej ejVar;
            ej[] values = ej.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    ejVar = null;
                    break;
                }
                ejVar = values[i2];
                if (ejVar.a == i) {
                    break;
                }
                i2++;
            }
            return ejVar == null ? ej.NotSupported : ejVar;
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    static {
        f4733b = new a((C8263OyIbF7L6XB) null);
    }

    private ej(int i) {
        this.a = i;
    }

    public final int b() {
        return this.a;
    }

    public final boolean b(@NotNull ej ejVar) {
        C8255OooO0o0.OooOOO0(ejVar, "instanceType");
        return ejVar.b() == this.a;
    }
}
