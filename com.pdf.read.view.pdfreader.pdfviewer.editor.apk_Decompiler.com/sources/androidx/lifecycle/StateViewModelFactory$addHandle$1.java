package androidx.lifecycle;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;

public final class StateViewModelFactory$addHandle$1 extends Lambda implements Function0<C9245HISPj7KHQ7> {
    final /* synthetic */ C9245HISPj7KHQ7 $definitionParameters;
    final /* synthetic */ SavedStateHandle $handle;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public StateViewModelFactory$addHandle$1(C9245HISPj7KHQ7 hISPj7KHQ7, SavedStateHandle savedStateHandle) {
        super(0);
        this.$definitionParameters = hISPj7KHQ7;
        this.$handle = savedStateHandle;
    }

    public final C9245HISPj7KHQ7 invoke() {
        C9245HISPj7KHQ7 hISPj7KHQ7 = this.$definitionParameters;
        hISPj7KHQ7.HISPj7KHQ7(this.$handle);
        return hISPj7KHQ7;
    }
}
