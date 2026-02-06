package oOOO0O0O.o00o0O0;

import android.app.Activity;
import android.os.IBinder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0O0.OooOOo0  reason: case insensitive filesystem */
public final class C2780OooOOo0 {
    private final DxDJysLV5r primaryActivityStack;
    private final DxDJysLV5r secondaryActivityStack;
    private final OooOOO splitAttributes;
    private final IBinder token;

    public C2780OooOOo0(DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, OooOOO oooOOO, IBinder iBinder) {
        C8255OooO0o0.OooOOO0(iBinder, "token");
        this.primaryActivityStack = dxDJysLV5r;
        this.secondaryActivityStack = dxDJysLV5r2;
        this.splitAttributes = oooOOO;
        this.token = iBinder;
    }

    public final boolean HISPj7KHQ7(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        return this.primaryActivityStack.HISPj7KHQ7(activity) || this.secondaryActivityStack.HISPj7KHQ7(activity);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2780OooOOo0)) {
            return false;
        }
        C2780OooOOo0 oooOOo0 = (C2780OooOOo0) obj;
        return C8255OooO0o0.OooO0o(this.primaryActivityStack, oooOOo0.primaryActivityStack) && C8255OooO0o0.OooO0o(this.secondaryActivityStack, oooOOo0.secondaryActivityStack) && C8255OooO0o0.OooO0o(this.splitAttributes, oooOOo0.splitAttributes) && C8255OooO0o0.OooO0o(this.token, oooOOo0.token);
    }

    public final int hashCode() {
        int hashCode = this.secondaryActivityStack.hashCode();
        int hashCode2 = this.splitAttributes.hashCode();
        return this.token.hashCode() + ((hashCode2 + ((hashCode + (this.primaryActivityStack.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SplitInfo:{");
        sb.append("primaryActivityStack=" + this.primaryActivityStack + ", ");
        sb.append("secondaryActivityStack=" + this.secondaryActivityStack + ", ");
        sb.append("splitAttributes=" + this.splitAttributes + ", ");
        StringBuilder sb2 = new StringBuilder("token=");
        sb2.append(this.token);
        sb.append(sb2.toString());
        sb.append("}");
        String sb3 = sb.toString();
        C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }
}
