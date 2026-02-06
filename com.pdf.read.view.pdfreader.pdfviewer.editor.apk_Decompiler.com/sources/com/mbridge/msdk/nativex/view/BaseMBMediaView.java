package com.mbridge.msdk.nativex.view;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.URLUtil;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.InteractionType;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.iab.omid.library.mmadbridge.adsession.media.PlayerState;
import com.iab.omid.library.mmadbridge.adsession.media.Position;
import com.iab.omid.library.mmadbridge.adsession.media.VastProperties;
import com.ironsource.cs;
import com.ironsource.dc;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.download.download.ResourceManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.b1;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.nativex.view.MediaViewPlayerView;
import com.mbridge.msdk.nativex.view.mbfullview.BaseView;
import com.mbridge.msdk.nativex.view.mbfullview.MBridgeTopFullView;
import com.mbridge.msdk.out.BaseTrackingListener;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import com.mbridge.msdk.out.OnMBMediaViewListener;
import com.mbridge.msdk.out.OnMBMediaViewListenerPlus;
import com.mbridge.msdk.playercommon.VideoPlayerStatusListener;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.video.signal.communication.IRewardCommunication;
import com.mbridge.msdk.videocommon.view.MyImageView;
import com.mbridge.msdk.widget.MBAdChoice;
import com.unity3d.mediation.LevelPlayAdError;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class BaseMBMediaView extends LinearLayout implements VideoPlayerStatusListener, IRewardCommunication {
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_1_LANDING_PAGE = 1;
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_2_NORMAL_FULLSCREEN = 2;
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_3_NORMAL_FULLSCREEN_ENDCARD = 3;
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_4_NORMAL_FULLSCREEN_LP = 4;
    public static final int OPEN_FULLSCREEN_ON_VIDEO_TYPE_6_SMALLVIDEO = 6;
    public static final String TAG = "BaseMBMediaView";
    public static final int WHAT_VIEW_FULL_SCREEN = 2;
    public static final int WHAT_VIEW_SMALL_SCREEN = 1;
    private static int n0 = 2;
    private static int o0 = 1;
    /* access modifiers changed from: private */
    public WindVaneWebViewForNV A;
    /* access modifiers changed from: private */
    public MyImageView B;
    private ProgressBar C;
    /* access modifiers changed from: private */
    public View D;
    /* access modifiers changed from: private */
    public BaseView E;
    private RelativeLayout F;
    private RelativeLayout G;
    /* access modifiers changed from: private */
    public TextView H;
    private ProgressBar I;
    private RelativeLayout J;
    private int K;
    /* access modifiers changed from: private */
    public Handler L;
    /* access modifiers changed from: private */
    public CampaignEx M;
    private int N;
    private int O;
    private double P;
    private double Q;
    /* access modifiers changed from: private */
    public int R;
    /* access modifiers changed from: private */
    public int S;
    private w T;
    private SensorManager U;
    private Sensor V;
    private com.mbridge.msdk.videocommon.download.a W = null;
    private boolean a = true;
    /* access modifiers changed from: private */
    public s a0 = null;

    /* renamed from: b  reason: collision with root package name */
    private boolean f5757b = true;
    private OnMBMediaViewListener b0;
    private boolean c = true;
    private OnMBMediaViewListenerPlus c0;
    /* access modifiers changed from: private */
    public boolean d = true;
    private int d0;
    private boolean e = true;
    /* access modifiers changed from: private */
    public boolean e0 = false;
    private boolean f = false;
    private boolean f0 = false;
    private boolean g = true;
    private RelativeLayout g0;
    /* access modifiers changed from: private */
    public boolean h = false;
    private ImageView h0;
    /* access modifiers changed from: private */
    public volatile boolean i = false;
    /* access modifiers changed from: private */
    public int i0;
    /* access modifiers changed from: private */
    public volatile boolean j = false;
    /* access modifiers changed from: private */
    public boolean j0 = false;
    private boolean k = true;
    /* access modifiers changed from: private */
    public Context k0;
    private boolean l = true;
    private boolean l0 = false;
    private ArrayList<String> m = new ArrayList<>();
    private Runnable m0 = new h();
    private ArrayList<String> n = new ArrayList<>();
    private boolean o = false;
    /* access modifiers changed from: private */
    public boolean p = false;
    private AdSession q = null;
    private AdEvents r = null;
    /* access modifiers changed from: private */
    public MediaEvents s = null;
    private int t = 0;
    protected boolean u = false;
    /* access modifiers changed from: private */
    public MediaViewPlayerView v;
    private RelativeLayout w;
    private RelativeLayout x;
    private RelativeLayout y;
    private WindVaneWebViewForNV z;

    public class a implements View.OnClickListener {
        public a() {
        }

        public void onClick(View view) {
            BaseMBMediaView.this.l();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        public void onClick(View view) {
            BaseMBMediaView.this.g();
        }
    }

    public class c extends com.mbridge.msdk.widget.a {
        public c() {
        }

        public void a(View view) {
            try {
                BaseMBMediaView.this.a(view.getContext());
                if (BaseMBMediaView.this.s != null) {
                    try {
                        BaseMBMediaView.this.s.adUserInteraction(InteractionType.CLICK);
                        o0.a("omsdk", "bmnv adUserInteraction click");
                    } catch (Exception e) {
                        o0.b("omsdk", e.getMessage());
                    }
                }
            } catch (Exception e2) {
                o0.b(BaseMBMediaView.TAG, e2.getMessage());
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        public void run() {
            boolean unused = BaseMBMediaView.this.p = true;
            if (BaseMBMediaView.this.h) {
                TextView unused2 = BaseMBMediaView.this.H;
            }
        }
    }

    public class e extends com.mbridge.msdk.nativex.listener.b {
        public e() {
        }

        public void a() {
            BaseMBMediaView.this.exitFullScreen();
        }
    }

    public class g implements Runnable {
        public g() {
        }

        public void run() {
            try {
                com.mbridge.msdk.nativex.view.mbfullview.a.a(BaseMBMediaView.this.getContext()).a(BaseMBMediaView.this.E, BaseMBMediaView.this.i);
                if (BaseMBMediaView.this.i0 == 0) {
                    BaseMBMediaView.this.O();
                } else {
                    BaseMBMediaView.this.P();
                }
                BaseMBMediaView.this.u();
                BaseMBMediaView.this.o();
                BaseMBMediaView.this.x();
                if (BaseMBMediaView.this.A != null) {
                    BaseMBMediaView.this.A.orientation(BaseMBMediaView.this.i);
                }
            } catch (Exception e) {
                o0.b(BaseMBMediaView.TAG, e.getMessage());
            }
        }
    }

    public class h implements Runnable {
        public h() {
        }

        public void run() {
            try {
                if (!BaseMBMediaView.this.h) {
                    BaseMBMediaView baseMBMediaView = BaseMBMediaView.this;
                    if (!baseMBMediaView.a((View) baseMBMediaView)) {
                        BaseMBMediaView.this.A();
                    } else {
                        BaseMBMediaView.this.a0();
                    }
                }
                BaseMBMediaView.this.L.postDelayed(this, 300);
            } catch (Exception e) {
                o0.b(BaseMBMediaView.TAG, e.getMessage());
            }
        }
    }

    public static /* synthetic */ class i {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.mbridge.msdk.nativex.view.mbfullview.BaseView$a[] r0 = com.mbridge.msdk.nativex.view.mbfullview.BaseView.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.mbridge.msdk.nativex.view.mbfullview.BaseView$a r1 = com.mbridge.msdk.nativex.view.mbfullview.BaseView.a.FULL_MIDDLE_VIEW     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.mbridge.msdk.nativex.view.mbfullview.BaseView$a r1 = com.mbridge.msdk.nativex.view.mbfullview.BaseView.a.FULL_TOP_VIEW     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.nativex.view.BaseMBMediaView.i.<clinit>():void");
        }
    }

    public class j extends Handler {
        public j() {
        }

        public void handleMessage(Message message) {
            if (message != null) {
                try {
                    int i = message.what;
                    if (i == 1) {
                        BaseMBMediaView.this.S();
                    } else if (i == 3) {
                        Object obj = message.obj;
                        if (obj != null && (obj instanceof View)) {
                            if (BaseMBMediaView.this.a((View) obj)) {
                                BaseMBMediaView.this.E();
                            }
                        }
                    }
                } catch (Exception e) {
                    o0.b(BaseMBMediaView.TAG, e.getMessage());
                }
            }
        }
    }

    public class k extends com.mbridge.msdk.widget.a {
        public k() {
        }

        public void a(View view) {
            try {
                if (!BaseMBMediaView.this.h) {
                    BaseMBMediaView.this.L();
                }
                BaseMBMediaView.this.v.showSoundIndicator(true);
                BaseMBMediaView.this.v.showProgressView(true);
                if (BaseMBMediaView.this.d && !BaseMBMediaView.this.h && (BaseMBMediaView.this.D == null || BaseMBMediaView.this.D.getParent() == null)) {
                    if (!BaseMBMediaView.this.v.halfLoadingViewisVisible()) {
                        if (BaseMBMediaView.this.v.isPlaying()) {
                            BaseMBMediaView.this.a();
                            return;
                        }
                    }
                    o0.c(BaseMBMediaView.TAG, "is loading or no playing return;");
                } else if (BaseMBMediaView.this.h) {
                    o0.c(BaseMBMediaView.TAG, "fullScreenShowUI");
                    BaseMBMediaView.this.l();
                } else {
                    if (BaseMBMediaView.this.k0 != null) {
                        BaseMBMediaView baseMBMediaView = BaseMBMediaView.this;
                        baseMBMediaView.a(baseMBMediaView.k0);
                    } else {
                        BaseMBMediaView.this.a(view.getContext());
                    }
                    if (BaseMBMediaView.this.s != null) {
                        BaseMBMediaView.this.s.adUserInteraction(InteractionType.CLICK);
                        o0.a("omsdk", "mnv adUserInteraction click");
                    }
                }
            } catch (Exception e) {
                o0.b("omsdk", e.getMessage());
            } catch (Throwable th) {
                o0.b(BaseMBMediaView.TAG, th.getMessage(), th);
            }
        }
    }

    public class l implements com.mbridge.msdk.foundation.same.image.c {

        public class a extends com.mbridge.msdk.widget.a {
            public a() {
            }

            public void a(View view) {
                if (BaseMBMediaView.this.k0 != null) {
                    BaseMBMediaView baseMBMediaView = BaseMBMediaView.this;
                    baseMBMediaView.a(baseMBMediaView.k0);
                    return;
                }
                BaseMBMediaView.this.a(view.getContext());
            }
        }

        public l() {
        }

        public void onFailedLoad(String str, String str2) {
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (BaseMBMediaView.this.B != null && BaseMBMediaView.this.a0 == s.BIG_IMAGE) {
                if (bitmap != null) {
                    int unused = BaseMBMediaView.this.R = bitmap.getWidth();
                    int unused2 = BaseMBMediaView.this.S = bitmap.getHeight();
                    BaseMBMediaView.this.B.setImageUrl(str);
                    BaseMBMediaView.this.B.setImageBitmap(bitmap);
                }
                BaseMBMediaView.this.B.setOnClickListener(new a());
            }
        }
    }

    public class m extends com.mbridge.msdk.widget.a {
        public m() {
        }

        public void a(View view) {
            if (BaseMBMediaView.this.k0 != null) {
                BaseMBMediaView baseMBMediaView = BaseMBMediaView.this;
                baseMBMediaView.a(baseMBMediaView.k0);
            } else {
                BaseMBMediaView.this.a(view.getContext());
            }
            o0.c(BaseMBMediaView.TAG, "CLICK WEBVIEW LAYOUT ");
        }
    }

    public class n implements NativeListener.NativeTrackingListener {
        public n() {
        }

        public void onDismissLoading(Campaign campaign) {
        }

        public void onDownloadFinish(Campaign campaign) {
        }

        public void onDownloadProgress(int i) {
        }

        public void onDownloadStart(Campaign campaign) {
        }

        public void onFinishRedirection(Campaign campaign, String str) {
            try {
                BaseMBMediaView.this.n();
                BaseMBMediaView.this.m();
                BaseMBMediaView.this.a(campaign, str);
            } catch (Exception e) {
                o0.b(BaseMBMediaView.TAG, e.getMessage());
            }
        }

        public boolean onInterceptDefaultLoadingDialog() {
            return true;
        }

        public void onRedirectionFailed(Campaign campaign, String str) {
            try {
                BaseMBMediaView.this.n();
                BaseMBMediaView.this.m();
                BaseMBMediaView.this.b(campaign, str);
            } catch (Exception e) {
                o0.b(BaseMBMediaView.TAG, e.getMessage());
            }
        }

        public void onShowLoading(Campaign campaign) {
        }

        public void onStartRedirection(Campaign campaign, String str) {
            try {
                BaseMBMediaView.this.Y();
                BaseMBMediaView.this.W();
                BaseMBMediaView.this.c(campaign, str);
            } catch (Exception e) {
                o0.b(BaseMBMediaView.TAG, e.getMessage());
            }
        }
    }

    public class o implements Runnable {
        final /* synthetic */ String a;

        public o(String str) {
            this.a = str;
        }

        public void run() {
            try {
                BaseMBMediaView.this.I();
                BaseMBMediaView.this.c(this.a);
                t0.a(BaseMBMediaView.this.M.getCampaignUnitId(), BaseMBMediaView.this.M, com.mbridge.msdk.foundation.same.a.x);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b(BaseMBMediaView.TAG, e.getMessage());
                }
            }
        }
    }

    public class p extends MediaViewPlayerView.h {
        public p(MediaViewPlayerView mediaViewPlayerView) {
            super(mediaViewPlayerView);
        }

        public void a() {
            int nvT2 = BaseMBMediaView.this.M.getNvT2();
            if (!BaseMBMediaView.this.h || !(nvT2 == 3 || nvT2 == 4)) {
                super.a();
                return;
            }
            WindVaneWebViewForNV l = BaseMBMediaView.this.getEndCardWebview();
            if (l != null) {
                View m = BaseMBMediaView.this.q();
                if (m == null) {
                    super.a();
                    return;
                }
                if (nvT2 == 3 && BaseMBMediaView.this.e0) {
                    com.mbridge.msdk.nativex.view.mbfullview.a.a(BaseMBMediaView.this.getContext()).a(m, BaseMBMediaView.this.E);
                    com.mbridge.msdk.mbnative.report.a.a(BaseMBMediaView.this.getContext(), BaseMBMediaView.this.M, BaseMBMediaView.this.M.getCampaignUnitId());
                } else if (nvT2 == 4) {
                    com.mbridge.msdk.nativex.view.mbfullview.a.a(BaseMBMediaView.this.getContext()).a(m, BaseMBMediaView.this.E);
                    String clickURL = BaseMBMediaView.this.M.getClickURL();
                    if (!TextUtils.isEmpty(clickURL)) {
                        com.mbridge.msdk.click.a.a(BaseMBMediaView.this.getContext(), BaseMBMediaView.this.M, BaseMBMediaView.this.getUnitId(), BaseMBMediaView.this.getAddNVT2ToNoticeURL(), true, false, com.mbridge.msdk.click.retry.a.o);
                        BaseMBMediaView.this.A.loadUrl(clickURL);
                    }
                } else {
                    super.a();
                    return;
                }
                l.webViewShow(BaseMBMediaView.this.M, BaseMBMediaView.this.getUnitId());
                l.orientation(BaseMBMediaView.this.i);
                return;
            }
            super.a();
        }
    }

    public class q implements View.OnClickListener {
        public q() {
        }

        public void onClick(View view) {
            BaseMBMediaView.this.exitFullScreen();
        }
    }

    public class r implements View.OnKeyListener {
        public r() {
        }

        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            try {
                if (keyEvent.getKeyCode() != 4) {
                    return false;
                }
                BaseMBMediaView.this.g();
                return true;
            } catch (Throwable th) {
                o0.b(BaseMBMediaView.TAG, th.getMessage());
                return false;
            }
        }
    }

    public enum s {
        BIG_IMAGE,
        f5764b,
        GIF
    }

    public static final class t implements Runnable {
        WeakReference<BaseMBMediaView> a;

        public t(BaseMBMediaView baseMBMediaView) {
            this.a = new WeakReference<>(baseMBMediaView);
        }

        public void run() {
            BaseMBMediaView baseMBMediaView = this.a.get();
            if (baseMBMediaView != null) {
                try {
                    if (baseMBMediaView.a0 != null && baseMBMediaView.a0 == s.BIG_IMAGE) {
                        baseMBMediaView.U();
                        s unused = baseMBMediaView.a0 = s.f5764b;
                        baseMBMediaView.changeNoticeURL();
                    }
                } catch (Throwable th) {
                    o0.b(BaseMBMediaView.TAG, th.getMessage(), th);
                }
            }
        }
    }

    public static final class v implements com.mbridge.msdk.mbsignalcommon.base.a {
        private v() {
        }

        public boolean a(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (s0.a.b(str)) {
                        s0.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, (NativeListener.NativeTrackingListener) null);
                        return true;
                    } else if (URLUtil.isNetworkUrl(str)) {
                        return false;
                    } else {
                        s0.a(com.mbridge.msdk.foundation.controller.c.m().d(), str, (BaseTrackingListener) null);
                        return true;
                    }
                }
            } catch (Exception e) {
                o0.b(BaseMBMediaView.TAG, e.getMessage());
            }
            return false;
        }

        public /* synthetic */ v(j jVar) {
            this();
        }
    }

    public class w implements SensorEventListener {

        public class a implements Runnable {
            public a() {
            }

            public void run() {
                try {
                    com.mbridge.msdk.nativex.view.mbfullview.a.a(BaseMBMediaView.this.getContext()).a(BaseMBMediaView.this.E, BaseMBMediaView.this.i);
                    BaseMBMediaView.this.O();
                    BaseMBMediaView.this.u();
                    BaseMBMediaView.this.o();
                    BaseMBMediaView.this.x();
                    if (BaseMBMediaView.this.A != null) {
                        BaseMBMediaView.this.A.orientation(BaseMBMediaView.this.i);
                    }
                } catch (Exception e) {
                    o0.b(BaseMBMediaView.TAG, e.getMessage());
                }
            }
        }

        public class b implements Runnable {
            public b() {
            }

            public void run() {
                try {
                    com.mbridge.msdk.nativex.view.mbfullview.a.a(BaseMBMediaView.this.getContext()).a(BaseMBMediaView.this.E, BaseMBMediaView.this.i);
                    BaseMBMediaView.this.P();
                    BaseMBMediaView.this.u();
                    BaseMBMediaView.this.o();
                    BaseMBMediaView.this.x();
                    if (BaseMBMediaView.this.A != null) {
                        BaseMBMediaView.this.A.orientation(BaseMBMediaView.this.i);
                    }
                } catch (Exception e) {
                    o0.b(BaseMBMediaView.TAG, e.getMessage());
                }
            }
        }

        private w() {
        }

        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        public void onSensorChanged(SensorEvent sensorEvent) {
            int i;
            if (!BaseMBMediaView.this.j0) {
                try {
                    float[] fArr = sensorEvent.values;
                    float f = -fArr[0];
                    float f2 = -fArr[1];
                    float f3 = -fArr[2];
                    if (((f2 * f2) + (f * f)) * 4.0f >= f3 * f3) {
                        i = 90 - Math.round(((float) Math.atan2((double) (-f2), (double) f)) * 57.29578f);
                        while (i >= 360) {
                            i -= 360;
                        }
                        while (i < 0) {
                            i += 360;
                        }
                    } else {
                        i = -1;
                    }
                    float w = BaseMBMediaView.this.getAllScreenWidth();
                    int h = t0.h(BaseMBMediaView.this.getContext());
                    if ((i <= 45 || i >= 135) && (i <= 225 || i >= 315)) {
                        if (((i > 135 && i < 225) || ((i > 315 && i < 360) || ((i >= 0 && i <= 45) || i == -1))) && w <= ((float) h) && BaseMBMediaView.this.j) {
                            boolean unused = BaseMBMediaView.this.i = false;
                            boolean unused2 = BaseMBMediaView.this.j = false;
                            BaseMBMediaView.this.L.postDelayed(new b(), 200);
                        }
                    } else if (w >= ((float) h) && !BaseMBMediaView.this.j) {
                        boolean unused3 = BaseMBMediaView.this.i = true;
                        boolean unused4 = BaseMBMediaView.this.j = true;
                        BaseMBMediaView.this.L.postDelayed(new a(), 200);
                    }
                } catch (Throwable th) {
                    o0.b(BaseMBMediaView.TAG, th.getMessage(), th);
                }
            }
        }

        public /* synthetic */ w(BaseMBMediaView baseMBMediaView, j jVar) {
            this();
        }
    }

    public static final class x implements com.mbridge.msdk.videocommon.listener.a {
        WeakReference<BaseMBMediaView> a;

        public x(BaseMBMediaView baseMBMediaView) {
            this.a = new WeakReference<>(baseMBMediaView);
        }

        public void a(String str, String str2) {
        }

        public void a(String str) {
            BaseMBMediaView baseMBMediaView = this.a.get();
            if (baseMBMediaView != null) {
                baseMBMediaView.L.post(new t(baseMBMediaView));
            }
        }
    }

    public static final class y extends WebViewClient {
        WeakReference<BaseMBMediaView> a;

        public y(BaseMBMediaView baseMBMediaView) {
            this.a = new WeakReference<>(baseMBMediaView);
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            try {
                BaseMBMediaView baseMBMediaView = this.a.get();
                if (baseMBMediaView != null && baseMBMediaView.a0 != null && baseMBMediaView.a0 == s.BIG_IMAGE) {
                    baseMBMediaView.R();
                    s unused = baseMBMediaView.a0 = s.GIF;
                    baseMBMediaView.changeNoticeURL();
                }
            } catch (Exception e) {
                o0.b(BaseMBMediaView.TAG, e.getMessage());
            }
        }

        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            o0.b(BaseMBMediaView.TAG, "WebView called onRenderProcessGone");
            if (webView != null) {
                try {
                    ViewGroup viewGroup = (ViewGroup) webView.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(webView);
                    }
                    if (webView instanceof WindVaneWebView) {
                        ((WindVaneWebView) webView).release();
                    } else {
                        webView.destroy();
                    }
                } catch (Throwable th) {
                    o0.b(BaseMBMediaView.TAG, th.getMessage());
                }
            }
            return true;
        }
    }

    public BaseMBMediaView(Context context) {
        super(context);
        b(context);
    }

    private void T() {
        try {
            MediaViewPlayerView mediaViewPlayerView = this.v;
            if (mediaViewPlayerView != null) {
                mediaViewPlayerView.setOnClickListener(new k());
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void U() {
        v();
        Z();
    }

    private void V() {
        try {
            t0.a((ImageView) this.B);
            this.B.setVisibility(0);
            this.w.setVisibility(8);
            this.y.setVisibility(8);
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void W() {
        try {
            ProgressBar progressBar = this.I;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    private void X() {
        try {
            this.w.setVisibility(8);
            this.B.setVisibility(8);
            this.y.setVisibility(0);
            this.z.setVisibility(0);
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void Y() {
        try {
            ProgressBar progressBar = this.C;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    private void Z() {
        try {
            this.w.setVisibility(0);
            this.B.setVisibility(8);
            this.y.setVisibility(8);
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void a0() {
        try {
            MediaViewPlayerView mediaViewPlayerView = this.v;
            if (mediaViewPlayerView != null && mediaViewPlayerView.hasPrepare() && !this.v.isPlaying() && !this.v.isComplete() && this.v.hasPrepare()) {
                this.v.startOrPlayVideo();
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    private void b0() {
        w wVar;
        try {
            SensorManager sensorManager = this.U;
            if (sensorManager != null && (wVar = this.T) != null) {
                sensorManager.unregisterListener(wVar);
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    private void c0() {
        com.mbridge.msdk.videocommon.download.a aVar = this.W;
        if (aVar != null) {
            aVar.b((com.mbridge.msdk.videocommon.listener.a) null);
        }
    }

    private float getAllScreenHeight() {
        try {
            float h2 = (float) t0.h(getContext());
            return !this.i ? h2 + ((float) t0.c(getContext())) : h2;
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
            return 0.0f;
        }
    }

    /* access modifiers changed from: private */
    public float getAllScreenWidth() {
        try {
            float i2 = (float) t0.i(getContext());
            return this.i ? i2 + ((float) t0.c(getContext())) : i2;
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
            return 0.0f;
        }
    }

    private int getCDRate() {
        if (getUnitSetting() != null) {
            return getUnitSetting().i();
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public WindVaneWebViewForNV getEndCardWebview() {
        try {
            WindVaneWebViewForNV windVaneWebViewForNV = this.A;
            if (windVaneWebViewForNV != null && this.f0) {
                return windVaneWebViewForNV;
            }
            if (this.f0) {
                return null;
            }
            b(true);
            return null;
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
            return null;
        }
    }

    private String getPlayUrl() {
        try {
            if (this.M == null) {
                return null;
            }
            com.mbridge.msdk.videocommon.download.a aVar = this.W;
            if (aVar != null && aVar.j() == 5) {
                String k2 = this.W.k();
                if (new File(k2).exists()) {
                    if (!this.W.q()) {
                        if (this.W.e() == t0.a(new File(k2))) {
                        }
                    }
                    return k2;
                }
            }
            String videoUrlEncode = this.M.getVideoUrlEncode();
            if (y0.b(videoUrlEncode)) {
                return videoUrlEncode;
            }
            return null;
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    private int getReadyRate() {
        if (getUnitSetting() != null) {
            return getUnitSetting().C();
        }
        return 100;
    }

    /* access modifiers changed from: private */
    public String getUnitId() {
        try {
            CampaignEx campaignEx = this.M;
            if (campaignEx == null || !y0.b(campaignEx.getCampaignUnitId())) {
                return null;
            }
            return this.M.getCampaignUnitId();
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
            return null;
        }
    }

    private com.mbridge.msdk.setting.l getUnitSetting() {
        try {
            CampaignEx campaignEx = this.M;
            if (campaignEx == null) {
                return null;
            }
            if (y0.a(campaignEx.getCampaignUnitId())) {
                return null;
            }
            String campaignUnitId = this.M.getCampaignUnitId();
            String b2 = com.mbridge.msdk.foundation.controller.c.m().b();
            if (!y0.a(campaignUnitId)) {
                if (!y0.a(b2)) {
                    com.mbridge.msdk.setting.l e2 = com.mbridge.msdk.setting.h.b().e(b2, campaignUnitId);
                    return e2 != null ? e2 : com.mbridge.msdk.setting.l.i(campaignUnitId);
                }
            }
            return com.mbridge.msdk.setting.l.i(campaignUnitId);
        } catch (Exception e3) {
            o0.b(TAG, e3.getMessage());
            return null;
        }
    }

    private void setIsFrontDesk(boolean z2) {
        MediaViewPlayerView mediaViewPlayerView = this.v;
        if (mediaViewPlayerView != null) {
            mediaViewPlayerView.setIsFrontDesk(z2);
        }
    }

    private void setPlayViewParamsDefault(View view) {
        if (view != null) {
            try {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
                layoutParams.width = -1;
                if (this.i) {
                    layoutParams.height = -1;
                } else {
                    layoutParams.height = (((int) getAllScreenWidth()) * 9) / 16;
                    layoutParams.addRule(13);
                }
                view.setLayoutParams(layoutParams);
            } catch (Exception e2) {
                o0.b(TAG, e2.getMessage());
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0040, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0042, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0095, code lost:
        com.mbridge.msdk.mbsignalcommon.communication.d.a(r8, "exception: " + r9.getLocalizedMessage());
        com.mbridge.msdk.foundation.tools.o0.b(TAG, "cai", r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00ac, code lost:
        com.mbridge.msdk.mbsignalcommon.communication.d.a(r8, "exception: " + r9.getLocalizedMessage());
        com.mbridge.msdk.foundation.tools.o0.b(TAG, "cai", r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0040 A[Catch:{ JSONException -> 0x0042, all -> 0x0040 }, ExcHandler: all (r9v2 'th' java.lang.Throwable A[CUSTOM_DECLARE, Catch:{ JSONException -> 0x0042, all -> 0x0040 }]), Splitter:B:6:0x0029] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void cai(java.lang.Object r8, java.lang.String r9) {
        /*
            r7 = this;
            java.lang.String r0 = "cai"
            java.lang.String r1 = "exception: "
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "cai:"
            r2.<init>(r3)
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "BaseMBMediaView"
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r3, (java.lang.String) r2)
            boolean r2 = android.text.TextUtils.isEmpty(r9)
            if (r2 == 0) goto L_0x0023
            java.lang.String r9 = "params is null"
            com.mbridge.msdk.mbsignalcommon.communication.d.a((java.lang.Object) r8, (java.lang.String) r9)
            return
        L_0x0023:
            boolean r2 = android.text.TextUtils.isEmpty(r9)
            if (r2 != 0) goto L_0x00c2
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0042, all -> 0x0040 }
            r2.<init>(r9)     // Catch:{ JSONException -> 0x0042, all -> 0x0040 }
            java.lang.String r9 = "packageName"
            java.lang.String r9 = r2.optString(r9)     // Catch:{ JSONException -> 0x0042, all -> 0x0040 }
            boolean r2 = android.text.TextUtils.isEmpty(r9)     // Catch:{ JSONException -> 0x0042, all -> 0x0040 }
            if (r2 == 0) goto L_0x0044
            java.lang.String r2 = "packageName is empty"
            com.mbridge.msdk.mbsignalcommon.communication.d.a((java.lang.Object) r8, (java.lang.String) r2)     // Catch:{ JSONException -> 0x0042, all -> 0x0040 }
            goto L_0x0044
        L_0x0040:
            r9 = move-exception
            goto L_0x0095
        L_0x0042:
            r9 = move-exception
            goto L_0x00ac
        L_0x0044:
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ JSONException -> 0x0042, all -> 0x0040 }
            android.content.Context r2 = r2.d()     // Catch:{ JSONException -> 0x0042, all -> 0x0040 }
            boolean r9 = com.mbridge.msdk.foundation.tools.t0.c((android.content.Context) r2, (java.lang.String) r9)     // Catch:{ JSONException -> 0x0042, all -> 0x0040 }
            r2 = 2
            if (r9 == 0) goto L_0x0055
            r9 = 1
            goto L_0x0056
        L_0x0055:
            r9 = r2
        L_0x0056:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ Exception -> 0x0085, all -> 0x0040 }
            r4.<init>()     // Catch:{ Exception -> 0x0085, all -> 0x0040 }
            java.lang.String r5 = "code"
            int r6 = com.mbridge.msdk.mbsignalcommon.communication.d.f5744b     // Catch:{ Exception -> 0x0085, all -> 0x0040 }
            r4.put(r5, r6)     // Catch:{ Exception -> 0x0085, all -> 0x0040 }
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ Exception -> 0x0085, all -> 0x0040 }
            r5.<init>()     // Catch:{ Exception -> 0x0085, all -> 0x0040 }
            java.lang.String r6 = "result"
            r5.put(r6, r9)     // Catch:{ Exception -> 0x0085, all -> 0x0040 }
            java.lang.String r9 = "data"
            r4.put(r9, r5)     // Catch:{ Exception -> 0x0085, all -> 0x0040 }
            com.mbridge.msdk.mbsignalcommon.windvane.f r9 = com.mbridge.msdk.mbsignalcommon.windvane.f.a()     // Catch:{ Exception -> 0x0085, all -> 0x0040 }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x0085, all -> 0x0040 }
            byte[] r4 = r4.getBytes()     // Catch:{ Exception -> 0x0085, all -> 0x0040 }
            java.lang.String r2 = android.util.Base64.encodeToString(r4, r2)     // Catch:{ Exception -> 0x0085, all -> 0x0040 }
            r9.b(r8, r2)     // Catch:{ Exception -> 0x0085, all -> 0x0040 }
            goto L_0x00c2
        L_0x0085:
            r9 = move-exception
            java.lang.String r2 = r9.getMessage()     // Catch:{ JSONException -> 0x0042, all -> 0x0040 }
            com.mbridge.msdk.mbsignalcommon.communication.d.a((java.lang.Object) r8, (java.lang.String) r2)     // Catch:{ JSONException -> 0x0042, all -> 0x0040 }
            java.lang.String r9 = r9.getMessage()     // Catch:{ JSONException -> 0x0042, all -> 0x0040 }
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r3, (java.lang.String) r9)     // Catch:{ JSONException -> 0x0042, all -> 0x0040 }
            goto L_0x00c2
        L_0x0095:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            java.lang.String r1 = r9.getLocalizedMessage()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            com.mbridge.msdk.mbsignalcommon.communication.d.a((java.lang.Object) r8, (java.lang.String) r1)
            com.mbridge.msdk.foundation.tools.o0.b(r3, r0, r9)
            goto L_0x00c2
        L_0x00ac:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            java.lang.String r1 = r9.getLocalizedMessage()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            com.mbridge.msdk.mbsignalcommon.communication.d.a((java.lang.Object) r8, (java.lang.String) r1)
            com.mbridge.msdk.foundation.tools.o0.b(r3, r0, r9)
        L_0x00c2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.nativex.view.BaseMBMediaView.cai(java.lang.Object, java.lang.String):void");
    }

    public boolean canShowVideo() {
        return a(false) == s.f5764b;
    }

    public void changeNoticeURL() {
        CampaignEx campaignEx = this.M;
        if (campaignEx != null) {
            String noticeUrl = campaignEx.getNoticeUrl();
            if (!TextUtils.isEmpty(noticeUrl)) {
                if (noticeUrl.contains("is_video")) {
                    s sVar = this.a0;
                    if (sVar == s.f5764b) {
                        if (noticeUrl.contains("is_video=2")) {
                            noticeUrl = noticeUrl.replace("is_video=2", "is_video=1");
                        }
                    } else if (sVar == s.BIG_IMAGE && noticeUrl.contains("is_video=1")) {
                        noticeUrl = noticeUrl.replace("is_video=1", "is_video=2");
                    }
                } else {
                    s sVar2 = this.a0;
                    String str = sVar2 == s.f5764b ? "1" : sVar2 == s.BIG_IMAGE ? "2" : "";
                    StringBuilder sb = new StringBuilder(noticeUrl);
                    if (noticeUrl.contains("?")) {
                        sb.append("&is_video=");
                        sb.append(str);
                    } else {
                        sb.append("?is_video=");
                        sb.append(str);
                    }
                    noticeUrl = sb.toString();
                }
                this.M.setNoticeUrl(noticeUrl);
            }
        }
    }

    public void destory() {
        try {
            MediaViewPlayerView mediaViewPlayerView = this.v;
            if (mediaViewPlayerView != null) {
                mediaViewPlayerView.release();
            }
            c0();
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    public void exitFullScreen() {
        try {
            g();
            if (this.f5757b) {
                this.v.onClickPlayButton();
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    public String getAddNVT2ToNoticeURL() {
        CampaignEx campaignEx = this.M;
        if (campaignEx == null) {
            return null;
        }
        String noticeUrl = campaignEx.getNoticeUrl();
        if (TextUtils.isEmpty(noticeUrl) || noticeUrl.contains(CampaignEx.JSON_KEY_NV_T2)) {
            return noticeUrl;
        }
        return noticeUrl + "&nv_t2=" + this.M.getNvT2();
    }

    public void getEndScreenInfo(Object obj, String str) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.M);
            String a2 = a((List<CampaignEx>) arrayList, getUnitId(), "MAL_16.9.81,3.0.1");
            String encodeToString = !TextUtils.isEmpty(a2) ? Base64.encodeToString(a2.getBytes(), 2) : "";
            o0.b(TAG, "getEndScreenInfo-mCampaign.name:" + this.M.getAppName());
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, encodeToString);
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:9:0x001f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.mbridge.msdk.nativex.view.mbfullview.BaseView getFullScreenViewByStyle(android.content.Context r3, com.mbridge.msdk.nativex.view.mbfullview.BaseView.a r4) {
        /*
            r2 = this;
            int[] r0 = com.mbridge.msdk.nativex.view.BaseMBMediaView.i.a
            int r1 = r4.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L_0x0017
            r1 = 2
            if (r0 == r1) goto L_0x0010
            r3 = 0
            goto L_0x001d
        L_0x0010:
            com.mbridge.msdk.nativex.view.mbfullview.MBridgeTopFullView r0 = new com.mbridge.msdk.nativex.view.mbfullview.MBridgeTopFullView
            r0.<init>(r3)
        L_0x0015:
            r3 = r0
            goto L_0x001d
        L_0x0017:
            com.mbridge.msdk.nativex.view.mbfullview.MBridgeFullView r0 = new com.mbridge.msdk.nativex.view.mbfullview.MBridgeFullView
            r0.<init>(r3)
            goto L_0x0015
        L_0x001d:
            if (r3 == 0) goto L_0x0022
            r3.setStytle(r4)
        L_0x0022:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.nativex.view.BaseMBMediaView.getFullScreenViewByStyle(android.content.Context, com.mbridge.msdk.nativex.view.mbfullview.BaseView$a):com.mbridge.msdk.nativex.view.mbfullview.BaseView");
    }

    public float getMediaContentAspectRatio() {
        float f2 = 0.0f;
        try {
            CampaignEx campaignEx = this.M;
            if (campaignEx != null) {
                String videoResolution = !TextUtils.isEmpty(campaignEx.getVideoUrlEncode()) ? this.M.getVideoResolution() : this.M.getImageSize();
                if (!TextUtils.isEmpty(videoResolution)) {
                    String[] split = videoResolution.split("x");
                    if (split.length == 2) {
                        f2 = ((float) Integer.parseInt(split[0])) / ((float) Integer.parseInt(split[1]));
                    }
                }
                o0.b(TAG, "resource ratio is : " + f2);
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
        return f2;
    }

    public BaseView.a handleViewStyleResult(Context context) {
        int nvT2 = this.M.getNvT2();
        if (nvT2 == 1) {
            a(context);
        } else if (nvT2 == 2 || nvT2 == 3 || nvT2 == 4) {
            return BaseView.a.FULL_MIDDLE_VIEW;
        } else {
            if (nvT2 == 6) {
                return BaseView.a.FULL_TOP_VIEW;
            }
        }
        return null;
    }

    public void handlerPlayableException(Object obj, String str) {
    }

    public void hideEndCardWebViewCloseBtn() {
        ImageView imageView = this.h0;
        if (imageView != null && imageView.getVisibility() == 0) {
            this.h0.setVisibility(8);
        }
    }

    public void install(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        try {
            Context context = this.k0;
            if (context != null) {
                a(context);
            } else if ((obj instanceof com.mbridge.msdk.mbsignalcommon.windvane.a) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                a(windVaneWebView.getContext());
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    public boolean ismCurIsFullScreen() {
        return this.h;
    }

    public void notifyCloseBtn(Object obj, String str) {
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            if (this.c) {
                B();
            }
            this.g = isHardwareAccelerated();
            this.i0 = getOrientation();
            N();
            this.L.postDelayed(this.m0, 300);
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    public void onBufferingEnd() {
        o0.c("omsdk", "base media end");
        MediaEvents mediaEvents = this.s;
        if (mediaEvents != null) {
            mediaEvents.bufferFinish();
        }
    }

    public void onBufferingStart(String str) {
        o0.c("omsdk", "base media start");
        MediaEvents mediaEvents = this.s;
        if (mediaEvents != null) {
            mediaEvents.bufferStart();
        }
    }

    public void onBufferingTimeOut(String str) {
    }

    public void onConfigurationChanged(Configuration configuration) {
        int i2;
        super.onConfigurationChanged(configuration);
        if (this.j0 && this.i0 != (i2 = configuration.orientation)) {
            this.i0 = i2;
            boolean z2 = false;
            this.i = i2 == 0;
            if (this.i0 == 0) {
                z2 = true;
            }
            this.j = z2;
            this.L.postDelayed(new g(), 200);
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            if (this.q != null) {
                MediaViewPlayerView mediaViewPlayerView = this.v;
                if (mediaViewPlayerView != null) {
                    mediaViewPlayerView.unregisterView();
                }
                this.q.finish();
                this.q = null;
            }
            if (this.s != null) {
                this.s = null;
            }
            if (this.r != null) {
                this.r = null;
            }
            this.L.removeCallbacks(this.m0);
            C();
            b0();
            c0();
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        try {
            this.N = getHeight();
            int width = getWidth();
            this.O = width;
            if (width == 0) {
                this.O = getMeasuredWidth();
            }
            if (this.N == 0) {
                this.N = getMeasuredHeight();
            }
            if (this.O == 0 && this.N == 0) {
                this.O = (int) getAllScreenWidth();
            }
            s sVar = this.a0;
            if (sVar == s.f5764b && !this.h) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (this.N == 0 || ((layoutParams != null && layoutParams.height == -2) || (layoutParams != null && layoutParams.height == -1))) {
                    this.N = (int) ((((double) this.O) * this.Q) / this.P);
                }
                u();
            } else if (sVar == s.BIG_IMAGE && !this.h) {
                o();
            } else if (sVar == s.GIF && !this.h) {
                x();
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    public void onPlayCompleted() {
        MediaEvents mediaEvents = this.s;
        if (mediaEvents != null) {
            mediaEvents.complete();
        }
    }

    public void onPlayError(String str) {
        try {
            o0.c("error", str);
            o oVar = new o(str);
            if (com.mbridge.msdk.foundation.controller.d.a().e()) {
                com.mbridge.msdk.foundation.same.threadpool.a.b().execute(oVar);
            } else {
                oVar.run();
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    public void onPlayProgress(int i2, int i3) {
        int i4;
        String str;
        b(i2);
        a(i2, i3);
        MediaEvents mediaEvents = this.s;
        if (mediaEvents != null) {
            int i5 = (i2 * 100) / i3;
            int i6 = ((i2 + 1) * 100) / i3;
            if (i5 <= 25 && 25 < i6) {
                mediaEvents.firstQuartile();
            } else if (i5 <= 50 && 50 < i6) {
                mediaEvents.midpoint();
            } else if (i5 <= 75 && 75 < i6) {
                mediaEvents.thirdQuartile();
            }
        }
        if (getReadyRate() != 100 && !this.l0) {
            int cDRate = getCDRate();
            int readyRate = getReadyRate();
            if (readyRate != 0) {
                if (cDRate > readyRate) {
                    cDRate = readyRate / 2;
                }
                if (cDRate >= 0 && i2 >= (i4 = (i3 * cDRate) / 100)) {
                    if (this.M.getAdType() == 94 || this.M.getAdType() == 287) {
                        str = this.M.getRequestId() + this.M.getId() + this.M.getVideoUrlEncode();
                    } else {
                        str = this.M.getId() + this.M.getVideoUrlEncode() + this.M.getBidToken();
                    }
                    com.mbridge.msdk.videocommon.download.a a2 = com.mbridge.msdk.videocommon.download.b.getInstance().a(getUnitId(), str);
                    if (a2 != null) {
                        a2.v();
                        this.l0 = true;
                        o0.b(TAG, "CDRate is : " + i4 + " and start download !");
                    }
                }
            }
        }
    }

    public void onPlayProgressMS(int i2, int i3) {
    }

    public void onPlaySetDataSourceError(String str) {
        o0.c("errorstr", str);
    }

    public void onPlayStarted(int i2) {
        MediaEvents mediaEvents = this.s;
        if (mediaEvents != null) {
            try {
                mediaEvents.start((float) i2, this.f ? 1.0f : 0.0f);
            } catch (IllegalArgumentException e2) {
                o0.a("omsdk", e2.getMessage());
            }
        }
    }

    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        try {
            this.e = z2;
            if (this.a0 == s.f5764b) {
                setIsFrontDesk(z2);
            }
            r();
            requestLayout();
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    public void openURL(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        o0.b(TAG, "openURL:" + str);
        if (TextUtils.isEmpty(str)) {
            com.mbridge.msdk.mbsignalcommon.communication.d.a(obj, "params is null");
            return;
        }
        Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
        if (!TextUtils.isEmpty(str)) {
            if (d2 == null) {
                try {
                    if ((obj instanceof com.mbridge.msdk.mbsignalcommon.windvane.a) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                        d2 = windVaneWebView.getContext();
                    }
                } catch (Exception e2) {
                    o0.b(TAG, e2.getMessage());
                }
            }
            if (d2 != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String optString = jSONObject.optString("url");
                    int optInt = jSONObject.optInt("type");
                    if (optInt == 1) {
                        com.mbridge.msdk.click.c.c(d2, optString);
                    } else if (optInt == 2) {
                        com.mbridge.msdk.click.c.e(d2, optString);
                    }
                } catch (JSONException e3) {
                    o0.b(TAG, e3.getMessage());
                } catch (Throwable th) {
                    o0.b(TAG, th.getMessage());
                }
            }
        }
    }

    public void setAllowLoopPlay(boolean z2) {
        this.f5757b = z2;
    }

    public void setAllowScreenChange(boolean z2) {
        this.c = z2;
    }

    public void setAllowVideoRefresh(boolean z2) {
        this.a = z2;
    }

    public void setFollowActivityOrientation(boolean z2) {
        this.j0 = z2;
    }

    public void setFullScreenViewBackgroundColor(int i2) {
        this.t = i2;
    }

    public void setIsAllowFullScreen(boolean z2) {
        this.d = z2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x00a0 A[Catch:{ all -> 0x002d }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00ff A[Catch:{ all -> 0x002d }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setNativeAd(com.mbridge.msdk.out.Campaign r9) {
        /*
            r8 = this;
            if (r9 != 0) goto L_0x0003
            return
        L_0x0003:
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r8.M     // Catch:{ all -> 0x002d }
            if (r0 == 0) goto L_0x000a
            if (r0 != r9) goto L_0x000a
            return
        L_0x000a:
            r8.M()     // Catch:{ all -> 0x002d }
            r8.p()     // Catch:{ all -> 0x002d }
            com.mbridge.msdk.foundation.entity.CampaignEx r9 = (com.mbridge.msdk.foundation.entity.CampaignEx) r9     // Catch:{ all -> 0x002d }
            r8.M = r9     // Catch:{ all -> 0x002d }
            com.mbridge.msdk.foundation.entity.CampaignEx$b r9 = r9.getMediaViewHolder()     // Catch:{ all -> 0x002d }
            if (r9 != 0) goto L_0x0030
            com.mbridge.msdk.foundation.entity.CampaignEx$b r9 = new com.mbridge.msdk.foundation.entity.CampaignEx$b     // Catch:{ all -> 0x002d }
            r9.<init>()     // Catch:{ all -> 0x002d }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r8.M     // Catch:{ all -> 0x002d }
            java.util.Map r0 = r0.getAdvImpList()     // Catch:{ all -> 0x002d }
            r9.a = r0     // Catch:{ all -> 0x002d }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r8.M     // Catch:{ all -> 0x002d }
            r0.setMediaViewHolder(r9)     // Catch:{ all -> 0x002d }
            goto L_0x0030
        L_0x002d:
            r9 = move-exception
            goto L_0x0103
        L_0x0030:
            com.mbridge.msdk.foundation.entity.CampaignEx r9 = r8.M     // Catch:{ all -> 0x002d }
            int r9 = r9.getAdType()     // Catch:{ all -> 0x002d }
            r0 = 94
            if (r9 == r0) goto L_0x006a
            com.mbridge.msdk.foundation.entity.CampaignEx r9 = r8.M     // Catch:{ all -> 0x002d }
            int r9 = r9.getAdType()     // Catch:{ all -> 0x002d }
            r0 = 287(0x11f, float:4.02E-43)
            if (r9 != r0) goto L_0x0045
            goto L_0x006a
        L_0x0045:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x002d }
            r9.<init>()     // Catch:{ all -> 0x002d }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r8.M     // Catch:{ all -> 0x002d }
            java.lang.String r0 = r0.getId()     // Catch:{ all -> 0x002d }
            r9.append(r0)     // Catch:{ all -> 0x002d }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r8.M     // Catch:{ all -> 0x002d }
            java.lang.String r0 = r0.getVideoUrlEncode()     // Catch:{ all -> 0x002d }
            r9.append(r0)     // Catch:{ all -> 0x002d }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r8.M     // Catch:{ all -> 0x002d }
            java.lang.String r0 = r0.getBidToken()     // Catch:{ all -> 0x002d }
            r9.append(r0)     // Catch:{ all -> 0x002d }
            java.lang.String r9 = r9.toString()     // Catch:{ all -> 0x002d }
            goto L_0x008e
        L_0x006a:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x002d }
            r9.<init>()     // Catch:{ all -> 0x002d }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r8.M     // Catch:{ all -> 0x002d }
            java.lang.String r0 = r0.getRequestId()     // Catch:{ all -> 0x002d }
            r9.append(r0)     // Catch:{ all -> 0x002d }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r8.M     // Catch:{ all -> 0x002d }
            java.lang.String r0 = r0.getId()     // Catch:{ all -> 0x002d }
            r9.append(r0)     // Catch:{ all -> 0x002d }
            com.mbridge.msdk.foundation.entity.CampaignEx r0 = r8.M     // Catch:{ all -> 0x002d }
            java.lang.String r0 = r0.getVideoUrlEncode()     // Catch:{ all -> 0x002d }
            r9.append(r0)     // Catch:{ all -> 0x002d }
            java.lang.String r9 = r9.toString()     // Catch:{ all -> 0x002d }
        L_0x008e:
            com.mbridge.msdk.videocommon.download.b r0 = com.mbridge.msdk.videocommon.download.b.getInstance()     // Catch:{ all -> 0x002d }
            java.lang.String r1 = r8.getUnitId()     // Catch:{ all -> 0x002d }
            com.mbridge.msdk.videocommon.download.a r9 = r0.a((java.lang.String) r1, (java.lang.String) r9)     // Catch:{ all -> 0x002d }
            r8.W = r9     // Catch:{ all -> 0x002d }
            boolean r9 = r8.o     // Catch:{ all -> 0x002d }
            if (r9 == 0) goto L_0x00bf
            com.iab.omid.library.mmadbridge.adsession.AdSession r9 = r8.q     // Catch:{ all -> 0x002d }
            r0 = 0
            if (r9 == 0) goto L_0x00b3
            com.mbridge.msdk.nativex.view.MediaViewPlayerView r9 = r8.v     // Catch:{ all -> 0x002d }
            if (r9 == 0) goto L_0x00ac
            r9.unregisterView()     // Catch:{ all -> 0x002d }
        L_0x00ac:
            com.iab.omid.library.mmadbridge.adsession.AdSession r9 = r8.q     // Catch:{ all -> 0x002d }
            r9.finish()     // Catch:{ all -> 0x002d }
            r8.q = r0     // Catch:{ all -> 0x002d }
        L_0x00b3:
            com.iab.omid.library.mmadbridge.adsession.media.MediaEvents r9 = r8.s     // Catch:{ all -> 0x002d }
            if (r9 == 0) goto L_0x00b9
            r8.s = r0     // Catch:{ all -> 0x002d }
        L_0x00b9:
            com.iab.omid.library.mmadbridge.adsession.AdEvents r9 = r8.r     // Catch:{ all -> 0x002d }
            if (r9 == 0) goto L_0x00bf
            r8.r = r0     // Catch:{ all -> 0x002d }
        L_0x00bf:
            com.mbridge.msdk.foundation.entity.CampaignEx r9 = r8.M     // Catch:{ all -> 0x002d }
            if (r9 == 0) goto L_0x00fb
            boolean r9 = r9.isActiveOm()     // Catch:{ all -> 0x002d }
            if (r9 == 0) goto L_0x00fb
            android.content.Context r0 = r8.getContext()     // Catch:{ all -> 0x002d }
            com.mbridge.msdk.foundation.entity.CampaignEx r9 = r8.M     // Catch:{ all -> 0x002d }
            java.lang.String r9 = r9.getVideoUrlEncode()     // Catch:{ all -> 0x002d }
            boolean r1 = android.text.TextUtils.isEmpty(r9)     // Catch:{ all -> 0x002d }
            com.mbridge.msdk.foundation.entity.CampaignEx r9 = r8.M     // Catch:{ all -> 0x002d }
            java.lang.String r2 = r9.getOmid()     // Catch:{ all -> 0x002d }
            com.mbridge.msdk.foundation.entity.CampaignEx r9 = r8.M     // Catch:{ all -> 0x002d }
            java.lang.String r3 = r9.getRequestId()     // Catch:{ all -> 0x002d }
            com.mbridge.msdk.foundation.entity.CampaignEx r9 = r8.M     // Catch:{ all -> 0x002d }
            java.lang.String r4 = r9.getId()     // Catch:{ all -> 0x002d }
            java.lang.String r5 = r8.getUnitId()     // Catch:{ all -> 0x002d }
            java.lang.String r6 = ""
            com.mbridge.msdk.foundation.entity.CampaignEx r9 = r8.M     // Catch:{ all -> 0x002d }
            java.lang.String r7 = r9.getRequestIdNotice()     // Catch:{ all -> 0x002d }
            com.iab.omid.library.mmadbridge.adsession.AdSession r9 = com.mbridge.msdk.omsdk.b.a(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x002d }
            r8.q = r9     // Catch:{ all -> 0x002d }
        L_0x00fb:
            boolean r9 = r8.o     // Catch:{ all -> 0x002d }
            if (r9 == 0) goto L_0x010c
            r8.N()     // Catch:{ all -> 0x002d }
            goto L_0x010c
        L_0x0103:
            java.lang.String r9 = r9.getMessage()
            java.lang.String r0 = "BaseMBMediaView"
            com.mbridge.msdk.foundation.tools.o0.b(r0, r9)
        L_0x010c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.nativex.view.BaseMBMediaView.setNativeAd(com.mbridge.msdk.out.Campaign):void");
    }

    public void setOnMediaViewListener(OnMBMediaViewListener onMBMediaViewListener) {
        this.b0 = onMBMediaViewListener;
    }

    public void setOrientation(Object obj, String str) {
    }

    public void setProgressVisibility(boolean z2) {
        this.k = z2;
        MediaViewPlayerView mediaViewPlayerView = this.v;
        if (mediaViewPlayerView != null) {
            mediaViewPlayerView.showProgressView(z2);
        }
    }

    public void setSoundIndicatorVisibility(boolean z2) {
        this.l = z2;
        MediaViewPlayerView mediaViewPlayerView = this.v;
        if (mediaViewPlayerView != null) {
            mediaViewPlayerView.showSoundIndicator(z2);
        }
    }

    public void setVideoSoundOnOff(boolean z2) {
        this.f = z2;
        MediaViewPlayerView mediaViewPlayerView = this.v;
        if (mediaViewPlayerView == null) {
            return;
        }
        if (z2) {
            mediaViewPlayerView.openSound();
        } else {
            mediaViewPlayerView.closeSound();
        }
    }

    public void showEndCardWebViewCloseBtn() {
        ImageView imageView = this.h0;
        if (imageView != null && imageView.getVisibility() != 0) {
            this.h0.setVisibility(0);
        }
    }

    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                try {
                    new JSONObject(str).optInt("state", 1);
                } catch (Exception e2) {
                    o0.b(TAG, e2.getMessage());
                }
            }
            o0.b(TAG, "SHOW CLOSE BTN ");
            showEndCardWebViewCloseBtn();
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, a(0));
        } catch (Exception e3) {
            o0.b(TAG, e3.getMessage());
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(obj, a(1));
        }
    }

    public void triggerCloseBtn(Object obj, String str) {
        try {
            exitFullScreen();
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, a(0));
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(obj, a(1));
        }
    }

    public void updateViewManger(boolean z2) {
        com.mbridge.msdk.nativex.view.mbfullview.a a2 = com.mbridge.msdk.nativex.view.mbfullview.a.a(getContext());
        if (a2 != null) {
            try {
                a2.a(this.E);
                a2.a(z2, !this.v.isComplete(), this.E);
                a2.a(z2, this.E, this.d0);
            } catch (NullPointerException e2) {
                e2.printStackTrace();
                return;
            }
        }
        BaseView baseView = this.E;
        if ((baseView instanceof MBridgeTopFullView) && a2 != null) {
            a2.a(!z2, baseView);
        }
    }

    public class f extends com.mbridge.msdk.mbsignalcommon.listener.b {
        public f() {
        }

        public void a(WebView webView, String str) {
            super.a(webView, str);
            boolean unused = BaseMBMediaView.this.e0 = true;
        }

        public void a(WebView webView, int i, String str, String str2) {
            super.a(webView, i, str, str2);
            boolean unused = BaseMBMediaView.this.e0 = false;
        }
    }

    public static final class u implements com.mbridge.msdk.nativex.listener.a {
        WeakReference<BaseMBMediaView> a;

        public u(BaseMBMediaView baseMBMediaView) {
            this.a = new WeakReference<>(baseMBMediaView);
        }

        public void a() {
            BaseMBMediaView baseMBMediaView = this.a.get();
            if (baseMBMediaView != null) {
                baseMBMediaView.K();
            }
        }

        public void b() {
            BaseMBMediaView baseMBMediaView = this.a.get();
            if (baseMBMediaView != null) {
                baseMBMediaView.G();
            }
        }

        public void c() {
            BaseMBMediaView baseMBMediaView = this.a.get();
            if (baseMBMediaView != null) {
                baseMBMediaView.H();
            }
        }

        public void d() {
            BaseMBMediaView baseMBMediaView = this.a.get();
            if (baseMBMediaView != null) {
                baseMBMediaView.J();
            }
        }

        public void a(String str) {
            BaseMBMediaView baseMBMediaView = this.a.get();
            if (baseMBMediaView != null) {
                baseMBMediaView.a(str);
            }
        }

        public void b(String str) {
            BaseMBMediaView baseMBMediaView = this.a.get();
            if (baseMBMediaView != null) {
                baseMBMediaView.b(str);
            }
        }
    }

    /* access modifiers changed from: private */
    public void A() {
        try {
            MediaViewPlayerView mediaViewPlayerView = this.v;
            if (mediaViewPlayerView != null && mediaViewPlayerView.hasPrepare() && this.v.isPlaying()) {
                z();
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    private void B() {
        try {
            SensorManager sensorManager = (SensorManager) getContext().getSystemService("sensor");
            this.U = sensorManager;
            this.V = sensorManager.getDefaultSensor(1);
            w wVar = new w(this, (j) null);
            this.T = wVar;
            this.U.registerListener(wVar, this.V, 2);
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    private void C() {
        Handler handler = this.L;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
        }
    }

    private void D() {
        if (!this.M.isReportClick()) {
            this.M.setReportClick(true);
            CampaignEx campaignEx = this.M;
            if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && this.M.getNativeVideoTracking().d() != null) {
                Context context = getContext();
                CampaignEx campaignEx2 = this.M;
                com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), this.M.getNativeVideoTracking().d(), false, false);
            }
        }
    }

    /* access modifiers changed from: private */
    public void E() {
        CampaignEx campaignEx = this.M;
        if (campaignEx != null && campaignEx.getMediaViewHolder() != null) {
            com.mbridge.msdk.foundation.controller.c.m().a(getContext());
            com.mbridge.msdk.mbnative.report.b.a(this.M, getContext(), getUnitId(), (com.mbridge.msdk.mbnative.listener.a) null);
            CampaignEx.b mediaViewHolder = this.M.getMediaViewHolder();
            if (!mediaViewHolder.l && this.a0 == s.f5764b && y0.b(this.M.getImpressionURL())) {
                mediaViewHolder.l = true;
                String impressionURL = this.M.getImpressionURL();
                if (!impressionURL.contains("is_video=1")) {
                    StringBuilder sb = new StringBuilder(impressionURL);
                    if (impressionURL.contains("?")) {
                        sb.append("&is_video=1");
                    } else {
                        sb.append("?is_video=1");
                    }
                    impressionURL = sb.toString();
                }
                Context context = getContext();
                CampaignEx campaignEx2 = this.M;
                com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), impressionURL, false, true, com.mbridge.msdk.click.retry.a.m);
            }
        }
    }

    private void F() {
        CampaignEx campaignEx = this.M;
        if (campaignEx != null && campaignEx.getMediaViewHolder() != null && !this.M.getMediaViewHolder().e && !TextUtils.isEmpty(this.M.getCampaignUnitId()) && this.M.getNativeVideoTracking() != null && this.M.getNativeVideoTracking().c() != null) {
            this.M.getMediaViewHolder().e = true;
            f();
        }
    }

    /* access modifiers changed from: private */
    public void G() {
        CampaignEx.b mediaViewHolder;
        CampaignEx campaignEx = this.M;
        if (campaignEx != null && (mediaViewHolder = campaignEx.getMediaViewHolder()) != null && !mediaViewHolder.f && this.M.getNativeVideoTracking() != null && this.M.getNativeVideoTracking().m() != null) {
            mediaViewHolder.f = true;
            Context context = getContext();
            CampaignEx campaignEx2 = this.M;
            com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), this.M.getNativeVideoTracking().m(), false, false);
        }
    }

    /* access modifiers changed from: private */
    public void H() {
        CampaignEx.b mediaViewHolder;
        CampaignEx campaignEx = this.M;
        if (campaignEx != null && (mediaViewHolder = campaignEx.getMediaViewHolder()) != null && !mediaViewHolder.g && this.M.getNativeVideoTracking() != null && this.M.getNativeVideoTracking().n() != null) {
            mediaViewHolder.g = true;
            Context context = getContext();
            CampaignEx campaignEx2 = this.M;
            com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), this.M.getNativeVideoTracking().n(), false, false);
        }
    }

    /* access modifiers changed from: private */
    public void I() {
        CampaignEx campaignEx = this.M;
        if (campaignEx != null && campaignEx.getMediaViewHolder() != null && !this.M.getMediaViewHolder().d && !TextUtils.isEmpty(this.M.getCampaignUnitId()) && this.M.getNativeVideoTracking() != null && this.M.getNativeVideoTracking().i() != null) {
            this.M.getMediaViewHolder().d = true;
            Context context = getContext();
            CampaignEx campaignEx2 = this.M;
            com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), this.M.getNativeVideoTracking().i(), false, false);
        }
    }

    /* access modifiers changed from: private */
    public void J() {
        CampaignEx.b mediaViewHolder;
        CampaignEx campaignEx = this.M;
        if (campaignEx != null && (mediaViewHolder = campaignEx.getMediaViewHolder()) != null && !mediaViewHolder.i && this.M.getNativeVideoTracking() != null && this.M.getNativeVideoTracking().p() != null) {
            mediaViewHolder.i = true;
            Context context = getContext();
            CampaignEx campaignEx2 = this.M;
            com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), this.M.getNativeVideoTracking().p(), false, false);
        }
    }

    /* access modifiers changed from: private */
    public void K() {
        CampaignEx.b mediaViewHolder;
        CampaignEx campaignEx = this.M;
        if (campaignEx != null && (mediaViewHolder = campaignEx.getMediaViewHolder()) != null && !mediaViewHolder.j && this.M.getNativeVideoTracking() != null && this.M.getNativeVideoTracking().s() != null) {
            mediaViewHolder.j = true;
            Context context = getContext();
            CampaignEx campaignEx2 = this.M;
            com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), this.M.getNativeVideoTracking().s(), false, false);
        }
    }

    /* access modifiers changed from: private */
    public void L() {
        CampaignEx.b mediaViewHolder;
        CampaignEx campaignEx = this.M;
        if (campaignEx != null && (mediaViewHolder = campaignEx.getMediaViewHolder()) != null && !mediaViewHolder.k && this.M.getNativeVideoTracking() != null && this.M.getNativeVideoTracking().t() != null) {
            mediaViewHolder.k = true;
            Context context = getContext();
            CampaignEx campaignEx2 = this.M;
            com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), this.M.getNativeVideoTracking().t(), false, false);
        }
    }

    private void M() {
        this.e = true;
        this.g = true;
        this.h = false;
        this.i = false;
        this.j = false;
        this.p = false;
    }

    private void N() {
        AdSession adSession;
        try {
            this.a0 = a(true);
            changeNoticeURL();
            s sVar = this.a0;
            if (sVar == s.BIG_IMAGE) {
                CampaignEx campaignEx = this.M;
                if (!(campaignEx == null || !TextUtils.isEmpty(campaignEx.getVideoUrlEncode()) || (adSession = this.q) == null)) {
                    adSession.registerAdView(this.B);
                    this.r = AdEvents.createAdEvents(this.q);
                    this.q.start();
                    AdEvents adEvents = this.r;
                    if (adEvents != null) {
                        adEvents.impressionOccurred();
                    }
                }
                V();
                i();
            } else if (sVar == s.f5764b) {
                U();
            } else if (sVar == s.GIF) {
                j();
                R();
            }
        } catch (Exception e2) {
            o0.a("omsdk", e2.getMessage());
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage(), th);
            return;
        }
        this.o = true;
    }

    /* access modifiers changed from: private */
    public void O() {
        try {
            if (this.G == null) {
                if (this.h0 == null) {
                    return;
                }
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(t0.a(getContext(), 30.0f), t0.a(getContext(), 30.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(10);
            if (this.d0 != 0 || !com.mbridge.msdk.foundation.tools.e.a(getContext())) {
                layoutParams.rightMargin = t0.a(getContext(), 8.0f);
            } else {
                layoutParams.rightMargin = t0.c(getContext()) + t0.a(getContext(), 8.0f);
            }
            layoutParams.topMargin = t0.a(getContext(), 8.0f);
            RelativeLayout relativeLayout = this.G;
            if (relativeLayout != null) {
                relativeLayout.setLayoutParams(layoutParams);
            }
            ImageView imageView = this.h0;
            if (imageView != null) {
                imageView.setLayoutParams(layoutParams);
            }
            updateViewManger(true);
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void P() {
        try {
            if (this.G == null) {
                if (this.h0 == null) {
                    return;
                }
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(t0.a(getContext(), 30.0f), t0.a(getContext(), 30.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(10);
            layoutParams.topMargin = t0.a(getContext(), 8.0f);
            layoutParams.rightMargin = t0.a(getContext(), 8.0f);
            RelativeLayout relativeLayout = this.G;
            if (relativeLayout != null) {
                relativeLayout.setLayoutParams(layoutParams);
            }
            ImageView imageView = this.h0;
            if (imageView != null) {
                imageView.setLayoutParams(layoutParams);
            }
            updateViewManger(false);
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    private void Q() {
        try {
            this.D.setFocusableInTouchMode(true);
            this.D.requestFocus();
            this.D.setOnKeyListener(new r());
            this.D.setOnClickListener(new a());
            this.G.setOnClickListener(new b());
            this.H.setOnClickListener(new c());
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void R() {
        X();
    }

    /* access modifiers changed from: private */
    public void S() {
        try {
            if (getVisibility() == 0) {
                if (a((View) this)) {
                    com.mbridge.msdk.setting.l unitSetting = getUnitSetting();
                    int i2 = 0;
                    int s2 = unitSetting != null ? unitSetting.s() : 0;
                    CampaignEx campaignEx = this.M;
                    if (campaignEx == null || campaignEx.getImpReportType() != 1) {
                        i2 = s2;
                    }
                    Message obtainMessage = this.L.obtainMessage();
                    obtainMessage.what = 3;
                    obtainMessage.obj = this;
                    this.L.sendMessageDelayed(obtainMessage, (i2 == 0 ? 0 : ((long) i2) * 1000) + 300);
                }
                if (this.a0 == s.f5764b) {
                    MediaViewPlayerView mediaViewPlayerView = this.v;
                    if (mediaViewPlayerView == null) {
                        b();
                    } else if (this.M != mediaViewPlayerView.getCampaign()) {
                        this.v.release();
                        b();
                        if (getParent() != null) {
                            ((View) getParent()).invalidate();
                        }
                        requestLayout();
                    }
                }
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    private void e() {
        try {
            OnMBMediaViewListener onMBMediaViewListener = this.b0;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onVideoAdClicked(this.M);
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.c0;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onVideoAdClicked(this.M);
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    private void f() {
        int i2;
        try {
            CampaignEx campaignEx = this.M;
            if (campaignEx != null && campaignEx.getNativeVideoTracking() != null) {
                String[] c2 = this.M.getNativeVideoTracking().c();
                if (this.i) {
                    i2 = n0;
                } else {
                    i2 = o0;
                }
                for (String str : c2) {
                    if (!TextUtils.isEmpty(str)) {
                        Context context = getContext();
                        CampaignEx campaignEx2 = this.M;
                        com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), str + "&orienation=" + i2, false, false);
                    }
                }
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    /* JADX WARNING: type inference failed for: r0v36, types: [android.view.View] */
    /* JADX WARNING: type inference failed for: r1v23, types: [android.view.View] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void g() {
        /*
            r12 = this;
            java.lang.String r0 = "mbridge_full_player_parent"
            java.lang.String r1 = "mbridge_full_rl_playcontainer"
            java.lang.String r2 = "id"
            android.view.View r3 = r12.getRootView()     // Catch:{ Exception -> 0x0042 }
            r4 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r3 = r3.findViewById(r4)     // Catch:{ Exception -> 0x0042 }
            android.widget.FrameLayout r3 = (android.widget.FrameLayout) r3     // Catch:{ Exception -> 0x0042 }
            android.view.View r4 = r12.getRootView()     // Catch:{ Exception -> 0x0042 }
            r5 = 100
            android.view.View r4 = r4.findViewById(r5)     // Catch:{ Exception -> 0x0042 }
            android.widget.FrameLayout r4 = (android.widget.FrameLayout) r4     // Catch:{ Exception -> 0x0042 }
            android.view.View r5 = r12.getRootView()     // Catch:{ Exception -> 0x0042 }
            r6 = 101(0x65, float:1.42E-43)
            android.view.View r5 = r5.findViewById(r6)     // Catch:{ Exception -> 0x0042 }
            android.widget.RelativeLayout r5 = (android.widget.RelativeLayout) r5     // Catch:{ Exception -> 0x0042 }
            android.view.View r6 = r12.getRootView()     // Catch:{ Exception -> 0x0042 }
            r7 = 103(0x67, float:1.44E-43)
            android.view.View r6 = r6.findViewById(r7)     // Catch:{ Exception -> 0x0042 }
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6     // Catch:{ Exception -> 0x0042 }
            if (r6 != 0) goto L_0x0045
            if (r5 == 0) goto L_0x0045
            android.view.View r6 = r5.findViewById(r7)     // Catch:{ Exception -> 0x0042 }
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6     // Catch:{ Exception -> 0x0042 }
            goto L_0x0045
        L_0x0042:
            r0 = move-exception
            goto L_0x0232
        L_0x0045:
            android.view.View r7 = r12.getRootView()     // Catch:{ Exception -> 0x0042 }
            android.content.Context r8 = r12.getContext()     // Catch:{ Exception -> 0x0042 }
            int r8 = com.mbridge.msdk.foundation.tools.g0.a(r8, r1, r2)     // Catch:{ Exception -> 0x0042 }
            android.view.View r7 = r7.findViewById(r8)     // Catch:{ Exception -> 0x0042 }
            android.widget.RelativeLayout r7 = (android.widget.RelativeLayout) r7     // Catch:{ Exception -> 0x0042 }
            if (r7 != 0) goto L_0x006a
            if (r6 == 0) goto L_0x006a
            android.content.Context r7 = r12.getContext()     // Catch:{ Exception -> 0x0042 }
            int r1 = com.mbridge.msdk.foundation.tools.g0.a(r7, r1, r2)     // Catch:{ Exception -> 0x0042 }
            android.view.View r1 = r6.findViewById(r1)     // Catch:{ Exception -> 0x0042 }
            r7 = r1
            android.widget.RelativeLayout r7 = (android.widget.RelativeLayout) r7     // Catch:{ Exception -> 0x0042 }
        L_0x006a:
            android.view.View r1 = r12.getRootView()     // Catch:{ Exception -> 0x0042 }
            android.content.Context r8 = r12.getContext()     // Catch:{ Exception -> 0x0042 }
            int r8 = com.mbridge.msdk.foundation.tools.g0.a(r8, r0, r2)     // Catch:{ Exception -> 0x0042 }
            android.view.View r1 = r1.findViewById(r8)     // Catch:{ Exception -> 0x0042 }
            android.widget.RelativeLayout r1 = (android.widget.RelativeLayout) r1     // Catch:{ Exception -> 0x0042 }
            if (r1 != 0) goto L_0x008f
            if (r7 == 0) goto L_0x008f
            android.content.Context r1 = r12.getContext()     // Catch:{ Exception -> 0x0042 }
            int r0 = com.mbridge.msdk.foundation.tools.g0.a(r1, r0, r2)     // Catch:{ Exception -> 0x0042 }
            android.view.View r0 = r7.findViewById(r0)     // Catch:{ Exception -> 0x0042 }
            r1 = r0
            android.widget.RelativeLayout r1 = (android.widget.RelativeLayout) r1     // Catch:{ Exception -> 0x0042 }
        L_0x008f:
            android.view.View r0 = r12.getRootView()     // Catch:{ Exception -> 0x0042 }
            android.content.Context r8 = r12.getContext()     // Catch:{ Exception -> 0x0042 }
            java.lang.String r9 = "mbridge_full_pb_loading"
            int r8 = com.mbridge.msdk.foundation.tools.g0.a(r8, r9, r2)     // Catch:{ Exception -> 0x0042 }
            android.view.View r0 = r0.findViewById(r8)     // Catch:{ Exception -> 0x0042 }
            android.widget.ProgressBar r0 = (android.widget.ProgressBar) r0     // Catch:{ Exception -> 0x0042 }
            android.view.View r8 = r12.getRootView()     // Catch:{ Exception -> 0x0042 }
            android.content.Context r9 = r12.getContext()     // Catch:{ Exception -> 0x0042 }
            java.lang.String r10 = "mbridge_full_rl_install"
            int r9 = com.mbridge.msdk.foundation.tools.g0.a(r9, r10, r2)     // Catch:{ Exception -> 0x0042 }
            android.view.View r8 = r8.findViewById(r9)     // Catch:{ Exception -> 0x0042 }
            android.widget.RelativeLayout r8 = (android.widget.RelativeLayout) r8     // Catch:{ Exception -> 0x0042 }
            android.view.View r9 = r12.getRootView()     // Catch:{ Exception -> 0x0042 }
            android.content.Context r10 = r12.getContext()     // Catch:{ Exception -> 0x0042 }
            java.lang.String r11 = "mbridge_full_ll_pro_dur"
            int r2 = com.mbridge.msdk.foundation.tools.g0.a(r10, r11, r2)     // Catch:{ Exception -> 0x0042 }
            android.view.View r2 = r9.findViewById(r2)     // Catch:{ Exception -> 0x0042 }
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2     // Catch:{ Exception -> 0x0042 }
            r9 = 0
            if (r4 == 0) goto L_0x00d5
            android.view.ViewParent r10 = r4.getParent()     // Catch:{ Exception -> 0x0042 }
            android.view.ViewGroup r10 = (android.view.ViewGroup) r10     // Catch:{ Exception -> 0x0042 }
            goto L_0x00d6
        L_0x00d5:
            r10 = r9
        L_0x00d6:
            if (r6 == 0) goto L_0x00dc
            r6.removeView(r2)     // Catch:{ Exception -> 0x0042 }
            goto L_0x00ed
        L_0x00dc:
            if (r2 == 0) goto L_0x00ed
            android.view.ViewParent r11 = r2.getParent()     // Catch:{ Exception -> 0x0042 }
            if (r11 == 0) goto L_0x00ed
            android.view.ViewParent r11 = r2.getParent()     // Catch:{ Exception -> 0x0042 }
            android.view.ViewGroup r11 = (android.view.ViewGroup) r11     // Catch:{ Exception -> 0x0042 }
            r11.removeView(r2)     // Catch:{ Exception -> 0x0042 }
        L_0x00ed:
            android.widget.RelativeLayout r2 = r12.g0     // Catch:{ Exception -> 0x0042 }
            if (r2 == 0) goto L_0x0118
            if (r6 == 0) goto L_0x00f7
            r6.removeView(r2)     // Catch:{ Exception -> 0x0042 }
            goto L_0x010a
        L_0x00f7:
            android.view.ViewParent r2 = r2.getParent()     // Catch:{ Exception -> 0x0042 }
            if (r2 == 0) goto L_0x010a
            android.widget.RelativeLayout r2 = r12.g0     // Catch:{ Exception -> 0x0042 }
            android.view.ViewParent r2 = r2.getParent()     // Catch:{ Exception -> 0x0042 }
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2     // Catch:{ Exception -> 0x0042 }
            android.widget.RelativeLayout r11 = r12.g0     // Catch:{ Exception -> 0x0042 }
            r2.removeView(r11)     // Catch:{ Exception -> 0x0042 }
        L_0x010a:
            com.mbridge.msdk.nativex.view.WindVaneWebViewForNV r2 = r12.A     // Catch:{ Exception -> 0x0042 }
            r2.setBackListener(r9)     // Catch:{ Exception -> 0x0042 }
            com.mbridge.msdk.nativex.view.WindVaneWebViewForNV r2 = r12.A     // Catch:{ Exception -> 0x0042 }
            r2.setObject(r9)     // Catch:{ Exception -> 0x0042 }
            r12.A = r9     // Catch:{ Exception -> 0x0042 }
            r12.g0 = r9     // Catch:{ Exception -> 0x0042 }
        L_0x0118:
            if (r6 == 0) goto L_0x011e
            r6.removeView(r8)     // Catch:{ Exception -> 0x0042 }
            goto L_0x012f
        L_0x011e:
            if (r8 == 0) goto L_0x012f
            android.view.ViewParent r2 = r8.getParent()     // Catch:{ Exception -> 0x0042 }
            if (r2 == 0) goto L_0x012f
            android.view.ViewParent r2 = r8.getParent()     // Catch:{ Exception -> 0x0042 }
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2     // Catch:{ Exception -> 0x0042 }
            r2.removeView(r8)     // Catch:{ Exception -> 0x0042 }
        L_0x012f:
            if (r6 == 0) goto L_0x0135
            r6.removeView(r0)     // Catch:{ Exception -> 0x0042 }
            goto L_0x0146
        L_0x0135:
            if (r0 == 0) goto L_0x0146
            android.view.ViewParent r2 = r0.getParent()     // Catch:{ Exception -> 0x0042 }
            if (r2 == 0) goto L_0x0146
            android.view.ViewParent r2 = r0.getParent()     // Catch:{ Exception -> 0x0042 }
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2     // Catch:{ Exception -> 0x0042 }
            r2.removeView(r0)     // Catch:{ Exception -> 0x0042 }
        L_0x0146:
            if (r1 == 0) goto L_0x014d
            com.mbridge.msdk.nativex.view.MediaViewPlayerView r0 = r12.v     // Catch:{ Exception -> 0x0042 }
            r1.removeView(r0)     // Catch:{ Exception -> 0x0042 }
        L_0x014d:
            if (r7 == 0) goto L_0x0153
            r7.removeView(r1)     // Catch:{ Exception -> 0x0042 }
            goto L_0x0164
        L_0x0153:
            if (r1 == 0) goto L_0x0164
            android.view.ViewParent r0 = r1.getParent()     // Catch:{ Exception -> 0x0042 }
            if (r0 == 0) goto L_0x0164
            android.view.ViewParent r0 = r1.getParent()     // Catch:{ Exception -> 0x0042 }
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch:{ Exception -> 0x0042 }
            r0.removeView(r1)     // Catch:{ Exception -> 0x0042 }
        L_0x0164:
            if (r6 == 0) goto L_0x016a
            r6.removeView(r7)     // Catch:{ Exception -> 0x0042 }
            goto L_0x0185
        L_0x016a:
            if (r7 == 0) goto L_0x017c
            android.view.ViewParent r0 = r7.getParent()     // Catch:{ Exception -> 0x0042 }
            if (r0 == 0) goto L_0x017c
            android.view.ViewParent r0 = r7.getParent()     // Catch:{ Exception -> 0x0042 }
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch:{ Exception -> 0x0042 }
            r0.removeView(r7)     // Catch:{ Exception -> 0x0042 }
            goto L_0x0185
        L_0x017c:
            com.mbridge.msdk.nativex.view.mbfullview.BaseView r0 = r12.E     // Catch:{ Exception -> 0x0042 }
            if (r0 == 0) goto L_0x0185
            android.widget.RelativeLayout r1 = r12.F     // Catch:{ Exception -> 0x0042 }
            r0.removeView(r1)     // Catch:{ Exception -> 0x0042 }
        L_0x0185:
            if (r5 == 0) goto L_0x018b
            r5.removeView(r6)     // Catch:{ Exception -> 0x0042 }
            goto L_0x01b5
        L_0x018b:
            if (r6 == 0) goto L_0x019d
            android.view.ViewParent r0 = r6.getParent()     // Catch:{ Exception -> 0x0042 }
            if (r0 == 0) goto L_0x019d
            android.view.ViewParent r0 = r6.getParent()     // Catch:{ Exception -> 0x0042 }
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch:{ Exception -> 0x0042 }
            r0.removeView(r6)     // Catch:{ Exception -> 0x0042 }
            goto L_0x01b5
        L_0x019d:
            android.view.View r0 = r12.D     // Catch:{ Exception -> 0x0042 }
            if (r0 == 0) goto L_0x01b5
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch:{ Exception -> 0x0042 }
            com.mbridge.msdk.nativex.view.mbfullview.BaseView r1 = r12.E     // Catch:{ Exception -> 0x0042 }
            r0.removeView(r1)     // Catch:{ Exception -> 0x0042 }
            android.view.View r0 = r12.D     // Catch:{ Exception -> 0x0042 }
            android.view.ViewParent r0 = r0.getParent()     // Catch:{ Exception -> 0x0042 }
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch:{ Exception -> 0x0042 }
            android.view.View r1 = r12.D     // Catch:{ Exception -> 0x0042 }
            r0.removeView(r1)     // Catch:{ Exception -> 0x0042 }
        L_0x01b5:
            if (r3 == 0) goto L_0x01de
            if (r5 == 0) goto L_0x01bd
            r3.removeView(r5)     // Catch:{ Exception -> 0x0042 }
            goto L_0x01de
        L_0x01bd:
            android.view.View r0 = r12.D     // Catch:{ Exception -> 0x0042 }
            r3.removeView(r0)     // Catch:{ Exception -> 0x0042 }
            android.view.View r0 = r12.D     // Catch:{ Exception -> 0x0042 }
            android.view.ViewParent r0 = r0.getParent()     // Catch:{ Exception -> 0x0042 }
            if (r0 == 0) goto L_0x01de
            android.view.View r0 = r12.D     // Catch:{ Exception -> 0x0042 }
            android.view.ViewParent r0 = r0.getParent()     // Catch:{ Exception -> 0x0042 }
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch:{ Exception -> 0x0042 }
            android.view.View r1 = r12.D     // Catch:{ Exception -> 0x0042 }
            r0.removeView(r1)     // Catch:{ Exception -> 0x0042 }
            android.view.View r0 = r12.D     // Catch:{ Exception -> 0x0042 }
            r1 = 8
            r0.setVisibility(r1)     // Catch:{ Exception -> 0x0042 }
        L_0x01de:
            r0 = 0
            r12.setVisibility(r0)     // Catch:{ Exception -> 0x0042 }
            r12.requestLayout()     // Catch:{ Exception -> 0x0042 }
            if (r10 == 0) goto L_0x0211
            com.mbridge.msdk.nativex.view.MediaViewPlayerView r1 = r12.v     // Catch:{ Exception -> 0x0042 }
            android.view.ViewParent r1 = r1.getParent()     // Catch:{ Exception -> 0x0042 }
            if (r1 == 0) goto L_0x0204
            com.mbridge.msdk.nativex.view.MediaViewPlayerView r1 = r12.v     // Catch:{ Exception -> 0x0042 }
            android.view.ViewParent r1 = r1.getParent()     // Catch:{ Exception -> 0x0042 }
            if (r1 == r10) goto L_0x0204
            com.mbridge.msdk.nativex.view.MediaViewPlayerView r1 = r12.v     // Catch:{ Exception -> 0x0042 }
            android.view.ViewParent r1 = r1.getParent()     // Catch:{ Exception -> 0x0042 }
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1     // Catch:{ Exception -> 0x0042 }
            com.mbridge.msdk.nativex.view.MediaViewPlayerView r2 = r12.v     // Catch:{ Exception -> 0x0042 }
            r1.removeView(r2)     // Catch:{ Exception -> 0x0042 }
        L_0x0204:
            com.mbridge.msdk.nativex.view.MediaViewPlayerView r1 = r12.v     // Catch:{ Exception -> 0x0042 }
            int r2 = r12.K     // Catch:{ Exception -> 0x0042 }
            r10.addView(r1, r2)     // Catch:{ Exception -> 0x0042 }
            r10.removeView(r4)     // Catch:{ Exception -> 0x0042 }
            r10.invalidate()     // Catch:{ Exception -> 0x0042 }
        L_0x0211:
            r12.d()     // Catch:{ Exception -> 0x0042 }
            r12.h = r0     // Catch:{ Exception -> 0x0042 }
            com.mbridge.msdk.nativex.view.MediaViewPlayerView r0 = r12.v     // Catch:{ Exception -> 0x0042 }
            if (r0 == 0) goto L_0x023b
            r0.setExitFullScreen()     // Catch:{ Exception -> 0x0042 }
            boolean r0 = r12.f     // Catch:{ Exception -> 0x0042 }
            if (r0 == 0) goto L_0x0227
            com.mbridge.msdk.nativex.view.MediaViewPlayerView r0 = r12.v     // Catch:{ Exception -> 0x0042 }
            r0.openSound()     // Catch:{ Exception -> 0x0042 }
            goto L_0x022c
        L_0x0227:
            com.mbridge.msdk.nativex.view.MediaViewPlayerView r0 = r12.v     // Catch:{ Exception -> 0x0042 }
            r0.closeSound()     // Catch:{ Exception -> 0x0042 }
        L_0x022c:
            com.mbridge.msdk.nativex.view.MediaViewPlayerView r0 = r12.v     // Catch:{ Exception -> 0x0042 }
            r0.gonePauseView()     // Catch:{ Exception -> 0x0042 }
            goto L_0x023b
        L_0x0232:
            java.lang.String r0 = r0.getMessage()
            java.lang.String r1 = "BaseMBMediaView"
            com.mbridge.msdk.foundation.tools.o0.b(r1, r0)
        L_0x023b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.nativex.view.BaseMBMediaView.g():void");
    }

    private void h() {
        try {
            e();
            if (this.M == null) {
                return;
            }
            if (!y0.a(getUnitId())) {
                D();
                com.mbridge.msdk.click.a aVar = new com.mbridge.msdk.click.a(getContext(), getUnitId());
                aVar.a((NativeListener.NativeTrackingListener) new n());
                aVar.a(this.M);
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    private void i() {
        try {
            CampaignEx campaignEx = this.M;
            if (campaignEx != null) {
                String imageUrl = campaignEx.getImageUrl();
                if (!y0.a(imageUrl) && getContext() != null) {
                    com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(imageUrl, new l());
                }
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    private void j() {
        try {
            CampaignEx campaignEx = this.M;
            if (campaignEx != null) {
                String gifUrl = campaignEx.getGifUrl();
                if (!y0.a(gifUrl) && getContext() != null) {
                    this.z.loadDataWithBaseURL((String) null, "<!DOCTYPE html><html lang=\"en\"><head>  <meta charset=\"UTF-8\">  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"><meta http-equiv=\"X-UA-Compatible\" content=\"ie=edge\">  <title>Document</title>  <style>  *{    margin: 0;    padding: 0;  }  html, body{    width: 100%;    height: 100%;  }  body{    background-image: url('gifUrl');    background-position: center;    background-size: contain;    background-repeat: no-repeat;  }  </style></head><body></body></html>".replace("gifUrl", gifUrl), "text/html", dc.N, (String) null);
                    this.z.setInterceptTouch(true);
                    this.y.setOnClickListener(new m());
                }
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    private boolean k() {
        try {
            this.F = this.E.getMBridgeFullPlayContainer();
            this.J = this.E.getMBridgeFullPlayerParent();
            this.G = this.E.getMBridgeFullClose();
            this.H = this.E.getMBridgeFullTvInstall();
            this.I = this.E.getMBridgeFullPb();
            return true;
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
            return false;
        }
    }

    /* access modifiers changed from: private */
    public void l() {
        try {
            MediaViewPlayerView mediaViewPlayerView = this.v;
            if (mediaViewPlayerView != null) {
                mediaViewPlayerView.onClickPlayerView();
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void m() {
        try {
            ProgressBar progressBar = this.I;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void n() {
        try {
            ProgressBar progressBar = this.C;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void o() {
        int i2;
        int i3;
        int i4;
        try {
            if (this.a0 == s.BIG_IMAGE && (i2 = this.O) != 0 && (i3 = this.S) != 0 && (i4 = this.R) != 0) {
                int i5 = (i2 * i3) / i4;
                MyImageView myImageView = this.B;
                if (myImageView != null && i5 != 0) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) myImageView.getLayoutParams();
                    layoutParams.width = this.O;
                    layoutParams.height = i5;
                    this.B.setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    private void p() {
        try {
            this.i = t0.i(getContext()) >= t0.h(getContext());
            this.j = this.i;
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public View q() {
        try {
            this.g0 = new RelativeLayout(getContext());
            this.g0.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            ImageView imageView = new ImageView(getContext());
            this.h0 = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(t0.a(getContext(), 30.0f), t0.a(getContext(), 30.0f));
            layoutParams.addRule(11);
            layoutParams.addRule(10);
            layoutParams.topMargin = t0.a(getContext(), 8.0f);
            layoutParams.rightMargin = t0.a(getContext(), 8.0f);
            this.h0.setLayoutParams(layoutParams);
            this.h0.setBackgroundResource(g0.a(getContext(), "mbridge_nativex_close", "drawable"));
            this.h0.setOnClickListener(new q());
            this.A.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            this.g0.addView(this.A);
            this.g0.addView(this.h0);
            return this.g0;
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
            return null;
        }
    }

    private void r() {
        try {
            if (this.h) {
                MediaViewPlayerView mediaViewPlayerView = this.v;
                if (mediaViewPlayerView == null) {
                    o0.b(TAG, "fullscreen playerview is null return");
                } else if (!this.e) {
                    mediaViewPlayerView.pause();
                } else if (mediaViewPlayerView.isPlaying()) {
                    o0.c(TAG, "fullscreen windowfocuse true isPlaying do nothing return");
                } else {
                    MediaViewPlayerView mediaViewPlayerView2 = this.v;
                    if (mediaViewPlayerView2 != null && !mediaViewPlayerView2.isComplete() && !this.v.getIsActiviePause()) {
                        this.v.onClickPlayButton();
                    }
                }
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    private void s() {
        try {
            p();
            a((View) this.F, getAllScreenWidth(), getAllScreenHeight());
            com.mbridge.msdk.nativex.view.mbfullview.a.a(getContext()).a(this.E, this.i);
            if (this.i) {
                O();
            } else {
                P();
            }
            this.L.postDelayed(new d(), 3000);
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    private void t() {
        this.L = new j();
    }

    /* access modifiers changed from: private */
    public void u() {
        try {
            if (this.a0 == s.f5764b && this.w != null) {
                int allScreenWidth = (int) getAllScreenWidth();
                int h2 = t0.h(getContext());
                if (!this.h) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.w.getLayoutParams();
                    layoutParams.width = this.O;
                    layoutParams.height = this.N;
                    layoutParams.addRule(13);
                    this.w.setLayoutParams(layoutParams);
                } else {
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.F.getLayoutParams();
                    layoutParams2.width = allScreenWidth;
                    layoutParams2.height = h2;
                    layoutParams2.addRule(13);
                    this.F.setLayoutParams(layoutParams2);
                }
                S();
                if (!this.h) {
                    a((View) this.v, (float) this.O, (float) this.N);
                } else {
                    a((View) this.v, (float) allScreenWidth, (float) h2);
                }
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    private void v() {
        try {
            CampaignEx campaignEx = this.M;
            if (campaignEx == null) {
                return;
            }
            if (!y0.a(campaignEx.getVideoResolution())) {
                String[] split = this.M.getVideoResolution().split("x");
                if (split != null && split.length == 2) {
                    String str = split[0];
                    String str2 = split[1];
                    double m2 = t0.m(str);
                    double m3 = t0.m(str2);
                    if (m2 > 0.0d && m3 > 0.0d) {
                        this.P = m2;
                        this.Q = m3;
                    }
                }
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    private void w() {
        int a2 = g0.a(getContext(), "mbridge_nativex_mbmediaview", TtmlNode.TAG_LAYOUT);
        if (!g0.a(a2)) {
            o0.b(TAG, "can not find mediaview resource");
            return;
        }
        View inflate = LayoutInflater.from(getContext()).inflate(a2, (ViewGroup) null);
        this.x = (RelativeLayout) inflate.findViewById(g0.a(getContext(), "mbridge_rl_mediaview_root", "id"));
        this.w = (RelativeLayout) inflate.findViewById(g0.a(getContext(), "mbridge_ll_playerview_container", "id"));
        this.B = (MyImageView) inflate.findViewById(g0.a(getContext(), "mbridge_my_big_img", "id"));
        this.C = (ProgressBar) inflate.findViewById(g0.a(getContext(), "mbridge_native_pb", "id"));
        this.y = (RelativeLayout) inflate.findViewById(g0.a(getContext(), "mbridge_nativex_webview_layout", "id"));
        this.z = (WindVaneWebViewForNV) inflate.findViewById(g0.a(getContext(), "mbridge_nativex_webview_layout_webview", "id"));
        this.x.setClickable(true);
        addView(inflate, -1, -1);
    }

    /* access modifiers changed from: private */
    public void x() {
        RelativeLayout relativeLayout;
        int i2;
        int i3;
        try {
            if (this.a0 == s.GIF) {
                int i4 = this.O;
                if (i4 != 0 && (i2 = this.S) != 0 && (i3 = this.R) != 0) {
                    int i5 = (i4 * i2) / i3;
                    RelativeLayout relativeLayout2 = this.y;
                    if (relativeLayout2 != null && i5 != 0) {
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout2.getLayoutParams();
                        layoutParams.width = this.O;
                        layoutParams.height = i5;
                        layoutParams.addRule(13);
                        this.y.setLayoutParams(layoutParams);
                    }
                } else if (i4 != 0 && (relativeLayout = this.y) != null) {
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
                    int i6 = this.O;
                    layoutParams2.width = i6;
                    layoutParams2.height = (i6 * LevelPlayAdError.ERROR_CODE_LOAD_FAILED_ALREADY_CALLED) / cs.c.d;
                    layoutParams2.addRule(13);
                    this.y.setLayoutParams(layoutParams2);
                }
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    private boolean y() {
        try {
            com.mbridge.msdk.setting.l unitSetting = getUnitSetting();
            if (unitSetting == null) {
                return false;
            }
            int L2 = unitSetting.L();
            if (L2 == 1) {
                if (t0.n(getContext())) {
                    return true;
                }
                return false;
            } else if (L2 == 2) {
                return false;
            } else {
                if (L2 == 3) {
                    if (!q0.a().a("s_a_w_n_c", true) || t0.l(getContext())) {
                        return true;
                    }
                    return false;
                } else if (t0.n(getContext())) {
                    return true;
                } else {
                    return false;
                }
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    private void z() {
        try {
            MediaViewPlayerView mediaViewPlayerView = this.v;
            if (mediaViewPlayerView != null) {
                mediaViewPlayerView.pause();
            }
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    public void setOnMediaViewListener(OnMBMediaViewListenerPlus onMBMediaViewListenerPlus) {
        this.c0 = onMBMediaViewListenerPlus;
    }

    private void d() {
        try {
            this.v.showSoundIndicator(this.l);
            this.v.showProgressView(this.k);
            OnMBMediaViewListener onMBMediaViewListener = this.b0;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onExitFullscreen();
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.c0;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onExitFullscreen();
            }
            MediaEvents mediaEvents = this.s;
            if (mediaEvents != null) {
                mediaEvents.playerStateChange(PlayerState.NORMAL);
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    private void c() {
        try {
            OnMBMediaViewListener onMBMediaViewListener = this.b0;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onEnterFullscreen();
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.c0;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onEnterFullscreen();
            }
            MediaEvents mediaEvents = this.s;
            if (mediaEvents != null) {
                mediaEvents.playerStateChange(PlayerState.FULLSCREEN);
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    private void b(Context context) {
        try {
            t();
            w();
            this.k0 = context;
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void a(Campaign campaign, String str) {
        try {
            OnMBMediaViewListener onMBMediaViewListener = this.b0;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onFinishRedirection(campaign, str);
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.c0;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onFinishRedirection(campaign, str);
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void b(Campaign campaign, String str) {
        try {
            OnMBMediaViewListener onMBMediaViewListener = this.b0;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onRedirectionFailed(campaign, str);
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.c0;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onRedirectionFailed(campaign, str);
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void c(Campaign campaign, String str) {
        try {
            OnMBMediaViewListener onMBMediaViewListener = this.b0;
            if (onMBMediaViewListener != null) {
                onMBMediaViewListener.onStartRedirection(campaign, str);
            }
            OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.c0;
            if (onMBMediaViewListenerPlus != null) {
                onMBMediaViewListenerPlus.onStartRedirection(campaign, str);
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    public void a(String str) {
        try {
            if (!TextUtils.isEmpty(str) && !this.n.contains(str)) {
                this.n.add(str);
                OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.c0;
                if (onMBMediaViewListenerPlus != null) {
                    onMBMediaViewListenerPlus.onVideoComplete();
                }
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    public void b(String str) {
        try {
            if (!TextUtils.isEmpty(str) && !this.m.contains(str)) {
                this.m.add(str);
                OnMBMediaViewListener onMBMediaViewListener = this.b0;
                if (onMBMediaViewListener != null) {
                    onMBMediaViewListener.onVideoStart();
                }
                OnMBMediaViewListenerPlus onMBMediaViewListenerPlus = this.c0;
                if (onMBMediaViewListenerPlus != null) {
                    onMBMediaViewListenerPlus.onVideoStart();
                }
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void c(String str) {
        com.mbridge.msdk.foundation.entity.m mVar;
        try {
            com.mbridge.msdk.foundation.db.n a2 = com.mbridge.msdk.foundation.db.n.a((com.mbridge.msdk.foundation.db.f) com.mbridge.msdk.foundation.db.g.a(getContext()));
            if (!TextUtils.isEmpty(this.M.getNoticeUrl())) {
                int s2 = k0.s(getContext());
                mVar = new com.mbridge.msdk.foundation.entity.m("2000021", s2, this.M.getNoticeUrl(), str, k0.a(getContext(), s2));
            } else if (!TextUtils.isEmpty(this.M.getClickURL())) {
                int s3 = k0.s(getContext());
                mVar = new com.mbridge.msdk.foundation.entity.m("2000021", s3, this.M.getClickURL(), str, k0.a(getContext(), s3));
            } else {
                mVar = null;
            }
            if (mVar != null) {
                mVar.b(this.M.getId());
                mVar.v(this.M.getVideoUrlEncode());
                mVar.m(str);
                mVar.n(this.M.getRequestId());
                mVar.o(this.M.getRequestIdNotice());
                mVar.u(getUnitId());
                a2.a(mVar);
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void a(Context context) {
        h();
    }

    private s a(boolean z2) {
        s sVar;
        try {
            CampaignEx campaignEx = this.M;
            s sVar2 = null;
            if (campaignEx == null) {
                return null;
            }
            if (y0.a(campaignEx.getVideoUrlEncode())) {
                if (y0.b(this.M.getImageUrl())) {
                    sVar2 = s.BIG_IMAGE;
                }
                if (!y0.b(this.M.getGifUrl())) {
                    return sVar2;
                }
                if (y0.a(this.M.getImageUrl())) {
                    sVar2 = s.GIF;
                }
                this.z.setWebViewClient(new y(this));
                j();
                return sVar2;
            }
            if (!this.g || this.W == null) {
                sVar = s.BIG_IMAGE;
            } else if (y0.b(this.M.getVideoUrlEncode()) && y0.a(this.M.getImageUrl())) {
                sVar = s.f5764b;
            } else if (!y0.b(this.M.getVideoUrlEncode()) || !y0.b(this.M.getImageUrl())) {
                return null;
            } else {
                if (com.mbridge.msdk.videocommon.download.l.a(this.W, getReadyRate())) {
                    return s.f5764b;
                }
                s sVar3 = s.BIG_IMAGE;
                if (!z2 || !this.a) {
                    return sVar3;
                }
                this.W.b((com.mbridge.msdk.videocommon.listener.a) new x(this));
                return sVar3;
            }
            return sVar;
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
            return s.BIG_IMAGE;
        }
    }

    private void b() {
        try {
            if (this.M == null) {
                o0.c(TAG, "campaign is null addPlayerView return");
            }
            MediaViewPlayerView mediaViewPlayerView = this.v;
            if (!(mediaViewPlayerView == null || mediaViewPlayerView.getParent() == null)) {
                ((ViewGroup) this.v.getParent()).removeView(this.v);
            }
            Z();
            MediaViewPlayerView mediaViewPlayerView2 = new MediaViewPlayerView(getContext());
            this.v = mediaViewPlayerView2;
            mediaViewPlayerView2.showProgressView(this.k);
            this.v.showSoundIndicator(this.l);
            if (this.f) {
                this.v.openSound();
            } else {
                this.v.closeSound();
            }
            this.v.setAllowLoopPlay(this.f5757b);
            this.v.initPlayerViewData(getPlayUrl(), this.M, y(), this, this.W, getUnitId());
            this.v.setOnMediaViewPlayerViewListener(new u(this));
            this.w.addView(this.v, -1, -1);
            T();
            AdSession adSession = this.q;
            if (adSession != null) {
                MediaViewPlayerView mediaViewPlayerView3 = this.v;
                if (mediaViewPlayerView3 != null) {
                    mediaViewPlayerView3.registerView(adSession);
                }
                this.r = AdEvents.createAdEvents(this.q);
                this.s = MediaEvents.createMediaEvents(this.q);
                this.q.start();
                this.r.loaded(VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE));
                MediaViewPlayerView mediaViewPlayerView4 = this.v;
                if (mediaViewPlayerView4 != null) {
                    mediaViewPlayerView4.setVideoEvents(this.s);
                }
                AdEvents adEvents = this.r;
                if (adEvents != null) {
                    adEvents.impressionOccurred();
                }
            }
        } catch (Exception e2) {
            o0.a("omsdk", e2.getMessage());
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
        }
    }

    public BaseMBMediaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context);
    }

    private boolean c(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    /* access modifiers changed from: private */
    public boolean a(View view) {
        try {
            CampaignEx campaignEx = this.M;
            return !b1.a(view, campaignEx == null ? 0 : campaignEx.getImpReportType());
        } catch (Throwable th) {
            o0.b(TAG, th.getMessage());
            return false;
        }
    }

    public void a() {
        WindowInsets rootWindowInsets;
        CampaignEx campaignEx;
        try {
            if (getRootView() != null) {
                if (getRootView() instanceof ViewGroup) {
                    BaseView.a handleViewStyleResult = handleViewStyleResult(getContext());
                    if (handleViewStyleResult != null) {
                        BaseView fullScreenViewByStyle = getFullScreenViewByStyle(getContext(), handleViewStyleResult);
                        this.E = fullScreenViewByStyle;
                        if (fullScreenViewByStyle != null && k()) {
                            com.mbridge.msdk.nativex.view.mbfullview.a a2 = com.mbridge.msdk.nativex.view.mbfullview.a.a(getContext());
                            BaseView baseView = this.E;
                            a2.a(baseView.style, this.M, baseView);
                            this.h = true;
                            this.p = false;
                            MediaViewPlayerView mediaViewPlayerView = this.v;
                            if (mediaViewPlayerView != null) {
                                mediaViewPlayerView.setEnterFullScreen();
                                this.v.setIsActivePause(false);
                            }
                            c();
                            FrameLayout frameLayout = (FrameLayout) getRootView().findViewById(16908290);
                            RelativeLayout relativeLayout = new RelativeLayout(getContext());
                            this.D = relativeLayout;
                            relativeLayout.setClickable(true);
                            ViewGroup viewGroup = (ViewGroup) this.v.getParent();
                            int childCount = viewGroup.getChildCount();
                            int i2 = 0;
                            while (true) {
                                if (i2 >= childCount) {
                                    break;
                                } else if (viewGroup.getChildAt(i2) == this.v) {
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                            this.K = i2;
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            frameLayout2.setId(100);
                            viewGroup.addView(frameLayout2, i2, new ViewGroup.LayoutParams(getWidth(), getHeight()));
                            viewGroup.removeView(this.v);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                            relativeLayout.setId(101);
                            new RelativeLayout.LayoutParams(-1, -1);
                            this.J.addView(this.v, new RelativeLayout.LayoutParams(-1, -1));
                            if (!(this.J == null || (campaignEx = this.M) == null || campaignEx.getPrivacyButtonTemplateVisibility() == 0)) {
                                try {
                                    MBAdChoice mBAdChoice = new MBAdChoice(com.mbridge.msdk.foundation.controller.c.m().d());
                                    mBAdChoice.setCampaign(this.M);
                                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 12.0f), t0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 12.0f));
                                    layoutParams2.addRule(11);
                                    layoutParams2.addRule(12);
                                    this.J.addView(mBAdChoice, layoutParams2);
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }
                            if (this.u) {
                                a(frameLayout);
                            }
                            frameLayout.addView(relativeLayout, layoutParams);
                            int i3 = i.a[this.E.style.ordinal()] != 2 ? -16777216 : -1;
                            int i4 = this.t;
                            if (i4 != 0) {
                                relativeLayout.setBackgroundColor(i4);
                            } else {
                                relativeLayout.setBackgroundColor(i3);
                            }
                            this.E.setId(103);
                            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
                            int[] iArr = new int[2];
                            frameLayout.getLocationInWindow(iArr);
                            int i5 = iArr[1];
                            this.d0 = i5;
                            if (i5 == 0 && (rootWindowInsets = getRootWindowInsets()) != null) {
                                layoutParams3.setMargins(0, rootWindowInsets.getStableInsetTop(), 0, 0);
                            }
                            relativeLayout.addView(this.E, layoutParams3);
                            s();
                            Q();
                            MediaViewPlayerView mediaViewPlayerView2 = this.v;
                            if (mediaViewPlayerView2 != null) {
                                mediaViewPlayerView2.openSound();
                                MediaViewPlayerView mediaViewPlayerView3 = this.v;
                                mediaViewPlayerView3.setMediaViewPlayListener(new p(mediaViewPlayerView3));
                            }
                            b(false);
                            F();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            o0.c(TAG, "rootView is null");
        } catch (Exception e3) {
            o0.b(TAG, e3.getMessage());
        }
    }

    private void b(int i2) {
        CampaignEx.b mediaViewHolder;
        Map<Integer, String> map;
        try {
            CampaignEx campaignEx = this.M;
            if (campaignEx != null && (mediaViewHolder = campaignEx.getMediaViewHolder()) != null && !mediaViewHolder.f5544b && (map = mediaViewHolder.a) != null && map.size() > 0) {
                Map<Integer, String> map2 = mediaViewHolder.a;
                Iterator<Map.Entry<Integer, String>> it2 = map2.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry next = it2.next();
                    String str = (String) next.getValue();
                    if (i2 >= ((Integer) next.getKey()).intValue() && !TextUtils.isEmpty(str)) {
                        Context context = getContext();
                        CampaignEx campaignEx2 = this.M;
                        com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), str, false, false);
                        it2.remove();
                    }
                }
                if (map2.size() <= 0) {
                    mediaViewHolder.f5544b = true;
                }
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    private void b(boolean z2) {
        try {
            int nvT2 = this.M.getNvT2();
            if (this.A == null) {
                WindVaneWebViewForNV windVaneWebViewForNV = new WindVaneWebViewForNV(getContext());
                this.A = windVaneWebViewForNV;
                windVaneWebViewForNV.setObject(this);
                this.A.setBackListener(new e());
                this.A.setWebViewListener(new f());
            }
            if (nvT2 == 3) {
                String str = this.M.getendcard_url();
                if (!TextUtils.isEmpty(str)) {
                    this.M.getMediaViewHolder();
                    if (!str.contains(".zip") || !str.contains(ResourceManager.KEY_MD5FILENAME)) {
                        String htmlContentFromUrl = HTMLResourceManager.getInstance().getHtmlContentFromUrl(str);
                        if (y0.b(htmlContentFromUrl)) {
                            o0.a(TAG, "load html...");
                            this.f0 = true;
                            this.A.loadDataWithBaseURL(str, htmlContentFromUrl, "text/html", C.UTF8_NAME, (String) null);
                            return;
                        }
                        return;
                    }
                    String h5ResAddress = H5DownLoadManager.getInstance().getH5ResAddress(str);
                    if (y0.b(h5ResAddress)) {
                        this.f0 = true;
                        this.A.loadUrl(h5ResAddress);
                    }
                }
            } else if (nvT2 == 4) {
                this.f0 = true;
                CampaignEx campaignEx = this.M;
                if (campaignEx != null) {
                    com.mbridge.msdk.foundation.same.webview.a aVar = new com.mbridge.msdk.foundation.same.webview.a(campaignEx);
                    aVar.a(this.M.getAppName());
                    this.A.setDownloadListener(aVar);
                    this.A.setFilter(new v((j) null));
                }
            }
        } catch (Exception e2) {
            o0.b(TAG, e2.getMessage());
        }
    }

    private void a(FrameLayout frameLayout) {
        BitmapDrawable a2;
        if (frameLayout != null && (a2 = com.mbridge.msdk.foundation.controller.c.m().a(getUnitId(), this.M.getAdType())) != null) {
            ImageView imageView = new ImageView(com.mbridge.msdk.foundation.controller.c.m().d());
            t0.a(imageView, a2, getResources().getDisplayMetrics());
            this.E.addView(imageView, new RelativeLayout.LayoutParams(-1, -1));
            AdSession adSession = this.q;
            if (adSession != null) {
                adSession.addFriendlyObstruction(imageView, FriendlyObstructionPurpose.OTHER, (String) null);
            }
        }
    }

    private void a(View view, float f2, float f3) {
        if (view != null) {
            try {
                double d2 = this.P;
                double d3 = 0.0d;
                if (d2 > 0.0d) {
                    double d4 = this.Q;
                    if (d4 > 0.0d) {
                        double d5 = d2 / d4;
                        if (f2 > 0.0f && f3 > 0.0f) {
                            d3 = (double) (f2 / f3);
                        }
                        double a2 = t0.a(Double.valueOf(d5));
                        double a3 = t0.a(Double.valueOf(d3));
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.w.getLayoutParams();
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view.getLayoutParams();
                        boolean z2 = c(getContext()) && this.i;
                        int i2 = -1;
                        if (a2 > a3) {
                            double d6 = (((double) f2) * this.Q) / this.P;
                            layoutParams2.width = -1;
                            if (!z2) {
                                i2 = (int) d6;
                            }
                            layoutParams2.height = i2;
                            layoutParams2.addRule(13);
                            layoutParams.width = this.O;
                            layoutParams.height = (int) d6;
                            layoutParams.addRule(13);
                        } else if (a2 < a3) {
                            double d7 = ((double) f3) * d5;
                            layoutParams2.width = z2 ? -1 : (int) d7;
                            layoutParams2.height = -1;
                            layoutParams2.addRule(13);
                            layoutParams.width = (int) d7;
                            layoutParams.height = this.N;
                            layoutParams.addRule(13);
                        } else {
                            layoutParams2.width = -1;
                            layoutParams2.height = -1;
                            layoutParams.width = this.O;
                            layoutParams.height = this.N;
                            layoutParams.addRule(13);
                        }
                        if (!this.h) {
                            this.w.setLayoutParams(layoutParams);
                        }
                        view.setLayoutParams(layoutParams2);
                        return;
                    }
                }
                setPlayViewParamsDefault(view);
            } catch (Throwable th) {
                o0.b(TAG, th.getMessage());
            }
        }
    }

    private void a(int i2, int i3) {
        CampaignEx.b mediaViewHolder;
        try {
            CampaignEx campaignEx = this.M;
            if (campaignEx != null && (mediaViewHolder = campaignEx.getMediaViewHolder()) != null && !mediaViewHolder.h && i3 != 0) {
                List<Map<Integer, String>> o2 = this.M.getNativeVideoTracking().o();
                int i4 = ((i2 + 1) * 100) / i3;
                if (o2 != null) {
                    int i5 = 0;
                    while (i5 < o2.size()) {
                        Map map = o2.get(i5);
                        if (map != null && map.size() > 0) {
                            Iterator it2 = map.entrySet().iterator();
                            while (it2.hasNext()) {
                                Map.Entry entry = (Map.Entry) it2.next();
                                int intValue = ((Integer) entry.getKey()).intValue();
                                String str = (String) entry.getValue();
                                if (intValue <= i4 && !TextUtils.isEmpty(str)) {
                                    Context context = getContext();
                                    CampaignEx campaignEx2 = this.M;
                                    com.mbridge.msdk.click.a.a(context, campaignEx2, campaignEx2.getCampaignUnitId(), new String[]{str}, false, true);
                                    it2.remove();
                                    o2.remove(i5);
                                    i5--;
                                }
                            }
                        }
                        i5++;
                    }
                    if (o2.size() <= 0) {
                        mediaViewHolder.h = true;
                    }
                }
            }
        } catch (Throwable unused) {
            o0.b(TAG, "reportPlayPercentageData error");
        }
    }

    private String a(int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i2);
            String jSONObject2 = jSONObject.toString();
            if (!TextUtils.isEmpty(jSONObject2)) {
                return Base64.encodeToString(jSONObject2.getBytes(), 2);
            }
        } catch (Throwable unused) {
            o0.b(TAG, "code to string is error");
        }
        return "";
    }

    private String a(List<CampaignEx> list, String str, String str2) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    JSONArray parseCamplistToJson = CampaignEx.parseCamplistToJson(list);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("campaignList", parseCamplistToJson);
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
                    jSONObject.put("sdk_info", str2);
                    return jSONObject.toString();
                }
            } catch (Exception e2) {
                o0.b(TAG, e2.getMessage());
            }
        }
        return null;
    }
}
