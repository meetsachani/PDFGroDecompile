package oOOO0O0O.o00O00o0;

import android.media.MediaFormat;
import androidx.media3.common.Wja3o2vx62;
import oOOO0O0O.o00O0Oo.C2144HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oo0oOO0.C3536OooO0oO;

/* renamed from: oOOO0O0O.o00O00o0.OooOoO0  reason: case insensitive filesystem */
public final class C1973OooOoO0 implements C3536OooO0oO, C2144HISPj7KHQ7, C2002OooooOo {
    private C2144HISPj7KHQ7 cameraMotionListener;
    private C2144HISPj7KHQ7 internalCameraMotionListener;
    private C3536OooO0oO internalVideoFrameMetadataListener;
    private C3536OooO0oO videoFrameMetadataListener;

    public final void BsUTWEAMAI(long j, long j2, Wja3o2vx62 wja3o2vx62, MediaFormat mediaFormat) {
        C3536OooO0oO oooO0oO = this.internalVideoFrameMetadataListener;
        if (oooO0oO != null) {
            ((C1973OooOoO0) oooO0oO).BsUTWEAMAI(j, j2, wja3o2vx62, mediaFormat);
        }
        C3536OooO0oO oooO0oO2 = this.videoFrameMetadataListener;
        if (oooO0oO2 != null) {
            ((C1973OooOoO0) oooO0oO2).BsUTWEAMAI(j, j2, wja3o2vx62, mediaFormat);
        }
    }

    public final void DxDJysLV5r() {
        C2144HISPj7KHQ7 hISPj7KHQ7 = this.internalCameraMotionListener;
        if (hISPj7KHQ7 != null) {
            ((C1973OooOoO0) hISPj7KHQ7).DxDJysLV5r();
        }
        C2144HISPj7KHQ7 hISPj7KHQ72 = this.cameraMotionListener;
        if (hISPj7KHQ72 != null) {
            ((C1973OooOoO0) hISPj7KHQ72).DxDJysLV5r();
        }
    }

    public final void HISPj7KHQ7(float[] fArr, long j) {
        C2144HISPj7KHQ7 hISPj7KHQ7 = this.internalCameraMotionListener;
        if (hISPj7KHQ7 != null) {
            ((C1973OooOoO0) hISPj7KHQ7).HISPj7KHQ7(fArr, j);
        }
        C2144HISPj7KHQ7 hISPj7KHQ72 = this.cameraMotionListener;
        if (hISPj7KHQ72 != null) {
            ((C1973OooOoO0) hISPj7KHQ72).HISPj7KHQ7(fArr, j);
        }
    }

    public final void handleMessage(int i, Object obj) {
        if (i == 7) {
            this.videoFrameMetadataListener = (C3536OooO0oO) obj;
        } else if (i == 8) {
            this.cameraMotionListener = (C2144HISPj7KHQ7) obj;
        } else if (i == 10000) {
            C2371HISPj7KHQ7.OooOo00(obj);
            this.internalVideoFrameMetadataListener = null;
            this.internalCameraMotionListener = null;
        }
    }
}
