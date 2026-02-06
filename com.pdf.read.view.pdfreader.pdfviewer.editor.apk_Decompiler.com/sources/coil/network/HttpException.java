package coil.network;

import okhttp3.Response;

public final class HttpException extends RuntimeException {
    private final Response response;

    public HttpException(Response response2) {
        super("HTTP " + response2.code() + ": " + response2.message());
        this.response = response2;
    }

    public final Response getResponse() {
        return this.response;
    }
}
