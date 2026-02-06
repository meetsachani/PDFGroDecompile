package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.adview.AppLovinAdView;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.adview.AppLovinVideoView;
import com.applovin.impl.adview.g;
import com.applovin.impl.adview.l;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.w0;
import com.applovin.impl.z7;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import com.facebook.internal.C3570OooOOo0;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.o00ooOO.C3396OooOoOO;
import oOOO0O0O.o00ooOO.C3398OooOoo0;
import oOOO0O0O.o00ooOO.C3406SJowARcXwM;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class v1 extends r1 implements AppLovinCommunicatorSubscriber {
    private final w1 N = new w1(this.a, this.d, this.f3454b);
    /* access modifiers changed from: private */
    public MediaPlayer O;
    private final View P;
    protected final AppLovinVideoView Q;
    protected final a R;
    protected final g S;
    protected e0 T;
    protected final ImageView U;
    protected l V;
    protected final ProgressBar W;
    protected ProgressBar X;
    protected ImageView Y = null;
    /* access modifiers changed from: private */
    public final e Z;
    private final d a0;
    private final Handler b0;
    private final Handler c0;
    protected final w0 d0;
    protected final w0 e0;
    private final boolean f0;
    protected boolean g0;
    protected long h0;
    private int i0;
    private int j0;
    protected boolean k0;
    /* access modifiers changed from: private */
    public boolean l0;
    private final AtomicBoolean m0;
    private final AtomicBoolean n0;
    private long o0;
    private long p0;

    public class a implements w0.b {
        final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        public void a() {
            v1 v1Var = v1.this;
            if (v1Var.T != null) {
                long seconds = ((long) this.a) - TimeUnit.MILLISECONDS.toSeconds((long) v1Var.Q.getCurrentPosition());
                if (seconds <= 0) {
                    v1.this.v = true;
                } else if (v1.this.R()) {
                    v1.this.T.setProgress((int) seconds);
                }
            }
        }

        public boolean b() {
            return v1.this.R();
        }
    }

    public class b implements w0.b {
        final /* synthetic */ Integer a;

        public b(Integer num) {
            this.a = num;
        }

        public void a() {
            v1 v1Var = v1.this;
            if (v1Var.k0) {
                v1Var.W.setVisibility(8);
                return;
            }
            v1.this.W.setProgress((int) ((((float) v1Var.Q.getCurrentPosition()) / ((float) v1.this.h0)) * ((float) this.a.intValue())));
        }

        public boolean b() {
            return !v1.this.k0;
        }
    }

    public class c implements w0.b {
        final /* synthetic */ long a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Integer f3552b;
        final /* synthetic */ Long c;

        public c(long j, Integer num, Long l) {
            this.a = j;
            this.f3552b = num;
            this.c = l;
        }

        public void a() {
            v1.this.X.setProgress((int) ((((float) v1.this.r) / ((float) this.a)) * ((float) this.f3552b.intValue())));
            v1 v1Var = v1.this;
            v1Var.r = this.c.longValue() + v1Var.r;
        }

        public boolean b() {
            return v1.this.r < this.a;
        }
    }

    public class d implements z7.a {
        private d() {
        }

        public void a(l lVar) {
            o oVar = v1.this.c;
            if (o.a()) {
                v1.this.c.a("AppLovinFullscreenActivity", "Closing ad from video button...");
            }
            v1.this.a("video_button");
        }

        public void b(l lVar) {
            o oVar = v1.this.c;
            if (o.a()) {
                v1.this.c.a("AppLovinFullscreenActivity", "Clicking through from video button...");
            }
            v1.this.a(lVar.getAndClearLastClickEvent(), (Bundle) null);
        }

        public void c(l lVar) {
            o oVar = v1.this.c;
            if (o.a()) {
                v1.this.c.a("AppLovinFullscreenActivity", "Fully Watched from video button...");
            }
            v1.this.K = true;
        }

        public void d(l lVar) {
            o oVar = v1.this.c;
            if (o.a()) {
                v1.this.c.a("AppLovinFullscreenActivity", "Skipping video from video button...");
            }
            v1.this.V();
        }

        public /* synthetic */ d(v1 v1Var, a aVar) {
            this();
        }

        public void a(l lVar, Bundle bundle) {
            o oVar = v1.this.c;
            if (o.a()) {
                v1.this.c.a("AppLovinFullscreenActivity", "Attempting to launch Direct Download from video button...");
            }
            v1.this.a(lVar.getAndClearLastClickEvent(), bundle);
        }

        public void b(Uri uri, l lVar) {
            o oVar = v1.this.c;
            if (o.a()) {
                v1.this.c.a("AppLovinFullscreenActivity", "Attempting to report a template error from video button...");
            }
            x6.c(uri, v1.this.i.getController().g(), v1.this.f3454b);
        }

        public void a(Uri uri, l lVar) {
            o oVar = v1.this.c;
            if (o.a()) {
                v1.this.c.a("AppLovinFullscreenActivity", "Attempting to load a url from video button...");
            }
            x6.a(uri, v1.this.i.getController(), v1.this.f3454b);
        }
    }

    public class e implements MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnCompletionListener, AppLovinTouchToClickListener.OnClickListener {
        private e() {
        }

        public void onClick(View view, MotionEvent motionEvent) {
            v1.this.a(motionEvent, (Bundle) null);
        }

        public void onCompletion(MediaPlayer mediaPlayer) {
            o oVar = v1.this.c;
            if (o.a()) {
                v1.this.c.a("AppLovinFullscreenActivity", "Video completed");
            }
            boolean unused = v1.this.l0 = true;
            v1 v1Var = v1.this;
            if (!v1Var.t) {
                v1Var.U();
            } else if (v1Var.i()) {
                v1.this.B();
            }
        }

        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            v1.this.g(C5436HISPj7KHQ7.BsUTWEAMAI(i, i2, "Video view error (", ",", ")"));
            v1.this.Q.start();
            return true;
        }

        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            o oVar = v1.this.c;
            if (o.a()) {
                v1.this.c.a("AppLovinFullscreenActivity", C5436HISPj7KHQ7.BsUTWEAMAI(i, i2, "MediaPlayer Info: (", ", ", ")"));
            }
            if (i == 701) {
                v1.this.T();
                return false;
            } else if (i == 3) {
                v1.this.d0.b();
                v1 v1Var = v1.this;
                if (v1Var.S != null) {
                    v1Var.Q();
                }
                v1.this.F();
                if (!v1.this.H.b()) {
                    return false;
                }
                v1.this.w();
                return false;
            } else if (i != 702) {
                return false;
            } else {
                v1.this.F();
                return false;
            }
        }

        public void onPrepared(MediaPlayer mediaPlayer) {
            MediaPlayer unused = v1.this.O = mediaPlayer;
            mediaPlayer.setOnInfoListener(v1.this.Z);
            mediaPlayer.setOnErrorListener(v1.this.Z);
            float f = v1.this.g0 ^ true ? 1.0f : 0.0f;
            mediaPlayer.setVolume(f, f);
            v1.this.u = (int) TimeUnit.MILLISECONDS.toSeconds((long) mediaPlayer.getDuration());
            v1.this.d((long) mediaPlayer.getDuration());
            v1.this.P();
            o oVar = v1.this.c;
            if (o.a()) {
                o oVar2 = v1.this.c;
                oVar2.a("AppLovinFullscreenActivity", "MediaPlayer prepared: " + v1.this.O);
            }
        }

        public /* synthetic */ e(v1 v1Var, a aVar) {
            this();
        }
    }

    public class f implements View.OnClickListener {
        private f() {
        }

        public void onClick(View view) {
            v1 v1Var = v1.this;
            if (view == v1Var.S) {
                v1Var.V();
            } else if (view == v1Var.U) {
                v1Var.W();
            } else if (o.a()) {
                o oVar = v1.this.c;
                oVar.b("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
            }
        }

        public /* synthetic */ f(v1 v1Var, a aVar) {
            this();
        }
    }

    public v1(com.applovin.impl.sdk.ad.b bVar, Activity activity, Map map, k kVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(bVar, activity, map, kVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        e eVar = new e(this, (a) null);
        this.Z = eVar;
        d dVar = new d(this, (a) null);
        this.a0 = dVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.b0 = handler;
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.c0 = handler2;
        w0 w0Var = new w0(handler, this.f3454b);
        this.d0 = w0Var;
        this.e0 = new w0(handler2, this.f3454b);
        boolean Q0 = this.a.Q0();
        this.f0 = Q0;
        this.g0 = a7.e(this.f3454b);
        this.j0 = -1;
        this.m0 = new AtomicBoolean();
        this.n0 = new AtomicBoolean();
        this.o0 = -2;
        this.p0 = 0;
        if (bVar.hasVideoUrl()) {
            AppLovinVideoView appLovinVideoView = new AppLovinVideoView(activity);
            this.Q = appLovinVideoView;
            appLovinVideoView.setOnPreparedListener(eVar);
            appLovinVideoView.setOnCompletionListener(eVar);
            appLovinVideoView.setOnErrorListener(eVar);
            bVar.h().putString("video_view_address", r7.a((View) appLovinVideoView));
            View view = new View(activity);
            this.P = view;
            boolean z = false;
            view.setBackgroundColor(Color.argb(254, 0, 0, 0));
            if (((Boolean) kVar.a(l4.k1)).booleanValue()) {
                view.setOnTouchListener(new AppLovinTouchToClickListener(kVar, l4.i0, activity, eVar));
            } else {
                appLovinVideoView.setOnTouchListener(new AppLovinTouchToClickListener(kVar, l4.i0, activity, eVar));
                view.setOnTouchListener(new C3570OooOOo0(1));
            }
            f fVar = new f(this, (a) null);
            if (bVar.o0() >= 0) {
                g gVar = new g(bVar.e0(), activity);
                this.S = gVar;
                gVar.setVisibility(8);
                gVar.setOnClickListener(fVar);
            } else {
                this.S = null;
            }
            if (a(this.g0, kVar)) {
                ImageView imageView = new ImageView(activity);
                this.U = imageView;
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setClickable(true);
                imageView.setOnClickListener(fVar);
                e(this.g0);
            } else {
                this.U = null;
            }
            String l02 = bVar.l0();
            if (StringUtils.isValidString(l02)) {
                z7 z7Var = new z7(kVar);
                z7Var.a(new WeakReference(dVar));
                l lVar = new l(bVar.k0(), bVar, z7Var, activity);
                this.V = lVar;
                lVar.a(l02);
            } else {
                this.V = null;
            }
            if (Q0) {
                a aVar = new a(activity, ((Integer) kVar.a(l4.n2)).intValue(), 16842874);
                this.R = aVar;
                aVar.setColor(Color.parseColor("#75FFFFFF"));
                aVar.setBackgroundColor(Color.parseColor("#00000000"));
                aVar.setVisibility(8);
                AppLovinCommunicator.getInstance(activity).subscribe((AppLovinCommunicatorSubscriber) this, "video_caching_failed");
            } else {
                this.R = null;
            }
            int d2 = d();
            if (((Boolean) kVar.a(l4.S1)).booleanValue() && d2 > 0) {
                z = true;
            }
            if (this.T == null && z) {
                this.T = new e0(activity);
                int t = bVar.t();
                this.T.setTextColor(t);
                this.T.setTextSize((float) ((Integer) kVar.a(l4.R1)).intValue());
                this.T.setFinishedStrokeColor(t);
                this.T.setFinishedStrokeWidth((float) ((Integer) kVar.a(l4.Q1)).intValue());
                this.T.setMax(d2);
                this.T.setProgress(d2);
                w0Var.a("COUNTDOWN_CLOCK", TimeUnit.SECONDS.toMillis(1), new a(d2));
            }
            if (bVar.v0()) {
                Integer num = (Integer) kVar.a(l4.l2);
                ProgressBar progressBar = new ProgressBar(activity, (AttributeSet) null, 16842872);
                this.W = progressBar;
                a(progressBar, bVar.u0(), num.intValue());
                w0Var.a("PROGRESS_BAR", ((Long) kVar.a(l4.k2)).longValue(), new b(num));
                return;
            }
            this.W = null;
            return;
        }
        throw new IllegalStateException("Attempting to use fullscreen video ad presenter for non-video ad");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I() {
        a aVar = this.R;
        if (aVar != null) {
            aVar.b();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J() {
        a aVar = this.R;
        if (aVar != null) {
            aVar.a();
            a aVar2 = this.R;
            Objects.requireNonNull(aVar2);
            a((Runnable) new C3381OooO0Oo(aVar2, 5), 2000);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K() {
        this.o0 = -1;
        this.p0 = SystemClock.elapsedRealtime();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L() {
        a aVar = this.R;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M() {
        this.q = SystemClock.elapsedRealtime();
    }

    private void N() {
        l lVar;
        q7 m02 = this.a.m0();
        if (m02 != null && m02.j() && !this.k0 && (lVar = this.V) != null) {
            AppLovinSdkUtils.runOnUiThread(new C3398OooOoo0(this, lVar.getVisibility() == 4, m02.h(), 0));
        }
    }

    /* access modifiers changed from: private */
    public void O() {
        if (this.k0) {
            if (o.a()) {
                this.c.k("AppLovinFullscreenActivity", "Skip video resume - postitial shown");
            }
        } else if (this.f3454b.m0().isApplicationPaused()) {
            if (o.a()) {
                this.c.k("AppLovinFullscreenActivity", "Skip video resume - app paused");
            }
        } else if (this.j0 >= 0) {
            if (o.a()) {
                o oVar = this.c;
                oVar.a("AppLovinFullscreenActivity", "Resuming video at position " + this.j0 + "ms for MediaPlayer: " + this.O);
            }
            this.Q.seekTo(this.j0);
            this.Q.start();
            this.d0.b();
            this.j0 = -1;
            a((Runnable) new C3396OooOoOO(this, 4), 250);
        } else if (o.a()) {
            this.c.a("AppLovinFullscreenActivity", "Invalid last video position");
        }
    }

    /* access modifiers changed from: private */
    public void Q() {
        if (this.n0.compareAndSet(false, true)) {
            a(this.S, this.a.o0(), (Runnable) new C3396OooOoOO(this, 1));
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        return true;
    }

    private void e(boolean z) {
        if (k0.d()) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) this.d.getDrawable(z ? R.drawable.applovin_ic_unmute_to_mute : R.drawable.applovin_ic_mute_to_unmute);
            if (animatedVectorDrawable != null) {
                this.U.setScaleType(ImageView.ScaleType.FIT_XY);
                this.U.setImageDrawable(animatedVectorDrawable);
                animatedVectorDrawable.start();
                return;
            }
        }
        ImageViewUtils.setImageUri(this.U, z ? this.a.Q() : this.a.j0(), this.f3454b);
    }

    private void f(boolean z) {
        this.i0 = D();
        if (z) {
            this.Q.pause();
        } else {
            this.Q.stopPlayback();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(String str) {
        b8.a(this.V, str, "AppLovinFullscreenActivity", this.f3454b);
    }

    public void B() {
        this.N.a(this.l);
        this.q = SystemClock.elapsedRealtime();
    }

    public int D() {
        long currentPosition = (long) this.Q.getCurrentPosition();
        if (this.l0) {
            return 100;
        }
        return currentPosition > 0 ? (int) ((((float) currentPosition) / ((float) this.h0)) * 100.0f) : this.i0;
    }

    public void E() {
        this.y++;
        if (this.a.E()) {
            if (o.a()) {
                this.c.a("AppLovinFullscreenActivity", "Dismissing ad on video skip...");
            }
            a("video_skip");
            return;
        }
        if (o.a()) {
            this.c.a("AppLovinFullscreenActivity", "Skipping video...");
        }
        U();
    }

    public void F() {
        AppLovinSdkUtils.runOnUiThread(new C3396OooOoOO(this, 3));
    }

    public boolean G() {
        if (!this.K || !this.a.j1()) {
            return H();
        }
        return true;
    }

    public boolean H() {
        return D() >= this.a.q0();
    }

    public void P() {
        long j;
        long millis;
        long j2 = 0;
        if (this.a.Y() >= 0 || this.a.Z() >= 0) {
            if (this.a.Y() >= 0) {
                j = this.a.Y();
            } else {
                com.applovin.impl.sdk.ad.a aVar = (com.applovin.impl.sdk.ad.a) this.a;
                long j3 = this.h0;
                if (j3 > 0) {
                    j2 = j3;
                }
                if (aVar.f1()) {
                    int p1 = (int) ((com.applovin.impl.sdk.ad.a) this.a).p1();
                    if (p1 > 0) {
                        millis = TimeUnit.SECONDS.toMillis((long) p1);
                    } else {
                        int s = (int) aVar.s();
                        if (s > 0) {
                            millis = TimeUnit.SECONDS.toMillis((long) s);
                        }
                    }
                    j2 += millis;
                }
                j = (long) ((((double) this.a.Z()) / 100.0d) * ((double) j2));
            }
            c(j);
        }
    }

    public boolean R() {
        return !this.v && !this.k0 && this.Q.isPlaying();
    }

    public boolean S() {
        return i() && !G();
    }

    public void T() {
        AppLovinSdkUtils.runOnUiThread(new C3396OooOoOO(this, 2));
    }

    public void U() {
        if (o.a()) {
            this.c.a("AppLovinFullscreenActivity", "Showing postitial...");
        }
        f(this.a.m1());
        long W2 = this.a.W();
        if (W2 > 0) {
            this.r = 0;
            Long l = (Long) this.f3454b.a(l4.t2);
            Integer num = (Integer) this.f3454b.a(l4.w2);
            ProgressBar progressBar = new ProgressBar(this.d, (AttributeSet) null, 16842872);
            this.X = progressBar;
            a(progressBar, this.a.V(), num.intValue());
            this.e0.a("POSTITIAL_PROGRESS_BAR", l.longValue(), new c(W2, num, l));
            this.e0.b();
        }
        this.N.a(this.k, this.j, this.i, this.X);
        StringBuilder sb = new StringBuilder("javascript:al_onPoststitialShow(");
        sb.append(this.y);
        sb.append(",");
        a(C2371HISPj7KHQ7.OooO0o0(sb, this.z, ");"), (long) this.a.H());
        if (this.k != null) {
            if (this.a.s() >= 0) {
                a(this.k, this.a.s(), (Runnable) new C3396OooOoOO(this, 6));
            } else {
                this.k.setVisibility(0);
            }
        }
        ArrayList arrayList = new ArrayList();
        g gVar = this.k;
        if (gVar != null) {
            arrayList.add(new u3(gVar, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
        }
        com.applovin.impl.adview.k kVar = this.j;
        if (kVar != null && kVar.a()) {
            com.applovin.impl.adview.k kVar2 = this.j;
            arrayList.add(new u3(kVar2, FriendlyObstructionPurpose.NOT_VISIBLE, kVar2.getIdentifier()));
        }
        ProgressBar progressBar2 = this.X;
        if (progressBar2 != null) {
            arrayList.add(new u3(progressBar2, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
        }
        this.a.getAdEventTracker().b((View) this.i, (List) arrayList);
        q();
        this.k0 = true;
    }

    public void V() {
        this.o0 = SystemClock.elapsedRealtime() - this.p0;
        if (o.a()) {
            this.c.a("AppLovinFullscreenActivity", C2371HISPj7KHQ7.OooO0o(new StringBuilder("Attempting to skip video with skip time: "), this.o0, "ms"));
        }
        if (S()) {
            w();
            o();
            if (o.a()) {
                this.c.a("AppLovinFullscreenActivity", "Prompting incentivized ad close warning");
            }
            this.H.e();
            return;
        }
        E();
    }

    public void W() {
        MediaPlayer mediaPlayer = this.O;
        if (mediaPlayer != null) {
            try {
                float f2 = this.g0 ? 1.0f : 0.0f;
                mediaPlayer.setVolume(f2, f2);
                boolean z = !this.g0;
                this.g0 = z;
                e(z);
                a(this.g0, 0);
            } catch (Throwable unused) {
            }
        }
    }

    public void d(long j) {
        this.h0 = j;
    }

    public void g(String str) {
        if (o.a()) {
            o oVar = this.c;
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Encountered media error: ", str, " for ad: ");
            OooOOO0.append(this.a);
            oVar.b("AppLovinFullscreenActivity", OooOOO0.toString());
        }
        if (this.m0.compareAndSet(false, true)) {
            if (((Boolean) this.f3454b.a(l4.L0)).booleanValue()) {
                this.f3454b.H().d(this.a, k.o());
            }
            AppLovinAdDisplayListener appLovinAdDisplayListener = this.F;
            if (appLovinAdDisplayListener instanceof f2) {
                ((f2) appLovinAdDisplayListener).onAdDisplayFailed(str);
            }
            String str2 = this.a instanceof b7 ? "handleVastVideoError" : "handleVideoError";
            this.f3454b.E().a(str2, str, this.a);
            HashMap<String, String> hashMap = CollectionUtils.hashMap("source", str2);
            CollectionUtils.putStringIfValid("error_message", str, hashMap);
            this.f3454b.g().a(y1.s, this.a, (Map) hashMap);
            a("media_error");
        }
    }

    public String getCommunicatorId() {
        return "FullscreenVideoAdPresenter";
    }

    public void n() {
        super.a(D(), this.f0, G(), this.o0);
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("video_caching_failed".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle messageData = appLovinCommunicatorMessage.getMessageData();
            if (messageData.getLong("ad_id") == this.a.getAdIdNumber() && this.f0) {
                int i = messageData.getInt("load_response_code");
                String string = messageData.getString("load_exception_message");
                if ((string != null || i < 200 || i >= 300) && !this.l0 && !this.Q.isPlaying()) {
                    g("Video cache error during stream. ResponseCode=" + i + ", exception=" + string);
                }
            }
        }
    }

    public void s() {
        if (o.a()) {
            this.c.d("AppLovinFullscreenActivity", "Destroying video components");
        }
        try {
            if (((Boolean) this.f3454b.a(l4.R5)).booleanValue()) {
                b8.b(this.V);
                this.V = null;
            }
            if (this.f0) {
                AppLovinCommunicator.getInstance(this.d).unsubscribe((AppLovinCommunicatorSubscriber) this, "video_caching_failed");
            }
            AppLovinVideoView appLovinVideoView = this.Q;
            if (appLovinVideoView != null) {
                appLovinVideoView.pause();
                this.Q.stopPlayback();
            }
            MediaPlayer mediaPlayer = this.O;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
        } catch (Throwable th) {
            o.c("AppLovinFullscreenActivity", "Unable to destroy presenter", th);
        }
        super.s();
    }

    public void w() {
        if (o.a()) {
            this.c.a("AppLovinFullscreenActivity", "Pausing video");
        }
        this.j0 = this.Q.getCurrentPosition();
        this.Q.pause();
        this.d0.c();
        if (o.a()) {
            o oVar = this.c;
            oVar.a("AppLovinFullscreenActivity", "Paused video at position " + this.j0 + "ms");
        }
    }

    public void x() {
        a((ViewGroup) null);
    }

    public void b(boolean z) {
        super.b(z);
        if (z) {
            b(0);
            if (this.k0) {
                this.e0.b();
            }
        } else if (this.k0) {
            this.e0.c();
        } else {
            w();
        }
    }

    public void f() {
        super.f();
        B();
    }

    public void a(ViewGroup viewGroup) {
        String str;
        this.N.a(this.U, this.S, this.V, this.R, this.W, this.T, this.Q, this.P, this.i, this.j, this.Y, viewGroup);
        if (k0.g() && (str = this.f3454b.n0().getExtraParameters().get("audio_focus_request")) != null) {
            this.Q.setAudioFocusRequest(Integer.parseInt(str));
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        if (!a(!this.f0)) {
            this.Q.setVideoURI(this.a.w0());
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            com.applovin.impl.adview.k kVar = this.j;
            if (kVar != null) {
                kVar.b();
            }
            this.Q.start();
            if (this.f0) {
                T();
            }
            this.i.renderAd(this.a);
            if (this.S != null) {
                this.f3454b.q0().a(new f6(this.f3454b, "scheduleSkipButton", new C3396OooOoOO(this, 5)), r5.b.TIMEOUT, this.a.p0(), true);
            }
            super.c(this.g0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(boolean z, long j) {
        if (z) {
            r7.a((View) this.V, j, (Runnable) null);
        } else {
            r7.b(this.V, j, (Runnable) null);
        }
    }

    public void b(long j) {
        a((Runnable) new C3396OooOoOO(this, 0), j);
    }

    public void b() {
        if (o.a()) {
            this.c.a("AppLovinFullscreenActivity", "Continue video from prompt - will resume in onWindowFocusChanged(true) when alert dismisses");
        }
    }

    public void g() {
        super.g();
        this.N.a((View) this.V);
        this.N.a((View) this.S);
        if (!i() || this.k0) {
            B();
        }
    }

    public void a(String str, long j) {
        super.a(str, j);
        if (this.V != null && j >= 0 && StringUtils.isValidString(str)) {
            a((Runnable) new C3406SJowARcXwM(17, this, str), j);
        }
    }

    private void a(ProgressBar progressBar, int i, int i2) {
        progressBar.setMax(i2);
        progressBar.setPadding(0, 0, 0, 0);
        if (k0.d()) {
            progressBar.setProgressTintList(ColorStateList.valueOf(i));
        }
    }

    public void a(String str) {
        this.d0.a();
        this.e0.a();
        this.b0.removeCallbacksAndMessages((Object) null);
        this.c0.removeCallbacksAndMessages((Object) null);
        if (!((Boolean) this.f3454b.a(l4.l6)).booleanValue()) {
            com.applovin.impl.sdk.ad.b bVar = this.a;
            if (bVar != null) {
                bVar.a(str);
            }
            n();
        }
        super.a(str);
    }

    public void a(MotionEvent motionEvent, Bundle bundle) {
        Context context;
        if (this.a.P0()) {
            if (o.a()) {
                this.c.a("AppLovinFullscreenActivity", "Clicking through video");
            }
            Uri n02 = this.a.n0();
            if (n02 != null) {
                if (!((Boolean) this.f3454b.a(l4.x)).booleanValue() || (context = this.d) == null) {
                    AppLovinAdView appLovinAdView = this.i;
                    context = appLovinAdView != null ? appLovinAdView.getContext() : k.o();
                }
                this.f3454b.k().trackAndLaunchVideoClick(this.a, n02, motionEvent, bundle, this, context);
                l2.a(this.E, (AppLovinAd) this.a);
                this.z++;
                return;
            }
            return;
        }
        N();
    }

    private static boolean a(boolean z, k kVar) {
        if (!((Boolean) kVar.a(l4.c2)).booleanValue()) {
            return false;
        }
        if (!((Boolean) kVar.a(l4.d2)).booleanValue() || z) {
            return true;
        }
        return ((Boolean) kVar.a(l4.f2)).booleanValue();
    }

    public void a() {
        if (o.a()) {
            this.c.a("AppLovinFullscreenActivity", "Skipping video from prompt");
        }
        E();
    }
}
