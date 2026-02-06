package com.ironsource;

import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public enum qg {
    UnknownProvider(0),
    DeliverySonic(1),
    MarketPlaceISX(3);
    
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f5084b = null;
    private final int a;

    public static final class a {
        private a() {
        }

        @NotNull
        public final qg a(@Nullable Integer num) {
            qg qgVar;
            qg[] values = qg.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    qgVar = null;
                    break;
                }
                qgVar = values[i];
                int b2 = qgVar.b();
                if (num != null && b2 == num.intValue()) {
                    break;
                }
                i++;
            }
            return qgVar == null ? qg.UnknownProvider : qgVar;
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }

        @NotNull
        public final qg a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "dynamicDemandSourceId");
            List o0000OO = OooOO0.o0000OO(str, new String[]{"_"}, 0, 6);
            return o0000OO.size() < 2 ? qg.UnknownProvider : a(C8337OooOOo0.o0ooOoO((String) o0000OO.get(1)));
        }
    }

    static {
        f5084b = new a((C8263OyIbF7L6XB) null);
    }

    private qg(int i) {
        this.a = i;
    }

    public final int b() {
        return this.a;
    }
}
