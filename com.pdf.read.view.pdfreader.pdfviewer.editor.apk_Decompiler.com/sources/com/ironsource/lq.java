package com.ironsource;

import java.util.Arrays;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class lq {
    private boolean a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f4901b;
    private boolean c;
    private int d;
    @Nullable
    private int[] e;
    @Nullable
    private int[] f;

    public lq() {
        this(false, (String) null, false, 0, (int[]) null, (int[]) null, 63, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ lq a(lq lqVar, boolean z, String str, boolean z2, int i, int[] iArr, int[] iArr2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = lqVar.a;
        }
        if ((i2 & 2) != 0) {
            str = lqVar.f4901b;
        }
        String str2 = str;
        if ((i2 & 4) != 0) {
            z2 = lqVar.c;
        }
        boolean z3 = z2;
        if ((i2 & 8) != 0) {
            i = lqVar.d;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            iArr = lqVar.e;
        }
        int[] iArr3 = iArr;
        if ((i2 & 32) != 0) {
            iArr2 = lqVar.f;
        }
        return lqVar.a(z, str2, z3, i3, iArr3, iArr2);
    }

    @NotNull
    public final String b() {
        return this.f4901b;
    }

    public final boolean c() {
        return this.c;
    }

    public final int d() {
        return this.d;
    }

    @Nullable
    public final int[] e() {
        return this.e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lq)) {
            return false;
        }
        lq lqVar = (lq) obj;
        return this.a == lqVar.a && C8255OooO0o0.OooO0o(this.f4901b, lqVar.f4901b) && this.c == lqVar.c && this.d == lqVar.d && C8255OooO0o0.OooO0o(this.e, lqVar.e) && C8255OooO0o0.OooO0o(this.f, lqVar.f);
    }

    @Nullable
    public final int[] f() {
        return this.f;
    }

    public final boolean g() {
        return this.c;
    }

    public final int h() {
        return this.d;
    }

    public int hashCode() {
        boolean z = this.a;
        boolean z2 = true;
        if (z) {
            z = true;
        }
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7((z ? 1 : 0) * true, 31, this.f4901b);
        boolean z3 = this.c;
        if (!z3) {
            z2 = z3;
        }
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.d, (HISPj7KHQ7 + (z2 ? 1 : 0)) * 31, 31);
        int[] iArr = this.e;
        int i = 0;
        int hashCode = (Wja3o2vx62 + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31;
        int[] iArr2 = this.f;
        if (iArr2 != null) {
            i = Arrays.hashCode(iArr2);
        }
        return hashCode + i;
    }

    public final boolean i() {
        return this.a;
    }

    @NotNull
    public final String j() {
        return this.f4901b;
    }

    @Nullable
    public final int[] k() {
        return this.f;
    }

    @Nullable
    public final int[] l() {
        return this.e;
    }

    @NotNull
    public String toString() {
        return "PixelSettings(pixelEventsEnabled=" + this.a + ", pixelEventsUrl=" + this.f4901b + ", pixelEventsCompression=" + this.c + ", pixelEventsCompressionLevel=" + this.d + ", pixelOptOut=" + Arrays.toString(this.e) + ", pixelOptIn=" + Arrays.toString(this.f) + ')';
    }

    public lq(boolean z, @NotNull String str, boolean z2, int i, @Nullable int[] iArr, @Nullable int[] iArr2) {
        C8255OooO0o0.OooOOO0(str, "pixelEventsUrl");
        this.a = z;
        this.f4901b = str;
        this.c = z2;
        this.d = i;
        this.e = iArr;
        this.f = iArr2;
    }

    @NotNull
    public final lq a(boolean z, @NotNull String str, boolean z2, int i, @Nullable int[] iArr, @Nullable int[] iArr2) {
        C8255OooO0o0.OooOOO0(str, "pixelEventsUrl");
        return new lq(z, str, z2, i, iArr, iArr2);
    }

    public final void b(boolean z) {
        this.a = z;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ lq(boolean r5, java.lang.String r6, boolean r7, int r8, int[] r9, int[] r10, int r11, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r12) {
        /*
            r4 = this;
            r12 = r11 & 1
            if (r12 == 0) goto L_0x0005
            r5 = 1
        L_0x0005:
            r12 = r11 & 2
            if (r12 == 0) goto L_0x000b
            java.lang.String r6 = "https://o-sdk.mediation.unity3d.com/mediation?adUnit=3"
        L_0x000b:
            r12 = r6
            r6 = r11 & 4
            if (r6 == 0) goto L_0x0011
            r7 = 0
        L_0x0011:
            r0 = r7
            r6 = r11 & 8
            if (r6 == 0) goto L_0x0017
            r8 = -1
        L_0x0017:
            r1 = r8
            r6 = r11 & 16
            r7 = 0
            if (r6 == 0) goto L_0x001f
            r2 = r7
            goto L_0x0020
        L_0x001f:
            r2 = r9
        L_0x0020:
            r6 = r11 & 32
            if (r6 == 0) goto L_0x0026
            r3 = r7
            goto L_0x0027
        L_0x0026:
            r3 = r10
        L_0x0027:
            r6 = r4
            r7 = r5
            r8 = r12
            r9 = r0
            r10 = r1
            r11 = r2
            r12 = r3
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.lq.<init>(boolean, java.lang.String, boolean, int, int[], int[], int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }

    public final void a(int i) {
        this.d = i;
    }

    public final void b(@Nullable int[] iArr) {
        this.e = iArr;
    }

    public final void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.f4901b = str;
    }

    public final void a(boolean z) {
        this.c = z;
    }

    public final void a(@Nullable int[] iArr) {
        this.f = iArr;
    }

    public final boolean a() {
        return this.a;
    }
}
