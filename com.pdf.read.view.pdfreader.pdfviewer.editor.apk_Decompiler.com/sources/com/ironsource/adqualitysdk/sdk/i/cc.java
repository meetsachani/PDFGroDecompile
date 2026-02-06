package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.media3.common.PlaybackException;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.unity3d.ads.IUnityAdsListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.webview.WebView;
import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.bridge.Invocation;
import com.unity3d.services.core.webview.bridge.NativeCallback;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class cc extends bg {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static char f1205 = 41215;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static char f1206 = 11262;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f1207 = 1;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static char f1208 = 13939;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f1209 = 0;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f1210 = 29;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char[] f1211 = {'J', 'r', 139, 134, 145, 150, '^', 129, 144, 'f', 'i', 130, 143, 'b', 149, 'q', '_', 't', 127, 's', 148, 141, 'o', 142, 146, 147, 'j', 140, 151, '~', '`', 138, 128, 'p', 133, 'e', 137, 131, 132, 'm', 'l', 'd', 'a', 'v', 'n', 'c'};

    /* renamed from: ｋ  reason: contains not printable characters */
    private static boolean f1212 = true;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char f1213 = 1009;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static boolean f1214 = true;

    public class a extends WebViewApp implements hg<WebViewApp> {

        /* renamed from: ﮌ  reason: contains not printable characters */
        private static int f1223 = 1;

        /* renamed from: ﮐ  reason: contains not printable characters */
        private static char f1224 = '䂎';

        /* renamed from: ﱟ  reason: contains not printable characters */
        private static int f1225 = 0;

        /* renamed from: ﱡ  reason: contains not printable characters */
        private static char f1226 = 'ꨈ';

        /* renamed from: ﺙ  reason: contains not printable characters */
        private static char f1227 = '\u0006';

        /* renamed from: ﻏ  reason: contains not printable characters */
        private static char[] f1228 = {'W', 'e', 'b', 'V', 'i', 'w', 'A', 'p', '.', 's', 't', 'F', 'a', 'l', 'u', 'r', 'M', 'g', 'C', 'o', 'd', 'I', 'n', 'z', 'v', 'k', 'h', 'c', 'm', 'E', 'S', 'X', 'Y', 'Z', '[', '\\'};

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static char f1229 = '';

        /* renamed from: ﾒ  reason: contains not printable characters */
        private static char f1230 = 'ᗂ';

        /* renamed from: ｋ  reason: contains not printable characters */
        private WebViewApp f1232;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private ch f1233;

        public a(WebViewApp webViewApp, ch chVar) {
            this.f1232 = webViewApp;
            this.f1233 = chVar;
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        private WebViewApp m2024() {
            int i = f1225 + 105;
            f1223 = i % 128;
            if (i % 2 != 0) {
                return this.f1232;
            }
            throw null;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﾒ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m2026(byte r8, java.lang.String r9, int r10) {
            /*
                if (r9 == 0) goto L_0x0006
                char[] r9 = r9.toCharArray()
            L_0x0006:
                char[] r9 = (char[]) r9
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
                monitor-enter(r0)
                char[] r1 = f1228     // Catch:{ all -> 0x001e }
                char r2 = f1227     // Catch:{ all -> 0x001e }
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
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cc.a.m2026(byte, java.lang.String, int):java.lang.String");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0033, code lost:
            if (r6.f1232 != null) goto L_0x005b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x0059, code lost:
            if (r6.f1232 != null) goto L_0x005b;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void addCallback(com.unity3d.services.core.webview.bridge.NativeCallback r7) {
            /*
                r6 = this;
                int r0 = f1225
                int r0 = r0 + 21
                int r1 = r0 % 128
                f1223 = r1
                int r0 = r0 % 2
                java.lang.String r1 = "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000bßß\u0006\u000eÓÓ\u0018\u0012ÛÛ\u0000\u000e\u001c\u001a"
                r2 = 0
                if (r0 != 0) goto L_0x0036
                com.ironsource.adqualitysdk.sdk.i.cc r0 = com.ironsource.adqualitysdk.sdk.i.cc.this
                com.ironsource.adqualitysdk.sdk.i.ch r3 = r6.f1233
                r4 = 22
                int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r2)
                int r4 = r4 << r5
                byte r4 = (byte) r4
                int r5 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r5 = (byte) r5
                int r5 = r5 * 113
                java.lang.String r1 = m2026(r4, r1, r5)
                java.lang.String r1 = r1.intern()
                java.lang.Object[] r4 = new java.lang.Object[r2]
                r4[r2] = r7
                r0.m1017(r6, r3, r1, r4)
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1232
                if (r0 == 0) goto L_0x0060
                goto L_0x005b
            L_0x0036:
                com.ironsource.adqualitysdk.sdk.i.cc r0 = com.ironsource.adqualitysdk.sdk.i.cc.this
                com.ironsource.adqualitysdk.sdk.i.ch r3 = r6.f1233
                int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r2)
                int r2 = r2 + 111
                byte r2 = (byte) r2
                int r4 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r4 = (byte) r4
                int r4 = r4 + 23
                java.lang.String r1 = m2026(r2, r1, r4)
                java.lang.String r1 = r1.intern()
                java.lang.Object[] r2 = new java.lang.Object[]{r7}
                r0.m1017(r6, r3, r1, r2)
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1232
                if (r0 == 0) goto L_0x0060
            L_0x005b:
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1232
                r0.addCallback(r7)
            L_0x0060:
                int r7 = f1225
                int r7 = r7 + 59
                int r0 = r7 % 128
                f1223 = r0
                int r7 = r7 % 2
                if (r7 == 0) goto L_0x006d
                return
            L_0x006d:
                r7 = 0
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cc.a.addCallback(com.unity3d.services.core.webview.bridge.NativeCallback):void");
        }

        public NativeCallback getCallback(String str) {
            int i = f1225 + 25;
            f1223 = i % 128;
            if (i % 2 == 0) {
                cc ccVar = cc.this;
                ch chVar = this.f1233;
                String intern = m2025("者뭇Ꮦ援햋緣䬬쐤ﭶ艐蚋絉盆鈒퇑ꐇ⠢⪕㓀늏", 117 / (TypedValue.complexToFloat(0) > 1.0f ? 1 : (TypedValue.complexToFloat(0) == 1.0f ? 0 : -1))).intern();
                Object[] objArr = new Object[1];
                objArr[1] = str;
                ccVar.m1017(this, chVar, intern, objArr);
                if (this.f1232 == null) {
                    return null;
                }
            } else {
                cc.this.m1017(this, this.f1233, m2025("者뭇Ꮦ援햋緣䬬쐤ﭶ艐蚋絉盆鈒퇑ꐇ⠢⪕㓀늏", 22 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), str);
                if (this.f1232 == null) {
                    return null;
                }
            }
            f1223 = (f1225 + 93) % 128;
            NativeCallback callback = this.f1232.getCallback(str);
            int i2 = f1223 + 51;
            f1225 = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 18 / 0;
            }
            return callback;
        }

        public Configuration getConfiguration() {
            cc.this.m1017(this, this.f1233, m2025("者뭇Ꮦ援햋緣䬬쐤ﭶ艐蚋絉盆렶櫤঒枖뙹㡢李挫ᕕꧪ圪꿌럥", Color.rgb(0, 0, 0) + 16777243).intern(), new Object[0]);
            WebViewApp webViewApp = this.f1232;
            if (webViewApp != null) {
                f1223 = (f1225 + 27) % 128;
                return webViewApp.getConfiguration();
            }
            f1223 = (f1225 + 69) % 128;
            return null;
        }

        public ErrorState getErrorStateFromWebAppCode() {
            f1223 = (f1225 + 51) % 128;
            cc.this.m1017(this, this.f1233, m2026((byte) (22 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000b\u000b\u000e\u0004\u0007\u001b\u0011\r\u0015\f!\u0006\u0010\u0007\u0004\t\u0011\u0016\u0019\u0001\u0002\u0000\b\u0013\u0014\u0013\u0002", 38 - KeyEvent.getDeadChar(0, 0)).intern(), new Object[0]);
            WebViewApp webViewApp = this.f1232;
            if (webViewApp != null) {
                int i = f1225 + 17;
                f1223 = i % 128;
                if (i % 2 != 0) {
                    return webViewApp.getErrorStateFromWebAppCode();
                }
                webViewApp.getErrorStateFromWebAppCode();
                throw null;
            }
            int i2 = f1225 + 67;
            f1223 = i2 % 128;
            if (i2 % 2 != 0) {
                return null;
            }
            throw null;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:3:0x002b, code lost:
            if (r6.f1232 != null) goto L_0x004b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x0049, code lost:
            if (r6.f1232 != null) goto L_0x004b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0062, code lost:
            return 0;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public int getWebAppFailureCode() {
            /*
                r6 = this;
                int r0 = f1225
                int r0 = r0 + 15
                int r1 = r0 % 128
                f1223 = r1
                int r0 = r0 % 2
                java.lang.String r1 = "者뭇Ꮦ援햋緣䬬쐤ﭶ艐蚋絉盆者뭇䌤ﭶ衍鋣裊鞹㡢李贘ȫ捔"
                r2 = 0
                if (r0 != 0) goto L_0x002e
                com.ironsource.adqualitysdk.sdk.i.cc r0 = com.ironsource.adqualitysdk.sdk.i.cc.this
                com.ironsource.adqualitysdk.sdk.i.ch r3 = r6.f1233
                int r4 = android.view.ViewConfiguration.getKeyRepeatTimeout()
                int r4 = r4 >> 10
                r5 = 41
                int r5 = r5 / r4
                java.lang.String r1 = m2025(r1, r5)
                java.lang.String r1 = r1.intern()
                java.lang.Object[] r4 = new java.lang.Object[r2]
                r0.m1017(r6, r3, r1, r4)
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1232
                if (r0 == 0) goto L_0x0062
                goto L_0x004b
            L_0x002e:
                com.ironsource.adqualitysdk.sdk.i.cc r0 = com.ironsource.adqualitysdk.sdk.i.cc.this
                com.ironsource.adqualitysdk.sdk.i.ch r3 = r6.f1233
                int r4 = android.view.ViewConfiguration.getKeyRepeatTimeout()
                int r4 = r4 >> 16
                int r4 = 31 - r4
                java.lang.String r1 = m2025(r1, r4)
                java.lang.String r1 = r1.intern()
                java.lang.Object[] r4 = new java.lang.Object[r2]
                r0.m1017(r6, r3, r1, r4)
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1232
                if (r0 == 0) goto L_0x0062
            L_0x004b:
                int r0 = f1225
                int r0 = r0 + 39
                int r0 = r0 % 128
                f1223 = r0
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1232
                int r0 = r0.getWebAppFailureCode()
                int r1 = f1223
                int r1 = r1 + 91
                int r1 = r1 % 128
                f1225 = r1
                return r0
            L_0x0062:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cc.a.getWebAppFailureCode():int");
        }

        public String getWebAppFailureMessage() {
            int i = f1225 + 71;
            f1223 = i % 128;
            if (i % 2 == 0) {
                cc.this.m1017(this, this.f1233, m2025("者뭇Ꮦ援햋緣䬬쐤ﭶ艐蚋絉盆者뭇䌤ﭶ衍鋣裊鞹㡢李펿▋渴䧍㣻銥뎼", 19 >> Gravity.getAbsoluteGravity(1, 0)).intern(), new Object[1]);
                if (this.f1232 == null) {
                    return null;
                }
            } else {
                cc.this.m1017(this, this.f1233, m2025("者뭇Ꮦ援햋緣䬬쐤ﭶ艐蚋絉盆者뭇䌤ﭶ衍鋣裊鞹㡢李펿▋渴䧍㣻銥뎼", Gravity.getAbsoluteGravity(0, 0) + 34).intern(), new Object[0]);
                if (this.f1232 == null) {
                    return null;
                }
            }
            int i2 = f1225 + 45;
            f1223 = i2 % 128;
            if (i2 % 2 != 0) {
                return this.f1232.getWebAppFailureMessage();
            }
            int i3 = 21 / 0;
            return this.f1232.getWebAppFailureMessage();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0070, code lost:
            return null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0071, code lost:
            throw null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0034, code lost:
            if (r6.f1232 != null) goto L_0x005c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x005a, code lost:
            if (r6.f1232 != null) goto L_0x005c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0063, code lost:
            r0 = f1225 + 13;
            f1223 = r0 % 128;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x006e, code lost:
            if ((r0 % 2) == 0) goto L_0x0071;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.unity3d.services.core.webview.WebView getWebView() {
            /*
                r6 = this;
                int r0 = f1223
                int r0 = r0 + 49
                int r1 = r0 % 128
                f1225 = r1
                int r0 = r0 % 2
                java.lang.String r1 = "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000bàà\u000b\u000e\u0004\u0007\u0001\u0002\u0003\u0004\u0005\u0002ç"
                r2 = 0
                if (r0 == 0) goto L_0x0037
                com.ironsource.adqualitysdk.sdk.i.cc r0 = com.ironsource.adqualitysdk.sdk.i.cc.this
                com.ironsource.adqualitysdk.sdk.i.ch r3 = r6.f1233
                float r4 = android.media.AudioTrack.getMaxVolume()
                r5 = 1065353216(0x3f800000, float:1.0)
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                int r4 = 105 - r4
                byte r4 = (byte) r4
                int r2 = android.view.KeyEvent.normalizeMetaState(r2)
                int r2 = 96 - r2
                java.lang.String r1 = m2026(r4, r1, r2)
                java.lang.String r1 = r1.intern()
                r2 = 1
                java.lang.Object[] r2 = new java.lang.Object[r2]
                r0.m1017(r6, r3, r1, r2)
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1232
                if (r0 == 0) goto L_0x0063
                goto L_0x005c
            L_0x0037:
                com.ironsource.adqualitysdk.sdk.i.cc r0 = com.ironsource.adqualitysdk.sdk.i.cc.this
                com.ironsource.adqualitysdk.sdk.i.ch r3 = r6.f1233
                float r4 = android.media.AudioTrack.getMaxVolume()
                r5 = 0
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                int r4 = r4 + 111
                byte r4 = (byte) r4
                int r5 = android.view.KeyEvent.normalizeMetaState(r2)
                int r5 = 21 - r5
                java.lang.String r1 = m2026(r4, r1, r5)
                java.lang.String r1 = r1.intern()
                java.lang.Object[] r2 = new java.lang.Object[r2]
                r0.m1017(r6, r3, r1, r2)
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1232
                if (r0 == 0) goto L_0x0063
            L_0x005c:
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1232
                com.unity3d.services.core.webview.WebView r0 = r0.getWebView()
                return r0
            L_0x0063:
                int r0 = f1225
                int r0 = r0 + 13
                int r1 = r0 % 128
                f1223 = r1
                int r0 = r0 % 2
                r1 = 0
                if (r0 == 0) goto L_0x0071
                return r1
            L_0x0071:
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cc.a.getWebView():com.unity3d.services.core.webview.WebView");
        }

        public boolean invokeCallback(Invocation invocation) {
            cc.this.m1017(this, this.f1233, m2026((byte) (13 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000b||\n\u0002\u0012\u001c\u0019\u001f\u0000\u0013\r\u000e\u000e\u0001\u000f\u0018w", ((byte) KeyEvent.getModifierMetaStateMask()) + 26).intern(), invocation);
            WebViewApp webViewApp = this.f1232;
            if (webViewApp == null) {
                return false;
            }
            int i = f1225 + 113;
            f1223 = i % 128;
            if (i % 2 != 0) {
                boolean invokeCallback = webViewApp.invokeCallback(invocation);
                f1225 = (f1223 + 85) % 128;
                return invokeCallback;
            }
            webViewApp.invokeCallback(invocation);
            throw null;
        }

        public boolean invokeMethod(String str, String str2, Method method, Object... objArr) {
            f1225 = (f1223 + 57) % 128;
            cc.this.m1017(this, this.f1233, m2026((byte) (56 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000b¨¨\n\u0002\u0012\u001c\u0019\u001f\u0004\r\u0004\u0007\u0019\u0014", 23 - Color.blue(0)).intern(), str, str2, method, Arrays.asList(objArr));
            WebViewApp webViewApp = this.f1232;
            if (webViewApp == null) {
                return false;
            }
            f1223 = (f1225 + 101) % 128;
            return webViewApp.invokeMethod(str, str2, method, objArr);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x005c, code lost:
            return false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0029, code lost:
            if (r6.f1232 != null) goto L_0x0047;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x0045, code lost:
            if (r6.f1232 != null) goto L_0x0047;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean isWebAppInitialized() {
            /*
                r6 = this;
                int r0 = f1223
                int r0 = r0 + 77
                int r1 = r0 % 128
                f1225 = r1
                int r0 = r0 % 2
                java.lang.String r1 = "者뭇Ꮦ援햋緣䬬쐤ﭶ?᱀ꌭ鉌淬顧ꫯ浡⩍촻?ᾘ澝凒㢆ᥠ棙ₓἥ騦"
                r2 = 0
                if (r0 == 0) goto L_0x002c
                com.ironsource.adqualitysdk.sdk.i.cc r0 = com.ironsource.adqualitysdk.sdk.i.cc.this
                com.ironsource.adqualitysdk.sdk.i.ch r3 = r6.f1233
                r4 = 24
                int r5 = android.graphics.ImageFormat.getBitsPerPixel(r2)
                int r4 = r4 >>> r5
                java.lang.String r1 = m2025(r1, r4)
                java.lang.String r1 = r1.intern()
                java.lang.Object[] r4 = new java.lang.Object[r2]
                r0.m1017(r6, r3, r1, r4)
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1232
                if (r0 == 0) goto L_0x005c
                goto L_0x0047
            L_0x002c:
                com.ironsource.adqualitysdk.sdk.i.cc r0 = com.ironsource.adqualitysdk.sdk.i.cc.this
                com.ironsource.adqualitysdk.sdk.i.ch r3 = r6.f1233
                int r4 = android.graphics.ImageFormat.getBitsPerPixel(r2)
                int r4 = r4 + 31
                java.lang.String r1 = m2025(r1, r4)
                java.lang.String r1 = r1.intern()
                java.lang.Object[] r4 = new java.lang.Object[r2]
                r0.m1017(r6, r3, r1, r4)
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1232
                if (r0 == 0) goto L_0x005c
            L_0x0047:
                com.unity3d.services.core.webview.WebViewApp r0 = r6.f1232
                boolean r0 = r0.isWebAppInitialized()
                int r1 = f1223
                int r1 = r1 + 111
                int r2 = r1 % 128
                f1225 = r2
                int r1 = r1 % 2
                if (r1 != 0) goto L_0x005a
                return r0
            L_0x005a:
                r0 = 0
                throw r0
            L_0x005c:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cc.a.isWebAppInitialized():boolean");
        }

        public boolean isWebAppLoaded() {
            f1223 = (f1225 + 65) % 128;
            cc.this.m1017(this, this.f1233, m2025("者뭇Ꮦ援햋緣䬬쐤ﭶ?᱀ꌭ鉌淬顧ꫯ浡₤િ䂶频㸂菒曡", (ViewConfiguration.getLongPressTimeout() >> 16) + 25).intern(), new Object[0]);
            WebViewApp webViewApp = this.f1232;
            if (webViewApp != null) {
                int i = f1225 + 101;
                f1223 = i % 128;
                if (i % 2 != 0) {
                    boolean isWebAppLoaded = webViewApp.isWebAppLoaded();
                    int i2 = f1225 + 9;
                    f1223 = i2 % 128;
                    if (i2 % 2 == 0) {
                        int i3 = 3 / 0;
                    }
                    return isWebAppLoaded;
                }
                webViewApp.isWebAppLoaded();
                throw null;
            }
            int i4 = f1223 + 97;
            f1225 = i4 % 128;
            if (i4 % 2 == 0) {
                return false;
            }
            throw null;
        }

        public void removeCallback(NativeCallback nativeCallback) {
            f1223 = (f1225 + 103) % 128;
            cc.this.m1017(this, this.f1233, m2026((byte) (125 - TextUtils.indexOf("", "")), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000bíí\t\u000e\u0004\u0019\u0012\u0019\u0000\u0013\r\u000e\u000e\u0001\u000f\u0018è", 25 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1))).intern(), nativeCallback);
            WebViewApp webViewApp = this.f1232;
            if (webViewApp != null) {
                webViewApp.removeCallback(nativeCallback);
                f1223 = (f1225 + 113) % 128;
            }
        }

        public void resetWebViewAppInitialization() {
            f1225 = (f1223 + 61) % 128;
            cc.this.m1017(this, this.f1233, m2026((byte) (TextUtils.indexOf("", '0', 0, 0) + 92), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000bËË\t\u000e\u0003\u0007\u0004\u0007\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000bËË\u0016\u0017\n\u0010\u0000\u0010\u0010\u0001\u0012\u0011\u0010\n\u0014\u0017", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 40).intern(), new Object[0]);
            WebViewApp webViewApp = this.f1232;
            if (webViewApp != null) {
                webViewApp.resetWebViewAppInitialization();
                f1223 = (f1225 + 53) % 128;
            }
        }

        public boolean sendEvent(Enum enumR, Enum enumR2, Object... objArr) {
            f1223 = (f1225 + 75) % 128;
            cc.this.m1017(this, this.f1233, m2025("者뭇Ꮦ援햋緣䬬쐤ﭶ텈礃뙰漨쏎扸ﶳ럥", 20 - Drawable.resolveOpacity(0, 0)).intern(), enumR, enumR2, Arrays.asList(objArr));
            WebViewApp webViewApp = this.f1232;
            if (webViewApp == null) {
                return false;
            }
            boolean sendEvent = webViewApp.sendEvent(enumR, enumR2, objArr);
            f1223 = (f1225 + 7) % 128;
            return sendEvent;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:3:0x002e, code lost:
            if (r5.f1232 != null) goto L_0x0050;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x004e, code lost:
            if (r5.f1232 != null) goto L_0x0050;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void setConfiguration(com.unity3d.services.core.configuration.Configuration r6) {
            /*
                r5 = this;
                int r0 = f1223
                int r0 = r0 + 123
                int r1 = r0 % 128
                f1225 = r1
                int r0 = r0 % 2
                java.lang.String r1 = "者뭇Ꮦ援햋緣䬬쐤ﭶ텈絉盆렶櫤঒枖뙹㡢李挫ᕕꧪ圪꿌럥"
                if (r0 == 0) goto L_0x0031
                com.ironsource.adqualitysdk.sdk.i.cc r0 = com.ironsource.adqualitysdk.sdk.i.cc.this
                com.ironsource.adqualitysdk.sdk.i.ch r2 = r5.f1233
                int r3 = android.view.ViewConfiguration.getJumpTapTimeout()
                int r3 = r3 << 6
                r4 = 116(0x74, float:1.63E-43)
                int r3 = r4 << r3
                java.lang.String r1 = m2025(r1, r3)
                java.lang.String r1 = r1.intern()
                r3 = 1
                java.lang.Object[] r4 = new java.lang.Object[r3]
                r4[r3] = r6
                r0.m1017(r5, r2, r1, r4)
                com.unity3d.services.core.webview.WebViewApp r0 = r5.f1232
                if (r0 == 0) goto L_0x0055
                goto L_0x0050
            L_0x0031:
                com.ironsource.adqualitysdk.sdk.i.cc r0 = com.ironsource.adqualitysdk.sdk.i.cc.this
                com.ironsource.adqualitysdk.sdk.i.ch r2 = r5.f1233
                int r3 = android.view.ViewConfiguration.getJumpTapTimeout()
                int r3 = r3 >> 16
                int r3 = 27 - r3
                java.lang.String r1 = m2025(r1, r3)
                java.lang.String r1 = r1.intern()
                java.lang.Object[] r3 = new java.lang.Object[]{r6}
                r0.m1017(r5, r2, r1, r3)
                com.unity3d.services.core.webview.WebViewApp r0 = r5.f1232
                if (r0 == 0) goto L_0x0055
            L_0x0050:
                com.unity3d.services.core.webview.WebViewApp r0 = r5.f1232
                r0.setConfiguration(r6)
            L_0x0055:
                int r6 = f1225
                int r6 = r6 + 71
                int r6 = r6 % 128
                f1223 = r6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cc.a.setConfiguration(com.unity3d.services.core.configuration.Configuration):void");
        }

        public void setWebAppFailureCode(int i) {
            f1225 = (f1223 + 13) % 128;
            cc.this.m1017(this, this.f1233, m2026((byte) (17 - (ViewConfiguration.getJumpTapTimeout() >> 16)), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000b\t\n\u0004\u0007\u0001\u0002\u0000\b\u0006\u0011\u0001\u0010\u000f\u0010\u0000\u0013\u0014\u0015v", (Process.myTid() >> 22) + 31).intern(), Integer.valueOf(i));
            WebViewApp webViewApp = this.f1232;
            if (webViewApp != null) {
                f1223 = (f1225 + 61) % 128;
                webViewApp.setWebAppFailureCode(i);
            }
        }

        public void setWebAppFailureMessage(String str) {
            f1223 = (f1225 + 105) % 128;
            cc.this.m1017(this, this.f1233, m2026((byte) (View.combineMeasuredStates(0, 0) + 83), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000bÃÃ\t\n\u0004\u0007\u0001\u0002\u0000\bÃÃ\u0006\u0011\u0001\u0010\u000f\u0010\u0004\r\u0003\u0007\u0006\u000f\r\u0005", Process.getGidForName("") + 35).intern(), str);
            WebViewApp webViewApp = this.f1232;
            if (webViewApp != null) {
                webViewApp.setWebAppFailureMessage(str);
            }
            f1223 = (f1225 + 51) % 128;
        }

        public void setWebAppInitialized(boolean z) {
            f1225 = (f1223 + 55) % 128;
            cc.this.m1017(this, this.f1233, m2026((byte) (TextUtils.getOffsetBefore("", 0) + 22), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000b\t\n\u0004\u0007\u0001\u0002\u0000\b\u0016\u0017\n\u0010\u0000\u0010\u0010\u0001\u0013\u0005z", 30 - TextUtils.indexOf("", '0', 0)).intern(), Boolean.valueOf(z));
            WebViewApp webViewApp = this.f1232;
            if (webViewApp != null) {
                webViewApp.setWebAppInitialized(z);
                f1223 = (f1225 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
            }
        }

        public void setWebAppLoaded(boolean z) {
            f1223 = (f1225 + 43) % 128;
            cc.this.m1017(this, this.f1233, m2025("者뭇Ꮦ援햋緣䬬쐤ﭶ텈絉盆者뭇䌤ﭶ䥙覆⇎ἥ騦", (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 25).intern(), Boolean.valueOf(z));
            WebViewApp webViewApp = this.f1232;
            if (webViewApp != null) {
                webViewApp.setWebAppLoaded(z);
            }
            int i = f1225 + 23;
            f1223 = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }

        public void setWebView(WebView webView) {
            f1223 = (f1225 + 63) % 128;
            cc.this.m1017(this, this.f1233, m2026((byte) (View.getDefaultSize(0, 0) + 27), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u000b\t\n\u0004\u0007\u0001\u0002\u0003\u0004\u0005\u0002", 21 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern(), webView);
            WebViewApp webViewApp = this.f1232;
            if (webViewApp != null) {
                int i = f1223 + 83;
                f1225 = i % 128;
                int i2 = i % 2;
                webViewApp.setWebView(webView);
                if (i2 != 0) {
                    throw null;
                }
            }
            f1223 = (f1225 + 45) % 128;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final /* synthetic */ Object m2027() {
            f1223 = (f1225 + 39) % 128;
            WebViewApp r0 = m2024();
            int i = f1225 + 17;
            f1223 = i % 128;
            if (i % 2 != 0) {
                return r0;
            }
            throw null;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﻛ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m2025(java.lang.String r12, int r13) {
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
                char r11 = f1226     // Catch:{ all -> 0x005b }
                int r10 = r10 + r11
                r9 = r9 ^ r10
                int r10 = r8 >>> 5
                char r11 = f1224     // Catch:{ all -> 0x005b }
                int r10 = r10 + r11
                r9 = r9 ^ r10
                int r7 = r7 - r9
                char r7 = (char) r7     // Catch:{ all -> 0x005b }
                r3[r5] = r7     // Catch:{ all -> 0x005b }
                int r9 = r7 + r4
                int r10 = r7 << 4
                char r11 = f1230     // Catch:{ all -> 0x005b }
                int r10 = r10 + r11
                r9 = r9 ^ r10
                int r7 = r7 >>> 5
                char r10 = f1229     // Catch:{ all -> 0x005b }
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
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cc.a.m2025(java.lang.String, int):java.lang.String");
        }
    }

    public cc(String str) {
        super(str);
    }

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static Object m1986() {
        int i = f1209 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f1207 = i % 128;
        if (i % 2 != 0) {
            IUnityAdsListener listener = UnityAds.getListener();
            int i2 = f1207 + 97;
            f1209 = i2 % 128;
            if (i2 % 2 == 0) {
                return listener;
            }
            throw null;
        }
        UnityAds.getListener();
        throw null;
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    public static /* synthetic */ Object m1987() {
        Object obj;
        int i = f1209 + 61;
        f1207 = i % 128;
        if (i % 2 == 0) {
            obj = m1986();
            int i2 = 54 / 0;
        } else {
            obj = m1986();
        }
        f1207 = (f1209 + 33) % 128;
        return obj;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public static String m1988() {
        int i = f1207 + 79;
        f1209 = i % 128;
        if (i % 2 == 0) {
            return ClientProperties.getGameId();
        }
        ClientProperties.getGameId();
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public static Object m1990() {
        f1207 = (f1209 + 11) % 128;
        WebViewApp currentApp = WebViewApp.getCurrentApp();
        f1207 = (f1209 + 29) % 128;
        return currentApp;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static void m1991(IUnityAdsListener iUnityAdsListener) {
        int i = f1207 + 81;
        f1209 = i % 128;
        int i2 = i % 2;
        UnityAds.removeListener(iUnityAdsListener);
        if (i2 != 0) {
            int i3 = 70 / 0;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ void m1993(IUnityAdsListener iUnityAdsListener) {
        int i = f1209 + 77;
        f1207 = i % 128;
        int i2 = i % 2;
        m1991(iUnityAdsListener);
        if (i2 != 0) {
            int i3 = f1207 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            f1209 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            return;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ void m1996(IUnityAdsListener iUnityAdsListener) {
        f1209 = (f1207 + 25) % 128;
        m2005(iUnityAdsListener);
        int i = f1207 + 33;
        f1209 = i % 128;
        if (i % 2 != 0) {
            int i2 = 41 / 0;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m1998(IUnityAdsListener iUnityAdsListener) {
        int i = f1209 + 69;
        f1207 = i % 128;
        int i2 = i % 2;
        m2003(iUnityAdsListener);
        if (i2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ BannerView.IListener m2000(BannerView bannerView) {
        int i = f1207 + 23;
        f1209 = i % 128;
        if (i % 2 == 0) {
            BannerView.IListener r2 = m1992(bannerView);
            int i2 = f1209 + 15;
            f1207 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 53 / 0;
            }
            return r2;
        }
        m1992(bannerView);
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ String m2004(BannerView bannerView) {
        f1207 = (f1209 + 23) % 128;
        String r1 = m1994(bannerView);
        f1207 = (f1209 + 63) % 128;
        return r1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0060  */
    /* renamed from: ﱡ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Enum m1989(java.lang.String r6) {
        /*
            int r0 = r6.hashCode()
            r1 = 183181625(0xaeb2139, float:2.2642174E-32)
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L_0x0033
            r1 = 2066319421(0x7b29883d, float:8.802614E35)
            if (r0 == r1) goto L_0x0011
            goto L_0x0057
        L_0x0011:
            int r0 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r0 = r0 >> 24
            int r0 = 127 - r0
            java.lang.String r1 = "«®"
            java.lang.String r0 = m1995(r3, r3, r0, r1)
            java.lang.String r0 = r0.intern()
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0057
            int r6 = f1207
            int r6 = r6 + 65
            int r6 = r6 % 128
            f1209 = r6
            r6 = r2
            goto L_0x0058
        L_0x0033:
            long r0 = android.os.SystemClock.currentThreadTimeMillis()
            r4 = -1
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            int r0 = 128 - r0
            java.lang.String r1 = "¨©"
            java.lang.String r0 = m1995(r3, r3, r0, r1)
            java.lang.String r0 = r0.intern()
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0057
            int r6 = f1209
            int r6 = r6 + 39
            int r6 = r6 % 128
            f1207 = r6
            r6 = 0
            goto L_0x0058
        L_0x0057:
            r6 = -1
        L_0x0058:
            if (r6 == 0) goto L_0x0060
            if (r6 == r2) goto L_0x005d
            return r3
        L_0x005d:
            com.unity3d.services.core.request.WebRequestEvent r6 = com.unity3d.services.core.request.WebRequestEvent.FAILED
            return r6
        L_0x0060:
            com.unity3d.services.core.request.WebRequestEvent r6 = com.unity3d.services.core.request.WebRequestEvent.COMPLETE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cc.m1989(java.lang.String):java.lang.Enum");
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static void m2003(IUnityAdsListener iUnityAdsListener) {
        int i = f1207 + 29;
        f1209 = i % 128;
        int i2 = i % 2;
        UnityAds.setListener(iUnityAdsListener);
        if (i2 == 0) {
            int i3 = f1207 + 17;
            f1209 = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            return;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ void m2006(BannerView bannerView, BannerView.IListener iListener) {
        f1207 = (f1209 + 63) % 128;
        m1999(bannerView, iListener);
        int i = f1209 + 109;
        f1207 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final Object m2007(Object obj, ch chVar) {
        a aVar = new a((WebViewApp) obj, chVar);
        f1209 = (f1207 + 47) % 128;
        return aVar;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m2008() {
        HashMap hashMap = new HashMap();
        hashMap.put(m1995((String) null, (int[]) null, (ViewConfiguration.getJumpTapTimeout() >> 16) + 127, "§").intern(), new bg.b(this) {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2018(List<Object> list, ch chVar) {
                return cc.m1990();
            }
        });
        hashMap.put(m1995((String) null, (int[]) null, TextUtils.indexOf("", "") + 127, "¡").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2021(List<Object> list, ch chVar) {
                return cc.this.m2007(list.get(0), chVar);
            }
        });
        hashMap.put(m2002("昧ۻׅพⵖ˃箱毁隫뭏⨩治?讒各젔Ϫ恎ᆄ㸷", KeyEvent.keyCodeFromString("") + 20).intern(), new bg.b(this) {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2023(List<Object> list, ch chVar) {
                cc.m1997(list.get(0));
                return null;
            }
        });
        hashMap.put(m1995((String) null, (int[]) null, (ViewConfiguration.getTouchSlop() >> 8) + 127, " ª§").intern(), new bg.b(this) {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2012(List<Object> list, ch chVar) {
                return cc.m1988();
            }
        });
        hashMap.put(m2002("䲽៥濪앇?⯓澹쉉⨒뿗⺟錒⫏럗?", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 19).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2022(List<Object> list, ch chVar) {
                return cc.m1987();
            }
        });
        hashMap.put(m1995((String) null, (int[]) null, TextUtils.getTrimmedLength("") + 127, "").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2020(List<Object> list, ch chVar) {
                cc.m1998((IUnityAdsListener) list.get(0));
                return null;
            }
        });
        hashMap.put(m1995((String) null, (int[]) null, TextUtils.getOffsetAfter("", 0) + 127, "").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2013(List<Object> list, ch chVar) {
                cc.m1996((IUnityAdsListener) list.get(0));
                return null;
            }
        });
        hashMap.put(m1995((String) null, (int[]) null, TextUtils.lastIndexOf("", '0', 0) + 128, " ").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2015(List<Object> list, ch chVar) {
                cc.m1993((IUnityAdsListener) list.get(0));
                return null;
            }
        });
        hashMap.put(m2002("䲽៥؋鍟ﴫ慗⠧行竘Ỏ鱳햩ׅพ暳ᨶ㇂嘏㜉⊄풤볬", 23 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), new bg.b(this) {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2014(List<Object> list, ch chVar) {
                return cc.m2001((String) list.get(0));
            }
        });
        hashMap.put(m2002("䲽៥؋鍟ﴫ⟃灜遶甑㘧욞在⩁왥隫뭏", View.MeasureSpec.makeMeasureSpec(0, 0) + 18).intern(), new bg.b(this) {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2016(List<Object> list, ch chVar) {
                return cc.m1989((String) list.get(0));
            }
        });
        hashMap.put(m1995((String) null, (int[]) null, View.MeasureSpec.getSize(0) + 127, " ¡¥¨§").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2017(List<Object> list, ch chVar) {
                return cc.m2004((BannerView) list.get(0));
            }
        });
        hashMap.put(m2002("䲽៥௄몵讳ꠌ錒⫏覡뿗⺟錒⫏럗?", 17 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2019(List<Object> list, ch chVar) {
                return cc.m2000((BannerView) list.get(0));
            }
        });
        hashMap.put(m1995((String) null, (int[]) null, 127 - (Process.myTid() >> 22), "").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2011(List<Object> list, ch chVar) {
                cc.m2006((BannerView) list.get(0), (BannerView.IListener) list.get(1));
                return null;
            }
        });
        int i = f1209 + 55;
        f1207 = i % 128;
        if (i % 2 != 0) {
            return hashMap;
        }
        throw null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x03aa, code lost:
        r2 = 25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x03c4, code lost:
        if (r0.equals(m2002("᪂볰뀶힭誺喢귝ﭼ恝肹삅桁逤諤", 15 - (android.util.TypedValue.complexToFloat(0) > 0.0f ? 1 : (android.util.TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x03c6, code lost:
        r2 = 24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x03dc, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, android.view.MotionEvent.axisFromString("") + 128, "¥©").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x03de, code lost:
        r0 = f1209 + 45;
        f1207 = r0 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x03e7, code lost:
        if ((r0 % 2) != 0) goto L_0x03eb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x03eb, code lost:
        r2 = ' ';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0058, code lost:
        r2 = 22;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0404, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, 128 - (android.view.ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (android.view.ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), "").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0406, code lost:
        r2 = 7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x041c, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, android.view.View.getDefaultSize(0, 0) + 127, "¥¨").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x041e, code lost:
        r2 = 23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x006e, code lost:
        if (r0.equals(m2002("᪂볰뀶힭誺喢", android.text.TextUtils.getOffsetBefore("", 0) + 6).intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0070, code lost:
        r0 = f1209 + 93;
        f1207 = r0 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0079, code lost:
        if ((r0 % 2) != 0) goto L_0x007f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x007b, code lost:
        r2 = 12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x007f, code lost:
        r2 = 13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0099, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, 127 - (android.view.ViewConfiguration.getScrollDefaultDelay() >> 16), "").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x009b, code lost:
        r2 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00b4, code lost:
        if (r0.equals(m2002("᪂볰뀶힭誺喢慗⠧行矮鰚欕鱳햩誺喢", -16777198 - android.graphics.Color.rgb(0, 0, 0)).intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00b6, code lost:
        r2 = 31;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00ce, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, android.os.Process.getGidForName("") + 128, "¨").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00d0, code lost:
        r2 = 21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00ea, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, 127 - (android.view.ViewConfiguration.getScrollBarFadeDuration() >> 16), "").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00ec, code lost:
        r2 = 14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0105, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, 127 - (android.view.ViewConfiguration.getKeyRepeatTimeout() >> 16), "").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0107, code lost:
        f1207 = (f1209 + 15) % 128;
        r2 = 30;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0126, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, 127 - android.text.TextUtils.indexOf("", "", 0, 0), "").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0128, code lost:
        r0 = f1207 + 89;
        f1209 = r0 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0131, code lost:
        if ((r0 % 2) == 0) goto L_0x0135;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0135, code lost:
        r2 = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x014e, code lost:
        if (r0.equals(m2002("桨✻䤮㠆糛髆㌗ڞ̓盲昧ۻ࣐풪㎞㘧욞몞㢤讳ꠌ錒⫏鷇񏠭讳ꠌ錒⫏䖌뮆各젔ᐵ䔟", (android.view.ViewConfiguration.getMinimumFlingVelocity() >> 16) + 39).intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0150, code lost:
        r2 = 27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0169, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, (android.view.ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 127, "").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x016b, code lost:
        r2 = 26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0185, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, (android.view.ViewConfiguration.getJumpTapTimeout() >> 16) + 127, "£¢").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0187, code lost:
        f1207 = (f1209 + 75) % 128;
        r2 = 16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x01a8, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, 127 - (android.os.Process.myTid() >> 22), "¤").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x01aa, code lost:
        r2 = 17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x01c3, code lost:
        if ((!r0.equals(m1995((java.lang.String) null, (int[]) null, 126 - android.text.TextUtils.lastIndexOf("", '0', 0), "").intern())) == true) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x01c5, code lost:
        f1207 = (f1209 + 85) % 128;
        r2 = 29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x01e4, code lost:
        if (r0.equals(m2002("᪂볰뀶힭誺喢慗⠧行镨袡ꟽ逤諤", 14 - android.widget.ExpandableListView.getPackedPositionChild(0)).intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x01e6, code lost:
        r2 = 28;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x01ff, code lost:
        if (r0.equals(m2002("栗쮬糛髆㙒隕⨩治?讒各젔Ϫ恎ᆄ㸷", 18 - (android.view.ViewConfiguration.getPressedStateDuration() >> 16)).intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0201, code lost:
        r2 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x021b, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, 128 - (android.view.ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (android.view.ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), "¡").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0233, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, android.graphics.Color.green(0) + 127, "").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x024b, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, 127 - android.widget.ExpandableListView.getPackedPositionGroup(0), " ").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x024d, code lost:
        r2 = 9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0265, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, 126 - android.text.TextUtils.indexOf("", '0', 0), "").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0267, code lost:
        r2 = 18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0280, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, 127 - (android.widget.ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), "").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0282, code lost:
        f1209 = (f1207 + 21) % 128;
        r2 = 11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x02a5, code lost:
        if (r0.equals(m2002("⨩治?讒各젔漗☜⩁왥隫뭏镨⺟큊ꏅ꽬갽", 20 - (android.widget.ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1))).intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x02a7, code lost:
        r2 = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x02bf, code lost:
        if (r0.equals(m2002("뙑乘䭏ꐺ쉉⨒矮鰚欕鱳햩誺喢쉉⨒枭즈⺟럗?", android.text.TextUtils.getTrimmedLength("") + 21).intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x02c1, code lost:
        r2 = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x02da, code lost:
        if (r0.equals(m2002("栗쮬糛髆㙒隕⨩治?讒各젔ᐵ䔟", ((byte) android.view.KeyEvent.getModifierMetaStateMask()) + 16).intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x02dc, code lost:
        f1207 = (f1209 + 59) % 128;
        r2 = 10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x02fe, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, (android.view.ViewConfiguration.getDoubleTapTimeout() >> 16) + 127, "§¦¥").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0300, code lost:
        r2 = 20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x031b, code lost:
        if ((!r0.equals(m1995((java.lang.String) null, (int[]) null, 127 - (android.view.KeyEvent.getMaxKeyCode() >> 16), "¢").intern())) == true) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x031d, code lost:
        r2 = 15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0336, code lost:
        if (r0.equals(m2002("桨✻䤮㠆糛髆㌗ڞ̓盲昧ۻ࣐풪㎞㘧욞몞㢤讳ꠌ錒⫏鷇?ᬘ各젔ᣝ᪂볰뀶힭誺喢慗⠧行", 44 - (android.view.ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0338, code lost:
        f1209 = (f1207 + 1) % 128;
        r2 = '!';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0359, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, 127 - (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), "").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x035b, code lost:
        r2 = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0372, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, android.graphics.Color.green(0) + 127, "").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0374, code lost:
        r2 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x038c, code lost:
        if ((!r0.equals(m1995((java.lang.String) null, (int[]) null, android.view.KeyEvent.keyCodeFromString("") + 127, "").intern())) == false) goto L_0x0390;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0390, code lost:
        r2 = 19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x03a8, code lost:
        if (r0.equals(m1995((java.lang.String) null, (int[]) null, android.text.TextUtils.indexOf("", "", 0) + 127, "¦").intern()) == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0056, code lost:
        if (r0.equals(m2002("᪂볰뀶힭誺喢颂丑ᨫ彖మ埻", (android.view.ViewConfiguration.getJumpTapTimeout() >> 16) + 14).intern()) == false) goto L_0x0032;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m2009(java.lang.String r20) {
        /*
            r19 = this;
            r0 = r20
            int r1 = f1207
            r2 = 11
            int r1 = r1 + r2
            int r3 = r1 % 128
            f1209 = r3
            r3 = 2
            int r1 = r1 % r3
            r4 = 18
            r5 = 48
            r6 = 24
            r7 = 6
            r8 = 22
            r11 = 14
            r12 = 15
            r14 = 0
            r2 = 1
            java.lang.String r10 = ""
            r16 = 16
            r9 = 0
            r17 = -1
            r13 = 0
            if (r1 == 0) goto L_0x0039
            int r1 = r20.hashCode()
            r18 = 15
            int r18 = r18 / 0
            switch(r1) {
                case -2043984616: goto L_0x0408;
                case -1797664962: goto L_0x03ee;
                case -1719935914: goto L_0x03c8;
                case -1673897431: goto L_0x03ae;
                case -1673719574: goto L_0x0394;
                case -1627944928: goto L_0x0377;
                case -1543737546: goto L_0x035e;
                case -1347165098: goto L_0x0036;
                case -1251710408: goto L_0x0320;
                case -858834302: goto L_0x0304;
                case -800280637: goto L_0x02e8;
                case -618035586: goto L_0x02c5;
                case -598903877: goto L_0x02aa;
                case -327500225: goto L_0x028f;
                case -324012869: goto L_0x026a;
                case -262912338: goto L_0x0251;
                case -133620343: goto L_0x0237;
                case -30759555: goto L_0x021f;
                case 252148886: goto L_0x0204;
                case 626721475: goto L_0x01ea;
                case 692588017: goto L_0x01d1;
                case 819533772: goto L_0x01ae;
                case 961427118: goto L_0x0193;
                case 961754217: goto L_0x016f;
                case 961844241: goto L_0x0154;
                case 1067215379: goto L_0x0138;
                case 1246120607: goto L_0x0112;
                case 1326268204: goto L_0x00ef;
                case 1374920114: goto L_0x00d4;
                case 1407526303: goto L_0x00ba;
                case 1646468069: goto L_0x009e;
                case 1658279126: goto L_0x0083;
                case 1982491468: goto L_0x005b;
                case 2068667541: goto L_0x0041;
                default: goto L_0x0032;
            }
        L_0x0032:
            r2 = r17
            goto L_0x0420
        L_0x0036:
            r1 = 0
            goto L_0x0343
        L_0x0039:
            int r1 = r20.hashCode()
            switch(r1) {
                case -2043984616: goto L_0x0408;
                case -1797664962: goto L_0x03ee;
                case -1719935914: goto L_0x03c8;
                case -1673897431: goto L_0x03ae;
                case -1673719574: goto L_0x0394;
                case -1627944928: goto L_0x0377;
                case -1543737546: goto L_0x035e;
                case -1347165098: goto L_0x0036;
                case -1251710408: goto L_0x0320;
                case -858834302: goto L_0x0304;
                case -800280637: goto L_0x02e8;
                case -618035586: goto L_0x02c5;
                case -598903877: goto L_0x02aa;
                case -327500225: goto L_0x028f;
                case -324012869: goto L_0x026a;
                case -262912338: goto L_0x0251;
                case -133620343: goto L_0x0237;
                case -30759555: goto L_0x021f;
                case 252148886: goto L_0x0204;
                case 626721475: goto L_0x01ea;
                case 692588017: goto L_0x01d1;
                case 819533772: goto L_0x01ae;
                case 961427118: goto L_0x0193;
                case 961754217: goto L_0x016f;
                case 961844241: goto L_0x0154;
                case 1067215379: goto L_0x0138;
                case 1246120607: goto L_0x0112;
                case 1326268204: goto L_0x00ef;
                case 1374920114: goto L_0x00d4;
                case 1407526303: goto L_0x00ba;
                case 1646468069: goto L_0x009e;
                case 1658279126: goto L_0x0083;
                case 1982491468: goto L_0x005b;
                case 2068667541: goto L_0x0041;
                default: goto L_0x0040;
            }
        L_0x0040:
            goto L_0x0032
        L_0x0041:
            int r1 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r1 = r1 >> 16
            int r1 = r1 + r11
            java.lang.String r2 = "᪂볰뀶힭誺喢颂丑ᨫ彖మ埻"
            java.lang.String r1 = m2002(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = r8
            goto L_0x0420
        L_0x005b:
            int r1 = android.text.TextUtils.getOffsetBefore(r10, r9)
            int r1 = r1 + r7
            java.lang.String r2 = "᪂볰뀶힭誺喢"
            java.lang.String r1 = m2002(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            int r0 = f1209
            int r0 = r0 + 93
            int r1 = r0 % 128
            f1207 = r1
            int r0 = r0 % r3
            if (r0 != 0) goto L_0x007f
        L_0x007b:
            r2 = 12
            goto L_0x0420
        L_0x007f:
            r2 = 13
            goto L_0x0420
        L_0x0083:
            int r1 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r1 = r1 >> 16
            int r1 = 127 - r1
            java.lang.String r2 = ""
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
        L_0x009b:
            r2 = r3
            goto L_0x0420
        L_0x009e:
            r1 = -16777198(0xffffffffff000012, float:-1.7014155E38)
            int r2 = android.graphics.Color.rgb(r9, r9, r9)
            int r1 = r1 - r2
            java.lang.String r2 = "᪂볰뀶힭誺喢慗⠧行矮鰚欕鱳햩誺喢"
            java.lang.String r1 = m2002(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = 31
            goto L_0x0420
        L_0x00ba:
            int r1 = android.os.Process.getGidForName(r10)
            int r1 = r1 + 128
            java.lang.String r2 = "¨"
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = 21
            goto L_0x0420
        L_0x00d4:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            int r1 = 127 - r1
            java.lang.String r2 = ""
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = r11
            goto L_0x0420
        L_0x00ef:
            int r1 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r1 = r1 >> 16
            int r1 = 127 - r1
            java.lang.String r2 = ""
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            int r0 = f1209
            int r0 = r0 + r12
            int r0 = r0 % 128
            f1207 = r0
            r2 = 30
            goto L_0x0420
        L_0x0112:
            int r1 = android.text.TextUtils.indexOf(r10, r10, r9, r9)
            int r1 = 127 - r1
            java.lang.String r2 = ""
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            int r0 = f1207
            int r0 = r0 + 89
            int r1 = r0 % 128
            f1209 = r1
            int r0 = r0 % r3
            if (r0 == 0) goto L_0x0135
            goto L_0x009b
        L_0x0135:
            r2 = 5
            goto L_0x0420
        L_0x0138:
            int r1 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r1 = r1 >> 16
            int r1 = r1 + 39
            java.lang.String r2 = "桨✻䤮㠆糛髆㌗ڞ̓盲昧ۻ࣐풪㎞㘧욞몞㢤讳ꠌ錒⫏鷇񏠭讳ꠌ錒⫏䖌뮆各젔ᐵ䔟"
            java.lang.String r1 = m2002(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = 27
            goto L_0x0420
        L_0x0154:
            int r1 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r1 = r1 >> r6
            int r1 = r1 + 127
            java.lang.String r2 = ""
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = 26
            goto L_0x0420
        L_0x016f:
            int r1 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r1 = r1 >> 16
            int r1 = r1 + 127
            java.lang.String r2 = "£¢"
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            int r0 = f1209
            int r0 = r0 + 75
            int r0 = r0 % 128
            f1207 = r0
            r2 = r16
            goto L_0x0420
        L_0x0193:
            int r1 = android.os.Process.myTid()
            int r1 = r1 >> r8
            int r1 = 127 - r1
            java.lang.String r2 = "¤"
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = 17
            goto L_0x0420
        L_0x01ae:
            int r1 = android.text.TextUtils.lastIndexOf(r10, r5, r9)
            int r1 = 126 - r1
            java.lang.String r3 = ""
            java.lang.String r1 = m1995(r13, r13, r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r2
            if (r0 == r2) goto L_0x0032
            int r0 = f1209
            int r0 = r0 + 85
            int r0 = r0 % 128
            f1207 = r0
            r2 = 29
            goto L_0x0420
        L_0x01d1:
            int r1 = android.widget.ExpandableListView.getPackedPositionChild(r14)
            int r11 = r11 - r1
            java.lang.String r1 = "᪂볰뀶힭誺喢慗⠧行镨袡ꟽ逤諤"
            java.lang.String r1 = m2002(r1, r11)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = 28
            goto L_0x0420
        L_0x01ea:
            int r1 = android.view.ViewConfiguration.getPressedStateDuration()
            int r1 = r1 >> 16
            int r4 = r4 - r1
            java.lang.String r1 = "栗쮬糛髆㙒隕⨩治?讒各젔Ϫ恎ᆄ㸷"
            java.lang.String r1 = m2002(r1, r4)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = 3
            goto L_0x0420
        L_0x0204:
            float r1 = android.view.ViewConfiguration.getScrollFriction()
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            int r1 = 128 - r1
            java.lang.String r2 = "¡"
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            goto L_0x007b
        L_0x021f:
            int r1 = android.graphics.Color.green(r9)
            int r1 = r1 + 127
            java.lang.String r3 = ""
            java.lang.String r1 = m1995(r13, r13, r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            goto L_0x0420
        L_0x0237:
            int r1 = android.widget.ExpandableListView.getPackedPositionGroup(r14)
            int r1 = 127 - r1
            java.lang.String r2 = " "
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = 9
            goto L_0x0420
        L_0x0251:
            int r1 = android.text.TextUtils.indexOf(r10, r5, r9)
            int r1 = 126 - r1
            java.lang.String r2 = ""
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = r4
            goto L_0x0420
        L_0x026a:
            long r1 = android.widget.ExpandableListView.getPackedPositionForGroup(r9)
            int r1 = (r1 > r14 ? 1 : (r1 == r14 ? 0 : -1))
            int r1 = 127 - r1
            java.lang.String r2 = ""
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            int r0 = f1207
            r1 = 21
            int r0 = r0 + r1
            int r0 = r0 % 128
            f1209 = r0
            r2 = 11
            goto L_0x0420
        L_0x028f:
            long r1 = android.widget.ExpandableListView.getPackedPositionForGroup(r9)
            int r1 = (r1 > r14 ? 1 : (r1 == r14 ? 0 : -1))
            int r1 = 20 - r1
            java.lang.String r2 = "⨩治?讒各젔漗☜⩁왥隫뭏镨⺟큊ꏅ꽬갽"
            java.lang.String r1 = m2002(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = r7
            goto L_0x0420
        L_0x02aa:
            int r1 = android.text.TextUtils.getTrimmedLength(r10)
            r2 = 21
            int r1 = r1 + r2
            java.lang.String r2 = "뙑乘䭏ꐺ쉉⨒矮鰚欕鱳햩誺喢쉉⨒枭즈⺟럗?"
            java.lang.String r1 = m2002(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = 8
            goto L_0x0420
        L_0x02c5:
            int r1 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r1 = (byte) r1
            int r1 = r1 + 16
            java.lang.String r2 = "栗쮬糛髆㙒隕⨩治?讒各젔ᐵ䔟"
            java.lang.String r1 = m2002(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            int r0 = f1209
            int r0 = r0 + 59
            int r0 = r0 % 128
            f1207 = r0
            r2 = 10
            goto L_0x0420
        L_0x02e8:
            int r1 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r1 = r1 >> 16
            int r1 = r1 + 127
            java.lang.String r2 = "§¦¥"
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = 20
            goto L_0x0420
        L_0x0304:
            int r1 = android.view.KeyEvent.getMaxKeyCode()
            int r1 = r1 >> 16
            int r1 = 127 - r1
            java.lang.String r3 = "¢"
            java.lang.String r1 = m1995(r13, r13, r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r2
            if (r0 == r2) goto L_0x0032
            r2 = r12
            goto L_0x0420
        L_0x0320:
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            int r1 = 44 - r1
            java.lang.String r3 = "桨✻䤮㠆糛髆㌗ڞ̓盲昧ۻ࣐풪㎞㘧욞몞㢤讳ꠌ錒⫏鷇?ᬘ各젔ᣝ᪂볰뀶힭誺喢慗⠧行"
            java.lang.String r1 = m2002(r3, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            int r0 = f1207
            int r0 = r0 + r2
            int r0 = r0 % 128
            f1209 = r0
            r2 = 33
            goto L_0x0420
        L_0x0343:
            float r2 = android.util.TypedValue.complexToFraction(r9, r1, r1)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            int r1 = 127 - r1
            java.lang.String r2 = ""
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = 4
            goto L_0x0420
        L_0x035e:
            int r1 = android.graphics.Color.green(r9)
            int r1 = r1 + 127
            java.lang.String r2 = ""
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = r9
            goto L_0x0420
        L_0x0377:
            int r1 = android.view.KeyEvent.keyCodeFromString(r10)
            int r1 = r1 + 127
            java.lang.String r3 = ""
            java.lang.String r1 = m1995(r13, r13, r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r2
            if (r0 == 0) goto L_0x0390
            goto L_0x0032
        L_0x0390:
            r2 = 19
            goto L_0x0420
        L_0x0394:
            int r1 = android.text.TextUtils.indexOf(r10, r10, r9)
            int r1 = r1 + 127
            java.lang.String r2 = "¦"
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = 25
            goto L_0x0420
        L_0x03ae:
            float r1 = android.util.TypedValue.complexToFloat(r9)
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            int r12 = r12 - r1
            java.lang.String r1 = "᪂볰뀶힭誺喢귝ﭼ恝肹삅桁逤諤"
            java.lang.String r1 = m2002(r1, r12)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = r6
            goto L_0x0420
        L_0x03c8:
            int r1 = android.view.MotionEvent.axisFromString(r10)
            int r1 = r1 + 128
            java.lang.String r2 = "¥©"
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            int r0 = f1209
            int r0 = r0 + 45
            int r1 = r0 % 128
            f1207 = r1
            int r0 = r0 % r3
            if (r0 != 0) goto L_0x03eb
            goto L_0x007b
        L_0x03eb:
            r2 = 32
            goto L_0x0420
        L_0x03ee:
            long r1 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r1 = (r1 > r14 ? 1 : (r1 == r14 ? 0 : -1))
            int r1 = 128 - r1
            java.lang.String r2 = ""
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = 7
            goto L_0x0420
        L_0x0408:
            int r1 = android.view.View.getDefaultSize(r9, r9)
            int r1 = r1 + 127
            java.lang.String r2 = "¥¨"
            java.lang.String r1 = m1995(r13, r13, r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0032
            r2 = 23
        L_0x0420:
            switch(r2) {
                case 0: goto L_0x0481;
                case 1: goto L_0x047e;
                case 2: goto L_0x047b;
                case 3: goto L_0x0478;
                case 4: goto L_0x0475;
                case 5: goto L_0x0472;
                case 6: goto L_0x046f;
                case 7: goto L_0x046c;
                case 8: goto L_0x0469;
                case 9: goto L_0x0466;
                case 10: goto L_0x0463;
                case 11: goto L_0x0460;
                case 12: goto L_0x045d;
                case 13: goto L_0x045a;
                case 14: goto L_0x0457;
                case 15: goto L_0x0454;
                case 16: goto L_0x0451;
                case 17: goto L_0x044e;
                case 18: goto L_0x044b;
                case 19: goto L_0x0448;
                case 20: goto L_0x0445;
                case 21: goto L_0x0442;
                case 22: goto L_0x043f;
                case 23: goto L_0x043c;
                case 24: goto L_0x0439;
                case 25: goto L_0x0436;
                case 26: goto L_0x0433;
                case 27: goto L_0x0433;
                case 28: goto L_0x0430;
                case 29: goto L_0x042d;
                case 30: goto L_0x042a;
                case 31: goto L_0x0427;
                case 32: goto L_0x0424;
                case 33: goto L_0x0424;
                default: goto L_0x0423;
            }
        L_0x0423:
            return r13
        L_0x0424:
            java.lang.Class<com.unity3d.services.banners.view.BannerView> r0 = com.unity3d.services.banners.view.BannerView.class
            return r0
        L_0x0427:
            java.lang.Class<com.unity3d.services.banners.BannerView$Listener> r0 = com.unity3d.services.banners.BannerView.Listener.class
            return r0
        L_0x042a:
            java.lang.Class<com.unity3d.services.banners.BannerView$IListener> r0 = com.unity3d.services.banners.BannerView.IListener.class
            return r0
        L_0x042d:
            java.lang.Class<com.unity3d.services.banners.IUnityBannerListener> r0 = com.unity3d.services.banners.IUnityBannerListener.class
            return r0
        L_0x0430:
            java.lang.Class<com.unity3d.services.banners.BannerViewCache> r0 = com.unity3d.services.banners.BannerViewCache.class
            return r0
        L_0x0433:
            java.lang.Class<com.unity3d.services.banners.BannerView> r0 = com.unity3d.services.banners.BannerView.class
            return r0
        L_0x0436:
            java.lang.Class<com.unity3d.services.banners.BannerErrorInfo> r0 = com.unity3d.services.banners.BannerErrorInfo.class
            return r0
        L_0x0439:
            java.lang.Class<com.unity3d.services.banners.BannerErrorCode> r0 = com.unity3d.services.banners.BannerErrorCode.class
            return r0
        L_0x043c:
            java.lang.Class<com.unity3d.services.banners.view.BannerWebPlayerContainer> r0 = com.unity3d.services.banners.view.BannerWebPlayerContainer.class
            return r0
        L_0x043f:
            java.lang.Class<com.unity3d.services.banners.view.BannerPosition> r0 = com.unity3d.services.banners.view.BannerPosition.class
            return r0
        L_0x0442:
            java.lang.Class<com.unity3d.services.banners.properties.BannerProperties> r0 = com.unity3d.services.banners.properties.BannerProperties.class
            return r0
        L_0x0445:
            java.lang.Class<com.unity3d.services.banners.configuration.BannersModuleConfiguration> r0 = com.unity3d.services.banners.configuration.BannersModuleConfiguration.class
            return r0
        L_0x0448:
            java.lang.Class<com.unity3d.services.banners.api.BannerListener> r0 = com.unity3d.services.banners.api.BannerListener.class
            return r0
        L_0x044b:
            java.lang.Class<com.unity3d.services.banners.view.BannerEvent> r0 = com.unity3d.services.banners.view.BannerEvent.class
            return r0
        L_0x044e:
            java.lang.Class<com.unity3d.services.banners.BannerHide> r0 = com.unity3d.services.banners.BannerHide.class
            return r0
        L_0x0451:
            java.lang.Class<com.unity3d.services.banners.BannerShow> r0 = com.unity3d.services.banners.BannerShow.class
            return r0
        L_0x0454:
            java.lang.Class<com.unity3d.services.banners.UnityBannerSize> r0 = com.unity3d.services.banners.UnityBannerSize.class
            return r0
        L_0x0457:
            java.lang.Class<com.unity3d.services.banners.UnityBanners> r0 = com.unity3d.services.banners.UnityBanners.class
            return r0
        L_0x045a:
            java.lang.Class<com.unity3d.services.banners.api.Banner> r0 = com.unity3d.services.banners.api.Banner.class
            return r0
        L_0x045d:
            java.lang.Class<com.unity3d.services.ads.adunit.AdUnitActivity> r0 = com.unity3d.services.ads.adunit.AdUnitActivity.class
            return r0
        L_0x0460:
            java.lang.Class<com.unity3d.services.core.request.WebRequest> r0 = com.unity3d.services.core.request.WebRequest.class
            return r0
        L_0x0463:
            java.lang.Class<com.unity3d.services.core.webview.WebView> r0 = com.unity3d.services.core.webview.WebView.class
            return r0
        L_0x0466:
            java.lang.Class<com.unity3d.services.monetization.placementcontent.core.CustomEvent> r0 = com.unity3d.services.monetization.placementcontent.core.CustomEvent.class
            return r0
        L_0x0469:
            java.lang.Class<com.unity3d.services.monetization.placementcontent.ads.ShowAdListenerAdapter> r0 = com.unity3d.services.monetization.placementcontent.ads.ShowAdListenerAdapter.class
            return r0
        L_0x046c:
            java.lang.Class<com.unity3d.services.monetization.UnityMonetization> r0 = com.unity3d.services.monetization.UnityMonetization.class
            return r0
        L_0x046f:
            java.lang.Class<com.unity3d.services.core.webview.WebViewEventCategory> r0 = com.unity3d.services.core.webview.WebViewEventCategory.class
            return r0
        L_0x0472:
            java.lang.Class<com.unity3d.services.core.request.WebRequestEvent> r0 = com.unity3d.services.core.request.WebRequestEvent.class
            return r0
        L_0x0475:
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.cc$a> r0 = com.ironsource.adqualitysdk.sdk.i.cc.a.class
            return r0
        L_0x0478:
            java.lang.Class<com.unity3d.services.core.webview.WebViewApp> r0 = com.unity3d.services.core.webview.WebViewApp.class
            return r0
        L_0x047b:
            java.lang.Class<com.unity3d.ads.mediation.IUnityAdsExtendedListener> r0 = com.unity3d.ads.mediation.IUnityAdsExtendedListener.class
            return r0
        L_0x047e:
            java.lang.Class<com.unity3d.ads.IUnityAdsListener> r0 = com.unity3d.ads.IUnityAdsListener.class
            return r0
        L_0x0481:
            java.lang.Class<com.unity3d.ads.UnityAds> r0 = com.unity3d.ads.UnityAds.class
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cc.m2009(java.lang.String):java.lang.Class");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static BannerView.IListener m1992(BannerView bannerView) {
        f1207 = (f1209 + 29) % 128;
        BannerView.IListener listener = bannerView.getListener();
        f1209 = (f1207 + 3) % 128;
        return listener;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00b8, code lost:
        if (r8.equals(m2002("쑥ต棔䅼犗贅뀒戍맩", 11 - android.view.MotionEvent.axisFromString("")).intern()) != false) goto L_0x011f;
     */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Enum m2001(java.lang.String r8) {
        /*
            int r0 = r8.hashCode()
            r1 = 5
            r2 = 2
            r3 = 7
            r4 = 6
            r5 = 0
            r6 = 0
            r7 = 0
            switch(r0) {
                case -1810696374: goto L_0x0105;
                case -1166291365: goto L_0x00df;
                case -276710660: goto L_0x00bb;
                case -54373961: goto L_0x00a2;
                case 63879010: goto L_0x0088;
                case 1167718561: goto L_0x006d;
                case 1813675631: goto L_0x004c;
                case 1815350732: goto L_0x0032;
                case 1926303783: goto L_0x0010;
                default: goto L_0x000e;
            }
        L_0x000e:
            goto L_0x011e
        L_0x0010:
            int r0 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r0 = r0 >> 16
            int r0 = r0 + r4
            java.lang.String r1 = "ಈ賞鑰⹃ག"
            java.lang.String r0 = m2002(r1, r0)
            java.lang.String r0 = r0.intern()
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x011e
            int r8 = f1207
            int r8 = r8 + 105
            int r8 = r8 % 128
            f1209 = r8
            r1 = r6
            goto L_0x011f
        L_0x0032:
            float r0 = android.graphics.PointF.length(r5, r5)
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            int r3 = r3 - r0
            java.lang.String r0 = "ꆻᄮᝤశ௴ꑖ\u0010ꁴ"
            java.lang.String r0 = m2002(r0, r3)
            java.lang.String r0 = r0.intern()
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x011e
            r1 = 3
            goto L_0x011f
        L_0x004c:
            int r0 = android.graphics.Color.blue(r6)
            int r0 = r0 + 127
            java.lang.String r1 = "¢­"
            java.lang.String r0 = m1995(r7, r7, r0, r1)
            java.lang.String r0 = r0.intern()
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x011e
            int r8 = f1207
            int r8 = r8 + 27
            int r8 = r8 % 128
            f1209 = r8
            r1 = r2
            goto L_0x011f
        L_0x006d:
            float r0 = android.util.TypedValue.complexToFloat(r6)
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            int r0 = 127 - r0
            java.lang.String r1 = "¢«©"
            java.lang.String r0 = m1995(r7, r7, r0, r1)
            java.lang.String r0 = r0.intern()
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x011e
            r1 = r3
            goto L_0x011f
        L_0x0088:
            r2 = 0
            int r0 = android.widget.ExpandableListView.getPackedPositionType(r2)
            int r1 = r1 - r0
            java.lang.String r0 = "?䮑姧߮\u0010ꁴ"
            java.lang.String r0 = m2002(r0, r1)
            java.lang.String r0 = r0.intern()
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x011e
            r1 = 4
            goto L_0x011f
        L_0x00a2:
            java.lang.String r0 = ""
            int r0 = android.view.MotionEvent.axisFromString(r0)
            int r0 = 11 - r0
            java.lang.String r2 = "쑥ต棔䅼犗贅뀒戍맩"
            java.lang.String r0 = m2002(r2, r0)
            java.lang.String r0 = r0.intern()
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x011e
            goto L_0x011f
        L_0x00bb:
            float r0 = android.view.ViewConfiguration.getScrollFriction()
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            int r0 = r0 + 126
            java.lang.String r1 = "¬¨©«"
            java.lang.String r0 = m1995(r7, r7, r0, r1)
            java.lang.String r0 = r0.intern()
            boolean r8 = r8.equals(r0)
            r1 = 1
            r8 = r8 ^ r1
            if (r8 == 0) goto L_0x00d6
            goto L_0x011e
        L_0x00d6:
            int r8 = f1207
            int r8 = r8 + 77
            int r8 = r8 % 128
            f1209 = r8
            goto L_0x011f
        L_0x00df:
            int r0 = android.graphics.Color.alpha(r6)
            int r0 = r0 + 127
            java.lang.String r1 = "ª©¢"
            java.lang.String r0 = m1995(r7, r7, r0, r1)
            java.lang.String r0 = r0.intern()
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x011e
            int r8 = f1209
            int r8 = r8 + 77
            int r0 = r8 % 128
            f1207 = r0
            int r8 = r8 % r2
            if (r8 != 0) goto L_0x0103
            r1 = 87
            goto L_0x011f
        L_0x0103:
            r1 = r4
            goto L_0x011f
        L_0x0105:
            int r0 = android.view.View.getDefaultSize(r6, r6)
            int r0 = 127 - r0
            java.lang.String r1 = "¬®"
            java.lang.String r0 = m1995(r7, r7, r0, r1)
            java.lang.String r0 = r0.intern()
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x011e
            r1 = 8
            goto L_0x011f
        L_0x011e:
            r1 = -1
        L_0x011f:
            switch(r1) {
                case 0: goto L_0x013b;
                case 1: goto L_0x0138;
                case 2: goto L_0x0135;
                case 3: goto L_0x0132;
                case 4: goto L_0x012f;
                case 5: goto L_0x012c;
                case 6: goto L_0x0129;
                case 7: goto L_0x0126;
                case 8: goto L_0x0123;
                default: goto L_0x0122;
            }
        L_0x0122:
            return r7
        L_0x0123:
            com.unity3d.services.core.webview.WebViewEventCategory r8 = com.unity3d.services.core.webview.WebViewEventCategory.LIFECYCLE
            return r8
        L_0x0126:
            com.unity3d.services.core.webview.WebViewEventCategory r8 = com.unity3d.services.core.webview.WebViewEventCategory.BROADCAST
            return r8
        L_0x0129:
            com.unity3d.services.core.webview.WebViewEventCategory r8 = com.unity3d.services.core.webview.WebViewEventCategory.STORAGE
            return r8
        L_0x012c:
            com.unity3d.services.core.webview.WebViewEventCategory r8 = com.unity3d.services.core.webview.WebViewEventCategory.CONNECTIVITY
            return r8
        L_0x012f:
            com.unity3d.services.core.webview.WebViewEventCategory r8 = com.unity3d.services.core.webview.WebViewEventCategory.CACHE
            return r8
        L_0x0132:
            com.unity3d.services.core.webview.WebViewEventCategory r8 = com.unity3d.services.core.webview.WebViewEventCategory.RESOLVE
            return r8
        L_0x0135:
            com.unity3d.services.core.webview.WebViewEventCategory r8 = com.unity3d.services.core.webview.WebViewEventCategory.REQUEST
            return r8
        L_0x0138:
            com.unity3d.services.core.webview.WebViewEventCategory r8 = com.unity3d.services.core.webview.WebViewEventCategory.VIDEOPLAYER
            return r8
        L_0x013b:
            com.unity3d.services.core.webview.WebViewEventCategory r8 = com.unity3d.services.core.webview.WebViewEventCategory.ADUNIT
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cc.m2001(java.lang.String):java.lang.Enum");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m2010() {
        f1209 = (f1207 + 63) % 128;
        String version = UnityAds.getVersion();
        if (version != null) {
            int i = f1209 + 105;
            f1207 = i % 128;
            return i % 2 == 0 ? version.split(m1995((String) null, (int[]) null, 99 / (ViewConfiguration.getScrollBarFadeDuration() % 75), "").intern())[0] : version.split(m1995((String) null, (int[]) null, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 127, "").intern())[0];
        }
        f1209 = (f1207 + 99) % 128;
        return null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static void m2005(IUnityAdsListener iUnityAdsListener) {
        f1207 = (f1209 + 11) % 128;
        UnityAds.addListener(iUnityAdsListener);
        f1209 = (f1207 + 85) % 128;
    }

    public static class e extends bg {

        /* renamed from: ﺙ  reason: contains not printable characters */
        private static int f1234 = 0;

        /* renamed from: ﻏ  reason: contains not printable characters */
        private static int f1235 = 1;

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static int f1236 = 1031895675;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private static byte[] f1237 = {5, 11, -13, 13, -11, 17, 34, -51, 11, -5, 25, -15, 35, 5, 11, -13, 13, -11, 17, 34, -51, 11, -5, 25, -15, 35, 19, -70, 11, -5, -7, 17, 3, 51, -69, 15, 3, 51, -69, 14, 2, -6, -13, 4, 13, -14, 69, -54, 49, -70, 5, 11, -5, -7, 71, -63, -2, 12, 18, -4, 19, -28, 13, -9, 0, 13, 31, 18, -4, 19, -28, 13, -9, 0, 13, 31, 20, -69, 1, 13, -9, 0, 13, -1, 52, -69, 14, 2, -6, -13, 4, 13, -14, 69, -54, 49, -70, 5, 11, -5, -7, 71, -63, -2, 12, 0, 0, 0, 0, 0};

        /* renamed from: ｋ  reason: contains not printable characters */
        private static int f1238 = 122;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static int f1239 = -2092926391;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private static short[] f1240;

        public e(String str) {
            super(str);
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final Map<String, bg.b> m2029() {
            HashMap hashMap = new HashMap();
            int i = f1234 + 33;
            f1235 = i % 128;
            if (i % 2 != 0) {
                return hashMap;
            }
            throw null;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final Class m2030(String str) {
            int i = f1234 + 103;
            f1235 = i % 128;
            if (i % 2 != 0) {
                char c = 65535;
                switch (str.hashCode()) {
                    case 252148886:
                        if (!(!str.equals(m2028((byte) (ViewConfiguration.getScrollBarFadeDuration() >> 16), (short) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) - 1), TextUtils.indexOf("", "", 0, 0) + PlaybackException.ERROR_CODE_SETUP_REQUIRED, -1031895674 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), 2092926456 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern()))) {
                            f1235 = (f1234 + 23) % 128;
                            c = 0;
                            break;
                        }
                        break;
                    case 961844241:
                        if (str.equals(m2028((byte) (-1 - TextUtils.indexOf("", '0', 0)), (short) (ViewConfiguration.getLongPressTimeout() >> 16), (ViewConfiguration.getMaximumFlingVelocity() >> 16) - 112, View.resolveSizeAndState(0, 0, 0) - 1031895617, 2092926458 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1))).intern())) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1067215379:
                        if (str.equals(m2028((byte) (-1 - TextUtils.lastIndexOf("", '0')), (short) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), -83 - TextUtils.indexOf("", "", 0, 0), -1031895609 - TextUtils.indexOf("", '0'), 2092926490 - ExpandableListView.getPackedPositionGroup(0)).intern())) {
                            int i2 = f1234 + 27;
                            f1235 = i2 % 128;
                            if (i2 % 2 != 0) {
                                c = 3;
                                break;
                            } else {
                                c = 5;
                                break;
                            }
                        }
                        break;
                    case 1531208100:
                        if (str.equals(m2028((byte) (1 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1))), (short) (Process.myPid() >> 22), -76 - TextUtils.getOffsetAfter("", 0), -1031895662 - View.MeasureSpec.getMode(0), 2092926490 - (KeyEvent.getMaxKeyCode() >> 16)).intern())) {
                            f1235 = (f1234 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
                            c = 1;
                            break;
                        }
                        break;
                }
                if (c == 0 || c == 1) {
                    return AdUnitActivity.class;
                }
                if (c == 2 || c == 3) {
                    return BannerView.class;
                }
                return null;
            }
            str.hashCode();
            throw null;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public final String m2031() {
            String str;
            int i = f1234 + 79;
            f1235 = i % 128;
            if (i % 2 == 0) {
                str = UnityAds.getVersion();
                int i2 = 91 / 0;
                if (str == null) {
                    return null;
                }
            } else {
                str = UnityAds.getVersion();
                if (str == null) {
                    return null;
                }
            }
            f1234 = (f1235 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
            String str2 = str.split(m2028((byte) Color.green(0), (short) (ImageFormat.getBitsPerPixel(0) + 1), -121 - (ViewConfiguration.getTouchSlop() >> 8), -1031895674 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), 2092926437 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1))).intern())[0];
            int i3 = f1234 + 99;
            f1235 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 73 / 0;
            }
            return str2;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        private static String m2028(byte b2, short s, int i, int i2, int i3) {
            String obj;
            synchronized (k.f2855) {
                try {
                    StringBuilder sb = new StringBuilder();
                    int i4 = f1238;
                    int i5 = i + i4;
                    int i6 = 0;
                    if (i5 == -1) {
                        i6 = 1;
                    }
                    if (i6 != 0) {
                        byte[] bArr = f1237;
                        if (bArr != null) {
                            i5 = (byte) (bArr[f1236 + i2] + i4);
                        } else {
                            i5 = (short) (f1240[f1236 + i2] + i4);
                        }
                    }
                    if (i5 > 0) {
                        k.f2858 = ((i2 + i5) - 2) + f1236 + i6;
                        k.f2856 = b2;
                        char c = (char) (i3 + f1239);
                        k.f2859 = c;
                        sb.append(c);
                        k.f2857 = k.f2859;
                        k.f2860 = 1;
                        while (k.f2860 < i5) {
                            byte[] bArr2 = f1237;
                            if (bArr2 != null) {
                                int i7 = k.f2858;
                                k.f2858 = i7 - 1;
                                k.f2859 = (char) (k.f2857 + (((byte) (bArr2[i7] + s)) ^ k.f2856));
                            } else {
                                short[] sArr = f1240;
                                int i8 = k.f2858;
                                k.f2858 = i8 - 1;
                                k.f2859 = (char) (k.f2857 + (((short) (sArr[i8] + s)) ^ k.f2856));
                            }
                            sb.append(k.f2859);
                            k.f2857 = k.f2859;
                            k.f2860++;
                        }
                    }
                    obj = sb.toString();
                } finally {
                }
            }
            return obj;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m1997(Object obj) {
        int i = f1207 + 71;
        f1209 = i % 128;
        int i2 = i % 2;
        WebViewApp.setCurrentApp((a) obj);
        if (i2 != 0) {
            int i3 = 17 / 0;
        }
        int i4 = f1207 + 49;
        f1209 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String m1994(BannerView bannerView) {
        int i = f1209 + 21;
        f1207 = i % 128;
        int i2 = i % 2;
        String placementId = bannerView.getPlacementId();
        if (i2 == 0) {
            int i3 = 69 / 0;
        }
        return placementId;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m1995(java.lang.String r5, int[] r6, int r7, java.lang.String r8) {
        /*
            if (r8 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r8 = r8.getBytes(r0)
        L_0x0008:
            byte[] r8 = (byte[]) r8
            if (r5 == 0) goto L_0x0010
            char[] r5 = r5.toCharArray()
        L_0x0010:
            char[] r5 = (char[]) r5
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.o.f2899
            monitor-enter(r0)
            char[] r1 = f1211     // Catch:{ all -> 0x0042 }
            int r2 = f1210     // Catch:{ all -> 0x0042 }
            boolean r3 = f1214     // Catch:{ all -> 0x0042 }
            r4 = 0
            if (r3 == 0) goto L_0x004b
            int r5 = r8.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
            char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0025:
            int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r6 >= r3) goto L_0x0044
            int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            byte r3 = r8[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 + r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r5[r6] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0025
        L_0x0042:
            r5 = move-exception
            goto L_0x00a5
        L_0x0044:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r6.<init>(r5)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r6
        L_0x004b:
            boolean r8 = f1212     // Catch:{ all -> 0x0042 }
            if (r8 == 0) goto L_0x007a
            int r6 = r5.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r6     // Catch:{ all -> 0x0042 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0056:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x0073
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            char r3 = r5[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r6[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0056
        L_0x0073:
            java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r5.<init>(r6)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r5
        L_0x007a:
            int r5 = r6.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
            char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0081:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x009e
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            r3 = r6[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r5[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0081
        L_0x009e:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r6.<init>(r5)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r6
        L_0x00a5:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cc.m1995(java.lang.String, int[], int, java.lang.String):java.lang.String");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2002(java.lang.String r12, int r13) {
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
            char r11 = f1206     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = f1205     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x005b }
            r3[r5] = r7     // Catch:{ all -> 0x005b }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = f1213     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = f1208     // Catch:{ all -> 0x005b }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cc.m2002(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static void m1999(BannerView bannerView, BannerView.IListener iListener) {
        f1209 = (f1207 + 33) % 128;
        bannerView.setListener(iListener);
        int i = f1207 + 73;
        f1209 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
