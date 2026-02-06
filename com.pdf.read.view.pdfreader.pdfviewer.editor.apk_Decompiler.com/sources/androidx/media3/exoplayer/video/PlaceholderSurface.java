package androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.HandlerThread;
import android.view.Surface;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oo0oOO0.OooO0o;

public final class PlaceholderSurface extends Surface {
    private static final String TAG = "PlaceholderSurface";
    private static int secureMode;
    private static boolean secureModeInitialized;
    public final boolean o0000OO0;
    private final OooO0o thread;
    private boolean threadReleased;

    public PlaceholderSurface(OooO0o oooO0o, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.thread = oooO0o;
        this.o0000OO0 = z;
    }

    public static synchronized boolean HISPj7KHQ7(Context context) {
        boolean z;
        int i;
        synchronized (PlaceholderSurface.class) {
            try {
                z = false;
                if (!secureModeInitialized) {
                    int i2 = C1919OooOo0o.HISPj7KHQ7;
                    if (i2 >= 24) {
                        if (i2 < 26) {
                            if (!"samsung".equals(C1919OooOo0o.eyd3OXAZgV)) {
                                if ("XT1650".equals(C1919OooOo0o.DxDJysLV5r)) {
                                }
                            }
                        }
                        if (i2 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) {
                            String eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
                            if (eglQueryString != null && eglQueryString.contains("EGL_EXT_protected_content")) {
                                String eglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
                                i = (eglQueryString2 == null || !eglQueryString2.contains("EGL_KHR_surfaceless_context")) ? 2 : 1;
                                secureMode = i;
                                secureModeInitialized = true;
                            }
                        }
                    }
                    i = 0;
                    secureMode = i;
                    secureModeInitialized = true;
                }
                if (secureMode != 0) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [oOOO0O0O.oo0oOO0.OooO0o, android.os.HandlerThread] */
    public static PlaceholderSurface eyd3OXAZgV(Context context, boolean z) {
        int i = 0;
        C8253OooO0Oo.OooOOO0(!z || HISPj7KHQ7(context));
        ? handlerThread = new HandlerThread("ExoPlayer:PlaceholderSurface");
        if (z) {
            i = secureMode;
        }
        return handlerThread.HISPj7KHQ7(i);
    }

    public final void release() {
        super.release();
        synchronized (this.thread) {
            try {
                if (!this.threadReleased) {
                    this.thread.eyd3OXAZgV();
                    this.threadReleased = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
