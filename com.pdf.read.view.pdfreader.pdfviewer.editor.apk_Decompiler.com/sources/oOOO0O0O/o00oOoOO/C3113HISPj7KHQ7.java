package oOOO0O0O.o00oOOOo;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.decode.DataSource;

/* renamed from: oOOO0O0O.o00oOOOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3113HISPj7KHQ7 {
    private final DataSource dataSource;
    private final String diskCacheKey;
    private final Drawable drawable;
    private final boolean isSampled;

    public C3113HISPj7KHQ7(Drawable drawable2, boolean z, DataSource dataSource2, String str) {
        this.drawable = drawable2;
        this.isSampled = z;
        this.dataSource = dataSource2;
        this.diskCacheKey = str;
    }

    public static C3113HISPj7KHQ7 HISPj7KHQ7(C3113HISPj7KHQ7 hISPj7KHQ7, BitmapDrawable bitmapDrawable) {
        boolean z = hISPj7KHQ7.isSampled;
        DataSource dataSource2 = hISPj7KHQ7.dataSource;
        String str = hISPj7KHQ7.diskCacheKey;
        hISPj7KHQ7.getClass();
        return new C3113HISPj7KHQ7(bitmapDrawable, z, dataSource2, str);
    }

    public final boolean BsUTWEAMAI() {
        return this.isSampled;
    }

    public final Drawable DxDJysLV5r() {
        return this.drawable;
    }

    public final DataSource Wja3o2vx62() {
        return this.dataSource;
    }

    public final String eyd3OXAZgV() {
        return this.diskCacheKey;
    }
}
