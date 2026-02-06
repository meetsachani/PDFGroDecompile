package oOOO0O0O.o0OOOoO;

import com.google.android.datatransport.cct.internal.ClientInfo$ClientType;

/* renamed from: oOOO0O0O.o0OOOoO.OooO0oo  reason: case insensitive filesystem */
public final class C4068OooO0oo extends C4078OooOoO0 {
    private final C4060HISPj7KHQ7 androidClientInfo;
    private final ClientInfo$ClientType clientType;

    public C4068OooO0oo(ClientInfo$ClientType clientInfo$ClientType, C4060HISPj7KHQ7 hISPj7KHQ7) {
        this.clientType = clientInfo$ClientType;
        this.androidClientInfo = hISPj7KHQ7;
    }

    public final C4060HISPj7KHQ7 HISPj7KHQ7() {
        return this.androidClientInfo;
    }

    public final ClientInfo$ClientType Wja3o2vx62() {
        return this.clientType;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4078OooOoO0)) {
            return false;
        }
        C4078OooOoO0 oooOoO0 = (C4078OooOoO0) obj;
        ClientInfo$ClientType clientInfo$ClientType = this.clientType;
        if (clientInfo$ClientType != null ? clientInfo$ClientType.equals(((C4068OooO0oo) oooOoO0).clientType) : ((C4068OooO0oo) oooOoO0).clientType == null) {
            C4060HISPj7KHQ7 hISPj7KHQ7 = this.androidClientInfo;
            if (hISPj7KHQ7 == null) {
                if (((C4068OooO0oo) oooOoO0).androidClientInfo == null) {
                    return true;
                }
            } else if (hISPj7KHQ7.equals(((C4068OooO0oo) oooOoO0).androidClientInfo)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        ClientInfo$ClientType clientInfo$ClientType = this.clientType;
        int i = 0;
        int hashCode = ((clientInfo$ClientType == null ? 0 : clientInfo$ClientType.hashCode()) ^ 1000003) * 1000003;
        C4060HISPj7KHQ7 hISPj7KHQ7 = this.androidClientInfo;
        if (hISPj7KHQ7 != null) {
            i = hISPj7KHQ7.hashCode();
        }
        return hashCode ^ i;
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.clientType + ", androidClientInfo=" + this.androidClientInfo + "}";
    }
}
