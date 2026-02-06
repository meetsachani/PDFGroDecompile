package oOOO0O0O.oO0oo0;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oo0.OooO0o0  reason: case insensitive filesystem */
public final class C8543OooO0o0 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater blockingTasksInBuffer$volatile$FU;
    private static final /* synthetic */ AtomicIntegerFieldUpdater consumerIndex$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater lastScheduledTask$volatile$FU;
    private static final /* synthetic */ AtomicIntegerFieldUpdater producerIndex$volatile$FU;
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    @NotNull
    private final AtomicReferenceArray<C8544OyIbF7L6XB> buffer = new AtomicReferenceArray<>(128);
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    static {
        Class<C8543OooO0o0> cls = C8543OooO0o0.class;
        lastScheduledTask$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, Object.class, "lastScheduledTask$volatile");
        producerIndex$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "producerIndex$volatile");
        consumerIndex$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "consumerIndex$volatile");
        blockingTasksInBuffer$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "blockingTasksInBuffer$volatile");
    }

    public final C8544OyIbF7L6XB BsUTWEAMAI() {
        C8544OyIbF7L6XB oyIbF7L6XB = (C8544OyIbF7L6XB) lastScheduledTask$volatile$FU.getAndSet(this, (Object) null);
        return oyIbF7L6XB == null ? cWbN6pumKk() : oyIbF7L6XB;
    }

    public final void DxDJysLV5r(C8545R7N8DF4OVS r7n8df4ovs) {
        C8544OyIbF7L6XB oyIbF7L6XB = (C8544OyIbF7L6XB) lastScheduledTask$volatile$FU.getAndSet(this, (Object) null);
        if (oyIbF7L6XB != null) {
            r7n8df4ovs.HISPj7KHQ7(oyIbF7L6XB);
        }
        while (true) {
            C8544OyIbF7L6XB cWbN6pumKk = cWbN6pumKk();
            if (cWbN6pumKk != null) {
                r7n8df4ovs.HISPj7KHQ7(cWbN6pumKk);
            } else {
                return;
            }
        }
    }

    public final C8544OyIbF7L6XB HISPj7KHQ7(C8544OyIbF7L6XB oyIbF7L6XB, boolean z) {
        if (z) {
            return Wja3o2vx62(oyIbF7L6XB);
        }
        C8544OyIbF7L6XB oyIbF7L6XB2 = (C8544OyIbF7L6XB) lastScheduledTask$volatile$FU.getAndSet(this, oyIbF7L6XB);
        if (oyIbF7L6XB2 == null) {
            return null;
        }
        return Wja3o2vx62(oyIbF7L6XB2);
    }

    public final long OyIbF7L6XB(int i, Ref$ObjectRef ref$ObjectRef) {
        T t;
        if (i != 3) {
            int i2 = consumerIndex$volatile$FU.get(this);
            int i3 = producerIndex$volatile$FU.get(this);
            boolean z = i == 1;
            while (true) {
                if (i2 != i3 && (!z || blockingTasksInBuffer$volatile$FU.get(this) != 0)) {
                    int i4 = i2 + 1;
                    t = SJowARcXwM(i2, z);
                    if (t != null) {
                        break;
                    }
                    i2 = i4;
                } else {
                    t = null;
                }
            }
        } else {
            t = cWbN6pumKk();
        }
        if (t != null) {
            ref$ObjectRef.element = t;
            return -1;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = lastScheduledTask$volatile$FU;
            T t2 = (C8544OyIbF7L6XB) atomicReferenceFieldUpdater.get(this);
            if (t2 == null) {
                break;
            }
            if (((t2.o0000OO.HISPj7KHQ7() == 1 ? 1 : 2) & i) == 0) {
                break;
            }
            C8541OooO0OO.R7N8DF4OVS.getClass();
            long nanoTime = System.nanoTime() - t2.o0000OO0;
            long j = C8541OooO0OO.Wja3o2vx62;
            if (nanoTime < j) {
                return j - nanoTime;
            }
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, t2, (Object) null)) {
                    ref$ObjectRef.element = t2;
                    return -1;
                } else if (atomicReferenceFieldUpdater.get(this) != t2) {
                }
            }
        }
        return -2;
    }

    public final C8544OyIbF7L6XB R7N8DF4OVS() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = lastScheduledTask$volatile$FU;
            C8544OyIbF7L6XB oyIbF7L6XB = (C8544OyIbF7L6XB) atomicReferenceFieldUpdater.get(this);
            if (oyIbF7L6XB != null && oyIbF7L6XB.o0000OO.HISPj7KHQ7() == 1) {
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, oyIbF7L6XB, (Object) null)) {
                        return oyIbF7L6XB;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != oyIbF7L6XB) {
                    }
                }
            }
        }
        int i = consumerIndex$volatile$FU.get(this);
        int i2 = producerIndex$volatile$FU.get(this);
        while (i != i2 && blockingTasksInBuffer$volatile$FU.get(this) != 0) {
            i2--;
            C8544OyIbF7L6XB SJowARcXwM = SJowARcXwM(i2, true);
            if (SJowARcXwM != null) {
                return SJowARcXwM;
            }
        }
        return null;
    }

    public final C8544OyIbF7L6XB SJowARcXwM(int i, boolean z) {
        int i2 = i & 127;
        C8544OyIbF7L6XB oyIbF7L6XB = this.buffer.get(i2);
        if (oyIbF7L6XB != null) {
            boolean z2 = true;
            if (oyIbF7L6XB.o0000OO.HISPj7KHQ7() != 1) {
                z2 = false;
            }
            if (z2 == z) {
                AtomicReferenceArray<C8544OyIbF7L6XB> atomicReferenceArray = this.buffer;
                while (!atomicReferenceArray.compareAndSet(i2, oyIbF7L6XB, (Object) null)) {
                    if (atomicReferenceArray.get(i2) != oyIbF7L6XB) {
                    }
                }
                if (z) {
                    blockingTasksInBuffer$volatile$FU.decrementAndGet(this);
                }
                return oyIbF7L6XB;
            }
        }
        return null;
    }

    public final C8544OyIbF7L6XB Wja3o2vx62(C8544OyIbF7L6XB oyIbF7L6XB) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = producerIndex$volatile$FU;
        if (atomicIntegerFieldUpdater.get(this) - consumerIndex$volatile$FU.get(this) == 127) {
            return oyIbF7L6XB;
        }
        if (oyIbF7L6XB.o0000OO.HISPj7KHQ7() == 1) {
            blockingTasksInBuffer$volatile$FU.incrementAndGet(this);
        }
        int i = atomicIntegerFieldUpdater.get(this) & 127;
        while (this.buffer.get(i) != null) {
            Thread.yield();
        }
        this.buffer.lazySet(i, oyIbF7L6XB);
        producerIndex$volatile$FU.incrementAndGet(this);
        return null;
    }

    public final C8544OyIbF7L6XB cWbN6pumKk() {
        C8544OyIbF7L6XB andSet;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = consumerIndex$volatile$FU;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i - producerIndex$volatile$FU.get(this) == 0) {
                return null;
            }
            int i2 = i & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1) && (andSet = this.buffer.getAndSet(i2, (Object) null)) != null) {
                if (andSet.o0000OO.HISPj7KHQ7() == 1) {
                    blockingTasksInBuffer$volatile$FU.decrementAndGet(this);
                }
                return andSet;
            }
        }
    }

    public final int eyd3OXAZgV() {
        return lastScheduledTask$volatile$FU.get(this) != null ? (producerIndex$volatile$FU.get(this) - consumerIndex$volatile$FU.get(this)) + 1 : producerIndex$volatile$FU.get(this) - consumerIndex$volatile$FU.get(this);
    }
}
