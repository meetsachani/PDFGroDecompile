package oOOO0O0O.oO00o0oO;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0ooO00.C8643DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8666OooOo0o;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8706cWbN6pumKk;
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00o0oO.OooO0o0  reason: case insensitive filesystem */
public final class C7430OooO0o0 implements OooOo {
    @NotNull
    public static final C7430OooO0o0 INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        C7430OooO0o0 oooO0o0 = new C7430OooO0o0();
        INSTANCE = oooO0o0;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.Revenue", oooO0o0, 17);
        pluginGeneratedSerialDescriptor.OooO0O0("total_earnings_usd", true);
        pluginGeneratedSerialDescriptor.OooO0O0("earnings_by_placement_usd", true);
        pluginGeneratedSerialDescriptor.OooO0O0("top_n_adomain", true);
        pluginGeneratedSerialDescriptor.OooO0O0("is_user_a_purchaser", true);
        pluginGeneratedSerialDescriptor.OooO0O0("is_user_a_subscriber", true);
        pluginGeneratedSerialDescriptor.OooO0O0("last_7_days_total_spend_usd", true);
        pluginGeneratedSerialDescriptor.OooO0O0("last_7_days_median_spend_usd", true);
        pluginGeneratedSerialDescriptor.OooO0O0("last_7_days_mean_spend_usd", true);
        pluginGeneratedSerialDescriptor.OooO0O0("last_30_days_total_spend_usd", true);
        pluginGeneratedSerialDescriptor.OooO0O0("last_30_days_median_spend_usd", true);
        pluginGeneratedSerialDescriptor.OooO0O0("last_30_days_mean_spend_usd", true);
        pluginGeneratedSerialDescriptor.OooO0O0("last_7_days_user_pltv_usd", true);
        pluginGeneratedSerialDescriptor.OooO0O0("last_7_days_user_ltv_usd", true);
        pluginGeneratedSerialDescriptor.OooO0O0("last_30_days_user_pltv_usd", true);
        pluginGeneratedSerialDescriptor.OooO0O0("last_30_days_user_ltv_usd", true);
        pluginGeneratedSerialDescriptor.OooO0O0("last_7_days_placement_fill_rate", true);
        pluginGeneratedSerialDescriptor.OooO0O0("last_30_days_placement_fill_rate", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private C7430OooO0o0() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        C8666OooOo0o oooOo0o = C8666OooOo0o.HISPj7KHQ7;
        KSerializer Oooo00O = C8259OooOO0O.Oooo00O(oooOo0o);
        KSerializer Oooo00O2 = C8259OooOO0O.Oooo00O(oooOo0o);
        KSerializer Oooo00O3 = C8259OooOO0O.Oooo00O(new C8643DxDJysLV5r(o00O0O.HISPj7KHQ7));
        C8706cWbN6pumKk cwbn6pumkk = C8706cWbN6pumKk.HISPj7KHQ7;
        return new KSerializer[]{Oooo00O, Oooo00O2, Oooo00O3, C8259OooOO0O.Oooo00O(cwbn6pumkk), C8259OooOO0O.Oooo00O(cwbn6pumkk), C8259OooOO0O.Oooo00O(oooOo0o), C8259OooOO0O.Oooo00O(oooOo0o), C8259OooOO0O.Oooo00O(oooOo0o), C8259OooOO0O.Oooo00O(oooOo0o), C8259OooOO0O.Oooo00O(oooOo0o), C8259OooOO0O.Oooo00O(oooOo0o), C8259OooOO0O.Oooo00O(oooOo0o), C8259OooOO0O.Oooo00O(oooOo0o), C8259OooOO0O.Oooo00O(oooOo0o), C8259OooOO0O.Oooo00O(oooOo0o), C8259OooOO0O.Oooo00O(oooOo0o), C8259OooOO0O.Oooo00O(oooOo0o)};
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00dd, code lost:
        r6 = r39;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00f2, code lost:
        r5 = r38;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x012d, code lost:
        r2 = r22;
        r5 = r38;
        r6 = r39;
        r22 = r4;
        r4 = r37;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0044, code lost:
        r7 = r7 | r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0045, code lost:
        r8 = r27;
        r9 = r28;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.oO00o0oO.C7431OooO0oO deserialize(@org.jetbrains.annotations.NotNull kotlinx.serialization.encoding.Decoder r43) {
        /*
            r42 = this;
            r0 = r43
            java.lang.String r1 = "decoder"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            kotlinx.serialization.descriptors.SerialDescriptor r1 = r42.getDescriptor()
            oOOO0O0O.oO0oo.HISPj7KHQ7 r0 = r0.Wja3o2vx62(r1)
            r4 = 0
            r2 = r4
            r3 = r2
            r5 = r3
            r6 = r5
            r8 = r6
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r17 = r15
            r18 = r17
            r19 = r18
            r22 = r19
            r7 = 0
            r20 = 1
        L_0x0027:
            if (r20 == 0) goto L_0x01c3
            r27 = r8
            int r8 = r0.OooO0Oo(r1)
            switch(r8) {
                case -1: goto L_0x0191;
                case 0: goto L_0x015a;
                case 1: goto L_0x0139;
                case 2: goto L_0x010e;
                case 3: goto L_0x00f5;
                case 4: goto L_0x00e1;
                case 5: goto L_0x00cc;
                case 6: goto L_0x00bf;
                case 7: goto L_0x00b3;
                case 8: goto L_0x00a6;
                case 9: goto L_0x0099;
                case 10: goto L_0x008c;
                case 11: goto L_0x007f;
                case 12: goto L_0x0072;
                case 13: goto L_0x0065;
                case 14: goto L_0x0058;
                case 15: goto L_0x004a;
                case 16: goto L_0x0038;
                default: goto L_0x0032;
            }
        L_0x0032:
            kotlinx.serialization.UnknownFieldException r0 = new kotlinx.serialization.UnknownFieldException
            r0.<init>((int) r8)
            throw r0
        L_0x0038:
            oOOO0O0O.oO0ooO00.OooOo0o r8 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r28 = r9
            r9 = 16
            java.lang.Object r6 = r0.OooO00o(r1, r9, r8, r6)
            r8 = 65536(0x10000, float:9.18355E-41)
        L_0x0044:
            r7 = r7 | r8
        L_0x0045:
            r8 = r27
            r9 = r28
            goto L_0x0027
        L_0x004a:
            r28 = r9
            oOOO0O0O.oO0ooO00.OooOo0o r8 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r9 = 15
            java.lang.Object r5 = r0.OooO00o(r1, r9, r8, r5)
            r8 = 32768(0x8000, float:4.5918E-41)
            goto L_0x0044
        L_0x0058:
            r28 = r9
            oOOO0O0O.oO0ooO00.OooOo0o r8 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r9 = 14
            java.lang.Object r4 = r0.OooO00o(r1, r9, r8, r4)
            r7 = r7 | 16384(0x4000, float:2.2959E-41)
            goto L_0x0045
        L_0x0065:
            r28 = r9
            oOOO0O0O.oO0ooO00.OooOo0o r8 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r9 = 13
            java.lang.Object r2 = r0.OooO00o(r1, r9, r8, r2)
            r7 = r7 | 8192(0x2000, float:1.14794E-41)
            goto L_0x0045
        L_0x0072:
            r28 = r9
            oOOO0O0O.oO0ooO00.OooOo0o r8 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r9 = 12
            java.lang.Object r3 = r0.OooO00o(r1, r9, r8, r3)
            r7 = r7 | 4096(0x1000, float:5.74E-42)
            goto L_0x0045
        L_0x007f:
            r28 = r9
            oOOO0O0O.oO0ooO00.OooOo0o r8 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r9 = 11
            java.lang.Object r15 = r0.OooO00o(r1, r9, r8, r15)
            r7 = r7 | 2048(0x800, float:2.87E-42)
            goto L_0x0045
        L_0x008c:
            r28 = r9
            oOOO0O0O.oO0ooO00.OooOo0o r8 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r9 = 10
            java.lang.Object r14 = r0.OooO00o(r1, r9, r8, r14)
            r7 = r7 | 1024(0x400, float:1.435E-42)
            goto L_0x0045
        L_0x0099:
            r28 = r9
            oOOO0O0O.oO0ooO00.OooOo0o r8 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r9 = 9
            java.lang.Object r13 = r0.OooO00o(r1, r9, r8, r13)
            r7 = r7 | 512(0x200, float:7.175E-43)
            goto L_0x0045
        L_0x00a6:
            r28 = r9
            oOOO0O0O.oO0ooO00.OooOo0o r8 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r9 = 8
            java.lang.Object r12 = r0.OooO00o(r1, r9, r8, r12)
            r7 = r7 | 256(0x100, float:3.59E-43)
            goto L_0x0045
        L_0x00b3:
            r28 = r9
            oOOO0O0O.oO0ooO00.OooOo0o r8 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r9 = 7
            java.lang.Object r11 = r0.OooO00o(r1, r9, r8, r11)
            r7 = r7 | 128(0x80, float:1.794E-43)
            goto L_0x0045
        L_0x00bf:
            r28 = r9
            oOOO0O0O.oO0ooO00.OooOo0o r8 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r9 = 6
            java.lang.Object r10 = r0.OooO00o(r1, r9, r8, r10)
            r7 = r7 | 64
            goto L_0x0045
        L_0x00cc:
            r28 = r9
            oOOO0O0O.oO0ooO00.OooOo0o r8 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r9 = 5
            r39 = r6
            r6 = r28
            java.lang.Object r9 = r0.OooO00o(r1, r9, r8, r6)
            r7 = r7 | 32
            r8 = r27
        L_0x00dd:
            r6 = r39
            goto L_0x0027
        L_0x00e1:
            r39 = r6
            r6 = r9
            oOOO0O0O.oO0ooO00.cWbN6pumKk r8 = oOOO0O0O.oO0ooO00.C8706cWbN6pumKk.HISPj7KHQ7
            r9 = 4
            r38 = r5
            r5 = r27
            java.lang.Object r8 = r0.OooO00o(r1, r9, r8, r5)
            r7 = r7 | 16
            r9 = r6
        L_0x00f2:
            r5 = r38
            goto L_0x00dd
        L_0x00f5:
            r38 = r5
            r39 = r6
            r6 = r9
            r5 = r27
            oOOO0O0O.oO0ooO00.cWbN6pumKk r8 = oOOO0O0O.oO0ooO00.C8706cWbN6pumKk.HISPj7KHQ7
            r9 = 3
            r37 = r4
            r4 = r22
            java.lang.Object r22 = r0.OooO00o(r1, r9, r8, r4)
            r7 = r7 | 8
            r8 = r5
            r9 = r6
            r4 = r37
            goto L_0x00f2
        L_0x010e:
            r37 = r4
            r38 = r5
            r39 = r6
            r6 = r9
            r4 = r22
            r5 = r27
            oOOO0O0O.oO0ooO00.DxDJysLV5r r8 = new oOOO0O0O.oO0ooO00.DxDJysLV5r
            oOOO0O0O.oO0ooO00.o00O0O r9 = oOOO0O0O.oO0ooO00.o00O0O.HISPj7KHQ7
            r8.<init>(r9)
            r9 = 2
            r22 = r2
            r2 = r19
            java.lang.Object r19 = r0.OooO00o(r1, r9, r8, r2)
            r7 = r7 | 4
            r8 = r5
            r9 = r6
        L_0x012d:
            r2 = r22
            r5 = r38
            r6 = r39
            r22 = r4
            r4 = r37
            goto L_0x0027
        L_0x0139:
            r37 = r4
            r38 = r5
            r39 = r6
            r6 = r9
            r4 = r22
            r5 = r27
            r22 = r2
            r2 = r19
            oOOO0O0O.oO0ooO00.OooOo0o r8 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r16 = r3
            r3 = r18
            r9 = 1
            java.lang.Object r18 = r0.OooO00o(r1, r9, r8, r3)
            r7 = r7 | 2
            r8 = r5
            r9 = r6
            r3 = r16
            goto L_0x012d
        L_0x015a:
            r16 = r3
            r37 = r4
            r38 = r5
            r39 = r6
            r6 = r9
            r3 = r18
            r4 = r22
            r5 = r27
            r9 = 1
            r22 = r2
            r2 = r19
            oOOO0O0O.oO0ooO00.OooOo0o r8 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r9 = 0
            r41 = r17
            r17 = r15
            r15 = r41
            java.lang.Object r8 = r0.OooO00o(r1, r9, r8, r15)
            r7 = r7 | 1
            r9 = r6
            r3 = r16
            r15 = r17
            r2 = r22
            r6 = r39
            r22 = r4
            r17 = r8
            r4 = r37
            r8 = r5
            r5 = r38
            goto L_0x0027
        L_0x0191:
            r16 = r3
            r37 = r4
            r38 = r5
            r39 = r6
            r6 = r9
            r3 = r18
            r4 = r22
            r5 = r27
            r9 = 0
            r22 = r2
            r2 = r19
            r41 = r17
            r17 = r15
            r15 = r41
            r8 = r5
            r20 = r9
            r3 = r16
            r2 = r22
            r5 = r38
            r22 = r4
            r9 = r6
            r4 = r37
            r6 = r39
            r41 = r17
            r17 = r15
            r15 = r41
            goto L_0x0027
        L_0x01c3:
            r16 = r3
            r37 = r4
            r38 = r5
            r39 = r6
            r5 = r8
            r6 = r9
            r3 = r18
            r4 = r22
            r22 = r2
            r2 = r19
            r41 = r17
            r17 = r15
            r15 = r41
            r0.eyd3OXAZgV(r1)
            oOOO0O0O.oO00o0oO.OooO0oO r0 = new oOOO0O0O.oO00o0oO.OooO0oO
            r21 = r0
            r23 = r15
            java.lang.Float r23 = (java.lang.Float) r23
            r24 = r3
            java.lang.Float r24 = (java.lang.Float) r24
            r25 = r2
            java.util.List r25 = (java.util.List) r25
            r26 = r4
            java.lang.Boolean r26 = (java.lang.Boolean) r26
            r27 = r5
            java.lang.Boolean r27 = (java.lang.Boolean) r27
            r28 = r6
            java.lang.Float r28 = (java.lang.Float) r28
            r29 = r10
            java.lang.Float r29 = (java.lang.Float) r29
            r30 = r11
            java.lang.Float r30 = (java.lang.Float) r30
            r31 = r12
            java.lang.Float r31 = (java.lang.Float) r31
            r32 = r13
            java.lang.Float r32 = (java.lang.Float) r32
            r33 = r14
            java.lang.Float r33 = (java.lang.Float) r33
            r34 = r17
            java.lang.Float r34 = (java.lang.Float) r34
            r35 = r16
            java.lang.Float r35 = (java.lang.Float) r35
            r36 = r22
            java.lang.Float r36 = (java.lang.Float) r36
            java.lang.Float r37 = (java.lang.Float) r37
            java.lang.Float r38 = (java.lang.Float) r38
            java.lang.Float r39 = (java.lang.Float) r39
            r40 = 0
            r22 = r7
            r21.<init>(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00o0oO.C7430OooO0o0.deserialize(kotlinx.serialization.encoding.Decoder):oOOO0O0O.oO00o0oO.OooO0oO");
    }

    public void serialize(@NotNull Encoder encoder, @NotNull C7431OooO0oO oooO0oO) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(oooO0oO, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        C7431OooO0oO.write$Self(oooO0oO, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
