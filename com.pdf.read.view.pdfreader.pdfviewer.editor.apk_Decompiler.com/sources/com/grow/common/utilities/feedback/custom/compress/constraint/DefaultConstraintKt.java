package com.grow.common.utilities.feedback.custom.compress.constraint;

import android.graphics.Bitmap;
import androidx.annotation.Keep;
import com.artifex.mupdf.fitz.Document;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class DefaultConstraintKt {
    @Keep
    /* renamed from: default  reason: not valid java name */
    public static final void m269default(@NotNull Compression compression, int i, int i2, @NotNull Bitmap.CompressFormat compressFormat, int i3) {
        C8255OooO0o0.OooOOO0(compression, "<this>");
        C8255OooO0o0.OooOOO0(compressFormat, Document.META_FORMAT);
        compression.constraint(new DefaultConstraint(i, i2, compressFormat, i3));
    }
}
