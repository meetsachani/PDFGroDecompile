package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.adqualitysdk.sdk.i.hc;
import com.ironsource.adqualitysdk.sdk.i.hd;
import com.ironsource.adqualitysdk.sdk.i.he;
import com.ironsource.adqualitysdk.sdk.i.hf;
import com.ironsource.adqualitysdk.sdk.i.hj;
import com.ironsource.adqualitysdk.sdk.i.hk;
import com.ironsource.adqualitysdk.sdk.i.ka;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public final class cy extends cz {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f1494 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char f1495 = '\u0006';

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char[] f1496 = {'E', 'r', 'o', ' ', 'c', 'e', 'a', 't', 'i', 'n', 'g', 'M', 'd', 'P', 'l', 'y', 'O', 'I', 'f', 'L', 's', 'S', 'k', 'C', 'm', 'p', 'u', 'h', 'A', 'F', 'G', 'H', 'J', 'K', 'N', 'Q'};

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f1497 = 0;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static long f1498 = -4213525505828552577L;

    /* renamed from: 爫  reason: contains not printable characters */
    public static WebChromeClient m2499(List<Object> list) {
        int i = f1497 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
        f1494 = i % 128;
        WebChromeClient r2 = kh.m3914((WebView) cz.m2562(list, i % 2 == 0 ? 1 : 0, WebView.class));
        int i2 = f1494 + 77;
        f1497 = i2 % 128;
        if (i2 % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ףּ  reason: contains not printable characters */
    public static WebViewClient m2500(List<Object> list) {
        f1494 = (f1497 + 119) % 128;
        WebViewClient r2 = kh.m3919((WebView) cz.m2562(list, 0, WebView.class));
        f1497 = (f1494 + 55) % 128;
        return r2;
    }

    /* renamed from: ﭖ  reason: contains not printable characters */
    public static Object m2501(List<Object> list) {
        f1497 = (f1494 + 55) % 128;
        ((jq) cz.m2562(list, 0, jq.class)).m3747();
        int i = f1494 + 47;
        f1497 = i % 128;
        if (i % 2 != 0) {
            int i2 = 3 / 0;
        }
        return null;
    }

    /* renamed from: ﭴ  reason: contains not printable characters */
    public static jq m2502(List<Object> list) {
        WebView webView;
        String r0;
        int i = f1494 + 17;
        f1497 = i % 128;
        Class cls = WebView.class;
        if (i % 2 != 0) {
            webView = (WebView) cz.m2562(list, 0, cls);
            r0 = m2509("Ղ䍠ꟳဣԣ썻Ꝯ鄲Ӝ셰ꔳ鍵ڕ", 1 % (Process.myTid() / 95));
        } else {
            webView = (WebView) cz.m2562(list, 0, cls);
            r0 = m2509("Ղ䍠ꟳဣԣ썻Ꝯ鄲Ӝ셰ꔳ鍵ڕ", (Process.myTid() >> 22) + 1);
        }
        return jq.m3736(webView, r0.intern());
    }

    /* renamed from: ﭸ  reason: contains not printable characters */
    public static boolean m2503(List<Object> list) {
        int i = f1494 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f1497 = i % 128;
        boolean r2 = ka.m3839(cz.m2562(list, i % 2 != 0 ? 1 : 0, Object.class));
        f1494 = (f1497 + 27) % 128;
        return r2;
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    public static Object m2504(List<Object> list) {
        hg hgVar;
        int i = f1494 + 33;
        f1497 = i % 128;
        Class cls = hg.class;
        if (i % 2 != 0) {
            hgVar = (hg) cz.m2562(list, 1, cls);
            if (hgVar == null) {
                return null;
            }
        } else {
            hgVar = (hg) cz.m2562(list, 0, cls);
            if (hgVar == null) {
                return null;
            }
        }
        Object r2 = hgVar.m3185();
        f1494 = (f1497 + 71) % 128;
        return r2;
    }

    /* renamed from: ﮌ  reason: contains not printable characters */
    public static Object m2505(List<Object> list) {
        int i = f1494 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f1497 = i % 128;
        ((jq) cz.m2562(list, i % 2 != 0 ? 1 : 0, jq.class)).m3741();
        f1494 = (f1497 + 101) % 128;
        return null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public static View.OnTouchListener m2506(List<Object> list) {
        int i = f1497 + 41;
        f1494 = i % 128;
        int i2 = i % 2;
        View.OnTouchListener r3 = jx.m3793((View) cz.m2562(list, 0, View.class));
        int i3 = f1494 + 69;
        f1497 = i3 % 128;
        if (i3 % 2 == 0) {
            return r3;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static Object m2507(List<Object> list) {
        f1497 = (f1494 + 105) % 128;
        jc.m3586().m3596((il) cz.m2562(list, 0, il.class));
        int i = f1494 + 97;
        f1497 = i % 128;
        if (i % 2 != 0) {
            int i2 = 33 / 0;
        }
        return null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ List m2508(List list, Object[] objArr) {
        f1497 = (f1494 + 25) % 128;
        List<Object> r1 = m2513((List<Object>) list, objArr);
        int i = f1494 + 119;
        f1497 = i % 128;
        if (i % 2 != 0) {
            int i2 = 24 / 0;
        }
        return r1;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static Object m2510(List<Object> list) {
        f1497 = (f1494 + 71) % 128;
        jc.m3586().m3594((il) cz.m2562(list, 0, il.class));
        int i = f1497 + 47;
        f1494 = i % 128;
        if (i % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static View.OnClickListener m2511(List<Object> list) {
        int i;
        int i2 = f1497 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f1494 = i2 % 128;
        Class cls = View.class;
        if (i2 % 2 == 0) {
            i = 1;
        } else {
            i = 0;
        }
        return jx.m3787((View) cz.m2562(list, i, cls));
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public final Object m2515(cp cpVar, List<Object> list, dr drVar) {
        try {
            final dt dtVar = (dt) cz.m2562(list, 0, dt.class);
            final List<Object> r7 = cz.m2563(list, 1);
            final dr drVar2 = drVar;
            final cp cpVar2 = cpVar;
            AnonymousClass17 r2 = new hj.a() {
                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m2544(hj hjVar, MediaPlayer mediaPlayer) {
                    dtVar.m2832(drVar2, cpVar2, cy.m2508(r7, new Object[]{this, hjVar, mediaPlayer}));
                }
            };
            int i = f1494 + 77;
            f1497 = i % 128;
            if (i % 2 == 0) {
                return r2;
            }
            throw null;
        } catch (Exception e) {
            cq.m2437(cpVar.m2291(), m2512((byte) (KeyEvent.keyCodeFromString("") + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE), "\u0001\u0002\u0002\u0003\u0002\u0004\u0005\u0002\u0000\u000b\b\t\n\u000b\u0005\t\u0000\u0011\t\u0007\u000e\u000f\t\f\u0000\u0002\u000f\n\u0017\u0003\u0004\u0017\u0014\u0005\u0019\u001a\u0011\u0002\u000b\u0001\u0014\u0007\u0013\b\u0003\u000b\u0000\u0002", (ViewConfiguration.getTapTimeout() >> 16) + 48).intern(), e);
            return null;
        }
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public final Object m2517(cp cpVar, List<Object> list, dr drVar) {
        try {
            final dt dtVar = (dt) cz.m2562(list, 0, dt.class);
            final List<Object> r3 = cz.m2563(list, 1);
            final boolean r4 = m2514(list, 2);
            final dr drVar2 = drVar;
            final cp cpVar2 = cpVar;
            AnonymousClass5 r1 = new View.OnLayoutChangeListener() {

                /* renamed from: ﮐ  reason: contains not printable characters */
                private static int f1568 = 185;

                /* renamed from: ﱡ  reason: contains not printable characters */
                private static int f1569 = 1;

                /* renamed from: ﻏ  reason: contains not printable characters */
                private static int f1570;

                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
                /* JADX WARNING: Failed to insert additional move for type inference */
                /* JADX WARNING: Multi-variable type inference failed */
                /* renamed from: ﻐ  reason: contains not printable characters */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                private static java.lang.String m2551(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
                    /*
                        if (r9 == 0) goto L_0x0006
                        char[] r9 = r9.toCharArray()
                    L_0x0006:
                        char[] r9 = (char[]) r9
                        java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.b.f694
                        monitor-enter(r0)
                        char[] r1 = new char[r7]     // Catch:{ all -> 0x002f }
                        r2 = 0
                        com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
                    L_0x0010:
                        int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
                        if (r3 >= r7) goto L_0x0031
                        char r3 = r9[r3]     // Catch:{ all -> 0x002f }
                        com.ironsource.adqualitysdk.sdk.i.b.f693 = r3     // Catch:{ all -> 0x002f }
                        int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
                        int r4 = com.ironsource.adqualitysdk.sdk.i.b.f693     // Catch:{ all -> 0x002f }
                        int r4 = r4 + r8
                        char r4 = (char) r4     // Catch:{ all -> 0x002f }
                        r1[r3] = r4     // Catch:{ all -> 0x002f }
                        int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
                        char r4 = r1[r3]     // Catch:{ all -> 0x002f }
                        int r5 = f1568     // Catch:{ all -> 0x002f }
                        int r4 = r4 - r5
                        char r4 = (char) r4     // Catch:{ all -> 0x002f }
                        r1[r3] = r4     // Catch:{ all -> 0x002f }
                        int r3 = r3 + 1
                        com.ironsource.adqualitysdk.sdk.i.b.f695 = r3     // Catch:{ all -> 0x002f }
                        goto L_0x0010
                    L_0x002f:
                        r6 = move-exception
                        goto L_0x0067
                    L_0x0031:
                        if (r6 <= 0) goto L_0x0048
                        com.ironsource.adqualitysdk.sdk.i.b.f696 = r6     // Catch:{ all -> 0x002f }
                        char[] r6 = new char[r7]     // Catch:{ all -> 0x002f }
                        java.lang.System.arraycopy(r1, r2, r6, r2, r7)     // Catch:{ all -> 0x002f }
                        int r8 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
                        int r9 = r7 - r8
                        java.lang.System.arraycopy(r6, r2, r1, r9, r8)     // Catch:{ all -> 0x002f }
                        int r8 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
                        int r9 = r7 - r8
                        java.lang.System.arraycopy(r6, r8, r1, r2, r9)     // Catch:{ all -> 0x002f }
                    L_0x0048:
                        if (r10 == 0) goto L_0x0060
                        char[] r6 = new char[r7]     // Catch:{ all -> 0x002f }
                        com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
                    L_0x004e:
                        int r8 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
                        if (r8 >= r7) goto L_0x005f
                        int r9 = r7 - r8
                        int r9 = r9 + -1
                        char r9 = r1[r9]     // Catch:{ all -> 0x002f }
                        r6[r8] = r9     // Catch:{ all -> 0x002f }
                        int r8 = r8 + 1
                        com.ironsource.adqualitysdk.sdk.i.b.f695 = r8     // Catch:{ all -> 0x002f }
                        goto L_0x004e
                    L_0x005f:
                        r1 = r6
                    L_0x0060:
                        java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002f }
                        r6.<init>(r1)     // Catch:{ all -> 0x002f }
                        monitor-exit(r0)     // Catch:{ all -> 0x002f }
                        return r6
                    L_0x0067:
                        monitor-exit(r0)
                        throw r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cy.AnonymousClass5.m2551(int, int, int, java.lang.String, boolean):java.lang.String");
                }

                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    f1569 = (f1570 + 115) % 128;
                    try {
                        final List r0 = cy.m2508(r3, new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
                        if (r4) {
                            f1570 = (f1569 + 37) % 128;
                            dtVar.m2832(drVar2, cpVar2, r0);
                            f1570 = (f1569 + 65) % 128;
                            return;
                        }
                        s.m4065(new it() {
                            /* renamed from: ﾒ  reason: contains not printable characters */
                            public final void m2552() {
                                AnonymousClass5 r0 = AnonymousClass5.this;
                                dtVar.m2832(drVar2, cpVar2, r0);
                            }
                        });
                    } catch (Throwable th) {
                        String r1 = cpVar2.m2291();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m2551(View.MeasureSpec.getMode(0) + 15, 38 - TextUtils.lastIndexOf("", '0', 0), 281 - (KeyEvent.getMaxKeyCode() >> 16), "\u000f\u0019\u0001￬\u000e￯￀\u000e\t￀\u0012\u000f\u0012\u0012￥￀\u0005\u0004\t\u0013\u000e\t￀\u0012\u0005\u000e\u0005\u0014\u0013\t￬\u0005\u0007\u000e\u0001\b￣\u0014\u0015", true).intern());
                        sb.append(dtVar.m2833());
                        cq.m2437(r1, sb.toString(), th);
                    }
                }
            };
            f1497 = (f1494 + 87) % 128;
            return r1;
        } catch (Exception e) {
            cq.m2437(cpVar.m2291(), m2512((byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 8), "\u0001\u0002\u0002\u0003\u0002\u0004\u0005\u0002\u0000\u000b\b\t\n\u000b\u0004\u000f\u0007\u0015\t\f\b \u000b\u0013\u0018\t\n\u000b\u0001\u0017\u000e\u001a\u000b\u0001\u000b\u0003{", 37 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern(), e);
            return null;
        }
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public final Object m2520(cp cpVar, List<Object> list, dr drVar) {
        Class cls = dt.class;
        try {
            final dt dtVar = (dt) cz.m2562(list, 0, cls);
            final dt dtVar2 = (dt) cz.m2562(list, 1, cls);
            final List<Object> r8 = cz.m2563(list, 2);
            final boolean r9 = m2514(list, 3);
            final dr drVar2 = drVar;
            final cp cpVar2 = cpVar;
            AnonymousClass1 r4 = new View.OnAttachStateChangeListener() {

                /* renamed from: ﭖ  reason: contains not printable characters */
                private static int f1499 = 1;

                /* renamed from: ﭴ  reason: contains not printable characters */
                private static char f1500 = '⇛';

                /* renamed from: ﭸ  reason: contains not printable characters */
                private static int f1501 = 0;

                /* renamed from: ﱟ  reason: contains not printable characters */
                private static char f1502 = '팸';

                /* renamed from: ﱡ  reason: contains not printable characters */
                private static char f1503 = 'ꓤ';

                /* renamed from: ﺙ  reason: contains not printable characters */
                private static char f1504 = '꼚';

                /* renamed from: ﾇ  reason: contains not printable characters */
                private void m2532(final dt dtVar, View view) {
                    try {
                        final List r6 = cy.m2508(r8, new Object[]{this, view});
                        if (!(!r9)) {
                            dtVar.m2832(drVar2, cpVar2, r6);
                            int i = f1501 + 97;
                            f1499 = i % 128;
                            if (i % 2 == 0) {
                                int i2 = 47 / 0;
                                return;
                            }
                            return;
                        }
                        s.m4065(new it() {
                            /* renamed from: ﾒ  reason: contains not printable characters */
                            public final void m2534() {
                                dt dtVar = dtVar;
                                AnonymousClass1 r1 = AnonymousClass1.this;
                                dtVar.m2832(drVar2, cpVar2, r6);
                            }
                        });
                        f1501 = (f1499 + 35) % 128;
                    } catch (Throwable th) {
                        String r1 = cpVar2.m2291();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m2533("䏼뗼圁뜉夀⤫氣濳瓸ꐩ䑮ረꝱﻝ殴䘙⫃帥ण譸繯ꭘ꼈ፅ䟯ᐈ䒍덋罞ᜣ㬔텕膸䙂㐉ಐ퉿柪骮", Color.rgb(0, 0, 0) + 16777260).intern());
                        sb.append(dtVar.m2833());
                        cq.m2437(r1, sb.toString(), th);
                    }
                }

                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
                /* JADX WARNING: Failed to insert additional move for type inference */
                /* JADX WARNING: Multi-variable type inference failed */
                /* renamed from: ﾒ  reason: contains not printable characters */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                private static java.lang.String m2533(java.lang.String r12, int r13) {
                    /*
                        if (r12 == 0) goto L_0x0006
                        char[] r12 = r12.toCharArray()
                    L_0x0006:
                        char[] r12 = (char[]) r12
                        java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.m.f2892
                        monitor-enter(r0)
                        int r1 = r12.length     // Catch:{ all -> 0x005b }
                        char[] r1 = new char[r1]     // Catch:{ all -> 0x005b }
                        r2 = 0
                        com.ironsource.adqualitysdk.sdk.i.m.f2891 = r2     // Catch:{ all -> 0x005b }
                        r3 = 2
                        char[] r3 = new char[r3]     // Catch:{ all -> 0x005b }
                    L_0x0014:
                        int r4 = com.ironsource.adqualitysdk.sdk.i.m.f2891     // Catch:{ all -> 0x005b }
                        int r5 = r12.length     // Catch:{ all -> 0x005b }
                        if (r4 >= r5) goto L_0x006e
                        char r5 = r12[r4]     // Catch:{ all -> 0x005b }
                        r3[r2] = r5     // Catch:{ all -> 0x005b }
                        int r4 = r4 + 1
                        char r4 = r12[r4]     // Catch:{ all -> 0x005b }
                        r5 = 1
                        r3[r5] = r4     // Catch:{ all -> 0x005b }
                        r4 = 58224(0xe370, float:8.1589E-41)
                        r6 = r2
                    L_0x0028:
                        r7 = 16
                        if (r6 >= r7) goto L_0x005d
                        char r7 = r3[r5]     // Catch:{ all -> 0x005b }
                        char r8 = r3[r2]     // Catch:{ all -> 0x005b }
                        int r9 = r8 + r4
                        int r10 = r8 << 4
                        char r11 = f1503     // Catch:{ all -> 0x005b }
                        int r10 = r10 + r11
                        r9 = r9 ^ r10
                        int r10 = r8 >>> 5
                        char r11 = f1500     // Catch:{ all -> 0x005b }
                        int r10 = r10 + r11
                        r9 = r9 ^ r10
                        int r7 = r7 - r9
                        char r7 = (char) r7     // Catch:{ all -> 0x005b }
                        r3[r5] = r7     // Catch:{ all -> 0x005b }
                        int r9 = r7 + r4
                        int r10 = r7 << 4
                        char r11 = f1504     // Catch:{ all -> 0x005b }
                        int r10 = r10 + r11
                        r9 = r9 ^ r10
                        int r7 = r7 >>> 5
                        char r10 = f1502     // Catch:{ all -> 0x005b }
                        int r7 = r7 + r10
                        r7 = r7 ^ r9
                        int r8 = r8 - r7
                        char r7 = (char) r8     // Catch:{ all -> 0x005b }
                        r3[r2] = r7     // Catch:{ all -> 0x005b }
                        r7 = 40503(0x9e37, float:5.6757E-41)
                        int r4 = r4 - r7
                        int r6 = r6 + 1
                        goto L_0x0028
                    L_0x005b:
                        r12 = move-exception
                        goto L_0x0075
                    L_0x005d:
                        int r4 = com.ironsource.adqualitysdk.sdk.i.m.f2891     // Catch:{ all -> 0x005b }
                        char r6 = r3[r2]     // Catch:{ all -> 0x005b }
                        r1[r4] = r6     // Catch:{ all -> 0x005b }
                        int r6 = r4 + 1
                        char r5 = r3[r5]     // Catch:{ all -> 0x005b }
                        r1[r6] = r5     // Catch:{ all -> 0x005b }
                        int r4 = r4 + 2
                        com.ironsource.adqualitysdk.sdk.i.m.f2891 = r4     // Catch:{ all -> 0x005b }
                        goto L_0x0014
                    L_0x006e:
                        java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x005b }
                        r12.<init>(r1, r2, r13)     // Catch:{ all -> 0x005b }
                        monitor-exit(r0)     // Catch:{ all -> 0x005b }
                        return r12
                    L_0x0075:
                        monitor-exit(r0)
                        throw r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cy.AnonymousClass1.m2533(java.lang.String, int):java.lang.String");
                }

                public final void onViewAttachedToWindow(View view) {
                    f1501 = (f1499 + 13) % 128;
                    m2532(dtVar, view);
                    f1499 = (f1501 + 19) % 128;
                }

                public final void onViewDetachedFromWindow(View view) {
                    f1501 = (f1499 + 107) % 128;
                    m2532(dtVar2, view);
                    int i = f1501 + 27;
                    f1499 = i % 128;
                    if (i % 2 == 0) {
                        throw null;
                    }
                }
            };
            int i = f1494 + 67;
            f1497 = i % 128;
            if (i % 2 == 0) {
                return r4;
            }
            throw null;
        } catch (Exception e) {
            cq.m2437(cpVar.m2291(), m2512((byte) (90 - ((Process.getThreadPriority(0) + 20) >> 6)), "\u0001\u0002\u0002\u0003\u0002\u0004\u0005\u0002\u0000\u000b\b\t\n\u000b\u0004\u000f\n\u001bÎÎ\n\u0000!\u001b\b\u0007\u000b\u0001\u0015\u001d\u0007\n\u000b\u0004\u0014\u0007\u0013\b\u0003\u000b\u0000\u0002", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 42).intern(), e);
            return null;
        }
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public final Object m2522(cp cpVar, List<Object> list, dr drVar) {
        try {
            final dt dtVar = (dt) cz.m2562(list, 0, dt.class);
            final List<Object> r7 = cz.m2563(list, 1);
            final dr drVar2 = drVar;
            final cp cpVar2 = cpVar;
            AnonymousClass18 r2 = new he.a() {
                /* renamed from: ﻛ  reason: contains not printable characters */
                public final void m2545(he heVar, MediaPlayer mediaPlayer) {
                    dtVar.m2832(drVar2, cpVar2, cy.m2508(r7, new Object[]{this, heVar, mediaPlayer}));
                }
            };
            f1497 = (f1494 + 109) % 128;
            return r2;
        } catch (Exception e) {
            cq.m2437(cpVar.m2291(), m2509("䱹횎鱘커䰼嚃鳔俶䷷哕黁䷯俤劘飚䯸䧣傚骊䧘䯬庅铟䟨䗅岉雓䗴䟴媛郱䏯䇞墂鋗䇵䏵䚴賲忐巊䒻軎巔忒䊭裫察姈䂯", 1 - (ViewConfiguration.getTapTimeout() >> 16)).intern(), e);
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0024, code lost:
        if ((!m2514(r7, 3)) != true) goto L_0x003a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0038, code lost:
        if (r7 != false) goto L_0x003a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x003e, code lost:
        com.ironsource.adqualitysdk.sdk.i.jx.m3785(r0, (com.ironsource.adqualitysdk.sdk.i.hc.d) new com.ironsource.adqualitysdk.sdk.i.cy.AnonymousClass12());
        f1497 = (f1494 + 95) % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:?, code lost:
        return null;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m2529(java.util.List<java.lang.Object> r7) {
        /*
            r6 = this;
            int r0 = f1497
            int r0 = r0 + 15
            int r1 = r0 % 128
            f1494 = r1
            r1 = 2
            int r0 = r0 % r1
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.hc$d> r2 = com.ironsource.adqualitysdk.sdk.i.hc.d.class
            r3 = 0
            java.lang.Class<android.view.View> r4 = android.view.View.class
            r5 = 1
            if (r0 != 0) goto L_0x0027
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r7, r5, r4)
            android.view.View r0 = (android.view.View) r0
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r7, r3, r2)
            com.ironsource.adqualitysdk.sdk.i.hc$d r1 = (com.ironsource.adqualitysdk.sdk.i.hc.d) r1
            r2 = 3
            boolean r7 = m2514((java.util.List<java.lang.Object>) r7, (int) r2)
            r7 = r7 ^ r5
            if (r7 == r5) goto L_0x003e
            goto L_0x003a
        L_0x0027:
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r7, r3, r4)
            android.view.View r0 = (android.view.View) r0
            java.lang.Object r2 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r7, r5, r2)
            com.ironsource.adqualitysdk.sdk.i.hc$d r2 = (com.ironsource.adqualitysdk.sdk.i.hc.d) r2
            boolean r7 = m2514((java.util.List<java.lang.Object>) r7, (int) r1)
            r1 = r2
            if (r7 == 0) goto L_0x003e
        L_0x003a:
            com.ironsource.adqualitysdk.sdk.i.jx.m3785((android.view.View) r0, (com.ironsource.adqualitysdk.sdk.i.hc.d) r1)
            goto L_0x004e
        L_0x003e:
            com.ironsource.adqualitysdk.sdk.i.cy$12 r7 = new com.ironsource.adqualitysdk.sdk.i.cy$12
            r7.<init>()
            com.ironsource.adqualitysdk.sdk.i.jx.m3785((android.view.View) r0, (com.ironsource.adqualitysdk.sdk.i.hc.d) r7)
            int r7 = f1494
            int r7 = r7 + 95
            int r7 = r7 % 128
            f1497 = r7
        L_0x004e:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cy.m2529(java.util.List):java.lang.Object");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final il m2525(final cp cpVar, List<Object> list, final dr drVar) {
        final dt dtVar = (dt) cz.m2562(list, 0, dt.class);
        final ArrayList arrayList = new ArrayList();
        if (list.size() > 1) {
            f1497 = (f1494 + 55) % 128;
            arrayList.addAll((Collection) cz.m2562(list, 1, List.class));
        }
        if (dtVar != null) {
            return new il() {
                /* renamed from: ｋ  reason: contains not printable characters */
                public final void m2548() {
                    arrayList.add(0, this);
                    dtVar.m2832(drVar, cpVar, arrayList);
                    arrayList.remove(0);
                }
            };
        }
        f1494 = (f1497 + 9) % 128;
        return null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public final Object m2519(cp cpVar, List<Object> list, dr drVar) {
        try {
            final dt dtVar = (dt) cz.m2562(list, 0, dt.class);
            final List<Object> r10 = cz.m2563(list, 1);
            final boolean r6 = m2514(list, 2);
            final dr drVar2 = drVar;
            final cp cpVar2 = cpVar;
            AnonymousClass8 r4 = new BroadcastReceiver() {
                public final void onReceive(final Context context, final Intent intent) {
                    if (r6) {
                        dtVar.m2832(drVar2, cpVar2, cy.m2508(r10, new Object[]{this, context, intent}));
                    } else {
                        s.m4065(new it() {
                            /* renamed from: ﾒ  reason: contains not printable characters */
                            public final void m2558() {
                                AnonymousClass8 r0 = AnonymousClass8.this;
                                dtVar.m2832(drVar2, cpVar2, cy.m2508(r10, new Object[]{r0, context, intent}));
                            }
                        });
                    }
                }
            };
            int i = f1497 + 41;
            f1494 = i % 128;
            if (i % 2 == 0) {
                int i2 = 8 / 0;
            }
            return r4;
        } catch (Exception e) {
            cq.m2437(cpVar.m2291(), m2509("ᜭ쓽╺ࢍᝨ䓰◶覟ᚣ䚦⟣讆ᒰ䃫⇸趑኷䋩⎨达Ⴏ䳽ⷵ膄Ả价⿣莐Თ䣿⧿薍᪠䫨⯽螞", 1 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern(), e);
            return null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final Object m2531(cp cpVar, List<Object> list, dr drVar) {
        try {
            final dt dtVar = (dt) cz.m2562(list, 0, dt.class);
            final List<Object> r7 = cz.m2563(list, 1);
            final dr drVar2 = drVar;
            final cp cpVar2 = cpVar;
            AnonymousClass13 r2 = new hd.e() {
                /* renamed from: ﻛ  reason: contains not printable characters */
                public final boolean m2540(hd hdVar, MediaPlayer mediaPlayer, int i, int i2) {
                    return dtVar.m2832(drVar2, cpVar2, cy.m2508(r7, new Object[]{this, hdVar, mediaPlayer, Integer.valueOf(i), Integer.valueOf(i2)})).m2843();
                }
            };
            f1494 = (f1497 + 79) % 128;
            return r2;
        } catch (Exception e) {
            cq.m2437(cpVar.m2291(), m2512((byte) (TextUtils.lastIndexOf("", '0', 0) + 40), "\u0001\u0002\u0002\u0003\u0002\u0004\u0005\u0002\u0000\u000b\b\t\n\u000b\u0005\t\u0000\u0011\t\u0007\u000e\u000f\t\f\u0000\u0002\u000f\n\u000f\u000b\u0014\u0000\u0014\u0007\u0013\b\u0003\u000b\u0000\u0002", View.MeasureSpec.getMode(0) + 40).intern(), e);
            return null;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final Object m2524(cp cpVar, List<Object> list, dr drVar) {
        try {
            final dt dtVar = (dt) cz.m2562(list, 0, dt.class);
            final List<Object> r8 = cz.m2563(list, 1);
            final dr drVar2 = drVar;
            final cp cpVar2 = cpVar;
            AnonymousClass15 r3 = new hk.d() {
                /* renamed from: ﾒ  reason: contains not printable characters */
                public final boolean m2543(hk hkVar, View view, MotionEvent motionEvent) {
                    return dtVar.m2832(drVar2, cpVar2, cy.m2508(r8, new Object[]{this, hkVar, view, motionEvent})).m2843();
                }
            };
            f1497 = (f1494 + 65) % 128;
            return r3;
        } catch (Exception e) {
            cq.m2437(cpVar.m2291(), m2509("ᨶ獪撬ᩳ搠惢᮸昵拻ᦫ怮擬ᾬ找曗ᶯﭠ氵棒Ꮄ凌温櫬ᆽ･栆泼ឡﵽ樫滿ᖳ", 1 - TextUtils.getOffsetAfter("", 0)).intern(), e);
            return null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final Object m2530(cp cpVar, List<Object> list, dr drVar) {
        try {
            final dt dtVar = (dt) cz.m2562(list, 0, dt.class);
            final List<Object> r7 = cz.m2563(list, 1);
            final dr drVar2 = drVar;
            final cp cpVar2 = cpVar;
            AnonymousClass9 r2 = new hc.d() {
                /* renamed from: ﻛ  reason: contains not printable characters */
                public final void m2559(hc hcVar, View view) {
                    dtVar.m2832(drVar2, cpVar2, cy.m2508(r7, new Object[]{this, hcVar, view}));
                }
            };
            int i = f1494 + 21;
            f1497 = i % 128;
            if (i % 2 == 0) {
                return r2;
            }
            throw null;
        } catch (Exception e) {
            cq.m2437(cpVar.m2291(), m2509("?ꃑ耨￐?⃜肤绂?⊊花糛?Ⓡ蒪竌?⛅蛺磷?⣛袱盲탙⫹誮瓐틐ⳝ貂狜퓌⻆躯烟훞ー", -MotionEvent.axisFromString("")).intern(), e);
            return null;
        }
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public final Object m2516(List<Object> list) {
        MediaPlayer mediaPlayer = (MediaPlayer) cz.m2562(list, 0, MediaPlayer.class);
        final hd.e eVar = (hd.e) cz.m2562(list, 1, hd.e.class);
        if (m2514(list, 2)) {
            jx.m3788(mediaPlayer, eVar);
            f1497 = (f1494 + 1) % 128;
        } else {
            jx.m3788(mediaPlayer, (hd.e) new hd.e() {
                /* renamed from: ﻛ  reason: contains not printable characters */
                public final boolean m2555(hd hdVar, MediaPlayer mediaPlayer, int i, int i2) {
                    final hd hdVar2 = hdVar;
                    final MediaPlayer mediaPlayer2 = mediaPlayer;
                    final int i3 = i;
                    final int i4 = i2;
                    s.m4065(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m2556() {
                            hd.e.this.m3180(hdVar2, mediaPlayer2, i3, i4);
                        }
                    });
                    return false;
                }
            });
        }
        f1494 = (f1497 + 39) % 128;
        return null;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public final Object m2523(List<Object> list) {
        f1497 = (f1494 + 47) % 128;
        MediaPlayer mediaPlayer = (MediaPlayer) cz.m2562(list, 0, MediaPlayer.class);
        final hf.c cVar = (hf.c) cz.m2562(list, 1, hf.c.class);
        if (!(!m2514(list, 2))) {
            f1497 = (f1494 + 49) % 128;
            jx.m3790(mediaPlayer, cVar);
        } else {
            jx.m3790(mediaPlayer, (hf.c) new hf.c() {
                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m2549(final hf hfVar, final MediaPlayer mediaPlayer) {
                    s.m4065(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m2550() {
                            hf.c.this.m3184(hfVar, mediaPlayer);
                        }
                    });
                }
            });
            f1494 = (f1497 + 59) % 128;
        }
        f1494 = (f1497 + 31) % 128;
        return null;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public final Object m2518(List<Object> list) {
        f1497 = (f1494 + 101) % 128;
        MediaPlayer mediaPlayer = (MediaPlayer) cz.m2562(list, 0, MediaPlayer.class);
        final hj.a aVar = (hj.a) cz.m2562(list, 1, hj.a.class);
        if (m2514(list, 2)) {
            jx.m3792(mediaPlayer, aVar);
        } else {
            jx.m3792(mediaPlayer, (hj.a) new hj.a() {
                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m2546(final hj hjVar, final MediaPlayer mediaPlayer) {
                    s.m4065(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m2547() {
                            hj.a.this.m3198(hjVar, mediaPlayer);
                        }
                    });
                }
            });
        }
        int i = f1494 + 23;
        f1497 = i % 128;
        if (i % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0022, code lost:
        if (m2514(r6, 4) != false) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0037, code lost:
        if (r6 != false) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x003d, code lost:
        com.ironsource.adqualitysdk.sdk.i.jx.m3789(r0, (com.ironsource.adqualitysdk.sdk.i.he.a) new com.ironsource.adqualitysdk.sdk.i.cy.AnonymousClass6());
     */
    /* renamed from: ﺙ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m2521(java.util.List<java.lang.Object> r6) {
        /*
            r5 = this;
            int r0 = f1497
            int r0 = r0 + 69
            int r1 = r0 % 128
            f1494 = r1
            r1 = 2
            int r0 = r0 % r1
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.he$a> r2 = com.ironsource.adqualitysdk.sdk.i.he.a.class
            java.lang.Class<android.media.MediaPlayer> r3 = android.media.MediaPlayer.class
            r4 = 0
            if (r0 != 0) goto L_0x0025
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r6, r4, r3)
            android.media.MediaPlayer r0 = (android.media.MediaPlayer) r0
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r6, r4, r2)
            com.ironsource.adqualitysdk.sdk.i.he$a r1 = (com.ironsource.adqualitysdk.sdk.i.he.a) r1
            r2 = 4
            boolean r6 = m2514((java.util.List<java.lang.Object>) r6, (int) r2)
            if (r6 == 0) goto L_0x003d
            goto L_0x0039
        L_0x0025:
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r6, r4, r3)
            android.media.MediaPlayer r0 = (android.media.MediaPlayer) r0
            r3 = 1
            java.lang.Object r2 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r6, r3, r2)
            com.ironsource.adqualitysdk.sdk.i.he$a r2 = (com.ironsource.adqualitysdk.sdk.i.he.a) r2
            boolean r6 = m2514((java.util.List<java.lang.Object>) r6, (int) r1)
            r1 = r2
            if (r6 == 0) goto L_0x003d
        L_0x0039:
            com.ironsource.adqualitysdk.sdk.i.jx.m3789((android.media.MediaPlayer) r0, (com.ironsource.adqualitysdk.sdk.i.he.a) r1)
            goto L_0x0045
        L_0x003d:
            com.ironsource.adqualitysdk.sdk.i.cy$6 r6 = new com.ironsource.adqualitysdk.sdk.i.cy$6
            r6.<init>()
            com.ironsource.adqualitysdk.sdk.i.jx.m3789((android.media.MediaPlayer) r0, (com.ironsource.adqualitysdk.sdk.i.he.a) r6)
        L_0x0045:
            int r6 = f1497
            int r6 = r6 + 111
            int r6 = r6 % 128
            f1494 = r6
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cy.m2521(java.util.List):java.lang.Object");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static List<Object> m2513(List<Object> list, Object... objArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(objArr));
        if (list != null) {
            f1494 = (f1497 + 81) % 128;
            arrayList.addAll(list);
        }
        int i = f1494 + 97;
        f1497 = i % 128;
        if (i % 2 == 0) {
            return arrayList;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Object m2527(List<Object> list) {
        f1494 = (f1497 + 77) % 128;
        View view = (View) cz.m2562(list, 0, View.class);
        final hk.d dVar = (hk.d) cz.m2562(list, 1, hk.d.class);
        if (m2514(list, 2)) {
            jx.m3786(view, dVar);
            f1497 = (f1494 + 115) % 128;
        } else {
            jx.m3786(view, (hk.d) new hk.d() {
                /* renamed from: ﾒ  reason: contains not printable characters */
                public final boolean m2541(final hk hkVar, final View view, final MotionEvent motionEvent) {
                    s.m4065(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m2542() {
                            hk.d.this.m3200(hkVar, view, motionEvent);
                        }
                    });
                    return false;
                }
            });
        }
        int i = f1497 + 65;
        f1494 = i % 128;
        if (i % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Object m2528(cp cpVar, List<Object> list, dr drVar) {
        try {
            final dt dtVar = (dt) cz.m2562(list, 0, dt.class);
            final List<Object> r7 = cz.m2563(list, 1);
            final dr drVar2 = drVar;
            final cp cpVar2 = cpVar;
            AnonymousClass11 r2 = new hf.c() {
                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m2537(hf hfVar, MediaPlayer mediaPlayer) {
                    dtVar.m2832(drVar2, cpVar2, cy.m2508(r7, new Object[]{this, hfVar, mediaPlayer}));
                }
            };
            f1494 = (f1497 + 21) % 128;
            return r2;
        } catch (Exception e) {
            cq.m2437(cpVar.m2291(), m2509("扉眻㥚媮戌㧖?揇㯃?懔㷘?染㾈?旜Ｐ㇝펢毵ﴼ㏑톾槄אַ㗳힥濽浪㟝햿淈⧡쮗珙⯳즃燴ⷩ쾉", -TextUtils.lastIndexOf("", '0', 0, 0)).intern(), e);
            return null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static boolean m2514(List<Object> list, int i) {
        if (list.size() > i) {
            int i2 = f1497 + 15;
            f1494 = i2 % 128;
            int i3 = i2 % 2;
            Boolean bool = (Boolean) cz.m2562(list, i, Boolean.class);
            if (i3 == 0) {
                bool.booleanValue();
                throw null;
            } else if (bool.booleanValue()) {
                int i4 = f1497 + 99;
                f1494 = i4 % 128;
                if (i4 % 2 != 0) {
                    return true;
                }
                throw null;
            }
        }
        f1494 = (f1497 + 71) % 128;
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2512(byte r8, java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
            monitor-enter(r0)
            char[] r1 = f1496     // Catch:{ all -> 0x001e }
            char r2 = f1495     // Catch:{ all -> 0x001e }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cy.m2512(byte, java.lang.String, int):java.lang.String");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2509(java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
            monitor-enter(r0)
            long r1 = f1498     // Catch:{ all -> 0x0034 }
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
            long r7 = f1498     // Catch:{ all -> 0x0034 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cy.m2509(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Object m2526(final cp cpVar, List<Object> list) {
        final String str;
        f1494 = (f1497 + 105) % 128;
        final boolean z = false;
        Class cls = (Class) cz.m2562(list, 0, Class.class);
        Object r2 = cz.m2562(list, 1, Object.class);
        if (list.size() > 2) {
            z = ((Boolean) cz.m2562(list, 2, Boolean.class)).booleanValue();
        }
        if (list.size() > 3) {
            str = (String) cz.m2562(list, 3, String.class);
            f1497 = (f1494 + 17) % 128;
        } else {
            str = cls.getSimpleName();
        }
        return ka.m3840(cls, r2, new ka.e() {

            /* renamed from: ﱟ  reason: contains not printable characters */
            private static int f1515 = 0;

            /* renamed from: ﻏ  reason: contains not printable characters */
            private static int f1516 = 1;

            /* renamed from: ｋ  reason: contains not printable characters */
            private static char[] f1517 = {23, 128, 278, 301, 299, 299, 260, 255, 294, 301, 301, 296, 293, 294, 293, 254, 16, ' ', 'G', 'n', 'G', 'B', 'i', 'k', 'n', 'l', 'i', 'A', 137, 144, 139, 135, 'c', 'f', 136, 134};

            /* JADX WARNING: Code restructure failed: missing block: B:5:0x0011, code lost:
                if (r7 != null) goto L_0x001a;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:9:0x0018, code lost:
                if (r7 != null) goto L_0x001a;
             */
            /* renamed from: ﻐ  reason: contains not printable characters */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void m2536(java.lang.Object r6, java.lang.reflect.Method r7, java.lang.Object[] r8) {
                /*
                    r5 = this;
                    int r0 = f1516
                    int r0 = r0 + 77
                    int r1 = r0 % 128
                    f1515 = r1
                    int r0 = r0 % 2
                    r1 = 1
                    r2 = 0
                    if (r0 == 0) goto L_0x0018
                    r0 = 47
                    int r0 = r0 / r2
                    if (r7 == 0) goto L_0x00de
                    goto L_0x001a
                L_0x0014:
                    r6 = move-exception
                    throw r6
                L_0x0016:
                    r6 = move-exception
                    goto L_0x007d
                L_0x0018:
                    if (r7 == 0) goto L_0x00de
                L_0x001a:
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0016 }
                    r0.<init>()     // Catch:{ Exception -> 0x0016 }
                    java.lang.String r3 = r7     // Catch:{ Exception -> 0x0016 }
                    r0.append(r3)     // Catch:{ Exception -> 0x0016 }
                    int[] r3 = new int[]{r2, r1, r2, r2}     // Catch:{ Exception -> 0x0016 }
                    java.lang.String r4 = "\u0000"
                    java.lang.String r3 = m2535((boolean) r2, (int[]) r3, (java.lang.String) r4)     // Catch:{ Exception -> 0x0016 }
                    java.lang.String r3 = r3.intern()     // Catch:{ Exception -> 0x0016 }
                    r0.append(r3)     // Catch:{ Exception -> 0x0016 }
                    java.lang.String r3 = r7.getName()     // Catch:{ Exception -> 0x0016 }
                    r0.append(r3)     // Catch:{ Exception -> 0x0016 }
                    java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0016 }
                    com.ironsource.adqualitysdk.sdk.i.hg r6 = (com.ironsource.adqualitysdk.sdk.i.hg) r6     // Catch:{ Exception -> 0x0016 }
                    if (r8 == 0) goto L_0x0049
                    java.util.List r8 = java.util.Arrays.asList(r8)     // Catch:{ Exception -> 0x0016 }
                    goto L_0x004e
                L_0x0049:
                    java.util.ArrayList r8 = new java.util.ArrayList     // Catch:{ Exception -> 0x0016 }
                    r8.<init>()     // Catch:{ Exception -> 0x0016 }
                L_0x004e:
                    java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch:{ Exception -> 0x0016 }
                    java.util.List r6 = com.ironsource.adqualitysdk.sdk.i.cy.m2508((java.util.List) r8, (java.lang.Object[]) r6)     // Catch:{ Exception -> 0x0016 }
                    java.util.ArrayList r8 = new java.util.ArrayList     // Catch:{ Exception -> 0x0016 }
                    r8.<init>()     // Catch:{ Exception -> 0x0016 }
                    boolean r3 = r1     // Catch:{ Exception -> 0x0016 }
                    if (r3 == 0) goto L_0x0073
                    int r3 = f1515
                    int r3 = r3 + 113
                    int r3 = r3 % 128
                    f1516 = r3
                    r8.add(r6)     // Catch:{ Exception -> 0x0016 }
                    int r6 = f1515
                    int r6 = r6 + 97
                    int r6 = r6 % 128
                    f1516 = r6
                    r6 = r8
                L_0x0073:
                    com.ironsource.adqualitysdk.sdk.i.cp r8 = r6     // Catch:{ Exception -> 0x0016 }
                    com.ironsource.adqualitysdk.sdk.i.ch r8 = r8.m2290()     // Catch:{ Exception -> 0x0016 }
                    r8.m2121(r0, r6)     // Catch:{ Exception -> 0x0016 }
                    goto L_0x00de
                L_0x007d:
                    com.ironsource.adqualitysdk.sdk.i.cp r8 = r6
                    java.lang.String r8 = r8.m2291()
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    r0.<init>()
                    r3 = 15
                    r4 = 187(0xbb, float:2.62E-43)
                    int[] r3 = new int[]{r1, r3, r4, r2}
                    java.lang.String r4 = "\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001"
                    java.lang.String r3 = m2535((boolean) r2, (int[]) r3, (java.lang.String) r4)
                    java.lang.String r3 = r3.intern()
                    r0.append(r3)
                    java.lang.String r7 = r7.getName()
                    r0.append(r7)
                    r7 = 16
                    r3 = 11
                    int[] r7 = new int[]{r7, r3, r2, r1}
                    java.lang.String r2 = "\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000"
                    java.lang.String r7 = m2535((boolean) r1, (int[]) r7, (java.lang.String) r2)
                    java.lang.String r7 = r7.intern()
                    r0.append(r7)
                    java.lang.String r7 = r7
                    r0.append(r7)
                    r7 = 29
                    r2 = 6
                    r3 = 27
                    r4 = 9
                    int[] r7 = new int[]{r3, r4, r7, r2}
                    java.lang.String r2 = "\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001"
                    java.lang.String r7 = m2535((boolean) r1, (int[]) r7, (java.lang.String) r2)
                    java.lang.String r7 = r7.intern()
                    r0.append(r7)
                    java.lang.String r7 = r0.toString()
                    com.ironsource.adqualitysdk.sdk.i.cq.m2437(r8, r7, r6)
                    return
                L_0x00de:
                    int r6 = f1515
                    int r6 = r6 + 125
                    int r7 = r6 % 128
                    f1516 = r7
                    int r6 = r6 % 2
                    if (r6 != 0) goto L_0x00ed
                    r6 = 18
                    int r6 = r6 / r2
                L_0x00ed:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cy.AnonymousClass10.m2536(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):void");
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
            /* JADX WARNING: Failed to insert additional move for type inference */
            /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
            /* JADX WARNING: Multi-variable type inference failed */
            /* renamed from: ﻐ  reason: contains not printable characters */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String m2535(boolean r12, int[] r13, java.lang.String r14) {
                /*
                    if (r14 == 0) goto L_0x0008
                    java.lang.String r0 = "ISO-8859-1"
                    byte[] r14 = r14.getBytes(r0)
                L_0x0008:
                    byte[] r14 = (byte[]) r14
                    java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.h.f2208
                    monitor-enter(r0)
                    r1 = 0
                    r2 = r13[r1]     // Catch:{ all -> 0x0038 }
                    r3 = 1
                    r4 = r13[r3]     // Catch:{ all -> 0x0038 }
                    r5 = 2
                    r6 = r13[r5]     // Catch:{ all -> 0x0038 }
                    r7 = 3
                    r7 = r13[r7]     // Catch:{ all -> 0x0038 }
                    char[] r8 = f1517     // Catch:{ all -> 0x0038 }
                    char[] r9 = new char[r4]     // Catch:{ all -> 0x0038 }
                    java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch:{ all -> 0x0038 }
                    if (r14 == 0) goto L_0x0049
                    char[] r2 = new char[r4]     // Catch:{ all -> 0x0038 }
                    com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
                    r8 = r1
                L_0x0027:
                    int r10 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                    if (r10 >= r4) goto L_0x0048
                    byte r11 = r14[r10]     // Catch:{ all -> 0x0038 }
                    if (r11 != r3) goto L_0x003a
                    char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
                    int r11 = r11 << r3
                    int r11 = r11 + r3
                    int r11 = r11 - r8
                    char r8 = (char) r11     // Catch:{ all -> 0x0038 }
                    r2[r10] = r8     // Catch:{ all -> 0x0038 }
                    goto L_0x0041
                L_0x0038:
                    r12 = move-exception
                    goto L_0x008b
                L_0x003a:
                    char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
                    int r11 = r11 << r3
                    int r11 = r11 - r8
                    char r8 = (char) r11     // Catch:{ all -> 0x0038 }
                    r2[r10] = r8     // Catch:{ all -> 0x0038 }
                L_0x0041:
                    char r8 = r2[r10]     // Catch:{ all -> 0x0038 }
                    int r10 = r10 + 1
                    com.ironsource.adqualitysdk.sdk.i.h.f2207 = r10     // Catch:{ all -> 0x0038 }
                    goto L_0x0027
                L_0x0048:
                    r9 = r2
                L_0x0049:
                    if (r7 <= 0) goto L_0x0058
                    char[] r14 = new char[r4]     // Catch:{ all -> 0x0038 }
                    java.lang.System.arraycopy(r9, r1, r14, r1, r4)     // Catch:{ all -> 0x0038 }
                    int r2 = r4 - r7
                    java.lang.System.arraycopy(r14, r1, r9, r2, r7)     // Catch:{ all -> 0x0038 }
                    java.lang.System.arraycopy(r14, r7, r9, r1, r2)     // Catch:{ all -> 0x0038 }
                L_0x0058:
                    if (r12 == 0) goto L_0x006f
                    char[] r12 = new char[r4]     // Catch:{ all -> 0x0038 }
                    com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
                L_0x005e:
                    int r14 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                    if (r14 >= r4) goto L_0x006e
                    int r2 = r4 - r14
                    int r2 = r2 - r3
                    char r2 = r9[r2]     // Catch:{ all -> 0x0038 }
                    r12[r14] = r2     // Catch:{ all -> 0x0038 }
                    int r14 = r14 + 1
                    com.ironsource.adqualitysdk.sdk.i.h.f2207 = r14     // Catch:{ all -> 0x0038 }
                    goto L_0x005e
                L_0x006e:
                    r9 = r12
                L_0x006f:
                    if (r6 <= 0) goto L_0x0084
                    com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
                L_0x0073:
                    int r12 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                    if (r12 >= r4) goto L_0x0084
                    char r14 = r9[r12]     // Catch:{ all -> 0x0038 }
                    r1 = r13[r5]     // Catch:{ all -> 0x0038 }
                    int r14 = r14 - r1
                    char r14 = (char) r14     // Catch:{ all -> 0x0038 }
                    r9[r12] = r14     // Catch:{ all -> 0x0038 }
                    int r12 = r12 + 1
                    com.ironsource.adqualitysdk.sdk.i.h.f2207 = r12     // Catch:{ all -> 0x0038 }
                    goto L_0x0073
                L_0x0084:
                    java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0038 }
                    r12.<init>(r9)     // Catch:{ all -> 0x0038 }
                    monitor-exit(r0)     // Catch:{ all -> 0x0038 }
                    return r12
                L_0x008b:
                    monitor-exit(r0)
                    throw r12
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cy.AnonymousClass10.m2535(boolean, int[], java.lang.String):java.lang.String");
            }
        });
    }
}
