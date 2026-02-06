package androidx.lifecycle;

import oOOO0O0O.OoooOO0.C0761HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Transformations$switchMap$2 implements Observer {
    final /* synthetic */ MediatorLiveData $result;
    final /* synthetic */ C0761HISPj7KHQ7 $switchMapFunction;
    private LiveData liveData;

    public Transformations$switchMap$2(C0761HISPj7KHQ7 hISPj7KHQ7, MediatorLiveData mediatorLiveData) {
        this.$switchMapFunction = hISPj7KHQ7;
        this.$result = mediatorLiveData;
    }

    public final LiveData getLiveData() {
        return this.liveData;
    }

    public void onChanged(Object obj) {
        LiveData liveData2 = (LiveData) this.$switchMapFunction.apply(obj);
        LiveData liveData3 = this.liveData;
        if (liveData3 != liveData2) {
            if (liveData3 != null) {
                MediatorLiveData mediatorLiveData = this.$result;
                C8255OooO0o0.OooOO0(liveData3);
                mediatorLiveData.removeSource(liveData3);
            }
            this.liveData = liveData2;
            if (liveData2 != null) {
                MediatorLiveData mediatorLiveData2 = this.$result;
                C8255OooO0o0.OooOO0(liveData2);
                mediatorLiveData2.addSource(liveData2, new Transformations$sam$androidx_lifecycle_Observer$0(new Transformations$switchMap$2$onChanged$1(this.$result)));
            }
        }
    }

    public final void setLiveData(LiveData liveData2) {
        this.liveData = liveData2;
    }
}
