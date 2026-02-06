package oOOO0O0O.o0OOOoO;

import com.google.android.datatransport.cct.internal.NetworkConnectionInfo$MobileSubtype;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo$NetworkType;

/* renamed from: oOOO0O0O.o0OOOoO.OooOo0o  reason: case insensitive filesystem */
public final class C4076OooOo0o extends C4084Oooo00O {
    private final NetworkConnectionInfo$MobileSubtype mobileSubtype;
    private final NetworkConnectionInfo$NetworkType networkType;

    public C4076OooOo0o(NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType, NetworkConnectionInfo$MobileSubtype networkConnectionInfo$MobileSubtype) {
        this.networkType = networkConnectionInfo$NetworkType;
        this.mobileSubtype = networkConnectionInfo$MobileSubtype;
    }

    public final NetworkConnectionInfo$MobileSubtype HISPj7KHQ7() {
        return this.mobileSubtype;
    }

    public final NetworkConnectionInfo$NetworkType Wja3o2vx62() {
        return this.networkType;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4084Oooo00O)) {
            return false;
        }
        C4084Oooo00O oooo00O = (C4084Oooo00O) obj;
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType = this.networkType;
        if (networkConnectionInfo$NetworkType != null ? networkConnectionInfo$NetworkType.equals(((C4076OooOo0o) oooo00O).networkType) : ((C4076OooOo0o) oooo00O).networkType == null) {
            NetworkConnectionInfo$MobileSubtype networkConnectionInfo$MobileSubtype = this.mobileSubtype;
            if (networkConnectionInfo$MobileSubtype == null) {
                if (((C4076OooOo0o) oooo00O).mobileSubtype == null) {
                    return true;
                }
            } else if (networkConnectionInfo$MobileSubtype.equals(((C4076OooOo0o) oooo00O).mobileSubtype)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        NetworkConnectionInfo$NetworkType networkConnectionInfo$NetworkType = this.networkType;
        int i = 0;
        int hashCode = ((networkConnectionInfo$NetworkType == null ? 0 : networkConnectionInfo$NetworkType.hashCode()) ^ 1000003) * 1000003;
        NetworkConnectionInfo$MobileSubtype networkConnectionInfo$MobileSubtype = this.mobileSubtype;
        if (networkConnectionInfo$MobileSubtype != null) {
            i = networkConnectionInfo$MobileSubtype.hashCode();
        }
        return hashCode ^ i;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.networkType + ", mobileSubtype=" + this.mobileSubtype + "}";
    }
}
