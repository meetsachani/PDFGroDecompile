package oOOO0O0O.oOOOOoo;

/* renamed from: oOOO0O0O.oOOOOoo.OooO0O0  reason: case insensitive filesystem */
public final class C9321OooO0O0 {
    private String applicationId;
    private String oauthClientId;
    private String zendeskUrl;

    public C9321OooO0O0(String str, String str2, String str3) {
        this.applicationId = str;
        this.zendeskUrl = str2;
        this.oauthClientId = str3;
    }

    public final String HISPj7KHQ7() {
        return this.applicationId;
    }

    public final String Wja3o2vx62() {
        return this.oauthClientId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C9321OooO0O0.class != obj.getClass()) {
            return false;
        }
        C9321OooO0O0 oooO0O0 = (C9321OooO0O0) obj;
        String str = this.applicationId;
        if (str == null ? oooO0O0.applicationId != null : !str.equals(oooO0O0.applicationId)) {
            return false;
        }
        String str2 = this.zendeskUrl;
        if (str2 == null ? oooO0O0.zendeskUrl != null : !str2.equals(oooO0O0.zendeskUrl)) {
            return false;
        }
        String str3 = this.oauthClientId;
        String str4 = oooO0O0.oauthClientId;
        return str3 != null ? str3.equals(str4) : str4 == null;
    }

    public final String eyd3OXAZgV() {
        return this.zendeskUrl;
    }

    public final int hashCode() {
        String str = this.applicationId;
        int i = 0;
        int hashCode = str != null ? str.hashCode() : 0;
        String str2 = this.zendeskUrl;
        int hashCode2 = str2 != null ? str2.hashCode() : 0;
        String str3 = this.oauthClientId;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return (((hashCode * 31) + hashCode2) * 31) + i;
    }
}
