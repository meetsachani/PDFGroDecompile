package androidx.compose.foundation.lazy;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import oOOO0O0O.Oooooo0.C1023OooO0Oo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

public abstract class Wja3o2vx62 {
    public static final R7N8DF4OVS BsUTWEAMAI(C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(1470655220);
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) androidx.compose.runtime.saveable.Wja3o2vx62.Wja3o2vx62(new Object[0], R7N8DF4OVS.Saver, new LazyListStateKt$rememberLazyListState$1(0, 0), dxDJysLV5r, 72, 4);
        dxDJysLV5r.OooOo(false);
        return r7n8df4ovs;
    }

    public static final void DxDJysLV5r(C1023OooO0Oo oooO0Oo, R7N8DF4OVS r7n8df4ovs, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(3173830);
        if ((i & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(oooO0Oo) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(r7n8df4ovs) ? 32 : 16;
        }
        if ((i2 & 91) != 18 || !dxDJysLV5r.OoooO0()) {
            DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) oooO0Oo;
            if (dxDJysLV5r2.eyd3OXAZgV() > 0) {
                r7n8df4ovs.OooOOO(dxDJysLV5r2);
            }
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new LazyListKt$ScrollPositionUpdater$1(oooO0Oo, r7n8df4ovs, i));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0139  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x0239  */
    /* JADX WARNING: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0106  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void HISPj7KHQ7(oOOO0O0O.o000000o.OooO0O0 r28, androidx.compose.foundation.lazy.R7N8DF4OVS r29, oOOO0O0O.OooooOo.C0971OooOoO r30, boolean r31, oOOO0O0O.OooooOo.C0950OooO0OO r32, oOOO0O0O.o000000o.C1080Wja3o2vx62 r33, oOOO0O0O.OooooO0.C0911OooO0OO r34, boolean r35, kotlin.jvm.functions.Function1 r36, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r37, int r38, int r39) {
        /*
            r15 = r36
            r14 = r38
            r13 = r39
            java.lang.String r0 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r0)
            r12 = r37
            androidx.compose.runtime.DxDJysLV5r r12 = (androidx.compose.runtime.DxDJysLV5r) r12
            r0 = -740714857(0xffffffffd3d99697, float:-1.86906876E12)
            r12.o0ooOOo(r0)
            r0 = r13 & 1
            if (r0 == 0) goto L_0x001f
            r1 = r14 | 6
            r2 = r1
            r1 = r28
            goto L_0x0033
        L_0x001f:
            r1 = r14 & 14
            if (r1 != 0) goto L_0x0030
            r1 = r28
            boolean r2 = r12.OooO0oO(r1)
            if (r2 == 0) goto L_0x002d
            r2 = 4
            goto L_0x002e
        L_0x002d:
            r2 = 2
        L_0x002e:
            r2 = r2 | r14
            goto L_0x0033
        L_0x0030:
            r1 = r28
            r2 = r14
        L_0x0033:
            r3 = r14 & 112(0x70, float:1.57E-43)
            if (r3 != 0) goto L_0x004c
            r3 = r13 & 2
            if (r3 != 0) goto L_0x0046
            r3 = r29
            boolean r4 = r12.OooO0oO(r3)
            if (r4 == 0) goto L_0x0048
            r4 = 32
            goto L_0x004a
        L_0x0046:
            r3 = r29
        L_0x0048:
            r4 = 16
        L_0x004a:
            r2 = r2 | r4
            goto L_0x004e
        L_0x004c:
            r3 = r29
        L_0x004e:
            r4 = r13 & 4
            if (r4 == 0) goto L_0x0057
            r2 = r2 | 384(0x180, float:5.38E-43)
        L_0x0054:
            r5 = r30
            goto L_0x0069
        L_0x0057:
            r5 = r14 & 896(0x380, float:1.256E-42)
            if (r5 != 0) goto L_0x0054
            r5 = r30
            boolean r6 = r12.OooO0oO(r5)
            if (r6 == 0) goto L_0x0066
            r6 = 256(0x100, float:3.59E-43)
            goto L_0x0068
        L_0x0066:
            r6 = 128(0x80, float:1.794E-43)
        L_0x0068:
            r2 = r2 | r6
        L_0x0069:
            r6 = r13 & 8
            if (r6 == 0) goto L_0x0072
            r2 = r2 | 3072(0xc00, float:4.305E-42)
        L_0x006f:
            r7 = r31
            goto L_0x0084
        L_0x0072:
            r7 = r14 & 7168(0x1c00, float:1.0045E-41)
            if (r7 != 0) goto L_0x006f
            r7 = r31
            boolean r8 = r12.OooO0oo(r7)
            if (r8 == 0) goto L_0x0081
            r8 = 2048(0x800, float:2.87E-42)
            goto L_0x0083
        L_0x0081:
            r8 = 1024(0x400, float:1.435E-42)
        L_0x0083:
            r2 = r2 | r8
        L_0x0084:
            r8 = 57344(0xe000, float:8.0356E-41)
            r8 = r8 & r14
            if (r8 != 0) goto L_0x009f
            r8 = r13 & 16
            if (r8 != 0) goto L_0x0099
            r8 = r32
            boolean r9 = r12.OooO0oO(r8)
            if (r9 == 0) goto L_0x009b
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L_0x009d
        L_0x0099:
            r8 = r32
        L_0x009b:
            r9 = 8192(0x2000, float:1.14794E-41)
        L_0x009d:
            r2 = r2 | r9
            goto L_0x00a1
        L_0x009f:
            r8 = r32
        L_0x00a1:
            r9 = r13 & 32
            r10 = 458752(0x70000, float:6.42848E-40)
            if (r9 == 0) goto L_0x00ad
            r11 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 | r11
        L_0x00aa:
            r11 = r33
            goto L_0x00c0
        L_0x00ad:
            r11 = r14 & r10
            if (r11 != 0) goto L_0x00aa
            r11 = r33
            boolean r16 = r12.OooO0oO(r11)
            if (r16 == 0) goto L_0x00bc
            r16 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00be
        L_0x00bc:
            r16 = 65536(0x10000, float:9.18355E-41)
        L_0x00be:
            r2 = r2 | r16
        L_0x00c0:
            r16 = 3670016(0x380000, float:5.142788E-39)
            r17 = r14 & r16
            if (r17 != 0) goto L_0x00da
            r17 = r13 & 64
            r10 = r34
            if (r17 != 0) goto L_0x00d5
            boolean r17 = r12.OooO0oO(r10)
            if (r17 == 0) goto L_0x00d5
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00d7
        L_0x00d5:
            r17 = 524288(0x80000, float:7.34684E-40)
        L_0x00d7:
            r2 = r2 | r17
            goto L_0x00dc
        L_0x00da:
            r10 = r34
        L_0x00dc:
            r1 = r13 & 128(0x80, float:1.794E-43)
            r17 = 29360128(0x1c00000, float:7.052966E-38)
            if (r1 == 0) goto L_0x00e9
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            r2 = r2 | r18
            r3 = r35
            goto L_0x00fc
        L_0x00e9:
            r18 = r14 & r17
            r3 = r35
            if (r18 != 0) goto L_0x00fc
            boolean r18 = r12.OooO0oo(r3)
            if (r18 == 0) goto L_0x00f8
            r18 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x00fa
        L_0x00f8:
            r18 = 4194304(0x400000, float:5.877472E-39)
        L_0x00fa:
            r2 = r2 | r18
        L_0x00fc:
            r3 = r13 & 256(0x100, float:3.59E-43)
            r18 = 234881024(0xe000000, float:1.5777218E-30)
            if (r3 == 0) goto L_0x0106
            r3 = 100663296(0x6000000, float:2.4074124E-35)
        L_0x0104:
            r2 = r2 | r3
            goto L_0x0116
        L_0x0106:
            r3 = r14 & r18
            if (r3 != 0) goto L_0x0116
            boolean r3 = r12.OooO0oO(r15)
            if (r3 == 0) goto L_0x0113
            r3 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x0104
        L_0x0113:
            r3 = 33554432(0x2000000, float:9.403955E-38)
            goto L_0x0104
        L_0x0116:
            r3 = 191739611(0xb6db6db, float:4.5782105E-32)
            r3 = r3 & r2
            r5 = 38347922(0x2492492, float:1.4777643E-37)
            if (r3 != r5) goto L_0x0139
            boolean r3 = r12.OoooO0()
            if (r3 != 0) goto L_0x0126
            goto L_0x0139
        L_0x0126:
            r12.o0OoOo0()
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r7
            r5 = r8
            r7 = r10
            r6 = r11
            r27 = r12
            r8 = r35
            goto L_0x0232
        L_0x0139:
            r12.o00O0O()
            r3 = r14 & 1
            r5 = -3670017(0xffffffffffc7ffff, float:NaN)
            r19 = -57345(0xffffffffffff1fff, float:NaN)
            if (r3 == 0) goto L_0x0173
            boolean r3 = r12.Oooo0oO()
            if (r3 == 0) goto L_0x014d
            goto L_0x0173
        L_0x014d:
            r12.o0OoOo0()
            r0 = r13 & 2
            if (r0 == 0) goto L_0x0156
            r2 = r2 & -113(0xffffffffffffff8f, float:NaN)
        L_0x0156:
            r0 = r13 & 16
            if (r0 == 0) goto L_0x015c
            r2 = r2 & r19
        L_0x015c:
            r0 = r13 & 64
            if (r0 == 0) goto L_0x0161
            r2 = r2 & r5
        L_0x0161:
            r19 = r28
            r20 = r29
            r21 = r30
            r26 = r35
            r22 = r7
            r23 = r8
            r25 = r10
            r24 = r11
            goto L_0x01d8
        L_0x0173:
            if (r0 == 0) goto L_0x0178
            oOOO0O0O.o000000o.OyIbF7L6XB r0 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x017a
        L_0x0178:
            r0 = r28
        L_0x017a:
            r3 = r13 & 2
            if (r3 == 0) goto L_0x0185
            androidx.compose.foundation.lazy.R7N8DF4OVS r3 = BsUTWEAMAI(r12)
            r2 = r2 & -113(0xffffffffffffff8f, float:NaN)
            goto L_0x0187
        L_0x0185:
            r3 = r29
        L_0x0187:
            r5 = 0
            if (r4 == 0) goto L_0x0191
            float r4 = (float) r5
            oOOO0O0O.OooooOo.OooOoOO r5 = new oOOO0O0O.OooooOo.OooOoOO
            r5.<init>(r4, r4, r4, r4)
            goto L_0x0193
        L_0x0191:
            r5 = r30
        L_0x0193:
            if (r6 == 0) goto L_0x0196
            r7 = 0
        L_0x0196:
            r4 = r13 & 16
            if (r4 == 0) goto L_0x01a8
            if (r7 != 0) goto L_0x01a1
            oOOO0O0O.OooooOo.OooO0OO r4 = androidx.compose.foundation.layout.Wja3o2vx62.R7N8DF4OVS()
            goto L_0x01a5
        L_0x01a1:
            oOOO0O0O.OooooOo.OooO0OO r4 = androidx.compose.foundation.layout.Wja3o2vx62.HISPj7KHQ7()
        L_0x01a5:
            r2 = r2 & r19
            goto L_0x01a9
        L_0x01a8:
            r4 = r8
        L_0x01a9:
            if (r9 == 0) goto L_0x01b0
            oOOO0O0O.o000000o.Wja3o2vx62 r6 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OooO0O0()
            goto L_0x01b1
        L_0x01b0:
            r6 = r11
        L_0x01b1:
            r8 = r13 & 64
            if (r8 == 0) goto L_0x01be
            androidx.compose.foundation.gestures.eyd3OXAZgV r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOoOO(r12)
            r9 = -3670017(0xffffffffffc7ffff, float:NaN)
            r2 = r2 & r9
            goto L_0x01bf
        L_0x01be:
            r8 = r10
        L_0x01bf:
            if (r1 == 0) goto L_0x01d3
            r1 = 1
            r19 = r0
            r26 = r1
        L_0x01c6:
            r20 = r3
            r23 = r4
            r21 = r5
            r24 = r6
            r22 = r7
            r25 = r8
            goto L_0x01d8
        L_0x01d3:
            r26 = r35
            r19 = r0
            goto L_0x01c6
        L_0x01d8:
            r12.OooOoO0()
            r0 = r2 & 14
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            r1 = r2 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            r1 = r2 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            r1 = r2 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r1
            int r1 = r2 >> 3
            r3 = 458752(0x70000, float:6.42848E-40)
            r3 = r3 & r1
            r0 = r0 | r3
            r1 = r1 & r16
            r0 = r0 | r1
            int r1 = r2 << 6
            r1 = r1 & r17
            r0 = r0 | r1
            int r1 = r2 << 12
            r1 = r1 & r18
            r16 = r0 | r1
            int r0 = r2 >> 21
            r17 = r0 & 112(0x70, float:1.57E-43)
            r9 = 0
            r10 = 0
            r4 = 1
            r18 = 1536(0x600, float:2.152E-42)
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            r5 = r25
            r6 = r26
            r7 = r24
            r8 = r23
            r11 = r36
            r27 = r12
            r13 = r16
            r14 = r17
            r15 = r18
            Wja3o2vx62(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
        L_0x0232:
            androidx.compose.runtime.OooO0Oo r12 = r27.OooOoo0()
            if (r12 != 0) goto L_0x0239
            goto L_0x0248
        L_0x0239:
            androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1 r13 = new androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
            r0 = r13
            r9 = r36
            r10 = r38
            r11 = r39
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.OooOoO0(r13)
        L_0x0248:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.Wja3o2vx62.HISPj7KHQ7(oOOO0O0O.o000000o.OooO0O0, androidx.compose.foundation.lazy.R7N8DF4OVS, oOOO0O0O.OooooOo.OooOoO, boolean, oOOO0O0O.OooooOo.OooO0OO, oOOO0O0O.o000000o.Wja3o2vx62, oOOO0O0O.OooooO0.OooO0OO, boolean, kotlin.jvm.functions.Function1, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:103:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0163  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0166  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x018a  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0199  */
    /* JADX WARNING: Removed duplicated region for block: B:229:0x04f3  */
    /* JADX WARNING: Removed duplicated region for block: B:241:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x012b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void Wja3o2vx62(oOOO0O0O.o000000o.OooO0O0 r26, androidx.compose.foundation.lazy.R7N8DF4OVS r27, oOOO0O0O.OooooOo.C0971OooOoO r28, boolean r29, boolean r30, oOOO0O0O.OooooO0.C0911OooO0OO r31, boolean r32, oOOO0O0O.o000000o.C1080Wja3o2vx62 r33, oOOO0O0O.OooooOo.C0950OooO0OO r34, oOOO0O0O.o000000o.eyd3OXAZgV r35, oOOO0O0O.OooooOo.C0992R7N8DF4OVS r36, kotlin.jvm.functions.Function1 r37, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r38, int r39, int r40, int r41) {
        /*
            r0 = r26
            r14 = r27
            r15 = r28
            r13 = r29
            r12 = r30
            r11 = r31
            r10 = r32
            r9 = r37
            r8 = r39
            r7 = r41
            java.lang.String r1 = "modifier"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            java.lang.String r1 = "state"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r1)
            java.lang.String r1 = "contentPadding"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r1)
            java.lang.String r1 = "flingBehavior"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r1)
            java.lang.String r1 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r1)
            r6 = r38
            androidx.compose.runtime.DxDJysLV5r r6 = (androidx.compose.runtime.DxDJysLV5r) r6
            r1 = 955299798(0x38f0b7d6, float:1.1478334E-4)
            r6.o0ooOOo(r1)
            r1 = r7 & 1
            if (r1 == 0) goto L_0x003e
            r1 = r8 | 6
            goto L_0x004e
        L_0x003e:
            r1 = r8 & 14
            if (r1 != 0) goto L_0x004d
            boolean r1 = r6.OooO0oO(r0)
            if (r1 == 0) goto L_0x004a
            r1 = 4
            goto L_0x004b
        L_0x004a:
            r1 = 2
        L_0x004b:
            r1 = r1 | r8
            goto L_0x004e
        L_0x004d:
            r1 = r8
        L_0x004e:
            r3 = r7 & 2
            r16 = 16
            if (r3 == 0) goto L_0x0057
            r1 = r1 | 48
            goto L_0x0067
        L_0x0057:
            r3 = r8 & 112(0x70, float:1.57E-43)
            if (r3 != 0) goto L_0x0067
            boolean r3 = r6.OooO0oO(r14)
            if (r3 == 0) goto L_0x0064
            r3 = 32
            goto L_0x0066
        L_0x0064:
            r3 = r16
        L_0x0066:
            r1 = r1 | r3
        L_0x0067:
            r3 = r7 & 4
            if (r3 == 0) goto L_0x006e
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L_0x007e
        L_0x006e:
            r3 = r8 & 896(0x380, float:1.256E-42)
            if (r3 != 0) goto L_0x007e
            boolean r3 = r6.OooO0oO(r15)
            if (r3 == 0) goto L_0x007b
            r3 = 256(0x100, float:3.59E-43)
            goto L_0x007d
        L_0x007b:
            r3 = 128(0x80, float:1.794E-43)
        L_0x007d:
            r1 = r1 | r3
        L_0x007e:
            r3 = r7 & 8
            if (r3 == 0) goto L_0x0085
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L_0x0095
        L_0x0085:
            r3 = r8 & 7168(0x1c00, float:1.0045E-41)
            if (r3 != 0) goto L_0x0095
            boolean r3 = r6.OooO0oo(r13)
            if (r3 == 0) goto L_0x0092
            r3 = 2048(0x800, float:2.87E-42)
            goto L_0x0094
        L_0x0092:
            r3 = 1024(0x400, float:1.435E-42)
        L_0x0094:
            r1 = r1 | r3
        L_0x0095:
            r3 = r7 & 16
            if (r3 == 0) goto L_0x009c
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L_0x00ae
        L_0x009c:
            r3 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r8
            if (r3 != 0) goto L_0x00ae
            boolean r3 = r6.OooO0oo(r12)
            if (r3 == 0) goto L_0x00ab
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00ad
        L_0x00ab:
            r3 = 8192(0x2000, float:1.14794E-41)
        L_0x00ad:
            r1 = r1 | r3
        L_0x00ae:
            r3 = r7 & 32
            if (r3 == 0) goto L_0x00b6
            r3 = 196608(0x30000, float:2.75506E-40)
        L_0x00b4:
            r1 = r1 | r3
            goto L_0x00c7
        L_0x00b6:
            r3 = 458752(0x70000, float:6.42848E-40)
            r3 = r3 & r8
            if (r3 != 0) goto L_0x00c7
            boolean r3 = r6.OooO0oO(r11)
            if (r3 == 0) goto L_0x00c4
            r3 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00b4
        L_0x00c4:
            r3 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00b4
        L_0x00c7:
            r3 = r7 & 64
            if (r3 == 0) goto L_0x00cf
            r3 = 1572864(0x180000, float:2.204052E-39)
        L_0x00cd:
            r1 = r1 | r3
            goto L_0x00e0
        L_0x00cf:
            r3 = 3670016(0x380000, float:5.142788E-39)
            r3 = r3 & r8
            if (r3 != 0) goto L_0x00e0
            boolean r3 = r6.OooO0oo(r10)
            if (r3 == 0) goto L_0x00dd
            r3 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00cd
        L_0x00dd:
            r3 = 524288(0x80000, float:7.34684E-40)
            goto L_0x00cd
        L_0x00e0:
            r3 = r7 & 128(0x80, float:1.794E-43)
            if (r3 == 0) goto L_0x00eb
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            r1 = r1 | r17
            r2 = r33
            goto L_0x0100
        L_0x00eb:
            r17 = 29360128(0x1c00000, float:7.052966E-38)
            r17 = r8 & r17
            r2 = r33
            if (r17 != 0) goto L_0x0100
            boolean r17 = r6.OooO0oO(r2)
            if (r17 == 0) goto L_0x00fc
            r17 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x00fe
        L_0x00fc:
            r17 = 4194304(0x400000, float:5.877472E-39)
        L_0x00fe:
            r1 = r1 | r17
        L_0x0100:
            r4 = r7 & 256(0x100, float:3.59E-43)
            if (r4 == 0) goto L_0x010b
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            r1 = r1 | r18
            r5 = r34
            goto L_0x0120
        L_0x010b:
            r18 = 234881024(0xe000000, float:1.5777218E-30)
            r18 = r8 & r18
            r5 = r34
            if (r18 != 0) goto L_0x0120
            boolean r19 = r6.OooO0oO(r5)
            if (r19 == 0) goto L_0x011c
            r19 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x011e
        L_0x011c:
            r19 = 33554432(0x2000000, float:9.403955E-38)
        L_0x011e:
            r1 = r1 | r19
        L_0x0120:
            r2 = r7 & 512(0x200, float:7.175E-43)
            if (r2 == 0) goto L_0x012b
            r19 = 805306368(0x30000000, float:4.656613E-10)
            r1 = r1 | r19
            r5 = r35
            goto L_0x0140
        L_0x012b:
            r19 = 1879048192(0x70000000, float:1.58456325E29)
            r19 = r8 & r19
            r5 = r35
            if (r19 != 0) goto L_0x0140
            boolean r19 = r6.OooO0oO(r5)
            if (r19 == 0) goto L_0x013c
            r19 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x013e
        L_0x013c:
            r19 = 268435456(0x10000000, float:2.5243549E-29)
        L_0x013e:
            r1 = r1 | r19
        L_0x0140:
            r5 = r7 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L_0x0149
            r19 = r40 | 6
            r8 = r36
            goto L_0x015f
        L_0x0149:
            r19 = r40 & 14
            r8 = r36
            if (r19 != 0) goto L_0x015d
            boolean r19 = r6.OooO0oO(r8)
            if (r19 == 0) goto L_0x0158
            r19 = 4
            goto L_0x015a
        L_0x0158:
            r19 = 2
        L_0x015a:
            r19 = r40 | r19
            goto L_0x015f
        L_0x015d:
            r19 = r40
        L_0x015f:
            r8 = r7 & 2048(0x800, float:2.87E-42)
            if (r8 == 0) goto L_0x0166
            r19 = r19 | 48
            goto L_0x0174
        L_0x0166:
            r8 = r40 & 112(0x70, float:1.57E-43)
            if (r8 != 0) goto L_0x0174
            boolean r8 = r6.OooO0oO(r9)
            if (r8 == 0) goto L_0x0172
            r16 = 32
        L_0x0172:
            r19 = r19 | r16
        L_0x0174:
            r8 = 1533916891(0x5b6db6db, float:6.6910621E16)
            r8 = r8 & r1
            r7 = 306783378(0x12492492, float:6.3469493E-28)
            if (r8 != r7) goto L_0x0199
            r7 = r19 & 91
            r8 = 18
            if (r7 != r8) goto L_0x0199
            boolean r7 = r6.OoooO0()
            if (r7 != 0) goto L_0x018a
            goto L_0x0199
        L_0x018a:
            r6.o0OoOo0()
            r9 = r33
            r17 = r34
            r11 = r35
            r20 = r36
            r0 = r6
            r10 = r14
            goto L_0x04ec
        L_0x0199:
            r8 = 0
            if (r3 == 0) goto L_0x019f
            r16 = r8
            goto L_0x01a1
        L_0x019f:
            r16 = r33
        L_0x01a1:
            if (r4 == 0) goto L_0x01a6
            r17 = r8
            goto L_0x01a8
        L_0x01a6:
            r17 = r34
        L_0x01a8:
            if (r2 == 0) goto L_0x01ad
            r19 = r8
            goto L_0x01af
        L_0x01ad:
            r19 = r35
        L_0x01af:
            if (r5 == 0) goto L_0x01b4
            r20 = r8
            goto L_0x01b6
        L_0x01b4:
            r20 = r36
        L_0x01b6:
            r2 = 1809802212(0x6bdf63e4, float:5.4012436E26)
            r6.o0ooOO0(r2)
            oOOO0O0O.Ooooo0o.OooOOO r7 = androidx.compose.foundation.Wja3o2vx62.Wja3o2vx62(r6)
            r5 = 0
            r6.OooOo(r5)
            r2 = -619676707(0xffffffffdb107bdd, float:-4.0668586E16)
            r6.o0ooOO0(r2)
            oOOO0O0O.o00oO0o.Oooo0oO r2 = androidx.compose.runtime.BsUTWEAMAI.OyIbF7L6XB(r9, r6)
            r3 = 1157296644(0x44faf204, float:2007.563)
            r6.o0ooOO0(r3)
            boolean r4 = r6.OooO0oO(r14)
            java.lang.Object r3 = r6.OooooOo()
            if (r4 != 0) goto L_0x01e4
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r4) goto L_0x020d
        L_0x01e4:
            oOOO0O0O.o00oO0o.o000000 r3 = androidx.compose.runtime.snapshots.eyd3OXAZgV.threadSnapshot
            java.lang.Object r3 = r3.HISPj7KHQ7()
            oOOO0O0O.o000000.SJowARcXwM r3 = (oOOO0O0O.o000000.SJowARcXwM) r3
            oOOO0O0O.o000000.SJowARcXwM r3 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOO0(r3, r8, r5)
            oOOO0O0O.o000000.SJowARcXwM r4 = r3.OooO0OO()     // Catch:{ all -> 0x0520 }
            int r21 = r27.OooO00o()     // Catch:{ all -> 0x051b }
            oOOO0O0O.oO0oOOoO.SJowARcXwM r8 = oOOO0O0O.Oooooo0.C1025OooO0o0.HISPj7KHQ7(r21)     // Catch:{ all -> 0x051b }
            oOOO0O0O.o000000.SJowARcXwM.OooOO0(r4)     // Catch:{ all -> 0x0520 }
            r3.DxDJysLV5r()
            oOOO0O0O.o00oO0o.Oooo00o r3 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            androidx.compose.runtime.ParcelableSnapshotMutableState r3 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r8, r3)
            r6.o000000(r3)
        L_0x020d:
            r6.OooOo(r5)
            oOOO0O0O.o00oO0o.Oooo0oO r3 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r3
            androidx.compose.foundation.lazy.LazyListItemProviderImplKt$rememberItemProvider$1 r4 = new androidx.compose.foundation.lazy.LazyListItemProviderImplKt$rememberItemProvider$1
            r8 = 0
            r4.<init>(r14, r3, r8)
            oOOO0O0O.o00oO0o.C3017OooOo.BsUTWEAMAI(r3, r4, r6)
            r4 = 1157296644(0x44faf204, float:2007.563)
            r6.o0ooOO0(r4)
            boolean r4 = r6.OooO0oO(r3)
            java.lang.Object r8 = r6.OooooOo()
            if (r4 != 0) goto L_0x0231
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r8 != r4) goto L_0x0242
        L_0x0231:
            androidx.compose.foundation.lazy.DxDJysLV5r r8 = new androidx.compose.foundation.lazy.DxDJysLV5r
            androidx.compose.foundation.lazy.LazyListItemProviderImplKt$rememberItemProvider$2$1 r4 = new androidx.compose.foundation.lazy.LazyListItemProviderImplKt$rememberItemProvider$2$1
            r4.<init>(r2, r3)
            androidx.compose.runtime.SJowARcXwM r2 = androidx.compose.runtime.BsUTWEAMAI.BsUTWEAMAI(r4)
            r8.<init>(r2)
            r6.o000000(r8)
        L_0x0242:
            r6.OooOo(r5)
            androidx.compose.foundation.lazy.DxDJysLV5r r8 = (androidx.compose.foundation.lazy.DxDJysLV5r) r8
            r6.OooOo(r5)
            r2 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r6.o0ooOO0(r2)
            java.lang.Object r3 = r6.OooooOo()
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r4) goto L_0x0262
            oOOO0O0O.Oooooo0.cWbN6pumKk r3 = new oOOO0O0O.Oooooo0.cWbN6pumKk
            r3.<init>()
            r6.o000000(r3)
        L_0x0262:
            r6.OooOo(r5)
            r4 = r3
            oOOO0O0O.Oooooo0.cWbN6pumKk r4 = (oOOO0O0O.Oooooo0.C1042cWbN6pumKk) r4
            r3 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.Object r2 = oOOO0O0O.OoooOoo.C0810OooO0o.cWbN6pumKk(r6, r3, r2)
            java.lang.Object r3 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r2 != r3) goto L_0x027f
            kotlin.coroutines.EmptyCoroutineContext r2 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r2 = oOOO0O0O.o00oO0o.C3017OooOo.SJowARcXwM(r2, r6)
            androidx.compose.runtime.R7N8DF4OVS r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.DxDJysLV5r(r2, r6)
        L_0x027f:
            r6.OooOo(r5)
            androidx.compose.runtime.R7N8DF4OVS r2 = (androidx.compose.runtime.R7N8DF4OVS) r2
            oOOO0O0O.oO0oOoO0.OooOo0 r3 = r2.eyd3OXAZgV()
            r6.OooOo(r5)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r30)
            r5 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r6.o0ooOO0(r5)
            boolean r21 = r6.OooO0oO(r14)
            boolean r2 = r6.OooO0oO(r2)
            r2 = r21 | r2
            java.lang.Object r5 = r6.OooooOo()
            if (r2 != 0) goto L_0x02ae
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r5 != r2) goto L_0x02ac
            goto L_0x02ae
        L_0x02ac:
            r2 = 0
            goto L_0x02b7
        L_0x02ae:
            androidx.compose.foundation.lazy.eyd3OXAZgV r5 = new androidx.compose.foundation.lazy.eyd3OXAZgV
            r5.<init>(r3, r12)
            r6.o000000(r5)
            goto L_0x02ac
        L_0x02b7:
            r6.OooOo(r2)
            androidx.compose.foundation.lazy.eyd3OXAZgV r5 = (androidx.compose.foundation.lazy.eyd3OXAZgV) r5
            r14.OooOO0O(r5)
            r1 = r1 & 112(0x70, float:1.57E-43)
            r2 = -1404987696(0xffffffffac4196d0, float:-2.7510667E-12)
            r6.o0ooOO0(r2)
            java.lang.Boolean r21 = java.lang.Boolean.valueOf(r29)
            java.lang.Boolean r22 = java.lang.Boolean.valueOf(r30)
            r2 = r1
            r1 = r27
            r15 = r2
            r23 = 0
            r2 = r4
            r24 = r3
            r3 = r7
            r33 = r4
            r4 = r28
            r18 = r5
            r0 = r23
            r5 = r21
            r0 = r6
            r6 = r22
            r34 = r7
            r7 = r16
            r35 = r8
            r21 = 0
            r8 = r19
            r9 = r20
            r10 = r17
            r11 = r18
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11}
            r11 = -568225417(0xffffffffde219177, float:-2.91055434E18)
            r0.o0ooOO0(r11)
            r2 = 0
            r5 = 0
        L_0x0302:
            r3 = 11
            if (r5 >= r3) goto L_0x0310
            r3 = r1[r5]
            boolean r3 = r0.OooO0oO(r3)
            r2 = r2 | r3
            int r5 = r5 + 1
            goto L_0x0302
        L_0x0310:
            java.lang.Object r1 = r0.OooooOo()
            if (r2 != 0) goto L_0x031f
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r2) goto L_0x031d
            goto L_0x031f
        L_0x031d:
            r2 = 0
            goto L_0x0343
        L_0x031f:
            androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1 r10 = new androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
            r1 = r10
            r2 = r30
            r3 = r28
            r4 = r29
            r5 = r27
            r6 = r35
            r7 = r17
            r8 = r20
            r9 = r18
            r14 = r10
            r10 = r33
            r11 = r16
            r12 = r19
            r13 = r34
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r0.o000000(r14)
            r1 = r14
            goto L_0x031d
        L_0x0343:
            r0.OooOo(r2)
            r9 = r1
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r0.OooOo(r2)
            r10 = r27
            r11 = r35
            DxDJysLV5r(r11, r10, r0, r15)
            r12 = r30
            if (r12 == 0) goto L_0x035b
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
        L_0x0359:
            r8 = r1
            goto L_0x035e
        L_0x035b:
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
            goto L_0x0359
        L_0x035e:
            oOOO0O0O.o0000OO.OooOoo0 r1 = r27.OooO0oO()
            r13 = r26
            r14 = r2
            oOOO0O0O.o000000o.OooO0O0 r1 = r13.OoooO0O(r1)
            androidx.compose.foundation.lazy.HISPj7KHQ7 r2 = r27.cWbN6pumKk()
            oOOO0O0O.o000000o.OooO0O0 r15 = r1.OoooO0O(r2)
            java.lang.String r1 = "itemProvider"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r1)
            java.lang.String r1 = "coroutineScope"
            r2 = r24
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r1)
            r1 = -1728067365(0xffffffff98ffc8db, float:-6.6118767E-24)
            r0.o0ooOO0(r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r30)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r29)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r32)
            java.lang.Object[] r1 = new java.lang.Object[]{r11, r10, r1, r3, r4}
            r7 = -568225417(0xffffffffde219177, float:-2.91055434E18)
            r0.o0ooOO0(r7)
            r3 = r14
            r5 = r3
        L_0x039b:
            r4 = 5
            if (r5 >= r4) goto L_0x03a8
            r4 = r1[r5]
            boolean r4 = r0.OooO0oO(r4)
            r3 = r3 | r4
            int r5 = r5 + 1
            goto L_0x039b
        L_0x03a8:
            java.lang.Object r1 = r0.OooooOo()
            if (r3 != 0) goto L_0x03b4
            java.lang.Object r3 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r3) goto L_0x040b
        L_0x03b4:
            androidx.compose.foundation.lazy.LazySemanticsKt$lazyListSemantics$1$indexForKeyMapping$1 r3 = new androidx.compose.foundation.lazy.LazySemanticsKt$lazyListSemantics$1$indexForKeyMapping$1
            r3.<init>(r11)
            oOOO0O0O.o0000o0.R7N8DF4OVS r4 = new oOOO0O0O.o0000o0.R7N8DF4OVS
            androidx.compose.foundation.lazy.LazySemanticsKt$lazyListSemantics$1$accessibilityScrollState$1 r1 = new androidx.compose.foundation.lazy.LazySemanticsKt$lazyListSemantics$1$accessibilityScrollState$1
            r1.<init>(r10)
            androidx.compose.foundation.lazy.LazySemanticsKt$lazyListSemantics$1$accessibilityScrollState$2 r5 = new androidx.compose.foundation.lazy.LazySemanticsKt$lazyListSemantics$1$accessibilityScrollState$2
            r5.<init>(r10, r11)
            r6 = r29
            r4.<init>(r1, r5, r6)
            if (r32 == 0) goto L_0x03d3
            androidx.compose.foundation.lazy.LazySemanticsKt$lazyListSemantics$1$scrollByAction$1 r1 = new androidx.compose.foundation.lazy.LazySemanticsKt$lazyListSemantics$1$scrollByAction$1
            r1.<init>(r12, r2, r10)
            r5 = r1
            goto L_0x03d5
        L_0x03d3:
            r5 = r21
        L_0x03d5:
            if (r32 == 0) goto L_0x03de
            androidx.compose.foundation.lazy.LazySemanticsKt$lazyListSemantics$1$scrollToIndexAction$1 r1 = new androidx.compose.foundation.lazy.LazySemanticsKt$lazyListSemantics$1$scrollToIndexAction$1
            r1.<init>(r10, r2)
            r21 = r1
        L_0x03de:
            oOOO0O0O.o0000o0.Wja3o2vx62 r2 = new oOOO0O0O.o0000o0.Wja3o2vx62
            r18 = -1
            if (r12 == 0) goto L_0x03e7
            r1 = r18
            goto L_0x03e8
        L_0x03e7:
            r1 = 1
        L_0x03e8:
            if (r12 == 0) goto L_0x03ec
            r7 = 1
            goto L_0x03ee
        L_0x03ec:
            r7 = r18
        L_0x03ee:
            r2.<init>(r1, r7)
            oOOO0O0O.o000000o.OyIbF7L6XB r7 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            androidx.compose.foundation.lazy.LazySemanticsKt$lazyListSemantics$1$1 r1 = new androidx.compose.foundation.lazy.LazySemanticsKt$lazyListSemantics$1$1
            r35 = r1
            r18 = r2
            r2 = r3
            r3 = r30
            r6 = r21
            r13 = r7
            r7 = r18
            r1.<init>(r2, r3, r4, r5, r6, r7)
            oOOO0O0O.o000000o.OooO0O0 r1 = androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(r13, r14, r1)
            r0.o000000(r1)
        L_0x040b:
            r0.OooOo(r14)
            oOOO0O0O.o000000o.OooO0O0 r1 = (oOOO0O0O.o000000o.OooO0O0) r1
            oOOO0O0O.o000000o.OooO0O0 r1 = r15.OoooO0O(r1)
            r0.OooOo(r14)
            oOOO0O0O.o000000o.OooO0O0 r1 = oOOO0O0O.Ooooo0o.C0901SJowARcXwM.HISPj7KHQ7(r1, r8)
            java.lang.String r2 = "beyondBoundsInfo"
            r3 = r33
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r2)
            r2 = 1245943849(0x4a439829, float:3204618.2)
            r0.o0ooOO0(r2)
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r2 = r0.OooOOOO(r2)
            androidx.compose.ui.unit.LayoutDirection r2 = (androidx.compose.ui.unit.LayoutDirection) r2
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r29)
            java.lang.Object[] r4 = new java.lang.Object[]{r10, r3, r4, r2}
            r5 = -568225417(0xffffffffde219177, float:-2.91055434E18)
            r0.o0ooOO0(r5)
            r5 = r14
            r6 = r5
            r7 = 4
        L_0x0443:
            if (r5 >= r7) goto L_0x044f
            r13 = r4[r5]
            boolean r13 = r0.OooO0oO(r13)
            r6 = r6 | r13
            int r5 = r5 + 1
            goto L_0x0443
        L_0x044f:
            java.lang.Object r4 = r0.OooooOo()
            if (r6 != 0) goto L_0x045f
            java.lang.Object r5 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r4 != r5) goto L_0x045c
            goto L_0x045f
        L_0x045c:
            r13 = r29
            goto L_0x0469
        L_0x045f:
            oOOO0O0O.Oooooo0.OooO00o r4 = new oOOO0O0O.Oooooo0.OooO00o
            r13 = r29
            r4.<init>(r10, r3, r13, r2)
            r0.o000000(r4)
        L_0x0469:
            r0.OooOo(r14)
            oOOO0O0O.o000000o.OooO0O0 r4 = (oOOO0O0O.o000000o.OooO0O0) r4
            oOOO0O0O.o000000o.OooO0O0 r1 = r1.OoooO0O(r4)
            r0.OooOo(r14)
            r2 = 854917725(0x32f5025d, float:2.8522829E-8)
            r0.o0ooOO0(r2)
            r2 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r0.o0ooOO0(r2)
            boolean r2 = r0.OooO0oO(r10)
            boolean r4 = r0.OooO0oO(r3)
            r2 = r2 | r4
            java.lang.Object r4 = r0.OooooOo()
            if (r2 != 0) goto L_0x0496
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r4 != r2) goto L_0x049e
        L_0x0496:
            oOOO0O0O.Oooooo0.OooOO0 r4 = new oOOO0O0O.Oooooo0.OooOO0
            r4.<init>(r10, r3)
            r0.o000000(r4)
        L_0x049e:
            r0.OooOo(r14)
            oOOO0O0O.o000000o.OooO0O0 r4 = (oOOO0O0O.o000000o.OooO0O0) r4
            oOOO0O0O.o000000o.OooO0O0 r1 = r1.OoooO0O(r4)
            r0.OooOo(r14)
            r4 = r34
            oOOO0O0O.o000000o.OooO0O0 r1 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOo0(r1, r4)
            r2 = -908836175(0xffffffffc9d442b1, float:-1738838.1)
            r0.o0ooOO0(r2)
            r2 = r13 ^ 1
            oOOO0O0O.o00oO0o.OoooOo0 r3 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r3 = r0.OooOOOO(r3)
            androidx.compose.ui.unit.LayoutDirection r5 = androidx.compose.ui.unit.LayoutDirection.Rtl
            if (r3 != r5) goto L_0x04c8
            if (r12 != 0) goto L_0x04c8
            r6 = r13
            goto L_0x04c9
        L_0x04c8:
            r6 = r2
        L_0x04c9:
            r0.OooOo(r14)
            oOOO0O0O.OooooOO.OooO0OO r14 = r27.OooO0OO()
            r2 = r27
            r3 = r8
            r5 = r32
            r7 = r31
            r8 = r14
            oOOO0O0O.o000000o.OooO0O0 r2 = androidx.compose.foundation.gestures.OooO0OO.DxDJysLV5r(r1, r2, r3, r4, r5, r6, r7, r8)
            oOOO0O0O.OoooooO.OooO0OO r3 = r27.OooO0o0()
            r6 = 0
            r7 = 0
            r1 = r11
            r4 = r9
            r5 = r0
            androidx.compose.foundation.lazy.layout.Wja3o2vx62.HISPj7KHQ7(r1, r2, r3, r4, r5, r6, r7)
            r9 = r16
            r11 = r19
        L_0x04ec:
            androidx.compose.runtime.OooO0Oo r0 = r0.OooOoo0()
            if (r0 != 0) goto L_0x04f3
            goto L_0x051a
        L_0x04f3:
            androidx.compose.foundation.lazy.LazyListKt$LazyList$2 r15 = new androidx.compose.foundation.lazy.LazyListKt$LazyList$2
            r1 = r15
            r2 = r26
            r3 = r27
            r4 = r28
            r5 = r29
            r6 = r30
            r7 = r31
            r8 = r32
            r10 = r17
            r12 = r20
            r13 = r37
            r14 = r39
            r25 = r15
            r15 = r40
            r16 = r41
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r1 = r25
            r0.OooOoO0(r1)
        L_0x051a:
            return
        L_0x051b:
            r0 = move-exception
            oOOO0O0O.o000000.SJowARcXwM.OooOO0(r4)     // Catch:{ all -> 0x0520 }
            throw r0     // Catch:{ all -> 0x0520 }
        L_0x0520:
            r0 = move-exception
            r3.DxDJysLV5r()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.Wja3o2vx62.Wja3o2vx62(oOOO0O0O.o000000o.OooO0O0, androidx.compose.foundation.lazy.R7N8DF4OVS, oOOO0O0O.OooooOo.OooOoO, boolean, boolean, oOOO0O0O.OooooO0.OooO0OO, boolean, oOOO0O0O.o000000o.Wja3o2vx62, oOOO0O0O.OooooOo.OooO0OO, oOOO0O0O.o000000o.eyd3OXAZgV, oOOO0O0O.OooooOo.R7N8DF4OVS, kotlin.jvm.functions.Function1, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int, int):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x023a  */
    /* JADX WARNING: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0104  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void eyd3OXAZgV(oOOO0O0O.o000000o.OooO0O0 r28, androidx.compose.foundation.lazy.R7N8DF4OVS r29, oOOO0O0O.OooooOo.C0971OooOoO r30, boolean r31, oOOO0O0O.OooooOo.C0992R7N8DF4OVS r32, oOOO0O0O.o000000o.eyd3OXAZgV r33, oOOO0O0O.OooooO0.C0911OooO0OO r34, boolean r35, kotlin.jvm.functions.Function1 r36, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r37, int r38, int r39) {
        /*
            r15 = r36
            r14 = r38
            r13 = r39
            java.lang.String r0 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r0)
            r12 = r37
            androidx.compose.runtime.DxDJysLV5r r12 = (androidx.compose.runtime.DxDJysLV5r) r12
            r0 = -1724297413(0xffffffff99394f3b, float:-9.580276E-24)
            r12.o0ooOOo(r0)
            r0 = r13 & 1
            if (r0 == 0) goto L_0x001f
            r1 = r14 | 6
            r2 = r1
            r1 = r28
            goto L_0x0033
        L_0x001f:
            r1 = r14 & 14
            if (r1 != 0) goto L_0x0030
            r1 = r28
            boolean r2 = r12.OooO0oO(r1)
            if (r2 == 0) goto L_0x002d
            r2 = 4
            goto L_0x002e
        L_0x002d:
            r2 = 2
        L_0x002e:
            r2 = r2 | r14
            goto L_0x0033
        L_0x0030:
            r1 = r28
            r2 = r14
        L_0x0033:
            r3 = r14 & 112(0x70, float:1.57E-43)
            if (r3 != 0) goto L_0x004c
            r3 = r13 & 2
            if (r3 != 0) goto L_0x0046
            r3 = r29
            boolean r4 = r12.OooO0oO(r3)
            if (r4 == 0) goto L_0x0048
            r4 = 32
            goto L_0x004a
        L_0x0046:
            r3 = r29
        L_0x0048:
            r4 = 16
        L_0x004a:
            r2 = r2 | r4
            goto L_0x004e
        L_0x004c:
            r3 = r29
        L_0x004e:
            r4 = r13 & 4
            if (r4 == 0) goto L_0x0057
            r2 = r2 | 384(0x180, float:5.38E-43)
        L_0x0054:
            r5 = r30
            goto L_0x0069
        L_0x0057:
            r5 = r14 & 896(0x380, float:1.256E-42)
            if (r5 != 0) goto L_0x0054
            r5 = r30
            boolean r6 = r12.OooO0oO(r5)
            if (r6 == 0) goto L_0x0066
            r6 = 256(0x100, float:3.59E-43)
            goto L_0x0068
        L_0x0066:
            r6 = 128(0x80, float:1.794E-43)
        L_0x0068:
            r2 = r2 | r6
        L_0x0069:
            r6 = r13 & 8
            if (r6 == 0) goto L_0x0072
            r2 = r2 | 3072(0xc00, float:4.305E-42)
        L_0x006f:
            r7 = r31
            goto L_0x0084
        L_0x0072:
            r7 = r14 & 7168(0x1c00, float:1.0045E-41)
            if (r7 != 0) goto L_0x006f
            r7 = r31
            boolean r8 = r12.OooO0oo(r7)
            if (r8 == 0) goto L_0x0081
            r8 = 2048(0x800, float:2.87E-42)
            goto L_0x0083
        L_0x0081:
            r8 = 1024(0x400, float:1.435E-42)
        L_0x0083:
            r2 = r2 | r8
        L_0x0084:
            r8 = 57344(0xe000, float:8.0356E-41)
            r8 = r8 & r14
            if (r8 != 0) goto L_0x009f
            r8 = r13 & 16
            if (r8 != 0) goto L_0x0099
            r8 = r32
            boolean r9 = r12.OooO0oO(r8)
            if (r9 == 0) goto L_0x009b
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L_0x009d
        L_0x0099:
            r8 = r32
        L_0x009b:
            r9 = 8192(0x2000, float:1.14794E-41)
        L_0x009d:
            r2 = r2 | r9
            goto L_0x00a1
        L_0x009f:
            r8 = r32
        L_0x00a1:
            r9 = r13 & 32
            r10 = 458752(0x70000, float:6.42848E-40)
            if (r9 == 0) goto L_0x00ad
            r11 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 | r11
        L_0x00aa:
            r11 = r33
            goto L_0x00c0
        L_0x00ad:
            r11 = r14 & r10
            if (r11 != 0) goto L_0x00aa
            r11 = r33
            boolean r16 = r12.OooO0oO(r11)
            if (r16 == 0) goto L_0x00bc
            r16 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00be
        L_0x00bc:
            r16 = 65536(0x10000, float:9.18355E-41)
        L_0x00be:
            r2 = r2 | r16
        L_0x00c0:
            r16 = 3670016(0x380000, float:5.142788E-39)
            r17 = r14 & r16
            if (r17 != 0) goto L_0x00da
            r17 = r13 & 64
            r10 = r34
            if (r17 != 0) goto L_0x00d5
            boolean r17 = r12.OooO0oO(r10)
            if (r17 == 0) goto L_0x00d5
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00d7
        L_0x00d5:
            r17 = 524288(0x80000, float:7.34684E-40)
        L_0x00d7:
            r2 = r2 | r17
            goto L_0x00dc
        L_0x00da:
            r10 = r34
        L_0x00dc:
            r1 = r13 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x00e7
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            r2 = r2 | r17
            r3 = r35
            goto L_0x00fc
        L_0x00e7:
            r17 = 29360128(0x1c00000, float:7.052966E-38)
            r17 = r14 & r17
            r3 = r35
            if (r17 != 0) goto L_0x00fc
            boolean r17 = r12.OooO0oo(r3)
            if (r17 == 0) goto L_0x00f8
            r17 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x00fa
        L_0x00f8:
            r17 = 4194304(0x400000, float:5.877472E-39)
        L_0x00fa:
            r2 = r2 | r17
        L_0x00fc:
            r3 = r13 & 256(0x100, float:3.59E-43)
            if (r3 == 0) goto L_0x0104
            r3 = 100663296(0x6000000, float:2.4074124E-35)
        L_0x0102:
            r2 = r2 | r3
            goto L_0x0115
        L_0x0104:
            r3 = 234881024(0xe000000, float:1.5777218E-30)
            r3 = r3 & r14
            if (r3 != 0) goto L_0x0115
            boolean r3 = r12.OooO0oO(r15)
            if (r3 == 0) goto L_0x0112
            r3 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x0102
        L_0x0112:
            r3 = 33554432(0x2000000, float:9.403955E-38)
            goto L_0x0102
        L_0x0115:
            r3 = 191739611(0xb6db6db, float:4.5782105E-32)
            r3 = r3 & r2
            r5 = 38347922(0x2492492, float:1.4777643E-37)
            if (r3 != r5) goto L_0x0138
            boolean r3 = r12.OoooO0()
            if (r3 != 0) goto L_0x0125
            goto L_0x0138
        L_0x0125:
            r12.o0OoOo0()
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r7
            r5 = r8
            r7 = r10
            r6 = r11
            r27 = r12
            r8 = r35
            goto L_0x0233
        L_0x0138:
            r12.o00O0O()
            r3 = r14 & 1
            r5 = -3670017(0xffffffffffc7ffff, float:NaN)
            r17 = -57345(0xffffffffffff1fff, float:NaN)
            if (r3 == 0) goto L_0x0172
            boolean r3 = r12.Oooo0oO()
            if (r3 == 0) goto L_0x014c
            goto L_0x0172
        L_0x014c:
            r12.o0OoOo0()
            r0 = r13 & 2
            if (r0 == 0) goto L_0x0155
            r2 = r2 & -113(0xffffffffffffff8f, float:NaN)
        L_0x0155:
            r0 = r13 & 16
            if (r0 == 0) goto L_0x015b
            r2 = r2 & r17
        L_0x015b:
            r0 = r13 & 64
            if (r0 == 0) goto L_0x0160
            r2 = r2 & r5
        L_0x0160:
            r17 = r28
            r18 = r29
            r19 = r30
            r24 = r35
            r20 = r7
            r21 = r8
            r23 = r10
            r22 = r11
            goto L_0x01d7
        L_0x0172:
            if (r0 == 0) goto L_0x0177
            oOOO0O0O.o000000o.OyIbF7L6XB r0 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x0179
        L_0x0177:
            r0 = r28
        L_0x0179:
            r3 = r13 & 2
            if (r3 == 0) goto L_0x0184
            androidx.compose.foundation.lazy.R7N8DF4OVS r3 = BsUTWEAMAI(r12)
            r2 = r2 & -113(0xffffffffffffff8f, float:NaN)
            goto L_0x0186
        L_0x0184:
            r3 = r29
        L_0x0186:
            r5 = 0
            if (r4 == 0) goto L_0x0190
            float r4 = (float) r5
            oOOO0O0O.OooooOo.OooOoOO r5 = new oOOO0O0O.OooooOo.OooOoOO
            r5.<init>(r4, r4, r4, r4)
            goto L_0x0192
        L_0x0190:
            r5 = r30
        L_0x0192:
            if (r6 == 0) goto L_0x0195
            r7 = 0
        L_0x0195:
            r4 = r13 & 16
            if (r4 == 0) goto L_0x01a7
            if (r7 != 0) goto L_0x01a0
            oOOO0O0O.OooooOo.R7N8DF4OVS r4 = androidx.compose.foundation.layout.Wja3o2vx62.BsUTWEAMAI()
            goto L_0x01a4
        L_0x01a0:
            oOOO0O0O.OooooOo.R7N8DF4OVS r4 = androidx.compose.foundation.layout.Wja3o2vx62.eyd3OXAZgV()
        L_0x01a4:
            r2 = r2 & r17
            goto L_0x01a8
        L_0x01a7:
            r4 = r8
        L_0x01a8:
            if (r9 == 0) goto L_0x01af
            oOOO0O0O.o000000o.eyd3OXAZgV r6 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OooO0OO()
            goto L_0x01b0
        L_0x01af:
            r6 = r11
        L_0x01b0:
            r8 = r13 & 64
            if (r8 == 0) goto L_0x01bd
            androidx.compose.foundation.gestures.eyd3OXAZgV r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOoOO(r12)
            r9 = -3670017(0xffffffffffc7ffff, float:NaN)
            r2 = r2 & r9
            goto L_0x01be
        L_0x01bd:
            r8 = r10
        L_0x01be:
            if (r1 == 0) goto L_0x01d2
            r1 = 1
            r17 = r0
            r24 = r1
        L_0x01c5:
            r18 = r3
            r21 = r4
            r19 = r5
            r22 = r6
            r20 = r7
            r23 = r8
            goto L_0x01d7
        L_0x01d2:
            r24 = r35
            r17 = r0
            goto L_0x01c5
        L_0x01d7:
            r12.OooOoO0()
            r0 = r2 & 14
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            r1 = r2 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            r1 = r2 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            r1 = r2 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r1
            int r1 = r2 >> 3
            r3 = 458752(0x70000, float:6.42848E-40)
            r3 = r3 & r1
            r0 = r0 | r3
            r1 = r1 & r16
            r0 = r0 | r1
            int r1 = r2 << 12
            r3 = 1879048192(0x70000000, float:1.58456325E29)
            r1 = r1 & r3
            r16 = r0 | r1
            int r0 = r2 >> 12
            r0 = r0 & 14
            int r1 = r2 >> 21
            r1 = r1 & 112(0x70, float:1.57E-43)
            r25 = r0 | r1
            r7 = 0
            r8 = 0
            r4 = 0
            r26 = 384(0x180, float:5.38E-43)
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r5 = r23
            r6 = r24
            r9 = r22
            r10 = r21
            r11 = r36
            r27 = r12
            r13 = r16
            r14 = r25
            r15 = r26
            Wja3o2vx62(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
        L_0x0233:
            androidx.compose.runtime.OooO0Oo r12 = r27.OooOoo0()
            if (r12 != 0) goto L_0x023a
            goto L_0x0249
        L_0x023a:
            androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1 r13 = new androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
            r0 = r13
            r9 = r36
            r10 = r38
            r11 = r39
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.OooOoO0(r13)
        L_0x0249:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.Wja3o2vx62.eyd3OXAZgV(oOOO0O0O.o000000o.OooO0O0, androidx.compose.foundation.lazy.R7N8DF4OVS, oOOO0O0O.OooooOo.OooOoO, boolean, oOOO0O0O.OooooOo.R7N8DF4OVS, oOOO0O0O.o000000o.eyd3OXAZgV, oOOO0O0O.OooooO0.OooO0OO, boolean, kotlin.jvm.functions.Function1, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }
}
