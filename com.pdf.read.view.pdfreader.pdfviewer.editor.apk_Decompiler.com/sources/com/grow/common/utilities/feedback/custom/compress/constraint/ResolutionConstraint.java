package com.grow.common.utilities.feedback.custom.compress.constraint;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.Keep;
import java.io.File;
import oOOO0O0O.o0oOo0.C6340Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

@Keep
public final class ResolutionConstraint implements Constraint {
    private final int height;
    private final int width;

    public ResolutionConstraint(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    public boolean isSatisfied(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "imageFile");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        return C6340Wja3o2vx62.HISPj7KHQ7(options, this.width, this.height) <= 1;
    }

    @NotNull
    public File satisfy(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "imageFile");
        return C6340Wja3o2vx62.SJowARcXwM(file, C6340Wja3o2vx62.BsUTWEAMAI(file, C6340Wja3o2vx62.DxDJysLV5r(file, this.width, this.height)), (Bitmap.CompressFormat) null, 0, 12);
    }
}
