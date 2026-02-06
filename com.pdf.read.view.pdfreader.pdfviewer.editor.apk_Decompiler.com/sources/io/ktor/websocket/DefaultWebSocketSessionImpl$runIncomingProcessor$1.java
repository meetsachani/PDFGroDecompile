package io.ktor.websocket;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOooo.C8526OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1", f = "DefaultWebSocketSession.kt", l = {352, 172, 226, 178, 179, 181, 196, 211, 226, 226, 226, 226}, m = "invokeSuspend")
final class DefaultWebSocketSessionImpl$runIncomingProcessor$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8526OooO0oo $ponger;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DefaultWebSocketSessionImpl$runIncomingProcessor$1(HISPj7KHQ7 hISPj7KHQ7, C8526OooO0oo oooO0oo, C9872eyd3OXAZgV<? super DefaultWebSocketSessionImpl$runIncomingProcessor$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
        this.$ponger = oooO0oo;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        DefaultWebSocketSessionImpl$runIncomingProcessor$1 defaultWebSocketSessionImpl$runIncomingProcessor$1 = new DefaultWebSocketSessionImpl$runIncomingProcessor$1(this.this$0, this.$ponger, eyd3oxazgv);
        defaultWebSocketSessionImpl$runIncomingProcessor$1.L$0 = obj;
        return defaultWebSocketSessionImpl$runIncomingProcessor$1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v69, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v21, resolved type: oOOO0O0O.oO0oOooo.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v70, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v15, resolved type: kotlin.jvm.internal.Ref$BooleanRef} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v71, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v15, resolved type: kotlin.jvm.internal.Ref$ObjectRef} */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x037c, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:?, code lost:
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:?, code lost:
        r6.Wja3o2vx62((java.util.concurrent.CancellationException) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0382, code lost:
        r1.$ponger.BsUTWEAMAI((java.lang.Throwable) null);
        r0 = r10.element;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x038b, code lost:
        if (r0 == null) goto L_0x0390;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x038d, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0390, code lost:
        r1.this$0.filtered.BsUTWEAMAI((java.lang.Throwable) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x039b, code lost:
        if (r9.element != false) goto L_0x04a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0049, code lost:
        r5 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x039d, code lost:
        r0 = r1.this$0;
        r5 = new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.CLOSED_ABNORMALLY, "Connection was closed without close frame");
        r1.L$0 = null;
        r1.L$1 = null;
        r1.L$2 = null;
        r1.L$3 = null;
        r1.L$4 = null;
        r1.L$5 = null;
        r1.L$6 = null;
        r1.L$7 = null;
        r1.label = 9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x03be, code lost:
        if (io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r0, r5, r1) != r2) goto L_0x04a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x03c0, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x04a9, code lost:
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:?, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:?, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x014e, code lost:
        r1.L$0 = r0;
        r1.L$1 = r6;
        r1.L$2 = r10;
        r1.L$3 = r9;
        r1.L$4 = r8;
        r1.L$5 = r11;
        r1.L$6 = r7;
        r1.L$7 = r12;
        r1.L$8 = null;
        r1.label = r5;
        r13 = r12.Wja3o2vx62(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0166, code lost:
        if (r13 != r2) goto L_0x0169;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0168, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0169, code lost:
        r20 = r12;
        r12 = r0;
        r0 = r20;
        r21 = r11;
        r11 = r6;
        r6 = r7;
        r7 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x017a, code lost:
        if (((java.lang.Boolean) r13).booleanValue() == false) goto L_0x037d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x017c, code lost:
        r13 = (oOOO0O0O.oO0OO0O.OooO0O0) r0.eyd3OXAZgV();
        r14 = oOOO0O0O.oO0OO0O.DxDJysLV5r.DxDJysLV5r();
        r14.trace("WebSocketSession(" + r12 + ") receiving frame " + r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x01a4, code lost:
        if ((r13 instanceof oOOO0O0O.oO0OO0O.R7N8DF4OVS) == false) goto L_0x0226;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x01ae, code lost:
        if (r8.OooOoOO().OooOO0() != false) goto L_0x01df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x01b0, code lost:
        r0 = r8.OooOoOO();
        r7 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OoooO((oOOO0O0O.oO0OO0O.R7N8DF4OVS) r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x01bc, code lost:
        if (r7 != null) goto L_0x01c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x01be, code lost:
        r7 = oOOO0O0O.oO0OO0O.DxDJysLV5r.Wja3o2vx62();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x01c2, code lost:
        r5 = new oOOO0O0O.oO0OO0O.R7N8DF4OVS(r7);
        r1.L$0 = r10;
        r1.L$1 = r9;
        r1.L$2 = r6;
        r1.L$3 = null;
        r1.L$4 = null;
        r1.L$5 = null;
        r1.L$6 = null;
        r1.L$7 = null;
        r1.label = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x01dc, code lost:
        if (r0.OooO0Oo(r5, r1) != r2) goto L_0x01df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x01de, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x01df, code lost:
        r9.element = true;
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:?, code lost:
        r6.Wja3o2vx62((java.util.concurrent.CancellationException) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x01e7, code lost:
        r1.$ponger.BsUTWEAMAI((java.lang.Throwable) null);
        r5 = r10.element;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x01f0, code lost:
        if (r5 == null) goto L_0x01f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x01f2, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x01f5, code lost:
        r1.this$0.filtered.BsUTWEAMAI((java.lang.Throwable) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0200, code lost:
        if (r9.element != false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0202, code lost:
        r5 = r1.this$0;
        r6 = new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.CLOSED_ABNORMALLY, "Connection was closed without close frame");
        r1.L$0 = r0;
        r1.L$1 = null;
        r1.L$2 = null;
        r1.L$3 = null;
        r1.L$4 = null;
        r1.L$5 = null;
        r1.L$6 = null;
        r1.L$7 = null;
        r1.label = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0222, code lost:
        if (io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r5, r6, r1) != r2) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0224, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0226, code lost:
        r5 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0229, code lost:
        if ((r13 instanceof oOOO0O0O.oO0OO0O.OyIbF7L6XB) == false) goto L_0x025a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x022b, code lost:
        r14 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r8.pinger;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x022f, code lost:
        if (r14 == null) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0231, code lost:
        r1.L$0 = r12;
        r1.L$1 = r11;
        r1.L$2 = r10;
        r1.L$3 = r9;
        r1.L$4 = r8;
        r1.L$5 = r7;
        r1.L$6 = r6;
        r1.L$7 = r0;
        r1.label = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0248, code lost:
        if (r14.OooO0Oo(r13, r1) != r2) goto L_0x024b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x024a, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x024b, code lost:
        r13 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x024d, code lost:
        r20 = r12;
        r12 = r0;
        r0 = r20;
        r21 = r7;
        r7 = r6;
        r6 = r11;
        r11 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x025c, code lost:
        if ((r13 instanceof oOOO0O0O.oO0OO0O.SJowARcXwM) == false) goto L_0x0278;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x025e, code lost:
        r1.L$0 = r12;
        r1.L$1 = r11;
        r1.L$2 = r10;
        r1.L$3 = r9;
        r1.L$4 = r8;
        r1.L$5 = r7;
        r1.L$6 = r6;
        r1.L$7 = r0;
        r1.label = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0275, code lost:
        if (r7.OooO0Oo(r13, r1) != r2) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0277, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0278, code lost:
        r1.L$0 = r12;
        r1.L$1 = r11;
        r1.L$2 = r10;
        r1.L$3 = r9;
        r1.L$4 = r8;
        r1.L$5 = r7;
        r1.L$6 = r6;
        r1.L$7 = r0;
        r1.L$8 = r13;
        r1.label = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0295, code lost:
        if (io.ktor.websocket.HISPj7KHQ7.HISPj7KHQ7(r8, r10.element, r13, r1) != r2) goto L_0x0298;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0297, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0298, code lost:
        r20 = r6;
        r6 = r0;
        r0 = r13;
        r13 = r12;
        r12 = r11;
        r11 = r10;
        r10 = r9;
        r9 = r8;
        r8 = r7;
        r7 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x02a8, code lost:
        if (r0.Wja3o2vx62() != false) goto L_0x02d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x02ac, code lost:
        if (r12.element != null) goto L_0x02b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x02ae, code lost:
        r12.element = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x02b2, code lost:
        if (r11.element != null) goto L_0x02bb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:?, code lost:
        kotlin.Wja3o2vx62.Wja3o2vx62(r23);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x02b4, code lost:
        r11.element = new oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x02bb, code lost:
        r14 = r11.element;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r14);
        oOOO0O0O.oO0oOoO0.C8368OooOo0o.Ooooooo(r14, r0.HISPj7KHQ7(), 0, r0.HISPj7KHQ7().length);
        r0 = r13;
        r20 = r12;
        r12 = r6;
        r6 = r20;
        r21 = r11;
        r11 = r8;
        r8 = r9;
        r9 = r10;
        r10 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x02da, code lost:
        if (r12.element != null) goto L_0x0309;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x02dc, code lost:
        r14 = r9.filtered;
        io.ktor.websocket.HISPj7KHQ7.cWbN6pumKk(r9, r0);
        r1.L$0 = r13;
        r1.L$1 = r12;
        r1.L$2 = r11;
        r1.L$3 = r10;
        r1.L$4 = r9;
        r1.L$5 = r8;
        r1.L$6 = r7;
        r1.L$7 = r6;
        r1.L$8 = null;
        r1.label = 7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x02fc, code lost:
        if (r14.OooO0Oo(r0, r1) != r2) goto L_0x02ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x02fe, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x02ff, code lost:
        r0 = r6;
        r6 = r7;
        r7 = r8;
        r8 = r9;
        r9 = r10;
        r10 = r11;
        r11 = r12;
        r12 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0309, code lost:
        r14 = r11.element;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r14);
        oOOO0O0O.oO0oOoO0.C8368OooOo0o.Ooooooo(r14, r0.HISPj7KHQ7(), 0, r0.HISPj7KHQ7().length);
        r0 = r12.element;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0);
        r15 = r0.eyd3OXAZgV();
        r0 = r11.element;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0);
        r16 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.Oooo0(r0.o000000());
        r0 = r12.element;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0);
        r17 = r0.DxDJysLV5r();
        r0 = r12.element;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0);
        r18 = r0.BsUTWEAMAI();
        r0 = r12.element;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0);
        r0 = com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0oO(true, r15, r16, r17, r18, r0.R7N8DF4OVS());
        r12.element = null;
        r14 = r9.filtered;
        io.ktor.websocket.HISPj7KHQ7.cWbN6pumKk(r9, r0);
        r1.L$0 = r13;
        r1.L$1 = r12;
        r1.L$2 = r11;
        r1.L$3 = r10;
        r1.L$4 = r9;
        r1.L$5 = r8;
        r1.L$6 = r7;
        r1.L$7 = r6;
        r1.L$8 = null;
        r1.label = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x037a, code lost:
        if (r14.OooO0Oo(r0, r1) != r2) goto L_0x02ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0048, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r23) {
        /*
            r22 = this;
            r1 = r22
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r1.label
            r3 = 0
            java.lang.String r4 = "Connection was closed without close frame"
            r5 = 1
            switch(r0) {
                case 0: goto L_0x0126;
                case 1: goto L_0x0100;
                case 2: goto L_0x00ec;
                case 3: goto L_0x00e3;
                case 4: goto L_0x00be;
                case 5: goto L_0x009d;
                case 6: goto L_0x006d;
                case 7: goto L_0x004c;
                case 8: goto L_0x0023;
                case 9: goto L_0x001e;
                case 10: goto L_0x001e;
                case 11: goto L_0x001e;
                case 12: goto L_0x0015;
                default: goto L_0x000d;
            }
        L_0x000d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0015:
            java.lang.Object r0 = r1.L$0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r23)
            goto L_0x0463
        L_0x001e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r23)
            goto L_0x04a7
        L_0x0023:
            java.lang.Object r0 = r1.L$7
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r0 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r0
            java.lang.Object r6 = r1.L$6
            oOOO0O0O.oO0oOooo.OooO0oO r6 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r6
            java.lang.Object r7 = r1.L$5
            oOOO0O0O.oO0oOooo.OooO0oo r7 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r7
            java.lang.Object r8 = r1.L$4
            io.ktor.websocket.HISPj7KHQ7 r8 = (io.ktor.websocket.HISPj7KHQ7) r8
            java.lang.Object r9 = r1.L$3
            kotlin.jvm.internal.Ref$BooleanRef r9 = (kotlin.jvm.internal.Ref$BooleanRef) r9
            java.lang.Object r10 = r1.L$2
            kotlin.jvm.internal.Ref$ObjectRef r10 = (kotlin.jvm.internal.Ref$ObjectRef) r10
            java.lang.Object r11 = r1.L$1
            kotlin.jvm.internal.Ref$ObjectRef r11 = (kotlin.jvm.internal.Ref$ObjectRef) r11
            java.lang.Object r12 = r1.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r12 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r12
        L_0x0043:
            kotlin.Wja3o2vx62.Wja3o2vx62(r23)     // Catch:{ all -> 0x0048 }
            goto L_0x024d
        L_0x0048:
            r0 = move-exception
            r5 = r0
            goto L_0x03c6
        L_0x004c:
            java.lang.Object r0 = r1.L$7
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r0 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r0
            java.lang.Object r6 = r1.L$6
            oOOO0O0O.oO0oOooo.OooO0oO r6 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r6
            java.lang.Object r7 = r1.L$5
            oOOO0O0O.oO0oOooo.OooO0oo r7 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r7
            java.lang.Object r8 = r1.L$4
            io.ktor.websocket.HISPj7KHQ7 r8 = (io.ktor.websocket.HISPj7KHQ7) r8
            java.lang.Object r9 = r1.L$3
            kotlin.jvm.internal.Ref$BooleanRef r9 = (kotlin.jvm.internal.Ref$BooleanRef) r9
            java.lang.Object r10 = r1.L$2
            kotlin.jvm.internal.Ref$ObjectRef r10 = (kotlin.jvm.internal.Ref$ObjectRef) r10
            java.lang.Object r11 = r1.L$1
            kotlin.jvm.internal.Ref$ObjectRef r11 = (kotlin.jvm.internal.Ref$ObjectRef) r11
            java.lang.Object r12 = r1.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r12 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r12
            goto L_0x0043
        L_0x006d:
            java.lang.Object r0 = r1.L$8
            oOOO0O0O.oO0OO0O.OooO0O0 r0 = (oOOO0O0O.oO0OO0O.OooO0O0) r0
            java.lang.Object r6 = r1.L$7
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r6 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r6
            java.lang.Object r7 = r1.L$6
            oOOO0O0O.oO0oOooo.OooO0oO r7 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r7
            java.lang.Object r8 = r1.L$5
            oOOO0O0O.oO0oOooo.OooO0oo r8 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r8
            java.lang.Object r9 = r1.L$4
            io.ktor.websocket.HISPj7KHQ7 r9 = (io.ktor.websocket.HISPj7KHQ7) r9
            java.lang.Object r10 = r1.L$3
            kotlin.jvm.internal.Ref$BooleanRef r10 = (kotlin.jvm.internal.Ref$BooleanRef) r10
            java.lang.Object r11 = r1.L$2
            kotlin.jvm.internal.Ref$ObjectRef r11 = (kotlin.jvm.internal.Ref$ObjectRef) r11
            java.lang.Object r12 = r1.L$1
            kotlin.jvm.internal.Ref$ObjectRef r12 = (kotlin.jvm.internal.Ref$ObjectRef) r12
            java.lang.Object r13 = r1.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r13 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r13
            kotlin.Wja3o2vx62.Wja3o2vx62(r23)     // Catch:{ all -> 0x0096 }
            goto L_0x02a4
        L_0x0096:
            r0 = move-exception
            r5 = r0
            r6 = r7
            r9 = r10
            r10 = r11
            goto L_0x03c6
        L_0x009d:
            java.lang.Object r0 = r1.L$7
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r0 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r0
            java.lang.Object r6 = r1.L$6
            oOOO0O0O.oO0oOooo.OooO0oO r6 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r6
            java.lang.Object r7 = r1.L$5
            oOOO0O0O.oO0oOooo.OooO0oo r7 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r7
            java.lang.Object r8 = r1.L$4
            io.ktor.websocket.HISPj7KHQ7 r8 = (io.ktor.websocket.HISPj7KHQ7) r8
            java.lang.Object r9 = r1.L$3
            kotlin.jvm.internal.Ref$BooleanRef r9 = (kotlin.jvm.internal.Ref$BooleanRef) r9
            java.lang.Object r10 = r1.L$2
            kotlin.jvm.internal.Ref$ObjectRef r10 = (kotlin.jvm.internal.Ref$ObjectRef) r10
            java.lang.Object r11 = r1.L$1
            kotlin.jvm.internal.Ref$ObjectRef r11 = (kotlin.jvm.internal.Ref$ObjectRef) r11
            java.lang.Object r12 = r1.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r12 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r12
            goto L_0x0043
        L_0x00be:
            java.lang.Object r0 = r1.L$7
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r0 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r0
            java.lang.Object r6 = r1.L$6
            oOOO0O0O.oO0oOooo.OooO0oO r6 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r6
            java.lang.Object r7 = r1.L$5
            oOOO0O0O.oO0oOooo.OooO0oo r7 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r7
            java.lang.Object r8 = r1.L$4
            io.ktor.websocket.HISPj7KHQ7 r8 = (io.ktor.websocket.HISPj7KHQ7) r8
            java.lang.Object r9 = r1.L$3
            kotlin.jvm.internal.Ref$BooleanRef r9 = (kotlin.jvm.internal.Ref$BooleanRef) r9
            java.lang.Object r10 = r1.L$2
            kotlin.jvm.internal.Ref$ObjectRef r10 = (kotlin.jvm.internal.Ref$ObjectRef) r10
            java.lang.Object r11 = r1.L$1
            kotlin.jvm.internal.Ref$ObjectRef r11 = (kotlin.jvm.internal.Ref$ObjectRef) r11
            java.lang.Object r12 = r1.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r12 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r23)     // Catch:{ all -> 0x0048 }
            goto L_0x024b
        L_0x00e3:
            java.lang.Object r0 = r1.L$0
            kotlin.Unit r0 = (kotlin.Unit) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r23)
            goto L_0x0225
        L_0x00ec:
            java.lang.Object r0 = r1.L$2
            r6 = r0
            oOOO0O0O.oO0oOooo.OooO0oO r6 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r6
            java.lang.Object r0 = r1.L$1
            r9 = r0
            kotlin.jvm.internal.Ref$BooleanRef r9 = (kotlin.jvm.internal.Ref$BooleanRef) r9
            java.lang.Object r0 = r1.L$0
            r10 = r0
            kotlin.jvm.internal.Ref$ObjectRef r10 = (kotlin.jvm.internal.Ref$ObjectRef) r10
            kotlin.Wja3o2vx62.Wja3o2vx62(r23)     // Catch:{ all -> 0x0048 }
            goto L_0x01df
        L_0x0100:
            java.lang.Object r0 = r1.L$7
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r0 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r0
            java.lang.Object r6 = r1.L$6
            oOOO0O0O.oO0oOooo.OooO0oO r6 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r6
            java.lang.Object r7 = r1.L$5
            oOOO0O0O.oO0oOooo.OooO0oo r7 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r7
            java.lang.Object r8 = r1.L$4
            io.ktor.websocket.HISPj7KHQ7 r8 = (io.ktor.websocket.HISPj7KHQ7) r8
            java.lang.Object r9 = r1.L$3
            kotlin.jvm.internal.Ref$BooleanRef r9 = (kotlin.jvm.internal.Ref$BooleanRef) r9
            java.lang.Object r10 = r1.L$2
            kotlin.jvm.internal.Ref$ObjectRef r10 = (kotlin.jvm.internal.Ref$ObjectRef) r10
            java.lang.Object r11 = r1.L$1
            kotlin.jvm.internal.Ref$ObjectRef r11 = (kotlin.jvm.internal.Ref$ObjectRef) r11
            java.lang.Object r12 = r1.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r12 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r23)     // Catch:{ all -> 0x0048 }
            r13 = r23
            goto L_0x0174
        L_0x0126:
            kotlin.Wja3o2vx62.Wja3o2vx62(r23)
            java.lang.Object r0 = r1.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r0 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r0
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
            r10.<init>()
            kotlin.jvm.internal.Ref$BooleanRef r9 = new kotlin.jvm.internal.Ref$BooleanRef
            r9.<init>()
            io.ktor.websocket.HISPj7KHQ7 r7 = r1.this$0     // Catch:{ ClosedSendChannelException -> 0x0464, all -> 0x03cd }
            oOOO0O0O.oO0OO0O.OooOO0o r7 = r7.raw     // Catch:{ ClosedSendChannelException -> 0x0464, all -> 0x03cd }
            oOOO0O0O.oO0oOooo.OooO0oO r7 = r7.OooO0O0()     // Catch:{ ClosedSendChannelException -> 0x0464, all -> 0x03cd }
            io.ktor.websocket.HISPj7KHQ7 r8 = r1.this$0     // Catch:{ ClosedSendChannelException -> 0x0464, all -> 0x03cd }
            oOOO0O0O.oO0oOooo.OooO0oo r11 = r1.$ponger     // Catch:{ ClosedSendChannelException -> 0x0464, all -> 0x03cd }
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r12 = r7.iterator()     // Catch:{ all -> 0x03c4 }
        L_0x014e:
            r1.L$0 = r0     // Catch:{ all -> 0x03c4 }
            r1.L$1 = r6     // Catch:{ all -> 0x03c4 }
            r1.L$2 = r10     // Catch:{ all -> 0x03c4 }
            r1.L$3 = r9     // Catch:{ all -> 0x03c4 }
            r1.L$4 = r8     // Catch:{ all -> 0x03c4 }
            r1.L$5 = r11     // Catch:{ all -> 0x03c4 }
            r1.L$6 = r7     // Catch:{ all -> 0x03c4 }
            r1.L$7 = r12     // Catch:{ all -> 0x03c4 }
            r1.L$8 = r3     // Catch:{ all -> 0x03c4 }
            r1.label = r5     // Catch:{ all -> 0x03c4 }
            java.lang.Object r13 = r12.Wja3o2vx62(r1)     // Catch:{ all -> 0x03c4 }
            if (r13 != r2) goto L_0x0169
            return r2
        L_0x0169:
            r20 = r12
            r12 = r0
            r0 = r20
            r21 = r11
            r11 = r6
            r6 = r7
            r7 = r21
        L_0x0174:
            java.lang.Boolean r13 = (java.lang.Boolean) r13     // Catch:{ all -> 0x0048 }
            boolean r13 = r13.booleanValue()     // Catch:{ all -> 0x0048 }
            if (r13 == 0) goto L_0x037d
            java.lang.Object r13 = r0.eyd3OXAZgV()     // Catch:{ all -> 0x0048 }
            oOOO0O0O.oO0OO0O.OooO0O0 r13 = (oOOO0O0O.oO0OO0O.OooO0O0) r13     // Catch:{ all -> 0x0048 }
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r14 = oOOO0O0O.oO0OO0O.DxDJysLV5r.DxDJysLV5r()     // Catch:{ all -> 0x0048 }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ all -> 0x0048 }
            r15.<init>()     // Catch:{ all -> 0x0048 }
            java.lang.String r5 = "WebSocketSession("
            r15.append(r5)     // Catch:{ all -> 0x0048 }
            r15.append(r12)     // Catch:{ all -> 0x0048 }
            java.lang.String r5 = ") receiving frame "
            r15.append(r5)     // Catch:{ all -> 0x0048 }
            r15.append(r13)     // Catch:{ all -> 0x0048 }
            java.lang.String r5 = r15.toString()     // Catch:{ all -> 0x0048 }
            r14.trace(r5)     // Catch:{ all -> 0x0048 }
            boolean r5 = r13 instanceof oOOO0O0O.oO0OO0O.R7N8DF4OVS     // Catch:{ all -> 0x0048 }
            if (r5 == 0) goto L_0x0226
            oOOO0O0O.oO0oOooo.OooO0oo r0 = r8.OooOoOO()     // Catch:{ all -> 0x0048 }
            boolean r0 = r0.OooOO0()     // Catch:{ all -> 0x0048 }
            if (r0 != 0) goto L_0x01df
            oOOO0O0O.oO0oOooo.OooO0oo r0 = r8.OooOoOO()     // Catch:{ all -> 0x0048 }
            oOOO0O0O.oO0OO0O.R7N8DF4OVS r5 = new oOOO0O0O.oO0OO0O.R7N8DF4OVS     // Catch:{ all -> 0x0048 }
            oOOO0O0O.oO0OO0O.R7N8DF4OVS r13 = (oOOO0O0O.oO0OO0O.R7N8DF4OVS) r13     // Catch:{ all -> 0x0048 }
            oOOO0O0O.oO0OO0O.Wja3o2vx62 r7 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OoooO(r13)     // Catch:{ all -> 0x0048 }
            if (r7 != 0) goto L_0x01c2
            oOOO0O0O.oO0OO0O.Wja3o2vx62 r7 = oOOO0O0O.oO0OO0O.DxDJysLV5r.NORMAL_CLOSE     // Catch:{ all -> 0x0048 }
        L_0x01c2:
            r5.<init>((oOOO0O0O.oO0OO0O.Wja3o2vx62) r7)     // Catch:{ all -> 0x0048 }
            r1.L$0 = r10     // Catch:{ all -> 0x0048 }
            r1.L$1 = r9     // Catch:{ all -> 0x0048 }
            r1.L$2 = r6     // Catch:{ all -> 0x0048 }
            r1.L$3 = r3     // Catch:{ all -> 0x0048 }
            r1.L$4 = r3     // Catch:{ all -> 0x0048 }
            r1.L$5 = r3     // Catch:{ all -> 0x0048 }
            r1.L$6 = r3     // Catch:{ all -> 0x0048 }
            r1.L$7 = r3     // Catch:{ all -> 0x0048 }
            r7 = 2
            r1.label = r7     // Catch:{ all -> 0x0048 }
            java.lang.Object r0 = r0.OooO0Oo(r5, r1)     // Catch:{ all -> 0x0048 }
            if (r0 != r2) goto L_0x01df
            return r2
        L_0x01df:
            r5 = 1
            r9.element = r5     // Catch:{ all -> 0x0048 }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0048 }
            r6.Wja3o2vx62(r3)     // Catch:{ ClosedSendChannelException -> 0x0464, all -> 0x03cd }
            oOOO0O0O.oO0oOooo.OooO0oo r5 = r1.$ponger
            r5.BsUTWEAMAI(r3)
            T r5 = r10.element
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r5 = (oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r) r5
            if (r5 == 0) goto L_0x01f5
            r5.close()
        L_0x01f5:
            io.ktor.websocket.HISPj7KHQ7 r5 = r1.this$0
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r5 = r5.filtered
            r5.BsUTWEAMAI(r3)
            boolean r5 = r9.element
            if (r5 != 0) goto L_0x0225
            io.ktor.websocket.HISPj7KHQ7 r5 = r1.this$0
            oOOO0O0O.oO0OO0O.Wja3o2vx62 r6 = new oOOO0O0O.oO0OO0O.Wja3o2vx62
            io.ktor.websocket.CloseReason$Codes r7 = io.ktor.websocket.CloseReason$Codes.CLOSED_ABNORMALLY
            r6.<init>((io.ktor.websocket.CloseReason$Codes) r7, (java.lang.String) r4)
            r1.L$0 = r0
            r1.L$1 = r3
            r1.L$2 = r3
            r1.L$3 = r3
            r1.L$4 = r3
            r1.L$5 = r3
            r1.L$6 = r3
            r1.L$7 = r3
            r3 = 3
            r1.label = r3
            java.lang.Object r3 = io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r5, r6, r1)
            if (r3 != r2) goto L_0x0225
            return r2
        L_0x0225:
            return r0
        L_0x0226:
            r5 = 1
            boolean r14 = r13 instanceof oOOO0O0O.oO0OO0O.OyIbF7L6XB     // Catch:{ all -> 0x0048 }
            if (r14 == 0) goto L_0x025a
            java.lang.Object r14 = r8.pinger     // Catch:{ all -> 0x0048 }
            oOOO0O0O.oO0oOooo.OooO0oo r14 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r14     // Catch:{ all -> 0x0048 }
            if (r14 == 0) goto L_0x024d
            r1.L$0 = r12     // Catch:{ all -> 0x0048 }
            r1.L$1 = r11     // Catch:{ all -> 0x0048 }
            r1.L$2 = r10     // Catch:{ all -> 0x0048 }
            r1.L$3 = r9     // Catch:{ all -> 0x0048 }
            r1.L$4 = r8     // Catch:{ all -> 0x0048 }
            r1.L$5 = r7     // Catch:{ all -> 0x0048 }
            r1.L$6 = r6     // Catch:{ all -> 0x0048 }
            r1.L$7 = r0     // Catch:{ all -> 0x0048 }
            r15 = 4
            r1.label = r15     // Catch:{ all -> 0x0048 }
            java.lang.Object r13 = r14.OooO0Oo(r13, r1)     // Catch:{ all -> 0x0048 }
            if (r13 != r2) goto L_0x024b
            return r2
        L_0x024b:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0048 }
        L_0x024d:
            r20 = r12
            r12 = r0
            r0 = r20
            r21 = r7
            r7 = r6
            r6 = r11
            r11 = r21
            goto L_0x014e
        L_0x025a:
            boolean r14 = r13 instanceof oOOO0O0O.oO0OO0O.SJowARcXwM     // Catch:{ all -> 0x0048 }
            if (r14 == 0) goto L_0x0278
            r1.L$0 = r12     // Catch:{ all -> 0x0048 }
            r1.L$1 = r11     // Catch:{ all -> 0x0048 }
            r1.L$2 = r10     // Catch:{ all -> 0x0048 }
            r1.L$3 = r9     // Catch:{ all -> 0x0048 }
            r1.L$4 = r8     // Catch:{ all -> 0x0048 }
            r1.L$5 = r7     // Catch:{ all -> 0x0048 }
            r1.L$6 = r6     // Catch:{ all -> 0x0048 }
            r1.L$7 = r0     // Catch:{ all -> 0x0048 }
            r14 = 5
            r1.label = r14     // Catch:{ all -> 0x0048 }
            java.lang.Object r13 = r7.OooO0Oo(r13, r1)     // Catch:{ all -> 0x0048 }
            if (r13 != r2) goto L_0x024d
            return r2
        L_0x0278:
            T r14 = r10.element     // Catch:{ all -> 0x0048 }
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r14 = (oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r) r14     // Catch:{ all -> 0x0048 }
            r1.L$0 = r12     // Catch:{ all -> 0x0048 }
            r1.L$1 = r11     // Catch:{ all -> 0x0048 }
            r1.L$2 = r10     // Catch:{ all -> 0x0048 }
            r1.L$3 = r9     // Catch:{ all -> 0x0048 }
            r1.L$4 = r8     // Catch:{ all -> 0x0048 }
            r1.L$5 = r7     // Catch:{ all -> 0x0048 }
            r1.L$6 = r6     // Catch:{ all -> 0x0048 }
            r1.L$7 = r0     // Catch:{ all -> 0x0048 }
            r1.L$8 = r13     // Catch:{ all -> 0x0048 }
            r15 = 6
            r1.label = r15     // Catch:{ all -> 0x0048 }
            java.lang.Object r14 = io.ktor.websocket.HISPj7KHQ7.HISPj7KHQ7(r8, r14, r13, r1)     // Catch:{ all -> 0x0048 }
            if (r14 != r2) goto L_0x0298
            return r2
        L_0x0298:
            r20 = r6
            r6 = r0
            r0 = r13
            r13 = r12
            r12 = r11
            r11 = r10
            r10 = r9
            r9 = r8
            r8 = r7
            r7 = r20
        L_0x02a4:
            boolean r14 = r0.Wja3o2vx62()     // Catch:{ all -> 0x0096 }
            if (r14 != 0) goto L_0x02d8
            T r14 = r12.element     // Catch:{ all -> 0x0096 }
            if (r14 != 0) goto L_0x02b0
            r12.element = r0     // Catch:{ all -> 0x0096 }
        L_0x02b0:
            T r14 = r11.element     // Catch:{ all -> 0x0096 }
            if (r14 != 0) goto L_0x02bb
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r14 = new oOOO0O0O.oO0O0ooO.DxDJysLV5r     // Catch:{ all -> 0x0096 }
            r14.<init>()     // Catch:{ all -> 0x0096 }
            r11.element = r14     // Catch:{ all -> 0x0096 }
        L_0x02bb:
            T r14 = r11.element     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r14)     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0O0ooO.SJowARcXwM r14 = (oOOO0O0O.oO0O0ooO.C7743SJowARcXwM) r14     // Catch:{ all -> 0x0096 }
            byte[] r0 = r0.HISPj7KHQ7()     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0oOoO0.C8368OooOo0o.Ooooooo(r14, r0, 0, r0.length)     // Catch:{ all -> 0x0096 }
            r0 = r13
            r20 = r12
            r12 = r6
            r6 = r20
            r21 = r11
            r11 = r8
            r8 = r9
            r9 = r10
            r10 = r21
            goto L_0x014e
        L_0x02d8:
            T r14 = r12.element     // Catch:{ all -> 0x0096 }
            if (r14 != 0) goto L_0x0309
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r14 = r9.filtered     // Catch:{ all -> 0x0096 }
            io.ktor.websocket.HISPj7KHQ7.cWbN6pumKk(r9, r0)     // Catch:{ all -> 0x0096 }
            r1.L$0 = r13     // Catch:{ all -> 0x0096 }
            r1.L$1 = r12     // Catch:{ all -> 0x0096 }
            r1.L$2 = r11     // Catch:{ all -> 0x0096 }
            r1.L$3 = r10     // Catch:{ all -> 0x0096 }
            r1.L$4 = r9     // Catch:{ all -> 0x0096 }
            r1.L$5 = r8     // Catch:{ all -> 0x0096 }
            r1.L$6 = r7     // Catch:{ all -> 0x0096 }
            r1.L$7 = r6     // Catch:{ all -> 0x0096 }
            r1.L$8 = r3     // Catch:{ all -> 0x0096 }
            r15 = 7
            r1.label = r15     // Catch:{ all -> 0x0096 }
            java.lang.Object r0 = r14.OooO0Oo(r0, r1)     // Catch:{ all -> 0x0096 }
            if (r0 != r2) goto L_0x02ff
            return r2
        L_0x02ff:
            r0 = r6
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r12
            r12 = r13
            goto L_0x024d
        L_0x0309:
            T r14 = r11.element     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r14)     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0O0ooO.SJowARcXwM r14 = (oOOO0O0O.oO0O0ooO.C7743SJowARcXwM) r14     // Catch:{ all -> 0x0096 }
            byte[] r0 = r0.HISPj7KHQ7()     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0oOoO0.C8368OooOo0o.Ooooooo(r14, r0, 0, r0.length)     // Catch:{ all -> 0x0096 }
            T r0 = r12.element     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0OO0O.OooO0O0 r0 = (oOOO0O0O.oO0OO0O.OooO0O0) r0     // Catch:{ all -> 0x0096 }
            io.ktor.websocket.FrameType r15 = r0.eyd3OXAZgV()     // Catch:{ all -> 0x0096 }
            T r0 = r11.element     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r0 = (oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r) r0     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r0 = r0.o000000()     // Catch:{ all -> 0x0096 }
            byte[] r16 = oOOO0O0O.oOOoOoOO.C9591OooOO0o.Oooo0(r0)     // Catch:{ all -> 0x0096 }
            T r0 = r12.element     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0OO0O.OooO0O0 r0 = (oOOO0O0O.oO0OO0O.OooO0O0) r0     // Catch:{ all -> 0x0096 }
            boolean r17 = r0.DxDJysLV5r()     // Catch:{ all -> 0x0096 }
            T r0 = r12.element     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0OO0O.OooO0O0 r0 = (oOOO0O0O.oO0OO0O.OooO0O0) r0     // Catch:{ all -> 0x0096 }
            boolean r18 = r0.BsUTWEAMAI()     // Catch:{ all -> 0x0096 }
            T r0 = r12.element     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0OO0O.OooO0O0 r0 = (oOOO0O0O.oO0OO0O.OooO0O0) r0     // Catch:{ all -> 0x0096 }
            boolean r19 = r0.R7N8DF4OVS()     // Catch:{ all -> 0x0096 }
            r14 = 1
            oOOO0O0O.oO0OO0O.OooO0O0 r0 = com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0oO(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0096 }
            r12.element = r3     // Catch:{ all -> 0x0096 }
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r14 = r9.filtered     // Catch:{ all -> 0x0096 }
            io.ktor.websocket.HISPj7KHQ7.cWbN6pumKk(r9, r0)     // Catch:{ all -> 0x0096 }
            r1.L$0 = r13     // Catch:{ all -> 0x0096 }
            r1.L$1 = r12     // Catch:{ all -> 0x0096 }
            r1.L$2 = r11     // Catch:{ all -> 0x0096 }
            r1.L$3 = r10     // Catch:{ all -> 0x0096 }
            r1.L$4 = r9     // Catch:{ all -> 0x0096 }
            r1.L$5 = r8     // Catch:{ all -> 0x0096 }
            r1.L$6 = r7     // Catch:{ all -> 0x0096 }
            r1.L$7 = r6     // Catch:{ all -> 0x0096 }
            r1.L$8 = r3     // Catch:{ all -> 0x0096 }
            r15 = 8
            r1.label = r15     // Catch:{ all -> 0x0096 }
            java.lang.Object r0 = r14.OooO0Oo(r0, r1)     // Catch:{ all -> 0x0096 }
            if (r0 != r2) goto L_0x02ff
            return r2
        L_0x037d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0048 }
            r6.Wja3o2vx62(r3)     // Catch:{ ClosedSendChannelException -> 0x0464, all -> 0x03cd }
            oOOO0O0O.oO0oOooo.OooO0oo r0 = r1.$ponger
            r0.BsUTWEAMAI(r3)
            T r0 = r10.element
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r0 = (oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r) r0
            if (r0 == 0) goto L_0x0390
            r0.close()
        L_0x0390:
            io.ktor.websocket.HISPj7KHQ7 r0 = r1.this$0
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r0 = r0.filtered
            r0.BsUTWEAMAI(r3)
            boolean r0 = r9.element
            if (r0 != 0) goto L_0x04a7
            io.ktor.websocket.HISPj7KHQ7 r0 = r1.this$0
            oOOO0O0O.oO0OO0O.Wja3o2vx62 r5 = new oOOO0O0O.oO0OO0O.Wja3o2vx62
            io.ktor.websocket.CloseReason$Codes r6 = io.ktor.websocket.CloseReason$Codes.CLOSED_ABNORMALLY
            r5.<init>((io.ktor.websocket.CloseReason$Codes) r6, (java.lang.String) r4)
            r1.L$0 = r3
            r1.L$1 = r3
            r1.L$2 = r3
            r1.L$3 = r3
            r1.L$4 = r3
            r1.L$5 = r3
            r1.L$6 = r3
            r1.L$7 = r3
            r3 = 9
            r1.label = r3
            java.lang.Object r0 = io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r0, r5, r1)
            if (r0 != r2) goto L_0x04a7
            return r2
        L_0x03c1:
            r5 = r0
            r6 = r7
            goto L_0x03c6
        L_0x03c4:
            r0 = move-exception
            goto L_0x03c1
        L_0x03c6:
            throw r5     // Catch:{ all -> 0x03c7 }
        L_0x03c7:
            r0 = move-exception
            r7 = r0
            kotlinx.coroutines.channels.Wja3o2vx62.DxDJysLV5r(r6, r5)     // Catch:{ ClosedSendChannelException -> 0x0464, all -> 0x03cd }
            throw r7     // Catch:{ ClosedSendChannelException -> 0x0464, all -> 0x03cd }
        L_0x03cd:
            r0 = move-exception
            oOOO0O0O.oO0oOooo.OooO0oo r5 = r1.$ponger     // Catch:{ all -> 0x041f }
            r5.BsUTWEAMAI(r3)     // Catch:{ all -> 0x041f }
            io.ktor.websocket.HISPj7KHQ7 r5 = r1.this$0     // Catch:{ all -> 0x041f }
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r5 = r5.filtered     // Catch:{ all -> 0x041f }
            r5.BsUTWEAMAI(r0)     // Catch:{ all -> 0x041f }
            oOOO0O0O.oO0oOooo.OooO0oo r0 = r1.$ponger
            r0.BsUTWEAMAI(r3)
            T r0 = r10.element
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r0 = (oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r) r0
            if (r0 == 0) goto L_0x03ec
            r0.close()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x03ec:
            io.ktor.websocket.HISPj7KHQ7 r0 = r1.this$0
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r0 = r0.filtered
            r0.BsUTWEAMAI(r3)
            boolean r0 = r9.element
            if (r0 != 0) goto L_0x04a7
            io.ktor.websocket.HISPj7KHQ7 r0 = r1.this$0
            oOOO0O0O.oO0OO0O.Wja3o2vx62 r5 = new oOOO0O0O.oO0OO0O.Wja3o2vx62
            io.ktor.websocket.CloseReason$Codes r6 = io.ktor.websocket.CloseReason$Codes.CLOSED_ABNORMALLY
            r5.<init>((io.ktor.websocket.CloseReason$Codes) r6, (java.lang.String) r4)
            r1.L$0 = r3
            r1.L$1 = r3
            r1.L$2 = r3
            r1.L$3 = r3
            r1.L$4 = r3
            r1.L$5 = r3
            r1.L$6 = r3
            r1.L$7 = r3
            r1.L$8 = r3
            r3 = 11
            r1.label = r3
            java.lang.Object r0 = io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r0, r5, r1)
            if (r0 != r2) goto L_0x04a7
            return r2
        L_0x041f:
            r0 = move-exception
            oOOO0O0O.oO0oOooo.OooO0oo r5 = r1.$ponger
            r5.BsUTWEAMAI(r3)
            T r5 = r10.element
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r5 = (oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r) r5
            if (r5 == 0) goto L_0x0430
            r5.close()
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L_0x0430:
            io.ktor.websocket.HISPj7KHQ7 r5 = r1.this$0
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r5 = r5.filtered
            r5.BsUTWEAMAI(r3)
            boolean r5 = r9.element
            if (r5 != 0) goto L_0x0463
            io.ktor.websocket.HISPj7KHQ7 r5 = r1.this$0
            oOOO0O0O.oO0OO0O.Wja3o2vx62 r6 = new oOOO0O0O.oO0OO0O.Wja3o2vx62
            io.ktor.websocket.CloseReason$Codes r7 = io.ktor.websocket.CloseReason$Codes.CLOSED_ABNORMALLY
            r6.<init>((io.ktor.websocket.CloseReason$Codes) r7, (java.lang.String) r4)
            r1.L$0 = r0
            r1.L$1 = r3
            r1.L$2 = r3
            r1.L$3 = r3
            r1.L$4 = r3
            r1.L$5 = r3
            r1.L$6 = r3
            r1.L$7 = r3
            r1.L$8 = r3
            r3 = 12
            r1.label = r3
            java.lang.Object r3 = io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r5, r6, r1)
            if (r3 != r2) goto L_0x0463
            return r2
        L_0x0463:
            throw r0
        L_0x0464:
            oOOO0O0O.oO0oOooo.OooO0oo r0 = r1.$ponger
            r0.BsUTWEAMAI(r3)
            T r0 = r10.element
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r0 = (oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r) r0
            if (r0 == 0) goto L_0x0474
            r0.close()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x0474:
            io.ktor.websocket.HISPj7KHQ7 r0 = r1.this$0
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r0 = r0.filtered
            r0.BsUTWEAMAI(r3)
            boolean r0 = r9.element
            if (r0 != 0) goto L_0x04a7
            io.ktor.websocket.HISPj7KHQ7 r0 = r1.this$0
            oOOO0O0O.oO0OO0O.Wja3o2vx62 r5 = new oOOO0O0O.oO0OO0O.Wja3o2vx62
            io.ktor.websocket.CloseReason$Codes r6 = io.ktor.websocket.CloseReason$Codes.CLOSED_ABNORMALLY
            r5.<init>((io.ktor.websocket.CloseReason$Codes) r6, (java.lang.String) r4)
            r1.L$0 = r3
            r1.L$1 = r3
            r1.L$2 = r3
            r1.L$3 = r3
            r1.L$4 = r3
            r1.L$5 = r3
            r1.L$6 = r3
            r1.L$7 = r3
            r1.L$8 = r3
            r3 = 10
            r1.label = r3
            java.lang.Object r0 = io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r0, r5, r1)
            if (r0 != r2) goto L_0x04a7
            return r2
        L_0x04a7:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((DefaultWebSocketSessionImpl$runIncomingProcessor$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
