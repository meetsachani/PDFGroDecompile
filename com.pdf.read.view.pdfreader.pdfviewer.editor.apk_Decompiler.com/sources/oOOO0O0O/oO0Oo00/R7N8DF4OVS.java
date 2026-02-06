package oOOO0O0O.oO0OO00;

import com.ironsource.m5;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public abstract class R7N8DF4OVS implements BsUTWEAMAI {
    private static final /* synthetic */ AtomicIntegerFieldUpdater borrowed$FU;
    private static final /* synthetic */ AtomicIntegerFieldUpdater disposed$FU;
    @NotNull
    private volatile /* synthetic */ int borrowed = 0;
    @NotNull
    private volatile /* synthetic */ int disposed = 0;
    @NotNull
    private volatile /* synthetic */ Object instance = null;

    static {
        Class<R7N8DF4OVS> cls = R7N8DF4OVS.class;
        borrowed$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "borrowed");
        disposed$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "disposed");
    }

    public abstract Object DxDJysLV5r();

    public final Object OooooO0() {
        int i;
        do {
            i = this.borrowed;
            if (i != 0) {
                throw new IllegalStateException("Instance is already consumed");
            }
        } while (!borrowed$FU.compareAndSet(this, i, 1));
        Object DxDJysLV5r = DxDJysLV5r();
        this.instance = DxDJysLV5r;
        return DxDJysLV5r;
    }

    public final void Wja3o2vx62() {
        Object obj;
        if (disposed$FU.compareAndSet(this, 0, 1) && (obj = this.instance) != null) {
            this.instance = null;
            eyd3OXAZgV(obj);
        }
    }

    public final void close() {
        Wja3o2vx62();
    }

    public abstract void eyd3OXAZgV(Object obj);

    public final void o00000O0(Object obj) {
        C8255OooO0o0.OooOOO0(obj, m5.p);
        if (this.instance == obj) {
            this.instance = null;
            if (disposed$FU.compareAndSet(this, 0, 1)) {
                eyd3OXAZgV(obj);
                return;
            }
            throw new IllegalStateException("An instance is already disposed");
        } else if (this.instance != null || this.borrowed == 0) {
            throw new IllegalStateException("Unable to recycle irrelevant instance");
        } else {
            throw new IllegalStateException("Already recycled or an irrelevant instance tried to be recycled");
        }
    }
}
