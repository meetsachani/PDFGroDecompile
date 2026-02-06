package io.ktor.utils.io;

import io.ktor.utils.io.internal.eyd3OXAZgV;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0O0oo0.C7731HISPj7KHQ7;
import oOOO0O0O.oO0O0oo0.C7732OooO0Oo;
import oOOO0O0O.oO0O0oo0.C7733OooO0o0;
import oOOO0O0O.oO0O0oo0.C7734OooO0oO;
import oOOO0O0O.oO0O0oo0.C7736Wja3o2vx62;
import oOOO0O0O.oO0O0oo0.OooOO0O;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0O0oo0.cWbN6pumKk;
import oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI;
import oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r;
import oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooo0o.BsUTWEAMAI;
import oOOO0O0O.ooo0o.C10003OooO0Oo;
import oOOO0O0O.ooo0o.C10004OooO0o0;
import oOOO0O0O.ooo0o.C10005OooO0oO;
import oOOO0O0O.ooo0o.C10007Wja3o2vx62;
import oOOO0O0O.ooo0o.OooO;
import oOOO0O0O.ooo0o.OooO00o;
import oOOO0O0O.ooo0o.OooO0O0;
import oOOO0O0O.ooo0o.OooO0OO;
import oOOO0O0O.ooo0o.OooO0o;
import oOOO0O0O.ooo0o.OyIbF7L6XB;
import oOOO0O0O.ooo0o.SJowARcXwM;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class HISPj7KHQ7 implements C7736Wja3o2vx62, R7N8DF4OVS, cWbN6pumKk, C7734OooO0oO, C7732OooO0Oo, C7733OooO0o0 {
    private static final int ReservedLongIndex = -8;
    public static final /* synthetic */ AtomicReferenceFieldUpdater Wja3o2vx62;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _closed$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _readOp$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _state$FU;
    @NotNull
    private volatile /* synthetic */ Object _closed;
    @NotNull
    private volatile /* synthetic */ Object _readOp;
    @NotNull
    private volatile /* synthetic */ Object _state;
    @NotNull
    volatile /* synthetic */ Object _writeOp;
    /* access modifiers changed from: private */
    @Nullable
    public volatile C8395OoooOoO attachedJob;
    private final boolean autoFlush;
    @Nullable
    private volatile BsUTWEAMAI joining;
    @NotNull
    private final oOOO0O0O.oO0OO00.BsUTWEAMAI pool;
    private int readPosition;
    /* access modifiers changed from: private */
    @NotNull
    public final SJowARcXwM readSession;
    @NotNull
    private final C10007Wja3o2vx62 readSuspendContinuationCache;
    private final int reservedSize;
    private volatile long totalBytesRead;
    private volatile long totalBytesWritten;
    private int writePosition;
    @NotNull
    private final eyd3OXAZgV writeSession;
    @NotNull
    private final C10007Wja3o2vx62 writeSuspendContinuationCache;
    @NotNull
    private final Function1<C9872eyd3OXAZgV<? super Unit>, Object> writeSuspension;
    /* access modifiers changed from: private */
    public volatile int writeSuspensionSize;

    static {
        Class<HISPj7KHQ7> cls = HISPj7KHQ7.class;
        Class<Object> cls2 = Object.class;
        _state$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_state");
        _closed$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_closed");
        _readOp$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_readOp");
        Wja3o2vx62 = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_writeOp");
    }

    public HISPj7KHQ7(boolean z, oOOO0O0O.oO0OO00.BsUTWEAMAI bsUTWEAMAI, int i) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "pool");
        this.autoFlush = z;
        this.pool = bsUTWEAMAI;
        this.reservedSize = i;
        this._state = OyIbF7L6XB.eyd3OXAZgV;
        this._closed = null;
        this._readOp = null;
        this._writeOp = null;
        this.readSession = new SJowARcXwM(this);
        this.writeSession = new eyd3OXAZgV(this);
        this.readSuspendContinuationCache = new C10007Wja3o2vx62();
        this.writeSuspendContinuationCache = new C10007Wja3o2vx62();
        this.writeSuspension = new ByteBufferChannel$writeSuspension$1(this);
    }

    public static final oOOO0O0O.ooo0o.eyd3OXAZgV OooOo(HISPj7KHQ7 hISPj7KHQ7) {
        return (oOOO0O0O.ooo0o.eyd3OXAZgV) hISPj7KHQ7._closed;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object OooOoOO(io.ktor.utils.io.HISPj7KHQ7 r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r8.getClass()
            boolean r0 = r9 instanceof io.ktor.utils.io.ByteBufferChannel$joinFromSuspend$1
            if (r0 == 0) goto L_0x0016
            r0 = r9
            io.ktor.utils.io.ByteBufferChannel$joinFromSuspend$1 r0 = (io.ktor.utils.io.ByteBufferChannel$joinFromSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            io.ktor.utils.io.ByteBufferChannel$joinFromSuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$joinFromSuspend$1
            r0.<init>(r8, r9)
        L_0x001b:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0045
            if (r2 == r5) goto L_0x0037
            if (r2 != r4) goto L_0x002f
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x00a5
        L_0x002f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0037:
            boolean r8 = r0.Z$0
            java.lang.Object r2 = r0.L$1
            io.ktor.utils.io.HISPj7KHQ7 r2 = (io.ktor.utils.io.HISPj7KHQ7) r2
            java.lang.Object r6 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r6 = (io.ktor.utils.io.HISPj7KHQ7) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0060
        L_0x0045:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            r0.L$0 = r8
            r0.L$1 = r3
            r9 = 0
            r0.Z$0 = r9
            r0.label = r5
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r2 = r8.Oooo0O0(r3, r6, r0)
            if (r2 != r1) goto L_0x005d
            goto L_0x00a7
        L_0x005d:
            r6 = r8
            r8 = r9
            r2 = r3
        L_0x0060:
            if (r8 == 0) goto L_0x006e
            boolean r8 = r2.OooOo0O()
            if (r8 == 0) goto L_0x006e
            oOOO0O0O.o00O0O.SJowARcXwM.OooO(r6)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L_0x00a7
        L_0x006e:
            r6.Oooo0oO(r5)
            r0.L$0 = r3
            r0.L$1 = r3
            r0.label = r4
            java.lang.Object r8 = r2._closed
            oOOO0O0O.ooo0o.eyd3OXAZgV r8 = (oOOO0O0O.ooo0o.eyd3OXAZgV) r8
            if (r8 == 0) goto L_0x0080
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            goto L_0x00a2
        L_0x0080:
            oOOO0O0O.ooo0o.BsUTWEAMAI r8 = r2.joining
            if (r8 != 0) goto L_0x0099
            java.lang.Object r8 = r2._closed
            oOOO0O0O.ooo0o.eyd3OXAZgV r8 = (oOOO0O0O.ooo0o.eyd3OXAZgV) r8
            if (r8 == 0) goto L_0x008d
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            goto L_0x00a2
        L_0x008d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Only works for joined."
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L_0x0099:
            java.lang.Object r8 = r8.HISPj7KHQ7(r0)
            if (r8 != r1) goto L_0x00a0
            goto L_0x00a2
        L_0x00a0:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
        L_0x00a2:
            if (r8 != r1) goto L_0x00a5
            goto L_0x00a7
        L_0x00a5:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x00a7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.OooOoOO(io.ktor.utils.io.HISPj7KHQ7, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0085, code lost:
        return r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0098, code lost:
        return r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00d3, code lost:
        r7.element = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00d5, code lost:
        r8.o00ooo();
        r8.o0O0O00();
        r7 = r2;
        r8 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00dd, code lost:
        if (r4 != false) goto L_0x0172;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00df, code lost:
        r9 = r8.HISPj7KHQ7();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00e4, code lost:
        if (r9 == null) goto L_0x0100;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00e6, code lost:
        r7 = new oOOO0O0O.ooo0o.DxDJysLV5r(r9);
        r0.L$0 = null;
        r0.L$1 = null;
        r0.L$2 = null;
        r0.L$3 = null;
        r0.L$4 = null;
        r0.label = 4;
        r9 = r5.invoke(r7, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00fc, code lost:
        if (r9 != r1) goto L_0x00ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00fe, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00ff, code lost:
        return r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0106, code lost:
        if (((oOOO0O0O.ooo0o.C10005OooO0oO) r8._state) != oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV) goto L_0x011d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0108, code lost:
        r0.L$0 = null;
        r0.L$1 = null;
        r0.L$2 = null;
        r0.L$3 = null;
        r0.L$4 = null;
        r0.label = 5;
        r9 = r5.invoke(r3, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0119, code lost:
        if (r9 != r1) goto L_0x011c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x011b, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x011c, code lost:
        return r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:?, code lost:
        r0.L$0 = r8;
        r0.L$1 = r7;
        r0.L$2 = r7;
        r0.L$3 = null;
        r0.L$4 = null;
        r0.label = 6;
        r9 = r5.invoke(r8, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x012e, code lost:
        if (r9 != r1) goto L_0x0131;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0130, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0131, code lost:
        r0 = r8;
        r8 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:?, code lost:
        r7.element = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0135, code lost:
        r7 = (oOOO0O0O.ooo0o.C10005OooO0oO) r0._state;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x013d, code lost:
        if (r7.HISPj7KHQ7() != false) goto L_0x0151;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0141, code lost:
        if (r7 == oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV) goto L_0x0151;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0145, code lost:
        if ((r7 instanceof oOOO0O0O.ooo0o.OooO0OO) != false) goto L_0x014b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0149, code lost:
        if ((r7 instanceof oOOO0O0O.ooo0o.C10003OooO0Oo) == false) goto L_0x014e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x014b, code lost:
        r0.o00ooo();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x014e, code lost:
        r0.o0O0O00();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0151, code lost:
        r7 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0153, code lost:
        r7 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0154, code lost:
        r0 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0155, code lost:
        r8 = (oOOO0O0O.ooo0o.C10005OooO0oO) r0._state;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x016b, code lost:
        r0.o00ooo();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x016e, code lost:
        r0.o0O0O00();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0171, code lost:
        throw r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0174, code lost:
        return r7.element;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object Oooo(kotlin.jvm.functions.Function2 r7, io.ktor.utils.io.HISPj7KHQ7 r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            boolean r0 = r9 instanceof io.ktor.utils.io.ByteBufferChannel$lookAheadSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            io.ktor.utils.io.ByteBufferChannel$lookAheadSuspend$1 r0 = (io.ktor.utils.io.ByteBufferChannel$lookAheadSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$lookAheadSuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$lookAheadSuspend$1
            r0.<init>(r8, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            oOOO0O0O.ooo0o.OooOO0 r3 = oOOO0O0O.ooo0o.OooOO0.Wja3o2vx62
            r4 = 1
            switch(r2) {
                case 0: goto L_0x006e;
                case 1: goto L_0x006a;
                case 2: goto L_0x0066;
                case 3: goto L_0x004a;
                case 4: goto L_0x0045;
                case 5: goto L_0x0040;
                case 6: goto L_0x002c;
                default: goto L_0x0024;
            }
        L_0x0024:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x002c:
            java.lang.Object r7 = r0.L$2
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref$ObjectRef) r7
            java.lang.Object r8 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r8 = (kotlin.jvm.internal.Ref$ObjectRef) r8
            java.lang.Object r0 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r0 = (io.ktor.utils.io.HISPj7KHQ7) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)     // Catch:{ all -> 0x003d }
            goto L_0x0133
        L_0x003d:
            r7 = move-exception
            goto L_0x0155
        L_0x0040:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x011c
        L_0x0045:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x00ff
        L_0x004a:
            java.lang.Object r7 = r0.L$4
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref$ObjectRef) r7
            java.lang.Object r8 = r0.L$3
            io.ktor.utils.io.HISPj7KHQ7 r8 = (io.ktor.utils.io.HISPj7KHQ7) r8
            java.lang.Object r2 = r0.L$2
            kotlin.jvm.internal.Ref$ObjectRef r2 = (kotlin.jvm.internal.Ref$ObjectRef) r2
            java.lang.Object r5 = r0.L$1
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r6 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r6 = (io.ktor.utils.io.HISPj7KHQ7) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)     // Catch:{ all -> 0x0063 }
            goto L_0x00d3
        L_0x0063:
            r7 = move-exception
            goto L_0x0175
        L_0x0066:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0098
        L_0x006a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0085
        L_0x006e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            java.lang.Throwable r9 = r8.HISPj7KHQ7()
            if (r9 == 0) goto L_0x0086
            oOOO0O0O.ooo0o.DxDJysLV5r r8 = new oOOO0O0O.ooo0o.DxDJysLV5r
            r8.<init>(r9)
            r0.label = r4
            java.lang.Object r9 = r7.invoke(r8, r0)
            if (r9 != r1) goto L_0x0085
            return r1
        L_0x0085:
            return r9
        L_0x0086:
            java.lang.Object r9 = r8._state
            oOOO0O0O.ooo0o.OooO0oO r9 = (oOOO0O0O.ooo0o.C10005OooO0oO) r9
            oOOO0O0O.ooo0o.OooO0o0 r2 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r9 != r2) goto L_0x0099
            r8 = 2
            r0.label = r8
            java.lang.Object r9 = r7.invoke(r3, r0)
            if (r9 != r1) goto L_0x0098
            return r1
        L_0x0098:
            return r9
        L_0x0099:
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            java.nio.ByteBuffer r2 = r8.o0ooOOo()
            r5 = 0
            if (r2 != 0) goto L_0x00a9
        L_0x00a5:
            r4 = r5
            r5 = r7
            r7 = r9
            goto L_0x00dd
        L_0x00a9:
            java.lang.Object r2 = r8._state
            oOOO0O0O.ooo0o.OooO0oO r2 = (oOOO0O0O.ooo0o.C10005OooO0oO) r2
            oOOO0O0O.ooo0o.OooO r2 = r2.Wja3o2vx62
            int r2 = r2._availableForRead$internal     // Catch:{ all -> 0x0063 }
            if (r2 != 0) goto L_0x00ba
            r8.o00ooo()
            r8.o0O0O00()
            goto L_0x00a5
        L_0x00ba:
            r0.L$0 = r8     // Catch:{ all -> 0x0063 }
            r0.L$1 = r7     // Catch:{ all -> 0x0063 }
            r0.L$2 = r9     // Catch:{ all -> 0x0063 }
            r0.L$3 = r8     // Catch:{ all -> 0x0063 }
            r0.L$4 = r9     // Catch:{ all -> 0x0063 }
            r2 = 3
            r0.label = r2     // Catch:{ all -> 0x0063 }
            java.lang.Object r2 = r7.invoke(r8, r0)     // Catch:{ all -> 0x0063 }
            if (r2 != r1) goto L_0x00ce
            return r1
        L_0x00ce:
            r5 = r7
            r6 = r8
            r7 = r9
            r9 = r2
            r2 = r7
        L_0x00d3:
            r7.element = r9     // Catch:{ all -> 0x0063 }
            r8.o00ooo()
            r8.o0O0O00()
            r7 = r2
            r8 = r6
        L_0x00dd:
            if (r4 != 0) goto L_0x0172
            java.lang.Throwable r9 = r8.HISPj7KHQ7()
            r2 = 0
            if (r9 == 0) goto L_0x0100
            oOOO0O0O.ooo0o.DxDJysLV5r r7 = new oOOO0O0O.ooo0o.DxDJysLV5r
            r7.<init>(r9)
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.L$3 = r2
            r0.L$4 = r2
            r8 = 4
            r0.label = r8
            java.lang.Object r9 = r5.invoke(r7, r0)
            if (r9 != r1) goto L_0x00ff
            return r1
        L_0x00ff:
            return r9
        L_0x0100:
            java.lang.Object r9 = r8._state
            oOOO0O0O.ooo0o.OooO0oO r9 = (oOOO0O0O.ooo0o.C10005OooO0oO) r9
            oOOO0O0O.ooo0o.OooO0o0 r4 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r9 != r4) goto L_0x011d
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.L$3 = r2
            r0.L$4 = r2
            r7 = 5
            r0.label = r7
            java.lang.Object r9 = r5.invoke(r3, r0)
            if (r9 != r1) goto L_0x011c
            return r1
        L_0x011c:
            return r9
        L_0x011d:
            r0.L$0 = r8     // Catch:{ all -> 0x0153 }
            r0.L$1 = r7     // Catch:{ all -> 0x0153 }
            r0.L$2 = r7     // Catch:{ all -> 0x0153 }
            r0.L$3 = r2     // Catch:{ all -> 0x0153 }
            r0.L$4 = r2     // Catch:{ all -> 0x0153 }
            r9 = 6
            r0.label = r9     // Catch:{ all -> 0x0153 }
            java.lang.Object r9 = r5.invoke(r8, r0)     // Catch:{ all -> 0x0153 }
            if (r9 != r1) goto L_0x0131
            return r1
        L_0x0131:
            r0 = r8
            r8 = r7
        L_0x0133:
            r7.element = r9     // Catch:{ all -> 0x003d }
            java.lang.Object r7 = r0._state
            oOOO0O0O.ooo0o.OooO0oO r7 = (oOOO0O0O.ooo0o.C10005OooO0oO) r7
            boolean r9 = r7.HISPj7KHQ7()
            if (r9 != 0) goto L_0x0151
            oOOO0O0O.ooo0o.OooO0o0 r9 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r7 == r9) goto L_0x0151
            boolean r9 = r7 instanceof oOOO0O0O.ooo0o.OooO0OO
            if (r9 != 0) goto L_0x014b
            boolean r7 = r7 instanceof oOOO0O0O.ooo0o.C10003OooO0Oo
            if (r7 == 0) goto L_0x014e
        L_0x014b:
            r0.o00ooo()
        L_0x014e:
            r0.o0O0O00()
        L_0x0151:
            r7 = r8
            goto L_0x0172
        L_0x0153:
            r7 = move-exception
            r0 = r8
        L_0x0155:
            java.lang.Object r8 = r0._state
            oOOO0O0O.ooo0o.OooO0oO r8 = (oOOO0O0O.ooo0o.C10005OooO0oO) r8
            boolean r9 = r8.HISPj7KHQ7()
            if (r9 != 0) goto L_0x0171
            oOOO0O0O.ooo0o.OooO0o0 r9 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r8 == r9) goto L_0x0171
            boolean r9 = r8 instanceof oOOO0O0O.ooo0o.OooO0OO
            if (r9 != 0) goto L_0x016b
            boolean r8 = r8 instanceof oOOO0O0O.ooo0o.C10003OooO0Oo
            if (r8 == 0) goto L_0x016e
        L_0x016b:
            r0.o00ooo()
        L_0x016e:
            r0.o0O0O00()
        L_0x0171:
            throw r7
        L_0x0172:
            T r7 = r7.element
            return r7
        L_0x0175:
            r8.o00ooo()
            r8.o0O0O00()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.Oooo(kotlin.jvm.functions.Function2, io.ktor.utils.io.HISPj7KHQ7, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object OoooO00(io.ktor.utils.io.HISPj7KHQ7 r16, java.nio.ByteBuffer r17, long r18, long r20, long r22, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r24) {
        /*
            r0 = r16
            r1 = r24
            boolean r2 = r1 instanceof io.ktor.utils.io.ByteBufferChannel$peekTo$1
            if (r2 == 0) goto L_0x0017
            r2 = r1
            io.ktor.utils.io.ByteBufferChannel$peekTo$1 r2 = (io.ktor.utils.io.ByteBufferChannel$peekTo$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001c
        L_0x0017:
            io.ktor.utils.io.ByteBufferChannel$peekTo$1 r2 = new io.ktor.utils.io.ByteBufferChannel$peekTo$1
            r2.<init>(r0, r1)
        L_0x001c:
            java.lang.Object r1 = r2.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L_0x0037
            if (r4 != r5) goto L_0x002f
            java.lang.Object r0 = r2.L$0
            kotlin.jvm.internal.Ref$IntRef r0 = (kotlin.jvm.internal.Ref$IntRef) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)     // Catch:{ EOFException -> 0x0063 }
            goto L_0x0063
        L_0x002f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0037:
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            kotlin.jvm.internal.Ref$IntRef r1 = new kotlin.jvm.internal.Ref$IntRef
            r1.<init>()
            r6 = 4088(0xff8, double:2.0197E-320)
            r8 = r20
            long r6 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo0oO(r8, r6)
            int r4 = (int) r6
            io.ktor.utils.io.ByteBufferChannel$peekTo$2 r15 = new io.ktor.utils.io.ByteBufferChannel$peekTo$2     // Catch:{ EOFException -> 0x0062 }
            r7 = 0
            r6 = r15
            r9 = r22
            r11 = r17
            r12 = r18
            r14 = r1
            r6.<init>(r7, r9, r11, r12, r14)     // Catch:{ EOFException -> 0x0062 }
            r2.L$0 = r1     // Catch:{ EOFException -> 0x0062 }
            r2.label = r5     // Catch:{ EOFException -> 0x0062 }
            java.lang.Object r0 = r0.OoooO(r4, r15, r2)     // Catch:{ EOFException -> 0x0062 }
            if (r0 != r3) goto L_0x0062
            return r3
        L_0x0062:
            r0 = r1
        L_0x0063:
            int r0 = r0.element
            long r0 = (long) r0
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.OoooO00(io.ktor.utils.io.HISPj7KHQ7, java.nio.ByteBuffer, long, long, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:7:0x0018  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int OoooOOO(io.ktor.utils.io.HISPj7KHQ7 r6, oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7 r7, int r8, int r9) {
        /*
            r9 = r9 & 4
            if (r9 == 0) goto L_0x000d
            int r8 = r7.cWbN6pumKk()
            int r9 = r7.OooO0O0()
            int r8 = r8 - r9
        L_0x000d:
            r9 = 0
            r0 = r9
        L_0x000f:
            java.nio.ByteBuffer r1 = r6.o0ooOOo()
            if (r1 != 0) goto L_0x0018
        L_0x0015:
            r1 = r9
            r4 = r1
            goto L_0x0064
        L_0x0018:
            java.lang.Object r2 = r6._state
            oOOO0O0O.ooo0o.OooO0oO r2 = (oOOO0O0O.ooo0o.C10005OooO0oO) r2
            oOOO0O0O.ooo0o.OooO r2 = r2.Wja3o2vx62
            int r3 = r2._availableForRead$internal     // Catch:{ all -> 0x0055 }
            if (r3 != 0) goto L_0x0029
            r6.o00ooo()
            r6.o0O0O00()
            goto L_0x0015
        L_0x0029:
            int r3 = r7.cWbN6pumKk()     // Catch:{ all -> 0x0055 }
            int r4 = r7.OooO0O0()     // Catch:{ all -> 0x0055 }
            int r3 = r3 - r4
            int r4 = r1.remaining()     // Catch:{ all -> 0x0055 }
            int r5 = java.lang.Math.min(r3, r8)     // Catch:{ all -> 0x0055 }
            int r4 = java.lang.Math.min(r4, r5)     // Catch:{ all -> 0x0055 }
            int r4 = r2.OyIbF7L6XB(r4)     // Catch:{ all -> 0x0055 }
            if (r4 > 0) goto L_0x0046
            r1 = r9
            goto L_0x005e
        L_0x0046:
            int r5 = r1.remaining()     // Catch:{ all -> 0x0055 }
            if (r3 >= r5) goto L_0x0057
            int r5 = r1.position()     // Catch:{ all -> 0x0055 }
            int r5 = r5 + r3
            r1.limit(r5)     // Catch:{ all -> 0x0055 }
            goto L_0x0057
        L_0x0055:
            r7 = move-exception
            goto L_0x007d
        L_0x0057:
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooooOO(r7, r1)     // Catch:{ all -> 0x0055 }
            r6.Oooo000(r1, r2, r4)     // Catch:{ all -> 0x0055 }
            r1 = 1
        L_0x005e:
            r6.o00ooo()
            r6.o0O0O00()
        L_0x0064:
            int r0 = r0 + r4
            int r8 = r8 - r4
            if (r1 == 0) goto L_0x007c
            int r1 = r7.cWbN6pumKk()
            int r2 = r7.OooO0O0()
            if (r1 <= r2) goto L_0x007c
            java.lang.Object r1 = r6._state
            oOOO0O0O.ooo0o.OooO0oO r1 = (oOOO0O0O.ooo0o.C10005OooO0oO) r1
            oOOO0O0O.ooo0o.OooO r1 = r1.Wja3o2vx62
            int r1 = r1._availableForRead$internal
            if (r1 > 0) goto L_0x000f
        L_0x007c:
            return r0
        L_0x007d:
            r6.o00ooo()
            r6.o0O0O00()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.OoooOOO(io.ktor.utils.io.HISPj7KHQ7, oOOO0O0O.oO0O0ooO.HISPj7KHQ7, int, int):int");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x015f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object o000000O(io.ktor.utils.io.HISPj7KHQ7 r16, int r17, kotlin.jvm.functions.Function1 r18, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r19) {
        /*
            r0 = r17
            r1 = r19
            boolean r2 = r1 instanceof io.ktor.utils.io.ByteBufferChannel$write$1
            if (r2 == 0) goto L_0x0019
            r2 = r1
            io.ktor.utils.io.ByteBufferChannel$write$1 r2 = (io.ktor.utils.io.ByteBufferChannel$write$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0019
            int r3 = r3 - r4
            r2.label = r3
            r3 = r16
            goto L_0x0020
        L_0x0019:
            io.ktor.utils.io.ByteBufferChannel$write$1 r2 = new io.ktor.utils.io.ByteBufferChannel$write$1
            r3 = r16
            r2.<init>(r3, r1)
        L_0x0020:
            java.lang.Object r1 = r2.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r2.label
            java.lang.String r6 = "Min("
            r7 = 4088(0xff8, float:5.729E-42)
            java.lang.String r8 = "min should be positive"
            r9 = 1
            if (r5 == 0) goto L_0x004a
            if (r5 != r9) goto L_0x0042
            int r0 = r2.I$0
            java.lang.Object r3 = r2.L$1
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            java.lang.Object r5 = r2.L$0
            io.ktor.utils.io.HISPj7KHQ7 r5 = (io.ktor.utils.io.HISPj7KHQ7) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            r1 = r3
            r3 = r5
            goto L_0x0100
        L_0x0042:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x004a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            if (r0 <= 0) goto L_0x0179
            if (r0 > r7) goto L_0x0169
            r1 = r18
        L_0x0053:
            r3.getClass()
            java.lang.String r5 = "block"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r5)
            if (r0 <= 0) goto L_0x015f
            if (r0 > r7) goto L_0x014f
            oOOO0O0O.ooo0o.BsUTWEAMAI r5 = r3.joining
            if (r5 == 0) goto L_0x0069
            io.ktor.utils.io.HISPj7KHQ7 r5 = o00o0O(r3, r5)
            if (r5 != 0) goto L_0x006a
        L_0x0069:
            r5 = r3
        L_0x006a:
            java.nio.ByteBuffer r10 = r5.o0ooOoO()
            r11 = 0
            if (r10 != 0) goto L_0x0074
            r5 = r11
            goto L_0x00e8
        L_0x0074:
            java.lang.Object r12 = r5._state
            oOOO0O0O.ooo0o.OooO0oO r12 = (oOOO0O0O.ooo0o.C10005OooO0oO) r12
            oOOO0O0O.ooo0o.OooO r12 = r12.Wja3o2vx62
            long r13 = r5.totalBytesWritten
            java.lang.Object r15 = r5._closed     // Catch:{ all -> 0x00be }
            oOOO0O0O.ooo0o.eyd3OXAZgV r15 = (oOOO0O0O.ooo0o.eyd3OXAZgV) r15     // Catch:{ all -> 0x00be }
            if (r15 != 0) goto L_0x0127
        L_0x0082:
            int r15 = r12._availableForWrite$internal     // Catch:{ all -> 0x00be }
            if (r15 >= r0) goto L_0x0088
            r15 = r11
            goto L_0x0090
        L_0x0088:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r7 = oOOO0O0O.ooo0o.OooO.Wja3o2vx62     // Catch:{ all -> 0x00be }
            boolean r7 = r7.compareAndSet(r12, r15, r11)     // Catch:{ all -> 0x00be }
            if (r7 == 0) goto L_0x0123
        L_0x0090:
            if (r15 > 0) goto L_0x0094
            r7 = r11
            goto L_0x00c2
        L_0x0094:
            int r7 = r5.writePosition     // Catch:{ all -> 0x00be }
            r5.OoooO0(r10, r7, r15)     // Catch:{ all -> 0x00be }
            int r7 = r10.position()     // Catch:{ all -> 0x00be }
            int r11 = r10.limit()     // Catch:{ all -> 0x00be }
            r1.invoke(r10)     // Catch:{ all -> 0x00be }
            int r9 = r10.limit()     // Catch:{ all -> 0x00be }
            if (r11 != r9) goto L_0x0117
            int r9 = r10.position()     // Catch:{ all -> 0x00be }
            int r11 = r9 - r7
            if (r11 < 0) goto L_0x010b
            if (r11 < 0) goto L_0x0105
            r5.Oooo00O(r10, r12, r11)     // Catch:{ all -> 0x00be }
            if (r11 >= r15) goto L_0x00c1
            int r15 = r15 - r11
            r12.HISPj7KHQ7(r15)     // Catch:{ all -> 0x00be }
            goto L_0x00c1
        L_0x00be:
            r0 = move-exception
            goto L_0x0130
        L_0x00c1:
            r7 = 1
        L_0x00c2:
            boolean r9 = r12.BsUTWEAMAI()
            if (r9 != 0) goto L_0x00cc
            boolean r9 = r5.autoFlush
            if (r9 == 0) goto L_0x00d0
        L_0x00cc:
            r9 = 1
            r5.Oooo0oO(r9)
        L_0x00d0:
            if (r5 == r3) goto L_0x00dd
            long r9 = r3.totalBytesWritten
            r16 = r11
            long r11 = r5.totalBytesWritten
            long r11 = r11 - r13
            long r11 = r11 + r9
            r3.totalBytesWritten = r11
            goto L_0x00df
        L_0x00dd:
            r16 = r11
        L_0x00df:
            r5.oo000o()
            r5.o0O0O00()
            r5 = r16
            r11 = r7
        L_0x00e8:
            if (r11 != 0) goto L_0x00eb
            r5 = -1
        L_0x00eb:
            if (r5 < 0) goto L_0x00f0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L_0x00f0:
            r2.L$0 = r3
            r2.L$1 = r1
            r2.I$0 = r0
            r5 = 1
            r2.label = r5
            java.lang.Object r5 = r3.OooOooo(r0, r1, r2)
            if (r5 != r4) goto L_0x0100
            return r4
        L_0x0100:
            r7 = 4088(0xff8, float:5.729E-42)
            r9 = 1
            goto L_0x0053
        L_0x0105:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00be }
            r0.<init>()     // Catch:{ all -> 0x00be }
            throw r0     // Catch:{ all -> 0x00be }
        L_0x010b:
            java.lang.String r0 = "Position has been moved backward: pushback is not supported"
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00be }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x00be }
            r1.<init>(r0)     // Catch:{ all -> 0x00be }
            throw r1     // Catch:{ all -> 0x00be }
        L_0x0117:
            java.lang.String r0 = "Buffer limit modified"
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00be }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x00be }
            r1.<init>(r0)     // Catch:{ all -> 0x00be }
            throw r1     // Catch:{ all -> 0x00be }
        L_0x0123:
            r7 = 4088(0xff8, float:5.729E-42)
            goto L_0x0082
        L_0x0127:
            java.lang.Throwable r0 = r15.eyd3OXAZgV()     // Catch:{ all -> 0x00be }
            oOOO0O0O.oO0O0oo0.C7731HISPj7KHQ7.HISPj7KHQ7(r0)     // Catch:{ all -> 0x00be }
            r0 = 0
            throw r0     // Catch:{ all -> 0x00be }
        L_0x0130:
            boolean r1 = r12.BsUTWEAMAI()
            if (r1 != 0) goto L_0x013a
            boolean r1 = r5.autoFlush
            if (r1 == 0) goto L_0x013e
        L_0x013a:
            r1 = 1
            r5.Oooo0oO(r1)
        L_0x013e:
            if (r5 == r3) goto L_0x0148
            long r1 = r3.totalBytesWritten
            long r6 = r5.totalBytesWritten
            long r6 = r6 - r13
            long r6 = r6 + r1
            r3.totalBytesWritten = r6
        L_0x0148:
            r5.oo000o()
            r5.o0O0O00()
            throw r0
        L_0x014f:
            java.lang.String r1 = ") shouldn't be greater than 4088"
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r6, r0, r1)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x015f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r8.toString()
            r0.<init>(r1)
            throw r0
        L_0x0169:
            java.lang.String r1 = ") should'nt be greater than (4088)"
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r6, r0, r1)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x0179:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r8.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o000000O(io.ktor.utils.io.HISPj7KHQ7, int, kotlin.jvm.functions.Function1, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00ab, code lost:
        if (((oOOO0O0O.ooo0o.C10005OooO0oO) r8._state) != oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV) goto L_0x00c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00ad, code lost:
        r0.L$0 = null;
        r0.L$1 = null;
        r0.label = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00bd, code lost:
        if (r2.DxDJysLV5r().cWbN6pumKk((byte) r9, r0) != r1) goto L_0x01c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00bf, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00c0, code lost:
        r0.L$0 = r2;
        r0.L$1 = r8;
        r0.B$0 = r9;
        r0.label = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00cd, code lost:
        if (r8.o0000O(1, r0) != r1) goto L_0x00a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00cf, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:?, code lost:
        r0.L$0 = r6;
        r0.L$1 = r8;
        r0.L$2 = r2;
        r0.B$0 = r10;
        r0.I$0 = r9;
        r0.label = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00f1, code lost:
        if (r8.o0000O(r9, r0) != r1) goto L_0x00f4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00f3, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00f6, code lost:
        if (r8.joining == null) goto L_0x0150;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00f8, code lost:
        r8.oo000o();
        r9 = r8.joining;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0106, code lost:
        if (((oOOO0O0O.ooo0o.C10005OooO0oO) r8._state) != oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV) goto L_0x011d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0108, code lost:
        r0.L$0 = null;
        r0.L$1 = null;
        r0.L$2 = null;
        r0.label = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x011a, code lost:
        if (r9.DxDJysLV5r().cWbN6pumKk((byte) r10, r0) != r1) goto L_0x01c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x011c, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x011d, code lost:
        r2 = r9;
        r9 = r8;
        r8 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0126, code lost:
        if (((oOOO0O0O.ooo0o.C10005OooO0oO) r9._state) != oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV) goto L_0x013d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0128, code lost:
        r0.L$0 = null;
        r0.L$1 = null;
        r0.L$2 = null;
        r0.label = 7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x013a, code lost:
        if (r2.DxDJysLV5r().cWbN6pumKk((byte) r8, r0) != r1) goto L_0x01c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x013c, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x013d, code lost:
        r0.L$0 = r2;
        r0.L$1 = r9;
        r0.L$2 = null;
        r0.B$0 = r8;
        r0.label = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x014d, code lost:
        if (r9.o0000O(1, r0) != r1) goto L_0x0120;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x014f, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0154, code lost:
        if (r6.OooO0OO(r9) != false) goto L_0x0157;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0157, code lost:
        r8.OoooO0O(r9, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x015e, code lost:
        if (r2.remaining() >= r9) goto L_0x016f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0160, code lost:
        r2.limit(r2.capacity());
        r2.put((byte) r10);
        r8.Oooo00o(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x016f, code lost:
        r2.put((byte) r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0173, code lost:
        r8.Oooo00O(r2, r6, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x017a, code lost:
        if (r6.BsUTWEAMAI() != false) goto L_0x0180;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x017e, code lost:
        if (r8.autoFlush == false) goto L_0x0183;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0180, code lost:
        r8.Oooo0oO(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0183, code lost:
        r8.oo000o();
        r8.o0O0O00();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x018a, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x018b, code lost:
        r5 = r8;
        r8 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01c8, code lost:
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object o00000oO(io.ktor.utils.io.HISPj7KHQ7 r8, byte r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            boolean r0 = r10 instanceof io.ktor.utils.io.ByteBufferChannel$writeByte$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            io.ktor.utils.io.ByteBufferChannel$writeByte$1 r0 = (io.ktor.utils.io.ByteBufferChannel$writeByte$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$writeByte$1 r0 = new io.ktor.utils.io.ByteBufferChannel$writeByte$1
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            switch(r2) {
                case 0: goto L_0x006b;
                case 1: goto L_0x0066;
                case 2: goto L_0x0066;
                case 3: goto L_0x0066;
                case 4: goto L_0x0055;
                case 5: goto L_0x003a;
                case 6: goto L_0x0066;
                case 7: goto L_0x0066;
                case 8: goto L_0x002b;
                default: goto L_0x0023;
            }
        L_0x0023:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x002b:
            byte r8 = r0.B$0
            java.lang.Object r9 = r0.L$1
            io.ktor.utils.io.HISPj7KHQ7 r9 = (io.ktor.utils.io.HISPj7KHQ7) r9
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.ooo0o.BsUTWEAMAI r2 = (oOOO0O0O.ooo0o.BsUTWEAMAI) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x0120
        L_0x003a:
            int r8 = r0.I$0
            byte r9 = r0.B$0
            java.lang.Object r2 = r0.L$2
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            java.lang.Object r5 = r0.L$1
            io.ktor.utils.io.HISPj7KHQ7 r5 = (io.ktor.utils.io.HISPj7KHQ7) r5
            java.lang.Object r6 = r0.L$0
            oOOO0O0O.ooo0o.OooO r6 = (oOOO0O0O.ooo0o.OooO) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x0052 }
            r10 = r9
            r9 = r8
            r8 = r5
            goto L_0x00f4
        L_0x0052:
            r8 = move-exception
            goto L_0x018d
        L_0x0055:
            byte r8 = r0.B$0
            java.lang.Object r9 = r0.L$1
            io.ktor.utils.io.HISPj7KHQ7 r9 = (io.ktor.utils.io.HISPj7KHQ7) r9
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.ooo0o.BsUTWEAMAI r2 = (oOOO0O0O.ooo0o.BsUTWEAMAI) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r7 = r9
            r9 = r8
            r8 = r7
            goto L_0x00a5
        L_0x0066:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x01c6
        L_0x006b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            oOOO0O0O.ooo0o.BsUTWEAMAI r10 = r8.joining
            if (r10 == 0) goto L_0x0082
            io.ktor.utils.io.HISPj7KHQ7 r10 = o00o0O(r8, r10)
            if (r10 == 0) goto L_0x0082
            byte r8 = (byte) r9
            r0.label = r3
            java.lang.Object r8 = r10.cWbN6pumKk(r8, r0)
            if (r8 != r1) goto L_0x01c6
            return r1
        L_0x0082:
            java.nio.ByteBuffer r10 = r8.o0ooOoO()
            if (r10 != 0) goto L_0x00d0
            oOOO0O0O.ooo0o.BsUTWEAMAI r10 = r8.joining
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r10)
            java.lang.Object r2 = r8._state
            oOOO0O0O.ooo0o.OooO0oO r2 = (oOOO0O0O.ooo0o.C10005OooO0oO) r2
            oOOO0O0O.ooo0o.OooO0o0 r5 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r2 != r5) goto L_0x00a4
            io.ktor.utils.io.HISPj7KHQ7 r8 = r10.DxDJysLV5r()
            byte r9 = (byte) r9
            r10 = 2
            r0.label = r10
            java.lang.Object r8 = r8.cWbN6pumKk(r9, r0)
            if (r8 != r1) goto L_0x01c6
            return r1
        L_0x00a4:
            r2 = r10
        L_0x00a5:
            java.lang.Object r10 = r8._state
            oOOO0O0O.ooo0o.OooO0oO r10 = (oOOO0O0O.ooo0o.C10005OooO0oO) r10
            oOOO0O0O.ooo0o.OooO0o0 r5 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r10 != r5) goto L_0x00c0
            io.ktor.utils.io.HISPj7KHQ7 r8 = r2.DxDJysLV5r()
            byte r9 = (byte) r9
            r0.L$0 = r4
            r0.L$1 = r4
            r10 = 3
            r0.label = r10
            java.lang.Object r8 = r8.cWbN6pumKk(r9, r0)
            if (r8 != r1) goto L_0x01c6
            return r1
        L_0x00c0:
            r0.L$0 = r2
            r0.L$1 = r8
            r0.B$0 = r9
            r10 = 4
            r0.label = r10
            java.lang.Object r10 = r8.o0000O(r3, r0)
            if (r10 != r1) goto L_0x00a5
            return r1
        L_0x00d0:
            java.lang.Object r2 = r8._state
            oOOO0O0O.ooo0o.OooO0oO r2 = (oOOO0O0O.ooo0o.C10005OooO0oO) r2
            oOOO0O0O.ooo0o.OooO r2 = r2.Wja3o2vx62
            boolean r5 = r2.OooO0OO(r3)
            if (r5 != 0) goto L_0x0194
            r6 = r2
            r2 = r10
            r10 = r9
            r9 = r3
        L_0x00e0:
            r0.L$0 = r6     // Catch:{ all -> 0x018a }
            r0.L$1 = r8     // Catch:{ all -> 0x018a }
            r0.L$2 = r2     // Catch:{ all -> 0x018a }
            r0.B$0 = r10     // Catch:{ all -> 0x018a }
            r0.I$0 = r9     // Catch:{ all -> 0x018a }
            r5 = 5
            r0.label = r5     // Catch:{ all -> 0x018a }
            java.lang.Object r5 = r8.o0000O(r9, r0)     // Catch:{ all -> 0x018a }
            if (r5 != r1) goto L_0x00f4
            return r1
        L_0x00f4:
            oOOO0O0O.ooo0o.BsUTWEAMAI r5 = r8.joining
            if (r5 == 0) goto L_0x0150
            r8.oo000o()
            oOOO0O0O.ooo0o.BsUTWEAMAI r9 = r8.joining
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r9)
            java.lang.Object r2 = r8._state
            oOOO0O0O.ooo0o.OooO0oO r2 = (oOOO0O0O.ooo0o.C10005OooO0oO) r2
            oOOO0O0O.ooo0o.OooO0o0 r5 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r2 != r5) goto L_0x011d
            io.ktor.utils.io.HISPj7KHQ7 r8 = r9.DxDJysLV5r()
            byte r9 = (byte) r10
            r0.L$0 = r4
            r0.L$1 = r4
            r0.L$2 = r4
            r10 = 6
            r0.label = r10
            java.lang.Object r8 = r8.cWbN6pumKk(r9, r0)
            if (r8 != r1) goto L_0x01c6
            return r1
        L_0x011d:
            r2 = r9
            r9 = r8
            r8 = r10
        L_0x0120:
            java.lang.Object r10 = r9._state
            oOOO0O0O.ooo0o.OooO0oO r10 = (oOOO0O0O.ooo0o.C10005OooO0oO) r10
            oOOO0O0O.ooo0o.OooO0o0 r5 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r10 != r5) goto L_0x013d
            io.ktor.utils.io.HISPj7KHQ7 r9 = r2.DxDJysLV5r()
            byte r8 = (byte) r8
            r0.L$0 = r4
            r0.L$1 = r4
            r0.L$2 = r4
            r10 = 7
            r0.label = r10
            java.lang.Object r8 = r9.cWbN6pumKk(r8, r0)
            if (r8 != r1) goto L_0x01c6
            return r1
        L_0x013d:
            r0.L$0 = r2
            r0.L$1 = r9
            r0.L$2 = r4
            r0.B$0 = r8
            r10 = 8
            r0.label = r10
            java.lang.Object r10 = r9.o0000O(r3, r0)
            if (r10 != r1) goto L_0x0120
            return r1
        L_0x0150:
            boolean r5 = r6.OooO0OO(r9)
            if (r5 != 0) goto L_0x0157
            goto L_0x00e0
        L_0x0157:
            r8.OoooO0O(r9, r2)
            int r0 = r2.remaining()
            if (r0 >= r9) goto L_0x016f
            int r0 = r2.capacity()
            r2.limit(r0)
            byte r10 = (byte) r10
            r2.put(r10)
            r8.Oooo00o(r2)
            goto L_0x0173
        L_0x016f:
            byte r10 = (byte) r10
            r2.put(r10)
        L_0x0173:
            r8.Oooo00O(r2, r6, r9)
            boolean r9 = r6.BsUTWEAMAI()
            if (r9 != 0) goto L_0x0180
            boolean r9 = r8.autoFlush
            if (r9 == 0) goto L_0x0183
        L_0x0180:
            r8.Oooo0oO(r3)
        L_0x0183:
            r8.oo000o()
            r8.o0O0O00()
            goto L_0x01c6
        L_0x018a:
            r9 = move-exception
            r5 = r8
            r8 = r9
        L_0x018d:
            r5.oo000o()
            r5.o0O0O00()
            throw r8
        L_0x0194:
            r8.OoooO0O(r3, r10)
            int r0 = r10.remaining()
            if (r0 >= r3) goto L_0x01ac
            int r0 = r10.capacity()
            r10.limit(r0)
            byte r9 = (byte) r9
            r10.put(r9)
            r8.Oooo00o(r10)
            goto L_0x01b0
        L_0x01ac:
            byte r9 = (byte) r9
            r10.put(r9)
        L_0x01b0:
            r8.Oooo00O(r10, r2, r3)
            boolean r9 = r2.BsUTWEAMAI()
            if (r9 != 0) goto L_0x01bd
            boolean r9 = r8.autoFlush
            if (r9 == 0) goto L_0x01c0
        L_0x01bd:
            r8.Oooo0oO(r3)
        L_0x01c0:
            r8.oo000o()
            r8.o0O0O00()
        L_0x01c6:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o00000oO(io.ktor.utils.io.HISPj7KHQ7, byte, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00ab, code lost:
        if (((oOOO0O0O.ooo0o.C10005OooO0oO) r10._state) != oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV) goto L_0x00bf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00ad, code lost:
        r10 = r2.DxDJysLV5r();
        r0.L$0 = null;
        r0.L$1 = null;
        r0.label = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00bc, code lost:
        if (r10.OooO0oO(r11, r0) != r1) goto L_0x01be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00be, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00bf, code lost:
        r0.L$0 = r2;
        r0.L$1 = r10;
        r0.J$0 = r11;
        r0.label = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00cc, code lost:
        if (r10.o0000O(1, r0) != r1) goto L_0x00a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00ce, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:?, code lost:
        r0.L$0 = r7;
        r0.L$1 = r10;
        r0.L$2 = r2;
        r0.J$0 = r12;
        r0.I$0 = r11;
        r0.label = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00f0, code lost:
        if (r10.o0000O(r11, r0) != r1) goto L_0x00f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00f2, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00f5, code lost:
        if (r10.joining == null) goto L_0x014c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00f7, code lost:
        r10.oo000o();
        r11 = r10.joining;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0105, code lost:
        if (((oOOO0O0O.ooo0o.C10005OooO0oO) r10._state) != oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV) goto L_0x011b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0107, code lost:
        r10 = r11.DxDJysLV5r();
        r0.L$0 = null;
        r0.L$1 = null;
        r0.L$2 = null;
        r0.label = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0118, code lost:
        if (r10.OooO0oO(r12, r0) != r1) goto L_0x01be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x011a, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x011b, code lost:
        r2 = r11;
        r8 = r12;
        r12 = r10;
        r10 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0125, code lost:
        if (((oOOO0O0O.ooo0o.C10005OooO0oO) r12._state) != oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV) goto L_0x013b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0127, code lost:
        r12 = r2.DxDJysLV5r();
        r0.L$0 = null;
        r0.L$1 = null;
        r0.L$2 = null;
        r0.label = 7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0138, code lost:
        if (r12.OooO0oO(r10, r0) != r1) goto L_0x01be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x013a, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x013b, code lost:
        r0.L$0 = r2;
        r0.L$1 = r12;
        r0.L$2 = null;
        r0.J$0 = r10;
        r0.label = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0149, code lost:
        if (r12.o0000O(1, r0) != r1) goto L_0x011f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x014b, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0150, code lost:
        if (r7.OooO0OO(r11) != false) goto L_0x0153;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0153, code lost:
        r10.OoooO0O(r11, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x015a, code lost:
        if (r2.remaining() >= r11) goto L_0x016a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x015c, code lost:
        r2.limit(r2.capacity());
        r2.putLong(r12);
        r10.Oooo00o(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x016a, code lost:
        r2.putLong(r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x016d, code lost:
        r10.Oooo00O(r2, r7, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0174, code lost:
        if (r7.BsUTWEAMAI() != false) goto L_0x017a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0178, code lost:
        if (r10.autoFlush == false) goto L_0x017d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x017a, code lost:
        r10.Oooo0oO(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x017d, code lost:
        r10.oo000o();
        r10.o0O0O00();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0184, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0185, code lost:
        r6 = r10;
        r10 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01c0, code lost:
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object o0000O0(io.ktor.utils.io.HISPj7KHQ7 r10, long r11, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r13) {
        /*
            boolean r0 = r13 instanceof io.ktor.utils.io.ByteBufferChannel$writeLong$1
            if (r0 == 0) goto L_0x0013
            r0 = r13
            io.ktor.utils.io.ByteBufferChannel$writeLong$1 r0 = (io.ktor.utils.io.ByteBufferChannel$writeLong$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$writeLong$1 r0 = new io.ktor.utils.io.ByteBufferChannel$writeLong$1
            r0.<init>(r10, r13)
        L_0x0018:
            java.lang.Object r13 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 8
            r4 = 1
            r5 = 0
            switch(r2) {
                case 0: goto L_0x006d;
                case 1: goto L_0x0068;
                case 2: goto L_0x0068;
                case 3: goto L_0x0068;
                case 4: goto L_0x0057;
                case 5: goto L_0x003c;
                case 6: goto L_0x0068;
                case 7: goto L_0x0068;
                case 8: goto L_0x002d;
                default: goto L_0x0025;
            }
        L_0x0025:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x002d:
            long r10 = r0.J$0
            java.lang.Object r12 = r0.L$1
            io.ktor.utils.io.HISPj7KHQ7 r12 = (io.ktor.utils.io.HISPj7KHQ7) r12
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.ooo0o.BsUTWEAMAI r2 = (oOOO0O0O.ooo0o.BsUTWEAMAI) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x011f
        L_0x003c:
            int r10 = r0.I$0
            long r11 = r0.J$0
            java.lang.Object r2 = r0.L$2
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            java.lang.Object r6 = r0.L$1
            io.ktor.utils.io.HISPj7KHQ7 r6 = (io.ktor.utils.io.HISPj7KHQ7) r6
            java.lang.Object r7 = r0.L$0
            oOOO0O0O.ooo0o.OooO r7 = (oOOO0O0O.ooo0o.OooO) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)     // Catch:{ all -> 0x0054 }
            r12 = r11
            r11 = r10
            r10 = r6
            goto L_0x00f3
        L_0x0054:
            r10 = move-exception
            goto L_0x0187
        L_0x0057:
            long r10 = r0.J$0
            java.lang.Object r12 = r0.L$1
            io.ktor.utils.io.HISPj7KHQ7 r12 = (io.ktor.utils.io.HISPj7KHQ7) r12
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.ooo0o.BsUTWEAMAI r2 = (oOOO0O0O.ooo0o.BsUTWEAMAI) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            r8 = r10
            r10 = r12
            r11 = r8
            goto L_0x00a5
        L_0x0068:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x01be
        L_0x006d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            oOOO0O0O.ooo0o.BsUTWEAMAI r13 = r10.joining
            if (r13 == 0) goto L_0x0083
            io.ktor.utils.io.HISPj7KHQ7 r13 = o00o0O(r10, r13)
            if (r13 == 0) goto L_0x0083
            r0.label = r4
            java.lang.Object r10 = r13.OooO0oO(r11, r0)
            if (r10 != r1) goto L_0x01be
            return r1
        L_0x0083:
            java.nio.ByteBuffer r13 = r10.o0ooOoO()
            if (r13 != 0) goto L_0x00cf
            oOOO0O0O.ooo0o.BsUTWEAMAI r13 = r10.joining
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r13)
            java.lang.Object r2 = r10._state
            oOOO0O0O.ooo0o.OooO0oO r2 = (oOOO0O0O.ooo0o.C10005OooO0oO) r2
            oOOO0O0O.ooo0o.OooO0o0 r3 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r2 != r3) goto L_0x00a4
            io.ktor.utils.io.HISPj7KHQ7 r10 = r13.DxDJysLV5r()
            r13 = 2
            r0.label = r13
            java.lang.Object r10 = r10.OooO0oO(r11, r0)
            if (r10 != r1) goto L_0x01be
            return r1
        L_0x00a4:
            r2 = r13
        L_0x00a5:
            java.lang.Object r13 = r10._state
            oOOO0O0O.ooo0o.OooO0oO r13 = (oOOO0O0O.ooo0o.C10005OooO0oO) r13
            oOOO0O0O.ooo0o.OooO0o0 r3 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r13 != r3) goto L_0x00bf
            io.ktor.utils.io.HISPj7KHQ7 r10 = r2.DxDJysLV5r()
            r0.L$0 = r5
            r0.L$1 = r5
            r13 = 3
            r0.label = r13
            java.lang.Object r10 = r10.OooO0oO(r11, r0)
            if (r10 != r1) goto L_0x01be
            return r1
        L_0x00bf:
            r0.L$0 = r2
            r0.L$1 = r10
            r0.J$0 = r11
            r13 = 4
            r0.label = r13
            java.lang.Object r13 = r10.o0000O(r4, r0)
            if (r13 != r1) goto L_0x00a5
            return r1
        L_0x00cf:
            java.lang.Object r2 = r10._state
            oOOO0O0O.ooo0o.OooO0oO r2 = (oOOO0O0O.ooo0o.C10005OooO0oO) r2
            oOOO0O0O.ooo0o.OooO r2 = r2.Wja3o2vx62
            boolean r6 = r2.OooO0OO(r3)
            if (r6 != 0) goto L_0x018e
            r7 = r2
            r2 = r13
            r12 = r11
            r11 = r3
        L_0x00df:
            r0.L$0 = r7     // Catch:{ all -> 0x0184 }
            r0.L$1 = r10     // Catch:{ all -> 0x0184 }
            r0.L$2 = r2     // Catch:{ all -> 0x0184 }
            r0.J$0 = r12     // Catch:{ all -> 0x0184 }
            r0.I$0 = r11     // Catch:{ all -> 0x0184 }
            r6 = 5
            r0.label = r6     // Catch:{ all -> 0x0184 }
            java.lang.Object r6 = r10.o0000O(r11, r0)     // Catch:{ all -> 0x0184 }
            if (r6 != r1) goto L_0x00f3
            return r1
        L_0x00f3:
            oOOO0O0O.ooo0o.BsUTWEAMAI r6 = r10.joining
            if (r6 == 0) goto L_0x014c
            r10.oo000o()
            oOOO0O0O.ooo0o.BsUTWEAMAI r11 = r10.joining
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r11)
            java.lang.Object r2 = r10._state
            oOOO0O0O.ooo0o.OooO0oO r2 = (oOOO0O0O.ooo0o.C10005OooO0oO) r2
            oOOO0O0O.ooo0o.OooO0o0 r6 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r2 != r6) goto L_0x011b
            io.ktor.utils.io.HISPj7KHQ7 r10 = r11.DxDJysLV5r()
            r0.L$0 = r5
            r0.L$1 = r5
            r0.L$2 = r5
            r11 = 6
            r0.label = r11
            java.lang.Object r10 = r10.OooO0oO(r12, r0)
            if (r10 != r1) goto L_0x01be
            return r1
        L_0x011b:
            r2 = r11
            r8 = r12
            r12 = r10
            r10 = r8
        L_0x011f:
            java.lang.Object r13 = r12._state
            oOOO0O0O.ooo0o.OooO0oO r13 = (oOOO0O0O.ooo0o.C10005OooO0oO) r13
            oOOO0O0O.ooo0o.OooO0o0 r6 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r13 != r6) goto L_0x013b
            io.ktor.utils.io.HISPj7KHQ7 r12 = r2.DxDJysLV5r()
            r0.L$0 = r5
            r0.L$1 = r5
            r0.L$2 = r5
            r13 = 7
            r0.label = r13
            java.lang.Object r10 = r12.OooO0oO(r10, r0)
            if (r10 != r1) goto L_0x01be
            return r1
        L_0x013b:
            r0.L$0 = r2
            r0.L$1 = r12
            r0.L$2 = r5
            r0.J$0 = r10
            r0.label = r3
            java.lang.Object r13 = r12.o0000O(r4, r0)
            if (r13 != r1) goto L_0x011f
            return r1
        L_0x014c:
            boolean r6 = r7.OooO0OO(r11)
            if (r6 != 0) goto L_0x0153
            goto L_0x00df
        L_0x0153:
            r10.OoooO0O(r11, r2)
            int r0 = r2.remaining()
            if (r0 >= r11) goto L_0x016a
            int r0 = r2.capacity()
            r2.limit(r0)
            r2.putLong(r12)
            r10.Oooo00o(r2)
            goto L_0x016d
        L_0x016a:
            r2.putLong(r12)
        L_0x016d:
            r10.Oooo00O(r2, r7, r11)
            boolean r11 = r7.BsUTWEAMAI()
            if (r11 != 0) goto L_0x017a
            boolean r11 = r10.autoFlush
            if (r11 == 0) goto L_0x017d
        L_0x017a:
            r10.Oooo0oO(r4)
        L_0x017d:
            r10.oo000o()
            r10.o0O0O00()
            goto L_0x01be
        L_0x0184:
            r11 = move-exception
            r6 = r10
            r10 = r11
        L_0x0187:
            r6.oo000o()
            r6.o0O0O00()
            throw r10
        L_0x018e:
            r10.OoooO0O(r3, r13)
            int r0 = r13.remaining()
            if (r0 >= r3) goto L_0x01a5
            int r0 = r13.capacity()
            r13.limit(r0)
            r13.putLong(r11)
            r10.Oooo00o(r13)
            goto L_0x01a8
        L_0x01a5:
            r13.putLong(r11)
        L_0x01a8:
            r10.Oooo00O(r13, r2, r3)
            boolean r11 = r2.BsUTWEAMAI()
            if (r11 != 0) goto L_0x01b5
            boolean r11 = r10.autoFlush
            if (r11 == 0) goto L_0x01b8
        L_0x01b5:
            r10.Oooo0oO(r4)
        L_0x01b8:
            r10.oo000o()
            r10.o0O0O00()
        L_0x01be:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o0000O0(io.ktor.utils.io.HISPj7KHQ7, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object o0000OOO(kotlin.jvm.functions.Function2 r5, io.ktor.utils.io.HISPj7KHQ7 r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            boolean r0 = r7 instanceof io.ktor.utils.io.ByteBufferChannel$writeSuspendSession$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            io.ktor.utils.io.ByteBufferChannel$writeSuspendSession$1 r0 = (io.ktor.utils.io.ByteBufferChannel$writeSuspendSession$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$writeSuspendSession$1 r0 = new io.ktor.utils.io.ByteBufferChannel$writeSuspendSession$1
            r0.<init>(r6, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r5 = r0.L$0
            io.ktor.utils.io.internal.eyd3OXAZgV r5 = (io.ktor.utils.io.internal.eyd3OXAZgV) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)     // Catch:{ all -> 0x002b }
            goto L_0x0049
        L_0x002b:
            r6 = move-exception
            goto L_0x0053
        L_0x002d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            io.ktor.utils.io.internal.eyd3OXAZgV r6 = r6.writeSession
            r6.DxDJysLV5r()
            r0.L$0 = r6     // Catch:{ all -> 0x004f }
            r0.label = r3     // Catch:{ all -> 0x004f }
            java.lang.Object r5 = r5.invoke(r6, r0)     // Catch:{ all -> 0x004f }
            if (r5 != r1) goto L_0x0048
            return r1
        L_0x0048:
            r5 = r6
        L_0x0049:
            r5.BsUTWEAMAI()
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L_0x004f:
            r5 = move-exception
            r4 = r6
            r6 = r5
            r5 = r4
        L_0x0053:
            r5.BsUTWEAMAI()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o0000OOO(kotlin.jvm.functions.Function2, io.ktor.utils.io.HISPj7KHQ7, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00ad, code lost:
        if (((oOOO0O0O.ooo0o.C10005OooO0oO) r8._state) != oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV) goto L_0x00c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00af, code lost:
        r8 = r2.DxDJysLV5r();
        r0.L$0 = null;
        r0.L$1 = null;
        r0.label = 3;
        r8.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00c1, code lost:
        if (o0000oO(r8, r9, r0) != r1) goto L_0x01c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00c3, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00c4, code lost:
        r0.L$0 = r2;
        r0.L$1 = r8;
        r0.I$0 = r9;
        r0.label = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00d0, code lost:
        if (r8.o0000O(1, r0) != r1) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00d2, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:?, code lost:
        r0.L$0 = r6;
        r0.L$1 = r8;
        r0.L$2 = r2;
        r0.I$0 = r9;
        r0.I$1 = r3;
        r0.label = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00f2, code lost:
        if (r8.o0000O(r3, r0) != r1) goto L_0x00f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00f4, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00f7, code lost:
        if (r8.joining == null) goto L_0x0156;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00f9, code lost:
        r8.oo000o();
        r10 = r8.joining;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0107, code lost:
        if (((oOOO0O0O.ooo0o.C10005OooO0oO) r8._state) != oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV) goto L_0x0120;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0109, code lost:
        r8 = r10.DxDJysLV5r();
        r0.L$0 = null;
        r0.L$1 = null;
        r0.L$2 = null;
        r0.label = 6;
        r8.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x011d, code lost:
        if (o0000oO(r8, r9, r0) != r1) goto L_0x01c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x011f, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0120, code lost:
        r2 = r10;
        r7 = r9;
        r9 = r8;
        r8 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x012a, code lost:
        if (((oOOO0O0O.ooo0o.C10005OooO0oO) r9._state) != oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV) goto L_0x0143;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x012c, code lost:
        r9 = r2.DxDJysLV5r();
        r0.L$0 = null;
        r0.L$1 = null;
        r0.L$2 = null;
        r0.label = 7;
        r9.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0140, code lost:
        if (o0000oO(r9, r8, r0) != r1) goto L_0x01c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0142, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0143, code lost:
        r0.L$0 = r2;
        r0.L$1 = r9;
        r0.L$2 = null;
        r0.I$0 = r8;
        r0.label = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0153, code lost:
        if (r9.o0000O(1, r0) != r1) goto L_0x0124;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0155, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x015a, code lost:
        if (r6.OooO0OO(r3) != false) goto L_0x015d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x015d, code lost:
        r8.OoooO0O(r3, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0164, code lost:
        if (r2.remaining() >= r3) goto L_0x0174;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0166, code lost:
        r2.limit(r2.capacity());
        r2.putInt(r9);
        r8.Oooo00o(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0174, code lost:
        r2.putInt(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0177, code lost:
        r8.Oooo00O(r2, r6, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x017e, code lost:
        if (r6.BsUTWEAMAI() != false) goto L_0x0184;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0182, code lost:
        if (r8.autoFlush == false) goto L_0x0187;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0184, code lost:
        r8.Oooo0oO(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0187, code lost:
        r8.oo000o();
        r8.o0O0O00();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x018e, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x018f, code lost:
        r3 = r8;
        r8 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01ca, code lost:
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object o0000oO(io.ktor.utils.io.HISPj7KHQ7 r8, int r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            boolean r0 = r10 instanceof io.ktor.utils.io.ByteBufferChannel$writeInt$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            io.ktor.utils.io.ByteBufferChannel$writeInt$1 r0 = (io.ktor.utils.io.ByteBufferChannel$writeInt$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$writeInt$1 r0 = new io.ktor.utils.io.ByteBufferChannel$writeInt$1
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 4
            r4 = 1
            r5 = 0
            switch(r2) {
                case 0: goto L_0x006c;
                case 1: goto L_0x0067;
                case 2: goto L_0x0067;
                case 3: goto L_0x0067;
                case 4: goto L_0x0056;
                case 5: goto L_0x003b;
                case 6: goto L_0x0067;
                case 7: goto L_0x0067;
                case 8: goto L_0x002c;
                default: goto L_0x0024;
            }
        L_0x0024:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x002c:
            int r8 = r0.I$0
            java.lang.Object r9 = r0.L$1
            io.ktor.utils.io.HISPj7KHQ7 r9 = (io.ktor.utils.io.HISPj7KHQ7) r9
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.ooo0o.BsUTWEAMAI r2 = (oOOO0O0O.ooo0o.BsUTWEAMAI) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x0124
        L_0x003b:
            int r8 = r0.I$1
            int r9 = r0.I$0
            java.lang.Object r2 = r0.L$2
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            java.lang.Object r3 = r0.L$1
            io.ktor.utils.io.HISPj7KHQ7 r3 = (io.ktor.utils.io.HISPj7KHQ7) r3
            java.lang.Object r6 = r0.L$0
            oOOO0O0O.ooo0o.OooO r6 = (oOOO0O0O.ooo0o.OooO) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x0053 }
            r7 = r3
            r3 = r8
            r8 = r7
            goto L_0x00f5
        L_0x0053:
            r8 = move-exception
            goto L_0x0191
        L_0x0056:
            int r8 = r0.I$0
            java.lang.Object r9 = r0.L$1
            io.ktor.utils.io.HISPj7KHQ7 r9 = (io.ktor.utils.io.HISPj7KHQ7) r9
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.ooo0o.BsUTWEAMAI r2 = (oOOO0O0O.ooo0o.BsUTWEAMAI) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r7 = r9
            r9 = r8
            r8 = r7
            goto L_0x00a7
        L_0x0067:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x01c8
        L_0x006c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            oOOO0O0O.ooo0o.BsUTWEAMAI r10 = r8.joining
            if (r10 == 0) goto L_0x0082
            io.ktor.utils.io.HISPj7KHQ7 r10 = o00o0O(r8, r10)
            if (r10 == 0) goto L_0x0082
            r0.label = r4
            java.lang.Object r8 = o0000oO(r10, r9, r0)
            if (r8 != r1) goto L_0x01c8
            return r1
        L_0x0082:
            java.nio.ByteBuffer r10 = r8.o0ooOoO()
            if (r10 != 0) goto L_0x00d3
            oOOO0O0O.ooo0o.BsUTWEAMAI r10 = r8.joining
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r10)
            java.lang.Object r2 = r8._state
            oOOO0O0O.ooo0o.OooO0oO r2 = (oOOO0O0O.ooo0o.C10005OooO0oO) r2
            oOOO0O0O.ooo0o.OooO0o0 r6 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r2 != r6) goto L_0x00a6
            io.ktor.utils.io.HISPj7KHQ7 r8 = r10.DxDJysLV5r()
            r10 = 2
            r0.label = r10
            r8.getClass()
            java.lang.Object r8 = o0000oO(r8, r9, r0)
            if (r8 != r1) goto L_0x01c8
            return r1
        L_0x00a6:
            r2 = r10
        L_0x00a7:
            java.lang.Object r10 = r8._state
            oOOO0O0O.ooo0o.OooO0oO r10 = (oOOO0O0O.ooo0o.C10005OooO0oO) r10
            oOOO0O0O.ooo0o.OooO0o0 r6 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r10 != r6) goto L_0x00c4
            io.ktor.utils.io.HISPj7KHQ7 r8 = r2.DxDJysLV5r()
            r0.L$0 = r5
            r0.L$1 = r5
            r10 = 3
            r0.label = r10
            r8.getClass()
            java.lang.Object r8 = o0000oO(r8, r9, r0)
            if (r8 != r1) goto L_0x01c8
            return r1
        L_0x00c4:
            r0.L$0 = r2
            r0.L$1 = r8
            r0.I$0 = r9
            r0.label = r3
            java.lang.Object r10 = r8.o0000O(r4, r0)
            if (r10 != r1) goto L_0x00a7
            return r1
        L_0x00d3:
            java.lang.Object r2 = r8._state
            oOOO0O0O.ooo0o.OooO0oO r2 = (oOOO0O0O.ooo0o.C10005OooO0oO) r2
            oOOO0O0O.ooo0o.OooO r2 = r2.Wja3o2vx62
            boolean r6 = r2.OooO0OO(r3)
            if (r6 != 0) goto L_0x0198
            r6 = r2
            r2 = r10
        L_0x00e1:
            r0.L$0 = r6     // Catch:{ all -> 0x018e }
            r0.L$1 = r8     // Catch:{ all -> 0x018e }
            r0.L$2 = r2     // Catch:{ all -> 0x018e }
            r0.I$0 = r9     // Catch:{ all -> 0x018e }
            r0.I$1 = r3     // Catch:{ all -> 0x018e }
            r10 = 5
            r0.label = r10     // Catch:{ all -> 0x018e }
            java.lang.Object r10 = r8.o0000O(r3, r0)     // Catch:{ all -> 0x018e }
            if (r10 != r1) goto L_0x00f5
            return r1
        L_0x00f5:
            oOOO0O0O.ooo0o.BsUTWEAMAI r10 = r8.joining
            if (r10 == 0) goto L_0x0156
            r8.oo000o()
            oOOO0O0O.ooo0o.BsUTWEAMAI r10 = r8.joining
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r10)
            java.lang.Object r2 = r8._state
            oOOO0O0O.ooo0o.OooO0oO r2 = (oOOO0O0O.ooo0o.C10005OooO0oO) r2
            oOOO0O0O.ooo0o.OooO0o0 r3 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r2 != r3) goto L_0x0120
            io.ktor.utils.io.HISPj7KHQ7 r8 = r10.DxDJysLV5r()
            r0.L$0 = r5
            r0.L$1 = r5
            r0.L$2 = r5
            r10 = 6
            r0.label = r10
            r8.getClass()
            java.lang.Object r8 = o0000oO(r8, r9, r0)
            if (r8 != r1) goto L_0x01c8
            return r1
        L_0x0120:
            r2 = r10
            r7 = r9
            r9 = r8
            r8 = r7
        L_0x0124:
            java.lang.Object r10 = r9._state
            oOOO0O0O.ooo0o.OooO0oO r10 = (oOOO0O0O.ooo0o.C10005OooO0oO) r10
            oOOO0O0O.ooo0o.OooO0o0 r3 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r10 != r3) goto L_0x0143
            io.ktor.utils.io.HISPj7KHQ7 r9 = r2.DxDJysLV5r()
            r0.L$0 = r5
            r0.L$1 = r5
            r0.L$2 = r5
            r10 = 7
            r0.label = r10
            r9.getClass()
            java.lang.Object r8 = o0000oO(r9, r8, r0)
            if (r8 != r1) goto L_0x01c8
            return r1
        L_0x0143:
            r0.L$0 = r2
            r0.L$1 = r9
            r0.L$2 = r5
            r0.I$0 = r8
            r10 = 8
            r0.label = r10
            java.lang.Object r10 = r9.o0000O(r4, r0)
            if (r10 != r1) goto L_0x0124
            return r1
        L_0x0156:
            boolean r10 = r6.OooO0OO(r3)
            if (r10 != 0) goto L_0x015d
            goto L_0x00e1
        L_0x015d:
            r8.OoooO0O(r3, r2)
            int r10 = r2.remaining()
            if (r10 >= r3) goto L_0x0174
            int r10 = r2.capacity()
            r2.limit(r10)
            r2.putInt(r9)
            r8.Oooo00o(r2)
            goto L_0x0177
        L_0x0174:
            r2.putInt(r9)
        L_0x0177:
            r8.Oooo00O(r2, r6, r3)
            boolean r9 = r6.BsUTWEAMAI()
            if (r9 != 0) goto L_0x0184
            boolean r9 = r8.autoFlush
            if (r9 == 0) goto L_0x0187
        L_0x0184:
            r8.Oooo0oO(r4)
        L_0x0187:
            r8.oo000o()
            r8.o0O0O00()
            goto L_0x01c8
        L_0x018e:
            r9 = move-exception
            r3 = r8
            r8 = r9
        L_0x0191:
            r3.oo000o()
            r3.o0O0O00()
            throw r8
        L_0x0198:
            r8.OoooO0O(r3, r10)
            int r0 = r10.remaining()
            if (r0 >= r3) goto L_0x01af
            int r0 = r10.capacity()
            r10.limit(r0)
            r10.putInt(r9)
            r8.Oooo00o(r10)
            goto L_0x01b2
        L_0x01af:
            r10.putInt(r9)
        L_0x01b2:
            r8.Oooo00O(r10, r2, r3)
            boolean r9 = r2.BsUTWEAMAI()
            if (r9 != 0) goto L_0x01bf
            boolean r9 = r8.autoFlush
            if (r9 == 0) goto L_0x01c2
        L_0x01bf:
            r8.Oooo0oO(r4)
        L_0x01c2:
            r8.oo000o()
            r8.o0O0O00()
        L_0x01c8:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o0000oO(io.ktor.utils.io.HISPj7KHQ7, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00ab, code lost:
        if (((oOOO0O0O.ooo0o.C10005OooO0oO) r8._state) != oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV) goto L_0x00c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00ad, code lost:
        r0.L$0 = null;
        r0.L$1 = null;
        r0.label = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00bd, code lost:
        if (r2.DxDJysLV5r().R7N8DF4OVS((short) r9, r0) != r1) goto L_0x01c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00bf, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00c0, code lost:
        r0.L$0 = r2;
        r0.L$1 = r8;
        r0.S$0 = r9;
        r0.label = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00cd, code lost:
        if (r8.o0000O(1, r0) != r1) goto L_0x00a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00cf, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:?, code lost:
        r0.L$0 = r6;
        r0.L$1 = r8;
        r0.L$2 = r10;
        r0.S$0 = r9;
        r0.I$0 = r2;
        r0.label = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00ee, code lost:
        if (r8.o0000O(r2, r0) != r1) goto L_0x00f1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00f0, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00f3, code lost:
        if (r8.joining == null) goto L_0x014e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00f5, code lost:
        r8.oo000o();
        r10 = r8.joining;
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0103, code lost:
        if (((oOOO0O0O.ooo0o.C10005OooO0oO) r8._state) != oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV) goto L_0x011a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0105, code lost:
        r0.L$0 = null;
        r0.L$1 = null;
        r0.L$2 = null;
        r0.label = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0117, code lost:
        if (r10.DxDJysLV5r().R7N8DF4OVS((short) r9, r0) != r1) goto L_0x01c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0119, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x011a, code lost:
        r2 = r10;
        r7 = r9;
        r9 = r8;
        r8 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0124, code lost:
        if (((oOOO0O0O.ooo0o.C10005OooO0oO) r9._state) != oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV) goto L_0x013b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0126, code lost:
        r0.L$0 = null;
        r0.L$1 = null;
        r0.L$2 = null;
        r0.label = 7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0138, code lost:
        if (r2.DxDJysLV5r().R7N8DF4OVS((short) r8, r0) != r1) goto L_0x01c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x013a, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x013b, code lost:
        r0.L$0 = r2;
        r0.L$1 = r9;
        r0.L$2 = null;
        r0.S$0 = r8;
        r0.label = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x014b, code lost:
        if (r9.o0000O(1, r0) != r1) goto L_0x011e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x014d, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0152, code lost:
        if (r6.OooO0OO(r2) != false) goto L_0x0155;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0155, code lost:
        r8.OoooO0O(r2, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x015c, code lost:
        if (r10.remaining() >= r2) goto L_0x016d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x015e, code lost:
        r10.limit(r10.capacity());
        r10.putShort((short) r9);
        r8.Oooo00o(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x016d, code lost:
        r10.putShort((short) r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0171, code lost:
        r8.Oooo00O(r10, r6, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0178, code lost:
        if (r6.BsUTWEAMAI() != false) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x017c, code lost:
        if (r8.autoFlush == false) goto L_0x0181;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x017e, code lost:
        r8.Oooo0oO(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0181, code lost:
        r8.oo000o();
        r8.o0O0O00();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0188, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0189, code lost:
        r5 = r8;
        r8 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01c6, code lost:
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object o000OO(io.ktor.utils.io.HISPj7KHQ7 r8, short r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            boolean r0 = r10 instanceof io.ktor.utils.io.ByteBufferChannel$writeShort$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            io.ktor.utils.io.ByteBufferChannel$writeShort$1 r0 = (io.ktor.utils.io.ByteBufferChannel$writeShort$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$writeShort$1 r0 = new io.ktor.utils.io.ByteBufferChannel$writeShort$1
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            switch(r2) {
                case 0: goto L_0x006b;
                case 1: goto L_0x0066;
                case 2: goto L_0x0066;
                case 3: goto L_0x0066;
                case 4: goto L_0x0055;
                case 5: goto L_0x003a;
                case 6: goto L_0x0066;
                case 7: goto L_0x0066;
                case 8: goto L_0x002b;
                default: goto L_0x0023;
            }
        L_0x0023:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x002b:
            short r8 = r0.S$0
            java.lang.Object r9 = r0.L$1
            io.ktor.utils.io.HISPj7KHQ7 r9 = (io.ktor.utils.io.HISPj7KHQ7) r9
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.ooo0o.BsUTWEAMAI r2 = (oOOO0O0O.ooo0o.BsUTWEAMAI) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x011e
        L_0x003a:
            int r8 = r0.I$0
            short r9 = r0.S$0
            java.lang.Object r2 = r0.L$2
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            java.lang.Object r5 = r0.L$1
            io.ktor.utils.io.HISPj7KHQ7 r5 = (io.ktor.utils.io.HISPj7KHQ7) r5
            java.lang.Object r6 = r0.L$0
            oOOO0O0O.ooo0o.OooO r6 = (oOOO0O0O.ooo0o.OooO) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x0052 }
            r10 = r2
            r2 = r8
            r8 = r5
            goto L_0x00f1
        L_0x0052:
            r8 = move-exception
            goto L_0x018b
        L_0x0055:
            short r8 = r0.S$0
            java.lang.Object r9 = r0.L$1
            io.ktor.utils.io.HISPj7KHQ7 r9 = (io.ktor.utils.io.HISPj7KHQ7) r9
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.ooo0o.BsUTWEAMAI r2 = (oOOO0O0O.ooo0o.BsUTWEAMAI) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r7 = r9
            r9 = r8
            r8 = r7
            goto L_0x00a5
        L_0x0066:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x01c4
        L_0x006b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            oOOO0O0O.ooo0o.BsUTWEAMAI r10 = r8.joining
            if (r10 == 0) goto L_0x0082
            io.ktor.utils.io.HISPj7KHQ7 r10 = o00o0O(r8, r10)
            if (r10 == 0) goto L_0x0082
            short r8 = (short) r9
            r0.label = r3
            java.lang.Object r8 = r10.R7N8DF4OVS(r8, r0)
            if (r8 != r1) goto L_0x01c4
            return r1
        L_0x0082:
            java.nio.ByteBuffer r10 = r8.o0ooOoO()
            r2 = 2
            if (r10 != 0) goto L_0x00d0
            oOOO0O0O.ooo0o.BsUTWEAMAI r10 = r8.joining
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r10)
            java.lang.Object r5 = r8._state
            oOOO0O0O.ooo0o.OooO0oO r5 = (oOOO0O0O.ooo0o.C10005OooO0oO) r5
            oOOO0O0O.ooo0o.OooO0o0 r6 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r5 != r6) goto L_0x00a4
            io.ktor.utils.io.HISPj7KHQ7 r8 = r10.DxDJysLV5r()
            short r9 = (short) r9
            r0.label = r2
            java.lang.Object r8 = r8.R7N8DF4OVS(r9, r0)
            if (r8 != r1) goto L_0x01c4
            return r1
        L_0x00a4:
            r2 = r10
        L_0x00a5:
            java.lang.Object r10 = r8._state
            oOOO0O0O.ooo0o.OooO0oO r10 = (oOOO0O0O.ooo0o.C10005OooO0oO) r10
            oOOO0O0O.ooo0o.OooO0o0 r5 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r10 != r5) goto L_0x00c0
            io.ktor.utils.io.HISPj7KHQ7 r8 = r2.DxDJysLV5r()
            short r9 = (short) r9
            r0.L$0 = r4
            r0.L$1 = r4
            r10 = 3
            r0.label = r10
            java.lang.Object r8 = r8.R7N8DF4OVS(r9, r0)
            if (r8 != r1) goto L_0x01c4
            return r1
        L_0x00c0:
            r0.L$0 = r2
            r0.L$1 = r8
            r0.S$0 = r9
            r10 = 4
            r0.label = r10
            java.lang.Object r10 = r8.o0000O(r3, r0)
            if (r10 != r1) goto L_0x00a5
            return r1
        L_0x00d0:
            java.lang.Object r5 = r8._state
            oOOO0O0O.ooo0o.OooO0oO r5 = (oOOO0O0O.ooo0o.C10005OooO0oO) r5
            oOOO0O0O.ooo0o.OooO r5 = r5.Wja3o2vx62
            boolean r6 = r5.OooO0OO(r2)
            if (r6 != 0) goto L_0x0192
            r6 = r5
        L_0x00dd:
            r0.L$0 = r6     // Catch:{ all -> 0x0188 }
            r0.L$1 = r8     // Catch:{ all -> 0x0188 }
            r0.L$2 = r10     // Catch:{ all -> 0x0188 }
            r0.S$0 = r9     // Catch:{ all -> 0x0188 }
            r0.I$0 = r2     // Catch:{ all -> 0x0188 }
            r5 = 5
            r0.label = r5     // Catch:{ all -> 0x0188 }
            java.lang.Object r5 = r8.o0000O(r2, r0)     // Catch:{ all -> 0x0188 }
            if (r5 != r1) goto L_0x00f1
            return r1
        L_0x00f1:
            oOOO0O0O.ooo0o.BsUTWEAMAI r5 = r8.joining
            if (r5 == 0) goto L_0x014e
            r8.oo000o()
            oOOO0O0O.ooo0o.BsUTWEAMAI r10 = r8.joining
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r10)
            java.lang.Object r2 = r8._state
            oOOO0O0O.ooo0o.OooO0oO r2 = (oOOO0O0O.ooo0o.C10005OooO0oO) r2
            oOOO0O0O.ooo0o.OooO0o0 r5 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r2 != r5) goto L_0x011a
            io.ktor.utils.io.HISPj7KHQ7 r8 = r10.DxDJysLV5r()
            short r9 = (short) r9
            r0.L$0 = r4
            r0.L$1 = r4
            r0.L$2 = r4
            r10 = 6
            r0.label = r10
            java.lang.Object r8 = r8.R7N8DF4OVS(r9, r0)
            if (r8 != r1) goto L_0x01c4
            return r1
        L_0x011a:
            r2 = r10
            r7 = r9
            r9 = r8
            r8 = r7
        L_0x011e:
            java.lang.Object r10 = r9._state
            oOOO0O0O.ooo0o.OooO0oO r10 = (oOOO0O0O.ooo0o.C10005OooO0oO) r10
            oOOO0O0O.ooo0o.OooO0o0 r5 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r10 != r5) goto L_0x013b
            io.ktor.utils.io.HISPj7KHQ7 r9 = r2.DxDJysLV5r()
            short r8 = (short) r8
            r0.L$0 = r4
            r0.L$1 = r4
            r0.L$2 = r4
            r10 = 7
            r0.label = r10
            java.lang.Object r8 = r9.R7N8DF4OVS(r8, r0)
            if (r8 != r1) goto L_0x01c4
            return r1
        L_0x013b:
            r0.L$0 = r2
            r0.L$1 = r9
            r0.L$2 = r4
            r0.S$0 = r8
            r10 = 8
            r0.label = r10
            java.lang.Object r10 = r9.o0000O(r3, r0)
            if (r10 != r1) goto L_0x011e
            return r1
        L_0x014e:
            boolean r5 = r6.OooO0OO(r2)
            if (r5 != 0) goto L_0x0155
            goto L_0x00dd
        L_0x0155:
            r8.OoooO0O(r2, r10)
            int r0 = r10.remaining()
            if (r0 >= r2) goto L_0x016d
            int r0 = r10.capacity()
            r10.limit(r0)
            short r9 = (short) r9
            r10.putShort(r9)
            r8.Oooo00o(r10)
            goto L_0x0171
        L_0x016d:
            short r9 = (short) r9
            r10.putShort(r9)
        L_0x0171:
            r8.Oooo00O(r10, r6, r2)
            boolean r9 = r6.BsUTWEAMAI()
            if (r9 != 0) goto L_0x017e
            boolean r9 = r8.autoFlush
            if (r9 == 0) goto L_0x0181
        L_0x017e:
            r8.Oooo0oO(r3)
        L_0x0181:
            r8.oo000o()
            r8.o0O0O00()
            goto L_0x01c4
        L_0x0188:
            r9 = move-exception
            r5 = r8
            r8 = r9
        L_0x018b:
            r5.oo000o()
            r5.o0O0O00()
            throw r8
        L_0x0192:
            r8.OoooO0O(r2, r10)
            int r0 = r10.remaining()
            if (r0 >= r2) goto L_0x01aa
            int r0 = r10.capacity()
            r10.limit(r0)
            short r9 = (short) r9
            r10.putShort(r9)
            r8.Oooo00o(r10)
            goto L_0x01ae
        L_0x01aa:
            short r9 = (short) r9
            r10.putShort(r9)
        L_0x01ae:
            r8.Oooo00O(r10, r5, r2)
            boolean r9 = r5.BsUTWEAMAI()
            if (r9 != 0) goto L_0x01bb
            boolean r9 = r8.autoFlush
            if (r9 == 0) goto L_0x01be
        L_0x01bb:
            r8.Oooo0oO(r3)
        L_0x01be:
            r8.oo000o()
            r8.o0O0O00()
        L_0x01c4:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o000OO(io.ktor.utils.io.HISPj7KHQ7, short, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static HISPj7KHQ7 o00o0O(HISPj7KHQ7 hISPj7KHQ7, BsUTWEAMAI bsUTWEAMAI) {
        while (((C10005OooO0oO) hISPj7KHQ7._state) == C10004OooO0o0.eyd3OXAZgV) {
            hISPj7KHQ7 = bsUTWEAMAI.DxDJysLV5r();
            bsUTWEAMAI = hISPj7KHQ7.joining;
            if (bsUTWEAMAI == null) {
                return hISPj7KHQ7;
            }
        }
        return null;
    }

    public static void o0ooOO0(int i, ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        byteBuffer.limit(byteBuffer.position() + i);
        int i2 = i - remaining;
        for (int i3 = 0; i3 < i2; i3++) {
            byteBuffer.put((byteBuffer.capacity() - 8) + i3, byteBuffer.get(i3));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0063 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object ooOO(io.ktor.utils.io.HISPj7KHQ7 r5, int r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            boolean r0 = r7 instanceof io.ktor.utils.io.ByteBufferChannel$readUTF8Line$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            io.ktor.utils.io.ByteBufferChannel$readUTF8Line$1 r0 = (io.ktor.utils.io.ByteBufferChannel$readUTF8Line$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$readUTF8Line$1 r0 = new io.ktor.utils.io.ByteBufferChannel$readUTF8Line$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r5 = r0.L$0
            java.lang.StringBuilder r5 = (java.lang.StringBuilder) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x005b
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r2 = r5._state
            oOOO0O0O.ooo0o.OooO0oO r2 = (oOOO0O0O.ooo0o.C10005OooO0oO) r2
            oOOO0O0O.ooo0o.OooO0o0 r3 = oOOO0O0O.ooo0o.C10004OooO0o0.eyd3OXAZgV
            if (r2 != r3) goto L_0x0051
            java.lang.Throwable r5 = r5.HISPj7KHQ7()
            if (r5 != 0) goto L_0x0050
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            goto L_0x0055
        L_0x0050:
            throw r5
        L_0x0051:
            java.lang.Object r5 = r5.o00O0O(r7, r6, r0)
        L_0x0055:
            if (r5 != r1) goto L_0x0058
            return r1
        L_0x0058:
            r4 = r7
            r7 = r5
            r5 = r4
        L_0x005b:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            if (r6 != 0) goto L_0x0065
            r5 = 0
            return r5
        L_0x0065:
            java.lang.String r5 = r5.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.ooOO(io.ktor.utils.io.HISPj7KHQ7, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public boolean BsUTWEAMAI(Throwable th) {
        BsUTWEAMAI bsUTWEAMAI;
        boolean z = false;
        if (((oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed) != null) {
            return false;
        }
        oOOO0O0O.ooo0o.eyd3OXAZgV HISPj7KHQ7 = th == null ? oOOO0O0O.ooo0o.eyd3OXAZgV.EmptyCause : new oOOO0O0O.ooo0o.eyd3OXAZgV(th);
        ((C10005OooO0oO) this._state).Wja3o2vx62.eyd3OXAZgV();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _closed$FU;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, (Object) null, HISPj7KHQ7)) {
            if (atomicReferenceFieldUpdater.get(this) != null) {
                return false;
            }
        }
        ((C10005OooO0oO) this._state).Wja3o2vx62.eyd3OXAZgV();
        if (((C10005OooO0oO) this._state).Wja3o2vx62.DxDJysLV5r() || th != null) {
            o0O0O00();
        }
        C9872eyd3OXAZgV eyd3oxazgv = (C9872eyd3OXAZgV) _readOp$FU.getAndSet(this, (Object) null);
        if (eyd3oxazgv != null) {
            if (th != null) {
                eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th)));
            } else {
                if (((C10005OooO0oO) this._state).Wja3o2vx62._availableForRead$internal > 0) {
                    z = true;
                }
                eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Boolean.valueOf(z)));
            }
        }
        C9872eyd3OXAZgV eyd3oxazgv2 = (C9872eyd3OXAZgV) Wja3o2vx62.getAndSet(this, (Object) null);
        if (eyd3oxazgv2 != null) {
            eyd3oxazgv2.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th == null ? new ClosedWriteChannelException("Byte channel was closed") : th)));
        }
        if (((C10005OooO0oO) this._state) == C10004OooO0o0.eyd3OXAZgV && (bsUTWEAMAI = this.joining) != null) {
            Oooo0o(bsUTWEAMAI);
        }
        if (th != null) {
            C8395OoooOoO ooooOoO = this.attachedJob;
            if (ooooOoO != null) {
                ooooOoO.Wja3o2vx62((CancellationException) null);
            }
            this.readSuspendContinuationCache.BsUTWEAMAI(th);
            this.writeSuspendContinuationCache.BsUTWEAMAI(th);
            return true;
        }
        this.writeSuspendContinuationCache.BsUTWEAMAI(new ClosedWriteChannelException("Byte channel was closed"));
        this.readSuspendContinuationCache.eyd3OXAZgV(Boolean.valueOf(((C10005OooO0oO) this._state).Wja3o2vx62.eyd3OXAZgV()));
        return true;
    }

    public final boolean DxDJysLV5r(Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel has been cancelled");
        }
        return BsUTWEAMAI(th);
    }

    public final Throwable HISPj7KHQ7() {
        oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv = (oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed;
        if (eyd3oxazgv != null) {
            return eyd3oxazgv.Wja3o2vx62();
        }
        return null;
    }

    public final Object OooO(int i, C9872eyd3OXAZgV eyd3oxazgv) {
        if (i < 0) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "atLeast parameter shouldn't be negative: ").toString());
        } else if (i > 4088) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "atLeast parameter shouldn't be larger than max buffer size of 4088: ").toString());
        } else if (((C10005OooO0oO) this._state).Wja3o2vx62._availableForRead$internal < i) {
            return (((C10005OooO0oO) this._state).HISPj7KHQ7() || (((C10005OooO0oO) this._state) instanceof OooO0o)) ? OooOooO(i, eyd3oxazgv) : i == 1 ? Ooooooo(1, eyd3oxazgv) : OoooooO(i, eyd3oxazgv);
        } else {
            if (((C10005OooO0oO) this._state).HISPj7KHQ7() || (((C10005OooO0oO) this._state) instanceof OooO0o)) {
                o0ooOOo();
            }
            return Boolean.TRUE;
        }
    }

    public final int OooO00o() {
        return ((C10005OooO0oO) this._state).Wja3o2vx62._availableForRead$internal;
    }

    public final Object OooO0O0(long j, C9872eyd3OXAZgV eyd3oxazgv) {
        long j2 = 0;
        if (j >= 0) {
            ByteBuffer o0ooOOo = o0ooOOo();
            if (o0ooOOo != null) {
                OooO oooO = ((C10005OooO0oO) this._state).Wja3o2vx62;
                try {
                    if (oooO._availableForRead$internal != 0) {
                        int OyIbF7L6XB = oooO.OyIbF7L6XB((int) Math.min(2147483647L, j));
                        Oooo000(o0ooOOo, oooO, OyIbF7L6XB);
                        j2 = (long) OyIbF7L6XB;
                    }
                } finally {
                    o00ooo();
                    o0O0O00();
                }
            }
            long j3 = j2;
            return (j3 == j || OooOo0O()) ? new Long(j3) : Oooo0o0(j3, j, eyd3oxazgv);
        }
        throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "max shouldn't be negative: ").toString());
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooO0OO(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof io.ktor.utils.io.ByteBufferChannel$readByte$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            io.ktor.utils.io.ByteBufferChannel$readByte$1 r0 = (io.ktor.utils.io.ByteBufferChannel$readByte$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$readByte$1 r0 = new io.ktor.utils.io.ByteBufferChannel$readByte$1
            r0.<init>(r9, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            int r2 = r0.I$0
            java.lang.Object r4 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r4 = (io.ktor.utils.io.HISPj7KHQ7) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x0094
        L_0x002d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r4 = r9
            r2 = r3
        L_0x003a:
            kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
            r10.<init>()
            java.nio.ByteBuffer r5 = r4.o0ooOOo()
            r6 = 0
            if (r5 != 0) goto L_0x0047
            goto L_0x0077
        L_0x0047:
            java.lang.Object r7 = r4._state
            oOOO0O0O.ooo0o.OooO0oO r7 = (oOOO0O0O.ooo0o.C10005OooO0oO) r7
            oOOO0O0O.ooo0o.OooO r7 = r7.Wja3o2vx62
            int r8 = r7._availableForRead$internal     // Catch:{ all -> 0x00ab }
            if (r8 != 0) goto L_0x0058
        L_0x0051:
            r4.o00ooo()
            r4.o0O0O00()
            goto L_0x0077
        L_0x0058:
            boolean r8 = r7.OooO00o(r2)     // Catch:{ all -> 0x00ab }
            if (r8 != 0) goto L_0x005f
            goto L_0x0051
        L_0x005f:
            int r6 = r5.remaining()     // Catch:{ all -> 0x00ab }
            if (r6 >= r2) goto L_0x0068
            o0ooOO0(r2, r5)     // Catch:{ all -> 0x00ab }
        L_0x0068:
            byte r6 = r5.get()     // Catch:{ all -> 0x00ab }
            java.lang.Byte r6 = java.lang.Byte.valueOf(r6)     // Catch:{ all -> 0x00ab }
            r10.element = r6     // Catch:{ all -> 0x00ab }
            r4.Oooo000(r5, r7, r2)     // Catch:{ all -> 0x00ab }
            r6 = r3
            goto L_0x0051
        L_0x0077:
            if (r6 == 0) goto L_0x0087
            T r10 = r10.element
            if (r10 == 0) goto L_0x0080
            java.lang.Number r10 = (java.lang.Number) r10
            return r10
        L_0x0080:
            java.lang.String r10 = "result"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r10)
            r10 = 0
            throw r10
        L_0x0087:
            r0.L$0 = r4
            r0.I$0 = r2
            r0.label = r3
            java.lang.Object r10 = r4.OoooooO(r2, r0)
            if (r10 != r1) goto L_0x0094
            return r1
        L_0x0094:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L_0x009d
            goto L_0x003a
        L_0x009d:
            kotlinx.coroutines.channels.ClosedReceiveChannelException r10 = new kotlinx.coroutines.channels.ClosedReceiveChannelException
            java.lang.String r0 = "EOF while "
            java.lang.String r1 = " bytes expected"
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r0, r2, r1)
            r10.<init>(r0)
            throw r10
        L_0x00ab:
            r10 = move-exception
            r4.o00ooo()
            r4.o0O0O00()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.OooO0OO(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final Object OooO0Oo(int i, C9872eyd3OXAZgV eyd3oxazgv) {
        return o0000oO(this, i, eyd3oxazgv);
    }

    public final Object OooO0o(C7750eyd3OXAZgV eyd3oxazgv, ContinuationImpl continuationImpl) {
        int OoooOOO = OoooOOO(this, eyd3oxazgv, 0, 6);
        if (OoooOOO == 0 && ((oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed) != null) {
            OoooOOO = ((C10005OooO0oO) this._state).Wja3o2vx62.eyd3OXAZgV() ? OoooOOO(this, eyd3oxazgv, 0, 6) : -1;
        } else if (OoooOOO <= 0 && eyd3oxazgv.cWbN6pumKk() > eyd3oxazgv.OooO0O0()) {
            return OoooOo0(eyd3oxazgv, continuationImpl);
        }
        return new Integer(OoooOOO);
    }

    public final Object OooO0o0(byte[] bArr, int i, int i2, C9872eyd3OXAZgV eyd3oxazgv) {
        HISPj7KHQ7 o00o0O;
        BsUTWEAMAI bsUTWEAMAI = this.joining;
        if (bsUTWEAMAI == null || (o00o0O = o00o0O(this, bsUTWEAMAI)) == null) {
            while (i2 > 0) {
                int o000000o = o000000o(i, i2, bArr);
                if (o000000o == 0) {
                    break;
                }
                i += o000000o;
                i2 -= o000000o;
            }
            if (i2 == 0) {
                return Unit.INSTANCE;
            }
            Object o0000O00 = o0000O00(bArr, i, i2, eyd3oxazgv);
            return o0000O00 == CoroutineSingletons.COROUTINE_SUSPENDED ? o0000O00 : Unit.INSTANCE;
        }
        Object OooO0o0 = o00o0O.OooO0o0(bArr, i, i2, eyd3oxazgv);
        return OooO0o0 == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO0o0 : Unit.INSTANCE;
    }

    public final Object OooO0oO(long j, ContinuationImpl continuationImpl) {
        return o0000O0(this, j, continuationImpl);
    }

    public final Object OooO0oo(C7737BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV eyd3oxazgv) {
        HISPj7KHQ7 o00o0O;
        HISPj7KHQ7 o00o0O2;
        BsUTWEAMAI bsUTWEAMAI2 = this.joining;
        if (bsUTWEAMAI2 == null || (o00o0O2 = o00o0O(this, bsUTWEAMAI2)) == null) {
            do {
                try {
                    if (!(!bsUTWEAMAI.OooOOoo()) || o000OOo(bsUTWEAMAI) == 0) {
                    }
                    break;
                } catch (Throwable th) {
                    bsUTWEAMAI.release();
                    throw th;
                }
            } while (o000OOo(bsUTWEAMAI) == 0);
            if (bsUTWEAMAI.Oooo0o() <= 0) {
                return Unit.INSTANCE;
            }
            BsUTWEAMAI bsUTWEAMAI3 = this.joining;
            if (bsUTWEAMAI3 == null || (o00o0O = o00o0O(this, bsUTWEAMAI3)) == null) {
                Object o0000O0O = o0000O0O(bsUTWEAMAI, eyd3oxazgv);
                return o0000O0O == CoroutineSingletons.COROUTINE_SUSPENDED ? o0000O0O : Unit.INSTANCE;
            }
            Object OooO0oo = o00o0O.OooO0oo(bsUTWEAMAI, eyd3oxazgv);
            return OooO0oo == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO0oo : Unit.INSTANCE;
        }
        Object OooO0oo2 = o00o0O2.OooO0oo(bsUTWEAMAI, eyd3oxazgv);
        return OooO0oo2 == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO0oo2 : Unit.INSTANCE;
    }

    public final Object OooOO0(C7739HISPj7KHQ7 hISPj7KHQ7, ContinuationImpl continuationImpl) {
        o00000O0(hISPj7KHQ7);
        if (hISPj7KHQ7.OooO0O0() <= hISPj7KHQ7.OyIbF7L6XB()) {
            return Unit.INSTANCE;
        }
        Object o0000 = o0000(hISPj7KHQ7, continuationImpl);
        return o0000 == CoroutineSingletons.COROUTINE_SUSPENDED ? o0000 : Unit.INSTANCE;
    }

    public final OooOO0O OooOO0O() {
        eyd3OXAZgV eyd3oxazgv = this.writeSession;
        eyd3oxazgv.DxDJysLV5r();
        return eyd3oxazgv;
    }

    public final void OooOO0o(int i) {
        this.writeSession.Wja3o2vx62(i);
        this.writeSession.BsUTWEAMAI();
    }

    public final oOOO0O0O.oO0O0oo0.OooO OooOOO() {
        return this.readSession;
    }

    public final Object OooOOO0(ByteBuffer byteBuffer, long j, long j2, long j3, C9872eyd3OXAZgV eyd3oxazgv) {
        return OoooO00(this, byteBuffer, j, j2, j3, eyd3oxazgv);
    }

    public final Object OooOOOO(byte[] bArr, int i, int i2, C9872eyd3OXAZgV eyd3oxazgv) {
        int OoooOO0 = OoooOO0(i, i2, bArr);
        if (OoooOO0 == 0 && ((oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed) != null) {
            OoooOO0 = ((C10005OooO0oO) this._state).Wja3o2vx62.eyd3OXAZgV() ? OoooOO0(i, i2, bArr) : -1;
        } else if (OoooOO0 <= 0 && i2 != 0) {
            return OoooOoO(bArr, i, i2, eyd3oxazgv);
        }
        return new Integer(OoooOO0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooOOOo(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof io.ktor.utils.io.ByteBufferChannel$readShort$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            io.ktor.utils.io.ByteBufferChannel$readShort$1 r0 = (io.ktor.utils.io.ByteBufferChannel$readShort$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$readShort$1 r0 = new io.ktor.utils.io.ByteBufferChannel$readShort$1
            r0.<init>(r9, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            int r2 = r0.I$0
            java.lang.Object r4 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r4 = (io.ktor.utils.io.HISPj7KHQ7) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x0097
        L_0x002e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0036:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r10 = 2
            r4 = r9
            r2 = r10
        L_0x003c:
            kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
            r10.<init>()
            java.nio.ByteBuffer r5 = r4.o0ooOOo()
            r6 = 0
            if (r5 != 0) goto L_0x0049
            goto L_0x007a
        L_0x0049:
            java.lang.Object r7 = r4._state
            oOOO0O0O.ooo0o.OooO0oO r7 = (oOOO0O0O.ooo0o.C10005OooO0oO) r7
            oOOO0O0O.ooo0o.OooO r7 = r7.Wja3o2vx62
            int r8 = r7._availableForRead$internal     // Catch:{ all -> 0x00ae }
            if (r8 != 0) goto L_0x005a
        L_0x0053:
            r4.o00ooo()
            r4.o0O0O00()
            goto L_0x007a
        L_0x005a:
            boolean r8 = r7.OooO00o(r2)     // Catch:{ all -> 0x00ae }
            if (r8 != 0) goto L_0x0061
            goto L_0x0053
        L_0x0061:
            int r6 = r5.remaining()     // Catch:{ all -> 0x00ae }
            if (r6 >= r2) goto L_0x006a
            o0ooOO0(r2, r5)     // Catch:{ all -> 0x00ae }
        L_0x006a:
            short r6 = r5.getShort()     // Catch:{ all -> 0x00ae }
            java.lang.Short r8 = new java.lang.Short     // Catch:{ all -> 0x00ae }
            r8.<init>(r6)     // Catch:{ all -> 0x00ae }
            r10.element = r8     // Catch:{ all -> 0x00ae }
            r4.Oooo000(r5, r7, r2)     // Catch:{ all -> 0x00ae }
            r6 = r3
            goto L_0x0053
        L_0x007a:
            if (r6 == 0) goto L_0x008a
            T r10 = r10.element
            if (r10 == 0) goto L_0x0083
            java.lang.Number r10 = (java.lang.Number) r10
            return r10
        L_0x0083:
            java.lang.String r10 = "result"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r10)
            r10 = 0
            throw r10
        L_0x008a:
            r0.L$0 = r4
            r0.I$0 = r2
            r0.label = r3
            java.lang.Object r10 = r4.OoooooO(r2, r0)
            if (r10 != r1) goto L_0x0097
            return r1
        L_0x0097:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L_0x00a0
            goto L_0x003c
        L_0x00a0:
            kotlinx.coroutines.channels.ClosedReceiveChannelException r10 = new kotlinx.coroutines.channels.ClosedReceiveChannelException
            java.lang.String r0 = "EOF while "
            java.lang.String r1 = " bytes expected"
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r0, r2, r1)
            r10.<init>(r0)
            throw r10
        L_0x00ae:
            r10 = move-exception
            r4.o00ooo()
            r4.o0O0O00()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.OooOOOo(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void OooOOo() {
        this.readSession.HISPj7KHQ7();
        C10005OooO0oO oooO0oO = (C10005OooO0oO) this._state;
        if ((oooO0oO instanceof OooO0OO) || (oooO0oO instanceof C10003OooO0Oo)) {
            o00ooo();
            o0O0O00();
        }
    }

    public final Object OooOOo0(Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        return o0000OOO(function2, this, eyd3oxazgv);
    }

    public final void OooOOoo(int i) {
        if (i >= 0) {
            C10005OooO0oO oooO0oO = (C10005OooO0oO) this._state;
            if (!oooO0oO.Wja3o2vx62.OooO00o(i)) {
                throw new IllegalStateException(OooOOO0.SJowARcXwM("Unable to consume ", i, " bytes: not enough available bytes"));
            } else if (i > 0) {
                Oooo000(oooO0oO.Wja3o2vx62(), oooO0oO.Wja3o2vx62, i);
            }
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        r7.eyd3OXAZgV();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        return r7.o000000();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooOo0(long r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r4 = this;
            boolean r0 = r4.Wja3o2vx62()
            if (r0 == 0) goto L_0x005b
            java.lang.Throwable r7 = r4.HISPj7KHQ7()
            r0 = 0
            if (r7 != 0) goto L_0x0057
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r7 = new oOOO0O0O.oO0O0ooO.DxDJysLV5r
            r7.<init>()
            r1 = 1
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r0 = oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.DxDJysLV5r(r7, r1, r0)     // Catch:{ all -> 0x004d }
        L_0x0017:
            int r2 = r0.cWbN6pumKk()     // Catch:{ all -> 0x002a }
            int r3 = r0.OooO0O0()     // Catch:{ all -> 0x002a }
            int r2 = r2 - r3
            long r2 = (long) r2     // Catch:{ all -> 0x002a }
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 <= 0) goto L_0x002c
            int r2 = (int) r5     // Catch:{ all -> 0x002a }
            r0.OooOO0O(r2)     // Catch:{ all -> 0x002a }
            goto L_0x002c
        L_0x002a:
            r5 = move-exception
            goto L_0x004f
        L_0x002c:
            r2 = 6
            r3 = 0
            int r2 = OoooOOO(r4, r0, r3, r2)     // Catch:{ all -> 0x002a }
            long r2 = (long) r2     // Catch:{ all -> 0x002a }
            long r5 = r5 - r2
            r2 = 0
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0045
            boolean r2 = r4.OooOo0O()     // Catch:{ all -> 0x002a }
            if (r2 != 0) goto L_0x0045
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r0 = oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.DxDJysLV5r(r7, r1, r0)     // Catch:{ all -> 0x002a }
            goto L_0x0017
        L_0x0045:
            r7.eyd3OXAZgV()     // Catch:{ all -> 0x004d }
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r5 = r7.o000000()     // Catch:{ all -> 0x004d }
            goto L_0x005f
        L_0x004d:
            r5 = move-exception
            goto L_0x0053
        L_0x004f:
            r7.eyd3OXAZgV()     // Catch:{ all -> 0x004d }
            throw r5     // Catch:{ all -> 0x004d }
        L_0x0053:
            r7.close()
            throw r5
        L_0x0057:
            oOOO0O0O.oO0O0oo0.C7731HISPj7KHQ7.HISPj7KHQ7(r7)
            throw r0
        L_0x005b:
            java.lang.Object r5 = r4.Oooooo(r5, r7)
        L_0x005f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.OooOo0(long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooOo00(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof io.ktor.utils.io.ByteBufferChannel$readLong$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            io.ktor.utils.io.ByteBufferChannel$readLong$1 r0 = (io.ktor.utils.io.ByteBufferChannel$readLong$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$readLong$1 r0 = new io.ktor.utils.io.ByteBufferChannel$readLong$1
            r0.<init>(r10, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            int r2 = r0.I$0
            java.lang.Object r4 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r4 = (io.ktor.utils.io.HISPj7KHQ7) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x0098
        L_0x002e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0036:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            r11 = 8
            r4 = r10
            r2 = r11
        L_0x003d:
            kotlin.jvm.internal.Ref$ObjectRef r11 = new kotlin.jvm.internal.Ref$ObjectRef
            r11.<init>()
            java.nio.ByteBuffer r5 = r4.o0ooOOo()
            r6 = 0
            if (r5 != 0) goto L_0x004a
            goto L_0x007b
        L_0x004a:
            java.lang.Object r7 = r4._state
            oOOO0O0O.ooo0o.OooO0oO r7 = (oOOO0O0O.ooo0o.C10005OooO0oO) r7
            oOOO0O0O.ooo0o.OooO r7 = r7.Wja3o2vx62
            int r8 = r7._availableForRead$internal     // Catch:{ all -> 0x00af }
            if (r8 != 0) goto L_0x005b
        L_0x0054:
            r4.o00ooo()
            r4.o0O0O00()
            goto L_0x007b
        L_0x005b:
            boolean r8 = r7.OooO00o(r2)     // Catch:{ all -> 0x00af }
            if (r8 != 0) goto L_0x0062
            goto L_0x0054
        L_0x0062:
            int r6 = r5.remaining()     // Catch:{ all -> 0x00af }
            if (r6 >= r2) goto L_0x006b
            o0ooOO0(r2, r5)     // Catch:{ all -> 0x00af }
        L_0x006b:
            long r8 = r5.getLong()     // Catch:{ all -> 0x00af }
            java.lang.Long r6 = new java.lang.Long     // Catch:{ all -> 0x00af }
            r6.<init>(r8)     // Catch:{ all -> 0x00af }
            r11.element = r6     // Catch:{ all -> 0x00af }
            r4.Oooo000(r5, r7, r2)     // Catch:{ all -> 0x00af }
            r6 = r3
            goto L_0x0054
        L_0x007b:
            if (r6 == 0) goto L_0x008b
            T r11 = r11.element
            if (r11 == 0) goto L_0x0084
            java.lang.Number r11 = (java.lang.Number) r11
            return r11
        L_0x0084:
            java.lang.String r11 = "result"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r11)
            r11 = 0
            throw r11
        L_0x008b:
            r0.L$0 = r4
            r0.I$0 = r2
            r0.label = r3
            java.lang.Object r11 = r4.OoooooO(r2, r0)
            if (r11 != r1) goto L_0x0098
            return r1
        L_0x0098:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L_0x00a1
            goto L_0x003d
        L_0x00a1:
            kotlinx.coroutines.channels.ClosedReceiveChannelException r11 = new kotlinx.coroutines.channels.ClosedReceiveChannelException
            java.lang.String r0 = "EOF while "
            java.lang.String r1 = " bytes expected"
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r0, r2, r1)
            r11.<init>(r0)
            throw r11
        L_0x00af:
            r11 = move-exception
            r4.o00ooo()
            r4.o0O0O00()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.OooOo00(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final boolean OooOo0O() {
        return ((C10005OooO0oO) this._state) == C10004OooO0o0.eyd3OXAZgV && ((oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed) != null;
    }

    public final boolean OooOo0o() {
        return this.autoFlush;
    }

    public final void OooOoo(C8395OoooOoO ooooOoO) {
        C8395OoooOoO ooooOoO2 = this.attachedJob;
        if (ooooOoO2 != null) {
            ooooOoO2.Wja3o2vx62((CancellationException) null);
        }
        this.attachedJob = ooooOoO;
        oOOO0O0O.o00O00O.HISPj7KHQ7.OooOo00(ooooOoO, true, new ByteBufferChannel$attachJob$1(this), 2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooOooO(int r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.ktor.utils.io.ByteBufferChannel$awaitAtLeastSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.ByteBufferChannel$awaitAtLeastSuspend$1 r0 = (io.ktor.utils.io.ByteBufferChannel$awaitAtLeastSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$awaitAtLeastSuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$awaitAtLeastSuspend$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r5 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r5 = (io.ktor.utils.io.HISPj7KHQ7) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0042
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r6 = r4.OoooooO(r5, r0)
            if (r6 != r1) goto L_0x0041
            return r1
        L_0x0041:
            r5 = r4
        L_0x0042:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L_0x0057
            java.lang.Object r0 = r5._state
            oOOO0O0O.ooo0o.OooO0oO r0 = (oOOO0O0O.ooo0o.C10005OooO0oO) r0
            boolean r0 = r0.HISPj7KHQ7()
            if (r0 == 0) goto L_0x0057
            r5.o0ooOOo()
        L_0x0057:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.OooOooO(int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooOooo(int r6, kotlin.jvm.functions.Function1 r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteBufferChannel$awaitFreeSpaceOrDelegate$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            io.ktor.utils.io.ByteBufferChannel$awaitFreeSpaceOrDelegate$1 r0 = (io.ktor.utils.io.ByteBufferChannel$awaitFreeSpaceOrDelegate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$awaitFreeSpaceOrDelegate$1 r0 = new io.ktor.utils.io.ByteBufferChannel$awaitFreeSpaceOrDelegate$1
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0040
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x006b
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0032:
            int r6 = r0.I$0
            java.lang.Object r7 = r0.L$1
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r2 = (io.ktor.utils.io.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0053
        L_0x0040:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            r0.L$0 = r5
            r0.L$1 = r7
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r8 = r5.o0000O(r6, r0)
            if (r8 != r1) goto L_0x0052
            return r1
        L_0x0052:
            r2 = r5
        L_0x0053:
            oOOO0O0O.ooo0o.BsUTWEAMAI r8 = r2.joining
            if (r8 == 0) goto L_0x006e
            io.ktor.utils.io.HISPj7KHQ7 r8 = o00o0O(r2, r8)
            if (r8 == 0) goto L_0x006e
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r6 = o000000O(r8, r6, r7, r0)
            if (r6 != r1) goto L_0x006b
            return r1
        L_0x006b:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x006e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.OooOooo(int, kotlin.jvm.functions.Function1, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final int Oooo0(int i, ByteBuffer byteBuffer) {
        return i >= byteBuffer.capacity() - this.reservedSize ? i - (byteBuffer.capacity() - this.reservedSize) : i;
    }

    public final void Oooo000(ByteBuffer byteBuffer, OooO oooO, int i) {
        if (i >= 0) {
            this.readPosition = Oooo0(this.readPosition + i, byteBuffer);
            oooO.HISPj7KHQ7(i);
            this.totalBytesRead += (long) i;
            o00oO0O();
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final void Oooo00O(ByteBuffer byteBuffer, OooO oooO, int i) {
        if (i >= 0) {
            this.writePosition = Oooo0(this.writePosition + i, byteBuffer);
            oooO.Wja3o2vx62(i);
            this.totalBytesWritten += (long) i;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final void Oooo00o(ByteBuffer byteBuffer) {
        int capacity = byteBuffer.capacity() - this.reservedSize;
        int position = byteBuffer.position();
        for (int i = capacity; i < position; i++) {
            byteBuffer.put(i - capacity, byteBuffer.get(i));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:113:0x025c A[Catch:{ all -> 0x02ae }] */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0270 A[Catch:{ all -> 0x02ae }] */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x02d8  */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x02f4 A[Catch:{ all -> 0x03c2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x0301 A[Catch:{ all -> 0x03c2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x0315 A[SYNTHETIC, Splitter:B:154:0x0315] */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x0338 A[Catch:{ all -> 0x0051 }] */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x0377 A[ADDED_TO_REGION, Catch:{ all -> 0x0051 }] */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x0380 A[Catch:{ all -> 0x0051 }] */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x039a A[Catch:{ all -> 0x0051 }] */
    /* JADX WARNING: Removed duplicated region for block: B:201:0x03e5 A[Catch:{ all -> 0x0051 }] */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x03f6 A[Catch:{ all -> 0x0051 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00fd A[Catch:{ all -> 0x0051 }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0138 A[SYNTHETIC, Splitter:B:60:0x0138] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0163 A[Catch:{ all -> 0x0186 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0164 A[Catch:{ all -> 0x0186 }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0197  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x01da  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01e8  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Oooo0O0(io.ktor.utils.io.HISPj7KHQ7 r32, long r33, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r35) {
        /*
            r31 = this;
            r1 = r31
            r0 = r35
            boolean r2 = r0 instanceof io.ktor.utils.io.ByteBufferChannel$copyDirect$1
            if (r2 == 0) goto L_0x0017
            r2 = r0
            io.ktor.utils.io.ByteBufferChannel$copyDirect$1 r2 = (io.ktor.utils.io.ByteBufferChannel$copyDirect$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001c
        L_0x0017:
            io.ktor.utils.io.ByteBufferChannel$copyDirect$1 r2 = new io.ktor.utils.io.ByteBufferChannel$copyDirect$1
            r2.<init>(r1, r0)
        L_0x001c:
            java.lang.Object r0 = r2.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r2.label
            r6 = 3
            r7 = 2
            r8 = 1
            if (r4 == 0) goto L_0x00c9
            if (r4 == r8) goto L_0x0076
            if (r4 == r7) goto L_0x005c
            if (r4 != r6) goto L_0x0054
            boolean r4 = r2.Z$0
            long r9 = r2.J$0
            java.lang.Object r11 = r2.L$3
            kotlin.jvm.internal.Ref$LongRef r11 = (kotlin.jvm.internal.Ref$LongRef) r11
            java.lang.Object r12 = r2.L$2
            oOOO0O0O.ooo0o.BsUTWEAMAI r12 = (oOOO0O0O.ooo0o.BsUTWEAMAI) r12
            java.lang.Object r13 = r2.L$1
            io.ktor.utils.io.HISPj7KHQ7 r13 = (io.ktor.utils.io.HISPj7KHQ7) r13
            java.lang.Object r14 = r2.L$0
            io.ktor.utils.io.HISPj7KHQ7 r14 = (io.ktor.utils.io.HISPj7KHQ7) r14
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0051 }
            r1 = r7
            r7 = r11
            r8 = r12
            r0 = r13
            r24 = r6
            r6 = r2
            r2 = r4
            r4 = r9
            r9 = r24
            goto L_0x03be
        L_0x0051:
            r0 = move-exception
            goto L_0x0405
        L_0x0054:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x005c:
            boolean r4 = r2.Z$0
            long r9 = r2.J$0
            java.lang.Object r11 = r2.L$3
            kotlin.jvm.internal.Ref$LongRef r11 = (kotlin.jvm.internal.Ref$LongRef) r11
            java.lang.Object r12 = r2.L$2
            oOOO0O0O.ooo0o.BsUTWEAMAI r12 = (oOOO0O0O.ooo0o.BsUTWEAMAI) r12
            java.lang.Object r13 = r2.L$1
            io.ktor.utils.io.HISPj7KHQ7 r13 = (io.ktor.utils.io.HISPj7KHQ7) r13
            java.lang.Object r14 = r2.L$0
            io.ktor.utils.io.HISPj7KHQ7 r14 = (io.ktor.utils.io.HISPj7KHQ7) r14
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0051 }
            r1 = r7
            goto L_0x036f
        L_0x0076:
            long r9 = r2.J$1
            boolean r4 = r2.Z$0
            long r11 = r2.J$0
            java.lang.Object r13 = r2.L$9
            io.ktor.utils.io.HISPj7KHQ7 r13 = (io.ktor.utils.io.HISPj7KHQ7) r13
            java.lang.Object r14 = r2.L$8
            java.nio.ByteBuffer r14 = (java.nio.ByteBuffer) r14
            java.lang.Object r15 = r2.L$7
            oOOO0O0O.ooo0o.OooO r15 = (oOOO0O0O.ooo0o.OooO) r15
            java.lang.Object r6 = r2.L$6
            oOOO0O0O.ooo0o.OooO r6 = (oOOO0O0O.ooo0o.OooO) r6
            java.lang.Object r7 = r2.L$5
            io.ktor.utils.io.HISPj7KHQ7 r7 = (io.ktor.utils.io.HISPj7KHQ7) r7
            java.lang.Object r5 = r2.L$4
            io.ktor.utils.io.HISPj7KHQ7 r5 = (io.ktor.utils.io.HISPj7KHQ7) r5
            java.lang.Object r8 = r2.L$3
            kotlin.jvm.internal.Ref$LongRef r8 = (kotlin.jvm.internal.Ref$LongRef) r8
            r32 = r4
            java.lang.Object r4 = r2.L$2
            oOOO0O0O.ooo0o.BsUTWEAMAI r4 = (oOOO0O0O.ooo0o.BsUTWEAMAI) r4
            r33 = r4
            java.lang.Object r4 = r2.L$1
            io.ktor.utils.io.HISPj7KHQ7 r4 = (io.ktor.utils.io.HISPj7KHQ7) r4
            r34 = r4
            java.lang.Object r4 = r2.L$0
            io.ktor.utils.io.HISPj7KHQ7 r4 = (io.ktor.utils.io.HISPj7KHQ7) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x00c5 }
            r1 = r3
            r3 = r14
            r0 = r15
            r14 = r5
            r15 = r13
            r5 = r32
            r32 = r34
            r24 = r8
            r8 = r33
            r33 = r2
            r25 = r9
            r9 = r24
            r10 = r11
            r12 = r25
            goto L_0x016b
        L_0x00c5:
            r0 = move-exception
        L_0x00c6:
            r14 = r4
            goto L_0x03d5
        L_0x00c9:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            boolean r0 = r32.OooOo0O()
            if (r0 == 0) goto L_0x00e7
            java.lang.Throwable r0 = r32.HISPj7KHQ7()
            if (r0 == 0) goto L_0x00df
            java.lang.Throwable r0 = r32.HISPj7KHQ7()
            r1.BsUTWEAMAI(r0)
        L_0x00df:
            java.lang.Long r0 = new java.lang.Long
            r2 = 0
            r0.<init>(r2)
            return r0
        L_0x00e7:
            boolean r0 = r1.autoFlush
            kotlin.jvm.internal.Ref$LongRef r4 = new kotlin.jvm.internal.Ref$LongRef     // Catch:{ all -> 0x0402 }
            r4.<init>()     // Catch:{ all -> 0x0402 }
            r14 = r1
            r6 = r2
            r7 = r4
            r8 = 0
            r4 = r33
            r2 = r0
            r0 = r32
        L_0x00f7:
            long r9 = r7.element     // Catch:{ all -> 0x0051 }
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 >= 0) goto L_0x03f4
            oOOO0O0O.ooo0o.BsUTWEAMAI r9 = r14.joining     // Catch:{ all -> 0x0051 }
            if (r9 == 0) goto L_0x0107
            io.ktor.utils.io.HISPj7KHQ7 r9 = o00o0O(r14, r9)     // Catch:{ all -> 0x0051 }
            if (r9 != 0) goto L_0x0108
        L_0x0107:
            r9 = r14
        L_0x0108:
            java.nio.ByteBuffer r10 = r9.o0ooOoO()     // Catch:{ all -> 0x0051 }
            if (r10 != 0) goto L_0x0112
            r21 = r3
            goto L_0x0313
        L_0x0112:
            java.lang.Object r11 = r9._state     // Catch:{ all -> 0x0051 }
            oOOO0O0O.ooo0o.OooO0oO r11 = (oOOO0O0O.ooo0o.C10005OooO0oO) r11     // Catch:{ all -> 0x0051 }
            oOOO0O0O.ooo0o.OooO r11 = r11.Wja3o2vx62     // Catch:{ all -> 0x0051 }
            long r12 = r9.totalBytesWritten     // Catch:{ all -> 0x0051 }
            java.lang.Object r15 = r9._closed     // Catch:{ all -> 0x03d3 }
            oOOO0O0O.ooo0o.eyd3OXAZgV r15 = (oOOO0O0O.ooo0o.eyd3OXAZgV) r15     // Catch:{ all -> 0x03d3 }
            if (r15 != 0) goto L_0x03c5
            r16 = r3
            r15 = r9
            r1 = r10
            r3 = r11
            r32 = r12
            r9 = r7
            r7 = r15
            r10 = r4
            r4 = r14
            r5 = r2
            r2 = r6
            r6 = r3
        L_0x012e:
            long r12 = r9.element     // Catch:{ all -> 0x02d0 }
            int r12 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r12 >= 0) goto L_0x02d8
            int r12 = r3._availableForWrite$internal     // Catch:{ all -> 0x02d0 }
            if (r12 != 0) goto L_0x0197
            r2.L$0 = r4     // Catch:{ all -> 0x0193 }
            r2.L$1 = r0     // Catch:{ all -> 0x0193 }
            r2.L$2 = r8     // Catch:{ all -> 0x0193 }
            r2.L$3 = r9     // Catch:{ all -> 0x0193 }
            r2.L$4 = r14     // Catch:{ all -> 0x0193 }
            r2.L$5 = r7     // Catch:{ all -> 0x0193 }
            r2.L$6 = r6     // Catch:{ all -> 0x0193 }
            r2.L$7 = r3     // Catch:{ all -> 0x0193 }
            r2.L$8 = r1     // Catch:{ all -> 0x0193 }
            r2.L$9 = r15     // Catch:{ all -> 0x0193 }
            r2.J$0 = r10     // Catch:{ all -> 0x0193 }
            r2.Z$0 = r5     // Catch:{ all -> 0x0193 }
            r12 = r32
            r2.J$1 = r12     // Catch:{ all -> 0x0186 }
            r32 = r1
            r1 = 1
            r2.label = r1     // Catch:{ all -> 0x0186 }
            r33 = r0
            java.lang.Object r0 = r15.o000000(r1, r2)     // Catch:{ all -> 0x0186 }
            r1 = r16
            if (r0 != r1) goto L_0x0164
            return r1
        L_0x0164:
            r0 = r3
            r3 = r32
            r32 = r33
            r33 = r2
        L_0x016b:
            oOOO0O0O.ooo0o.BsUTWEAMAI r2 = r15.joining     // Catch:{ all -> 0x0186 }
            if (r2 != 0) goto L_0x018b
            int r2 = r0._availableForWrite$internal     // Catch:{ all -> 0x0186 }
            r16 = r14
            r24 = r2
            r2 = r32
            r32 = r33
            r33 = r4
            r4 = r0
            r0 = r15
            r14 = r10
            r11 = r24
            r10 = r9
            r9 = r8
            r8 = r7
            r7 = r6
            r6 = r5
            goto L_0x01c8
        L_0x0186:
            r0 = move-exception
        L_0x0187:
            r9 = r12
            r5 = r14
            goto L_0x00c6
        L_0x018b:
            r0 = r32
            r2 = r33
            r21 = r1
            goto L_0x02e0
        L_0x0193:
            r0 = move-exception
            r12 = r32
            goto L_0x0187
        L_0x0197:
            r24 = r32
            r33 = r0
            r32 = r1
            r1 = r16
            r16 = r24
            r0 = r15
            r24 = r3
            r3 = r32
            r32 = r2
            r2 = r33
            r33 = r4
            r4 = r24
            r25 = r6
            r6 = r5
            r26 = r7
            r7 = r25
            r27 = r8
            r8 = r26
            r28 = r9
            r9 = r27
            r29 = r10
            r10 = r28
            r11 = r12
            r12 = r16
            r16 = r14
            r14 = r29
        L_0x01c8:
            int r5 = r0.writePosition     // Catch:{ all -> 0x02cc }
            r0.OoooO0(r3, r5, r11)     // Catch:{ all -> 0x02cc }
            kotlin.jvm.internal.Ref$IntRef r5 = new kotlin.jvm.internal.Ref$IntRef     // Catch:{ all -> 0x02cc }
            r5.<init>()     // Catch:{ all -> 0x02cc }
            r34 = r7
            java.nio.ByteBuffer r7 = r2.o0ooOOo()     // Catch:{ all -> 0x02c8 }
            if (r7 != 0) goto L_0x01e8
            r22 = r0
            r21 = r1
            r1 = r5
            r17 = r8
            r18 = r9
            r19 = r12
            r9 = r6
            goto L_0x0258
        L_0x01e8:
            r17 = r8
            java.lang.Object r8 = r2._state     // Catch:{ all -> 0x02c6 }
            oOOO0O0O.ooo0o.OooO0oO r8 = (oOOO0O0O.ooo0o.C10005OooO0oO) r8     // Catch:{ all -> 0x02c6 }
            oOOO0O0O.ooo0o.OooO r8 = r8.Wja3o2vx62     // Catch:{ all -> 0x02c2 }
            r18 = r9
            int r9 = r8._availableForRead$internal     // Catch:{ all -> 0x02b8 }
            if (r9 != 0) goto L_0x0211
            r2.o00ooo()     // Catch:{ all -> 0x0205 }
            r2.o0O0O00()     // Catch:{ all -> 0x0205 }
            r22 = r0
            r21 = r1
            r1 = r5
            r9 = r6
            r19 = r12
            goto L_0x0258
        L_0x0205:
            r0 = move-exception
            r14 = r33
            r6 = r34
            r9 = r12
            r5 = r16
            r7 = r17
            goto L_0x03d5
        L_0x0211:
            int r9 = r7.remaining()     // Catch:{ all -> 0x02b8 }
            r19 = r12
            long r12 = (long) r9
            int r9 = r3.remaining()     // Catch:{ all -> 0x02b0 }
            r22 = r0
            r21 = r1
            long r0 = (long) r9     // Catch:{ all -> 0x02b0 }
            r23 = r5
            r9 = r6
            long r5 = r10.element     // Catch:{ all -> 0x02b0 }
            long r5 = r14 - r5
            long r0 = java.lang.Math.min(r0, r5)     // Catch:{ all -> 0x02b0 }
            long r0 = java.lang.Math.min(r12, r0)     // Catch:{ all -> 0x02b0 }
            int r0 = (int) r0     // Catch:{ all -> 0x02b0 }
            int r0 = r4.OooO0O0(r0)     // Catch:{ all -> 0x02b0 }
            if (r0 > 0) goto L_0x023a
            r1 = r23
            goto L_0x0252
        L_0x023a:
            boolean r1 = r8.OooO00o(r0)     // Catch:{ all -> 0x02b0 }
            if (r1 == 0) goto L_0x02b2
            int r1 = r7.position()     // Catch:{ all -> 0x02b0 }
            int r1 = r1 + r0
            r7.limit(r1)     // Catch:{ all -> 0x02b0 }
            r3.put(r7)     // Catch:{ all -> 0x02b0 }
            r1 = r23
            r1.element = r0     // Catch:{ all -> 0x02b0 }
            r2.Oooo000(r7, r8, r0)     // Catch:{ all -> 0x02b0 }
        L_0x0252:
            r2.o00ooo()     // Catch:{ all -> 0x02ae }
            r2.o0O0O00()     // Catch:{ all -> 0x02ae }
        L_0x0258:
            int r0 = r1.element     // Catch:{ all -> 0x02ae }
            if (r0 > 0) goto L_0x0270
            r4 = r33
            r6 = r34
            r0 = r2
            r5 = r9
            r9 = r10
            r10 = r14
            r14 = r16
            r7 = r17
            r8 = r18
            r12 = r19
            r2 = r32
            goto L_0x02e0
        L_0x0270:
            r5 = r22
            r5.Oooo00O(r3, r4, r0)     // Catch:{ all -> 0x02ae }
            long r6 = r10.element     // Catch:{ all -> 0x02ae }
            int r0 = r1.element     // Catch:{ all -> 0x02ae }
            long r12 = (long) r0     // Catch:{ all -> 0x02ae }
            long r6 = r6 + r12
            r10.element = r6     // Catch:{ all -> 0x02ae }
            int r11 = r11 - r0
            if (r11 == 0) goto L_0x0282
            if (r9 == 0) goto L_0x0286
        L_0x0282:
            r1 = 1
            r5.Oooo0oO(r1)     // Catch:{ all -> 0x02ae }
        L_0x0286:
            r6 = r34
            r0 = r2
            r1 = r3
            r3 = r4
            r7 = r17
            r8 = r18
            r2 = r32
            r4 = r33
            r32 = r19
            r24 = r14
            r15 = r5
            r5 = r9
            r9 = r10
            r10 = r24
            r14 = r16
            r16 = r21
            goto L_0x012e
        L_0x02a2:
            r14 = r33
            r6 = r34
            r5 = r16
            r7 = r17
            r9 = r19
            goto L_0x03d5
        L_0x02ae:
            r0 = move-exception
            goto L_0x02a2
        L_0x02b0:
            r0 = move-exception
            goto L_0x02bb
        L_0x02b2:
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch:{ all -> 0x02b0 }
            r0.<init>()     // Catch:{ all -> 0x02b0 }
            throw r0     // Catch:{ all -> 0x02b0 }
        L_0x02b8:
            r0 = move-exception
            r19 = r12
        L_0x02bb:
            r2.o00ooo()     // Catch:{ all -> 0x02ae }
            r2.o0O0O00()     // Catch:{ all -> 0x02ae }
            throw r0     // Catch:{ all -> 0x02ae }
        L_0x02c2:
            r0 = move-exception
        L_0x02c3:
            r19 = r12
            goto L_0x02a2
        L_0x02c6:
            r0 = move-exception
            goto L_0x02c3
        L_0x02c8:
            r0 = move-exception
        L_0x02c9:
            r17 = r8
            goto L_0x02c3
        L_0x02cc:
            r0 = move-exception
            r34 = r7
            goto L_0x02c9
        L_0x02d0:
            r0 = move-exception
            r16 = r32
            r5 = r14
            r9 = r16
            goto L_0x00c6
        L_0x02d8:
            r21 = r16
            r16 = r32
            r33 = r0
            r12 = r16
        L_0x02e0:
            boolean r1 = r6.BsUTWEAMAI()     // Catch:{ all -> 0x03c2 }
            if (r1 != 0) goto L_0x02ea
            boolean r1 = r7.autoFlush     // Catch:{ all -> 0x03c2 }
            if (r1 == 0) goto L_0x02f2
        L_0x02ea:
            r1 = 1
            goto L_0x02ef
        L_0x02ec:
            r14 = r4
            goto L_0x0405
        L_0x02ef:
            r7.Oooo0oO(r1)     // Catch:{ all -> 0x03c2 }
        L_0x02f2:
            if (r7 == r14) goto L_0x0301
            r32 = r0
            long r0 = r14.totalBytesWritten     // Catch:{ all -> 0x03c2 }
            r33 = r2
            long r2 = r7.totalBytesWritten     // Catch:{ all -> 0x03c2 }
            long r2 = r2 - r12
            long r0 = r0 + r2
            r14.totalBytesWritten = r0     // Catch:{ all -> 0x03c2 }
            goto L_0x0305
        L_0x0301:
            r32 = r0
            r33 = r2
        L_0x0305:
            r7.oo000o()     // Catch:{ all -> 0x03c2 }
            r7.o0O0O00()     // Catch:{ all -> 0x03c2 }
            r0 = r32
            r6 = r33
            r14 = r4
            r2 = r5
            r7 = r9
            r4 = r10
        L_0x0313:
            if (r8 == 0) goto L_0x0332
            boolean r1 = r0.o0OO00O(r8)     // Catch:{ all -> 0x0051 }
            if (r1 == 0) goto L_0x031d
            goto L_0x03f4
        L_0x031d:
            java.lang.Object r1 = r0._state     // Catch:{ all -> 0x0051 }
            oOOO0O0O.ooo0o.OooO0oO r1 = (oOOO0O0O.ooo0o.C10005OooO0oO) r1     // Catch:{ all -> 0x0051 }
            oOOO0O0O.ooo0o.OooO r1 = r1.Wja3o2vx62     // Catch:{ all -> 0x0051 }
            boolean r1 = r1.eyd3OXAZgV()     // Catch:{ all -> 0x0051 }
            if (r1 == 0) goto L_0x0332
            r0.o00oO0O()     // Catch:{ all -> 0x0051 }
            r1 = r31
            r3 = r21
            goto L_0x00f7
        L_0x0332:
            long r9 = r7.element     // Catch:{ all -> 0x0051 }
            int r1 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r1 >= 0) goto L_0x03f4
            r1 = 1
            r14.Oooo0oO(r1)     // Catch:{ all -> 0x0051 }
            int r1 = r0.OooO00o()     // Catch:{ all -> 0x0051 }
            if (r1 != 0) goto L_0x0393
            r6.L$0 = r14     // Catch:{ all -> 0x0051 }
            r6.L$1 = r0     // Catch:{ all -> 0x0051 }
            r6.L$2 = r8     // Catch:{ all -> 0x0051 }
            r6.L$3 = r7     // Catch:{ all -> 0x0051 }
            r1 = 0
            r6.L$4 = r1     // Catch:{ all -> 0x0051 }
            r6.L$5 = r1     // Catch:{ all -> 0x0051 }
            r6.L$6 = r1     // Catch:{ all -> 0x0051 }
            r6.L$7 = r1     // Catch:{ all -> 0x0051 }
            r6.L$8 = r1     // Catch:{ all -> 0x0051 }
            r6.L$9 = r1     // Catch:{ all -> 0x0051 }
            r6.J$0 = r4     // Catch:{ all -> 0x0051 }
            r6.Z$0 = r2     // Catch:{ all -> 0x0051 }
            r1 = 2
            r6.label = r1     // Catch:{ all -> 0x0051 }
            r3 = 1
            java.lang.Object r9 = r0.Ooooooo(r3, r6)     // Catch:{ all -> 0x0051 }
            r3 = r21
            if (r9 != r3) goto L_0x0368
            return r3
        L_0x0368:
            r13 = r0
            r11 = r7
            r12 = r8
            r0 = r9
            r9 = r4
            r4 = r2
            r2 = r6
        L_0x036f:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ all -> 0x0051 }
            boolean r0 = r0.booleanValue()     // Catch:{ all -> 0x0051 }
            if (r0 == 0) goto L_0x0380
            if (r12 == 0) goto L_0x0389
            boolean r0 = r13.o0OO00O(r12)     // Catch:{ all -> 0x0051 }
            if (r0 == 0) goto L_0x0389
            goto L_0x0390
        L_0x0380:
            if (r12 == 0) goto L_0x0390
            boolean r0 = r13.o0OO00O(r12)     // Catch:{ all -> 0x0051 }
            if (r0 == 0) goto L_0x0389
            goto L_0x0390
        L_0x0389:
            r6 = r2
            r2 = r4
            r4 = r9
            r7 = r11
            r8 = r12
            r0 = r13
            goto L_0x0396
        L_0x0390:
            r2 = r4
            r7 = r11
            goto L_0x03f4
        L_0x0393:
            r3 = r21
            r1 = 2
        L_0x0396:
            oOOO0O0O.ooo0o.BsUTWEAMAI r9 = r14.joining     // Catch:{ all -> 0x0051 }
            if (r9 == 0) goto L_0x03be
            r6.L$0 = r14     // Catch:{ all -> 0x0051 }
            r6.L$1 = r0     // Catch:{ all -> 0x0051 }
            r6.L$2 = r8     // Catch:{ all -> 0x0051 }
            r6.L$3 = r7     // Catch:{ all -> 0x0051 }
            r9 = 0
            r6.L$4 = r9     // Catch:{ all -> 0x0051 }
            r6.L$5 = r9     // Catch:{ all -> 0x0051 }
            r6.L$6 = r9     // Catch:{ all -> 0x0051 }
            r6.L$7 = r9     // Catch:{ all -> 0x0051 }
            r6.L$8 = r9     // Catch:{ all -> 0x0051 }
            r6.L$9 = r9     // Catch:{ all -> 0x0051 }
            r6.J$0 = r4     // Catch:{ all -> 0x0051 }
            r6.Z$0 = r2     // Catch:{ all -> 0x0051 }
            r9 = 3
            r6.label = r9     // Catch:{ all -> 0x0051 }
            r10 = 1
            java.lang.Object r11 = r14.o000000(r10, r6)     // Catch:{ all -> 0x0051 }
            if (r11 != r3) goto L_0x03be
            return r3
        L_0x03be:
            r1 = r31
            goto L_0x00f7
        L_0x03c2:
            r0 = move-exception
            goto L_0x02ec
        L_0x03c5:
            java.lang.Throwable r0 = r15.eyd3OXAZgV()     // Catch:{ all -> 0x03d3 }
            oOOO0O0O.oO0O0oo0.C7731HISPj7KHQ7.HISPj7KHQ7(r0)     // Catch:{ all -> 0x03d3 }
            r0 = 0
            throw r0     // Catch:{ all -> 0x03d3 }
        L_0x03ce:
            r7 = r9
            r6 = r11
            r9 = r12
            r5 = r14
            goto L_0x03d5
        L_0x03d3:
            r0 = move-exception
            goto L_0x03ce
        L_0x03d5:
            boolean r1 = r6.BsUTWEAMAI()     // Catch:{ all -> 0x0051 }
            if (r1 != 0) goto L_0x03df
            boolean r1 = r7.autoFlush     // Catch:{ all -> 0x0051 }
            if (r1 == 0) goto L_0x03e3
        L_0x03df:
            r1 = 1
            r7.Oooo0oO(r1)     // Catch:{ all -> 0x0051 }
        L_0x03e3:
            if (r7 == r5) goto L_0x03ed
            long r1 = r5.totalBytesWritten     // Catch:{ all -> 0x0051 }
            long r3 = r7.totalBytesWritten     // Catch:{ all -> 0x0051 }
            long r3 = r3 - r9
            long r1 = r1 + r3
            r5.totalBytesWritten = r1     // Catch:{ all -> 0x0051 }
        L_0x03ed:
            r7.oo000o()     // Catch:{ all -> 0x0051 }
            r7.o0O0O00()     // Catch:{ all -> 0x0051 }
            throw r0     // Catch:{ all -> 0x0051 }
        L_0x03f4:
            if (r2 == 0) goto L_0x03fa
            r1 = 1
            r14.Oooo0oO(r1)     // Catch:{ all -> 0x0051 }
        L_0x03fa:
            long r0 = r7.element     // Catch:{ all -> 0x0051 }
            java.lang.Long r2 = new java.lang.Long     // Catch:{ all -> 0x0051 }
            r2.<init>(r0)     // Catch:{ all -> 0x0051 }
            return r2
        L_0x0402:
            r0 = move-exception
            r14 = r31
        L_0x0405:
            r14.BsUTWEAMAI(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.Oooo0O0(io.ktor.utils.io.HISPj7KHQ7, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final C10005OooO0oO Oooo0OO() {
        return (C10005OooO0oO) this._state;
    }

    public final void Oooo0o(BsUTWEAMAI bsUTWEAMAI) {
        oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv = (oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed;
        if (eyd3oxazgv != null) {
            this.joining = null;
            if (!bsUTWEAMAI.eyd3OXAZgV()) {
                bsUTWEAMAI.DxDJysLV5r().Oooo0oO(1);
                bsUTWEAMAI.Wja3o2vx62();
                return;
            }
            C10005OooO0oO oooO0oO = (C10005OooO0oO) bsUTWEAMAI.DxDJysLV5r()._state;
            boolean z = (oooO0oO instanceof OooO0o) || (oooO0oO instanceof C10003OooO0Oo);
            if (eyd3oxazgv.Wja3o2vx62() != null || !z) {
                bsUTWEAMAI.DxDJysLV5r().BsUTWEAMAI(eyd3oxazgv.Wja3o2vx62());
            } else {
                bsUTWEAMAI.DxDJysLV5r().Oooo0oO(1);
            }
            bsUTWEAMAI.Wja3o2vx62();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x007e, code lost:
        if (((java.lang.Boolean) r14).booleanValue() != false) goto L_0x0046;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Oooo0o0(long r10, long r12, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r14) {
        /*
            r9 = this;
            boolean r0 = r14 instanceof io.ktor.utils.io.ByteBufferChannel$discardSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            io.ktor.utils.io.ByteBufferChannel$discardSuspend$1 r0 = (io.ktor.utils.io.ByteBufferChannel$discardSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$discardSuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$discardSuspend$1
            r0.<init>(r9, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            long r10 = r0.J$0
            java.lang.Object r12 = r0.L$1
            kotlin.jvm.internal.Ref$LongRef r12 = (kotlin.jvm.internal.Ref$LongRef) r12
            java.lang.Object r13 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r13 = (io.ktor.utils.io.HISPj7KHQ7) r13
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x0078
        L_0x0031:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0039:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            kotlin.jvm.internal.Ref$LongRef r14 = new kotlin.jvm.internal.Ref$LongRef
            r14.<init>()
            r14.element = r10
            r10 = r12
            r12 = r14
            r13 = r9
        L_0x0046:
            long r4 = r12.element
            int r14 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r14 >= 0) goto L_0x00a9
            java.nio.ByteBuffer r14 = r13.o0ooOOo()
            if (r14 != 0) goto L_0x0053
            goto L_0x0063
        L_0x0053:
            java.lang.Object r2 = r13._state
            oOOO0O0O.ooo0o.OooO0oO r2 = (oOOO0O0O.ooo0o.C10005OooO0oO) r2
            oOOO0O0O.ooo0o.OooO r2 = r2.Wja3o2vx62
            int r4 = r2._availableForRead$internal     // Catch:{ all -> 0x00a1 }
            if (r4 != 0) goto L_0x0081
            r13.o00ooo()
            r13.o0O0O00()
        L_0x0063:
            boolean r14 = r13.OooOo0O()
            if (r14 != 0) goto L_0x00a9
            r0.L$0 = r13
            r0.L$1 = r12
            r0.J$0 = r10
            r0.label = r3
            java.lang.Object r14 = r13.OoooooO(r3, r0)
            if (r14 != r1) goto L_0x0078
            return r1
        L_0x0078:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 != 0) goto L_0x0046
            goto L_0x00a9
        L_0x0081:
            long r4 = r12.element     // Catch:{ all -> 0x00a1 }
            long r4 = r10 - r4
            r6 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r4 = java.lang.Math.min(r6, r4)     // Catch:{ all -> 0x00a1 }
            int r4 = (int) r4     // Catch:{ all -> 0x00a1 }
            int r4 = r2.OyIbF7L6XB(r4)     // Catch:{ all -> 0x00a1 }
            r13.Oooo000(r14, r2, r4)     // Catch:{ all -> 0x00a1 }
            long r5 = r12.element     // Catch:{ all -> 0x00a1 }
            long r7 = (long) r4     // Catch:{ all -> 0x00a1 }
            long r5 = r5 + r7
            r12.element = r5     // Catch:{ all -> 0x00a1 }
            r13.o00ooo()
            r13.o0O0O00()
            goto L_0x0046
        L_0x00a1:
            r10 = move-exception
            r13.o00ooo()
            r13.o0O0O00()
            throw r10
        L_0x00a9:
            long r10 = r12.element
            java.lang.Long r12 = new java.lang.Long
            r12.<init>(r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.Oooo0o0(long, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void Oooo0oO(int i) {
        C10005OooO0oO oooO0oO;
        C10004OooO0o0 oooO0o0;
        HISPj7KHQ7 DxDJysLV5r;
        BsUTWEAMAI bsUTWEAMAI = this.joining;
        if (!(bsUTWEAMAI == null || (DxDJysLV5r = bsUTWEAMAI.DxDJysLV5r()) == null)) {
            DxDJysLV5r.flush();
        }
        do {
            oooO0oO = (C10005OooO0oO) this._state;
            oooO0o0 = C10004OooO0o0.eyd3OXAZgV;
            if (oooO0oO != oooO0o0) {
                oooO0oO.Wja3o2vx62.eyd3OXAZgV();
            } else {
                return;
            }
        } while (oooO0oO != ((C10005OooO0oO) this._state));
        int i2 = oooO0oO.Wja3o2vx62._availableForWrite$internal;
        if (oooO0oO.Wja3o2vx62._availableForRead$internal >= 1) {
            o00oO0o();
        }
        BsUTWEAMAI bsUTWEAMAI2 = this.joining;
        if (i2 < i) {
            return;
        }
        if (bsUTWEAMAI2 == null || ((C10005OooO0oO) this._state) == oooO0o0) {
            o00oO0O();
        }
    }

    public final BsUTWEAMAI Oooo0oo() {
        return this.joining;
    }

    public final Object OoooO(int i, Function1 function1, ContinuationImpl continuationImpl) {
        if (i >= 0) {
            ByteBuffer o0ooOOo = o0ooOOo();
            boolean z = false;
            if (o0ooOOo != null) {
                OooO oooO = ((C10005OooO0oO) this._state).Wja3o2vx62;
                try {
                    if (oooO._availableForRead$internal != 0) {
                        int i2 = oooO._availableForRead$internal;
                        if (i2 > 0) {
                            if (i2 >= i) {
                                int position = o0ooOOo.position();
                                int limit = o0ooOOo.limit();
                                function1.invoke(o0ooOOo);
                                if (limit == o0ooOOo.limit()) {
                                    int position2 = o0ooOOo.position() - position;
                                    if (position2 < 0) {
                                        throw new IllegalStateException("Position has been moved backward: pushback is not supported.".toString());
                                    } else if (oooO.OooO00o(position2)) {
                                        Oooo000(o0ooOOo, oooO, position2);
                                        z = true;
                                    } else {
                                        throw new IllegalStateException("Check failed.".toString());
                                    }
                                } else {
                                    throw new IllegalStateException("Buffer limit modified.".toString());
                                }
                            }
                        }
                    }
                } finally {
                    o00ooo();
                    o0O0O00();
                }
            }
            if (z) {
                return Unit.INSTANCE;
            }
            if (!OooOo0O() || i <= 0) {
                Object Ooooo00 = Ooooo00(i, function1, continuationImpl);
                return Ooooo00 == CoroutineSingletons.COROUTINE_SUSPENDED ? Ooooo00 : Unit.INSTANCE;
            }
            throw new EOFException(OooOOO0.SJowARcXwM("Got EOF but at least ", i, " bytes were expected"));
        }
        throw new IllegalArgumentException("min should be positive or zero".toString());
    }

    public final void OoooO0(ByteBuffer byteBuffer, int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (i2 >= 0) {
            int capacity = byteBuffer.capacity() - this.reservedSize;
            int i3 = i2 + i;
            if (i3 <= capacity) {
                capacity = i3;
            }
            byteBuffer.limit(capacity);
            byteBuffer.position(i);
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final void OoooO0O(int i, ByteBuffer byteBuffer) {
        C8255OooO0o0.OooOOO0(byteBuffer, "buffer");
        OoooO0(byteBuffer, this.writePosition, i);
    }

    public final int OoooOO0(int i, int i2, byte[] bArr) {
        ByteBuffer o0ooOOo = o0ooOOo();
        int i3 = 0;
        if (o0ooOOo != null) {
            OooO oooO = ((C10005OooO0oO) this._state).Wja3o2vx62;
            try {
                if (oooO._availableForRead$internal != 0) {
                    int capacity = o0ooOOo.capacity() - this.reservedSize;
                    while (true) {
                        int i4 = i2 - i3;
                        if (i4 == 0) {
                            break;
                        }
                        int i5 = this.readPosition;
                        int OyIbF7L6XB = oooO.OyIbF7L6XB(Math.min(capacity - i5, i4));
                        if (OyIbF7L6XB == 0) {
                            break;
                        }
                        o0ooOOo.limit(i5 + OyIbF7L6XB);
                        o0ooOOo.position(i5);
                        o0ooOOo.get(bArr, i + i3, OyIbF7L6XB);
                        Oooo000(o0ooOOo, oooO, OyIbF7L6XB);
                        i3 += OyIbF7L6XB;
                    }
                }
            } finally {
                o00ooo();
                o0O0O00();
            }
        }
        return i3;
    }

    public final Object OoooOOo(ByteBuffer byteBuffer, C9872eyd3OXAZgV eyd3oxazgv) {
        int o000oOoO = o000oOoO(byteBuffer);
        if (o000oOoO == 0 && ((oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed) != null) {
            o000oOoO = ((C10005OooO0oO) this._state).Wja3o2vx62.eyd3OXAZgV() ? o000oOoO(byteBuffer) : -1;
        } else if (o000oOoO <= 0 && byteBuffer.hasRemaining()) {
            return OoooOoo(byteBuffer, eyd3oxazgv);
        }
        return new Integer(o000oOoO);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OoooOo0(oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.utils.io.ByteBufferChannel$readAvailableSuspend$3
            if (r0 == 0) goto L_0x0013
            r0 = r7
            io.ktor.utils.io.ByteBufferChannel$readAvailableSuspend$3 r0 = (io.ktor.utils.io.ByteBufferChannel$readAvailableSuspend$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$readAvailableSuspend$3 r0 = new io.ktor.utils.io.ByteBufferChannel$readAvailableSuspend$3
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003e
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x006c
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0032:
            java.lang.Object r6 = r0.L$1
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r6 = (oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV) r6
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r2 = (io.ktor.utils.io.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x004f
        L_0x003e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = r5.OoooooO(r4, r0)
            if (r7 != r1) goto L_0x004e
            return r1
        L_0x004e:
            r2 = r5
        L_0x004f:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L_0x005e
            java.lang.Integer r6 = new java.lang.Integer
            r7 = -1
            r6.<init>(r7)
            return r6
        L_0x005e:
            r7 = 0
            r0.L$0 = r7
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r7 = r2.OooO0o(r6, r0)
            if (r7 != r1) goto L_0x006c
            return r1
        L_0x006c:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.OoooOo0(oOOO0O0O.oO0O0ooo.eyd3OXAZgV, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OoooOoO(byte[] r6, int r7, int r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof io.ktor.utils.io.ByteBufferChannel$readAvailableSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            io.ktor.utils.io.ByteBufferChannel$readAvailableSuspend$1 r0 = (io.ktor.utils.io.ByteBufferChannel$readAvailableSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$readAvailableSuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$readAvailableSuspend$1
            r0.<init>(r5, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0042
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0074
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0032:
            int r8 = r0.I$1
            int r7 = r0.I$0
            java.lang.Object r6 = r0.L$1
            byte[] r6 = (byte[]) r6
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r2 = (io.ktor.utils.io.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0057
        L_0x0042:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.I$0 = r7
            r0.I$1 = r8
            r0.label = r4
            java.lang.Object r9 = r5.OoooooO(r4, r0)
            if (r9 != r1) goto L_0x0056
            return r1
        L_0x0056:
            r2 = r5
        L_0x0057:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L_0x0066
            java.lang.Integer r6 = new java.lang.Integer
            r7 = -1
            r6.<init>(r7)
            return r6
        L_0x0066:
            r9 = 0
            r0.L$0 = r9
            r0.L$1 = r9
            r0.label = r3
            java.lang.Object r9 = r2.OooOOOO(r6, r7, r8, r0)
            if (r9 != r1) goto L_0x0074
            return r1
        L_0x0074:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.OoooOoO(byte[], int, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OoooOoo(java.nio.ByteBuffer r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.utils.io.ByteBufferChannel$readAvailableSuspend$2
            if (r0 == 0) goto L_0x0013
            r0 = r7
            io.ktor.utils.io.ByteBufferChannel$readAvailableSuspend$2 r0 = (io.ktor.utils.io.ByteBufferChannel$readAvailableSuspend$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$readAvailableSuspend$2 r0 = new io.ktor.utils.io.ByteBufferChannel$readAvailableSuspend$2
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003e
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x006c
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0032:
            java.lang.Object r6 = r0.L$1
            java.nio.ByteBuffer r6 = (java.nio.ByteBuffer) r6
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r2 = (io.ktor.utils.io.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x004f
        L_0x003e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = r5.OoooooO(r4, r0)
            if (r7 != r1) goto L_0x004e
            return r1
        L_0x004e:
            r2 = r5
        L_0x004f:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L_0x005e
            java.lang.Integer r6 = new java.lang.Integer
            r7 = -1
            r6.<init>(r7)
            return r6
        L_0x005e:
            r7 = 0
            r0.L$0 = r7
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r7 = r2.OoooOOo(r6, r0)
            if (r7 != r1) goto L_0x006c
            return r1
        L_0x006c:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.OoooOoo(java.nio.ByteBuffer, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Ooooo00(int r6, kotlin.jvm.functions.Function1 r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteBufferChannel$readBlockSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            io.ktor.utils.io.ByteBufferChannel$readBlockSuspend$1 r0 = (io.ktor.utils.io.ByteBufferChannel$readBlockSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$readBlockSuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$readBlockSuspend$1
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0040
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0081
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0032:
            int r6 = r0.I$0
            java.lang.Object r7 = r0.L$1
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r2 = (io.ktor.utils.io.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0058
        L_0x0040:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            if (r6 >= r4) goto L_0x0047
            r8 = r4
            goto L_0x0048
        L_0x0047:
            r8 = r6
        L_0x0048:
            r0.L$0 = r5
            r0.L$1 = r7
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r8 = r5.OoooooO(r8, r0)
            if (r8 != r1) goto L_0x0057
            return r1
        L_0x0057:
            r2 = r5
        L_0x0058:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L_0x0073
            if (r6 > 0) goto L_0x0065
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x0065:
            java.io.EOFException r7 = new java.io.EOFException
            java.lang.String r8 = "Got EOF but at least "
            java.lang.String r0 = " bytes were expected"
            java.lang.String r6 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r8, r6, r0)
            r7.<init>(r6)
            throw r7
        L_0x0073:
            r8 = 0
            r0.L$0 = r8
            r0.L$1 = r8
            r0.label = r3
            java.lang.Object r6 = r2.OoooO(r6, r7, r0)
            if (r6 != r1) goto L_0x0081
            return r1
        L_0x0081:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.Ooooo00(int, kotlin.jvm.functions.Function1, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Ooooo0o(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof io.ktor.utils.io.ByteBufferChannel$readDouble$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            io.ktor.utils.io.ByteBufferChannel$readDouble$1 r0 = (io.ktor.utils.io.ByteBufferChannel$readDouble$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$readDouble$1 r0 = new io.ktor.utils.io.ByteBufferChannel$readDouble$1
            r0.<init>(r10, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            int r2 = r0.I$0
            java.lang.Object r4 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r4 = (io.ktor.utils.io.HISPj7KHQ7) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x00a5
        L_0x002e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0036:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            r11 = 8
            r4 = r10
            r2 = r11
        L_0x003d:
            kotlin.jvm.internal.Ref$ObjectRef r11 = new kotlin.jvm.internal.Ref$ObjectRef
            r11.<init>()
            java.nio.ByteBuffer r5 = r4.o0ooOOo()
            r6 = 0
            if (r5 != 0) goto L_0x004a
            goto L_0x007b
        L_0x004a:
            java.lang.Object r7 = r4._state
            oOOO0O0O.ooo0o.OooO0oO r7 = (oOOO0O0O.ooo0o.C10005OooO0oO) r7
            oOOO0O0O.ooo0o.OooO r7 = r7.Wja3o2vx62
            int r8 = r7._availableForRead$internal     // Catch:{ all -> 0x00bc }
            if (r8 != 0) goto L_0x005b
        L_0x0054:
            r4.o00ooo()
            r4.o0O0O00()
            goto L_0x007b
        L_0x005b:
            boolean r8 = r7.OooO00o(r2)     // Catch:{ all -> 0x00bc }
            if (r8 != 0) goto L_0x0062
            goto L_0x0054
        L_0x0062:
            int r6 = r5.remaining()     // Catch:{ all -> 0x00bc }
            if (r6 >= r2) goto L_0x006b
            o0ooOO0(r2, r5)     // Catch:{ all -> 0x00bc }
        L_0x006b:
            long r8 = r5.getLong()     // Catch:{ all -> 0x00bc }
            java.lang.Long r6 = new java.lang.Long     // Catch:{ all -> 0x00bc }
            r6.<init>(r8)     // Catch:{ all -> 0x00bc }
            r11.element = r6     // Catch:{ all -> 0x00bc }
            r4.Oooo000(r5, r7, r2)     // Catch:{ all -> 0x00bc }
            r6 = r3
            goto L_0x0054
        L_0x007b:
            if (r6 == 0) goto L_0x0098
            T r11 = r11.element
            if (r11 == 0) goto L_0x0091
            java.lang.Number r11 = (java.lang.Number) r11
            long r0 = r11.longValue()
            double r0 = java.lang.Double.longBitsToDouble(r0)
            java.lang.Double r11 = new java.lang.Double
            r11.<init>(r0)
            return r11
        L_0x0091:
            java.lang.String r11 = "result"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r11)
            r11 = 0
            throw r11
        L_0x0098:
            r0.L$0 = r4
            r0.I$0 = r2
            r0.label = r3
            java.lang.Object r11 = r4.OoooooO(r2, r0)
            if (r11 != r1) goto L_0x00a5
            return r1
        L_0x00a5:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L_0x00ae
            goto L_0x003d
        L_0x00ae:
            kotlinx.coroutines.channels.ClosedReceiveChannelException r11 = new kotlinx.coroutines.channels.ClosedReceiveChannelException
            java.lang.String r0 = "EOF while "
            java.lang.String r1 = " bytes expected"
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r0, r2, r1)
            r11.<init>(r0)
            throw r11
        L_0x00bc:
            r11 = move-exception
            r4.o00ooo()
            r4.o0O0O00()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.Ooooo0o(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooooO0(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof io.ktor.utils.io.ByteBufferChannel$readFloat$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            io.ktor.utils.io.ByteBufferChannel$readFloat$1 r0 = (io.ktor.utils.io.ByteBufferChannel$readFloat$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$readFloat$1 r0 = new io.ktor.utils.io.ByteBufferChannel$readFloat$1
            r0.<init>(r9, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            int r2 = r0.I$0
            java.lang.Object r4 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r4 = (io.ktor.utils.io.HISPj7KHQ7) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x00a4
        L_0x002e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0036:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r10 = 4
            r4 = r9
            r2 = r10
        L_0x003c:
            kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
            r10.<init>()
            java.nio.ByteBuffer r5 = r4.o0ooOOo()
            r6 = 0
            if (r5 != 0) goto L_0x0049
            goto L_0x007a
        L_0x0049:
            java.lang.Object r7 = r4._state
            oOOO0O0O.ooo0o.OooO0oO r7 = (oOOO0O0O.ooo0o.C10005OooO0oO) r7
            oOOO0O0O.ooo0o.OooO r7 = r7.Wja3o2vx62
            int r8 = r7._availableForRead$internal     // Catch:{ all -> 0x00bb }
            if (r8 != 0) goto L_0x005a
        L_0x0053:
            r4.o00ooo()
            r4.o0O0O00()
            goto L_0x007a
        L_0x005a:
            boolean r8 = r7.OooO00o(r2)     // Catch:{ all -> 0x00bb }
            if (r8 != 0) goto L_0x0061
            goto L_0x0053
        L_0x0061:
            int r6 = r5.remaining()     // Catch:{ all -> 0x00bb }
            if (r6 >= r2) goto L_0x006a
            o0ooOO0(r2, r5)     // Catch:{ all -> 0x00bb }
        L_0x006a:
            int r6 = r5.getInt()     // Catch:{ all -> 0x00bb }
            java.lang.Integer r8 = new java.lang.Integer     // Catch:{ all -> 0x00bb }
            r8.<init>(r6)     // Catch:{ all -> 0x00bb }
            r10.element = r8     // Catch:{ all -> 0x00bb }
            r4.Oooo000(r5, r7, r2)     // Catch:{ all -> 0x00bb }
            r6 = r3
            goto L_0x0053
        L_0x007a:
            if (r6 == 0) goto L_0x0097
            T r10 = r10.element
            if (r10 == 0) goto L_0x0090
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            float r10 = java.lang.Float.intBitsToFloat(r10)
            java.lang.Float r0 = new java.lang.Float
            r0.<init>(r10)
            return r0
        L_0x0090:
            java.lang.String r10 = "result"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r10)
            r10 = 0
            throw r10
        L_0x0097:
            r0.L$0 = r4
            r0.I$0 = r2
            r0.label = r3
            java.lang.Object r10 = r4.OoooooO(r2, r0)
            if (r10 != r1) goto L_0x00a4
            return r1
        L_0x00a4:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L_0x00ad
            goto L_0x003c
        L_0x00ad:
            kotlinx.coroutines.channels.ClosedReceiveChannelException r10 = new kotlinx.coroutines.channels.ClosedReceiveChannelException
            java.lang.String r0 = "EOF while "
            java.lang.String r1 = " bytes expected"
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r0, r2, r1)
            r10.<init>(r0)
            throw r10
        L_0x00bb:
            r10 = move-exception
            r4.o00ooo()
            r4.o0O0O00()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.OooooO0(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooooOO(java.nio.ByteBuffer r6, int r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteBufferChannel$readFullySuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            io.ktor.utils.io.ByteBufferChannel$readFullySuspend$1 r0 = (io.ktor.utils.io.ByteBufferChannel$readFullySuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$readFullySuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$readFullySuspend$1
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            int r6 = r0.I$0
            java.lang.Object r7 = r0.L$1
            java.nio.ByteBuffer r7 = (java.nio.ByteBuffer) r7
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r2 = (io.ktor.utils.io.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0055
        L_0x0031:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0039:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            r2 = r5
        L_0x003d:
            boolean r8 = r6.hasRemaining()
            if (r8 == 0) goto L_0x0083
            r0.L$0 = r2
            r0.L$1 = r6
            r0.I$0 = r7
            r0.label = r3
            java.lang.Object r8 = r2.OoooooO(r3, r0)
            if (r8 != r1) goto L_0x0052
            return r1
        L_0x0052:
            r4 = r7
            r7 = r6
            r6 = r4
        L_0x0055:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x0066
            int r8 = r2.o000oOoO(r7)
            int r6 = r6 + r8
            r4 = r7
            r7 = r6
            r6 = r4
            goto L_0x003d
        L_0x0066:
            kotlinx.coroutines.channels.ClosedReceiveChannelException r6 = new kotlinx.coroutines.channels.ClosedReceiveChannelException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "Unexpected EOF: expected "
            r8.<init>(r0)
            int r7 = r7.remaining()
            r8.append(r7)
            java.lang.String r7 = " more bytes"
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            r6.<init>(r7)
            throw r6
        L_0x0083:
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.OooooOO(java.nio.ByteBuffer, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooooOo(byte[] r8, int r9, int r10, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof io.ktor.utils.io.ByteBufferChannel$readFullySuspend$3
            if (r0 == 0) goto L_0x0013
            r0 = r11
            io.ktor.utils.io.ByteBufferChannel$readFullySuspend$3 r0 = (io.ktor.utils.io.ByteBufferChannel$readFullySuspend$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$readFullySuspend$3 r0 = new io.ktor.utils.io.ByteBufferChannel$readFullySuspend$3
            r0.<init>(r7, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003d
            if (r2 != r3) goto L_0x0035
            int r8 = r0.I$2
            int r9 = r0.I$1
            int r10 = r0.I$0
            java.lang.Object r2 = r0.L$1
            byte[] r2 = (byte[]) r2
            java.lang.Object r4 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r4 = (io.ktor.utils.io.HISPj7KHQ7) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x005c
        L_0x0035:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            r11 = 0
            r4 = r7
        L_0x0042:
            r0.L$0 = r4
            r0.L$1 = r8
            r0.I$0 = r9
            r0.I$1 = r10
            r0.I$2 = r11
            r0.label = r3
            java.lang.Object r2 = r4.OoooooO(r3, r0)
            if (r2 != r1) goto L_0x0055
            return r1
        L_0x0055:
            r5 = r2
            r2 = r8
            r8 = r11
            r11 = r5
            r6 = r10
            r10 = r9
            r9 = r6
        L_0x005c:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L_0x0074
            int r10 = r10 + r8
            int r8 = r9 - r8
            int r11 = r4.OoooOO0(r10, r8, r2)
            if (r11 < r8) goto L_0x0070
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x0070:
            r9 = r10
            r10 = r8
            r8 = r2
            goto L_0x0042
        L_0x0074:
            kotlinx.coroutines.channels.ClosedReceiveChannelException r8 = new kotlinx.coroutines.channels.ClosedReceiveChannelException
            java.lang.String r10 = "Unexpected EOF: expected "
            java.lang.String r11 = " more bytes"
            java.lang.String r9 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r10, r9, r11)
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.OooooOo(byte[], int, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v0, resolved type: oOOO0O0O.oO0O0ooO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: oOOO0O0O.oO0O0ooO.DxDJysLV5r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v1, resolved type: oOOO0O0O.oO0O0ooO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: oOOO0O0O.oO0O0ooO.DxDJysLV5r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v2, resolved type: oOOO0O0O.oO0O0ooO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: oOOO0O0O.oO0O0ooO.DxDJysLV5r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: oOOO0O0O.oO0O0ooO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: oOOO0O0O.oO0O0ooO.DxDJysLV5r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v4, resolved type: oOOO0O0O.oO0O0ooO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: oOOO0O0O.oO0O0ooO.DxDJysLV5r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v5, resolved type: oOOO0O0O.oO0O0ooO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v8, resolved type: oOOO0O0O.oO0O0ooO.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v6, resolved type: oOOO0O0O.oO0O0ooO.DxDJysLV5r} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x006e A[Catch:{ all -> 0x003c, all -> 0x00bc }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x009b A[Catch:{ all -> 0x003c, all -> 0x00bc }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a4 A[Catch:{ all -> 0x003c, all -> 0x00bc }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00a9 A[Catch:{ all -> 0x003c, all -> 0x00bc }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00ae A[SYNTHETIC, Splitter:B:36:0x00ae] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b7 A[Catch:{ all -> 0x003c, all -> 0x00bc }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00bf A[Catch:{ all -> 0x003c, all -> 0x00bc }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Oooooo(long r12, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof io.ktor.utils.io.ByteBufferChannel$readRemainingSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            io.ktor.utils.io.ByteBufferChannel$readRemainingSuspend$1 r0 = (io.ktor.utils.io.ByteBufferChannel$readRemainingSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$readRemainingSuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$readRemainingSuspend$1
            r0.<init>(r11, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0047
            if (r2 != r4) goto L_0x003f
            java.lang.Object r12 = r0.L$4
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r12 = (oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV) r12
            java.lang.Object r13 = r0.L$3
            oOOO0O0O.oO0O0ooO.SJowARcXwM r13 = (oOOO0O0O.oO0O0ooO.C7743SJowARcXwM) r13
            java.lang.Object r2 = r0.L$2
            kotlin.jvm.internal.Ref$LongRef r2 = (kotlin.jvm.internal.Ref$LongRef) r2
            java.lang.Object r5 = r0.L$1
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r5 = (oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r) r5
            java.lang.Object r6 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r6 = (io.ktor.utils.io.HISPj7KHQ7) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)     // Catch:{ all -> 0x003c }
            goto L_0x009c
        L_0x003c:
            r12 = move-exception
            goto L_0x00c0
        L_0x003f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x0047:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r14 = new oOOO0O0O.oO0O0ooO.DxDJysLV5r
            r14.<init>()
            kotlin.jvm.internal.Ref$LongRef r2 = new kotlin.jvm.internal.Ref$LongRef     // Catch:{ all -> 0x00c4 }
            r2.<init>()     // Catch:{ all -> 0x00c4 }
            r2.element = r12     // Catch:{ all -> 0x00c4 }
            r12 = 0
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r12 = oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.DxDJysLV5r(r14, r4, r12)     // Catch:{ all -> 0x00c4 }
            r6 = r11
            r13 = r14
            r5 = r13
        L_0x005e:
            int r14 = r12.cWbN6pumKk()     // Catch:{ all -> 0x003c }
            int r7 = r12.OooO0O0()     // Catch:{ all -> 0x003c }
            int r14 = r14 - r7
            long r7 = (long) r14     // Catch:{ all -> 0x003c }
            long r9 = r2.element     // Catch:{ all -> 0x003c }
            int r14 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r14 <= 0) goto L_0x0072
            int r14 = (int) r9     // Catch:{ all -> 0x003c }
            r12.OooOO0O(r14)     // Catch:{ all -> 0x003c }
        L_0x0072:
            r14 = 6
            int r14 = OoooOOO(r6, r12, r3, r14)     // Catch:{ all -> 0x003c }
            long r7 = r2.element     // Catch:{ all -> 0x003c }
            long r9 = (long) r14     // Catch:{ all -> 0x003c }
            long r7 = r7 - r9
            r2.element = r7     // Catch:{ all -> 0x003c }
            r9 = 0
            int r14 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r14 <= 0) goto L_0x00a6
            boolean r14 = r6.OooOo0O()     // Catch:{ all -> 0x003c }
            if (r14 != 0) goto L_0x00a6
            r0.L$0 = r6     // Catch:{ all -> 0x003c }
            r0.L$1 = r5     // Catch:{ all -> 0x003c }
            r0.L$2 = r2     // Catch:{ all -> 0x003c }
            r0.L$3 = r13     // Catch:{ all -> 0x003c }
            r0.L$4 = r12     // Catch:{ all -> 0x003c }
            r0.label = r4     // Catch:{ all -> 0x003c }
            java.lang.Object r14 = r6.OoooooO(r4, r0)     // Catch:{ all -> 0x003c }
            if (r14 != r1) goto L_0x009c
            return r1
        L_0x009c:
            java.lang.Boolean r14 = (java.lang.Boolean) r14     // Catch:{ all -> 0x003c }
            boolean r14 = r14.booleanValue()     // Catch:{ all -> 0x003c }
            if (r14 == 0) goto L_0x00a6
            r14 = r4
            goto L_0x00a7
        L_0x00a6:
            r14 = r3
        L_0x00a7:
            if (r14 == 0) goto L_0x00ae
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r12 = oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.DxDJysLV5r(r13, r4, r12)     // Catch:{ all -> 0x003c }
            goto L_0x005e
        L_0x00ae:
            r13.eyd3OXAZgV()     // Catch:{ all -> 0x00bc }
            java.lang.Throwable r12 = r6.HISPj7KHQ7()     // Catch:{ all -> 0x00bc }
            if (r12 != 0) goto L_0x00bf
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r12 = r5.o000000()     // Catch:{ all -> 0x00bc }
            return r12
        L_0x00bc:
            r12 = move-exception
            r14 = r5
            goto L_0x00c5
        L_0x00bf:
            throw r12     // Catch:{ all -> 0x00bc }
        L_0x00c0:
            r13.eyd3OXAZgV()     // Catch:{ all -> 0x00bc }
            throw r12     // Catch:{ all -> 0x00bc }
        L_0x00c4:
            r12 = move-exception
        L_0x00c5:
            r14.close()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.Oooooo(long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0048 A[SYNTHETIC, Splitter:B:18:0x0048] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Oooooo0(int r7, oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r r8, java.nio.ByteBuffer r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof io.ktor.utils.io.ByteBufferChannel$readPacketSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            io.ktor.utils.io.ByteBufferChannel$readPacketSuspend$1 r0 = (io.ktor.utils.io.ByteBufferChannel$readPacketSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$readPacketSuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$readPacketSuspend$1
            r0.<init>(r6, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0042
            if (r2 != r3) goto L_0x003a
            int r7 = r0.I$0
            java.lang.Object r8 = r0.L$2
            java.nio.ByteBuffer r8 = (java.nio.ByteBuffer) r8
            java.lang.Object r9 = r0.L$1
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r9 = (oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r) r9
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r2 = (io.ktor.utils.io.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x0038 }
            r5 = r9
            r9 = r8
            r8 = r5
            goto L_0x007c
        L_0x0038:
            r7 = move-exception
            goto L_0x0096
        L_0x003a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0042:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r2 = r6
        L_0x0046:
            if (r7 <= 0) goto L_0x008a
            r9.clear()     // Catch:{ all -> 0x0055 }
            int r10 = r9.remaining()     // Catch:{ all -> 0x0055 }
            if (r10 <= r7) goto L_0x005a
            r9.limit(r7)     // Catch:{ all -> 0x0055 }
            goto L_0x005a
        L_0x0055:
            r7 = move-exception
            r5 = r9
            r9 = r8
            r8 = r5
            goto L_0x0096
        L_0x005a:
            r0.L$0 = r2     // Catch:{ all -> 0x0055 }
            r0.L$1 = r8     // Catch:{ all -> 0x0055 }
            r0.L$2 = r9     // Catch:{ all -> 0x0055 }
            r0.I$0 = r7     // Catch:{ all -> 0x0055 }
            r0.label = r3     // Catch:{ all -> 0x0055 }
            int r10 = r2.o000oOoO(r9)     // Catch:{ all -> 0x0055 }
            boolean r4 = r9.hasRemaining()     // Catch:{ all -> 0x0055 }
            if (r4 != 0) goto L_0x0075
            java.lang.Integer r4 = new java.lang.Integer     // Catch:{ all -> 0x0055 }
            r4.<init>(r10)     // Catch:{ all -> 0x0055 }
            r10 = r4
            goto L_0x0079
        L_0x0075:
            java.lang.Object r10 = r2.OooooOO(r9, r10, r0)     // Catch:{ all -> 0x0055 }
        L_0x0079:
            if (r10 != r1) goto L_0x007c
            return r1
        L_0x007c:
            java.lang.Number r10 = (java.lang.Number) r10     // Catch:{ all -> 0x0055 }
            int r10 = r10.intValue()     // Catch:{ all -> 0x0055 }
            r9.flip()     // Catch:{ all -> 0x0055 }
            oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooOOo(r8, r9)     // Catch:{ all -> 0x0055 }
            int r7 = r7 - r10
            goto L_0x0046
        L_0x008a:
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r7 = r8.o000000()     // Catch:{ all -> 0x0055 }
            oOOO0O0O.oO0OO00.BsUTWEAMAI r8 = oOOO0O0O.ooo0o.cWbN6pumKk.DxDJysLV5r()
            r8.o00000O0(r9)
            return r7
        L_0x0096:
            r9.close()     // Catch:{ all -> 0x009a }
            throw r7     // Catch:{ all -> 0x009a }
        L_0x009a:
            r7 = move-exception
            oOOO0O0O.oO0OO00.BsUTWEAMAI r9 = oOOO0O0O.ooo0o.cWbN6pumKk.DxDJysLV5r()
            r9.o00000O0(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.Oooooo0(int, oOOO0O0O.oO0O0ooO.DxDJysLV5r, java.nio.ByteBuffer, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final Object OoooooO(int i, C9872eyd3OXAZgV eyd3oxazgv) {
        if (((C10005OooO0oO) this._state).Wja3o2vx62._availableForRead$internal >= i) {
            return Boolean.TRUE;
        }
        oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv2 = (oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed;
        boolean z = true;
        if (eyd3oxazgv2 == null) {
            return i == 1 ? Ooooooo(1, eyd3oxazgv) : o0OoOo0(i, eyd3oxazgv);
        }
        Throwable Wja3o2vx622 = eyd3oxazgv2.Wja3o2vx62();
        if (Wja3o2vx622 == null) {
            OooO oooO = ((C10005OooO0oO) this._state).Wja3o2vx62;
            if (!oooO.eyd3OXAZgV() || oooO._availableForRead$internal < i) {
                z = false;
            }
            if (((C9872eyd3OXAZgV) this._readOp) == null) {
                return Boolean.valueOf(z);
            }
            throw new IllegalStateException("Read operation is already in progress");
        }
        C7731HISPj7KHQ7.HISPj7KHQ7(Wja3o2vx622);
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Ooooooo(int r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.ktor.utils.io.ByteBufferChannel$readSuspendImpl$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.ByteBufferChannel$readSuspendImpl$1 r0 = (io.ktor.utils.io.ByteBufferChannel$readSuspendImpl$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$readSuspendImpl$1 r0 = new io.ktor.utils.io.ByteBufferChannel$readSuspendImpl$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r5 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r5 = (io.ktor.utils.io.HISPj7KHQ7) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ all -> 0x002b }
            goto L_0x006a
        L_0x002b:
            r6 = move-exception
            goto L_0x006d
        L_0x002d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            java.lang.Object r6 = r4._state
            oOOO0O0O.ooo0o.OooO0oO r6 = (oOOO0O0O.ooo0o.C10005OooO0oO) r6
            oOOO0O0O.ooo0o.OooO r2 = r6.Wja3o2vx62
            int r2 = r2._availableForRead$internal
            if (r2 >= r5) goto L_0x0071
            oOOO0O0O.ooo0o.BsUTWEAMAI r2 = r4.joining
            if (r2 == 0) goto L_0x0054
            java.lang.Object r2 = r4._writeOp
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r2 = (oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV) r2
            if (r2 == 0) goto L_0x0054
            oOOO0O0O.ooo0o.OyIbF7L6XB r2 = oOOO0O0O.ooo0o.OyIbF7L6XB.eyd3OXAZgV
            if (r6 == r2) goto L_0x0071
            boolean r6 = r6 instanceof oOOO0O0O.ooo0o.OooO00o
            if (r6 != 0) goto L_0x0071
        L_0x0054:
            r0.L$0 = r4     // Catch:{ all -> 0x006b }
            r0.I$0 = r5     // Catch:{ all -> 0x006b }
            r0.label = r3     // Catch:{ all -> 0x006b }
            oOOO0O0O.ooo0o.Wja3o2vx62 r6 = r4.readSuspendContinuationCache     // Catch:{ all -> 0x006b }
            r4.o0Oo0oo(r5, r6)     // Catch:{ all -> 0x006b }
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r5 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r0)     // Catch:{ all -> 0x006b }
            java.lang.Object r6 = r6.R7N8DF4OVS(r5)     // Catch:{ all -> 0x006b }
            if (r6 != r1) goto L_0x006a
            return r1
        L_0x006a:
            return r6
        L_0x006b:
            r6 = move-exception
            r5 = r4
        L_0x006d:
            r0 = 0
            r5._readOp = r0
            throw r6
        L_0x0071:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.Ooooooo(int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OyIbF7L6XB(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof io.ktor.utils.io.ByteBufferChannel$readInt$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            io.ktor.utils.io.ByteBufferChannel$readInt$1 r0 = (io.ktor.utils.io.ByteBufferChannel$readInt$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$readInt$1 r0 = new io.ktor.utils.io.ByteBufferChannel$readInt$1
            r0.<init>(r9, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            int r2 = r0.I$0
            java.lang.Object r4 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r4 = (io.ktor.utils.io.HISPj7KHQ7) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x0097
        L_0x002e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0036:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r10 = 4
            r4 = r9
            r2 = r10
        L_0x003c:
            kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
            r10.<init>()
            java.nio.ByteBuffer r5 = r4.o0ooOOo()
            r6 = 0
            if (r5 != 0) goto L_0x0049
            goto L_0x007a
        L_0x0049:
            java.lang.Object r7 = r4._state
            oOOO0O0O.ooo0o.OooO0oO r7 = (oOOO0O0O.ooo0o.C10005OooO0oO) r7
            oOOO0O0O.ooo0o.OooO r7 = r7.Wja3o2vx62
            int r8 = r7._availableForRead$internal     // Catch:{ all -> 0x00ae }
            if (r8 != 0) goto L_0x005a
        L_0x0053:
            r4.o00ooo()
            r4.o0O0O00()
            goto L_0x007a
        L_0x005a:
            boolean r8 = r7.OooO00o(r2)     // Catch:{ all -> 0x00ae }
            if (r8 != 0) goto L_0x0061
            goto L_0x0053
        L_0x0061:
            int r6 = r5.remaining()     // Catch:{ all -> 0x00ae }
            if (r6 >= r2) goto L_0x006a
            o0ooOO0(r2, r5)     // Catch:{ all -> 0x00ae }
        L_0x006a:
            int r6 = r5.getInt()     // Catch:{ all -> 0x00ae }
            java.lang.Integer r8 = new java.lang.Integer     // Catch:{ all -> 0x00ae }
            r8.<init>(r6)     // Catch:{ all -> 0x00ae }
            r10.element = r8     // Catch:{ all -> 0x00ae }
            r4.Oooo000(r5, r7, r2)     // Catch:{ all -> 0x00ae }
            r6 = r3
            goto L_0x0053
        L_0x007a:
            if (r6 == 0) goto L_0x008a
            T r10 = r10.element
            if (r10 == 0) goto L_0x0083
            java.lang.Number r10 = (java.lang.Number) r10
            return r10
        L_0x0083:
            java.lang.String r10 = "result"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r10)
            r10 = 0
            throw r10
        L_0x008a:
            r0.L$0 = r4
            r0.I$0 = r2
            r0.label = r3
            java.lang.Object r10 = r4.OoooooO(r2, r0)
            if (r10 != r1) goto L_0x0097
            return r1
        L_0x0097:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L_0x00a0
            goto L_0x003c
        L_0x00a0:
            kotlinx.coroutines.channels.ClosedReceiveChannelException r10 = new kotlinx.coroutines.channels.ClosedReceiveChannelException
            java.lang.String r0 = "EOF while "
            java.lang.String r1 = " bytes expected"
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r0, r2, r1)
            r10.<init>(r0)
            throw r10
        L_0x00ae:
            r10 = move-exception
            r4.o00ooo()
            r4.o0O0O00()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.OyIbF7L6XB(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final Object R7N8DF4OVS(short s, ContinuationImpl continuationImpl) {
        return o000OO(this, s, continuationImpl);
    }

    public final Object SJowARcXwM(int i, C9872eyd3OXAZgV eyd3oxazgv) {
        Throwable Wja3o2vx622;
        oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv2 = (oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed;
        if (eyd3oxazgv2 != null && (Wja3o2vx622 = eyd3oxazgv2.Wja3o2vx62()) != null) {
            C7731HISPj7KHQ7.HISPj7KHQ7(Wja3o2vx622);
            throw null;
        } else if (i == 0) {
            return C7737BsUTWEAMAI.Empty;
        } else {
            C7738DxDJysLV5r dxDJysLV5r = new C7738DxDJysLV5r();
            ByteBuffer byteBuffer = (ByteBuffer) oOOO0O0O.ooo0o.cWbN6pumKk.DxDJysLV5r().OooooO0();
            while (i > 0) {
                try {
                    byteBuffer.clear();
                    if (byteBuffer.remaining() > i) {
                        byteBuffer.limit(i);
                    }
                    int o000oOoO = o000oOoO(byteBuffer);
                    if (o000oOoO == 0) {
                        break;
                    }
                    byteBuffer.flip();
                    C8275HISPj7KHQ7.OoooOOo(dxDJysLV5r, byteBuffer);
                    i -= o000oOoO;
                } catch (Throwable th) {
                    oOOO0O0O.ooo0o.cWbN6pumKk.DxDJysLV5r().o00000O0(byteBuffer);
                    dxDJysLV5r.close();
                    throw th;
                }
            }
            if (i != 0) {
                return Oooooo0(i, dxDJysLV5r, byteBuffer, eyd3oxazgv);
            }
            oOOO0O0O.ooo0o.cWbN6pumKk.DxDJysLV5r().o00000O0(byteBuffer);
            return dxDJysLV5r.o000000();
        }
    }

    public final boolean Wja3o2vx62() {
        return ((oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed) != null;
    }

    public final Object cWbN6pumKk(byte b2, ContinuationImpl continuationImpl) {
        return o00000oO(this, b2, continuationImpl);
    }

    public final ByteBuffer eyd3OXAZgV(int i, int i2) {
        C10005OooO0oO oooO0oO = (C10005OooO0oO) this._state;
        int i3 = oooO0oO.Wja3o2vx62._availableForRead$internal;
        int i4 = this.readPosition;
        if (i3 < i2 + i) {
            return null;
        }
        if (!oooO0oO.HISPj7KHQ7() && ((oooO0oO instanceof OooO0OO) || (oooO0oO instanceof C10003OooO0Oo))) {
            ByteBuffer Wja3o2vx622 = oooO0oO.Wja3o2vx62();
            OoooO0(Wja3o2vx622, Oooo0(i4 + i, Wja3o2vx622), i3 - i);
            if (Wja3o2vx622.remaining() >= i2) {
                return Wja3o2vx622;
            }
            return null;
        } else if (o0ooOOo() == null) {
            return null;
        } else {
            return eyd3OXAZgV(i, i2);
        }
    }

    public final void flush() {
        Oooo0oO(1);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o0000(oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7 r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$3
            if (r0 == 0) goto L_0x0013
            r0 = r8
            io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$3 r0 = (io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$3 r0 = new io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$3
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003e
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0071
        L_0x002a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0032:
            java.lang.Object r7 = r0.L$1
            oOOO0O0O.oO0O0ooO.HISPj7KHQ7 r7 = (oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7) r7
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r2 = (io.ktor.utils.io.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0059
        L_0x003e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            r2 = r6
        L_0x0042:
            int r8 = r7.OooO0O0()
            int r5 = r7.OyIbF7L6XB()
            if (r8 <= r5) goto L_0x0078
            r0.L$0 = r2
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = r2.o000000(r4, r0)
            if (r8 != r1) goto L_0x0059
            return r1
        L_0x0059:
            oOOO0O0O.ooo0o.BsUTWEAMAI r8 = r2.joining
            if (r8 == 0) goto L_0x0074
            io.ktor.utils.io.HISPj7KHQ7 r8 = o00o0O(r2, r8)
            if (r8 == 0) goto L_0x0074
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r7 = r8.OooOO0(r7, r0)
            if (r7 != r1) goto L_0x0071
            return r1
        L_0x0071:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x0074:
            r2.o00000O0(r7)
            goto L_0x0042
        L_0x0078:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o0000(oOOO0O0O.oO0O0ooO.HISPj7KHQ7, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final int o00000(ByteBuffer byteBuffer) {
        HISPj7KHQ7 hISPj7KHQ7;
        int OooO0O0;
        BsUTWEAMAI bsUTWEAMAI = this.joining;
        if (bsUTWEAMAI == null || (hISPj7KHQ7 = o00o0O(this, bsUTWEAMAI)) == null) {
            hISPj7KHQ7 = this;
        }
        ByteBuffer o0ooOoO = hISPj7KHQ7.o0ooOoO();
        int i = 0;
        if (o0ooOoO == null) {
            return 0;
        }
        OooO oooO = ((C10005OooO0oO) hISPj7KHQ7._state).Wja3o2vx62;
        long j = hISPj7KHQ7.totalBytesWritten;
        try {
            oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv = (oOOO0O0O.ooo0o.eyd3OXAZgV) hISPj7KHQ7._closed;
            if (eyd3oxazgv == null) {
                int limit = byteBuffer.limit();
                while (true) {
                    int position = limit - byteBuffer.position();
                    if (position == 0 || (OooO0O0 = oooO.OooO0O0(Math.min(position, o0ooOoO.remaining()))) == 0) {
                        byteBuffer.limit(limit);
                        hISPj7KHQ7.Oooo00O(o0ooOoO, oooO, i);
                    } else if (OooO0O0 > 0) {
                        byteBuffer.limit(byteBuffer.position() + OooO0O0);
                        o0ooOoO.put(byteBuffer);
                        i += OooO0O0;
                        hISPj7KHQ7.OoooO0(o0ooOoO, hISPj7KHQ7.Oooo0(hISPj7KHQ7.writePosition + i, o0ooOoO), oooO._availableForWrite$internal);
                    } else {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
                byteBuffer.limit(limit);
                hISPj7KHQ7.Oooo00O(o0ooOoO, oooO, i);
                if (oooO.BsUTWEAMAI() || hISPj7KHQ7.autoFlush) {
                    hISPj7KHQ7.Oooo0oO(1);
                }
                if (hISPj7KHQ7 != this) {
                    this.totalBytesWritten = (hISPj7KHQ7.totalBytesWritten - j) + this.totalBytesWritten;
                }
                hISPj7KHQ7.oo000o();
                hISPj7KHQ7.o0O0O00();
                return i;
            }
            C7731HISPj7KHQ7.HISPj7KHQ7(eyd3oxazgv.eyd3OXAZgV());
            throw null;
        } catch (Throwable th) {
            if (oooO.BsUTWEAMAI() || hISPj7KHQ7.autoFlush) {
                hISPj7KHQ7.Oooo0oO(1);
            }
            if (hISPj7KHQ7 != this) {
                this.totalBytesWritten = (hISPj7KHQ7.totalBytesWritten - j) + this.totalBytesWritten;
            }
            hISPj7KHQ7.oo000o();
            hISPj7KHQ7.o0O0O00();
            throw th;
        }
    }

    public final Object o000000(int i, C9872eyd3OXAZgV eyd3oxazgv) {
        if (!o0000OO(i)) {
            oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv2 = (oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed;
            if (eyd3oxazgv2 == null) {
                return Unit.INSTANCE;
            }
            C7731HISPj7KHQ7.HISPj7KHQ7(eyd3oxazgv2.eyd3OXAZgV());
            throw null;
        }
        this.writeSuspensionSize = i;
        if (this.attachedJob != null) {
            Object invoke = this.writeSuspension.invoke(eyd3oxazgv);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (invoke == coroutineSingletons) {
                oOOO0O0O.o00O00O.HISPj7KHQ7.OooOo(eyd3oxazgv);
            }
            return invoke == coroutineSingletons ? invoke : Unit.INSTANCE;
        }
        C10007Wja3o2vx62 wja3o2vx62 = this.writeSuspendContinuationCache;
        this.writeSuspension.invoke(wja3o2vx62);
        Object R7N8DF4OVS = wja3o2vx62.R7N8DF4OVS(C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        return R7N8DF4OVS == CoroutineSingletons.COROUTINE_SUSPENDED ? R7N8DF4OVS : Unit.INSTANCE;
    }

    public final int o000000o(int i, int i2, byte[] bArr) {
        HISPj7KHQ7 hISPj7KHQ7;
        BsUTWEAMAI bsUTWEAMAI = this.joining;
        if (bsUTWEAMAI == null || (hISPj7KHQ7 = o00o0O(this, bsUTWEAMAI)) == null) {
            hISPj7KHQ7 = this;
        }
        ByteBuffer o0ooOoO = hISPj7KHQ7.o0ooOoO();
        int i3 = 0;
        if (o0ooOoO == null) {
            return 0;
        }
        OooO oooO = ((C10005OooO0oO) hISPj7KHQ7._state).Wja3o2vx62;
        long j = hISPj7KHQ7.totalBytesWritten;
        try {
            oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv = (oOOO0O0O.ooo0o.eyd3OXAZgV) hISPj7KHQ7._closed;
            if (eyd3oxazgv == null) {
                while (true) {
                    int OooO0O0 = oooO.OooO0O0(Math.min(i2 - i3, o0ooOoO.remaining()));
                    if (OooO0O0 == 0) {
                        hISPj7KHQ7.Oooo00O(o0ooOoO, oooO, i3);
                        if (oooO.BsUTWEAMAI() || hISPj7KHQ7.autoFlush) {
                            hISPj7KHQ7.Oooo0oO(1);
                        }
                        if (hISPj7KHQ7 != this) {
                            this.totalBytesWritten = (hISPj7KHQ7.totalBytesWritten - j) + this.totalBytesWritten;
                        }
                        hISPj7KHQ7.oo000o();
                        hISPj7KHQ7.o0O0O00();
                        return i3;
                    } else if (OooO0O0 > 0) {
                        o0ooOoO.put(bArr, i + i3, OooO0O0);
                        i3 += OooO0O0;
                        hISPj7KHQ7.OoooO0(o0ooOoO, hISPj7KHQ7.Oooo0(hISPj7KHQ7.writePosition + i3, o0ooOoO), oooO._availableForWrite$internal);
                    } else {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
            } else {
                C7731HISPj7KHQ7.HISPj7KHQ7(eyd3oxazgv.eyd3OXAZgV());
                throw null;
            }
        } catch (Throwable th) {
            if (oooO.BsUTWEAMAI() || hISPj7KHQ7.autoFlush) {
                hISPj7KHQ7.Oooo0oO(1);
            }
            if (hISPj7KHQ7 != this) {
                this.totalBytesWritten = (hISPj7KHQ7.totalBytesWritten - j) + this.totalBytesWritten;
            }
            hISPj7KHQ7.oo000o();
            hISPj7KHQ7.o0O0O00();
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001f, code lost:
        r0 = o00o0O(r1, r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o00000O(java.nio.ByteBuffer r2, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r3) {
        /*
            r1 = this;
            oOOO0O0O.ooo0o.BsUTWEAMAI r0 = r1.joining
            if (r0 == 0) goto L_0x000f
            io.ktor.utils.io.HISPj7KHQ7 r0 = o00o0O(r1, r0)
            if (r0 == 0) goto L_0x000f
            java.lang.Object r2 = r0.o00000O(r2, r3)
            goto L_0x002e
        L_0x000f:
            int r0 = r1.o00000(r2)
            if (r0 <= 0) goto L_0x001b
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r0)
            goto L_0x002e
        L_0x001b:
            oOOO0O0O.ooo0o.BsUTWEAMAI r0 = r1.joining
            if (r0 == 0) goto L_0x002a
            io.ktor.utils.io.HISPj7KHQ7 r0 = o00o0O(r1, r0)
            if (r0 == 0) goto L_0x002a
            java.lang.Object r2 = r0.o00000o0(r2, r3)
            goto L_0x002e
        L_0x002a:
            java.lang.Object r2 = r1.o00000o0(r2, r3)
        L_0x002e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o00000O(java.nio.ByteBuffer, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final int o00000O0(C7739HISPj7KHQ7 hISPj7KHQ7) {
        HISPj7KHQ7 hISPj7KHQ72;
        BsUTWEAMAI bsUTWEAMAI = this.joining;
        if (bsUTWEAMAI == null || (hISPj7KHQ72 = o00o0O(this, bsUTWEAMAI)) == null) {
            hISPj7KHQ72 = this;
        }
        ByteBuffer o0ooOoO = hISPj7KHQ72.o0ooOoO();
        int i = 0;
        if (o0ooOoO == null) {
            return 0;
        }
        OooO oooO = ((C10005OooO0oO) hISPj7KHQ72._state).Wja3o2vx62;
        long j = hISPj7KHQ72.totalBytesWritten;
        try {
            oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv = (oOOO0O0O.ooo0o.eyd3OXAZgV) hISPj7KHQ72._closed;
            if (eyd3oxazgv == null) {
                while (true) {
                    int OooO0O0 = oooO.OooO0O0(Math.min(hISPj7KHQ7.OooO0O0() - hISPj7KHQ7.OyIbF7L6XB(), o0ooOoO.remaining()));
                    if (OooO0O0 == 0) {
                        break;
                    }
                    C6676OooO0o.o00000Oo(hISPj7KHQ7, o0ooOoO, OooO0O0);
                    i += OooO0O0;
                    hISPj7KHQ72.OoooO0(o0ooOoO, hISPj7KHQ72.Oooo0(hISPj7KHQ72.writePosition + i, o0ooOoO), oooO._availableForWrite$internal);
                }
                hISPj7KHQ72.Oooo00O(o0ooOoO, oooO, i);
                if (oooO.BsUTWEAMAI() || hISPj7KHQ72.autoFlush) {
                    hISPj7KHQ72.Oooo0oO(1);
                }
                if (hISPj7KHQ72 != this) {
                    this.totalBytesWritten = (hISPj7KHQ72.totalBytesWritten - j) + this.totalBytesWritten;
                }
                hISPj7KHQ72.oo000o();
                hISPj7KHQ72.o0O0O00();
                return i;
            }
            C7731HISPj7KHQ7.HISPj7KHQ7(eyd3oxazgv.eyd3OXAZgV());
            throw null;
        } catch (Throwable th) {
            if (oooO.BsUTWEAMAI() || hISPj7KHQ72.autoFlush) {
                hISPj7KHQ72.Oooo0oO(1);
            }
            if (hISPj7KHQ72 != this) {
                this.totalBytesWritten = (hISPj7KHQ72.totalBytesWritten - j) + this.totalBytesWritten;
            }
            hISPj7KHQ72.oo000o();
            hISPj7KHQ72.o0O0O00();
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001f, code lost:
        r0 = o00o0O(r1, r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o00000OO(oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV r2, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r3) {
        /*
            r1 = this;
            oOOO0O0O.ooo0o.BsUTWEAMAI r0 = r1.joining
            if (r0 == 0) goto L_0x000f
            io.ktor.utils.io.HISPj7KHQ7 r0 = o00o0O(r1, r0)
            if (r0 == 0) goto L_0x000f
            java.lang.Object r2 = r0.o00000OO(r2, r3)
            goto L_0x002e
        L_0x000f:
            int r0 = r1.o00000O0(r2)
            if (r0 <= 0) goto L_0x001b
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r0)
            goto L_0x002e
        L_0x001b:
            oOOO0O0O.ooo0o.BsUTWEAMAI r0 = r1.joining
            if (r0 == 0) goto L_0x002a
            io.ktor.utils.io.HISPj7KHQ7 r0 = o00o0O(r1, r0)
            if (r0 == 0) goto L_0x002a
            java.lang.Object r2 = r0.o0000Ooo(r2, r3)
            goto L_0x002e
        L_0x002a:
            java.lang.Object r2 = r1.o0000Ooo(r2, r3)
        L_0x002e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o00000OO(oOOO0O0O.oO0O0ooo.eyd3OXAZgV, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final Object o00000Oo(byte[] bArr, int i, int i2, C9872eyd3OXAZgV eyd3oxazgv) {
        HISPj7KHQ7 o00o0O;
        BsUTWEAMAI bsUTWEAMAI = this.joining;
        if (bsUTWEAMAI != null && (o00o0O = o00o0O(this, bsUTWEAMAI)) != null) {
            return o00o0O.o00000Oo(bArr, i, i2, eyd3oxazgv);
        }
        int o000000o = o000000o(i, i2, bArr);
        return o000000o > 0 ? new Integer(o000000o) : o0000OO0(bArr, i, i2, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o00000o0(java.nio.ByteBuffer r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteBufferChannel$writeAvailableSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            io.ktor.utils.io.ByteBufferChannel$writeAvailableSuspend$1 r0 = (io.ktor.utils.io.ByteBufferChannel$writeAvailableSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$writeAvailableSuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$writeAvailableSuspend$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0045
            if (r2 == r5) goto L_0x0039
            if (r2 == r4) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x007c
        L_0x002d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x006e
        L_0x0039:
            java.lang.Object r7 = r0.L$1
            java.nio.ByteBuffer r7 = (java.nio.ByteBuffer) r7
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r2 = (io.ktor.utils.io.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0056
        L_0x0045:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r5
            java.lang.Object r8 = r6.o0000O(r5, r0)
            if (r8 != r1) goto L_0x0055
            return r1
        L_0x0055:
            r2 = r6
        L_0x0056:
            oOOO0O0O.ooo0o.BsUTWEAMAI r8 = r2.joining
            r5 = 0
            if (r8 == 0) goto L_0x006f
            io.ktor.utils.io.HISPj7KHQ7 r8 = o00o0O(r2, r8)
            if (r8 == 0) goto L_0x006f
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r4
            java.lang.Object r8 = r8.o00000o0(r7, r0)
            if (r8 != r1) goto L_0x006e
            return r1
        L_0x006e:
            return r8
        L_0x006f:
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r8 = r2.o00000O(r7, r0)
            if (r8 != r1) goto L_0x007c
            return r1
        L_0x007c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o00000o0(java.nio.ByteBuffer, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final Object o00000oo(ByteBuffer byteBuffer, C9872eyd3OXAZgV eyd3oxazgv) {
        HISPj7KHQ7 o00o0O;
        BsUTWEAMAI bsUTWEAMAI = this.joining;
        if (bsUTWEAMAI == null || (o00o0O = o00o0O(this, bsUTWEAMAI)) == null) {
            o00000(byteBuffer);
            if (!byteBuffer.hasRemaining()) {
                return Unit.INSTANCE;
            }
            Object o0000oo = o0000oo(byteBuffer, eyd3oxazgv);
            return o0000oo == CoroutineSingletons.COROUTINE_SUSPENDED ? o0000oo : Unit.INSTANCE;
        }
        Object o00000oo = o00o0O.o00000oo(byteBuffer, eyd3oxazgv);
        return o00000oo == CoroutineSingletons.COROUTINE_SUSPENDED ? o00000oo : Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o0000O(int r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof io.ktor.utils.io.ByteBufferChannel$writeSuspend$3
            if (r0 == 0) goto L_0x0013
            r0 = r9
            io.ktor.utils.io.ByteBufferChannel$writeSuspend$3 r0 = (io.ktor.utils.io.ByteBufferChannel$writeSuspend$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$writeSuspend$3 r0 = new io.ktor.utils.io.ByteBufferChannel$writeSuspend$3
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            int r8 = r0.I$0
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r2 = (io.ktor.utils.io.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0039
        L_0x002d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            r2 = r7
        L_0x0039:
            boolean r9 = r2.o0000OO(r8)
            r4 = 0
            if (r9 == 0) goto L_0x00c2
            r0.L$0 = r2
            r0.I$0 = r8
            r0.label = r3
            oOOO0O0O.oO0oOoO0.OooO0O0 r9 = new oOOO0O0O.oO0oOoO0.OooO0O0
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r5 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r0)
            r9.<init>(r3, r5)
            r9.OooOO0()
        L_0x0052:
            java.lang.Object r5 = r2._closed
            oOOO0O0O.ooo0o.eyd3OXAZgV r5 = (oOOO0O0O.ooo0o.eyd3OXAZgV) r5
            if (r5 != 0) goto L_0x00ba
            boolean r5 = r2.o0000OO(r8)
            if (r5 != 0) goto L_0x0068
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            java.lang.Object r4 = kotlin.Result.m4391constructorimpl(r4)
            r9.resumeWith(r4)
            goto L_0x0092
        L_0x0068:
            java.lang.Object r5 = r2._writeOp
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r5 = (oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV) r5
            if (r5 != 0) goto L_0x00ae
            boolean r5 = r2.o0000OO(r8)
            if (r5 != 0) goto L_0x0075
            goto L_0x0052
        L_0x0075:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = Wja3o2vx62
        L_0x0077:
            boolean r6 = r5.compareAndSet(r2, r4, r9)
            if (r6 == 0) goto L_0x00a7
            boolean r5 = r2.o0000OO(r8)
            if (r5 != 0) goto L_0x0092
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = Wja3o2vx62
        L_0x0085:
            boolean r6 = r5.compareAndSet(r2, r9, r4)
            if (r6 == 0) goto L_0x008c
            goto L_0x0052
        L_0x008c:
            java.lang.Object r6 = r5.get(r2)
            if (r6 == r9) goto L_0x0085
        L_0x0092:
            r2.Oooo0oO(r8)
            boolean r4 = r2.o0OOO0o()
            if (r4 == 0) goto L_0x009e
            r2.o00oO0o()
        L_0x009e:
            java.lang.Object r9 = r9.OooO()
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r9 != r1) goto L_0x0039
            return r1
        L_0x00a7:
            java.lang.Object r6 = r5.get(r2)
            if (r6 == 0) goto L_0x0077
            goto L_0x0068
        L_0x00ae:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Operation is already in progress"
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L_0x00ba:
            java.lang.Throwable r8 = r5.eyd3OXAZgV()
            oOOO0O0O.oO0O0oo0.C7731HISPj7KHQ7.HISPj7KHQ7(r8)
            throw r4
        L_0x00c2:
            java.lang.Object r8 = r2._closed
            oOOO0O0O.ooo0o.eyd3OXAZgV r8 = (oOOO0O0O.ooo0o.eyd3OXAZgV) r8
            if (r8 != 0) goto L_0x00cb
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x00cb:
            java.lang.Throwable r8 = r8.eyd3OXAZgV()
            oOOO0O0O.oO0O0oo0.C7731HISPj7KHQ7.HISPj7KHQ7(r8)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o0000O(int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o0000O00(byte[] r6, int r7, int r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$5
            if (r0 == 0) goto L_0x0013
            r0 = r9
            io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$5 r0 = (io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$5) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$5 r0 = new io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$5
            r0.<init>(r5, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003b
            if (r2 != r3) goto L_0x0033
            int r6 = r0.I$1
            int r7 = r0.I$0
            java.lang.Object r8 = r0.L$1
            byte[] r8 = (byte[]) r8
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r2 = (io.ktor.utils.io.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0055
        L_0x0033:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            r2 = r5
        L_0x003f:
            if (r8 <= 0) goto L_0x0061
            r0.L$0 = r2
            r0.L$1 = r6
            r0.I$0 = r7
            r0.I$1 = r8
            r0.label = r3
            java.lang.Object r9 = r2.o00000Oo(r6, r7, r8, r0)
            if (r9 != r1) goto L_0x0052
            return r1
        L_0x0052:
            r4 = r8
            r8 = r6
            r6 = r4
        L_0x0055:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            int r7 = r7 + r9
            int r6 = r6 - r9
            r4 = r8
            r8 = r6
            r6 = r4
            goto L_0x003f
        L_0x0061:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o0000O00(byte[], int, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004f A[Catch:{ all -> 0x002e }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0066 A[Catch:{ all -> 0x002e }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x007a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o0000O0O(oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.utils.io.ByteBufferChannel$writePacketSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            io.ktor.utils.io.ByteBufferChannel$writePacketSuspend$1 r0 = (io.ktor.utils.io.ByteBufferChannel$writePacketSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$writePacketSuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$writePacketSuspend$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0044
            if (r2 == r4) goto L_0x0038
            if (r2 != r3) goto L_0x0030
            java.lang.Object r6 = r0.L$0
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r6 = (oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)     // Catch:{ all -> 0x002e }
            goto L_0x0074
        L_0x002e:
            r7 = move-exception
            goto L_0x0084
        L_0x0030:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0038:
            java.lang.Object r6 = r0.L$1
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r6 = (oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI) r6
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r2 = (io.ktor.utils.io.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)     // Catch:{ all -> 0x002e }
            goto L_0x005c
        L_0x0044:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            r2 = r5
        L_0x0048:
            boolean r7 = r6.OooOOoo()     // Catch:{ all -> 0x002e }
            r7 = r7 ^ r4
            if (r7 == 0) goto L_0x007e
            r0.L$0 = r2     // Catch:{ all -> 0x002e }
            r0.L$1 = r6     // Catch:{ all -> 0x002e }
            r0.label = r4     // Catch:{ all -> 0x002e }
            java.lang.Object r7 = r2.o0000O(r4, r0)     // Catch:{ all -> 0x002e }
            if (r7 != r1) goto L_0x005c
            return r1
        L_0x005c:
            oOOO0O0O.ooo0o.BsUTWEAMAI r7 = r2.joining     // Catch:{ all -> 0x002e }
            if (r7 == 0) goto L_0x007a
            io.ktor.utils.io.HISPj7KHQ7 r7 = o00o0O(r2, r7)     // Catch:{ all -> 0x002e }
            if (r7 == 0) goto L_0x007a
            r0.L$0 = r6     // Catch:{ all -> 0x002e }
            r2 = 0
            r0.L$1 = r2     // Catch:{ all -> 0x002e }
            r0.label = r3     // Catch:{ all -> 0x002e }
            java.lang.Object r7 = r7.OooO0oo(r6, r0)     // Catch:{ all -> 0x002e }
            if (r7 != r1) goto L_0x0074
            return r1
        L_0x0074:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x002e }
            r6.release()
            return r7
        L_0x007a:
            r2.o000OOo(r6)     // Catch:{ all -> 0x002e }
            goto L_0x0048
        L_0x007e:
            r6.release()
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x0084:
            r6.release()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o0000O0O(oOOO0O0O.oO0O0ooO.BsUTWEAMAI, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final boolean o0000OO(int i) {
        BsUTWEAMAI bsUTWEAMAI = this.joining;
        C10005OooO0oO oooO0oO = (C10005OooO0oO) this._state;
        if (((oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed) != null) {
            return false;
        }
        if (bsUTWEAMAI == null) {
            if (oooO0oO.Wja3o2vx62._availableForWrite$internal >= i || oooO0oO == OyIbF7L6XB.eyd3OXAZgV) {
                return false;
            }
        } else if (oooO0oO == C10004OooO0o0.eyd3OXAZgV || (oooO0oO instanceof OooO0o) || (oooO0oO instanceof C10003OooO0Oo)) {
            return false;
        }
        return true;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0059 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0079  */
    public final java.lang.Object o0000OO0(byte[] r7, int r8, int r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof io.ktor.utils.io.ByteBufferChannel$writeSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            io.ktor.utils.io.ByteBufferChannel$writeSuspend$1 r0 = (io.ktor.utils.io.ByteBufferChannel$writeSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$writeSuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$writeSuspend$1
            r0.<init>(r6, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0045
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x0072
        L_0x002a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0032:
            int r7 = r0.I$1
            int r8 = r0.I$0
            java.lang.Object r9 = r0.L$1
            byte[] r9 = (byte[]) r9
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r2 = (io.ktor.utils.io.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r5 = r9
            r9 = r7
            r7 = r5
            goto L_0x005a
        L_0x0045:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r2 = r6
        L_0x0049:
            r0.L$0 = r2
            r0.L$1 = r7
            r0.I$0 = r8
            r0.I$1 = r9
            r0.label = r4
            java.lang.Object r10 = r2.o000000(r4, r0)
            if (r10 != r1) goto L_0x005a
            return r1
        L_0x005a:
            oOOO0O0O.ooo0o.BsUTWEAMAI r10 = r2.joining
            if (r10 == 0) goto L_0x0073
            io.ktor.utils.io.HISPj7KHQ7 r10 = o00o0O(r2, r10)
            if (r10 == 0) goto L_0x0073
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r10 = r10.o0000OO0(r7, r8, r9, r0)
            if (r10 != r1) goto L_0x0072
            return r1
        L_0x0072:
            return r10
        L_0x0073:
            int r10 = r2.o000000o(r8, r9, r7)
            if (r10 <= 0) goto L_0x0049
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r10)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o0000OO0(byte[], int, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX INFO: finally extract failed */
    public final Object o0000OOo(Function1 function1, C9872eyd3OXAZgV eyd3oxazgv) {
        HISPj7KHQ7 hISPj7KHQ7;
        BsUTWEAMAI bsUTWEAMAI = this.joining;
        if (bsUTWEAMAI == null || (hISPj7KHQ7 = o00o0O(this, bsUTWEAMAI)) == null) {
            hISPj7KHQ7 = this;
        }
        ByteBuffer o0ooOoO = hISPj7KHQ7.o0ooOoO();
        boolean z = true;
        if (o0ooOoO != null) {
            OooO oooO = ((C10005OooO0oO) hISPj7KHQ7._state).Wja3o2vx62;
            long j = hISPj7KHQ7.totalBytesWritten;
            try {
                oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv2 = (oOOO0O0O.ooo0o.eyd3OXAZgV) hISPj7KHQ7._closed;
                if (eyd3oxazgv2 == null) {
                    boolean o0000Oo0 = hISPj7KHQ7.o0000Oo0(o0ooOoO, oooO, function1);
                    if (oooO.BsUTWEAMAI() || hISPj7KHQ7.autoFlush) {
                        hISPj7KHQ7.Oooo0oO(1);
                    }
                    if (hISPj7KHQ7 != this) {
                        this.totalBytesWritten = (hISPj7KHQ7.totalBytesWritten - j) + this.totalBytesWritten;
                    }
                    hISPj7KHQ7.oo000o();
                    hISPj7KHQ7.o0O0O00();
                    z = o0000Oo0;
                } else {
                    C7731HISPj7KHQ7.HISPj7KHQ7(eyd3oxazgv2.eyd3OXAZgV());
                    throw null;
                }
            } catch (Throwable th) {
                if (oooO.BsUTWEAMAI() || hISPj7KHQ7.autoFlush) {
                    hISPj7KHQ7.Oooo0oO(1);
                }
                if (hISPj7KHQ7 != this) {
                    this.totalBytesWritten = (hISPj7KHQ7.totalBytesWritten - j) + this.totalBytesWritten;
                }
                hISPj7KHQ7.oo000o();
                hISPj7KHQ7.o0O0O00();
                throw th;
            }
        }
        if (!z) {
            return Unit.INSTANCE;
        }
        oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv3 = (oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed;
        if (eyd3oxazgv3 == null) {
            Object o0000Oo = o0000Oo(function1, eyd3oxazgv);
            return o0000Oo == CoroutineSingletons.COROUTINE_SUSPENDED ? o0000Oo : Unit.INSTANCE;
        }
        C7731HISPj7KHQ7.HISPj7KHQ7(eyd3oxazgv3.eyd3OXAZgV());
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0073, code lost:
        r4 = o00o0O(r1, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00cd, code lost:
        if (((oOOO0O0O.ooo0o.eyd3OXAZgV) r4._closed) != null) goto L_0x00cf;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ba A[Catch:{ all -> 0x0062 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00bf A[Catch:{ all -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00de  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0145  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o0000Oo(kotlin.jvm.functions.Function1 r17, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r18) {
        /*
            r16 = this;
            r1 = r16
            r0 = r18
            boolean r2 = r0 instanceof io.ktor.utils.io.ByteBufferChannel$writeWhileSuspend$1
            if (r2 == 0) goto L_0x0017
            r2 = r0
            io.ktor.utils.io.ByteBufferChannel$writeWhileSuspend$1 r2 = (io.ktor.utils.io.ByteBufferChannel$writeWhileSuspend$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001c
        L_0x0017:
            io.ktor.utils.io.ByteBufferChannel$writeWhileSuspend$1 r2 = new io.ktor.utils.io.ByteBufferChannel$writeWhileSuspend$1
            r2.<init>(r1, r0)
        L_0x001c:
            java.lang.Object r0 = r2.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r2.label
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L_0x0065
            if (r4 == r7) goto L_0x0037
            if (r4 != r6) goto L_0x002f
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x011a
        L_0x002f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0037:
            long r8 = r2.J$0
            java.lang.Object r4 = r2.L$8
            io.ktor.utils.io.HISPj7KHQ7 r4 = (io.ktor.utils.io.HISPj7KHQ7) r4
            java.lang.Object r10 = r2.L$7
            java.nio.ByteBuffer r10 = (java.nio.ByteBuffer) r10
            java.lang.Object r11 = r2.L$6
            oOOO0O0O.ooo0o.OooO r11 = (oOOO0O0O.ooo0o.OooO) r11
            java.lang.Object r12 = r2.L$5
            oOOO0O0O.ooo0o.OooO r12 = (oOOO0O0O.ooo0o.OooO) r12
            java.lang.Object r13 = r2.L$4
            io.ktor.utils.io.HISPj7KHQ7 r13 = (io.ktor.utils.io.HISPj7KHQ7) r13
            java.lang.Object r14 = r2.L$3
            io.ktor.utils.io.HISPj7KHQ7 r14 = (io.ktor.utils.io.HISPj7KHQ7) r14
            java.lang.Object r15 = r2.L$2
            kotlin.jvm.internal.Ref$BooleanRef r15 = (kotlin.jvm.internal.Ref$BooleanRef) r15
            java.lang.Object r6 = r2.L$1
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.Object r5 = r2.L$0
            io.ktor.utils.io.HISPj7KHQ7 r5 = (io.ktor.utils.io.HISPj7KHQ7) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0062 }
            r0 = r6
            goto L_0x00bb
        L_0x0062:
            r0 = move-exception
            goto L_0x0136
        L_0x0065:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            kotlin.jvm.internal.Ref$BooleanRef r0 = new kotlin.jvm.internal.Ref$BooleanRef
            r0.<init>()
            r0.element = r7
            oOOO0O0O.ooo0o.BsUTWEAMAI r4 = r1.joining
            if (r4 == 0) goto L_0x007c
            io.ktor.utils.io.HISPj7KHQ7 r4 = o00o0O(r1, r4)
            if (r4 != 0) goto L_0x007a
            goto L_0x007c
        L_0x007a:
            r13 = r4
            goto L_0x007d
        L_0x007c:
            r13 = r1
        L_0x007d:
            java.nio.ByteBuffer r4 = r13.o0ooOoO()
            if (r4 != 0) goto L_0x0088
            r15 = r0
            r5 = r1
            r0 = r17
            goto L_0x00ec
        L_0x0088:
            java.lang.Object r5 = r13._state
            oOOO0O0O.ooo0o.OooO0oO r5 = (oOOO0O0O.ooo0o.C10005OooO0oO) r5
            oOOO0O0O.ooo0o.OooO r12 = r5.Wja3o2vx62
            long r8 = r13.totalBytesWritten
            java.lang.Object r5 = r13._closed     // Catch:{ all -> 0x0134 }
            oOOO0O0O.ooo0o.eyd3OXAZgV r5 = (oOOO0O0O.ooo0o.eyd3OXAZgV) r5     // Catch:{ all -> 0x0134 }
            if (r5 != 0) goto L_0x0129
            r15 = r0
            r5 = r1
            r14 = r5
            r10 = r4
            r11 = r12
            r4 = r13
            r0 = r17
        L_0x009e:
            r2.L$0 = r5     // Catch:{ all -> 0x0062 }
            r2.L$1 = r0     // Catch:{ all -> 0x0062 }
            r2.L$2 = r15     // Catch:{ all -> 0x0062 }
            r2.L$3 = r14     // Catch:{ all -> 0x0062 }
            r2.L$4 = r13     // Catch:{ all -> 0x0062 }
            r2.L$5 = r12     // Catch:{ all -> 0x0062 }
            r2.L$6 = r11     // Catch:{ all -> 0x0062 }
            r2.L$7 = r10     // Catch:{ all -> 0x0062 }
            r2.L$8 = r4     // Catch:{ all -> 0x0062 }
            r2.J$0 = r8     // Catch:{ all -> 0x0062 }
            r2.label = r7     // Catch:{ all -> 0x0062 }
            java.lang.Object r6 = r4.o0000O(r7, r2)     // Catch:{ all -> 0x0062 }
            if (r6 != r3) goto L_0x00bb
            return r3
        L_0x00bb:
            oOOO0O0O.ooo0o.BsUTWEAMAI r6 = r4.joining     // Catch:{ all -> 0x0062 }
            if (r6 != 0) goto L_0x00cf
            boolean r6 = r4.o0000Oo0(r10, r11, r0)     // Catch:{ all -> 0x0062 }
            if (r6 != 0) goto L_0x00c9
            r4 = 0
            r15.element = r4     // Catch:{ all -> 0x0062 }
            goto L_0x00cf
        L_0x00c9:
            java.lang.Object r6 = r4._closed     // Catch:{ all -> 0x0062 }
            oOOO0O0O.ooo0o.eyd3OXAZgV r6 = (oOOO0O0O.ooo0o.eyd3OXAZgV) r6     // Catch:{ all -> 0x0062 }
            if (r6 == 0) goto L_0x009e
        L_0x00cf:
            boolean r4 = r12.BsUTWEAMAI()
            if (r4 != 0) goto L_0x00d9
            boolean r4 = r13.autoFlush
            if (r4 == 0) goto L_0x00dc
        L_0x00d9:
            r13.Oooo0oO(r7)
        L_0x00dc:
            if (r13 == r14) goto L_0x00e6
            long r6 = r14.totalBytesWritten
            long r10 = r13.totalBytesWritten
            long r10 = r10 - r8
            long r10 = r10 + r6
            r14.totalBytesWritten = r10
        L_0x00e6:
            r13.oo000o()
            r13.o0O0O00()
        L_0x00ec:
            boolean r4 = r15.element
            if (r4 != 0) goto L_0x00f3
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L_0x00f3:
            java.lang.Object r4 = r5._closed
            oOOO0O0O.ooo0o.eyd3OXAZgV r4 = (oOOO0O0O.ooo0o.eyd3OXAZgV) r4
            if (r4 != 0) goto L_0x0120
            oOOO0O0O.ooo0o.BsUTWEAMAI r4 = r5.joining
            if (r4 == 0) goto L_0x011d
            r4 = 0
            r2.L$0 = r4
            r2.L$1 = r4
            r2.L$2 = r4
            r2.L$3 = r4
            r2.L$4 = r4
            r2.L$5 = r4
            r2.L$6 = r4
            r2.L$7 = r4
            r2.L$8 = r4
            r4 = 2
            r2.label = r4
            java.lang.Object r0 = r5.o0000OOo(r0, r2)
            if (r0 != r3) goto L_0x011a
            return r3
        L_0x011a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L_0x011d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L_0x0120:
            java.lang.Throwable r0 = r4.eyd3OXAZgV()
            oOOO0O0O.oO0O0oo0.C7731HISPj7KHQ7.HISPj7KHQ7(r0)
            r0 = 0
            throw r0
        L_0x0129:
            java.lang.Throwable r0 = r5.eyd3OXAZgV()     // Catch:{ all -> 0x0134 }
            oOOO0O0O.oO0O0oo0.C7731HISPj7KHQ7.HISPj7KHQ7(r0)     // Catch:{ all -> 0x0134 }
            r0 = 0
            throw r0     // Catch:{ all -> 0x0134 }
        L_0x0132:
            r14 = r1
            goto L_0x0136
        L_0x0134:
            r0 = move-exception
            goto L_0x0132
        L_0x0136:
            boolean r2 = r12.BsUTWEAMAI()
            if (r2 != 0) goto L_0x0140
            boolean r2 = r13.autoFlush
            if (r2 == 0) goto L_0x0143
        L_0x0140:
            r13.Oooo0oO(r7)
        L_0x0143:
            if (r13 == r14) goto L_0x014d
            long r2 = r14.totalBytesWritten
            long r4 = r13.totalBytesWritten
            long r4 = r4 - r8
            long r4 = r4 + r2
            r14.totalBytesWritten = r4
        L_0x014d:
            r13.oo000o()
            r13.o0O0O00()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o0000Oo(kotlin.jvm.functions.Function1, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final boolean o0000Oo0(ByteBuffer byteBuffer, OooO oooO, Function1 function1) {
        int i;
        int capacity = byteBuffer.capacity() - this.reservedSize;
        boolean z = true;
        while (z) {
            while (true) {
                i = oooO._availableForWrite$internal;
                if (i >= 1) {
                    if (OooO.Wja3o2vx62.compareAndSet(oooO, i, 0)) {
                        break;
                    }
                } else {
                    i = 0;
                    break;
                }
            }
            if (i == 0) {
                break;
            }
            int i2 = this.writePosition;
            int i3 = i2 + i;
            if (i3 > capacity) {
                i3 = capacity;
            }
            byteBuffer.limit(i3);
            byteBuffer.position(i2);
            try {
                boolean booleanValue = ((Boolean) function1.invoke(byteBuffer)).booleanValue();
                if (byteBuffer.limit() == i3) {
                    int position = byteBuffer.position() - i2;
                    if (position >= 0) {
                        Oooo00O(byteBuffer, oooO, position);
                        if (position < i) {
                            i -= position;
                        }
                        z = booleanValue;
                    } else {
                        throw new IllegalStateException("Position has been moved backward: pushback is not supported.".toString());
                    }
                } else {
                    throw new IllegalStateException("Buffer limit modified.".toString());
                }
            } finally {
                oooO.HISPj7KHQ7(i);
            }
        }
        return z;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o0000Ooo(oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteBufferChannel$writeAvailableSuspend$3
            if (r0 == 0) goto L_0x0013
            r0 = r8
            io.ktor.utils.io.ByteBufferChannel$writeAvailableSuspend$3 r0 = (io.ktor.utils.io.ByteBufferChannel$writeAvailableSuspend$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$writeAvailableSuspend$3 r0 = new io.ktor.utils.io.ByteBufferChannel$writeAvailableSuspend$3
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0045
            if (r2 == r5) goto L_0x0039
            if (r2 == r4) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x007c
        L_0x002d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x006e
        L_0x0039:
            java.lang.Object r7 = r0.L$1
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r7 = (oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV) r7
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r2 = (io.ktor.utils.io.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0056
        L_0x0045:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r5
            java.lang.Object r8 = r6.o0000O(r5, r0)
            if (r8 != r1) goto L_0x0055
            return r1
        L_0x0055:
            r2 = r6
        L_0x0056:
            oOOO0O0O.ooo0o.BsUTWEAMAI r8 = r2.joining
            r5 = 0
            if (r8 == 0) goto L_0x006f
            io.ktor.utils.io.HISPj7KHQ7 r8 = o00o0O(r2, r8)
            if (r8 == 0) goto L_0x006f
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r4
            java.lang.Object r8 = r8.o0000Ooo(r7, r0)
            if (r8 != r1) goto L_0x006e
            return r1
        L_0x006e:
            return r8
        L_0x006f:
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r8 = r2.o00000OO(r7, r0)
            if (r8 != r1) goto L_0x007c
            return r1
        L_0x007c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o0000Ooo(oOOO0O0O.oO0O0ooo.eyd3OXAZgV, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o0000oo(java.nio.ByteBuffer r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$1 r0 = (io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$1 r0 = new io.ktor.utils.io.ByteBufferChannel$writeFullySuspend$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003e
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x006d
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0032:
            java.lang.Object r6 = r0.L$1
            java.nio.ByteBuffer r6 = (java.nio.ByteBuffer) r6
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r2 = (io.ktor.utils.io.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0055
        L_0x003e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            r2 = r5
        L_0x0042:
            boolean r7 = r6.hasRemaining()
            if (r7 == 0) goto L_0x0074
            r0.L$0 = r2
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = r2.o000000(r4, r0)
            if (r7 != r1) goto L_0x0055
            return r1
        L_0x0055:
            oOOO0O0O.ooo0o.BsUTWEAMAI r7 = r2.joining
            if (r7 == 0) goto L_0x0070
            io.ktor.utils.io.HISPj7KHQ7 r7 = o00o0O(r2, r7)
            if (r7 == 0) goto L_0x0070
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r6 = r7.o00000oo(r6, r0)
            if (r6 != r1) goto L_0x006d
            return r1
        L_0x006d:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x0070:
            r2.o00000(r6)
            goto L_0x0042
        L_0x0074:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o0000oo(java.nio.ByteBuffer, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX INFO: finally extract failed */
    public final int o000OOo(C7737BsUTWEAMAI bsUTWEAMAI) {
        HISPj7KHQ7 hISPj7KHQ7;
        BsUTWEAMAI bsUTWEAMAI2 = this.joining;
        if (bsUTWEAMAI2 == null || (hISPj7KHQ7 = o00o0O(this, bsUTWEAMAI2)) == null) {
            hISPj7KHQ7 = this;
        }
        ByteBuffer o0ooOoO = hISPj7KHQ7.o0ooOoO();
        if (o0ooOoO == null) {
            return 0;
        }
        OooO oooO = ((C10005OooO0oO) hISPj7KHQ7._state).Wja3o2vx62;
        long j = hISPj7KHQ7.totalBytesWritten;
        try {
            oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv = (oOOO0O0O.ooo0o.eyd3OXAZgV) hISPj7KHQ7._closed;
            if (eyd3oxazgv == null) {
                int OooO0O0 = oooO.OooO0O0((int) Math.min(bsUTWEAMAI.Oooo0o(), (long) o0ooOoO.remaining()));
                if (OooO0O0 > 0) {
                    o0ooOoO.limit(o0ooOoO.position() + OooO0O0);
                    C8253OooO0Oo.Oooo000(bsUTWEAMAI, o0ooOoO);
                    hISPj7KHQ7.Oooo00O(o0ooOoO, oooO, OooO0O0);
                }
                if (oooO.BsUTWEAMAI() || hISPj7KHQ7.autoFlush) {
                    hISPj7KHQ7.Oooo0oO(1);
                }
                if (hISPj7KHQ7 != this) {
                    this.totalBytesWritten = (hISPj7KHQ7.totalBytesWritten - j) + this.totalBytesWritten;
                }
                hISPj7KHQ7.oo000o();
                hISPj7KHQ7.o0O0O00();
                return OooO0O0;
            }
            C7731HISPj7KHQ7.HISPj7KHQ7(eyd3oxazgv.eyd3OXAZgV());
            throw null;
        } catch (Throwable th) {
            if (oooO.BsUTWEAMAI() || hISPj7KHQ7.autoFlush) {
                hISPj7KHQ7.Oooo0oO(1);
            }
            if (hISPj7KHQ7 != this) {
                this.totalBytesWritten = (hISPj7KHQ7.totalBytesWritten - j) + this.totalBytesWritten;
            }
            hISPj7KHQ7.oo000o();
            hISPj7KHQ7.o0O0O00();
            throw th;
        }
    }

    public final int o000oOoO(ByteBuffer byteBuffer) {
        ByteBuffer o0ooOOo = o0ooOOo();
        int i = 0;
        if (o0ooOOo != null) {
            OooO oooO = ((C10005OooO0oO) this._state).Wja3o2vx62;
            try {
                if (oooO._availableForRead$internal != 0) {
                    int capacity = o0ooOOo.capacity() - this.reservedSize;
                    while (true) {
                        int remaining = byteBuffer.remaining();
                        if (remaining == 0) {
                            break;
                        }
                        int i2 = this.readPosition;
                        int OyIbF7L6XB = oooO.OyIbF7L6XB(Math.min(capacity - i2, remaining));
                        if (OyIbF7L6XB == 0) {
                            break;
                        }
                        o0ooOOo.limit(i2 + OyIbF7L6XB);
                        o0ooOOo.position(i2);
                        byteBuffer.put(o0ooOOo);
                        Oooo000(o0ooOOo, oooO, OyIbF7L6XB);
                        i += OyIbF7L6XB;
                    }
                }
            } finally {
                o00ooo();
                o0O0O00();
            }
        }
        return i;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(13:36|37|38|39|40|41|42|43|44|45|46|(1:48)(1:49)|48) */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0124, code lost:
        r15 = r6;
        r14 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0128, code lost:
        r13 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x012b, code lost:
        r12 = r24;
     */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00da A[SYNTHETIC, Splitter:B:36:0x00da] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x018f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0191  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o00O0O(java.lang.StringBuilder r24, int r25, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r26) {
        /*
            r23 = this;
            r0 = r26
            boolean r1 = r0 instanceof io.ktor.utils.io.ByteBufferChannel$readUTF8LineToUtf8Suspend$1
            if (r1 == 0) goto L_0x0017
            r1 = r0
            io.ktor.utils.io.ByteBufferChannel$readUTF8LineToUtf8Suspend$1 r1 = (io.ktor.utils.io.ByteBufferChannel$readUTF8LineToUtf8Suspend$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.label = r2
            r2 = r23
            goto L_0x001e
        L_0x0017:
            io.ktor.utils.io.ByteBufferChannel$readUTF8LineToUtf8Suspend$1 r1 = new io.ktor.utils.io.ByteBufferChannel$readUTF8LineToUtf8Suspend$1
            r2 = r23
            r1.<init>(r2, r0)
        L_0x001e:
            java.lang.Object r0 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r1.label
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L_0x008d
            if (r4 == r6) goto L_0x004c
            if (r4 != r5) goto L_0x0044
            java.lang.Object r3 = r1.L$3
            kotlin.jvm.internal.Ref$BooleanRef r3 = (kotlin.jvm.internal.Ref$BooleanRef) r3
            java.lang.Object r4 = r1.L$2
            kotlin.jvm.internal.Ref$BooleanRef r4 = (kotlin.jvm.internal.Ref$BooleanRef) r4
            java.lang.Object r5 = r1.L$1
            kotlin.jvm.internal.Ref$IntRef r5 = (kotlin.jvm.internal.Ref$IntRef) r5
            java.lang.Object r1 = r1.L$0
            io.ktor.utils.io.HISPj7KHQ7 r1 = (io.ktor.utils.io.HISPj7KHQ7) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ EOFException -> 0x003f }
        L_0x003f:
            r9 = r4
            r4 = r1
            r1 = r6
            goto L_0x0176
        L_0x0044:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x004c:
            int r4 = r1.I$0
            java.lang.Object r7 = r1.L$8
            kotlin.jvm.internal.Ref$IntRef r7 = (kotlin.jvm.internal.Ref$IntRef) r7
            java.lang.Object r8 = r1.L$7
            kotlin.jvm.internal.Ref$ObjectRef r8 = (kotlin.jvm.internal.Ref$ObjectRef) r8
            java.lang.Object r9 = r1.L$6
            char[] r9 = (char[]) r9
            java.lang.Object r10 = r1.L$5
            kotlin.jvm.internal.Ref$BooleanRef r10 = (kotlin.jvm.internal.Ref$BooleanRef) r10
            java.lang.Object r11 = r1.L$4
            kotlin.jvm.internal.Ref$BooleanRef r11 = (kotlin.jvm.internal.Ref$BooleanRef) r11
            java.lang.Object r12 = r1.L$3
            kotlin.jvm.internal.Ref$IntRef r12 = (kotlin.jvm.internal.Ref$IntRef) r12
            java.lang.Object r13 = r1.L$2
            kotlin.jvm.internal.Ref$IntRef r13 = (kotlin.jvm.internal.Ref$IntRef) r13
            java.lang.Object r14 = r1.L$1
            java.lang.Appendable r14 = (java.lang.Appendable) r14
            java.lang.Object r15 = r1.L$0
            io.ktor.utils.io.HISPj7KHQ7 r15 = (io.ktor.utils.io.HISPj7KHQ7) r15
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ EOFException -> 0x0082 }
            r0 = r14
            r14 = r9
            r9 = r11
            r11 = r7
            r7 = r1
            r1 = r4
            r4 = r15
            r15 = r8
            r8 = r10
            r10 = r13
        L_0x007f:
            r13 = r12
            goto L_0x0121
        L_0x0082:
            r0 = r14
            r14 = r9
            r9 = r11
            r11 = r7
            r7 = r1
            r1 = r4
            r4 = r15
            r15 = r8
            r8 = r10
            r10 = r13
            goto L_0x007f
        L_0x008d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            kotlin.jvm.internal.Ref$IntRef r0 = new kotlin.jvm.internal.Ref$IntRef
            r0.<init>()
            kotlin.jvm.internal.Ref$IntRef r4 = new kotlin.jvm.internal.Ref$IntRef
            r4.<init>()
            r4.element = r6
            kotlin.jvm.internal.Ref$BooleanRef r7 = new kotlin.jvm.internal.Ref$BooleanRef
            r7.<init>()
            kotlin.jvm.internal.Ref$BooleanRef r8 = new kotlin.jvm.internal.Ref$BooleanRef
            r8.<init>()
            r9 = 8192(0x2000, float:1.14794E-41)
            char[] r9 = new char[r9]
            kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
            r10.<init>()
            kotlin.jvm.internal.Ref$IntRef r11 = new kotlin.jvm.internal.Ref$IntRef
            r11.<init>()
            r13 = r4
            r14 = r9
            r15 = r10
            r10 = r0
            r4 = r2
            r9 = r7
            r0 = r24
            r7 = r1
            r1 = r25
        L_0x00bf:
            boolean r12 = r4.OooOo0O()
            if (r12 != 0) goto L_0x00d7
            boolean r12 = r8.element
            if (r12 != 0) goto L_0x00d7
            boolean r12 = r9.element
            if (r12 != 0) goto L_0x00d7
            r12 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r12) goto L_0x00da
            int r12 = r10.element
            if (r12 > r1) goto L_0x00d7
            goto L_0x00da
        L_0x00d7:
            r6 = r15
            goto L_0x0133
        L_0x00da:
            int r12 = r13.element     // Catch:{ EOFException -> 0x012e }
            io.ktor.utils.io.ByteBufferChannel$readUTF8LineToUtf8Suspend$2 r5 = new io.ktor.utils.io.ByteBufferChannel$readUTF8LineToUtf8Suspend$2     // Catch:{ EOFException -> 0x012e }
            r22 = r12
            r12 = r5
            r24 = r13
            r13 = r15
            r25 = r14
            r14 = r1
            r6 = r15
            r15 = r25
            r16 = r10
            r17 = r24
            r18 = r8
            r19 = r9
            r20 = r0
            r21 = r11
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21)     // Catch:{ EOFException -> 0x012b }
            r7.L$0 = r4     // Catch:{ EOFException -> 0x012b }
            r7.L$1 = r0     // Catch:{ EOFException -> 0x012b }
            r7.L$2 = r10     // Catch:{ EOFException -> 0x012b }
            r12 = r24
            r7.L$3 = r12     // Catch:{ EOFException -> 0x0128 }
            r7.L$4 = r9     // Catch:{ EOFException -> 0x0128 }
            r7.L$5 = r8     // Catch:{ EOFException -> 0x0128 }
            r13 = r25
            r7.L$6 = r13     // Catch:{ EOFException -> 0x0124 }
            r7.L$7 = r6     // Catch:{ EOFException -> 0x0124 }
            r7.L$8 = r11     // Catch:{ EOFException -> 0x0124 }
            r7.I$0 = r1     // Catch:{ EOFException -> 0x0124 }
            r14 = 1
            r7.label = r14     // Catch:{ EOFException -> 0x0124 }
            r14 = r22
            java.lang.Object r5 = r4.OoooO(r14, r5, r7)     // Catch:{ EOFException -> 0x0124 }
            if (r5 != r3) goto L_0x011d
            return r3
        L_0x011d:
            r15 = r6
            r14 = r13
            goto L_0x007f
        L_0x0121:
            r5 = 2
            r6 = 1
            goto L_0x00bf
        L_0x0124:
            r15 = r6
            r14 = r13
            goto L_0x007f
        L_0x0128:
            r13 = r25
            goto L_0x0124
        L_0x012b:
            r12 = r24
            goto L_0x0128
        L_0x012e:
            r12 = r13
            r13 = r14
            r6 = r15
            goto L_0x007f
        L_0x0133:
            T r0 = r6.element
            if (r0 == 0) goto L_0x0143
            oOOO0O0O.oO0OO00.BsUTWEAMAI r0 = oOOO0O0O.ooo0o.cWbN6pumKk.DxDJysLV5r()
            T r1 = r6.element
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            r0.o00000O0(r1)
        L_0x0143:
            boolean r0 = r4.OooOo0O()
            if (r0 != 0) goto L_0x017b
            boolean r0 = r9.element
            if (r0 == 0) goto L_0x017b
            boolean r0 = r8.element
            if (r0 != 0) goto L_0x017b
            io.ktor.utils.io.ByteBufferChannel$readUTF8LineToUtf8Suspend$3 r0 = new io.ktor.utils.io.ByteBufferChannel$readUTF8LineToUtf8Suspend$3     // Catch:{ EOFException -> 0x0179 }
            r0.<init>(r8)     // Catch:{ EOFException -> 0x0179 }
            r7.L$0 = r4     // Catch:{ EOFException -> 0x0179 }
            r7.L$1 = r10     // Catch:{ EOFException -> 0x0179 }
            r7.L$2 = r9     // Catch:{ EOFException -> 0x0179 }
            r7.L$3 = r8     // Catch:{ EOFException -> 0x0179 }
            r1 = 0
            r7.L$4 = r1     // Catch:{ EOFException -> 0x0179 }
            r7.L$5 = r1     // Catch:{ EOFException -> 0x0179 }
            r7.L$6 = r1     // Catch:{ EOFException -> 0x0179 }
            r7.L$7 = r1     // Catch:{ EOFException -> 0x0179 }
            r7.L$8 = r1     // Catch:{ EOFException -> 0x0179 }
            r1 = 2
            r7.label = r1     // Catch:{ EOFException -> 0x0179 }
            r1 = 1
            java.lang.Object r0 = r4.OoooO(r1, r0, r7)     // Catch:{ EOFException -> 0x0174 }
            if (r0 != r3) goto L_0x0174
            return r3
        L_0x0174:
            r3 = r8
            r5 = r10
        L_0x0176:
            r8 = r3
            r10 = r5
            goto L_0x017c
        L_0x0179:
            r1 = 1
            goto L_0x0174
        L_0x017b:
            r1 = 1
        L_0x017c:
            boolean r0 = r4.OooOo0O()
            if (r0 == 0) goto L_0x0186
            int r0 = r10.element
            if (r0 > 0) goto L_0x0191
        L_0x0186:
            boolean r0 = r8.element
            if (r0 != 0) goto L_0x0191
            boolean r0 = r9.element
            if (r0 == 0) goto L_0x018f
            goto L_0x0191
        L_0x018f:
            r6 = 0
            goto L_0x0192
        L_0x0191:
            r6 = r1
        L_0x0192:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o00O0O(java.lang.StringBuilder, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void o00Oo0(OooO0O0 oooO0O0) {
        this.pool.o00000O0(oooO0O0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = o00o0O(r1, r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final io.ktor.utils.io.HISPj7KHQ7 o00Ooo() {
        /*
            r1 = this;
            oOOO0O0O.ooo0o.BsUTWEAMAI r0 = r1.joining
            if (r0 == 0) goto L_0x000a
            io.ktor.utils.io.HISPj7KHQ7 r0 = o00o0O(r1, r0)
            if (r0 != 0) goto L_0x000b
        L_0x000a:
            r0 = r1
        L_0x000b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o00Ooo():io.ktor.utils.io.HISPj7KHQ7");
    }

    public final void o00oO0O() {
        while (true) {
            C9872eyd3OXAZgV eyd3oxazgv = (C9872eyd3OXAZgV) this._writeOp;
            if (eyd3oxazgv != null) {
                oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv2 = (oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed;
                if (eyd3oxazgv2 == null && this.joining != null) {
                    C10005OooO0oO oooO0oO = (C10005OooO0oO) this._state;
                    if (!(oooO0oO instanceof OooO0o) && !(oooO0oO instanceof C10003OooO0Oo) && oooO0oO != C10004OooO0o0.eyd3OXAZgV) {
                        return;
                    }
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Wja3o2vx62;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, eyd3oxazgv, (Object) null)) {
                        eyd3oxazgv.resumeWith(Result.m4391constructorimpl(eyd3oxazgv2 == null ? Unit.INSTANCE : Wja3o2vx62.HISPj7KHQ7(eyd3oxazgv2.eyd3OXAZgV())));
                        return;
                    } else if (atomicReferenceFieldUpdater.get(this) != eyd3oxazgv) {
                    }
                }
            } else {
                return;
            }
        }
    }

    public final void o00oO0o() {
        Throwable th = null;
        C9872eyd3OXAZgV eyd3oxazgv = (C9872eyd3OXAZgV) _readOp$FU.getAndSet(this, (Object) null);
        if (eyd3oxazgv != null) {
            oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv2 = (oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed;
            if (eyd3oxazgv2 != null) {
                th = eyd3oxazgv2.Wja3o2vx62();
            }
            if (th != null) {
                eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th)));
            } else {
                eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Boolean.TRUE));
            }
        }
    }

    public final void o00ooo() {
        C10005OooO0oO R7N8DF4OVS;
        C10005OooO0oO oooO0oO = null;
        loop0:
        while (true) {
            Object obj = this._state;
            C10005OooO0oO oooO0oO2 = (C10005OooO0oO) obj;
            OooO00o oooO00o = (OooO00o) oooO0oO;
            if (oooO00o != null) {
                oooO00o.Wja3o2vx62.cWbN6pumKk();
                o00oO0O();
                oooO0oO = null;
            }
            R7N8DF4OVS = oooO0oO2.R7N8DF4OVS();
            if ((R7N8DF4OVS instanceof OooO00o) && ((C10005OooO0oO) this._state) == oooO0oO2 && R7N8DF4OVS.Wja3o2vx62.SJowARcXwM()) {
                C10005OooO0oO oooO0oO3 = R7N8DF4OVS;
                R7N8DF4OVS = OyIbF7L6XB.eyd3OXAZgV;
                oooO0oO = oooO0oO3;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$FU;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, R7N8DF4OVS)) {
                    break loop0;
                } else if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
        }
        C10005OooO0oO oooO0oO4 = OyIbF7L6XB.eyd3OXAZgV;
        if (R7N8DF4OVS == oooO0oO4) {
            OooO00o oooO00o2 = (OooO00o) oooO0oO;
            if (oooO00o2 != null) {
                o00Oo0(oooO00o2.SJowARcXwM());
            }
            o00oO0O();
        } else if ((R7N8DF4OVS instanceof OooO00o) && R7N8DF4OVS.Wja3o2vx62.DxDJysLV5r() && R7N8DF4OVS.Wja3o2vx62.SJowARcXwM()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _state$FU;
            while (!atomicReferenceFieldUpdater2.compareAndSet(this, R7N8DF4OVS, oooO0oO4)) {
                if (atomicReferenceFieldUpdater2.get(this) != R7N8DF4OVS) {
                    return;
                }
            }
            R7N8DF4OVS.Wja3o2vx62.cWbN6pumKk();
            o00Oo0(((OooO00o) R7N8DF4OVS).SJowARcXwM());
            o00oO0O();
        }
    }

    public final void o0O0O00() {
        if (((oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed) != null && oo0o0Oo(false)) {
            BsUTWEAMAI bsUTWEAMAI = this.joining;
            if (bsUTWEAMAI != null) {
                Oooo0o(bsUTWEAMAI);
            }
            o00oO0o();
            o00oO0O();
        }
    }

    public final boolean o0OO00O(BsUTWEAMAI bsUTWEAMAI) {
        if (!oo0o0Oo(true)) {
            return false;
        }
        Oooo0o(bsUTWEAMAI);
        C9872eyd3OXAZgV eyd3oxazgv = (C9872eyd3OXAZgV) _readOp$FU.getAndSet(this, (Object) null);
        if (eyd3oxazgv != null) {
            eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new IllegalStateException("Joining is in progress"))));
        }
        o00oO0O();
        return true;
    }

    public final boolean o0OOO0o() {
        return this.joining != null && (((C10005OooO0oO) this._state) == OyIbF7L6XB.eyd3OXAZgV || (((C10005OooO0oO) this._state) instanceof OooO00o));
    }

    public final void o0Oo0oo(int i, C9872eyd3OXAZgV eyd3oxazgv) {
        loop0:
        while (true) {
            C10005OooO0oO oooO0oO = (C10005OooO0oO) this._state;
            if (oooO0oO.Wja3o2vx62._availableForRead$internal >= i || !(this.joining == null || ((C9872eyd3OXAZgV) this._writeOp) == null || (oooO0oO != OyIbF7L6XB.eyd3OXAZgV && !(oooO0oO instanceof OooO00o)))) {
                eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Boolean.TRUE));
            } else {
                oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv2 = (oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed;
                if (eyd3oxazgv2 == null) {
                    while (((C9872eyd3OXAZgV) this._readOp) == null) {
                        if (((oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed) == null) {
                            C10005OooO0oO oooO0oO2 = (C10005OooO0oO) this._state;
                            if (oooO0oO2.Wja3o2vx62._availableForRead$internal < i && (this.joining == null || ((C9872eyd3OXAZgV) this._writeOp) == null || (oooO0oO2 != OyIbF7L6XB.eyd3OXAZgV && !(oooO0oO2 instanceof OooO00o)))) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _readOp$FU;
                                while (true) {
                                    if (atomicReferenceFieldUpdater.compareAndSet(this, (Object) null, eyd3oxazgv)) {
                                        if (((oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed) == null) {
                                            C10005OooO0oO oooO0oO3 = (C10005OooO0oO) this._state;
                                            if (oooO0oO3.Wja3o2vx62._availableForRead$internal < i) {
                                                if (this.joining != null) {
                                                    if (((C9872eyd3OXAZgV) this._writeOp) != null) {
                                                        if (oooO0oO3 != OyIbF7L6XB.eyd3OXAZgV && !(oooO0oO3 instanceof OooO00o)) {
                                                            break;
                                                        }
                                                    } else {
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            }
                                        }
                                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _readOp$FU;
                                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, eyd3oxazgv, (Object) null)) {
                                            if (atomicReferenceFieldUpdater2.get(this) != eyd3oxazgv) {
                                                break loop0;
                                            }
                                        }
                                        continue;
                                    } else if (atomicReferenceFieldUpdater.get(this) != null) {
                                    }
                                }
                            }
                        }
                    }
                    throw new IllegalStateException("Operation is already in progress".toString());
                } else if (eyd3oxazgv2.Wja3o2vx62() != null) {
                    eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(eyd3oxazgv2.Wja3o2vx62())));
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    return;
                } else {
                    boolean eyd3OXAZgV = ((C10005OooO0oO) this._state).Wja3o2vx62.eyd3OXAZgV();
                    boolean z = false;
                    boolean z2 = ((C10005OooO0oO) this._state).Wja3o2vx62._availableForRead$internal >= i;
                    if (eyd3OXAZgV && z2) {
                        z = true;
                    }
                    eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Boolean.valueOf(z)));
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    return;
                }
            }
        }
        CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o0OoOo0(int r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.ktor.utils.io.ByteBufferChannel$readSuspendLoop$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.ByteBufferChannel$readSuspendLoop$1 r0 = (io.ktor.utils.io.ByteBufferChannel$readSuspendLoop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteBufferChannel$readSuspendLoop$1 r0 = new io.ktor.utils.io.ByteBufferChannel$readSuspendLoop$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            int r5 = r0.I$0
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.HISPj7KHQ7 r2 = (io.ktor.utils.io.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x008d
        L_0x002d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r2 = r4
        L_0x0039:
            java.lang.Object r6 = r2._state
            oOOO0O0O.ooo0o.OooO0oO r6 = (oOOO0O0O.ooo0o.C10005OooO0oO) r6
            oOOO0O0O.ooo0o.OooO r6 = r6.Wja3o2vx62
            int r6 = r6._availableForRead$internal
            if (r6 < r5) goto L_0x0046
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        L_0x0046:
            java.lang.Object r6 = r2._closed
            oOOO0O0O.ooo0o.eyd3OXAZgV r6 = (oOOO0O0O.ooo0o.eyd3OXAZgV) r6
            if (r6 == 0) goto L_0x0080
            java.lang.Throwable r0 = r6.Wja3o2vx62()
            if (r0 != 0) goto L_0x0077
            java.lang.Object r6 = r2._state
            oOOO0O0O.ooo0o.OooO0oO r6 = (oOOO0O0O.ooo0o.C10005OooO0oO) r6
            oOOO0O0O.ooo0o.OooO r6 = r6.Wja3o2vx62
            boolean r0 = r6.eyd3OXAZgV()
            if (r0 == 0) goto L_0x0063
            int r6 = r6._availableForRead$internal
            if (r6 < r5) goto L_0x0063
            goto L_0x0064
        L_0x0063:
            r3 = 0
        L_0x0064:
            java.lang.Object r5 = r2._readOp
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r5 = (oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV) r5
            if (r5 != 0) goto L_0x006f
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        L_0x006f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Read operation is already in progress"
            r5.<init>(r6)
            throw r5
        L_0x0077:
            java.lang.Throwable r5 = r6.Wja3o2vx62()
            oOOO0O0O.oO0O0oo0.C7731HISPj7KHQ7.HISPj7KHQ7(r5)
            r5 = 0
            throw r5
        L_0x0080:
            r0.L$0 = r2
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r6 = r2.Ooooooo(r5, r0)
            if (r6 != r1) goto L_0x008d
            return r1
        L_0x008d:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L_0x0039
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.o0OoOo0(int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final ByteBuffer o0ooOOo() {
        Throwable Wja3o2vx622;
        Throwable Wja3o2vx623;
        while (true) {
            Object obj = this._state;
            C10005OooO0oO oooO0oO = (C10005OooO0oO) obj;
            if (C8255OooO0o0.OooO0o(oooO0oO, C10004OooO0o0.eyd3OXAZgV) ? true : C8255OooO0o0.OooO0o(oooO0oO, OyIbF7L6XB.eyd3OXAZgV)) {
                oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv = (oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed;
                if (eyd3oxazgv == null || (Wja3o2vx622 = eyd3oxazgv.Wja3o2vx62()) == null) {
                    return null;
                }
                C7731HISPj7KHQ7.HISPj7KHQ7(Wja3o2vx622);
                throw null;
            }
            oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv2 = (oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed;
            if (eyd3oxazgv2 != null && (Wja3o2vx623 = eyd3oxazgv2.Wja3o2vx62()) != null) {
                C7731HISPj7KHQ7.HISPj7KHQ7(Wja3o2vx623);
                throw null;
            } else if (oooO0oO.Wja3o2vx62._availableForRead$internal == 0) {
                return null;
            } else {
                C10005OooO0oO DxDJysLV5r = oooO0oO.DxDJysLV5r();
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$FU;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, DxDJysLV5r)) {
                        ByteBuffer Wja3o2vx624 = DxDJysLV5r.Wja3o2vx62();
                        OoooO0(Wja3o2vx624, this.readPosition, DxDJysLV5r.Wja3o2vx62._availableForRead$internal);
                        return Wja3o2vx624;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
            }
        }
    }

    public final ByteBuffer o0ooOoO() {
        C10005OooO0oO BsUTWEAMAI;
        C9872eyd3OXAZgV eyd3oxazgv = (C9872eyd3OXAZgV) this._writeOp;
        if (eyd3oxazgv == null) {
            OooO0O0 oooO0O0 = null;
            while (true) {
                Object obj = this._state;
                C10005OooO0oO oooO0oO = (C10005OooO0oO) obj;
                if (this.joining != null) {
                    if (oooO0O0 != null) {
                        o00Oo0(oooO0O0);
                    }
                    return null;
                } else if (((oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed) != null) {
                    if (oooO0O0 != null) {
                        o00Oo0(oooO0O0);
                    }
                    oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv2 = (oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed;
                    C8255OooO0o0.OooOO0(eyd3oxazgv2);
                    C7731HISPj7KHQ7.HISPj7KHQ7(eyd3oxazgv2.eyd3OXAZgV());
                    throw null;
                } else {
                    if (oooO0oO == OyIbF7L6XB.eyd3OXAZgV) {
                        if (oooO0O0 == null) {
                            oooO0O0 = (OooO0O0) this.pool.OooooO0();
                            oooO0O0.Wja3o2vx62.cWbN6pumKk();
                        }
                        BsUTWEAMAI = oooO0O0.OooO0OO();
                    } else if (oooO0oO == C10004OooO0o0.eyd3OXAZgV) {
                        if (oooO0O0 != null) {
                            o00Oo0(oooO0O0);
                        }
                        if (this.joining != null) {
                            return null;
                        }
                        oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv3 = (oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed;
                        C8255OooO0o0.OooOO0(eyd3oxazgv3);
                        C7731HISPj7KHQ7.HISPj7KHQ7(eyd3oxazgv3.eyd3OXAZgV());
                        throw null;
                    } else {
                        BsUTWEAMAI = oooO0oO.BsUTWEAMAI();
                    }
                    C10005OooO0oO oooO0oO2 = BsUTWEAMAI;
                    OooO0O0 oooO0O02 = oooO0O0;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$FU;
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oooO0oO2)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            oooO0O0 = oooO0O02;
                        }
                    }
                    if (((oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed) == null) {
                        ByteBuffer eyd3OXAZgV = oooO0oO2.eyd3OXAZgV();
                        if (oooO0O02 != null) {
                            if (oooO0oO == null) {
                                C8255OooO0o0.Ooooo00("old");
                                throw null;
                            } else if (oooO0oO != OyIbF7L6XB.eyd3OXAZgV) {
                                o00Oo0(oooO0O02);
                            }
                        }
                        OoooO0(eyd3OXAZgV, this.writePosition, oooO0oO2.Wja3o2vx62._availableForWrite$internal);
                        return eyd3OXAZgV;
                    }
                    oo000o();
                    o0O0O00();
                    oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv4 = (oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed;
                    C8255OooO0o0.OooOO0(eyd3oxazgv4);
                    C7731HISPj7KHQ7.HISPj7KHQ7(eyd3oxazgv4.eyd3OXAZgV());
                    throw null;
                }
            }
        } else {
            throw new IllegalStateException("Write operation is already in progress: " + eyd3oxazgv);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x0027: MOVE  (r0v3 oOOO0O0O.ooo0o.OooO00o) = (r0v2 oOOO0O0O.ooo0o.OooO00o)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    public final void oo000o() {
        /*
            r6 = this;
            r0 = 0
        L_0x0001:
            java.lang.Object r1 = r6._state
            r2 = r1
            oOOO0O0O.ooo0o.OooO0oO r2 = (oOOO0O0O.ooo0o.C10005OooO0oO) r2
            oOOO0O0O.ooo0o.OooO0oO r2 = r2.cWbN6pumKk()
            boolean r3 = r2 instanceof oOOO0O0O.ooo0o.OooO00o
            if (r3 == 0) goto L_0x001b
            oOOO0O0O.ooo0o.OooO r3 = r2.Wja3o2vx62
            boolean r3 = r3.DxDJysLV5r()
            if (r3 == 0) goto L_0x001b
            oOOO0O0O.ooo0o.OyIbF7L6XB r0 = oOOO0O0O.ooo0o.OyIbF7L6XB.eyd3OXAZgV
            r5 = r2
            r2 = r0
            r0 = r5
        L_0x001b:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = _state$FU
        L_0x001d:
            boolean r4 = r3.compareAndSet(r6, r1, r2)
            if (r4 == 0) goto L_0x0033
            oOOO0O0O.ooo0o.OyIbF7L6XB r1 = oOOO0O0O.ooo0o.OyIbF7L6XB.eyd3OXAZgV
            if (r2 != r1) goto L_0x0032
            oOOO0O0O.ooo0o.OooO00o r0 = (oOOO0O0O.ooo0o.OooO00o) r0
            if (r0 == 0) goto L_0x0032
            oOOO0O0O.ooo0o.OooO0O0 r0 = r0.SJowARcXwM()
            r6.o00Oo0(r0)
        L_0x0032:
            return
        L_0x0033:
            java.lang.Object r4 = r3.get(r6)
            if (r4 == r1) goto L_0x001d
            goto L_0x0001
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.HISPj7KHQ7.oo000o():void");
    }

    public final boolean oo0o0Oo(boolean z) {
        OooO0O0 oooO0O0 = null;
        while (true) {
            Object obj = this._state;
            C10005OooO0oO oooO0oO = (C10005OooO0oO) obj;
            oOOO0O0O.ooo0o.eyd3OXAZgV eyd3oxazgv = (oOOO0O0O.ooo0o.eyd3OXAZgV) this._closed;
            if (oooO0O0 != null) {
                if ((eyd3oxazgv != null ? eyd3oxazgv.Wja3o2vx62() : null) == null) {
                    oooO0O0.Wja3o2vx62.cWbN6pumKk();
                }
                o00oO0O();
                oooO0O0 = null;
            }
            C10004OooO0o0 oooO0o0 = C10004OooO0o0.eyd3OXAZgV;
            if (oooO0oO == oooO0o0) {
                return true;
            }
            if (oooO0oO != OyIbF7L6XB.eyd3OXAZgV) {
                if (eyd3oxazgv != null && (oooO0oO instanceof OooO00o) && (oooO0oO.Wja3o2vx62.SJowARcXwM() || eyd3oxazgv.Wja3o2vx62() != null)) {
                    if (eyd3oxazgv.Wja3o2vx62() != null) {
                        OooO oooO = oooO0oO.Wja3o2vx62;
                        oooO.getClass();
                        OooO.Wja3o2vx62.getAndSet(oooO, 0);
                    }
                    oooO0O0 = ((OooO00o) oooO0oO).SJowARcXwM();
                } else if (!z || !(oooO0oO instanceof OooO00o) || !oooO0oO.Wja3o2vx62.SJowARcXwM()) {
                    return false;
                } else {
                    oooO0O0 = ((OooO00o) oooO0oO).SJowARcXwM();
                }
            }
            OooO0O0 oooO0O02 = oooO0O0;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$FU;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oooO0o0)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    oooO0O0 = oooO0O02;
                }
            }
            if (oooO0O02 != null && ((C10005OooO0oO) this._state) == C10004OooO0o0.eyd3OXAZgV) {
                o00Oo0(oooO0O02);
            }
            return true;
        }
        return false;
    }

    public final String toString() {
        return "ByteBufferChannel(" + hashCode() + ", " + ((C10005OooO0oO) this._state) + ')';
    }

    public /* synthetic */ HISPj7KHQ7(boolean z) {
        this(z, oOOO0O0O.ooo0o.cWbN6pumKk.eyd3OXAZgV(), 8);
    }

    public HISPj7KHQ7(ByteBuffer byteBuffer) {
        this(false, oOOO0O0O.ooo0o.cWbN6pumKk.Wja3o2vx62(), 0);
        ByteBuffer slice = byteBuffer.slice();
        C8255OooO0o0.OooOO0o(slice, "content.slice()");
        OooO0O0 oooO0O0 = new OooO0O0(0, slice);
        oooO0O0.Wja3o2vx62.R7N8DF4OVS();
        this._state = oooO0O0.OooO0OO();
        oo000o();
        oOOO0O0O.o00O0O.SJowARcXwM.OooO(this);
        o0O0O00();
    }
}
