package androidx.lifecycle;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.OoooOO0.C0761HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Transformations {
    public static final <X> LiveData<X> distinctUntilChanged(LiveData<X> liveData) {
        MediatorLiveData mediatorLiveData;
        C8255OooO0o0.OooOOO0(liveData, "<this>");
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        if (liveData.isInitialized()) {
            ref$BooleanRef.element = false;
            mediatorLiveData = new MediatorLiveData(liveData.getValue());
        } else {
            mediatorLiveData = new MediatorLiveData();
        }
        mediatorLiveData.addSource(liveData, new Transformations$sam$androidx_lifecycle_Observer$0(new Transformations$distinctUntilChanged$1(mediatorLiveData, ref$BooleanRef)));
        return mediatorLiveData;
    }

    public static final <X, Y> LiveData<Y> map(LiveData<X> liveData, Function1<X, Y> function1) {
        MediatorLiveData mediatorLiveData;
        C8255OooO0o0.OooOOO0(liveData, "<this>");
        C8255OooO0o0.OooOOO0(function1, "transform");
        if (liveData.isInitialized()) {
            mediatorLiveData = new MediatorLiveData(function1.invoke(liveData.getValue()));
        } else {
            mediatorLiveData = new MediatorLiveData();
        }
        mediatorLiveData.addSource(liveData, new Transformations$sam$androidx_lifecycle_Observer$0(new Transformations$map$1(mediatorLiveData, function1)));
        return mediatorLiveData;
    }

    public static final <X, Y> LiveData<Y> switchMap(LiveData<X> liveData, Function1<X, LiveData<Y>> function1) {
        MediatorLiveData mediatorLiveData;
        C8255OooO0o0.OooOOO0(liveData, "<this>");
        C8255OooO0o0.OooOOO0(function1, "transform");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (liveData.isInitialized()) {
            LiveData invoke = function1.invoke(liveData.getValue());
            if (invoke == null || !invoke.isInitialized()) {
                mediatorLiveData = new MediatorLiveData();
            } else {
                mediatorLiveData = new MediatorLiveData(invoke.getValue());
            }
        } else {
            mediatorLiveData = new MediatorLiveData();
        }
        mediatorLiveData.addSource(liveData, new Transformations$sam$androidx_lifecycle_Observer$0(new Transformations$switchMap$1(function1, ref$ObjectRef, mediatorLiveData)));
        return mediatorLiveData;
    }

    @C8197BsUTWEAMAI
    public static final /* synthetic */ LiveData map(LiveData liveData, C0761HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(liveData, "<this>");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "mapFunction");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveData, new Transformations$sam$androidx_lifecycle_Observer$0(new Transformations$map$2(mediatorLiveData, hISPj7KHQ7)));
        return mediatorLiveData;
    }

    @C8197BsUTWEAMAI
    public static final /* synthetic */ LiveData switchMap(LiveData liveData, C0761HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(liveData, "<this>");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "switchMapFunction");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveData, new Transformations$switchMap$2(hISPj7KHQ7, mediatorLiveData));
        return mediatorLiveData;
    }
}
