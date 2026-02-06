package androidx.lifecycle;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;

public final class Transformations$distinctUntilChanged$1 extends Lambda implements Function1<X, Unit> {
    final /* synthetic */ Ref$BooleanRef $firstTime;
    final /* synthetic */ MediatorLiveData<X> $outputLiveData;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Transformations$distinctUntilChanged$1(MediatorLiveData<X> mediatorLiveData, Ref$BooleanRef ref$BooleanRef) {
        super(1);
        this.$outputLiveData = mediatorLiveData;
        this.$firstTime = ref$BooleanRef;
    }

    public final void invoke(X x) {
        X value = this.$outputLiveData.getValue();
        if (this.$firstTime.element || ((value == null && x != null) || (value != null && !value.equals(x)))) {
            this.$firstTime.element = false;
            this.$outputLiveData.setValue(x);
        }
    }
}
