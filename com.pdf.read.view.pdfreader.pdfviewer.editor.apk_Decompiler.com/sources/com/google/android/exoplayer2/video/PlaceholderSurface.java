package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.HandlerThread;
import android.view.Surface;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0OoO.C4684OooO00o;

public final class PlaceholderSurface extends Surface {
    private static final String TAG = "PlaceholderSurface";
    private static int secureMode;
    private static boolean secureModeInitialized;
    public final boolean o0000OO0;
    private final C4684OooO00o thread;
    private boolean threadReleased;

    public PlaceholderSurface(C4684OooO00o oooO00o, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.thread = oooO00o;
        this.o0000OO0 = z;
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [oOOO0O0O.o0Oo0OoO.OooO00o, android.os.HandlerThread] */
    public static PlaceholderSurface BsUTWEAMAI(Context context, boolean z) {
        int i = 0;
        C3607eyd3OXAZgV.OooO0Oo(!z || eyd3OXAZgV(context));
        ? handlerThread = new HandlerThread("ExoPlayer:PlaceholderSurface");
        if (z) {
            i = secureMode;
        }
        return handlerThread.HISPj7KHQ7(i);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0049, code lost:
        r5 = android.opengl.EGL14.eglQueryString(android.opengl.EGL14.eglGetDisplay(0), 12373);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int HISPj7KHQ7(android.content.Context r5) {
        /*
            int r0 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r1 = 24
            r2 = 0
            if (r0 >= r1) goto L_0x0008
            goto L_0x005f
        L_0x0008:
            r1 = 26
            if (r0 >= r1) goto L_0x0021
            java.lang.String r3 = "samsung"
            java.lang.String r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.eyd3OXAZgV
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x005f
            java.lang.String r3 = "XT1650"
            java.lang.String r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.DxDJysLV5r
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0021
            goto L_0x005f
        L_0x0021:
            if (r0 >= r1) goto L_0x0030
            android.content.pm.PackageManager r5 = r5.getPackageManager()
            java.lang.String r1 = "android.hardware.vr.high_performance"
            boolean r5 = r5.hasSystemFeature(r1)
            if (r5 != 0) goto L_0x0030
            goto L_0x005f
        L_0x0030:
            android.opengl.EGLDisplay r5 = android.opengl.EGL14.eglGetDisplay(r2)
            r1 = 12373(0x3055, float:1.7338E-41)
            java.lang.String r5 = android.opengl.EGL14.eglQueryString(r5, r1)
            if (r5 == 0) goto L_0x005f
            java.lang.String r3 = "EGL_EXT_protected_content"
            boolean r5 = r5.contains(r3)
            if (r5 == 0) goto L_0x005f
            r5 = 17
            if (r0 >= r5) goto L_0x0049
            goto L_0x005d
        L_0x0049:
            android.opengl.EGLDisplay r5 = android.opengl.EGL14.eglGetDisplay(r2)
            java.lang.String r5 = android.opengl.EGL14.eglQueryString(r5, r1)
            if (r5 == 0) goto L_0x005d
            java.lang.String r0 = "EGL_KHR_surfaceless_context"
            boolean r5 = r5.contains(r0)
            if (r5 == 0) goto L_0x005d
            r5 = 1
            return r5
        L_0x005d:
            r5 = 2
            return r5
        L_0x005f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.PlaceholderSurface.HISPj7KHQ7(android.content.Context):int");
    }

    public static synchronized boolean eyd3OXAZgV(Context context) {
        boolean z;
        synchronized (PlaceholderSurface.class) {
            try {
                z = true;
                if (!secureModeInitialized) {
                    secureMode = HISPj7KHQ7(context);
                    secureModeInitialized = true;
                }
                if (secureMode == 0) {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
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
