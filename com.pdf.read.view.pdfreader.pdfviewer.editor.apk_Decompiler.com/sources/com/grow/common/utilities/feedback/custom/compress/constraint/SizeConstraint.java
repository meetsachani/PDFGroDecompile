package com.grow.common.utilities.feedback.custom.compress.constraint;

import android.graphics.Bitmap;
import androidx.annotation.Keep;
import java.io.File;
import oOOO0O0O.o0oOo0.C6340Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

@Keep
public final class SizeConstraint implements Constraint {
    private int iteration;
    private final long maxFileSize;
    private final int maxIteration;
    private final int minQuality;
    private final int stepSize;

    public SizeConstraint(long j, int i, int i2, int i3) {
        this.maxFileSize = j;
        this.stepSize = i;
        this.maxIteration = i2;
        this.minQuality = i3;
    }

    public boolean isSatisfied(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "imageFile");
        return file.length() <= this.maxFileSize || this.iteration >= this.maxIteration;
    }

    @NotNull
    public File satisfy(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "imageFile");
        this.iteration++;
        Bitmap R7N8DF4OVS = C6340Wja3o2vx62.R7N8DF4OVS(file);
        int i = 100 - (this.iteration * this.stepSize);
        Integer valueOf = Integer.valueOf(i);
        int i2 = this.minQuality;
        if (i < i2) {
            valueOf = null;
        }
        if (valueOf != null) {
            i2 = valueOf.intValue();
        }
        return C6340Wja3o2vx62.SJowARcXwM(file, R7N8DF4OVS, (Bitmap.CompressFormat) null, i2, 4);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SizeConstraint(long j, int i, int i2, int i3, int i4, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(j, (i4 & 2) != 0 ? 10 : i, (i4 & 4) != 0 ? 10 : i2, (i4 & 8) != 0 ? 10 : i3);
    }
}
