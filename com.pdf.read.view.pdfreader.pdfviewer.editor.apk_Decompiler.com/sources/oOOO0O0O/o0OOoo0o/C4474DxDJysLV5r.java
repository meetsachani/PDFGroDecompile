package oOOO0O0O.o0OOoo0O;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.OooOO0.SJowARcXwM;
import oOOO0O0O.o0OOo0o0.C4302DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0OOoo0O.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4474DxDJysLV5r {
    private static final ArrayDeque<C4484eyd3OXAZgV> MESSAGE_PARAMS_INSTANCE_POOL = new ArrayDeque<>();
    private static final int MSG_OPEN_CV = 2;
    private static final int MSG_QUEUE_INPUT_BUFFER = 0;
    private static final int MSG_QUEUE_SECURE_INPUT_BUFFER = 1;
    private static final Object QUEUE_SECURE_LOCK = new Object();
    private final MediaCodec codec;
    private final R7N8DF4OVS conditionVariable;
    private Handler handler;
    private final HandlerThread handlerThread;
    private final AtomicReference<RuntimeException> pendingRuntimeException = new AtomicReference<>();
    private boolean started;

    public C4474DxDJysLV5r(MediaCodec mediaCodec, HandlerThread handlerThread2) {
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(0);
        this.codec = mediaCodec;
        this.handlerThread = handlerThread2;
        this.conditionVariable = r7n8df4ovs;
    }

    public static C4484eyd3OXAZgV DxDJysLV5r() {
        ArrayDeque<C4484eyd3OXAZgV> arrayDeque = MESSAGE_PARAMS_INSTANCE_POOL;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    C4484eyd3OXAZgV eyd3oxazgv = new C4484eyd3OXAZgV();
                    return eyd3oxazgv;
                }
                C4484eyd3OXAZgV removeFirst = arrayDeque.removeFirst();
                return removeFirst;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: oOOO0O0O.o0OOoo0O.eyd3OXAZgV} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x004f A[LOOP:1: B:26:0x004f->B:29:0x005a, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0075 A[LOOP:2: B:36:0x0075->B:39:0x0080, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x001b A[LOOP:0: B:7:0x001b->B:10:0x0026, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void HISPj7KHQ7(oOOO0O0O.o0OOoo0O.C4474DxDJysLV5r r9, android.os.Message r10) {
        /*
            r9.getClass()
            int r0 = r10.what
            r1 = 0
            if (r0 == 0) goto L_0x005e
            r2 = 1
            if (r0 == r2) goto L_0x002f
            r2 = 2
            if (r0 == r2) goto L_0x0029
            java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> r0 = r9.pendingRuntimeException
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            int r9 = r10.what
            java.lang.String r9 = java.lang.String.valueOf(r9)
            r2.<init>(r9)
        L_0x001b:
            boolean r9 = r0.compareAndSet(r1, r2)
            if (r9 == 0) goto L_0x0022
            goto L_0x0083
        L_0x0022:
            java.lang.Object r9 = r0.get()
            if (r9 == 0) goto L_0x001b
            goto L_0x0083
        L_0x0029:
            oOOO0O0O.o0Oo0Oo.R7N8DF4OVS r9 = r9.conditionVariable
            r9.BsUTWEAMAI()
            goto L_0x0083
        L_0x002f:
            java.lang.Object r10 = r10.obj
            r0 = r10
            oOOO0O0O.o0OOoo0O.eyd3OXAZgV r0 = (oOOO0O0O.o0OOoo0O.C4484eyd3OXAZgV) r0
            int r3 = r0.HISPj7KHQ7
            int r4 = r0.Wja3o2vx62
            android.media.MediaCodec$CryptoInfo r5 = r0.DxDJysLV5r
            long r6 = r0.BsUTWEAMAI
            int r8 = r0.R7N8DF4OVS
            java.lang.Object r10 = QUEUE_SECURE_LOCK     // Catch:{ RuntimeException -> 0x004b }
            monitor-enter(r10)     // Catch:{ RuntimeException -> 0x004b }
            android.media.MediaCodec r2 = r9.codec     // Catch:{ all -> 0x0048 }
            r2.queueSecureInputBuffer(r3, r4, r5, r6, r8)     // Catch:{ all -> 0x0048 }
            monitor-exit(r10)     // Catch:{ all -> 0x0048 }
            goto L_0x005c
        L_0x0048:
            r2 = move-exception
            monitor-exit(r10)     // Catch:{ all -> 0x0048 }
            throw r2     // Catch:{ RuntimeException -> 0x004b }
        L_0x004b:
            r10 = move-exception
            r2 = r10
            java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> r3 = r9.pendingRuntimeException
        L_0x004f:
            boolean r9 = r3.compareAndSet(r1, r2)
            if (r9 == 0) goto L_0x0056
            goto L_0x005c
        L_0x0056:
            java.lang.Object r9 = r3.get()
            if (r9 == 0) goto L_0x004f
        L_0x005c:
            r1 = r0
            goto L_0x0083
        L_0x005e:
            java.lang.Object r10 = r10.obj
            oOOO0O0O.o0OOoo0O.eyd3OXAZgV r10 = (oOOO0O0O.o0OOoo0O.C4484eyd3OXAZgV) r10
            int r3 = r10.HISPj7KHQ7
            int r4 = r10.Wja3o2vx62
            int r5 = r10.eyd3OXAZgV
            long r6 = r10.BsUTWEAMAI
            int r8 = r10.R7N8DF4OVS
            android.media.MediaCodec r2 = r9.codec     // Catch:{ RuntimeException -> 0x0072 }
            r2.queueInputBuffer(r3, r4, r5, r6, r8)     // Catch:{ RuntimeException -> 0x0072 }
            goto L_0x0082
        L_0x0072:
            r0 = move-exception
            java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> r9 = r9.pendingRuntimeException
        L_0x0075:
            boolean r2 = r9.compareAndSet(r1, r0)
            if (r2 == 0) goto L_0x007c
            goto L_0x0082
        L_0x007c:
            java.lang.Object r2 = r9.get()
            if (r2 == 0) goto L_0x0075
        L_0x0082:
            r1 = r10
        L_0x0083:
            if (r1 == 0) goto L_0x0090
            java.util.ArrayDeque<oOOO0O0O.o0OOoo0O.eyd3OXAZgV> r9 = MESSAGE_PARAMS_INSTANCE_POOL
            monitor-enter(r9)
            r9.add(r1)     // Catch:{ all -> 0x008d }
            monitor-exit(r9)     // Catch:{ all -> 0x008d }
            goto L_0x0090
        L_0x008d:
            r10 = move-exception
            monitor-exit(r9)     // Catch:{ all -> 0x008d }
            throw r10
        L_0x0090:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoo0O.C4474DxDJysLV5r.HISPj7KHQ7(oOOO0O0O.o0OOoo0O.DxDJysLV5r, android.os.Message):void");
    }

    public final void BsUTWEAMAI(int i, int i2, int i3, long j) {
        RuntimeException andSet = this.pendingRuntimeException.getAndSet((Object) null);
        if (andSet == null) {
            C4484eyd3OXAZgV DxDJysLV5r = DxDJysLV5r();
            DxDJysLV5r.HISPj7KHQ7 = i;
            DxDJysLV5r.Wja3o2vx62 = 0;
            DxDJysLV5r.eyd3OXAZgV = i2;
            DxDJysLV5r.BsUTWEAMAI = j;
            DxDJysLV5r.R7N8DF4OVS = i3;
            Handler handler2 = this.handler;
            int i4 = C4650Oooo0o0.HISPj7KHQ7;
            handler2.obtainMessage(0, DxDJysLV5r).sendToTarget();
            return;
        }
        throw andSet;
    }

    public final void R7N8DF4OVS(int i, C4302DxDJysLV5r dxDJysLV5r, long j) {
        RuntimeException andSet = this.pendingRuntimeException.getAndSet((Object) null);
        if (andSet == null) {
            C4484eyd3OXAZgV DxDJysLV5r = DxDJysLV5r();
            DxDJysLV5r.HISPj7KHQ7 = i;
            DxDJysLV5r.Wja3o2vx62 = 0;
            DxDJysLV5r.eyd3OXAZgV = 0;
            DxDJysLV5r.BsUTWEAMAI = j;
            DxDJysLV5r.R7N8DF4OVS = 0;
            int i2 = dxDJysLV5r.R7N8DF4OVS;
            MediaCodec.CryptoInfo cryptoInfo = DxDJysLV5r.DxDJysLV5r;
            cryptoInfo.numSubSamples = i2;
            int[] iArr = dxDJysLV5r.DxDJysLV5r;
            int[] iArr2 = cryptoInfo.numBytesOfClearData;
            if (iArr != null) {
                if (iArr2 == null || iArr2.length < iArr.length) {
                    iArr2 = Arrays.copyOf(iArr, iArr.length);
                } else {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                }
            }
            cryptoInfo.numBytesOfClearData = iArr2;
            int[] iArr3 = dxDJysLV5r.BsUTWEAMAI;
            int[] iArr4 = cryptoInfo.numBytesOfEncryptedData;
            if (iArr3 != null) {
                if (iArr4 == null || iArr4.length < iArr3.length) {
                    iArr4 = Arrays.copyOf(iArr3, iArr3.length);
                } else {
                    System.arraycopy(iArr3, 0, iArr4, 0, iArr3.length);
                }
            }
            cryptoInfo.numBytesOfEncryptedData = iArr4;
            byte[] bArr = dxDJysLV5r.Wja3o2vx62;
            byte[] bArr2 = cryptoInfo.key;
            if (bArr != null) {
                if (bArr2 == null || bArr2.length < bArr.length) {
                    bArr2 = Arrays.copyOf(bArr, bArr.length);
                } else {
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                }
            }
            bArr2.getClass();
            cryptoInfo.key = bArr2;
            byte[] bArr3 = dxDJysLV5r.HISPj7KHQ7;
            byte[] bArr4 = cryptoInfo.iv;
            if (bArr3 != null) {
                if (bArr4 == null || bArr4.length < bArr3.length) {
                    bArr4 = Arrays.copyOf(bArr3, bArr3.length);
                } else {
                    System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                }
            }
            bArr4.getClass();
            cryptoInfo.iv = bArr4;
            cryptoInfo.mode = dxDJysLV5r.eyd3OXAZgV;
            if (C4650Oooo0o0.HISPj7KHQ7 >= 24) {
                cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(dxDJysLV5r.cWbN6pumKk, dxDJysLV5r.SJowARcXwM));
            }
            this.handler.obtainMessage(1, DxDJysLV5r).sendToTarget();
            return;
        }
        throw andSet;
    }

    public final void SJowARcXwM() {
        if (!this.started) {
            this.handlerThread.start();
            this.handler = new SJowARcXwM(this, this.handlerThread.getLooper(), 5);
            this.started = true;
        }
    }

    public final void Wja3o2vx62() {
        this.conditionVariable.eyd3OXAZgV();
        Handler handler2 = this.handler;
        handler2.getClass();
        handler2.obtainMessage(2).sendToTarget();
        this.conditionVariable.HISPj7KHQ7();
    }

    public final void cWbN6pumKk() {
        if (this.started) {
            eyd3OXAZgV();
            this.handlerThread.quit();
        }
        this.started = false;
    }

    public final void eyd3OXAZgV() {
        if (this.started) {
            try {
                Handler handler2 = this.handler;
                handler2.getClass();
                handler2.removeCallbacksAndMessages((Object) null);
                Wja3o2vx62();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }
}
