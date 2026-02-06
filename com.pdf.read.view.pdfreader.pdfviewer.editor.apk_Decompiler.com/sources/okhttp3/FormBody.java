package okhttp3;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.C8769OooO00o;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FormBody extends RequestBody {
    @NotNull
    private static final MediaType CONTENT_TYPE = MediaType.Companion.get("application/x-www-form-urlencoded");
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private final List<String> encodedNames;
    @NotNull
    private final List<String> encodedValues;

    public static final class Builder {
        @Nullable
        private final Charset charset;
        @NotNull
        private final List<String> names;
        @NotNull
        private final List<String> values;

        public Builder() {
            this((Charset) null, 1, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final Builder add(@NotNull String str, @NotNull String str2) {
            String str3 = str;
            C8255OooO0o0.OooOOO0(str3, "name");
            C8255OooO0o0.OooOOO0(str2, "value");
            HttpUrl.Companion companion = HttpUrl.Companion;
            this.names.add(HttpUrl.Companion.canonicalize$okhttp$default(companion, str3, 0, 0, HttpUrl.FORM_ENCODE_SET, false, false, true, false, this.charset, 91, (Object) null));
            this.values.add(HttpUrl.Companion.canonicalize$okhttp$default(companion, str2, 0, 0, HttpUrl.FORM_ENCODE_SET, false, false, true, false, this.charset, 91, (Object) null));
            return this;
        }

        @NotNull
        public final Builder addEncoded(@NotNull String str, @NotNull String str2) {
            String str3 = str;
            C8255OooO0o0.OooOOO0(str3, "name");
            C8255OooO0o0.OooOOO0(str2, "value");
            HttpUrl.Companion companion = HttpUrl.Companion;
            this.names.add(HttpUrl.Companion.canonicalize$okhttp$default(companion, str3, 0, 0, HttpUrl.FORM_ENCODE_SET, true, false, true, false, this.charset, 83, (Object) null));
            this.values.add(HttpUrl.Companion.canonicalize$okhttp$default(companion, str2, 0, 0, HttpUrl.FORM_ENCODE_SET, true, false, true, false, this.charset, 83, (Object) null));
            return this;
        }

        @NotNull
        public final FormBody build() {
            return new FormBody(this.names, this.values);
        }

        public Builder(@Nullable Charset charset2) {
            this.charset = charset2;
            this.names = new ArrayList();
            this.values = new ArrayList();
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Builder(Charset charset2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
            this((i & 1) != 0 ? null : charset2);
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public FormBody(@NotNull List<String> list, @NotNull List<String> list2) {
        C8255OooO0o0.OooOOO0(list, "encodedNames");
        C8255OooO0o0.OooOOO0(list2, "encodedValues");
        this.encodedNames = Util.toImmutableList(list);
        this.encodedValues = Util.toImmutableList(list2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: oOOO0O0O.oO0oooOO.OyIbF7L6XB} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: oOOO0O0O.oO0oooOO.OyIbF7L6XB} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: oOOO0O0O.oO0oooOO.OyIbF7L6XB} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final long writeOrCountBytes(oOOO0O0O.oO0oooOO.C8769OooO00o r5, boolean r6) {
        /*
            r4 = this;
            if (r6 == 0) goto L_0x0008
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r5 = new oOOO0O0O.oO0oooOO.OyIbF7L6XB
            r5.<init>()
            goto L_0x000f
        L_0x0008:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r5)
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r5 = r5.HISPj7KHQ7()
        L_0x000f:
            java.util.List<java.lang.String> r0 = r4.encodedNames
            int r0 = r0.size()
            r1 = 0
        L_0x0016:
            if (r1 >= r0) goto L_0x003e
            int r2 = r1 + 1
            if (r1 <= 0) goto L_0x0021
            r3 = 38
            r5.o00000o0(r3)
        L_0x0021:
            java.util.List<java.lang.String> r3 = r4.encodedNames
            java.lang.Object r3 = r3.get(r1)
            java.lang.String r3 = (java.lang.String) r3
            r5.o0000OOo(r3)
            r3 = 61
            r5.o00000o0(r3)
            java.util.List<java.lang.String> r3 = r4.encodedValues
            java.lang.Object r1 = r3.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            r5.o0000OOo(r1)
            r1 = r2
            goto L_0x0016
        L_0x003e:
            if (r6 == 0) goto L_0x0048
            long r0 = r5.o000oOoO()
            r5.Wja3o2vx62()
            goto L_0x004a
        L_0x0048:
            r0 = 0
        L_0x004a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.FormBody.writeOrCountBytes(oOOO0O0O.oO0oooOO.OooO00o, boolean):long");
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_size  reason: not valid java name */
    public final int m4497deprecated_size() {
        return size();
    }

    public long contentLength() {
        return writeOrCountBytes((C8769OooO00o) null, true);
    }

    @NotNull
    public MediaType contentType() {
        return CONTENT_TYPE;
    }

    @NotNull
    public final String encodedName(int i) {
        return this.encodedNames.get(i);
    }

    @NotNull
    public final String encodedValue(int i) {
        return this.encodedValues.get(i);
    }

    @NotNull
    public final String name(int i) {
        return HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, encodedName(i), 0, 0, true, 3, (Object) null);
    }

    public final int size() {
        return this.encodedNames.size();
    }

    @NotNull
    public final String value(int i) {
        return HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, encodedValue(i), 0, 0, true, 3, (Object) null);
    }

    public void writeTo(@NotNull C8769OooO00o oooO00o) throws IOException {
        C8255OooO0o0.OooOOO0(oooO00o, "sink");
        writeOrCountBytes(oooO00o, false);
    }
}
