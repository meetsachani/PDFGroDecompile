package oOOO0O0O.oO00oO0;

import com.ironsource.uq;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0ooO00.C8643DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8681Oooo0oO;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8706cWbN6pumKk;
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.Oooo000;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00oO0.Ooooo0o  reason: case insensitive filesystem */
public final class C7479Ooooo0o implements OooOo {
    @NotNull
    public static final C7479Ooooo0o INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        C7479Ooooo0o ooooo0o = new C7479Ooooo0o();
        INSTANCE = ooooo0o;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload", ooooo0o, 19);
        pluginGeneratedSerialDescriptor.OooO0O0("reuse_assets", true);
        pluginGeneratedSerialDescriptor.OooO0O0("config", true);
        pluginGeneratedSerialDescriptor.OooO0O0("endpoints", true);
        pluginGeneratedSerialDescriptor.OooO0O0("log_metrics", true);
        pluginGeneratedSerialDescriptor.OooO0O0(uq.c, true);
        pluginGeneratedSerialDescriptor.OooO0O0("user", true);
        pluginGeneratedSerialDescriptor.OooO0O0("config_extension", true);
        pluginGeneratedSerialDescriptor.OooO0O0("disable_ad_id", true);
        pluginGeneratedSerialDescriptor.OooO0O0("ri_enabled", true);
        pluginGeneratedSerialDescriptor.OooO0O0("session_timeout", true);
        pluginGeneratedSerialDescriptor.OooO0O0("wait_for_connectivity_for_tpat", true);
        pluginGeneratedSerialDescriptor.OooO0O0("sdk_session_timeout", true);
        pluginGeneratedSerialDescriptor.OooO0O0("signals_disabled", true);
        pluginGeneratedSerialDescriptor.OooO0O0("fpd_enabled", true);
        pluginGeneratedSerialDescriptor.OooO0O0("rta_debugging", true);
        pluginGeneratedSerialDescriptor.OooO0O0("config_last_validated_ts", true);
        pluginGeneratedSerialDescriptor.OooO0O0("auto_redirect", true);
        pluginGeneratedSerialDescriptor.OooO0O0("retry_prioritized_tpat", true);
        pluginGeneratedSerialDescriptor.OooO0O0("enable_ot", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private C7479Ooooo0o() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        KSerializer Oooo00O = C8259OooOO0O.Oooo00O(C7484Oooooo0.INSTANCE);
        KSerializer Oooo00O2 = C8259OooOO0O.Oooo00O(o0OoOo0.INSTANCE);
        KSerializer Oooo00O3 = C8259OooOO0O.Oooo00O(o00Oo0.INSTANCE);
        KSerializer Oooo00O4 = C8259OooOO0O.Oooo00O(o0OOO0o.INSTANCE);
        KSerializer Oooo00O5 = C8259OooOO0O.Oooo00O(new C8643DxDJysLV5r(C7493o00000oo.INSTANCE));
        KSerializer Oooo00O6 = C8259OooOO0O.Oooo00O(oo0o0Oo.INSTANCE);
        KSerializer Oooo00O7 = C8259OooOO0O.Oooo00O(o00O0O.HISPj7KHQ7);
        C8706cWbN6pumKk cwbn6pumkk = C8706cWbN6pumKk.HISPj7KHQ7;
        KSerializer Oooo00O8 = C8259OooOO0O.Oooo00O(cwbn6pumkk);
        KSerializer Oooo00O9 = C8259OooOO0O.Oooo00O(cwbn6pumkk);
        Oooo000 oooo000 = Oooo000.HISPj7KHQ7;
        return new KSerializer[]{Oooo00O, Oooo00O2, Oooo00O3, Oooo00O4, Oooo00O5, Oooo00O6, Oooo00O7, Oooo00O8, Oooo00O9, C8259OooOO0O.Oooo00O(oooo000), C8259OooOO0O.Oooo00O(cwbn6pumkk), C8259OooOO0O.Oooo00O(oooo000), C8259OooOO0O.Oooo00O(cwbn6pumkk), C8259OooOO0O.Oooo00O(cwbn6pumkk), C8259OooOO0O.Oooo00O(cwbn6pumkk), C8259OooOO0O.Oooo00O(C8681Oooo0oO.HISPj7KHQ7), C8259OooOO0O.Oooo00O(C7480OooooO0.INSTANCE), C8259OooOO0O.Oooo00O(cwbn6pumkk), C8259OooOO0O.Oooo00O(cwbn6pumkk)};
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00e3, code lost:
        r8 = r43;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00f8, code lost:
        r7 = r42;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0139, code lost:
        r24 = r6;
        r6 = r41;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0163, code lost:
        r21 = r5;
        r5 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x018a, code lost:
        r2 = r20;
        r7 = r42;
        r8 = r43;
        r20 = r4;
        r4 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0048, code lost:
        r9 = r9 | r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0049, code lost:
        r10 = r31;
        r11 = r32;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.oO00oO0.o000000 deserialize(@org.jetbrains.annotations.NotNull kotlinx.serialization.encoding.Decoder r47) {
        /*
            r46 = this;
            r0 = r47
            java.lang.String r1 = "decoder"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            kotlinx.serialization.descriptors.SerialDescriptor r1 = r46.getDescriptor()
            oOOO0O0O.oO0oo.HISPj7KHQ7 r0 = r0.Wja3o2vx62(r1)
            r4 = 0
            r2 = r4
            r3 = r2
            r5 = r3
            r6 = r5
            r7 = r6
            r8 = r7
            r10 = r8
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r17 = r15
            r18 = r17
            r19 = r18
            r20 = r19
            r21 = r20
            r24 = r21
            r9 = 0
            r22 = 1
        L_0x002b:
            if (r22 == 0) goto L_0x0243
            r31 = r10
            int r10 = r0.OooO0Oo(r1)
            switch(r10) {
                case -1: goto L_0x0201;
                case 0: goto L_0x01be;
                case 1: goto L_0x0195;
                case 2: goto L_0x0168;
                case 3: goto L_0x013f;
                case 4: goto L_0x0114;
                case 5: goto L_0x00fb;
                case 6: goto L_0x00e7;
                case 7: goto L_0x00d2;
                case 8: goto L_0x00c4;
                case 9: goto L_0x00b7;
                case 10: goto L_0x00aa;
                case 11: goto L_0x009d;
                case 12: goto L_0x0090;
                case 13: goto L_0x0083;
                case 14: goto L_0x0076;
                case 15: goto L_0x0068;
                case 16: goto L_0x005b;
                case 17: goto L_0x004e;
                case 18: goto L_0x003c;
                default: goto L_0x0036;
            }
        L_0x0036:
            kotlinx.serialization.UnknownFieldException r0 = new kotlinx.serialization.UnknownFieldException
            r0.<init>((int) r10)
            throw r0
        L_0x003c:
            oOOO0O0O.oO0ooO00.cWbN6pumKk r10 = oOOO0O0O.oO0ooO00.C8706cWbN6pumKk.HISPj7KHQ7
            r32 = r11
            r11 = 18
            java.lang.Object r8 = r0.OooO00o(r1, r11, r10, r8)
            r10 = 262144(0x40000, float:3.67342E-40)
        L_0x0048:
            r9 = r9 | r10
        L_0x0049:
            r10 = r31
            r11 = r32
            goto L_0x002b
        L_0x004e:
            r32 = r11
            oOOO0O0O.oO0ooO00.cWbN6pumKk r10 = oOOO0O0O.oO0ooO00.C8706cWbN6pumKk.HISPj7KHQ7
            r11 = 17
            java.lang.Object r7 = r0.OooO00o(r1, r11, r10, r7)
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L_0x0048
        L_0x005b:
            r32 = r11
            oOOO0O0O.oO00oO0.OooooO0 r10 = oOOO0O0O.oO00oO0.C7480OooooO0.INSTANCE
            r11 = 16
            java.lang.Object r6 = r0.OooO00o(r1, r11, r10, r6)
            r10 = 65536(0x10000, float:9.18355E-41)
            goto L_0x0048
        L_0x0068:
            r32 = r11
            oOOO0O0O.oO0ooO00.Oooo0oO r10 = oOOO0O0O.oO0ooO00.C8681Oooo0oO.HISPj7KHQ7
            r11 = 15
            java.lang.Object r5 = r0.OooO00o(r1, r11, r10, r5)
            r10 = 32768(0x8000, float:4.5918E-41)
            goto L_0x0048
        L_0x0076:
            r32 = r11
            oOOO0O0O.oO0ooO00.cWbN6pumKk r10 = oOOO0O0O.oO0ooO00.C8706cWbN6pumKk.HISPj7KHQ7
            r11 = 14
            java.lang.Object r4 = r0.OooO00o(r1, r11, r10, r4)
            r9 = r9 | 16384(0x4000, float:2.2959E-41)
            goto L_0x0049
        L_0x0083:
            r32 = r11
            oOOO0O0O.oO0ooO00.cWbN6pumKk r10 = oOOO0O0O.oO0ooO00.C8706cWbN6pumKk.HISPj7KHQ7
            r11 = 13
            java.lang.Object r2 = r0.OooO00o(r1, r11, r10, r2)
            r9 = r9 | 8192(0x2000, float:1.14794E-41)
            goto L_0x0049
        L_0x0090:
            r32 = r11
            oOOO0O0O.oO0ooO00.cWbN6pumKk r10 = oOOO0O0O.oO0ooO00.C8706cWbN6pumKk.HISPj7KHQ7
            r11 = 12
            java.lang.Object r3 = r0.OooO00o(r1, r11, r10, r3)
            r9 = r9 | 4096(0x1000, float:5.74E-42)
            goto L_0x0049
        L_0x009d:
            r32 = r11
            oOOO0O0O.oO0ooO00.Oooo000 r10 = oOOO0O0O.oO0ooO00.Oooo000.HISPj7KHQ7
            r11 = 11
            java.lang.Object r15 = r0.OooO00o(r1, r11, r10, r15)
            r9 = r9 | 2048(0x800, float:2.87E-42)
            goto L_0x0049
        L_0x00aa:
            r32 = r11
            oOOO0O0O.oO0ooO00.cWbN6pumKk r10 = oOOO0O0O.oO0ooO00.C8706cWbN6pumKk.HISPj7KHQ7
            r11 = 10
            java.lang.Object r14 = r0.OooO00o(r1, r11, r10, r14)
            r9 = r9 | 1024(0x400, float:1.435E-42)
            goto L_0x0049
        L_0x00b7:
            r32 = r11
            oOOO0O0O.oO0ooO00.Oooo000 r10 = oOOO0O0O.oO0ooO00.Oooo000.HISPj7KHQ7
            r11 = 9
            java.lang.Object r13 = r0.OooO00o(r1, r11, r10, r13)
            r9 = r9 | 512(0x200, float:7.175E-43)
            goto L_0x0049
        L_0x00c4:
            r32 = r11
            oOOO0O0O.oO0ooO00.cWbN6pumKk r10 = oOOO0O0O.oO0ooO00.C8706cWbN6pumKk.HISPj7KHQ7
            r11 = 8
            java.lang.Object r12 = r0.OooO00o(r1, r11, r10, r12)
            r9 = r9 | 256(0x100, float:3.59E-43)
            goto L_0x0049
        L_0x00d2:
            r32 = r11
            oOOO0O0O.oO0ooO00.cWbN6pumKk r10 = oOOO0O0O.oO0ooO00.C8706cWbN6pumKk.HISPj7KHQ7
            r11 = 7
            r43 = r8
            r8 = r32
            java.lang.Object r11 = r0.OooO00o(r1, r11, r10, r8)
            r9 = r9 | 128(0x80, float:1.794E-43)
            r10 = r31
        L_0x00e3:
            r8 = r43
            goto L_0x002b
        L_0x00e7:
            r43 = r8
            r8 = r11
            oOOO0O0O.oO0ooO00.o00O0O r10 = oOOO0O0O.oO0ooO00.o00O0O.HISPj7KHQ7
            r11 = 6
            r42 = r7
            r7 = r31
            java.lang.Object r10 = r0.OooO00o(r1, r11, r10, r7)
            r9 = r9 | 64
            r11 = r8
        L_0x00f8:
            r7 = r42
            goto L_0x00e3
        L_0x00fb:
            r42 = r7
            r43 = r8
            r8 = r11
            r7 = r31
            oOOO0O0O.oO00oO0.oo0o0Oo r10 = oOOO0O0O.oO00oO0.oo0o0Oo.INSTANCE
            r11 = 5
            r41 = r6
            r6 = r24
            java.lang.Object r24 = r0.OooO00o(r1, r11, r10, r6)
            r9 = r9 | 32
            r10 = r7
            r11 = r8
            r6 = r41
            goto L_0x00f8
        L_0x0114:
            r41 = r6
            r42 = r7
            r43 = r8
            r8 = r11
            r6 = r24
            r7 = r31
            oOOO0O0O.oO0ooO00.DxDJysLV5r r10 = new oOOO0O0O.oO0ooO00.DxDJysLV5r
            oOOO0O0O.oO00oO0.o00000oo r11 = oOOO0O0O.oO00oO0.C7493o00000oo.INSTANCE
            r10.<init>(r11)
            r11 = 4
            r24 = r5
            r5 = r21
            java.lang.Object r21 = r0.OooO00o(r1, r11, r10, r5)
            r9 = r9 | 16
            r10 = r7
            r11 = r8
            r5 = r24
            r7 = r42
            r8 = r43
        L_0x0139:
            r24 = r6
            r6 = r41
            goto L_0x002b
        L_0x013f:
            r41 = r6
            r42 = r7
            r43 = r8
            r8 = r11
            r6 = r24
            r7 = r31
            r24 = r5
            r5 = r21
            oOOO0O0O.oO00oO0.o0OOO0o r10 = oOOO0O0O.oO00oO0.o0OOO0o.INSTANCE
            r11 = 3
            r21 = r4
            r4 = r20
            java.lang.Object r20 = r0.OooO00o(r1, r11, r10, r4)
            r9 = r9 | 8
            r10 = r7
            r11 = r8
            r4 = r21
            r7 = r42
            r8 = r43
        L_0x0163:
            r21 = r5
            r5 = r24
            goto L_0x0139
        L_0x0168:
            r41 = r6
            r42 = r7
            r43 = r8
            r8 = r11
            r6 = r24
            r7 = r31
            r24 = r5
            r5 = r21
            r21 = r4
            r4 = r20
            oOOO0O0O.oO00oO0.o00Oo0 r10 = oOOO0O0O.oO00oO0.o00Oo0.INSTANCE
            r11 = 2
            r20 = r2
            r2 = r19
            java.lang.Object r19 = r0.OooO00o(r1, r11, r10, r2)
            r9 = r9 | 4
            r10 = r7
            r11 = r8
        L_0x018a:
            r2 = r20
            r7 = r42
            r8 = r43
            r20 = r4
            r4 = r21
            goto L_0x0163
        L_0x0195:
            r41 = r6
            r42 = r7
            r43 = r8
            r8 = r11
            r6 = r24
            r7 = r31
            r24 = r5
            r5 = r21
            r21 = r4
            r4 = r20
            r20 = r2
            r2 = r19
            oOOO0O0O.oO00oO0.o0OoOo0 r10 = oOOO0O0O.oO00oO0.o0OoOo0.INSTANCE
            r16 = r3
            r3 = r18
            r11 = 1
            java.lang.Object r18 = r0.OooO00o(r1, r11, r10, r3)
            r9 = r9 | 2
            r10 = r7
            r11 = r8
            r3 = r16
            goto L_0x018a
        L_0x01be:
            r16 = r3
            r41 = r6
            r42 = r7
            r43 = r8
            r8 = r11
            r3 = r18
            r6 = r24
            r7 = r31
            r11 = 1
            r24 = r5
            r5 = r21
            r21 = r4
            r4 = r20
            r20 = r2
            r2 = r19
            oOOO0O0O.oO00oO0.Oooooo0 r10 = oOOO0O0O.oO00oO0.C7484Oooooo0.INSTANCE
            r11 = 0
            r45 = r17
            r17 = r15
            r15 = r45
            java.lang.Object r10 = r0.OooO00o(r1, r11, r10, r15)
            r9 = r9 | 1
            r11 = r8
            r3 = r16
            r15 = r17
            r2 = r20
            r8 = r43
            r20 = r4
            r17 = r10
            r4 = r21
            r21 = r5
            r10 = r7
            r5 = r24
            r7 = r42
            goto L_0x0139
        L_0x0201:
            r16 = r3
            r41 = r6
            r42 = r7
            r43 = r8
            r8 = r11
            r3 = r18
            r6 = r24
            r7 = r31
            r11 = 0
            r24 = r5
            r5 = r21
            r21 = r4
            r4 = r20
            r20 = r2
            r2 = r19
            r45 = r17
            r17 = r15
            r15 = r45
            r10 = r7
            r22 = r11
            r3 = r16
            r2 = r20
            r7 = r42
            r20 = r4
            r11 = r8
            r4 = r21
            r8 = r43
            r21 = r5
            r5 = r24
            r24 = r6
            r6 = r41
            r45 = r17
            r17 = r15
            r15 = r45
            goto L_0x002b
        L_0x0243:
            r16 = r3
            r41 = r6
            r42 = r7
            r43 = r8
            r7 = r10
            r8 = r11
            r3 = r18
            r6 = r24
            r24 = r5
            r5 = r21
            r21 = r4
            r4 = r20
            r20 = r2
            r2 = r19
            r45 = r17
            r17 = r15
            r15 = r45
            r0.eyd3OXAZgV(r1)
            oOOO0O0O.oO00oO0.o000000 r0 = new oOOO0O0O.oO00oO0.o000000
            r23 = r0
            r25 = r15
            oOOO0O0O.oO00oO0.OoooooO r25 = (oOOO0O0O.oO00oO0.C7485OoooooO) r25
            r26 = r3
            oOOO0O0O.oO00oO0.o00O0O r26 = (oOOO0O0O.oO00oO0.o00O0O) r26
            r27 = r2
            oOOO0O0O.oO00oO0.o00o0O r27 = (oOOO0O0O.oO00oO0.C7497o00o0O) r27
            r28 = r4
            oOOO0O0O.oO00oO0.o0OO00O r28 = (oOOO0O0O.oO00oO0.o0OO00O) r28
            r29 = r5
            java.util.List r29 = (java.util.List) r29
            r30 = r6
            oOOO0O0O.oO00oO0.o000OOo r30 = (oOOO0O0O.oO00oO0.o000OOo) r30
            r31 = r7
            java.lang.String r31 = (java.lang.String) r31
            r32 = r8
            java.lang.Boolean r32 = (java.lang.Boolean) r32
            r33 = r12
            java.lang.Boolean r33 = (java.lang.Boolean) r33
            r34 = r13
            java.lang.Integer r34 = (java.lang.Integer) r34
            r35 = r14
            java.lang.Boolean r35 = (java.lang.Boolean) r35
            r36 = r17
            java.lang.Integer r36 = (java.lang.Integer) r36
            r37 = r16
            java.lang.Boolean r37 = (java.lang.Boolean) r37
            r38 = r20
            java.lang.Boolean r38 = (java.lang.Boolean) r38
            r39 = r21
            java.lang.Boolean r39 = (java.lang.Boolean) r39
            r40 = r24
            java.lang.Long r40 = (java.lang.Long) r40
            oOOO0O0O.oO00oO0.OooooOo r41 = (oOOO0O0O.oO00oO0.C7482OooooOo) r41
            java.lang.Boolean r42 = (java.lang.Boolean) r42
            java.lang.Boolean r43 = (java.lang.Boolean) r43
            r44 = 0
            r24 = r9
            r23.<init>((int) r24, (oOOO0O0O.oO00oO0.C7485OoooooO) r25, (oOOO0O0O.oO00oO0.o00O0O) r26, (oOOO0O0O.oO00oO0.C7497o00o0O) r27, (oOOO0O0O.oO00oO0.o0OO00O) r28, (java.util.List) r29, (oOOO0O0O.oO00oO0.o000OOo) r30, (java.lang.String) r31, (java.lang.Boolean) r32, (java.lang.Boolean) r33, (java.lang.Integer) r34, (java.lang.Boolean) r35, (java.lang.Integer) r36, (java.lang.Boolean) r37, (java.lang.Boolean) r38, (java.lang.Boolean) r39, (java.lang.Long) r40, (oOOO0O0O.oO00oO0.C7482OooooOo) r41, (java.lang.Boolean) r42, (java.lang.Boolean) r43, (oOOO0O0O.oO0ooO00.C8698Oooooo) r44)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00oO0.C7479Ooooo0o.deserialize(kotlinx.serialization.encoding.Decoder):oOOO0O0O.oO00oO0.o000000");
    }

    public void serialize(@NotNull Encoder encoder, @NotNull o000000 o000000) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(o000000, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        o000000.write$Self(o000000, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
