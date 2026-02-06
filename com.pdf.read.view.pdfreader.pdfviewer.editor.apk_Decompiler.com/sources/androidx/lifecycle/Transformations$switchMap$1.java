package androidx.lifecycle;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Transformations$switchMap$1 extends Lambda implements Function1<X, Unit> {
    final /* synthetic */ Ref$ObjectRef<LiveData<Y>> $liveData;
    final /* synthetic */ MediatorLiveData<Y> $result;
    final /* synthetic */ Function1<X, LiveData<Y>> $transform;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Transformations$switchMap$1(Function1<X, LiveData<Y>> function1, Ref$ObjectRef<LiveData<Y>> ref$ObjectRef, MediatorLiveData<Y> mediatorLiveData) {
        super(1);
        this.$transform = function1;
        this.$liveData = ref$ObjectRef;
        this.$result = mediatorLiveData;
    }

    public final void invoke(X x) {
        T t = (LiveData) this.$transform.invoke(x);
        T t2 = this.$liveData.element;
        if (t2 != t) {
            if (t2 != null) {
                MediatorLiveData<Y> mediatorLiveData = this.$result;
                C8255OooO0o0.OooOO0(t2);
                mediatorLiveData.removeSource((LiveData) t2);
            }
            this.$liveData.element = t;
            if (t != null) {
                MediatorLiveData<Y> mediatorLiveData2 = this.$result;
                C8255OooO0o0.OooOO0(t);
                final MediatorLiveData<Y> mediatorLiveData3 = this.$result;
                mediatorLiveData2.addSource(t, new Transformations$sam$androidx_lifecycle_Observer$0(new Function1<Y, Unit>() {
                    public final void invoke(Y y) {
                        mediatorLiveData3.setValue(y);
                    }
                }));
            }
        }
    }
}
