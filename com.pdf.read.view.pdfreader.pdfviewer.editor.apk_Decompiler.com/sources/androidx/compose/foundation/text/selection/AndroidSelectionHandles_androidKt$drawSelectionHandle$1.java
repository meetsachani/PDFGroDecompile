package androidx.compose.foundation.text.selection;

import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.draw.HISPj7KHQ7;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000O0.Wja3o2vx62;
import oOOO0O0O.o00000O0.cWbN6pumKk;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o00000Oo.C1096OooOOo0;
import oOOO0O0O.o00000Oo.OooO00o;
import oOOO0O0O.o0000Ooo.C1277BsUTWEAMAI;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00Oo0.OooOOOO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AndroidSelectionHandles_androidKt$drawSelectionHandle$1 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ ResolvedTextDirection $direction;
    final /* synthetic */ boolean $handlesCrossed;
    final /* synthetic */ boolean $isStartHandle;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidSelectionHandles_androidKt$drawSelectionHandle$1(boolean z, ResolvedTextDirection resolvedTextDirection, boolean z2) {
        super(3);
        this.$isStartHandle = z;
        this.$direction = resolvedTextDirection;
        this.$handlesCrossed = z2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-1538687176);
        final long Wja3o2vx62 = ((OooOOOO) dxDJysLV5r.OooOOOO(OyIbF7L6XB.Wja3o2vx62())).Wja3o2vx62();
        final boolean z = this.$isStartHandle;
        final ResolvedTextDirection resolvedTextDirection = this.$direction;
        final boolean z2 = this.$handlesCrossed;
        OooO0O0 OoooO0O = oooO0O0.OoooO0O(HISPj7KHQ7.Wja3o2vx62(new Function1<Wja3o2vx62, cWbN6pumKk>() {
            public final cWbN6pumKk invoke(Wja3o2vx62 wja3o2vx62) {
                ColorFilter colorFilter;
                C8255OooO0o0.OooOOO0(wja3o2vx62, "$this$drawWithCache");
                final C1096OooOOo0 SJowARcXwM = HISPj7KHQ7.SJowARcXwM(wja3o2vx62, R7N8DF4OVS.cWbN6pumKk(wja3o2vx62.SJowARcXwM()) / 2.0f);
                long j = Wja3o2vx62;
                int OooOOo0 = true & true ? OooO00o.SrcIn : 0;
                if (Build.VERSION.SDK_INT >= 29) {
                    colorFilter = oOOO0O0O.o00000Oo.OooO0O0.HISPj7KHQ7.HISPj7KHQ7(j, OooOOo0);
                } else {
                    colorFilter = new PorterDuffColorFilter(C6676OooO0o.o0000O00(j), SJowARcXwM.Oooo0OO(OooOOo0));
                }
                final C1093OooOO0o oooOO0o = new C1093OooOO0o(colorFilter);
                final boolean z = z;
                final ResolvedTextDirection resolvedTextDirection = resolvedTextDirection;
                final boolean z2 = z2;
                return wja3o2vx62.Wja3o2vx62(new Function1<C1277BsUTWEAMAI, Unit>() {
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((C1277BsUTWEAMAI) obj);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002c, code lost:
                        if (r4 == false) goto L_0x0034;
                     */
                    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0032, code lost:
                        if (r4 != false) goto L_0x0034;
                     */
                    /* JADX WARNING: Code restructure failed: missing block: B:4:0x001c, code lost:
                        if (r4 == false) goto L_0x0041;
                     */
                    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0022, code lost:
                        if (r4 != false) goto L_0x0041;
                     */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public final void invoke(oOOO0O0O.o0000Ooo.C1277BsUTWEAMAI r13) {
                        /*
                            r12 = this;
                            java.lang.String r1 = "$this$onDrawWithContent"
                            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r1)
                            r1 = r13
                            oOOO0O0O.o0000OOo.OooO0oO r1 = (oOOO0O0O.o0000OOo.C1200OooO0oO) r1
                            r1.DxDJysLV5r()
                            boolean r2 = r2
                            androidx.compose.ui.text.style.ResolvedTextDirection r3 = r3
                            boolean r4 = r4
                            java.lang.String r5 = "direction"
                            if (r2 == 0) goto L_0x0025
                            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r5)
                            androidx.compose.ui.text.style.ResolvedTextDirection r2 = androidx.compose.ui.text.style.ResolvedTextDirection.Ltr
                            if (r3 != r2) goto L_0x001e
                            if (r4 == 0) goto L_0x0041
                        L_0x001e:
                            androidx.compose.ui.text.style.ResolvedTextDirection r2 = androidx.compose.ui.text.style.ResolvedTextDirection.Rtl
                            if (r3 != r2) goto L_0x0034
                            if (r4 == 0) goto L_0x0034
                            goto L_0x0041
                        L_0x0025:
                            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r5)
                            androidx.compose.ui.text.style.ResolvedTextDirection r2 = androidx.compose.ui.text.style.ResolvedTextDirection.Ltr
                            if (r3 != r2) goto L_0x002e
                            if (r4 == 0) goto L_0x0034
                        L_0x002e:
                            androidx.compose.ui.text.style.ResolvedTextDirection r2 = androidx.compose.ui.text.style.ResolvedTextDirection.Rtl
                            if (r3 != r2) goto L_0x0041
                            if (r4 == 0) goto L_0x0041
                        L_0x0034:
                            oOOO0O0O.o00000Oo.OooOOo0 r1 = r5
                            oOOO0O0O.o00000Oo.OooOO0o r4 = r6
                            r5 = 46
                            r2 = 0
                            r0 = r13
                            oOOO0O0O.o0000Ooo.C1286SJowARcXwM.OooOOO0(r0, r1, r2, r4, r5)
                            goto L_0x007c
                        L_0x0041:
                            oOOO0O0O.o00000Oo.OooOOo0 r2 = r5
                            oOOO0O0O.o00000Oo.OooOO0o r4 = r6
                            long r5 = r1.OoooOOO()
                            oOOO0O0O.o0000Ooo.R7N8DF4OVS r1 = r1.OoooO0()
                            r7 = r1
                            oOOO0O0O.o0000Ooo.Wja3o2vx62 r7 = (oOOO0O0O.o0000Ooo.C1287Wja3o2vx62) r7
                            long r8 = r7.Wja3o2vx62()
                            oOOO0O0O.o00000Oo.OooO0o r1 = r7.HISPj7KHQ7()
                            r1.OooO0OO()
                            oOOO0O0O.o0000Ooo.OooO00o r1 = r7.eyd3OXAZgV()
                            com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV r1 = (com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV) r1
                            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
                            r10 = 1065353216(0x3f800000, float:1.0)
                            r1.OooOOO(r3, r10, r5)
                            r5 = 46
                            r10 = 0
                            r0 = r13
                            r1 = r2
                            r2 = r10
                            oOOO0O0O.o0000Ooo.C1286SJowARcXwM.OooOOO0(r0, r1, r2, r4, r5)
                            oOOO0O0O.o00000Oo.OooO0o r0 = r7.HISPj7KHQ7()
                            r0.OyIbF7L6XB()
                            r7.DxDJysLV5r(r8)
                        L_0x007c:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1.AnonymousClass1.AnonymousClass1.invoke(oOOO0O0O.o0000Ooo.BsUTWEAMAI):void");
                    }
                });
            }
        }));
        dxDJysLV5r.OooOo(false);
        return OoooO0O;
    }
}
