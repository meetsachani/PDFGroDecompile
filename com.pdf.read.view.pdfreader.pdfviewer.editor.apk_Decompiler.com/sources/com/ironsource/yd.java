package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.qd;
import com.unity3d.mediation.LevelPlayAdInfo;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class yd implements be {
    @NotNull
    private final wd a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final qd f5361b;
    @Nullable
    private qd c;
    private boolean d;

    public yd(@NotNull wd wdVar, @NotNull qd qdVar, @Nullable qd qdVar2, boolean z) {
        C8255OooO0o0.OooOOO0(wdVar, "strategy");
        C8255OooO0o0.OooOOO0(qdVar, "currentAdUnit");
        this.a = wdVar;
        this.f5361b = qdVar;
        this.c = qdVar2;
        this.d = z;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: com.ironsource.yd} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: com.ironsource.zd} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: com.ironsource.yd} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: com.ironsource.yd} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void a() {
        /*
            r8 = this;
            com.ironsource.qd r0 = r8.c
            if (r0 != 0) goto L_0x000f
            com.ironsource.wd r0 = r8.a
            com.ironsource.xd r1 = new com.ironsource.xd
            r1.<init>(r0)
            r0.a((com.ironsource.be) r1)
            goto L_0x003a
        L_0x000f:
            com.unity3d.mediation.LevelPlayAdInfo r0 = r0.e()
            if (r0 == 0) goto L_0x0028
            com.ironsource.yd r0 = new com.ironsource.yd
            com.ironsource.wd r2 = r8.a
            com.ironsource.qd r3 = r8.c
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r3)
            r6 = 8
            r7 = 0
            r4 = 0
            r5 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            goto L_0x0035
        L_0x0028:
            com.ironsource.zd r0 = new com.ironsource.zd
            com.ironsource.wd r1 = r8.a
            com.ironsource.qd r2 = r8.c
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)
            r3 = 0
            r0.<init>(r1, r2, r3)
        L_0x0035:
            com.ironsource.wd r1 = r8.a
            r1.a((com.ironsource.be) r0)
        L_0x003a:
            com.ironsource.wd r0 = r8.a
            com.ironsource.ud r0 = r0.d()
            r0.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.yd.a():void");
    }

    public void b(@NotNull qd qdVar, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        if (C8255OooO0o0.OooO0o(this.f5361b, qdVar)) {
            this.a.a("load success after current ad is loaded");
        }
    }

    public void loadAd() {
        Unit unit;
        wd wdVar;
        String str;
        if (this.d) {
            wdVar = this.a;
            str = "load called while current ad is loaded";
        } else {
            this.d = true;
            LevelPlayAdInfo e = this.f5361b.e();
            if (e != null) {
                this.a.d().a(e);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                wdVar = this.a;
                str = "current ad is loaded without ad info";
            } else if (this.c == null) {
                qd a2 = this.a.b().a(false, this.a.c());
                this.c = a2;
                a2.a((qd.b) this.a);
                return;
            } else {
                return;
            }
        }
        wdVar.a(str);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yd(wd wdVar, qd qdVar, qd qdVar2, boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(wdVar, qdVar, qdVar2, (i & 8) != 0 ? false : z);
    }

    public void a(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.a.a((be) new ae(this.a, this.f5361b, this.c));
        this.f5361b.a(activity, (qd.a) this.a);
    }

    public void b(@NotNull qd qdVar) {
        wd wdVar;
        String str;
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        if (qdVar.equals(this.f5361b)) {
            wdVar = this.a;
            str = "show success when loaded";
        } else {
            wdVar = this.a;
            str = "progressive show success while current ad is loaded";
        }
        wdVar.a(str);
    }

    public void a(@NotNull qd qdVar) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        if (qdVar.equals(this.c)) {
            this.c = null;
        } else if (qdVar.equals(this.f5361b)) {
            a();
        }
    }

    public void b(@NotNull qd qdVar, @Nullable IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        if (qdVar.equals(this.c)) {
            this.c = null;
        } else {
            this.a.a("load failed after current ad is loaded");
        }
    }

    public void a(@NotNull qd qdVar, @Nullable IronSourceError ironSourceError) {
        wd wdVar;
        String str;
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        if (qdVar.equals(this.f5361b)) {
            wdVar = this.a;
            str = "show failed when loaded";
        } else {
            wdVar = this.a;
            str = "progressive show failed while current ad is loaded";
        }
        wdVar.a(str);
    }

    public void a(@NotNull qd qdVar, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        if (qdVar.equals(this.f5361b)) {
            this.a.d().onAdInfoChanged(levelPlayAdInfo);
        }
    }
}
