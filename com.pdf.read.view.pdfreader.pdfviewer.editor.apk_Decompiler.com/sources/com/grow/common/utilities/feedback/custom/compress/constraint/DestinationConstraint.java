package com.grow.common.utilities.feedback.custom.compress.constraint;

import androidx.annotation.Keep;
import java.io.File;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

@Keep
public final class DestinationConstraint implements Constraint {
    @NotNull
    private final File destination;

    public DestinationConstraint(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "destination");
        this.destination = file;
    }

    public boolean isSatisfied(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "imageFile");
        return C8255OooO0o0.OooO0o(file.getAbsolutePath(), this.destination.getAbsolutePath());
    }

    @NotNull
    public File satisfy(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "imageFile");
        File file2 = this.destination;
        OyIbF7L6XB.Oooo00O(file, file2);
        return file2;
    }
}
