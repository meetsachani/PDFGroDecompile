package com.grow.common.utilities.feedback.custom.compress.constraint;

import android.graphics.Bitmap;
import androidx.annotation.Keep;
import com.artifex.mupdf.fitz.Document;
import java.io.File;
import oOOO0O0O.o0oOo0.C6340Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

@Keep
public final class FormatConstraint implements Constraint {
    @NotNull
    private final Bitmap.CompressFormat format;

    public FormatConstraint(@NotNull Bitmap.CompressFormat compressFormat) {
        C8255OooO0o0.OooOOO0(compressFormat, Document.META_FORMAT);
        this.format = compressFormat;
    }

    public boolean isSatisfied(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "imageFile");
        return this.format == C6340Wja3o2vx62.Wja3o2vx62(file);
    }

    @NotNull
    public File satisfy(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "imageFile");
        return C6340Wja3o2vx62.SJowARcXwM(file, C6340Wja3o2vx62.R7N8DF4OVS(file), this.format, 0, 8);
    }
}
