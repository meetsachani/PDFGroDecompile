package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import com.ironsource.adqualitysdk.sdk.i.bb;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class ab<T> extends x<WebView, T> implements View.OnLayoutChangeListener {

    /* renamed from: ﭴ  reason: contains not printable characters */
    private static int f105 = 1;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int[] f106 = {-1062384603, -323842024, -497061888, -559740433, -357214044, 1630483275, -1153396497, 1233357459, 996759772, -347832069, 1669280728, -501863502, 2117746409, 1931318882, -1949263467, 581231776, 904858614, -131371034};

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f107;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private jp f108;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private Map<WebView, jq> f109 = new WeakHashMap();

    /* renamed from: ﻏ  reason: contains not printable characters */
    private List<jk> f110 = new ArrayList();

    /* renamed from: ﻐ  reason: contains not printable characters */
    private boolean f111;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private jq f112;

    /* renamed from: ｋ  reason: contains not printable characters */
    private String f113;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private List<String> f114;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private boolean f115;

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ List m295(ab abVar) {
        int i = f107;
        f105 = (i + 107) % 128;
        List<String> list = abVar.f114;
        int i2 = i + 39;
        f105 = i2 % 128;
        if (i2 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ bb.e m298(ab abVar) {
        f107 = (f105 + 107) % 128;
        bb.e r2 = abVar.m300();
        int i = f105 + 21;
        f107 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ JSONObject m302(String str) {
        f107 = (f105 + 13) % 128;
        JSONObject r2 = m299(str);
        int i = f107 + 87;
        f105 = i % 128;
        if (i % 2 != 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private void m305(WebView webView) {
        int i = f105 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
        f107 = i % 128;
        if (i % 2 == 0) {
            this.f108.m3733(webView);
        } else {
            this.f108.m3733(webView);
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ boolean m306(ab abVar) {
        int i = f107 + 9;
        f105 = i % 128;
        int i2 = i % 2;
        boolean z = abVar.f115;
        if (i2 != 0) {
            return z;
        }
        throw null;
    }

    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        try {
            if (view instanceof WebView) {
                WebView webView = (WebView) view;
                if (this.f109.containsKey(webView)) {
                    f105 = (f107 + 93) % 128;
                    m296(webView);
                    f107 = (f105 + 109) % 128;
                }
            }
        } catch (Throwable th) {
            kb.m3855(m301(new int[]{-1215712433, 1764370700, 700568335, 623014170, 231519827, 1130197701, -1853310940, 1150806973}, 17 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1))).intern(), m301(new int[]{1595330199, -347820987, 1024045471, 897041808, 135806228, -589683021, -1841525177, -1539661940, 32349091, 798512107, -1275768687, 1339724219}, (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 22).intern(), th, false);
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public abstract T m309(WebView webView);

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ void m297(ab abVar, WebView webView) {
        f105 = (f107 + 101) % 128;
        abVar.m296(webView);
        int i = f105 + 85;
        f107 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m310() {
        for (WebView next : this.f109.keySet()) {
            f105 = (f107 + 63) % 128;
            next.removeOnLayoutChangeListener(this);
            jq jqVar = this.f109.get(next);
            Iterator<jk> it2 = this.f110.iterator();
            while (true) {
                if (it2.hasNext()) {
                    int i = f105 + 71;
                    f107 = i % 128;
                    if (i % 2 == 0) {
                        jqVar.m3740(it2.next());
                    } else {
                        jqVar.m3740(it2.next());
                        throw null;
                    }
                }
            }
        }
        this.f110.clear();
        this.f112 = null;
        this.f109.clear();
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final /* synthetic */ void m315(JSONObject jSONObject, Object obj, Object obj2) {
        f107 = (f105 + 35) % 128;
        m307(jSONObject, (WebView) obj, obj2);
        f105 = (f107 + 27) % 128;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m316(String str) {
        int i = (f107 + 97) % 128;
        f105 = i;
        this.f113 = str;
        f107 = (i + 75) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final WebView m317() {
        jq jqVar = this.f112;
        if (jqVar != null) {
            f105 = (f107 + 69) % 128;
            WebView r0 = jqVar.m3742();
            int i = f107 + 93;
            f105 = i % 128;
            if (i % 2 == 0) {
                int i2 = 57 / 0;
            }
            return r0;
        }
        f105 = (f107 + 3) % 128;
        return null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final /* synthetic */ void m308(JSONObject jSONObject, Object obj, Object obj2) {
        f107 = (f105 + 47) % 128;
        m304(jSONObject, (WebView) obj, obj2);
        int i = f105 + 19;
        f107 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m313(String str, List<String> list, boolean z, boolean z2, boolean z3) {
        this.f111 = z;
        this.f108 = new jp(str, z3);
        this.f115 = z2;
        this.f114 = list;
        int i = f107 + 49;
        f105 = i % 128;
        if (i % 2 == 0) {
            int i2 = 62 / 0;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private jk m294() {
        AnonymousClass3 r0 = new jk() {

            /* renamed from: ﮐ  reason: contains not printable characters */
            private static char f116 = '䳸';

            /* renamed from: ﱟ  reason: contains not printable characters */
            private static int f117 = 0;

            /* renamed from: ﱡ  reason: contains not printable characters */
            private static int f118 = 1;

            /* renamed from: ﻐ  reason: contains not printable characters */
            private static char f119 = '축';

            /* renamed from: ﻛ  reason: contains not printable characters */
            private static char f120 = '㬦';

            /* renamed from: ｋ  reason: contains not printable characters */
            private static long f121 = 4386436876627656361L;

            /* renamed from: ﾒ  reason: contains not printable characters */
            private static char f122 = 'Œ';

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
            /* JADX WARNING: Failed to insert additional move for type inference */
            /* JADX WARNING: Multi-variable type inference failed */
            /* renamed from: ﻛ  reason: contains not printable characters */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String m318(java.lang.String r12, int r13) {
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
                    char r11 = f122     // Catch:{ all -> 0x005b }
                    int r10 = r10 + r11
                    r9 = r9 ^ r10
                    int r10 = r8 >>> 5
                    char r11 = f116     // Catch:{ all -> 0x005b }
                    int r10 = r10 + r11
                    r9 = r9 ^ r10
                    int r7 = r7 - r9
                    char r7 = (char) r7     // Catch:{ all -> 0x005b }
                    r3[r5] = r7     // Catch:{ all -> 0x005b }
                    int r9 = r7 + r4
                    int r10 = r7 << 4
                    char r11 = f119     // Catch:{ all -> 0x005b }
                    int r10 = r10 + r11
                    r9 = r9 ^ r10
                    int r7 = r7 >>> 5
                    char r10 = f120     // Catch:{ all -> 0x005b }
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
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ab.AnonymousClass3.m318(java.lang.String, int):java.lang.String");
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public static /* synthetic */ void m321(AnonymousClass3 r1, WebView webView, String str, boolean z) {
                f117 = (f118 + 75) % 128;
                r1.m320(webView, str, z);
                f117 = (f118 + 115) % 128;
            }

            /* renamed from: ﻐ  reason: contains not printable characters */
            public final void m322(final WebView webView, final String str, final boolean z) {
                s.m4074(new it() {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m329() {
                        if (!ab.m306(ab.this)) {
                            return;
                        }
                        if (ab.m295(ab.this) == null || ab.m295(ab.this).isEmpty()) {
                            AnonymousClass3.m321(AnonymousClass3.this, webView, str, z);
                            return;
                        }
                        for (String startsWith : ab.m295(ab.this)) {
                            if (str.startsWith(startsWith)) {
                                AnonymousClass3.m321(AnonymousClass3.this, webView, str, z);
                                return;
                            }
                        }
                    }
                });
                f118 = (f117 + 5) % 128;
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final void m324(WebView webView, String str, String str2) {
                String substring = str2.substring(0, str2.indexOf(63));
                String substring2 = str2.substring(str2.indexOf(63) + 1);
                if (substring.equals(m319("뻚娶眝ဋⵤ왛", View.resolveSize(0, 0) + 58603).intern())) {
                    ab.m297(ab.this, webView);
                } else if (substring.equals(m318("橵享ﴥ꼷ꎾ", (ViewConfiguration.getWindowTouchSlop() >> 8) + 6).intern())) {
                    JSONObject r6 = ab.m302(substring2);
                    ab abVar = ab.this;
                    abVar.m307(r6, webView, abVar.m309(webView));
                } else if (substring.equals(m318("橵享ﴥ 갞", (ViewConfiguration.getWindowTouchSlop() >> 8) + 6).intern())) {
                    JSONObject r62 = ab.m302(substring2);
                    ab abVar2 = ab.this;
                    abVar2.m4223(r62, webView, ab.m298(abVar2), ab.this.m309(webView));
                } else if (!(!substring.equals(m318("橵享ﴥ힧䩘", (ViewConfiguration.getWindowTouchSlop() >> 8) + 6).intern()))) {
                    f118 = (f117 + 115) % 128;
                    JSONObject r63 = ab.m302(substring2);
                    r63.remove(ik.f2487);
                    ab abVar3 = ab.this;
                    abVar3.m4220(r63, webView, abVar3.m309(webView));
                    f118 = (f117 + 47) % 128;
                } else {
                    if (substring.equals(m318("橵享ﴥ俦哱", 5 - TextUtils.lastIndexOf("", '0', 0, 0)).intern())) {
                        JSONObject r5 = ab.m302(substring2);
                        kb.m3847(r5.optString(m319("뻝㍍ꗄ", (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 36228).intern()), r5.optString(m318("䰡퓶﫥챾杹棦", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 5).intern()), r5.optString(m318("䰡퓶䘰嘌㚳뮦", 6 - Drawable.resolveOpacity(0, 0)).intern()), r5.optString(m319("뻌褎텰ᦢ憖", (ViewConfiguration.getLongPressTimeout() >> 16) + 14293).intern()));
                    }
                    int i = f117 + 9;
                    f118 = i % 128;
                    if (i % 2 == 0) {
                        throw null;
                    }
                }
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            private void m320(final WebView webView, final String str, final boolean z) {
                s.m4072(new it() {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m326() {
                        final String originalUrl = webView.getOriginalUrl();
                        final Object r1 = ab.this.m309(webView);
                        s.m4074(new it() {

                            /* renamed from: ﺙ  reason: contains not printable characters */
                            private static int f128 = 1;

                            /* renamed from: ﻐ  reason: contains not printable characters */
                            private static long f129 = 7815998009041492461L;

                            /* renamed from: ｋ  reason: contains not printable characters */
                            private static int f130;

                            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
                            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
                            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
                            /* JADX WARNING: Failed to insert additional move for type inference */
                            /* JADX WARNING: Multi-variable type inference failed */
                            /* renamed from: ﻐ  reason: contains not printable characters */
                            /* Code decompiled incorrectly, please refer to instructions dump. */
                            private static java.lang.String m327(java.lang.String r6, int r7) {
                                /*
                                    if (r6 == 0) goto L_0x0006
                                    char[] r6 = r6.toCharArray()
                                L_0x0006:
                                    char[] r6 = (char[]) r6
                                    java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.g.f2077
                                    monitor-enter(r0)
                                    com.ironsource.adqualitysdk.sdk.i.g.f2078 = r7     // Catch:{ all -> 0x002d }
                                    int r7 = r6.length     // Catch:{ all -> 0x002d }
                                    char[] r7 = new char[r7]     // Catch:{ all -> 0x002d }
                                    r1 = 0
                                    com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
                                L_0x0013:
                                    int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
                                    int r2 = r6.length     // Catch:{ all -> 0x002d }
                                    if (r1 >= r2) goto L_0x002f
                                    char r2 = r6[r1]     // Catch:{ all -> 0x002d }
                                    int r3 = com.ironsource.adqualitysdk.sdk.i.g.f2078     // Catch:{ all -> 0x002d }
                                    int r3 = r3 * r1
                                    r2 = r2 ^ r3
                                    long r2 = (long) r2     // Catch:{ all -> 0x002d }
                                    long r4 = f129     // Catch:{ all -> 0x002d }
                                    long r2 = r2 ^ r4
                                    int r2 = (int) r2     // Catch:{ all -> 0x002d }
                                    char r2 = (char) r2     // Catch:{ all -> 0x002d }
                                    r7[r1] = r2     // Catch:{ all -> 0x002d }
                                    int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
                                    int r1 = r1 + 1
                                    com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
                                    goto L_0x0013
                                L_0x002d:
                                    r6 = move-exception
                                    goto L_0x0036
                                L_0x002f:
                                    java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002d }
                                    r6.<init>(r7)     // Catch:{ all -> 0x002d }
                                    monitor-exit(r0)     // Catch:{ all -> 0x002d }
                                    return r6
                                L_0x0036:
                                    monitor-exit(r0)
                                    throw r6
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ab.AnonymousClass3.AnonymousClass2.AnonymousClass3.m327(java.lang.String, int):java.lang.String");
                            }

                            /* renamed from: ﾒ  reason: contains not printable characters */
                            public final void m328() {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put(ik.f2478, str);
                                    jSONObject.put(ik.f2479, m327("ᦚᓎ̤", KeyEvent.keyCodeFromString("") + 3413).intern());
                                    jSONObject.put(ik.f2486, originalUrl);
                                    if (!(!z)) {
                                        int i = f130 + 17;
                                        f128 = i % 128;
                                        if (i % 2 == 0) {
                                            jSONObject.put(ik.f2489, false);
                                        } else {
                                            jSONObject.put(ik.f2489, true);
                                        }
                                    }
                                    f128 = (f130 + 45) % 128;
                                } catch (JSONException e) {
                                    String intern = m327("ᦺ얷ꇱ贆楸咳ムᰕꞒ菺漶䭽㚲ዺ︮", 56383 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(m327("ᦨ㠚媕納龋빔킐ᖠ㐡嚫椳访ꩋ첋Ǒ⁑䋔教螩ꙮ᭱㷻尪繏", 8581 - TextUtils.getTrimmedLength("")).intern());
                                    sb.append(e.getLocalizedMessage());
                                    n.m3961(intern, sb.toString());
                                }
                                AnonymousClass2 r0 = AnonymousClass2.this;
                                ab abVar = ab.this;
                                abVar.m4218(jSONObject, webView, ab.m298(abVar), r1);
                            }
                        });
                    }
                });
                int i = f117 + 69;
                f118 = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m325(WebView webView, String str) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(ik.f2488, str);
                    jSONObject.put(ik.f2484, ik.f2485);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(ik.f2490, jSONObject);
                    ab abVar = ab.this;
                    abVar.m4221(jSONObject2, webView, this, abVar.m309(webView));
                    int i = f118 + 85;
                    f117 = i % 128;
                    if (i % 2 != 0) {
                        throw null;
                    }
                } catch (Exception e) {
                    kb.m3855(m319("뻾䖹䠡䲠匔垅婠廛敥槼汚烀瞱稴纪Ԁ", 64373 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), m319("뻬屜篕ᥓ㓇툪轪ꫴ䡷枛ԍₓ㸕?﬷隺됽号滉౓⯟쥝舡ꇬ뽬嫻砃", 57991 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern(), (Throwable) e, false);
                }
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
            /* JADX WARNING: Failed to insert additional move for type inference */
            /* JADX WARNING: Multi-variable type inference failed */
            /* renamed from: ﾒ  reason: contains not printable characters */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String m319(java.lang.String r6, int r7) {
                /*
                    if (r6 == 0) goto L_0x0006
                    char[] r6 = r6.toCharArray()
                L_0x0006:
                    char[] r6 = (char[]) r6
                    java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.g.f2077
                    monitor-enter(r0)
                    com.ironsource.adqualitysdk.sdk.i.g.f2078 = r7     // Catch:{ all -> 0x002d }
                    int r7 = r6.length     // Catch:{ all -> 0x002d }
                    char[] r7 = new char[r7]     // Catch:{ all -> 0x002d }
                    r1 = 0
                    com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
                L_0x0013:
                    int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
                    int r2 = r6.length     // Catch:{ all -> 0x002d }
                    if (r1 >= r2) goto L_0x002f
                    char r2 = r6[r1]     // Catch:{ all -> 0x002d }
                    int r3 = com.ironsource.adqualitysdk.sdk.i.g.f2078     // Catch:{ all -> 0x002d }
                    int r3 = r3 * r1
                    r2 = r2 ^ r3
                    long r2 = (long) r2     // Catch:{ all -> 0x002d }
                    long r4 = f121     // Catch:{ all -> 0x002d }
                    long r2 = r2 ^ r4
                    int r2 = (int) r2     // Catch:{ all -> 0x002d }
                    char r2 = (char) r2     // Catch:{ all -> 0x002d }
                    r7[r1] = r2     // Catch:{ all -> 0x002d }
                    int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
                    int r1 = r1 + 1
                    com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
                    goto L_0x0013
                L_0x002d:
                    r6 = move-exception
                    goto L_0x0036
                L_0x002f:
                    java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002d }
                    r6.<init>(r7)     // Catch:{ all -> 0x002d }
                    monitor-exit(r0)     // Catch:{ all -> 0x002d }
                    return r6
                L_0x0036:
                    monitor-exit(r0)
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ab.AnonymousClass3.m319(java.lang.String, int):java.lang.String");
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final void m323(WebView webView) {
                f117 = (f118 + 113) % 128;
                ab.m297(ab.this, webView);
                f117 = (f118 + 119) % 128;
            }
        };
        int i = f105 + 65;
        f107 = i % 128;
        if (i % 2 == 0) {
            return r0;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m296(WebView webView) {
        jq jqVar = this.f109.get(webView);
        if (this.f111) {
            f107 = (f105 + 91) % 128;
            if (!(!jqVar.m3746())) {
                f107 = (f105 + 45) % 128;
                if (!kh.m3911(webView)) {
                    f105 = (f107 + 103) % 128;
                    jqVar.m3741();
                }
                m305(webView);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002b, code lost:
        r0 = 81 / 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002f, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        if (r3.f112 != null) goto L_0x0019;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0017, code lost:
        if (r3.f112 != null) goto L_0x0019;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0020, code lost:
        r0 = r0 + 109;
        f105 = r0 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0029, code lost:
        if ((r0 % 2) != 0) goto L_0x002f;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.ironsource.adqualitysdk.sdk.i.bb.e m300() {
        /*
            r3 = this;
            int r0 = f107
            int r1 = r0 + 87
            int r2 = r1 % 128
            f105 = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L_0x0015
            com.ironsource.adqualitysdk.sdk.i.jq r1 = r3.f112
            r2 = 89
            int r2 = r2 / 0
            if (r1 == 0) goto L_0x0020
            goto L_0x0019
        L_0x0015:
            com.ironsource.adqualitysdk.sdk.i.jq r1 = r3.f112
            if (r1 == 0) goto L_0x0020
        L_0x0019:
            com.ironsource.adqualitysdk.sdk.i.jq r0 = r3.f112
            com.ironsource.adqualitysdk.sdk.i.bb$e r0 = r0.m3738()
            return r0
        L_0x0020:
            int r0 = r0 + 109
            int r1 = r0 % 128
            f105 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L_0x002f
            r0 = 81
            int r0 = r0 / 0
        L_0x002f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ab.m300():com.ironsource.adqualitysdk.sdk.i.bb$e");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0018, code lost:
        if (r3.f109.containsKey(r4) == false) goto L_0x0024;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        if (r3.f109.containsKey(r4) != false) goto L_0x0063;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m312(android.webkit.WebView r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L_0x0063
            int r0 = f107
            int r0 = r0 + 71
            int r1 = r0 % 128
            f105 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x001b
            java.util.Map<android.webkit.WebView, com.ironsource.adqualitysdk.sdk.i.jq> r0 = r3.f109
            boolean r0 = r0.containsKey(r4)
            r1 = 65
            int r1 = r1 / 0
            if (r0 != 0) goto L_0x0063
            goto L_0x0024
        L_0x001b:
            java.util.Map<android.webkit.WebView, com.ironsource.adqualitysdk.sdk.i.jq> r0 = r3.f109
            boolean r0 = r0.containsKey(r4)
            if (r0 == 0) goto L_0x0024
            goto L_0x0063
        L_0x0024:
            r0 = 6
            int[] r0 = new int[r0]
            r0 = {-1955287396, -1128866343, -334314632, -1786782952, -331857369, 855412766} // fill-array
            int r1 = android.view.KeyEvent.getMaxKeyCode()
            int r1 = r1 >> 16
            int r1 = 9 - r1
            java.lang.String r0 = m301((int[]) r0, (int) r1)
            java.lang.String r0 = r0.intern()
            com.ironsource.adqualitysdk.sdk.i.jq r0 = com.ironsource.adqualitysdk.sdk.i.jq.m3736(r4, r0)
            com.ironsource.adqualitysdk.sdk.i.jq r1 = r3.f112
            if (r1 != 0) goto L_0x004c
            r3.f112 = r0
            int r1 = f107
            int r1 = r1 + 5
            int r1 = r1 % 128
            f105 = r1
        L_0x004c:
            java.util.Map<android.webkit.WebView, com.ironsource.adqualitysdk.sdk.i.jq> r1 = r3.f109
            r1.put(r4, r0)
            com.ironsource.adqualitysdk.sdk.i.jk r1 = r3.m294()
            java.util.List<com.ironsource.adqualitysdk.sdk.i.jk> r2 = r3.f110
            r2.add(r1)
            r0.m3745((com.ironsource.adqualitysdk.sdk.i.jk) r1)
            r3.m296((android.webkit.WebView) r4)
            r4.addOnLayoutChangeListener(r3)
        L_0x0063:
            int r4 = f105
            int r4 = r4 + 5
            int r4 = r4 % 128
            f107 = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ab.m312(android.webkit.WebView):void");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m307(JSONObject jSONObject, WebView webView, T t) {
        f107 = (f105 + 101) % 128;
        m303(jSONObject, webView);
        super.m4217(jSONObject, webView, t);
        int i = f105 + 61;
        f107 = i % 128;
        if (i % 2 != 0) {
            int i2 = 39 / 0;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0058, code lost:
        if (android.text.TextUtils.isEmpty(r6) == false) goto L_0x005a;
     */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static org.json.JSONObject m299(java.lang.String r6) {
        /*
            int r0 = f107
            int r0 = r0 + 81
            int r1 = r0 % 128
            f105 = r1
            int r0 = r0 % 2
            r1 = -1866954535(0xffffffff90b888d9, float:-7.278605E-29)
            r2 = 778188404(0x2e623674, float:5.1434815E-11)
            r3 = -1071411217(0xffffffffc0238fef, float:-2.55566)
            r4 = 1033344783(0x3d97970f, float:0.07401859)
            r5 = 0
            if (r0 != 0) goto L_0x003c
            int[] r0 = new int[]{r4, r3, r2, r1}     // Catch:{ Exception -> 0x003a }
            r1 = 1073741824(0x40000000, float:2.0)
            float r1 = android.graphics.PointF.length(r1, r1)     // Catch:{ Exception -> 0x003a }
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            int r1 = 2 - r1
            java.lang.String r0 = m301((int[]) r0, (int) r1)     // Catch:{ Exception -> 0x003a }
            java.lang.String r0 = r0.intern()     // Catch:{ Exception -> 0x003a }
            java.lang.String r6 = java.net.URLDecoder.decode(r6, r0)     // Catch:{ Exception -> 0x003a }
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch:{ Exception -> 0x003a }
            if (r0 != 0) goto L_0x0098
            goto L_0x005a
        L_0x003a:
            r6 = move-exception
            goto L_0x0068
        L_0x003c:
            int[] r0 = new int[]{r4, r3, r2, r1}     // Catch:{ Exception -> 0x003a }
            float r1 = android.graphics.PointF.length(r5, r5)     // Catch:{ Exception -> 0x003a }
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            int r1 = r1 + 5
            java.lang.String r0 = m301((int[]) r0, (int) r1)     // Catch:{ Exception -> 0x003a }
            java.lang.String r0 = r0.intern()     // Catch:{ Exception -> 0x003a }
            java.lang.String r6 = java.net.URLDecoder.decode(r6, r0)     // Catch:{ Exception -> 0x003a }
            boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch:{ Exception -> 0x003a }
            if (r0 != 0) goto L_0x0098
        L_0x005a:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x003a }
            r0.<init>(r6)     // Catch:{ Exception -> 0x003a }
            int r6 = f107
            int r6 = r6 + 13
            int r6 = r6 % 128
            f105 = r6
            return r0
        L_0x0068:
            r0 = 8
            int[] r0 = new int[r0]
            r0 = {-1215712433, 1764370700, 700568335, 623014170, 231519827, 1130197701, -1853310940, 1150806973} // fill-array
            r1 = 0
            int r1 = android.view.View.getDefaultSize(r1, r1)
            int r1 = r1 + 16
            java.lang.String r0 = m301((int[]) r0, (int) r1)
            java.lang.String r0 = r0.intern()
            r1 = 10
            int[] r1 = new int[r1]
            r1 = {1595330199, -347820987, 1608506441, 1641155071, -1107171384, -2066723524, 973042341, 1490678316, -146241878, -68764120} // fill-array
            int r2 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r2 = r2 >> 16
            int r2 = 18 - r2
            java.lang.String r1 = m301((int[]) r1, (int) r2)
            java.lang.String r1 = r1.intern()
            com.ironsource.adqualitysdk.sdk.i.n.m3958(r0, r1, r6)
        L_0x0098:
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ab.m299(java.lang.String):org.json.JSONObject");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m314(List<WebView> list) {
        int i = f107 + 47;
        f105 = i % 128;
        if (i % 2 == 0) {
            throw null;
        } else if (list != null) {
            f107 = (f105 + 65) % 128;
            for (WebView r0 : list) {
                f107 = (f105 + 37) % 128;
                m312(r0);
            }
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final String m311(T t) {
        int i = f105 + 43;
        f107 = i % 128;
        if (i % 2 == 0) {
            return this.f113;
        }
        int i2 = 34 / 0;
        return this.f113;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static void m303(JSONObject jSONObject, WebView webView) {
        boolean z = true;
        int i = (f107 + 1) % 128;
        f105 = i;
        if (webView != null) {
            f107 = (i + 1) % 128;
            try {
                String str = ik.f2449;
                if (webView.getWindowToken() != null) {
                    f107 = (f105 + 65) % 128;
                } else {
                    f107 = (f105 + 61) % 128;
                    z = false;
                }
                jSONObject.put(str, z);
            } catch (JSONException unused) {
            }
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private void m304(JSONObject jSONObject, WebView webView, T t) {
        int i = f107 + 19;
        f105 = i % 128;
        if (i % 2 != 0) {
            jSONObject.remove(ik.f2487);
            super.m4214(jSONObject, webView, t);
            int i2 = f105 + 117;
            f107 = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            return;
        }
        jSONObject.remove(ik.f2487);
        super.m4214(jSONObject, webView, t);
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m301(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f106.clone();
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
