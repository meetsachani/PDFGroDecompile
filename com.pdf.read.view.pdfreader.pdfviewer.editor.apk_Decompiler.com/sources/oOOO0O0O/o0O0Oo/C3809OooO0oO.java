package oOOO0O0O.o0O0Oo;

import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Surface;
import com.bykv.vk.openvk.Is.Is.Is.Eq.Eq;
import java.io.FileDescriptor;
import oOOO0O0O.o0O0OOO0.DxDJysLV5r;
import oOOO0O0O.o0O0OOO0.HISPj7KHQ7;
import oOOO0O0O.o0O0Oooo.C3823HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0O0Oo.OooO0oO  reason: case insensitive filesystem */
public final class C3809OooO0oO extends C3808OooO0o0 {
    private C3823HISPj7KHQ7 EM;
    private final OooO0o Eq;
    private volatile boolean bTR;
    private Surface eV;
    private final Object rJU;
    private final MediaPlayer vDE;

    public C3809OooO0oO() {
        MediaPlayer mediaPlayer;
        this.HISPj7KHQ7 = false;
        Object obj = new Object();
        this.rJU = obj;
        synchronized (obj) {
            mediaPlayer = new MediaPlayer();
            this.vDE = mediaPlayer;
        }
        try {
            mediaPlayer.setAudioStreamType(3);
        } catch (Throwable unused) {
        }
        this.Eq = new OooO0o(this);
        OooOoOO();
    }

    public final void OooO(boolean z) {
        MediaPlayer mediaPlayer = this.vDE;
        if (mediaPlayer != null) {
            if (z) {
                mediaPlayer.setVolume(0.0f, 0.0f);
            } else {
                mediaPlayer.setVolume(1.0f, 1.0f);
            }
        }
    }

    public final int OooO0oO() {
        MediaPlayer mediaPlayer = this.vDE;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    public final void OooO0oo() {
        this.vDE.pause();
    }

    public final void OooOO0() {
        this.vDE.setLooping(false);
    }

    public final void OooOO0O() {
        try {
            Surface surface = this.eV;
            if (surface != null) {
                surface.release();
                this.eV = null;
            }
        } catch (Throwable unused) {
        }
    }

    public final void OooOO0o(long j, int i) {
        if (i == 0) {
            this.vDE.seekTo((long) ((int) j), 0);
        } else if (i == 1) {
            this.vDE.seekTo((long) ((int) j), 1);
        } else if (i == 2) {
            this.vDE.seekTo((long) ((int) j), 2);
        } else if (i != 3) {
            this.vDE.seekTo((int) j);
        } else {
            this.vDE.seekTo((long) ((int) j), 3);
        }
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0018 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOO(android.view.SurfaceHolder r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.rJU
            monitor-enter(r0)
            boolean r1 = r2.bTR     // Catch:{ all -> 0x0018 }
            if (r1 != 0) goto L_0x0018
            if (r3 == 0) goto L_0x0018
            android.view.Surface r1 = r3.getSurface()     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x0018
            boolean r1 = r2.HISPj7KHQ7     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x0018
            android.media.MediaPlayer r1 = r2.vDE     // Catch:{ all -> 0x0018 }
            r1.setDisplay(r3)     // Catch:{ all -> 0x0018 }
        L_0x0018:
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            return
        L_0x001a:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0Oo.C3809OooO0oO.OooOOO(android.view.SurfaceHolder):void");
    }

    public final void OooOOO0(Surface surface) {
        OooOO0O();
        this.eV = surface;
        this.vDE.setSurface(surface);
    }

    public final synchronized void OooOOOO(Eq eq) {
        C3823HISPj7KHQ7 hISPj7KHQ7 = new C3823HISPj7KHQ7(HISPj7KHQ7.eyd3OXAZgV(), eq);
        C3823HISPj7KHQ7.o0000OO0.put(eq.uQ(), hISPj7KHQ7);
        this.EM = hISPj7KHQ7;
        oOOO0O0O.oo0OOoo.HISPj7KHQ7.HISPj7KHQ7(eq);
        this.vDE.setDataSource(this.EM);
    }

    public final void OooOOOo(FileDescriptor fileDescriptor) {
        this.vDE.setDataSource(fileDescriptor);
    }

    public final void OooOOo(DxDJysLV5r dxDJysLV5r) {
        this.vDE.setPlaybackParams(this.vDE.getPlaybackParams().setSpeed(dxDJysLV5r.HISPj7KHQ7()));
    }

    public final void OooOOo0(String str) {
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        if (TextUtils.isEmpty(scheme) || !scheme.equalsIgnoreCase("file")) {
            this.vDE.setDataSource(str);
        } else {
            this.vDE.setDataSource(parse.getPath());
        }
    }

    public final long OooOOoo() {
        try {
            return (long) this.vDE.getDuration();
        } catch (Throwable unused) {
            return 0;
        }
    }

    public final long OooOo() {
        try {
            return (long) this.vDE.getCurrentPosition();
        } catch (Throwable unused) {
            return 0;
        }
    }

    public final void OooOo0() {
        this.vDE.stop();
    }

    public final void OooOo00() {
        MediaPlayer mediaPlayer = this.vDE;
        if (mediaPlayer != null) {
            mediaPlayer.prepareAsync();
        }
    }

    public final void OooOo0O() {
        synchronized (this.rJU) {
            try {
                if (!this.bTR) {
                    this.vDE.release();
                    this.bTR = true;
                    OooOO0O();
                    C3823HISPj7KHQ7 hISPj7KHQ7 = this.EM;
                    if (hISPj7KHQ7 != null) {
                        try {
                            hISPj7KHQ7.close();
                        } catch (Throwable unused) {
                        }
                        this.EM = null;
                    }
                    OooO0Oo();
                    OooOoOO();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final PlaybackParams OooOo0o() {
        return this.vDE.getPlaybackParams();
    }

    public final int OooOoO() {
        MediaPlayer mediaPlayer = this.vDE;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    public final void OooOoO0() {
        this.vDE.start();
    }

    public final void OooOoOO() {
        this.vDE.setOnPreparedListener(this.Eq);
        this.vDE.setOnBufferingUpdateListener(this.Eq);
        this.vDE.setOnCompletionListener(this.Eq);
        this.vDE.setOnSeekCompleteListener(this.Eq);
        this.vDE.setOnVideoSizeChangedListener(this.Eq);
        this.vDE.setOnErrorListener(this.Eq);
        this.vDE.setOnInfoListener(this.Eq);
    }

    public final void OooOoo() {
        try {
            this.vDE.reset();
        } catch (Throwable unused) {
        }
        C3823HISPj7KHQ7 hISPj7KHQ7 = this.EM;
        if (hISPj7KHQ7 != null) {
            try {
                hISPj7KHQ7.close();
            } catch (Throwable unused2) {
            }
            this.EM = null;
        }
        OooO0Oo();
        OooOoOO();
    }

    public final void OooOoo0() {
        this.vDE.setScreenOnWhilePlaying(true);
    }

    public final void finalize() {
        super.finalize();
        OooOO0O();
    }
}
