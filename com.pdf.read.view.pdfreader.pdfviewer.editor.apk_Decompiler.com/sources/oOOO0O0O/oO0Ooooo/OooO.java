package oOOO0O0O.oO0OoooO;

import com.vungle.ads.internal.network.HttpMethod;
import java.util.Map;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooO {
    @NotNull
    public static final C8045OooO0oo Companion = new C8045OooO0oo((C8263OyIbF7L6XB) null);
    private static final int PRIORITY_MAX_RETRY_COUNT = 3;
    private static final int REGULAR_MAX_RETRY_COUNT = 5;
    @Nullable
    private final String body;
    @Nullable
    private final Map<String, String> headers;
    @Nullable
    private final C7753OooO0oO logEntry;
    @NotNull
    private final HttpMethod method;
    @Nullable
    private final Boolean priorityRetry;
    private final int priorityRetryCount;
    private final boolean regularRetry;
    private final int regularRetryCount;
    @Nullable
    private final String tpatKey;
    @NotNull
    private final String url;

    public /* synthetic */ OooO(String str, HttpMethod httpMethod, Map map, String str2, Boolean bool, int i, boolean z, int i2, String str3, C7753OooO0oO oooO0oO, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, httpMethod, map, str2, bool, i, z, i2, str3, oooO0oO);
    }

    @Nullable
    public final String getBody() {
        return this.body;
    }

    @Nullable
    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    @Nullable
    public final C7753OooO0oO getLogEntry() {
        return this.logEntry;
    }

    @NotNull
    public final HttpMethod getMethod() {
        return this.method;
    }

    @Nullable
    public final Boolean getPriorityRetry() {
        return this.priorityRetry;
    }

    public final int getPriorityRetryCount() {
        return this.priorityRetryCount;
    }

    public final boolean getRegularRetry() {
        return this.regularRetry;
    }

    public final int getRegularRetryCount() {
        return this.regularRetryCount;
    }

    @Nullable
    public final String getTpatKey() {
        return this.tpatKey;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    private OooO(String str, HttpMethod httpMethod, Map<String, String> map, String str2, Boolean bool, int i, boolean z, int i2, String str3, C7753OooO0oO oooO0oO) {
        this.url = str;
        this.method = httpMethod;
        this.headers = map;
        this.body = str2;
        this.priorityRetry = bool;
        this.priorityRetryCount = i;
        this.regularRetry = z;
        this.regularRetryCount = i2;
        this.tpatKey = str3;
        this.logEntry = oooO0oO;
    }
}
