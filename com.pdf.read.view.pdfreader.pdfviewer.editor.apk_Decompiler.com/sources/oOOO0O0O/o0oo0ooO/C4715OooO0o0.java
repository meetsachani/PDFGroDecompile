package oOOO0O0O.o0Oo0oOo;

import android.graphics.PointF;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* renamed from: oOOO0O0O.o0Oo0oOo.OooO0o0  reason: case insensitive filesystem */
public final class C4715OooO0o0 implements GLSurfaceView.Renderer, C4716OooO0oO, C4708DxDJysLV5r {
    private final float[] deviceOrientationMatrix;
    private float deviceRoll;
    public final /* synthetic */ C4714OooO0o o0000OO0;
    private final float[] projectionMatrix = new float[16];
    private final C4713OooO0Oo scene;
    private final float[] tempMatrix;
    private float touchPitch;
    private final float[] touchPitchMatrix;
    private final float[] touchYawMatrix;
    private final float[] viewMatrix;
    private final float[] viewProjectionMatrix = new float[16];

    public C4715OooO0o0(C4714OooO0o oooO0o, C4713OooO0Oo oooO0Oo) {
        this.o0000OO0 = oooO0o;
        float[] fArr = new float[16];
        this.deviceOrientationMatrix = fArr;
        float[] fArr2 = new float[16];
        this.touchPitchMatrix = fArr2;
        float[] fArr3 = new float[16];
        this.touchYawMatrix = fArr3;
        this.viewMatrix = new float[16];
        this.tempMatrix = new float[16];
        this.scene = oooO0Oo;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr2, 0);
        Matrix.setIdentityM(fArr3, 0);
        this.deviceRoll = 3.1415927f;
    }

    public final synchronized void HISPj7KHQ7(float[] fArr, float f) {
        float[] fArr2 = this.deviceOrientationMatrix;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        float f2 = -f;
        this.deviceRoll = f2;
        Matrix.setRotateM(this.touchPitchMatrix, 0, -this.touchPitch, (float) Math.cos((double) f2), (float) Math.sin((double) this.deviceRoll), 0.0f);
    }

    public final synchronized void Wja3o2vx62(PointF pointF) {
        float f = pointF.y;
        this.touchPitch = f;
        Matrix.setRotateM(this.touchPitchMatrix, 0, -f, (float) Math.cos((double) this.deviceRoll), (float) Math.sin((double) this.deviceRoll), 0.0f);
        Matrix.setRotateM(this.touchYawMatrix, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
    }

    public final void onDrawFrame(GL10 gl10) {
        synchronized (this) {
            Matrix.multiplyMM(this.tempMatrix, 0, this.deviceOrientationMatrix, 0, this.touchYawMatrix, 0);
            Matrix.multiplyMM(this.viewMatrix, 0, this.touchPitchMatrix, 0, this.tempMatrix, 0);
        }
        Matrix.multiplyMM(this.viewProjectionMatrix, 0, this.projectionMatrix, 0, this.viewMatrix, 0);
        this.scene.BsUTWEAMAI(this.viewProjectionMatrix);
    }

    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
        float f = ((float) i) / ((float) i2);
        Matrix.perspectiveM(this.projectionMatrix, 0, f > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f))) * 2.0d) : 90.0f, f, 0.1f, 100.0f);
    }

    public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        C4714OooO0o.eyd3OXAZgV(this.o0000OO0, this.scene.R7N8DF4OVS());
    }
}
