package okhttp3;

import com.ironsource.dc;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MediaType {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    public static final Pattern PARAMETER = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    @NotNull
    private static final String QUOTED = "\"([^\"]*)\"";
    @NotNull
    private static final String TOKEN = "([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)";
    /* access modifiers changed from: private */
    public static final Pattern TYPE_SUBTYPE = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    @NotNull
    private final String mediaType;
    @NotNull
    private final String[] parameterNamesAndValues;
    @NotNull
    private final String subtype;
    @NotNull
    private final String type;

    public static final class Companion {
        private Companion() {
        }

        @C8197BsUTWEAMAI
        @NotNull
        /* renamed from: -deprecated_get  reason: not valid java name */
        public final MediaType m4533deprecated_get(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "mediaType");
            return get(str);
        }

        @C8197BsUTWEAMAI
        @Nullable
        /* renamed from: -deprecated_parse  reason: not valid java name */
        public final MediaType m4534deprecated_parse(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "mediaType");
            return parse(str);
        }

        @NotNull
        public final MediaType get(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "<this>");
            Matcher matcher = MediaType.TYPE_SUBTYPE.matcher(str);
            if (matcher.lookingAt()) {
                String group = matcher.group(1);
                C8255OooO0o0.OooOO0o(group, "typeSubtype.group(1)");
                Locale locale = Locale.US;
                String OooO0o = OooOOO0.OooO0o(locale, "US", group, locale, "this as java.lang.String).toLowerCase(locale)");
                String group2 = matcher.group(2);
                C8255OooO0o0.OooOO0o(group2, "typeSubtype.group(2)");
                String lowerCase = group2.toLowerCase(locale);
                C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                ArrayList arrayList = new ArrayList();
                Matcher matcher2 = MediaType.PARAMETER.matcher(str);
                int end = matcher.end();
                while (end < str.length()) {
                    matcher2.region(end, str.length());
                    if (matcher2.lookingAt()) {
                        String group3 = matcher2.group(1);
                        if (group3 == null) {
                            end = matcher2.end();
                        } else {
                            String group4 = matcher2.group(2);
                            if (group4 == null) {
                                group4 = matcher2.group(3);
                            } else if (C8337OooOOo0.o0ooOOo(group4, "'", false) && C8337OooOOo0.o00O0O(group4, "'", false) && group4.length() > 2) {
                                group4 = group4.substring(1, group4.length() - 1);
                                C8255OooO0o0.OooOO0o(group4, "this as java.lang.String…ing(startIndex, endIndex)");
                            }
                            arrayList.add(group3);
                            arrayList.add(group4);
                            end = matcher2.end();
                        }
                    } else {
                        StringBuilder sb = new StringBuilder("Parameter is not formatted correctly: \"");
                        String substring = str.substring(end);
                        C8255OooO0o0.OooOO0o(substring, "this as java.lang.String).substring(startIndex)");
                        sb.append(substring);
                        sb.append("\" for: \"");
                        throw new IllegalArgumentException(OooOOO0.OooO0OO(sb, str, '\"').toString());
                    }
                }
                Object[] array = arrayList.toArray(new String[0]);
                if (array != null) {
                    return new MediaType(str, OooO0o, lowerCase, (String[]) array, (C8263OyIbF7L6XB) null);
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            throw new IllegalArgumentException(OooOOO0.eyd3OXAZgV('\"', "No subtype found for: \"", str).toString());
        }

        @Nullable
        public final MediaType parse(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "<this>");
            try {
                return get(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public /* synthetic */ MediaType(String str, String str2, String str3, String[] strArr, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, str2, str3, strArr);
    }

    public static /* synthetic */ Charset charset$default(MediaType mediaType2, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = null;
        }
        return mediaType2.charset(charset);
    }

    @NotNull
    public static final MediaType get(@NotNull String str) {
        return Companion.get(str);
    }

    @Nullable
    public static final MediaType parse(@NotNull String str) {
        return Companion.parse(str);
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_subtype  reason: not valid java name */
    public final String m4531deprecated_subtype() {
        return this.subtype;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_type  reason: not valid java name */
    public final String m4532deprecated_type() {
        return this.type;
    }

    @Nullable
    public final Charset charset() {
        return charset$default(this, (Charset) null, 1, (Object) null);
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof MediaType) && C8255OooO0o0.OooO0o(((MediaType) obj).mediaType, this.mediaType);
    }

    public int hashCode() {
        return this.mediaType.hashCode();
    }

    @Nullable
    public final String parameter(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        int i = 0;
        int OooOOOo = SJowARcXwM.OooOOOo(0, this.parameterNamesAndValues.length - 1, 2);
        if (OooOOOo < 0) {
            return null;
        }
        while (true) {
            int i2 = i + 2;
            if (C8337OooOOo0.o00Oo0(this.parameterNamesAndValues[i], str, true)) {
                return this.parameterNamesAndValues[i + 1];
            }
            if (i == OooOOOo) {
                return null;
            }
            i = i2;
        }
    }

    @NotNull
    public final String subtype() {
        return this.subtype;
    }

    @NotNull
    public String toString() {
        return this.mediaType;
    }

    @NotNull
    public final String type() {
        return this.type;
    }

    private MediaType(String str, String str2, String str3, String[] strArr) {
        this.mediaType = str;
        this.type = str2;
        this.subtype = str3;
        this.parameterNamesAndValues = strArr;
    }

    @Nullable
    public final Charset charset(@Nullable Charset charset) {
        String parameter = parameter(dc.M);
        if (parameter == null) {
            return charset;
        }
        try {
            return Charset.forName(parameter);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }
}
