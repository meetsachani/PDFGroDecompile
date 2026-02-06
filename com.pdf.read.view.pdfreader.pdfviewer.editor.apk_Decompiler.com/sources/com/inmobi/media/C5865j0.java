package com.inmobi.media;

import com.inmobi.adquality.models.AdQualityResult;
import kotlin.Unit;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;

/* renamed from: com.inmobi.media.j0  reason: case insensitive filesystem */
public final class C5865j0 implements X9 {
    public final /* synthetic */ C5925n0 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f4516b;
    public final /* synthetic */ Wb c;
    public final /* synthetic */ String d;

    public C5865j0(C5925n0 n0Var, boolean z, Wb wb, String str) {
        this.a = n0Var;
        this.f4516b = z;
        this.c = wb;
        this.d = str;
    }

    public final void a(Object obj) {
        String str = (String) obj;
        C8255OooO0o0.OooOOO0(str, "result");
        C5925n0 n0Var = this.a;
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("file saved - ", str, " , isReporting - ");
        OooOOO0.append(this.f4516b);
        n0Var.a(OooOOO0.toString());
        C5925n0 n0Var2 = this.a;
        Wb wb = this.c;
        String str2 = this.d;
        boolean z = this.f4516b;
        n0Var2.getClass();
        C8255OooO0o0.OooOOO0(wb, "process");
        C8255OooO0o0.OooOOO0(str2, "beacon");
        Unit unit = null;
        if (z) {
            n0Var2.a(new AdQualityResult(str, (String) null, str2, n0Var2.k.toString()), false);
            return;
        }
        n0Var2.f.remove(wb);
        AdQualityResult adQualityResult = n0Var2.i;
        if (adQualityResult != null) {
            adQualityResult.setImageLocation(str);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            n0Var2.i = new AdQualityResult(str, (String) null, str2, (String) null, 8, (C8263OyIbF7L6XB) null);
        }
        n0Var2.a("file is saved. result - " + n0Var2.i);
        n0Var2.a(true);
    }

    public final void onError(Exception exc) {
        C5925n0 n0Var = this.a;
        Wb wb = this.c;
        n0Var.getClass();
        C8255OooO0o0.OooOOO0(wb, "process");
        n0Var.a(exc, "error in running process - ".concat("Wb"));
        n0Var.f.remove(wb);
        n0Var.a(true);
    }
}
