package oOOO0O0O.o0Oo0O0O;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0Oo0O0O.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4578cWbN6pumKk extends OooO00o {
    private static final int CC_VALID_FLAG = 4;
    private static final int CHARACTER_BIG_CARONS = 42;
    private static final int CHARACTER_BIG_OE = 44;
    private static final int CHARACTER_BOLD_BULLET = 53;
    private static final int CHARACTER_CLOSE_DOUBLE_QUOTE = 52;
    private static final int CHARACTER_CLOSE_SINGLE_QUOTE = 50;
    private static final int CHARACTER_DIAERESIS_Y = 63;
    private static final int CHARACTER_ELLIPSIS = 37;
    private static final int CHARACTER_FIVE_EIGHTHS = 120;
    private static final int CHARACTER_HORIZONTAL_BORDER = 125;
    private static final int CHARACTER_LOWER_LEFT_BORDER = 124;
    private static final int CHARACTER_LOWER_RIGHT_BORDER = 126;
    private static final int CHARACTER_MN = 127;
    private static final int CHARACTER_NBTSP = 33;
    private static final int CHARACTER_ONE_EIGHTH = 118;
    private static final int CHARACTER_OPEN_DOUBLE_QUOTE = 51;
    private static final int CHARACTER_OPEN_SINGLE_QUOTE = 49;
    private static final int CHARACTER_SEVEN_EIGHTHS = 121;
    private static final int CHARACTER_SM = 61;
    private static final int CHARACTER_SMALL_CARONS = 58;
    private static final int CHARACTER_SMALL_OE = 60;
    private static final int CHARACTER_SOLID_BLOCK = 48;
    private static final int CHARACTER_THREE_EIGHTHS = 119;
    private static final int CHARACTER_TM = 57;
    private static final int CHARACTER_TSP = 32;
    private static final int CHARACTER_UPPER_LEFT_BORDER = 127;
    private static final int CHARACTER_UPPER_RIGHT_BORDER = 123;
    private static final int CHARACTER_VERTICAL_BORDER = 122;
    private static final int COMMAND_BS = 8;
    private static final int COMMAND_CLW = 136;
    private static final int COMMAND_CR = 13;
    private static final int COMMAND_CW0 = 128;
    private static final int COMMAND_CW1 = 129;
    private static final int COMMAND_CW2 = 130;
    private static final int COMMAND_CW3 = 131;
    private static final int COMMAND_CW4 = 132;
    private static final int COMMAND_CW5 = 133;
    private static final int COMMAND_CW6 = 134;
    private static final int COMMAND_CW7 = 135;
    private static final int COMMAND_DF0 = 152;
    private static final int COMMAND_DF1 = 153;
    private static final int COMMAND_DF2 = 154;
    private static final int COMMAND_DF3 = 155;
    private static final int COMMAND_DF4 = 156;
    private static final int COMMAND_DF5 = 157;
    private static final int COMMAND_DF6 = 158;
    private static final int COMMAND_DF7 = 159;
    private static final int COMMAND_DLC = 142;
    private static final int COMMAND_DLW = 140;
    private static final int COMMAND_DLY = 141;
    private static final int COMMAND_DSW = 137;
    private static final int COMMAND_ETX = 3;
    private static final int COMMAND_EXT1 = 16;
    private static final int COMMAND_EXT1_END = 23;
    private static final int COMMAND_EXT1_START = 17;
    private static final int COMMAND_FF = 12;
    private static final int COMMAND_HCR = 14;
    private static final int COMMAND_HDW = 138;
    private static final int COMMAND_NUL = 0;
    private static final int COMMAND_P16_END = 31;
    private static final int COMMAND_P16_START = 24;
    private static final int COMMAND_RST = 143;
    private static final int COMMAND_SPA = 144;
    private static final int COMMAND_SPC = 145;
    private static final int COMMAND_SPL = 146;
    private static final int COMMAND_SWA = 151;
    private static final int COMMAND_TGW = 139;
    private static final int DTVCC_PACKET_DATA = 2;
    private static final int DTVCC_PACKET_START = 3;
    private static final int GROUP_C0_END = 31;
    private static final int GROUP_C1_END = 159;
    private static final int GROUP_C2_END = 31;
    private static final int GROUP_C3_END = 159;
    private static final int GROUP_G0_END = 127;
    private static final int GROUP_G1_END = 255;
    private static final int GROUP_G2_END = 127;
    private static final int GROUP_G3_END = 255;
    private static final int NUM_WINDOWS = 8;
    private static final String TAG = "Cea708Decoder";
    private final C4641OooOoOO captionChannelPacketData = new C4641OooOoOO();
    private final C4643OooOoo0 ccData = new C4643OooOoo0();
    private final C4571BsUTWEAMAI[] cueInfoBuilders;
    @Nullable
    private List<C4567Wja3o2vx62> cues;
    private C4571BsUTWEAMAI currentCueInfoBuilder;
    @Nullable
    private C4575R7N8DF4OVS currentDtvCcPacket;
    private int currentWindow;
    private final boolean isWideAspectRatio;
    @Nullable
    private List<C4567Wja3o2vx62> lastCues;
    private int previousSequenceNumber = -1;
    private final int selectedServiceNumber;

    public C4578cWbN6pumKk(int i, List list) {
        boolean z = true;
        this.selectedServiceNumber = i == -1 ? 1 : i;
        this.isWideAspectRatio = (list != null && list.size() == 1 && ((byte[]) list.get(0)).length == 1 && ((byte[]) list.get(0))[0] == 1) ? z : false;
        this.cueInfoBuilders = new C4571BsUTWEAMAI[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.cueInfoBuilders[i2] = new C4571BsUTWEAMAI();
        }
        this.currentCueInfoBuilder = this.cueInfoBuilders[0];
    }

    public final List OooO00o() {
        C4572DxDJysLV5r eyd3OXAZgV;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.cueInfoBuilders[i].OyIbF7L6XB() && this.cueInfoBuilders[i].OooO00o() && (eyd3OXAZgV = this.cueInfoBuilders[i].eyd3OXAZgV()) != null) {
                arrayList.add(eyd3OXAZgV);
            }
        }
        Collections.sort(arrayList, C4572DxDJysLV5r.LEAST_IMPORTANT_FIRST);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.add(((C4572DxDJysLV5r) arrayList.get(i2)).HISPj7KHQ7);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    public final void OooO0O0() {
        for (int i = 0; i < 8; i++) {
            this.cueInfoBuilders[i].OooO0O0();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:52:0x013a, code lost:
        r4 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x013b, code lost:
        r12 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OyIbF7L6XB() {
        /*
            r28 = this;
            r0 = r28
            oOOO0O0O.o0Oo0O0O.R7N8DF4OVS r1 = r0.currentDtvCcPacket
            if (r1 != 0) goto L_0x0007
            return
        L_0x0007:
            int r2 = r1.DxDJysLV5r
            int r1 = r1.Wja3o2vx62
            r3 = 2
            int r1 = r1 * r3
            r4 = 1
            int r1 = r1 - r4
            java.lang.String r5 = "Cea708Decoder"
            if (r2 == r1) goto L_0x0047
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DtvCcPacket ended prematurely; size is "
            r1.<init>(r2)
            oOOO0O0O.o0Oo0O0O.R7N8DF4OVS r2 = r0.currentDtvCcPacket
            int r2 = r2.Wja3o2vx62
            int r2 = r2 * r3
            int r2 = r2 - r4
            r1.append(r2)
            java.lang.String r2 = ", but current index is "
            r1.append(r2)
            oOOO0O0O.o0Oo0O0O.R7N8DF4OVS r2 = r0.currentDtvCcPacket
            int r2 = r2.DxDJysLV5r
            r1.append(r2)
            java.lang.String r2 = " (sequence number "
            r1.append(r2)
            oOOO0O0O.o0Oo0O0O.R7N8DF4OVS r2 = r0.currentDtvCcPacket
            int r2 = r2.HISPj7KHQ7
            r1.append(r2)
            java.lang.String r2 = ");"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.Wja3o2vx62(r5, r1)
        L_0x0047:
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            oOOO0O0O.o0Oo0O0O.R7N8DF4OVS r2 = r0.currentDtvCcPacket
            byte[] r6 = r2.eyd3OXAZgV
            int r2 = r2.DxDJysLV5r
            r1.OooO0O0(r6, r2)
            r2 = 0
        L_0x0053:
            oOOO0O0O.o0Oo0Oo.OooOoOO r6 = r0.captionChannelPacketData
            int r6 = r6.Wja3o2vx62()
            if (r6 <= 0) goto L_0x0531
            oOOO0O0O.o0Oo0Oo.OooOoOO r6 = r0.captionChannelPacketData
            r7 = 3
            int r6 = r6.SJowARcXwM(r7)
            oOOO0O0O.o0Oo0Oo.OooOoOO r8 = r0.captionChannelPacketData
            r9 = 5
            int r8 = r8.SJowARcXwM(r9)
            r9 = 6
            r10 = 7
            if (r6 != r10) goto L_0x007f
            oOOO0O0O.o0Oo0Oo.OooOoOO r6 = r0.captionChannelPacketData
            r6.OooO0o0(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r6 = r0.captionChannelPacketData
            int r6 = r6.SJowARcXwM(r9)
            if (r6 >= r10) goto L_0x007f
            java.lang.String r11 = "Invalid extended service number: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r6, r11, r5)
        L_0x007f:
            if (r8 != 0) goto L_0x009b
            if (r6 == 0) goto L_0x0531
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "serviceNumber is non-zero ("
            r1.<init>(r3)
            r1.append(r6)
            java.lang.String r3 = ") when blockSize is 0"
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r5, r1)
            goto L_0x0531
        L_0x009b:
            int r11 = r0.selectedServiceNumber
            if (r6 == r11) goto L_0x00a5
            oOOO0O0O.o0Oo0Oo.OooOoOO r6 = r0.captionChannelPacketData
            r6.OooO0o(r8)
            goto L_0x0053
        L_0x00a5:
            oOOO0O0O.o0Oo0Oo.OooOoOO r6 = r0.captionChannelPacketData
            int r6 = r6.BsUTWEAMAI()
            int r8 = r8 * 8
            int r8 = r8 + r6
        L_0x00ae:
            oOOO0O0O.o0Oo0Oo.OooOoOO r6 = r0.captionChannelPacketData
            int r6 = r6.BsUTWEAMAI()
            if (r6 >= r8) goto L_0x0053
            oOOO0O0O.o0Oo0Oo.OooOoOO r6 = r0.captionChannelPacketData
            r11 = 8
            int r6 = r6.SJowARcXwM(r11)
            r13 = 23
            r15 = 159(0x9f, float:2.23E-43)
            r12 = 127(0x7f, float:1.78E-43)
            r4 = 24
            r1 = 31
            r14 = 16
            if (r6 == r14) goto L_0x03a0
            if (r6 > r1) goto L_0x0116
            if (r6 == 0) goto L_0x012b
            if (r6 == r7) goto L_0x010f
            if (r6 == r11) goto L_0x0109
            switch(r6) {
                case 12: goto L_0x0105;
                case 13: goto L_0x00fd;
                case 14: goto L_0x012b;
                default: goto L_0x00d7;
            }
        L_0x00d7:
            r12 = 17
            if (r6 < r12) goto L_0x00e8
            if (r6 > r13) goto L_0x00e8
            java.lang.String r1 = "Currently unsupported COMMAND_EXT1 Command: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r6, r1, r5)
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r1.OooO0o0(r11)
            goto L_0x012b
        L_0x00e8:
            if (r6 < r4) goto L_0x00f7
            if (r6 > r1) goto L_0x00f7
            java.lang.String r1 = "Currently unsupported COMMAND_P16 Command: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r6, r1, r5)
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r1.OooO0o0(r14)
            goto L_0x012b
        L_0x00f7:
            java.lang.String r1 = "Invalid C0 command: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r6, r1, r5)
            goto L_0x012b
        L_0x00fd:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r4 = 10
            r1.HISPj7KHQ7(r4)
            goto L_0x012b
        L_0x0105:
            r28.OooO0O0()
            goto L_0x012b
        L_0x0109:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r1.Wja3o2vx62()
            goto L_0x012b
        L_0x010f:
            java.util.List r1 = r28.OooO00o()
            r0.cues = r1
            goto L_0x012b
        L_0x0116:
            if (r6 > r12) goto L_0x012f
            if (r6 != r12) goto L_0x0122
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 9835(0x266b, float:1.3782E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x012a
        L_0x0122:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = r6 & 255(0xff, float:3.57E-43)
            char r2 = (char) r2
            r1.HISPj7KHQ7(r2)
        L_0x012a:
            r2 = 1
        L_0x012b:
            r16 = 0
            goto L_0x052e
        L_0x012f:
            if (r6 > r15) goto L_0x0388
            r1 = 4
            switch(r6) {
                case 128: goto L_0x0373;
                case 129: goto L_0x0373;
                case 130: goto L_0x0373;
                case 131: goto L_0x0373;
                case 132: goto L_0x0373;
                case 133: goto L_0x0373;
                case 134: goto L_0x0373;
                case 135: goto L_0x0373;
                case 136: goto L_0x035a;
                case 137: goto L_0x033f;
                case 138: goto L_0x0325;
                case 139: goto L_0x0308;
                case 140: goto L_0x02f1;
                case 141: goto L_0x02ea;
                case 142: goto L_0x013a;
                case 143: goto L_0x02e5;
                case 144: goto L_0x02aa;
                case 145: goto L_0x0241;
                case 146: goto L_0x0216;
                case 147: goto L_0x0135;
                case 148: goto L_0x0135;
                case 149: goto L_0x0135;
                case 150: goto L_0x0135;
                case 151: goto L_0x01a9;
                case 152: goto L_0x013e;
                case 153: goto L_0x013e;
                case 154: goto L_0x013e;
                case 155: goto L_0x013e;
                case 156: goto L_0x013e;
                case 157: goto L_0x013e;
                case 158: goto L_0x013e;
                case 159: goto L_0x013e;
                default: goto L_0x0135;
            }
        L_0x0135:
            java.lang.String r1 = "Invalid C1 command: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r6, r1, r5)
        L_0x013a:
            r4 = 0
        L_0x013b:
            r12 = 1
            goto L_0x0383
        L_0x013e:
            int r6 = r6 + -152
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI[] r2 = r0.cueInfoBuilders
            r17 = r2[r6]
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            r2.OooO0o0(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            boolean r18 = r2.cWbN6pumKk()
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            boolean r19 = r2.cWbN6pumKk()
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            r2.cWbN6pumKk()
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            int r20 = r2.SJowARcXwM(r7)
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            boolean r21 = r2.cWbN6pumKk()
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            int r22 = r2.SJowARcXwM(r10)
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            int r23 = r2.SJowARcXwM(r11)
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            int r25 = r2.SJowARcXwM(r1)
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            int r24 = r2.SJowARcXwM(r1)
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r1.OooO0o0(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r1.SJowARcXwM(r9)
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r1.OooO0o0(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            int r26 = r1.SJowARcXwM(r7)
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            int r27 = r1.SJowARcXwM(r7)
            r17.R7N8DF4OVS(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            int r1 = r0.currentWindow
            if (r1 == r6) goto L_0x013a
            r0.currentWindow = r6
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI[] r1 = r0.cueInfoBuilders
            r1 = r1[r6]
            r0.currentCueInfoBuilder = r1
            goto L_0x013a
        L_0x01a9:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            boolean r1 = r1.SJowARcXwM()
            if (r1 != 0) goto L_0x01b9
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r2 = 32
            r1.OooO0o0(r2)
            goto L_0x013a
        L_0x01b9:
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            int r1 = r1.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            int r2 = r2.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r4 = r0.captionChannelPacketData
            int r4 = r4.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r6 = r0.captionChannelPacketData
            int r6 = r6.SJowARcXwM(r3)
            int r1 = oOOO0O0O.o0Oo0O0O.C4571BsUTWEAMAI.cWbN6pumKk(r2, r4, r6, r1)
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            r2.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            int r2 = r2.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r4 = r0.captionChannelPacketData
            int r4 = r4.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r6 = r0.captionChannelPacketData
            int r6 = r6.SJowARcXwM(r3)
            r12 = 0
            oOOO0O0O.o0Oo0O0O.C4571BsUTWEAMAI.cWbN6pumKk(r2, r4, r6, r12)
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            r2.cWbN6pumKk()
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            r2.cWbN6pumKk()
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            r2.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            r2.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            int r2 = r2.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r4 = r0.captionChannelPacketData
            r4.OooO0o0(r11)
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r4 = r0.currentCueInfoBuilder
            r4.OooO0oO(r1, r2)
            goto L_0x013a
        L_0x0216:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r2 = r0.currentCueInfoBuilder
            boolean r2 = r2.SJowARcXwM()
            if (r2 != 0) goto L_0x0225
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r1.OooO0o0(r14)
            goto L_0x013a
        L_0x0225:
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            r2.OooO0o0(r1)
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            int r1 = r2.SJowARcXwM(r1)
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            r2.OooO0o0(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            r2.SJowARcXwM(r9)
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r2 = r0.currentCueInfoBuilder
            r2.OooO0o0(r1)
            goto L_0x013a
        L_0x0241:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            boolean r1 = r1.SJowARcXwM()
            if (r1 != 0) goto L_0x0250
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r1.OooO0o0(r4)
            goto L_0x013a
        L_0x0250:
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            int r1 = r1.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            int r2 = r2.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r4 = r0.captionChannelPacketData
            int r4 = r4.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r6 = r0.captionChannelPacketData
            int r6 = r6.SJowARcXwM(r3)
            int r1 = oOOO0O0O.o0Oo0O0O.C4571BsUTWEAMAI.cWbN6pumKk(r2, r4, r6, r1)
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            int r2 = r2.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r4 = r0.captionChannelPacketData
            int r4 = r4.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r6 = r0.captionChannelPacketData
            int r6 = r6.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r11 = r0.captionChannelPacketData
            int r11 = r11.SJowARcXwM(r3)
            int r2 = oOOO0O0O.o0Oo0O0O.C4571BsUTWEAMAI.cWbN6pumKk(r4, r6, r11, r2)
            oOOO0O0O.o0Oo0Oo.OooOoOO r4 = r0.captionChannelPacketData
            r4.OooO0o0(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r4 = r0.captionChannelPacketData
            int r4 = r4.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r6 = r0.captionChannelPacketData
            int r6 = r6.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r11 = r0.captionChannelPacketData
            int r11 = r11.SJowARcXwM(r3)
            r12 = 0
            oOOO0O0O.o0Oo0O0O.C4571BsUTWEAMAI.cWbN6pumKk(r4, r6, r11, r12)
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r4 = r0.currentCueInfoBuilder
            r4.OooO0Oo(r1, r2)
            goto L_0x013a
        L_0x02aa:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r2 = r0.currentCueInfoBuilder
            boolean r2 = r2.SJowARcXwM()
            if (r2 != 0) goto L_0x02b9
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r1.OooO0o0(r14)
            goto L_0x013a
        L_0x02b9:
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            r2.SJowARcXwM(r1)
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r1.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r1.SJowARcXwM(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            boolean r1 = r1.cWbN6pumKk()
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            boolean r2 = r2.cWbN6pumKk()
            oOOO0O0O.o0Oo0Oo.OooOoOO r4 = r0.captionChannelPacketData
            r4.SJowARcXwM(r7)
            oOOO0O0O.o0Oo0Oo.OooOoOO r4 = r0.captionChannelPacketData
            r4.SJowARcXwM(r7)
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r4 = r0.currentCueInfoBuilder
            r4.OooO0OO(r1, r2)
            goto L_0x013a
        L_0x02e5:
            r28.OooO0O0()
            goto L_0x013a
        L_0x02ea:
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r1.OooO0o0(r11)
            goto L_0x013a
        L_0x02f1:
            r1 = 1
        L_0x02f2:
            if (r1 > r11) goto L_0x013a
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            boolean r2 = r2.cWbN6pumKk()
            if (r2 == 0) goto L_0x0305
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI[] r2 = r0.cueInfoBuilders
            int r4 = 8 - r1
            r2 = r2[r4]
            r2.OooO0O0()
        L_0x0305:
            int r1 = r1 + 1
            goto L_0x02f2
        L_0x0308:
            r1 = 1
        L_0x0309:
            if (r1 > r11) goto L_0x013a
            oOOO0O0O.o0Oo0Oo.OooOoOO r2 = r0.captionChannelPacketData
            boolean r2 = r2.cWbN6pumKk()
            if (r2 == 0) goto L_0x0322
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI[] r2 = r0.cueInfoBuilders
            int r4 = 8 - r1
            r2 = r2[r4]
            boolean r4 = r2.OooO00o()
            r6 = 1
            r4 = r4 ^ r6
            r2.OooO0o(r4)
        L_0x0322:
            int r1 = r1 + 1
            goto L_0x0309
        L_0x0325:
            r6 = 1
        L_0x0326:
            if (r6 > r11) goto L_0x013a
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            boolean r1 = r1.cWbN6pumKk()
            if (r1 == 0) goto L_0x033b
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI[] r1 = r0.cueInfoBuilders
            int r2 = 8 - r6
            r1 = r1[r2]
            r4 = 0
            r1.OooO0o(r4)
            goto L_0x033c
        L_0x033b:
            r4 = 0
        L_0x033c:
            int r6 = r6 + 1
            goto L_0x0326
        L_0x033f:
            r4 = 0
            r6 = 1
        L_0x0341:
            if (r6 > r11) goto L_0x013b
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            boolean r1 = r1.cWbN6pumKk()
            if (r1 == 0) goto L_0x0356
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI[] r1 = r0.cueInfoBuilders
            int r2 = 8 - r6
            r1 = r1[r2]
            r12 = 1
            r1.OooO0o(r12)
            goto L_0x0357
        L_0x0356:
            r12 = 1
        L_0x0357:
            int r6 = r6 + 1
            goto L_0x0341
        L_0x035a:
            r4 = 0
            r12 = 1
            r6 = r12
        L_0x035d:
            if (r6 > r11) goto L_0x0383
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            boolean r1 = r1.cWbN6pumKk()
            if (r1 == 0) goto L_0x0370
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI[] r1 = r0.cueInfoBuilders
            int r2 = 8 - r6
            r1 = r1[r2]
            r1.BsUTWEAMAI()
        L_0x0370:
            int r6 = r6 + 1
            goto L_0x035d
        L_0x0373:
            r4 = 0
            r12 = 1
            int r6 = r6 + -128
            int r1 = r0.currentWindow
            if (r1 == r6) goto L_0x0383
            r0.currentWindow = r6
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI[] r1 = r0.cueInfoBuilders
            r1 = r1[r6]
            r0.currentCueInfoBuilder = r1
        L_0x0383:
            r16 = r4
            r2 = r12
            goto L_0x052e
        L_0x0388:
            r1 = 255(0xff, float:3.57E-43)
            r4 = 0
            r12 = 1
            if (r6 > r1) goto L_0x0397
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = r6 & 255(0xff, float:3.57E-43)
            char r2 = (char) r2
            r1.HISPj7KHQ7(r2)
            goto L_0x0383
        L_0x0397:
            java.lang.String r1 = "Invalid base command: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r6, r1, r5)
            r16 = r4
            goto L_0x052e
        L_0x03a0:
            r16 = 0
            oOOO0O0O.o0Oo0Oo.OooOoOO r6 = r0.captionChannelPacketData
            int r6 = r6.SJowARcXwM(r11)
            if (r6 > r1) goto L_0x03cb
            if (r6 > r10) goto L_0x03ae
            goto L_0x052e
        L_0x03ae:
            r12 = 15
            if (r6 > r12) goto L_0x03b9
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r1.OooO0o0(r11)
            goto L_0x052e
        L_0x03b9:
            if (r6 > r13) goto L_0x03c2
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r1.OooO0o0(r14)
            goto L_0x052e
        L_0x03c2:
            if (r6 > r1) goto L_0x052e
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r1.OooO0o0(r4)
            goto L_0x052e
        L_0x03cb:
            r1 = 160(0xa0, float:2.24E-43)
            if (r6 > r12) goto L_0x04e0
            r4 = 32
            if (r6 == r4) goto L_0x04d7
            r2 = 33
            if (r6 == r2) goto L_0x04d1
            r1 = 37
            if (r6 == r1) goto L_0x04c9
            r1 = 42
            if (r6 == r1) goto L_0x04c1
            r1 = 44
            if (r6 == r1) goto L_0x04b9
            r1 = 63
            if (r6 == r1) goto L_0x04b1
            r1 = 57
            if (r6 == r1) goto L_0x04a9
            r1 = 58
            if (r6 == r1) goto L_0x04a1
            r1 = 60
            if (r6 == r1) goto L_0x0499
            r1 = 61
            if (r6 == r1) goto L_0x0491
            switch(r6) {
                case 48: goto L_0x0489;
                case 49: goto L_0x0481;
                case 50: goto L_0x0479;
                case 51: goto L_0x0470;
                case 52: goto L_0x0467;
                case 53: goto L_0x045e;
                default: goto L_0x03fa;
            }
        L_0x03fa:
            switch(r6) {
                case 118: goto L_0x0455;
                case 119: goto L_0x044c;
                case 120: goto L_0x0443;
                case 121: goto L_0x043a;
                case 122: goto L_0x0431;
                case 123: goto L_0x0428;
                case 124: goto L_0x041f;
                case 125: goto L_0x0416;
                case 126: goto L_0x040d;
                case 127: goto L_0x0404;
                default: goto L_0x03fd;
            }
        L_0x03fd:
            java.lang.String r1 = "Invalid G2 character: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r6, r1, r5)
            goto L_0x04de
        L_0x0404:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 9484(0x250c, float:1.329E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x040d:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 9496(0x2518, float:1.3307E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x0416:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 9472(0x2500, float:1.3273E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x041f:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 9492(0x2514, float:1.3301E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x0428:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 9488(0x2510, float:1.3296E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x0431:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 9474(0x2502, float:1.3276E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x043a:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 8542(0x215e, float:1.197E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x0443:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 8541(0x215d, float:1.1968E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x044c:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 8540(0x215c, float:1.1967E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x0455:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 8539(0x215b, float:1.1966E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x045e:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 8226(0x2022, float:1.1527E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x0467:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 8221(0x201d, float:1.152E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x0470:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 8220(0x201c, float:1.1519E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x0479:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 8217(0x2019, float:1.1514E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x0481:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 8216(0x2018, float:1.1513E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x0489:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 9608(0x2588, float:1.3464E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x0491:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 8480(0x2120, float:1.1883E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x0499:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 339(0x153, float:4.75E-43)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x04a1:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 353(0x161, float:4.95E-43)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x04a9:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 8482(0x2122, float:1.1886E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x04b1:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 376(0x178, float:5.27E-43)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x04b9:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 338(0x152, float:4.74E-43)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x04c1:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 352(0x160, float:4.93E-43)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x04c9:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 8230(0x2026, float:1.1533E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x04d1:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r2 = r0.currentCueInfoBuilder
            r2.HISPj7KHQ7(r1)
            goto L_0x04de
        L_0x04d7:
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r4 = 32
            r1.HISPj7KHQ7(r4)
        L_0x04de:
            r2 = 1
            goto L_0x052e
        L_0x04e0:
            r4 = 32
            if (r6 > r15) goto L_0x050e
            r1 = 135(0x87, float:1.89E-43)
            if (r6 > r1) goto L_0x04ee
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r1.OooO0o0(r4)
            goto L_0x052e
        L_0x04ee:
            r1 = 143(0x8f, float:2.0E-43)
            if (r6 > r1) goto L_0x04fa
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r4 = 40
            r1.OooO0o0(r4)
            goto L_0x052e
        L_0x04fa:
            if (r6 > r15) goto L_0x052e
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            r1.OooO0o0(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.captionChannelPacketData
            int r1 = r1.SJowARcXwM(r9)
            oOOO0O0O.o0Oo0Oo.OooOoOO r4 = r0.captionChannelPacketData
            int r1 = r1 * r11
            r4.OooO0o0(r1)
            goto L_0x052e
        L_0x050e:
            r4 = 255(0xff, float:3.57E-43)
            if (r6 > r4) goto L_0x0529
            if (r6 != r1) goto L_0x051c
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 13252(0x33c4, float:1.857E-41)
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x051c:
            java.lang.String r1 = "Invalid G3 character: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r6, r1, r5)
            oOOO0O0O.o0Oo0O0O.BsUTWEAMAI r1 = r0.currentCueInfoBuilder
            r2 = 95
            r1.HISPj7KHQ7(r2)
            goto L_0x04de
        L_0x0529:
            java.lang.String r1 = "Invalid extended command: "
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r6, r1, r5)
        L_0x052e:
            r4 = 1
            goto L_0x00ae
        L_0x0531:
            if (r2 == 0) goto L_0x0539
            java.util.List r1 = r28.OooO00o()
            r0.cues = r1
        L_0x0539:
            r1 = 0
            r0.currentDtvCcPacket = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0O0O.C4578cWbN6pumKk.OyIbF7L6XB():void");
    }

    public final OooO0O0 Wja3o2vx62() {
        List<C4567Wja3o2vx62> list = this.cues;
        this.lastCues = list;
        list.getClass();
        return new OooO0O0(list);
    }

    public final boolean cWbN6pumKk() {
        return this.cues != this.lastCues;
    }

    public final void eyd3OXAZgV(C4576SJowARcXwM sJowARcXwM) {
        ByteBuffer byteBuffer = sJowARcXwM.o0000OO;
        byteBuffer.getClass();
        this.ccData.OooOoO0(byteBuffer.array(), byteBuffer.limit());
        while (this.ccData.HISPj7KHQ7() >= 3) {
            int OooOOOo = this.ccData.OooOOOo();
            int i = OooOOOo & 3;
            boolean z = false;
            boolean z2 = (OooOOOo & 4) == 4;
            byte OooOOOo2 = (byte) this.ccData.OooOOOo();
            byte OooOOOo3 = (byte) this.ccData.OooOOOo();
            if ((i == 2 || i == 3) && z2) {
                if (i == 3) {
                    OyIbF7L6XB();
                    int i2 = (OooOOOo2 & 192) >> 6;
                    int i3 = this.previousSequenceNumber;
                    if (!(i3 == -1 || i2 == (i3 + 1) % 4)) {
                        OooO0O0();
                        C4632OooOOOo.R7N8DF4OVS(TAG, "Sequence number discontinuity. previous=" + this.previousSequenceNumber + " current=" + i2);
                    }
                    this.previousSequenceNumber = i2;
                    byte b2 = OooOOOo2 & 63;
                    if (b2 == 0) {
                        b2 = 64;
                    }
                    C4575R7N8DF4OVS r7n8df4ovs = new C4575R7N8DF4OVS(i2, b2);
                    this.currentDtvCcPacket = r7n8df4ovs;
                    r7n8df4ovs.DxDJysLV5r = 1;
                    r7n8df4ovs.eyd3OXAZgV[0] = OooOOOo3;
                } else {
                    if (i == 2) {
                        z = true;
                    }
                    C3607eyd3OXAZgV.OooO00o(z);
                    C4575R7N8DF4OVS r7n8df4ovs2 = this.currentDtvCcPacket;
                    if (r7n8df4ovs2 == null) {
                        C4632OooOOOo.eyd3OXAZgV(TAG, "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                    } else {
                        int i4 = r7n8df4ovs2.DxDJysLV5r;
                        int i5 = i4 + 1;
                        r7n8df4ovs2.DxDJysLV5r = i5;
                        byte[] bArr = r7n8df4ovs2.eyd3OXAZgV;
                        bArr[i4] = OooOOOo2;
                        r7n8df4ovs2.DxDJysLV5r = i4 + 2;
                        bArr[i5] = OooOOOo3;
                    }
                }
                C4575R7N8DF4OVS r7n8df4ovs3 = this.currentDtvCcPacket;
                if (r7n8df4ovs3.DxDJysLV5r == (r7n8df4ovs3.Wja3o2vx62 * 2) - 1) {
                    OyIbF7L6XB();
                }
            }
        }
    }

    public final void flush() {
        super.flush();
        this.cues = null;
        this.lastCues = null;
        this.currentWindow = 0;
        this.currentCueInfoBuilder = this.cueInfoBuilders[0];
        OooO0O0();
        this.currentDtvCcPacket = null;
    }
}
