package oOOO0O0O.o00oOoOO;

import android.widget.ImageView;
import coil.decode.DataSource;
import coil.size.Scale;

/* renamed from: oOOO0O0O.o00oOoOO.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract /* synthetic */ class C3158BsUTWEAMAI {
    public static final /* synthetic */ int[] HISPj7KHQ7;
    public static final /* synthetic */ int[] Wja3o2vx62;

    static {
        int[] iArr = new int[DataSource.values().length];
        iArr[DataSource.MEMORY_CACHE.ordinal()] = 1;
        iArr[DataSource.MEMORY.ordinal()] = 2;
        iArr[DataSource.DISK.ordinal()] = 3;
        iArr[DataSource.NETWORK.ordinal()] = 4;
        int[] iArr2 = new int[ImageView.ScaleType.values().length];
        iArr2[ImageView.ScaleType.FIT_START.ordinal()] = 1;
        iArr2[ImageView.ScaleType.FIT_CENTER.ordinal()] = 2;
        iArr2[ImageView.ScaleType.FIT_END.ordinal()] = 3;
        iArr2[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 4;
        HISPj7KHQ7 = iArr2;
        int[] iArr3 = new int[Scale.values().length];
        iArr3[Scale.FILL.ordinal()] = 1;
        iArr3[Scale.FIT.ordinal()] = 2;
        Wja3o2vx62 = iArr3;
    }
}
