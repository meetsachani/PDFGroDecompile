package io.reactivex.rxjava3.internal.util;

import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public enum EmptyComponent implements R7N8DF4OVS, C8081OooO0Oo, cWbN6pumKk, C8083OooO0oO, C8080HISPj7KHQ7, DxDJysLV5r, C9997Wja3o2vx62 {
    INSTANCE;

    public static <T> C8081OooO0Oo asObserver() {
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
        C8252OooO0OO.OooOo00(th);
    }

    public void onNext(Object obj) {
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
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
