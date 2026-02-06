package com.ironsource.adqualitysdk.sdk.i;

import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0.C7453OooOoO0;
import oOOO0O0O.oO00oO0.OooO;
import oOOO0O0O.oO00oO0.OooO0O0;
import oOOO0O0O.oO00oO0.SJowARcXwM;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO0OOOo0.OooOO0O;

public final class ci extends bg {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f1288 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f1289 = 0;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char f1290 = '\u0006';

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char[] f1291 = {'A', 'd', 's', 'e', 't', 'P', 'a', 'y', 'l', 'o', 'p', 'N', 'B', 'n', 'r', 'L', 'i', 'c', 'm', '.', 'v', 'u', 'g', 'V', 'w', 'C', 'h', 'b', 'R', 'F', 'I', 'U', 'T', 'S', 'D', 'E'};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static long f1292 = -8851093706496144865L;

    public ci(String str) {
        super(str);
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ String m2122(SJowARcXwM sJowARcXwM) {
        f1289 = (f1288 + 11) % 128;
        String r2 = m2128(sJowARcXwM);
        int i = f1288 + 13;
        f1289 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ String m2125(C7453OooOoO0 oooOoO0) {
        f1289 = (f1288 + 73) % 128;
        String r1 = m2133(oooOoO0);
        f1289 = (f1288 + 41) % 128;
        return r1;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ String m2132(OooO0O0 oooO0O0) {
        int i = f1288 + 51;
        f1289 = i % 128;
        int i2 = i % 2;
        String r2 = m2127(oooO0O0);
        if (i2 != 0) {
            int i3 = 41 / 0;
        }
        f1289 = (f1288 + 15) % 128;
        return r2;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ SJowARcXwM m2136(C7449OooOo0 oooOo0) {
        int i = f1288 + 119;
        f1289 = i % 128;
        if (i % 2 == 0) {
            return m2130(oooOo0);
        }
        m2130(oooOo0);
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x03bd, code lost:
        return oOOO0O0O.oO0OOOo0.C7850OoooOo0.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x03c0, code lost:
        return com.vungle.ads.internal.ui.VungleActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x03c3, code lost:
        f1289 = (f1288 + 65) % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x03cd, code lost:
        return oOOO0O0O.oO0OOOo0.C7831OooOoo0.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x03ce, code lost:
        return oOOO0O0O.oO0OOOo0.C7829OooOoOO.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x03d1, code lost:
        return oOOO0O0O.oO00oO0.o0000O00.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x03d4, code lost:
        return com.vungle.ads.internal.presenter.MRAIDPresenter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x03d7, code lost:
        return oOOO0O0O.oO0OOOo0.C7822OooOOo0.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x03da, code lost:
        return oOOO0O0O.oO0OOOo0.C7820OooOOOo.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x03dd, code lost:
        return oOOO0O0O.oO0OOOo0.OooOOO.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x03e0, code lost:
        return oOOO0O0O.oO0OOOo0.OooOOO0.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x03e3, code lost:
        return oOOO0O0O.oO00oO0.OooO0O0.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x03e6, code lost:
        return oOOO0O0O.oO0OOOo0.OooO.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x03e9, code lost:
        return oOOO0O0O.oO0OOOo0.C7818OooO0oo.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x03ec, code lost:
        return com.vungle.ads.BaseAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x03ef, code lost:
        return com.vungle.ads.BannerView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x03f2, code lost:
        return com.vungle.ads.BannerAdSize.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x03f5, code lost:
        return oOOO0O0O.oO0OOOo0.OooO00o.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x03f8, code lost:
        return com.vungle.ads.BannerAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x03fb, code lost:
        return oOOO0O0O.oO00oO0.C7453OooOoO0.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x03fe, code lost:
        return oOOO0O0O.oO00oO0.C7449OooOo0.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x0401, code lost:
        return com.vungle.ads.internal.AdInternal.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0404, code lost:
        return oOOO0O0O.oO00oO0.C7439HISPj7KHQ7.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0407, code lost:
        return com.vungle.ads.internal.ui.AdActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0138, code lost:
        if (r0.equals(m2124("䚭䞉뱗䛎䷹ﻅꈤ溧畧홂﫩ᘹ᳻辎퍣㾽쑩朊⯯峝籨貯鍣㑐咰됰뫧굓嶭手앗藢Ԥ਀닡?⪈", -android.os.Process.getGidForName("")).intern()) != false) goto L_0x03b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x017b, code lost:
        if (r0.equals(m2131((byte) (94 - (android.view.ViewConfiguration.getJumpTapTimeout() >> 16)), "\u0004\u0006\u000b\u0006\u0007\u0003Ã", (android.view.ViewConfiguration.getWindowTouchSlop() >> 8) + 7).intern()) != false) goto L_0x017d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x017d, code lost:
        r2 = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x02ba, code lost:
        if (r0.equals(m2131((byte) (69 - android.widget.ExpandableListView.getPackedPositionChild(0)), "\u0002\u000b\u000b\f\u0000\u0015\u0001\u000fº", 9 - (android.view.ViewConfiguration.getScrollDefaultDelay() >> 16)).intern()) != false) goto L_0x02bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x02bc, code lost:
        r2 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x02d6, code lost:
        if (r0.equals(m2124("䬩ߋ趢飕䭠ය駨蛭挧㔣녬?ᮥ岵㈜萼\\཭ꮰ㯩壶脠팲", 1 - (android.os.Process.myPid() >> 22)).intern()) != false) goto L_0x02bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x03ad, code lost:
        if (r0.equals(m2124("西ѳ께褾ﮋဌ냦ꅷ쌂㢿?ꪞ", android.text.TextUtils.getOffsetBefore("", 0) + 1).intern()) != false) goto L_0x02bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x03b2, code lost:
        switch(r2) {
            case 0: goto L_0x0407;
            case 1: goto L_0x0407;
            case 2: goto L_0x0404;
            case 3: goto L_0x0401;
            case 4: goto L_0x03fe;
            case 5: goto L_0x03fb;
            case 6: goto L_0x03f8;
            case 7: goto L_0x03f5;
            case 8: goto L_0x03f2;
            case 9: goto L_0x03ef;
            case 10: goto L_0x03ef;
            case 11: goto L_0x03ec;
            case 12: goto L_0x03e9;
            case 13: goto L_0x03e6;
            case 14: goto L_0x03e3;
            case 15: goto L_0x03e0;
            case 16: goto L_0x03dd;
            case 17: goto L_0x03da;
            case 18: goto L_0x03d7;
            case 19: goto L_0x03d4;
            case 20: goto L_0x03d1;
            case 21: goto L_0x03ce;
            case 22: goto L_0x03c3;
            case 23: goto L_0x03c0;
            case 24: goto L_0x03c0;
            case 25: goto L_0x03bd;
            case 26: goto L_0x03ba;
            case 27: goto L_0x03b7;
            default: goto L_0x03b5;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x03b5, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x03b7, code lost:
        return oOOO0O0O.oO00oOo0.OyIbF7L6XB.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x03ba, code lost:
        return com.vungle.ads.internal.network.VungleApiClient.class;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m2139(java.lang.String r21) {
        /*
            r20 = this;
            r0 = r21
            int r1 = r21.hashCode()
            r5 = 8
            r6 = 21
            r7 = 47
            r8 = 17
            r9 = 6
            r10 = 48
            r11 = 7
            r12 = 9
            r13 = 11
            r14 = 25
            r15 = 2
            r16 = 14
            r17 = 0
            java.lang.String r4 = ""
            r19 = 16
            r2 = 1
            r3 = 0
            switch(r1) {
                case -1836618638: goto L_0x039a;
                case -1791176561: goto L_0x0375;
                case -1560947009: goto L_0x0349;
                case -1494265129: goto L_0x032f;
                case -1435839138: goto L_0x0314;
                case -1179107681: goto L_0x02fa;
                case -609786639: goto L_0x02d9;
                case -498709917: goto L_0x02bf;
                case -498060603: goto L_0x029c;
                case -486531311: goto L_0x0283;
                case -393802555: goto L_0x0250;
                case -43797322: goto L_0x022e;
                case 307971376: goto L_0x0214;
                case 320151695: goto L_0x01ea;
                case 324239304: goto L_0x01c7;
                case 389759008: goto L_0x01ad;
                case 484680813: goto L_0x0180;
                case 870529955: goto L_0x015e;
                case 961844241: goto L_0x013c;
                case 989853769: goto L_0x0125;
                case 1205766784: goto L_0x0102;
                case 1208038126: goto L_0x00e9;
                case 1442693170: goto L_0x00c8;
                case 1505622627: goto L_0x00a2;
                case 1839869899: goto L_0x007b;
                case 1853648591: goto L_0x0062;
                case 1930966324: goto L_0x0049;
                case 1982630644: goto L_0x0028;
                default: goto L_0x0026;
            }
        L_0x0026:
            goto L_0x03b1
        L_0x0028:
            int r1 = android.view.ViewConfiguration.getTapTimeout()
            int r1 = r1 >> 16
            int r1 = 11 - r1
            byte r1 = (byte) r1
            int r2 = android.view.Gravity.getAbsoluteGravity(r3, r3)
            int r2 = r2 + r9
            java.lang.String r3 = "\u0012\f\u0003\u0004\u0001\u0002"
            java.lang.String r1 = m2131(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            r2 = r13
            goto L_0x03b2
        L_0x0049:
            int r1 = android.view.View.resolveSizeAndState(r3, r3, r3)
            int r2 = r2 - r1
            java.lang.String r1 = "؅槿鱋ퟝٓ掕蠛짧⸕嬁ꂰ酴嚔㊫螺룡缔ᆍ"
            java.lang.String r1 = m2124(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            r2 = 26
            goto L_0x03b2
        L_0x0062:
            int r1 = android.view.KeyEvent.getDeadChar(r3, r3)
            int r2 = r2 - r1
            java.lang.String r1 = "㞇ꙁ㡏籫㟅갿Ⰲ打᾽钯ҙ㫞朌ﴵ崋፛亖▼떼"
            java.lang.String r1 = m2124(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            r2 = 13
            goto L_0x03b2
        L_0x007b:
            int r1 = android.view.KeyEvent.normalizeMetaState(r3)
            int r1 = 121 - r1
            byte r1 = (byte) r1
            int r2 = android.view.KeyEvent.getDeadChar(r3, r3)
            int r12 = r12 - r2
            java.lang.String r2 = "\u0001\u0002\u0000\u000b\b\t\n\u0007Ý"
            java.lang.String r1 = m2131(r1, r2, r12)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            int r0 = f1288
            int r0 = r0 + 73
            int r0 = r0 % 128
            f1289 = r0
            r2 = 4
            goto L_0x03b2
        L_0x00a2:
            int r1 = android.text.TextUtils.getCapsMode(r4, r3, r3)
            int r1 = 96 - r1
            byte r1 = (byte) r1
            int r2 = android.widget.ExpandableListView.getPackedPositionChild(r17)
            int r2 = r2 + r8
            java.lang.String r3 = "\u0012\fÎÎ\u0002\u000f\u0001\u0002\u0010\u0011\u0003\u0005\u0001\u000f\u0002\u000f"
            java.lang.String r1 = m2131(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            int r0 = f1289
            int r0 = r0 + r14
            int r0 = r0 % 128
            f1288 = r0
            r2 = r11
            goto L_0x03b2
        L_0x00c8:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            int r1 = r1 + r7
            byte r1 = (byte) r1
            int r2 = android.text.TextUtils.indexOf(r4, r10, r3, r3)
            int r2 = r2 + r6
            java.lang.String r3 = "\u001b\u0017\u0005\u000e\u000f\u0002\u0001\u000f\u0001\u0002\u0010\u0011\u0003\u0005\u0001\u000f\u0002\u000f"
            java.lang.String r1 = m2131(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            r2 = r19
            goto L_0x03b2
        L_0x00e9:
            int r1 = android.view.MotionEvent.axisFromString(r4)
            int r1 = -r1
            java.lang.String r2 = "璌蜺愔헶瓚赐畄쯌岜뗄巹鍊␖?ю뫊ඝӇ"
            java.lang.String r1 = m2124(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            r2 = 27
            goto L_0x03b2
        L_0x0102:
            int r1 = android.view.ViewConfiguration.getPressedStateDuration()
            int r1 = r1 >> 16
            int r1 = r1 + 14
            byte r1 = (byte) r1
            int r2 = android.view.View.combineMeasuredStates(r3, r3)
            int r2 = 14 - r2
            java.lang.String r3 = "\u0012\u0016\u0010\u0013\t\u0002\u0005\f\n\u0016\u0016\u000e\u0001\n"
            java.lang.String r1 = m2131(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            r2 = 23
            goto L_0x03b2
        L_0x0125:
            int r1 = android.os.Process.getGidForName(r4)
            int r1 = -r1
            java.lang.String r3 = "䚭䞉뱗䛎䷹ﻅꈤ溧畧홂﫩ᘹ᳻辎퍣㾽쑩朊⯯峝籨貯鍣㑐咰됰뫧굓嶭手앗藢Ԥ਀닡?⪈"
            java.lang.String r1 = m2124(r3, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            goto L_0x03b2
        L_0x013c:
            int r1 = android.view.KeyEvent.keyCodeFromString(r4)
            int r1 = 1 - r1
            java.lang.String r3 = "筎辅녆쁊笌藻ꔖ?南뵬趪蛺⯓퓥"
            java.lang.String r1 = m2124(r3, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r2
            if (r0 == r2) goto L_0x03b1
            int r0 = f1288
            int r0 = r0 + 43
            int r0 = r0 % 128
            f1289 = r0
            r2 = r12
            goto L_0x03b2
        L_0x015e:
            int r1 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r1 = r1 >> 16
            int r1 = 94 - r1
            byte r1 = (byte) r1
            int r2 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r2 = r2 >> r5
            int r2 = r2 + r11
            java.lang.String r3 = "\u0004\u0006\u000b\u0006\u0007\u0003Ã"
            java.lang.String r1 = m2131(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
        L_0x017d:
            r2 = 5
            goto L_0x03b2
        L_0x0180:
            int r1 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r1 = r1 >> 16
            int r1 = 32 - r1
            byte r1 = (byte) r1
            int r2 = android.graphics.Color.green(r3)
            int r11 = r11 - r2
            java.lang.String r2 = "\u0001\u0002\u0001\u0003\u0003\u0004"
            java.lang.String r1 = m2131(r1, r2, r11)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            int r0 = f1288
            int r0 = r0 + 59
            int r1 = r0 % 128
            f1289 = r1
            int r0 = r0 % r15
            if (r0 == 0) goto L_0x01aa
            goto L_0x017d
        L_0x01aa:
            r2 = r15
            goto L_0x03b2
        L_0x01ad:
            float r1 = android.media.AudioTrack.getMaxVolume()
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            java.lang.String r2 = "ꬌ쨗䴠桴ꭍ쁬套癇茄燨⻃ﮕ酬"
            java.lang.String r1 = m2124(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            r2 = 3
            goto L_0x03b2
        L_0x01c7:
            int r1 = android.text.TextUtils.lastIndexOf(r4, r10)
            int r1 = r1 + 98
            byte r1 = (byte) r1
            long r2 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            int r2 = 14 - r2
            java.lang.String r3 = "\u0012\f\u0003\u0004\u0001\u0002\u0010\u0011\u0003\u0005\u0001\u000f\u0002\u000f"
            java.lang.String r1 = m2131(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            r2 = 12
            goto L_0x03b2
        L_0x01ea:
            int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r1 = r1 >> 16
            int r1 = 33 - r1
            byte r1 = (byte) r1
            int r2 = android.view.KeyEvent.getDeadChar(r3, r3)
            int r2 = r2 + 14
            java.lang.String r3 = "\u001f\f\u0005\u0004\u0014\b\n\u0016\n\u0016\u0007\t\u0001\u0002"
            java.lang.String r1 = m2131(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            int r0 = f1289
            int r0 = r0 + 55
            int r0 = r0 % 128
            f1288 = r0
            r2 = r8
            goto L_0x03b2
        L_0x0214:
            int r1 = android.view.ViewConfiguration.getTapTimeout()
            int r1 = r1 >> 16
            int r1 = r1 + r2
            java.lang.String r2 = "찏ꍒﻟ왱뜂?ﻦ龩롢ꅜ靱옞釯"
            java.lang.String r1 = m2124(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            r2 = r5
            goto L_0x03b2
        L_0x022e:
            int r1 = android.graphics.Color.green(r3)
            int r1 = 111 - r1
            byte r1 = (byte) r1
            int r2 = android.widget.ExpandableListView.getPackedPositionType(r17)
            r3 = 20
            int r3 = r3 - r2
            java.lang.String r2 = "\u0018\u0007\u000e\u001d\u0000\t\u001a\t\u0004\u001b\u0004\t\t\u0007\u000f\u0005\u0015\u0000\u0010\u0001"
            java.lang.String r1 = m2131(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            r2 = r16
            goto L_0x03b2
        L_0x0250:
            long r1 = android.os.SystemClock.elapsedRealtime()
            int r1 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            int r1 = r1 + 61
            byte r1 = (byte) r1
            int r2 = android.view.View.MeasureSpec.getMode(r3)
            r3 = 18
            int r2 = r2 + r3
            java.lang.String r3 = "\u001b\u0004\u001e\f\r\u0002\u0004\u0002\u0001\u0002\u0010\u0011\u0003\u0005\u0001\u000f\u0002\u000f"
            java.lang.String r1 = m2131(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            int r0 = f1289
            int r0 = r0 + 31
            int r1 = r0 % 128
            f1288 = r1
            int r0 = r0 % r15
            if (r0 != 0) goto L_0x0280
            r0 = 104(0x68, float:1.46E-43)
        L_0x027d:
            r2 = r0
            goto L_0x03b2
        L_0x0280:
            r0 = 22
            goto L_0x027d
        L_0x0283:
            int r1 = android.view.View.MeasureSpec.getMode(r3)
            int r1 = r1 + r2
            java.lang.String r2 = "䦗丩ﶴ巨倽켸씲畟࢕랋겋ⳏ℈鸑琘"
            java.lang.String r1 = m2124(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            r2 = 19
            goto L_0x03b2
        L_0x029c:
            r3 = 20
            int r1 = android.widget.ExpandableListView.getPackedPositionChild(r17)
            int r1 = 69 - r1
            byte r1 = (byte) r1
            int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r2 = r2 >> 16
            int r12 = r12 - r2
            java.lang.String r2 = "\u0002\u000b\u000b\f\u0000\u0015\u0001\u000fº"
            java.lang.String r1 = m2131(r1, r2, r12)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
        L_0x02bc:
            r2 = r3
            goto L_0x03b2
        L_0x02bf:
            r3 = 18
            int r1 = android.os.Process.myPid()
            int r1 = r1 >> 22
            int r2 = r2 - r1
            java.lang.String r1 = "䬩ߋ趢飕䭠ය駨蛭挧㔣녬?ᮥ岵㈜萼\\཭ꮰ㯩壶脠팲"
            java.lang.String r1 = m2124(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            goto L_0x02bc
        L_0x02d9:
            int r1 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r1 = r1 >> 16
            int r1 = r1 + 88
            byte r1 = (byte) r1
            int r2 = android.text.TextUtils.indexOf(r4, r10, r3, r3)
            int r2 = r2 + r13
            java.lang.String r3 = "\u001b\u0004\u001e\f\r\u0002\u0004\u0002\u0001\u0002"
            java.lang.String r1 = m2131(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            r2 = r6
            goto L_0x03b2
        L_0x02fa:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            int r2 = r2 - r1
            java.lang.String r1 = "榈⺼ꬭ揢㫬딗쉑孶ቇ뫊"
            java.lang.String r1 = m2124(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            r2 = r14
            goto L_0x03b2
        L_0x0314:
            int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r1 = r1 >> 16
            int r2 = r2 - r1
            java.lang.String r1 = "㨜ꂰ띣⏍㩚꫚ꌱ㷼ሓ鉈讫敱檁﯉툔䳼"
            java.lang.String r1 = m2124(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            r2 = 15
            goto L_0x03b2
        L_0x032f:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            int r2 = r2 - r1
            java.lang.String r1 = "㩒墩ᣒ㨱務ಁቘ橇␆꼬櫆ϛ緊蚦䍂?镎縪鯌꺙⦭豃옔ŵ죏ꗇῚ⅃組㜗퀿秗ᔗ䂯诛噧⺤頡损껳"
            java.lang.String r1 = m2124(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            r2 = 24
            goto L_0x03b2
        L_0x0349:
            int r1 = android.text.TextUtils.indexOf(r4, r4, r3)
            int r1 = r1 + 37
            byte r1 = (byte) r1
            int r2 = android.text.TextUtils.getOffsetBefore(r4, r3)
            int r2 = 25 - r2
            java.lang.String r3 = "\u000f\u000b\u0013\u0014\u0015\u0016\u0010\u0013\t\u0002\u0012\u0007\u0002\u0003\u0012\r\u0007\f\u000f\u0001\u0011\u0014\u000f\u0004"
            java.lang.String r1 = m2131(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            int r0 = f1289
            int r0 = r0 + r14
            int r1 = r0 % 128
            f1288 = r1
            int r0 = r0 % r15
            if (r0 != 0) goto L_0x0372
            r2 = r7
            goto L_0x03b2
        L_0x0372:
            r2 = 10
            goto L_0x03b2
        L_0x0375:
            int r1 = android.view.View.combineMeasuredStates(r3, r3)
            int r2 = r2 - r1
            java.lang.String r1 = "멹솦ㅊ佸먻쯘┚克鉠න৅"
            java.lang.String r1 = m2124(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            int r0 = f1288
            int r0 = r0 + 61
            int r1 = r0 % 128
            f1289 = r1
            int r0 = r0 % r15
            if (r0 == 0) goto L_0x0398
            r2 = 75
            goto L_0x03b2
        L_0x0398:
            r2 = r9
            goto L_0x03b2
        L_0x039a:
            int r1 = android.text.TextUtils.getOffsetBefore(r4, r3)
            int r1 = r1 + r2
            java.lang.String r2 = "西ѳ께褾ﮋဌ냦ꅷ쌂㢿?ꪞ"
            java.lang.String r1 = m2124(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03b1
            goto L_0x02bc
        L_0x03b1:
            r2 = -1
        L_0x03b2:
            switch(r2) {
                case 0: goto L_0x0407;
                case 1: goto L_0x0407;
                case 2: goto L_0x0404;
                case 3: goto L_0x0401;
                case 4: goto L_0x03fe;
                case 5: goto L_0x03fb;
                case 6: goto L_0x03f8;
                case 7: goto L_0x03f5;
                case 8: goto L_0x03f2;
                case 9: goto L_0x03ef;
                case 10: goto L_0x03ef;
                case 11: goto L_0x03ec;
                case 12: goto L_0x03e9;
                case 13: goto L_0x03e6;
                case 14: goto L_0x03e3;
                case 15: goto L_0x03e0;
                case 16: goto L_0x03dd;
                case 17: goto L_0x03da;
                case 18: goto L_0x03d7;
                case 19: goto L_0x03d4;
                case 20: goto L_0x03d1;
                case 21: goto L_0x03ce;
                case 22: goto L_0x03c3;
                case 23: goto L_0x03c0;
                case 24: goto L_0x03c0;
                case 25: goto L_0x03bd;
                case 26: goto L_0x03ba;
                case 27: goto L_0x03b7;
                default: goto L_0x03b5;
            }
        L_0x03b5:
            r0 = 0
            return r0
        L_0x03b7:
            java.lang.Class<oOOO0O0O.oO00oOo0.OyIbF7L6XB> r0 = oOOO0O0O.oO00oOo0.OyIbF7L6XB.class
            return r0
        L_0x03ba:
            java.lang.Class<com.vungle.ads.internal.network.VungleApiClient> r0 = com.vungle.ads.internal.network.VungleApiClient.class
            return r0
        L_0x03bd:
            java.lang.Class<oOOO0O0O.oO0OOOo0.OoooOo0> r0 = oOOO0O0O.oO0OOOo0.C7850OoooOo0.class
            return r0
        L_0x03c0:
            java.lang.Class<com.vungle.ads.internal.ui.VungleActivity> r0 = com.vungle.ads.internal.ui.VungleActivity.class
            return r0
        L_0x03c3:
            int r0 = f1288
            int r0 = r0 + 65
            int r0 = r0 % 128
            f1289 = r0
            java.lang.Class<oOOO0O0O.oO0OOOo0.OooOoo0> r0 = oOOO0O0O.oO0OOOo0.C7831OooOoo0.class
            return r0
        L_0x03ce:
            java.lang.Class<oOOO0O0O.oO0OOOo0.OooOoOO> r0 = oOOO0O0O.oO0OOOo0.C7829OooOoOO.class
            return r0
        L_0x03d1:
            java.lang.Class<oOOO0O0O.oO00oO0.o0000O00> r0 = oOOO0O0O.oO00oO0.o0000O00.class
            return r0
        L_0x03d4:
            java.lang.Class<com.vungle.ads.internal.presenter.MRAIDPresenter> r0 = com.vungle.ads.internal.presenter.MRAIDPresenter.class
            return r0
        L_0x03d7:
            java.lang.Class<oOOO0O0O.oO0OOOo0.OooOOo0> r0 = oOOO0O0O.oO0OOOo0.C7822OooOOo0.class
            return r0
        L_0x03da:
            java.lang.Class<oOOO0O0O.oO0OOOo0.OooOOOo> r0 = oOOO0O0O.oO0OOOo0.C7820OooOOOo.class
            return r0
        L_0x03dd:
            java.lang.Class<oOOO0O0O.oO0OOOo0.OooOOO> r0 = oOOO0O0O.oO0OOOo0.OooOOO.class
            return r0
        L_0x03e0:
            java.lang.Class<oOOO0O0O.oO0OOOo0.OooOOO0> r0 = oOOO0O0O.oO0OOOo0.OooOOO0.class
            return r0
        L_0x03e3:
            java.lang.Class<oOOO0O0O.oO00oO0.OooO0O0> r0 = oOOO0O0O.oO00oO0.OooO0O0.class
            return r0
        L_0x03e6:
            java.lang.Class<oOOO0O0O.oO0OOOo0.OooO> r0 = oOOO0O0O.oO0OOOo0.OooO.class
            return r0
        L_0x03e9:
            java.lang.Class<oOOO0O0O.oO0OOOo0.OooO0oo> r0 = oOOO0O0O.oO0OOOo0.C7818OooO0oo.class
            return r0
        L_0x03ec:
            java.lang.Class<com.vungle.ads.BaseAd> r0 = com.vungle.ads.BaseAd.class
            return r0
        L_0x03ef:
            java.lang.Class<com.vungle.ads.BannerView> r0 = com.vungle.ads.BannerView.class
            return r0
        L_0x03f2:
            java.lang.Class<com.vungle.ads.BannerAdSize> r0 = com.vungle.ads.BannerAdSize.class
            return r0
        L_0x03f5:
            java.lang.Class<oOOO0O0O.oO0OOOo0.OooO00o> r0 = oOOO0O0O.oO0OOOo0.OooO00o.class
            return r0
        L_0x03f8:
            java.lang.Class<com.vungle.ads.BannerAd> r0 = com.vungle.ads.BannerAd.class
            return r0
        L_0x03fb:
            java.lang.Class<oOOO0O0O.oO00oO0.OooOoO0> r0 = oOOO0O0O.oO00oO0.C7453OooOoO0.class
            return r0
        L_0x03fe:
            java.lang.Class<oOOO0O0O.oO00oO0.OooOo0> r0 = oOOO0O0O.oO00oO0.C7449OooOo0.class
            return r0
        L_0x0401:
            java.lang.Class<com.vungle.ads.internal.AdInternal> r0 = com.vungle.ads.internal.AdInternal.class
            return r0
        L_0x0404:
            java.lang.Class<oOOO0O0O.oO00oO0.HISPj7KHQ7> r0 = oOOO0O0O.oO00oO0.C7439HISPj7KHQ7.class
            return r0
        L_0x0407:
            java.lang.Class<com.vungle.ads.internal.ui.AdActivity> r0 = com.vungle.ads.internal.ui.AdActivity.class
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ci.m2139(java.lang.String):java.lang.Class");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ String m2123(o0000O00 o0000o00) {
        f1289 = (f1288 + 41) % 128;
        String r1 = m2129(o0000o00);
        f1288 = (f1289 + 35) % 128;
        return r1;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ OooO m2126(SJowARcXwM sJowARcXwM) {
        f1288 = (f1289 + 73) % 128;
        OooO r1 = m2134(sJowARcXwM);
        f1289 = (f1288 + 61) % 128;
        return r1;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ boolean m2135(o0000O00 o0000o00) {
        int i = f1288 + 73;
        f1289 = i % 128;
        if (i % 2 == 0) {
            return m2137(o0000o00);
        }
        m2137(o0000o00);
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m2141() {
        int i = f1288 + 115;
        f1289 = i % 128;
        if (i % 2 == 0) {
            return m2140().split(m2124("쇓馿乕壪쇾", 1 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())[0];
        }
        try {
            return m2140().split(m2124("쇓馿乕壪쇾", (ViewConfiguration.getWindowTouchSlop() / 71) + 1).intern())[1];
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m2138() {
        HashMap hashMap = new HashMap();
        hashMap.put(m2131((byte) (120 - TextUtils.indexOf("", "", 0)), "\u0015\u0004\u0005\u0001\u0007\u0001\u000e\u0011ì", (KeyEvent.getMaxKeyCode() >> 16) + 9).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2143(List<Object> list, ch chVar) {
                return ci.m2136((C7449OooOo0) list.get(0));
            }
        });
        hashMap.put(m2124("ኮ첈烹ᣔ?滥쳃⁅㙄", 1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2145(List<Object> list, ch chVar) {
                return ci.m2125((C7453OooOoO0) list.get(0));
            }
        });
        hashMap.put(m2131((byte) (MotionEvent.axisFromString("") + 67), "\u0015\u0004\u0001\u001c\u000b\f\u001b\u0002\t\u0018\t\u0002\u001b\u0004\u000b\t\u000b\f\u0000\u0015\u0001\u000f\u0001\"\u0014\u000e", TextUtils.getTrimmedLength("") + 26).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2146(List<Object> list, ch chVar) {
                return ci.m2132((OooO0O0) list.get(0));
            }
        });
        hashMap.put(m2124("⢃呆郙쏾⣤帼蒓?暰갓蕆砒༶", (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2144(List<Object> list, ch chVar) {
                return ci.m2122((SJowARcXwM) list.get(0));
            }
        });
        hashMap.put(m2131((byte) (44 - TextUtils.indexOf("", '0', 0)), "\u0015\u0004\u0005\u0000\t\u0007\u000f\u0005\u0015\u0000\u0010\u0001\u001f\u0000", TextUtils.getOffsetAfter("", 0) + 14).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2142(List<Object> list, ch chVar) {
                return ci.m2123((o0000O00) list.get(0));
            }
        });
        hashMap.put(m2131((byte) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 119), "\u0015\u0004\u0002\"\u0000\u0015\u000b\t\n\u0000\t\u0003\u0004\u0005\n\u0016\u0010\u0013ê", 20 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2147(List<Object> list, ch chVar) {
                return ci.m2126((SJowARcXwM) list.get(0));
            }
        });
        hashMap.put(m2131((byte) (112 - (ViewConfiguration.getScrollBarSize() >> 8)), "\u000e\u0004\u001b\u0004\u001e\f\r\u0002\u0004\u0002\u0016\u0011\u0002\u0004ß", (ViewConfiguration.getWindowTouchSlop() >> 8) + 15).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2148(List<Object> list, ch chVar) {
                return Boolean.valueOf(ci.m2135((o0000O00) list.get(0)));
            }
        });
        int i = f1288 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
        f1289 = i % 128;
        if (i % 2 == 0) {
            return hashMap;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final String m2140() {
        f1288 = (f1289 + 31) % 128;
        try {
            String r0 = hr.m3249().m3252().m3323(OooOO0O.class, m2124("塊䎥鈒誔堔䧦虈钒灪煚꺆찐࢙ᣮ℔쀒", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern());
            f1289 = (f1288 + 43) % 128;
            return r0;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m2133(C7453OooOoO0 oooOoO0) {
        int i = f1288 + 81;
        f1289 = i % 128;
        int i2 = i % 2;
        String appId = oooOoO0.getAppId();
        if (i2 != 0) {
            int i3 = 49 / 0;
        }
        return appId;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static OooO m2134(SJowARcXwM sJowARcXwM) {
        int i = f1288 + 53;
        f1289 = i % 128;
        if (i % 2 == 0) {
            return sJowARcXwM.getTemplateSettings();
        }
        sJowARcXwM.getTemplateSettings();
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static boolean m2137(o0000O00 o0000o00) {
        int i = f1288 + 1;
        f1289 = i % 128;
        if (i % 2 == 0) {
            boolean isRewardedVideo = o0000o00.isRewardedVideo();
            int i2 = f1288 + 103;
            f1289 = i2 % 128;
            if (i2 % 2 == 0) {
                return isRewardedVideo;
            }
            throw null;
        }
        o0000o00.isRewardedVideo();
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2131(byte r8, java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
            monitor-enter(r0)
            char[] r1 = f1291     // Catch:{ all -> 0x001e }
            char r2 = f1290     // Catch:{ all -> 0x001e }
            char[] r3 = new char[r10]     // Catch:{ all -> 0x001e }
            int r4 = r10 % 2
            if (r4 == 0) goto L_0x0021
            int r10 = r10 + -1
            char r4 = r9[r10]     // Catch:{ all -> 0x001e }
            int r4 = r4 - r8
            char r4 = (char) r4     // Catch:{ all -> 0x001e }
            r3[r10] = r4     // Catch:{ all -> 0x001e }
            goto L_0x0021
        L_0x001e:
            r8 = move-exception
            goto L_0x00e8
        L_0x0021:
            r4 = 1
            if (r10 <= r4) goto L_0x00e1
            r5 = 0
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
        L_0x0027:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            if (r5 >= r10) goto L_0x00e1
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2369 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2367 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x004f
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x004f:
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x0092
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x0092:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x00c1
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x00c1:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
        L_0x00d9:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + 2
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
            goto L_0x0027
        L_0x00e1:
            java.lang.String r8 = new java.lang.String     // Catch:{ all -> 0x001e }
            r8.<init>(r3)     // Catch:{ all -> 0x001e }
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            return r8
        L_0x00e8:
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ci.m2131(byte, java.lang.String, int):java.lang.String");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2124(java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
            monitor-enter(r0)
            long r1 = f1292     // Catch:{ all -> 0x0034 }
            char[] r9 = com.ironsource.adqualitysdk.sdk.i.f.m2954(r1, r9, r10)     // Catch:{ all -> 0x0034 }
            r10 = 4
            com.ironsource.adqualitysdk.sdk.i.f.f1976 = r10     // Catch:{ all -> 0x0034 }
        L_0x0014:
            int r1 = com.ironsource.adqualitysdk.sdk.i.f.f1976     // Catch:{ all -> 0x0034 }
            int r2 = r9.length     // Catch:{ all -> 0x0034 }
            if (r1 >= r2) goto L_0x0036
            int r2 = r1 + -4
            com.ironsource.adqualitysdk.sdk.i.f.f1975 = r2     // Catch:{ all -> 0x0034 }
            char r3 = r9[r1]     // Catch:{ all -> 0x0034 }
            int r4 = r1 % 4
            char r4 = r9[r4]     // Catch:{ all -> 0x0034 }
            r3 = r3 ^ r4
            long r3 = (long) r3     // Catch:{ all -> 0x0034 }
            long r5 = (long) r2     // Catch:{ all -> 0x0034 }
            long r7 = f1292     // Catch:{ all -> 0x0034 }
            long r5 = r5 * r7
            long r2 = r3 ^ r5
            int r2 = (int) r2     // Catch:{ all -> 0x0034 }
            char r2 = (char) r2     // Catch:{ all -> 0x0034 }
            r9[r1] = r2     // Catch:{ all -> 0x0034 }
            int r1 = r1 + 1
            com.ironsource.adqualitysdk.sdk.i.f.f1976 = r1     // Catch:{ all -> 0x0034 }
            goto L_0x0014
        L_0x0034:
            r9 = move-exception
            goto L_0x003f
        L_0x0036:
            java.lang.String r1 = new java.lang.String     // Catch:{ all -> 0x0034 }
            int r2 = r9.length     // Catch:{ all -> 0x0034 }
            int r2 = r2 - r10
            r1.<init>(r9, r10, r2)     // Catch:{ all -> 0x0034 }
            monitor-exit(r0)     // Catch:{ all -> 0x0034 }
            return r1
        L_0x003f:
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ci.m2124(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static SJowARcXwM m2130(C7449OooOo0 oooOo0) {
        f1288 = (f1289 + 7) % 128;
        SJowARcXwM adUnit = oooOo0.adUnit();
        f1289 = (f1288 + 93) % 128;
        return adUnit;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m2127(OooO0O0 oooO0O0) {
        int i = f1289 + 51;
        f1288 = i % 128;
        int i2 = i % 2;
        String url = oooO0O0.getUrl();
        if (i2 == 0) {
            int i3 = 49 / 0;
        }
        return url;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m2128(SJowARcXwM sJowARcXwM) {
        int i = f1289 + 109;
        f1288 = i % 128;
        if (i % 2 != 0) {
            String campaign = sJowARcXwM.getCampaign();
            int i2 = f1288 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
            f1289 = i2 % 128;
            if (i2 % 2 == 0) {
                return campaign;
            }
            throw null;
        }
        sJowARcXwM.getCampaign();
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m2129(o0000O00 o0000o00) {
        f1288 = (f1289 + 11) % 128;
        String referenceId = o0000o00.getReferenceId();
        int i = f1289 + 119;
        f1288 = i % 128;
        if (i % 2 == 0) {
            int i2 = 80 / 0;
        }
        return referenceId;
    }
}
