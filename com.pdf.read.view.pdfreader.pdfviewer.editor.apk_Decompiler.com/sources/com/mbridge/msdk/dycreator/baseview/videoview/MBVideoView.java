package com.mbridge.msdk.dycreator.baseview.videoview;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.dycreator.baseview.videoview.listener.VideoViewEventListener;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayerFactory;
import com.mbridge.msdk.playercommon.exoplayer2.LoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.PlaybackParameters;
import com.mbridge.msdk.playercommon.exoplayer2.Player;
import com.mbridge.msdk.playercommon.exoplayer2.RenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.ConcatenatingMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.DefaultTrackSelector;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectionArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelector;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DefaultDataSourceFactory;

public class MBVideoView extends FrameLayout implements Player.EventListener {
    private final String a = "MBVideoView";

    /* renamed from: b  reason: collision with root package name */
    private final int f5485b = 1000;
    /* access modifiers changed from: private */
    public ExoPlayer c;
    private final long d = 5000;
    private String[] e;
    /* access modifiers changed from: private */
    public VideoViewEventListener f;
    private final SurfaceHolder.Callback g = new SurfaceHolder.Callback() {
        public void surfaceChanged(@NonNull SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        public void surfaceCreated(@NonNull SurfaceHolder surfaceHolder) {
            try {
                Player.VideoComponent videoComponent = MBVideoView.this.c.getVideoComponent();
                if (videoComponent != null) {
                    videoComponent.setVideoSurfaceHolder(surfaceHolder);
                }
            } catch (Throwable th) {
                o0.b("MBVideoView", th.getMessage());
            }
        }

        public void surfaceDestroyed(@NonNull SurfaceHolder surfaceHolder) {
        }
    };
    private final Runnable h = new Runnable() {
        public void run() {
            if (MBVideoView.this.f != null) {
                MBVideoView.this.f.onBufferingFail("Buffering fail.");
            }
        }
    };
    private final Runnable i = new Runnable() {
        public void run() {
            try {
                if (MBVideoView.this.c != null && MBVideoView.this.isPlaying()) {
                    long currentPosition = MBVideoView.this.c.getCurrentPosition();
                    long duration = MBVideoView.this.c.getDuration();
                    int round = Math.round(((float) currentPosition) / 1000.0f);
                    int round2 = Math.round(((float) duration) / 1000.0f);
                    o0.c("MBVideoView", "currentPosition:" + round + " duration:" + duration);
                    if (MBVideoView.this.f != null) {
                        MBVideoView.this.f.onPlayProgress(round, round2);
                    }
                    MBVideoView.this.getHandler().postDelayed(this, 1000);
                }
            } catch (Exception e) {
                o0.b("MBVideoView", e.getMessage());
            }
        }
    };

    /* renamed from: com.mbridge.msdk.dycreator.baseview.videoview.MBVideoView$1  reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ MBVideoView a;

        public void run() {
            if (this.a.f != null) {
                this.a.f.onBufferingFail("Buffering timeout");
            }
        }
    }

    public MBVideoView(@NonNull Context context) {
        super(context);
    }

    public boolean isPlaying() {
        ExoPlayer exoPlayer = this.c;
        return exoPlayer != null && exoPlayer.getPlaybackState() == 3 && this.c.getPlayWhenReady();
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void onLoadingChanged(boolean z) {
    }

    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        o0.b("MBVideoView", "onPlaybackParametersChanged : " + playbackParameters.speed);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onPlayerError(com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L_0x0016
            int r0 = r4.type
            if (r0 == 0) goto L_0x0013
            r1 = 1
            if (r0 == r1) goto L_0x0010
            r1 = 2
            if (r0 == r1) goto L_0x000d
            goto L_0x0016
        L_0x000d:
            java.lang.String r0 = "Play error, because have a UnexpectedException."
            goto L_0x0018
        L_0x0010:
            java.lang.String r0 = "Play error, because have a RendererException."
            goto L_0x0018
        L_0x0013:
            java.lang.String r0 = "Play error, because have a SourceException."
            goto L_0x0018
        L_0x0016:
            java.lang.String r0 = "Play error and ExoPlayer have not message."
        L_0x0018:
            java.lang.Throwable r1 = r4.getCause()
            if (r1 == 0) goto L_0x0034
            java.lang.Throwable r1 = r4.getCause()
            java.lang.String r1 = r1.getMessage()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0034
            java.lang.Throwable r0 = r4.getCause()
            java.lang.String r0 = r0.getMessage()
        L_0x0034:
            java.lang.String r1 = "onPlayerError : "
            java.lang.String r2 = "MBVideoView"
            oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooOOo(r1, r0, r2)
            com.mbridge.msdk.dycreator.baseview.videoview.listener.VideoViewEventListener r1 = r3.f
            if (r1 == 0) goto L_0x0044
            int r4 = r4.type
            r1.onPlayerError(r4, r0)
        L_0x0044:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.dycreator.baseview.videoview.MBVideoView.onPlayerError(com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException):void");
    }

    public void onPlayerStateChanged(boolean z, int i2) {
        o0.b("MBVideoView", "onPlaybackStateChanged : " + i2);
        if (i2 == 1) {
            o0.b("MBVideoView", "onPlaybackStateChanged : IDLE");
        } else if (i2 == 2) {
            o0.b("MBVideoView", "onPlaybackStateChanged : Buffering");
        } else if (i2 == 3) {
            o0.b("MBVideoView", "onPlaybackStateChanged : READY");
        } else if (i2 == 4) {
            o0.b("MBVideoView", "onPlaybackStateChanged : Ended : PLAY ENDED");
        }
    }

    public void onPositionDiscontinuity(int i2) {
        this.c.getCurrentWindowIndex();
    }

    public void onRepeatModeChanged(int i2) {
    }

    public void onSeekProcessed() {
    }

    public void onShuffleModeEnabledChanged(boolean z) {
    }

    public void onTimelineChanged(Timeline timeline, @Nullable Object obj, int i2) {
    }

    public void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
    }

    public void pause() {
    }

    public void play() {
    }

    public void setVideoUrl(String... strArr) {
        if (strArr != null && strArr.length > 0) {
            this.e = strArr;
            a();
        }
    }

    public void setVideoViewEventLister(VideoViewEventListener videoViewEventListener) {
        this.f = videoViewEventListener;
    }

    public void stop() {
    }

    private void a() {
        try {
            this.c = ExoPlayerFactory.newSimpleInstance((RenderersFactory) new DefaultRenderersFactory(getContext()), (TrackSelector) new DefaultTrackSelector(), (LoadControl) new DefaultLoadControl());
            ConcatenatingMediaSource concatenatingMediaSource = new ConcatenatingMediaSource();
            for (String parse : this.e) {
                concatenatingMediaSource.addMediaSource(new ExtractorMediaSource.Factory(new DefaultDataSourceFactory(getContext(), "MBridge_ExoPlayer")).createMediaSource(Uri.parse(parse)));
            }
            this.c.setRepeatMode(0);
            this.c.prepare(concatenatingMediaSource);
            this.c.addListener(this);
        } catch (Throwable th) {
            o0.b("MBVideoView", th.getMessage());
            th.toString();
        }
    }

    public MBVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MBVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    public MBVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
    }
}
