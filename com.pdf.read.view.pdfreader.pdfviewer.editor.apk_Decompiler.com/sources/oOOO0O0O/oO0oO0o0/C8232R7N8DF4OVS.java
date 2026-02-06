package oOOO0O0O.oO0oO0O0;

import java.util.ConcurrentModificationException;
import kotlin.collections.builders.MapBuilder;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oO0O0.R7N8DF4OVS  reason: case insensitive filesystem */
public abstract class C8232R7N8DF4OVS {
    private int expectedModCount;
    private int index;
    private int lastIndex = -1;
    @NotNull
    private final MapBuilder<Object, Object> map;

    public C8232R7N8DF4OVS(MapBuilder mapBuilder) {
        C8255OooO0o0.OooOOO0(mapBuilder, "map");
        this.map = mapBuilder;
        this.expectedModCount = mapBuilder.modCount;
        cWbN6pumKk();
    }

    public final int BsUTWEAMAI() {
        return this.lastIndex;
    }

    public final int DxDJysLV5r() {
        return this.index;
    }

    public final void HISPj7KHQ7() {
        if (this.map.modCount != this.expectedModCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void OooO00o(int i) {
        this.lastIndex = i;
    }

    public final MapBuilder R7N8DF4OVS() {
        return this.map;
    }

    public final void SJowARcXwM(int i) {
        this.index = i;
    }

    public final void cWbN6pumKk() {
        while (this.index < this.map.length) {
            int[] access$getPresenceArray$p = this.map.presenceArray;
            int i = this.index;
            if (access$getPresenceArray$p[i] < 0) {
                this.index = i + 1;
            } else {
                return;
            }
        }
    }

    public final boolean hasNext() {
        return this.index < this.map.length;
    }

    public final void remove() {
        HISPj7KHQ7();
        if (this.lastIndex != -1) {
            this.map.checkIsMutable$kotlin_stdlib();
            this.map.removeEntryAt(this.lastIndex);
            this.lastIndex = -1;
            this.expectedModCount = this.map.modCount;
            return;
        }
        throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
    }
}
