package com.google.common.util.concurrent;

import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0Ooooo0.C5533OooOo0O;

enum FuturesGetChecked$GetCheckedTypeValidatorHolder$WeakSetValidator {
    INSTANCE;
    
    private static final Set<WeakReference<Class<? extends Exception>>> validClasses = null;

    static {
        validClasses = new CopyOnWriteArraySet();
    }

    public void validateClass(Class<? extends Exception> cls) {
        for (WeakReference<Class<? extends Exception>> weakReference : validClasses) {
            if (cls.equals(weakReference.get())) {
                return;
            }
        }
        int i = C5533OooOo0O.HISPj7KHQ7;
        boolean z = true;
        C5505OooOOO0.Oooo0o0(cls, "Futures.getChecked exception type (%s) must not be a RuntimeException", !RuntimeException.class.isAssignableFrom(cls));
        try {
            C5533OooOo0O.HISPj7KHQ7(cls, new Exception());
        } catch (Throwable unused) {
            z = false;
        }
        C5505OooOOO0.Oooo0o0(cls, "Futures.getChecked exception type (%s) must be an accessible class with an accessible constructor whose parameters (if any) must be of type String and/or Throwable", z);
        Set<WeakReference<Class<? extends Exception>>> set = validClasses;
        if (set.size() > 1000) {
            set.clear();
        }
        set.add(new WeakReference(cls));
    }
}
