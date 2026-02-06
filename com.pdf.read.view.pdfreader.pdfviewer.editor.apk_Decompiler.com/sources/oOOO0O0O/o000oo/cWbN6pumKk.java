package oOOO0O0O.o000OO;

import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import java.util.ArrayList;
import java.util.List;

public final class cWbN6pumKk {
    private final SparseBooleanArray canHover = new SparseBooleanArray();
    private final SparseLongArray motionEventToComposePointerIdMap = new SparseLongArray();
    private long nextId;
    private final List<OooOO0O> pointers = new ArrayList();
    private int previousSource = -1;
    private int previousToolType = -1;

    /* JADX WARNING: Removed duplicated region for block: B:68:0x0160  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0186  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0197  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x01de  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01f2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o000OO.OooOO0 HISPj7KHQ7(android.view.MotionEvent r36, oOOO0O0O.o000OO.C1419OooOOo r37) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            r2 = r37
            java.lang.String r3 = "motionEvent"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r3)
            java.lang.String r3 = "positionCalculator"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)
            int r3 = r36.getActionMasked()
            r4 = 3
            if (r3 != r4) goto L_0x0023
            android.util.SparseLongArray r1 = r0.motionEventToComposePointerIdMap
            r1.clear()
            android.util.SparseBooleanArray r1 = r0.canHover
            r1.clear()
            r1 = 0
            return r1
        L_0x0023:
            int r5 = r36.getPointerCount()
            r6 = 1
            r7 = 0
            if (r5 == r6) goto L_0x002c
            goto L_0x004a
        L_0x002c:
            int r5 = r1.getToolType(r7)
            int r8 = r36.getSource()
            int r9 = r0.previousToolType
            if (r5 != r9) goto L_0x003c
            int r9 = r0.previousSource
            if (r8 == r9) goto L_0x004a
        L_0x003c:
            r0.previousToolType = r5
            r0.previousSource = r8
            android.util.SparseBooleanArray r5 = r0.canHover
            r5.clear()
            android.util.SparseLongArray r5 = r0.motionEventToComposePointerIdMap
            r5.clear()
        L_0x004a:
            int r5 = r36.getActionMasked()
            r8 = 1
            r10 = 9
            if (r5 == 0) goto L_0x0072
            r11 = 5
            if (r5 == r11) goto L_0x0072
            if (r5 == r10) goto L_0x005a
            goto L_0x0099
        L_0x005a:
            int r5 = r1.getPointerId(r7)
            android.util.SparseLongArray r11 = r0.motionEventToComposePointerIdMap
            int r11 = r11.indexOfKey(r5)
            if (r11 >= 0) goto L_0x0099
            android.util.SparseLongArray r11 = r0.motionEventToComposePointerIdMap
            long r12 = r0.nextId
            long r14 = r12 + r8
            r0.nextId = r14
            r11.put(r5, r12)
            goto L_0x0099
        L_0x0072:
            int r5 = r36.getActionIndex()
            int r11 = r1.getPointerId(r5)
            android.util.SparseLongArray r12 = r0.motionEventToComposePointerIdMap
            int r12 = r12.indexOfKey(r11)
            if (r12 >= 0) goto L_0x0099
            android.util.SparseLongArray r12 = r0.motionEventToComposePointerIdMap
            long r13 = r0.nextId
            long r6 = r13 + r8
            r0.nextId = r6
            r12.put(r11, r13)
            int r5 = r1.getToolType(r5)
            if (r5 != r4) goto L_0x0099
            android.util.SparseBooleanArray r5 = r0.canHover
            r6 = 1
            r5.put(r11, r6)
        L_0x0099:
            r5 = 10
            if (r3 == r5) goto L_0x00a5
            r6 = 7
            if (r3 == r6) goto L_0x00a5
            if (r3 != r10) goto L_0x00a3
            goto L_0x00a5
        L_0x00a3:
            r6 = 0
            goto L_0x00a6
        L_0x00a5:
            r6 = 1
        L_0x00a6:
            r7 = 8
            if (r3 != r7) goto L_0x00ac
            r11 = 1
            goto L_0x00ad
        L_0x00ac:
            r11 = 0
        L_0x00ad:
            if (r6 == 0) goto L_0x00be
            int r12 = r36.getActionIndex()
            int r12 = r1.getPointerId(r12)
            android.util.SparseBooleanArray r13 = r0.canHover
            r14 = 1
            r13.put(r12, r14)
            goto L_0x00bf
        L_0x00be:
            r14 = 1
        L_0x00bf:
            r13 = 6
            if (r3 == r14) goto L_0x00cb
            if (r3 == r13) goto L_0x00c6
            r3 = -1
            goto L_0x00cc
        L_0x00c6:
            int r3 = r36.getActionIndex()
            goto L_0x00cc
        L_0x00cb:
            r3 = 0
        L_0x00cc:
            java.util.List<oOOO0O0O.o000OO.OooOO0O> r14 = r0.pointers
            r14.clear()
            int r14 = r36.getPointerCount()
            r15 = 0
        L_0x00d6:
            if (r15 >= r14) goto L_0x0228
            java.util.List<oOOO0O0O.o000OO.OooOO0O> r12 = r0.pointers
            if (r6 != 0) goto L_0x00e9
            if (r15 == r3) goto L_0x00e9
            if (r11 == 0) goto L_0x00e6
            int r16 = r36.getButtonState()
            if (r16 == 0) goto L_0x00e9
        L_0x00e6:
            r26 = 1
            goto L_0x00eb
        L_0x00e9:
            r26 = 0
        L_0x00eb:
            int r13 = r1.getPointerId(r15)
            android.util.SparseLongArray r10 = r0.motionEventToComposePointerIdMap
            int r10 = r10.indexOfKey(r13)
            if (r10 < 0) goto L_0x0104
            android.util.SparseLongArray r13 = r0.motionEventToComposePointerIdMap
            long r17 = r13.valueAt(r10)
            r32 = r6
            r33 = r11
            r18 = r17
            goto L_0x0115
        L_0x0104:
            r32 = r6
            long r5 = r0.nextId
            r33 = r11
            long r10 = r5 + r8
            r0.nextId = r10
            android.util.SparseLongArray r10 = r0.motionEventToComposePointerIdMap
            r10.put(r13, r5)
            r18 = r5
        L_0x0115:
            float r5 = r1.getX(r15)
            float r6 = r1.getY(r15)
            long r5 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(r5, r6)
            if (r15 != 0) goto L_0x013b
            float r5 = r36.getRawX()
            float r6 = r36.getRawY()
            long r5 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(r5, r6)
            r10 = r2
            androidx.compose.ui.platform.eyd3OXAZgV r10 = (androidx.compose.ui.platform.eyd3OXAZgV) r10
            long r10 = r10.Oooo00o(r5)
        L_0x0136:
            r22 = r5
            r24 = r10
            goto L_0x015a
        L_0x013b:
            int r10 = android.os.Build.VERSION.SDK_INT
            r11 = 29
            if (r10 < r11) goto L_0x014f
            oOOO0O0O.o000OO.SJowARcXwM r5 = oOOO0O0O.o000OO.SJowARcXwM.HISPj7KHQ7
            long r5 = r5.HISPj7KHQ7(r1, r15)
            r10 = r2
            androidx.compose.ui.platform.eyd3OXAZgV r10 = (androidx.compose.ui.platform.eyd3OXAZgV) r10
            long r10 = r10.Oooo00o(r5)
            goto L_0x0136
        L_0x014f:
            r10 = r2
            androidx.compose.ui.platform.eyd3OXAZgV r10 = (androidx.compose.ui.platform.eyd3OXAZgV) r10
            long r10 = r10.OooOOo(r5)
            r24 = r5
            r22 = r10
        L_0x015a:
            int r5 = r1.getToolType(r15)
            if (r5 == 0) goto L_0x0186
            r6 = 1
            if (r5 == r6) goto L_0x0181
            r10 = 2
            if (r5 == r10) goto L_0x017c
            if (r5 == r4) goto L_0x0177
            r10 = 4
            if (r5 == r10) goto L_0x0172
            int r5 = oOOO0O0O.o000OO.C1420OooOOo0.Unknown
        L_0x016f:
            r27 = r5
            goto L_0x018b
        L_0x0172:
            int r5 = oOOO0O0O.o000OO.C1420OooOOo0.Eraser
            goto L_0x016f
        L_0x0177:
            int r5 = oOOO0O0O.o000OO.C1420OooOOo0.Mouse
            goto L_0x016f
        L_0x017c:
            int r5 = oOOO0O0O.o000OO.C1420OooOOo0.Stylus
            goto L_0x016f
        L_0x0181:
            int r5 = oOOO0O0O.o000OO.C1420OooOOo0.Touch
            goto L_0x016f
        L_0x0186:
            int r5 = oOOO0O0O.o000OO.C1420OooOOo0.Unknown
            goto L_0x016f
        L_0x018b:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r10 = r36.getHistorySize()
            r11 = 0
        L_0x0195:
            if (r11 >= r10) goto L_0x01d6
            float r13 = r1.getHistoricalX(r15, r11)
            float r4 = r1.getHistoricalY(r15, r11)
            boolean r20 = java.lang.Float.isInfinite(r13)
            if (r20 != 0) goto L_0x01ca
            boolean r20 = java.lang.Float.isNaN(r13)
            if (r20 != 0) goto L_0x01ca
            boolean r20 = java.lang.Float.isInfinite(r4)
            if (r20 != 0) goto L_0x01ca
            boolean r20 = java.lang.Float.isNaN(r4)
            if (r20 != 0) goto L_0x01ca
            oOOO0O0O.o000OO.DxDJysLV5r r6 = new oOOO0O0O.o000OO.DxDJysLV5r
            long r8 = r1.getHistoricalEventTime(r11)
            r34 = r3
            long r2 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(r13, r4)
            r6.<init>(r8, r2)
            r5.add(r6)
            goto L_0x01cc
        L_0x01ca:
            r34 = r3
        L_0x01cc:
            int r11 = r11 + 1
            r2 = r37
            r3 = r34
            r4 = 3
            r8 = 1
            goto L_0x0195
        L_0x01d6:
            r34 = r3
            int r2 = r36.getActionMasked()
            if (r2 != r7) goto L_0x01f2
            r2 = 10
            float r3 = r1.getAxisValue(r2)
            r4 = 9
            float r6 = r1.getAxisValue(r4)
            float r6 = -r6
            long r8 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(r3, r6)
        L_0x01ef:
            r30 = r8
            goto L_0x01fb
        L_0x01f2:
            r2 = 10
            r4 = 9
            long r8 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
            goto L_0x01ef
        L_0x01fb:
            android.util.SparseBooleanArray r3 = r0.canHover
            int r6 = r1.getPointerId(r15)
            r8 = 0
            boolean r28 = r3.get(r6, r8)
            oOOO0O0O.o000OO.OooOO0O r3 = new oOOO0O0O.o000OO.OooOO0O
            long r20 = r36.getEventTime()
            r17 = r3
            r29 = r5
            r17.<init>(r18, r20, r22, r24, r26, r27, r28, r29, r30)
            r12.add(r3)
            int r15 = r15 + 1
            r5 = r2
            r10 = r4
            r6 = r32
            r11 = r33
            r3 = r34
            r4 = 3
            r8 = 1
            r13 = 6
            r2 = r37
            goto L_0x00d6
        L_0x0228:
            int r2 = r36.getActionMasked()
            r3 = 1
            if (r2 == r3) goto L_0x0234
            r3 = 6
            if (r2 == r3) goto L_0x0234
            r8 = 0
            goto L_0x024f
        L_0x0234:
            int r2 = r36.getActionIndex()
            int r2 = r1.getPointerId(r2)
            android.util.SparseBooleanArray r3 = r0.canHover
            r8 = 0
            boolean r3 = r3.get(r2, r8)
            if (r3 != 0) goto L_0x024f
            android.util.SparseLongArray r3 = r0.motionEventToComposePointerIdMap
            r3.delete(r2)
            android.util.SparseBooleanArray r3 = r0.canHover
            r3.delete(r2)
        L_0x024f:
            android.util.SparseLongArray r2 = r0.motionEventToComposePointerIdMap
            int r2 = r2.size()
            int r3 = r36.getPointerCount()
            if (r2 <= r3) goto L_0x028a
            android.util.SparseLongArray r2 = r0.motionEventToComposePointerIdMap
            int r2 = r2.size()
            r3 = 1
            int r2 = r2 - r3
            r3 = -1
        L_0x0264:
            if (r3 >= r2) goto L_0x028a
            android.util.SparseLongArray r4 = r0.motionEventToComposePointerIdMap
            int r4 = r4.keyAt(r2)
            int r5 = r36.getPointerCount()
            r6 = r8
        L_0x0271:
            if (r6 >= r5) goto L_0x027d
            int r7 = r1.getPointerId(r6)
            if (r7 != r4) goto L_0x027a
            goto L_0x0287
        L_0x027a:
            int r6 = r6 + 1
            goto L_0x0271
        L_0x027d:
            android.util.SparseLongArray r5 = r0.motionEventToComposePointerIdMap
            r5.removeAt(r2)
            android.util.SparseBooleanArray r5 = r0.canHover
            r5.delete(r4)
        L_0x0287:
            int r2 = r2 + -1
            goto L_0x0264
        L_0x028a:
            oOOO0O0O.o000OO.OooOO0 r2 = new oOOO0O0O.o000OO.OooOO0
            long r3 = r36.getEventTime()
            java.util.List<oOOO0O0O.o000OO.OooOO0O> r5 = r0.pointers
            r2.<init>(r3, r5, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000OO.cWbN6pumKk.HISPj7KHQ7(android.view.MotionEvent, oOOO0O0O.o000OO.OooOOo):oOOO0O0O.o000OO.OooOO0");
    }

    public final void Wja3o2vx62(int i) {
        this.canHover.delete(i);
        this.motionEventToComposePointerIdMap.delete(i);
    }
}
