package com.grow.common.utilities.feedback.custom.compress.constraint;

import android.graphics.Bitmap;
import androidx.annotation.Keep;
import com.artifex.mupdf.fitz.Document;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class FormatConstraintKt {
    @Keep
    public static final void format(@NotNull Compression compression, @NotNull Bitmap.CompressFormat compressFormat) {
        C8255OooO0o0.OooOOO0(compression, "<this>");
        C8255OooO0o0.OooOOO0(compressFormat, Document.META_FORMAT);
        compression.constraint(new FormatConstraint(compressFormat));
    }
}
