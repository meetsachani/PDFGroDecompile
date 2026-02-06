package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class iz extends BroadcastReceiver {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f2573 = 1;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2574;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int[] f2575;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String f2576 = m3531(new int[]{1629707547, 657328492, 1858167539, -1219310141, -1651965719, 1346697530, -1156818960, -1995905252, -1348457785, 1815394219}, 20 - (Process.myPid() >> 22)).intern();

    /* renamed from: ﻐ  reason: contains not printable characters */
    private Set<ir> f2577 = new HashSet();

    /* renamed from: ﻛ  reason: contains not printable characters */
    private Context f2578;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private boolean f2579 = false;

    static {
        m3528();
        int i = f2574 + 67;
        f2573 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public iz(Context context) {
        this.f2578 = context.getApplicationContext();
        n.m3952(f2576, m3531(new int[]{1895305721, 1332865827, -1545500110, 243575598, -1149866182, -1645084613, 2145995328, -1912767410, -44128612, -1034827097, -1985035452, -1897914413, 1968464475, -1872792716, 1595739492, 1366971894}, (Process.myTid() >> 22) + 30).intern());
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(m3531(new int[]{-1072575139, -379969675, 1534352560, -567546495, -8009819, -1266244966, 702640470, -1164157678, -164169340, 1142584323, -1029995911, 2130581777, 2059563727, 183758623, 637897614, -1002058098, 180745230, 920622199}, 36 - (Process.myTid() >> 22)).intern());
        this.f2578.registerReceiver(this, intentFilter);
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    private synchronized Set<ir> m3527() {
        HashSet hashSet = new HashSet(this.f2577);
        int i = f2574 + 89;
        f2573 = i % 128;
        if (i % 2 != 0) {
            return hashSet;
        }
        int i2 = 68 / 0;
        return hashSet;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public static void m3528() {
        f2575 = new int[]{2122278966, -1028962310, -1551100526, 1750173566, -367908708, 1556435544, -1104251555, 1576056311, -877537701, 831993725, 889648699, 1487514202, -1075654584, -264053196, -1240711573, -1145202918, 145654545, -1923854875};
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ String m3530() {
        int i = f2574 + 59;
        f2573 = i % 128;
        if (i % 2 != 0) {
            return f2576;
        }
        throw null;
    }

    public final void onReceive(final Context context, final Intent intent) {
        s.m4074(new it() {

            /* renamed from: ﱟ  reason: contains not printable characters */
            private static int f2580 = 1;

            /* renamed from: ﻐ  reason: contains not printable characters */
            private static int[] f2581 = {2005493371, -841400590, 148556833, -27146506, -979854212, -204338742, -634901745, -435974402, -1622115050, 1237570580, 1516339807, 1823527510, -623880020, 292068933, -1174726423, -1703220422, -24503458, -804044852};

            /* renamed from: ﻛ  reason: contains not printable characters */
            private static int f2582;

            /* renamed from: ﻐ  reason: contains not printable characters */
            private static String m3542(int[] iArr, int i) {
                String str;
                synchronized (d.f1608) {
                    try {
                        char[] cArr = new char[4];
                        char[] cArr2 = new char[(iArr.length << 1)];
                        int[] iArr2 = (int[]) f2581.clone();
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
            public final void m3543() {
                int i = f2582 + 63;
                f2580 = i % 128;
                if (i % 2 == 0) {
                    try {
                        if (!intent.getAction().equals(m3542(new int[]{-99749323, 1845556534, 1803633288, 1179482042, -1184329417, -567585717, -133392581, 103764985, -2133062953, -1239390194, -2034173888, 1398933603, -33327527, 955762279, -1190007795, -752253118, -133220279, 1932281308}, 74 / (ViewConfiguration.getPressedStateDuration() >> 107)).intern())) {
                            return;
                        }
                    } catch (Exception e) {
                        kb.m3855(iz.m3530(), m3542(new int[]{-972276052, 1405703199, -1817963556, 341685493, 716079971, 617782936, 382410257, 1806188021, 1407827197, -843576403}, 18 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), (Throwable) e, false);
                        return;
                    }
                } else if (!intent.getAction().equals(m3542(new int[]{-99749323, 1845556534, 1803633288, 1179482042, -1184329417, -567585717, -133392581, 103764985, -2133062953, -1239390194, -2034173888, 1398933603, -33327527, 955762279, -1190007795, -752253118, -133220279, 1932281308}, (ViewConfiguration.getPressedStateDuration() >> 16) + 36).intern())) {
                    return;
                }
                n.m3970(iz.m3530(), m3542(new int[]{-525164393, 744399271, 261125374, -2132164689, -133392581, 103764985, -945656816, -1195558763, 957672357, -354227765, -1152515314, -1011681112, 1755163892, -1620884688}, Color.green(0) + 27).intern());
                if (intent.getBooleanExtra(m3542(new int[]{-2016248418, -731969610, 1737838229, -700703233, -161254375, -556305078, -2135494626, -1708897537}, 14 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern(), false)) {
                    n.m3970(iz.m3530(), m3542(new int[]{1299578726, -1743615335, 1864001520, -1117432411, 959356649, -144690878, 191461418, -661585442, 1132738218, 1886173234, 1952749992, 1394423201, -1818828902, -844891427, 2045928282, 315570959}, ImageFormat.getBitsPerPixel(0) + 32).intern());
                    s.m4070(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m3546() {
                            iz.this.m3536();
                            iz.m3532(iz.this, false);
                        }
                    });
                    int i2 = f2580 + 85;
                    f2582 = i2 % 128;
                    if (i2 % 2 != 0) {
                        int i3 = 52 / 0;
                    }
                } else if (iz.m3533(iz.this, context)) {
                    s.m4070(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m3545() {
                            iz.m3532(iz.this, true);
                            iz.this.m3539();
                        }
                    });
                } else {
                    s.m4070(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m3544() {
                            iz.m3532(iz.this, false);
                            iz.this.m3536();
                        }
                    });
                }
            }
        });
        f2573 = (f2574 + 75) % 128;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final synchronized void m3537(ir irVar) {
        int i = f2574 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2573 = i % 128;
        if (i % 2 != 0) {
            this.f2577.add(irVar);
        } else {
            this.f2577.add(irVar);
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m3538() {
        f2574 = (f2573 + 89) % 128;
        this.f2578.unregisterReceiver(this);
        f2573 = (f2574 + 81) % 128;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m3539() {
        for (ir r1 : m3527()) {
            r1.m3463();
            f2573 = (f2574 + 57) % 128;
        }
        f2574 = (f2573 + 61) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final synchronized void m3540(ir irVar) {
        f2573 = (f2574 + 103) % 128;
        this.f2577.remove(irVar);
        f2573 = (f2574 + 89) % 128;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static boolean m3529(Context context) {
        f2573 = (f2574 + 97) % 128;
        NetworkInfo r7 = m3535(context);
        if (r7 != null) {
            int i = f2574 + 73;
            f2573 = i % 128;
            if (i % 2 == 0) {
                r7.isConnected();
                throw null;
            } else if (r7.isConnected()) {
                String str = f2576;
                StringBuilder sb = new StringBuilder();
                sb.append(m3531(new int[]{1629707547, 657328492, 1474289885, 1342520013}, TextUtils.indexOf("", '0', 0) + 9).intern());
                sb.append(r7.getTypeName());
                sb.append(m3531(new int[]{2124198339, 179647037, 1262350957, -1871878628, 686545111, -1211493575}, (ViewConfiguration.getScrollBarSize() >> 8) + 11).intern());
                n.m3970(str, sb.toString());
                return true;
            }
        }
        int i2 = f2573 + 13;
        f2574 = i2 % 128;
        if (i2 % 2 == 0) {
            return false;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m3532(iz izVar, boolean z) {
        f2573 = (f2574 + 41) % 128;
        izVar.m3534(z);
        f2573 = (f2574 + 79) % 128;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m3536() {
        f2574 = (f2573 + 111) % 128;
        Iterator<ir> it2 = m3527().iterator();
        f2573 = (f2574 + 87) % 128;
        while (it2.hasNext()) {
            f2573 = (f2574 + 5) % 128;
            it2.next();
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final synchronized boolean m3541() {
        boolean z;
        int i = f2573;
        int i2 = i + 19;
        f2574 = i2 % 128;
        if (i2 % 2 == 0) {
            z = this.f2579;
            f2574 = (i + 13) % 128;
        } else {
            throw null;
        }
        return z;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ boolean m3533(iz izVar, Context context) {
        int i = f2574 + 81;
        f2573 = i % 128;
        if (i % 2 != 0) {
            return m3529(context);
        }
        m3529(context);
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static NetworkInfo m3535(Context context) {
        f2573 = (f2574 + 53) % 128;
        if (context == null) {
            return null;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService(m3531(new int[]{702640470, -1164157678, -1392051323, -1684407193, -376239105, -269561256}, Drawable.resolveOpacity(0, 0) + 12).intern())).getActiveNetworkInfo();
        f2573 = (f2574 + 23) % 128;
        return activeNetworkInfo;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m3531(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f2575.clone();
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

    /* renamed from: ﾇ  reason: contains not printable characters */
    private synchronized void m3534(boolean z) {
        int i = f2574;
        this.f2579 = z;
        f2573 = (i + 59) % 128;
    }
}
