package oOOO0O0O.o0O00o0o;

import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy$SampleSizeRounding;

/* renamed from: oOOO0O0O.o0O00o0o.OooO0oO  reason: case insensitive filesystem */
public final class C3728OooO0oO extends C3729OooO0oo {
    public final /* synthetic */ int SJowARcXwM;

    public /* synthetic */ C3728OooO0oO(int i) {
        this.SJowARcXwM = i;
    }

    public final DownsampleStrategy$SampleSizeRounding HISPj7KHQ7(int i, int i2, int i3, int i4) {
        switch (this.SJowARcXwM) {
            case 0:
                return Wja3o2vx62(i, i2, i3, i4) == 1.0f ? DownsampleStrategy$SampleSizeRounding.QUALITY : C3729OooO0oo.HISPj7KHQ7.HISPj7KHQ7(i, i2, i3, i4);
            case 1:
                return DownsampleStrategy$SampleSizeRounding.QUALITY;
            case 2:
                return C3729OooO0oo.cWbN6pumKk ? DownsampleStrategy$SampleSizeRounding.QUALITY : DownsampleStrategy$SampleSizeRounding.MEMORY;
            default:
                return DownsampleStrategy$SampleSizeRounding.QUALITY;
        }
    }

    public final float Wja3o2vx62(int i, int i2, int i3, int i4) {
        switch (this.SJowARcXwM) {
            case 0:
                return Math.min(1.0f, C3729OooO0oo.HISPj7KHQ7.Wja3o2vx62(i, i2, i3, i4));
            case 1:
                return Math.max(((float) i3) / ((float) i), ((float) i4) / ((float) i2));
            case 2:
                if (C3729OooO0oo.cWbN6pumKk) {
                    return Math.min(((float) i3) / ((float) i), ((float) i4) / ((float) i2));
                }
                int max = Math.max(i2 / i4, i / i3);
                float f = 1.0f;
                if (max != 0) {
                    f = 1.0f / ((float) Integer.highestOneBit(max));
                }
                return f;
            default:
                return 1.0f;
        }
    }
}
