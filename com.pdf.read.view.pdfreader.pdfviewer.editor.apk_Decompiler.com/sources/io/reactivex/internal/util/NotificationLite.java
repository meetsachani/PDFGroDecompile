package io.reactivex.internal.util;

import com.ironsource.d9;
import java.io.Serializable;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public enum NotificationLite {
    COMPLETE;

    public static final class DisposableNotification implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;
        final Wja3o2vx62 upstream;

        public DisposableNotification(Wja3o2vx62 wja3o2vx62) {
            this.upstream = wja3o2vx62;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.upstream + d9.i.e;
        }
    }

    public static final class ErrorNotification implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;
        final Throwable e;

        public ErrorNotification(Throwable th) {
            this.e = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof ErrorNotification) {
                return C7880Wja3o2vx62.HISPj7KHQ7(this.e, ((ErrorNotification) obj).e);
            }
            return false;
        }

        public int hashCode() {
            return this.e.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.e + d9.i.e;
        }
    }

    public static final class SubscriptionNotification implements Serializable {
        private static final long serialVersionUID = -1322257508628817540L;
        final DxDJysLV5r upstream;

        public SubscriptionNotification(DxDJysLV5r dxDJysLV5r) {
            this.upstream = dxDJysLV5r;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.upstream + d9.i.e;
        }
    }

    public static <T> boolean accept(Object obj, eyd3OXAZgV eyd3oxazgv) {
        if (obj == COMPLETE) {
            eyd3oxazgv.onComplete();
            return true;
        } else if (obj instanceof ErrorNotification) {
            eyd3oxazgv.onError(((ErrorNotification) obj).e);
            return true;
        } else {
            eyd3oxazgv.onNext(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, eyd3OXAZgV eyd3oxazgv) {
        if (obj == COMPLETE) {
            eyd3oxazgv.onComplete();
            return true;
        } else if (obj instanceof ErrorNotification) {
            eyd3oxazgv.onError(((ErrorNotification) obj).e);
            return true;
        } else if (obj instanceof SubscriptionNotification) {
            eyd3oxazgv.onSubscribe(((SubscriptionNotification) obj).upstream);
            return false;
        } else {
            eyd3oxazgv.onNext(obj);
            return false;
        }
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(Wja3o2vx62 wja3o2vx62) {
        return new DisposableNotification(wja3o2vx62);
    }

    public static Object error(Throwable th) {
        return new ErrorNotification(th);
    }

    public static Wja3o2vx62 getDisposable(Object obj) {
        return ((DisposableNotification) obj).upstream;
    }

    public static Throwable getError(Object obj) {
        return ((ErrorNotification) obj).e;
    }

    public static DxDJysLV5r getSubscription(Object obj) {
        return ((SubscriptionNotification) obj).upstream;
    }

    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof DisposableNotification;
    }

    public static boolean isError(Object obj) {
        return obj instanceof ErrorNotification;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof SubscriptionNotification;
    }

    public static <T> Object next(T t) {
        return t;
    }

    public static Object subscription(DxDJysLV5r dxDJysLV5r) {
        return new SubscriptionNotification(dxDJysLV5r);
    }

    public String toString() {
        return "NotificationLite.Complete";
    }

    public static <T> boolean accept(Object obj, C7781OooO oooO) {
        if (obj == COMPLETE) {
            oooO.onComplete();
            return true;
        } else if (obj instanceof ErrorNotification) {
            oooO.onError(((ErrorNotification) obj).e);
            return true;
        } else {
            oooO.onNext(obj);
            return false;
        }
    }

    public static <T> boolean acceptFull(Object obj, C7781OooO oooO) {
        if (obj == COMPLETE) {
            oooO.onComplete();
            return true;
        } else if (obj instanceof ErrorNotification) {
            oooO.onError(((ErrorNotification) obj).e);
            return true;
        } else if (obj instanceof DisposableNotification) {
            oooO.onSubscribe(((DisposableNotification) obj).upstream);
            return false;
        } else {
            oooO.onNext(obj);
            return false;
        }
    }
}
