package com.ironsource;

import com.facebook.internal.ServerProtocol;
import com.ironsource.k3;
import com.ironsource.mediationsdk.IronSource;
import java.util.ArrayList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class i3 implements j3 {
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f4829b;
    @NotNull
    private final IronSource.AD_UNIT c;
    private final boolean d;
    private final boolean e;
    private final boolean f;

    public static final class a {
        @NotNull
        public static final a a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final int f4830b = 1;
        public static final int c = 1;
        public static final int d = 1;

        private a() {
        }
    }

    public i3(@NotNull String str, @NotNull String str2, @NotNull IronSource.AD_UNIT ad_unit, boolean z, boolean z2, boolean z3) {
        C8255OooO0o0.OooOOO0(str, ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
        C8255OooO0o0.OooOOO0(str2, "instanceId");
        C8255OooO0o0.OooOOO0(ad_unit, "adFormat");
        this.a = str;
        this.f4829b = str2;
        this.c = ad_unit;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @NotNull
    public ArrayList<l3> a() {
        ArrayList<l3> arrayList = new ArrayList<>();
        arrayList.add(new k3.v(this.a));
        arrayList.add(new k3.x(this.f4829b));
        arrayList.add(new k3.a(this.c));
        if (this.d) {
            arrayList.add(new k3.p(1));
        }
        if (this.e) {
            arrayList.add(new k3.e(1));
        }
        if (this.f) {
            arrayList.add(new k3.o(1));
        }
        return arrayList;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i3(String str, String str2, IronSource.AD_UNIT ad_unit, boolean z, boolean z2, boolean z3, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, str2, ad_unit, (i & 8) != 0 ? false : z, (i & 16) != 0 ? true : z2, (i & 32) != 0 ? true : z3);
    }
}
