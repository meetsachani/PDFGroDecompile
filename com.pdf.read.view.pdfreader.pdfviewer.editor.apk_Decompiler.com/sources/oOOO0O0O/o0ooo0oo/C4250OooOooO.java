package oOOO0O0O.o0OOo0Oo;

import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor$UnhandledAudioFormatException;
import com.google.android.exoplayer2.audio.AudioSink$ConfigurationException;
import com.google.android.exoplayer2.audio.AudioSink$InitializationException;
import com.google.android.exoplayer2.audio.AudioSink$UnexpectedDiscontinuityException;
import com.google.common.primitives.HISPj7KHQ7;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import oOOO0O0O.o000oo0o.C1767HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OOo0O.C4151OooOO0O;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0O.o00Ooo;
import oOOO0O0O.o0OOo0OO.C4223OooO0oo;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.OooOo00;
import oOOO0O0O.o0Oo0Oo.R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0OOo0Oo.OooOooO  reason: case insensitive filesystem */
public final class C4250OooOooO implements OooOO0O {
    private static final int AUDIO_TRACK_RETRY_DURATION_MS = 100;
    private static final int AUDIO_TRACK_SMALLER_BUFFER_RETRY_SIZE = 1000000;
    private static final boolean DEFAULT_SKIP_SILENCE = false;
    private static final int ERROR_NATIVE_DEAD_OBJECT = -32;
    private static final String TAG = "DefaultAudioSink";
    private static int pendingReleaseCount;
    @Nullable
    private static ExecutorService releaseExecutor;
    private static final Object releaseExecutorLock = new Object();
    private C4232OooO0Oo[] activeAudioProcessors;
    @Nullable
    private C4247OooOoOO afterDrainParameters;
    private C4263OyIbF7L6XB audioAttributes;
    private final C4230OooO0O0 audioCapabilities;
    @Nullable
    private final C4151OooOO0O audioOffloadListener;
    private final C4234OooO0o0 audioProcessorChain;
    private int audioSessionId;
    /* access modifiers changed from: private */
    @Nullable
    public AudioTrack audioTrack;
    private final C4244OooOo0o audioTrackBufferSizeProvider;
    private o00Ooo audioTrackPlaybackParameters;
    private final OooOOOO audioTrackPositionTracker;
    private C4238OooOOOo auxEffectInfo;
    @Nullable
    private ByteBuffer avSyncHeader;
    private int bytesUntilNextAvSync;
    private final C4239OooOOo channelMappingAudioProcessor;
    private C4246OooOoO0 configuration;
    private int drainingAudioProcessorIndex;
    private final boolean enableAudioTrackPlaybackParams;
    private final boolean enableFloatOutput;
    private boolean externalAudioSessionIdProvided;
    private int framesPerEncodedSample;
    private boolean handledEndOfStream;
    private final C4249OooOoo0 initializationExceptionPendingExceptionHolder;
    @Nullable
    private ByteBuffer inputBuffer;
    private int inputBufferAccessUnitCount;
    private boolean isWaitingForOffloadEndOfStreamHandled;
    /* access modifiers changed from: private */
    public long lastFeedElapsedRealtimeMs;
    /* access modifiers changed from: private */
    @Nullable
    public OooOO0 listener;
    private C4247OooOoOO mediaPositionParameters;
    private final ArrayDeque<C4247OooOoOO> mediaPositionParametersCheckpoints;
    private boolean offloadDisabledUntilNextConfiguration;
    private final int offloadMode;
    private C4248OooOoo offloadStreamEventCallbackV29;
    @Nullable
    private ByteBuffer outputBuffer;
    private ByteBuffer[] outputBuffers;
    @Nullable
    private C4246OooOoO0 pendingConfiguration;
    @Nullable
    private C4223OooO0oo playerId;
    /* access modifiers changed from: private */
    public boolean playing;
    private byte[] preV21OutputBuffer;
    private int preV21OutputBufferOffset;
    @Nullable
    private C4243OooOo0O preferredDevice;
    private final R7N8DF4OVS releasingConditionVariable;
    private long startMediaTimeUs;
    private boolean startMediaTimeUsNeedsInit;
    private boolean startMediaTimeUsNeedsSync;
    private boolean stoppedAudioTrack;
    private long submittedEncodedFrames;
    private long submittedPcmBytes;
    private final C4232OooO0Oo[] toFloatPcmAvailableAudioProcessors;
    private final C4232OooO0Oo[] toIntPcmAvailableAudioProcessors;
    private final C4261OoooO0 trimmingAudioProcessor;
    private boolean tunneling;
    private float volume;
    private final C4249OooOoo0 writeExceptionPendingExceptionHolder;
    private long writtenEncodedFrames;
    private long writtenPcmBytes;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: oOOO0O0O.o0OOo0Oo.OooOOo0[]} */
    /* JADX WARNING: type inference failed for: r10v4, types: [oOOO0O0O.o0OOo0Oo.OooOOo0, oOOO0O0O.o0OOo0Oo.OooOOo] */
    /* JADX WARNING: type inference failed for: r10v13, types: [oOOO0O0O.o0OOo0Oo.OooOOOo, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C4250OooOooO(oOOO0O0O.o0OOo0Oo.OooOo r10) {
        /*
            r9 = this;
            r0 = 1
            r1 = 0
            r9.<init>()
            oOOO0O0O.o0OOo0Oo.OooO0O0 r2 = r10.audioCapabilities
            r9.audioCapabilities = r2
            oOOO0O0O.o0OOo0Oo.OooO0o0 r2 = r10.audioProcessorChain
            r9.audioProcessorChain = r2
            int r3 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r4 = 21
            if (r3 < r4) goto L_0x001f
            boolean r4 = r10.enableFloatOutput
            if (r4 == 0) goto L_0x001f
            r4 = r0
            goto L_0x0020
        L_0x001f:
            r4 = r1
        L_0x0020:
            r9.enableFloatOutput = r4
            r4 = 23
            if (r3 < r4) goto L_0x002e
            boolean r4 = r10.enableAudioTrackPlaybackParams
            if (r4 == 0) goto L_0x002e
            r4 = r0
            goto L_0x002f
        L_0x002e:
            r4 = r1
        L_0x002f:
            r9.enableAudioTrackPlaybackParams = r4
            r4 = 29
            if (r3 < r4) goto L_0x003a
            int r3 = r10.offloadMode
            goto L_0x003b
        L_0x003a:
            r3 = r1
        L_0x003b:
            r9.offloadMode = r3
            oOOO0O0O.o0OOo0Oo.Oooo000 r10 = r10.HISPj7KHQ7
            r9.audioTrackBufferSizeProvider = r10
            oOOO0O0O.o0Oo0Oo.R7N8DF4OVS r10 = new oOOO0O0O.o0Oo0Oo.R7N8DF4OVS
            r10.<init>(r1)
            r9.releasingConditionVariable = r10
            r10.BsUTWEAMAI()
            oOOO0O0O.o0OOo0Oo.OooOOOO r10 = new oOOO0O0O.o0OOo0Oo.OooOOOO
            oOOO0O0O.o0OO.SJowARcXwM r3 = new oOOO0O0O.o0OO.SJowARcXwM
            r4 = 9
            r3.<init>(r9, r4)
            r10.<init>(r3)
            r9.audioTrackPositionTracker = r10
            oOOO0O0O.o0OOo0Oo.OooOOo r10 = new oOOO0O0O.o0OOo0Oo.OooOOo
            r10.<init>()
            r9.channelMappingAudioProcessor = r10
            oOOO0O0O.o0OOo0Oo.OoooO0 r3 = new oOOO0O0O.o0OOo0Oo.OoooO0
            r3.<init>()
            r9.trimmingAudioProcessor = r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            oOOO0O0O.o0OOo0Oo.Oooo0oO r5 = new oOOO0O0O.o0OOo0Oo.Oooo0oO
            r5.<init>()
            r6 = 3
            oOOO0O0O.o0OOo0Oo.OooOOo0[] r6 = new oOOO0O0O.o0OOo0Oo.C4240OooOOo0[r6]
            r6[r1] = r5
            r6[r0] = r10
            r10 = 2
            r6[r10] = r3
            java.util.Collections.addAll(r4, r6)
            oOOO0O0O.o0OOo0Oo.OooOoO r2 = (oOOO0O0O.o0OOo0Oo.C4245OooOoO) r2
            oOOO0O0O.o0OOo0Oo.OooO0Oo[] r10 = r2.eyd3OXAZgV()
            java.util.Collections.addAll(r4, r10)
            oOOO0O0O.o0OOo0Oo.OooO0Oo[] r10 = new oOOO0O0O.o0OOo0Oo.C4232OooO0Oo[r1]
            java.lang.Object[] r10 = r4.toArray(r10)
            oOOO0O0O.o0OOo0Oo.OooO0Oo[] r10 = (oOOO0O0O.o0OOo0Oo.C4232OooO0Oo[]) r10
            r9.toIntPcmAvailableAudioProcessors = r10
            oOOO0O0O.o0OOo0Oo.Oooo00o r10 = new oOOO0O0O.o0OOo0Oo.Oooo00o
            r10.<init>()
            oOOO0O0O.o0OOo0Oo.OooO0Oo[] r0 = new oOOO0O0O.o0OOo0Oo.C4232OooO0Oo[r0]
            r0[r1] = r10
            r9.toFloatPcmAvailableAudioProcessors = r0
            r10 = 1065353216(0x3f800000, float:1.0)
            r9.volume = r10
            oOOO0O0O.o0OOo0Oo.OyIbF7L6XB r10 = oOOO0O0O.o0OOo0Oo.C4263OyIbF7L6XB.o0000Oo
            r9.audioAttributes = r10
            r9.audioSessionId = r1
            oOOO0O0O.o0OOo0Oo.OooOOOo r10 = new oOOO0O0O.o0OOo0Oo.OooOOOo
            r10.<init>()
            r9.auxEffectInfo = r10
            oOOO0O0O.o0OOo0Oo.OooOoOO r10 = new oOOO0O0O.o0OOo0Oo.OooOoOO
            oOOO0O0O.o0OOo0O.o00Ooo r0 = oOOO0O0O.o0OOo0O.o00Ooo.o0000OOO
            r5 = 0
            r7 = 0
            r4 = 0
            r2 = r10
            r3 = r0
            r2.<init>(r3, r4, r5, r7)
            r9.mediaPositionParameters = r10
            r9.audioTrackPlaybackParameters = r0
            r10 = -1
            r9.drainingAudioProcessorIndex = r10
            oOOO0O0O.o0OOo0Oo.OooO0Oo[] r10 = new oOOO0O0O.o0OOo0Oo.C4232OooO0Oo[r1]
            r9.activeAudioProcessors = r10
            java.nio.ByteBuffer[] r10 = new java.nio.ByteBuffer[r1]
            r9.outputBuffers = r10
            java.util.ArrayDeque r10 = new java.util.ArrayDeque
            r10.<init>()
            r9.mediaPositionParametersCheckpoints = r10
            oOOO0O0O.o0OOo0Oo.OooOoo0 r10 = new oOOO0O0O.o0OOo0Oo.OooOoo0
            r10.<init>()
            r9.initializationExceptionPendingExceptionHolder = r10
            oOOO0O0O.o0OOo0Oo.OooOoo0 r10 = new oOOO0O0O.o0OOo0Oo.OooOoo0
            r10.<init>()
            r9.writeExceptionPendingExceptionHolder = r10
            r10 = 0
            r9.audioOffloadListener = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0Oo.C4250OooOooO.<init>(oOOO0O0O.o0OOo0Oo.OooOo):void");
    }

    public static /* synthetic */ void HISPj7KHQ7(AudioTrack audioTrack2, R7N8DF4OVS r7n8df4ovs) {
        try {
            audioTrack2.flush();
            audioTrack2.release();
            r7n8df4ovs.BsUTWEAMAI();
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
            r7n8df4ovs.BsUTWEAMAI();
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

    public static AudioFormat OooO0o0(int i, int i2, int i3) {
        return new AudioFormat.Builder().setSampleRate(i).setChannelMask(i2).setEncoding(i3).build();
    }

    public static boolean OooOOo(AudioTrack audioTrack2) {
        return C4650Oooo0o0.HISPj7KHQ7 >= 29 && audioTrack2.isOffloadedPlayback();
    }

    public final o00Ooo OooO() {
        return this.enableAudioTrackPlaybackParams ? this.audioTrackPlaybackParameters : OooO0oo().HISPj7KHQ7;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0018  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooO00o() {
        /*
            r9 = this;
            int r0 = r9.drainingAudioProcessorIndex
            r1 = 1
            r2 = 0
            r3 = -1
            if (r0 != r3) goto L_0x000b
            r9.drainingAudioProcessorIndex = r2
        L_0x0009:
            r0 = r1
            goto L_0x000c
        L_0x000b:
            r0 = r2
        L_0x000c:
            int r4 = r9.drainingAudioProcessorIndex
            oOOO0O0O.o0OOo0Oo.OooO0Oo[] r5 = r9.activeAudioProcessors
            int r6 = r5.length
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r4 >= r6) goto L_0x002f
            r4 = r5[r4]
            if (r0 == 0) goto L_0x001f
            r4.queueEndOfStream()
        L_0x001f:
            r9.OooOo0O(r7)
            boolean r0 = r4.isEnded()
            if (r0 != 0) goto L_0x0029
            return r2
        L_0x0029:
            int r0 = r9.drainingAudioProcessorIndex
            int r0 = r0 + r1
            r9.drainingAudioProcessorIndex = r0
            goto L_0x0009
        L_0x002f:
            java.nio.ByteBuffer r0 = r9.outputBuffer
            if (r0 == 0) goto L_0x003b
            r9.Oooo0OO(r0, r7)
            java.nio.ByteBuffer r0 = r9.outputBuffer
            if (r0 == 0) goto L_0x003b
            return r2
        L_0x003b:
            r9.drainingAudioProcessorIndex = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0Oo.C4250OooOooO.OooO00o():boolean");
    }

    public final void OooO0O0() {
        C3607eyd3OXAZgV.OooO0Oo(C4650Oooo0o0.HISPj7KHQ7 >= 21);
        C3607eyd3OXAZgV.OooO0Oo(this.externalAudioSessionIdProvided);
        if (!this.tunneling) {
            this.tunneling = true;
            OooO0Oo();
        }
    }

    public final void OooO0OO() {
        if (C4650Oooo0o0.HISPj7KHQ7 < 25) {
            OooO0Oo();
            return;
        }
        this.writeExceptionPendingExceptionHolder.HISPj7KHQ7();
        this.initializationExceptionPendingExceptionHolder.HISPj7KHQ7();
        if (OooOOOo()) {
            OooOo();
            if (this.audioTrackPositionTracker.R7N8DF4OVS()) {
                this.audioTrack.pause();
            }
            this.audioTrack.flush();
            this.audioTrackPositionTracker.OooO00o();
            OooOOOO oooOOOO = this.audioTrackPositionTracker;
            AudioTrack audioTrack2 = this.audioTrack;
            C4246OooOoO0 oooOoO0 = this.configuration;
            oooOOOO.OooO0O0(audioTrack2, oooOoO0.eyd3OXAZgV == 2, oooOoO0.cWbN6pumKk, oooOoO0.DxDJysLV5r, oooOoO0.SJowARcXwM);
            this.startMediaTimeUsNeedsInit = true;
        }
    }

    public final void OooO0Oo() {
        if (OooOOOo()) {
            OooOo();
            if (this.audioTrackPositionTracker.R7N8DF4OVS()) {
                this.audioTrack.pause();
            }
            if (OooOOo(this.audioTrack)) {
                C4248OooOoo oooOoo = this.offloadStreamEventCallbackV29;
                oooOoo.getClass();
                oooOoo.Wja3o2vx62(this.audioTrack);
            }
            if (C4650Oooo0o0.HISPj7KHQ7 < 21 && !this.externalAudioSessionIdProvided) {
                this.audioSessionId = 0;
            }
            C4246OooOoO0 oooOoO0 = this.pendingConfiguration;
            if (oooOoO0 != null) {
                this.configuration = oooOoO0;
                this.pendingConfiguration = null;
            }
            this.audioTrackPositionTracker.OooO00o();
            AudioTrack audioTrack2 = this.audioTrack;
            R7N8DF4OVS r7n8df4ovs = this.releasingConditionVariable;
            r7n8df4ovs.eyd3OXAZgV();
            synchronized (releaseExecutorLock) {
                try {
                    if (releaseExecutor == null) {
                        releaseExecutor = Executors.newSingleThreadExecutor(new C1767HISPj7KHQ7("ExoPlayer:AudioTrackReleaseThread", 2));
                    }
                    pendingReleaseCount++;
                    releaseExecutor.execute(new C3419BsUTWEAMAI(28, audioTrack2, r7n8df4ovs));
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
    }

    public final long OooO0o(boolean z) {
        long j;
        if (!OooOOOo() || this.startMediaTimeUsNeedsInit) {
            return Long.MIN_VALUE;
        }
        long min = Math.min(this.audioTrackPositionTracker.Wja3o2vx62(z), (OooOO0O() * 1000000) / ((long) this.configuration.BsUTWEAMAI));
        while (!this.mediaPositionParametersCheckpoints.isEmpty() && min >= this.mediaPositionParametersCheckpoints.getFirst().DxDJysLV5r) {
            this.mediaPositionParameters = this.mediaPositionParametersCheckpoints.remove();
        }
        C4247OooOoOO oooOoOO = this.mediaPositionParameters;
        long j2 = min - oooOoOO.DxDJysLV5r;
        if (oooOoOO.HISPj7KHQ7.equals(o00Ooo.o0000OOO)) {
            j = this.mediaPositionParameters.eyd3OXAZgV + j2;
        } else if (this.mediaPositionParametersCheckpoints.isEmpty()) {
            j = ((C4245OooOoO) this.audioProcessorChain).DxDJysLV5r(j2) + this.mediaPositionParameters.eyd3OXAZgV;
        } else {
            C4247OooOoOO first = this.mediaPositionParametersCheckpoints.getFirst();
            j = first.eyd3OXAZgV - C4650Oooo0o0.OooO0oo(first.DxDJysLV5r - min, this.mediaPositionParameters.HISPj7KHQ7.o0000OO0);
        }
        return ((((C4245OooOoO) this.audioProcessorChain).BsUTWEAMAI() * 1000000) / ((long) this.configuration.BsUTWEAMAI)) + j;
    }

    public final int OooO0oO(Oooo000 oooo000) {
        if (!MimeTypes.AUDIO_RAW.equals(oooo000.o0000oO0)) {
            return ((this.offloadDisabledUntilNextConfiguration || !Oooo0O0(oooo000, this.audioAttributes)) && this.audioCapabilities.eyd3OXAZgV(oooo000) == null) ? 0 : 2;
        }
        int i = oooo000.o000O0Oo;
        if (C4650Oooo0o0.OooOOo(i)) {
            return (i == 2 || (this.enableFloatOutput && i == 4)) ? 2 : 1;
        }
        C4632OooOOOo.R7N8DF4OVS(TAG, "Invalid PCM encoding: " + i);
        return 0;
    }

    public final C4247OooOoOO OooO0oo() {
        C4247OooOoOO oooOoOO = this.afterDrainParameters;
        return oooOoOO != null ? oooOoOO : !this.mediaPositionParametersCheckpoints.isEmpty() ? this.mediaPositionParametersCheckpoints.getLast() : this.mediaPositionParameters;
    }

    public final long OooOO0() {
        C4246OooOoO0 oooOoO0 = this.configuration;
        return oooOoO0.eyd3OXAZgV == 0 ? this.submittedPcmBytes / ((long) oooOoO0.Wja3o2vx62) : this.submittedEncodedFrames;
    }

    public final long OooOO0O() {
        C4246OooOoO0 oooOoO0 = this.configuration;
        return oooOoO0.eyd3OXAZgV == 0 ? this.writtenPcmBytes / ((long) oooOoO0.DxDJysLV5r) : this.writtenEncodedFrames;
    }

    public final boolean OooOO0o(ByteBuffer byteBuffer, long j, int i) {
        int i2;
        byte b2;
        int i3;
        byte b3;
        byte b4;
        int i4;
        ByteBuffer byteBuffer2 = byteBuffer;
        long j2 = j;
        int i5 = i;
        ByteBuffer byteBuffer3 = this.inputBuffer;
        C3607eyd3OXAZgV.OooO00o(byteBuffer3 == null || byteBuffer2 == byteBuffer3);
        if (this.pendingConfiguration != null) {
            if (!OooO00o()) {
                return false;
            }
            C4246OooOoO0 oooOoO0 = this.pendingConfiguration;
            C4246OooOoO0 oooOoO02 = this.configuration;
            oooOoO0.getClass();
            if (oooOoO02.eyd3OXAZgV == oooOoO0.eyd3OXAZgV && oooOoO02.cWbN6pumKk == oooOoO0.cWbN6pumKk && oooOoO02.BsUTWEAMAI == oooOoO0.BsUTWEAMAI && oooOoO02.R7N8DF4OVS == oooOoO0.R7N8DF4OVS && oooOoO02.DxDJysLV5r == oooOoO0.DxDJysLV5r) {
                this.configuration = this.pendingConfiguration;
                this.pendingConfiguration = null;
                if (OooOOo(this.audioTrack) && this.offloadMode != 3) {
                    if (this.audioTrack.getPlayState() == 3) {
                        this.audioTrack.setOffloadEndOfStream();
                    }
                    AudioTrack audioTrack2 = this.audioTrack;
                    Oooo000 oooo000 = this.configuration.HISPj7KHQ7;
                    audioTrack2.setOffloadDelayPadding(oooo000.o000OO0O, oooo000.o000O0O0);
                    this.isWaitingForOffloadEndOfStreamHandled = true;
                }
            } else {
                if (!this.stoppedAudioTrack) {
                    this.stoppedAudioTrack = true;
                    this.audioTrackPositionTracker.DxDJysLV5r(OooOO0O());
                    this.audioTrack.stop();
                    this.bytesUntilNextAvSync = 0;
                }
                if (OooOOO()) {
                    return false;
                }
                OooO0Oo();
            }
            R7N8DF4OVS(j2);
        }
        if (!OooOOOo()) {
            try {
                if (!OooOOOO()) {
                    return false;
                }
            } catch (AudioSink$InitializationException e) {
                AudioSink$InitializationException audioSink$InitializationException = e;
                if (!audioSink$InitializationException.isRecoverable) {
                    this.initializationExceptionPendingExceptionHolder.Wja3o2vx62(audioSink$InitializationException);
                    return false;
                }
                throw audioSink$InitializationException;
            }
        }
        this.initializationExceptionPendingExceptionHolder.HISPj7KHQ7();
        if (this.startMediaTimeUsNeedsInit) {
            this.startMediaTimeUs = Math.max(0, j2);
            this.startMediaTimeUsNeedsSync = false;
            this.startMediaTimeUsNeedsInit = false;
            if (this.enableAudioTrackPlaybackParams && C4650Oooo0o0.HISPj7KHQ7 >= 23) {
                OooOoo0(this.audioTrackPlaybackParameters);
            }
            R7N8DF4OVS(j2);
            if (this.playing) {
                OooOo00();
            }
        }
        if (!this.audioTrackPositionTracker.SJowARcXwM(OooOO0O())) {
            return false;
        }
        if (this.inputBuffer == null) {
            C3607eyd3OXAZgV.OooO00o(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            C4246OooOoO0 oooOoO03 = this.configuration;
            if (oooOoO03.eyd3OXAZgV != 0 && this.framesPerEncodedSample == 0) {
                int i6 = oooOoO03.cWbN6pumKk;
                int i7 = 1024;
                switch (i6) {
                    case 5:
                    case 6:
                    case 18:
                        i7 = C4268eyd3OXAZgV.eyd3OXAZgV(byteBuffer);
                        break;
                    case 7:
                    case 8:
                        int position = byteBuffer.position();
                        byte b5 = byteBuffer2.get(position);
                        if (b5 != -2) {
                            if (b5 == -1) {
                                i3 = (byteBuffer2.get(position + 4) & 7) << 4;
                                b4 = byteBuffer2.get(position + 7);
                            } else if (b5 != 31) {
                                i2 = (byteBuffer2.get(position + 4) & 1) << 6;
                                b2 = byteBuffer2.get(position + 5);
                            } else {
                                i3 = (byteBuffer2.get(position + 5) & 7) << 4;
                                b4 = byteBuffer2.get(position + 6);
                            }
                            b3 = b4 & 60;
                            i7 = (((b3 >> 2) | i3) + 1) * 32;
                            break;
                        } else {
                            i2 = (byteBuffer2.get(position + 5) & 1) << 6;
                            b2 = byteBuffer2.get(position + 4);
                        }
                        b3 = b2 & 252;
                        i7 = (((b3 >> 2) | i3) + 1) * 32;
                    case 9:
                        int position2 = byteBuffer.position();
                        int i8 = C4650Oooo0o0.HISPj7KHQ7;
                        int i9 = byteBuffer2.getInt(position2);
                        if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                            i9 = Integer.reverseBytes(i9);
                        }
                        i7 = C4258Oooo0o0.OyIbF7L6XB(i9);
                        if (i7 == -1) {
                            throw new IllegalArgumentException();
                        }
                        break;
                    case 10:
                    case 16:
                        break;
                    case 11:
                    case 12:
                        i7 = 2048;
                        break;
                    case 14:
                        int position3 = byteBuffer.position();
                        int limit = byteBuffer.limit() - 10;
                        int i10 = position3;
                        while (true) {
                            if (i10 <= limit) {
                                int i11 = C4650Oooo0o0.HISPj7KHQ7;
                                int i12 = byteBuffer2.getInt(i10 + 4);
                                if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                    i12 = Integer.reverseBytes(i12);
                                }
                                if ((i12 & -2) == -126718022) {
                                    i4 = i10 - position3;
                                } else {
                                    i10++;
                                }
                            } else {
                                i4 = -1;
                            }
                        }
                        if (i4 != -1) {
                            i7 = (40 << ((byteBuffer2.get((byteBuffer.position() + i4) + ((byteBuffer2.get((byteBuffer.position() + i4) + 7) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                            break;
                        } else {
                            i7 = 0;
                            break;
                        }
                    case 15:
                        i7 = 512;
                        break;
                    case 17:
                        byte[] bArr = new byte[16];
                        int position4 = byteBuffer.position();
                        byteBuffer2.get(bArr);
                        byteBuffer2.position(position4);
                        i7 = C4227DxDJysLV5r.Wja3o2vx62(new C4641OooOoOO(bArr, 16)).eyd3OXAZgV;
                        break;
                    default:
                        throw new IllegalStateException(C2371HISPj7KHQ7.cWbN6pumKk(i6, "Unexpected audio encoding: "));
                }
                this.framesPerEncodedSample = i7;
                if (i7 == 0) {
                    return true;
                }
            }
            if (this.afterDrainParameters != null) {
                if (!OooO00o()) {
                    return false;
                }
                R7N8DF4OVS(j2);
                this.afterDrainParameters = null;
            }
            long OooOO0 = (((OooOO0() - this.trimmingAudioProcessor.SJowARcXwM()) * 1000000) / ((long) this.configuration.HISPj7KHQ7.o000O0)) + this.startMediaTimeUs;
            if (!this.startMediaTimeUsNeedsSync && Math.abs(OooOO0 - j2) > 200000) {
                OooOO0 oooOO0 = this.listener;
                AudioSink$UnexpectedDiscontinuityException audioSink$UnexpectedDiscontinuityException = new AudioSink$UnexpectedDiscontinuityException(j2, OooOO0);
                SJowARcXwM sJowARcXwM = (SJowARcXwM) oooOO0;
                sJowARcXwM.getClass();
                C4632OooOOOo.DxDJysLV5r("MediaCodecAudioRenderer", "Audio sink error", audioSink$UnexpectedDiscontinuityException);
                ((C4255Oooo0O0) sJowARcXwM.o0000OO).eventDispatcher.OooO0OO(audioSink$UnexpectedDiscontinuityException);
                this.startMediaTimeUsNeedsSync = true;
            }
            if (this.startMediaTimeUsNeedsSync) {
                if (!OooO00o()) {
                    return false;
                }
                long j3 = j2 - OooOO0;
                this.startMediaTimeUs += j3;
                this.startMediaTimeUsNeedsSync = false;
                R7N8DF4OVS(j2);
                OooOO0 oooOO02 = this.listener;
                if (!(oooOO02 == null || j3 == 0)) {
                    ((C4255Oooo0O0) ((SJowARcXwM) oooOO02).o0000OO).o000000o();
                }
            }
            if (this.configuration.eyd3OXAZgV == 0) {
                this.submittedPcmBytes += (long) byteBuffer.remaining();
            } else {
                this.submittedEncodedFrames = (((long) this.framesPerEncodedSample) * ((long) i5)) + this.submittedEncodedFrames;
            }
            this.inputBuffer = byteBuffer2;
            this.inputBufferAccessUnitCount = i5;
        }
        OooOo0O(j2);
        if (!this.inputBuffer.hasRemaining()) {
            this.inputBuffer = null;
            this.inputBufferAccessUnitCount = 0;
            return true;
        } else if (!this.audioTrackPositionTracker.cWbN6pumKk(OooOO0O())) {
            return false;
        } else {
            C4632OooOOOo.R7N8DF4OVS(TAG, "Resetting stalled audio track");
            OooO0Oo();
            return true;
        }
    }

    public final boolean OooOOO() {
        return OooOOOo() && this.audioTrackPositionTracker.BsUTWEAMAI(OooOO0O());
    }

    public final void OooOOO0() {
        this.startMediaTimeUsNeedsSync = true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x00d6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOOOO() {
        /*
            r17 = this;
            r1 = r17
            oOOO0O0O.o0Oo0Oo.R7N8DF4OVS r0 = r1.releasingConditionVariable
            boolean r0 = r0.DxDJysLV5r()
            r2 = 0
            if (r0 != 0) goto L_0x000c
            return r2
        L_0x000c:
            r3 = 1
            oOOO0O0O.o0OOo0Oo.OooOoO0 r0 = r1.configuration     // Catch:{ AudioSink$InitializationException -> 0x0017 }
            r0.getClass()     // Catch:{ AudioSink$InitializationException -> 0x0017 }
            android.media.AudioTrack r0 = r1.cWbN6pumKk(r0)     // Catch:{ AudioSink$InitializationException -> 0x0017 }
            goto L_0x0043
        L_0x0017:
            r0 = move-exception
            r4 = r0
            oOOO0O0O.o0OOo0Oo.OooOoO0 r0 = r1.configuration
            int r5 = r0.SJowARcXwM
            r6 = 1000000(0xf4240, float:1.401298E-39)
            if (r5 <= r6) goto L_0x00d0
            oOOO0O0O.o0OOo0Oo.OooOoO0 r5 = new oOOO0O0O.o0OOo0Oo.OooOoO0
            int r13 = r0.R7N8DF4OVS
            int r14 = r0.cWbN6pumKk
            oOOO0O0O.o0OOo0O.Oooo000 r8 = r0.HISPj7KHQ7
            int r9 = r0.Wja3o2vx62
            int r10 = r0.eyd3OXAZgV
            int r11 = r0.DxDJysLV5r
            int r12 = r0.BsUTWEAMAI
            r15 = 1000000(0xf4240, float:1.401298E-39)
            oOOO0O0O.o0OOo0Oo.OooO0Oo[] r0 = r0.OyIbF7L6XB
            r7 = r5
            r16 = r0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            android.media.AudioTrack r0 = r1.cWbN6pumKk(r5)     // Catch:{ AudioSink$InitializationException -> 0x00cc }
            r1.configuration = r5     // Catch:{ AudioSink$InitializationException -> 0x00cc }
        L_0x0043:
            r1.audioTrack = r0
            boolean r0 = OooOOo(r0)
            if (r0 == 0) goto L_0x006f
            android.media.AudioTrack r0 = r1.audioTrack
            oOOO0O0O.o0OOo0Oo.OooOoo r4 = r1.offloadStreamEventCallbackV29
            if (r4 != 0) goto L_0x0058
            oOOO0O0O.o0OOo0Oo.OooOoo r4 = new oOOO0O0O.o0OOo0Oo.OooOoo
            r4.<init>(r1)
            r1.offloadStreamEventCallbackV29 = r4
        L_0x0058:
            oOOO0O0O.o0OOo0Oo.OooOoo r4 = r1.offloadStreamEventCallbackV29
            r4.HISPj7KHQ7(r0)
            int r0 = r1.offloadMode
            r4 = 3
            if (r0 == r4) goto L_0x006f
            android.media.AudioTrack r0 = r1.audioTrack
            oOOO0O0O.o0OOo0Oo.OooOoO0 r4 = r1.configuration
            oOOO0O0O.o0OOo0O.Oooo000 r4 = r4.HISPj7KHQ7
            int r5 = r4.o000OO0O
            int r4 = r4.o000O0O0
            r0.setOffloadDelayPadding(r5, r4)
        L_0x006f:
            int r0 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r4 = 31
            if (r0 < r4) goto L_0x007e
            oOOO0O0O.o0OOo0OO.OooO0oo r4 = r1.playerId
            if (r4 == 0) goto L_0x007e
            android.media.AudioTrack r5 = r1.audioTrack
            oOOO0O0O.o0OOo0Oo.C4242OooOo0.HISPj7KHQ7(r5, r4)
        L_0x007e:
            android.media.AudioTrack r4 = r1.audioTrack
            int r4 = r4.getAudioSessionId()
            r1.audioSessionId = r4
            oOOO0O0O.o0OOo0Oo.OooOOOO r5 = r1.audioTrackPositionTracker
            android.media.AudioTrack r6 = r1.audioTrack
            oOOO0O0O.o0OOo0Oo.OooOoO0 r4 = r1.configuration
            int r7 = r4.eyd3OXAZgV
            r8 = 2
            if (r7 != r8) goto L_0x0093
            r7 = r3
            goto L_0x0094
        L_0x0093:
            r7 = r2
        L_0x0094:
            int r9 = r4.DxDJysLV5r
            int r10 = r4.SJowARcXwM
            int r8 = r4.cWbN6pumKk
            r5.OooO0O0(r6, r7, r8, r9, r10)
            boolean r2 = r17.OooOOOo()
            if (r2 != 0) goto L_0x00a4
            goto L_0x00b7
        L_0x00a4:
            r2 = 21
            if (r0 < r2) goto L_0x00b0
            android.media.AudioTrack r2 = r1.audioTrack
            float r4 = r1.volume
            r2.setVolume(r4)
            goto L_0x00b7
        L_0x00b0:
            android.media.AudioTrack r2 = r1.audioTrack
            float r4 = r1.volume
            r2.setStereoVolume(r4, r4)
        L_0x00b7:
            oOOO0O0O.o0OOo0Oo.OooOOOo r2 = r1.auxEffectInfo
            r2.getClass()
            oOOO0O0O.o0OOo0Oo.OooOo0O r2 = r1.preferredDevice
            if (r2 == 0) goto L_0x00c9
            r4 = 23
            if (r0 < r4) goto L_0x00c9
            android.media.AudioTrack r0 = r1.audioTrack
            oOOO0O0O.o0OOo0Oo.OooOo00.HISPj7KHQ7(r0, r2)
        L_0x00c9:
            r1.startMediaTimeUsNeedsInit = r3
            return r3
        L_0x00cc:
            r0 = move-exception
            r4.addSuppressed(r0)
        L_0x00d0:
            oOOO0O0O.o0OOo0Oo.OooOoO0 r0 = r1.configuration
            int r0 = r0.eyd3OXAZgV
            if (r0 != r3) goto L_0x00d8
            r1.offloadDisabledUntilNextConfiguration = r3
        L_0x00d8:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0Oo.C4250OooOooO.OooOOOO():boolean");
    }

    public final boolean OooOOOo() {
        return this.audioTrack != null;
    }

    public final boolean OooOOo0() {
        return !OooOOOo() || (this.handledEndOfStream && !OooOOO());
    }

    public final void OooOOoo() {
        this.playing = false;
        if (OooOOOo() && this.audioTrackPositionTracker.OyIbF7L6XB()) {
            this.audioTrack.pause();
        }
    }

    public final void OooOo() {
        this.submittedPcmBytes = 0;
        this.submittedEncodedFrames = 0;
        this.writtenPcmBytes = 0;
        this.writtenEncodedFrames = 0;
        int i = 0;
        this.isWaitingForOffloadEndOfStreamHandled = false;
        this.framesPerEncodedSample = 0;
        this.mediaPositionParameters = new C4247OooOoOO(OooO0oo().HISPj7KHQ7, OooO0oo().Wja3o2vx62, 0, 0);
        this.startMediaTimeUs = 0;
        this.afterDrainParameters = null;
        this.mediaPositionParametersCheckpoints.clear();
        this.inputBuffer = null;
        this.inputBufferAccessUnitCount = 0;
        this.outputBuffer = null;
        this.stoppedAudioTrack = false;
        this.handledEndOfStream = false;
        this.drainingAudioProcessorIndex = -1;
        this.avSyncHeader = null;
        this.bytesUntilNextAvSync = 0;
        this.trimmingAudioProcessor.OyIbF7L6XB();
        while (true) {
            C4232OooO0Oo[] oooO0OoArr = this.activeAudioProcessors;
            if (i < oooO0OoArr.length) {
                C4232OooO0Oo oooO0Oo = oooO0OoArr[i];
                oooO0Oo.flush();
                this.outputBuffers[i] = oooO0Oo.getOutput();
                i++;
            } else {
                return;
            }
        }
    }

    public final void OooOo0() {
        if (!this.handledEndOfStream && OooOOOo() && OooO00o()) {
            if (!this.stoppedAudioTrack) {
                this.stoppedAudioTrack = true;
                this.audioTrackPositionTracker.DxDJysLV5r(OooOO0O());
                this.audioTrack.stop();
                this.bytesUntilNextAvSync = 0;
            }
            this.handledEndOfStream = true;
        }
    }

    public final void OooOo00() {
        this.playing = true;
        if (OooOOOo()) {
            this.audioTrackPositionTracker.OooO0Oo();
            this.audioTrack.play();
        }
    }

    public final void OooOo0O(long j) {
        ByteBuffer byteBuffer;
        int length = this.activeAudioProcessors.length;
        int i = length;
        while (i >= 0) {
            if (i > 0) {
                byteBuffer = this.outputBuffers[i - 1];
            } else {
                byteBuffer = this.inputBuffer;
                if (byteBuffer == null) {
                    byteBuffer = C4232OooO0Oo.HISPj7KHQ7;
                }
            }
            if (i == length) {
                Oooo0OO(byteBuffer, j);
            } else {
                C4232OooO0Oo oooO0Oo = this.activeAudioProcessors[i];
                if (i > this.drainingAudioProcessorIndex) {
                    oooO0Oo.queueInput(byteBuffer);
                }
                ByteBuffer output = oooO0Oo.getOutput();
                this.outputBuffers[i] = output;
                if (output.hasRemaining()) {
                    i++;
                }
            }
            if (!byteBuffer.hasRemaining()) {
                i--;
            } else {
                return;
            }
        }
    }

    public final void OooOo0o() {
        OooO0Oo();
        for (C4232OooO0Oo reset : this.toIntPcmAvailableAudioProcessors) {
            reset.reset();
        }
        for (C4232OooO0Oo reset2 : this.toFloatPcmAvailableAudioProcessors) {
            reset2.reset();
        }
        this.playing = false;
        this.offloadDisabledUntilNextConfiguration = false;
    }

    public final void OooOoO(o00Ooo o00ooo, boolean z) {
        C4247OooOoOO OooO0oo = OooO0oo();
        if (!o00ooo.equals(OooO0oo.HISPj7KHQ7) || z != OooO0oo.Wja3o2vx62) {
            C4247OooOoOO oooOoOO = new C4247OooOoOO(o00ooo, z, C.TIME_UNSET, C.TIME_UNSET);
            if (OooOOOo()) {
                this.afterDrainParameters = oooOoOO;
            } else {
                this.mediaPositionParameters = oooOoOO;
            }
        }
    }

    public final void OooOoO0(C4263OyIbF7L6XB oyIbF7L6XB) {
        if (!this.audioAttributes.equals(oyIbF7L6XB)) {
            this.audioAttributes = oyIbF7L6XB;
            if (!this.tunneling) {
                OooO0Oo();
            }
        }
    }

    public final void OooOoOO(int i) {
        if (this.audioSessionId != i) {
            this.audioSessionId = i;
            this.externalAudioSessionIdProvided = i != 0;
            OooO0Oo();
        }
    }

    public final void OooOoo(C4238OooOOOo oooOOOo) {
        if (!this.auxEffectInfo.equals(oooOOOo)) {
            oooOOOo.getClass();
            if (this.audioTrack != null) {
                this.auxEffectInfo.getClass();
            }
            this.auxEffectInfo = oooOOOo;
        }
    }

    public final void OooOoo0(o00Ooo o00ooo) {
        if (OooOOOo()) {
            try {
                this.audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(o00ooo.o0000OO0).setPitch(o00ooo.o0000OO).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e) {
                C4632OooOOOo.cWbN6pumKk(TAG, "Failed to set playback params", e);
            }
            o00ooo = new o00Ooo(this.audioTrack.getPlaybackParams().getSpeed(), this.audioTrack.getPlaybackParams().getPitch());
            this.audioTrackPositionTracker.OooO0OO(o00ooo.o0000OO0);
        }
        this.audioTrackPlaybackParameters = o00ooo;
    }

    public final void OooOooO(SJowARcXwM sJowARcXwM) {
        this.listener = sJowARcXwM;
    }

    public final void OooOooo(o00Ooo o00ooo) {
        o00Ooo o00ooo2 = new o00Ooo(C4650Oooo0o0.SJowARcXwM(o00ooo.o0000OO0, 0.1f, 8.0f), C4650Oooo0o0.SJowARcXwM(o00ooo.o0000OO, 0.1f, 8.0f));
        if (!this.enableAudioTrackPlaybackParams || C4650Oooo0o0.HISPj7KHQ7 < 23) {
            OooOoO(o00ooo2, OooO0oo().Wja3o2vx62);
        } else {
            OooOoo0(o00ooo2);
        }
    }

    public final boolean Oooo0() {
        if (!this.tunneling && MimeTypes.AUDIO_RAW.equals(this.configuration.HISPj7KHQ7.o0000oO0)) {
            int i = this.configuration.HISPj7KHQ7.o000O0Oo;
            if (this.enableFloatOutput) {
                int i2 = C4650Oooo0o0.HISPj7KHQ7;
                if (i == 536870912 || i == 805306368 || i == 4) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public final void Oooo000(C4223OooO0oo oooO0oo) {
        this.playerId = oooO0oo;
    }

    public final void Oooo00O(AudioDeviceInfo audioDeviceInfo) {
        C4243OooOo0O oooOo0O = audioDeviceInfo == null ? null : new C4243OooOo0O(audioDeviceInfo);
        this.preferredDevice = oooOo0O;
        AudioTrack audioTrack2 = this.audioTrack;
        if (audioTrack2 != null) {
            OooOo00.HISPj7KHQ7(audioTrack2, oooOo0O);
        }
    }

    public final void Oooo00o(float f) {
        if (this.volume != f) {
            this.volume = f;
            if (OooOOOo()) {
                if (C4650Oooo0o0.HISPj7KHQ7 >= 21) {
                    this.audioTrack.setVolume(this.volume);
                    return;
                }
                AudioTrack audioTrack2 = this.audioTrack;
                float f2 = this.volume;
                audioTrack2.setStereoVolume(f2, f2);
            }
        }
    }

    public final boolean Oooo0O0(Oooo000 oooo000, C4263OyIbF7L6XB oyIbF7L6XB) {
        int OooO0o0;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        if (i < 29 || this.offloadMode == 0) {
            return false;
        }
        String str = oooo000.o0000oO0;
        str.getClass();
        int HISPj7KHQ7 = OooOo00.HISPj7KHQ7(str, oooo000.o0000o0O);
        if (HISPj7KHQ7 == 0 || (OooO0o0 = C4650Oooo0o0.OooO0o0(oooo000.o000O00O)) == 0) {
            return false;
        }
        AudioFormat OooO0o02 = OooO0o0(oooo000.o000O0, OooO0o0, HISPj7KHQ7);
        AudioAttributes audioAttributes2 = oyIbF7L6XB.HISPj7KHQ7().HISPj7KHQ7;
        int HISPj7KHQ72 = i >= 31 ? AudioManager.getPlaybackOffloadSupport(OooO0o02, audioAttributes2) : !AudioManager.isOffloadedPlaybackSupported(OooO0o02, audioAttributes2) ? 0 : (i != 30 || !C4650Oooo0o0.DxDJysLV5r.startsWith("Pixel")) ? 1 : 2;
        if (HISPj7KHQ72 == 0) {
            return false;
        }
        if (HISPj7KHQ72 == 1) {
            return !(oooo000.o000OO0O != 0 || oooo000.o000O0O0 != 0) || !(this.offloadMode == 1);
        } else if (HISPj7KHQ72 == 2) {
            return true;
        } else {
            throw new IllegalStateException();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00da, code lost:
        if (r15 < r14) goto L_0x006c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x013b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo0OO(java.nio.ByteBuffer r13, long r14) {
        /*
            r12 = this;
            boolean r0 = r13.hasRemaining()
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            java.nio.ByteBuffer r0 = r12.outputBuffer
            r1 = 21
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x0018
            if (r0 != r13) goto L_0x0013
            r0 = r2
            goto L_0x0014
        L_0x0013:
            r0 = r3
        L_0x0014:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO00o(r0)
            goto L_0x003b
        L_0x0018:
            r12.outputBuffer = r13
            int r0 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            if (r0 >= r1) goto L_0x003b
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
            int r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            if (r4 >= r1) goto L_0x006f
            oOOO0O0O.o0OOo0Oo.OooOOOO r14 = r12.audioTrackPositionTracker
            long r5 = r12.writtenPcmBytes
            int r14 = r14.HISPj7KHQ7(r5)
            if (r14 <= 0) goto L_0x006c
            int r14 = java.lang.Math.min(r0, r14)
            android.media.AudioTrack r15 = r12.audioTrack
            byte[] r1 = r12.preV21OutputBuffer
            int r5 = r12.preV21OutputBufferOffset
            int r14 = r15.write(r1, r5, r14)
            if (r14 <= 0) goto L_0x00f2
            int r15 = r12.preV21OutputBufferOffset
            int r15 = r15 + r14
            r12.preV21OutputBufferOffset = r15
            int r15 = r13.position()
            int r15 = r15 + r14
            r13.position(r15)
            goto L_0x00f2
        L_0x006c:
            r14 = r3
            goto L_0x00f2
        L_0x006f:
            boolean r1 = r12.tunneling
            if (r1 == 0) goto L_0x00ec
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r1 == 0) goto L_0x007e
            r1 = r2
            goto L_0x007f
        L_0x007e:
            r1 = r3
        L_0x007f:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0Oo(r1)
            android.media.AudioTrack r6 = r12.audioTrack
            r1 = 26
            r7 = 1000(0x3e8, double:4.94E-321)
            if (r4 < r1) goto L_0x0094
            r9 = 1
            long r10 = r14 * r7
            r7 = r13
            r8 = r0
            int r14 = r6.write(r7, r8, r9, r10)
            goto L_0x00f2
        L_0x0094:
            java.nio.ByteBuffer r1 = r12.avSyncHeader
            if (r1 != 0) goto L_0x00ad
            r1 = 16
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r1)
            r12.avSyncHeader = r1
            java.nio.ByteOrder r5 = java.nio.ByteOrder.BIG_ENDIAN
            r1.order(r5)
            java.nio.ByteBuffer r1 = r12.avSyncHeader
            r5 = 1431633921(0x55550001, float:1.46372496E13)
            r1.putInt(r5)
        L_0x00ad:
            int r1 = r12.bytesUntilNextAvSync
            if (r1 != 0) goto L_0x00c6
            java.nio.ByteBuffer r1 = r12.avSyncHeader
            r5 = 4
            r1.putInt(r5, r0)
            java.nio.ByteBuffer r1 = r12.avSyncHeader
            r5 = 8
            long r14 = r14 * r7
            r1.putLong(r5, r14)
            java.nio.ByteBuffer r14 = r12.avSyncHeader
            r14.position(r3)
            r12.bytesUntilNextAvSync = r0
        L_0x00c6:
            java.nio.ByteBuffer r14 = r12.avSyncHeader
            int r14 = r14.remaining()
            if (r14 <= 0) goto L_0x00dd
            java.nio.ByteBuffer r15 = r12.avSyncHeader
            int r15 = r6.write(r15, r14, r2)
            if (r15 >= 0) goto L_0x00da
            r12.bytesUntilNextAvSync = r3
            r14 = r15
            goto L_0x00f2
        L_0x00da:
            if (r15 >= r14) goto L_0x00dd
            goto L_0x006c
        L_0x00dd:
            int r14 = r6.write(r13, r0, r2)
            if (r14 >= 0) goto L_0x00e6
            r12.bytesUntilNextAvSync = r3
            goto L_0x00f2
        L_0x00e6:
            int r15 = r12.bytesUntilNextAvSync
            int r15 = r15 - r14
            r12.bytesUntilNextAvSync = r15
            goto L_0x00f2
        L_0x00ec:
            android.media.AudioTrack r14 = r12.audioTrack
            int r14 = r14.write(r13, r0, r2)
        L_0x00f2:
            long r5 = android.os.SystemClock.elapsedRealtime()
            r12.lastFeedElapsedRealtimeMs = r5
            r5 = 0
            if (r14 >= 0) goto L_0x013b
            r13 = 24
            if (r4 < r13) goto L_0x0103
            r13 = -6
            if (r14 == r13) goto L_0x0107
        L_0x0103:
            r13 = -32
            if (r14 != r13) goto L_0x010e
        L_0x0107:
            long r0 = r12.writtenEncodedFrames
            int r13 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r13 <= 0) goto L_0x010e
            goto L_0x010f
        L_0x010e:
            r2 = r3
        L_0x010f:
            com.google.android.exoplayer2.audio.AudioSink$WriteException r13 = new com.google.android.exoplayer2.audio.AudioSink$WriteException
            oOOO0O0O.o0OOo0Oo.OooOoO0 r15 = r12.configuration
            oOOO0O0O.o0OOo0O.Oooo000 r15 = r15.HISPj7KHQ7
            r13.<init>(r14, r15, r2)
            oOOO0O0O.o0OOo0Oo.OooOO0 r14 = r12.listener
            if (r14 == 0) goto L_0x0130
            oOOO0O0O.o0OO.SJowARcXwM r14 = (oOOO0O0O.o0OO.SJowARcXwM) r14
            java.lang.String r15 = "MediaCodecAudioRenderer"
            java.lang.String r0 = "Audio sink error"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.DxDJysLV5r(r15, r0, r13)
            java.lang.Object r14 = r14.o0000OO
            oOOO0O0O.o0OOo0Oo.Oooo0O0 r14 = (oOOO0O0O.o0OOo0Oo.C4255Oooo0O0) r14
            oOOO0O0O.o0OOo0Oo.OooO0oo r14 = r14.eventDispatcher
            r14.OooO0OO(r13)
        L_0x0130:
            boolean r14 = r13.isRecoverable
            if (r14 != 0) goto L_0x013a
            oOOO0O0O.o0OOo0Oo.OooOoo0 r14 = r12.writeExceptionPendingExceptionHolder
            r14.Wja3o2vx62(r13)
            return
        L_0x013a:
            throw r13
        L_0x013b:
            oOOO0O0O.o0OOo0Oo.OooOoo0 r15 = r12.writeExceptionPendingExceptionHolder
            r15.HISPj7KHQ7()
            android.media.AudioTrack r15 = r12.audioTrack
            boolean r15 = OooOOo(r15)
            if (r15 == 0) goto L_0x0175
            long r7 = r12.writtenEncodedFrames
            int r15 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r15 <= 0) goto L_0x0150
            r12.isWaitingForOffloadEndOfStreamHandled = r3
        L_0x0150:
            boolean r15 = r12.playing
            if (r15 == 0) goto L_0x0175
            oOOO0O0O.o0OOo0Oo.OooOO0 r15 = r12.listener
            if (r15 == 0) goto L_0x0175
            if (r14 >= r0) goto L_0x0175
            boolean r1 = r12.isWaitingForOffloadEndOfStreamHandled
            if (r1 != 0) goto L_0x0175
            oOOO0O0O.o0OO.SJowARcXwM r15 = (oOOO0O0O.o0OO.SJowARcXwM) r15
            java.lang.Object r15 = r15.o0000OO
            oOOO0O0O.o0OOo0Oo.Oooo0O0 r15 = (oOOO0O0O.o0OOo0Oo.C4255Oooo0O0) r15
            oOOO0O0O.o0OOo0O.oo0o0Oo r1 = r15.wakeupListener
            if (r1 == 0) goto L_0x0175
            oOOO0O0O.o0OOo0O.oo0o0Oo r15 = r15.wakeupListener
            oOOO0O0O.o0OOo0O.OooOo r15 = (oOOO0O0O.o0OOo0O.OooOo) r15
            com.google.android.exoplayer2.HISPj7KHQ7 r15 = r15.HISPj7KHQ7
            r15.requestForRendererSleep = true
        L_0x0175:
            oOOO0O0O.o0OOo0Oo.OooOoO0 r15 = r12.configuration
            int r15 = r15.eyd3OXAZgV
            if (r15 != 0) goto L_0x0181
            long r4 = r12.writtenPcmBytes
            long r6 = (long) r14
            long r4 = r4 + r6
            r12.writtenPcmBytes = r4
        L_0x0181:
            if (r14 != r0) goto L_0x019d
            if (r15 == 0) goto L_0x019a
            java.nio.ByteBuffer r14 = r12.inputBuffer
            if (r13 != r14) goto L_0x018a
            goto L_0x018b
        L_0x018a:
            r2 = r3
        L_0x018b:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0Oo(r2)
            long r13 = r12.writtenEncodedFrames
            int r15 = r12.framesPerEncodedSample
            long r0 = (long) r15
            int r15 = r12.inputBufferAccessUnitCount
            long r2 = (long) r15
            long r0 = r0 * r2
            long r0 = r0 + r13
            r12.writtenEncodedFrames = r0
        L_0x019a:
            r13 = 0
            r12.outputBuffer = r13
        L_0x019d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0Oo.C4250OooOooO.Oooo0OO(java.nio.ByteBuffer, long):void");
    }

    public final void OyIbF7L6XB() {
        if (this.tunneling) {
            this.tunneling = false;
            OooO0Oo();
        }
    }

    public final void R7N8DF4OVS(long j) {
        o00Ooo o00ooo;
        boolean z;
        if (Oooo0()) {
            C4234OooO0o0 oooO0o0 = this.audioProcessorChain;
            o00ooo = OooO0oo().HISPj7KHQ7;
            ((C4245OooOoO) oooO0o0).HISPj7KHQ7(o00ooo);
        } else {
            o00ooo = o00Ooo.o0000OOO;
        }
        o00Ooo o00ooo2 = o00ooo;
        int i = 0;
        if (Oooo0()) {
            C4234OooO0o0 oooO0o02 = this.audioProcessorChain;
            boolean z2 = OooO0oo().Wja3o2vx62;
            ((C4245OooOoO) oooO0o02).Wja3o2vx62(z2);
            z = z2;
        } else {
            z = false;
        }
        this.mediaPositionParametersCheckpoints.add(new C4247OooOoOO(o00ooo2, z, Math.max(0, j), (OooOO0O() * 1000000) / ((long) this.configuration.BsUTWEAMAI)));
        C4232OooO0Oo[] oooO0OoArr = this.configuration.OyIbF7L6XB;
        ArrayList arrayList = new ArrayList();
        for (C4232OooO0Oo oooO0Oo : oooO0OoArr) {
            if (oooO0Oo.isActive()) {
                arrayList.add(oooO0Oo);
            } else {
                oooO0Oo.flush();
            }
        }
        int size = arrayList.size();
        this.activeAudioProcessors = (C4232OooO0Oo[]) arrayList.toArray(new C4232OooO0Oo[size]);
        this.outputBuffers = new ByteBuffer[size];
        while (true) {
            C4232OooO0Oo[] oooO0OoArr2 = this.activeAudioProcessors;
            if (i >= oooO0OoArr2.length) {
                break;
            }
            C4232OooO0Oo oooO0Oo2 = oooO0OoArr2[i];
            oooO0Oo2.flush();
            this.outputBuffers[i] = oooO0Oo2.getOutput();
            i++;
        }
        OooOO0 oooOO0 = this.listener;
        if (oooOO0 != null) {
            ((C4255Oooo0O0) ((SJowARcXwM) oooOO0).o0000OO).eventDispatcher.OooOO0(z);
        }
    }

    public final void SJowARcXwM(Oooo000 oooo000, int[] iArr) {
        C4232OooO0Oo[] oooO0OoArr;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        C4232OooO0Oo[] oooO0OoArr2;
        int i7;
        int i8;
        int i9;
        int i10;
        int intValue;
        int intValue2;
        int[] iArr2;
        Oooo000 oooo0002 = oooo000;
        boolean equals = MimeTypes.AUDIO_RAW.equals(oooo0002.o0000oO0);
        int i11 = oooo0002.o000O0;
        int i12 = oooo0002.o000O00O;
        if (equals) {
            int i13 = oooo0002.o000O0Oo;
            C3607eyd3OXAZgV.OooO00o(C4650Oooo0o0.OooOOo(i13));
            int OooOO0 = C4650Oooo0o0.OooOO0(i13, i12);
            C4232OooO0Oo[] oooO0OoArr3 = (!this.enableFloatOutput || !(i13 == 536870912 || i13 == 805306368 || i13 == 4)) ? this.toIntPcmAvailableAudioProcessors : this.toFloatPcmAvailableAudioProcessors;
            this.trimmingAudioProcessor.OooO00o(oooo0002.o000OO0O, oooo0002.o000O0O0);
            if (C4650Oooo0o0.HISPj7KHQ7 < 21 && i12 == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i14 = 0; i14 < 6; i14++) {
                    iArr2[i14] = i14;
                }
            } else {
                iArr2 = iArr;
            }
            this.channelMappingAudioProcessor.SJowARcXwM(iArr2);
            C4231OooO0OO oooO0OO = new C4231OooO0OO(i11, i12, i13);
            int length = oooO0OoArr3.length;
            int i15 = 0;
            while (i15 < length) {
                C4232OooO0Oo oooO0Oo = oooO0OoArr3[i15];
                try {
                    C4231OooO0OO HISPj7KHQ7 = oooO0Oo.HISPj7KHQ7(oooO0OO);
                    if (oooO0Oo.isActive()) {
                        oooO0OO = HISPj7KHQ7;
                    }
                    i15++;
                } catch (AudioProcessor$UnhandledAudioFormatException e) {
                    throw new AudioSink$ConfigurationException((Throwable) e, oooo0002);
                }
            }
            int i16 = oooO0OO.eyd3OXAZgV;
            int i17 = oooO0OO.Wja3o2vx62;
            int OooO0o0 = C4650Oooo0o0.OooO0o0(i17);
            i5 = C4650Oooo0o0.OooOO0(i16, i17);
            oooO0OoArr = oooO0OoArr3;
            i2 = OooOO0;
            i3 = OooO0o0;
            i4 = oooO0OO.HISPj7KHQ7;
            i = i16;
            i6 = 0;
        } else {
            C4232OooO0Oo[] oooO0OoArr4 = new C4232OooO0Oo[0];
            i2 = -1;
            if (Oooo0O0(oooo0002, this.audioAttributes)) {
                String str = oooo0002.o0000oO0;
                str.getClass();
                intValue = OooOo00.HISPj7KHQ7(str, oooo0002.o0000o0O);
                intValue2 = C4650Oooo0o0.OooO0o0(i12);
                oooO0OoArr = oooO0OoArr4;
                i6 = 1;
            } else {
                Pair eyd3OXAZgV = this.audioCapabilities.eyd3OXAZgV(oooo0002);
                if (eyd3OXAZgV != null) {
                    intValue = ((Integer) eyd3OXAZgV.first).intValue();
                    intValue2 = ((Integer) eyd3OXAZgV.second).intValue();
                    oooO0OoArr = oooO0OoArr4;
                    i6 = 2;
                } else {
                    Oooo000 oooo0003 = oooo0002;
                    throw new AudioSink$ConfigurationException("Unable to configure passthrough for: " + oooo0003, oooo0003);
                }
            }
            i = intValue;
            i3 = intValue2;
            i4 = i11;
            i5 = -1;
        }
        if (i == 0) {
            Oooo000 oooo0004 = oooo0002;
            throw new AudioSink$ConfigurationException("Invalid output encoding (mode=" + i6 + ") for: " + oooo0004, oooo0004);
        } else if (i3 != 0) {
            C4244OooOo0o oooOo0o = this.audioTrackBufferSizeProvider;
            int minBufferSize = AudioTrack.getMinBufferSize(i4, i3, i);
            C3607eyd3OXAZgV.OooO0Oo(minBufferSize != -2);
            double d = this.enableAudioTrackPlaybackParams ? 8.0d : 1.0d;
            Oooo000 oooo0005 = (Oooo000) oooOo0o;
            oooo0005.getClass();
            if (i6 == 0) {
                oooO0OoArr2 = oooO0OoArr;
                i9 = i;
                long j = (long) i4;
                i8 = i4;
                i7 = i3;
                long j2 = (long) i5;
                i10 = C4650Oooo0o0.OyIbF7L6XB(oooo0005.DxDJysLV5r * minBufferSize, HISPj7KHQ7.Wja3o2vx62(((((long) oooo0005.Wja3o2vx62) * j) * j2) / 1000000), HISPj7KHQ7.Wja3o2vx62(((((long) oooo0005.eyd3OXAZgV) * j) * j2) / 1000000));
            } else if (i6 == 1) {
                oooO0OoArr2 = oooO0OoArr;
                i10 = HISPj7KHQ7.Wja3o2vx62((((long) oooo0005.R7N8DF4OVS) * ((long) Oooo000.HISPj7KHQ7(i))) / 1000000);
                i8 = i4;
                i7 = i3;
                i9 = i;
            } else if (i6 == 2) {
                int i18 = oooo0005.BsUTWEAMAI;
                if (i == 5) {
                    i18 *= oooo0005.cWbN6pumKk;
                }
                i10 = HISPj7KHQ7.Wja3o2vx62((((long) i18) * ((long) Oooo000.HISPj7KHQ7(i))) / 1000000);
                i8 = i4;
                i7 = i3;
                i9 = i;
                oooO0OoArr2 = oooO0OoArr;
            } else {
                throw new IllegalArgumentException();
            }
            this.offloadDisabledUntilNextConfiguration = false;
            C4246OooOoO0 oooOoO0 = new C4246OooOoO0(oooo000, i2, i6, i5, i8, i7, i9, (((Math.max(minBufferSize, (int) (((double) i10) * d)) + i5) - 1) / i5) * i5, oooO0OoArr2);
            if (OooOOOo()) {
                this.pendingConfiguration = oooOoO0;
            } else {
                this.configuration = oooOoO0;
            }
        } else {
            StringBuilder sb = new StringBuilder("Invalid output channel config (mode=");
            sb.append(i6);
            sb.append(") for: ");
            Oooo000 oooo0006 = oooo000;
            sb.append(oooo0006);
            throw new AudioSink$ConfigurationException(sb.toString(), oooo0006);
        }
    }

    public final AudioTrack cWbN6pumKk(C4246OooOoO0 oooOoO0) {
        try {
            AudioTrack HISPj7KHQ7 = oooOoO0.HISPj7KHQ7(this.tunneling, this.audioAttributes, this.audioSessionId);
            if (this.audioOffloadListener != null) {
                OooOOo(HISPj7KHQ7);
            }
            return HISPj7KHQ7;
        } catch (AudioSink$InitializationException e) {
            OooOO0 oooOO0 = this.listener;
            if (oooOO0 != null) {
                C4632OooOOOo.DxDJysLV5r("MediaCodecAudioRenderer", "Audio sink error", e);
                ((C4255Oooo0O0) ((SJowARcXwM) oooOO0).o0000OO).eventDispatcher.OooO0OO(e);
            }
            throw e;
        }
    }
}
