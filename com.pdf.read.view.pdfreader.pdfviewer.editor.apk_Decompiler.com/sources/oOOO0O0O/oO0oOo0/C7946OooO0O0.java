package oOOO0O0O.oO0OoO0;

import com.google.firebase.inappmessaging.internal.RateLimitProto;
import io.reactivex.internal.operators.observable.ObservableScalarXMap$ScalarDisposable;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7786OooO0o;
import oOOO0O0O.oO0Oo00.C7894BsUTWEAMAI;

/* renamed from: oOOO0O0O.oO0OoO0.OooO0O0  reason: case insensitive filesystem */
public final class C7946OooO0O0 extends C7786OooO0o implements C7894BsUTWEAMAI {
    private final Object value;

    public C7946OooO0O0(RateLimitProto.Counter counter) {
        this.value = counter;
    }

    public final void HISPj7KHQ7(C7781OooO oooO) {
        ObservableScalarXMap$ScalarDisposable observableScalarXMap$ScalarDisposable = new ObservableScalarXMap$ScalarDisposable(oooO, this.value);
        oooO.onSubscribe(observableScalarXMap$ScalarDisposable);
        observableScalarXMap$ScalarDisposable.run();
    }

    public final Object call() {
        return this.value;
    }
}
