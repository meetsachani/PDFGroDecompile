package androidx.lifecycle;

import com.ironsource.e4;
import java.time.Duration;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import oOOO0O0O.OoooO0O.C0759Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class FlowLiveDataConversions {
    public static final <T> C8507R7N8DF4OVS asFlow(LiveData<T> liveData) {
        C8255OooO0o0.OooOOO0(liveData, "<this>");
        return BsUTWEAMAI.DxDJysLV5r(BsUTWEAMAI.BsUTWEAMAI(new FlowLiveDataConversions$asFlow$1(liveData, (C9872eyd3OXAZgV<? super FlowLiveDataConversions$asFlow$1>) null)), -1);
    }

    public static final <T> LiveData<T> asLiveData(C8507R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "<this>");
        return asLiveData$default(r7n8df4ovs, (C9869SJowARcXwM) null, 0, 3, (Object) null);
    }

    public static /* synthetic */ LiveData asLiveData$default(C8507R7N8DF4OVS r7n8df4ovs, C9869SJowARcXwM sJowARcXwM, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            sJowARcXwM = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            j = 5000;
        }
        return asLiveData(r7n8df4ovs, sJowARcXwM, j);
    }

    public static final <T> LiveData<T> asLiveData(C8507R7N8DF4OVS r7n8df4ovs, C9869SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "<this>");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "context");
        return asLiveData$default(r7n8df4ovs, sJowARcXwM, 0, 2, (Object) null);
    }

    public static final <T> LiveData<T> asLiveData(C8507R7N8DF4OVS r7n8df4ovs, C9869SJowARcXwM sJowARcXwM, long j) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "<this>");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "context");
        LiveData<T> liveData = CoroutineLiveDataKt.liveData(sJowARcXwM, j, new FlowLiveDataConversions$asLiveData$1(r7n8df4ovs, (C9872eyd3OXAZgV<? super FlowLiveDataConversions$asLiveData$1>) null));
        if (r7n8df4ovs instanceof C8501OooooOo) {
            if (C0759Wja3o2vx62.BsUTWEAMAI().Wja3o2vx62()) {
                liveData.setValue(((C8501OooooOo) r7n8df4ovs).getValue());
            } else {
                liveData.postValue(((C8501OooooOo) r7n8df4ovs).getValue());
            }
        }
        return liveData;
    }

    public static /* synthetic */ LiveData asLiveData$default(C8507R7N8DF4OVS r7n8df4ovs, Duration duration, C9869SJowARcXwM sJowARcXwM, int i, Object obj) {
        if ((i & 2) != 0) {
            sJowARcXwM = EmptyCoroutineContext.INSTANCE;
        }
        return asLiveData(r7n8df4ovs, duration, sJowARcXwM);
    }

    public static final <T> LiveData<T> asLiveData(C8507R7N8DF4OVS r7n8df4ovs, Duration duration, C9869SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "<this>");
        C8255OooO0o0.OooOOO0(duration, e4.f);
        C8255OooO0o0.OooOOO0(sJowARcXwM, "context");
        return asLiveData(r7n8df4ovs, sJowARcXwM, Api26Impl.INSTANCE.toMillis(duration));
    }
}
