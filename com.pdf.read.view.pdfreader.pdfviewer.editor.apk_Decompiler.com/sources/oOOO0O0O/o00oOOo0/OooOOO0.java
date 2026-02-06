package oOOO0O0O.o00OoOO0;

import androidx.room.ObservedTableStates$ObserveOp;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOOO0 {
    private final ReentrantLock lock = new ReentrantLock();
    private boolean needsSync;
    private final boolean[] tableObservedState;
    private final long[] tableObserversCount;

    public OooOOO0(int i) {
        this.tableObserversCount = new long[i];
        this.tableObservedState = new boolean[i];
    }

    public final void BsUTWEAMAI() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            boolean[] zArr = this.tableObservedState;
            int length = zArr.length;
            C8255OooO0o0.OooOOO0(zArr, "<this>");
            Arrays.fill(zArr, 0, length, false);
            this.needsSync = true;
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean DxDJysLV5r(int[] iArr) {
        C8255OooO0o0.OooOOO0(iArr, "tableIds");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            boolean z = false;
            for (int i : iArr) {
                long[] jArr = this.tableObserversCount;
                long j = jArr[i];
                jArr[i] = j - 1;
                if (j == 1) {
                    z = true;
                    this.needsSync = true;
                }
            }
            return z;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void HISPj7KHQ7() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.needsSync = true;
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final ObservedTableStates$ObserveOp[] Wja3o2vx62() {
        ObservedTableStates$ObserveOp observedTableStates$ObserveOp;
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            ObservedTableStates$ObserveOp[] observedTableStates$ObserveOpArr = null;
            if (!this.needsSync) {
                reentrantLock.unlock();
                return null;
            }
            this.needsSync = false;
            int length = this.tableObserversCount.length;
            ObservedTableStates$ObserveOp[] observedTableStates$ObserveOpArr2 = new ObservedTableStates$ObserveOp[length];
            int i = 0;
            boolean z = false;
            while (i < length) {
                boolean z2 = true;
                boolean z3 = this.tableObserversCount[i] > 0;
                boolean[] zArr = this.tableObservedState;
                if (z3 != zArr[i]) {
                    zArr[i] = z3;
                    observedTableStates$ObserveOp = z3 ? ObservedTableStates$ObserveOp.ADD : ObservedTableStates$ObserveOp.REMOVE;
                } else {
                    z2 = z;
                    observedTableStates$ObserveOp = ObservedTableStates$ObserveOp.NO_OP;
                }
                observedTableStates$ObserveOpArr2[i] = observedTableStates$ObserveOp;
                i++;
                z = z2;
            }
            if (z) {
                observedTableStates$ObserveOpArr = observedTableStates$ObserveOpArr2;
            }
            reentrantLock.unlock();
            return observedTableStates$ObserveOpArr;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final boolean eyd3OXAZgV(int[] iArr) {
        C8255OooO0o0.OooOOO0(iArr, "tableIds");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            boolean z = false;
            for (int i : iArr) {
                long[] jArr = this.tableObserversCount;
                long j = jArr[i];
                jArr[i] = 1 + j;
                if (j == 0) {
                    z = true;
                    this.needsSync = true;
                }
            }
            return z;
        } finally {
            reentrantLock.unlock();
        }
    }
}
