package oOOO0O0O.o0O0Oo;

import android.media.MediaPlayer;
import java.lang.ref.WeakReference;

public final class OooO0o implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {
    private final WeakReference<C3809OooO0oO> Is;

    public OooO0o(C3809OooO0oO oooO0oO) {
        this.Is = new WeakReference<>(oooO0oO);
    }

    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        try {
            C3809OooO0oO oooO0oO = this.Is.get();
            if (oooO0oO != null) {
                oooO0oO.eyd3OXAZgV(i);
            }
        } catch (Throwable unused) {
        }
    }

    public final void onCompletion(MediaPlayer mediaPlayer) {
        try {
            C3809OooO0oO oooO0oO = this.Is.get();
            if (oooO0oO != null) {
                oooO0oO.Wja3o2vx62();
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            C3809OooO0oO oooO0oO = this.Is.get();
            return oooO0oO != null && oooO0oO.OooO0OO(i, i2);
        } catch (Throwable unused) {
            return false;
        }
    }

    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            C3809OooO0oO oooO0oO = this.Is.get();
            return oooO0oO != null && oooO0oO.OooO0o0(i, i2);
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void onPrepared(MediaPlayer mediaPlayer) {
        try {
            C3809OooO0oO oooO0oO = this.Is.get();
            if (oooO0oO != null) {
                oooO0oO.OooO0o();
            }
        } catch (Throwable unused) {
        }
    }

    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        try {
            C3809OooO0oO oooO0oO = this.Is.get();
            if (oooO0oO != null) {
                oooO0oO.HISPj7KHQ7();
            }
        } catch (Throwable unused) {
        }
    }

    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        try {
            C3809OooO0oO oooO0oO = this.Is.get();
            if (oooO0oO != null) {
                oooO0oO.DxDJysLV5r(i, i2);
            }
        } catch (Throwable unused) {
        }
    }
}
