package com.facebook;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.AccessToken;
import com.facebook.internal.ImageRequest;
import com.facebook.internal.Utility;
import com.facebook.internal.Validate;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public final class Profile implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<Profile> CREATOR = new Object();
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String FIRST_NAME_KEY = "first_name";
    @NotNull
    private static final String ID_KEY = "id";
    @NotNull
    private static final String LAST_NAME_KEY = "last_name";
    @NotNull
    private static final String LINK_URI_KEY = "link_uri";
    @NotNull
    private static final String MIDDLE_NAME_KEY = "middle_name";
    @NotNull
    private static final String NAME_KEY = "name";
    @NotNull
    private static final String PICTURE_URI_KEY = "picture_uri";
    /* access modifiers changed from: private */
    public static final String TAG = "Profile";
    @Nullable
    private final String firstName;
    @Nullable
    private final String id;
    @Nullable
    private final String lastName;
    @Nullable
    private final Uri linkUri;
    @Nullable
    private final String middleName;
    @Nullable
    private final String name;
    @Nullable
    private final Uri pictureUri;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, com.facebook.internal.Utility$GraphMeRequestWithCacheCallback] */
        public final void fetchProfileForCurrentAccessToken() {
            AccessToken.Companion companion = AccessToken.Companion;
            AccessToken currentAccessToken = companion.getCurrentAccessToken();
            if (currentAccessToken != null) {
                if (!companion.isCurrentAccessTokenActive()) {
                    setCurrentProfile((Profile) null);
                } else {
                    Utility.getGraphMeRequestWithCacheAsync(currentAccessToken.getToken(), new Object());
                }
            }
        }

        @Nullable
        public final Profile getCurrentProfile() {
            return ProfileManager.Companion.getInstance().getCurrentProfile();
        }

        public final void setCurrentProfile(@Nullable Profile profile) {
            ProfileManager.Companion.getInstance().setCurrentProfile(profile);
        }
    }

    public Profile(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Uri uri) {
        this(str, str2, str3, str4, str5, uri, (Uri) null, 64, (C8263OyIbF7L6XB) null);
    }

    public static final void fetchProfileForCurrentAccessToken() {
        Companion.fetchProfileForCurrentAccessToken();
    }

    @Nullable
    public static final Profile getCurrentProfile() {
        return Companion.getCurrentProfile();
    }

    public static final void setCurrentProfile(@Nullable Profile profile) {
        Companion.setCurrentProfile(profile);
    }

    public int describeContents() {
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0020, code lost:
        r1 = r4.firstName;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0036, code lost:
        r1 = r4.middleName;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x004c, code lost:
        r1 = r4.lastName;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0062, code lost:
        r1 = r4.name;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0078, code lost:
        r1 = r4.linkUri;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x008e, code lost:
        r1 = r4.pictureUri;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(@org.jetbrains.annotations.Nullable java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof com.facebook.Profile
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            java.lang.String r1 = r4.id
            if (r1 != 0) goto L_0x0015
            r3 = r5
            com.facebook.Profile r3 = (com.facebook.Profile) r3
            java.lang.String r3 = r3.id
            if (r3 == 0) goto L_0x0020
        L_0x0015:
            r3 = r5
            com.facebook.Profile r3 = (com.facebook.Profile) r3
            java.lang.String r3 = r3.id
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)
            if (r1 == 0) goto L_0x00a4
        L_0x0020:
            java.lang.String r1 = r4.firstName
            if (r1 != 0) goto L_0x002b
            r3 = r5
            com.facebook.Profile r3 = (com.facebook.Profile) r3
            java.lang.String r3 = r3.firstName
            if (r3 == 0) goto L_0x0036
        L_0x002b:
            r3 = r5
            com.facebook.Profile r3 = (com.facebook.Profile) r3
            java.lang.String r3 = r3.firstName
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)
            if (r1 == 0) goto L_0x00a4
        L_0x0036:
            java.lang.String r1 = r4.middleName
            if (r1 != 0) goto L_0x0041
            r3 = r5
            com.facebook.Profile r3 = (com.facebook.Profile) r3
            java.lang.String r3 = r3.middleName
            if (r3 == 0) goto L_0x004c
        L_0x0041:
            r3 = r5
            com.facebook.Profile r3 = (com.facebook.Profile) r3
            java.lang.String r3 = r3.middleName
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)
            if (r1 == 0) goto L_0x00a4
        L_0x004c:
            java.lang.String r1 = r4.lastName
            if (r1 != 0) goto L_0x0057
            r3 = r5
            com.facebook.Profile r3 = (com.facebook.Profile) r3
            java.lang.String r3 = r3.lastName
            if (r3 == 0) goto L_0x0062
        L_0x0057:
            r3 = r5
            com.facebook.Profile r3 = (com.facebook.Profile) r3
            java.lang.String r3 = r3.lastName
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)
            if (r1 == 0) goto L_0x00a4
        L_0x0062:
            java.lang.String r1 = r4.name
            if (r1 != 0) goto L_0x006d
            r3 = r5
            com.facebook.Profile r3 = (com.facebook.Profile) r3
            java.lang.String r3 = r3.name
            if (r3 == 0) goto L_0x0078
        L_0x006d:
            r3 = r5
            com.facebook.Profile r3 = (com.facebook.Profile) r3
            java.lang.String r3 = r3.name
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)
            if (r1 == 0) goto L_0x00a4
        L_0x0078:
            android.net.Uri r1 = r4.linkUri
            if (r1 != 0) goto L_0x0083
            r3 = r5
            com.facebook.Profile r3 = (com.facebook.Profile) r3
            android.net.Uri r3 = r3.linkUri
            if (r3 == 0) goto L_0x008e
        L_0x0083:
            r3 = r5
            com.facebook.Profile r3 = (com.facebook.Profile) r3
            android.net.Uri r3 = r3.linkUri
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r3)
            if (r1 == 0) goto L_0x00a4
        L_0x008e:
            android.net.Uri r1 = r4.pictureUri
            if (r1 != 0) goto L_0x0099
            r3 = r5
            com.facebook.Profile r3 = (com.facebook.Profile) r3
            android.net.Uri r3 = r3.pictureUri
            if (r3 == 0) goto L_0x00a5
        L_0x0099:
            com.facebook.Profile r5 = (com.facebook.Profile) r5
            android.net.Uri r5 = r5.pictureUri
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r5)
            if (r5 == 0) goto L_0x00a4
            goto L_0x00a5
        L_0x00a4:
            r0 = r2
        L_0x00a5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.Profile.equals(java.lang.Object):boolean");
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final Uri getLinkUri() {
        return this.linkUri;
    }

    @Nullable
    public final String getMiddleName() {
        return this.middleName;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Uri getPictureUri() {
        return this.pictureUri;
    }

    @NotNull
    public final Uri getProfilePictureUri(int i, int i2) {
        String str;
        Uri uri = this.pictureUri;
        if (uri != null) {
            return uri;
        }
        AccessToken.Companion companion = AccessToken.Companion;
        if (companion.isCurrentAccessTokenActive()) {
            AccessToken currentAccessToken = companion.getCurrentAccessToken();
            str = currentAccessToken != null ? currentAccessToken.getToken() : null;
        } else {
            str = "";
        }
        return ImageRequest.Companion.getProfilePictureUri(this.id, i, i2, str);
    }

    public int hashCode() {
        String str = this.id;
        int hashCode = IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0);
        String str2 = this.firstName;
        if (str2 != null) {
            hashCode = (hashCode * 31) + str2.hashCode();
        }
        String str3 = this.middleName;
        if (str3 != null) {
            hashCode = (hashCode * 31) + str3.hashCode();
        }
        String str4 = this.lastName;
        if (str4 != null) {
            hashCode = (hashCode * 31) + str4.hashCode();
        }
        String str5 = this.name;
        if (str5 != null) {
            hashCode = (hashCode * 31) + str5.hashCode();
        }
        Uri uri = this.linkUri;
        if (uri != null) {
            hashCode = (hashCode * 31) + uri.hashCode();
        }
        Uri uri2 = this.pictureUri;
        return uri2 != null ? (hashCode * 31) + uri2.hashCode() : hashCode;
    }

    @Nullable
    public final JSONObject toJSONObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.id);
            jSONObject.put(FIRST_NAME_KEY, this.firstName);
            jSONObject.put("middle_name", this.middleName);
            jSONObject.put(LAST_NAME_KEY, this.lastName);
            jSONObject.put("name", this.name);
            Uri uri = this.linkUri;
            if (uri != null) {
                jSONObject.put(LINK_URI_KEY, uri.toString());
            }
            Uri uri2 = this.pictureUri;
            if (uri2 != null) {
                jSONObject.put(PICTURE_URI_KEY, uri2.toString());
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "dest");
        parcel.writeString(this.id);
        parcel.writeString(this.firstName);
        parcel.writeString(this.middleName);
        parcel.writeString(this.lastName);
        parcel.writeString(this.name);
        Uri uri = this.linkUri;
        String str = null;
        parcel.writeString(uri != null ? uri.toString() : null);
        Uri uri2 = this.pictureUri;
        if (uri2 != null) {
            str = uri2.toString();
        }
        parcel.writeString(str);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Profile(String str, String str2, String str3, String str4, String str5, Uri uri, Uri uri2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, str2, str3, str4, str5, uri, (i & 64) != 0 ? null : uri2);
    }

    public Profile(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Uri uri, @Nullable Uri uri2) {
        Validate.notNullOrEmpty(str, "id");
        this.id = str;
        this.firstName = str2;
        this.middleName = str3;
        this.lastName = str4;
        this.name = str5;
        this.linkUri = uri;
        this.pictureUri = uri2;
    }

    public Profile(@NotNull JSONObject jSONObject) {
        Uri uri;
        C8255OooO0o0.OooOOO0(jSONObject, "jsonObject");
        Uri uri2 = null;
        this.id = jSONObject.optString("id", (String) null);
        this.firstName = jSONObject.optString(FIRST_NAME_KEY, (String) null);
        this.middleName = jSONObject.optString("middle_name", (String) null);
        this.lastName = jSONObject.optString(LAST_NAME_KEY, (String) null);
        this.name = jSONObject.optString("name", (String) null);
        String optString = jSONObject.optString(LINK_URI_KEY, (String) null);
        if (optString == null) {
            uri = null;
        } else {
            uri = Uri.parse(optString);
        }
        this.linkUri = uri;
        String optString2 = jSONObject.optString(PICTURE_URI_KEY, (String) null);
        this.pictureUri = optString2 != null ? Uri.parse(optString2) : uri2;
    }

    public Profile(Parcel parcel, C8263OyIbF7L6XB oyIbF7L6XB) {
        Uri uri;
        this.id = parcel.readString();
        this.firstName = parcel.readString();
        this.middleName = parcel.readString();
        this.lastName = parcel.readString();
        this.name = parcel.readString();
        String readString = parcel.readString();
        Uri uri2 = null;
        if (readString == null) {
            uri = null;
        } else {
            uri = Uri.parse(readString);
        }
        this.linkUri = uri;
        String readString2 = parcel.readString();
        this.pictureUri = readString2 != null ? Uri.parse(readString2) : uri2;
    }
}
