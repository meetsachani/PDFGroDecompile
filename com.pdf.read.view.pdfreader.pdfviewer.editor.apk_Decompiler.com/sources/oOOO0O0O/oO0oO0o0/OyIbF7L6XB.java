package oOOO0O0O.oO0Oo0o0;

import io.reactivex.exceptions.CompositeException;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOo0.C7864HISPj7KHQ7;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;
import oOOO0O0O.oO0Ooo.C7985Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public final class OyIbF7L6XB extends C7985Wja3o2vx62 {
    public final C7869cWbN6pumKk o0000Oo;
    public final C7869cWbN6pumKk o0000OoO;
    public final C7864HISPj7KHQ7 o0000o0;
    public final C7864HISPj7KHQ7 o0000o0O;

    public OyIbF7L6XB(eyd3OXAZgV eyd3oxazgv, C7869cWbN6pumKk cwbn6pumkk, C7869cWbN6pumKk cwbn6pumkk2, C7864HISPj7KHQ7 hISPj7KHQ7, C7864HISPj7KHQ7 hISPj7KHQ72) {
        super(eyd3oxazgv);
        this.o0000Oo = cwbn6pumkk;
        this.o0000OoO = cwbn6pumkk2;
        this.o0000o0 = hISPj7KHQ7;
        this.o0000o0O = hISPj7KHQ72;
    }

    public final void onComplete() {
        if (!this.o0000OOo) {
            try {
                this.o0000o0.run();
                this.o0000OOo = true;
                this.o0000OO0.onComplete();
                try {
                    this.o0000o0O.run();
                } catch (Throwable th) {
                    DxDJysLV5r.OooOoo0(th);
                    DxDJysLV5r.OooOOo(th);
                }
            } catch (Throwable th2) {
                DxDJysLV5r.OooOoo0(th2);
                this.o0000OO.cancel();
                onError(th2);
            }
        }
    }

    public final void onError(Throwable th) {
        eyd3OXAZgV eyd3oxazgv = this.o0000OO0;
        if (this.o0000OOo) {
            DxDJysLV5r.OooOOo(th);
            return;
        }
        this.o0000OOo = true;
        try {
            this.o0000OoO.accept(th);
            eyd3oxazgv.onError(th);
        } catch (Throwable th2) {
            DxDJysLV5r.OooOoo0(th2);
            eyd3oxazgv.onError(new CompositeException(th, th2));
        }
        try {
            this.o0000o0O.run();
        } catch (Throwable th3) {
            DxDJysLV5r.OooOoo0(th3);
            DxDJysLV5r.OooOOo(th3);
        }
    }

    public final void onNext(Object obj) {
        if (!this.o0000OOo) {
            int i = this.o0000Oo0;
            eyd3OXAZgV eyd3oxazgv = this.o0000OO0;
            if (i != 0) {
                eyd3oxazgv.onNext((Object) null);
                return;
            }
            try {
                this.o0000Oo.accept(obj);
                eyd3oxazgv.onNext(obj);
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                this.o0000OO.cancel();
                onError(th);
            }
        }
    }

    public final Object poll() {
        C7869cWbN6pumKk cwbn6pumkk = this.o0000OoO;
        try {
            Object poll = this.o0000OOO.poll();
            C7864HISPj7KHQ7 hISPj7KHQ7 = this.o0000o0O;
            if (poll != null) {
                try {
                    this.o0000Oo.accept(poll);
                    hISPj7KHQ7.run();
                } catch (Throwable th) {
                    throw new CompositeException(th, th);
                }
            } else if (this.o0000Oo0 == 1) {
                this.o0000o0.run();
                hISPj7KHQ7.run();
            }
            return poll;
        } catch (Throwable th2) {
            throw new CompositeException(th, th2);
        }
    }
}
