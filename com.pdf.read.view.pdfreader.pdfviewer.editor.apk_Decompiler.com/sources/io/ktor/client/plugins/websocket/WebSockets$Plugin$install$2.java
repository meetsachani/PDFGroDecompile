package io.ktor.client.plugins.websocket;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O0O00.R7N8DF4OVS;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9969DxDJysLV5r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.websocket.WebSockets$Plugin$install$2", f = "WebSockets.kt", l = {212}, m = "invokeSuspend")
final class WebSockets$Plugin$install$2 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, C9969DxDJysLV5r, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ boolean $extensionsSupported;
    final /* synthetic */ R7N8DF4OVS $plugin;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WebSockets$Plugin$install$2(R7N8DF4OVS r7n8df4ovs, boolean z, C9872eyd3OXAZgV<? super WebSockets$Plugin$install$2> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$plugin = r7n8df4ovs;
        this.$extensionsSupported = z;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v12, resolved type: oOOO0O0O.oO0O0O00.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v15, resolved type: oOOO0O0O.oO0O0O00.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v16, resolved type: oOOO0O0O.oO0O0O00.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v17, resolved type: oOOO0O0O.oO0O0O00.Wja3o2vx62} */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0018
            if (r2 != r3) goto L_0x0010
            kotlin.Wja3o2vx62.Wja3o2vx62(r17)
            goto L_0x01b6
        L_0x0010:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0018:
            kotlin.Wja3o2vx62.Wja3o2vx62(r17)
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.oO0O0oOo.eyd3OXAZgV r2 = (oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV) r2
            java.lang.Object r4 = r0.L$1
            oOOO0O0O.ooOOOoo0.DxDJysLV5r r4 = (oOOO0O0O.ooOOOoo0.C9969DxDJysLV5r) r4
            oOOO0O0O.oOo00OOo.HISPj7KHQ7 r5 = r4.HISPj7KHQ7()
            java.lang.Object r4 = r4.Wja3o2vx62()
            java.lang.Object r6 = r2.DxDJysLV5r()
            io.ktor.client.call.HISPj7KHQ7 r6 = (io.ktor.client.call.HISPj7KHQ7) r6
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r6 = r6.R7N8DF4OVS()
            oOOO0O0O.oO0O0O.OooOOOO r7 = r6.R7N8DF4OVS()
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r6 = io.ktor.client.statement.HISPj7KHQ7.DxDJysLV5r(r6)
            oOOO0O0O.oOo0oooO.R7N8DF4OVS r6 = r6.getContent()
            boolean r6 = r6 instanceof oOOO0O0O.oO0O0O00.DxDJysLV5r
            java.lang.String r8 = ": "
            if (r6 != 0) goto L_0x0073
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r1 = oOOO0O0O.oO0O0O00.cWbN6pumKk.Wja3o2vx62()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Skipping non-websocket response from "
            r3.<init>(r5)
            java.lang.Object r2 = r2.DxDJysLV5r()
            io.ktor.client.call.HISPj7KHQ7 r2 = (io.ktor.client.call.HISPj7KHQ7) r2
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r2 = r2.BsUTWEAMAI()
            io.ktor.http.SJowARcXwM r2 = r2.getUrl()
            r3.append(r2)
            r3.append(r8)
            r3.append(r4)
            java.lang.String r2 = r3.toString()
            r1.trace(r2)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L_0x0073:
            oOOO0O0O.oO0O0O.OooOOOO r6 = oOOO0O0O.oO0O0O.OooOOOO.SwitchingProtocols
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r6)
            if (r6 == 0) goto L_0x01c5
            boolean r6 = r4 instanceof oOOO0O0O.oO0OO0O.C7765OooOO0o
            if (r6 == 0) goto L_0x01b9
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r6 = oOOO0O0O.oO0O0O00.cWbN6pumKk.Wja3o2vx62()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "Receive websocket session from "
            r7.<init>(r9)
            java.lang.Object r9 = r2.DxDJysLV5r()
            io.ktor.client.call.HISPj7KHQ7 r9 = (io.ktor.client.call.HISPj7KHQ7) r9
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r9 = r9.BsUTWEAMAI()
            io.ktor.http.SJowARcXwM r9 = r9.getUrl()
            r7.append(r9)
            r7.append(r8)
            r7.append(r4)
            java.lang.String r7 = r7.toString()
            r6.trace(r7)
            kotlin.reflect.KClass r6 = r5.Wja3o2vx62()
            java.lang.Class<oOOO0O0O.oO0O0O00.HISPj7KHQ7> r7 = oOOO0O0O.oO0O0O00.HISPj7KHQ7.class
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r7 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r7)
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r7)
            r7 = 0
            if (r6 == 0) goto L_0x0199
            oOOO0O0O.oO0O0O00.R7N8DF4OVS r6 = r0.$plugin
            oOOO0O0O.oO0OO0O.OooOO0o r4 = (oOOO0O0O.oO0OO0O.C7765OooOO0o) r4
            oOOO0O0O.oO0OO0O.eyd3OXAZgV r4 = r6.eyd3OXAZgV(r4)
            oOOO0O0O.oO0O0O00.HISPj7KHQ7 r6 = new oOOO0O0O.oO0O0O00.HISPj7KHQ7
            java.lang.Object r8 = r2.DxDJysLV5r()
            io.ktor.client.call.HISPj7KHQ7 r8 = (io.ktor.client.call.HISPj7KHQ7) r8
            r6.<init>(r8, r4)
            boolean r4 = r0.$extensionsSupported
            if (r4 == 0) goto L_0x0193
            oOOO0O0O.oO0O0O00.R7N8DF4OVS r4 = r0.$plugin
            java.lang.Object r8 = r2.DxDJysLV5r()
            io.ktor.client.call.HISPj7KHQ7 r8 = (io.ktor.client.call.HISPj7KHQ7) r8
            r4.getClass()
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r4 = r8.R7N8DF4OVS()
            oOOO0O0O.oO0O0O.OooO0oO r4 = r4.HISPj7KHQ7()
            java.lang.String r9 = oOOO0O0O.oO0O0O.OooOO0.OooOOO0()
            java.lang.String r4 = r4.eyd3OXAZgV(r9)
            if (r4 == 0) goto L_0x0167
            java.lang.String r9 = ","
            java.lang.String[] r9 = new java.lang.String[]{r9}
            r10 = 0
            r11 = 6
            java.util.List r4 = oOOO0O0O.oO0oOo00.OooOO0.o0000OO(r4, r9, r10, r11)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r9 = new java.util.ArrayList
            r12 = 10
            int r13 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r4, r12)
            r9.<init>(r13)
            java.util.Iterator r4 = r4.iterator()
        L_0x010c:
            boolean r13 = r4.hasNext()
            if (r13 == 0) goto L_0x0169
            java.lang.Object r13 = r4.next()
            java.lang.String r13 = (java.lang.String) r13
            java.lang.String r14 = ";"
            java.lang.String[] r14 = new java.lang.String[]{r14}
            java.util.List r13 = oOOO0O0O.oO0oOo00.OooOO0.o0000OO(r13, r14, r10, r11)
            java.lang.Object r14 = oOOO0O0O.oO0oO0.OooOO0.o00000oO(r13)
            java.lang.String r14 = (java.lang.String) r14
            java.lang.CharSequence r14 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r14)
            java.lang.String r14 = r14.toString()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.List r13 = oOOO0O0O.oO0oO0.OooOO0.o00000OO(r13, r3)
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r15 = new java.util.ArrayList
            int r10 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r13, r12)
            r15.<init>(r10)
            java.util.Iterator r10 = r13.iterator()
        L_0x0145:
            boolean r13 = r10.hasNext()
            if (r13 == 0) goto L_0x015d
            java.lang.Object r13 = r10.next()
            java.lang.String r13 = (java.lang.String) r13
            java.lang.CharSequence r13 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r13)
            java.lang.String r13 = r13.toString()
            r15.add(r13)
            goto L_0x0145
        L_0x015d:
            oOOO0O0O.oO0OO0O.OooO r10 = new oOOO0O0O.oO0OO0O.OooO
            r10.<init>(r14, r15)
            r9.add(r10)
            r10 = 0
            goto L_0x010c
        L_0x0167:
            kotlin.collections.EmptyList r4 = kotlin.collections.EmptyList.INSTANCE
        L_0x0169:
            oOOO0O0O.oO0O0o0O.Wja3o2vx62 r4 = r8.eyd3OXAZgV()
            oOOO0O0O.oO0O0o0O.HISPj7KHQ7 r8 = oOOO0O0O.oO0O0O00.cWbN6pumKk.REQUEST_EXTENSIONS_KEY
            oOOO0O0O.oO0O0o0O.BsUTWEAMAI r4 = (oOOO0O0O.oO0O0o0O.BsUTWEAMAI) r4
            java.lang.Object r4 = r4.Wja3o2vx62(r8)
            java.util.List r4 = (java.util.List) r4
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r4 = r4.iterator()
            boolean r9 = r4.hasNext()
            if (r9 != 0) goto L_0x018b
            goto L_0x0195
        L_0x018b:
            java.lang.Object r1 = r4.next()
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r1)
            throw r7
        L_0x0193:
            kotlin.collections.EmptyList r8 = kotlin.collections.EmptyList.INSTANCE
        L_0x0195:
            r6.o0O0O00(r8)
            goto L_0x01a6
        L_0x0199:
            oOOO0O0O.oO0O0O00.Wja3o2vx62 r6 = new oOOO0O0O.oO0O0O00.Wja3o2vx62
            java.lang.Object r8 = r2.DxDJysLV5r()
            io.ktor.client.call.HISPj7KHQ7 r8 = (io.ktor.client.call.HISPj7KHQ7) r8
            oOOO0O0O.oO0OO0O.OooOO0o r4 = (oOOO0O0O.oO0OO0O.C7765OooOO0o) r4
            r6.<init>(r8, r4)
        L_0x01a6:
            oOOO0O0O.ooOOOoo0.DxDJysLV5r r4 = new oOOO0O0O.ooOOOoo0.DxDJysLV5r
            r4.<init>(r5, r6)
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r2 = r2.cWbN6pumKk(r4, r0)
            if (r2 != r1) goto L_0x01b6
            return r1
        L_0x01b6:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L_0x01b9:
            io.ktor.client.plugins.websocket.WebSocketException r1 = new io.ktor.client.plugins.websocket.WebSocketException
            java.lang.String r2 = "Handshake exception, expected `WebSocketSession` content but was "
            java.lang.String r2 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0O0(r4, r2)
            r1.<init>(r2)
            throw r1
        L_0x01c5:
            io.ktor.client.plugins.websocket.WebSocketException r1 = new io.ktor.client.plugins.websocket.WebSocketException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Handshake exception, expected status code "
            r2.<init>(r3)
            oOOO0O0O.oO0O0O.OooOOOO r3 = oOOO0O0O.oO0O0O.OooOOOO.SwitchingProtocols
            int r3 = r3.OooO0oo()
            r2.append(r3)
            java.lang.String r3 = " but was "
            r2.append(r3)
            int r3 = r7.OooO0oo()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.websocket.WebSockets$Plugin$install$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull C9969DxDJysLV5r dxDJysLV5r, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        WebSockets$Plugin$install$2 webSockets$Plugin$install$2 = new WebSockets$Plugin$install$2(this.$plugin, this.$extensionsSupported, eyd3oxazgv2);
        webSockets$Plugin$install$2.L$0 = eyd3oxazgv;
        webSockets$Plugin$install$2.L$1 = dxDJysLV5r;
        return webSockets$Plugin$install$2.invokeSuspend(Unit.INSTANCE);
    }
}
