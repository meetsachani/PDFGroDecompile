package oOOO0O0O.oO0Oo0O;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo0o.C7917OooO0o;

/* renamed from: oOOO0O0O.oO0Oo0O.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C7904R7N8DF4OVS implements C7801Wja3o2vx62, Wja3o2vx62, C7783OooO0O0 {
    public Wja3o2vx62 o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final Object o0000OOO;
    public final Object o0000OOo;

    public /* synthetic */ C7904R7N8DF4OVS(C7783OooO0O0 oooO0O0, Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = oooO0O0;
        this.o0000OOo = obj;
    }

    public void HISPj7KHQ7() {
        try {
            ((C7917OooO0o) this.o0000OOo).getClass();
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            DxDJysLV5r.OooOOo(th);
        }
    }

    public void Wja3o2vx62(Throwable th) {
        try {
            ((C7917OooO0o) this.o0000OOo).o0000OOO.accept(th);
        } catch (Throwable th2) {
            DxDJysLV5r.OooOoo0(th2);
            th = new CompositeException(th, th2);
        }
        this.o0000OO = DisposableHelper.DISPOSED;
        ((C7783OooO0O0) this.o0000OOO).onError(th);
        HISPj7KHQ7();
    }

    public final void dispose() {
        switch (this.o0000OO0) {
            case 0:
                try {
                    ((C7906cWbN6pumKk) this.o0000OOo).o0000OoO.run();
                } catch (Throwable th) {
                    DxDJysLV5r.OooOoo0(th);
                    DxDJysLV5r.OooOOo(th);
                }
                this.o0000OO.dispose();
                return;
            case 1:
                Wja3o2vx62 wja3o2vx62 = this.o0000OO;
                this.o0000OO = DisposableHelper.DISPOSED;
                wja3o2vx62.dispose();
                return;
            default:
                try {
                    ((C7917OooO0o) this.o0000OOo).getClass();
                } catch (Throwable th2) {
                    DxDJysLV5r.OooOoo0(th2);
                    DxDJysLV5r.OooOOo(th2);
                }
                this.o0000OO.dispose();
                this.o0000OO = DisposableHelper.DISPOSED;
                return;
        }
    }

    public final boolean isDisposed() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.isDisposed();
            case 1:
                return this.o0000OO.isDisposed();
            default:
                return this.o0000OO.isDisposed();
        }
    }

    public final void onComplete() {
        switch (this.o0000OO0) {
            case 0:
                C7801Wja3o2vx62 wja3o2vx62 = (C7801Wja3o2vx62) this.o0000OOO;
                C7906cWbN6pumKk cwbn6pumkk = (C7906cWbN6pumKk) this.o0000OOo;
                if (this.o0000OO != DisposableHelper.DISPOSED) {
                    try {
                        cwbn6pumkk.o0000OOo.run();
                        cwbn6pumkk.o0000Oo0.run();
                        wja3o2vx62.onComplete();
                        try {
                            cwbn6pumkk.o0000Oo.run();
                            return;
                        } catch (Throwable th) {
                            DxDJysLV5r.OooOoo0(th);
                            DxDJysLV5r.OooOOo(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        DxDJysLV5r.OooOoo0(th2);
                        wja3o2vx62.onError(th2);
                        return;
                    }
                } else {
                    return;
                }
            case 1:
                ((C7783OooO0O0) this.o0000OOO).onComplete();
                return;
            default:
                Wja3o2vx62 wja3o2vx622 = this.o0000OO;
                DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
                if (wja3o2vx622 != disposableHelper) {
                    try {
                        ((C7917OooO0o) this.o0000OOo).getClass();
                        this.o0000OO = disposableHelper;
                        ((C7783OooO0O0) this.o0000OOO).onComplete();
                        HISPj7KHQ7();
                        return;
                    } catch (Throwable th3) {
                        DxDJysLV5r.OooOoo0(th3);
                        Wja3o2vx62(th3);
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    public final void onError(Throwable th) {
        switch (this.o0000OO0) {
            case 0:
                C7906cWbN6pumKk cwbn6pumkk = (C7906cWbN6pumKk) this.o0000OOo;
                if (this.o0000OO == DisposableHelper.DISPOSED) {
                    DxDJysLV5r.OooOOo(th);
                    return;
                }
                try {
                    cwbn6pumkk.o0000OOO.accept(th);
                    cwbn6pumkk.o0000Oo0.run();
                } catch (Throwable th2) {
                    DxDJysLV5r.OooOoo0(th2);
                    th = new CompositeException(th, th2);
                }
                ((C7801Wja3o2vx62) this.o0000OOO).onError(th);
                try {
                    cwbn6pumkk.o0000Oo.run();
                    return;
                } catch (Throwable th3) {
                    DxDJysLV5r.OooOoo0(th3);
                    DxDJysLV5r.OooOOo(th3);
                    return;
                }
            case 1:
                ((C7783OooO0O0) this.o0000OOO).onError(th);
                return;
            default:
                if (this.o0000OO == DisposableHelper.DISPOSED) {
                    DxDJysLV5r.OooOOo(th);
                    return;
                } else {
                    Wja3o2vx62(th);
                    return;
                }
        }
    }

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        switch (this.o0000OO0) {
            case 0:
                C7801Wja3o2vx62 wja3o2vx622 = (C7801Wja3o2vx62) this.o0000OOO;
                try {
                    ((C7906cWbN6pumKk) this.o0000OOo).o0000OO.accept(wja3o2vx62);
                    if (DisposableHelper.validate(this.o0000OO, wja3o2vx62)) {
                        this.o0000OO = wja3o2vx62;
                        wja3o2vx622.onSubscribe(this);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    DxDJysLV5r.OooOoo0(th);
                    wja3o2vx62.dispose();
                    this.o0000OO = DisposableHelper.DISPOSED;
                    EmptyDisposable.error(th, wja3o2vx622);
                    return;
                }
            case 1:
                if (DisposableHelper.validate(this.o0000OO, wja3o2vx62)) {
                    this.o0000OO = wja3o2vx62;
                    ((C7783OooO0O0) this.o0000OOO).onSubscribe(this);
                    return;
                }
                return;
            default:
                C7783OooO0O0 oooO0O0 = (C7783OooO0O0) this.o0000OOO;
                if (DisposableHelper.validate(this.o0000OO, wja3o2vx62)) {
                    try {
                        ((C7917OooO0o) this.o0000OOo).getClass();
                        this.o0000OO = wja3o2vx62;
                        oooO0O0.onSubscribe(this);
                        return;
                    } catch (Throwable th2) {
                        DxDJysLV5r.OooOoo0(th2);
                        wja3o2vx62.dispose();
                        this.o0000OO = DisposableHelper.DISPOSED;
                        EmptyDisposable.error(th2, oooO0O0);
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    public void onSuccess(Object obj) {
        switch (this.o0000OO0) {
            case 1:
                C7783OooO0O0 oooO0O0 = (C7783OooO0O0) this.o0000OOO;
                try {
                    Object apply = ((C7867SJowARcXwM) this.o0000OOo).apply(obj);
                    C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null item");
                    oooO0O0.onSuccess(apply);
                    return;
                } catch (Throwable th) {
                    DxDJysLV5r.OooOoo0(th);
                    oooO0O0.onError(th);
                    return;
                }
            default:
                Wja3o2vx62 wja3o2vx62 = this.o0000OO;
                DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
                if (wja3o2vx62 != disposableHelper) {
                    try {
                        ((C7917OooO0o) this.o0000OOo).o0000OO.accept(obj);
                        this.o0000OO = disposableHelper;
                        ((C7783OooO0O0) this.o0000OOO).onSuccess(obj);
                        HISPj7KHQ7();
                        return;
                    } catch (Throwable th2) {
                        DxDJysLV5r.OooOoo0(th2);
                        Wja3o2vx62(th2);
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    public C7904R7N8DF4OVS(C7906cWbN6pumKk cwbn6pumkk, C7801Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0 = 0;
        this.o0000OOo = cwbn6pumkk;
        this.o0000OOO = wja3o2vx62;
    }
}
