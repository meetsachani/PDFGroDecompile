package com.grow.common.utilities.feedback.custom.compress.constraint;

import androidx.annotation.Keep;
import java.io.File;
import org.jetbrains.annotations.NotNull;

@Keep
public interface Constraint {
    boolean isSatisfied(@NotNull File file);

    @NotNull
    File satisfy(@NotNull File file);
}
