package okhttp3;

import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CacheControl {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final CacheControl FORCE_CACHE = new Builder().onlyIfCached().maxStale(Integer.MAX_VALUE, TimeUnit.SECONDS).build();
    @NotNull
    public static final CacheControl FORCE_NETWORK = new Builder().noCache().build();
    @Nullable
    private String headerValue;
    private final boolean immutable;
    private final boolean isPrivate;
    private final boolean isPublic;
    private final int maxAgeSeconds;
    private final int maxStaleSeconds;
    private final int minFreshSeconds;
    private final boolean mustRevalidate;
    private final boolean noCache;
    private final boolean noStore;
    private final boolean noTransform;
    private final boolean onlyIfCached;
    private final int sMaxAgeSeconds;

    public static final class Builder {
        private boolean immutable;
        private int maxAgeSeconds = -1;
        private int maxStaleSeconds = -1;
        private int minFreshSeconds = -1;
        private boolean noCache;
        private boolean noStore;
        private boolean noTransform;
        private boolean onlyIfCached;

        private final int clampToInt(long j) {
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int) j;
        }

        @NotNull
        public final CacheControl build() {
            return new CacheControl(this.noCache, this.noStore, this.maxAgeSeconds, -1, false, false, false, this.maxStaleSeconds, this.minFreshSeconds, this.onlyIfCached, this.noTransform, this.immutable, (String) null, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public final Builder immutable() {
            this.immutable = true;
            return this;
        }

        @NotNull
        public final Builder maxAge(int i, @NotNull TimeUnit timeUnit) {
            C8255OooO0o0.OooOOO0(timeUnit, "timeUnit");
            if (i >= 0) {
                this.maxAgeSeconds = clampToInt(timeUnit.toSeconds((long) i));
                return this;
            }
            throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(Integer.valueOf(i), "maxAge < 0: ").toString());
        }

        @NotNull
        public final Builder maxStale(int i, @NotNull TimeUnit timeUnit) {
            C8255OooO0o0.OooOOO0(timeUnit, "timeUnit");
            if (i >= 0) {
                this.maxStaleSeconds = clampToInt(timeUnit.toSeconds((long) i));
                return this;
            }
            throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(Integer.valueOf(i), "maxStale < 0: ").toString());
        }

        @NotNull
        public final Builder minFresh(int i, @NotNull TimeUnit timeUnit) {
            C8255OooO0o0.OooOOO0(timeUnit, "timeUnit");
            if (i >= 0) {
                this.minFreshSeconds = clampToInt(timeUnit.toSeconds((long) i));
                return this;
            }
            throw new IllegalArgumentException(C8255OooO0o0.OoooOoO(Integer.valueOf(i), "minFresh < 0: ").toString());
        }

        @NotNull
        public final Builder noCache() {
            this.noCache = true;
            return this;
        }

        @NotNull
        public final Builder noStore() {
            this.noStore = true;
            return this;
        }

        @NotNull
        public final Builder noTransform() {
            this.noTransform = true;
            return this;
        }

        @NotNull
        public final Builder onlyIfCached() {
            this.onlyIfCached = true;
            return this;
        }
    }

    public static final class Companion {
        private Companion() {
        }

        private final int indexOfElement(String str, String str2, int i) {
            int length = str.length();
            while (i < length) {
                int i2 = i + 1;
                if (OooOO0.o0OO00O(str2, str.charAt(i))) {
                    return i;
                }
                i = i2;
            }
            return str.length();
        }

        public static /* synthetic */ int indexOfElement$default(Companion companion, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return companion.indexOfElement(str, str2, i);
        }

        /* JADX WARNING: Removed duplicated region for block: B:12:0x004d  */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final okhttp3.CacheControl parse(@org.jetbrains.annotations.NotNull okhttp3.Headers r27) {
            /*
                r26 = this;
                r0 = r26
                r1 = r27
                java.lang.String r2 = "headers"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
                int r2 = r27.size()
                r5 = 1
                r8 = r5
                r7 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = -1
                r13 = -1
                r14 = 0
                r15 = 0
                r16 = 0
                r17 = -1
                r18 = -1
                r19 = 0
                r20 = 0
                r21 = 0
            L_0x0023:
                if (r7 >= r2) goto L_0x0193
                int r22 = r7 + 1
                java.lang.String r6 = r1.name(r7)
                java.lang.String r7 = r1.value(r7)
                java.lang.String r4 = "Cache-Control"
                boolean r4 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00Oo0(r6, r4, r5)
                if (r4 == 0) goto L_0x003d
                if (r9 == 0) goto L_0x003b
            L_0x0039:
                r8 = 0
                goto L_0x0046
            L_0x003b:
                r9 = r7
                goto L_0x0046
            L_0x003d:
                java.lang.String r4 = "Pragma"
                boolean r4 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00Oo0(r6, r4, r5)
                if (r4 == 0) goto L_0x018b
                goto L_0x0039
            L_0x0046:
                r4 = 0
            L_0x0047:
                int r6 = r7.length()
                if (r4 >= r6) goto L_0x018b
                java.lang.String r6 = "=,;"
                int r6 = r0.indexOfElement(r7, r6, r4)
                java.lang.String r4 = r7.substring(r4, r6)
                java.lang.String r5 = "this as java.lang.String…ing(startIndex, endIndex)"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r5)
                java.lang.CharSequence r4 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r4)
                java.lang.String r4 = r4.toString()
                int r3 = r7.length()
                if (r6 == r3) goto L_0x007a
                char r3 = r7.charAt(r6)
                r1 = 44
                if (r3 == r1) goto L_0x007a
                char r1 = r7.charAt(r6)
                r3 = 59
                if (r1 != r3) goto L_0x0080
            L_0x007a:
                r25 = r2
                r2 = 0
                r24 = 1
                goto L_0x00c5
            L_0x0080:
                int r6 = r6 + 1
                int r1 = okhttp3.internal.Util.indexOfNonWhitespace(r7, r6)
                int r3 = r7.length()
                if (r1 >= r3) goto L_0x00aa
                char r3 = r7.charAt(r1)
                r6 = 34
                if (r3 != r6) goto L_0x00aa
                int r1 = r1 + 1
                r3 = 4
                r25 = r2
                r2 = 0
                int r3 = oOOO0O0O.oO0oOo00.OooOO0.o00000OO(r7, r6, r1, r2, r3)
                java.lang.String r1 = r7.substring(r1, r3)
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r5)
                r24 = 1
                int r3 = r3 + 1
                goto L_0x00c9
            L_0x00aa:
                r25 = r2
                r2 = 0
                r24 = 1
                java.lang.String r3 = ",;"
                int r3 = r0.indexOfElement(r7, r3, r1)
                java.lang.String r1 = r7.substring(r1, r3)
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r5)
                java.lang.CharSequence r1 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r1)
                java.lang.String r1 = r1.toString()
                goto L_0x00c9
            L_0x00c5:
                int r6 = r6 + 1
                r3 = r6
                r1 = 0
            L_0x00c9:
                java.lang.String r5 = "no-cache"
                boolean r5 = r5.equalsIgnoreCase(r4)
                if (r5 == 0) goto L_0x00db
                r1 = r27
                r4 = r3
                r5 = r24
                r10 = r5
            L_0x00d7:
                r2 = r25
                goto L_0x0047
            L_0x00db:
                java.lang.String r5 = "no-store"
                boolean r5 = r5.equalsIgnoreCase(r4)
                if (r5 == 0) goto L_0x00ea
                r1 = r27
                r4 = r3
                r5 = r24
                r11 = r5
                goto L_0x00d7
            L_0x00ea:
                java.lang.String r5 = "max-age"
                boolean r5 = r5.equalsIgnoreCase(r4)
                if (r5 == 0) goto L_0x00fd
                r5 = -1
                int r12 = okhttp3.internal.Util.toNonNegativeInt(r1, r5)
            L_0x00f7:
                r1 = r27
                r4 = r3
                r5 = r24
                goto L_0x00d7
            L_0x00fd:
                r5 = -1
                java.lang.String r6 = "s-maxage"
                boolean r6 = r6.equalsIgnoreCase(r4)
                if (r6 == 0) goto L_0x010b
                int r13 = okhttp3.internal.Util.toNonNegativeInt(r1, r5)
                goto L_0x00f7
            L_0x010b:
                java.lang.String r5 = "private"
                boolean r5 = r5.equalsIgnoreCase(r4)
                if (r5 == 0) goto L_0x011a
                r1 = r27
                r4 = r3
                r5 = r24
                r14 = r5
                goto L_0x00d7
            L_0x011a:
                java.lang.String r5 = "public"
                boolean r5 = r5.equalsIgnoreCase(r4)
                if (r5 == 0) goto L_0x0129
                r1 = r27
                r4 = r3
                r5 = r24
                r15 = r5
                goto L_0x00d7
            L_0x0129:
                java.lang.String r5 = "must-revalidate"
                boolean r5 = r5.equalsIgnoreCase(r4)
                if (r5 == 0) goto L_0x0139
                r1 = r27
                r4 = r3
                r5 = r24
                r16 = r5
                goto L_0x00d7
            L_0x0139:
                java.lang.String r5 = "max-stale"
                boolean r5 = r5.equalsIgnoreCase(r4)
                if (r5 == 0) goto L_0x0149
                r4 = 2147483647(0x7fffffff, float:NaN)
                int r17 = okhttp3.internal.Util.toNonNegativeInt(r1, r4)
                goto L_0x00f7
            L_0x0149:
                java.lang.String r5 = "min-fresh"
                boolean r5 = r5.equalsIgnoreCase(r4)
                if (r5 == 0) goto L_0x0157
                r5 = -1
                int r18 = okhttp3.internal.Util.toNonNegativeInt(r1, r5)
                goto L_0x00f7
            L_0x0157:
                r5 = -1
                java.lang.String r1 = "only-if-cached"
                boolean r1 = r1.equalsIgnoreCase(r4)
                if (r1 == 0) goto L_0x0169
                r1 = r27
                r4 = r3
                r5 = r24
                r19 = r5
                goto L_0x00d7
            L_0x0169:
                java.lang.String r1 = "no-transform"
                boolean r1 = r1.equalsIgnoreCase(r4)
                if (r1 == 0) goto L_0x017a
                r1 = r27
                r4 = r3
                r5 = r24
                r20 = r5
                goto L_0x00d7
            L_0x017a:
                java.lang.String r1 = "immutable"
                boolean r1 = r1.equalsIgnoreCase(r4)
                if (r1 == 0) goto L_0x00f7
                r1 = r27
                r4 = r3
                r5 = r24
                r21 = r5
                goto L_0x00d7
            L_0x018b:
                r24 = r5
                r1 = r27
                r7 = r22
                goto L_0x0023
            L_0x0193:
                if (r8 != 0) goto L_0x0198
                r22 = 0
                goto L_0x019a
            L_0x0198:
                r22 = r9
            L_0x019a:
                okhttp3.CacheControl r1 = new okhttp3.CacheControl
                r23 = 0
                r9 = r1
                r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.CacheControl.Companion.parse(okhttp3.Headers):okhttp3.CacheControl");
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public /* synthetic */ CacheControl(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(z, z2, i, i2, z3, z4, z5, i3, i4, z6, z7, z8, str);
    }

    @NotNull
    public static final CacheControl parse(@NotNull Headers headers) {
        return Companion.parse(headers);
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_immutable  reason: not valid java name */
    public final boolean m4469deprecated_immutable() {
        return this.immutable;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_maxAgeSeconds  reason: not valid java name */
    public final int m4470deprecated_maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_maxStaleSeconds  reason: not valid java name */
    public final int m4471deprecated_maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_minFreshSeconds  reason: not valid java name */
    public final int m4472deprecated_minFreshSeconds() {
        return this.minFreshSeconds;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_mustRevalidate  reason: not valid java name */
    public final boolean m4473deprecated_mustRevalidate() {
        return this.mustRevalidate;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_noCache  reason: not valid java name */
    public final boolean m4474deprecated_noCache() {
        return this.noCache;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_noStore  reason: not valid java name */
    public final boolean m4475deprecated_noStore() {
        return this.noStore;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_noTransform  reason: not valid java name */
    public final boolean m4476deprecated_noTransform() {
        return this.noTransform;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_onlyIfCached  reason: not valid java name */
    public final boolean m4477deprecated_onlyIfCached() {
        return this.onlyIfCached;
    }

    @C8197BsUTWEAMAI
    /* renamed from: -deprecated_sMaxAgeSeconds  reason: not valid java name */
    public final int m4478deprecated_sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    public final boolean immutable() {
        return this.immutable;
    }

    public final boolean isPrivate() {
        return this.isPrivate;
    }

    public final boolean isPublic() {
        return this.isPublic;
    }

    public final int maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    public final int maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    public final int minFreshSeconds() {
        return this.minFreshSeconds;
    }

    public final boolean mustRevalidate() {
        return this.mustRevalidate;
    }

    public final boolean noCache() {
        return this.noCache;
    }

    public final boolean noStore() {
        return this.noStore;
    }

    public final boolean noTransform() {
        return this.noTransform;
    }

    public final boolean onlyIfCached() {
        return this.onlyIfCached;
    }

    public final int sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    @NotNull
    public String toString() {
        String str = this.headerValue;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (noCache()) {
            sb.append("no-cache, ");
        }
        if (noStore()) {
            sb.append("no-store, ");
        }
        if (maxAgeSeconds() != -1) {
            sb.append("max-age=");
            sb.append(maxAgeSeconds());
            sb.append(", ");
        }
        if (sMaxAgeSeconds() != -1) {
            sb.append("s-maxage=");
            sb.append(sMaxAgeSeconds());
            sb.append(", ");
        }
        if (isPrivate()) {
            sb.append("private, ");
        }
        if (isPublic()) {
            sb.append("public, ");
        }
        if (mustRevalidate()) {
            sb.append("must-revalidate, ");
        }
        if (maxStaleSeconds() != -1) {
            sb.append("max-stale=");
            sb.append(maxStaleSeconds());
            sb.append(", ");
        }
        if (minFreshSeconds() != -1) {
            sb.append("min-fresh=");
            sb.append(minFreshSeconds());
            sb.append(", ");
        }
        if (onlyIfCached()) {
            sb.append("only-if-cached, ");
        }
        if (noTransform()) {
            sb.append("no-transform, ");
        }
        if (immutable()) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "StringBuilder().apply(builderAction).toString()");
        this.headerValue = sb2;
        return sb2;
    }

    private CacheControl(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.noCache = z;
        this.noStore = z2;
        this.maxAgeSeconds = i;
        this.sMaxAgeSeconds = i2;
        this.isPrivate = z3;
        this.isPublic = z4;
        this.mustRevalidate = z5;
        this.maxStaleSeconds = i3;
        this.minFreshSeconds = i4;
        this.onlyIfCached = z6;
        this.noTransform = z7;
        this.immutable = z8;
        this.headerValue = str;
    }
}
