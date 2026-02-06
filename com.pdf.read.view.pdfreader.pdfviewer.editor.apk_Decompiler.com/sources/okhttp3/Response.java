package okhttp3;

import com.ironsource.d9;
import com.ironsource.qt;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oO0oooOO.C8794OooOoOO;
import okhttp3.Headers;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.http.HttpHeaders;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Response implements Closeable {
    @Nullable
    private final ResponseBody body;
    @Nullable
    private final Response cacheResponse;
    private final int code;
    @Nullable
    private final Exchange exchange;
    @Nullable
    private final Handshake handshake;
    @NotNull
    private final Headers headers;
    @Nullable
    private CacheControl lazyCacheControl;
    @NotNull
    private final String message;
    @Nullable
    private final Response networkResponse;
    @Nullable
    private final Response priorResponse;
    @NotNull
    private final Protocol protocol;
    private final long receivedResponseAtMillis;
    @NotNull
    private final Request request;
    private final long sentRequestAtMillis;

    public Response(@NotNull Request request2, @NotNull Protocol protocol2, @NotNull String str, int i, @Nullable Handshake handshake2, @NotNull Headers headers2, @Nullable ResponseBody responseBody, @Nullable Response response, @Nullable Response response2, @Nullable Response response3, long j, long j2, @Nullable Exchange exchange2) {
        C8255OooO0o0.OooOOO0(request2, "request");
        C8255OooO0o0.OooOOO0(protocol2, d9.i.C);
        C8255OooO0o0.OooOOO0(str, "message");
        C8255OooO0o0.OooOOO0(headers2, "headers");
        this.request = request2;
        this.protocol = protocol2;
        this.message = str;
        this.code = i;
        this.handshake = handshake2;
        this.headers = headers2;
        this.body = responseBody;
        this.networkResponse = response;
        this.cacheResponse = response2;
        this.priorResponse = response3;
        this.sentRequestAtMillis = j;
        this.receivedResponseAtMillis = j2;
        this.exchange = exchange2;
    }

    public static /* synthetic */ String header$default(Response response, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return response.header(str, str2);
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_body  reason: not valid java name */
    public final ResponseBody m4574deprecated_body() {
        return this.body;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_cacheControl  reason: not valid java name */
    public final CacheControl m4575deprecated_cacheControl() {
        return cacheControl();
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_cacheResponse  reason: not valid java name */
    public final Response m4576deprecated_cacheResponse() {
        return this.cacheResponse;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_code  reason: not valid java name */
    public final int m4577deprecated_code() {
        return this.code;
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_handshake  reason: not valid java name */
    public final Handshake m4578deprecated_handshake() {
        return this.handshake;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_headers  reason: not valid java name */
    public final Headers m4579deprecated_headers() {
        return this.headers;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_message  reason: not valid java name */
    public final String m4580deprecated_message() {
        return this.message;
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_networkResponse  reason: not valid java name */
    public final Response m4581deprecated_networkResponse() {
        return this.networkResponse;
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_priorResponse  reason: not valid java name */
    public final Response m4582deprecated_priorResponse() {
        return this.priorResponse;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_protocol  reason: not valid java name */
    public final Protocol m4583deprecated_protocol() {
        return this.protocol;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_receivedResponseAtMillis  reason: not valid java name */
    public final long m4584deprecated_receivedResponseAtMillis() {
        return this.receivedResponseAtMillis;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_request  reason: not valid java name */
    public final Request m4585deprecated_request() {
        return this.request;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_sentRequestAtMillis  reason: not valid java name */
    public final long m4586deprecated_sentRequestAtMillis() {
        return this.sentRequestAtMillis;
    }

    @Nullable
    public final ResponseBody body() {
        return this.body;
    }

    @NotNull
    public final CacheControl cacheControl() {
        CacheControl cacheControl = this.lazyCacheControl;
        if (cacheControl != null) {
            return cacheControl;
        }
        CacheControl parse = CacheControl.Companion.parse(this.headers);
        this.lazyCacheControl = parse;
        return parse;
    }

    @Nullable
    public final Response cacheResponse() {
        return this.cacheResponse;
    }

    @NotNull
    public final List<Challenge> challenges() {
        String str;
        Headers headers2 = this.headers;
        int i = this.code;
        if (i == 401) {
            str = "WWW-Authenticate";
        } else if (i != 407) {
            return EmptyList.INSTANCE;
        } else {
            str = "Proxy-Authenticate";
        }
        return HttpHeaders.parseChallenges(headers2, str);
    }

    public void close() {
        ResponseBody responseBody = this.body;
        if (responseBody != null) {
            responseBody.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
    }

    public final int code() {
        return this.code;
    }

    @Nullable
    public final Exchange exchange() {
        return this.exchange;
    }

    @Nullable
    public final Handshake handshake() {
        return this.handshake;
    }

    @Nullable
    public final String header(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        return header$default(this, str, (String) null, 2, (Object) null);
    }

    @NotNull
    public final Headers headers() {
        return this.headers;
    }

    public final boolean isRedirect() {
        int i = this.code;
        if (!(i == 307 || i == 308)) {
            switch (i) {
                case NOTICE_VALUE:
                case MRAID_ERROR_VALUE:
                case INVALID_IFA_STATUS_VALUE:
                case 303:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    public final boolean isSuccessful() {
        int i = this.code;
        return 200 <= i && i < 300;
    }

    @NotNull
    public final String message() {
        return this.message;
    }

    @Nullable
    public final Response networkResponse() {
        return this.networkResponse;
    }

    @NotNull
    public final Builder newBuilder() {
        return new Builder(this);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, oOOO0O0O.oO0oooOO.OooO0O0, java.lang.Object] */
    @NotNull
    public final ResponseBody peekBody(long j) throws IOException {
        ResponseBody responseBody = this.body;
        C8255OooO0o0.OooOO0(responseBody);
        C8794OooOoOO peek = responseBody.source().peek();
        ? obj = new Object();
        peek.request(j);
        long min = Math.min(j, peek.o0000OO.o000oOoO());
        while (min > 0) {
            long read = peek.read(obj, min);
            if (read != -1) {
                min -= read;
            } else {
                throw new EOFException();
            }
        }
        return ResponseBody.Companion.create((C8770OooO0O0) obj, this.body.contentType(), obj.o000oOoO());
    }

    @Nullable
    public final Response priorResponse() {
        return this.priorResponse;
    }

    @NotNull
    public final Protocol protocol() {
        return this.protocol;
    }

    public final long receivedResponseAtMillis() {
        return this.receivedResponseAtMillis;
    }

    @NotNull
    public final Request request() {
        return this.request;
    }

    public final long sentRequestAtMillis() {
        return this.sentRequestAtMillis;
    }

    @NotNull
    public String toString() {
        return "Response{protocol=" + this.protocol + ", code=" + this.code + ", message=" + this.message + ", url=" + this.request.url() + '}';
    }

    @NotNull
    public final Headers trailers() throws IOException {
        Exchange exchange2 = this.exchange;
        if (exchange2 != null) {
            return exchange2.trailers();
        }
        throw new IllegalStateException("trailers not available".toString());
    }

    @Nullable
    public final String header(@NotNull String str, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(str, "name");
        String str3 = this.headers.get(str);
        return str3 == null ? str2 : str3;
    }

    @NotNull
    public final List<String> headers(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        return this.headers.values(str);
    }

    public static class Builder {
        @Nullable
        private ResponseBody body;
        @Nullable
        private Response cacheResponse;
        private int code;
        @Nullable
        private Exchange exchange;
        @Nullable
        private Handshake handshake;
        @NotNull
        private Headers.Builder headers;
        @Nullable
        private String message;
        @Nullable
        private Response networkResponse;
        @Nullable
        private Response priorResponse;
        @Nullable
        private Protocol protocol;
        private long receivedResponseAtMillis;
        @Nullable
        private Request request;
        private long sentRequestAtMillis;

        public Builder() {
            this.code = -1;
            this.headers = new Headers.Builder();
        }

        private final void checkPriorResponse(Response response) {
            if (response != null && response.body() != null) {
                throw new IllegalArgumentException("priorResponse.body != null".toString());
            }
        }

        private final void checkSupportResponse(String str, Response response) {
            if (response != null) {
                if (response.body() != null) {
                    throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(".body != null", str).toString());
                } else if (response.networkResponse() != null) {
                    throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(".networkResponse != null", str).toString());
                } else if (response.cacheResponse() != null) {
                    throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(".cacheResponse != null", str).toString());
                } else if (response.priorResponse() != null) {
                    throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(".priorResponse != null", str).toString());
                }
            }
        }

        @NotNull
        public Builder addHeader(@NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(str, "name");
            C8255OooO0o0.OooOOO0(str2, "value");
            getHeaders$okhttp().add(str, str2);
            return this;
        }

        @NotNull
        public Builder body(@Nullable ResponseBody responseBody) {
            setBody$okhttp(responseBody);
            return this;
        }

        @NotNull
        public Response build() {
            int i = this.code;
            if (i >= 0) {
                Request request2 = this.request;
                if (request2 != null) {
                    Protocol protocol2 = this.protocol;
                    if (protocol2 != null) {
                        String str = this.message;
                        if (str != null) {
                            return new Response(request2, protocol2, str, i, this.handshake, this.headers.build(), this.body, this.networkResponse, this.cacheResponse, this.priorResponse, this.sentRequestAtMillis, this.receivedResponseAtMillis, this.exchange);
                        }
                        throw new IllegalStateException("message == null".toString());
                    }
                    throw new IllegalStateException("protocol == null".toString());
                }
                throw new IllegalStateException("request == null".toString());
            }
            throw new IllegalStateException(C8255OooO0o0.OoooOoO(Integer.valueOf(getCode$okhttp()), "code < 0: ").toString());
        }

        @NotNull
        public Builder cacheResponse(@Nullable Response response) {
            checkSupportResponse("cacheResponse", response);
            setCacheResponse$okhttp(response);
            return this;
        }

        @NotNull
        public Builder code(int i) {
            setCode$okhttp(i);
            return this;
        }

        @Nullable
        public final ResponseBody getBody$okhttp() {
            return this.body;
        }

        @Nullable
        public final Response getCacheResponse$okhttp() {
            return this.cacheResponse;
        }

        public final int getCode$okhttp() {
            return this.code;
        }

        @Nullable
        public final Exchange getExchange$okhttp() {
            return this.exchange;
        }

        @Nullable
        public final Handshake getHandshake$okhttp() {
            return this.handshake;
        }

        @NotNull
        public final Headers.Builder getHeaders$okhttp() {
            return this.headers;
        }

        @Nullable
        public final String getMessage$okhttp() {
            return this.message;
        }

        @Nullable
        public final Response getNetworkResponse$okhttp() {
            return this.networkResponse;
        }

        @Nullable
        public final Response getPriorResponse$okhttp() {
            return this.priorResponse;
        }

        @Nullable
        public final Protocol getProtocol$okhttp() {
            return this.protocol;
        }

        public final long getReceivedResponseAtMillis$okhttp() {
            return this.receivedResponseAtMillis;
        }

        @Nullable
        public final Request getRequest$okhttp() {
            return this.request;
        }

        public final long getSentRequestAtMillis$okhttp() {
            return this.sentRequestAtMillis;
        }

        @NotNull
        public Builder handshake(@Nullable Handshake handshake2) {
            setHandshake$okhttp(handshake2);
            return this;
        }

        @NotNull
        public Builder header(@NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(str, "name");
            C8255OooO0o0.OooOOO0(str2, "value");
            getHeaders$okhttp().set(str, str2);
            return this;
        }

        @NotNull
        public Builder headers(@NotNull Headers headers2) {
            C8255OooO0o0.OooOOO0(headers2, "headers");
            setHeaders$okhttp(headers2.newBuilder());
            return this;
        }

        public final void initExchange$okhttp(@NotNull Exchange exchange2) {
            C8255OooO0o0.OooOOO0(exchange2, "deferredTrailers");
            this.exchange = exchange2;
        }

        @NotNull
        public Builder message(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "message");
            setMessage$okhttp(str);
            return this;
        }

        @NotNull
        public Builder networkResponse(@Nullable Response response) {
            checkSupportResponse("networkResponse", response);
            setNetworkResponse$okhttp(response);
            return this;
        }

        @NotNull
        public Builder priorResponse(@Nullable Response response) {
            checkPriorResponse(response);
            setPriorResponse$okhttp(response);
            return this;
        }

        @NotNull
        public Builder protocol(@NotNull Protocol protocol2) {
            C8255OooO0o0.OooOOO0(protocol2, d9.i.C);
            setProtocol$okhttp(protocol2);
            return this;
        }

        @NotNull
        public Builder receivedResponseAtMillis(long j) {
            setReceivedResponseAtMillis$okhttp(j);
            return this;
        }

        @NotNull
        public Builder removeHeader(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "name");
            getHeaders$okhttp().removeAll(str);
            return this;
        }

        @NotNull
        public Builder request(@NotNull Request request2) {
            C8255OooO0o0.OooOOO0(request2, "request");
            setRequest$okhttp(request2);
            return this;
        }

        @NotNull
        public Builder sentRequestAtMillis(long j) {
            setSentRequestAtMillis$okhttp(j);
            return this;
        }

        public final void setBody$okhttp(@Nullable ResponseBody responseBody) {
            this.body = responseBody;
        }

        public final void setCacheResponse$okhttp(@Nullable Response response) {
            this.cacheResponse = response;
        }

        public final void setCode$okhttp(int i) {
            this.code = i;
        }

        public final void setExchange$okhttp(@Nullable Exchange exchange2) {
            this.exchange = exchange2;
        }

        public final void setHandshake$okhttp(@Nullable Handshake handshake2) {
            this.handshake = handshake2;
        }

        public final void setHeaders$okhttp(@NotNull Headers.Builder builder) {
            C8255OooO0o0.OooOOO0(builder, "<set-?>");
            this.headers = builder;
        }

        public final void setMessage$okhttp(@Nullable String str) {
            this.message = str;
        }

        public final void setNetworkResponse$okhttp(@Nullable Response response) {
            this.networkResponse = response;
        }

        public final void setPriorResponse$okhttp(@Nullable Response response) {
            this.priorResponse = response;
        }

        public final void setProtocol$okhttp(@Nullable Protocol protocol2) {
            this.protocol = protocol2;
        }

        public final void setReceivedResponseAtMillis$okhttp(long j) {
            this.receivedResponseAtMillis = j;
        }

        public final void setRequest$okhttp(@Nullable Request request2) {
            this.request = request2;
        }

        public final void setSentRequestAtMillis$okhttp(long j) {
            this.sentRequestAtMillis = j;
        }

        public Builder(@NotNull Response response) {
            C8255OooO0o0.OooOOO0(response, qt.n);
            this.code = -1;
            this.request = response.request();
            this.protocol = response.protocol();
            this.code = response.code();
            this.message = response.message();
            this.handshake = response.handshake();
            this.headers = response.headers().newBuilder();
            this.body = response.body();
            this.networkResponse = response.networkResponse();
            this.cacheResponse = response.cacheResponse();
            this.priorResponse = response.priorResponse();
            this.sentRequestAtMillis = response.sentRequestAtMillis();
            this.receivedResponseAtMillis = response.receivedResponseAtMillis();
            this.exchange = response.exchange();
        }
    }
}
