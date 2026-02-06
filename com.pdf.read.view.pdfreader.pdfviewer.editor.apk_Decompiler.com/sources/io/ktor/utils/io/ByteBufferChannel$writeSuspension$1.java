package io.ktor.utils.io;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0oo0.C7731HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooo0o.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

final class ByteBufferChannel$writeSuspension$1 extends Lambda implements Function1<C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ByteBufferChannel$writeSuspension$1(HISPj7KHQ7 hISPj7KHQ7) {
        super(1);
        this.this$0 = hISPj7KHQ7;
    }

    @NotNull
    public final Object invoke(@NotNull C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "ucont");
        int OooOoO = this.this$0.writeSuspensionSize;
        loop0:
        while (true) {
            eyd3OXAZgV OooOo = HISPj7KHQ7.OooOo(this.this$0);
            if (OooOo != null) {
                C7731HISPj7KHQ7.HISPj7KHQ7(OooOo.eyd3OXAZgV());
                throw null;
            } else if (!this.this$0.o0000OO(OooOoO)) {
                eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
                break;
            } else {
                HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
                C9872eyd3OXAZgV Oooo0o0 = C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv);
                HISPj7KHQ7 hISPj7KHQ72 = this.this$0;
                while (((C9872eyd3OXAZgV) hISPj7KHQ7._writeOp) == null) {
                    if (hISPj7KHQ72.o0000OO(OooOoO)) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = HISPj7KHQ7.Wja3o2vx62;
                        while (true) {
                            if (atomicReferenceFieldUpdater.compareAndSet(hISPj7KHQ7, (Object) null, Oooo0o0)) {
                                if (hISPj7KHQ72.o0000OO(OooOoO)) {
                                    break;
                                }
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = HISPj7KHQ7.Wja3o2vx62;
                                while (!atomicReferenceFieldUpdater2.compareAndSet(hISPj7KHQ7, Oooo0o0, (Object) null)) {
                                    if (atomicReferenceFieldUpdater2.get(hISPj7KHQ7) != Oooo0o0) {
                                        break loop0;
                                    }
                                }
                                continue;
                            } else if (atomicReferenceFieldUpdater.get(hISPj7KHQ7) != null) {
                            }
                        }
                    }
                }
                throw new IllegalStateException("Operation is already in progress".toString());
            }
        }
        this.this$0.Oooo0oO(OooOoO);
        if (this.this$0.o0OOO0o()) {
            this.this$0.o00oO0o();
        }
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }
}
