package oOOO0O0O.o00O0O00;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.appevents.DxDJysLV5r;
import java.util.ArrayDeque;
import oOOO0O0O.OoooOo0.C0768BsUTWEAMAI;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00o0.C1976OooOoo0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class cWbN6pumKk extends MediaCodec.Callback {
    private final C0768BsUTWEAMAI availableInputBuffers;
    private final C0768BsUTWEAMAI availableOutputBuffers;
    private final ArrayDeque<MediaCodec.BufferInfo> bufferInfos;
    private final HandlerThread callbackThread;
    private MediaFormat currentFormat;
    private final ArrayDeque<MediaFormat> formats;
    private Handler handler;
    private IllegalStateException internalException;
    private final Object lock = new Object();
    private MediaCodec.CryptoException mediaCodecCryptoException;
    private MediaCodec.CodecException mediaCodecException;
    private OooO0OO onBufferAvailableListener;
    private long pendingFlushCount;
    private MediaFormat pendingOutputFormat;
    private boolean shutDown;

    public cWbN6pumKk(HandlerThread handlerThread) {
        this.callbackThread = handlerThread;
        this.availableInputBuffers = new C0768BsUTWEAMAI();
        this.availableOutputBuffers = new C0768BsUTWEAMAI();
        this.bufferInfos = new ArrayDeque<>();
        this.formats = new ArrayDeque<>();
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void HISPj7KHQ7(oOOO0O0O.o00O0O00.cWbN6pumKk r5) {
        /*
            java.lang.Object r0 = r5.lock
            monitor-enter(r0)
            boolean r1 = r5.shutDown     // Catch:{ all -> 0x0009 }
            if (r1 == 0) goto L_0x000b
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            goto L_0x0030
        L_0x0009:
            r5 = move-exception
            goto L_0x0031
        L_0x000b:
            long r1 = r5.pendingFlushCount     // Catch:{ all -> 0x0009 }
            r3 = 1
            long r1 = r1 - r3
            r5.pendingFlushCount = r1     // Catch:{ all -> 0x0009 }
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x001a
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            goto L_0x0030
        L_0x001a:
            if (r1 >= 0) goto L_0x002c
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0009 }
            r1.<init>()     // Catch:{ all -> 0x0009 }
            java.lang.Object r2 = r5.lock     // Catch:{ all -> 0x0009 }
            monitor-enter(r2)     // Catch:{ all -> 0x0009 }
            r5.internalException = r1     // Catch:{ all -> 0x0029 }
            monitor-exit(r2)     // Catch:{ all -> 0x0029 }
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            goto L_0x0030
        L_0x0029:
            r5 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0029 }
            throw r5     // Catch:{ all -> 0x0009 }
        L_0x002c:
            r5.BsUTWEAMAI()     // Catch:{ all -> 0x0009 }
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
        L_0x0030:
            return
        L_0x0031:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0O00.cWbN6pumKk.HISPj7KHQ7(oOOO0O0O.o00O0O00.cWbN6pumKk):void");
    }

    public final void BsUTWEAMAI() {
        if (!this.formats.isEmpty()) {
            this.pendingOutputFormat = this.formats.getLast();
        }
        this.availableInputBuffers.Wja3o2vx62();
        this.availableOutputBuffers.Wja3o2vx62();
        this.bufferInfos.clear();
        this.formats.clear();
    }

    public final void DxDJysLV5r() {
        synchronized (this.lock) {
            this.pendingFlushCount++;
            Handler handler2 = this.handler;
            int i = C1919OooOo0o.HISPj7KHQ7;
            handler2.post(new DxDJysLV5r(this, 24));
        }
    }

    public final void OyIbF7L6XB() {
        synchronized (this.lock) {
            this.shutDown = true;
            this.callbackThread.quit();
            BsUTWEAMAI();
        }
    }

    public final MediaFormat R7N8DF4OVS() {
        MediaFormat mediaFormat;
        synchronized (this.lock) {
            try {
                mediaFormat = this.currentFormat;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    public final void SJowARcXwM(OooO0OO oooO0OO) {
        synchronized (this.lock) {
            this.onBufferAvailableListener = oooO0OO;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0037, code lost:
        return r2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0023 A[Catch:{ all -> 0x0025 }, DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0027 A[Catch:{ all -> 0x0025 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int Wja3o2vx62() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.lock
            monitor-enter(r0)
            java.lang.IllegalStateException r1 = r5.internalException     // Catch:{ all -> 0x0025 }
            r2 = 0
            if (r1 != 0) goto L_0x003e
            android.media.MediaCodec$CodecException r1 = r5.mediaCodecException     // Catch:{ all -> 0x0025 }
            if (r1 != 0) goto L_0x003b
            android.media.MediaCodec$CryptoException r1 = r5.mediaCodecCryptoException     // Catch:{ all -> 0x0025 }
            if (r1 != 0) goto L_0x0038
            long r1 = r5.pendingFlushCount     // Catch:{ all -> 0x0025 }
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L_0x001f
            boolean r1 = r5.shutDown     // Catch:{ all -> 0x0025 }
            if (r1 == 0) goto L_0x001d
            goto L_0x001f
        L_0x001d:
            r1 = 0
            goto L_0x0020
        L_0x001f:
            r1 = 1
        L_0x0020:
            r2 = -1
            if (r1 == 0) goto L_0x0027
            monitor-exit(r0)     // Catch:{ all -> 0x0025 }
            return r2
        L_0x0025:
            r1 = move-exception
            goto L_0x0041
        L_0x0027:
            oOOO0O0O.OoooOo0.BsUTWEAMAI r1 = r5.availableInputBuffers     // Catch:{ all -> 0x0025 }
            boolean r1 = r1.eyd3OXAZgV()     // Catch:{ all -> 0x0025 }
            if (r1 == 0) goto L_0x0030
            goto L_0x0036
        L_0x0030:
            oOOO0O0O.OoooOo0.BsUTWEAMAI r1 = r5.availableInputBuffers     // Catch:{ all -> 0x0025 }
            int r2 = r1.DxDJysLV5r()     // Catch:{ all -> 0x0025 }
        L_0x0036:
            monitor-exit(r0)     // Catch:{ all -> 0x0025 }
            return r2
        L_0x0038:
            r5.mediaCodecCryptoException = r2     // Catch:{ all -> 0x0025 }
            throw r1     // Catch:{ all -> 0x0025 }
        L_0x003b:
            r5.mediaCodecException = r2     // Catch:{ all -> 0x0025 }
            throw r1     // Catch:{ all -> 0x0025 }
        L_0x003e:
            r5.internalException = r2     // Catch:{ all -> 0x0025 }
            throw r1     // Catch:{ all -> 0x0025 }
        L_0x0041:
            monitor-exit(r0)     // Catch:{ all -> 0x0025 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0O00.cWbN6pumKk.Wja3o2vx62():int");
    }

    public final void cWbN6pumKk(MediaCodec mediaCodec) {
        C8253OooO0Oo.OooOOO0(this.handler == null);
        this.callbackThread.start();
        Handler handler2 = new Handler(this.callbackThread.getLooper());
        mediaCodec.setCallback(this, handler2);
        this.handler = handler2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0061, code lost:
        return r1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0023 A[Catch:{ all -> 0x0025 }, DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0027 A[Catch:{ all -> 0x0025 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int eyd3OXAZgV(android.media.MediaCodec.BufferInfo r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.lock
            monitor-enter(r0)
            java.lang.IllegalStateException r1 = r9.internalException     // Catch:{ all -> 0x0025 }
            r2 = 0
            if (r1 != 0) goto L_0x0068
            android.media.MediaCodec$CodecException r1 = r9.mediaCodecException     // Catch:{ all -> 0x0025 }
            if (r1 != 0) goto L_0x0065
            android.media.MediaCodec$CryptoException r1 = r9.mediaCodecCryptoException     // Catch:{ all -> 0x0025 }
            if (r1 != 0) goto L_0x0062
            long r1 = r9.pendingFlushCount     // Catch:{ all -> 0x0025 }
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L_0x001f
            boolean r1 = r9.shutDown     // Catch:{ all -> 0x0025 }
            if (r1 == 0) goto L_0x001d
            goto L_0x001f
        L_0x001d:
            r1 = 0
            goto L_0x0020
        L_0x001f:
            r1 = 1
        L_0x0020:
            r2 = -1
            if (r1 == 0) goto L_0x0027
            monitor-exit(r0)     // Catch:{ all -> 0x0025 }
            return r2
        L_0x0025:
            r10 = move-exception
            goto L_0x006b
        L_0x0027:
            oOOO0O0O.OoooOo0.BsUTWEAMAI r1 = r9.availableOutputBuffers     // Catch:{ all -> 0x0025 }
            boolean r1 = r1.eyd3OXAZgV()     // Catch:{ all -> 0x0025 }
            if (r1 == 0) goto L_0x0031
            monitor-exit(r0)     // Catch:{ all -> 0x0025 }
            return r2
        L_0x0031:
            oOOO0O0O.OoooOo0.BsUTWEAMAI r1 = r9.availableOutputBuffers     // Catch:{ all -> 0x0025 }
            int r1 = r1.DxDJysLV5r()     // Catch:{ all -> 0x0025 }
            if (r1 < 0) goto L_0x0053
            android.media.MediaFormat r2 = r9.currentFormat     // Catch:{ all -> 0x0025 }
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r2)     // Catch:{ all -> 0x0025 }
            java.util.ArrayDeque<android.media.MediaCodec$BufferInfo> r2 = r9.bufferInfos     // Catch:{ all -> 0x0025 }
            java.lang.Object r2 = r2.remove()     // Catch:{ all -> 0x0025 }
            android.media.MediaCodec$BufferInfo r2 = (android.media.MediaCodec.BufferInfo) r2     // Catch:{ all -> 0x0025 }
            int r4 = r2.offset     // Catch:{ all -> 0x0025 }
            int r5 = r2.size     // Catch:{ all -> 0x0025 }
            long r6 = r2.presentationTimeUs     // Catch:{ all -> 0x0025 }
            int r8 = r2.flags     // Catch:{ all -> 0x0025 }
            r3 = r10
            r3.set(r4, r5, r6, r8)     // Catch:{ all -> 0x0025 }
            goto L_0x0060
        L_0x0053:
            r10 = -2
            if (r1 != r10) goto L_0x0060
            java.util.ArrayDeque<android.media.MediaFormat> r10 = r9.formats     // Catch:{ all -> 0x0025 }
            java.lang.Object r10 = r10.remove()     // Catch:{ all -> 0x0025 }
            android.media.MediaFormat r10 = (android.media.MediaFormat) r10     // Catch:{ all -> 0x0025 }
            r9.currentFormat = r10     // Catch:{ all -> 0x0025 }
        L_0x0060:
            monitor-exit(r0)     // Catch:{ all -> 0x0025 }
            return r1
        L_0x0062:
            r9.mediaCodecCryptoException = r2     // Catch:{ all -> 0x0025 }
            throw r1     // Catch:{ all -> 0x0025 }
        L_0x0065:
            r9.mediaCodecException = r2     // Catch:{ all -> 0x0025 }
            throw r1     // Catch:{ all -> 0x0025 }
        L_0x0068:
            r9.internalException = r2     // Catch:{ all -> 0x0025 }
            throw r1     // Catch:{ all -> 0x0025 }
        L_0x006b:
            monitor-exit(r0)     // Catch:{ all -> 0x0025 }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0O00.cWbN6pumKk.eyd3OXAZgV(android.media.MediaCodec$BufferInfo):int");
    }

    public final void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.lock) {
            this.mediaCodecCryptoException = cryptoException;
        }
    }

    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.lock) {
            this.mediaCodecException = codecException;
        }
    }

    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        synchronized (this.lock) {
            this.availableInputBuffers.HISPj7KHQ7(i);
            OooO0OO oooO0OO = this.onBufferAvailableListener;
            if (oooO0OO != null) {
                OooOOO oooOOO = ((C2070OooOO0o) oooO0OO).HISPj7KHQ7;
                if (oooOOO.wakeupListener != null) {
                    ((C1976OooOoo0) oooOOO.wakeupListener).HISPj7KHQ7();
                }
            }
        }
    }

    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.lock) {
            try {
                MediaFormat mediaFormat = this.pendingOutputFormat;
                if (mediaFormat != null) {
                    this.availableOutputBuffers.HISPj7KHQ7(-2);
                    this.formats.add(mediaFormat);
                    this.pendingOutputFormat = null;
                }
                this.availableOutputBuffers.HISPj7KHQ7(i);
                this.bufferInfos.add(bufferInfo);
                OooO0OO oooO0OO = this.onBufferAvailableListener;
                if (oooO0OO != null) {
                    OooOOO oooOOO = ((C2070OooOO0o) oooO0OO).HISPj7KHQ7;
                    if (oooOOO.wakeupListener != null) {
                        ((C1976OooOoo0) oooOOO.wakeupListener).HISPj7KHQ7();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.lock) {
            this.availableOutputBuffers.HISPj7KHQ7(-2);
            this.formats.add(mediaFormat);
            this.pendingOutputFormat = null;
        }
    }
}
