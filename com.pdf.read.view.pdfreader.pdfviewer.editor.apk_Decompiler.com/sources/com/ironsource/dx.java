package com.ironsource;

import android.graphics.Rect;
import android.view.View;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class dx {
    public static final boolean a(@NotNull View view, @NotNull Rect rect) {
        C8255OooO0o0.OooOOO0(view, "<this>");
        C8255OooO0o0.OooOOO0(rect, "rect");
        return view.isShown() && view.hasWindowFocus() && view.getGlobalVisibleRect(rect);
    }
}
