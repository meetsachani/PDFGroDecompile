package io.ktor.websocket;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1", f = "DefaultWebSocketSession.kt", l = {236, 247, 247, 247, 240, 247, 247, 244, 247, 247}, m = "invokeSuspend")
final class DefaultWebSocketSessionImpl$runOutgoingProcessor$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DefaultWebSocketSessionImpl$runOutgoingProcessor$1(HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super DefaultWebSocketSessionImpl$runOutgoingProcessor$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = hISPj7KHQ7;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new DefaultWebSocketSessionImpl$runOutgoingProcessor$1(this.this$0, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0031, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0042, code lost:
        r5.this$0.outgoingToBeProcessed.Wja3o2vx62((java.util.concurrent.CancellationException) null);
        r6 = r5.this$0.raw;
        r5.label = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0058, code lost:
        if (io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r6, new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.NORMAL, ""), r5) != r0) goto L_0x014b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005a, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        r5.this$0.outgoingToBeProcessed.Wja3o2vx62(oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.HISPj7KHQ7("Failed to send frame", r6));
        r1 = r5.this$0.raw;
        r5.label = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0076, code lost:
        if ((r6 instanceof java.util.concurrent.CancellationException) != false) goto L_0x0078;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0078, code lost:
        r6 = new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.NORMAL, "");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0080, code lost:
        r6 = new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.INTERNAL_ERROR, r6.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x008c, code lost:
        r6 = io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r1, r6, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0092, code lost:
        if (r6 == kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0095, code lost:
        r6 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0097, code lost:
        if (r6 == r0) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0099, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x009a, code lost:
        r5.this$0.outgoingToBeProcessed.Wja3o2vx62((java.util.concurrent.CancellationException) null);
        r6 = r5.this$0.raw;
        r5.label = 9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00b1, code lost:
        if (io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r6, new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.NORMAL, ""), r5) != r0) goto L_0x014b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00b3, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00b4, code lost:
        r5.this$0.outgoingToBeProcessed.Wja3o2vx62((java.util.concurrent.CancellationException) null);
        r6 = r5.this$0.raw;
        r5.label = 7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00ca, code lost:
        if (io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r6, new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.NORMAL, ""), r5) == r0) goto L_0x00cc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00cc, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:?, code lost:
        r6 = r5.this$0;
        r1 = new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.NORMAL, "");
        r5.label = 5;
        r3 = io.ktor.websocket.HISPj7KHQ7.o0000OO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00df, code lost:
        if (r6.OyIbF7L6XB(r1, (java.lang.Throwable) null, r5) == r0) goto L_0x00e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00e1, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00e2, code lost:
        r5.this$0.outgoingToBeProcessed.Wja3o2vx62((java.util.concurrent.CancellationException) null);
        r6 = r5.this$0.raw;
        r5.label = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00f8, code lost:
        if (io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r6, new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.NORMAL, ""), r5) != r0) goto L_0x014b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00fa, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00fb, code lost:
        r5.this$0.outgoingToBeProcessed.Wja3o2vx62((java.util.concurrent.CancellationException) null);
        r1 = r5.this$0.raw;
        r5.L$0 = r6;
        r5.label = 10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0114, code lost:
        if (io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r1, new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.NORMAL, ""), r5) == r0) goto L_0x0116;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0116, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0117, code lost:
        r0 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0118, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0119, code lost:
        r5.this$0.outgoingToBeProcessed.Wja3o2vx62((java.util.concurrent.CancellationException) null);
        r6 = r5.this$0.raw;
        r5.label = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x012f, code lost:
        if (io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r6, new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.NORMAL, ""), r5) == r0) goto L_0x0131;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0131, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0132, code lost:
        r5.this$0.outgoingToBeProcessed.Wja3o2vx62((java.util.concurrent.CancellationException) null);
        r6 = r5.this$0.raw;
        r5.label = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0148, code lost:
        if (io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r6, new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.NORMAL, ""), r5) == r0) goto L_0x014a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x014a, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x014d, code lost:
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0020, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:5:0x001b, B:11:0x002d, B:40:0x00cd] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:40:0x00cd */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 0
            java.lang.String r3 = ""
            switch(r1) {
                case 0: goto L_0x0033;
                case 1: goto L_0x002d;
                case 2: goto L_0x0028;
                case 3: goto L_0x0028;
                case 4: goto L_0x0028;
                case 5: goto L_0x0023;
                case 6: goto L_0x0028;
                case 7: goto L_0x0028;
                case 8: goto L_0x001b;
                case 9: goto L_0x0028;
                case 10: goto L_0x0012;
                default: goto L_0x000a;
            }
        L_0x000a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0012:
            java.lang.Object r0 = r5.L$0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0118
        L_0x001b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ all -> 0x0020 }
            goto L_0x009a
        L_0x0020:
            r6 = move-exception
            goto L_0x00fb
        L_0x0023:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ all -> 0x0020 }
            goto L_0x00e2
        L_0x0028:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x014b
        L_0x002d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ ClosedSendChannelException -> 0x0132, ClosedReceiveChannelException -> 0x0119, CancellationException -> 0x00cd, ChannelIOException -> 0x00b4, all -> 0x0031 }
            goto L_0x0042
        L_0x0031:
            r6 = move-exception
            goto L_0x005b
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            io.ktor.websocket.HISPj7KHQ7 r6 = r5.this$0     // Catch:{ ClosedSendChannelException -> 0x0132, ClosedReceiveChannelException -> 0x0119, CancellationException -> 0x00cd, ChannelIOException -> 0x00b4, all -> 0x0031 }
            r1 = 1
            r5.label = r1     // Catch:{ ClosedSendChannelException -> 0x0132, ClosedReceiveChannelException -> 0x0119, CancellationException -> 0x00cd, ChannelIOException -> 0x00b4, all -> 0x0031 }
            java.lang.Object r6 = io.ktor.websocket.HISPj7KHQ7.R7N8DF4OVS(r6, r5)     // Catch:{ ClosedSendChannelException -> 0x0132, ClosedReceiveChannelException -> 0x0119, CancellationException -> 0x00cd, ChannelIOException -> 0x00b4, all -> 0x0031 }
            if (r6 != r0) goto L_0x0042
            return r0
        L_0x0042:
            io.ktor.websocket.HISPj7KHQ7 r6 = r5.this$0
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r6 = r6.outgoingToBeProcessed
            r6.Wja3o2vx62(r2)
            io.ktor.websocket.HISPj7KHQ7 r6 = r5.this$0
            oOOO0O0O.oO0OO0O.OooOO0o r6 = r6.raw
            r1 = 2
            r5.label = r1
            java.lang.Object r6 = io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r6, new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.NORMAL, ""), r5)
            if (r6 != r0) goto L_0x014b
            return r0
        L_0x005b:
            io.ktor.websocket.HISPj7KHQ7 r1 = r5.this$0     // Catch:{ all -> 0x0020 }
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r1 = r1.outgoingToBeProcessed     // Catch:{ all -> 0x0020 }
            java.lang.String r4 = "Failed to send frame"
            java.util.concurrent.CancellationException r4 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.HISPj7KHQ7(r4, r6)     // Catch:{ all -> 0x0020 }
            r1.Wja3o2vx62(r4)     // Catch:{ all -> 0x0020 }
            io.ktor.websocket.HISPj7KHQ7 r1 = r5.this$0     // Catch:{ all -> 0x0020 }
            oOOO0O0O.oO0OO0O.OooOO0o r1 = r1.raw     // Catch:{ all -> 0x0020 }
            r4 = 8
            r5.label = r4     // Catch:{ all -> 0x0020 }
            boolean r4 = r6 instanceof java.util.concurrent.CancellationException     // Catch:{ all -> 0x0020 }
            if (r4 == 0) goto L_0x0080
            oOOO0O0O.oO0OO0O.Wja3o2vx62 r6 = new oOOO0O0O.oO0OO0O.Wja3o2vx62     // Catch:{ all -> 0x0020 }
            io.ktor.websocket.CloseReason$Codes r4 = io.ktor.websocket.CloseReason$Codes.NORMAL     // Catch:{ all -> 0x0020 }
            r6.<init>((io.ktor.websocket.CloseReason$Codes) r4, (java.lang.String) r3)     // Catch:{ all -> 0x0020 }
            goto L_0x008c
        L_0x0080:
            oOOO0O0O.oO0OO0O.Wja3o2vx62 r3 = new oOOO0O0O.oO0OO0O.Wja3o2vx62     // Catch:{ all -> 0x0020 }
            io.ktor.websocket.CloseReason$Codes r4 = io.ktor.websocket.CloseReason$Codes.INTERNAL_ERROR     // Catch:{ all -> 0x0020 }
            java.lang.String r6 = r6.toString()     // Catch:{ all -> 0x0020 }
            r3.<init>((io.ktor.websocket.CloseReason$Codes) r4, (java.lang.String) r6)     // Catch:{ all -> 0x0020 }
            r6 = r3
        L_0x008c:
            java.lang.Object r6 = io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r1, r6, r5)     // Catch:{ all -> 0x0020 }
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED     // Catch:{ all -> 0x0020 }
            if (r6 != r1) goto L_0x0095
            goto L_0x0097
        L_0x0095:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0020 }
        L_0x0097:
            if (r6 != r0) goto L_0x009a
            return r0
        L_0x009a:
            io.ktor.websocket.HISPj7KHQ7 r6 = r5.this$0
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r6 = r6.outgoingToBeProcessed
            r6.Wja3o2vx62(r2)
            io.ktor.websocket.HISPj7KHQ7 r6 = r5.this$0
            oOOO0O0O.oO0OO0O.OooOO0o r6 = r6.raw
            r1 = 9
            r5.label = r1
            java.lang.Object r6 = io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r6, new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.NORMAL, ""), r5)
            if (r6 != r0) goto L_0x014b
            return r0
        L_0x00b4:
            io.ktor.websocket.HISPj7KHQ7 r6 = r5.this$0
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r6 = r6.outgoingToBeProcessed
            r6.Wja3o2vx62(r2)
            io.ktor.websocket.HISPj7KHQ7 r6 = r5.this$0
            oOOO0O0O.oO0OO0O.OooOO0o r6 = r6.raw
            r1 = 7
            r5.label = r1
            java.lang.Object r6 = io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r6, new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.NORMAL, ""), r5)
            if (r6 != r0) goto L_0x014b
            return r0
        L_0x00cd:
            io.ktor.websocket.HISPj7KHQ7 r6 = r5.this$0     // Catch:{ all -> 0x0020 }
            oOOO0O0O.oO0OO0O.Wja3o2vx62 r1 = new oOOO0O0O.oO0OO0O.Wja3o2vx62     // Catch:{ all -> 0x0020 }
            io.ktor.websocket.CloseReason$Codes r4 = io.ktor.websocket.CloseReason$Codes.NORMAL     // Catch:{ all -> 0x0020 }
            r1.<init>((io.ktor.websocket.CloseReason$Codes) r4, (java.lang.String) r3)     // Catch:{ all -> 0x0020 }
            r3 = 5
            r5.label = r3     // Catch:{ all -> 0x0020 }
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = io.ktor.websocket.HISPj7KHQ7.o0000OO0     // Catch:{ all -> 0x0020 }
            java.lang.Object r6 = r6.OyIbF7L6XB(r1, r2, r5)     // Catch:{ all -> 0x0020 }
            if (r6 != r0) goto L_0x00e2
            return r0
        L_0x00e2:
            io.ktor.websocket.HISPj7KHQ7 r6 = r5.this$0
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r6 = r6.outgoingToBeProcessed
            r6.Wja3o2vx62(r2)
            io.ktor.websocket.HISPj7KHQ7 r6 = r5.this$0
            oOOO0O0O.oO0OO0O.OooOO0o r6 = r6.raw
            r1 = 6
            r5.label = r1
            java.lang.Object r6 = io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r6, new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.NORMAL, ""), r5)
            if (r6 != r0) goto L_0x014b
            return r0
        L_0x00fb:
            io.ktor.websocket.HISPj7KHQ7 r1 = r5.this$0
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r1 = r1.outgoingToBeProcessed
            r1.Wja3o2vx62(r2)
            io.ktor.websocket.HISPj7KHQ7 r1 = r5.this$0
            oOOO0O0O.oO0OO0O.OooOO0o r1 = r1.raw
            r5.L$0 = r6
            r2 = 10
            r5.label = r2
            java.lang.Object r1 = io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r1, new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.NORMAL, ""), r5)
            if (r1 != r0) goto L_0x0117
            return r0
        L_0x0117:
            r0 = r6
        L_0x0118:
            throw r0
        L_0x0119:
            io.ktor.websocket.HISPj7KHQ7 r6 = r5.this$0
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r6 = r6.outgoingToBeProcessed
            r6.Wja3o2vx62(r2)
            io.ktor.websocket.HISPj7KHQ7 r6 = r5.this$0
            oOOO0O0O.oO0OO0O.OooOO0o r6 = r6.raw
            r1 = 4
            r5.label = r1
            java.lang.Object r6 = io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r6, new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.NORMAL, ""), r5)
            if (r6 != r0) goto L_0x014b
            return r0
        L_0x0132:
            io.ktor.websocket.HISPj7KHQ7 r6 = r5.this$0
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r6 = r6.outgoingToBeProcessed
            r6.Wja3o2vx62(r2)
            io.ktor.websocket.HISPj7KHQ7 r6 = r5.this$0
            oOOO0O0O.oO0OO0O.OooOO0o r6 = r6.raw
            r1 = 3
            r5.label = r1
            java.lang.Object r6 = io.ktor.websocket.eyd3OXAZgV.HISPj7KHQ7(r6, new oOOO0O0O.oO0OO0O.Wja3o2vx62(io.ktor.websocket.CloseReason$Codes.NORMAL, ""), r5)
            if (r6 != r0) goto L_0x014b
            return r0
        L_0x014b:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((DefaultWebSocketSessionImpl$runOutgoingProcessor$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
