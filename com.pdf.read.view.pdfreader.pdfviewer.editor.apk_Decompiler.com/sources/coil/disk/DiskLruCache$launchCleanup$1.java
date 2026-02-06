package coil.disk;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "coil.disk.DiskLruCache$launchCleanup$1", f = "DiskLruCache.kt", l = {}, m = "invokeSuspend")
final class DiskLruCache$launchCleanup$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DiskLruCache$launchCleanup$1(HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super DiskLruCache$launchCleanup$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new DiskLruCache$launchCleanup$1(this.this$0, eyd3oxazgv);
    }

    /* JADX WARNING: type inference failed for: r0v7, types: [java.lang.Object, oOOO0O0O.oO0oooOO.OooOooO] */
    /* JADX WARNING: Can't wrap try/catch for region: R(2:17|18) */
    /* JADX WARNING: Can't wrap try/catch for region: R(7:9|10|11|12|13|14|(1:16)) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        coil.disk.HISPj7KHQ7.OooOOoo(r2);
        coil.disk.HISPj7KHQ7.OooOOOo(r2, oOOO0O0O.o00O0O.SJowARcXwM.OooO0OO(new java.lang.Object()));
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x001d */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x002a */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:13:0x0020=Splitter:B:13:0x0020, B:11:0x001d=Splitter:B:11:0x001d, B:23:0x003f=Splitter:B:23:0x003f} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
        /*
            r1 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r1.label
            if (r0 != 0) goto L_0x0045
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            coil.disk.HISPj7KHQ7 r2 = r1.this$0
            monitor-enter(r2)
            boolean r0 = r2.initialized     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x003f
            boolean r0 = r2.closed     // Catch:{ all -> 0x003d }
            if (r0 == 0) goto L_0x0019
            goto L_0x003f
        L_0x0019:
            r2.o0O0O00()     // Catch:{ IOException -> 0x001d }
            goto L_0x0020
        L_0x001d:
            r2.mostRecentTrimFailed = true     // Catch:{ all -> 0x003d }
        L_0x0020:
            boolean r0 = r2.Oooo0o()     // Catch:{ IOException -> 0x002a }
            if (r0 == 0) goto L_0x0039
            r2.o00000o0()     // Catch:{ IOException -> 0x002a }
            goto L_0x0039
        L_0x002a:
            r2.mostRecentRebuildFailed = true     // Catch:{ all -> 0x003d }
            oOOO0O0O.oO0oooOO.cWbN6pumKk r0 = new oOOO0O0O.oO0oooOO.cWbN6pumKk     // Catch:{ all -> 0x003d }
            r0.<init>()     // Catch:{ all -> 0x003d }
            oOOO0O0O.oO0oooOO.OooOoO r0 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0OO(r0)     // Catch:{ all -> 0x003d }
            r2.journalWriter = r0     // Catch:{ all -> 0x003d }
        L_0x0039:
            monitor-exit(r2)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L_0x003d:
            r0 = move-exception
            goto L_0x0043
        L_0x003f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x003d }
            monitor-exit(r2)
            return r0
        L_0x0043:
            monitor-exit(r2)
            throw r0
        L_0x0045:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.disk.DiskLruCache$launchCleanup$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((DiskLruCache$launchCleanup$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
