package io.ktor.client.plugins.observer;

import io.ktor.client.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O0.BsUTWEAMAI;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.observer.ResponseObserver$Plugin$install$1", f = "ResponseObserver.kt", l = {68, 77}, m = "invokeSuspend")
final class ResponseObserver$Plugin$install$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, C9972eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ BsUTWEAMAI $plugin;
    final /* synthetic */ HISPj7KHQ7 $scope;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ResponseObserver$Plugin$install$1(BsUTWEAMAI bsUTWEAMAI, HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super ResponseObserver$Plugin$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$scope = hISPj7KHQ7;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: oOOO0O0O.oO0O0oOo.eyd3OXAZgV} */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x002e
            if (r1 == r3) goto L_0x0019
            if (r1 != r2) goto L_0x0011
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x00c3
        L_0x0011:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0019:
            java.lang.Object r1 = r11.L$3
            oOOO0O0O.oO0oOoO0.OooOo0 r1 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r1
            java.lang.Object r3 = r11.L$2
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r3 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r3
            java.lang.Object r4 = r11.L$1
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r4 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r4
            java.lang.Object r5 = r11.L$0
            oOOO0O0O.oO0O0oOo.eyd3OXAZgV r5 = (oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x00a5
        L_0x002e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            java.lang.Object r12 = r11.L$0
            r5 = r12
            oOOO0O0O.oO0O0oOo.eyd3OXAZgV r5 = (oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV) r5
            java.lang.Object r12 = r11.L$1
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r12 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r12
            oOOO0O0O.oO0O0.BsUTWEAMAI r1 = r11.$plugin
            kotlin.jvm.functions.Function1 r1 = r1.getClass()
            if (r1 == 0) goto L_0x0055
            io.ktor.client.call.HISPj7KHQ7 r4 = r12.o0OOO0o()
            java.lang.Object r1 = r1.invoke(r4)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L_0x0055
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L_0x0055:
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r1 = r12.Wja3o2vx62()
            kotlin.Pair r1 = io.ktor.util.HISPj7KHQ7.HISPj7KHQ7(r1, r12)
            java.lang.Object r4 = r1.component1()
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r4 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r4
            java.lang.Object r1 = r1.component2()
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r1 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r1
            io.ktor.client.call.HISPj7KHQ7 r6 = r12.o0OOO0o()
            oOOO0O0O.oO0O0.HISPj7KHQ7 r1 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0o(r6, r1)
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r1 = r1.R7N8DF4OVS()
            io.ktor.client.call.HISPj7KHQ7 r12 = r12.o0OOO0o()
            oOOO0O0O.oO0O0.HISPj7KHQ7 r12 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0o(r12, r4)
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r12 = r12.R7N8DF4OVS()
            io.ktor.client.HISPj7KHQ7 r4 = r11.$scope
            r11.L$0 = r5
            r11.L$1 = r1
            r11.L$2 = r12
            r11.L$3 = r4
            r11.label = r3
            oOOO0O0O.oOo00OoO.SJowARcXwM r3 = r11.getContext()
            oOOO0O0O.oO0O00o.HISPj7KHQ7 r6 = oOOO0O0O.oO0oo0O.C8582HISPj7KHQ7.o0000OO0
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r3 = r3.get(r6)
            oOOO0O0O.OoooOoo.C0810OooO0o.OooOo0(r3)
            kotlin.coroutines.EmptyCoroutineContext r3 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            if (r3 != r0) goto L_0x009f
            return r0
        L_0x009f:
            r9 = r3
            r3 = r12
            r12 = r9
            r10 = r4
            r4 = r1
            r1 = r10
        L_0x00a5:
            oOOO0O0O.oOo00OoO.SJowARcXwM r12 = (oOOO0O0O.oOo00OoO.C9869SJowARcXwM) r12
            io.ktor.client.plugins.observer.ResponseObserver$Plugin$install$1$1 r6 = new io.ktor.client.plugins.observer.ResponseObserver$Plugin$install$1$1
            oOOO0O0O.oO0O0.BsUTWEAMAI r7 = r11.$plugin
            r8 = 0
            r6.<init>(r3, r7, r8)
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r1, r12, r8, r6, r2)
            r11.L$0 = r8
            r11.L$1 = r8
            r11.L$2 = r8
            r11.L$3 = r8
            r11.label = r2
            java.lang.Object r12 = r5.cWbN6pumKk(r4, r11)
            if (r12 != r0) goto L_0x00c3
            return r0
        L_0x00c3:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.observer.ResponseObserver$Plugin$install$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull C9972eyd3OXAZgV eyd3oxazgv2, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv3) {
        ResponseObserver$Plugin$install$1 responseObserver$Plugin$install$1 = new ResponseObserver$Plugin$install$1(this.$plugin, this.$scope, eyd3oxazgv3);
        responseObserver$Plugin$install$1.L$0 = eyd3oxazgv;
        responseObserver$Plugin$install$1.L$1 = eyd3oxazgv2;
        return responseObserver$Plugin$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
