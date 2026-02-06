package io.ktor.client.plugins.websocket;

import io.ktor.client.statement.Wja3o2vx62;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8345OooO;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.websocket.BuildersKt$webSocketSession$2", f = "builders.kt", l = {240, 243, 49, 249, 249}, m = "invokeSuspend")
final class BuildersKt$webSocketSession$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8345OooO $sessionDeferred;
    final /* synthetic */ Wja3o2vx62 $statement;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BuildersKt$webSocketSession$2(Wja3o2vx62 wja3o2vx62, C8345OooO oooO, C9872eyd3OXAZgV<? super BuildersKt$webSocketSession$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$statement = wja3o2vx62;
        this.$sessionDeferred = oooO;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new BuildersKt$webSocketSession$2(this.$statement, this.$sessionDeferred, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0029, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002c, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0104, code lost:
        throw oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooooo(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0105, code lost:
        ((oOOO0O0O.oO0oOoO0.C8354OooOO0) r13.$sessionDeferred).Ooooooo(r14);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:10:0x0024, B:32:0x0070] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00b1 A[SYNTHETIC, Splitter:B:46:0x00b1] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00e6 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00e7 A[SYNTHETIC, Splitter:B:57:0x00e7] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00fe A[Catch:{ CancellationException -> 0x002c, all -> 0x0029 }, RETURN] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Class<oOOO0O0O.oO0O0O00.HISPj7KHQ7> r0 = oOOO0O0O.oO0O0O00.HISPj7KHQ7.class
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r13.label
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r2 == 0) goto L_0x006d
            if (r2 == r7) goto L_0x005e
            if (r2 == r6) goto L_0x004b
            if (r2 == r5) goto L_0x0038
            if (r2 == r4) goto L_0x002f
            if (r2 == r3) goto L_0x0020
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x0020:
            java.lang.Object r0 = r13.L$0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)     // Catch:{ CancellationException -> 0x002c }
            goto L_0x00ff
        L_0x0029:
            r14 = move-exception
            goto L_0x0105
        L_0x002c:
            r14 = move-exception
            goto L_0x0100
        L_0x002f:
            java.lang.Object r0 = r13.L$0
            kotlin.Unit r0 = (kotlin.Unit) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)     // Catch:{ CancellationException -> 0x002c }
            goto L_0x010c
        L_0x0038:
            java.lang.Object r0 = r13.L$1
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r0 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r0
            java.lang.Object r2 = r13.L$0
            io.ktor.client.statement.Wja3o2vx62 r2 = (io.ktor.client.statement.Wja3o2vx62) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)     // Catch:{ all -> 0x0045 }
            goto L_0x00d8
        L_0x0045:
            r14 = move-exception
        L_0x0046:
            r12 = r0
            r0 = r14
            r14 = r12
            goto L_0x00f0
        L_0x004b:
            java.lang.Object r0 = r13.L$2
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r0 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r0
            java.lang.Object r2 = r13.L$1
            oOOO0O0O.oO0oOoO0.OooO r2 = (oOOO0O0O.oO0oOoO0.C8345OooO) r2
            java.lang.Object r6 = r13.L$0
            io.ktor.client.statement.Wja3o2vx62 r6 = (io.ktor.client.statement.Wja3o2vx62) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)     // Catch:{ all -> 0x005b }
            goto L_0x00af
        L_0x005b:
            r14 = move-exception
            r2 = r6
            goto L_0x0046
        L_0x005e:
            java.lang.Object r2 = r13.L$1
            oOOO0O0O.oO0oOoO0.OooO r2 = (oOOO0O0O.oO0oOoO0.C8345OooO) r2
            java.lang.Object r7 = r13.L$0
            io.ktor.client.statement.Wja3o2vx62 r7 = (io.ktor.client.statement.Wja3o2vx62) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)     // Catch:{ CancellationException -> 0x002c }
            r12 = r7
            r7 = r2
            r2 = r12
            goto L_0x0085
        L_0x006d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            io.ktor.client.statement.Wja3o2vx62 r14 = r13.$statement     // Catch:{ all -> 0x0029 }
            oOOO0O0O.oO0oOoO0.OooO r2 = r13.$sessionDeferred     // Catch:{ all -> 0x0029 }
            r13.L$0 = r14     // Catch:{ CancellationException -> 0x002c }
            r13.L$1 = r2     // Catch:{ CancellationException -> 0x002c }
            r13.label = r7     // Catch:{ CancellationException -> 0x002c }
            java.lang.Object r7 = r14.DxDJysLV5r(r13)     // Catch:{ CancellationException -> 0x002c }
            if (r7 != r1) goto L_0x0081
            return r1
        L_0x0081:
            r12 = r2
            r2 = r14
            r14 = r7
            r7 = r12
        L_0x0085:
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r14 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r14     // Catch:{ CancellationException -> 0x002c }
            io.ktor.client.call.HISPj7KHQ7 r9 = r14.o0OOO0o()     // Catch:{ all -> 0x00ef }
            oOOO0O0O.oO0oOO0O.OooOOO r10 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.OooO0Oo(r0)     // Catch:{ all -> 0x00ef }
            java.lang.reflect.Type r11 = kotlin.reflect.TypesJVMKt.getJavaType((kotlin.reflect.KType) r10)     // Catch:{ all -> 0x00ef }
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r0 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r0)     // Catch:{ all -> 0x00ef }
            oOOO0O0O.oOo00OOo.HISPj7KHQ7 r0 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOo0o(r11, r0, r10)     // Catch:{ all -> 0x00ef }
            r13.L$0 = r2     // Catch:{ all -> 0x00ef }
            r13.L$1 = r7     // Catch:{ all -> 0x00ef }
            r13.L$2 = r14     // Catch:{ all -> 0x00ef }
            r13.label = r6     // Catch:{ all -> 0x00ef }
            java.lang.Object r0 = r9.HISPj7KHQ7(r0, r13)     // Catch:{ all -> 0x00ef }
            if (r0 != r1) goto L_0x00aa
            return r1
        L_0x00aa:
            r6 = r2
            r2 = r7
            r12 = r0
            r0 = r14
            r14 = r12
        L_0x00af:
            if (r14 == 0) goto L_0x00e7
            oOOO0O0O.oO0O0O00.HISPj7KHQ7 r14 = (oOOO0O0O.oO0O0O00.HISPj7KHQ7) r14     // Catch:{ all -> 0x005b }
            oOOO0O0O.oO0oOoO0.OooOO0 r7 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OyIbF7L6XB()     // Catch:{ all -> 0x005b }
            oOOO0O0O.oO0oOoO0.OooOO0 r2 = (oOOO0O0O.oO0oOoO0.C8354OooOO0) r2     // Catch:{ all -> 0x005b }
            r2.OoooOOO(r14)     // Catch:{ all -> 0x005b }
            oOOO0O0O.oO0oOooo.OooO0oo r14 = r14.OooOoOO()     // Catch:{ all -> 0x005b }
            io.ktor.client.plugins.websocket.BuildersKt$webSocketSession$2$1$1 r2 = new io.ktor.client.plugins.websocket.BuildersKt$webSocketSession$2$1$1     // Catch:{ all -> 0x005b }
            r2.<init>(r7)     // Catch:{ all -> 0x005b }
            r14.HISPj7KHQ7(r2)     // Catch:{ all -> 0x005b }
            r13.L$0 = r6     // Catch:{ all -> 0x005b }
            r13.L$1 = r0     // Catch:{ all -> 0x005b }
            r13.L$2 = r8     // Catch:{ all -> 0x005b }
            r13.label = r5     // Catch:{ all -> 0x005b }
            java.lang.Object r14 = r7.OooOOo0(r13)     // Catch:{ all -> 0x005b }
            if (r14 != r1) goto L_0x00d7
            return r1
        L_0x00d7:
            r2 = r6
        L_0x00d8:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0045 }
            r13.L$0 = r14     // Catch:{ CancellationException -> 0x002c }
            r13.L$1 = r8     // Catch:{ CancellationException -> 0x002c }
            r13.label = r4     // Catch:{ CancellationException -> 0x002c }
            java.lang.Object r14 = r2.HISPj7KHQ7(r0, r13)     // Catch:{ CancellationException -> 0x002c }
            if (r14 != r1) goto L_0x010c
            return r1
        L_0x00e7:
            java.lang.NullPointerException r14 = new java.lang.NullPointerException     // Catch:{ all -> 0x005b }
            java.lang.String r2 = "null cannot be cast to non-null type io.ktor.client.plugins.websocket.DefaultClientWebSocketSession"
            r14.<init>(r2)     // Catch:{ all -> 0x005b }
            throw r14     // Catch:{ all -> 0x005b }
        L_0x00ef:
            r0 = move-exception
        L_0x00f0:
            r13.L$0 = r0     // Catch:{ CancellationException -> 0x002c }
            r13.L$1 = r8     // Catch:{ CancellationException -> 0x002c }
            r13.L$2 = r8     // Catch:{ CancellationException -> 0x002c }
            r13.label = r3     // Catch:{ CancellationException -> 0x002c }
            java.lang.Object r14 = r2.HISPj7KHQ7(r14, r13)     // Catch:{ CancellationException -> 0x002c }
            if (r14 != r1) goto L_0x00ff
            return r1
        L_0x00ff:
            throw r0     // Catch:{ CancellationException -> 0x002c }
        L_0x0100:
            java.lang.Throwable r14 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooooo(r14)     // Catch:{ all -> 0x0029 }
            throw r14     // Catch:{ all -> 0x0029 }
        L_0x0105:
            oOOO0O0O.oO0oOoO0.OooO r0 = r13.$sessionDeferred
            oOOO0O0O.oO0oOoO0.OooOO0 r0 = (oOOO0O0O.oO0oOoO0.C8354OooOO0) r0
            r0.Ooooooo(r14)
        L_0x010c:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.websocket.BuildersKt$webSocketSession$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((BuildersKt$webSocketSession$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
