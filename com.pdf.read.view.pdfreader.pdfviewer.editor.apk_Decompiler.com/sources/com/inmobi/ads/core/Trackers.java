package com.inmobi.ads.core;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

@Keep
public final class Trackers {
    @NotNull
    private final List<String> imExts;
    @NotNull
    private final String type = "";
    @NotNull
    private final List<String> url;

    public Trackers() {
        EmptyList emptyList = EmptyList.INSTANCE;
        this.imExts = emptyList;
        this.url = emptyList;
    }

    @NotNull
    public final List<String> getImExts() {
        return this.imExts;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final List<String> getUrl() {
        return this.url;
    }
}
