package com.ironsource;

import org.jetbrains.annotations.NotNull;

public interface zu {

    public static final class a {
        private boolean a;

        public final void a() {
            this.a = true;
        }

        public final boolean b() {
            return this.a;
        }
    }

    @NotNull
    a a(@NotNull Runnable runnable, long j);
}
