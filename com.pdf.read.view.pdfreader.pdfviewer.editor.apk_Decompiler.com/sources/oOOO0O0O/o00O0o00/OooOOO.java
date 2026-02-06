package oOOO0O0O.o00O0O00;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Wja3o2vx62;
import androidx.media3.decoder.DecoderInputBuffer$InsufficientCapacityException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1917OooOo0;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O00Oo.C1932Wja3o2vx62;
import oOOO0O0O.o00O00o0.C2006Ooooooo;
import oOOO0O0O.o00O00o0.OooO00o;
import oOOO0O0O.o00O00o0.Oooo0;
import oOOO0O0O.o00O00o0.OyIbF7L6XB;
import oOOO0O0O.o00O00o0.SJowARcXwM;
import oOOO0O0O.o00O00oO.C2053OoooO0O;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oo00o.C3521OooO0o0;
import oOOO0O0O.oo00o.C3523OooO0oo;
import oOOO0O0O.oo00o.C3530OooOo0O;

public abstract class OooOOO extends SJowARcXwM {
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
    private static final int RECONFIGURATION_STATE_NONE = 0;
    private static final int RECONFIGURATION_STATE_QUEUE_PENDING = 2;
    private static final int RECONFIGURATION_STATE_WRITE_PENDING = 1;
    private static final String TAG = "MediaCodecRenderer";
    private final float assumedMinimumCodecOperatingRate;
    private ArrayDeque<OooO0o> availableCodecInfos;
    private final C1930R7N8DF4OVS buffer = new C1930R7N8DF4OVS(0);
    private final SJowARcXwM bypassBatchBuffer;
    private boolean bypassDrainAndReinitialize;
    private boolean bypassEnabled;
    private final C1930R7N8DF4OVS bypassSampleBuffer = new C1930R7N8DF4OVS(2);
    private boolean bypassSampleBufferPending;
    private C2066OooO0Oo codec;
    private int codecAdaptationWorkaroundMode;
    private final OooO0O0 codecAdapterFactory;
    private int codecDrainAction;
    private int codecDrainState;
    private C3521OooO0o0 codecDrmSession;
    private boolean codecHasOutputMediaFormat;
    private long codecHotswapDeadlineMs;
    private OooO0o codecInfo;
    private Wja3o2vx62 codecInputFormat;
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
    private MediaFormat codecOutputMediaFormat;
    private boolean codecOutputMediaFormatChanged;
    private boolean codecReceivedBuffers;
    private boolean codecReceivedEos;
    private int codecReconfigurationState;
    private boolean codecReconfigured;
    private boolean codecRegisteredOnBufferAvailableListener;
    private float currentPlaybackSpeed;
    private final boolean enableDecoderFallback;
    private Wja3o2vx62 inputFormat;
    private int inputIndex;
    private boolean inputStreamEnded;
    private boolean isDecodeOnlyOutputBuffer;
    private boolean isLastOutputBuffer;
    private long largestQueuedPresentationTimeUs;
    private long lastBufferInStreamPresentationTimeUs;
    private long lastProcessedOutputBufferTimeUs;
    private final OooOOOO mediaCodecSelector;
    private MediaCrypto mediaCrypto;
    private boolean needToNotifyOutputFormatChangeAfterStreamChange;
    private final C1930R7N8DF4OVS noDataBuffer = new C1930R7N8DF4OVS(0);
    public OyIbF7L6XB o0000OO0;
    private final C2053OoooO0O oggOpusAudioPacketizer;
    private ByteBuffer outputBuffer;
    private final MediaCodec.BufferInfo outputBufferInfo;
    private Wja3o2vx62 outputFormat;
    private int outputIndex;
    private boolean outputStreamEnded;
    private OooOOO0 outputStreamInfo;
    private boolean pendingOutputEndOfStream;
    private final ArrayDeque<OooOOO0> pendingOutputStreamChanges;
    private ExoPlaybackException pendingPlaybackException;
    private MediaCodecRenderer$DecoderInitializationException preferredDecoderInitializationException;
    private long renderTimeLimitMs;
    private boolean shouldSkipAdaptationWorkaroundOutputBuffer;
    private C3521OooO0o0 sourceDrmSession;
    private float targetPlaybackSpeed;
    private boolean waitingForFirstSampleInFormat;
    /* access modifiers changed from: private */
    public C2006Ooooooo wakeupListener;

    /* JADX WARNING: type inference failed for: r1v9, types: [oOOO0O0O.o00O00o0.OyIbF7L6XB, java.lang.Object] */
    public OooOOO(int i, OooO0O0 oooO0O0, OooOOOO oooOOOO, boolean z, float f) {
        super(i);
        this.codecAdapterFactory = oooO0O0;
        oooOOOO.getClass();
        this.mediaCodecSelector = oooOOOO;
        this.enableDecoderFallback = z;
        this.assumedMinimumCodecOperatingRate = f;
        SJowARcXwM sJowARcXwM = new SJowARcXwM();
        this.bypassBatchBuffer = sJowARcXwM;
        this.outputBufferInfo = new MediaCodec.BufferInfo();
        this.currentPlaybackSpeed = 1.0f;
        this.targetPlaybackSpeed = 1.0f;
        this.renderTimeLimitMs = C.TIME_UNSET;
        this.pendingOutputStreamChanges = new ArrayDeque<>();
        this.outputStreamInfo = OooOOO0.BsUTWEAMAI;
        sJowARcXwM.R7N8DF4OVS(0);
        sJowARcXwM.o0000OOO.order(ByteOrder.nativeOrder());
        this.oggOpusAudioPacketizer = new C2053OoooO0O();
        this.codecOperatingRate = -1.0f;
        this.codecAdaptationWorkaroundMode = 0;
        this.codecReconfigurationState = 0;
        this.inputIndex = -1;
        this.outputIndex = -1;
        this.codecHotswapDeadlineMs = C.TIME_UNSET;
        this.largestQueuedPresentationTimeUs = C.TIME_UNSET;
        this.lastBufferInStreamPresentationTimeUs = C.TIME_UNSET;
        this.lastProcessedOutputBufferTimeUs = C.TIME_UNSET;
        this.codecDrainState = 0;
        this.codecDrainAction = 0;
        this.o0000OO0 = new Object();
    }

    public final int BsUTWEAMAI(Wja3o2vx62 wja3o2vx62) {
        try {
            return o0000oO(this.mediaCodecSelector, wja3o2vx62);
        } catch (MediaCodecUtil$DecoderQueryException e) {
            throw OooO0OO(e, wja3o2vx62);
        }
    }

    public final long OooO00o(long j, long j2) {
        return Oooooo(j, j2);
    }

    public void OooOo(long j, boolean z) {
        this.inputStreamEnded = false;
        this.outputStreamEnded = false;
        this.pendingOutputEndOfStream = false;
        if (this.bypassEnabled) {
            this.bypassBatchBuffer.Wja3o2vx62();
            this.bypassSampleBuffer.Wja3o2vx62();
            this.bypassSampleBufferPending = false;
            this.oggOpusAudioPacketizer.Wja3o2vx62();
        } else if (OoooOo0()) {
            o00oO0O();
        }
        if (this.outputStreamInfo.DxDJysLV5r.cWbN6pumKk() > 0) {
            this.waitingForFirstSampleInFormat = true;
        }
        this.outputStreamInfo.DxDJysLV5r.Wja3o2vx62();
        this.pendingOutputStreamChanges.clear();
    }

    public void OooOo0O() {
        this.inputFormat = null;
        o00000oO(OooOOO0.BsUTWEAMAI);
        this.pendingOutputStreamChanges.clear();
        OoooOo0();
    }

    public void OooOoOO() {
        try {
            OoooO();
            o00000O();
            C3521OooO0o0 oooO0o0 = this.sourceDrmSession;
            if (!(oooO0o0 == null || oooO0o0 == null)) {
                oooO0o0.BsUTWEAMAI((C3523OooO0oo) null);
            }
            this.sourceDrmSession = null;
        } catch (Throwable th) {
            C3521OooO0o0 oooO0o02 = this.sourceDrmSession;
            if (!(oooO0o02 == null || oooO0o02 == null)) {
                oooO0o02.BsUTWEAMAI((C3523OooO0oo) null);
            }
            this.sourceDrmSession = null;
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0036, code lost:
        if (r5 >= r1) goto L_0x0038;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOooO(androidx.media3.common.Wja3o2vx62[] r13, long r14, long r16) {
        /*
            r12 = this;
            r0 = r12
            oOOO0O0O.o00O0O00.OooOOO0 r1 = r0.outputStreamInfo
            long r1 = r1.eyd3OXAZgV
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x0020
            oOOO0O0O.o00O0O00.OooOOO0 r1 = new oOOO0O0O.o00O0O00.OooOOO0
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.o00000oO(r1)
            goto L_0x0065
        L_0x0020:
            java.util.ArrayDeque<oOOO0O0O.o00O0O00.OooOOO0> r1 = r0.pendingOutputStreamChanges
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x0055
            long r1 = r0.largestQueuedPresentationTimeUs
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x0038
            long r5 = r0.lastProcessedOutputBufferTimeUs
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 == 0) goto L_0x0055
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 < 0) goto L_0x0055
        L_0x0038:
            oOOO0O0O.o00O0O00.OooOOO0 r1 = new oOOO0O0O.o00O0O00.OooOOO0
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.o00000oO(r1)
            oOOO0O0O.o00O0O00.OooOOO0 r1 = r0.outputStreamInfo
            long r1 = r1.eyd3OXAZgV
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x0065
            r12.o000OOo()
            goto L_0x0065
        L_0x0055:
            java.util.ArrayDeque<oOOO0O0O.o00O0O00.OooOOO0> r1 = r0.pendingOutputStreamChanges
            oOOO0O0O.o00O0O00.OooOOO0 r9 = new oOOO0O0O.o00O0O00.OooOOO0
            long r3 = r0.largestQueuedPresentationTimeUs
            r2 = r9
            r5 = r14
            r7 = r16
            r2.<init>(r3, r5, r7)
            r1.add(r9)
        L_0x0065:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0O00.OooOOO.OooOooO(androidx.media3.common.Wja3o2vx62[], long, long):void");
    }

    public final void OoooO() {
        this.bypassDrainAndReinitialize = false;
        this.bypassBatchBuffer.Wja3o2vx62();
        this.bypassSampleBuffer.Wja3o2vx62();
        this.bypassSampleBufferPending = false;
        this.bypassEnabled = false;
        this.oggOpusAudioPacketizer.Wja3o2vx62();
    }

    public abstract OooO00o OoooO0(OooO0o oooO0o, Wja3o2vx62 wja3o2vx62, Wja3o2vx62 wja3o2vx622);

    public final boolean OoooO00(long j, long j2) {
        boolean z;
        C8253OooO0Oo.OooOOO0(!this.outputStreamEnded);
        if (this.bypassBatchBuffer.OooO0O0()) {
            SJowARcXwM sJowARcXwM = this.bypassBatchBuffer;
            ByteBuffer byteBuffer = sJowARcXwM.o0000OOO;
            int i = this.outputIndex;
            int OooO00o = sJowARcXwM.OooO00o();
            long j3 = this.bypassBatchBuffer.o0000Oo0;
            boolean o00oO0o = o00oO0o(OooOO0(), this.bypassBatchBuffer.OyIbF7L6XB());
            boolean eyd3OXAZgV = this.bypassBatchBuffer.eyd3OXAZgV(4);
            Wja3o2vx62 wja3o2vx62 = this.outputFormat;
            wja3o2vx62.getClass();
            if (!o00000(j, j2, (C2066OooO0Oo) null, byteBuffer, i, 0, OooO00o, j3, o00oO0o, eyd3OXAZgV, wja3o2vx62)) {
                return false;
            }
            o0O0O00(this.bypassBatchBuffer.OyIbF7L6XB());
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
            C8253OooO0Oo.OooOOO0(this.bypassBatchBuffer.SJowARcXwM(this.bypassSampleBuffer));
            this.bypassSampleBufferPending = z;
        }
        if (this.bypassDrainAndReinitialize) {
            if (this.bypassBatchBuffer.OooO0O0()) {
                return true;
            }
            OoooO();
            this.bypassDrainAndReinitialize = z;
            o00oO0O();
            if (!this.bypassEnabled) {
                return z;
            }
        }
        C8253OooO0Oo.OooOOO0(!this.inputStreamEnded);
        Oooo0 OooO = OooO();
        this.bypassSampleBuffer.Wja3o2vx62();
        while (true) {
            this.bypassSampleBuffer.Wja3o2vx62();
            int OooOooo = OooOooo(OooO, this.bypassSampleBuffer, z ? 1 : 0);
            if (OooOooo != -5) {
                if (OooOooo == -4) {
                    if (!this.bypassSampleBuffer.eyd3OXAZgV(4)) {
                        this.largestQueuedPresentationTimeUs = Math.max(this.largestQueuedPresentationTimeUs, this.bypassSampleBuffer.o0000Oo0);
                        if (OooOOo0() || this.buffer.eyd3OXAZgV(536870912)) {
                            this.lastBufferInStreamPresentationTimeUs = this.largestQueuedPresentationTimeUs;
                        }
                        if (this.waitingForFirstSampleInFormat) {
                            Wja3o2vx62 wja3o2vx622 = this.inputFormat;
                            wja3o2vx622.getClass();
                            this.outputFormat = wja3o2vx622;
                            if (Objects.equals(wja3o2vx622.OooO0o0, MimeTypes.AUDIO_OPUS) && !this.outputFormat.OooO0oo.isEmpty()) {
                                byte[] bArr = (byte[]) this.outputFormat.OooO0oo.get(z);
                                byte b2 = (bArr[10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
                                Wja3o2vx62 wja3o2vx623 = this.outputFormat;
                                wja3o2vx623.getClass();
                                OooOO0O oooOO0O = new OooOO0O(wja3o2vx623);
                                oooOO0O.Oooo0o(b2);
                                this.outputFormat = new Wja3o2vx62(oooOO0O);
                            }
                            o0OO00O(this.outputFormat, (MediaFormat) null);
                            this.waitingForFirstSampleInFormat = z;
                        }
                        this.bypassSampleBuffer.cWbN6pumKk();
                        Wja3o2vx62 wja3o2vx624 = this.outputFormat;
                        if (wja3o2vx624 != null && Objects.equals(wja3o2vx624.OooO0o0, MimeTypes.AUDIO_OPUS)) {
                            if (this.bypassSampleBuffer.eyd3OXAZgV(268435456)) {
                                C1930R7N8DF4OVS r7n8df4ovs = this.bypassSampleBuffer;
                                r7n8df4ovs.o0000OO0 = this.outputFormat;
                                o00Ooo(r7n8df4ovs);
                            }
                            long OooOO0 = OooOO0();
                            C1930R7N8DF4OVS r7n8df4ovs2 = this.bypassSampleBuffer;
                            if (OooOO0 - r7n8df4ovs2.o0000Oo0 <= 80000) {
                                C2053OoooO0O ooooO0O = this.oggOpusAudioPacketizer;
                                Wja3o2vx62 wja3o2vx625 = this.outputFormat;
                                wja3o2vx625.getClass();
                                ooooO0O.HISPj7KHQ7(r7n8df4ovs2, wja3o2vx625.OooO0oo);
                            }
                        }
                        if (this.bypassBatchBuffer.OooO0O0()) {
                            long OooOO02 = OooOO0();
                            if (o00oO0o(OooOO02, this.bypassBatchBuffer.OyIbF7L6XB()) != o00oO0o(OooOO02, this.bypassSampleBuffer.o0000Oo0)) {
                                break;
                            }
                        }
                        if (!this.bypassBatchBuffer.SJowARcXwM(this.bypassSampleBuffer)) {
                            break;
                        }
                    } else {
                        this.inputStreamEnded = true;
                        this.lastBufferInStreamPresentationTimeUs = this.largestQueuedPresentationTimeUs;
                        break;
                    }
                } else if (OooOooo != -3) {
                    throw new IllegalStateException();
                } else if (OooOOo0()) {
                    this.lastBufferInStreamPresentationTimeUs = this.largestQueuedPresentationTimeUs;
                }
            } else {
                o0Oo0oo(OooO);
                break;
            }
        }
        this.bypassSampleBufferPending = true;
        if (this.bypassBatchBuffer.OooO0O0()) {
            this.bypassBatchBuffer.cWbN6pumKk();
        }
        if (this.bypassBatchBuffer.OooO0O0() || this.inputStreamEnded || this.bypassDrainAndReinitialize) {
            return true;
        }
        return z;
    }

    public MediaCodecDecoderException OoooO0O(IllegalStateException illegalStateException, OooO0o oooO0o) {
        return new MediaCodecDecoderException(illegalStateException, oooO0o);
    }

    public final boolean OoooOO0() {
        if (this.codecReceivedBuffers) {
            this.codecDrainState = 1;
            if (this.codecNeedsFlushWorkaround || this.codecNeedsEosFlushWorkaround) {
                this.codecDrainAction = 3;
                return false;
            }
            this.codecDrainAction = 2;
        } else {
            o0000O0O();
        }
        return true;
    }

    public final boolean OoooOOO() {
        C2066OooO0Oo oooO0Oo = this.codec;
        if (oooO0Oo == null || this.codecDrainState == 2 || this.inputStreamEnded) {
            return false;
        }
        if (this.inputIndex < 0) {
            int SJowARcXwM = oooO0Oo.SJowARcXwM();
            this.inputIndex = SJowARcXwM;
            if (SJowARcXwM < 0) {
                return false;
            }
            this.buffer.o0000OOO = oooO0Oo.DxDJysLV5r(SJowARcXwM);
            this.buffer.Wja3o2vx62();
        }
        if (this.codecDrainState == 1) {
            if (!this.codecNeedsEosPropagation) {
                this.codecReceivedEos = true;
                oooO0Oo.Wja3o2vx62(this.inputIndex, 0, 4, 0);
                this.inputIndex = -1;
                this.buffer.o0000OOO = null;
            }
            this.codecDrainState = 2;
            return false;
        } else if (this.codecNeedsAdaptationWorkaroundBuffer) {
            this.codecNeedsAdaptationWorkaroundBuffer = false;
            ByteBuffer byteBuffer = this.buffer.o0000OOO;
            byteBuffer.getClass();
            byte[] bArr = ADAPTATION_WORKAROUND_BUFFER;
            byteBuffer.put(bArr);
            oooO0Oo.Wja3o2vx62(this.inputIndex, bArr.length, 0, 0);
            this.inputIndex = -1;
            this.buffer.o0000OOO = null;
            this.codecReceivedBuffers = true;
            return true;
        } else {
            if (this.codecReconfigurationState == 1) {
                int i = 0;
                while (true) {
                    Wja3o2vx62 wja3o2vx62 = this.codecInputFormat;
                    wja3o2vx62.getClass();
                    if (i >= wja3o2vx62.OooO0oo.size()) {
                        break;
                    }
                    ByteBuffer byteBuffer2 = this.buffer.o0000OOO;
                    byteBuffer2.getClass();
                    byteBuffer2.put((byte[]) this.codecInputFormat.OooO0oo.get(i));
                    i++;
                }
                this.codecReconfigurationState = 2;
            }
            ByteBuffer byteBuffer3 = this.buffer.o0000OOO;
            byteBuffer3.getClass();
            int position = byteBuffer3.position();
            Oooo0 OooO = OooO();
            try {
                int OooOooo = OooOooo(OooO, this.buffer, 0);
                if (OooOooo == -3) {
                    if (OooOOo0()) {
                        this.lastBufferInStreamPresentationTimeUs = this.largestQueuedPresentationTimeUs;
                    }
                    return false;
                } else if (OooOooo == -5) {
                    if (this.codecReconfigurationState == 2) {
                        this.buffer.Wja3o2vx62();
                        this.codecReconfigurationState = 1;
                    }
                    o0Oo0oo(OooO);
                    return true;
                } else if (this.buffer.eyd3OXAZgV(4)) {
                    this.lastBufferInStreamPresentationTimeUs = this.largestQueuedPresentationTimeUs;
                    if (this.codecReconfigurationState == 2) {
                        this.buffer.Wja3o2vx62();
                        this.codecReconfigurationState = 1;
                    }
                    this.inputStreamEnded = true;
                    if (!this.codecReceivedBuffers) {
                        o000000o();
                        return false;
                    }
                    try {
                        if (!this.codecNeedsEosPropagation) {
                            this.codecReceivedEos = true;
                            oooO0Oo.Wja3o2vx62(this.inputIndex, 0, 4, 0);
                            this.inputIndex = -1;
                            this.buffer.o0000OOO = null;
                        }
                        return false;
                    } catch (MediaCodec.CryptoException e) {
                        throw OooO0Oo(e, this.inputFormat, false, C1919OooOo0o.OooO(e.getErrorCode()));
                    }
                } else if (this.codecReceivedBuffers || this.buffer.eyd3OXAZgV(1)) {
                    boolean eyd3OXAZgV = this.buffer.eyd3OXAZgV(1073741824);
                    if (eyd3OXAZgV) {
                        this.buffer.o0000OO.Wja3o2vx62(position);
                    }
                    if (this.codecNeedsDiscardToSpsWorkaround && !eyd3OXAZgV) {
                        ByteBuffer byteBuffer4 = this.buffer.o0000OOO;
                        byteBuffer4.getClass();
                        int position2 = byteBuffer4.position();
                        int i2 = 0;
                        int i3 = 0;
                        while (true) {
                            int i4 = i2 + 1;
                            if (i4 >= position2) {
                                byteBuffer4.clear();
                                break;
                            }
                            byte b2 = byteBuffer4.get(i2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                            if (i3 == 3) {
                                if (b2 == 1 && (byteBuffer4.get(i4) & 31) == 7) {
                                    ByteBuffer duplicate = byteBuffer4.duplicate();
                                    duplicate.position(i2 - 3);
                                    duplicate.limit(position2);
                                    byteBuffer4.position(0);
                                    byteBuffer4.put(duplicate);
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
                        ByteBuffer byteBuffer5 = this.buffer.o0000OOO;
                        byteBuffer5.getClass();
                        if (byteBuffer5.position() == 0) {
                            return true;
                        }
                        this.codecNeedsDiscardToSpsWorkaround = false;
                    }
                    long j = this.buffer.o0000Oo0;
                    if (this.waitingForFirstSampleInFormat) {
                        if (!this.pendingOutputStreamChanges.isEmpty()) {
                            C1917OooOo0 oooOo0 = this.pendingOutputStreamChanges.peekLast().DxDJysLV5r;
                            Wja3o2vx62 wja3o2vx622 = this.inputFormat;
                            wja3o2vx622.getClass();
                            oooOo0.HISPj7KHQ7(j, wja3o2vx622);
                        } else {
                            C1917OooOo0 oooOo02 = this.outputStreamInfo.DxDJysLV5r;
                            Wja3o2vx62 wja3o2vx623 = this.inputFormat;
                            wja3o2vx623.getClass();
                            oooOo02.HISPj7KHQ7(j, wja3o2vx623);
                        }
                        this.waitingForFirstSampleInFormat = false;
                    }
                    this.largestQueuedPresentationTimeUs = Math.max(this.largestQueuedPresentationTimeUs, j);
                    if (OooOOo0() || this.buffer.eyd3OXAZgV(536870912)) {
                        this.lastBufferInStreamPresentationTimeUs = this.largestQueuedPresentationTimeUs;
                    }
                    this.buffer.cWbN6pumKk();
                    if (this.buffer.eyd3OXAZgV(268435456)) {
                        o00Ooo(this.buffer);
                    }
                    o000000(this.buffer);
                    int Ooooo00 = Ooooo00(this.buffer);
                    if (eyd3OXAZgV) {
                        try {
                            oooO0Oo.R7N8DF4OVS(this.inputIndex, this.buffer.o0000OO, j, Ooooo00);
                        } catch (MediaCodec.CryptoException e2) {
                            throw OooO0Oo(e2, this.inputFormat, false, C1919OooOo0o.OooO(e2.getErrorCode()));
                        }
                    } else {
                        int i5 = this.inputIndex;
                        ByteBuffer byteBuffer6 = this.buffer.o0000OOO;
                        byteBuffer6.getClass();
                        oooO0Oo.Wja3o2vx62(i5, byteBuffer6.limit(), Ooooo00, j);
                    }
                    this.inputIndex = -1;
                    this.buffer.o0000OOO = null;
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
                o0ooOOo(e3);
                o00000O0(0);
                OoooOOo();
                return true;
            }
        }
    }

    public final void OoooOOo() {
        try {
            C2066OooO0Oo oooO0Oo = this.codec;
            C8253OooO0Oo.OooOOOO(oooO0Oo);
            oooO0Oo.flush();
        } finally {
            o00000Oo();
        }
    }

    public final boolean OoooOo0() {
        if (this.codec == null) {
            return false;
        }
        int i = this.codecDrainAction;
        if (i == 3 || this.codecNeedsFlushWorkaround || ((this.codecNeedsSosFlushWorkaround && !this.codecHasOutputMediaFormat) || (this.codecNeedsEosFlushWorkaround && this.codecReceivedEos))) {
            o00000O();
            return true;
        }
        if (i == 2) {
            int i2 = C1919OooOo0o.HISPj7KHQ7;
            C8253OooO0Oo.OooOOO0(i2 >= 23);
            if (i2 >= 23) {
                try {
                    o0000O0O();
                } catch (ExoPlaybackException e) {
                    OooO.cWbN6pumKk(TAG, "Failed to update the DRM session, releasing the codec instead.", e);
                    o00000O();
                    return true;
                }
            }
        }
        OoooOOo();
        return false;
    }

    public final List OoooOoO(boolean z) {
        Wja3o2vx62 wja3o2vx62 = this.inputFormat;
        wja3o2vx62.getClass();
        ArrayList Oooooo0 = Oooooo0(this.mediaCodecSelector, wja3o2vx62, z);
        if (Oooooo0.isEmpty() && z) {
            Oooooo0 = Oooooo0(this.mediaCodecSelector, wja3o2vx62, false);
            if (!Oooooo0.isEmpty()) {
                OooO.R7N8DF4OVS(TAG, "Drm session requires secure decoder for " + wja3o2vx62.OooO0o0 + ", but no secure decoder available. Trying to proceed with " + Oooooo0 + ".");
            }
        }
        return Oooooo0;
    }

    public final C2066OooO0Oo OoooOoo() {
        return this.codec;
    }

    public int Ooooo00(C1930R7N8DF4OVS r7n8df4ovs) {
        return 0;
    }

    public final OooO0o Ooooo0o() {
        return this.codecInfo;
    }

    public boolean OooooO0() {
        return false;
    }

    public abstract float OooooOO(float f, Wja3o2vx62[] wja3o2vx62Arr);

    public final MediaFormat OooooOo() {
        return this.codecOutputMediaFormat;
    }

    public long Oooooo(long j, long j2) {
        return 10000;
    }

    public abstract ArrayList Oooooo0(OooOOOO oooOOOO, Wja3o2vx62 wja3o2vx62, boolean z);

    public final long OoooooO() {
        return this.lastBufferInStreamPresentationTimeUs;
    }

    public abstract OooO00o Ooooooo(OooO0o oooO0o, Wja3o2vx62 wja3o2vx62, MediaCrypto mediaCrypto2, float f);

    public void Wja3o2vx62(float f, float f2) {
        this.currentPlaybackSpeed = f;
        this.targetPlaybackSpeed = f2;
        o0000O0(this.codecInputFormat);
    }

    public void handleMessage(int i, Object obj) {
        if (i == 11) {
            this.wakeupListener = (C2006Ooooooo) obj;
        }
    }

    public boolean isEnded() {
        return this.outputStreamEnded;
    }

    public boolean isReady() {
        if (this.inputFormat != null) {
            if (!OooOo00() && this.outputIndex < 0) {
                if (this.codecHotswapDeadlineMs != C.TIME_UNSET) {
                    OooO0oO();
                    if (SystemClock.elapsedRealtime() < this.codecHotswapDeadlineMs) {
                        return true;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void o0000(ExoPlaybackException exoPlaybackException) {
        this.pendingPlaybackException = exoPlaybackException;
    }

    public abstract boolean o00000(long j, long j2, C2066OooO0Oo oooO0Oo, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Wja3o2vx62 wja3o2vx62);

    public void o000000(C1930R7N8DF4OVS r7n8df4ovs) {
    }

    public void o000000O(Wja3o2vx62 wja3o2vx62) {
    }

    public final void o000000o() {
        int i = this.codecDrainAction;
        if (i == 1) {
            OoooOOo();
        } else if (i == 2) {
            OoooOOo();
            o0000O0O();
        } else if (i != 3) {
            this.outputStreamEnded = true;
            o00000OO();
        } else {
            o00000O();
            o00oO0O();
        }
    }

    public final void o00000O() {
        try {
            C2066OooO0Oo oooO0Oo = this.codec;
            if (oooO0Oo != null) {
                oooO0Oo.release();
                this.o0000OO0.Wja3o2vx62++;
                OooO0o oooO0o = this.codecInfo;
                oooO0o.getClass();
                o0OOO0o(oooO0o.HISPj7KHQ7);
            }
            this.codec = null;
            try {
                MediaCrypto mediaCrypto2 = this.mediaCrypto;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
            } finally {
                this.mediaCrypto = null;
                o0000Ooo((C3521OooO0o0) null);
                o00000o0();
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
            o0000Ooo((C3521OooO0o0) null);
            o00000o0();
        }
    }

    public final boolean o00000O0(int i) {
        Oooo0 OooO = OooO();
        this.noDataBuffer.Wja3o2vx62();
        int OooOooo = OooOooo(OooO, this.noDataBuffer, i | 4);
        if (OooOooo == -5) {
            o0Oo0oo(OooO);
            return true;
        } else if (OooOooo != -4 || !this.noDataBuffer.eyd3OXAZgV(4)) {
            return false;
        } else {
            this.inputStreamEnded = true;
            o000000o();
            return false;
        }
    }

    public void o00000OO() {
    }

    public void o00000Oo() {
        this.inputIndex = -1;
        this.buffer.o0000OOO = null;
        this.outputIndex = -1;
        this.outputBuffer = null;
        this.codecHotswapDeadlineMs = C.TIME_UNSET;
        this.codecReceivedEos = false;
        this.codecReceivedBuffers = false;
        this.codecNeedsAdaptationWorkaroundBuffer = false;
        this.shouldSkipAdaptationWorkaroundOutputBuffer = false;
        this.isDecodeOnlyOutputBuffer = false;
        this.isLastOutputBuffer = false;
        this.largestQueuedPresentationTimeUs = C.TIME_UNSET;
        this.lastBufferInStreamPresentationTimeUs = C.TIME_UNSET;
        this.lastProcessedOutputBufferTimeUs = C.TIME_UNSET;
        this.codecDrainState = 0;
        this.codecDrainAction = 0;
        this.codecReconfigurationState = this.codecReconfigured ? 1 : 0;
    }

    public final void o00000o0() {
        o00000Oo();
        this.pendingPlaybackException = null;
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
        this.codecRegisteredOnBufferAvailableListener = false;
        this.codecReconfigured = false;
        this.codecReconfigurationState = 0;
    }

    public final void o00000oO(OooOOO0 oooOOO0) {
        this.outputStreamInfo = oooOOO0;
        if (oooOOO0.eyd3OXAZgV != C.TIME_UNSET) {
            this.needToNotifyOutputFormatChangeAfterStreamChange = true;
            oo0o0Oo();
        }
    }

    public final void o00000oo() {
        this.pendingOutputEndOfStream = true;
    }

    public final boolean o0000O0(Wja3o2vx62 wja3o2vx62) {
        if (!(C1919OooOo0o.HISPj7KHQ7 < 23 || this.codec == null || this.codecDrainAction == 3 || OooOOO0() == 0)) {
            float f = this.targetPlaybackSpeed;
            wja3o2vx62.getClass();
            float OooooOO = OooooOO(f, OooOOOO());
            float f2 = this.codecOperatingRate;
            if (f2 == OooooOO) {
                return true;
            }
            if (OooooOO == -1.0f) {
                if (this.codecReceivedBuffers) {
                    this.codecDrainState = 1;
                    this.codecDrainAction = 3;
                    return false;
                }
                o00000O();
                o00oO0O();
                return false;
            } else if (f2 == -1.0f && OooooOO <= this.assumedMinimumCodecOperatingRate) {
                return true;
            } else {
                Bundle bundle = new Bundle();
                bundle.putFloat("operating-rate", OooooOO);
                C2066OooO0Oo oooO0Oo = this.codec;
                oooO0Oo.getClass();
                oooO0Oo.HISPj7KHQ7(bundle);
                this.codecOperatingRate = OooooOO;
            }
        }
        return true;
    }

    public boolean o0000O00(OooO0o oooO0o) {
        return true;
    }

    public final void o0000O0O() {
        C3521OooO0o0 oooO0o0 = this.sourceDrmSession;
        oooO0o0.getClass();
        C1932Wja3o2vx62 eyd3OXAZgV = oooO0o0.eyd3OXAZgV();
        if (eyd3OXAZgV instanceof C3530OooOo0O) {
            try {
                MediaCrypto mediaCrypto2 = this.mediaCrypto;
                mediaCrypto2.getClass();
                mediaCrypto2.setMediaDrmSession(((C3530OooOo0O) eyd3OXAZgV).Wja3o2vx62);
            } catch (MediaCryptoException e) {
                throw OooO0Oo(e, this.inputFormat, false, 6006);
            }
        }
        o0000Ooo(this.sourceDrmSession);
        this.codecDrainState = 0;
        this.codecDrainAction = 0;
    }

    public final void o0000Ooo(C3521OooO0o0 oooO0o0) {
        C3521OooO0o0 oooO0o02 = this.codecDrmSession;
        if (oooO0o02 != oooO0o0) {
            if (oooO0o0 != null) {
                oooO0o0.R7N8DF4OVS((C3523OooO0oo) null);
            }
            if (oooO0o02 != null) {
                oooO0o02.BsUTWEAMAI((C3523OooO0oo) null);
            }
        }
        this.codecDrmSession = oooO0o0;
    }

    public abstract int o0000oO(OooOOOO oooOOOO, Wja3o2vx62 wja3o2vx62);

    public boolean o0000oo(Wja3o2vx62 wja3o2vx62) {
        return false;
    }

    public final void o000OO(long j) {
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.outputStreamInfo.DxDJysLV5r.BsUTWEAMAI(j);
        if (wja3o2vx62 == null && this.needToNotifyOutputFormatChangeAfterStreamChange && this.codecOutputMediaFormat != null) {
            wja3o2vx62 = (Wja3o2vx62) this.outputStreamInfo.DxDJysLV5r.DxDJysLV5r();
        }
        if (wja3o2vx62 != null) {
            this.outputFormat = wja3o2vx62;
        } else if (!this.codecOutputMediaFormatChanged || this.outputFormat == null) {
            return;
        }
        Wja3o2vx62 wja3o2vx622 = this.outputFormat;
        wja3o2vx622.getClass();
        o0OO00O(wja3o2vx622, this.codecOutputMediaFormat);
        this.codecOutputMediaFormatChanged = false;
        this.needToNotifyOutputFormatChangeAfterStreamChange = false;
    }

    public abstract void o000OOo();

    /* JADX WARNING: Removed duplicated region for block: B:87:0x013e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean o000oOoO(long r20, long r22) {
        /*
            r19 = this;
            r15 = r19
            oOOO0O0O.o00O0O00.OooO0Oo r5 = r15.codec
            r5.getClass()
            int r0 = r15.outputIndex
            r14 = 0
            r13 = 1
            if (r0 < 0) goto L_0x000f
            r0 = r13
            goto L_0x0010
        L_0x000f:
            r0 = r14
        L_0x0010:
            if (r0 != 0) goto L_0x00ff
            boolean r0 = r15.codecNeedsEosOutputExceptionWorkaround
            if (r0 == 0) goto L_0x002c
            boolean r0 = r15.codecReceivedEos
            if (r0 == 0) goto L_0x002c
            android.media.MediaCodec$BufferInfo r0 = r15.outputBufferInfo     // Catch:{ IllegalStateException -> 0x0021 }
            int r0 = r5.OyIbF7L6XB(r0)     // Catch:{ IllegalStateException -> 0x0021 }
            goto L_0x0032
        L_0x0021:
            r19.o000000o()
            boolean r0 = r15.outputStreamEnded
            if (r0 == 0) goto L_0x002b
            r19.o00000O()
        L_0x002b:
            return r14
        L_0x002c:
            android.media.MediaCodec$BufferInfo r0 = r15.outputBufferInfo
            int r0 = r5.OyIbF7L6XB(r0)
        L_0x0032:
            if (r0 >= 0) goto L_0x007a
            r1 = -2
            if (r0 != r1) goto L_0x0069
            r15.codecHasOutputMediaFormat = r13
            oOOO0O0O.o00O0O00.OooO0Oo r0 = r15.codec
            r0.getClass()
            android.media.MediaFormat r0 = r0.eyd3OXAZgV()
            int r1 = r15.codecAdaptationWorkaroundMode
            if (r1 == 0) goto L_0x005b
            java.lang.String r1 = "width"
            int r1 = r0.getInteger(r1)
            r2 = 32
            if (r1 != r2) goto L_0x005b
            java.lang.String r1 = "height"
            int r1 = r0.getInteger(r1)
            if (r1 != r2) goto L_0x005b
            r15.shouldSkipAdaptationWorkaroundOutputBuffer = r13
            goto L_0x0068
        L_0x005b:
            boolean r1 = r15.codecNeedsMonoChannelCountWorkaround
            if (r1 == 0) goto L_0x0064
            java.lang.String r1 = "channel-count"
            r0.setInteger(r1, r13)
        L_0x0064:
            r15.codecOutputMediaFormat = r0
            r15.codecOutputMediaFormatChanged = r13
        L_0x0068:
            return r13
        L_0x0069:
            boolean r0 = r15.codecNeedsEosPropagation
            if (r0 == 0) goto L_0x0079
            boolean r0 = r15.inputStreamEnded
            if (r0 != 0) goto L_0x0076
            int r0 = r15.codecDrainState
            r1 = 2
            if (r0 != r1) goto L_0x0079
        L_0x0076:
            r19.o000000o()
        L_0x0079:
            return r14
        L_0x007a:
            boolean r1 = r15.shouldSkipAdaptationWorkaroundOutputBuffer
            if (r1 == 0) goto L_0x0084
            r15.shouldSkipAdaptationWorkaroundOutputBuffer = r14
            r5.OooO00o(r0, r14)
            return r13
        L_0x0084:
            android.media.MediaCodec$BufferInfo r1 = r15.outputBufferInfo
            int r2 = r1.size
            if (r2 != 0) goto L_0x0094
            int r1 = r1.flags
            r1 = r1 & 4
            if (r1 == 0) goto L_0x0094
            r19.o000000o()
            return r14
        L_0x0094:
            r15.outputIndex = r0
            java.nio.ByteBuffer r0 = r5.OooO0O0(r0)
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
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 == 0) goto L_0x00d4
            android.media.MediaCodec$BufferInfo r0 = r15.outputBufferInfo
            long r3 = r0.presentationTimeUs
            r6 = 0
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 != 0) goto L_0x00d4
            int r3 = r0.flags
            r3 = r3 & 4
            if (r3 == 0) goto L_0x00d4
            long r3 = r15.largestQueuedPresentationTimeUs
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 == 0) goto L_0x00d4
            long r3 = r15.lastBufferInStreamPresentationTimeUs
            r0.presentationTimeUs = r3
        L_0x00d4:
            android.media.MediaCodec$BufferInfo r0 = r15.outputBufferInfo
            long r3 = r0.presentationTimeUs
            long r6 = r19.OooOO0()
            int r0 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r0 >= 0) goto L_0x00e2
            r0 = r13
            goto L_0x00e3
        L_0x00e2:
            r0 = r14
        L_0x00e3:
            r15.isDecodeOnlyOutputBuffer = r0
            long r3 = r15.lastBufferInStreamPresentationTimeUs
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L_0x00f5
            android.media.MediaCodec$BufferInfo r0 = r15.outputBufferInfo
            long r0 = r0.presentationTimeUs
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 > 0) goto L_0x00f5
            r0 = r13
            goto L_0x00f6
        L_0x00f5:
            r0 = r14
        L_0x00f6:
            r15.isLastOutputBuffer = r0
            android.media.MediaCodec$BufferInfo r0 = r15.outputBufferInfo
            long r0 = r0.presentationTimeUs
            r15.o000OO(r0)
        L_0x00ff:
            boolean r0 = r15.codecNeedsEosOutputExceptionWorkaround
            if (r0 == 0) goto L_0x0142
            boolean r0 = r15.codecReceivedEos
            if (r0 == 0) goto L_0x0142
            java.nio.ByteBuffer r6 = r15.outputBuffer     // Catch:{ IllegalStateException -> 0x0135 }
            int r7 = r15.outputIndex     // Catch:{ IllegalStateException -> 0x0135 }
            android.media.MediaCodec$BufferInfo r0 = r15.outputBufferInfo     // Catch:{ IllegalStateException -> 0x0135 }
            int r8 = r0.flags     // Catch:{ IllegalStateException -> 0x0135 }
            long r10 = r0.presentationTimeUs     // Catch:{ IllegalStateException -> 0x0135 }
            boolean r12 = r15.isDecodeOnlyOutputBuffer     // Catch:{ IllegalStateException -> 0x0135 }
            boolean r9 = r15.isLastOutputBuffer     // Catch:{ IllegalStateException -> 0x0135 }
            androidx.media3.common.Wja3o2vx62 r3 = r15.outputFormat     // Catch:{ IllegalStateException -> 0x0135 }
            r3.getClass()     // Catch:{ IllegalStateException -> 0x0135 }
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
            boolean r0 = r0.o00000(r1, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14)     // Catch:{ IllegalStateException -> 0x0137 }
            goto L_0x0164
        L_0x0135:
            r18 = r14
        L_0x0137:
            r19.o000000o()
            boolean r0 = r15.outputStreamEnded
            if (r0 == 0) goto L_0x0141
            r19.o00000O()
        L_0x0141:
            return r18
        L_0x0142:
            r16 = r13
            r18 = r14
            java.nio.ByteBuffer r6 = r15.outputBuffer
            int r7 = r15.outputIndex
            android.media.MediaCodec$BufferInfo r0 = r15.outputBufferInfo
            int r8 = r0.flags
            long r10 = r0.presentationTimeUs
            boolean r12 = r15.isDecodeOnlyOutputBuffer
            boolean r13 = r15.isLastOutputBuffer
            androidx.media3.common.Wja3o2vx62 r14 = r15.outputFormat
            r14.getClass()
            r9 = 1
            r0 = r19
            r1 = r20
            r3 = r22
            boolean r0 = r0.o00000(r1, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14)
        L_0x0164:
            if (r0 == 0) goto L_0x0186
            android.media.MediaCodec$BufferInfo r0 = r15.outputBufferInfo
            long r0 = r0.presentationTimeUs
            r15.o0O0O00(r0)
            android.media.MediaCodec$BufferInfo r0 = r15.outputBufferInfo
            int r0 = r0.flags
            r0 = r0 & 4
            if (r0 == 0) goto L_0x0178
            r14 = r16
            goto L_0x017a
        L_0x0178:
            r14 = r18
        L_0x017a:
            r0 = -1
            r15.outputIndex = r0
            r0 = 0
            r15.outputBuffer = r0
            if (r14 != 0) goto L_0x0183
            return r16
        L_0x0183:
            r19.o000000o()
        L_0x0186:
            return r18
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0O00.OooOOO.o000oOoO(long, long):boolean");
    }

    public final float o00O0O() {
        return this.currentPlaybackSpeed;
    }

    public final C2006Ooooooo o00Oo0() {
        return this.wakeupListener;
    }

    public abstract void o00Ooo(C1930R7N8DF4OVS r7n8df4ovs);

    /* JADX WARNING: Code restructure failed: missing block: B:216:0x041a, code lost:
        if ("stvm8".equals(r4) == false) goto L_0x042e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:220:0x042a, code lost:
        if ("OMX.amlogic.avc.decoder.awesome.secure".equals(r5) == false) goto L_0x042e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x03c5  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x03c7  */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x03e6  */
    /* JADX WARNING: Removed duplicated region for block: B:201:0x03e8  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x03f7  */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x03f9  */
    /* JADX WARNING: Removed duplicated region for block: B:213:0x040a  */
    /* JADX WARNING: Removed duplicated region for block: B:227:0x043d  */
    /* JADX WARNING: Removed duplicated region for block: B:228:0x043f  */
    /* JADX WARNING: Removed duplicated region for block: B:278:0x04fe  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o00o0O(oOOO0O0O.o00O0O00.OooO0o r19, android.media.MediaCrypto r20) {
        /*
            r18 = this;
            r7 = r18
            r0 = r19
            r2 = 1
            java.lang.String r3 = "createCodec:"
            androidx.media3.common.Wja3o2vx62 r4 = r7.inputFormat
            r4.getClass()
            java.lang.String r5 = r0.HISPj7KHQ7
            int r6 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r8 = 23
            if (r6 >= r8) goto L_0x0017
            r10 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L_0x0021
        L_0x0017:
            float r10 = r7.targetPlaybackSpeed
            androidx.media3.common.Wja3o2vx62[] r11 = r18.OooOOOO()
            float r10 = r7.OooooOO(r10, r11)
        L_0x0021:
            float r11 = r7.assumedMinimumCodecOperatingRate
            int r11 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r11 > 0) goto L_0x0029
            r10 = -1082130432(0xffffffffbf800000, float:-1.0)
        L_0x0029:
            r7.o000000O(r4)
            r18.OooO0oO()
            long r11 = android.os.SystemClock.elapsedRealtime()
            r13 = r20
            oOOO0O0O.o00O0O00.OooO00o r13 = r7.Ooooooo(r0, r4, r13, r10)
            r14 = 31
            if (r6 < r14) goto L_0x0044
            oOOO0O0O.o00O00o.OooOOOo r14 = r18.OooOO0O()
            oOOO0O0O.o00O0O00.OooOO0O.HISPj7KHQ7(r13, r14)
        L_0x0044:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ all -> 0x006c }
            r14.<init>(r3)     // Catch:{ all -> 0x006c }
            r14.append(r5)     // Catch:{ all -> 0x006c }
            java.lang.String r3 = r14.toString()     // Catch:{ all -> 0x006c }
            android.os.Trace.beginSection(r3)     // Catch:{ all -> 0x006c }
            oOOO0O0O.o00O0O00.OooO0O0 r3 = r7.codecAdapterFactory     // Catch:{ all -> 0x006c }
            oOOO0O0O.o00O0O00.OooO0Oo r3 = r3.OooO0OO(r13)     // Catch:{ all -> 0x006c }
            r7.codec = r3     // Catch:{ all -> 0x006c }
            r13 = 21
            if (r6 < r13) goto L_0x006f
            oOOO0O0O.o00O0O00.OooOO0o r6 = new oOOO0O0O.o00O0O00.OooOO0o     // Catch:{ all -> 0x006c }
            r6.<init>(r7)     // Catch:{ all -> 0x006c }
            boolean r3 = oOOO0O0O.o00O0O00.OooOO0.HISPj7KHQ7(r3, r6)     // Catch:{ all -> 0x006c }
            if (r3 == 0) goto L_0x006f
            r3 = r2
            goto L_0x0070
        L_0x006c:
            r0 = move-exception
            goto L_0x051d
        L_0x006f:
            r3 = 0
        L_0x0070:
            r7.codecRegisteredOnBufferAvailableListener = r3     // Catch:{ all -> 0x006c }
            android.os.Trace.endSection()
            r18.OooO0oO()
            long r15 = android.os.SystemClock.elapsedRealtime()
            boolean r3 = r0.DxDJysLV5r(r4)
            if (r3 != 0) goto L_0x0339
            java.lang.String r3 = "id="
            java.lang.StringBuilder r3 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0O(r3)
            java.lang.String r6 = r4.HISPj7KHQ7
            r3.append(r6)
            java.lang.String r6 = ", mimeType="
            r3.append(r6)
            java.lang.String r6 = r4.OooO0o0
            r3.append(r6)
            java.lang.String r6 = r4.OooO0Oo
            if (r6 == 0) goto L_0x00a3
            java.lang.String r14 = ", container="
            r3.append(r14)
            r3.append(r6)
        L_0x00a3:
            r6 = -1
            int r14 = r4.OyIbF7L6XB
            if (r14 == r6) goto L_0x00b0
            java.lang.String r8 = ", bitrate="
            r3.append(r8)
            r3.append(r14)
        L_0x00b0:
            java.lang.String r8 = r4.OooO00o
            if (r8 == 0) goto L_0x00bc
            java.lang.String r14 = ", codecs="
            r3.append(r14)
            r3.append(r8)
        L_0x00bc:
            androidx.media3.common.DrmInitData r14 = r4.OooO
            if (r14 == 0) goto L_0x0146
            java.util.LinkedHashSet r13 = new java.util.LinkedHashSet
            r13.<init>()
            r1 = 0
        L_0x00c6:
            int r9 = r14.o0000OO
            if (r1 >= r9) goto L_0x012f
            androidx.media3.common.DrmInitData$SchemeData r9 = r14.eyd3OXAZgV(r1)
            java.util.UUID r9 = r9.o0000OO0
            java.util.UUID r6 = oOOO0O0O.o00O000.OooO00o.Wja3o2vx62
            boolean r6 = r9.equals(r6)
            if (r6 == 0) goto L_0x00de
            java.lang.String r6 = "cenc"
            r13.add(r6)
            goto L_0x012c
        L_0x00de:
            java.util.UUID r6 = oOOO0O0O.o00O000.OooO00o.eyd3OXAZgV
            boolean r6 = r9.equals(r6)
            if (r6 == 0) goto L_0x00ec
            java.lang.String r6 = "clearkey"
            r13.add(r6)
            goto L_0x012c
        L_0x00ec:
            java.util.UUID r6 = oOOO0O0O.o00O000.OooO00o.BsUTWEAMAI
            boolean r6 = r9.equals(r6)
            if (r6 == 0) goto L_0x00fa
            java.lang.String r6 = "playready"
            r13.add(r6)
            goto L_0x012c
        L_0x00fa:
            java.util.UUID r6 = oOOO0O0O.o00O000.OooO00o.DxDJysLV5r
            boolean r6 = r9.equals(r6)
            if (r6 == 0) goto L_0x0108
            java.lang.String r6 = "widevine"
            r13.add(r6)
            goto L_0x012c
        L_0x0108:
            java.util.UUID r6 = oOOO0O0O.o00O000.OooO00o.HISPj7KHQ7
            boolean r6 = r9.equals(r6)
            if (r6 == 0) goto L_0x0116
            java.lang.String r6 = "universal"
            r13.add(r6)
            goto L_0x012c
        L_0x0116:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "unknown ("
            r6.<init>(r8)
            r6.append(r9)
            java.lang.String r8 = ")"
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            r13.add(r6)
        L_0x012c:
            int r1 = r1 + r2
            r6 = -1
            goto L_0x00c6
        L_0x012f:
            java.lang.String r1 = ", drm=["
            r3.append(r1)
            r1 = 44
            oOOO0O0O.o0Ooo0oO.OooOO0 r6 = oOOO0O0O.o0Ooo0oO.C5372OooOO0.eyd3OXAZgV(r1)
            java.util.Iterator r1 = r13.iterator()
            r6.HISPj7KHQ7(r3, r1)
            r1 = 93
            r3.append(r1)
        L_0x0146:
            int r1 = r4.OooOO0O
            r6 = -1
            if (r1 == r6) goto L_0x015f
            int r8 = r4.OooOO0o
            if (r8 == r6) goto L_0x015f
            java.lang.String r6 = ", res="
            r3.append(r6)
            r3.append(r1)
            java.lang.String r1 = "x"
            r3.append(r1)
            r3.append(r8)
        L_0x015f:
            oOOO0O0O.o00O000.OooO0OO r1 = r4.OooOOo
            if (r1 == 0) goto L_0x01e1
            int r6 = r1.R7N8DF4OVS
            int r8 = r1.BsUTWEAMAI
            r9 = -1
            if (r8 == r9) goto L_0x016d
            if (r6 == r9) goto L_0x016d
            goto L_0x0173
        L_0x016d:
            boolean r9 = r1.BsUTWEAMAI()
            if (r9 == 0) goto L_0x01e1
        L_0x0173:
            java.lang.String r9 = ", color="
            r3.append(r9)
            boolean r9 = r1.BsUTWEAMAI()
            java.lang.String r13 = "/"
            if (r9 == 0) goto L_0x01b0
            int r9 = r1.HISPj7KHQ7
            java.lang.String r9 = oOOO0O0O.o00O000.OooO0OO.Wja3o2vx62(r9)
            int r14 = r1.Wja3o2vx62
            java.lang.String r14 = oOOO0O0O.o00O000.OooO0OO.HISPj7KHQ7(r14)
            int r1 = r1.eyd3OXAZgV
            java.lang.String r1 = oOOO0O0O.o00O000.OooO0OO.eyd3OXAZgV(r1)
            int r17 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            java.util.Locale r17 = java.util.Locale.US
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r9)
            r2.append(r13)
            r2.append(r14)
            r2.append(r13)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
        L_0x01ae:
            r2 = -1
            goto L_0x01b3
        L_0x01b0:
            java.lang.String r1 = "NA/NA/NA"
            goto L_0x01ae
        L_0x01b3:
            if (r8 == r2) goto L_0x01ca
            if (r6 == r2) goto L_0x01ca
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r8)
            r2.append(r13)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            goto L_0x01cc
        L_0x01ca:
            java.lang.String r2 = "NA/NA"
        L_0x01cc:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r1)
            r6.append(r13)
            r6.append(r2)
            java.lang.String r1 = r6.toString()
            r3.append(r1)
        L_0x01e1:
            float r1 = r4.OooOOO0
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x01f1
            java.lang.String r2 = ", fps="
            r3.append(r2)
            r3.append(r1)
        L_0x01f1:
            int r1 = r4.OooOOoo
            r2 = -1
            if (r1 == r2) goto L_0x01fe
            java.lang.String r6 = ", channels="
            r3.append(r6)
            r3.append(r1)
        L_0x01fe:
            int r1 = r4.OooOo00
            if (r1 == r2) goto L_0x020a
            java.lang.String r2 = ", sample_rate="
            r3.append(r2)
            r3.append(r1)
        L_0x020a:
            java.lang.String r1 = r4.DxDJysLV5r
            if (r1 == 0) goto L_0x0216
            java.lang.String r2 = ", language="
            r3.append(r2)
            r3.append(r1)
        L_0x0216:
            java.util.List r1 = r4.eyd3OXAZgV
            boolean r2 = r1.isEmpty()
            java.lang.String r6 = "]"
            if (r2 != 0) goto L_0x0235
            java.lang.String r2 = ", labels=["
            r3.append(r2)
            r2 = 44
            oOOO0O0O.o0Ooo0oO.OooOO0 r8 = oOOO0O0O.o0Ooo0oO.C5372OooOO0.eyd3OXAZgV(r2)
            java.util.Iterator r1 = r1.iterator()
            r8.HISPj7KHQ7(r3, r1)
            r3.append(r6)
        L_0x0235:
            int r1 = r4.BsUTWEAMAI
            if (r1 == 0) goto L_0x0271
            java.lang.String r2 = ", selectionFlags=["
            r3.append(r2)
            r2 = 44
            oOOO0O0O.o0Ooo0oO.OooOO0 r8 = oOOO0O0O.o0Ooo0oO.C5372OooOO0.eyd3OXAZgV(r2)
            int r2 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r9 = r1 & 4
            if (r9 == 0) goto L_0x0254
            java.lang.String r9 = "auto"
            r2.add(r9)
        L_0x0254:
            r9 = 1
            r13 = r1 & 1
            if (r13 == 0) goto L_0x025e
            java.lang.String r9 = "default"
            r2.add(r9)
        L_0x025e:
            r9 = 2
            r1 = r1 & r9
            if (r1 == 0) goto L_0x0267
            java.lang.String r1 = "forced"
            r2.add(r1)
        L_0x0267:
            java.util.Iterator r1 = r2.iterator()
            r8.HISPj7KHQ7(r3, r1)
            r3.append(r6)
        L_0x0271:
            int r1 = r4.R7N8DF4OVS
            if (r1 == 0) goto L_0x031a
            java.lang.String r2 = ", roleFlags=["
            r3.append(r2)
            r2 = 44
            oOOO0O0O.o0Ooo0oO.OooOO0 r2 = oOOO0O0O.o0Ooo0oO.C5372OooOO0.eyd3OXAZgV(r2)
            int r8 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r9 = 1
            r13 = r1 & 1
            if (r13 == 0) goto L_0x0291
            java.lang.String r9 = "main"
            r8.add(r9)
        L_0x0291:
            r9 = 2
            r13 = r1 & 2
            if (r13 == 0) goto L_0x029b
            java.lang.String r9 = "alt"
            r8.add(r9)
        L_0x029b:
            r9 = r1 & 4
            if (r9 == 0) goto L_0x02a4
            java.lang.String r9 = "supplementary"
            r8.add(r9)
        L_0x02a4:
            r9 = r1 & 8
            if (r9 == 0) goto L_0x02ad
            java.lang.String r9 = "commentary"
            r8.add(r9)
        L_0x02ad:
            r9 = r1 & 16
            if (r9 == 0) goto L_0x02b6
            java.lang.String r9 = "dub"
            r8.add(r9)
        L_0x02b6:
            r9 = r1 & 32
            if (r9 == 0) goto L_0x02bf
            java.lang.String r9 = "emergency"
            r8.add(r9)
        L_0x02bf:
            r9 = r1 & 64
            if (r9 == 0) goto L_0x02c8
            java.lang.String r9 = "caption"
            r8.add(r9)
        L_0x02c8:
            r9 = r1 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x02d1
            java.lang.String r9 = "subtitle"
            r8.add(r9)
        L_0x02d1:
            r9 = r1 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L_0x02da
            java.lang.String r9 = "sign"
            r8.add(r9)
        L_0x02da:
            r9 = r1 & 512(0x200, float:7.175E-43)
            if (r9 == 0) goto L_0x02e3
            java.lang.String r9 = "describes-video"
            r8.add(r9)
        L_0x02e3:
            r9 = r1 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L_0x02ec
            java.lang.String r9 = "describes-music"
            r8.add(r9)
        L_0x02ec:
            r9 = r1 & 2048(0x800, float:2.87E-42)
            if (r9 == 0) goto L_0x02f5
            java.lang.String r9 = "enhanced-intelligibility"
            r8.add(r9)
        L_0x02f5:
            r9 = r1 & 4096(0x1000, float:5.74E-42)
            if (r9 == 0) goto L_0x02fe
            java.lang.String r9 = "transcribes-dialog"
            r8.add(r9)
        L_0x02fe:
            r9 = r1 & 8192(0x2000, float:1.14794E-41)
            if (r9 == 0) goto L_0x0307
            java.lang.String r9 = "easy-read"
            r8.add(r9)
        L_0x0307:
            r1 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x0310
            java.lang.String r1 = "trick-play"
            r8.add(r1)
        L_0x0310:
            java.util.Iterator r1 = r8.iterator()
            r2.HISPj7KHQ7(r3, r1)
            r3.append(r6)
        L_0x031a:
            java.lang.Object r1 = r4.OooO0OO
            if (r1 == 0) goto L_0x0326
            java.lang.String r2 = ", customData="
            r3.append(r2)
            r3.append(r1)
        L_0x0326:
            java.lang.String r1 = r3.toString()
            java.util.Locale r2 = java.util.Locale.US
            java.lang.String r2 = "Format exceeds selected codec's capabilities ["
            java.lang.String r3 = ", "
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO00o(r2, r1, r3, r5, r6)
            java.lang.String r2 = "MediaCodecRenderer"
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r2, r1)
        L_0x0339:
            r7.codecInfo = r0
            r7.codecOperatingRate = r10
            r7.codecInputFormat = r4
            int r1 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            java.lang.String r2 = "OMX.Exynos.avc.dec.secure"
            r3 = 25
            if (r1 > r3) goto L_0x0371
            boolean r4 = r2.equals(r5)
            if (r4 == 0) goto L_0x0371
            java.lang.String r4 = oOOO0O0O.o00O00O.C1919OooOo0o.DxDJysLV5r
            java.lang.String r6 = "SM-T585"
            boolean r6 = r4.startsWith(r6)
            if (r6 != 0) goto L_0x036f
            java.lang.String r6 = "SM-A510"
            boolean r6 = r4.startsWith(r6)
            if (r6 != 0) goto L_0x036f
            java.lang.String r6 = "SM-A520"
            boolean r6 = r4.startsWith(r6)
            if (r6 != 0) goto L_0x036f
            java.lang.String r6 = "SM-J700"
            boolean r4 = r4.startsWith(r6)
            if (r4 == 0) goto L_0x0371
        L_0x036f:
            r9 = 2
            goto L_0x03aa
        L_0x0371:
            r4 = 24
            if (r1 >= r4) goto L_0x03a9
            java.lang.String r4 = "OMX.Nvidia.h264.decode"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x0385
            java.lang.String r4 = "OMX.Nvidia.h264.decode.secure"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x03a9
        L_0x0385:
            java.lang.String r4 = oOOO0O0O.o00O00O.C1919OooOo0o.Wja3o2vx62
            java.lang.String r6 = "flounder"
            boolean r6 = r6.equals(r4)
            if (r6 != 0) goto L_0x03a7
            java.lang.String r6 = "flounder_lte"
            boolean r6 = r6.equals(r4)
            if (r6 != 0) goto L_0x03a7
            java.lang.String r6 = "grouper"
            boolean r6 = r6.equals(r4)
            if (r6 != 0) goto L_0x03a7
            java.lang.String r6 = "tilapia"
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L_0x03a9
        L_0x03a7:
            r9 = 1
            goto L_0x03aa
        L_0x03a9:
            r9 = 0
        L_0x03aa:
            r7.codecAdaptationWorkaroundMode = r9
            androidx.media3.common.Wja3o2vx62 r4 = r7.codecInputFormat
            r4.getClass()
            r6 = 21
            if (r1 >= r6) goto L_0x03c7
            java.util.List r4 = r4.OooO0oo
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x03c7
            java.lang.String r4 = "OMX.MTK.VIDEO.DECODER.AVC"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x03c7
            r9 = 1
            goto L_0x03c8
        L_0x03c7:
            r9 = 0
        L_0x03c8:
            r7.codecNeedsDiscardToSpsWorkaround = r9
            r4 = 19
            if (r1 != r4) goto L_0x03e8
            java.lang.String r6 = oOOO0O0O.o00O00O.C1919OooOo0o.DxDJysLV5r
            java.lang.String r8 = "SM-G800"
            boolean r6 = r6.startsWith(r8)
            if (r6 == 0) goto L_0x03e8
            java.lang.String r6 = "OMX.Exynos.avc.dec"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L_0x03e6
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L_0x03e8
        L_0x03e6:
            r9 = 1
            goto L_0x03e9
        L_0x03e8:
            r9 = 0
        L_0x03e9:
            r7.codecNeedsFlushWorkaround = r9
            r2 = 29
            if (r1 != r2) goto L_0x03f9
            java.lang.String r6 = "c2.android.aac.decoder"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L_0x03f9
            r9 = 1
            goto L_0x03fa
        L_0x03f9:
            r9 = 0
        L_0x03fa:
            r7.codecNeedsSosFlushWorkaround = r9
            r6 = 23
            if (r1 > r6) goto L_0x0408
            java.lang.String r6 = "OMX.google.vorbis.decoder"
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L_0x042c
        L_0x0408:
            if (r1 != r4) goto L_0x042e
            java.lang.String r4 = oOOO0O0O.o00O00O.C1919OooOo0o.Wja3o2vx62
            java.lang.String r6 = "hb2000"
            boolean r6 = r6.equals(r4)
            if (r6 != 0) goto L_0x041c
            java.lang.String r6 = "stvm8"
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L_0x042e
        L_0x041c:
            java.lang.String r4 = "OMX.amlogic.avc.decoder.awesome"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x042c
            java.lang.String r4 = "OMX.amlogic.avc.decoder.awesome.secure"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x042e
        L_0x042c:
            r9 = 1
            goto L_0x042f
        L_0x042e:
            r9 = 0
        L_0x042f:
            r7.codecNeedsEosFlushWorkaround = r9
            r4 = 21
            if (r1 != r4) goto L_0x043f
            java.lang.String r6 = "OMX.google.aac.decoder"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L_0x043f
            r9 = 1
            goto L_0x0440
        L_0x043f:
            r9 = 0
        L_0x0440:
            r7.codecNeedsEosOutputExceptionWorkaround = r9
            if (r1 >= r4) goto L_0x048a
            java.lang.String r4 = "OMX.SEC.mp3.dec"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x048a
            java.lang.String r4 = "samsung"
            java.lang.String r6 = oOOO0O0O.o00O00O.C1919OooOo0o.eyd3OXAZgV
            boolean r4 = r4.equals(r6)
            if (r4 == 0) goto L_0x048a
            java.lang.String r4 = oOOO0O0O.o00O00O.C1919OooOo0o.Wja3o2vx62
            java.lang.String r6 = "baffin"
            boolean r6 = r4.startsWith(r6)
            if (r6 != 0) goto L_0x0488
            java.lang.String r6 = "grand"
            boolean r6 = r4.startsWith(r6)
            if (r6 != 0) goto L_0x0488
            java.lang.String r6 = "fortuna"
            boolean r6 = r4.startsWith(r6)
            if (r6 != 0) goto L_0x0488
            java.lang.String r6 = "gprimelte"
            boolean r6 = r4.startsWith(r6)
            if (r6 != 0) goto L_0x0488
            java.lang.String r6 = "j2y18lte"
            boolean r6 = r4.startsWith(r6)
            if (r6 != 0) goto L_0x0488
            java.lang.String r6 = "ms01"
            boolean r4 = r4.startsWith(r6)
            if (r4 == 0) goto L_0x048a
        L_0x0488:
            r9 = 1
            goto L_0x048b
        L_0x048a:
            r9 = 0
        L_0x048b:
            r7.codecNeedsEosBufferTimestampWorkaround = r9
            r4 = 0
            r7.codecNeedsMonoChannelCountWorkaround = r4
            java.lang.String r6 = r0.HISPj7KHQ7
            if (r1 > r3) goto L_0x049c
            java.lang.String r3 = "OMX.rk.video_decoder.avc"
            boolean r3 = r3.equals(r6)
            if (r3 != 0) goto L_0x04ed
        L_0x049c:
            if (r1 > r2) goto L_0x04ce
            java.lang.String r1 = "OMX.broadcom.video_decoder.tunnel"
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L_0x04ed
            java.lang.String r1 = "OMX.broadcom.video_decoder.tunnel.secure"
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L_0x04ed
            java.lang.String r1 = "OMX.bcm.vdec.avc.tunnel"
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L_0x04ed
            java.lang.String r1 = "OMX.bcm.vdec.avc.tunnel.secure"
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L_0x04ed
            java.lang.String r1 = "OMX.bcm.vdec.hevc.tunnel"
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L_0x04ed
            java.lang.String r1 = "OMX.bcm.vdec.hevc.tunnel.secure"
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L_0x04ed
        L_0x04ce:
            java.lang.String r1 = "Amazon"
            java.lang.String r2 = oOOO0O0O.o00O00O.C1919OooOo0o.eyd3OXAZgV
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x04e7
            java.lang.String r1 = "AFTS"
            java.lang.String r2 = oOOO0O0O.o00O00O.C1919OooOo0o.DxDJysLV5r
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x04e7
            boolean r0 = r0.R7N8DF4OVS
            if (r0 == 0) goto L_0x04e7
            goto L_0x04ed
        L_0x04e7:
            boolean r0 = r18.OooooO0()
            if (r0 == 0) goto L_0x04ef
        L_0x04ed:
            r14 = 1
            goto L_0x04f0
        L_0x04ef:
            r14 = r4
        L_0x04f0:
            r7.codecNeedsEosPropagation = r14
            oOOO0O0O.o00O0O00.OooO0Oo r0 = r7.codec
            r0.getClass()
            int r0 = r18.OooOOO0()
            r1 = 2
            if (r0 != r1) goto L_0x050a
            r18.OooO0oO()
            long r0 = android.os.SystemClock.elapsedRealtime()
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 + r2
            r7.codecHotswapDeadlineMs = r0
        L_0x050a:
            oOOO0O0O.o00O00o0.OyIbF7L6XB r0 = r7.o0000OO0
            int r1 = r0.HISPj7KHQ7
            r2 = 1
            int r1 = r1 + r2
            r0.HISPj7KHQ7 = r1
            long r8 = r15 - r11
            r1 = r18
            r2 = r5
            r3 = r15
            r5 = r8
            r1.o0ooOoO(r2, r3, r5)
            return
        L_0x051d:
            android.os.Trace.endSection()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0O00.OooOOO.o00o0O(oOOO0O0O.o00O0O00.OooO0o, android.media.MediaCrypto):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x006b, code lost:
        if (r6 != 4) goto L_0x00b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0084, code lost:
        if (r1.getError() != null) goto L_0x00a3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o00oO0O() {
        /*
            r8 = this;
            oOOO0O0O.o00O0O00.OooO0Oo r0 = r8.codec
            if (r0 != 0) goto L_0x00cf
            boolean r0 = r8.bypassEnabled
            if (r0 != 0) goto L_0x00cf
            androidx.media3.common.Wja3o2vx62 r0 = r8.inputFormat
            if (r0 != 0) goto L_0x000e
            goto L_0x00cf
        L_0x000e:
            boolean r1 = r8.oo000o(r0)
            java.lang.String r2 = r0.OooO0o0
            r3 = 1
            if (r1 == 0) goto L_0x0042
            r8.OoooO()
            java.lang.String r0 = "audio/mp4a-latm"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0038
            java.lang.String r0 = "audio/mpeg"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0038
            java.lang.String r0 = "audio/opus"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0038
            oOOO0O0O.o00O0O00.SJowARcXwM r0 = r8.bypassBatchBuffer
            r0.OooO0OO(r3)
            goto L_0x003f
        L_0x0038:
            oOOO0O0O.o00O0O00.SJowARcXwM r0 = r8.bypassBatchBuffer
            r1 = 32
            r0.OooO0OO(r1)
        L_0x003f:
            r8.bypassEnabled = r3
            return
        L_0x0042:
            oOOO0O0O.oo00o.OooO0o0 r1 = r8.sourceDrmSession
            r8.o0000Ooo(r1)
            oOOO0O0O.oo00o.OooO0o0 r1 = r8.codecDrmSession
            r4 = 0
            if (r1 == 0) goto L_0x00a3
            android.media.MediaCrypto r1 = r8.mediaCrypto
            if (r1 != 0) goto L_0x0052
            r1 = r3
            goto L_0x0053
        L_0x0052:
            r1 = r4
        L_0x0053:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r1)
            oOOO0O0O.oo00o.OooO0o0 r1 = r8.codecDrmSession
            oOOO0O0O.o00O00Oo.Wja3o2vx62 r5 = r1.eyd3OXAZgV()
            boolean r6 = oOOO0O0O.oo00o.C3530OooOo0O.eyd3OXAZgV
            if (r6 == 0) goto L_0x007e
            boolean r6 = r5 instanceof oOOO0O0O.oo00o.C3530OooOo0O
            if (r6 == 0) goto L_0x007e
            int r6 = r1.getState()
            if (r6 == r3) goto L_0x006e
            r7 = 4
            if (r6 == r7) goto L_0x007e
            goto L_0x00b9
        L_0x006e:
            androidx.media3.exoplayer.drm.DrmSession$DrmSessionException r0 = r1.getError()
            r0.getClass()
            androidx.media3.common.Wja3o2vx62 r1 = r8.inputFormat
            int r2 = r0.errorCode
            androidx.media3.exoplayer.ExoPlaybackException r0 = r8.OooO0Oo(r0, r1, r4, r2)
            throw r0
        L_0x007e:
            if (r5 != 0) goto L_0x0087
            androidx.media3.exoplayer.drm.DrmSession$DrmSessionException r1 = r1.getError()
            if (r1 == 0) goto L_0x00b9
            goto L_0x00a3
        L_0x0087:
            boolean r1 = r5 instanceof oOOO0O0O.oo00o.C3530OooOo0O
            if (r1 == 0) goto L_0x00a3
            oOOO0O0O.oo00o.OooOo0O r5 = (oOOO0O0O.oo00o.C3530OooOo0O) r5
            android.media.MediaCrypto r1 = new android.media.MediaCrypto     // Catch:{ MediaCryptoException -> 0x0099 }
            java.util.UUID r6 = r5.HISPj7KHQ7     // Catch:{ MediaCryptoException -> 0x0099 }
            byte[] r5 = r5.Wja3o2vx62     // Catch:{ MediaCryptoException -> 0x0099 }
            r1.<init>(r6, r5)     // Catch:{ MediaCryptoException -> 0x0099 }
            r8.mediaCrypto = r1     // Catch:{ MediaCryptoException -> 0x0099 }
            goto L_0x00a3
        L_0x0099:
            r0 = move-exception
            androidx.media3.common.Wja3o2vx62 r1 = r8.inputFormat
            r2 = 6006(0x1776, float:8.416E-42)
            androidx.media3.exoplayer.ExoPlaybackException r0 = r8.OooO0Oo(r0, r1, r4, r2)
            throw r0
        L_0x00a3:
            oOOO0O0O.oo00o.OooO0o0 r1 = r8.codecDrmSession     // Catch:{ MediaCodecRenderer$DecoderInitializationException -> 0x00b1 }
            if (r1 == 0) goto L_0x00b3
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r2)     // Catch:{ MediaCodecRenderer$DecoderInitializationException -> 0x00b1 }
            boolean r1 = r1.DxDJysLV5r(r2)     // Catch:{ MediaCodecRenderer$DecoderInitializationException -> 0x00b1 }
            if (r1 == 0) goto L_0x00b3
            goto L_0x00b4
        L_0x00b1:
            r1 = move-exception
            goto L_0x00c8
        L_0x00b3:
            r3 = r4
        L_0x00b4:
            android.media.MediaCrypto r1 = r8.mediaCrypto     // Catch:{ MediaCodecRenderer$DecoderInitializationException -> 0x00b1 }
            r8.o0ooOO0(r1, r3)     // Catch:{ MediaCodecRenderer$DecoderInitializationException -> 0x00b1 }
        L_0x00b9:
            android.media.MediaCrypto r0 = r8.mediaCrypto
            if (r0 == 0) goto L_0x00c7
            oOOO0O0O.o00O0O00.OooO0Oo r1 = r8.codec
            if (r1 != 0) goto L_0x00c7
            r0.release()
            r0 = 0
            r8.mediaCrypto = r0
        L_0x00c7:
            return
        L_0x00c8:
            r2 = 4001(0xfa1, float:5.607E-42)
            androidx.media3.exoplayer.ExoPlaybackException r0 = r8.OooO0Oo(r1, r0, r4, r2)
            throw r0
        L_0x00cf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0O00.OooOOO.o00oO0O():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r2.outputFormat;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean o00oO0o(long r3, long r5) {
        /*
            r2 = this;
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x001d
            androidx.media3.common.Wja3o2vx62 r0 = r2.outputFormat
            if (r0 == 0) goto L_0x001b
            java.lang.String r0 = r0.OooO0o0
            java.lang.String r1 = "audio/opus"
            boolean r0 = java.util.Objects.equals(r0, r1)
            if (r0 == 0) goto L_0x001b
            long r3 = r3 - r5
            r5 = 80000(0x13880, double:3.95253E-319)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L_0x001b
            goto L_0x001d
        L_0x001b:
            r3 = 1
            goto L_0x001e
        L_0x001d:
            r3 = 0
        L_0x001e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0O00.OooOOO.o00oO0o(long, long):boolean");
    }

    public final boolean o00ooo() {
        return this.bypassEnabled;
    }

    public void o0O0O00(long j) {
        this.lastProcessedOutputBufferTimeUs = j;
        while (!this.pendingOutputStreamChanges.isEmpty() && j >= this.pendingOutputStreamChanges.peek().HISPj7KHQ7) {
            OooOOO0 poll = this.pendingOutputStreamChanges.poll();
            poll.getClass();
            o00000oO(poll);
            o000OOo();
        }
    }

    public abstract void o0OO00O(Wja3o2vx62 wja3o2vx62, MediaFormat mediaFormat);

    public abstract void o0OOO0o(String str);

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00cb, code lost:
        if (r4.DxDJysLV5r(r3) != false) goto L_0x0189;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0107, code lost:
        if (OoooOO0() == false) goto L_0x0174;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x013a, code lost:
        if (OoooOO0() == false) goto L_0x0174;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x014c, code lost:
        if (OoooOO0() == false) goto L_0x0174;
     */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x017e  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0188 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.o00O00o0.OooO00o o0Oo0oo(oOOO0O0O.o00O00o0.Oooo0 r13) {
        /*
            r12 = this;
            r0 = 1
            r12.waitingForFirstSampleInFormat = r0
            androidx.media3.common.Wja3o2vx62 r1 = r13.Wja3o2vx62
            r1.getClass()
            r2 = 0
            java.lang.String r3 = r1.OooO0o0
            if (r3 == 0) goto L_0x01a4
            java.lang.String r4 = "video/av01"
            boolean r3 = r3.equals(r4)
            r4 = 0
            if (r3 == 0) goto L_0x002b
            java.util.List r3 = r1.OooO0oo
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L_0x002b
            oOOO0O0O.o00O000.OooOO0O r3 = new oOOO0O0O.o00O000.OooOO0O
            r3.<init>(r1)
            r3.OoooO0O(r4)
            androidx.media3.common.Wja3o2vx62 r1 = new androidx.media3.common.Wja3o2vx62
            r1.<init>(r3)
        L_0x002b:
            r8 = r1
            oOOO0O0O.oo00o.OooO0o0 r13 = r13.HISPj7KHQ7
            oOOO0O0O.oo00o.OooO0o0 r1 = r12.sourceDrmSession
            if (r1 != r13) goto L_0x0033
            goto L_0x003d
        L_0x0033:
            if (r13 == 0) goto L_0x0038
            r13.R7N8DF4OVS(r4)
        L_0x0038:
            if (r1 == 0) goto L_0x003d
            r1.BsUTWEAMAI(r4)
        L_0x003d:
            r12.sourceDrmSession = r13
            r12.inputFormat = r8
            boolean r13 = r12.bypassEnabled
            if (r13 == 0) goto L_0x0048
            r12.bypassDrainAndReinitialize = r0
            return r4
        L_0x0048:
            oOOO0O0O.o00O0O00.OooO0Oo r13 = r12.codec
            if (r13 != 0) goto L_0x0052
            r12.availableCodecInfos = r4
            r12.o00oO0O()
            return r4
        L_0x0052:
            oOOO0O0O.o00O0O00.OooO0o r1 = r12.codecInfo
            r1.getClass()
            androidx.media3.common.Wja3o2vx62 r7 = r12.codecInputFormat
            r7.getClass()
            oOOO0O0O.oo00o.OooO0o0 r3 = r12.codecDrmSession
            oOOO0O0O.oo00o.OooO0o0 r4 = r12.sourceDrmSession
            r5 = 3
            r6 = 23
            if (r3 != r4) goto L_0x0067
            goto L_0x00cf
        L_0x0067:
            if (r4 == 0) goto L_0x0189
            if (r3 != 0) goto L_0x006d
            goto L_0x0189
        L_0x006d:
            oOOO0O0O.o00O00Oo.Wja3o2vx62 r9 = r4.eyd3OXAZgV()
            if (r9 != 0) goto L_0x0075
            goto L_0x0189
        L_0x0075:
            oOOO0O0O.o00O00Oo.Wja3o2vx62 r10 = r3.eyd3OXAZgV()
            if (r10 == 0) goto L_0x0189
            java.lang.Class r11 = r9.getClass()
            java.lang.Class r10 = r10.getClass()
            boolean r10 = r11.equals(r10)
            if (r10 != 0) goto L_0x008b
            goto L_0x0189
        L_0x008b:
            boolean r9 = r9 instanceof oOOO0O0O.oo00o.C3530OooOo0O
            if (r9 != 0) goto L_0x0090
            goto L_0x00cf
        L_0x0090:
            java.util.UUID r9 = r4.HISPj7KHQ7()
            java.util.UUID r10 = r3.HISPj7KHQ7()
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x00a0
            goto L_0x0189
        L_0x00a0:
            int r9 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            if (r9 >= r6) goto L_0x00a6
            goto L_0x0189
        L_0x00a6:
            java.util.UUID r9 = oOOO0O0O.o00O000.OooO00o.BsUTWEAMAI
            java.util.UUID r3 = r3.HISPj7KHQ7()
            boolean r3 = r9.equals(r3)
            if (r3 != 0) goto L_0x0189
            java.util.UUID r3 = r4.HISPj7KHQ7()
            boolean r3 = r9.equals(r3)
            if (r3 == 0) goto L_0x00be
            goto L_0x0189
        L_0x00be:
            boolean r3 = r1.R7N8DF4OVS
            if (r3 != 0) goto L_0x00cf
            java.lang.String r3 = r8.OooO0o0
            r3.getClass()
            boolean r3 = r4.DxDJysLV5r(r3)
            if (r3 == 0) goto L_0x00cf
            goto L_0x0189
        L_0x00cf:
            oOOO0O0O.oo00o.OooO0o0 r3 = r12.sourceDrmSession
            oOOO0O0O.oo00o.OooO0o0 r4 = r12.codecDrmSession
            if (r3 == r4) goto L_0x00d7
            r3 = r0
            goto L_0x00d8
        L_0x00d7:
            r3 = r2
        L_0x00d8:
            if (r3 == 0) goto L_0x00e1
            int r4 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            if (r4 < r6) goto L_0x00df
            goto L_0x00e1
        L_0x00df:
            r4 = r2
            goto L_0x00e2
        L_0x00e1:
            r4 = r0
        L_0x00e2:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r4)
            oOOO0O0O.o00O00o0.OooO00o r4 = r12.OoooO0(r1, r7, r8)
            int r6 = r4.DxDJysLV5r
            if (r6 == 0) goto L_0x0164
            r9 = 16
            r10 = 2
            if (r6 == r0) goto L_0x013d
            if (r6 == r10) goto L_0x0111
            if (r6 != r5) goto L_0x010b
            boolean r0 = r12.o0000O0(r8)
            if (r0 != 0) goto L_0x00ff
        L_0x00fc:
            r10 = r9
            goto L_0x0174
        L_0x00ff:
            r12.codecInputFormat = r8
            if (r3 == 0) goto L_0x0173
            boolean r0 = r12.OoooOO0()
            if (r0 != 0) goto L_0x0173
            goto L_0x0174
        L_0x010b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>()
            throw r13
        L_0x0111:
            boolean r11 = r12.o0000O0(r8)
            if (r11 != 0) goto L_0x0118
            goto L_0x00fc
        L_0x0118:
            r12.codecReconfigured = r0
            r12.codecReconfigurationState = r0
            int r9 = r12.codecAdaptationWorkaroundMode
            if (r9 == r10) goto L_0x0130
            if (r9 != r0) goto L_0x012f
            int r9 = r8.OooOO0O
            int r11 = r7.OooOO0O
            if (r9 != r11) goto L_0x012f
            int r9 = r8.OooOO0o
            int r11 = r7.OooOO0o
            if (r9 != r11) goto L_0x012f
            goto L_0x0130
        L_0x012f:
            r0 = r2
        L_0x0130:
            r12.codecNeedsAdaptationWorkaroundBuffer = r0
            r12.codecInputFormat = r8
            if (r3 == 0) goto L_0x0173
            boolean r0 = r12.OoooOO0()
            if (r0 != 0) goto L_0x0173
            goto L_0x0174
        L_0x013d:
            boolean r11 = r12.o0000O0(r8)
            if (r11 != 0) goto L_0x0144
            goto L_0x00fc
        L_0x0144:
            r12.codecInputFormat = r8
            if (r3 == 0) goto L_0x014f
            boolean r0 = r12.OoooOO0()
            if (r0 != 0) goto L_0x0173
            goto L_0x0174
        L_0x014f:
            boolean r3 = r12.codecReceivedBuffers
            if (r3 == 0) goto L_0x0173
            r12.codecDrainState = r0
            boolean r3 = r12.codecNeedsFlushWorkaround
            if (r3 != 0) goto L_0x0161
            boolean r3 = r12.codecNeedsEosFlushWorkaround
            if (r3 == 0) goto L_0x015e
            goto L_0x0161
        L_0x015e:
            r12.codecDrainAction = r0
            goto L_0x0173
        L_0x0161:
            r12.codecDrainAction = r5
            goto L_0x0174
        L_0x0164:
            boolean r3 = r12.codecReceivedBuffers
            if (r3 == 0) goto L_0x016d
            r12.codecDrainState = r0
            r12.codecDrainAction = r5
            goto L_0x0173
        L_0x016d:
            r12.o00000O()
            r12.o00oO0O()
        L_0x0173:
            r10 = r2
        L_0x0174:
            if (r6 == 0) goto L_0x0188
            oOOO0O0O.o00O0O00.OooO0Oo r0 = r12.codec
            if (r0 != r13) goto L_0x017e
            int r13 = r12.codecDrainAction
            if (r13 != r5) goto L_0x0188
        L_0x017e:
            oOOO0O0O.o00O00o0.OooO00o r13 = new oOOO0O0O.o00O00o0.OooO00o
            java.lang.String r6 = r1.HISPj7KHQ7
            r9 = 0
            r5 = r13
            r5.<init>(r6, r7, r8, r9, r10)
            return r13
        L_0x0188:
            return r4
        L_0x0189:
            boolean r13 = r12.codecReceivedBuffers
            if (r13 == 0) goto L_0x0192
            r12.codecDrainState = r0
            r12.codecDrainAction = r5
            goto L_0x0198
        L_0x0192:
            r12.o00000O()
            r12.o00oO0O()
        L_0x0198:
            oOOO0O0O.o00O00o0.OooO00o r13 = new oOOO0O0O.o00O00o0.OooO00o
            r10 = 128(0x80, float:1.794E-43)
            java.lang.String r6 = r1.HISPj7KHQ7
            r9 = 0
            r5 = r13
            r5.<init>(r6, r7, r8, r9, r10)
            return r13
        L_0x01a4:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Sample MIME type is null."
            r13.<init>(r0)
            r0 = 4005(0xfa5, float:5.612E-42)
            androidx.media3.exoplayer.ExoPlaybackException r13 = r12.OooO0Oo(r13, r1, r2, r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0O00.OooOOO.o0Oo0oo(oOOO0O0O.o00O00o0.Oooo0):oOOO0O0O.o00O00o0.OooO00o");
    }

    public final long o0OoOo0() {
        return this.outputStreamInfo.eyd3OXAZgV;
    }

    public final void o0ooOO0(MediaCrypto mediaCrypto2, boolean z) {
        Wja3o2vx62 wja3o2vx62 = this.inputFormat;
        wja3o2vx62.getClass();
        if (this.availableCodecInfos == null) {
            try {
                List OoooOoO = OoooOoO(z);
                ArrayDeque<OooO0o> arrayDeque = new ArrayDeque<>();
                this.availableCodecInfos = arrayDeque;
                if (this.enableDecoderFallback) {
                    arrayDeque.addAll(OoooOoO);
                } else if (!OoooOoO.isEmpty()) {
                    this.availableCodecInfos.add((OooO0o) OoooOoO.get(0));
                }
                this.preferredDecoderInitializationException = null;
            } catch (MediaCodecUtil$DecoderQueryException e) {
                throw new MediaCodecRenderer$DecoderInitializationException(wja3o2vx62, (Throwable) e, z, -49998);
            }
        }
        if (!this.availableCodecInfos.isEmpty()) {
            ArrayDeque<OooO0o> arrayDeque2 = this.availableCodecInfos;
            arrayDeque2.getClass();
            while (this.codec == null) {
                OooO0o peekFirst = arrayDeque2.peekFirst();
                peekFirst.getClass();
                if (o0000O00(peekFirst)) {
                    try {
                        o00o0O(peekFirst, mediaCrypto2);
                    } catch (Exception e2) {
                        OooO.cWbN6pumKk(TAG, "Failed to initialize decoder: " + peekFirst, e2);
                        arrayDeque2.removeFirst();
                        MediaCodecRenderer$DecoderInitializationException mediaCodecRenderer$DecoderInitializationException = new MediaCodecRenderer$DecoderInitializationException(wja3o2vx62, (Throwable) e2, z, peekFirst);
                        o0ooOOo(mediaCodecRenderer$DecoderInitializationException);
                        if (this.preferredDecoderInitializationException == null) {
                            this.preferredDecoderInitializationException = mediaCodecRenderer$DecoderInitializationException;
                        } else {
                            this.preferredDecoderInitializationException = this.preferredDecoderInitializationException.copyWithFallbackException(mediaCodecRenderer$DecoderInitializationException);
                        }
                        if (arrayDeque2.isEmpty()) {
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
        throw new MediaCodecRenderer$DecoderInitializationException(wja3o2vx62, (Throwable) null, z, -49999);
    }

    public abstract void o0ooOOo(Exception exc);

    public abstract void o0ooOoO(String str, long j, long j2);

    public final boolean oo000o(Wja3o2vx62 wja3o2vx62) {
        return this.sourceDrmSession == null && o0000oo(wja3o2vx62);
    }

    public void oo0o0Oo() {
    }

    public final long ooOO() {
        return this.outputStreamInfo.Wja3o2vx62;
    }

    public void render(long j, long j2) {
        boolean z = false;
        if (this.pendingOutputEndOfStream) {
            this.pendingOutputEndOfStream = false;
            o000000o();
        }
        ExoPlaybackException exoPlaybackException = this.pendingPlaybackException;
        if (exoPlaybackException == null) {
            try {
                if (this.outputStreamEnded) {
                    o00000OO();
                } else if (this.inputFormat != null || o00000O0(2)) {
                    o00oO0O();
                    if (this.bypassEnabled) {
                        Trace.beginSection("bypassRender");
                        while (OoooO00(j, j2)) {
                        }
                        Trace.endSection();
                    } else if (this.codec != null) {
                        OooO0oO();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        Trace.beginSection("drainAndFeed");
                        while (o000oOoO(j, j2)) {
                            if (this.renderTimeLimitMs != C.TIME_UNSET) {
                                OooO0oO();
                                if (SystemClock.elapsedRealtime() - elapsedRealtime >= this.renderTimeLimitMs) {
                                    break;
                                }
                            }
                        }
                        while (OoooOOO()) {
                            if (this.renderTimeLimitMs != C.TIME_UNSET) {
                                OooO0oO();
                                if (SystemClock.elapsedRealtime() - elapsedRealtime >= this.renderTimeLimitMs) {
                                    break;
                                }
                            }
                        }
                        Trace.endSection();
                    } else {
                        this.o0000OO0.DxDJysLV5r += Oooo0o(j);
                        o00000O0(1);
                    }
                    synchronized (this.o0000OO0) {
                    }
                }
            } catch (IllegalStateException e) {
                int i = C1919OooOo0o.HISPj7KHQ7;
                if (i < 21 || !(e instanceof MediaCodec.CodecException)) {
                    StackTraceElement[] stackTrace = e.getStackTrace();
                    if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                        throw e;
                    }
                }
                o0ooOOo(e);
                if (i >= 21) {
                    if (e instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e).isRecoverable() : false) {
                        z = true;
                    }
                }
                if (z) {
                    o00000O();
                }
                MediaCodecDecoderException OoooO0O = OoooO0O(e, this.codecInfo);
                throw OooO0Oo(OoooO0O, this.inputFormat, z, OoooO0O.errorCode == 1101 ? PlaybackException.ERROR_CODE_DECODING_RESOURCES_RECLAIMED : 4003);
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
