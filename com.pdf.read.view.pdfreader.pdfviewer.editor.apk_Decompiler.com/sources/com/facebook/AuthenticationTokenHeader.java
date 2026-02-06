package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.facebook.internal.Validate;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.nio.charset.Charset;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class AuthenticationTokenHeader implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<AuthenticationTokenHeader> CREATOR = new Object();
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private final String alg;
    @NotNull
    private final String kid;
    @NotNull
    private final String typ;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public AuthenticationTokenHeader(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "encodedHeaderString");
        Validate.notEmpty(str, "encodedHeaderString");
        byte[] decode = Base64.decode(str, 0);
        C8255OooO0o0.OooOO0o(decode, "decodedBytes");
        Charset charset = eyd3OXAZgV.HISPj7KHQ7;
        try {
            JSONObject jSONObject = new JSONObject(new String(decode, charset));
            String optString = jSONObject.optString("alg");
            C8255OooO0o0.OooOO0o(optString, "alg");
            boolean z = true;
            boolean z2 = optString.length() > 0 && optString.equals("RS256");
            String optString2 = jSONObject.optString("kid");
            C8255OooO0o0.OooOO0o(optString2, "jsonObj.optString(\"kid\")");
            boolean z3 = optString2.length() > 0;
            String optString3 = jSONObject.optString("typ");
            C8255OooO0o0.OooOO0o(optString3, "jsonObj.optString(\"typ\")");
            z = optString3.length() <= 0 ? false : z;
            if (z2 && z3 && z) {
                byte[] decode2 = Base64.decode(str, 0);
                C8255OooO0o0.OooOO0o(decode2, "decodedBytes");
                JSONObject jSONObject2 = new JSONObject(new String(decode2, charset));
                String string = jSONObject2.getString("alg");
                C8255OooO0o0.OooOO0o(string, "jsonObj.getString(\"alg\")");
                this.alg = string;
                String string2 = jSONObject2.getString("typ");
                C8255OooO0o0.OooOO0o(string2, "jsonObj.getString(\"typ\")");
                this.typ = string2;
                String string3 = jSONObject2.getString("kid");
                C8255OooO0o0.OooOO0o(string3, "jsonObj.getString(\"kid\")");
                this.kid = string3;
                return;
            }
        } catch (JSONException unused) {
        }
        throw new IllegalArgumentException("Invalid Header".toString());
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationTokenHeader)) {
            return false;
        }
        AuthenticationTokenHeader authenticationTokenHeader = (AuthenticationTokenHeader) obj;
        return C8255OooO0o0.OooO0o(this.alg, authenticationTokenHeader.alg) && C8255OooO0o0.OooO0o(this.typ, authenticationTokenHeader.typ) && C8255OooO0o0.OooO0o(this.kid, authenticationTokenHeader.kid);
    }

    @NotNull
    public final String getAlg() {
        return this.alg;
    }

    @NotNull
    public final String getKid() {
        return this.kid;
    }

    @NotNull
    public final String getTyp() {
        return this.typ;
    }

    public int hashCode() {
        return this.kid.hashCode() + OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31, this.alg), 31, this.typ);
    }

    @NotNull
    public final String toEnCodedString() {
        byte[] bytes = toString().getBytes(eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
        String encodeToString = Base64.encodeToString(bytes, 0);
        C8255OooO0o0.OooOO0o(encodeToString, "encodeToString(claimsJso…eArray(), Base64.DEFAULT)");
        return encodeToString;
    }

    @NotNull
    public final JSONObject toJSONObject$facebook_core_release() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alg", this.alg);
        jSONObject.put("typ", this.typ);
        jSONObject.put("kid", this.kid);
        return jSONObject;
    }

    @NotNull
    public String toString() {
        String jSONObject = toJSONObject$facebook_core_release().toString();
        C8255OooO0o0.OooOO0o(jSONObject, "headerJsonObject.toString()");
        return jSONObject;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "dest");
        parcel.writeString(this.alg);
        parcel.writeString(this.typ);
        parcel.writeString(this.kid);
    }

    public AuthenticationTokenHeader(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        this.alg = Validate.notNullOrEmpty(parcel.readString(), "alg");
        this.typ = Validate.notNullOrEmpty(parcel.readString(), "typ");
        this.kid = Validate.notNullOrEmpty(parcel.readString(), "kid");
    }

    public AuthenticationTokenHeader(@NotNull JSONObject jSONObject) throws JSONException {
        C8255OooO0o0.OooOOO0(jSONObject, "jsonObject");
        String string = jSONObject.getString("alg");
        C8255OooO0o0.OooOO0o(string, "jsonObject.getString(\"alg\")");
        this.alg = string;
        String string2 = jSONObject.getString("typ");
        C8255OooO0o0.OooOO0o(string2, "jsonObject.getString(\"typ\")");
        this.typ = string2;
        String string3 = jSONObject.getString("kid");
        C8255OooO0o0.OooOO0o(string3, "jsonObject.getString(\"kid\")");
        this.kid = string3;
    }

    public AuthenticationTokenHeader(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        C8255OooO0o0.OooOOO0(str, "alg");
        C8255OooO0o0.OooOOO0(str2, "typ");
        C8255OooO0o0.OooOOO0(str3, "kid");
        this.alg = str;
        this.typ = str2;
        this.kid = str3;
    }
}
