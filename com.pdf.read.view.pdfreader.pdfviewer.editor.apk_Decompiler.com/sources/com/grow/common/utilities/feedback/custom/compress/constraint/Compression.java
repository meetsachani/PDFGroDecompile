package com.grow.common.utilities.feedback.custom.compress.constraint;

import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

@Keep
public final class Compression {
    @NotNull
    private final List<Constraint> constraints = new ArrayList();

    public final void constraint(@NotNull Constraint constraint) {
        C8255OooO0o0.OooOOO0(constraint, "constraint");
        this.constraints.add(constraint);
    }

    @NotNull
    public final List<Constraint> getConstraints$feedbackModule_release() {
        return this.constraints;
    }
}
