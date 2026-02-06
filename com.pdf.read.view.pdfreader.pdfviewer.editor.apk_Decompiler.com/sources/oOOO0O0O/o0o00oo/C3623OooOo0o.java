package oOOO0O0O.o0O00OO;

import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0O00OO.OooOo0o  reason: case insensitive filesystem */
public final class C3623OooOo0o implements C3627OooOoo {
    private int acquired;
    private final boolean isMemoryCacheable;
    private final boolean isRecyclable;
    private boolean isRecycled;
    private final C4724BsUTWEAMAI key;
    private final C3622OooOo0O listener;
    private final C3627OooOoo resource;

    public C3623OooOo0o(C3627OooOoo oooOoo, boolean z, boolean z2, C4724BsUTWEAMAI bsUTWEAMAI, C3622OooOo0O oooOo0O) {
        C8368OooOo0o.OooOOo0(oooOoo, "Argument must not be null");
        this.resource = oooOoo;
        this.isMemoryCacheable = z;
        this.isRecyclable = z2;
        this.key = bsUTWEAMAI;
        C8368OooOo0o.OooOOo0(oooOo0O, "Argument must not be null");
        this.listener = oooOo0O;
    }

    public final boolean BsUTWEAMAI() {
        return this.isMemoryCacheable;
    }

    public final C3627OooOoo DxDJysLV5r() {
        return this.resource;
    }

    public final synchronized void HISPj7KHQ7() {
        if (this.acquired > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        } else if (!this.isRecycled) {
            this.isRecycled = true;
            if (this.isRecyclable) {
                this.resource.HISPj7KHQ7();
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
    }

    public final void R7N8DF4OVS() {
        boolean z;
        synchronized (this) {
            int i = this.acquired;
            if (i > 0) {
                z = true;
                int i2 = i - 1;
                this.acquired = i2;
                if (i2 != 0) {
                    z = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z) {
            ((OooOOO) this.listener).R7N8DF4OVS(this.key, this);
        }
    }

    public final synchronized void Wja3o2vx62() {
        if (!this.isRecycled) {
            this.acquired++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    public final Class eyd3OXAZgV() {
        return this.resource.eyd3OXAZgV();
    }

    public final Object get() {
        return this.resource.get();
    }

    public final int getSize() {
        return this.resource.getSize();
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.isMemoryCacheable + ", listener=" + this.listener + ", key=" + this.key + ", acquired=" + this.acquired + ", isRecycled=" + this.isRecycled + ", resource=" + this.resource + '}';
    }
}
