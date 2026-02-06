package com.grow.common.utilities.feedback.custom.compress.constraint;

import androidx.annotation.Keep;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class SizeConstraintKt {
    @Keep
    public static final void size(@NotNull Compression compression, long j, int i, int i2) {
        C8255OooO0o0.OooOOO0(compression, "<this>");
        compression.constraint(new SizeConstraint(j, i, i2, 0, 8, (C8263OyIbF7L6XB) null));
    }
}
