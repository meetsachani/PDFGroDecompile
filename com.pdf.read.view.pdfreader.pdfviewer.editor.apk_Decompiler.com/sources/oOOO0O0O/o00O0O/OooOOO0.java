package oOOO0O0O.o00O0O;

import androidx.compose.ui.text.input.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOOO0 {
    private boolean forceNextSnapshot;
    private Long lastSnapshot;
    private final int maxStoredCharacters = DefaultOggSeeker.MATCH_BYTE_RANGE;
    private C2065OooOO0o redoStack;
    private int storedCharacters;
    private C2065OooOO0o undoStack;

    public static void DxDJysLV5r(OooOOO0 oooOOO0, Wja3o2vx62 wja3o2vx62) {
        long currentTimeMillis = System.currentTimeMillis();
        oooOOO0.getClass();
        C8255OooO0o0.OooOOO0(wja3o2vx62, "value");
        if (!oooOOO0.forceNextSnapshot) {
            Long l = oooOOO0.lastSnapshot;
            if (currentTimeMillis <= (l != null ? l.longValue() : 0) + ((long) OooOOO.HISPj7KHQ7())) {
                return;
            }
        }
        oooOOO0.lastSnapshot = Long.valueOf(currentTimeMillis);
        oooOOO0.Wja3o2vx62(wja3o2vx62);
    }

    public final Wja3o2vx62 BsUTWEAMAI() {
        C2065OooOO0o HISPj7KHQ7;
        C2065OooOO0o oooOO0o = this.undoStack;
        if (oooOO0o == null || (HISPj7KHQ7 = oooOO0o.HISPj7KHQ7()) == null) {
            return null;
        }
        this.undoStack = HISPj7KHQ7;
        this.storedCharacters -= oooOO0o.Wja3o2vx62().R7N8DF4OVS().length();
        this.redoStack = new C2065OooOO0o(this.redoStack, oooOO0o.Wja3o2vx62());
        return HISPj7KHQ7.Wja3o2vx62();
    }

    public final void HISPj7KHQ7() {
        this.forceNextSnapshot = true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0076 A[LOOP:0: B:25:0x0066->B:31:0x0076, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x007b A[EDGE_INSN: B:34:0x007b->B:32:0x007b ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(androidx.compose.ui.text.input.Wja3o2vx62 r4) {
        /*
            r3 = this;
            java.lang.String r0 = "value"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            r0 = 0
            r3.forceNextSnapshot = r0
            oOOO0O0O.o00O0O.OooOO0o r0 = r3.undoStack
            r1 = 0
            if (r0 == 0) goto L_0x0012
            androidx.compose.ui.text.input.Wja3o2vx62 r0 = r0.Wja3o2vx62()
            goto L_0x0013
        L_0x0012:
            r0 = r1
        L_0x0013:
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L_0x001a
            return
        L_0x001a:
            java.lang.String r0 = r4.R7N8DF4OVS()
            oOOO0O0O.o00O0O.OooOO0o r2 = r3.undoStack
            if (r2 == 0) goto L_0x002d
            androidx.compose.ui.text.input.Wja3o2vx62 r2 = r2.Wja3o2vx62()
            if (r2 == 0) goto L_0x002d
            java.lang.String r2 = r2.R7N8DF4OVS()
            goto L_0x002e
        L_0x002d:
            r2 = r1
        L_0x002e:
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r2)
            if (r0 == 0) goto L_0x003d
            oOOO0O0O.o00O0O.OooOO0o r0 = r3.undoStack
            if (r0 != 0) goto L_0x0039
            goto L_0x003c
        L_0x0039:
            r0.DxDJysLV5r(r4)
        L_0x003c:
            return
        L_0x003d:
            oOOO0O0O.o00O0O.OooOO0o r0 = r3.undoStack
            oOOO0O0O.o00O0O.OooOO0o r2 = new oOOO0O0O.o00O0O.OooOO0o
            r2.<init>(r0, r4)
            r3.undoStack = r2
            r3.redoStack = r1
            int r0 = r3.storedCharacters
            java.lang.String r4 = r4.R7N8DF4OVS()
            int r4 = r4.length()
            int r4 = r4 + r0
            r3.storedCharacters = r4
            int r0 = r3.maxStoredCharacters
            if (r4 <= r0) goto L_0x0081
            oOOO0O0O.o00O0O.OooOO0o r4 = r3.undoStack
            if (r4 == 0) goto L_0x0062
            oOOO0O0O.o00O0O.OooOO0o r0 = r4.HISPj7KHQ7()
            goto L_0x0063
        L_0x0062:
            r0 = r1
        L_0x0063:
            if (r0 != 0) goto L_0x0066
            goto L_0x0081
        L_0x0066:
            if (r4 == 0) goto L_0x0073
            oOOO0O0O.o00O0O.OooOO0o r0 = r4.HISPj7KHQ7()
            if (r0 == 0) goto L_0x0073
            oOOO0O0O.o00O0O.OooOO0o r0 = r0.HISPj7KHQ7()
            goto L_0x0074
        L_0x0073:
            r0 = r1
        L_0x0074:
            if (r0 == 0) goto L_0x007b
            oOOO0O0O.o00O0O.OooOO0o r4 = r4.HISPj7KHQ7()
            goto L_0x0066
        L_0x007b:
            if (r4 != 0) goto L_0x007e
            goto L_0x0081
        L_0x007e:
            r4.eyd3OXAZgV()
        L_0x0081:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0O.OooOOO0.Wja3o2vx62(androidx.compose.ui.text.input.Wja3o2vx62):void");
    }

    public final Wja3o2vx62 eyd3OXAZgV() {
        C2065OooOO0o oooOO0o = this.redoStack;
        if (oooOO0o == null) {
            return null;
        }
        this.redoStack = oooOO0o.HISPj7KHQ7();
        this.undoStack = new C2065OooOO0o(this.undoStack, oooOO0o.Wja3o2vx62());
        this.storedCharacters = oooOO0o.Wja3o2vx62().R7N8DF4OVS().length() + this.storedCharacters;
        return oooOO0o.Wja3o2vx62();
    }
}
