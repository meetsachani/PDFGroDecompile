package oOOO0O0O.o0OOo0O;

import android.media.MediaFormat;
import androidx.annotation.Nullable;
import oOOO0O0O.o0Oo0OoO.C4686OooO0OO;
import oOOO0O0O.o0Oo0oOo.C4709HISPj7KHQ7;
import oOOO0O0O.o0Oo0oOo.C4714OooO0o;

/* renamed from: oOOO0O0O.o0OOo0O.OooOo0  reason: case insensitive filesystem */
public final class C4157OooOo0 implements C4686OooO0OO, C4709HISPj7KHQ7, C4210o0ooOoO {
    @Nullable
    private C4709HISPj7KHQ7 cameraMotionListener;
    @Nullable
    private C4709HISPj7KHQ7 internalCameraMotionListener;
    @Nullable
    private C4686OooO0OO internalVideoFrameMetadataListener;
    @Nullable
    private C4686OooO0OO videoFrameMetadataListener;

    public final void DxDJysLV5r() {
        C4709HISPj7KHQ7 hISPj7KHQ7 = this.internalCameraMotionListener;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.DxDJysLV5r();
        }
        C4709HISPj7KHQ7 hISPj7KHQ72 = this.cameraMotionListener;
        if (hISPj7KHQ72 != null) {
            hISPj7KHQ72.DxDJysLV5r();
        }
    }

    public final void HISPj7KHQ7(float[] fArr, long j) {
        C4709HISPj7KHQ7 hISPj7KHQ7 = this.internalCameraMotionListener;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.HISPj7KHQ7(fArr, j);
        }
        C4709HISPj7KHQ7 hISPj7KHQ72 = this.cameraMotionListener;
        if (hISPj7KHQ72 != null) {
            hISPj7KHQ72.HISPj7KHQ7(fArr, j);
        }
    }

    public final void eyd3OXAZgV(long j, long j2, Oooo000 oooo000, MediaFormat mediaFormat) {
        C4686OooO0OO oooO0OO = this.internalVideoFrameMetadataListener;
        if (oooO0OO != null) {
            oooO0OO.eyd3OXAZgV(j, j2, oooo000, mediaFormat);
        }
        C4686OooO0OO oooO0OO2 = this.videoFrameMetadataListener;
        if (oooO0OO2 != null) {
            oooO0OO2.eyd3OXAZgV(j, j2, oooo000, mediaFormat);
        }
    }

    public final void handleMessage(int i, Object obj) {
        if (i == 7) {
            this.videoFrameMetadataListener = (C4686OooO0OO) obj;
        } else if (i == 8) {
            this.cameraMotionListener = (C4709HISPj7KHQ7) obj;
        } else if (i == 10000) {
            C4714OooO0o oooO0o = (C4714OooO0o) obj;
            if (oooO0o == null) {
                this.internalVideoFrameMetadataListener = null;
                this.internalCameraMotionListener = null;
                return;
            }
            this.internalVideoFrameMetadataListener = oooO0o.getVideoFrameMetadataListener();
            this.internalCameraMotionListener = oooO0o.getCameraMotionListener();
        }
    }
}
