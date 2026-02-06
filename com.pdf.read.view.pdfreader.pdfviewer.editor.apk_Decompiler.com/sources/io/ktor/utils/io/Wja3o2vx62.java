package io.ktor.utils.io;

import io.ktor.utils.io.internal.HISPj7KHQ7;
import java.io.EOFException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0O0oo0.C7732OooO0Oo;
import oOOO0O0O.oO0O0oo0.C7733OooO0o0;
import oOOO0O0O.oO0O0oo0.C7736Wja3o2vx62;
import oOOO0O0O.oO0O0oo0.DxDJysLV5r;
import oOOO0O0O.oO0O0oo0.OooO;
import oOOO0O0O.oO0O0oo0.OooO0O0;
import oOOO0O0O.oO0O0oo0.OooO0OO;
import oOOO0O0O.oO0O0oo0.OooOO0O;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0O0oo0.cWbN6pumKk;
import oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI;
import oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r;
import oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7;
import oOOO0O0O.oO0O0ooO.C7741OyIbF7L6XB;
import oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public abstract class Wja3o2vx62 implements C7736Wja3o2vx62, R7N8DF4OVS, cWbN6pumKk, OooO, C7732OooO0Oo, C7733OooO0o0 {
    public static final /* synthetic */ int Wja3o2vx62 = 0;
    private static final /* synthetic */ AtomicIntegerFieldUpdater _availableForRead$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _closed$FU;
    private static final /* synthetic */ AtomicLongFieldUpdater _totalBytesRead$FU;
    private static final /* synthetic */ AtomicLongFieldUpdater _totalBytesWritten$FU;
    private static final /* synthetic */ AtomicIntegerFieldUpdater channelSize$FU;
    @NotNull
    private volatile /* synthetic */ int _availableForRead;
    @NotNull
    private volatile /* synthetic */ Object _closed;
    @NotNull
    private volatile /* synthetic */ Object _lastReadView;
    @NotNull
    private volatile /* synthetic */ long _totalBytesRead;
    @NotNull
    private volatile /* synthetic */ long _totalBytesWritten;
    private final boolean autoFlush;
    @NotNull
    private volatile /* synthetic */ int channelSize;
    @NotNull
    private final C7738DxDJysLV5r flushBuffer;
    @NotNull
    private final Object flushMutex;
    @NotNull
    private volatile /* synthetic */ int lastReadAvailable$delegate;
    @NotNull
    private volatile /* synthetic */ Object lastReadView$delegate;
    @NotNull
    private final C7737BsUTWEAMAI readable;
    @NotNull
    private final HISPj7KHQ7 slot;
    @NotNull
    private final C7738DxDJysLV5r writable;

    static {
        Class<Wja3o2vx62> cls = Wja3o2vx62.class;
        _totalBytesRead$FU = AtomicLongFieldUpdater.newUpdater(cls, "_totalBytesRead");
        _totalBytesWritten$FU = AtomicLongFieldUpdater.newUpdater(cls, "_totalBytesWritten");
        _availableForRead$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "_availableForRead");
        channelSize$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "channelSize");
        _closed$FU = AtomicReferenceFieldUpdater.newUpdater(cls, Object.class, "_closed");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: byte[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object Oooo0oo(io.ktor.utils.io.Wja3o2vx62 r4, byte[] r5, int r6, int r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteChannelSequentialBase$readAvailable$4
            if (r0 == 0) goto L_0x0013
            r0 = r8
            io.ktor.utils.io.ByteChannelSequentialBase$readAvailable$4 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$readAvailable$4) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$readAvailable$4 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readAvailable$4
            r0.<init>(r4, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            int r7 = r0.I$1
            int r6 = r0.I$0
            java.lang.Object r4 = r0.L$1
            r5 = r4
            byte[] r5 = (byte[]) r5
            java.lang.Object r4 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r4 = (io.ktor.utils.io.Wja3o2vx62) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0074
        L_0x0034:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x003c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.lang.Throwable r8 = r4.HISPj7KHQ7()
            if (r8 != 0) goto L_0x0099
            boolean r8 = r4.Oooo0O0()
            if (r8 == 0) goto L_0x0056
            int r8 = r4._availableForRead
            if (r8 != 0) goto L_0x0056
            java.lang.Integer r4 = new java.lang.Integer
            r5 = -1
            r4.<init>(r5)
            return r4
        L_0x0056:
            if (r7 != 0) goto L_0x005f
            java.lang.Integer r4 = new java.lang.Integer
            r5 = 0
            r4.<init>(r5)
            return r4
        L_0x005f:
            int r8 = r4._availableForRead
            if (r8 != 0) goto L_0x0074
            r0.L$0 = r4
            r0.L$1 = r5
            r0.I$0 = r6
            r0.I$1 = r7
            r0.label = r3
            java.lang.Object r8 = r4.OooOoo(r3, r0)
            if (r8 != r1) goto L_0x0074
            return r1
        L_0x0074:
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r8 = r4.readable
            boolean r8 = r8.eyd3OXAZgV()
            if (r8 != 0) goto L_0x007f
            r4.Oooo0o()
        L_0x007f:
            long r7 = (long) r7
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r0 = r4.readable
            long r0 = r0.Oooo0o()
            long r7 = java.lang.Math.min(r7, r0)
            int r7 = (int) r7
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r8 = r4.readable
            oOOO0O0O.oO0oOO0O.C8258OooOO0.OooOoo0(r8, r5, r6, r7)
            r4.OooOo(r7)
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r7)
            return r4
        L_0x0099:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.Oooo0oo(io.ktor.utils.io.Wja3o2vx62, byte[], int, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object OoooO(io.ktor.utils.io.Wja3o2vx62 r6, byte[] r7, int r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            boolean r0 = r9 instanceof io.ktor.utils.io.ByteChannelSequentialBase$readFully$6
            if (r0 == 0) goto L_0x0013
            r0 = r9
            io.ktor.utils.io.ByteChannelSequentialBase$readFully$6 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$readFully$6) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$readFully$6 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readFully$6
            r0.<init>(r6, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0046
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x007c
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0032:
            int r8 = r0.I$1
            int r6 = r0.I$0
            java.lang.Object r7 = r0.L$1
            byte[] r7 = (byte[]) r7
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r2 = (io.ktor.utils.io.Wja3o2vx62) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            r5 = r9
            r9 = r6
            r6 = r2
            r2 = r5
            goto L_0x005e
        L_0x0046:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            r0.L$0 = r6
            r0.L$1 = r7
            r9 = 0
            r0.I$0 = r9
            r0.I$1 = r8
            r0.label = r4
            r6.getClass()
            java.lang.Object r2 = Oooo0oo(r6, r7, r9, r8, r0)
            if (r2 != r1) goto L_0x005e
            return r1
        L_0x005e:
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            if (r2 != r8) goto L_0x0069
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x0069:
            r4 = -1
            if (r2 == r4) goto L_0x007f
            int r9 = r9 + r2
            int r8 = r8 - r2
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r6 = r6.o000oOoO(r7, r9, r8, r0)
            if (r6 != r1) goto L_0x007c
            return r1
        L_0x007c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x007f:
            java.io.EOFException r6 = new java.io.EOFException
            java.lang.String r7 = "Unexpected end of stream"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.OoooO(io.ktor.utils.io.Wja3o2vx62, byte[], int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object Ooooo00(io.ktor.utils.io.Wja3o2vx62 r4, kotlin.jvm.functions.Function2 r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            boolean r0 = r6 instanceof io.ktor.utils.io.ByteChannelSequentialBase$readSuspendableSession$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.ByteChannelSequentialBase$readSuspendableSession$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$readSuspendableSession$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$readSuspendableSession$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readSuspendableSession$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r4 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r4 = (io.ktor.utils.io.Wja3o2vx62) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ all -> 0x002b }
            goto L_0x0043
        L_0x002b:
            r5 = move-exception
            goto L_0x0049
        L_0x002d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r0.L$0 = r4     // Catch:{ all -> 0x002b }
            r0.label = r3     // Catch:{ all -> 0x002b }
            java.lang.Object r5 = r5.invoke(r4, r0)     // Catch:{ all -> 0x002b }
            if (r5 != r1) goto L_0x0043
            return r1
        L_0x0043:
            r4.OooOooo()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L_0x0049:
            r4.OooOooo()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.Ooooo00(io.ktor.utils.io.Wja3o2vx62, kotlin.jvm.functions.Function2, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x006c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object Ooooo0o(io.ktor.utils.io.Wja3o2vx62 r6, int r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteChannelSequentialBase$readUTF8Line$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            io.ktor.utils.io.ByteChannelSequentialBase$readUTF8Line$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$readUTF8Line$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$readUTF8Line$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readUTF8Line$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 != r4) goto L_0x002c
            java.lang.Object r6 = r0.L$0
            java.lang.StringBuilder r6 = (java.lang.StringBuilder) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0064
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0034:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r0.L$0 = r8
            r0.label = r4
            boolean r2 = r6.OooOo0O()
            if (r2 == 0) goto L_0x0050
            java.lang.Throwable r6 = r6.HISPj7KHQ7()
            if (r6 != 0) goto L_0x004f
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            goto L_0x005e
        L_0x004f:
            throw r6
        L_0x0050:
            io.ktor.utils.io.ByteChannelSequentialBase$readUTF8LineTo$2 r2 = new io.ktor.utils.io.ByteChannelSequentialBase$readUTF8LineTo$2
            r2.<init>(r6, r3)
            io.ktor.utils.io.ByteChannelSequentialBase$readUTF8LineTo$3 r4 = new io.ktor.utils.io.ByteChannelSequentialBase$readUTF8LineTo$3
            r4.<init>(r6)
            java.lang.Object r6 = io.ktor.utils.io.core.internal.HISPj7KHQ7.HISPj7KHQ7(r8, r7, r2, r4, r0)
        L_0x005e:
            if (r6 != r1) goto L_0x0061
            return r1
        L_0x0061:
            r5 = r8
            r8 = r6
            r6 = r5
        L_0x0064:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r7 = r8.booleanValue()
            if (r7 != 0) goto L_0x006d
            return r3
        L_0x006d:
            java.lang.String r6 = r6.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.Ooooo0o(io.ktor.utils.io.Wja3o2vx62, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object Oooooo(io.ktor.utils.io.Wja3o2vx62 r4, byte r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            boolean r0 = r6 instanceof io.ktor.utils.io.ByteChannelSequentialBase$writeByte$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.ByteChannelSequentialBase$writeByte$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$writeByte$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$writeByte$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$writeByte$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            byte r5 = r0.B$0
            java.lang.Object r4 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r4 = (io.ktor.utils.io.Wja3o2vx62) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0045
        L_0x002d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r0.L$0 = r4
            r0.B$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.OooOoOO(r3, r0)
            if (r6 != r1) goto L_0x0045
            return r1
        L_0x0045:
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r6 = r4.writable
            byte r5 = (byte) r5
            r6.Oooo0o(r5)
            r4.OooOoO0(r3)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.Oooooo(io.ktor.utils.io.Wja3o2vx62, byte, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object OoooooO(io.ktor.utils.io.Wja3o2vx62 r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteChannelSequentialBase$writeDouble$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            io.ktor.utils.io.ByteChannelSequentialBase$writeDouble$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$writeDouble$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$writeDouble$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$writeDouble$1
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 8
            r4 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r4) goto L_0x002f
            double r1 = r0.D$0
            java.lang.Object r7 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r7 = (io.ktor.utils.io.Wja3o2vx62) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x004a
        L_0x002f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0037:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            r0.L$0 = r7
            r5 = 0
            r0.D$0 = r5
            r0.label = r4
            java.lang.Object r8 = r7.OooOoOO(r3, r0)
            if (r8 != r1) goto L_0x0049
            return r1
        L_0x0049:
            r1 = r5
        L_0x004a:
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r8 = r7.writable
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            int r0 = r8.OooOo0o()
            int r4 = r8.OooOOOo()
            int r4 = r4 - r0
            if (r4 <= r3) goto L_0x0069
            int r4 = r0 + 8
            r8.Oooo00O(r4)
            java.nio.ByteBuffer r8 = r8.OooOOoo()
            r8.putDouble(r0, r1)
            goto L_0x0070
        L_0x0069:
            long r0 = java.lang.Double.doubleToRawLongBits(r1)
            oOOO0O0O.oOOO0OO0.Wja3o2vx62.OoooOoo(r8, r0)
        L_0x0070:
            r7.OooOoO0(r3)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.OoooooO(io.ktor.utils.io.Wja3o2vx62, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object Ooooooo(io.ktor.utils.io.Wja3o2vx62 r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            boolean r0 = r6 instanceof io.ktor.utils.io.ByteChannelSequentialBase$writeFloat$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.ByteChannelSequentialBase$writeFloat$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$writeFloat$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$writeFloat$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$writeFloat$1
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 4
            r4 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 != r4) goto L_0x0030
            float r5 = r0.F$0
            java.lang.Object r0 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r0 = (io.ktor.utils.io.Wja3o2vx62) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r6 = r5
            r5 = r0
            goto L_0x0049
        L_0x0030:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0038:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r0.L$0 = r5
            r6 = 0
            r0.F$0 = r6
            r0.label = r4
            java.lang.Object r0 = r5.OooOoOO(r3, r0)
            if (r0 != r1) goto L_0x0049
            return r1
        L_0x0049:
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r0 = r5.writable
            java.lang.String r1 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            int r1 = r0.OooOo0o()
            int r2 = r0.OooOOOo()
            int r2 = r2 - r1
            if (r2 <= r3) goto L_0x0068
            int r2 = r1 + 4
            r0.Oooo00O(r2)
            java.nio.ByteBuffer r0 = r0.OooOOoo()
            r0.putFloat(r1, r6)
            goto L_0x006f
        L_0x0068:
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            oOOO0O0O.oOOO0OO0.Wja3o2vx62.OoooOoO(r0, r6)
        L_0x006f:
            r5.OooOoO0(r3)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.Ooooooo(io.ktor.utils.io.Wja3o2vx62, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00cb A[EDGE_INSN: B:35:0x00cb->B:28:0x00cb ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object o00O0O(io.ktor.utils.io.Wja3o2vx62 r24, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r25) {
        /*
            r0 = r25
            boolean r1 = r0 instanceof io.ktor.utils.io.ByteChannelSequentialBase$writeFully$3
            if (r1 == 0) goto L_0x0017
            r1 = r0
            io.ktor.utils.io.ByteChannelSequentialBase$writeFully$3 r1 = (io.ktor.utils.io.ByteChannelSequentialBase$writeFully$3) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.label = r2
            r2 = r24
            goto L_0x001e
        L_0x0017:
            io.ktor.utils.io.ByteChannelSequentialBase$writeFully$3 r1 = new io.ktor.utils.io.ByteChannelSequentialBase$writeFully$3
            r2 = r24
            r1.<init>(r2, r0)
        L_0x001e:
            java.lang.Object r0 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r1.label
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L_0x0045
            if (r4 != r6) goto L_0x003d
            int r2 = r1.I$1
            int r4 = r1.I$0
            java.lang.Object r7 = r1.L$1
            java.nio.ByteBuffer r7 = (java.nio.ByteBuffer) r7
            java.lang.Object r8 = r1.L$0
            io.ktor.utils.io.Wja3o2vx62 r8 = (io.ktor.utils.io.Wja3o2vx62) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            r0 = r2
            r15 = r7
            r2 = r8
            goto L_0x005f
        L_0x003d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0045:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            r0 = 0
            r4 = r0
            r7 = r5
        L_0x004b:
            if (r0 >= r4) goto L_0x00e1
            r1.L$0 = r2
            r1.L$1 = r7
            r1.I$0 = r4
            r1.I$1 = r0
            r1.label = r6
            java.lang.Object r8 = r2.OooOoOO(r6, r1)
            if (r8 != r3) goto L_0x005e
            return r3
        L_0x005e:
            r15 = r7
        L_0x005f:
            int r7 = r2.Oooo0()
            int r8 = r4 - r0
            int r14 = java.lang.Math.min(r7, r8)
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r12 = r2.writable
            java.lang.String r7 = "$this$writeFully"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r7)
            java.lang.String r7 = "src"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r7)
            long r7 = (long) r0
            long r9 = (long) r14
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r11 = oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.DxDJysLV5r(r12, r6, r5)
            r16 = r7
            r13 = r11
            r10 = r9
        L_0x007f:
            int r7 = r13.cWbN6pumKk()     // Catch:{ all -> 0x00db }
            int r8 = r13.OooO0O0()     // Catch:{ all -> 0x00db }
            int r7 = r7 - r8
            long r7 = (long) r7     // Catch:{ all -> 0x00db }
            long r8 = java.lang.Math.min(r10, r7)     // Catch:{ all -> 0x00db }
            java.nio.ByteBuffer r18 = r13.SJowARcXwM()     // Catch:{ all -> 0x00db }
            int r7 = r13.OooO0O0()     // Catch:{ all -> 0x00db }
            long r5 = (long) r7
            r7 = r15
            r19 = r8
            r8 = r16
            r21 = r10
            r10 = r19
            r24 = r1
            r23 = r3
            r1 = r12
            r3 = r13
            r12 = r5
            r5 = r14
            r14 = r18
            oOOO0O0O.oOo00OOO.C9763eyd3OXAZgV.Wja3o2vx62(r7, r8, r10, r12, r14)     // Catch:{ all -> 0x00c9 }
            r6 = r19
            int r8 = (int) r6     // Catch:{ all -> 0x00c9 }
            r3.HISPj7KHQ7(r8)     // Catch:{ all -> 0x00c9 }
            long r16 = r16 + r6
            long r10 = r21 - r6
            r6 = 0
            int r6 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r6 <= 0) goto L_0x00cb
            r6 = 1
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r13 = oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.DxDJysLV5r(r1, r6, r3)     // Catch:{ all -> 0x00c9 }
            r12 = r1
            r14 = r5
            r3 = r23
            r5 = 0
            r1 = r24
            goto L_0x007f
        L_0x00c9:
            r0 = move-exception
            goto L_0x00dd
        L_0x00cb:
            r6 = 1
            r1.eyd3OXAZgV()
            int r0 = r0 + r5
            r2.OooOoO0(r5)
            r1 = r24
            r7 = r15
            r3 = r23
            r5 = 0
            goto L_0x004b
        L_0x00db:
            r0 = move-exception
            r1 = r12
        L_0x00dd:
            r1.eyd3OXAZgV()
            throw r0
        L_0x00e1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.o00O0O(io.ktor.utils.io.Wja3o2vx62, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object o00Oo0(io.ktor.utils.io.Wja3o2vx62 r5, int r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            boolean r0 = r7 instanceof io.ktor.utils.io.ByteChannelSequentialBase$writeInt$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            io.ktor.utils.io.ByteChannelSequentialBase$writeInt$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$writeInt$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$writeInt$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$writeInt$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 4
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            int r6 = r0.I$0
            java.lang.Object r5 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r5 = (io.ktor.utils.io.Wja3o2vx62) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0046
        L_0x002e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0036:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            r0.L$0 = r5
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r7 = r5.OooOoOO(r4, r0)
            if (r7 != r1) goto L_0x0046
            return r1
        L_0x0046:
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r7 = r5.writable
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            int r0 = r7.OooOo0o()
            int r1 = r7.OooOOOo()
            int r1 = r1 - r0
            if (r1 <= r4) goto L_0x0065
            int r1 = r0 + 4
            r7.Oooo00O(r1)
            java.nio.ByteBuffer r7 = r7.OooOOoo()
            r7.putInt(r0, r6)
            goto L_0x0068
        L_0x0065:
            oOOO0O0O.oOOO0OO0.Wja3o2vx62.OoooOoO(r7, r6)
        L_0x0068:
            r5.OooOoO0(r4)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.o00Oo0(io.ktor.utils.io.Wja3o2vx62, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object o00Ooo(io.ktor.utils.io.Wja3o2vx62 r5, long r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteChannelSequentialBase$writeLong$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            io.ktor.utils.io.ByteChannelSequentialBase$writeLong$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$writeLong$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$writeLong$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$writeLong$1
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 8
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            long r6 = r0.J$0
            java.lang.Object r5 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r5 = (io.ktor.utils.io.Wja3o2vx62) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0047
        L_0x002f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0037:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            r0.L$0 = r5
            r0.J$0 = r6
            r0.label = r3
            java.lang.Object r8 = r5.OooOoOO(r4, r0)
            if (r8 != r1) goto L_0x0047
            return r1
        L_0x0047:
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r8 = r5.writable
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            int r0 = r8.OooOo0o()
            int r1 = r8.OooOOOo()
            int r1 = r1 - r0
            if (r1 <= r4) goto L_0x0066
            int r1 = r0 + 8
            r8.Oooo00O(r1)
            java.nio.ByteBuffer r8 = r8.OooOOoo()
            r8.putLong(r0, r6)
            goto L_0x0069
        L_0x0066:
            oOOO0O0O.oOOO0OO0.Wja3o2vx62.OoooOoo(r8, r6)
        L_0x0069:
            r5.OooOoO0(r4)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.o00Ooo(io.ktor.utils.io.Wja3o2vx62, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: oOOO0O0O.oO0O0ooO.BsUTWEAMAI} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object o00o0O(io.ktor.utils.io.Wja3o2vx62 r4, oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            boolean r0 = r6 instanceof io.ktor.utils.io.ByteChannelSequentialBase$writePacket$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.ByteChannelSequentialBase$writePacket$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$writePacket$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$writePacket$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$writePacket$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 != r3) goto L_0x0030
            java.lang.Object r4 = r0.L$1
            r5 = r4
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r5 = (oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI) r5
            java.lang.Object r4 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r4 = (io.ktor.utils.io.Wja3o2vx62) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0048
        L_0x0030:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0038:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = r4.OooOoOO(r3, r0)
            if (r6 != r1) goto L_0x0048
            return r1
        L_0x0048:
            long r0 = r5.Oooo0o()
            int r6 = (int) r0
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r0 = r4.writable
            r0.o000oOoO(r5)
            r4.OooOoO0(r6)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.o00o0O(io.ktor.utils.io.Wja3o2vx62, oOOO0O0O.oO0O0ooO.BsUTWEAMAI, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object o00ooo(io.ktor.utils.io.Wja3o2vx62 r5, short r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            boolean r0 = r7 instanceof io.ktor.utils.io.ByteChannelSequentialBase$writeShort$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            io.ktor.utils.io.ByteChannelSequentialBase$writeShort$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$writeShort$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$writeShort$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$writeShort$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r4) goto L_0x002e
            short r6 = r0.S$0
            java.lang.Object r5 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r5 = (io.ktor.utils.io.Wja3o2vx62) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0046
        L_0x002e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0036:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            r0.L$0 = r5
            r0.S$0 = r6
            r0.label = r4
            java.lang.Object r7 = r5.OooOoOO(r3, r0)
            if (r7 != r1) goto L_0x0046
            return r1
        L_0x0046:
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r7 = r5.writable
            short r6 = (short) r6
            oOOO0O0O.oOOO0OO0.Wja3o2vx62.Ooooo00(r7, r6)
            r5.OooOoO0(r3)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.o00ooo(io.ktor.utils.io.Wja3o2vx62, short, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: oOOO0O0O.oO0O0ooO.HISPj7KHQ7} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object o0OoOo0(io.ktor.utils.io.Wja3o2vx62 r4, oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7 r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            boolean r0 = r6 instanceof io.ktor.utils.io.ByteChannelSequentialBase$writeFully$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.ByteChannelSequentialBase$writeFully$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$writeFully$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$writeFully$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$writeFully$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 != r3) goto L_0x0030
            java.lang.Object r4 = r0.L$1
            r5 = r4
            oOOO0O0O.oO0O0ooO.HISPj7KHQ7 r5 = (oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7) r5
            java.lang.Object r4 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r4 = (io.ktor.utils.io.Wja3o2vx62) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0048
        L_0x0030:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0038:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = r4.OooOoOO(r3, r0)
            if (r6 != r1) goto L_0x0048
            return r1
        L_0x0048:
            int r6 = r5.OooO0O0()
            int r0 = r5.OyIbF7L6XB()
            int r6 = r6 - r0
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r0 = r4.writable
            int r1 = r5.OooO0O0()
            int r2 = r5.OyIbF7L6XB()
            int r1 = r1 - r2
            oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooooO(r0, r5, r1)
            r4.OooOoO0(r6)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.o0OoOo0(io.ktor.utils.io.Wja3o2vx62, oOOO0O0O.oO0O0ooO.HISPj7KHQ7, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object ooOO(io.ktor.utils.io.Wja3o2vx62 r5, byte[] r6, int r7, int r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            boolean r0 = r9 instanceof io.ktor.utils.io.ByteChannelSequentialBase$writeFully$2
            if (r0 == 0) goto L_0x0013
            r0 = r9
            io.ktor.utils.io.ByteChannelSequentialBase$writeFully$2 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$writeFully$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$writeFully$2 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$writeFully$2
            r0.<init>(r5, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003e
            if (r2 != r3) goto L_0x0036
            int r5 = r0.I$1
            int r6 = r0.I$0
            java.lang.Object r7 = r0.L$1
            byte[] r7 = (byte[]) r7
            java.lang.Object r8 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r8 = (io.ktor.utils.io.Wja3o2vx62) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            r4 = r8
            r8 = r6
            r6 = r4
            goto L_0x005a
        L_0x0036:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x003e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            int r8 = r8 + r7
            r4 = r6
            r6 = r5
            r5 = r8
            r8 = r7
            r7 = r4
        L_0x0047:
            if (r8 >= r5) goto L_0x006e
            r0.L$0 = r6
            r0.L$1 = r7
            r0.I$0 = r8
            r0.I$1 = r5
            r0.label = r3
            java.lang.Object r9 = r6.OooOoOO(r3, r0)
            if (r9 != r1) goto L_0x005a
            return r1
        L_0x005a:
            int r9 = r6.Oooo0()
            int r2 = r5 - r8
            int r9 = java.lang.Math.min(r9, r2)
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r2 = r6.writable
            oOOO0O0O.oO0oOoO0.C8368OooOo0o.Ooooooo(r2, r7, r8, r9)
            int r8 = r8 + r9
            r6.OooOoO0(r9)
            goto L_0x0047
        L_0x006e:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.ooOO(io.ktor.utils.io.Wja3o2vx62, byte[], int, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final boolean BsUTWEAMAI(Throwable th) {
        OooO0O0 HISPj7KHQ7 = th == null ? OooO0OO.HISPj7KHQ7() : new OooO0O0(th);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _closed$FU;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, (Object) null, HISPj7KHQ7)) {
            if (atomicReferenceFieldUpdater.get(this) != null) {
                return false;
            }
        }
        if (th != null) {
            this.readable.release();
            this.writable.close();
            this.flushBuffer.close();
        } else {
            Oooo00o();
            this.writable.close();
        }
        this.slot.HISPj7KHQ7(th);
        return true;
    }

    public final boolean DxDJysLV5r(Throwable th) {
        if (HISPj7KHQ7() != null || Oooo0O0()) {
            return false;
        }
        if (th == null) {
            th = new CancellationException("Channel cancelled");
        }
        return BsUTWEAMAI(th);
    }

    public final Throwable HISPj7KHQ7() {
        OooO0O0 oooO0O0 = (OooO0O0) this._closed;
        if (oooO0O0 != null) {
            return oooO0O0.HISPj7KHQ7();
        }
        return null;
    }

    public final int OooO(int i) {
        Throwable HISPj7KHQ7 = HISPj7KHQ7();
        if (HISPj7KHQ7 != null) {
            throw HISPj7KHQ7;
        } else if (i == 0) {
            return 0;
        } else {
            int DxDJysLV5r = this.readable.DxDJysLV5r(i);
            OooOo(i);
            OooooO0(1);
            return DxDJysLV5r;
        }
    }

    public final int OooO00o() {
        return this._availableForRead;
    }

    public final Object OooO0O0(long j, C9872eyd3OXAZgV eyd3oxazgv) {
        long OyIbF7L6XB = this.readable.OyIbF7L6XB(j);
        OooOo((int) OyIbF7L6XB);
        if (OyIbF7L6XB != j && !OooOo0O()) {
            return Oooo000(j, OyIbF7L6XB, eyd3oxazgv);
        }
        Throwable HISPj7KHQ7 = HISPj7KHQ7();
        if (HISPj7KHQ7 == null) {
            return new Long(OyIbF7L6XB);
        }
        throw HISPj7KHQ7;
    }

    public final Object OooO0OO(C9872eyd3OXAZgV eyd3oxazgv) {
        if (!(!this.readable.OooOOoo())) {
            return OoooO00(eyd3oxazgv);
        }
        byte readByte = this.readable.readByte();
        OooOo(1);
        return Byte.valueOf(readByte);
    }

    public final Object OooO0Oo(int i, C9872eyd3OXAZgV eyd3oxazgv) {
        return o00Oo0(this, i, eyd3oxazgv);
    }

    public final Object OooO0o(C7750eyd3OXAZgV eyd3oxazgv, ContinuationImpl continuationImpl) {
        return Oooo0oO(eyd3oxazgv, continuationImpl);
    }

    public final Object OooO0o0(byte[] bArr, int i, int i2, C9872eyd3OXAZgV eyd3oxazgv) {
        return ooOO(this, bArr, i, i2, eyd3oxazgv);
    }

    public final Object OooO0oO(long j, ContinuationImpl continuationImpl) {
        return o00Ooo(this, j, continuationImpl);
    }

    public final Object OooO0oo(C7737BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV eyd3oxazgv) {
        return o00o0O(this, bsUTWEAMAI, eyd3oxazgv);
    }

    public final Object OooOO0(C7739HISPj7KHQ7 hISPj7KHQ7, ContinuationImpl continuationImpl) {
        return o0OoOo0(this, hISPj7KHQ7, continuationImpl);
    }

    public final OooOO0O OooOO0O() {
        return new DxDJysLV5r(this);
    }

    public final void OooOO0o(int i) {
        this.writable.eyd3OXAZgV();
        OooOoO0(i);
    }

    public final OooO OooOOO() {
        return this;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooOOO0(java.nio.ByteBuffer r19, long r20, long r22, long r24, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r26) {
        /*
            r18 = this;
            r0 = r18
            r1 = r26
            boolean r2 = r1 instanceof io.ktor.utils.io.ByteChannelSequentialBase$peekTo$1
            if (r2 == 0) goto L_0x0017
            r2 = r1
            io.ktor.utils.io.ByteChannelSequentialBase$peekTo$1 r2 = (io.ktor.utils.io.ByteChannelSequentialBase$peekTo$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001c
        L_0x0017:
            io.ktor.utils.io.ByteChannelSequentialBase$peekTo$1 r2 = new io.ktor.utils.io.ByteChannelSequentialBase$peekTo$1
            r2.<init>(r0, r1)
        L_0x001c:
            java.lang.Object r1 = r2.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L_0x0037
            if (r4 != r5) goto L_0x002f
            java.lang.Object r2 = r2.L$0
            kotlin.jvm.internal.Ref$LongRef r2 = (kotlin.jvm.internal.Ref$LongRef) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            goto L_0x005e
        L_0x002f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0037:
            kotlin.Wja3o2vx62.Wja3o2vx62(r1)
            kotlin.jvm.internal.Ref$LongRef r1 = new kotlin.jvm.internal.Ref$LongRef
            r1.<init>()
            io.ktor.utils.io.ByteChannelSequentialBase$peekTo$2 r4 = new io.ktor.utils.io.ByteChannelSequentialBase$peekTo$2
            r17 = 0
            r9 = 0
            r6 = r4
            r7 = r22
            r11 = r1
            r12 = r24
            r14 = r19
            r15 = r20
            r6.<init>(r7, r9, r11, r12, r14, r15, r17)
            r2.L$0 = r1
            r2.label = r5
            java.lang.Object r2 = Ooooo00(r0, r4, r2)
            if (r2 != r3) goto L_0x005d
            return r3
        L_0x005d:
            r2 = r1
        L_0x005e:
            long r1 = r2.element
            java.lang.Long r3 = new java.lang.Long
            r3.<init>(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.OooOOO0(java.nio.ByteBuffer, long, long, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final Object OooOOOO(byte[] bArr, int i, int i2, C9872eyd3OXAZgV eyd3oxazgv) {
        return Oooo0oo(this, bArr, i, i2, eyd3oxazgv);
    }

    public final Object OooOOOo(C9872eyd3OXAZgV eyd3oxazgv) {
        if (!this.readable.OoooO00(2)) {
            return OoooOoo(eyd3oxazgv);
        }
        short OoooooO = C8259OooOO0O.OoooooO(this.readable);
        OooOo(2);
        return new Short(OoooooO);
    }

    public final void OooOOo() {
        OooOooo();
    }

    public final Object OooOOo0(Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        Object invoke = function2.invoke(new DxDJysLV5r(this), eyd3oxazgv);
        return invoke == CoroutineSingletons.COROUTINE_SUSPENDED ? invoke : Unit.INSTANCE;
    }

    public final Object OooOOoo(int i, C9872eyd3OXAZgV eyd3oxazgv) {
        if (i >= 0) {
            long j = (long) i;
            if (j <= 4088) {
                OooOooo();
                return i == 0 ? Boolean.valueOf(!OooOo0O()) : this.readable.Oooo0o() >= j ? Boolean.TRUE : OooOoo(i, eyd3oxazgv);
            }
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "atLeast parameter shouldn't be larger than max buffer size of 4088: ").toString());
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "atLeast parameter shouldn't be negative: ").toString());
    }

    public final void OooOo(int i) {
        if (i >= 0) {
            int i2 = -i;
            channelSize$FU.getAndAdd(this, i2);
            _totalBytesRead$FU.addAndGet(this, (long) i);
            _availableForRead$FU.getAndAdd(this, i2);
            if (this.channelSize < 0) {
                StringBuilder sb = new StringBuilder("Readable bytes count is negative: ");
                OooOOO0.OooOOOo(sb, this._availableForRead, ", ", i, " in ");
                sb.append(this);
                throw new IllegalStateException(sb.toString().toString());
            } else if (this._availableForRead >= 0) {
                this.slot.Wja3o2vx62();
            } else {
                StringBuilder sb2 = new StringBuilder("Readable bytes count is negative: ");
                OooOOO0.OooOOOo(sb2, this._availableForRead, ", ", i, " in ");
                sb2.append(this);
                throw new IllegalStateException(sb2.toString().toString());
            }
        } else {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Can't read negative amount of bytes: ").toString());
        }
    }

    public final Object OooOo0(long j, C9872eyd3OXAZgV eyd3oxazgv) {
        Throwable HISPj7KHQ7 = HISPj7KHQ7();
        if (HISPj7KHQ7 == null) {
            C7738DxDJysLV5r dxDJysLV5r = new C7738DxDJysLV5r();
            long min = Math.min(j, this.readable.Oooo0o());
            dxDJysLV5r.o00ooo(this.readable, min);
            OooOo((int) min);
            if (j - ((long) dxDJysLV5r.OooOoOO()) != 0 && !OooOo0O()) {
                return OoooOoO(dxDJysLV5r, j, eyd3oxazgv);
            }
            Throwable HISPj7KHQ72 = HISPj7KHQ7();
            if (HISPj7KHQ72 == null) {
                return dxDJysLV5r.o000000();
            }
            dxDJysLV5r.close();
            throw HISPj7KHQ72;
        }
        throw HISPj7KHQ7;
    }

    public final Object OooOo00(C9872eyd3OXAZgV eyd3oxazgv) {
        if (!this.readable.OoooO00(8)) {
            return OoooOOo(eyd3oxazgv);
        }
        long Oooooo = C8259OooOO0O.Oooooo(this.readable);
        OooOo(8);
        return new Long(Oooooo);
    }

    public final boolean OooOo0O() {
        OooO0O0 oooO0O0 = (OooO0O0) this._closed;
        return (oooO0O0 != null ? oooO0O0.HISPj7KHQ7() : null) != null || (Oooo0O0() && this.channelSize == 0);
    }

    public final boolean OooOo0o() {
        return this.autoFlush;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooOoO(int r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.utils.io.ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            io.ktor.utils.io.ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            int r6 = r0.I$0
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r2 = (io.ktor.utils.io.Wja3o2vx62) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0039
        L_0x002d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            r2 = r5
        L_0x0039:
            int r7 = r2._availableForRead
            if (r7 >= r6) goto L_0x0057
            boolean r7 = r2.OooOo0O()
            if (r7 != 0) goto L_0x0057
            io.ktor.utils.io.internal.HISPj7KHQ7 r7 = r2.slot
            io.ktor.utils.io.ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$2 r4 = new io.ktor.utils.io.ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForRead$2
            r4.<init>(r2, r6)
            r0.L$0 = r2
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r7 = r7.eyd3OXAZgV(r4, r0)
            if (r7 != r1) goto L_0x0039
            return r1
        L_0x0057:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.OooOoO(int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void OooOoO0(int i) {
        if (i >= 0) {
            channelSize$FU.getAndAdd(this, i);
            _totalBytesWritten$FU.addAndGet(this, (long) i);
            if (this.channelSize >= 0) {
                if (Oooo0O0()) {
                    this.writable.close();
                    Oooo00O();
                }
                if (this.autoFlush || Oooo0() == 0) {
                    Oooo00o();
                    return;
                }
                return;
            }
            StringBuilder sb = new StringBuilder("Readable bytes count is negative: ");
            OooOOO0.OooOOOo(sb, this.channelSize, ", ", i, " in ");
            sb.append(this);
            throw new IllegalStateException(sb.toString().toString());
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Can't write negative amount of bytes: ").toString());
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooOoOO(int r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.utils.io.ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            io.ktor.utils.io.ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            int r6 = r0.I$0
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r2 = (io.ktor.utils.io.Wja3o2vx62) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0039
        L_0x002d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            r2 = r5
        L_0x0039:
            int r7 = r2.Oooo0()
            if (r7 >= r6) goto L_0x005f
            boolean r7 = r2.Oooo0O0()
            if (r7 != 0) goto L_0x005f
            boolean r7 = r2.Oooo00o()
            if (r7 != 0) goto L_0x0039
            io.ktor.utils.io.internal.HISPj7KHQ7 r7 = r2.slot
            io.ktor.utils.io.ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$2 r4 = new io.ktor.utils.io.ByteChannelSequentialBase$awaitAtLeastNBytesAvailableForWrite$2
            r4.<init>(r2, r6)
            r0.L$0 = r2
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r7 = r7.eyd3OXAZgV(r4, r0)
            if (r7 != r1) goto L_0x0039
            return r1
        L_0x005f:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.OooOoOO(int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooOoo(int r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.ktor.utils.io.ByteChannelSequentialBase$awaitSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.ByteChannelSequentialBase$awaitSuspend$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$awaitSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$awaitSuspend$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$awaitSuspend$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            int r5 = r0.I$0
            java.lang.Object r0 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r0 = (io.ktor.utils.io.Wja3o2vx62) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0048
        L_0x002d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            if (r5 < 0) goto L_0x0063
            r0.L$0 = r4
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.OooOoO(r5, r0)
            if (r6 != r1) goto L_0x0047
            return r1
        L_0x0047:
            r0 = r4
        L_0x0048:
            r0.Oooo0o()
            java.lang.Throwable r6 = r0.HISPj7KHQ7()
            if (r6 != 0) goto L_0x0062
            boolean r6 = r0.OooOo0O()
            if (r6 != 0) goto L_0x005c
            int r6 = r0._availableForRead
            if (r6 < r5) goto L_0x005c
            goto L_0x005d
        L_0x005c:
            r3 = 0
        L_0x005d:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        L_0x0062:
            throw r6
        L_0x0063:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Failed requirement."
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.OooOoo(int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final Object OooOoo0(C9872eyd3OXAZgV eyd3oxazgv) {
        return this.readable.OooOOoo() ^ true ? Boolean.TRUE : OooOoo(1, eyd3oxazgv);
    }

    public final void OooOooO(int i, C7738DxDJysLV5r dxDJysLV5r) {
        Throwable HISPj7KHQ7 = HISPj7KHQ7();
        if (HISPj7KHQ7 != null) {
            if (dxDJysLV5r != null) {
                dxDJysLV5r.close();
            }
            throw HISPj7KHQ7;
        } else if (Oooo0O0() && this._availableForRead < i) {
            if (dxDJysLV5r != null) {
                dxDJysLV5r.close();
            }
            throw new EOFException(OooOOO0.DxDJysLV5r(i, " bytes required but EOF reached"));
        }
    }

    public final void OooOooo() {
        C7750eyd3OXAZgV eyd3oxazgv = (C7750eyd3OXAZgV) this.lastReadView$delegate;
        int OooO0O0 = this.lastReadAvailable$delegate - (eyd3oxazgv.OooO0O0() - eyd3oxazgv.OyIbF7L6XB());
        if (((C7750eyd3OXAZgV) this.lastReadView$delegate) != C7750eyd3OXAZgV.Empty) {
            C7747DxDJysLV5r.HISPj7KHQ7(this.readable, (C7750eyd3OXAZgV) this.lastReadView$delegate);
        }
        if (OooO0O0 > 0) {
            OooOo(OooO0O0);
        }
        this.lastReadAvailable$delegate = 0;
        int i = C7750eyd3OXAZgV.HISPj7KHQ7;
        this.lastReadView$delegate = C7750eyd3OXAZgV.Empty;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0072 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0073 A[PHI: r6 
      PHI: (r6v2 java.lang.Object) = (r6v6 java.lang.Object), (r6v1 java.lang.Object) binds: [B:26:0x0070, B:10:0x0026] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Oooo(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.ktor.utils.io.ByteChannelSequentialBase$readBooleanSlow$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.ByteChannelSequentialBase$readBooleanSlow$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$readBooleanSlow$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$readBooleanSlow$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readBooleanSlow$1
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0073
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0032:
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r2 = (io.ktor.utils.io.Wja3o2vx62) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0049
        L_0x003a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r5.OooOoo(r4, r0)
            if (r6 != r1) goto L_0x0048
            return r1
        L_0x0048:
            r2 = r5
        L_0x0049:
            r6 = 0
            r2.OooOooO(r4, r6)
            r0.L$0 = r6
            r0.label = r3
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r6 = r2.readable
            boolean r6 = r6.eyd3OXAZgV()
            if (r6 == 0) goto L_0x006c
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r6 = r2.readable
            byte r6 = r6.readByte()
            if (r6 != r4) goto L_0x0063
            r6 = r4
            goto L_0x0064
        L_0x0063:
            r6 = 0
        L_0x0064:
            r2.OooOo(r4)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            goto L_0x0070
        L_0x006c:
            java.lang.Object r6 = r2.Oooo(r0)
        L_0x0070:
            if (r6 != r1) goto L_0x0073
            return r1
        L_0x0073:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.Oooo(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final int Oooo0() {
        return Math.max(0, 4088 - this.channelSize);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x006a, code lost:
        if (r2.OooOo0O() == false) goto L_0x003e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Oooo000(long r9, long r11, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r13) {
        /*
            r8 = this;
            boolean r0 = r13 instanceof io.ktor.utils.io.ByteChannelSequentialBase$discardSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r13
            io.ktor.utils.io.ByteChannelSequentialBase$discardSuspend$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$discardSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$discardSuspend$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$discardSuspend$1
            r0.<init>(r8, r13)
        L_0x0018:
            java.lang.Object r13 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            long r9 = r0.J$1
            long r11 = r0.J$0
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r2 = (io.ktor.utils.io.Wja3o2vx62) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            r6 = r9
            r9 = r11
            r11 = r6
            goto L_0x004d
        L_0x0032:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x003a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            r2 = r8
        L_0x003e:
            r0.L$0 = r2
            r0.J$0 = r9
            r0.J$1 = r11
            r0.label = r3
            java.lang.Object r13 = r2.OooOOoo(r3, r0)
            if (r13 != r1) goto L_0x004d
            return r1
        L_0x004d:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L_0x006c
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r13 = r2.readable
            long r4 = r9 - r11
            long r4 = r13.OyIbF7L6XB(r4)
            int r13 = (int) r4
            r2.OooOo(r13)
            long r11 = r11 + r4
            int r13 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r13 >= 0) goto L_0x006c
            boolean r13 = r2.OooOo0O()
            if (r13 == 0) goto L_0x003e
        L_0x006c:
            java.lang.Throwable r9 = r2.HISPj7KHQ7()
            if (r9 != 0) goto L_0x0078
            java.lang.Long r9 = new java.lang.Long
            r9.<init>(r11)
            return r9
        L_0x0078:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.Oooo000(long, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void Oooo00O() {
        if (Oooo0O0()) {
            Throwable HISPj7KHQ7 = HISPj7KHQ7();
            if (HISPj7KHQ7 == null) {
                HISPj7KHQ7 = new ClosedWriteChannelException("Channel " + this + " is already closed");
            }
            throw HISPj7KHQ7;
        }
    }

    public final boolean Oooo00o() {
        if (this.writable.OooOoOO() == 0) {
            this.slot.Wja3o2vx62();
            return false;
        }
        synchronized (this.flushMutex) {
            int OooOoOO = this.writable.OooOoOO();
            C7750eyd3OXAZgV Oooo0o0 = this.writable.Oooo0o0();
            C8255OooO0o0.OooOO0(Oooo0o0);
            this.flushBuffer.OoooO00(Oooo0o0);
            _availableForRead$FU.addAndGet(this, OooOoOO);
        }
        this.slot.Wja3o2vx62();
        return true;
    }

    public final boolean Oooo0O0() {
        return this._closed != null;
    }

    public final C7737BsUTWEAMAI Oooo0OO() {
        return this.readable;
    }

    public final void Oooo0o() {
        synchronized (this.flushMutex) {
            C7737BsUTWEAMAI bsUTWEAMAI = this.readable;
            C7738DxDJysLV5r dxDJysLV5r = this.flushBuffer;
            C8255OooO0o0.OooOOO0(bsUTWEAMAI, "<this>");
            C8255OooO0o0.OooOOO0(dxDJysLV5r, "builder");
            int OooOoOO = dxDJysLV5r.OooOoOO();
            C7750eyd3OXAZgV Oooo0o0 = dxDJysLV5r.Oooo0o0();
            if (Oooo0o0 != null) {
                if (OooOoOO > C7741OyIbF7L6XB.HISPj7KHQ7() || Oooo0o0.OooOOo0() != null || !bsUTWEAMAI.o0000O0O(Oooo0o0)) {
                    bsUTWEAMAI.Wja3o2vx62(Oooo0o0);
                } else {
                    dxDJysLV5r.Wja3o2vx62();
                }
            }
        }
    }

    public final C7738DxDJysLV5r Oooo0o0() {
        return this.writable;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Oooo0oO(oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7 r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.utils.io.ByteChannelSequentialBase$readAvailable$2
            if (r0 == 0) goto L_0x0013
            r0 = r7
            io.ktor.utils.io.ByteChannelSequentialBase$readAvailable$2 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$readAvailable$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$readAvailable$2 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readAvailable$2
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            java.lang.Object r6 = r0.L$1
            oOOO0O0O.oO0O0ooO.HISPj7KHQ7 r6 = (oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7) r6
            java.lang.Object r0 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r0 = (io.ktor.utils.io.Wja3o2vx62) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0075
        L_0x002f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0037:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            java.lang.Throwable r7 = r5.HISPj7KHQ7()
            if (r7 != 0) goto L_0x00a3
            boolean r7 = r5.Oooo0O0()
            if (r7 == 0) goto L_0x0051
            int r7 = r5._availableForRead
            if (r7 != 0) goto L_0x0051
            java.lang.Integer r6 = new java.lang.Integer
            r7 = -1
            r6.<init>(r7)
            return r6
        L_0x0051:
            int r7 = r6.cWbN6pumKk()
            int r2 = r6.OooO0O0()
            int r7 = r7 - r2
            if (r7 != 0) goto L_0x0063
            java.lang.Integer r6 = new java.lang.Integer
            r7 = 0
            r6.<init>(r7)
            return r6
        L_0x0063:
            int r7 = r5._availableForRead
            if (r7 != 0) goto L_0x0074
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r7 = r5.OooOoo(r3, r0)
            if (r7 != r1) goto L_0x0074
            return r1
        L_0x0074:
            r0 = r5
        L_0x0075:
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r7 = r0.readable
            boolean r7 = r7.eyd3OXAZgV()
            if (r7 != 0) goto L_0x0080
            r0.Oooo0o()
        L_0x0080:
            int r7 = r6.cWbN6pumKk()
            int r1 = r6.OooO0O0()
            int r7 = r7 - r1
            long r1 = (long) r7
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r7 = r0.readable
            long r3 = r7.Oooo0o()
            long r1 = java.lang.Math.min(r1, r3)
            int r7 = (int) r1
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r1 = r0.readable
            oOOO0O0O.oO0oOO0O.C8258OooOO0.OooOoOO(r1, r6, r7)
            r0.OooOo(r7)
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r7)
            return r6
        L_0x00a3:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.Oooo0oO(oOOO0O0O.oO0O0ooO.HISPj7KHQ7, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OoooO0(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteChannelSequentialBase$readDoubleSlow$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            io.ktor.utils.io.ByteChannelSequentialBase$readDoubleSlow$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$readDoubleSlow$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$readDoubleSlow$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readDoubleSlow$1
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 8
            r4 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r4) goto L_0x002d
            java.lang.Object r0 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r0 = (io.ktor.utils.io.Wja3o2vx62) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0044
        L_0x002d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = r7.OooOoo(r3, r0)
            if (r8 != r1) goto L_0x0043
            return r1
        L_0x0043:
            r0 = r7
        L_0x0044:
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r8 = r0.readable
            java.lang.String r1 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r1)
            int r1 = r8.OooOoOO()
            int r2 = r8.Oooo00O()
            int r1 = r1 - r2
            r2 = 8
            if (r1 <= r2) goto L_0x006a
            int r1 = r8.Oooo00O()
            int r2 = r1 + 8
            r8.o000000(r2)
            java.nio.ByteBuffer r8 = r8.Oooo000()
            double r1 = r8.getDouble(r1)
            goto L_0x008a
        L_0x006a:
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r1 = r8.o00ooo(r2)
            if (r1 == 0) goto L_0x009b
            java.nio.ByteBuffer r4 = r1.SJowARcXwM()
            int r5 = r1.OyIbF7L6XB()
            int r6 = r1.OooO0O0()
            int r6 = r6 - r5
            if (r6 < r2) goto L_0x0093
            double r4 = r4.getDouble(r5)
            r1.eyd3OXAZgV(r2)
            oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.HISPj7KHQ7(r8, r1)
            r1 = r4
        L_0x008a:
            r0.OooOo(r3)
            java.lang.Double r8 = new java.lang.Double
            r8.<init>(r1)
            return r8
        L_0x0093:
            java.io.EOFException r8 = new java.io.EOFException
            java.lang.String r0 = "Not enough bytes to read a long floating point number of size 8."
            r8.<init>(r0)
            throw r8
        L_0x009b:
            oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOooO(r2)
            r8 = 0
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.OoooO0(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0041 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OoooO00(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof io.ktor.utils.io.ByteChannelSequentialBase$readByteSlow$1
            if (r0 == 0) goto L_0x0013
            r0 = r5
            io.ktor.utils.io.ByteChannelSequentialBase$readByteSlow$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$readByteSlow$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$readByteSlow$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readByteSlow$1
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r2 = (io.ktor.utils.io.Wja3o2vx62) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            goto L_0x0042
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            r2 = r4
        L_0x0037:
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r5 = r2.OooOoo(r3, r0)
            if (r5 != r1) goto L_0x0042
            return r1
        L_0x0042:
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r5 = r2.readable
            boolean r5 = r5.OooOOoo()
            r5 = r5 ^ r3
            if (r5 == 0) goto L_0x0059
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r5 = r2.readable
            byte r5 = r5.readByte()
            java.lang.Byte r5 = java.lang.Byte.valueOf(r5)
            r2.OooOo(r3)
            return r5
        L_0x0059:
            r5 = 0
            r2.OooOooO(r3, r5)
            goto L_0x0037
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.OoooO00(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OoooO0O(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteChannelSequentialBase$readFloatSlow$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            io.ktor.utils.io.ByteChannelSequentialBase$readFloatSlow$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$readFloatSlow$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$readFloatSlow$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readFloatSlow$1
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 4
            r4 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 != r4) goto L_0x002c
            java.lang.Object r0 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r0 = (io.ktor.utils.io.Wja3o2vx62) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0043
        L_0x002c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0034:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = r7.OooOoo(r3, r0)
            if (r8 != r1) goto L_0x0042
            return r1
        L_0x0042:
            r0 = r7
        L_0x0043:
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r8 = r0.readable
            java.lang.String r1 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r1)
            int r1 = r8.OooOoOO()
            int r2 = r8.Oooo00O()
            int r1 = r1 - r2
            r2 = 4
            if (r1 <= r2) goto L_0x0068
            int r1 = r8.Oooo00O()
            int r2 = r1 + 4
            r8.o000000(r2)
            java.nio.ByteBuffer r8 = r8.Oooo000()
            float r8 = r8.getFloat(r1)
            goto L_0x0088
        L_0x0068:
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r1 = r8.o00ooo(r2)
            if (r1 == 0) goto L_0x0099
            java.nio.ByteBuffer r4 = r1.SJowARcXwM()
            int r5 = r1.OyIbF7L6XB()
            int r6 = r1.OooO0O0()
            int r6 = r6 - r5
            if (r6 < r2) goto L_0x0091
            float r4 = r4.getFloat(r5)
            r1.eyd3OXAZgV(r2)
            oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r.HISPj7KHQ7(r8, r1)
            r8 = r4
        L_0x0088:
            r0.OooOo(r3)
            java.lang.Float r0 = new java.lang.Float
            r0.<init>(r8)
            return r0
        L_0x0091:
            java.io.EOFException r8 = new java.io.EOFException
            java.lang.String r0 = "Not enough bytes to read a floating point number of size 4."
            r8.<init>(r0)
            throw r8
        L_0x0099:
            oOOO0O0O.oOOoOoOO.C9591OooOO0o.OooOooO(r2)
            r8 = 0
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.OoooO0O(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OoooOO0(oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7 r8, int r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof io.ktor.utils.io.ByteChannelSequentialBase$readFullySuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            io.ktor.utils.io.ByteChannelSequentialBase$readFullySuspend$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$readFullySuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$readFullySuspend$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readFullySuspend$1
            r0.<init>(r7, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0041
            if (r2 == r4) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x009b
        L_0x002b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0033:
            int r9 = r0.I$0
            java.lang.Object r8 = r0.L$1
            oOOO0O0O.oO0O0ooO.HISPj7KHQ7 r8 = (oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7) r8
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r2 = (io.ktor.utils.io.Wja3o2vx62) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x0054
        L_0x0041:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.I$0 = r9
            r0.label = r4
            java.lang.Object r10 = r7.OooOoo(r9, r0)
            if (r10 != r1) goto L_0x0053
            return r1
        L_0x0053:
            r2 = r7
        L_0x0054:
            r10 = 0
            r0.L$0 = r10
            r0.L$1 = r10
            r0.label = r3
            r2.getClass()
            int r10 = r8.cWbN6pumKk()
            int r3 = r8.OooO0O0()
            int r10 = r10 - r3
            if (r9 > r10) goto L_0x00c8
            if (r9 < 0) goto L_0x00bc
            java.lang.Throwable r10 = r2.HISPj7KHQ7()
            if (r10 != 0) goto L_0x00b4
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r10 = r2.readable
            long r3 = r10.Oooo0o()
            long r5 = (long) r9
            int r10 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r10 < 0) goto L_0x0089
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r10 = r2.readable
            oOOO0O0O.oO0oOO0O.C8258OooOO0.OooOoOO(r10, r8, r9)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            r2.OooOo(r9)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            goto L_0x0098
        L_0x0089:
            boolean r10 = r2.Oooo0O0()
            if (r10 != 0) goto L_0x009e
            java.lang.Object r8 = r2.OoooOO0(r8, r9, r0)
            if (r8 != r1) goto L_0x0096
            goto L_0x0098
        L_0x0096:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
        L_0x0098:
            if (r8 != r1) goto L_0x009b
            return r1
        L_0x009b:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x009e:
            java.io.EOFException r8 = new java.io.EOFException
            java.lang.String r10 = "Channel is closed and not enough bytes available: required "
            java.lang.String r0 = " but "
            java.lang.StringBuilder r9 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0(r9, r10, r0)
            int r10 = r2._availableForRead
            java.lang.String r0 = " available"
            java.lang.String r9 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0o0(r9, r10, r0)
            r8.<init>(r9)
            throw r8
        L_0x00b4:
            java.lang.Throwable r8 = r2.HISPj7KHQ7()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r8)
            throw r8
        L_0x00bc:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "n shouldn't be negative"
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L_0x00c8:
            java.lang.String r8 = "Not enough space in the destination buffer to write "
            java.lang.String r10 = " bytes"
            java.lang.String r8 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r8, r9, r10)
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.OoooOO0(oOOO0O0O.oO0O0ooO.HISPj7KHQ7, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OoooOOO(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.ktor.utils.io.ByteChannelSequentialBase$readIntSlow$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.ByteChannelSequentialBase$readIntSlow$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$readIntSlow$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$readIntSlow$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readIntSlow$1
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 4
            r4 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 != r4) goto L_0x002c
            java.lang.Object r0 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r0 = (io.ktor.utils.io.Wja3o2vx62) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0043
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0034:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r5.OooOoo(r3, r0)
            if (r6 != r1) goto L_0x0042
            return r1
        L_0x0042:
            r0 = r5
        L_0x0043:
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r6 = r0.readable
            int r6 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.Oooooo0(r6)
            r0.OooOo(r3)
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.OoooOOO(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OoooOOo(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.ktor.utils.io.ByteChannelSequentialBase$readLongSlow$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.ByteChannelSequentialBase$readLongSlow$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$readLongSlow$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$readLongSlow$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readLongSlow$1
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 8
            r4 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r4) goto L_0x002d
            java.lang.Object r0 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r0 = (io.ktor.utils.io.Wja3o2vx62) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0044
        L_0x002d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r5.OooOoo(r3, r0)
            if (r6 != r1) goto L_0x0043
            return r1
        L_0x0043:
            r0 = r5
        L_0x0044:
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r6 = r0.readable
            long r1 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.Oooooo(r6)
            r0.OooOo(r3)
            java.lang.Long r6 = new java.lang.Long
            r6.<init>(r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.OoooOOo(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OoooOo0(oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r r10, int r11, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof io.ktor.utils.io.ByteChannelSequentialBase$readPacketSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r12
            io.ktor.utils.io.ByteChannelSequentialBase$readPacketSuspend$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$readPacketSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$readPacketSuspend$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readPacketSuspend$1
            r0.<init>(r9, r12)
        L_0x0018:
            java.lang.Object r12 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            int r10 = r0.I$0
            java.lang.Object r11 = r0.L$1
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r11 = (oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r) r11
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r2 = (io.ktor.utils.io.Wja3o2vx62) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            r8 = r11
            r11 = r10
            r10 = r8
            goto L_0x0040
        L_0x0034:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x003c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            r2 = r9
        L_0x0040:
            if (r11 <= 0) goto L_0x006b
            long r4 = (long) r11
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r12 = r2.readable
            long r6 = r12.Oooo0o()
            long r4 = java.lang.Math.min(r4, r6)
            int r12 = (int) r4
            int r11 = r11 - r12
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r4 = r2.readable
            r10.OoooOoO(r4, r12)
            r2.OooOo(r12)
            r2.OooOooO(r11, r10)
            if (r11 <= 0) goto L_0x0040
            r0.L$0 = r2
            r0.L$1 = r10
            r0.I$0 = r11
            r0.label = r3
            java.lang.Object r12 = r2.OooOoo(r3, r0)
            if (r12 != r1) goto L_0x0040
            return r1
        L_0x006b:
            r2.OooOooO(r11, r10)
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r10 = r10.o000000()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.OoooOo0(oOOO0O0O.oO0O0ooO.DxDJysLV5r, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OoooOoO(oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r r11, long r12, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof io.ktor.utils.io.ByteChannelSequentialBase$readRemainingSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            io.ktor.utils.io.ByteChannelSequentialBase$readRemainingSuspend$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$readRemainingSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$readRemainingSuspend$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readRemainingSuspend$1
            r0.<init>(r10, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            long r11 = r0.J$0
            java.lang.Object r13 = r0.L$1
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r13 = (oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r) r13
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r2 = (io.ktor.utils.io.Wja3o2vx62) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            r8 = r11
            r11 = r13
            r12 = r8
            goto L_0x0040
        L_0x0034:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x003c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            r2 = r10
        L_0x0040:
            int r14 = r11.OooOoOO()
            long r4 = (long) r14
            int r14 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r14 >= 0) goto L_0x008a
            int r14 = r11.OooOoOO()
            long r4 = (long) r14
            long r4 = r12 - r4
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r14 = r2.readable
            long r6 = r14.Oooo0o()
            long r4 = java.lang.Math.min(r4, r6)
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r14 = r2.readable
            r11.o00ooo(r14, r4)
            int r14 = (int) r4
            r2.OooOo(r14)
            java.lang.Throwable r14 = r2.HISPj7KHQ7()
            if (r14 != 0) goto L_0x0086
            boolean r14 = r2.OooOo0O()
            if (r14 != 0) goto L_0x008a
            int r14 = r11.OooOoOO()
            int r4 = (int) r12
            if (r14 != r4) goto L_0x0077
            goto L_0x008a
        L_0x0077:
            r0.L$0 = r2
            r0.L$1 = r11
            r0.J$0 = r12
            r0.label = r3
            java.lang.Object r14 = r2.OooOoo(r3, r0)
            if (r14 != r1) goto L_0x0040
            return r1
        L_0x0086:
            r11.close()
            throw r14
        L_0x008a:
            java.lang.Throwable r12 = r2.HISPj7KHQ7()
            if (r12 != 0) goto L_0x0095
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r11 = r11.o000000()
            return r11
        L_0x0095:
            r11.close()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.OoooOoO(oOOO0O0O.oO0O0ooO.DxDJysLV5r, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OoooOoo(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.ktor.utils.io.ByteChannelSequentialBase$readShortSlow$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            io.ktor.utils.io.ByteChannelSequentialBase$readShortSlow$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$readShortSlow$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$readShortSlow$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readShortSlow$1
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 != r4) goto L_0x002c
            java.lang.Object r0 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r0 = (io.ktor.utils.io.Wja3o2vx62) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0043
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0034:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r5.OooOoo(r3, r0)
            if (r6 != r1) goto L_0x0042
            return r1
        L_0x0042:
            r0 = r5
        L_0x0043:
            oOOO0O0O.oO0O0ooO.BsUTWEAMAI r6 = r0.readable
            short r6 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OoooooO(r6)
            r0.OooOo(r3)
            short r6 = (short) r6
            java.lang.Short r0 = new java.lang.Short
            r0.<init>(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.OoooOoo(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final C7750eyd3OXAZgV OooooO0(int i) {
        if (this.readable.OooOOoo()) {
            Oooo0o();
        }
        C7750eyd3OXAZgV o00ooo = this.readable.o00ooo(i);
        if (o00ooo == null) {
            int i2 = C7750eyd3OXAZgV.HISPj7KHQ7;
            this.lastReadView$delegate = C7750eyd3OXAZgV.Empty;
            this.lastReadAvailable$delegate = 0;
        } else {
            this.lastReadView$delegate = o00ooo;
            this.lastReadAvailable$delegate = o00ooo.OooO0O0() - o00ooo.OyIbF7L6XB();
        }
        return o00ooo;
    }

    public final long OooooOO(Wja3o2vx62 wja3o2vx62, long j) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "dst");
        long Oooo0o = this.readable.Oooo0o();
        if (Oooo0o > j) {
            return 0;
        }
        wja3o2vx62.writable.o000oOoO(this.readable);
        int i = (int) Oooo0o;
        wja3o2vx62.OooOoO0(i);
        OooOo(i);
        return Oooo0o;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x008b A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x008c A[PHI: r7 
      PHI: (r7v2 java.lang.Object) = (r7v7 java.lang.Object), (r7v1 java.lang.Object) binds: [B:26:0x0089, B:10:0x0026] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooooOo(oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof io.ktor.utils.io.ByteChannelSequentialBase$writeAvailableSuspend$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            io.ktor.utils.io.ByteChannelSequentialBase$writeAvailableSuspend$1 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$writeAvailableSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$writeAvailableSuspend$1 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$writeAvailableSuspend$1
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
            goto L_0x008c
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0032:
            java.lang.Object r6 = r0.L$1
            oOOO0O0O.oO0O0ooo.eyd3OXAZgV r6 = (oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV) r6
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r2 = (io.ktor.utils.io.Wja3o2vx62) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x004f
        L_0x003e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = r5.OooOoOO(r4, r0)
            if (r7 != r1) goto L_0x004e
            return r1
        L_0x004e:
            r2 = r5
        L_0x004f:
            r7 = 0
            r0.L$0 = r7
            r0.L$1 = r7
            r0.label = r3
            r2.getClass()
            int r7 = r6.OooO0O0()
            int r3 = r6.OyIbF7L6XB()
            int r7 = r7 - r3
            if (r7 != 0) goto L_0x006c
            java.lang.Integer r6 = new java.lang.Integer
            r7 = 0
            r6.<init>(r7)
        L_0x006a:
            r7 = r6
            goto L_0x0089
        L_0x006c:
            int r3 = r2.Oooo0()
            int r7 = java.lang.Math.min(r7, r3)
            if (r7 != 0) goto L_0x007b
            java.lang.Object r6 = r2.OooooOo(r6, r0)
            goto L_0x006a
        L_0x007b:
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r0 = r2.writable
            oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooooO(r0, r6, r7)
            r2.OooOoO0(r7)
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r7)
            goto L_0x006a
        L_0x0089:
            if (r7 != r1) goto L_0x008c
            return r1
        L_0x008c:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.OooooOo(oOOO0O0O.oO0O0ooo.eyd3OXAZgV, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x008a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x008b A[PHI: r9 
      PHI: (r9v2 java.lang.Object) = (r9v6 java.lang.Object), (r9v1 java.lang.Object) binds: [B:26:0x0088, B:10:0x0026] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Oooooo0(byte[] r6, int r7, int r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof io.ktor.utils.io.ByteChannelSequentialBase$writeAvailableSuspend$2
            if (r0 == 0) goto L_0x0013
            r0 = r9
            io.ktor.utils.io.ByteChannelSequentialBase$writeAvailableSuspend$2 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$writeAvailableSuspend$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$writeAvailableSuspend$2 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$writeAvailableSuspend$2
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
            goto L_0x008b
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
            io.ktor.utils.io.Wja3o2vx62 r2 = (io.ktor.utils.io.Wja3o2vx62) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0057
        L_0x0042:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.I$0 = r7
            r0.I$1 = r8
            r0.label = r4
            java.lang.Object r9 = r5.OooOoOO(r4, r0)
            if (r9 != r1) goto L_0x0056
            return r1
        L_0x0056:
            r2 = r5
        L_0x0057:
            r9 = 0
            r0.L$0 = r9
            r0.L$1 = r9
            r0.label = r3
            if (r8 != 0) goto L_0x006b
            r2.getClass()
            java.lang.Integer r6 = new java.lang.Integer
            r7 = 0
            r6.<init>(r7)
        L_0x0069:
            r9 = r6
            goto L_0x0088
        L_0x006b:
            int r9 = r2.Oooo0()
            int r9 = java.lang.Math.min(r8, r9)
            if (r9 != 0) goto L_0x007a
            java.lang.Object r6 = r2.Oooooo0(r6, r7, r8, r0)
            goto L_0x0069
        L_0x007a:
            oOOO0O0O.oO0O0ooO.DxDJysLV5r r8 = r2.writable
            oOOO0O0O.oO0oOoO0.C8368OooOo0o.Ooooooo(r8, r6, r7, r9)
            r2.OooOoO0(r9)
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r9)
            goto L_0x0069
        L_0x0088:
            if (r9 != r1) goto L_0x008b
            return r1
        L_0x008b:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.Oooooo0(byte[], int, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final Object OyIbF7L6XB(C9872eyd3OXAZgV eyd3oxazgv) {
        if (!this.readable.OoooO00(4)) {
            return OoooOOO(eyd3oxazgv);
        }
        int Oooooo0 = C8259OooOO0O.Oooooo0(this.readable);
        OooOo(4);
        return new Integer(Oooooo0);
    }

    public final Object R7N8DF4OVS(short s, ContinuationImpl continuationImpl) {
        return o00ooo(this, s, continuationImpl);
    }

    public final Object SJowARcXwM(int i, C9872eyd3OXAZgV eyd3oxazgv) {
        OooOooO(i, (C7738DxDJysLV5r) null);
        C7738DxDJysLV5r dxDJysLV5r = new C7738DxDJysLV5r();
        int min = (int) Math.min((long) i, this.readable.Oooo0o());
        int i2 = i - min;
        dxDJysLV5r.OoooOoO(this.readable, min);
        OooOo(min);
        OooOooO(i2, dxDJysLV5r);
        return i2 > 0 ? OoooOo0(dxDJysLV5r, i2, eyd3oxazgv) : dxDJysLV5r.o000000();
    }

    public final boolean Wja3o2vx62() {
        return Oooo0O0();
    }

    public final Object cWbN6pumKk(byte b2, ContinuationImpl continuationImpl) {
        return Oooooo(this, b2, continuationImpl);
    }

    public final C7750eyd3OXAZgV eyd3OXAZgV(int i) {
        Throwable HISPj7KHQ7 = HISPj7KHQ7();
        if (HISPj7KHQ7 == null) {
            OooOooo();
            return OooooO0(i);
        }
        throw HISPj7KHQ7;
    }

    public final void flush() {
        Oooo00o();
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o000oOoO(byte[] r8, int r9, int r10, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof io.ktor.utils.io.ByteChannelSequentialBase$readFullySuspend$2
            if (r0 == 0) goto L_0x0013
            r0 = r11
            io.ktor.utils.io.ByteChannelSequentialBase$readFullySuspend$2 r0 = (io.ktor.utils.io.ByteChannelSequentialBase$readFullySuspend$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.utils.io.ByteChannelSequentialBase$readFullySuspend$2 r0 = new io.ktor.utils.io.ByteChannelSequentialBase$readFullySuspend$2
            r0.<init>(r7, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0041
            if (r2 != r3) goto L_0x0039
            int r8 = r0.I$2
            int r9 = r0.I$1
            int r10 = r0.I$0
            java.lang.Object r2 = r0.L$1
            byte[] r2 = (byte[]) r2
            java.lang.Object r4 = r0.L$0
            io.ktor.utils.io.Wja3o2vx62 r4 = (io.ktor.utils.io.Wja3o2vx62) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            r6 = r0
            r0 = r9
            r9 = r2
        L_0x0037:
            r2 = r6
            goto L_0x006b
        L_0x0039:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0041:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            r11 = 0
            r4 = r7
            r6 = r9
            r9 = r8
            r8 = r11
            r11 = r10
            r10 = r6
        L_0x004b:
            if (r8 >= r11) goto L_0x0080
            int r2 = r10 + r8
            int r5 = r11 - r8
            r0.L$0 = r4
            r0.L$1 = r9
            r0.I$0 = r10
            r0.I$1 = r11
            r0.I$2 = r8
            r0.label = r3
            r4.getClass()
            java.lang.Object r2 = Oooo0oo(r4, r9, r2, r5, r0)
            if (r2 != r1) goto L_0x0067
            return r1
        L_0x0067:
            r6 = r0
            r0 = r11
            r11 = r2
            goto L_0x0037
        L_0x006b:
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r5 = -1
            if (r11 == r5) goto L_0x0078
            int r8 = r8 + r11
            r11 = r0
            r0 = r2
            goto L_0x004b
        L_0x0078:
            java.io.EOFException r8 = new java.io.EOFException
            java.lang.String r9 = "Unexpected end of stream"
            r8.<init>(r9)
            throw r8
        L_0x0080:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.Wja3o2vx62.o000oOoO(byte[], int, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
