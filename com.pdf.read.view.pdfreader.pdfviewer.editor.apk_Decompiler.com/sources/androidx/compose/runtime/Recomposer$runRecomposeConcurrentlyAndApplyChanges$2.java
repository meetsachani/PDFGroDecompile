package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o00oO0o.Oooo0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2", f = "Recomposer.kt", l = {890, 910, 911}, m = "invokeSuspend")
final class Recomposer$runRecomposeConcurrentlyAndApplyChanges$2 extends SuspendLambda implements Function3<C8365OooOo0, Oooo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C9869SJowARcXwM $recomposeCoroutineContext;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ C0347OooO0o0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Recomposer$runRecomposeConcurrentlyAndApplyChanges$2(C9869SJowARcXwM sJowARcXwM, C0347OooO0o0 oooO0o0, C9872eyd3OXAZgV<? super Recomposer$runRecomposeConcurrentlyAndApplyChanges$2> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$recomposeCoroutineContext = sJowARcXwM;
        this.this$0 = oooO0o0;
    }

    /* JADX WARNING: type inference failed for: r10v16, types: [java.lang.Object, oOOO0O0O.o00oO0o.o000oOoO] */
    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r1 = r17
            r0 = 1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 2
            r5 = 3
            r6 = 0
            if (r3 == 0) goto L_0x0038
            if (r3 == r0) goto L_0x0028
            if (r3 == r4) goto L_0x001f
            if (r3 != r5) goto L_0x0017
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            goto L_0x0194
        L_0x0017:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x001f:
            java.lang.Object r0 = r1.L$0
            oOOO0O0O.oO0oOoO0.OoooOoO r0 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            goto L_0x0189
        L_0x0028:
            java.lang.Object r3 = r1.L$2
            oOOO0O0O.oO0oOoO0.OoooOoO r3 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r3
            java.lang.Object r8 = r1.L$1
            oOOO0O0O.o00oO0o.o000oOoO r8 = (oOOO0O0O.o00oO0o.o000oOoO) r8
            java.lang.Object r9 = r1.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r9 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            goto L_0x009d
        L_0x0038:
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            java.lang.Object r3 = r1.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r3 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r3
            java.lang.Object r8 = r1.L$1
            oOOO0O0O.o00oO0o.Oooo0 r8 = (oOOO0O0O.o00oO0o.Oooo0) r8
            oOOO0O0O.oOo00OoO.SJowARcXwM r9 = r1.$recomposeCoroutineContext
            oOOO0O0O.oO0oOoO0.OooOOo0 r10 = oOOO0O0O.oO0oOoO0.C8362OooOOo0.o0000OO
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r9 = r9.get(r10)
            if (r9 != 0) goto L_0x004f
            r9 = r0
            goto L_0x0050
        L_0x004f:
            r9 = 0
        L_0x0050:
            oOOO0O0O.oOo00OoO.SJowARcXwM r11 = r1.$recomposeCoroutineContext
            if (r9 == 0) goto L_0x0197
            oOOO0O0O.oOo00OoO.SJowARcXwM r9 = r3.getCoroutineContext()
            oOOO0O0O.oOo00OoO.SJowARcXwM r10 = r1.$recomposeCoroutineContext
            oOOO0O0O.oOo00OoO.SJowARcXwM r9 = r9.plus(r10)
            oOOO0O0O.oOo00OoO.SJowARcXwM r10 = r3.getCoroutineContext()
            oOOO0O0O.oO0oOoO0.OoooOoO r10 = oOOO0O0O.o00O0O.SJowARcXwM.OooOOOO(r10)
            oOOO0O0O.oO0oOoO0.Ooooo00 r11 = new oOOO0O0O.oO0oOoO0.Ooooo00
            r11.<init>(r10)
            oOOO0O0O.oOo00OoO.SJowARcXwM r9 = r9.plus(r11)
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r9 = com.moloco.sdk.internal.publisher.C6887OooO0oo.HISPj7KHQ7(r9)
            oOOO0O0O.o00oO0o.o000oOoO r10 = new oOOO0O0O.o00oO0o.o000oOoO
            r10.<init>()
            androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$frameLoop$1 r11 = new androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$frameLoop$1
            androidx.compose.runtime.OooO0o0 r12 = r1.this$0
            r11.<init>(r12, r8, r10, r6)
            oOOO0O0O.oO0oOoO0.o0ooOOo r3 = kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r3, r6, r6, r11, r5)
            r8 = r10
        L_0x0084:
            androidx.compose.runtime.OooO0o0 r10 = r1.this$0
            boolean r10 = androidx.compose.runtime.C0347OooO0o0.OooOo0(r10)
            if (r10 == 0) goto L_0x0171
            androidx.compose.runtime.OooO0o0 r10 = r1.this$0
            r1.L$0 = r9
            r1.L$1 = r8
            r1.L$2 = r3
            r1.label = r0
            java.lang.Object r10 = androidx.compose.runtime.C0347OooO0o0.OooO(r10, r1)
            if (r10 != r2) goto L_0x009d
            return r2
        L_0x009d:
            androidx.compose.runtime.OooO0o0 r10 = r1.this$0
            java.lang.Object r11 = r10.stateLock
            monitor-enter(r11)
            oOOO0O0O.OoooOo0.OooOO0O r12 = r10.snapshotInvalidations     // Catch:{ all -> 0x00b7 }
            boolean r13 = r12.eyd3OXAZgV()     // Catch:{ all -> 0x00b7 }
            if (r13 == 0) goto L_0x00ba
            oOOO0O0O.OoooOo0.OooOO0O r13 = new oOOO0O0O.OoooOo0.OooOO0O     // Catch:{ all -> 0x00b7 }
            r13.<init>()     // Catch:{ all -> 0x00b7 }
            r10.snapshotInvalidations = r13     // Catch:{ all -> 0x00b7 }
            goto L_0x00ba
        L_0x00b7:
            r0 = move-exception
            goto L_0x016f
        L_0x00ba:
            monitor-exit(r11)
            androidx.compose.runtime.collection.HISPj7KHQ7 r11 = new androidx.compose.runtime.collection.HISPj7KHQ7
            r11.<init>(r12)
            boolean r12 = r11.isEmpty()
            r12 = r12 ^ r0
            if (r12 == 0) goto L_0x00df
            java.util.List r12 = r10.OoooOO0()
            int r13 = r12.size()
            r14 = 0
        L_0x00d0:
            if (r14 >= r13) goto L_0x00df
            java.lang.Object r15 = r12.get(r14)
            oOOO0O0O.o00oO0o.OooOOOo r15 = (oOOO0O0O.o00oO0o.C3013OooOOOo) r15
            oOOO0O0O.o00oO0o.OooO0oO r15 = (oOOO0O0O.o00oO0o.C3005OooO0oO) r15
            r15.OooOo0(r11)
            int r14 = r14 + r0
            goto L_0x00d0
        L_0x00df:
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r11 = r10.compositionInvalidations
            int r12 = r11.OooO0Oo()
            if (r12 <= 0) goto L_0x0123
            java.lang.Object[] r11 = r11.OooO0OO()
            r13 = 0
        L_0x00ee:
            r14 = r11[r13]
            oOOO0O0O.o00oO0o.OooOOOo r14 = (oOOO0O0O.o00oO0o.C3013OooOOOo) r14
            java.lang.Object r15 = r10.stateLock
            monitor-enter(r15)
            int r16 = r10.concurrentCompositionsOutstanding     // Catch:{ all -> 0x0120 }
            int r7 = r16 + 1
            r10.concurrentCompositionsOutstanding = r7     // Catch:{ all -> 0x0120 }
            monitor-exit(r15)
            boolean r7 = r14 instanceof oOOO0O0O.o00oO0o.C3005OooO0oO
            if (r7 == 0) goto L_0x0109
            r7 = r14
            oOOO0O0O.o00oO0o.OooO0oO r7 = (oOOO0O0O.o00oO0o.C3005OooO0oO) r7
            goto L_0x010a
        L_0x0109:
            r7 = r6
        L_0x010a:
            if (r7 == 0) goto L_0x0112
            oOOO0O0O.oOo00OoO.SJowARcXwM r7 = r7.OooOO0O()
            if (r7 != 0) goto L_0x0114
        L_0x0112:
            kotlin.coroutines.EmptyCoroutineContext r7 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
        L_0x0114:
            androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2 r15 = new androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2$2$2
            r15.<init>(r10, r14, r6)
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r9, r7, r6, r15, r4)
            int r13 = r13 + r0
            if (r13 < r12) goto L_0x00ee
            goto L_0x0123
        L_0x0120:
            r0 = move-exception
            monitor-exit(r15)
            throw r0
        L_0x0123:
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r7 = r10.compositionInvalidations
            r7.SJowARcXwM()
            java.lang.Object r7 = r10.stateLock
            monitor-enter(r7)
            oOOO0O0O.oO0oOoO0.OooO00o r10 = r10.Oooo()     // Catch:{ all -> 0x015f }
            if (r10 != 0) goto L_0x0161
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x015f }
            monitor-exit(r7)
            androidx.compose.runtime.OooO0o0 r7 = r1.this$0
            java.lang.Object r7 = r7.stateLock
            androidx.compose.runtime.OooO0o0 r10 = r1.this$0
            monitor-enter(r7)
            boolean r10 = androidx.compose.runtime.C0347OooO0o0.OooOOo(r10)     // Catch:{ all -> 0x014c }
            if (r10 == 0) goto L_0x014e
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r10 = r8.Wja3o2vx62()     // Catch:{ all -> 0x014c }
            goto L_0x014f
        L_0x014c:
            r0 = move-exception
            goto L_0x015d
        L_0x014e:
            r10 = r6
        L_0x014f:
            monitor-exit(r7)
            if (r10 == 0) goto L_0x0084
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            java.lang.Object r7 = kotlin.Result.m4391constructorimpl(r7)
            r10.resumeWith(r7)
            goto L_0x0084
        L_0x015d:
            monitor-exit(r7)
            throw r0
        L_0x015f:
            r0 = move-exception
            goto L_0x016d
        L_0x0161:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x015f }
            java.lang.String r2 = "called outside of runRecomposeAndApplyChanges"
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x015f }
            r0.<init>(r2)     // Catch:{ all -> 0x015f }
            throw r0     // Catch:{ all -> 0x015f }
        L_0x016d:
            monitor-exit(r7)
            throw r0
        L_0x016f:
            monitor-exit(r11)
            throw r0
        L_0x0171:
            oOOO0O0O.oOo00OoO.SJowARcXwM r0 = r9.getCoroutineContext()
            oOOO0O0O.oO0oOoO0.OoooOoO r0 = oOOO0O0O.o00O0O.SJowARcXwM.OooOOOO(r0)
            r1.L$0 = r3
            r1.L$1 = r6
            r1.L$2 = r6
            r1.label = r4
            java.lang.Object r0 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0oO(r0, r1)
            if (r0 != r2) goto L_0x0188
            return r2
        L_0x0188:
            r0 = r3
        L_0x0189:
            r1.L$0 = r6
            r1.label = r5
            java.lang.Object r0 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0oO(r0, r1)
            if (r0 != r2) goto L_0x0194
            return r2
        L_0x0194:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L_0x0197:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "recomposeCoroutineContext may not contain a Job; found "
            r0.<init>(r2)
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r2 = r11.get(r10)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            oOOO0O0O.o00O0O.SJowARcXwM.Oooo00O(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer$runRecomposeConcurrentlyAndApplyChanges$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, Oooo0 oooo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        Recomposer$runRecomposeConcurrentlyAndApplyChanges$2 recomposer$runRecomposeConcurrentlyAndApplyChanges$2 = new Recomposer$runRecomposeConcurrentlyAndApplyChanges$2(this.$recomposeCoroutineContext, this.this$0, eyd3oxazgv);
        recomposer$runRecomposeConcurrentlyAndApplyChanges$2.L$0 = oooOo0;
        recomposer$runRecomposeConcurrentlyAndApplyChanges$2.L$1 = oooo0;
        return recomposer$runRecomposeConcurrentlyAndApplyChanges$2.invokeSuspend(Unit.INSTANCE);
    }
}
