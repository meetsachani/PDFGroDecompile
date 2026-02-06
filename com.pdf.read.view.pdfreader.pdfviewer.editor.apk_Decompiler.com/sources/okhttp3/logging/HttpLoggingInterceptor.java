package okhttp3.logging;

import java.util.Set;
import java.util.TreeSet;
import kotlin.collections.EmptySet;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;

public final class HttpLoggingInterceptor implements Interceptor {
    @NotNull
    private volatile Set<String> headersToRedact;
    @NotNull
    private volatile Level level;
    @NotNull
    private final Logger logger;

    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    public interface Logger {
        @NotNull
        public static final Companion Companion = Companion.$$INSTANCE;
        @NotNull
        public static final Logger DEFAULT = new Companion.DefaultLogger();

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            public static final class DefaultLogger implements Logger {
                public void log(@NotNull String str) {
                    C8255OooO0o0.OooOOO0(str, "message");
                    Platform.log$default(Platform.Companion.get(), str, 0, (Throwable) null, 6, (Object) null);
                }
            }

            private Companion() {
            }
        }

        void log(@NotNull String str);
    }

    public HttpLoggingInterceptor() {
        this((Logger) null, 1, (C8263OyIbF7L6XB) null);
    }

    private final boolean bodyHasUnknownEncoding(Headers headers) {
        String str = headers.get("Content-Encoding");
        return str != null && !str.equalsIgnoreCase("identity") && !str.equalsIgnoreCase("gzip");
    }

    private final void logHeader(Headers headers, int i) {
        String value = this.headersToRedact.contains(headers.name(i)) ? "██" : headers.value(i);
        Logger logger2 = this.logger;
        logger2.log(headers.name(i) + ": " + value);
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_level  reason: not valid java name */
    public final Level m4593deprecated_level() {
        return this.level;
    }

    @NotNull
    public final Level getLevel() {
        return this.level;
    }

    /* JADX WARNING: type inference failed for: r3v19, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r9v10, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object, oOOO0O0O.oO0oooOO.OooO00o] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0203  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0215  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0235  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0237  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x025f  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0268  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x027a  */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public okhttp3.Response intercept(@org.jetbrains.annotations.NotNull okhttp3.Interceptor.Chain r22) throws java.io.IOException {
        /*
            r21 = this;
            r1 = r21
            r0 = r22
            java.lang.String r2 = "chain"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r2)
            okhttp3.logging.HttpLoggingInterceptor$Level r2 = r1.level
            okhttp3.Request r3 = r22.request()
            okhttp3.logging.HttpLoggingInterceptor$Level r4 = okhttp3.logging.HttpLoggingInterceptor.Level.NONE
            if (r2 != r4) goto L_0x0018
            okhttp3.Response r0 = r0.proceed(r3)
            return r0
        L_0x0018:
            okhttp3.logging.HttpLoggingInterceptor$Level r4 = okhttp3.logging.HttpLoggingInterceptor.Level.BODY
            r5 = 1
            if (r2 != r4) goto L_0x001f
            r4 = r5
            goto L_0x0020
        L_0x001f:
            r4 = 0
        L_0x0020:
            if (r4 != 0) goto L_0x0028
            okhttp3.logging.HttpLoggingInterceptor$Level r7 = okhttp3.logging.HttpLoggingInterceptor.Level.HEADERS
            if (r2 != r7) goto L_0x0027
            goto L_0x0028
        L_0x0027:
            r5 = 0
        L_0x0028:
            okhttp3.RequestBody r2 = r3.body()
            okhttp3.Connection r7 = r22.connection()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "--> "
            r8.<init>(r9)
            java.lang.String r9 = r3.method()
            r8.append(r9)
            r9 = 32
            r8.append(r9)
            okhttp3.HttpUrl r10 = r3.url()
            r8.append(r10)
            java.lang.String r10 = " "
            java.lang.String r11 = ""
            if (r7 == 0) goto L_0x0059
            okhttp3.Protocol r7 = r7.protocol()
            java.lang.String r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OoooOoO(r7, r10)
            goto L_0x005a
        L_0x0059:
            r7 = r11
        L_0x005a:
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = "-byte body)"
            java.lang.String r12 = " ("
            if (r5 != 0) goto L_0x007b
            if (r2 == 0) goto L_0x007b
            java.lang.StringBuilder r7 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0o(r7, r12)
            long r13 = r2.contentLength()
            r7.append(r13)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
        L_0x007b:
            okhttp3.logging.HttpLoggingInterceptor$Logger r13 = r1.logger
            r13.log(r7)
            java.lang.String r7 = "-byte body omitted)"
            java.lang.String r13 = "UTF_8"
            if (r5 == 0) goto L_0x0109
            okhttp3.Headers r6 = r3.headers()
            if (r2 == 0) goto L_0x00cb
            okhttp3.MediaType r9 = r2.contentType()
            if (r9 != 0) goto L_0x0093
            goto L_0x00a6
        L_0x0093:
            java.lang.String r14 = "Content-Type"
            java.lang.String r14 = r6.get(r14)
            if (r14 != 0) goto L_0x00a6
            okhttp3.logging.HttpLoggingInterceptor$Logger r14 = r1.logger
            java.lang.String r15 = "Content-Type: "
            java.lang.String r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OoooOoO(r9, r15)
            r14.log(r9)
        L_0x00a6:
            long r14 = r2.contentLength()
            r16 = -1
            int r9 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r9 == 0) goto L_0x00cb
            java.lang.String r9 = "Content-Length"
            java.lang.String r9 = r6.get(r9)
            if (r9 != 0) goto L_0x00cb
            okhttp3.logging.HttpLoggingInterceptor$Logger r9 = r1.logger
            long r14 = r2.contentLength()
            java.lang.Long r14 = java.lang.Long.valueOf(r14)
            java.lang.String r15 = "Content-Length: "
            java.lang.String r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OoooOoO(r14, r15)
            r9.log(r14)
        L_0x00cb:
            int r9 = r6.size()
            r14 = 0
        L_0x00d0:
            if (r14 >= r9) goto L_0x00d9
            int r15 = r14 + 1
            r1.logHeader(r6, r14)
            r14 = r15
            goto L_0x00d0
        L_0x00d9:
            java.lang.String r6 = "--> END "
            if (r4 == 0) goto L_0x00df
            if (r2 != 0) goto L_0x00e5
        L_0x00df:
            r15 = r4
            r18 = r5
            r14 = r8
            goto L_0x01d2
        L_0x00e5:
            okhttp3.Headers r9 = r3.headers()
            boolean r9 = r1.bodyHasUnknownEncoding(r9)
            if (r9 == 0) goto L_0x010f
            okhttp3.logging.HttpLoggingInterceptor$Logger r2 = r1.logger
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r6)
            java.lang.String r6 = r3.method()
            r9.append(r6)
            java.lang.String r6 = " (encoded body omitted)"
            r9.append(r6)
            java.lang.String r6 = r9.toString()
            r2.log(r6)
        L_0x0109:
            r15 = r4
            r18 = r5
        L_0x010c:
            r14 = r8
            goto L_0x01df
        L_0x010f:
            boolean r9 = r2.isDuplex()
            if (r9 == 0) goto L_0x0130
            okhttp3.logging.HttpLoggingInterceptor$Logger r2 = r1.logger
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r6)
            java.lang.String r6 = r3.method()
            r9.append(r6)
            java.lang.String r6 = " (duplex request body omitted)"
            r9.append(r6)
            java.lang.String r6 = r9.toString()
            r2.log(r6)
            goto L_0x0109
        L_0x0130:
            boolean r9 = r2.isOneShot()
            if (r9 == 0) goto L_0x0151
            okhttp3.logging.HttpLoggingInterceptor$Logger r2 = r1.logger
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r6)
            java.lang.String r6 = r3.method()
            r9.append(r6)
            java.lang.String r6 = " (one-shot body omitted)"
            r9.append(r6)
            java.lang.String r6 = r9.toString()
            r2.log(r6)
            goto L_0x0109
        L_0x0151:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r9 = new oOOO0O0O.oO0oooOO.OyIbF7L6XB
            r9.<init>()
            r2.writeTo(r9)
            okhttp3.MediaType r14 = r2.contentType()
            if (r14 != 0) goto L_0x0161
            r14 = 0
            goto L_0x0167
        L_0x0161:
            java.nio.charset.Charset r15 = java.nio.charset.StandardCharsets.UTF_8
            java.nio.charset.Charset r14 = r14.charset(r15)
        L_0x0167:
            if (r14 != 0) goto L_0x016e
            java.nio.charset.Charset r14 = java.nio.charset.StandardCharsets.UTF_8
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r14, r13)
        L_0x016e:
            okhttp3.logging.HttpLoggingInterceptor$Logger r15 = r1.logger
            r15.log(r11)
            boolean r15 = okhttp3.logging.Utf8Kt.isProbablyUtf8(r9)
            if (r15 == 0) goto L_0x01a9
            okhttp3.logging.HttpLoggingInterceptor$Logger r15 = r1.logger
            java.lang.String r9 = r9.o00oO0o(r14)
            r15.log(r9)
            okhttp3.logging.HttpLoggingInterceptor$Logger r9 = r1.logger
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>(r6)
            java.lang.String r6 = r3.method()
            r14.append(r6)
            r14.append(r12)
            r15 = r4
            r18 = r5
            long r4 = r2.contentLength()
            r14.append(r4)
            r14.append(r8)
            java.lang.String r2 = r14.toString()
            r9.log(r2)
            goto L_0x010c
        L_0x01a9:
            r15 = r4
            r18 = r5
            okhttp3.logging.HttpLoggingInterceptor$Logger r4 = r1.logger
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r6)
            java.lang.String r6 = r3.method()
            r5.append(r6)
            java.lang.String r6 = " (binary "
            r5.append(r6)
            r14 = r8
            long r8 = r2.contentLength()
            r5.append(r8)
            r5.append(r7)
            java.lang.String r2 = r5.toString()
            r4.log(r2)
            goto L_0x01df
        L_0x01d2:
            okhttp3.logging.HttpLoggingInterceptor$Logger r2 = r1.logger
            java.lang.String r4 = r3.method()
            java.lang.String r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OoooOoO(r4, r6)
            r2.log(r4)
        L_0x01df:
            long r4 = java.lang.System.nanoTime()
            okhttp3.Response r0 = r0.proceed(r3)     // Catch:{ Exception -> 0x038c }
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r8 = java.lang.System.nanoTime()
            long r8 = r8 - r4
            long r2 = r2.toMillis(r8)
            okhttp3.ResponseBody r4 = r0.body()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)
            long r5 = r4.contentLength()
            r8 = -1
            int r8 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r8 == 0) goto L_0x0215
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r5)
            java.lang.String r9 = "-byte"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            goto L_0x0217
        L_0x0215:
            java.lang.String r8 = "unknown-length"
        L_0x0217:
            okhttp3.logging.HttpLoggingInterceptor$Logger r9 = r1.logger
            r16 = r14
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r19 = r5
            java.lang.String r5 = "<-- "
            r14.<init>(r5)
            int r5 = r0.code()
            r14.append(r5)
            java.lang.String r5 = r0.message()
            int r5 = r5.length()
            if (r5 != 0) goto L_0x0237
            r5 = r11
            goto L_0x023f
        L_0x0237:
            java.lang.String r5 = r0.message()
            java.lang.String r5 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0o(r10, r5)
        L_0x023f:
            r14.append(r5)
            r5 = 32
            r14.append(r5)
            okhttp3.Request r5 = r0.request()
            okhttp3.HttpUrl r5 = r5.url()
            r14.append(r5)
            r14.append(r12)
            r14.append(r2)
            java.lang.String r2 = "ms"
            r14.append(r2)
            if (r18 != 0) goto L_0x0268
            java.lang.String r2 = ", "
            java.lang.String r3 = " body"
            java.lang.String r2 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r2, r8, r3)
            goto L_0x0269
        L_0x0268:
            r2 = r11
        L_0x0269:
            r14.append(r2)
            r2 = 41
            r14.append(r2)
            java.lang.String r2 = r14.toString()
            r9.log(r2)
            if (r18 == 0) goto L_0x038b
            okhttp3.Headers r2 = r0.headers()
            int r3 = r2.size()
            r6 = 0
        L_0x0283:
            if (r6 >= r3) goto L_0x028c
            int r5 = r6 + 1
            r1.logHeader(r2, r6)
            r6 = r5
            goto L_0x0283
        L_0x028c:
            if (r15 == 0) goto L_0x0384
            boolean r3 = okhttp3.internal.http.HttpHeaders.promisesBody(r0)
            if (r3 != 0) goto L_0x0296
            goto L_0x0384
        L_0x0296:
            okhttp3.Headers r3 = r0.headers()
            boolean r3 = r1.bodyHasUnknownEncoding(r3)
            if (r3 == 0) goto L_0x02a9
            okhttp3.logging.HttpLoggingInterceptor$Logger r2 = r1.logger
            java.lang.String r3 = "<-- END HTTP (encoded body omitted)"
            r2.log(r3)
            goto L_0x038b
        L_0x02a9:
            oOOO0O0O.oO0oooOO.OooO0O0 r3 = r4.source()
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r3.request(r5)
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r3 = r3.HISPj7KHQ7()
            java.lang.String r5 = "Content-Encoding"
            java.lang.String r2 = r2.get(r5)
            java.lang.String r5 = "gzip"
            boolean r2 = r5.equalsIgnoreCase(r2)
            if (r2 == 0) goto L_0x02ee
            long r5 = r3.o000oOoO()
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            oOOO0O0O.oO0oooOO.OooOOOO r5 = new oOOO0O0O.oO0oooOO.OooOOOO
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r3 = r3.clone()
            r5.<init>(r3)
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r3 = new oOOO0O0O.oO0oooOO.OyIbF7L6XB     // Catch:{ all -> 0x02e5 }
            r3.<init>()     // Catch:{ all -> 0x02e5 }
            r3.Ooooo0o(r5)     // Catch:{ all -> 0x02e5 }
            r6 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r5, r6)
            goto L_0x02f0
        L_0x02e5:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x02e8 }
        L_0x02e8:
            r0 = move-exception
            r3 = r0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r5, r2)
            throw r3
        L_0x02ee:
            r6 = 0
            r2 = r6
        L_0x02f0:
            okhttp3.MediaType r4 = r4.contentType()
            if (r4 != 0) goto L_0x02f7
            goto L_0x02fd
        L_0x02f7:
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8
            java.nio.charset.Charset r6 = r4.charset(r5)
        L_0x02fd:
            if (r6 != 0) goto L_0x0304
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r13)
        L_0x0304:
            boolean r4 = okhttp3.logging.Utf8Kt.isProbablyUtf8(r3)
            if (r4 != 0) goto L_0x032a
            okhttp3.logging.HttpLoggingInterceptor$Logger r2 = r1.logger
            r2.log(r11)
            okhttp3.logging.HttpLoggingInterceptor$Logger r2 = r1.logger
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "<-- END HTTP (binary "
            r4.<init>(r5)
            long r5 = r3.o000oOoO()
            r4.append(r5)
            r4.append(r7)
            java.lang.String r3 = r4.toString()
            r2.log(r3)
            return r0
        L_0x032a:
            r4 = 0
            int r4 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r4 == 0) goto L_0x0342
            okhttp3.logging.HttpLoggingInterceptor$Logger r4 = r1.logger
            r4.log(r11)
            okhttp3.logging.HttpLoggingInterceptor$Logger r4 = r1.logger
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r5 = r3.clone()
            java.lang.String r5 = r5.o00oO0o(r6)
            r4.log(r5)
        L_0x0342:
            java.lang.String r4 = "<-- END HTTP ("
            if (r2 == 0) goto L_0x0369
            okhttp3.logging.HttpLoggingInterceptor$Logger r5 = r1.logger
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r4)
            long r3 = r3.o000oOoO()
            r6.append(r3)
            java.lang.String r3 = "-byte, "
            r6.append(r3)
            r6.append(r2)
            java.lang.String r2 = "-gzipped-byte body)"
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            r5.log(r2)
            goto L_0x038b
        L_0x0369:
            okhttp3.logging.HttpLoggingInterceptor$Logger r2 = r1.logger
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r4)
            long r3 = r3.o000oOoO()
            r5.append(r3)
            r3 = r16
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r2.log(r3)
            goto L_0x038b
        L_0x0384:
            okhttp3.logging.HttpLoggingInterceptor$Logger r2 = r1.logger
            java.lang.String r3 = "<-- END HTTP"
            r2.log(r3)
        L_0x038b:
            return r0
        L_0x038c:
            r0 = move-exception
            r2 = r0
            okhttp3.logging.HttpLoggingInterceptor$Logger r0 = r1.logger
            java.lang.String r3 = "<-- HTTP FAILED: "
            java.lang.String r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OoooOoO(r2, r3)
            r0.log(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.logging.HttpLoggingInterceptor.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }

    public final void level(@NotNull Level level2) {
        C8255OooO0o0.OooOOO0(level2, "<set-?>");
        this.level = level2;
    }

    public final void redactHeader(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        TreeSet treeSet = new TreeSet(C8337OooOOo0.o00Ooo());
        C8182OooOOOo.o0OOO0o(this.headersToRedact, treeSet);
        treeSet.add(str);
        this.headersToRedact = treeSet;
    }

    @NotNull
    public final HttpLoggingInterceptor setLevel(@NotNull Level level2) {
        C8255OooO0o0.OooOOO0(level2, "level");
        level(level2);
        return this;
    }

    public HttpLoggingInterceptor(@NotNull Logger logger2) {
        C8255OooO0o0.OooOOO0(logger2, "logger");
        this.logger = logger2;
        this.headersToRedact = EmptySet.INSTANCE;
        this.level = Level.NONE;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HttpLoggingInterceptor(Logger logger2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? Logger.DEFAULT : logger2);
    }
}
