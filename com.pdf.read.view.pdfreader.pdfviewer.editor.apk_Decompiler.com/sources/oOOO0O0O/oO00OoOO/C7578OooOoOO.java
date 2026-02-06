package oOOO0O0O.oO00ooOo;

import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.d9;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oO00ooOo.OooOoOO  reason: case insensitive filesystem */
public final class C7578OooOoOO {
    public static final C7614Wja3o2vx62 HISPj7KHQ7 = new C7614Wja3o2vx62("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");
    private final List<SocketAddress> addrs;
    private final C7616eyd3OXAZgV attrs;
    private final int hashCode;

    public C7578OooOoOO(List list, C7616eyd3OXAZgV eyd3oxazgv) {
        C5505OooOOO0.Oooo0oO(!list.isEmpty(), "addrs is empty");
        List<SocketAddress> unmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.addrs = unmodifiableList;
        C5505OooOOO0.OoooO0O(eyd3oxazgv, "attrs");
        this.attrs = eyd3oxazgv;
        this.hashCode = unmodifiableList.hashCode();
    }

    public final List HISPj7KHQ7() {
        return this.addrs;
    }

    public final C7616eyd3OXAZgV Wja3o2vx62() {
        return this.attrs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7578OooOoOO)) {
            return false;
        }
        C7578OooOoOO oooOoOO = (C7578OooOoOO) obj;
        if (this.addrs.size() != oooOoOO.addrs.size()) {
            return false;
        }
        for (int i = 0; i < this.addrs.size(); i++) {
            if (!this.addrs.get(i).equals(oooOoOO.addrs.get(i))) {
                return false;
            }
        }
        return this.attrs.equals(oooOoOO.attrs);
    }

    public final int hashCode() {
        return this.hashCode;
    }

    public final String toString() {
        return d9.i.d + this.addrs + RemoteSettings.FORWARD_SLASH_STRING + this.attrs + d9.i.e;
    }

    public C7578OooOoOO(SocketAddress socketAddress) {
        this(Collections.singletonList(socketAddress), C7616eyd3OXAZgV.HISPj7KHQ7);
    }
}
