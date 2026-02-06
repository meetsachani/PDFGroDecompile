package com.facebook.internal.logging.dumpsys;

import java.io.PrintWriter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface EndToEndDumper {
    @NotNull
    public static final Companion Companion = Companion.HISPj7KHQ7;

    public static final class Companion {
        public static final /* synthetic */ Companion HISPj7KHQ7 = new Object();
        @Nullable
        private static EndToEndDumper instance;

        @Nullable
        public final EndToEndDumper getInstance() {
            return instance;
        }

        public final void setInstance(@Nullable EndToEndDumper endToEndDumper) {
            instance = endToEndDumper;
        }
    }

    boolean maybeDump(@NotNull String str, @NotNull PrintWriter printWriter, @Nullable String[] strArr);
}
