package com.grow.common.utilities.feedback.custom.compress.constraint;

import androidx.annotation.Keep;
import java.io.File;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class DestinationConstraintKt {
    @Keep
    public static final void destination(@NotNull Compression compression, @NotNull File file) {
        C8255OooO0o0.OooOOO0(compression, "<this>");
        C8255OooO0o0.OooOOO0(file, "destination");
        compression.constraint(new DestinationConstraint(file));
    }
}
