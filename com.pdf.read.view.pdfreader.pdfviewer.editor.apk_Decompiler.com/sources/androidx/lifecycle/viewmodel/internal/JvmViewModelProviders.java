package androidx.lifecycle.viewmodel.internal;

import androidx.lifecycle.ViewModel;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class JvmViewModelProviders {
    public static final JvmViewModelProviders INSTANCE = new JvmViewModelProviders();

    private JvmViewModelProviders() {
    }

    public final <T extends ViewModel> T createViewModel(Class<T> cls) {
        C8255OooO0o0.OooOOO0(cls, "modelClass");
        try {
            T newInstance = cls.getDeclaredConstructor((Class[]) null).newInstance((Object[]) null);
            C8255OooO0o0.OooOO0o(newInstance, "{\n            modelClass…).newInstance()\n        }");
            return (ViewModel) newInstance;
        } catch (NoSuchMethodException e) {
            throw new RuntimeException("Cannot create an instance of " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        }
    }
}
