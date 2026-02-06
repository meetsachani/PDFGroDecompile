package oOOO0O0O.oOOOOo0o;

import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: oOOO0O0O.oOOOOo0o.Oooo0oO  reason: case insensitive filesystem */
public final class C9290Oooo0oO<T> {
    private final T body;
    private final ResponseBody errorBody;
    private final Response rawResponse;

    public C9290Oooo0oO(Response response, Object obj, ResponseBody responseBody) {
        this.rawResponse = response;
        this.body = obj;
        this.errorBody = responseBody;
    }

    public final String DxDJysLV5r() {
        return this.rawResponse.message();
    }

    public final Object HISPj7KHQ7() {
        return this.body;
    }

    public final int Wja3o2vx62() {
        return this.rawResponse.code();
    }

    public final boolean eyd3OXAZgV() {
        return this.rawResponse.isSuccessful();
    }

    public final String toString() {
        return this.rawResponse.toString();
    }
}
