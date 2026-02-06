package io.reactivex.internal.util;

import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public enum EmptyComponent implements C7800SJowARcXwM, C7781OooO, C7783OooO0O0, C7796OooOOOo, C7801Wja3o2vx62, DxDJysLV5r, Wja3o2vx62 {
    INSTANCE;

    public static <T> C7781OooO asObserver() {
        return INSTANCE;
    }

    public static <T> eyd3OXAZgV asSubscriber() {
        return INSTANCE;
    }

    public void cancel() {
    }

    public void dispose() {
    }

    public boolean isDisposed() {
        return true;
    }

    public void onComplete() {
    }

    public void onError(Throwable th) {
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void onNext(Object obj) {
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        wja3o2vx62.dispose();
    }

    public void onSuccess(Object obj) {
    }

    public void request(long j) {
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        dxDJysLV5r.cancel();
    }
}
