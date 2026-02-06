package okhttp3;

import com.ironsource.ko;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpMethod;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Request {
    @Nullable
    private final RequestBody body;
    @NotNull
    private final Headers headers;
    @Nullable
    private CacheControl lazyCacheControl;
    @NotNull
    private final String method;
    @NotNull
    private final Map<Class<?>, Object> tags;
    @NotNull
    private final HttpUrl url;

    public static class Builder {
        @Nullable
        private RequestBody body;
        @NotNull
        private Headers.Builder headers;
        @NotNull
        private String method;
        @NotNull
        private Map<Class<?>, Object> tags;
        @Nullable
        private HttpUrl url;

        public Builder() {
            this.tags = new LinkedHashMap();
            this.method = ko.a;
            this.headers = new Headers.Builder();
        }

        public static /* synthetic */ Builder delete$default(Builder builder, RequestBody requestBody, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    requestBody = Util.EMPTY_REQUEST;
                }
                return builder.delete(requestBody);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
        }

        @NotNull
        public Builder addHeader(@NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(str, "name");
            C8255OooO0o0.OooOOO0(str2, "value");
            getHeaders$okhttp().add(str, str2);
            return this;
        }

        @NotNull
        public Request build() {
            HttpUrl httpUrl = this.url;
            if (httpUrl != null) {
                return new Request(httpUrl, this.method, this.headers.build(), this.body, Util.toImmutableMap(this.tags));
            }
            throw new IllegalStateException("url == null".toString());
        }

        @NotNull
        public Builder cacheControl(@NotNull CacheControl cacheControl) {
            C8255OooO0o0.OooOOO0(cacheControl, "cacheControl");
            String cacheControl2 = cacheControl.toString();
            return cacheControl2.length() == 0 ? removeHeader("Cache-Control") : header("Cache-Control", cacheControl2);
        }

        @NotNull
        public final Builder delete() {
            return delete$default(this, (RequestBody) null, 1, (Object) null);
        }

        @NotNull
        public Builder get() {
            return method(ko.a, (RequestBody) null);
        }

        @Nullable
        public final RequestBody getBody$okhttp() {
            return this.body;
        }

        @NotNull
        public final Headers.Builder getHeaders$okhttp() {
            return this.headers;
        }

        @NotNull
        public final String getMethod$okhttp() {
            return this.method;
        }

        @NotNull
        public final Map<Class<?>, Object> getTags$okhttp() {
            return this.tags;
        }

        @Nullable
        public final HttpUrl getUrl$okhttp() {
            return this.url;
        }

        @NotNull
        public Builder head() {
            return method("HEAD", (RequestBody) null);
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

        @NotNull
        public Builder method(@NotNull String str, @Nullable RequestBody requestBody) {
            C8255OooO0o0.OooOOO0(str, "method");
            if (str.length() > 0) {
                if (requestBody == null) {
                    if (!(!HttpMethod.requiresRequestBody(str))) {
                        throw new IllegalArgumentException(OooOOO0.OooO00o("method ", str, " must have a request body.").toString());
                    }
                } else if (!HttpMethod.permitsRequestBody(str)) {
                    throw new IllegalArgumentException(OooOOO0.OooO00o("method ", str, " must not have a request body.").toString());
                }
                setMethod$okhttp(str);
                setBody$okhttp(requestBody);
                return this;
            }
            throw new IllegalArgumentException("method.isEmpty() == true".toString());
        }

        @NotNull
        public Builder patch(@NotNull RequestBody requestBody) {
            C8255OooO0o0.OooOOO0(requestBody, "body");
            return method("PATCH", requestBody);
        }

        @NotNull
        public Builder post(@NotNull RequestBody requestBody) {
            C8255OooO0o0.OooOOO0(requestBody, "body");
            return method(ko.f4878b, requestBody);
        }

        @NotNull
        public Builder put(@NotNull RequestBody requestBody) {
            C8255OooO0o0.OooOOO0(requestBody, "body");
            return method("PUT", requestBody);
        }

        @NotNull
        public Builder removeHeader(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "name");
            getHeaders$okhttp().removeAll(str);
            return this;
        }

        public final void setBody$okhttp(@Nullable RequestBody requestBody) {
            this.body = requestBody;
        }

        public final void setHeaders$okhttp(@NotNull Headers.Builder builder) {
            C8255OooO0o0.OooOOO0(builder, "<set-?>");
            this.headers = builder;
        }

        public final void setMethod$okhttp(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "<set-?>");
            this.method = str;
        }

        public final void setTags$okhttp(@NotNull Map<Class<?>, Object> map) {
            C8255OooO0o0.OooOOO0(map, "<set-?>");
            this.tags = map;
        }

        public final void setUrl$okhttp(@Nullable HttpUrl httpUrl) {
            this.url = httpUrl;
        }

        @NotNull
        public Builder tag(@Nullable Object obj) {
            return tag(Object.class, obj);
        }

        @NotNull
        public Builder url(@NotNull HttpUrl httpUrl) {
            C8255OooO0o0.OooOOO0(httpUrl, "url");
            setUrl$okhttp(httpUrl);
            return this;
        }

        @NotNull
        public Builder delete(@Nullable RequestBody requestBody) {
            return method("DELETE", requestBody);
        }

        @NotNull
        public <T> Builder tag(@NotNull Class<? super T> cls, @Nullable T t) {
            C8255OooO0o0.OooOOO0(cls, "type");
            if (t == null) {
                getTags$okhttp().remove(cls);
            } else {
                if (getTags$okhttp().isEmpty()) {
                    setTags$okhttp(new LinkedHashMap());
                }
                Map<Class<?>, Object> tags$okhttp = getTags$okhttp();
                Object cast = cls.cast(t);
                C8255OooO0o0.OooOO0(cast);
                tags$okhttp.put(cls, cast);
            }
            return this;
        }

        @NotNull
        public Builder url(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "url");
            if (C8337OooOOo0.o0ooOOo(str, "ws:", true)) {
                String substring = str.substring(3);
                C8255OooO0o0.OooOO0o(substring, "this as java.lang.String).substring(startIndex)");
                str = C8255OooO0o0.OoooOoO(substring, "http:");
            } else if (C8337OooOOo0.o0ooOOo(str, "wss:", true)) {
                String substring2 = str.substring(4);
                C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String).substring(startIndex)");
                str = C8255OooO0o0.OoooOoO(substring2, "https:");
            }
            return url(HttpUrl.Companion.get(str));
        }

        public Builder(@NotNull Request request) {
            LinkedHashMap linkedHashMap;
            C8255OooO0o0.OooOOO0(request, "request");
            this.tags = new LinkedHashMap();
            this.url = request.url();
            this.method = request.method();
            this.body = request.body();
            if (request.getTags$okhttp().isEmpty()) {
                linkedHashMap = new LinkedHashMap();
            } else {
                linkedHashMap = HISPj7KHQ7.OooO0o(request.getTags$okhttp());
            }
            this.tags = linkedHashMap;
            this.headers = request.headers().newBuilder();
        }

        @NotNull
        public Builder url(@NotNull URL url2) {
            C8255OooO0o0.OooOOO0(url2, "url");
            HttpUrl.Companion companion = HttpUrl.Companion;
            String url3 = url2.toString();
            C8255OooO0o0.OooOO0o(url3, "url.toString()");
            return url(companion.get(url3));
        }
    }

    public Request(@NotNull HttpUrl httpUrl, @NotNull String str, @NotNull Headers headers2, @Nullable RequestBody requestBody, @NotNull Map<Class<?>, ? extends Object> map) {
        C8255OooO0o0.OooOOO0(httpUrl, "url");
        C8255OooO0o0.OooOOO0(str, "method");
        C8255OooO0o0.OooOOO0(headers2, "headers");
        C8255OooO0o0.OooOOO0(map, "tags");
        this.url = httpUrl;
        this.method = str;
        this.headers = headers2;
        this.body = requestBody;
        this.tags = map;
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_body  reason: not valid java name */
    public final RequestBody m4569deprecated_body() {
        return this.body;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_cacheControl  reason: not valid java name */
    public final CacheControl m4570deprecated_cacheControl() {
        return cacheControl();
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_headers  reason: not valid java name */
    public final Headers m4571deprecated_headers() {
        return this.headers;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_method  reason: not valid java name */
    public final String m4572deprecated_method() {
        return this.method;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_url  reason: not valid java name */
    public final HttpUrl m4573deprecated_url() {
        return this.url;
    }

    @Nullable
    public final RequestBody body() {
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

    @NotNull
    public final Map<Class<?>, Object> getTags$okhttp() {
        return this.tags;
    }

    @Nullable
    public final String header(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        return this.headers.get(str);
    }

    @NotNull
    public final Headers headers() {
        return this.headers;
    }

    public final boolean isHttps() {
        return this.url.isHttps();
    }

    @NotNull
    public final String method() {
        return this.method;
    }

    @NotNull
    public final Builder newBuilder() {
        return new Builder(this);
    }

    @Nullable
    public final Object tag() {
        return tag(Object.class);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(method());
        sb.append(", url=");
        sb.append(url());
        if (headers().size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (Object next : headers()) {
                int i2 = i + 1;
                if (i >= 0) {
                    Pair pair = (Pair) next;
                    String str = (String) pair.component1();
                    String str2 = (String) pair.component2();
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(str);
                    sb.append(':');
                    sb.append(str2);
                    i = i2;
                } else {
                    OooOO0O.o00oO0O();
                    throw null;
                }
            }
            sb.append(']');
        }
        if (!getTags$okhttp().isEmpty()) {
            sb.append(", tags=");
            sb.append(getTags$okhttp());
        }
        sb.append('}');
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    @NotNull
    public final HttpUrl url() {
        return this.url;
    }

    @NotNull
    public final List<String> headers(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        return this.headers.values(str);
    }

    @Nullable
    public final <T> T tag(@NotNull Class<? extends T> cls) {
        C8255OooO0o0.OooOOO0(cls, "type");
        return cls.cast(this.tags.get(cls));
    }
}
