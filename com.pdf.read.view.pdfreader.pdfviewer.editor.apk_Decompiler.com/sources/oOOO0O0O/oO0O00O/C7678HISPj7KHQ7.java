package oOOO0O0O.oO0O00o;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.io.File;
import kotlinx.coroutines.flow.SharingCommand;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0O0o0O.OyIbF7L6XB;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7865OyIbF7L6XB;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;
import oOOO0O0O.oO0o0O00.C8095cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo.C8439OooO0o0;
import oOOO0O0O.oO0oOoo0.C8500OooooOO;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oooOO.C8787OooOo;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;
import oOOO0O0O.oOo00oo0.C9913eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0O00o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7678HISPj7KHQ7 implements OyIbF7L6XB, C7869cWbN6pumKk, C7867SJowARcXwM, C7865OyIbF7L6XB, C8095cWbN6pumKk, C8500OooooOO, C9871cWbN6pumKk {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7678HISPj7KHQ7(int i) {
        this.o0000OO0 = i;
    }

    public static C8787OooOo DxDJysLV5r(File file) {
        String str = C8787OooOo.o0000OO0;
        C8255OooO0o0.OooOOO0(file, "<this>");
        String file2 = file.toString();
        C8255OooO0o0.OooOO0o(file2, "toString()");
        return eyd3OXAZgV(file2, false);
    }

    private final void Wja3o2vx62(Object obj) {
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public static C8787OooOo eyd3OXAZgV(String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        int i = C9913eyd3OXAZgV.HISPj7KHQ7;
        ? obj = new Object();
        obj.o0000OOo(str);
        return C9913eyd3OXAZgV.OooO00o(obj, z);
    }

    public C8507R7N8DF4OVS HISPj7KHQ7(C8439OooO0o0 oooO0o0) {
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OyIbF7L6XB(SharingCommand.START, 10);
    }

    public void accept(Object obj) {
        switch (this.o0000OO0) {
            case 7:
                return;
            case 9:
                DxDJysLV5r.OooOOo(new OnErrorNotImplementedException((Throwable) obj));
                return;
            case 11:
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
                return;
            default:
                C8252OooO0OO.OooOo00(new io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException((Throwable) obj));
                return;
        }
    }

    public Object apply(Object obj) {
        return obj;
    }

    public boolean test(Object obj) {
        return true;
    }

    public String toString() {
        switch (this.o0000OO0) {
            case 7:
                return "EmptyConsumer";
            case 8:
                return "IdentityFunction";
            case 14:
                return "SharingStarted.Eagerly";
            default:
                return super.toString();
        }
    }
}
