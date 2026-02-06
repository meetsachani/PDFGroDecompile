package oOOO0O0O.o00000O;

import androidx.compose.ui.focus.FocusStateImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000OOO.Wja3o2vx62;
import oOOO0O0O.o0000OOO.eyd3OXAZgV;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DxDJysLV5r implements eyd3OXAZgV, Wja3o2vx62 {
    private final BsUTWEAMAI children = new BsUTWEAMAI(new DxDJysLV5r[16]);
    private final BsUTWEAMAI focusModifiers = new BsUTWEAMAI(new androidx.compose.ui.focus.DxDJysLV5r[16]);
    private final Function1<OooO, Unit> onFocusEvent;
    private DxDJysLV5r parent;

    public DxDJysLV5r(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "onFocusEvent");
        this.onFocusEvent = function1;
    }

    public final void OooO0O0() {
        if (this.focusModifiers.OooO0o()) {
            this.onFocusEvent.invoke(FocusStateImpl.Inactive);
        }
    }

    /* JADX WARNING: type inference failed for: r3v5, types: [java.lang.Boolean] */
    /* JADX WARNING: type inference failed for: r3v6, types: [java.lang.Boolean] */
    /* JADX WARNING: type inference failed for: r3v7, types: [java.lang.Boolean] */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0031, code lost:
        if (r3 != null) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0033, code lost:
        r3 = java.lang.Boolean.TRUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0036, code lost:
        r4 = r5;
        r3 = java.lang.Boolean.FALSE;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0Oo() {
        /*
            r8 = this;
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r0 = r8.focusModifiers
            int r0 = r0.OooO0Oo()
            if (r0 == 0) goto L_0x0066
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L_0x0057
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r0 = r8.focusModifiers
            int r2 = r0.OooO0Oo()
            r3 = 0
            if (r2 <= 0) goto L_0x0040
            java.lang.Object[] r0 = r0.OooO0OO()
            r4 = r3
        L_0x001a:
            r5 = r0[r1]
            androidx.compose.ui.focus.DxDJysLV5r r5 = (androidx.compose.ui.focus.DxDJysLV5r) r5
            androidx.compose.ui.focus.FocusStateImpl r6 = r5.OooO()
            int[] r7 = oOOO0O0O.o00000O.eyd3OXAZgV.HISPj7KHQ7
            int r6 = r6.ordinal()
            r6 = r7[r6]
            switch(r6) {
                case 1: goto L_0x0036;
                case 2: goto L_0x0036;
                case 3: goto L_0x0036;
                case 4: goto L_0x0036;
                case 5: goto L_0x0031;
                case 6: goto L_0x002e;
                default: goto L_0x002d;
            }
        L_0x002d:
            goto L_0x0039
        L_0x002e:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            goto L_0x0039
        L_0x0031:
            if (r3 != 0) goto L_0x0039
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            goto L_0x0039
        L_0x0036:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r4 = r5
        L_0x0039:
            int r1 = r1 + 1
            if (r1 < r2) goto L_0x001a
            r0 = r3
            r3 = r4
            goto L_0x0041
        L_0x0040:
            r0 = r3
        L_0x0041:
            if (r3 == 0) goto L_0x0049
            androidx.compose.ui.focus.FocusStateImpl r1 = r3.OooO()
            if (r1 != 0) goto L_0x0068
        L_0x0049:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r1)
            if (r0 == 0) goto L_0x0054
            androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Deactivated
            goto L_0x0068
        L_0x0054:
            androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Inactive
            goto L_0x0068
        L_0x0057:
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r0 = r8.focusModifiers
            java.lang.Object[] r0 = r0.OooO0OO()
            r0 = r0[r1]
            androidx.compose.ui.focus.DxDJysLV5r r0 = (androidx.compose.ui.focus.DxDJysLV5r) r0
            androidx.compose.ui.focus.FocusStateImpl r1 = r0.OooO()
            goto L_0x0068
        L_0x0066:
            androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Inactive
        L_0x0068:
            kotlin.jvm.functions.Function1<oOOO0O0O.o00000O.OooO, kotlin.Unit> r0 = r8.onFocusEvent
            r0.invoke(r1)
            oOOO0O0O.o00000O.DxDJysLV5r r0 = r8.parent
            if (r0 == 0) goto L_0x0074
            r0.OooO0Oo()
        L_0x0074:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00000O.DxDJysLV5r.OooO0Oo():void");
    }

    public final void OooO0o(BsUTWEAMAI bsUTWEAMAI) {
        this.focusModifiers.OooOO0(bsUTWEAMAI);
        DxDJysLV5r dxDJysLV5r = this.parent;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.OooO0o(bsUTWEAMAI);
        }
    }

    public final void OooO0o0(androidx.compose.ui.focus.DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "focusModifier");
        this.focusModifiers.OooO(dxDJysLV5r);
        DxDJysLV5r dxDJysLV5r2 = this.parent;
        if (dxDJysLV5r2 != null) {
            dxDJysLV5r2.OooO0o0(dxDJysLV5r);
        }
    }

    public final void OoooOO0(oOOO0O0O.o0000OOO.DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "scope");
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) dxDJysLV5r.R7N8DF4OVS(androidx.compose.ui.focus.Wja3o2vx62.HISPj7KHQ7());
        if (!C8255OooO0o0.OooO0o(dxDJysLV5r2, this.parent)) {
            DxDJysLV5r dxDJysLV5r3 = this.parent;
            if (dxDJysLV5r3 != null) {
                dxDJysLV5r3.children.OooO(this);
                dxDJysLV5r3.OooO0o(this.focusModifiers);
            }
            this.parent = dxDJysLV5r2;
            if (dxDJysLV5r2 != null) {
                dxDJysLV5r2.children.Wja3o2vx62(this);
                dxDJysLV5r2.SJowARcXwM(this.focusModifiers);
            }
        }
        this.parent = (DxDJysLV5r) dxDJysLV5r.R7N8DF4OVS(androidx.compose.ui.focus.Wja3o2vx62.HISPj7KHQ7());
    }

    public final void R7N8DF4OVS(androidx.compose.ui.focus.DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "focusModifier");
        this.focusModifiers.Wja3o2vx62(dxDJysLV5r);
        DxDJysLV5r dxDJysLV5r2 = this.parent;
        if (dxDJysLV5r2 != null) {
            dxDJysLV5r2.R7N8DF4OVS(dxDJysLV5r);
        }
    }

    public final void SJowARcXwM(BsUTWEAMAI bsUTWEAMAI) {
        BsUTWEAMAI bsUTWEAMAI2 = this.focusModifiers;
        bsUTWEAMAI2.DxDJysLV5r(bsUTWEAMAI2.OooO0Oo(), bsUTWEAMAI);
        DxDJysLV5r dxDJysLV5r = this.parent;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.SJowARcXwM(bsUTWEAMAI);
        }
    }

    public final oOOO0O0O.o0000OOO.BsUTWEAMAI getKey() {
        return androidx.compose.ui.focus.Wja3o2vx62.HISPj7KHQ7();
    }

    public final Object getValue() {
        return this;
    }
}
