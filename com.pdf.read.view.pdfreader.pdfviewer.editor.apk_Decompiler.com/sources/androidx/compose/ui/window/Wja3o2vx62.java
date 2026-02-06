package androidx.compose.ui.window;

import android.view.View;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.internal.HISPj7KHQ7;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.OooO0O0;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000O00.DxDJysLV5r;
import oOOO0O0O.o000O00.R7N8DF4OVS;
import oOOO0O0O.o000OOo.C1439BsUTWEAMAI;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3057OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class Wja3o2vx62 {
    public static final void HISPj7KHQ7(Function0 function0, DxDJysLV5r dxDJysLV5r, Function2 function2, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        int i3;
        DxDJysLV5r dxDJysLV5r2;
        DxDJysLV5r dxDJysLV5r3;
        DxDJysLV5r dxDJysLV5r4;
        Object OooooOo;
        int i4;
        Function0 function02 = function0;
        Function2 function22 = function2;
        int i5 = i;
        C8255OooO0o0.OooOOO0(function02, "onDismissRequest");
        C8255OooO0o0.OooOOO0(function22, "content");
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r5 = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r5.o0ooOOo(-2032877254);
        if ((i2 & 1) != 0) {
            i3 = i5 | 6;
        } else if ((i5 & 14) == 0) {
            i3 = (dxDJysLV5r5.OooO0oO(function02) ? 4 : 2) | i5;
        } else {
            i3 = i5;
        }
        if ((i5 & 112) == 0) {
            if ((i2 & 2) == 0) {
                dxDJysLV5r2 = dxDJysLV5r;
                if (dxDJysLV5r5.OooO0oO(dxDJysLV5r2)) {
                    i4 = 32;
                    i3 |= i4;
                }
            } else {
                dxDJysLV5r2 = dxDJysLV5r;
            }
            i4 = 16;
            i3 |= i4;
        } else {
            dxDJysLV5r2 = dxDJysLV5r;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i5 & 896) == 0) {
            i3 |= dxDJysLV5r5.OooO0oO(function22) ? 256 : 128;
        }
        if ((i3 & 731) != 146 || !dxDJysLV5r5.OoooO0()) {
            dxDJysLV5r5.o00O0O();
            if ((i5 & 1) != 0 && !dxDJysLV5r5.Oooo0oO()) {
                dxDJysLV5r5.o0OoOo0();
                int i6 = i2 & 2;
            } else if ((i2 & 2) != 0) {
                dxDJysLV5r4 = new DxDJysLV5r();
                dxDJysLV5r5.OooOoO0();
                View view = (View) dxDJysLV5r5.OooOOOO(AndroidCompositionLocals_androidKt.cWbN6pumKk());
                C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r5.OooOOOO(OooO0O0.BsUTWEAMAI());
                LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r5.OooOOOO(OooO0O0.OooO00o());
                C3057OyIbF7L6XB OooO0OO = dxDJysLV5r5.OooO0OO();
                C3036Oooo0oO OyIbF7L6XB = BsUTWEAMAI.OyIbF7L6XB(function22, dxDJysLV5r5);
                UUID uuid = (UUID) androidx.compose.runtime.saveable.Wja3o2vx62.Wja3o2vx62(new Object[0], (C1439BsUTWEAMAI) null, AndroidDialog_androidKt$Dialog$dialogId$1.INSTANCE, dxDJysLV5r5, 3080, 6);
                dxDJysLV5r5.o0ooOO0(511388516);
                boolean OooO0oO = dxDJysLV5r5.OooO0oO(view) | dxDJysLV5r5.OooO0oO(wja3o2vx62);
                OooooOo = dxDJysLV5r5.OooooOo();
                if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                    C8255OooO0o0.OooOO0o(uuid, "dialogId");
                    UUID uuid2 = uuid;
                    C1491Wja3o2vx62 wja3o2vx622 = wja3o2vx62;
                    R7N8DF4OVS r7n8df4ovs = r0;
                    R7N8DF4OVS r7n8df4ovs2 = new R7N8DF4OVS(function0, dxDJysLV5r4, view, layoutDirection, wja3o2vx622, uuid2);
                    r7n8df4ovs.eyd3OXAZgV(OooO0OO, new HISPj7KHQ7(488261145, new AndroidDialog_androidKt$Dialog$dialog$1$1$1(OyIbF7L6XB), true));
                    dxDJysLV5r5.o000000(r7n8df4ovs);
                    OooooOo = r7n8df4ovs;
                }
                dxDJysLV5r5.OooOo(false);
                R7N8DF4OVS r7n8df4ovs3 = (R7N8DF4OVS) OooooOo;
                C3017OooOo.Wja3o2vx62(r7n8df4ovs3, new AndroidDialog_androidKt$Dialog$1(r7n8df4ovs3), dxDJysLV5r5);
                dxDJysLV5r5.OooooO0(new AndroidDialog_androidKt$Dialog$2(r7n8df4ovs3, function02, dxDJysLV5r4, layoutDirection));
                dxDJysLV5r3 = dxDJysLV5r4;
            }
            dxDJysLV5r4 = dxDJysLV5r2;
            dxDJysLV5r5.OooOoO0();
            View view2 = (View) dxDJysLV5r5.OooOOOO(AndroidCompositionLocals_androidKt.cWbN6pumKk());
            C1491Wja3o2vx62 wja3o2vx623 = (C1491Wja3o2vx62) dxDJysLV5r5.OooOOOO(OooO0O0.BsUTWEAMAI());
            LayoutDirection layoutDirection2 = (LayoutDirection) dxDJysLV5r5.OooOOOO(OooO0O0.OooO00o());
            C3057OyIbF7L6XB OooO0OO2 = dxDJysLV5r5.OooO0OO();
            C3036Oooo0oO OyIbF7L6XB2 = BsUTWEAMAI.OyIbF7L6XB(function22, dxDJysLV5r5);
            UUID uuid3 = (UUID) androidx.compose.runtime.saveable.Wja3o2vx62.Wja3o2vx62(new Object[0], (C1439BsUTWEAMAI) null, AndroidDialog_androidKt$Dialog$dialogId$1.INSTANCE, dxDJysLV5r5, 3080, 6);
            dxDJysLV5r5.o0ooOO0(511388516);
            boolean OooO0oO2 = dxDJysLV5r5.OooO0oO(view2) | dxDJysLV5r5.OooO0oO(wja3o2vx623);
            OooooOo = dxDJysLV5r5.OooooOo();
            C8255OooO0o0.OooOO0o(uuid3, "dialogId");
            UUID uuid22 = uuid3;
            C1491Wja3o2vx62 wja3o2vx6222 = wja3o2vx623;
            R7N8DF4OVS r7n8df4ovs4 = r7n8df4ovs2;
            R7N8DF4OVS r7n8df4ovs22 = new R7N8DF4OVS(function0, dxDJysLV5r4, view2, layoutDirection2, wja3o2vx6222, uuid22);
            r7n8df4ovs4.eyd3OXAZgV(OooO0OO2, new HISPj7KHQ7(488261145, new AndroidDialog_androidKt$Dialog$dialog$1$1$1(OyIbF7L6XB2), true));
            dxDJysLV5r5.o000000(r7n8df4ovs4);
            OooooOo = r7n8df4ovs4;
            dxDJysLV5r5.OooOo(false);
            R7N8DF4OVS r7n8df4ovs32 = (R7N8DF4OVS) OooooOo;
            C3017OooOo.Wja3o2vx62(r7n8df4ovs32, new AndroidDialog_androidKt$Dialog$1(r7n8df4ovs32), dxDJysLV5r5);
            dxDJysLV5r5.OooooO0(new AndroidDialog_androidKt$Dialog$2(r7n8df4ovs32, function02, dxDJysLV5r4, layoutDirection2));
            dxDJysLV5r3 = dxDJysLV5r4;
        } else {
            dxDJysLV5r5.o0OoOo0();
            dxDJysLV5r3 = dxDJysLV5r2;
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r5.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new AndroidDialog_androidKt$Dialog$3(function0, dxDJysLV5r3, function2, i, i2));
        }
    }

    public static final void Wja3o2vx62(oOOO0O0O.o000000o.OooO0O0 oooO0O0, Function2 function2, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        int i3;
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-1177876616);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (dxDJysLV5r.OooO0oO(oooO0O0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function2) ? 32 : 16;
        }
        if ((i3 & 91) != 18 || !dxDJysLV5r.OoooO0()) {
            if (i4 != 0) {
                oooO0O0 = OyIbF7L6XB.o0000OO0;
            }
            HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
            C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) C2371HISPj7KHQ7.R7N8DF4OVS(dxDJysLV5r, -1323940314);
            LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r.OooOOOO(OooO0O0.OooO00o());
            o00O0O o00o0o = (o00O0O) dxDJysLV5r.OooOOOO(OooO0O0.OooO0o0());
            C1197HISPj7KHQ7.cWbN6pumKk.getClass();
            Function0 HISPj7KHQ7 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
            HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(oooO0O0);
            int i5 = (((((i3 << 3) & 112) | ((i3 >> 3) & 14)) << 9) & 7168) | 6;
            if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                dxDJysLV5r.o0OOO0o();
                if (dxDJysLV5r.Oooo()) {
                    dxDJysLV5r.OooOOOo(HISPj7KHQ7);
                } else {
                    dxDJysLV5r.o00000();
                }
                dxDJysLV5r.OooOOoo();
                BsUTWEAMAI.OooO00o(hISPj7KHQ7, androidx.compose.ui.node.HISPj7KHQ7.DxDJysLV5r(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(wja3o2vx62, androidx.compose.ui.node.HISPj7KHQ7.Wja3o2vx62(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(layoutDirection, androidx.compose.ui.node.HISPj7KHQ7.eyd3OXAZgV(), dxDJysLV5r);
                BsUTWEAMAI.OooO00o(o00o0o, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                dxDJysLV5r.OooOo0o();
                C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                OooOOO0.OooOO0o((i5 >> 9) & 14, function2, dxDJysLV5r, false, true);
                dxDJysLV5r.OooOo(false);
            } else {
                eyd3OXAZgV.OooOO0();
                throw null;
            }
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new AndroidDialog_androidKt$DialogLayout$2(oooO0O0, function2, i, i2));
        }
    }
}
