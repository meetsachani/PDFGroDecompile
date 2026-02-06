package oOOO0O0O.oO0O0O;

import io.ktor.http.CookieEncoding;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo0o0oO.C9927Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BsUTWEAMAI {
    @Nullable
    private final String domain;
    @NotNull
    private final CookieEncoding encoding;
    @Nullable
    private final C9927Wja3o2vx62 expires;
    @NotNull
    private final Map<String, String> extensions;
    private final boolean httpOnly;
    private final int maxAge;
    @NotNull
    private final String name;
    @Nullable
    private final String path;
    private final boolean secure;
    @NotNull
    private final String value;

    public BsUTWEAMAI(String str, String str2, CookieEncoding cookieEncoding, int i, C9927Wja3o2vx62 wja3o2vx62, String str3, String str4, boolean z, boolean z2, Map map) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(str2, "value");
        C8255OooO0o0.OooOOO0(cookieEncoding, "encoding");
        C8255OooO0o0.OooOOO0(map, "extensions");
        this.name = str;
        this.value = str2;
        this.encoding = cookieEncoding;
        this.maxAge = i;
        this.expires = wja3o2vx62;
        this.domain = str3;
        this.path = str4;
        this.secure = z;
        this.httpOnly = z2;
        this.extensions = map;
    }

    public static BsUTWEAMAI HISPj7KHQ7(BsUTWEAMAI bsUTWEAMAI, String str, String str2, int i) {
        String str3 = bsUTWEAMAI.name;
        String str4 = bsUTWEAMAI.value;
        CookieEncoding cookieEncoding = bsUTWEAMAI.encoding;
        int i2 = bsUTWEAMAI.maxAge;
        C9927Wja3o2vx62 wja3o2vx62 = bsUTWEAMAI.expires;
        if ((i & 32) != 0) {
            str = bsUTWEAMAI.domain;
        }
        String str5 = str;
        if ((i & 64) != 0) {
            str2 = bsUTWEAMAI.path;
        }
        boolean z = bsUTWEAMAI.secure;
        boolean z2 = bsUTWEAMAI.httpOnly;
        Map<String, String> map = bsUTWEAMAI.extensions;
        C8255OooO0o0.OooOOO0(str3, "name");
        C8255OooO0o0.OooOOO0(str4, "value");
        C8255OooO0o0.OooOOO0(cookieEncoding, "encoding");
        C8255OooO0o0.OooOOO0(map, "extensions");
        return new BsUTWEAMAI(str3, str4, cookieEncoding, i2, wja3o2vx62, str5, str2, z, z2, map);
    }

    public final String BsUTWEAMAI() {
        return this.name;
    }

    public final C9927Wja3o2vx62 DxDJysLV5r() {
        return this.expires;
    }

    public final String R7N8DF4OVS() {
        return this.path;
    }

    public final String SJowARcXwM() {
        return this.value;
    }

    public final String Wja3o2vx62() {
        return this.domain;
    }

    public final boolean cWbN6pumKk() {
        return this.secure;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BsUTWEAMAI)) {
            return false;
        }
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
        return C8255OooO0o0.OooO0o(this.name, bsUTWEAMAI.name) && C8255OooO0o0.OooO0o(this.value, bsUTWEAMAI.value) && this.encoding == bsUTWEAMAI.encoding && this.maxAge == bsUTWEAMAI.maxAge && C8255OooO0o0.OooO0o(this.expires, bsUTWEAMAI.expires) && C8255OooO0o0.OooO0o(this.domain, bsUTWEAMAI.domain) && C8255OooO0o0.OooO0o(this.path, bsUTWEAMAI.path) && this.secure == bsUTWEAMAI.secure && this.httpOnly == bsUTWEAMAI.httpOnly && C8255OooO0o0.OooO0o(this.extensions, bsUTWEAMAI.extensions);
    }

    public final CookieEncoding eyd3OXAZgV() {
        return this.encoding;
    }

    public final int hashCode() {
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.maxAge, (this.encoding.hashCode() + OooOOO0.HISPj7KHQ7(this.name.hashCode() * 31, 31, this.value)) * 31, 31);
        C9927Wja3o2vx62 wja3o2vx62 = this.expires;
        int i = 0;
        int hashCode = (Wja3o2vx62 + (wja3o2vx62 == null ? 0 : wja3o2vx62.hashCode())) * 31;
        String str = this.domain;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.path;
        if (str2 != null) {
            i = str2.hashCode();
        }
        int i2 = (hashCode2 + i) * 31;
        boolean z = this.secure;
        boolean z2 = true;
        if (z) {
            z = true;
        }
        int i3 = (i2 + (z ? 1 : 0)) * 31;
        boolean z3 = this.httpOnly;
        if (!z3) {
            z2 = z3;
        }
        return this.extensions.hashCode() + ((i3 + (z2 ? 1 : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Cookie(name=");
        sb.append(this.name);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(", encoding=");
        sb.append(this.encoding);
        sb.append(", maxAge=");
        sb.append(this.maxAge);
        sb.append(", expires=");
        sb.append(this.expires);
        sb.append(", domain=");
        sb.append(this.domain);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", secure=");
        sb.append(this.secure);
        sb.append(", httpOnly=");
        sb.append(this.httpOnly);
        sb.append(", extensions=");
        return C3038OoooO.OooO0oO(sb, this.extensions, ')');
    }
}
