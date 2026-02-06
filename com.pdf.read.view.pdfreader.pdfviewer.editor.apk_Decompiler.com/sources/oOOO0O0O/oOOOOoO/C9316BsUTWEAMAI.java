package oOOO0O0O.oOOOOoo;

import com.google.gson.annotations.SerializedName;

/* renamed from: oOOO0O0O.oOOOOoo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C9316BsUTWEAMAI {
    private String accessToken;
    @SerializedName("user_id")
    private String userId;

    public C9316BsUTWEAMAI(String str, String str2) {
        this.accessToken = str;
        this.userId = str2;
    }

    public final String HISPj7KHQ7() {
        return this.accessToken;
    }

    public final String Wja3o2vx62() {
        return this.userId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C9316BsUTWEAMAI.class != obj.getClass()) {
            return false;
        }
        C9316BsUTWEAMAI bsUTWEAMAI = (C9316BsUTWEAMAI) obj;
        String str = this.accessToken;
        if (str == null ? bsUTWEAMAI.accessToken != null : !str.equals(bsUTWEAMAI.accessToken)) {
            return false;
        }
        String str2 = this.userId;
        String str3 = bsUTWEAMAI.userId;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public final int hashCode() {
        String str = this.accessToken;
        int i = 0;
        int hashCode = str != null ? str.hashCode() : 0;
        String str2 = this.userId;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return (hashCode * 31) + i;
    }
}
