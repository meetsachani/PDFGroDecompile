package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Base64;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.JsResult;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.d9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3403Oooo0O0;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.o0oo0OOO.C6551Oooo000;
import oOOO0O0O.oO0OooOO.C8024DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class Ya extends V1 implements C6066x, C5732a2, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, L9, Aa {
    public static final Ia N0 = new Ia();
    public static final Ga O0 = new Ga();
    public static final String P0 = "Ya";
    public static final C6040v1 Q0 = new C6040v1((Object) Boolean.FALSE, (Function0) Ha.a, false, true);
    public boolean A;
    public Map A0;
    public boolean B;
    public final La B0;
    public String C;
    public final Xa C0;
    public final AtomicBoolean D;
    public String D0;
    public final Object E;
    public final Ra E0;
    public final Object F;
    public final Pa F0;
    public boolean G;
    public final Ja G0;
    public final boolean H;
    public boolean H0;
    public View I;
    public Z2 I0;
    public WebChromeClient.CustomViewCallback J;
    public final Sa J0;
    public int K;
    public final Ua K0;
    public long L;
    public final Ta L0;
    public String M;
    public Nd M0;
    public final AtomicBoolean N;
    public final C5816fb O;
    public String P;
    public Map Q;
    public Z1 R;
    public C6066x S;
    public boolean T;
    public boolean U;
    public Z V;
    public C5923md W;
    public final boolean a0;

    /* renamed from: b  reason: collision with root package name */
    public final byte f4447b;
    public int b0;
    public final Set c;
    public String c0;
    public String d;
    public int[] d0;
    public final boolean e;
    public long e0;
    public String f;
    public int f0;
    public long g;
    public final Ka g0;
    public final C5756bb h;
    public final Qa h0;
    public final C5810f5 i;
    public int i0;
    public byte j;
    public int j0;
    public WeakReference k;
    public final Z6 k0;
    public WeakReference l;
    public final GestureDetector l0;
    public C5741ab m;
    public boolean m0;
    public final Va n;
    public boolean n0;
    public String o;
    public U3 o0;
    public C5812f7 p;
    public S3 p0;
    public AdConfig q;
    public String q0;
    public boolean r;
    public K9 r0;
    public boolean s;
    public C5925n0 s0;
    public JSONObject t;
    public final AtomicBoolean t0;
    public JSONObject u;
    public boolean u0;
    public boolean v;
    public I v0;
    public boolean w;
    public String w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public Pd y0;
    public qd z;
    public boolean z0;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Ya(android.content.Context r4, byte r5, java.util.Set r6, java.lang.String r7, boolean r8, java.lang.String r9, long r10, com.inmobi.media.C5756bb r12, com.inmobi.media.C5810f5 r13, int r14) {
        /*
            r3 = this;
            r0 = r14 & 4
            r1 = 0
            if (r0 == 0) goto L_0x0006
            r6 = r1
        L_0x0006:
            r0 = r14 & 8
            if (r0 == 0) goto L_0x000b
            r7 = r1
        L_0x000b:
            r0 = r14 & 16
            r2 = 0
            if (r0 == 0) goto L_0x0011
            r8 = r2
        L_0x0011:
            r0 = r14 & 32
            if (r0 == 0) goto L_0x0017
            java.lang.String r9 = "DEFAULT"
        L_0x0017:
            r0 = r14 & 64
            if (r0 == 0) goto L_0x001d
            r10 = -1
        L_0x001d:
            r14 = r14 & 128(0x80, float:1.794E-43)
            if (r14 == 0) goto L_0x0022
            r12 = r1
        L_0x0022:
            java.lang.String r14 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r14)
            java.lang.String r14 = "landingScheme"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r14)
            android.content.Context r14 = r4.getApplicationContext()
            java.lang.String r0 = "getApplicationContext(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r14, r0)
            r3.<init>(r14)
            r3.f4447b = r5
            r3.c = r6
            r3.d = r7
            r3.e = r8
            r3.f = r9
            r3.g = r10
            r3.h = r12
            r3.i = r13
            java.lang.ref.WeakReference r6 = new java.lang.ref.WeakReference
            r6.<init>(r1)
            r3.k = r6
            com.inmobi.media.Va r6 = new com.inmobi.media.Va
            r6.<init>()
            r3.n = r6
            java.lang.String r6 = "Default"
            r3.o = r6
            r6 = 1
            r3.v = r6
            r3.w = r6
            r3.y = r6
            com.inmobi.media.qd r7 = com.inmobi.media.qd.UNKNOWN
            r3.z = r7
            java.util.concurrent.atomic.AtomicBoolean r7 = new java.util.concurrent.atomic.AtomicBoolean
            r7.<init>(r2)
            r3.D = r7
            java.lang.Object r7 = new java.lang.Object
            r7.<init>()
            r3.E = r7
            java.lang.Object r7 = new java.lang.Object
            r7.<init>()
            r3.F = r7
            r3.H = r6
            r7 = -1
            r3.K = r7
            r7 = -9223372036854775808
            r3.L = r7
            java.util.concurrent.atomic.AtomicBoolean r7 = new java.util.concurrent.atomic.AtomicBoolean
            r7.<init>(r2)
            r3.N = r7
            com.inmobi.media.Ka r7 = new com.inmobi.media.Ka
            r7.<init>(r3)
            r3.g0 = r7
            com.inmobi.media.Qa r7 = new com.inmobi.media.Qa
            r7.<init>(r3)
            r3.h0 = r7
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r3.i0 = r7
            r3.j0 = r7
            java.util.concurrent.atomic.AtomicBoolean r7 = new java.util.concurrent.atomic.AtomicBoolean
            r7.<init>(r6)
            r3.t0 = r7
            com.inmobi.media.La r7 = new com.inmobi.media.La
            r7.<init>(r3)
            r3.B0 = r7
            com.inmobi.media.Xa r7 = new com.inmobi.media.Xa
            r7.<init>(r3)
            r3.C0 = r7
            java.lang.String r7 = "html"
            r3.D0 = r7
            com.inmobi.media.Ra r7 = new com.inmobi.media.Ra
            r7.<init>(r3)
            r3.E0 = r7
            com.inmobi.media.Pa r7 = new com.inmobi.media.Pa
            r7.<init>(r3)
            r3.F0 = r7
            com.inmobi.media.Ja r7 = new com.inmobi.media.Ja
            r7.<init>(r3)
            r3.G0 = r7
            java.lang.String r7 = P0
            java.lang.String r8 = "TAG"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r8)
            r3.toString()
            com.inmobi.media.Ia r7 = N0
            r7.getClass()
            com.inmobi.media.v1 r7 = Q0
            r7.a()
            r3.S = r3
            r3.a0 = r6
            com.inmobi.media.K9 r7 = new com.inmobi.media.K9
            r7.<init>()
            r3.r0 = r7
            com.inmobi.media.Z6 r7 = new com.inmobi.media.Z6
            r7.<init>(r3)
            r3.k0 = r7
            android.view.GestureDetector r7 = new android.view.GestureDetector
            r7.<init>(r4, r3)
            r7.setOnDoubleTapListener(r3)
            if (r5 != r6) goto L_0x00fd
            goto L_0x00fe
        L_0x00fd:
            r6 = r2
        L_0x00fe:
            r7.setIsLongpressEnabled(r6)
            r3.l0 = r7
            if (r12 == 0) goto L_0x010c
            com.inmobi.media.fb r5 = new com.inmobi.media.fb
            r5.<init>(r12)
            r3.O = r5
        L_0x010c:
            com.inmobi.media.Ea.a(r3, r13)
            com.inmobi.media.Sa r5 = new com.inmobi.media.Sa
            r5.<init>(r3)
            r3.J0 = r5
            com.inmobi.media.Ua r5 = new com.inmobi.media.Ua
            r5.<init>(r3)
            r3.K0 = r5
            com.inmobi.media.Ta r5 = new com.inmobi.media.Ta
            r5.<init>(r3)
            r3.L0 = r5
            boolean r5 = r3.H0
            if (r5 != 0) goto L_0x0135
            boolean r4 = com.inmobi.media.C6083y2.a((android.content.Context) r4)
            if (r4 == 0) goto L_0x012f
            goto L_0x0135
        L_0x012f:
            com.inmobi.media.Nd r4 = new com.inmobi.media.Nd
            r4.<init>(r2, r2, r2, r2)
            goto L_0x013c
        L_0x0135:
            com.inmobi.media.Nd r4 = new com.inmobi.media.Nd
            r5 = 44
            r4.<init>(r2, r5, r5, r2)
        L_0x013c:
            r3.M0 = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Ya.<init>(android.content.Context, byte, java.util.Set, java.lang.String, boolean, java.lang.String, long, com.inmobi.media.bb, com.inmobi.media.f5, int):void");
    }

    public static final void a(Ya ya, byte[] bArr, WatermarkData watermarkData) {
        C8255OooO0o0.OooOOO0(ya, "this$0");
        C8255OooO0o0.OooOOO0(bArr, "$overlayBytes");
        C8255OooO0o0.OooOOO0(watermarkData, "$watermarkData");
        if (!ya.N.get()) {
            C5810f5 f5Var = ya.i;
            if (f5Var != null) {
                String str = P0;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).c(str, "adding overlay to renderview");
            }
            Context context = ya.getContext();
            C8255OooO0o0.OooOO0o(context, "getContext(...)");
            FrameLayout a = Ad.a(context, bArr, watermarkData.getAlpha());
            C8255OooO0o0.OooOOO0(a, "overlayLayout");
            if (ya.getParent() != null) {
                ViewParent parent = ya.getParent();
                C8255OooO0o0.OooOO0O(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).addView(a, 0);
            }
            ya.getViewableAd().a((View) a, FriendlyObstructionPurpose.NOT_VISIBLE);
            ya.N.set(true);
        }
    }

    public static /* synthetic */ void getAdType$annotations() {
    }

    public static /* synthetic */ void getCloseAssetArea$annotations() {
    }

    public static /* synthetic */ void getImpressionType$annotations() {
    }

    public static /* synthetic */ void getMarkupType$annotations() {
    }

    public static /* synthetic */ void getMarkupTypeAdUnit$annotations() {
    }

    private final AdConfig.MraidConfig getMraidConfig() {
        AdConfig adConfig = this.q;
        if (adConfig != null) {
            return adConfig.getMraidConfig();
        }
        C8255OooO0o0.Ooooo00("mAdConfig");
        throw null;
    }

    public static /* synthetic */ void getPlacementType$annotations() {
    }

    public static /* synthetic */ void getViewState$annotations() {
    }

    private final int getVisibilityTrackingMinPercentage() {
        if (MimeTypes.BASE_TYPE_AUDIO.equals(getAdType())) {
            AdConfig adConfig = this.q;
            if (adConfig != null) {
                return adConfig.getViewability().getAudioImpressionMinPercentageViewed();
            }
            C8255OooO0o0.Ooooo00("mAdConfig");
            throw null;
        }
        AdConfig adConfig2 = this.q;
        if (adConfig2 != null) {
            return adConfig2.getViewability().getWebImpressionMinPercentageViewed();
        }
        C8255OooO0o0.Ooooo00("mAdConfig");
        throw null;
    }

    public static /* synthetic */ void getWindowInsetListener$annotations() {
    }

    public final void b() {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "destroyContainer "));
        }
        if (!this.D.get()) {
            if (!this.y) {
                this.y = true;
                return;
            }
            this.D.set(true);
            Pd pd = this.y0;
            if (pd != null) {
                pd.a();
            }
            Z2 z2 = this.I0;
            if (z2 != null) {
                z2.b();
            }
            this.G = true;
            this.K = -1;
            removeJavascriptInterface("sdkController");
            C5812f7 f7Var = this.p;
            if (f7Var != null) {
                S6 s6 = f7Var.d;
                if (s6 != null) {
                    s6.a();
                }
                f7Var.d = null;
                S6 s62 = f7Var.e;
                if (s62 != null) {
                    s62.a();
                }
                f7Var.e = null;
                S6 s63 = f7Var.f;
                if (s63 != null) {
                    s63.a();
                }
                f7Var.f = null;
            }
            this.k.clear();
            WeakReference weakReference = this.l;
            if (weakReference != null) {
                weakReference.clear();
            }
            C5923md mdVar = this.W;
            if (mdVar != null) {
                mdVar.e();
            }
            C5923md mdVar2 = this.W;
            if (mdVar2 != null) {
                mdVar2.a();
            }
            u();
            C5810f5 f5Var2 = this.i;
            if (f5Var2 != null) {
                String str2 = P0;
                ((C5825g5) f5Var2).a(str2, Wa.a(this, str2, "TAG", "stopTrackingAudioVolume "));
            }
            C5996s sVar = C5996s.a;
            C5996s.c(this.i, this.g0);
            setFriendlyViews((Map<View, ? extends FriendlyObstructionPurpose>) null);
            this.p0 = null;
            this.m = null;
            this.S = null;
            this.V = null;
            this.m0 = false;
            ViewParent parent = getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this);
                removeAllViews();
            }
            AdConfig adConfig = this.q;
            if (adConfig != null) {
                AdConfig.OmidConfig omidConfig = adConfig.getViewability().getOmidConfig();
                if (this.a0 && omidConfig.isOmidEnabled()) {
                    G9.a.getClass();
                    if (Omid.isActive()) {
                        new C5771cb(this, omidConfig.getWebViewRetainTime()).a();
                        return;
                    }
                }
                destroy();
                return;
            }
            C8255OooO0o0.Ooooo00("mAdConfig");
            throw null;
        }
    }

    public final void c(boolean z2) {
        AdQualityControl adQualityControl;
        Activity activity;
        AdQualityControl adQualityControl2;
        qd qdVar = z2 ? qd.VISIBLE : qd.HIDDEN;
        if (this.z != qdVar && !this.G) {
            this.z = qdVar;
            if (z2) {
                getListener().i(this);
            }
            C5810f5 f5Var = this.i;
            if (f5Var != null) {
                String str = P0;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).a(str, "fireViewableChange " + this + ' ' + z2);
            }
            b("window.mraidview.broadcastEvent('viewableChange'," + z2 + ");");
            C5925n0 n0Var = this.s0;
            if (n0Var != null) {
                qd qdVar2 = this.z;
                C8255OooO0o0.OooOOO0(qdVar2, "adViewableStatus");
                n0Var.h = qdVar2;
            }
            C5810f5 f5Var2 = this.i;
            if (f5Var2 != null) {
                String str2 = P0;
                StringBuilder a = C5871j6.a(str2, "TAG", "fireAQSession - ");
                a.append(getAdType());
                a.append(" type - sdk - ");
                a.append(Build.VERSION.SDK_INT);
                ((C5825g5) f5Var2).a(str2, a.toString());
            }
            if (!C8255OooO0o0.OooO0o(getAdType(), "int") || Build.VERSION.SDK_INT < 29 || (activity = (Activity) this.k.get()) == null) {
                C5925n0 n0Var2 = this.s0;
                if (n0Var2 == null) {
                    C8255OooO0o0.Ooooo00("adQualityManager");
                    throw null;
                } else if (!n0Var2.a()) {
                    n0Var2.a("session state invalid");
                } else {
                    n0Var2.a("session start trigger...");
                    n0Var2.c.set(true);
                    AdQualityControl adQualityControl3 = n0Var2.g;
                    if (adQualityControl3 != null && adQualityControl3.getTakeScreenshot() && (adQualityControl = n0Var2.g) != null) {
                        n0Var2.a(this, (long) (adQualityControl.getScreenshotDelayInSeconds() * ((float) 1000)), false, (La) null);
                    }
                }
            } else {
                C5925n0 n0Var3 = this.s0;
                if (n0Var3 == null) {
                    C8255OooO0o0.Ooooo00("adQualityManager");
                    throw null;
                } else if (!n0Var3.a()) {
                    n0Var3.a("session state invalid");
                } else {
                    n0Var3.a("session start trigger...");
                    n0Var3.c.set(true);
                    AdQualityControl adQualityControl4 = n0Var3.g;
                    if (adQualityControl4 != null && adQualityControl4.getTakeScreenshot() && (adQualityControl2 = n0Var3.g) != null) {
                        n0Var3.a(activity, (long) (adQualityControl2.getScreenshotDelayInSeconds() * ((float) 1000)), false, (La) null);
                    }
                }
            }
        }
    }

    public final void d(String str) {
        C5816fb fbVar = this.O;
        if (fbVar != null) {
            fbVar.b();
        }
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str2 = P0;
            ((C5825g5) f5Var).a(str2, Wa.a(this, str2, "TAG", "loadUrlInWebView "));
        }
        this.G = false;
        if (!this.D.get() && str != null) {
            loadUrl(str);
        }
    }

    public final void e(boolean z2) {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "processUseCustomCloseRequest " + this + ' ' + z2);
        }
        setUseCustomClose(z2);
        v();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x004b, code lost:
        r5 = r5.a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.inmobi.media.C5946o6 f() {
        /*
            r21 = this;
            r8 = r21
            com.inmobi.media.f5 r0 = r8.i
            if (r0 == 0) goto L_0x0015
            java.lang.String r1 = P0
            java.lang.String r2 = "TAG"
            java.lang.String r3 = "initLandingPageHandler "
            java.lang.String r2 = com.inmobi.media.Wa.a(r8, r1, r2, r3)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.a(r1, r2)
        L_0x0015:
            com.inmobi.media.p6 r2 = new com.inmobi.media.p6
            boolean r0 = r8.e
            java.lang.String r1 = r8.f
            com.inmobi.commons.core.configs.AdConfig r3 = r21.getAdConfig()
            boolean r3 = r3.isCCTEnabled()
            com.inmobi.commons.core.configs.AdConfig r4 = r21.getAdConfig()
            boolean r4 = r4.getPartialTabsEnabled()
            r2.<init>(r0, r1, r3, r4)
            com.inmobi.media.o6 r9 = new com.inmobi.media.o6
            android.content.Context r1 = r21.getContext()
            java.lang.String r0 = "getContext(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r0)
            com.inmobi.media.Pa r3 = r8.F0
            com.inmobi.media.Ra r4 = r8.E0
            boolean r0 = r8.e
            if (r0 == 0) goto L_0x0045
            r0 = 0
        L_0x0042:
            r6 = r0
            goto L_0x00b6
        L_0x0045:
            com.inmobi.media.u6 r0 = new com.inmobi.media.u6
            com.inmobi.media.bb r5 = r8.h
            if (r5 == 0) goto L_0x0055
            com.inmobi.media.Y r5 = r5.a
            if (r5 == 0) goto L_0x0055
            long r5 = r5.l()
        L_0x0053:
            r11 = r5
            goto L_0x0058
        L_0x0055:
            r5 = 0
            goto L_0x0053
        L_0x0058:
            java.lang.String r5 = r21.getImpressionId()
            java.lang.String r6 = ""
            if (r5 != 0) goto L_0x0062
            r13 = r6
            goto L_0x0063
        L_0x0062:
            r13 = r5
        L_0x0063:
            com.inmobi.media.bb r5 = r8.h
            if (r5 == 0) goto L_0x0074
            com.inmobi.media.Y r5 = r5.a
            if (r5 == 0) goto L_0x0074
            java.lang.String r5 = r5.m()
            if (r5 != 0) goto L_0x0072
            goto L_0x0074
        L_0x0072:
            r14 = r5
            goto L_0x0075
        L_0x0074:
            r14 = r6
        L_0x0075:
            com.inmobi.media.bb r5 = r8.h
            if (r5 == 0) goto L_0x0086
            com.inmobi.media.Y r5 = r5.a
            if (r5 == 0) goto L_0x0086
            java.lang.String r5 = r5.b()
            if (r5 != 0) goto L_0x0084
            goto L_0x0086
        L_0x0084:
            r15 = r5
            goto L_0x0087
        L_0x0086:
            r15 = r6
        L_0x0087:
            com.inmobi.media.bb r5 = r8.h
            if (r5 == 0) goto L_0x0093
            java.lang.String r7 = r5.f4466b
            if (r7 != 0) goto L_0x0090
            goto L_0x0093
        L_0x0090:
            r16 = r7
            goto L_0x0095
        L_0x0093:
            r16 = r6
        L_0x0095:
            if (r5 == 0) goto L_0x009c
            java.lang.String r7 = r5.e
            r17 = r7
            goto L_0x009e
        L_0x009c:
            r17 = r6
        L_0x009e:
            if (r5 == 0) goto L_0x00a2
            java.lang.String r6 = r5.c
        L_0x00a2:
            r18 = r6
            if (r5 == 0) goto L_0x00ab
            boolean r5 = r5.g
        L_0x00a8:
            r19 = r5
            goto L_0x00ad
        L_0x00ab:
            r5 = 0
            goto L_0x00a8
        L_0x00ad:
            java.lang.String r5 = r8.f
            r10 = r0
            r20 = r5
            r10.<init>(r11, r13, r14, r15, r16, r17, r18, r19, r20)
            goto L_0x0042
        L_0x00b6:
            com.inmobi.media.f5 r7 = r8.i
            r0 = r9
            r5 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Ya.f():com.inmobi.media.o6");
    }

    public final void g() {
        if (this.z0) {
            C5810f5 f5Var = this.i;
            if (f5Var != null) {
                String str = P0;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).a(str, "fireAdFailed " + this + " - Ad is already unloaded");
                return;
            }
            return;
        }
        this.n0 = true;
        C5816fb fbVar = this.O;
        if (fbVar != null) {
            Map a = fbVar.a();
            long j2 = fbVar.f4494b;
            ScheduledExecutorService scheduledExecutorService = Xc.a;
            a.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j2));
            C5862ic icVar = C5862ic.a;
            C5862ic.b("FireAdFailed", a, C5922mc.SDK);
        }
        getListener().g(this);
    }

    @NotNull
    public AdConfig getAdConfig() {
        AdConfig adConfig = this.q;
        if (adConfig != null) {
            return adConfig;
        }
        C8255OooO0o0.Ooooo00("mAdConfig");
        throw null;
    }

    @Nullable
    public final Z getAdPodHandler() {
        return this.V;
    }

    @NotNull
    public final C5925n0 getAdQualityManager() {
        C5925n0 n0Var = this.s0;
        if (n0Var != null) {
            return n0Var;
        }
        C8255OooO0o0.Ooooo00("adQualityManager");
        throw null;
    }

    @Nullable
    public String getAdType() {
        return this.P;
    }

    public final boolean getAllowAutoRedirection() {
        return this.U;
    }

    public final int getArea() {
        return getHeight() * getWidth();
    }

    @Nullable
    public final String getBeaconUrl() {
        return this.w0;
    }

    @NotNull
    public final Nd getCloseAssetArea() {
        return this.M0;
    }

    public final long getConfiguredArea() {
        return this.e0;
    }

    @NotNull
    public Context getContainerContext() {
        Activity activity = (Activity) this.k.get();
        if (activity != null) {
            return activity;
        }
        Context context = getContext();
        C8255OooO0o0.OooOO0o(context, "getContext(...)");
        return context;
    }

    @Nullable
    public final String getContentURL() {
        return this.c0;
    }

    @NotNull
    public final String getCreativeID() {
        String creativeId = getCreativeId();
        return creativeId == null ? "" : creativeId;
    }

    @Nullable
    public String getCreativeId() {
        return this.M;
    }

    @NotNull
    public final String getCurrentPosition() {
        JSONObject jSONObject = this.u;
        String jSONObject2 = jSONObject != null ? jSONObject.toString() : null;
        return jSONObject2 == null ? "" : jSONObject2;
    }

    @NotNull
    public final Object getCurrentPositionMonitor() {
        return this.F;
    }

    public final int getCurrentRenderingPodAdIndex() {
        Z z2 = this.V;
        if (z2 != null) {
            return ((Q0) z2).l(this);
        }
        return 0;
    }

    @Nullable
    public Object getDataModel() {
        return null;
    }

    @NotNull
    public final String getDefaultPosition() {
        JSONObject jSONObject = this.t;
        String jSONObject2 = jSONObject != null ? jSONObject.toString() : null;
        return jSONObject2 == null ? "" : jSONObject2;
    }

    @NotNull
    public final Object getDefaultPositionMonitor() {
        return this.E;
    }

    @Nullable
    public final S3 getEmbeddedBrowserJSCallbacks() {
        return this.p0;
    }

    @Nullable
    public Map<View, FriendlyObstructionPurpose> getFriendlyViews() {
        return this.Q;
    }

    @Nullable
    public final Activity getFullScreenActivity() {
        return (Activity) this.k.get();
    }

    @NotNull
    public C6052w getFullScreenEventsListener() {
        return this.J0;
    }

    @Nullable
    public String getImpressionId() {
        return this.d;
    }

    public final byte getImpressionType() {
        return this.j;
    }

    @NotNull
    public final String getLandingScheme() {
        return this.f;
    }

    @NotNull
    public final C5741ab getListener() {
        C5741ab abVar = this.m;
        if (abVar != null) {
            return abVar;
        }
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).c(str, Wa.a(this, str, "TAG", "listener getter "));
        }
        Ga ga = O0;
        this.m = ga;
        return ga;
    }

    @NotNull
    public String getMarkupType() {
        return this.D0;
    }

    @NotNull
    public final String getMarkupTypeAdUnit() {
        return this.D0;
    }

    @Nullable
    public final C5812f7 getMediaProcessor() {
        return this.p;
    }

    public final int getMinimumPixelsPainted() {
        return this.f0;
    }

    @NotNull
    public final String getMraidJsString() {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).c(str, Wa.a(this, str, "TAG", "mraidJsString getter "));
        }
        Context context = getContext();
        C8255OooO0o0.OooOO0o(context, "getContext(...)");
        String a = new U9(context, "mraid_js_store").a("mraid_js_string");
        if (a == null) {
            C5810f5 f5Var2 = this.i;
            if (f5Var2 != null) {
                String str2 = P0;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).a(str2, "Returning default Mraid Js string.");
            }
            return "var imIsObjValid=function(a){return\"undefined\"!=typeof a&&null!=a?!0:!1},EventListeners=function(a){this.event=a;this.count=0;var b=[];this.add=function(a){b.push(a);++this.count};this.remove=function(a){var f=!1,d=this;b=b.filter(function(b){if(b=b===a)--d.count,f=!0;return!b});return f};this.removeAll=function(){b=[];this.count=0};this.broadcast=function(a){b.forEach(function(f){try{f.apply({},a)}catch(b){}})};this.toString=function(){var c=[a,\":\"];b.forEach(function(a){c.push(\"|\",String(a),\"|\")});\nreturn c.join(\"\")}},InmobiObj=function(){this.listeners=[];this.addEventListener=function(a,b){try{if(imIsObjValid(b)&&imIsObjValid(a)){var c=this.listeners;c[a]||(c[a]=new EventListeners);c[a].add(b);\"micIntensityChange\"==a&&window.imraidview.startListeningMicIntensity();\"deviceMuted\"==a&&window.imraidview.startListeningDeviceMuteEvents();\"deviceVolumeChange\"==a&&window.imraidview.startListeningDeviceVolumeChange();\"volumeChange\"==a&&window.imraidview.startListeningVolumeChange();\"headphones\"==a&&\nwindow.imraidview.startListeningHeadphonePluggedEvents();\"backButtonPressed\"==a&&window.imraidview.startListeningForBackButtonPressedEvent();\"downloadStatusChanged\"==a&&window.imraidview.registerDownloaderCallbacks()}}catch(f){this.log(f)}};this.removeEventListener=function(a,b){if(imIsObjValid(a)){var c=this.listeners;imIsObjValid(c[a])&&(imIsObjValid(b)?c[a].remove(b):c[a].removeAll());\"micIntensityChange\"==a&&0==c[a].count&&window.imraidview.stopListeningMicIntensity();\"deviceMuted\"==a&&0==c[a].count&&\nwindow.imraidview.stopListeningDeviceMuteEvents();\"deviceVolumeChange\"==a&&0==c[a].count&&window.imraidview.stopListeningDeviceVolumeChange();\"volumeChange\"==a&&0==c[a].count&&window.imraidview.stopListeningVolumeChange();\"headphones\"==a&&0==c[a].count&&window.imraidview.stopListeningHeadphonePluggedEvents();\"backButtonPressed\"==a&&0==c[a].count&&window.imraidview.stopListeningForBackButtonPressedEvent();\"downloadStatusChanged\"==a&&0==c[a].count&&window.imraidview.unregisterDownloaderCallbacks()}};\nthis.broadcastEvent=function(a){if(imIsObjValid(a)){for(var b=Array(arguments.length),c=0;c<arguments.length;c++)b[c]=arguments[c];c=b.shift();try{this.listeners[c]&&this.listeners[c].broadcast(b)}catch(f){}}};this.sendSaveContentResult=function(a){if(imIsObjValid(a)){for(var b=Array(arguments.length),c=0;c<arguments.length;c++)if(2==c){var f=arguments[c],f=JSON.parse(f);b[c]=f}else b[c]=arguments[c];f=b[1];\"success\"!=f&&(c=b[0].substring(b[0].indexOf(\"_\")+1),imraid.saveContentIDMap[c]&&delete imraid.saveContentIDMap[c]);\nwindow.imraid.broadcastEvent(b[0],b[1],b[2])}}},__im__iosNativeMessageHandler=void 0;window.webkit&&(window.webkit.messageHandlers&&window.webkit.messageHandlers.nativeMessageHandler)&&(__im__iosNativeMessageHandler=window.webkit.messageHandlers.nativeMessageHandler);\nvar __im__iosNativeCall={nativeCallInFlight:!1,nativeCallQueue:[],executeNativeCall:function(a){this.nativeCallInFlight?this.nativeCallQueue.push(a):(this.nativeCallInFlight=!0,imIsObjValid(__im__iosNativeMessageHandler)?__im__iosNativeMessageHandler.postMessage(a):window.location=a)},nativeCallComplete:function(a){0==this.nativeCallQueue.length?this.nativeCallInFlight=!1:(a=this.nativeCallQueue.shift(),imIsObjValid(__im__iosNativeMessageHandler)?__im__iosNativeMessageHandler.postMessage(a):window.location=\na)}},IOSNativeCall=function(){this.urlScheme=\"\";this.executeNativeCall=function(a){if(imIsObjValid(__im__iosNativeMessageHandler)){f={};f.command=a;f.scheme=this.urlScheme;for(var b={},c=1;c<arguments.length;c+=2)d=arguments[c+1],null!=d&&(b[arguments[c]]=\"\"+d);f.params=b}else for(var f=this.urlScheme+\"://\"+a,d,b=!0,c=1;c<arguments.length;c+=2)d=arguments[c+1],null!=d&&(b?(f+=\"?\",b=!1):f+=\"&\",f+=arguments[c]+\"=\"+escape(d));__im__iosNativeCall.executeNativeCall(f);return\"OK\"};this.nativeCallComplete=\nfunction(a){__im__iosNativeCall.nativeCallComplete(a);return\"OK\"};this.updateKV=function(a,b){this[a]=b;var c=this.broadcastMap[a];c&&this.broadcastEvent(c,b)}};\n(function(){var a=window.mraidview={};a.orientationProperties={allowOrientationChange:!0,forceOrientation:\"none\",direction:\"right\"};var b=[],c=!1;a.detectAndBlockFraud=function(f){a.isPossibleFraud()&&a.fireRedirectFraudBeacon(f);return!1};a.popupBlocked=function(f){a.firePopupBlockedBeacon(f)};a.zeroPad=function(a){var c=\"\";10>a&&(c+=\"0\");return c+a};a.supports=function(a){console.log(\"bridge: supports (MRAID)\");if(\"string\"!=typeof a)window.mraid.broadcastEvent(\"error\",\"Supports method expects string parameter\",\n\"supports\");else return\"false\"!=sdkController.supports(\"window.mraidview\",a)};a.useCustomClose=function(a){try{sdkController.useCustomClose(\"window.mraidview\",a)}catch(c){imraidview.showAlert(\"use CustomClose: \"+c)}};a.close=function(){try{sdkController.close(\"window.mraidview\")}catch(a){imraidview.showAlert(\"close: \"+a)}};a.stackCommands=function(a,d){c?b.push(a):(eval(a),d&&(c=!0))};a.setOrientationProperties=function(f){try{f?(\"undefined\"!=typeof f.allowOrientationChange&&(a.orientationProperties.allowOrientationChange=\nf.allowOrientationChange),\"undefined\"!=typeof f.forceOrientation&&(a.orientationProperties.forceOrientation=f.forceOrientation)):f=null,sdkController.setOrientationProperties(\"window.mraidview\",a.stringify(a.orientationProperties))}catch(c){imraidview.showAlert(\"setOrientationProperties: \"+c+\", props = \"+f)}};a.getOrientationProperties=function(){return{forceOrientation:a.orientationProperties.forceOrientation,allowOrientationChange:a.orientationProperties.allowOrientationChange}};a.resizeProps=null;\na.open=function(a){\"undefined\"==typeof a&&(a=null);try{sdkController.open(\"window.mraidview\",a)}catch(c){imraidview.showAlert(\"open: \"+c)}};a.getScreenSize=function(){try{return eval(\"(\"+sdkController.getScreenSize(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getScreenSize: \"+a)}};a.getMaxSize=function(){try{return eval(\"(\"+sdkController.getMaxSize(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getMaxSize: \"+a)}};a.getCurrentPosition=function(){try{return eval(\"(\"+sdkController.getCurrentPosition(\"window.mraidview\")+\n\")\")}catch(a){imraidview.showAlert(\"getCurrentPosition: \"+a)}};a.getDefaultPosition=function(){try{return eval(\"(\"+sdkController.getDefaultPosition(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getDefaultPosition: \"+a)}};a.getState=function(){try{return String(sdkController.getState(\"window.mraidview\"))}catch(a){imraidview.showAlert(\"getState: \"+a)}};a.isViewable=function(){if(imraidview.fallbackViewabilityEnabled())return imraidview.checkFallbackViewable();try{return sdkController.isViewable(\"window.mraidview\")}catch(a){imraidview.showAlert(\"isViewable: \"+\na)}};a.getPlacementType=function(){return sdkController.getPlacementType(\"window.mraidview\")};a.close=function(){try{sdkController.close(\"window.mraidview\")}catch(a){imraidview.showAlert(\"close: \"+a)}};\"function\"!=typeof String.prototype.startsWith&&(String.prototype.startsWith=function(a){return 0==this.indexOf(a)});a.playVideo=function(a){var c=\"\";null!=a&&(c=a);try{sdkController.playVideo(\"window.mraidview\",c)}catch(b){imraidview.showAlert(\"playVideo: \"+b)}};a.stringify=function(c){if(\"undefined\"===\ntypeof JSON){var b=\"\",e;if(\"undefined\"==typeof c.length)return a.stringifyArg(c);for(e=0;e<c.length;e++)0<e&&(b+=\",\"),b+=a.stringifyArg(c[e]);return b+\"]\"}return JSON.stringify(c)};a.stringifyArg=function(a){var c,b,g;b=typeof a;c=\"\";if(\"number\"===b||\"boolean\"===b)c+=args;else if(a instanceof Array)c=c+\"[\"+a+\"]\";else if(a instanceof Object){b=!0;c+=\"{\";for(g in a)null!==a[g]&&(b||(c+=\",\"),c=c+'\"'+g+'\":',b=typeof a[g],c=\"number\"===b||\"boolean\"===b?c+a[g]:\"function\"===typeof a[g]?c+'\"\"':a[g]instanceof\nObject?c+this.stringify(args[i][g]):c+'\"'+a[g]+'\"',b=!1);c+=\"}\"}else a=a.replace(/\\\\/g,\"\\\\\\\\\"),a=a.replace(/\"/g,'\\\\\"'),c=c+'\"'+a+'\"';imraidview.showAlert(\"json:\"+c);return c};getPID=function(a){var c=\"\";null!=a&&(\"undefined\"!=typeof a.id&&null!=a.id)&&(c=a.id);return c};a.storePicture=function(c){console.log(\"bridge: storePicture\");if(\"string\"!=typeof c)window.mraid.broadcastEvent(\"error\",\"storePicture method expects url as string parameter\",\"storePicture\");else{if(a.supports(\"storePicture\"))return!window.confirm(\"Do you want to download the file?\")?\n(window.mraid.broadcastEvent(\"error\",\"Store picture on \"+c+\" was cancelled by user.\",\"storePicture\"),!1):sdkController.storePicture(\"window.mraidview\",c);window.mraid.broadcastEvent(\"error\",\"Store picture on \"+c+\" was cancelled because it is unsupported in this device/app.\",\"storePicture\")}};a.fireMediaTrackingEvent=function(a,c){};a.fireMediaErrorEvent=function(a,c){};a.fireMediaTimeUpdateEvent=function(a,c,b){};a.fireMediaCloseEvent=function(a,c,b){};a.fireMediaVolumeChangeEvent=function(a,c,b){};\na.broadcastEvent=function(){window.mraid.broadcastEvent.apply(window.mraid,arguments)};a.unload=function(){try{sdkController.unload(\"window.mraidview\")}catch(a){}};a.getCurrentAppOrientation=function(){var c;switch(a.orientation){case 0:case 180:c=\"portrait\";break;case 90:case 270:c=\"landscape\";break;default:c=\"none\"}return{orientation:c,locked:!1}};a.expand=function(a){try{\"undefined\"==typeof a&&(a=null),sdkController.expand(\"window.mraidview\",a)}catch(c){imraidview.showAlert(\"executeNativeExpand: \"+\nc+\", URL = \"+a)}};a.setExpandProperties=function(c){try{c?this.props=c:c=null;if(\"undefined\"!=typeof c.lockOrientation&&null!=c.lockOrientation&&\"undefined\"!=typeof c.orientation&&null!=c.orientation){var b={};b.allowOrientationChange=!c.lockOrientation;b.forceOrientation=c.orientation;a.setOrientationProperties(b)}sdkController.setExpandProperties(\"window.mraidview\",a.stringify(c))}catch(e){imraidview.showAlert(\"executeNativesetExpandProperties: \"+e+\", props = \"+c)}};a.getExpandProperties=function(){try{return eval(\"(\"+\nsdkController.getExpandProperties(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getExpandProperties: \"+a)}};a.resizeProps=null;a.setResizeProperties=function(c){var b,e;try{b=parseInt(c.width);e=parseInt(c.height);if(isNaN(b)||isNaN(e)||1>b||1>e)throw\"Invalid\";c.width=b;c.height=e;a.resizeProps=c;sdkController.setResizeProperties(\"window.mraidview\",a.stringify(c))}catch(g){window.mraid.broadcastEvent(\"error\",\"Invalid properties.\",\"setResizeProperties\")}};a.getResizeProperties=function(){try{return eval(\"(\"+\nsdkController.getResizeProperties(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getResizeProperties: \"+a)}};a.resize=function(){if(null==a.resizeProps)window.mraid.broadcastEvent(\"error\",\"Valid resize dimensions must be provided before calling resize\",\"resize\");else try{sdkController.resize(\"window.mraidview\")}catch(c){imraidview.showAlert(\"resize called in bridge\")}}})();\n(function(){var a=window.mraid=new InmobiObj,b=window.mraidview,c=!1;b.isAdShownToUser=!1;b.onUserInteraction=function(){imraidview.onUserInteraction();c=!0};b.isPossibleFraud=function(){return a.supports(\"redirectFraudDetection\")&&(!b.isAdShownToUser||!c)};b.fireRedirectFraudBeacon=function(a){if(\"undefined\"!=typeof inmobi&&inmobi.recordEvent){var c={};c.trigger=a;c.isAdShown=b.isAdShownToUser.toString();inmobi.recordEvent(135,c)}};b.getSdkVersionInt=function(){for(var a=imraid.getSdkVersion().split(\".\"),\nc=a.length,b=\"\",g=0;g<c;g++)b+=a[g];return parseInt(b)};b.firePopupBlockedBeacon=function(a){if(\"undefined\"!=typeof inmobi&&inmobi.recordEvent){var c={};c.trigger=a;inmobi.recordEvent(136,c)}};window.onbeforeunload=function(){b.detectAndBlockFraud(\"redirect\")};a.addEventListener(\"viewableChange\",function(a){a&&!b.isAdShownToUser&&(b.isAdShownToUser=!0)});a.useCustomClose=b.useCustomClose;a.close=b.close;a.getExpandProperties=function(){if(1083<=b.getSdkVersionInt())return window.mraid.broadcastEvent(\"error\",\n\"Method not supported\",\"getExpandProperties\"),null;window.mraid.broadcastEvent(\"error\",\"MRAID getExpandProperties is deprecated\",\"getExpandProperties\");return b.getExpandProperties()};a.setExpandProperties=function(c){1083<=b.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"setExpandProperties\"):(\"undefined\"!=typeof c&&(\"useCustomClose\"in c&&\"undefined\"!=typeof a.getState()&&\"expanded\"!=a.getState())&&a.useCustomClose(c.useCustomClose),window.mraid.broadcastEvent(\"error\",\n\"MRAID setExpandProperties is deprecated\",\"setExpandProperties\"),b.setExpandProperties(c))};a.getResizeProperties=function(){if(1083<=b.getSdkVersionInt())return window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"getResizeProperties\"),null;window.mraid.broadcastEvent(\"error\",\"MRAID getResizeProperties is deprecated\",\"getResizeProperties\");return b.getResizeProperties()};a.setResizeProperties=function(a){1083<=b.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"Method not supported\",\n\"setResizeProperties\"):(window.mraid.broadcastEvent(\"error\",\"MRAID setResizeProperties is deprecated\",\"setResizeProperties\"),b.setResizeProperties(a))};a.getOrientationProperties=b.getOrientationProperties;a.setOrientationProperties=b.setOrientationProperties;a.expand=function(a){try{1083<=b.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"expand\"):(window.mraid.broadcastEvent(\"error\",\"MRAID expand is deprecated\",\"expand\"),b.expand(a))}catch(c){window.mraid.broadcastEvent(\"error\",\n\"error\",\"expand\")}};a.getMaxSize=b.getMaxSize;a.getState=b.getState;a.isViewable=b.isViewable;a.createCalendarEvent=function(a){window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"createCalendarEvent\")};a.open=function(c){b.detectAndBlockFraud(\"mraid.open\")||(\"string\"!=typeof c?a.broadcastEvent(\"error\",\"URL is required.\",\"open\"):b.open(c))};a.resize=function(){try{1083<=b.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"MRAID resize not supported\",\"resize\"):(window.mraid.broadcastEvent(\"error\",\n\"MRAID resize is deprecated\",\"resize\"),b.expand())}catch(a){window.mraid.broadcastEvent(\"error\",\"error\",\"expand\")}};a.getVersion=function(){return\"3.0\"};a.getPlacementType=b.getPlacementType;a.playVideo=function(a){b.playVideo(a)};a.getScreenSize=b.getScreenSize;a.getCurrentPosition=b.getCurrentPosition;a.getDefaultPosition=b.getDefaultPosition;a.supports=function(a){return b.supports(a)};a.storePicture=function(c){\"string\"!=typeof c?a.broadcastEvent(\"error\",\"Request must specify a valid URL\",\"storePicture\"):\nb.storePicture(c)};a.unload=function(){b.unload()};a.getCurrentAppOrientation=b.getCurrentAppOrientation;a.getLocation=function(){return null};a.getAudioVolume=b.getAudioVolume})();\n(function(){var a=window.imraidview={},b=!1;a.setOrientationProperties=function(c){try{c?(\"undefined\"!=typeof c.allowOrientationChange&&(mraidview.orientationProperties.allowOrientationChange=c.allowOrientationChange),\"undefined\"!=typeof c.forceOrientation&&(mraidview.orientationProperties.forceOrientation=c.forceOrientation),\"undefined\"!=typeof c.direction&&(mraidview.orientationProperties.direction=c.direction)):c=null,sdkController.setOrientationProperties(\"window.imraidview\",mraidview.stringify(mraidview.orientationProperties))}catch(b){a.showAlert(\"setOrientationProperties: \"+\nb+\", props = \"+c)}};a.getOrientationProperties=function(){return mraidview.orientationProperties};a.firePostStatusEvent=function(a){window.imraid.broadcastEvent(\"postStatus\",a)};a.fireMediaTrackingEvent=function(a,b){var d={};d.name=a;var e=\"inmobi_media_\"+a;\"undefined\"!=typeof b&&(null!=b&&\"\"!=b)&&(e=e+\"_\"+b);window.imraid.broadcastEvent(e,d)};a.fireMediaErrorEvent=function(a,b){var d={name:\"error\"};d.code=b;var e=\"inmobi_media_\"+d.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(e=e+\"_\"+a);window.imraid.broadcastEvent(e,\nd)};a.fireMediaTimeUpdateEvent=function(a,b,d){var e={name:\"timeupdate\",target:{}};e.target.currentTime=b;e.target.duration=d;b=\"inmobi_media_\"+e.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,e)};a.saveContent=function(a,b,d){window.imraid.addEventListener(\"saveContent_\"+a,d);sdkController.saveContent(\"window.imraidview\",a,b)};a.cancelSaveContent=function(a){sdkController.cancelSaveContent(\"window.imraidview\",a)};a.disableCloseRegion=function(a){sdkController.disableCloseRegion(\"window.imraidview\",\na)};a.fireGalleryImageSelectedEvent=function(a,b,d){var e=new Image;e.src=\"data:image/jpeg;base64,\"+a;e.width=b;e.height=d;window.imraid.broadcastEvent(\"galleryImageSelected\",e)};a.fireCameraPictureCatpturedEvent=function(a,b,d){var e=new Image;e.src=\"data:image/jpeg;base64,\"+a;e.width=b;e.height=d;window.imraid.broadcastEvent(\"cameraPictureCaptured\",e)};a.fireMediaCloseEvent=function(a,b,d){var e={name:\"close\"};e.viaUserInteraction=b;e.target={};e.target.currentTime=d;b=\"inmobi_media_\"+e.name;\"undefined\"!=\ntypeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,e)};a.fireMediaVolumeChangeEvent=function(a,b,d){var e={name:\"volumechange\",target:{}};e.target.volume=b;e.target.muted=d;b=\"inmobi_media_\"+e.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,e)};a.fireDeviceMuteChangeEvent=function(a){window.imraid.broadcastEvent(\"deviceMuted\",a)};a.fireDeviceVolumeChangeEvent=function(a){window.imraid.broadcastEvent(\"deviceVolumeChange\",a)};a.fireHeadphonePluggedEvent=\nfunction(a){window.imraid.broadcastEvent(\"headphones\",a)};a.showAlert=function(a){sdkController.showAlert(\"window.imraidview\",a)};a.openExternal=function(c,b){try{600<=getSdkVersionInt()?sdkController.openExternal(\"window.imraidview\",c,b):sdkController.openExternal(\"window.imraidview\",c)}catch(d){a.showAlert(\"openExternal: \"+d)}};a.log=function(c){try{sdkController.log(\"window.imraidview\",c)}catch(b){a.showAlert(\"log: \"+b)}};a.getPlatform=function(){return\"android\"};a.asyncPing=function(c){try{sdkController.asyncPing(\"window.imraidview\",\nc)}catch(b){a.showAlert(\"asyncPing: \"+b)}};a.startListeningDeviceMuteEvents=function(){sdkController.registerDeviceMuteEventListener(\"window.imraidview\")};a.stopListeningDeviceMuteEvents=function(){sdkController.unregisterDeviceMuteEventListener(\"window.imraidview\")};a.startListeningDeviceVolumeChange=function(){sdkController.registerDeviceVolumeChangeEventListener(\"window.imraidview\")};a.stopListeningDeviceVolumeChange=function(){sdkController.unregisterDeviceVolumeChangeEventListener(\"window.imraidview\")};\na.startListeningHeadphonePluggedEvents=function(){sdkController.registerHeadphonePluggedEventListener(\"window.imraidview\")};a.stopListeningHeadphonePluggedEvents=function(){sdkController.unregisterHeadphonePluggedEventListener(\"window.imraidview\")};getSdkVersionInt=function(){for(var c=a.getSdkVersion().split(\".\"),b=c.length,d=\"\",e=0;e<b;e++)d+=c[e];return parseInt(d)};a.getSdkVersionInt=getSdkVersionInt;a.getSdkVersion=function(){return window._im_imaiview.getSdkVersion()};a.supports=function(a){console.log(\"bridge: supports (IMRAID)\");\nif(\"string\"!=typeof a)window.imraid.broadcastEvent(\"error\",\"Supports method expects string parameter\",\"supports\");else return\"false\"!=sdkController.supports(\"window.imraidview\",a)};a.postToSocial=function(c,b,d,e){window.imraid.broadcastEvent(\"error\",\"Method not supported\",\"postToSocial\");a.log(\"Method postToSocial not supported\")};a.incentCompleted=function(a){if(\"object\"!=typeof a||null==a)sdkController.incentCompleted(\"window.imraidview\",null);else try{sdkController.incentCompleted(\"window.imraidview\",\nJSON.stringify(a))}catch(b){sdkController.incentCompleted(\"window.imraidview\",null)}};a.getOrientation=function(){try{return String(sdkController.getOrientation(\"window.imraidview\"))}catch(c){a.showAlert(\"getOrientation: \"+c)}};a.acceptAction=function(c){try{sdkController.acceptAction(\"window.imraidview\",mraidview.stringify(c))}catch(b){a.showAlert(\"acceptAction: \"+b+\", params = \"+c)}};a.rejectAction=function(c){try{sdkController.rejectAction(\"window.imraidview\",mraidview.stringify(c))}catch(b){a.showAlert(\"rejectAction: \"+\nb+\", params = \"+c)}};a.updateToPassbook=function(c){window.imraid.broadcastEvent(\"error\",\"Method not supported\",\"updateToPassbook\");a.log(\"Method not supported\")};a.isDeviceMuted=function(){return\"false\"!=sdkController.isDeviceMuted(\"window.imraidview\")};a.getDeviceVolume=function(){return 603>=getSdkVersionInt()?-1:sdkController.getDeviceVolume(\"window.imraidview\")};a.isHeadPhonesPlugged=function(){return\"false\"!=sdkController.isHeadphonePlugged(\"window.imraidview\")};a.sendSaveContentResult=function(){window.imraid.sendSaveContentResult.apply(window.imraid,\narguments)};a.broadcastEvent=function(){window.imraid.broadcastEvent.apply(window.imraid,arguments)};a.disableBackButton=function(a){void 0==a||\"boolean\"!=typeof a?console.log(\"disableBackButton called with invalid params\"):sdkController.disableBackButton(\"window.imraidview\",a)};a.isBackButtonDisabled=function(){return sdkController.isBackButtonDisabled(\"window.imraidview\")};a.startListeningForBackButtonPressedEvent=function(){sdkController.registerBackButtonPressedEventListener(\"window.imraidview\")};\na.stopListeningForBackButtonPressedEvent=function(){sdkController.unregisterBackButtonPressedEventListener(\"window.imraidview\")};a.hideStatusBar=function(){};a.setOpaqueBackground=function(){};a.startDownloader=function(a,b,d){682<=getSdkVersionInt()&&sdkController.startDownloader(\"window.imraidview\",a,b,d)};a.registerDownloaderCallbacks=function(){682<=getSdkVersionInt()&&sdkController.registerDownloaderCallbacks(\"window.imraidview\")};a.unregisterDownloaderCallbacks=function(){682<=getSdkVersionInt()&&\nsdkController.unregisterDownloaderCallbacks(\"window.imraidview\")};a.getDownloadProgress=function(){return 682<=getSdkVersionInt()?sdkController.getDownloadProgress(\"window.imraidview\"):-1};a.getDownloadStatus=function(){return 682<=getSdkVersionInt()?sdkController.getDownloadStatus(\"window.imraidview\"):-1};a.fireEvent=function(a){700<=getSdkVersionInt()&&(\"fireSkip\"===a?sdkController.fireSkip(\"window.imraidview\"):\"fireComplete\"===a?sdkController.fireComplete(\"window.imraidview\"):\"showEndCard\"===a&&\nsdkController.showEndCard(\"window.imraidview\"))};a.saveBlob=function(a){700<=getSdkVersionInt()&&sdkController.saveBlob(\"window.imraidview\",a)};a.getBlob=function(a,b){700<=getSdkVersionInt()&&sdkController.getBlob(a,b)};a.setCloseEndCardTracker=function(a){700<=getSdkVersionInt()&&sdkController.setCloseEndCardTracker(\"window.imraidview\",a)};a.getRenderableAdIndexes=function(){try{if(917<=getSdkVersionInt())return sdkController.getRenderableAdIndexes(\"window.imraidview\")}catch(a){}return\"[]\"};a.getCurrentRenderingIndex=\nfunction(){try{if(917<=getSdkVersionInt())return sdkController.getCurrentRenderingIndex(\"window.imraidview\")}catch(a){}return-1};a.showAd=function(a){try{917<=getSdkVersionInt()&&sdkController.showAd(\"window.imraidview\",a)}catch(b){}};a.timeSinceShow=function(){try{if(917<=getSdkVersionInt())return sdkController.timeSinceShow(\"window.imraidview\")}catch(a){}return-1};a.getShowTimeStamp=function(){try{if(917<=getSdkVersionInt())return sdkController.getShowTimeStamp(\"window.imraidview\")}catch(a){}return-1};\na.closeAll=function(){try{917<=getSdkVersionInt()&&sdkController.closeAll(\"window.imraidview\")}catch(a){}};a.loadAd=function(a){try{917<=getSdkVersionInt()&&sdkController.loadAd(\"window.imraidview\",a)}catch(b){}};a.setAdContext=function(a){try{917<=getSdkVersionInt()&&sdkController.setAdContext(\"window.imraidview\",a)}catch(b){}};a.getAdContext=function(){try{if(917<=getSdkVersionInt())return sdkController.getAdContext(\"window.imraidview\")}catch(a){}return\"\"};a.openWithoutTracker=function(a){try{\"undefined\"==\ntypeof a&&(a=null),sdkController.openWithoutTracker(\"window.imraidview\",a)}catch(b){}};a.impressionRendered=function(){window.imraid.broadcastEvent(\"impressionRendered\")};a.customExpandInNative=function(a,b,d){try{void 0==a||\"string\"!=typeof a?console.log(\"url called with invalid params\"):void 0==b||\"number\"!=typeof b?console.log(\"screenPercentage called with invalid params\"):void 0==d||\"boolean\"!=typeof d?console.log(\"hideCloseButton called with invalid params\"):sdkController.customExpandInNative(\"window.imraidview\",\na,b,d)}catch(e){}};a.customExpand=function(b,f,d,e,g){try{void 0==d||\"number\"!=typeof d?console.log(\"screenPercentage called with invalid params\"):void 0==f||\"number\"!=typeof f?console.log(\"inputType called with invalid params\"):void 0==e||\"boolean\"!=typeof e?console.log(\"topNavBarVisible called with invalid params\"):void 0==g||\"boolean\"!=typeof g?console.log(\"bottomNavBarVisible called with invalid params\"):sdkController.customExpand(\"window.imraidview\",b,f,d,e,g)}catch(h){a.showAlert(\"executeNativeCustomExpand: \"+\nh+\", input = \"+b+\", inputType = \"+f+\", screenPercentage = \"+d+\", bottomNavBarVisible = \"+g+\", topNavBarVisible = \"+e)}};a.closeCustomExpand=function(){try{sdkController.closeCustomExpand(\"window.imraidview\")}catch(a){}};a.onGestureDetected=function(a,b){window.imraid.broadcastEvent(\"onGestureDetected\",a,b)};a.onUserLandingCompleted=function(){window.imraid.broadcastEvent(\"onUserLandingCompleted\")};a.onUserInteraction=function(){window.imraid.broadcastEvent(\"onUserInteraction\")};a.impressionFired=\nfunction(){try{sdkController.impressionFired(\"window.imraidview\")}catch(a){}};a.getMaxDeviceVolume=function(){try{return sdkController.getMaxDeviceVolume(\"window.imraidview\")}catch(a){return 15}};a.zoom=function(a){try{sdkController.zoom(\"window.imraidview\",a)}catch(b){}};a.onAudioStateChanged=function(a){try{sdkController.onAudioStateChanged(\"window.imraidview\",a)}catch(b){}};a.submitAdReport=function(a){try{sdkController.submitAdReport(\"window.imraidview\",void 0!=a.adQualityUrl?a.adQualityUrl:null,\nvoid 0!=a.enableUserAdReportScreenshot?a.enableUserAdReportScreenshot:null,void 0!=a.templateInfo?a.templateInfo:null)}catch(b){}};a.logTelemetryEvent=function(a){try{var b=void 0!=a.eventType?a.eventType:null,d=void 0!=a.payload?a.payload:null;a=null;null!=d&&(a=mraidview.stringify(d));sdkController.logTelemetryEvent(\"window.imraidview\",b,a)}catch(e){}};a.onUserAudioMuteInteraction=function(a){try{sdkController.onUserAudioMuteInteraction(\"window.imraidview\",a)}catch(b){}};a.enableFallbackViewabilityFunctionality=\nfunction(){b=!0;a.checkFallbackViewable()&&window.mraid.broadcastEvent(\"viewableChange\",!0);mraid.addEventListener(\"sizeChange\",function(){window.mraid.broadcastEvent(\"viewableChange\",a.checkFallbackViewable())})};a.checkFallbackViewable=function(){try{var b=mraidview.getCurrentPosition(),f=b.height;return 40<=b.width&&40<=f?!0:!1}catch(d){a.showAlert(\"checkFallbackViewable: \"+d)}};a.fallbackViewabilityEnabled=function(){return b};a.getSafeArea=function(){try{return JSON.parse(sdkController.getSafeArea(\"window.imraidview\"))}catch(a){return null}}})();\n(function(){var a=window.imraid=new InmobiObj,b=window.imraidview;a.getOrientation=b.getOrientation;a.setOrientationProperties=b.setOrientationProperties;a.getOrientationProperties=b.getOrientationProperties;a.saveContentIDMap={};a.saveContent=function(c,d,e){var g=arguments.length,h,k=null;if(3>g){if(\"function\"===typeof arguments[g-1])h=arguments[g-1];else return;k={reason:1}}else a.saveContentIDMap[c]&&(h=arguments[2],k={reason:11,url:arguments[1]});\"function\"!==!h&&(k?(window.imraid.addEventListener(\"saveContent_failed_\"+\nc,h),window.imraid.sendSaveContentResult(\"saveContent_failed_\"+c,\"failed\",JSON.stringify(k))):(a.removeEventListener(\"saveContent_\"+c),a.saveContentIDMap[c]=!0,b.saveContent(c,d,e)))};a.cancelSaveContent=function(a){b.cancelSaveContent(a)};a.asyncPing=function(c){\"string\"!=typeof c?a.broadcastEvent(\"error\",\"URL is required.\",\"asyncPing\"):b.asyncPing(c)};a.disableCloseRegion=b.disableCloseRegion;a.getSdkVersion=b.getSdkVersion;a.log=function(c){\"undefined\"==typeof c?a.broadcastEvent(\"error\",\"message is required.\",\n\"log\"):\"string\"==typeof c?b.log(c):b.log(JSON.stringify(c))};a.getInMobiAIVersion=function(){return\"2.0\"};a.getVendorName=function(){return\"inmobi\"};a.openExternal=function(a,c){console.log(\"openExternal is deprecated, will be removed in future version\");mraidview.detectAndBlockFraud(\"imraid.openExternal\")||b.openExternal(a,c)};a.updateToPassbook=function(c){mraidview.detectAndBlockFraud(\"imraid.updateToPassbook\")||(\"string\"!=typeof c?a.broadcastEvent(\"error\",\"Request must specify a valid URL\",\"updateToPassbook\"):\nb.updateToPassbook(c))};a.postToSocial=function(a,c,e,g){mraidview.detectAndBlockFraud(\"imraid.postToSocial\")||b.postToSocial(a,c,e,g)};a.getPlatform=b.getPlatform;a.incentCompleted=b.incentCompleted;a.loadSKStore=b.loadSKStore;a.showSKStore=function(a){mraidview.detectAndBlockFraud(\"imraid.showSKStore\")||b.showSKStore(a)};a.skoverlay=b.skoverlay;a.skoverlayWithSkan=b.skoverlayWithSkan;a.zoom=b.zoom;a.dismissSKOverlay=b.dismissSKOverlay;a.supports=function(a){return b.supports(a)};a.isDeviceMuted=\nfunction(){return!imIsObjValid(a.listeners.deviceMuted)?-1:b.isDeviceMuted()};a.isHeadPhonesPlugged=function(){return!imIsObjValid(a.listeners.headphones)?!1:b.isHeadPhonesPlugged()};a.getDeviceVolume=function(){return b.getDeviceVolume()};a.setDeviceVolume=function(a){b.setDeviceVolume(a)};a.hideStatusBar=function(){b.hideStatusBar()};a.setOpaqueBackground=function(){b.setOpaqueBackground()};a.getRenderableAdIndexes=b.getRenderableAdIndexes;a.getCurrentRenderingIndex=b.getCurrentRenderingIndex;a.showAd=\nb.showAd;a.timeSinceShow=b.timeSinceShow;a.closeAll=b.closeAll;a.loadAd=b.loadAd;a.setAdContext=b.setAdContext;a.getAdContext=b.getAdContext;a.getShowTimeStamp=b.getShowTimeStamp;a.disableBackButton=b.disableBackButton;a.isBackButtonDisabled=b.isBackButtonDisabled;a.startDownloader=b.startDownloader;a.getDownloadProgress=b.getDownloadProgress;a.getDownloadStatus=b.getDownloadStatus;a.fireEvent=b.fireEvent;a.saveBlob=b.saveBlob;a.getBlob=b.getBlob;a.setCloseEndCardTracker=b.setCloseEndCardTracker;\na.openWithoutTracker=b.openWithoutTracker;a.impressionRendered=b.impressionRendered;a.onGestureDetected=b.onGestureDetected;a.onUserLandingCompleted=b.onUserLandingCompleted;a.customExpand=b.customExpand;a.closeCustomExpand=b.closeCustomExpand;a.customExpandInNative=b.customExpandInNative;a.impressionFired=b.impressionFired;a.getImraidVersion=b.getImraidVersion;a.getMaxDeviceVolume=b.getMaxDeviceVolume;a.onAudioStateChanged=b.onAudioStateChanged;a.onUserAudioMuteInteraction=b.onUserAudioMuteInteraction;\na.submitAdReport=b.submitAdReport;a.enableFallbackViewabilityFunctionality=b.enableFallbackViewabilityFunctionality;a.logTelemetryEvent=b.logTelemetryEvent;a.getSafeArea=b.getSafeArea;a.onReceviedSKANCallback=b.onReceviedSKANCallback;a.getOpenMode=b.getOpenMode;try{a.addEventListener(\"onUserLandingCompleted\",function(){1080>b.getSdkVersionInt()&&a.broadcastEvent(\"onUserLandingInitialized\")})}catch(c){}})();\n(function(){var a=window._im_imaiview={ios:{}};window.imaiview=a;a.broadcastEvent=function(){for(var a=Array(arguments.length),c=0;c<arguments.length;c++)a[c]=arguments[c];c=a.shift();try{window.mraid.broadcastEvent(c,a)}catch(f){}};a.getPlatform=function(){return\"android\"};a.getPlatformVersion=function(){return sdkController.getPlatformVersion(\"window.imaiview\")};a.log=function(a){sdkController.log(\"window.imaiview\",a)};a.openEmbedded=function(a){sdkController.openEmbedded(\"window.imaiview\",a)};\na.openExternal=function(a,c){600<=getSdkVersionInt()?sdkController.openExternal(\"window.imaiview\",a,c):sdkController.openExternal(\"window.imaiview\",a)};a.ping=function(a,c){sdkController.ping(\"window.imaiview\",a,c)};a.pingInWebView=function(a,c){sdkController.pingInWebView(\"window.imaiview\",a,c)};a.getSdkVersion=function(){try{var a=sdkController.getSdkVersion(\"window.imaiview\");if(\"string\"==typeof a&&null!=a)return a}catch(c){return\"3.7.0\"}};a.onUserInteraction=function(a){if(\"object\"!=typeof a||\nnull==a)sdkController.onUserInteraction(\"window.imaiview\",null);else try{sdkController.onUserInteraction(\"window.imaiview\",JSON.stringify(a))}catch(c){sdkController.onUserInteraction(\"window.imaiview\",null)}};a.fireAdReady=function(){sdkController.fireAdReady(\"window.imaiview\")};a.fireAdFailed=function(){sdkController.fireAdFailed(\"window.imaiview\")};a.broadcastEvent=function(){window.imai.broadcastEvent.apply(window.imai,arguments)}})();\n(function(){var a=window._im_imaiview;window._im_imai=new InmobiObj;window._im_imai.ios=new InmobiObj;var b=window._im_imai;window.imai=window._im_imai;b.matchString=function(a,b){if(\"string\"!=typeof a||null==a||null==b)return-1;var d=-1;try{d=a.indexOf(b)}catch(e){}return d};b.isHttpUrl=function(a){return\"string\"!=typeof a||null==a?!1:0==b.matchString(a,\"http://\")?!0:0==b.matchString(a,\"https://\")?!0:!1};b.appendTapParams=function(a,f,d){if(!imIsObjValid(f)||!imIsObjValid(d))return a;b.isHttpUrl(a)&&\n(a=-1==b.matchString(a,\"?\")?a+(\"?u-tap-o=\"+f+\",\"+d):a+(\"&u-tap-o=\"+f+\",\"+d));return a};b.performAdClick=function(a,f){f=f||event;if(imIsObjValid(a)){var d=a.clickConfig,e=a.landingConfig;if(!imIsObjValid(d)&&!imIsObjValid(e))b.log(\"click/landing config are invalid, Nothing to process .\"),this.broadcastEvent(\"error\",\"click/landing config are invalid, Nothing to process .\");else{var g=null,h=null,k=null,m=null,n=null,l=null,q=null,p=null;if(imIsObjValid(f))try{m=f.changedTouches[0].pageX,n=f.changedTouches[0].pageY}catch(r){n=\nm=0}imIsObjValid(e)?imIsObjValid(d)?(l=e.url,q=e.fallbackUrl,p=e.urlType,g=d.url,h=d.pingWV,k=d.fr):(l=e.url,p=e.urlType):(l=d.url,p=d.urlType);d=b.getPlatform();try{if(\"boolean\"!=typeof k&&\"number\"!=typeof k||null==k)k=!0;if(0>k||1<k)k=!0;if(\"boolean\"!=typeof h&&\"number\"!=typeof h||null==h)h=!0;if(0>h||1<h)h=!0;if(\"number\"!=typeof p||null==p)p=0;g=b.appendTapParams(g,m,n);imIsObjValid(g)?!0==h?b.pingInWebView(g,k):b.ping(g,k):b.log(\"clickurl provided is null.\");if(imIsObjValid(l))switch(imIsObjValid(g)||\n(l=b.appendTapParams(l,m,n)),p){case 1:b.openEmbedded(l);break;case 2:\"ios\"==d?b.ios.openItunesProductView(l):this.broadcastEvent(\"error\",\"Cannot process openItunesProductView for os\"+d);break;default:b.openExternal(l,q)}else b.log(\"Landing url provided is null.\")}catch(s){}}}else b.log(\" invalid config, nothing to process .\"),this.broadcastEvent(\"error\",\"invalid config, nothing to process .\")};b.performActionClick=function(a,f){f=f||event;if(imIsObjValid(a)){var d=a.clickConfig,e=a.landingConfig;\nif(!imIsObjValid(d)&&!imIsObjValid(e))b.log(\"click/landing config are invalid, Nothing to process .\"),this.broadcastEvent(\"error\",\"click/landing config are invalid, Nothing to process .\");else{var g=null,h=null,k=null,m=null,n=null;if(imIsObjValid(f))try{m=f.changedTouches[0].pageX,n=f.changedTouches[0].pageY}catch(l){n=m=0}imIsObjValid(d)&&(g=d.url,h=d.pingWV,k=d.fr);try{if(\"boolean\"!=typeof k&&\"number\"!=typeof k||null==k)k=!0;if(0>k||1<k)k=!0;if(\"boolean\"!=typeof h&&\"number\"!=typeof h||null==h)h=\n!0;if(0>h||1<h)h=!0;g=b.appendTapParams(g,m,n);imIsObjValid(g)?!0==h?b.pingInWebView(g,k):b.ping(g,k):b.log(\"clickurl provided is null.\");b.onUserInteraction(e)}catch(q){}}}else b.log(\" invalid config, nothing to process .\"),this.broadcastEvent(\"error\",\"invalid config, nothing to process .\")};b.getVersion=function(){return\"1.0\"};b.getPlatform=a.getPlatform;b.getPlatformVersion=a.getPlatformVersion;b.log=a.log;b.openEmbedded=function(b){console.log(\"openEmbedded is deprecated, will be removed in future version\");\nmraidview.detectAndBlockFraud(\"imai.openEmbedded\")||a.openEmbedded(b)};b.openExternal=function(b,f){console.log(\"openExternal is deprecated, will be removed in future version\");mraidview.detectAndBlockFraud(\"imai.openExternal\")||a.openExternal(b,f)};b.ping=a.ping;b.pingInWebView=a.pingInWebView;b.onUserInteraction=a.onUserInteraction;b.getSdkVersion=a.getSdkVersion;b.loadSKStore=a.loadSKStore;b.showSKStore=function(b){mraidview.detectAndBlockFraud(\"imai.showSKStore\")||a.showSKStore(b)};b.ios.openItunesProductView=\nfunction(b){mraidview.detectAndBlockFraud(\"imai.ios.openItunesProductView\")||a.ios.openItunesProductView(b)};b.fireAdReady=a.fireAdReady;b.fireAdFailed=a.fireAdFailed})();";
        }
        C5810f5 f5Var3 = this.i;
        if (f5Var3 == null) {
            return a;
        }
        String str3 = P0;
        C8255OooO0o0.OooOO0o(str3, "TAG");
        ((C5825g5) f5Var3).a(str3, "Returning fetched Mraid Js string.");
        return a;
    }

    @NotNull
    public final K9 getOrientationProperties() {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "getOrientationProperties "));
        }
        return this.r0;
    }

    public final long getPlacementId() {
        return this.L;
    }

    public byte getPlacementType() {
        return this.f4447b;
    }

    @Nullable
    public C6066x getReferenceContainer() {
        return this.S;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = ((com.inmobi.media.Q0) r0).N();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final org.json.JSONArray getRenderableAdIndexes() {
        /*
            r1 = this;
            com.inmobi.media.Z r0 = r1.V
            if (r0 == 0) goto L_0x000c
            com.inmobi.media.Q0 r0 = (com.inmobi.media.Q0) r0
            org.json.JSONArray r0 = r0.N()
            if (r0 != 0) goto L_0x0011
        L_0x000c:
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
        L_0x0011:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Ya.getRenderableAdIndexes():org.json.JSONArray");
    }

    @NotNull
    public final AdConfig.RenderingConfig getRenderingConfig() {
        AdConfig adConfig = this.q;
        if (adConfig != null) {
            return adConfig.getRendering();
        }
        C8255OooO0o0.Ooooo00("mAdConfig");
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        r2 = com.inmobi.media.N3.g;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final org.json.JSONObject getSafeArea() {
        /*
            r3 = this;
            com.inmobi.media.Pd r0 = r3.y0
            r1 = 0
            if (r0 == 0) goto L_0x0020
            java.lang.Integer r2 = com.inmobi.media.N3.f()
            if (r2 == 0) goto L_0x000c
            goto L_0x0010
        L_0x000c:
            java.lang.Integer r2 = com.inmobi.media.N3.g
            if (r2 == 0) goto L_0x0019
        L_0x0010:
            java.util.concurrent.ConcurrentHashMap r0 = r0.d
            java.lang.Object r0 = r0.get(r2)
            com.inmobi.media.Od r0 = (com.inmobi.media.Od) r0
            goto L_0x001a
        L_0x0019:
            r0 = r1
        L_0x001a:
            if (r0 == 0) goto L_0x0020
            org.json.JSONObject r1 = r0.a()
        L_0x0020:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Ya.getSafeArea():org.json.JSONObject");
    }

    public final boolean getShouldFireLandingPageBeacons() {
        return this.x0;
    }

    public final long getShowTimeStamp() {
        Z z2 = this.V;
        if (z2 != null) {
            return ((Q0) z2).O();
        }
        return 0;
    }

    @Nullable
    public Map<String, S0> getTelemetryManagerMap() {
        return this.A0;
    }

    @NotNull
    public C5995rc getTelemetryOnAdImpression() {
        Map<String, S0> telemetryManagerMap = getTelemetryManagerMap();
        return new C5995rc(telemetryManagerMap != null ? telemetryManagerMap.get("AdImpressionSuccessful") : null, this.q0, getCreativeId(), getMarkupType());
    }

    public final boolean getUnloaded() {
        return this.z0;
    }

    @NotNull
    public final rd getVISIBILITY_CHANGE_LISTENER() {
        return this.G0;
    }

    @Nullable
    public View getVideoContainerView() {
        return null;
    }

    @NotNull
    public final String getViewState() {
        return this.o;
    }

    public long getViewTouchTimestamp() {
        return this.g;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0091 A[Catch:{ Exception -> 0x0064 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ae A[Catch:{ Exception -> 0x0064 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00bd A[Catch:{ Exception -> 0x0064 }] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.inmobi.media.C5923md getViewableAd() {
        /*
            r10 = this;
            java.lang.String r0 = "deferred"
            com.inmobi.media.f5 r1 = r10.i
            java.lang.String r2 = "TAG"
            if (r1 == 0) goto L_0x0015
            java.lang.String r3 = P0
            java.lang.String r4 = "viewableAd getter "
            java.lang.String r4 = com.inmobi.media.Wa.a(r10, r3, r2, r4)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.a(r3, r4)
        L_0x0015:
            com.inmobi.media.md r1 = r10.W
            if (r1 != 0) goto L_0x00e6
            com.inmobi.media.C4 r1 = new com.inmobi.media.C4
            byte r4 = r10.j
            java.lang.String r5 = r10.q0
            int r6 = r10.i0
            int r7 = r10.j0
            int r8 = r10.getVisibilityTrackingMinPercentage()
            com.inmobi.media.f5 r9 = r10.i
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9)
            com.inmobi.media.q5 r3 = new com.inmobi.media.q5
            com.inmobi.media.nd r4 = new com.inmobi.media.nd
            r4.<init>(r10)
            com.inmobi.media.f5 r5 = r10.i
            r3.<init>(r10, r4, r1, r5)
            r10.W = r3
            java.util.Set r1 = r10.c
            if (r1 == 0) goto L_0x00e6
            java.util.Iterator r1 = r1.iterator()
        L_0x0043:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x00e6
            java.lang.Object r3 = r1.next()
            com.inmobi.media.Hc r3 = (com.inmobi.media.Hc) r3
            byte r4 = r3.a     // Catch:{ Exception -> 0x0064 }
            r5 = 3
            if (r4 != r5) goto L_0x0043
            java.util.HashMap r4 = r3.f4360b     // Catch:{ Exception -> 0x0064 }
            java.lang.String r5 = "omidAdSession"
            java.lang.Object r4 = r4.get(r5)     // Catch:{ Exception -> 0x0064 }
            boolean r5 = r4 instanceof com.inmobi.media.C6104z9     // Catch:{ Exception -> 0x0064 }
            r6 = 0
            if (r5 == 0) goto L_0x0066
            com.inmobi.media.z9 r4 = (com.inmobi.media.C6104z9) r4     // Catch:{ Exception -> 0x0064 }
            goto L_0x0067
        L_0x0064:
            r3 = move-exception
            goto L_0x00cf
        L_0x0066:
            r4 = r6
        L_0x0067:
            java.util.HashMap r5 = r3.f4360b     // Catch:{ Exception -> 0x0064 }
            boolean r5 = r5.containsKey(r0)     // Catch:{ Exception -> 0x0064 }
            if (r5 == 0) goto L_0x0084
            java.util.HashMap r5 = r3.f4360b     // Catch:{ Exception -> 0x0064 }
            java.lang.Object r5 = r5.get(r0)     // Catch:{ Exception -> 0x0064 }
            java.lang.String r7 = "null cannot be cast to non-null type kotlin.Boolean"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r5, r7)     // Catch:{ Exception -> 0x0064 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ Exception -> 0x0064 }
            boolean r5 = r5.booleanValue()     // Catch:{ Exception -> 0x0064 }
            if (r5 == 0) goto L_0x0084
            r5 = 1
            goto L_0x0085
        L_0x0084:
            r5 = 0
        L_0x0085:
            java.util.HashMap r3 = r3.f4360b     // Catch:{ Exception -> 0x0064 }
            java.lang.String r7 = "customReferenceData"
            java.lang.Object r3 = r3.get(r7)     // Catch:{ Exception -> 0x0064 }
            boolean r7 = r3 instanceof java.lang.String     // Catch:{ Exception -> 0x0064 }
            if (r7 == 0) goto L_0x0094
            r6 = r3
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x0064 }
        L_0x0094:
            if (r5 == 0) goto L_0x00ac
            if (r4 == 0) goto L_0x00ac
            java.lang.String r3 = r10.c0     // Catch:{ Exception -> 0x0064 }
            com.inmobi.media.H9 r5 = com.inmobi.media.G9.a     // Catch:{ Exception -> 0x0064 }
            r5.getClass()     // Catch:{ Exception -> 0x0064 }
            com.iab.omid.library.inmobi.adsession.Partner r5 = r5.f4358b     // Catch:{ Exception -> 0x0064 }
            com.iab.omid.library.inmobi.adsession.AdSessionContext r3 = com.iab.omid.library.inmobi.adsession.AdSessionContext.createHtmlAdSessionContext(r5, r10, r3, r6)     // Catch:{ Exception -> 0x0064 }
            java.lang.String r5 = "createHtmlAdSessionContext(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r5)     // Catch:{ Exception -> 0x0064 }
            r4.c = r3     // Catch:{ Exception -> 0x0064 }
        L_0x00ac:
            if (r4 == 0) goto L_0x00bd
            com.inmobi.media.D9 r3 = new com.inmobi.media.D9     // Catch:{ Exception -> 0x0064 }
            com.inmobi.media.md r5 = r10.W     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r5)     // Catch:{ Exception -> 0x0064 }
            com.inmobi.media.f5 r6 = r10.i     // Catch:{ Exception -> 0x0064 }
            r3.<init>(r10, r5, r4, r6)     // Catch:{ Exception -> 0x0064 }
            r10.W = r3     // Catch:{ Exception -> 0x0064 }
            goto L_0x0043
        L_0x00bd:
            com.inmobi.media.f5 r3 = r10.i     // Catch:{ Exception -> 0x0064 }
            if (r3 == 0) goto L_0x0043
            java.lang.String r4 = P0     // Catch:{ Exception -> 0x0064 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r2)     // Catch:{ Exception -> 0x0064 }
            java.lang.String r5 = "Did not find a OMID ad session; the IAB decorator will not be applied."
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3     // Catch:{ Exception -> 0x0064 }
            r3.b(r4, r5)     // Catch:{ Exception -> 0x0064 }
            goto L_0x0043
        L_0x00cf:
            com.inmobi.media.f5 r4 = r10.i
            if (r4 == 0) goto L_0x0043
            java.lang.String r5 = P0
            java.lang.String r6 = "Exception occurred while creating the HTML viewable ad : "
            java.lang.StringBuilder r6 = com.inmobi.media.C5871j6.a(r5, r2, r6)
            java.lang.String r3 = com.inmobi.media.Ed.a(r3, r6)
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4
            r4.b(r5, r3)
            goto L_0x0043
        L_0x00e6:
            com.inmobi.media.md r0 = r10.W
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Ya.getViewableAd():com.inmobi.media.md");
    }

    @Nullable
    public final int[] getViewableFrameArray() {
        return this.d0;
    }

    @NotNull
    public final Md getWindowInsetListener() {
        return this.C0;
    }

    public final void h() {
        if (this.D.get()) {
            C5810f5 f5Var = this.i;
            if (f5Var != null) {
                String str = P0;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).b(str, "fireAdReady called on destroyed view");
            }
        } else if (this.z0) {
            C5810f5 f5Var2 = this.i;
            if (f5Var2 != null) {
                String str2 = P0;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).a(str2, "fireAdReady " + this + " - Ad is already unloaded");
            }
        } else {
            C5816fb fbVar = this.O;
            if (fbVar != null) {
                Map a = fbVar.a();
                long j2 = fbVar.f4494b;
                ScheduledExecutorService scheduledExecutorService = Xc.a;
                a.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j2));
                C5862ic icVar = C5862ic.a;
                C5862ic.b("FireAdReady", a, C5922mc.SDK);
            }
            C5810f5 f5Var3 = this.i;
            if (f5Var3 != null) {
                String str3 = P0;
                ((C5825g5) f5Var3).a(str3, Wa.a(this, str3, "TAG", "fireAdReady "));
            }
            this.m0 = true;
            if (this.j == 0) {
                j();
            }
            y();
            getListener().h(this);
        }
    }

    public final void i() {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "fireClickTrackers "));
        }
        Z2 z2 = this.I0;
        if (z2 != null && !z2.g.get()) {
            z2.d.g = 1;
            C8255OooO0o0.OooOO0(z2.c);
        }
        C5810f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            ((C5825g5) f5Var2).a(str2, Wa.a(this, str2, "TAG", "fireOnUserInteraction "));
        }
        b("window.imraidview.onUserInteraction();");
        getListener().b(this);
    }

    public final void j() {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "fireImpression "));
        }
        if (!"video".equals(this.q0) && !MimeTypes.BASE_TYPE_AUDIO.equals(this.q0)) {
            C5810f5 f5Var2 = this.i;
            if (f5Var2 != null) {
                String str2 = P0;
                ((C5825g5) f5Var2).a(str2, Wa.a(this, str2, "TAG", "recordContextualData "));
            }
            Z2 z2 = this.I0;
            if (z2 != null) {
                z2.a();
            }
            b("window.imraidview.impressionRendered();");
            getListener().c(this);
        }
    }

    public final boolean k() {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            StringBuilder a = C5871j6.a(str, "TAG", "hasUserInteracted ");
            a.append(getViewTouchTimestamp());
            a.append(' ');
            a.append(getRenderingConfig().getUserTouchResetTime());
            ((C5825g5) f5Var).a(str, a.toString());
        }
        return !getRenderingConfig().getAutoRedirectionEnforcement() || this.U || (getViewTouchTimestamp() != -1 && SystemClock.elapsedRealtime() - getViewTouchTimestamp() < getRenderingConfig().getUserTouchResetTime());
    }

    public final boolean l() {
        return (C8255OooO0o0.OooO0o(getAdType(), "banner") && getAdConfig().getMraid3Config().getBannerEnabled()) || (C8255OooO0o0.OooO0o(getAdType(), "int") && getAdConfig().getMraid3Config().getInterstitialEnabled());
    }

    public final void m() {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "onUserLandingCompleted "));
        }
        b("window.imraid.broadcastEvent('onUserLandingCompleted');");
    }

    public final void n() {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "processUnload "));
        }
        if (this.D.get()) {
            C5810f5 f5Var2 = this.i;
            if (f5Var2 != null) {
                String str2 = P0;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).b(str2, "unload called on destroyed view");
            }
        } else if (!l()) {
            C5810f5 f5Var3 = this.i;
            if (f5Var3 != null) {
                String str3 = P0;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) f5Var3).b(str3, "mraid 3.0 is not enabled");
            }
        } else if (this.n0) {
            C5810f5 f5Var4 = this.i;
            if (f5Var4 != null) {
                String str4 = P0;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                ((C5825g5) f5Var4).b(str4, "unload called on failed view");
            }
        } else if (!this.z0) {
            this.z0 = true;
            P6 p6 = (P6) C5914m4.d.getValue();
            C6551Oooo000 oooo000 = new C6551Oooo000(this, 2);
            p6.getClass();
            p6.a.post(oooo000);
        }
    }

    public final void o() {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).c(str, Wa.a(this, str, "TAG", "setCurrentPosition "));
        }
        this.u = new JSONObject();
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        try {
            JSONObject jSONObject = this.u;
            if (jSONObject != null) {
                jSONObject.put("x", C6083y2.b(((float) iArr[0]) / N3.b()));
            }
            JSONObject jSONObject2 = this.u;
            if (jSONObject2 != null) {
                jSONObject2.put("y", C6083y2.b(((float) iArr[1]) / N3.b()));
            }
            int b2 = C6083y2.b(((float) getWidth()) / N3.b());
            int b3 = C6083y2.b(((float) getHeight()) / N3.b());
            JSONObject jSONObject3 = this.u;
            if (jSONObject3 != null) {
                jSONObject3.put("width", b2);
            }
            JSONObject jSONObject4 = this.u;
            if (jSONObject4 != null) {
                jSONObject4.put("height", b3);
            }
        } catch (JSONException unused) {
        }
        synchronized (this.F) {
            this.w = false;
            this.F.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onAttachedToWindow() {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "onAttachedToWindow "));
        }
        super.onAttachedToWindow();
        C5812f7 f7Var = this.p;
        if (f7Var != null) {
            S6 s6 = f7Var.d;
            if (s6 != null) {
                s6.b();
            }
            S6 s62 = f7Var.e;
            if (s62 != null) {
                s62.b();
            }
            S6 s63 = f7Var.f;
            if (s63 != null) {
                s63.b();
            }
        }
        C5810f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            ((C5825g5) f5Var2).c(str2, Wa.a(this, str2, "TAG", "setIsViewHardwareAccelerated "));
        }
        this.r = isHardwareAccelerated();
        if (this.l == null) {
            ViewParent parent = getParent();
            this.l = new WeakReference(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        }
        v();
        C5810f5 f5Var3 = this.i;
        if (f5Var3 != null) {
            String str3 = P0;
            ((C5825g5) f5Var3).a(str3, Wa.a(this, str3, "TAG", "startTrackingExposure "));
        }
        if (!l() || this.e) {
            C5810f5 f5Var4 = this.i;
            if (f5Var4 != null) {
                String str4 = P0;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                ((C5825g5) f5Var4).b(str4, "exposureTracker is already initialized");
            }
        } else {
            this.v0 = new I(this, getAdConfig().getMraid3Config().getExposureChangeInterval(), this.h0, this.i);
        }
        I i2 = this.v0;
        if (i2 != null) {
            if (i2.i.compareAndSet(false, true)) {
                Throwable r2 = Result.m4394exceptionOrNullimpl(C6097z2.a(new F(i2)));
                if (r2 != null) {
                    C5810f5 f5Var5 = i2.d;
                    if (f5Var5 != null) {
                        ((C5825g5) f5Var5).b("AdExposureTracker", OooOOO0.OooO0o0(r2, new StringBuilder("Error starting exposure tracking - ")));
                    }
                    i2.i.set(false);
                    C6058w5 w5Var = C6058w5.a;
                    C6058w5.d.a(new C5777d2(r2));
                }
            } else {
                C5810f5 f5Var6 = i2.d;
                if (f5Var6 != null) {
                    ((C5825g5) f5Var6).c("AdExposureTracker", "Exposure tracking is already started");
                }
            }
        }
        C5810f5 f5Var7 = this.i;
        if (f5Var7 != null) {
            String str5 = P0;
            ((C5825g5) f5Var7).a(str5, Wa.a(this, str5, "TAG", "startTrackingAudioVolume "));
        }
        if (l() && !this.e) {
            C5996s sVar = C5996s.a;
            C5996s.a(this.i, this.g0);
        }
        C5810f5 f5Var8 = this.i;
        if (f5Var8 != null) {
            String str6 = P0;
            C8255OooO0o0.OooOO0o(str6, "TAG");
            ((C5825g5) f5Var8).a(str6, "==== CHECKPOINT REACHED - VISIBLE ====");
        }
        C5810f5 f5Var9 = this.i;
        if (f5Var9 != null) {
            ((C5825g5) f5Var9).b();
        }
    }

    public final void onDetachedFromWindow() {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "onDetachedFromWindow "));
        }
        U3 u3 = this.o0;
        if (u3 != null) {
            U3.a(u3, 8, true, (String) null, 12);
        }
        C5812f7 f7Var = this.p;
        if (f7Var != null) {
            S6 s6 = f7Var.d;
            if (s6 != null) {
                s6.a();
            }
            S6 s62 = f7Var.e;
            if (s62 != null) {
                s62.a();
            }
            S6 s63 = f7Var.f;
            if (s63 != null) {
                s63.a();
            }
        }
        C5810f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) f5Var2).a(str2, "Detached from window");
        }
        C5925n0 n0Var = this.s0;
        if (n0Var != null) {
            if (n0Var.d.get()) {
                n0Var.a("session end is already triggered");
            } else if (!n0Var.a.getEnabled()) {
                n0Var.a("config kill switch - false. ad quality will skip");
            } else if (n0Var.g == null) {
                n0Var.a("setup not done. ignore trigger");
            } else {
                n0Var.d.set(true);
                n0Var.a(false);
            }
            if (this.t0.get()) {
                ((ScheduledThreadPoolExecutor) C5914m4.f4532b.getValue()).schedule(new C6551Oooo000(this, 1), 1, TimeUnit.SECONDS);
            }
            v();
            u();
            C5810f5 f5Var3 = this.i;
            if (f5Var3 != null) {
                String str3 = P0;
                ((C5825g5) f5Var3).a(str3, Wa.a(this, str3, "TAG", "stopTrackingAudioVolume "));
            }
            C5996s sVar = C5996s.a;
            C5996s.c(this.i, this.g0);
            try {
                super.onDetachedFromWindow();
            } catch (IllegalArgumentException e2) {
                C5810f5 f5Var4 = this.i;
                if (f5Var4 != null) {
                    String str4 = P0;
                    StringBuilder a = C5871j6.a(str4, "TAG", "Detaching WebView from window encountered an error ( ");
                    a.append(e2.getMessage());
                    a.append(" )");
                    ((C5825g5) f5Var4).b(str4, a.toString());
                }
            }
        } else {
            C8255OooO0o0.Ooooo00("adQualityManager");
            throw null;
        }
    }

    public final boolean onDoubleTap(MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, "e");
        if (!getRenderingConfig().getSupportedGestures().contains(1)) {
            C5810f5 f5Var = this.i;
            if (f5Var != null) {
                String str = P0;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).c(str, "Double tap gesture is disabled from config");
            }
            return false;
        }
        C5810f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) f5Var2).a(str2, "onDoubleTapEvent detected \n " + motionEvent);
        }
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        if (motionEvent.getAction() == 1) {
            JSONArray jSONArray = new JSONArray();
            try {
                jSONArray.put(C6083y2.c(motionEvent.getX()));
                jSONArray.put(C6083y2.c(motionEvent.getY()));
            } catch (JSONException e2) {
                C5810f5 f5Var3 = this.i;
                if (f5Var3 != null) {
                    String str3 = P0;
                    C8255OooO0o0.OooOO0o(str3, "TAG");
                    ((C5825g5) f5Var3).a(str3, "Exception in onDoubleTap", e2);
                }
            }
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(jSONArray);
            b("window.imraidview.onGestureDetected('1', '" + jSONArray2 + "');");
        }
        return false;
    }

    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, "e");
        return false;
    }

    public final boolean onDown(MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, "e");
        return false;
    }

    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        C8255OooO0o0.OooOOO0(motionEvent2, "e2");
        return false;
    }

    public final void onLongPress(MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, "e");
        if (!getRenderingConfig().getSupportedGestures().contains(5)) {
            C5810f5 f5Var = this.i;
            if (f5Var != null) {
                String str = P0;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).c(str, "LongPress gesture is disabled from config");
                return;
            }
            return;
        }
        C5810f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) f5Var2).a(str2, "onLongPress detected \n " + motionEvent);
        }
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(C6083y2.c(motionEvent.getX()));
            jSONArray.put(C6083y2.c(motionEvent.getY()));
        } catch (JSONException e2) {
            C5810f5 f5Var3 = this.i;
            if (f5Var3 != null) {
                String str3 = P0;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) f5Var3).a(str3, "Exception in onLongPress", e2);
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONArray);
        b("window.imraidview.onGestureDetected('5', '" + jSONArray2 + "');");
    }

    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        C8255OooO0o0.OooOOO0(motionEvent2, "e2");
        return false;
    }

    public final void onShowPress(MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, "e");
    }

    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, "e");
        if (!getRenderingConfig().getSupportedGestures().contains(0)) {
            C5810f5 f5Var = this.i;
            if (f5Var != null) {
                String str = P0;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).c(str, "Click gesture is disabled from config");
            }
            return false;
        }
        C5810f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) f5Var2).a(str2, "onSingleTapConfirmed detected \n " + motionEvent);
        }
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(C6083y2.c(motionEvent.getX()));
            jSONArray.put(C6083y2.c(motionEvent.getY()));
        } catch (JSONException e2) {
            C5810f5 f5Var3 = this.i;
            if (f5Var3 != null) {
                String str3 = P0;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) f5Var3).a(str3, "Exception in onSingleTapConfirmed", e2);
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONArray);
        b("window.imraidview.onGestureDetected('0', '" + jSONArray2 + "');");
        return false;
    }

    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, "e");
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "onSingleTapUp detected \n " + motionEvent);
        }
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        return false;
    }

    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).c(str, Wa.a(this, str, "TAG", "onSizeChanged "));
        }
        super.onSizeChanged(i2, i3, i4, i5);
        C5810f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            StringBuilder sb = new StringBuilder("onSizeChanged (");
            sb.append(i2);
            sb.append(", ");
            ((C5825g5) f5Var2).a(str2, C2371HISPj7KHQ7.OooO0Oo(sb, i3, ')'));
        }
        if (i2 != 0 && i3 != 0) {
            int b2 = C6083y2.b(((float) i2) / N3.b());
            int b3 = C6083y2.b(((float) i3) / N3.b());
            C5810f5 f5Var3 = this.i;
            if (f5Var3 != null) {
                String str3 = P0;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) f5Var3).a(str3, "fireSizeChanged " + this + " w-" + b2 + " h-" + b3);
            }
            b("window.mraidview.broadcastEvent('sizeChange'," + b2 + ',' + b3 + ");");
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (Float.isNaN(motionEvent.getX()) || Float.isNaN(motionEvent.getY())) {
            if (!this.u0) {
                C5810f5 f5Var = this.i;
                if (f5Var != null) {
                    String str = P0;
                    C8255OooO0o0.OooOO0o(str, "TAG");
                    ((C5825g5) f5Var).b(str, "onTouchEvent Invalid Coordinates " + motionEvent);
                }
                this.u0 = true;
            }
            return super.onTouchEvent(motionEvent);
        }
        C5810f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            ((C5825g5) f5Var2).a(str2, Wa.a(this, str2, "TAG", "onTouchEvent "));
        }
        if (this.f4447b == 1) {
            this.k0.a(motionEvent);
        }
        this.l0.onTouchEvent(motionEvent);
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        return super.onTouchEvent(motionEvent);
    }

    public final void onWindowFocusChanged(boolean z2) {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "onWindowFocusChanged " + this + " - " + z2);
        }
        super.onWindowFocusChanged(z2);
        if (z2) {
            if (isShown()) {
                C6099z4 z4Var = C4.k;
                if (z4Var.a(this, this, this.j0, (Object) null) && z4Var.a(this, this, this.j0)) {
                    z2 = true;
                }
            }
            z2 = false;
        }
        Activity fullScreenActivity = getFullScreenActivity();
        if (fullScreenActivity == null || !fullScreenActivity.isInMultiWindowMode()) {
            c(z2);
        }
    }

    public final void onWindowVisibilityChanged(int i2) {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onWindowVisibilityChanged " + this + ' ' + i2);
        }
        super.onWindowVisibilityChanged(i2);
        boolean z2 = false;
        boolean z3 = i2 == 0;
        if (z3) {
            int visibilityTrackingMinPercentage = getVisibilityTrackingMinPercentage();
            if (isShown()) {
                C6099z4 z4Var = C4.k;
                if (z4Var.a(this, this, visibilityTrackingMinPercentage, (Object) null) && z4Var.a(this, this, visibilityTrackingMinPercentage)) {
                    z2 = true;
                }
            }
        } else {
            z2 = z3;
        }
        c(z2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v21, resolved type: android.view.ViewGroup} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p() {
        /*
            r6 = this;
            com.inmobi.media.f5 r0 = r6.i
            if (r0 == 0) goto L_0x0013
            java.lang.String r1 = P0
            java.lang.String r2 = "TAG"
            java.lang.String r3 = "setDefaultPosition "
            java.lang.String r2 = com.inmobi.media.Wa.a(r6, r1, r2, r3)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.c(r1, r2)
        L_0x0013:
            r0 = 2
            int[] r0 = new int[r0]
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            r6.t = r1
            java.lang.ref.WeakReference r1 = r6.l
            r2 = 0
            if (r1 != 0) goto L_0x0035
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            android.view.ViewParent r3 = r6.getParent()
            boolean r4 = r3 instanceof android.view.ViewGroup
            if (r4 == 0) goto L_0x002f
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            goto L_0x0030
        L_0x002f:
            r3 = r2
        L_0x0030:
            r1.<init>(r3)
            r6.l = r1
        L_0x0035:
            java.lang.ref.WeakReference r1 = r6.l
            if (r1 == 0) goto L_0x0040
            java.lang.Object r1 = r1.get()
            r2 = r1
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
        L_0x0040:
            r1 = 0
            if (r2 == 0) goto L_0x00c8
            java.lang.ref.WeakReference r2 = r6.l
            if (r2 == 0) goto L_0x0052
            java.lang.Object r2 = r2.get()
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            if (r2 == 0) goto L_0x0052
            r2.getLocationOnScreen(r0)
        L_0x0052:
            org.json.JSONObject r2 = r6.t     // Catch:{ JSONException -> 0x00ec }
            if (r2 == 0) goto L_0x0067
            java.lang.String r3 = "x"
            r4 = r0[r1]     // Catch:{ JSONException -> 0x00ec }
            float r4 = (float) r4     // Catch:{ JSONException -> 0x00ec }
            float r5 = com.inmobi.media.N3.b()     // Catch:{ JSONException -> 0x00ec }
            float r4 = r4 / r5
            int r4 = com.inmobi.media.C6083y2.b(r4)     // Catch:{ JSONException -> 0x00ec }
            r2.put(r3, r4)     // Catch:{ JSONException -> 0x00ec }
        L_0x0067:
            org.json.JSONObject r2 = r6.t     // Catch:{ JSONException -> 0x00ec }
            if (r2 == 0) goto L_0x007d
            java.lang.String r3 = "y"
            r4 = 1
            r0 = r0[r4]     // Catch:{ JSONException -> 0x00ec }
            float r0 = (float) r0     // Catch:{ JSONException -> 0x00ec }
            float r4 = com.inmobi.media.N3.b()     // Catch:{ JSONException -> 0x00ec }
            float r0 = r0 / r4
            int r0 = com.inmobi.media.C6083y2.b(r0)     // Catch:{ JSONException -> 0x00ec }
            r2.put(r3, r0)     // Catch:{ JSONException -> 0x00ec }
        L_0x007d:
            java.lang.ref.WeakReference r0 = r6.l     // Catch:{ JSONException -> 0x00ec }
            if (r0 == 0) goto L_0x008e
            java.lang.Object r0 = r0.get()     // Catch:{ JSONException -> 0x00ec }
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch:{ JSONException -> 0x00ec }
            if (r0 == 0) goto L_0x008e
            int r0 = r0.getWidth()     // Catch:{ JSONException -> 0x00ec }
            goto L_0x008f
        L_0x008e:
            r0 = r1
        L_0x008f:
            float r0 = (float) r0     // Catch:{ JSONException -> 0x00ec }
            float r2 = com.inmobi.media.N3.b()     // Catch:{ JSONException -> 0x00ec }
            float r0 = r0 / r2
            int r0 = com.inmobi.media.C6083y2.b(r0)     // Catch:{ JSONException -> 0x00ec }
            java.lang.ref.WeakReference r2 = r6.l     // Catch:{ JSONException -> 0x00ec }
            if (r2 == 0) goto L_0x00aa
            java.lang.Object r2 = r2.get()     // Catch:{ JSONException -> 0x00ec }
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2     // Catch:{ JSONException -> 0x00ec }
            if (r2 == 0) goto L_0x00aa
            int r2 = r2.getHeight()     // Catch:{ JSONException -> 0x00ec }
            goto L_0x00ab
        L_0x00aa:
            r2 = r1
        L_0x00ab:
            float r2 = (float) r2     // Catch:{ JSONException -> 0x00ec }
            float r3 = com.inmobi.media.N3.b()     // Catch:{ JSONException -> 0x00ec }
            float r2 = r2 / r3
            int r2 = com.inmobi.media.C6083y2.b(r2)     // Catch:{ JSONException -> 0x00ec }
            org.json.JSONObject r3 = r6.t     // Catch:{ JSONException -> 0x00ec }
            if (r3 == 0) goto L_0x00be
            java.lang.String r4 = "width"
            r3.put(r4, r0)     // Catch:{ JSONException -> 0x00ec }
        L_0x00be:
            org.json.JSONObject r0 = r6.t     // Catch:{ JSONException -> 0x00ec }
            if (r0 == 0) goto L_0x00ec
            java.lang.String r3 = "height"
            r0.put(r3, r2)     // Catch:{ JSONException -> 0x00ec }
            goto L_0x00ec
        L_0x00c8:
            org.json.JSONObject r0 = r6.t     // Catch:{ JSONException -> 0x00ec }
            if (r0 == 0) goto L_0x00d1
            java.lang.String r2 = "x"
            r0.put(r2, r1)     // Catch:{ JSONException -> 0x00ec }
        L_0x00d1:
            org.json.JSONObject r0 = r6.t     // Catch:{ JSONException -> 0x00ec }
            if (r0 == 0) goto L_0x00da
            java.lang.String r2 = "y"
            r0.put(r2, r1)     // Catch:{ JSONException -> 0x00ec }
        L_0x00da:
            org.json.JSONObject r0 = r6.t     // Catch:{ JSONException -> 0x00ec }
            if (r0 == 0) goto L_0x00e3
            java.lang.String r2 = "width"
            r0.put(r2, r1)     // Catch:{ JSONException -> 0x00ec }
        L_0x00e3:
            org.json.JSONObject r0 = r6.t     // Catch:{ JSONException -> 0x00ec }
            if (r0 == 0) goto L_0x00ec
            java.lang.String r2 = "height"
            r0.put(r2, r1)     // Catch:{ JSONException -> 0x00ec }
        L_0x00ec:
            java.lang.Object r0 = r6.E
            monitor-enter(r0)
            r6.v = r1     // Catch:{ all -> 0x00fa }
            java.lang.Object r1 = r6.E     // Catch:{ all -> 0x00fa }
            r1.notifyAll()     // Catch:{ all -> 0x00fa }
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x00fa }
            monitor-exit(r0)
            return
        L_0x00fa:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Ya.p():void");
    }

    public final void q() {
        int i2;
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "setFallbackImpressionMinPercentageViewed "));
        }
        if ("video".equals(this.q0)) {
            AdConfig adConfig = this.q;
            if (adConfig != null) {
                i2 = adConfig.getViewability().getVideoImpressionMinPercentageViewed();
            } else {
                C8255OooO0o0.Ooooo00("mAdConfig");
                throw null;
            }
        } else if (!MimeTypes.BASE_TYPE_AUDIO.equals(this.q0)) {
            AdConfig adConfig2 = this.q;
            if (adConfig2 != null) {
                i2 = adConfig2.getViewability().getWebImpressionMinPercentageViewed();
            } else {
                C8255OooO0o0.Ooooo00("mAdConfig");
                throw null;
            }
        } else if (MimeTypes.BASE_TYPE_AUDIO.equals(getAdType())) {
            AdConfig adConfig3 = this.q;
            if (adConfig3 != null) {
                i2 = adConfig3.getViewability().getAudioImpressionMinPercentageViewed();
            } else {
                C8255OooO0o0.Ooooo00("mAdConfig");
                throw null;
            }
        } else {
            AdConfig adConfig4 = this.q;
            if (adConfig4 != null) {
                i2 = adConfig4.getViewability().getWebImpressionMinPercentageViewed();
            } else {
                C8255OooO0o0.Ooooo00("mAdConfig");
                throw null;
            }
        }
        this.j0 = i2;
    }

    public final void r() {
        int i2;
        if ("video".equals(this.q0)) {
            AdConfig adConfig = this.q;
            if (adConfig != null) {
                i2 = adConfig.getViewability().getVideoImpressionMinTimeViewed();
            } else {
                C8255OooO0o0.Ooooo00("mAdConfig");
                throw null;
            }
        } else if (!MimeTypes.BASE_TYPE_AUDIO.equals(this.q0)) {
            AdConfig adConfig2 = this.q;
            if (adConfig2 != null) {
                i2 = adConfig2.getViewability().getWebImpressionMinTimeViewed();
            } else {
                C8255OooO0o0.Ooooo00("mAdConfig");
                throw null;
            }
        } else if (MimeTypes.BASE_TYPE_AUDIO.equals(getAdType())) {
            AdConfig adConfig3 = this.q;
            if (adConfig3 != null) {
                i2 = adConfig3.getViewability().getAudioImpressionMinTimeViewed();
            } else {
                C8255OooO0o0.Ooooo00("mAdConfig");
                throw null;
            }
        } else {
            AdConfig adConfig4 = this.q;
            if (adConfig4 != null) {
                i2 = adConfig4.getViewability().getWebImpressionMinTimeViewed();
            } else {
                C8255OooO0o0.Ooooo00("mAdConfig");
                throw null;
            }
        }
        this.i0 = i2;
    }

    public final void s() {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "setFallbackImpressionParams "));
        }
        r();
        q();
        t();
    }

    public final void setAdPodHandler(@Nullable Z z2) {
        this.V = z2;
    }

    public final void setAdSize(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, d9.h.O);
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str2 = P0;
            ((C5825g5) f5Var).a(str2, Wa.a(this, str2, "TAG", "setAdSize "));
        }
        O3 o3 = N3.a;
        this.b0 = (int) (N3.b() * ((float) Integer.parseInt(((String[]) new Regex("x").split(str, 0).toArray(new String[0]))[0])));
        this.e0 = (long) (((int) (N3.b() * ((float) Integer.parseInt(((String[]) new Regex("x").split(str, 0).toArray(new String[0]))[1])))) * this.b0);
    }

    public void setAdType(@Nullable String str) {
        this.P = str;
    }

    public final void setAllowAutoRedirection(boolean z2) {
        this.U = z2;
    }

    public final void setAndUpdateViewState(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "state");
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str2 = P0;
            ((C5825g5) f5Var).c(str2, Wa.a(this, str2, "TAG", "setAndUpdateViewState "));
        }
        this.o = str;
        C5810f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str3 = P0;
            StringBuilder a = C5871j6.a(str3, "TAG", "set state:");
            a.append(this.o);
            ((C5825g5) f5Var2).a(str3, a.toString());
        }
        Locale locale = Locale.ENGLISH;
        String OooO0o = OooOOO0.OooO0o(locale, ViewHierarchyConstants.ENGLISH, str, locale, "this as java.lang.String).toLowerCase(locale)");
        C5810f5 f5Var3 = this.i;
        if (f5Var3 != null) {
            String str4 = P0;
            C8255OooO0o0.OooOO0o(str4, "TAG");
            ((C5825g5) f5Var3).a(str4, "fireStateChange " + this + ' ' + OooO0o);
        }
        b("window.mraidview.broadcastEvent('stateChange','" + OooO0o + "');");
    }

    public final void setBeaconUrl(@Nullable String str) {
        this.w0 = str;
    }

    public final void setBlobProvider(@Nullable Z1 z1) {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).c(str, Wa.a(this, str, "TAG", "setBlobProvider "));
        }
        this.R = z1;
    }

    public final void setCloseAssetArea(@NotNull Nd nd) {
        C8255OooO0o0.OooOOO0(nd, "value");
        if (!this.H0) {
            Context context = getContext();
            C8255OooO0o0.OooOO0o(context, "getContext(...)");
            if (!C6083y2.a(context)) {
                return;
            }
        }
        this.M0 = new Nd(0, nd.f4394b, nd.c, 0);
    }

    public final void setCloseEndCardTracker(@Nullable String str) {
        C5893kd d2;
        C5743ad adVar;
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str2 = P0;
            ((C5825g5) f5Var).a(str2, Wa.a(this, str2, "TAG", "setCloseEndCardTracker "));
        }
        C6066x referenceContainer = getReferenceContainer();
        if ((referenceContainer instanceof A8) && str != null) {
            A8 a8 = (A8) referenceContainer;
            a8.getClass();
            C5810f5 f5Var2 = a8.W;
            if (f5Var2 != null) {
                String str3 = a8.X;
                ((C5825g5) f5Var2).c(str3, C5886k6.a(str3, "TAG", "Setting close end tracker with URL : ", str));
            }
            View videoContainerView = a8.getVideoContainerView();
            if (videoContainerView instanceof M8) {
                Object tag = ((M8) videoContainerView).getVideoView().getTag();
                C8 c8 = tag instanceof C8 ? (C8) tag : null;
                if (c8 != null && (d2 = c8.d()) != null && (adVar = ((C5878jd) d2).j) != null) {
                    adVar.f.add(new C6033u8(str, 0, "closeEndCard", (HashMap) null));
                }
            }
        }
    }

    public final void setConfiguredArea(long j2) {
        this.e0 = ((long) getWidth()) * ((long) getHeight());
    }

    public final void setContentURL(@Nullable String str) {
        this.c0 = str;
    }

    public void setCreativeId(@Nullable String str) {
        this.M = str;
    }

    public final void setDisableBackButton(boolean z2) {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "setDisableBackButton "));
        }
        this.B = z2;
    }

    public final void setEmbeddedBrowserJSCallbacks(@Nullable S3 s3) {
        this.p0 = s3;
    }

    public void setExitAnimation(int i2) {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).c(str, Wa.a(this, str, "TAG", "setExitAnimation "));
        }
        this.K = i2;
    }

    public void setFriendlyViews(@Nullable Map<View, ? extends FriendlyObstructionPurpose> map) {
        this.Q = map;
    }

    public void setFullScreenActivityContext(@Nullable Activity activity) {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "setFullScreenActivityContext "));
        }
        this.k = new WeakReference(activity);
        x();
        if (!this.e && activity != null) {
            Pd pd = this.y0;
            if (pd != null) {
                pd.a();
            }
            this.y0 = new Pd(activity, this.C0, this.i);
        }
    }

    public final void setImmersiveMode(boolean z2) {
        this.H0 = z2;
    }

    public void setImpressionId(@Nullable String str) {
        this.d = str;
    }

    public final void setLandingPageTelemetryControlInfoOnWebViewClient(@Nullable C6017t6 t6Var) {
        U3 u3 = this.o0;
        if (u3 != null) {
            u3.i = t6Var;
            u3.j = new C5976q6(t6Var, u3);
        }
    }

    public final void setLandingScheme(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.f = str;
    }

    public final void setMarkupTypeAdUnit(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.D0 = str;
    }

    public final void setOrientationProperties(@NotNull K9 k9) {
        C8255OooO0o0.OooOOO0(k9, "orientationProperties");
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "setOrientationProperties "));
        }
        this.r0 = k9;
        x();
    }

    public final void setPlacementId(long j2) {
        this.L = j2;
    }

    public final void setPreloadView(boolean z2) {
        this.T = z2;
    }

    public void setReferenceContainer(@Nullable C6066x xVar) {
        this.S = xVar;
    }

    public final void setRenderViewEventListener(@Nullable C5741ab abVar) {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).c(str, Wa.a(this, str, "TAG", "setRenderViewEventListener "));
        }
        this.m = abVar;
    }

    public final void setScrollable(boolean z2) {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).c(str, Wa.a(this, str, "TAG", "setScrollable "));
        }
        setScrollContainer(z2);
        setVerticalScrollBarEnabled(z2);
        setHorizontalScrollBarEnabled(z2);
    }

    public final void setShouldFireLandingPageBeacons(boolean z2) {
        this.x0 = z2;
    }

    public void setTelemetryManagerMap(@Nullable Map<String, S0> map) {
        this.A0 = map;
    }

    public final void setUnloaded(boolean z2) {
        this.z0 = z2;
    }

    public final void setUseCustomClose(boolean z2) {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "setUseCustomClose " + this + ' ' + z2);
        }
        this.x = z2;
    }

    public void setViewTouchTimestamp(long j2) {
        this.g = j2;
    }

    public final void setWatermark(@NotNull WatermarkData watermarkData) {
        C8255OooO0o0.OooOOO0(watermarkData, "watermarkData");
        if (getAdConfig().getWatermarkEnabled()) {
            byte[] decode = Base64.decode(watermarkData.getWatermarkBase64EncodedString(), 0);
            C8255OooO0o0.OooOO0o(decode, "decode(...)");
            getViewTreeObserver().addOnGlobalLayoutListener(new C3403Oooo0O0(this, 1, decode, watermarkData));
            return;
        }
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "Watermark disabled from config. ignoring...");
        }
    }

    public final void stopLoading() {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "stopLoading "));
        }
        if (!this.D.get()) {
            super.stopLoading();
        }
    }

    public final void t() {
        byte b2;
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "setFallbackImpressionType "));
        }
        String adType = getAdType();
        if (C8255OooO0o0.OooO0o(adType, "banner")) {
            AdConfig adConfig = this.q;
            if (adConfig != null) {
                b2 = adConfig.getViewability().getBannerImpressionType();
            } else {
                C8255OooO0o0.Ooooo00("mAdConfig");
                throw null;
            }
        } else if (C8255OooO0o0.OooO0o(adType, MimeTypes.BASE_TYPE_AUDIO)) {
            AdConfig adConfig2 = this.q;
            if (adConfig2 != null) {
                b2 = adConfig2.getViewability().getAudioImpressionType();
            } else {
                C8255OooO0o0.Ooooo00("mAdConfig");
                throw null;
            }
        } else {
            AdConfig adConfig3 = this.q;
            if (adConfig3 != null) {
                b2 = adConfig3.getViewability().getInterstitialImpressionType();
            } else {
                C8255OooO0o0.Ooooo00("mAdConfig");
                throw null;
            }
        }
        this.j = b2;
    }

    public final void u() {
        C5810f5 f5Var;
        C5810f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str = P0;
            ((C5825g5) f5Var2).a(str, Wa.a(this, str, "TAG", "stopTrackingExposure "));
        }
        I i2 = this.v0;
        if (i2 == null) {
            return;
        }
        if (i2.i.compareAndSet(true, false)) {
            Throwable r1 = Result.m4394exceptionOrNullimpl(C6097z2.a(new G(i2)));
            if (r1 != null && (f5Var = i2.d) != null) {
                ((C5825g5) f5Var).b("AdExposureTracker", OooOOO0.OooO0o0(r1, new StringBuilder("Error stopping exposure tracking - ")));
                return;
            }
            return;
        }
        C5810f5 f5Var3 = i2.d;
        if (f5Var3 != null) {
            ((C5825g5) f5Var3).c("AdExposureTracker", "Exposure tracking is already stopped");
        }
    }

    public final void v() {
        new C6069x2(this, !this.x, !this.A, this.i).a(this.M0);
    }

    public final void w() {
        getListener().d(this);
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "ad dismissed");
        }
        C5810f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).a();
        }
        C5925n0 n0Var = this.s0;
        if (n0Var == null) {
            C8255OooO0o0.Ooooo00("adQualityManager");
            throw null;
        } else if (n0Var.d.get()) {
            n0Var.a("session end is already triggered");
        } else if (!n0Var.a.getEnabled()) {
            n0Var.a("config kill switch - false. ad quality will skip");
        } else if (n0Var.g == null) {
            n0Var.a("setup not done. ignore trigger");
        } else {
            n0Var.d.set(true);
            n0Var.a(false);
        }
    }

    public final void x() {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "updateActivitiesOrientationProperties "));
        }
        Activity activity = (Activity) this.k.get();
        if (activity != null && (activity instanceof InMobiAdActivity)) {
            K9 k9 = this.r0;
            C8255OooO0o0.OooOOO0(k9, "orientationProperties");
            R4 r4 = ((InMobiAdActivity) activity).a;
            if (r4 != null) {
                r4.a(k9);
            } else {
                C8255OooO0o0.Ooooo00("orientationHandler");
                throw null;
            }
        }
    }

    public final void y() {
        ((ScheduledThreadPoolExecutor) C5914m4.f4532b.getValue()).execute(new C6551Oooo000(this, 0));
    }

    public final void e() {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).c(str, Wa.a(this, str, "TAG", "disableHardwareAcceleration called. "));
        }
        try {
            setLayerType(1, (Paint) null);
        } catch (Exception e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public final void d(boolean z2) {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "processDisableCloseRegionRequest " + this + ' ' + z2);
        }
        this.A = z2;
        v();
    }

    public final void a(String str, String str2, boolean z2) {
        Activity activity;
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(str2, "templateInfoStr");
        try {
            JSONObject jSONObject = new JSONObject(str2);
            C5810f5 f5Var = this.i;
            if (f5Var != null) {
                String str3 = P0;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) f5Var).a(str3, "report - " + getAdType() + " type - sdk - " + Build.VERSION.SDK_INT);
            }
            if (!C8255OooO0o0.OooO0o(getAdType(), "int") || Build.VERSION.SDK_INT < 29 || (activity = (Activity) this.k.get()) == null) {
                ScheduledExecutorService scheduledExecutorService = C5790e0.a;
                C5790e0.a(this, this, str, z2, jSONObject, this.B0);
                return;
            }
            ScheduledExecutorService scheduledExecutorService2 = C5790e0.a;
            C5790e0.a(activity, this, str, z2, jSONObject, this.B0);
        } catch (Exception e2) {
            C5810f5 f5Var2 = this.i;
            if (f5Var2 != null) {
                String str4 = P0;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                ((C5825g5) f5Var2).a(str4, "issue wile reporting ad", e2);
            }
        }
    }

    public final boolean d() {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "canRedirectExternally Called");
        }
        return !getRenderingConfig().getAutoRedirectionEnforcement() || (getViewTouchTimestamp() != -1 && SystemClock.elapsedRealtime() - getViewTouchTimestamp() < getRenderingConfig().getUserTouchResetTime());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00ab, code lost:
        if (r5.r == false) goto L_0x00b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00af, code lost:
        if (r5.H == false) goto L_0x00b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00b1, code lost:
        r0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00b2, code lost:
        r6 = r5.i;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00b4, code lost:
        if (r6 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00b6, code lost:
        r2 = P0;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, "TAG");
        ((com.inmobi.media.C5825g5) r6).c(r2, "HTML5 video supported:" + r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:?, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:?, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:?, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(java.lang.String r6) {
        /*
            r5 = this;
            com.inmobi.media.f5 r0 = r5.i
            java.lang.String r1 = "TAG"
            if (r0 == 0) goto L_0x0026
            java.lang.String r2 = P0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r1)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "supports "
            r3.<init>(r4)
            r3.append(r5)
            r4 = 32
            r3.append(r4)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.c(r2, r3)
        L_0x0026:
            r0 = 0
            if (r6 == 0) goto L_0x00d9
            int r2 = r6.hashCode()
            r3 = 1
            switch(r2) {
                case -1886160473: goto L_0x00cf;
                case -1647691422: goto L_0x00a0;
                case -168584769: goto L_0x005c;
                case 1137617595: goto L_0x004e;
                case 1509574865: goto L_0x0044;
                case 1642189884: goto L_0x003a;
                case 1772979069: goto L_0x0033;
                default: goto L_0x0031;
            }
        L_0x0031:
            goto L_0x00d9
        L_0x0033:
            java.lang.String r1 = "redirectFraudDetection"
            r6.equals(r1)
            goto L_0x00d9
        L_0x003a:
            java.lang.String r1 = "saveContent"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L_0x00d8
            goto L_0x00d9
        L_0x0044:
            java.lang.String r2 = "html5video"
            boolean r6 = r6.equals(r2)
            if (r6 != 0) goto L_0x00a9
            goto L_0x00d9
        L_0x004e:
            java.lang.String r1 = "immersive"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L_0x0058
            goto L_0x00d9
        L_0x0058:
            boolean r0 = r5.H0
            goto L_0x00d9
        L_0x005c:
            java.lang.String r2 = "edge-to-edge"
            boolean r6 = r6.equals(r2)
            if (r6 != 0) goto L_0x0066
            goto L_0x00d9
        L_0x0066:
            byte r6 = r5.getPlacementType()
            if (r6 == r3) goto L_0x007d
            com.inmobi.media.f5 r6 = r5.i
            if (r6 == 0) goto L_0x007c
            java.lang.String r2 = P0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r1)
            com.inmobi.media.g5 r6 = (com.inmobi.media.C5825g5) r6
            java.lang.String r1 = "EDGE_TO_EDGE is only supported for fullscreen ads. supports(edge-to-edge) = false"
            r6.b(r2, r1)
        L_0x007c:
            return r0
        L_0x007d:
            boolean r6 = r5.H0
            if (r6 == 0) goto L_0x0092
            com.inmobi.media.f5 r6 = r5.i
            if (r6 == 0) goto L_0x0091
            java.lang.String r2 = P0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r1)
            com.inmobi.media.g5 r6 = (com.inmobi.media.C5825g5) r6
            java.lang.String r1 = "Ad is in Immersive mode. supports(edge-to-edge) = false"
            r6.b(r2, r1)
        L_0x0091:
            return r0
        L_0x0092:
            android.content.Context r6 = r5.getContext()
            java.lang.String r0 = "getContext(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r0)
            boolean r0 = com.inmobi.media.C6083y2.a((android.content.Context) r6)
            goto L_0x00d9
        L_0x00a0:
            java.lang.String r2 = "inlineVideo"
            boolean r6 = r6.equals(r2)
            if (r6 != 0) goto L_0x00a9
            goto L_0x00d9
        L_0x00a9:
            boolean r6 = r5.r
            if (r6 == 0) goto L_0x00b2
            boolean r6 = r5.H
            if (r6 == 0) goto L_0x00b2
            r0 = r3
        L_0x00b2:
            com.inmobi.media.f5 r6 = r5.i
            if (r6 == 0) goto L_0x00d9
            java.lang.String r2 = P0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "HTML5 video supported:"
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            com.inmobi.media.g5 r6 = (com.inmobi.media.C5825g5) r6
            r6.c(r2, r1)
            goto L_0x00d9
        L_0x00cf:
            java.lang.String r1 = "playVideo"
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L_0x00d8
            goto L_0x00d9
        L_0x00d8:
            r0 = r3
        L_0x00d9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Ya.e(java.lang.String):boolean");
    }

    public static final void a(Ya ya) {
        C5810f5 f5Var;
        C8255OooO0o0.OooOOO0(ya, "this$0");
        if (!ya.isAttachedToWindow() && (f5Var = ya.i) != null) {
            ((C5825g5) f5Var).a();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v15, resolved type: com.inmobi.media.Za} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v33, resolved type: com.inmobi.media.U3} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v35, resolved type: com.inmobi.media.Za} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v36, resolved type: com.inmobi.media.Za} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.inmobi.media.C5741ab r24, com.inmobi.commons.core.configs.AdConfig r25) {
        /*
            r23 = this;
            r0 = r23
            r1 = r25
            java.lang.String r2 = "frame"
            java.lang.String r3 = "pixel"
            java.lang.String r4 = "view"
            java.lang.String r5 = "time"
            java.lang.String r6 = "type"
            java.lang.String r7 = "adConfig"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r7)
            com.inmobi.media.f5 r7 = r0.i
            java.lang.String r8 = "TAG"
            if (r7 == 0) goto L_0x0026
            java.lang.String r9 = P0
            java.lang.String r10 = "initialize "
            java.lang.String r10 = com.inmobi.media.Wa.a(r0, r9, r8, r10)
            com.inmobi.media.g5 r7 = (com.inmobi.media.C5825g5) r7
            r7.c(r9, r10)
        L_0x0026:
            java.lang.String r7 = r0.D0
            java.lang.String r9 = "htmlUrl"
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r9)
            r9 = 2
            if (r7 == 0) goto L_0x0038
            android.webkit.WebSettings r7 = r23.getSettings()
            r7.setMixedContentMode(r9)
        L_0x0038:
            r0.q = r1
            com.inmobi.media.f5 r7 = r0.i
            if (r7 == 0) goto L_0x004b
            java.lang.String r10 = P0
            java.lang.String r11 = "setImpressionParams "
            java.lang.String r11 = com.inmobi.media.Wa.a(r0, r10, r8, r11)
            com.inmobi.media.g5 r7 = (com.inmobi.media.C5825g5) r7
            r7.a(r10, r11)
        L_0x004b:
            java.util.Set r7 = r0.c
            if (r7 != 0) goto L_0x0056
            r23.s()
        L_0x0052:
            r2 = r24
            goto L_0x0156
        L_0x0056:
            r23.s()     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            java.util.Set r7 = r0.c     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
        L_0x005f:
            boolean r12 = r7.hasNext()     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            if (r12 == 0) goto L_0x0052
            java.lang.Object r12 = r7.next()     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            com.inmobi.media.Hc r12 = (com.inmobi.media.Hc) r12     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            byte r13 = r12.a     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            if (r13 != r9) goto L_0x005f
            java.util.HashMap r13 = r12.f4360b     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            boolean r13 = r13.containsKey(r6)     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            java.lang.String r14 = "null cannot be cast to non-null type kotlin.Int"
            if (r13 == 0) goto L_0x008c
            java.util.HashMap r13 = r12.f4360b     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            java.lang.Object r13 = r13.get(r6)     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r13, r14)     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            java.lang.Integer r13 = (java.lang.Integer) r13     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            int r13 = r13.intValue()     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            byte r13 = (byte) r13     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            r0.j = r13     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            goto L_0x008f
        L_0x008c:
            r23.t()     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
        L_0x008f:
            java.util.HashMap r13 = r12.f4360b     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            boolean r13 = r13.containsKey(r5)     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            if (r13 == 0) goto L_0x00a9
            java.util.HashMap r13 = r12.f4360b     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            java.lang.Object r13 = r13.get(r5)     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r13, r14)     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            java.lang.Integer r13 = (java.lang.Integer) r13     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            int r13 = r13.intValue()     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            r0.i0 = r13     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            goto L_0x00ac
        L_0x00a9:
            r23.r()     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
        L_0x00ac:
            java.util.HashMap r13 = r12.f4360b     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            boolean r13 = r13.containsKey(r4)     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            if (r13 == 0) goto L_0x00c6
            java.util.HashMap r13 = r12.f4360b     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            java.lang.Object r13 = r13.get(r4)     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r13, r14)     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            java.lang.Integer r13 = (java.lang.Integer) r13     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            int r13 = r13.intValue()     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            r0.j0 = r13     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            goto L_0x00c9
        L_0x00c6:
            r23.q()     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
        L_0x00c9:
            byte r13 = r0.j     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            if (r13 != r9) goto L_0x005f
            java.util.HashMap r13 = r12.f4360b     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            boolean r13 = r13.containsKey(r3)     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            if (r13 == 0) goto L_0x00e7
            java.util.HashMap r13 = r12.f4360b     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            java.lang.Object r13 = r13.get(r3)     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r13, r14)     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            java.lang.Integer r13 = (java.lang.Integer) r13     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            int r13 = r13.intValue()     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            r0.f0 = r13     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            goto L_0x00ea
        L_0x00e7:
            r23.t()     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
        L_0x00ea:
            java.util.HashMap r13 = r12.f4360b     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            boolean r13 = r13.containsKey(r2)     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            if (r13 == 0) goto L_0x0127
            java.util.HashMap r12 = r12.f4360b     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            java.lang.Object r12 = r12.get(r2)     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            boolean r13 = r12 instanceof org.json.JSONArray     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            if (r13 == 0) goto L_0x00ff
            org.json.JSONArray r12 = (org.json.JSONArray) r12     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            goto L_0x0100
        L_0x00ff:
            r12 = 0
        L_0x0100:
            if (r12 == 0) goto L_0x005f
            int r13 = r12.length()     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            int[] r13 = new int[r13]     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            r0.d0 = r13     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            int r13 = r12.length()     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            r15 = 0
        L_0x010f:
            if (r15 >= r13) goto L_0x005f
            int[] r10 = r0.d0     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            if (r10 == 0) goto L_0x0124
            java.lang.Object r11 = r12.get(r15)     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r11, r14)     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            java.lang.Integer r11 = (java.lang.Integer) r11     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            int r11 = r11.intValue()     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            r10[r15] = r11     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
        L_0x0124:
            int r15 = r15 + 1
            goto L_0x010f
        L_0x0127:
            r23.t()     // Catch:{ JSONException -> 0x0141, Exception -> 0x012c }
            goto L_0x005f
        L_0x012c:
            com.inmobi.media.f5 r2 = r0.i
            if (r2 == 0) goto L_0x013c
            java.lang.String r3 = P0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r8)
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            java.lang.String r4 = "SDK encountered an unexpected error in parsing impression parameters"
            r2.b(r3, r4)
        L_0x013c:
            r23.s()
            goto L_0x0052
        L_0x0141:
            com.inmobi.media.f5 r2 = r0.i
            if (r2 == 0) goto L_0x0151
            java.lang.String r3 = P0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r8)
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            java.lang.String r4 = "Exception in parsing the impressionType and pixel frame"
            r2.b(r3, r4)
        L_0x0151:
            r23.s()
            goto L_0x0052
        L_0x0156:
            r0.m = r2
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            android.view.ViewParent r3 = r23.getParent()
            boolean r4 = r3 instanceof android.view.ViewGroup
            if (r4 == 0) goto L_0x0165
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            goto L_0x0166
        L_0x0165:
            r3 = 0
        L_0x0166:
            r2.<init>(r3)
            r0.l = r2
            com.inmobi.commons.core.configs.AdConfig$RenderingConfig r2 = r23.getRenderingConfig()
            int r2 = r2.getWebviewBackgroundColor()
            r0.setBackgroundColor(r2)
            com.inmobi.media.a7 r2 = new com.inmobi.media.a7
            com.inmobi.commons.core.configs.AdConfig$MraidConfig r3 = r23.getMraidConfig()
            java.lang.String r17 = r3.getUrl()
            com.inmobi.commons.core.configs.AdConfig$MraidConfig r3 = r23.getMraidConfig()
            int r18 = r3.getMaxRetries()
            com.inmobi.commons.core.configs.AdConfig$MraidConfig r3 = r23.getMraidConfig()
            int r19 = r3.getRetryInterval()
            com.inmobi.commons.core.configs.AdConfig$MraidConfig r3 = r23.getMraidConfig()
            long r20 = r3.getExpiry()
            com.inmobi.media.f5 r3 = r0.i
            r16 = r2
            r22 = r3
            r16.<init>(r17, r18, r19, r20, r22)
            r2.a()
            r0.setImportantForAccessibility(r9)
            r2 = 0
            r0.setScrollable(r2)
            int r3 = android.os.Build.VERSION.SDK_INT
            android.webkit.WebSettings r4 = r23.getSettings()
            r4.setMediaPlaybackRequiresUserGesture(r2)
            android.webkit.WebSettings r2 = r23.getSettings()
            r4 = 1
            r2.setJavaScriptEnabled(r4)
            android.webkit.WebSettings r2 = r23.getSettings()
            com.inmobi.commons.core.configs.AdConfig r5 = r23.getAdConfig()
            com.inmobi.commons.core.configs.AdConfig$RenderingConfig r5 = r5.getRendering()
            boolean r5 = r5.getEnableDomStorage()
            r2.setDomStorageEnabled(r5)
            android.webkit.WebSettings r2 = r23.getSettings()
            r2.setGeolocationEnabled(r4)
            boolean r2 = r0.e
            if (r2 == 0) goto L_0x01fa
            com.inmobi.media.f5 r2 = r0.i
            if (r2 == 0) goto L_0x01ea
            java.lang.String r5 = P0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r8)
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            java.lang.String r6 = "view is in-app browser. Using EmbeddedBrowserViewClient."
            r2.c(r5, r6)
        L_0x01ea:
            com.inmobi.media.U3 r2 = new com.inmobi.media.U3
            com.inmobi.media.Ma r5 = com.inmobi.media.Ma.a
            com.inmobi.media.Na r6 = com.inmobi.media.Na.a
            com.inmobi.media.f5 r7 = r0.i
            java.lang.String r8 = "IN_CUSTOM_BROWSER"
            r2.<init>(r8, r5, r6, r7)
            r0.o0 = r2
            goto L_0x0260
        L_0x01fa:
            com.inmobi.media.f5 r2 = r0.i
            if (r2 == 0) goto L_0x020a
            java.lang.String r5 = P0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r8)
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            java.lang.String r6 = "view is ad. Using RenderViewClient"
            r2.c(r5, r6)
        L_0x020a:
            com.inmobi.media.Za r2 = new com.inmobi.media.Za
            com.inmobi.media.fb r5 = r0.O
            com.inmobi.media.f5 r6 = r0.i
            com.inmobi.media.Oa r7 = new com.inmobi.media.Oa
            r7.<init>(r0)
            r2.<init>(r5, r6, r7)
            java.lang.String r5 = r23.getAdType()
            java.lang.String r6 = "banner"
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r6)
            java.lang.String r7 = "mAdConfig"
            if (r6 == 0) goto L_0x0238
            com.inmobi.commons.core.configs.AdConfig r5 = r0.q
            if (r5 == 0) goto L_0x0233
            com.inmobi.commons.core.configs.AdConfig$RenderingConfig r5 = r5.getRendering()
            int r5 = r5.getBannerNetworkLoadsLimit()
            goto L_0x025e
        L_0x0233:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r7)
            r6 = 0
            throw r6
        L_0x0238:
            r6 = 0
            java.lang.String r8 = "audio"
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r8)
            if (r5 == 0) goto L_0x0252
            com.inmobi.commons.core.configs.AdConfig r5 = r0.q
            if (r5 == 0) goto L_0x024e
            com.inmobi.commons.core.configs.AdConfig$RenderingConfig r5 = r5.getRendering()
            int r5 = r5.getAudioNetworkLoadsLimit()
            goto L_0x025e
        L_0x024e:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r7)
            throw r6
        L_0x0252:
            com.inmobi.commons.core.configs.AdConfig r5 = r0.q
            if (r5 == 0) goto L_0x02c5
            com.inmobi.commons.core.configs.AdConfig$RenderingConfig r5 = r5.getRendering()
            int r5 = r5.getOtherNetworkLoadsLimit()
        L_0x025e:
            r2.f4434b = r5
        L_0x0260:
            r0.setWebViewClient(r2)
            boolean r2 = r0.e
            if (r2 == 0) goto L_0x027b
            com.inmobi.commons.core.configs.AdConfig r2 = r23.getAdConfig()
            boolean r2 = r2.getEnableCookiesOnInAppBrowser()
            if (r2 == 0) goto L_0x027b
            android.webkit.CookieManager r2 = android.webkit.CookieManager.getInstance()
            r2.setAcceptCookie(r4)
            r2.setAcceptThirdPartyCookies(r0, r4)
        L_0x027b:
            com.inmobi.media.Ua r2 = r0.K0
            r0.setWebChromeClient(r2)
            boolean r2 = r0.e
            if (r2 != 0) goto L_0x0296
            com.inmobi.media.X5 r2 = new com.inmobi.media.X5
            byte r4 = r0.f4447b
            r2.<init>(r4, r0)
            com.inmobi.media.f5 r4 = r0.i
            if (r4 == 0) goto L_0x0291
            r2.d = r4
        L_0x0291:
            java.lang.String r4 = "sdkController"
            r0.addJavascriptInterface(r2, r4)
        L_0x0296:
            com.inmobi.media.f7 r2 = new com.inmobi.media.f7
            com.inmobi.media.f5 r4 = r0.i
            r2.<init>(r0, r4)
            r0.p = r2
            com.inmobi.media.n0 r2 = new com.inmobi.media.n0
            com.inmobi.commons.core.configs.AdConfig$AdQualityConfig r1 = r25.getAdQuality()
            com.inmobi.media.f5 r4 = r0.i
            r2.<init>(r1, r4)
            r0.s0 = r2
            r1 = 29
            if (r3 < r1) goto L_0x02c4
            com.inmobi.media.db r1 = new com.inmobi.media.db
            com.inmobi.media.f5 r2 = r0.i
            com.inmobi.media.fb r3 = r0.O
            r1.<init>(r2, r3)
            oOOO0O0O.oO0oO00o.SJowARcXwM r2 = com.inmobi.media.C5914m4.f4532b
            java.lang.Object r2 = r2.getValue()
            java.util.concurrent.ScheduledThreadPoolExecutor r2 = (java.util.concurrent.ScheduledThreadPoolExecutor) r2
            r0.setWebViewRenderProcessClient(r2, r1)
        L_0x02c4:
            return
        L_0x02c5:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r7)
            r1 = 0
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Ya.a(com.inmobi.media.ab, com.inmobi.commons.core.configs.AdConfig):void");
    }

    public final boolean c() {
        return this.D.get();
    }

    public final void c(String str) {
        C5816fb fbVar = this.O;
        if (fbVar != null) {
            fbVar.b();
        }
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str2 = P0;
            ((C5825g5) f5Var).a(str2, Wa.a(this, str2, "TAG", "loadDataInWebView "));
        }
        this.G = false;
        if (!this.D.get()) {
            C8255OooO0o0.OooOO0(str);
            loadDataWithBaseURL("", str, "text/html", C.UTF8_NAME, (String) null);
        }
    }

    public static final void c(Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "this$0");
        synchronized (ya.n) {
            try {
                if ("Loading".equals(ya.o)) {
                    C5810f5 f5Var = ya.i;
                    if (f5Var != null) {
                        String str = P0;
                        C8255OooO0o0.OooOO0o(str, "TAG");
                        ((C5825g5) f5Var).a(str, "updateWebViewLoaded " + ya);
                    }
                    ya.getListener().f(ya);
                    ya.setAndUpdateViewState("Default");
                    C5810f5 f5Var2 = ya.i;
                    if (f5Var2 != null) {
                        String str2 = P0;
                        C8255OooO0o0.OooOO0o(str2, "TAG");
                        ((C5825g5) f5Var2).a(str2, "updateWebViewLoaded state changed to " + ya.o);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(String str) {
        C8255OooO0o0.OooOOO0(str, "js");
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str2 = P0;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) f5Var).c(str2, "injectJavaScript " + this + " - " + str);
        }
        new Handler(getContainerContext().getMainLooper()).postAtFrontOfQueue(new C6530OooOO0o(6, (Object) this, (Object) str));
    }

    public final void b(String str, String str2) {
        C8255OooO0o0.OooOOO0(str2, "url");
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str3 = P0;
            ((C5825g5) f5Var).a(str3, Wa.a(this, str3, "TAG", "processMediaPlaybackRequest "));
        }
        if (this.z0) {
            C5810f5 f5Var2 = this.i;
            if (f5Var2 != null) {
                String str4 = P0;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                ((C5825g5) f5Var2).b(str4, "Media playback is not allowed after unload! Ignoring request ...");
            }
        } else if (1 != this.f4447b) {
            C5810f5 f5Var3 = this.i;
            if (f5Var3 != null) {
                String str5 = P0;
                C8255OooO0o0.OooOO0o(str5, "TAG");
                ((C5825g5) f5Var3).b(str5, "Media playback is only supported on full screen ads! Ignoring request ...");
            }
        } else {
            Activity activity = (Activity) this.k.get();
            if (activity == null) {
                C5810f5 f5Var4 = this.i;
                if (f5Var4 != null) {
                    String str6 = P0;
                    C8255OooO0o0.OooOO0o(str6, "TAG");
                    ((C5825g5) f5Var4).b(str6, "Media playback is  not allowed before it is visible! Ignoring request ...");
                }
                a(str, "Media playback is  not allowed before it is visible! Ignoring request ...", "playVideo");
                return;
            }
            C5812f7 f7Var = this.p;
            if (f7Var != null) {
                f7Var.a(str2, activity);
            }
        }
    }

    public static final void b(Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "this$0");
        ya.getListener().j(ya);
    }

    public final void b(String str, String str2, String str3) {
        C8255OooO0o0.OooOOO0(str2, "contentId");
        C8255OooO0o0.OooOOO0(str3, "url");
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str4 = P0;
            ((C5825g5) f5Var).c(str4, Wa.a(this, str4, "TAG", "processSaveContentRequest "));
        }
        C5810f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str5 = P0;
            C8255OooO0o0.OooOO0o(str5, "TAG");
            ((C5825g5) f5Var2).a(str5, "saveContent called: content ID: " + str2 + "; URL: " + str3);
        }
        if (!e("saveContent")) {
            C5810f5 f5Var3 = this.i;
            if (f5Var3 != null) {
                String str6 = P0;
                C8255OooO0o0.OooOO0o(str6, "TAG");
                ((C5825g5) f5Var3).b(str6, "saveContent called despite the fact that it is not supported");
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", str3);
                jSONObject.put("reason", 7);
            } catch (JSONException unused) {
            }
            String jSONObject2 = jSONObject.toString();
            C8255OooO0o0.OooOO0o(jSONObject2, "toString(...)");
            a(str, C2371HISPj7KHQ7.OooO00o("sendSaveContentResult(\"saveContent_", str2, "\", 'failed', \"", C8337OooOOo0.o00oO0o(jSONObject2, "\"", "\\\"", false), "\");"));
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(new C6105za((byte) -1, str3));
        C5879k kVar = new C5879k(OooOOO0.cWbN6pumKk("toString(...)"), hashSet, this.L0, str2, 2);
        kVar.c = str;
        C5984r1.a(kVar);
    }

    public final void b(boolean z2) {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).c(str, Wa.a(this, str, "TAG", "fireNextAdShowComplete "));
        }
        String str2 = "window.imraidview.broadcastEvent('adShowSuccess'," + z2 + ");";
        C5810f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str3 = P0;
            C8255OooO0o0.OooOO0o(str3, "TAG");
            ((C5825g5) f5Var2).a(str3, str2 + " Index: " + getCurrentRenderingPodAdIndex());
        }
        b(str2);
    }

    public final void a(byte b2, Map map) {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "fireEvent " + this + " 2");
        }
    }

    public final void a(String str) {
        C8255OooO0o0.OooOOO0(str, "mraidApi");
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str2 = P0;
            ((C5825g5) f5Var).a(str2, Wa.a(this, str2, "TAG", "sendFraudBeaconAndTelemetryEvent "));
        }
        C5810f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str3 = P0;
            C8255OooO0o0.OooOO0o(str3, "TAG");
            ((C5825g5) f5Var2).a(str3, "fireDetectAutoRedirectFraud " + this + ' ' + str);
        }
        b("window.mraidview.fireRedirectFraudBeacon('" + str + "')");
        String adType = getAdType();
        if (adType == null) {
            adType = "banner";
        }
        C5810f5 f5Var3 = this.i;
        if (f5Var3 != null) {
            String str4 = P0;
            C8255OooO0o0.OooOO0o(str4, "TAG");
            ((C5825g5) f5Var3).c(str4, "sendTelemetryForAutoRedirectFraud " + this + ' ' + str + ' ' + adType);
        }
        HashMap hashMap = new HashMap();
        String creativeId = getCreativeId();
        if (creativeId != null) {
            hashMap.put("creativeId", creativeId);
        }
        hashMap.put("trigger", str);
        String impressionId = getImpressionId();
        if (impressionId != null) {
            hashMap.put("impressionId", impressionId);
        }
        hashMap.put("adType", adType);
        C5810f5 f5Var4 = this.i;
        if (f5Var4 != null) {
            String str5 = P0;
            ((C5825g5) f5Var4).a(str5, Wa.a(this, str5, "TAG", "processTelemetryEvent "));
        }
        getListener().a("BlockAutoRedirection", (Map) hashMap);
    }

    public final void a(boolean z2) {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "fireNextAdLoadComplete "));
        }
        String str2 = "window.imraidview.broadcastEvent('adLoadSuccess'," + z2 + ");";
        C5810f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str3 = P0;
            C8255OooO0o0.OooOO0o(str3, "TAG");
            ((C5825g5) f5Var2).c(str3, str2 + " Index: " + getCurrentRenderingPodAdIndex());
        }
        b(str2);
    }

    public final void a(String str, String str2, String str3) {
        C8255OooO0o0.OooOOO0(str2, "message");
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str4 = P0;
            C8255OooO0o0.OooOO0o(str4, "TAG");
            StringBuilder sb = new StringBuilder("fireError ");
            sb.append(this);
            sb.append(" - ");
            ((C5825g5) f5Var).a(str4, C0810OooO0o.OooOO0O(sb, str2, " - ", str3));
        }
        if (str != null && str3 != null) {
            a(str, C2371HISPj7KHQ7.OooO00o("broadcastEvent('error',\"", str2, "\", \"", str3, "\")"));
        }
    }

    public final void a(String str, String str2) {
        C8255OooO0o0.OooOOO0(str2, "callback");
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str3 = P0;
            ((C5825g5) f5Var).a(str3, Wa.a(this, str3, "TAG", "fireJavaScriptCallback "));
        }
        if (str != null) {
            b(str + '.' + str2);
        }
    }

    public static final void a(Ya ya, String str) {
        C8255OooO0o0.OooOOO0(ya, "this$0");
        C8255OooO0o0.OooOOO0(str, "$js");
        try {
            if (!ya.D.get()) {
                String str2 = "javascript:try{" + str + "}catch(e){}";
                C5810f5 f5Var = ya.i;
                if (f5Var != null) {
                    String str3 = P0;
                    C8255OooO0o0.OooOO0o(str3, "TAG");
                    ((C5825g5) f5Var).a(str3, "Injecting javascript");
                }
                C5810f5 f5Var2 = ya.i;
                if (f5Var2 != null) {
                    String str4 = P0;
                    C8255OooO0o0.OooOO0o(str4, "TAG");
                    ((C5825g5) f5Var2).c(str4, "evaluateScript " + ya);
                }
                ya.evaluateJavascript(str2, (ValueCallback) null);
            }
        } catch (Exception e2) {
            C5810f5 f5Var3 = ya.i;
            if (f5Var3 != null) {
                String str5 = P0;
                ((C5825g5) f5Var3).b(str5, Ed.a(e2, C5871j6.a(str5, "TAG", "SDK encountered an unexpected error injecting JavaScript in the Ad container; ")));
            }
        }
    }

    public final void a() {
        Z z2;
        Activity fullScreenActivity;
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "dismissCurrentViewContainer "));
        }
        C5812f7 f7Var = this.p;
        if (f7Var != null) {
            V6 v6 = f7Var.c;
            if (v6 != null) {
                v6.b();
            }
            f7Var.c = null;
        }
        if ("Default".equals(this.o)) {
            setAndUpdateViewState(C8024DxDJysLV5r.o0000oO0);
            ViewParent parent = getParent();
            if (1 == this.f4447b) {
                C5810f5 f5Var2 = this.i;
                if (f5Var2 != null) {
                    String str2 = P0;
                    ((C5825g5) f5Var2).a(str2, Wa.a(this, str2, "TAG", "finishFullScreenActivity "));
                }
                InMobiAdActivity.k.remove(hashCode());
                if (getFullScreenActivity() != null) {
                    Z z3 = this.V;
                    if (z3 == null || !z3.a(this)) {
                        Activity fullScreenActivity2 = getFullScreenActivity();
                        C8255OooO0o0.OooOO0O(fullScreenActivity2, "null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
                        ((InMobiAdActivity) fullScreenActivity2).e = true;
                        Activity fullScreenActivity3 = getFullScreenActivity();
                        if (fullScreenActivity3 != null) {
                            fullScreenActivity3.finish();
                        }
                        if (!(this.K == -1 || (fullScreenActivity = getFullScreenActivity()) == null)) {
                            fullScreenActivity.overridePendingTransition(0, this.K);
                        }
                    }
                } else {
                    if ("Default".equals(this.o)) {
                        setAndUpdateViewState(C8024DxDJysLV5r.o0000oO0);
                    }
                    w();
                }
            } else if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeAllViews();
            }
        }
        if (this.z == qd.VISIBLE && (z2 = this.V) != null) {
            z2.a(this, (Context) getFullScreenActivity());
        }
    }

    public final void a(I9 i9) {
        C8255OooO0o0.OooOOO0(i9, d9.h.n);
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "onOrientationUpdate "));
        }
    }

    public static final boolean a(Ya ya, JsResult jsResult) {
        C5810f5 f5Var = ya.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(ya, str, "TAG", "shouldRenderPopup "));
        }
        if (ya.getRenderingConfig().shouldRenderPopup()) {
            return true;
        }
        jsResult.cancel();
        C5810f5 f5Var2 = ya.i;
        if (f5Var2 != null) {
            String str2 = P0;
            ((C5825g5) f5Var2).a(str2, Wa.a(ya, str2, "TAG", "firePopupBlockedEvent "));
        }
        ya.b("window.mraidview.popupBlocked('popupBlocked')");
        return false;
    }

    public static final void a(Ya ya, String str, String str2, String str3) {
        C5810f5 f5Var = ya.i;
        if (f5Var != null) {
            String str4 = P0;
            C8255OooO0o0.OooOO0o(str4, "TAG");
            ((C5825g5) f5Var).a(str4, "onUserLandingInitialized " + ya + " isInAppBrowser: " + ya.e);
        }
        ya.b("window.imraid.broadcastEvent('onUserLandingInitialized');");
        if (str2 != null) {
            ya.a(str2, C2371HISPj7KHQ7.OooO00o("broadcastEvent('", str, "Successful','", str3, "');"));
        }
    }

    public final void a(JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "jsonObject");
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((C5825g5) f5Var).a(str, Wa.a(this, str, "TAG", "onCTLifeCycleEvent "));
        }
        b("window.imraid.broadcastEvent('onCTLifeCycleEvent', " + jSONObject + ");");
    }

    public final void a(String str, Map map) {
        C8255OooO0o0.OooOOO0(str, "trackerName");
        C8255OooO0o0.OooOOO0(map, "macros");
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str2 = P0;
            ((C5825g5) f5Var).a(str2, Wa.a(this, str2, "TAG", "fireLandingPageTracker "));
        }
        getListener().a(this, str, map);
    }

    public final void a(boolean z2, short s2) {
        C5810f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "fireRenderProcessGoneTelemetry");
        }
        C5816fb fbVar = this.O;
        if (fbVar != null) {
            LinkedHashMap OyIbF7L6XB = HISPj7KHQ7.OyIbF7L6XB(new Pair("source", "render_view_" + fbVar.a.a.b()), new Pair("isCrashed", Boolean.valueOf(z2)), new Pair("creativeId", fbVar.a.f), new Pair(IronSourceConstants.EVENTS_ERROR_CODE, Short.valueOf(s2)));
            C5862ic icVar = C5862ic.a;
            C5862ic.b("WebViewRenderProcessGoneEvent", OyIbF7L6XB, C5922mc.SDK);
        }
    }
}
