package io.ktor.utils.io.jvm.javaio;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0O.BsUTWEAMAI;
import oOOO0O0O.oO0O.C7664HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import oOOO0O0O.oO0oOoO0.C8381Oooo0O0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.o0Oo0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class Wja3o2vx62 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater HISPj7KHQ7 = AtomicReferenceFieldUpdater.newUpdater(Wja3o2vx62.class, Object.class, "state");
    /* access modifiers changed from: private */
    @Nullable
    public final C8378Oooo000 disposable;
    /* access modifiers changed from: private */
    @NotNull
    public final C9872eyd3OXAZgV<Unit> end;
    private int length;
    private int offset;
    @Nullable
    private final C8395OoooOoO parent;
    @NotNull
    volatile /* synthetic */ int result = 0;
    @NotNull
    volatile /* synthetic */ Object state = this;

    public Wja3o2vx62(C8395OoooOoO ooooOoO) {
        this.parent = ooooOoO;
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(this);
        this.end = hISPj7KHQ7;
        this.disposable = ooooOoO != null ? ooooOoO.Oooo000(new BlockingAdapter$disposable$1(this)) : null;
        BlockingAdapter$block$1 blockingAdapter$block$1 = new BlockingAdapter$block$1(this, (C9872eyd3OXAZgV<? super BlockingAdapter$block$1>) null);
        C8259OooOO0O.OooO0OO(1, blockingAdapter$block$1);
        blockingAdapter$block$1.invoke(hISPj7KHQ7);
        if (this.state == this) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public static final CoroutineSingletons eyd3OXAZgV(Wja3o2vx62 wja3o2vx62, ContinuationImpl continuationImpl) {
        Object obj;
        C9872eyd3OXAZgV eyd3oxazgv;
        Object obj2 = null;
        while (true) {
            Object obj3 = wja3o2vx62.state;
            if (obj3 instanceof Thread) {
                eyd3oxazgv = C8275HISPj7KHQ7.Oooo0o0(continuationImpl);
                obj = obj3;
            } else if (C8255OooO0o0.OooO0o(obj3, wja3o2vx62)) {
                obj = obj2;
                eyd3oxazgv = C8275HISPj7KHQ7.Oooo0o0(continuationImpl);
            } else {
                throw new IllegalStateException("Already suspended or in finished state");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = HISPj7KHQ7;
            while (!atomicReferenceFieldUpdater.compareAndSet(wja3o2vx62, obj3, eyd3oxazgv)) {
                if (atomicReferenceFieldUpdater.get(wja3o2vx62) != obj3) {
                    obj2 = obj;
                }
            }
            if (obj != null) {
                BsUTWEAMAI.HISPj7KHQ7().Wja3o2vx62(obj);
            }
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    public final int BsUTWEAMAI() {
        return this.offset;
    }

    public final int DxDJysLV5r() {
        return this.length;
    }

    public final int OooO00o(Object obj) {
        Object obj2;
        C8255OooO0o0.OooOOO0(obj, "jobToken");
        Thread currentThread = Thread.currentThread();
        C9872eyd3OXAZgV eyd3oxazgv = null;
        while (true) {
            Object obj3 = this.state;
            if (obj3 instanceof C9872eyd3OXAZgV) {
                C8255OooO0o0.OooOO0O(obj3, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any>");
                eyd3oxazgv = obj3;
                obj2 = currentThread;
            } else if (obj3 instanceof Unit) {
                return this.result;
            } else {
                if (obj3 instanceof Throwable) {
                    throw ((Throwable) obj3);
                } else if (obj3 instanceof Thread) {
                    throw new IllegalStateException("There is already thread owning adapter");
                } else if (!C8255OooO0o0.OooO0o(obj3, this)) {
                    obj2 = new NoWhenBranchMatchedException();
                } else {
                    throw new IllegalStateException("Not yet started");
                }
            }
            C8255OooO0o0.OooOO0o(obj2, "when (value) {\n         …Exception()\n            }");
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = HISPj7KHQ7;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, obj2)) {
                    C8255OooO0o0.OooOO0(eyd3oxazgv);
                    eyd3oxazgv.resumeWith(Result.m4391constructorimpl(obj));
                    C8255OooO0o0.OooOO0o(currentThread, "thread");
                    if (this.state == currentThread) {
                        if (BsUTWEAMAI.HISPj7KHQ7() == C7664HISPj7KHQ7.eyd3OXAZgV) {
                            eyd3OXAZgV.HISPj7KHQ7().warn("Blocking network thread detected. \nIt can possible lead to a performance decline or even a deadlock.\nPlease make sure you're using blocking IO primitives like InputStream and OutputStream only in \nthe context of Dispatchers.IO:\n```\nwithContext(Dispatchers.IO) {\n    myInputStream.read()\n}\n```");
                        }
                        while (true) {
                            C8381Oooo0O0 HISPj7KHQ72 = o0Oo0oo.HISPj7KHQ7();
                            long o0OOO0o = HISPj7KHQ72 != null ? HISPj7KHQ72.o0OOO0o() : Long.MAX_VALUE;
                            if (this.state != currentThread) {
                                break;
                            } else if (o0OOO0o > 0) {
                                BsUTWEAMAI.HISPj7KHQ7().HISPj7KHQ7(o0OOO0o);
                            }
                        }
                    }
                    Object obj4 = this.state;
                    if (!(obj4 instanceof Throwable)) {
                        return this.result;
                    }
                    throw ((Throwable) obj4);
                } else if (atomicReferenceFieldUpdater.get(this) != obj3) {
                }
            }
        }
    }

    public final int OyIbF7L6XB(int i, int i2, byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "buffer");
        this.offset = i;
        this.length = i2;
        return OooO00o(bArr);
    }

    public final C8395OoooOoO R7N8DF4OVS() {
        return this.parent;
    }

    public final void SJowARcXwM() {
        C8378Oooo000 oooo000 = this.disposable;
        if (oooo000 != null) {
            oooo000.dispose();
        }
        this.end.resumeWith(Result.m4391constructorimpl(kotlin.Wja3o2vx62.HISPj7KHQ7(new CancellationException("Stream closed"))));
    }

    public abstract Object cWbN6pumKk(C9872eyd3OXAZgV eyd3oxazgv);
}
