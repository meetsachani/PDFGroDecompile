package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.warren.VungleApiClient;
import com.vungle.warren.model.Advertisement;
import com.vungle.warren.model.Placement;
import com.vungle.warren.persistence.Repository;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class cd extends bg {

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f1241 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f1242 = 0;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static long f1243 = 1302285000612553467L;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char[] f1244 = {';', 'V', 'u', 'n', 'g', 'l', 'e', 'A', 'c', 't', 'i', 'v', 'y', 'o', 'm', '.', 'w', 'a', 'r', 'W', 'b', 'P', 'd', 'C', 'k', 'R', 'p', 's', 'L', 'M', 'I', 'D', 'F', 'B', 'N', '<'};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static char f1245 = '\u0006';

    /* renamed from: ﻐ  reason: contains not printable characters */
    private String f1246;

    public cd(String str) {
        super(str);
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static String m2032() {
        f1242 = (f1241 + 17) % 128;
        Class r1 = m2033();
        hr.m3249().m3251();
        try {
            for (Field field : hr.m3249().m3251().m3222(r1, ho.m3216().m3244(String.class).m3243(8).m3247(16).m3245())) {
                String str = (String) field.get((Object) null);
                if (!str.startsWith(m2036("솰茄沯挾욜萹枥劧᠟ﮜ笙?氈", 1 - TextUtils.indexOf("", "", 0, 0)).intern())) {
                    int i = f1241 + 103;
                    f1242 = i % 128;
                    if (i % 2 != 0) {
                        if (str.startsWith(m2036("䄂雲䅔灅᡺㑼㗝쪂롰ꇣ法嚵ⱈⷯ", 1 << KeyEvent.getDeadChar(0, 1)).intern())) {
                        }
                    } else if (!str.startsWith(m2036("䄂雲䅔灅᡺㑼㗝쪂롰ꇣ法嚵ⱈⷯ", KeyEvent.getDeadChar(0, 0) + 1).intern())) {
                    }
                    f1241 = (f1242 + 103) % 128;
                }
                String str2 = str.split(m2041((byte) (97 - TextUtils.indexOf("", '0', 0, 0)), "", Color.argb(0, 0, 0, 0) + 1).intern())[0];
                f1242 = (f1241 + 9) % 128;
                return str2;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static Map<String, String> m2034(Advertisement advertisement) {
        int i = f1241 + 61;
        f1242 = i % 128;
        if (i % 2 == 0) {
            return advertisement.getDownloadableUrls();
        }
        advertisement.getDownloadableUrls();
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static String m2035(Advertisement advertisement) {
        f1241 = (f1242 + 63) % 128;
        String campaign = advertisement.getCampaign();
        f1241 = (f1242 + 53) % 128;
        return campaign;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ Placement m2039(Repository repository, String str) {
        int i = f1242 + 109;
        f1241 = i % 128;
        if (i % 2 != 0) {
            return m2037(repository, str);
        }
        m2037(repository, str);
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ Map m2042(Advertisement advertisement) {
        f1242 = (f1241 + 1) % 128;
        Map<String, String> r2 = m2034(advertisement);
        int i = f1241 + 37;
        f1242 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ String m2044(Advertisement advertisement) {
        int i = f1242 + 65;
        f1241 = i % 128;
        if (i % 2 != 0) {
            String r2 = m2035(advertisement);
            int i2 = f1242 + 17;
            f1241 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 96 / 0;
            }
            return r2;
        }
        m2035(advertisement);
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m2046() {
        HashMap hashMap = new HashMap();
        hashMap.put(m2041((byte) (TextUtils.getCapsMode("", 0, 0) + 28), "\u0000\n\u000f\u001b\u000b\u0017\t\u0007\f\b\t\u000f", (ViewConfiguration.getWindowTouchSlop() >> 8) + 12).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2050(List<Object> list, ch chVar) {
                return cd.m2039((Repository) list.get(0), (String) list.get(1));
            }
        });
        hashMap.put(m2036("ᾍ?Ⱥ봅龸桳ㄏ஋皓ꔨ螠ʉ䁝奖", Drawable.resolveOpacity(0, 0) + 1).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2054(List<Object> list, ch chVar) {
                return Boolean.valueOf(cd.m2043((Placement) list.get(0)));
            }
        });
        hashMap.put(m2036("렸鐤롟䪱鳞㚺༳瑮㎰몎鬲꾋⺒ᜋ鱞ᮘ", (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2051(List<Object> list, ch chVar) {
                return cd.m2040((Advertisement) list.get(0));
            }
        });
        hashMap.put(m2036("采醠诖ꘃ啦칔亱ᩊ?婄튿虶䵌홶", TextUtils.indexOf("", "", 0) + 1).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2052(List<Object> list, ch chVar) {
                return cd.m2044((Advertisement) list.get(0));
            }
        });
        hashMap.put(m2036("軑殠躶斱臋줾″楾Ւ䔰됽饦턒㠛腣⵷⵳豮ഫꄓ륧ၤ", (ViewConfiguration.getTapTimeout() >> 16) + 1).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2053(List<Object> list, ch chVar) {
                return cd.m2042((Advertisement) list.get(0));
            }
        });
        f1241 = (f1242 + 81) % 128;
        return hashMap;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static Class m2033() {
        Class<VungleApiClient> cls;
        int i = f1242 + 83;
        int i2 = i % 128;
        f1241 = i2;
        if (i % 2 == 0) {
            cls = VungleApiClient.class;
            int i3 = 68 / 0;
        } else {
            cls = VungleApiClient.class;
        }
        f1242 = (i2 + 75) % 128;
        return cls;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2036(java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
            monitor-enter(r0)
            long r1 = f1243     // Catch:{ all -> 0x0034 }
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
            long r7 = f1243     // Catch:{ all -> 0x0034 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cd.m2036(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ String m2040(Advertisement advertisement) {
        int i = f1242 + 95;
        f1241 = i % 128;
        if (i % 2 != 0) {
            return m2038(advertisement);
        }
        m2038(advertisement);
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ boolean m2043(Placement placement) {
        int i = f1242 + 61;
        f1241 = i % 128;
        int i2 = i % 2;
        boolean r2 = m2045(placement);
        if (i2 == 0) {
            int i3 = 84 / 0;
        }
        f1242 = (f1241 + 65) % 128;
        return r2;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m2049() {
        f1242 = (f1241 + 53) % 128;
        String r0 = m2048();
        if (r0 == null) {
            return null;
        }
        int i = f1241 + 55;
        f1242 = i % 128;
        String str = i % 2 != 0 ? r0.split(m2036("鵥૪鵊縉", 0 % (ViewConfiguration.getLongPressTimeout() * 70)).intern())[1] : r0.split(m2036("鵥૪鵊縉", (ViewConfiguration.getLongPressTimeout() >> 16) + 1).intern())[1];
        int i2 = f1242 + 5;
        f1241 = i2 % 128;
        if (i2 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0479, code lost:
        switch(r2) {
            case 0: goto L_0x04cf;
            case 1: goto L_0x04cc;
            case 2: goto L_0x04cc;
            case 3: goto L_0x04c9;
            case 4: goto L_0x04c9;
            case 5: goto L_0x04c6;
            case 6: goto L_0x04c3;
            case 7: goto L_0x04c0;
            case 8: goto L_0x04bd;
            case 9: goto L_0x04ba;
            case 10: goto L_0x04b7;
            case 11: goto L_0x04b4;
            case 12: goto L_0x04b1;
            case 13: goto L_0x04ae;
            case 14: goto L_0x04ab;
            case 15: goto L_0x04a8;
            case 16: goto L_0x04a5;
            case 17: goto L_0x04a2;
            case 18: goto L_0x049f;
            case 19: goto L_0x049c;
            case 20: goto L_0x0499;
            case 21: goto L_0x0496;
            case 22: goto L_0x0493;
            case 23: goto L_0x0490;
            case 24: goto L_0x048d;
            case 25: goto L_0x048a;
            case 26: goto L_0x0487;
            case 27: goto L_0x0484;
            case 28: goto L_0x0484;
            case 29: goto L_0x0481;
            case 30: goto L_0x0481;
            case 31: goto L_0x047e;
            case 32: goto L_0x047e;
            default: goto L_0x047c;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x047c, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x047e, code lost:
        return com.vungle.warren.ui.view.VungleNativeView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0481, code lost:
        return com.vungle.warren.ui.view.VungleBannerView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x0484, code lost:
        return com.vungle.warren.VungleBanner.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0487, code lost:
        return com.vungle.warren.AdActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x048a, code lost:
        return com.vungle.warren.ui.contract.AdContract.AdvertisementPresenter.EventListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x048d, code lost:
        return com.vungle.warren.ui.view.WebViewAPI.MRAIDDelegate.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0490, code lost:
        return com.vungle.warren.ui.view.MRAIDAdView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0493, code lost:
        return com.vungle.warren.ui.view.WebViewAPI.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0496, code lost:
        return com.vungle.warren.ui.contract.WebAdContract.WebAdPresenter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x0499, code lost:
        return com.vungle.warren.ui.contract.WebAdContract.WebAdView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x049c, code lost:
        return com.vungle.warren.AdvertisementPresentationFactory.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x049f, code lost:
        return com.vungle.warren.ui.contract.AdContract.AdvertisementPresenter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x04a2, code lost:
        return com.vungle.warren.ui.presenter.MRAIDAdPresenter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x04a5, code lost:
        return com.vungle.warren.ui.presenter.LocalAdPresenter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x04a8, code lost:
        return com.vungle.warren.ui.contract.LocalAdContract.LocalPresenter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x04ab, code lost:
        return com.vungle.warren.ui.contract.LocalAdContract.LocalView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x04ae, code lost:
        return com.vungle.warren.ui.view.LocalAdView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x04b1, code lost:
        return com.vungle.warren.ui.contract.LocalAdContract.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x04b4, code lost:
        return com.vungle.warren.ui.contract.AdContract.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x04b7, code lost:
        return com.vungle.warren.persistence.Repository.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x04ba, code lost:
        return com.vungle.warren.PlayAdCallback.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x04bd, code lost:
        return com.vungle.warren.model.Report.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x04c0, code lost:
        return com.vungle.warren.ui.view.VungleWebClient.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x04c3, code lost:
        return com.vungle.warren.model.Placement.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x04c6, code lost:
        return com.vungle.warren.model.Advertisement.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x04c9, code lost:
        return com.vungle.warren.ui.VungleWebViewActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x04cc, code lost:
        return com.vungle.warren.ui.VungleActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x04cf, code lost:
        return com.vungle.warren.Vungle.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x015c, code lost:
        if (r0.equals(m2036("넆點녋쁇㱷藰᠃㪮끽ᇀ萊ꚻ⑪鷨ኧ", 1 - (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern()) != false) goto L_0x0479;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x017b, code lost:
        if (r0.equals(m2041((byte) (android.view.View.resolveSizeAndState(0, 0, 0) + 34), "\u0007\u000e\u000f\u0010\b\u0005\u0004\u0005\u0000\u000b\u0010\u0011\f\u0017\u0018\f\t\u0015\u0004\b\r\u0003\u0003\u0004\u0005\u0000\u0007\b\t\n\u000b\u0006\u000b\n", 35 - android.graphics.drawable.Drawable.resolveOpacity(0, 0)).intern()) != false) goto L_0x017d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x017d, code lost:
        r2 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0196, code lost:
        if (r0.equals(m2036("ힲ䏭퟾୹鯒们獂尲浜?쀝", (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1).intern()) != false) goto L_0x0198;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0198, code lost:
        r2 = 14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x01c3, code lost:
        r2 = 11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x006d, code lost:
        r2 = 9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x03cf, code lost:
        if (r0.equals(m2036("料ᦩ旕┎⻦묽悛왶㜏婭爨ꌟ碷", -16777215 - android.graphics.Color.rgb(0, 0, 0)).intern()) != false) goto L_0x03d1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x03d1, code lost:
        r2 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0403, code lost:
        if (r0.equals(m2036("ڳꍧۡ璠폞ǹㄦ㭀购跴", android.text.TextUtils.getTrimmedLength("") + 1).intern()) != false) goto L_0x03d1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0424, code lost:
        if (r0.equals(m2041((byte) (48 - (android.widget.ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1))), "\u0007\u000e\u000f\u0010\b\u0005\u0004\u0005\u0000\u000b\u0010\u0011\f\u0017\u0018\f\t\u0015\u0004\b\u0011\t\u000b\u0007\u0011\u0010\u0002\u0003\u0004\u0005\u0000\u000b#\u000f\f\u0018\u0004\u0007\n\f", android.view.View.MeasureSpec.getSize(0) + 42).intern()) != false) goto L_0x0479;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m2047(java.lang.String r21) {
        /*
            r20 = this;
            r0 = r21
            int r1 = f1242
            int r1 = r1 + 97
            int r1 = r1 % 128
            f1241 = r1
            int r1 = r21.hashCode()
            r2 = 24
            r3 = 13
            r4 = 21
            r6 = 32
            r9 = 4
            r10 = 15
            r11 = 48
            r12 = 7
            r14 = 9
            r15 = 14
            r16 = 0
            r18 = 2
            r5 = 0
            r19 = 16
            java.lang.String r7 = ""
            r13 = 1
            r8 = 0
            switch(r1) {
                case -2075872274: goto L_0x0448;
                case -2012803321: goto L_0x0427;
                case -1853707364: goto L_0x0406;
                case -1850654380: goto L_0x03ee;
                case -1836618638: goto L_0x03d4;
                case -1740904301: goto L_0x03b9;
                case -1721428911: goto L_0x0398;
                case -1057659822: goto L_0x037c;
                case -965507231: goto L_0x0357;
                case -899612152: goto L_0x032f;
                case -828205665: goto L_0x0307;
                case -747599243: goto L_0x02e6;
                case -498060603: goto L_0x02c0;
                case -350701718: goto L_0x029c;
                case -92732536: goto L_0x0275;
                case 156342925: goto L_0x0254;
                case 315438882: goto L_0x023b;
                case 332396988: goto L_0x0217;
                case 505165239: goto L_0x01f1;
                case 670892517: goto L_0x01ca;
                case 746354589: goto L_0x019b;
                case 798818448: goto L_0x0181;
                case 1033471823: goto L_0x0160;
                case 1110462460: goto L_0x0147;
                case 1205766784: goto L_0x0125;
                case 1208038126: goto L_0x010d;
                case 1230133745: goto L_0x00ef;
                case 1461477995: goto L_0x00ce;
                case 1611471226: goto L_0x00ab;
                case 1731532800: goto L_0x0089;
                case 1766407901: goto L_0x0070;
                case 1777696764: goto L_0x0049;
                case 1861686093: goto L_0x0030;
                default: goto L_0x002e;
            }
        L_0x002e:
            goto L_0x0478
        L_0x0030:
            int r1 = android.view.View.resolveSizeAndState(r8, r8, r8)
            int r1 = r1 + r13
            java.lang.String r2 = "왕箼옔릘곧?ﰭ䑹䷗唯栈?퇮섛걯旵㵵假†꥾챍됣綤╎롤ࠞ膍配㒃鳭ᕄලꂆყ饇"
            java.lang.String r1 = m2036(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            r2 = 18
            goto L_0x0479
        L_0x0049:
            int r1 = android.view.KeyEvent.getDeadChar(r8, r8)
            int r1 = r1 + 56
            byte r1 = (byte) r1
            int r2 = android.text.TextUtils.getTrimmedLength(r7)
            int r15 = r15 - r2
            java.lang.String r2 = "\u0017\u0003\f\r\n\u0013\u001d\u0017¤¤\u0017\u000e\u0006\u001a"
            java.lang.String r1 = m2041(r1, r2, r15)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r13
            if (r0 == r13) goto L_0x0478
            int r0 = f1241
            int r0 = r0 + r12
            int r0 = r0 % 128
            f1242 = r0
        L_0x006d:
            r2 = r14
            goto L_0x0479
        L_0x0070:
            int r1 = android.text.TextUtils.indexOf(r7, r11)
            int r1 = -r1
            java.lang.String r2 = "줾镟쥨ﮆ᥊㟑븞䊾믝⨦淶?⿢꘭᧱"
            java.lang.String r1 = m2036(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            r2 = 27
            goto L_0x0479
        L_0x0089:
            int r1 = android.view.View.MeasureSpec.getMode(r8)
            int r1 = 100 - r1
            byte r1 = (byte) r1
            int r2 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r2 = r2 >> 16
            int r10 = r10 - r2
            java.lang.String r2 = "\u0019\u0010\u000b\u000e\u0001\u000b\u0017\u0012\u000f\u0001\u0006\u0015\u000e\u000bØ"
            java.lang.String r1 = m2041(r1, r2, r10)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            r2 = 12
            goto L_0x0479
        L_0x00ab:
            float r1 = android.view.ViewConfiguration.getScrollFriction()
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            int r1 = r1 + 40
            byte r1 = (byte) r1
            int r2 = android.text.TextUtils.indexOf(r7, r7, r8, r8)
            int r2 = r2 + 16
            java.lang.String r3 = "\u0019\u0010\u000b\u000e\u0001\u000b\u0017\u0016\u0018\f\u0018\t\t\u000f\f\u0018"
            java.lang.String r1 = m2041(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            r2 = r19
            goto L_0x0479
        L_0x00ce:
            int r1 = android.view.Gravity.getAbsoluteGravity(r8, r8)
            int r1 = 70 - r1
            byte r1 = (byte) r1
            int r2 = android.view.KeyEvent.normalizeMetaState(r8)
            int r6 = r6 - r2
            java.lang.String r2 = "\n\u0013\u0006\u0007\u0015\u0006\t\u001c\b\f\t\u0000\u000f\u001b\u0018\f\u0018\t\t\u000f\u000f\u000b\u0007\u0010\u0002!\u000e\u000b\u0007\u000f\u0018\u0012"
            java.lang.String r1 = m2041(r1, r2, r6)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r13
            if (r0 == r13) goto L_0x0478
            r2 = 19
            goto L_0x0479
        L_0x00ef:
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r1 = r1 >> 16
            int r1 = 1 - r1
            java.lang.String r2 = "姵䘮妢鏼懈홨襸퉽梙䉬ᕰ乞ﲘ친慵穀ã"
            java.lang.String r1 = m2036(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r13
            if (r0 == 0) goto L_0x010a
            goto L_0x0478
        L_0x010a:
            r2 = r4
            goto L_0x0479
        L_0x010d:
            int r1 = android.text.TextUtils.indexOf(r7, r11)
            int r1 = -r1
            java.lang.String r2 = "む綢ブ㭘鍄?绀篒묀匠✺윲曺鏤錡㭳튖"
            java.lang.String r1 = m2036(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            r2 = r12
            goto L_0x0479
        L_0x0125:
            int r1 = android.widget.ExpandableListView.getPackedPositionType(r16)
            int r9 = r9 - r1
            byte r1 = (byte) r9
            long r4 = android.os.SystemClock.currentThreadTimeMillis()
            r6 = -1
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            int r2 = r2 + r3
            java.lang.String r3 = "\u0002\u0003\u0004\u0005\u0000\u000b\b\t\n\u000b\u0006\u000b\u0006\u000f"
            java.lang.String r1 = m2041(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            r2 = r13
            goto L_0x0479
        L_0x0147:
            float r1 = android.util.TypedValue.complexToFraction(r8, r5, r5)
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            int r13 = r13 - r1
            java.lang.String r1 = "넆點녋쁇㱷藰᠃㪮끽ᇀ萊ꚻ⑪鷨ኧ"
            java.lang.String r1 = m2036(r1, r13)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            goto L_0x0479
        L_0x0160:
            int r1 = android.view.View.resolveSizeAndState(r8, r8, r8)
            int r1 = r1 + 34
            byte r1 = (byte) r1
            int r2 = android.graphics.drawable.Drawable.resolveOpacity(r8, r8)
            int r2 = 35 - r2
            java.lang.String r3 = "\u0007\u000e\u000f\u0010\b\u0005\u0004\u0005\u0000\u000b\u0010\u0011\f\u0017\u0018\f\t\u0015\u0004\b\r\u0003\u0003\u0004\u0005\u0000\u0007\b\t\n\u000b\u0006\u000b\n"
            java.lang.String r1 = m2041(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
        L_0x017d:
            r2 = r18
            goto L_0x0479
        L_0x0181:
            float r1 = android.util.TypedValue.complexToFraction(r8, r5, r5)
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            int r1 = r1 + r13
            java.lang.String r2 = "ힲ䏭퟾୹鯒们獂尲浜?쀝"
            java.lang.String r1 = m2036(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
        L_0x0198:
            r2 = r15
            goto L_0x0479
        L_0x019b:
            int r1 = android.graphics.Color.alpha(r8)
            int r1 = 105 - r1
            byte r1 = (byte) r1
            int r2 = android.view.View.resolveSize(r8, r8)
            int r2 = r2 + r15
            java.lang.String r3 = "\u0019\u0010\u000b\u000e\u0003\u0017\u0018\f\u0018\t\t\u000f\f\u0018"
            java.lang.String r1 = m2041(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            int r0 = f1242
            int r0 = r0 + 69
            int r1 = r0 % 128
            f1241 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x01c7
        L_0x01c3:
            r2 = 11
            goto L_0x0479
        L_0x01c7:
            r2 = r10
            goto L_0x0479
        L_0x01ca:
            long r1 = android.widget.ExpandableListView.getPackedPositionForGroup(r8)
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            int r1 = r1 + r13
            java.lang.String r2 = "ꪄ佑꫅?ꑆ㐇ℚ懂き꠽봹뱭?ऴ"
            java.lang.String r1 = m2036(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            int r0 = f1241
            int r0 = r0 + 103
            int r1 = r0 % 128
            f1242 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x01ee
            goto L_0x017d
        L_0x01ee:
            r2 = 5
            goto L_0x0479
        L_0x01f1:
            int r1 = android.view.KeyEvent.normalizeMetaState(r8)
            int r1 = r1 + 63
            byte r1 = (byte) r1
            int r2 = android.widget.ExpandableListView.getPackedPositionGroup(r16)
            int r2 = r2 + r4
            java.lang.String r3 = "\u0002\u0003\u0004\u0005\u0000\u000b\u0012\u0007\u0013\u0002\u000b\u0007\r\n\t\n\u000b\u0006\u000b\n¸"
            java.lang.String r1 = m2041(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            int r0 = f1241
            int r0 = r0 + r10
            int r0 = r0 % 128
            f1242 = r0
            r2 = 3
            goto L_0x0479
        L_0x0217:
            int r1 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r1 = r1 >> 16
            int r1 = 29 - r1
            byte r1 = (byte) r1
            int r3 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r2 = r3 >> 24
            int r2 = r2 + r14
            java.lang.String r3 = "\u0012\u0007\u0013\b\u0013\u0004\u000b\u0007"
            java.lang.String r1 = m2041(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            r2 = 20
            goto L_0x0479
        L_0x023b:
            int r1 = android.text.TextUtils.getOffsetAfter(r7, r8)
            int r13 = r13 - r1
            java.lang.String r1 = "ⴎ쎁ⵘꕎ意உꚎ瓮鞣㪸礼躜蕗䲑濝"
            java.lang.String r1 = m2036(r1, r13)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            r2 = 29
            goto L_0x0479
        L_0x0254:
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r8)
            int r1 = r1 + 88
            byte r1 = (byte) r1
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r8)
            int r2 = 16 - r2
            java.lang.String r3 = "\u0002\u0003\u0004\u0005\u0000\u000b#\u0010\n\u000b\u0006\u0007\u0004\u0007\n\f"
            java.lang.String r1 = m2041(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            r2 = 31
            goto L_0x0479
        L_0x0275:
            int r1 = android.text.TextUtils.getOffsetBefore(r7, r8)
            r2 = 30
            int r1 = r1 + r2
            byte r1 = (byte) r1
            int r3 = android.view.ViewConfiguration.getTapTimeout()
            int r3 = r3 >> 16
            int r8 = 30 - r3
            java.lang.String r2 = "\u0007\u000e\u000f\u0010\b\u0005\u0004\u0005\u0000\u000b\u0010\u0011\f\u0017\u0018\f\t\u0015\u0002\u0003\u0004\u0005\u0000\u000b#\u000f\f\u0018"
            java.lang.String r1 = m2041(r1, r2, r8)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r13
            if (r0 == 0) goto L_0x0298
            goto L_0x0478
        L_0x0298:
            r2 = 28
            goto L_0x0479
        L_0x029c:
            int r1 = android.view.MotionEvent.axisFromString(r7)
            int r12 = r12 - r1
            byte r1 = (byte) r12
            int r2 = android.view.ViewConfiguration.getTouchSlop()
            r3 = 8
            int r2 = r2 >> r3
            r3 = 10
            int r2 = r2 + r3
            java.lang.String r3 = "\u0018\u0007\u0019\u000e\u001c\t\u0007\u000f\u0018\u0012"
            java.lang.String r1 = m2041(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            r2 = 10
            goto L_0x0479
        L_0x02c0:
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r8)
            int r1 = r1 + r13
            byte r1 = (byte) r1
            int r2 = android.view.View.combineMeasuredStates(r8, r8)
            int r2 = r2 + r14
            java.lang.String r3 = "\u0017\u0003\u000e\u000b\b\f\t\u0000u"
            java.lang.String r1 = m2041(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            int r0 = f1241
            int r0 = r0 + 107
            int r0 = r0 % 128
            f1242 = r0
            r2 = 6
            goto L_0x0479
        L_0x02e6:
            int r1 = android.view.ViewConfiguration.getEdgeSlop()
            int r1 = r1 >> 16
            int r13 = r13 - r1
            java.lang.String r1 = "쯀Ӡ喿楟䅕봡校핰℃照"
            java.lang.String r1 = m2036(r1, r13)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            int r0 = f1241
            int r0 = r0 + 31
            int r0 = r0 % 128
            f1242 = r0
            goto L_0x01c3
        L_0x0307:
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            int r1 = r1 + r13
            java.lang.String r2 = "﯀獖ﮍ馢ᦛ퇿?灨巰䠤洐짠쐛"
            java.lang.String r1 = m2036(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            int r0 = f1241
            r1 = 19
            int r0 = r0 + r1
            int r1 = r0 % 128
            f1242 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x032b
            goto L_0x0198
        L_0x032b:
            r2 = 23
            goto L_0x0479
        L_0x032f:
            int r1 = android.os.Process.getGidForName(r7)
            int r1 = 124 - r1
            byte r1 = (byte) r1
            int r2 = android.view.View.MeasureSpec.getMode(r8)
            int r2 = 42 - r2
            java.lang.String r3 = "\u0007\u000e\u000f\u0010\b\u0005\u0004\u0005\u0000\u000b\u0010\u0011\f\u0017\u0018\f\t\u0015\u0004\b\r\u0003\u0003\u0004\u0005\u0000\u0007\u0012\b\u0012\u0004\u0007\n\f\b\t\n\u000b\u0006\u000b\u0006\u000f"
            java.lang.String r1 = m2041(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            int r0 = f1241
            int r0 = r0 + 23
            int r0 = r0 % 128
            f1242 = r0
            r2 = r9
            goto L_0x0479
        L_0x0357:
            int r1 = android.text.TextUtils.getTrimmedLength(r7)
            int r1 = 84 - r1
            byte r1 = (byte) r1
            int r2 = android.view.ViewConfiguration.getWindowTouchSlop()
            r3 = 8
            int r2 = r2 >> r3
            r3 = 10
            int r2 = r2 + r3
            java.lang.String r3 = "\u0012\u0007\u0013\u0002\u000b\u0007\r\n\u0012!"
            java.lang.String r1 = m2041(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            r2 = 22
            goto L_0x0479
        L_0x037c:
            r3 = 8
            int r1 = android.view.ViewConfiguration.getScrollBarSize()
            int r1 = r1 >> r3
            int r1 = r1 + r13
            java.lang.String r2 = "?䆣?ᶮꋬ堮䩸哋漰찥홂죨יִ䀅ꉋ糥݌⸼鍭桦먹撬὆ᱣؤ颫ꭅ邾鋡౭㞥ҷỽ聐䎖뢝"
            java.lang.String r1 = m2036(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            r2 = 25
            goto L_0x0479
        L_0x0398:
            int r1 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r1 = r1 >> 16
            int r1 = r1 + r9
            byte r1 = (byte) r1
            int r2 = android.widget.ExpandableListView.getPackedPositionType(r16)
            int r2 = 6 - r2
            java.lang.String r3 = "\u0002\u0003\u0004\u0005\u0000\u000b"
            java.lang.String r1 = m2041(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            r2 = r8
            goto L_0x0479
        L_0x03b9:
            r1 = -16777215(0xffffffffff000001, float:-1.701412E38)
            int r2 = android.graphics.Color.rgb(r8, r8, r8)
            int r1 = r1 - r2
            java.lang.String r2 = "料ᦩ旕┎⻦묽悛왶㜏婭爨ꌟ碷"
            java.lang.String r1 = m2036(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
        L_0x03d1:
            r2 = r3
            goto L_0x0479
        L_0x03d4:
            float r1 = android.view.ViewConfiguration.getScrollFriction()
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            java.lang.String r2 = "䲎㷻䳏竨搟齤㽟貍윖፵ꭼႫ嬢蝑"
            java.lang.String r1 = m2036(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            r2 = 26
            goto L_0x0479
        L_0x03ee:
            r3 = 8
            int r1 = android.text.TextUtils.getTrimmedLength(r7)
            int r1 = r1 + r13
            java.lang.String r2 = "ڳꍧۡ璠폞ǹㄦ㭀购跴"
            java.lang.String r1 = m2036(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            goto L_0x03d1
        L_0x0406:
            r2 = 30
            long r3 = android.widget.ExpandableListView.getPackedPositionForGroup(r8)
            int r1 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            int r11 = r11 - r1
            byte r1 = (byte) r11
            int r3 = android.view.View.MeasureSpec.getSize(r8)
            int r3 = r3 + 42
            java.lang.String r4 = "\u0007\u000e\u000f\u0010\b\u0005\u0004\u0005\u0000\u000b\u0010\u0011\f\u0017\u0018\f\t\u0015\u0004\b\u0011\t\u000b\u0007\u0011\u0010\u0002\u0003\u0004\u0005\u0000\u000b#\u000f\f\u0018\u0004\u0007\n\f"
            java.lang.String r1 = m2041(r1, r4, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            goto L_0x0479
        L_0x0427:
            int r1 = android.text.TextUtils.indexOf(r7, r7)
            int r1 = r1 + 58
            byte r1 = (byte) r1
            r2 = -16777174(0xffffffffff00002a, float:-1.7014204E38)
            int r3 = android.graphics.Color.rgb(r8, r8, r8)
            int r2 = r2 - r3
            java.lang.String r3 = "\u0007\u000e\u000f\u0010\b\u0005\u0004\u0005\u0000\u000b\u0010\u0011\f\u0017\u0018\f\t\u0015\u0004\b\u0011\t\u000b\u0007\u0011\u0010\u0002\u0003\u0004\u0005\u0000\u000b#\u0010\n\u000b\u0006\u0007\u0004\u0007\n\f"
            java.lang.String r1 = m2041(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            r2 = r6
            goto L_0x0479
        L_0x0448:
            int r1 = android.view.View.getDefaultSize(r8, r8)
            int r1 = 26 - r1
            byte r1 = (byte) r1
            int r2 = android.view.KeyEvent.getMaxKeyCode()
            int r2 = r2 >> 16
            int r2 = r2 + 16
            java.lang.String r3 = "\u0018\u001a\u0006\u001f\u0001\r\u0017\u0016\u0018\f\u0018\t\t\u000f\f\u0018"
            java.lang.String r1 = m2041(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0478
            int r0 = f1242
            int r0 = r0 + 25
            int r1 = r0 % 128
            f1241 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0475
            goto L_0x006d
        L_0x0475:
            r2 = 17
            goto L_0x0479
        L_0x0478:
            r2 = -1
        L_0x0479:
            switch(r2) {
                case 0: goto L_0x04cf;
                case 1: goto L_0x04cc;
                case 2: goto L_0x04cc;
                case 3: goto L_0x04c9;
                case 4: goto L_0x04c9;
                case 5: goto L_0x04c6;
                case 6: goto L_0x04c3;
                case 7: goto L_0x04c0;
                case 8: goto L_0x04bd;
                case 9: goto L_0x04ba;
                case 10: goto L_0x04b7;
                case 11: goto L_0x04b4;
                case 12: goto L_0x04b1;
                case 13: goto L_0x04ae;
                case 14: goto L_0x04ab;
                case 15: goto L_0x04a8;
                case 16: goto L_0x04a5;
                case 17: goto L_0x04a2;
                case 18: goto L_0x049f;
                case 19: goto L_0x049c;
                case 20: goto L_0x0499;
                case 21: goto L_0x0496;
                case 22: goto L_0x0493;
                case 23: goto L_0x0490;
                case 24: goto L_0x048d;
                case 25: goto L_0x048a;
                case 26: goto L_0x0487;
                case 27: goto L_0x0484;
                case 28: goto L_0x0484;
                case 29: goto L_0x0481;
                case 30: goto L_0x0481;
                case 31: goto L_0x047e;
                case 32: goto L_0x047e;
                default: goto L_0x047c;
            }
        L_0x047c:
            r0 = 0
            return r0
        L_0x047e:
            java.lang.Class<com.vungle.warren.ui.view.VungleNativeView> r0 = com.vungle.warren.ui.view.VungleNativeView.class
            return r0
        L_0x0481:
            java.lang.Class<com.vungle.warren.ui.view.VungleBannerView> r0 = com.vungle.warren.ui.view.VungleBannerView.class
            return r0
        L_0x0484:
            java.lang.Class<com.vungle.warren.VungleBanner> r0 = com.vungle.warren.VungleBanner.class
            return r0
        L_0x0487:
            java.lang.Class<com.vungle.warren.AdActivity> r0 = com.vungle.warren.AdActivity.class
            return r0
        L_0x048a:
            java.lang.Class<com.vungle.warren.ui.contract.AdContract$AdvertisementPresenter$EventListener> r0 = com.vungle.warren.ui.contract.AdContract.AdvertisementPresenter.EventListener.class
            return r0
        L_0x048d:
            java.lang.Class<com.vungle.warren.ui.view.WebViewAPI$MRAIDDelegate> r0 = com.vungle.warren.ui.view.WebViewAPI.MRAIDDelegate.class
            return r0
        L_0x0490:
            java.lang.Class<com.vungle.warren.ui.view.MRAIDAdView> r0 = com.vungle.warren.ui.view.MRAIDAdView.class
            return r0
        L_0x0493:
            java.lang.Class<com.vungle.warren.ui.view.WebViewAPI> r0 = com.vungle.warren.ui.view.WebViewAPI.class
            return r0
        L_0x0496:
            java.lang.Class<com.vungle.warren.ui.contract.WebAdContract$WebAdPresenter> r0 = com.vungle.warren.ui.contract.WebAdContract.WebAdPresenter.class
            return r0
        L_0x0499:
            java.lang.Class<com.vungle.warren.ui.contract.WebAdContract$WebAdView> r0 = com.vungle.warren.ui.contract.WebAdContract.WebAdView.class
            return r0
        L_0x049c:
            java.lang.Class<com.vungle.warren.AdvertisementPresentationFactory> r0 = com.vungle.warren.AdvertisementPresentationFactory.class
            return r0
        L_0x049f:
            java.lang.Class<com.vungle.warren.ui.contract.AdContract$AdvertisementPresenter> r0 = com.vungle.warren.ui.contract.AdContract.AdvertisementPresenter.class
            return r0
        L_0x04a2:
            java.lang.Class<com.vungle.warren.ui.presenter.MRAIDAdPresenter> r0 = com.vungle.warren.ui.presenter.MRAIDAdPresenter.class
            return r0
        L_0x04a5:
            java.lang.Class<com.vungle.warren.ui.presenter.LocalAdPresenter> r0 = com.vungle.warren.ui.presenter.LocalAdPresenter.class
            return r0
        L_0x04a8:
            java.lang.Class<com.vungle.warren.ui.contract.LocalAdContract$LocalPresenter> r0 = com.vungle.warren.ui.contract.LocalAdContract.LocalPresenter.class
            return r0
        L_0x04ab:
            java.lang.Class<com.vungle.warren.ui.contract.LocalAdContract$LocalView> r0 = com.vungle.warren.ui.contract.LocalAdContract.LocalView.class
            return r0
        L_0x04ae:
            java.lang.Class<com.vungle.warren.ui.view.LocalAdView> r0 = com.vungle.warren.ui.view.LocalAdView.class
            return r0
        L_0x04b1:
            java.lang.Class<com.vungle.warren.ui.contract.LocalAdContract> r0 = com.vungle.warren.ui.contract.LocalAdContract.class
            return r0
        L_0x04b4:
            java.lang.Class<com.vungle.warren.ui.contract.AdContract> r0 = com.vungle.warren.ui.contract.AdContract.class
            return r0
        L_0x04b7:
            java.lang.Class<com.vungle.warren.persistence.Repository> r0 = com.vungle.warren.persistence.Repository.class
            return r0
        L_0x04ba:
            java.lang.Class<com.vungle.warren.PlayAdCallback> r0 = com.vungle.warren.PlayAdCallback.class
            return r0
        L_0x04bd:
            java.lang.Class<com.vungle.warren.model.Report> r0 = com.vungle.warren.model.Report.class
            return r0
        L_0x04c0:
            java.lang.Class<com.vungle.warren.ui.view.VungleWebClient> r0 = com.vungle.warren.ui.view.VungleWebClient.class
            return r0
        L_0x04c3:
            java.lang.Class<com.vungle.warren.model.Placement> r0 = com.vungle.warren.model.Placement.class
            return r0
        L_0x04c6:
            java.lang.Class<com.vungle.warren.model.Advertisement> r0 = com.vungle.warren.model.Advertisement.class
            return r0
        L_0x04c9:
            java.lang.Class<com.vungle.warren.ui.VungleWebViewActivity> r0 = com.vungle.warren.ui.VungleWebViewActivity.class
            return r0
        L_0x04cc:
            java.lang.Class<com.vungle.warren.ui.VungleActivity> r0 = com.vungle.warren.ui.VungleActivity.class
            return r0
        L_0x04cf:
            java.lang.Class<com.vungle.warren.Vungle> r0 = com.vungle.warren.Vungle.class
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cd.m2047(java.lang.String):java.lang.Class");
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final String m2048() {
        int i = f1241;
        f1242 = (i + 27) % 128;
        if (this.f1246 == null) {
            int i2 = i + 95;
            f1242 = i2 % 128;
            if (i2 % 2 != 0) {
                String r0 = m2032();
                this.f1246 = r0;
                m1014(r0);
                int i3 = 11 / 0;
            } else {
                String r02 = m2032();
                this.f1246 = r02;
                m1014(r02);
            }
        }
        String str = this.f1246;
        int i4 = f1242 + 87;
        f1241 = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static boolean m2045(Placement placement) {
        f1242 = (f1241 + 11) % 128;
        boolean isIncentivized = placement.isIncentivized();
        int i = f1241 + 15;
        f1242 = i % 128;
        if (i % 2 == 0) {
            return isIncentivized;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String m2038(Advertisement advertisement) {
        int i = f1242 + 41;
        f1241 = i % 128;
        if (i % 2 != 0) {
            return advertisement.getAdMarketId();
        }
        advertisement.getAdMarketId();
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static Placement m2037(Repository repository, String str) {
        int i = f1242 + 69;
        f1241 = i % 128;
        if (i % 2 != 0) {
            Placement placement = (Placement) repository.load(str, Placement.class).get();
            f1241 = (f1242 + 85) % 128;
            return placement;
        }
        Placement placement2 = (Placement) repository.load(str, Placement.class).get();
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2041(byte r8, java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
            monitor-enter(r0)
            char[] r1 = f1244     // Catch:{ all -> 0x001e }
            char r2 = f1245     // Catch:{ all -> 0x001e }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cd.m2041(byte, java.lang.String, int):java.lang.String");
    }
}
