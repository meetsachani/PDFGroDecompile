package oOOO0O0O.o0Oo0oOo;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.GlUtil$GlException;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4648Oooo0O0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.OooO;
import oOOO0O0O.o0Oo0OoO.C4686OooO0OO;

/* renamed from: oOOO0O0O.o0Oo0oOo.OooO0Oo  reason: case insensitive filesystem */
public final class C4713OooO0Oo implements C4686OooO0OO, C4709HISPj7KHQ7 {
    private static final String TAG = "SceneRenderer";
    private volatile int defaultStereoMode = 0;
    private final AtomicBoolean frameAvailable = new AtomicBoolean();
    private final C4723eyd3OXAZgV frameRotationQueue = new C4723eyd3OXAZgV();
    @Nullable
    private byte[] lastProjectionData;
    private int lastStereoMode = -1;
    private final C4648Oooo0O0 projectionQueue = new C4648Oooo0O0();
    private final C4711OooO0O0 projectionRenderer = new Object();
    private final AtomicBoolean resetRotationAtNextFrame = new AtomicBoolean(true);
    private final float[] rotationMatrix = new float[16];
    private final C4648Oooo0O0 sampleTimestampQueue = new C4648Oooo0O0();
    private SurfaceTexture surfaceTexture;
    private final float[] tempMatrix = new float[16];
    private int textureId;

    public final void BsUTWEAMAI(float[] fArr) {
        Object DxDJysLV5r;
        Object DxDJysLV5r2;
        GLES20.glClear(16384);
        try {
            OooO.HISPj7KHQ7();
        } catch (GlUtil$GlException e) {
            C4632OooOOOo.DxDJysLV5r(TAG, "Failed to draw a frame", e);
        }
        if (this.frameAvailable.compareAndSet(true, false)) {
            SurfaceTexture surfaceTexture2 = this.surfaceTexture;
            surfaceTexture2.getClass();
            surfaceTexture2.updateTexImage();
            try {
                OooO.HISPj7KHQ7();
            } catch (GlUtil$GlException e2) {
                C4632OooOOOo.DxDJysLV5r(TAG, "Failed to draw a frame", e2);
            }
            if (this.resetRotationAtNextFrame.compareAndSet(true, false)) {
                Matrix.setIdentityM(this.rotationMatrix, 0);
            }
            long timestamp = this.surfaceTexture.getTimestamp();
            C4648Oooo0O0 oooo0O0 = this.sampleTimestampQueue;
            synchronized (oooo0O0) {
                DxDJysLV5r = oooo0O0.DxDJysLV5r(timestamp, false);
            }
            Long l = (Long) DxDJysLV5r;
            if (l != null) {
                this.frameRotationQueue.Wja3o2vx62(this.rotationMatrix, l.longValue());
            }
            C4648Oooo0O0 oooo0O02 = this.projectionQueue;
            synchronized (oooo0O02) {
                DxDJysLV5r2 = oooo0O02.DxDJysLV5r(timestamp, true);
            }
            C4720SJowARcXwM sJowARcXwM = (C4720SJowARcXwM) DxDJysLV5r2;
            if (sJowARcXwM != null) {
                this.projectionRenderer.DxDJysLV5r(sJowARcXwM);
            }
        }
        Matrix.multiplyMM(this.tempMatrix, 0, fArr, 0, this.rotationMatrix, 0);
        this.projectionRenderer.HISPj7KHQ7(this.textureId, this.tempMatrix);
    }

    public final void DxDJysLV5r() {
        this.sampleTimestampQueue.Wja3o2vx62();
        this.frameRotationQueue.eyd3OXAZgV();
        this.resetRotationAtNextFrame.set(true);
    }

    public final void HISPj7KHQ7(float[] fArr, long j) {
        this.frameRotationQueue.DxDJysLV5r(fArr, j);
    }

    public final SurfaceTexture R7N8DF4OVS() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            OooO.HISPj7KHQ7();
            this.projectionRenderer.Wja3o2vx62();
            OooO.HISPj7KHQ7();
            OooO.Wja3o2vx62("No current context", !C4650Oooo0o0.HISPj7KHQ7(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT));
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            OooO.HISPj7KHQ7();
            int i = iArr[0];
            GLES20.glBindTexture(36197, i);
            OooO.HISPj7KHQ7();
            GLES20.glTexParameteri(36197, 10240, 9729);
            OooO.HISPj7KHQ7();
            GLES20.glTexParameteri(36197, 10241, 9729);
            OooO.HISPj7KHQ7();
            GLES20.glTexParameteri(36197, 10242, 33071);
            OooO.HISPj7KHQ7();
            GLES20.glTexParameteri(36197, 10243, 33071);
            OooO.HISPj7KHQ7();
            this.textureId = i;
        } catch (GlUtil$GlException e) {
            C4632OooOOOo.DxDJysLV5r(TAG, "Failed to initialize the renderer", e);
        }
        SurfaceTexture surfaceTexture2 = new SurfaceTexture(this.textureId);
        this.surfaceTexture = surfaceTexture2;
        surfaceTexture2.setOnFrameAvailableListener(new C4712OooO0OO(this));
        return this.surfaceTexture;
    }

    public final void cWbN6pumKk(int i) {
        this.defaultStereoMode = i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0078, code lost:
        r9.OooOoO(r11);
        r3 = oOOO0O0O.o0Oo0oOo.C4718OyIbF7L6XB.HISPj7KHQ7(r9);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV(long r33, long r35, oOOO0O0O.o0OOo0O.Oooo000 r37, android.media.MediaFormat r38) {
        /*
            r32 = this;
            r0 = r32
            r1 = r35
            r3 = r37
            oOOO0O0O.o0Oo0Oo.Oooo0O0 r4 = r0.sampleTimestampQueue
            java.lang.Long r5 = java.lang.Long.valueOf(r33)
            r4.HISPj7KHQ7(r1, r5)
            byte[] r4 = r3.o000O0O
            int r3 = r3.o000Oo0
            byte[] r5 = r0.lastProjectionData
            int r6 = r0.lastStereoMode
            r0.lastProjectionData = r4
            r4 = -1
            if (r3 != r4) goto L_0x001e
            int r3 = r0.defaultStereoMode
        L_0x001e:
            r0.lastStereoMode = r3
            if (r6 != r3) goto L_0x002c
            byte[] r3 = r0.lastProjectionData
            boolean r3 = java.util.Arrays.equals(r5, r3)
            if (r3 == 0) goto L_0x002c
            goto L_0x01f7
        L_0x002c:
            byte[] r3 = r0.lastProjectionData
            r4 = 2
            r5 = 1
            r6 = 0
            r7 = 0
            if (r3 == 0) goto L_0x00af
            int r8 = r0.lastStereoMode
            oOOO0O0O.o0Oo0Oo.OooOoo0 r9 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            r9.<init>((byte[]) r3)
            r3 = 4
            r9.OooOoo0(r3)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0085 }
            int r3 = r9.OooO00o()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0085 }
            r9.OooOoOO(r6)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0085 }
            r10 = 1886547818(0x70726f6a, float:3.0012025E29)
            if (r3 != r10) goto L_0x0080
            r3 = 8
            r9.OooOoo0(r3)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0085 }
            int r3 = r9.BsUTWEAMAI()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0085 }
            int r10 = r9.R7N8DF4OVS()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0085 }
        L_0x0058:
            if (r3 >= r10) goto L_0x0085
            int r11 = r9.OooO00o()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0085 }
            int r11 = r11 + r3
            if (r11 <= r3) goto L_0x0085
            if (r11 <= r10) goto L_0x0064
            goto L_0x0085
        L_0x0064:
            int r3 = r9.OooO00o()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0085 }
            r12 = 2037673328(0x79746d70, float:7.9321256E34)
            if (r3 == r12) goto L_0x0078
            r12 = 1836279920(0x6d736870, float:4.7081947E27)
            if (r3 != r12) goto L_0x0073
            goto L_0x0078
        L_0x0073:
            r9.OooOoOO(r11)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0085 }
            r3 = r11
            goto L_0x0058
        L_0x0078:
            r9.OooOoO(r11)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0085 }
            java.util.ArrayList r3 = oOOO0O0O.o0Oo0oOo.C4718OyIbF7L6XB.HISPj7KHQ7(r9)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0085 }
            goto L_0x0086
        L_0x0080:
            java.util.ArrayList r3 = oOOO0O0O.o0Oo0oOo.C4718OyIbF7L6XB.HISPj7KHQ7(r9)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0085 }
            goto L_0x0086
        L_0x0085:
            r3 = r7
        L_0x0086:
            if (r3 != 0) goto L_0x0089
            goto L_0x00af
        L_0x0089:
            int r9 = r3.size()
            if (r9 == r5) goto L_0x00a4
            if (r9 == r4) goto L_0x0092
            goto L_0x00af
        L_0x0092:
            oOOO0O0O.o0Oo0oOo.SJowARcXwM r7 = new oOOO0O0O.o0Oo0oOo.SJowARcXwM
            java.lang.Object r9 = r3.get(r6)
            oOOO0O0O.o0Oo0oOo.R7N8DF4OVS r9 = (oOOO0O0O.o0Oo0oOo.C4719R7N8DF4OVS) r9
            java.lang.Object r3 = r3.get(r5)
            oOOO0O0O.o0Oo0oOo.R7N8DF4OVS r3 = (oOOO0O0O.o0Oo0oOo.C4719R7N8DF4OVS) r3
            r7.<init>(r9, r3, r8)
            goto L_0x00af
        L_0x00a4:
            oOOO0O0O.o0Oo0oOo.SJowARcXwM r7 = new oOOO0O0O.o0Oo0oOo.SJowARcXwM
            java.lang.Object r3 = r3.get(r6)
            oOOO0O0O.o0Oo0oOo.R7N8DF4OVS r3 = (oOOO0O0O.o0Oo0oOo.C4719R7N8DF4OVS) r3
            r7.<init>(r3, r3, r8)
        L_0x00af:
            if (r7 == 0) goto L_0x00b9
            boolean r3 = oOOO0O0O.o0Oo0oOo.C4711OooO0O0.eyd3OXAZgV(r7)
            if (r3 == 0) goto L_0x00b9
            goto L_0x01f0
        L_0x00b9:
            int r3 = r0.lastStereoMode
            r7 = 1127481344(0x43340000, float:180.0)
            double r7 = (double) r7
            double r7 = java.lang.Math.toRadians(r7)
            float r7 = (float) r7
            r8 = 1135869952(0x43b40000, float:360.0)
            double r8 = (double) r8
            double r8 = java.lang.Math.toRadians(r8)
            float r8 = (float) r8
            r9 = 36
            float r10 = (float) r9
            float r10 = r7 / r10
            r11 = 72
            float r12 = (float) r11
            float r12 = r8 / r12
            r13 = 15984(0x3e70, float:2.2398E-41)
            float[] r13 = new float[r13]
            r14 = 10656(0x29a0, float:1.4932E-41)
            float[] r14 = new float[r14]
            r15 = r6
            r16 = r15
            r17 = r16
        L_0x00e2:
            if (r15 >= r9) goto L_0x01d6
            float r9 = (float) r15
            float r9 = r9 * r10
            r18 = 1073741824(0x40000000, float:2.0)
            float r19 = r7 / r18
            float r9 = r9 - r19
            int r6 = r15 + 1
            float r5 = (float) r6
            float r5 = r5 * r10
            float r5 = r5 - r19
            r11 = 0
        L_0x00f3:
            r4 = 73
            if (r11 >= r4) goto L_0x01c7
            r20 = r5
            r21 = r6
            r22 = r9
            r4 = r16
            r5 = r17
            r6 = 2
            r9 = 0
        L_0x0103:
            if (r9 >= r6) goto L_0x01a7
            if (r9 != 0) goto L_0x010a
            r6 = r22
            goto L_0x010c
        L_0x010a:
            r6 = r20
        L_0x010c:
            float r1 = (float) r11
            float r1 = r1 * r12
            r2 = 1078530011(0x40490fdb, float:3.1415927)
            float r2 = r2 + r1
            float r16 = r8 / r18
            float r2 = r2 - r16
            int r16 = r4 + 1
            r23 = r12
            r12 = 1112014848(0x42480000, float:50.0)
            r24 = r11
            double r11 = (double) r12
            r25 = r3
            double r2 = (double) r2
            double r26 = java.lang.Math.sin(r2)
            double r26 = r26 * r11
            r28 = r7
            double r6 = (double) r6
            double r29 = java.lang.Math.cos(r6)
            r17 = r9
            r31 = r10
            double r9 = r29 * r26
            float r9 = (float) r9
            float r9 = -r9
            r13[r4] = r9
            int r9 = r4 + 2
            double r26 = java.lang.Math.sin(r6)
            r10 = r14
            r29 = r15
            double r14 = r26 * r11
            float r14 = (float) r14
            r13[r16] = r14
            int r14 = r4 + 3
            double r2 = java.lang.Math.cos(r2)
            double r2 = r2 * r11
            double r6 = java.lang.Math.cos(r6)
            double r6 = r6 * r2
            float r2 = (float) r6
            r13[r9] = r2
            int r2 = r5 + 1
            float r1 = r1 / r8
            r10[r5] = r1
            int r1 = r5 + 2
            int r15 = r29 + r17
            float r3 = (float) r15
            float r3 = r3 * r31
            float r3 = r3 / r28
            r10[r2] = r3
            if (r24 != 0) goto L_0x016a
            if (r17 == 0) goto L_0x016f
        L_0x016a:
            r3 = r24
            r2 = 72
            goto L_0x0176
        L_0x016f:
            r7 = r17
            r3 = r24
            r2 = 72
            goto L_0x017d
        L_0x0176:
            if (r3 != r2) goto L_0x018e
            r7 = r17
            r6 = 1
            if (r7 != r6) goto L_0x018b
        L_0x017d:
            r6 = 3
            java.lang.System.arraycopy(r13, r4, r13, r14, r6)
            int r4 = r4 + 6
            r9 = r10
            r6 = 2
            java.lang.System.arraycopy(r9, r5, r9, r1, r6)
            int r5 = r5 + 4
            goto L_0x0194
        L_0x018b:
            r9 = r10
        L_0x018c:
            r6 = 2
            goto L_0x0192
        L_0x018e:
            r9 = r10
            r7 = r17
            goto L_0x018c
        L_0x0192:
            r5 = r1
            r4 = r14
        L_0x0194:
            int r1 = r7 + 1
            r11 = r3
            r14 = r9
            r12 = r23
            r3 = r25
            r7 = r28
            r15 = r29
            r10 = r31
            r9 = r1
            r1 = r35
            goto L_0x0103
        L_0x01a7:
            r25 = r3
            r28 = r7
            r31 = r10
            r3 = r11
            r23 = r12
            r9 = r14
            r29 = r15
            r2 = 72
            int r11 = r3 + 1
            r1 = r35
            r16 = r4
            r17 = r5
            r5 = r20
            r6 = r21
            r9 = r22
            r3 = r25
            goto L_0x00f3
        L_0x01c7:
            r21 = r6
            r1 = r35
            r15 = r21
            r4 = 2
            r5 = 1
            r6 = 0
            r9 = 36
            r11 = 72
            goto L_0x00e2
        L_0x01d6:
            r25 = r3
            r9 = r14
            oOOO0O0O.o0Oo0oOo.cWbN6pumKk r1 = new oOOO0O0O.o0Oo0oOo.cWbN6pumKk
            r2 = 1
            r3 = 0
            r1.<init>(r3, r2, r13, r9)
            oOOO0O0O.o0Oo0oOo.SJowARcXwM r7 = new oOOO0O0O.o0Oo0oOo.SJowARcXwM
            oOOO0O0O.o0Oo0oOo.R7N8DF4OVS r2 = new oOOO0O0O.o0Oo0oOo.R7N8DF4OVS
            oOOO0O0O.o0Oo0oOo.cWbN6pumKk[] r1 = new oOOO0O0O.o0Oo0oOo.C4722cWbN6pumKk[]{r1}
            r2.<init>(r1)
            r1 = r25
            r7.<init>(r2, r2, r1)
        L_0x01f0:
            oOOO0O0O.o0Oo0Oo.Oooo0O0 r1 = r0.projectionQueue
            r2 = r35
            r1.HISPj7KHQ7(r2, r7)
        L_0x01f7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0oOo.C4713OooO0Oo.eyd3OXAZgV(long, long, oOOO0O0O.o0OOo0O.Oooo000, android.media.MediaFormat):void");
    }
}
