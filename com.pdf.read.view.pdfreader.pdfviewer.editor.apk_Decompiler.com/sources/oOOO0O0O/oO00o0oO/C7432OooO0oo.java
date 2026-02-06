package oOOO0O0O.oO00o0oO;

import com.facebook.internal.NativeProtocol;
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
import oOOO0O0O.oO0ooO00.OooOo;
import oOOO0O0O.oO0ooO00.Oooo000;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO00o0oO.OooO0oo  reason: case insensitive filesystem */
public final class C7432OooO0oo implements OooOo {
    @NotNull
    public static final C7432OooO0oo INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        C7432OooO0oo oooO0oo = new C7432OooO0oo();
        INSTANCE = oooO0oo;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.vungle.ads.fpd.SessionContext", oooO0oo, 12);
        pluginGeneratedSerialDescriptor.OooO0O0("level_percentile", true);
        pluginGeneratedSerialDescriptor.OooO0O0("page", true);
        pluginGeneratedSerialDescriptor.OooO0O0("time_spent", true);
        pluginGeneratedSerialDescriptor.OooO0O0("signup_date", true);
        pluginGeneratedSerialDescriptor.OooO0O0("user_score_percentile", true);
        pluginGeneratedSerialDescriptor.OooO0O0("user_id", true);
        pluginGeneratedSerialDescriptor.OooO0O0(NativeProtocol.AUDIENCE_FRIENDS, true);
        pluginGeneratedSerialDescriptor.OooO0O0("user_level_percentile", true);
        pluginGeneratedSerialDescriptor.OooO0O0("health_percentile", true);
        pluginGeneratedSerialDescriptor.OooO0O0("session_start_time", true);
        pluginGeneratedSerialDescriptor.OooO0O0("session_duration", true);
        pluginGeneratedSerialDescriptor.OooO0O0("in_game_purchases_usd", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private C7432OooO0oo() {
    }

    @NotNull
    public KSerializer[] childSerializers() {
        C8666OooOo0o oooOo0o = C8666OooOo0o.HISPj7KHQ7;
        KSerializer Oooo00O = C8259OooOO0O.Oooo00O(oooOo0o);
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        KSerializer Oooo00O2 = C8259OooOO0O.Oooo00O(o00o0o);
        Oooo000 oooo000 = Oooo000.HISPj7KHQ7;
        return new KSerializer[]{Oooo00O, Oooo00O2, C8259OooOO0O.Oooo00O(oooo000), C8259OooOO0O.Oooo00O(oooo000), C8259OooOO0O.Oooo00O(oooOo0o), C8259OooOO0O.Oooo00O(o00o0o), C8259OooOO0O.Oooo00O(new C8643DxDJysLV5r(o00o0o)), C8259OooOO0O.Oooo00O(oooOo0o), C8259OooOO0O.Oooo00O(oooOo0o), C8259OooOO0O.Oooo00O(oooo000), C8259OooOO0O.Oooo00O(oooo000), C8259OooOO0O.Oooo00O(oooOo0o)};
    }

    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return C8691OoooOoO.HISPj7KHQ7;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00d0, code lost:
        r15 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0039, code lost:
        r4 = r18;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.oO00o0oO.OooOO0 deserialize(@org.jetbrains.annotations.NotNull kotlinx.serialization.encoding.Decoder r34) {
        /*
            r33 = this;
            r0 = r34
            java.lang.String r1 = "decoder"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            kotlinx.serialization.descriptors.SerialDescriptor r1 = r33.getDescriptor()
            oOOO0O0O.oO0oo.HISPj7KHQ7 r0 = r0.Wja3o2vx62(r1)
            r4 = 0
            r5 = r4
            r6 = r5
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r3 = 0
            r16 = 1
        L_0x001e:
            if (r16 == 0) goto L_0x00dc
            int r2 = r0.OooO0Oo(r1)
            switch(r2) {
                case -1: goto L_0x00d4;
                case 0: goto L_0x00bd;
                case 1: goto L_0x00b0;
                case 2: goto L_0x00a4;
                case 3: goto L_0x0098;
                case 4: goto L_0x008c;
                case 5: goto L_0x0080;
                case 6: goto L_0x006f;
                case 7: goto L_0x0063;
                case 8: goto L_0x0056;
                case 9: goto L_0x0049;
                case 10: goto L_0x003c;
                case 11: goto L_0x002d;
                default: goto L_0x0027;
            }
        L_0x0027:
            kotlinx.serialization.UnknownFieldException r0 = new kotlinx.serialization.UnknownFieldException
            r0.<init>((int) r2)
            throw r0
        L_0x002d:
            oOOO0O0O.oO0ooO00.OooOo0o r2 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r18 = r4
            r4 = 11
            java.lang.Object r15 = r0.OooO00o(r1, r4, r2, r15)
            r3 = r3 | 2048(0x800, float:2.87E-42)
        L_0x0039:
            r4 = r18
            goto L_0x001e
        L_0x003c:
            r18 = r4
            oOOO0O0O.oO0ooO00.Oooo000 r2 = oOOO0O0O.oO0ooO00.Oooo000.HISPj7KHQ7
            r4 = 10
            java.lang.Object r14 = r0.OooO00o(r1, r4, r2, r14)
            r3 = r3 | 1024(0x400, float:1.435E-42)
            goto L_0x0039
        L_0x0049:
            r18 = r4
            oOOO0O0O.oO0ooO00.Oooo000 r2 = oOOO0O0O.oO0ooO00.Oooo000.HISPj7KHQ7
            r4 = 9
            java.lang.Object r13 = r0.OooO00o(r1, r4, r2, r13)
            r3 = r3 | 512(0x200, float:7.175E-43)
            goto L_0x0039
        L_0x0056:
            r18 = r4
            oOOO0O0O.oO0ooO00.OooOo0o r2 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r4 = 8
            java.lang.Object r12 = r0.OooO00o(r1, r4, r2, r12)
            r3 = r3 | 256(0x100, float:3.59E-43)
            goto L_0x0039
        L_0x0063:
            r18 = r4
            oOOO0O0O.oO0ooO00.OooOo0o r2 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r4 = 7
            java.lang.Object r11 = r0.OooO00o(r1, r4, r2, r11)
            r3 = r3 | 128(0x80, float:1.794E-43)
            goto L_0x0039
        L_0x006f:
            r18 = r4
            oOOO0O0O.oO0ooO00.DxDJysLV5r r2 = new oOOO0O0O.oO0ooO00.DxDJysLV5r
            oOOO0O0O.oO0ooO00.o00O0O r4 = oOOO0O0O.oO0ooO00.o00O0O.HISPj7KHQ7
            r2.<init>(r4)
            r4 = 6
            java.lang.Object r10 = r0.OooO00o(r1, r4, r2, r10)
            r3 = r3 | 64
            goto L_0x0039
        L_0x0080:
            r18 = r4
            oOOO0O0O.oO0ooO00.o00O0O r2 = oOOO0O0O.oO0ooO00.o00O0O.HISPj7KHQ7
            r4 = 5
            java.lang.Object r9 = r0.OooO00o(r1, r4, r2, r9)
            r3 = r3 | 32
            goto L_0x0039
        L_0x008c:
            r18 = r4
            oOOO0O0O.oO0ooO00.OooOo0o r2 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r4 = 4
            java.lang.Object r8 = r0.OooO00o(r1, r4, r2, r8)
            r3 = r3 | 16
            goto L_0x0039
        L_0x0098:
            r18 = r4
            oOOO0O0O.oO0ooO00.Oooo000 r2 = oOOO0O0O.oO0ooO00.Oooo000.HISPj7KHQ7
            r4 = 3
            java.lang.Object r7 = r0.OooO00o(r1, r4, r2, r7)
            r3 = r3 | 8
            goto L_0x0039
        L_0x00a4:
            r18 = r4
            oOOO0O0O.oO0ooO00.Oooo000 r2 = oOOO0O0O.oO0ooO00.Oooo000.HISPj7KHQ7
            r4 = 2
            java.lang.Object r6 = r0.OooO00o(r1, r4, r2, r6)
            r3 = r3 | 4
            goto L_0x0039
        L_0x00b0:
            r18 = r4
            oOOO0O0O.oO0ooO00.o00O0O r2 = oOOO0O0O.oO0ooO00.o00O0O.HISPj7KHQ7
            r4 = 1
            java.lang.Object r5 = r0.OooO00o(r1, r4, r2, r5)
            r3 = r3 | 2
            goto L_0x0039
        L_0x00bd:
            r18 = r4
            r4 = 1
            oOOO0O0O.oO0ooO00.OooOo0o r2 = oOOO0O0O.oO0ooO00.C8666OooOo0o.HISPj7KHQ7
            r4 = 0
            r32 = r18
            r18 = r15
            r15 = r32
            java.lang.Object r2 = r0.OooO00o(r1, r4, r2, r15)
            r3 = r3 | 1
            r4 = r2
        L_0x00d0:
            r15 = r18
            goto L_0x001e
        L_0x00d4:
            r18 = r15
            r15 = r4
            r4 = 0
            r16 = r4
            r4 = r15
            goto L_0x00d0
        L_0x00dc:
            r18 = r15
            r15 = r4
            r0.eyd3OXAZgV(r1)
            oOOO0O0O.oO00o0oO.OooOO0 r0 = new oOOO0O0O.oO00o0oO.OooOO0
            r19 = r15
            java.lang.Float r19 = (java.lang.Float) r19
            r20 = r5
            java.lang.String r20 = (java.lang.String) r20
            r21 = r6
            java.lang.Integer r21 = (java.lang.Integer) r21
            r22 = r7
            java.lang.Integer r22 = (java.lang.Integer) r22
            r23 = r8
            java.lang.Float r23 = (java.lang.Float) r23
            r24 = r9
            java.lang.String r24 = (java.lang.String) r24
            r25 = r10
            java.util.List r25 = (java.util.List) r25
            r26 = r11
            java.lang.Float r26 = (java.lang.Float) r26
            r27 = r12
            java.lang.Float r27 = (java.lang.Float) r27
            r28 = r13
            java.lang.Integer r28 = (java.lang.Integer) r28
            r29 = r14
            java.lang.Integer r29 = (java.lang.Integer) r29
            r30 = r18
            java.lang.Float r30 = (java.lang.Float) r30
            r31 = 0
            r17 = r0
            r18 = r3
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00o0oO.C7432OooO0oo.deserialize(kotlinx.serialization.encoding.Decoder):oOOO0O0O.oO00o0oO.OooOO0");
    }

    public void serialize(@NotNull Encoder encoder, @NotNull OooOO0 oooOO0) {
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(oooOO0, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        C8535Wja3o2vx62 Wja3o2vx62 = encoder.Wja3o2vx62(descriptor2);
        OooOO0.write$Self(oooOO0, Wja3o2vx62, descriptor2);
        Wja3o2vx62.eyd3OXAZgV(descriptor2);
    }
}
