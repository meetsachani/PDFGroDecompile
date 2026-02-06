package oOOO0O0O.o00O00o0;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.util.HashMap;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00o.C1953OooOOOo;
import oOOO0O0O.o00O0OOo.C2135OooOO0o;
import oOOO0O0O.o00O0Oo0.C2163SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O00o0.OooO0o0  reason: case insensitive filesystem */
public final class C1961OooO0o0 implements C1985Oooo0o0 {
    private final C2163SJowARcXwM allocator;
    private final long backBufferDurationUs = C1919OooOo0o.OooOo0O((long) 0);
    private final long bufferForPlaybackAfterRebufferUs = C1919OooOo0o.OooOo0O((long) 5000);
    private final long bufferForPlaybackUs = C1919OooOo0o.OooOo0O((long) DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS);
    private final HashMap<C1953OooOOOo, C1960OooO0Oo> loadingStates = new HashMap<>();
    private final long maxBufferUs;
    private final long minBufferUs;
    private final boolean prioritizeTimeOverSizeThresholds = false;
    private final boolean retainBackBufferFromKeyframe = false;
    private final int targetBufferBytesOverwrite = -1;
    private long threadId = -1;

    public C1961OooO0o0() {
        C2163SJowARcXwM sJowARcXwM = new C2163SJowARcXwM();
        HISPj7KHQ7(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, 0, "bufferForPlaybackMs", "0");
        HISPj7KHQ7(5000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        HISPj7KHQ7(50000, DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, "minBufferMs", "bufferForPlaybackMs");
        HISPj7KHQ7(50000, 5000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        HISPj7KHQ7(50000, 50000, "maxBufferMs", "minBufferMs");
        HISPj7KHQ7(0, 0, "backBufferDurationMs", "0");
        this.allocator = sJowARcXwM;
        long j = (long) 50000;
        this.minBufferUs = C1919OooOo0o.OooOo0O(j);
        this.maxBufferUs = C1919OooOo0o.OooOo0O(j);
    }

    public static void HISPj7KHQ7(int i, int i2, String str, String str2) {
        boolean z = i >= i2;
        C8253OooO0Oo.OooO(z, str + " cannot be less than " + str2);
    }

    public final void BsUTWEAMAI(C1953OooOOOo oooOOOo) {
        long id = Thread.currentThread().getId();
        long j = this.threadId;
        C8253OooO0Oo.OooOOO(j == -1 || j == id, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.threadId = id;
        if (!this.loadingStates.containsKey(oooOOOo)) {
            this.loadingStates.put(oooOOOo, new Object());
        }
        C1960OooO0Oo oooO0Oo = this.loadingStates.get(oooOOOo);
        oooO0Oo.getClass();
        int i = this.targetBufferBytesOverwrite;
        if (i == -1) {
            i = C.DEFAULT_VIDEO_BUFFER_SIZE;
        }
        oooO0Oo.Wja3o2vx62 = i;
        oooO0Oo.HISPj7KHQ7 = false;
    }

    public final long DxDJysLV5r() {
        return this.backBufferDurationUs;
    }

    public final boolean OooO00o(C1983Oooo0OO oooo0OO) {
        C1960OooO0Oo oooO0Oo = this.loadingStates.get(oooo0OO.HISPj7KHQ7);
        oooO0Oo.getClass();
        boolean z = true;
        boolean z2 = this.allocator.eyd3OXAZgV() >= Wja3o2vx62();
        long j = this.minBufferUs;
        float f = oooo0OO.eyd3OXAZgV;
        if (f > 1.0f) {
            j = Math.min(C1919OooOo0o.OooOO0O(j, f), this.maxBufferUs);
        }
        long max = Math.max(j, 500000);
        long j2 = oooo0OO.Wja3o2vx62;
        if (j2 < max) {
            if (!this.prioritizeTimeOverSizeThresholds && z2) {
                z = false;
            }
            oooO0Oo.HISPj7KHQ7 = z;
            if (!z && j2 < 500000) {
                OooO.R7N8DF4OVS("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j2 >= this.maxBufferUs || z2) {
            oooO0Oo.HISPj7KHQ7 = false;
        }
        return oooO0Oo.HISPj7KHQ7;
    }

    public final boolean OooO0O0(C1983Oooo0OO oooo0OO) {
        int i = C1919OooOo0o.HISPj7KHQ7;
        float f = oooo0OO.eyd3OXAZgV;
        int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        long j = oooo0OO.Wja3o2vx62;
        if (i2 != 0) {
            j = Math.round(((double) j) / ((double) f));
        }
        long j2 = oooo0OO.DxDJysLV5r ? this.bufferForPlaybackAfterRebufferUs : this.bufferForPlaybackUs;
        long j3 = oooo0OO.BsUTWEAMAI;
        if (j3 != C.TIME_UNSET) {
            j2 = Math.min(j3 / 2, j2);
        }
        return j2 <= 0 || j >= j2 || (!this.prioritizeTimeOverSizeThresholds && this.allocator.eyd3OXAZgV() >= Wja3o2vx62());
    }

    public final boolean OyIbF7L6XB() {
        return this.retainBackBufferFromKeyframe;
    }

    public final void R7N8DF4OVS(C1953OooOOOo oooOOOo) {
        SJowARcXwM(oooOOOo);
        if (this.loadingStates.isEmpty()) {
            this.threadId = -1;
        }
    }

    public final void SJowARcXwM(C1953OooOOOo oooOOOo) {
        if (this.loadingStates.remove(oooOOOo) == null) {
            return;
        }
        if (this.loadingStates.isEmpty()) {
            this.allocator.R7N8DF4OVS();
        } else {
            this.allocator.cWbN6pumKk(Wja3o2vx62());
        }
    }

    public final int Wja3o2vx62() {
        int i = 0;
        for (C1960OooO0Oo oooO0Oo : this.loadingStates.values()) {
            i += oooO0Oo.Wja3o2vx62;
        }
        return i;
    }

    public final void cWbN6pumKk(C1953OooOOOo oooOOOo, o0OoOo0[] o0oooo0Arr, C2135OooOO0o[] oooOO0oArr) {
        C1960OooO0Oo oooO0Oo = this.loadingStates.get(oooOOOo);
        oooO0Oo.getClass();
        int i = this.targetBufferBytesOverwrite;
        if (i == -1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int length = o0oooo0Arr.length;
                int i4 = C.DEFAULT_VIDEO_BUFFER_SIZE;
                if (i2 < length) {
                    if (oooOO0oArr[i2] != null) {
                        switch (o0oooo0Arr[i2].OooOOOo()) {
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
        oooO0Oo.Wja3o2vx62 = i;
        if (this.loadingStates.isEmpty()) {
            this.allocator.R7N8DF4OVS();
        } else {
            this.allocator.cWbN6pumKk(Wja3o2vx62());
        }
    }

    public final C2163SJowARcXwM eyd3OXAZgV() {
        return this.allocator;
    }
}
