package oOOO0O0O.o0OOo0O;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo0.C4659OooO0oo;
import oOOO0O0O.o0oOoo00.OooO;

/* renamed from: oOOO0O0O.o0OOo0O.OooO0o  reason: case insensitive filesystem */
public final class C4146OooO0o implements C4170Oooo0O0 {
    private final C4659OooO0oo allocator;
    private final long backBufferDurationUs = C4650Oooo0o0.OooOo00((long) 0);
    private final long bufferForPlaybackAfterRebufferUs = C4650Oooo0o0.OooOo00((long) 5000);
    private final long bufferForPlaybackUs = C4650Oooo0o0.OooOo00((long) DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS);
    private boolean isLoading;
    private final long maxBufferUs;
    private final long minBufferUs;
    private final boolean prioritizeTimeOverSizeThresholds = false;
    private final boolean retainBackBufferFromKeyframe = false;
    private int targetBufferBytes = C.DEFAULT_VIDEO_BUFFER_SIZE;
    private final int targetBufferBytesOverwrite = -1;

    public C4146OooO0o() {
        C4659OooO0oo oooO0oo = new C4659OooO0oo();
        HISPj7KHQ7(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, 0, "bufferForPlaybackMs", "0");
        HISPj7KHQ7(5000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        HISPj7KHQ7(50000, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, "minBufferMs", "bufferForPlaybackMs");
        HISPj7KHQ7(50000, 5000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        HISPj7KHQ7(50000, 50000, "maxBufferMs", "minBufferMs");
        HISPj7KHQ7(0, 0, "backBufferDurationMs", "0");
        this.allocator = oooO0oo;
        long j = (long) 50000;
        this.minBufferUs = C4650Oooo0o0.OooOo00(j);
        this.maxBufferUs = C4650Oooo0o0.OooOo00(j);
    }

    public static void HISPj7KHQ7(int i, int i2, String str, String str2) {
        boolean z = i >= i2;
        C3607eyd3OXAZgV.OooO0O0(z, str + " cannot be less than " + str2);
    }

    public final void BsUTWEAMAI(boolean z) {
        int i = this.targetBufferBytesOverwrite;
        if (i == -1) {
            i = C.DEFAULT_VIDEO_BUFFER_SIZE;
        }
        this.targetBufferBytes = i;
        this.isLoading = false;
        if (z) {
            this.allocator.R7N8DF4OVS();
        }
    }

    public final void DxDJysLV5r(o0O0O00[] o0o0o00Arr, OooO[] oooOArr) {
        int i = this.targetBufferBytesOverwrite;
        if (i == -1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int length = o0o0o00Arr.length;
                int i4 = C.DEFAULT_VIDEO_BUFFER_SIZE;
                if (i2 < length) {
                    if (oooOArr[i2] != null) {
                        switch (o0o0o00Arr[i2].OooO()) {
                            case -2:
                                i4 = 0;
                                break;
                            case 0:
                                i4 = 144310272;
                                break;
                            case 1:
                                break;
                            case 2:
                                i4 = 131072000;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                i4 = 131072;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                        i3 += i4;
                    }
                    i2++;
                } else {
                    i = Math.max(C.DEFAULT_VIDEO_BUFFER_SIZE, i3);
                }
            }
        }
        this.targetBufferBytes = i;
        this.allocator.cWbN6pumKk(i);
    }

    public final boolean R7N8DF4OVS() {
        return this.retainBackBufferFromKeyframe;
    }

    public final boolean SJowARcXwM(long j, float f, boolean z, long j2) {
        int i = C4650Oooo0o0.HISPj7KHQ7;
        if (f != 1.0f) {
            j = Math.round(((double) j) / ((double) f));
        }
        long j3 = z ? this.bufferForPlaybackAfterRebufferUs : this.bufferForPlaybackUs;
        if (j2 != C.TIME_UNSET) {
            j3 = Math.min(j2 / 2, j3);
        }
        return j3 <= 0 || j >= j3 || (!this.prioritizeTimeOverSizeThresholds && this.allocator.eyd3OXAZgV() >= this.targetBufferBytes);
    }

    public final C4659OooO0oo Wja3o2vx62() {
        return this.allocator;
    }

    public final boolean cWbN6pumKk(long j, float f) {
        boolean z = true;
        boolean z2 = this.allocator.eyd3OXAZgV() >= this.targetBufferBytes;
        long j2 = this.minBufferUs;
        if (f > 1.0f) {
            j2 = Math.min(C4650Oooo0o0.OooO0oo(j2, f), this.maxBufferUs);
        }
        if (j < Math.max(j2, 500000)) {
            if (!this.prioritizeTimeOverSizeThresholds && z2) {
                z = false;
            }
            this.isLoading = z;
            if (!z && j < 500000) {
                C4632OooOOOo.R7N8DF4OVS("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j >= this.maxBufferUs || z2) {
            this.isLoading = false;
        }
        return this.isLoading;
    }

    public final long eyd3OXAZgV() {
        return this.backBufferDurationUs;
    }
}
