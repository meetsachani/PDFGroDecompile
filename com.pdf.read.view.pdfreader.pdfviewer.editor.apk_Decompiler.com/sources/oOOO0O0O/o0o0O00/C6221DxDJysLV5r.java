package oOOO0O0O.o0o0O00;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: oOOO0O0O.o0o0O00.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6221DxDJysLV5r {
    private static final int[][] CHAR_MAP;
    public static final String[] HISPj7KHQ7 = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};
    public static final int[][] Wja3o2vx62 = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};
    public static final int[][] eyd3OXAZgV;
    private final byte[] text;

    static {
        int[] iArr = new int[2];
        iArr[1] = 256;
        iArr[0] = 5;
        int[][] iArr2 = (int[][]) Array.newInstance(Integer.TYPE, iArr);
        CHAR_MAP = iArr2;
        iArr2[0][32] = 1;
        for (int i = 65; i <= 90; i++) {
            CHAR_MAP[0][i] = i - 63;
        }
        CHAR_MAP[1][32] = 1;
        for (int i2 = 97; i2 <= 122; i2++) {
            CHAR_MAP[1][i2] = i2 - 95;
        }
        CHAR_MAP[2][32] = 1;
        for (int i3 = 48; i3 <= 57; i3++) {
            CHAR_MAP[2][i3] = i3 - 46;
        }
        int[] iArr3 = CHAR_MAP[2];
        iArr3[44] = 12;
        iArr3[46] = 13;
        int[] iArr4 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 126, 127};
        for (int i4 = 0; i4 < 28; i4++) {
            CHAR_MAP[3][iArr4[i4]] = i4;
        }
        int[] iArr5 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE};
        for (int i5 = 0; i5 < 31; i5++) {
            int i6 = iArr5[i5];
            if (i6 > 0) {
                CHAR_MAP[4][i6] = i5;
            }
        }
        int[] iArr6 = new int[2];
        iArr6[1] = 6;
        iArr6[0] = 6;
        int[][] iArr7 = (int[][]) Array.newInstance(Integer.TYPE, iArr6);
        eyd3OXAZgV = iArr7;
        for (int[] fill : iArr7) {
            Arrays.fill(fill, -1);
        }
        int[][] iArr8 = eyd3OXAZgV;
        iArr8[0][4] = 0;
        int[] iArr9 = iArr8[1];
        iArr9[4] = 0;
        iArr9[0] = 28;
        iArr8[3][4] = 0;
        int[] iArr10 = iArr8[2];
        iArr10[4] = 0;
        iArr10[0] = 15;
    }

    public C6221DxDJysLV5r(byte[] bArr) {
        this.text = bArr;
    }

    public static LinkedList Wja3o2vx62(LinkedList linkedList) {
        LinkedList linkedList2 = new LinkedList();
        Iterator it2 = linkedList.iterator();
        while (it2.hasNext()) {
            C6223R7N8DF4OVS r7n8df4ovs = (C6223R7N8DF4OVS) it2.next();
            Iterator it3 = linkedList2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    linkedList2.add(r7n8df4ovs);
                    break;
                }
                C6223R7N8DF4OVS r7n8df4ovs2 = (C6223R7N8DF4OVS) it3.next();
                if (r7n8df4ovs2.R7N8DF4OVS(r7n8df4ovs)) {
                    break;
                } else if (r7n8df4ovs.R7N8DF4OVS(r7n8df4ovs2)) {
                    it3.remove();
                }
            }
        }
        return linkedList2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x009a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0o0O00O.C6227HISPj7KHQ7 HISPj7KHQ7() {
        /*
            r15 = this;
            oOOO0O0O.o0o0O00.R7N8DF4OVS r0 = oOOO0O0O.o0o0O00.C6223R7N8DF4OVS.HISPj7KHQ7
            java.util.List r0 = java.util.Collections.singletonList(r0)
            r1 = 0
            r2 = r1
        L_0x0008:
            byte[] r3 = r15.text
            int r4 = r3.length
            if (r2 >= r4) goto L_0x0121
            int r4 = r2 + 1
            int r5 = r3.length
            if (r4 >= r5) goto L_0x0015
            byte r5 = r3[r4]
            goto L_0x0016
        L_0x0015:
            r5 = r1
        L_0x0016:
            byte r3 = r3[r2]
            r6 = 13
            r7 = 3
            r8 = 2
            r9 = 4
            if (r3 == r6) goto L_0x003b
            r6 = 44
            r10 = 32
            if (r3 == r6) goto L_0x0037
            r6 = 46
            if (r3 == r6) goto L_0x0033
            r6 = 58
            if (r3 == r6) goto L_0x002f
        L_0x002d:
            r3 = r1
            goto L_0x0040
        L_0x002f:
            if (r5 != r10) goto L_0x002d
            r3 = 5
            goto L_0x0040
        L_0x0033:
            if (r5 != r10) goto L_0x002d
            r3 = r7
            goto L_0x0040
        L_0x0037:
            if (r5 != r10) goto L_0x002d
            r3 = r9
            goto L_0x0040
        L_0x003b:
            r3 = 10
            if (r5 != r3) goto L_0x002d
            r3 = r8
        L_0x0040:
            r5 = 1
            if (r3 <= 0) goto L_0x009a
            java.util.LinkedList r6 = new java.util.LinkedList
            r6.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x004c:
            boolean r10 = r0.hasNext()
            if (r10 == 0) goto L_0x0093
            java.lang.Object r10 = r0.next()
            oOOO0O0O.o0o0O00.R7N8DF4OVS r10 = (oOOO0O0O.o0o0O00.C6223R7N8DF4OVS) r10
            oOOO0O0O.o0o0O00.R7N8DF4OVS r11 = r10.Wja3o2vx62(r2)
            oOOO0O0O.o0o0O00.R7N8DF4OVS r12 = r11.cWbN6pumKk(r9, r3)
            r6.add(r12)
            int r12 = r10.BsUTWEAMAI()
            if (r12 == r9) goto L_0x0070
            oOOO0O0O.o0o0O00.R7N8DF4OVS r12 = r11.SJowARcXwM(r9, r3)
            r6.add(r12)
        L_0x0070:
            if (r3 == r7) goto L_0x0074
            if (r3 != r9) goto L_0x0081
        L_0x0074:
            int r12 = 16 - r3
            oOOO0O0O.o0o0O00.R7N8DF4OVS r11 = r11.cWbN6pumKk(r8, r12)
            oOOO0O0O.o0o0O00.R7N8DF4OVS r11 = r11.cWbN6pumKk(r8, r5)
            r6.add(r11)
        L_0x0081:
            int r11 = r10.eyd3OXAZgV()
            if (r11 <= 0) goto L_0x004c
            oOOO0O0O.o0o0O00.R7N8DF4OVS r10 = r10.HISPj7KHQ7(r2)
            oOOO0O0O.o0o0O00.R7N8DF4OVS r10 = r10.HISPj7KHQ7(r4)
            r6.add(r10)
            goto L_0x004c
        L_0x0093:
            java.util.LinkedList r0 = Wja3o2vx62(r6)
            r2 = r4
            goto L_0x011e
        L_0x009a:
            java.util.LinkedList r3 = new java.util.LinkedList
            r3.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x00a3:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x011a
            java.lang.Object r4 = r0.next()
            oOOO0O0O.o0o0O00.R7N8DF4OVS r4 = (oOOO0O0O.o0o0O00.C6223R7N8DF4OVS) r4
            byte[] r6 = r15.text
            byte r6 = r6[r2]
            r6 = r6 & 255(0xff, float:3.57E-43)
            char r6 = (char) r6
            int[][] r7 = CHAR_MAP
            int r10 = r4.BsUTWEAMAI()
            r7 = r7[r10]
            r7 = r7[r6]
            if (r7 <= 0) goto L_0x00c4
            r7 = r5
            goto L_0x00c5
        L_0x00c4:
            r7 = r1
        L_0x00c5:
            r10 = 0
            r11 = r1
        L_0x00c7:
            if (r11 > r9) goto L_0x0100
            int[][] r12 = CHAR_MAP
            r12 = r12[r11]
            r12 = r12[r6]
            if (r12 <= 0) goto L_0x00fd
            if (r10 != 0) goto L_0x00d7
            oOOO0O0O.o0o0O00.R7N8DF4OVS r10 = r4.Wja3o2vx62(r2)
        L_0x00d7:
            if (r7 == 0) goto L_0x00e1
            int r13 = r4.BsUTWEAMAI()
            if (r11 == r13) goto L_0x00e1
            if (r11 != r8) goto L_0x00e8
        L_0x00e1:
            oOOO0O0O.o0o0O00.R7N8DF4OVS r13 = r10.cWbN6pumKk(r11, r12)
            r3.add(r13)
        L_0x00e8:
            if (r7 != 0) goto L_0x00fd
            int[][] r13 = eyd3OXAZgV
            int r14 = r4.BsUTWEAMAI()
            r13 = r13[r14]
            r13 = r13[r11]
            if (r13 < 0) goto L_0x00fd
            oOOO0O0O.o0o0O00.R7N8DF4OVS r12 = r10.SJowARcXwM(r11, r12)
            r3.add(r12)
        L_0x00fd:
            int r11 = r11 + 1
            goto L_0x00c7
        L_0x0100:
            int r7 = r4.eyd3OXAZgV()
            if (r7 > 0) goto L_0x0112
            int[][] r7 = CHAR_MAP
            int r10 = r4.BsUTWEAMAI()
            r7 = r7[r10]
            r6 = r7[r6]
            if (r6 != 0) goto L_0x00a3
        L_0x0112:
            oOOO0O0O.o0o0O00.R7N8DF4OVS r4 = r4.HISPj7KHQ7(r2)
            r3.add(r4)
            goto L_0x00a3
        L_0x011a:
            java.util.LinkedList r0 = Wja3o2vx62(r3)
        L_0x011e:
            int r2 = r2 + r5
            goto L_0x0008
        L_0x0121:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB r1 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB
            r2 = 19
            r1.<init>(r2)
            java.lang.Object r0 = java.util.Collections.min(r0, r1)
            oOOO0O0O.o0o0O00.R7N8DF4OVS r0 = (oOOO0O0O.o0o0O00.C6223R7N8DF4OVS) r0
            byte[] r1 = r15.text
            oOOO0O0O.o0o0O00O.HISPj7KHQ7 r0 = r0.OyIbF7L6XB(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0O00.C6221DxDJysLV5r.HISPj7KHQ7():oOOO0O0O.o0o0O00O.HISPj7KHQ7");
    }
}
