package com.artifex.mupdfdemo;

import android.graphics.RectF;

public class TextWord extends RectF {
    public String w = "";

    public void Add(TextChar textChar) {
        super.union(textChar);
        this.w = this.w.concat(String.valueOf(textChar.c));
    }
}
