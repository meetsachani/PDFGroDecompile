package oOOO0O0O.o00oO0o;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.ComposeRuntimeError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6937OooO0Oo;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oO0o.OooO0O0  reason: case insensitive filesystem */
public abstract class C3000OooO0O0 {
    /* access modifiers changed from: private */
    public static final Comparator<C3027OooOooO> InvalidationLocationAscending = new C6937OooO0Oo(16);
    private static final Object compositionLocalMap = new C3029Oooo("compositionLocalMap");
    private static C3010OooOOO compositionTracer = null;
    private static final int defaultsKey = -127;
    private static final int invalidGroupLocation = -2;
    private static final Object invocation = new C3029Oooo(IronSourceConstants.EVENTS_PROVIDER);
    private static final int nodeKey = 125;
    private static final Object provider = new C3029Oooo(IronSourceConstants.EVENTS_PROVIDER);
    private static final Object providerMaps = new C3029Oooo("providers");
    private static final Object providerValues = new C3029Oooo("providerValues");
    private static final Object reference = new C3029Oooo("reference");
    private static final int rootKey = 100;

    public static final void BsUTWEAMAI(String str) {
        throw new ComposeRuntimeError(OooOOO0.OooO00o("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void DxDJysLV5r(String str) {
        throw new ComposeRuntimeError(OooOOO0.OooO00o("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final Object OooO00o() {
        return providerMaps;
    }

    public static final Object OooO0O0() {
        return reference;
    }

    public static final void OooO0OO(C3066o00o0O o00o0o, C3003OooO0o oooO0o) {
        int i;
        int i2;
        int OooOOO = o00o0o.OooOOO(o00o0o.OooOooO(o00o0o.Oooo00O(o00o0o.OooOo0o()) + o00o0o.OooOo0o()), o00o0o.groups);
        for (int OooOOO2 = o00o0o.OooOOO(o00o0o.OooOooO(o00o0o.OooOo0o()), o00o0o.groups); OooOOO2 < OooOOO; OooOOO2++) {
            Object obj = o00o0o.slots[o00o0o.OooOOOO(OooOOO2)];
            if (obj instanceof C3056Ooooooo) {
                int OooOoOO = o00o0o.OooOoOO() - OooOOO2;
                C3056Ooooooo ooooooo = (C3056Ooooooo) obj;
                C3060Wja3o2vx62 HISPj7KHQ7 = ooooooo.HISPj7KHQ7();
                if (HISPj7KHQ7 == null || !HISPj7KHQ7.Wja3o2vx62()) {
                    i2 = -1;
                    i = -1;
                } else {
                    i2 = o00o0o.OooO(HISPj7KHQ7);
                    i = o00o0o.OooOoOO() - o00o0o.o0OoOo0(i2);
                }
                oooO0o.BsUTWEAMAI(ooooooo.Wja3o2vx62(), OooOoOO, i2, i);
            }
            if (obj instanceof C0346OooO0Oo) {
                ((C0346OooO0Oo) obj).OooOOO();
            }
        }
        o00o0o.OoooOoO();
    }

    public static final void OooO0Oo(boolean z) {
        if (!z) {
            DxDJysLV5r("Check failed");
            throw null;
        }
    }

    public static final Object OyIbF7L6XB() {
        return provider;
    }

    public static final int R7N8DF4OVS(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int OooOOo = C8255OooO0o0.OooOOo(((C3027OooOooO) list.get(i3)).Wja3o2vx62(), i);
            if (OooOOo < 0) {
                i2 = i3 + 1;
            } else if (OooOOo <= 0) {
                return i3;
            } else {
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final Object SJowARcXwM() {
        return invocation;
    }

    public static final void Wja3o2vx62(int i, int i2, List list) {
        int R7N8DF4OVS = R7N8DF4OVS(i, list);
        if (R7N8DF4OVS < 0) {
            R7N8DF4OVS = -(R7N8DF4OVS + 1);
        }
        while (R7N8DF4OVS < list.size() && ((C3027OooOooO) list.get(R7N8DF4OVS)).Wja3o2vx62() < i2) {
            list.remove(R7N8DF4OVS);
        }
    }

    public static final Object cWbN6pumKk() {
        return compositionLocalMap;
    }

    public static final void eyd3OXAZgV(C3071ooOO oooo, ArrayList arrayList, int i) {
        if (oooo.OooOoOO(i)) {
            arrayList.add(oooo.OooOoo(i));
            return;
        }
        int i2 = i + 1;
        int OooOo0O = oooo.OooOo0O(i) + i;
        while (i2 < OooOo0O) {
            eyd3OXAZgV(oooo, arrayList, i2);
            i2 += oooo.OooOo0O(i2);
        }
    }
}
