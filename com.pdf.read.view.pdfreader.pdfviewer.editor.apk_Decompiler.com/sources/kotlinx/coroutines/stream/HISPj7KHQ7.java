package kotlinx.coroutines.stream;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.stream.Stream;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 implements C8507R7N8DF4OVS {
    private static final /* synthetic */ AtomicIntegerFieldUpdater consumed$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(HISPj7KHQ7.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;
    @NotNull
    private final Stream<Object> stream;

    /* JADX WARNING: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x005a A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x006d A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object collect(oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof kotlinx.coroutines.stream.StreamFlow$collect$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            kotlinx.coroutines.stream.StreamFlow$collect$1 r0 = (kotlinx.coroutines.stream.StreamFlow$collect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.stream.StreamFlow$collect$1 r0 = new kotlinx.coroutines.stream.StreamFlow$collect$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003e
            if (r2 != r3) goto L_0x0036
            java.lang.Object r7 = r0.L$2
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r2 = r0.L$1
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r2 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r2
            java.lang.Object r4 = r0.L$0
            kotlinx.coroutines.stream.HISPj7KHQ7 r4 = (kotlinx.coroutines.stream.HISPj7KHQ7) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)     // Catch:{ all -> 0x0034 }
            r8 = r2
            goto L_0x0054
        L_0x0034:
            r7 = move-exception
            goto L_0x0077
        L_0x0036:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r8 = consumed$volatile$FU
            r2 = 0
            boolean r8 = r8.compareAndSet(r6, r2, r3)
            if (r8 == 0) goto L_0x007d
            java.util.stream.Stream<java.lang.Object> r8 = r6.stream     // Catch:{ all -> 0x0075 }
            java.util.Iterator r8 = r8.iterator()     // Catch:{ all -> 0x0075 }
            r4 = r6
            r5 = r8
            r8 = r7
            r7 = r5
        L_0x0054:
            boolean r2 = r7.hasNext()     // Catch:{ all -> 0x0034 }
            if (r2 == 0) goto L_0x006d
            java.lang.Object r2 = r7.next()     // Catch:{ all -> 0x0034 }
            r0.L$0 = r4     // Catch:{ all -> 0x0034 }
            r0.L$1 = r8     // Catch:{ all -> 0x0034 }
            r0.L$2 = r7     // Catch:{ all -> 0x0034 }
            r0.label = r3     // Catch:{ all -> 0x0034 }
            java.lang.Object r2 = r8.emit(r2, r0)     // Catch:{ all -> 0x0034 }
            if (r2 != r1) goto L_0x0054
            return r1
        L_0x006d:
            java.util.stream.Stream<java.lang.Object> r7 = r4.stream
            r7.close()
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x0075:
            r7 = move-exception
            r4 = r6
        L_0x0077:
            java.util.stream.Stream<java.lang.Object> r8 = r4.stream
            r8.close()
            throw r7
        L_0x007d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Stream.consumeAsFlow can be collected only once"
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.stream.HISPj7KHQ7.collect(oOOO0O0O.oO0oOoo0.cWbN6pumKk, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
