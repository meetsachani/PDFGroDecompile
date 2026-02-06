package androidx.compose.ui.platform;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o0000Oo0.C1246Oooo0oO;
import oOOO0O0O.o0000Oo0.C1247Oooo0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: androidx.compose.ui.platform.OooO0Oo  reason: case insensitive filesystem */
public abstract class C0348OooO0Oo {
    private static final Function1<C1247Oooo0oo, Unit> NoInspectorInfo = InspectableValueKt$NoInspectorInfo$1.INSTANCE;
    private static boolean isDebugInspectorInfoEnabled;

    public static final Function1 HISPj7KHQ7() {
        return NoInspectorInfo;
    }

    public static final OooO0O0 Wja3o2vx62(OooO0O0 oooO0O0, Function1 function1, OooO0O0 oooO0O02) {
        C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
        C8255OooO0o0.OooOOO0(function1, "inspectorInfo");
        C8255OooO0o0.OooOOO0(oooO0O02, "wrapped");
        C1246Oooo0oO oooo0oO = new C1246Oooo0oO(function1);
        return oooO0O0.OoooO0O(oooo0oO).OoooO0O(oooO0O02).OoooO0O(oooo0oO.R7N8DF4OVS());
    }

    public static final boolean eyd3OXAZgV() {
        return isDebugInspectorInfoEnabled;
    }
}
