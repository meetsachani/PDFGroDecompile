package com.vungle.ads.internal.task;

import org.jetbrains.annotations.Nullable;

public final class UnknownTagException extends Exception {
    public UnknownTagException(@Nullable String str) {
        super(str);
    }
}
