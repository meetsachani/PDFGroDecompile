package oOOO0O0O.oOo0000O;

import com.google.common.collect.ImmutableList;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.oO00ooOo.C7578OooOoOO;

public final class o000OOO {
    private List<C7578OooOoOO> addressGroups;
    private int addressIndex;
    private int groupIndex;

    public o000OOO(ImmutableList immutableList) {
        this.addressGroups = immutableList == null ? Collections.emptyList() : immutableList;
    }

    public final boolean BsUTWEAMAI(SocketAddress socketAddress) {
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

    public final void DxDJysLV5r() {
        this.groupIndex = 0;
        this.addressIndex = 0;
    }

    public final SocketAddress HISPj7KHQ7() {
        if (eyd3OXAZgV()) {
            return (SocketAddress) this.addressGroups.get(this.groupIndex).HISPj7KHQ7().get(this.addressIndex);
        }
        throw new IllegalStateException("Index is past the end of the address group list");
    }

    public final int R7N8DF4OVS() {
        List<C7578OooOoOO> list = this.addressGroups;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final boolean Wja3o2vx62() {
        if (!eyd3OXAZgV()) {
            return false;
        }
        int i = this.addressIndex + 1;
        this.addressIndex = i;
        if (i < this.addressGroups.get(this.groupIndex).HISPj7KHQ7().size()) {
            return true;
        }
        int i2 = this.groupIndex + 1;
        this.groupIndex = i2;
        this.addressIndex = 0;
        return i2 < this.addressGroups.size();
    }

    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=com.google.common.collect.ImmutableList, code=java.util.List, for r1v0, types: [com.google.common.collect.ImmutableList] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void cWbN6pumKk(java.util.List r1) {
        /*
            r0 = this;
            if (r1 == 0) goto L_0x0003
            goto L_0x0007
        L_0x0003:
            java.util.List r1 = java.util.Collections.emptyList()
        L_0x0007:
            r0.addressGroups = r1
            r0.DxDJysLV5r()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.o000OOO.cWbN6pumKk(com.google.common.collect.ImmutableList):void");
    }

    public final boolean eyd3OXAZgV() {
        return this.groupIndex < this.addressGroups.size();
    }
}
