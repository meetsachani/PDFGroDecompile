package oOOO0O0O.oOOOOo0o;

import com.ironsource.dc;
import java.util.regex.Pattern;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;

/* renamed from: oOOO0O0O.oOOOOo0o.Oooo0OO  reason: case insensitive filesystem */
public final class C9287Oooo0OO {
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final String PATH_SEGMENT_ALWAYS_ENCODE_SET = " \"<>^`{}|\\?#";
    private static final Pattern PATH_TRAVERSAL = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    private final HttpUrl baseUrl;
    private RequestBody body;
    private MediaType contentType;
    private FormBody.Builder formBuilder;
    private final boolean hasBody;
    private final Headers.Builder headersBuilder;
    private final String method;
    private MultipartBody.Builder multipartBuilder;
    private String relativeUrl;
    private final Request.Builder requestBuilder = new Request.Builder();
    private HttpUrl.Builder urlBuilder;

    public C9287Oooo0OO(String str, HttpUrl httpUrl, String str2, Headers headers, MediaType mediaType, boolean z, boolean z2, boolean z3) {
        this.method = str;
        this.baseUrl = httpUrl;
        this.relativeUrl = str2;
        this.contentType = mediaType;
        this.hasBody = z;
        if (headers != null) {
            this.headersBuilder = headers.newBuilder();
        } else {
            this.headersBuilder = new Headers.Builder();
        }
        if (z2) {
            this.formBuilder = new FormBody.Builder();
        } else if (z3) {
            MultipartBody.Builder builder = new MultipartBody.Builder();
            this.multipartBuilder = builder;
            builder.setType(MultipartBody.FORM);
        }
    }

    public final void BsUTWEAMAI(MultipartBody.Part part) {
        this.multipartBuilder.addPart(part);
    }

    public final void DxDJysLV5r(Headers headers, RequestBody requestBody) {
        this.multipartBuilder.addPart(headers, requestBody);
    }

    public final void HISPj7KHQ7(String str, String str2, boolean z) {
        if (z) {
            this.formBuilder.addEncoded(str, str2);
        } else {
            this.formBuilder.add(str, str2);
        }
    }

    public final void OooO00o(RequestBody requestBody) {
        this.body = requestBody;
    }

    public final void OooO0O0(Object obj) {
        this.relativeUrl = obj.toString();
    }

    public final Request.Builder OyIbF7L6XB() {
        HttpUrl httpUrl;
        HttpUrl.Builder builder = this.urlBuilder;
        if (builder != null) {
            httpUrl = builder.build();
        } else {
            httpUrl = this.baseUrl.resolve(this.relativeUrl);
            if (httpUrl == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.baseUrl + ", Relative: " + this.relativeUrl);
            }
        }
        C9286Oooo0O0 oooo0O0 = this.body;
        if (oooo0O0 == null) {
            FormBody.Builder builder2 = this.formBuilder;
            if (builder2 != null) {
                oooo0O0 = builder2.build();
            } else {
                MultipartBody.Builder builder3 = this.multipartBuilder;
                if (builder3 != null) {
                    oooo0O0 = builder3.build();
                } else if (this.hasBody) {
                    oooo0O0 = RequestBody.create((MediaType) null, new byte[0]);
                }
            }
        }
        MediaType mediaType = this.contentType;
        if (mediaType != null) {
            if (oooo0O0 != null) {
                oooo0O0 = new C9286Oooo0O0(oooo0O0, mediaType);
            } else {
                this.headersBuilder.add(dc.K, mediaType.toString());
            }
        }
        return this.requestBuilder.url(httpUrl).headers(this.headersBuilder.build()).method(this.method, oooo0O0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: oOOO0O0O.oO0oooOO.OyIbF7L6XB} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: oOOO0O0O.oO0oooOO.OyIbF7L6XB} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: oOOO0O0O.oO0oooOO.OyIbF7L6XB} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: oOOO0O0O.oO0oooOO.OyIbF7L6XB} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v13, resolved type: oOOO0O0O.oO0oooOO.OyIbF7L6XB} */
    /* JADX WARNING: type inference failed for: r5v4, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void R7N8DF4OVS(java.lang.String r17, java.lang.String r18, boolean r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            java.lang.String r2 = r0.relativeUrl
            if (r2 == 0) goto L_0x00db
            int r2 = r18.length()
            r3 = 0
            r4 = r3
        L_0x000e:
            if (r4 >= r2) goto L_0x00a4
            int r5 = r1.codePointAt(r4)
            r6 = 37
            r7 = 47
            r8 = -1
            java.lang.String r9 = " \"<>^`{}|\\?#"
            r10 = 127(0x7f, float:1.78E-43)
            r11 = 32
            if (r5 < r11) goto L_0x0036
            if (r5 >= r10) goto L_0x0036
            int r12 = r9.indexOf(r5)
            if (r12 != r8) goto L_0x0036
            if (r19 != 0) goto L_0x0030
            if (r5 == r7) goto L_0x0036
            if (r5 != r6) goto L_0x0030
            goto L_0x0036
        L_0x0030:
            int r5 = java.lang.Character.charCount(r5)
            int r4 = r4 + r5
            goto L_0x000e
        L_0x0036:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r5 = new oOOO0O0O.oO0oooOO.OyIbF7L6XB
            r5.<init>()
            r5.o0000OOO(r3, r4, r1)
            r3 = 0
        L_0x003f:
            if (r4 >= r2) goto L_0x009f
            int r12 = r1.codePointAt(r4)
            if (r19 == 0) goto L_0x0058
            r13 = 9
            if (r12 == r13) goto L_0x0099
            r13 = 10
            if (r12 == r13) goto L_0x0099
            r13 = 12
            if (r12 == r13) goto L_0x0099
            r13 = 13
            if (r12 != r13) goto L_0x0058
            goto L_0x0099
        L_0x0058:
            if (r12 < r11) goto L_0x006d
            if (r12 >= r10) goto L_0x006d
            int r13 = r9.indexOf(r12)
            if (r13 != r8) goto L_0x006d
            if (r19 != 0) goto L_0x0069
            if (r12 == r7) goto L_0x006d
            if (r12 != r6) goto L_0x0069
            goto L_0x006d
        L_0x0069:
            r5.o0000Oo0(r12)
            goto L_0x0099
        L_0x006d:
            if (r3 != 0) goto L_0x0074
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r3 = new oOOO0O0O.oO0oooOO.OyIbF7L6XB
            r3.<init>()
        L_0x0074:
            r3.o0000Oo0(r12)
        L_0x0077:
            boolean r13 = r3.Oooooo0()
            if (r13 != 0) goto L_0x0099
            byte r13 = r3.readByte()
            r14 = r13 & 255(0xff, float:3.57E-43)
            r5.o00000o0(r6)
            char[] r15 = HEX_DIGITS
            int r14 = r14 >> 4
            r14 = r14 & 15
            char r14 = r15[r14]
            r5.o00000o0(r14)
            r13 = r13 & 15
            char r13 = r15[r13]
            r5.o00000o0(r13)
            goto L_0x0077
        L_0x0099:
            int r12 = java.lang.Character.charCount(r12)
            int r4 = r4 + r12
            goto L_0x003f
        L_0x009f:
            java.lang.String r2 = r5.Oooo0o0()
            goto L_0x00a5
        L_0x00a4:
            r2 = r1
        L_0x00a5:
            java.lang.String r3 = r0.relativeUrl
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "{"
            r4.<init>(r5)
            r5 = r17
            r4.append(r5)
            java.lang.String r5 = "}"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r2 = r3.replace(r4, r2)
            java.util.regex.Pattern r3 = PATH_TRAVERSAL
            java.util.regex.Matcher r3 = r3.matcher(r2)
            boolean r3 = r3.matches()
            if (r3 != 0) goto L_0x00cf
            r0.relativeUrl = r2
            return
        L_0x00cf:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "@Path parameters shouldn't perform path traversal ('.' or '..'): "
            java.lang.String r1 = r3.concat(r1)
            r2.<init>(r1)
            throw r2
        L_0x00db:
            java.lang.AssertionError r1 = new java.lang.AssertionError
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOOOo0o.C9287Oooo0OO.R7N8DF4OVS(java.lang.String, java.lang.String, boolean):void");
    }

    public final void SJowARcXwM(Class cls, Object obj) {
        this.requestBuilder.tag(cls, obj);
    }

    public final void Wja3o2vx62(String str, String str2) {
        if (dc.K.equalsIgnoreCase(str)) {
            try {
                this.contentType = MediaType.get(str2);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(C0810OooO0o.OooO0o("Malformed content type: ", str2), e);
            }
        } else {
            this.headersBuilder.add(str, str2);
        }
    }

    public final void cWbN6pumKk(String str, String str2, boolean z) {
        String str3 = this.relativeUrl;
        if (str3 != null) {
            HttpUrl.Builder newBuilder = this.baseUrl.newBuilder(str3);
            this.urlBuilder = newBuilder;
            if (newBuilder != null) {
                this.relativeUrl = null;
            } else {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.baseUrl + ", Relative: " + this.relativeUrl);
            }
        }
        if (z) {
            this.urlBuilder.addEncodedQueryParameter(str, str2);
        } else {
            this.urlBuilder.addQueryParameter(str, str2);
        }
    }

    public final void eyd3OXAZgV(Headers headers) {
        this.headersBuilder.addAll(headers);
    }
}
