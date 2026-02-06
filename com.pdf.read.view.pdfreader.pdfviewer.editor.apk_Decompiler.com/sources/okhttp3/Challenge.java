package okhttp3;

import com.ironsource.dc;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Challenge {
    @NotNull
    private final Map<String, String> authParams;
    @NotNull
    private final String scheme;

    public Challenge(@NotNull String str, @NotNull Map<String, String> map) {
        String str2;
        C8255OooO0o0.OooOOO0(str, "scheme");
        C8255OooO0o0.OooOOO0(map, "authParams");
        this.scheme = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry next : map.entrySet()) {
            String str3 = (String) next.getKey();
            String str4 = (String) next.getValue();
            if (str3 == null) {
                str2 = null;
            } else {
                Locale locale = Locale.US;
                str2 = OooOOO0.OooO0o(locale, "US", str3, locale, "this as java.lang.String).toLowerCase(locale)");
            }
            linkedHashMap.put(str2, str4);
        }
        Map<String, String> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        C8255OooO0o0.OooOO0o(unmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.authParams = unmodifiableMap;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_authParams  reason: not valid java name */
    public final Map<String, String> m4479deprecated_authParams() {
        return this.authParams;
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_charset  reason: not valid java name */
    public final Charset m4480deprecated_charset() {
        return charset();
    }

    @C8197BsUTWEAMAI
    @Nullable
    /* renamed from: -deprecated_realm  reason: not valid java name */
    public final String m4481deprecated_realm() {
        return realm();
    }

    @C8197BsUTWEAMAI
    @NotNull
    /* renamed from: -deprecated_scheme  reason: not valid java name */
    public final String m4482deprecated_scheme() {
        return this.scheme;
    }

    @NotNull
    public final Map<String, String> authParams() {
        return this.authParams;
    }

    @NotNull
    public final Charset charset() {
        String str = this.authParams.get(dc.M);
        if (str != null) {
            try {
                Charset forName = Charset.forName(str);
                C8255OooO0o0.OooOO0o(forName, "forName(charset)");
                return forName;
            } catch (Exception unused) {
            }
        }
        Charset charset = StandardCharsets.ISO_8859_1;
        C8255OooO0o0.OooOO0o(charset, "ISO_8859_1");
        return charset;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Challenge) {
            Challenge challenge = (Challenge) obj;
            return C8255OooO0o0.OooO0o(challenge.scheme, this.scheme) && C8255OooO0o0.OooO0o(challenge.authParams, this.authParams);
        }
    }

    public int hashCode() {
        return this.authParams.hashCode() + OooOOO0.HISPj7KHQ7(899, 31, this.scheme);
    }

    @Nullable
    public final String realm() {
        return this.authParams.get("realm");
    }

    @NotNull
    public final String scheme() {
        return this.scheme;
    }

    @NotNull
    public String toString() {
        return this.scheme + " authParams=" + this.authParams;
    }

    @NotNull
    public final Challenge withCharset(@NotNull Charset charset) {
        C8255OooO0o0.OooOOO0(charset, dc.M);
        LinkedHashMap OooO0o = HISPj7KHQ7.OooO0o(this.authParams);
        String name = charset.name();
        C8255OooO0o0.OooOO0o(name, "charset.name()");
        OooO0o.put(dc.M, name);
        return new Challenge(this.scheme, (Map<String, String>) OooO0o);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Challenge(@org.jetbrains.annotations.NotNull java.lang.String r2, @org.jetbrains.annotations.NotNull java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "scheme"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            java.lang.String r0 = "realm"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            java.util.Map r3 = java.util.Collections.singletonMap(r0, r3)
            java.lang.String r0 = "singletonMap(\"realm\", realm)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r0)
            r1.<init>((java.lang.String) r2, (java.util.Map<java.lang.String, java.lang.String>) r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Challenge.<init>(java.lang.String, java.lang.String):void");
    }
}
