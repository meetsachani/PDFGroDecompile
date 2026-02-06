package io.ktor.client.plugins;

import io.ktor.client.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O00o0.C7688OooOo0;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.HttpSend$Plugin$install$1", f = "HttpSend.kt", l = {104, 105}, m = "invokeSuspend")
final class HttpSend$Plugin$install$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C7688OooOo0 $plugin;
    final /* synthetic */ HISPj7KHQ7 $scope;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpSend$Plugin$install$1(C7688OooOo0 oooOo0, HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super HttpSend$Plugin$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$plugin = oooOo0;
        this.$scope = hISPj7KHQ7;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: oOOO0O0O.oO0O0oOo.eyd3OXAZgV} */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x0023
            if (r1 == r3) goto L_0x001a
            if (r1 != r2) goto L_0x0012
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x00e2
        L_0x0012:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x001a:
            java.lang.Object r1 = r10.L$0
            oOOO0O0O.oO0O0oOo.eyd3OXAZgV r1 = (oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x00d5
        L_0x0023:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            java.lang.Object r11 = r10.L$0
            r1 = r11
            oOOO0O0O.oO0O0oOo.eyd3OXAZgV r1 = (oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV) r1
            java.lang.Object r11 = r10.L$1
            boolean r5 = r11 instanceof oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS
            if (r5 == 0) goto L_0x00e5
            java.lang.Object r5 = r1.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r5 = (io.ktor.client.request.Wja3o2vx62) r5
            java.lang.Class<oOOO0O0O.oOo0oooO.R7N8DF4OVS> r6 = oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS.class
            if (r11 != 0) goto L_0x0054
            oOOO0O0O.oOo0oooO.HISPj7KHQ7 r11 = oOOO0O0O.oOo0oooO.C9931HISPj7KHQ7.HISPj7KHQ7
            r5.OooO00o(r11)
            oOOO0O0O.oO0oOO0O.OooOOO r11 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.OooO0Oo(r6)
            java.lang.reflect.Type r7 = kotlin.reflect.TypesJVMKt.getJavaType((kotlin.reflect.KType) r11)
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r6 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r6)
            oOOO0O0O.oOo00OOo.HISPj7KHQ7 r11 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOo0o(r7, r6, r11)
            r5.OooO0O0(r11)
            goto L_0x0075
        L_0x0054:
            boolean r7 = r11 instanceof oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS
            if (r7 == 0) goto L_0x005f
            r5.OooO00o(r11)
            r5.OooO0O0(r4)
            goto L_0x0075
        L_0x005f:
            r5.OooO00o(r11)
            oOOO0O0O.oO0oOO0O.OooOOO r11 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.OooO0Oo(r6)
            java.lang.reflect.Type r7 = kotlin.reflect.TypesJVMKt.getJavaType((kotlin.reflect.KType) r11)
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r6 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r6)
            oOOO0O0O.oOo00OOo.HISPj7KHQ7 r11 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOo0o(r7, r6, r11)
            r5.OooO0O0(r11)
        L_0x0075:
            io.ktor.client.plugins.SJowARcXwM r11 = new io.ktor.client.plugins.SJowARcXwM
            oOOO0O0O.oO0O00o0.OooOo0 r5 = r10.$plugin
            int r5 = r5.maxSendCount
            io.ktor.client.HISPj7KHQ7 r6 = r10.$scope
            r11.<init>(r5, r6)
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            r5.element = r11
            oOOO0O0O.oO0O00o0.OooOo0 r11 = r10.$plugin
            java.util.List r11 = r11.interceptors
            int r11 = oOOO0O0O.oO0oO0.OooOO0O.o00Oo0(r11)
            oOOO0O0O.oO0oOOoO.R7N8DF4OVS r6 = new oOOO0O0O.oO0oOOoO.R7N8DF4OVS
            r7 = -1
            r8 = 0
            r6.<init>(r11, r8, r7)
            oOOO0O0O.oO0O00o0.OooOo0 r11 = r10.$plugin
            oOOO0O0O.oO0oOOoO.cWbN6pumKk r6 = r6.iterator()
        L_0x00a0:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x00c0
            int r7 = r6.HISPj7KHQ7()
            java.util.List r8 = r11.interceptors
            java.lang.Object r7 = r8.get(r7)
            kotlin.jvm.functions.Function3 r7 = (kotlin.jvm.functions.Function3) r7
            oOOO0O0O.oO0O00o0.OooOo00 r8 = new oOOO0O0O.oO0O00o0.OooOo00
            T r9 = r5.element
            oOOO0O0O.oO0O00o0.OooOoO0 r9 = (oOOO0O0O.oO0O00o0.C7692OooOoO0) r9
            r8.<init>(r7, r9)
            r5.element = r8
            goto L_0x00a0
        L_0x00c0:
            T r11 = r5.element
            oOOO0O0O.oO0O00o0.OooOoO0 r11 = (oOOO0O0O.oO0O00o0.C7692OooOoO0) r11
            java.lang.Object r5 = r1.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r5 = (io.ktor.client.request.Wja3o2vx62) r5
            r10.L$0 = r1
            r10.label = r3
            java.lang.Object r11 = r11.HISPj7KHQ7(r5, r10)
            if (r11 != r0) goto L_0x00d5
            return r0
        L_0x00d5:
            io.ktor.client.call.HISPj7KHQ7 r11 = (io.ktor.client.call.HISPj7KHQ7) r11
            r10.L$0 = r4
            r10.label = r2
            java.lang.Object r11 = r1.cWbN6pumKk(r11, r10)
            if (r11 != r0) goto L_0x00e2
            return r0
        L_0x00e2:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L_0x00e5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "\n|Fail to prepare request body for sending. \n|The body type is: "
            r0.<init>(r2)
            java.lang.Class r11 = r11.getClass()
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r11 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r11)
            r0.append(r11)
            java.lang.String r11 = ", with Content-Type: "
            r0.append(r11)
            java.lang.Object r11 = r1.DxDJysLV5r()
            oOOO0O0O.oO0O0O.OooOO0o r11 = (oOOO0O0O.oO0O0O.C7703OooOO0o) r11
            oOOO0O0O.oO0O0O.DxDJysLV5r r11 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooOOO(r11)
            r0.append(r11)
            java.lang.String r11 = ".\n|\n|If you expect serialized body, please check that you have installed the corresponding plugin(like `ContentNegotiation`) and set `Content-Type` header."
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            java.lang.String r11 = oOOO0O0O.oO0oOo00.OooOO0O.Oooooo(r11)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r11 = r11.toString()
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpSend$Plugin$install$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull Object obj, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        HttpSend$Plugin$install$1 httpSend$Plugin$install$1 = new HttpSend$Plugin$install$1(this.$plugin, this.$scope, eyd3oxazgv2);
        httpSend$Plugin$install$1.L$0 = eyd3oxazgv;
        httpSend$Plugin$install$1.L$1 = obj;
        return httpSend$Plugin$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
