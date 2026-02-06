package com.artifex.mupdfdemo;

import android.graphics.RectF;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class LinkInfo {
    @NotNull
    public final RectF rect;

    public LinkInfo(float f, float f2, float f3, float f4) {
        this.rect = new RectF(f, f2, f3, f4);
    }

    public void acceptVisitor(@Nullable LinkInfoVisitor linkInfoVisitor) {
    }
}
