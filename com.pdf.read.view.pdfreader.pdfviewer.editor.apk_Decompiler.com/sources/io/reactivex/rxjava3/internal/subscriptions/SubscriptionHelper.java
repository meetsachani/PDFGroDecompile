package io.reactivex.rxjava3.internal.subscriptions;

import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

public enum SubscriptionHelper implements DxDJysLV5r {
    CANCELLED;

    public static void deferredRequest(AtomicReference<DxDJysLV5r> atomicReference, AtomicLong atomicLong, long j) {
        DxDJysLV5r dxDJysLV5r = atomicReference.get();
        if (dxDJysLV5r != null) {
            dxDJysLV5r.request(j);
        } else if (validate(j)) {
            C3595DxDJysLV5r.OooO0OO(atomicLong, j);
            DxDJysLV5r dxDJysLV5r2 = atomicReference.get();
            if (dxDJysLV5r2 != null) {
                long andSet = atomicLong.getAndSet(0);
                if (andSet != 0) {
                    dxDJysLV5r2.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<DxDJysLV5r> atomicReference, AtomicLong atomicLong, DxDJysLV5r dxDJysLV5r) {
        if (!setOnce(atomicReference, dxDJysLV5r)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0);
        if (andSet == 0) {
            return true;
        }
        dxDJysLV5r.request(andSet);
        return true;
    }

    public static boolean replace(AtomicReference<DxDJysLV5r> atomicReference, DxDJysLV5r dxDJysLV5r) {
        while (true) {
            DxDJysLV5r dxDJysLV5r2 = atomicReference.get();
            if (dxDJysLV5r2 != CANCELLED) {
                while (true) {
                    if (atomicReference.compareAndSet(dxDJysLV5r2, dxDJysLV5r)) {
                        return true;
                    }
                    if (atomicReference.get() != dxDJysLV5r2) {
                    }
                }
            } else if (dxDJysLV5r == null) {
                return false;
            } else {
                dxDJysLV5r.cancel();
                return false;
            }
        }
    }

    public static void reportMoreProduced(long j) {
        C8252OooO0OO.OooOo00(new ProtocolViolationException(OooOOO0.BsUTWEAMAI(j, "More produced than requested: ")));
    }

    public static void reportSubscriptionSet() {
        C8252OooO0OO.OooOo00(new ProtocolViolationException("Subscription already set!"));
    }

    public static boolean set(AtomicReference<DxDJysLV5r> atomicReference, DxDJysLV5r dxDJysLV5r) {
        while (true) {
            DxDJysLV5r dxDJysLV5r2 = atomicReference.get();
            if (dxDJysLV5r2 != CANCELLED) {
                while (true) {
                    if (atomicReference.compareAndSet(dxDJysLV5r2, dxDJysLV5r)) {
                        if (dxDJysLV5r2 == null) {
                            return true;
                        }
                        dxDJysLV5r2.cancel();
                        return true;
                    } else if (atomicReference.get() != dxDJysLV5r2) {
                    }
                }
            } else if (dxDJysLV5r == null) {
                return false;
            } else {
                dxDJysLV5r.cancel();
                return false;
            }
        }
    }

    public static boolean setOnce(AtomicReference<DxDJysLV5r> atomicReference, DxDJysLV5r dxDJysLV5r) {
        Objects.requireNonNull(dxDJysLV5r, "s is null");
        while (!atomicReference.compareAndSet((Object) null, dxDJysLV5r)) {
            if (atomicReference.get() != null) {
                dxDJysLV5r.cancel();
                if (atomicReference.get() == CANCELLED) {
                    return false;
                }
                reportSubscriptionSet();
                return false;
            }
        }
        return true;
    }

    public static boolean validate(DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2) {
        if (dxDJysLV5r2 == null) {
            C8252OooO0OO.OooOo00(new NullPointerException("next is null"));
            return false;
        } else if (dxDJysLV5r == null) {
            return true;
        } else {
            dxDJysLV5r2.cancel();
            reportSubscriptionSet();
            return false;
        }
    }

    public void cancel() {
    }

    public void request(long j) {
    }

    public static boolean cancel(AtomicReference<DxDJysLV5r> atomicReference) {
        DxDJysLV5r andSet;
        DxDJysLV5r dxDJysLV5r = atomicReference.get();
        SubscriptionHelper subscriptionHelper = CANCELLED;
        if (dxDJysLV5r == subscriptionHelper || (andSet = atomicReference.getAndSet(subscriptionHelper)) == subscriptionHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static boolean validate(long j) {
        if (j > 0) {
            return true;
        }
        C8252OooO0OO.OooOo00(new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "n > 0 required but it was ")));
        return false;
    }

    public static boolean setOnce(AtomicReference<DxDJysLV5r> atomicReference, DxDJysLV5r dxDJysLV5r, long j) {
        if (!setOnce(atomicReference, dxDJysLV5r)) {
            return false;
        }
        dxDJysLV5r.request(j);
        return true;
    }
}
