package com.grow.common.utilities.feedback.custom.compress.constraint;

import androidx.annotation.Keep;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ResolutionConstraintKt {
    @Keep
    public static final void resolution(@NotNull Compression compression, int i, int i2) {
        C8255OooO0o0.OooOOO0(compression, "<this>");
        compression.constraint(new ResolutionConstraint(i, i2));
    }
}
