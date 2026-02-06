package oOOO0O0O.oO0OoooO;

import com.vungle.ads.internal.network.HttpMethod;
import java.util.Map;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OoooO.OooO0oO  reason: case insensitive filesystem */
public final class C8044OooO0oO {
    @Nullable
    private String body;
    @Nullable
    private Map<String, String> headers;
    @Nullable
    private C7753OooO0oO logEntry;
    @NotNull
    private HttpMethod method = HttpMethod.GET;
    @Nullable
    private Boolean priorityRetry;
    private int priorityRetryCount = 3;
    private boolean regularRetry = true;
    private int regularRetryCount = 5;
    @Nullable
    private String tpatKey;
    @NotNull
    private final String url;

    public C8044OooO0oO(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "url");
        this.url = str;
    }

    @NotNull
    public final C8044OooO0oO body(@Nullable String str) {
        this.body = str;
        return this;
    }

    @NotNull
    public final OooO build() {
        return new OooO(this.url, this.method, this.headers, this.body, this.priorityRetry, this.priorityRetryCount, this.regularRetry, this.regularRetryCount, this.tpatKey, this.logEntry, (C8263OyIbF7L6XB) null);
    }

    @NotNull
    public final C8044OooO0oO get() {
        this.method = HttpMethod.GET;
        return this;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final C8044OooO0oO headers(@Nullable Map<String, String> map) {
        this.headers = map;
        return this;
    }

    @NotNull
    public final C8044OooO0oO method(@NotNull HttpMethod httpMethod) {
        C8255OooO0o0.OooOOO0(httpMethod, "method");
        this.method = httpMethod;
        return this;
    }

    @NotNull
    public final C8044OooO0oO post() {
        this.method = HttpMethod.POST;
        return this;
    }

    @NotNull
    public final C8044OooO0oO priorityRetry(boolean z) {
        this.priorityRetry = Boolean.valueOf(z);
        return this;
    }

    @NotNull
    public final C8044OooO0oO priorityRetryCount(int i) {
        this.priorityRetryCount = i;
        return this;
    }

    @NotNull
    public final C8044OooO0oO regularRetry(boolean z) {
        this.regularRetry = z;
        return this;
    }

    @NotNull
    public final C8044OooO0oO regularRetryCount(int i) {
        this.regularRetryCount = i;
        return this;
    }

    @NotNull
    public final C8044OooO0oO tpatKey(@Nullable String str) {
        this.tpatKey = str;
        return this;
    }

    @NotNull
    public final C8044OooO0oO withLogEntry(@Nullable C7753OooO0oO oooO0oO) {
        this.logEntry = oooO0oO;
        return this;
    }
}
