package okhttp3;

import com.ironsource.dc;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Unit;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import okhttp3.MediaType;
import okhttp3.internal.Util;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class ResponseBody implements Closeable {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @Nullable
    private Reader reader;

    public static final class BomAwareReader extends Reader {
        @NotNull
        private final Charset charset;
        private boolean closed;
        @Nullable
        private Reader delegate;
        @NotNull
        private final C8770OooO0O0 source;

        public BomAwareReader(@NotNull C8770OooO0O0 oooO0O0, @NotNull Charset charset2) {
            C8255OooO0o0.OooOOO0(oooO0O0, "source");
            C8255OooO0o0.OooOOO0(charset2, dc.M);
            this.source = oooO0O0;
            this.charset = charset2;
        }

        public void close() throws IOException {
            Unit unit;
            this.closed = true;
            Reader reader = this.delegate;
            if (reader == null) {
                unit = null;
            } else {
                reader.close();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                this.source.close();
            }
        }

        public int read(@NotNull char[] cArr, int i, int i2) throws IOException {
            C8255OooO0o0.OooOOO0(cArr, "cbuf");
            if (!this.closed) {
                Reader reader = this.delegate;
                if (reader == null) {
                    reader = new InputStreamReader(this.source.o0000O00(), Util.readBomAsCharset(this.source, this.charset));
                    this.delegate = reader;
                }
                return reader.read(cArr, i, i2);
            }
            throw new IOException("Stream closed");
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, String str, MediaType mediaType, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            return companion.create(str, mediaType);
        }

        /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, oOOO0O0O.oO0oooOO.OooO0O0, java.lang.Object] */
        @NotNull
        public final ResponseBody create(@NotNull String str, @Nullable MediaType mediaType) {
            C8255OooO0o0.OooOOO0(str, "<this>");
            Charset charset = eyd3OXAZgV.HISPj7KHQ7;
            if (mediaType != null) {
                Charset charset$default = MediaType.charset$default(mediaType, (Charset) null, 1, (Object) null);
                if (charset$default == null) {
                    MediaType.Companion companion = MediaType.Companion;
                    mediaType = companion.parse(mediaType + "; charset=utf-8");
                } else {
                    charset = charset$default;
                }
            }
            ? obj = new Object();
            C8255OooO0o0.OooOOO0(charset, dc.M);
            obj.o0000OO0(str, 0, str.length(), charset);
            return create((C8770OooO0O0) obj, mediaType, obj.o000oOoO());
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, byte[] bArr, MediaType mediaType, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            return companion.create(bArr, mediaType);
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, ByteString byteString, MediaType mediaType, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            return companion.create(byteString, mediaType);
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, C8770OooO0O0 oooO0O0, MediaType mediaType, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            if ((i & 2) != 0) {
                j = -1;
            }
            return companion.create(oooO0O0, mediaType, j);
        }

        /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, oOOO0O0O.oO0oooOO.OooO0O0, java.lang.Object] */
        @NotNull
        public final ResponseBody create(@NotNull byte[] bArr, @Nullable MediaType mediaType) {
            C8255OooO0o0.OooOOO0(bArr, "<this>");
            ? obj = new Object();
            obj.o0O0O00(bArr);
            return create((C8770OooO0O0) obj, mediaType, (long) bArr.length);
        }

        /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, oOOO0O0O.oO0oooOO.OooO0O0, java.lang.Object] */
        @NotNull
        public final ResponseBody create(@NotNull ByteString byteString, @Nullable MediaType mediaType) {
            C8255OooO0o0.OooOOO0(byteString, "<this>");
            ? obj = new Object();
            obj.o0Oo0oo(byteString);
            return create((C8770OooO0O0) obj, mediaType, (long) byteString.size());
        }

        @NotNull
        public final ResponseBody create(@NotNull C8770OooO0O0 oooO0O0, @Nullable MediaType mediaType, long j) {
            C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
            return new ResponseBody$Companion$asResponseBody$1(mediaType, j, oooO0O0);
        }

        @C8197BsUTWEAMAI
        @NotNull
        public final ResponseBody create(@Nullable MediaType mediaType, @NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "content");
            return create(str, mediaType);
        }

        @C8197BsUTWEAMAI
        @NotNull
        public final ResponseBody create(@Nullable MediaType mediaType, @NotNull byte[] bArr) {
            C8255OooO0o0.OooOOO0(bArr, "content");
            return create(bArr, mediaType);
        }

        @C8197BsUTWEAMAI
        @NotNull
        public final ResponseBody create(@Nullable MediaType mediaType, @NotNull ByteString byteString) {
            C8255OooO0o0.OooOOO0(byteString, "content");
            return create(byteString, mediaType);
        }

        @C8197BsUTWEAMAI
        @NotNull
        public final ResponseBody create(@Nullable MediaType mediaType, long j, @NotNull C8770OooO0O0 oooO0O0) {
            C8255OooO0o0.OooOOO0(oooO0O0, "content");
            return create(oooO0O0, mediaType, j);
        }
    }

    private final Charset charset() {
        MediaType contentType = contentType();
        Charset charset = contentType == null ? null : contentType.charset(eyd3OXAZgV.HISPj7KHQ7);
        return charset == null ? eyd3OXAZgV.HISPj7KHQ7 : charset;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0051, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0052, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0055, code lost:
        throw r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final <T> T consumeSource(kotlin.jvm.functions.Function1<? super oOOO0O0O.oO0oooOO.C8770OooO0O0, ? extends T> r5, kotlin.jvm.functions.Function1<? super T, java.lang.Integer> r6) {
        /*
            r4 = this;
            long r0 = r4.contentLength()
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L_0x0056
            oOOO0O0O.oO0oooOO.OooO0O0 r2 = r4.source()
            java.lang.Object r5 = r5.invoke(r2)     // Catch:{ all -> 0x004f }
            r3 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r3)
            java.lang.Object r6 = r6.invoke(r5)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x004e
            long r2 = (long) r6
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L_0x002d
            goto L_0x004e
        L_0x002d:
            java.io.IOException r5 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Content-Length ("
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ") and stream length ("
            r2.append(r0)
            r2.append(r6)
            java.lang.String r6 = ") disagree"
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            r5.<init>(r6)
            throw r5
        L_0x004e:
            return r5
        L_0x004f:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x0051 }
        L_0x0051:
            r6 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r5)
            throw r6
        L_0x0056:
            java.io.IOException r5 = new java.io.IOException
            java.lang.Long r6 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "Cannot buffer entire body for content length: "
            java.lang.String r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OoooOoO(r6, r0)
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ResponseBody.consumeSource(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):java.lang.Object");
    }

    @NotNull
    public static final ResponseBody create(@NotNull String str, @Nullable MediaType mediaType) {
        return Companion.create(str, mediaType);
    }

    @NotNull
    public final InputStream byteStream() {
        return source().o0000O00();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004b, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004c, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004f, code lost:
        throw r1;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final okio.ByteString byteString() throws java.io.IOException {
        /*
            r6 = this;
            long r0 = r6.contentLength()
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L_0x0050
            oOOO0O0O.oO0oooOO.OooO0O0 r2 = r6.source()
            okio.ByteString r3 = r2.o0ooOOo()     // Catch:{ all -> 0x0049 }
            r4 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r4)
            int r2 = r3.size()
            r4 = -1
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 == 0) goto L_0x0048
            long r4 = (long) r2
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L_0x0027
            goto L_0x0048
        L_0x0027:
            java.io.IOException r3 = new java.io.IOException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Content-Length ("
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = ") and stream length ("
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = ") disagree"
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r3.<init>(r0)
            throw r3
        L_0x0048:
            return r3
        L_0x0049:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x004b }
        L_0x004b:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r0)
            throw r1
        L_0x0050:
            java.io.IOException r2 = new java.io.IOException
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = "Cannot buffer entire body for content length: "
            java.lang.String r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OoooOoO(r0, r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ResponseBody.byteString():okio.ByteString");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0048, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0049, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004c, code lost:
        throw r1;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte[] bytes() throws java.io.IOException {
        /*
            r6 = this;
            long r0 = r6.contentLength()
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L_0x004d
            oOOO0O0O.oO0oooOO.OooO0O0 r2 = r6.source()
            byte[] r3 = r2.OooooOO()     // Catch:{ all -> 0x0046 }
            r4 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r4)
            int r2 = r3.length
            r4 = -1
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 == 0) goto L_0x0045
            long r4 = (long) r2
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L_0x0024
            goto L_0x0045
        L_0x0024:
            java.io.IOException r3 = new java.io.IOException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Content-Length ("
            r4.<init>(r5)
            r4.append(r0)
            java.lang.String r0 = ") and stream length ("
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = ") disagree"
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r3.<init>(r0)
            throw r3
        L_0x0045:
            return r3
        L_0x0046:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0048 }
        L_0x0048:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r0)
            throw r1
        L_0x004d:
            java.io.IOException r2 = new java.io.IOException
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = "Cannot buffer entire body for content length: "
            java.lang.String r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OoooOoO(r0, r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ResponseBody.bytes():byte[]");
    }

    @NotNull
    public final Reader charStream() {
        Reader reader2 = this.reader;
        if (reader2 != null) {
            return reader2;
        }
        BomAwareReader bomAwareReader = new BomAwareReader(source(), charset());
        this.reader = bomAwareReader;
        return bomAwareReader;
    }

    public void close() {
        Util.closeQuietly((Closeable) source());
    }

    public abstract long contentLength();

    @Nullable
    public abstract MediaType contentType();

    @NotNull
    public abstract C8770OooO0O0 source();

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001b, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0017, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0018, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r1);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String string() throws java.io.IOException {
        /*
            r3 = this;
            oOOO0O0O.oO0oooOO.OooO0O0 r0 = r3.source()
            java.nio.charset.Charset r1 = r3.charset()     // Catch:{ all -> 0x0015 }
            java.nio.charset.Charset r1 = okhttp3.internal.Util.readBomAsCharset(r0, r1)     // Catch:{ all -> 0x0015 }
            java.lang.String r1 = r0.o00oO0o(r1)     // Catch:{ all -> 0x0015 }
            r2 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r2)
            return r1
        L_0x0015:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0017 }
        L_0x0017:
            r2 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.ResponseBody.string():java.lang.String");
    }

    @NotNull
    public static final ResponseBody create(@NotNull C8770OooO0O0 oooO0O0, @Nullable MediaType mediaType, long j) {
        return Companion.create(oooO0O0, mediaType, j);
    }

    @C8197BsUTWEAMAI
    @NotNull
    public static final ResponseBody create(@Nullable MediaType mediaType, long j, @NotNull C8770OooO0O0 oooO0O0) {
        return Companion.create(mediaType, j, oooO0O0);
    }

    @C8197BsUTWEAMAI
    @NotNull
    public static final ResponseBody create(@Nullable MediaType mediaType, @NotNull String str) {
        return Companion.create(mediaType, str);
    }

    @C8197BsUTWEAMAI
    @NotNull
    public static final ResponseBody create(@Nullable MediaType mediaType, @NotNull ByteString byteString) {
        return Companion.create(mediaType, byteString);
    }

    @C8197BsUTWEAMAI
    @NotNull
    public static final ResponseBody create(@Nullable MediaType mediaType, @NotNull byte[] bArr) {
        return Companion.create(mediaType, bArr);
    }

    @NotNull
    public static final ResponseBody create(@NotNull ByteString byteString, @Nullable MediaType mediaType) {
        return Companion.create(byteString, mediaType);
    }

    @NotNull
    public static final ResponseBody create(@NotNull byte[] bArr, @Nullable MediaType mediaType) {
        return Companion.create(bArr, mediaType);
    }
}
