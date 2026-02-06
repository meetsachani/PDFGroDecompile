package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

public abstract class PropertyReference0 extends PropertyReference implements KProperty0 {
    public PropertyReference0() {
    }

    public KCallable computeReflected() {
        C8256OooO0oO.SJowARcXwM(this);
        return this;
    }

    public Object getDelegate() {
        return ((KProperty0) getReflected()).getDelegate();
    }

    public Object invoke() {
        return get();
    }

    public PropertyReference0(Object obj) {
        super(obj);
    }

    public KProperty0.Getter getGetter() {
        return ((KProperty0) getReflected()).getGetter();
    }

    public PropertyReference0(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
