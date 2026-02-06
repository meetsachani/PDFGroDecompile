package oOOO0O0O.o0OOoo0O;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoo0O.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4473BsUTWEAMAI extends MediaCodec.Callback {
    private final OyIbF7L6XB availableInputBuffers;
    private final OyIbF7L6XB availableOutputBuffers;
    private final ArrayDeque<MediaCodec.BufferInfo> bufferInfos;
    private final HandlerThread callbackThread;
    @Nullable
    private MediaFormat currentFormat;
    private final ArrayDeque<MediaFormat> formats;
    private Handler handler;
    @Nullable
    private IllegalStateException internalException;
    private final Object lock = new Object();
    @Nullable
    private MediaCodec.CodecException mediaCodecException;
    private long pendingFlushCount;
    @Nullable
    private MediaFormat pendingOutputFormat;
    private boolean shutDown;

    public C4473BsUTWEAMAI(HandlerThread handlerThread) {
        this.callbackThread = handlerThread;
        this.availableInputBuffers = new OyIbF7L6XB();
        this.availableOutputBuffers = new OyIbF7L6XB();
        this.bufferInfos = new ArrayDeque<>();
        this.formats = new ArrayDeque<>();
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void HISPj7KHQ7(oOOO0O0O.o0OOoo0O.C4473BsUTWEAMAI r5) {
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
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoo0O.C4473BsUTWEAMAI.HISPj7KHQ7(oOOO0O0O.o0OOoo0O.BsUTWEAMAI):void");
    }

    public final void BsUTWEAMAI() {
        if (!this.formats.isEmpty()) {
            this.pendingOutputFormat = this.formats.getLast();
        }
        this.availableInputBuffers.Wja3o2vx62();
        this.availableOutputBuffers.Wja3o2vx62();
        this.bufferInfos.clear();
        this.formats.clear();
        this.mediaCodecException = null;
    }

    public final void DxDJysLV5r() {
        synchronized (this.lock) {
            this.pendingFlushCount++;
            Handler handler2 = this.handler;
            int i = C4650Oooo0o0.HISPj7KHQ7;
            handler2.post(new C4299cWbN6pumKk(this, 2));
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

    public final void SJowARcXwM() {
        synchronized (this.lock) {
            this.shutDown = true;
            this.callbackThread.quit();
            BsUTWEAMAI();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0033, code lost:
        return r2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0016 A[Catch:{ all -> 0x0018 }, DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x001a A[Catch:{ all -> 0x0018 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int Wja3o2vx62() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.lock
            monitor-enter(r0)
            long r1 = r5.pendingFlushCount     // Catch:{ all -> 0x0018 }
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L_0x0012
            boolean r1 = r5.shutDown     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x0010
            goto L_0x0012
        L_0x0010:
            r1 = 0
            goto L_0x0013
        L_0x0012:
            r1 = 1
        L_0x0013:
            r2 = -1
            if (r1 == 0) goto L_0x001a
            monitor-exit(r0)     // Catch:{ all -> 0x0018 }
            return r2
        L_0x0018:
            r1 = move-exception
            goto L_0x003a
        L_0x001a:
            java.lang.IllegalStateException r1 = r5.internalException     // Catch:{ all -> 0x0018 }
            r3 = 0
            if (r1 != 0) goto L_0x0037
            android.media.MediaCodec$CodecException r1 = r5.mediaCodecException     // Catch:{ all -> 0x0018 }
            if (r1 != 0) goto L_0x0034
            oOOO0O0O.o0OOoo0O.OyIbF7L6XB r1 = r5.availableInputBuffers     // Catch:{ all -> 0x0018 }
            boolean r1 = r1.eyd3OXAZgV()     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x002c
            goto L_0x0032
        L_0x002c:
            oOOO0O0O.o0OOoo0O.OyIbF7L6XB r1 = r5.availableInputBuffers     // Catch:{ all -> 0x0018 }
            int r2 = r1.DxDJysLV5r()     // Catch:{ all -> 0x0018 }
        L_0x0032:
            monitor-exit(r0)     // Catch:{ all -> 0x0018 }
            return r2
        L_0x0034:
            r5.mediaCodecException = r3     // Catch:{ all -> 0x0018 }
            throw r1     // Catch:{ all -> 0x0018 }
        L_0x0037:
            r5.internalException = r3     // Catch:{ all -> 0x0018 }
            throw r1     // Catch:{ all -> 0x0018 }
        L_0x003a:
            monitor-exit(r0)     // Catch:{ all -> 0x0018 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoo0O.C4473BsUTWEAMAI.Wja3o2vx62():int");
    }

    public final void cWbN6pumKk(MediaCodec mediaCodec) {
        C3607eyd3OXAZgV.OooO0Oo(this.handler == null);
        this.callbackThread.start();
        Handler handler2 = new Handler(this.callbackThread.getLooper());
        mediaCodec.setCallback(this, handler2);
        this.handler = handler2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x005d, code lost:
        return r1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0016 A[Catch:{ all -> 0x0018 }, DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x001a A[Catch:{ all -> 0x0018 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int eyd3OXAZgV(android.media.MediaCodec.BufferInfo r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.lock
            monitor-enter(r0)
            long r1 = r9.pendingFlushCount     // Catch:{ all -> 0x0018 }
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L_0x0012
            boolean r1 = r9.shutDown     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x0010
            goto L_0x0012
        L_0x0010:
            r1 = 0
            goto L_0x0013
        L_0x0012:
            r1 = 1
        L_0x0013:
            r2 = -1
            if (r1 == 0) goto L_0x001a
            monitor-exit(r0)     // Catch:{ all -> 0x0018 }
            return r2
        L_0x0018:
            r10 = move-exception
            goto L_0x0064
        L_0x001a:
            java.lang.IllegalStateException r1 = r9.internalException     // Catch:{ all -> 0x0018 }
            r3 = 0
            if (r1 != 0) goto L_0x0061
            android.media.MediaCodec$CodecException r1 = r9.mediaCodecException     // Catch:{ all -> 0x0018 }
            if (r1 != 0) goto L_0x005e
            oOOO0O0O.o0OOoo0O.OyIbF7L6XB r1 = r9.availableOutputBuffers     // Catch:{ all -> 0x0018 }
            boolean r1 = r1.eyd3OXAZgV()     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x002d
            monitor-exit(r0)     // Catch:{ all -> 0x0018 }
            return r2
        L_0x002d:
            oOOO0O0O.o0OOoo0O.OyIbF7L6XB r1 = r9.availableOutputBuffers     // Catch:{ all -> 0x0018 }
            int r1 = r1.DxDJysLV5r()     // Catch:{ all -> 0x0018 }
            if (r1 < 0) goto L_0x004f
            android.media.MediaFormat r2 = r9.currentFormat     // Catch:{ all -> 0x0018 }
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r2)     // Catch:{ all -> 0x0018 }
            java.util.ArrayDeque<android.media.MediaCodec$BufferInfo> r2 = r9.bufferInfos     // Catch:{ all -> 0x0018 }
            java.lang.Object r2 = r2.remove()     // Catch:{ all -> 0x0018 }
            android.media.MediaCodec$BufferInfo r2 = (android.media.MediaCodec.BufferInfo) r2     // Catch:{ all -> 0x0018 }
            int r4 = r2.offset     // Catch:{ all -> 0x0018 }
            int r5 = r2.size     // Catch:{ all -> 0x0018 }
            long r6 = r2.presentationTimeUs     // Catch:{ all -> 0x0018 }
            int r8 = r2.flags     // Catch:{ all -> 0x0018 }
            r3 = r10
            r3.set(r4, r5, r6, r8)     // Catch:{ all -> 0x0018 }
            goto L_0x005c
        L_0x004f:
            r10 = -2
            if (r1 != r10) goto L_0x005c
            java.util.ArrayDeque<android.media.MediaFormat> r10 = r9.formats     // Catch:{ all -> 0x0018 }
            java.lang.Object r10 = r10.remove()     // Catch:{ all -> 0x0018 }
            android.media.MediaFormat r10 = (android.media.MediaFormat) r10     // Catch:{ all -> 0x0018 }
            r9.currentFormat = r10     // Catch:{ all -> 0x0018 }
        L_0x005c:
            monitor-exit(r0)     // Catch:{ all -> 0x0018 }
            return r1
        L_0x005e:
            r9.mediaCodecException = r3     // Catch:{ all -> 0x0018 }
            throw r1     // Catch:{ all -> 0x0018 }
        L_0x0061:
            r9.internalException = r3     // Catch:{ all -> 0x0018 }
            throw r1     // Catch:{ all -> 0x0018 }
        L_0x0064:
            monitor-exit(r0)     // Catch:{ all -> 0x0018 }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoo0O.C4473BsUTWEAMAI.eyd3OXAZgV(android.media.MediaCodec$BufferInfo):int");
    }

    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.lock) {
            this.mediaCodecException = codecException;
        }
    }

    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        synchronized (this.lock) {
            this.availableInputBuffers.HISPj7KHQ7(i);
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
