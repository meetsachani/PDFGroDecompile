package com.ironsource;

import com.ironsource.hg;
import com.unity3d.mediation.LevelPlay;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class oq implements hg, hg.a {
    @NotNull
    private final l8 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ra f5045b;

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
                com.ironsource.p8 r1 = com.ironsource.p8.Delivery     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.ironsource.p8 r1 = com.ironsource.p8.Pacing     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.ironsource.p8 r1 = com.ironsource.p8.ShowCount     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.oq.a.<clinit>():void");
        }
    }

    public oq() {
        this((l8) null, (ra) null, 3, (C8263OyIbF7L6XB) null);
    }

    @NotNull
    public synchronized n8 a(@NotNull String str, @NotNull LevelPlay.AdFormat adFormat) {
        C8255OooO0o0.OooOOO0(str, uq.d);
        C8255OooO0o0.OooOOO0(adFormat, "adFormat");
        String a2 = new tq(str, adFormat).a();
        n8 a3 = this.f5045b.a(a2);
        if (a3.d()) {
            return a3;
        }
        return this.a.a(a2);
    }

    public synchronized void b(@NotNull String str, @NotNull LevelPlay.AdFormat adFormat) {
        C8255OooO0o0.OooOOO0(str, uq.d);
        C8255OooO0o0.OooOOO0(adFormat, "adFormat");
        String a2 = new tq(str, adFormat).a();
        if (!this.f5045b.a(a2).d()) {
            this.a.b(a2);
        }
    }

    public oq(@NotNull l8 l8Var, @NotNull ra raVar) {
        C8255OooO0o0.OooOOO0(l8Var, "cappingService");
        C8255OooO0o0.OooOOO0(raVar, "deliveryHandler");
        this.a = l8Var;
        this.f5045b = raVar;
    }

    @NotNull
    public synchronized Object a(@NotNull String str, @NotNull LevelPlay.AdFormat adFormat, @NotNull p8 p8Var, @NotNull lf lfVar) {
        Object obj;
        try {
            C8255OooO0o0.OooOOO0(str, uq.d);
            C8255OooO0o0.OooOOO0(adFormat, "adFormat");
            C8255OooO0o0.OooOOO0(p8Var, "cappingType");
            C8255OooO0o0.OooOOO0(lfVar, "cappingConfig");
            String a2 = new tq(str, adFormat).a();
            int i = a.a[p8Var.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                obj = this.a.a(a2, p8Var, lfVar);
            } else {
                obj = this.f5045b.a(a2, p8Var, lfVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return obj;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oq(l8 l8Var, ra raVar, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? new l8((s9) null, (gg) null, (mi) null, 7, (C8263OyIbF7L6XB) null) : l8Var, (i & 2) != 0 ? new ra() : raVar);
    }
}
