package oOOO0O0O.o00O00oO;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.media3.common.Wja3o2vx62;
import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import androidx.media3.exoplayer.audio.AudioSink$ConfigurationException;
import androidx.media3.exoplayer.audio.AudioSink$InitializationException;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o000oo0o.C1767HISPj7KHQ7;
import oOOO0O0O.o00O000.C1886Oooo00O;
import oOOO0O0O.o00O000.C1887Oooo00o;
import oOOO0O0O.o00O000.OyIbF7L6XB;
import oOOO0O0O.o00O000.SJowARcXwM;
import oOOO0O0O.o00O000o.DxDJysLV5r;
import oOOO0O0O.o00O000o.HISPj7KHQ7;
import oOOO0O0O.o00O000o.eyd3OXAZgV;
import oOOO0O0O.o00O00O.BsUTWEAMAI;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00o.C1953OooOOOo;
import oOOO0O0O.o00O00o0.OooO;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo.C5218Ooooooo;
import oOOO0O0O.o0Ooo.oOO00O;
import oOOO0O0O.o0OoooO.C5464DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O00oO.Oooo0oO  reason: case insensitive filesystem */
public final class C2048Oooo0oO implements OooOOOO {
    private static final int AUDIO_TRACK_RETRY_DURATION_MS = 100;
    private static final int AUDIO_TRACK_SMALLER_BUFFER_RETRY_SIZE = 1000000;
    private static final boolean DEFAULT_SKIP_SILENCE = false;
    private static final int ERROR_NATIVE_DEAD_OBJECT = -32;
    private static final int MINIMUM_REPORT_SKIPPED_SILENCE_DURATION_US = 300000;
    private static final int REPORT_SKIPPED_SILENCE_DELAY_MS = 100;
    private static final String TAG = "DefaultAudioSink";
    private static int pendingReleaseCount;
    private static ExecutorService releaseExecutor;
    private static final Object releaseExecutorLock = new Object();
    private long accumulatedSkippedSilenceDurationUs;
    private C2042Oooo00O afterDrainParameters;
    private SJowARcXwM audioAttributes;
    private C2010BsUTWEAMAI audioCapabilities;
    private C2014OooO00o audioCapabilitiesReceiver;
    private final OooO audioOffloadListener;
    private final C2038OooOoo0 audioOffloadSupportProvider;
    private HISPj7KHQ7 audioProcessingPipeline;
    private final DxDJysLV5r audioProcessorChain;
    private int audioSessionId;
    /* access modifiers changed from: private */
    public AudioTrack audioTrack;
    private final C2037OooOoo audioTrackBufferSizeProvider;
    private final C2030OooOOoo audioTrackPositionTracker;
    private OyIbF7L6XB auxEffectInfo;
    private ByteBuffer avSyncHeader;
    private int bytesUntilNextAvSync;
    private final OooOo00 channelMappingAudioProcessor;
    private C2040OooOooo configuration;
    private final Context context;
    private final boolean enableFloatOutput;
    private boolean externalAudioSessionIdProvided;
    private int framesPerEncodedSample;
    private boolean handledEndOfStream;
    /* access modifiers changed from: private */
    public boolean handledOffloadOnPresentationEnded;
    private final C2044Oooo0O0 initializationExceptionPendingExceptionHolder;
    private ByteBuffer inputBuffer;
    private int inputBufferAccessUnitCount;
    private boolean isWaitingForOffloadEndOfStreamHandled;
    /* access modifiers changed from: private */
    public long lastFeedElapsedRealtimeMs;
    private long lastTunnelingAvSyncPresentationTimeUs;
    /* access modifiers changed from: private */
    public C2025OooOOO listener;
    private C2042Oooo00O mediaPositionParameters;
    private final ArrayDeque<C2042Oooo00O> mediaPositionParametersCheckpoints;
    private boolean offloadDisabledUntilNextConfiguration;
    private int offloadMode;
    private C2046Oooo0o offloadStreamEventCallbackV29;
    private Oooo0 onRoutingChangedListener;
    private ByteBuffer outputBuffer;
    private C2040OooOooo pendingConfiguration;
    private Looper playbackLooper;
    private C1887Oooo00o playbackParameters;
    private C1953OooOOOo playerId;
    /* access modifiers changed from: private */
    public boolean playing;
    private byte[] preV21OutputBuffer;
    private int preV21OutputBufferOffset;
    private final boolean preferAudioTrackPlaybackParams;
    private C2015OooO0O0 preferredDevice;
    private final BsUTWEAMAI releasingConditionVariable;
    private Handler reportSkippedSilenceHandler;
    private boolean skipSilenceEnabled;
    private long skippedOutputFrameCountAtLastPosition;
    private long startMediaTimeUs;
    private boolean startMediaTimeUsNeedsInit;
    private boolean startMediaTimeUsNeedsSync;
    private boolean stoppedAudioTrack;
    private long submittedEncodedFrames;
    private long submittedPcmBytes;
    private final ImmutableList<eyd3OXAZgV> toFloatPcmAvailableAudioProcessors;
    private final ImmutableList<eyd3OXAZgV> toIntPcmAvailableAudioProcessors;
    private final o000oOoO trimmingAudioProcessor;
    private boolean tunneling;
    private float volume;
    private final C2044Oooo0O0 writeExceptionPendingExceptionHolder;
    private long writtenEncodedFrames;
    private long writtenPcmBytes;

    /* JADX WARNING: type inference failed for: r0v8, types: [oOOO0O0O.o00O000o.BsUTWEAMAI, oOOO0O0O.o00O00oO.OooOo00, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v13, types: [java.lang.Object, oOOO0O0O.o00O000.OyIbF7L6XB] */
    public C2048Oooo0oO(C2039OooOooO oooOooO) {
        C2010BsUTWEAMAI bsUTWEAMAI;
        Context HISPj7KHQ7 = oooOooO.context;
        this.context = HISPj7KHQ7;
        SJowARcXwM sJowARcXwM = SJowARcXwM.R7N8DF4OVS;
        this.audioAttributes = sJowARcXwM;
        if (HISPj7KHQ7 != null) {
            C2010BsUTWEAMAI bsUTWEAMAI2 = C2010BsUTWEAMAI.HISPj7KHQ7;
            int i = C1919OooOo0o.HISPj7KHQ7;
            bsUTWEAMAI = C2010BsUTWEAMAI.eyd3OXAZgV(HISPj7KHQ7, sJowARcXwM, (C2015OooO0O0) null);
        } else {
            bsUTWEAMAI = oooOooO.audioCapabilities;
        }
        this.audioCapabilities = bsUTWEAMAI;
        this.audioProcessorChain = oooOooO.audioProcessorChain;
        int i2 = C1919OooOo0o.HISPj7KHQ7;
        boolean z = true;
        this.enableFloatOutput = i2 >= 21 && oooOooO.enableFloatOutput;
        this.preferAudioTrackPlaybackParams = (i2 < 23 || !oooOooO.enableAudioTrackPlaybackParams) ? false : z;
        this.offloadMode = 0;
        this.audioTrackBufferSizeProvider = oooOooO.audioTrackBufferSizeProvider;
        C2038OooOoo0 SJowARcXwM = oooOooO.audioOffloadSupportProvider;
        SJowARcXwM.getClass();
        this.audioOffloadSupportProvider = SJowARcXwM;
        BsUTWEAMAI bsUTWEAMAI3 = new BsUTWEAMAI(0);
        this.releasingConditionVariable = bsUTWEAMAI3;
        bsUTWEAMAI3.BsUTWEAMAI();
        this.audioTrackPositionTracker = new C2030OooOOoo(new com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV(this, 17));
        ? bsUTWEAMAI4 = new oOOO0O0O.o00O000o.BsUTWEAMAI();
        this.channelMappingAudioProcessor = bsUTWEAMAI4;
        o000oOoO o000oooo = new o000oOoO();
        this.trimmingAudioProcessor = o000oooo;
        this.toIntPcmAvailableAudioProcessors = ImmutableList.of(new oOOO0O0O.o00O000o.BsUTWEAMAI(), bsUTWEAMAI4, o000oooo);
        this.toFloatPcmAvailableAudioProcessors = ImmutableList.of(new oOOO0O0O.o00O000o.BsUTWEAMAI());
        this.volume = 1.0f;
        this.audioSessionId = 0;
        this.auxEffectInfo = new Object();
        C1887Oooo00o oooo00o = C1887Oooo00o.eyd3OXAZgV;
        this.mediaPositionParameters = new C2042Oooo00O(oooo00o, 0, 0);
        this.playbackParameters = oooo00o;
        this.skipSilenceEnabled = false;
        this.mediaPositionParametersCheckpoints = new ArrayDeque<>();
        this.initializationExceptionPendingExceptionHolder = new C2044Oooo0O0();
        this.writeExceptionPendingExceptionHolder = new C2044Oooo0O0();
        this.audioOffloadListener = oooOooO.audioOffloadListener;
    }

    public static /* synthetic */ void HISPj7KHQ7(AudioTrack audioTrack2, C2025OooOOO oooOOO, Handler handler, C1303OooOO0o oooOO0o, BsUTWEAMAI bsUTWEAMAI) {
        try {
            audioTrack2.flush();
            audioTrack2.release();
            if (oooOOO != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new com.facebook.HISPj7KHQ7(21, oooOOO, oooOO0o));
            }
            bsUTWEAMAI.BsUTWEAMAI();
            synchronized (releaseExecutorLock) {
                try {
                    int i = pendingReleaseCount - 1;
                    pendingReleaseCount = i;
                    if (i == 0) {
                        releaseExecutor.shutdown();
                        releaseExecutor = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (oooOOO != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new com.facebook.HISPj7KHQ7(21, oooOOO, oooOO0o));
            }
            bsUTWEAMAI.BsUTWEAMAI();
            synchronized (releaseExecutorLock) {
                int i2 = pendingReleaseCount - 1;
                pendingReleaseCount = i2;
                if (i2 == 0) {
                    releaseExecutor.shutdown();
                    releaseExecutor = null;
                }
                throw th2;
            }
        } finally {
            while (true) {
            }
        }
    }

    public static boolean OooOOo(AudioTrack audioTrack2) {
        return C1919OooOo0o.HISPj7KHQ7 >= 29 && audioTrack2.isOffloadedPlayback();
    }

    public static void Wja3o2vx62(C2048Oooo0oO oooo0oO) {
        if (oooo0oO.accumulatedSkippedSilenceDurationUs >= 300000) {
            ((C2051OoooO0) ((com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV) oooo0oO.listener).o0000OO).hasPendingReportedSkippedSilence = true;
            oooo0oO.accumulatedSkippedSilenceDurationUs = 0;
        }
    }

    public final C1887Oooo00o OooO() {
        return this.playbackParameters;
    }

    /* JADX WARNING: type inference failed for: r12v6, types: [oOOO0O0O.o0Ooo.o00O0O, oOOO0O0O.o0Ooo.Ooooooo] */
    public final void OooO00o(Wja3o2vx62 wja3o2vx62, int[] iArr) {
        boolean z;
        boolean z2;
        HISPj7KHQ7 hISPj7KHQ7;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z3;
        int i6;
        HISPj7KHQ7 hISPj7KHQ72;
        int i7;
        boolean z4;
        int i8;
        int i9;
        int i10;
        int[] iArr2;
        Wja3o2vx62 wja3o2vx622 = wja3o2vx62;
        OooOOoo();
        boolean equals = MimeTypes.AUDIO_RAW.equals(wja3o2vx622.OooO0o0);
        String str = wja3o2vx622.OooO0o0;
        int i11 = wja3o2vx622.OooOo00;
        int i12 = wja3o2vx622.OooOOoo;
        if (equals) {
            int i13 = wja3o2vx622.OooOo0;
            C8253OooO0Oo.OooO0oo(C1919OooOo0o.OooOOoo(i13));
            i2 = C1919OooOo0o.OooOOO0(i13, i12);
            ? ooooooo = new C5218Ooooooo(4);
            if (!this.enableFloatOutput || !(i13 == 21 || i13 == 1342177280 || i13 == 22 || i13 == 1610612736 || i13 == 4)) {
                ooooooo.OooooOo(this.toIntPcmAvailableAudioProcessors);
                eyd3OXAZgV[] eyd3OXAZgV = ((Oooo000) this.audioProcessorChain).eyd3OXAZgV();
                ooooooo.OooooOO(eyd3OXAZgV.length, eyd3OXAZgV);
            } else {
                ooooooo.OooooOo(this.toFloatPcmAvailableAudioProcessors);
            }
            hISPj7KHQ7 = new HISPj7KHQ7(ooooooo.OoooooO());
            if (hISPj7KHQ7.equals(this.audioProcessingPipeline)) {
                hISPj7KHQ7 = this.audioProcessingPipeline;
            }
            this.trimmingAudioProcessor.OooO00o(wja3o2vx622.OooOo0O, wja3o2vx622.OooOo0o);
            if (C1919OooOo0o.HISPj7KHQ7 < 21 && i12 == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i14 = 0; i14 < 6; i14++) {
                    iArr2[i14] = i14;
                }
            } else {
                iArr2 = iArr;
            }
            this.channelMappingAudioProcessor.SJowARcXwM(iArr2);
            try {
                oOOO0O0O.o00O000o.Wja3o2vx62 HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7(new oOOO0O0O.o00O000o.Wja3o2vx62(i11, i12, i13));
                int i15 = HISPj7KHQ7.Wja3o2vx62;
                int OooO0oo = C1919OooOo0o.OooO0oo(i15);
                int i16 = HISPj7KHQ7.eyd3OXAZgV;
                i4 = C1919OooOo0o.OooOOO0(i16, i15);
                z2 = this.preferAudioTrackPlaybackParams;
                z = false;
                i = i16;
                i3 = OooO0oo;
                i11 = HISPj7KHQ7.HISPj7KHQ7;
                i5 = 0;
            } catch (AudioProcessor$UnhandledAudioFormatException e) {
                throw new AudioSink$ConfigurationException((Throwable) e, wja3o2vx622);
            }
        } else {
            HISPj7KHQ7 hISPj7KHQ73 = new HISPj7KHQ7(ImmutableList.of());
            C2017OooO0Oo OooO0oO = this.offloadMode != 0 ? OooO0oO(wja3o2vx62) : C2017OooO0Oo.DxDJysLV5r;
            if (this.offloadMode == 0 || !OooO0oO.HISPj7KHQ7) {
                Pair DxDJysLV5r = this.audioCapabilities.DxDJysLV5r(wja3o2vx622, this.audioAttributes);
                if (DxDJysLV5r != null) {
                    int intValue = ((Integer) DxDJysLV5r.first).intValue();
                    int intValue2 = ((Integer) DxDJysLV5r.second).intValue();
                    hISPj7KHQ7 = hISPj7KHQ73;
                    i = intValue;
                    z2 = this.preferAudioTrackPlaybackParams;
                    i5 = 2;
                    z = false;
                    i2 = -1;
                    i3 = intValue2;
                    i4 = -1;
                } else {
                    Wja3o2vx62 wja3o2vx623 = wja3o2vx622;
                    throw new AudioSink$ConfigurationException("Unable to configure passthrough for: " + wja3o2vx623, wja3o2vx623);
                }
            } else {
                str.getClass();
                int HISPj7KHQ72 = C1886Oooo00O.HISPj7KHQ7(str, wja3o2vx622.OooO00o);
                i3 = C1919OooOo0o.OooO0oo(i12);
                hISPj7KHQ7 = hISPj7KHQ73;
                z = OooO0oO.Wja3o2vx62;
                i = HISPj7KHQ72;
                i5 = 1;
                z2 = true;
                i4 = -1;
                i2 = -1;
            }
        }
        if (i == 0) {
            Wja3o2vx62 wja3o2vx624 = wja3o2vx622;
            throw new AudioSink$ConfigurationException("Invalid output encoding (mode=" + i5 + ") for: " + wja3o2vx624, wja3o2vx624);
        } else if (i3 != 0) {
            boolean equals2 = MimeTypes.AUDIO_DTS_EXPRESS.equals(str);
            int i17 = wja3o2vx622.OyIbF7L6XB;
            if (equals2 && i17 == -1) {
                i17 = 768000;
            }
            C2037OooOoo oooOoo = this.audioTrackBufferSizeProvider;
            int minBufferSize = AudioTrack.getMinBufferSize(i11, i3, i);
            C8253OooO0Oo.OooOOO0(minBufferSize != -2);
            int i18 = i4 != -1 ? i4 : 1;
            double d = z2 ? 8.0d : 1.0d;
            C2041Oooo oooo = (C2041Oooo) oooOoo;
            oooo.getClass();
            if (i5 != 0) {
                if (i5 == 1) {
                    z3 = z2;
                    z4 = z;
                    i8 = com.google.common.primitives.HISPj7KHQ7.Wja3o2vx62((((long) oooo.R7N8DF4OVS) * ((long) C2041Oooo.HISPj7KHQ7(i))) / 1000000);
                } else if (i5 == 2) {
                    int i19 = oooo.BsUTWEAMAI;
                    if (i == 5) {
                        i19 *= oooo.cWbN6pumKk;
                        i10 = -1;
                        i9 = 8;
                    } else {
                        i9 = 8;
                        if (i == 8) {
                            i19 *= oooo.SJowARcXwM;
                        }
                        i10 = -1;
                    }
                    z3 = z2;
                    z4 = z;
                    i8 = com.google.common.primitives.HISPj7KHQ7.Wja3o2vx62((((long) i19) * ((long) (i17 != i10 ? C5464DxDJysLV5r.Wja3o2vx62(i17, i9, RoundingMode.CEILING) : C2041Oooo.HISPj7KHQ7(i)))) / 1000000);
                } else {
                    throw new IllegalArgumentException();
                }
                i6 = i11;
                i7 = i;
                hISPj7KHQ72 = hISPj7KHQ7;
            } else {
                z3 = z2;
                z4 = z;
                i7 = i;
                hISPj7KHQ72 = hISPj7KHQ7;
                long j = (long) i11;
                i6 = i11;
                long j2 = (long) i18;
                i8 = C1919OooOo0o.SJowARcXwM(oooo.DxDJysLV5r * minBufferSize, com.google.common.primitives.HISPj7KHQ7.Wja3o2vx62(((((long) oooo.Wja3o2vx62) * j) * j2) / 1000000), com.google.common.primitives.HISPj7KHQ7.Wja3o2vx62(((((long) oooo.eyd3OXAZgV) * j) * j2) / 1000000));
            }
            int max = (((Math.max(minBufferSize, (int) (((double) i8) * d)) + i18) - 1) / i18) * i18;
            this.offloadDisabledUntilNextConfiguration = false;
            C2040OooOooo oooOooo = new C2040OooOooo(wja3o2vx62, i2, i5, i4, i6, i3, i7, max, hISPj7KHQ72, z3, z4, this.tunneling);
            if (OooOOOo()) {
                this.pendingConfiguration = oooOooo;
            } else {
                this.configuration = oooOooo;
            }
        } else {
            StringBuilder sb = new StringBuilder("Invalid output channel config (mode=");
            sb.append(i5);
            sb.append(") for: ");
            Wja3o2vx62 wja3o2vx625 = wja3o2vx62;
            sb.append(wja3o2vx625);
            throw new AudioSink$ConfigurationException(sb.toString(), wja3o2vx625);
        }
    }

    public final void OooO0O0() {
        if (this.tunneling) {
            this.tunneling = false;
            OooO0o0();
        }
    }

    public final boolean OooO0OO() {
        if (!this.audioProcessingPipeline.R7N8DF4OVS()) {
            ByteBuffer byteBuffer = this.outputBuffer;
            if (byteBuffer == null) {
                return true;
            }
            Oooo(byteBuffer, Long.MIN_VALUE);
            return this.outputBuffer == null;
        }
        this.audioProcessingPipeline.SJowARcXwM();
        OooOoO0(Long.MIN_VALUE);
        if (!this.audioProcessingPipeline.BsUTWEAMAI()) {
            return false;
        }
        ByteBuffer byteBuffer2 = this.outputBuffer;
        return byteBuffer2 == null || !byteBuffer2.hasRemaining();
    }

    public final void OooO0Oo() {
        C8253OooO0Oo.OooOOO0(C1919OooOo0o.HISPj7KHQ7 >= 21);
        C8253OooO0Oo.OooOOO0(this.externalAudioSessionIdProvided);
        if (!this.tunneling) {
            this.tunneling = true;
            OooO0o0();
        }
    }

    public final long OooO0o(boolean z) {
        long j;
        if (!OooOOOo() || this.startMediaTimeUsNeedsInit) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.audioTrackPositionTracker.eyd3OXAZgV(z), C1919OooOo0o.OooOoO(this.configuration.BsUTWEAMAI, OooOO0O()));
        while (!this.mediaPositionParametersCheckpoints.isEmpty() && min >= this.mediaPositionParametersCheckpoints.getFirst().eyd3OXAZgV) {
            this.mediaPositionParameters = this.mediaPositionParametersCheckpoints.remove();
        }
        long j2 = min - this.mediaPositionParameters.eyd3OXAZgV;
        if (this.mediaPositionParametersCheckpoints.isEmpty()) {
            j = this.mediaPositionParameters.Wja3o2vx62 + ((Oooo000) this.audioProcessorChain).DxDJysLV5r(j2);
        } else {
            C2042Oooo00O first = this.mediaPositionParametersCheckpoints.getFirst();
            j = first.Wja3o2vx62 - C1919OooOo0o.OooOO0O(first.eyd3OXAZgV - min, this.mediaPositionParameters.HISPj7KHQ7.HISPj7KHQ7);
        }
        long BsUTWEAMAI = ((Oooo000) this.audioProcessorChain).BsUTWEAMAI();
        long OooOoO = C1919OooOo0o.OooOoO(this.configuration.BsUTWEAMAI, BsUTWEAMAI) + j;
        long j3 = this.skippedOutputFrameCountAtLastPosition;
        if (BsUTWEAMAI > j3) {
            long OooOoO2 = C1919OooOo0o.OooOoO(this.configuration.BsUTWEAMAI, BsUTWEAMAI - j3);
            this.skippedOutputFrameCountAtLastPosition = BsUTWEAMAI;
            this.accumulatedSkippedSilenceDurationUs += OooOoO2;
            if (this.reportSkippedSilenceHandler == null) {
                this.reportSkippedSilenceHandler = new Handler(Looper.myLooper());
            }
            this.reportSkippedSilenceHandler.removeCallbacksAndMessages((Object) null);
            this.reportSkippedSilenceHandler.postDelayed(new com.facebook.appevents.DxDJysLV5r(this, 23), 100);
        }
        return OooOoO;
    }

    public final void OooO0o0() {
        Oooo0 oooo0;
        if (OooOOOo()) {
            this.submittedPcmBytes = 0;
            this.submittedEncodedFrames = 0;
            this.writtenPcmBytes = 0;
            this.writtenEncodedFrames = 0;
            this.isWaitingForOffloadEndOfStreamHandled = false;
            this.framesPerEncodedSample = 0;
            this.mediaPositionParameters = new C2042Oooo00O(this.playbackParameters, 0, 0);
            this.startMediaTimeUs = 0;
            this.afterDrainParameters = null;
            this.mediaPositionParametersCheckpoints.clear();
            this.inputBuffer = null;
            this.inputBufferAccessUnitCount = 0;
            this.outputBuffer = null;
            this.stoppedAudioTrack = false;
            this.handledEndOfStream = false;
            this.handledOffloadOnPresentationEnded = false;
            this.avSyncHeader = null;
            this.bytesUntilNextAvSync = 0;
            this.trimmingAudioProcessor.OyIbF7L6XB();
            HISPj7KHQ7 hISPj7KHQ7 = this.configuration.OyIbF7L6XB;
            this.audioProcessingPipeline = hISPj7KHQ7;
            hISPj7KHQ7.Wja3o2vx62();
            if (this.audioTrackPositionTracker.cWbN6pumKk()) {
                this.audioTrack.pause();
            }
            if (OooOOo(this.audioTrack)) {
                C2046Oooo0o oooo0o = this.offloadStreamEventCallbackV29;
                oooo0o.getClass();
                oooo0o.Wja3o2vx62(this.audioTrack);
            }
            int i = C1919OooOo0o.HISPj7KHQ7;
            if (i < 21 && !this.externalAudioSessionIdProvided) {
                this.audioSessionId = 0;
            }
            this.configuration.getClass();
            C1303OooOO0o oooOO0o = new C1303OooOO0o(20);
            C2040OooOooo oooOooo = this.pendingConfiguration;
            if (oooOooo != null) {
                this.configuration = oooOooo;
                this.pendingConfiguration = null;
            }
            this.audioTrackPositionTracker.OooO0O0();
            if (i >= 24 && (oooo0 = this.onRoutingChangedListener) != null) {
                oooo0.eyd3OXAZgV();
                this.onRoutingChangedListener = null;
            }
            AudioTrack audioTrack2 = this.audioTrack;
            BsUTWEAMAI bsUTWEAMAI = this.releasingConditionVariable;
            C2025OooOOO oooOOO = this.listener;
            bsUTWEAMAI.eyd3OXAZgV();
            Handler handler = new Handler(Looper.myLooper());
            synchronized (releaseExecutorLock) {
                try {
                    if (releaseExecutor == null) {
                        releaseExecutor = Executors.newSingleThreadExecutor(new C1767HISPj7KHQ7("ExoPlayer:AudioTrackReleaseThread", 1));
                    }
                    pendingReleaseCount++;
                    releaseExecutor.execute(new OooOo(audioTrack2, oooOOO, handler, oooOO0o, bsUTWEAMAI, 0));
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            this.audioTrack = null;
        }
        this.writeExceptionPendingExceptionHolder.HISPj7KHQ7();
        this.initializationExceptionPendingExceptionHolder.HISPj7KHQ7();
        this.skippedOutputFrameCountAtLastPosition = 0;
        this.accumulatedSkippedSilenceDurationUs = 0;
        Handler handler2 = this.reportSkippedSilenceHandler;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages((Object) null);
        }
    }

    public final C2017OooO0Oo OooO0oO(Wja3o2vx62 wja3o2vx62) {
        if (this.offloadDisabledUntilNextConfiguration) {
            return C2017OooO0Oo.DxDJysLV5r;
        }
        return ((C2033OooOo0o) this.audioOffloadSupportProvider).HISPj7KHQ7(wja3o2vx62, this.audioAttributes);
    }

    public final int OooO0oo(Wja3o2vx62 wja3o2vx62) {
        OooOOoo();
        if (!MimeTypes.AUDIO_RAW.equals(wja3o2vx62.OooO0o0)) {
            return this.audioCapabilities.DxDJysLV5r(wja3o2vx62, this.audioAttributes) != null ? 2 : 0;
        }
        int i = wja3o2vx62.OooOo0;
        if (C1919OooOo0o.OooOOoo(i)) {
            return (i == 2 || (this.enableFloatOutput && i == 4)) ? 2 : 1;
        }
        oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(TAG, "Invalid PCM encoding: " + i);
        return 0;
    }

    public final long OooOO0() {
        C2040OooOooo oooOooo = this.configuration;
        return oooOooo.eyd3OXAZgV == 0 ? this.submittedPcmBytes / ((long) oooOooo.Wja3o2vx62) : this.submittedEncodedFrames;
    }

    public final long OooOO0O() {
        C2040OooOooo oooOooo = this.configuration;
        if (oooOooo.eyd3OXAZgV != 0) {
            return this.writtenEncodedFrames;
        }
        long j = this.writtenPcmBytes;
        long j2 = (long) oooOooo.DxDJysLV5r;
        int i = C1919OooOo0o.HISPj7KHQ7;
        return ((j + j2) - 1) / j2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:135:0x0216, code lost:
        r16 = oOOO0O0O.o00O0OoO.C2168DxDJysLV5r.eyd3OXAZgV(r18);
     */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0210  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOO0o(java.nio.ByteBuffer r18, long r19, int r21) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            r2 = r19
            r4 = r21
            r5 = 26
            r6 = 5
            java.nio.ByteBuffer r7 = r1.inputBuffer
            r8 = 1
            r9 = 0
            if (r7 == 0) goto L_0x0016
            if (r0 != r7) goto L_0x0014
            goto L_0x0016
        L_0x0014:
            r7 = r9
            goto L_0x0017
        L_0x0016:
            r7 = r8
        L_0x0017:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooO0oo(r7)
            oOOO0O0O.o00O00oO.OooOooo r7 = r1.pendingConfiguration
            r10 = 3
            r11 = 0
            if (r7 == 0) goto L_0x00a0
            boolean r7 = r17.OooO0OO()
            if (r7 != 0) goto L_0x0027
            return r9
        L_0x0027:
            oOOO0O0O.o00O00oO.OooOooo r7 = r1.pendingConfiguration
            oOOO0O0O.o00O00oO.OooOooo r12 = r1.configuration
            r7.getClass()
            int r13 = r12.eyd3OXAZgV
            int r14 = r7.eyd3OXAZgV
            if (r13 != r14) goto L_0x0090
            int r13 = r12.cWbN6pumKk
            int r14 = r7.cWbN6pumKk
            if (r13 != r14) goto L_0x0090
            int r13 = r12.BsUTWEAMAI
            int r14 = r7.BsUTWEAMAI
            if (r13 != r14) goto L_0x0090
            int r13 = r12.R7N8DF4OVS
            int r14 = r7.R7N8DF4OVS
            if (r13 != r14) goto L_0x0090
            int r13 = r12.DxDJysLV5r
            int r14 = r7.DxDJysLV5r
            if (r13 != r14) goto L_0x0090
            boolean r13 = r12.OooO00o
            boolean r14 = r7.OooO00o
            if (r13 != r14) goto L_0x0090
            boolean r12 = r12.OooO0O0
            boolean r7 = r7.OooO0O0
            if (r12 != r7) goto L_0x0090
            oOOO0O0O.o00O00oO.OooOooo r7 = r1.pendingConfiguration
            r1.configuration = r7
            r1.pendingConfiguration = r11
            android.media.AudioTrack r7 = r1.audioTrack
            if (r7 == 0) goto L_0x009d
            boolean r7 = OooOOo(r7)
            if (r7 == 0) goto L_0x009d
            oOOO0O0O.o00O00oO.OooOooo r7 = r1.configuration
            boolean r7 = r7.OooO0O0
            if (r7 == 0) goto L_0x009d
            android.media.AudioTrack r7 = r1.audioTrack
            int r7 = r7.getPlayState()
            if (r7 != r10) goto L_0x0080
            android.media.AudioTrack r7 = r1.audioTrack
            r7.setOffloadEndOfStream()
            oOOO0O0O.o00O00oO.OooOOoo r7 = r1.audioTrackPositionTracker
            r7.HISPj7KHQ7()
        L_0x0080:
            android.media.AudioTrack r7 = r1.audioTrack
            oOOO0O0O.o00O00oO.OooOooo r12 = r1.configuration
            androidx.media3.common.Wja3o2vx62 r12 = r12.HISPj7KHQ7
            int r13 = r12.OooOo0O
            int r12 = r12.OooOo0o
            r7.setOffloadDelayPadding(r13, r12)
            r1.isWaitingForOffloadEndOfStreamHandled = r8
            goto L_0x009d
        L_0x0090:
            r17.OooOo0o()
            boolean r7 = r17.OooOOO()
            if (r7 == 0) goto L_0x009a
            return r9
        L_0x009a:
            r17.OooO0o0()
        L_0x009d:
            r1.SJowARcXwM(r2)
        L_0x00a0:
            boolean r7 = r17.OooOOOo()
            if (r7 != 0) goto L_0x00ba
            boolean r7 = r17.OooOOOO()     // Catch:{ AudioSink$InitializationException -> 0x00ad }
            if (r7 != 0) goto L_0x00ba
            return r9
        L_0x00ad:
            r0 = move-exception
            r2 = r0
            boolean r0 = r2.isRecoverable
            if (r0 != 0) goto L_0x00b9
            oOOO0O0O.o00O00oO.Oooo0O0 r0 = r1.initializationExceptionPendingExceptionHolder
            r0.Wja3o2vx62(r2)
            return r9
        L_0x00b9:
            throw r2
        L_0x00ba:
            oOOO0O0O.o00O00oO.Oooo0O0 r7 = r1.initializationExceptionPendingExceptionHolder
            r7.HISPj7KHQ7()
            boolean r7 = r1.startMediaTimeUsNeedsInit
            r12 = 0
            if (r7 == 0) goto L_0x00e2
            long r14 = java.lang.Math.max(r12, r2)
            r1.startMediaTimeUs = r14
            r1.startMediaTimeUsNeedsSync = r9
            r1.startMediaTimeUsNeedsInit = r9
            boolean r7 = r17.Oooo0oo()
            if (r7 == 0) goto L_0x00d8
            r17.OooOooO()
        L_0x00d8:
            r1.SJowARcXwM(r2)
            boolean r7 = r1.playing
            if (r7 == 0) goto L_0x00e2
            r17.OooOo0O()
        L_0x00e2:
            oOOO0O0O.o00O00oO.OooOOoo r7 = r1.audioTrackPositionTracker
            long r14 = r17.OooOO0O()
            boolean r7 = r7.OyIbF7L6XB(r14)
            if (r7 != 0) goto L_0x00ef
            return r9
        L_0x00ef:
            java.nio.ByteBuffer r7 = r1.inputBuffer
            if (r7 != 0) goto L_0x0399
            java.nio.ByteOrder r7 = r18.order()
            java.nio.ByteOrder r14 = java.nio.ByteOrder.LITTLE_ENDIAN
            if (r7 != r14) goto L_0x00fd
            r7 = r8
            goto L_0x00fe
        L_0x00fd:
            r7 = r9
        L_0x00fe:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooO0oo(r7)
            boolean r7 = r18.hasRemaining()
            if (r7 != 0) goto L_0x0108
            return r8
        L_0x0108:
            oOOO0O0O.o00O00oO.OooOooo r7 = r1.configuration
            int r14 = r7.eyd3OXAZgV
            if (r14 == 0) goto L_0x02f7
            int r14 = r1.framesPerEncodedSample
            if (r14 != 0) goto L_0x02f7
            r14 = 20
            r15 = 2
            int r7 = r7.cWbN6pumKk
            if (r7 == r14) goto L_0x029b
            r5 = 30
            r14 = -2
            r16 = 1024(0x400, float:1.435E-42)
            r12 = -1
            if (r7 == r5) goto L_0x021c
            switch(r7) {
                case 5: goto L_0x0216;
                case 6: goto L_0x0216;
                case 7: goto L_0x021c;
                case 8: goto L_0x021c;
                case 9: goto L_0x01bd;
                case 10: goto L_0x014e;
                case 11: goto L_0x01ba;
                case 12: goto L_0x01ba;
                default: goto L_0x0124;
            }
        L_0x0124:
            r5 = 16
            switch(r7) {
                case 14: goto L_0x0155;
                case 15: goto L_0x0152;
                case 16: goto L_0x014e;
                case 17: goto L_0x0135;
                case 18: goto L_0x0216;
                default: goto L_0x0129;
            }
        L_0x0129:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Unexpected audio encoding: "
            java.lang.String r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.cWbN6pumKk(r7, r2)
            r0.<init>(r2)
            throw r0
        L_0x0135:
            byte[] r6 = new byte[r5]
            int r7 = r18.position()
            r0.get(r6)
            r0.position(r7)
            oOOO0O0O.o00O00O.OooOOOO r7 = new oOOO0O0O.o00O00O.OooOOOO
            r7.<init>(r6, r5)
            oOOO0O0O.o00O0OoO.BsUTWEAMAI r5 = oOOO0O0O.o00O0OoO.C2215R7N8DF4OVS.Wja3o2vx62(r7)
            int r5 = r5.eyd3OXAZgV
            goto L_0x02f2
        L_0x014e:
            r5 = r16
            goto L_0x02f2
        L_0x0152:
            r16 = 512(0x200, float:7.175E-43)
            goto L_0x014e
        L_0x0155:
            int r6 = r18.position()
            int r7 = r18.limit()
            int r7 = r7 + -10
            r10 = r6
        L_0x0160:
            if (r10 > r7) goto L_0x0183
            int r13 = r10 + 4
            int r15 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            int r13 = r0.getInt(r13)
            java.nio.ByteOrder r15 = r18.order()
            java.nio.ByteOrder r11 = java.nio.ByteOrder.BIG_ENDIAN
            if (r15 != r11) goto L_0x0173
            goto L_0x0177
        L_0x0173:
            int r13 = java.lang.Integer.reverseBytes(r13)
        L_0x0177:
            r11 = r13 & -2
            r13 = -126718022(0xfffffffff8726fba, float:-1.966878E34)
            if (r11 != r13) goto L_0x0180
            int r10 = r10 - r6
            goto L_0x0184
        L_0x0180:
            int r10 = r10 + r8
            r11 = 0
            goto L_0x0160
        L_0x0183:
            r10 = r12
        L_0x0184:
            if (r10 != r12) goto L_0x0189
            r16 = r9
            goto L_0x014e
        L_0x0189:
            int r6 = r18.position()
            int r6 = r6 + r10
            int r6 = r6 + 7
            byte r6 = r0.get(r6)
            r6 = r6 & 255(0xff, float:3.57E-43)
            r7 = 187(0xbb, float:2.62E-43)
            if (r6 != r7) goto L_0x019c
            r6 = r8
            goto L_0x019d
        L_0x019c:
            r6 = r9
        L_0x019d:
            int r7 = r18.position()
            int r7 = r7 + r10
            if (r6 == 0) goto L_0x01a7
            r6 = 9
            goto L_0x01a9
        L_0x01a7:
            r6 = 8
        L_0x01a9:
            int r7 = r7 + r6
            byte r6 = r0.get(r7)
            int r6 = r6 >> 4
            r6 = r6 & 7
            r7 = 40
            int r6 = r7 << r6
            int r6 = r6 * r5
            r16 = r6
            goto L_0x014e
        L_0x01ba:
            r16 = 2048(0x800, float:2.87E-42)
            goto L_0x014e
        L_0x01bd:
            int r5 = r18.position()
            int r6 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            int r5 = r0.getInt(r5)
            java.nio.ByteOrder r6 = r18.order()
            java.nio.ByteOrder r7 = java.nio.ByteOrder.BIG_ENDIAN
            if (r6 != r7) goto L_0x01d0
            goto L_0x01d4
        L_0x01d0:
            int r5 = java.lang.Integer.reverseBytes(r5)
        L_0x01d4:
            r6 = -2097152(0xffffffffffe00000, float:NaN)
            r7 = r5 & r6
            if (r7 != r6) goto L_0x01df
            int r6 = r5 >>> 19
            r6 = r6 & r10
            if (r6 != r8) goto L_0x01e1
        L_0x01df:
            r5 = r12
            goto L_0x020c
        L_0x01e1:
            int r7 = r5 >>> 17
            r7 = r7 & r10
            if (r7 != 0) goto L_0x01e7
            goto L_0x01df
        L_0x01e7:
            int r11 = r5 >>> 12
            r13 = 15
            r11 = r11 & r13
            int r5 = r5 >>> 10
            r5 = r5 & r10
            if (r11 == 0) goto L_0x01df
            if (r11 == r13) goto L_0x01df
            if (r5 != r10) goto L_0x01f6
            goto L_0x01df
        L_0x01f6:
            r5 = 1152(0x480, float:1.614E-42)
            if (r7 == r8) goto L_0x0207
            if (r7 == r15) goto L_0x020c
            if (r7 != r10) goto L_0x0201
            r5 = 384(0x180, float:5.38E-43)
            goto L_0x020c
        L_0x0201:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L_0x0207:
            if (r6 != r10) goto L_0x020a
            goto L_0x020c
        L_0x020a:
            r5 = 576(0x240, float:8.07E-43)
        L_0x020c:
            if (r5 == r12) goto L_0x0210
            goto L_0x02f2
        L_0x0210:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L_0x0216:
            int r16 = oOOO0O0O.o00O0OoO.C2168DxDJysLV5r.eyd3OXAZgV(r18)
            goto L_0x014e
        L_0x021c:
            int r5 = r0.getInt(r9)
            r7 = -233094848(0xfffffffff21b4140, float:-3.0751398E30)
            if (r5 == r7) goto L_0x014e
            int r5 = r0.getInt(r9)
            r7 = -398277519(0xffffffffe842c471, float:-3.6790512E24)
            if (r5 != r7) goto L_0x0230
            goto L_0x014e
        L_0x0230:
            int r5 = r0.getInt(r9)
            r7 = 622876772(0x25205864, float:1.3907736E-16)
            if (r5 != r7) goto L_0x023d
            r16 = 4096(0x1000, float:5.74E-42)
            goto L_0x014e
        L_0x023d:
            int r5 = r18.position()
            byte r7 = r0.get(r5)
            if (r7 == r14) goto L_0x0285
            if (r7 == r12) goto L_0x0274
            r10 = 31
            if (r7 == r10) goto L_0x0260
            int r7 = r5 + 4
            byte r7 = r0.get(r7)
            r7 = r7 & r8
            int r7 = r7 << 6
            int r5 = r5 + r6
            byte r5 = r0.get(r5)
            r5 = r5 & 252(0xfc, float:3.53E-43)
            int r5 = r5 >> r15
            r5 = r5 | r7
            goto L_0x0296
        L_0x0260:
            int r6 = r6 + r5
            byte r6 = r0.get(r6)
            r6 = r6 & 7
            int r6 = r6 << 4
            int r5 = r5 + 6
            byte r5 = r0.get(r5)
        L_0x026f:
            r5 = r5 & 60
        L_0x0271:
            int r5 = r5 >> r15
            r5 = r5 | r6
            goto L_0x0296
        L_0x0274:
            int r6 = r5 + 4
            byte r6 = r0.get(r6)
            r6 = r6 & 7
            int r6 = r6 << 4
            int r5 = r5 + 7
            byte r5 = r0.get(r5)
            goto L_0x026f
        L_0x0285:
            int r6 = r6 + r5
            byte r6 = r0.get(r6)
            r6 = r6 & r8
            int r6 = r6 << 6
            int r5 = r5 + 4
            byte r5 = r0.get(r5)
            r5 = r5 & 252(0xfc, float:3.53E-43)
            goto L_0x0271
        L_0x0296:
            int r5 = r5 + r8
            int r16 = r5 * 32
            goto L_0x014e
        L_0x029b:
            byte r6 = r0.get(r6)
            r6 = r6 & r15
            if (r6 != 0) goto L_0x02a4
            r11 = r9
            goto L_0x02cb
        L_0x02a4:
            byte r6 = r0.get(r5)
            r7 = 28
            r11 = r7
            r10 = r9
        L_0x02ac:
            if (r10 >= r6) goto L_0x02b7
            int r12 = r10 + 27
            byte r12 = r0.get(r12)
            int r11 = r11 + r12
            int r10 = r10 + r8
            goto L_0x02ac
        L_0x02b7:
            int r6 = r11 + 26
            byte r6 = r0.get(r6)
            r10 = r9
        L_0x02be:
            if (r10 >= r6) goto L_0x02ca
            int r12 = r11 + 27
            int r12 = r12 + r10
            byte r12 = r0.get(r12)
            int r7 = r7 + r12
            int r10 = r10 + r8
            goto L_0x02be
        L_0x02ca:
            int r11 = r11 + r7
        L_0x02cb:
            int r5 = r5 + r11
            byte r5 = r0.get(r5)
            int r5 = r5 + 27
            int r5 = r5 + r11
            byte r6 = r0.get(r5)
            int r7 = r18.limit()
            int r7 = r7 - r5
            if (r7 <= r8) goto L_0x02e4
            int r5 = r5 + r8
            byte r5 = r0.get(r5)
            goto L_0x02e5
        L_0x02e4:
            r5 = r9
        L_0x02e5:
            long r5 = oOOO0O0O.o00O0OoO.C2200Oooo00O.Wja3o2vx62(r6, r5)
            r10 = 48000(0xbb80, double:2.3715E-319)
            long r5 = r5 * r10
            r10 = 1000000(0xf4240, double:4.940656E-318)
            long r5 = r5 / r10
            int r5 = (int) r5
        L_0x02f2:
            r1.framesPerEncodedSample = r5
            if (r5 != 0) goto L_0x02f7
            return r8
        L_0x02f7:
            oOOO0O0O.o00O00oO.Oooo00O r5 = r1.afterDrainParameters
            if (r5 == 0) goto L_0x0308
            boolean r5 = r17.OooO0OO()
            if (r5 != 0) goto L_0x0302
            return r9
        L_0x0302:
            r1.SJowARcXwM(r2)
            r5 = 0
            r1.afterDrainParameters = r5
        L_0x0308:
            long r5 = r1.startMediaTimeUs
            oOOO0O0O.o00O00oO.OooOooo r7 = r1.configuration
            long r10 = r17.OooOO0()
            oOOO0O0O.o00O00oO.o000oOoO r12 = r1.trimmingAudioProcessor
            long r12 = r12.SJowARcXwM()
            long r10 = r10 - r12
            androidx.media3.common.Wja3o2vx62 r7 = r7.HISPj7KHQ7
            int r7 = r7.OooOo00
            long r10 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoO(r7, r10)
            long r10 = r10 + r5
            boolean r5 = r1.startMediaTimeUsNeedsSync
            if (r5 != 0) goto L_0x0350
            long r5 = r10 - r2
            long r5 = java.lang.Math.abs(r5)
            r12 = 200000(0x30d40, double:9.8813E-319)
            int r5 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r5 <= 0) goto L_0x0350
            oOOO0O0O.o00O00oO.OooOOO r5 = r1.listener
            if (r5 == 0) goto L_0x034e
            androidx.media3.exoplayer.audio.AudioSink$UnexpectedDiscontinuityException r6 = new androidx.media3.exoplayer.audio.AudioSink$UnexpectedDiscontinuityException
            r6.<init>(r2, r10)
            com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV r5 = (com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV) r5
            java.lang.String r7 = "MediaCodecAudioRenderer"
            java.lang.String r12 = "Audio sink error"
            oOOO0O0O.o00O00O.OooO.DxDJysLV5r(r7, r12, r6)
            java.lang.Object r5 = r5.o0000OO
            oOOO0O0O.o00O00oO.OoooO0 r5 = (oOOO0O0O.o00O00oO.C2051OoooO0) r5
            oOOO0O0O.o00O00oO.OooOO0o r5 = r5.eventDispatcher
            r5.OooO0o0(r6)
        L_0x034e:
            r1.startMediaTimeUsNeedsSync = r8
        L_0x0350:
            boolean r5 = r1.startMediaTimeUsNeedsSync
            if (r5 == 0) goto L_0x037a
            boolean r5 = r17.OooO0OO()
            if (r5 != 0) goto L_0x035b
            return r9
        L_0x035b:
            long r5 = r2 - r10
            long r10 = r1.startMediaTimeUs
            long r10 = r10 + r5
            r1.startMediaTimeUs = r10
            r1.startMediaTimeUsNeedsSync = r9
            r1.SJowARcXwM(r2)
            oOOO0O0O.o00O00oO.OooOOO r7 = r1.listener
            if (r7 == 0) goto L_0x037a
            r10 = 0
            int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r5 == 0) goto L_0x037a
            com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV r7 = (com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV) r7
            java.lang.Object r5 = r7.o0000OO
            oOOO0O0O.o00O00oO.OoooO0 r5 = (oOOO0O0O.o00O00oO.C2051OoooO0) r5
            r5.o0000OOo()
        L_0x037a:
            oOOO0O0O.o00O00oO.OooOooo r5 = r1.configuration
            int r5 = r5.eyd3OXAZgV
            if (r5 != 0) goto L_0x038b
            long r5 = r1.submittedPcmBytes
            int r7 = r18.remaining()
            long r10 = (long) r7
            long r5 = r5 + r10
            r1.submittedPcmBytes = r5
            goto L_0x0395
        L_0x038b:
            long r5 = r1.submittedEncodedFrames
            int r7 = r1.framesPerEncodedSample
            long r10 = (long) r7
            long r12 = (long) r4
            long r10 = r10 * r12
            long r10 = r10 + r5
            r1.submittedEncodedFrames = r10
        L_0x0395:
            r1.inputBuffer = r0
            r1.inputBufferAccessUnitCount = r4
        L_0x0399:
            r1.OooOoO0(r2)
            java.nio.ByteBuffer r0 = r1.inputBuffer
            boolean r0 = r0.hasRemaining()
            if (r0 != 0) goto L_0x03aa
            r0 = 0
            r1.inputBuffer = r0
            r1.inputBufferAccessUnitCount = r9
            return r8
        L_0x03aa:
            oOOO0O0O.o00O00oO.OooOOoo r0 = r1.audioTrackPositionTracker
            long r2 = r17.OooOO0O()
            boolean r0 = r0.SJowARcXwM(r2)
            if (r0 == 0) goto L_0x03c1
            java.lang.String r0 = "DefaultAudioSink"
            java.lang.String r2 = "Resetting stalled audio track"
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r0, r2)
            r17.OooO0o0()
            return r8
        L_0x03c1:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00oO.C2048Oooo0oO.OooOO0o(java.nio.ByteBuffer, long, int):boolean");
    }

    public final boolean OooOOO() {
        return OooOOOo() && (C1919OooOo0o.HISPj7KHQ7 < 29 || !this.audioTrack.isOffloadedPlayback() || !this.handledOffloadOnPresentationEnded) && this.audioTrackPositionTracker.R7N8DF4OVS(OooOO0O());
    }

    public final void OooOOO0() {
        this.startMediaTimeUsNeedsSync = true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:55:0x011e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOOOO() {
        /*
            r20 = this;
            r1 = r20
            oOOO0O0O.o00O00O.BsUTWEAMAI r0 = r1.releasingConditionVariable
            boolean r0 = r0.DxDJysLV5r()
            r2 = 0
            if (r0 != 0) goto L_0x000c
            return r2
        L_0x000c:
            r3 = 1
            oOOO0O0O.o00O00oO.OooOooo r0 = r1.configuration     // Catch:{ AudioSink$InitializationException -> 0x0017 }
            r0.getClass()     // Catch:{ AudioSink$InitializationException -> 0x0017 }
            android.media.AudioTrack r0 = r1.OyIbF7L6XB(r0)     // Catch:{ AudioSink$InitializationException -> 0x0017 }
            goto L_0x0053
        L_0x0017:
            r0 = move-exception
            r4 = r0
            oOOO0O0O.o00O00oO.OooOooo r0 = r1.configuration
            int r5 = r0.SJowARcXwM
            r6 = 1000000(0xf4240, float:1.401298E-39)
            if (r5 <= r6) goto L_0x0118
            oOOO0O0O.o00O00oO.OooOooo r5 = new oOOO0O0O.o00O00oO.OooOooo
            boolean r6 = r0.OooO00o
            boolean r15 = r0.OooO0O0
            androidx.media3.common.Wja3o2vx62 r8 = r0.HISPj7KHQ7
            int r9 = r0.Wja3o2vx62
            int r10 = r0.eyd3OXAZgV
            int r11 = r0.DxDJysLV5r
            int r12 = r0.BsUTWEAMAI
            int r13 = r0.R7N8DF4OVS
            int r14 = r0.cWbN6pumKk
            r16 = 1000000(0xf4240, float:1.401298E-39)
            oOOO0O0O.o00O000o.HISPj7KHQ7 r7 = r0.OyIbF7L6XB
            boolean r0 = r0.OooO0OO
            r17 = r7
            r7 = r5
            r18 = r15
            r15 = r16
            r16 = r17
            r17 = r6
            r19 = r0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            android.media.AudioTrack r0 = r1.OyIbF7L6XB(r5)     // Catch:{ AudioSink$InitializationException -> 0x0114 }
            r1.configuration = r5     // Catch:{ AudioSink$InitializationException -> 0x0114 }
        L_0x0053:
            r1.audioTrack = r0
            boolean r0 = OooOOo(r0)
            if (r0 == 0) goto L_0x007e
            android.media.AudioTrack r0 = r1.audioTrack
            oOOO0O0O.o00O00oO.Oooo0o r4 = r1.offloadStreamEventCallbackV29
            if (r4 != 0) goto L_0x0068
            oOOO0O0O.o00O00oO.Oooo0o r4 = new oOOO0O0O.o00O00oO.Oooo0o
            r4.<init>(r1)
            r1.offloadStreamEventCallbackV29 = r4
        L_0x0068:
            oOOO0O0O.o00O00oO.Oooo0o r4 = r1.offloadStreamEventCallbackV29
            r4.HISPj7KHQ7(r0)
            oOOO0O0O.o00O00oO.OooOooo r0 = r1.configuration
            boolean r4 = r0.OooO0O0
            if (r4 == 0) goto L_0x007e
            android.media.AudioTrack r4 = r1.audioTrack
            androidx.media3.common.Wja3o2vx62 r0 = r0.HISPj7KHQ7
            int r5 = r0.OooOo0O
            int r0 = r0.OooOo0o
            r4.setOffloadDelayPadding(r5, r0)
        L_0x007e:
            int r0 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r4 = 31
            if (r0 < r4) goto L_0x008d
            oOOO0O0O.o00O00o.OooOOOo r4 = r1.playerId
            if (r4 == 0) goto L_0x008d
            android.media.AudioTrack r5 = r1.audioTrack
            oOOO0O0O.o00O00oO.C2036OooOoOO.HISPj7KHQ7(r5, r4)
        L_0x008d:
            android.media.AudioTrack r4 = r1.audioTrack
            int r4 = r4.getAudioSessionId()
            r1.audioSessionId = r4
            oOOO0O0O.o00O00oO.OooOOoo r5 = r1.audioTrackPositionTracker
            android.media.AudioTrack r6 = r1.audioTrack
            oOOO0O0O.o00O00oO.OooOooo r4 = r1.configuration
            int r7 = r4.eyd3OXAZgV
            r8 = 2
            if (r7 != r8) goto L_0x00a2
            r7 = r3
            goto L_0x00a3
        L_0x00a2:
            r7 = r2
        L_0x00a3:
            int r9 = r4.DxDJysLV5r
            int r10 = r4.SJowARcXwM
            int r8 = r4.cWbN6pumKk
            r5.OooO0Oo(r6, r7, r8, r9, r10)
            boolean r2 = r20.OooOOOo()
            if (r2 != 0) goto L_0x00b3
            goto L_0x00c6
        L_0x00b3:
            r2 = 21
            if (r0 < r2) goto L_0x00bf
            android.media.AudioTrack r2 = r1.audioTrack
            float r4 = r1.volume
            r2.setVolume(r4)
            goto L_0x00c6
        L_0x00bf:
            android.media.AudioTrack r2 = r1.audioTrack
            float r4 = r1.volume
            r2.setStereoVolume(r4, r4)
        L_0x00c6:
            oOOO0O0O.o00O000.OyIbF7L6XB r2 = r1.auxEffectInfo
            r2.getClass()
            oOOO0O0O.o00O00oO.OooO0O0 r2 = r1.preferredDevice
            if (r2 == 0) goto L_0x00e3
            r4 = 23
            if (r0 < r4) goto L_0x00e3
            android.media.AudioTrack r4 = r1.audioTrack
            oOOO0O0O.o00O00oO.C2034OooOoO.HISPj7KHQ7(r4, r2)
            oOOO0O0O.o00O00oO.OooO00o r2 = r1.audioCapabilitiesReceiver
            if (r2 == 0) goto L_0x00e3
            oOOO0O0O.o00O00oO.OooO0O0 r4 = r1.preferredDevice
            android.media.AudioDeviceInfo r4 = r4.HISPj7KHQ7
            r2.SJowARcXwM(r4)
        L_0x00e3:
            r2 = 24
            if (r0 < r2) goto L_0x00f4
            oOOO0O0O.o00O00oO.OooO00o r0 = r1.audioCapabilitiesReceiver
            if (r0 == 0) goto L_0x00f4
            oOOO0O0O.o00O00oO.Oooo0 r2 = new oOOO0O0O.o00O00oO.Oooo0
            android.media.AudioTrack r4 = r1.audioTrack
            r2.<init>(r4, r0)
            r1.onRoutingChangedListener = r2
        L_0x00f4:
            r1.startMediaTimeUsNeedsInit = r3
            oOOO0O0O.o00O00oO.OooOOO r0 = r1.listener
            if (r0 == 0) goto L_0x0113
            oOOO0O0O.o00O00oO.OooOooo r2 = r1.configuration
            r2.getClass()
            oOOO0O0O.o0000o0O.OooOO0o r2 = new oOOO0O0O.o0000o0O.OooOO0o
            r4 = 20
            r2.<init>(r4)
            com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV r0 = (com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV) r0
            java.lang.Object r0 = r0.o0000OO
            oOOO0O0O.o00O00oO.OoooO0 r0 = (oOOO0O0O.o00O00oO.C2051OoooO0) r0
            oOOO0O0O.o00O00oO.OooOO0o r0 = r0.eventDispatcher
            r0.OooO0o(r2)
        L_0x0113:
            return r3
        L_0x0114:
            r0 = move-exception
            r4.addSuppressed(r0)
        L_0x0118:
            oOOO0O0O.o00O00oO.OooOooo r0 = r1.configuration
            int r0 = r0.eyd3OXAZgV
            if (r0 != r3) goto L_0x0120
            r1.offloadDisabledUntilNextConfiguration = r3
        L_0x0120:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00oO.C2048Oooo0oO.OooOOOO():boolean");
    }

    public final boolean OooOOOo() {
        return this.audioTrack != null;
    }

    public final boolean OooOOo0() {
        return !OooOOOo() || (this.handledEndOfStream && !OooOOO());
    }

    public final void OooOOoo() {
        if (this.audioCapabilitiesReceiver == null && this.context != null) {
            this.playbackLooper = Looper.myLooper();
            C2014OooO00o oooO00o = new C2014OooO00o(this.context, new com.facebook.gamingservices.Wja3o2vx62(this, 14), this.audioAttributes, this.preferredDevice);
            this.audioCapabilitiesReceiver = oooO00o;
            this.audioCapabilities = oooO00o.R7N8DF4OVS();
        }
    }

    public final void OooOo() {
        if (!this.handledEndOfStream && OooOOOo() && OooO0OO()) {
            OooOo0o();
            this.handledEndOfStream = true;
        }
    }

    public final void OooOo0() {
        this.playing = false;
        if (!OooOOOo()) {
            return;
        }
        if (this.audioTrackPositionTracker.OooO00o() || OooOOo(this.audioTrack)) {
            this.audioTrack.pause();
        }
    }

    public final void OooOo00(C2010BsUTWEAMAI bsUTWEAMAI) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.playbackLooper;
        if (looper != myLooper) {
            String str = "null";
            String name = looper == null ? str : looper.getThread().getName();
            if (myLooper != null) {
                str = myLooper.getThread().getName();
            }
            throw new IllegalStateException(C2371HISPj7KHQ7.OooO00o("Current looper (", str, ") is not the playback looper (", name, ")"));
        } else if (!bsUTWEAMAI.equals(this.audioCapabilities)) {
            this.audioCapabilities = bsUTWEAMAI;
            C2025OooOOO oooOOO = this.listener;
            if (oooOOO != null) {
                ((C2051OoooO0) ((com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV) oooOOO).o0000OO).OooOoO();
            }
        }
    }

    public final void OooOo0O() {
        this.playing = true;
        if (OooOOOo()) {
            this.audioTrackPositionTracker.OooO0oO();
            this.audioTrack.play();
        }
    }

    public final void OooOo0o() {
        if (!this.stoppedAudioTrack) {
            this.stoppedAudioTrack = true;
            this.audioTrackPositionTracker.BsUTWEAMAI(OooOO0O());
            if (OooOOo(this.audioTrack)) {
                this.handledOffloadOnPresentationEnded = false;
            }
            this.audioTrack.stop();
            this.bytesUntilNextAvSync = 0;
        }
    }

    public final void OooOoO() {
        C2014OooO00o oooO00o = this.audioCapabilitiesReceiver;
        if (oooO00o != null) {
            oooO00o.OyIbF7L6XB();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0031, code lost:
        r0 = r2.inputBuffer;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0033, code lost:
        if (r0 == null) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0039, code lost:
        if (r0.hasRemaining() != false) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003c, code lost:
        r2.audioProcessingPipeline.OyIbF7L6XB(r2.inputBuffer);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOoO0(long r3) {
        /*
            r2 = this;
            oOOO0O0O.o00O000o.HISPj7KHQ7 r0 = r2.audioProcessingPipeline
            boolean r0 = r0.R7N8DF4OVS()
            if (r0 != 0) goto L_0x0013
            java.nio.ByteBuffer r0 = r2.inputBuffer
            if (r0 == 0) goto L_0x000d
            goto L_0x000f
        L_0x000d:
            java.nio.ByteBuffer r0 = oOOO0O0O.o00O000o.eyd3OXAZgV.HISPj7KHQ7
        L_0x000f:
            r2.Oooo(r0, r3)
            return
        L_0x0013:
            oOOO0O0O.o00O000o.HISPj7KHQ7 r0 = r2.audioProcessingPipeline
            boolean r0 = r0.BsUTWEAMAI()
            if (r0 != 0) goto L_0x0044
        L_0x001b:
            oOOO0O0O.o00O000o.HISPj7KHQ7 r0 = r2.audioProcessingPipeline
            java.nio.ByteBuffer r0 = r0.DxDJysLV5r()
            boolean r1 = r0.hasRemaining()
            if (r1 == 0) goto L_0x0031
            r2.Oooo(r0, r3)
            boolean r0 = r0.hasRemaining()
            if (r0 == 0) goto L_0x001b
            return
        L_0x0031:
            java.nio.ByteBuffer r0 = r2.inputBuffer
            if (r0 == 0) goto L_0x0044
            boolean r0 = r0.hasRemaining()
            if (r0 != 0) goto L_0x003c
            goto L_0x0044
        L_0x003c:
            oOOO0O0O.o00O000o.HISPj7KHQ7 r0 = r2.audioProcessingPipeline
            java.nio.ByteBuffer r1 = r2.inputBuffer
            r0.OyIbF7L6XB(r1)
            goto L_0x0013
        L_0x0044:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00oO.C2048Oooo0oO.OooOoO0(long):void");
    }

    public final void OooOoOO() {
        OooO0o0();
        oOO00O it2 = this.toIntPcmAvailableAudioProcessors.iterator();
        while (it2.hasNext()) {
            ((eyd3OXAZgV) it2.next()).reset();
        }
        oOO00O it3 = this.toFloatPcmAvailableAudioProcessors.iterator();
        while (it3.hasNext()) {
            ((eyd3OXAZgV) it3.next()).reset();
        }
        HISPj7KHQ7 hISPj7KHQ7 = this.audioProcessingPipeline;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.OooO00o();
        }
        this.playing = false;
        this.offloadDisabledUntilNextConfiguration = false;
    }

    public final void OooOoo(int i) {
        if (this.audioSessionId != i) {
            this.audioSessionId = i;
            this.externalAudioSessionIdProvided = i != 0;
            OooO0o0();
        }
    }

    public final void OooOoo0(SJowARcXwM sJowARcXwM) {
        if (!this.audioAttributes.equals(sJowARcXwM)) {
            this.audioAttributes = sJowARcXwM;
            if (!this.tunneling) {
                C2014OooO00o oooO00o = this.audioCapabilitiesReceiver;
                if (oooO00o != null) {
                    oooO00o.cWbN6pumKk(sJowARcXwM);
                }
                OooO0o0();
            }
        }
    }

    public final void OooOooO() {
        if (OooOOOo()) {
            try {
                this.audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.playbackParameters.HISPj7KHQ7).setPitch(this.playbackParameters.Wja3o2vx62).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                oOOO0O0O.o00O00O.OooO.cWbN6pumKk(TAG, "Failed to set playback params", e);
            }
            C1887Oooo00o oooo00o = new C1887Oooo00o(this.audioTrack.getPlaybackParams().getSpeed(), this.audioTrack.getPlaybackParams().getPitch());
            this.playbackParameters = oooo00o;
            this.audioTrackPositionTracker.OooO0o0(oooo00o.HISPj7KHQ7);
        }
    }

    public final void OooOooo(OyIbF7L6XB oyIbF7L6XB) {
        if (!this.auxEffectInfo.equals(oyIbF7L6XB)) {
            oyIbF7L6XB.getClass();
            if (this.audioTrack != null) {
                this.auxEffectInfo.getClass();
            }
            this.auxEffectInfo = oyIbF7L6XB;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00e5, code lost:
        if (r15 < r14) goto L_0x006c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0107  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0152  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0158  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x015d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo(java.nio.ByteBuffer r13, long r14) {
        /*
            r12 = this;
            boolean r0 = r13.hasRemaining()
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            java.nio.ByteBuffer r0 = r12.outputBuffer
            r1 = 1
            r2 = 21
            r3 = 0
            if (r0 == 0) goto L_0x0018
            if (r0 != r13) goto L_0x0013
            r0 = r1
            goto L_0x0014
        L_0x0013:
            r0 = r3
        L_0x0014:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooO0oo(r0)
            goto L_0x003b
        L_0x0018:
            r12.outputBuffer = r13
            int r0 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            if (r0 >= r2) goto L_0x003b
            int r0 = r13.remaining()
            byte[] r4 = r12.preV21OutputBuffer
            if (r4 == 0) goto L_0x0029
            int r4 = r4.length
            if (r4 >= r0) goto L_0x002d
        L_0x0029:
            byte[] r4 = new byte[r0]
            r12.preV21OutputBuffer = r4
        L_0x002d:
            int r4 = r13.position()
            byte[] r5 = r12.preV21OutputBuffer
            r13.get(r5, r3, r0)
            r13.position(r4)
            r12.preV21OutputBufferOffset = r3
        L_0x003b:
            int r0 = r13.remaining()
            int r4 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            if (r4 >= r2) goto L_0x006f
            oOOO0O0O.o00O00oO.OooOOoo r14 = r12.audioTrackPositionTracker
            long r5 = r12.writtenPcmBytes
            int r14 = r14.Wja3o2vx62(r5)
            if (r14 <= 0) goto L_0x006c
            int r14 = java.lang.Math.min(r0, r14)
            android.media.AudioTrack r15 = r12.audioTrack
            byte[] r2 = r12.preV21OutputBuffer
            int r5 = r12.preV21OutputBufferOffset
            int r14 = r15.write(r2, r5, r14)
            if (r14 <= 0) goto L_0x00fd
            int r15 = r12.preV21OutputBufferOffset
            int r15 = r15 + r14
            r12.preV21OutputBufferOffset = r15
            int r15 = r13.position()
            int r15 = r15 + r14
            r13.position(r15)
            goto L_0x00fd
        L_0x006c:
            r14 = r3
            goto L_0x00fd
        L_0x006f:
            boolean r2 = r12.tunneling
            if (r2 == 0) goto L_0x00f7
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r2 == 0) goto L_0x007e
            r2 = r1
            goto L_0x007f
        L_0x007e:
            r2 = r3
        L_0x007f:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r2)
            r5 = -9223372036854775808
            int r2 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x008b
            long r14 = r12.lastTunnelingAvSyncPresentationTimeUs
            goto L_0x008d
        L_0x008b:
            r12.lastTunnelingAvSyncPresentationTimeUs = r14
        L_0x008d:
            android.media.AudioTrack r6 = r12.audioTrack
            r2 = 26
            r7 = 1000(0x3e8, double:4.94E-321)
            if (r4 < r2) goto L_0x009f
            r9 = 1
            long r10 = r14 * r7
            r7 = r13
            r8 = r0
            int r14 = r6.write(r7, r8, r9, r10)
            goto L_0x00fd
        L_0x009f:
            java.nio.ByteBuffer r2 = r12.avSyncHeader
            if (r2 != 0) goto L_0x00b8
            r2 = 16
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r2)
            r12.avSyncHeader = r2
            java.nio.ByteOrder r5 = java.nio.ByteOrder.BIG_ENDIAN
            r2.order(r5)
            java.nio.ByteBuffer r2 = r12.avSyncHeader
            r5 = 1431633921(0x55550001, float:1.46372496E13)
            r2.putInt(r5)
        L_0x00b8:
            int r2 = r12.bytesUntilNextAvSync
            if (r2 != 0) goto L_0x00d1
            java.nio.ByteBuffer r2 = r12.avSyncHeader
            r5 = 4
            r2.putInt(r5, r0)
            java.nio.ByteBuffer r2 = r12.avSyncHeader
            r5 = 8
            long r14 = r14 * r7
            r2.putLong(r5, r14)
            java.nio.ByteBuffer r14 = r12.avSyncHeader
            r14.position(r3)
            r12.bytesUntilNextAvSync = r0
        L_0x00d1:
            java.nio.ByteBuffer r14 = r12.avSyncHeader
            int r14 = r14.remaining()
            if (r14 <= 0) goto L_0x00e8
            java.nio.ByteBuffer r15 = r12.avSyncHeader
            int r15 = r6.write(r15, r14, r1)
            if (r15 >= 0) goto L_0x00e5
            r12.bytesUntilNextAvSync = r3
            r14 = r15
            goto L_0x00fd
        L_0x00e5:
            if (r15 >= r14) goto L_0x00e8
            goto L_0x006c
        L_0x00e8:
            int r14 = r6.write(r13, r0, r1)
            if (r14 >= 0) goto L_0x00f1
            r12.bytesUntilNextAvSync = r3
            goto L_0x00fd
        L_0x00f1:
            int r15 = r12.bytesUntilNextAvSync
            int r15 = r15 - r14
            r12.bytesUntilNextAvSync = r15
            goto L_0x00fd
        L_0x00f7:
            android.media.AudioTrack r14 = r12.audioTrack
            int r14 = r14.write(r13, r0, r1)
        L_0x00fd:
            long r5 = android.os.SystemClock.elapsedRealtime()
            r12.lastFeedElapsedRealtimeMs = r5
            r5 = 0
            if (r14 >= 0) goto L_0x015d
            r13 = 24
            if (r4 < r13) goto L_0x010e
            r13 = -6
            if (r14 == r13) goto L_0x0112
        L_0x010e:
            r13 = -32
            if (r14 != r13) goto L_0x012c
        L_0x0112:
            long r7 = r12.OooOO0O()
            int r13 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r13 <= 0) goto L_0x011b
            goto L_0x012d
        L_0x011b:
            android.media.AudioTrack r13 = r12.audioTrack
            boolean r13 = OooOOo(r13)
            if (r13 == 0) goto L_0x012c
            oOOO0O0O.o00O00oO.OooOooo r13 = r12.configuration
            int r13 = r13.eyd3OXAZgV
            if (r13 != r1) goto L_0x012d
            r12.offloadDisabledUntilNextConfiguration = r1
            goto L_0x012d
        L_0x012c:
            r1 = r3
        L_0x012d:
            androidx.media3.exoplayer.audio.AudioSink$WriteException r13 = new androidx.media3.exoplayer.audio.AudioSink$WriteException
            oOOO0O0O.o00O00oO.OooOooo r15 = r12.configuration
            androidx.media3.common.Wja3o2vx62 r15 = r15.HISPj7KHQ7
            r13.<init>(r14, r15, r1)
            oOOO0O0O.o00O00oO.OooOOO r14 = r12.listener
            if (r14 == 0) goto L_0x014e
            com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV r14 = (com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV) r14
            java.lang.String r15 = "MediaCodecAudioRenderer"
            java.lang.String r0 = "Audio sink error"
            oOOO0O0O.o00O00O.OooO.DxDJysLV5r(r15, r0, r13)
            java.lang.Object r14 = r14.o0000OO
            oOOO0O0O.o00O00oO.OoooO0 r14 = (oOOO0O0O.o00O00oO.C2051OoooO0) r14
            oOOO0O0O.o00O00oO.OooOO0o r14 = r14.eventDispatcher
            r14.OooO0o0(r13)
        L_0x014e:
            boolean r14 = r13.isRecoverable
            if (r14 != 0) goto L_0x0158
            oOOO0O0O.o00O00oO.Oooo0O0 r14 = r12.writeExceptionPendingExceptionHolder
            r14.Wja3o2vx62(r13)
            return
        L_0x0158:
            oOOO0O0O.o00O00oO.BsUTWEAMAI r14 = oOOO0O0O.o00O00oO.C2010BsUTWEAMAI.HISPj7KHQ7
            r12.audioCapabilities = r14
            throw r13
        L_0x015d:
            oOOO0O0O.o00O00oO.Oooo0O0 r15 = r12.writeExceptionPendingExceptionHolder
            r15.HISPj7KHQ7()
            android.media.AudioTrack r15 = r12.audioTrack
            boolean r15 = OooOOo(r15)
            if (r15 == 0) goto L_0x0193
            long r7 = r12.writtenEncodedFrames
            int r15 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r15 <= 0) goto L_0x0172
            r12.isWaitingForOffloadEndOfStreamHandled = r3
        L_0x0172:
            boolean r15 = r12.playing
            if (r15 == 0) goto L_0x0193
            oOOO0O0O.o00O00oO.OooOOO r15 = r12.listener
            if (r15 == 0) goto L_0x0193
            if (r14 >= r0) goto L_0x0193
            boolean r2 = r12.isWaitingForOffloadEndOfStreamHandled
            if (r2 != 0) goto L_0x0193
            com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV r15 = (com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV) r15
            java.lang.Object r15 = r15.o0000OO
            oOOO0O0O.o00O00oO.OoooO0 r15 = (oOOO0O0O.o00O00oO.C2051OoooO0) r15
            oOOO0O0O.o00O00o0.Ooooooo r15 = r15.o00Oo0()
            if (r15 == 0) goto L_0x0193
            oOOO0O0O.o00O00o0.OooOoo0 r15 = (oOOO0O0O.o00O00o0.C1976OooOoo0) r15
            androidx.media3.exoplayer.HISPj7KHQ7 r15 = r15.HISPj7KHQ7
            r15.requestForRendererSleep = true
        L_0x0193:
            oOOO0O0O.o00O00oO.OooOooo r15 = r12.configuration
            int r15 = r15.eyd3OXAZgV
            if (r15 != 0) goto L_0x019f
            long r4 = r12.writtenPcmBytes
            long r6 = (long) r14
            long r4 = r4 + r6
            r12.writtenPcmBytes = r4
        L_0x019f:
            if (r14 != r0) goto L_0x01bb
            if (r15 == 0) goto L_0x01b8
            java.nio.ByteBuffer r14 = r12.inputBuffer
            if (r13 != r14) goto L_0x01a8
            goto L_0x01a9
        L_0x01a8:
            r1 = r3
        L_0x01a9:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r1)
            long r13 = r12.writtenEncodedFrames
            int r15 = r12.framesPerEncodedSample
            long r0 = (long) r15
            int r15 = r12.inputBufferAccessUnitCount
            long r2 = (long) r15
            long r0 = r0 * r2
            long r0 = r0 + r13
            r12.writtenEncodedFrames = r0
        L_0x01b8:
            r13 = 0
            r12.outputBuffer = r13
        L_0x01bb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00oO.C2048Oooo0oO.Oooo(java.nio.ByteBuffer, long):void");
    }

    public final void Oooo0(int i) {
        C8253OooO0Oo.OooOOO0(C1919OooOo0o.HISPj7KHQ7 >= 29);
        this.offloadMode = i;
    }

    public final void Oooo000(oOOO0O0O.o00O00O.Wja3o2vx62 wja3o2vx62) {
        this.audioTrackPositionTracker.OooO0o(wja3o2vx62);
    }

    public final void Oooo00O(com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV eyd3oxazgv) {
        this.listener = eyd3oxazgv;
    }

    public final void Oooo00o(int i, int i2) {
        C2040OooOooo oooOooo;
        AudioTrack audioTrack2 = this.audioTrack;
        if (audioTrack2 != null && OooOOo(audioTrack2) && (oooOooo = this.configuration) != null && oooOooo.OooO0O0) {
            this.audioTrack.setOffloadDelayPadding(i, i2);
        }
    }

    public final void Oooo0O0(C1887Oooo00o oooo00o) {
        this.playbackParameters = new C1887Oooo00o(C1919OooOo0o.cWbN6pumKk(oooo00o.HISPj7KHQ7, 0.1f, 8.0f), C1919OooOo0o.cWbN6pumKk(oooo00o.Wja3o2vx62, 0.1f, 8.0f));
        if (Oooo0oo()) {
            OooOooO();
            return;
        }
        C2042Oooo00O oooo00O = new C2042Oooo00O(oooo00o, C.TIME_UNSET, C.TIME_UNSET);
        if (OooOOOo()) {
            this.afterDrainParameters = oooo00O;
        } else {
            this.mediaPositionParameters = oooo00O;
        }
    }

    public final void Oooo0OO(C1953OooOOOo oooOOOo) {
        this.playerId = oooOOOo;
    }

    public final void Oooo0o(boolean z) {
        this.skipSilenceEnabled = z;
        C2042Oooo00O oooo00O = new C2042Oooo00O(Oooo0oo() ? C1887Oooo00o.eyd3OXAZgV : this.playbackParameters, C.TIME_UNSET, C.TIME_UNSET);
        if (OooOOOo()) {
            this.afterDrainParameters = oooo00O;
        } else {
            this.mediaPositionParameters = oooo00O;
        }
    }

    public final void Oooo0o0(AudioDeviceInfo audioDeviceInfo) {
        this.preferredDevice = audioDeviceInfo == null ? null : new C2015OooO0O0(audioDeviceInfo);
        C2014OooO00o oooO00o = this.audioCapabilitiesReceiver;
        if (oooO00o != null) {
            oooO00o.SJowARcXwM(audioDeviceInfo);
        }
        AudioTrack audioTrack2 = this.audioTrack;
        if (audioTrack2 != null) {
            C2034OooOoO.HISPj7KHQ7(audioTrack2, this.preferredDevice);
        }
    }

    public final void Oooo0oO(float f) {
        if (this.volume != f) {
            this.volume = f;
            if (OooOOOo()) {
                if (C1919OooOo0o.HISPj7KHQ7 >= 21) {
                    this.audioTrack.setVolume(this.volume);
                    return;
                }
                AudioTrack audioTrack2 = this.audioTrack;
                float f2 = this.volume;
                audioTrack2.setStereoVolume(f2, f2);
            }
        }
    }

    public final boolean Oooo0oo() {
        C2040OooOooo oooOooo = this.configuration;
        return oooOooo != null && oooOooo.OooO00o && C1919OooOo0o.HISPj7KHQ7 >= 23;
    }

    public final AudioTrack OyIbF7L6XB(C2040OooOooo oooOooo) {
        try {
            AudioTrack HISPj7KHQ7 = oooOooo.HISPj7KHQ7(this.audioSessionId, this.audioAttributes);
            if (this.audioOffloadListener != null) {
                OooOOo(HISPj7KHQ7);
            }
            return HISPj7KHQ7;
        } catch (AudioSink$InitializationException e) {
            C2025OooOOO oooOOO = this.listener;
            if (oooOOO != null) {
                oOOO0O0O.o00O00O.OooO.DxDJysLV5r("MediaCodecAudioRenderer", "Audio sink error", e);
                ((C2051OoooO0) ((com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV) oooOOO).o0000OO).eventDispatcher.OooO0o0(e);
            }
            throw e;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002b, code lost:
        if (r0 != 4) goto L_0x002e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x005d, code lost:
        if (r0 != 4) goto L_0x0060;
     */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void SJowARcXwM(long r14) {
        /*
            r13 = this;
            boolean r0 = r13.Oooo0oo()
            r1 = 4
            r2 = 1610612736(0x60000000, float:3.6893488E19)
            r3 = 22
            r4 = 1342177280(0x50000000, float:8.5899346E9)
            r5 = 21
            if (r0 != 0) goto L_0x003e
            boolean r0 = r13.tunneling
            if (r0 != 0) goto L_0x0038
            oOOO0O0O.o00O00oO.OooOooo r0 = r13.configuration
            int r6 = r0.eyd3OXAZgV
            if (r6 != 0) goto L_0x0038
            androidx.media3.common.Wja3o2vx62 r0 = r0.HISPj7KHQ7
            int r0 = r0.OooOo0
            boolean r6 = r13.enableFloatOutput
            if (r6 == 0) goto L_0x002e
            int r6 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            if (r0 == r5) goto L_0x0038
            if (r0 == r4) goto L_0x0038
            if (r0 == r3) goto L_0x0038
            if (r0 == r2) goto L_0x0038
            if (r0 != r1) goto L_0x002e
            goto L_0x0038
        L_0x002e:
            oOOO0O0O.o00O000o.DxDJysLV5r r0 = r13.audioProcessorChain
            oOOO0O0O.o00O000.Oooo00o r6 = r13.playbackParameters
            oOOO0O0O.o00O00oO.Oooo000 r0 = (oOOO0O0O.o00O00oO.Oooo000) r0
            r0.HISPj7KHQ7(r6)
            goto L_0x003a
        L_0x0038:
            oOOO0O0O.o00O000.Oooo00o r6 = oOOO0O0O.o00O000.C1887Oooo00o.eyd3OXAZgV
        L_0x003a:
            r13.playbackParameters = r6
        L_0x003c:
            r8 = r6
            goto L_0x0041
        L_0x003e:
            oOOO0O0O.o00O000.Oooo00o r6 = oOOO0O0O.o00O000.C1887Oooo00o.eyd3OXAZgV
            goto L_0x003c
        L_0x0041:
            boolean r0 = r13.tunneling
            if (r0 != 0) goto L_0x006a
            oOOO0O0O.o00O00oO.OooOooo r0 = r13.configuration
            int r6 = r0.eyd3OXAZgV
            if (r6 != 0) goto L_0x006a
            androidx.media3.common.Wja3o2vx62 r0 = r0.HISPj7KHQ7
            int r0 = r0.OooOo0
            boolean r6 = r13.enableFloatOutput
            if (r6 == 0) goto L_0x0060
            int r6 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            if (r0 == r5) goto L_0x006a
            if (r0 == r4) goto L_0x006a
            if (r0 == r3) goto L_0x006a
            if (r0 == r2) goto L_0x006a
            if (r0 != r1) goto L_0x0060
            goto L_0x006a
        L_0x0060:
            oOOO0O0O.o00O000o.DxDJysLV5r r0 = r13.audioProcessorChain
            boolean r1 = r13.skipSilenceEnabled
            oOOO0O0O.o00O00oO.Oooo000 r0 = (oOOO0O0O.o00O00oO.Oooo000) r0
            r0.Wja3o2vx62(r1)
            goto L_0x006b
        L_0x006a:
            r1 = 0
        L_0x006b:
            r13.skipSilenceEnabled = r1
            java.util.ArrayDeque<oOOO0O0O.o00O00oO.Oooo00O> r0 = r13.mediaPositionParametersCheckpoints
            oOOO0O0O.o00O00oO.Oooo00O r1 = new oOOO0O0O.o00O00oO.Oooo00O
            r2 = 0
            long r9 = java.lang.Math.max(r2, r14)
            oOOO0O0O.o00O00oO.OooOooo r14 = r13.configuration
            long r2 = r13.OooOO0O()
            int r14 = r14.BsUTWEAMAI
            long r11 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoO(r14, r2)
            r7 = r1
            r7.<init>(r8, r9, r11)
            r0.add(r1)
            oOOO0O0O.o00O00oO.OooOooo r14 = r13.configuration
            oOOO0O0O.o00O000o.HISPj7KHQ7 r14 = r14.OyIbF7L6XB
            r13.audioProcessingPipeline = r14
            r14.Wja3o2vx62()
            oOOO0O0O.o00O00oO.OooOOO r14 = r13.listener
            if (r14 == 0) goto L_0x00a6
            boolean r15 = r13.skipSilenceEnabled
            com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV r14 = (com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV) r14
            java.lang.Object r14 = r14.o0000OO
            oOOO0O0O.o00O00oO.OoooO0 r14 = (oOOO0O0O.o00O00oO.C2051OoooO0) r14
            oOOO0O0O.o00O00oO.OooOO0o r14 = r14.eventDispatcher
            r14.OooOOO(r15)
        L_0x00a6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00oO.C2048Oooo0oO.SJowARcXwM(long):void");
    }
}
