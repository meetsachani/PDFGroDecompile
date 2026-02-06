package com.applovin.impl;

import android.text.TextUtils;
import android.util.Base64;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONException;
import org.json.JSONObject;

public class j {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3327b;

    public enum a {
        UNSPECIFIED("UNSPECIFIED"),
        REGULAR("REGULAR"),
        AD_RESPONSE_JSON("AD_RESPONSE_JSON");
        
        private final String a;

        private a(String str) {
            this.a = str;
        }

        public String toString() {
            return this.a;
        }
    }

    public j(String str, k kVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Identifier is empty");
        } else if (kVar != null) {
            this.f3327b = str;
            this.a = kVar;
        } else {
            throw new IllegalArgumentException("No sdk specified");
        }
    }

    public JSONObject a() {
        if (c() != a.AD_RESPONSE_JSON) {
            return null;
        }
        try {
            try {
                JSONObject jSONObject = new JSONObject(new String(Base64.decode(this.f3327b.substring(d().length()), 0), C.UTF8_NAME));
                this.a.O();
                if (o.a()) {
                    o O = this.a.O();
                    O.a("AdToken", "Decoded token into ad response: " + jSONObject);
                }
                return jSONObject;
            } catch (JSONException e) {
                this.a.O();
                if (o.a()) {
                    o O2 = this.a.O();
                    O2.a("AdToken", "Unable to decode token '" + this.f3327b + "' into JSON", e);
                }
                this.a.E().a("AdToken", "decodeFullAdResponseStr", (Throwable) e);
                return null;
            }
        } catch (UnsupportedEncodingException e2) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("AdToken", C2371HISPj7KHQ7.OooO0oO(new StringBuilder("Unable to process ad response from token '"), this.f3327b, "'"), e2);
            }
            this.a.E().a("AdToken", "decodeFullAdResponse", (Throwable) e2);
            return null;
        }
    }

    public String b() {
        return this.f3327b;
    }

    public a c() {
        return a(l4.y0) != null ? a.REGULAR : a(l4.z0) != null ? a.AD_RESPONSE_JSON : a.UNSPECIFIED;
    }

    public String d() {
        String a2 = a(l4.y0);
        if (!TextUtils.isEmpty(a2)) {
            return a2;
        }
        String a3 = a(l4.z0);
        if (!TextUtils.isEmpty(a3)) {
            return a3;
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        String str = this.f3327b;
        String str2 = ((j) obj).f3327b;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        String str = this.f3327b;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("AdToken{id=", StringUtils.prefixToIndex(32, this.f3327b), ", type=");
        OooOOO0.append(c());
        OooOOO0.append('}');
        return OooOOO0.toString();
    }

    private String a(l4 l4Var) {
        for (String str : this.a.c(l4Var)) {
            if (this.f3327b.startsWith(str)) {
                return str;
            }
        }
        return null;
    }
}
