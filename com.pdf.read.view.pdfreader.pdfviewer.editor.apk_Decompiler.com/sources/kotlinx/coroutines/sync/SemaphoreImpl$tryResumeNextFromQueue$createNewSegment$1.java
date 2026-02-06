package kotlinx.coroutines.sync;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import oOOO0O0O.oO0oo0OO.C8591BsUTWEAMAI;
import oOOO0O0O.oO0oo0OO.C8594R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final /* synthetic */ class SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 extends FunctionReferenceImpl implements Function2<Long, C8594R7N8DF4OVS, C8594R7N8DF4OVS> {
    public static final SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 INSTANCE = new SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1();

    public SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1() {
        super(2, C8591BsUTWEAMAI.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).longValue(), (C8594R7N8DF4OVS) obj2);
    }

    @NotNull
    public final C8594R7N8DF4OVS invoke(long j, @Nullable C8594R7N8DF4OVS r7n8df4ovs) {
        int i = C8591BsUTWEAMAI.HISPj7KHQ7;
        return new C8594R7N8DF4OVS(j, r7n8df4ovs, 0);
    }
}
