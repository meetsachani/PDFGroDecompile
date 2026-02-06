package oOOO0O0O.o00O00o0;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.media3.common.IllegalSeekPositionException;
import androidx.media3.common.Wja3o2vx62;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoTimeoutException;
import androidx.media3.exoplayer.HISPj7KHQ7;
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
import oOOO0O0O.o00O00.eyd3OXAZgV;
import oOOO0O0O.o00O000.C1867OooO0o0;
import oOOO0O0O.o00O000.C1881OooOoo;
import oOOO0O0O.o00O000.C1883OooOooO;
import oOOO0O0O.o00O000.C1884OooOooo;
import oOOO0O0O.o00O000.C1885Oooo;
import oOOO0O0O.o00O000.C1888Oooo0O0;
import oOOO0O0O.o00O000.C1889Oooo0OO;
import oOOO0O0O.o00O000.C1890Oooo0o;
import oOOO0O0O.o00O000.C1894OoooO;
import oOOO0O0O.o00O000.C1897OoooO0O;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O000.C1904Ooooo00;
import oOOO0O0O.o00O000.C1907OooooOO;
import oOOO0O0O.o00O000.OooO0o;
import oOOO0O0O.o00O000.OooOO0;
import oOOO0O0O.o00O000.Oooo0;
import oOOO0O0O.o00O000.SJowARcXwM;
import oOOO0O0O.o00O00O.BsUTWEAMAI;
import oOOO0O0O.o00O00O.C1910OooO0oO;
import oOOO0O0O.o00O00O.C1914OooOOo;
import oOOO0O0O.o00O00O.C1915OooOOo0;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00O.OooO0O0;
import oOOO0O0O.o00O00O.OooOo00;
import oOOO0O0O.o00O00o.C1937HISPj7KHQ7;
import oOOO0O0O.o00O00o.C1942OooO0Oo;
import oOOO0O0O.o00O00o.C1949OooOO0o;
import oOOO0O0O.o00O00o.C1953OooOOOo;
import oOOO0O0O.o00O00o.C1956SJowARcXwM;
import oOOO0O0O.o00O0OO0.C2091OooOoO0;
import oOOO0O0O.o00O0OO0.C2092OooOoOO;
import oOOO0O0O.o00O0OO0.C2119OooooOO;
import oOOO0O0O.o00O0OO0.C2120OooooOo;
import oOOO0O0O.o00O0OO0.C2126o00ooo;
import oOOO0O0O.o00O0OO0.OooOo;
import oOOO0O0O.o00O0OOo.C2135OooOO0o;
import oOOO0O0O.o00O0OOo.C2137OooOOo;
import oOOO0O0O.o00O0OOo.C2138OooOOo0;
import oOOO0O0O.o00O0OOo.OooOOO;
import oOOO0O0O.o00O0Oo.C2144HISPj7KHQ7;
import oOOO0O0O.o00O0Oo0.C2150OooO0O0;
import oOOO0O0O.o00O0Oo0.C2162R7N8DF4OVS;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oo0oOO0.C3536OooO0oO;

/* renamed from: oOOO0O0O.o00O00o0.OooOoOO  reason: case insensitive filesystem */
public final class C1974OooOoOO extends C0501eyd3OXAZgV implements OooOOOO {
    private static final String TAG = "ExoPlayerImpl";
    /* access modifiers changed from: private */
    public final C1937HISPj7KHQ7 analyticsCollector;
    private final Context applicationContext;
    private final Looper applicationLooper;
    private SJowARcXwM audioAttributes;
    private final DxDJysLV5r audioBecomingNoisyManager;
    /* access modifiers changed from: private */
    public OyIbF7L6XB audioDecoderCounters;
    private final cWbN6pumKk audioFocusManager;
    /* access modifiers changed from: private */
    public Wja3o2vx62 audioFormat;
    private AudioManager audioManager;
    private final CopyOnWriteArraySet<OooO> audioOffloadListeners;
    private int audioSessionId;
    private C1888Oooo0O0 availableCommands;
    private final C2162R7N8DF4OVS bandwidthMeter;
    private C2144HISPj7KHQ7 cameraMotionListener;
    private final oOOO0O0O.o00O00O.Wja3o2vx62 clock;
    private final OooOo componentListener;
    private final BsUTWEAMAI constructorFinished;
    /* access modifiers changed from: private */
    public eyd3OXAZgV currentCueGroup;
    private final long detachSurfaceTimeoutMs;
    private OooO0o deviceInfo;
    private boolean foregroundMode;
    private final C1973OooOoO0 frameMetadataListener;
    private boolean hasNotifiedFullWrongThreadWarning;
    private final HISPj7KHQ7 internalPlayer;
    private boolean isPriorityTaskManagerRegistered;
    private AudioTrack keepSessionIdAudioTrack;
    /* access modifiers changed from: private */
    public final C1910OooO0oO listeners;
    private int maskingPeriodIndex;
    private int maskingWindowIndex;
    private long maskingWindowPositionMs;
    private final long maxSeekToPreviousPositionMs;
    /* access modifiers changed from: private */
    public C1884OooOooo mediaMetadata;
    private final OooOo mediaSourceFactory;
    private final List<C1972OooOoO> mediaSourceHolderSnapshots;
    public final C2137OooOOo o0000OOO;
    public final C1888Oooo0O0 o0000OOo;
    private Surface ownedSurface;
    private boolean pauseAtEndOfMediaItems;
    private boolean pendingDiscontinuity;
    private int pendingDiscontinuityReason;
    private int pendingOperationAcks;
    private final C1897OoooO0O period;
    private C2000OooooO0 playbackInfo;
    private final OooO0O0 playbackInfoUpdateHandler;
    private final Oooo000 playbackInfoUpdateListener;
    private boolean playerReleased;
    private C1884OooOooo playlistMetadata;
    private OooOOO preloadConfiguration;
    private int priority;
    private C1885Oooo priorityTaskManager;
    private final o0OoOo0[] renderers;
    private int repeatMode;
    private final long seekBackIncrementMs;
    private final long seekForwardIncrementMs;
    private o00Ooo seekParameters;
    private boolean shuffleModeEnabled;
    private C2120OooooOo shuffleOrder;
    /* access modifiers changed from: private */
    public boolean skipSilenceEnabled;
    private oOOO0O0O.o00O0Oo.eyd3OXAZgV sphericalGLSurfaceView;
    /* access modifiers changed from: private */
    public C1884OooOooo staticAndDynamicMediaMetadata;
    private final C2008o00ooo streamVolumeManager;
    private final boolean suppressPlaybackOnUnsuitableOutput;
    private SurfaceHolder surfaceHolder;
    /* access modifiers changed from: private */
    public boolean surfaceHolderSurfaceIsVideoOutput;
    private C1915OooOOo0 surfaceSize;
    private TextureView textureView;
    private boolean throwsWhenUsingWrongThread;
    private final C2138OooOOo0 trackSelector;
    private final boolean useLazyPreparation;
    private int videoChangeFrameRateStrategy;
    /* access modifiers changed from: private */
    public OyIbF7L6XB videoDecoderCounters;
    /* access modifiers changed from: private */
    public Wja3o2vx62 videoFormat;
    private C3536OooO0oO videoFrameMetadataListener;
    /* access modifiers changed from: private */
    public Object videoOutput;
    private int videoScalingMode;
    /* access modifiers changed from: private */
    public C1907OooooOO videoSize;
    private float volume;
    private final oo000o wakeLockManager;
    private final o00oO0o wifiLockManager;
    private final C1890Oooo0o wrappingPlayer;

    static {
        C1883OooOooO.HISPj7KHQ7("media3.exoplayer");
    }

    /* JADX WARNING: type inference failed for: r6v0, types: [java.lang.Object, oOOO0O0O.o00O00o0.OooOoO0] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1974OooOoOO(OooOOO0 oooOOO0) {
        super(2);
        OooOOO0 oooOOO02 = oooOOO0;
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(0);
        this.constructorFinished = bsUTWEAMAI;
        try {
            OooO.BsUTWEAMAI(TAG, "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + C1919OooOo0o.BsUTWEAMAI + d9.i.e);
            Context context = oooOOO02.HISPj7KHQ7;
            Context applicationContext2 = context.getApplicationContext();
            this.applicationContext = applicationContext2;
            C5368OooO0o oooO0o = oooOOO02.SJowARcXwM;
            C1914OooOOo oooOOo = oooOOO02.Wja3o2vx62;
            C1937HISPj7KHQ7 hISPj7KHQ7 = (C1937HISPj7KHQ7) oooO0o.apply(oooOOo);
            this.analyticsCollector = hISPj7KHQ7;
            this.priority = oooOOO02.OooO00o;
            this.audioAttributes = oooOOO02.OooO0O0;
            this.videoScalingMode = oooOOO02.OooO0OO;
            this.videoChangeFrameRateStrategy = 0;
            this.skipSilenceEnabled = false;
            this.detachSurfaceTimeoutMs = oooOOO02.OooOO0O;
            OooOo oooOo = new OooOo(this);
            this.componentListener = oooOo;
            ? obj = new Object();
            this.frameMetadataListener = obj;
            Handler handler = new Handler(oooOOO02.OyIbF7L6XB);
            o0OoOo0[] HISPj7KHQ7 = ((C1963OooO0oo) oooOOO02.eyd3OXAZgV.get()).HISPj7KHQ7(handler, oooOo, oooOo, oooOo, oooOo);
            this.renderers = HISPj7KHQ7;
            C8253OooO0Oo.OooOOO0(HISPj7KHQ7.length > 0);
            C2138OooOOo0 oooOOo0 = (C2138OooOOo0) oooOOO02.BsUTWEAMAI.get();
            this.trackSelector = oooOOo0;
            this.mediaSourceFactory = (OooOo) oooOOO02.DxDJysLV5r.get();
            C2162R7N8DF4OVS r7n8df4ovs = (C2162R7N8DF4OVS) oooOOO02.cWbN6pumKk.get();
            this.bandwidthMeter = r7n8df4ovs;
            this.useLazyPreparation = oooOOO02.OooO0Oo;
            this.seekParameters = oooOOO02.OooO0o0;
            C2162R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
            this.seekBackIncrementMs = oooOOO02.OooO0o;
            this.seekForwardIncrementMs = oooOOO02.OooO0oO;
            this.maxSeekToPreviousPositionMs = oooOOO02.OooO0oo;
            this.pauseAtEndOfMediaItems = false;
            Looper looper = oooOOO02.OyIbF7L6XB;
            this.applicationLooper = looper;
            this.clock = oooOOo;
            this.wrappingPlayer = this;
            this.suppressPlaybackOnUnsuitableOutput = false;
            this.listeners = new C1910OooO0oO(looper, oooOOo, new OooOo00(this));
            CopyOnWriteArraySet<OooO> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            this.audioOffloadListeners = copyOnWriteArraySet;
            this.mediaSourceHolderSnapshots = new ArrayList();
            this.shuffleOrder = new C2119OooooOO();
            this.preloadConfiguration = OooOOO.HISPj7KHQ7;
            Handler handler2 = handler;
            BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAI;
            Object obj2 = obj;
            C2137OooOOo oooOOo2 = new C2137OooOOo(new o00Oo0[HISPj7KHQ7.length], new C2135OooOO0o[HISPj7KHQ7.length], C1904Ooooo00.HISPj7KHQ7, (OooOOO) null);
            this.o0000OOO = oooOOo2;
            this.period = new C1897OoooO0O();
            Oooo0 oooo0 = new Oooo0();
            oooo0.eyd3OXAZgV(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            oooOOo0.getClass();
            oooo0.DxDJysLV5r(29, true);
            oooo0.DxDJysLV5r(23, false);
            oooo0.DxDJysLV5r(25, false);
            oooo0.DxDJysLV5r(33, false);
            oooo0.DxDJysLV5r(26, false);
            oooo0.DxDJysLV5r(34, false);
            C1888Oooo0O0 BsUTWEAMAI = oooo0.BsUTWEAMAI();
            this.o0000OOo = BsUTWEAMAI;
            Oooo0 oooo02 = new Oooo0();
            oooo02.Wja3o2vx62(BsUTWEAMAI);
            oooo02.HISPj7KHQ7(4);
            oooo02.HISPj7KHQ7(10);
            this.availableCommands = oooo02.BsUTWEAMAI();
            this.playbackInfoUpdateHandler = oooOOo.HISPj7KHQ7(looper, (Handler.Callback) null);
            OooOo00 oooOo00 = new OooOo00(this);
            this.playbackInfoUpdateListener = oooOo00;
            this.playbackInfo = C2000OooooO0.SJowARcXwM(oooOOo2);
            ((C1942OooO0Oo) hISPj7KHQ7).Oooo0O0(this, looper);
            int i = C1919OooOo0o.HISPj7KHQ7;
            String str = oooOOO02.OooOOO;
            Context context2 = context;
            CopyOnWriteArraySet<OooO> copyOnWriteArraySet2 = copyOnWriteArraySet;
            OooOo oooOo2 = oooOo;
            Context context3 = applicationContext2;
            C1937HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
            Looper looper2 = looper;
            int i2 = i;
            Handler handler3 = handler2;
            this.internalPlayer = new HISPj7KHQ7(HISPj7KHQ7, oooOOo0, oooOOo2, (C1985Oooo0o0) oooOOO02.R7N8DF4OVS.get(), r7n8df4ovs2, this.repeatMode, this.shuffleModeEnabled, hISPj7KHQ72, this.seekParameters, oooOOO02.OooO, oooOOO02.OooOO0, this.pauseAtEndOfMediaItems, looper2, oooOOo, oooOo00, i < 31 ? new C1953OooOOOo(str) : C1970OooOo0O.HISPj7KHQ7(applicationContext2, this, oooOOO02.OooOO0o, str), this.preloadConfiguration);
            this.volume = 1.0f;
            this.repeatMode = 0;
            C1884OooOooo oooOooo = C1884OooOooo.OooOoO0;
            this.mediaMetadata = oooOooo;
            this.playlistMetadata = oooOooo;
            this.staticAndDynamicMediaMetadata = oooOooo;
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
                AudioManager audioManager2 = (AudioManager) context3.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                this.audioSessionId = audioManager2 == null ? -1 : audioManager2.generateAudioSessionId();
            }
            this.currentCueGroup = eyd3OXAZgV.Wja3o2vx62;
            this.throwsWhenUsingWrongThread = true;
            C1937HISPj7KHQ7 hISPj7KHQ73 = hISPj7KHQ72;
            Oooo0oO(hISPj7KHQ73);
            ((C2150OooO0O0) r7n8df4ovs2).eyd3OXAZgV(new Handler(looper2), hISPj7KHQ73);
            OooOo oooOo3 = oooOo2;
            copyOnWriteArraySet2.add(oooOo3);
            Context context4 = context2;
            Handler handler4 = handler3;
            DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(context4, handler4, oooOo3);
            this.audioBecomingNoisyManager = dxDJysLV5r;
            dxDJysLV5r.Wja3o2vx62();
            cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(context4, handler4, oooOo3);
            this.audioFocusManager = cwbn6pumkk;
            cwbn6pumkk.BsUTWEAMAI();
            oo000o oo000o = new oo000o(context4);
            this.wakeLockManager = oo000o;
            oo000o.HISPj7KHQ7();
            o00oO0o o00oo0o = new o00oO0o(context4);
            this.wifiLockManager = o00oo0o;
            o00oo0o.HISPj7KHQ7();
            C1867OooO0o0 oooO0o0 = new C1867OooO0o0();
            oooO0o0.cWbN6pumKk(0);
            oooO0o0.R7N8DF4OVS(0);
            this.deviceInfo = oooO0o0.BsUTWEAMAI();
            this.videoSize = C1907OooooOO.BsUTWEAMAI;
            this.surfaceSize = C1915OooOOo0.HISPj7KHQ7;
            oooOOo0.cWbN6pumKk(this.audioAttributes);
            o00o0O(1, 10, Integer.valueOf(this.audioSessionId));
            o00o0O(2, 10, Integer.valueOf(this.audioSessionId));
            o00o0O(1, 3, this.audioAttributes);
            o00o0O(2, 4, Integer.valueOf(this.videoScalingMode));
            o00o0O(2, 5, Integer.valueOf(this.videoChangeFrameRateStrategy));
            o00o0O(1, 9, Boolean.valueOf(this.skipSilenceEnabled));
            Object obj3 = obj2;
            o00o0O(2, 7, obj3);
            o00o0O(6, 8, obj3);
            o00o0O(-1, 16, Integer.valueOf(this.priority));
            bsUTWEAMAI2.BsUTWEAMAI();
        } catch (Throwable th) {
            this.constructorFinished.BsUTWEAMAI();
            throw th;
        }
    }

    public static void OooOo0(C1974OooOoOO oooOoOO, C1978OooOooo oooOooo) {
        boolean z;
        int i = oooOoOO.pendingOperationAcks - oooOooo.Wja3o2vx62;
        oooOoOO.pendingOperationAcks = i;
        boolean z2 = true;
        if (oooOooo.eyd3OXAZgV) {
            oooOoOO.pendingDiscontinuityReason = oooOooo.DxDJysLV5r;
            oooOoOO.pendingDiscontinuity = true;
        }
        if (i == 0) {
            C1898OoooOO0 ooooOO0 = oooOooo.HISPj7KHQ7.HISPj7KHQ7;
            if (!oooOoOO.playbackInfo.HISPj7KHQ7.OooO0oo() && ooooOO0.OooO0oo()) {
                oooOoOO.maskingWindowIndex = -1;
                oooOoOO.maskingWindowPositionMs = 0;
                oooOoOO.maskingPeriodIndex = 0;
            }
            if (!ooooOO0.OooO0oo()) {
                List OooOOoo = ((C2005OoooooO) ooooOO0).OooOOoo();
                C8253OooO0Oo.OooOOO0(OooOOoo.size() == oooOoOO.mediaSourceHolderSnapshots.size());
                for (int i2 = 0; i2 < OooOOoo.size(); i2++) {
                    oooOoOO.mediaSourceHolderSnapshots.get(i2).eyd3OXAZgV((C1898OoooOO0) OooOOoo.get(i2));
                }
            }
            boolean z3 = oooOoOO.pendingDiscontinuity;
            long j = C.TIME_UNSET;
            if (z3) {
                if (oooOooo.HISPj7KHQ7.Wja3o2vx62.equals(oooOoOO.playbackInfo.Wja3o2vx62) && oooOooo.HISPj7KHQ7.DxDJysLV5r == oooOoOO.playbackInfo.OooOO0) {
                    z2 = false;
                }
                if (z2) {
                    if (ooooOO0.OooO0oo() || oooOooo.HISPj7KHQ7.Wja3o2vx62.Wja3o2vx62()) {
                        j = oooOooo.HISPj7KHQ7.DxDJysLV5r;
                    } else {
                        C2000OooooO0 oooooO0 = oooOooo.HISPj7KHQ7;
                        C2091OooOoO0 oooOoO0 = oooooO0.Wja3o2vx62;
                        long j2 = oooooO0.DxDJysLV5r;
                        ooooOO0.SJowARcXwM(oooOoO0.HISPj7KHQ7, oooOoOO.period);
                        j = j2 + oooOoOO.period.BsUTWEAMAI;
                    }
                }
                z = z2;
            } else {
                z = false;
            }
            long j3 = j;
            oooOoOO.pendingDiscontinuity = false;
            oooOoOO.o0Oo0oo(oooOooo.HISPj7KHQ7, 1, z, oooOoOO.pendingDiscontinuityReason, j3, -1);
        }
    }

    public static /* synthetic */ void OooOo00(C1974OooOoOO oooOoOO, C1889Oooo0OO oooo0OO, OooOO0 oooOO0) {
        C1890Oooo0o oooo0o = oooOoOO.wrappingPlayer;
        oooo0OO.getClass();
    }

    public static long OooooOo(C2000OooooO0 oooooO0) {
        C1894OoooO ooooO = new C1894OoooO();
        C1897OoooO0O ooooO0O = new C1897OoooO0O();
        oooooO0.HISPj7KHQ7.SJowARcXwM(oooooO0.Wja3o2vx62.HISPj7KHQ7, ooooO0O);
        long j = oooooO0.eyd3OXAZgV;
        if (j != C.TIME_UNSET) {
            return ooooO0O.BsUTWEAMAI + j;
        }
        return oooooO0.HISPj7KHQ7.OooO0o0(ooooO0O.eyd3OXAZgV, ooooO, 0).OooO0OO;
    }

    public final void OooOOOO(int i, long j) {
        o0O0O00();
        if (i != -1) {
            C8253OooO0Oo.OooO0oo(i >= 0);
            C1898OoooOO0 ooooOO0 = this.playbackInfo.HISPj7KHQ7;
            if (ooooOO0.OooO0oo() || i < ooooOO0.OooO0oO()) {
                ((C1942OooO0Oo) this.analyticsCollector).Oooo000();
                this.pendingOperationAcks++;
                if (OoooooO()) {
                    OooO.R7N8DF4OVS(TAG, "seekTo ignored because an ad is playing");
                    C1978OooOooo oooOooo = new C1978OooOooo(this.playbackInfo);
                    oooOooo.Wja3o2vx62(1);
                    ((OooOo00) ((OooOo00) this.playbackInfoUpdateListener).o0000OO0.playbackInfoUpdateHandler).SJowARcXwM(new com.facebook.HISPj7KHQ7(18, ((OooOo00) this.playbackInfoUpdateListener).o0000OO0, oooOooo));
                    return;
                }
                C2000OooooO0 oooooO0 = this.playbackInfo;
                int i2 = oooooO0.BsUTWEAMAI;
                if (i2 == 3 || (i2 == 4 && !ooooOO0.OooO0oo())) {
                    oooooO0 = this.playbackInfo.R7N8DF4OVS(2);
                }
                int OoooO = OoooO();
                C2000OooooO0 Ooooooo = Ooooooo(oooooO0, ooooOO0, o0OoOo0(ooooOO0, i, j));
                this.internalPlayer.OoooO00(ooooOO0, i, C1919OooOo0o.OooOo0O(j));
                o0Oo0oo(Ooooooo, 0, true, 1, OoooOOO(Ooooooo), OoooO);
            }
        }
    }

    public final long Oooo() {
        o0O0O00();
        return OoooO00(this.playbackInfo);
    }

    public final void Oooo0o(C1949OooOO0o oooOO0o) {
        ((C1942OooO0Oo) this.analyticsCollector).OooOoO0(oooOO0o);
    }

    public final void Oooo0oO(C1889Oooo0OO oooo0OO) {
        C1910OooO0oO oooO0oO = this.listeners;
        oooo0OO.getClass();
        oooO0oO.Wja3o2vx62(oooo0OO);
    }

    public final C1884OooOooo Oooo0oo() {
        C1898OoooOO0 OoooOOo = OoooOOo();
        if (OoooOOo.OooO0oo()) {
            return this.staticAndDynamicMediaMetadata;
        }
        C1881OooOoo oooOoo = OoooOOo.OooO0o0(OoooO(), (C1894OoooO) this.o0000OO, 0).eyd3OXAZgV;
        C1884OooOooo oooOooo = this.staticAndDynamicMediaMetadata;
        oooOooo.getClass();
        androidx.media3.common.eyd3OXAZgV eyd3oxazgv = new androidx.media3.common.eyd3OXAZgV(oooOooo);
        eyd3oxazgv.OooOoO0(oooOoo.DxDJysLV5r);
        return new C1884OooOooo(eyd3oxazgv);
    }

    public final int OoooO() {
        o0O0O00();
        int OoooOoO = OoooOoO(this.playbackInfo);
        if (OoooOoO == -1) {
            return 0;
        }
        return OoooOoO;
    }

    public final int OoooO0() {
        o0O0O00();
        if (OoooooO()) {
            return this.playbackInfo.Wja3o2vx62.Wja3o2vx62;
        }
        return -1;
    }

    public final long OoooO00(C2000OooooO0 oooooO0) {
        if (!oooooO0.Wja3o2vx62.Wja3o2vx62()) {
            return C1919OooOo0o.Oooo000(OoooOOO(oooooO0));
        }
        Object obj = oooooO0.Wja3o2vx62.HISPj7KHQ7;
        C1897OoooO0O ooooO0O = this.period;
        C1898OoooOO0 ooooOO0 = oooooO0.HISPj7KHQ7;
        ooooOO0.SJowARcXwM(obj, ooooO0O);
        long j = oooooO0.eyd3OXAZgV;
        return j == C.TIME_UNSET ? C1919OooOo0o.Oooo000(ooooOO0.OooO0o0(OoooOoO(oooooO0), (C1894OoooO) this.o0000OO, 0).OooO0OO) : C1919OooOo0o.Oooo000(this.period.BsUTWEAMAI) + C1919OooOo0o.Oooo000(j);
    }

    public final int OoooO0O() {
        o0O0O00();
        if (OoooooO()) {
            return this.playbackInfo.Wja3o2vx62.eyd3OXAZgV;
        }
        return -1;
    }

    public final int OoooOO0() {
        o0O0O00();
        if (this.playbackInfo.HISPj7KHQ7.OooO0oo()) {
            return this.maskingPeriodIndex;
        }
        C2000OooooO0 oooooO0 = this.playbackInfo;
        return oooooO0.HISPj7KHQ7.Wja3o2vx62(oooooO0.Wja3o2vx62.HISPj7KHQ7);
    }

    public final long OoooOOO(C2000OooooO0 oooooO0) {
        if (oooooO0.HISPj7KHQ7.OooO0oo()) {
            return C1919OooOo0o.OooOo0O(this.maskingWindowPositionMs);
        }
        long OooO00o = oooooO0.OooO0oO ? oooooO0.OooO00o() : oooooO0.OooOO0;
        if (oooooO0.Wja3o2vx62.Wja3o2vx62()) {
            return OooO00o;
        }
        oooooO0.HISPj7KHQ7.SJowARcXwM(oooooO0.Wja3o2vx62.HISPj7KHQ7, this.period);
        return OooO00o + this.period.BsUTWEAMAI;
    }

    public final C1898OoooOO0 OoooOOo() {
        o0O0O00();
        return this.playbackInfo.HISPj7KHQ7;
    }

    public final C1904Ooooo00 OoooOo0() {
        o0O0O00();
        return this.playbackInfo.OyIbF7L6XB.DxDJysLV5r;
    }

    public final int OoooOoO(C2000OooooO0 oooooO0) {
        if (oooooO0.HISPj7KHQ7.OooO0oo()) {
            return this.maskingWindowIndex;
        }
        return oooooO0.HISPj7KHQ7.SJowARcXwM(oooooO0.Wja3o2vx62.HISPj7KHQ7, this.period).eyd3OXAZgV;
    }

    public final boolean OoooOoo() {
        o0O0O00();
        return this.playbackInfo.OooO0OO;
    }

    public final int Ooooo00() {
        o0O0O00();
        return this.playbackInfo.BsUTWEAMAI;
    }

    public final int Ooooo0o() {
        o0O0O00();
        return this.playbackInfo.OooO0o0;
    }

    public final ExoPlaybackException OooooO0() {
        o0O0O00();
        return this.playbackInfo.R7N8DF4OVS;
    }

    public final int OooooOO() {
        o0O0O00();
        return this.repeatMode;
    }

    public final float Oooooo() {
        o0O0O00();
        return this.volume;
    }

    public final long Oooooo0() {
        o0O0O00();
        return C1919OooOo0o.Oooo000(this.playbackInfo.OooO);
    }

    public final boolean OoooooO() {
        o0O0O00();
        return this.playbackInfo.Wja3o2vx62.Wja3o2vx62();
    }

    public final C2000OooooO0 Ooooooo(C2000OooooO0 oooooO0, C1898OoooOO0 ooooOO0, Pair pair) {
        int i;
        C1898OoooOO0 ooooOO02 = ooooOO0;
        Pair pair2 = pair;
        C8253OooO0Oo.OooO0oo(ooooOO0.OooO0oo() || pair2 != null);
        C1898OoooOO0 ooooOO03 = oooooO0.HISPj7KHQ7;
        long OoooO00 = OoooO00(oooooO0);
        C2000OooooO0 cWbN6pumKk = oooooO0.cWbN6pumKk(ooooOO0);
        if (ooooOO0.OooO0oo()) {
            C2091OooOoO0 OyIbF7L6XB = C2000OooooO0.OyIbF7L6XB();
            long OooOo0O = C1919OooOo0o.OooOo0O(this.maskingWindowPositionMs);
            C2000OooooO0 Wja3o2vx62 = cWbN6pumKk.eyd3OXAZgV(OyIbF7L6XB, OooOo0O, OooOo0O, OooOo0O, 0, C2126o00ooo.Wja3o2vx62, this.o0000OOO, ImmutableList.of()).Wja3o2vx62(OyIbF7L6XB);
            Wja3o2vx62.OooO0oo = Wja3o2vx62.OooOO0;
            return Wja3o2vx62;
        }
        Object obj = cWbN6pumKk.Wja3o2vx62.HISPj7KHQ7;
        int i2 = C1919OooOo0o.HISPj7KHQ7;
        boolean z = !obj.equals(pair2.first);
        C2091OooOoO0 oooOoO0 = z ? new C2091OooOoO0(pair2.first) : cWbN6pumKk.Wja3o2vx62;
        long longValue = ((Long) pair2.second).longValue();
        long OooOo0O2 = C1919OooOo0o.OooOo0O(OoooO00);
        if (!ooooOO03.OooO0oo()) {
            OooOo0O2 -= ooooOO03.SJowARcXwM(obj, this.period).BsUTWEAMAI;
        }
        if (z || longValue < OooOo0O2) {
            long j = longValue;
            C2091OooOoO0 oooOoO02 = oooOoO0;
            C8253OooO0Oo.OooOOO0(!oooOoO02.Wja3o2vx62());
            C2000OooooO0 Wja3o2vx622 = cWbN6pumKk.eyd3OXAZgV(oooOoO02, j, j, j, 0, z ? C2126o00ooo.Wja3o2vx62 : cWbN6pumKk.SJowARcXwM, z ? this.o0000OOO : cWbN6pumKk.OyIbF7L6XB, z ? ImmutableList.of() : cWbN6pumKk.OooO00o).Wja3o2vx62(oooOoO02);
            Wja3o2vx622.OooO0oo = j;
            return Wja3o2vx622;
        } else if (i == 0) {
            int Wja3o2vx623 = ooooOO02.Wja3o2vx62(cWbN6pumKk.OooO0O0.HISPj7KHQ7);
            if (Wja3o2vx623 != -1 && ooooOO02.cWbN6pumKk(Wja3o2vx623, this.period, false).eyd3OXAZgV == ooooOO02.SJowARcXwM(oooOoO0.HISPj7KHQ7, this.period).eyd3OXAZgV) {
                return cWbN6pumKk;
            }
            ooooOO02.SJowARcXwM(oooOoO0.HISPj7KHQ7, this.period);
            long Wja3o2vx624 = oooOoO0.Wja3o2vx62() ? this.period.Wja3o2vx62(oooOoO0.Wja3o2vx62, oooOoO0.eyd3OXAZgV) : this.period.DxDJysLV5r;
            C2000OooooO0 Wja3o2vx625 = cWbN6pumKk.eyd3OXAZgV(oooOoO0, cWbN6pumKk.OooOO0, cWbN6pumKk.OooOO0, cWbN6pumKk.DxDJysLV5r, Wja3o2vx624 - cWbN6pumKk.OooOO0, cWbN6pumKk.SJowARcXwM, cWbN6pumKk.OyIbF7L6XB, cWbN6pumKk.OooO00o).Wja3o2vx62(oooOoO0);
            Wja3o2vx625.OooO0oo = Wja3o2vx624;
            return Wja3o2vx625;
        } else {
            C2091OooOoO0 oooOoO03 = oooOoO0;
            C8253OooO0Oo.OooOOO0(!oooOoO03.Wja3o2vx62());
            long max = Math.max(0, cWbN6pumKk.OooO - (longValue - OooOo0O2));
            long j2 = cWbN6pumKk.OooO0oo;
            if (cWbN6pumKk.OooO0O0.equals(cWbN6pumKk.Wja3o2vx62)) {
                j2 = longValue + max;
            }
            C2000OooooO0 eyd3OXAZgV = cWbN6pumKk.eyd3OXAZgV(oooOoO03, longValue, longValue, longValue, max, cWbN6pumKk.SJowARcXwM, cWbN6pumKk.OyIbF7L6XB, cWbN6pumKk.OooO00o);
            eyd3OXAZgV.OooO0oo = j2;
            return eyd3OXAZgV;
        }
    }

    public final long o000oOoO() {
        o0O0O00();
        return C1919OooOo0o.Oooo000(OoooOOO(this.playbackInfo));
    }

    public final void o00O0O() {
        o0O0O00();
        boolean OoooOoo = OoooOoo();
        int i = 2;
        int cWbN6pumKk = this.audioFocusManager.cWbN6pumKk(2, OoooOoo);
        o0OOO0o(cWbN6pumKk, cWbN6pumKk == -1 ? 2 : 1, OoooOoo);
        C2000OooooO0 oooooO0 = this.playbackInfo;
        if (oooooO0.BsUTWEAMAI == 1) {
            C2000OooooO0 BsUTWEAMAI = oooooO0.BsUTWEAMAI((ExoPlaybackException) null);
            if (BsUTWEAMAI.HISPj7KHQ7.OooO0oo()) {
                i = 4;
            }
            C2000OooooO0 R7N8DF4OVS = BsUTWEAMAI.R7N8DF4OVS(i);
            this.pendingOperationAcks++;
            this.internalPlayer.OooOoo0();
            o0Oo0oo(R7N8DF4OVS, 1, false, 5, C.TIME_UNSET, -1);
        }
    }

    public final void o00Oo0() {
        AudioTrack audioTrack;
        OooO.BsUTWEAMAI(TAG, "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + C1919OooOo0o.BsUTWEAMAI + "] [" + C1883OooOooO.Wja3o2vx62() + d9.i.e);
        o0O0O00();
        if (C1919OooOo0o.HISPj7KHQ7 < 21 && (audioTrack = this.keepSessionIdAudioTrack) != null) {
            audioTrack.release();
            this.keepSessionIdAudioTrack = null;
        }
        this.audioBecomingNoisyManager.Wja3o2vx62();
        this.wakeLockManager.Wja3o2vx62(false);
        this.wifiLockManager.Wja3o2vx62(false);
        this.audioFocusManager.DxDJysLV5r();
        if (!this.internalPlayer.OooOooO()) {
            this.listeners.cWbN6pumKk(10, new C1956SJowARcXwM(15));
        }
        this.listeners.R7N8DF4OVS();
        ((OooOo00) this.playbackInfoUpdateHandler).OyIbF7L6XB();
        ((C2150OooO0O0) this.bandwidthMeter).OyIbF7L6XB(this.analyticsCollector);
        C2000OooooO0 oooooO0 = this.playbackInfo;
        if (oooooO0.OooO0oO) {
            this.playbackInfo = oooooO0.HISPj7KHQ7();
        }
        C2000OooooO0 R7N8DF4OVS = this.playbackInfo.R7N8DF4OVS(1);
        this.playbackInfo = R7N8DF4OVS;
        C2000OooooO0 Wja3o2vx62 = R7N8DF4OVS.Wja3o2vx62(R7N8DF4OVS.Wja3o2vx62);
        this.playbackInfo = Wja3o2vx62;
        Wja3o2vx62.OooO0oo = Wja3o2vx62.OooOO0;
        this.playbackInfo.OooO = 0;
        ((C1942OooO0Oo) this.analyticsCollector).Oooo00o();
        this.trackSelector.R7N8DF4OVS();
        o00Ooo();
        Surface surface = this.ownedSurface;
        if (surface != null) {
            surface.release();
            this.ownedSurface = null;
        }
        if (!this.isPriorityTaskManagerRegistered) {
            this.currentCueGroup = eyd3OXAZgV.Wja3o2vx62;
            this.playerReleased = true;
            return;
        }
        throw null;
    }

    public final void o00Ooo() {
        TextureView textureView2 = this.textureView;
        if (textureView2 != null) {
            if (textureView2.getSurfaceTextureListener() != this.componentListener) {
                OooO.R7N8DF4OVS(TAG, "SurfaceTextureListener already unset or replaced.");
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

    public final void o00o0O(int i, int i2, Object obj) {
        int i3 = i;
        for (o0OoOo0 o0oooo0 : this.renderers) {
            if (i3 == -1 || ((SJowARcXwM) o0oooo0).OooOOOo() == i3) {
                int OoooOoO = OoooOoO(this.playbackInfo);
                HISPj7KHQ7 hISPj7KHQ7 = this.internalPlayer;
                C2004Oooooo0 oooooo0 = new C2004Oooooo0(hISPj7KHQ7, o0oooo0, this.playbackInfo.HISPj7KHQ7, OoooOoO == -1 ? 0 : OoooOoO, this.clock, hISPj7KHQ7.OooO());
                oooooo0.OooO0o0(i2);
                oooooo0.OooO0Oo(obj);
                oooooo0.OooO0OO();
            } else {
                int i4 = i2;
                Object obj2 = obj;
            }
        }
    }

    public final void o00oO0O(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        o0ooOO0(surface);
        this.ownedSurface = surface;
    }

    public final void o00oO0o(boolean z) {
        o0O0O00();
        int cWbN6pumKk = this.audioFocusManager.cWbN6pumKk(Ooooo00(), z);
        o0OOO0o(cWbN6pumKk, cWbN6pumKk == -1 ? 2 : 1, z);
    }

    public final void o00ooo() {
        o00o0O(1, 2, Float.valueOf(this.audioFocusManager.eyd3OXAZgV() * this.volume));
    }

    public final void o0O0O00() {
        this.constructorFinished.Wja3o2vx62();
        if (Thread.currentThread() != this.applicationLooper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = this.applicationLooper.getThread().getName();
            int i = C1919OooOo0o.HISPj7KHQ7;
            Locale locale = Locale.US;
            String OooO00o = C2371HISPj7KHQ7.OooO00o("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (!this.throwsWhenUsingWrongThread) {
                OooO.cWbN6pumKk(TAG, OooO00o, this.hasNotifiedFullWrongThreadWarning ? null : new IllegalStateException());
                this.hasNotifiedFullWrongThreadWarning = true;
                return;
            }
            throw new IllegalStateException(OooO00o);
        }
    }

    public final void o0OO00O(int i, int i2, boolean z) {
        this.pendingOperationAcks++;
        C2000OooooO0 oooooO0 = this.playbackInfo;
        if (oooooO0.OooO0oO) {
            oooooO0 = oooooO0.HISPj7KHQ7();
        }
        C2000OooooO0 DxDJysLV5r = oooooO0.DxDJysLV5r(i, i2, z);
        this.internalPlayer.Ooooo0o(i, i2, z);
        o0Oo0oo(DxDJysLV5r, 0, false, 5, C.TIME_UNSET, -1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002b, code lost:
        if (r1 == false) goto L_0x002d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002d, code lost:
        r0 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0035, code lost:
        if (r5.playbackInfo.OooO0o0 == 3) goto L_0x002d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o0OOO0o(int r6, int r7, boolean r8) {
        /*
            r5 = this;
            r0 = 0
            r1 = 1
            if (r8 == 0) goto L_0x0009
            r8 = -1
            if (r6 == r8) goto L_0x0009
            r8 = r1
            goto L_0x000a
        L_0x0009:
            r8 = r0
        L_0x000a:
            if (r6 != 0) goto L_0x000e
            r0 = r1
            goto L_0x0038
        L_0x000e:
            boolean r6 = r5.suppressPlaybackOnUnsuitableOutput
            if (r6 == 0) goto L_0x0038
            r6 = 3
            if (r8 == 0) goto L_0x002f
            android.media.AudioManager r2 = r5.audioManager
            if (r2 == 0) goto L_0x002b
            int r3 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r4 = 23
            if (r3 >= r4) goto L_0x0020
            goto L_0x002b
        L_0x0020:
            android.content.Context r1 = r5.applicationContext
            r3 = 2
            android.media.AudioDeviceInfo[] r2 = r2.getDevices(r3)
            boolean r1 = oOOO0O0O.o00O00o0.C1969OooOo0.HISPj7KHQ7(r1, r2)
        L_0x002b:
            if (r1 != 0) goto L_0x002f
        L_0x002d:
            r0 = r6
            goto L_0x0038
        L_0x002f:
            if (r8 != 0) goto L_0x0038
            oOOO0O0O.o00O00o0.OooooO0 r1 = r5.playbackInfo
            int r1 = r1.OooO0o0
            if (r1 != r6) goto L_0x0038
            goto L_0x002d
        L_0x0038:
            oOOO0O0O.o00O00o0.OooooO0 r6 = r5.playbackInfo
            boolean r1 = r6.OooO0OO
            if (r1 != r8) goto L_0x0047
            int r1 = r6.OooO0o0
            if (r1 != r0) goto L_0x0047
            int r6 = r6.OooO0Oo
            if (r6 != r7) goto L_0x0047
            return
        L_0x0047:
            r5.o0OO00O(r7, r0, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00o0.C1974OooOoOO.o0OOO0o(int, int, boolean):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:85:0x0232  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0265  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x027d  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x028a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o0Oo0oo(oOOO0O0O.o00O00o0.C2000OooooO0 r42, int r43, boolean r44, int r45, long r46, int r48) {
        /*
            r41 = this;
            r0 = r41
            r1 = r42
            r2 = r45
            r8 = 3
            r12 = 1
            oOOO0O0O.o00O00o0.OooooO0 r13 = r0.playbackInfo
            r0.playbackInfo = r1
            oOOO0O0O.o00O000.OoooOO0 r14 = r13.HISPj7KHQ7
            oOOO0O0O.o00O000.OoooOO0 r15 = r1.HISPj7KHQ7
            boolean r14 = r14.equals(r15)
            r14 = r14 ^ r12
            oOOO0O0O.o00O000.OoooOO0 r15 = r13.HISPj7KHQ7
            oOOO0O0O.o00O000.OoooOO0 r3 = r1.HISPj7KHQ7
            boolean r16 = r3.OooO0oo()
            r4 = -1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r9 = 0
            if (r16 == 0) goto L_0x0035
            boolean r16 = r15.OooO0oo()
            if (r16 == 0) goto L_0x0035
            android.util.Pair r3 = new android.util.Pair
            java.lang.Boolean r15 = java.lang.Boolean.FALSE
            r3.<init>(r15, r5)
            goto L_0x00bc
        L_0x0035:
            boolean r6 = r3.OooO0oo()
            boolean r7 = r15.OooO0oo()
            if (r6 == r7) goto L_0x004c
            android.util.Pair r3 = new android.util.Pair
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            java.lang.Integer r6 = java.lang.Integer.valueOf(r8)
            r3.<init>(r5, r6)
            goto L_0x00bc
        L_0x004c:
            oOOO0O0O.o00O0OO0.OooOoO0 r6 = r13.Wja3o2vx62
            java.lang.Object r7 = r6.HISPj7KHQ7
            oOOO0O0O.o00O000.OoooO0O r8 = r0.period
            oOOO0O0O.o00O000.OoooO0O r7 = r15.SJowARcXwM(r7, r8)
            int r7 = r7.eyd3OXAZgV
            java.lang.Object r8 = r0.o0000OO
            oOOO0O0O.o00O000.OoooO r8 = (oOOO0O0O.o00O000.C1894OoooO) r8
            oOOO0O0O.o00O000.OoooO r7 = r15.OooO0o0(r7, r8, r9)
            java.lang.Object r7 = r7.HISPj7KHQ7
            oOOO0O0O.o00O0OO0.OooOoO0 r15 = r1.Wja3o2vx62
            java.lang.Object r4 = r15.HISPj7KHQ7
            oOOO0O0O.o00O000.OoooO0O r11 = r0.period
            oOOO0O0O.o00O000.OoooO0O r4 = r3.SJowARcXwM(r4, r11)
            int r4 = r4.eyd3OXAZgV
            oOOO0O0O.o00O000.OoooO r3 = r3.OooO0o0(r4, r8, r9)
            java.lang.Object r3 = r3.HISPj7KHQ7
            boolean r3 = r7.equals(r3)
            if (r3 != 0) goto L_0x009c
            if (r44 == 0) goto L_0x0080
            if (r2 != 0) goto L_0x0080
            r3 = r12
            goto L_0x0089
        L_0x0080:
            if (r44 == 0) goto L_0x0086
            if (r2 != r12) goto L_0x0086
            r3 = 2
            goto L_0x0089
        L_0x0086:
            if (r14 == 0) goto L_0x0096
            r3 = 3
        L_0x0089:
            android.util.Pair r4 = new android.util.Pair
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4.<init>(r5, r3)
            r3 = r4
            goto L_0x00bc
        L_0x0096:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x009c:
            if (r44 == 0) goto L_0x00b5
            if (r2 != 0) goto L_0x00b5
            long r3 = r6.DxDJysLV5r
            long r6 = r15.DxDJysLV5r
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 >= 0) goto L_0x00b5
            android.util.Pair r3 = new android.util.Pair
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r5 = 0
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            r3.<init>(r4, r6)
            goto L_0x00bc
        L_0x00b5:
            android.util.Pair r3 = new android.util.Pair
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r3.<init>(r4, r5)
        L_0x00bc:
            java.lang.Object r4 = r3.first
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.lang.Object r3 = r3.second
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            if (r4 == 0) goto L_0x00f7
            oOOO0O0O.o00O000.OoooOO0 r6 = r1.HISPj7KHQ7
            boolean r6 = r6.OooO0oo()
            if (r6 != 0) goto L_0x00f1
            oOOO0O0O.o00O000.OoooOO0 r6 = r1.HISPj7KHQ7
            oOOO0O0O.o00O0OO0.OooOoO0 r7 = r1.Wja3o2vx62
            java.lang.Object r7 = r7.HISPj7KHQ7
            oOOO0O0O.o00O000.OoooO0O r8 = r0.period
            oOOO0O0O.o00O000.OoooO0O r6 = r6.SJowARcXwM(r7, r8)
            int r6 = r6.eyd3OXAZgV
            oOOO0O0O.o00O000.OoooOO0 r7 = r1.HISPj7KHQ7
            java.lang.Object r8 = r0.o0000OO
            oOOO0O0O.o00O000.OoooO r8 = (oOOO0O0O.o00O000.C1894OoooO) r8
            oOOO0O0O.o00O000.OoooO r6 = r7.OooO0o0(r6, r8, r9)
            oOOO0O0O.o00O000.OooOoo r6 = r6.eyd3OXAZgV
            goto L_0x00f2
        L_0x00f1:
            r6 = 0
        L_0x00f2:
            oOOO0O0O.o00O000.OooOooo r7 = oOOO0O0O.o00O000.C1884OooOooo.OooOoO0
            r0.staticAndDynamicMediaMetadata = r7
            goto L_0x00f8
        L_0x00f7:
            r6 = 0
        L_0x00f8:
            if (r4 != 0) goto L_0x0104
            java.util.List r7 = r13.OooO00o
            java.util.List r8 = r1.OooO00o
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x0138
        L_0x0104:
            oOOO0O0O.o00O000.OooOooo r7 = r0.staticAndDynamicMediaMetadata
            r7.getClass()
            androidx.media3.common.eyd3OXAZgV r8 = new androidx.media3.common.eyd3OXAZgV
            r8.<init>(r7)
            java.util.List r7 = r1.OooO00o
            r11 = 0
        L_0x0111:
            int r15 = r7.size()
            if (r11 >= r15) goto L_0x0131
            java.lang.Object r15 = r7.get(r11)
            androidx.media3.common.Metadata r15 = (androidx.media3.common.Metadata) r15
            r5 = 0
        L_0x011e:
            int r9 = r15.cWbN6pumKk()
            if (r5 >= r9) goto L_0x012d
            androidx.media3.common.Metadata$Entry r9 = r15.R7N8DF4OVS(r5)
            r9.Oooo0o0(r8)
            int r5 = r5 + r12
            goto L_0x011e
        L_0x012d:
            int r11 = r11 + r12
            r9 = 0
            goto L_0x0111
        L_0x0131:
            oOOO0O0O.o00O000.OooOooo r5 = new oOOO0O0O.o00O000.OooOooo
            r5.<init>(r8)
            r0.staticAndDynamicMediaMetadata = r5
        L_0x0138:
            oOOO0O0O.o00O000.OooOooo r5 = r41.Oooo0oo()
            oOOO0O0O.o00O000.OooOooo r7 = r0.mediaMetadata
            boolean r7 = r5.equals(r7)
            r7 = r7 ^ r12
            r0.mediaMetadata = r5
            boolean r5 = r13.OooO0OO
            boolean r8 = r1.OooO0OO
            if (r5 == r8) goto L_0x014d
            r5 = r12
            goto L_0x014e
        L_0x014d:
            r5 = 0
        L_0x014e:
            int r8 = r13.BsUTWEAMAI
            int r9 = r1.BsUTWEAMAI
            if (r8 == r9) goto L_0x0156
            r8 = r12
            goto L_0x0157
        L_0x0156:
            r8 = 0
        L_0x0157:
            if (r8 != 0) goto L_0x015b
            if (r5 == 0) goto L_0x015e
        L_0x015b:
            r41.oo0o0Oo()
        L_0x015e:
            boolean r9 = r13.cWbN6pumKk
            boolean r10 = r1.cWbN6pumKk
            if (r9 == r10) goto L_0x0166
            r9 = r12
            goto L_0x0167
        L_0x0166:
            r9 = 0
        L_0x0167:
            if (r14 == 0) goto L_0x0176
            oOOO0O0O.o00O00O.OooO0oO r10 = r0.listeners
            oOOO0O0O.o00O00o0.OooOOOo r11 = new oOOO0O0O.o00O00o0.OooOOOo
            r14 = r43
            r15 = 0
            r11.<init>(r1, r14, r15)
            r10.BsUTWEAMAI(r15, r11)
        L_0x0176:
            if (r44 == 0) goto L_0x02ad
            oOOO0O0O.o00O000.OoooO0O r11 = new oOOO0O0O.o00O000.OoooO0O
            r11.<init>()
            oOOO0O0O.o00O000.OoooOO0 r14 = r13.HISPj7KHQ7
            boolean r14 = r14.OooO0oo()
            if (r14 != 0) goto L_0x01bb
            oOOO0O0O.o00O0OO0.OooOoO0 r14 = r13.Wja3o2vx62
            java.lang.Object r14 = r14.HISPj7KHQ7
            oOOO0O0O.o00O000.OoooOO0 r15 = r13.HISPj7KHQ7
            r15.SJowARcXwM(r14, r11)
            int r15 = r11.eyd3OXAZgV
            oOOO0O0O.o00O000.OoooOO0 r10 = r13.HISPj7KHQ7
            int r10 = r10.Wja3o2vx62(r14)
            oOOO0O0O.o00O000.OoooOO0 r12 = r13.HISPj7KHQ7
            r44 = r10
            java.lang.Object r10 = r0.o0000OO
            oOOO0O0O.o00O000.OoooO r10 = (oOOO0O0O.o00O000.C1894OoooO) r10
            r17 = r8
            r18 = r9
            r8 = 0
            oOOO0O0O.o00O000.OoooO r10 = r12.OooO0o0(r15, r10, r8)
            java.lang.Object r8 = r10.HISPj7KHQ7
            java.lang.Object r9 = r0.o0000OO
            oOOO0O0O.o00O000.OoooO r9 = (oOOO0O0O.o00O000.C1894OoooO) r9
            oOOO0O0O.o00O000.OooOoo r9 = r9.eyd3OXAZgV
            r24 = r44
            r20 = r8
            r22 = r9
            r23 = r14
            r21 = r15
            goto L_0x01c9
        L_0x01bb:
            r17 = r8
            r18 = r9
            r21 = r48
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = -1
        L_0x01c9:
            if (r2 != 0) goto L_0x01f7
            oOOO0O0O.o00O0OO0.OooOoO0 r8 = r13.Wja3o2vx62
            boolean r8 = r8.Wja3o2vx62()
            if (r8 == 0) goto L_0x01e2
            oOOO0O0O.o00O0OO0.OooOoO0 r8 = r13.Wja3o2vx62
            int r9 = r8.Wja3o2vx62
            int r8 = r8.eyd3OXAZgV
            long r8 = r11.Wja3o2vx62(r9, r8)
            long r10 = OooooOo(r13)
            goto L_0x020b
        L_0x01e2:
            oOOO0O0O.o00O0OO0.OooOoO0 r8 = r13.Wja3o2vx62
            int r8 = r8.BsUTWEAMAI
            r9 = -1
            if (r8 == r9) goto L_0x01f1
            oOOO0O0O.o00O00o0.OooooO0 r8 = r0.playbackInfo
            long r8 = OooooOo(r8)
        L_0x01ef:
            r10 = r8
            goto L_0x020b
        L_0x01f1:
            long r8 = r11.BsUTWEAMAI
            long r10 = r11.DxDJysLV5r
        L_0x01f5:
            long r8 = r8 + r10
            goto L_0x01ef
        L_0x01f7:
            oOOO0O0O.o00O0OO0.OooOoO0 r8 = r13.Wja3o2vx62
            boolean r8 = r8.Wja3o2vx62()
            if (r8 == 0) goto L_0x0206
            long r8 = r13.OooOO0
            long r10 = OooooOo(r13)
            goto L_0x020b
        L_0x0206:
            long r8 = r11.BsUTWEAMAI
            long r10 = r13.OooOO0
            goto L_0x01f5
        L_0x020b:
            oOOO0O0O.o00O000.Oooo0o0 r12 = new oOOO0O0O.o00O000.Oooo0o0
            long r25 = oOOO0O0O.o00O00O.C1919OooOo0o.Oooo000(r8)
            long r27 = oOOO0O0O.o00O00O.C1919OooOo0o.Oooo000(r10)
            oOOO0O0O.o00O0OO0.OooOoO0 r8 = r13.Wja3o2vx62
            int r9 = r8.Wja3o2vx62
            int r8 = r8.eyd3OXAZgV
            r19 = r12
            r29 = r9
            r30 = r8
            r19.<init>(r20, r21, r22, r23, r24, r25, r27, r29, r30)
            int r8 = r41.OoooO()
            oOOO0O0O.o00O00o0.OooooO0 r9 = r0.playbackInfo
            oOOO0O0O.o00O000.OoooOO0 r9 = r9.HISPj7KHQ7
            boolean r9 = r9.OooO0oo()
            if (r9 != 0) goto L_0x0265
            oOOO0O0O.o00O00o0.OooooO0 r9 = r0.playbackInfo
            oOOO0O0O.o00O0OO0.OooOoO0 r10 = r9.Wja3o2vx62
            java.lang.Object r10 = r10.HISPj7KHQ7
            oOOO0O0O.o00O000.OoooOO0 r9 = r9.HISPj7KHQ7
            oOOO0O0O.o00O000.OoooO0O r11 = r0.period
            r9.SJowARcXwM(r10, r11)
            oOOO0O0O.o00O00o0.OooooO0 r9 = r0.playbackInfo
            oOOO0O0O.o00O000.OoooOO0 r9 = r9.HISPj7KHQ7
            int r9 = r9.Wja3o2vx62(r10)
            oOOO0O0O.o00O00o0.OooooO0 r11 = r0.playbackInfo
            oOOO0O0O.o00O000.OoooOO0 r11 = r11.HISPj7KHQ7
            java.lang.Object r14 = r0.o0000OO
            oOOO0O0O.o00O000.OoooO r14 = (oOOO0O0O.o00O000.C1894OoooO) r14
            r44 = r9
            r15 = r10
            r9 = 0
            oOOO0O0O.o00O000.OoooO r11 = r11.OooO0o0(r8, r14, r9)
            java.lang.Object r9 = r11.HISPj7KHQ7
            oOOO0O0O.o00O000.OooOoo r10 = r14.eyd3OXAZgV
            r34 = r44
            r30 = r9
            r32 = r10
            r33 = r15
            goto L_0x026d
        L_0x0265:
            r30 = 0
            r32 = 0
            r33 = 0
            r34 = -1
        L_0x026d:
            long r35 = oOOO0O0O.o00O00O.C1919OooOo0o.Oooo000(r46)
            oOOO0O0O.o00O000.Oooo0o0 r9 = new oOOO0O0O.o00O000.Oooo0o0
            oOOO0O0O.o00O00o0.OooooO0 r10 = r0.playbackInfo
            oOOO0O0O.o00O0OO0.OooOoO0 r10 = r10.Wja3o2vx62
            boolean r10 = r10.Wja3o2vx62()
            if (r10 == 0) goto L_0x028a
            oOOO0O0O.o00O00o0.OooooO0 r10 = r0.playbackInfo
            long r10 = OooooOo(r10)
            long r10 = oOOO0O0O.o00O00O.C1919OooOo0o.Oooo000(r10)
            r37 = r10
            goto L_0x028c
        L_0x028a:
            r37 = r35
        L_0x028c:
            oOOO0O0O.o00O00o0.OooooO0 r10 = r0.playbackInfo
            oOOO0O0O.o00O0OO0.OooOoO0 r10 = r10.Wja3o2vx62
            int r11 = r10.Wja3o2vx62
            int r10 = r10.eyd3OXAZgV
            r29 = r9
            r31 = r8
            r39 = r11
            r40 = r10
            r29.<init>(r30, r31, r32, r33, r34, r35, r37, r39, r40)
            oOOO0O0O.o00O00O.OooO0oO r8 = r0.listeners
            com.facebook.internal.BsUTWEAMAI r10 = new com.facebook.internal.BsUTWEAMAI
            r11 = 1
            r10.<init>((int) r2, (java.lang.Object) r12, (java.lang.Object) r9, (int) r11)
            r2 = 11
            r8.BsUTWEAMAI(r2, r10)
            goto L_0x02b2
        L_0x02ad:
            r17 = r8
            r18 = r9
            r11 = r12
        L_0x02b2:
            if (r4 == 0) goto L_0x02be
            oOOO0O0O.o00O00O.OooO0oO r2 = r0.listeners
            oOOO0O0O.o00O00o0.OooOOOo r4 = new oOOO0O0O.o00O00o0.OooOOOo
            r4.<init>(r6, r3, r11)
            r2.BsUTWEAMAI(r11, r4)
        L_0x02be:
            androidx.media3.exoplayer.ExoPlaybackException r2 = r13.R7N8DF4OVS
            androidx.media3.exoplayer.ExoPlaybackException r3 = r1.R7N8DF4OVS
            r4 = 10
            if (r2 == r3) goto L_0x02e1
            oOOO0O0O.o00O00O.OooO0oO r2 = r0.listeners
            oOOO0O0O.o00O00o0.OooOOo0 r3 = new oOOO0O0O.o00O00o0.OooOOo0
            r6 = 7
            r3.<init>(r1, r6)
            r2.BsUTWEAMAI(r4, r3)
            androidx.media3.exoplayer.ExoPlaybackException r2 = r1.R7N8DF4OVS
            if (r2 == 0) goto L_0x02e1
            oOOO0O0O.o00O00O.OooO0oO r2 = r0.listeners
            oOOO0O0O.o00O00o0.OooOOo0 r3 = new oOOO0O0O.o00O00o0.OooOOo0
            r6 = 8
            r3.<init>(r1, r6)
            r2.BsUTWEAMAI(r4, r3)
        L_0x02e1:
            oOOO0O0O.o00O0OOo.OooOOo r2 = r13.OyIbF7L6XB
            oOOO0O0O.o00O0OOo.OooOOo r3 = r1.OyIbF7L6XB
            if (r2 == r3) goto L_0x02fe
            oOOO0O0O.o00O0OOo.OooOOo0 r2 = r0.trackSelector
            java.lang.Object r3 = r3.BsUTWEAMAI
            oOOO0O0O.o00O0OOo.OooOOO r3 = (oOOO0O0O.o00O0OOo.OooOOO) r3
            r2.BsUTWEAMAI(r3)
            oOOO0O0O.o00O00O.OooO0oO r2 = r0.listeners
            oOOO0O0O.o00O00o0.OooOOo0 r3 = new oOOO0O0O.o00O00o0.OooOOo0
            r6 = 9
            r3.<init>(r1, r6)
            r8 = 2
            r2.BsUTWEAMAI(r8, r3)
            goto L_0x0300
        L_0x02fe:
            r6 = 9
        L_0x0300:
            if (r7 == 0) goto L_0x0310
            oOOO0O0O.o00O000.OooOooo r2 = r0.mediaMetadata
            oOOO0O0O.o00O00O.OooO0oO r3 = r0.listeners
            com.facebook.gamingservices.Wja3o2vx62 r7 = new com.facebook.gamingservices.Wja3o2vx62
            r7.<init>(r2, r6)
            r2 = 14
            r3.BsUTWEAMAI(r2, r7)
        L_0x0310:
            if (r18 == 0) goto L_0x031f
            oOOO0O0O.o00O00O.OooO0oO r2 = r0.listeners
            oOOO0O0O.o00O00o0.OooOOo0 r3 = new oOOO0O0O.o00O00o0.OooOOo0
            r6 = 0
            r3.<init>(r1, r6)
            r7 = 3
            r2.BsUTWEAMAI(r7, r3)
            goto L_0x0320
        L_0x031f:
            r6 = 0
        L_0x0320:
            if (r17 != 0) goto L_0x0324
            if (r5 == 0) goto L_0x0330
        L_0x0324:
            oOOO0O0O.o00O00O.OooO0oO r2 = r0.listeners
            oOOO0O0O.o00O00o0.OooOOo0 r3 = new oOOO0O0O.o00O00o0.OooOOo0
            r7 = 1
            r3.<init>(r1, r7)
            r7 = -1
            r2.BsUTWEAMAI(r7, r3)
        L_0x0330:
            if (r17 == 0) goto L_0x033e
            oOOO0O0O.o00O00O.OooO0oO r2 = r0.listeners
            oOOO0O0O.o00O00o0.OooOOo0 r3 = new oOOO0O0O.o00O00o0.OooOOo0
            r7 = 2
            r3.<init>(r1, r7)
            r7 = 4
            r2.BsUTWEAMAI(r7, r3)
        L_0x033e:
            if (r5 != 0) goto L_0x0346
            int r2 = r13.OooO0Oo
            int r3 = r1.OooO0Oo
            if (r2 == r3) goto L_0x0352
        L_0x0346:
            oOOO0O0O.o00O00O.OooO0oO r2 = r0.listeners
            oOOO0O0O.o00O00o0.OooOOo0 r3 = new oOOO0O0O.o00O00o0.OooOOo0
            r5 = 3
            r3.<init>(r1, r5)
            r5 = 5
            r2.BsUTWEAMAI(r5, r3)
        L_0x0352:
            int r2 = r13.OooO0o0
            int r3 = r1.OooO0o0
            if (r2 == r3) goto L_0x0364
            oOOO0O0O.o00O00O.OooO0oO r2 = r0.listeners
            oOOO0O0O.o00O00o0.OooOOo0 r3 = new oOOO0O0O.o00O00o0.OooOOo0
            r5 = 4
            r3.<init>(r1, r5)
            r5 = 6
            r2.BsUTWEAMAI(r5, r3)
        L_0x0364:
            boolean r2 = r13.OooO0O0()
            boolean r3 = r42.OooO0O0()
            if (r2 == r3) goto L_0x037a
            oOOO0O0O.o00O00O.OooO0oO r2 = r0.listeners
            oOOO0O0O.o00O00o0.OooOOo0 r3 = new oOOO0O0O.o00O00o0.OooOOo0
            r5 = 5
            r3.<init>(r1, r5)
            r5 = 7
            r2.BsUTWEAMAI(r5, r3)
        L_0x037a:
            oOOO0O0O.o00O000.Oooo00o r2 = r13.OooO0o
            oOOO0O0O.o00O000.Oooo00o r3 = r1.OooO0o
            boolean r2 = r2.equals(r3)
            r3 = 12
            if (r2 != 0) goto L_0x0391
            oOOO0O0O.o00O00O.OooO0oO r2 = r0.listeners
            oOOO0O0O.o00O00o0.OooOOo0 r5 = new oOOO0O0O.o00O00o0.OooOOo0
            r7 = 6
            r5.<init>(r1, r7)
            r2.BsUTWEAMAI(r3, r5)
        L_0x0391:
            oOOO0O0O.o00O000.Oooo0O0 r2 = r0.availableCommands
            oOOO0O0O.o00O000.Oooo0o r5 = r0.wrappingPlayer
            int r7 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            oOOO0O0O.o00O00o0.OooOoOO r5 = (oOOO0O0O.o00O00o0.C1974OooOoOO) r5
            boolean r7 = r5.OoooooO()
            oOOO0O0O.o00O000.OoooOO0 r8 = r5.OoooOOo()
            boolean r9 = r8.OooO0oo()
            java.lang.Object r10 = r5.o0000OO
            oOOO0O0O.o00O000.OoooO r10 = (oOOO0O0O.o00O000.C1894OoooO) r10
            if (r9 != 0) goto L_0x03bb
            int r9 = r5.OoooO()
            r11 = 0
            oOOO0O0O.o00O000.OoooO r8 = r8.OooO0o0(r9, r10, r11)
            boolean r8 = r8.SJowARcXwM
            if (r8 == 0) goto L_0x03bb
            r8 = 1
            goto L_0x03bc
        L_0x03bb:
            r8 = r6
        L_0x03bc:
            oOOO0O0O.o00O000.OoooOO0 r9 = r5.OoooOOo()
            boolean r11 = r9.OooO0oo()
            if (r11 == 0) goto L_0x03c9
            r9 = -1
        L_0x03c7:
            r11 = -1
            goto L_0x03df
        L_0x03c9:
            int r11 = r5.OoooO()
            int r12 = r5.OooooOO()
            r14 = 1
            if (r12 != r14) goto L_0x03d5
            r12 = r6
        L_0x03d5:
            r5.o0O0O00()
            boolean r14 = r5.shuffleModeEnabled
            int r9 = r9.OooO0OO(r11, r12, r14)
            goto L_0x03c7
        L_0x03df:
            if (r9 == r11) goto L_0x03e3
            r9 = 1
            goto L_0x03e4
        L_0x03e3:
            r9 = r6
        L_0x03e4:
            oOOO0O0O.o00O000.OoooOO0 r11 = r5.OoooOOo()
            boolean r12 = r11.OooO0oo()
            if (r12 == 0) goto L_0x03f1
            r11 = -1
        L_0x03ef:
            r12 = -1
            goto L_0x0407
        L_0x03f1:
            int r12 = r5.OoooO()
            int r14 = r5.OooooOO()
            r15 = 1
            if (r14 != r15) goto L_0x03fd
            r14 = r6
        L_0x03fd:
            r5.o0O0O00()
            boolean r15 = r5.shuffleModeEnabled
            int r11 = r11.BsUTWEAMAI(r12, r14, r15)
            goto L_0x03ef
        L_0x0407:
            if (r11 == r12) goto L_0x040b
            r11 = 1
            goto L_0x040c
        L_0x040b:
            r11 = r6
        L_0x040c:
            oOOO0O0O.o00O000.OoooOO0 r12 = r5.OoooOOo()
            boolean r14 = r12.OooO0oo()
            if (r14 != 0) goto L_0x0428
            int r14 = r5.OoooO()
            r3 = 0
            oOOO0O0O.o00O000.OoooO r12 = r12.OooO0o0(r14, r10, r3)
            boolean r3 = r12.HISPj7KHQ7()
            if (r3 == 0) goto L_0x0428
            r3 = 1
            goto L_0x0429
        L_0x0428:
            r3 = r6
        L_0x0429:
            oOOO0O0O.o00O000.OoooOO0 r4 = r5.OoooOOo()
            boolean r12 = r4.OooO0oo()
            if (r12 != 0) goto L_0x0443
            int r12 = r5.OoooO()
            r14 = 0
            oOOO0O0O.o00O000.OoooO r4 = r4.OooO0o0(r12, r10, r14)
            boolean r4 = r4.OyIbF7L6XB
            if (r4 == 0) goto L_0x0443
            r4 = 1
            goto L_0x0444
        L_0x0443:
            r4 = r6
        L_0x0444:
            oOOO0O0O.o00O000.OoooOO0 r5 = r5.OoooOOo()
            boolean r5 = r5.OooO0oo()
            oOOO0O0O.o00O000.Oooo0 r10 = new oOOO0O0O.o00O000.Oooo0
            r10.<init>()
            oOOO0O0O.o00O000.Oooo0O0 r12 = r0.o0000OOo
            r10.Wja3o2vx62(r12)
            r12 = 1
            r14 = r7 ^ 1
            r15 = 4
            r10.DxDJysLV5r(r15, r14)
            if (r8 == 0) goto L_0x0464
            if (r7 != 0) goto L_0x0464
            r15 = r12
        L_0x0462:
            r6 = 5
            goto L_0x0466
        L_0x0464:
            r15 = r6
            goto L_0x0462
        L_0x0466:
            r10.DxDJysLV5r(r6, r15)
            if (r9 == 0) goto L_0x0470
            if (r7 != 0) goto L_0x0470
            r6 = r12
        L_0x046e:
            r15 = 6
            goto L_0x0472
        L_0x0470:
            r6 = 0
            goto L_0x046e
        L_0x0472:
            r10.DxDJysLV5r(r15, r6)
            if (r5 != 0) goto L_0x0482
            if (r9 != 0) goto L_0x047d
            if (r3 == 0) goto L_0x047d
            if (r8 == 0) goto L_0x0482
        L_0x047d:
            if (r7 != 0) goto L_0x0482
            r6 = r12
        L_0x0480:
            r9 = 7
            goto L_0x0484
        L_0x0482:
            r6 = 0
            goto L_0x0480
        L_0x0484:
            r10.DxDJysLV5r(r9, r6)
            if (r11 == 0) goto L_0x048f
            if (r7 != 0) goto L_0x048f
            r6 = r12
        L_0x048c:
            r9 = 8
            goto L_0x0491
        L_0x048f:
            r6 = 0
            goto L_0x048c
        L_0x0491:
            r10.DxDJysLV5r(r9, r6)
            if (r5 != 0) goto L_0x04a2
            if (r11 != 0) goto L_0x049c
            if (r3 == 0) goto L_0x04a2
            if (r4 == 0) goto L_0x04a2
        L_0x049c:
            if (r7 != 0) goto L_0x04a2
            r5 = r12
            r3 = 9
            goto L_0x04a5
        L_0x04a2:
            r3 = 9
            r5 = 0
        L_0x04a5:
            r10.DxDJysLV5r(r3, r5)
            r3 = 10
            r10.DxDJysLV5r(r3, r14)
            if (r8 == 0) goto L_0x04b5
            if (r7 != 0) goto L_0x04b5
            r5 = r12
            r3 = 11
            goto L_0x04b8
        L_0x04b5:
            r3 = 11
            r5 = 0
        L_0x04b8:
            r10.DxDJysLV5r(r3, r5)
            if (r8 == 0) goto L_0x04c3
            if (r7 != 0) goto L_0x04c3
            r11 = r12
            r3 = 12
            goto L_0x04c6
        L_0x04c3:
            r3 = 12
            r11 = 0
        L_0x04c6:
            r10.DxDJysLV5r(r3, r11)
            oOOO0O0O.o00O000.Oooo0O0 r3 = r10.BsUTWEAMAI()
            r0.availableCommands = r3
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x04e1
            oOOO0O0O.o00O00O.OooO0oO r2 = r0.listeners
            oOOO0O0O.o00O00o0.OooOo00 r3 = new oOOO0O0O.o00O00o0.OooOo00
            r3.<init>(r0)
            r4 = 13
            r2.BsUTWEAMAI(r4, r3)
        L_0x04e1:
            oOOO0O0O.o00O00O.OooO0oO r2 = r0.listeners
            r2.DxDJysLV5r()
            boolean r2 = r13.OooO0oO
            boolean r1 = r1.OooO0oO
            if (r2 == r1) goto L_0x0506
            java.util.concurrent.CopyOnWriteArraySet<oOOO0O0O.o00O00o0.OooO> r1 = r0.audioOffloadListeners
            java.util.Iterator r1 = r1.iterator()
        L_0x04f2:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0506
            java.lang.Object r2 = r1.next()
            oOOO0O0O.o00O00o0.OooO r2 = (oOOO0O0O.o00O00o0.OooO) r2
            oOOO0O0O.o00O00o0.OooOo r2 = (oOOO0O0O.o00O00o0.OooOo) r2
            oOOO0O0O.o00O00o0.OooOoOO r2 = r2.o0000OO0
            r2.oo0o0Oo()
            goto L_0x04f2
        L_0x0506:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00o0.C1974OooOoOO.o0Oo0oo(oOOO0O0O.o00O00o0.OooooO0, int, boolean, int, long, int):void");
    }

    public final Pair o0OoOo0(C1898OoooOO0 ooooOO0, int i, long j) {
        if (ooooOO0.OooO0oo()) {
            this.maskingWindowIndex = i;
            if (j == C.TIME_UNSET) {
                j = 0;
            }
            this.maskingWindowPositionMs = j;
            this.maskingPeriodIndex = 0;
            return null;
        }
        if (i == -1 || i >= ooooOO0.OooO0oO()) {
            i = ooooOO0.HISPj7KHQ7(this.shuffleModeEnabled);
            j = C1919OooOo0o.Oooo000(ooooOO0.OooO0o0(i, (C1894OoooO) this.o0000OO, 0).OooO0OO);
        }
        return ooooOO0.OooO00o((C1894OoooO) this.o0000OO, this.period, i, C1919OooOo0o.OooOo0O(j));
    }

    public final void o0ooOO0(Surface surface) {
        boolean z;
        Surface surface2 = surface;
        ArrayList arrayList = new ArrayList();
        for (o0OoOo0 o0oooo0 : this.renderers) {
            SJowARcXwM sJowARcXwM = (SJowARcXwM) o0oooo0;
            if (sJowARcXwM.OooOOOo() == 2) {
                int OoooOoO = OoooOoO(this.playbackInfo);
                HISPj7KHQ7 hISPj7KHQ7 = this.internalPlayer;
                C2004Oooooo0 oooooo0 = r9;
                C2004Oooooo0 oooooo02 = new C2004Oooooo0(hISPj7KHQ7, sJowARcXwM, this.playbackInfo.HISPj7KHQ7, OoooOoO == -1 ? 0 : OoooOoO, this.clock, hISPj7KHQ7.OooO());
                oooooo0.OooO0o0(1);
                oooooo0.OooO0Oo(surface2);
                oooooo0.OooO0OO();
                arrayList.add(oooooo0);
            }
        }
        Object obj = this.videoOutput;
        if (obj == null || obj == surface2) {
            z = false;
        } else {
            try {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((C2004Oooooo0) it2.next()).HISPj7KHQ7(this.detachSurfaceTimeoutMs);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z = true;
            }
            z = false;
            Object obj2 = this.videoOutput;
            Surface surface3 = this.ownedSurface;
            if (obj2 == surface3) {
                surface3.release();
                this.ownedSurface = null;
            }
        }
        this.videoOutput = surface2;
        if (z) {
            ExoPlaybackException createForUnexpected = ExoPlaybackException.createForUnexpected(new ExoTimeoutException(3), 1003);
            C2000OooooO0 oooooO0 = this.playbackInfo;
            C2000OooooO0 Wja3o2vx62 = oooooO0.Wja3o2vx62(oooooO0.Wja3o2vx62);
            Wja3o2vx62.OooO0oo = Wja3o2vx62.OooOO0;
            Wja3o2vx62.OooO = 0;
            C2000OooooO0 R7N8DF4OVS = Wja3o2vx62.R7N8DF4OVS(1);
            if (createForUnexpected != null) {
                R7N8DF4OVS = R7N8DF4OVS.BsUTWEAMAI(createForUnexpected);
            }
            this.pendingOperationAcks++;
            this.internalPlayer.o00Oo0();
            o0Oo0oo(R7N8DF4OVS, 0, false, 5, C.TIME_UNSET, -1);
        }
    }

    public final void o0ooOOo(TextureView textureView2) {
        o0O0O00();
        if (textureView2 == null) {
            o0O0O00();
            o00Ooo();
            o0ooOO0((Surface) null);
            ooOO(0, 0);
            return;
        }
        o00Ooo();
        this.textureView = textureView2;
        if (textureView2.getSurfaceTextureListener() != null) {
            OooO.R7N8DF4OVS(TAG, "Replacing existing SurfaceTextureListener.");
        }
        textureView2.setSurfaceTextureListener(this.componentListener);
        SurfaceTexture surfaceTexture = textureView2.isAvailable() ? textureView2.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            o0ooOO0((Surface) null);
            ooOO(0, 0);
            return;
        }
        o00oO0O(surfaceTexture);
        ooOO(textureView2.getWidth(), textureView2.getHeight());
    }

    public final void o0ooOoO(float f) {
        o0O0O00();
        float cWbN6pumKk = C1919OooOo0o.cWbN6pumKk(f, 0.0f, 1.0f);
        if (this.volume != cWbN6pumKk) {
            this.volume = cWbN6pumKk;
            o00ooo();
            this.listeners.cWbN6pumKk(22, new C1966OooOOo(cWbN6pumKk, 0));
        }
    }

    public final void oo000o(ImmutableList immutableList) {
        o0O0O00();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < immutableList.size(); i++) {
            arrayList.add(this.mediaSourceFactory.R7N8DF4OVS((C1881OooOoo) immutableList.get(i)));
        }
        o0O0O00();
        OoooOoO(this.playbackInfo);
        o000oOoO();
        boolean z = true;
        this.pendingOperationAcks++;
        if (!this.mediaSourceHolderSnapshots.isEmpty()) {
            int size = this.mediaSourceHolderSnapshots.size();
            for (int i2 = size - 1; i2 >= 0; i2--) {
                this.mediaSourceHolderSnapshots.remove(i2);
            }
            this.shuffleOrder = ((C2119OooooOO) this.shuffleOrder).eyd3OXAZgV(size);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            C1997OoooOoo ooooOoo = new C1997OoooOoo((C2092OooOoOO) arrayList.get(i3), this.useLazyPreparation);
            arrayList2.add(ooooOoo);
            this.mediaSourceHolderSnapshots.add(i3, new C1972OooOoO(ooooOoo.Wja3o2vx62, ooooOoo.HISPj7KHQ7));
        }
        this.shuffleOrder = ((C2119OooooOO) this.shuffleOrder).Wja3o2vx62(arrayList2.size());
        C2005OoooooO ooooooO = new C2005OoooooO(this.mediaSourceHolderSnapshots, this.shuffleOrder);
        if (ooooooO.OooO0oo() || -1 < ooooooO.OooO0oO()) {
            int HISPj7KHQ7 = ooooooO.HISPj7KHQ7(this.shuffleModeEnabled);
            C2000OooooO0 Ooooooo = Ooooooo(this.playbackInfo, ooooooO, o0OoOo0(ooooooO, HISPj7KHQ7, C.TIME_UNSET));
            int i4 = Ooooooo.BsUTWEAMAI;
            if (!(HISPj7KHQ7 == -1 || i4 == 1)) {
                i4 = (ooooooO.OooO0oo() || HISPj7KHQ7 >= ooooooO.OooO0oO()) ? 4 : 2;
            }
            C2000OooooO0 R7N8DF4OVS = Ooooooo.R7N8DF4OVS(i4);
            this.internalPlayer.OoooOoo(HISPj7KHQ7, C1919OooOo0o.OooOo0O(C.TIME_UNSET), arrayList2, this.shuffleOrder);
            if (this.playbackInfo.Wja3o2vx62.HISPj7KHQ7.equals(R7N8DF4OVS.Wja3o2vx62.HISPj7KHQ7) || this.playbackInfo.HISPj7KHQ7.OooO0oo()) {
                z = false;
            }
            o0Oo0oo(R7N8DF4OVS, 0, z, 4, OoooOOO(R7N8DF4OVS), -1);
            return;
        }
        throw new IllegalSeekPositionException(ooooooO, -1, C.TIME_UNSET);
    }

    public final void oo0o0Oo() {
        int Ooooo00 = Ooooo00();
        boolean z = true;
        if (Ooooo00 != 1) {
            if (Ooooo00 == 2 || Ooooo00 == 3) {
                o0O0O00();
                boolean z2 = this.playbackInfo.OooO0oO;
                oo000o oo000o = this.wakeLockManager;
                if (!OoooOoo() || z2) {
                    z = false;
                }
                oo000o.Wja3o2vx62(z);
                this.wifiLockManager.Wja3o2vx62(OoooOoo());
                return;
            } else if (Ooooo00 != 4) {
                throw new IllegalStateException();
            }
        }
        this.wakeLockManager.Wja3o2vx62(false);
        this.wifiLockManager.Wja3o2vx62(false);
    }

    public final void ooOO(int i, int i2) {
        if (i != this.surfaceSize.Wja3o2vx62() || i2 != this.surfaceSize.HISPj7KHQ7()) {
            this.surfaceSize = new C1915OooOOo0(i, i2);
            this.listeners.cWbN6pumKk(24, new C1968OooOOoo(i, i2, 0));
            o00o0O(2, 14, new C1915OooOOo0(i, i2));
        }
    }
}
