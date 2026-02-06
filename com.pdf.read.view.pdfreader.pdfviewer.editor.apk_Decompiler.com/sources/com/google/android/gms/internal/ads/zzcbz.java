package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.util.Log;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

public final class zzcbz extends Thread implements SurfaceTexture.OnFrameAvailableListener, zzcbx {
    private static final float[] zza = {-1.0f, -1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f};
    private volatile boolean zzA;
    private volatile boolean zzB;
    private final zzcby zzb;
    private final float[] zzc = new float[9];
    private final float[] zzd = new float[9];
    private final float[] zze = new float[9];
    private final float[] zzf = new float[9];
    private final float[] zzg = new float[9];
    private final float[] zzh = new float[9];
    private final float[] zzi = new float[9];
    private float zzj = Float.NaN;
    private float zzk;
    private float zzl;
    private int zzm;
    private int zzn;
    private SurfaceTexture zzo;
    private SurfaceTexture zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private final FloatBuffer zzt;
    private final CountDownLatch zzu;
    private final Object zzv;
    private EGL10 zzw;
    private EGLDisplay zzx;
    private EGLContext zzy;
    private EGLSurface zzz;

    public zzcbz(Context context) {
        super("SphericalVideoProcessor");
        float[] fArr = zza;
        int length = fArr.length;
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.zzt = asFloatBuffer;
        asFloatBuffer.put(fArr).position(0);
        zzcby zzcby = new zzcby(context);
        this.zzb = zzcby;
        zzcby.zzb(this);
        this.zzu = new CountDownLatch(1);
        this.zzv = new Object();
    }

    private static final void zzh(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            Log.e("SphericalVideoRenderer", str + ": glError " + glGetError);
        }
    }

    private static final void zzi(float[] fArr, float[] fArr2, float[] fArr3) {
        float f = fArr2[1];
        float f2 = fArr3[3];
        float f3 = fArr2[2];
        float f4 = fArr3[6];
        fArr[0] = (fArr2[0] * fArr3[0]) + (f * f2) + (f3 * f4);
        float f5 = fArr2[0];
        float f6 = fArr3[4];
        float f7 = fArr3[7];
        fArr[1] = (fArr3[1] * f5) + (f * f6) + (f3 * f7);
        float f8 = f5 * fArr3[2];
        float f9 = fArr2[1];
        float f10 = fArr3[5];
        float f11 = fArr3[8];
        fArr[2] = f8 + (f9 * f10) + (f3 * f11);
        float f12 = fArr2[3];
        float f13 = fArr3[0];
        float f14 = fArr2[4];
        float f15 = fArr2[5];
        fArr[3] = (f12 * f13) + (f2 * f14) + (f15 * f4);
        float f16 = fArr2[3];
        float f17 = fArr3[1];
        fArr[4] = (f16 * f17) + (f14 * f6) + (f15 * f7);
        float f18 = fArr3[2];
        fArr[5] = (f16 * f18) + (fArr2[4] * f10) + (f15 * f11);
        float f19 = fArr2[6] * f13;
        float f20 = fArr2[7];
        float f21 = fArr2[8];
        fArr[6] = f19 + (fArr3[3] * f20) + (f4 * f21);
        float f22 = fArr2[6];
        float f23 = f7 * f21;
        fArr[7] = f23 + (f20 * fArr3[4]) + (f17 * f22);
        fArr[8] = (f22 * f18) + (fArr2[7] * fArr3[5]) + (f21 * f11);
    }

    private static final void zzj(float[] fArr, float f) {
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        double d = (double) f;
        fArr[4] = (float) Math.cos(d);
        fArr[5] = (float) (-Math.sin(d));
        fArr[6] = 0.0f;
        fArr[7] = (float) Math.sin(d);
        fArr[8] = (float) Math.cos(d);
    }

    private static final void zzk(float[] fArr, float f) {
        double d = (double) f;
        fArr[0] = (float) Math.cos(d);
        fArr[1] = (float) (-Math.sin(d));
        fArr[2] = 0.0f;
        fArr[3] = (float) Math.sin(d);
        fArr[4] = (float) Math.cos(d);
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
    }

    private static final int zzl(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        zzh("createShader");
        if (glCreateShader != 0) {
            GLES20.glShaderSource(glCreateShader, str);
            zzh("shaderSource");
            GLES20.glCompileShader(glCreateShader);
            zzh("compileShader");
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
            zzh("getShaderiv");
            if (iArr[0] == 0) {
                Log.e("SphericalVideoRenderer", "Could not compile shader " + i + ":");
                Log.e("SphericalVideoRenderer", GLES20.glGetShaderInfoLog(glCreateShader));
                GLES20.glDeleteShader(glCreateShader);
                zzh("deleteShader");
                return 0;
            }
        }
        return glCreateShader;
    }

    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.zzs++;
        Object obj = this.zzv;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x01ca A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r18 = this;
            r1 = r18
            r2 = 4
            r0 = 12344(0x3038, float:1.7298E-41)
            r3 = 0
            r4 = 1
            r5 = 2
            r6 = 3
            r7 = 8
            r8 = 0
            android.graphics.SurfaceTexture r9 = r1.zzp
            if (r9 == 0) goto L_0x037b
            javax.microedition.khronos.egl.EGL r9 = javax.microedition.khronos.egl.EGLContext.getEGL()
            javax.microedition.khronos.egl.EGL10 r9 = (javax.microedition.khronos.egl.EGL10) r9
            r1.zzw = r9
            java.lang.Object r10 = javax.microedition.khronos.egl.EGL10.EGL_DEFAULT_DISPLAY
            javax.microedition.khronos.egl.EGLDisplay r9 = r9.eglGetDisplay(r10)
            r1.zzx = r9
            javax.microedition.khronos.egl.EGLDisplay r10 = javax.microedition.khronos.egl.EGL10.EGL_NO_DISPLAY
            r11 = 0
            if (r9 != r10) goto L_0x0028
        L_0x0025:
            r0 = r3
            goto L_0x0090
        L_0x0028:
            int[] r10 = new int[r5]
            javax.microedition.khronos.egl.EGL10 r12 = r1.zzw
            boolean r9 = r12.eglInitialize(r9, r10)
            if (r9 != 0) goto L_0x0033
            goto L_0x0025
        L_0x0033:
            int[] r9 = new int[r4]
            javax.microedition.khronos.egl.EGLConfig[] r10 = new javax.microedition.khronos.egl.EGLConfig[r4]
            r12 = 11
            int[] r14 = new int[r12]
            r14 = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12325, 16, 12344} // fill-array
            javax.microedition.khronos.egl.EGL10 r12 = r1.zzw
            javax.microedition.khronos.egl.EGLDisplay r13 = r1.zzx
            r16 = 1
            r15 = r10
            r17 = r9
            boolean r12 = r12.eglChooseConfig(r13, r14, r15, r16, r17)
            if (r12 != 0) goto L_0x004f
        L_0x004d:
            r9 = r11
            goto L_0x0055
        L_0x004f:
            r9 = r9[r3]
            if (r9 <= 0) goto L_0x004d
            r9 = r10[r3]
        L_0x0055:
            if (r9 != 0) goto L_0x0058
            goto L_0x0025
        L_0x0058:
            r10 = 12440(0x3098, float:1.7432E-41)
            int[] r0 = new int[]{r10, r5, r0}
            javax.microedition.khronos.egl.EGL10 r10 = r1.zzw
            javax.microedition.khronos.egl.EGLDisplay r12 = r1.zzx
            javax.microedition.khronos.egl.EGLContext r13 = javax.microedition.khronos.egl.EGL10.EGL_NO_CONTEXT
            javax.microedition.khronos.egl.EGLContext r0 = r10.eglCreateContext(r12, r9, r13, r0)
            r1.zzy = r0
            if (r0 == 0) goto L_0x0025
            if (r0 != r13) goto L_0x006f
            goto L_0x0025
        L_0x006f:
            javax.microedition.khronos.egl.EGL10 r0 = r1.zzw
            javax.microedition.khronos.egl.EGLDisplay r10 = r1.zzx
            android.graphics.SurfaceTexture r12 = r1.zzp
            javax.microedition.khronos.egl.EGLSurface r0 = r0.eglCreateWindowSurface(r10, r9, r12, r11)
            r1.zzz = r0
            if (r0 == 0) goto L_0x0025
            javax.microedition.khronos.egl.EGLSurface r9 = javax.microedition.khronos.egl.EGL10.EGL_NO_SURFACE
            if (r0 != r9) goto L_0x0082
            goto L_0x0025
        L_0x0082:
            javax.microedition.khronos.egl.EGL10 r9 = r1.zzw
            javax.microedition.khronos.egl.EGLDisplay r10 = r1.zzx
            javax.microedition.khronos.egl.EGLContext r12 = r1.zzy
            boolean r0 = r9.eglMakeCurrent(r10, r0, r0, r12)
            if (r0 != 0) goto L_0x008f
            goto L_0x0025
        L_0x008f:
            r0 = r4
        L_0x0090:
            com.google.android.gms.internal.ads.zzbcv r9 = com.google.android.gms.internal.ads.zzbde.zzbw
            com.google.android.gms.internal.ads.zzbdc r10 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r10 = r10.zzb(r9)
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r12 = r9.zzl()
            boolean r10 = r10.equals(r12)
            if (r10 != 0) goto L_0x00b1
            com.google.android.gms.internal.ads.zzbdc r10 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r9 = r10.zzb(r9)
            java.lang.String r9 = (java.lang.String) r9
            goto L_0x00b3
        L_0x00b1:
            java.lang.String r9 = "attribute highp vec3 aPosition;varying vec3 pos;void main() {  gl_Position = vec4(aPosition, 1.0);  pos = aPosition;}"
        L_0x00b3:
            r10 = 35633(0x8b31, float:4.9932E-41)
            int r9 = zzl(r10, r9)
            if (r9 != 0) goto L_0x00bf
        L_0x00bc:
            r13 = r3
            goto L_0x0141
        L_0x00bf:
            com.google.android.gms.internal.ads.zzbcv r10 = com.google.android.gms.internal.ads.zzbde.zzbx
            com.google.android.gms.internal.ads.zzbdc r12 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r12 = r12.zzb(r10)
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r13 = r10.zzl()
            boolean r12 = r12.equals(r13)
            if (r12 != 0) goto L_0x00e0
            com.google.android.gms.internal.ads.zzbdc r12 = com.google.android.gms.ads.internal.client.zzbd.zzc()
            java.lang.Object r10 = r12.zzb(r10)
            java.lang.String r10 = (java.lang.String) r10
            goto L_0x00e2
        L_0x00e0:
            java.lang.String r10 = "#extension GL_OES_EGL_image_external : require\n#define INV_PI 0.3183\nprecision highp float;varying vec3 pos;uniform samplerExternalOES uSplr;uniform mat3 uVMat;uniform float uFOVx;uniform float uFOVy;void main() {  vec3 ray = vec3(pos.x * tan(uFOVx), pos.y * tan(uFOVy), -1);  ray = (uVMat * ray).xyz;  ray = normalize(ray);  vec2 texCrd = vec2(    0.5 + atan(ray.x, - ray.z) * INV_PI * 0.5, acos(ray.y) * INV_PI);  gl_FragColor = vec4(texture2D(uSplr, texCrd).xyz, 1.0);}"
        L_0x00e2:
            r12 = 35632(0x8b30, float:4.9931E-41)
            int r10 = zzl(r12, r10)
            if (r10 != 0) goto L_0x00ec
            goto L_0x00bc
        L_0x00ec:
            java.lang.String r12 = "createProgram"
            int r13 = android.opengl.GLES20.glCreateProgram()
            zzh(r12)
            if (r13 == 0) goto L_0x0141
            android.opengl.GLES20.glAttachShader(r13, r9)
            java.lang.String r9 = "attachShader"
            zzh(r9)
            android.opengl.GLES20.glAttachShader(r13, r10)
            java.lang.String r9 = "attachShader"
            zzh(r9)
            android.opengl.GLES20.glLinkProgram(r13)
            java.lang.String r9 = "linkProgram"
            zzh(r9)
            int[] r9 = new int[r4]
            r10 = 35714(0x8b82, float:5.0046E-41)
            android.opengl.GLES20.glGetProgramiv(r13, r10, r9, r3)
            java.lang.String r10 = "getProgramiv"
            zzh(r10)
            r9 = r9[r3]
            if (r9 == r4) goto L_0x0139
            java.lang.String r9 = "SphericalVideoRenderer"
            java.lang.String r10 = "Could not link program: "
            android.util.Log.e(r9, r10)
            java.lang.String r9 = android.opengl.GLES20.glGetProgramInfoLog(r13)
            java.lang.String r10 = "SphericalVideoRenderer"
            android.util.Log.e(r10, r9)
            android.opengl.GLES20.glDeleteProgram(r13)
            java.lang.String r9 = "deleteProgram"
            zzh(r9)
            goto L_0x00bc
        L_0x0139:
            android.opengl.GLES20.glValidateProgram(r13)
            java.lang.String r9 = "validateProgram"
            zzh(r9)
        L_0x0141:
            r1.zzq = r13
            android.opengl.GLES20.glUseProgram(r13)
            java.lang.String r9 = "useProgram"
            zzh(r9)
            int r9 = r1.zzq
            java.lang.String r10 = "aPosition"
            int r9 = android.opengl.GLES20.glGetAttribLocation(r9, r10)
            r16 = 12
            java.nio.FloatBuffer r10 = r1.zzt
            r13 = 3
            r14 = 5126(0x1406, float:7.183E-42)
            r15 = 0
            r12 = r9
            r17 = r10
            android.opengl.GLES20.glVertexAttribPointer(r12, r13, r14, r15, r16, r17)
            java.lang.String r10 = "vertexAttribPointer"
            zzh(r10)
            android.opengl.GLES20.glEnableVertexAttribArray(r9)
            java.lang.String r9 = "enableVertexAttribArray"
            zzh(r9)
            int[] r9 = new int[r4]
            android.opengl.GLES20.glGenTextures(r4, r9, r3)
            java.lang.String r10 = "genTextures"
            zzh(r10)
            r9 = r9[r3]
            r10 = 36197(0x8d65, float:5.0723E-41)
            android.opengl.GLES20.glBindTexture(r10, r9)
            java.lang.String r12 = "bindTextures"
            zzh(r12)
            r12 = 10240(0x2800, float:1.4349E-41)
            r13 = 9729(0x2601, float:1.3633E-41)
            android.opengl.GLES20.glTexParameteri(r10, r12, r13)
            java.lang.String r12 = "texParameteri"
            zzh(r12)
            r12 = 10241(0x2801, float:1.435E-41)
            android.opengl.GLES20.glTexParameteri(r10, r12, r13)
            java.lang.String r12 = "texParameteri"
            zzh(r12)
            r12 = 10242(0x2802, float:1.4352E-41)
            r13 = 33071(0x812f, float:4.6342E-41)
            android.opengl.GLES20.glTexParameteri(r10, r12, r13)
            java.lang.String r12 = "texParameteri"
            zzh(r12)
            r12 = 10243(0x2803, float:1.4354E-41)
            android.opengl.GLES20.glTexParameteri(r10, r12, r13)
            java.lang.String r10 = "texParameteri"
            zzh(r10)
            int r10 = r1.zzq
            java.lang.String r12 = "uVMat"
            int r10 = android.opengl.GLES20.glGetUniformLocation(r10, r12)
            r1.zzr = r10
            r12 = 9
            float[] r12 = new float[r12]
            r12 = {1065353216, 0, 0, 0, 1065353216, 0, 0, 0, 1065353216} // fill-array
            android.opengl.GLES20.glUniformMatrix3fv(r10, r4, r3, r12, r3)
            int r10 = r1.zzq
            if (r0 == 0) goto L_0x034b
            if (r10 != 0) goto L_0x01ce
            goto L_0x034b
        L_0x01ce:
            android.graphics.SurfaceTexture r0 = new android.graphics.SurfaceTexture
            r0.<init>(r9)
            r1.zzo = r0
            r0.setOnFrameAvailableListener(r1)
            java.util.concurrent.CountDownLatch r0 = r1.zzu
            r0.countDown()
            com.google.android.gms.internal.ads.zzcby r9 = r1.zzb
            r9.zzc()
            r1.zzA = r4     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
        L_0x01e4:
            boolean r0 = r1.zzB     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            if (r0 == 0) goto L_0x01ea
            goto L_0x032b
        L_0x01ea:
            int r0 = r1.zzs     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            if (r0 <= 0) goto L_0x01fd
            android.graphics.SurfaceTexture r0 = r1.zzo     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            r0.updateTexImage()     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            int r0 = r1.zzs     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            int r0 = r0 + -1
            r1.zzs = r0     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            goto L_0x01ea
        L_0x01fa:
            r0 = move-exception
            goto L_0x0311
        L_0x01fd:
            float[] r0 = r1.zzc     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            boolean r10 = r9.zze(r0)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            r12 = -1077342245(0xffffffffbfc90fdb, float:-1.5707964)
            r13 = 5
            if (r10 == 0) goto L_0x026b
            float r10 = r1.zzj     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            boolean r10 = java.lang.Float.isNaN(r10)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            if (r10 == 0) goto L_0x0260
            float[] r10 = new float[r6]     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            r10 = {0, 1065353216, 0} // fill-array     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            r14 = r0[r3]     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            r15 = r10[r3]     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r14 = r14 * r15
            r16 = r0[r4]     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            r10 = r10[r4]     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r16 = r16 * r10
            float r16 = r16 + r14
            r14 = r0[r5]     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r14 = r14 * r8
            float r14 = r14 + r16
            r16 = r0[r6]     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r16 = r16 * r15
            r17 = r0[r2]     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r17 = r17 * r10
            float r16 = r16 + r17
            r17 = r0[r13]     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r17 = r17 * r8
            float r17 = r17 + r16
            r16 = 6
            r16 = r0[r16]     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r16 = r16 * r15
            r15 = 7
            r15 = r0[r15]     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r15 = r15 * r10
            float r16 = r16 + r15
            r10 = r0[r7]     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r10 = r10 * r8
            float r10 = r10 + r16
            float[] r15 = new float[r6]     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            r15[r3] = r14     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            r15[r4] = r17     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            r15[r5] = r10     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            r10 = r15[r4]     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            double r5 = (double) r10     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            r10 = r15[r3]     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            double r7 = (double) r10     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            double r5 = java.lang.Math.atan2(r5, r7)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r5 = (float) r5     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r5 = r5 + r12
            float r5 = -r5
            r1.zzj = r5     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
        L_0x0260:
            float[] r5 = r1.zzh     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r6 = r1.zzj     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r7 = r1.zzk     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r6 = r6 + r7
            zzk(r5, r6)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            goto L_0x0275
        L_0x026b:
            zzj(r0, r12)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float[] r5 = r1.zzh     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r6 = r1.zzk     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            zzk(r5, r6)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
        L_0x0275:
            float[] r5 = r1.zzd     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            r6 = 1070141403(0x3fc90fdb, float:1.5707964)
            zzj(r5, r6)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float[] r6 = r1.zze     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float[] r7 = r1.zzh     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            zzi(r6, r7, r5)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float[] r5 = r1.zzf     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            zzi(r5, r0, r6)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float[] r0 = r1.zzg     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r6 = r1.zzl     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            zzj(r0, r6)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float[] r6 = r1.zzi     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            zzi(r6, r0, r5)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            int r0 = r1.zzr     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            android.opengl.GLES20.glUniformMatrix3fv(r0, r4, r3, r6, r3)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            android.opengl.GLES20.glDrawArrays(r13, r3, r2)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            java.lang.String r0 = "drawArrays"
            zzh(r0)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            android.opengl.GLES20.glFinish()     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            javax.microedition.khronos.egl.EGL10 r0 = r1.zzw     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            javax.microedition.khronos.egl.EGLDisplay r5 = r1.zzx     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            javax.microedition.khronos.egl.EGLSurface r6 = r1.zzz     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            r0.eglSwapBuffers(r5, r6)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            boolean r0 = r1.zzA     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            if (r0 == 0) goto L_0x02f2
            int r0 = r1.zzn     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            int r5 = r1.zzm     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            android.opengl.GLES20.glViewport(r3, r3, r0, r5)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            java.lang.String r0 = "viewport"
            zzh(r0)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            int r0 = r1.zzq     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            java.lang.String r5 = "uFOVx"
            int r0 = android.opengl.GLES20.glGetUniformLocation(r0, r5)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            int r5 = r1.zzq     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            java.lang.String r6 = "uFOVy"
            int r5 = android.opengl.GLES20.glGetUniformLocation(r5, r6)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            int r6 = r1.zzn     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            int r7 = r1.zzm     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            r8 = 1063216883(0x3f5f66f3, float:0.87266463)
            if (r6 <= r7) goto L_0x02e6
            android.opengl.GLES20.glUniform1f(r0, r8)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            int r0 = r1.zzm     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r0 = (float) r0     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r0 = r0 * r8
            int r6 = r1.zzn     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r6 = (float) r6     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r0 = r0 / r6
            android.opengl.GLES20.glUniform1f(r5, r0)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            goto L_0x02f0
        L_0x02e6:
            float r6 = (float) r6     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r6 = r6 * r8
            float r7 = (float) r7     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            float r6 = r6 / r7
            android.opengl.GLES20.glUniform1f(r0, r6)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
            android.opengl.GLES20.glUniform1f(r5, r8)     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
        L_0x02f0:
            r1.zzA = r3     // Catch:{ IllegalStateException -> 0x0324, all -> 0x01fa }
        L_0x02f2:
            java.lang.Object r5 = r1.zzv     // Catch:{ InterruptedException -> 0x0308 }
            monitor-enter(r5)     // Catch:{ InterruptedException -> 0x0308 }
            boolean r0 = r1.zzB     // Catch:{ all -> 0x0305 }
            if (r0 != 0) goto L_0x0307
            boolean r0 = r1.zzA     // Catch:{ all -> 0x0305 }
            if (r0 != 0) goto L_0x0307
            int r0 = r1.zzs     // Catch:{ all -> 0x0305 }
            if (r0 != 0) goto L_0x0307
            r5.wait()     // Catch:{ all -> 0x0305 }
            goto L_0x0307
        L_0x0305:
            r0 = move-exception
            goto L_0x030f
        L_0x0307:
            monitor-exit(r5)     // Catch:{ all -> 0x0305 }
        L_0x0308:
            r5 = 2
            r6 = 3
            r7 = 8
            r8 = 0
            goto L_0x01e4
        L_0x030f:
            monitor-exit(r5)     // Catch:{ all -> 0x0305 }
            throw r0     // Catch:{ InterruptedException -> 0x0308 }
        L_0x0311:
            java.lang.String r2 = "SphericalVideoProcessor died."
            int r3 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x0322 }
            com.google.android.gms.ads.internal.util.client.zzo.zzh(r2, r0)     // Catch:{ all -> 0x0322 }
            com.google.android.gms.internal.ads.zzbzs r2 = com.google.android.gms.ads.internal.zzv.zzp()     // Catch:{ all -> 0x0322 }
            java.lang.String r3 = "SphericalVideoProcessor.run.2"
            r2.zzw(r0, r3)     // Catch:{ all -> 0x0322 }
            goto L_0x032b
        L_0x0322:
            r0 = move-exception
            goto L_0x033b
        L_0x0324:
            java.lang.String r0 = "SphericalVideoProcessor halted unexpectedly."
            int r2 = com.google.android.gms.ads.internal.util.zze.zza     // Catch:{ all -> 0x0322 }
            com.google.android.gms.ads.internal.util.client.zzo.zzj(r0)     // Catch:{ all -> 0x0322 }
        L_0x032b:
            com.google.android.gms.internal.ads.zzcby r0 = r1.zzb
            r0.zzd()
            android.graphics.SurfaceTexture r0 = r1.zzo
            r0.setOnFrameAvailableListener(r11)
            r1.zzo = r11
            r18.zzg()
            return
        L_0x033b:
            com.google.android.gms.internal.ads.zzcby r2 = r1.zzb
            r2.zzd()
            android.graphics.SurfaceTexture r2 = r1.zzo
            r2.setOnFrameAvailableListener(r11)
            r1.zzo = r11
            r18.zzg()
            throw r0
        L_0x034b:
            javax.microedition.khronos.egl.EGL10 r0 = r1.zzw
            int r0 = r0.eglGetError()
            java.lang.String r0 = android.opengl.GLUtils.getEGLErrorString(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r2 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r2 = "EGL initialization failed: "
            java.lang.String r0 = r2.concat(r0)
            com.google.android.gms.ads.internal.util.client.zzo.zzg(r0)
            com.google.android.gms.internal.ads.zzbzs r2 = com.google.android.gms.ads.internal.zzv.zzp()
            java.lang.Throwable r3 = new java.lang.Throwable
            r3.<init>(r0)
            java.lang.String r0 = "SphericalVideoProcessor.run.1"
            r2.zzw(r3, r0)
            r18.zzg()
            java.util.concurrent.CountDownLatch r0 = r1.zzu
            r0.countDown()
            return
        L_0x037b:
            int r0 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r0 = "SphericalVideoProcessor started with no output texture."
            com.google.android.gms.ads.internal.util.client.zzo.zzg(r0)
            java.util.concurrent.CountDownLatch r0 = r1.zzu
            r0.countDown()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcbz.run():void");
    }

    public final void zza() {
        Object obj = this.zzv;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    @Nullable
    public final SurfaceTexture zzb() {
        if (this.zzp == null) {
            return null;
        }
        try {
            this.zzu.await();
        } catch (InterruptedException unused) {
        }
        return this.zzo;
    }

    public final void zzc(int i, int i2) {
        Object obj = this.zzv;
        synchronized (obj) {
            this.zzn = i;
            this.zzm = i2;
            this.zzA = true;
            obj.notifyAll();
        }
    }

    public final void zzd(SurfaceTexture surfaceTexture, int i, int i2) {
        this.zzn = i;
        this.zzm = i2;
        this.zzp = surfaceTexture;
    }

    public final void zze() {
        Object obj = this.zzv;
        synchronized (obj) {
            this.zzB = true;
            this.zzp = null;
            obj.notifyAll();
        }
    }

    public final void zzf(float f, float f2) {
        int i = this.zzn;
        int i2 = this.zzm;
        if (i <= i2) {
            i = i2;
        }
        float f3 = (float) i;
        this.zzk -= (f * 1.7453293f) / f3;
        float f4 = this.zzl - ((f2 * 1.7453293f) / f3);
        this.zzl = f4;
        if (f4 < -1.5707964f) {
            this.zzl = -1.5707964f;
            f4 = -1.5707964f;
        }
        if (f4 > 1.5707964f) {
            this.zzl = 1.5707964f;
        }
    }

    public final boolean zzg() {
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2 = this.zzz;
        boolean z = false;
        if (!(eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE))) {
            z = this.zzw.eglDestroySurface(this.zzx, this.zzz) | this.zzw.eglMakeCurrent(this.zzx, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            this.zzz = null;
        }
        EGLContext eGLContext = this.zzy;
        if (eGLContext != null) {
            z |= this.zzw.eglDestroyContext(this.zzx, eGLContext);
            this.zzy = null;
        }
        EGLDisplay eGLDisplay = this.zzx;
        if (eGLDisplay == null) {
            return z;
        }
        boolean eglTerminate = this.zzw.eglTerminate(eGLDisplay) | z;
        this.zzx = null;
        return eglTerminate;
    }
}
