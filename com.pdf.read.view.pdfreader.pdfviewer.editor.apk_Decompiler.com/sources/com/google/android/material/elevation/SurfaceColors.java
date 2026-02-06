package com.google.android.material.elevation;

import android.content.Context;
import androidx.annotation.NonNull;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o0OoOO.C5032HISPj7KHQ7;
import oOOO0O0O.o0OoOOOO.C5043HISPj7KHQ7;

public enum SurfaceColors {
    SURFACE_0(R.dimen.m3_sys_elevation_level0),
    SURFACE_1(R.dimen.m3_sys_elevation_level1),
    SURFACE_2(R.dimen.m3_sys_elevation_level2),
    SURFACE_3(R.dimen.m3_sys_elevation_level3),
    SURFACE_4(R.dimen.m3_sys_elevation_level4),
    SURFACE_5(R.dimen.m3_sys_elevation_level5);
    
    private final int elevationResId;

    private SurfaceColors(int i) {
        this.elevationResId = i;
    }

    public static int getColorForElevation(@NonNull Context context, float f) {
        return new C5043HISPj7KHQ7(context).HISPj7KHQ7(f, C5032HISPj7KHQ7.eyd3OXAZgV(context, R.attr.colorSurface, 0));
    }

    public int getColor(@NonNull Context context) {
        return getColorForElevation(context, context.getResources().getDimension(this.elevationResId));
    }
}
