package androidx.lifecycle;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOO0.C0761HISPj7KHQ7;

public final class Transformations$map$2 extends Lambda implements Function1 {
    final /* synthetic */ C0761HISPj7KHQ7 $mapFunction;
    final /* synthetic */ MediatorLiveData $result;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Transformations$map$2(MediatorLiveData mediatorLiveData, C0761HISPj7KHQ7 hISPj7KHQ7) {
        super(1);
        this.$result = mediatorLiveData;
        this.$mapFunction = hISPj7KHQ7;
    }

    public final void invoke(Object obj) {
        this.$result.setValue(this.$mapFunction.apply(obj));
    }
}
