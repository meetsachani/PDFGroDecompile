package okhttp3;

import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.ironsource.dc;
import com.ironsource.ko;
import com.ironsource.qt;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oo000.C3244eyd3OXAZgV;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oooOO.C8769OooO00o;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oO0oooOO.C8771OooO0OO;
import oOOO0O0O.oO0oooOO.C8778OooOO0O;
import oOOO0O0O.oO0oooOO.C8779OooOO0o;
import oOOO0O0O.oO0oooOO.C8792OooOoO;
import oOOO0O0O.oO0oooOO.C8794OooOoOO;
import oOOO0O0O.oO0oooOO.C8797OooOooO;
import oOOO0O0O.oO0oooOO.Oooo000;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.io.FileSystem;
import okhttp3.internal.platform.Platform;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Marker;

public final class Cache implements Closeable, Flushable {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final int ENTRY_BODY = 1;
    private static final int ENTRY_COUNT = 2;
    private static final int ENTRY_METADATA = 0;
    private static final int VERSION = 201105;
    @NotNull
    private final DiskLruCache cache;
    private int hitCount;
    private int networkCount;
    private int requestCount;
    private int writeAbortCount;
    private int writeSuccessCount;

    public static final class CacheResponseBody extends ResponseBody {
        @NotNull
        private final C8770OooO0O0 bodySource;
        @Nullable
        private final String contentLength;
        @Nullable
        private final String contentType;
        @NotNull
        private final DiskLruCache.Snapshot snapshot;

        public CacheResponseBody(@NotNull DiskLruCache.Snapshot snapshot2, @Nullable String str, @Nullable String str2) {
            C8255OooO0o0.OooOOO0(snapshot2, "snapshot");
            this.snapshot = snapshot2;
            this.contentType = str;
            this.contentLength = str2;
            this.bodySource = SJowARcXwM.OooO0Oo(new C8779OooOO0o(snapshot2.getSource(1), this) {
                final /* synthetic */ Oooo000 $source;
                final /* synthetic */ CacheResponseBody this$0;

                {
                    this.$source = r1;
                    this.this$0 = r2;
                }

                public void close() throws IOException {
                    this.this$0.getSnapshot().close();
                    super.close();
                }
            });
        }

        public long contentLength() {
            String str = this.contentLength;
            if (str == null) {
                return -1;
            }
            return Util.toLongOrDefault(str, -1);
        }

        @Nullable
        public MediaType contentType() {
            String str = this.contentType;
            if (str == null) {
                return null;
            }
            return MediaType.Companion.parse(str);
        }

        @NotNull
        public final DiskLruCache.Snapshot getSnapshot() {
            return this.snapshot;
        }

        @NotNull
        public C8770OooO0O0 source() {
            return this.bodySource;
        }
    }

    public static final class Companion {
        private Companion() {
        }

        private final Set<String> varyFields(Headers headers) {
            int size = headers.size();
            TreeSet treeSet = null;
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                if ("Vary".equalsIgnoreCase(headers.name(i))) {
                    String value = headers.value(i);
                    if (treeSet == null) {
                        treeSet = new TreeSet(C8337OooOOo0.o00Ooo());
                    }
                    for (String o0000ooO : OooOO0.o0000OO0(value, new char[]{','})) {
                        treeSet.add(OooOO0.o0000ooO(o0000ooO).toString());
                    }
                }
                i = i2;
            }
            return treeSet == null ? EmptySet.INSTANCE : treeSet;
        }

        public final boolean hasVaryAll(@NotNull Response response) {
            C8255OooO0o0.OooOOO0(response, "<this>");
            return varyFields(response.headers()).contains(Marker.ANY_MARKER);
        }

        @NotNull
        public final String key(@NotNull HttpUrl httpUrl) {
            C8255OooO0o0.OooOOO0(httpUrl, "url");
            C8771OooO0OO oooO0OO = ByteString.Companion;
            String httpUrl2 = httpUrl.toString();
            oooO0OO.getClass();
            return C8771OooO0OO.eyd3OXAZgV(httpUrl2).md5().hex();
        }

        public final int readInt$okhttp(@NotNull C8770OooO0O0 oooO0O0) throws IOException {
            C8255OooO0o0.OooOOO0(oooO0O0, "source");
            try {
                long o0OoOo0 = oooO0O0.o0OoOo0();
                String Oooo00o = oooO0O0.Oooo00o();
                if (o0OoOo0 >= 0 && o0OoOo0 <= 2147483647L && Oooo00o.length() <= 0) {
                    return (int) o0OoOo0;
                }
                throw new IOException("expected an int but was \"" + o0OoOo0 + Oooo00o + '\"');
            } catch (NumberFormatException e) {
                throw new IOException(e.getMessage());
            }
        }

        @NotNull
        public final Headers varyHeaders(@NotNull Response response) {
            C8255OooO0o0.OooOOO0(response, "<this>");
            Response networkResponse = response.networkResponse();
            C8255OooO0o0.OooOO0(networkResponse);
            return varyHeaders(networkResponse.request().headers(), response.headers());
        }

        public final boolean varyMatches(@NotNull Response response, @NotNull Headers headers, @NotNull Request request) {
            C8255OooO0o0.OooOOO0(response, "cachedResponse");
            C8255OooO0o0.OooOOO0(headers, "cachedRequest");
            C8255OooO0o0.OooOOO0(request, "newRequest");
            Iterable<String> varyFields = varyFields(response.headers());
            if ((varyFields instanceof Collection) && ((Collection) varyFields).isEmpty()) {
                return true;
            }
            for (String str : varyFields) {
                if (!C8255OooO0o0.OooO0o(headers.values(str), request.headers(str))) {
                    return false;
                }
            }
            return true;
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }

        private final Headers varyHeaders(Headers headers, Headers headers2) {
            Set<String> varyFields = varyFields(headers2);
            if (varyFields.isEmpty()) {
                return Util.EMPTY_HEADERS;
            }
            Headers.Builder builder = new Headers.Builder();
            int size = headers.size();
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                String name = headers.name(i);
                if (varyFields.contains(name)) {
                    builder.add(name, headers.value(i));
                }
                i = i2;
            }
            return builder.build();
        }
    }

    public final class RealCacheRequest implements CacheRequest {
        @NotNull
        private final C8797OooOooO body;
        @NotNull
        private final C8797OooOooO cacheOut;
        private boolean done;
        /* access modifiers changed from: private */
        @NotNull
        public final DiskLruCache.Editor editor;
        final /* synthetic */ Cache this$0;

        public RealCacheRequest(@NotNull final Cache cache, DiskLruCache.Editor editor2) {
            C8255OooO0o0.OooOOO0(cache, "this$0");
            C8255OooO0o0.OooOOO0(editor2, "editor");
            this.this$0 = cache;
            this.editor = editor2;
            C8797OooOooO newSink = editor2.newSink(1);
            this.cacheOut = newSink;
            this.body = new C8778OooOO0O(newSink) {
                public void close() throws IOException {
                    Cache cache = cache;
                    RealCacheRequest realCacheRequest = this;
                    synchronized (cache) {
                        if (!realCacheRequest.getDone()) {
                            realCacheRequest.setDone(true);
                            cache.setWriteSuccessCount$okhttp(cache.getWriteSuccessCount$okhttp() + 1);
                            super.close();
                            this.editor.commit();
                        }
                    }
                }
            };
        }

        public void abort() {
            Cache cache = this.this$0;
            synchronized (cache) {
                if (!getDone()) {
                    setDone(true);
                    cache.setWriteAbortCount$okhttp(cache.getWriteAbortCount$okhttp() + 1);
                    Util.closeQuietly((Closeable) this.cacheOut);
                    try {
                        this.editor.abort();
                    } catch (IOException unused) {
                    }
                }
            }
        }

        @NotNull
        public C8797OooOooO body() {
            return this.body;
        }

        public final boolean getDone() {
            return this.done;
        }

        public final void setDone(boolean z) {
            this.done = z;
        }
    }

    public Cache(@NotNull File file, long j, @NotNull FileSystem fileSystem) {
        C8255OooO0o0.OooOOO0(file, "directory");
        C8255OooO0o0.OooOOO0(fileSystem, "fileSystem");
        this.cache = new DiskLruCache(fileSystem, file, VERSION, 2, j, TaskRunner.INSTANCE);
    }

    private final void abortQuietly(DiskLruCache.Editor editor) {
        if (editor != null) {
            try {
                editor.abort();
            } catch (IOException unused) {
            }
        }
    }

    @NotNull
    public static final String key(@NotNull HttpUrl httpUrl) {
        return Companion.key(httpUrl);
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_directory  reason: not valid java name */
    public final File m4468deprecated_directory() {
        return this.cache.getDirectory();
    }

    public void close() throws IOException {
        this.cache.close();
    }

    public final void delete() throws IOException {
        this.cache.delete();
    }

    @NotNull
    public final File directory() {
        return this.cache.getDirectory();
    }

    public final void evictAll() throws IOException {
        this.cache.evictAll();
    }

    public void flush() throws IOException {
        this.cache.flush();
    }

    @Nullable
    public final Response get$okhttp(@NotNull Request request) {
        C8255OooO0o0.OooOOO0(request, "request");
        try {
            DiskLruCache.Snapshot snapshot = this.cache.get(Companion.key(request.url()));
            if (snapshot == null) {
                return null;
            }
            try {
                Entry entry = new Entry(snapshot.getSource(0));
                Response response = entry.response(snapshot);
                if (entry.matches(request, response)) {
                    return response;
                }
                ResponseBody body = response.body();
                if (body != null) {
                    Util.closeQuietly((Closeable) body);
                }
                return null;
            } catch (IOException unused) {
                Util.closeQuietly((Closeable) snapshot);
                return null;
            }
        } catch (IOException unused2) {
            return null;
        }
    }

    @NotNull
    public final DiskLruCache getCache$okhttp() {
        return this.cache;
    }

    public final int getWriteAbortCount$okhttp() {
        return this.writeAbortCount;
    }

    public final int getWriteSuccessCount$okhttp() {
        return this.writeSuccessCount;
    }

    public final synchronized int hitCount() {
        return this.hitCount;
    }

    public final void initialize() throws IOException {
        this.cache.initialize();
    }

    public final boolean isClosed() {
        return this.cache.isClosed();
    }

    public final long maxSize() {
        return this.cache.getMaxSize();
    }

    public final synchronized int networkCount() {
        return this.networkCount;
    }

    @Nullable
    public final CacheRequest put$okhttp(@NotNull Response response) {
        DiskLruCache.Editor editor;
        C8255OooO0o0.OooOOO0(response, qt.n);
        String method = response.request().method();
        if (HttpMethod.INSTANCE.invalidatesCache(response.request().method())) {
            try {
                remove$okhttp(response.request());
            } catch (IOException unused) {
            }
            return null;
        } else if (!C8255OooO0o0.OooO0o(method, ko.a)) {
            return null;
        } else {
            Companion companion = Companion;
            if (companion.hasVaryAll(response)) {
                return null;
            }
            Entry entry = new Entry(response);
            try {
                editor = DiskLruCache.edit$default(this.cache, companion.key(response.request().url()), 0, 2, (Object) null);
                if (editor == null) {
                    return null;
                }
                try {
                    entry.writeTo(editor);
                    return new RealCacheRequest(this, editor);
                } catch (IOException unused2) {
                    abortQuietly(editor);
                    return null;
                }
            } catch (IOException unused3) {
                editor = null;
                abortQuietly(editor);
                return null;
            }
        }
    }

    public final void remove$okhttp(@NotNull Request request) throws IOException {
        C8255OooO0o0.OooOOO0(request, "request");
        this.cache.remove(Companion.key(request.url()));
    }

    public final synchronized int requestCount() {
        return this.requestCount;
    }

    public final void setWriteAbortCount$okhttp(int i) {
        this.writeAbortCount = i;
    }

    public final void setWriteSuccessCount$okhttp(int i) {
        this.writeSuccessCount = i;
    }

    public final long size() throws IOException {
        return this.cache.size();
    }

    public final synchronized void trackConditionalCacheHit$okhttp() {
        this.hitCount++;
    }

    public final synchronized void trackResponse$okhttp(@NotNull CacheStrategy cacheStrategy) {
        try {
            C8255OooO0o0.OooOOO0(cacheStrategy, "cacheStrategy");
            this.requestCount++;
            if (cacheStrategy.getNetworkRequest() != null) {
                this.networkCount++;
            } else if (cacheStrategy.getCacheResponse() != null) {
                this.hitCount++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void update$okhttp(@NotNull Response response, @NotNull Response response2) {
        DiskLruCache.Editor editor;
        C8255OooO0o0.OooOOO0(response, "cached");
        C8255OooO0o0.OooOOO0(response2, "network");
        Entry entry = new Entry(response2);
        ResponseBody body = response.body();
        if (body != null) {
            try {
                editor = ((CacheResponseBody) body).getSnapshot().edit();
                if (editor != null) {
                    try {
                        entry.writeTo(editor);
                        editor.commit();
                    } catch (IOException unused) {
                    }
                }
            } catch (IOException unused2) {
                editor = null;
                abortQuietly(editor);
            }
        } else {
            throw new NullPointerException("null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        }
    }

    @NotNull
    public final Iterator<String> urls() throws IOException {
        return new Cache$urls$1(this);
    }

    public final synchronized int writeAbortCount() {
        return this.writeAbortCount;
    }

    public final synchronized int writeSuccessCount() {
        return this.writeSuccessCount;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public Cache(@NotNull File file, long j) {
        this(file, j, FileSystem.SYSTEM);
        C8255OooO0o0.OooOOO0(file, "directory");
    }

    public static final class Entry {
        @NotNull
        public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
        @NotNull
        private static final String RECEIVED_MILLIS;
        @NotNull
        private static final String SENT_MILLIS;
        private final int code;
        @Nullable
        private final Handshake handshake;
        @NotNull
        private final String message;
        @NotNull
        private final Protocol protocol;
        private final long receivedResponseMillis;
        @NotNull
        private final String requestMethod;
        @NotNull
        private final Headers responseHeaders;
        private final long sentRequestMillis;
        @NotNull
        private final HttpUrl url;
        @NotNull
        private final Headers varyHeaders;

        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
                this();
            }
        }

        static {
            Platform.Companion companion = Platform.Companion;
            SENT_MILLIS = C8255OooO0o0.OoooOoO("-Sent-Millis", companion.get().getPrefix());
            RECEIVED_MILLIS = C8255OooO0o0.OoooOoO("-Received-Millis", companion.get().getPrefix());
        }

        public Entry(@NotNull Oooo000 oooo000) throws IOException {
            long j;
            TlsVersion tlsVersion;
            C8255OooO0o0.OooOOO0(oooo000, "rawSource");
            try {
                C8794OooOoOO OooO0Oo = SJowARcXwM.OooO0Oo(oooo000);
                String OooOo0 = OooO0Oo.OooOo0(Long.MAX_VALUE);
                HttpUrl parse = HttpUrl.Companion.parse(OooOo0);
                if (parse != null) {
                    this.url = parse;
                    this.requestMethod = OooO0Oo.OooOo0(Long.MAX_VALUE);
                    Headers.Builder builder = new Headers.Builder();
                    int readInt$okhttp = Cache.Companion.readInt$okhttp(OooO0Oo);
                    int i = 0;
                    int i2 = 0;
                    while (i2 < readInt$okhttp) {
                        i2++;
                        builder.addLenient$okhttp(OooO0Oo.OooOo0(Long.MAX_VALUE));
                    }
                    this.varyHeaders = builder.build();
                    StatusLine parse2 = StatusLine.Companion.parse(OooO0Oo.OooOo0(Long.MAX_VALUE));
                    this.protocol = parse2.protocol;
                    this.code = parse2.code;
                    this.message = parse2.message;
                    Headers.Builder builder2 = new Headers.Builder();
                    int readInt$okhttp2 = Cache.Companion.readInt$okhttp(OooO0Oo);
                    while (i < readInt$okhttp2) {
                        i++;
                        builder2.addLenient$okhttp(OooO0Oo.OooOo0(Long.MAX_VALUE));
                    }
                    String str = SENT_MILLIS;
                    String str2 = builder2.get(str);
                    String str3 = RECEIVED_MILLIS;
                    String str4 = builder2.get(str3);
                    builder2.removeAll(str);
                    builder2.removeAll(str3);
                    long j2 = 0;
                    if (str2 == null) {
                        j = 0;
                    } else {
                        j = Long.parseLong(str2);
                    }
                    this.sentRequestMillis = j;
                    if (str4 != null) {
                        j2 = Long.parseLong(str4);
                    }
                    this.receivedResponseMillis = j2;
                    this.responseHeaders = builder2.build();
                    if (isHttps()) {
                        String OooOo02 = OooO0Oo.OooOo0(Long.MAX_VALUE);
                        if (OooOo02.length() <= 0) {
                            CipherSuite forJavaName = CipherSuite.Companion.forJavaName(OooO0Oo.OooOo0(Long.MAX_VALUE));
                            List<Certificate> readCertificateList = readCertificateList(OooO0Oo);
                            List<Certificate> readCertificateList2 = readCertificateList(OooO0Oo);
                            if (!OooO0Oo.Oooooo0()) {
                                tlsVersion = TlsVersion.Companion.forJavaName(OooO0Oo.OooOo0(Long.MAX_VALUE));
                            } else {
                                tlsVersion = TlsVersion.SSL_3_0;
                            }
                            this.handshake = Handshake.Companion.get(tlsVersion, forJavaName, readCertificateList, readCertificateList2);
                        } else {
                            throw new IOException("expected \"\" but was \"" + OooOo02 + '\"');
                        }
                    } else {
                        this.handshake = null;
                    }
                    Unit unit = Unit.INSTANCE;
                    C8255OooO0o0.OooOOo0(oooo000, (Throwable) null);
                    return;
                }
                IOException iOException = new IOException(C8255OooO0o0.OoooOoO(OooOo0, "Cache corruption for "));
                Platform.Companion.get().log("cache corruption", 5, iOException);
                throw iOException;
            } catch (Throwable th) {
                C8255OooO0o0.OooOOo0(oooo000, th);
                throw th;
            }
        }

        private final boolean isHttps() {
            return C8255OooO0o0.OooO0o(this.url.scheme(), TournamentShareDialogURIBuilder.scheme);
        }

        /* JADX WARNING: type inference failed for: r5v0, types: [java.nio.channels.ReadableByteChannel, oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
        private final List<Certificate> readCertificateList(C8770OooO0O0 oooO0O0) throws IOException {
            int readInt$okhttp = Cache.Companion.readInt$okhttp(oooO0O0);
            if (readInt$okhttp == -1) {
                return EmptyList.INSTANCE;
            }
            try {
                CertificateFactory instance = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(readInt$okhttp);
                int i = 0;
                while (i < readInt$okhttp) {
                    i++;
                    String Oooo00o = oooO0O0.Oooo00o();
                    ? obj = new Object();
                    ByteString.Companion.getClass();
                    ByteString HISPj7KHQ7 = C8771OooO0OO.HISPj7KHQ7(Oooo00o);
                    C8255OooO0o0.OooOO0(HISPj7KHQ7);
                    obj.o0Oo0oo(HISPj7KHQ7);
                    arrayList.add(instance.generateCertificate(new C3244eyd3OXAZgV(obj, 2)));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        private final void writeCertList(C8769OooO00o oooO00o, List<? extends Certificate> list) throws IOException {
            try {
                oooO00o.OoooO((long) list.size()).writeByte(10);
                for (Certificate encoded : list) {
                    byte[] encoded2 = encoded.getEncoded();
                    C8771OooO0OO oooO0OO = ByteString.Companion;
                    C8255OooO0o0.OooOO0o(encoded2, "bytes");
                    oooO00o.OooOoO(C8771OooO0OO.DxDJysLV5r(oooO0OO, encoded2).base64()).writeByte(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        public final boolean matches(@NotNull Request request, @NotNull Response response) {
            C8255OooO0o0.OooOOO0(request, "request");
            C8255OooO0o0.OooOOO0(response, qt.n);
            return C8255OooO0o0.OooO0o(this.url, request.url()) && C8255OooO0o0.OooO0o(this.requestMethod, request.method()) && Cache.Companion.varyMatches(response, this.varyHeaders, request);
        }

        @NotNull
        public final Response response(@NotNull DiskLruCache.Snapshot snapshot) {
            C8255OooO0o0.OooOOO0(snapshot, "snapshot");
            String str = this.responseHeaders.get(dc.K);
            String str2 = this.responseHeaders.get("Content-Length");
            return new Response.Builder().request(new Request.Builder().url(this.url).method(this.requestMethod, (RequestBody) null).headers(this.varyHeaders).build()).protocol(this.protocol).code(this.code).message(this.message).headers(this.responseHeaders).body(new CacheResponseBody(snapshot, str, str2)).handshake(this.handshake).sentRequestAtMillis(this.sentRequestMillis).receivedResponseAtMillis(this.receivedResponseMillis).build();
        }

        public final void writeTo(@NotNull DiskLruCache.Editor editor) throws IOException {
            C8255OooO0o0.OooOOO0(editor, "editor");
            C8792OooOoO OooO0OO = SJowARcXwM.OooO0OO(editor.newSink(0));
            try {
                OooO0OO.OooOoO(this.url.toString());
                OooO0OO.writeByte(10);
                OooO0OO.OooOoO(this.requestMethod);
                OooO0OO.writeByte(10);
                OooO0OO.OoooO((long) this.varyHeaders.size());
                OooO0OO.writeByte(10);
                int size = this.varyHeaders.size();
                int i = 0;
                while (i < size) {
                    int i2 = i + 1;
                    OooO0OO.OooOoO(this.varyHeaders.name(i));
                    OooO0OO.OooOoO(": ");
                    OooO0OO.OooOoO(this.varyHeaders.value(i));
                    OooO0OO.writeByte(10);
                    i = i2;
                }
                OooO0OO.OooOoO(new StatusLine(this.protocol, this.code, this.message).toString());
                OooO0OO.writeByte(10);
                OooO0OO.OoooO((long) (this.responseHeaders.size() + 2));
                OooO0OO.writeByte(10);
                int size2 = this.responseHeaders.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    OooO0OO.OooOoO(this.responseHeaders.name(i3));
                    OooO0OO.OooOoO(": ");
                    OooO0OO.OooOoO(this.responseHeaders.value(i3));
                    OooO0OO.writeByte(10);
                }
                OooO0OO.OooOoO(SENT_MILLIS);
                OooO0OO.OooOoO(": ");
                OooO0OO.OoooO(this.sentRequestMillis);
                OooO0OO.writeByte(10);
                OooO0OO.OooOoO(RECEIVED_MILLIS);
                OooO0OO.OooOoO(": ");
                OooO0OO.OoooO(this.receivedResponseMillis);
                OooO0OO.writeByte(10);
                if (isHttps()) {
                    OooO0OO.writeByte(10);
                    Handshake handshake2 = this.handshake;
                    C8255OooO0o0.OooOO0(handshake2);
                    OooO0OO.OooOoO(handshake2.cipherSuite().javaName());
                    OooO0OO.writeByte(10);
                    writeCertList(OooO0OO, this.handshake.peerCertificates());
                    writeCertList(OooO0OO, this.handshake.localCertificates());
                    OooO0OO.OooOoO(this.handshake.tlsVersion().javaName());
                    OooO0OO.writeByte(10);
                }
                Unit unit = Unit.INSTANCE;
                C8255OooO0o0.OooOOo0(OooO0OO, (Throwable) null);
            } catch (Throwable th) {
                C8255OooO0o0.OooOOo0(OooO0OO, th);
                throw th;
            }
        }

        public Entry(@NotNull Response response) {
            C8255OooO0o0.OooOOO0(response, qt.n);
            this.url = response.request().url();
            this.varyHeaders = Cache.Companion.varyHeaders(response);
            this.requestMethod = response.request().method();
            this.protocol = response.protocol();
            this.code = response.code();
            this.message = response.message();
            this.responseHeaders = response.headers();
            this.handshake = response.handshake();
            this.sentRequestMillis = response.sentRequestAtMillis();
            this.receivedResponseMillis = response.receivedResponseAtMillis();
        }
    }
}
