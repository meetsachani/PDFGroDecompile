package com.google.common.collect;

import oOOO0O0O.OoooOoo.C0810OooO0o;

class Ordering$IncomparableValueException extends ClassCastException {
    private static final long serialVersionUID = 0;
    final Object value;

    public Ordering$IncomparableValueException(Object obj) {
        super(C0810OooO0o.OooO0O0(obj, "Cannot compare value: "));
        this.value = obj;
    }
}
