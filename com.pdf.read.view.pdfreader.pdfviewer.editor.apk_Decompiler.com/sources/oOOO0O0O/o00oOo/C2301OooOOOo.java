package oOOO0O0O.o00OOO;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.OooOOOO;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;

/* renamed from: oOOO0O0O.o00OOO.OooOOOo  reason: case insensitive filesystem */
public final class C2301OooOOOo implements OooO0O0 {
    private static final int MAX_MHAS_PACKET_HEADER_SIZE = 15;
    private static final int MHAS_SYNC_WORD_LENGTH = 3;
    private static final int MIN_MHAS_PACKET_HEADER_SIZE = 2;
    private static final int STATE_FINDING_SYNC = 0;
    private static final int STATE_READING_PACKET_HEADER = 1;
    private static final int STATE_READING_PACKET_PAYLOAD = 2;
    private boolean configFound;
    private boolean dataPending;
    private final C1913OooOOOo dataScratchBytes = new C1913OooOOOo();
    private int flags;
    private String formatId;
    private int frameBytes;
    private C2303OooOOo0 header = new Object();
    private boolean headerDataFinished = true;
    private final OooOOOO headerScratchBits = new OooOOOO();
    private final C1913OooOOOo headerScratchBytes = new C1913OooOOOo(new byte[15], 2);
    private long mainStreamLabel = -1;
    private C2210OoooO00 output;
    private int payloadBytesRead;
    private boolean rapPending = true;
    private int samplingRate = -2147483647;
    private int standardFrameLength = -1;
    private int state = 0;
    private int syncBytes;
    private double timeUs = -9.223372036854776E18d;
    private double timeUsPending = -9.223372036854776E18d;
    private int truncationSamples;

    public static void HISPj7KHQ7(C1913OooOOOo oooOOOo, C1913OooOOOo oooOOOo2, boolean z) {
        int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
        int min = Math.min(oooOOOo.HISPj7KHQ7(), oooOOOo2.HISPj7KHQ7());
        oooOOOo.OooO00o(oooOOOo2.DxDJysLV5r(), oooOOOo2.BsUTWEAMAI(), min);
        oooOOOo2.OooOooo(min);
        if (z) {
            oooOOOo.OooOooO(BsUTWEAMAI);
        }
    }

    public final void BsUTWEAMAI(C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
        oooo0o.HISPj7KHQ7();
        this.formatId = oooo0o.Wja3o2vx62();
        this.output = oooOOo.track(oooo0o.eyd3OXAZgV(), 1);
    }

    public final void DxDJysLV5r(boolean z) {
    }

    /* JADX WARNING: Removed duplicated region for block: B:203:0x03ef  */
    /* JADX WARNING: Removed duplicated region for block: B:223:0x0430  */
    /* JADX WARNING: Removed duplicated region for block: B:225:0x043e  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x0463  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(oOOO0O0O.o00O00O.C1913OooOOOo r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            oOOO0O0O.o00O0OoO.OoooO00 r2 = r0.output
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r2)
        L_0x0009:
            int r2 = r21.HISPj7KHQ7()
            if (r2 <= 0) goto L_0x04d7
            int r2 = r0.state
            r3 = 8
            r4 = 3
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x0497
            r7 = 2
            r10 = 24
            r11 = 17
            if (r2 == r5) goto L_0x0360
            if (r2 != r7) goto L_0x035a
            oOOO0O0O.o00OOO.OooOOo0 r2 = r0.header
            int r2 = r2.HISPj7KHQ7
            if (r2 == r5) goto L_0x0029
            if (r2 != r11) goto L_0x002e
        L_0x0029:
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.dataScratchBytes
            HISPj7KHQ7(r1, r2, r5)
        L_0x002e:
            int r2 = r21.HISPj7KHQ7()
            oOOO0O0O.o00OOO.OooOOo0 r12 = r0.header
            int r12 = r12.eyd3OXAZgV
            int r13 = r0.payloadBytesRead
            int r12 = r12 - r13
            int r2 = java.lang.Math.min(r2, r12)
            oOOO0O0O.o00O0OoO.OoooO00 r12 = r0.output
            r12.eyd3OXAZgV(r1, r2, r6)
            int r12 = r0.payloadBytesRead
            int r12 = r12 + r2
            r0.payloadBytesRead = r12
            oOOO0O0O.o00OOO.OooOOo0 r2 = r0.header
            int r13 = r2.eyd3OXAZgV
            if (r12 != r13) goto L_0x0009
            int r2 = r2.HISPj7KHQ7
            if (r2 != r5) goto L_0x02f0
            oOOO0O0O.o00O00O.OooOOOO r2 = new oOOO0O0O.o00O00O.OooOOOO
            oOOO0O0O.o00O00O.OooOOOo r11 = r0.dataScratchBytes
            byte[] r11 = r11.DxDJysLV5r()
            int r13 = r11.length
            r2.<init>(r11, r13)
            int r11 = r2.SJowARcXwM(r3)
            r13 = 5
            int r14 = r2.SJowARcXwM(r13)
            r15 = 31
            if (r14 != r15) goto L_0x0070
            int r10 = r2.SJowARcXwM(r10)
            goto L_0x00df
        L_0x0070:
            switch(r14) {
                case 0: goto L_0x00dc;
                case 1: goto L_0x00d8;
                case 2: goto L_0x00d4;
                case 3: goto L_0x00d0;
                case 4: goto L_0x00cc;
                case 5: goto L_0x00c9;
                case 6: goto L_0x00c6;
                case 7: goto L_0x00c3;
                case 8: goto L_0x00c0;
                case 9: goto L_0x00bd;
                case 10: goto L_0x00ba;
                case 11: goto L_0x00b7;
                case 12: goto L_0x00b4;
                case 13: goto L_0x0073;
                case 14: goto L_0x0073;
                case 15: goto L_0x00b0;
                case 16: goto L_0x00ac;
                case 17: goto L_0x00a8;
                case 18: goto L_0x00a4;
                case 19: goto L_0x00a0;
                case 20: goto L_0x009d;
                case 21: goto L_0x009a;
                case 22: goto L_0x0097;
                case 23: goto L_0x0094;
                case 24: goto L_0x0091;
                case 25: goto L_0x008e;
                case 26: goto L_0x008a;
                case 27: goto L_0x0086;
                default: goto L_0x0073;
            }
        L_0x0073:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unsupported sampling rate index "
            r1.<init>(r2)
            r1.append(r14)
            java.lang.String r1 = r1.toString()
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForUnsupportedContainerFeature(r1)
            throw r1
        L_0x0086:
            r10 = 9600(0x2580, float:1.3452E-41)
            goto L_0x00df
        L_0x008a:
            r10 = 12800(0x3200, float:1.7937E-41)
            goto L_0x00df
        L_0x008e:
            r10 = 14400(0x3840, float:2.0179E-41)
            goto L_0x00df
        L_0x0091:
            r10 = 17075(0x42b3, float:2.3927E-41)
            goto L_0x00df
        L_0x0094:
            r10 = 19200(0x4b00, float:2.6905E-41)
            goto L_0x00df
        L_0x0097:
            r10 = 20000(0x4e20, float:2.8026E-41)
            goto L_0x00df
        L_0x009a:
            r10 = 25600(0x6400, float:3.5873E-41)
            goto L_0x00df
        L_0x009d:
            r10 = 28800(0x7080, float:4.0357E-41)
            goto L_0x00df
        L_0x00a0:
            r10 = 34150(0x8566, float:4.7854E-41)
            goto L_0x00df
        L_0x00a4:
            r10 = 38400(0x9600, float:5.381E-41)
            goto L_0x00df
        L_0x00a8:
            r10 = 40000(0x9c40, float:5.6052E-41)
            goto L_0x00df
        L_0x00ac:
            r10 = 51200(0xc800, float:7.1746E-41)
            goto L_0x00df
        L_0x00b0:
            r10 = 57600(0xe100, float:8.0715E-41)
            goto L_0x00df
        L_0x00b4:
            r10 = 7350(0x1cb6, float:1.03E-41)
            goto L_0x00df
        L_0x00b7:
            r10 = 8000(0x1f40, float:1.121E-41)
            goto L_0x00df
        L_0x00ba:
            r10 = 11025(0x2b11, float:1.545E-41)
            goto L_0x00df
        L_0x00bd:
            r10 = 12000(0x2ee0, float:1.6816E-41)
            goto L_0x00df
        L_0x00c0:
            r10 = 16000(0x3e80, float:2.2421E-41)
            goto L_0x00df
        L_0x00c3:
            r10 = 22050(0x5622, float:3.0899E-41)
            goto L_0x00df
        L_0x00c6:
            r10 = 24000(0x5dc0, float:3.3631E-41)
            goto L_0x00df
        L_0x00c9:
            r10 = 32000(0x7d00, float:4.4842E-41)
            goto L_0x00df
        L_0x00cc:
            r10 = 44100(0xac44, float:6.1797E-41)
            goto L_0x00df
        L_0x00d0:
            r10 = 48000(0xbb80, float:6.7262E-41)
            goto L_0x00df
        L_0x00d4:
            r10 = 64000(0xfa00, float:8.9683E-41)
            goto L_0x00df
        L_0x00d8:
            r10 = 88200(0x15888, float:1.23595E-40)
            goto L_0x00df
        L_0x00dc:
            r10 = 96000(0x17700, float:1.34525E-40)
        L_0x00df:
            int r14 = r2.SJowARcXwM(r4)
            r15 = 4
            java.lang.String r9 = "Unsupported coreSbrFrameLengthIndex "
            if (r14 == 0) goto L_0x010c
            if (r14 == r5) goto L_0x0109
            if (r14 == r7) goto L_0x0106
            if (r14 == r4) goto L_0x0106
            if (r14 != r15) goto L_0x00f5
            r16 = 4096(0x1000, float:5.74E-42)
        L_0x00f2:
            r8 = r16
            goto L_0x010f
        L_0x00f5:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r9)
            r1.append(r14)
            java.lang.String r1 = r1.toString()
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForUnsupportedContainerFeature(r1)
            throw r1
        L_0x0106:
            r16 = 2048(0x800, float:2.87E-42)
            goto L_0x00f2
        L_0x0109:
            r16 = 1024(0x400, float:1.435E-42)
            goto L_0x00f2
        L_0x010c:
            r16 = 768(0x300, float:1.076E-42)
            goto L_0x00f2
        L_0x010f:
            if (r14 == 0) goto L_0x0130
            if (r14 == r5) goto L_0x0130
            if (r14 == r7) goto L_0x012e
            if (r14 == r4) goto L_0x012c
            if (r14 != r15) goto L_0x011b
            r9 = r5
            goto L_0x0131
        L_0x011b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r9)
            r1.append(r14)
            java.lang.String r1 = r1.toString()
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForUnsupportedContainerFeature(r1)
            throw r1
        L_0x012c:
            r9 = r4
            goto L_0x0131
        L_0x012e:
            r9 = r7
            goto L_0x0131
        L_0x0130:
            r9 = r6
        L_0x0131:
            r2.OooO0oO(r7)
            oOOO0O0O.o00OOO.C2302OooOOo.eyd3OXAZgV(r2)
            int r14 = r2.SJowARcXwM(r13)
            r12 = r6
            r17 = r12
        L_0x013e:
            int r6 = r14 + 1
            r15 = 16
            if (r12 >= r6) goto L_0x0160
            int r6 = r2.SJowARcXwM(r4)
            int r15 = oOOO0O0O.o00OOO.C2302OooOOo.HISPj7KHQ7(r2, r13, r3, r15)
            int r15 = r15 + r5
            int r17 = r15 + r17
            if (r6 == 0) goto L_0x0153
            if (r6 != r7) goto L_0x015c
        L_0x0153:
            boolean r6 = r2.cWbN6pumKk()
            if (r6 == 0) goto L_0x015c
            oOOO0O0O.o00OOO.C2302OooOOo.eyd3OXAZgV(r2)
        L_0x015c:
            int r12 = r12 + 1
            r15 = 4
            goto L_0x013e
        L_0x0160:
            r6 = 4
            int r12 = oOOO0O0O.o00OOO.C2302OooOOo.HISPj7KHQ7(r2, r6, r3, r15)
            int r12 = r12 + r5
            r2.OooO0o()
            r6 = 0
        L_0x016a:
            r18 = 4611686018427387904(0x4000000000000000, double:2.0)
            if (r6 >= r12) goto L_0x0229
            int r14 = r2.SJowARcXwM(r7)
            if (r14 == 0) goto L_0x020d
            if (r14 == r5) goto L_0x0198
            if (r14 == r4) goto L_0x017a
            goto L_0x0220
        L_0x017a:
            r14 = 4
            oOOO0O0O.o00OOO.C2302OooOOo.HISPj7KHQ7(r2, r14, r3, r15)
            int r18 = oOOO0O0O.o00OOO.C2302OooOOo.HISPj7KHQ7(r2, r14, r3, r15)
            boolean r14 = r2.cWbN6pumKk()
            if (r14 == 0) goto L_0x018c
            r14 = 0
            oOOO0O0O.o00OOO.C2302OooOOo.HISPj7KHQ7(r2, r3, r15, r14)
        L_0x018c:
            r2.OooO0o()
            if (r18 <= 0) goto L_0x0220
            int r14 = r18 * 8
            r2.OooO0oO(r14)
            goto L_0x0220
        L_0x0198:
            r2.OooO0oO(r4)
            boolean r14 = r2.cWbN6pumKk()
            if (r14 == 0) goto L_0x01a6
            r15 = 13
            r2.OooO0oO(r15)
        L_0x01a6:
            if (r14 == 0) goto L_0x01ab
            r2.OooO0o()
        L_0x01ab:
            if (r9 <= 0) goto L_0x01b5
            oOOO0O0O.o00OOO.C2302OooOOo.Wja3o2vx62(r2)
            int r14 = r2.SJowARcXwM(r7)
            goto L_0x01b6
        L_0x01b5:
            r14 = 0
        L_0x01b6:
            if (r14 <= 0) goto L_0x01d9
            r15 = 6
            r2.OooO0oO(r15)
            int r3 = r2.SJowARcXwM(r7)
            r5 = 4
            r2.OooO0oO(r5)
            boolean r5 = r2.cWbN6pumKk()
            if (r5 == 0) goto L_0x01cd
            r2.OooO0oO(r13)
        L_0x01cd:
            if (r14 == r7) goto L_0x01d1
            if (r14 != r4) goto L_0x01d4
        L_0x01d1:
            r2.OooO0oO(r15)
        L_0x01d4:
            if (r3 != r7) goto L_0x01d9
            r2.OooO0o()
        L_0x01d9:
            int r3 = r17 + -1
            double r14 = (double) r3
            double r14 = java.lang.Math.log(r14)
            double r18 = java.lang.Math.log(r18)
            double r14 = r14 / r18
            double r14 = java.lang.Math.floor(r14)
            int r3 = (int) r14
            r5 = 1
            int r3 = r3 + r5
            int r5 = r2.SJowARcXwM(r7)
            if (r5 <= 0) goto L_0x01fc
            boolean r14 = r2.cWbN6pumKk()
            if (r14 == 0) goto L_0x01fc
            r2.OooO0oO(r3)
        L_0x01fc:
            boolean r14 = r2.cWbN6pumKk()
            if (r14 == 0) goto L_0x0205
            r2.OooO0oO(r3)
        L_0x0205:
            if (r9 != 0) goto L_0x0220
            if (r5 != 0) goto L_0x0220
            r2.OooO0o()
            goto L_0x0220
        L_0x020d:
            r2.OooO0oO(r4)
            boolean r3 = r2.cWbN6pumKk()
            if (r3 == 0) goto L_0x021b
            r3 = 13
            r2.OooO0oO(r3)
        L_0x021b:
            if (r9 <= 0) goto L_0x0220
            oOOO0O0O.o00OOO.C2302OooOOo.Wja3o2vx62(r2)
        L_0x0220:
            int r6 = r6 + 1
            r3 = 8
            r5 = 1
            r15 = 16
            goto L_0x016a
        L_0x0229:
            boolean r3 = r2.cWbN6pumKk()
            if (r3 == 0) goto L_0x026c
            r3 = 8
            r4 = 4
            int r5 = oOOO0O0O.o00OOO.C2302OooOOo.HISPj7KHQ7(r2, r7, r4, r3)
            r6 = 1
            int r5 = r5 + r6
            r7 = 0
            r9 = 0
        L_0x023a:
            if (r7 >= r5) goto L_0x026d
            r12 = 16
            int r13 = oOOO0O0O.o00OOO.C2302OooOOo.HISPj7KHQ7(r2, r4, r3, r12)
            int r14 = oOOO0O0O.o00OOO.C2302OooOOo.HISPj7KHQ7(r2, r4, r3, r12)
            r15 = 7
            if (r13 != r15) goto L_0x0262
            int r9 = r2.SJowARcXwM(r4)
            int r9 = r9 + r6
            r2.OooO0oO(r4)
            byte[] r6 = new byte[r9]
            r13 = 0
        L_0x0254:
            if (r13 >= r9) goto L_0x0260
            int r14 = r2.SJowARcXwM(r3)
            byte r14 = (byte) r14
            r6[r13] = r14
            int r13 = r13 + 1
            goto L_0x0254
        L_0x0260:
            r9 = r6
            goto L_0x0266
        L_0x0262:
            int r14 = r14 * r3
            r2.OooO0oO(r14)
        L_0x0266:
            int r7 = r7 + 1
            r3 = 8
            r6 = 1
            goto L_0x023a
        L_0x026c:
            r9 = 0
        L_0x026d:
            switch(r10) {
                case 14700: goto L_0x0289;
                case 16000: goto L_0x0289;
                case 22050: goto L_0x028b;
                case 24000: goto L_0x028b;
                case 29400: goto L_0x0286;
                case 32000: goto L_0x0286;
                case 44100: goto L_0x0283;
                case 48000: goto L_0x0283;
                case 58800: goto L_0x0286;
                case 64000: goto L_0x0286;
                case 88200: goto L_0x0283;
                case 96000: goto L_0x0283;
                default: goto L_0x0270;
            }
        L_0x0270:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unsupported sampling rate "
            r1.<init>(r2)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForUnsupportedContainerFeature(r1)
            throw r1
        L_0x0283:
            r18 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            goto L_0x028b
        L_0x0286:
            r18 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            goto L_0x028b
        L_0x0289:
            r18 = 4613937818241073152(0x4008000000000000, double:3.0)
        L_0x028b:
            double r2 = (double) r10
            double r2 = r2 * r18
            int r2 = (int) r2
            double r3 = (double) r8
            double r3 = r3 * r18
            int r3 = (int) r3
            r0.samplingRate = r2
            r0.standardFrameLength = r3
            long r2 = r0.mainStreamLabel
            oOOO0O0O.o00OOO.OooOOo0 r4 = r0.header
            long r4 = r4.Wja3o2vx62
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x02eb
            r0.mainStreamLabel = r4
            java.lang.String r2 = "mhm1"
            r3 = -1
            if (r11 == r3) goto L_0x02ba
            java.lang.Integer r3 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = ".%02X"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            java.lang.String r2 = r2.concat(r3)
        L_0x02ba:
            if (r9 == 0) goto L_0x02c6
            int r3 = r9.length
            if (r3 <= 0) goto L_0x02c6
            byte[] r3 = oOOO0O0O.o00O00O.C1919OooOo0o.R7N8DF4OVS
            com.google.common.collect.ImmutableList r9 = com.google.common.collect.ImmutableList.of(r3, r9)
            goto L_0x02c7
        L_0x02c6:
            r9 = 0
        L_0x02c7:
            oOOO0O0O.o00O000.OooOO0O r3 = new oOOO0O0O.o00O000.OooOO0O
            r3.<init>()
            java.lang.String r4 = r0.formatId
            r3.OoooO0(r4)
            java.lang.String r4 = "audio/mhm1"
            r3.OooooOo(r4)
            int r4 = r0.samplingRate
            r3.Oooooo0(r4)
            r3.Oooo000(r2)
            r3.OoooO0O(r9)
            androidx.media3.common.Wja3o2vx62 r2 = new androidx.media3.common.Wja3o2vx62
            r2.<init>(r3)
            oOOO0O0O.o00O0OoO.OoooO00 r3 = r0.output
            r3.Wja3o2vx62(r2)
        L_0x02eb:
            r2 = 1
            r0.configFound = r2
        L_0x02ee:
            r2 = 1
            goto L_0x0356
        L_0x02f0:
            if (r2 != r11) goto L_0x0312
            oOOO0O0O.o00O00O.OooOOOO r2 = new oOOO0O0O.o00O00O.OooOOOO
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.dataScratchBytes
            byte[] r3 = r3.DxDJysLV5r()
            int r4 = r3.length
            r2.<init>(r3, r4)
            boolean r3 = r2.cWbN6pumKk()
            if (r3 == 0) goto L_0x030e
            r2.OooO0oO(r7)
            r3 = 13
            int r6 = r2.SJowARcXwM(r3)
            goto L_0x030f
        L_0x030e:
            r6 = 0
        L_0x030f:
            r0.truncationSamples = r6
            goto L_0x02ee
        L_0x0312:
            if (r2 != r7) goto L_0x02ee
            boolean r2 = r0.configFound
            if (r2 == 0) goto L_0x031d
            r2 = 0
            r0.rapPending = r2
            r6 = 1
            goto L_0x031e
        L_0x031d:
            r6 = 0
        L_0x031e:
            int r2 = r0.standardFrameLength
            int r3 = r0.truncationSamples
            int r2 = r2 - r3
            double r2 = (double) r2
            r4 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r2 = r2 * r4
            int r4 = r0.samplingRate
            double r4 = (double) r4
            double r2 = r2 / r4
            double r4 = r0.timeUs
            long r4 = java.lang.Math.round(r4)
            boolean r7 = r0.dataPending
            if (r7 == 0) goto L_0x0340
            r7 = 0
            r0.dataPending = r7
            double r2 = r0.timeUsPending
            r0.timeUs = r2
            goto L_0x0345
        L_0x0340:
            double r7 = r0.timeUs
            double r7 = r7 + r2
            r0.timeUs = r7
        L_0x0345:
            oOOO0O0O.o00O0OoO.OoooO00 r3 = r0.output
            int r7 = r0.frameBytes
            r8 = 0
            r9 = 0
            r3.HISPj7KHQ7(r4, r6, r7, r8, r9)
            r2 = 0
            r0.configFound = r2
            r0.truncationSamples = r2
            r0.frameBytes = r2
            goto L_0x02ee
        L_0x0356:
            r0.state = r2
            goto L_0x0009
        L_0x035a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x0360:
            r2 = r6
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.headerScratchBytes
            HISPj7KHQ7(r1, r3, r2)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            int r2 = r2.HISPj7KHQ7()
            if (r2 != 0) goto L_0x0492
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            int r2 = r2.R7N8DF4OVS()
            oOOO0O0O.o00O00O.OooOOOO r3 = r0.headerScratchBits
            oOOO0O0O.o00O00O.OooOOOo r5 = r0.headerScratchBytes
            byte[] r5 = r5.DxDJysLV5r()
            r3.OooO0Oo(r5, r2)
            oOOO0O0O.o00O00O.OooOOOO r3 = r0.headerScratchBits
            oOOO0O0O.o00OOO.OooOOo0 r5 = r0.header
            r3.DxDJysLV5r()
            r6 = 8
            int r4 = oOOO0O0O.o00OOO.C2302OooOOo.HISPj7KHQ7(r3, r4, r6, r6)
            r5.HISPj7KHQ7 = r4
            r8 = -1
            if (r4 != r8) goto L_0x0394
        L_0x0391:
            r3 = 0
            goto L_0x042d
        L_0x0394:
            int r4 = java.lang.Math.max(r7, r6)
            r6 = 32
            int r4 = java.lang.Math.max(r4, r6)
            r8 = 63
            if (r4 > r8) goto L_0x03a4
            r4 = 1
            goto L_0x03a5
        L_0x03a4:
            r4 = 0
        L_0x03a5:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooO0oo(r4)
            r8 = 3
            r12 = 255(0xff, double:1.26E-321)
            long r14 = oOOO0O0O.o0OoooO.C5467OooO0O0.HISPj7KHQ7(r8, r12)
            r10 = 4294967296(0x100000000, double:2.121995791E-314)
            oOOO0O0O.o0OoooO.C5467OooO0O0.HISPj7KHQ7(r14, r10)
            int r4 = r3.Wja3o2vx62()
            r10 = -1
            if (r4 >= r7) goto L_0x03c2
        L_0x03c0:
            r14 = r10
            goto L_0x03e8
        L_0x03c2:
            long r14 = r3.OooO00o(r7)
            int r4 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r4 != 0) goto L_0x03e8
            int r4 = r3.Wja3o2vx62()
            r8 = 8
            if (r4 >= r8) goto L_0x03d3
            goto L_0x03c0
        L_0x03d3:
            long r8 = r3.OooO00o(r8)
            long r14 = r14 + r8
            int r4 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r4 != 0) goto L_0x03e8
            int r4 = r3.Wja3o2vx62()
            if (r4 >= r6) goto L_0x03e3
            goto L_0x03c0
        L_0x03e3:
            long r8 = r3.OooO00o(r6)
            long r14 = r14 + r8
        L_0x03e8:
            r5.Wja3o2vx62 = r14
            int r4 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r4 != 0) goto L_0x03ef
            goto L_0x0391
        L_0x03ef:
            r8 = 16
            int r4 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r4 > 0) goto L_0x047d
            r8 = 0
            int r4 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r4 != 0) goto L_0x041f
            int r4 = r5.HISPj7KHQ7
            r6 = 1
            if (r4 == r6) goto L_0x0417
            if (r4 == r7) goto L_0x040f
            r6 = 17
            if (r4 == r6) goto L_0x0407
            goto L_0x041f
        L_0x0407:
            java.lang.String r1 = "AudioTruncation packet with invalid packet label 0"
            r2 = 0
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x040f:
            r2 = 0
            java.lang.String r1 = "Mpegh3daFrame packet with invalid packet label 0"
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x0417:
            r2 = 0
            java.lang.String r1 = "Mpegh3daConfig packet with invalid packet label 0"
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        L_0x041f:
            r4 = 11
            r6 = 24
            int r3 = oOOO0O0O.o00OOO.C2302OooOOo.HISPj7KHQ7(r3, r4, r6, r6)
            r5.eyd3OXAZgV = r3
            r4 = -1
            if (r3 == r4) goto L_0x0391
            r3 = 1
        L_0x042d:
            r4 = 0
            if (r3 == 0) goto L_0x043c
            r0.payloadBytesRead = r4
            int r5 = r0.frameBytes
            oOOO0O0O.o00OOO.OooOOo0 r6 = r0.header
            int r6 = r6.eyd3OXAZgV
            int r6 = r6 + r2
            int r6 = r6 + r5
            r0.frameBytes = r6
        L_0x043c:
            if (r3 == 0) goto L_0x0463
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            r2.OooOooO(r4)
            oOOO0O0O.o00O0OoO.OoooO00 r2 = r0.output
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.headerScratchBytes
            int r5 = r3.R7N8DF4OVS()
            r2.eyd3OXAZgV(r3, r5, r4)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            r2.OooOoOO(r7)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.dataScratchBytes
            oOOO0O0O.o00OOO.OooOOo0 r3 = r0.header
            int r3 = r3.eyd3OXAZgV
            r2.OooOoOO(r3)
            r2 = 1
            r0.headerDataFinished = r2
            r0.state = r7
            goto L_0x0009
        L_0x0463:
            r2 = 1
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.headerScratchBytes
            int r3 = r3.R7N8DF4OVS()
            r4 = 15
            if (r3 >= r4) goto L_0x0009
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.headerScratchBytes
            int r4 = r3.R7N8DF4OVS()
            int r4 = r4 + r2
            r3.OooOoo(r4)
            r2 = 0
            r0.headerDataFinished = r2
            goto L_0x0009
        L_0x047d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Contains sub-stream with an invalid packet label "
            r1.<init>(r2)
            long r2 = r5.Wja3o2vx62
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForUnsupportedContainerFeature(r1)
            throw r1
        L_0x0492:
            r2 = 0
            r0.headerDataFinished = r2
            goto L_0x0009
        L_0x0497:
            int r2 = r0.flags
            r3 = r2 & 2
            if (r3 != 0) goto L_0x04a6
            int r2 = r21.R7N8DF4OVS()
            r1.OooOooO(r2)
            goto L_0x0009
        L_0x04a6:
            r2 = r2 & 4
            if (r2 != 0) goto L_0x04d2
        L_0x04aa:
            int r2 = r21.HISPj7KHQ7()
            if (r2 <= 0) goto L_0x0009
            int r2 = r0.syncBytes
            r3 = 8
            int r2 = r2 << r3
            r0.syncBytes = r2
            int r5 = r21.OooOOo()
            r2 = r2 | r5
            r0.syncBytes = r2
            r5 = 16777215(0xffffff, float:2.3509886E-38)
            r2 = r2 & r5
            r5 = 12583333(0xc001a5, float:1.7633005E-38)
            if (r2 != r5) goto L_0x04aa
            int r2 = r21.BsUTWEAMAI()
            int r2 = r2 - r4
            r1.OooOooO(r2)
            r2 = 0
            r0.syncBytes = r2
        L_0x04d2:
            r2 = 1
            r0.state = r2
            goto L_0x0009
        L_0x04d7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OOO.C2301OooOOOo.Wja3o2vx62(oOOO0O0O.o00O00O.OooOOOo):void");
    }

    public final void eyd3OXAZgV(int i, long j) {
        this.flags = i;
        if (!this.rapPending && (this.frameBytes != 0 || !this.headerDataFinished)) {
            this.dataPending = true;
        }
        if (j == C.TIME_UNSET) {
            return;
        }
        if (this.dataPending) {
            this.timeUsPending = (double) j;
        } else {
            this.timeUs = (double) j;
        }
    }

    public final void seek() {
        this.state = 0;
        this.syncBytes = 0;
        this.headerScratchBytes.OooOoOO(2);
        this.payloadBytesRead = 0;
        this.frameBytes = 0;
        this.samplingRate = -2147483647;
        this.standardFrameLength = -1;
        this.truncationSamples = 0;
        this.mainStreamLabel = -1;
        this.configFound = false;
        this.dataPending = false;
        this.headerDataFinished = true;
        this.rapPending = true;
        this.timeUs = -9.223372036854776E18d;
        this.timeUsPending = -9.223372036854776E18d;
    }
}
