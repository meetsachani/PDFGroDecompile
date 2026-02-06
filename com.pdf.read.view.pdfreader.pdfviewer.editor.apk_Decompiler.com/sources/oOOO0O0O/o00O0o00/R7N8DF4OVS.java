package oOOO0O0O.o00O0O00;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.OooOO0.SJowARcXwM;
import oOOO0O0O.o00O00O.BsUTWEAMAI;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00Oo.C1926DxDJysLV5r;

public final class R7N8DF4OVS implements C2067OooO0o0 {
    private static final ArrayDeque<BsUTWEAMAI> MESSAGE_PARAMS_INSTANCE_POOL = new ArrayDeque<>();
    private static final int MSG_OPEN_CV = 3;
    private static final int MSG_QUEUE_INPUT_BUFFER = 1;
    private static final int MSG_QUEUE_SECURE_INPUT_BUFFER = 2;
    private static final int MSG_SET_PARAMETERS = 4;
    private static final Object QUEUE_SECURE_LOCK = new Object();
    private final MediaCodec codec;
    private final BsUTWEAMAI conditionVariable;
    private Handler handler;
    private final HandlerThread handlerThread;
    private final AtomicReference<RuntimeException> pendingRuntimeException = new AtomicReference<>();
    private boolean started;

    public R7N8DF4OVS(MediaCodec mediaCodec, HandlerThread handlerThread2) {
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(0);
        this.codec = mediaCodec;
        this.handlerThread = handlerThread2;
        this.conditionVariable = bsUTWEAMAI;
    }

    public static BsUTWEAMAI BsUTWEAMAI() {
        ArrayDeque<BsUTWEAMAI> arrayDeque = MESSAGE_PARAMS_INSTANCE_POOL;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI();
                    return bsUTWEAMAI;
                }
                BsUTWEAMAI removeFirst = arrayDeque.removeFirst();
                return removeFirst;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: oOOO0O0O.o00O0O00.BsUTWEAMAI} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x003d A[LOOP:1: B:18:0x003d->B:21:0x0048, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0071 A[LOOP:2: B:37:0x0071->B:40:0x007c, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0097 A[LOOP:3: B:47:0x0097->B:50:0x00a2, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x001f A[LOOP:0: B:9:0x001f->B:12:0x002b, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void DxDJysLV5r(oOOO0O0O.o00O0O00.R7N8DF4OVS r10, android.os.Message r11) {
        /*
            r10.getClass()
            int r0 = r11.what
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L_0x0080
            r1 = 2
            if (r0 == r1) goto L_0x0051
            r1 = 3
            if (r0 == r1) goto L_0x004b
            r1 = 4
            if (r0 == r1) goto L_0x002f
            java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> r0 = r10.pendingRuntimeException
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            int r10 = r11.what
            java.lang.String r10 = java.lang.String.valueOf(r10)
            r1.<init>(r10)
        L_0x001f:
            boolean r10 = r0.compareAndSet(r2, r1)
            if (r10 == 0) goto L_0x0027
            goto L_0x00a5
        L_0x0027:
            java.lang.Object r10 = r0.get()
            if (r10 == 0) goto L_0x001f
            goto L_0x00a5
        L_0x002f:
            java.lang.Object r11 = r11.obj
            android.os.Bundle r11 = (android.os.Bundle) r11
            android.media.MediaCodec r0 = r10.codec     // Catch:{ RuntimeException -> 0x003a }
            r0.setParameters(r11)     // Catch:{ RuntimeException -> 0x003a }
            goto L_0x00a5
        L_0x003a:
            r11 = move-exception
            java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> r0 = r10.pendingRuntimeException
        L_0x003d:
            boolean r10 = r0.compareAndSet(r2, r11)
            if (r10 == 0) goto L_0x0044
            goto L_0x00a5
        L_0x0044:
            java.lang.Object r10 = r0.get()
            if (r10 == 0) goto L_0x003d
            goto L_0x00a5
        L_0x004b:
            oOOO0O0O.o00O00O.BsUTWEAMAI r10 = r10.conditionVariable
            r10.BsUTWEAMAI()
            goto L_0x00a5
        L_0x0051:
            java.lang.Object r11 = r11.obj
            r0 = r11
            oOOO0O0O.o00O0O00.BsUTWEAMAI r0 = (oOOO0O0O.o00O0O00.BsUTWEAMAI) r0
            int r4 = r0.HISPj7KHQ7
            int r5 = r0.Wja3o2vx62
            android.media.MediaCodec$CryptoInfo r6 = r0.DxDJysLV5r
            long r7 = r0.BsUTWEAMAI
            int r9 = r0.R7N8DF4OVS
            java.lang.Object r11 = QUEUE_SECURE_LOCK     // Catch:{ RuntimeException -> 0x006d }
            monitor-enter(r11)     // Catch:{ RuntimeException -> 0x006d }
            android.media.MediaCodec r3 = r10.codec     // Catch:{ all -> 0x006a }
            r3.queueSecureInputBuffer(r4, r5, r6, r7, r9)     // Catch:{ all -> 0x006a }
            monitor-exit(r11)     // Catch:{ all -> 0x006a }
            goto L_0x007e
        L_0x006a:
            r1 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x006a }
            throw r1     // Catch:{ RuntimeException -> 0x006d }
        L_0x006d:
            r11 = move-exception
            r1 = r11
            java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> r3 = r10.pendingRuntimeException
        L_0x0071:
            boolean r10 = r3.compareAndSet(r2, r1)
            if (r10 == 0) goto L_0x0078
            goto L_0x007e
        L_0x0078:
            java.lang.Object r10 = r3.get()
            if (r10 == 0) goto L_0x0071
        L_0x007e:
            r2 = r0
            goto L_0x00a5
        L_0x0080:
            java.lang.Object r11 = r11.obj
            oOOO0O0O.o00O0O00.BsUTWEAMAI r11 = (oOOO0O0O.o00O0O00.BsUTWEAMAI) r11
            int r4 = r11.HISPj7KHQ7
            int r5 = r11.Wja3o2vx62
            int r6 = r11.eyd3OXAZgV
            long r7 = r11.BsUTWEAMAI
            int r9 = r11.R7N8DF4OVS
            android.media.MediaCodec r3 = r10.codec     // Catch:{ RuntimeException -> 0x0094 }
            r3.queueInputBuffer(r4, r5, r6, r7, r9)     // Catch:{ RuntimeException -> 0x0094 }
            goto L_0x00a4
        L_0x0094:
            r0 = move-exception
            java.util.concurrent.atomic.AtomicReference<java.lang.RuntimeException> r10 = r10.pendingRuntimeException
        L_0x0097:
            boolean r1 = r10.compareAndSet(r2, r0)
            if (r1 == 0) goto L_0x009e
            goto L_0x00a4
        L_0x009e:
            java.lang.Object r1 = r10.get()
            if (r1 == 0) goto L_0x0097
        L_0x00a4:
            r2 = r11
        L_0x00a5:
            if (r2 == 0) goto L_0x00b2
            java.util.ArrayDeque<oOOO0O0O.o00O0O00.BsUTWEAMAI> r10 = MESSAGE_PARAMS_INSTANCE_POOL
            monitor-enter(r10)
            r10.add(r2)     // Catch:{ all -> 0x00af }
            monitor-exit(r10)     // Catch:{ all -> 0x00af }
            goto L_0x00b2
        L_0x00af:
            r11 = move-exception
            monitor-exit(r10)     // Catch:{ all -> 0x00af }
            throw r11
        L_0x00b2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0O00.R7N8DF4OVS.DxDJysLV5r(oOOO0O0O.o00O0O00.R7N8DF4OVS, android.os.Message):void");
    }

    public final void HISPj7KHQ7(Bundle bundle) {
        eyd3OXAZgV();
        Handler handler2 = this.handler;
        int i = C1919OooOo0o.HISPj7KHQ7;
        handler2.obtainMessage(4, bundle).sendToTarget();
    }

    public final void R7N8DF4OVS(int i, C1926DxDJysLV5r dxDJysLV5r, long j, int i2) {
        eyd3OXAZgV();
        BsUTWEAMAI BsUTWEAMAI = BsUTWEAMAI();
        BsUTWEAMAI.HISPj7KHQ7 = i;
        BsUTWEAMAI.Wja3o2vx62 = 0;
        BsUTWEAMAI.eyd3OXAZgV = 0;
        BsUTWEAMAI.BsUTWEAMAI = j;
        BsUTWEAMAI.R7N8DF4OVS = i2;
        int i3 = dxDJysLV5r.R7N8DF4OVS;
        MediaCodec.CryptoInfo cryptoInfo = BsUTWEAMAI.DxDJysLV5r;
        cryptoInfo.numSubSamples = i3;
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
        if (C1919OooOo0o.HISPj7KHQ7 >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(dxDJysLV5r.cWbN6pumKk, dxDJysLV5r.SJowARcXwM));
        }
        this.handler.obtainMessage(2, BsUTWEAMAI).sendToTarget();
    }

    public final void Wja3o2vx62(int i, int i2, int i3, long j) {
        eyd3OXAZgV();
        BsUTWEAMAI BsUTWEAMAI = BsUTWEAMAI();
        BsUTWEAMAI.HISPj7KHQ7 = i;
        BsUTWEAMAI.Wja3o2vx62 = 0;
        BsUTWEAMAI.eyd3OXAZgV = i2;
        BsUTWEAMAI.BsUTWEAMAI = j;
        BsUTWEAMAI.R7N8DF4OVS = i3;
        Handler handler2 = this.handler;
        int i4 = C1919OooOo0o.HISPj7KHQ7;
        handler2.obtainMessage(1, BsUTWEAMAI).sendToTarget();
    }

    public final void eyd3OXAZgV() {
        RuntimeException andSet = this.pendingRuntimeException.getAndSet((Object) null);
        if (andSet != null) {
            throw andSet;
        }
    }

    public final void flush() {
        if (this.started) {
            try {
                Handler handler2 = this.handler;
                handler2.getClass();
                handler2.removeCallbacksAndMessages((Object) null);
                this.conditionVariable.eyd3OXAZgV();
                Handler handler3 = this.handler;
                handler3.getClass();
                handler3.obtainMessage(3).sendToTarget();
                this.conditionVariable.HISPj7KHQ7();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    public final void shutdown() {
        if (this.started) {
            flush();
            this.handlerThread.quit();
        }
        this.started = false;
    }

    public final void start() {
        if (!this.started) {
            this.handlerThread.start();
            this.handler = new SJowARcXwM(this, this.handlerThread.getLooper(), 1);
            this.started = true;
        }
    }
}
