package com.facebook;

import org.jetbrains.annotations.Nullable;

public interface RequestOutputStream {
    void setCurrentRequest(@Nullable GraphRequest graphRequest);
}
