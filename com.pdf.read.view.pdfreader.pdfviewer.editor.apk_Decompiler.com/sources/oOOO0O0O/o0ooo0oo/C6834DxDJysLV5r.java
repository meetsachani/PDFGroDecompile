package oOOO0O0O.o0ooo0oo;

import java.io.PushbackReader;
import java.io.Reader;

/* renamed from: oOOO0O0O.o0ooo0oo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6834DxDJysLV5r extends PushbackReader {
    private static final int BUFFER_SIZE = 8;
    private static final int STATE_AMP = 1;
    private static final int STATE_DIG1 = 4;
    private static final int STATE_ERROR = 5;
    private static final int STATE_HASH = 2;
    private static final int STATE_HEX = 3;
    private static final int STATE_START = 0;
    private int control = 0;
    private int digits = 0;
    private int state = 0;

    public C6834DxDJysLV5r(Reader reader) {
        super(reader, 8);
    }

    /* JADX WARNING: Removed duplicated region for block: B:70:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00fd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int read(char[] r17, int r18, int r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = 8
            char[] r1 = new char[r1]
            r2 = 0
            r3 = 1
            r4 = r18
            r6 = r2
            r7 = r6
        L_0x000c:
            r5 = r3
        L_0x000d:
            if (r5 == 0) goto L_0x0113
            r8 = r19
            if (r6 >= r8) goto L_0x0113
            int r5 = super.read(r1, r7, r3)
            if (r5 != r3) goto L_0x001b
            r5 = r3
            goto L_0x001c
        L_0x001b:
            r5 = r2
        L_0x001c:
            r9 = 5
            if (r5 == 0) goto L_0x0109
            char r10 = r1[r7]
            int r11 = r0.state
            if (r11 == 0) goto L_0x00e0
            r12 = 2
            if (r11 == r3) goto L_0x00d4
            r14 = 57
            r15 = 48
            r3 = 3
            r13 = 4
            if (r11 == r12) goto L_0x00b1
            r12 = 59
            if (r11 == r3) goto L_0x0070
            if (r11 == r13) goto L_0x003e
            if (r11 == r9) goto L_0x003b
        L_0x0038:
            r3 = 1
            goto L_0x00e7
        L_0x003b:
            r0.state = r2
            goto L_0x0038
        L_0x003e:
            if (r15 > r10) goto L_0x005c
            if (r10 > r14) goto L_0x005c
            int r3 = r0.control
            r11 = 10
            int r3 = r3 * r11
            int r11 = java.lang.Character.digit(r10, r11)
            int r11 = r11 + r3
            r0.control = r11
            int r3 = r0.digits
            r11 = 1
            int r3 = r3 + r11
            r0.digits = r3
            if (r3 > r9) goto L_0x0059
            r0.state = r13
            goto L_0x0038
        L_0x0059:
            r0.state = r9
            goto L_0x0038
        L_0x005c:
            if (r10 != r12) goto L_0x006d
            int r3 = r0.control
            char r3 = (char) r3
            boolean r3 = oOOO0O0O.o0ooo0oo.C6845SJowARcXwM.HISPj7KHQ7(r3)
            if (r3 == 0) goto L_0x006d
            r0.state = r2
            int r3 = r0.control
        L_0x006b:
            char r10 = (char) r3
            goto L_0x0038
        L_0x006d:
            r0.state = r9
            goto L_0x0038
        L_0x0070:
            if (r15 > r10) goto L_0x0074
            if (r10 <= r14) goto L_0x0084
        L_0x0074:
            r11 = 97
            if (r11 > r10) goto L_0x007c
            r11 = 102(0x66, float:1.43E-43)
            if (r10 <= r11) goto L_0x0084
        L_0x007c:
            r11 = 65
            if (r11 > r10) goto L_0x009e
            r11 = 70
            if (r10 > r11) goto L_0x009e
        L_0x0084:
            int r11 = r0.control
            r12 = 16
            int r11 = r11 * r12
            int r12 = java.lang.Character.digit(r10, r12)
            int r12 = r12 + r11
            r0.control = r12
            int r11 = r0.digits
            r12 = 1
            int r11 = r11 + r12
            r0.digits = r11
            if (r11 > r13) goto L_0x009b
            r0.state = r3
            goto L_0x0038
        L_0x009b:
            r0.state = r9
            goto L_0x0038
        L_0x009e:
            if (r10 != r12) goto L_0x00ae
            int r3 = r0.control
            char r3 = (char) r3
            boolean r3 = oOOO0O0O.o0ooo0oo.C6845SJowARcXwM.HISPj7KHQ7(r3)
            if (r3 == 0) goto L_0x00ae
            r0.state = r2
            int r3 = r0.control
            goto L_0x006b
        L_0x00ae:
            r0.state = r9
            goto L_0x0038
        L_0x00b1:
            r11 = 120(0x78, float:1.68E-43)
            if (r10 != r11) goto L_0x00bd
            r0.control = r2
            r0.digits = r2
            r0.state = r3
            goto L_0x0038
        L_0x00bd:
            if (r15 > r10) goto L_0x00d0
            if (r10 > r14) goto L_0x00d0
            r3 = 10
            int r3 = java.lang.Character.digit(r10, r3)
            r0.control = r3
            r3 = 1
            r0.digits = r3
            r0.state = r13
            goto L_0x0038
        L_0x00d0:
            r0.state = r9
            goto L_0x0038
        L_0x00d4:
            r3 = 35
            if (r10 != r3) goto L_0x00dc
            r0.state = r12
            goto L_0x0038
        L_0x00dc:
            r0.state = r9
            goto L_0x0038
        L_0x00e0:
            r3 = 38
            if (r10 != r3) goto L_0x0038
            r3 = 1
            r0.state = r3
        L_0x00e7:
            int r11 = r0.state
            if (r11 != 0) goto L_0x00fd
            boolean r7 = oOOO0O0O.o0ooo0oo.C6845SJowARcXwM.HISPj7KHQ7(r10)
            if (r7 == 0) goto L_0x00f3
            r10 = 32
        L_0x00f3:
            int r7 = r4 + 1
            r17[r4] = r10
            int r6 = r6 + 1
            r4 = r7
        L_0x00fa:
            r7 = r2
            goto L_0x000d
        L_0x00fd:
            if (r11 != r9) goto L_0x0105
            int r7 = r7 + 1
            r0.unread(r1, r2, r7)
            goto L_0x00fa
        L_0x0105:
            int r7 = r7 + 1
            goto L_0x000d
        L_0x0109:
            if (r7 <= 0) goto L_0x000d
            r0.unread(r1, r2, r7)
            r0.state = r9
            r7 = r2
            goto L_0x000c
        L_0x0113:
            if (r6 > 0) goto L_0x0119
            if (r5 == 0) goto L_0x0118
            goto L_0x0119
        L_0x0118:
            r6 = -1
        L_0x0119:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooo0oo.C6834DxDJysLV5r.read(char[], int, int):int");
    }
}
