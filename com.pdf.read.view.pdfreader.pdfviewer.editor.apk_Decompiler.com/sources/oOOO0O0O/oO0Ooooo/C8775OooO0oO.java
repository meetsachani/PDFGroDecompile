package oOOO0O0O.oO0oooOO;

import java.io.Closeable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooO0oO  reason: case insensitive filesystem */
public abstract class C8775OooO0oO implements Closeable {
    /* access modifiers changed from: private */
    public boolean closed;
    @NotNull
    private final ReentrantLock lock = new ReentrantLock();
    /* access modifiers changed from: private */
    public int openStreamCount;
    private final boolean readWrite;

    public C8775OooO0oO(boolean z) {
        this.readWrite = z;
    }

    /* JADX INFO: finally extract failed */
    public static C8774OooO0o0 OooOo0o(C8775OooO0oO oooO0oO) {
        if (oooO0oO.readWrite) {
            ReentrantLock reentrantLock = oooO0oO.lock;
            reentrantLock.lock();
            try {
                if (!oooO0oO.closed) {
                    oooO0oO.openStreamCount++;
                    reentrantLock.unlock();
                    return new C8774OooO0o0(oooO0oO, 0);
                }
                throw new IllegalStateException("closed".toString());
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } else {
            throw new IllegalStateException("file handle is read-only".toString());
        }
    }

    public abstract void OooO0O0();

    public abstract void OooO0oo();

    public abstract int OooOOO(long j, byte[] bArr, int i, int i2);

    public abstract long OooOOOo();

    public abstract void OooOOoo(long j, byte[] bArr, int i, int i2);

    /* JADX INFO: finally extract failed */
    public final long OooOoOO() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (!this.closed) {
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
                return OooOOOo();
            }
            throw new IllegalStateException("closed".toString());
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    public final C8773OooO0o Oooo000(long j) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (!this.closed) {
                this.openStreamCount++;
                reentrantLock.unlock();
                return new C8773OooO0o(this, j);
            }
            throw new IllegalStateException("closed".toString());
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final ReentrantLock OyIbF7L6XB() {
        return this.lock;
    }

    public final void close() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (!this.closed) {
                this.closed = true;
                if (this.openStreamCount != 0) {
                    reentrantLock.unlock();
                    return;
                }
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
                OooO0O0();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: finally extract failed */
    public final void flush() {
        if (this.readWrite) {
            ReentrantLock reentrantLock = this.lock;
            reentrantLock.lock();
            try {
                if (!this.closed) {
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                    OooO0oo();
                    return;
                }
                throw new IllegalStateException("closed".toString());
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } else {
            throw new IllegalStateException("file handle is read-only".toString());
        }
    }
}
