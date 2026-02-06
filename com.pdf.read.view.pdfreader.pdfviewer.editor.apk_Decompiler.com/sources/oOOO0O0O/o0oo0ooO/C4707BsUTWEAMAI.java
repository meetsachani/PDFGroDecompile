package oOOO0O0O.o0Oo0oOo;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import com.vungle.ads.internal.protos.Sdk$SDKError;

/* renamed from: oOOO0O0O.o0Oo0oOo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4707BsUTWEAMAI implements SensorEventListener {
    private final float[] angles = new float[3];
    private final float[] deviceOrientationMatrix4x4 = new float[16];
    private final Display display;
    private final C4708DxDJysLV5r[] listeners;
    private final float[] recenterMatrix4x4 = new float[16];
    private boolean recenterMatrixComputed;
    private final float[] tempMatrix4x4 = new float[16];

    public C4707BsUTWEAMAI(Display display2, C4708DxDJysLV5r... dxDJysLV5rArr) {
        this.display = display2;
        this.listeners = dxDJysLV5rArr;
    }

    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i;
        SensorManager.getRotationMatrixFromVector(this.deviceOrientationMatrix4x4, sensorEvent.values);
        float[] fArr = this.deviceOrientationMatrix4x4;
        int rotation = this.display.getRotation();
        if (rotation != 0) {
            int i2 = 129;
            if (rotation != 1) {
                i = 130;
                if (rotation != 2) {
                    if (rotation == 3) {
                        i2 = 130;
                        i = 1;
                    } else {
                        throw new IllegalStateException();
                    }
                }
            } else {
                i = 129;
                i2 = 2;
            }
            float[] fArr2 = this.tempMatrix4x4;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.tempMatrix4x4, i2, i, fArr);
        }
        SensorManager.remapCoordinateSystem(this.deviceOrientationMatrix4x4, 1, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, this.tempMatrix4x4);
        SensorManager.getOrientation(this.tempMatrix4x4, this.angles);
        float f = this.angles[2];
        Matrix.rotateM(this.deviceOrientationMatrix4x4, 0, 90.0f, 1.0f, 0.0f, 0.0f);
        float[] fArr3 = this.deviceOrientationMatrix4x4;
        if (!this.recenterMatrixComputed) {
            C4723eyd3OXAZgV.HISPj7KHQ7(this.recenterMatrix4x4, fArr3);
            this.recenterMatrixComputed = true;
        }
        float[] fArr4 = this.tempMatrix4x4;
        System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
        Matrix.multiplyMM(fArr3, 0, this.tempMatrix4x4, 0, this.recenterMatrix4x4, 0);
        float[] fArr5 = this.deviceOrientationMatrix4x4;
        for (C4708DxDJysLV5r HISPj7KHQ7 : this.listeners) {
            HISPj7KHQ7.HISPj7KHQ7(fArr5, f);
        }
    }
}
