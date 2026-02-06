package com.ironsource;

import com.ironsource.nf;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class l8 implements nf, nf.a {
    @NotNull
    private final bq a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final qu f4887b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.ironsource.p8[] r0 = com.ironsource.p8.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.ironsource.p8 r1 = com.ironsource.p8.Pacing     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.ironsource.p8 r1 = com.ironsource.p8.ShowCount     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.ironsource.p8 r1 = com.ironsource.p8.Delivery     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.l8.a.<clinit>():void");
        }
    }

    public l8() {
        this((s9) null, (gg) null, (mi) null, 7, (C8263OyIbF7L6XB) null);
    }

    @NotNull
    public synchronized n8 a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        n8 a2 = this.a.a(str);
        if (a2.d()) {
            return a2;
        }
        return this.f4887b.a(str);
    }

    public synchronized void b(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        this.a.b(str);
        this.f4887b.b(str);
    }

    public l8(@NotNull s9 s9Var, @NotNull gg ggVar, @NotNull mi miVar) {
        C8255OooO0o0.OooOOO0(s9Var, "currentTimeProvider");
        C8255OooO0o0.OooOOO0(ggVar, "pacingDataRepository");
        C8255OooO0o0.OooOOO0(miVar, "showCountDataRepository");
        this.a = new bq(s9Var, ggVar);
        this.f4887b = new qu(s9Var, miVar);
    }

    @NotNull
    public synchronized Object a(@NotNull String str, @NotNull p8 p8Var, @NotNull lf lfVar) {
        Object obj;
        try {
            C8255OooO0o0.OooOOO0(str, "identifier");
            C8255OooO0o0.OooOOO0(p8Var, "cappingType");
            C8255OooO0o0.OooOOO0(lfVar, "cappingConfig");
            int i = a.a[p8Var.ordinal()];
            if (i == 1) {
                obj = this.a.a(str, p8Var, lfVar);
            } else if (i == 2) {
                obj = this.f4887b.a(str, p8Var, lfVar);
            } else if (i == 3) {
                obj = Result.m4391constructorimpl(Unit.INSTANCE);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } catch (Throwable th) {
            throw th;
        }
        return obj;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ l8(com.ironsource.s9 r8, com.ironsource.gg r9, com.ironsource.mi r10, int r11, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r12) {
        /*
            r7 = this;
            r12 = r11 & 1
            if (r12 == 0) goto L_0x0009
            com.ironsource.s9$a r8 = new com.ironsource.s9$a
            r8.<init>()
        L_0x0009:
            r12 = r11 & 2
            java.lang.String r0 = "getInstance().applicationContext"
            if (r12 == 0) goto L_0x002a
            com.ironsource.cq r9 = new com.ironsource.cq
            com.ironsource.lu r12 = new com.ironsource.lu
            com.ironsource.environment.ContextProvider r1 = com.ironsource.environment.ContextProvider.getInstance()
            android.content.Context r2 = r1.getApplicationContext()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r0)
            r5 = 4
            r6 = 0
            java.lang.String r3 = "pacing_service"
            r4 = 0
            r1 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            r9.<init>(r12)
        L_0x002a:
            r11 = r11 & 4
            if (r11 == 0) goto L_0x0049
            com.ironsource.ou r10 = new com.ironsource.ou
            com.ironsource.lu r11 = new com.ironsource.lu
            com.ironsource.environment.ContextProvider r12 = com.ironsource.environment.ContextProvider.getInstance()
            android.content.Context r2 = r12.getApplicationContext()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r0)
            r5 = 4
            r6 = 0
            java.lang.String r3 = "capping_service"
            r4 = 0
            r1 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            r10.<init>(r11)
        L_0x0049:
            r7.<init>(r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.l8.<init>(com.ironsource.s9, com.ironsource.gg, com.ironsource.mi, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
