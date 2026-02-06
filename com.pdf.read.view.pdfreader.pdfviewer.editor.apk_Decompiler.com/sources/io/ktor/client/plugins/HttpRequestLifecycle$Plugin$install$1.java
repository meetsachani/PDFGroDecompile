package io.ktor.client.plugins;

import io.ktor.client.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.HttpRequestLifecycle$Plugin$install$1", f = "HttpRequestLifecycle.kt", l = {38}, m = "invokeSuspend")
final class HttpRequestLifecycle$Plugin$install$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ HISPj7KHQ7 $scope;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpRequestLifecycle$Plugin$install$1(HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super HttpRequestLifecycle$Plugin$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$scope = hISPj7KHQ7;
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [oOOO0O0O.oO0oOoO0.o0ooOoO, kotlinx.coroutines.OyIbF7L6XB, java.lang.Object, oOOO0O0O.oO0oOoO0.Ooooo00, oOOO0O0O.oO0oOoO0.OooOO0O] */
    /* JADX WARNING: type inference failed for: r0v9, types: [oOOO0O0O.oO0oOoO0.OooOO0O] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L_0x001b
            if (r1 != r2) goto L_0x0013
            java.lang.Object r0 = r5.L$0
            oOOO0O0O.oO0oOoO0.OooOO0O r0 = (oOOO0O0O.oO0oOoO0.C8355OooOO0O) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ all -> 0x0011 }
            goto L_0x006a
        L_0x0011:
            r6 = move-exception
            goto L_0x0074
        L_0x0013:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x001b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            java.lang.Object r6 = r5.L$0
            oOOO0O0O.oO0O0oOo.eyd3OXAZgV r6 = (oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV) r6
            java.lang.Object r1 = r6.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r1 = (io.ktor.client.request.Wja3o2vx62) r1
            oOOO0O0O.oO0oOoO0.OoooOoO r1 = r1.cWbN6pumKk()
            oOOO0O0O.oO0oOoO0.o0ooOoO r3 = new oOOO0O0O.oO0oOoO0.o0ooOoO
            r3.<init>(r1)
            io.ktor.client.HISPj7KHQ7 r1 = r5.$scope
            oOOO0O0O.oOo00OoO.SJowARcXwM r1 = r1.getCoroutineContext()
            oOOO0O0O.oO0oOoO0.OooOOo0 r4 = oOOO0O0O.oO0oOoO0.C8362OooOOo0.o0000OO
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r1 = r1.get(r4)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            oOOO0O0O.oO0oOoO0.OoooOoO r1 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r1
            int r4 = oOOO0O0O.oO0O00o0.C7683OooOO0o.HISPj7KHQ7
            io.ktor.client.plugins.HttpRequestLifecycleKt$attachToClientEngineJob$handler$1 r4 = new io.ktor.client.plugins.HttpRequestLifecycleKt$attachToClientEngineJob$handler$1
            r4.<init>(r3)
            oOOO0O0O.oO0oOoO0.Oooo000 r1 = r1.Oooo000(r4)
            io.ktor.client.plugins.HttpRequestLifecycleKt$attachToClientEngineJob$1 r4 = new io.ktor.client.plugins.HttpRequestLifecycleKt$attachToClientEngineJob$1
            r4.<init>(r1)
            r3.Oooo000(r4)
            java.lang.Object r1 = r6.DxDJysLV5r()     // Catch:{ all -> 0x0072 }
            io.ktor.client.request.Wja3o2vx62 r1 = (io.ktor.client.request.Wja3o2vx62) r1     // Catch:{ all -> 0x0072 }
            r1.OooO0Oo(r3)     // Catch:{ all -> 0x0072 }
            r5.L$0 = r3     // Catch:{ all -> 0x0072 }
            r5.label = r2     // Catch:{ all -> 0x0072 }
            java.lang.Object r6 = r6.R7N8DF4OVS(r5)     // Catch:{ all -> 0x0072 }
            if (r6 != r0) goto L_0x0069
            return r0
        L_0x0069:
            r0 = r3
        L_0x006a:
            oOOO0O0O.oO0oOoO0.Ooooo00 r0 = (oOOO0O0O.oO0oOoO0.C8397Ooooo00) r0
            r0.Ooooooo()
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x0072:
            r6 = move-exception
            r0 = r3
        L_0x0074:
            r1 = r0
            oOOO0O0O.oO0oOoO0.Ooooo00 r1 = (oOOO0O0O.oO0oOoO0.C8397Ooooo00) r1     // Catch:{ all -> 0x0084 }
            r1.getClass()     // Catch:{ all -> 0x0084 }
            oOOO0O0O.oO0oOoO0.OooOOO0 r2 = new oOOO0O0O.oO0oOoO0.OooOOO0     // Catch:{ all -> 0x0084 }
            r3 = 0
            r2.<init>(r3, r6)     // Catch:{ all -> 0x0084 }
            r1.OoooOOO(r2)     // Catch:{ all -> 0x0084 }
            throw r6     // Catch:{ all -> 0x0084 }
        L_0x0084:
            r6 = move-exception
            oOOO0O0O.oO0oOoO0.Ooooo00 r0 = (oOOO0O0O.oO0oOoO0.C8397Ooooo00) r0
            r0.Ooooooo()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpRequestLifecycle$Plugin$install$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull Object obj, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        HttpRequestLifecycle$Plugin$install$1 httpRequestLifecycle$Plugin$install$1 = new HttpRequestLifecycle$Plugin$install$1(this.$scope, eyd3oxazgv2);
        httpRequestLifecycle$Plugin$install$1.L$0 = eyd3oxazgv;
        return httpRequestLifecycle$Plugin$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
