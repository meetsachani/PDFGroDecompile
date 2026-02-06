package androidx.compose.foundation.lazy.grid;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.saveable.Wja3o2vx62;
import oOOO0O0O.Oooooo.C1012SJowARcXwM;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

public abstract class DxDJysLV5r {
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0145  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x016d  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x017b  */
    /* JADX WARNING: Removed duplicated region for block: B:212:0x0476  */
    /* JADX WARNING: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0110  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0129  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x012d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void HISPj7KHQ7(oOOO0O0O.o000000o.OooO0O0 r26, androidx.compose.foundation.lazy.grid.SJowARcXwM r27, kotlin.jvm.functions.Function2 r28, oOOO0O0O.OooooOo.C0971OooOoO r29, boolean r30, boolean r31, oOOO0O0O.OooooO0.C0911OooO0OO r32, boolean r33, oOOO0O0O.OooooOo.C0950OooO0OO r34, oOOO0O0O.OooooOo.C0992R7N8DF4OVS r35, kotlin.jvm.functions.Function1 r36, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r37, int r38, int r39, int r40) {
        /*
            r0 = r27
            r12 = r28
            r13 = r31
            r14 = r33
            r15 = r34
            r11 = r35
            r10 = r36
            r9 = r38
            r8 = r40
            java.lang.String r1 = "state"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            java.lang.String r1 = "slotSizesSums"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r1)
            java.lang.String r1 = "verticalArrangement"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r1)
            java.lang.String r1 = "horizontalArrangement"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r1)
            java.lang.String r1 = "content"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r1)
            r7 = r37
            androidx.compose.runtime.DxDJysLV5r r7 = (androidx.compose.runtime.DxDJysLV5r) r7
            r1 = 152645664(0x9193020, float:1.8439333E-33)
            r7.o0ooOOo(r1)
            r1 = r8 & 1
            if (r1 == 0) goto L_0x003f
            r4 = r9 | 6
            r5 = r4
            r4 = r26
            goto L_0x0053
        L_0x003f:
            r4 = r9 & 14
            if (r4 != 0) goto L_0x0050
            r4 = r26
            boolean r5 = r7.OooO0oO(r4)
            if (r5 == 0) goto L_0x004d
            r5 = 4
            goto L_0x004e
        L_0x004d:
            r5 = 2
        L_0x004e:
            r5 = r5 | r9
            goto L_0x0053
        L_0x0050:
            r4 = r26
            r5 = r9
        L_0x0053:
            r6 = r8 & 2
            if (r6 == 0) goto L_0x005a
            r5 = r5 | 48
            goto L_0x006a
        L_0x005a:
            r6 = r9 & 112(0x70, float:1.57E-43)
            if (r6 != 0) goto L_0x006a
            boolean r6 = r7.OooO0oO(r0)
            if (r6 == 0) goto L_0x0067
            r6 = 32
            goto L_0x0069
        L_0x0067:
            r6 = 16
        L_0x0069:
            r5 = r5 | r6
        L_0x006a:
            r6 = r8 & 4
            if (r6 == 0) goto L_0x0071
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L_0x0081
        L_0x0071:
            r6 = r9 & 896(0x380, float:1.256E-42)
            if (r6 != 0) goto L_0x0081
            boolean r6 = r7.OooO0oO(r12)
            if (r6 == 0) goto L_0x007e
            r6 = 256(0x100, float:3.59E-43)
            goto L_0x0080
        L_0x007e:
            r6 = 128(0x80, float:1.794E-43)
        L_0x0080:
            r5 = r5 | r6
        L_0x0081:
            r6 = r8 & 8
            if (r6 == 0) goto L_0x008a
            r5 = r5 | 3072(0xc00, float:4.305E-42)
        L_0x0087:
            r2 = r29
            goto L_0x009d
        L_0x008a:
            r2 = r9 & 7168(0x1c00, float:1.0045E-41)
            if (r2 != 0) goto L_0x0087
            r2 = r29
            boolean r16 = r7.OooO0oO(r2)
            if (r16 == 0) goto L_0x0099
            r16 = 2048(0x800, float:2.87E-42)
            goto L_0x009b
        L_0x0099:
            r16 = 1024(0x400, float:1.435E-42)
        L_0x009b:
            r5 = r5 | r16
        L_0x009d:
            r16 = r8 & 16
            if (r16 == 0) goto L_0x00a6
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            r3 = r30
            goto L_0x00bc
        L_0x00a6:
            r17 = 57344(0xe000, float:8.0356E-41)
            r17 = r9 & r17
            r3 = r30
            if (r17 != 0) goto L_0x00bc
            boolean r18 = r7.OooO0oo(r3)
            if (r18 == 0) goto L_0x00b8
            r18 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00ba
        L_0x00b8:
            r18 = 8192(0x2000, float:1.14794E-41)
        L_0x00ba:
            r5 = r5 | r18
        L_0x00bc:
            r18 = r8 & 32
            if (r18 == 0) goto L_0x00c5
            r18 = 196608(0x30000, float:2.75506E-40)
        L_0x00c2:
            r5 = r5 | r18
            goto L_0x00d7
        L_0x00c5:
            r18 = 458752(0x70000, float:6.42848E-40)
            r18 = r9 & r18
            if (r18 != 0) goto L_0x00d7
            boolean r18 = r7.OooO0oo(r13)
            if (r18 == 0) goto L_0x00d4
            r18 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00c2
        L_0x00d4:
            r18 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00c2
        L_0x00d7:
            r18 = 3670016(0x380000, float:5.142788E-39)
            r18 = r9 & r18
            if (r18 != 0) goto L_0x00f1
            r18 = r8 & 64
            r2 = r32
            if (r18 != 0) goto L_0x00ec
            boolean r18 = r7.OooO0oO(r2)
            if (r18 == 0) goto L_0x00ec
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00ee
        L_0x00ec:
            r18 = 524288(0x80000, float:7.34684E-40)
        L_0x00ee:
            r5 = r5 | r18
            goto L_0x00f3
        L_0x00f1:
            r2 = r32
        L_0x00f3:
            r2 = r8 & 128(0x80, float:1.794E-43)
            if (r2 == 0) goto L_0x00fb
            r2 = 12582912(0xc00000, float:1.7632415E-38)
        L_0x00f9:
            r5 = r5 | r2
            goto L_0x010c
        L_0x00fb:
            r2 = 29360128(0x1c00000, float:7.052966E-38)
            r2 = r2 & r9
            if (r2 != 0) goto L_0x010c
            boolean r2 = r7.OooO0oo(r14)
            if (r2 == 0) goto L_0x0109
            r2 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x00f9
        L_0x0109:
            r2 = 4194304(0x400000, float:5.877472E-39)
            goto L_0x00f9
        L_0x010c:
            r2 = r8 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L_0x0114
            r2 = 100663296(0x6000000, float:2.4074124E-35)
        L_0x0112:
            r5 = r5 | r2
            goto L_0x0125
        L_0x0114:
            r2 = 234881024(0xe000000, float:1.5777218E-30)
            r2 = r2 & r9
            if (r2 != 0) goto L_0x0125
            boolean r2 = r7.OooO0oO(r15)
            if (r2 == 0) goto L_0x0122
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x0112
        L_0x0122:
            r2 = 33554432(0x2000000, float:9.403955E-38)
            goto L_0x0112
        L_0x0125:
            r2 = r8 & 512(0x200, float:7.175E-43)
            if (r2 == 0) goto L_0x012d
            r2 = 805306368(0x30000000, float:4.656613E-10)
        L_0x012b:
            r5 = r5 | r2
            goto L_0x013e
        L_0x012d:
            r2 = 1879048192(0x70000000, float:1.58456325E29)
            r2 = r2 & r9
            if (r2 != 0) goto L_0x013e
            boolean r2 = r7.OooO0oO(r11)
            if (r2 == 0) goto L_0x013b
            r2 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x012b
        L_0x013b:
            r2 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x012b
        L_0x013e:
            r2 = r8 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L_0x0145
            r2 = r39 | 6
            goto L_0x0157
        L_0x0145:
            r2 = r39 & 14
            if (r2 != 0) goto L_0x0155
            boolean r2 = r7.OooO0oO(r10)
            if (r2 == 0) goto L_0x0151
            r2 = 4
            goto L_0x0152
        L_0x0151:
            r2 = 2
        L_0x0152:
            r2 = r39 | r2
            goto L_0x0157
        L_0x0155:
            r2 = r39
        L_0x0157:
            r18 = 1533916891(0x5b6db6db, float:6.6910621E16)
            r3 = r5 & r18
            r4 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r4) goto L_0x017b
            r2 = r2 & 11
            r3 = 2
            if (r2 != r3) goto L_0x017b
            boolean r2 = r7.OoooO0()
            if (r2 != 0) goto L_0x016d
            goto L_0x017b
        L_0x016d:
            r7.o0OoOo0()
            r2 = r26
            r5 = r29
            r6 = r30
            r8 = r32
            r14 = r7
            goto L_0x046f
        L_0x017b:
            r7.o00O0O()
            r2 = r9 & 1
            oOOO0O0O.o000000o.OyIbF7L6XB r4 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            r3 = 0
            r17 = -3670017(0xffffffffffc7ffff, float:NaN)
            if (r2 == 0) goto L_0x01a2
            boolean r2 = r7.Oooo0oO()
            if (r2 == 0) goto L_0x018f
            goto L_0x01a2
        L_0x018f:
            r7.o0OoOo0()
            r1 = r8 & 64
            if (r1 == 0) goto L_0x0198
            r5 = r5 & r17
        L_0x0198:
            r6 = r26
            r16 = r29
            r17 = r32
            r1 = r5
            r5 = r30
            goto L_0x01ce
        L_0x01a2:
            if (r1 == 0) goto L_0x01a6
            r1 = r4
            goto L_0x01a8
        L_0x01a6:
            r1 = r26
        L_0x01a8:
            if (r6 == 0) goto L_0x01b1
            float r2 = (float) r3
            oOOO0O0O.OooooOo.OooOoOO r6 = new oOOO0O0O.OooooOo.OooOoOO
            r6.<init>(r2, r2, r2, r2)
            goto L_0x01b3
        L_0x01b1:
            r6 = r29
        L_0x01b3:
            if (r16 == 0) goto L_0x01b7
            r2 = r3
            goto L_0x01b9
        L_0x01b7:
            r2 = r30
        L_0x01b9:
            r16 = r8 & 64
            if (r16 == 0) goto L_0x01cb
            androidx.compose.foundation.gestures.eyd3OXAZgV r16 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOoOO(r7)
            r5 = r5 & r17
            r17 = r16
        L_0x01c5:
            r16 = r6
            r6 = r1
            r1 = r5
            r5 = r2
            goto L_0x01ce
        L_0x01cb:
            r17 = r32
            goto L_0x01c5
        L_0x01ce:
            r7.OooOoO0()
            r2 = 1809802212(0x6bdf63e4, float:5.4012436E26)
            r7.o0ooOO0(r2)
            oOOO0O0O.Ooooo0o.OooOOO r2 = androidx.compose.foundation.Wja3o2vx62.Wja3o2vx62(r7)
            r7.OooOo(r3)
            r3 = 1895482293(0x70fac3b5, float:6.208628E29)
            r7.o0ooOO0(r3)
            oOOO0O0O.o00oO0o.Oooo0oO r3 = androidx.compose.runtime.BsUTWEAMAI.OyIbF7L6XB(r10, r7)
            r26 = r2
            r2 = 1157296644(0x44faf204, float:2007.563)
            r7.o0ooOO0(r2)
            boolean r18 = r7.OooO0oO(r0)
            java.lang.Object r2 = r7.OooooOo()
            if (r18 != 0) goto L_0x0205
            java.lang.Object r12 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r2 != r12) goto L_0x0201
            goto L_0x0205
        L_0x0201:
            r18 = r4
        L_0x0203:
            r4 = 0
            goto L_0x0233
        L_0x0205:
            oOOO0O0O.o00oO0o.o000000 r2 = androidx.compose.runtime.snapshots.eyd3OXAZgV.threadSnapshot
            java.lang.Object r2 = r2.HISPj7KHQ7()
            oOOO0O0O.o000000.SJowARcXwM r2 = (oOOO0O0O.o000000.SJowARcXwM) r2
            r18 = r4
            r4 = 0
            r12 = 0
            oOOO0O0O.o000000.SJowARcXwM r2 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOO0(r2, r4, r12)
            oOOO0O0O.o000000.SJowARcXwM r4 = r2.OooO0OO()     // Catch:{ all -> 0x049d }
            int r12 = r27.OooO00o()     // Catch:{ all -> 0x0498 }
            oOOO0O0O.oO0oOOoO.SJowARcXwM r12 = oOOO0O0O.Oooooo.C1010OyIbF7L6XB.HISPj7KHQ7(r12)     // Catch:{ all -> 0x0498 }
            oOOO0O0O.o000000.SJowARcXwM.OooOO0(r4)     // Catch:{ all -> 0x049d }
            r2.DxDJysLV5r()
            oOOO0O0O.o00oO0o.Oooo00o r2 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            androidx.compose.runtime.ParcelableSnapshotMutableState r2 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r12, r2)
            r7.o000000(r2)
            goto L_0x0203
        L_0x0233:
            r7.OooOo(r4)
            oOOO0O0O.o00oO0o.Oooo0oO r2 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r2
            androidx.compose.foundation.lazy.grid.LazyGridItemProviderImplKt$rememberItemProvider$1 r4 = new androidx.compose.foundation.lazy.grid.LazyGridItemProviderImplKt$rememberItemProvider$1
            r12 = 0
            r4.<init>(r0, r2, r12)
            oOOO0O0O.o00oO0o.C3017OooOo.BsUTWEAMAI(r2, r4, r7)
            r4 = 1157296644(0x44faf204, float:2007.563)
            r7.o0ooOO0(r4)
            boolean r4 = r7.OooO0oO(r2)
            java.lang.Object r12 = r7.OooooOo()
            if (r4 != 0) goto L_0x025a
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r12 != r4) goto L_0x0258
            goto L_0x025a
        L_0x0258:
            r2 = 0
            goto L_0x026c
        L_0x025a:
            androidx.compose.foundation.lazy.grid.Wja3o2vx62 r12 = new androidx.compose.foundation.lazy.grid.Wja3o2vx62
            androidx.compose.foundation.lazy.grid.LazyGridItemProviderImplKt$rememberItemProvider$2$1 r4 = new androidx.compose.foundation.lazy.grid.LazyGridItemProviderImplKt$rememberItemProvider$2$1
            r4.<init>(r3, r2)
            androidx.compose.runtime.SJowARcXwM r2 = androidx.compose.runtime.BsUTWEAMAI.BsUTWEAMAI(r4)
            r12.<init>(r2)
            r7.o000000(r12)
            goto L_0x0258
        L_0x026c:
            r7.OooOo(r2)
            androidx.compose.foundation.lazy.grid.Wja3o2vx62 r12 = (androidx.compose.foundation.lazy.grid.Wja3o2vx62) r12
            r7.OooOo(r2)
            r2 = 773894976(0x2e20b340, float:3.6538994E-11)
            r7.o0ooOO0(r2)
            r2 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r7.o0ooOO0(r2)
            java.lang.Object r2 = r7.OooooOo()
            java.lang.Object r3 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r2 != r3) goto L_0x0294
            kotlin.coroutines.EmptyCoroutineContext r2 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r2 = oOOO0O0O.o00oO0o.C3017OooOo.SJowARcXwM(r2, r7)
            androidx.compose.runtime.R7N8DF4OVS r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.DxDJysLV5r(r2, r7)
        L_0x0294:
            r3 = 0
            r7.OooOo(r3)
            androidx.compose.runtime.R7N8DF4OVS r2 = (androidx.compose.runtime.R7N8DF4OVS) r2
            oOOO0O0O.oO0oOoO0.OooOo0 r4 = r2.eyd3OXAZgV()
            r7.OooOo(r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r31)
            r3 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r7.o0ooOO0(r3)
            boolean r3 = r7.OooO0oO(r0)
            boolean r2 = r7.OooO0oO(r2)
            r2 = r2 | r3
            java.lang.Object r3 = r7.OooooOo()
            if (r2 != 0) goto L_0x02c3
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r2) goto L_0x02c1
            goto L_0x02c3
        L_0x02c1:
            r2 = 0
            goto L_0x02cc
        L_0x02c3:
            androidx.compose.foundation.lazy.grid.HISPj7KHQ7 r3 = new androidx.compose.foundation.lazy.grid.HISPj7KHQ7
            r3.<init>(r4, r13)
            r7.o000000(r3)
            goto L_0x02c1
        L_0x02cc:
            r7.OooOo(r2)
            androidx.compose.foundation.lazy.grid.HISPj7KHQ7 r3 = (androidx.compose.foundation.lazy.grid.HISPj7KHQ7) r3
            r0.OooOO0(r3)
            r1 = r1 & 112(0x70, float:1.57E-43)
            r2 = 1958911962(0x74c29fda, float:1.2335788E32)
            r7.o0ooOO0(r2)
            java.lang.Boolean r19 = java.lang.Boolean.valueOf(r5)
            java.lang.Boolean r20 = java.lang.Boolean.valueOf(r31)
            r2 = r1
            r1 = r27
            r15 = r2
            r21 = 0
            r2 = r26
            r14 = r21
            r21 = r3
            r3 = r28
            r23 = r4
            r22 = r18
            r4 = r16
            r29 = r5
            r5 = r19
            r24 = r6
            r6 = r20
            r14 = r7
            r7 = r35
            r8 = r34
            r9 = r21
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7, r8, r9}
            r9 = -568225417(0xffffffffde219177, float:-2.91055434E18)
            r14.o0ooOO0(r9)
            r2 = 0
            r3 = 0
        L_0x0313:
            r4 = 9
            if (r3 >= r4) goto L_0x0321
            r4 = r1[r3]
            boolean r4 = r14.OooO0oO(r4)
            r2 = r2 | r4
            int r3 = r3 + 1
            goto L_0x0313
        L_0x0321:
            java.lang.Object r1 = r14.OooooOo()
            if (r2 != 0) goto L_0x0332
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r2) goto L_0x032e
            goto L_0x0332
        L_0x032e:
            r32 = r12
        L_0x0330:
            r2 = 0
            goto L_0x0353
        L_0x0332:
            androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1 r8 = new androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1
            r1 = r8
            r2 = r31
            r3 = r16
            r4 = r29
            r5 = r27
            r6 = r12
            r7 = r28
            r32 = r12
            r12 = r8
            r8 = r34
            r9 = r35
            r10 = r21
            r11 = r26
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r14.o000000(r12)
            r1 = r12
            goto L_0x0330
        L_0x0353:
            r14.OooOo(r2)
            r9 = r1
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r14.OooOo(r2)
            r0.OooOOO0(r13)
            r12 = r32
            Wja3o2vx62(r12, r0, r14, r15)
            if (r13 == 0) goto L_0x036a
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
        L_0x0368:
            r8 = r1
            goto L_0x036d
        L_0x036a:
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
            goto L_0x0368
        L_0x036d:
            oOOO0O0O.o0000OO.OooOoo0 r1 = r27.OooO0o()
            r10 = r24
            oOOO0O0O.o000000o.OooO0O0 r1 = r10.OoooO0O(r1)
            androidx.compose.foundation.lazy.HISPj7KHQ7 r3 = r27.cWbN6pumKk()
            oOOO0O0O.o000000o.OooO0O0 r11 = r1.OoooO0O(r3)
            java.lang.String r1 = "itemProvider"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r1)
            java.lang.String r1 = "coroutineScope"
            r3 = r23
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r1)
            r1 = 1364424801(0x51537861, float:5.6766108E10)
            r14.o0ooOO0(r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r31)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r29)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r33)
            java.lang.Object[] r1 = new java.lang.Object[]{r12, r0, r1, r4, r5}
            r4 = -568225417(0xffffffffde219177, float:-2.91055434E18)
            r14.o0ooOO0(r4)
            r4 = r2
            r5 = r4
        L_0x03a9:
            r6 = 5
            if (r4 >= r6) goto L_0x03b6
            r6 = r1[r4]
            boolean r6 = r14.OooO0oO(r6)
            r5 = r5 | r6
            int r4 = r4 + 1
            goto L_0x03a9
        L_0x03b6:
            java.lang.Object r1 = r14.OooooOo()
            if (r5 != 0) goto L_0x03c9
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r4) goto L_0x03c3
            goto L_0x03c9
        L_0x03c3:
            r15 = r29
            r24 = r10
            r10 = r2
            goto L_0x041a
        L_0x03c9:
            androidx.compose.foundation.lazy.grid.LazySemanticsKt$lazyGridSemantics$1$indexForKeyMapping$1 r4 = new androidx.compose.foundation.lazy.grid.LazySemanticsKt$lazyGridSemantics$1$indexForKeyMapping$1
            r4.<init>(r12)
            oOOO0O0O.o0000o0.R7N8DF4OVS r5 = new oOOO0O0O.o0000o0.R7N8DF4OVS
            androidx.compose.foundation.lazy.grid.LazySemanticsKt$lazyGridSemantics$1$accessibilityScrollState$1 r1 = new androidx.compose.foundation.lazy.grid.LazySemanticsKt$lazyGridSemantics$1$accessibilityScrollState$1
            r1.<init>(r0)
            androidx.compose.foundation.lazy.grid.LazySemanticsKt$lazyGridSemantics$1$accessibilityScrollState$2 r6 = new androidx.compose.foundation.lazy.grid.LazySemanticsKt$lazyGridSemantics$1$accessibilityScrollState$2
            r6.<init>(r0, r12)
            r15 = r29
            r5.<init>(r1, r6, r15)
            r7 = r2
            if (r33 == 0) goto L_0x03e9
            androidx.compose.foundation.lazy.grid.LazySemanticsKt$lazyGridSemantics$1$scrollByAction$1 r1 = new androidx.compose.foundation.lazy.grid.LazySemanticsKt$lazyGridSemantics$1$scrollByAction$1
            r1.<init>(r13, r3, r0)
            r6 = r1
            goto L_0x03ea
        L_0x03e9:
            r6 = 0
        L_0x03ea:
            if (r33 == 0) goto L_0x03f4
            androidx.compose.foundation.lazy.grid.LazySemanticsKt$lazyGridSemantics$1$scrollToIndexAction$1 r1 = new androidx.compose.foundation.lazy.grid.LazySemanticsKt$lazyGridSemantics$1$scrollToIndexAction$1
            r1.<init>(r0, r3)
            r18 = r1
            goto L_0x03f6
        L_0x03f4:
            r18 = 0
        L_0x03f6:
            oOOO0O0O.o0000o0.Wja3o2vx62 r3 = new oOOO0O0O.o0000o0.Wja3o2vx62
            r1 = -1
            r3.<init>(r1, r1)
            androidx.compose.foundation.lazy.grid.LazySemanticsKt$lazyGridSemantics$1$1 r2 = new androidx.compose.foundation.lazy.grid.LazySemanticsKt$lazyGridSemantics$1$1
            r1 = r2
            r0 = r2
            r2 = r4
            r19 = r3
            r3 = r31
            r4 = r5
            r5 = r6
            r6 = r18
            r24 = r10
            r10 = r7
            r7 = r19
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r1 = r22
            oOOO0O0O.o000000o.OooO0O0 r1 = androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(r1, r10, r0)
            r14.o000000(r1)
        L_0x041a:
            r14.OooOo(r10)
            oOOO0O0O.o000000o.OooO0O0 r1 = (oOOO0O0O.o000000o.OooO0O0) r1
            oOOO0O0O.o000000o.OooO0O0 r0 = r11.OoooO0O(r1)
            r14.OooOo(r10)
            oOOO0O0O.o000000o.OooO0O0 r0 = oOOO0O0O.Ooooo0o.C0901SJowARcXwM.HISPj7KHQ7(r0, r8)
            r4 = r26
            oOOO0O0O.o000000o.OooO0O0 r1 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOo0(r0, r4)
            r0 = -1163690407(0xffffffffbaa37e59, float:-0.0012473568)
            r14.o0ooOO0(r0)
            r0 = r15 ^ 1
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r2 = r14.OooOOOO(r2)
            androidx.compose.ui.unit.LayoutDirection r3 = androidx.compose.ui.unit.LayoutDirection.Rtl
            if (r2 != r3) goto L_0x0448
            if (r13 != 0) goto L_0x0448
            r6 = r15
            goto L_0x0449
        L_0x0448:
            r6 = r0
        L_0x0449:
            r14.OooOo(r10)
            oOOO0O0O.OooooOO.OooO0OO r0 = r27.OooO0OO()
            r2 = r27
            r3 = r8
            r5 = r33
            r7 = r17
            r8 = r0
            oOOO0O0O.o000000o.OooO0O0 r2 = androidx.compose.foundation.gestures.OooO0OO.DxDJysLV5r(r1, r2, r3, r4, r5, r6, r7, r8)
            oOOO0O0O.OoooooO.OooO0OO r3 = r27.OooO0o0()
            r6 = 0
            r7 = 0
            r1 = r12
            r4 = r9
            r5 = r14
            androidx.compose.foundation.lazy.layout.Wja3o2vx62.HISPj7KHQ7(r1, r2, r3, r4, r5, r6, r7)
            r6 = r15
            r5 = r16
            r8 = r17
            r2 = r24
        L_0x046f:
            androidx.compose.runtime.OooO0Oo r0 = r14.OooOoo0()
            if (r0 != 0) goto L_0x0476
            goto L_0x0497
        L_0x0476:
            androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$2 r15 = new androidx.compose.foundation.lazy.grid.LazyGridKt$LazyGrid$2
            r1 = r15
            r3 = r27
            r4 = r28
            r7 = r31
            r9 = r33
            r10 = r34
            r11 = r35
            r12 = r36
            r13 = r38
            r14 = r39
            r25 = r15
            r15 = r40
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1 = r25
            r0.OooOoO0(r1)
        L_0x0497:
            return
        L_0x0498:
            r0 = move-exception
            oOOO0O0O.o000000.SJowARcXwM.OooOO0(r4)     // Catch:{ all -> 0x049d }
            throw r0     // Catch:{ all -> 0x049d }
        L_0x049d:
            r0 = move-exception
            r2.DxDJysLV5r()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.DxDJysLV5r.HISPj7KHQ7(oOOO0O0O.o000000o.OooO0O0, androidx.compose.foundation.lazy.grid.SJowARcXwM, kotlin.jvm.functions.Function2, oOOO0O0O.OooooOo.OooOoO, boolean, boolean, oOOO0O0O.OooooO0.OooO0OO, boolean, oOOO0O0O.OooooOo.OooO0OO, oOOO0O0O.OooooOo.R7N8DF4OVS, kotlin.jvm.functions.Function1, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int, int):void");
    }

    public static final void Wja3o2vx62(C1012SJowARcXwM sJowARcXwM, SJowARcXwM sJowARcXwM2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(950944068);
        if ((i & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(sJowARcXwM) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(sJowARcXwM2) ? 32 : 16;
        }
        if ((i2 & 91) != 18 || !dxDJysLV5r.OoooO0()) {
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) sJowARcXwM;
            if (wja3o2vx62.eyd3OXAZgV() > 0) {
                sJowARcXwM2.OooOOOO(wja3o2vx62);
            }
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new LazyGridKt$ScrollPositionUpdater$1(sJowARcXwM, sJowARcXwM2, i));
        }
    }

    public static final SJowARcXwM eyd3OXAZgV(C3061cWbN6pumKk cwbn6pumkk) {
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(29186956);
        SJowARcXwM sJowARcXwM = (SJowARcXwM) Wja3o2vx62.Wja3o2vx62(new Object[0], SJowARcXwM.Saver, new LazyGridStateKt$rememberLazyGridState$1(0, 0), dxDJysLV5r, 72, 4);
        dxDJysLV5r.OooOo(false);
        return sJowARcXwM;
    }
}
