package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import android.net.Uri;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.cWbN6pumKk;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.eyd3OXAZgV;
import java.io.IOException;
import java.io.RandomAccessFile;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo0.C4656OooO0Oo;
import oOOO0O0O.o0Oo0Oo0.C4658OooO0oO;
import oOOO0O0O.o0Oo0Oo0.C4676Oooo00o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class DxDJysLV5r implements C4656OooO0Oo {
    public boolean BsUTWEAMAI;
    public long DxDJysLV5r;
    public final String HISPj7KHQ7;
    public boolean R7N8DF4OVS;
    public final SJowARcXwM Wja3o2vx62;
    public RandomAccessFile eyd3OXAZgV;

    public DxDJysLV5r(String str, SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "mediaCacheRepository");
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = sJowARcXwM;
    }

    public final cWbN6pumKk DxDJysLV5r(String str) {
        return (cWbN6pumKk) HISPj7KHQ7.OyIbF7L6XB(EmptyCoroutineContext.INSTANCE, new b$b(this, str, (C9872eyd3OXAZgV<? super b$b>) null));
    }

    public final void Wja3o2vx62(C4676Oooo00o oooo00o) {
        C8255OooO0o0.OooOOO0(oooo00o, "transferListener");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "ProgressiveMediaFileDataSource", "addTransferListener", (Throwable) null, false, 12, (Object) null);
    }

    public final void close() {
        try {
            RandomAccessFile randomAccessFile = this.eyd3OXAZgV;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
        } finally {
            this.eyd3OXAZgV = null;
        }
    }

    public final long eyd3OXAZgV(C4658OooO0oO oooO0oO) {
        C8255OooO0o0.OooOOO0(oooO0oO, "dataSpec");
        return ((Number) HISPj7KHQ7.OyIbF7L6XB(EmptyCoroutineContext.INSTANCE, new b$a(this, oooO0oO, (C9872eyd3OXAZgV<? super b$a>) null))).longValue();
    }

    public final Uri getUri() {
        return Uri.parse(this.HISPj7KHQ7);
    }

    public final int read(byte[] bArr, int i, int i2) {
        IOException iOException;
        int i3;
        byte[] bArr2 = bArr;
        int i4 = i;
        int i5 = i2;
        C8255OooO0o0.OooOOO0(bArr2, "buffer");
        int i6 = 0;
        if (i5 == 0) {
            try {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "ProgressiveMediaFileDataSource", "Read length is 0", (Throwable) null, false, 12, (Object) null);
                return 0;
            } catch (IOException e) {
                iOException = e;
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "ProgressiveMediaFileDataSource", "Waiting for more data", iOException, false, 8, (Object) null);
                return i6;
            }
        } else {
            int i7 = (this.DxDJysLV5r > 0 ? 1 : (this.DxDJysLV5r == 0 ? 0 : -1));
            String str = this.HISPj7KHQ7;
            if (i7 == 0) {
                if (DxDJysLV5r(str) instanceof eyd3OXAZgV) {
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "ProgressiveMediaFileDataSource", "Media stream is complete", (Throwable) null, false, 12, (Object) null);
                    return -1;
                }
            }
            cWbN6pumKk DxDJysLV5r2 = DxDJysLV5r(str);
            if (DxDJysLV5r2 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.DxDJysLV5r) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "ProgressiveMediaFileDataSource", "Streaming failed: " + str, (Throwable) null, false, 12, (Object) null);
                this.R7N8DF4OVS = true;
                return 0;
            }
            if (DxDJysLV5r2 instanceof eyd3OXAZgV) {
                RandomAccessFile randomAccessFile = this.eyd3OXAZgV;
                if (randomAccessFile != null) {
                    i6 = randomAccessFile.read(bArr2, i4, i5);
                }
                if (i6 <= 0) {
                    return i6;
                }
                this.BsUTWEAMAI = true;
                this.DxDJysLV5r -= (long) i6;
                return i6;
            }
            loop0:
            while (true) {
                i3 = 0;
                while (true) {
                    if (i3 > 0) {
                        break loop0;
                    }
                    try {
                        if (!(DxDJysLV5r(str) instanceof BsUTWEAMAI)) {
                            break loop0;
                        }
                        RandomAccessFile randomAccessFile2 = this.eyd3OXAZgV;
                        if (randomAccessFile2 != null) {
                            i3 = randomAccessFile2.read(bArr2, i4, i5);
                        }
                    } catch (IOException e2) {
                        iOException = e2;
                        i6 = i3;
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, "ProgressiveMediaFileDataSource", "Waiting for more data", iOException, false, 8, (Object) null);
                        return i6;
                    }
                }
            }
            if (i3 <= 0) {
                return i3;
            }
            this.BsUTWEAMAI = true;
            this.DxDJysLV5r -= (long) i3;
            return i3;
        }
    }
}
