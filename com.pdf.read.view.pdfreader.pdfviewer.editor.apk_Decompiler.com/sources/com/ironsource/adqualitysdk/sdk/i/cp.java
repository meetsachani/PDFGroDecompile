package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import androidx.media3.common.PlaybackException;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.ironsource.adqualitysdk.sdk.i.jl;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class cp {

    /* renamed from: ﬤ  reason: contains not printable characters */
    private static int f1346 = 0;

    /* renamed from: ףּ  reason: contains not printable characters */
    private static int f1347 = 1;

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static char f1348 = '紗';

    /* renamed from: ﭴ  reason: contains not printable characters */
    private static char f1349 = '豬';

    /* renamed from: ﭸ  reason: contains not printable characters */
    private static char f1350 = '惽';

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static long f1351 = -2487500438217411902L;

    /* renamed from: ﮌ  reason: contains not printable characters */
    private static char f1352 = '๒';

    /* renamed from: ﮐ  reason: contains not printable characters */
    private jf f1353 = null;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private cn f1354;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private jm f1355;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private JSONObject f1356;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private y f1357;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private hs f1358;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private ch f1359;

    /* renamed from: ｋ  reason: contains not printable characters */
    private de f1360;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private bg f1361;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private dr f1362;

    public class a<K, T> {
    }

    public class b<K, T> {
    }

    public class c<K, T> {
    }

    public class d<K, T> {
    }

    public class e<K, T> {
    }

    public class f<K, T> {
    }

    public class g<K, T> {
    }

    public class j<K, T> {
    }

    public cp(cn cnVar, de deVar, bg bgVar, hs hsVar, dr drVar) {
        this.f1358 = hsVar;
        dr drVar2 = new dr(new HashMap(), drVar, true);
        this.f1362 = drVar2;
        drVar2.m2773(m2301().m3258());
        drVar.m2772(hsVar.m3263(), this);
        this.f1360 = deVar;
        this.f1361 = bgVar;
        this.f1359 = m2245();
        this.f1354 = cnVar;
        this.f1357 = new y();
        m2271(m2276("괋굙秥喈큮䭂ち䡇晷葊故덄㭗녞깯﹌챶鍱⥂脅❮쑂ᑡ婗偦ॅ彬潒赭牙", ViewConfiguration.getKeyRepeatDelay() >> 16).intern(), (List<Object>) new ArrayList());
        m2249();
    }

    /* renamed from: ﬤ  reason: contains not printable characters */
    private jf m2243() {
        AnonymousClass1 r0 = new jf() {
            public final void onActivityPaused(Activity activity) {
                cp cpVar = cp.this;
                cpVar.m2300(ik.f2458, cp.m2263(cpVar, activity, (Bundle) null));
            }

            public final void onActivityResumed(Activity activity) {
                cp cpVar = cp.this;
                cpVar.m2300(ik.f2457, cp.m2263(cpVar, activity, (Bundle) null));
            }
        };
        int i = f1347 + 65;
        f1346 = i % 128;
        if (i % 2 == 0) {
            return r0;
        }
        throw null;
    }

    /* renamed from: טּ  reason: contains not printable characters */
    private void m2244() {
        f1346 = (f1347 + 27) % 128;
        this.f1357.m4238();
        int i = f1346 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f1347 = i % 128;
        if (i % 2 == 0) {
            int i2 = 8 / 0;
        }
    }

    /* renamed from: ףּ  reason: contains not printable characters */
    private ch m2245() {
        AnonymousClass2 r0 = new ch() {
            /* renamed from: ﾇ  reason: contains not printable characters */
            public final void m2406(final String str, final List<Object> list) {
                cp.m2254(cp.this, str, true, false, list);
                cp.m2269(cp.this, (io) new io(false) {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2407() {
                        cp.m2254(cp.this, str, false, true, list);
                    }
                }, false);
                cp.m2269(cp.this, (io) new io(true) {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2407() {
                        cp.m2254(cp.this, str, false, true, list);
                    }
                }, true);
            }
        };
        f1346 = (f1347 + 35) % 128;
        return r0;
    }

    /* renamed from: ﭴ  reason: contains not printable characters */
    private void m2246() {
        f1346 = (f1347 + 101) % 128;
        this.f1357.m4241();
        int i = f1346 + 79;
        f1347 = i % 128;
        if (i % 2 == 0) {
            int i2 = 30 / 0;
        }
    }

    /* renamed from: ﭸ  reason: contains not printable characters */
    private void m2247() {
        f1346 = (f1347 + 23) % 128;
        this.f1357.m4239();
        int i = f1346 + 53;
        f1347 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    private dl m2248() {
        int i = f1347 + 97;
        f1346 = i % 128;
        if (i % 2 == 0) {
            dl r0 = m2293().m2215();
            int i2 = f1346 + 53;
            f1347 = i2 % 128;
            if (i2 % 2 != 0) {
                return r0;
            }
            throw null;
        }
        m2293().m2215();
        throw null;
    }

    /* renamed from: ﮌ  reason: contains not printable characters */
    private void m2249() {
        f1347 = (f1346 + 23) % 128;
        for (dn next : m2301().m3261()) {
            if (!(true ^ m2274(next))) {
                f1347 = (f1346 + 5) % 128;
                m2278(next);
            }
        }
        f1347 = (f1346 + 51) % 128;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ void m2254(cp cpVar, String str, boolean z, boolean z2, List list) {
        int i = f1346 + 81;
        f1347 = i % 128;
        int i2 = i % 2;
        cpVar.m2272(str, z, z2, list);
        if (i2 == 0) {
            int i3 = 72 / 0;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ JSONObject m2263(cp cpVar, Activity activity, Bundle bundle) {
        f1347 = (f1346 + 23) % 128;
        JSONObject r1 = cpVar.m2262(activity, bundle);
        f1346 = (f1347 + 101) % 128;
        return r1;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m2269(cp cpVar, io ioVar, boolean z) {
        f1346 = (f1347 + 109) % 128;
        cpVar.m2256(ioVar, z);
        int i = f1346 + 75;
        f1347 = i % 128;
        if (i % 2 == 0) {
            int i2 = 17 / 0;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ dr m2280(cp cpVar) {
        int i = f1346 + 47;
        f1347 = i % 128;
        int i2 = i % 2;
        dr drVar = cpVar.f1362;
        if (i2 != 0) {
            return drVar;
        }
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x001c, code lost:
        if (r3.f1353 != null) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002a, code lost:
        if (r3.f1353 != null) goto L_0x002c;
     */
    /* renamed from: ﭖ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m2287() {
        /*
            r3 = this;
            int r0 = f1347
            int r0 = r0 + 71
            int r1 = r0 % 128
            f1346 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L_0x001f
            r3.m2244()
            r3.m2246()
            r3.m2247()
            com.ironsource.adqualitysdk.sdk.i.jf r0 = r3.f1353
            r2 = 57
            int r2 = r2 / 0
            if (r0 == 0) goto L_0x0037
            goto L_0x002c
        L_0x001f:
            r3.m2244()
            r3.m2246()
            r3.m2247()
            com.ironsource.adqualitysdk.sdk.i.jf r0 = r3.f1353
            if (r0 == 0) goto L_0x0037
        L_0x002c:
            com.ironsource.adqualitysdk.sdk.i.ji r0 = com.ironsource.adqualitysdk.sdk.i.ji.m3669()
            com.ironsource.adqualitysdk.sdk.i.jf r2 = r3.f1353
            r0.m3671(r2)
            r3.f1353 = r1
        L_0x0037:
            com.ironsource.adqualitysdk.sdk.i.jm r0 = r3.f1355
            if (r0 == 0) goto L_0x0040
            r0.m3721()
            r3.f1355 = r1
        L_0x0040:
            r3.f1359 = r1
            int r0 = f1346
            int r0 = r0 + 105
            int r0 = r0 % 128
            f1347 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cp.m2287():void");
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public final de m2288() {
        int i = f1347;
        int i2 = i + 49;
        f1346 = i2 % 128;
        if (i2 % 2 == 0) {
            de deVar = this.f1360;
            int i3 = i + 55;
            f1346 = i3 % 128;
            if (i3 % 2 == 0) {
                return deVar;
            }
            throw null;
        }
        throw null;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public final dr m2289() {
        int i = f1347;
        dr drVar = this.f1362;
        int i2 = i + 11;
        f1346 = i2 % 128;
        if (i2 % 2 == 0) {
            return drVar;
        }
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public final ch m2290() {
        int i = f1346 + 47;
        f1347 = i % 128;
        if (i % 2 != 0) {
            return this.f1359;
        }
        int i2 = 96 / 0;
        return this.f1359;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public final String m2291() {
        StringBuilder sb = new StringBuilder();
        sb.append(m2293().m2224());
        sb.append(m2283("셋웭", -TextUtils.lastIndexOf("", '0', 0)).intern());
        sb.append(m2301().m3263());
        String obj = sb.toString();
        f1347 = (f1346 + 5) % 128;
        return obj;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public final JSONObject m2292() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ik.f2493, m2293().m2228());
            jSONObject.put(ik.f2446, m2293().m2221());
            jSONObject.put(ik.f2448, m2293().m2223());
            f1346 = (f1347 + 1) % 128;
        } catch (JSONException e2) {
            String intern = m2276("ႀგ鶃䤄紕꼤Ⳮ?怬秉ḿ蛜唸닣匷燽ื追萹", Process.getGidForName("") + 1).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m2283("䷎ᚮ駎夫䠫ꂈ먲珳뭺嬹๓僭䁓ꨚ䐆栵㴘簌櫵ᔕ겗䂖忌㙔᧒ٶ㹗", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 26).intern());
            sb.append(e2.getLocalizedMessage());
            n.m3961(intern, sb.toString());
        }
        f1347 = (f1346 + 87) % 128;
        return jSONObject;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final JSONObject m2299() {
        int i = (f1347 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        f1346 = i;
        JSONObject jSONObject = this.f1356;
        int i2 = i + 61;
        f1347 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 2 / 0;
        }
        return jSONObject;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ boolean m2258(Activity activity, List list) {
        f1347 = (f1346 + 73) % 128;
        boolean r1 = m2266(activity, (List<String>) list);
        f1346 = (f1347 + 19) % 128;
        return r1;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void m2278(com.ironsource.adqualitysdk.sdk.i.dn r14) {
        /*
            r13 = this;
            int r0 = f1346
            int r0 = r0 + 47
            int r0 = r0 % 128
            f1347 = r0
            java.lang.String r0 = r14.m2742()
            int r1 = r0.hashCode()
            r2 = 3
            java.lang.String r3 = ""
            java.lang.String r4 = "둫麗嬹๓䀏ᘄ喃劉"
            java.lang.String r5 = "퓆웭熎杊䛡븀"
            r6 = 1
            java.lang.String r7 = "⭮⬘䟩ᢶ乧畂絗홖"
            r8 = 4
            r9 = -1
            r10 = 2
            r11 = 0
            switch(r1) {
                case -1825565413: goto L_0x007e;
                case -1655966961: goto L_0x0068;
                case -787751952: goto L_0x0051;
                case 3619493: goto L_0x003b;
                case 1144592183: goto L_0x0023;
                default: goto L_0x0021;
            }
        L_0x0021:
            goto L_0x0096
        L_0x0023:
            int r1 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r1 = r1 >> 16
            java.lang.String r12 = "語諿ᝁ⣪풬犵냪䇹᮷➸䯗"
            java.lang.String r1 = m2276((java.lang.String) r12, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0096
            r0 = r8
            goto L_0x0097
        L_0x003b:
            int r1 = android.view.ViewConfiguration.getTouchSlop()
            int r1 = r1 >> 8
            java.lang.String r1 = m2276((java.lang.String) r7, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0096
            r0 = r6
            goto L_0x0097
        L_0x0051:
            int r1 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r1 = (byte) r1
            int r1 = r1 + 7
            java.lang.String r1 = m2283((java.lang.String) r5, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0096
            r0 = r10
            goto L_0x0097
        L_0x0068:
            int r1 = android.graphics.ImageFormat.getBitsPerPixel(r11)
            int r1 = 7 - r1
            java.lang.String r1 = m2283((java.lang.String) r4, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0096
            r0 = r11
            goto L_0x0097
        L_0x007e:
            int r1 = android.text.TextUtils.getCapsMode(r3, r11, r11)
            int r1 = r1 + 17
            java.lang.String r12 = "둫麗嬹๓䀏ᘄ喃劉뇔ꕉ꼹듞੘䑙梼ꘌ฿"
            java.lang.String r1 = m2283((java.lang.String) r12, (int) r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0096
            r0 = r2
            goto L_0x0097
        L_0x0096:
            r0 = r9
        L_0x0097:
            if (r0 == 0) goto L_0x0124
            if (r0 == r6) goto L_0x010d
            if (r0 == r10) goto L_0x00f8
            if (r0 == r2) goto L_0x00b6
            if (r0 == r8) goto L_0x00a2
            goto L_0x00f7
        L_0x00a2:
            com.ironsource.adqualitysdk.sdk.i.jm r0 = new com.ironsource.adqualitysdk.sdk.i.jm
            java.util.List r14 = r14.m2744()
            java.util.List r14 = r13.m2277((java.util.List<java.lang.String>) r14)
            com.ironsource.adqualitysdk.sdk.i.jo r14 = r13.m2250((java.util.List<java.lang.String>) r14)
            r0.<init>(r14)
            r13.f1355 = r0
            goto L_0x00f7
        L_0x00b6:
            com.ironsource.adqualitysdk.sdk.i.jf r0 = r13.f1353
            if (r0 != 0) goto L_0x00f7
            int r0 = f1347
            int r0 = r0 + 11
            int r1 = r0 % 128
            f1346 = r1
            int r0 = r0 % r10
            if (r0 == 0) goto L_0x00e0
            java.util.List r14 = r14.m2744()
            java.util.List r14 = r13.m2277((java.util.List<java.lang.String>) r14)
            com.ironsource.adqualitysdk.sdk.i.jf r14 = r13.m2260((java.util.List<java.lang.String>) r14)
            r13.f1353 = r14
            com.ironsource.adqualitysdk.sdk.i.ji r14 = com.ironsource.adqualitysdk.sdk.i.ji.m3669()
            com.ironsource.adqualitysdk.sdk.i.jf r0 = r13.f1353
            r14.m3672(r0)
            r14 = 62
            int r14 = r14 / r11
            return
        L_0x00e0:
            java.util.List r14 = r14.m2744()
            java.util.List r14 = r13.m2277((java.util.List<java.lang.String>) r14)
            com.ironsource.adqualitysdk.sdk.i.jf r14 = r13.m2260((java.util.List<java.lang.String>) r14)
            r13.f1353 = r14
            com.ironsource.adqualitysdk.sdk.i.ji r14 = com.ironsource.adqualitysdk.sdk.i.ji.m3669()
            com.ironsource.adqualitysdk.sdk.i.jf r0 = r13.f1353
            r14.m3672(r0)
        L_0x00f7:
            return
        L_0x00f8:
            r13.m2265((com.ironsource.adqualitysdk.sdk.i.dn) r14)
            int r0 = android.text.TextUtils.getOffsetAfter(r3, r11)
            int r0 = 6 - r0
            java.lang.String r0 = m2283((java.lang.String) r5, (int) r0)
            java.lang.String r0 = r0.intern()
            r13.m2270((java.lang.String) r0, (com.ironsource.adqualitysdk.sdk.i.dn) r14)
            return
        L_0x010d:
            r13.m2284((com.ironsource.adqualitysdk.sdk.i.dn) r14)
            float r0 = android.view.ViewConfiguration.getScrollFriction()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            int r0 = r0 + r9
            java.lang.String r0 = m2276((java.lang.String) r7, (int) r0)
            java.lang.String r0 = r0.intern()
            r13.m2270((java.lang.String) r0, (com.ironsource.adqualitysdk.sdk.i.dn) r14)
            return
        L_0x0124:
            r13.m2255((com.ironsource.adqualitysdk.sdk.i.dn) r14)
            int r0 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r0 = r0 >> 8
            int r0 = r0 + 8
            java.lang.String r0 = m2283((java.lang.String) r4, (int) r0)
            java.lang.String r0 = r0.intern()
            r13.m2270((java.lang.String) r0, (com.ironsource.adqualitysdk.sdk.i.dn) r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cp.m2278(com.ironsource.adqualitysdk.sdk.i.dn):void");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final bg m2295() {
        int i = f1346;
        bg bgVar = this.f1361;
        int i2 = i + 69;
        f1347 = i2 % 128;
        if (i2 % 2 != 0) {
            return bgVar;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Context m2297() {
        int i = f1346 + 27;
        f1347 = i % 128;
        if (i % 2 != 0) {
            Context r0 = m2293().m2214();
            f1346 = (f1347 + 45) % 128;
            return r0;
        }
        m2293().m2214();
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m2302(JSONObject jSONObject) {
        f1347 = (f1346 + 105) % 128;
        this.f1356 = kc.m3859(jSONObject, true);
        int i = f1346 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
        f1347 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private JSONObject m2264(JSONObject jSONObject) {
        f1346 = (f1347 + 3) % 128;
        JSONObject r0 = m2292();
        kc.m3862(r0, jSONObject);
        f1347 = (f1346 + 43) % 128;
        return r0;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final cn m2293() {
        int i = (f1347 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        f1346 = i;
        cn cnVar = this.f1354;
        f1347 = (i + 39) % 128;
        return cnVar;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final dt m2298(String str) {
        int i = f1346;
        f1347 = (i + 113) % 128;
        if (str != null) {
            return m2301().m3260(str);
        }
        f1347 = (i + 101) % 128;
        return null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final hs m2301() {
        int i = f1346;
        hs hsVar = this.f1358;
        f1347 = (i + 51) % 128;
        return hsVar;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m2285(JSONObject jSONObject, l lVar, l lVar2, iq iqVar) {
        int i = f1346 + 71;
        f1347 = i % 128;
        if (i % 2 != 0) {
            this.f1357.m4243(jSONObject, m2251(lVar, lVar2), m2243(), iqVar);
            int i2 = f1346 + 37;
            f1347 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 37 / 0;
                return;
            }
            return;
        }
        this.f1357.m4243(jSONObject, m2251(lVar, lVar2), m2243(), iqVar);
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m2294(in inVar) {
        f1346 = (f1347 + 53) % 128;
        this.f1354.m2217().m938(inVar);
        f1346 = (f1347 + 67) % 128;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m2255(dn dnVar) {
        int i = f1347 + 53;
        f1346 = i % 128;
        AnonymousClass3 r1 = null;
        if (i % 2 == 0) {
            JSONObject r0 = m2268(dnVar.m2745());
            if (r0 != null) {
                f1346 = (f1347 + 33) % 128;
                final String r10 = dnVar.m2740();
                if (!TextUtils.isEmpty(r10)) {
                    int i2 = f1346 + 113;
                    f1347 = i2 % 128;
                    if (i2 % 2 != 0) {
                        final dt r2 = m2298(r10);
                        if (r2 != null) {
                            r1 = new iq() {

                                /* renamed from: ﺙ  reason: contains not printable characters */
                                private static int f1402 = 1;

                                /* renamed from: ﻐ  reason: contains not printable characters */
                                private static long f1403 = 9123637211593282409L;

                                /* renamed from: ﻛ  reason: contains not printable characters */
                                private static int f1404;

                                /* renamed from: ｋ  reason: contains not printable characters */
                                public final List<WebView> m2409(Object obj) {
                                    f1404 = (f1402 + 35) % 128;
                                    try {
                                        List<WebView> list = (List) r2.m2832(cp.m2280(cp.this), cp.this, Collections.singletonList(obj)).m2839();
                                        int i = f1402 + 85;
                                        f1404 = i % 128;
                                        if (i % 2 == 0) {
                                            return list;
                                        }
                                        throw null;
                                    } catch (Exception unused) {
                                        String intern = m2408("?䤶驶볉廟볙ꡞ죾奤樍柮纠ନᦀ㔍댒ﶊ", -TextUtils.lastIndexOf("", '0', 0)).intern();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(m2408("층칰ￆ泝쉍㘒豆菣跰郼ㆨ唉䈘⚞揿⚾Ⴈ镐ꕲ맦욼䩶笳俋ࠛᾟ৳ᰪ먡", -TextUtils.lastIndexOf("", '0', 0, 0)).intern());
                                        sb.append(r10);
                                        n.m3961(intern, sb.toString());
                                        return null;
                                    }
                                }

                                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
                                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
                                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
                                /* JADX WARNING: Failed to insert additional move for type inference */
                                /* JADX WARNING: Multi-variable type inference failed */
                                /* renamed from: ｋ  reason: contains not printable characters */
                                /* Code decompiled incorrectly, please refer to instructions dump. */
                                private static java.lang.String m2408(java.lang.String r9, int r10) {
                                    /*
                                        if (r9 == 0) goto L_0x0006
                                        char[] r9 = r9.toCharArray()
                                    L_0x0006:
                                        char[] r9 = (char[]) r9
                                        java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
                                        monitor-enter(r0)
                                        long r1 = f1403     // Catch:{ all -> 0x0034 }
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
                                        long r7 = f1403     // Catch:{ all -> 0x0034 }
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
                                    throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cp.AnonymousClass3.m2408(java.lang.String, int):java.lang.String");
                                }
                            };
                        } else {
                            String r22 = m2291();
                            StringBuilder sb = new StringBuilder();
                            sb.append(m2283("왫캸?অ譑똷儁즃㥆菱?ꀀ䱬뿊쥉?溳夫䠫", 21 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))).intern());
                            sb.append(r10);
                            sb.append(m2283("틣৅湷쒢Ჟ믽ࣆ㰕熎杊", (ViewConfiguration.getTapTimeout() >> 16) + 10).intern());
                            cq.m2437(r22, sb.toString(), (Throwable) null);
                        }
                    } else {
                        m2298(r10);
                        throw null;
                    }
                }
                m2285(r0, m2281(false), m2281(true), r1);
                return;
            }
            return;
        }
        m2268(dnVar.m2745());
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m2284(dn dnVar) {
        int i = f1347 + 83;
        f1346 = i % 128;
        if (i % 2 == 0) {
            JSONObject r0 = m2268(dnVar.m2745());
            if (r0 != null) {
                String r9 = dnVar.m2743();
                t r3 = m2275(true);
                t r4 = m2275(false);
                if (TextUtils.isEmpty(r9)) {
                    m2279(r0, r4, r3);
                } else {
                    final dt r5 = m2298(r9);
                    if (r5 != null) {
                        m2257(r0, r4, r3, new is() {
                            /* renamed from: ﾇ  reason: contains not printable characters */
                            public final boolean m2417(View view) {
                                return r5.m2832(cp.m2280(cp.this), cp.this, Collections.singletonList(view)).m2843();
                            }
                        });
                        f1347 = (f1346 + 59) % 128;
                        return;
                    }
                    String r02 = m2291();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m2283("왫캸?অ譑똷儁즃㥆菱?ꀀ䱬뿊쥉?溳夫䠫", (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 22).intern());
                    sb.append(r9);
                    sb.append(m2283("틣৅湷쒢Ჟ믽ࣆ㰕熎杊", 9 - ImageFormat.getBitsPerPixel(0)).intern());
                    cq.m2437(r02, sb.toString(), (Throwable) null);
                    f1346 = (f1347 + 49) % 128;
                    return;
                }
            }
            int i2 = f1347 + 107;
            f1346 = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 90 / 0;
                return;
            }
            return;
        }
        m2268(dnVar.m2745());
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private void m2270(String str, dn dnVar) {
        f1346 = (f1347 + 107) % 128;
        JSONObject r7 = m2268(dnVar.m2745());
        if (r7 != null) {
            int i = f1347 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
            f1346 = i % 128;
            if (i % 2 == 0 ? r7.has(m2283("ᬝ堐뢹㑑ګ∦ᨅ㱘鏶嬹๓弨末ꂟ焳袶坆", 17 - TextUtils.indexOf("", '0')).intern()) : r7.has(m2283("ᬝ堐뢹㑑ګ∦ᨅ㱘鏶嬹๓弨末ꂟ焳袶坆", 115 - TextUtils.indexOf("", 1)).intern())) {
                jl.b r1 = jl.b.m3713(r7.optString(m2283("ᬝ堐뢹㑑ګ∦ᨅ㱘鏶嬹๓弨末ꂟ焳袶坆", 17 - ImageFormat.getBitsPerPixel(0)).intern(), (String) null));
                String r6 = m2261(str, r7);
                if (r1 != null) {
                    f1346 = (f1347 + 1) % 128;
                    jl.m3707().m3709(r6, r1);
                }
            }
        }
        int i2 = f1346 + 15;
        f1347 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 11 / 0;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m2265(dn dnVar) {
        int i = f1347 + 81;
        f1346 = i % 128;
        if (i % 2 == 0) {
            JSONObject r4 = m2268(dnVar.m2745());
            if (r4 != null) {
                m2273(r4, m2267(false), m2267(true));
            }
            int i2 = f1346 + 59;
            f1347 = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            return;
        }
        m2268(dnVar.m2745());
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00b6  */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2261(java.lang.String r8, org.json.JSONObject r9) {
        /*
            int r0 = f1347
            int r0 = r0 + 45
            int r0 = r0 % 128
            f1346 = r0
            int r0 = r8.hashCode()
            r1 = -1655966961(0xffffffff9d4bf30f, float:-2.6992485E-21)
            r2 = 0
            r3 = 48
            java.lang.String r4 = ""
            r5 = -1
            r6 = 2
            r7 = 1
            if (r0 == r1) goto L_0x006a
            r1 = -787751952(0xffffffffd10bdbf0, float:-3.754315E10)
            if (r0 == r1) goto L_0x0043
            r1 = 3619493(0x373aa5, float:5.07199E-39)
            if (r0 == r1) goto L_0x0024
            goto L_0x0084
        L_0x0024:
            int r0 = android.text.TextUtils.indexOf(r4, r3)
            int r0 = r0 + r7
            java.lang.String r1 = "⭮⬘䟩ᢶ乧畂絗홖"
            java.lang.String r0 = m2276((java.lang.String) r1, (int) r0)
            java.lang.String r0 = r0.intern()
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x0084
            int r8 = f1346
            int r8 = r8 + 37
            int r8 = r8 % 128
            f1347 = r8
            r8 = r7
            goto L_0x0085
        L_0x0043:
            int r0 = android.view.ViewConfiguration.getTouchSlop()
            int r0 = r0 >> 8
            int r0 = 6 - r0
            java.lang.String r1 = "퓆웭熎杊䛡븀"
            java.lang.String r0 = m2283((java.lang.String) r1, (int) r0)
            java.lang.String r0 = r0.intern()
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x0084
            int r8 = f1346
            int r8 = r8 + 69
            int r0 = r8 % 128
            f1347 = r0
            int r8 = r8 % r6
            if (r8 != 0) goto L_0x0068
            r8 = 3
            goto L_0x0085
        L_0x0068:
            r8 = r6
            goto L_0x0085
        L_0x006a:
            int r0 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r0 = r0 >> 16
            int r0 = 8 - r0
            java.lang.String r1 = "둫麗嬹๓䀏ᘄ喃劉"
            java.lang.String r0 = m2283((java.lang.String) r1, (int) r0)
            java.lang.String r0 = r0.intern()
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x0084
            r8 = r2
            goto L_0x0085
        L_0x0084:
            r8 = r5
        L_0x0085:
            r0 = 0
            if (r8 == 0) goto L_0x00b6
            if (r8 == r7) goto L_0x00a2
            if (r8 == r6) goto L_0x008d
            return r0
        L_0x008d:
            int r8 = android.view.View.MeasureSpec.getMode(r2)
            int r8 = 13 - r8
            java.lang.String r1 = "䀏ᘄ锃⣜熀誖?ｈ墟޿砈ꘌ฿"
            java.lang.String r8 = m2283((java.lang.String) r1, (int) r8)
            java.lang.String r8 = r8.intern()
            java.lang.String r8 = r9.optString(r8, r0)
            return r8
        L_0x00a2:
            int r8 = android.text.TextUtils.lastIndexOf(r4, r3)
            int r5 = r5 - r8
            java.lang.String r8 = "噵嘔羌塃誾䴪㶑ኑ鴘舱梌쀄뜭ꎤ꒦㜌麺"
            java.lang.String r8 = m2276((java.lang.String) r8, (int) r5)
            java.lang.String r8 = r8.intern()
            java.lang.String r8 = r9.optString(r8, r0)
            return r8
        L_0x00b6:
            int r8 = android.view.ViewConfiguration.getEdgeSlop()
            int r8 = r8 >> 16
            java.lang.String r1 = "楺椛荁撗혗뇧Œ串ꈆ绢呭따＞䯪齍ࠏჾ"
            java.lang.String r8 = m2276((java.lang.String) r1, (int) r8)
            java.lang.String r8 = r8.intern()
            java.lang.String r8 = r9.optString(r8, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cp.m2261(java.lang.String, org.json.JSONObject):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private void m2273(JSONObject jSONObject, u uVar, u uVar2) {
        int i = f1346 + 63;
        f1347 = i % 128;
        if (i % 2 == 0) {
            this.f1357.m4240(jSONObject, m2282(uVar, uVar2));
            int i2 = 95 / 0;
            return;
        }
        this.f1357.m4240(jSONObject, m2282(uVar, uVar2));
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static boolean m2274(dn dnVar) {
        List r0 = as.m541().m545();
        ISAdQualityAdType r3 = dnVar.m2741();
        if (r0 == null || r3 == ISAdQualityAdType.UNKNOWN) {
            return true;
        }
        f1346 = (f1347 + 35) % 128;
        if (!(!r0.contains(r3))) {
            return false;
        }
        f1347 = (f1346 + 111) % 128;
        return true;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private void m2279(JSONObject jSONObject, t tVar, t tVar2) {
        f1347 = (f1346 + 43) % 128;
        this.f1357.m4244(jSONObject, m2252(tVar, tVar2));
        f1346 = (f1347 + 37) % 128;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private List<String> m2277(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it2 = list.iterator();
        while (!(!it2.hasNext())) {
            int i = f1346 + 29;
            f1347 = i % 128;
            if (i % 2 != 0) {
                String next = it2.next();
                if (true ^ m2286(next)) {
                    arrayList.add(next);
                    f1346 = (f1347 + 35) % 128;
                } else {
                    String r1 = m2253(next);
                    if (r1 != null) {
                        arrayList.add(r1);
                    }
                }
            } else {
                m2286(it2.next());
                throw null;
            }
        }
        return arrayList;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m2257(JSONObject jSONObject, t tVar, t tVar2, is isVar) {
        int i = f1346 + 79;
        f1347 = i % 128;
        if (i % 2 != 0) {
            this.f1357.m4242(jSONObject, m2252(tVar, tVar2), isVar);
        } else {
            this.f1357.m4242(jSONObject, m2252(tVar, tVar2), isVar);
            throw null;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private boolean m2259(JSONObject jSONObject, String str) {
        f1346 = (f1347 + 69) % 128;
        Object opt = jSONObject.opt(str);
        if (opt instanceof String) {
            String str2 = (String) opt;
            if (!m2286(str2)) {
                return true;
            }
            f1347 = (f1346 + 103) % 128;
            String r1 = m2253(str2);
            if (r1 != null) {
                jSONObject.put(str, r1);
                return true;
            }
            String r4 = m2291();
            StringBuilder sb = new StringBuilder();
            sb.append(m2283("⣜熀誖?祐꺐", 5 - ((byte) KeyEvent.getModifierMetaStateMask())).intern());
            sb.append(str2);
            sb.append(m2276("풨품焈䛳熀䎤⌘ᾀ貤瘐ኻ䋖릾뵇忻떐耍袱⾞휾떈⏧壂ᨳﺇ᛫薎愢⮘姵캀둯咍貍奄﭂腶", TextUtils.indexOf("", "", 0)).intern());
            cq.m2439(r4, sb.toString());
            return false;
        } else if (!(opt instanceof JSONArray)) {
            return true;
        } else {
            try {
                jSONObject.put(str, new JSONArray(m2277(kc.m3864((JSONArray) opt))));
                return true;
            } catch (JSONException unused) {
                return true;
            }
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private JSONObject m2268(JSONObject jSONObject) {
        dl r3;
        f1346 = (f1347 + 49) % 128;
        String optString = jSONObject.optString(m2276("咰哚訲䋧ﷰ뢃✳旄鿝瞞爂黆", (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1))).intern());
        jSONObject.remove(m2276("咰哚訲䋧ﷰ뢃✳旄鿝瞞爂黆", ImageFormat.getBitsPerPixel(0) + 1).intern());
        if (jSONObject.optBoolean(m2283("㥆菱㦰ꀄ?葨", (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 7).intern()) && (r3 = m2248()) != null) {
            f1347 = (f1346 + 77) % 128;
            if (!TextUtils.isEmpty(r3.m2735())) {
                jSONObject.remove(m2283("㥆菱㦰ꀄ?葨", 8 - View.MeasureSpec.getSize(0)).intern());
                try {
                    String intern = m2283("쓱㜻瞧᜵Ԓ샪㦰ꀄ?", 10 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern();
                    StringBuilder sb = new StringBuilder();
                    sb.append(optString);
                    sb.append(r3.m2735());
                    jSONObject.put(intern, sb.toString());
                } catch (JSONException unused) {
                }
            }
            if (r3.m2734()) {
                try {
                    jSONObject.put(m2283("袔踲糲ꬭ믴᳛闩?葨", TextUtils.indexOf("", "") + 10).intern(), true);
                } catch (JSONException unused2) {
                }
            }
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            int i = f1346 + 7;
            f1347 = i % 128;
            if (i % 2 == 0) {
                int i2 = 61 / 0;
                if (!m2259(jSONObject, keys.next())) {
                }
            } else if (!m2259(jSONObject, keys.next())) {
            }
            return null;
        }
        return jSONObject;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static boolean m2286(String str) {
        int i = f1346 + 117;
        f1347 = i % 128;
        return str.endsWith(m2276("鿻鿕磥ኇא䩄睯鷷咀蕜", ExpandableListView.getPackedPositionType(i % 2 == 0 ? 1 : 0)).intern());
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private l m2281(final boolean z) {
        AnonymousClass11 r0 = new l() {

            /* renamed from: ﱡ  reason: contains not printable characters */
            private static int f1367 = 1;

            /* renamed from: ﻏ  reason: contains not printable characters */
            private static int f1368 = 0;

            /* renamed from: ﻐ  reason: contains not printable characters */
            private static char f1369 = '≩';

            /* renamed from: ﻛ  reason: contains not printable characters */
            private static long f1370;

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static int f1371;

            /* renamed from: ﻐ  reason: contains not printable characters */
            public final /* synthetic */ void m2307(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f1368 + 115;
                f1367 = i % 128;
                int i2 = i % 2;
                m2314(jSONObject, (WebView) obj, (Activity) obj2);
                if (i2 != 0) {
                    f1367 = (f1368 + 81) % 128;
                    return;
                }
                throw null;
            }

            /* renamed from: ﻛ  reason: contains not printable characters */
            public final /* synthetic */ void m2310(JSONObject jSONObject, Object obj, Object obj2) {
                f1368 = (f1367 + 119) % 128;
                m2311(jSONObject, (WebView) obj, (Activity) obj2);
                int i = f1368 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
                f1367 = i % 128;
                if (i % 2 == 0) {
                    int i2 = 44 / 0;
                }
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            public final /* synthetic */ void m2312(JSONObject jSONObject, Object obj, Object obj2) {
                f1367 = (f1368 + 21) % 128;
                m2308(jSONObject, (WebView) obj, (Activity) obj2);
                int i = f1368 + 97;
                f1367 = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final /* synthetic */ void m2316(JSONObject jSONObject, Object obj, Object obj2) {
                f1367 = (f1368 + 83) % 128;
                m2306(jSONObject, (WebView) obj, (Activity) obj2);
                f1367 = (f1368 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m2320(JSONObject jSONObject, Object obj, Object obj2) {
                f1368 = (f1367 + 9) % 128;
                m2318(jSONObject, (WebView) obj, (Activity) obj2);
                int i = f1367 + 11;
                f1368 = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            }

            /* renamed from: ﻐ  reason: contains not printable characters */
            public final void m2306(JSONObject jSONObject, WebView webView, Activity activity) {
                int i = f1367 + 57;
                f1368 = i % 128;
                m2304((i % 2 != 0 ? m2305(Color.rgb(1, 1, 1) * -1228698065, (char) (ExpandableListView.getPackedPositionForGroup(1) > 1 ? 1 : (ExpandableListView.getPackedPositionForGroup(1) == 1 ? 0 : -1)), "⼊쎎䂷⃒", "垽扔㘖㲵遐硪Ⴙ갡냻㌨踑", "\u0000\u0000\u0000\u0000") : m2305(-1228698065 - Color.rgb(0, 0, 0), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), "⼊쎎䂷⃒", "垽扔㘖㲵遐硪Ⴙ갡냻㌨踑", "\u0000\u0000\u0000\u0000")).intern(), jSONObject, webView, (Object) null, activity);
            }

            /* renamed from: ﻛ  reason: contains not printable characters */
            public final void m2308(JSONObject jSONObject, WebView webView, Activity activity) {
                int i = f1367 + 57;
                f1368 = i % 128;
                m2304(m2305(i % 2 != 0 ? -1336047436 << (PointF.length(0.0f, 1.0f) > 1.0f ? 1 : (PointF.length(0.0f, 1.0f) == 1.0f ? 0 : -1)) : (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 1336047436, (char) View.MeasureSpec.getSize(0), "뒻嶈ධホ", "㑡₋隂筠꯱뤯鬥ഡ஀嬋贋", "\u0000\u0000\u0000\u0000").intern(), jSONObject, webView, (Object) null, activity);
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            public final /* synthetic */ void m2313(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                f1367 = (f1368 + 59) % 128;
                m2315(jSONObject, (WebView) obj, obj2, (Activity) obj3);
                f1367 = (f1368 + 25) % 128;
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final /* synthetic */ void m2317(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                int i = f1368 + 53;
                f1367 = i % 128;
                int i2 = i % 2;
                m2319(jSONObject, (WebView) obj, obj2, (Activity) obj3);
                if (i2 == 0) {
                    int i3 = 5 / 0;
                }
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final /* synthetic */ void m2321(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                int i = f1367 + 3;
                f1368 = i % 128;
                int i2 = i % 2;
                m2309(jSONObject, (WebView) obj, obj2, (Activity) obj3);
                if (i2 == 0) {
                    f1368 = (f1367 + 55) % 128;
                    return;
                }
                throw null;
            }

            /* renamed from: ﻐ  reason: contains not printable characters */
            private void m2304(String str, JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                cp.m2254(cp.this, C5436HISPj7KHQ7.cWbN6pumKk(new StringBuilder(), m2305(1690122599 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 58099), "杹봹ꋢ", "䔶᢭Ⴛ䰗耲䩘燝ὦ⯶㵊玞捡끴锩쥂𤋮釾⃛", "\u0000\u0000\u0000\u0000"), str), z, false, Arrays.asList(new Object[]{jSONObject, webView, obj, activity}));
                f1367 = (f1368 + 75) % 128;
            }

            /* renamed from: ﻛ  reason: contains not printable characters */
            public final void m2309(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                f1368 = (f1367 + 23) % 128;
                m2304(m2305((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 126652813, (char) (46941 - Color.red(0)), "踄貑崇㦷", "?䲦붞敜橋맃쥾꘮륀㞀䪴﹜뙘ⴀ", "\u0000\u0000\u0000\u0000").intern(), jSONObject, webView, obj, activity);
                f1367 = (f1368 + 117) % 128;
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            public final void m2311(JSONObject jSONObject, WebView webView, Activity activity) {
                int indexOf;
                int modifierMetaStateMask;
                int i = f1367 + 87;
                f1368 = i % 128;
                if (i % 2 != 0) {
                    indexOf = TextUtils.indexOf("", "");
                    modifierMetaStateMask = (byte) KeyEvent.getModifierMetaStateMask();
                } else {
                    indexOf = TextUtils.indexOf("", "");
                    modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 1;
                }
                m2304(m2305(indexOf, (char) modifierMetaStateMask, "ꁣꐧ缷ʦ", "庴ᓽᆇ좔Ƴ丌鷵", "\u0000\u0000\u0000\u0000").intern(), jSONObject, webView, (Object) null, activity);
                f1367 = (f1368 + 1) % 128;
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final void m2314(JSONObject jSONObject, WebView webView, Activity activity) {
                int fadingEdgeLength;
                char resolveSize;
                int i = f1367 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
                f1368 = i % 128;
                if (i % 2 != 0) {
                    fadingEdgeLength = ViewConfiguration.getFadingEdgeLength() - 124;
                    resolveSize = (char) (59741 >> View.resolveSize(1, 0));
                } else {
                    fadingEdgeLength = ViewConfiguration.getFadingEdgeLength() >> 16;
                    resolveSize = (char) (View.resolveSize(0, 0) + 59741);
                }
                m2304(m2305(fadingEdgeLength, resolveSize, "專푃工맩", "䷥邀枏胖॒坹ﲪ憡뮹⬒臌ᒘﱗ뻗?", "\u0000\u0000\u0000\u0000").intern(), jSONObject, webView, (Object) null, activity);
                f1368 = (f1367 + 27) % 128;
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m2318(JSONObject jSONObject, WebView webView, Activity activity) {
                f1368 = (f1367 + 93) % 128;
                m2304(m2305((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getTouchSlop() >> 8), "㈡蠽漶烔", "䉮먌瀠뀅℘權ꨚ㆝蓸鏠", "\u0000\u0000\u0000\u0000").intern(), jSONObject, webView, (Object) null, activity);
                f1368 = (f1367 + 35) % 128;
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final void m2315(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                f1367 = (f1368 + 73) % 128;
                m2304(m2305(-1576291188 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) TextUtils.indexOf("", "", 0, 0), "賴ழ", "克࿖㭵Ṉ㓂쿶萮㘪", "\u0000\u0000\u0000\u0000").intern(), jSONObject, webView, obj, activity);
                f1368 = (f1367 + 93) % 128;
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m2319(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                f1367 = (f1368 + 65) % 128;
                m2304(m2305(ViewConfiguration.getScrollDefaultDelay() >> 16, (char) TextUtils.indexOf("", "", 0), "⊮ᭉ", "楊辂̺廸쥥ᢀᇴ꺊䭀䠅춴龨ᰌ禮꫿墲ݯ蔪娚┺", "\u0000\u0000\u0000\u0000").intern(), jSONObject, webView, obj, activity);
                f1368 = (f1367 + 83) % 128;
            }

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
            /* renamed from: ﾇ  reason: contains not printable characters */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String m2305(int r7, char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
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
                    long r5 = f1370     // Catch:{ all -> 0x007c }
                    long r3 = r3 ^ r5
                    int r1 = f1371     // Catch:{ all -> 0x007c }
                    long r5 = (long) r1     // Catch:{ all -> 0x007c }
                    long r3 = r3 ^ r5
                    char r1 = f1369     // Catch:{ all -> 0x007c }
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
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cp.AnonymousClass11.m2305(int, char, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
            }
        };
        f1346 = (f1347 + 87) % 128;
        return r0;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private jf m2260(final List<String> list) {
        AnonymousClass9 r0 = new jf() {

            /* renamed from: ﱟ  reason: contains not printable characters */
            private static int f1429 = 1;

            /* renamed from: ﻐ  reason: contains not printable characters */
            private static int f1430 = 148;

            /* renamed from: ｋ  reason: contains not printable characters */
            private static int f1431;

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static int[] f1432 = {-1839091908, -1280514251, 1409461631, -1736891650, -24849053, 1618061950, -303040059, 1846180772, -429116926, 2082118441, 2027566915, -145752514, 1476367641, -2060593147, 1802025704, -253270996, 1751524173, -194717286};

            /* renamed from: ﻐ  reason: contains not printable characters */
            private void m2421(final String str, final List<Object> list) {
                m2422(str, true, list);
                s.m4065(new it() {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2428() {
                        AnonymousClass9.m2424(AnonymousClass9.this, str, list);
                    }
                });
                f1431 = (f1429 + 105) % 128;
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public static /* synthetic */ void m2424(AnonymousClass9 r1, String str, List list) {
                f1431 = (f1429 + 103) % 128;
                r1.m2422(str, false, list);
                int i = f1431 + 19;
                f1429 = i % 128;
                if (i % 2 == 0) {
                    int i2 = 30 / 0;
                }
            }

            public final void onActivityCreated(Activity activity, Bundle bundle) {
                if (cp.m2258(activity, list)) {
                    f1431 = (f1429 + 79) % 128;
                    m2423(m2420(new int[]{-80973140, 1688681073, -1937569007, -872291963, -1846443418, 1087948643, -1483697725, 1982416431, -2048370945, -1804537592}, KeyEvent.keyCodeFromString("") + 17).intern(), activity, bundle);
                    f1429 = (f1431 + 29) % 128;
                }
                int i = f1431 + 91;
                f1429 = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }

            public final void onActivityDestroyed(Activity activity) {
                int i = f1429 + 63;
                f1431 = i % 128;
                if (i % 2 == 0) {
                    if (cp.m2258(activity, list)) {
                        m2425(m2419(4 - Color.blue(0), 19 - (ViewConfiguration.getWindowTouchSlop() >> 8), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 253, "￺￘\u0005\u0006￻￼\u0010\u0006\t\u000b\n￼ￛ\u0010\u000b\u0000\r\u0000\u000b", true).intern(), activity);
                    }
                    int i2 = f1431 + 35;
                    f1429 = i2 % 128;
                    if (i2 % 2 == 0) {
                        throw null;
                    }
                    return;
                }
                cp.m2258(activity, list);
                throw null;
            }

            public final void onActivityPaused(Activity activity) {
                if (!(!cp.m2258(activity, list))) {
                    int i = f1431 + 51;
                    f1429 = i % 128;
                    m2425((i % 2 == 0 ? m2419(84 >>> (ViewConfiguration.getScrollDefaultDelay() << 105), 88 >>> ExpandableListView.getPackedPositionGroup(0), 4141 % TextUtils.indexOf("", "", 1, 0), "￙￻\f\u0001\u000e\u0001\f\u0011￨￹\r\u000b�￼\u0007\u0006", true) : m2419(14 - (ViewConfiguration.getScrollDefaultDelay() >> 16), ExpandableListView.getPackedPositionGroup(0) + 16, TextUtils.indexOf("", "", 0, 0) + 252, "￙￻\f\u0001\u000e\u0001\f\u0011￨￹\r\u000b�￼\u0007\u0006", false)).intern(), activity);
                    f1429 = (f1431 + 89) % 128;
                }
            }

            public final void onActivityResumed(Activity activity) {
                int i = f1429 + 35;
                f1431 = i % 128;
                if (i % 2 != 0) {
                    cp.m2258(activity, list);
                    throw null;
                } else if (cp.m2258(activity, list)) {
                    f1431 = (f1429 + 17) % 128;
                    m2425(m2420(new int[]{-80973140, 1688681073, -1937569007, -872291963, -2096761198, 74634952, 904198289, -248309523, -2048370945, -1804537592}, MotionEvent.axisFromString("") + 18).intern(), activity);
                    f1429 = (f1431 + 75) % 128;
                }
            }

            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                int i = f1431 + 117;
                f1429 = i % 128;
                if (i % 2 != 0) {
                    if (cp.m2258(activity, list)) {
                        m2423(m2419(5 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), 27 - TextUtils.getOffsetAfter("", 0), 250 - TextUtils.lastIndexOf("", '0'), "￼ￚ\u0007\b￾\r￺\r￬￾￼\u0007￺\r\f\u0007￢￾\u000f￺￬\u0012\r\u0002\u000f\u0002\r", true).intern(), activity, bundle);
                        f1431 = (f1429 + 67) % 128;
                    }
                    f1431 = (f1429 + 107) % 128;
                    return;
                }
                cp.m2258(activity, list);
                throw null;
            }

            public final void onActivityStarted(Activity activity) {
                int i = f1429 + 69;
                f1431 = i % 128;
                if (i % 2 == 0) {
                    if (cp.m2258(activity, list)) {
                        m2425(m2419(7 - (ViewConfiguration.getJumpTapTimeout() >> 16), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 17, TextUtils.getTrimmedLength("") + 253, "￪\u000b￸\t\u000b￼￻\u0006\u0005￘￺\u000b\u0000\r\u0000\u000b\u0010", false).intern(), activity);
                    }
                    f1431 = (f1429 + 67) % 128;
                    return;
                }
                cp.m2258(activity, list);
                throw null;
            }

            public final void onActivityStopped(Activity activity) {
                f1429 = (f1431 + 101) % 128;
                if (!(!cp.m2258(activity, list))) {
                    m2425(m2419(Color.red(0) + 11, 17 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 301 - AndroidCharacter.getMirror('0'), "\r\u0000\u000b\u0010￪\u000b\u0006\u0007\u0007￼￻\u0006\u0005￘￺\u000b\u0000", false).intern(), activity);
                }
                int i = f1429 + 117;
                f1431 = i % 128;
                if (i % 2 != 0) {
                    int i2 = 80 / 0;
                }
            }

            /* renamed from: ﻛ  reason: contains not printable characters */
            public final void m2426(Activity activity) {
                f1431 = (f1429 + 55) % 128;
                m2425(m2420(new int[]{-963949411, -1879449177, -627434334, -990181936, -753425393, 1587301696, -1303884069, 1501950017, 1135526252, -73105071, -897612722, -959070606, -2048370945, -1804537592}, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 25).intern(), activity);
                int i = f1429 + 115;
                f1431 = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            public final void m2427(Activity activity) {
                f1431 = (f1429 + 115) % 128;
                m2425(m2420(new int[]{-963949411, -1879449177, -28197108, 821160712, 816740549, 1982705414, 736819955, -1229756157, -897612722, -959070606, -2048370945, -1804537592}, 20 - ((byte) KeyEvent.getModifierMetaStateMask())).intern(), activity);
                f1429 = (f1431 + 29) % 128;
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            private void m2423(String str, Activity activity, Bundle bundle) {
                List asList;
                int i = f1431 + 15;
                f1429 = i % 128;
                if (i % 2 == 0) {
                    Object[] objArr = new Object[3];
                    objArr[1] = activity;
                    objArr[0] = bundle;
                    asList = Arrays.asList(objArr);
                } else {
                    asList = Arrays.asList(new Object[]{activity, bundle});
                }
                m2421(str, (List<Object>) asList);
                int i2 = f1431 + 91;
                f1429 = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 81 / 0;
                }
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            private void m2425(String str, Activity activity) {
                f1429 = (f1431 + 25) % 128;
                m2421(str, (List<Object>) Collections.singletonList(activity));
                int i = f1431 + 89;
                f1429 = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }

            /* renamed from: ﻐ  reason: contains not printable characters */
            private void m2422(String str, boolean z, List<Object> list) {
                cp.m2254(cp.this, C5436HISPj7KHQ7.cWbN6pumKk(new StringBuilder(), m2420(new int[]{674088814, 577980149, -55334248, 803399389, 565380066, -966354421, 982537540, -890297457, 279687512, -794981157}, (Process.myPid() >> 22) + 18), str), z, false, list);
                f1431 = (f1429 + 41) % 128;
            }

            /* renamed from: ﻐ  reason: contains not printable characters */
            private static String m2420(int[] iArr, int i) {
                String str;
                synchronized (d.f1608) {
                    try {
                        char[] cArr = new char[4];
                        char[] cArr2 = new char[(iArr.length << 1)];
                        int[] iArr2 = (int[]) f1432.clone();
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

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
            /* JADX WARNING: Failed to insert additional move for type inference */
            /* JADX WARNING: Multi-variable type inference failed */
            /* renamed from: ﻐ  reason: contains not printable characters */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String m2419(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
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
                    int r5 = f1430     // Catch:{ all -> 0x002f }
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
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cp.AnonymousClass9.m2419(int, int, int, java.lang.String, boolean):java.lang.String");
            }
        };
        f1347 = (f1346 + 31) % 128;
        return r0;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private u m2282(final u uVar, final u uVar2) {
        int i = f1347 + 95;
        f1346 = i % 128;
        if (i % 2 == 0) {
            if (uVar == null) {
                uVar = new u();
                f1346 = (f1347 + 39) % 128;
            }
            if (uVar2 == null) {
                uVar2 = new u();
            }
            AnonymousClass14 r0 = new u() {
                /* renamed from: ﻐ  reason: contains not printable characters */
                public final void m2366(JSONObject jSONObject, WebView webView, View view) {
                    uVar2.m4102(jSONObject, webView, view);
                    s.m4065(new it(jSONObject, webView, view) {

                        /* renamed from: ﻐ  reason: contains not printable characters */
                        private /* synthetic */ JSONObject f1460;

                        /* renamed from: ｋ  reason: contains not printable characters */
                        private /* synthetic */ Object f1461;

                        /* renamed from: ﾒ  reason: contains not printable characters */
                        private /* synthetic */ Object f1463;

                        {
                            this.f1460 = r2;
                            this.f1463 = r3;
                            this.f1461 = r4;
                        }

                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m2434() {
                            p.this.m3978(this.f1460, this.f1463, this.f1461);
                        }
                    });
                }

                /* renamed from: ﻛ  reason: contains not printable characters */
                public final void m2362(JSONObject jSONObject, WebView webView, View view) {
                    uVar2.m4098(jSONObject, webView, view);
                    s.m4065(new it(jSONObject, webView, view) {

                        /* renamed from: ﻛ  reason: contains not printable characters */
                        private /* synthetic */ Object f1456;

                        /* renamed from: ｋ  reason: contains not printable characters */
                        private /* synthetic */ JSONObject f1457;

                        /* renamed from: ﾇ  reason: contains not printable characters */
                        private /* synthetic */ Object f1458;

                        {
                            this.f1457 = r2;
                            this.f1458 = r3;
                            this.f1456 = r4;
                        }

                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m2433() {
                            p.this.m3976(this.f1457, this.f1458, this.f1456);
                        }
                    });
                }

                /* renamed from: ｋ  reason: contains not printable characters */
                public final void m2370(JSONObject jSONObject, WebView webView, View view) {
                    uVar2.m4106(jSONObject, webView, view);
                    s.m4065(new it(jSONObject, webView, view) {

                        /* renamed from: ﻐ  reason: contains not printable characters */
                        private /* synthetic */ Object f1464;

                        /* renamed from: ｋ  reason: contains not printable characters */
                        private /* synthetic */ JSONObject f1465;

                        /* renamed from: ﾇ  reason: contains not printable characters */
                        private /* synthetic */ Object f1466;

                        {
                            this.f1465 = r2;
                            this.f1464 = r3;
                            this.f1466 = r4;
                        }

                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m2435() {
                            p.this.m3980(this.f1465, this.f1464, this.f1466);
                        }
                    });
                }

                /* renamed from: ﾇ  reason: contains not printable characters */
                public final void m2360(JSONObject jSONObject, WebView webView, View view) {
                    uVar2.m4096(jSONObject, webView, view);
                    s.m4065(new it(jSONObject, webView, view) {

                        /* renamed from: ﻐ  reason: contains not printable characters */
                        private /* synthetic */ JSONObject f1438;

                        /* renamed from: ﾇ  reason: contains not printable characters */
                        private /* synthetic */ Object f1440;

                        /* renamed from: ﾒ  reason: contains not printable characters */
                        private /* synthetic */ Object f1441;

                        {
                            this.f1438 = r2;
                            this.f1441 = r3;
                            this.f1440 = r4;
                        }

                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m2429() {
                            p.this.m3975(this.f1438, this.f1441, this.f1440);
                        }
                    });
                }

                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m2357(JSONObject jSONObject, WebView webView, View view) {
                    uVar2.m4093(jSONObject, webView, view);
                    s.m4065(new it(jSONObject, webView, view) {

                        /* renamed from: ﻐ  reason: contains not printable characters */
                        private /* synthetic */ Object f1442;

                        /* renamed from: ﻛ  reason: contains not printable characters */
                        private /* synthetic */ Object f1443;

                        /* renamed from: ﾇ  reason: contains not printable characters */
                        private /* synthetic */ JSONObject f1444;

                        {
                            this.f1444 = r2;
                            this.f1443 = r3;
                            this.f1442 = r4;
                        }

                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m2430() {
                            p.this.m3974(this.f1444, this.f1443, this.f1442);
                        }
                    });
                }

                /* renamed from: ﻛ  reason: contains not printable characters */
                public final void m2363(JSONObject jSONObject, WebView webView, Object obj, View view) {
                    uVar2.m4099(jSONObject, webView, obj, view);
                    s.m4065(new it(jSONObject, webView, obj, view) {

                        /* renamed from: ﻐ  reason: contains not printable characters */
                        private /* synthetic */ Object f1451;

                        /* renamed from: ﻛ  reason: contains not printable characters */
                        private /* synthetic */ Object f1452;

                        /* renamed from: ｋ  reason: contains not printable characters */
                        private /* synthetic */ Object f1453;

                        /* renamed from: ﾇ  reason: contains not printable characters */
                        private /* synthetic */ JSONObject f1454;

                        {
                            this.f1454 = r2;
                            this.f1451 = r3;
                            this.f1453 = r4;
                            this.f1452 = r5;
                        }

                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m2432() {
                            p.this.m3977(this.f1454, this.f1451, this.f1453, this.f1452);
                        }
                    });
                }

                /* renamed from: ﾇ  reason: contains not printable characters */
                public final void m2367(JSONObject jSONObject, WebView webView, Object obj, View view) {
                    uVar2.m4103(jSONObject, webView, obj, view);
                    s.m4065(new it(jSONObject, webView, obj, view) {

                        /* renamed from: ﻐ  reason: contains not printable characters */
                        private /* synthetic */ JSONObject f1468;

                        /* renamed from: ｋ  reason: contains not printable characters */
                        private /* synthetic */ Object f1470;

                        /* renamed from: ﾇ  reason: contains not printable characters */
                        private /* synthetic */ Object f1471;

                        /* renamed from: ﾒ  reason: contains not printable characters */
                        private /* synthetic */ Object f1472;

                        {
                            this.f1468 = r2;
                            this.f1471 = r3;
                            this.f1472 = r4;
                            this.f1470 = r5;
                        }

                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m2436() {
                            p.this.m3979(this.f1468, this.f1471, this.f1472, this.f1470);
                        }
                    });
                }

                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m2371(JSONObject jSONObject, WebView webView, Object obj, View view) {
                    uVar2.m4107(jSONObject, webView, obj, view);
                    s.m4065(new it(jSONObject, webView, obj, view) {

                        /* renamed from: ﻐ  reason: contains not printable characters */
                        private /* synthetic */ Object f1446;

                        /* renamed from: ﻛ  reason: contains not printable characters */
                        private /* synthetic */ Object f1447;

                        /* renamed from: ｋ  reason: contains not printable characters */
                        private /* synthetic */ Object f1448;

                        /* renamed from: ﾒ  reason: contains not printable characters */
                        private /* synthetic */ JSONObject f1450;

                        {
                            this.f1450 = r2;
                            this.f1447 = r3;
                            this.f1448 = r4;
                            this.f1446 = r5;
                        }

                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m2431() {
                            p.this.m3981(this.f1450, this.f1447, this.f1448, this.f1446);
                        }
                    });
                }
            };
            f1346 = (f1347 + 59) % 128;
            return r0;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static boolean m2266(Activity activity, List<String> list) {
        int i = f1347 + 15;
        f1346 = i % 128;
        if (i % 2 != 0) {
            list.isEmpty();
            throw null;
        } else if (list.isEmpty() || list.contains(activity.getClass().getName())) {
            f1346 = (f1347 + 91) % 128;
            return true;
        } else {
            int i2 = f1346 + 19;
            f1347 = i2 % 128;
            if (i2 % 2 != 0) {
                return false;
            }
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private JSONObject m2262(Activity activity, Bundle bundle) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ik.f2493, m2293().m2228());
            jSONObject.put(ik.f2448, m2293().m2223());
            jSONObject.put(ik.f2446, m2293().m2221());
            jSONObject.put(m2283("둫麗榾鲣޿砈ꘌ฿", 7 - (ViewConfiguration.getTouchSlop() >> 8)).intern(), activity.getClass().getName());
            if (bundle != null) {
                int i = f1346 + 69;
                f1347 = i % 128;
                jSONObject.put((i % 2 == 0 ? m2276("嬳孒쎌檺泵ཊ遏㸧婂࿞", Color.green(0)) : m2276("嬳孒쎌檺泵ཊ遏㸧婂࿞", Color.green(0))).intern(), true);
            }
        } catch (JSONException unused) {
            n.m3961(m2276("ႀგ鶃䤄紕꼤Ⳮ?怬秉ḿ蛜唸닣匷燽ื追萹", KeyEvent.getMaxKeyCode() >> 16).intern(), m2283("䷎ᚮ駎夫䠫ꂈ먲珳뭺嬹๓僭䁓麌쇎?ᔕ겗䂖忌쥉勃㦰ꀄ?", 30 - KeyEvent.keyCodeFromString("")).intern());
        }
        return jSONObject;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2283(java.lang.String r12, int r13) {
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
            char r11 = f1350     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = f1348     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x005b }
            r3[r5] = r7     // Catch:{ all -> 0x005b }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = f1349     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = f1352     // Catch:{ all -> 0x005b }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cp.m2283(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private t m2275(final boolean z) {
        AnonymousClass15 r0 = new t() {

            /* renamed from: ﮐ  reason: contains not printable characters */
            private static boolean f1386 = true;

            /* renamed from: ﱟ  reason: contains not printable characters */
            private static int f1387 = 1;

            /* renamed from: ﱡ  reason: contains not printable characters */
            private static int f1388 = 0;

            /* renamed from: ﻐ  reason: contains not printable characters */
            private static int f1389 = 132;

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static boolean f1390 = true;

            /* renamed from: ﾒ  reason: contains not printable characters */
            private static char[] f1391 = {229, 232, 200, 237, 247, 244, 240, 253, 233, 201, 252, 248, 246, 199, 231, 239, 202, 243, 241, 206, 250, 251, 197, 236, 230, 242, 249, 218, 208, 178};

            /* renamed from: ﻐ  reason: contains not printable characters */
            public final /* synthetic */ void m2375(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f1387 + 27;
                f1388 = i % 128;
                int i2 = i % 2;
                m2382(jSONObject, (View) obj, (Activity) obj2);
                if (i2 != 0) {
                    int i3 = 0 / 0;
                }
                int i4 = f1388 + 27;
                f1387 = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }

            /* renamed from: ﻛ  reason: contains not printable characters */
            public final /* synthetic */ void m2377(JSONObject jSONObject, Object obj, Object obj2) {
                f1387 = (f1388 + 101) % 128;
                m2378(jSONObject, (View) obj, (Activity) obj2);
                f1388 = (f1387 + 65) % 128;
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            public final /* synthetic */ void m2380(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f1387 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
                f1388 = i % 128;
                int i2 = i % 2;
                m2376(jSONObject, (View) obj, (Activity) obj2);
                if (i2 != 0) {
                    int i3 = 12 / 0;
                }
                int i4 = f1387 + 27;
                f1388 = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 14 / 0;
                }
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final /* synthetic */ void m2384(JSONObject jSONObject, Object obj, Object obj2) {
                f1387 = (f1388 + 99) % 128;
                m2386(jSONObject, (View) obj, (Activity) obj2);
                f1388 = (f1387 + 57) % 128;
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final /* synthetic */ void m2388(JSONObject jSONObject, Object obj, Object obj2) {
                f1387 = (f1388 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
                m2374(jSONObject, (View) obj, (Activity) obj2);
                int i = f1388 + 77;
                f1387 = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }

            /* renamed from: ﻐ  reason: contains not printable characters */
            public final void m2374(JSONObject jSONObject, View view, Activity activity) {
                int i = f1388 + 57;
                f1387 = i % 128;
                int i2 = i % 2;
                long globalActionKeyTimeout = ViewConfiguration.getGlobalActionKeyTimeout();
                m2373((i2 == 0 ? m2372((String) null, (int[]) null, 97 % (globalActionKeyTimeout > 0 ? 1 : (globalActionKeyTimeout == 0 ? 0 : -1)), "") : m2372((String) null, (int[]) null, (globalActionKeyTimeout > 0 ? 1 : (globalActionKeyTimeout == 0 ? 0 : -1)) + 126, "")).intern(), jSONObject, view, (Object) null, activity);
                f1387 = (f1388 + 47) % 128;
            }

            /* renamed from: ﻛ  reason: contains not printable characters */
            public final void m2376(JSONObject jSONObject, View view, Activity activity) {
                f1387 = (f1388 + 27) % 128;
                m2373(m2372((String) null, (int[]) null, 127 - KeyEvent.keyCodeFromString(""), "").intern(), jSONObject, view, (Object) null, activity);
                int i = f1388 + 85;
                f1387 = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m2381(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                f1388 = (f1387 + 91) % 128;
                m2379(jSONObject, (View) obj, obj2, (Activity) obj3);
                int i = f1387 + 111;
                f1388 = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m2385(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                int i = f1387 + 113;
                f1388 = i % 128;
                int i2 = i % 2;
                m2383(jSONObject, (View) obj, obj2, (Activity) obj3);
                if (i2 == 0) {
                    f1387 = (f1388 + 95) % 128;
                    return;
                }
                throw null;
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m2389(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                int i = f1387 + 25;
                f1388 = i % 128;
                int i2 = i % 2;
                m2387(jSONObject, (View) obj, obj2, (Activity) obj3);
                if (i2 != 0) {
                    int i3 = 66 / 0;
                }
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            public final void m2379(JSONObject jSONObject, View view, Object obj, Activity activity) {
                f1388 = (f1387 + 23) % 128;
                m2373(m2372((String) null, (int[]) null, Process.getGidForName("") + 128, "").intern(), jSONObject, view, obj, activity);
                f1388 = (f1387 + 29) % 128;
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final void m2382(JSONObject jSONObject, View view, Activity activity) {
                f1387 = (f1388 + 35) % 128;
                m2373(m2372((String) null, (int[]) null, 126 - ImageFormat.getBitsPerPixel(0), "").intern(), jSONObject, view, (Object) null, activity);
                f1388 = (f1387 + 115) % 128;
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m2387(JSONObject jSONObject, View view, Object obj, Activity activity) {
                f1388 = (f1387 + 87) % 128;
                m2373(m2372((String) null, (int[]) null, TextUtils.indexOf("", "", 0) + 127, "").intern(), jSONObject, view, obj, activity);
                f1387 = (f1388 + 45) % 128;
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            public final void m2378(JSONObject jSONObject, View view, Activity activity) {
                f1387 = (f1388 + 57) % 128;
                m2373(m2372((String) null, (int[]) null, View.MeasureSpec.getSize(0) + 127, "").intern(), jSONObject, view, (Object) null, activity);
                f1388 = (f1387 + 45) % 128;
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final void m2383(JSONObject jSONObject, View view, Object obj, Activity activity) {
                f1387 = (f1388 + 101) % 128;
                m2373(m2372((String) null, (int[]) null, 128 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), "").intern(), jSONObject, view, obj, activity);
                int i = f1388 + 87;
                f1387 = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m2386(JSONObject jSONObject, View view, Activity activity) {
                int i = f1388 + 97;
                f1387 = i % 128;
                m2373(m2372((String) null, (int[]) null, i % 2 == 0 ? (ViewConfiguration.getTapTimeout() >> 41) + 15 : 127 - (ViewConfiguration.getTapTimeout() >> 16), "").intern(), jSONObject, view, (Object) null, activity);
                f1388 = (f1387 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            private void m2373(String str, JSONObject jSONObject, View view, Object obj, Activity activity) {
                cp.m2254(cp.this, C5436HISPj7KHQ7.cWbN6pumKk(new StringBuilder(), m2372((String) null, (int[]) null, 127 - Gravity.getAbsoluteGravity(0, 0), ""), str), z, false, Arrays.asList(new Object[]{jSONObject, view, obj, activity}));
                f1387 = (f1388 + 81) % 128;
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
            /* renamed from: ﾒ  reason: contains not printable characters */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String m2372(java.lang.String r5, int[] r6, int r7, java.lang.String r8) {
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
                    char[] r1 = f1391     // Catch:{ all -> 0x0042 }
                    int r2 = f1389     // Catch:{ all -> 0x0042 }
                    boolean r3 = f1386     // Catch:{ all -> 0x0042 }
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
                    boolean r8 = f1390     // Catch:{ all -> 0x0042 }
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
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cp.AnonymousClass15.m2372(java.lang.String, int[], int, java.lang.String):java.lang.String");
            }
        };
        f1347 = (f1346 + 41) % 128;
        return r0;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m2300(String str, JSONObject jSONObject) {
        f1347 = (f1346 + 89) % 128;
        if (!(!str.equals(m2276("퐓푲쾿鞁윹ﴙ弛ὲ㈆Ᵹꐛ䉢ܔ汰", '0' - AndroidCharacter.getMirror('0')).intern()))) {
            int i = f1347 + 67;
            f1346 = i % 128;
            if (i % 2 == 0) {
                this.f1354.m2217().m937(jSONObject);
            } else {
                this.f1354.m2217().m937(jSONObject);
                throw null;
            }
        } else if (str.equals(m2283("吷厩쐎쯋㪓쁚跹넋?ॄ", (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 10).intern())) {
            f1347 = (f1346 + 65) % 128;
            this.f1354.m2217().m943(jSONObject);
        }
        JSONObject r0 = kc.m3870(m2264(jSONObject));
        if (str.equals(ik.f2453)) {
            f1347 = (f1346 + 19) % 128;
            this.f1354.m2217().m939(r0);
        } else if (!(!str.equals(ik.f2452))) {
            this.f1354.m2217().m936(r0);
            int i2 = f1346 + 117;
            f1347 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 95 / 0;
            }
        } else if (!(!str.equals(ik.f2457))) {
            int i4 = f1346 + 21;
            f1347 = i4 % 128;
            if (i4 % 2 != 0) {
                this.f1354.m2217().m945(r0);
            } else {
                this.f1354.m2217().m945(r0);
                throw null;
            }
        } else if (str.equals(ik.f2458)) {
            this.f1354.m2217().m933(r0);
        } else if (str.equals(ik.f2455)) {
            this.f1354.m2217().m934(r0);
        } else if (str.equals(ik.f2451)) {
            f1347 = (f1346 + 111) % 128;
            this.f1354.m2217().m935(r0);
        } else if (str.equals(ik.f2454)) {
            this.f1354.m2217().m932(r0);
        } else {
            this.f1354.m2217().m942(str, jSONObject);
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m2296(String str, List<Object> list) {
        m2271(C5436HISPj7KHQ7.cWbN6pumKk(new StringBuilder(), m2283("䘻뢭᝺⾼駃깿Ꝫ鉤졲窫聴ꯨ誖?룻腖", 17 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1))), str), list);
        f1346 = (f1347 + 87) % 128;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private String m2253(String str) {
        Class cls;
        int i = f1347 + 47;
        f1346 = i % 128;
        if (i % 2 == 0 ? (cls = m2295().m1015(kd.m3885(str, m2276("鿻鿕磥ኇא䩄睯鷷咀蕜", TextUtils.lastIndexOf("", '0', 0) + 1).intern()))) == null : (cls = m2295().m1015(kd.m3885(str, m2276("鿻鿕磥ኇא䩄睯鷷咀蕜", 0 - TextUtils.lastIndexOf("", 17, 1)).intern()))) == null) {
            f1347 = (f1346 + 69) % 128;
            return null;
        }
        String name = cls.getName();
        f1347 = (f1346 + 17) % 128;
        return name;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private u m2267(final boolean z) {
        AnonymousClass13 r0 = new u() {

            /* renamed from: ﱟ  reason: contains not printable characters */
            private static int f1377 = 1;

            /* renamed from: ｋ  reason: contains not printable characters */
            private static long f1378 = 1020903997458632783L;

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static char[] f1379 = {39316, 51678, 14639, 26993, 55482, 2062, 30787, 43965, 7156, 19287, 47751, 50622, 38388, 25861, 13659, 33936, 21540, 9321, 63383, 18398, 6013, 59053, 46847, 1555, 53672, 41471, 28959, 59994, 47632, 19174, 6842, 43886, 31699, 2954, 55415, 26663, 'a', 20523, 41181, 61569, 16725, 37352, 57777, 12876, 33308, 53889, 9060, 29450, 50137, 5193, 25633, 61976, 41554, 21156, 760, 45866, 25473, 5062, 49204, 'v', 20518, 41211, 61594, 16765, 37375, 57774, 12872, 33307, 53935, 9075, 29441, 'w', 20522, 41212, 61614, 16724, 37369, 57781, 12868, 33309, 53892, 9082, 29452, 50129, 5229, 25638, 46308, 1158, 21850, 42464, 62889, 43440, 63977, 2366, 22858, 59520, 14389, 18508, 39820, 11214, 31610, 35505, 'W', 20518, 41200, 61577, 16723, 37372, 57755, 12877, 33332, 53934, 9061, 29457, 50129, 5229, 25655, 46291, 1246};

            /* renamed from: ﾒ  reason: contains not printable characters */
            private static int f1380;

            /* renamed from: ﻐ  reason: contains not printable characters */
            public final /* synthetic */ void m2341(JSONObject jSONObject, Object obj, Object obj2) {
                f1380 = (f1377 + 19) % 128;
                m2352(jSONObject, (WebView) obj, (View) obj2);
                f1377 = (f1380 + 107) % 128;
            }

            /* renamed from: ﻛ  reason: contains not printable characters */
            public final /* synthetic */ void m2344(JSONObject jSONObject, Object obj, Object obj2) {
                f1380 = (f1377 + 25) % 128;
                m2348(jSONObject, (WebView) obj, (View) obj2);
                int i = f1380 + 59;
                f1377 = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            public final /* synthetic */ void m2346(JSONObject jSONObject, Object obj, Object obj2) {
                f1380 = (f1377 + 25) % 128;
                m2342(jSONObject, (WebView) obj, (View) obj2);
                f1380 = (f1377 + 37) % 128;
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final /* synthetic */ void m2350(JSONObject jSONObject, Object obj, Object obj2) {
                int i = f1380 + 91;
                f1377 = i % 128;
                int i2 = i % 2;
                m2340(jSONObject, (WebView) obj, (View) obj2);
                if (i2 != 0) {
                    int i3 = f1377 + 57;
                    f1380 = i3 % 128;
                    if (i3 % 2 != 0) {
                        int i4 = 72 / 0;
                        return;
                    }
                    return;
                }
                throw null;
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final /* synthetic */ void m2354(JSONObject jSONObject, Object obj, Object obj2) {
                f1380 = (f1377 + 23) % 128;
                m2345(jSONObject, (WebView) obj, (View) obj2);
                int i = f1377 + 87;
                f1380 = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            }

            /* renamed from: ﻐ  reason: contains not printable characters */
            public final void m2340(JSONObject jSONObject, WebView webView, View view) {
                int i = f1377 + 85;
                f1380 = i % 128;
                m2338((i % 2 != 0 ? m2339(MotionEvent.axisFromString("") + 119, 116 / (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), (char) (43475 >>> (PointF.length(1.0f, 0.0f) > 2.0f ? 1 : (PointF.length(1.0f, 0.0f) == 2.0f ? 0 : -1)))) : m2339(10 - MotionEvent.axisFromString(""), 92 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 43475))).intern(), jSONObject, webView, (Object) null, view);
                f1377 = (f1380 + 119) % 128;
            }

            /* renamed from: ﻛ  reason: contains not printable characters */
            public final void m2342(JSONObject jSONObject, WebView webView, View view) {
                f1380 = (f1377 + 67) % 128;
                m2338(m2339(11 - ((Process.getThreadPriority(0) + 20) >> 6), KeyEvent.normalizeMetaState(0), (char) (((Process.getThreadPriority(0) + 20) >> 6) + 39413)).intern(), jSONObject, webView, (Object) null, view);
                int i = f1380 + 57;
                f1377 = i % 128;
                if (i % 2 == 0) {
                    int i2 = 3 / 0;
                }
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            public final /* synthetic */ void m2347(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                int i = f1377 + 57;
                f1380 = i % 128;
                int i2 = i % 2;
                m2343(jSONObject, (WebView) obj, obj2, (View) obj3);
                if (i2 != 0) {
                    int i3 = 47 / 0;
                }
                f1377 = (f1380 + 55) % 128;
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m2351(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                int i = f1377 + 85;
                f1380 = i % 128;
                int i2 = i % 2;
                m2349(jSONObject, (WebView) obj, obj2, (View) obj3);
                if (i2 == 0) {
                    f1377 = (f1380 + 67) % 128;
                    return;
                }
                throw null;
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m2355(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                f1377 = (f1380 + 49) % 128;
                m2353(jSONObject, (WebView) obj, obj2, (View) obj3);
                f1380 = (f1377 + 81) % 128;
            }

            /* renamed from: ﻐ  reason: contains not printable characters */
            private void m2338(String str, JSONObject jSONObject, WebView webView, Object obj, View view) {
                cp.m2254(cp.this, C5436HISPj7KHQ7.cWbN6pumKk(new StringBuilder(), m2339(16 - TextUtils.indexOf("", '0'), 102 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1))), str), z, false, Arrays.asList(new Object[]{jSONObject, webView, obj, view}));
                f1380 = (f1377 + 45) % 128;
            }

            /* renamed from: ﻛ  reason: contains not printable characters */
            public final void m2343(JSONObject jSONObject, WebView webView, Object obj, View view) {
                int minimumFlingVelocity;
                int keyCodeFromString;
                char fadingEdgeLength;
                int i = f1380 + 3;
                f1377 = i % 128;
                if (i % 2 == 0) {
                    minimumFlingVelocity = ViewConfiguration.getMinimumFlingVelocity() * 330;
                    keyCodeFromString = 90 >>> KeyEvent.keyCodeFromString("");
                    fadingEdgeLength = (char) (59963 / (ViewConfiguration.getFadingEdgeLength() + PlaybackException.ERROR_CODE_SKIP_LIMIT_REACHED));
                } else {
                    minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 9;
                    keyCodeFromString = 27 - KeyEvent.keyCodeFromString("");
                    fadingEdgeLength = (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 59963);
                }
                m2338(m2339(minimumFlingVelocity, keyCodeFromString, fadingEdgeLength).intern(), jSONObject, webView, obj, view);
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            public final void m2345(JSONObject jSONObject, WebView webView, View view) {
                f1377 = (f1380 + 35) % 128;
                m2338(m2339(Color.blue(0) + 12, (Process.myTid() >> 22) + 59, (char) ExpandableListView.getPackedPositionType(0)).intern(), jSONObject, webView, (Object) null, view);
                int i = f1380 + 75;
                f1377 = i % 128;
                if (i % 2 == 0) {
                    int i2 = 82 / 0;
                }
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final void m2348(JSONObject jSONObject, WebView webView, View view) {
                f1380 = (f1377 + 97) % 128;
                m2338(m2339(8 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 51 - View.MeasureSpec.getSize(0), (char) (View.resolveSizeAndState(0, 0, 0) + 62073)).intern(), jSONObject, webView, (Object) null, view);
                int i = f1380 + 27;
                f1377 = i % 128;
                if (i % 2 == 0) {
                    int i2 = 80 / 0;
                }
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m2352(JSONObject jSONObject, WebView webView, View view) {
                f1380 = (f1377 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
                m2338(m2339(16 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 12 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), (char) (50655 - (KeyEvent.getMaxKeyCode() >> 16))).intern(), jSONObject, webView, (Object) null, view);
                f1377 = (f1380 + 103) % 128;
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final void m2349(JSONObject jSONObject, WebView webView, Object obj, View view) {
                int i = f1377 + 101;
                f1380 = i % 128;
                m2338((i % 2 != 0 ? m2339(51 / KeyEvent.getDeadChar(1, 1), 84 >>> TextUtils.indexOf("", "", 1), (char) TextUtils.indexOf("", "", 0, 1)) : m2339(KeyEvent.getDeadChar(0, 0) + 20, 71 - TextUtils.indexOf("", "", 0), (char) TextUtils.indexOf("", "", 0, 0))).intern(), jSONObject, webView, obj, view);
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m2353(JSONObject jSONObject, WebView webView, Object obj, View view) {
                f1377 = (f1380 + 17) % 128;
                m2338(m2339(15 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (ViewConfiguration.getLongPressTimeout() >> 16) + 36, (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern(), jSONObject, webView, obj, view);
                int i = f1377 + 77;
                f1380 = i % 128;
                if (i % 2 != 0) {
                    int i2 = 25 / 0;
                }
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static String m2339(int i, int i2, char c) {
                String str;
                synchronized (a.f90) {
                    try {
                        char[] cArr = new char[i];
                        a.f91 = 0;
                        while (true) {
                            int i3 = a.f91;
                            if (i3 < i) {
                                cArr[i3] = (char) ((int) ((((long) f1379[i2 + i3]) ^ (((long) i3) * f1378)) ^ ((long) c)));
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
        };
        int i = f1346 + 81;
        f1347 = i % 128;
        if (i % 2 != 0) {
            return r0;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private void m2271(final String str, final List<Object> list) {
        s.m4065(new io() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m2410() {
                cp.m2254(cp.this, str, false, false, list);
            }
        });
        s.m4070(new io() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m2303() {
                cp.m2254(cp.this, str, true, false, list);
            }
        });
        m2256((io) new io() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m2416() {
                cp.m2254(cp.this, str, false, true, list);
            }
        }, true);
        f1346 = (f1347 + 7) % 128;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private l m2251(final l lVar, final l lVar2) {
        f1347 = (f1346 + 63) % 128;
        if (lVar == null) {
            lVar = new l();
            f1346 = (f1347 + 51) % 128;
        }
        if (lVar2 == null) {
            lVar2 = new l();
        }
        return new l() {
            /* renamed from: ﻐ  reason: contains not printable characters */
            public final void m2332(JSONObject jSONObject, WebView webView, Activity activity) {
                lVar2.m3945(jSONObject, webView, activity);
                s.m4065(new it(jSONObject, webView, activity) {

                    /* renamed from: ﻐ  reason: contains not printable characters */
                    private /* synthetic */ JSONObject f1460;

                    /* renamed from: ｋ  reason: contains not printable characters */
                    private /* synthetic */ Object f1461;

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    private /* synthetic */ Object f1463;

                    {
                        this.f1460 = r2;
                        this.f1463 = r3;
                        this.f1461 = r4;
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2434() {
                        p.this.m3978(this.f1460, this.f1463, this.f1461);
                    }
                });
            }

            /* renamed from: ﻛ  reason: contains not printable characters */
            public final void m2328(JSONObject jSONObject, WebView webView, Activity activity) {
                lVar2.m3941(jSONObject, webView, activity);
                s.m4065(new it(jSONObject, webView, activity) {

                    /* renamed from: ﻛ  reason: contains not printable characters */
                    private /* synthetic */ Object f1456;

                    /* renamed from: ｋ  reason: contains not printable characters */
                    private /* synthetic */ JSONObject f1457;

                    /* renamed from: ﾇ  reason: contains not printable characters */
                    private /* synthetic */ Object f1458;

                    {
                        this.f1457 = r2;
                        this.f1458 = r3;
                        this.f1456 = r4;
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2433() {
                        p.this.m3976(this.f1457, this.f1458, this.f1456);
                    }
                });
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            public final void m2326(JSONObject jSONObject, WebView webView, Activity activity) {
                lVar2.m3939(jSONObject, webView, activity);
                s.m4065(new it(jSONObject, webView, activity) {

                    /* renamed from: ﻐ  reason: contains not printable characters */
                    private /* synthetic */ JSONObject f1438;

                    /* renamed from: ﾇ  reason: contains not printable characters */
                    private /* synthetic */ Object f1440;

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    private /* synthetic */ Object f1441;

                    {
                        this.f1438 = r2;
                        this.f1441 = r3;
                        this.f1440 = r4;
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2429() {
                        p.this.m3975(this.f1438, this.f1441, this.f1440);
                    }
                });
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final void m2323(JSONObject jSONObject, WebView webView, Activity activity) {
                lVar2.m3936(jSONObject, webView, activity);
                s.m4065(new it(jSONObject, webView, activity) {

                    /* renamed from: ﻐ  reason: contains not printable characters */
                    private /* synthetic */ Object f1442;

                    /* renamed from: ﻛ  reason: contains not printable characters */
                    private /* synthetic */ Object f1443;

                    /* renamed from: ﾇ  reason: contains not printable characters */
                    private /* synthetic */ JSONObject f1444;

                    {
                        this.f1444 = r2;
                        this.f1443 = r3;
                        this.f1442 = r4;
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2430() {
                        p.this.m3974(this.f1444, this.f1443, this.f1442);
                    }
                });
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m2336(JSONObject jSONObject, WebView webView, Activity activity) {
                lVar2.m3949(jSONObject, webView, activity);
                s.m4065(new it(jSONObject, webView, activity) {

                    /* renamed from: ﻐ  reason: contains not printable characters */
                    private /* synthetic */ Object f1464;

                    /* renamed from: ｋ  reason: contains not printable characters */
                    private /* synthetic */ JSONObject f1465;

                    /* renamed from: ﾇ  reason: contains not printable characters */
                    private /* synthetic */ Object f1466;

                    {
                        this.f1465 = r2;
                        this.f1464 = r3;
                        this.f1466 = r4;
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2435() {
                        p.this.m3980(this.f1465, this.f1464, this.f1466);
                    }
                });
            }

            /* renamed from: ﻛ  reason: contains not printable characters */
            public final void m2337(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                lVar2.m3950(jSONObject, webView, obj, activity);
                s.m4065(new it(jSONObject, webView, obj, activity) {

                    /* renamed from: ﻐ  reason: contains not printable characters */
                    private /* synthetic */ Object f1446;

                    /* renamed from: ﻛ  reason: contains not printable characters */
                    private /* synthetic */ Object f1447;

                    /* renamed from: ｋ  reason: contains not printable characters */
                    private /* synthetic */ Object f1448;

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    private /* synthetic */ JSONObject f1450;

                    {
                        this.f1450 = r2;
                        this.f1447 = r3;
                        this.f1448 = r4;
                        this.f1446 = r5;
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2431() {
                        p.this.m3981(this.f1450, this.f1447, this.f1448, this.f1446);
                    }
                });
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final void m2329(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                lVar2.m3942(jSONObject, webView, obj, activity);
                s.m4065(new it(jSONObject, webView, obj, activity) {

                    /* renamed from: ﻐ  reason: contains not printable characters */
                    private /* synthetic */ Object f1451;

                    /* renamed from: ﻛ  reason: contains not printable characters */
                    private /* synthetic */ Object f1452;

                    /* renamed from: ｋ  reason: contains not printable characters */
                    private /* synthetic */ Object f1453;

                    /* renamed from: ﾇ  reason: contains not printable characters */
                    private /* synthetic */ JSONObject f1454;

                    {
                        this.f1454 = r2;
                        this.f1451 = r3;
                        this.f1453 = r4;
                        this.f1452 = r5;
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2432() {
                        p.this.m3977(this.f1454, this.f1451, this.f1453, this.f1452);
                    }
                });
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m2333(JSONObject jSONObject, WebView webView, Object obj, Activity activity) {
                lVar2.m3946(jSONObject, webView, obj, activity);
                s.m4065(new it(jSONObject, webView, obj, activity) {

                    /* renamed from: ﻐ  reason: contains not printable characters */
                    private /* synthetic */ JSONObject f1468;

                    /* renamed from: ｋ  reason: contains not printable characters */
                    private /* synthetic */ Object f1470;

                    /* renamed from: ﾇ  reason: contains not printable characters */
                    private /* synthetic */ Object f1471;

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    private /* synthetic */ Object f1472;

                    {
                        this.f1468 = r2;
                        this.f1471 = r3;
                        this.f1472 = r4;
                        this.f1470 = r5;
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2436() {
                        p.this.m3979(this.f1468, this.f1471, this.f1472, this.f1470);
                    }
                });
            }
        };
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private void m2272(String str, boolean z, boolean z2, List<Object> list) {
        try {
            Cdo r1 = this.f1358.m3262(str);
            if (r1 != null) {
                dt r2 = this.f1358.m3260(r1.m2749());
                if (r2 == null) {
                    String r6 = m2291();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m2283("왫캸?অ譑똷儁즃㥆菱?ꀀ䱬뿊쥉?溳夫䠫", 21 - TextUtils.indexOf("", '0', 0)).intern());
                    sb.append(r1.m2749());
                    sb.append(m2283("틣৅湷쒢Ჟ믽ࣆ㰕熎杊", 9 - Process.getGidForName("")).intern());
                    cq.m2437(r6, sb.toString(), (Throwable) null);
                    f1347 = (f1346 + 103) % 128;
                } else if (z == r1.m2747() && z2 == r1.m2748()) {
                    f1346 = (f1347 + 29) % 128;
                    if (r.m4008().m4041()) {
                        cq.m2439(m2291(), str);
                    }
                    r2.m2832(this.f1362, this, list);
                }
            }
        } catch (Throwable th) {
            String r7 = m2291();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m2283("䷎ᚮ駎夫䠫䂾裏熎杊쒶誾僭䁓ꨚ䐆栵㴘簌櫵ٶ㹗", (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 20).intern());
            sb2.append(str);
            cq.m2437(r7, sb2.toString(), th);
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private t m2252(final t tVar, final t tVar2) {
        f1346 = (f1347 + 31) % 128;
        if (tVar == null) {
            tVar = new t();
        }
        if (tVar2 == null) {
            tVar2 = new t();
            f1347 = (f1346 + 37) % 128;
        }
        return new t() {
            /* renamed from: ﻐ  reason: contains not printable characters */
            public final void m2404(JSONObject jSONObject, View view, Activity activity) {
                tVar2.m4090(jSONObject, view, activity);
                s.m4065(new it(jSONObject, view, activity) {

                    /* renamed from: ﻐ  reason: contains not printable characters */
                    private /* synthetic */ Object f1464;

                    /* renamed from: ｋ  reason: contains not printable characters */
                    private /* synthetic */ JSONObject f1465;

                    /* renamed from: ﾇ  reason: contains not printable characters */
                    private /* synthetic */ Object f1466;

                    {
                        this.f1465 = r2;
                        this.f1464 = r3;
                        this.f1466 = r4;
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2435() {
                        p.this.m3980(this.f1465, this.f1464, this.f1466);
                    }
                });
            }

            /* renamed from: ﻛ  reason: contains not printable characters */
            public final void m2396(JSONObject jSONObject, View view, Activity activity) {
                tVar2.m4082(jSONObject, view, activity);
                s.m4065(new it(jSONObject, view, activity) {

                    /* renamed from: ﻛ  reason: contains not printable characters */
                    private /* synthetic */ Object f1456;

                    /* renamed from: ｋ  reason: contains not printable characters */
                    private /* synthetic */ JSONObject f1457;

                    /* renamed from: ﾇ  reason: contains not printable characters */
                    private /* synthetic */ Object f1458;

                    {
                        this.f1457 = r2;
                        this.f1458 = r3;
                        this.f1456 = r4;
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2433() {
                        p.this.m3976(this.f1457, this.f1458, this.f1456);
                    }
                });
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            public final void m2397(JSONObject jSONObject, View view, Object obj, Activity activity) {
                tVar2.m4083(jSONObject, view, obj, activity);
                s.m4065(new it(jSONObject, view, obj, activity) {

                    /* renamed from: ﻐ  reason: contains not printable characters */
                    private /* synthetic */ Object f1451;

                    /* renamed from: ﻛ  reason: contains not printable characters */
                    private /* synthetic */ Object f1452;

                    /* renamed from: ｋ  reason: contains not printable characters */
                    private /* synthetic */ Object f1453;

                    /* renamed from: ﾇ  reason: contains not printable characters */
                    private /* synthetic */ JSONObject f1454;

                    {
                        this.f1454 = r2;
                        this.f1451 = r3;
                        this.f1453 = r4;
                        this.f1452 = r5;
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2432() {
                        p.this.m3977(this.f1454, this.f1451, this.f1453, this.f1452);
                    }
                });
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final void m2391(JSONObject jSONObject, View view, Activity activity) {
                tVar2.m4077(jSONObject, view, activity);
                s.m4065(new it(jSONObject, view, activity) {

                    /* renamed from: ﻐ  reason: contains not printable characters */
                    private /* synthetic */ Object f1442;

                    /* renamed from: ﻛ  reason: contains not printable characters */
                    private /* synthetic */ Object f1443;

                    /* renamed from: ﾇ  reason: contains not printable characters */
                    private /* synthetic */ JSONObject f1444;

                    {
                        this.f1444 = r2;
                        this.f1443 = r3;
                        this.f1442 = r4;
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2430() {
                        p.this.m3974(this.f1444, this.f1443, this.f1442);
                    }
                });
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m2405(JSONObject jSONObject, View view, Object obj, Activity activity) {
                tVar2.m4091(jSONObject, view, obj, activity);
                s.m4065(new it(jSONObject, view, obj, activity) {

                    /* renamed from: ﻐ  reason: contains not printable characters */
                    private /* synthetic */ Object f1446;

                    /* renamed from: ﻛ  reason: contains not printable characters */
                    private /* synthetic */ Object f1447;

                    /* renamed from: ｋ  reason: contains not printable characters */
                    private /* synthetic */ Object f1448;

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    private /* synthetic */ JSONObject f1450;

                    {
                        this.f1450 = r2;
                        this.f1447 = r3;
                        this.f1448 = r4;
                        this.f1446 = r5;
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2431() {
                        p.this.m3981(this.f1450, this.f1447, this.f1448, this.f1446);
                    }
                });
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            public final void m2393(JSONObject jSONObject, View view, Activity activity) {
                tVar2.m4079(jSONObject, view, activity);
                s.m4065(new it(jSONObject, view, activity) {

                    /* renamed from: ﻐ  reason: contains not printable characters */
                    private /* synthetic */ JSONObject f1438;

                    /* renamed from: ﾇ  reason: contains not printable characters */
                    private /* synthetic */ Object f1440;

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    private /* synthetic */ Object f1441;

                    {
                        this.f1438 = r2;
                        this.f1441 = r3;
                        this.f1440 = r4;
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2429() {
                        p.this.m3975(this.f1438, this.f1441, this.f1440);
                    }
                });
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final void m2401(JSONObject jSONObject, View view, Object obj, Activity activity) {
                tVar2.m4087(jSONObject, view, obj, activity);
                s.m4065(new it(jSONObject, view, obj, activity) {

                    /* renamed from: ﻐ  reason: contains not printable characters */
                    private /* synthetic */ JSONObject f1468;

                    /* renamed from: ｋ  reason: contains not printable characters */
                    private /* synthetic */ Object f1470;

                    /* renamed from: ﾇ  reason: contains not printable characters */
                    private /* synthetic */ Object f1471;

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    private /* synthetic */ Object f1472;

                    {
                        this.f1468 = r2;
                        this.f1471 = r3;
                        this.f1472 = r4;
                        this.f1470 = r5;
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2436() {
                        p.this.m3979(this.f1468, this.f1471, this.f1472, this.f1470);
                    }
                });
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m2400(JSONObject jSONObject, View view, Activity activity) {
                tVar2.m4086(jSONObject, view, activity);
                s.m4065(new it(jSONObject, view, activity) {

                    /* renamed from: ﻐ  reason: contains not printable characters */
                    private /* synthetic */ JSONObject f1460;

                    /* renamed from: ｋ  reason: contains not printable characters */
                    private /* synthetic */ Object f1461;

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    private /* synthetic */ Object f1463;

                    {
                        this.f1460 = r2;
                        this.f1463 = r3;
                        this.f1461 = r4;
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2434() {
                        p.this.m3978(this.f1460, this.f1463, this.f1461);
                    }
                });
            }
        };
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private jo m2250(final List<String> list) {
        AnonymousClass5 r0 = new jo() {

            /* renamed from: ﱟ  reason: contains not printable characters */
            private static short[] f1411 = null;

            /* renamed from: ﱡ  reason: contains not printable characters */
            private static byte[] f1412 = {-107, -78, -73, -112, 106, 77, -95, 71, -102, 107, 76, -103, -81, -93, 83, -85, 81, 94, 67, -113, -82, 66, -92, 121, -120, -81, -101, -34, 111, -107, 107, -109, 99, 104, Byte.MAX_VALUE, -69, -100, 112, -106, 75, -76, 98, 77};

            /* renamed from: ﺙ  reason: contains not printable characters */
            private static int f1413 = 1;

            /* renamed from: ﻏ  reason: contains not printable characters */
            private static int f1414 = 0;

            /* renamed from: ﻐ  reason: contains not printable characters */
            private static int f1415 = -194990505;

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static int f1416 = 118;

            /* renamed from: ﾒ  reason: contains not printable characters */
            private static int f1417 = -1585527044;

            /* renamed from: ｋ  reason: contains not printable characters */
            private static String m2411(byte b2, short s, int i, int i2, int i3) {
                String obj;
                synchronized (k.f2855) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        int i4 = f1416;
                        int i5 = i + i4;
                        int i6 = 0;
                        if (i5 == -1) {
                            i6 = 1;
                        }
                        if (i6 != 0) {
                            byte[] bArr = f1412;
                            i5 = bArr != null ? (byte) (bArr[f1415 + i2] + i4) : (short) (f1411[f1415 + i2] + i4);
                        }
                        if (i5 > 0) {
                            k.f2858 = ((i2 + i5) - 2) + f1415 + i6;
                            k.f2856 = b2;
                            char c = (char) (i3 + f1417);
                            k.f2859 = c;
                            sb.append(c);
                            k.f2857 = k.f2859;
                            k.f2860 = 1;
                            while (k.f2860 < i5) {
                                byte[] bArr2 = f1412;
                                if (bArr2 != null) {
                                    int i7 = k.f2858;
                                    k.f2858 = i7 - 1;
                                    k.f2859 = (char) (k.f2857 + (((byte) (bArr2[i7] + s)) ^ k.f2856));
                                } else {
                                    short[] sArr = f1411;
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

            /* renamed from: ﻛ  reason: contains not printable characters */
            public final void m2413(Activity activity) {
                f1414 = (f1413 + 115) % 128;
                m2412(m2411((byte) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) - 77), (short) (-1 - TextUtils.indexOf("", '0')), -118 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), 194990505 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), View.MeasureSpec.getMode(0) + 1585527155).intern(), activity, list);
                int i = f1413 + 33;
                f1414 = i % 128;
                if (i % 2 != 0) {
                    throw null;
                }
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m2414(Activity activity) {
                f1413 = (f1414 + 109) % 128;
                m2412(m2411((byte) (80 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), (short) (TextUtils.indexOf("", '0', 0, 0) + 1), TextUtils.indexOf("", '0', 0, 0) - 118, (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 194990515, View.resolveSize(0, 0) + 1585527155).intern(), activity, list);
                int i = f1414 + 47;
                f1413 = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            private void m2412(String str, final Activity activity, List<String> list) {
                f1413 = (f1414 + 75) % 128;
                if (cp.m2258(activity, (List) list)) {
                    final String cWbN6pumKk = C5436HISPj7KHQ7.cWbN6pumKk(new StringBuilder(), m2411((byte) (ExpandableListView.getPackedPositionType(0) + 98), (short) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), -119 - (ViewConfiguration.getFadingEdgeLength() >> 16), (ViewConfiguration.getEdgeSlop() >> 16) + 194990531, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1585527109), str);
                    cp.m2254(cp.this, cWbN6pumKk, true, false, Collections.singletonList(activity));
                    s.m4065(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m2415() {
                            cp.m2254(cp.this, cWbN6pumKk, false, false, Collections.singletonList(activity));
                        }
                    });
                }
                f1413 = (f1414 + 11) % 128;
            }
        };
        int i = f1347 + 85;
        f1346 = i % 128;
        if (i % 2 == 0) {
            return r0;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m2256(final io ioVar, boolean z) {
        int i = f1347 + 109;
        f1346 = i % 128;
        if (i % 2 != 0) {
            throw null;
        } else if (z) {
            try {
                s.m4072(new it() {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m2418() {
                        s.m4074(io.this);
                    }
                });
                f1346 = (f1347 + 59) % 128;
            } catch (Throwable unused) {
            }
        } else {
            s.m4074(ioVar);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2276(java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
            monitor-enter(r0)
            long r1 = f1351     // Catch:{ all -> 0x0034 }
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
            long r7 = f1351     // Catch:{ all -> 0x0034 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cp.m2276(java.lang.String, int):java.lang.String");
    }
}
