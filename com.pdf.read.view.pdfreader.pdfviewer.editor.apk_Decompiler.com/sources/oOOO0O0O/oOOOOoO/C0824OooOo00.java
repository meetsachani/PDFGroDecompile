package oOOO0O0O.OoooOoo;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOoo.OooOo00  reason: case insensitive filesystem */
public final class C0824OooOo00 {
    private final C0829cWbN6pumKk changeSize;
    private final C0811OooO0o0 fade;
    private final C0815OooOO0O scale;
    private final C0820OooOOOo slide;

    public C0824OooOo00(C0811OooO0o0 oooO0o0, C0829cWbN6pumKk cwbn6pumkk, C0815OooOO0O oooOO0O) {
        this.fade = oooO0o0;
        this.changeSize = cwbn6pumkk;
        this.scale = oooOO0O;
    }

    public final C0829cWbN6pumKk HISPj7KHQ7() {
        return this.changeSize;
    }

    public final C0811OooO0o0 Wja3o2vx62() {
        return this.fade;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0824OooOo00)) {
            return false;
        }
        C0824OooOo00 oooOo00 = (C0824OooOo00) obj;
        return C8255OooO0o0.OooO0o(this.fade, oooOo00.fade) && C8255OooO0o0.OooO0o((Object) null, (Object) null) && C8255OooO0o0.OooO0o(this.changeSize, oooOo00.changeSize) && C8255OooO0o0.OooO0o(this.scale, oooOo00.scale);
    }

    public final C0815OooOO0O eyd3OXAZgV() {
        return this.scale;
    }

    public final int hashCode() {
        C0811OooO0o0 oooO0o0 = this.fade;
        int i = 0;
        int hashCode = (oooO0o0 == null ? 0 : oooO0o0.hashCode()) * 961;
        C0829cWbN6pumKk cwbn6pumkk = this.changeSize;
        int hashCode2 = (hashCode + (cwbn6pumkk == null ? 0 : cwbn6pumkk.hashCode())) * 31;
        C0815OooOO0O oooOO0O = this.scale;
        if (oooOO0O != null) {
            i = oooOO0O.hashCode();
        }
        return hashCode2 + i;
    }

    public final String toString() {
        return "TransitionData(fade=" + this.fade + ", slide=null, changeSize=" + this.changeSize + ", scale=" + this.scale + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0824OooOo00(C0811OooO0o0 oooO0o0, C0829cWbN6pumKk cwbn6pumkk, C0815OooOO0O oooOO0O, int i) {
        this((i & 1) != 0 ? null : oooO0o0, (i & 4) != 0 ? null : cwbn6pumkk, (i & 8) != 0 ? null : oooOO0O);
    }
}
