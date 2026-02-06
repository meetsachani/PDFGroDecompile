package com.applovin.impl.sdk.nativeAd;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.a7;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.adview.AppLovinVideoView;
import com.applovin.impl.b7;
import com.applovin.impl.g7;
import com.applovin.impl.h7;
import com.applovin.impl.k0;
import com.applovin.impl.l4;
import com.applovin.impl.l7;
import com.applovin.impl.m7;
import com.applovin.impl.n7;
import com.applovin.impl.p7;
import com.applovin.impl.r7;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.w0;
import com.applovin.impl.x6;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class AppLovinVastMediaView extends AppLovinMediaView implements AppLovinCommunicatorSubscriber {
    private static final String COUNTDOWN_IDENTIFIER_PROGRESS_TRACKING = "PROGRESS_TRACKING";
    private static final long FADE_ANIMATION_DURATION_MILLIS = 250;
    private static final String TAG = "AppLovinVastMediaView";
    private final AtomicBoolean automaticPauseHandled = new AtomicBoolean();
    /* access modifiers changed from: private */
    public final AtomicBoolean automaticResumeHandled = new AtomicBoolean();
    private final Handler countdownHandler;
    /* access modifiers changed from: private */
    public final w0 countdownManager;
    private ImageView industryIconImageView;
    private final AtomicBoolean initialOnAttachedToWindowHandled = new AtomicBoolean();
    /* access modifiers changed from: private */
    public boolean isVideoMuted = true;
    /* access modifiers changed from: private */
    public boolean isVideoPausedByUser;
    private final boolean isVideoStream;
    /* access modifiers changed from: private */
    public boolean isViewAttached;
    private int lastVideoPositionFromPauseMillis = -1;
    /* access modifiers changed from: private */
    public final com.applovin.impl.b lifecycleCallbacksAdapter;
    private final AtomicBoolean mediaErrorHandled = new AtomicBoolean();
    /* access modifiers changed from: private */
    public MediaPlayer mediaPlayer;
    /* access modifiers changed from: private */
    public ImageView muteButtonImageView;
    /* access modifiers changed from: private */
    public ImageView playPauseButtonImageView;
    /* access modifiers changed from: private */
    public FrameLayout replayIconContainer;
    private int savedVideoPercentViewed;
    private long startTimeMillis;
    /* access modifiers changed from: private */
    public final b7 vastAd;
    /* access modifiers changed from: private */
    public long videoDurationMillis;
    private final AtomicBoolean videoEndListenerNotified = new AtomicBoolean();
    /* access modifiers changed from: private */
    public final Set<l7> videoProgressTrackers;
    /* access modifiers changed from: private */
    public final e videoUiEventHandler;
    /* access modifiers changed from: private */
    public final AppLovinVideoView videoView;
    /* access modifiers changed from: private */
    public boolean videoWasCompleted;
    private LinearLayout videoWidgetLinearLayout;
    /* access modifiers changed from: private */
    public Activity viewActivity;

    public class a extends com.applovin.impl.b {
        public a() {
        }

        public void onActivityPaused(Activity activity) {
            if (activity.equals(AppLovinVastMediaView.this.viewActivity)) {
                AppLovinVastMediaView.this.maybeHandlePause();
            }
        }

        public void onActivityResumed(Activity activity) {
            if (activity.equals(AppLovinVastMediaView.this.viewActivity) && !AppLovinVastMediaView.this.isVideoPausedByUser) {
                AppLovinVastMediaView.this.maybeHandleResume();
            }
        }
    }

    public class b implements w0.b {
        public b() {
        }

        public void a() {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(AppLovinVastMediaView.this.videoDurationMillis - ((long) (AppLovinVastMediaView.this.videoView.getDuration() - AppLovinVastMediaView.this.videoView.getCurrentPosition())));
            int access$900 = AppLovinVastMediaView.this.getVideoPercentViewed();
            HashSet hashSet = new HashSet();
            Iterator it2 = new HashSet(AppLovinVastMediaView.this.videoProgressTrackers).iterator();
            while (it2.hasNext()) {
                l7 l7Var = (l7) it2.next();
                if (l7Var.a(seconds, access$900)) {
                    hashSet.add(l7Var);
                    AppLovinVastMediaView.this.videoProgressTrackers.remove(l7Var);
                }
            }
            AppLovinVastMediaView.this.maybeFireTrackers((Set<l7>) hashSet);
            if (access$900 >= 25 && access$900 < 50) {
                AppLovinVastMediaView.this.vastAd.getAdEventTracker().x();
            } else if (access$900 >= 50 && access$900 < 75) {
                AppLovinVastMediaView.this.vastAd.getAdEventTracker().y();
            } else if (access$900 >= 75) {
                AppLovinVastMediaView.this.vastAd.getAdEventTracker().C();
            }
        }

        public boolean b() {
            return !AppLovinVastMediaView.this.videoWasCompleted;
        }
    }

    public class c implements View.OnClickListener {
        private c() {
        }

        public void onClick(View view) {
            Uri c;
            h7 t1 = AppLovinVastMediaView.this.vastAd.t1();
            if (t1 != null && (c = t1.c()) != null) {
                o oVar = AppLovinVastMediaView.this.logger;
                if (o.a()) {
                    o oVar2 = AppLovinVastMediaView.this.logger;
                    oVar2.a(AppLovinVastMediaView.TAG, "Industry icon clicked, opening URL: " + c);
                }
                AppLovinVastMediaView.this.maybeFireTrackers(b7.d.INDUSTRY_ICON_CLICK);
                x6.a(c, view.getContext(), AppLovinVastMediaView.this.sdk);
            }
        }

        public /* synthetic */ c(AppLovinVastMediaView appLovinVastMediaView, a aVar) {
            this();
        }
    }

    public class d implements AppLovinTouchToClickListener.OnClickListener {
        private final AppLovinNativeAdImpl a;

        public d(AppLovinNativeAdImpl appLovinNativeAdImpl) {
            this.a = appLovinNativeAdImpl;
        }

        public void onClick(View view, MotionEvent motionEvent) {
            Uri n0;
            AppLovinVastMediaView.this.maybeFireTrackers(b7.d.VIDEO_CLICK);
            AppLovinVastMediaView.this.vastAd.getAdEventTracker().v();
            if (AppLovinVastMediaView.this.vastAd.P0() && (n0 = AppLovinVastMediaView.this.vastAd.n0()) != null) {
                o oVar = AppLovinVastMediaView.this.logger;
                if (o.a()) {
                    AppLovinVastMediaView.this.logger.a(AppLovinVastMediaView.TAG, "Clicking through video");
                }
                AppLovinVastMediaView.this.sdk.k().maybeSubmitPersistentPostbacks(AppLovinVastMediaView.this.vastAd.b(motionEvent, false));
                this.a.handleNativeAdClick(n0, (Uri) null, motionEvent, (!((Boolean) AppLovinVastMediaView.this.sdk.a(l4.x)).booleanValue() || AppLovinVastMediaView.this.viewActivity == null) ? AppLovinVastMediaView.this.getContext() : AppLovinVastMediaView.this.viewActivity);
            }
        }
    }

    public class e implements MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnCompletionListener {
        private e() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a() {
            AppLovinVastMediaView.this.videoView.seekTo(0);
        }

        public void onCompletion(MediaPlayer mediaPlayer) {
            o oVar = AppLovinVastMediaView.this.logger;
            if (o.a()) {
                AppLovinVastMediaView.this.logger.a(AppLovinVastMediaView.TAG, "Video completed");
            }
            boolean unused = AppLovinVastMediaView.this.videoWasCompleted = true;
            AppLovinVastMediaView.this.finishVideo();
            if (AppLovinVastMediaView.this.replayIconContainer != null) {
                r7.a((View) AppLovinVastMediaView.this.replayIconContainer, (long) AppLovinVastMediaView.FADE_ANIMATION_DURATION_MILLIS, (Runnable) new HISPj7KHQ7(this, 0));
            } else {
                AppLovinVastMediaView.this.showMediaImageView();
            }
        }

        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            AppLovinVastMediaView.this.handleMediaError(C5436HISPj7KHQ7.BsUTWEAMAI(i, i2, "Video view error (", ",", ")"));
            return true;
        }

        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            if (i != 3) {
                return false;
            }
            AppLovinVastMediaView.this.countdownManager.b();
            if (AppLovinVastMediaView.this.isViewAttached) {
                return false;
            }
            AppLovinVastMediaView.this.pauseVideo();
            return false;
        }

        public void onPrepared(MediaPlayer mediaPlayer) {
            MediaPlayer unused = AppLovinVastMediaView.this.mediaPlayer = mediaPlayer;
            AppLovinVastMediaView.this.mediaPlayer.setOnInfoListener(AppLovinVastMediaView.this.videoUiEventHandler);
            AppLovinVastMediaView.this.mediaPlayer.setOnErrorListener(AppLovinVastMediaView.this.videoUiEventHandler);
            MediaPlayer access$1400 = AppLovinVastMediaView.this.mediaPlayer;
            float f = AppLovinVastMediaView.this.isVideoMuted ^ true ? 1.0f : 0.0f;
            access$1400.setVolume(f, f);
            AppLovinVastMediaView appLovinVastMediaView = AppLovinVastMediaView.this;
            long unused2 = appLovinVastMediaView.videoDurationMillis = (long) appLovinVastMediaView.mediaPlayer.getDuration();
            AppLovinVastMediaView.this.vastAd.getAdEventTracker().b((float) TimeUnit.MILLISECONDS.toSeconds(AppLovinVastMediaView.this.videoDurationMillis), a7.e(AppLovinVastMediaView.this.sdk));
            o oVar = AppLovinVastMediaView.this.logger;
            if (o.a()) {
                o oVar2 = AppLovinVastMediaView.this.logger;
                oVar2.a(AppLovinVastMediaView.TAG, "MediaPlayer prepared: " + AppLovinVastMediaView.this.mediaPlayer);
            }
            if (AppLovinVastMediaView.this.isViewAttached) {
                AppLovinVastMediaView.this.videoView.start();
            }
        }

        public /* synthetic */ e(AppLovinVastMediaView appLovinVastMediaView, a aVar) {
            this();
        }
    }

    public class f implements View.OnClickListener {
        private f() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a() {
            boolean unused = AppLovinVastMediaView.this.videoWasCompleted = false;
            AppLovinVastMediaView.this.automaticResumeHandled.set(false);
            AppLovinVastMediaView.this.sdk.e().a(AppLovinVastMediaView.this.lifecycleCallbacksAdapter);
            AppLovinVastMediaView.this.maybeHandleResume();
        }

        public void onClick(View view) {
            if (view == AppLovinVastMediaView.this.playPauseButtonImageView) {
                if (AppLovinVastMediaView.this.videoView.isPlaying()) {
                    boolean unused = AppLovinVastMediaView.this.isVideoPausedByUser = true;
                    AppLovinVastMediaView.this.maybeHandlePause();
                    return;
                }
                boolean unused2 = AppLovinVastMediaView.this.isVideoPausedByUser = false;
                AppLovinVastMediaView.this.maybeHandleResume();
            } else if (view == AppLovinVastMediaView.this.muteButtonImageView) {
                if (AppLovinVastMediaView.this.mediaPlayer != null) {
                    try {
                        AppLovinVastMediaView appLovinVastMediaView = AppLovinVastMediaView.this;
                        boolean unused3 = appLovinVastMediaView.isVideoMuted = !appLovinVastMediaView.isVideoMuted;
                        MediaPlayer access$1400 = AppLovinVastMediaView.this.mediaPlayer;
                        float f = AppLovinVastMediaView.this.isVideoMuted ^ true ? 1.0f : 0.0f;
                        access$1400.setVolume(f, f);
                        AppLovinVastMediaView appLovinVastMediaView2 = AppLovinVastMediaView.this;
                        boolean unused4 = appLovinVastMediaView2.populateMuteImage(appLovinVastMediaView2.isVideoMuted);
                    } catch (Throwable unused5) {
                    }
                }
            } else if (view == AppLovinVastMediaView.this.replayIconContainer) {
                r7.b(AppLovinVastMediaView.this.replayIconContainer, AppLovinVastMediaView.FADE_ANIMATION_DURATION_MILLIS, new HISPj7KHQ7(this, 1));
            }
        }

        public /* synthetic */ f(AppLovinVastMediaView appLovinVastMediaView, a aVar) {
            this();
        }
    }

    public AppLovinVastMediaView(AppLovinNativeAdImpl appLovinNativeAdImpl, k kVar, Context context) {
        super(appLovinNativeAdImpl, kVar, context);
        e eVar = new e(this, (a) null);
        this.videoUiEventHandler = eVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.countdownHandler = handler;
        this.countdownManager = new w0(handler, this.sdk);
        HashSet hashSet = new HashSet();
        this.videoProgressTrackers = hashSet;
        this.lifecycleCallbacksAdapter = new a();
        b7 vastAd2 = appLovinNativeAdImpl.getVastAd();
        this.vastAd = vastAd2;
        boolean Q0 = vastAd2.Q0();
        this.isVideoStream = Q0;
        if (Q0) {
            AppLovinCommunicator.getInstance(context).subscribe((AppLovinCommunicatorSubscriber) this, "video_caching_failed");
        }
        if (vastAd2.z1()) {
            this.industryIconImageView = h7.a(vastAd2.t1().e(), context, kVar);
            int dpToPx = AppLovinSdkUtils.dpToPx(context, ((Integer) kVar.a(l4.x4)).intValue());
            this.industryIconImageView.setLayoutParams(new FrameLayout.LayoutParams(dpToPx, dpToPx, ((Integer) kVar.a(l4.z4)).intValue()));
            this.industryIconImageView.setOnClickListener(new c(this, (a) null));
            addView(this.industryIconImageView);
        }
        if (((Boolean) kVar.a(l4.E4)).booleanValue()) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.videoWidgetLinearLayout = linearLayout;
            int i = 0;
            linearLayout.setOrientation(0);
            this.videoWidgetLinearLayout.setBackgroundResource(R.drawable.applovin_rounded_black_background);
            this.videoWidgetLinearLayout.setAlpha(((Float) kVar.a(l4.D4)).floatValue());
            ImageView imageView = new ImageView(context);
            this.playPauseButtonImageView = imageView;
            imageView.setClickable(true);
            f fVar = new f(this, (a) null);
            this.playPauseButtonImageView.setOnClickListener(fVar);
            int dpToPx2 = AppLovinSdkUtils.dpToPx(context, ((Integer) kVar.a(l4.B4)).intValue());
            this.playPauseButtonImageView.setLayoutParams(new FrameLayout.LayoutParams(dpToPx2, dpToPx2));
            populatePlayPauseImage(false);
            this.videoWidgetLinearLayout.addView(this.playPauseButtonImageView);
            this.muteButtonImageView = new ImageView(context);
            if (populateMuteImage(this.isVideoMuted)) {
                i = AppLovinSdkUtils.dpToPx(context, ((Integer) kVar.a(l4.A4)).intValue());
                this.muteButtonImageView.setClickable(true);
                this.muteButtonImageView.setOnClickListener(fVar);
                this.muteButtonImageView.setLayoutParams(new FrameLayout.LayoutParams(i, i));
                this.videoWidgetLinearLayout.addView(this.muteButtonImageView);
            }
            int dpToPx3 = AppLovinSdkUtils.dpToPx(context, ((Integer) kVar.a(l4.C4)).intValue());
            this.videoWidgetLinearLayout.setPadding(dpToPx3, dpToPx3, dpToPx3, dpToPx3);
            int i2 = dpToPx3 * 2;
            this.videoWidgetLinearLayout.setLayoutParams(new FrameLayout.LayoutParams(dpToPx2 + i + i2, Math.max(dpToPx2, i) + i2, 8388691));
            addView(this.videoWidgetLinearLayout);
        }
        if (((Boolean) kVar.a(l4.F4)).booleanValue()) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.replayIconContainer = frameLayout;
            frameLayout.setBackgroundColor(-16777216);
            this.replayIconContainer.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.replayIconContainer.setVisibility(4);
            this.replayIconContainer.setOnClickListener(new f(this, (a) null));
            ImageView imageView2 = new ImageView(getContext());
            int dpToPx4 = AppLovinSdkUtils.dpToPx(context, ((Integer) kVar.a(l4.G4)).intValue());
            imageView2.setLayoutParams(new FrameLayout.LayoutParams(dpToPx4, dpToPx4, 17));
            imageView2.setImageResource(R.drawable.applovin_ic_replay_icon);
            imageView2.setAdjustViewBounds(true);
            imageView2.setMaxHeight(this.replayIconContainer.getHeight());
            imageView2.setMaxWidth(this.replayIconContainer.getWidth());
            this.replayIconContainer.addView(imageView2);
            addView(this.replayIconContainer);
        }
        AppLovinVideoView appLovinVideoView = new AppLovinVideoView(getContext());
        this.videoView = appLovinVideoView;
        appLovinVideoView.setOnPreparedListener(eVar);
        appLovinVideoView.setOnCompletionListener(eVar);
        appLovinVideoView.setOnErrorListener(eVar);
        appLovinVideoView.setOnTouchListener(new AppLovinTouchToClickListener(kVar, l4.j0, getContext(), new d(appLovinNativeAdImpl)));
        addView(appLovinVideoView);
        bringChildToFront(this.industryIconImageView);
        bringChildToFront(this.videoWidgetLinearLayout);
        prepareMediaPlayer();
        appLovinNativeAdImpl.setVideoView(appLovinVideoView);
        hashSet.addAll(vastAd2.a(b7.d.VIDEO, m7.a));
    }

    private void checkCachedAdResourcesImmediately(boolean z) {
        if (!a7.a(z, (com.applovin.impl.sdk.ad.b) this.vastAd, this.sdk, getContext()).isEmpty()) {
            handleUnavailableCachedResources();
        }
    }

    /* access modifiers changed from: private */
    public void finishVideo() {
        maybeFireTrackers(b7.d.VIDEO, "close");
        maybeHandlePause();
        this.sdk.e().b(this.lifecycleCallbacksAdapter);
        if (this.videoWasCompleted) {
            maybeFireRemainingCompletionTrackers();
            this.vastAd.getAdEventTracker().w();
        }
        if (this.videoEndListenerNotified.compareAndSet(false, true)) {
            this.sdk.k().trackVideoEnd(this.vastAd, TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime() - this.startTimeMillis), getVideoPercentViewed(), this.isVideoStream);
        }
    }

    /* access modifiers changed from: private */
    public int getVideoPercentViewed() {
        int currentPosition = this.videoView.getCurrentPosition();
        if (this.videoWasCompleted) {
            return 100;
        }
        return currentPosition > 0 ? (int) ((((float) currentPosition) / ((float) this.videoDurationMillis)) * 100.0f) : this.savedVideoPercentViewed;
    }

    /* access modifiers changed from: private */
    public void handleMediaError(String str) {
        if (o.a()) {
            this.logger.b(TAG, str);
        }
        maybeFireTrackers(b7.d.ERROR, g7.MEDIA_FILE_ERROR);
        this.vastAd.getAdEventTracker().b(str);
        if (this.mediaErrorHandled.compareAndSet(false, true)) {
            this.sdk.E().a("handleVastVideoError", str, (com.applovin.impl.sdk.ad.b) this.vastAd);
            finishVideo();
            showMediaImageView();
        }
    }

    private void handleUnavailableCachedResources() {
        if (o.a()) {
            this.logger.b(TAG, "Video failed due to unavailable resources");
        }
        finishVideo();
        showMediaImageView();
    }

    private void maybeFireRemainingCompletionTrackers() {
        if (getVideoPercentViewed() >= this.vastAd.q0() && !this.videoProgressTrackers.isEmpty()) {
            if (o.a()) {
                o oVar = this.logger;
                oVar.k(TAG, "Firing " + this.videoProgressTrackers.size() + " un-fired video progress trackers when video was completed.");
            }
            maybeFireTrackers(this.videoProgressTrackers);
        }
    }

    /* access modifiers changed from: private */
    public void maybeFireTrackers(Set<l7> set) {
        maybeFireTrackers(set, g7.UNSPECIFIED);
    }

    private void maybeHandleOnAttachedToWindow() {
        if (this.initialOnAttachedToWindowHandled.compareAndSet(false, true)) {
            if (this.industryIconImageView != null && this.vastAd.z1()) {
                maybeFireTrackers(b7.d.INDUSTRY_ICON_IMPRESSION);
                this.industryIconImageView.setVisibility(0);
            }
            this.startTimeMillis = SystemClock.elapsedRealtime();
            maybeFireTrackers(b7.d.IMPRESSION);
            maybeFireTrackers(b7.d.VIDEO, "creativeView");
            this.vastAd.getAdEventTracker().g();
            this.vastAd.setHasShown(true);
            this.sdk.k().trackImpression(this.vastAd);
            this.viewActivity = com.applovin.impl.d.a(r7.b((View) this));
            this.sdk.e().a(this.lifecycleCallbacksAdapter);
            this.videoView.start();
            this.countdownManager.a(COUNTDOWN_IDENTIFIER_PROGRESS_TRACKING, TimeUnit.SECONDS.toMillis(1), new b());
        }
    }

    /* access modifiers changed from: private */
    public void maybeHandlePause() {
        if (this.automaticPauseHandled.compareAndSet(false, true)) {
            maybeFireTrackers(b7.d.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
            this.vastAd.getAdEventTracker().z();
            pauseVideo();
            populatePlayPauseImage(true);
            this.automaticResumeHandled.set(false);
        }
    }

    /* access modifiers changed from: private */
    public void maybeHandleResume() {
        if (this.automaticResumeHandled.compareAndSet(false, true)) {
            maybeFireTrackers(b7.d.VIDEO, CampaignEx.JSON_NATIVE_VIDEO_RESUME);
            this.vastAd.getAdEventTracker().A();
            if (this.lastVideoPositionFromPauseMillis >= 0) {
                if (o.a()) {
                    o oVar = this.logger;
                    oVar.a(TAG, "Resuming video at position " + this.lastVideoPositionFromPauseMillis);
                }
                this.videoView.start();
                this.countdownManager.b();
                this.lastVideoPositionFromPauseMillis = -1;
            } else if (o.a()) {
                this.logger.a(TAG, "Invalid last video position");
            }
            populatePlayPauseImage(false);
            this.automaticPauseHandled.set(false);
        }
    }

    /* access modifiers changed from: private */
    public void pauseVideo() {
        if (o.a()) {
            this.logger.a(TAG, "Pausing video");
        }
        this.savedVideoPercentViewed = getVideoPercentViewed();
        this.lastVideoPositionFromPauseMillis = this.videoView.getCurrentPosition();
        this.videoView.pause();
        this.countdownManager.c();
        if (o.a()) {
            o oVar = this.logger;
            oVar.a(TAG, "Paused video at position " + this.lastVideoPositionFromPauseMillis + " ms");
        }
    }

    /* access modifiers changed from: private */
    public boolean populateMuteImage(boolean z) {
        if (this.muteButtonImageView == null) {
            return false;
        }
        if (k0.d()) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) getContext().getDrawable(z ? R.drawable.applovin_ic_unmute_to_mute : R.drawable.applovin_ic_mute_to_unmute);
            if (animatedVectorDrawable != null) {
                this.muteButtonImageView.setImageDrawable(animatedVectorDrawable);
                animatedVectorDrawable.start();
                return true;
            }
        }
        Uri Q = z ? this.vastAd.Q() : this.vastAd.j0();
        if (Q == null) {
            return false;
        }
        ImageViewUtils.setImageUri(this.muteButtonImageView, Q, this.sdk);
        return true;
    }

    private void populatePlayPauseImage(boolean z) {
        ImageView imageView = this.playPauseButtonImageView;
        if (imageView != null) {
            imageView.setImageResource(z ? R.drawable.applovin_ic_play_icon : R.drawable.applovin_ic_pause_icon);
        }
    }

    private void prepareMediaPlayer() {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        checkCachedAdResourcesImmediately(!this.isVideoStream);
        this.videoView.setVideoURI(this.vastAd.w0());
        StrictMode.setThreadPolicy(allowThreadDiskReads);
    }

    /* access modifiers changed from: private */
    public void showMediaImageView() {
        if (this.imageView.getDrawable() != null) {
            this.imageView.setVisibility(0);
            this.videoView.setVisibility(8);
            LinearLayout linearLayout = this.videoWidgetLinearLayout;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            ImageView imageView = this.industryIconImageView;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
    }

    public void destroy() {
        finishVideo();
        ImageView imageView = this.industryIconImageView;
        if (imageView != null) {
            imageView.setOnClickListener((View.OnClickListener) null);
        }
        ImageView imageView2 = this.playPauseButtonImageView;
        if (imageView2 != null) {
            imageView2.setOnClickListener((View.OnClickListener) null);
        }
        ImageView imageView3 = this.muteButtonImageView;
        if (imageView3 != null) {
            imageView3.setOnClickListener((View.OnClickListener) null);
        }
        FrameLayout frameLayout = this.replayIconContainer;
        if (frameLayout != null) {
            frameLayout.setOnClickListener((View.OnClickListener) null);
        }
        AppLovinVideoView appLovinVideoView = this.videoView;
        if (appLovinVideoView != null) {
            appLovinVideoView.pause();
            this.videoView.stopPlayback();
        }
        this.videoView.setOnTouchListener((View.OnTouchListener) null);
        this.viewActivity = null;
        MediaPlayer mediaPlayer2 = this.mediaPlayer;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
        this.vastAd.getAdEventTracker().f();
        this.countdownManager.a();
        this.countdownHandler.removeCallbacksAndMessages((Object) null);
        if (this.isVideoStream) {
            AppLovinCommunicator.getInstance(getContext()).unsubscribe((AppLovinCommunicatorSubscriber) this, "video_caching_failed");
        }
        super.destroy();
    }

    public String getCommunicatorId() {
        return TAG;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isViewAttached = true;
        maybeHandleOnAttachedToWindow();
        if (!this.isVideoPausedByUser) {
            maybeHandleResume();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isViewAttached = false;
        maybeHandlePause();
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("video_caching_failed".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle messageData = appLovinCommunicatorMessage.getMessageData();
            if (messageData.getLong("ad_id") == this.vastAd.getAdIdNumber() && this.isVideoStream) {
                int i = messageData.getInt("load_response_code");
                String string = messageData.getString("load_exception_message");
                if ((string != null || i < 200 || i >= 300) && !this.videoWasCompleted && !this.videoView.isPlaying()) {
                    handleMediaError("Video cache error during stream. ResponseCode=" + i + ", exception=" + string);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void maybeFireTrackers(b7.d dVar) {
        maybeFireTrackers(dVar, g7.UNSPECIFIED);
    }

    private void maybeFireTrackers(b7.d dVar, String str) {
        maybeFireTrackers(dVar, str, g7.UNSPECIFIED);
    }

    private void maybeFireTrackers(b7.d dVar, g7 g7Var) {
        maybeFireTrackers(dVar, "", g7Var);
    }

    private void maybeFireTrackers(b7.d dVar, String str, g7 g7Var) {
        maybeFireTrackers((Set<l7>) this.vastAd.a(dVar, str), g7Var);
    }

    private void maybeFireTrackers(Set<l7> set, g7 g7Var) {
        if (set != null && !set.isEmpty()) {
            long seconds = TimeUnit.MILLISECONDS.toSeconds((long) this.videoView.getCurrentPosition());
            p7 y1 = this.vastAd.y1();
            Uri d2 = y1 != null ? y1.d() : null;
            if (o.a()) {
                o oVar = this.logger;
                oVar.a(TAG, "Firing " + set.size() + " tracker(s): " + set);
            }
            n7.a((Set) set, seconds, d2, g7Var, this.sdk);
        }
    }
}
