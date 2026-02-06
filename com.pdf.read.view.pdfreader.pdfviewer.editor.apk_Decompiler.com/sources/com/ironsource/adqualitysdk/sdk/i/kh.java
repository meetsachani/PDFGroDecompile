package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ExpandableListView;
import java.lang.reflect.Field;
import java.util.List;

public final class kh {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f2878 = 0;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static d f2879 = new d((byte) 0);

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2880 = 1;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static d f2881 = new d((byte) 0);

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f2882;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static boolean f2883 = true;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static boolean f2884 = true;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static boolean f2885 = false;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static boolean f2886 = true;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static boolean f2887 = false;

    static {
        m3913();
        int i = f2882 + 107;
        f2880 = i % 128;
        if (i % 2 == 0) {
            int i2 = 44 / 0;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static boolean m3911(WebView webView) {
        f2882 = (f2880 + 51) % 128;
        boolean z = m3919(webView) instanceof hh;
        int i = f2880 + 25;
        f2882 = i % 128;
        if (i % 2 == 0) {
            return z;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m3913() {
        f2878 = 71;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static void m3918(WebView webView, String str) {
        int i = f2882;
        f2880 = (i + 105) % 128;
        if (webView != null) {
            f2880 = (i + 11) % 128;
            if (webView.getHandler() != null || webView.getRootView() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(m3917((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 15, 22 - ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getJumpTapTimeout() >> 16) + 166, "\r\u0002\u0017\u0006ￛ\u0015\u0011\n\u0013\u0004\u0014\u0002\u0017\u0002\u000bￃ￉\u0003\u0010\u0015\u0002￉", true).intern());
                sb.append(str);
                sb.append(m3917(3 - TextUtils.getOffsetAfter("", 0), 5 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 113, "￾￾￷\u0010", true).intern());
                webView.loadUrl(sb.toString());
            }
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static synchronized av m3920() {
        av r1;
        synchronized (kh.class) {
            f2880 = (f2882 + 43) % 128;
            r1 = as.m541().m554();
            f2880 = (f2882 + 61) % 128;
        }
        return r1;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static ht<WebChromeClient> m3922(WebView webView) {
        int i = f2882 + 15;
        f2880 = i % 128;
        if (i % 2 != 0) {
            m3921(webView.getContext());
            return m3923(webView, m3916(), f2881);
        }
        m3921(webView.getContext());
        m3923(webView, m3916(), f2881);
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static boolean m3910(Context context) {
        boolean z;
        if (f2883) {
            try {
                f2883 = false;
                WebView webView = new WebView(context);
                hh hhVar = new hh((WebViewClient) null, new WebViewClient() {
                });
                webView.setWebViewClient(hhVar);
                if (hhVar == webView.getWebViewClient()) {
                    int i = f2880 + 95;
                    f2882 = i % 128;
                    if (i % 2 == 0) {
                        z = true;
                        f2887 = z;
                    }
                }
                z = false;
                f2887 = z;
            } catch (Throwable th) {
                kb.m3855(m3917(4 - ImageFormat.getBitsPerPixel(0), 12 - (ViewConfiguration.getTouchSlop() >> 8), 174 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), "￯\u000e\u0003\u0006\r￱￿￼￰\u0003￿\u0011", false).intern(), m3917(((Process.getThreadPriority(0) + 20) >> 6) + 24, ExpandableListView.getPackedPositionGroup(0) + 36, (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 164, "￹ￂ\u0007\u000f\u0003\u0015ￂ\b\u000bￂ\t\u0010\u000b\r\u0005\u0007\n\u0005ￂ\u0014\u0011\u0014\u0014￧\u0016\u0010\u0007\u000b\u000e￥\u0019\u0007\u000b￸\u0004\u0007", true).intern(), th, false);
            }
        }
        boolean z2 = f2887;
        f2882 = (f2880 + 101) % 128;
        return z2;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static ht<WebViewClient> m3912(WebView webView) {
        f2882 = (f2880 + 91) % 128;
        m3921(webView.getContext());
        ht<WebViewClient> r2 = m3923(webView, m3908(), f2879);
        int i = f2880 + 47;
        f2882 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0018, code lost:
        if (m3920().m673() != false) goto L_0x0028;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0025, code lost:
        if ((!m3920().m673()) != false) goto L_0x003f;
     */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.webkit.WebViewClient m3919(android.webkit.WebView r7) {
        /*
            int r0 = f2882
            int r0 = r0 + 19
            int r1 = r0 % 128
            f2880 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L_0x001b
            com.ironsource.adqualitysdk.sdk.i.av r0 = m3920()
            boolean r0 = r0.m673()
            r2 = 57
            int r2 = r2 / r1
            if (r0 == 0) goto L_0x003f
            goto L_0x0028
        L_0x001b:
            com.ironsource.adqualitysdk.sdk.i.av r0 = m3920()
            boolean r0 = r0.m673()
            r0 = r0 ^ 1
            if (r0 == 0) goto L_0x0028
            goto L_0x003f
        L_0x0028:
            int r0 = f2880
            int r0 = r0 + 33
            int r0 = r0 % 128
            f2882 = r0
            android.content.Context r0 = r7.getContext()
            boolean r0 = m3910((android.content.Context) r0)
            if (r0 == 0) goto L_0x003f
            android.webkit.WebViewClient r7 = r7.getWebViewClient()
            goto L_0x004b
        L_0x003f:
            com.ironsource.adqualitysdk.sdk.i.ht r7 = m3912(r7)
            if (r7 == 0) goto L_0x0054
            java.lang.Object r7 = r7.m3267()
            android.webkit.WebViewClient r7 = (android.webkit.WebViewClient) r7
        L_0x004b:
            int r0 = f2882
            int r0 = r0 + 33
            int r0 = r0 % 128
            f2880 = r0
            return r7
        L_0x0054:
            java.lang.RuntimeException r7 = new java.lang.RuntimeException
            java.lang.String r0 = ""
            r2 = 48
            int r0 = android.text.TextUtils.lastIndexOf(r0, r2, r1)
            int r0 = 11 - r0
            int r2 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r2 = r2 >> 8
            int r2 = 33 - r2
            long r3 = android.os.SystemClock.uptimeMillis()
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r3 = 165 - r3
            java.lang.String r4 = "￦\u000f\f\b\u0011\u0017ￃ\t\f\b\u000f\u0007￦\u0012\u0018\u000f\u0007\u0011ￊ\u0017ￃ\t\f\u0011\u0007ￃ￺\b\u0005￹\f\b\u001a"
            java.lang.String r0 = m3917(r0, r2, r3, r4, r1)
            java.lang.String r0 = r0.intern()
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.kh.m3919(android.webkit.WebView):android.webkit.WebViewClient");
    }

    public static class d {

        /* renamed from: ﻐ  reason: contains not printable characters */
        private boolean f2889;

        /* renamed from: ｋ  reason: contains not printable characters */
        private boolean f2890;

        private d() {
            this.f2890 = false;
            this.f2889 = false;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private boolean m3930() {
            return this.f2890;
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        public final void m3931() {
            this.f2890 = true;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final boolean m3932() {
            return this.f2889;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final boolean m3933() {
            return m3930() || m3932();
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public final void m3934() {
            this.f2889 = true;
        }

        public /* synthetic */ d(byte b2) {
            this();
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static WebChromeClient m3914(WebView webView) {
        WebChromeClient webChromeClient;
        f2882 = (f2880 + 15) % 128;
        f2882 = (f2880 + 101) % 128;
        if (!m3920().m668() || !m3926(webView.getContext())) {
            ht<WebChromeClient> r5 = m3922(webView);
            if (r5 != null) {
                webChromeClient = r5.m3267();
            } else {
                throw new RuntimeException(m3917(View.MeasureSpec.getSize(0) + 29, KeyEvent.getDeadChar(0, 0) + 35, Process.getGidForName("") + 166, "\u0016\u0010\u0007\u000b\u000e￥\u0007\u000f\u0011\u0014\n￥\u0004\u0007￹ￂ\u0006\u0010\u000b\bￂ\u0016￉\u0010\u0006\u000e\u0017\u0011￥\u0006\u000e\u0007\u000b\bￂ", true).intern());
            }
        } else {
            webChromeClient = webView.getWebChromeClient();
        }
        int i = f2882 + 117;
        f2880 = i % 128;
        if (i % 2 == 0) {
            int i2 = 87 / 0;
        }
        return webChromeClient;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static boolean m3926(Context context) {
        if (f2886) {
            boolean z = false;
            f2886 = false;
            WebView webView = new WebView(context);
            hl hlVar = new hl((WebChromeClient) null, new WebChromeClient() {
            });
            webView.setWebChromeClient(hlVar);
            if (hlVar == webView.getWebChromeClient()) {
                f2882 = (f2880 + 21) % 128;
                z = true;
            } else {
                f2880 = (f2882 + 85) % 128;
            }
            f2885 = z;
        }
        return f2885;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static void m3921(Context context) {
        f2880 = (f2882 + 67) % 128;
        if (f2884) {
            f2884 = false;
            try {
                WebView webView = new WebView(context);
                hh hhVar = new hh((WebViewClient) null, new WebViewClient() {
                });
                webView.setWebViewClient(hhVar);
                hl hlVar = new hl((WebChromeClient) null, new WebChromeClient() {
                });
                webView.setWebChromeClient(hlVar);
                f2879 = m3909(webView, hhVar, m3908());
                f2881 = m3909(webView, hlVar, m3916());
                f2880 = (f2882 + 43) % 128;
            } catch (Throwable th) {
                kb.m3855(m3917(5 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (ViewConfiguration.getScrollBarSize() >> 8) + 12, ImageFormat.getBitsPerPixel(0) + 174, "￯\u000e\u0003\u0006\r￱￿￼￰\u0003￿\u0011", false).intern(), m3917((ViewConfiguration.getWindowTouchSlop() >> 8) + 11, (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 31, Gravity.getAbsoluteGravity(0, 0) + 167, "\u000b\u0003\u0005\b\u0003￀\u0012\u000f\u0012\u0012￥\u0013\u0014\u000e\u0005\t\f\u0003￀\u0012\u0005\u000e\u000e\t￀\u0012\u000f\u0006￀\u0007\u000e\t", true).intern(), th, false);
            }
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static <T> d m3909(WebView webView, T t, hy hyVar) {
        d dVar = new d((byte) 0);
        ht<T> r3 = m3924(webView, hyVar, m3920().m672(), m3920().m670());
        if (r3 != null) {
            f2880 = (f2882 + 59) % 128;
            T r32 = r3.m3267();
            if (r32 == t) {
                int i = f2880 + 95;
                f2882 = i % 128;
                if (i % 2 == 0) {
                    dVar.m3931();
                } else {
                    dVar.m3931();
                    throw null;
                }
            } else {
                ht<T> r33 = m3915(r32, hyVar, m3920().m671(), m3920().m669());
                if (r33 != null && r33.m3267() == t) {
                    f2880 = (f2882 + 89) % 128;
                    dVar.m3934();
                }
            }
        }
        return dVar;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static <T> ht<T> m3915(T t, hy hyVar, List<String> list, int i) {
        f2882 = (f2880 + 87) % 128;
        ht<T> r1 = m3925((Object) t, hyVar, list, i);
        int i2 = f2882 + 57;
        f2880 = i2 % 128;
        if (i2 % 2 != 0) {
            return r1;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static hy m3916() {
        AnonymousClass9 r0 = new hy() {
            /* renamed from: ﾇ  reason: contains not printable characters */
            public final boolean m3929(ht htVar) {
                return WebChromeClient.class.equals(htVar.m3268().getType());
            }
        };
        int i = f2882 + 65;
        f2880 = i % 128;
        if (i % 2 != 0) {
            return r0;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3917(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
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
            int r5 = f2878     // Catch:{ all -> 0x002f }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.kh.m3917(int, int, int, java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static <T> ht<T> m3923(WebView webView, hy hyVar, d dVar) {
        int i = f2882 + 115;
        f2880 = i % 128;
        if (i % 2 != 0) {
            try {
                if (dVar.m3933()) {
                    int i2 = f2880 + 107;
                    f2882 = i2 % 128;
                    if (i2 % 2 == 0) {
                        ht<T> r8 = m3924(webView, hyVar, m3920().m672(), m3920().m670());
                        if (dVar.m3932() && r8 != null) {
                            T r10 = r8.m3267();
                            if (r10 != null) {
                                if (!r10.getClass().equals(r8.m3268().getType())) {
                                    r8 = m3915(r10, hyVar, m3920().m671(), m3920().m669());
                                }
                            }
                            return r8;
                        }
                        int i3 = f2880 + 71;
                        f2882 = i3 % 128;
                        if (i3 % 2 == 0) {
                            return r8;
                        }
                        throw null;
                    }
                    m3924(webView, hyVar, m3920().m672(), m3920().m670());
                    dVar.m3932();
                    throw null;
                }
            } catch (Throwable th) {
                kb.m3855(m3917((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 5, 12 - TextUtils.getOffsetAfter("", 0), 173 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), "￯\u000e\u0003\u0006\r￱￿￼￰\u0003￿\u0011", false).intern(), m3917(1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 26 - (ViewConfiguration.getTouchSlop() >> 8), 169 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), "￤\u0003\u000b\u0004\b\u0005﾿\u0013\r\u0004\b\u000b\u0002﾿\u0006\r\b\u0013\u0013\u0004\u0006﾿\u0011\u000e\u0011\u0011", true).intern(), th, false);
            }
            int i4 = f2880 + 37;
            f2882 = i4 % 128;
            if (i4 % 2 == 0) {
                return null;
            }
            throw null;
        }
        dVar.m3933();
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static hy m3908() {
        AnonymousClass6 r0 = new hy() {
            /* renamed from: ﾇ  reason: contains not printable characters */
            public final boolean m3928(ht htVar) {
                return WebViewClient.class.equals(htVar.m3268().getType());
            }
        };
        int i = f2880 + 67;
        f2882 = i % 128;
        if (i % 2 != 0) {
            int i2 = 38 / 0;
        }
        return r0;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static <T> ht<T> m3924(WebView webView, hy hyVar, List<String> list, int i) {
        f2880 = (f2882 + 77) % 128;
        ht<T> r1 = m3925((Object) webView, hyVar, list, i);
        int i2 = f2880 + 89;
        f2882 = i2 % 128;
        if (i2 % 2 == 0) {
            return r1;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static <T> ht<T> m3925(Object obj, hy hyVar, final List<String> list, int i) {
        ht<T> r7 = hr.m3249().m3252().m3322(obj, hyVar, new hq() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Field[] m3927(Object obj) {
                hr.m3249().m3251();
                return ho.m3218(obj.getClass(), true, -1, list);
            }
        }, list, i);
        f2880 = (f2882 + 55) % 128;
        return r7;
    }
}
