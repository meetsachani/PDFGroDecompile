package androidx.lifecycle;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class LiveDataKt {
    @C8197BsUTWEAMAI
    public static final <T> Observer<T> observe(LiveData<T> liveData, LifecycleOwner lifecycleOwner, Function1<? super T, Unit> function1) {
        C8255OooO0o0.OooOOO0(liveData, "<this>");
        C8255OooO0o0.OooOOO0(lifecycleOwner, "owner");
        C8255OooO0o0.OooOOO0(function1, "onChanged");
        LiveDataKt$observe$wrappedObserver$1 liveDataKt$observe$wrappedObserver$1 = new LiveDataKt$observe$wrappedObserver$1(function1);
        liveData.observe(lifecycleOwner, liveDataKt$observe$wrappedObserver$1);
        return liveDataKt$observe$wrappedObserver$1;
    }
}
