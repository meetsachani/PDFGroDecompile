package oOOO0O0O.oOo0000O;

import java.net.SocketAddress;
import java.util.List;
import oOOO0O0O.oO00ooOo.C7578OooOoOO;
import oOOO0O0O.oO00ooOo.C7616eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOo0000O.o000000o  reason: case insensitive filesystem */
public final class C9650o000000o {
    private List<C7578OooOoOO> addressGroups;
    private int addressIndex;
    private int groupIndex;

    public C9650o000000o(List list) {
        this.addressGroups = list;
    }

    public final boolean BsUTWEAMAI() {
        return this.groupIndex < this.addressGroups.size();
    }

    public final boolean DxDJysLV5r() {
        return this.groupIndex == 0 && this.addressIndex == 0;
    }

    public final SocketAddress HISPj7KHQ7() {
        return (SocketAddress) this.addressGroups.get(this.groupIndex).HISPj7KHQ7().get(this.addressIndex);
    }

    public final void R7N8DF4OVS() {
        this.groupIndex = 0;
        this.addressIndex = 0;
    }

    public final void SJowARcXwM(List list) {
        this.addressGroups = list;
        R7N8DF4OVS();
    }

    public final C7616eyd3OXAZgV Wja3o2vx62() {
        return this.addressGroups.get(this.groupIndex).Wja3o2vx62();
    }

    public final boolean cWbN6pumKk(SocketAddress socketAddress) {
        int i = 0;
        while (i < this.addressGroups.size()) {
            int indexOf = this.addressGroups.get(i).HISPj7KHQ7().indexOf(socketAddress);
            if (indexOf == -1) {
                i++;
            } else {
                this.groupIndex = i;
                this.addressIndex = indexOf;
                return true;
            }
        }
        return false;
    }

    public final void eyd3OXAZgV() {
        int i = this.addressIndex + 1;
        this.addressIndex = i;
        if (i >= this.addressGroups.get(this.groupIndex).HISPj7KHQ7().size()) {
            this.groupIndex++;
            this.addressIndex = 0;
        }
    }
}
