package com.facebook.bolts;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AppLink {
    @NotNull
    private final Uri sourceUrl;
    @NotNull
    private final List<Target> targets;
    @NotNull
    private final Uri webUrl;

    public static final class Target {
        @NotNull
        private final String appName;
        @NotNull
        private final String className;
        @NotNull
        private final String packageName;
        @NotNull
        private final Uri url;

        public Target(@NotNull String str, @NotNull String str2, @NotNull Uri uri, @NotNull String str3) {
            C8255OooO0o0.OooOOO0(str, "packageName");
            C8255OooO0o0.OooOOO0(str2, "className");
            C8255OooO0o0.OooOOO0(uri, "url");
            C8255OooO0o0.OooOOO0(str3, "appName");
            this.packageName = str;
            this.className = str2;
            this.url = uri;
            this.appName = str3;
        }

        @NotNull
        public final String getAppName() {
            return this.appName;
        }

        @NotNull
        public final String getClassName() {
            return this.className;
        }

        @NotNull
        public final String getPackageName() {
            return this.packageName;
        }

        @NotNull
        public final Uri getUrl() {
            return this.url;
        }
    }

    public AppLink(@NotNull Uri uri, @Nullable List<Target> list, @NotNull Uri uri2) {
        C8255OooO0o0.OooOOO0(uri, "sourceUrl");
        C8255OooO0o0.OooOOO0(uri2, "webUrl");
        this.sourceUrl = uri;
        this.webUrl = uri2;
        this.targets = list == null ? EmptyList.INSTANCE : list;
    }

    @NotNull
    public final Uri getSourceUrl() {
        return this.sourceUrl;
    }

    @NotNull
    public final List<Target> getTargets() {
        List<Target> unmodifiableList = Collections.unmodifiableList(this.targets);
        C8255OooO0o0.OooOO0o(unmodifiableList, "unmodifiableList(field)");
        return unmodifiableList;
    }

    @NotNull
    public final Uri getWebUrl() {
        return this.webUrl;
    }
}
