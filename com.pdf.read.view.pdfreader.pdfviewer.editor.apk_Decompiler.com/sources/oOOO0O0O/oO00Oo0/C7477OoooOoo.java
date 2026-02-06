package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO00o0oO.C7426BsUTWEAMAI;
import oOOO0O0O.oO00o0oO.cWbN6pumKk;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oO0.OoooOoo  reason: case insensitive filesystem */
public final class C7477OoooOoo {
    @NotNull
    public static final C7476OoooOoO Companion = new C7476OoooOoO((C8263OyIbF7L6XB) null);
    @Nullable
    private C7461Oooo00o ccpa;
    @Nullable
    private C7463Oooo0OO coppa;
    @Nullable
    private cWbN6pumKk fpd;
    @Nullable
    private C7467Oooo0oo gdpr;
    @Nullable
    private C7469OoooO0 iab;

    public C7477OoooOoo() {
        this((C7467Oooo0oo) null, (C7461Oooo00o) null, (C7463Oooo0OO) null, (cWbN6pumKk) null, (C7469OoooO0) null, 31, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ C7477OoooOoo copy$default(C7477OoooOoo ooooOoo, C7467Oooo0oo oooo0oo, C7461Oooo00o oooo00o, C7463Oooo0OO oooo0OO, cWbN6pumKk cwbn6pumkk, C7469OoooO0 ooooO0, int i, Object obj) {
        if ((i & 1) != 0) {
            oooo0oo = ooooOoo.gdpr;
        }
        if ((i & 2) != 0) {
            oooo00o = ooooOoo.ccpa;
        }
        C7461Oooo00o oooo00o2 = oooo00o;
        if ((i & 4) != 0) {
            oooo0OO = ooooOoo.coppa;
        }
        C7463Oooo0OO oooo0OO2 = oooo0OO;
        if ((i & 8) != 0) {
            cwbn6pumkk = ooooOoo.fpd;
        }
        cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        if ((i & 16) != 0) {
            ooooO0 = ooooOoo.iab;
        }
        return ooooOoo.copy(oooo0oo, oooo00o2, oooo0OO2, cwbn6pumkk2, ooooO0);
    }

    public static final void write$Self(@NotNull C7477OoooOoo ooooOoo, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(ooooOoo, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || ooooOoo.gdpr != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, C7464Oooo0o.INSTANCE, ooooOoo.gdpr);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || ooooOoo.ccpa != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, Oooo000.INSTANCE, ooooOoo.ccpa);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || ooooOoo.coppa != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, Oooo0.INSTANCE, ooooOoo.coppa);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || ooooOoo.fpd != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 3, C7426BsUTWEAMAI.INSTANCE, ooooOoo.fpd);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || ooooOoo.iab != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 4, C7459Oooo.INSTANCE, ooooOoo.iab);
        }
    }

    @Nullable
    public final C7467Oooo0oo component1() {
        return this.gdpr;
    }

    @Nullable
    public final C7461Oooo00o component2() {
        return this.ccpa;
    }

    @Nullable
    public final C7463Oooo0OO component3() {
        return this.coppa;
    }

    @Nullable
    public final cWbN6pumKk component4() {
        return this.fpd;
    }

    @Nullable
    public final C7469OoooO0 component5() {
        return this.iab;
    }

    @NotNull
    public final C7477OoooOoo copy(@Nullable C7467Oooo0oo oooo0oo, @Nullable C7461Oooo00o oooo00o, @Nullable C7463Oooo0OO oooo0OO, @Nullable cWbN6pumKk cwbn6pumkk, @Nullable C7469OoooO0 ooooO0) {
        return new C7477OoooOoo(oooo0oo, oooo00o, oooo0OO, cwbn6pumkk, ooooO0);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7477OoooOoo)) {
            return false;
        }
        C7477OoooOoo ooooOoo = (C7477OoooOoo) obj;
        return C8255OooO0o0.OooO0o(this.gdpr, ooooOoo.gdpr) && C8255OooO0o0.OooO0o(this.ccpa, ooooOoo.ccpa) && C8255OooO0o0.OooO0o(this.coppa, ooooOoo.coppa) && C8255OooO0o0.OooO0o(this.fpd, ooooOoo.fpd) && C8255OooO0o0.OooO0o(this.iab, ooooOoo.iab);
    }

    @Nullable
    public final C7461Oooo00o getCcpa() {
        return this.ccpa;
    }

    @Nullable
    public final C7463Oooo0OO getCoppa() {
        return this.coppa;
    }

    @Nullable
    public final cWbN6pumKk getFpd() {
        return this.fpd;
    }

    @Nullable
    public final C7467Oooo0oo getGdpr() {
        return this.gdpr;
    }

    @Nullable
    public final C7469OoooO0 getIab() {
        return this.iab;
    }

    public int hashCode() {
        C7467Oooo0oo oooo0oo = this.gdpr;
        int i = 0;
        int hashCode = (oooo0oo == null ? 0 : oooo0oo.hashCode()) * 31;
        C7461Oooo00o oooo00o = this.ccpa;
        int hashCode2 = (hashCode + (oooo00o == null ? 0 : oooo00o.hashCode())) * 31;
        C7463Oooo0OO oooo0OO = this.coppa;
        int hashCode3 = (hashCode2 + (oooo0OO == null ? 0 : oooo0OO.hashCode())) * 31;
        cWbN6pumKk cwbn6pumkk = this.fpd;
        int hashCode4 = (hashCode3 + (cwbn6pumkk == null ? 0 : cwbn6pumkk.hashCode())) * 31;
        C7469OoooO0 ooooO0 = this.iab;
        if (ooooO0 != null) {
            i = ooooO0.hashCode();
        }
        return hashCode4 + i;
    }

    public final void setCcpa(@Nullable C7461Oooo00o oooo00o) {
        this.ccpa = oooo00o;
    }

    public final void setCoppa(@Nullable C7463Oooo0OO oooo0OO) {
        this.coppa = oooo0OO;
    }

    public final void setFpd(@Nullable cWbN6pumKk cwbn6pumkk) {
        this.fpd = cwbn6pumkk;
    }

    public final void setGdpr(@Nullable C7467Oooo0oo oooo0oo) {
        this.gdpr = oooo0oo;
    }

    public final void setIab(@Nullable C7469OoooO0 ooooO0) {
        this.iab = ooooO0;
    }

    @NotNull
    public String toString() {
        return "User(gdpr=" + this.gdpr + ", ccpa=" + this.ccpa + ", coppa=" + this.coppa + ", fpd=" + this.fpd + ", iab=" + this.iab + ')';
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ C7477OoooOoo(int i, C7467Oooo0oo oooo0oo, C7461Oooo00o oooo00o, C7463Oooo0OO oooo0OO, cWbN6pumKk cwbn6pumkk, C7469OoooO0 ooooO0, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.gdpr = null;
        } else {
            this.gdpr = oooo0oo;
        }
        if ((i & 2) == 0) {
            this.ccpa = null;
        } else {
            this.ccpa = oooo00o;
        }
        if ((i & 4) == 0) {
            this.coppa = null;
        } else {
            this.coppa = oooo0OO;
        }
        if ((i & 8) == 0) {
            this.fpd = null;
        } else {
            this.fpd = cwbn6pumkk;
        }
        if ((i & 16) == 0) {
            this.iab = null;
        } else {
            this.iab = ooooO0;
        }
    }

    public C7477OoooOoo(@Nullable C7467Oooo0oo oooo0oo, @Nullable C7461Oooo00o oooo00o, @Nullable C7463Oooo0OO oooo0OO, @Nullable cWbN6pumKk cwbn6pumkk, @Nullable C7469OoooO0 ooooO0) {
        this.gdpr = oooo0oo;
        this.ccpa = oooo00o;
        this.coppa = oooo0OO;
        this.fpd = cwbn6pumkk;
        this.iab = ooooO0;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ C7477OoooOoo(oOOO0O0O.oO00oO0.C7467Oooo0oo r5, oOOO0O0O.oO00oO0.C7461Oooo00o r6, oOOO0O0O.oO00oO0.C7463Oooo0OO r7, oOOO0O0O.oO00o0oO.cWbN6pumKk r8, oOOO0O0O.oO00oO0.C7469OoooO0 r9, int r10, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00oO0.C7477OoooOoo.<init>(oOOO0O0O.oO00oO0.Oooo0oo, oOOO0O0O.oO00oO0.Oooo00o, oOOO0O0O.oO00oO0.Oooo0OO, oOOO0O0O.oO00o0oO.cWbN6pumKk, oOOO0O0O.oO00oO0.OoooO0, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
