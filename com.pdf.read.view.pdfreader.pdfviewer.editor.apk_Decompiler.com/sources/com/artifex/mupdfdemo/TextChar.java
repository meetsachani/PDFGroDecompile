package com.artifex.mupdfdemo;

import android.graphics.RectF;

public class TextChar extends RectF {
    public char c;

    public TextChar(float f, float f2, float f3, float f4, char c2) {
        super(f, f2, f3, f4);
        this.c = c2;
    }
}
