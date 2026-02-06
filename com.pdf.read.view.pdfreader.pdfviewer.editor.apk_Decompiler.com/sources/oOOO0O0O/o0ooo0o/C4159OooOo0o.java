package oOOO0O0O.o0OOo0O;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoTimeoutException;
import com.google.android.exoplayer2.HISPj7KHQ7;
import com.google.android.exoplayer2.IllegalSeekPositionException;
import com.google.common.collect.ImmutableList;
import com.ironsource.d9;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;
import oOOO0O0O.o00O00o.C1958cWbN6pumKk;
import oOOO0O0O.o00O00o0.C1966OooOOo;
import oOOO0O0O.o00O00o0.C1968OooOOoo;
import oOOO0O0O.o00O00o0.C1971OooOo0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO00oo.C3962HISPj7KHQ7;
import oOOO0O0O.o0OOo0OO.C4219HISPj7KHQ7;
import oOOO0O0O.o0OOo0OO.C4220OooO0Oo;
import oOOO0O0O.o0OOo0OO.C4223OooO0oo;
import oOOO0O0O.o0OOo0OO.SJowARcXwM;
import oOOO0O0O.o0OOo0Oo.C4263OyIbF7L6XB;
import oOOO0O0O.o0OOo0o0.C4304R7N8DF4OVS;
import oOOO0O0O.o0Oo0.C4514OooOOoo;
import oOOO0O0O.o0Oo0.C4516OooOo0O;
import oOOO0O0O.o0Oo0.C4543OoooOoo;
import oOOO0O0O.o0Oo0.C4544Ooooo00;
import oOOO0O0O.o0Oo0.OooOo00;
import oOOO0O0O.o0Oo0.o0OoOo0;
import oOOO0O0O.o0Oo0O0.C4558BsUTWEAMAI;
import oOOO0O0O.o0Oo0Oo.C4628OooO0o0;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4644OooOooO;
import oOOO0O0O.o0Oo0Oo.C4645OooOooo;
import oOOO0O0O.o0Oo0Oo.C4646Oooo00O;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.C4652eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.OooOO0;
import oOOO0O0O.o0Oo0Oo.OooOOO;
import oOOO0O0O.o0Oo0Oo.Oooo0;
import oOOO0O0O.o0Oo0Oo.R7N8DF4OVS;
import oOOO0O0O.o0Oo0Oo0.cWbN6pumKk;
import oOOO0O0O.o0Oo0OoO.C4685OooO0O0;
import oOOO0O0O.o0Oo0OoO.C4686OooO0OO;
import oOOO0O0O.o0Oo0OoO.C4697OooOOOO;
import oOOO0O0O.o0Oo0oOo.C4709HISPj7KHQ7;
import oOOO0O0O.o0Oo0oOo.C4714OooO0o;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;
import oOOO0O0O.o0oOoo00.C4854OooOOo;
import oOOO0O0O.o0oOoo00.C4855OooOOo0;
import oOOO0O0O.o0oOoo00.C4858SJowARcXwM;
import oOOO0O0O.o0oOoo00.C4860cWbN6pumKk;
import oOOO0O0O.o0oOoo00.OooO;
import oOOO0O0O.o0oOoo00.OooO0o;
import oOOO0O0O.o0oOoo00.OooOO0O;
import oOOO0O0O.o0oOoo00.OooOOOO;

/* renamed from: oOOO0O0O.o0OOo0O.OooOo0o  reason: case insensitive filesystem */
public final class C4159OooOo0o extends C0501eyd3OXAZgV implements OooOOO0 {
    private static final String TAG = "ExoPlayerImpl";
    /* access modifiers changed from: private */
    public final C4219HISPj7KHQ7 analyticsCollector;
    private final Context applicationContext;
    private final Looper applicationLooper;
    private C4263OyIbF7L6XB audioAttributes;
    private final C4139DxDJysLV5r audioBecomingNoisyManager;
    /* access modifiers changed from: private */
    @Nullable
    public C4304R7N8DF4OVS audioDecoderCounters;
    private final C4199cWbN6pumKk audioFocusManager;
    /* access modifiers changed from: private */
    @Nullable
    public Oooo000 audioFormat;
    private final CopyOnWriteArraySet<C4151OooOO0O> audioOffloadListeners;
    private int audioSessionId;
    private C4208o00ooo availableCommands;
    private final cWbN6pumKk bandwidthMeter;
    @Nullable
    private C4709HISPj7KHQ7 cameraMotionListener;
    private final C4652eyd3OXAZgV clock;
    private final OooOo00 componentListener;
    private final R7N8DF4OVS constructorFinished;
    /* access modifiers changed from: private */
    public C4558BsUTWEAMAI currentCueGroup;
    private final long detachSurfaceTimeoutMs;
    /* access modifiers changed from: private */
    public C4150OooOO0 deviceInfo;
    private boolean foregroundMode;
    private final C4157OooOo0 frameMetadataListener;
    private boolean hasNotifiedFullWrongThreadWarning;
    private final HISPj7KHQ7 internalPlayer;
    private boolean isPriorityTaskManagerRegistered;
    @Nullable
    private AudioTrack keepSessionIdAudioTrack;
    /* access modifiers changed from: private */
    public final OooOOO listeners;
    private int maskingPeriodIndex;
    private int maskingWindowIndex;
    private long maskingWindowPositionMs;
    /* access modifiers changed from: private */
    public C4186Ooooo00 mediaMetadata;
    private final C4514OooOOoo mediaSourceFactory;
    private final List<C4158OooOo0O> mediaSourceHolderSnapshots;
    public final C4854OooOOo o0000OOO;
    public final C4208o00ooo o0000OOo;
    @Nullable
    private Surface ownedSurface;
    private boolean pauseAtEndOfMediaItems;
    private boolean pendingDiscontinuity;
    private int pendingDiscontinuityReason;
    private int pendingOperationAcks;
    private int pendingPlayWhenReadyChangeReason;
    private final C4203o00000o0 period;
    private o00Oo0 playbackInfo;
    private final OooOO0 playbackInfoUpdateHandler;
    private final C4164OooOoo0 playbackInfoUpdateListener;
    private boolean playerReleased;
    private C4186Ooooo00 playlistMetadata;
    @Nullable
    private C4644OooOooO priorityTaskManager;
    private final o0O0O00[] renderers;
    private int repeatMode;
    private final long seekBackIncrementMs;
    private final long seekForwardIncrementMs;
    private o000000O seekParameters;
    private boolean shuffleModeEnabled;
    private C4544Ooooo00 shuffleOrder;
    /* access modifiers changed from: private */
    public boolean skipSilenceEnabled;
    @Nullable
    private C4714OooO0o sphericalGLSurfaceView;
    /* access modifiers changed from: private */
    public C4186Ooooo00 staticAndDynamicMediaMetadata;
    /* access modifiers changed from: private */
    public final o00000O streamVolumeManager;
    @Nullable
    private SurfaceHolder surfaceHolder;
    /* access modifiers changed from: private */
    public boolean surfaceHolderSurfaceIsVideoOutput;
    private C4645OooOooo surfaceSize;
    @Nullable
    private TextureView textureView;
    private boolean throwsWhenUsingWrongThread;
    private final C4855OooOOo0 trackSelector;
    private final boolean useLazyPreparation;
    private int videoChangeFrameRateStrategy;
    /* access modifiers changed from: private */
    @Nullable
    public C4304R7N8DF4OVS videoDecoderCounters;
    /* access modifiers changed from: private */
    @Nullable
    public Oooo000 videoFormat;
    @Nullable
    private C4686OooO0OO videoFrameMetadataListener;
    /* access modifiers changed from: private */
    @Nullable
    public Object videoOutput;
    private int videoScalingMode;
    /* access modifiers changed from: private */
    public C4697OooOOOO videoSize;
    private float volume;
    private final o0000O00 wakeLockManager;
    private final o0000oo wifiLockManager;
    private final C4209o0ooOO0 wrappingPlayer;

    static {
        C4165OooOooO.HISPj7KHQ7("goog.exo.exoplayer");
    }

    /* JADX WARNING: type inference failed for: r13v4, types: [oOOO0O0O.o0OOo0O.OooOo0, java.lang.Object] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4159OooOo0o(C4152OooOO0o oooOO0o) {
        super(5);
        C4152OooOO0o oooOO0o2 = oooOO0o;
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(0);
        this.constructorFinished = r7n8df4ovs;
        try {
            C4632OooOOOo.BsUTWEAMAI(TAG, "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.18.2] [" + C4650Oooo0o0.BsUTWEAMAI + d9.i.e);
            Context context = oooOO0o2.HISPj7KHQ7;
            Context applicationContext2 = context.getApplicationContext();
            this.applicationContext = applicationContext2;
            C5368OooO0o oooO0o = oooOO0o2.SJowARcXwM;
            C4646Oooo00O oooo00O = oooOO0o2.Wja3o2vx62;
            C4219HISPj7KHQ7 hISPj7KHQ7 = (C4219HISPj7KHQ7) oooO0o.apply(oooo00O);
            this.analyticsCollector = hISPj7KHQ7;
            this.audioAttributes = oooOO0o2.OooO00o;
            this.videoScalingMode = oooOO0o2.OooO0O0;
            this.videoChangeFrameRateStrategy = 0;
            this.skipSilenceEnabled = false;
            this.detachSurfaceTimeoutMs = oooOO0o2.OooO;
            OooOo00 oooOo00 = new OooOo00(this);
            this.componentListener = oooOo00;
            ? obj = new Object();
            this.frameMetadataListener = obj;
            Handler handler = new Handler(oooOO0o2.OyIbF7L6XB);
            o0O0O00[] HISPj7KHQ7 = ((C4141OooO) oooOO0o2.eyd3OXAZgV.get()).HISPj7KHQ7(handler, oooOo00, oooOo00, oooOo00, oooOo00);
            this.renderers = HISPj7KHQ7;
            C3607eyd3OXAZgV.OooO0Oo(HISPj7KHQ7.length > 0);
            C4855OooOOo0 oooOOo0 = (C4855OooOOo0) oooOO0o2.BsUTWEAMAI.get();
            this.trackSelector = oooOOo0;
            this.mediaSourceFactory = (C4514OooOOoo) oooOO0o2.DxDJysLV5r.get();
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) oooOO0o2.cWbN6pumKk.get();
            this.bandwidthMeter = cwbn6pumkk;
            this.useLazyPreparation = oooOO0o2.OooO0OO;
            this.seekParameters = oooOO0o2.OooO0Oo;
            this.seekBackIncrementMs = oooOO0o2.OooO0o0;
            this.seekForwardIncrementMs = oooOO0o2.OooO0o;
            this.pauseAtEndOfMediaItems = oooOO0o2.OooOO0;
            Looper looper = oooOO0o2.OyIbF7L6XB;
            this.applicationLooper = looper;
            this.clock = oooo00O;
            this.wrappingPlayer = this;
            this.listeners = new OooOOO(looper, oooo00O, new OooOOOO(this));
            CopyOnWriteArraySet<C4151OooOO0O> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            this.audioOffloadListeners = copyOnWriteArraySet;
            this.mediaSourceHolderSnapshots = new ArrayList();
            this.shuffleOrder = new C4543OoooOoo();
            Object obj2 = obj;
            OooOo00 oooOo002 = oooOo00;
            R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
            Context context2 = context;
            C4854OooOOo oooOOo = new C4854OooOOo(new o000000[HISPj7KHQ7.length], new OooO[HISPj7KHQ7.length], o0000.o0000OO0, (OooOO0O) null);
            this.o0000OOO = oooOOo;
            this.period = new C4203o00000o0();
            C4206o00o0O o00o0o = new C4206o00o0O();
            o00o0o.eyd3OXAZgV(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 22, 23, 24, 25, 26, 27, 28);
            oooOOo0.getClass();
            o00o0o.DxDJysLV5r(29, true);
            C4854OooOOo oooOOo2 = oooOOo;
            C4208o00ooo BsUTWEAMAI = o00o0o.BsUTWEAMAI();
            this.o0000OOo = BsUTWEAMAI;
            C4206o00o0O o00o0o2 = new C4206o00o0O();
            o00o0o2.Wja3o2vx62(BsUTWEAMAI);
            o00o0o2.HISPj7KHQ7(4);
            o00o0o2.HISPj7KHQ7(10);
            this.availableCommands = o00o0o2.BsUTWEAMAI();
            this.playbackInfoUpdateHandler = oooo00O.HISPj7KHQ7(looper, (Handler.Callback) null);
            OooOOOO oooOOOO = new OooOOOO(this);
            this.playbackInfoUpdateListener = oooOOOO;
            this.playbackInfo = o00Oo0.SJowARcXwM(oooOOo2);
            ((SJowARcXwM) hISPj7KHQ7).Oooo0oO(this, looper);
            int i = C4650Oooo0o0.HISPj7KHQ7;
            C4223OooO0oo oooO0oo = i < 31 ? new C4223OooO0oo() : C4155OooOOo0.HISPj7KHQ7(applicationContext2, this, oooOO0o2.OooOO0O);
            Handler handler2 = handler;
            CopyOnWriteArraySet<C4151OooOO0O> copyOnWriteArraySet2 = copyOnWriteArraySet;
            Context context3 = applicationContext2;
            Looper looper2 = looper;
            Object obj3 = obj2;
            int i2 = i;
            HISPj7KHQ7 hISPj7KHQ72 = r13;
            OooOo00 oooOo003 = oooOo002;
            HISPj7KHQ7 hISPj7KHQ73 = new HISPj7KHQ7(HISPj7KHQ7, oooOOo0, oooOOo2, (C4170Oooo0O0) oooOO0o2.R7N8DF4OVS.get(), cwbn6pumkk, this.repeatMode, this.shuffleModeEnabled, hISPj7KHQ7, this.seekParameters, oooOO0o2.OooO0oO, oooOO0o2.OooO0oo, this.pauseAtEndOfMediaItems, looper2, oooo00O, oooOOOO, oooO0oo);
            this.internalPlayer = hISPj7KHQ72;
            this.volume = 1.0f;
            this.repeatMode = 0;
            C4186Ooooo00 ooooo00 = C4186Ooooo00.o000O;
            this.mediaMetadata = ooooo00;
            this.playlistMetadata = ooooo00;
            this.staticAndDynamicMediaMetadata = ooooo00;
            int i3 = -1;
            this.maskingWindowIndex = -1;
            if (i2 < 21) {
                AudioTrack audioTrack = this.keepSessionIdAudioTrack;
                if (!(audioTrack == null || audioTrack.getAudioSessionId() == 0)) {
                    this.keepSessionIdAudioTrack.release();
                    this.keepSessionIdAudioTrack = null;
                }
                if (this.keepSessionIdAudioTrack == null) {
                    this.keepSessionIdAudioTrack = new AudioTrack(3, 4000, 4, 2, 2, 0, 0);
                }
                this.audioSessionId = this.keepSessionIdAudioTrack.getAudioSessionId();
            } else {
                AudioManager audioManager = (AudioManager) context3.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                if (audioManager != null) {
                    i3 = audioManager.generateAudioSessionId();
                }
                this.audioSessionId = i3;
            }
            this.currentCueGroup = C4558BsUTWEAMAI.o0000OOO;
            this.throwsWhenUsingWrongThread = true;
            OoooO00(hISPj7KHQ7);
            ((oOOO0O0O.o0Oo0Oo0.OooOO0O) cwbn6pumkk).eyd3OXAZgV(new Handler(looper2), hISPj7KHQ7);
            OooOo00 oooOo004 = oooOo003;
            copyOnWriteArraySet2.add(oooOo004);
            Context context4 = context2;
            Handler handler3 = handler2;
            C4139DxDJysLV5r dxDJysLV5r = new C4139DxDJysLV5r(context4, handler3, oooOo004);
            this.audioBecomingNoisyManager = dxDJysLV5r;
            dxDJysLV5r.Wja3o2vx62();
            C4199cWbN6pumKk cwbn6pumkk2 = new C4199cWbN6pumKk(context4, handler3, oooOo004);
            this.audioFocusManager = cwbn6pumkk2;
            cwbn6pumkk2.BsUTWEAMAI();
            o00000O o00000o = new o00000O(context4, handler3, oooOo004);
            this.streamVolumeManager = o00000o;
            o00000o.R7N8DF4OVS(C4650Oooo0o0.OooOO0O(this.audioAttributes.o0000OOO));
            o0000O00 o0000o00 = new o0000O00(context4);
            this.wakeLockManager = o0000o00;
            o0000o00.HISPj7KHQ7();
            o0000oo o0000oo = new o0000oo(context4);
            this.wifiLockManager = o0000oo;
            o0000oo.HISPj7KHQ7();
            this.deviceInfo = new C4150OooOO0(0, o00000o.eyd3OXAZgV(), o00000o.Wja3o2vx62());
            this.videoSize = C4697OooOOOO.o0000Oo0;
            this.surfaceSize = C4645OooOooo.HISPj7KHQ7;
            oooOOo0.R7N8DF4OVS(this.audioAttributes);
            o00000OO(1, 10, Integer.valueOf(this.audioSessionId));
            o00000OO(2, 10, Integer.valueOf(this.audioSessionId));
            o00000OO(1, 3, this.audioAttributes);
            o00000OO(2, 4, Integer.valueOf(this.videoScalingMode));
            o00000OO(2, 5, Integer.valueOf(this.videoChangeFrameRateStrategy));
            o00000OO(1, 9, Boolean.valueOf(this.skipSilenceEnabled));
            Object obj4 = obj3;
            o00000OO(2, 7, obj4);
            o00000OO(6, 8, obj4);
            r7n8df4ovs2.BsUTWEAMAI();
        } catch (Throwable th) {
            this.constructorFinished.BsUTWEAMAI();
            throw th;
        }
    }

    public static /* synthetic */ void OooOo0(C4159OooOo0o oooOo0o, C4207o00oO0o o00oo0o, C4628OooO0o0 oooO0o0) {
        C4209o0ooOO0 o0oooo0 = oooOo0o.wrappingPlayer;
        o00oo0o.OooOoO(new oo000o(oooO0o0));
    }

    public static void OooOo0O(C4159OooOo0o oooOo0o, C4162OooOoOO oooOoOO) {
        long j;
        boolean z;
        int i = oooOo0o.pendingOperationAcks - oooOoOO.Wja3o2vx62;
        oooOo0o.pendingOperationAcks = i;
        boolean z2 = true;
        if (oooOoOO.eyd3OXAZgV) {
            oooOo0o.pendingDiscontinuityReason = oooOoOO.DxDJysLV5r;
            oooOo0o.pendingDiscontinuity = true;
        }
        if (oooOoOO.BsUTWEAMAI) {
            oooOo0o.pendingPlayWhenReadyChangeReason = oooOoOO.R7N8DF4OVS;
        }
        if (i == 0) {
            C4204o00000oO o00000oo = oooOoOO.HISPj7KHQ7.HISPj7KHQ7;
            if (!oooOo0o.playbackInfo.HISPj7KHQ7.OooO0oo() && o00000oo.OooO0oo()) {
                oooOo0o.maskingWindowIndex = -1;
                oooOo0o.maskingWindowPositionMs = 0;
                oooOo0o.maskingPeriodIndex = 0;
            }
            if (!o00000oo.OooO0oo()) {
                List OooOOo = ((o0Oo0oo) o00000oo).OooOOo();
                C3607eyd3OXAZgV.OooO0Oo(OooOOo.size() == oooOo0o.mediaSourceHolderSnapshots.size());
                for (int i2 = 0; i2 < OooOOo.size(); i2++) {
                    oooOo0o.mediaSourceHolderSnapshots.get(i2).timeline = (C4204o00000oO) OooOOo.get(i2);
                }
            }
            if (oooOo0o.pendingDiscontinuity) {
                if (oooOoOO.HISPj7KHQ7.Wja3o2vx62.equals(oooOo0o.playbackInfo.Wja3o2vx62) && oooOoOO.HISPj7KHQ7.DxDJysLV5r == oooOo0o.playbackInfo.OooO) {
                    z2 = false;
                }
                if (!z2) {
                    j = -9223372036854775807L;
                } else if (o00000oo.OooO0oo() || oooOoOO.HISPj7KHQ7.Wja3o2vx62.HISPj7KHQ7()) {
                    j = oooOoOO.HISPj7KHQ7.DxDJysLV5r;
                } else {
                    o00Oo0 o00oo0 = oooOoOO.HISPj7KHQ7;
                    OooOo00 oooOo00 = o00oo0.Wja3o2vx62;
                    long j2 = o00oo0.DxDJysLV5r;
                    o00000oo.SJowARcXwM(oooOo00.HISPj7KHQ7, oooOo0o.period);
                    j = j2 + oooOo0o.period.o0000Oo0;
                }
                z = z2;
            } else {
                j = -9223372036854775807L;
                z = false;
            }
            oooOo0o.pendingDiscontinuity = false;
            oooOo0o.o0000OOo(oooOoOO.HISPj7KHQ7, 1, oooOo0o.pendingPlayWhenReadyChangeReason, false, z, oooOo0o.pendingDiscontinuityReason, j, -1, false);
        }
    }

    public static long o00oO0o(o00Oo0 o00oo0) {
        o0000Ooo o0000ooo = new o0000Ooo();
        C4203o00000o0 o00000o0 = new C4203o00000o0();
        o00oo0.HISPj7KHQ7.SJowARcXwM(o00oo0.Wja3o2vx62.HISPj7KHQ7, o00000o0);
        long j = o00oo0.eyd3OXAZgV;
        if (j != C.TIME_UNSET) {
            return o00000o0.o0000Oo0 + j;
        }
        return o00oo0.HISPj7KHQ7.OooO0o0(o00000o0.o0000OOO, o0000ooo, 0).o0000oOO;
    }

    public static boolean o0OO00O(o00Oo0 o00oo0) {
        return o00oo0.BsUTWEAMAI == 3 && o00oo0.OooO0OO && o00oo0.OooO0Oo == 0;
    }

    public final void Oooo(C4220OooO0Oo oooO0Oo) {
        ((SJowARcXwM) this.analyticsCollector).OooOoo(oooO0Oo);
    }

    public final void OoooO(SurfaceView surfaceView) {
        o0000Oo();
        SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
        o0000Oo();
        if (holder != null && holder == this.surfaceHolder) {
            OoooO0O();
        }
    }

    public final C4186Ooooo00 OoooO0() {
        C4204o00000oO Oooooo = Oooooo();
        if (Oooooo.OooO0oo()) {
            return this.staticAndDynamicMediaMetadata;
        }
        C4184OoooOoO ooooOoO = Oooooo.OooO0o0(OooooO0(), (o0000Ooo) this.o0000OO, 0).o0000OOO;
        C4186Ooooo00 ooooo00 = this.staticAndDynamicMediaMetadata;
        ooooo00.getClass();
        C4185OoooOoo ooooOoo = new C4185OoooOoo(ooooo00);
        ooooOoo.OooOo(ooooOoO.o0000OOo);
        return new C4186Ooooo00(ooooOoo);
    }

    public final void OoooO00(C4207o00oO0o o00oo0o) {
        OooOOO oooOOO = this.listeners;
        o00oo0o.getClass();
        oooOOO.Wja3o2vx62(o00oo0o);
    }

    public final void OoooO0O() {
        o0000Oo();
        o00000O0();
        o0000O0O((Object) null);
        o000000(0, 0);
    }

    public final void OoooOO0(TextureView textureView2) {
        o0000Oo();
        if (textureView2 != null && textureView2 == this.textureView) {
            OoooO0O();
        }
    }

    public final Looper OoooOOO() {
        return this.applicationLooper;
    }

    public final C4208o00ooo OoooOOo() {
        o0000Oo();
        return this.availableCommands;
    }

    public final long OoooOo0() {
        o0000Oo();
        if (this.playbackInfo.HISPj7KHQ7.OooO0oo()) {
            return this.maskingWindowPositionMs;
        }
        o00Oo0 o00oo0 = this.playbackInfo;
        if (o00oo0.OooO0O0.DxDJysLV5r != o00oo0.Wja3o2vx62.DxDJysLV5r) {
            return C4650Oooo0o0.OooOoOO(o00oo0.HISPj7KHQ7.OooO0o0(OooooO0(), (o0000Ooo) this.o0000OO, 0).o0000oOo);
        }
        long j = o00oo0.OooO0oO;
        if (this.playbackInfo.OooO0O0.HISPj7KHQ7()) {
            o00Oo0 o00oo02 = this.playbackInfo;
            C4203o00000o0 SJowARcXwM = o00oo02.HISPj7KHQ7.SJowARcXwM(o00oo02.OooO0O0.HISPj7KHQ7, this.period);
            long R7N8DF4OVS = SJowARcXwM.R7N8DF4OVS(this.playbackInfo.OooO0O0.Wja3o2vx62);
            j = R7N8DF4OVS == Long.MIN_VALUE ? SJowARcXwM.o0000OOo : R7N8DF4OVS;
        }
        o00Oo0 o00oo03 = this.playbackInfo;
        o00oo03.HISPj7KHQ7.SJowARcXwM(o00oo03.OooO0O0.HISPj7KHQ7, this.period);
        return C4650Oooo0o0.OooOoOO(j + this.period.o0000Oo0);
    }

    public final long OoooOoO() {
        o0000Oo();
        if (!oo0o0Oo()) {
            return OooooOo();
        }
        o00Oo0 o00oo0 = this.playbackInfo;
        o00oo0.HISPj7KHQ7.SJowARcXwM(o00oo0.Wja3o2vx62.HISPj7KHQ7, this.period);
        o00Oo0 o00oo02 = this.playbackInfo;
        return o00oo02.eyd3OXAZgV == C.TIME_UNSET ? C4650Oooo0o0.OooOoOO(o00oo02.HISPj7KHQ7.OooO0o0(OooooO0(), (o0000Ooo) this.o0000OO, 0).o0000oOO) : C4650Oooo0o0.OooOoOO(this.period.o0000Oo0) + C4650Oooo0o0.OooOoOO(this.playbackInfo.eyd3OXAZgV);
    }

    public final int OoooOoo() {
        o0000Oo();
        if (oo0o0Oo()) {
            return this.playbackInfo.Wja3o2vx62.Wja3o2vx62;
        }
        return -1;
    }

    public final int Ooooo00() {
        o0000Oo();
        if (oo0o0Oo()) {
            return this.playbackInfo.Wja3o2vx62.eyd3OXAZgV;
        }
        return -1;
    }

    public final C4558BsUTWEAMAI Ooooo0o() {
        o0000Oo();
        return this.currentCueGroup;
    }

    public final int OooooO0() {
        o0000Oo();
        int Ooooooo = Ooooooo();
        if (Ooooooo == -1) {
            return 0;
        }
        return Ooooooo;
    }

    public final int OooooOO() {
        o0000Oo();
        if (this.playbackInfo.HISPj7KHQ7.OooO0oo()) {
            return this.maskingPeriodIndex;
        }
        o00Oo0 o00oo0 = this.playbackInfo;
        return o00oo0.HISPj7KHQ7.Wja3o2vx62(o00oo0.Wja3o2vx62.HISPj7KHQ7);
    }

    public final long OooooOo() {
        o0000Oo();
        return C4650Oooo0o0.OooOoOO(Oooooo0(this.playbackInfo));
    }

    public final C4204o00000oO Oooooo() {
        o0000Oo();
        return this.playbackInfo.HISPj7KHQ7;
    }

    public final long Oooooo0(o00Oo0 o00oo0) {
        if (o00oo0.HISPj7KHQ7.OooO0oo()) {
            return C4650Oooo0o0.OooOo00(this.maskingWindowPositionMs);
        }
        if (o00oo0.Wja3o2vx62.HISPj7KHQ7()) {
            return o00oo0.OooO;
        }
        C4204o00000oO o00000oo = o00oo0.HISPj7KHQ7;
        OooOo00 oooOo00 = o00oo0.Wja3o2vx62;
        long j = o00oo0.OooO;
        o00000oo.SJowARcXwM(oooOo00.HISPj7KHQ7, this.period);
        return j + this.period.o0000Oo0;
    }

    public final o0000 OoooooO() {
        o0000Oo();
        return this.playbackInfo.OyIbF7L6XB.DxDJysLV5r;
    }

    public final int Ooooooo() {
        if (this.playbackInfo.HISPj7KHQ7.OooO0oo()) {
            return this.maskingWindowIndex;
        }
        o00Oo0 o00oo0 = this.playbackInfo;
        return o00oo0.HISPj7KHQ7.SJowARcXwM(o00oo0.Wja3o2vx62.HISPj7KHQ7, this.period).o0000OOO;
    }

    public final void o0000(o00Ooo o00ooo) {
        o0000Oo();
        if (!this.playbackInfo.OooO0o0.equals(o00ooo)) {
            o00Oo0 BsUTWEAMAI = this.playbackInfo.BsUTWEAMAI(o00ooo);
            this.pendingOperationAcks++;
            this.internalPlayer.OoooOoO(o00ooo);
            o0000OOo(BsUTWEAMAI, 0, 1, false, false, 5, C.TIME_UNSET, -1, false);
        }
    }

    public final void o00000(C4207o00oO0o o00oo0o) {
        o00oo0o.getClass();
        this.listeners.cWbN6pumKk(o00oo0o);
    }

    public final void o000000(int i, int i2) {
        if (i != this.surfaceSize.Wja3o2vx62() || i2 != this.surfaceSize.HISPj7KHQ7()) {
            this.surfaceSize = new C4645OooOooo(i, i2);
            this.listeners.SJowARcXwM(24, new C1968OooOOoo(i, i2, 1));
        }
    }

    public final void o000000O() {
        o0000Oo();
        boolean o00O0O = o00O0O();
        int i = 2;
        int cWbN6pumKk = this.audioFocusManager.cWbN6pumKk(2, o00O0O);
        o0000OOO(cWbN6pumKk, (!o00O0O || cWbN6pumKk == 1) ? 1 : 2, o00O0O);
        o00Oo0 o00oo0 = this.playbackInfo;
        if (o00oo0.BsUTWEAMAI == 1) {
            o00Oo0 DxDJysLV5r = o00oo0.DxDJysLV5r((ExoPlaybackException) null);
            if (DxDJysLV5r.HISPj7KHQ7.OooO0oo()) {
                i = 4;
            }
            o00Oo0 R7N8DF4OVS = DxDJysLV5r.R7N8DF4OVS(i);
            this.pendingOperationAcks++;
            this.internalPlayer.OooOo0o();
            o0000OOo(R7N8DF4OVS, 1, 1, false, false, 5, C.TIME_UNSET, -1, false);
        }
    }

    public final void o000000o() {
        AudioTrack audioTrack;
        C4632OooOOOo.BsUTWEAMAI(TAG, "Release " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.18.2] [" + C4650Oooo0o0.BsUTWEAMAI + "] [" + C4165OooOooO.Wja3o2vx62() + d9.i.e);
        o0000Oo();
        if (C4650Oooo0o0.HISPj7KHQ7 < 21 && (audioTrack = this.keepSessionIdAudioTrack) != null) {
            audioTrack.release();
            this.keepSessionIdAudioTrack = null;
        }
        this.audioBecomingNoisyManager.Wja3o2vx62();
        this.streamVolumeManager.BsUTWEAMAI();
        this.wakeLockManager.Wja3o2vx62(false);
        this.wifiLockManager.Wja3o2vx62(false);
        this.audioFocusManager.DxDJysLV5r();
        if (!this.internalPlayer.OooOoO0()) {
            this.listeners.SJowARcXwM(10, new C3962HISPj7KHQ7(8));
        }
        this.listeners.R7N8DF4OVS();
        ((Oooo0) this.playbackInfoUpdateHandler).SJowARcXwM();
        ((oOOO0O0O.o0Oo0Oo0.OooOO0O) this.bandwidthMeter).OyIbF7L6XB(this.analyticsCollector);
        o00Oo0 R7N8DF4OVS = this.playbackInfo.R7N8DF4OVS(1);
        this.playbackInfo = R7N8DF4OVS;
        o00Oo0 HISPj7KHQ7 = R7N8DF4OVS.HISPj7KHQ7(R7N8DF4OVS.Wja3o2vx62);
        this.playbackInfo = HISPj7KHQ7;
        HISPj7KHQ7.OooO0oO = HISPj7KHQ7.OooO;
        this.playbackInfo.OooO0oo = 0;
        ((SJowARcXwM) this.analyticsCollector).Oooo0o0();
        this.trackSelector.BsUTWEAMAI();
        o00000O0();
        Surface surface = this.ownedSurface;
        if (surface != null) {
            surface.release();
            this.ownedSurface = null;
        }
        if (!this.isPriorityTaskManagerRegistered) {
            this.currentCueGroup = C4558BsUTWEAMAI.o0000OOO;
            this.playerReleased = true;
            return;
        }
        throw null;
    }

    public final void o00000O(long j, int i, boolean z) {
        long j2 = j;
        int i2 = i;
        ((SJowARcXwM) this.analyticsCollector).Oooo0O0();
        C4204o00000oO o00000oo = this.playbackInfo.HISPj7KHQ7;
        if (i2 < 0 || (!o00000oo.OooO0oo() && i2 >= o00000oo.OooO0oO())) {
            throw new IllegalSeekPositionException(o00000oo, i, j);
        }
        int i3 = 1;
        this.pendingOperationAcks++;
        if (oo0o0Oo()) {
            C4632OooOOOo.R7N8DF4OVS(TAG, "seekTo ignored because an ad is playing");
            C4162OooOoOO oooOoOO = new C4162OooOoOO(this.playbackInfo);
            oooOoOO.Wja3o2vx62(1);
            ((Oooo0) ((OooOOOO) this.playbackInfoUpdateListener).o0000OO0.playbackInfoUpdateHandler).cWbN6pumKk(new C3419BsUTWEAMAI(25, ((OooOOOO) this.playbackInfoUpdateListener).o0000OO0, oooOoOO));
            return;
        }
        if (o00Ooo() != 1) {
            i3 = 2;
        }
        int OooooO0 = OooooO0();
        o00Oo0 o0O0O00 = o0O0O00(this.playbackInfo.R7N8DF4OVS(i3), o00000oo, o000OOo(o00000oo, i, j));
        this.internalPlayer.Oooo0OO(o00000oo, i, C4650Oooo0o0.OooOo00(j));
        o0000OOo(o0O0O00, 0, 1, true, true, 1, Oooooo0(o0O0O00), OooooO0, z);
    }

    public final void o00000O0() {
        if (this.sphericalGLSurfaceView != null) {
            o0OOO0o o000oOoO = o000oOoO(this.frameMetadataListener);
            o000oOoO.OooO0o0(10000);
            o000oOoO.OooO0Oo((Object) null);
            o000oOoO.OooO0OO();
            this.sphericalGLSurfaceView.BsUTWEAMAI(this.componentListener);
            this.sphericalGLSurfaceView = null;
        }
        TextureView textureView2 = this.textureView;
        if (textureView2 != null) {
            if (textureView2.getSurfaceTextureListener() != this.componentListener) {
                C4632OooOOOo.R7N8DF4OVS(TAG, "SurfaceTextureListener already unset or replaced.");
            } else {
                this.textureView.setSurfaceTextureListener((TextureView.SurfaceTextureListener) null);
            }
            this.textureView = null;
        }
        SurfaceHolder surfaceHolder2 = this.surfaceHolder;
        if (surfaceHolder2 != null) {
            surfaceHolder2.removeCallback(this.componentListener);
            this.surfaceHolder = null;
        }
    }

    public final void o00000OO(int i, int i2, Object obj) {
        for (o0O0O00 o0o0o00 : this.renderers) {
            C4197SJowARcXwM sJowARcXwM = (C4197SJowARcXwM) o0o0o00;
            if (sJowARcXwM.OooO() == i) {
                o0OOO0o o000oOoO = o000oOoO(sJowARcXwM);
                o000oOoO.OooO0o0(i2);
                o000oOoO.OooO0Oo(obj);
                o000oOoO.OooO0OO();
            }
        }
    }

    public final void o00000Oo() {
        o00000OO(1, 2, Float.valueOf(this.audioFocusManager.eyd3OXAZgV() * this.volume));
    }

    public final void o00000o0(ImmutableList immutableList) {
        o0000Oo();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < immutableList.size(); i++) {
            arrayList.add(this.mediaSourceFactory.HISPj7KHQ7((C4184OoooOoO) immutableList.get(i)));
        }
        o0000Ooo(arrayList);
    }

    public final void o00000oO(SurfaceHolder surfaceHolder2) {
        this.surfaceHolderSurfaceIsVideoOutput = false;
        this.surfaceHolder = surfaceHolder2;
        surfaceHolder2.addCallback(this.componentListener);
        Surface surface = this.surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            o000000(0, 0);
            return;
        }
        Rect surfaceFrame = this.surfaceHolder.getSurfaceFrame();
        o000000(surfaceFrame.width(), surfaceFrame.height());
    }

    public final void o00000oo(boolean z) {
        o0000Oo();
        int cWbN6pumKk = this.audioFocusManager.cWbN6pumKk(o00Ooo(), z);
        int i = 1;
        if (z && cWbN6pumKk != 1) {
            i = 2;
        }
        o0000OOO(cWbN6pumKk, i, z);
    }

    public final void o0000O(TextureView textureView2) {
        o0000Oo();
        if (textureView2 == null) {
            OoooO0O();
            return;
        }
        o00000O0();
        this.textureView = textureView2;
        if (textureView2.getSurfaceTextureListener() != null) {
            C4632OooOOOo.R7N8DF4OVS(TAG, "Replacing existing SurfaceTextureListener.");
        }
        textureView2.setSurfaceTextureListener(this.componentListener);
        SurfaceTexture surfaceTexture = textureView2.isAvailable() ? textureView2.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            o0000O0O((Object) null);
            o000000(0, 0);
            return;
        }
        o0000oO(surfaceTexture);
        o000000(textureView2.getWidth(), textureView2.getHeight());
    }

    public final void o0000O0(OooOOOO oooOOOO) {
        o0000Oo();
        this.trackSelector.getClass();
        if (!oooOOOO.equals(((OooO0o) this.trackSelector).OooO0o0())) {
            OooO0o oooO0o = (OooO0o) this.trackSelector;
            oooO0o.getClass();
            if (oooOOOO instanceof C4858SJowARcXwM) {
                oooO0o.OooOO0((C4858SJowARcXwM) oooOOOO);
            }
            C4860cWbN6pumKk cwbn6pumkk = new C4860cWbN6pumKk(oooO0o.OooO0o0());
            cwbn6pumkk.OooOOoo(oooOOOO);
            oooO0o.OooOO0(new C4858SJowARcXwM(cwbn6pumkk));
            this.listeners.SJowARcXwM(19, new oOOO0O0O.o0OO.R7N8DF4OVS(oooOOOO, 15));
        }
    }

    public final void o0000O00(int i) {
        o0000Oo();
        if (this.repeatMode != i) {
            this.repeatMode = i;
            this.internalPlayer.Ooooo00(i);
            this.listeners.BsUTWEAMAI(8, new C1958cWbN6pumKk(i));
            o0000OO();
            this.listeners.DxDJysLV5r();
        }
    }

    public final void o0000O0O(Object obj) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        for (o0O0O00 o0o0o00 : this.renderers) {
            C4197SJowARcXwM sJowARcXwM = (C4197SJowARcXwM) o0o0o00;
            if (sJowARcXwM.OooO() == 2) {
                o0OOO0o o000oOoO = o000oOoO(sJowARcXwM);
                o000oOoO.OooO0o0(1);
                o000oOoO.OooO0Oo(obj);
                o000oOoO.OooO0OO();
                arrayList.add(o000oOoO);
            }
        }
        Object obj2 = this.videoOutput;
        if (obj2 == null || obj2 == obj) {
            z = false;
        } else {
            try {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((o0OOO0o) it2.next()).HISPj7KHQ7(this.detachSurfaceTimeoutMs);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z = true;
            }
            z = false;
            Object obj3 = this.videoOutput;
            Surface surface = this.ownedSurface;
            if (obj3 == surface) {
                surface.release();
                this.ownedSurface = null;
            }
        }
        this.videoOutput = obj;
        if (z) {
            ExoPlaybackException createForUnexpected = ExoPlaybackException.createForUnexpected(new ExoTimeoutException(3), 1003);
            o00Oo0 o00oo0 = this.playbackInfo;
            o00Oo0 HISPj7KHQ7 = o00oo0.HISPj7KHQ7(o00oo0.Wja3o2vx62);
            HISPj7KHQ7.OooO0oO = HISPj7KHQ7.OooO;
            HISPj7KHQ7.OooO0oo = 0;
            o00Oo0 R7N8DF4OVS = HISPj7KHQ7.R7N8DF4OVS(1);
            if (createForUnexpected != null) {
                R7N8DF4OVS = R7N8DF4OVS.DxDJysLV5r(createForUnexpected);
            }
            this.pendingOperationAcks++;
            this.internalPlayer.o0OoOo0();
            o0000OOo(R7N8DF4OVS, 0, 1, false, R7N8DF4OVS.HISPj7KHQ7.OooO0oo() && !this.playbackInfo.HISPj7KHQ7.OooO0oo(), 4, Oooooo0(R7N8DF4OVS), -1, false);
        }
    }

    public final void o0000OO() {
        int i;
        int i2;
        boolean z = true;
        C4208o00ooo o00ooo = this.availableCommands;
        C4209o0ooOO0 o0oooo0 = this.wrappingPlayer;
        int i3 = C4650Oooo0o0.HISPj7KHQ7;
        C4159OooOo0o oooOo0o = (C4159OooOo0o) o0oooo0;
        boolean oo0o0Oo = oooOo0o.oo0o0Oo();
        boolean OooOOO = oooOo0o.OooOOO();
        C4204o00000oO Oooooo = oooOo0o.Oooooo();
        if (Oooooo.OooO0oo()) {
            i = -1;
        } else {
            int OooooO0 = oooOo0o.OooooO0();
            int oo000o = oooOo0o.oo000o();
            if (oo000o == 1) {
                oo000o = 0;
            }
            i = Oooooo.OooO0OO(OooooO0, oo000o, oooOo0o.o0ooOOo());
        }
        boolean z2 = i != -1;
        C4204o00000oO Oooooo2 = oooOo0o.Oooooo();
        if (Oooooo2.OooO0oo()) {
            i2 = -1;
        } else {
            int OooooO02 = oooOo0o.OooooO0();
            int oo000o2 = oooOo0o.oo000o();
            if (oo000o2 == 1) {
                oo000o2 = 0;
            }
            i2 = Oooooo2.BsUTWEAMAI(OooooO02, oo000o2, oooOo0o.o0ooOOo());
        }
        boolean z3 = i2 != -1;
        boolean OooOOO0 = oooOo0o.OooOOO0();
        boolean OooOO0o = oooOo0o.OooOO0o();
        boolean OooO0oo = oooOo0o.Oooooo().OooO0oo();
        C4206o00o0O o00o0o = new C4206o00o0O();
        o00o0o.Wja3o2vx62(this.o0000OOo);
        boolean z4 = !oo0o0Oo;
        o00o0o.DxDJysLV5r(4, z4);
        o00o0o.DxDJysLV5r(5, OooOOO && !oo0o0Oo);
        o00o0o.DxDJysLV5r(6, z2 && !oo0o0Oo);
        o00o0o.DxDJysLV5r(7, !OooO0oo && (z2 || !OooOOO0 || OooOOO) && !oo0o0Oo);
        o00o0o.DxDJysLV5r(8, z3 && !oo0o0Oo);
        o00o0o.DxDJysLV5r(9, !OooO0oo && (z3 || (OooOOO0 && OooOO0o)) && !oo0o0Oo);
        o00o0o.DxDJysLV5r(10, z4);
        o00o0o.DxDJysLV5r(11, OooOOO && !oo0o0Oo);
        if (!OooOOO || oo0o0Oo) {
            z = false;
        }
        o00o0o.DxDJysLV5r(12, z);
        C4208o00ooo BsUTWEAMAI = o00o0o.BsUTWEAMAI();
        this.availableCommands = BsUTWEAMAI;
        if (!BsUTWEAMAI.equals(o00ooo)) {
            this.listeners.BsUTWEAMAI(13, new OooOOOO(this));
        }
    }

    public final void o0000OO0(float f) {
        o0000Oo();
        float SJowARcXwM = C4650Oooo0o0.SJowARcXwM(f, 0.0f, 1.0f);
        if (this.volume != SJowARcXwM) {
            this.volume = SJowARcXwM;
            o00000Oo();
            this.listeners.SJowARcXwM(22, new C1966OooOOo(SJowARcXwM, 1));
        }
    }

    public final void o0000OOO(int i, int i2, boolean z) {
        int i3 = 0;
        boolean z2 = z && i != -1;
        if (z2 && i != 1) {
            i3 = 1;
        }
        o00Oo0 o00oo0 = this.playbackInfo;
        if (o00oo0.OooO0OO != z2 || o00oo0.OooO0Oo != i3) {
            this.pendingOperationAcks++;
            o00Oo0 eyd3OXAZgV = o00oo0.eyd3OXAZgV(i3, z2);
            this.internalPlayer.OoooOOo(i3, z2);
            o0000OOo(eyd3OXAZgV, 0, i2, false, false, 5, C.TIME_UNSET, -1, false);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:88:0x024b  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x027e  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0299  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x02a6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o0000OOo(oOOO0O0O.o0OOo0O.o00Oo0 r41, int r42, int r43, boolean r44, boolean r45, int r46, long r47, int r49, boolean r50) {
        /*
            r40 = this;
            r0 = r40
            r1 = r41
            r2 = r46
            oOOO0O0O.o0OOo0O.o00Oo0 r3 = r0.playbackInfo
            r0.playbackInfo = r1
            oOOO0O0O.o0OOo0O.o00000oO r4 = r3.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o00000oO r5 = r1.HISPj7KHQ7
            boolean r4 = r4.equals(r5)
            r5 = 1
            r4 = r4 ^ r5
            oOOO0O0O.o0OOo0O.o00000oO r6 = r3.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o00000oO r7 = r1.HISPj7KHQ7
            boolean r8 = r7.OooO0oo()
            r9 = -1
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
            r12 = 3
            r13 = 0
            if (r8 == 0) goto L_0x0035
            boolean r8 = r6.OooO0oo()
            if (r8 == 0) goto L_0x0035
            android.util.Pair r6 = new android.util.Pair
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r6.<init>(r7, r10)
            goto L_0x00cf
        L_0x0035:
            boolean r8 = r7.OooO0oo()
            boolean r9 = r6.OooO0oo()
            if (r8 == r9) goto L_0x004c
            android.util.Pair r6 = new android.util.Pair
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            java.lang.Integer r8 = java.lang.Integer.valueOf(r12)
            r6.<init>(r7, r8)
            goto L_0x00cf
        L_0x004c:
            oOOO0O0O.o0Oo0.OooOo00 r8 = r3.Wja3o2vx62
            java.lang.Object r9 = r8.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o00000o0 r12 = r0.period
            oOOO0O0O.o0OOo0O.o00000o0 r9 = r6.SJowARcXwM(r9, r12)
            int r9 = r9.o0000OOO
            java.lang.Object r12 = r0.o0000OO
            oOOO0O0O.o0OOo0O.o0000Ooo r12 = (oOOO0O0O.o0OOo0O.o0000Ooo) r12
            oOOO0O0O.o0OOo0O.o0000Ooo r6 = r6.OooO0o0(r9, r12, r13)
            java.lang.Object r6 = r6.o0000OO0
            oOOO0O0O.o0Oo0.OooOo00 r9 = r1.Wja3o2vx62
            java.lang.Object r11 = r9.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o00000o0 r15 = r0.period
            oOOO0O0O.o0OOo0O.o00000o0 r11 = r7.SJowARcXwM(r11, r15)
            int r11 = r11.o0000OOO
            oOOO0O0O.o0OOo0O.o0000Ooo r7 = r7.OooO0o0(r11, r12, r13)
            java.lang.Object r7 = r7.o0000OO0
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L_0x009c
            if (r45 == 0) goto L_0x0080
            if (r2 != 0) goto L_0x0080
            r6 = r5
            goto L_0x0089
        L_0x0080:
            if (r45 == 0) goto L_0x0086
            if (r2 != r5) goto L_0x0086
            r6 = 2
            goto L_0x0089
        L_0x0086:
            if (r4 == 0) goto L_0x0096
            r6 = 3
        L_0x0089:
            android.util.Pair r7 = new android.util.Pair
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r7.<init>(r8, r6)
            r6 = r7
            goto L_0x00cf
        L_0x0096:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x009c:
            if (r45 == 0) goto L_0x00b5
            if (r2 != 0) goto L_0x00b5
            long r6 = r8.DxDJysLV5r
            long r8 = r9.DxDJysLV5r
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 >= 0) goto L_0x00b5
            android.util.Pair r6 = new android.util.Pair
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            r8 = 0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            r6.<init>(r7, r9)
            goto L_0x00cf
        L_0x00b5:
            if (r45 == 0) goto L_0x00c8
            if (r2 != r5) goto L_0x00c8
            if (r50 == 0) goto L_0x00c8
            android.util.Pair r6 = new android.util.Pair
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            r8 = 2
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            r6.<init>(r7, r9)
            goto L_0x00cf
        L_0x00c8:
            android.util.Pair r6 = new android.util.Pair
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r6.<init>(r7, r10)
        L_0x00cf:
            java.lang.Object r7 = r6.first
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            java.lang.Object r6 = r6.second
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            oOOO0O0O.o0OOo0O.Ooooo00 r8 = r0.mediaMetadata
            if (r7 == 0) goto L_0x010c
            oOOO0O0O.o0OOo0O.o00000oO r10 = r1.HISPj7KHQ7
            boolean r10 = r10.OooO0oo()
            if (r10 != 0) goto L_0x0106
            oOOO0O0O.o0OOo0O.o00000oO r10 = r1.HISPj7KHQ7
            oOOO0O0O.o0Oo0.OooOo00 r11 = r1.Wja3o2vx62
            java.lang.Object r11 = r11.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o00000o0 r12 = r0.period
            oOOO0O0O.o0OOo0O.o00000o0 r10 = r10.SJowARcXwM(r11, r12)
            int r10 = r10.o0000OOO
            oOOO0O0O.o0OOo0O.o00000oO r11 = r1.HISPj7KHQ7
            java.lang.Object r12 = r0.o0000OO
            oOOO0O0O.o0OOo0O.o0000Ooo r12 = (oOOO0O0O.o0OOo0O.o0000Ooo) r12
            oOOO0O0O.o0OOo0O.o0000Ooo r10 = r11.OooO0o0(r10, r12, r13)
            oOOO0O0O.o0OOo0O.OoooOoO r10 = r10.o0000OOO
            goto L_0x0107
        L_0x0106:
            r10 = 0
        L_0x0107:
            oOOO0O0O.o0OOo0O.Ooooo00 r11 = oOOO0O0O.o0OOo0O.C4186Ooooo00.o000O
            r0.staticAndDynamicMediaMetadata = r11
            goto L_0x010d
        L_0x010c:
            r10 = 0
        L_0x010d:
            if (r7 != 0) goto L_0x0119
            java.util.List r11 = r3.OooO00o
            java.util.List r12 = r1.OooO00o
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x0153
        L_0x0119:
            oOOO0O0O.o0OOo0O.Ooooo00 r8 = r0.staticAndDynamicMediaMetadata
            r8.getClass()
            oOOO0O0O.o0OOo0O.OoooOoo r11 = new oOOO0O0O.o0OOo0O.OoooOoo
            r11.<init>(r8)
            java.util.List r8 = r1.OooO00o
            r12 = 0
        L_0x0126:
            int r15 = r8.size()
            if (r12 >= r15) goto L_0x0148
            java.lang.Object r15 = r8.get(r12)
            com.google.android.exoplayer2.metadata.Metadata r15 = (com.google.android.exoplayer2.metadata.Metadata) r15
            r9 = 0
        L_0x0133:
            int r13 = r15.cWbN6pumKk()
            if (r9 >= r13) goto L_0x0143
            com.google.android.exoplayer2.metadata.Metadata$Entry r13 = r15.R7N8DF4OVS(r9)
            r13.OooOOOo(r11)
            int r9 = r9 + 1
            goto L_0x0133
        L_0x0143:
            int r12 = r12 + 1
            r13 = 0
            goto L_0x0126
        L_0x0148:
            oOOO0O0O.o0OOo0O.Ooooo00 r8 = new oOOO0O0O.o0OOo0O.Ooooo00
            r8.<init>(r11)
            r0.staticAndDynamicMediaMetadata = r8
            oOOO0O0O.o0OOo0O.Ooooo00 r8 = r40.OoooO0()
        L_0x0153:
            oOOO0O0O.o0OOo0O.Ooooo00 r9 = r0.mediaMetadata
            boolean r9 = r8.equals(r9)
            r9 = r9 ^ r5
            r0.mediaMetadata = r8
            boolean r8 = r3.OooO0OO
            boolean r11 = r1.OooO0OO
            if (r8 == r11) goto L_0x0164
            r8 = r5
            goto L_0x0165
        L_0x0164:
            r8 = 0
        L_0x0165:
            int r11 = r3.BsUTWEAMAI
            int r12 = r1.BsUTWEAMAI
            if (r11 == r12) goto L_0x016d
            r11 = r5
            goto L_0x016e
        L_0x016d:
            r11 = 0
        L_0x016e:
            if (r11 != 0) goto L_0x0172
            if (r8 == 0) goto L_0x0175
        L_0x0172:
            r40.o0000Oo0()
        L_0x0175:
            boolean r12 = r3.cWbN6pumKk
            boolean r13 = r1.cWbN6pumKk
            if (r12 == r13) goto L_0x017d
            r12 = r5
            goto L_0x017e
        L_0x017d:
            r12 = 0
        L_0x017e:
            if (r4 == 0) goto L_0x018e
            oOOO0O0O.o0Oo0Oo.OooOOO r4 = r0.listeners
            oOOO0O0O.o0OOo0O.OooOOOo r13 = new oOOO0O0O.o0OOo0O.OooOOOo
            r14 = 0
            r15 = r42
            r13.<init>(r1, r15, r14)
            r14 = 0
            r4.BsUTWEAMAI(r14, r13)
        L_0x018e:
            if (r45 == 0) goto L_0x02c9
            oOOO0O0O.o0OOo0O.o00000o0 r4 = new oOOO0O0O.o0OOo0O.o00000o0
            r4.<init>()
            oOOO0O0O.o0OOo0O.o00000oO r13 = r3.HISPj7KHQ7
            boolean r13 = r13.OooO0oo()
            if (r13 != 0) goto L_0x01d3
            oOOO0O0O.o0Oo0.OooOo00 r13 = r3.Wja3o2vx62
            java.lang.Object r13 = r13.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o00000oO r14 = r3.HISPj7KHQ7
            r14.SJowARcXwM(r13, r4)
            int r14 = r4.o0000OOO
            oOOO0O0O.o0OOo0O.o00000oO r15 = r3.HISPj7KHQ7
            int r15 = r15.Wja3o2vx62(r13)
            oOOO0O0O.o0OOo0O.o00000oO r5 = r3.HISPj7KHQ7
            r42 = r13
            java.lang.Object r13 = r0.o0000OO
            oOOO0O0O.o0OOo0O.o0000Ooo r13 = (oOOO0O0O.o0OOo0O.o0000Ooo) r13
            r16 = r11
            r17 = r12
            r11 = 0
            oOOO0O0O.o0OOo0O.o0000Ooo r5 = r5.OooO0o0(r14, r13, r11)
            java.lang.Object r5 = r5.o0000OO0
            java.lang.Object r11 = r0.o0000OO
            oOOO0O0O.o0OOo0O.o0000Ooo r11 = (oOOO0O0O.o0OOo0O.o0000Ooo) r11
            oOOO0O0O.o0OOo0O.OoooOoO r11 = r11.o0000OOO
            r22 = r42
            r19 = r5
            r21 = r11
            r20 = r14
            r23 = r15
            goto L_0x01e1
        L_0x01d3:
            r16 = r11
            r17 = r12
            r20 = r49
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = -1
        L_0x01e1:
            if (r2 != 0) goto L_0x020f
            oOOO0O0O.o0Oo0.OooOo00 r5 = r3.Wja3o2vx62
            boolean r5 = r5.HISPj7KHQ7()
            if (r5 == 0) goto L_0x01fa
            oOOO0O0O.o0Oo0.OooOo00 r5 = r3.Wja3o2vx62
            int r11 = r5.Wja3o2vx62
            int r5 = r5.eyd3OXAZgV
            long r4 = r4.Wja3o2vx62(r11, r5)
            long r11 = o00oO0o(r3)
            goto L_0x0224
        L_0x01fa:
            oOOO0O0O.o0Oo0.OooOo00 r5 = r3.Wja3o2vx62
            int r5 = r5.BsUTWEAMAI
            r11 = -1
            if (r5 == r11) goto L_0x0209
            oOOO0O0O.o0OOo0O.o00Oo0 r4 = r0.playbackInfo
            long r4 = o00oO0o(r4)
        L_0x0207:
            r11 = r4
            goto L_0x0224
        L_0x0209:
            long r11 = r4.o0000Oo0
            long r4 = r4.o0000OOo
            long r4 = r4 + r11
            goto L_0x0207
        L_0x020f:
            oOOO0O0O.o0Oo0.OooOo00 r5 = r3.Wja3o2vx62
            boolean r5 = r5.HISPj7KHQ7()
            if (r5 == 0) goto L_0x021e
            long r4 = r3.OooO
            long r11 = o00oO0o(r3)
            goto L_0x0224
        L_0x021e:
            long r4 = r4.o0000Oo0
            long r11 = r3.OooO
            long r4 = r4 + r11
            goto L_0x0207
        L_0x0224:
            oOOO0O0O.o0OOo0O.o00oO0O r13 = new oOOO0O0O.o0OOo0O.o00oO0O
            long r24 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoOO(r4)
            long r26 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoOO(r11)
            oOOO0O0O.o0Oo0.OooOo00 r4 = r3.Wja3o2vx62
            int r5 = r4.Wja3o2vx62
            int r4 = r4.eyd3OXAZgV
            r18 = r13
            r28 = r5
            r29 = r4
            r18.<init>(r19, r20, r21, r22, r23, r24, r26, r28, r29)
            int r4 = r40.OooooO0()
            oOOO0O0O.o0OOo0O.o00Oo0 r5 = r0.playbackInfo
            oOOO0O0O.o0OOo0O.o00000oO r5 = r5.HISPj7KHQ7
            boolean r5 = r5.OooO0oo()
            if (r5 != 0) goto L_0x027e
            oOOO0O0O.o0OOo0O.o00Oo0 r5 = r0.playbackInfo
            oOOO0O0O.o0Oo0.OooOo00 r11 = r5.Wja3o2vx62
            java.lang.Object r11 = r11.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o00000oO r5 = r5.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o00000o0 r12 = r0.period
            r5.SJowARcXwM(r11, r12)
            oOOO0O0O.o0OOo0O.o00Oo0 r5 = r0.playbackInfo
            oOOO0O0O.o0OOo0O.o00000oO r5 = r5.HISPj7KHQ7
            int r5 = r5.Wja3o2vx62(r11)
            oOOO0O0O.o0OOo0O.o00Oo0 r12 = r0.playbackInfo
            oOOO0O0O.o0OOo0O.o00000oO r12 = r12.HISPj7KHQ7
            java.lang.Object r14 = r0.o0000OO
            oOOO0O0O.o0OOo0O.o0000Ooo r14 = (oOOO0O0O.o0OOo0O.o0000Ooo) r14
            r18 = r8
            r15 = r9
            r8 = 0
            oOOO0O0O.o0OOo0O.o0000Ooo r8 = r12.OooO0o0(r4, r14, r8)
            java.lang.Object r9 = r8.o0000OO0
            oOOO0O0O.o0OOo0O.OoooOoO r8 = r14.o0000OOO
            r33 = r5
            r31 = r8
            r29 = r9
            r32 = r11
            goto L_0x0289
        L_0x027e:
            r18 = r8
            r15 = r9
            r29 = 0
            r31 = 0
            r32 = 0
            r33 = -1
        L_0x0289:
            long r34 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoOO(r47)
            oOOO0O0O.o0OOo0O.o00oO0O r5 = new oOOO0O0O.o0OOo0O.o00oO0O
            oOOO0O0O.o0OOo0O.o00Oo0 r8 = r0.playbackInfo
            oOOO0O0O.o0Oo0.OooOo00 r8 = r8.Wja3o2vx62
            boolean r8 = r8.HISPj7KHQ7()
            if (r8 == 0) goto L_0x02a6
            oOOO0O0O.o0OOo0O.o00Oo0 r8 = r0.playbackInfo
            long r8 = o00oO0o(r8)
            long r8 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoOO(r8)
            r36 = r8
            goto L_0x02a8
        L_0x02a6:
            r36 = r34
        L_0x02a8:
            oOOO0O0O.o0OOo0O.o00Oo0 r8 = r0.playbackInfo
            oOOO0O0O.o0Oo0.OooOo00 r8 = r8.Wja3o2vx62
            int r9 = r8.Wja3o2vx62
            int r8 = r8.eyd3OXAZgV
            r28 = r5
            r30 = r4
            r38 = r9
            r39 = r8
            r28.<init>(r29, r30, r31, r32, r33, r34, r36, r38, r39)
            oOOO0O0O.o0Oo0Oo.OooOOO r4 = r0.listeners
            com.facebook.internal.BsUTWEAMAI r8 = new com.facebook.internal.BsUTWEAMAI
            r9 = 4
            r8.<init>((int) r2, (java.lang.Object) r13, (java.lang.Object) r5, (int) r9)
            r2 = 11
            r4.BsUTWEAMAI(r2, r8)
            goto L_0x02d0
        L_0x02c9:
            r18 = r8
            r15 = r9
            r16 = r11
            r17 = r12
        L_0x02d0:
            if (r7 == 0) goto L_0x02de
            oOOO0O0O.o0Oo0Oo.OooOOO r2 = r0.listeners
            oOOO0O0O.o00O00o0.OooOOOo r4 = new oOOO0O0O.o00O00o0.OooOOOo
            r5 = 2
            r4.<init>(r10, r6, r5)
            r5 = 1
            r2.BsUTWEAMAI(r5, r4)
        L_0x02de:
            com.google.android.exoplayer2.ExoPlaybackException r2 = r3.R7N8DF4OVS
            com.google.android.exoplayer2.ExoPlaybackException r4 = r1.R7N8DF4OVS
            if (r2 == r4) goto L_0x0301
            oOOO0O0O.o0Oo0Oo.OooOOO r2 = r0.listeners
            oOOO0O0O.o0OOo0O.OooOOO r4 = new oOOO0O0O.o0OOo0O.OooOOO
            r5 = 8
            r4.<init>(r1, r5)
            r5 = 10
            r2.BsUTWEAMAI(r5, r4)
            com.google.android.exoplayer2.ExoPlaybackException r2 = r1.R7N8DF4OVS
            if (r2 == 0) goto L_0x0301
            oOOO0O0O.o0Oo0Oo.OooOOO r2 = r0.listeners
            oOOO0O0O.o0OOo0O.OooOOO r4 = new oOOO0O0O.o0OOo0O.OooOOO
            r6 = 0
            r4.<init>(r1, r6)
            r2.BsUTWEAMAI(r5, r4)
        L_0x0301:
            oOOO0O0O.o0oOoo00.OooOOo r2 = r3.OyIbF7L6XB
            oOOO0O0O.o0oOoo00.OooOOo r4 = r1.OyIbF7L6XB
            if (r2 == r4) goto L_0x031c
            oOOO0O0O.o0oOoo00.OooOOo0 r2 = r0.trackSelector
            java.lang.Object r4 = r4.BsUTWEAMAI
            oOOO0O0O.o0oOoo00.OooOO0O r4 = (oOOO0O0O.o0oOoo00.OooOO0O) r4
            r2.DxDJysLV5r(r4)
            oOOO0O0O.o0Oo0Oo.OooOOO r2 = r0.listeners
            oOOO0O0O.o0OOo0O.OooOOO r4 = new oOOO0O0O.o0OOo0O.OooOOO
            r5 = 1
            r4.<init>(r1, r5)
            r5 = 2
            r2.BsUTWEAMAI(r5, r4)
        L_0x031c:
            if (r15 == 0) goto L_0x032e
            oOOO0O0O.o0OOo0O.Ooooo00 r2 = r0.mediaMetadata
            oOOO0O0O.o0Oo0Oo.OooOOO r4 = r0.listeners
            oOOO0O0O.o0OO.R7N8DF4OVS r5 = new oOOO0O0O.o0OO.R7N8DF4OVS
            r6 = 14
            r5.<init>(r2, r6)
            r2 = 14
            r4.BsUTWEAMAI(r2, r5)
        L_0x032e:
            if (r17 == 0) goto L_0x033c
            oOOO0O0O.o0Oo0Oo.OooOOO r2 = r0.listeners
            oOOO0O0O.o0OOo0O.OooOOO r4 = new oOOO0O0O.o0OOo0O.OooOOO
            r5 = 2
            r4.<init>(r1, r5)
            r5 = 3
            r2.BsUTWEAMAI(r5, r4)
        L_0x033c:
            if (r16 != 0) goto L_0x0340
            if (r18 == 0) goto L_0x034c
        L_0x0340:
            oOOO0O0O.o0Oo0Oo.OooOOO r2 = r0.listeners
            oOOO0O0O.o0OOo0O.OooOOO r4 = new oOOO0O0O.o0OOo0O.OooOOO
            r5 = 3
            r4.<init>(r1, r5)
            r5 = -1
            r2.BsUTWEAMAI(r5, r4)
        L_0x034c:
            if (r16 == 0) goto L_0x0359
            oOOO0O0O.o0Oo0Oo.OooOOO r2 = r0.listeners
            oOOO0O0O.o0OOo0O.OooOOO r4 = new oOOO0O0O.o0OOo0O.OooOOO
            r5 = 4
            r4.<init>(r1, r5)
            r2.BsUTWEAMAI(r5, r4)
        L_0x0359:
            if (r18 == 0) goto L_0x0369
            oOOO0O0O.o0Oo0Oo.OooOOO r2 = r0.listeners
            oOOO0O0O.o0OOo0O.OooOOOo r4 = new oOOO0O0O.o0OOo0O.OooOOOo
            r5 = 1
            r6 = r43
            r4.<init>(r1, r6, r5)
            r5 = 5
            r2.BsUTWEAMAI(r5, r4)
        L_0x0369:
            int r2 = r3.OooO0Oo
            int r4 = r1.OooO0Oo
            if (r2 == r4) goto L_0x037b
            oOOO0O0O.o0Oo0Oo.OooOOO r2 = r0.listeners
            oOOO0O0O.o0OOo0O.OooOOO r4 = new oOOO0O0O.o0OOo0O.OooOOO
            r5 = 5
            r4.<init>(r1, r5)
            r5 = 6
            r2.BsUTWEAMAI(r5, r4)
        L_0x037b:
            boolean r2 = o0OO00O(r3)
            boolean r4 = o0OO00O(r41)
            if (r2 == r4) goto L_0x0391
            oOOO0O0O.o0Oo0Oo.OooOOO r2 = r0.listeners
            oOOO0O0O.o0OOo0O.OooOOO r4 = new oOOO0O0O.o0OOo0O.OooOOO
            r5 = 6
            r4.<init>(r1, r5)
            r5 = 7
            r2.BsUTWEAMAI(r5, r4)
        L_0x0391:
            oOOO0O0O.o0OOo0O.o00Ooo r2 = r3.OooO0o0
            oOOO0O0O.o0OOo0O.o00Ooo r4 = r1.OooO0o0
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x03a8
            oOOO0O0O.o0Oo0Oo.OooOOO r2 = r0.listeners
            oOOO0O0O.o0OOo0O.OooOOO r4 = new oOOO0O0O.o0OOo0O.OooOOO
            r5 = 7
            r4.<init>(r1, r5)
            r5 = 12
            r2.BsUTWEAMAI(r5, r4)
        L_0x03a8:
            if (r44 == 0) goto L_0x03b7
            oOOO0O0O.o0Oo0Oo.OooOOO r2 = r0.listeners
            oOOO0O0O.o0OO00oo.HISPj7KHQ7 r4 = new oOOO0O0O.o0OO00oo.HISPj7KHQ7
            r5 = 9
            r4.<init>(r5)
            r5 = -1
            r2.BsUTWEAMAI(r5, r4)
        L_0x03b7:
            r40.o0000OO()
            oOOO0O0O.o0Oo0Oo.OooOOO r2 = r0.listeners
            r2.DxDJysLV5r()
            boolean r2 = r3.OooO0o
            boolean r1 = r1.OooO0o
            if (r2 == r1) goto L_0x03df
            java.util.concurrent.CopyOnWriteArraySet<oOOO0O0O.o0OOo0O.OooOO0O> r1 = r0.audioOffloadListeners
            java.util.Iterator r1 = r1.iterator()
        L_0x03cb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x03df
            java.lang.Object r2 = r1.next()
            oOOO0O0O.o0OOo0O.OooOO0O r2 = (oOOO0O0O.o0OOo0O.C4151OooOO0O) r2
            oOOO0O0O.o0OOo0O.OooOo00 r2 = (oOOO0O0O.o0OOo0O.OooOo00) r2
            oOOO0O0O.o0OOo0O.OooOo0o r2 = r2.o0000OO0
            r2.o0000Oo0()
            goto L_0x03cb
        L_0x03df:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0O.C4159OooOo0o.o0000OOo(oOOO0O0O.o0OOo0O.o00Oo0, int, int, boolean, boolean, int, long, int, boolean):void");
    }

    public final void o0000Oo() {
        this.constructorFinished.Wja3o2vx62();
        if (Thread.currentThread() != this.applicationLooper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = this.applicationLooper.getThread().getName();
            int i = C4650Oooo0o0.HISPj7KHQ7;
            Locale locale = Locale.US;
            String OooO00o = C2371HISPj7KHQ7.OooO00o("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread");
            if (!this.throwsWhenUsingWrongThread) {
                C4632OooOOOo.cWbN6pumKk(TAG, OooO00o, this.hasNotifiedFullWrongThreadWarning ? null : new IllegalStateException());
                this.hasNotifiedFullWrongThreadWarning = true;
                return;
            }
            throw new IllegalStateException(OooO00o);
        }
    }

    public final void o0000Oo0() {
        int o00Ooo = o00Ooo();
        boolean z = true;
        if (o00Ooo != 1) {
            if (o00Ooo == 2 || o00Ooo == 3) {
                o0000Oo();
                boolean z2 = this.playbackInfo.OooO0o;
                o0000O00 o0000o00 = this.wakeLockManager;
                if (!o00O0O() || z2) {
                    z = false;
                }
                o0000o00.Wja3o2vx62(z);
                this.wifiLockManager.Wja3o2vx62(o00O0O());
                return;
            } else if (o00Ooo != 4) {
                throw new IllegalStateException();
            }
        }
        this.wakeLockManager.Wja3o2vx62(false);
        this.wifiLockManager.Wja3o2vx62(false);
    }

    public final void o0000Ooo(List list) {
        o0000Oo();
        Ooooooo();
        OooooOo();
        this.pendingOperationAcks++;
        if (!this.mediaSourceHolderSnapshots.isEmpty()) {
            int size = this.mediaSourceHolderSnapshots.size();
            for (int i = size - 1; i >= 0; i--) {
                this.mediaSourceHolderSnapshots.remove(i);
            }
            this.shuffleOrder = ((C4543OoooOoo) this.shuffleOrder).eyd3OXAZgV(size);
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            C4194Ooooooo ooooooo = new C4194Ooooooo((C4516OooOo0O) list.get(i2), this.useLazyPreparation);
            arrayList.add(ooooooo);
            this.mediaSourceHolderSnapshots.add(i2, new C4158OooOo0O(ooooooo.Wja3o2vx62, ooooooo.HISPj7KHQ7.OooOoO()));
        }
        C4543OoooOoo Wja3o2vx62 = ((C4543OoooOoo) this.shuffleOrder).Wja3o2vx62(arrayList.size());
        this.shuffleOrder = Wja3o2vx62;
        o0Oo0oo o0oo0oo = new o0Oo0oo(this.mediaSourceHolderSnapshots, Wja3o2vx62);
        if (o0oo0oo.OooO0oo() || -1 < o0oo0oo.OooO0oO()) {
            int HISPj7KHQ7 = o0oo0oo.HISPj7KHQ7(this.shuffleModeEnabled);
            o00Oo0 o0O0O00 = o0O0O00(this.playbackInfo, o0oo0oo, o000OOo(o0oo0oo, HISPj7KHQ7, C.TIME_UNSET));
            int i3 = o0O0O00.BsUTWEAMAI;
            if (!(HISPj7KHQ7 == -1 || i3 == 1)) {
                i3 = (o0oo0oo.OooO0oo() || HISPj7KHQ7 >= o0oo0oo.OooO0oO()) ? 4 : 2;
            }
            o00Oo0 R7N8DF4OVS = o0O0O00.R7N8DF4OVS(i3);
            this.internalPlayer.OoooOO0(HISPj7KHQ7, C4650Oooo0o0.OooOo00(C.TIME_UNSET), arrayList, this.shuffleOrder);
            o0000OOo(R7N8DF4OVS, 0, 1, false, !this.playbackInfo.Wja3o2vx62.HISPj7KHQ7.equals(R7N8DF4OVS.Wja3o2vx62.HISPj7KHQ7) && !this.playbackInfo.HISPj7KHQ7.OooO0oo(), 4, Oooooo0(R7N8DF4OVS), -1, false);
            return;
        }
        throw new IllegalSeekPositionException(o0oo0oo, -1, C.TIME_UNSET);
    }

    public final void o0000oO(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        o0000O0O(surface);
        this.ownedSurface = surface;
    }

    public final void o0000oo(boolean z) {
        o0000Oo();
        if (this.shuffleModeEnabled != z) {
            this.shuffleModeEnabled = z;
            this.internalPlayer.OooooO0(z);
            this.listeners.BsUTWEAMAI(9, new C1971OooOo0o(z, 1));
            o0000OO();
            this.listeners.DxDJysLV5r();
        }
    }

    public final void o000OO(SurfaceView surfaceView) {
        o0000Oo();
        if (surfaceView instanceof C4685OooO0O0) {
            o00000O0();
            o0000O0O(surfaceView);
            o00000oO(surfaceView.getHolder());
        } else if (surfaceView instanceof C4714OooO0o) {
            o00000O0();
            this.sphericalGLSurfaceView = (C4714OooO0o) surfaceView;
            o0OOO0o o000oOoO = o000oOoO(this.frameMetadataListener);
            o000oOoO.OooO0o0(10000);
            o000oOoO.OooO0Oo(this.sphericalGLSurfaceView);
            o000oOoO.OooO0OO();
            this.sphericalGLSurfaceView.DxDJysLV5r(this.componentListener);
            o0000O0O(this.sphericalGLSurfaceView.getVideoSurface());
            o00000oO(surfaceView.getHolder());
        } else {
            SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
            o0000Oo();
            if (holder == null) {
                OoooO0O();
                return;
            }
            o00000O0();
            this.surfaceHolderSurfaceIsVideoOutput = true;
            this.surfaceHolder = holder;
            holder.addCallback(this.componentListener);
            Surface surface = holder.getSurface();
            if (surface == null || !surface.isValid()) {
                o0000O0O((Object) null);
                o000000(0, 0);
                return;
            }
            o0000O0O(surface);
            Rect surfaceFrame = holder.getSurfaceFrame();
            o000000(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public final Pair o000OOo(C4204o00000oO o00000oo, int i, long j) {
        if (o00000oo.OooO0oo()) {
            this.maskingWindowIndex = i;
            if (j == C.TIME_UNSET) {
                j = 0;
            }
            this.maskingWindowPositionMs = j;
            this.maskingPeriodIndex = 0;
            return null;
        }
        if (i == -1 || i >= o00000oo.OooO0oO()) {
            i = o00000oo.HISPj7KHQ7(this.shuffleModeEnabled);
            j = C4650Oooo0o0.OooOoOO(o00000oo.OooO0o0(i, (o0000Ooo) this.o0000OO, 0).o0000oOO);
        }
        return o00000oo.OooO00o((o0000Ooo) this.o0000OO, this.period, i, C4650Oooo0o0.OooOo00(j));
    }

    public final o0OOO0o o000oOoO(C4210o0ooOoO o0ooooo) {
        int Ooooooo = Ooooooo();
        HISPj7KHQ7 hISPj7KHQ7 = this.internalPlayer;
        C4204o00000oO o00000oo = this.playbackInfo.HISPj7KHQ7;
        if (Ooooooo == -1) {
            Ooooooo = 0;
        }
        return new o0OOO0o(hISPj7KHQ7, o0ooooo, o00000oo, Ooooooo, this.clock, hISPj7KHQ7.OooO0o0());
    }

    public final boolean o00O0O() {
        o0000Oo();
        return this.playbackInfo.OooO0OO;
    }

    public final o00Ooo o00Oo0() {
        o0000Oo();
        return this.playbackInfo.OooO0o0;
    }

    public final int o00Ooo() {
        o0000Oo();
        return this.playbackInfo.BsUTWEAMAI;
    }

    public final int o00o0O() {
        o0000Oo();
        return this.playbackInfo.OooO0Oo;
    }

    public final long o00oO0O() {
        o0000Oo();
        return this.seekBackIncrementMs;
    }

    public final ExoPlaybackException o00ooo() {
        o0000Oo();
        return this.playbackInfo.R7N8DF4OVS;
    }

    public final o00Oo0 o0O0O00(o00Oo0 o00oo0, C4204o00000oO o00000oo, Pair pair) {
        int i;
        C4204o00000oO o00000oo2 = o00000oo;
        Pair pair2 = pair;
        C3607eyd3OXAZgV.OooO00o(o00000oo.OooO0oo() || pair2 != null);
        C4204o00000oO o00000oo3 = o00oo0.HISPj7KHQ7;
        o00Oo0 cWbN6pumKk = o00oo0.cWbN6pumKk(o00000oo);
        if (o00000oo.OooO0oo()) {
            OooOo00 OyIbF7L6XB = o00Oo0.OyIbF7L6XB();
            long OooOo00 = C4650Oooo0o0.OooOo00(this.maskingWindowPositionMs);
            o00Oo0 HISPj7KHQ7 = cWbN6pumKk.Wja3o2vx62(OyIbF7L6XB, OooOo00, OooOo00, OooOo00, 0, o0OoOo0.o0000OO, this.o0000OOO, ImmutableList.of()).HISPj7KHQ7(OyIbF7L6XB);
            HISPj7KHQ7.OooO0oO = HISPj7KHQ7.OooO;
            return HISPj7KHQ7;
        }
        Object obj = cWbN6pumKk.Wja3o2vx62.HISPj7KHQ7;
        int i2 = C4650Oooo0o0.HISPj7KHQ7;
        boolean z = !obj.equals(pair2.first);
        OooOo00 oooOo00 = z ? new OooOo00(pair2.first) : cWbN6pumKk.Wja3o2vx62;
        long longValue = ((Long) pair2.second).longValue();
        long OooOo002 = C4650Oooo0o0.OooOo00(OoooOoO());
        if (!o00000oo3.OooO0oo()) {
            OooOo002 -= o00000oo3.SJowARcXwM(obj, this.period).o0000Oo0;
        }
        if (z || longValue < OooOo002) {
            OooOo00 oooOo002 = oooOo00;
            C3607eyd3OXAZgV.OooO0Oo(!oooOo002.HISPj7KHQ7());
            OooOo00 oooOo003 = oooOo002;
            o00Oo0 HISPj7KHQ72 = cWbN6pumKk.Wja3o2vx62(oooOo003, longValue, longValue, longValue, 0, z ? o0OoOo0.o0000OO : cWbN6pumKk.SJowARcXwM, z ? this.o0000OOO : cWbN6pumKk.OyIbF7L6XB, z ? ImmutableList.of() : cWbN6pumKk.OooO00o).HISPj7KHQ7(oooOo003);
            HISPj7KHQ72.OooO0oO = longValue;
            return HISPj7KHQ72;
        }
        if (i == 0) {
            int Wja3o2vx62 = o00000oo2.Wja3o2vx62(cWbN6pumKk.OooO0O0.HISPj7KHQ7);
            if (Wja3o2vx62 == -1 || o00000oo2.cWbN6pumKk(Wja3o2vx62, this.period, false).o0000OOO != o00000oo2.SJowARcXwM(oooOo00.HISPj7KHQ7, this.period).o0000OOO) {
                o00000oo2.SJowARcXwM(oooOo00.HISPj7KHQ7, this.period);
                long Wja3o2vx622 = oooOo00.HISPj7KHQ7() ? this.period.Wja3o2vx62(oooOo00.Wja3o2vx62, oooOo00.eyd3OXAZgV) : this.period.o0000OOo;
                cWbN6pumKk = cWbN6pumKk.Wja3o2vx62(oooOo00, cWbN6pumKk.OooO, cWbN6pumKk.OooO, cWbN6pumKk.DxDJysLV5r, Wja3o2vx622 - cWbN6pumKk.OooO, cWbN6pumKk.SJowARcXwM, cWbN6pumKk.OyIbF7L6XB, cWbN6pumKk.OooO00o).HISPj7KHQ7(oooOo00);
                cWbN6pumKk.OooO0oO = Wja3o2vx622;
            }
        } else {
            OooOo00 oooOo004 = oooOo00;
            C3607eyd3OXAZgV.OooO0Oo(!oooOo004.HISPj7KHQ7());
            long max = Math.max(0, cWbN6pumKk.OooO0oo - (longValue - OooOo002));
            long j = cWbN6pumKk.OooO0oO;
            if (cWbN6pumKk.OooO0O0.equals(cWbN6pumKk.Wja3o2vx62)) {
                j = longValue + max;
            }
            cWbN6pumKk = cWbN6pumKk.Wja3o2vx62(oooOo004, longValue, longValue, longValue, max, cWbN6pumKk.SJowARcXwM, cWbN6pumKk.OyIbF7L6XB, cWbN6pumKk.OooO00o);
            cWbN6pumKk.OooO0oO = j;
        }
        return cWbN6pumKk;
    }

    public final C4858SJowARcXwM o0OOO0o() {
        o0000Oo();
        return ((OooO0o) this.trackSelector).OooO0o0();
    }

    public final C4697OooOOOO o0Oo0oo() {
        o0000Oo();
        return this.videoSize;
    }

    public final long o0OoOo0() {
        o0000Oo();
        if (oo0o0Oo()) {
            o00Oo0 o00oo0 = this.playbackInfo;
            OooOo00 oooOo00 = o00oo0.Wja3o2vx62;
            o00oo0.HISPj7KHQ7.SJowARcXwM(oooOo00.HISPj7KHQ7, this.period);
            return C4650Oooo0o0.OooOoOO(this.period.Wja3o2vx62(oooOo00.Wja3o2vx62, oooOo00.eyd3OXAZgV));
        }
        C4204o00000oO Oooooo = Oooooo();
        return Oooooo.OooO0oo() ? C.TIME_UNSET : C4650Oooo0o0.OooOoOO(Oooooo.OooO0o0(OooooO0(), (o0000Ooo) this.o0000OO, 0).o0000oOo);
    }

    public final long o0ooOO0() {
        o0000Oo();
        return this.seekForwardIncrementMs;
    }

    public final boolean o0ooOOo() {
        o0000Oo();
        return this.shuffleModeEnabled;
    }

    public final long o0ooOoO() {
        o0000Oo();
        return C4650Oooo0o0.OooOoOO(this.playbackInfo.OooO0oo);
    }

    public final int oo000o() {
        o0000Oo();
        return this.repeatMode;
    }

    public final boolean oo0o0Oo() {
        o0000Oo();
        return this.playbackInfo.Wja3o2vx62.HISPj7KHQ7();
    }

    public final C4186Ooooo00 ooOO() {
        o0000Oo();
        return this.mediaMetadata;
    }
}
