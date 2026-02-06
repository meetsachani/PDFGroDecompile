package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.ironsource.adqualitysdk.sdk.ISAdQualityCustomMediationRevenue;
import com.ironsource.adqualitysdk.sdk.ISAdQualityMediationNetwork;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

public final class ak {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f303 = 1;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f304;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static long f305 = -7614355510583990926L;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int[] f306 = {2094579259, -1379537717, -2085660492, 869151432, 903032347, 547164408, 1191891304, -87243759, -656985281, 1899473992, 2147099519, 1470694587, -1616454559, 1503493146, -1710259946, 1202049857, -1240026151, 974460477};

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char[] f307 = {'C', 25875, 51850, 12401, 38332, 64282, 24799, 50811, 11262, 37222, 63060, 23429, 49453, 9913, 35912, 61889, 22349, 48306, 8809, 34579, 60556, 21043, 47021, 7498, 33497, 59469, 19962, 45862, 6154, 32143, 58154, 18603, 44590, 5063, 31041, 57004, 17448, 43287, 3717, 29741, 55715, 16171, 42202, 2625, 28600, 54631, 14873, 40842, 1289, 27315, 53296, 13791, 39751, 244, 26156, 51984, 12437, 38422, 64419, 24873, 50890, 11329, 'C', 25875, 51850, 12401, 38332, 64282, 24799, 50811, 11262, 37222, 63060, 23429, 49453, 9913, 35912, 61889, 22349, 48306, 8809, 34579, 60556, 21043, 47021, 7498, 33497, 59469, 19962, 45862, 6154, 32143, 58154, 18603, 44590, 5063, 31041, 57004, 17448, 43273, 3737, 29742, 55712, 16173, 42182, 2642, 28669, 54638, 14940, 40847, 1284, 27378, 53296, 13775, 39768, 255, 26239, 52062, 12433, 38416, 64433, 24934, 50897, 11332, 37352, 63339, 23794, 49537, 10000, 36031, 62012, 22483, 48461, 8946, 34876, 60834, 21122, 47119, 7612, 33583, 59603, 19970, 45952, 6496, 32481, 58241, 18697, 44712, 5160, 31195, 57172, 17538, 43618, 4079, 29852, 55823, 16307, 42350, 2721, 28764, 54720, 15158, 41210, 1439, 27419, 53439, 13858, 39846, 337, 26306, 6483, 31783, 54196, 10515, 35994, 57961, 31203, 57168, 13017, 34881, 'a', 25858, 51860, 12346, 38311, 64332, 24773, 50800, 'u', 25884, 51853, 12322, 38321, 64347, 24776, 50797};

    /* renamed from: ﾇ  reason: contains not printable characters */
    private final ax f308;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private boolean f309;

    public ak(ax axVar) {
        this.f308 = axVar;
        ji.m3669().m3672(new jf() {
            public final void onActivityDestroyed(Activity activity) {
                s.m4074(new it() {

                    /* renamed from: ｋ  reason: contains not printable characters */
                    private static int f311 = 0;

                    /* renamed from: ﾇ  reason: contains not printable characters */
                    private static int f312 = 1;

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    private static int[] f313 = {2021090716, -56670383, -916671756, -1963451209, 158197227, -1800375646, 1926547179, -1980354249, -251462498, -1354540345, -1236338105, -1196346869, 1579866417, 2002748715, -945706649, 1979894415, -1984455466, -698115778};

                    /* renamed from: ｋ  reason: contains not printable characters */
                    private static String m489(int[] iArr, int i) {
                        String str;
                        synchronized (d.f1608) {
                            try {
                                char[] cArr = new char[4];
                                char[] cArr2 = new char[(iArr.length << 1)];
                                int[] iArr2 = (int[]) f313.clone();
                                d.f1606 = 0;
                                while (true) {
                                    int i2 = d.f1606;
                                    if (i2 < iArr.length) {
                                        int i3 = iArr[i2];
                                        char c = (char) (i3 >> 16);
                                        cArr[0] = c;
                                        char c2 = (char) i3;
                                        cArr[1] = c2;
                                        char c3 = (char) (iArr[i2 + 1] >> 16);
                                        cArr[2] = c3;
                                        char c4 = (char) iArr[i2 + 1];
                                        cArr[3] = c4;
                                        d.f1609 = (c << 16) + c2;
                                        d.f1607 = (c3 << 16) + c4;
                                        d.m2565(iArr2);
                                        for (int i4 = 0; i4 < 16; i4++) {
                                            int i5 = d.f1609 ^ iArr2[i4];
                                            d.f1609 = i5;
                                            int r7 = d.m2564(i5) ^ d.f1607;
                                            int i6 = d.f1609;
                                            d.f1609 = r7;
                                            d.f1607 = i6;
                                        }
                                        int i7 = d.f1609;
                                        int i8 = d.f1607;
                                        d.f1609 = i8;
                                        d.f1607 = i7;
                                        int i9 = i7 ^ iArr2[16];
                                        d.f1607 = i9;
                                        int i10 = i8 ^ iArr2[17];
                                        d.f1609 = i10;
                                        cArr[0] = (char) (i10 >>> 16);
                                        cArr[1] = (char) i10;
                                        cArr[2] = (char) (i9 >>> 16);
                                        cArr[3] = (char) i9;
                                        d.m2565(iArr2);
                                        int i11 = d.f1606;
                                        cArr2[i11 << 1] = cArr[0];
                                        cArr2[(i11 << 1) + 1] = cArr[1];
                                        cArr2[(i11 << 1) + 2] = cArr[2];
                                        cArr2[(i11 << 1) + 3] = cArr[3];
                                        d.f1606 = i11 + 2;
                                    } else {
                                        str = new String(cArr2, 0, i);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return str;
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m490() throws Exception {
                        int i = f312 + 103;
                        f311 = i % 128;
                        if (i % 2 != 0) {
                            ak.m479(ak.this);
                            throw null;
                        } else if (ak.m479(ak.this)) {
                            ak.m483(ak.this).m744(m489(new int[]{-638106459, 1934979984, -220688607, 956241831, -1919236838, -1986767602, -1739069842, 22791544, 1676545103, 662583075, 2142220737, -961711105}, (ViewConfiguration.getTapTimeout() >> 16) + 24).intern());
                            ak.m486(ak.this, false);
                            f311 = (f312 + 7) % 128;
                        }
                    }
                });
            }
        });
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ JSONObject m477(ak akVar, ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        f304 = (f303 + 17) % 128;
        JSONObject r0 = m482(iSAdQualityCustomMediationRevenue);
        f303 = (f304 + 57) % 128;
        return r0;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ boolean m479(ak akVar) {
        int i = (f303 + 43) % 128;
        f304 = i;
        boolean z = akVar.f309;
        int i2 = i + 111;
        f303 = i2 % 128;
        if (i2 % 2 != 0) {
            return z;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static JSONObject m482(ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        dk dkVar = new dk();
        dkVar.m2729(true);
        dkVar.m2726(Double.valueOf(iSAdQualityCustomMediationRevenue.getRevenue()));
        dkVar.m2727(m480(iSAdQualityCustomMediationRevenue.getMediationNetwork()));
        dkVar.m2724(iSAdQualityCustomMediationRevenue.getPlacement());
        JSONObject r3 = dkVar.m2725();
        f303 = (f304 + 55) % 128;
        return r3;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ ax m483(ak akVar) {
        int i = (f304 + 107) % 128;
        f303 = i;
        ax axVar = akVar.f308;
        int i2 = i + 71;
        f304 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 64 / 0;
        }
        return axVar;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private boolean m487(ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        if (iSAdQualityCustomMediationRevenue == null) {
            return false;
        }
        if (iSAdQualityCustomMediationRevenue.getRevenue() < 0.0d) {
            f303 = (f304 + 55) % 128;
            n.m3954(m481(new int[]{1539288035, -2044068693, 1236177411, 584287002, -1806784742, -576803014, -594459417, 582118488, 605154402, 2130284189, 1653296393, 702607237, -1716675478, 254688898, 1590052673, -2103564681}, 33 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))).intern(), m481(new int[]{707595153, -351969792, 674255082, -1186328441, -1908375730, -1822714859, 960298743, -1792339411, -1772820768, -1277632656, -499234418, 1363279653, -1198600496, 891201343, 280849393, 1207193725, 695862594, -337816098, 412596950, -640986931, 1590052673, -2103564681, 1978460924, -1091187760, 132651280, -2014947537, -1270087199, -952193824, -11379966, 827392690, 1575076592, -1107888948, -1101117365, 289872756}, Process.getGidForName("") + 68).intern());
            return false;
        } else if (!m478(iSAdQualityCustomMediationRevenue.getMediationNetwork())) {
            f303 = (f304 + 15) % 128;
            n.m3954(m481(new int[]{1539288035, -2044068693, 1236177411, 584287002, -1806784742, -576803014, -594459417, 582118488, 605154402, 2130284189, 1653296393, 702607237, -1716675478, 254688898, 1590052673, -2103564681}, 32 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), m484(TextUtils.indexOf("", "", 0) + 62, TextUtils.getOffsetBefore("", 0), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern());
            f303 = (f304 + 95) % 128;
            return false;
        } else if (m485(iSAdQualityCustomMediationRevenue.getAdType())) {
            return true;
        } else {
            n.m3954(m481(new int[]{1539288035, -2044068693, 1236177411, 584287002, -1806784742, -576803014, -594459417, 582118488, 605154402, 2130284189, 1653296393, 702607237, -1716675478, 254688898, 1590052673, -2103564681}, (Process.myTid() >> 22) + 32).intern(), m484((KeyEvent.getMaxKeyCode() >> 16) + 108, 62 - (KeyEvent.getMaxKeyCode() >> 16), (char) (ViewConfiguration.getScrollBarSize() >> 8)).intern());
            return false;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static boolean m478(ISAdQualityMediationNetwork iSAdQualityMediationNetwork) {
        if (iSAdQualityMediationNetwork == null) {
            return false;
        }
        int i = f303 + 39;
        f304 = i % 128;
        int i2 = i % 2;
        String r2 = m480(iSAdQualityMediationNetwork);
        if (i2 != 0) {
            TextUtils.isEmpty(r2);
            throw null;
        } else if (TextUtils.isEmpty(r2)) {
            return false;
        } else {
            f304 = (f303 + 31) % 128;
            return true;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ boolean m486(ak akVar, boolean z) {
        int i = f303;
        f304 = (i + 55) % 128;
        akVar.f309 = z;
        f304 = (i + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        return z;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m488(@NonNull final ISAdQualityCustomMediationRevenue iSAdQualityCustomMediationRevenue) {
        f304 = (f303 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        if (m487(iSAdQualityCustomMediationRevenue)) {
            s.m4068(new it() {

                /* renamed from: ﱡ  reason: contains not printable characters */
                private static int f315 = 0;

                /* renamed from: ﺙ  reason: contains not printable characters */
                private static int f316 = 1;

                /* renamed from: ﻐ  reason: contains not printable characters */
                private static int f317 = 0;

                /* renamed from: ﻛ  reason: contains not printable characters */
                private static char f318 = '\u0000';

                /* renamed from: ﾒ  reason: contains not printable characters */
                private static long f319 = 6566127689784953448L;

                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.String} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: char[]} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: char[]} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: char[]} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: java.lang.String} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: char[]} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: java.lang.String} */
                /* JADX WARNING: Failed to insert additional move for type inference */
                /* JADX WARNING: Multi-variable type inference failed */
                /* renamed from: ﻐ  reason: contains not printable characters */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                private static java.lang.String m491(int r7, char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
                    /*
                        if (r11 == 0) goto L_0x0006
                        char[] r11 = r11.toCharArray()
                    L_0x0006:
                        char[] r11 = (char[]) r11
                        if (r10 == 0) goto L_0x000e
                        char[] r10 = r10.toCharArray()
                    L_0x000e:
                        char[] r10 = (char[]) r10
                        if (r9 == 0) goto L_0x0016
                        char[] r9 = r9.toCharArray()
                    L_0x0016:
                        char[] r9 = (char[]) r9
                        java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.j.f2591
                        monitor-enter(r0)
                        java.lang.Object r9 = r9.clone()     // Catch:{ all -> 0x007c }
                        char[] r9 = (char[]) r9     // Catch:{ all -> 0x007c }
                        java.lang.Object r11 = r11.clone()     // Catch:{ all -> 0x007c }
                        char[] r11 = (char[]) r11     // Catch:{ all -> 0x007c }
                        r1 = 0
                        char r2 = r9[r1]     // Catch:{ all -> 0x007c }
                        r8 = r8 ^ r2
                        char r8 = (char) r8     // Catch:{ all -> 0x007c }
                        r9[r1] = r8     // Catch:{ all -> 0x007c }
                        r8 = 2
                        char r2 = r11[r8]     // Catch:{ all -> 0x007c }
                        char r7 = (char) r7     // Catch:{ all -> 0x007c }
                        int r2 = r2 + r7
                        char r7 = (char) r2     // Catch:{ all -> 0x007c }
                        r11[r8] = r7     // Catch:{ all -> 0x007c }
                        int r7 = r10.length     // Catch:{ all -> 0x007c }
                        char[] r8 = new char[r7]     // Catch:{ all -> 0x007c }
                        com.ironsource.adqualitysdk.sdk.i.j.f2589 = r1     // Catch:{ all -> 0x007c }
                    L_0x003b:
                        int r1 = com.ironsource.adqualitysdk.sdk.i.j.f2589     // Catch:{ all -> 0x007c }
                        if (r1 >= r7) goto L_0x007e
                        int r2 = r1 + 2
                        int r2 = r2 % 4
                        int r3 = r1 + 3
                        int r3 = r3 % 4
                        int r1 = r1 % 4
                        char r1 = r9[r1]     // Catch:{ all -> 0x007c }
                        int r1 = r1 * 32718
                        char r2 = r11[r2]     // Catch:{ all -> 0x007c }
                        int r1 = r1 + r2
                        r4 = 65535(0xffff, float:9.1834E-41)
                        int r1 = r1 % r4
                        char r1 = (char) r1     // Catch:{ all -> 0x007c }
                        com.ironsource.adqualitysdk.sdk.i.j.f2590 = r1     // Catch:{ all -> 0x007c }
                        char r5 = r9[r3]     // Catch:{ all -> 0x007c }
                        int r5 = r5 * 32718
                        int r5 = r5 + r2
                        int r5 = r5 / r4
                        char r2 = (char) r5     // Catch:{ all -> 0x007c }
                        r11[r3] = r2     // Catch:{ all -> 0x007c }
                        r9[r3] = r1     // Catch:{ all -> 0x007c }
                        int r2 = com.ironsource.adqualitysdk.sdk.i.j.f2589     // Catch:{ all -> 0x007c }
                        char r3 = r10[r2]     // Catch:{ all -> 0x007c }
                        r1 = r1 ^ r3
                        long r3 = (long) r1     // Catch:{ all -> 0x007c }
                        long r5 = f319     // Catch:{ all -> 0x007c }
                        long r3 = r3 ^ r5
                        int r1 = f317     // Catch:{ all -> 0x007c }
                        long r5 = (long) r1     // Catch:{ all -> 0x007c }
                        long r3 = r3 ^ r5
                        char r1 = f318     // Catch:{ all -> 0x007c }
                        long r5 = (long) r1     // Catch:{ all -> 0x007c }
                        long r3 = r3 ^ r5
                        int r1 = (int) r3     // Catch:{ all -> 0x007c }
                        char r1 = (char) r1     // Catch:{ all -> 0x007c }
                        r8[r2] = r1     // Catch:{ all -> 0x007c }
                        int r2 = r2 + 1
                        com.ironsource.adqualitysdk.sdk.i.j.f2589 = r2     // Catch:{ all -> 0x007c }
                        goto L_0x003b
                    L_0x007c:
                        r7 = move-exception
                        goto L_0x0085
                    L_0x007e:
                        java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x007c }
                        r7.<init>(r8)     // Catch:{ all -> 0x007c }
                        monitor-exit(r0)     // Catch:{ all -> 0x007c }
                        return r7
                    L_0x0085:
                        monitor-exit(r0)
                        throw r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ak.AnonymousClass5.m491(int, char, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
                }

                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m492() {
                    f315 = (f316 + 73) % 128;
                    ak.m483(ak.this).m746(m491(261718382 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) TextUtils.getTrimmedLength(""), "滴馁匏҆", "閇?귡绠な崲娙莡哢ꨴ蟕쓕㒥줵?⑐ꃘ枉풧△", "੨卽鉘嬟").intern(), (List<Object>) Collections.singletonList(ak.m477(ak.this, iSAdQualityCustomMediationRevenue)));
                    ak.m486(ak.this, true);
                    int i = f316 + 85;
                    f315 = i % 128;
                    if (i % 2 != 0) {
                        throw null;
                    }
                }
            }, (long) as.m541().m560());
        }
        f303 = (f304 + 13) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m480(ISAdQualityMediationNetwork iSAdQualityMediationNetwork) {
        if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.ADMOB) {
            int i = f304 + 109;
            f303 = i % 128;
            return (i % 2 == 0 ? m481(new int[]{-1416935936, -1870916322, -1599992611, -178358419}, (ViewConfiguration.getFadingEdgeLength() % 25) + 4) : m481(new int[]{-1416935936, -1870916322, -1599992611, -178358419}, 5 - (ViewConfiguration.getFadingEdgeLength() >> 16))).intern();
        } else if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.DT_FAIR_BID) {
            return m481(new int[]{-231184948, -2092786356, -983193274, -381664093}, (ViewConfiguration.getLongPressTimeout() >> 16) + 7).intern();
        } else {
            if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.HELIUM) {
                return m481(new int[]{-2015239621, -887947085, 549693568, 608918031}, 6 - View.resolveSize(0, 0)).intern();
            }
            if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.LEVEL_PLAY) {
                return m484(10 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), View.getDefaultSize(0, 0) + 170, (char) (6432 - (ViewConfiguration.getDoubleTapTimeout() >> 16))).intern();
            }
            if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.MAX) {
                return m484(Color.red(0) + 8, (ViewConfiguration.getTouchSlop() >> 8) + 180, (char) (1 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)))).intern();
            }
            if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.UNITY) {
                String intern = m484(7 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), 189 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), (char) Drawable.resolveOpacity(0, 0)).intern();
                int i2 = f303 + 71;
                f304 = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 37 / 0;
                }
                return intern;
            } else if (iSAdQualityMediationNetwork == ISAdQualityMediationNetwork.SELF_MEDIATED) {
                return m481(new int[]{-486545385, -1531874444, -64195124, -440541167, -824957293, -863121247}, TextUtils.getCapsMode("", 0, 0) + 12).intern();
            } else {
                if (iSAdQualityMediationNetwork != ISAdQualityMediationNetwork.OTHER) {
                    return "";
                }
                int i4 = f304 + 9;
                f303 = i4 % 128;
                return i4 % 2 == 0 ? m481(new int[]{1808733009, -542980471, 1721613191, -12525561}, 5 >>> (ViewConfiguration.getScrollDefaultDelay() >>> Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE)).intern() : m481(new int[]{1808733009, -542980471, 1721613191, -12525561}, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 5).intern();
            }
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static boolean m485(ISAdQualityAdType iSAdQualityAdType) {
        if (iSAdQualityAdType == ISAdQualityAdType.INTERSTITIAL) {
            return true;
        }
        f304 = (f303 + 61) % 128;
        if (iSAdQualityAdType == ISAdQualityAdType.VIDEO) {
            return true;
        }
        f304 = (f303 + 27) % 128;
        if (iSAdQualityAdType == ISAdQualityAdType.REWARDED_VIDEO) {
            return true;
        }
        f304 = (f303 + 27) % 128;
        return iSAdQualityAdType == ISAdQualityAdType.REWARDED;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m484(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f307[i2 + i3]) ^ (((long) i3) * f305)) ^ ((long) c)));
                        a.f91 = i3 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m481(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f306.clone();
                d.f1606 = 0;
                while (true) {
                    int i2 = d.f1606;
                    if (i2 < iArr.length) {
                        int i3 = iArr[i2];
                        char c = (char) (i3 >> 16);
                        cArr[0] = c;
                        char c2 = (char) i3;
                        cArr[1] = c2;
                        char c3 = (char) (iArr[i2 + 1] >> 16);
                        cArr[2] = c3;
                        char c4 = (char) iArr[i2 + 1];
                        cArr[3] = c4;
                        d.f1609 = (c << 16) + c2;
                        d.f1607 = (c3 << 16) + c4;
                        d.m2565(iArr2);
                        for (int i4 = 0; i4 < 16; i4++) {
                            int i5 = d.f1609 ^ iArr2[i4];
                            d.f1609 = i5;
                            int r7 = d.m2564(i5) ^ d.f1607;
                            int i6 = d.f1609;
                            d.f1609 = r7;
                            d.f1607 = i6;
                        }
                        int i7 = d.f1609;
                        int i8 = d.f1607;
                        d.f1609 = i8;
                        d.f1607 = i7;
                        int i9 = i7 ^ iArr2[16];
                        d.f1607 = i9;
                        int i10 = i8 ^ iArr2[17];
                        d.f1609 = i10;
                        cArr[0] = (char) (i10 >>> 16);
                        cArr[1] = (char) i10;
                        cArr[2] = (char) (i9 >>> 16);
                        cArr[3] = (char) i9;
                        d.m2565(iArr2);
                        int i11 = d.f1606;
                        cArr2[i11 << 1] = cArr[0];
                        cArr2[(i11 << 1) + 1] = cArr[1];
                        cArr2[(i11 << 1) + 2] = cArr[2];
                        cArr2[(i11 << 1) + 3] = cArr[3];
                        d.f1606 = i11 + 2;
                    } else {
                        str = new String(cArr2, 0, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
