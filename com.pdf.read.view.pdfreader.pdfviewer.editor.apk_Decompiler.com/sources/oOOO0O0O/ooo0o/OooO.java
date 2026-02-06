package oOOO0O0O.ooo0o;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class OooO {
    public static final /* synthetic */ AtomicIntegerFieldUpdater HISPj7KHQ7;
    public static final /* synthetic */ AtomicIntegerFieldUpdater Wja3o2vx62;
    public static final /* synthetic */ AtomicIntegerFieldUpdater eyd3OXAZgV;
    @NotNull
    public volatile /* synthetic */ int _availableForRead$internal = 0;
    @NotNull
    public volatile /* synthetic */ int _availableForWrite$internal;
    @NotNull
    volatile /* synthetic */ int _pendingToFlush;
    private final int totalCapacity;

    static {
        Class<OooO> cls = OooO.class;
        HISPj7KHQ7 = AtomicIntegerFieldUpdater.newUpdater(cls, "_availableForRead$internal");
        Wja3o2vx62 = AtomicIntegerFieldUpdater.newUpdater(cls, "_availableForWrite$internal");
        eyd3OXAZgV = AtomicIntegerFieldUpdater.newUpdater(cls, "_pendingToFlush");
    }

    public OooO(int i) {
        this.totalCapacity = i;
        this._availableForWrite$internal = i;
        this._pendingToFlush = 0;
    }

    public final boolean BsUTWEAMAI() {
        return this._availableForWrite$internal == 0;
    }

    public final boolean DxDJysLV5r() {
        return this._availableForWrite$internal == this.totalCapacity;
    }

    public final void HISPj7KHQ7(int i) {
        int i2;
        int i3;
        do {
            i2 = this._availableForWrite$internal;
            i3 = i2 + i;
            if (i3 > this.totalCapacity) {
                StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i2, i, "Completed read overflow: ", " + ", " = ");
                BsUTWEAMAI.append(i3);
                BsUTWEAMAI.append(" > ");
                BsUTWEAMAI.append(this.totalCapacity);
                throw new IllegalArgumentException(BsUTWEAMAI.toString());
            }
        } while (!Wja3o2vx62.compareAndSet(this, i2, i3));
    }

    public final boolean OooO00o(int i) {
        int i2;
        do {
            i2 = this._availableForRead$internal;
            if (i2 < i) {
                return false;
            }
        } while (!HISPj7KHQ7.compareAndSet(this, i2, i2 - i));
        return true;
    }

    public final int OooO0O0(int i) {
        int i2;
        int min;
        do {
            i2 = this._availableForWrite$internal;
            min = Math.min(i, i2);
            if (min == 0) {
                return 0;
            }
        } while (!Wja3o2vx62.compareAndSet(this, i2, i2 - min));
        return Math.min(i, i2);
    }

    public final boolean OooO0OO(int i) {
        int i2;
        do {
            i2 = this._availableForWrite$internal;
            if (i2 < i) {
                return false;
            }
        } while (!Wja3o2vx62.compareAndSet(this, i2, i2 - i));
        return true;
    }

    public final int OyIbF7L6XB(int i) {
        int i2;
        int min;
        do {
            i2 = this._availableForRead$internal;
            min = Math.min(i, i2);
            if (min == 0) {
                return 0;
            }
        } while (!HISPj7KHQ7.compareAndSet(this, i2, i2 - min));
        return Math.min(i, i2);
    }

    public final void R7N8DF4OVS() {
        this._availableForRead$internal = this.totalCapacity;
        this._availableForWrite$internal = 0;
        this._pendingToFlush = 0;
    }

    public final boolean SJowARcXwM() {
        int i;
        do {
            i = this._availableForWrite$internal;
            if (this._pendingToFlush > 0 || this._availableForRead$internal > 0 || i != this.totalCapacity) {
                return false;
            }
        } while (!Wja3o2vx62.compareAndSet(this, i, 0));
        return true;
    }

    public final void Wja3o2vx62(int i) {
        int i2;
        int i3;
        do {
            i2 = this._pendingToFlush;
            i3 = i2 + i;
            if (i3 > this.totalCapacity) {
                StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i2, i, "Complete write overflow: ", " + ", " > ");
                BsUTWEAMAI.append(this.totalCapacity);
                throw new IllegalArgumentException(BsUTWEAMAI.toString());
            }
        } while (!eyd3OXAZgV.compareAndSet(this, i2, i3));
    }

    public final void cWbN6pumKk() {
        this._availableForRead$internal = 0;
        this._pendingToFlush = 0;
        this._availableForWrite$internal = this.totalCapacity;
    }

    public final boolean eyd3OXAZgV() {
        int andSet = eyd3OXAZgV.getAndSet(this, 0);
        return andSet == 0 ? this._availableForRead$internal > 0 : HISPj7KHQ7.addAndGet(this, andSet) > 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RingBufferCapacity[read: ");
        sb.append(this._availableForRead$internal);
        sb.append(", write: ");
        sb.append(this._availableForWrite$internal);
        sb.append(", flush: ");
        sb.append(this._pendingToFlush);
        sb.append(", capacity: ");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.totalCapacity, ']');
    }
}
