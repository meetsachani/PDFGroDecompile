package oOOO0O0O.o0OOo0Oo;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.CrashConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.reflect.Method;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class OooOOOO {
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
    @Nullable
    private OooOOO0 audioTimestampPoller;
    @Nullable
    private AudioTrack audioTrack;
    private float audioTrackPlaybackSpeed;
    private int bufferSize;
    private long bufferSizeUs;
    private long endPlaybackHeadPosition;
    private long forceResetWorkaroundTimeMs;
    @Nullable
    private Method getLatencyMethod;
    private boolean hasData;
    private boolean isOutputPcm;
    private long lastLatencySampleTimeUs;
    private long lastPlayheadSampleTimeUs;
    private long lastPositionUs;
    private long lastRawPlaybackHeadPosition;
    private boolean lastSampleUsedGetTimestampMode;
    private long lastSystemTimeUs;
    private long latencyUs;
    private final OooOOO listener;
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
    private long rawPlaybackHeadWrapCount;
    private long smoothedPlayheadOffsetUs;
    private long stopPlaybackHeadPosition;
    private long stopTimestampUs;

    public OooOOOO(SJowARcXwM sJowARcXwM) {
        this.listener = sJowARcXwM;
        if (C4650Oooo0o0.HISPj7KHQ7 >= 18) {
            try {
                this.getLatencyMethod = AudioTrack.class.getMethod("getLatency", (Class[]) null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.playheadOffsets = new long[10];
    }

    public final boolean BsUTWEAMAI(long j) {
        if (j <= eyd3OXAZgV()) {
            if (this.needsPassthroughWorkarounds) {
                AudioTrack audioTrack2 = this.audioTrack;
                audioTrack2.getClass();
                if (!(audioTrack2.getPlayState() == 2 && eyd3OXAZgV() == 0)) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public final void DxDJysLV5r(long j) {
        this.stopPlaybackHeadPosition = eyd3OXAZgV();
        this.stopTimestampUs = SystemClock.elapsedRealtime() * 1000;
        this.endPlaybackHeadPosition = j;
    }

    public final int HISPj7KHQ7(long j) {
        return this.bufferSize - ((int) (j - (eyd3OXAZgV() * ((long) this.outputPcmFrameSize))));
    }

    public final void OooO00o() {
        this.smoothedPlayheadOffsetUs = 0;
        this.playheadOffsetCount = 0;
        this.nextPlayheadOffsetIndex = 0;
        this.lastPlayheadSampleTimeUs = 0;
        this.lastSystemTimeUs = 0;
        this.previousModeSystemTimeUs = 0;
        this.notifiedPositionIncreasing = false;
        this.audioTrack = null;
        this.audioTimestampPoller = null;
    }

    public final void OooO0O0(AudioTrack audioTrack2, boolean z, int i, int i2, int i3) {
        this.audioTrack = audioTrack2;
        this.outputPcmFrameSize = i2;
        this.bufferSize = i3;
        this.audioTimestampPoller = new OooOOO0(audioTrack2);
        this.outputSampleRate = audioTrack2.getSampleRate();
        this.needsPassthroughWorkarounds = z && C4650Oooo0o0.HISPj7KHQ7 < 23 && (i == 5 || i == 6);
        boolean OooOOo = C4650Oooo0o0.OooOOo(i);
        this.isOutputPcm = OooOOo;
        this.bufferSizeUs = OooOOo ? (((long) (i3 / i2)) * 1000000) / ((long) this.outputSampleRate) : -9223372036854775807L;
        this.lastRawPlaybackHeadPosition = 0;
        this.rawPlaybackHeadWrapCount = 0;
        this.passthroughWorkaroundPauseOffset = 0;
        this.hasData = false;
        this.stopTimestampUs = C.TIME_UNSET;
        this.forceResetWorkaroundTimeMs = C.TIME_UNSET;
        this.lastLatencySampleTimeUs = 0;
        this.latencyUs = 0;
        this.audioTrackPlaybackSpeed = 1.0f;
    }

    public final void OooO0OO(float f) {
        this.audioTrackPlaybackSpeed = f;
        OooOOO0 oooOOO0 = this.audioTimestampPoller;
        if (oooOOO0 != null) {
            oooOOO0.R7N8DF4OVS();
        }
    }

    public final void OooO0Oo() {
        OooOOO0 oooOOO0 = this.audioTimestampPoller;
        oooOOO0.getClass();
        oooOOO0.R7N8DF4OVS();
    }

    public final boolean OyIbF7L6XB() {
        this.smoothedPlayheadOffsetUs = 0;
        this.playheadOffsetCount = 0;
        this.nextPlayheadOffsetIndex = 0;
        this.lastPlayheadSampleTimeUs = 0;
        this.lastSystemTimeUs = 0;
        this.previousModeSystemTimeUs = 0;
        this.notifiedPositionIncreasing = false;
        if (this.stopTimestampUs != C.TIME_UNSET) {
            return false;
        }
        OooOOO0 oooOOO0 = this.audioTimestampPoller;
        oooOOO0.getClass();
        oooOOO0.R7N8DF4OVS();
        return true;
    }

    public final boolean R7N8DF4OVS() {
        AudioTrack audioTrack2 = this.audioTrack;
        audioTrack2.getClass();
        return audioTrack2.getPlayState() == 3;
    }

    public final boolean SJowARcXwM(long j) {
        AudioTrack audioTrack2 = this.audioTrack;
        audioTrack2.getClass();
        int playState = audioTrack2.getPlayState();
        if (this.needsPassthroughWorkarounds) {
            if (playState == 2) {
                this.hasData = false;
                return false;
            } else if (playState == 1 && eyd3OXAZgV() == 0) {
                return false;
            }
        }
        boolean z = this.hasData;
        boolean BsUTWEAMAI = BsUTWEAMAI(j);
        this.hasData = BsUTWEAMAI;
        if (z && !BsUTWEAMAI && playState != 1) {
            OooOOO oooOOO = this.listener;
            int i = this.bufferSize;
            long OooOoOO = C4650Oooo0o0.OooOoOO(this.bufferSizeUs);
            C4250OooOooO oooOooO = (C4250OooOooO) ((SJowARcXwM) oooOOO).o0000OO;
            if (oooOooO.listener != null) {
                ((C4255Oooo0O0) ((SJowARcXwM) oooOooO.listener).o0000OO).eventDispatcher.OooOO0O(i, OooOoOO, SystemClock.elapsedRealtime() - oooOooO.lastFeedElapsedRealtimeMs);
            }
        }
        return true;
    }

    public final long Wja3o2vx62(boolean z) {
        long j;
        Method method;
        AudioTrack audioTrack2 = this.audioTrack;
        audioTrack2.getClass();
        if (audioTrack2.getPlayState() == 3) {
            long eyd3OXAZgV = (eyd3OXAZgV() * 1000000) / ((long) this.outputSampleRate);
            if (eyd3OXAZgV != 0) {
                long nanoTime = System.nanoTime() / 1000;
                if (nanoTime - this.lastPlayheadSampleTimeUs >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) {
                    long[] jArr = this.playheadOffsets;
                    int i = this.nextPlayheadOffsetIndex;
                    jArr[i] = eyd3OXAZgV - nanoTime;
                    this.nextPlayheadOffsetIndex = (i + 1) % 10;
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
                if (!this.needsPassthroughWorkarounds) {
                    OooOOO0 oooOOO0 = this.audioTimestampPoller;
                    oooOOO0.getClass();
                    if (oooOOO0.BsUTWEAMAI(nanoTime)) {
                        long eyd3OXAZgV2 = oooOOO0.eyd3OXAZgV();
                        long Wja3o2vx62 = oooOOO0.Wja3o2vx62();
                        if (Math.abs(eyd3OXAZgV2 - nanoTime) > 5000000) {
                            SJowARcXwM sJowARcXwM = (SJowARcXwM) this.listener;
                            sJowARcXwM.getClass();
                            StringBuilder sb = new StringBuilder("Spurious audio timestamp (system clock mismatch): ");
                            sb.append(Wja3o2vx62);
                            sb.append(", ");
                            sb.append(eyd3OXAZgV2);
                            OooOOO0.OooOOo(sb, ", ", nanoTime, ", ");
                            sb.append(eyd3OXAZgV);
                            sb.append(", ");
                            C4250OooOooO oooOooO = (C4250OooOooO) sJowARcXwM.o0000OO;
                            sb.append(oooOooO.OooOO0());
                            sb.append(", ");
                            sb.append(oooOooO.OooOO0O());
                            C4632OooOOOo.R7N8DF4OVS("DefaultAudioSink", sb.toString());
                            oooOOO0.cWbN6pumKk(4);
                        } else if (Math.abs(((Wja3o2vx62 * 1000000) / ((long) this.outputSampleRate)) - eyd3OXAZgV) > 5000000) {
                            SJowARcXwM sJowARcXwM2 = (SJowARcXwM) this.listener;
                            sJowARcXwM2.getClass();
                            StringBuilder sb2 = new StringBuilder("Spurious audio timestamp (frame position mismatch): ");
                            sb2.append(Wja3o2vx62);
                            sb2.append(", ");
                            sb2.append(eyd3OXAZgV2);
                            OooOOO0.OooOOo(sb2, ", ", nanoTime, ", ");
                            sb2.append(eyd3OXAZgV);
                            sb2.append(", ");
                            C4250OooOooO oooOooO2 = (C4250OooOooO) sJowARcXwM2.o0000OO;
                            sb2.append(oooOooO2.OooOO0());
                            sb2.append(", ");
                            sb2.append(oooOooO2.OooOO0O());
                            C4632OooOOOo.R7N8DF4OVS("DefaultAudioSink", sb2.toString());
                            oooOOO0.cWbN6pumKk(4);
                        } else {
                            oooOOO0.HISPj7KHQ7();
                        }
                    }
                    if (this.isOutputPcm && (method = this.getLatencyMethod) != null && nanoTime - this.lastLatencySampleTimeUs >= 500000) {
                        try {
                            AudioTrack audioTrack3 = this.audioTrack;
                            audioTrack3.getClass();
                            int i5 = C4650Oooo0o0.HISPj7KHQ7;
                            long intValue = (((long) ((Integer) method.invoke(audioTrack3, (Object[]) null)).intValue()) * 1000) - this.bufferSizeUs;
                            this.latencyUs = intValue;
                            long max = Math.max(intValue, 0);
                            this.latencyUs = max;
                            if (max > 5000000) {
                                ((SJowARcXwM) this.listener).getClass();
                                C4632OooOOOo.R7N8DF4OVS("DefaultAudioSink", "Ignoring impossibly large audio latency: " + max);
                                this.latencyUs = 0;
                            }
                        } catch (Exception unused) {
                            this.getLatencyMethod = null;
                        }
                        this.lastLatencySampleTimeUs = nanoTime;
                    }
                }
            }
        }
        long nanoTime2 = System.nanoTime() / 1000;
        OooOOO0 oooOOO02 = this.audioTimestampPoller;
        oooOOO02.getClass();
        boolean DxDJysLV5r = oooOOO02.DxDJysLV5r();
        if (DxDJysLV5r) {
            j = C4650Oooo0o0.OooO0oo(nanoTime2 - oooOOO02.eyd3OXAZgV(), this.audioTrackPlaybackSpeed) + ((oooOOO02.Wja3o2vx62() * 1000000) / ((long) this.outputSampleRate));
        } else {
            j = this.playheadOffsetCount == 0 ? (eyd3OXAZgV() * 1000000) / ((long) this.outputSampleRate) : this.smoothedPlayheadOffsetUs + nanoTime2;
            if (!z) {
                j = Math.max(0, j - this.latencyUs);
            }
        }
        if (this.lastSampleUsedGetTimestampMode != DxDJysLV5r) {
            this.previousModeSystemTimeUs = this.lastSystemTimeUs;
            this.previousModePositionUs = this.lastPositionUs;
        }
        long j2 = nanoTime2 - this.previousModeSystemTimeUs;
        if (j2 < 1000000) {
            long j3 = (j2 * 1000) / 1000000;
            j = (((1000 - j3) * (C4650Oooo0o0.OooO0oo(j2, this.audioTrackPlaybackSpeed) + this.previousModePositionUs)) + (j * j3)) / 1000;
        }
        if (!this.notifiedPositionIncreasing) {
            long j4 = this.lastPositionUs;
            if (j > j4) {
                this.notifiedPositionIncreasing = true;
                long OooOoOO = C4650Oooo0o0.OooOoOO(j - j4);
                float f = this.audioTrackPlaybackSpeed;
                if (f != 1.0f) {
                    OooOoOO = Math.round(((double) OooOoOO) / ((double) f));
                }
                long currentTimeMillis = System.currentTimeMillis() - C4650Oooo0o0.OooOoOO(OooOoOO);
                C4250OooOooO oooOooO3 = (C4250OooOooO) ((SJowARcXwM) this.listener).o0000OO;
                if (oooOooO3.listener != null) {
                    ((C4255Oooo0O0) ((SJowARcXwM) oooOooO3.listener).o0000OO).eventDispatcher.OooO(currentTimeMillis);
                }
            }
        }
        this.lastSystemTimeUs = nanoTime2;
        this.lastPositionUs = j;
        this.lastSampleUsedGetTimestampMode = DxDJysLV5r;
        return j;
    }

    public final boolean cWbN6pumKk(long j) {
        return this.forceResetWorkaroundTimeMs != C.TIME_UNSET && j > 0 && SystemClock.elapsedRealtime() - this.forceResetWorkaroundTimeMs >= FORCE_RESET_WORKAROUND_TIMEOUT_MS;
    }

    public final long eyd3OXAZgV() {
        AudioTrack audioTrack2 = this.audioTrack;
        audioTrack2.getClass();
        if (this.stopTimestampUs != C.TIME_UNSET) {
            return Math.min(this.endPlaybackHeadPosition, this.stopPlaybackHeadPosition + ((((SystemClock.elapsedRealtime() * 1000) - this.stopTimestampUs) * ((long) this.outputSampleRate)) / 1000000));
        }
        int playState = audioTrack2.getPlayState();
        if (playState == 1) {
            return 0;
        }
        long playbackHeadPosition = ((long) audioTrack2.getPlaybackHeadPosition()) & 4294967295L;
        if (this.needsPassthroughWorkarounds) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.passthroughWorkaroundPauseOffset = this.lastRawPlaybackHeadPosition;
            }
            playbackHeadPosition += this.passthroughWorkaroundPauseOffset;
        }
        if (C4650Oooo0o0.HISPj7KHQ7 <= 29) {
            if (playbackHeadPosition == 0 && this.lastRawPlaybackHeadPosition > 0 && playState == 3) {
                if (this.forceResetWorkaroundTimeMs == C.TIME_UNSET) {
                    this.forceResetWorkaroundTimeMs = SystemClock.elapsedRealtime();
                }
                return this.lastRawPlaybackHeadPosition;
            }
            this.forceResetWorkaroundTimeMs = C.TIME_UNSET;
        }
        if (this.lastRawPlaybackHeadPosition > playbackHeadPosition) {
            this.rawPlaybackHeadWrapCount++;
        }
        this.lastRawPlaybackHeadPosition = playbackHeadPosition;
        return playbackHeadPosition + (this.rawPlaybackHeadWrapCount << 32);
    }
}
