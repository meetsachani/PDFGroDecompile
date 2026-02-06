package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.facebook.internal.Utility;
import com.facebook.internal.Validate;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class AuthenticationTokenClaims implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<AuthenticationTokenClaims> CREATOR = new Object();
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String JSON_KEY_AUD = "aud";
    @NotNull
    public static final String JSON_KEY_EMAIL = "email";
    @NotNull
    public static final String JSON_KEY_EXP = "exp";
    @NotNull
    public static final String JSON_KEY_FAMILY_NAME = "family_name";
    @NotNull
    public static final String JSON_KEY_GIVEN_NAME = "given_name";
    @NotNull
    public static final String JSON_KEY_IAT = "iat";
    @NotNull
    public static final String JSON_KEY_ISS = "iss";
    @NotNull
    public static final String JSON_KEY_JIT = "jti";
    @NotNull
    public static final String JSON_KEY_MIDDLE_NAME = "middle_name";
    @NotNull
    public static final String JSON_KEY_NAME = "name";
    @NotNull
    public static final String JSON_KEY_NONCE = "nonce";
    @NotNull
    public static final String JSON_KEY_PICTURE = "picture";
    @NotNull
    public static final String JSON_KEY_SUB = "sub";
    @NotNull
    public static final String JSON_KEY_USER_AGE_RANGE = "user_age_range";
    @NotNull
    public static final String JSON_KEY_USER_BIRTHDAY = "user_birthday";
    @NotNull
    public static final String JSON_KEY_USER_FRIENDS = "user_friends";
    @NotNull
    public static final String JSON_KEY_USER_GENDER = "user_gender";
    @NotNull
    public static final String JSON_KEY_USER_HOMETOWN = "user_hometown";
    @NotNull
    public static final String JSON_KEY_USER_LINK = "user_link";
    @NotNull
    public static final String JSON_KEY_USER_LOCATION = "user_location";
    public static final long MAX_TIME_SINCE_TOKEN_ISSUED = 600000;
    @NotNull
    private final String aud;
    @Nullable
    private final String email;
    private final long exp;
    @Nullable
    private final String familyName;
    @Nullable
    private final String givenName;
    private final long iat;
    @NotNull
    private final String iss;
    @NotNull
    private final String jti;
    @Nullable
    private final String middleName;
    @Nullable
    private final String name;
    @NotNull
    private final String nonce;
    @Nullable
    private final String picture;
    @NotNull
    private final String sub;
    @Nullable
    private final Map<String, Integer> userAgeRange;
    @Nullable
    private final String userBirthday;
    @Nullable
    private final Set<String> userFriends;
    @Nullable
    private final String userGender;
    @Nullable
    private final Map<String, String> userHometown;
    @Nullable
    private final String userLink;
    @Nullable
    private final Map<String, String> userLocation;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public final AuthenticationTokenClaims createFromJSONObject$facebook_core_release(@NotNull JSONObject jSONObject) throws JSONException {
            JSONObject jSONObject2 = jSONObject;
            C8255OooO0o0.OooOOO0(jSONObject2, "jsonObject");
            String string = jSONObject2.getString(AuthenticationTokenClaims.JSON_KEY_JIT);
            String string2 = jSONObject2.getString(AuthenticationTokenClaims.JSON_KEY_ISS);
            String string3 = jSONObject2.getString(AuthenticationTokenClaims.JSON_KEY_AUD);
            String string4 = jSONObject2.getString("nonce");
            long j = jSONObject2.getLong(AuthenticationTokenClaims.JSON_KEY_EXP);
            long j2 = jSONObject2.getLong(AuthenticationTokenClaims.JSON_KEY_IAT);
            String string5 = jSONObject2.getString(AuthenticationTokenClaims.JSON_KEY_SUB);
            long j3 = j2;
            String nullableString$facebook_core_release = getNullableString$facebook_core_release(jSONObject2, "name");
            String nullableString$facebook_core_release2 = getNullableString$facebook_core_release(jSONObject2, AuthenticationTokenClaims.JSON_KEY_GIVEN_NAME);
            String nullableString$facebook_core_release3 = getNullableString$facebook_core_release(jSONObject2, AuthenticationTokenClaims.JSON_KEY_MIDDLE_NAME);
            String nullableString$facebook_core_release4 = getNullableString$facebook_core_release(jSONObject2, AuthenticationTokenClaims.JSON_KEY_FAMILY_NAME);
            String nullableString$facebook_core_release5 = getNullableString$facebook_core_release(jSONObject2, "email");
            String nullableString$facebook_core_release6 = getNullableString$facebook_core_release(jSONObject2, "picture");
            JSONArray optJSONArray = jSONObject2.optJSONArray(AuthenticationTokenClaims.JSON_KEY_USER_FRIENDS);
            String str = nullableString$facebook_core_release;
            String nullableString$facebook_core_release7 = getNullableString$facebook_core_release(jSONObject2, AuthenticationTokenClaims.JSON_KEY_USER_BIRTHDAY);
            JSONObject optJSONObject = jSONObject2.optJSONObject(AuthenticationTokenClaims.JSON_KEY_USER_AGE_RANGE);
            long j4 = j;
            JSONObject optJSONObject2 = jSONObject2.optJSONObject(AuthenticationTokenClaims.JSON_KEY_USER_HOMETOWN);
            JSONObject optJSONObject3 = jSONObject2.optJSONObject(AuthenticationTokenClaims.JSON_KEY_USER_LOCATION);
            String nullableString$facebook_core_release8 = getNullableString$facebook_core_release(jSONObject2, AuthenticationTokenClaims.JSON_KEY_USER_GENDER);
            String nullableString$facebook_core_release9 = getNullableString$facebook_core_release(jSONObject2, AuthenticationTokenClaims.JSON_KEY_USER_LINK);
            C8255OooO0o0.OooOO0o(string, AuthenticationTokenClaims.JSON_KEY_JIT);
            C8255OooO0o0.OooOO0o(string2, AuthenticationTokenClaims.JSON_KEY_ISS);
            C8255OooO0o0.OooOO0o(string3, AuthenticationTokenClaims.JSON_KEY_AUD);
            C8255OooO0o0.OooOO0o(string4, "nonce");
            C8255OooO0o0.OooOO0o(string5, AuthenticationTokenClaims.JSON_KEY_SUB);
            Map<String, String> map = null;
            Collection jsonArrayToStringList = optJSONArray == null ? null : Utility.jsonArrayToStringList(optJSONArray);
            Map<String, Object> convertJSONObjectToHashMap = optJSONObject == null ? null : Utility.convertJSONObjectToHashMap(optJSONObject);
            Map<String, String> convertJSONObjectToStringMap = optJSONObject2 == null ? null : Utility.convertJSONObjectToStringMap(optJSONObject2);
            if (optJSONObject3 != null) {
                map = Utility.convertJSONObjectToStringMap(optJSONObject3);
            }
            return new AuthenticationTokenClaims(string, string2, string3, string4, j4, j3, string5, str, nullableString$facebook_core_release2, nullableString$facebook_core_release3, nullableString$facebook_core_release4, nullableString$facebook_core_release5, nullableString$facebook_core_release6, jsonArrayToStringList, nullableString$facebook_core_release7, convertJSONObjectToHashMap, convertJSONObjectToStringMap, map, nullableString$facebook_core_release8, nullableString$facebook_core_release9);
        }

        @Nullable
        public final String getNullableString$facebook_core_release(@NotNull JSONObject jSONObject, @NotNull String str) {
            C8255OooO0o0.OooOOO0(jSONObject, "<this>");
            C8255OooO0o0.OooOOO0(str, "name");
            if (jSONObject.has(str)) {
                return jSONObject.getString(str);
            }
            return null;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5) {
        this(str, str2, str3, str4, j, j2, str5, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Collection) null, (String) null, (Map) null, (Map) null, (Map) null, (String) null, (String) null, 1048448, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(str, JSON_KEY_JIT);
        C8255OooO0o0.OooOOO0(str2, JSON_KEY_ISS);
        C8255OooO0o0.OooOOO0(str3, JSON_KEY_AUD);
        C8255OooO0o0.OooOOO0(str4, "nonce");
        C8255OooO0o0.OooOOO0(str5, JSON_KEY_SUB);
    }

    @NotNull
    public static final AuthenticationTokenClaims createFromJSONObject$facebook_core_release(@NotNull JSONObject jSONObject) throws JSONException {
        return Companion.createFromJSONObject$facebook_core_release(jSONObject);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationTokenClaims)) {
            return false;
        }
        AuthenticationTokenClaims authenticationTokenClaims = (AuthenticationTokenClaims) obj;
        return C8255OooO0o0.OooO0o(this.jti, authenticationTokenClaims.jti) && C8255OooO0o0.OooO0o(this.iss, authenticationTokenClaims.iss) && C8255OooO0o0.OooO0o(this.aud, authenticationTokenClaims.aud) && C8255OooO0o0.OooO0o(this.nonce, authenticationTokenClaims.nonce) && this.exp == authenticationTokenClaims.exp && this.iat == authenticationTokenClaims.iat && C8255OooO0o0.OooO0o(this.sub, authenticationTokenClaims.sub) && C8255OooO0o0.OooO0o(this.name, authenticationTokenClaims.name) && C8255OooO0o0.OooO0o(this.givenName, authenticationTokenClaims.givenName) && C8255OooO0o0.OooO0o(this.middleName, authenticationTokenClaims.middleName) && C8255OooO0o0.OooO0o(this.familyName, authenticationTokenClaims.familyName) && C8255OooO0o0.OooO0o(this.email, authenticationTokenClaims.email) && C8255OooO0o0.OooO0o(this.picture, authenticationTokenClaims.picture) && C8255OooO0o0.OooO0o(this.userFriends, authenticationTokenClaims.userFriends) && C8255OooO0o0.OooO0o(this.userBirthday, authenticationTokenClaims.userBirthday) && C8255OooO0o0.OooO0o(this.userAgeRange, authenticationTokenClaims.userAgeRange) && C8255OooO0o0.OooO0o(this.userHometown, authenticationTokenClaims.userHometown) && C8255OooO0o0.OooO0o(this.userLocation, authenticationTokenClaims.userLocation) && C8255OooO0o0.OooO0o(this.userGender, authenticationTokenClaims.userGender) && C8255OooO0o0.OooO0o(this.userLink, authenticationTokenClaims.userLink);
    }

    @NotNull
    public final String getAud() {
        return this.aud;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    public final long getExp() {
        return this.exp;
    }

    @Nullable
    public final String getFamilyName() {
        return this.familyName;
    }

    @Nullable
    public final String getGivenName() {
        return this.givenName;
    }

    public final long getIat() {
        return this.iat;
    }

    @NotNull
    public final String getIss() {
        return this.iss;
    }

    @NotNull
    public final String getJti() {
        return this.jti;
    }

    @Nullable
    public final String getMiddleName() {
        return this.middleName;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getNonce() {
        return this.nonce;
    }

    @Nullable
    public final String getPicture() {
        return this.picture;
    }

    @NotNull
    public final String getSub() {
        return this.sub;
    }

    @Nullable
    public final Map<String, Integer> getUserAgeRange() {
        return this.userAgeRange;
    }

    @Nullable
    public final String getUserBirthday() {
        return this.userBirthday;
    }

    @Nullable
    public final Set<String> getUserFriends() {
        return this.userFriends;
    }

    @Nullable
    public final String getUserGender() {
        return this.userGender;
    }

    @Nullable
    public final Map<String, String> getUserHometown() {
        return this.userHometown;
    }

    @Nullable
    public final String getUserLink() {
        return this.userLink;
    }

    @Nullable
    public final Map<String, String> getUserLocation() {
        return this.userLocation;
    }

    public int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31, this.jti), 31, this.iss), 31, this.aud), 31, this.nonce), 31, this.exp), 31, this.iat), 31, this.sub);
        String str = this.name;
        int i = 0;
        int hashCode = (HISPj7KHQ7 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.givenName;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.middleName;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.familyName;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.email;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.picture;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Set<String> set = this.userFriends;
        int hashCode7 = (hashCode6 + (set != null ? set.hashCode() : 0)) * 31;
        String str7 = this.userBirthday;
        int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Map<String, Integer> map = this.userAgeRange;
        int hashCode9 = (hashCode8 + (map != null ? map.hashCode() : 0)) * 31;
        Map<String, String> map2 = this.userHometown;
        int hashCode10 = (hashCode9 + (map2 != null ? map2.hashCode() : 0)) * 31;
        Map<String, String> map3 = this.userLocation;
        int hashCode11 = (hashCode10 + (map3 != null ? map3.hashCode() : 0)) * 31;
        String str8 = this.userGender;
        int hashCode12 = (hashCode11 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.userLink;
        if (str9 != null) {
            i = str9.hashCode();
        }
        return hashCode12 + i;
    }

    @NotNull
    public final String toEnCodedString() {
        byte[] bytes = toString().getBytes(eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
        String encodeToString = Base64.encodeToString(bytes, 8);
        C8255OooO0o0.OooOO0o(encodeToString, "encodeToString(claimsJso…Array(), Base64.URL_SAFE)");
        return encodeToString;
    }

    @NotNull
    public final JSONObject toJSONObject$facebook_core_release() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(JSON_KEY_JIT, this.jti);
        jSONObject.put(JSON_KEY_ISS, this.iss);
        jSONObject.put(JSON_KEY_AUD, this.aud);
        jSONObject.put("nonce", this.nonce);
        jSONObject.put(JSON_KEY_EXP, this.exp);
        jSONObject.put(JSON_KEY_IAT, this.iat);
        String str = this.sub;
        if (str != null) {
            jSONObject.put(JSON_KEY_SUB, str);
        }
        String str2 = this.name;
        if (str2 != null) {
            jSONObject.put("name", str2);
        }
        String str3 = this.givenName;
        if (str3 != null) {
            jSONObject.put(JSON_KEY_GIVEN_NAME, str3);
        }
        String str4 = this.middleName;
        if (str4 != null) {
            jSONObject.put(JSON_KEY_MIDDLE_NAME, str4);
        }
        String str5 = this.familyName;
        if (str5 != null) {
            jSONObject.put(JSON_KEY_FAMILY_NAME, str5);
        }
        String str6 = this.email;
        if (str6 != null) {
            jSONObject.put("email", str6);
        }
        String str7 = this.picture;
        if (str7 != null) {
            jSONObject.put("picture", str7);
        }
        if (this.userFriends != null) {
            jSONObject.put(JSON_KEY_USER_FRIENDS, new JSONArray(this.userFriends));
        }
        String str8 = this.userBirthday;
        if (str8 != null) {
            jSONObject.put(JSON_KEY_USER_BIRTHDAY, str8);
        }
        if (this.userAgeRange != null) {
            jSONObject.put(JSON_KEY_USER_AGE_RANGE, new JSONObject(this.userAgeRange));
        }
        if (this.userHometown != null) {
            jSONObject.put(JSON_KEY_USER_HOMETOWN, new JSONObject(this.userHometown));
        }
        if (this.userLocation != null) {
            jSONObject.put(JSON_KEY_USER_LOCATION, new JSONObject(this.userLocation));
        }
        String str9 = this.userGender;
        if (str9 != null) {
            jSONObject.put(JSON_KEY_USER_GENDER, str9);
        }
        String str10 = this.userLink;
        if (str10 != null) {
            jSONObject.put(JSON_KEY_USER_LINK, str10);
        }
        return jSONObject;
    }

    @NotNull
    public String toString() {
        String jSONObject = toJSONObject$facebook_core_release().toString();
        C8255OooO0o0.OooOO0o(jSONObject, "claimsJsonObject.toString()");
        return jSONObject;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "dest");
        parcel.writeString(this.jti);
        parcel.writeString(this.iss);
        parcel.writeString(this.aud);
        parcel.writeString(this.nonce);
        parcel.writeLong(this.exp);
        parcel.writeLong(this.iat);
        parcel.writeString(this.sub);
        parcel.writeString(this.name);
        parcel.writeString(this.givenName);
        parcel.writeString(this.middleName);
        parcel.writeString(this.familyName);
        parcel.writeString(this.email);
        parcel.writeString(this.picture);
        if (this.userFriends == null) {
            parcel.writeStringList((List) null);
        } else {
            parcel.writeStringList(new ArrayList(this.userFriends));
        }
        parcel.writeString(this.userBirthday);
        parcel.writeMap(this.userAgeRange);
        parcel.writeMap(this.userHometown);
        parcel.writeMap(this.userLocation);
        parcel.writeString(this.userGender);
        parcel.writeString(this.userLink);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6) {
        this(str, str2, str3, str4, j, j2, str5, str6, (String) null, (String) null, (String) null, (String) null, (String) null, (Collection) null, (String) null, (Map) null, (Map) null, (Map) null, (String) null, (String) null, 1048320, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(str, JSON_KEY_JIT);
        C8255OooO0o0.OooOOO0(str2, JSON_KEY_ISS);
        C8255OooO0o0.OooOOO0(str3, JSON_KEY_AUD);
        C8255OooO0o0.OooOOO0(str4, "nonce");
        C8255OooO0o0.OooOOO0(str5, JSON_KEY_SUB);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6, @Nullable String str7) {
        this(str, str2, str3, str4, j, j2, str5, str6, str7, (String) null, (String) null, (String) null, (String) null, (Collection) null, (String) null, (Map) null, (Map) null, (Map) null, (String) null, (String) null, 1048064, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(str, JSON_KEY_JIT);
        C8255OooO0o0.OooOOO0(str2, JSON_KEY_ISS);
        C8255OooO0o0.OooOOO0(str3, JSON_KEY_AUD);
        C8255OooO0o0.OooOOO0(str4, "nonce");
        C8255OooO0o0.OooOOO0(str5, JSON_KEY_SUB);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this(str, str2, str3, str4, j, j2, str5, str6, str7, str8, (String) null, (String) null, (String) null, (Collection) null, (String) null, (Map) null, (Map) null, (Map) null, (String) null, (String) null, 1047552, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(str, JSON_KEY_JIT);
        C8255OooO0o0.OooOOO0(str2, JSON_KEY_ISS);
        C8255OooO0o0.OooOOO0(str3, JSON_KEY_AUD);
        C8255OooO0o0.OooOOO0(str4, "nonce");
        C8255OooO0o0.OooOOO0(str5, JSON_KEY_SUB);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this(str, str2, str3, str4, j, j2, str5, str6, str7, str8, str9, (String) null, (String) null, (Collection) null, (String) null, (Map) null, (Map) null, (Map) null, (String) null, (String) null, 1046528, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(str, JSON_KEY_JIT);
        C8255OooO0o0.OooOOO0(str2, JSON_KEY_ISS);
        C8255OooO0o0.OooOOO0(str3, JSON_KEY_AUD);
        C8255OooO0o0.OooOOO0(str4, "nonce");
        C8255OooO0o0.OooOOO0(str5, JSON_KEY_SUB);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
        this(str, str2, str3, str4, j, j2, str5, str6, str7, str8, str9, str10, (String) null, (Collection) null, (String) null, (Map) null, (Map) null, (Map) null, (String) null, (String) null, 1044480, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(str, JSON_KEY_JIT);
        C8255OooO0o0.OooOOO0(str2, JSON_KEY_ISS);
        C8255OooO0o0.OooOOO0(str3, JSON_KEY_AUD);
        C8255OooO0o0.OooOOO0(str4, "nonce");
        C8255OooO0o0.OooOOO0(str5, JSON_KEY_SUB);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AuthenticationTokenClaims(@org.jetbrains.annotations.NotNull java.lang.String r28, @org.jetbrains.annotations.NotNull java.lang.String r29, @org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, long r32, long r34, @org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.Nullable java.lang.String r37, @org.jetbrains.annotations.Nullable java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42) {
        /*
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r31
            r5 = r32
            r7 = r34
            r9 = r36
            r10 = r37
            r11 = r38
            r12 = r39
            r13 = r40
            r14 = r41
            r15 = r42
            r25 = r0
            java.lang.String r0 = "jti"
            r26 = r1
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "iss"
            r1 = r29
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "aud"
            r1 = r30
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "nonce"
            r1 = r31
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "sub"
            r1 = r36
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            r23 = 1040384(0xfe000, float:1.457889E-39)
            r24 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r0 = r25
            r1 = r26
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.AuthenticationTokenClaims.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AuthenticationTokenClaims(@org.jetbrains.annotations.NotNull java.lang.String r28, @org.jetbrains.annotations.NotNull java.lang.String r29, @org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, long r32, long r34, @org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.Nullable java.lang.String r37, @org.jetbrains.annotations.Nullable java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.util.Collection<java.lang.String> r43) {
        /*
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r31
            r5 = r32
            r7 = r34
            r9 = r36
            r10 = r37
            r11 = r38
            r12 = r39
            r13 = r40
            r14 = r41
            r15 = r42
            r16 = r43
            r25 = r0
            java.lang.String r0 = "jti"
            r26 = r1
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "iss"
            r1 = r29
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "aud"
            r1 = r30
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "nonce"
            r1 = r31
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "sub"
            r1 = r36
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            r23 = 1032192(0xfc000, float:1.446409E-39)
            r24 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r0 = r25
            r1 = r26
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.AuthenticationTokenClaims.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Collection):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AuthenticationTokenClaims(@org.jetbrains.annotations.NotNull java.lang.String r28, @org.jetbrains.annotations.NotNull java.lang.String r29, @org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, long r32, long r34, @org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.Nullable java.lang.String r37, @org.jetbrains.annotations.Nullable java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.util.Collection<java.lang.String> r43, @org.jetbrains.annotations.Nullable java.lang.String r44) {
        /*
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r31
            r5 = r32
            r7 = r34
            r9 = r36
            r10 = r37
            r11 = r38
            r12 = r39
            r13 = r40
            r14 = r41
            r15 = r42
            r16 = r43
            r17 = r44
            r25 = r0
            java.lang.String r0 = "jti"
            r26 = r1
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "iss"
            r1 = r29
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "aud"
            r1 = r30
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "nonce"
            r1 = r31
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "sub"
            r1 = r36
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            r23 = 1015808(0xf8000, float:1.42345E-39)
            r24 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r0 = r25
            r1 = r26
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.AuthenticationTokenClaims.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Collection, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AuthenticationTokenClaims(@org.jetbrains.annotations.NotNull java.lang.String r28, @org.jetbrains.annotations.NotNull java.lang.String r29, @org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, long r32, long r34, @org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.Nullable java.lang.String r37, @org.jetbrains.annotations.Nullable java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.util.Collection<java.lang.String> r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.util.Map<java.lang.String, java.lang.Integer> r45) {
        /*
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r31
            r5 = r32
            r7 = r34
            r9 = r36
            r10 = r37
            r11 = r38
            r12 = r39
            r13 = r40
            r14 = r41
            r15 = r42
            r16 = r43
            r17 = r44
            r18 = r45
            r25 = r0
            java.lang.String r0 = "jti"
            r26 = r1
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "iss"
            r1 = r29
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "aud"
            r1 = r30
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "nonce"
            r1 = r31
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "sub"
            r1 = r36
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            r23 = 983040(0xf0000, float:1.377532E-39)
            r24 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r0 = r25
            r1 = r26
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.AuthenticationTokenClaims.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Collection, java.lang.String, java.util.Map):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AuthenticationTokenClaims(@org.jetbrains.annotations.NotNull java.lang.String r28, @org.jetbrains.annotations.NotNull java.lang.String r29, @org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, long r32, long r34, @org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.Nullable java.lang.String r37, @org.jetbrains.annotations.Nullable java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.util.Collection<java.lang.String> r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.util.Map<java.lang.String, java.lang.Integer> r45, @org.jetbrains.annotations.Nullable java.util.Map<java.lang.String, java.lang.String> r46) {
        /*
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r31
            r5 = r32
            r7 = r34
            r9 = r36
            r10 = r37
            r11 = r38
            r12 = r39
            r13 = r40
            r14 = r41
            r15 = r42
            r16 = r43
            r17 = r44
            r18 = r45
            r19 = r46
            r25 = r0
            java.lang.String r0 = "jti"
            r26 = r1
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "iss"
            r1 = r29
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "aud"
            r1 = r30
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "nonce"
            r1 = r31
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "sub"
            r1 = r36
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            r23 = 917504(0xe0000, float:1.285697E-39)
            r24 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r0 = r25
            r1 = r26
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.AuthenticationTokenClaims.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Collection, java.lang.String, java.util.Map, java.util.Map):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AuthenticationTokenClaims(@org.jetbrains.annotations.NotNull java.lang.String r28, @org.jetbrains.annotations.NotNull java.lang.String r29, @org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, long r32, long r34, @org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.Nullable java.lang.String r37, @org.jetbrains.annotations.Nullable java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.util.Collection<java.lang.String> r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.util.Map<java.lang.String, java.lang.Integer> r45, @org.jetbrains.annotations.Nullable java.util.Map<java.lang.String, java.lang.String> r46, @org.jetbrains.annotations.Nullable java.util.Map<java.lang.String, java.lang.String> r47) {
        /*
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r31
            r5 = r32
            r7 = r34
            r9 = r36
            r10 = r37
            r11 = r38
            r12 = r39
            r13 = r40
            r14 = r41
            r15 = r42
            r16 = r43
            r17 = r44
            r18 = r45
            r19 = r46
            r20 = r47
            r25 = r0
            java.lang.String r0 = "jti"
            r26 = r1
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "iss"
            r1 = r29
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "aud"
            r1 = r30
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "nonce"
            r1 = r31
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "sub"
            r1 = r36
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            r23 = 786432(0xc0000, float:1.102026E-39)
            r24 = 0
            r21 = 0
            r22 = 0
            r0 = r25
            r1 = r26
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.AuthenticationTokenClaims.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Collection, java.lang.String, java.util.Map, java.util.Map, java.util.Map):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AuthenticationTokenClaims(@org.jetbrains.annotations.NotNull java.lang.String r28, @org.jetbrains.annotations.NotNull java.lang.String r29, @org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, long r32, long r34, @org.jetbrains.annotations.NotNull java.lang.String r36, @org.jetbrains.annotations.Nullable java.lang.String r37, @org.jetbrains.annotations.Nullable java.lang.String r38, @org.jetbrains.annotations.Nullable java.lang.String r39, @org.jetbrains.annotations.Nullable java.lang.String r40, @org.jetbrains.annotations.Nullable java.lang.String r41, @org.jetbrains.annotations.Nullable java.lang.String r42, @org.jetbrains.annotations.Nullable java.util.Collection<java.lang.String> r43, @org.jetbrains.annotations.Nullable java.lang.String r44, @org.jetbrains.annotations.Nullable java.util.Map<java.lang.String, java.lang.Integer> r45, @org.jetbrains.annotations.Nullable java.util.Map<java.lang.String, java.lang.String> r46, @org.jetbrains.annotations.Nullable java.util.Map<java.lang.String, java.lang.String> r47, @org.jetbrains.annotations.Nullable java.lang.String r48) {
        /*
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r31
            r5 = r32
            r7 = r34
            r9 = r36
            r10 = r37
            r11 = r38
            r12 = r39
            r13 = r40
            r14 = r41
            r15 = r42
            r16 = r43
            r17 = r44
            r18 = r45
            r19 = r46
            r20 = r47
            r21 = r48
            r25 = r0
            java.lang.String r0 = "jti"
            r26 = r1
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "iss"
            r1 = r29
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "aud"
            r1 = r30
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "nonce"
            r1 = r31
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "sub"
            r1 = r36
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            r23 = 524288(0x80000, float:7.34684E-40)
            r24 = 0
            r22 = 0
            r0 = r25
            r1 = r26
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.AuthenticationTokenClaims.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Collection, java.lang.String, java.util.Map, java.util.Map, java.util.Map, java.lang.String):void");
    }

    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2) {
        Set<String> set;
        Map<String, Integer> map;
        Map<String, String> map2;
        C8255OooO0o0.OooOOO0(str, "encodedClaims");
        C8255OooO0o0.OooOOO0(str2, "expectedNonce");
        Validate.notEmpty(str, "encodedClaims");
        byte[] decode = Base64.decode(str, 8);
        C8255OooO0o0.OooOO0o(decode, "decodedBytes");
        JSONObject jSONObject = new JSONObject(new String(decode, eyd3OXAZgV.HISPj7KHQ7));
        String optString = jSONObject.optString(JSON_KEY_JIT);
        C8255OooO0o0.OooOO0o(optString, JSON_KEY_JIT);
        if (optString.length() != 0) {
            try {
                String optString2 = jSONObject.optString(JSON_KEY_ISS);
                C8255OooO0o0.OooOO0o(optString2, JSON_KEY_ISS);
                if (optString2.length() != 0 && (C8255OooO0o0.OooO0o(new URL(optString2).getHost(), FacebookSdk.FACEBOOK_COM) || C8255OooO0o0.OooO0o(new URL(optString2).getHost(), "www.facebook.com"))) {
                    String optString3 = jSONObject.optString(JSON_KEY_AUD);
                    C8255OooO0o0.OooOO0o(optString3, JSON_KEY_AUD);
                    if (optString3.length() != 0 && optString3.equals(FacebookSdk.getApplicationId())) {
                        long j = (long) 1000;
                        if (!new Date().after(new Date(jSONObject.optLong(JSON_KEY_EXP) * j))) {
                            if (!new Date().after(new Date((jSONObject.optLong(JSON_KEY_IAT) * j) + 600000))) {
                                String optString4 = jSONObject.optString(JSON_KEY_SUB);
                                C8255OooO0o0.OooOO0o(optString4, JSON_KEY_SUB);
                                if (optString4.length() != 0) {
                                    String optString5 = jSONObject.optString("nonce");
                                    C8255OooO0o0.OooOO0o(optString5, "nonce");
                                    if (optString5.length() != 0 && optString5.equals(str2)) {
                                        String string = jSONObject.getString(JSON_KEY_JIT);
                                        C8255OooO0o0.OooOO0o(string, "jsonObj.getString(JSON_KEY_JIT)");
                                        this.jti = string;
                                        String string2 = jSONObject.getString(JSON_KEY_ISS);
                                        C8255OooO0o0.OooOO0o(string2, "jsonObj.getString(JSON_KEY_ISS)");
                                        this.iss = string2;
                                        String string3 = jSONObject.getString(JSON_KEY_AUD);
                                        C8255OooO0o0.OooOO0o(string3, "jsonObj.getString(JSON_KEY_AUD)");
                                        this.aud = string3;
                                        String string4 = jSONObject.getString("nonce");
                                        C8255OooO0o0.OooOO0o(string4, "jsonObj.getString(JSON_KEY_NONCE)");
                                        this.nonce = string4;
                                        this.exp = jSONObject.getLong(JSON_KEY_EXP);
                                        this.iat = jSONObject.getLong(JSON_KEY_IAT);
                                        String string5 = jSONObject.getString(JSON_KEY_SUB);
                                        C8255OooO0o0.OooOO0o(string5, "jsonObj.getString(JSON_KEY_SUB)");
                                        this.sub = string5;
                                        Companion companion = Companion;
                                        this.name = companion.getNullableString$facebook_core_release(jSONObject, "name");
                                        this.givenName = companion.getNullableString$facebook_core_release(jSONObject, JSON_KEY_GIVEN_NAME);
                                        this.middleName = companion.getNullableString$facebook_core_release(jSONObject, JSON_KEY_MIDDLE_NAME);
                                        this.familyName = companion.getNullableString$facebook_core_release(jSONObject, JSON_KEY_FAMILY_NAME);
                                        this.email = companion.getNullableString$facebook_core_release(jSONObject, "email");
                                        this.picture = companion.getNullableString$facebook_core_release(jSONObject, "picture");
                                        JSONArray optJSONArray = jSONObject.optJSONArray(JSON_KEY_USER_FRIENDS);
                                        Map<String, String> map3 = null;
                                        if (optJSONArray == null) {
                                            set = null;
                                        } else {
                                            set = Collections.unmodifiableSet(Utility.jsonArrayToSet(optJSONArray));
                                        }
                                        this.userFriends = set;
                                        this.userBirthday = companion.getNullableString$facebook_core_release(jSONObject, JSON_KEY_USER_BIRTHDAY);
                                        JSONObject optJSONObject = jSONObject.optJSONObject(JSON_KEY_USER_AGE_RANGE);
                                        if (optJSONObject == null) {
                                            map = null;
                                        } else {
                                            map = Collections.unmodifiableMap(Utility.convertJSONObjectToHashMap(optJSONObject));
                                        }
                                        this.userAgeRange = map;
                                        JSONObject optJSONObject2 = jSONObject.optJSONObject(JSON_KEY_USER_HOMETOWN);
                                        if (optJSONObject2 == null) {
                                            map2 = null;
                                        } else {
                                            map2 = Collections.unmodifiableMap(Utility.convertJSONObjectToStringMap(optJSONObject2));
                                        }
                                        this.userHometown = map2;
                                        JSONObject optJSONObject3 = jSONObject.optJSONObject(JSON_KEY_USER_LOCATION);
                                        this.userLocation = optJSONObject3 != null ? Collections.unmodifiableMap(Utility.convertJSONObjectToStringMap(optJSONObject3)) : map3;
                                        this.userGender = companion.getNullableString$facebook_core_release(jSONObject, JSON_KEY_USER_GENDER);
                                        this.userLink = companion.getNullableString$facebook_core_release(jSONObject, JSON_KEY_USER_LINK);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (MalformedURLException unused) {
            }
        }
        throw new IllegalArgumentException("Invalid claims".toString());
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AuthenticationTokenClaims(java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, long r31, long r33, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.util.Collection r42, java.lang.String r43, java.util.Map r44, java.util.Map r45, java.util.Map r46, java.lang.String r47, java.lang.String r48, int r49, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r50) {
        /*
            r26 = this;
            r0 = r49
            r1 = r0 & 128(0x80, float:1.794E-43)
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r13 = r2
            goto L_0x000b
        L_0x0009:
            r13 = r36
        L_0x000b:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0011
            r14 = r2
            goto L_0x0013
        L_0x0011:
            r14 = r37
        L_0x0013:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0019
            r15 = r2
            goto L_0x001b
        L_0x0019:
            r15 = r38
        L_0x001b:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x0022
            r16 = r2
            goto L_0x0024
        L_0x0022:
            r16 = r39
        L_0x0024:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x002b
            r17 = r2
            goto L_0x002d
        L_0x002b:
            r17 = r40
        L_0x002d:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x0034
            r18 = r2
            goto L_0x0036
        L_0x0034:
            r18 = r41
        L_0x0036:
            r1 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r1 == 0) goto L_0x003d
            r19 = r2
            goto L_0x003f
        L_0x003d:
            r19 = r42
        L_0x003f:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x0046
            r20 = r2
            goto L_0x0048
        L_0x0046:
            r20 = r43
        L_0x0048:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0051
            r21 = r2
            goto L_0x0053
        L_0x0051:
            r21 = r44
        L_0x0053:
            r1 = 65536(0x10000, float:9.18355E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x005b
            r22 = r2
            goto L_0x005d
        L_0x005b:
            r22 = r45
        L_0x005d:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0065
            r23 = r2
            goto L_0x0067
        L_0x0065:
            r23 = r46
        L_0x0067:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x006f
            r24 = r2
            goto L_0x0071
        L_0x006f:
            r24 = r47
        L_0x0071:
            r1 = 524288(0x80000, float:7.34684E-40)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x0079
            r25 = r2
            goto L_0x007b
        L_0x0079:
            r25 = r48
        L_0x007b:
            r3 = r26
            r4 = r27
            r5 = r28
            r6 = r29
            r7 = r30
            r8 = r31
            r10 = r33
            r12 = r35
            r3.<init>(r4, r5, r6, r7, r8, r10, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.AuthenticationTokenClaims.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Collection, java.lang.String, java.util.Map, java.util.Map, java.util.Map, java.lang.String, java.lang.String, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }

    public AuthenticationTokenClaims(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, long j2, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable Collection<String> collection, @Nullable String str12, @Nullable Map<String, Integer> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3, @Nullable String str13, @Nullable String str14) {
        String str15 = str;
        String str16 = str2;
        String str17 = str3;
        String str18 = str4;
        String str19 = str5;
        Collection<String> collection2 = collection;
        Map<String, Integer> map4 = map;
        Map<String, String> map5 = map2;
        Map<String, String> map6 = map3;
        C8255OooO0o0.OooOOO0(str15, JSON_KEY_JIT);
        C8255OooO0o0.OooOOO0(str16, JSON_KEY_ISS);
        C8255OooO0o0.OooOOO0(str17, JSON_KEY_AUD);
        C8255OooO0o0.OooOOO0(str18, "nonce");
        C8255OooO0o0.OooOOO0(str19, JSON_KEY_SUB);
        Validate.notEmpty(str15, JSON_KEY_JIT);
        Validate.notEmpty(str16, JSON_KEY_ISS);
        Validate.notEmpty(str17, JSON_KEY_AUD);
        Validate.notEmpty(str18, "nonce");
        Validate.notEmpty(str19, JSON_KEY_SUB);
        this.jti = str15;
        this.iss = str16;
        this.aud = str17;
        this.nonce = str18;
        this.exp = j;
        this.iat = j2;
        this.sub = str19;
        this.name = str6;
        this.givenName = str7;
        this.middleName = str8;
        this.familyName = str9;
        this.email = str10;
        this.picture = str11;
        Map<String, String> map7 = null;
        this.userFriends = collection2 != null ? Collections.unmodifiableSet(new HashSet(collection2)) : null;
        this.userBirthday = str12;
        this.userAgeRange = map4 != null ? Collections.unmodifiableMap(new HashMap(map4)) : null;
        this.userHometown = map5 != null ? Collections.unmodifiableMap(new HashMap(map5)) : null;
        this.userLocation = map6 != null ? Collections.unmodifiableMap(new HashMap(map6)) : map7;
        this.userGender = str13;
        this.userLink = str14;
    }

    public AuthenticationTokenClaims(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        this.jti = Validate.notNullOrEmpty(parcel.readString(), JSON_KEY_JIT);
        this.iss = Validate.notNullOrEmpty(parcel.readString(), JSON_KEY_ISS);
        this.aud = Validate.notNullOrEmpty(parcel.readString(), JSON_KEY_AUD);
        this.nonce = Validate.notNullOrEmpty(parcel.readString(), "nonce");
        this.exp = parcel.readLong();
        this.iat = parcel.readLong();
        this.sub = Validate.notNullOrEmpty(parcel.readString(), JSON_KEY_SUB);
        this.name = parcel.readString();
        this.givenName = parcel.readString();
        this.middleName = parcel.readString();
        this.familyName = parcel.readString();
        this.email = parcel.readString();
        this.picture = parcel.readString();
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        Map<String, String> map = null;
        this.userFriends = createStringArrayList != null ? Collections.unmodifiableSet(new HashSet(createStringArrayList)) : null;
        this.userBirthday = parcel.readString();
        HashMap readHashMap = parcel.readHashMap(C8252OooO0OO.class.getClassLoader());
        readHashMap = !(readHashMap instanceof HashMap) ? null : readHashMap;
        this.userAgeRange = readHashMap != null ? Collections.unmodifiableMap(readHashMap) : null;
        Class<C8258OooOO0> cls = C8258OooOO0.class;
        HashMap readHashMap2 = parcel.readHashMap(cls.getClassLoader());
        readHashMap2 = !(readHashMap2 instanceof HashMap) ? null : readHashMap2;
        this.userHometown = readHashMap2 != null ? Collections.unmodifiableMap(readHashMap2) : null;
        HashMap readHashMap3 = parcel.readHashMap(cls.getClassLoader());
        readHashMap3 = !(readHashMap3 instanceof HashMap) ? null : readHashMap3;
        this.userLocation = readHashMap3 != null ? Collections.unmodifiableMap(readHashMap3) : map;
        this.userGender = parcel.readString();
        this.userLink = parcel.readString();
    }
}
