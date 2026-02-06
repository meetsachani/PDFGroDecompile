package oOOO0O0O.o0oo00O0;

import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.C0372OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oo00O0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6452DxDJysLV5r {
    private final boolean mCheckViewCountable;
    @Nullable
    private final Drawable mPlaceholder;
    private final int mResize;
    private final int mSpanCount;
    @NotNull
    private final C0372OooOO0o mViewHolder;

    public C6452DxDJysLV5r(int i, Drawable drawable, boolean z, C0372OooOO0o oooOO0o, int i2) {
        C8255OooO0o0.OooOOO0(oooOO0o, "mViewHolder");
        this.mResize = i;
        this.mPlaceholder = drawable;
        this.mCheckViewCountable = z;
        this.mViewHolder = oooOO0o;
        this.mSpanCount = i2;
    }

    public final C0372OooOO0o DxDJysLV5r() {
        return this.mViewHolder;
    }

    public final boolean HISPj7KHQ7() {
        return this.mCheckViewCountable;
    }

    public final Drawable Wja3o2vx62() {
        return this.mPlaceholder;
    }

    public final int eyd3OXAZgV() {
        return this.mResize;
    }
}
