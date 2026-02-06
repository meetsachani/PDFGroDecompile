package oOOO0O0O.o0000oo0;

import oOOO0O0O.OoooOoo.C0810OooO0o;

/* renamed from: oOOO0O0O.o0000oo0.OooO00o  reason: case insensitive filesystem */
public final class C1371OooO00o {
    /* access modifiers changed from: private */
    public static final C1371OooO00o Default = new C1371OooO00o(C1374OooO0Oo.None, false, true, C1376OooO0o0.Text, C1388OyIbF7L6XB.Default);
    private final boolean autoCorrect;
    private final int capitalization;
    private final int imeAction;
    private final int keyboardType;
    private final boolean singleLine;

    public C1371OooO00o(int i, boolean z, boolean z2, int i2, int i3) {
        this.singleLine = z;
        this.capitalization = i;
        this.autoCorrect = z2;
        this.keyboardType = i2;
        this.imeAction = i3;
    }

    public final int BsUTWEAMAI() {
        return this.keyboardType;
    }

    public final int DxDJysLV5r() {
        return this.imeAction;
    }

    public final boolean R7N8DF4OVS() {
        return this.singleLine;
    }

    public final boolean Wja3o2vx62() {
        return this.autoCorrect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1371OooO00o)) {
            return false;
        }
        C1371OooO00o oooO00o = (C1371OooO00o) obj;
        return this.singleLine == oooO00o.singleLine && C1374OooO0Oo.BsUTWEAMAI(this.capitalization, oooO00o.capitalization) && this.autoCorrect == oooO00o.autoCorrect && C1376OooO0o0.OooO00o(this.keyboardType, oooO00o.keyboardType) && C1388OyIbF7L6XB.OyIbF7L6XB(this.imeAction, oooO00o.imeAction);
    }

    public final int eyd3OXAZgV() {
        return this.capitalization;
    }

    public final int hashCode() {
        return Integer.hashCode(this.imeAction) + C0810OooO0o.Wja3o2vx62(this.keyboardType, C0810OooO0o.R7N8DF4OVS(C0810OooO0o.Wja3o2vx62(this.capitalization, Boolean.hashCode(this.singleLine) * 31, 31), 31, this.autoCorrect), 31);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.singleLine + ", capitalization=" + C1374OooO0Oo.R7N8DF4OVS(this.capitalization) + ", autoCorrect=" + this.autoCorrect + ", keyboardType=" + C1376OooO0o0.OooO0O0(this.keyboardType) + ", imeAction=" + C1388OyIbF7L6XB.OooO00o(this.imeAction) + ')';
    }
}
