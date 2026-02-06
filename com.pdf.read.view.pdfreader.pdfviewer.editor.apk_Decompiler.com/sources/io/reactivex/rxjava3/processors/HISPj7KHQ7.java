package io.reactivex.rxjava3.processors;

import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.oO0o0o0o.C8149eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public final class HISPj7KHQ7 extends C8149eyd3OXAZgV {
    public final C8140cWbN6pumKk o0000OO;
    public final AtomicReference o0000OOO;
    public final boolean o0000OOo = true;
    public Throwable o0000Oo;
    public volatile boolean o0000Oo0;
    public final AtomicReference o0000OoO = new AtomicReference();
    public final AtomicLong o0000o = new AtomicLong();
    public volatile boolean o0000o0;
    public final AtomicBoolean o0000o0O = new AtomicBoolean();
    public final BasicIntQueueSubscription o0000o0o = new UnicastProcessor$UnicastQueueSubscription(this);
    public boolean o0000oO0;

    public HISPj7KHQ7(int i, Runnable runnable) {
        this.o0000OO = new C8140cWbN6pumKk(i);
        this.o0000OOO = new AtomicReference(runnable);
    }

    public static HISPj7KHQ7 DxDJysLV5r(int i, Runnable runnable) {
        Objects.requireNonNull(runnable, "onTerminate");
        if (i > 0) {
            return new HISPj7KHQ7(i, runnable);
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "capacityHint > 0 required but it was "));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v0, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: oOOO0O0O.oOOOOOoo.eyd3OXAZgV} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void BsUTWEAMAI() {
        /*
            r18 = this;
            r6 = r18
            io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription r0 = r6.o0000o0o
            int r0 = r0.getAndIncrement()
            if (r0 == 0) goto L_0x000b
            return
        L_0x000b:
            java.util.concurrent.atomic.AtomicReference r0 = r6.o0000OoO
            java.lang.Object r0 = r0.get()
            oOOO0O0O.oOOOOOoo.eyd3OXAZgV r0 = (oOOO0O0O.oOOOOOoo.eyd3OXAZgV) r0
            r7 = 1
            r8 = r0
            r0 = r7
        L_0x0016:
            if (r8 == 0) goto L_0x00dc
            boolean r0 = r6.o0000oO0
            if (r0 == 0) goto L_0x0069
            oOOO0O0O.oO0o0o0.cWbN6pumKk r0 = r6.o0000OO
            boolean r1 = r6.o0000OOo
            r1 = r1 ^ r7
        L_0x0021:
            boolean r2 = r6.o0000o0
            r3 = 0
            if (r2 == 0) goto L_0x002d
            java.util.concurrent.atomic.AtomicReference r0 = r6.o0000OoO
            r0.lazySet(r3)
            goto L_0x00d9
        L_0x002d:
            boolean r2 = r6.o0000Oo0
            if (r1 == 0) goto L_0x0046
            if (r2 == 0) goto L_0x0046
            java.lang.Throwable r4 = r6.o0000Oo
            if (r4 == 0) goto L_0x0046
            r0.clear()
            java.util.concurrent.atomic.AtomicReference r0 = r6.o0000OoO
            r0.lazySet(r3)
            java.lang.Throwable r0 = r6.o0000Oo
            r8.onError(r0)
            goto L_0x00d9
        L_0x0046:
            r8.onNext(r3)
            if (r2 == 0) goto L_0x005e
            java.util.concurrent.atomic.AtomicReference r0 = r6.o0000OoO
            r0.lazySet(r3)
            java.lang.Throwable r0 = r6.o0000Oo
            if (r0 == 0) goto L_0x0059
            r8.onError(r0)
            goto L_0x00d9
        L_0x0059:
            r8.onComplete()
            goto L_0x00d9
        L_0x005e:
            io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription r2 = r6.o0000o0o
            int r3 = -r7
            int r7 = r2.addAndGet(r3)
            if (r7 != 0) goto L_0x0021
            goto L_0x00d9
        L_0x0069:
            oOOO0O0O.oO0o0o0.cWbN6pumKk r9 = r6.o0000OO
            boolean r0 = r6.o0000OOo
            r10 = r0 ^ 1
            r11 = r7
        L_0x0070:
            java.util.concurrent.atomic.AtomicLong r0 = r6.o0000o
            long r12 = r0.get()
            r4 = 0
        L_0x0078:
            int r16 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r16 == 0) goto L_0x00a6
            boolean r2 = r6.o0000Oo0
            java.lang.Object r3 = r9.poll()
            if (r3 != 0) goto L_0x0087
            r17 = r7
            goto L_0x008a
        L_0x0087:
            r0 = 0
            r17 = r0
        L_0x008a:
            r0 = r18
            r1 = r10
            r7 = r3
            r3 = r17
            r14 = r4
            r4 = r8
            r5 = r9
            boolean r0 = r0.eyd3OXAZgV(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x009a
            goto L_0x00d9
        L_0x009a:
            if (r17 == 0) goto L_0x009d
            goto L_0x00a7
        L_0x009d:
            r8.onNext(r7)
            r0 = 1
            long r4 = r14 + r0
            r7 = 1
            goto L_0x0078
        L_0x00a6:
            r14 = r4
        L_0x00a7:
            if (r16 != 0) goto L_0x00bb
            boolean r2 = r6.o0000Oo0
            boolean r3 = r9.isEmpty()
            r0 = r18
            r1 = r10
            r4 = r8
            r5 = r9
            boolean r0 = r0.eyd3OXAZgV(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x00bb
            goto L_0x00d9
        L_0x00bb:
            r0 = 0
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x00d0
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x00d0
            java.util.concurrent.atomic.AtomicLong r0 = r6.o0000o
            long r1 = -r14
            r0.addAndGet(r1)
        L_0x00d0:
            io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription r0 = r6.o0000o0o
            int r1 = -r11
            int r11 = r0.addAndGet(r1)
            if (r11 != 0) goto L_0x00da
        L_0x00d9:
            return
        L_0x00da:
            r7 = 1
            goto L_0x0070
        L_0x00dc:
            io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription r1 = r6.o0000o0o
            int r0 = -r0
            int r0 = r1.addAndGet(r0)
            if (r0 != 0) goto L_0x00e6
            return
        L_0x00e6:
            java.util.concurrent.atomic.AtomicReference r1 = r6.o0000OoO
            java.lang.Object r1 = r1.get()
            r8 = r1
            oOOO0O0O.oOOOOOoo.eyd3OXAZgV r8 = (oOOO0O0O.oOOOOOoo.eyd3OXAZgV) r8
            r7 = 1
            goto L_0x0016
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.processors.HISPj7KHQ7.BsUTWEAMAI():void");
    }

    public final void Wja3o2vx62(eyd3OXAZgV eyd3oxazgv) {
        if (this.o0000o0O.get() || !this.o0000o0O.compareAndSet(false, true)) {
            EmptySubscription.error(new IllegalStateException("This processor allows only a single Subscriber"), eyd3oxazgv);
            return;
        }
        eyd3oxazgv.onSubscribe(this.o0000o0o);
        this.o0000OoO.set(eyd3oxazgv);
        if (this.o0000o0) {
            this.o0000OoO.lazySet((Object) null);
        } else {
            BsUTWEAMAI();
        }
    }

    public final boolean eyd3OXAZgV(boolean z, boolean z2, boolean z3, eyd3OXAZgV eyd3oxazgv, C8140cWbN6pumKk cwbn6pumkk) {
        if (this.o0000o0) {
            cwbn6pumkk.clear();
            this.o0000OoO.lazySet((Object) null);
            return true;
        } else if (!z2) {
            return false;
        } else {
            if (z && this.o0000Oo != null) {
                cwbn6pumkk.clear();
                this.o0000OoO.lazySet((Object) null);
                eyd3oxazgv.onError(this.o0000Oo);
                return true;
            } else if (!z3) {
                return false;
            } else {
                Throwable th = this.o0000Oo;
                this.o0000OoO.lazySet((Object) null);
                if (th != null) {
                    eyd3oxazgv.onError(th);
                } else {
                    eyd3oxazgv.onComplete();
                }
                return true;
            }
        }
    }

    public final void onComplete() {
        if (!this.o0000Oo0 && !this.o0000o0) {
            this.o0000Oo0 = true;
            Runnable runnable = (Runnable) this.o0000OOO.getAndSet((Object) null);
            if (runnable != null) {
                runnable.run();
            }
            BsUTWEAMAI();
        }
    }

    public final void onError(Throwable th) {
        if (th != null) {
            Throwable th2 = io.reactivex.rxjava3.internal.util.HISPj7KHQ7.HISPj7KHQ7;
            if (this.o0000Oo0 || this.o0000o0) {
                C8252OooO0OO.OooOo00(th);
                return;
            }
            this.o0000Oo = th;
            this.o0000Oo0 = true;
            Runnable runnable = (Runnable) this.o0000OOO.getAndSet((Object) null);
            if (runnable != null) {
                runnable.run();
            }
            BsUTWEAMAI();
            return;
        }
        throw io.reactivex.rxjava3.internal.util.HISPj7KHQ7.Wja3o2vx62("onError called with a null Throwable.");
    }

    public final void onNext(Object obj) {
        if (obj != null) {
            Throwable th = io.reactivex.rxjava3.internal.util.HISPj7KHQ7.HISPj7KHQ7;
            if (!this.o0000Oo0 && !this.o0000o0) {
                this.o0000OO.offer(obj);
                BsUTWEAMAI();
                return;
            }
            return;
        }
        throw io.reactivex.rxjava3.internal.util.HISPj7KHQ7.Wja3o2vx62("onNext called with a null value.");
    }

    public final void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (this.o0000Oo0 || this.o0000o0) {
            dxDJysLV5r.cancel();
        } else {
            dxDJysLV5r.request(Long.MAX_VALUE);
        }
    }
}
