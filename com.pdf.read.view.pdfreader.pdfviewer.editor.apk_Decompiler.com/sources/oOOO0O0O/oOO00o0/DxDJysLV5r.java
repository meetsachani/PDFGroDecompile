package oOOO0O0O.oOO00o0;

import com.mbridge.msdk.foundation.tools.SameMD5;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.C9193R7N8DF4OVS;

public final class DxDJysLV5r extends C8951HISPj7KHQ7 {
    private static final int DIGEST_LENGTH = 16;
    private static final int S11 = 7;
    private static final int S12 = 12;
    private static final int S13 = 17;
    private static final int S14 = 22;
    private static final int S21 = 5;
    private static final int S22 = 9;
    private static final int S23 = 14;
    private static final int S24 = 20;
    private static final int S31 = 4;
    private static final int S32 = 11;
    private static final int S33 = 16;
    private static final int S34 = 23;
    private static final int S41 = 6;
    private static final int S42 = 10;
    private static final int S43 = 15;
    private static final int S44 = 21;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private int[] X = new int[16];
    private int xOff;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public DxDJysLV5r() {
        /*
            r2 = this;
            org.bouncycastle.crypto.CryptoServicePurpose r0 = org.bouncycastle.crypto.CryptoServicePurpose.ANY
            r2.<init>((org.bouncycastle.crypto.CryptoServicePurpose) r0)
            r1 = 16
            int[] r1 = new int[r1]
            r2.X = r1
            r1 = 64
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOooO(r2, r1, r0)
            oOOO0O0O.oOO00Ooo.C8944OyIbF7L6XB.HISPj7KHQ7()
            r2.reset()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO00o0.DxDJysLV5r.<init>():void");
    }

    public static int OooO0Oo(int i, int i2, int i3) {
        return ((~i) & i3) | (i2 & i);
    }

    public static int OooO0o0(int i, int i2, int i3) {
        return (i & i3) | (i2 & (~i3));
    }

    public final void BsUTWEAMAI(C9193R7N8DF4OVS r7n8df4ovs) {
        OooO0o((DxDJysLV5r) r7n8df4ovs);
    }

    public final int DxDJysLV5r() {
        return 16;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oOO00o0.DxDJysLV5r, oOOO0O0O.oOO00o0.HISPj7KHQ7, oOOO0O0O.oOOO00oO.R7N8DF4OVS] */
    public final C9193R7N8DF4OVS HISPj7KHQ7() {
        ? hISPj7KHQ7 = new C8951HISPj7KHQ7((C8951HISPj7KHQ7) this);
        hISPj7KHQ7.X = new int[16];
        hISPj7KHQ7.OooO0o(this);
        return hISPj7KHQ7;
    }

    public final void OooO00o() {
        int i = this.H1;
        int i2 = this.H2;
        int i3 = this.H3;
        int i4 = this.H4;
        int HISPj7KHQ7 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0Oo(i2, i3, i4) + i, this.X[0], -680876936, 7, i2);
        int HISPj7KHQ72 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0Oo(HISPj7KHQ7, i2, i3) + i4, this.X[1], -389564586, 12, HISPj7KHQ7);
        int HISPj7KHQ73 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0Oo(HISPj7KHQ72, HISPj7KHQ7, i2) + i3, this.X[2], 606105819, 17, HISPj7KHQ72);
        int HISPj7KHQ74 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0Oo(HISPj7KHQ73, HISPj7KHQ72, HISPj7KHQ7) + i2, this.X[3], -1044525330, 22, HISPj7KHQ73);
        int HISPj7KHQ75 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0Oo(HISPj7KHQ74, HISPj7KHQ73, HISPj7KHQ72) + HISPj7KHQ7, this.X[4], -176418897, 7, HISPj7KHQ74);
        int HISPj7KHQ76 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0Oo(HISPj7KHQ75, HISPj7KHQ74, HISPj7KHQ73) + HISPj7KHQ72, this.X[5], 1200080426, 12, HISPj7KHQ75);
        int HISPj7KHQ77 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0Oo(HISPj7KHQ76, HISPj7KHQ75, HISPj7KHQ74) + HISPj7KHQ73, this.X[6], -1473231341, 17, HISPj7KHQ76);
        int HISPj7KHQ78 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0Oo(HISPj7KHQ77, HISPj7KHQ76, HISPj7KHQ75) + HISPj7KHQ74, this.X[7], -45705983, 22, HISPj7KHQ77);
        int HISPj7KHQ79 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0Oo(HISPj7KHQ78, HISPj7KHQ77, HISPj7KHQ76) + HISPj7KHQ75, this.X[8], 1770035416, 7, HISPj7KHQ78);
        int HISPj7KHQ710 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0Oo(HISPj7KHQ79, HISPj7KHQ78, HISPj7KHQ77) + HISPj7KHQ76, this.X[9], -1958414417, 12, HISPj7KHQ79);
        int HISPj7KHQ711 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0Oo(HISPj7KHQ710, HISPj7KHQ79, HISPj7KHQ78) + HISPj7KHQ77, this.X[10], -42063, 17, HISPj7KHQ710);
        int HISPj7KHQ712 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0Oo(HISPj7KHQ711, HISPj7KHQ710, HISPj7KHQ79) + HISPj7KHQ78, this.X[11], -1990404162, 22, HISPj7KHQ711);
        int HISPj7KHQ713 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0Oo(HISPj7KHQ712, HISPj7KHQ711, HISPj7KHQ710) + HISPj7KHQ79, this.X[12], 1804603682, 7, HISPj7KHQ712);
        int HISPj7KHQ714 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0Oo(HISPj7KHQ713, HISPj7KHQ712, HISPj7KHQ711) + HISPj7KHQ710, this.X[13], -40341101, 12, HISPj7KHQ713);
        int HISPj7KHQ715 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0Oo(HISPj7KHQ714, HISPj7KHQ713, HISPj7KHQ712) + HISPj7KHQ711, this.X[14], -1502002290, 17, HISPj7KHQ714);
        int HISPj7KHQ716 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0Oo(HISPj7KHQ715, HISPj7KHQ714, HISPj7KHQ713) + HISPj7KHQ712, this.X[15], 1236535329, 22, HISPj7KHQ715);
        int HISPj7KHQ717 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0o0(HISPj7KHQ716, HISPj7KHQ715, HISPj7KHQ714) + HISPj7KHQ713, this.X[1], -165796510, 5, HISPj7KHQ716);
        int HISPj7KHQ718 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0o0(HISPj7KHQ717, HISPj7KHQ716, HISPj7KHQ715) + HISPj7KHQ714, this.X[6], -1069501632, 9, HISPj7KHQ717);
        int HISPj7KHQ719 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0o0(HISPj7KHQ718, HISPj7KHQ717, HISPj7KHQ716) + HISPj7KHQ715, this.X[11], 643717713, 14, HISPj7KHQ718);
        int HISPj7KHQ720 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0o0(HISPj7KHQ719, HISPj7KHQ718, HISPj7KHQ717) + HISPj7KHQ716, this.X[0], -373897302, 20, HISPj7KHQ719);
        int HISPj7KHQ721 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0o0(HISPj7KHQ720, HISPj7KHQ719, HISPj7KHQ718) + HISPj7KHQ717, this.X[5], -701558691, 5, HISPj7KHQ720);
        int HISPj7KHQ722 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0o0(HISPj7KHQ721, HISPj7KHQ720, HISPj7KHQ719) + HISPj7KHQ718, this.X[10], 38016083, 9, HISPj7KHQ721);
        int HISPj7KHQ723 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0o0(HISPj7KHQ722, HISPj7KHQ721, HISPj7KHQ720) + HISPj7KHQ719, this.X[15], -660478335, 14, HISPj7KHQ722);
        int HISPj7KHQ724 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0o0(HISPj7KHQ723, HISPj7KHQ722, HISPj7KHQ721) + HISPj7KHQ720, this.X[4], -405537848, 20, HISPj7KHQ723);
        int HISPj7KHQ725 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0o0(HISPj7KHQ724, HISPj7KHQ723, HISPj7KHQ722) + HISPj7KHQ721, this.X[9], 568446438, 5, HISPj7KHQ724);
        int HISPj7KHQ726 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0o0(HISPj7KHQ725, HISPj7KHQ724, HISPj7KHQ723) + HISPj7KHQ722, this.X[14], -1019803690, 9, HISPj7KHQ725);
        int HISPj7KHQ727 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0o0(HISPj7KHQ726, HISPj7KHQ725, HISPj7KHQ724) + HISPj7KHQ723, this.X[3], -187363961, 14, HISPj7KHQ726);
        int HISPj7KHQ728 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0o0(HISPj7KHQ727, HISPj7KHQ726, HISPj7KHQ725) + HISPj7KHQ724, this.X[8], 1163531501, 20, HISPj7KHQ727);
        int HISPj7KHQ729 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0o0(HISPj7KHQ728, HISPj7KHQ727, HISPj7KHQ726) + HISPj7KHQ725, this.X[13], -1444681467, 5, HISPj7KHQ728);
        int HISPj7KHQ730 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0o0(HISPj7KHQ729, HISPj7KHQ728, HISPj7KHQ727) + HISPj7KHQ726, this.X[2], -51403784, 9, HISPj7KHQ729);
        int HISPj7KHQ731 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0o0(HISPj7KHQ730, HISPj7KHQ729, HISPj7KHQ728) + HISPj7KHQ727, this.X[7], 1735328473, 14, HISPj7KHQ730);
        int HISPj7KHQ732 = C8900eyd3OXAZgV.HISPj7KHQ7(OooO0o0(HISPj7KHQ731, HISPj7KHQ730, HISPj7KHQ729) + HISPj7KHQ728, this.X[12], -1926607734, 20, HISPj7KHQ731);
        int HISPj7KHQ733 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ729 + ((HISPj7KHQ732 ^ HISPj7KHQ731) ^ HISPj7KHQ730), this.X[5], -378558, 4, HISPj7KHQ732);
        int HISPj7KHQ734 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ730 + ((HISPj7KHQ733 ^ HISPj7KHQ732) ^ HISPj7KHQ731), this.X[8], -2022574463, 11, HISPj7KHQ733);
        int HISPj7KHQ735 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ731 + ((HISPj7KHQ734 ^ HISPj7KHQ733) ^ HISPj7KHQ732), this.X[11], 1839030562, 16, HISPj7KHQ734);
        int HISPj7KHQ736 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ732 + ((HISPj7KHQ735 ^ HISPj7KHQ734) ^ HISPj7KHQ733), this.X[14], -35309556, 23, HISPj7KHQ735);
        int HISPj7KHQ737 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ733 + ((HISPj7KHQ736 ^ HISPj7KHQ735) ^ HISPj7KHQ734), this.X[1], -1530992060, 4, HISPj7KHQ736);
        int HISPj7KHQ738 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ734 + ((HISPj7KHQ737 ^ HISPj7KHQ736) ^ HISPj7KHQ735), this.X[4], 1272893353, 11, HISPj7KHQ737);
        int HISPj7KHQ739 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ735 + ((HISPj7KHQ738 ^ HISPj7KHQ737) ^ HISPj7KHQ736), this.X[7], -155497632, 16, HISPj7KHQ738);
        int HISPj7KHQ740 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ736 + ((HISPj7KHQ739 ^ HISPj7KHQ738) ^ HISPj7KHQ737), this.X[10], -1094730640, 23, HISPj7KHQ739);
        int HISPj7KHQ741 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ737 + ((HISPj7KHQ740 ^ HISPj7KHQ739) ^ HISPj7KHQ738), this.X[13], 681279174, 4, HISPj7KHQ740);
        int HISPj7KHQ742 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ738 + ((HISPj7KHQ741 ^ HISPj7KHQ740) ^ HISPj7KHQ739), this.X[0], -358537222, 11, HISPj7KHQ741);
        int HISPj7KHQ743 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ739 + ((HISPj7KHQ742 ^ HISPj7KHQ741) ^ HISPj7KHQ740), this.X[3], -722521979, 16, HISPj7KHQ742);
        int HISPj7KHQ744 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ740 + ((HISPj7KHQ743 ^ HISPj7KHQ742) ^ HISPj7KHQ741), this.X[6], 76029189, 23, HISPj7KHQ743);
        int HISPj7KHQ745 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ741 + ((HISPj7KHQ744 ^ HISPj7KHQ743) ^ HISPj7KHQ742), this.X[9], -640364487, 4, HISPj7KHQ744);
        int HISPj7KHQ746 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ742 + ((HISPj7KHQ745 ^ HISPj7KHQ744) ^ HISPj7KHQ743), this.X[12], -421815835, 11, HISPj7KHQ745);
        int HISPj7KHQ747 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ743 + ((HISPj7KHQ746 ^ HISPj7KHQ745) ^ HISPj7KHQ744), this.X[15], 530742520, 16, HISPj7KHQ746);
        int HISPj7KHQ748 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ744 + ((HISPj7KHQ747 ^ HISPj7KHQ746) ^ HISPj7KHQ745), this.X[2], -995338651, 23, HISPj7KHQ747);
        int HISPj7KHQ749 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ745 + (((~HISPj7KHQ746) | HISPj7KHQ748) ^ HISPj7KHQ747), this.X[0], -198630844, 6, HISPj7KHQ748);
        int HISPj7KHQ750 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ746 + (((~HISPj7KHQ747) | HISPj7KHQ749) ^ HISPj7KHQ748), this.X[7], 1126891415, 10, HISPj7KHQ749);
        int HISPj7KHQ751 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ747 + (((~HISPj7KHQ748) | HISPj7KHQ750) ^ HISPj7KHQ749), this.X[14], -1416354905, 15, HISPj7KHQ750);
        int HISPj7KHQ752 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ748 + (((~HISPj7KHQ749) | HISPj7KHQ751) ^ HISPj7KHQ750), this.X[5], -57434055, 21, HISPj7KHQ751);
        int HISPj7KHQ753 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ749 + (((~HISPj7KHQ750) | HISPj7KHQ752) ^ HISPj7KHQ751), this.X[12], 1700485571, 6, HISPj7KHQ752);
        int HISPj7KHQ754 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ750 + (((~HISPj7KHQ751) | HISPj7KHQ753) ^ HISPj7KHQ752), this.X[3], -1894986606, 10, HISPj7KHQ753);
        int HISPj7KHQ755 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ751 + (((~HISPj7KHQ752) | HISPj7KHQ754) ^ HISPj7KHQ753), this.X[10], -1051523, 15, HISPj7KHQ754);
        int HISPj7KHQ756 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ752 + (((~HISPj7KHQ753) | HISPj7KHQ755) ^ HISPj7KHQ754), this.X[1], -2054922799, 21, HISPj7KHQ755);
        int HISPj7KHQ757 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ753 + (((~HISPj7KHQ754) | HISPj7KHQ756) ^ HISPj7KHQ755), this.X[8], 1873313359, 6, HISPj7KHQ756);
        int HISPj7KHQ758 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ754 + (((~HISPj7KHQ755) | HISPj7KHQ757) ^ HISPj7KHQ756), this.X[15], -30611744, 10, HISPj7KHQ757);
        int HISPj7KHQ759 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ755 + (((~HISPj7KHQ756) | HISPj7KHQ758) ^ HISPj7KHQ757), this.X[6], -1560198380, 15, HISPj7KHQ758);
        int HISPj7KHQ760 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ756 + (((~HISPj7KHQ757) | HISPj7KHQ759) ^ HISPj7KHQ758), this.X[13], 1309151649, 21, HISPj7KHQ759);
        int HISPj7KHQ761 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ757 + (((~HISPj7KHQ758) | HISPj7KHQ760) ^ HISPj7KHQ759), this.X[4], -145523070, 6, HISPj7KHQ760);
        int HISPj7KHQ762 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ758 + (((~HISPj7KHQ759) | HISPj7KHQ761) ^ HISPj7KHQ760), this.X[11], -1120210379, 10, HISPj7KHQ761);
        int HISPj7KHQ763 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ759 + (((~HISPj7KHQ760) | HISPj7KHQ762) ^ HISPj7KHQ761), this.X[2], 718787259, 15, HISPj7KHQ762);
        int HISPj7KHQ764 = C8900eyd3OXAZgV.HISPj7KHQ7(HISPj7KHQ760 + (((~HISPj7KHQ761) | HISPj7KHQ763) ^ HISPj7KHQ762), this.X[9], -343485551, 21, HISPj7KHQ763);
        this.H1 += HISPj7KHQ761;
        this.H2 += HISPj7KHQ764;
        this.H3 += HISPj7KHQ763;
        this.H4 += HISPj7KHQ762;
        this.xOff = 0;
        int i5 = 0;
        while (true) {
            int[] iArr = this.X;
            if (i5 != iArr.length) {
                iArr[i5] = 0;
                i5++;
            } else {
                return;
            }
        }
    }

    public final void OooO0O0(long j) {
        if (this.xOff > 14) {
            OooO00o();
        }
        int[] iArr = this.X;
        iArr[14] = (int) j;
        iArr[15] = (int) (j >>> 32);
    }

    public final void OooO0OO(int i, byte[] bArr) {
        int[] iArr = this.X;
        int i2 = this.xOff;
        this.xOff = i2 + 1;
        iArr[i2] = C4651Wja3o2vx62.Oooo0(i, bArr);
        if (this.xOff == 16) {
            OooO00o();
        }
    }

    public final void OooO0o(DxDJysLV5r dxDJysLV5r) {
        SJowARcXwM(dxDJysLV5r);
        this.H1 = dxDJysLV5r.H1;
        this.H2 = dxDJysLV5r.H2;
        this.H3 = dxDJysLV5r.H3;
        this.H4 = dxDJysLV5r.H4;
        int[] iArr = dxDJysLV5r.X;
        System.arraycopy(iArr, 0, this.X, 0, iArr.length);
        this.xOff = dxDJysLV5r.xOff;
    }

    public final int R7N8DF4OVS(int i, byte[] bArr) {
        OyIbF7L6XB();
        C4651Wja3o2vx62.OooOoo(this.H1, i, bArr);
        C4651Wja3o2vx62.OooOoo(this.H2, i + 4, bArr);
        C4651Wja3o2vx62.OooOoo(this.H3, i + 8, bArr);
        C4651Wja3o2vx62.OooOoo(this.H4, i + 12, bArr);
        reset();
        return 16;
    }

    public final String eyd3OXAZgV() {
        return SameMD5.TAG;
    }

    public final void reset() {
        super.reset();
        this.H1 = 1732584193;
        this.H2 = -271733879;
        this.H3 = -1732584194;
        this.H4 = 271733878;
        this.xOff = 0;
        int i = 0;
        while (true) {
            int[] iArr = this.X;
            if (i != iArr.length) {
                iArr[i] = 0;
                i++;
            } else {
                return;
            }
        }
    }
}
