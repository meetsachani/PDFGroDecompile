package oOOO0O0O.oO0OoO;

import io.reactivex.exceptions.CompositeException;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;

/* renamed from: oOOO0O0O.oO0OoO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7941Wja3o2vx62 implements C7796OooOOOo {
    private final C7796OooOOOo downstream;
    public final /* synthetic */ eyd3OXAZgV o0000OO0;

    public C7941Wja3o2vx62(eyd3OXAZgV eyd3oxazgv, C7796OooOOOo oooOOOo) {
        this.o0000OO0 = eyd3oxazgv;
        this.downstream = oooOOOo;
    }

    public final void onError(Throwable th) {
        try {
            ((C7869cWbN6pumKk) this.o0000OO0.o0000OOO).accept(th);
        } catch (Throwable th2) {
            DxDJysLV5r.OooOoo0(th2);
            th = new CompositeException(th, th2);
        }
        this.downstream.onError(th);
    }

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        this.downstream.onSubscribe(wja3o2vx62);
    }

    public final void onSuccess(Object obj) {
        this.downstream.onSuccess(obj);
    }
}
