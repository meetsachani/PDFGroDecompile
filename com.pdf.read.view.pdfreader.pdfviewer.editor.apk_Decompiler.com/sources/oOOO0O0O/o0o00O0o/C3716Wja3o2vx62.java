package oOOO0O0O.o0O00o0O;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.util.Log;
import android.util.Size;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.PreferredColorSpace;
import oOOO0O0O.o0O00o0o.C3729OooO0oo;
import oOOO0O0O.o0O00o0o.C3731OooOOOo;
import oOOO0O0O.o0O00o0o.OooOO0;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;
import oOOO0O0O.o0OoO00O.C4733cWbN6pumKk;

/* renamed from: oOOO0O0O.o0O00o0O.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3716Wja3o2vx62 implements ImageDecoder.OnHeaderDecodedListener {
    private static final String TAG = "ImageDecoder";
    private final DecodeFormat decodeFormat;
    private final C3731OooOOOo hardwareConfigState = C3731OooOOOo.HISPj7KHQ7();
    private final boolean isHardwareConfigAllowed;
    private final PreferredColorSpace preferredColorSpace;
    private final int requestedHeight;
    private final int requestedWidth;
    private final C3729OooO0oo strategy;

    public C3716Wja3o2vx62(int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        this.requestedWidth = i;
        this.requestedHeight = i2;
        this.decodeFormat = (DecodeFormat) sJowARcXwM.eyd3OXAZgV(OooOO0.HISPj7KHQ7);
        this.strategy = (C3729OooO0oo) sJowARcXwM.eyd3OXAZgV(C3729OooO0oo.R7N8DF4OVS);
        C4733cWbN6pumKk cwbn6pumkk = OooOO0.DxDJysLV5r;
        this.isHardwareConfigAllowed = sJowARcXwM.eyd3OXAZgV(cwbn6pumkk) != null && ((Boolean) sJowARcXwM.eyd3OXAZgV(cwbn6pumkk)).booleanValue();
        this.preferredColorSpace = (PreferredColorSpace) sJowARcXwM.eyd3OXAZgV(OooOO0.Wja3o2vx62);
    }

    /* JADX WARNING: type inference failed for: r9v4, types: [android.graphics.ImageDecoder$OnPartialImageListener, java.lang.Object] */
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        if (this.hardwareConfigState.eyd3OXAZgV(this.requestedWidth, this.requestedHeight, this.isHardwareConfigAllowed, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.decodeFormat == DecodeFormat.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new Object());
        Size size = imageInfo.getSize();
        int i = this.requestedWidth;
        if (i == Integer.MIN_VALUE) {
            i = size.getWidth();
        }
        int i2 = this.requestedHeight;
        if (i2 == Integer.MIN_VALUE) {
            i2 = size.getHeight();
        }
        float Wja3o2vx62 = this.strategy.Wja3o2vx62(size.getWidth(), size.getHeight(), i, i2);
        int round = Math.round(((float) size.getWidth()) * Wja3o2vx62);
        int round2 = Math.round(((float) size.getHeight()) * Wja3o2vx62);
        if (Log.isLoggable(TAG, 2)) {
            Log.v(TAG, "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + round + "x" + round2 + "] scaleFactor: " + Wja3o2vx62);
        }
        imageDecoder.setTargetSize(round, round2);
        PreferredColorSpace preferredColorSpace2 = this.preferredColorSpace;
        if (preferredColorSpace2 != null) {
            imageDecoder.setTargetColorSpace(ColorSpace.get((preferredColorSpace2 != PreferredColorSpace.DISPLAY_P3 || imageInfo.getColorSpace() == null || !imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.SRGB : ColorSpace.Named.DISPLAY_P3));
        }
    }
}
