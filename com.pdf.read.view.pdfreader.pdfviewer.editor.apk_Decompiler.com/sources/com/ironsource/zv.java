package com.ironsource;

import org.jetbrains.annotations.NotNull;

public interface zv {
    static /* synthetic */ void a(zv zvVar, Runnable runnable, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                j = 0;
            }
            zvVar.a(runnable, j);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postReleaseTask");
    }

    void a(@NotNull Runnable runnable);

    void a(@NotNull Runnable runnable, long j);
}
