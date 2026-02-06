package oOOO0O0O.o0OOoo0O;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer$InsufficientCapacityException;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer$DecoderInitializationException;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4168Oooo00O;
import oOOO0O0O.o0OOo0O.C4197SJowARcXwM;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0o.C4275OooO0OO;
import oOOO0O0O.o0OOo0o.C4277OooO0o;
import oOOO0O0O.o0OOo0o.C4290OooOOoo;
import oOOO0O0O.o0OOo0o0.C4304R7N8DF4OVS;
import oOOO0O0O.o0OOo0o0.C4305Wja3o2vx62;
import oOOO0O0O.o0OOo0o0.C4306cWbN6pumKk;
import oOOO0O0O.o0OOo0o0.OooO00o;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4648Oooo0O0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoo0O.OooO0oO  reason: case insensitive filesystem */
public abstract class C4478OooO0oO extends C4197SJowARcXwM {
    private static final byte[] ADAPTATION_WORKAROUND_BUFFER = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    private static final int ADAPTATION_WORKAROUND_MODE_ALWAYS = 2;
    private static final int ADAPTATION_WORKAROUND_MODE_NEVER = 0;
    private static final int ADAPTATION_WORKAROUND_MODE_SAME_RESOLUTION = 1;
    private static final int ADAPTATION_WORKAROUND_SLICE_WIDTH_HEIGHT = 32;
    private static final int DRAIN_ACTION_FLUSH = 1;
    private static final int DRAIN_ACTION_FLUSH_AND_UPDATE_DRM_SESSION = 2;
    private static final int DRAIN_ACTION_NONE = 0;
    private static final int DRAIN_ACTION_REINITIALIZE = 3;
    private static final int DRAIN_STATE_NONE = 0;
    private static final int DRAIN_STATE_SIGNAL_END_OF_STREAM = 1;
    private static final int DRAIN_STATE_WAIT_END_OF_STREAM = 2;
    private static final long MAX_CODEC_HOTSWAP_TIME_MS = 1000;
    private static final int MAX_PENDING_OUTPUT_STREAM_OFFSET_COUNT = 10;
    private static final int RECONFIGURATION_STATE_NONE = 0;
    private static final int RECONFIGURATION_STATE_QUEUE_PENDING = 2;
    private static final int RECONFIGURATION_STATE_WRITE_PENDING = 1;
    private static final String TAG = "MediaCodecRenderer";
    private final float assumedMinimumCodecOperatingRate;
    @Nullable
    private ArrayDeque<C4477OooO0o0> availableCodecInfos;
    private final C4306cWbN6pumKk buffer = new C4306cWbN6pumKk(0);
    private final C4482R7N8DF4OVS bypassBatchBuffer;
    private boolean bypassDrainAndReinitialize;
    private boolean bypassEnabled;
    private final C4306cWbN6pumKk bypassSampleBuffer = new C4306cWbN6pumKk(2);
    private boolean bypassSampleBufferPending;
    @Nullable
    private cWbN6pumKk c2Mp3TimestampTracker;
    @Nullable
    private OooO0OO codec;
    private int codecAdaptationWorkaroundMode;
    private final OooO0O0 codecAdapterFactory;
    private int codecDrainAction;
    private int codecDrainState;
    @Nullable
    private C4275OooO0OO codecDrmSession;
    private boolean codecHasOutputMediaFormat;
    private long codecHotswapDeadlineMs;
    @Nullable
    private C4477OooO0o0 codecInfo;
    @Nullable
    private Oooo000 codecInputFormat;
    private boolean codecNeedsAdaptationWorkaroundBuffer;
    private boolean codecNeedsDiscardToSpsWorkaround;
    private boolean codecNeedsEosBufferTimestampWorkaround;
    private boolean codecNeedsEosFlushWorkaround;
    private boolean codecNeedsEosOutputExceptionWorkaround;
    private boolean codecNeedsEosPropagation;
    private boolean codecNeedsFlushWorkaround;
    private boolean codecNeedsMonoChannelCountWorkaround;
    private boolean codecNeedsSosFlushWorkaround;
    private float codecOperatingRate;
    @Nullable
    private MediaFormat codecOutputMediaFormat;
    private boolean codecOutputMediaFormatChanged;
    private boolean codecReceivedBuffers;
    private boolean codecReceivedEos;
    private int codecReconfigurationState;
    private boolean codecReconfigured;
    private float currentPlaybackSpeed;
    private final ArrayList<Long> decodeOnlyPresentationTimestamps;
    private final boolean enableDecoderFallback;
    private final C4648Oooo0O0 formatQueue;
    @Nullable
    private Oooo000 inputFormat;
    private int inputIndex;
    private boolean inputStreamEnded;
    private boolean isDecodeOnlyOutputBuffer;
    private boolean isLastOutputBuffer;
    private long largestQueuedPresentationTimeUs;
    private long lastBufferInStreamPresentationTimeUs;
    private final C4479OooO0oo mediaCodecSelector;
    @Nullable
    private MediaCrypto mediaCrypto;
    private boolean mediaCryptoRequiresSecureDecoder;
    private final C4306cWbN6pumKk noDataBuffer = new C4306cWbN6pumKk(0);
    public C4304R7N8DF4OVS o0000OO0;
    @Nullable
    private ByteBuffer outputBuffer;
    private final MediaCodec.BufferInfo outputBufferInfo;
    @Nullable
    private Oooo000 outputFormat;
    private int outputIndex;
    private boolean outputStreamEnded;
    private long outputStreamOffsetUs;
    private long outputStreamStartPositionUs;
    private boolean pendingOutputEndOfStream;
    private int pendingOutputStreamOffsetCount;
    private final long[] pendingOutputStreamOffsetsUs;
    private final long[] pendingOutputStreamStartPositionsUs;
    private final long[] pendingOutputStreamSwitchTimesUs;
    @Nullable
    private ExoPlaybackException pendingPlaybackException;
    @Nullable
    private MediaCodecRenderer$DecoderInitializationException preferredDecoderInitializationException;
    private long renderTimeLimitMs;
    private boolean shouldSkipAdaptationWorkaroundOutputBuffer;
    @Nullable
    private C4275OooO0OO sourceDrmSession;
    private float targetPlaybackSpeed;
    private boolean waitingForFirstSampleInFormat;

    public C4478OooO0oO(int i, OooO0O0 oooO0O0, C4479OooO0oo oooO0oo, boolean z, float f) {
        super(i);
        this.codecAdapterFactory = oooO0O0;
        oooO0oo.getClass();
        this.mediaCodecSelector = oooO0oo;
        this.enableDecoderFallback = z;
        this.assumedMinimumCodecOperatingRate = f;
        C4482R7N8DF4OVS r7n8df4ovs = new C4482R7N8DF4OVS();
        this.bypassBatchBuffer = r7n8df4ovs;
        this.formatQueue = new C4648Oooo0O0();
        this.decodeOnlyPresentationTimestamps = new ArrayList<>();
        this.outputBufferInfo = new MediaCodec.BufferInfo();
        this.currentPlaybackSpeed = 1.0f;
        this.targetPlaybackSpeed = 1.0f;
        this.renderTimeLimitMs = C.TIME_UNSET;
        this.pendingOutputStreamStartPositionsUs = new long[10];
        this.pendingOutputStreamOffsetsUs = new long[10];
        this.pendingOutputStreamSwitchTimesUs = new long[10];
        this.outputStreamStartPositionUs = C.TIME_UNSET;
        o00oO0o(C.TIME_UNSET);
        r7n8df4ovs.cWbN6pumKk(0);
        r7n8df4ovs.o0000OO.order(ByteOrder.nativeOrder());
        this.codecOperatingRate = -1.0f;
        this.codecAdaptationWorkaroundMode = 0;
        this.codecReconfigurationState = 0;
        this.inputIndex = -1;
        this.outputIndex = -1;
        this.codecHotswapDeadlineMs = C.TIME_UNSET;
        this.largestQueuedPresentationTimeUs = C.TIME_UNSET;
        this.lastBufferInStreamPresentationTimeUs = C.TIME_UNSET;
        this.codecDrainState = 0;
        this.codecDrainAction = 0;
    }

    public final int DxDJysLV5r(Oooo000 oooo000) {
        try {
            return o0OOO0o(this.mediaCodecSelector, oooo000);
        } catch (MediaCodecUtil$DecoderQueryException e) {
            throw cWbN6pumKk(e, oooo000);
        }
    }

    public void OooOOOO() {
        this.inputFormat = null;
        this.outputStreamStartPositionUs = C.TIME_UNSET;
        o00oO0o(C.TIME_UNSET);
        this.pendingOutputStreamOffsetCount = 0;
        Oooo0o0();
    }

    public void OooOOo() {
        try {
            Oooo00O();
            o00Oo0();
            C4275OooO0OO oooO0OO = this.sourceDrmSession;
            if (!(oooO0OO == null || oooO0OO == null)) {
                oooO0OO.BsUTWEAMAI((C4277OooO0o) null);
            }
            this.sourceDrmSession = null;
        } catch (Throwable th) {
            C4275OooO0OO oooO0OO2 = this.sourceDrmSession;
            if (!(oooO0OO2 == null || oooO0OO2 == null)) {
                oooO0OO2.BsUTWEAMAI((C4277OooO0o) null);
            }
            this.sourceDrmSession = null;
            throw th;
        }
    }

    public void OooOOo0(long j, boolean z) {
        this.inputStreamEnded = false;
        this.outputStreamEnded = false;
        this.pendingOutputEndOfStream = false;
        if (this.bypassEnabled) {
            this.bypassBatchBuffer.Wja3o2vx62();
            this.bypassSampleBuffer.Wja3o2vx62();
            this.bypassSampleBufferPending = false;
        } else if (Oooo0o0()) {
            OoooOoO();
        }
        if (this.formatQueue.cWbN6pumKk() > 0) {
            this.waitingForFirstSampleInFormat = true;
        }
        this.formatQueue.Wja3o2vx62();
        int i = this.pendingOutputStreamOffsetCount;
        if (i != 0) {
            o00oO0o(this.pendingOutputStreamOffsetsUs[i - 1]);
            this.outputStreamStartPositionUs = this.pendingOutputStreamStartPositionsUs[this.pendingOutputStreamOffsetCount - 1];
            this.pendingOutputStreamOffsetCount = 0;
        }
    }

    public final void OooOo0(Oooo000[] oooo000Arr, long j, long j2) {
        boolean z = true;
        if (this.outputStreamOffsetUs == C.TIME_UNSET) {
            if (this.outputStreamStartPositionUs != C.TIME_UNSET) {
                z = false;
            }
            C3607eyd3OXAZgV.OooO0Oo(z);
            this.outputStreamStartPositionUs = j;
            o00oO0o(j2);
            return;
        }
        int i = this.pendingOutputStreamOffsetCount;
        if (i == this.pendingOutputStreamOffsetsUs.length) {
            C4632OooOOOo.R7N8DF4OVS(TAG, "Too many stream changes, so dropping offset: " + this.pendingOutputStreamOffsetsUs[this.pendingOutputStreamOffsetCount - 1]);
        } else {
            this.pendingOutputStreamOffsetCount = i + 1;
        }
        long[] jArr = this.pendingOutputStreamStartPositionsUs;
        int i2 = this.pendingOutputStreamOffsetCount - 1;
        jArr[i2] = j;
        this.pendingOutputStreamOffsetsUs[i2] = j2;
        this.pendingOutputStreamSwitchTimesUs[i2] = this.largestQueuedPresentationTimeUs;
    }

    public final boolean OooOooO(long j, long j2) {
        boolean z;
        C3607eyd3OXAZgV.OooO0Oo(!this.outputStreamEnded);
        if (this.bypassBatchBuffer.OooO0OO()) {
            C4482R7N8DF4OVS r7n8df4ovs = this.bypassBatchBuffer;
            ByteBuffer byteBuffer = r7n8df4ovs.o0000OO;
            int i = this.outputIndex;
            int OooO0O0 = r7n8df4ovs.OooO0O0();
            C4482R7N8DF4OVS r7n8df4ovs2 = this.bypassBatchBuffer;
            if (!ooOO(j, j2, (OooO0OO) null, byteBuffer, i, 0, OooO0O0, r7n8df4ovs2.o0000OOo, r7n8df4ovs2.DxDJysLV5r(Integer.MIN_VALUE), this.bypassBatchBuffer.DxDJysLV5r(4), this.outputFormat)) {
                return false;
            }
            Oooooo(this.bypassBatchBuffer.OooO00o());
            this.bypassBatchBuffer.Wja3o2vx62();
            z = false;
        } else {
            z = false;
        }
        if (this.inputStreamEnded) {
            this.outputStreamEnded = true;
            return z;
        }
        if (this.bypassSampleBufferPending) {
            C3607eyd3OXAZgV.OooO0Oo(this.bypassBatchBuffer.OyIbF7L6XB(this.bypassSampleBuffer));
            this.bypassSampleBufferPending = z;
        }
        if (this.bypassDrainAndReinitialize) {
            if (this.bypassBatchBuffer.OooO0OO()) {
                return true;
            }
            Oooo00O();
            this.bypassDrainAndReinitialize = z;
            OoooOoO();
            if (!this.bypassEnabled) {
                return z;
            }
        }
        C3607eyd3OXAZgV.OooO0Oo(!this.inputStreamEnded);
        C4168Oooo00O OooO0OO = OooO0OO();
        this.bypassSampleBuffer.Wja3o2vx62();
        while (true) {
            this.bypassSampleBuffer.Wja3o2vx62();
            int OooOo0O = OooOo0O(OooO0OO, this.bypassSampleBuffer, z ? 1 : 0);
            if (OooOo0O != -5) {
                if (OooOo0O == -4) {
                    if (!this.bypassSampleBuffer.DxDJysLV5r(4)) {
                        if (this.waitingForFirstSampleInFormat) {
                            Oooo000 oooo000 = this.inputFormat;
                            oooo000.getClass();
                            this.outputFormat = oooo000;
                            OooooOo(oooo000, (MediaFormat) null);
                            this.waitingForFirstSampleInFormat = z;
                        }
                        this.bypassSampleBuffer.SJowARcXwM();
                        if (!this.bypassBatchBuffer.OyIbF7L6XB(this.bypassSampleBuffer)) {
                            this.bypassSampleBufferPending = true;
                            break;
                        }
                    } else {
                        this.inputStreamEnded = true;
                        break;
                    }
                } else if (OooOo0O != -3) {
                    throw new IllegalStateException();
                }
            } else {
                OooooOO(OooO0OO);
                break;
            }
        }
        if (this.bypassBatchBuffer.OooO0OO()) {
            this.bypassBatchBuffer.SJowARcXwM();
        }
        if (this.bypassBatchBuffer.OooO0OO() || this.inputStreamEnded || this.bypassDrainAndReinitialize) {
            return true;
        }
        return z;
    }

    public abstract OooO00o OooOooo(C4477OooO0o0 oooO0o0, Oooo000 oooo000, Oooo000 oooo0002);

    public boolean Oooo() {
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:88:0x014c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean Oooo0(long r20, long r22) {
        /*
            r19 = this;
            r15 = r19
            int r0 = r15.outputIndex
            r14 = 0
            r13 = 1
            if (r0 < 0) goto L_0x000a
            r0 = r13
            goto L_0x000b
        L_0x000a:
            r0 = r14
        L_0x000b:
            if (r0 != 0) goto L_0x010e
            boolean r0 = r15.codecNeedsEosOutputExceptionWorkaround
            if (r0 == 0) goto L_0x0029
            boolean r0 = r15.codecReceivedEos
            if (r0 == 0) goto L_0x0029
            oOOO0O0O.o0OOoo0O.OooO0OO r0 = r15.codec     // Catch:{ IllegalStateException -> 0x001e }
            android.media.MediaCodec$BufferInfo r1 = r15.outputBufferInfo     // Catch:{ IllegalStateException -> 0x001e }
            int r0 = r0.OyIbF7L6XB(r1)     // Catch:{ IllegalStateException -> 0x001e }
            goto L_0x0031
        L_0x001e:
            r19.o0OoOo0()
            boolean r0 = r15.outputStreamEnded
            if (r0 == 0) goto L_0x0028
            r19.o00Oo0()
        L_0x0028:
            return r14
        L_0x0029:
            oOOO0O0O.o0OOoo0O.OooO0OO r0 = r15.codec
            android.media.MediaCodec$BufferInfo r1 = r15.outputBufferInfo
            int r0 = r0.OyIbF7L6XB(r1)
        L_0x0031:
            if (r0 >= 0) goto L_0x0076
            r1 = -2
            if (r0 != r1) goto L_0x0065
            r15.codecHasOutputMediaFormat = r13
            oOOO0O0O.o0OOoo0O.OooO0OO r0 = r15.codec
            android.media.MediaFormat r0 = r0.eyd3OXAZgV()
            int r1 = r15.codecAdaptationWorkaroundMode
            if (r1 == 0) goto L_0x0057
            java.lang.String r1 = "width"
            int r1 = r0.getInteger(r1)
            r2 = 32
            if (r1 != r2) goto L_0x0057
            java.lang.String r1 = "height"
            int r1 = r0.getInteger(r1)
            if (r1 != r2) goto L_0x0057
            r15.shouldSkipAdaptationWorkaroundOutputBuffer = r13
            goto L_0x0064
        L_0x0057:
            boolean r1 = r15.codecNeedsMonoChannelCountWorkaround
            if (r1 == 0) goto L_0x0060
            java.lang.String r1 = "channel-count"
            r0.setInteger(r1, r13)
        L_0x0060:
            r15.codecOutputMediaFormat = r0
            r15.codecOutputMediaFormatChanged = r13
        L_0x0064:
            return r13
        L_0x0065:
            boolean r0 = r15.codecNeedsEosPropagation
            if (r0 == 0) goto L_0x0075
            boolean r0 = r15.inputStreamEnded
            if (r0 != 0) goto L_0x0072
            int r0 = r15.codecDrainState
            r1 = 2
            if (r0 != r1) goto L_0x0075
        L_0x0072:
            r19.o0OoOo0()
        L_0x0075:
            return r14
        L_0x0076:
            boolean r1 = r15.shouldSkipAdaptationWorkaroundOutputBuffer
            if (r1 == 0) goto L_0x0082
            r15.shouldSkipAdaptationWorkaroundOutputBuffer = r14
            oOOO0O0O.o0OOoo0O.OooO0OO r1 = r15.codec
            r1.OooO00o(r0, r14)
            return r13
        L_0x0082:
            android.media.MediaCodec$BufferInfo r1 = r15.outputBufferInfo
            int r2 = r1.size
            if (r2 != 0) goto L_0x0092
            int r1 = r1.flags
            r1 = r1 & 4
            if (r1 == 0) goto L_0x0092
            r19.o0OoOo0()
            return r14
        L_0x0092:
            r15.outputIndex = r0
            oOOO0O0O.o0OOoo0O.OooO0OO r1 = r15.codec
            java.nio.ByteBuffer r0 = r1.OooO0O0(r0)
            r15.outputBuffer = r0
            if (r0 == 0) goto L_0x00b1
            android.media.MediaCodec$BufferInfo r1 = r15.outputBufferInfo
            int r1 = r1.offset
            r0.position(r1)
            java.nio.ByteBuffer r0 = r15.outputBuffer
            android.media.MediaCodec$BufferInfo r1 = r15.outputBufferInfo
            int r2 = r1.offset
            int r1 = r1.size
            int r2 = r2 + r1
            r0.limit(r2)
        L_0x00b1:
            boolean r0 = r15.codecNeedsEosBufferTimestampWorkaround
            if (r0 == 0) goto L_0x00d2
            android.media.MediaCodec$BufferInfo r0 = r15.outputBufferInfo
            long r1 = r0.presentationTimeUs
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x00d2
            int r1 = r0.flags
            r1 = r1 & 4
            if (r1 == 0) goto L_0x00d2
            long r1 = r15.largestQueuedPresentationTimeUs
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x00d2
            r0.presentationTimeUs = r1
        L_0x00d2:
            android.media.MediaCodec$BufferInfo r0 = r15.outputBufferInfo
            long r0 = r0.presentationTimeUs
            java.util.ArrayList<java.lang.Long> r2 = r15.decodeOnlyPresentationTimestamps
            int r2 = r2.size()
            r3 = r14
        L_0x00dd:
            if (r3 >= r2) goto L_0x00f9
            java.util.ArrayList<java.lang.Long> r4 = r15.decodeOnlyPresentationTimestamps
            java.lang.Object r4 = r4.get(r3)
            java.lang.Long r4 = (java.lang.Long) r4
            long r4 = r4.longValue()
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 != 0) goto L_0x00f6
            java.util.ArrayList<java.lang.Long> r0 = r15.decodeOnlyPresentationTimestamps
            r0.remove(r3)
            r0 = r13
            goto L_0x00fa
        L_0x00f6:
            int r3 = r3 + 1
            goto L_0x00dd
        L_0x00f9:
            r0 = r14
        L_0x00fa:
            r15.isDecodeOnlyOutputBuffer = r0
            long r0 = r15.lastBufferInStreamPresentationTimeUs
            android.media.MediaCodec$BufferInfo r2 = r15.outputBufferInfo
            long r2 = r2.presentationTimeUs
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x0108
            r0 = r13
            goto L_0x0109
        L_0x0108:
            r0 = r14
        L_0x0109:
            r15.isLastOutputBuffer = r0
            r15.oo0o0Oo(r2)
        L_0x010e:
            boolean r0 = r15.codecNeedsEosOutputExceptionWorkaround
            if (r0 == 0) goto L_0x0150
            boolean r0 = r15.codecReceivedEos
            if (r0 == 0) goto L_0x0150
            oOOO0O0O.o0OOoo0O.OooO0OO r5 = r15.codec     // Catch:{ IllegalStateException -> 0x0143 }
            java.nio.ByteBuffer r6 = r15.outputBuffer     // Catch:{ IllegalStateException -> 0x0143 }
            int r7 = r15.outputIndex     // Catch:{ IllegalStateException -> 0x0143 }
            android.media.MediaCodec$BufferInfo r0 = r15.outputBufferInfo     // Catch:{ IllegalStateException -> 0x0143 }
            int r8 = r0.flags     // Catch:{ IllegalStateException -> 0x0143 }
            long r10 = r0.presentationTimeUs     // Catch:{ IllegalStateException -> 0x0143 }
            boolean r12 = r15.isDecodeOnlyOutputBuffer     // Catch:{ IllegalStateException -> 0x0143 }
            boolean r9 = r15.isLastOutputBuffer     // Catch:{ IllegalStateException -> 0x0143 }
            oOOO0O0O.o0OOo0O.Oooo000 r3 = r15.outputFormat     // Catch:{ IllegalStateException -> 0x0143 }
            r16 = 1
            r0 = r19
            r1 = r20
            r17 = r3
            r3 = r22
            r18 = r9
            r9 = r16
            r16 = r13
            r13 = r18
            r18 = r14
            r14 = r17
            boolean r0 = r0.ooOO(r1, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14)     // Catch:{ IllegalStateException -> 0x0145 }
            goto L_0x0171
        L_0x0143:
            r18 = r14
        L_0x0145:
            r19.o0OoOo0()
            boolean r0 = r15.outputStreamEnded
            if (r0 == 0) goto L_0x014f
            r19.o00Oo0()
        L_0x014f:
            return r18
        L_0x0150:
            r16 = r13
            r18 = r14
            oOOO0O0O.o0OOoo0O.OooO0OO r5 = r15.codec
            java.nio.ByteBuffer r6 = r15.outputBuffer
            int r7 = r15.outputIndex
            android.media.MediaCodec$BufferInfo r0 = r15.outputBufferInfo
            int r8 = r0.flags
            long r10 = r0.presentationTimeUs
            boolean r12 = r15.isDecodeOnlyOutputBuffer
            boolean r13 = r15.isLastOutputBuffer
            oOOO0O0O.o0OOo0O.Oooo000 r14 = r15.outputFormat
            r9 = 1
            r0 = r19
            r1 = r20
            r3 = r22
            boolean r0 = r0.ooOO(r1, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14)
        L_0x0171:
            if (r0 == 0) goto L_0x0193
            android.media.MediaCodec$BufferInfo r0 = r15.outputBufferInfo
            long r0 = r0.presentationTimeUs
            r15.Oooooo(r0)
            android.media.MediaCodec$BufferInfo r0 = r15.outputBufferInfo
            int r0 = r0.flags
            r0 = r0 & 4
            if (r0 == 0) goto L_0x0185
            r14 = r16
            goto L_0x0187
        L_0x0185:
            r14 = r18
        L_0x0187:
            r0 = -1
            r15.outputIndex = r0
            r0 = 0
            r15.outputBuffer = r0
            if (r14 != 0) goto L_0x0190
            return r16
        L_0x0190:
            r19.o0OoOo0()
        L_0x0193:
            return r18
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoo0O.C4478OooO0oO.Oooo0(long, long):boolean");
    }

    public MediaCodecDecoderException Oooo000(IllegalStateException illegalStateException, C4477OooO0o0 oooO0o0) {
        return new MediaCodecDecoderException(illegalStateException, oooO0o0);
    }

    public final void Oooo00O() {
        this.bypassDrainAndReinitialize = false;
        this.bypassBatchBuffer.Wja3o2vx62();
        this.bypassSampleBuffer.Wja3o2vx62();
        this.bypassSampleBufferPending = false;
        this.bypassEnabled = false;
    }

    public final boolean Oooo00o() {
        if (this.codecReceivedBuffers) {
            this.codecDrainState = 1;
            if (this.codecNeedsFlushWorkaround || this.codecNeedsEosFlushWorkaround) {
                this.codecDrainAction = 3;
                return false;
            }
            this.codecDrainAction = 2;
        } else {
            o0OO00O();
        }
        return true;
    }

    public final boolean Oooo0O0() {
        OooO0OO oooO0OO = this.codec;
        if (oooO0OO == null || this.codecDrainState == 2 || this.inputStreamEnded) {
            return false;
        }
        if (this.inputIndex < 0) {
            int SJowARcXwM = oooO0OO.SJowARcXwM();
            this.inputIndex = SJowARcXwM;
            if (SJowARcXwM < 0) {
                return false;
            }
            this.buffer.o0000OO = this.codec.DxDJysLV5r(SJowARcXwM);
            this.buffer.Wja3o2vx62();
        }
        if (this.codecDrainState == 1) {
            if (!this.codecNeedsEosPropagation) {
                this.codecReceivedEos = true;
                this.codec.Wja3o2vx62(this.inputIndex, 0, 4, 0);
                this.inputIndex = -1;
                this.buffer.o0000OO = null;
            }
            this.codecDrainState = 2;
            return false;
        } else if (this.codecNeedsAdaptationWorkaroundBuffer) {
            this.codecNeedsAdaptationWorkaroundBuffer = false;
            ByteBuffer byteBuffer = this.buffer.o0000OO;
            byte[] bArr = ADAPTATION_WORKAROUND_BUFFER;
            byteBuffer.put(bArr);
            this.codec.Wja3o2vx62(this.inputIndex, bArr.length, 0, 0);
            this.inputIndex = -1;
            this.buffer.o0000OO = null;
            this.codecReceivedBuffers = true;
            return true;
        } else {
            if (this.codecReconfigurationState == 1) {
                for (int i = 0; i < this.codecInputFormat.o0000oOo.size(); i++) {
                    this.buffer.o0000OO.put((byte[]) this.codecInputFormat.o0000oOo.get(i));
                }
                this.codecReconfigurationState = 2;
            }
            int position = this.buffer.o0000OO.position();
            C4168Oooo00O OooO0OO = OooO0OO();
            try {
                int OooOo0O = OooOo0O(OooO0OO, this.buffer, 0);
                if (OooOO0()) {
                    this.lastBufferInStreamPresentationTimeUs = this.largestQueuedPresentationTimeUs;
                }
                if (OooOo0O == -3) {
                    return false;
                }
                if (OooOo0O == -5) {
                    if (this.codecReconfigurationState == 2) {
                        this.buffer.Wja3o2vx62();
                        this.codecReconfigurationState = 1;
                    }
                    OooooOO(OooO0OO);
                    return true;
                } else if (this.buffer.DxDJysLV5r(4)) {
                    if (this.codecReconfigurationState == 2) {
                        this.buffer.Wja3o2vx62();
                        this.codecReconfigurationState = 1;
                    }
                    this.inputStreamEnded = true;
                    if (!this.codecReceivedBuffers) {
                        o0OoOo0();
                        return false;
                    }
                    try {
                        if (!this.codecNeedsEosPropagation) {
                            this.codecReceivedEos = true;
                            this.codec.Wja3o2vx62(this.inputIndex, 0, 4, 0);
                            this.inputIndex = -1;
                            this.buffer.o0000OO = null;
                        }
                        return false;
                    } catch (MediaCodec.CryptoException e) {
                        throw SJowARcXwM(e, this.inputFormat, false, C4650Oooo0o0.OooO0o(e.getErrorCode()));
                    }
                } else if (this.codecReceivedBuffers || this.buffer.DxDJysLV5r(1)) {
                    boolean DxDJysLV5r = this.buffer.DxDJysLV5r(1073741824);
                    if (DxDJysLV5r) {
                        this.buffer.o0000OO0.Wja3o2vx62(position);
                    }
                    if (this.codecNeedsDiscardToSpsWorkaround && !DxDJysLV5r) {
                        ByteBuffer byteBuffer2 = this.buffer.o0000OO;
                        int position2 = byteBuffer2.position();
                        int i2 = 0;
                        int i3 = 0;
                        while (true) {
                            int i4 = i2 + 1;
                            if (i4 >= position2) {
                                byteBuffer2.clear();
                                break;
                            }
                            byte b2 = byteBuffer2.get(i2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                            if (i3 == 3) {
                                if (b2 == 1 && (byteBuffer2.get(i4) & 31) == 7) {
                                    ByteBuffer duplicate = byteBuffer2.duplicate();
                                    duplicate.position(i2 - 3);
                                    duplicate.limit(position2);
                                    byteBuffer2.position(0);
                                    byteBuffer2.put(duplicate);
                                    break;
                                }
                            } else if (b2 == 0) {
                                i3++;
                            }
                            if (b2 != 0) {
                                i3 = 0;
                            }
                            i2 = i4;
                        }
                        if (this.buffer.o0000OO.position() == 0) {
                            return true;
                        }
                        this.codecNeedsDiscardToSpsWorkaround = false;
                    }
                    C4306cWbN6pumKk cwbn6pumkk = this.buffer;
                    long j = cwbn6pumkk.o0000OOo;
                    cWbN6pumKk cwbn6pumkk2 = this.c2Mp3TimestampTracker;
                    if (cwbn6pumkk2 != null) {
                        j = cwbn6pumkk2.eyd3OXAZgV(this.inputFormat, cwbn6pumkk);
                        long j2 = this.largestQueuedPresentationTimeUs;
                        cWbN6pumKk cwbn6pumkk3 = this.c2Mp3TimestampTracker;
                        Oooo000 oooo000 = this.inputFormat;
                        cwbn6pumkk3.getClass();
                        this.largestQueuedPresentationTimeUs = Math.max(j2, cwbn6pumkk3.HISPj7KHQ7((long) oooo000.o000O0));
                    }
                    if (this.buffer.DxDJysLV5r(Integer.MIN_VALUE)) {
                        this.decodeOnlyPresentationTimestamps.add(Long.valueOf(j));
                    }
                    if (this.waitingForFirstSampleInFormat) {
                        this.formatQueue.HISPj7KHQ7(j, this.inputFormat);
                        this.waitingForFirstSampleInFormat = false;
                    }
                    this.largestQueuedPresentationTimeUs = Math.max(this.largestQueuedPresentationTimeUs, j);
                    this.buffer.SJowARcXwM();
                    if (this.buffer.DxDJysLV5r(268435456)) {
                        OoooOOo(this.buffer);
                    }
                    Ooooooo(this.buffer);
                    if (DxDJysLV5r) {
                        try {
                            this.codec.OooO0OO(this.inputIndex, this.buffer.o0000OO0, j);
                        } catch (MediaCodec.CryptoException e2) {
                            throw SJowARcXwM(e2, this.inputFormat, false, C4650Oooo0o0.OooO0o(e2.getErrorCode()));
                        }
                    } else {
                        this.codec.Wja3o2vx62(this.inputIndex, this.buffer.o0000OO.limit(), 0, j);
                    }
                    this.inputIndex = -1;
                    this.buffer.o0000OO = null;
                    this.codecReceivedBuffers = true;
                    this.codecReconfigurationState = 0;
                    this.o0000OO0.eyd3OXAZgV++;
                    return true;
                } else {
                    this.buffer.Wja3o2vx62();
                    if (this.codecReconfigurationState == 2) {
                        this.codecReconfigurationState = 1;
                    }
                    return true;
                }
            } catch (DecoderInputBuffer$InsufficientCapacityException e3) {
                Ooooo00(e3);
                o00O0O(0);
                Oooo0OO();
                return true;
            }
        }
    }

    public final void Oooo0OO() {
        try {
            this.codec.flush();
        } finally {
            o00o0O();
        }
    }

    public final List Oooo0o(boolean z) {
        ArrayList OoooO0O = OoooO0O(this.mediaCodecSelector, this.inputFormat, z);
        if (OoooO0O.isEmpty() && z) {
            OoooO0O = OoooO0O(this.mediaCodecSelector, this.inputFormat, false);
            if (!OoooO0O.isEmpty()) {
                C4632OooOOOo.R7N8DF4OVS(TAG, "Drm session requires secure decoder for " + this.inputFormat.o0000oO0 + ", but no secure decoder available. Trying to proceed with " + OoooO0O + ".");
            }
        }
        return OoooO0O;
    }

    public final boolean Oooo0o0() {
        if (this.codec == null) {
            return false;
        }
        int i = this.codecDrainAction;
        if (i == 3 || this.codecNeedsFlushWorkaround || ((this.codecNeedsSosFlushWorkaround && !this.codecHasOutputMediaFormat) || (this.codecNeedsEosFlushWorkaround && this.codecReceivedEos))) {
            o00Oo0();
            return true;
        }
        if (i == 2) {
            int i2 = C4650Oooo0o0.HISPj7KHQ7;
            C3607eyd3OXAZgV.OooO0Oo(i2 >= 23);
            if (i2 >= 23) {
                try {
                    o0OO00O();
                } catch (ExoPlaybackException e) {
                    C4632OooOOOo.cWbN6pumKk(TAG, "Failed to update the DRM session, releasing the codec instead.", e);
                    o00Oo0();
                    return true;
                }
            }
        }
        Oooo0OO();
        return false;
    }

    public final OooO0OO Oooo0oO() {
        return this.codec;
    }

    public final C4477OooO0o0 Oooo0oo() {
        return this.codecInfo;
    }

    public final C4290OooOOoo OoooO(C4275OooO0OO oooO0OO) {
        C4305Wja3o2vx62 eyd3OXAZgV = oooO0OO.eyd3OXAZgV();
        if (eyd3OXAZgV == null || (eyd3OXAZgV instanceof C4290OooOOoo)) {
            return (C4290OooOOoo) eyd3OXAZgV;
        }
        throw SJowARcXwM(new IllegalArgumentException("Expecting FrameworkCryptoConfig but found: " + eyd3OXAZgV), this.inputFormat, false, 6001);
    }

    public final MediaFormat OoooO0() {
        return this.codecOutputMediaFormat;
    }

    public abstract float OoooO00(float f, Oooo000[] oooo000Arr);

    public abstract ArrayList OoooO0O(C4479OooO0oo oooO0oo, Oooo000 oooo000, boolean z);

    public abstract OooO00o OoooOO0(C4477OooO0o0 oooO0o0, Oooo000 oooo000, MediaCrypto mediaCrypto2, float f);

    public final float OoooOOO() {
        return this.currentPlaybackSpeed;
    }

    public void OoooOOo(C4306cWbN6pumKk cwbn6pumkk) {
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: type inference failed for: r0v9, types: [java.lang.Object, oOOO0O0O.o0OOoo0O.cWbN6pumKk] */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x014d, code lost:
        if ("stvm8".equals(r4) == false) goto L_0x0161;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x015d, code lost:
        if ("OMX.amlogic.avc.decoder.awesome.secure".equals(r2) == false) goto L_0x0161;
     */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x01ce  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x01d0  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0230  */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x023e  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00ee A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x013d  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x016e  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0170  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OoooOo0(oOOO0O0O.o0OOoo0O.C4477OooO0o0 r17, android.media.MediaCrypto r18) {
        /*
            r16 = this;
            r7 = r16
            r0 = r17
            java.lang.String r1 = "createCodec:"
            java.lang.String r2 = r0.HISPj7KHQ7
            int r3 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            r5 = 23
            if (r3 >= r5) goto L_0x0012
            r6 = r4
            goto L_0x001c
        L_0x0012:
            float r6 = r7.targetPlaybackSpeed
            oOOO0O0O.o0OOo0O.Oooo000[] r8 = r16.OooO0oo()
            float r6 = r7.OoooO00(r6, r8)
        L_0x001c:
            float r8 = r7.assumedMinimumCodecOperatingRate
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 > 0) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r4 = r6
        L_0x0024:
            long r8 = android.os.SystemClock.elapsedRealtime()
            oOOO0O0O.o0OOo0O.Oooo000 r6 = r7.inputFormat
            r10 = r18
            oOOO0O0O.o0OOoo0O.OooO00o r6 = r7.OoooOO0(r0, r6, r10, r4)
            r10 = 31
            if (r3 < r10) goto L_0x003b
            oOOO0O0O.o0OOo0OO.OooO0oo r10 = r16.OooO0Oo()
            oOOO0O0O.o0OOoo0O.OooO0o.HISPj7KHQ7(r6, r10)
        L_0x003b:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ all -> 0x0257 }
            r10.<init>(r1)     // Catch:{ all -> 0x0257 }
            r10.append(r2)     // Catch:{ all -> 0x0257 }
            java.lang.String r1 = r10.toString()     // Catch:{ all -> 0x0257 }
            oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOO0(r1)     // Catch:{ all -> 0x0257 }
            oOOO0O0O.o0OOoo0O.OooO0O0 r1 = r7.codecAdapterFactory     // Catch:{ all -> 0x0257 }
            oOOO0O0O.o0OOoo0O.OooO0OO r1 = r1.DxDJysLV5r(r6)     // Catch:{ all -> 0x0257 }
            r7.codec = r1     // Catch:{ all -> 0x0257 }
            oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOo00()
            long r10 = android.os.SystemClock.elapsedRealtime()
            r7.codecInfo = r0
            r7.codecOperatingRate = r4
            oOOO0O0O.o0OOo0O.Oooo000 r1 = r7.inputFormat
            r7.codecInputFormat = r1
            java.lang.String r4 = "OMX.Exynos.avc.dec.secure"
            r6 = 25
            r13 = 1
            if (r3 > r6) goto L_0x0092
            boolean r14 = r4.equals(r2)
            if (r14 == 0) goto L_0x0092
            java.lang.String r14 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.DxDJysLV5r
            java.lang.String r15 = "SM-T585"
            boolean r15 = r14.startsWith(r15)
            if (r15 != 0) goto L_0x0090
            java.lang.String r15 = "SM-A510"
            boolean r15 = r14.startsWith(r15)
            if (r15 != 0) goto L_0x0090
            java.lang.String r15 = "SM-A520"
            boolean r15 = r14.startsWith(r15)
            if (r15 != 0) goto L_0x0090
            java.lang.String r15 = "SM-J700"
            boolean r14 = r14.startsWith(r15)
            if (r14 == 0) goto L_0x0092
        L_0x0090:
            r14 = 2
            goto L_0x00cb
        L_0x0092:
            r14 = 24
            if (r3 >= r14) goto L_0x00ca
            java.lang.String r14 = "OMX.Nvidia.h264.decode"
            boolean r14 = r14.equals(r2)
            if (r14 != 0) goto L_0x00a6
            java.lang.String r14 = "OMX.Nvidia.h264.decode.secure"
            boolean r14 = r14.equals(r2)
            if (r14 == 0) goto L_0x00ca
        L_0x00a6:
            java.lang.String r14 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.Wja3o2vx62
            java.lang.String r15 = "flounder"
            boolean r15 = r15.equals(r14)
            if (r15 != 0) goto L_0x00c8
            java.lang.String r15 = "flounder_lte"
            boolean r15 = r15.equals(r14)
            if (r15 != 0) goto L_0x00c8
            java.lang.String r15 = "grouper"
            boolean r15 = r15.equals(r14)
            if (r15 != 0) goto L_0x00c8
            java.lang.String r15 = "tilapia"
            boolean r14 = r15.equals(r14)
            if (r14 == 0) goto L_0x00ca
        L_0x00c8:
            r14 = r13
            goto L_0x00cb
        L_0x00ca:
            r14 = 0
        L_0x00cb:
            r7.codecAdaptationWorkaroundMode = r14
            oOOO0O0O.o0OOo0O.Oooo000 r14 = r7.codecInputFormat
            r15 = 21
            if (r3 >= r15) goto L_0x00e5
            java.util.List r14 = r14.o0000oOo
            boolean r14 = r14.isEmpty()
            if (r14 == 0) goto L_0x00e5
            java.lang.String r14 = "OMX.MTK.VIDEO.DECODER.AVC"
            boolean r14 = r14.equals(r2)
            if (r14 == 0) goto L_0x00e5
            r14 = r13
            goto L_0x00e6
        L_0x00e5:
            r14 = 0
        L_0x00e6:
            r7.codecNeedsDiscardToSpsWorkaround = r14
            r14 = 19
            r12 = 18
            if (r3 < r12) goto L_0x011d
            if (r3 != r12) goto L_0x0100
            java.lang.String r1 = "OMX.SEC.avc.dec"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x011d
            java.lang.String r1 = "OMX.SEC.avc.dec.secure"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x011d
        L_0x0100:
            if (r3 != r14) goto L_0x011b
            java.lang.String r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.DxDJysLV5r
            java.lang.String r6 = "SM-G800"
            boolean r1 = r1.startsWith(r6)
            if (r1 == 0) goto L_0x011b
            java.lang.String r1 = "OMX.Exynos.avc.dec"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x011d
            boolean r1 = r4.equals(r2)
            if (r1 == 0) goto L_0x011b
            goto L_0x011d
        L_0x011b:
            r1 = 0
            goto L_0x011e
        L_0x011d:
            r1 = r13
        L_0x011e:
            r7.codecNeedsFlushWorkaround = r1
            r1 = 29
            if (r3 != r1) goto L_0x012e
            java.lang.String r4 = "c2.android.aac.decoder"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L_0x012e
            r4 = r13
            goto L_0x012f
        L_0x012e:
            r4 = 0
        L_0x012f:
            r7.codecNeedsSosFlushWorkaround = r4
            if (r3 > r5) goto L_0x013b
            java.lang.String r4 = "OMX.google.vorbis.decoder"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x015f
        L_0x013b:
            if (r3 > r14) goto L_0x0161
            java.lang.String r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.Wja3o2vx62
            java.lang.String r5 = "hb2000"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L_0x014f
            java.lang.String r5 = "stvm8"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L_0x0161
        L_0x014f:
            java.lang.String r4 = "OMX.amlogic.avc.decoder.awesome"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x015f
            java.lang.String r4 = "OMX.amlogic.avc.decoder.awesome.secure"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L_0x0161
        L_0x015f:
            r4 = r13
            goto L_0x0162
        L_0x0161:
            r4 = 0
        L_0x0162:
            r7.codecNeedsEosFlushWorkaround = r4
            if (r3 != r15) goto L_0x0170
            java.lang.String r4 = "OMX.google.aac.decoder"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L_0x0170
            r4 = r13
            goto L_0x0171
        L_0x0170:
            r4 = 0
        L_0x0171:
            r7.codecNeedsEosOutputExceptionWorkaround = r4
            if (r3 >= r15) goto L_0x01bb
            java.lang.String r4 = "OMX.SEC.mp3.dec"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L_0x01bb
            java.lang.String r4 = "samsung"
            java.lang.String r5 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.eyd3OXAZgV
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x01bb
            java.lang.String r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.Wja3o2vx62
            java.lang.String r5 = "baffin"
            boolean r5 = r4.startsWith(r5)
            if (r5 != 0) goto L_0x01b9
            java.lang.String r5 = "grand"
            boolean r5 = r4.startsWith(r5)
            if (r5 != 0) goto L_0x01b9
            java.lang.String r5 = "fortuna"
            boolean r5 = r4.startsWith(r5)
            if (r5 != 0) goto L_0x01b9
            java.lang.String r5 = "gprimelte"
            boolean r5 = r4.startsWith(r5)
            if (r5 != 0) goto L_0x01b9
            java.lang.String r5 = "j2y18lte"
            boolean r5 = r4.startsWith(r5)
            if (r5 != 0) goto L_0x01b9
            java.lang.String r5 = "ms01"
            boolean r4 = r4.startsWith(r5)
            if (r4 == 0) goto L_0x01bb
        L_0x01b9:
            r4 = r13
            goto L_0x01bc
        L_0x01bb:
            r4 = 0
        L_0x01bc:
            r7.codecNeedsEosBufferTimestampWorkaround = r4
            oOOO0O0O.o0OOo0O.Oooo000 r4 = r7.codecInputFormat
            if (r3 > r12) goto L_0x01d0
            int r4 = r4.o000O00O
            if (r4 != r13) goto L_0x01d0
            java.lang.String r4 = "OMX.MTK.AUDIO.DECODER.MP3"
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L_0x01d0
            r4 = r13
            goto L_0x01d1
        L_0x01d0:
            r4 = 0
        L_0x01d1:
            r7.codecNeedsMonoChannelCountWorkaround = r4
            java.lang.String r4 = r0.HISPj7KHQ7
            r5 = 25
            if (r3 > r5) goto L_0x01e1
            java.lang.String r5 = "OMX.rk.video_decoder.avc"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L_0x021e
        L_0x01e1:
            r5 = 17
            if (r3 > r5) goto L_0x01ed
            java.lang.String r5 = "OMX.allwinner.video.decoder.avc"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L_0x021e
        L_0x01ed:
            if (r3 > r1) goto L_0x01ff
            java.lang.String r1 = "OMX.broadcom.video_decoder.tunnel"
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x021e
            java.lang.String r1 = "OMX.broadcom.video_decoder.tunnel.secure"
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x021e
        L_0x01ff:
            java.lang.String r1 = "Amazon"
            java.lang.String r3 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.eyd3OXAZgV
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0218
            java.lang.String r1 = "AFTS"
            java.lang.String r3 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.DxDJysLV5r
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0218
            boolean r0 = r0.R7N8DF4OVS
            if (r0 == 0) goto L_0x0218
            goto L_0x021e
        L_0x0218:
            boolean r0 = r16.Oooo()
            if (r0 == 0) goto L_0x0220
        L_0x021e:
            r12 = r13
            goto L_0x0221
        L_0x0220:
            r12 = 0
        L_0x0221:
            r7.codecNeedsEosPropagation = r12
            oOOO0O0O.o0OOoo0O.OooO0OO r0 = r7.codec
            r0.getClass()
            java.lang.String r0 = "c2.android.mp3.decoder"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x0237
            oOOO0O0O.o0OOoo0O.cWbN6pumKk r0 = new oOOO0O0O.o0OOoo0O.cWbN6pumKk
            r0.<init>()
            r7.c2Mp3TimestampTracker = r0
        L_0x0237:
            int r0 = r16.OooO0o()
            r1 = 2
            if (r0 != r1) goto L_0x0247
            long r0 = android.os.SystemClock.elapsedRealtime()
            r3 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 + r3
            r7.codecHotswapDeadlineMs = r0
        L_0x0247:
            oOOO0O0O.o0OOo0o0.R7N8DF4OVS r0 = r7.o0000OO0
            int r1 = r0.HISPj7KHQ7
            int r1 = r1 + r13
            r0.HISPj7KHQ7 = r1
            long r5 = r10 - r8
            r1 = r16
            r3 = r10
            r1.Ooooo0o(r2, r3, r5)
            return
        L_0x0257:
            r0 = move-exception
            oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOo00()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoo0O.C4478OooO0oO.OoooOo0(oOOO0O0O.o0OOoo0O.OooO0o0, android.media.MediaCrypto):void");
    }

    public final void OoooOoO() {
        Oooo000 oooo000;
        if (this.codec == null && !this.bypassEnabled && (oooo000 = this.inputFormat) != null) {
            if (this.sourceDrmSession != null || !o0ooOoO(oooo000)) {
                oo000o(this.sourceDrmSession);
                String str = this.inputFormat.o0000oO0;
                C4275OooO0OO oooO0OO = this.codecDrmSession;
                if (oooO0OO != null) {
                    if (this.mediaCrypto == null) {
                        C4290OooOOoo OoooO = OoooO(oooO0OO);
                        if (OoooO != null) {
                            try {
                                MediaCrypto mediaCrypto2 = new MediaCrypto(OoooO.HISPj7KHQ7, OoooO.Wja3o2vx62);
                                this.mediaCrypto = mediaCrypto2;
                                this.mediaCryptoRequiresSecureDecoder = !OoooO.eyd3OXAZgV && mediaCrypto2.requiresSecureDecoderComponent(str);
                            } catch (MediaCryptoException e) {
                                throw SJowARcXwM(e, this.inputFormat, false, 6006);
                            }
                        } else if (this.codecDrmSession.getError() == null) {
                            return;
                        }
                    }
                    if (C4290OooOOoo.DxDJysLV5r) {
                        int state = this.codecDrmSession.getState();
                        if (state == 1) {
                            DrmSession$DrmSessionException error = this.codecDrmSession.getError();
                            error.getClass();
                            throw SJowARcXwM(error, this.inputFormat, false, error.errorCode);
                        } else if (state != 4) {
                            return;
                        }
                    }
                }
                try {
                    OoooOoo(this.mediaCrypto, this.mediaCryptoRequiresSecureDecoder);
                } catch (MediaCodecRenderer$DecoderInitializationException e2) {
                    throw SJowARcXwM(e2, this.inputFormat, false, 4001);
                }
            } else {
                Oooo000 oooo0002 = this.inputFormat;
                Oooo00O();
                String str2 = oooo0002.o0000oO0;
                if (MimeTypes.AUDIO_AAC.equals(str2) || MimeTypes.AUDIO_MPEG.equals(str2) || MimeTypes.AUDIO_OPUS.equals(str2)) {
                    this.bypassBatchBuffer.OooO0Oo(32);
                } else {
                    this.bypassBatchBuffer.OooO0Oo(1);
                }
                this.bypassEnabled = true;
            }
        }
    }

    public final void OoooOoo(MediaCrypto mediaCrypto2, boolean z) {
        if (this.availableCodecInfos == null) {
            try {
                List Oooo0o = Oooo0o(z);
                ArrayDeque<C4477OooO0o0> arrayDeque = new ArrayDeque<>();
                this.availableCodecInfos = arrayDeque;
                if (this.enableDecoderFallback) {
                    arrayDeque.addAll(Oooo0o);
                } else if (!Oooo0o.isEmpty()) {
                    this.availableCodecInfos.add((C4477OooO0o0) Oooo0o.get(0));
                }
                this.preferredDecoderInitializationException = null;
            } catch (MediaCodecUtil$DecoderQueryException e) {
                throw new MediaCodecRenderer$DecoderInitializationException(this.inputFormat, (Throwable) e, z, -49998);
            }
        }
        if (!this.availableCodecInfos.isEmpty()) {
            C4477OooO0o0 peekFirst = this.availableCodecInfos.peekFirst();
            while (this.codec == null) {
                C4477OooO0o0 peekFirst2 = this.availableCodecInfos.peekFirst();
                if (o0ooOOo(peekFirst2)) {
                    try {
                        OoooOo0(peekFirst2, mediaCrypto2);
                    } catch (Exception e2) {
                        if (peekFirst2 == peekFirst) {
                            C4632OooOOOo.R7N8DF4OVS(TAG, "Preferred decoder instantiation failed. Sleeping for 50ms then retrying.");
                            Thread.sleep(50);
                            OoooOo0(peekFirst2, mediaCrypto2);
                        } else {
                            throw e2;
                        }
                    } catch (Exception e3) {
                        C4632OooOOOo.cWbN6pumKk(TAG, "Failed to initialize decoder: " + peekFirst2, e3);
                        this.availableCodecInfos.removeFirst();
                        MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException = new MediaCodecRenderer$DecoderInitializationException(this.inputFormat, (Throwable) e3, z, peekFirst2);
                        Ooooo00(mediaCodecRenderer$DecoderInitializationException);
                        MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException2 = this.preferredDecoderInitializationException;
                        if (mediaCodecRenderer$DecoderInitializationException2 == null) {
                            this.preferredDecoderInitializationException = mediaCodecRenderer$DecoderInitializationException;
                        } else {
                            this.preferredDecoderInitializationException = mediaCodecRenderer$DecoderInitializationException2.copyWithFallbackException(mediaCodecRenderer$DecoderInitializationException);
                        }
                        if (this.availableCodecInfos.isEmpty()) {
                            throw this.preferredDecoderInitializationException;
                        }
                    }
                } else {
                    return;
                }
            }
            this.availableCodecInfos = null;
            return;
        }
        throw new MediaCodecRenderer$DecoderInitializationException(this.inputFormat, (Throwable) null, z, -49999);
    }

    public abstract void Ooooo00(Exception exc);

    public abstract void Ooooo0o(String str, long j, long j2);

    public abstract void OooooO0(String str);

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x008a, code lost:
        if (r13 != false) goto L_0x014a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00c6, code lost:
        if (Oooo00o() == false) goto L_0x0133;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x00f9, code lost:
        if (Oooo00o() == false) goto L_0x0133;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x010b, code lost:
        if (Oooo00o() == false) goto L_0x0133;
     */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x0149 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x013d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.o0OOo0o0.OooO00o OooooOO(oOOO0O0O.o0OOo0O.C4168Oooo00O r13) {
        /*
            r12 = this;
            r0 = 1
            r12.waitingForFirstSampleInFormat = r0
            oOOO0O0O.o0OOo0O.Oooo000 r4 = r13.Wja3o2vx62
            r4.getClass()
            r1 = 0
            java.lang.String r2 = r4.o0000oO0
            if (r2 == 0) goto L_0x0167
            oOOO0O0O.o0OOo0o.OooO0OO r13 = r13.HISPj7KHQ7
            oOOO0O0O.o0OOo0o.OooO0OO r3 = r12.sourceDrmSession
            r5 = 0
            if (r3 != r13) goto L_0x0015
            goto L_0x001f
        L_0x0015:
            if (r13 == 0) goto L_0x001a
            r13.R7N8DF4OVS(r5)
        L_0x001a:
            if (r3 == 0) goto L_0x001f
            r3.BsUTWEAMAI(r5)
        L_0x001f:
            r12.sourceDrmSession = r13
            r12.inputFormat = r4
            boolean r3 = r12.bypassEnabled
            if (r3 == 0) goto L_0x002a
            r12.bypassDrainAndReinitialize = r0
            return r5
        L_0x002a:
            oOOO0O0O.o0OOoo0O.OooO0OO r3 = r12.codec
            if (r3 != 0) goto L_0x0034
            r12.availableCodecInfos = r5
            r12.OoooOoO()
            return r5
        L_0x0034:
            oOOO0O0O.o0OOoo0O.OooO0o0 r5 = r12.codecInfo
            oOOO0O0O.o0OOo0O.Oooo000 r6 = r12.codecInputFormat
            oOOO0O0O.o0OOo0o.OooO0OO r7 = r12.codecDrmSession
            r8 = 3
            r9 = 23
            if (r7 != r13) goto L_0x0040
            goto L_0x008e
        L_0x0040:
            if (r13 == 0) goto L_0x014a
            if (r7 != 0) goto L_0x0046
            goto L_0x014a
        L_0x0046:
            java.util.UUID r10 = r13.HISPj7KHQ7()
            java.util.UUID r11 = r7.HISPj7KHQ7()
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L_0x0056
            goto L_0x014a
        L_0x0056:
            int r10 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            if (r10 >= r9) goto L_0x005c
            goto L_0x014a
        L_0x005c:
            java.util.UUID r10 = oOOO0O0O.o0OOo0O.C4144OooO0OO.BsUTWEAMAI
            java.util.UUID r7 = r7.HISPj7KHQ7()
            boolean r7 = r10.equals(r7)
            if (r7 != 0) goto L_0x014a
            java.util.UUID r7 = r13.HISPj7KHQ7()
            boolean r7 = r10.equals(r7)
            if (r7 == 0) goto L_0x0074
            goto L_0x014a
        L_0x0074:
            oOOO0O0O.o0OOo0o.OooOOoo r7 = r12.OoooO(r13)
            if (r7 != 0) goto L_0x007c
            goto L_0x014a
        L_0x007c:
            boolean r7 = r7.eyd3OXAZgV
            if (r7 == 0) goto L_0x0082
            r13 = r1
            goto L_0x0086
        L_0x0082:
            boolean r13 = r13.DxDJysLV5r(r2)
        L_0x0086:
            boolean r2 = r5.R7N8DF4OVS
            if (r2 != 0) goto L_0x008e
            if (r13 == 0) goto L_0x008e
            goto L_0x014a
        L_0x008e:
            oOOO0O0O.o0OOo0o.OooO0OO r13 = r12.sourceDrmSession
            oOOO0O0O.o0OOo0o.OooO0OO r2 = r12.codecDrmSession
            if (r13 == r2) goto L_0x0096
            r13 = r0
            goto L_0x0097
        L_0x0096:
            r13 = r1
        L_0x0097:
            if (r13 == 0) goto L_0x00a0
            int r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            if (r2 < r9) goto L_0x009e
            goto L_0x00a0
        L_0x009e:
            r2 = r1
            goto L_0x00a1
        L_0x00a0:
            r2 = r0
        L_0x00a1:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0Oo(r2)
            oOOO0O0O.o0OOo0o0.OooO00o r2 = r12.OooOooo(r5, r6, r4)
            int r7 = r2.DxDJysLV5r
            if (r7 == 0) goto L_0x0123
            r9 = 16
            r10 = 2
            if (r7 == r0) goto L_0x00fc
            if (r7 == r10) goto L_0x00d0
            if (r7 != r8) goto L_0x00ca
            boolean r0 = r12.o0Oo0oo(r4)
            if (r0 != 0) goto L_0x00be
        L_0x00bb:
            r10 = r9
            goto L_0x0133
        L_0x00be:
            r12.codecInputFormat = r4
            if (r13 == 0) goto L_0x0132
            boolean r13 = r12.Oooo00o()
            if (r13 != 0) goto L_0x0132
            goto L_0x0133
        L_0x00ca:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>()
            throw r13
        L_0x00d0:
            boolean r11 = r12.o0Oo0oo(r4)
            if (r11 != 0) goto L_0x00d7
            goto L_0x00bb
        L_0x00d7:
            r12.codecReconfigured = r0
            r12.codecReconfigurationState = r0
            int r9 = r12.codecAdaptationWorkaroundMode
            if (r9 == r10) goto L_0x00ef
            if (r9 != r0) goto L_0x00ee
            int r9 = r6.o000
            int r11 = r4.o000
            if (r11 != r9) goto L_0x00ee
            int r9 = r4.o000O000
            int r11 = r6.o000O000
            if (r9 != r11) goto L_0x00ee
            goto L_0x00ef
        L_0x00ee:
            r0 = r1
        L_0x00ef:
            r12.codecNeedsAdaptationWorkaroundBuffer = r0
            r12.codecInputFormat = r4
            if (r13 == 0) goto L_0x0132
            boolean r13 = r12.Oooo00o()
            if (r13 != 0) goto L_0x0132
            goto L_0x0133
        L_0x00fc:
            boolean r11 = r12.o0Oo0oo(r4)
            if (r11 != 0) goto L_0x0103
            goto L_0x00bb
        L_0x0103:
            r12.codecInputFormat = r4
            if (r13 == 0) goto L_0x010e
            boolean r13 = r12.Oooo00o()
            if (r13 != 0) goto L_0x0132
            goto L_0x0133
        L_0x010e:
            boolean r13 = r12.codecReceivedBuffers
            if (r13 == 0) goto L_0x0132
            r12.codecDrainState = r0
            boolean r13 = r12.codecNeedsFlushWorkaround
            if (r13 != 0) goto L_0x0120
            boolean r13 = r12.codecNeedsEosFlushWorkaround
            if (r13 == 0) goto L_0x011d
            goto L_0x0120
        L_0x011d:
            r12.codecDrainAction = r0
            goto L_0x0132
        L_0x0120:
            r12.codecDrainAction = r8
            goto L_0x0133
        L_0x0123:
            boolean r13 = r12.codecReceivedBuffers
            if (r13 == 0) goto L_0x012c
            r12.codecDrainState = r0
            r12.codecDrainAction = r8
            goto L_0x0132
        L_0x012c:
            r12.o00Oo0()
            r12.OoooOoO()
        L_0x0132:
            r10 = r1
        L_0x0133:
            if (r7 == 0) goto L_0x0149
            oOOO0O0O.o0OOoo0O.OooO0OO r13 = r12.codec
            if (r13 != r3) goto L_0x013d
            int r13 = r12.codecDrainAction
            if (r13 != r8) goto L_0x0149
        L_0x013d:
            oOOO0O0O.o0OOo0o0.OooO00o r13 = new oOOO0O0O.o0OOo0o0.OooO00o
            java.lang.String r2 = r5.HISPj7KHQ7
            r5 = 0
            r1 = r13
            r3 = r6
            r6 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            return r13
        L_0x0149:
            return r2
        L_0x014a:
            boolean r13 = r12.codecReceivedBuffers
            if (r13 == 0) goto L_0x0153
            r12.codecDrainState = r0
            r12.codecDrainAction = r8
            goto L_0x0159
        L_0x0153:
            r12.o00Oo0()
            r12.OoooOoO()
        L_0x0159:
            oOOO0O0O.o0OOo0o0.OooO00o r13 = new oOOO0O0O.o0OOo0o0.OooO00o
            java.lang.String r2 = r5.HISPj7KHQ7
            r5 = 0
            r0 = 128(0x80, float:1.794E-43)
            r1 = r13
            r3 = r6
            r6 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            return r13
        L_0x0167:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            r13.<init>()
            r0 = 4005(0xfa5, float:5.612E-42)
            com.google.android.exoplayer2.ExoPlaybackException r13 = r12.SJowARcXwM(r13, r4, r1, r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoo0O.C4478OooO0oO.OooooOO(oOOO0O0O.o0OOo0O.Oooo00O):oOOO0O0O.o0OOo0o0.OooO00o");
    }

    public abstract void OooooOo(Oooo000 oooo000, MediaFormat mediaFormat);

    public void Oooooo(long j) {
        while (this.pendingOutputStreamOffsetCount != 0 && j >= this.pendingOutputStreamSwitchTimesUs[0]) {
            this.outputStreamStartPositionUs = this.pendingOutputStreamStartPositionsUs[0];
            o00oO0o(this.pendingOutputStreamOffsetsUs[0]);
            int i = this.pendingOutputStreamOffsetCount - 1;
            this.pendingOutputStreamOffsetCount = i;
            long[] jArr = this.pendingOutputStreamStartPositionsUs;
            System.arraycopy(jArr, 1, jArr, 0, i);
            long[] jArr2 = this.pendingOutputStreamOffsetsUs;
            System.arraycopy(jArr2, 1, jArr2, 0, this.pendingOutputStreamOffsetCount);
            long[] jArr3 = this.pendingOutputStreamSwitchTimesUs;
            System.arraycopy(jArr3, 1, jArr3, 0, this.pendingOutputStreamOffsetCount);
            OoooooO();
        }
    }

    public void Oooooo0() {
    }

    public abstract void OoooooO();

    public abstract void Ooooooo(C4306cWbN6pumKk cwbn6pumkk);

    public void Wja3o2vx62(float f, float f2) {
        this.currentPlaybackSpeed = f;
        this.targetPlaybackSpeed = f2;
        o0Oo0oo(this.codecInputFormat);
    }

    public boolean isEnded() {
        return this.outputStreamEnded;
    }

    public boolean isReady() {
        return this.inputFormat != null && (OooOOO0() || this.outputIndex >= 0 || (this.codecHotswapDeadlineMs != C.TIME_UNSET && SystemClock.elapsedRealtime() < this.codecHotswapDeadlineMs));
    }

    public final long o000oOoO() {
        return this.outputStreamOffsetUs;
    }

    public final boolean o00O0O(int i) {
        C4168Oooo00O OooO0OO = OooO0OO();
        this.noDataBuffer.Wja3o2vx62();
        int OooOo0O = OooOo0O(OooO0OO, this.noDataBuffer, i | 4);
        if (OooOo0O == -5) {
            OooooOO(OooO0OO);
            return true;
        } else if (OooOo0O != -4 || !this.noDataBuffer.DxDJysLV5r(4)) {
            return false;
        } else {
            this.inputStreamEnded = true;
            o0OoOo0();
            return false;
        }
    }

    public final void o00Oo0() {
        try {
            OooO0OO oooO0OO = this.codec;
            if (oooO0OO != null) {
                oooO0OO.release();
                this.o0000OO0.Wja3o2vx62++;
                OooooO0(this.codecInfo.HISPj7KHQ7);
            }
            this.codec = null;
            try {
                MediaCrypto mediaCrypto2 = this.mediaCrypto;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
            } finally {
                this.mediaCrypto = null;
                oo000o((C4275OooO0OO) null);
                o00ooo();
            }
        } catch (Throwable th) {
            this.codec = null;
            MediaCrypto mediaCrypto3 = this.mediaCrypto;
            if (mediaCrypto3 != null) {
                mediaCrypto3.release();
            }
            throw th;
        } finally {
            this.mediaCrypto = null;
            oo000o((C4275OooO0OO) null);
            o00ooo();
        }
    }

    public void o00Ooo() {
    }

    public void o00o0O() {
        this.inputIndex = -1;
        this.buffer.o0000OO = null;
        this.outputIndex = -1;
        this.outputBuffer = null;
        this.codecHotswapDeadlineMs = C.TIME_UNSET;
        this.codecReceivedEos = false;
        this.codecReceivedBuffers = false;
        this.codecNeedsAdaptationWorkaroundBuffer = false;
        this.shouldSkipAdaptationWorkaroundOutputBuffer = false;
        this.isDecodeOnlyOutputBuffer = false;
        this.isLastOutputBuffer = false;
        this.decodeOnlyPresentationTimestamps.clear();
        this.largestQueuedPresentationTimeUs = C.TIME_UNSET;
        this.lastBufferInStreamPresentationTimeUs = C.TIME_UNSET;
        cWbN6pumKk cwbn6pumkk = this.c2Mp3TimestampTracker;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.Wja3o2vx62();
        }
        this.codecDrainState = 0;
        this.codecDrainAction = 0;
        this.codecReconfigurationState = this.codecReconfigured ? 1 : 0;
    }

    public final void o00oO0O() {
        this.pendingOutputEndOfStream = true;
    }

    public final void o00oO0o(long j) {
        this.outputStreamOffsetUs = j;
        if (j != C.TIME_UNSET) {
            Oooooo0();
        }
    }

    public final void o00ooo() {
        o00o0O();
        this.pendingPlaybackException = null;
        this.c2Mp3TimestampTracker = null;
        this.availableCodecInfos = null;
        this.codecInfo = null;
        this.codecInputFormat = null;
        this.codecOutputMediaFormat = null;
        this.codecOutputMediaFormatChanged = false;
        this.codecHasOutputMediaFormat = false;
        this.codecOperatingRate = -1.0f;
        this.codecAdaptationWorkaroundMode = 0;
        this.codecNeedsDiscardToSpsWorkaround = false;
        this.codecNeedsFlushWorkaround = false;
        this.codecNeedsSosFlushWorkaround = false;
        this.codecNeedsEosFlushWorkaround = false;
        this.codecNeedsEosOutputExceptionWorkaround = false;
        this.codecNeedsEosBufferTimestampWorkaround = false;
        this.codecNeedsMonoChannelCountWorkaround = false;
        this.codecNeedsEosPropagation = false;
        this.codecReconfigured = false;
        this.codecReconfigurationState = 0;
        this.mediaCryptoRequiresSecureDecoder = false;
    }

    public final void o0OO00O() {
        try {
            this.mediaCrypto.setMediaDrmSession(OoooO(this.sourceDrmSession).Wja3o2vx62);
            oo000o(this.sourceDrmSession);
            this.codecDrainState = 0;
            this.codecDrainAction = 0;
        } catch (MediaCryptoException e) {
            throw SJowARcXwM(e, this.inputFormat, false, 6006);
        }
    }

    public abstract int o0OOO0o(C4479OooO0oo oooO0oo, Oooo000 oooo000);

    public final boolean o0Oo0oo(Oooo000 oooo000) {
        if (!(C4650Oooo0o0.HISPj7KHQ7 < 23 || this.codec == null || this.codecDrainAction == 3 || OooO0o() == 0)) {
            float OoooO00 = OoooO00(this.targetPlaybackSpeed, OooO0oo());
            float f = this.codecOperatingRate;
            if (f == OoooO00) {
                return true;
            }
            if (OoooO00 == -1.0f) {
                if (this.codecReceivedBuffers) {
                    this.codecDrainState = 1;
                    this.codecDrainAction = 3;
                    return false;
                }
                o00Oo0();
                OoooOoO();
                return false;
            } else if (f == -1.0f && OoooO00 <= this.assumedMinimumCodecOperatingRate) {
                return true;
            } else {
                Bundle bundle = new Bundle();
                bundle.putFloat("operating-rate", OoooO00);
                this.codec.HISPj7KHQ7(bundle);
                this.codecOperatingRate = OoooO00;
            }
        }
        return true;
    }

    public final void o0OoOo0() {
        int i = this.codecDrainAction;
        if (i == 1) {
            Oooo0OO();
        } else if (i == 2) {
            Oooo0OO();
            o0OO00O();
        } else if (i != 3) {
            this.outputStreamEnded = true;
            o00Ooo();
        } else {
            o00Oo0();
            OoooOoO();
        }
    }

    public final void o0ooOO0(ExoPlaybackException exoPlaybackException) {
        this.pendingPlaybackException = exoPlaybackException;
    }

    public boolean o0ooOOo(C4477OooO0o0 oooO0o0) {
        return true;
    }

    public boolean o0ooOoO(Oooo000 oooo000) {
        return false;
    }

    public final void oo000o(C4275OooO0OO oooO0OO) {
        C4275OooO0OO oooO0OO2 = this.codecDrmSession;
        if (oooO0OO2 != oooO0OO) {
            if (oooO0OO != null) {
                oooO0OO.R7N8DF4OVS((C4277OooO0o) null);
            }
            if (oooO0OO2 != null) {
                oooO0OO2.BsUTWEAMAI((C4277OooO0o) null);
            }
        }
        this.codecDrmSession = oooO0OO;
    }

    public final void oo0o0Oo(long j) {
        Object DxDJysLV5r;
        C4648Oooo0O0 oooo0O0 = this.formatQueue;
        synchronized (oooo0O0) {
            DxDJysLV5r = oooo0O0.DxDJysLV5r(j, true);
        }
        Oooo000 oooo000 = (Oooo000) DxDJysLV5r;
        if (oooo000 == null && this.codecOutputMediaFormatChanged) {
            oooo000 = (Oooo000) this.formatQueue.BsUTWEAMAI();
        }
        if (oooo000 != null) {
            this.outputFormat = oooo000;
        } else if (!this.codecOutputMediaFormatChanged || this.outputFormat == null) {
            return;
        }
        OooooOo(this.outputFormat, this.codecOutputMediaFormat);
        this.codecOutputMediaFormatChanged = false;
    }

    public abstract boolean ooOO(long j, long j2, OooO0OO oooO0OO, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Oooo000 oooo000);

    public final void render(long j, long j2) {
        boolean z = false;
        if (this.pendingOutputEndOfStream) {
            this.pendingOutputEndOfStream = false;
            o0OoOo0();
        }
        ExoPlaybackException exoPlaybackException = this.pendingPlaybackException;
        if (exoPlaybackException == null) {
            try {
                if (this.outputStreamEnded) {
                    o00Ooo();
                } else if (this.inputFormat != null || o00O0O(2)) {
                    OoooOoO();
                    if (this.bypassEnabled) {
                        C3595DxDJysLV5r.OooOO0("bypassRender");
                        while (OooOooO(j, j2)) {
                        }
                        C3595DxDJysLV5r.OooOo00();
                    } else if (this.codec != null) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        C3595DxDJysLV5r.OooOO0("drainAndFeed");
                        while (Oooo0(j, j2)) {
                            if (this.renderTimeLimitMs != C.TIME_UNSET) {
                                if (SystemClock.elapsedRealtime() - elapsedRealtime >= this.renderTimeLimitMs) {
                                    break;
                                }
                            }
                        }
                        while (Oooo0O0()) {
                            if (this.renderTimeLimitMs != C.TIME_UNSET) {
                                if (SystemClock.elapsedRealtime() - elapsedRealtime >= this.renderTimeLimitMs) {
                                    break;
                                }
                            }
                        }
                        C3595DxDJysLV5r.OooOo00();
                    } else {
                        this.o0000OO0.DxDJysLV5r += OooOoOO(j);
                        o00O0O(1);
                    }
                    synchronized (this.o0000OO0) {
                    }
                }
            } catch (IllegalStateException e) {
                int i = C4650Oooo0o0.HISPj7KHQ7;
                if (i < 21 || !(e instanceof MediaCodec.CodecException)) {
                    StackTraceElement[] stackTrace = e.getStackTrace();
                    if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                        throw e;
                    }
                }
                Ooooo00(e);
                if (i >= 21) {
                    if (e instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e).isRecoverable() : false) {
                        z = true;
                    }
                }
                if (z) {
                    o00Oo0();
                }
                throw SJowARcXwM(Oooo000(e, this.codecInfo), this.inputFormat, z, 4003);
            }
        } else {
            this.pendingPlaybackException = null;
            throw exoPlaybackException;
        }
    }

    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }
}
