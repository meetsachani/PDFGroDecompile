package oOOO0O0O.o0Oo00o0;

import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4649Oooo0OO;

/* renamed from: oOOO0O0O.o0Oo00o0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4554HISPj7KHQ7 extends DxDJysLV5r {
    private static final int TYPE_PRIVATE_COMMAND = 255;
    private static final int TYPE_SPLICE_INSERT = 5;
    private static final int TYPE_SPLICE_NULL = 0;
    private static final int TYPE_SPLICE_SCHEDULE = 4;
    private static final int TYPE_TIME_SIGNAL = 6;
    private final C4643OooOoo0 sectionData = new C4643OooOoo0();
    private final C4641OooOoOO sectionHeader = new C4641OooOoOO();
    private C4649Oooo0OO timestampAdjuster;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: com.google.android.exoplayer2.metadata.scte35.PrivateCommand} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r23v1, resolved type: com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: com.google.android.exoplayer2.metadata.scte35.PrivateCommand} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v27, resolved type: com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v28, resolved type: com.google.android.exoplayer2.metadata.scte35.PrivateCommand} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v29, resolved type: com.google.android.exoplayer2.metadata.scte35.PrivateCommand} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: com.google.android.exoplayer2.metadata.scte35.PrivateCommand} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v30, resolved type: com.google.android.exoplayer2.metadata.scte35.PrivateCommand} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v31, resolved type: com.google.android.exoplayer2.metadata.scte35.PrivateCommand} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.exoplayer2.metadata.Metadata OooO0O0(oOOO0O0O.o0OOoo0o.C4486DxDJysLV5r r57, java.nio.ByteBuffer r58) {
        /*
            r56 = this;
            r0 = r56
            r1 = r57
            r3 = 32
            r4 = 1
            oOOO0O0O.o0Oo0Oo.Oooo0OO r5 = r0.timestampAdjuster
            if (r5 == 0) goto L_0x0015
            long r6 = r1.o0000Oo
            long r8 = r5.BsUTWEAMAI()
            int r5 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r5 == 0) goto L_0x0026
        L_0x0015:
            oOOO0O0O.o0Oo0Oo.Oooo0OO r5 = new oOOO0O0O.o0Oo0Oo.Oooo0OO
            long r6 = r1.o0000OOo
            r5.<init>(r6)
            r0.timestampAdjuster = r5
            long r6 = r1.o0000OOo
            long r8 = r1.o0000Oo
            long r6 = r6 - r8
            r5.HISPj7KHQ7(r6)
        L_0x0026:
            byte[] r1 = r58.array()
            int r5 = r58.limit()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = r0.sectionData
            r6.OooOoO0(r1, r5)
            oOOO0O0O.o0Oo0Oo.OooOoOO r6 = r0.sectionHeader
            r6.OooO0O0(r1, r5)
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.sectionHeader
            r5 = 39
            r1.OooO0o0(r5)
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.sectionHeader
            int r1 = r1.SJowARcXwM(r4)
            long r5 = (long) r1
            long r5 = r5 << r3
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.sectionHeader
            int r1 = r1.SJowARcXwM(r3)
            long r7 = (long) r1
            long r13 = r5 | r7
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.sectionHeader
            r5 = 20
            r1.OooO0o0(r5)
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.sectionHeader
            r5 = 12
            int r1 = r1.SJowARcXwM(r5)
            oOOO0O0O.o0Oo0Oo.OooOoOO r5 = r0.sectionHeader
            r6 = 8
            int r5 = r5.SJowARcXwM(r6)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = r0.sectionData
            r7 = 14
            r6.OooOoo0(r7)
            if (r5 == 0) goto L_0x028b
            r6 = 255(0xff, float:3.57E-43)
            r7 = 4
            if (r5 == r6) goto L_0x0277
            r15 = 1
            r17 = 0
            r19 = 128(0x80, double:6.32E-322)
            r21 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r5 == r7) goto L_0x017d
            r1 = 5
            if (r5 == r1) goto L_0x009e
            r1 = 6
            if (r5 == r1) goto L_0x008b
            r1 = 0
            goto L_0x0290
        L_0x008b:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.sectionData
            oOOO0O0O.o0Oo0Oo.Oooo0OO r3 = r0.timestampAdjuster
            long r5 = com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand.HISPj7KHQ7(r13, r1)
            long r7 = r3.Wja3o2vx62(r5)
            com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand r1 = new com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand
            r1.<init>(r5, r7)
            goto L_0x0290
        L_0x009e:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.sectionData
            oOOO0O0O.o0Oo0Oo.Oooo0OO r5 = r0.timestampAdjuster
            long r24 = r1.OooOOo()
            int r6 = r1.OooOOOo()
            r6 = r6 & 128(0x80, float:1.794E-43)
            if (r6 == 0) goto L_0x00b1
            r26 = r4
            goto L_0x00b3
        L_0x00b1:
            r26 = 0
        L_0x00b3:
            java.util.List r6 = java.util.Collections.emptyList()
            if (r26 != 0) goto L_0x0159
            int r7 = r1.OooOOOo()
            r12 = r7 & 128(0x80, float:1.794E-43)
            if (r12 == 0) goto L_0x00c3
            r12 = r4
            goto L_0x00c4
        L_0x00c3:
            r12 = 0
        L_0x00c4:
            r23 = r7 & 64
            if (r23 == 0) goto L_0x00cb
            r23 = r4
            goto L_0x00cd
        L_0x00cb:
            r23 = 0
        L_0x00cd:
            r27 = r7 & 32
            if (r27 == 0) goto L_0x00d4
            r27 = r4
            goto L_0x00d6
        L_0x00d4:
            r27 = 0
        L_0x00d6:
            r7 = r7 & 16
            if (r7 == 0) goto L_0x00dc
            r7 = r4
            goto L_0x00dd
        L_0x00dc:
            r7 = 0
        L_0x00dd:
            if (r23 == 0) goto L_0x00e6
            if (r7 != 0) goto L_0x00e6
            long r28 = com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand.HISPj7KHQ7(r13, r1)
            goto L_0x00e8
        L_0x00e6:
            r28 = r21
        L_0x00e8:
            if (r23 != 0) goto L_0x0118
            int r6 = r1.OooOOOo()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r6)
            r8 = 0
        L_0x00f4:
            if (r8 >= r6) goto L_0x0117
            int r31 = r1.OooOOOo()
            if (r7 != 0) goto L_0x0103
            long r32 = com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand.HISPj7KHQ7(r13, r1)
            r10 = r32
            goto L_0x0105
        L_0x0103:
            r10 = r21
        L_0x0105:
            oOOO0O0O.o0Oo00o0.Wja3o2vx62 r9 = new oOOO0O0O.o0Oo00o0.Wja3o2vx62
            long r34 = r5.Wja3o2vx62(r10)
            r30 = r9
            r32 = r10
            r30.<init>(r31, r32, r34)
            r2.add(r9)
            int r8 = r8 + r4
            goto L_0x00f4
        L_0x0117:
            r6 = r2
        L_0x0118:
            if (r27 == 0) goto L_0x0137
            int r2 = r1.OooOOOo()
            long r8 = (long) r2
            long r10 = r8 & r19
            int r2 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
            if (r2 == 0) goto L_0x0127
            r2 = r4
            goto L_0x0128
        L_0x0127:
            r2 = 0
        L_0x0128:
            long r8 = r8 & r15
            long r8 = r8 << r3
            long r10 = r1.OooOOo()
            long r8 = r8 | r10
            r10 = 1000(0x3e8, double:4.94E-321)
            long r8 = r8 * r10
            r10 = 90
            long r21 = r8 / r10
            goto L_0x0138
        L_0x0137:
            r2 = 0
        L_0x0138:
            int r3 = r1.OooOo0O()
            int r8 = r1.OooOOOo()
            int r1 = r1.OooOOOo()
            r40 = r1
            r35 = r2
            r38 = r3
            r34 = r6
            r39 = r8
            r27 = r12
            r36 = r21
            r1 = r28
            r29 = r7
            r28 = r23
            goto L_0x016d
        L_0x0159:
            r34 = r6
            r1 = r21
            r36 = r1
            r27 = 0
            r28 = 0
            r29 = 0
            r35 = 0
            r38 = 0
            r39 = 0
            r40 = 0
        L_0x016d:
            com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand r3 = new com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand
            r23 = r3
            long r32 = r5.Wja3o2vx62(r1)
            r30 = r1
            r23.<init>(r24, r26, r27, r28, r29, r30, r32, r34, r35, r36, r38, r39, r40)
            r1 = r3
            goto L_0x0290
        L_0x017d:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.sectionData
            int r2 = r1.OooOOOo()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r2)
            r6 = 0
        L_0x0189:
            if (r6 >= r2) goto L_0x0270
            long r42 = r1.OooOOo()
            int r7 = r1.OooOOOo()
            r7 = r7 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L_0x019a
            r44 = r4
            goto L_0x019c
        L_0x019a:
            r44 = 0
        L_0x019c:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            if (r44 != 0) goto L_0x0242
            int r8 = r1.OooOOOo()
            r9 = r8 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x01ad
            r9 = r4
            goto L_0x01ae
        L_0x01ad:
            r9 = 0
        L_0x01ae:
            r10 = r8 & 64
            if (r10 == 0) goto L_0x01b4
            r10 = r4
            goto L_0x01b5
        L_0x01b4:
            r10 = 0
        L_0x01b5:
            r8 = r8 & r3
            if (r8 == 0) goto L_0x01ba
            r8 = r4
            goto L_0x01bb
        L_0x01ba:
            r8 = 0
        L_0x01bb:
            if (r10 == 0) goto L_0x01c2
            long r11 = r1.OooOOo()
            goto L_0x01c4
        L_0x01c2:
            r11 = r21
        L_0x01c4:
            if (r10 != 0) goto L_0x01f2
            int r7 = r1.OooOOOo()
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>(r7)
            r14 = 0
        L_0x01d0:
            if (r14 >= r7) goto L_0x01ee
            int r3 = r1.OooOOOo()
            r25 = r5
            long r4 = r1.OooOOo()
            oOOO0O0O.o0Oo00o0.eyd3OXAZgV r15 = new oOOO0O0O.o0Oo00o0.eyd3OXAZgV
            r15.<init>(r3, r4)
            r13.add(r15)
            r3 = 1
            int r14 = r14 + r3
            r4 = r3
            r5 = r25
            r3 = 32
            r15 = 1
            goto L_0x01d0
        L_0x01ee:
            r25 = r5
            r7 = r13
            goto L_0x01f4
        L_0x01f2:
            r25 = r5
        L_0x01f4:
            if (r8 == 0) goto L_0x0218
            int r3 = r1.OooOOOo()
            long r3 = (long) r3
            long r13 = r3 & r19
            int r5 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r5 == 0) goto L_0x0205
            r5 = 1
        L_0x0202:
            r13 = 1
            goto L_0x0207
        L_0x0205:
            r5 = 0
            goto L_0x0202
        L_0x0207:
            long r3 = r3 & r13
            r8 = 32
            long r3 = r3 << r8
            long r15 = r1.OooOOo()
            long r3 = r3 | r15
            r15 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r15
            r26 = 90
            long r3 = r3 / r26
            goto L_0x0223
        L_0x0218:
            r8 = 32
            r13 = 1
            r15 = 1000(0x3e8, double:4.94E-321)
            r26 = 90
            r3 = r21
            r5 = 0
        L_0x0223:
            int r23 = r1.OooOo0O()
            int r28 = r1.OooOOOo()
            int r29 = r1.OooOOOo()
            r51 = r3
            r50 = r5
            r47 = r7
            r45 = r9
            r46 = r10
            r48 = r11
            r53 = r23
            r54 = r28
            r55 = r29
            goto L_0x025c
        L_0x0242:
            r8 = r3
            r25 = r5
            r13 = r15
            r15 = 1000(0x3e8, double:4.94E-321)
            r26 = 90
            r47 = r7
            r48 = r21
            r51 = r48
            r45 = 0
            r46 = 0
            r50 = 0
            r53 = 0
            r54 = 0
            r55 = 0
        L_0x025c:
            oOOO0O0O.o0Oo00o0.DxDJysLV5r r3 = new oOOO0O0O.o0Oo00o0.DxDJysLV5r
            r41 = r3
            r41.<init>(r42, r44, r45, r46, r47, r48, r50, r51, r53, r54, r55)
            r4 = r25
            r4.add(r3)
            r3 = 1
            int r6 = r6 + r3
            r5 = r4
            r15 = r13
            r4 = r3
            r3 = r8
            goto L_0x0189
        L_0x0270:
            r4 = r5
            com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand r1 = new com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand
            r1.<init>((java.util.ArrayList) r4)
            goto L_0x0290
        L_0x0277:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.sectionData
            long r10 = r2.OooOOo()
            int r1 = r1 - r7
            byte[] r12 = new byte[r1]
            r3 = 0
            r2.OyIbF7L6XB(r12, r3, r1)
            com.google.android.exoplayer2.metadata.scte35.PrivateCommand r1 = new com.google.android.exoplayer2.metadata.scte35.PrivateCommand
            r9 = r1
            r9.<init>(r10, r12, r13)
            goto L_0x0290
        L_0x028b:
            com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand r1 = new com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand
            r1.<init>()
        L_0x0290:
            if (r1 != 0) goto L_0x029b
            com.google.android.exoplayer2.metadata.Metadata r1 = new com.google.android.exoplayer2.metadata.Metadata
            r2 = 0
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r2 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r2]
            r1.<init>((com.google.android.exoplayer2.metadata.Metadata.Entry[]) r2)
            goto L_0x02a7
        L_0x029b:
            r2 = 0
            com.google.android.exoplayer2.metadata.Metadata r3 = new com.google.android.exoplayer2.metadata.Metadata
            r4 = 1
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r4 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r4]
            r4[r2] = r1
            r3.<init>((com.google.android.exoplayer2.metadata.Metadata.Entry[]) r4)
            r1 = r3
        L_0x02a7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo00o0.C4554HISPj7KHQ7.OooO0O0(oOOO0O0O.o0OOoo0o.DxDJysLV5r, java.nio.ByteBuffer):com.google.android.exoplayer2.metadata.Metadata");
    }
}
