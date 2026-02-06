package oOOO0O0O.oO0OoooO;

import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooO0o {
    @NotNull
    public static final C8043OooO0o0 Companion = new C8043OooO0o0((C8263OyIbF7L6XB) null);
    @Nullable
    private final Object body;
    @Nullable
    private final ResponseBody errorBody;
    @NotNull
    private final Response rawResponse;

    public /* synthetic */ OooO0o(Response response, Object obj, ResponseBody responseBody, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(response, obj, responseBody);
    }

    @Nullable
    public final Object body() {
        return this.body;
    }

    public final int code() {
        return this.rawResponse.code();
    }

    @Nullable
    public final ResponseBody errorBody() {
        return this.errorBody;
    }

    @NotNull
    public final Headers headers() {
        return this.rawResponse.headers();
    }

    public final boolean isSuccessful() {
        return this.rawResponse.isSuccessful();
    }

    @NotNull
    public final String message() {
        return this.rawResponse.message();
    }

    @NotNull
    public final Response raw() {
        return this.rawResponse;
    }

    @NotNull
    public String toString() {
        return this.rawResponse.toString();
    }

    private OooO0o(Response response, Object obj, ResponseBody responseBody) {
        this.rawResponse = response;
        this.body = obj;
        this.errorBody = responseBody;
    }
}
