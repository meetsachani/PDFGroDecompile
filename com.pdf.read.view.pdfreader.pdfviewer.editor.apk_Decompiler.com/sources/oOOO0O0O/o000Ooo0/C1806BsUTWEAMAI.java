package oOOO0O0O.o000ooO0;

/* renamed from: oOOO0O0O.o000ooO0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C1806BsUTWEAMAI {
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0049, code lost:
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L_0x004c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0079, code lost:
        if (r11 != false) goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0086, code lost:
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L_0x0089;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean HISPj7KHQ7(android.view.inputmethod.InputConnection r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        /*
            r0 = 0
            if (r8 == 0) goto L_0x00f3
            if (r7 != 0) goto L_0x0007
            goto L_0x00f3
        L_0x0007:
            if (r9 < 0) goto L_0x00f3
            if (r10 >= 0) goto L_0x000d
            goto L_0x00f3
        L_0x000d:
            int r1 = android.text.Selection.getSelectionStart(r8)
            int r2 = android.text.Selection.getSelectionEnd(r8)
            r3 = -1
            if (r1 == r3) goto L_0x00f3
            if (r2 == r3) goto L_0x00f3
            if (r1 == r2) goto L_0x001e
            goto L_0x00f3
        L_0x001e:
            r4 = 1
            if (r11 == 0) goto L_0x00a9
            int r9 = java.lang.Math.max(r9, r0)
            int r11 = r8.length()
            if (r1 < 0) goto L_0x0030
            if (r11 >= r1) goto L_0x002e
            goto L_0x0030
        L_0x002e:
            if (r9 >= 0) goto L_0x0032
        L_0x0030:
            r1 = r3
            goto L_0x0061
        L_0x0032:
            r11 = r0
        L_0x0033:
            if (r9 != 0) goto L_0x0036
            goto L_0x0061
        L_0x0036:
            int r1 = r1 + -1
            if (r1 >= 0) goto L_0x003f
            if (r11 == 0) goto L_0x003d
            goto L_0x0030
        L_0x003d:
            r1 = r0
            goto L_0x0061
        L_0x003f:
            char r5 = r8.charAt(r1)
            if (r11 == 0) goto L_0x004f
            boolean r11 = java.lang.Character.isHighSurrogate(r5)
            if (r11 != 0) goto L_0x004c
            goto L_0x0030
        L_0x004c:
            int r9 = r9 + -1
            goto L_0x0032
        L_0x004f:
            boolean r6 = java.lang.Character.isSurrogate(r5)
            if (r6 != 0) goto L_0x0058
            int r9 = r9 + -1
            goto L_0x0033
        L_0x0058:
            boolean r11 = java.lang.Character.isHighSurrogate(r5)
            if (r11 == 0) goto L_0x005f
            goto L_0x0030
        L_0x005f:
            r11 = r4
            goto L_0x0033
        L_0x0061:
            int r9 = java.lang.Math.max(r10, r0)
            int r10 = r8.length()
            if (r2 < 0) goto L_0x0070
            if (r10 >= r2) goto L_0x006e
            goto L_0x0070
        L_0x006e:
            if (r9 >= 0) goto L_0x0072
        L_0x0070:
            r10 = r3
            goto L_0x00a4
        L_0x0072:
            r11 = r0
        L_0x0073:
            if (r9 != 0) goto L_0x0077
            r10 = r2
            goto L_0x00a4
        L_0x0077:
            if (r2 < r10) goto L_0x007c
            if (r11 == 0) goto L_0x00a4
            goto L_0x0070
        L_0x007c:
            char r5 = r8.charAt(r2)
            if (r11 == 0) goto L_0x008e
            boolean r11 = java.lang.Character.isLowSurrogate(r5)
            if (r11 != 0) goto L_0x0089
            goto L_0x0070
        L_0x0089:
            int r9 = r9 + -1
            int r2 = r2 + 1
            goto L_0x0072
        L_0x008e:
            boolean r6 = java.lang.Character.isSurrogate(r5)
            if (r6 != 0) goto L_0x0099
            int r9 = r9 + -1
            int r2 = r2 + 1
            goto L_0x0073
        L_0x0099:
            boolean r11 = java.lang.Character.isLowSurrogate(r5)
            if (r11 == 0) goto L_0x00a0
            goto L_0x0070
        L_0x00a0:
            int r2 = r2 + 1
            r11 = r4
            goto L_0x0073
        L_0x00a4:
            if (r1 == r3) goto L_0x00f3
            if (r10 != r3) goto L_0x00b7
            goto L_0x00f3
        L_0x00a9:
            int r1 = r1 - r9
            int r1 = java.lang.Math.max(r1, r0)
            int r2 = r2 + r10
            int r9 = r8.length()
            int r10 = java.lang.Math.min(r2, r9)
        L_0x00b7:
            java.lang.Class<oOOO0O0O.o000oo0o.OooOOoo> r9 = oOOO0O0O.o000oo0o.C1778OooOOoo.class
            java.lang.Object[] r9 = r8.getSpans(r1, r10, r9)
            oOOO0O0O.o000oo0o.OooOOoo[] r9 = (oOOO0O0O.o000oo0o.C1778OooOOoo[]) r9
            if (r9 == 0) goto L_0x00f3
            int r11 = r9.length
            if (r11 <= 0) goto L_0x00f3
            int r11 = r9.length
            r2 = r0
        L_0x00c6:
            if (r2 >= r11) goto L_0x00dd
            r3 = r9[r2]
            int r5 = r8.getSpanStart(r3)
            int r3 = r8.getSpanEnd(r3)
            int r1 = java.lang.Math.min(r5, r1)
            int r10 = java.lang.Math.max(r3, r10)
            int r2 = r2 + 1
            goto L_0x00c6
        L_0x00dd:
            int r9 = java.lang.Math.max(r1, r0)
            int r11 = r8.length()
            int r10 = java.lang.Math.min(r10, r11)
            r7.beginBatchEdit()
            r8.delete(r9, r10)
            r7.endBatchEdit()
            r0 = r4
        L_0x00f3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000ooO0.C1806BsUTWEAMAI.HISPj7KHQ7(android.view.inputmethod.InputConnection, android.text.Editable, int, int, boolean):boolean");
    }
}
