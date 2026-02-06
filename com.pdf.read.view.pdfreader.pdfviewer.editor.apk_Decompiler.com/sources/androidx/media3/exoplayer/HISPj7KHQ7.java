package androidx.media3.exoplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import com.google.common.collect.C4924OoooOoO;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00O000.C1887Oooo00o;
import oOOO0O0O.o00O000.C1894OoooO;
import oOOO0O0O.o00O000.C1897OoooO0O;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O00O.C1914OooOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO0O0;
import oOOO0O0O.o00O00O.Wja3o2vx62;
import oOOO0O0O.o00O00o.C1937HISPj7KHQ7;
import oOOO0O0O.o00O00o.C1953OooOOOo;
import oOOO0O0O.o00O00o0.C1961OooO0o0;
import oOOO0O0O.o00O00o0.C1962OooO0oO;
import oOOO0O0O.o00O00o0.C1975OooOoo;
import oOOO0O0O.o00O00o0.C1976OooOoo0;
import oOOO0O0O.o00O00o0.C1977OooOooO;
import oOOO0O0O.o00O00o0.C1978OooOooo;
import oOOO0O0O.o00O00o0.C1981Oooo00o;
import oOOO0O0O.o00O00o0.C1982Oooo0O0;
import oOOO0O0O.o00O00o0.C1983Oooo0OO;
import oOOO0O0O.o00O00o0.C1985Oooo0o0;
import oOOO0O0O.o00O00o0.C1989OoooO0;
import oOOO0O0O.o00O00o0.C1990OoooO00;
import oOOO0O0O.o00O00o0.C1991OoooO0O;
import oOOO0O0O.o00O00o0.C1998Ooooo00;
import oOOO0O0O.o00O00o0.C1999Ooooo0o;
import oOOO0O0O.o00O00o0.C2000OooooO0;
import oOOO0O0O.o00O00o0.C2001OooooOO;
import oOOO0O0O.o00O00o0.C2004Oooooo0;
import oOOO0O0O.o00O00o0.C2005OoooooO;
import oOOO0O0O.o00O00o0.OooO0OO;
import oOOO0O0O.o00O00o0.OooO0o;
import oOOO0O0O.o00O00o0.OooOO0;
import oOOO0O0O.o00O00o0.OooOOO;
import oOOO0O0O.o00O00o0.OooOo00;
import oOOO0O0O.o00O00o0.Oooo000;
import oOOO0O0O.o00O00o0.SJowARcXwM;
import oOOO0O0O.o00O00o0.o00O0O;
import oOOO0O0O.o00O00o0.o00Oo0;
import oOOO0O0O.o00O00o0.o00Ooo;
import oOOO0O0O.o00O00o0.o0OoOo0;
import oOOO0O0O.o00O0OO0.C2088OooOo0O;
import oOOO0O0O.o00O0OO0.C2089OooOo0o;
import oOOO0O0O.o00O0OO0.C2091OooOoO0;
import oOOO0O0O.o00O0OO0.C2117Ooooo0o;
import oOOO0O0O.o00O0OO0.C2118OooooO0;
import oOOO0O0O.o00O0OO0.C2120OooooOo;
import oOOO0O0O.o00O0OOo.C2135OooOO0o;
import oOOO0O0O.o00O0OOo.C2136OooOOOo;
import oOOO0O0O.o00O0OOo.C2137OooOOo;
import oOOO0O0O.o00O0OOo.C2138OooOOo0;
import oOOO0O0O.o00O0OOo.OooO;
import oOOO0O0O.o00O0Oo0.C2150OooO0O0;
import oOOO0O0O.o00O0Oo0.C2162R7N8DF4OVS;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class HISPj7KHQ7 implements Handler.Callback, C2088OooOo0O, C2136OooOOOo, C1998Ooooo00, OooO0o, C2001OooooOO {
    private static final long BUFFERING_MAXIMUM_INTERVAL_MS = C1919OooOo0o.Oooo000(10000);
    private static final int MSG_ADD_MEDIA_SOURCES = 18;
    private static final int MSG_ATTEMPT_RENDERER_ERROR_RECOVERY = 25;
    private static final int MSG_DO_SOME_WORK = 2;
    private static final int MSG_MOVE_MEDIA_SOURCES = 19;
    private static final int MSG_PERIOD_PREPARED = 8;
    private static final int MSG_PLAYBACK_PARAMETERS_CHANGED_INTERNAL = 16;
    private static final int MSG_PLAYLIST_UPDATE_REQUESTED = 22;
    private static final int MSG_PREPARE = 29;
    private static final int MSG_RELEASE = 7;
    private static final int MSG_REMOVE_MEDIA_SOURCES = 20;
    private static final int MSG_RENDERER_CAPABILITIES_CHANGED = 26;
    private static final int MSG_SEEK_TO = 3;
    private static final int MSG_SEND_MESSAGE = 14;
    private static final int MSG_SEND_MESSAGE_TO_TARGET_THREAD = 15;
    private static final int MSG_SET_FOREGROUND_MODE = 13;
    private static final int MSG_SET_MEDIA_SOURCES = 17;
    private static final int MSG_SET_PAUSE_AT_END_OF_WINDOW = 23;
    private static final int MSG_SET_PLAYBACK_PARAMETERS = 4;
    private static final int MSG_SET_PLAY_WHEN_READY = 1;
    private static final int MSG_SET_PRELOAD_CONFIGURATION = 28;
    private static final int MSG_SET_REPEAT_MODE = 11;
    private static final int MSG_SET_SEEK_PARAMETERS = 5;
    private static final int MSG_SET_SHUFFLE_ENABLED = 12;
    private static final int MSG_SET_SHUFFLE_ORDER = 21;
    private static final int MSG_SOURCE_CONTINUE_LOADING_REQUESTED = 9;
    private static final int MSG_STOP = 6;
    private static final int MSG_TRACK_SELECTION_INVALIDATED = 10;
    private static final int MSG_UPDATE_MEDIA_SOURCES_WITH_MEDIA_ITEMS = 27;
    private static final long PLAYBACK_BUFFER_EMPTY_THRESHOLD_US = 500000;
    private static final long PLAYBACK_STUCK_AFTER_MS = 4000;
    private static final long READY_MAXIMUM_INTERVAL_MS = 1000;
    private static final String TAG = "ExoPlayerImplInternal";
    private final long backBufferDurationUs;
    private final C2162R7N8DF4OVS bandwidthMeter;
    private final Wja3o2vx62 clock;
    private boolean deliverPendingMessageAtStartPositionRequired;
    /* access modifiers changed from: private */
    public final boolean dynamicSchedulingEnabled = false;
    private final C2137OooOOo emptyTrackSelectorResult;
    private int enabledRendererCount;
    private boolean foregroundMode;
    /* access modifiers changed from: private */
    public final OooO0O0 handler;
    private final HandlerThread internalPlaybackThread;
    private boolean isRebuffering;
    private C1898OoooOO0 lastPreloadPoolInvalidationTimeline;
    private long lastRebufferRealtimeMs;
    private final C1982Oooo0O0 livePlaybackSpeedControl;
    private final C1985Oooo0o0 loadControl;
    private final C1962OooO0oO mediaClock;
    private final C1999Ooooo0o mediaSourceList;
    private int nextPendingMessageIndexHint;
    /* access modifiers changed from: private */
    public boolean offloadSchedulingEnabled;
    private boolean pauseAtEndOfWindow;
    private C1981Oooo00o pendingInitialSeekPosition;
    private final ArrayList<C1977OooOooO> pendingMessages;
    private boolean pendingPauseAtEndOfPeriod;
    private ExoPlaybackException pendingRecoverableRendererError;
    private final C1897OoooO0O period;
    private C2000OooooO0 playbackInfo;
    private C1978OooOooo playbackInfoUpdate;
    private final Oooo000 playbackInfoUpdateListener;
    private final Looper playbackLooper;
    private long playbackMaybeBecameStuckAtMs;
    private final C1953OooOOOo playerId;
    private OooOOO preloadConfiguration;
    private final C1991OoooO0O queue;
    private final long releaseTimeoutMs;
    private boolean released;
    private final o00O0O[] rendererCapabilities;
    private long rendererPositionElapsedRealtimeUs;
    private long rendererPositionUs;
    private final o0OoOo0[] renderers;
    private final Set<o0OoOo0> renderersToReset;
    private int repeatMode;
    /* access modifiers changed from: private */
    public boolean requestForRendererSleep;
    private final boolean retainBackBufferFromKeyframe;
    private o00Ooo seekParameters;
    private long setForegroundModeTimeoutMs;
    private boolean shouldContinueLoading;
    private boolean shuffleModeEnabled;
    private final C2138OooOOo0 trackSelector;
    private final C1894OoooO window;

    public HISPj7KHQ7(o0OoOo0[] o0oooo0Arr, C2138OooOOo0 oooOOo0, C2137OooOOo oooOOo, C1985Oooo0o0 oooo0o0, C2162R7N8DF4OVS r7n8df4ovs, int i, boolean z, C1937HISPj7KHQ7 hISPj7KHQ7, o00Ooo o00ooo, OooO0OO oooO0OO, long j, boolean z2, Looper looper, C1914OooOOo oooOOo2, OooOo00 oooOo00, C1953OooOOOo oooOOOo, OooOOO oooOOO) {
        o0OoOo0[] o0oooo0Arr2 = o0oooo0Arr;
        C2138OooOOo0 oooOOo02 = oooOOo0;
        C1985Oooo0o0 oooo0o02 = oooo0o0;
        C2162R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
        C1937HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        long j2 = j;
        C1914OooOOo oooOOo3 = oooOOo2;
        C1953OooOOOo oooOOOo2 = oooOOOo;
        OooOOO oooOOO2 = oooOOO;
        this.playbackInfoUpdateListener = oooOo00;
        this.renderers = o0oooo0Arr2;
        this.trackSelector = oooOOo02;
        this.emptyTrackSelectorResult = oooOOo;
        this.loadControl = oooo0o02;
        this.bandwidthMeter = r7n8df4ovs2;
        this.repeatMode = i;
        this.shuffleModeEnabled = z;
        this.seekParameters = o00ooo;
        this.livePlaybackSpeedControl = oooO0OO;
        this.releaseTimeoutMs = j2;
        this.setForegroundModeTimeoutMs = j2;
        this.pauseAtEndOfWindow = z2;
        this.clock = oooOOo3;
        this.playerId = oooOOOo2;
        this.preloadConfiguration = oooOOO2;
        this.playbackMaybeBecameStuckAtMs = C.TIME_UNSET;
        this.lastRebufferRealtimeMs = C.TIME_UNSET;
        C1961OooO0o0 oooO0o0 = (C1961OooO0o0) oooo0o02;
        this.backBufferDurationUs = oooO0o0.DxDJysLV5r();
        this.retainBackBufferFromKeyframe = oooO0o0.OyIbF7L6XB();
        this.lastPreloadPoolInvalidationTimeline = C1898OoooOO0.HISPj7KHQ7;
        C2000OooooO0 SJowARcXwM = C2000OooooO0.SJowARcXwM(oooOOo);
        this.playbackInfo = SJowARcXwM;
        this.playbackInfoUpdate = new C1978OooOooo(SJowARcXwM);
        this.rendererCapabilities = new o00O0O[o0oooo0Arr2.length];
        OooO oooO = (OooO) oooOOo02;
        oooO.getClass();
        for (int i2 = 0; i2 < o0oooo0Arr2.length; i2++) {
            ((SJowARcXwM) o0oooo0Arr2[i2]).OooOOo(i2, oooOOOo2, oooOOo3);
            o00O0O[] o00o0oArr = this.rendererCapabilities;
            SJowARcXwM sJowARcXwM = (SJowARcXwM) o0oooo0Arr2[i2];
            sJowARcXwM.getClass();
            o00o0oArr[i2] = sJowARcXwM;
            ((SJowARcXwM) this.rendererCapabilities[i2]).Oooo0OO(oooO);
        }
        this.mediaClock = new C1962OooO0oO(this, oooOOo3);
        this.pendingMessages = new ArrayList<>();
        this.renderersToReset = C4924OoooOoO.OooOOO0();
        this.window = new C1894OoooO();
        this.period = new C1897OoooO0O();
        oooOOo02.Wja3o2vx62(this, r7n8df4ovs2);
        this.deliverPendingMessageAtStartPositionRequired = true;
        oOOO0O0O.o00O00O.OooOo00 HISPj7KHQ7 = oooOOo3.HISPj7KHQ7(looper, (Handler.Callback) null);
        this.queue = new C1991OoooO0O(hISPj7KHQ72, HISPj7KHQ7, new com.facebook.gamingservices.Wja3o2vx62(this, 13), oooOOO2);
        this.mediaSourceList = new C1999Ooooo0o(this, hISPj7KHQ72, HISPj7KHQ7, oooOOOo2);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.internalPlaybackThread = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.playbackLooper = looper2;
        this.handler = oooOOo3.HISPj7KHQ7(looper2, this);
    }

    public static C1990OoooO00 HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, C1989OoooO0 ooooO0, long j) {
        return new C1990OoooO00(hISPj7KHQ7.rendererCapabilities, j, hISPj7KHQ7.trackSelector, ((C1961OooO0o0) hISPj7KHQ7.loadControl).eyd3OXAZgV(), hISPj7KHQ7.mediaSourceList, ooooO0, hISPj7KHQ7.emptyTrackSelectorResult);
    }

    public static void OooO00o(C2004Oooooo0 oooooo0) {
        if (!oooooo0.OooO00o()) {
            try {
                oooooo0.cWbN6pumKk().handleMessage(oooooo0.OyIbF7L6XB(), oooooo0.BsUTWEAMAI());
            } finally {
                oooooo0.OooO0O0(true);
            }
        }
    }

    public static boolean OooOOo(o0OoOo0 o0oooo0) {
        return ((SJowARcXwM) o0oooo0).OooOOO0() != 0;
    }

    public static void Oooo0OO(C1898OoooOO0 ooooOO0, C1977OooOooO oooOooO, C1894OoooO ooooO, C1897OoooO0O ooooO0O) {
        int i = ooooOO0.OooO0o0(ooooOO0.SJowARcXwM(oooOooO.o0000OOo, ooooO0O).eyd3OXAZgV, ooooO, 0).OooO0o;
        Object obj = ooooOO0.cWbN6pumKk(i, ooooO0O, true).Wja3o2vx62;
        long j = ooooO0O.DxDJysLV5r;
        long j2 = j != C.TIME_UNSET ? j - 1 : Long.MAX_VALUE;
        oooOooO.o0000OO = i;
        oooOooO.o0000OOO = j2;
        oooOooO.o0000OOo = obj;
    }

    public static boolean Oooo0o0(C1977OooOooO oooOooO, C1898OoooOO0 ooooOO0, C1898OoooOO0 ooooOO02, int i, boolean z, C1894OoooO ooooO, C1897OoooO0O ooooO0O) {
        C1977OooOooO oooOooO2 = oooOooO;
        C1898OoooOO0 ooooOO03 = ooooOO0;
        C1898OoooOO0 ooooOO04 = ooooOO02;
        C1894OoooO ooooO2 = ooooO;
        C1897OoooO0O ooooO0O2 = ooooO0O;
        Object obj = oooOooO2.o0000OOo;
        C2004Oooooo0 oooooo0 = oooOooO2.o0000OO0;
        if (obj == null) {
            Pair Oooo0oO = Oooo0oO(ooooOO0, new C1981Oooo00o(oooooo0.SJowARcXwM(), oooooo0.DxDJysLV5r(), oooooo0.R7N8DF4OVS() == Long.MIN_VALUE ? C.TIME_UNSET : C1919OooOo0o.OooOo0O(oooooo0.R7N8DF4OVS())), false, i, z, ooooO, ooooO0O);
            if (Oooo0oO == null) {
                return false;
            }
            int Wja3o2vx62 = ooooOO03.Wja3o2vx62(Oooo0oO.first);
            long longValue = ((Long) Oooo0oO.second).longValue();
            Object obj2 = Oooo0oO.first;
            oooOooO2.o0000OO = Wja3o2vx62;
            oooOooO2.o0000OOO = longValue;
            oooOooO2.o0000OOo = obj2;
            if (oooooo0.R7N8DF4OVS() == Long.MIN_VALUE) {
                Oooo0OO(ooooOO03, oooOooO2, ooooO2, ooooO0O2);
            }
            return true;
        }
        int Wja3o2vx622 = ooooOO03.Wja3o2vx62(obj);
        if (Wja3o2vx622 == -1) {
            return false;
        }
        if (oooooo0.R7N8DF4OVS() == Long.MIN_VALUE) {
            Oooo0OO(ooooOO03, oooOooO2, ooooO2, ooooO0O2);
            return true;
        }
        oooOooO2.o0000OO = Wja3o2vx622;
        ooooOO04.SJowARcXwM(oooOooO2.o0000OOo, ooooO0O2);
        if (ooooO0O2.R7N8DF4OVS && ooooOO04.OooO0o0(ooooO0O2.eyd3OXAZgV, ooooO2, 0).OooO0o0 == ooooOO04.Wja3o2vx62(oooOooO2.o0000OOo)) {
            Pair OooO00o = ooooOO0.OooO00o(ooooO, ooooO0O, ooooOO03.SJowARcXwM(oooOooO2.o0000OOo, ooooO0O2).eyd3OXAZgV, oooOooO2.o0000OOO + ooooO0O2.BsUTWEAMAI);
            int Wja3o2vx623 = ooooOO03.Wja3o2vx62(OooO00o.first);
            long longValue2 = ((Long) OooO00o.second).longValue();
            Object obj3 = OooO00o.first;
            oooOooO2.o0000OO = Wja3o2vx623;
            oooOooO2.o0000OOO = longValue2;
            oooOooO2.o0000OOo = obj3;
        }
        return true;
    }

    public static Pair Oooo0oO(C1898OoooOO0 ooooOO0, C1981Oooo00o oooo00o, boolean z, int i, boolean z2, C1894OoooO ooooO, C1897OoooO0O ooooO0O) {
        int Oooo0oo;
        C1898OoooOO0 ooooOO02 = ooooOO0;
        C1981Oooo00o oooo00o2 = oooo00o;
        C1897OoooO0O ooooO0O2 = ooooO0O;
        C1898OoooOO0 ooooOO03 = oooo00o2.HISPj7KHQ7;
        if (ooooOO0.OooO0oo()) {
            return null;
        }
        C1898OoooOO0 ooooOO04 = ooooOO03.OooO0oo() ? ooooOO02 : ooooOO03;
        try {
            Pair OooO00o = ooooOO04.OooO00o(ooooO, ooooO0O, oooo00o2.Wja3o2vx62, oooo00o2.eyd3OXAZgV);
            if (ooooOO0.equals(ooooOO04)) {
                return OooO00o;
            }
            if (ooooOO0.Wja3o2vx62(OooO00o.first) == -1) {
                C1894OoooO ooooO2 = ooooO;
                if (z && (Oooo0oo = Oooo0oo(ooooO, ooooO0O, i, z2, OooO00o.first, ooooOO04, ooooOO0)) != -1) {
                    return ooooOO0.OooO00o(ooooO, ooooO0O, Oooo0oo, C.TIME_UNSET);
                }
                return null;
            } else if (!ooooOO04.SJowARcXwM(OooO00o.first, ooooO0O2).R7N8DF4OVS || ooooOO04.OooO0o0(ooooO0O2.eyd3OXAZgV, ooooO, 0).OooO0o0 != ooooOO04.Wja3o2vx62(OooO00o.first)) {
                return OooO00o;
            } else {
                return ooooOO0.OooO00o(ooooO, ooooO0O, ooooOO0.SJowARcXwM(OooO00o.first, ooooO0O2).eyd3OXAZgV, oooo00o2.eyd3OXAZgV);
            }
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    public static int Oooo0oo(C1894OoooO ooooO, C1897OoooO0O ooooO0O, int i, boolean z, Object obj, C1898OoooOO0 ooooOO0, C1898OoooOO0 ooooOO02) {
        C1894OoooO ooooO2 = ooooO;
        C1897OoooO0O ooooO0O2 = ooooO0O;
        Object obj2 = obj;
        C1898OoooOO0 ooooOO03 = ooooOO0;
        C1898OoooOO0 ooooOO04 = ooooOO02;
        Object obj3 = ooooOO03.OooO0o0(ooooOO03.SJowARcXwM(obj2, ooooO0O2).eyd3OXAZgV, ooooO, 0).HISPj7KHQ7;
        for (int i2 = 0; i2 < ooooOO02.OooO0oO(); i2++) {
            if (ooooOO04.OooO0o0(i2, ooooO, 0).HISPj7KHQ7.equals(obj3)) {
                return i2;
            }
        }
        int Wja3o2vx62 = ooooOO03.Wja3o2vx62(obj2);
        int OyIbF7L6XB = ooooOO0.OyIbF7L6XB();
        int i3 = Wja3o2vx62;
        int i4 = -1;
        for (int i5 = 0; i5 < OyIbF7L6XB && i4 == -1; i5++) {
            i3 = ooooOO0.DxDJysLV5r(i3, ooooO0O, ooooO, i, z);
            if (i3 == -1) {
                break;
            }
            i4 = ooooOO04.Wja3o2vx62(ooooOO03.OooO0Oo(i3));
        }
        if (i4 == -1) {
            return -1;
        }
        return ooooOO04.cWbN6pumKk(i4, ooooO0O2, false).eyd3OXAZgV;
    }

    public final void DxDJysLV5r(C2118OooooO0 oooooO0) {
        ((oOOO0O0O.o00O00O.OooOo00) this.handler).R7N8DF4OVS(9, (C2089OooOo0o) oooooO0).Wja3o2vx62();
    }

    public final Looper OooO() {
        return this.playbackLooper;
    }

    public final void OooO0O0(o0OoOo0 o0oooo0) {
        if (OooOOo(o0oooo0)) {
            this.mediaClock.HISPj7KHQ7(o0oooo0);
            SJowARcXwM sJowARcXwM = (SJowARcXwM) o0oooo0;
            if (sJowARcXwM.OooOOO0() == 2) {
                sJowARcXwM.Oooo0oo();
            }
            sJowARcXwM.OooO0o0();
            this.enabledRendererCount--;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:286:0x051d, code lost:
        if (((oOOO0O0O.o00O00o0.C1961OooO0o0) r2).OooO0O0(new oOOO0O0O.o00O00o0.C1983Oooo0OO(r5, r22, r1, r10.isRebuffering, r26)) != false) goto L_0x0486;
     */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0244  */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x02ca  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x02f9  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x0356  */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x0369  */
    /* JADX WARNING: Removed duplicated region for block: B:331:0x05d5  */
    /* JADX WARNING: Removed duplicated region for block: B:332:0x05dd  */
    /* JADX WARNING: Removed duplicated region for block: B:341:0x0616  */
    /* JADX WARNING: Removed duplicated region for block: B:342:0x0618  */
    /* JADX WARNING: Removed duplicated region for block: B:352:0x062c  */
    /* JADX WARNING: Removed duplicated region for block: B:394:0x02c5 A[EDGE_INSN: B:394:0x02c5->B:146:0x02c5 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0OO() {
        /*
            r47 = this;
            r10 = r47
            oOOO0O0O.o00O00O.Wja3o2vx62 r0 = r10.clock
            oOOO0O0O.o00O00O.OooOOo r0 = (oOOO0O0O.o00O00O.C1914OooOOo) r0
            r0.getClass()
            long r11 = android.os.SystemClock.uptimeMillis()
            oOOO0O0O.o00O00O.OooO0O0 r0 = r10.handler
            oOOO0O0O.o00O00O.OooOo00 r0 = (oOOO0O0O.o00O00O.OooOo00) r0
            r13 = 2
            r0.OooO00o(r13)
            oOOO0O0O.o00O00o0.OooooO0 r0 = r10.playbackInfo
            oOOO0O0O.o00O000.OoooOO0 r0 = r0.HISPj7KHQ7
            boolean r0 = r0.OooO0oo()
            r14 = 0
            if (r0 != 0) goto L_0x0028
            oOOO0O0O.o00O00o0.Ooooo0o r0 = r10.mediaSourceList
            boolean r0 = r0.OooO00o()
            if (r0 != 0) goto L_0x0030
        L_0x0028:
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r15 = 3
            goto L_0x0381
        L_0x0030:
            oOOO0O0O.o00O00o0.OoooO0O r0 = r10.queue
            long r1 = r10.rendererPositionUs
            r0.OooOO0o(r1)
            oOOO0O0O.o00O00o0.OoooO0O r0 = r10.queue
            boolean r0 = r0.OooOOo()
            if (r0 == 0) goto L_0x0066
            oOOO0O0O.o00O00o0.OoooO0O r0 = r10.queue
            long r1 = r10.rendererPositionUs
            oOOO0O0O.o00O00o0.OooooO0 r3 = r10.playbackInfo
            oOOO0O0O.o00O00o0.OoooO0 r0 = r0.OooO0Oo(r1, r3)
            if (r0 == 0) goto L_0x0066
            oOOO0O0O.o00O00o0.OoooO0O r1 = r10.queue
            oOOO0O0O.o00O00o0.OoooO00 r1 = r1.BsUTWEAMAI(r0)
            oOOO0O0O.o00O0OO0.OooOo0o r2 = r1.HISPj7KHQ7
            long r3 = r0.Wja3o2vx62
            r2.Wja3o2vx62(r10, r3)
            oOOO0O0O.o00O00o0.OoooO0O r0 = r10.queue
            oOOO0O0O.o00O00o0.OoooO00 r0 = r0.OooO0o0()
            if (r0 != r1) goto L_0x0063
            r10.Oooo0O0(r3)
        L_0x0063:
            r10.OooOO0o(r14)
        L_0x0066:
            boolean r0 = r10.shouldContinueLoading
            if (r0 == 0) goto L_0x0074
            boolean r0 = r47.OooOOo0()
            r10.shouldContinueLoading = r0
            r47.o00ooo()
            goto L_0x0077
        L_0x0074:
            r47.OooOo00()
        L_0x0077:
            oOOO0O0O.o00O00o0.OoooO0O r0 = r10.queue
            oOOO0O0O.o00O00o0.OoooO00 r0 = r0.OooO0o()
            if (r0 != 0) goto L_0x0086
        L_0x007f:
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L_0x021d
        L_0x0086:
            oOOO0O0O.o00O00o0.OoooO00 r1 = r0.cWbN6pumKk()
            if (r1 == 0) goto L_0x0090
            boolean r1 = r10.pendingPauseAtEndOfPeriod
            if (r1 == 0) goto L_0x0097
        L_0x0090:
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L_0x01ce
        L_0x0097:
            oOOO0O0O.o00O00o0.OoooO0O r1 = r10.queue
            oOOO0O0O.o00O00o0.OoooO00 r1 = r1.OooO0o()
            boolean r2 = r1.DxDJysLV5r
            if (r2 != 0) goto L_0x00a2
            goto L_0x007f
        L_0x00a2:
            r2 = r14
        L_0x00a3:
            oOOO0O0O.o00O00o0.o0OoOo0[] r3 = r10.renderers
            int r4 = r3.length
            if (r2 >= r4) goto L_0x00e3
            r3 = r3[r2]
            oOOO0O0O.o00O0OO0.Ooooo0o[] r4 = r1.eyd3OXAZgV
            r4 = r4[r2]
            oOOO0O0O.o00O00o0.SJowARcXwM r3 = (oOOO0O0O.o00O00o0.SJowARcXwM) r3
            oOOO0O0O.o00O0OO0.Ooooo0o r5 = r3.OooOOO()
            if (r5 != r4) goto L_0x007f
            if (r4 == 0) goto L_0x00e0
            boolean r4 = r3.OooOOo0()
            if (r4 != 0) goto L_0x00e0
            oOOO0O0O.o00O00o0.OoooO00 r4 = r1.cWbN6pumKk()
            oOOO0O0O.o00O00o0.OoooO0 r5 = r1.R7N8DF4OVS
            boolean r5 = r5.R7N8DF4OVS
            if (r5 == 0) goto L_0x007f
            boolean r5 = r4.DxDJysLV5r
            if (r5 == 0) goto L_0x007f
            boolean r5 = r3 instanceof oOOO0O0O.o00O0OOO.SJowARcXwM
            if (r5 != 0) goto L_0x00e0
            boolean r5 = r3 instanceof oOOO0O0O.o00O0O0.eyd3OXAZgV
            if (r5 != 0) goto L_0x00e0
            long r5 = r3.OooOO0o()
            long r3 = r4.OyIbF7L6XB()
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 < 0) goto L_0x007f
        L_0x00e0:
            int r2 = r2 + 1
            goto L_0x00a3
        L_0x00e3:
            oOOO0O0O.o00O00o0.OoooO00 r1 = r0.cWbN6pumKk()
            boolean r1 = r1.DxDJysLV5r
            if (r1 != 0) goto L_0x00fa
            long r1 = r10.rendererPositionUs
            oOOO0O0O.o00O00o0.OoooO00 r3 = r0.cWbN6pumKk()
            long r3 = r3.OyIbF7L6XB()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L_0x00fa
            goto L_0x007f
        L_0x00fa:
            oOOO0O0O.o00O0OOo.OooOOo r5 = r0.OooO0O0()
            oOOO0O0O.o00O00o0.OoooO0O r1 = r10.queue
            oOOO0O0O.o00O00o0.OoooO00 r6 = r1.eyd3OXAZgV()
            oOOO0O0O.o00O0OOo.OooOOo r4 = r6.OooO0O0()
            oOOO0O0O.o00O00o0.OooooO0 r1 = r10.playbackInfo
            oOOO0O0O.o00O000.OoooOO0 r3 = r1.HISPj7KHQ7
            oOOO0O0O.o00O00o0.OoooO0 r1 = r6.R7N8DF4OVS
            oOOO0O0O.o00O0OO0.OooOoO0 r2 = r1.HISPj7KHQ7
            oOOO0O0O.o00O00o0.OoooO0 r0 = r0.R7N8DF4OVS
            oOOO0O0O.o00O0OO0.OooOoO0 r1 = r0.HISPj7KHQ7
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r18 = 0
            r0 = r47
            r19 = r1
            r1 = r3
            r8 = r4
            r4 = r19
            r7 = r5
            r9 = r6
            r5 = r16
            r15 = r7
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r18
            r0.o00oO0O(r1, r2, r3, r4, r5, r7)
            boolean r0 = r9.DxDJysLV5r
            if (r0 == 0) goto L_0x0177
            oOOO0O0O.o00O0OO0.OooOo0o r0 = r9.HISPj7KHQ7
            long r0 = r0.readDiscontinuity()
            int r0 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r0 == 0) goto L_0x0177
            long r0 = r9.OyIbF7L6XB()
            oOOO0O0O.o00O00o0.o0OoOo0[] r2 = r10.renderers
            int r3 = r2.length
            r4 = 0
        L_0x0148:
            if (r4 >= r3) goto L_0x0163
            r5 = r2[r4]
            oOOO0O0O.o00O00o0.SJowARcXwM r5 = (oOOO0O0O.o00O00o0.SJowARcXwM) r5
            oOOO0O0O.o00O0OO0.Ooooo0o r6 = r5.OooOOO()
            if (r6 == 0) goto L_0x0160
            r5.Oooo0O0()
            boolean r6 = r5 instanceof oOOO0O0O.o00O0OOO.SJowARcXwM
            if (r6 == 0) goto L_0x0160
            oOOO0O0O.o00O0OOO.SJowARcXwM r5 = (oOOO0O0O.o00O0OOO.SJowARcXwM) r5
            r5.o000oOoO(r0)
        L_0x0160:
            int r4 = r4 + 1
            goto L_0x0148
        L_0x0163:
            boolean r0 = r9.OooO0Oo()
            if (r0 != 0) goto L_0x021d
            oOOO0O0O.o00O00o0.OoooO0O r0 = r10.queue
            r0.OooOOO(r9)
            r0 = 0
            r10.OooOO0o(r0)
            r47.OooOo00()
            goto L_0x021d
        L_0x0177:
            r0 = 0
        L_0x0178:
            oOOO0O0O.o00O00o0.o0OoOo0[] r1 = r10.renderers
            int r1 = r1.length
            if (r0 >= r1) goto L_0x021d
            boolean r1 = r15.Wja3o2vx62(r0)
            boolean r2 = r8.Wja3o2vx62(r0)
            if (r1 == 0) goto L_0x01cb
            oOOO0O0O.o00O00o0.o0OoOo0[] r1 = r10.renderers
            r1 = r1[r0]
            oOOO0O0O.o00O00o0.SJowARcXwM r1 = (oOOO0O0O.o00O00o0.SJowARcXwM) r1
            boolean r1 = r1.OooOOoo()
            if (r1 != 0) goto L_0x01cb
            oOOO0O0O.o00O00o0.o00O0O[] r1 = r10.rendererCapabilities
            r1 = r1[r0]
            oOOO0O0O.o00O00o0.SJowARcXwM r1 = (oOOO0O0O.o00O00o0.SJowARcXwM) r1
            int r1 = r1.OooOOOo()
            r3 = -2
            if (r1 != r3) goto L_0x01a2
            r1 = 1
            goto L_0x01a3
        L_0x01a2:
            r1 = 0
        L_0x01a3:
            oOOO0O0O.o00O00o0.o00Oo0[] r3 = r15.Wja3o2vx62
            r3 = r3[r0]
            oOOO0O0O.o00O00o0.o00Oo0[] r4 = r8.Wja3o2vx62
            r4 = r4[r0]
            if (r2 == 0) goto L_0x01b5
            boolean r2 = r4.equals(r3)
            if (r2 == 0) goto L_0x01b5
            if (r1 == 0) goto L_0x01cb
        L_0x01b5:
            oOOO0O0O.o00O00o0.o0OoOo0[] r1 = r10.renderers
            r1 = r1[r0]
            long r2 = r9.OyIbF7L6XB()
            oOOO0O0O.o00O00o0.SJowARcXwM r1 = (oOOO0O0O.o00O00o0.SJowARcXwM) r1
            r1.Oooo0O0()
            boolean r4 = r1 instanceof oOOO0O0O.o00O0OOO.SJowARcXwM
            if (r4 == 0) goto L_0x01cb
            oOOO0O0O.o00O0OOO.SJowARcXwM r1 = (oOOO0O0O.o00O0OOO.SJowARcXwM) r1
            r1.o000oOoO(r2)
        L_0x01cb:
            int r0 = r0 + 1
            goto L_0x0178
        L_0x01ce:
            oOOO0O0O.o00O00o0.OoooO0 r1 = r0.R7N8DF4OVS
            boolean r1 = r1.OyIbF7L6XB
            if (r1 != 0) goto L_0x01d8
            boolean r1 = r10.pendingPauseAtEndOfPeriod
            if (r1 == 0) goto L_0x021d
        L_0x01d8:
            r1 = 0
        L_0x01d9:
            oOOO0O0O.o00O00o0.o0OoOo0[] r2 = r10.renderers
            int r3 = r2.length
            if (r1 >= r3) goto L_0x021d
            r2 = r2[r1]
            oOOO0O0O.o00O0OO0.Ooooo0o[] r3 = r0.eyd3OXAZgV
            r3 = r3[r1]
            if (r3 == 0) goto L_0x021a
            oOOO0O0O.o00O00o0.SJowARcXwM r2 = (oOOO0O0O.o00O00o0.SJowARcXwM) r2
            oOOO0O0O.o00O0OO0.Ooooo0o r4 = r2.OooOOO()
            if (r4 != r3) goto L_0x021a
            boolean r3 = r2.OooOOo0()
            if (r3 == 0) goto L_0x021a
            oOOO0O0O.o00O00o0.OoooO0 r3 = r0.R7N8DF4OVS
            long r3 = r3.BsUTWEAMAI
            int r5 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r5 == 0) goto L_0x020d
            r5 = -9223372036854775808
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x020d
            long r3 = r0.SJowARcXwM()
            oOOO0O0O.o00O00o0.OoooO0 r5 = r0.R7N8DF4OVS
            long r5 = r5.BsUTWEAMAI
            long r7 = r3 + r5
            goto L_0x020e
        L_0x020d:
            r7 = r13
        L_0x020e:
            r2.Oooo0O0()
            boolean r3 = r2 instanceof oOOO0O0O.o00O0OOO.SJowARcXwM
            if (r3 == 0) goto L_0x021a
            oOOO0O0O.o00O0OOO.SJowARcXwM r2 = (oOOO0O0O.o00O0OOO.SJowARcXwM) r2
            r2.o000oOoO(r7)
        L_0x021a:
            int r1 = r1 + 1
            goto L_0x01d9
        L_0x021d:
            oOOO0O0O.o00O00o0.OoooO0O r0 = r10.queue
            oOOO0O0O.o00O00o0.OoooO00 r0 = r0.OooO0o()
            if (r0 == 0) goto L_0x02cd
            oOOO0O0O.o00O00o0.OoooO0O r1 = r10.queue
            oOOO0O0O.o00O00o0.OoooO00 r1 = r1.OooO0o0()
            if (r1 == r0) goto L_0x02cd
            boolean r0 = r0.cWbN6pumKk
            if (r0 == 0) goto L_0x0233
            goto L_0x02cd
        L_0x0233:
            oOOO0O0O.o00O00o0.OoooO0O r0 = r10.queue
            oOOO0O0O.o00O00o0.OoooO00 r0 = r0.OooO0o()
            oOOO0O0O.o00O0OOo.OooOOo r1 = r0.OooO0O0()
            r2 = 0
            r3 = 0
        L_0x023f:
            oOOO0O0O.o00O00o0.o0OoOo0[] r4 = r10.renderers
            int r5 = r4.length
            if (r2 >= r5) goto L_0x02c5
            r4 = r4[r2]
            boolean r5 = OooOOo(r4)
            if (r5 != 0) goto L_0x024e
            goto L_0x02c1
        L_0x024e:
            oOOO0O0O.o00O00o0.SJowARcXwM r4 = (oOOO0O0O.o00O00o0.SJowARcXwM) r4
            oOOO0O0O.o00O0OO0.Ooooo0o r5 = r4.OooOOO()
            oOOO0O0O.o00O0OO0.Ooooo0o[] r6 = r0.eyd3OXAZgV
            r7 = r6[r2]
            if (r5 == r7) goto L_0x025c
            r5 = 1
            goto L_0x025d
        L_0x025c:
            r5 = 0
        L_0x025d:
            boolean r7 = r1.Wja3o2vx62(r2)
            if (r7 == 0) goto L_0x0266
            if (r5 != 0) goto L_0x0266
            goto L_0x02c1
        L_0x0266:
            boolean r5 = r4.OooOOoo()
            if (r5 != 0) goto L_0x02b6
            oOOO0O0O.o00O0OOo.OooOO0o[] r5 = r1.eyd3OXAZgV
            r5 = r5[r2]
            if (r5 == 0) goto L_0x0277
            int r7 = r5.length()
            goto L_0x0278
        L_0x0277:
            r7 = 0
        L_0x0278:
            androidx.media3.common.Wja3o2vx62[] r8 = new androidx.media3.common.Wja3o2vx62[r7]
            r9 = 0
        L_0x027b:
            if (r9 >= r7) goto L_0x0286
            androidx.media3.common.Wja3o2vx62 r15 = r5.getFormat(r9)
            r8[r9] = r15
            int r9 = r9 + 1
            goto L_0x027b
        L_0x0286:
            r22 = r6[r2]
            long r23 = r0.OyIbF7L6XB()
            long r25 = r0.SJowARcXwM()
            oOOO0O0O.o00O00o0.OoooO0 r5 = r0.R7N8DF4OVS
            oOOO0O0O.o00O0OO0.OooOoO0 r5 = r5.HISPj7KHQ7
            r20 = r4
            r21 = r8
            r27 = r5
            r20.Oooo00O(r21, r22, r23, r25, r27)
            boolean r4 = r10.offloadSchedulingEnabled
            if (r4 == 0) goto L_0x02c1
            if (r4 != 0) goto L_0x02a4
            goto L_0x02c1
        L_0x02a4:
            r4 = 0
            r10.offloadSchedulingEnabled = r4
            oOOO0O0O.o00O00o0.OooooO0 r4 = r10.playbackInfo
            boolean r4 = r4.OooO0oO
            if (r4 == 0) goto L_0x02c1
            oOOO0O0O.o00O00O.OooO0O0 r4 = r10.handler
            oOOO0O0O.o00O00O.OooOo00 r4 = (oOOO0O0O.o00O00O.OooOo00) r4
            r5 = 2
            r4.OooO0O0(r5)
            goto L_0x02c1
        L_0x02b6:
            boolean r5 = r4.isEnded()
            if (r5 == 0) goto L_0x02c0
            r10.OooO0O0(r4)
            goto L_0x02c1
        L_0x02c0:
            r3 = 1
        L_0x02c1:
            int r2 = r2 + 1
            goto L_0x023f
        L_0x02c5:
            r2 = 1
            r0 = r3 ^ 1
            if (r0 == 0) goto L_0x02cd
            r47.OooO0Oo()
        L_0x02cd:
            r0 = 0
        L_0x02ce:
            boolean r1 = r47.o0OoOo0()
            if (r1 != 0) goto L_0x02d7
        L_0x02d4:
            r15 = 3
            goto L_0x037c
        L_0x02d7:
            boolean r1 = r10.pendingPauseAtEndOfPeriod
            if (r1 == 0) goto L_0x02dc
            goto L_0x02d4
        L_0x02dc:
            oOOO0O0O.o00O00o0.OoooO0O r1 = r10.queue
            oOOO0O0O.o00O00o0.OoooO00 r1 = r1.OooO0o0()
            if (r1 != 0) goto L_0x02e5
            goto L_0x02d4
        L_0x02e5:
            oOOO0O0O.o00O00o0.OoooO00 r1 = r1.cWbN6pumKk()
            if (r1 == 0) goto L_0x02d4
            long r2 = r10.rendererPositionUs
            long r4 = r1.OyIbF7L6XB()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto L_0x02d4
            boolean r1 = r1.cWbN6pumKk
            if (r1 == 0) goto L_0x02d4
            if (r0 == 0) goto L_0x02fe
            r47.OooOo0()
        L_0x02fe:
            oOOO0O0O.o00O00o0.OoooO0O r0 = r10.queue
            oOOO0O0O.o00O00o0.OoooO00 r0 = r0.Wja3o2vx62()
            r0.getClass()
            oOOO0O0O.o00O00o0.OooooO0 r1 = r10.playbackInfo
            oOOO0O0O.o00O0OO0.OooOoO0 r1 = r1.Wja3o2vx62
            java.lang.Object r1 = r1.HISPj7KHQ7
            oOOO0O0O.o00O00o0.OoooO0 r2 = r0.R7N8DF4OVS
            oOOO0O0O.o00O0OO0.OooOoO0 r2 = r2.HISPj7KHQ7
            java.lang.Object r2 = r2.HISPj7KHQ7
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0332
            oOOO0O0O.o00O00o0.OooooO0 r1 = r10.playbackInfo
            oOOO0O0O.o00O0OO0.OooOoO0 r1 = r1.Wja3o2vx62
            int r2 = r1.Wja3o2vx62
            r3 = -1
            if (r2 != r3) goto L_0x0332
            oOOO0O0O.o00O00o0.OoooO0 r2 = r0.R7N8DF4OVS
            oOOO0O0O.o00O0OO0.OooOoO0 r2 = r2.HISPj7KHQ7
            int r4 = r2.Wja3o2vx62
            if (r4 != r3) goto L_0x0332
            int r1 = r1.BsUTWEAMAI
            int r2 = r2.BsUTWEAMAI
            if (r1 == r2) goto L_0x0332
            r1 = 1
            goto L_0x0333
        L_0x0332:
            r1 = 0
        L_0x0333:
            oOOO0O0O.o00O00o0.OoooO0 r0 = r0.R7N8DF4OVS
            oOOO0O0O.o00O0OO0.OooOoO0 r2 = r0.HISPj7KHQ7
            r3 = 1
            r8 = r1 ^ 1
            long r6 = r0.Wja3o2vx62
            long r4 = r0.eyd3OXAZgV
            r9 = 0
            r0 = r47
            r1 = r2
            r2 = r6
            r15 = 3
            oOOO0O0O.o00O00o0.OooooO0 r0 = r0.OooOOOo(r1, r2, r4, r6, r8, r9)
            r10.playbackInfo = r0
            r47.Oooo0()
            r47.o00oO0o()
            oOOO0O0O.o00O00o0.OooooO0 r0 = r10.playbackInfo
            int r0 = r0.BsUTWEAMAI
            if (r0 != r15) goto L_0x0359
            r47.o00O0O()
        L_0x0359:
            oOOO0O0O.o00O00o0.OoooO0O r0 = r10.queue
            oOOO0O0O.o00O00o0.OoooO00 r0 = r0.OooO0o0()
            oOOO0O0O.o00O0OOo.OooOOo r0 = r0.OooO0O0()
            r1 = 0
        L_0x0364:
            oOOO0O0O.o00O00o0.o0OoOo0[] r2 = r10.renderers
            int r2 = r2.length
            if (r1 >= r2) goto L_0x0379
            boolean r2 = r0.Wja3o2vx62(r1)
            if (r2 == 0) goto L_0x0376
            oOOO0O0O.o00O00o0.o0OoOo0[] r2 = r10.renderers
            r2 = r2[r1]
            r2.eyd3OXAZgV()
        L_0x0376:
            int r1 = r1 + 1
            goto L_0x0364
        L_0x0379:
            r0 = 1
            goto L_0x02ce
        L_0x037c:
            oOOO0O0O.o00O00o0.OooOOO r0 = r10.preloadConfiguration
            r0.getClass()
        L_0x0381:
            oOOO0O0O.o00O00o0.OooooO0 r0 = r10.playbackInfo
            int r0 = r0.BsUTWEAMAI
            r1 = 1
            if (r0 == r1) goto L_0x06aa
            r2 = 4
            if (r0 != r2) goto L_0x038d
            goto L_0x06aa
        L_0x038d:
            oOOO0O0O.o00O00o0.OoooO0O r0 = r10.queue
            oOOO0O0O.o00O00o0.OoooO00 r0 = r0.OooO0o0()
            if (r0 != 0) goto L_0x0399
            r10.Oooo(r11)
            return
        L_0x0399:
            java.lang.String r3 = "doSomeWork"
            android.os.Trace.beginSection(r3)
            r47.o00oO0o()
            boolean r3 = r0.DxDJysLV5r
            if (r3 == 0) goto L_0x042a
            oOOO0O0O.o00O00O.Wja3o2vx62 r3 = r10.clock
            oOOO0O0O.o00O00O.OooOOo r3 = (oOOO0O0O.o00O00O.C1914OooOOo) r3
            r3.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r3 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOo0O(r3)
            r10.rendererPositionElapsedRealtimeUs = r3
            oOOO0O0O.o00O0OO0.OooOo0o r3 = r0.HISPj7KHQ7
            oOOO0O0O.o00O00o0.OooooO0 r4 = r10.playbackInfo
            long r4 = r4.OooOO0
            long r6 = r10.backBufferDurationUs
            long r4 = r4 - r6
            boolean r6 = r10.retainBackBufferFromKeyframe
            r3.discardBuffer(r4, r6)
            r3 = r1
            r4 = r3
            r5 = 0
        L_0x03c7:
            oOOO0O0O.o00O00o0.o0OoOo0[] r6 = r10.renderers
            int r7 = r6.length
            if (r5 >= r7) goto L_0x0428
            r6 = r6[r5]
            boolean r7 = OooOOo(r6)
            if (r7 != 0) goto L_0x03d5
            goto L_0x0423
        L_0x03d5:
            long r7 = r10.rendererPositionUs
            long r1 = r10.rendererPositionElapsedRealtimeUs
            r6.render(r7, r1)
            if (r3 == 0) goto L_0x03e6
            boolean r1 = r6.isEnded()
            if (r1 == 0) goto L_0x03e6
            r1 = 1
            goto L_0x03e7
        L_0x03e6:
            r1 = 0
        L_0x03e7:
            oOOO0O0O.o00O0OO0.Ooooo0o[] r2 = r0.eyd3OXAZgV
            r2 = r2[r5]
            r3 = r6
            oOOO0O0O.o00O00o0.SJowARcXwM r3 = (oOOO0O0O.o00O00o0.SJowARcXwM) r3
            oOOO0O0O.o00O0OO0.Ooooo0o r7 = r3.OooOOO()
            if (r2 == r7) goto L_0x03f6
            r2 = 1
            goto L_0x03f7
        L_0x03f6:
            r2 = 0
        L_0x03f7:
            if (r2 != 0) goto L_0x0401
            boolean r7 = r3.OooOOo0()
            if (r7 == 0) goto L_0x0401
            r7 = 1
            goto L_0x0402
        L_0x0401:
            r7 = 0
        L_0x0402:
            if (r2 != 0) goto L_0x0415
            if (r7 != 0) goto L_0x0415
            boolean r2 = r6.isReady()
            if (r2 != 0) goto L_0x0415
            boolean r2 = r6.isEnded()
            if (r2 == 0) goto L_0x0413
            goto L_0x0415
        L_0x0413:
            r2 = 0
            goto L_0x0416
        L_0x0415:
            r2 = 1
        L_0x0416:
            if (r4 == 0) goto L_0x041c
            if (r2 == 0) goto L_0x041c
            r4 = 1
            goto L_0x041d
        L_0x041c:
            r4 = 0
        L_0x041d:
            if (r2 != 0) goto L_0x0422
            r3.OooOo0()
        L_0x0422:
            r3 = r1
        L_0x0423:
            int r5 = r5 + 1
            r1 = 1
            r2 = 4
            goto L_0x03c7
        L_0x0428:
            r2 = r3
            goto L_0x0431
        L_0x042a:
            oOOO0O0O.o00O0OO0.OooOo0o r1 = r0.HISPj7KHQ7
            r1.maybeThrowPrepareError()
            r2 = 1
            r4 = 1
        L_0x0431:
            oOOO0O0O.o00O00o0.OoooO0 r1 = r0.R7N8DF4OVS
            long r5 = r1.BsUTWEAMAI
            if (r2 == 0) goto L_0x0449
            boolean r1 = r0.DxDJysLV5r
            if (r1 == 0) goto L_0x0449
            int r1 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r1 == 0) goto L_0x0447
            oOOO0O0O.o00O00o0.OooooO0 r1 = r10.playbackInfo
            long r1 = r1.OooOO0
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 > 0) goto L_0x0449
        L_0x0447:
            r1 = 1
            goto L_0x044a
        L_0x0449:
            r1 = 0
        L_0x044a:
            if (r1 == 0) goto L_0x045b
            boolean r2 = r10.pendingPauseAtEndOfPeriod
            if (r2 == 0) goto L_0x045b
            r2 = 0
            r10.pendingPauseAtEndOfPeriod = r2
            oOOO0O0O.o00O00o0.OooooO0 r3 = r10.playbackInfo
            int r3 = r3.OooO0o0
            r5 = 5
            r10.OooooO0(r3, r5, r2, r2)
        L_0x045b:
            if (r1 == 0) goto L_0x046c
            oOOO0O0O.o00O00o0.OoooO0 r1 = r0.R7N8DF4OVS
            boolean r1 = r1.OyIbF7L6XB
            if (r1 == 0) goto L_0x046c
            r1 = 4
            r10.Ooooooo(r1)
            r47.o00o0O()
            goto L_0x058a
        L_0x046c:
            oOOO0O0O.o00O00o0.OooooO0 r1 = r10.playbackInfo
            int r2 = r1.BsUTWEAMAI
            r3 = 2
            if (r2 != r3) goto L_0x053c
            int r2 = r10.enabledRendererCount
            if (r2 != 0) goto L_0x047d
            boolean r1 = r47.OooOOoo()
            goto L_0x0521
        L_0x047d:
            if (r4 != 0) goto L_0x0482
        L_0x047f:
            r1 = 0
            goto L_0x0521
        L_0x0482:
            boolean r1 = r1.cWbN6pumKk
            if (r1 != 0) goto L_0x0489
        L_0x0486:
            r1 = 1
            goto L_0x0521
        L_0x0489:
            oOOO0O0O.o00O00o0.OoooO0O r1 = r10.queue
            oOOO0O0O.o00O00o0.OoooO00 r1 = r1.OooO0o0()
            oOOO0O0O.o00O00o0.OooooO0 r2 = r10.playbackInfo
            oOOO0O0O.o00O000.OoooOO0 r2 = r2.HISPj7KHQ7
            oOOO0O0O.o00O00o0.OoooO0 r3 = r1.R7N8DF4OVS
            oOOO0O0O.o00O0OO0.OooOoO0 r3 = r3.HISPj7KHQ7
            boolean r2 = r10.ooOO(r2, r3)
            if (r2 == 0) goto L_0x04a8
            oOOO0O0O.o00O00o0.Oooo0O0 r2 = r10.livePlaybackSpeedControl
            oOOO0O0O.o00O00o0.OooO0OO r2 = (oOOO0O0O.o00O00o0.OooO0OO) r2
            long r7 = r2.Wja3o2vx62()
            r26 = r7
            goto L_0x04aa
        L_0x04a8:
            r26 = r13
        L_0x04aa:
            oOOO0O0O.o00O00o0.OoooO0O r2 = r10.queue
            oOOO0O0O.o00O00o0.OoooO00 r2 = r2.SJowARcXwM()
            boolean r3 = r2.OooO0Oo()
            if (r3 == 0) goto L_0x04be
            oOOO0O0O.o00O00o0.OoooO0 r3 = r2.R7N8DF4OVS
            boolean r3 = r3.OyIbF7L6XB
            if (r3 == 0) goto L_0x04be
            r3 = 1
            goto L_0x04bf
        L_0x04be:
            r3 = 0
        L_0x04bf:
            oOOO0O0O.o00O00o0.OoooO0 r5 = r2.R7N8DF4OVS
            oOOO0O0O.o00O0OO0.OooOoO0 r5 = r5.HISPj7KHQ7
            boolean r5 = r5.Wja3o2vx62()
            if (r5 == 0) goto L_0x04cf
            boolean r2 = r2.DxDJysLV5r
            if (r2 != 0) goto L_0x04cf
            r2 = 1
            goto L_0x04d0
        L_0x04cf:
            r2 = 0
        L_0x04d0:
            if (r3 != 0) goto L_0x0486
            if (r2 != 0) goto L_0x0486
            oOOO0O0O.o00O00o0.Oooo0o0 r2 = r10.loadControl
            oOOO0O0O.o00O00o0.Oooo0OO r3 = new oOOO0O0O.o00O00o0.Oooo0OO
            oOOO0O0O.o00O00o.OooOOOo r5 = r10.playerId
            oOOO0O0O.o00O00o0.OooooO0 r6 = r10.playbackInfo
            oOOO0O0O.o00O000.OoooOO0 r7 = r6.HISPj7KHQ7
            oOOO0O0O.o00O00o0.OoooO0 r1 = r1.R7N8DF4OVS
            oOOO0O0O.o00O0OO0.OooOoO0 r1 = r1.HISPj7KHQ7
            long r6 = r6.OooO0oo
            oOOO0O0O.o00O00o0.OoooO0O r1 = r10.queue
            oOOO0O0O.o00O00o0.OoooO00 r1 = r1.SJowARcXwM()
            if (r1 != 0) goto L_0x04ef
            r22 = 0
            goto L_0x04fe
        L_0x04ef:
            long r13 = r10.rendererPositionUs
            long r13 = r1.OooOO0(r13)
            long r6 = r6 - r13
            r13 = 0
            long r6 = java.lang.Math.max(r13, r6)
            r22 = r6
        L_0x04fe:
            oOOO0O0O.o00O00o0.OooO0oO r1 = r10.mediaClock
            oOOO0O0O.o00O000.Oooo00o r1 = r1.getPlaybackParameters()
            float r1 = r1.HISPj7KHQ7
            oOOO0O0O.o00O00o0.OooooO0 r6 = r10.playbackInfo
            boolean r6 = r6.OooO0OO
            boolean r6 = r10.isRebuffering
            r20 = r3
            r21 = r5
            r24 = r1
            r25 = r6
            r20.<init>(r21, r22, r24, r25, r26)
            oOOO0O0O.o00O00o0.OooO0o0 r2 = (oOOO0O0O.o00O00o0.C1961OooO0o0) r2
            boolean r1 = r2.OooO0O0(r3)
            if (r1 == 0) goto L_0x047f
            goto L_0x0486
        L_0x0521:
            if (r1 == 0) goto L_0x053c
            r10.Ooooooo(r15)
            r1 = 0
            r10.pendingRecoverableRendererError = r1
            boolean r1 = r47.o0OoOo0()
            if (r1 == 0) goto L_0x058a
            r1 = 0
            r10.o0ooOO0(r1, r1)
            oOOO0O0O.o00O00o0.OooO0oO r1 = r10.mediaClock
            r1.BsUTWEAMAI()
            r47.o00O0O()
            goto L_0x058a
        L_0x053c:
            oOOO0O0O.o00O00o0.OooooO0 r1 = r10.playbackInfo
            int r1 = r1.BsUTWEAMAI
            if (r1 != r15) goto L_0x058a
            int r1 = r10.enabledRendererCount
            if (r1 != 0) goto L_0x054d
            boolean r1 = r47.OooOOoo()
            if (r1 == 0) goto L_0x054f
            goto L_0x058a
        L_0x054d:
            if (r4 != 0) goto L_0x058a
        L_0x054f:
            boolean r1 = r47.o0OoOo0()
            r2 = 0
            r10.o0ooOO0(r1, r2)
            r1 = 2
            r10.Ooooooo(r1)
            boolean r1 = r10.isRebuffering
            if (r1 == 0) goto L_0x0587
            oOOO0O0O.o00O00o0.OoooO0O r1 = r10.queue
            oOOO0O0O.o00O00o0.OoooO00 r1 = r1.OooO0o0()
        L_0x0565:
            if (r1 == 0) goto L_0x0580
            oOOO0O0O.o00O0OOo.OooOOo r2 = r1.OooO0O0()
            oOOO0O0O.o00O0OOo.OooOO0o[] r2 = r2.eyd3OXAZgV
            int r3 = r2.length
            r4 = 0
        L_0x056f:
            if (r4 >= r3) goto L_0x057b
            r5 = r2[r4]
            if (r5 == 0) goto L_0x0578
            r5.eyd3OXAZgV()
        L_0x0578:
            int r4 = r4 + 1
            goto L_0x056f
        L_0x057b:
            oOOO0O0O.o00O00o0.OoooO00 r1 = r1.cWbN6pumKk()
            goto L_0x0565
        L_0x0580:
            oOOO0O0O.o00O00o0.Oooo0O0 r1 = r10.livePlaybackSpeedControl
            oOOO0O0O.o00O00o0.OooO0OO r1 = (oOOO0O0O.o00O00o0.OooO0OO) r1
            r1.DxDJysLV5r()
        L_0x0587:
            r47.o00o0O()
        L_0x058a:
            oOOO0O0O.o00O00o0.OooooO0 r1 = r10.playbackInfo
            int r1 = r1.BsUTWEAMAI
            r2 = 2
            if (r1 != r2) goto L_0x05d2
            r1 = 0
        L_0x0592:
            oOOO0O0O.o00O00o0.o0OoOo0[] r2 = r10.renderers
            int r3 = r2.length
            if (r1 >= r3) goto L_0x05bb
            r2 = r2[r1]
            boolean r2 = OooOOo(r2)
            if (r2 == 0) goto L_0x05b8
            oOOO0O0O.o00O00o0.o0OoOo0[] r2 = r10.renderers
            r2 = r2[r1]
            oOOO0O0O.o00O00o0.SJowARcXwM r2 = (oOOO0O0O.o00O00o0.SJowARcXwM) r2
            oOOO0O0O.o00O0OO0.Ooooo0o r2 = r2.OooOOO()
            oOOO0O0O.o00O0OO0.Ooooo0o[] r3 = r0.eyd3OXAZgV
            r3 = r3[r1]
            if (r2 != r3) goto L_0x05b8
            oOOO0O0O.o00O00o0.o0OoOo0[] r2 = r10.renderers
            r2 = r2[r1]
            oOOO0O0O.o00O00o0.SJowARcXwM r2 = (oOOO0O0O.o00O00o0.SJowARcXwM) r2
            r2.OooOo0()
        L_0x05b8:
            int r1 = r1 + 1
            goto L_0x0592
        L_0x05bb:
            oOOO0O0O.o00O00o0.OooooO0 r0 = r10.playbackInfo
            boolean r1 = r0.cWbN6pumKk
            if (r1 != 0) goto L_0x05d2
            long r0 = r0.OooO
            r2 = 500000(0x7a120, double:2.47033E-318)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x05d2
            boolean r0 = r47.OooOOo0()
            if (r0 == 0) goto L_0x05d2
            r0 = 1
            goto L_0x05d3
        L_0x05d2:
            r0 = 0
        L_0x05d3:
            if (r0 != 0) goto L_0x05dd
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10.playbackMaybeBecameStuckAtMs = r0
            goto L_0x060a
        L_0x05dd:
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r2 = r10.playbackMaybeBecameStuckAtMs
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x05f6
            oOOO0O0O.o00O00O.Wja3o2vx62 r0 = r10.clock
            oOOO0O0O.o00O00O.OooOOo r0 = (oOOO0O0O.o00O00O.C1914OooOOo) r0
            r0.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            r10.playbackMaybeBecameStuckAtMs = r0
            goto L_0x060a
        L_0x05f6:
            oOOO0O0O.o00O00O.Wja3o2vx62 r0 = r10.clock
            oOOO0O0O.o00O00O.OooOOo r0 = (oOOO0O0O.o00O00O.C1914OooOOo) r0
            r0.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r2 = r10.playbackMaybeBecameStuckAtMs
            long r0 = r0 - r2
            r2 = 4000(0xfa0, double:1.9763E-320)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x06a2
        L_0x060a:
            boolean r0 = r47.o0OoOo0()
            if (r0 == 0) goto L_0x0618
            oOOO0O0O.o00O00o0.OooooO0 r0 = r10.playbackInfo
            int r0 = r0.BsUTWEAMAI
            if (r0 != r15) goto L_0x0618
            r0 = 1
            goto L_0x0619
        L_0x0618:
            r0 = 0
        L_0x0619:
            boolean r1 = r10.offloadSchedulingEnabled
            if (r1 == 0) goto L_0x0625
            boolean r1 = r10.requestForRendererSleep
            if (r1 == 0) goto L_0x0625
            if (r0 == 0) goto L_0x0625
            r1 = 1
            goto L_0x0626
        L_0x0625:
            r1 = 0
        L_0x0626:
            oOOO0O0O.o00O00o0.OooooO0 r2 = r10.playbackInfo
            boolean r3 = r2.OooO0oO
            if (r3 == r1) goto L_0x0683
            oOOO0O0O.o00O00o0.OooooO0 r3 = new oOOO0O0O.o00O00o0.OooooO0
            r20 = r3
            oOOO0O0O.o00O000.OoooOO0 r4 = r2.HISPj7KHQ7
            r21 = r4
            oOOO0O0O.o00O0OO0.OooOoO0 r4 = r2.Wja3o2vx62
            r22 = r4
            long r4 = r2.eyd3OXAZgV
            r23 = r4
            long r4 = r2.DxDJysLV5r
            r25 = r4
            int r4 = r2.BsUTWEAMAI
            r27 = r4
            androidx.media3.exoplayer.ExoPlaybackException r4 = r2.R7N8DF4OVS
            r28 = r4
            boolean r4 = r2.cWbN6pumKk
            r29 = r4
            oOOO0O0O.o00O0OO0.o00ooo r4 = r2.SJowARcXwM
            r30 = r4
            oOOO0O0O.o00O0OOo.OooOOo r4 = r2.OyIbF7L6XB
            r31 = r4
            java.util.List r4 = r2.OooO00o
            r32 = r4
            oOOO0O0O.o00O0OO0.OooOoO0 r4 = r2.OooO0O0
            r33 = r4
            boolean r4 = r2.OooO0OO
            r34 = r4
            int r4 = r2.OooO0Oo
            r35 = r4
            int r4 = r2.OooO0o0
            r36 = r4
            oOOO0O0O.o00O000.Oooo00o r4 = r2.OooO0o
            r37 = r4
            long r4 = r2.OooO0oo
            r38 = r4
            long r4 = r2.OooO
            r40 = r4
            long r4 = r2.OooOO0
            r42 = r4
            long r4 = r2.OooOO0O
            r44 = r4
            r46 = r1
            r20.<init>(r21, r22, r23, r25, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r40, r42, r44, r46)
            r10.playbackInfo = r3
        L_0x0683:
            r2 = 0
            r10.requestForRendererSleep = r2
            if (r1 != 0) goto L_0x069e
            oOOO0O0O.o00O00o0.OooooO0 r1 = r10.playbackInfo
            int r1 = r1.BsUTWEAMAI
            r2 = 4
            if (r1 != r2) goto L_0x0690
            goto L_0x069e
        L_0x0690:
            if (r0 != 0) goto L_0x069b
            r0 = 2
            if (r1 == r0) goto L_0x069b
            if (r1 != r15) goto L_0x069e
            int r0 = r10.enabledRendererCount
            if (r0 == 0) goto L_0x069e
        L_0x069b:
            r10.Oooo(r11)
        L_0x069e:
            android.os.Trace.endSection()
            return
        L_0x06a2:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Playback stuck buffering and not loading"
            r0.<init>(r1)
            throw r0
        L_0x06aa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.HISPj7KHQ7.OooO0OO():void");
    }

    public final void OooO0Oo() {
        OooO0o0(new boolean[this.renderers.length], this.queue.OooO0o().OyIbF7L6XB());
    }

    public final long OooO0o(C1898OoooOO0 ooooOO0, Object obj, long j) {
        ooooOO0.OooO0o(ooooOO0.SJowARcXwM(obj, this.period).eyd3OXAZgV, this.window);
        C1894OoooO ooooO = this.window;
        if (ooooO.R7N8DF4OVS != C.TIME_UNSET && ooooO.HISPj7KHQ7()) {
            C1894OoooO ooooO2 = this.window;
            if (ooooO2.OyIbF7L6XB) {
                long j2 = ooooO2.cWbN6pumKk;
                int i = C1919OooOo0o.HISPj7KHQ7;
                return C1919OooOo0o.OooOo0O((j2 == C.TIME_UNSET ? System.currentTimeMillis() : j2 + SystemClock.elapsedRealtime()) - this.window.R7N8DF4OVS) - (j + this.period.BsUTWEAMAI);
            }
        }
        return C.TIME_UNSET;
    }

    public final void OooO0o0(boolean[] zArr, long j) {
        C1990OoooO00 OooO0o = this.queue.OooO0o();
        C2137OooOOo OooO0O0 = OooO0o.OooO0O0();
        for (int i = 0; i < this.renderers.length; i++) {
            if (!OooO0O0.Wja3o2vx62(i) && this.renderersToReset.remove(this.renderers[i])) {
                ((SJowARcXwM) this.renderers[i]).Oooo00o();
            }
        }
        for (int i2 = 0; i2 < this.renderers.length; i2++) {
            if (OooO0O0.Wja3o2vx62(i2)) {
                boolean z = zArr[i2];
                o0OoOo0 o0oooo0 = this.renderers[i2];
                if (!OooOOo(o0oooo0)) {
                    C1990OoooO00 OooO0o2 = this.queue.OooO0o();
                    boolean z2 = OooO0o2 == this.queue.OooO0o0();
                    C2137OooOOo OooO0O02 = OooO0o2.OooO0O0();
                    o00Oo0 o00oo0 = OooO0O02.Wja3o2vx62[i2];
                    C2135OooOO0o oooOO0o = OooO0O02.eyd3OXAZgV[i2];
                    int length = oooOO0o != null ? oooOO0o.length() : 0;
                    androidx.media3.common.Wja3o2vx62[] wja3o2vx62Arr = new androidx.media3.common.Wja3o2vx62[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        wja3o2vx62Arr[i3] = oooOO0o.getFormat(i3);
                    }
                    boolean z3 = o0OoOo0() && this.playbackInfo.BsUTWEAMAI == 3;
                    boolean z4 = !z && z3;
                    this.enabledRendererCount++;
                    this.renderersToReset.add(o0oooo0);
                    SJowARcXwM sJowARcXwM = (SJowARcXwM) o0oooo0;
                    sJowARcXwM.OooO0o(o00oo0, wja3o2vx62Arr, OooO0o2.eyd3OXAZgV[i2], z4, z2, j, OooO0o2.SJowARcXwM(), OooO0o2.R7N8DF4OVS.HISPj7KHQ7);
                    sJowARcXwM.handleMessage(11, new C1976OooOoo0(this));
                    this.mediaClock.Wja3o2vx62(sJowARcXwM);
                    if (z3 && z2) {
                        sJowARcXwM.Oooo0oO();
                    }
                }
            }
        }
        OooO0o.cWbN6pumKk = true;
    }

    public final long OooO0oO() {
        C1990OoooO00 OooO0o = this.queue.OooO0o();
        if (OooO0o == null) {
            return 0;
        }
        long SJowARcXwM = OooO0o.SJowARcXwM();
        if (!OooO0o.DxDJysLV5r) {
            return SJowARcXwM;
        }
        int i = 0;
        while (true) {
            o0OoOo0[] o0oooo0Arr = this.renderers;
            if (i >= o0oooo0Arr.length) {
                return SJowARcXwM;
            }
            if (OooOOo(o0oooo0Arr[i]) && ((SJowARcXwM) this.renderers[i]).OooOOO() == OooO0o.eyd3OXAZgV[i]) {
                long OooOO0o = ((SJowARcXwM) this.renderers[i]).OooOO0o();
                if (OooOO0o == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                SJowARcXwM = Math.max(OooOO0o, SJowARcXwM);
            }
            i++;
        }
    }

    public final Pair OooO0oo(C1898OoooOO0 ooooOO0) {
        long j = 0;
        if (ooooOO0.OooO0oo()) {
            return Pair.create(C2000OooooO0.OyIbF7L6XB(), 0L);
        }
        C1898OoooOO0 ooooOO02 = ooooOO0;
        Pair OooO00o = ooooOO02.OooO00o(this.window, this.period, ooooOO0.HISPj7KHQ7(this.shuffleModeEnabled), C.TIME_UNSET);
        C2091OooOoO0 OooOOOo = this.queue.OooOOOo(ooooOO0, OooO00o.first, 0);
        long longValue = ((Long) OooO00o.second).longValue();
        if (OooOOOo.Wja3o2vx62()) {
            ooooOO0.SJowARcXwM(OooOOOo.HISPj7KHQ7, this.period);
            if (OooOOOo.eyd3OXAZgV == this.period.OooO00o(OooOOOo.Wja3o2vx62)) {
                j = this.period.cWbN6pumKk();
            }
            longValue = j;
        }
        return Pair.create(OooOOOo, Long.valueOf(longValue));
    }

    public final void OooOO0(C2089OooOo0o oooOo0o) {
        if (this.queue.OooOO0(oooOo0o)) {
            this.queue.OooOO0o(this.rendererPositionUs);
            OooOo00();
        }
    }

    public final void OooOO0O(IOException iOException, int i) {
        ExoPlaybackException createForSource = ExoPlaybackException.createForSource(iOException, i);
        C1990OoooO00 OooO0o0 = this.queue.OooO0o0();
        if (OooO0o0 != null) {
            createForSource = createForSource.copyWithMediaPeriodId(OooO0o0.R7N8DF4OVS.HISPj7KHQ7);
        }
        oOOO0O0O.o00O00O.OooO.DxDJysLV5r(TAG, "Playback error", createForSource);
        o00Ooo(false, false);
        this.playbackInfo = this.playbackInfo.BsUTWEAMAI(createForSource);
    }

    public final void OooOO0o(boolean z) {
        C1990OoooO00 SJowARcXwM = this.queue.SJowARcXwM();
        C2091OooOoO0 oooOoO0 = SJowARcXwM == null ? this.playbackInfo.Wja3o2vx62 : SJowARcXwM.R7N8DF4OVS.HISPj7KHQ7;
        boolean z2 = !this.playbackInfo.OooO0O0.equals(oooOoO0);
        if (z2) {
            this.playbackInfo = this.playbackInfo.Wja3o2vx62(oooOoO0);
        }
        C2000OooooO0 oooooO0 = this.playbackInfo;
        oooooO0.OooO0oo = SJowARcXwM == null ? oooooO0.OooOO0 : SJowARcXwM.R7N8DF4OVS();
        C2000OooooO0 oooooO02 = this.playbackInfo;
        long j = oooooO02.OooO0oo;
        C1990OoooO00 SJowARcXwM2 = this.queue.SJowARcXwM();
        long j2 = 0;
        if (SJowARcXwM2 != null) {
            j2 = Math.max(0, j - SJowARcXwM2.OooOO0(this.rendererPositionUs));
        }
        oooooO02.OooO = j2;
        if ((z2 || z) && SJowARcXwM != null && SJowARcXwM.DxDJysLV5r) {
            C2091OooOoO0 oooOoO02 = SJowARcXwM.R7N8DF4OVS.HISPj7KHQ7;
            C2137OooOOo OooO0O0 = SJowARcXwM.OooO0O0();
            C1985Oooo0o0 oooo0o0 = this.loadControl;
            C1953OooOOOo oooOOOo = this.playerId;
            C1898OoooOO0 ooooOO0 = this.playbackInfo.HISPj7KHQ7;
            ((C1961OooO0o0) oooo0o0).cWbN6pumKk(oooOOOo, this.renderers, OooO0O0.eyd3OXAZgV);
        }
    }

    public final void OooOOO(C2089OooOo0o oooOo0o) {
        if (this.queue.OooOO0(oooOo0o)) {
            C1990OoooO00 SJowARcXwM = this.queue.SJowARcXwM();
            SJowARcXwM.OooO0OO(this.mediaClock.getPlaybackParameters().HISPj7KHQ7, this.playbackInfo.HISPj7KHQ7);
            C2091OooOoO0 oooOoO0 = SJowARcXwM.R7N8DF4OVS.HISPj7KHQ7;
            C2137OooOOo OooO0O0 = SJowARcXwM.OooO0O0();
            C1985Oooo0o0 oooo0o0 = this.loadControl;
            C1953OooOOOo oooOOOo = this.playerId;
            C1898OoooOO0 ooooOO0 = this.playbackInfo.HISPj7KHQ7;
            ((C1961OooO0o0) oooo0o0).cWbN6pumKk(oooOOOo, this.renderers, OooO0O0.eyd3OXAZgV);
            if (SJowARcXwM == this.queue.OooO0o0()) {
                Oooo0O0(SJowARcXwM.R7N8DF4OVS.Wja3o2vx62);
                OooO0Oo();
                C2000OooooO0 oooooO0 = this.playbackInfo;
                C2091OooOoO0 oooOoO02 = oooooO0.Wja3o2vx62;
                long j = SJowARcXwM.R7N8DF4OVS.Wja3o2vx62;
                this.playbackInfo = OooOOOo(oooOoO02, j, oooooO0.eyd3OXAZgV, j, false, 5);
            }
            OooOo00();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: oOOO0O0O.o00O00o0.o0OoOo0[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v19, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v20, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v23, resolved type: oOOO0O0O.o00O0OO0.OooOoO0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v24, resolved type: oOOO0O0O.o00O0OO0.OooOoO0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v46, resolved type: oOOO0O0O.o00O0OO0.OooOoO0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v47, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r26v0 */
    /* JADX WARNING: type inference failed for: r20v0 */
    /* JADX WARNING: type inference failed for: r13v1 */
    /* JADX WARNING: type inference failed for: r20v14 */
    /* JADX WARNING: type inference failed for: r13v12 */
    /* JADX WARNING: type inference failed for: r13v13 */
    /* JADX WARNING: type inference failed for: r13v14 */
    /* JADX WARNING: type inference failed for: r13v15 */
    /* JADX WARNING: type inference failed for: r13v16 */
    /* JADX WARNING: type inference failed for: r26v21 */
    /* JADX WARNING: type inference failed for: r20v19 */
    /* JADX WARNING: type inference failed for: r13v17 */
    /* JADX WARNING: type inference failed for: r20v24 */
    /* JADX WARNING: type inference failed for: r26v24 */
    /* JADX WARNING: type inference failed for: r13v21 */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0219, code lost:
        if (r2.equals(r15) == false) goto L_0x0220;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x021b, code lost:
        r31 = r0.OooOO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0220, code lost:
        r12.SJowARcXwM(r2.HISPj7KHQ7, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x022d, code lost:
        if (r2.eyd3OXAZgV != r14.OooO00o(r2.Wja3o2vx62)) goto L_0x0234;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x022f, code lost:
        r6 = r14.cWbN6pumKk();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0234, code lost:
        r6 = r26;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0236, code lost:
        r31 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0239, code lost:
        r31 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x023b, code lost:
        r7 = new oOOO0O0O.o00O00o0.C1980Oooo00O(r2, r31, r33, r35, r36, r37);
        r20 = r20;
        r26 = r26;
        r13 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01f4, code lost:
        if (r1.SJowARcXwM(r5, r6) != 2) goto L_0x01f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01f6, code lost:
        r1 = true;
        r13 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0206, code lost:
        if (r1.OooO0oO(r2.Wja3o2vx62) != false) goto L_0x01f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x020c, code lost:
        if (r1 == false) goto L_0x020f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x020e, code lost:
        r2 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0213, code lost:
        if (r2.Wja3o2vx62() == false) goto L_0x0239;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x03b8  */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x03bb  */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x03d1  */
    /* JADX WARNING: Removed duplicated region for block: B:201:0x03d3  */
    /* JADX WARNING: Removed duplicated region for block: B:215:0x0427  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOO0(oOOO0O0O.o00O000.C1898OoooOO0 r39, boolean r40) {
        /*
            r38 = this;
            r11 = r38
            r12 = r39
            oOOO0O0O.o00O00o0.OooooO0 r0 = r11.playbackInfo
            oOOO0O0O.o00O00o0.Oooo00o r8 = r11.pendingInitialSeekPosition
            oOOO0O0O.o00O00o0.OoooO0O r9 = r11.queue
            int r4 = r11.repeatMode
            boolean r10 = r11.shuffleModeEnabled
            oOOO0O0O.o00O000.OoooO r13 = r11.window
            oOOO0O0O.o00O000.OoooO0O r14 = r11.period
            boolean r1 = r39.OooO0oo()
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 == 0) goto L_0x003b
            oOOO0O0O.o00O00o0.Oooo00O r0 = new oOOO0O0O.o00O00o0.Oooo00O
            oOOO0O0O.o00O0OO0.OooOoO0 r19 = oOOO0O0O.o00O00o0.C2000OooooO0.OyIbF7L6XB()
            r25 = 1
            r26 = 0
            r20 = 0
            r22 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r24 = 0
            r18 = r0
            r18.<init>(r19, r20, r22, r24, r25, r26)
            r7 = r0
            r9 = 4
            r11 = -1
            r13 = 2
            goto L_0x0245
        L_0x003b:
            oOOO0O0O.o00O0OO0.OooOoO0 r2 = r0.Wja3o2vx62
            java.lang.Object r1 = r2.HISPj7KHQ7
            oOOO0O0O.o00O000.OoooOO0 r3 = r0.HISPj7KHQ7
            boolean r19 = r3.OooO0oo()
            if (r19 != 0) goto L_0x0055
            java.lang.Object r5 = r2.HISPj7KHQ7
            oOOO0O0O.o00O000.OoooO0O r3 = r3.SJowARcXwM(r5, r14)
            boolean r3 = r3.R7N8DF4OVS
            if (r3 == 0) goto L_0x0052
            goto L_0x0055
        L_0x0052:
            r20 = 0
            goto L_0x0057
        L_0x0055:
            r20 = 1
        L_0x0057:
            oOOO0O0O.o00O0OO0.OooOoO0 r3 = r0.Wja3o2vx62
            boolean r3 = r3.Wja3o2vx62()
            if (r3 != 0) goto L_0x0067
            if (r20 == 0) goto L_0x0062
            goto L_0x0067
        L_0x0062:
            long r6 = r0.OooOO0
        L_0x0064:
            r23 = r6
            goto L_0x006a
        L_0x0067:
            long r6 = r0.eyd3OXAZgV
            goto L_0x0064
        L_0x006a:
            r6 = 0
            if (r8 == 0) goto L_0x00c4
            r3 = 1
            r5 = r1
            r1 = r39
            r15 = r2
            r2 = r8
            r11 = 4
            r28 = r5
            r5 = r10
            r7 = 2
            r6 = r13
            r7 = r14
            android.util.Pair r1 = Oooo0oO(r1, r2, r3, r4, r5, r6, r7)
            if (r1 != 0) goto L_0x008e
            int r1 = r12.HISPj7KHQ7(r10)
            r5 = r1
            r3 = r23
            r1 = r28
            r2 = 0
            r6 = 0
            r7 = 1
            goto L_0x00b9
        L_0x008e:
            long r2 = r8.eyd3OXAZgV
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 != 0) goto L_0x00a2
            java.lang.Object r1 = r1.first
            oOOO0O0O.o00O000.OoooO0O r1 = r12.SJowARcXwM(r1, r14)
            int r5 = r1.eyd3OXAZgV
            r3 = r23
            r1 = r28
            r7 = 0
            goto L_0x00af
        L_0x00a2:
            java.lang.Object r2 = r1.first
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r3 = r1.longValue()
            r1 = r2
            r5 = -1
            r7 = 1
        L_0x00af:
            int r2 = r0.BsUTWEAMAI
            if (r2 != r11) goto L_0x00b5
            r2 = 1
            goto L_0x00b6
        L_0x00b5:
            r2 = 0
        L_0x00b6:
            r6 = r2
            r2 = r7
            r7 = 0
        L_0x00b9:
            r37 = r2
            r35 = r6
            r36 = r7
            r11 = -1
            r26 = 0
            goto L_0x0175
        L_0x00c4:
            r28 = r1
            r15 = r2
            r11 = 4
            oOOO0O0O.o00O000.OoooOO0 r1 = r0.HISPj7KHQ7
            boolean r1 = r1.OooO0oo()
            if (r1 == 0) goto L_0x00e4
            int r1 = r12.HISPj7KHQ7(r10)
            r5 = r1
            r3 = r23
            r1 = r28
            r11 = -1
        L_0x00da:
            r26 = 0
        L_0x00dc:
            r35 = 0
            r36 = 0
        L_0x00e0:
            r37 = 0
            goto L_0x0175
        L_0x00e4:
            r8 = r28
            int r1 = r12.Wja3o2vx62(r8)
            r7 = -1
            if (r1 != r7) goto L_0x010f
            oOOO0O0O.o00O000.OoooOO0 r6 = r0.HISPj7KHQ7
            r1 = r13
            r2 = r14
            r3 = r4
            r4 = r10
            r5 = r8
            r11 = r7
            r7 = r39
            int r1 = Oooo0oo(r1, r2, r3, r4, r5, r6, r7)
            if (r1 != r11) goto L_0x0103
            int r1 = r12.HISPj7KHQ7(r10)
            r7 = 1
            goto L_0x0104
        L_0x0103:
            r7 = 0
        L_0x0104:
            r5 = r1
            r36 = r7
            r1 = r8
            r3 = r23
            r26 = 0
            r35 = 0
            goto L_0x00e0
        L_0x010f:
            r11 = r7
            int r1 = (r23 > r16 ? 1 : (r23 == r16 ? 0 : -1))
            if (r1 != 0) goto L_0x011f
            oOOO0O0O.o00O000.OoooO0O r1 = r12.SJowARcXwM(r8, r14)
            int r1 = r1.eyd3OXAZgV
            r5 = r1
            r1 = r8
            r3 = r23
            goto L_0x00da
        L_0x011f:
            if (r20 == 0) goto L_0x016d
            oOOO0O0O.o00O000.OoooOO0 r1 = r0.HISPj7KHQ7
            java.lang.Object r2 = r15.HISPj7KHQ7
            r1.SJowARcXwM(r2, r14)
            oOOO0O0O.o00O000.OoooOO0 r1 = r0.HISPj7KHQ7
            int r2 = r14.eyd3OXAZgV
            r5 = 0
            oOOO0O0O.o00O000.OoooO r1 = r1.OooO0o0(r2, r13, r5)
            int r1 = r1.OooO0o0
            oOOO0O0O.o00O000.OoooOO0 r2 = r0.HISPj7KHQ7
            java.lang.Object r3 = r15.HISPj7KHQ7
            int r2 = r2.Wja3o2vx62(r3)
            if (r1 != r2) goto L_0x0160
            long r1 = r14.BsUTWEAMAI
            long r21 = r23 + r1
            oOOO0O0O.o00O000.OoooO0O r1 = r12.SJowARcXwM(r8, r14)
            int r4 = r1.eyd3OXAZgV
            r1 = r39
            r2 = r13
            r3 = r14
            r26 = r5
            r5 = r21
            android.util.Pair r1 = r1.OooO00o(r2, r3, r4, r5)
            java.lang.Object r2 = r1.first
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r3 = r1.longValue()
            r1 = r2
            goto L_0x0165
        L_0x0160:
            r26 = r5
            r1 = r8
            r3 = r23
        L_0x0165:
            r5 = r11
            r35 = 0
            r36 = 0
            r37 = 1
            goto L_0x0175
        L_0x016d:
            r26 = 0
            r1 = r8
            r5 = r11
            r3 = r23
            goto L_0x00dc
        L_0x0175:
            if (r5 == r11) goto L_0x0194
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1 = r39
            r2 = r13
            r3 = r14
            r4 = r5
            r5 = r6
            android.util.Pair r1 = r1.OooO00o(r2, r3, r4, r5)
            java.lang.Object r2 = r1.first
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r3 = r1.longValue()
            r1 = r2
            r33 = r16
            goto L_0x0196
        L_0x0194:
            r33 = r3
        L_0x0196:
            oOOO0O0O.o00O0OO0.OooOoO0 r2 = r9.OooOOOo(r12, r1, r3)
            int r5 = r2.BsUTWEAMAI
            if (r5 == r11) goto L_0x01a7
            int r6 = r15.BsUTWEAMAI
            if (r6 == r11) goto L_0x01a5
            if (r5 < r6) goto L_0x01a5
            goto L_0x01a7
        L_0x01a5:
            r7 = 0
            goto L_0x01a8
        L_0x01a7:
            r7 = 1
        L_0x01a8:
            java.lang.Object r5 = r15.HISPj7KHQ7
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L_0x01c0
            boolean r5 = r15.Wja3o2vx62()
            if (r5 != 0) goto L_0x01c0
            boolean r5 = r2.Wja3o2vx62()
            if (r5 != 0) goto L_0x01c0
            if (r7 == 0) goto L_0x01c0
            r7 = 1
            goto L_0x01c1
        L_0x01c0:
            r7 = 0
        L_0x01c1:
            oOOO0O0O.o00O000.OoooO0O r1 = r12.SJowARcXwM(r1, r14)
            if (r20 != 0) goto L_0x01d5
            int r5 = (r23 > r33 ? 1 : (r23 == r33 ? 0 : -1))
            if (r5 != 0) goto L_0x01d5
            java.lang.Object r5 = r15.HISPj7KHQ7
            java.lang.Object r6 = r2.HISPj7KHQ7
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x01d8
        L_0x01d5:
            r9 = 4
        L_0x01d6:
            r13 = 2
            goto L_0x0209
        L_0x01d8:
            boolean r5 = r15.Wja3o2vx62()
            if (r5 == 0) goto L_0x01f8
            int r5 = r15.Wja3o2vx62
            boolean r6 = r1.OooO0oO(r5)
            if (r6 == 0) goto L_0x01f8
            int r6 = r15.eyd3OXAZgV
            int r8 = r1.SJowARcXwM(r5, r6)
            r9 = 4
            if (r8 == r9) goto L_0x01d6
            int r1 = r1.SJowARcXwM(r5, r6)
            r13 = 2
            if (r1 == r13) goto L_0x0209
        L_0x01f6:
            r1 = 1
            goto L_0x020a
        L_0x01f8:
            r9 = 4
            r13 = 2
            boolean r5 = r2.Wja3o2vx62()
            if (r5 == 0) goto L_0x0209
            int r5 = r2.Wja3o2vx62
            boolean r1 = r1.OooO0oO(r5)
            if (r1 == 0) goto L_0x0209
            goto L_0x01f6
        L_0x0209:
            r1 = 0
        L_0x020a:
            if (r7 != 0) goto L_0x020e
            if (r1 == 0) goto L_0x020f
        L_0x020e:
            r2 = r15
        L_0x020f:
            boolean r1 = r2.Wja3o2vx62()
            if (r1 == 0) goto L_0x0239
            boolean r1 = r2.equals(r15)
            if (r1 == 0) goto L_0x0220
            long r0 = r0.OooOO0
            r31 = r0
            goto L_0x023b
        L_0x0220:
            java.lang.Object r0 = r2.HISPj7KHQ7
            r12.SJowARcXwM(r0, r14)
            int r0 = r2.eyd3OXAZgV
            int r1 = r2.Wja3o2vx62
            int r1 = r14.OooO00o(r1)
            if (r0 != r1) goto L_0x0234
            long r6 = r14.cWbN6pumKk()
            goto L_0x0236
        L_0x0234:
            r6 = r26
        L_0x0236:
            r31 = r6
            goto L_0x023b
        L_0x0239:
            r31 = r3
        L_0x023b:
            oOOO0O0O.o00O00o0.Oooo00O r0 = new oOOO0O0O.o00O00o0.Oooo00O
            r29 = r0
            r30 = r2
            r29.<init>(r30, r31, r33, r35, r36, r37)
            r7 = r0
        L_0x0245:
            java.lang.Object r0 = r7.R7N8DF4OVS
            r10 = r0
            oOOO0O0O.o00O0OO0.OooOoO0 r10 = (oOOO0O0O.o00O0OO0.C2091OooOoO0) r10
            long r14 = r7.Wja3o2vx62
            boolean r6 = r7.eyd3OXAZgV
            long r3 = r7.HISPj7KHQ7
            r8 = r9
            r9 = r38
            oOOO0O0O.o00O00o0.OooooO0 r0 = r9.playbackInfo
            oOOO0O0O.o00O0OO0.OooOoO0 r0 = r0.Wja3o2vx62
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto L_0x0269
            oOOO0O0O.o00O00o0.OooooO0 r0 = r9.playbackInfo
            long r0 = r0.OooOO0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x0266
            goto L_0x0269
        L_0x0266:
            r18 = 0
            goto L_0x026b
        L_0x0269:
            r18 = 1
        L_0x026b:
            r19 = 3
            boolean r0 = r7.DxDJysLV5r     // Catch:{ all -> 0x02aa }
            if (r0 == 0) goto L_0x028e
            oOOO0O0O.o00O00o0.OooooO0 r0 = r9.playbackInfo     // Catch:{ all -> 0x028b }
            int r0 = r0.BsUTWEAMAI     // Catch:{ all -> 0x028b }
            r2 = 1
            if (r0 == r2) goto L_0x027b
            r9.Ooooooo(r8)     // Catch:{ all -> 0x027d }
        L_0x027b:
            r1 = 0
            goto L_0x0287
        L_0x027d:
            r0 = move-exception
        L_0x027e:
            r20 = r2
            r26 = r3
            r21 = r8
            r13 = 0
            goto L_0x03ae
        L_0x0287:
            r9.Oooo00o(r1, r1, r1, r2)     // Catch:{ all -> 0x027d }
            goto L_0x028f
        L_0x028b:
            r0 = move-exception
            r2 = 1
            goto L_0x027e
        L_0x028e:
            r2 = 1
        L_0x028f:
            oOOO0O0O.o00O00o0.o0OoOo0[] r0 = r9.renderers     // Catch:{ all -> 0x027d }
            int r1 = r0.length     // Catch:{ all -> 0x027d }
            r2 = 0
        L_0x0293:
            if (r2 >= r1) goto L_0x02ac
            r20 = r0[r2]     // Catch:{ all -> 0x02aa }
            r5 = r20
            oOOO0O0O.o00O00o0.SJowARcXwM r5 = (oOOO0O0O.o00O00o0.SJowARcXwM) r5     // Catch:{ all -> 0x02aa }
            r5.Oooo0o0(r12)     // Catch:{ all -> 0x02aa }
            int r2 = r2 + 1
            goto L_0x0293
        L_0x02a1:
            r26 = r3
            r21 = r8
            r13 = 0
            r20 = 1
            goto L_0x03ae
        L_0x02aa:
            r0 = move-exception
            goto L_0x02a1
        L_0x02ac:
            if (r18 != 0) goto L_0x02d7
            oOOO0O0O.o00O00o0.OoooO0O r1 = r9.queue     // Catch:{ all -> 0x02d0 }
            long r5 = r9.rendererPositionUs     // Catch:{ all -> 0x02d0 }
            long r22 = r38.OooO0oO()     // Catch:{ all -> 0x02d0 }
            r20 = 1
            r2 = r39
            r26 = r3
            r3 = r5
            r13 = 0
            r5 = r22
            boolean r0 = r1.OooOo0(r2, r3, r5)     // Catch:{ all -> 0x02cb }
            if (r0 != 0) goto L_0x0323
            r1 = 0
            r9.OoooO0(r1)     // Catch:{ all -> 0x02cb }
            goto L_0x0323
        L_0x02cb:
            r0 = move-exception
        L_0x02cc:
            r21 = r8
            goto L_0x03ae
        L_0x02d0:
            r0 = move-exception
            r26 = r3
            r13 = 0
            r20 = 1
            goto L_0x02cc
        L_0x02d7:
            r26 = r3
            r13 = 0
            r20 = 1
            boolean r0 = r39.OooO0oo()     // Catch:{ all -> 0x02cb }
            if (r0 != 0) goto L_0x0323
            oOOO0O0O.o00O00o0.OoooO0O r0 = r9.queue     // Catch:{ all -> 0x02cb }
            oOOO0O0O.o00O00o0.OoooO00 r0 = r0.OooO0o0()     // Catch:{ all -> 0x02cb }
        L_0x02e8:
            if (r0 == 0) goto L_0x0306
            oOOO0O0O.o00O00o0.OoooO0 r1 = r0.R7N8DF4OVS     // Catch:{ all -> 0x02cb }
            oOOO0O0O.o00O0OO0.OooOoO0 r1 = r1.HISPj7KHQ7     // Catch:{ all -> 0x02cb }
            boolean r1 = r1.equals(r10)     // Catch:{ all -> 0x02cb }
            if (r1 == 0) goto L_0x0301
            oOOO0O0O.o00O00o0.OoooO0O r1 = r9.queue     // Catch:{ all -> 0x02cb }
            oOOO0O0O.o00O00o0.OoooO0 r2 = r0.R7N8DF4OVS     // Catch:{ all -> 0x02cb }
            oOOO0O0O.o00O00o0.OoooO0 r1 = r1.OooO0oO(r12, r2)     // Catch:{ all -> 0x02cb }
            r0.R7N8DF4OVS = r1     // Catch:{ all -> 0x02cb }
            r0.OooOO0o()     // Catch:{ all -> 0x02cb }
        L_0x0301:
            oOOO0O0O.o00O00o0.OoooO00 r0 = r0.cWbN6pumKk()     // Catch:{ all -> 0x02cb }
            goto L_0x02e8
        L_0x0306:
            oOOO0O0O.o00O00o0.OoooO0O r0 = r9.queue     // Catch:{ all -> 0x02cb }
            oOOO0O0O.o00O00o0.OoooO00 r0 = r0.OooO0o0()     // Catch:{ all -> 0x02cb }
            oOOO0O0O.o00O00o0.OoooO0O r1 = r9.queue     // Catch:{ all -> 0x02cb }
            oOOO0O0O.o00O00o0.OoooO00 r1 = r1.OooO0o()     // Catch:{ all -> 0x02cb }
            if (r0 == r1) goto L_0x0317
            r5 = r20
            goto L_0x0318
        L_0x0317:
            r5 = 0
        L_0x0318:
            r1 = r38
            r2 = r10
            r3 = r26
            long r0 = r1.OoooO(r2, r3, r5, r6)     // Catch:{ all -> 0x02cb }
            r26 = r0
        L_0x0323:
            oOOO0O0O.o00O00o0.OooooO0 r0 = r9.playbackInfo
            oOOO0O0O.o00O000.OoooOO0 r4 = r0.HISPj7KHQ7
            oOOO0O0O.o00O0OO0.OooOoO0 r5 = r0.Wja3o2vx62
            boolean r0 = r7.BsUTWEAMAI
            if (r0 == 0) goto L_0x0330
            r6 = r26
            goto L_0x0332
        L_0x0330:
            r6 = r16
        L_0x0332:
            r0 = 0
            r1 = r38
            r2 = r39
            r3 = r10
            r21 = r8
            r8 = r0
            r1.o00oO0O(r2, r3, r4, r5, r6, r8)
            if (r18 != 0) goto L_0x034b
            oOOO0O0O.o00O00o0.OooooO0 r0 = r9.playbackInfo
            long r0 = r0.eyd3OXAZgV
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x0349
            goto L_0x034b
        L_0x0349:
            r11 = r9
            goto L_0x0387
        L_0x034b:
            oOOO0O0O.o00O00o0.OooooO0 r0 = r9.playbackInfo
            oOOO0O0O.o00O0OO0.OooOoO0 r1 = r0.Wja3o2vx62
            java.lang.Object r1 = r1.HISPj7KHQ7
            oOOO0O0O.o00O000.OoooOO0 r0 = r0.HISPj7KHQ7
            if (r18 == 0) goto L_0x0368
            if (r40 == 0) goto L_0x0368
            boolean r2 = r0.OooO0oo()
            if (r2 != 0) goto L_0x0368
            oOOO0O0O.o00O000.OoooO0O r2 = r9.period
            oOOO0O0O.o00O000.OoooO0O r0 = r0.SJowARcXwM(r1, r2)
            boolean r0 = r0.R7N8DF4OVS
            if (r0 != 0) goto L_0x0368
            goto L_0x036a
        L_0x0368:
            r20 = 0
        L_0x036a:
            oOOO0O0O.o00O00o0.OooooO0 r0 = r9.playbackInfo
            long r7 = r0.DxDJysLV5r
            int r0 = r12.Wja3o2vx62(r1)
            if (r0 != r11) goto L_0x0376
            r19 = r21
        L_0x0376:
            r1 = r38
            r2 = r10
            r3 = r26
            r5 = r14
            r11 = r9
            r9 = r20
            r10 = r19
            oOOO0O0O.o00O00o0.OooooO0 r0 = r1.OooOOOo(r2, r3, r5, r7, r9, r10)
            r11.playbackInfo = r0
        L_0x0387:
            r38.Oooo0()
            oOOO0O0O.o00O00o0.OooooO0 r0 = r11.playbackInfo
            oOOO0O0O.o00O000.OoooOO0 r0 = r0.HISPj7KHQ7
            r11.Oooo0o(r12, r0)
            oOOO0O0O.o00O00o0.OooooO0 r0 = r11.playbackInfo
            oOOO0O0O.o00O00o0.OooooO0 r0 = r0.cWbN6pumKk(r12)
            r11.playbackInfo = r0
            boolean r0 = r39.OooO0oo()
            if (r0 != 0) goto L_0x03a1
            r11.pendingInitialSeekPosition = r13
        L_0x03a1:
            r1 = 0
            r11.OooOO0o(r1)
            oOOO0O0O.o00O00O.OooO0O0 r0 = r11.handler
            oOOO0O0O.o00O00O.OooOo00 r0 = (oOOO0O0O.o00O00O.OooOo00) r0
            r1 = 2
            r0.OooO0O0(r1)
            return
        L_0x03ae:
            oOOO0O0O.o00O00o0.OooooO0 r1 = r9.playbackInfo
            oOOO0O0O.o00O000.OoooOO0 r4 = r1.HISPj7KHQ7
            oOOO0O0O.o00O0OO0.OooOoO0 r5 = r1.Wja3o2vx62
            boolean r1 = r7.BsUTWEAMAI
            if (r1 == 0) goto L_0x03bb
            r6 = r26
            goto L_0x03bd
        L_0x03bb:
            r6 = r16
        L_0x03bd:
            r8 = 0
            r1 = r38
            r2 = r39
            r3 = r10
            r1.o00oO0O(r2, r3, r4, r5, r6, r8)
            if (r18 != 0) goto L_0x03d3
            oOOO0O0O.o00O00o0.OooooO0 r1 = r9.playbackInfo
            long r1 = r1.eyd3OXAZgV
            int r1 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r1 == 0) goto L_0x03d1
            goto L_0x03d3
        L_0x03d1:
            r11 = r9
            goto L_0x040f
        L_0x03d3:
            oOOO0O0O.o00O00o0.OooooO0 r1 = r9.playbackInfo
            oOOO0O0O.o00O0OO0.OooOoO0 r2 = r1.Wja3o2vx62
            java.lang.Object r2 = r2.HISPj7KHQ7
            oOOO0O0O.o00O000.OoooOO0 r1 = r1.HISPj7KHQ7
            if (r18 == 0) goto L_0x03f0
            if (r40 == 0) goto L_0x03f0
            boolean r3 = r1.OooO0oo()
            if (r3 != 0) goto L_0x03f0
            oOOO0O0O.o00O000.OoooO0O r3 = r9.period
            oOOO0O0O.o00O000.OoooO0O r1 = r1.SJowARcXwM(r2, r3)
            boolean r1 = r1.R7N8DF4OVS
            if (r1 != 0) goto L_0x03f0
            goto L_0x03f2
        L_0x03f0:
            r20 = 0
        L_0x03f2:
            oOOO0O0O.o00O00o0.OooooO0 r1 = r9.playbackInfo
            long r7 = r1.DxDJysLV5r
            int r1 = r12.Wja3o2vx62(r2)
            if (r1 != r11) goto L_0x03fe
            r19 = r21
        L_0x03fe:
            r1 = r38
            r2 = r10
            r3 = r26
            r5 = r14
            r11 = r9
            r9 = r20
            r10 = r19
            oOOO0O0O.o00O00o0.OooooO0 r1 = r1.OooOOOo(r2, r3, r5, r7, r9, r10)
            r11.playbackInfo = r1
        L_0x040f:
            r38.Oooo0()
            oOOO0O0O.o00O00o0.OooooO0 r1 = r11.playbackInfo
            oOOO0O0O.o00O000.OoooOO0 r1 = r1.HISPj7KHQ7
            r11.Oooo0o(r12, r1)
            oOOO0O0O.o00O00o0.OooooO0 r1 = r11.playbackInfo
            oOOO0O0O.o00O00o0.OooooO0 r1 = r1.cWbN6pumKk(r12)
            r11.playbackInfo = r1
            boolean r1 = r39.OooO0oo()
            if (r1 != 0) goto L_0x0429
            r11.pendingInitialSeekPosition = r13
        L_0x0429:
            r1 = 0
            r11.OooOO0o(r1)
            oOOO0O0O.o00O00O.OooO0O0 r1 = r11.handler
            oOOO0O0O.o00O00O.OooOo00 r1 = (oOOO0O0O.o00O00O.OooOo00) r1
            r2 = 2
            r1.OooO0O0(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.HISPj7KHQ7.OooOOO0(oOOO0O0O.o00O000.OoooOO0, boolean):void");
    }

    public final void OooOOOO(C1887Oooo00o oooo00o, float f, boolean z, boolean z2) {
        int i;
        HISPj7KHQ7 hISPj7KHQ7 = this;
        C1887Oooo00o oooo00o2 = oooo00o;
        if (z) {
            if (z2) {
                hISPj7KHQ7.playbackInfoUpdate.Wja3o2vx62(1);
            }
            C2000OooooO0 oooooO0 = hISPj7KHQ7.playbackInfo;
            C2000OooooO0 oooooO02 = oooooO0;
            C1898OoooOO0 ooooOO0 = oooooO0.HISPj7KHQ7;
            C2000OooooO0 oooooO03 = new C2000OooooO0(ooooOO0, oooooO0.Wja3o2vx62, oooooO0.eyd3OXAZgV, oooooO0.DxDJysLV5r, oooooO0.BsUTWEAMAI, oooooO0.R7N8DF4OVS, oooooO0.cWbN6pumKk, oooooO0.SJowARcXwM, oooooO0.OyIbF7L6XB, oooooO0.OooO00o, oooooO0.OooO0O0, oooooO02.OooO0OO, oooooO02.OooO0Oo, oooooO02.OooO0o0, oooo00o, oooooO02.OooO0oo, oooooO02.OooO, oooooO02.OooOO0, oooooO02.OooOO0O, oooooO02.OooO0oO);
            hISPj7KHQ7 = this;
            hISPj7KHQ7.playbackInfo = oooooO03;
        }
        C1887Oooo00o oooo00o3 = oooo00o;
        float f2 = oooo00o3.HISPj7KHQ7;
        C1990OoooO00 OooO0o0 = hISPj7KHQ7.queue.OooO0o0();
        while (true) {
            i = 0;
            if (OooO0o0 == null) {
                break;
            }
            C2135OooOO0o[] oooOO0oArr = OooO0o0.OooO0O0().eyd3OXAZgV;
            int length = oooOO0oArr.length;
            while (i < length) {
                C2135OooOO0o oooOO0o = oooOO0oArr[i];
                if (oooOO0o != null) {
                    oooOO0o.onPlaybackSpeed(f2);
                }
                i++;
            }
            OooO0o0 = OooO0o0.cWbN6pumKk();
        }
        o0OoOo0[] o0oooo0Arr = hISPj7KHQ7.renderers;
        int length2 = o0oooo0Arr.length;
        while (i < length2) {
            o0OoOo0 o0oooo0 = o0oooo0Arr[i];
            if (o0oooo0 != null) {
                o0oooo0.Wja3o2vx62(f, oooo00o3.HISPj7KHQ7);
            } else {
                float f3 = f;
            }
            i++;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v2, resolved type: com.google.common.collect.ImmutableList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v5, resolved type: com.google.common.collect.ImmutableList} */
    /* JADX WARNING: type inference failed for: r10v0, types: [oOOO0O0O.o0Ooo.o00O0O, oOOO0O0O.o0Ooo.Ooooooo] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o00O00o0.C2000OooooO0 OooOOOo(oOOO0O0O.o00O0OO0.C2091OooOoO0 r17, long r18, long r20, long r22, boolean r24, int r25) {
        /*
            r16 = this;
            r0 = r16
            r2 = r17
            r5 = r20
            boolean r1 = r0.deliverPendingMessageAtStartPositionRequired
            r3 = 0
            r4 = 1
            if (r1 != 0) goto L_0x0021
            oOOO0O0O.o00O00o0.OooooO0 r1 = r0.playbackInfo
            long r7 = r1.OooOO0
            int r1 = (r18 > r7 ? 1 : (r18 == r7 ? 0 : -1))
            if (r1 != 0) goto L_0x0021
            oOOO0O0O.o00O00o0.OooooO0 r1 = r0.playbackInfo
            oOOO0O0O.o00O0OO0.OooOoO0 r1 = r1.Wja3o2vx62
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L_0x001f
            goto L_0x0021
        L_0x001f:
            r1 = r3
            goto L_0x0022
        L_0x0021:
            r1 = r4
        L_0x0022:
            r0.deliverPendingMessageAtStartPositionRequired = r1
            r16.Oooo0()
            oOOO0O0O.o00O00o0.OooooO0 r1 = r0.playbackInfo
            oOOO0O0O.o00O0OO0.o00ooo r7 = r1.SJowARcXwM
            oOOO0O0O.o00O0OOo.OooOOo r8 = r1.OyIbF7L6XB
            java.util.List r1 = r1.OooO00o
            oOOO0O0O.o00O00o0.Ooooo0o r9 = r0.mediaSourceList
            boolean r9 = r9.OooO00o()
            if (r9 == 0) goto L_0x00e9
            oOOO0O0O.o00O00o0.OoooO0O r1 = r0.queue
            oOOO0O0O.o00O00o0.OoooO00 r1 = r1.OooO0o0()
            if (r1 != 0) goto L_0x0042
            oOOO0O0O.o00O0OO0.o00ooo r7 = oOOO0O0O.o00O0OO0.C2126o00ooo.Wja3o2vx62
            goto L_0x0046
        L_0x0042:
            oOOO0O0O.o00O0OO0.o00ooo r7 = r1.OooO00o()
        L_0x0046:
            if (r1 != 0) goto L_0x004b
            oOOO0O0O.o00O0OOo.OooOOo r8 = r0.emptyTrackSelectorResult
            goto L_0x004f
        L_0x004b:
            oOOO0O0O.o00O0OOo.OooOOo r8 = r1.OooO0O0()
        L_0x004f:
            oOOO0O0O.o00O0OOo.OooOO0o[] r9 = r8.eyd3OXAZgV
            oOOO0O0O.o0Ooo.o00O0O r10 = new oOOO0O0O.o0Ooo.o00O0O
            r11 = 4
            r10.<init>(r11)
            int r11 = r9.length
            r12 = r3
            r13 = r12
        L_0x005a:
            if (r12 >= r11) goto L_0x007a
            r14 = r9[r12]
            if (r14 == 0) goto L_0x0077
            androidx.media3.common.Wja3o2vx62 r14 = r14.getFormat(r3)
            androidx.media3.common.Metadata r14 = r14.OooO0O0
            if (r14 != 0) goto L_0x0073
            androidx.media3.common.Metadata r14 = new androidx.media3.common.Metadata
            androidx.media3.common.Metadata$Entry[] r15 = new androidx.media3.common.Metadata.Entry[r3]
            r14.<init>((androidx.media3.common.Metadata.Entry[]) r15)
            r10.Ooooo0o(r14)
            goto L_0x0077
        L_0x0073:
            r10.Ooooo0o(r14)
            r13 = r4
        L_0x0077:
            int r12 = r12 + 1
            goto L_0x005a
        L_0x007a:
            if (r13 == 0) goto L_0x0081
            com.google.common.collect.ImmutableList r9 = r10.OoooooO()
            goto L_0x0085
        L_0x0081:
            com.google.common.collect.ImmutableList r9 = com.google.common.collect.ImmutableList.of()
        L_0x0085:
            if (r1 == 0) goto L_0x0095
            oOOO0O0O.o00O00o0.OoooO0 r10 = r1.R7N8DF4OVS
            long r11 = r10.eyd3OXAZgV
            int r11 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r11 == 0) goto L_0x0095
            oOOO0O0O.o00O00o0.OoooO0 r10 = r10.HISPj7KHQ7(r5)
            r1.R7N8DF4OVS = r10
        L_0x0095:
            oOOO0O0O.o00O00o0.OoooO0O r1 = r0.queue
            oOOO0O0O.o00O00o0.OoooO00 r1 = r1.OooO0o0()
            if (r1 == 0) goto L_0x00e5
            oOOO0O0O.o00O0OOo.OooOOo r1 = r1.OooO0O0()
            r10 = r3
            r11 = r10
        L_0x00a3:
            oOOO0O0O.o00O00o0.o0OoOo0[] r12 = r0.renderers
            int r12 = r12.length
            if (r10 >= r12) goto L_0x00c8
            boolean r12 = r1.Wja3o2vx62(r10)
            if (r12 == 0) goto L_0x00c5
            oOOO0O0O.o00O00o0.o0OoOo0[] r12 = r0.renderers
            r12 = r12[r10]
            oOOO0O0O.o00O00o0.SJowARcXwM r12 = (oOOO0O0O.o00O00o0.SJowARcXwM) r12
            int r12 = r12.OooOOOo()
            if (r12 == r4) goto L_0x00bc
            r1 = r3
            goto L_0x00c9
        L_0x00bc:
            oOOO0O0O.o00O00o0.o00Oo0[] r12 = r1.Wja3o2vx62
            r12 = r12[r10]
            int r12 = r12.HISPj7KHQ7
            if (r12 == 0) goto L_0x00c5
            r11 = r4
        L_0x00c5:
            int r10 = r10 + 1
            goto L_0x00a3
        L_0x00c8:
            r1 = r4
        L_0x00c9:
            if (r11 == 0) goto L_0x00ce
            if (r1 == 0) goto L_0x00ce
            r3 = r4
        L_0x00ce:
            boolean r1 = r0.offloadSchedulingEnabled
            if (r3 != r1) goto L_0x00d3
            goto L_0x00e5
        L_0x00d3:
            r0.offloadSchedulingEnabled = r3
            if (r3 != 0) goto L_0x00e5
            oOOO0O0O.o00O00o0.OooooO0 r1 = r0.playbackInfo
            boolean r1 = r1.OooO0oO
            if (r1 == 0) goto L_0x00e5
            oOOO0O0O.o00O00O.OooO0O0 r1 = r0.handler
            r3 = 2
            oOOO0O0O.o00O00O.OooOo00 r1 = (oOOO0O0O.o00O00O.OooOo00) r1
            r1.OooO0O0(r3)
        L_0x00e5:
            r11 = r7
            r12 = r8
            r13 = r9
            goto L_0x0102
        L_0x00e9:
            oOOO0O0O.o00O00o0.OooooO0 r3 = r0.playbackInfo
            oOOO0O0O.o00O0OO0.OooOoO0 r3 = r3.Wja3o2vx62
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x00ff
            oOOO0O0O.o00O0OO0.o00ooo r1 = oOOO0O0O.o00O0OO0.C2126o00ooo.Wja3o2vx62
            oOOO0O0O.o00O0OOo.OooOOo r3 = r0.emptyTrackSelectorResult
            com.google.common.collect.ImmutableList r4 = com.google.common.collect.ImmutableList.of()
            r11 = r1
            r12 = r3
            r13 = r4
            goto L_0x0102
        L_0x00ff:
            r13 = r1
            r11 = r7
            r12 = r8
        L_0x0102:
            if (r24 == 0) goto L_0x010b
            oOOO0O0O.o00O00o0.OooOooo r1 = r0.playbackInfoUpdate
            r3 = r25
            r1.DxDJysLV5r(r3)
        L_0x010b:
            oOOO0O0O.o00O00o0.OooooO0 r1 = r0.playbackInfo
            long r3 = r1.OooO0oo
            oOOO0O0O.o00O00o0.OoooO0O r7 = r0.queue
            oOOO0O0O.o00O00o0.OoooO00 r7 = r7.SJowARcXwM()
            r8 = 0
            if (r7 != 0) goto L_0x011b
            r9 = r8
            goto L_0x0127
        L_0x011b:
            long r14 = r0.rendererPositionUs
            long r14 = r7.OooOO0(r14)
            long r3 = r3 - r14
            long r3 = java.lang.Math.max(r8, r3)
            r9 = r3
        L_0x0127:
            r2 = r17
            r3 = r18
            r5 = r20
            r7 = r22
            oOOO0O0O.o00O00o0.OooooO0 r1 = r1.eyd3OXAZgV(r2, r3, r5, r7, r9, r11, r12, r13)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.HISPj7KHQ7.OooOOOo(oOOO0O0O.o00O0OO0.OooOoO0, long, long, long, boolean, int):oOOO0O0O.o00O00o0.OooooO0");
    }

    public final boolean OooOOo0() {
        C1990OoooO00 SJowARcXwM = this.queue.SJowARcXwM();
        if (SJowARcXwM == null) {
            return false;
        }
        try {
            C2089OooOo0o oooOo0o = SJowARcXwM.HISPj7KHQ7;
            if (!SJowARcXwM.DxDJysLV5r) {
                oooOo0o.maybeThrowPrepareError();
            } else {
                for (C2117Ooooo0o ooooo0o : SJowARcXwM.eyd3OXAZgV) {
                    if (ooooo0o != null) {
                        ooooo0o.maybeThrowError();
                    }
                }
            }
            return (!SJowARcXwM.DxDJysLV5r ? 0 : oooOo0o.getNextLoadPositionUs()) != Long.MIN_VALUE;
        } catch (IOException unused) {
            return false;
        }
    }

    public final boolean OooOOoo() {
        C1990OoooO00 OooO0o0 = this.queue.OooO0o0();
        long j = OooO0o0.R7N8DF4OVS.BsUTWEAMAI;
        return OooO0o0.DxDJysLV5r && (j == C.TIME_UNSET || this.playbackInfo.OooOO0 < j || !o0OoOo0());
    }

    public final void OooOo(C1887Oooo00o oooo00o) {
        ((oOOO0O0O.o00O00O.OooOo00) this.handler).R7N8DF4OVS(16, oooo00o).Wja3o2vx62();
    }

    public final void OooOo0() {
        this.playbackInfoUpdate.eyd3OXAZgV(this.playbackInfo);
        if (this.playbackInfoUpdate.hasPendingChange) {
            Oooo000 oooo000 = this.playbackInfoUpdateListener;
            ((oOOO0O0O.o00O00O.OooOo00) ((OooOo00) oooo000).o0000OO0.playbackInfoUpdateHandler).SJowARcXwM(new com.facebook.HISPj7KHQ7(18, ((OooOo00) oooo000).o0000OO0, this.playbackInfoUpdate));
            this.playbackInfoUpdate = new C1978OooOooo(this.playbackInfo);
        }
    }

    public final void OooOo00() {
        boolean z = false;
        if (OooOOo0()) {
            C1990OoooO00 SJowARcXwM = this.queue.SJowARcXwM();
            long nextLoadPositionUs = !SJowARcXwM.DxDJysLV5r ? 0 : SJowARcXwM.HISPj7KHQ7.getNextLoadPositionUs();
            C1990OoooO00 SJowARcXwM2 = this.queue.SJowARcXwM();
            long max = SJowARcXwM2 == null ? 0 : Math.max(0, nextLoadPositionUs - SJowARcXwM2.OooOO0(this.rendererPositionUs));
            if (SJowARcXwM != this.queue.OooO0o0()) {
                long j = SJowARcXwM.R7N8DF4OVS.Wja3o2vx62;
            }
            long Wja3o2vx62 = ooOO(this.playbackInfo.HISPj7KHQ7, SJowARcXwM.R7N8DF4OVS.HISPj7KHQ7) ? ((OooO0OO) this.livePlaybackSpeedControl).Wja3o2vx62() : C.TIME_UNSET;
            C1953OooOOOo oooOOOo = this.playerId;
            C1898OoooOO0 ooooOO0 = this.playbackInfo.HISPj7KHQ7;
            C2091OooOoO0 oooOoO0 = SJowARcXwM.R7N8DF4OVS.HISPj7KHQ7;
            float f = this.mediaClock.getPlaybackParameters().HISPj7KHQ7;
            boolean z2 = this.playbackInfo.OooO0OO;
            C1983Oooo0OO oooo0OO = new C1983Oooo0OO(oooOOOo, max, f, this.isRebuffering, Wja3o2vx62);
            boolean OooO00o = ((C1961OooO0o0) this.loadControl).OooO00o(oooo0OO);
            C1990OoooO00 OooO0o0 = this.queue.OooO0o0();
            if (!OooO00o && OooO0o0.DxDJysLV5r && max < PLAYBACK_BUFFER_EMPTY_THRESHOLD_US && (this.backBufferDurationUs > 0 || this.retainBackBufferFromKeyframe)) {
                OooO0o0.HISPj7KHQ7.discardBuffer(this.playbackInfo.OooOO0, false);
                OooO00o = ((C1961OooO0o0) this.loadControl).OooO00o(oooo0OO);
            }
            z = OooO00o;
        }
        this.shouldContinueLoading = z;
        if (z) {
            this.queue.SJowARcXwM().eyd3OXAZgV(this.rendererPositionUs, this.mediaClock.getPlaybackParameters().HISPj7KHQ7, this.lastRebufferRealtimeMs);
        }
        o00ooo();
    }

    public final void OooOo0O() {
        OooOOO0(this.mediaSourceList.R7N8DF4OVS(), true);
    }

    public final void OooOo0o() {
        this.playbackInfoUpdate.Wja3o2vx62(1);
        throw null;
    }

    public final void OooOoO() {
        ((oOOO0O0O.o00O00O.OooOo00) this.handler).OooO0O0(26);
    }

    public final void OooOoO0() {
        ((oOOO0O0O.o00O00O.OooOo00) this.handler).OooO00o(2);
        ((oOOO0O0O.o00O00O.OooOo00) this.handler).OooO0O0(22);
    }

    public final void OooOoOO() {
        ((oOOO0O0O.o00O00O.OooOo00) this.handler).OooO0O0(10);
    }

    public final void OooOoo() {
        this.playbackInfoUpdate.Wja3o2vx62(1);
        Oooo00o(false, false, false, true);
        ((C1961OooO0o0) this.loadControl).BsUTWEAMAI(this.playerId);
        Ooooooo(this.playbackInfo.HISPj7KHQ7.OooO0oo() ? 4 : 2);
        C1999Ooooo0o ooooo0o = this.mediaSourceList;
        C2150OooO0O0 oooO0O0 = (C2150OooO0O0) this.bandwidthMeter;
        oooO0O0.getClass();
        ooooo0o.OooO0OO(oooO0O0);
        ((oOOO0O0O.o00O00O.OooOo00) this.handler).OooO0O0(2);
    }

    public final void OooOoo0() {
        ((oOOO0O0O.o00O00O.OooOo00) this.handler).DxDJysLV5r(29).Wja3o2vx62();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002c, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean OooOooO() {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.released     // Catch:{ all -> 0x0029 }
            if (r0 != 0) goto L_0x002b
            android.os.Looper r0 = r3.playbackLooper     // Catch:{ all -> 0x0029 }
            java.lang.Thread r0 = r0.getThread()     // Catch:{ all -> 0x0029 }
            boolean r0 = r0.isAlive()     // Catch:{ all -> 0x0029 }
            if (r0 != 0) goto L_0x0012
            goto L_0x002b
        L_0x0012:
            oOOO0O0O.o00O00O.OooO0O0 r0 = r3.handler     // Catch:{ all -> 0x0029 }
            oOOO0O0O.o00O00O.OooOo00 r0 = (oOOO0O0O.o00O00O.OooOo00) r0     // Catch:{ all -> 0x0029 }
            r1 = 7
            r0.OooO0O0(r1)     // Catch:{ all -> 0x0029 }
            oOOO0O0O.o00O00o0.OooOO0 r0 = new oOOO0O0O.o00O00o0.OooOO0     // Catch:{ all -> 0x0029 }
            r1 = 1
            r0.<init>(r3, r1)     // Catch:{ all -> 0x0029 }
            long r1 = r3.releaseTimeoutMs     // Catch:{ all -> 0x0029 }
            r3.o0ooOOo(r0, r1)     // Catch:{ all -> 0x0029 }
            boolean r0 = r3.released     // Catch:{ all -> 0x0029 }
            monitor-exit(r3)
            return r0
        L_0x0029:
            r0 = move-exception
            goto L_0x002e
        L_0x002b:
            monitor-exit(r3)
            r0 = 1
            return r0
        L_0x002e:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.HISPj7KHQ7.OooOooO():boolean");
    }

    public final void OooOooo() {
        try {
            Oooo00o(true, false, true, false);
            for (int i = 0; i < this.renderers.length; i++) {
                ((SJowARcXwM) this.rendererCapabilities[i]).OooO0O0();
                ((SJowARcXwM) this.renderers[i]).Oooo000();
            }
            ((C1961OooO0o0) this.loadControl).R7N8DF4OVS(this.playerId);
            Ooooooo(1);
            HandlerThread handlerThread = this.internalPlaybackThread;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            synchronized (this) {
                this.released = true;
                notifyAll();
            }
        } catch (Throwable th) {
            HandlerThread handlerThread2 = this.internalPlaybackThread;
            if (handlerThread2 != null) {
                handlerThread2.quit();
            }
            synchronized (this) {
                this.released = true;
                notifyAll();
                throw th;
            }
        }
    }

    public final void Oooo(long j) {
        long j2 = (this.playbackInfo.BsUTWEAMAI != 3 || (!this.dynamicSchedulingEnabled && o0OoOo0())) ? BUFFERING_MAXIMUM_INTERVAL_MS : 1000;
        if (this.dynamicSchedulingEnabled && o0OoOo0()) {
            for (o0OoOo0 o0oooo0 : this.renderers) {
                if (OooOOo(o0oooo0)) {
                    j2 = Math.min(j2, C1919OooOo0o.Oooo000(o0oooo0.OooO00o(this.rendererPositionUs, this.rendererPositionElapsedRealtimeUs)));
                }
            }
        }
        ((oOOO0O0O.o00O00O.OooOo00) this.handler).OooO0OO(j + j2);
    }

    public final void Oooo0() {
        C1990OoooO00 OooO0o0 = this.queue.OooO0o0();
        this.pendingPauseAtEndOfPeriod = OooO0o0 != null && OooO0o0.R7N8DF4OVS.SJowARcXwM && this.pauseAtEndOfWindow;
    }

    public final void Oooo000(int i, int i2, C2120OooooOo oooooOo) {
        this.playbackInfoUpdate.Wja3o2vx62(1);
        OooOOO0(this.mediaSourceList.OooO0oO(i, i2, oooooOo), false);
    }

    public final void Oooo00O() {
        float f = this.mediaClock.getPlaybackParameters().HISPj7KHQ7;
        C1990OoooO00 OooO0o0 = this.queue.OooO0o0();
        C1990OoooO00 OooO0o = this.queue.OooO0o();
        C2137OooOOo oooOOo = null;
        boolean z = true;
        while (OooO0o0 != null && OooO0o0.DxDJysLV5r) {
            C2137OooOOo OooO0oO = OooO0o0.OooO0oO(f, this.playbackInfo.HISPj7KHQ7);
            C2137OooOOo oooOOo2 = OooO0o0 == this.queue.OooO0o0() ? OooO0oO : oooOOo;
            C2137OooOOo OooO0O0 = OooO0o0.OooO0O0();
            if (OooO0O0 != null) {
                int length = OooO0O0.eyd3OXAZgV.length;
                C2135OooOO0o[] oooOO0oArr = OooO0oO.eyd3OXAZgV;
                if (length == oooOO0oArr.length) {
                    int i = 0;
                    while (i < oooOO0oArr.length) {
                        if (OooO0oO.HISPj7KHQ7(OooO0O0, i)) {
                            i++;
                        }
                    }
                    if (OooO0o0 == OooO0o) {
                        z = false;
                    }
                    OooO0o0 = OooO0o0.cWbN6pumKk();
                    oooOOo = oooOOo2;
                }
            }
            if (z) {
                C1990OoooO00 OooO0o02 = this.queue.OooO0o0();
                boolean OooOOO = this.queue.OooOOO(OooO0o02);
                boolean[] zArr = new boolean[this.renderers.length];
                oooOOo2.getClass();
                long Wja3o2vx62 = OooO0o02.Wja3o2vx62(oooOOo2, this.playbackInfo.OooOO0, OooOOO, zArr);
                C2000OooooO0 oooooO0 = this.playbackInfo;
                boolean z2 = (oooooO0.BsUTWEAMAI == 4 || Wja3o2vx62 == oooooO0.OooOO0) ? false : true;
                C2000OooooO0 oooooO02 = this.playbackInfo;
                C1990OoooO00 ooooO00 = OooO0o02;
                boolean[] zArr2 = zArr;
                this.playbackInfo = OooOOOo(oooooO02.Wja3o2vx62, Wja3o2vx62, oooooO02.eyd3OXAZgV, oooooO02.DxDJysLV5r, z2, 5);
                if (z2) {
                    Oooo0O0(Wja3o2vx62);
                }
                boolean[] zArr3 = new boolean[this.renderers.length];
                int i2 = 0;
                while (true) {
                    o0OoOo0[] o0oooo0Arr = this.renderers;
                    if (i2 >= o0oooo0Arr.length) {
                        break;
                    }
                    o0OoOo0 o0oooo0 = o0oooo0Arr[i2];
                    boolean OooOOo = OooOOo(o0oooo0);
                    zArr3[i2] = OooOOo;
                    C2117Ooooo0o ooooo0o = ooooO00.eyd3OXAZgV[i2];
                    if (OooOOo) {
                        SJowARcXwM sJowARcXwM = (SJowARcXwM) o0oooo0;
                        if (ooooo0o != sJowARcXwM.OooOOO()) {
                            OooO0O0(sJowARcXwM);
                        } else if (zArr2[i2]) {
                            sJowARcXwM.Oooo0(this.rendererPositionUs, false);
                            i2++;
                        }
                    }
                    i2++;
                }
                OooO0o0(zArr3, this.rendererPositionUs);
            } else {
                this.queue.OooOOO(OooO0o0);
                if (OooO0o0.DxDJysLV5r) {
                    OooO0o0.HISPj7KHQ7(OooO0oO, Math.max(OooO0o0.R7N8DF4OVS.Wja3o2vx62, OooO0o0.OooOO0(this.rendererPositionUs)));
                }
            }
            OooOO0o(true);
            if (this.playbackInfo.BsUTWEAMAI != 4) {
                OooOo00();
                o00oO0o();
                ((oOOO0O0O.o00O00O.OooOo00) this.handler).OooO0O0(2);
                return;
            }
            return;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00b1, code lost:
        if (r0 == false) goto L_0x00b3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x010d  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0112  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x011c  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x012d  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo00o(boolean r34, boolean r35, boolean r36, boolean r37) {
        /*
            r33 = this;
            r1 = r33
            oOOO0O0O.o00O00O.OooO0O0 r0 = r1.handler
            r2 = 2
            oOOO0O0O.o00O00O.OooOo00 r0 = (oOOO0O0O.o00O00O.OooOo00) r0
            r0.OooO00o(r2)
            r2 = 0
            r1.pendingRecoverableRendererError = r2
            r3 = 0
            r4 = 1
            r1.o0ooOO0(r3, r4)
            oOOO0O0O.o00O00o0.OooO0oO r0 = r1.mediaClock
            r0.R7N8DF4OVS()
            r5 = 1000000000000(0xe8d4a51000, double:4.94065645841E-312)
            r1.rendererPositionUs = r5
            oOOO0O0O.o00O00o0.o0OoOo0[] r5 = r1.renderers
            int r6 = r5.length
            r7 = r3
        L_0x0022:
            java.lang.String r8 = "ExoPlayerImplInternal"
            if (r7 >= r6) goto L_0x0037
            r0 = r5[r7]
            r1.OooO0O0(r0)     // Catch:{ ExoPlaybackException -> 0x002e, RuntimeException -> 0x002c }
            goto L_0x0034
        L_0x002c:
            r0 = move-exception
            goto L_0x002f
        L_0x002e:
            r0 = move-exception
        L_0x002f:
            java.lang.String r9 = "Disable failed."
            oOOO0O0O.o00O00O.OooO.DxDJysLV5r(r8, r9, r0)
        L_0x0034:
            int r7 = r7 + 1
            goto L_0x0022
        L_0x0037:
            if (r34 == 0) goto L_0x0058
            oOOO0O0O.o00O00o0.o0OoOo0[] r5 = r1.renderers
            int r6 = r5.length
            r7 = r3
        L_0x003d:
            if (r7 >= r6) goto L_0x0058
            r0 = r5[r7]
            java.util.Set<oOOO0O0O.o00O00o0.o0OoOo0> r9 = r1.renderersToReset
            boolean r9 = r9.remove(r0)
            if (r9 == 0) goto L_0x0055
            oOOO0O0O.o00O00o0.SJowARcXwM r0 = (oOOO0O0O.o00O00o0.SJowARcXwM) r0     // Catch:{ RuntimeException -> 0x004f }
            r0.Oooo00o()     // Catch:{ RuntimeException -> 0x004f }
            goto L_0x0055
        L_0x004f:
            r0 = move-exception
            java.lang.String r9 = "Reset failed."
            oOOO0O0O.o00O00O.OooO.DxDJysLV5r(r8, r9, r0)
        L_0x0055:
            int r7 = r7 + 1
            goto L_0x003d
        L_0x0058:
            r1.enabledRendererCount = r3
            oOOO0O0O.o00O00o0.OooooO0 r0 = r1.playbackInfo
            oOOO0O0O.o00O0OO0.OooOoO0 r5 = r0.Wja3o2vx62
            long r6 = r0.OooOO0
            oOOO0O0O.o00O00o0.OooooO0 r0 = r1.playbackInfo
            oOOO0O0O.o00O0OO0.OooOoO0 r0 = r0.Wja3o2vx62
            boolean r0 = r0.Wja3o2vx62()
            if (r0 != 0) goto L_0x0088
            oOOO0O0O.o00O00o0.OooooO0 r0 = r1.playbackInfo
            oOOO0O0O.o00O000.OoooO0O r8 = r1.period
            oOOO0O0O.o00O0OO0.OooOoO0 r9 = r0.Wja3o2vx62
            oOOO0O0O.o00O000.OoooOO0 r0 = r0.HISPj7KHQ7
            boolean r10 = r0.OooO0oo()
            if (r10 != 0) goto L_0x0088
            java.lang.Object r9 = r9.HISPj7KHQ7
            oOOO0O0O.o00O000.OoooO0O r0 = r0.SJowARcXwM(r9, r8)
            boolean r0 = r0.R7N8DF4OVS
            if (r0 == 0) goto L_0x0083
            goto L_0x0088
        L_0x0083:
            oOOO0O0O.o00O00o0.OooooO0 r0 = r1.playbackInfo
            long r8 = r0.OooOO0
            goto L_0x008c
        L_0x0088:
            oOOO0O0O.o00O00o0.OooooO0 r0 = r1.playbackInfo
            long r8 = r0.eyd3OXAZgV
        L_0x008c:
            if (r35 == 0) goto L_0x00b7
            r1.pendingInitialSeekPosition = r2
            oOOO0O0O.o00O00o0.OooooO0 r0 = r1.playbackInfo
            oOOO0O0O.o00O000.OoooOO0 r0 = r0.HISPj7KHQ7
            android.util.Pair r0 = r1.OooO0oo(r0)
            java.lang.Object r5 = r0.first
            oOOO0O0O.o00O0OO0.OooOoO0 r5 = (oOOO0O0O.o00O0OO0.C2091OooOoO0) r5
            java.lang.Object r0 = r0.second
            java.lang.Long r0 = (java.lang.Long) r0
            long r6 = r0.longValue()
            oOOO0O0O.o00O00o0.OooooO0 r0 = r1.playbackInfo
            oOOO0O0O.o00O0OO0.OooOoO0 r0 = r0.Wja3o2vx62
            boolean r0 = r5.equals(r0)
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 != 0) goto L_0x00b7
        L_0x00b3:
            r28 = r6
            r9 = r8
            goto L_0x00b9
        L_0x00b7:
            r4 = r3
            goto L_0x00b3
        L_0x00b9:
            oOOO0O0O.o00O00o0.OoooO0O r0 = r1.queue
            r0.DxDJysLV5r()
            r1.shouldContinueLoading = r3
            oOOO0O0O.o00O00o0.OooooO0 r0 = r1.playbackInfo
            oOOO0O0O.o00O000.OoooOO0 r0 = r0.HISPj7KHQ7
            if (r36 == 0) goto L_0x0100
            boolean r3 = r0 instanceof oOOO0O0O.o00O00o0.C2005OoooooO
            if (r3 == 0) goto L_0x0100
            oOOO0O0O.o00O00o0.OoooooO r0 = (oOOO0O0O.o00O00o0.C2005OoooooO) r0
            oOOO0O0O.o00O00o0.Ooooo0o r3 = r1.mediaSourceList
            oOOO0O0O.o00O0OO0.OooooOo r3 = r3.SJowARcXwM()
            oOOO0O0O.o00O00o0.OoooooO r0 = r0.OooOOo(r3)
            int r3 = r5.Wja3o2vx62
            r6 = -1
            if (r3 == r6) goto L_0x0100
            java.lang.Object r3 = r5.HISPj7KHQ7
            oOOO0O0O.o00O000.OoooO0O r6 = r1.period
            r0.SJowARcXwM(r3, r6)
            oOOO0O0O.o00O000.OoooO0O r3 = r1.period
            int r3 = r3.eyd3OXAZgV
            oOOO0O0O.o00O000.OoooO r6 = r1.window
            r7 = 0
            r0.OooO0o0(r3, r6, r7)
            boolean r3 = r6.HISPj7KHQ7()
            if (r3 == 0) goto L_0x0100
            oOOO0O0O.o00O0OO0.OooOoO0 r3 = new oOOO0O0O.o00O0OO0.OooOoO0
            java.lang.Object r6 = r5.HISPj7KHQ7
            long r7 = r5.DxDJysLV5r
            r3.<init>(r6, r7)
            r7 = r0
            r19 = r3
            goto L_0x0103
        L_0x0100:
            r7 = r0
            r19 = r5
        L_0x0103:
            oOOO0O0O.o00O00o0.OooooO0 r0 = new oOOO0O0O.o00O00o0.OooooO0
            oOOO0O0O.o00O00o0.OooooO0 r3 = r1.playbackInfo
            int r13 = r3.BsUTWEAMAI
            if (r37 == 0) goto L_0x010d
        L_0x010b:
            r14 = r2
            goto L_0x0110
        L_0x010d:
            androidx.media3.exoplayer.ExoPlaybackException r2 = r3.R7N8DF4OVS
            goto L_0x010b
        L_0x0110:
            if (r4 == 0) goto L_0x0117
            oOOO0O0O.o00O0OO0.o00ooo r2 = oOOO0O0O.o00O0OO0.C2126o00ooo.Wja3o2vx62
        L_0x0114:
            r16 = r2
            goto L_0x011a
        L_0x0117:
            oOOO0O0O.o00O0OO0.o00ooo r2 = r3.SJowARcXwM
            goto L_0x0114
        L_0x011a:
            if (r4 == 0) goto L_0x0121
            oOOO0O0O.o00O0OOo.OooOOo r2 = r1.emptyTrackSelectorResult
        L_0x011e:
            r17 = r2
            goto L_0x0124
        L_0x0121:
            oOOO0O0O.o00O0OOo.OooOOo r2 = r3.OyIbF7L6XB
            goto L_0x011e
        L_0x0124:
            if (r4 == 0) goto L_0x012d
            com.google.common.collect.ImmutableList r2 = com.google.common.collect.ImmutableList.of()
        L_0x012a:
            r18 = r2
            goto L_0x0130
        L_0x012d:
            java.util.List r2 = r3.OooO00o
            goto L_0x012a
        L_0x0130:
            oOOO0O0O.o00O00o0.OooooO0 r2 = r1.playbackInfo
            boolean r3 = r2.OooO0OO
            r20 = r3
            int r3 = r2.OooO0Oo
            r21 = r3
            int r3 = r2.OooO0o0
            r22 = r3
            oOOO0O0O.o00O000.Oooo00o r2 = r2.OooO0o
            r23 = r2
            r15 = 0
            r26 = 0
            r30 = 0
            r32 = 0
            r6 = r0
            r8 = r19
            r11 = r28
            r24 = r28
            r6.<init>(r7, r8, r9, r11, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r26, r28, r30, r32)
            r1.playbackInfo = r0
            if (r36 == 0) goto L_0x0161
            oOOO0O0O.o00O00o0.OoooO0O r0 = r1.queue
            r0.OooOOO0()
            oOOO0O0O.o00O00o0.Ooooo0o r0 = r1.mediaSourceList
            r0.OooO0o0()
        L_0x0161:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.HISPj7KHQ7.Oooo00o(boolean, boolean, boolean, boolean):void");
    }

    public final void Oooo0O0(long j) {
        C1990OoooO00 OooO0o0 = this.queue.OooO0o0();
        long OooOO0O = OooO0o0 == null ? j + 1000000000000L : OooO0o0.OooOO0O(j);
        this.rendererPositionUs = OooOO0O;
        this.mediaClock.eyd3OXAZgV(OooOO0O);
        for (o0OoOo0 o0oooo0 : this.renderers) {
            if (OooOOo(o0oooo0)) {
                ((SJowARcXwM) o0oooo0).Oooo0(this.rendererPositionUs, false);
            }
        }
        for (C1990OoooO00 OooO0o02 = this.queue.OooO0o0(); OooO0o02 != null; OooO0o02 = OooO0o02.cWbN6pumKk()) {
            for (C2135OooOO0o oooOO0o : OooO0o02.OooO0O0().eyd3OXAZgV) {
                if (oooOO0o != null) {
                    oooOO0o.HISPj7KHQ7();
                }
            }
        }
    }

    public final void Oooo0o(C1898OoooOO0 ooooOO0, C1898OoooOO0 ooooOO02) {
        if (!ooooOO0.OooO0oo() || !ooooOO02.OooO0oo()) {
            for (int size = this.pendingMessages.size() - 1; size >= 0; size--) {
                if (!Oooo0o0(this.pendingMessages.get(size), ooooOO0, ooooOO02, this.repeatMode, this.shuffleModeEnabled, this.window, this.period)) {
                    this.pendingMessages.get(size).o0000OO0.OooO0O0(false);
                    this.pendingMessages.remove(size);
                }
            }
            Collections.sort(this.pendingMessages);
        }
    }

    public final long OoooO(C2091OooOoO0 oooOoO0, long j, boolean z, boolean z2) {
        o00o0O();
        o0ooOO0(false, true);
        if (z2 || this.playbackInfo.BsUTWEAMAI == 3) {
            Ooooooo(2);
        }
        C1990OoooO00 OooO0o0 = this.queue.OooO0o0();
        C1990OoooO00 ooooO00 = OooO0o0;
        while (ooooO00 != null && !oooOoO0.equals(ooooO00.R7N8DF4OVS.HISPj7KHQ7)) {
            ooooO00 = ooooO00.cWbN6pumKk();
        }
        if (z || OooO0o0 != ooooO00 || (ooooO00 != null && ooooO00.OooOO0O(j) < 0)) {
            for (o0OoOo0 OooO0O0 : this.renderers) {
                OooO0O0(OooO0O0);
            }
            if (ooooO00 != null) {
                while (this.queue.OooO0o0() != ooooO00) {
                    this.queue.Wja3o2vx62();
                }
                this.queue.OooOOO(ooooO00);
                ooooO00.OooO(1000000000000L);
                OooO0Oo();
            }
        }
        if (ooooO00 != null) {
            this.queue.OooOOO(ooooO00);
            if (!ooooO00.DxDJysLV5r) {
                ooooO00.R7N8DF4OVS = ooooO00.R7N8DF4OVS.Wja3o2vx62(j);
            } else if (ooooO00.BsUTWEAMAI) {
                C2089OooOo0o oooOo0o = ooooO00.HISPj7KHQ7;
                j = oooOo0o.seekToUs(j);
                oooOo0o.discardBuffer(j - this.backBufferDurationUs, this.retainBackBufferFromKeyframe);
            }
            Oooo0O0(j);
            OooOo00();
        } else {
            this.queue.DxDJysLV5r();
            Oooo0O0(j);
        }
        OooOO0o(false);
        ((oOOO0O0O.o00O00O.OooOo00) this.handler).OooO0O0(2);
        return j;
    }

    public final void OoooO0(boolean z) {
        C2091OooOoO0 oooOoO0 = this.queue.OooO0o0().R7N8DF4OVS.HISPj7KHQ7;
        long OoooO = OoooO(oooOoO0, this.playbackInfo.OooOO0, true, false);
        if (OoooO != this.playbackInfo.OooOO0) {
            C2000OooooO0 oooooO0 = this.playbackInfo;
            this.playbackInfo = OooOOOo(oooOoO0, OoooO, oooooO0.eyd3OXAZgV, oooooO0.DxDJysLV5r, z, 5);
        }
    }

    public final void OoooO00(C1898OoooOO0 ooooOO0, int i, long j) {
        ((oOOO0O0O.o00O00O.OooOo00) this.handler).R7N8DF4OVS(3, new C1981Oooo00o(ooooOO0, i, j)).Wja3o2vx62();
    }

    public final void OoooO0O(C1981Oooo00o oooo00o) {
        long j;
        long j2;
        boolean z;
        C2091OooOoO0 oooOoO0;
        long j3;
        long j4;
        long j5;
        C2000OooooO0 oooooO0;
        int i;
        C1981Oooo00o oooo00o2 = oooo00o;
        boolean z2 = true;
        this.playbackInfoUpdate.Wja3o2vx62(1);
        Pair Oooo0oO = Oooo0oO(this.playbackInfo.HISPj7KHQ7, oooo00o, true, this.repeatMode, this.shuffleModeEnabled, this.window, this.period);
        if (Oooo0oO == null) {
            Pair OooO0oo = OooO0oo(this.playbackInfo.HISPj7KHQ7);
            oooOoO0 = (C2091OooOoO0) OooO0oo.first;
            long longValue = ((Long) OooO0oo.second).longValue();
            z = !this.playbackInfo.HISPj7KHQ7.OooO0oo();
            j = longValue;
            j2 = -9223372036854775807L;
        } else {
            Object obj = Oooo0oO.first;
            long longValue2 = ((Long) Oooo0oO.second).longValue();
            long j6 = oooo00o2.eyd3OXAZgV == C.TIME_UNSET ? -9223372036854775807L : longValue2;
            C2091OooOoO0 OooOOOo = this.queue.OooOOOo(this.playbackInfo.HISPj7KHQ7, obj, longValue2);
            if (OooOOOo.Wja3o2vx62()) {
                this.playbackInfo.HISPj7KHQ7.SJowARcXwM(OooOOOo.HISPj7KHQ7, this.period);
                j = this.period.OooO00o(OooOOOo.Wja3o2vx62) == OooOOOo.eyd3OXAZgV ? this.period.cWbN6pumKk() : 0;
                j2 = j6;
                oooOoO0 = OooOOOo;
                z = true;
            } else {
                j = longValue2;
                j2 = j6;
                z = oooo00o2.eyd3OXAZgV == C.TIME_UNSET;
                oooOoO0 = OooOOOo;
            }
        }
        try {
            if (this.playbackInfo.HISPj7KHQ7.OooO0oo()) {
                this.pendingInitialSeekPosition = oooo00o2;
            } else if (Oooo0oO == null) {
                if (this.playbackInfo.BsUTWEAMAI != 1) {
                    Ooooooo(4);
                }
                Oooo00o(false, true, false, true);
            } else {
                if (oooOoO0.equals(this.playbackInfo.Wja3o2vx62)) {
                    C1990OoooO00 OooO0o0 = this.queue.OooO0o0();
                    long R7N8DF4OVS = (OooO0o0 == null || !OooO0o0.DxDJysLV5r || j == 0) ? j : OooO0o0.HISPj7KHQ7.R7N8DF4OVS(j, this.seekParameters);
                    if (C1919OooOo0o.Oooo000(R7N8DF4OVS) == C1919OooOo0o.Oooo000(this.playbackInfo.OooOO0) && ((i = oooooO0.BsUTWEAMAI) == 2 || i == 3)) {
                        long j7 = (oooooO0 = this.playbackInfo).OooOO0;
                        this.playbackInfo = OooOOOo(oooOoO0, j7, j2, j7, z, 2);
                        return;
                    }
                    j5 = R7N8DF4OVS;
                } else {
                    j5 = j;
                }
                long OoooO = OoooO(oooOoO0, j5, this.queue.OooO0o0() != this.queue.OooO0o(), this.playbackInfo.BsUTWEAMAI == 4);
                if (j == OoooO) {
                    z2 = false;
                }
                z |= z2;
                try {
                    C2000OooooO0 oooooO02 = this.playbackInfo;
                    C1898OoooOO0 ooooOO0 = oooooO02.HISPj7KHQ7;
                    o00oO0O(ooooOO0, oooOoO0, ooooOO0, oooooO02.Wja3o2vx62, j2, true);
                    j4 = OoooO;
                    this.playbackInfo = OooOOOo(oooOoO0, j4, j2, j4, z, 2);
                } catch (Throwable th) {
                    th = th;
                    j3 = OoooO;
                    this.playbackInfo = OooOOOo(oooOoO0, j3, j2, j3, z, 2);
                    throw th;
                }
            }
            j4 = j;
            this.playbackInfo = OooOOOo(oooOoO0, j4, j2, j4, z, 2);
        } catch (Throwable th2) {
            th = th2;
            j3 = j;
            this.playbackInfo = OooOOOo(oooOoO0, j3, j2, j3, z, 2);
            throw th;
        }
    }

    public final synchronized void OoooOO0(C2004Oooooo0 oooooo0) {
        if (!this.released) {
            if (this.playbackLooper.getThread().isAlive()) {
                ((oOOO0O0O.o00O00O.OooOo00) this.handler).R7N8DF4OVS(14, oooooo0).Wja3o2vx62();
                return;
            }
        }
        oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(TAG, "Ignoring messages sent after release.");
        oooooo0.OooO0O0(false);
    }

    public final void OoooOOO(C2004Oooooo0 oooooo0) {
        if (oooooo0.eyd3OXAZgV() == this.playbackLooper) {
            OooO00o(oooooo0);
            int i = this.playbackInfo.BsUTWEAMAI;
            if (i == 3 || i == 2) {
                ((oOOO0O0O.o00O00O.OooOo00) this.handler).OooO0O0(2);
                return;
            }
            return;
        }
        ((oOOO0O0O.o00O00O.OooOo00) this.handler).R7N8DF4OVS(15, oooooo0).Wja3o2vx62();
    }

    public final void OoooOOo(C2004Oooooo0 oooooo0) {
        Looper eyd3OXAZgV = oooooo0.eyd3OXAZgV();
        if (!eyd3OXAZgV.getThread().isAlive()) {
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS("TAG", "Trying to send message on a dead thread.");
            oooooo0.OooO0O0(false);
            return;
        }
        ((C1914OooOOo) this.clock).HISPj7KHQ7(eyd3OXAZgV, (Handler.Callback) null).SJowARcXwM(new com.facebook.HISPj7KHQ7(19, this, oooooo0));
    }

    public final void OoooOo0(boolean z, AtomicBoolean atomicBoolean) {
        if (this.foregroundMode != z) {
            this.foregroundMode = z;
            if (!z) {
                for (o0OoOo0 o0oooo0 : this.renderers) {
                    if (!OooOOo(o0oooo0) && this.renderersToReset.remove(o0oooo0)) {
                        ((SJowARcXwM) o0oooo0).Oooo00o();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void OoooOoO(C1975OooOoo oooOoo) {
        this.playbackInfoUpdate.Wja3o2vx62(1);
        if (oooOoo.windowIndex != -1) {
            this.pendingInitialSeekPosition = new C1981Oooo00o(new C2005OoooooO(oooOoo.mediaSourceHolders, oooOoo.shuffleOrder), oooOoo.windowIndex, oooOoo.positionUs);
        }
        OooOOO0(this.mediaSourceList.OooO(oooOoo.mediaSourceHolders, oooOoo.shuffleOrder), false);
    }

    public final void OoooOoo(int i, long j, ArrayList arrayList, C2120OooooOo oooooOo) {
        ((oOOO0O0O.o00O00O.OooOo00) this.handler).R7N8DF4OVS(17, new C1975OooOoo(i, j, arrayList, oooooOo)).Wja3o2vx62();
    }

    public final void Ooooo00(boolean z) {
        this.pauseAtEndOfWindow = z;
        Oooo0();
        if (this.pendingPauseAtEndOfPeriod && this.queue.OooO0o() != this.queue.OooO0o0()) {
            OoooO0(true);
            OooOO0o(false);
        }
    }

    public final void Ooooo0o(int i, int i2, boolean z) {
        ((oOOO0O0O.o00O00O.OooOo00) this.handler).BsUTWEAMAI(z ? 1 : 0, i | (i2 << 4)).Wja3o2vx62();
    }

    public final void OooooO0(int i, int i2, boolean z, boolean z2) {
        this.playbackInfoUpdate.Wja3o2vx62(z2 ? 1 : 0);
        this.playbackInfo = this.playbackInfo.DxDJysLV5r(i2, i, z);
        o0ooOO0(false, false);
        for (C1990OoooO00 OooO0o0 = this.queue.OooO0o0(); OooO0o0 != null; OooO0o0 = OooO0o0.cWbN6pumKk()) {
            for (C2135OooOO0o oooOO0o : OooO0o0.OooO0O0().eyd3OXAZgV) {
                if (oooOO0o != null) {
                    oooOO0o.Wja3o2vx62(z);
                }
            }
        }
        if (!o0OoOo0()) {
            o00o0O();
            o00oO0o();
            return;
        }
        int i3 = this.playbackInfo.BsUTWEAMAI;
        if (i3 == 3) {
            this.mediaClock.BsUTWEAMAI();
            o00O0O();
            ((oOOO0O0O.o00O00O.OooOo00) this.handler).OooO0O0(2);
        } else if (i3 == 2) {
            ((oOOO0O0O.o00O00O.OooOo00) this.handler).OooO0O0(2);
        }
    }

    public final void OooooOO(C1887Oooo00o oooo00o) {
        ((oOOO0O0O.o00O00O.OooOo00) this.handler).OooO00o(16);
        this.mediaClock.OyIbF7L6XB(oooo00o);
        C1887Oooo00o playbackParameters = this.mediaClock.getPlaybackParameters();
        OooOOOO(playbackParameters, playbackParameters.HISPj7KHQ7, true, true);
    }

    public final void OooooOo(OooOOO oooOOO) {
        this.preloadConfiguration = oooOOO;
        C1991OoooO0O ooooO0O = this.queue;
        C1898OoooOO0 ooooOO0 = this.playbackInfo.HISPj7KHQ7;
        ooooO0O.OooOo00(oooOOO);
    }

    public final void Oooooo(boolean z) {
        this.shuffleModeEnabled = z;
        if (!this.queue.OooOo0o(this.playbackInfo.HISPj7KHQ7, z)) {
            OoooO0(true);
        }
        OooOO0o(false);
    }

    public final void Oooooo0(int i) {
        this.repeatMode = i;
        if (!this.queue.OooOo0O(this.playbackInfo.HISPj7KHQ7, i)) {
            OoooO0(true);
        }
        OooOO0o(false);
    }

    public final void OoooooO(C2120OooooOo oooooOo) {
        this.playbackInfoUpdate.Wja3o2vx62(1);
        OooOOO0(this.mediaSourceList.OooOO0(oooooOo), false);
    }

    public final void Ooooooo(int i) {
        C2000OooooO0 oooooO0 = this.playbackInfo;
        if (oooooO0.BsUTWEAMAI != i) {
            if (i != 2) {
                this.playbackMaybeBecameStuckAtMs = C.TIME_UNSET;
            }
            this.playbackInfo = oooooO0.R7N8DF4OVS(i);
        }
    }

    public final void OyIbF7L6XB(C1975OooOoo oooOoo, int i) {
        this.playbackInfoUpdate.Wja3o2vx62(1);
        C1999Ooooo0o ooooo0o = this.mediaSourceList;
        if (i == -1) {
            i = ooooo0o.OyIbF7L6XB();
        }
        OooOOO0(ooooo0o.DxDJysLV5r(i, oooOoo.mediaSourceHolders, oooOoo.shuffleOrder), false);
    }

    public final void eyd3OXAZgV(C2089OooOo0o oooOo0o) {
        ((oOOO0O0O.o00O00O.OooOo00) this.handler).R7N8DF4OVS(8, oooOo0o).Wja3o2vx62();
    }

    public final boolean handleMessage(Message message) {
        int i;
        C1990OoooO00 OooO0o;
        int i2;
        Message message2 = message;
        int i3 = 1000;
        try {
            switch (message2.what) {
                case 1:
                    boolean z = message2.arg1 != 0;
                    int i4 = message2.arg2;
                    OooooO0(i4 >> 4, i4 & 15, z, true);
                    break;
                case 2:
                    OooO0OO();
                    break;
                case 3:
                    OoooO0O((C1981Oooo00o) message2.obj);
                    break;
                case 4:
                    OooooOO((C1887Oooo00o) message2.obj);
                    break;
                case 5:
                    this.seekParameters = (o00Ooo) message2.obj;
                    break;
                case 6:
                    o00Ooo(false, true);
                    break;
                case 7:
                    OooOooo();
                    return true;
                case 8:
                    OooOOO((C2089OooOo0o) message2.obj);
                    break;
                case 9:
                    OooOO0((C2089OooOo0o) message2.obj);
                    break;
                case 10:
                    Oooo00O();
                    break;
                case 11:
                    Oooooo0(message2.arg1);
                    break;
                case 12:
                    Oooooo(message2.arg1 != 0);
                    break;
                case 13:
                    OoooOo0(message2.arg1 != 0, (AtomicBoolean) message2.obj);
                    break;
                case 14:
                    o000oOoO((C2004Oooooo0) message2.obj);
                    break;
                case 15:
                    OoooOOo((C2004Oooooo0) message2.obj);
                    break;
                case 16:
                    C1887Oooo00o oooo00o = (C1887Oooo00o) message2.obj;
                    OooOOOO(oooo00o, oooo00o.HISPj7KHQ7, true, false);
                    break;
                case 17:
                    OoooOoO((C1975OooOoo) message2.obj);
                    break;
                case 18:
                    OyIbF7L6XB((C1975OooOoo) message2.obj, message2.arg1);
                    break;
                case 19:
                    C2371HISPj7KHQ7.OooOo00(message2.obj);
                    OooOo0o();
                    throw null;
                case 20:
                    Oooo000(message2.arg1, message2.arg2, (C2120OooooOo) message2.obj);
                    break;
                case 21:
                    OoooooO((C2120OooooOo) message2.obj);
                    break;
                case 22:
                    OooOo0O();
                    break;
                case 23:
                    Ooooo00(message2.arg1 != 0);
                    break;
                case 25:
                    Oooo00O();
                    OoooO0(true);
                    break;
                case 26:
                    Oooo00O();
                    OoooO0(true);
                    break;
                case 27:
                    oo000o(message2.arg1, message2.arg2, (List) message2.obj);
                    break;
                case 28:
                    OooooOo((OooOOO) message2.obj);
                    break;
                case 29:
                    OooOoo();
                    break;
                default:
                    return false;
            }
        } catch (ExoPlaybackException e) {
            ExoPlaybackException exoPlaybackException = e;
            if (exoPlaybackException.type == 1 && (OooO0o = this.queue.OooO0o()) != null) {
                exoPlaybackException = exoPlaybackException.copyWithMediaPeriodId(OooO0o.R7N8DF4OVS.HISPj7KHQ7);
            }
            if (!exoPlaybackException.isRecoverable || !(this.pendingRecoverableRendererError == null || (i = exoPlaybackException.errorCode) == 5004 || i == 5003)) {
                ExoPlaybackException exoPlaybackException2 = this.pendingRecoverableRendererError;
                if (exoPlaybackException2 != null) {
                    exoPlaybackException2.addSuppressed(exoPlaybackException);
                    exoPlaybackException = this.pendingRecoverableRendererError;
                }
                ExoPlaybackException exoPlaybackException3 = exoPlaybackException;
                oOOO0O0O.o00O00O.OooO.DxDJysLV5r(TAG, "Playback error", exoPlaybackException3);
                if (exoPlaybackException3.type == 1 && this.queue.OooO0o0() != this.queue.OooO0o()) {
                    while (this.queue.OooO0o0() != this.queue.OooO0o()) {
                        this.queue.Wja3o2vx62();
                    }
                    C1990OoooO00 OooO0o0 = this.queue.OooO0o0();
                    OooO0o0.getClass();
                    OooOo0();
                    C1989OoooO0 ooooO0 = OooO0o0.R7N8DF4OVS;
                    C2091OooOoO0 oooOoO0 = ooooO0.HISPj7KHQ7;
                    long j = ooooO0.Wja3o2vx62;
                    this.playbackInfo = OooOOOo(oooOoO0, j, ooooO0.eyd3OXAZgV, j, true, 0);
                }
                o00Ooo(true, false);
                this.playbackInfo = this.playbackInfo.BsUTWEAMAI(exoPlaybackException3);
            } else {
                oOOO0O0O.o00O00O.OooO.cWbN6pumKk(TAG, "Recoverable renderer error", exoPlaybackException);
                ExoPlaybackException exoPlaybackException4 = this.pendingRecoverableRendererError;
                if (exoPlaybackException4 != null) {
                    exoPlaybackException4.addSuppressed(exoPlaybackException);
                    exoPlaybackException = this.pendingRecoverableRendererError;
                } else {
                    this.pendingRecoverableRendererError = exoPlaybackException;
                }
                oOOO0O0O.o00O00O.OooOo00 oooOo00 = (oOOO0O0O.o00O00O.OooOo00) this.handler;
                oooOo00.OooO0Oo(oooOo00.R7N8DF4OVS(25, exoPlaybackException));
            }
        } catch (DrmSession$DrmSessionException e2) {
            DrmSession$DrmSessionException drmSession$DrmSessionException = e2;
            OooOO0O(drmSession$DrmSessionException, drmSession$DrmSessionException.errorCode);
        } catch (ParserException e3) {
            ParserException parserException = e3;
            int i5 = parserException.dataType;
            if (i5 == 1) {
                i2 = parserException.contentIsMalformed ? 3001 : 3003;
            } else {
                if (i5 == 4) {
                    i2 = parserException.contentIsMalformed ? 3002 : 3004;
                }
                OooOO0O(parserException, i3);
            }
            i3 = i2;
            OooOO0O(parserException, i3);
        } catch (DataSourceException e4) {
            DataSourceException dataSourceException = e4;
            OooOO0O(dataSourceException, dataSourceException.reason);
        } catch (BehindLiveWindowException e5) {
            OooOO0O(e5, 1002);
        } catch (IOException e6) {
            OooOO0O(e6, 2000);
        } catch (RuntimeException e7) {
            RuntimeException runtimeException = e7;
            if ((runtimeException instanceof IllegalStateException) || (runtimeException instanceof IllegalArgumentException)) {
                i3 = 1004;
            }
            ExoPlaybackException createForUnexpected = ExoPlaybackException.createForUnexpected(runtimeException, i3);
            oOOO0O0O.o00O00O.OooO.DxDJysLV5r(TAG, "Playback error", createForUnexpected);
            o00Ooo(true, false);
            this.playbackInfo = this.playbackInfo.BsUTWEAMAI(createForUnexpected);
        }
        OooOo0();
        return true;
    }

    public final void o000oOoO(C2004Oooooo0 oooooo0) {
        if (oooooo0.R7N8DF4OVS() == C.TIME_UNSET) {
            OoooOOO(oooooo0);
        } else if (this.playbackInfo.HISPj7KHQ7.OooO0oo()) {
            this.pendingMessages.add(new C1977OooOooO(oooooo0));
        } else {
            C1977OooOooO oooOooO = new C1977OooOooO(oooooo0);
            C1898OoooOO0 ooooOO0 = this.playbackInfo.HISPj7KHQ7;
            if (Oooo0o0(oooOooO, ooooOO0, ooooOO0, this.repeatMode, this.shuffleModeEnabled, this.window, this.period)) {
                this.pendingMessages.add(oooOooO);
                Collections.sort(this.pendingMessages);
                return;
            }
            oooooo0.OooO0O0(false);
        }
    }

    public final void o00O0O() {
        C1990OoooO00 OooO0o0 = this.queue.OooO0o0();
        if (OooO0o0 != null) {
            C2137OooOOo OooO0O0 = OooO0o0.OooO0O0();
            for (int i = 0; i < this.renderers.length; i++) {
                if (OooO0O0.Wja3o2vx62(i) && ((SJowARcXwM) this.renderers[i]).OooOOO0() == 1) {
                    ((SJowARcXwM) this.renderers[i]).Oooo0oO();
                }
            }
        }
    }

    public final void o00Oo0() {
        ((oOOO0O0O.o00O00O.OooOo00) this.handler).DxDJysLV5r(6).Wja3o2vx62();
    }

    public final void o00Ooo(boolean z, boolean z2) {
        Oooo00o(z || !this.foregroundMode, false, true, false);
        this.playbackInfoUpdate.Wja3o2vx62(z2 ? 1 : 0);
        ((C1961OooO0o0) this.loadControl).SJowARcXwM(this.playerId);
        Ooooooo(1);
    }

    public final void o00o0O() {
        this.mediaClock.R7N8DF4OVS();
        for (o0OoOo0 o0oooo0 : this.renderers) {
            if (OooOOo(o0oooo0)) {
                SJowARcXwM sJowARcXwM = (SJowARcXwM) o0oooo0;
                if (sJowARcXwM.OooOOO0() == 2) {
                    sJowARcXwM.Oooo0oo();
                }
            }
        }
    }

    public final void o00oO0O(C1898OoooOO0 ooooOO0, C2091OooOoO0 oooOoO0, C1898OoooOO0 ooooOO02, C2091OooOoO0 oooOoO02, long j, boolean z) {
        if (!ooOO(ooooOO0, oooOoO0)) {
            C1887Oooo00o oooo00o = oooOoO0.Wja3o2vx62() ? C1887Oooo00o.eyd3OXAZgV : this.playbackInfo.OooO0o;
            if (!this.mediaClock.getPlaybackParameters().equals(oooo00o)) {
                ((oOOO0O0O.o00O00O.OooOo00) this.handler).OooO00o(16);
                this.mediaClock.OyIbF7L6XB(oooo00o);
                OooOOOO(this.playbackInfo.OooO0o, oooo00o.HISPj7KHQ7, false, false);
                return;
            }
            return;
        }
        C1897OoooO0O ooooO0O = this.period;
        Object obj = oooOoO0.HISPj7KHQ7;
        ooooOO0.OooO0o(ooooOO0.SJowARcXwM(obj, ooooO0O).eyd3OXAZgV, this.window);
        ((OooO0OO) this.livePlaybackSpeedControl).BsUTWEAMAI(this.window.OooO00o);
        if (j != C.TIME_UNSET) {
            ((OooO0OO) this.livePlaybackSpeedControl).R7N8DF4OVS(OooO0o(ooooOO0, obj, j));
            return;
        }
        if (!C1919OooOo0o.HISPj7KHQ7(!ooooOO02.OooO0oo() ? ooooOO02.OooO0o0(ooooOO02.SJowARcXwM(oooOoO02.HISPj7KHQ7, this.period).eyd3OXAZgV, this.window, 0).HISPj7KHQ7 : null, this.window.HISPj7KHQ7) || z) {
            ((OooO0OO) this.livePlaybackSpeedControl).R7N8DF4OVS(C.TIME_UNSET);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:116:0x00e4 A[EDGE_INSN: B:116:0x00e4->B:44:0x00e4 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x010c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o00oO0o() {
        /*
            r16 = this;
            r11 = r16
            oOOO0O0O.o00O00o0.OoooO0O r0 = r11.queue
            oOOO0O0O.o00O00o0.OoooO00 r0 = r0.OooO0o0()
            if (r0 != 0) goto L_0x000b
            return
        L_0x000b:
            boolean r1 = r0.DxDJysLV5r
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 == 0) goto L_0x001c
            oOOO0O0O.o00O0OO0.OooOo0o r1 = r0.HISPj7KHQ7
            long r4 = r1.readDiscontinuity()
            r7 = r4
            goto L_0x001d
        L_0x001c:
            r7 = r2
        L_0x001d:
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r12 = 0
            if (r1 == 0) goto L_0x0051
            boolean r1 = r0.OooO0Oo()
            if (r1 != 0) goto L_0x0033
            oOOO0O0O.o00O00o0.OoooO0O r1 = r11.queue
            r1.OooOOO(r0)
            r11.OooOO0o(r12)
            r16.OooOo00()
        L_0x0033:
            r11.Oooo0O0(r7)
            oOOO0O0O.o00O00o0.OooooO0 r0 = r11.playbackInfo
            long r0 = r0.OooOO0
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x018a
            oOOO0O0O.o00O00o0.OooooO0 r0 = r11.playbackInfo
            oOOO0O0O.o00O0OO0.OooOoO0 r2 = r0.Wja3o2vx62
            long r5 = r0.eyd3OXAZgV
            r9 = 1
            r10 = 5
            r1 = r16
            r3 = r7
            oOOO0O0O.o00O00o0.OooooO0 r0 = r1.OooOOOo(r2, r3, r5, r7, r9, r10)
            r11.playbackInfo = r0
            goto L_0x018a
        L_0x0051:
            oOOO0O0O.o00O00o0.OooO0oO r1 = r11.mediaClock
            oOOO0O0O.o00O00o0.OoooO0O r2 = r11.queue
            oOOO0O0O.o00O00o0.OoooO00 r2 = r2.OooO0o()
            r3 = 1
            if (r0 == r2) goto L_0x005e
            r2 = r3
            goto L_0x005f
        L_0x005e:
            r2 = r12
        L_0x005f:
            long r1 = r1.cWbN6pumKk(r2)
            r11.rendererPositionUs = r1
            long r7 = r0.OooOO0(r1)
            oOOO0O0O.o00O00o0.OooooO0 r0 = r11.playbackInfo
            long r0 = r0.OooOO0
            java.util.ArrayList<oOOO0O0O.o00O00o0.OooOooO> r2 = r11.pendingMessages
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x0161
            oOOO0O0O.o00O00o0.OooooO0 r2 = r11.playbackInfo
            oOOO0O0O.o00O0OO0.OooOoO0 r2 = r2.Wja3o2vx62
            boolean r2 = r2.Wja3o2vx62()
            if (r2 == 0) goto L_0x0081
            goto L_0x0161
        L_0x0081:
            boolean r2 = r11.deliverPendingMessageAtStartPositionRequired
            if (r2 == 0) goto L_0x008a
            r4 = 1
            long r0 = r0 - r4
            r11.deliverPendingMessageAtStartPositionRequired = r12
        L_0x008a:
            oOOO0O0O.o00O00o0.OooooO0 r2 = r11.playbackInfo
            oOOO0O0O.o00O000.OoooOO0 r4 = r2.HISPj7KHQ7
            oOOO0O0O.o00O0OO0.OooOoO0 r2 = r2.Wja3o2vx62
            java.lang.Object r2 = r2.HISPj7KHQ7
            int r2 = r4.Wja3o2vx62(r2)
            int r4 = r11.nextPendingMessageIndexHint
            java.util.ArrayList<oOOO0O0O.o00O00o0.OooOooO> r5 = r11.pendingMessages
            int r5 = r5.size()
            int r4 = java.lang.Math.min(r4, r5)
            r5 = 0
            if (r4 <= 0) goto L_0x00b0
            java.util.ArrayList<oOOO0O0O.o00O00o0.OooOooO> r6 = r11.pendingMessages
            int r9 = r4 + -1
            java.lang.Object r6 = r6.get(r9)
            oOOO0O0O.o00O00o0.OooOooO r6 = (oOOO0O0O.o00O00o0.C1977OooOooO) r6
            goto L_0x00b1
        L_0x00b0:
            r6 = r5
        L_0x00b1:
            if (r6 == 0) goto L_0x00d3
            int r9 = r6.o0000OO
            if (r9 > r2) goto L_0x00bf
            if (r9 != r2) goto L_0x00d3
            long r9 = r6.o0000OOO
            int r6 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r6 <= 0) goto L_0x00d3
        L_0x00bf:
            int r6 = r4 + -1
            if (r6 <= 0) goto L_0x00ce
            java.util.ArrayList<oOOO0O0O.o00O00o0.OooOooO> r9 = r11.pendingMessages
            int r4 = r4 + -2
            java.lang.Object r4 = r9.get(r4)
            oOOO0O0O.o00O00o0.OooOooO r4 = (oOOO0O0O.o00O00o0.C1977OooOooO) r4
            goto L_0x00cf
        L_0x00ce:
            r4 = r5
        L_0x00cf:
            r15 = r6
            r6 = r4
            r4 = r15
            goto L_0x00b1
        L_0x00d3:
            java.util.ArrayList<oOOO0O0O.o00O00o0.OooOooO> r6 = r11.pendingMessages
            int r6 = r6.size()
            if (r4 >= r6) goto L_0x00e4
            java.util.ArrayList<oOOO0O0O.o00O00o0.OooOooO> r6 = r11.pendingMessages
            java.lang.Object r6 = r6.get(r4)
            oOOO0O0O.o00O00o0.OooOooO r6 = (oOOO0O0O.o00O00o0.C1977OooOooO) r6
            goto L_0x00e5
        L_0x00e4:
            r6 = r5
        L_0x00e5:
            if (r6 == 0) goto L_0x010a
            java.lang.Object r9 = r6.o0000OOo
            if (r9 == 0) goto L_0x010a
            int r9 = r6.o0000OO
            if (r9 < r2) goto L_0x00f7
            if (r9 != r2) goto L_0x010a
            long r9 = r6.o0000OOO
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 > 0) goto L_0x010a
        L_0x00f7:
            int r4 = r4 + 1
            java.util.ArrayList<oOOO0O0O.o00O00o0.OooOooO> r6 = r11.pendingMessages
            int r6 = r6.size()
            if (r4 >= r6) goto L_0x00e4
            java.util.ArrayList<oOOO0O0O.o00O00o0.OooOooO> r6 = r11.pendingMessages
            java.lang.Object r6 = r6.get(r4)
            oOOO0O0O.o00O00o0.OooOooO r6 = (oOOO0O0O.o00O00o0.C1977OooOooO) r6
            goto L_0x00e5
        L_0x010a:
            if (r6 == 0) goto L_0x015f
            oOOO0O0O.o00O00o0.Oooooo0 r9 = r6.o0000OO0
            java.lang.Object r10 = r6.o0000OOo
            if (r10 == 0) goto L_0x015f
            int r10 = r6.o0000OO
            if (r10 != r2) goto L_0x015f
            long r13 = r6.o0000OOO
            int r6 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r6 <= 0) goto L_0x015f
            int r6 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r6 > 0) goto L_0x015f
            r11.OoooOOO(r9)     // Catch:{ all -> 0x014b }
            boolean r6 = r9.Wja3o2vx62()
            if (r6 != 0) goto L_0x0133
            boolean r6 = r9.OooO00o()
            if (r6 == 0) goto L_0x0130
            goto L_0x0133
        L_0x0130:
            int r4 = r4 + 1
            goto L_0x0138
        L_0x0133:
            java.util.ArrayList<oOOO0O0O.o00O00o0.OooOooO> r6 = r11.pendingMessages
            r6.remove(r4)
        L_0x0138:
            java.util.ArrayList<oOOO0O0O.o00O00o0.OooOooO> r6 = r11.pendingMessages
            int r6 = r6.size()
            if (r4 >= r6) goto L_0x0149
            java.util.ArrayList<oOOO0O0O.o00O00o0.OooOooO> r6 = r11.pendingMessages
            java.lang.Object r6 = r6.get(r4)
            oOOO0O0O.o00O00o0.OooOooO r6 = (oOOO0O0O.o00O00o0.C1977OooOooO) r6
            goto L_0x010a
        L_0x0149:
            r6 = r5
            goto L_0x010a
        L_0x014b:
            r0 = move-exception
            r1 = r0
            boolean r0 = r9.Wja3o2vx62()
            if (r0 != 0) goto L_0x0159
            boolean r0 = r9.OooO00o()
            if (r0 == 0) goto L_0x015e
        L_0x0159:
            java.util.ArrayList<oOOO0O0O.o00O00o0.OooOooO> r0 = r11.pendingMessages
            r0.remove(r4)
        L_0x015e:
            throw r1
        L_0x015f:
            r11.nextPendingMessageIndexHint = r4
        L_0x0161:
            oOOO0O0O.o00O00o0.OooO0oO r0 = r11.mediaClock
            boolean r0 = r0.DxDJysLV5r()
            if (r0 == 0) goto L_0x0180
            oOOO0O0O.o00O00o0.OooOooo r0 = r11.playbackInfoUpdate
            boolean r0 = r0.eyd3OXAZgV
            r9 = r0 ^ 1
            oOOO0O0O.o00O00o0.OooooO0 r0 = r11.playbackInfo
            oOOO0O0O.o00O0OO0.OooOoO0 r2 = r0.Wja3o2vx62
            long r5 = r0.eyd3OXAZgV
            r10 = 6
            r1 = r16
            r3 = r7
            oOOO0O0O.o00O00o0.OooooO0 r0 = r1.OooOOOo(r2, r3, r5, r7, r9, r10)
            r11.playbackInfo = r0
            goto L_0x018a
        L_0x0180:
            oOOO0O0O.o00O00o0.OooooO0 r0 = r11.playbackInfo
            r0.OooOO0 = r7
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.OooOO0O = r1
        L_0x018a:
            oOOO0O0O.o00O00o0.OoooO0O r0 = r11.queue
            oOOO0O0O.o00O00o0.OoooO00 r0 = r0.SJowARcXwM()
            oOOO0O0O.o00O00o0.OooooO0 r1 = r11.playbackInfo
            long r2 = r0.R7N8DF4OVS()
            r1.OooO0oo = r2
            oOOO0O0O.o00O00o0.OooooO0 r0 = r11.playbackInfo
            long r1 = r0.OooO0oo
            oOOO0O0O.o00O00o0.OoooO0O r3 = r11.queue
            oOOO0O0O.o00O00o0.OoooO00 r3 = r3.SJowARcXwM()
            r4 = 0
            if (r3 != 0) goto L_0x01a8
            r1 = r4
            goto L_0x01b3
        L_0x01a8:
            long r6 = r11.rendererPositionUs
            long r6 = r3.OooOO0(r6)
            long r1 = r1 - r6
            long r1 = java.lang.Math.max(r4, r1)
        L_0x01b3:
            r0.OooO = r1
            oOOO0O0O.o00O00o0.OooooO0 r0 = r11.playbackInfo
            boolean r1 = r0.OooO0OO
            if (r1 == 0) goto L_0x0236
            int r1 = r0.BsUTWEAMAI
            r2 = 3
            if (r1 != r2) goto L_0x0236
            oOOO0O0O.o00O000.OoooOO0 r1 = r0.HISPj7KHQ7
            oOOO0O0O.o00O0OO0.OooOoO0 r0 = r0.Wja3o2vx62
            boolean r0 = r11.ooOO(r1, r0)
            if (r0 == 0) goto L_0x0236
            oOOO0O0O.o00O00o0.OooooO0 r0 = r11.playbackInfo
            oOOO0O0O.o00O000.Oooo00o r1 = r0.OooO0o
            float r1 = r1.HISPj7KHQ7
            r2 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L_0x0236
            oOOO0O0O.o00O00o0.Oooo0O0 r1 = r11.livePlaybackSpeedControl
            oOOO0O0O.o00O000.OoooOO0 r2 = r0.HISPj7KHQ7
            oOOO0O0O.o00O0OO0.OooOoO0 r3 = r0.Wja3o2vx62
            java.lang.Object r3 = r3.HISPj7KHQ7
            long r6 = r0.OooOO0
            long r2 = r11.OooO0o(r2, r3, r6)
            oOOO0O0O.o00O00o0.OooooO0 r0 = r11.playbackInfo
            long r6 = r0.OooO0oo
            oOOO0O0O.o00O00o0.OoooO0O r0 = r11.queue
            oOOO0O0O.o00O00o0.OoooO00 r0 = r0.SJowARcXwM()
            if (r0 != 0) goto L_0x01f1
            goto L_0x01fc
        L_0x01f1:
            long r8 = r11.rendererPositionUs
            long r8 = r0.OooOO0(r8)
            long r6 = r6 - r8
            long r4 = java.lang.Math.max(r4, r6)
        L_0x01fc:
            oOOO0O0O.o00O00o0.OooO0OO r1 = (oOOO0O0O.o00O00o0.OooO0OO) r1
            float r0 = r1.HISPj7KHQ7(r2, r4)
            oOOO0O0O.o00O00o0.OooO0oO r1 = r11.mediaClock
            oOOO0O0O.o00O000.Oooo00o r1 = r1.getPlaybackParameters()
            float r1 = r1.HISPj7KHQ7
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 == 0) goto L_0x0236
            oOOO0O0O.o00O00o0.OooooO0 r1 = r11.playbackInfo
            oOOO0O0O.o00O000.Oooo00o r1 = r1.OooO0o
            oOOO0O0O.o00O000.Oooo00o r2 = new oOOO0O0O.o00O000.Oooo00o
            float r1 = r1.Wja3o2vx62
            r2.<init>(r0, r1)
            oOOO0O0O.o00O00O.OooO0O0 r0 = r11.handler
            r1 = 16
            oOOO0O0O.o00O00O.OooOo00 r0 = (oOOO0O0O.o00O00O.OooOo00) r0
            r0.OooO00o(r1)
            oOOO0O0O.o00O00o0.OooO0oO r0 = r11.mediaClock
            r0.OyIbF7L6XB(r2)
            oOOO0O0O.o00O00o0.OooooO0 r0 = r11.playbackInfo
            oOOO0O0O.o00O000.Oooo00o r0 = r0.OooO0o
            oOOO0O0O.o00O00o0.OooO0oO r1 = r11.mediaClock
            oOOO0O0O.o00O000.Oooo00o r1 = r1.getPlaybackParameters()
            float r1 = r1.HISPj7KHQ7
            r11.OooOOOO(r0, r1, r12, r12)
        L_0x0236:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.HISPj7KHQ7.o00oO0o():void");
    }

    public final void o00ooo() {
        C1990OoooO00 SJowARcXwM = this.queue.SJowARcXwM();
        boolean z = this.shouldContinueLoading || (SJowARcXwM != null && SJowARcXwM.HISPj7KHQ7.isLoading());
        C2000OooooO0 oooooO0 = this.playbackInfo;
        if (z != oooooO0.cWbN6pumKk) {
            C2000OooooO0 oooooO02 = r2;
            C2000OooooO0 oooooO03 = new C2000OooooO0(oooooO0.HISPj7KHQ7, oooooO0.Wja3o2vx62, oooooO0.eyd3OXAZgV, oooooO0.DxDJysLV5r, oooooO0.BsUTWEAMAI, oooooO0.R7N8DF4OVS, z, oooooO0.SJowARcXwM, oooooO0.OyIbF7L6XB, oooooO0.OooO00o, oooooO0.OooO0O0, oooooO0.OooO0OO, oooooO0.OooO0Oo, oooooO0.OooO0o0, oooooO0.OooO0o, oooooO0.OooO0oo, oooooO0.OooO, oooooO0.OooOO0, oooooO0.OooOO0O, oooooO0.OooO0oO);
            this.playbackInfo = oooooO02;
        }
    }

    public final boolean o0OoOo0() {
        C2000OooooO0 oooooO0 = this.playbackInfo;
        return oooooO0.OooO0OO && oooooO0.OooO0o0 == 0;
    }

    public final void o0ooOO0(boolean z, boolean z2) {
        long j;
        this.isRebuffering = z;
        if (!z || z2) {
            j = C.TIME_UNSET;
        } else {
            ((C1914OooOOo) this.clock).getClass();
            j = SystemClock.elapsedRealtime();
        }
        this.lastRebufferRealtimeMs = j;
    }

    public final synchronized void o0ooOOo(OooOO0 oooOO0, long j) {
        ((C1914OooOOo) this.clock).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() + j;
        boolean z = false;
        while (!Boolean.valueOf(((HISPj7KHQ7) oooOO0.o0000OO).released).booleanValue() && j > 0) {
            try {
                this.clock.getClass();
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            ((C1914OooOOo) this.clock).getClass();
            j = elapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public final void oo000o(int i, int i2, List list) {
        this.playbackInfoUpdate.Wja3o2vx62(1);
        OooOOO0(this.mediaSourceList.OooOO0O(i, i2, list), false);
    }

    public final boolean ooOO(C1898OoooOO0 ooooOO0, C2091OooOoO0 oooOoO0) {
        if (oooOoO0.Wja3o2vx62() || ooooOO0.OooO0oo()) {
            return false;
        }
        ooooOO0.OooO0o(ooooOO0.SJowARcXwM(oooOoO0.HISPj7KHQ7, this.period).eyd3OXAZgV, this.window);
        if (!this.window.HISPj7KHQ7()) {
            return false;
        }
        C1894OoooO ooooO = this.window;
        return ooooO.OyIbF7L6XB && ooooO.R7N8DF4OVS != C.TIME_UNSET;
    }
}
