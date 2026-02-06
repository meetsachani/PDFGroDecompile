package com.artifex.mupdfdemo;

import org.jetbrains.annotations.Nullable;

public interface TextProcessor {
    void onEndLine();

    void onStartLine();

    void onWord(@Nullable TextWord textWord);
}
