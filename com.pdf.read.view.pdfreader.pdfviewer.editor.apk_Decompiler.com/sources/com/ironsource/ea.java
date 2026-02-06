package com.ironsource;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ea {
    static /* synthetic */ String a(ea eaVar, String str, String str2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            return eaVar.getString(str, str2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getString");
    }

    void a(@NotNull String str);

    void a(@NotNull String str, @NotNull String str2);

    @NotNull
    Map<String, ?> allData();

    @Nullable
    String getString(@NotNull String str, @Nullable String str2);
}
