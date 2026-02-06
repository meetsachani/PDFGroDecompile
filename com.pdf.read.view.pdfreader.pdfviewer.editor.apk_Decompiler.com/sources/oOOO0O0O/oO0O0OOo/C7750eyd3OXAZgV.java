package oOOO0O0O.oO0O0ooo;

import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7;
import oOOO0O0O.oO0OO00.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OOO.C9763eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0O0ooo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7750eyd3OXAZgV extends C7739HISPj7KHQ7 {
    /* access modifiers changed from: private */
    @NotNull
    public static final C7750eyd3OXAZgV Empty;
    /* access modifiers changed from: private */
    @NotNull
    public static final BsUTWEAMAI EmptyPool;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    @NotNull
    private static final BsUTWEAMAI NoPool = new C7749Wja3o2vx62(0);
    @NotNull
    private static final BsUTWEAMAI NoPoolManuallyManaged = new C7749Wja3o2vx62(1);
    private static final /* synthetic */ AtomicReferenceFieldUpdater nextRef$FU;
    private static final /* synthetic */ AtomicIntegerFieldUpdater refCount$FU;
    @NotNull
    private volatile /* synthetic */ Object nextRef;
    @Nullable
    private C7750eyd3OXAZgV origin;
    @Nullable
    private final BsUTWEAMAI parentPool;
    @NotNull
    private volatile /* synthetic */ int refCount;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oO0OO00.BsUTWEAMAI] */
    static {
        ? obj = new Object();
        EmptyPool = obj;
        Empty = new C7750eyd3OXAZgV(C9763eyd3OXAZgV.Empty, (C7750eyd3OXAZgV) null, obj);
        Class<C7750eyd3OXAZgV> cls = C7750eyd3OXAZgV.class;
        nextRef$FU = AtomicReferenceFieldUpdater.newUpdater(cls, Object.class, "nextRef");
        refCount$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "refCount");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C7750eyd3OXAZgV(ByteBuffer byteBuffer, C7750eyd3OXAZgV eyd3oxazgv, BsUTWEAMAI bsUTWEAMAI) {
        super(byteBuffer);
        C8255OooO0o0.OooOOO0(byteBuffer, "memory");
        this.parentPool = bsUTWEAMAI;
        if (eyd3oxazgv != this) {
            this.nextRef = null;
            this.refCount = 1;
            this.origin = eyd3oxazgv;
            return;
        }
        throw new IllegalArgumentException("A chunk couldn't be a view of itself.".toString());
    }

    public final void OooO0oo() {
        if (this.origin == null) {
            super.OooO0oo();
            this.nextRef = null;
            return;
        }
        throw new IllegalArgumentException("Unable to reset buffer with origin".toString());
    }

    public final C7750eyd3OXAZgV OooOOOO() {
        return (C7750eyd3OXAZgV) nextRef$FU.getAndSet(this, (Object) null);
    }

    public final C7750eyd3OXAZgV OooOOOo() {
        int i;
        C7750eyd3OXAZgV eyd3oxazgv = this.origin;
        if (eyd3oxazgv == null) {
            eyd3oxazgv = this;
        }
        do {
            i = eyd3oxazgv.refCount;
            if (i > 0) {
            } else {
                throw new IllegalStateException("Unable to acquire chunk: it is already released.");
            }
        } while (!refCount$FU.compareAndSet(eyd3oxazgv, i, i + 1));
        C7750eyd3OXAZgV eyd3oxazgv2 = new C7750eyd3OXAZgV(SJowARcXwM(), eyd3oxazgv, this.parentPool);
        BsUTWEAMAI(eyd3oxazgv2);
        return eyd3oxazgv2;
    }

    public final C7750eyd3OXAZgV OooOOo() {
        return this.origin;
    }

    public final C7750eyd3OXAZgV OooOOo0() {
        return (C7750eyd3OXAZgV) this.nextRef;
    }

    public final int OooOOoo() {
        return this.refCount;
    }

    public final void OooOo0(C7750eyd3OXAZgV eyd3oxazgv) {
        if (eyd3oxazgv == null) {
            OooOOOO();
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = nextRef$FU;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, (Object) null, eyd3oxazgv)) {
            if (atomicReferenceFieldUpdater.get(this) != null) {
                throw new IllegalStateException("This chunk has already a next chunk.");
            }
        }
    }

    public final void OooOo00(BsUTWEAMAI bsUTWEAMAI) {
        int i;
        int i2;
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "pool");
        do {
            i = this.refCount;
            if (i > 0) {
                i2 = i - 1;
            } else {
                throw new IllegalStateException("Unable to release: it is already released.");
            }
        } while (!refCount$FU.compareAndSet(this, i, i2));
        if (i2 == 0) {
            C7750eyd3OXAZgV eyd3oxazgv = this.origin;
            if (eyd3oxazgv != null) {
                OooOo0O();
                eyd3oxazgv.OooOo00(bsUTWEAMAI);
                return;
            }
            BsUTWEAMAI bsUTWEAMAI2 = this.parentPool;
            if (bsUTWEAMAI2 != null) {
                bsUTWEAMAI = bsUTWEAMAI2;
            }
            bsUTWEAMAI.o00000O0(this);
        }
    }

    public final void OooOo0O() {
        if (refCount$FU.compareAndSet(this, 0, -1)) {
            OooOOOO();
            this.origin = null;
            return;
        }
        throw new IllegalStateException("Unable to unlink: buffer is in use.");
    }

    public final void OooOo0o() {
        int i;
        do {
            i = this.refCount;
            if (i < 0) {
                throw new IllegalStateException("This instance is already disposed and couldn't be borrowed.");
            } else if (i > 0) {
                throw new IllegalStateException("This instance is already in use but somehow appeared in the pool.");
            }
        } while (!refCount$FU.compareAndSet(this, i, 1));
    }
}
