package oOOO0O0O.o00O00oO;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.inmobi.commons.core.configs.CrashConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O00O.C1914OooOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00O.Wja3o2vx62;

/* renamed from: oOOO0O0O.o00O00oO.OooOOoo  reason: case insensitive filesystem */
public final class C2030OooOOoo {
    private static final long FORCE_RESET_WORKAROUND_TIMEOUT_MS = 200;
    private static final long MAX_AUDIO_TIMESTAMP_OFFSET_US = 5000000;
    private static final long MAX_LATENCY_US = 5000000;
    private static final int MAX_PLAYHEAD_OFFSET_COUNT = 10;
    private static final int MIN_LATENCY_SAMPLE_INTERVAL_US = 500000;
    private static final int MIN_PLAYHEAD_OFFSET_SAMPLE_INTERVAL_US = 30000;
    private static final long MODE_SWITCH_SMOOTHING_DURATION_US = 1000000;
    private static final int PLAYSTATE_PAUSED = 2;
    private static final int PLAYSTATE_PLAYING = 3;
    private static final int PLAYSTATE_STOPPED = 1;
    private static final long RAW_PLAYBACK_HEAD_POSITION_UPDATE_INTERVAL_MS = 5;
    private C2029OooOOo0 audioTimestampPoller;
    private AudioTrack audioTrack;
    private float audioTrackPlaybackSpeed;
    private int bufferSize;
    private long bufferSizeUs;
    private Wja3o2vx62 clock;
    private long endPlaybackHeadPosition;
    private boolean expectRawPlaybackHeadReset;
    private long forceResetWorkaroundTimeMs;
    private Method getLatencyMethod;
    private boolean hasData;
    private boolean isOutputPcm;
    private long lastLatencySampleTimeUs;
    private long lastPlayheadSampleTimeUs;
    private long lastPositionUs;
    private long lastRawPlaybackHeadPositionSampleTimeMs;
    private boolean lastSampleUsedGetTimestampMode;
    private long lastSystemTimeUs;
    private long latencyUs;
    private final C2028OooOOo listener;
    private boolean needsPassthroughWorkarounds;
    private int nextPlayheadOffsetIndex;
    private boolean notifiedPositionIncreasing;
    private int outputPcmFrameSize;
    private int outputSampleRate;
    private long passthroughWorkaroundPauseOffset;
    private int playheadOffsetCount;
    private final long[] playheadOffsets;
    private long previousModePositionUs;
    private long previousModeSystemTimeUs;
    private long rawPlaybackHeadPosition;
    private long rawPlaybackHeadWrapCount;
    private long smoothedPlayheadOffsetUs;
    private long stopPlaybackHeadPosition;
    private long stopTimestampUs;
    private long sumRawPlaybackHeadPosition;

    public C2030OooOOoo(eyd3OXAZgV eyd3oxazgv) {
        this.listener = eyd3oxazgv;
        try {
            this.getLatencyMethod = AudioTrack.class.getMethod("getLatency", (Class[]) null);
        } catch (NoSuchMethodException unused) {
        }
        this.playheadOffsets = new long[10];
        this.clock = Wja3o2vx62.HISPj7KHQ7;
    }

    public final void BsUTWEAMAI(long j) {
        this.stopPlaybackHeadPosition = DxDJysLV5r();
        ((C1914OooOOo) this.clock).getClass();
        this.stopTimestampUs = C1919OooOo0o.OooOo0O(SystemClock.elapsedRealtime());
        this.endPlaybackHeadPosition = j;
    }

    public final long DxDJysLV5r() {
        ((C1914OooOOo) this.clock).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.stopTimestampUs != C.TIME_UNSET) {
            AudioTrack audioTrack2 = this.audioTrack;
            audioTrack2.getClass();
            if (audioTrack2.getPlayState() == 2) {
                return this.stopPlaybackHeadPosition;
            }
            return Math.min(this.endPlaybackHeadPosition, this.stopPlaybackHeadPosition + C1919OooOo0o.OooOoo0(C1919OooOo0o.OooOO0O(C1919OooOo0o.OooOo0O(elapsedRealtime) - this.stopTimestampUs, this.audioTrackPlaybackSpeed), (long) this.outputSampleRate, 1000000, RoundingMode.CEILING));
        }
        if (elapsedRealtime - this.lastRawPlaybackHeadPositionSampleTimeMs >= RAW_PLAYBACK_HEAD_POSITION_UPDATE_INTERVAL_MS) {
            AudioTrack audioTrack3 = this.audioTrack;
            audioTrack3.getClass();
            int playState = audioTrack3.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = ((long) audioTrack3.getPlaybackHeadPosition()) & 4294967295L;
                if (this.needsPassthroughWorkarounds) {
                    if (playState == 2 && playbackHeadPosition == 0) {
                        this.passthroughWorkaroundPauseOffset = this.rawPlaybackHeadPosition;
                    }
                    playbackHeadPosition += this.passthroughWorkaroundPauseOffset;
                }
                if (C1919OooOo0o.HISPj7KHQ7 <= 29) {
                    if (playbackHeadPosition != 0 || this.rawPlaybackHeadPosition <= 0 || playState != 3) {
                        this.forceResetWorkaroundTimeMs = C.TIME_UNSET;
                    } else if (this.forceResetWorkaroundTimeMs == C.TIME_UNSET) {
                        this.forceResetWorkaroundTimeMs = elapsedRealtime;
                    }
                }
                long j = this.rawPlaybackHeadPosition;
                if (j > playbackHeadPosition) {
                    if (this.expectRawPlaybackHeadReset) {
                        this.sumRawPlaybackHeadPosition += j;
                        this.expectRawPlaybackHeadReset = false;
                    } else {
                        this.rawPlaybackHeadWrapCount++;
                    }
                }
                this.rawPlaybackHeadPosition = playbackHeadPosition;
            }
            this.lastRawPlaybackHeadPositionSampleTimeMs = elapsedRealtime;
        }
        return this.rawPlaybackHeadPosition + this.sumRawPlaybackHeadPosition + (this.rawPlaybackHeadWrapCount << 32);
    }

    public final void HISPj7KHQ7() {
        this.expectRawPlaybackHeadReset = true;
        C2029OooOOo0 oooOOo0 = this.audioTimestampPoller;
        if (oooOOo0 != null) {
            oooOOo0.Wja3o2vx62();
        }
    }

    public final boolean OooO00o() {
        OooO0OO();
        if (this.stopTimestampUs == C.TIME_UNSET) {
            C2029OooOOo0 oooOOo0 = this.audioTimestampPoller;
            oooOOo0.getClass();
            oooOOo0.cWbN6pumKk();
            return true;
        }
        this.stopPlaybackHeadPosition = DxDJysLV5r();
        return false;
    }

    public final void OooO0O0() {
        OooO0OO();
        this.audioTrack = null;
        this.audioTimestampPoller = null;
    }

    public final void OooO0OO() {
        this.smoothedPlayheadOffsetUs = 0;
        this.playheadOffsetCount = 0;
        this.nextPlayheadOffsetIndex = 0;
        this.lastPlayheadSampleTimeUs = 0;
        this.lastSystemTimeUs = 0;
        this.previousModeSystemTimeUs = 0;
        this.notifiedPositionIncreasing = false;
    }

    public final void OooO0Oo(AudioTrack audioTrack2, boolean z, int i, int i2, int i3) {
        this.audioTrack = audioTrack2;
        this.outputPcmFrameSize = i2;
        this.bufferSize = i3;
        this.audioTimestampPoller = new C2029OooOOo0(audioTrack2);
        this.outputSampleRate = audioTrack2.getSampleRate();
        this.needsPassthroughWorkarounds = z && C1919OooOo0o.HISPj7KHQ7 < 23 && (i == 5 || i == 6);
        boolean OooOOoo = C1919OooOo0o.OooOOoo(i);
        this.isOutputPcm = OooOOoo;
        this.bufferSizeUs = OooOOoo ? C1919OooOo0o.OooOoO(this.outputSampleRate, (long) (i3 / i2)) : -9223372036854775807L;
        this.rawPlaybackHeadPosition = 0;
        this.rawPlaybackHeadWrapCount = 0;
        this.expectRawPlaybackHeadReset = false;
        this.sumRawPlaybackHeadPosition = 0;
        this.passthroughWorkaroundPauseOffset = 0;
        this.hasData = false;
        this.stopTimestampUs = C.TIME_UNSET;
        this.forceResetWorkaroundTimeMs = C.TIME_UNSET;
        this.lastLatencySampleTimeUs = 0;
        this.latencyUs = 0;
        this.audioTrackPlaybackSpeed = 1.0f;
    }

    public final void OooO0o(Wja3o2vx62 wja3o2vx62) {
        this.clock = wja3o2vx62;
    }

    public final void OooO0o0(float f) {
        this.audioTrackPlaybackSpeed = f;
        C2029OooOOo0 oooOOo0 = this.audioTimestampPoller;
        if (oooOOo0 != null) {
            oooOOo0.cWbN6pumKk();
        }
        OooO0OO();
    }

    public final void OooO0oO() {
        if (this.stopTimestampUs != C.TIME_UNSET) {
            ((C1914OooOOo) this.clock).getClass();
            this.stopTimestampUs = C1919OooOo0o.OooOo0O(SystemClock.elapsedRealtime());
        }
        C2029OooOOo0 oooOOo0 = this.audioTimestampPoller;
        oooOOo0.getClass();
        oooOOo0.cWbN6pumKk();
    }

    public final boolean OyIbF7L6XB(long j) {
        AudioTrack audioTrack2 = this.audioTrack;
        audioTrack2.getClass();
        int playState = audioTrack2.getPlayState();
        if (this.needsPassthroughWorkarounds) {
            if (playState == 2) {
                this.hasData = false;
                return false;
            } else if (playState == 1 && DxDJysLV5r() == 0) {
                return false;
            }
        }
        boolean z = this.hasData;
        boolean R7N8DF4OVS = R7N8DF4OVS(j);
        this.hasData = R7N8DF4OVS;
        if (z && !R7N8DF4OVS && playState != 1) {
            C2028OooOOo oooOOo = this.listener;
            int i = this.bufferSize;
            long Oooo000 = C1919OooOo0o.Oooo000(this.bufferSizeUs);
            C2048Oooo0oO oooo0oO = (C2048Oooo0oO) ((eyd3OXAZgV) oooOOo).o0000OO;
            if (oooo0oO.listener != null) {
                ((C2051OoooO0) ((eyd3OXAZgV) oooo0oO.listener).o0000OO).eventDispatcher.OooOOOO(i, Oooo000, SystemClock.elapsedRealtime() - oooo0oO.lastFeedElapsedRealtimeMs);
            }
        }
        return true;
    }

    public final boolean R7N8DF4OVS(long j) {
        long eyd3OXAZgV = eyd3OXAZgV(false);
        int i = this.outputSampleRate;
        int i2 = C1919OooOo0o.HISPj7KHQ7;
        if (j <= C1919OooOo0o.OooOoo0(eyd3OXAZgV, (long) i, 1000000, RoundingMode.CEILING)) {
            if (!this.needsPassthroughWorkarounds) {
                return false;
            }
            AudioTrack audioTrack2 = this.audioTrack;
            audioTrack2.getClass();
            if (!(audioTrack2.getPlayState() == 2 && DxDJysLV5r() == 0)) {
                return false;
            }
        }
        return true;
    }

    public final boolean SJowARcXwM(long j) {
        if (this.forceResetWorkaroundTimeMs != C.TIME_UNSET && j > 0) {
            ((C1914OooOOo) this.clock).getClass();
            if (SystemClock.elapsedRealtime() - this.forceResetWorkaroundTimeMs >= FORCE_RESET_WORKAROUND_TIMEOUT_MS) {
                return true;
            }
        }
        return false;
    }

    public final int Wja3o2vx62(long j) {
        return this.bufferSize - ((int) (j - (DxDJysLV5r() * ((long) this.outputPcmFrameSize))));
    }

    public final boolean cWbN6pumKk() {
        AudioTrack audioTrack2 = this.audioTrack;
        audioTrack2.getClass();
        return audioTrack2.getPlayState() == 3;
    }

    public final long eyd3OXAZgV(boolean z) {
        long j;
        long OooOO0O;
        Method method;
        AudioTrack audioTrack2 = this.audioTrack;
        audioTrack2.getClass();
        if (audioTrack2.getPlayState() == 3) {
            ((C1914OooOOo) this.clock).getClass();
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - this.lastPlayheadSampleTimeUs >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) {
                long OooOoO = C1919OooOo0o.OooOoO(this.outputSampleRate, DxDJysLV5r());
                if (OooOoO != 0) {
                    long[] jArr = this.playheadOffsets;
                    int i = this.nextPlayheadOffsetIndex;
                    float f = this.audioTrackPlaybackSpeed;
                    if (f != 1.0f) {
                        OooOoO = Math.round(((double) OooOoO) / ((double) f));
                    }
                    jArr[i] = OooOoO - nanoTime;
                    this.nextPlayheadOffsetIndex = (this.nextPlayheadOffsetIndex + 1) % 10;
                    int i2 = this.playheadOffsetCount;
                    if (i2 < 10) {
                        this.playheadOffsetCount = i2 + 1;
                    }
                    this.lastPlayheadSampleTimeUs = nanoTime;
                    this.smoothedPlayheadOffsetUs = 0;
                    int i3 = 0;
                    while (true) {
                        int i4 = this.playheadOffsetCount;
                        if (i3 >= i4) {
                            break;
                        }
                        this.smoothedPlayheadOffsetUs = (this.playheadOffsets[i3] / ((long) i4)) + this.smoothedPlayheadOffsetUs;
                        i3++;
                    }
                }
            }
            if (!this.needsPassthroughWorkarounds) {
                C2029OooOOo0 oooOOo0 = this.audioTimestampPoller;
                oooOOo0.getClass();
                if (oooOOo0.R7N8DF4OVS(nanoTime)) {
                    long DxDJysLV5r = oooOOo0.DxDJysLV5r();
                    long eyd3OXAZgV = oooOOo0.eyd3OXAZgV();
                    long OooOoO2 = C1919OooOo0o.OooOoO(this.outputSampleRate, DxDJysLV5r());
                    if (Math.abs(DxDJysLV5r - nanoTime) > 5000000) {
                        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) this.listener;
                        eyd3oxazgv.getClass();
                        StringBuilder sb = new StringBuilder("Spurious audio timestamp (system clock mismatch): ");
                        sb.append(eyd3OXAZgV);
                        sb.append(", ");
                        sb.append(DxDJysLV5r);
                        OooOOO0.OooOOo(sb, ", ", nanoTime, ", ");
                        sb.append(OooOoO2);
                        sb.append(", ");
                        C2048Oooo0oO oooo0oO = (C2048Oooo0oO) eyd3oxazgv.o0000OO;
                        sb.append(oooo0oO.OooOO0());
                        sb.append(", ");
                        sb.append(oooo0oO.OooOO0O());
                        OooO.R7N8DF4OVS("DefaultAudioSink", sb.toString());
                        oooOOo0.SJowARcXwM(4);
                    } else if (Math.abs(C1919OooOo0o.OooOoO(this.outputSampleRate, eyd3OXAZgV) - OooOoO2) > 5000000) {
                        eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) this.listener;
                        eyd3oxazgv2.getClass();
                        StringBuilder sb2 = new StringBuilder("Spurious audio timestamp (frame position mismatch): ");
                        sb2.append(eyd3OXAZgV);
                        sb2.append(", ");
                        sb2.append(DxDJysLV5r);
                        OooOOO0.OooOOo(sb2, ", ", nanoTime, ", ");
                        sb2.append(OooOoO2);
                        sb2.append(", ");
                        C2048Oooo0oO oooo0oO2 = (C2048Oooo0oO) eyd3oxazgv2.o0000OO;
                        sb2.append(oooo0oO2.OooOO0());
                        sb2.append(", ");
                        sb2.append(oooo0oO2.OooOO0O());
                        OooO.R7N8DF4OVS("DefaultAudioSink", sb2.toString());
                        oooOOo0.SJowARcXwM(4);
                    } else {
                        oooOOo0.HISPj7KHQ7();
                    }
                }
                if (this.isOutputPcm && (method = this.getLatencyMethod) != null && nanoTime - this.lastLatencySampleTimeUs >= 500000) {
                    try {
                        AudioTrack audioTrack3 = this.audioTrack;
                        audioTrack3.getClass();
                        int i5 = C1919OooOo0o.HISPj7KHQ7;
                        long intValue = (((long) ((Integer) method.invoke(audioTrack3, (Object[]) null)).intValue()) * 1000) - this.bufferSizeUs;
                        this.latencyUs = intValue;
                        long max = Math.max(intValue, 0);
                        this.latencyUs = max;
                        if (max > 5000000) {
                            ((eyd3OXAZgV) this.listener).getClass();
                            OooO.R7N8DF4OVS("DefaultAudioSink", "Ignoring impossibly large audio latency: " + max);
                            this.latencyUs = 0;
                        }
                    } catch (Exception unused) {
                        this.getLatencyMethod = null;
                    }
                    this.lastLatencySampleTimeUs = nanoTime;
                }
            }
        }
        ((C1914OooOOo) this.clock).getClass();
        long nanoTime2 = System.nanoTime() / 1000;
        C2029OooOOo0 oooOOo02 = this.audioTimestampPoller;
        oooOOo02.getClass();
        boolean BsUTWEAMAI = oooOOo02.BsUTWEAMAI();
        if (BsUTWEAMAI) {
            j = C1919OooOo0o.OooOO0O(nanoTime2 - oooOOo02.DxDJysLV5r(), this.audioTrackPlaybackSpeed) + C1919OooOo0o.OooOoO(this.outputSampleRate, oooOOo02.eyd3OXAZgV());
        } else {
            if (this.playheadOffsetCount == 0) {
                OooOO0O = C1919OooOo0o.OooOoO(this.outputSampleRate, DxDJysLV5r());
            } else {
                OooOO0O = C1919OooOo0o.OooOO0O(this.smoothedPlayheadOffsetUs + nanoTime2, this.audioTrackPlaybackSpeed);
            }
            j = OooOO0O;
            if (!z) {
                j = Math.max(0, j - this.latencyUs);
            }
        }
        if (this.lastSampleUsedGetTimestampMode != BsUTWEAMAI) {
            this.previousModeSystemTimeUs = this.lastSystemTimeUs;
            this.previousModePositionUs = this.lastPositionUs;
        }
        long j2 = nanoTime2 - this.previousModeSystemTimeUs;
        if (j2 < 1000000) {
            long j3 = (j2 * 1000) / 1000000;
            long j4 = j * j3;
            long j5 = 1000 - j3;
            j = ((j5 * (C1919OooOo0o.OooOO0O(j2, this.audioTrackPlaybackSpeed) + this.previousModePositionUs)) + j4) / 1000;
        }
        if (!this.notifiedPositionIncreasing) {
            long j6 = this.lastPositionUs;
            if (j > j6) {
                this.notifiedPositionIncreasing = true;
                long Oooo000 = C1919OooOo0o.Oooo000(j - j6);
                float f2 = this.audioTrackPlaybackSpeed;
                if (f2 != 1.0f) {
                    Oooo000 = Math.round(((double) Oooo000) / ((double) f2));
                }
                ((C1914OooOOo) this.clock).getClass();
                long currentTimeMillis = System.currentTimeMillis() - C1919OooOo0o.Oooo000(Oooo000);
                C2048Oooo0oO oooo0oO3 = (C2048Oooo0oO) ((eyd3OXAZgV) this.listener).o0000OO;
                if (oooo0oO3.listener != null) {
                    ((C2051OoooO0) ((eyd3OXAZgV) oooo0oO3.listener).o0000OO).eventDispatcher.OooOOO0(currentTimeMillis);
                }
            }
        }
        this.lastSystemTimeUs = nanoTime2;
        this.lastPositionUs = j;
        this.lastSampleUsedGetTimestampMode = BsUTWEAMAI;
        return j;
    }
}
