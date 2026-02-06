package com.grow.common.utilities.feedback.custom.compress.constraint;

import android.graphics.Bitmap;
import androidx.annotation.Keep;
import com.artifex.mupdf.fitz.Document;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.File;
import oOOO0O0O.o0oOo0.C6340Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

@Keep
public final class DefaultConstraint implements Constraint {
    @NotNull
    private final Bitmap.CompressFormat format;
    private final int height;
    private boolean isResolved;
    private final int quality;
    private final int width;

    public DefaultConstraint() {
        this(0, 0, (Bitmap.CompressFormat) null, 0, 15, (C8263OyIbF7L6XB) null);
    }

    public boolean isSatisfied(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "imageFile");
        return this.isResolved;
    }

    @NotNull
    public File satisfy(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "imageFile");
        File cWbN6pumKk = C6340Wja3o2vx62.cWbN6pumKk(file, C6340Wja3o2vx62.BsUTWEAMAI(file, C6340Wja3o2vx62.DxDJysLV5r(file, this.width, this.height)), this.format, this.quality);
        this.isResolved = true;
        return cWbN6pumKk;
    }

    public DefaultConstraint(int i, int i2, @NotNull Bitmap.CompressFormat compressFormat, int i3) {
        C8255OooO0o0.OooOOO0(compressFormat, Document.META_FORMAT);
        this.width = i;
        this.height = i2;
        this.format = compressFormat;
        this.quality = i3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DefaultConstraint(int i, int i2, Bitmap.CompressFormat compressFormat, int i3, int i4, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i4 & 1) != 0 ? IronSourceError.ERROR_BN_INSTANCE_INIT_EXCEPTION : i, (i4 & 2) != 0 ? 816 : i2, (i4 & 4) != 0 ? Bitmap.CompressFormat.JPEG : compressFormat, (i4 & 8) != 0 ? 80 : i3);
    }
}
