package androidx.compose.ui.focus;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000O.BsUTWEAMAI;
import oOOO0O0O.o00000O.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

public final class eyd3OXAZgV implements BsUTWEAMAI {
    public LayoutDirection HISPj7KHQ7;
    private final DxDJysLV5r focusModifier;
    private final OooO0O0 modifier;

    public eyd3OXAZgV() {
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(FocusStateImpl.Inactive);
        this.focusModifier = dxDJysLV5r;
        this.modifier = BsUTWEAMAI.Wja3o2vx62(OyIbF7L6XB.o0000OO0, dxDJysLV5r);
    }

    /* JADX WARNING: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean BsUTWEAMAI(int r9) {
        /*
            r8 = this;
            androidx.compose.ui.focus.DxDJysLV5r r0 = r8.focusModifier
            androidx.compose.ui.focus.DxDJysLV5r r0 = oOOO0O0O.o00000O.OooOOO0.Wja3o2vx62(r0)
            r1 = 0
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            androidx.compose.ui.unit.LayoutDirection r2 = r8.HISPj7KHQ7
            java.lang.String r3 = "layoutDirection"
            r4 = 0
            if (r2 == 0) goto L_0x026e
            int r5 = oOOO0O0O.o00000O.HISPj7KHQ7.Next
            boolean r5 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r5)
            r6 = 2
            r7 = 1
            if (r5 == 0) goto L_0x0029
            oOOO0O0O.o00000O.OooO0OO r2 = r0.OooO0o0()
            oOOO0O0O.o00000O.OooO0Oo r2 = (oOOO0O0O.o00000O.C1081OooO0Oo) r2
            oOOO0O0O.o00000O.OooO0o r2 = r2.BsUTWEAMAI()
            goto L_0x011c
        L_0x0029:
            int r5 = oOOO0O0O.o00000O.HISPj7KHQ7.Previous
            boolean r5 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r5)
            if (r5 == 0) goto L_0x003f
            oOOO0O0O.o00000O.OooO0OO r2 = r0.OooO0o0()
            oOOO0O0O.o00000O.OooO0Oo r2 = (oOOO0O0O.o00000O.C1081OooO0Oo) r2
            oOOO0O0O.o00000O.OooO0o r2 = r2.R7N8DF4OVS()
            goto L_0x011c
        L_0x003f:
            int r5 = oOOO0O0O.o00000O.HISPj7KHQ7.Up
            boolean r5 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r5)
            if (r5 == 0) goto L_0x0055
            oOOO0O0O.o00000O.OooO0OO r2 = r0.OooO0o0()
            oOOO0O0O.o00000O.OooO0Oo r2 = (oOOO0O0O.o00000O.C1081OooO0Oo) r2
            oOOO0O0O.o00000O.OooO0o r2 = r2.OyIbF7L6XB()
            goto L_0x011c
        L_0x0055:
            int r5 = oOOO0O0O.o00000O.HISPj7KHQ7.Down
            boolean r5 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r5)
            if (r5 == 0) goto L_0x006b
            oOOO0O0O.o00000O.OooO0OO r2 = r0.OooO0o0()
            oOOO0O0O.o00000O.OooO0Oo r2 = (oOOO0O0O.o00000O.C1081OooO0Oo) r2
            oOOO0O0O.o00000O.OooO0o r2 = r2.Wja3o2vx62()
            goto L_0x011c
        L_0x006b:
            int r5 = oOOO0O0O.o00000O.HISPj7KHQ7.Left
            boolean r5 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r5)
            if (r5 == 0) goto L_0x00b5
            int[] r5 = oOOO0O0O.o00000O.OooO00o.HISPj7KHQ7
            int r2 = r2.ordinal()
            r2 = r5[r2]
            if (r2 == r7) goto L_0x0092
            if (r2 != r6) goto L_0x008c
            oOOO0O0O.o00000O.OooO0OO r2 = r0.OooO0o0()
            oOOO0O0O.o00000O.OooO0Oo r2 = (oOOO0O0O.o00000O.C1081OooO0Oo) r2
            oOOO0O0O.o00000O.OooO0o r2 = r2.eyd3OXAZgV()
            goto L_0x009c
        L_0x008c:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        L_0x0092:
            oOOO0O0O.o00000O.OooO0OO r2 = r0.OooO0o0()
            oOOO0O0O.o00000O.OooO0Oo r2 = (oOOO0O0O.o00000O.C1081OooO0Oo) r2
            oOOO0O0O.o00000O.OooO0o r2 = r2.SJowARcXwM()
        L_0x009c:
            oOOO0O0O.o00000O.OooO0o r5 = oOOO0O0O.o00000O.OooO0o.Default
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r5)
            if (r5 != 0) goto L_0x00a7
            goto L_0x00a8
        L_0x00a7:
            r2 = r4
        L_0x00a8:
            if (r2 != 0) goto L_0x011c
            oOOO0O0O.o00000O.OooO0OO r2 = r0.OooO0o0()
            oOOO0O0O.o00000O.OooO0Oo r2 = (oOOO0O0O.o00000O.C1081OooO0Oo) r2
            oOOO0O0O.o00000O.OooO0o r2 = r2.DxDJysLV5r()
            goto L_0x011c
        L_0x00b5:
            int r5 = oOOO0O0O.o00000O.HISPj7KHQ7.Right
            boolean r5 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r5)
            if (r5 == 0) goto L_0x00ff
            int[] r5 = oOOO0O0O.o00000O.OooO00o.HISPj7KHQ7
            int r2 = r2.ordinal()
            r2 = r5[r2]
            if (r2 == r7) goto L_0x00dc
            if (r2 != r6) goto L_0x00d6
            oOOO0O0O.o00000O.OooO0OO r2 = r0.OooO0o0()
            oOOO0O0O.o00000O.OooO0Oo r2 = (oOOO0O0O.o00000O.C1081OooO0Oo) r2
            oOOO0O0O.o00000O.OooO0o r2 = r2.SJowARcXwM()
            goto L_0x00e6
        L_0x00d6:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        L_0x00dc:
            oOOO0O0O.o00000O.OooO0OO r2 = r0.OooO0o0()
            oOOO0O0O.o00000O.OooO0Oo r2 = (oOOO0O0O.o00000O.C1081OooO0Oo) r2
            oOOO0O0O.o00000O.OooO0o r2 = r2.eyd3OXAZgV()
        L_0x00e6:
            oOOO0O0O.o00000O.OooO0o r5 = oOOO0O0O.o00000O.OooO0o.Default
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r5)
            if (r5 != 0) goto L_0x00f1
            goto L_0x00f2
        L_0x00f1:
            r2 = r4
        L_0x00f2:
            if (r2 != 0) goto L_0x011c
            oOOO0O0O.o00000O.OooO0OO r2 = r0.OooO0o0()
            oOOO0O0O.o00000O.OooO0Oo r2 = (oOOO0O0O.o00000O.C1081OooO0Oo) r2
            oOOO0O0O.o00000O.OooO0o r2 = r2.cWbN6pumKk()
            goto L_0x011c
        L_0x00ff:
            int r2 = oOOO0O0O.o00000O.HISPj7KHQ7.In
            boolean r2 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r2)
            if (r2 == 0) goto L_0x010e
            oOOO0O0O.o00000O.OooO0o r2 = oOOO0O0O.o00000O.OooO0o.Default
            goto L_0x011c
        L_0x010e:
            int r2 = oOOO0O0O.o00000O.HISPj7KHQ7.Out
            boolean r2 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r2)
            if (r2 == 0) goto L_0x0262
            oOOO0O0O.o00000O.OooO0o r2 = oOOO0O0O.o00000O.OooO0o.Default
        L_0x011c:
            oOOO0O0O.o00000O.OooO0o r5 = oOOO0O0O.o00000O.OooO0o.Default
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r5)
            if (r5 != 0) goto L_0x012a
            r2.eyd3OXAZgV()
            return r7
        L_0x012a:
            androidx.compose.ui.focus.DxDJysLV5r r2 = r8.focusModifier
            androidx.compose.ui.unit.LayoutDirection r5 = r8.HISPj7KHQ7
            if (r5 == 0) goto L_0x025e
            androidx.compose.ui.focus.FocusManagerImpl$moveFocus$1 r3 = new androidx.compose.ui.focus.FocusManagerImpl$moveFocus$1
            r3.<init>(r0)
            java.lang.String r0 = "$this$focusSearch"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Next
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r0)
            if (r0 == 0) goto L_0x0146
            r0 = r7
            goto L_0x014e
        L_0x0146:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Previous
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r0)
        L_0x014e:
            if (r0 == 0) goto L_0x017c
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Next
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r0)
            if (r0 == 0) goto L_0x0160
            boolean r0 = androidx.compose.ui.focus.SJowARcXwM.Wja3o2vx62(r2, r3)
            goto L_0x0208
        L_0x0160:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Previous
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r0)
            if (r0 == 0) goto L_0x0170
            boolean r0 = androidx.compose.ui.focus.SJowARcXwM.HISPj7KHQ7(r2, r3)
            goto L_0x0208
        L_0x0170:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "This function should only be used for 1-D focus search"
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        L_0x017c:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Left
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r0)
            if (r0 == 0) goto L_0x0188
            r0 = r7
            goto L_0x0190
        L_0x0188:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Right
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r0)
        L_0x0190:
            if (r0 == 0) goto L_0x0194
            r0 = r7
            goto L_0x019c
        L_0x0194:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Up
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r0)
        L_0x019c:
            if (r0 == 0) goto L_0x01a0
            r0 = r7
            goto L_0x01a8
        L_0x01a0:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Down
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r0)
        L_0x01a8:
            if (r0 == 0) goto L_0x01af
            boolean r0 = androidx.compose.ui.focus.OyIbF7L6XB.SJowARcXwM(r2, r9, r3)
            goto L_0x0208
        L_0x01af:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.In
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r0)
            if (r0 == 0) goto L_0x01e1
            int[] r0 = oOOO0O0O.o00000O.C1085OooOO0o.HISPj7KHQ7
            int r4 = r5.ordinal()
            r0 = r0[r4]
            if (r0 == r7) goto L_0x01d0
            if (r0 != r6) goto L_0x01ca
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Right
            goto L_0x01d4
        L_0x01ca:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        L_0x01d0:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Left
        L_0x01d4:
            androidx.compose.ui.focus.DxDJysLV5r r2 = oOOO0O0O.o00000O.OooOOO0.Wja3o2vx62(r2)
            if (r2 == 0) goto L_0x01df
            boolean r0 = androidx.compose.ui.focus.OyIbF7L6XB.SJowARcXwM(r2, r0, r3)
            goto L_0x0208
        L_0x01df:
            r0 = r1
            goto L_0x0208
        L_0x01e1:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Out
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r0)
            if (r0 == 0) goto L_0x0252
            androidx.compose.ui.focus.DxDJysLV5r r0 = oOOO0O0O.o00000O.OooOOO0.Wja3o2vx62(r2)
            if (r0 == 0) goto L_0x01f5
            androidx.compose.ui.focus.DxDJysLV5r r4 = oOOO0O0O.o00000O.OooOOO0.eyd3OXAZgV(r0)
        L_0x01f5:
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r2)
            if (r0 != 0) goto L_0x01df
            if (r4 != 0) goto L_0x01fe
            goto L_0x01df
        L_0x01fe:
            java.lang.Object r0 = r3.invoke(r4)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
        L_0x0208:
            if (r0 != 0) goto L_0x0250
            androidx.compose.ui.focus.DxDJysLV5r r0 = r8.focusModifier
            androidx.compose.ui.focus.FocusStateImpl r0 = r0.OooO()
            boolean r0 = r0.getHasFocus()
            if (r0 == 0) goto L_0x0248
            androidx.compose.ui.focus.DxDJysLV5r r0 = r8.focusModifier
            androidx.compose.ui.focus.FocusStateImpl r0 = r0.OooO()
            boolean r0 = r0.isFocused()
            if (r0 == 0) goto L_0x0223
            goto L_0x0248
        L_0x0223:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Next
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r0)
            if (r0 == 0) goto L_0x022f
            r0 = r7
            goto L_0x0237
        L_0x022f:
            int r0 = oOOO0O0O.o00000O.HISPj7KHQ7.Previous
            boolean r0 = oOOO0O0O.o00000O.HISPj7KHQ7.OyIbF7L6XB(r9, r0)
        L_0x0237:
            if (r0 == 0) goto L_0x0248
            r8.HISPj7KHQ7(r1)
            androidx.compose.ui.focus.DxDJysLV5r r0 = r8.focusModifier
            androidx.compose.ui.focus.FocusStateImpl r0 = r0.OooO()
            boolean r0 = r0.isFocused()
            if (r0 != 0) goto L_0x024a
        L_0x0248:
            r9 = r1
            goto L_0x024e
        L_0x024a:
            boolean r9 = r8.BsUTWEAMAI(r9)
        L_0x024e:
            if (r9 == 0) goto L_0x0251
        L_0x0250:
            r1 = r7
        L_0x0251:
            return r1
        L_0x0252:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "Invalid FocusDirection"
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        L_0x025e:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r3)
            throw r4
        L_0x0262:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "invalid FocusDirection"
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        L_0x026e:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.eyd3OXAZgV.BsUTWEAMAI(int):boolean");
    }

    public final OooO0O0 DxDJysLV5r() {
        return this.modifier;
    }

    public final void HISPj7KHQ7(boolean z) {
        FocusStateImpl focusStateImpl;
        FocusStateImpl OooO = this.focusModifier.OooO();
        if (C8259OooOO0O.OooO(this.focusModifier, z)) {
            DxDJysLV5r dxDJysLV5r = this.focusModifier;
            switch (R7N8DF4OVS.HISPj7KHQ7[OooO.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    focusStateImpl = FocusStateImpl.Active;
                    break;
                case 4:
                case 5:
                    focusStateImpl = FocusStateImpl.Deactivated;
                    break;
                case 6:
                    focusStateImpl = FocusStateImpl.Inactive;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            dxDJysLV5r.OooOo00(focusStateImpl);
        }
    }

    public final void R7N8DF4OVS() {
        C8259OooOO0O.OooO(this.focusModifier, true);
    }

    public final void Wja3o2vx62() {
        C8258OooOO0.Oooo000(this.focusModifier);
    }

    public final void cWbN6pumKk() {
        if (this.focusModifier.OooO() == FocusStateImpl.Inactive) {
            this.focusModifier.OooOo00(FocusStateImpl.Active);
        }
    }

    public final DxDJysLV5r eyd3OXAZgV() {
        return C8258OooOO0.OooOOo0(this.focusModifier);
    }
}
