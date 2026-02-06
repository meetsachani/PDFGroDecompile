package okhttp3;

import com.ironsource.dc;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8769OooO00o;
import oOOO0O0O.oO0oooOO.C8771OooO0OO;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.internal.Util;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MultipartBody extends RequestBody {
    @NotNull
    public static final MediaType ALTERNATIVE;
    @NotNull
    private static final byte[] COLONSPACE = {58, 32};
    @NotNull
    private static final byte[] CRLF = {13, 10};
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final byte[] DASHDASH = {45, 45};
    @NotNull
    public static final MediaType DIGEST;
    @NotNull
    public static final MediaType FORM;
    @NotNull
    public static final MediaType MIXED;
    @NotNull
    public static final MediaType PARALLEL;
    @NotNull
    private final ByteString boundaryByteString;
    private long contentLength = -1;
    @NotNull
    private final MediaType contentType;
    @NotNull
    private final List<Part> parts;
    @NotNull
    private final MediaType type;

    public static final class Builder {
        @NotNull
        private final ByteString boundary;
        @NotNull
        private final List<Part> parts;
        @NotNull
        private MediaType type;

        public Builder() {
            this((String) null, 1, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final Builder addFormDataPart(@NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(str, "name");
            C8255OooO0o0.OooOOO0(str2, "value");
            addPart(Part.Companion.createFormData(str, str2));
            return this;
        }

        @NotNull
        public final Builder addPart(@NotNull RequestBody requestBody) {
            C8255OooO0o0.OooOOO0(requestBody, "body");
            addPart(Part.Companion.create(requestBody));
            return this;
        }

        @NotNull
        public final MultipartBody build() {
            if (!this.parts.isEmpty()) {
                return new MultipartBody(this.boundary, this.type, Util.toImmutableList(this.parts));
            }
            throw new IllegalStateException("Multipart body must have at least one part.".toString());
        }

        @NotNull
        public final Builder setType(@NotNull MediaType mediaType) {
            C8255OooO0o0.OooOOO0(mediaType, "type");
            if (C8255OooO0o0.OooO0o(mediaType.type(), "multipart")) {
                this.type = mediaType;
                return this;
            }
            throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(mediaType, "multipart != ").toString());
        }

        public Builder(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "boundary");
            ByteString.Companion.getClass();
            this.boundary = C8771OooO0OO.eyd3OXAZgV(str);
            this.type = MultipartBody.MIXED;
            this.parts = new ArrayList();
        }

        @NotNull
        public final Builder addFormDataPart(@NotNull String str, @Nullable String str2, @NotNull RequestBody requestBody) {
            C8255OooO0o0.OooOOO0(str, "name");
            C8255OooO0o0.OooOOO0(requestBody, "body");
            addPart(Part.Companion.createFormData(str, str2, requestBody));
            return this;
        }

        @NotNull
        public final Builder addPart(@Nullable Headers headers, @NotNull RequestBody requestBody) {
            C8255OooO0o0.OooOOO0(requestBody, "body");
            addPart(Part.Companion.create(headers, requestBody));
            return this;
        }

        @NotNull
        public final Builder addPart(@NotNull Part part) {
            C8255OooO0o0.OooOOO0(part, "part");
            this.parts.add(part);
            return this;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Builder(String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
            this((i & 1) != 0 ? OooOOO0.cWbN6pumKk("randomUUID().toString()") : str);
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public final void appendQuotedString$okhttp(@NotNull StringBuilder sb, @NotNull String str) {
            C8255OooO0o0.OooOOO0(sb, "<this>");
            C8255OooO0o0.OooOOO0(str, "key");
            sb.append('\"');
            int length = str.length();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                char charAt = str.charAt(i);
                if (charAt == 10) {
                    sb.append("%0A");
                } else if (charAt == 13) {
                    sb.append("%0D");
                } else if (charAt == '\"') {
                    sb.append("%22");
                } else {
                    sb.append(charAt);
                }
                i = i2;
            }
            sb.append('\"');
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class Part {
        @NotNull
        public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
        @NotNull
        private final RequestBody body;
        @Nullable
        private final Headers headers;

        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final Part create(@NotNull RequestBody requestBody) {
                C8255OooO0o0.OooOOO0(requestBody, "body");
                return create((Headers) null, requestBody);
            }

            @NotNull
            public final Part createFormData(@NotNull String str, @NotNull String str2) {
                C8255OooO0o0.OooOOO0(str, "name");
                C8255OooO0o0.OooOOO0(str2, "value");
                return createFormData(str, (String) null, RequestBody.Companion.create$default(RequestBody.Companion, str2, (MediaType) null, 1, (Object) null));
            }

            public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
                this();
            }

            @NotNull
            public final Part create(@Nullable Headers headers, @NotNull RequestBody requestBody) {
                String str;
                C8255OooO0o0.OooOOO0(requestBody, "body");
                if ((headers == null ? null : headers.get(dc.K)) == null) {
                    if (headers == null) {
                        str = null;
                    } else {
                        str = headers.get("Content-Length");
                    }
                    if (str == null) {
                        return new Part(headers, requestBody, (C8263OyIbF7L6XB) null);
                    }
                    throw new IllegalArgumentException("Unexpected header: Content-Length".toString());
                }
                throw new IllegalArgumentException("Unexpected header: Content-Type".toString());
            }

            @NotNull
            public final Part createFormData(@NotNull String str, @Nullable String str2, @NotNull RequestBody requestBody) {
                C8255OooO0o0.OooOOO0(str, "name");
                C8255OooO0o0.OooOOO0(requestBody, "body");
                StringBuilder sb = new StringBuilder();
                sb.append("form-data; name=");
                Companion companion = MultipartBody.Companion;
                companion.appendQuotedString$okhttp(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    companion.appendQuotedString$okhttp(sb, str2);
                }
                String sb2 = sb.toString();
                C8255OooO0o0.OooOO0o(sb2, "StringBuilder().apply(builderAction).toString()");
                return create(new Headers.Builder().addUnsafeNonAscii("Content-Disposition", sb2).build(), requestBody);
            }
        }

        public /* synthetic */ Part(Headers headers2, RequestBody requestBody, C8263OyIbF7L6XB oyIbF7L6XB) {
            this(headers2, requestBody);
        }

        @NotNull
        public static final Part create(@Nullable Headers headers2, @NotNull RequestBody requestBody) {
            return Companion.create(headers2, requestBody);
        }

        @NotNull
        public static final Part createFormData(@NotNull String str, @NotNull String str2) {
            return Companion.createFormData(str, str2);
        }

        @C8197BsUTWEAMAI
        @NotNull
        /* renamed from: -deprecated_body  reason: not valid java name */
        public final RequestBody m4539deprecated_body() {
            return this.body;
        }

        @C8197BsUTWEAMAI
        @Nullable
        /* renamed from: -deprecated_headers  reason: not valid java name */
        public final Headers m4540deprecated_headers() {
            return this.headers;
        }

        @NotNull
        public final RequestBody body() {
            return this.body;
        }

        @Nullable
        public final Headers headers() {
            return this.headers;
        }

        private Part(Headers headers2, RequestBody requestBody) {
            this.headers = headers2;
            this.body = requestBody;
        }

        @NotNull
        public static final Part create(@NotNull RequestBody requestBody) {
            return Companion.create(requestBody);
        }

        @NotNull
        public static final Part createFormData(@NotNull String str, @Nullable String str2, @NotNull RequestBody requestBody) {
            return Companion.createFormData(str, str2, requestBody);
        }
    }

    static {
        MediaType.Companion companion = MediaType.Companion;
        MIXED = companion.get("multipart/mixed");
        ALTERNATIVE = companion.get("multipart/alternative");
        DIGEST = companion.get("multipart/digest");
        PARALLEL = companion.get("multipart/parallel");
        FORM = companion.get("multipart/form-data");
    }

    public MultipartBody(@NotNull ByteString byteString, @NotNull MediaType mediaType, @NotNull List<Part> list) {
        C8255OooO0o0.OooOOO0(byteString, "boundaryByteString");
        C8255OooO0o0.OooOOO0(mediaType, "type");
        C8255OooO0o0.OooOOO0(list, "parts");
        this.boundaryByteString = byteString;
        this.type = mediaType;
        this.parts = list;
        MediaType.Companion companion = MediaType.Companion;
        this.contentType = companion.get(mediaType + "; boundary=" + boundary());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: oOOO0O0O.oO0oooOO.OooO00o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: oOOO0O0O.oO0oooOO.OyIbF7L6XB} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: oOOO0O0O.oO0oooOO.OyIbF7L6XB} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: oOOO0O0O.oO0oooOO.OyIbF7L6XB} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v4, resolved type: oOOO0O0O.oO0oooOO.OooO00o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v5, resolved type: oOOO0O0O.oO0oooOO.OooO00o} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final long writeOrCountBytes(oOOO0O0O.oO0oooOO.C8769OooO00o r14, boolean r15) throws java.io.IOException {
        /*
            r13 = this;
            if (r15 == 0) goto L_0x0009
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r14 = new oOOO0O0O.oO0oooOO.OyIbF7L6XB
            r14.<init>()
            r0 = r14
            goto L_0x000a
        L_0x0009:
            r0 = 0
        L_0x000a:
            java.util.List<okhttp3.MultipartBody$Part> r1 = r13.parts
            int r1 = r1.size()
            r2 = 0
            r3 = 0
            r5 = r2
        L_0x0014:
            if (r5 >= r1) goto L_0x00b0
            int r6 = r5 + 1
            java.util.List<okhttp3.MultipartBody$Part> r7 = r13.parts
            java.lang.Object r5 = r7.get(r5)
            okhttp3.MultipartBody$Part r5 = (okhttp3.MultipartBody.Part) r5
            okhttp3.Headers r7 = r5.headers()
            okhttp3.RequestBody r5 = r5.body()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r14)
            byte[] r8 = DASHDASH
            r14.write(r8)
            okio.ByteString r8 = r13.boundaryByteString
            r14.o000000O(r8)
            byte[] r8 = CRLF
            r14.write(r8)
            if (r7 == 0) goto L_0x0062
            int r8 = r7.size()
            r9 = r2
        L_0x0041:
            if (r9 >= r8) goto L_0x0062
            int r10 = r9 + 1
            java.lang.String r11 = r7.name(r9)
            oOOO0O0O.oO0oooOO.OooO00o r11 = r14.OooOoO(r11)
            byte[] r12 = COLONSPACE
            oOOO0O0O.oO0oooOO.OooO00o r11 = r11.write(r12)
            java.lang.String r9 = r7.value(r9)
            oOOO0O0O.oO0oooOO.OooO00o r9 = r11.OooOoO(r9)
            byte[] r11 = CRLF
            r9.write(r11)
            r9 = r10
            goto L_0x0041
        L_0x0062:
            okhttp3.MediaType r7 = r5.contentType()
            if (r7 == 0) goto L_0x007b
            java.lang.String r8 = "Content-Type: "
            oOOO0O0O.oO0oooOO.OooO00o r8 = r14.OooOoO(r8)
            java.lang.String r7 = r7.toString()
            oOOO0O0O.oO0oooOO.OooO00o r7 = r8.OooOoO(r7)
            byte[] r8 = CRLF
            r7.write(r8)
        L_0x007b:
            long r7 = r5.contentLength()
            r9 = -1
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 == 0) goto L_0x0095
            java.lang.String r9 = "Content-Length: "
            oOOO0O0O.oO0oooOO.OooO00o r9 = r14.OooOoO(r9)
            oOOO0O0O.oO0oooOO.OooO00o r9 = r9.OoooO(r7)
            byte[] r10 = CRLF
            r9.write(r10)
            goto L_0x009e
        L_0x0095:
            if (r15 == 0) goto L_0x009e
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            r0.Wja3o2vx62()
            return r9
        L_0x009e:
            byte[] r9 = CRLF
            r14.write(r9)
            if (r15 == 0) goto L_0x00a7
            long r3 = r3 + r7
            goto L_0x00aa
        L_0x00a7:
            r5.writeTo(r14)
        L_0x00aa:
            r14.write(r9)
            r5 = r6
            goto L_0x0014
        L_0x00b0:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r14)
            byte[] r1 = DASHDASH
            r14.write(r1)
            okio.ByteString r2 = r13.boundaryByteString
            r14.o000000O(r2)
            r14.write(r1)
            byte[] r1 = CRLF
            r14.write(r1)
            if (r15 == 0) goto L_0x00d2
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            long r14 = r0.o000oOoO()
            long r3 = r3 + r14
            r0.Wja3o2vx62()
        L_0x00d2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.MultipartBody.writeOrCountBytes(oOOO0O0O.oO0oooOO.OooO00o, boolean):long");
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_boundary  reason: not valid java name */
    public final String m4535deprecated_boundary() {
        return boundary();
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_parts  reason: not valid java name */
    public final List<Part> m4536deprecated_parts() {
        return this.parts;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_size  reason: not valid java name */
    public final int m4537deprecated_size() {
        return size();
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_type  reason: not valid java name */
    public final MediaType m4538deprecated_type() {
        return this.type;
    }

    @NotNull
    public final String boundary() {
        return this.boundaryByteString.utf8();
    }

    public long contentLength() throws IOException {
        long j = this.contentLength;
        if (j != -1) {
            return j;
        }
        long writeOrCountBytes = writeOrCountBytes((C8769OooO00o) null, true);
        this.contentLength = writeOrCountBytes;
        return writeOrCountBytes;
    }

    @NotNull
    public MediaType contentType() {
        return this.contentType;
    }

    @NotNull
    public final Part part(int i) {
        return this.parts.get(i);
    }

    @NotNull
    public final List<Part> parts() {
        return this.parts;
    }

    public final int size() {
        return this.parts.size();
    }

    @NotNull
    public final MediaType type() {
        return this.type;
    }

    public void writeTo(@NotNull C8769OooO00o oooO00o) throws IOException {
        C8255OooO0o0.OooOOO0(oooO00o, "sink");
        writeOrCountBytes(oooO00o, false);
    }
}
