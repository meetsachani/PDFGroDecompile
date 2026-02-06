package androidx.lifecycle;

import androidx.lifecycle.ViewModel;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0oo.C9235Wja3o2vx62;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import org.koin.core.scope.HISPj7KHQ7;

@C8197BsUTWEAMAI
public final class StateViewModelFactory<T extends ViewModel> extends AbstractSavedStateViewModelFactory {
    private final C9235Wja3o2vx62 parameters;
    private final HISPj7KHQ7 scope;

    public StateViewModelFactory(HISPj7KHQ7 hISPj7KHQ7, C9235Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "scope");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "parameters");
        throw null;
    }

    private final Function0<C9245HISPj7KHQ7> addHandle(SavedStateHandle savedStateHandle) {
        throw null;
    }

    public <T extends ViewModel> T create(String str, Class<T> cls, SavedStateHandle savedStateHandle) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(cls, "modelClass");
        C8255OooO0o0.OooOOO0(savedStateHandle, "handle");
        addHandle(savedStateHandle);
        throw null;
    }

    public final C9235Wja3o2vx62 getParameters() {
        return null;
    }

    public final HISPj7KHQ7 getScope() {
        return this.scope;
    }
}
