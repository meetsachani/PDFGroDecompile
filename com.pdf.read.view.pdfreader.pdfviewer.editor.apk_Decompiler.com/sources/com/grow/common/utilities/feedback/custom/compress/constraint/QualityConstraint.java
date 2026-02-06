package com.grow.common.utilities.feedback.custom.compress.constraint;

import android.graphics.Bitmap;
import androidx.annotation.Keep;
import java.io.File;
import oOOO0O0O.o0oOo0.C6340Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

@Keep
public final class QualityConstraint implements Constraint {
    private boolean isResolved;
    private final int quality;

    public QualityConstraint(int i) {
        this.quality = i;
    }

    public boolean isSatisfied(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "imageFile");
        return this.isResolved;
    }

    @NotNull
    public File satisfy(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "imageFile");
        File SJowARcXwM = C6340Wja3o2vx62.SJowARcXwM(file, C6340Wja3o2vx62.R7N8DF4OVS(file), (Bitmap.CompressFormat) null, this.quality, 4);
        this.isResolved = true;
        return SJowARcXwM;
    }
}
