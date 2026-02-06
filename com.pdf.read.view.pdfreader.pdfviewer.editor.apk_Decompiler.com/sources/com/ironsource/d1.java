package com.ironsource;

import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public interface d1 {
    void a(@NotNull String str, @NotNull String str2);

    void a(@NotNull HashMap<String, String> hashMap);

    void b(@NotNull String str, @NotNull String str2);

    @NotNull
    Map<String, String> get();
}
