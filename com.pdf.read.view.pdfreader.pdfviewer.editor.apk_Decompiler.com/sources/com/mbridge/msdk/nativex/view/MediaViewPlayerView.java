package com.mbridge.msdk.nativex.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.playercommon.VideoNativePlayer;
import com.mbridge.msdk.playercommon.VideoPlayerStatusListener;
import com.mbridge.msdk.videocommon.view.MyImageView;
import java.io.File;
import java.util.Timer;
import java.util.TimerTask;

public class MediaViewPlayerView extends LinearLayout implements VideoPlayerStatusListener {
    private static Handler L = new Handler();
    private String A;
    private String B;
    private CampaignEx C;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.nativex.listener.a D;
    private Timer E;
    private com.mbridge.msdk.videocommon.download.a F;
    /* access modifiers changed from: private */
    public VideoNativePlayer G;
    private h H;
    private AdSession I = null;
    private MediaEvents J = null;
    private boolean K = false;
    private boolean a = false;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public boolean f5766b = false;
    /* access modifiers changed from: private */
    public boolean c = false;
    /* access modifiers changed from: private */
    public boolean d = false;
    /* access modifiers changed from: private */
    public boolean e = false;
    private boolean f = false;
    /* access modifiers changed from: private */
    public boolean g = false;
    /* access modifiers changed from: private */
    public boolean h = true;
    /* access modifiers changed from: private */
    public boolean i = false;
    /* access modifiers changed from: private */
    public boolean j = true;
    /* access modifiers changed from: private */
    public boolean k = false;
    private volatile int l = -1;
    private boolean m = true;
    private boolean n = true;
    private TextureView o;
    private LinearLayout p;
    /* access modifiers changed from: private */
    public Surface q;
    private ProgressBar r;
    /* access modifiers changed from: private */
    public MyImageView s;
    /* access modifiers changed from: private */
    public ImageView t;
    /* access modifiers changed from: private */
    public ImageView u;
    private ImageView v;
    private ImageView w;
    private View x;
    private AnimationDrawable y;
    private AlphaAnimation z;

    public class a implements View.OnClickListener {
        public a() {
        }

        public void onClick(View view) {
            try {
                if (MediaViewPlayerView.this.k) {
                    MediaViewPlayerView.this.closeSound();
                    if (MediaViewPlayerView.this.D != null) {
                        MediaViewPlayerView.this.D.b();
                        return;
                    }
                    return;
                }
                MediaViewPlayerView.this.openSound();
                if (MediaViewPlayerView.this.D != null) {
                    MediaViewPlayerView.this.D.a();
                }
            } catch (Throwable th) {
                o0.b("MediaViewPlayerView", th.getMessage());
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        public void onClick(View view) {
            try {
                MediaViewPlayerView.this.pause();
                MediaViewPlayerView.this.t.setVisibility(0);
                MediaViewPlayerView.this.n();
                MediaViewPlayerView.this.c();
                if (MediaViewPlayerView.this.D != null) {
                    MediaViewPlayerView.this.D.c();
                }
                boolean unused = MediaViewPlayerView.this.e = true;
            } catch (Throwable th) {
                o0.b("MediaViewPlayerView", th.getMessage(), th);
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        public void onClick(View view) {
            MediaViewPlayerView.this.onClickPlayButton();
        }
    }

    public class d implements Animation.AnimationListener {
        public d() {
        }

        public void onAnimationEnd(Animation animation) {
            MediaViewPlayerView.this.u.setVisibility(0);
            MediaViewPlayerView.this.p();
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }
    }

    public class e implements Runnable {
        public e() {
        }

        public void run() {
            try {
                MediaViewPlayerView.this.c();
                MediaViewPlayerView.this.f();
            } catch (Exception e) {
                o0.b("MediaViewPlayerView", e.getMessage());
            }
        }
    }

    public class f implements com.mbridge.msdk.foundation.same.image.c {
        public f() {
        }

        public void onFailedLoad(String str, String str2) {
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            if (MediaViewPlayerView.this.s != null && bitmap != null) {
                MediaViewPlayerView.this.s.setImageUrl(str);
                MediaViewPlayerView.this.s.setImageBitmap(bitmap);
            }
        }
    }

    public class g extends TimerTask {
        public g() {
        }

        public void run() {
            try {
                MediaViewPlayerView.this.gonePauseView();
            } catch (Throwable th) {
                o0.b("MediaViewPlayerView", th.getMessage(), th);
            }
        }
    }

    public static class h {
        private MediaViewPlayerView a;

        public h(MediaViewPlayerView mediaViewPlayerView) {
            this.a = mediaViewPlayerView;
        }

        public void a() {
            try {
                MediaViewPlayerView mediaViewPlayerView = this.a;
                if (mediaViewPlayerView != null && !mediaViewPlayerView.j) {
                    o0.c("MediaViewPlayerView", "play end and display endcardView");
                    this.a.m();
                }
            } catch (Exception e) {
                o0.b("MediaViewPlayerView", e.getMessage());
            }
        }
    }

    public class i implements TextureView.SurfaceTextureListener {
        private i() {
        }

        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            try {
                Surface unused = MediaViewPlayerView.this.q = new Surface(surfaceTexture);
                boolean unused2 = MediaViewPlayerView.this.g = true;
                boolean unused3 = MediaViewPlayerView.this.i = true;
                if (MediaViewPlayerView.this.d) {
                    if (MediaViewPlayerView.this.h) {
                        boolean unused4 = MediaViewPlayerView.this.c = false;
                        boolean unused5 = MediaViewPlayerView.this.h = false;
                    }
                    if (!MediaViewPlayerView.this.isComplete()) {
                        if (!MediaViewPlayerView.this.e) {
                            MediaViewPlayerView.this.startOrPlayVideo();
                            return;
                        }
                    }
                    MediaViewPlayerView.this.m();
                } else if (MediaViewPlayerView.this.f5766b) {
                    if (MediaViewPlayerView.this.hasPrepare()) {
                        if (MediaViewPlayerView.this.isComplete()) {
                            MediaViewPlayerView.this.m();
                            return;
                        }
                    }
                    MediaViewPlayerView.this.startOrPlayVideo();
                } else {
                    if (MediaViewPlayerView.this.hasPrepare()) {
                        if (!MediaViewPlayerView.this.isComplete()) {
                            MediaViewPlayerView.this.startOrPlayVideo();
                            return;
                        }
                    }
                    MediaViewPlayerView.this.m();
                }
            } catch (Exception e) {
                o0.b("MediaViewPlayerView", e.getMessage());
            }
        }

        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            try {
                if (MediaViewPlayerView.this.G != null && MediaViewPlayerView.this.G.isPlayIng()) {
                    MediaViewPlayerView.this.pause();
                }
                boolean unused = MediaViewPlayerView.this.c = true;
                boolean unused2 = MediaViewPlayerView.this.g = false;
            } catch (Throwable th) {
                o0.b("MediaViewPlayerView", th.getMessage());
            }
            return true;
        }

        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            o0.c("MediaViewPlayerView", "onSurfaceTextureSizeChanged ");
        }

        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        public /* synthetic */ i(MediaViewPlayerView mediaViewPlayerView, a aVar) {
            this();
        }
    }

    public MediaViewPlayerView(Context context) {
        super(context);
        g();
    }

    private String getPlayUrl() {
        String str;
        try {
            CampaignEx campaignEx = this.C;
            if (campaignEx == null) {
                return null;
            }
            try {
                if (this.F == null) {
                    if (campaignEx.getAdType() != 287) {
                        if (this.C.getAdType() != 94) {
                            str = this.C.getId() + this.C.getVideoUrlEncode() + this.C.getBidToken();
                            this.F = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.A, str);
                        }
                    }
                    str = this.C.getRequestId() + this.C.getId() + this.C.getVideoUrlEncode();
                    this.F = com.mbridge.msdk.videocommon.download.b.getInstance().a(this.A, str);
                }
            } catch (Exception e2) {
                o0.b("MediaViewPlayerView", e2.getMessage());
            }
            com.mbridge.msdk.videocommon.download.a aVar = this.F;
            if (aVar != null && aVar.j() == 5) {
                String k2 = this.F.k();
                if (new File(k2).exists()) {
                    return k2;
                }
            }
            String videoUrlEncode = this.C.getVideoUrlEncode();
            if (y0.b(videoUrlEncode)) {
                return videoUrlEncode;
            }
            return null;
        } catch (Exception e3) {
            o0.b("MediaViewPlayerView", e3.getMessage());
        }
    }

    public void closeSound() {
        this.k = false;
        try {
            if (this.G != null) {
                this.v.setImageResource(g0.a(getContext(), "mbridge_nativex_sound_close", "drawable"));
                this.G.closeSound();
            }
            MediaEvents mediaEvents = this.J;
            if (mediaEvents != null) {
                mediaEvents.volumeChange(0.0f);
            }
        } catch (IllegalArgumentException e2) {
            o0.a("OMSDK", e2.getMessage());
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    public boolean curIsFullScreen() {
        return this.d;
    }

    public Campaign getCampaign() {
        return this.C;
    }

    public boolean getIsActiviePause() {
        return this.e;
    }

    public void gonePauseView() {
        Handler handler = L;
        if (handler != null) {
            handler.post(new e());
        }
    }

    public boolean halfLoadingViewisVisible() {
        try {
            VideoNativePlayer videoNativePlayer = this.G;
            return videoNativePlayer != null && videoNativePlayer.loadingViewIsVisible();
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
            return false;
        }
    }

    public boolean hasPrepare() {
        try {
            VideoNativePlayer videoNativePlayer = this.G;
            if (videoNativePlayer != null) {
                return videoNativePlayer.hasPrepare();
            }
            return false;
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
            return false;
        }
    }

    public boolean initPlayerViewData(String str, CampaignEx campaignEx, boolean z2, VideoPlayerStatusListener videoPlayerStatusListener, com.mbridge.msdk.videocommon.download.a aVar, String str2) {
        try {
            if (TextUtils.isEmpty(str) || campaignEx == null) {
                return false;
            }
            this.B = str;
            this.f5766b = z2;
            this.C = campaignEx;
            this.F = aVar;
            this.A = str2;
            this.G.initParameter(campaignEx.getVideoUrlEncode(), true, this.j, this.s, videoPlayerStatusListener);
            h();
            this.a = true;
            return true;
        } catch (Exception e2) {
            o0.b("MediaViewPlayerView", e2.getMessage());
            this.a = false;
        }
    }

    public boolean isComplete() {
        try {
            VideoNativePlayer videoNativePlayer = this.G;
            if (videoNativePlayer != null) {
                return videoNativePlayer.isComplete();
            }
            return false;
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
            return false;
        }
    }

    public boolean isPlaying() {
        try {
            VideoNativePlayer videoNativePlayer = this.G;
            if (videoNativePlayer != null) {
                return videoNativePlayer.isPlaying();
            }
            return false;
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
            return false;
        }
    }

    public void onBufferingEnd() {
    }

    public void onBufferingStart(String str) {
    }

    public void onBufferingTimeOut(String str) {
    }

    public void onClickPlayButton() {
        com.mbridge.msdk.nativex.listener.a aVar;
        try {
            e();
            f();
            setIsComplete(false);
            if (this.f) {
                this.G.play();
            } else if (!hasPrepare() || this.c) {
                o0.c("MediaViewPlayerView", "点击播放 playVideo()");
                this.G.replaySameSource(getContext(), this.B, this.q);
            } else {
                o0.c("MediaViewPlayerView", "startOrPlayVideo() hasPrepare():" + hasPrepare() + " mIsNeedToRepeatPrepare:" + this.c);
                startOrPlayVideo();
            }
            if (this.e && (aVar = this.D) != null) {
                aVar.d();
            }
            this.e = false;
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage(), th);
        }
    }

    public void onClickPlayerView() {
        ImageView imageView;
        try {
            MyImageView myImageView = this.s;
            if ((myImageView != null && myImageView.getVisibility() == 0) || !isPlaying() || (imageView = this.u) == null) {
                return;
            }
            if (imageView.getVisibility() == 0) {
                gonePauseView();
                a();
                return;
            }
            AlphaAnimation alphaAnimation = this.z;
            if (alphaAnimation != null) {
                alphaAnimation.cancel();
            }
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
            this.z = alphaAnimation2;
            alphaAnimation2.setDuration(300);
            this.z.setInterpolator(new DecelerateInterpolator());
            this.z.setAnimationListener(new d());
            n();
            this.x.startAnimation(this.z);
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    public void onPlayCompleted() {
        if (this.D != null && !TextUtils.isEmpty(this.B)) {
            this.D.a(this.B);
        }
        h hVar = this.H;
        if (hVar != null) {
            hVar.a();
            return;
        }
        try {
            if (!this.j) {
                this.c = true;
                m();
            }
        } catch (Exception e2) {
            o0.b("MediaViewPlayerView", e2.getMessage());
        }
    }

    public void onPlayError(String str) {
        try {
            this.c = true;
            m();
            if (!this.K) {
                this.G.play(getContext(), this.B, this.q);
                this.K = true;
            }
        } catch (Exception e2) {
            o0.b("MediaViewPlayerView", e2.getMessage());
        }
    }

    public void onPlayProgress(int i2, int i3) {
        try {
            e();
            l();
            this.e = false;
            this.c = false;
            this.l = i2;
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage(), th);
        }
    }

    public void onPlayProgressMS(int i2, int i3) {
        a(i2, i3);
    }

    public void onPlaySetDataSourceError(String str) {
        try {
            this.c = true;
            b();
        } catch (Exception e2) {
            o0.b("MediaViewPlayerView", e2.getMessage());
        }
    }

    public void onPlayStarted(int i2) {
        if (this.D != null && !TextUtils.isEmpty(this.B)) {
            this.D.b(this.B);
        }
    }

    public void openSound() {
        this.k = true;
        try {
            if (this.G != null) {
                this.v.setImageResource(g0.a(getContext(), "mbridge_nativex_sound_open", "drawable"));
                this.G.openSound();
            }
            MediaEvents mediaEvents = this.J;
            if (mediaEvents != null) {
                mediaEvents.volumeChange(1.0f);
            }
        } catch (IllegalArgumentException e2) {
            o0.a("OMSDK", e2.getMessage());
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    public void pause() {
        try {
            VideoNativePlayer videoNativePlayer = this.G;
            if (videoNativePlayer != null) {
                videoNativePlayer.pause();
                this.f = true;
            }
            if (this.J != null) {
                o0.b("omsdk", "mediaviewplayerview pause");
                this.J.pause();
            }
            d();
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    public void playVideo() {
        MediaEvents mediaEvents;
        try {
            if (!this.a || this.G == null) {
                return;
            }
            if (!this.g) {
                m();
                return;
            }
            if ((!TextUtils.isEmpty(this.B) && this.B.startsWith("http")) || this.B.startsWith(TournamentShareDialogURIBuilder.scheme)) {
                this.B = getPlayUrl();
            }
            e();
            this.G.play(getContext(), this.B, this.q);
            if ((this.f || this.e) && (mediaEvents = this.J) != null) {
                this.f = false;
                mediaEvents.resume();
            }
            if (this.k) {
                this.G.openSound();
            } else {
                this.G.closeSound();
            }
            this.c = false;
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    public void registerView(AdSession adSession) {
        this.I = adSession;
        if (adSession != null) {
            adSession.registerAdView(this);
            LinearLayout linearLayout = this.p;
            FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
            adSession.addFriendlyObstruction(linearLayout, friendlyObstructionPurpose, (String) null);
            adSession.addFriendlyObstruction(this.r, friendlyObstructionPurpose, (String) null);
            MyImageView myImageView = this.s;
            FriendlyObstructionPurpose friendlyObstructionPurpose2 = FriendlyObstructionPurpose.VIDEO_CONTROLS;
            adSession.addFriendlyObstruction(myImageView, friendlyObstructionPurpose2, (String) null);
            adSession.addFriendlyObstruction(this.t, friendlyObstructionPurpose2, (String) null);
            adSession.addFriendlyObstruction(this.u, friendlyObstructionPurpose2, (String) null);
            adSession.addFriendlyObstruction(this.v, friendlyObstructionPurpose, (String) null);
        }
    }

    public void release() {
        try {
            VideoNativePlayer videoNativePlayer = this.G;
            if (videoNativePlayer != null) {
                videoNativePlayer.releasePlayer();
                this.G = null;
            }
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    public void setAllowLoopPlay(boolean z2) {
        this.j = z2;
    }

    public void setEnterFullScreen() {
        try {
            o0.c("MediaViewPlayerView", "setEnterFullScreen");
            this.d = true;
            this.h = true;
            this.v.setVisibility(0);
            d();
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage(), th);
        }
    }

    public void setExitFullScreen() {
        try {
            this.d = false;
            this.c = false;
            this.v.setVisibility(8);
            l();
            e();
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage(), th);
        }
    }

    public void setIsActivePause(boolean z2) {
        this.e = z2;
    }

    public void setIsComplete(boolean z2) {
        try {
            VideoNativePlayer videoNativePlayer = this.G;
            if (videoNativePlayer != null) {
                videoNativePlayer.setIsComplete(z2);
            }
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    public void setIsFrontDesk(boolean z2) {
        try {
            VideoNativePlayer videoNativePlayer = this.G;
            if (videoNativePlayer != null) {
                videoNativePlayer.setIsFrontDesk(z2);
            }
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    public void setMediaViewPlayListener(h hVar) {
        this.H = hVar;
    }

    public void setOnMediaViewPlayerViewListener(com.mbridge.msdk.nativex.listener.a aVar) {
        this.D = aVar;
    }

    public void setVideoEvents(MediaEvents mediaEvents) {
        this.J = mediaEvents;
    }

    public void showPlayView() {
        this.t.setVisibility(0);
    }

    public void showProgressView(boolean z2) {
        this.n = z2;
        ProgressBar progressBar = this.r;
        if (progressBar != null) {
            progressBar.setVisibility(z2 ? 0 : 4);
        }
    }

    public void showSoundIndicator(boolean z2) {
        this.m = z2;
        if (z2) {
            l();
        } else {
            d();
        }
    }

    public void startOrPlayVideo() {
        try {
            if (!this.g) {
                m();
            } else if (!hasPrepare()) {
                playVideo();
            } else {
                o();
            }
        } catch (Exception e2) {
            o0.b("MediaViewPlayerView", e2.getMessage());
        }
    }

    public void stop() {
        try {
            VideoNativePlayer videoNativePlayer = this.G;
            if (videoNativePlayer != null) {
                videoNativePlayer.stop();
            }
            d();
        } catch (Exception e2) {
            o0.b("MediaViewPlayerView", e2.getMessage());
        }
    }

    public void unregisterView() {
        AdSession adSession = this.I;
        if (adSession != null) {
            adSession.removeAllFriendlyObstructions();
        }
    }

    /* access modifiers changed from: private */
    public void f() {
        if (this.t.getVisibility() != 0) {
            this.x.setVisibility(8);
        }
    }

    private void g() {
        try {
            j();
            i();
        } catch (Exception e2) {
            o0.b("MediaViewPlayerView", e2.getMessage());
        }
    }

    private void h() {
        try {
            CampaignEx campaignEx = this.C;
            if (campaignEx != null) {
                String imageUrl = campaignEx.getImageUrl();
                if (y0.a(imageUrl) || getContext() == null) {
                    return;
                }
                if (com.mbridge.msdk.foundation.same.image.b.a(getContext()).c(imageUrl)) {
                    Bitmap b2 = com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).b(imageUrl);
                    MyImageView myImageView = this.s;
                    if (myImageView != null && b2 != null) {
                        myImageView.setImageUrl(imageUrl);
                        this.s.setImageBitmap(b2);
                        this.s.setVisibility(0);
                        return;
                    }
                    return;
                }
                com.mbridge.msdk.foundation.same.image.b.a(getContext()).a(imageUrl, new f());
            }
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    private void i() {
        VideoNativePlayer videoNativePlayer = new VideoNativePlayer();
        this.G = videoNativePlayer;
        videoNativePlayer.setSelfVideoFeedsPlayerListener(this);
    }

    private void j() {
        try {
            View inflate = LayoutInflater.from(getContext()).inflate(g0.a(getContext(), "mbridge_nativex_playerview", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
            if (inflate != null) {
                this.p = (LinearLayout) inflate.findViewById(g0.a(getContext(), "mbridge_ll_loading", "id"));
                TextureView textureView = (TextureView) inflate.findViewById(g0.a(getContext(), "mbridge_textureview", "id"));
                this.o = textureView;
                textureView.setKeepScreenOn(true);
                this.o.setSurfaceTextureListener(new i(this, (a) null));
                this.r = (ProgressBar) inflate.findViewById(g0.a(getContext(), "mbridge_progress", "id"));
                this.s = (MyImageView) inflate.findViewById(g0.a(getContext(), "mbridge_iv_playend_pic", "id"));
                this.t = (ImageView) inflate.findViewById(g0.a(getContext(), "mbridge_iv_play", "id"));
                this.u = (ImageView) inflate.findViewById(g0.a(getContext(), "mbridge_iv_pause", "id"));
                this.v = (ImageView) inflate.findViewById(g0.a(getContext(), "mbridge_iv_sound", "id"));
                this.x = inflate.findViewById(g0.a(getContext(), "mbridge_view_cover", "id"));
                ImageView imageView = (ImageView) inflate.findViewById(g0.a(getContext(), "mbridge_iv_sound_animation", "id"));
                this.w = imageView;
                AnimationDrawable animationDrawable = (AnimationDrawable) imageView.getDrawable();
                this.y = animationDrawable;
                animationDrawable.start();
                k();
                addView(inflate, -1, -1);
            }
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    private void k() {
        this.v.setOnClickListener(new a());
        this.u.setOnClickListener(new b());
        this.t.setOnClickListener(new c());
    }

    private void l() {
        ImageView imageView;
        if (!this.d && (imageView = this.w) != null && imageView.getVisibility() != 0 && this.m) {
            this.w.setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public void m() {
        try {
            this.s.setVisibility(0);
            this.t.setVisibility(0);
            n();
            c();
            this.r.setVisibility(8);
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void n() {
        this.x.setVisibility(0);
    }

    private void o() {
        MediaEvents mediaEvents;
        try {
            if (this.G != null) {
                e();
                if (this.i) {
                    this.G.start(this.q);
                    this.i = false;
                } else {
                    this.G.start();
                }
                if ((this.f || this.e) && (mediaEvents = this.J) != null) {
                    this.f = false;
                    mediaEvents.resume();
                }
            }
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage(), th);
        }
    }

    /* access modifiers changed from: private */
    public void p() {
        a();
        this.E = new Timer();
        this.E.schedule(new g(), 2000);
    }

    private void b() {
        try {
            if (!URLUtil.isNetworkUrl(this.B)) {
                String videoUrlEncode = this.C.getVideoUrlEncode();
                if (y0.b(videoUrlEncode)) {
                    this.B = videoUrlEncode;
                }
            }
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void c() {
        this.u.setVisibility(8);
    }

    private void d() {
        if (this.w.getVisibility() == 0) {
            this.w.setVisibility(8);
        }
    }

    private void e() {
        try {
            this.s.setVisibility(8);
            this.t.setVisibility(8);
            f();
            showProgressView(this.n);
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    private void a(int i2, int i3) {
        try {
            ProgressBar progressBar = this.r;
            if (progressBar != null && progressBar.getVisibility() == 0) {
                if (i3 > 0) {
                    this.r.setMax(i3);
                }
                if (i2 >= 0) {
                    this.r.setProgress(i2 + 1);
                }
            }
        } catch (Throwable th) {
            o0.b("MediaViewPlayerView", th.getMessage());
        }
    }

    private void a() {
        try {
            Handler handler = L;
            if (handler != null) {
                handler.removeCallbacksAndMessages((Object) null);
            }
            Timer timer = this.E;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e2) {
            o0.b("MediaViewPlayerView", e2.getMessage());
        }
    }

    public MediaViewPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        g();
    }
}
