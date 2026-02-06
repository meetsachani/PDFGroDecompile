package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.common.collect.C4924OoooOoO;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o0OOo0O.C4146OooO0o;
import oOOO0O0O.o0OOo0O.C4147OooO0o0;
import oOOO0O0O.o0OOo0O.C4148OooO0oO;
import oOOO0O0O.o0OOo0O.C4149OooO0oo;
import oOOO0O0O.o0OOo0O.C4160OooOoO;
import oOOO0O0O.o0OOo0O.C4161OooOoO0;
import oOOO0O0O.o0OOo0O.C4162OooOoOO;
import oOOO0O0O.o0OOo0O.C4163OooOoo;
import oOOO0O0O.o0OOo0O.C4164OooOoo0;
import oOOO0O0O.o0OOo0O.C4170Oooo0O0;
import oOOO0O0O.o0OOo0O.C4179OoooO0O;
import oOOO0O0O.o0OOo0O.C4187Ooooo0o;
import oOOO0O0O.o0OOo0O.C4189OooooOO;
import oOOO0O0O.o0OOo0O.C4197SJowARcXwM;
import oOOO0O0O.o0OOo0O.C4203o00000o0;
import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0OOo0O.C4211ooOO;
import oOOO0O0O.o0OOo0O.OooOOOO;
import oOOO0O0O.o0OOo0O.OooOo;
import oOOO0O0O.o0OOo0O.Oooo0;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0O.o000000;
import oOOO0O0O.o0OOo0O.o000000O;
import oOOO0O0O.o0OOo0O.o0000Ooo;
import oOOO0O0O.o0OOo0O.o000OOo;
import oOOO0O0O.o0OOo0O.o00Oo0;
import oOOO0O0O.o0OOo0O.o00Ooo;
import oOOO0O0O.o0OOo0O.o0O0O00;
import oOOO0O0O.o0OOo0O.o0OOO0o;
import oOOO0O0O.o0OOo0O.o0Oo0oo;
import oOOO0O0O.o0OOo0O.o0OoOo0;
import oOOO0O0O.o0OOo0O.o0ooOOo;
import oOOO0O0O.o0OOo0OO.C4219HISPj7KHQ7;
import oOOO0O0O.o0OOo0OO.C4223OooO0oo;
import oOOO0O0O.o0Oo0.C4511OooOOOo;
import oOOO0O0O.o0Oo0.C4513OooOOo0;
import oOOO0O0O.o0Oo0.C4541OoooOo0;
import oOOO0O0O.o0Oo0.C4542OoooOoO;
import oOOO0O0O.o0Oo0.C4544Ooooo00;
import oOOO0O0O.o0Oo0.OooOo00;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4646Oooo00O;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.C4652eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.OooOO0;
import oOOO0O0O.o0Oo0Oo0.OooOO0O;
import oOOO0O0O.o0Oo0Oo0.cWbN6pumKk;
import oOOO0O0O.o0oOoo00.C4853OooOOOo;
import oOOO0O0O.o0oOoo00.C4854OooOOo;
import oOOO0O0O.o0oOoo00.C4855OooOOo0;
import oOOO0O0O.o0oOoo00.OooO;

public final class HISPj7KHQ7 implements Handler.Callback, C4511OooOOOo, C4853OooOOOo, o0OoOo0, C4148OooO0oO, o0ooOOo {
    private static final int ACTIVE_INTERVAL_MS = 10;
    private static final int IDLE_INTERVAL_MS = 1000;
    private static final int MSG_ADD_MEDIA_SOURCES = 18;
    private static final int MSG_ATTEMPT_RENDERER_ERROR_RECOVERY = 25;
    private static final int MSG_DO_SOME_WORK = 2;
    private static final int MSG_MOVE_MEDIA_SOURCES = 19;
    private static final int MSG_PERIOD_PREPARED = 8;
    private static final int MSG_PLAYBACK_PARAMETERS_CHANGED_INTERNAL = 16;
    private static final int MSG_PLAYLIST_UPDATE_REQUESTED = 22;
    private static final int MSG_PREPARE = 0;
    private static final int MSG_RELEASE = 7;
    private static final int MSG_REMOVE_MEDIA_SOURCES = 20;
    private static final int MSG_SEEK_TO = 3;
    private static final int MSG_SEND_MESSAGE = 14;
    private static final int MSG_SEND_MESSAGE_TO_TARGET_THREAD = 15;
    private static final int MSG_SET_FOREGROUND_MODE = 13;
    private static final int MSG_SET_MEDIA_SOURCES = 17;
    private static final int MSG_SET_OFFLOAD_SCHEDULING_ENABLED = 24;
    private static final int MSG_SET_PAUSE_AT_END_OF_WINDOW = 23;
    private static final int MSG_SET_PLAYBACK_PARAMETERS = 4;
    private static final int MSG_SET_PLAY_WHEN_READY = 1;
    private static final int MSG_SET_REPEAT_MODE = 11;
    private static final int MSG_SET_SEEK_PARAMETERS = 5;
    private static final int MSG_SET_SHUFFLE_ENABLED = 12;
    private static final int MSG_SET_SHUFFLE_ORDER = 21;
    private static final int MSG_SOURCE_CONTINUE_LOADING_REQUESTED = 9;
    private static final int MSG_STOP = 6;
    private static final int MSG_TRACK_SELECTION_INVALIDATED = 10;
    private static final long PLAYBACK_BUFFER_EMPTY_THRESHOLD_US = 500000;
    private static final long PLAYBACK_STUCK_AFTER_MS = 4000;
    private static final String TAG = "ExoPlayerImplInternal";
    private final long backBufferDurationUs;
    private final cWbN6pumKk bandwidthMeter;
    private final C4652eyd3OXAZgV clock;
    private boolean deliverPendingMessageAtStartPositionRequired;
    private final C4854OooOOo emptyTrackSelectorResult;
    private int enabledRendererCount;
    private boolean foregroundMode;
    /* access modifiers changed from: private */
    public final OooOO0 handler;
    private final HandlerThread internalPlaybackThread;
    private boolean isRebuffering;
    private final Oooo0 livePlaybackSpeedControl;
    private final C4170Oooo0O0 loadControl;
    private final C4149OooO0oo mediaClock;
    private final C4211ooOO mediaSourceList;
    private int nextPendingMessageIndexHint;
    private boolean offloadSchedulingEnabled;
    private boolean pauseAtEndOfWindow;
    @Nullable
    private C4163OooOoo pendingInitialSeekPosition;
    private final ArrayList<C4160OooOoO> pendingMessages;
    private boolean pendingPauseAtEndOfPeriod;
    @Nullable
    private ExoPlaybackException pendingRecoverableRendererError;
    private final C4203o00000o0 period;
    private o00Oo0 playbackInfo;
    private C4162OooOoOO playbackInfoUpdate;
    private final C4164OooOoo0 playbackInfoUpdateListener;
    private final Looper playbackLooper;
    private long playbackMaybeBecameStuckAtMs = C.TIME_UNSET;
    private final C4189OooooOO queue;
    private final long releaseTimeoutMs;
    private boolean released;
    private final o000OOo[] rendererCapabilities;
    private long rendererPositionUs;
    private final o0O0O00[] renderers;
    private final Set<o0O0O00> renderersToReset;
    private int repeatMode;
    /* access modifiers changed from: private */
    public boolean requestForRendererSleep;
    private final boolean retainBackBufferFromKeyframe;
    private o000000O seekParameters;
    private long setForegroundModeTimeoutMs;
    private boolean shouldContinueLoading;
    private boolean shuffleModeEnabled;
    private final C4855OooOOo0 trackSelector;
    private final o0000Ooo window;

    public HISPj7KHQ7(o0O0O00[] o0o0o00Arr, C4855OooOOo0 oooOOo0, C4854OooOOo oooOOo, C4170Oooo0O0 oooo0O0, cWbN6pumKk cwbn6pumkk, int i, boolean z, C4219HISPj7KHQ7 hISPj7KHQ7, o000000O o000000o, C4147OooO0o0 oooO0o0, long j, boolean z2, Looper looper, C4646Oooo00O oooo00O, OooOOOO oooOOOO, C4223OooO0oo oooO0oo) {
        o0O0O00[] o0o0o00Arr2 = o0o0o00Arr;
        C4170Oooo0O0 oooo0O02 = oooo0O0;
        cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        C4219HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        long j2 = j;
        C4646Oooo00O oooo00O2 = oooo00O;
        C4223OooO0oo oooO0oo2 = oooO0oo;
        this.playbackInfoUpdateListener = oooOOOO;
        this.renderers = o0o0o00Arr2;
        this.trackSelector = oooOOo0;
        this.emptyTrackSelectorResult = oooOOo;
        this.loadControl = oooo0O02;
        this.bandwidthMeter = cwbn6pumkk2;
        this.repeatMode = i;
        this.shuffleModeEnabled = z;
        this.seekParameters = o000000o;
        this.livePlaybackSpeedControl = oooO0o0;
        this.releaseTimeoutMs = j2;
        this.setForegroundModeTimeoutMs = j2;
        this.pauseAtEndOfWindow = z2;
        this.clock = oooo00O2;
        C4146OooO0o oooO0o = (C4146OooO0o) oooo0O02;
        this.backBufferDurationUs = oooO0o.eyd3OXAZgV();
        this.retainBackBufferFromKeyframe = oooO0o.R7N8DF4OVS();
        o00Oo0 SJowARcXwM = o00Oo0.SJowARcXwM(oooOOo);
        this.playbackInfo = SJowARcXwM;
        this.playbackInfoUpdate = new C4162OooOoOO(SJowARcXwM);
        this.rendererCapabilities = new o000OOo[o0o0o00Arr2.length];
        for (int i2 = 0; i2 < o0o0o00Arr2.length; i2++) {
            ((C4197SJowARcXwM) o0o0o00Arr2[i2]).OooOO0O(i2, oooO0oo2);
            o000OOo[] o000oooArr = this.rendererCapabilities;
            C4197SJowARcXwM sJowARcXwM = (C4197SJowARcXwM) o0o0o00Arr2[i2];
            sJowARcXwM.getClass();
            o000oooArr[i2] = sJowARcXwM;
        }
        this.mediaClock = new C4149OooO0oo(this, oooo00O2);
        this.pendingMessages = new ArrayList<>();
        this.renderersToReset = C4924OoooOoO.OooOOO0();
        this.window = new o0000Ooo();
        this.period = new C4203o00000o0();
        oooOOo0.Wja3o2vx62(this, cwbn6pumkk2);
        this.deliverPendingMessageAtStartPositionRequired = true;
        Handler handler2 = new Handler(looper);
        this.queue = new C4189OooooOO(handler2, hISPj7KHQ72);
        this.mediaSourceList = new C4211ooOO(this, hISPj7KHQ72, handler2, oooO0oo2);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.internalPlaybackThread = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.playbackLooper = looper2;
        this.handler = oooo00O2.HISPj7KHQ7(looper2, this);
    }

    public static boolean OooOOO(o0O0O00 o0o0o00) {
        return ((C4197SJowARcXwM) o0o0o00).OooO0o() != 0;
    }

    public static Pair Oooo0(C4204o00000oO o00000oo, C4163OooOoo oooOoo, boolean z, int i, boolean z2, o0000Ooo o0000ooo, C4203o00000o0 o00000o0) {
        Object Oooo0O0;
        C4204o00000oO o00000oo2 = o00000oo;
        C4163OooOoo oooOoo2 = oooOoo;
        C4203o00000o0 o00000o02 = o00000o0;
        C4204o00000oO o00000oo3 = oooOoo2.HISPj7KHQ7;
        if (o00000oo.OooO0oo()) {
            return null;
        }
        C4204o00000oO o00000oo4 = o00000oo3.OooO0oo() ? o00000oo2 : o00000oo3;
        try {
            Pair OooO00o = o00000oo4.OooO00o(o0000ooo, o00000o0, oooOoo2.Wja3o2vx62, oooOoo2.eyd3OXAZgV);
            if (o00000oo.equals(o00000oo4)) {
                return OooO00o;
            }
            if (o00000oo.Wja3o2vx62(OooO00o.first) == -1) {
                o0000Ooo o0000ooo2 = o0000ooo;
                if (z && (Oooo0O0 = Oooo0O0(o0000ooo, o00000o0, i, z2, OooO00o.first, o00000oo4, o00000oo)) != null) {
                    return o00000oo.OooO00o(o0000ooo, o00000o0, o00000oo.SJowARcXwM(Oooo0O0, o00000o02).o0000OOO, C.TIME_UNSET);
                }
                return null;
            } else if (!o00000oo4.SJowARcXwM(OooO00o.first, o00000o02).o0000Oo || o00000oo4.OooO0o0(o00000o02.o0000OOO, o0000ooo, 0).o0000oo0 != o00000oo4.Wja3o2vx62(OooO00o.first)) {
                return OooO00o;
            } else {
                return o00000oo.OooO00o(o0000ooo, o00000o0, o00000oo.SJowARcXwM(OooO00o.first, o00000o02).o0000OOO, oooOoo2.eyd3OXAZgV);
            }
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    public static void Oooo000(C4204o00000oO o00000oo, C4160OooOoO oooOoO, o0000Ooo o0000ooo, C4203o00000o0 o00000o0) {
        int i = o00000oo.OooO0o0(o00000oo.SJowARcXwM(oooOoO.o0000OOo, o00000o0).o0000OOO, o0000ooo, 0).o0000ooO;
        Object obj = o00000oo.cWbN6pumKk(i, o00000o0, true).o0000OO;
        long j = o00000o0.o0000OOo;
        long j2 = j != C.TIME_UNSET ? j - 1 : Long.MAX_VALUE;
        oooOoO.o0000OO = i;
        oooOoO.o0000OOO = j2;
        oooOoO.o0000OOo = obj;
    }

    public static boolean Oooo00O(C4160OooOoO oooOoO, C4204o00000oO o00000oo, C4204o00000oO o00000oo2, int i, boolean z, o0000Ooo o0000ooo, C4203o00000o0 o00000o0) {
        C4160OooOoO oooOoO2 = oooOoO;
        C4204o00000oO o00000oo3 = o00000oo;
        C4204o00000oO o00000oo4 = o00000oo2;
        o0000Ooo o0000ooo2 = o0000ooo;
        C4203o00000o0 o00000o02 = o00000o0;
        Object obj = oooOoO2.o0000OOo;
        o0OOO0o o0ooo0o = oooOoO2.o0000OO0;
        if (obj == null) {
            Pair Oooo0 = Oooo0(o00000oo, new C4163OooOoo(o0ooo0o.SJowARcXwM(), o0ooo0o.DxDJysLV5r(), o0ooo0o.R7N8DF4OVS() == Long.MIN_VALUE ? C.TIME_UNSET : C4650Oooo0o0.OooOo00(o0ooo0o.R7N8DF4OVS())), false, i, z, o0000ooo, o00000o0);
            if (Oooo0 == null) {
                return false;
            }
            int Wja3o2vx62 = o00000oo3.Wja3o2vx62(Oooo0.first);
            long longValue = ((Long) Oooo0.second).longValue();
            Object obj2 = Oooo0.first;
            oooOoO2.o0000OO = Wja3o2vx62;
            oooOoO2.o0000OOO = longValue;
            oooOoO2.o0000OOo = obj2;
            if (o0ooo0o.R7N8DF4OVS() == Long.MIN_VALUE) {
                Oooo000(o00000oo3, oooOoO2, o0000ooo2, o00000o02);
            }
            return true;
        }
        int Wja3o2vx622 = o00000oo3.Wja3o2vx62(obj);
        if (Wja3o2vx622 == -1) {
            return false;
        }
        if (o0ooo0o.R7N8DF4OVS() == Long.MIN_VALUE) {
            Oooo000(o00000oo3, oooOoO2, o0000ooo2, o00000o02);
            return true;
        }
        oooOoO2.o0000OO = Wja3o2vx622;
        o00000oo4.SJowARcXwM(oooOoO2.o0000OOo, o00000o02);
        if (o00000o02.o0000Oo && o00000oo4.OooO0o0(o00000o02.o0000OOO, o0000ooo2, 0).o0000oo0 == o00000oo4.Wja3o2vx62(oooOoO2.o0000OOo)) {
            Pair OooO00o = o00000oo.OooO00o(o0000ooo, o00000o0, o00000oo3.SJowARcXwM(oooOoO2.o0000OOo, o00000o02).o0000OOO, oooOoO2.o0000OOO + o00000o02.o0000Oo0);
            int Wja3o2vx623 = o00000oo3.Wja3o2vx62(OooO00o.first);
            long longValue2 = ((Long) OooO00o.second).longValue();
            Object obj3 = OooO00o.first;
            oooOoO2.o0000OO = Wja3o2vx623;
            oooOoO2.o0000OOO = longValue2;
            oooOoO2.o0000OOo = obj3;
        }
        return true;
    }

    public static Object Oooo0O0(o0000Ooo o0000ooo, C4203o00000o0 o00000o0, int i, boolean z, Object obj, C4204o00000oO o00000oo, C4204o00000oO o00000oo2) {
        int Wja3o2vx62 = o00000oo.Wja3o2vx62(obj);
        int OyIbF7L6XB = o00000oo.OyIbF7L6XB();
        int i2 = Wja3o2vx62;
        int i3 = -1;
        for (int i4 = 0; i4 < OyIbF7L6XB && i3 == -1; i4++) {
            i2 = o00000oo.DxDJysLV5r(i2, o00000o0, o0000ooo, i, z);
            if (i2 == -1) {
                break;
            }
            i3 = o00000oo2.Wja3o2vx62(o00000oo.OooO0Oo(i2));
        }
        if (i3 == -1) {
            return null;
        }
        return o00000oo2.OooO0Oo(i3);
    }

    public static void cWbN6pumKk(o0OOO0o o0ooo0o) {
        if (!o0ooo0o.OooO00o()) {
            try {
                o0ooo0o.cWbN6pumKk().handleMessage(o0ooo0o.OyIbF7L6XB(), o0ooo0o.BsUTWEAMAI());
            } finally {
                o0ooo0o.OooO0O0(true);
            }
        }
    }

    public final void HISPj7KHQ7(C4542OoooOoO ooooOoO) {
        ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).BsUTWEAMAI(9, (C4513OooOOo0) ooooOoO).Wja3o2vx62();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:86:0x01f1, code lost:
        if (r2.SJowARcXwM(r5, r6) != 2) goto L_0x01f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01f3, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0201, code lost:
        if (r2.OooO0o(r1.Wja3o2vx62) != false) goto L_0x01f3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x037d  */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x03bc  */
    /* JADX WARNING: Removed duplicated region for block: B:203:0x03e7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO(oOOO0O0O.o0OOo0O.C4204o00000oO r38, boolean r39) {
        /*
            r37 = this;
            r11 = r37
            r12 = r38
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r11.playbackInfo
            oOOO0O0O.o0OOo0O.OooOoo r8 = r11.pendingInitialSeekPosition
            oOOO0O0O.o0OOo0O.OooooOO r9 = r11.queue
            int r4 = r11.repeatMode
            boolean r10 = r11.shuffleModeEnabled
            oOOO0O0O.o0OOo0O.o0000Ooo r13 = r11.window
            oOOO0O0O.o0OOo0O.o00000o0 r14 = r11.period
            boolean r1 = r38.OooO0oo()
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 == 0) goto L_0x003a
            oOOO0O0O.o00O00o0.Oooo00O r0 = new oOOO0O0O.o00O00o0.Oooo00O
            oOOO0O0O.o0Oo0.OooOo00 r19 = oOOO0O0O.o0OOo0O.o00Oo0.OyIbF7L6XB()
            r25 = 1
            r26 = 0
            r20 = 0
            r22 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r24 = 0
            r18 = r0
            r18.<init>(r19, r20, r22, r24, r25, r26)
            r7 = r0
            r8 = 4
            r9 = -1
            goto L_0x0240
        L_0x003a:
            oOOO0O0O.o0Oo0.OooOo00 r3 = r0.Wja3o2vx62
            java.lang.Object r2 = r3.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o00000oO r1 = r0.HISPj7KHQ7
            boolean r18 = r1.OooO0oo()
            if (r18 != 0) goto L_0x0054
            java.lang.Object r5 = r3.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r1.SJowARcXwM(r5, r14)
            boolean r1 = r1.o0000Oo
            if (r1 == 0) goto L_0x0051
            goto L_0x0054
        L_0x0051:
            r19 = 0
            goto L_0x0056
        L_0x0054:
            r19 = 1
        L_0x0056:
            oOOO0O0O.o0Oo0.OooOo00 r1 = r0.Wja3o2vx62
            boolean r1 = r1.HISPj7KHQ7()
            if (r1 != 0) goto L_0x0066
            if (r19 == 0) goto L_0x0061
            goto L_0x0066
        L_0x0061:
            long r6 = r0.OooO
        L_0x0063:
            r22 = r6
            goto L_0x0069
        L_0x0066:
            long r6 = r0.eyd3OXAZgV
            goto L_0x0063
        L_0x0069:
            r6 = 0
            if (r8 == 0) goto L_0x00c6
            r5 = 1
            r1 = r38
            r15 = r2
            r2 = r8
            r11 = r3
            r3 = r5
            r5 = r10
            r7 = -1
            r6 = r13
            r18 = r9
            r9 = r7
            r7 = r14
            android.util.Pair r1 = Oooo0(r1, r2, r3, r4, r5, r6, r7)
            if (r1 != 0) goto L_0x008d
            int r1 = r12.HISPj7KHQ7(r10)
            r2 = r15
            r3 = r22
            r5 = 0
            r6 = 0
            r7 = 1
            r8 = 4
            goto L_0x00bb
        L_0x008d:
            long r2 = r8.eyd3OXAZgV
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 != 0) goto L_0x00a0
            java.lang.Object r1 = r1.first
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r12.SJowARcXwM(r1, r14)
            int r6 = r1.o0000OOO
            r2 = r15
            r3 = r22
            r7 = 0
            goto L_0x00ac
        L_0x00a0:
            java.lang.Object r2 = r1.first
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r3 = r1.longValue()
            r6 = r9
            r7 = 1
        L_0x00ac:
            int r1 = r0.BsUTWEAMAI
            r8 = 4
            if (r1 != r8) goto L_0x00b3
            r1 = 1
            goto L_0x00b4
        L_0x00b3:
            r1 = 0
        L_0x00b4:
            r5 = r7
            r7 = 0
            r36 = r6
            r6 = r1
            r1 = r36
        L_0x00bb:
            r35 = r5
            r33 = r6
            r34 = r7
            r25 = 0
            r5 = r1
            goto L_0x0173
        L_0x00c6:
            r15 = r2
            r11 = r3
            r18 = r9
            r8 = 4
            r9 = -1
            oOOO0O0O.o0OOo0O.o00000oO r1 = r0.HISPj7KHQ7
            boolean r1 = r1.OooO0oo()
            if (r1 == 0) goto L_0x00e6
            int r1 = r12.HISPj7KHQ7(r10)
        L_0x00d8:
            r5 = r1
            r2 = r15
            r3 = r22
            r25 = 0
        L_0x00de:
            r33 = 0
            r34 = 0
        L_0x00e2:
            r35 = 0
            goto L_0x0173
        L_0x00e6:
            int r1 = r12.Wja3o2vx62(r15)
            if (r1 != r9) goto L_0x0113
            oOOO0O0O.o0OOo0O.o00000oO r6 = r0.HISPj7KHQ7
            r1 = r13
            r2 = r14
            r3 = r4
            r4 = r10
            r5 = r15
            r7 = r38
            java.lang.Object r1 = Oooo0O0(r1, r2, r3, r4, r5, r6, r7)
            if (r1 != 0) goto L_0x0101
            int r1 = r12.HISPj7KHQ7(r10)
            r7 = 1
            goto L_0x0108
        L_0x0101:
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r12.SJowARcXwM(r1, r14)
            int r1 = r1.o0000OOO
            r7 = 0
        L_0x0108:
            r5 = r1
            r34 = r7
            r2 = r15
            r3 = r22
            r25 = 0
            r33 = 0
            goto L_0x00e2
        L_0x0113:
            int r1 = (r22 > r16 ? 1 : (r22 == r16 ? 0 : -1))
            if (r1 != 0) goto L_0x011e
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r12.SJowARcXwM(r15, r14)
            int r1 = r1.o0000OOO
            goto L_0x00d8
        L_0x011e:
            if (r19 == 0) goto L_0x016b
            oOOO0O0O.o0OOo0O.o00000oO r1 = r0.HISPj7KHQ7
            java.lang.Object r2 = r11.HISPj7KHQ7
            r1.SJowARcXwM(r2, r14)
            oOOO0O0O.o0OOo0O.o00000oO r1 = r0.HISPj7KHQ7
            int r2 = r14.o0000OOO
            r5 = 0
            oOOO0O0O.o0OOo0O.o0000Ooo r1 = r1.OooO0o0(r2, r13, r5)
            int r1 = r1.o0000oo0
            oOOO0O0O.o0OOo0O.o00000oO r2 = r0.HISPj7KHQ7
            java.lang.Object r3 = r11.HISPj7KHQ7
            int r2 = r2.Wja3o2vx62(r3)
            if (r1 != r2) goto L_0x015e
            long r1 = r14.o0000Oo0
            long r20 = r22 + r1
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r12.SJowARcXwM(r15, r14)
            int r4 = r1.o0000OOO
            r1 = r38
            r2 = r13
            r3 = r14
            r25 = r5
            r5 = r20
            android.util.Pair r1 = r1.OooO00o(r2, r3, r4, r5)
            java.lang.Object r2 = r1.first
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r3 = r1.longValue()
            goto L_0x0163
        L_0x015e:
            r25 = r5
            r2 = r15
            r3 = r22
        L_0x0163:
            r5 = r9
            r33 = 0
            r34 = 0
            r35 = 1
            goto L_0x0173
        L_0x016b:
            r25 = 0
            r5 = r9
            r2 = r15
            r3 = r22
            goto L_0x00de
        L_0x0173:
            if (r5 == r9) goto L_0x0193
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r1 = r38
            r2 = r13
            r3 = r14
            r4 = r5
            r5 = r6
            android.util.Pair r1 = r1.OooO00o(r2, r3, r4, r5)
            java.lang.Object r2 = r1.first
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r3 = r1.longValue()
            r31 = r16
        L_0x0190:
            r1 = r18
            goto L_0x0196
        L_0x0193:
            r31 = r3
            goto L_0x0190
        L_0x0196:
            oOOO0O0O.o0Oo0.OooOo00 r1 = r1.OooOOO(r12, r2, r3)
            int r5 = r1.BsUTWEAMAI
            if (r5 == r9) goto L_0x01a7
            int r6 = r11.BsUTWEAMAI
            if (r6 == r9) goto L_0x01a5
            if (r5 < r6) goto L_0x01a5
            goto L_0x01a7
        L_0x01a5:
            r7 = 0
            goto L_0x01a8
        L_0x01a7:
            r7 = 1
        L_0x01a8:
            java.lang.Object r5 = r11.HISPj7KHQ7
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L_0x01c0
            boolean r5 = r11.HISPj7KHQ7()
            if (r5 != 0) goto L_0x01c0
            boolean r5 = r1.HISPj7KHQ7()
            if (r5 != 0) goto L_0x01c0
            if (r7 == 0) goto L_0x01c0
            r7 = 1
            goto L_0x01c1
        L_0x01c0:
            r7 = 0
        L_0x01c1:
            oOOO0O0O.o0OOo0O.o00000o0 r2 = r12.SJowARcXwM(r2, r14)
            if (r19 != 0) goto L_0x0204
            int r5 = (r22 > r31 ? 1 : (r22 == r31 ? 0 : -1))
            if (r5 != 0) goto L_0x0204
            java.lang.Object r5 = r11.HISPj7KHQ7
            java.lang.Object r6 = r1.HISPj7KHQ7
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x01d6
            goto L_0x0204
        L_0x01d6:
            boolean r5 = r11.HISPj7KHQ7()
            if (r5 == 0) goto L_0x01f5
            int r5 = r11.Wja3o2vx62
            boolean r6 = r2.OooO0o(r5)
            if (r6 == 0) goto L_0x01f5
            int r6 = r11.eyd3OXAZgV
            int r10 = r2.SJowARcXwM(r5, r6)
            if (r10 == r8) goto L_0x0204
            int r2 = r2.SJowARcXwM(r5, r6)
            r5 = 2
            if (r2 == r5) goto L_0x0204
        L_0x01f3:
            r2 = 1
            goto L_0x0205
        L_0x01f5:
            boolean r5 = r1.HISPj7KHQ7()
            if (r5 == 0) goto L_0x0204
            int r5 = r1.Wja3o2vx62
            boolean r2 = r2.OooO0o(r5)
            if (r2 == 0) goto L_0x0204
            goto L_0x01f3
        L_0x0204:
            r2 = 0
        L_0x0205:
            if (r7 != 0) goto L_0x0209
            if (r2 == 0) goto L_0x020a
        L_0x0209:
            r1 = r11
        L_0x020a:
            boolean r2 = r1.HISPj7KHQ7()
            if (r2 == 0) goto L_0x0234
            boolean r2 = r1.equals(r11)
            if (r2 == 0) goto L_0x021b
            long r2 = r0.OooO
            r29 = r2
            goto L_0x0236
        L_0x021b:
            java.lang.Object r0 = r1.HISPj7KHQ7
            r12.SJowARcXwM(r0, r14)
            int r0 = r1.eyd3OXAZgV
            int r2 = r1.Wja3o2vx62
            int r2 = r14.OooO00o(r2)
            if (r0 != r2) goto L_0x022f
            long r6 = r14.cWbN6pumKk()
            goto L_0x0231
        L_0x022f:
            r6 = r25
        L_0x0231:
            r29 = r6
            goto L_0x0236
        L_0x0234:
            r29 = r3
        L_0x0236:
            oOOO0O0O.o00O00o0.Oooo00O r0 = new oOOO0O0O.o00O00o0.Oooo00O
            r27 = r0
            r28 = r1
            r27.<init>(r28, r29, r31, r33, r34, r35)
            r7 = r0
        L_0x0240:
            java.lang.Object r0 = r7.R7N8DF4OVS
            r10 = r0
            oOOO0O0O.o0Oo0.OooOo00 r10 = (oOOO0O0O.o0Oo0.OooOo00) r10
            long r13 = r7.Wja3o2vx62
            boolean r6 = r7.eyd3OXAZgV
            long r3 = r7.HISPj7KHQ7
            r11 = r37
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r11.playbackInfo
            oOOO0O0O.o0Oo0.OooOo00 r0 = r0.Wja3o2vx62
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto L_0x0262
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r11.playbackInfo
            long r0 = r0.OooO
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x0260
            goto L_0x0262
        L_0x0260:
            r15 = 0
            goto L_0x0263
        L_0x0262:
            r15 = 1
        L_0x0263:
            r18 = 3
            boolean r0 = r7.DxDJysLV5r     // Catch:{ all -> 0x036d }
            if (r0 == 0) goto L_0x0284
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r11.playbackInfo     // Catch:{ all -> 0x0281 }
            int r0 = r0.BsUTWEAMAI     // Catch:{ all -> 0x0281 }
            r2 = 1
            if (r0 == r2) goto L_0x0273
            r11.Oooooo0(r8)     // Catch:{ all -> 0x0275 }
        L_0x0273:
            r1 = 0
            goto L_0x027d
        L_0x0275:
            r0 = move-exception
        L_0x0276:
            r22 = r2
            r25 = r3
        L_0x027a:
            r6 = 0
            goto L_0x0373
        L_0x027d:
            r11.OooOoo(r1, r1, r1, r2)     // Catch:{ all -> 0x0275 }
            goto L_0x0285
        L_0x0281:
            r0 = move-exception
            r2 = 1
            goto L_0x0276
        L_0x0284:
            r2 = 1
        L_0x0285:
            if (r15 != 0) goto L_0x02a5
            oOOO0O0O.o0OOo0O.OooooOO r1 = r11.queue     // Catch:{ all -> 0x0275 }
            long r5 = r11.rendererPositionUs     // Catch:{ all -> 0x0275 }
            long r20 = r37.OooO0OO()     // Catch:{ all -> 0x0275 }
            r22 = r2
            r2 = r38
            r25 = r3
            r3 = r5
            r5 = r20
            boolean r0 = r1.OooOOo0(r2, r3, r5)     // Catch:{ all -> 0x02a3 }
            if (r0 != 0) goto L_0x02f0
            r1 = 0
            r11.Oooo0o0(r1)     // Catch:{ all -> 0x02a3 }
            goto L_0x02f0
        L_0x02a3:
            r0 = move-exception
            goto L_0x027a
        L_0x02a5:
            r22 = r2
            r25 = r3
            boolean r0 = r38.OooO0oo()     // Catch:{ all -> 0x02a3 }
            if (r0 != 0) goto L_0x02f0
            oOOO0O0O.o0OOo0O.OooooOO r0 = r11.queue     // Catch:{ all -> 0x02a3 }
            oOOO0O0O.o0OOo0O.Ooooo0o r0 = r0.OooO0Oo()     // Catch:{ all -> 0x02a3 }
        L_0x02b5:
            if (r0 == 0) goto L_0x02d3
            oOOO0O0O.o0OOo0O.OooooO0 r1 = r0.R7N8DF4OVS     // Catch:{ all -> 0x02a3 }
            oOOO0O0O.o0Oo0.OooOo00 r1 = r1.HISPj7KHQ7     // Catch:{ all -> 0x02a3 }
            boolean r1 = r1.equals(r10)     // Catch:{ all -> 0x02a3 }
            if (r1 == 0) goto L_0x02ce
            oOOO0O0O.o0OOo0O.OooooOO r1 = r11.queue     // Catch:{ all -> 0x02a3 }
            oOOO0O0O.o0OOo0O.OooooO0 r2 = r0.R7N8DF4OVS     // Catch:{ all -> 0x02a3 }
            oOOO0O0O.o0OOo0O.OooooO0 r1 = r1.OooO0o(r12, r2)     // Catch:{ all -> 0x02a3 }
            r0.R7N8DF4OVS = r1     // Catch:{ all -> 0x02a3 }
            r0.OooOO0O()     // Catch:{ all -> 0x02a3 }
        L_0x02ce:
            oOOO0O0O.o0OOo0O.Ooooo0o r0 = r0.cWbN6pumKk()     // Catch:{ all -> 0x02a3 }
            goto L_0x02b5
        L_0x02d3:
            oOOO0O0O.o0OOo0O.OooooOO r0 = r11.queue     // Catch:{ all -> 0x02a3 }
            oOOO0O0O.o0OOo0O.Ooooo0o r0 = r0.OooO0Oo()     // Catch:{ all -> 0x02a3 }
            oOOO0O0O.o0OOo0O.OooooOO r1 = r11.queue     // Catch:{ all -> 0x02a3 }
            oOOO0O0O.o0OOo0O.Ooooo0o r1 = r1.OooO0o0()     // Catch:{ all -> 0x02a3 }
            if (r0 == r1) goto L_0x02e4
            r5 = r22
            goto L_0x02e5
        L_0x02e4:
            r5 = 0
        L_0x02e5:
            r1 = r37
            r2 = r10
            r3 = r25
            long r0 = r1.Oooo0oO(r2, r3, r5, r6)     // Catch:{ all -> 0x02a3 }
            r25 = r0
        L_0x02f0:
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r11.playbackInfo
            oOOO0O0O.o0OOo0O.o00000oO r4 = r0.HISPj7KHQ7
            oOOO0O0O.o0Oo0.OooOo00 r5 = r0.Wja3o2vx62
            boolean r0 = r7.BsUTWEAMAI
            if (r0 == 0) goto L_0x02fd
            r6 = r25
            goto L_0x02ff
        L_0x02fd:
            r6 = r16
        L_0x02ff:
            r1 = r37
            r2 = r38
            r3 = r10
            r1.o00o0O(r2, r3, r4, r5, r6)
            if (r15 != 0) goto L_0x0311
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r11.playbackInfo
            long r0 = r0.eyd3OXAZgV
            int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x034d
        L_0x0311:
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r11.playbackInfo
            oOOO0O0O.o0Oo0.OooOo00 r1 = r0.Wja3o2vx62
            java.lang.Object r1 = r1.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o00000oO r0 = r0.HISPj7KHQ7
            if (r15 == 0) goto L_0x032e
            if (r39 == 0) goto L_0x032e
            boolean r2 = r0.OooO0oo()
            if (r2 != 0) goto L_0x032e
            oOOO0O0O.o0OOo0O.o00000o0 r2 = r11.period
            oOOO0O0O.o0OOo0O.o00000o0 r0 = r0.SJowARcXwM(r1, r2)
            boolean r0 = r0.o0000Oo
            if (r0 != 0) goto L_0x032e
            goto L_0x0330
        L_0x032e:
            r22 = 0
        L_0x0330:
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r11.playbackInfo
            long r5 = r0.DxDJysLV5r
            int r0 = r12.Wja3o2vx62(r1)
            if (r0 != r9) goto L_0x033c
            r18 = r8
        L_0x033c:
            r1 = r37
            r2 = r10
            r3 = r25
            r7 = r5
            r5 = r13
            r9 = r22
            r10 = r18
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r1.OooOO0o(r2, r3, r5, r7, r9, r10)
            r11.playbackInfo = r0
        L_0x034d:
            r37.OooOooO()
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r11.playbackInfo
            oOOO0O0O.o0OOo0O.o00000oO r0 = r0.HISPj7KHQ7
            r11.Oooo00o(r12, r0)
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r11.playbackInfo
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r0.cWbN6pumKk(r12)
            r11.playbackInfo = r0
            boolean r0 = r38.OooO0oo()
            if (r0 != 0) goto L_0x0368
            r6 = 0
            r11.pendingInitialSeekPosition = r6
        L_0x0368:
            r1 = 0
            r11.OooO0oo(r1)
            return
        L_0x036d:
            r0 = move-exception
            r25 = r3
            r6 = 0
            r22 = 1
        L_0x0373:
            oOOO0O0O.o0OOo0O.o00Oo0 r1 = r11.playbackInfo
            oOOO0O0O.o0OOo0O.o00000oO r4 = r1.HISPj7KHQ7
            oOOO0O0O.o0Oo0.OooOo00 r5 = r1.Wja3o2vx62
            boolean r1 = r7.BsUTWEAMAI
            if (r1 == 0) goto L_0x037f
            r16 = r25
        L_0x037f:
            r1 = r37
            r2 = r38
            r3 = r10
            r6 = r16
            r1.o00o0O(r2, r3, r4, r5, r6)
            if (r15 != 0) goto L_0x0393
            oOOO0O0O.o0OOo0O.o00Oo0 r1 = r11.playbackInfo
            long r1 = r1.eyd3OXAZgV
            int r1 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r1 == 0) goto L_0x03cf
        L_0x0393:
            oOOO0O0O.o0OOo0O.o00Oo0 r1 = r11.playbackInfo
            oOOO0O0O.o0Oo0.OooOo00 r2 = r1.Wja3o2vx62
            java.lang.Object r2 = r2.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o00000oO r1 = r1.HISPj7KHQ7
            if (r15 == 0) goto L_0x03b0
            if (r39 == 0) goto L_0x03b0
            boolean r3 = r1.OooO0oo()
            if (r3 != 0) goto L_0x03b0
            oOOO0O0O.o0OOo0O.o00000o0 r3 = r11.period
            oOOO0O0O.o0OOo0O.o00000o0 r1 = r1.SJowARcXwM(r2, r3)
            boolean r1 = r1.o0000Oo
            if (r1 != 0) goto L_0x03b0
            goto L_0x03b2
        L_0x03b0:
            r22 = 0
        L_0x03b2:
            oOOO0O0O.o0OOo0O.o00Oo0 r1 = r11.playbackInfo
            long r5 = r1.DxDJysLV5r
            int r1 = r12.Wja3o2vx62(r2)
            if (r1 != r9) goto L_0x03be
            r18 = r8
        L_0x03be:
            r1 = r37
            r2 = r10
            r3 = r25
            r7 = r5
            r5 = r13
            r9 = r22
            r10 = r18
            oOOO0O0O.o0OOo0O.o00Oo0 r1 = r1.OooOO0o(r2, r3, r5, r7, r9, r10)
            r11.playbackInfo = r1
        L_0x03cf:
            r37.OooOooO()
            oOOO0O0O.o0OOo0O.o00Oo0 r1 = r11.playbackInfo
            oOOO0O0O.o0OOo0O.o00000oO r1 = r1.HISPj7KHQ7
            r11.Oooo00o(r12, r1)
            oOOO0O0O.o0OOo0O.o00Oo0 r1 = r11.playbackInfo
            oOOO0O0O.o0OOo0O.o00Oo0 r1 = r1.cWbN6pumKk(r12)
            r11.playbackInfo = r1
            boolean r1 = r38.OooO0oo()
            if (r1 != 0) goto L_0x03ea
            r1 = 0
            r11.pendingInitialSeekPosition = r1
        L_0x03ea:
            r1 = 0
            r11.OooO0oo(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.HISPj7KHQ7.OooO(oOOO0O0O.o0OOo0O.o00000oO, boolean):void");
    }

    public final void OooO00o(boolean[] zArr) {
        C4187Ooooo0o OooO0o0 = this.queue.OooO0o0();
        C4854OooOOo OooO0O0 = OooO0o0.OooO0O0();
        for (int i = 0; i < this.renderers.length; i++) {
            if (!OooO0O0.Wja3o2vx62(i) && this.renderersToReset.remove(this.renderers[i])) {
                ((C4197SJowARcXwM) this.renderers[i]).OooOo();
            }
        }
        for (int i2 = 0; i2 < this.renderers.length; i2++) {
            if (OooO0O0.Wja3o2vx62(i2)) {
                boolean z = zArr[i2];
                o0O0O00 o0o0o00 = this.renderers[i2];
                if (!OooOOO(o0o0o00)) {
                    C4187Ooooo0o OooO0o02 = this.queue.OooO0o0();
                    boolean z2 = OooO0o02 == this.queue.OooO0Oo();
                    C4854OooOOo OooO0O02 = OooO0o02.OooO0O0();
                    o000000 o000000 = OooO0O02.Wja3o2vx62[i2];
                    OooO oooO = OooO0O02.eyd3OXAZgV[i2];
                    int length = oooO != null ? oooO.length() : 0;
                    Oooo000[] oooo000Arr = new Oooo000[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        oooo000Arr[i3] = oooO.getFormat(i3);
                    }
                    boolean z3 = Oooooo() && this.playbackInfo.BsUTWEAMAI == 3;
                    boolean z4 = !z && z3;
                    this.enabledRendererCount++;
                    this.renderersToReset.add(o0o0o00);
                    C4197SJowARcXwM sJowARcXwM = (C4197SJowARcXwM) o0o0o00;
                    sJowARcXwM.OooO00o(o000000, oooo000Arr, OooO0o02.eyd3OXAZgV[i2], this.rendererPositionUs, z4, z2, OooO0o02.OyIbF7L6XB(), OooO0o02.SJowARcXwM());
                    sJowARcXwM.handleMessage(11, new OooOo(this));
                    this.mediaClock.Wja3o2vx62(sJowARcXwM);
                    if (z3) {
                        sJowARcXwM.OooOoo0();
                    }
                }
            }
        }
        OooO0o0.cWbN6pumKk = true;
    }

    public final long OooO0O0(C4204o00000oO o00000oo, Object obj, long j) {
        o00000oo.OooO0o(o00000oo.SJowARcXwM(obj, this.period).o0000OOO, this.window);
        o0000Ooo o0000ooo = this.window;
        if (o0000ooo.o0000Oo != C.TIME_UNSET && o0000ooo.Wja3o2vx62()) {
            o0000Ooo o0000ooo2 = this.window;
            if (o0000ooo2.o0000o0O) {
                long j2 = o0000ooo2.o0000OoO;
                int i = C4650Oooo0o0.HISPj7KHQ7;
                return C4650Oooo0o0.OooOo00((j2 == C.TIME_UNSET ? System.currentTimeMillis() : j2 + SystemClock.elapsedRealtime()) - this.window.o0000Oo) - (j + this.period.o0000Oo0);
            }
        }
        return C.TIME_UNSET;
    }

    public final long OooO0OO() {
        C4187Ooooo0o OooO0o0 = this.queue.OooO0o0();
        if (OooO0o0 == null) {
            return 0;
        }
        long SJowARcXwM = OooO0o0.SJowARcXwM();
        if (!OooO0o0.DxDJysLV5r) {
            return SJowARcXwM;
        }
        int i = 0;
        while (true) {
            o0O0O00[] o0o0o00Arr = this.renderers;
            if (i >= o0o0o00Arr.length) {
                return SJowARcXwM;
            }
            if (OooOOO(o0o0o00Arr[i]) && ((C4197SJowARcXwM) this.renderers[i]).OooO0oO() == OooO0o0.eyd3OXAZgV[i]) {
                long OooO0o02 = ((C4197SJowARcXwM) this.renderers[i]).OooO0o0();
                if (OooO0o02 == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                SJowARcXwM = Math.max(OooO0o02, SJowARcXwM);
            }
            i++;
        }
    }

    public final Pair OooO0Oo(C4204o00000oO o00000oo) {
        long j = 0;
        if (o00000oo.OooO0oo()) {
            return Pair.create(o00Oo0.OyIbF7L6XB(), 0L);
        }
        C4204o00000oO o00000oo2 = o00000oo;
        Pair OooO00o = o00000oo2.OooO00o(this.window, this.period, o00000oo.HISPj7KHQ7(this.shuffleModeEnabled), C.TIME_UNSET);
        OooOo00 OooOOO = this.queue.OooOOO(o00000oo, OooO00o.first, 0);
        long longValue = ((Long) OooO00o.second).longValue();
        if (OooOOO.HISPj7KHQ7()) {
            o00000oo.SJowARcXwM(OooOOO.HISPj7KHQ7, this.period);
            if (OooOOO.eyd3OXAZgV == this.period.OooO00o(OooOOO.Wja3o2vx62)) {
                j = this.period.cWbN6pumKk();
            }
            longValue = j;
        }
        return Pair.create(OooOOO, Long.valueOf(longValue));
    }

    public final void OooO0o(C4513OooOOo0 oooOOo0) {
        if (this.queue.OooO(oooOOo0)) {
            this.queue.OooOO0O(this.rendererPositionUs);
            OooOOOo();
        }
    }

    public final Looper OooO0o0() {
        return this.playbackLooper;
    }

    public final void OooO0oO(IOException iOException, int i) {
        ExoPlaybackException createForSource = ExoPlaybackException.createForSource(iOException, i);
        C4187Ooooo0o OooO0Oo = this.queue.OooO0Oo();
        if (OooO0Oo != null) {
            createForSource = createForSource.copyWithMediaPeriodId(OooO0Oo.R7N8DF4OVS.HISPj7KHQ7);
        }
        C4632OooOOOo.DxDJysLV5r(TAG, "Playback error", createForSource);
        ooOO(false, false);
        this.playbackInfo = this.playbackInfo.DxDJysLV5r(createForSource);
    }

    public final void OooO0oo(boolean z) {
        C4187Ooooo0o cWbN6pumKk = this.queue.cWbN6pumKk();
        OooOo00 oooOo00 = cWbN6pumKk == null ? this.playbackInfo.Wja3o2vx62 : cWbN6pumKk.R7N8DF4OVS.HISPj7KHQ7;
        boolean z2 = !this.playbackInfo.OooO0O0.equals(oooOo00);
        if (z2) {
            this.playbackInfo = this.playbackInfo.HISPj7KHQ7(oooOo00);
        }
        o00Oo0 o00oo0 = this.playbackInfo;
        o00oo0.OooO0oO = cWbN6pumKk == null ? o00oo0.OooO : cWbN6pumKk.R7N8DF4OVS();
        o00Oo0 o00oo02 = this.playbackInfo;
        long j = o00oo02.OooO0oO;
        C4187Ooooo0o cWbN6pumKk2 = this.queue.cWbN6pumKk();
        long j2 = 0;
        if (cWbN6pumKk2 != null) {
            j2 = Math.max(0, j - cWbN6pumKk2.OooO(this.rendererPositionUs));
        }
        o00oo02.OooO0oo = j2;
        if ((z2 || z) && cWbN6pumKk != null && cWbN6pumKk.DxDJysLV5r) {
            ((C4146OooO0o) this.loadControl).DxDJysLV5r(this.renderers, cWbN6pumKk.OooO0O0().eyd3OXAZgV);
        }
    }

    public final void OooOO0(C4513OooOOo0 oooOOo0) {
        if (this.queue.OooO(oooOOo0)) {
            C4187Ooooo0o cWbN6pumKk = this.queue.cWbN6pumKk();
            cWbN6pumKk.OooO0OO(this.mediaClock.getPlaybackParameters().o0000OO0, this.playbackInfo.HISPj7KHQ7);
            C4854OooOOo OooO0O0 = cWbN6pumKk.OooO0O0();
            ((C4146OooO0o) this.loadControl).DxDJysLV5r(this.renderers, OooO0O0.eyd3OXAZgV);
            if (cWbN6pumKk == this.queue.OooO0Oo()) {
                OooOooo(cWbN6pumKk.R7N8DF4OVS.Wja3o2vx62);
                OooO00o(new boolean[this.renderers.length]);
                o00Oo0 o00oo0 = this.playbackInfo;
                OooOo00 oooOo00 = o00oo0.Wja3o2vx62;
                long j = cWbN6pumKk.R7N8DF4OVS.Wja3o2vx62;
                this.playbackInfo = OooOO0o(oooOo00, j, o00oo0.eyd3OXAZgV, j, false, 5);
            }
            OooOOOo();
        }
    }

    public final void OooOO0O(o00Ooo o00ooo, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.playbackInfoUpdate.Wja3o2vx62(1);
            }
            this.playbackInfo = this.playbackInfo.BsUTWEAMAI(o00ooo);
        }
        float f2 = o00ooo.o0000OO0;
        C4187Ooooo0o OooO0Oo = this.queue.OooO0Oo();
        while (true) {
            i = 0;
            if (OooO0Oo == null) {
                break;
            }
            OooO[] oooOArr = OooO0Oo.OooO0O0().eyd3OXAZgV;
            int length = oooOArr.length;
            while (i < length) {
                OooO oooO = oooOArr[i];
                if (oooO != null) {
                    oooO.onPlaybackSpeed(f2);
                }
                i++;
            }
            OooO0Oo = OooO0Oo.cWbN6pumKk();
        }
        o0O0O00[] o0o0o00Arr = this.renderers;
        int length2 = o0o0o00Arr.length;
        while (i < length2) {
            o0O0O00 o0o0o00 = o0o0o00Arr[i];
            if (o0o0o00 != null) {
                o0o0o00.Wja3o2vx62(f, o00ooo.o0000OO0);
            }
            i++;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v2, resolved type: com.google.common.collect.ImmutableList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v6, resolved type: com.google.common.collect.ImmutableList} */
    /* JADX WARNING: type inference failed for: r10v0, types: [oOOO0O0O.o0Ooo.o00O0O, oOOO0O0O.o0Ooo.Ooooooo] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00ca  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0OOo0O.o00Oo0 OooOO0o(oOOO0O0O.o0Oo0.OooOo00 r17, long r18, long r20, long r22, boolean r24, int r25) {
        /*
            r16 = this;
            r0 = r16
            r2 = r17
            r5 = r20
            boolean r1 = r0.deliverPendingMessageAtStartPositionRequired
            r3 = 0
            r4 = 1
            if (r1 != 0) goto L_0x0021
            oOOO0O0O.o0OOo0O.o00Oo0 r1 = r0.playbackInfo
            long r7 = r1.OooO
            int r1 = (r18 > r7 ? 1 : (r18 == r7 ? 0 : -1))
            if (r1 != 0) goto L_0x0021
            oOOO0O0O.o0OOo0O.o00Oo0 r1 = r0.playbackInfo
            oOOO0O0O.o0Oo0.OooOo00 r1 = r1.Wja3o2vx62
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
            r16.OooOooO()
            oOOO0O0O.o0OOo0O.o00Oo0 r1 = r0.playbackInfo
            oOOO0O0O.o0Oo0.o0OoOo0 r7 = r1.SJowARcXwM
            oOOO0O0O.o0oOoo00.OooOOo r8 = r1.OyIbF7L6XB
            java.util.List r1 = r1.OooO00o
            oOOO0O0O.o0OOo0O.ooOO r9 = r0.mediaSourceList
            boolean r9 = r9.OyIbF7L6XB()
            if (r9 == 0) goto L_0x0099
            oOOO0O0O.o0OOo0O.OooooOO r1 = r0.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r1 = r1.OooO0Oo()
            if (r1 != 0) goto L_0x0042
            oOOO0O0O.o0Oo0.o0OoOo0 r7 = oOOO0O0O.o0Oo0.o0OoOo0.o0000OO
            goto L_0x0046
        L_0x0042:
            oOOO0O0O.o0Oo0.o0OoOo0 r7 = r1.OooO00o()
        L_0x0046:
            if (r1 != 0) goto L_0x004b
            oOOO0O0O.o0oOoo00.OooOOo r8 = r0.emptyTrackSelectorResult
            goto L_0x004f
        L_0x004b:
            oOOO0O0O.o0oOoo00.OooOOo r8 = r1.OooO0O0()
        L_0x004f:
            oOOO0O0O.o0oOoo00.OooO[] r9 = r8.eyd3OXAZgV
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
            oOOO0O0O.o0OOo0O.Oooo000 r14 = r14.getFormat(r3)
            com.google.android.exoplayer2.metadata.Metadata r14 = r14.o0000o0o
            if (r14 != 0) goto L_0x0073
            com.google.android.exoplayer2.metadata.Metadata r14 = new com.google.android.exoplayer2.metadata.Metadata
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r15 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r3]
            r14.<init>((com.google.android.exoplayer2.metadata.Metadata.Entry[]) r15)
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
            com.google.common.collect.ImmutableList r3 = r10.OoooooO()
            goto L_0x0085
        L_0x0081:
            com.google.common.collect.ImmutableList r3 = com.google.common.collect.ImmutableList.of()
        L_0x0085:
            if (r1 == 0) goto L_0x0095
            oOOO0O0O.o0OOo0O.OooooO0 r4 = r1.R7N8DF4OVS
            long r9 = r4.eyd3OXAZgV
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r9 == 0) goto L_0x0095
            oOOO0O0O.o0OOo0O.OooooO0 r4 = r4.HISPj7KHQ7(r5)
            r1.R7N8DF4OVS = r4
        L_0x0095:
            r13 = r3
        L_0x0096:
            r11 = r7
            r12 = r8
            goto L_0x00b1
        L_0x0099:
            oOOO0O0O.o0OOo0O.o00Oo0 r3 = r0.playbackInfo
            oOOO0O0O.o0Oo0.OooOo00 r3 = r3.Wja3o2vx62
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L_0x00af
            oOOO0O0O.o0Oo0.o0OoOo0 r1 = oOOO0O0O.o0Oo0.o0OoOo0.o0000OO
            oOOO0O0O.o0oOoo00.OooOOo r3 = r0.emptyTrackSelectorResult
            com.google.common.collect.ImmutableList r4 = com.google.common.collect.ImmutableList.of()
            r11 = r1
            r12 = r3
            r13 = r4
            goto L_0x00b1
        L_0x00af:
            r13 = r1
            goto L_0x0096
        L_0x00b1:
            if (r24 == 0) goto L_0x00ba
            oOOO0O0O.o0OOo0O.OooOoOO r1 = r0.playbackInfoUpdate
            r3 = r25
            r1.BsUTWEAMAI(r3)
        L_0x00ba:
            oOOO0O0O.o0OOo0O.o00Oo0 r1 = r0.playbackInfo
            long r3 = r1.OooO0oO
            oOOO0O0O.o0OOo0O.OooooOO r7 = r0.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r7 = r7.cWbN6pumKk()
            r8 = 0
            if (r7 != 0) goto L_0x00ca
            r9 = r8
            goto L_0x00d6
        L_0x00ca:
            long r14 = r0.rendererPositionUs
            long r14 = r7.OooO(r14)
            long r3 = r3 - r14
            long r3 = java.lang.Math.max(r8, r3)
            r9 = r3
        L_0x00d6:
            r2 = r17
            r3 = r18
            r5 = r20
            r7 = r22
            oOOO0O0O.o0OOo0O.o00Oo0 r1 = r1.Wja3o2vx62(r2, r3, r5, r7, r9, r11, r12, r13)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.HISPj7KHQ7.OooOO0o(oOOO0O0O.o0Oo0.OooOo00, long, long, long, boolean, int):oOOO0O0O.o0OOo0O.o00Oo0");
    }

    public final boolean OooOOO0() {
        C4187Ooooo0o cWbN6pumKk = this.queue.cWbN6pumKk();
        if (cWbN6pumKk == null) {
            return false;
        }
        return (!cWbN6pumKk.DxDJysLV5r ? 0 : cWbN6pumKk.HISPj7KHQ7.getNextLoadPositionUs()) != Long.MIN_VALUE;
    }

    public final boolean OooOOOO() {
        C4187Ooooo0o OooO0Oo = this.queue.OooO0Oo();
        long j = OooO0Oo.R7N8DF4OVS.BsUTWEAMAI;
        return OooO0Oo.DxDJysLV5r && (j == C.TIME_UNSET || this.playbackInfo.OooO < j || !Oooooo());
    }

    public final void OooOOOo() {
        boolean z = false;
        if (OooOOO0()) {
            C4187Ooooo0o cWbN6pumKk = this.queue.cWbN6pumKk();
            long nextLoadPositionUs = !cWbN6pumKk.DxDJysLV5r ? 0 : cWbN6pumKk.HISPj7KHQ7.getNextLoadPositionUs();
            C4187Ooooo0o cWbN6pumKk2 = this.queue.cWbN6pumKk();
            long max = cWbN6pumKk2 == null ? 0 : Math.max(0, nextLoadPositionUs - cWbN6pumKk2.OooO(this.rendererPositionUs));
            if (cWbN6pumKk != this.queue.OooO0Oo()) {
                long j = cWbN6pumKk.R7N8DF4OVS.Wja3o2vx62;
            }
            boolean cWbN6pumKk3 = ((C4146OooO0o) this.loadControl).cWbN6pumKk(max, this.mediaClock.getPlaybackParameters().o0000OO0);
            if (!cWbN6pumKk3 && max < PLAYBACK_BUFFER_EMPTY_THRESHOLD_US && (this.backBufferDurationUs > 0 || this.retainBackBufferFromKeyframe)) {
                this.queue.OooO0Oo().HISPj7KHQ7.discardBuffer(this.playbackInfo.OooO, false);
                cWbN6pumKk3 = ((C4146OooO0o) this.loadControl).cWbN6pumKk(max, this.mediaClock.getPlaybackParameters().o0000OO0);
            }
            z = cWbN6pumKk3;
        }
        this.shouldContinueLoading = z;
        if (z) {
            this.queue.cWbN6pumKk().eyd3OXAZgV(this.rendererPositionUs);
        }
        o00Oo0();
    }

    public final void OooOOo() {
        OooO(this.mediaSourceList.R7N8DF4OVS(), true);
    }

    public final void OooOOo0() {
        this.playbackInfoUpdate.DxDJysLV5r(this.playbackInfo);
        if (this.playbackInfoUpdate.hasPendingChange) {
            C4164OooOoo0 oooOoo0 = this.playbackInfoUpdateListener;
            ((oOOO0O0O.o0Oo0Oo.Oooo0) ((OooOOOO) oooOoo0).o0000OO0.playbackInfoUpdateHandler).cWbN6pumKk(new C3419BsUTWEAMAI(25, ((OooOOOO) oooOoo0).o0000OO0, this.playbackInfoUpdate));
            this.playbackInfoUpdate = new C4162OooOoOO(this.playbackInfo);
        }
    }

    public final void OooOOoo() {
        this.playbackInfoUpdate.Wja3o2vx62(1);
        throw null;
    }

    public final void OooOo() {
        this.playbackInfoUpdate.Wja3o2vx62(1);
        OooOoo(false, false, false, true);
        ((C4146OooO0o) this.loadControl).BsUTWEAMAI(false);
        Oooooo0(this.playbackInfo.HISPj7KHQ7.OooO0oo() ? 4 : 2);
        C4211ooOO oooo = this.mediaSourceList;
        OooOO0O oooOO0O = (OooOO0O) this.bandwidthMeter;
        oooOO0O.getClass();
        oooo.OooO0O0(oooOO0O);
        ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).OooO00o(2);
    }

    public final void OooOo0() {
        ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).OooO00o(22);
    }

    public final void OooOo00(o00Ooo o00ooo) {
        ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).BsUTWEAMAI(16, o00ooo).Wja3o2vx62();
    }

    public final void OooOo0O() {
        ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).OooO00o(10);
    }

    public final void OooOo0o() {
        ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).eyd3OXAZgV(0).Wja3o2vx62();
    }

    public final void OooOoO() {
        OooOoo(true, false, true, false);
        ((C4146OooO0o) this.loadControl).BsUTWEAMAI(true);
        Oooooo0(1);
        this.internalPlaybackThread.quit();
        synchronized (this) {
            this.released = true;
            notifyAll();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0028, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean OooOoO0() {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.released     // Catch:{ all -> 0x0025 }
            if (r0 != 0) goto L_0x0027
            android.os.HandlerThread r0 = r3.internalPlaybackThread     // Catch:{ all -> 0x0025 }
            boolean r0 = r0.isAlive()     // Catch:{ all -> 0x0025 }
            if (r0 != 0) goto L_0x000e
            goto L_0x0027
        L_0x000e:
            oOOO0O0O.o0Oo0Oo.OooOO0 r0 = r3.handler     // Catch:{ all -> 0x0025 }
            oOOO0O0O.o0Oo0Oo.Oooo0 r0 = (oOOO0O0O.o0Oo0Oo.Oooo0) r0     // Catch:{ all -> 0x0025 }
            r1 = 7
            r0.OooO00o(r1)     // Catch:{ all -> 0x0025 }
            oOOO0O0O.o00O00o0.OooOO0 r0 = new oOOO0O0O.o00O00o0.OooOO0     // Catch:{ all -> 0x0025 }
            r1 = 2
            r0.<init>(r3, r1)     // Catch:{ all -> 0x0025 }
            long r1 = r3.releaseTimeoutMs     // Catch:{ all -> 0x0025 }
            r3.o00ooo(r0, r1)     // Catch:{ all -> 0x0025 }
            boolean r0 = r3.released     // Catch:{ all -> 0x0025 }
            monitor-exit(r3)
            return r0
        L_0x0025:
            r0 = move-exception
            goto L_0x002a
        L_0x0027:
            monitor-exit(r3)
            r0 = 1
            return r0
        L_0x002a:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.HISPj7KHQ7.OooOoO0():boolean");
    }

    public final void OooOoOO(int i, int i2, C4544Ooooo00 ooooo00) {
        this.playbackInfoUpdate.Wja3o2vx62(1);
        OooO(this.mediaSourceList.OooO0o(i, i2, ooooo00), false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x010d  */
    /* JADX WARNING: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOoo(boolean r29, boolean r30, boolean r31, boolean r32) {
        /*
            r28 = this;
            r1 = r28
            oOOO0O0O.o0Oo0Oo.OooOO0 r0 = r1.handler
            oOOO0O0O.o0Oo0Oo.Oooo0 r0 = (oOOO0O0O.o0Oo0Oo.Oooo0) r0
            r0.OyIbF7L6XB()
            r2 = 0
            r1.pendingRecoverableRendererError = r2
            r3 = 0
            r1.isRebuffering = r3
            oOOO0O0O.o0OOo0O.OooO0oo r0 = r1.mediaClock
            r0.R7N8DF4OVS()
            r4 = 1000000000000(0xe8d4a51000, double:4.94065645841E-312)
            r1.rendererPositionUs = r4
            oOOO0O0O.o0OOo0O.o0O0O00[] r4 = r1.renderers
            int r5 = r4.length
            r6 = r3
        L_0x001f:
            java.lang.String r7 = "ExoPlayerImplInternal"
            if (r6 >= r5) goto L_0x0034
            r0 = r4[r6]
            r1.SJowARcXwM(r0)     // Catch:{ ExoPlaybackException -> 0x002b, RuntimeException -> 0x0029 }
            goto L_0x0031
        L_0x0029:
            r0 = move-exception
            goto L_0x002c
        L_0x002b:
            r0 = move-exception
        L_0x002c:
            java.lang.String r8 = "Disable failed."
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.DxDJysLV5r(r7, r8, r0)
        L_0x0031:
            int r6 = r6 + 1
            goto L_0x001f
        L_0x0034:
            if (r29 == 0) goto L_0x0055
            oOOO0O0O.o0OOo0O.o0O0O00[] r4 = r1.renderers
            int r5 = r4.length
            r6 = r3
        L_0x003a:
            if (r6 >= r5) goto L_0x0055
            r0 = r4[r6]
            java.util.Set<oOOO0O0O.o0OOo0O.o0O0O00> r8 = r1.renderersToReset
            boolean r8 = r8.remove(r0)
            if (r8 == 0) goto L_0x0052
            oOOO0O0O.o0OOo0O.SJowARcXwM r0 = (oOOO0O0O.o0OOo0O.C4197SJowARcXwM) r0     // Catch:{ RuntimeException -> 0x004c }
            r0.OooOo()     // Catch:{ RuntimeException -> 0x004c }
            goto L_0x0052
        L_0x004c:
            r0 = move-exception
            java.lang.String r8 = "Reset failed."
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.DxDJysLV5r(r7, r8, r0)
        L_0x0052:
            int r6 = r6 + 1
            goto L_0x003a
        L_0x0055:
            r1.enabledRendererCount = r3
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r1.playbackInfo
            oOOO0O0O.o0Oo0.OooOo00 r4 = r0.Wja3o2vx62
            long r5 = r0.OooO
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r1.playbackInfo
            oOOO0O0O.o0Oo0.OooOo00 r0 = r0.Wja3o2vx62
            boolean r0 = r0.HISPj7KHQ7()
            if (r0 != 0) goto L_0x0085
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r1.playbackInfo
            oOOO0O0O.o0OOo0O.o00000o0 r7 = r1.period
            oOOO0O0O.o0Oo0.OooOo00 r8 = r0.Wja3o2vx62
            oOOO0O0O.o0OOo0O.o00000oO r0 = r0.HISPj7KHQ7
            boolean r9 = r0.OooO0oo()
            if (r9 != 0) goto L_0x0085
            java.lang.Object r8 = r8.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o00000o0 r0 = r0.SJowARcXwM(r8, r7)
            boolean r0 = r0.o0000Oo
            if (r0 == 0) goto L_0x0080
            goto L_0x0085
        L_0x0080:
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r1.playbackInfo
            long r7 = r0.OooO
            goto L_0x0089
        L_0x0085:
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r1.playbackInfo
            long r7 = r0.eyd3OXAZgV
        L_0x0089:
            if (r30 == 0) goto L_0x00b6
            r1.pendingInitialSeekPosition = r2
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r1.playbackInfo
            oOOO0O0O.o0OOo0O.o00000oO r0 = r0.HISPj7KHQ7
            android.util.Pair r0 = r1.OooO0Oo(r0)
            java.lang.Object r4 = r0.first
            oOOO0O0O.o0Oo0.OooOo00 r4 = (oOOO0O0O.o0Oo0.OooOo00) r4
            java.lang.Object r0 = r0.second
            java.lang.Long r0 = (java.lang.Long) r0
            long r5 = r0.longValue()
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r1.playbackInfo
            oOOO0O0O.o0Oo0.OooOo00 r0 = r0.Wja3o2vx62
            boolean r0 = r4.equals(r0)
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 != 0) goto L_0x00b6
            r0 = 1
        L_0x00b1:
            r17 = r4
            r25 = r5
            goto L_0x00b8
        L_0x00b6:
            r0 = r3
            goto L_0x00b1
        L_0x00b8:
            oOOO0O0O.o0OOo0O.OooooOO r4 = r1.queue
            r4.DxDJysLV5r()
            r1.shouldContinueLoading = r3
            oOOO0O0O.o0OOo0O.o00Oo0 r3 = new oOOO0O0O.o0OOo0O.o00Oo0
            oOOO0O0O.o0OOo0O.o00Oo0 r4 = r1.playbackInfo
            oOOO0O0O.o0OOo0O.o00000oO r5 = r4.HISPj7KHQ7
            int r11 = r4.BsUTWEAMAI
            if (r32 == 0) goto L_0x00cb
        L_0x00c9:
            r12 = r2
            goto L_0x00ce
        L_0x00cb:
            com.google.android.exoplayer2.ExoPlaybackException r2 = r4.R7N8DF4OVS
            goto L_0x00c9
        L_0x00ce:
            if (r0 == 0) goto L_0x00d4
            oOOO0O0O.o0Oo0.o0OoOo0 r2 = oOOO0O0O.o0Oo0.o0OoOo0.o0000OO
        L_0x00d2:
            r14 = r2
            goto L_0x00d7
        L_0x00d4:
            oOOO0O0O.o0Oo0.o0OoOo0 r2 = r4.SJowARcXwM
            goto L_0x00d2
        L_0x00d7:
            if (r0 == 0) goto L_0x00dd
            oOOO0O0O.o0oOoo00.OooOOo r2 = r1.emptyTrackSelectorResult
        L_0x00db:
            r15 = r2
            goto L_0x00e0
        L_0x00dd:
            oOOO0O0O.o0oOoo00.OooOOo r2 = r4.OyIbF7L6XB
            goto L_0x00db
        L_0x00e0:
            if (r0 == 0) goto L_0x00e9
            com.google.common.collect.ImmutableList r0 = com.google.common.collect.ImmutableList.of()
        L_0x00e6:
            r16 = r0
            goto L_0x00ec
        L_0x00e9:
            java.util.List r0 = r4.OooO00o
            goto L_0x00e6
        L_0x00ec:
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r1.playbackInfo
            boolean r2 = r0.OooO0OO
            r18 = r2
            int r2 = r0.OooO0Oo
            r19 = r2
            oOOO0O0O.o0OOo0O.o00Ooo r0 = r0.OooO0o0
            r20 = r0
            r27 = 0
            r13 = 0
            r23 = 0
            r4 = r3
            r6 = r17
            r9 = r25
            r21 = r25
            r4.<init>(r5, r6, r7, r9, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r23, r25, r27)
            r1.playbackInfo = r3
            if (r31 == 0) goto L_0x0112
            oOOO0O0O.o0OOo0O.ooOO r0 = r1.mediaSourceList
            r0.OooO0Oo()
        L_0x0112:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.HISPj7KHQ7.OooOoo(boolean, boolean, boolean, boolean):void");
    }

    public final void OooOoo0() {
        float f = this.mediaClock.getPlaybackParameters().o0000OO0;
        C4187Ooooo0o OooO0Oo = this.queue.OooO0Oo();
        C4187Ooooo0o OooO0o0 = this.queue.OooO0o0();
        boolean z = true;
        while (OooO0Oo != null && OooO0Oo.DxDJysLV5r) {
            C4854OooOOo OooO0o = OooO0Oo.OooO0o(f, this.playbackInfo.HISPj7KHQ7);
            C4854OooOOo OooO0O0 = OooO0Oo.OooO0O0();
            if (OooO0O0 != null) {
                int length = OooO0O0.eyd3OXAZgV.length;
                OooO[] oooOArr = OooO0o.eyd3OXAZgV;
                if (length == oooOArr.length) {
                    int i = 0;
                    while (i < oooOArr.length) {
                        if (OooO0o.HISPj7KHQ7(OooO0O0, i)) {
                            i++;
                        }
                    }
                    if (OooO0Oo == OooO0o0) {
                        z = false;
                    }
                    OooO0Oo = OooO0Oo.cWbN6pumKk();
                }
            }
            if (z) {
                C4187Ooooo0o OooO0Oo2 = this.queue.OooO0Oo();
                boolean OooOO0o = this.queue.OooOO0o(OooO0Oo2);
                boolean[] zArr = new boolean[this.renderers.length];
                long Wja3o2vx62 = OooO0Oo2.Wja3o2vx62(OooO0o, this.playbackInfo.OooO, OooOO0o, zArr);
                o00Oo0 o00oo0 = this.playbackInfo;
                boolean z2 = (o00oo0.BsUTWEAMAI == 4 || Wja3o2vx62 == o00oo0.OooO) ? false : true;
                o00Oo0 o00oo02 = this.playbackInfo;
                C4187Ooooo0o ooooo0o = OooO0Oo2;
                boolean[] zArr2 = zArr;
                this.playbackInfo = OooOO0o(o00oo02.Wja3o2vx62, Wja3o2vx62, o00oo02.eyd3OXAZgV, o00oo02.DxDJysLV5r, z2, 5);
                if (z2) {
                    OooOooo(Wja3o2vx62);
                }
                boolean[] zArr3 = new boolean[this.renderers.length];
                int i2 = 0;
                while (true) {
                    o0O0O00[] o0o0o00Arr = this.renderers;
                    if (i2 >= o0o0o00Arr.length) {
                        break;
                    }
                    o0O0O00 o0o0o00 = o0o0o00Arr[i2];
                    boolean OooOOO = OooOOO(o0o0o00);
                    zArr3[i2] = OooOOO;
                    C4541OoooOo0 ooooOo0 = ooooo0o.eyd3OXAZgV[i2];
                    if (OooOOO) {
                        C4197SJowARcXwM sJowARcXwM = (C4197SJowARcXwM) o0o0o00;
                        if (ooooOo0 != sJowARcXwM.OooO0oO()) {
                            SJowARcXwM(sJowARcXwM);
                        } else if (zArr2[i2]) {
                            sJowARcXwM.OooOoO0(this.rendererPositionUs, false);
                            i2++;
                        }
                    }
                    i2++;
                }
                OooO00o(zArr3);
            } else {
                this.queue.OooOO0o(OooO0Oo);
                if (OooO0Oo.DxDJysLV5r) {
                    OooO0Oo.HISPj7KHQ7(OooO0o, Math.max(OooO0Oo.R7N8DF4OVS.Wja3o2vx62, OooO0Oo.OooO(this.rendererPositionUs)));
                }
            }
            OooO0oo(true);
            if (this.playbackInfo.BsUTWEAMAI != 4) {
                OooOOOo();
                o00Ooo();
                ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).OooO00o(2);
                return;
            }
            return;
        }
    }

    public final void OooOooO() {
        C4187Ooooo0o OooO0Oo = this.queue.OooO0Oo();
        this.pendingPauseAtEndOfPeriod = OooO0Oo != null && OooO0Oo.R7N8DF4OVS.SJowARcXwM && this.pauseAtEndOfWindow;
    }

    public final void OooOooo(long j) {
        C4187Ooooo0o OooO0Oo = this.queue.OooO0Oo();
        long OooOO0 = OooO0Oo == null ? j + 1000000000000L : OooO0Oo.OooOO0(j);
        this.rendererPositionUs = OooOO0;
        this.mediaClock.DxDJysLV5r(OooOO0);
        for (o0O0O00 o0o0o00 : this.renderers) {
            if (OooOOO(o0o0o00)) {
                ((C4197SJowARcXwM) o0o0o00).OooOoO0(this.rendererPositionUs, false);
            }
        }
        for (C4187Ooooo0o OooO0Oo2 = this.queue.OooO0Oo(); OooO0Oo2 != null; OooO0Oo2 = OooO0Oo2.cWbN6pumKk()) {
            for (OooO oooO : OooO0Oo2.OooO0O0().eyd3OXAZgV) {
                if (oooO != null) {
                    oooO.HISPj7KHQ7();
                }
            }
        }
    }

    public final void Oooo(o0OOO0o o0ooo0o) {
        if (o0ooo0o.R7N8DF4OVS() == C.TIME_UNSET) {
            OoooO00(o0ooo0o);
        } else if (this.playbackInfo.HISPj7KHQ7.OooO0oo()) {
            this.pendingMessages.add(new C4160OooOoO(o0ooo0o));
        } else {
            C4160OooOoO oooOoO = new C4160OooOoO(o0ooo0o);
            C4204o00000oO o00000oo = this.playbackInfo.HISPj7KHQ7;
            if (Oooo00O(oooOoO, o00000oo, o00000oo, this.repeatMode, this.shuffleModeEnabled, this.window, this.period)) {
                this.pendingMessages.add(oooOoO);
                Collections.sort(this.pendingMessages);
                return;
            }
            o0ooo0o.OooO0O0(false);
        }
    }

    public final void Oooo00o(C4204o00000oO o00000oo, C4204o00000oO o00000oo2) {
        if (!o00000oo.OooO0oo() || !o00000oo2.OooO0oo()) {
            for (int size = this.pendingMessages.size() - 1; size >= 0; size--) {
                if (!Oooo00O(this.pendingMessages.get(size), o00000oo, o00000oo2, this.repeatMode, this.shuffleModeEnabled, this.window, this.period)) {
                    this.pendingMessages.get(size).o0000OO0.OooO0O0(false);
                    this.pendingMessages.remove(size);
                }
            }
            Collections.sort(this.pendingMessages);
        }
    }

    public final void Oooo0OO(C4204o00000oO o00000oo, int i, long j) {
        ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).BsUTWEAMAI(3, new C4163OooOoo(o00000oo, i, j)).Wja3o2vx62();
    }

    public final void Oooo0o(C4163OooOoo oooOoo) {
        long j;
        long j2;
        boolean z;
        OooOo00 oooOo00;
        long j3;
        long j4;
        long j5;
        o00Oo0 o00oo0;
        int i;
        C4163OooOoo oooOoo2 = oooOoo;
        boolean z2 = true;
        this.playbackInfoUpdate.Wja3o2vx62(1);
        Pair Oooo0 = Oooo0(this.playbackInfo.HISPj7KHQ7, oooOoo, true, this.repeatMode, this.shuffleModeEnabled, this.window, this.period);
        if (Oooo0 == null) {
            Pair OooO0Oo = OooO0Oo(this.playbackInfo.HISPj7KHQ7);
            oooOo00 = (OooOo00) OooO0Oo.first;
            long longValue = ((Long) OooO0Oo.second).longValue();
            z = !this.playbackInfo.HISPj7KHQ7.OooO0oo();
            j = longValue;
            j2 = -9223372036854775807L;
        } else {
            Object obj = Oooo0.first;
            long longValue2 = ((Long) Oooo0.second).longValue();
            long j6 = oooOoo2.eyd3OXAZgV == C.TIME_UNSET ? -9223372036854775807L : longValue2;
            OooOo00 OooOOO = this.queue.OooOOO(this.playbackInfo.HISPj7KHQ7, obj, longValue2);
            if (OooOOO.HISPj7KHQ7()) {
                this.playbackInfo.HISPj7KHQ7.SJowARcXwM(OooOOO.HISPj7KHQ7, this.period);
                j = this.period.OooO00o(OooOOO.Wja3o2vx62) == OooOOO.eyd3OXAZgV ? this.period.cWbN6pumKk() : 0;
                j2 = j6;
                oooOo00 = OooOOO;
                z = true;
            } else {
                j = longValue2;
                j2 = j6;
                z = oooOoo2.eyd3OXAZgV == C.TIME_UNSET;
                oooOo00 = OooOOO;
            }
        }
        try {
            if (this.playbackInfo.HISPj7KHQ7.OooO0oo()) {
                this.pendingInitialSeekPosition = oooOoo2;
            } else if (Oooo0 == null) {
                if (this.playbackInfo.BsUTWEAMAI != 1) {
                    Oooooo0(4);
                }
                OooOoo(false, true, false, true);
            } else {
                if (oooOo00.equals(this.playbackInfo.Wja3o2vx62)) {
                    C4187Ooooo0o OooO0Oo2 = this.queue.OooO0Oo();
                    long cWbN6pumKk = (OooO0Oo2 == null || !OooO0Oo2.DxDJysLV5r || j == 0) ? j : OooO0Oo2.HISPj7KHQ7.cWbN6pumKk(j, this.seekParameters);
                    if (C4650Oooo0o0.OooOoOO(cWbN6pumKk) == C4650Oooo0o0.OooOoOO(this.playbackInfo.OooO) && ((i = o00oo0.BsUTWEAMAI) == 2 || i == 3)) {
                        long j7 = (o00oo0 = this.playbackInfo).OooO;
                        this.playbackInfo = OooOO0o(oooOo00, j7, j2, j7, z, 2);
                        return;
                    }
                    j5 = cWbN6pumKk;
                } else {
                    j5 = j;
                }
                long Oooo0oO = Oooo0oO(oooOo00, j5, this.queue.OooO0Oo() != this.queue.OooO0o0(), this.playbackInfo.BsUTWEAMAI == 4);
                if (j == Oooo0oO) {
                    z2 = false;
                }
                boolean z3 = z2 | z;
                try {
                    o00Oo0 o00oo02 = this.playbackInfo;
                    C4204o00000oO o00000oo = o00oo02.HISPj7KHQ7;
                    o00o0O(o00000oo, oooOo00, o00000oo, o00oo02.Wja3o2vx62, j2);
                    z = z3;
                    j4 = Oooo0oO;
                    this.playbackInfo = OooOO0o(oooOo00, j4, j2, j4, z, 2);
                } catch (Throwable th) {
                    th = th;
                    z = z3;
                    j3 = Oooo0oO;
                    this.playbackInfo = OooOO0o(oooOo00, j3, j2, j3, z, 2);
                    throw th;
                }
            }
            j4 = j;
            this.playbackInfo = OooOO0o(oooOo00, j4, j2, j4, z, 2);
        } catch (Throwable th2) {
            th = th2;
            j3 = j;
            this.playbackInfo = OooOO0o(oooOo00, j3, j2, j3, z, 2);
            throw th;
        }
    }

    public final void Oooo0o0(boolean z) {
        OooOo00 oooOo00 = this.queue.OooO0Oo().R7N8DF4OVS.HISPj7KHQ7;
        long Oooo0oO = Oooo0oO(oooOo00, this.playbackInfo.OooO, true, false);
        if (Oooo0oO != this.playbackInfo.OooO) {
            o00Oo0 o00oo0 = this.playbackInfo;
            this.playbackInfo = OooOO0o(oooOo00, Oooo0oO, o00oo0.eyd3OXAZgV, o00oo0.DxDJysLV5r, z, 5);
        }
    }

    public final long Oooo0oO(OooOo00 oooOo00, long j, boolean z, boolean z2) {
        o00O0O();
        this.isRebuffering = false;
        if (z2 || this.playbackInfo.BsUTWEAMAI == 3) {
            Oooooo0(2);
        }
        C4187Ooooo0o OooO0Oo = this.queue.OooO0Oo();
        C4187Ooooo0o ooooo0o = OooO0Oo;
        while (ooooo0o != null && !oooOo00.equals(ooooo0o.R7N8DF4OVS.HISPj7KHQ7)) {
            ooooo0o = ooooo0o.cWbN6pumKk();
        }
        if (z || OooO0Oo != ooooo0o || (ooooo0o != null && ooooo0o.OooOO0(j) < 0)) {
            for (o0O0O00 SJowARcXwM : this.renderers) {
                SJowARcXwM(SJowARcXwM);
            }
            if (ooooo0o != null) {
                while (this.queue.OooO0Oo() != ooooo0o) {
                    this.queue.Wja3o2vx62();
                }
                this.queue.OooOO0o(ooooo0o);
                ooooo0o.OooO0oo();
                OooO00o(new boolean[this.renderers.length]);
            }
        }
        if (ooooo0o != null) {
            this.queue.OooOO0o(ooooo0o);
            if (!ooooo0o.DxDJysLV5r) {
                ooooo0o.R7N8DF4OVS = ooooo0o.R7N8DF4OVS.Wja3o2vx62(j);
            } else if (ooooo0o.BsUTWEAMAI) {
                C4513OooOOo0 oooOOo0 = ooooo0o.HISPj7KHQ7;
                j = oooOOo0.seekToUs(j);
                oooOOo0.discardBuffer(j - this.backBufferDurationUs, this.retainBackBufferFromKeyframe);
            }
            OooOooo(j);
            OooOOOo();
        } else {
            this.queue.DxDJysLV5r();
            OooOooo(j);
        }
        OooO0oo(false);
        ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).OooO00o(2);
        return j;
    }

    public final synchronized void Oooo0oo(o0OOO0o o0ooo0o) {
        if (!this.released) {
            if (this.internalPlaybackThread.isAlive()) {
                ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).BsUTWEAMAI(14, o0ooo0o).Wja3o2vx62();
                return;
            }
        }
        C4632OooOOOo.R7N8DF4OVS(TAG, "Ignoring messages sent after release.");
        o0ooo0o.OooO0O0(false);
    }

    public final void OoooO(C4161OooOoO0 oooOoO0) {
        this.playbackInfoUpdate.Wja3o2vx62(1);
        if (oooOoO0.windowIndex != -1) {
            this.pendingInitialSeekPosition = new C4163OooOoo(new o0Oo0oo(oooOoO0.mediaSourceHolders, oooOoO0.shuffleOrder), oooOoO0.windowIndex, oooOoO0.positionUs);
        }
        OooO(this.mediaSourceList.OooO0oo(oooOoO0.mediaSourceHolders, oooOoO0.shuffleOrder), false);
    }

    public final void OoooO0(o0OOO0o o0ooo0o) {
        Looper eyd3OXAZgV = o0ooo0o.eyd3OXAZgV();
        if (!eyd3OXAZgV.getThread().isAlive()) {
            C4632OooOOOo.R7N8DF4OVS("TAG", "Trying to send message on a dead thread.");
            o0ooo0o.OooO0O0(false);
            return;
        }
        ((C4646Oooo00O) this.clock).HISPj7KHQ7(eyd3OXAZgV, (Handler.Callback) null).cWbN6pumKk(new C3419BsUTWEAMAI(26, this, o0ooo0o));
    }

    public final void OoooO00(o0OOO0o o0ooo0o) {
        if (o0ooo0o.eyd3OXAZgV() == this.playbackLooper) {
            cWbN6pumKk(o0ooo0o);
            int i = this.playbackInfo.BsUTWEAMAI;
            if (i == 3 || i == 2) {
                ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).OooO00o(2);
                return;
            }
            return;
        }
        ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).BsUTWEAMAI(15, o0ooo0o).Wja3o2vx62();
    }

    public final void OoooO0O(boolean z, AtomicBoolean atomicBoolean) {
        if (this.foregroundMode != z) {
            this.foregroundMode = z;
            if (!z) {
                for (o0O0O00 o0o0o00 : this.renderers) {
                    if (!OooOOO(o0o0o00) && this.renderersToReset.remove(o0o0o00)) {
                        ((C4197SJowARcXwM) o0o0o00).OooOo();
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

    public final void OoooOO0(int i, long j, ArrayList arrayList, C4544Ooooo00 ooooo00) {
        ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).BsUTWEAMAI(17, new C4161OooOoO0(i, j, arrayList, ooooo00)).Wja3o2vx62();
    }

    public final void OoooOOO(boolean z) {
        this.pauseAtEndOfWindow = z;
        OooOooO();
        if (this.pendingPauseAtEndOfPeriod && this.queue.OooO0o0() != this.queue.OooO0Oo()) {
            Oooo0o0(true);
            OooO0oo(false);
        }
    }

    public final void OoooOOo(int i, boolean z) {
        ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).DxDJysLV5r(1, z ? 1 : 0, i).Wja3o2vx62();
    }

    public final void OoooOo0(int i, int i2, boolean z, boolean z2) {
        this.playbackInfoUpdate.Wja3o2vx62(z2 ? 1 : 0);
        this.playbackInfoUpdate.eyd3OXAZgV(i2);
        this.playbackInfo = this.playbackInfo.eyd3OXAZgV(i, z);
        this.isRebuffering = false;
        for (C4187Ooooo0o OooO0Oo = this.queue.OooO0Oo(); OooO0Oo != null; OooO0Oo = OooO0Oo.cWbN6pumKk()) {
            for (OooO oooO : OooO0Oo.OooO0O0().eyd3OXAZgV) {
                if (oooO != null) {
                    oooO.Wja3o2vx62(z);
                }
            }
        }
        if (!Oooooo()) {
            o00O0O();
            o00Ooo();
            return;
        }
        int i3 = this.playbackInfo.BsUTWEAMAI;
        if (i3 == 3) {
            Ooooooo();
            ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).OooO00o(2);
        } else if (i3 == 2) {
            ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).OooO00o(2);
        }
    }

    public final void OoooOoO(o00Ooo o00ooo) {
        ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).BsUTWEAMAI(4, o00ooo).Wja3o2vx62();
    }

    public final void OoooOoo(o00Ooo o00ooo) {
        this.mediaClock.eyd3OXAZgV(o00ooo);
        o00Ooo playbackParameters = this.mediaClock.getPlaybackParameters();
        OooOO0O(playbackParameters, playbackParameters.o0000OO0, true, true);
    }

    public final void Ooooo00(int i) {
        ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).DxDJysLV5r(11, i, 0).Wja3o2vx62();
    }

    public final void Ooooo0o(int i) {
        this.repeatMode = i;
        if (!this.queue.OooOOo(this.playbackInfo.HISPj7KHQ7, i)) {
            Oooo0o0(true);
        }
        OooO0oo(false);
    }

    public final void OooooO0(boolean z) {
        ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).DxDJysLV5r(12, z ? 1 : 0, 0).Wja3o2vx62();
    }

    public final void OooooOO(boolean z) {
        this.shuffleModeEnabled = z;
        if (!this.queue.OooOOoo(this.playbackInfo.HISPj7KHQ7, z)) {
            Oooo0o0(true);
        }
        OooO0oo(false);
    }

    public final void OooooOo(C4544Ooooo00 ooooo00) {
        this.playbackInfoUpdate.Wja3o2vx62(1);
        OooO(this.mediaSourceList.OooO(ooooo00), false);
    }

    public final boolean Oooooo() {
        o00Oo0 o00oo0 = this.playbackInfo;
        return o00oo0.OooO0OO && o00oo0.OooO0Oo == 0;
    }

    public final void Oooooo0(int i) {
        o00Oo0 o00oo0 = this.playbackInfo;
        if (o00oo0.BsUTWEAMAI != i) {
            if (i != 2) {
                this.playbackMaybeBecameStuckAtMs = C.TIME_UNSET;
            }
            this.playbackInfo = o00oo0.R7N8DF4OVS(i);
        }
    }

    public final boolean OoooooO(C4204o00000oO o00000oo, OooOo00 oooOo00) {
        if (oooOo00.HISPj7KHQ7() || o00000oo.OooO0oo()) {
            return false;
        }
        o00000oo.OooO0o(o00000oo.SJowARcXwM(oooOo00.HISPj7KHQ7, this.period).o0000OOO, this.window);
        if (!this.window.Wja3o2vx62()) {
            return false;
        }
        o0000Ooo o0000ooo = this.window;
        return o0000ooo.o0000o0O && o0000ooo.o0000Oo != C.TIME_UNSET;
    }

    public final void Ooooooo() {
        this.isRebuffering = false;
        this.mediaClock.BsUTWEAMAI();
        for (o0O0O00 o0o0o00 : this.renderers) {
            if (OooOOO(o0o0o00)) {
                ((C4197SJowARcXwM) o0o0o00).OooOoo0();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:267:0x04c9, code lost:
        if (((oOOO0O0O.o0OOo0O.C4146OooO0o) r9).SJowARcXwM(r5, r10.mediaClock.getPlaybackParameters().o0000OO0, r10.isRebuffering, r27) != false) goto L_0x043a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:229:0x0419  */
    /* JADX WARNING: Removed duplicated region for block: B:230:0x0421  */
    /* JADX WARNING: Removed duplicated region for block: B:294:0x0530  */
    /* JADX WARNING: Removed duplicated region for block: B:312:0x0574  */
    /* JADX WARNING: Removed duplicated region for block: B:313:0x057c  */
    /* JADX WARNING: Removed duplicated region for block: B:322:0x05b5  */
    /* JADX WARNING: Removed duplicated region for block: B:323:0x05b7  */
    /* JADX WARNING: Removed duplicated region for block: B:333:0x05cb  */
    /* JADX WARNING: Removed duplicated region for block: B:339:0x0628 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OyIbF7L6XB() {
        /*
            r46 = this;
            r10 = r46
            oOOO0O0O.o0Oo0Oo.eyd3OXAZgV r0 = r10.clock
            oOOO0O0O.o0Oo0Oo.Oooo00O r0 = (oOOO0O0O.o0Oo0Oo.C4646Oooo00O) r0
            r0.getClass()
            long r11 = android.os.SystemClock.uptimeMillis()
            oOOO0O0O.o0Oo0Oo.OooOO0 r0 = r10.handler
            oOOO0O0O.o0Oo0Oo.Oooo0 r0 = (oOOO0O0O.o0Oo0Oo.Oooo0) r0
            r0.OyIbF7L6XB()
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r10.playbackInfo
            oOOO0O0O.o0OOo0O.o00000oO r0 = r0.HISPj7KHQ7
            boolean r0 = r0.OooO0oo()
            r15 = 0
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 != 0) goto L_0x0334
            oOOO0O0O.o0OOo0O.ooOO r0 = r10.mediaSourceList
            boolean r0 = r0.OyIbF7L6XB()
            if (r0 != 0) goto L_0x002e
            goto L_0x0334
        L_0x002e:
            oOOO0O0O.o0OOo0O.OooooOO r0 = r10.queue
            long r1 = r10.rendererPositionUs
            r0.OooOO0O(r1)
            oOOO0O0O.o0OOo0O.OooooOO r0 = r10.queue
            boolean r0 = r0.OooOOOO()
            if (r0 == 0) goto L_0x0080
            oOOO0O0O.o0OOo0O.OooooOO r0 = r10.queue
            long r1 = r10.rendererPositionUs
            oOOO0O0O.o0OOo0O.o00Oo0 r3 = r10.playbackInfo
            oOOO0O0O.o0OOo0O.OooooO0 r0 = r0.OooO0OO(r1, r3)
            if (r0 == 0) goto L_0x0080
            oOOO0O0O.o0OOo0O.OooooOO r1 = r10.queue
            oOOO0O0O.o0OOo0O.o000OOo[] r2 = r10.rendererCapabilities
            oOOO0O0O.o0oOoo00.OooOOo0 r3 = r10.trackSelector
            oOOO0O0O.o0OOo0O.Oooo0O0 r4 = r10.loadControl
            oOOO0O0O.o0OOo0O.OooO0o r4 = (oOOO0O0O.o0OOo0O.C4146OooO0o) r4
            oOOO0O0O.o0Oo0Oo0.OooO0oo r19 = r4.Wja3o2vx62()
            oOOO0O0O.o0OOo0O.ooOO r4 = r10.mediaSourceList
            oOOO0O0O.o0oOoo00.OooOOo r5 = r10.emptyTrackSelectorResult
            r16 = r1
            r17 = r2
            r18 = r3
            r20 = r4
            r21 = r0
            r22 = r5
            oOOO0O0O.o0OOo0O.Ooooo0o r1 = r16.BsUTWEAMAI(r17, r18, r19, r20, r21, r22)
            oOOO0O0O.o0Oo0.OooOOo0 r2 = r1.HISPj7KHQ7
            long r3 = r0.Wja3o2vx62
            r2.DxDJysLV5r(r10, r3)
            oOOO0O0O.o0OOo0O.OooooOO r0 = r10.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r0 = r0.OooO0Oo()
            if (r0 != r1) goto L_0x007d
            r10.OooOooo(r3)
        L_0x007d:
            r10.OooO0oo(r15)
        L_0x0080:
            boolean r0 = r10.shouldContinueLoading
            if (r0 == 0) goto L_0x008e
            boolean r0 = r46.OooOOO0()
            r10.shouldContinueLoading = r0
            r46.o00Oo0()
            goto L_0x0091
        L_0x008e:
            r46.OooOOOo()
        L_0x0091:
            oOOO0O0O.o0OOo0O.OooooOO r0 = r10.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r0 = r0.OooO0o0()
            if (r0 != 0) goto L_0x009b
            goto L_0x0210
        L_0x009b:
            oOOO0O0O.o0OOo0O.Ooooo0o r1 = r0.cWbN6pumKk()
            if (r1 == 0) goto L_0x01c2
            boolean r1 = r10.pendingPauseAtEndOfPeriod
            if (r1 == 0) goto L_0x00a7
            goto L_0x01c2
        L_0x00a7:
            oOOO0O0O.o0OOo0O.OooooOO r1 = r10.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r1 = r1.OooO0o0()
            boolean r2 = r1.DxDJysLV5r
            if (r2 != 0) goto L_0x00b3
            goto L_0x0210
        L_0x00b3:
            r2 = r15
        L_0x00b4:
            oOOO0O0O.o0OOo0O.o0O0O00[] r3 = r10.renderers
            int r4 = r3.length
            if (r2 >= r4) goto L_0x00f4
            r3 = r3[r2]
            oOOO0O0O.o0Oo0.OoooOo0[] r4 = r1.eyd3OXAZgV
            r4 = r4[r2]
            oOOO0O0O.o0OOo0O.SJowARcXwM r3 = (oOOO0O0O.o0OOo0O.C4197SJowARcXwM) r3
            oOOO0O0O.o0Oo0.OoooOo0 r5 = r3.OooO0oO()
            if (r5 != r4) goto L_0x0210
            if (r4 == 0) goto L_0x00f1
            boolean r4 = r3.OooOO0()
            if (r4 != 0) goto L_0x00f1
            oOOO0O0O.o0OOo0O.Ooooo0o r4 = r1.cWbN6pumKk()
            oOOO0O0O.o0OOo0O.OooooO0 r5 = r1.R7N8DF4OVS
            boolean r5 = r5.R7N8DF4OVS
            if (r5 == 0) goto L_0x0210
            boolean r5 = r4.DxDJysLV5r
            if (r5 == 0) goto L_0x0210
            boolean r5 = r3 instanceof oOOO0O0O.o0Oo0O0.C4564OooO0oo
            if (r5 != 0) goto L_0x00f1
            boolean r5 = r3 instanceof com.google.android.exoplayer2.metadata.HISPj7KHQ7
            if (r5 != 0) goto L_0x00f1
            long r5 = r3.OooO0o0()
            long r3 = r4.OyIbF7L6XB()
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 < 0) goto L_0x0210
        L_0x00f1:
            int r2 = r2 + 1
            goto L_0x00b4
        L_0x00f4:
            oOOO0O0O.o0OOo0O.Ooooo0o r1 = r0.cWbN6pumKk()
            boolean r1 = r1.DxDJysLV5r
            if (r1 != 0) goto L_0x010c
            long r1 = r10.rendererPositionUs
            oOOO0O0O.o0OOo0O.Ooooo0o r3 = r0.cWbN6pumKk()
            long r3 = r3.OyIbF7L6XB()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L_0x010c
            goto L_0x0210
        L_0x010c:
            oOOO0O0O.o0oOoo00.OooOOo r5 = r0.OooO0O0()
            oOOO0O0O.o0OOo0O.OooooOO r1 = r10.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r6 = r1.eyd3OXAZgV()
            oOOO0O0O.o0oOoo00.OooOOo r4 = r6.OooO0O0()
            oOOO0O0O.o0OOo0O.o00Oo0 r1 = r10.playbackInfo
            oOOO0O0O.o0OOo0O.o00000oO r3 = r1.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.OooooO0 r1 = r6.R7N8DF4OVS
            oOOO0O0O.o0Oo0.OooOo00 r2 = r1.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.OooooO0 r0 = r0.R7N8DF4OVS
            oOOO0O0O.o0Oo0.OooOo00 r1 = r0.HISPj7KHQ7
            r16 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0 = r46
            r18 = r1
            r1 = r3
            r15 = r4
            r4 = r18
            r9 = r5
            r13 = r6
            r5 = r16
            r0.o00o0O(r1, r2, r3, r4, r5)
            boolean r0 = r13.DxDJysLV5r
            if (r0 == 0) goto L_0x016b
            oOOO0O0O.o0Oo0.OooOOo0 r0 = r13.HISPj7KHQ7
            long r0 = r0.readDiscontinuity()
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 == 0) goto L_0x016b
            long r0 = r13.OyIbF7L6XB()
            oOOO0O0O.o0OOo0O.o0O0O00[] r2 = r10.renderers
            int r3 = r2.length
            r4 = 0
        L_0x0150:
            if (r4 >= r3) goto L_0x0210
            r5 = r2[r4]
            oOOO0O0O.o0OOo0O.SJowARcXwM r5 = (oOOO0O0O.o0OOo0O.C4197SJowARcXwM) r5
            oOOO0O0O.o0Oo0.OoooOo0 r6 = r5.OooO0oO()
            if (r6 == 0) goto L_0x0168
            r5.OooOoO()
            boolean r6 = r5 instanceof oOOO0O0O.o0Oo0O0.C4564OooO0oo
            if (r6 == 0) goto L_0x0168
            oOOO0O0O.o0Oo0O0.OooO0oo r5 = (oOOO0O0O.o0Oo0O0.C4564OooO0oo) r5
            r5.Oooo0(r0)
        L_0x0168:
            int r4 = r4 + 1
            goto L_0x0150
        L_0x016b:
            r0 = 0
        L_0x016c:
            oOOO0O0O.o0OOo0O.o0O0O00[] r1 = r10.renderers
            int r1 = r1.length
            if (r0 >= r1) goto L_0x0210
            boolean r1 = r9.Wja3o2vx62(r0)
            boolean r2 = r15.Wja3o2vx62(r0)
            if (r1 == 0) goto L_0x01bf
            oOOO0O0O.o0OOo0O.o0O0O00[] r1 = r10.renderers
            r1 = r1[r0]
            oOOO0O0O.o0OOo0O.SJowARcXwM r1 = (oOOO0O0O.o0OOo0O.C4197SJowARcXwM) r1
            boolean r1 = r1.OooOO0o()
            if (r1 != 0) goto L_0x01bf
            oOOO0O0O.o0OOo0O.o000OOo[] r1 = r10.rendererCapabilities
            r1 = r1[r0]
            oOOO0O0O.o0OOo0O.SJowARcXwM r1 = (oOOO0O0O.o0OOo0O.C4197SJowARcXwM) r1
            int r1 = r1.OooO()
            r3 = -2
            if (r1 != r3) goto L_0x0196
            r1 = 1
            goto L_0x0197
        L_0x0196:
            r1 = 0
        L_0x0197:
            oOOO0O0O.o0OOo0O.o000000[] r3 = r9.Wja3o2vx62
            r3 = r3[r0]
            oOOO0O0O.o0OOo0O.o000000[] r4 = r15.Wja3o2vx62
            r4 = r4[r0]
            if (r2 == 0) goto L_0x01a9
            boolean r2 = r4.equals(r3)
            if (r2 == 0) goto L_0x01a9
            if (r1 == 0) goto L_0x01bf
        L_0x01a9:
            oOOO0O0O.o0OOo0O.o0O0O00[] r1 = r10.renderers
            r1 = r1[r0]
            long r2 = r13.OyIbF7L6XB()
            oOOO0O0O.o0OOo0O.SJowARcXwM r1 = (oOOO0O0O.o0OOo0O.C4197SJowARcXwM) r1
            r1.OooOoO()
            boolean r4 = r1 instanceof oOOO0O0O.o0Oo0O0.C4564OooO0oo
            if (r4 == 0) goto L_0x01bf
            oOOO0O0O.o0Oo0O0.OooO0oo r1 = (oOOO0O0O.o0Oo0O0.C4564OooO0oo) r1
            r1.Oooo0(r2)
        L_0x01bf:
            int r0 = r0 + 1
            goto L_0x016c
        L_0x01c2:
            oOOO0O0O.o0OOo0O.OooooO0 r1 = r0.R7N8DF4OVS
            boolean r1 = r1.OyIbF7L6XB
            if (r1 != 0) goto L_0x01cc
            boolean r1 = r10.pendingPauseAtEndOfPeriod
            if (r1 == 0) goto L_0x0210
        L_0x01cc:
            r1 = 0
        L_0x01cd:
            oOOO0O0O.o0OOo0O.o0O0O00[] r2 = r10.renderers
            int r3 = r2.length
            if (r1 >= r3) goto L_0x0210
            r2 = r2[r1]
            oOOO0O0O.o0Oo0.OoooOo0[] r3 = r0.eyd3OXAZgV
            r3 = r3[r1]
            if (r3 == 0) goto L_0x020d
            oOOO0O0O.o0OOo0O.SJowARcXwM r2 = (oOOO0O0O.o0OOo0O.C4197SJowARcXwM) r2
            oOOO0O0O.o0Oo0.OoooOo0 r4 = r2.OooO0oO()
            if (r4 != r3) goto L_0x020d
            boolean r3 = r2.OooOO0()
            if (r3 == 0) goto L_0x020d
            oOOO0O0O.o0OOo0O.OooooO0 r3 = r0.R7N8DF4OVS
            long r3 = r3.BsUTWEAMAI
            int r5 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r5 == 0) goto L_0x0200
            r5 = -9223372036854775808
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L_0x0200
            long r3 = r0.SJowARcXwM()
            oOOO0O0O.o0OOo0O.OooooO0 r5 = r0.R7N8DF4OVS
            long r5 = r5.BsUTWEAMAI
            long r3 = r3 + r5
            goto L_0x0201
        L_0x0200:
            r3 = r7
        L_0x0201:
            r2.OooOoO()
            boolean r5 = r2 instanceof oOOO0O0O.o0Oo0O0.C4564OooO0oo
            if (r5 == 0) goto L_0x020d
            oOOO0O0O.o0Oo0O0.OooO0oo r2 = (oOOO0O0O.o0Oo0O0.C4564OooO0oo) r2
            r2.Oooo0(r3)
        L_0x020d:
            int r1 = r1 + 1
            goto L_0x01cd
        L_0x0210:
            oOOO0O0O.o0OOo0O.OooooOO r0 = r10.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r0 = r0.OooO0o0()
            if (r0 == 0) goto L_0x02a3
            oOOO0O0O.o0OOo0O.OooooOO r1 = r10.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r1 = r1.OooO0Oo()
            if (r1 == r0) goto L_0x02a3
            boolean r0 = r0.cWbN6pumKk
            if (r0 == 0) goto L_0x0226
            goto L_0x02a3
        L_0x0226:
            oOOO0O0O.o0OOo0O.OooooOO r0 = r10.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r0 = r0.OooO0o0()
            oOOO0O0O.o0oOoo00.OooOOo r1 = r0.OooO0O0()
            r2 = 0
            r3 = 0
        L_0x0232:
            oOOO0O0O.o0OOo0O.o0O0O00[] r4 = r10.renderers
            int r5 = r4.length
            if (r2 >= r5) goto L_0x0298
            r4 = r4[r2]
            boolean r5 = OooOOO(r4)
            if (r5 != 0) goto L_0x0240
            goto L_0x0295
        L_0x0240:
            oOOO0O0O.o0OOo0O.SJowARcXwM r4 = (oOOO0O0O.o0OOo0O.C4197SJowARcXwM) r4
            oOOO0O0O.o0Oo0.OoooOo0 r5 = r4.OooO0oO()
            oOOO0O0O.o0Oo0.OoooOo0[] r6 = r0.eyd3OXAZgV
            r9 = r6[r2]
            if (r5 == r9) goto L_0x024e
            r5 = 1
            goto L_0x024f
        L_0x024e:
            r5 = 0
        L_0x024f:
            boolean r9 = r1.Wja3o2vx62(r2)
            if (r9 == 0) goto L_0x0258
            if (r5 != 0) goto L_0x0258
            goto L_0x0295
        L_0x0258:
            boolean r5 = r4.OooOO0o()
            if (r5 != 0) goto L_0x028a
            oOOO0O0O.o0oOoo00.OooO[] r5 = r1.eyd3OXAZgV
            r5 = r5[r2]
            if (r5 == 0) goto L_0x0269
            int r9 = r5.length()
            goto L_0x026a
        L_0x0269:
            r9 = 0
        L_0x026a:
            oOOO0O0O.o0OOo0O.Oooo000[] r13 = new oOOO0O0O.o0OOo0O.Oooo000[r9]
            r14 = 0
        L_0x026d:
            if (r14 >= r9) goto L_0x0278
            oOOO0O0O.o0OOo0O.Oooo000 r15 = r5.getFormat(r14)
            r13[r14] = r15
            int r14 = r14 + 1
            goto L_0x026d
        L_0x0278:
            r24 = r6[r2]
            long r25 = r0.OyIbF7L6XB()
            long r27 = r0.SJowARcXwM()
            r22 = r4
            r23 = r13
            r22.OooOo0o(r23, r24, r25, r27)
            goto L_0x0295
        L_0x028a:
            boolean r5 = r4.isEnded()
            if (r5 == 0) goto L_0x0294
            r10.SJowARcXwM(r4)
            goto L_0x0295
        L_0x0294:
            r3 = 1
        L_0x0295:
            int r2 = r2 + 1
            goto L_0x0232
        L_0x0298:
            r2 = 1
            r0 = r3 ^ 1
            if (r0 == 0) goto L_0x02a3
            int r0 = r4.length
            boolean[] r0 = new boolean[r0]
            r10.OooO00o(r0)
        L_0x02a3:
            r0 = 0
        L_0x02a4:
            boolean r1 = r46.Oooooo()
            if (r1 != 0) goto L_0x02ac
            goto L_0x0334
        L_0x02ac:
            boolean r1 = r10.pendingPauseAtEndOfPeriod
            if (r1 == 0) goto L_0x02b2
            goto L_0x0334
        L_0x02b2:
            oOOO0O0O.o0OOo0O.OooooOO r1 = r10.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r1 = r1.OooO0Oo()
            if (r1 != 0) goto L_0x02bc
            goto L_0x0334
        L_0x02bc:
            oOOO0O0O.o0OOo0O.Ooooo0o r1 = r1.cWbN6pumKk()
            if (r1 == 0) goto L_0x0334
            long r2 = r10.rendererPositionUs
            long r4 = r1.OyIbF7L6XB()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto L_0x0334
            boolean r1 = r1.cWbN6pumKk
            if (r1 == 0) goto L_0x0334
            if (r0 == 0) goto L_0x02d5
            r46.OooOOo0()
        L_0x02d5:
            oOOO0O0O.o0OOo0O.OooooOO r0 = r10.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r0 = r0.Wja3o2vx62()
            r0.getClass()
            oOOO0O0O.o0OOo0O.o00Oo0 r1 = r10.playbackInfo
            oOOO0O0O.o0Oo0.OooOo00 r1 = r1.Wja3o2vx62
            java.lang.Object r1 = r1.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.OooooO0 r2 = r0.R7N8DF4OVS
            oOOO0O0O.o0Oo0.OooOo00 r2 = r2.HISPj7KHQ7
            java.lang.Object r2 = r2.HISPj7KHQ7
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0309
            oOOO0O0O.o0OOo0O.o00Oo0 r1 = r10.playbackInfo
            oOOO0O0O.o0Oo0.OooOo00 r1 = r1.Wja3o2vx62
            int r2 = r1.Wja3o2vx62
            r3 = -1
            if (r2 != r3) goto L_0x0309
            oOOO0O0O.o0OOo0O.OooooO0 r2 = r0.R7N8DF4OVS
            oOOO0O0O.o0Oo0.OooOo00 r2 = r2.HISPj7KHQ7
            int r4 = r2.Wja3o2vx62
            if (r4 != r3) goto L_0x0309
            int r1 = r1.BsUTWEAMAI
            int r2 = r2.BsUTWEAMAI
            if (r1 == r2) goto L_0x0309
            r1 = 1
            goto L_0x030a
        L_0x0309:
            r1 = 0
        L_0x030a:
            oOOO0O0O.o0OOo0O.OooooO0 r0 = r0.R7N8DF4OVS
            oOOO0O0O.o0Oo0.OooOo00 r2 = r0.HISPj7KHQ7
            r9 = 1
            r13 = r1 ^ 1
            long r14 = r0.Wja3o2vx62
            long r4 = r0.eyd3OXAZgV
            r16 = 0
            r0 = r46
            r1 = r2
            r2 = r14
            r6 = r14
            r8 = r13
            r13 = r9
            r9 = r16
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r0.OooOO0o(r1, r2, r4, r6, r8, r9)
            r10.playbackInfo = r0
            r46.OooOooO()
            r46.o00Ooo()
            r0 = r13
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            goto L_0x02a4
        L_0x0334:
            r13 = 1
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r10.playbackInfo
            int r0 = r0.BsUTWEAMAI
            if (r0 == r13) goto L_0x0652
            r1 = 4
            if (r0 != r1) goto L_0x0340
            goto L_0x0652
        L_0x0340:
            oOOO0O0O.o0OOo0O.OooooOO r0 = r10.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r0 = r0.OooO0Oo()
            r2 = 10
            if (r0 != 0) goto L_0x0353
            oOOO0O0O.o0Oo0Oo.OooOO0 r0 = r10.handler
            long r11 = r11 + r2
            oOOO0O0O.o0Oo0Oo.Oooo0 r0 = (oOOO0O0O.o0Oo0Oo.Oooo0) r0
            r0.OooO0O0(r11)
            return
        L_0x0353:
            java.lang.String r4 = "doSomeWork"
            oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOO0(r4)
            r46.o00Ooo()
            boolean r4 = r0.DxDJysLV5r
            r5 = 1000(0x3e8, double:4.94E-321)
            if (r4 == 0) goto L_0x03d4
            long r7 = android.os.SystemClock.elapsedRealtime()
            long r7 = r7 * r5
            oOOO0O0O.o0Oo0.OooOOo0 r4 = r0.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o00Oo0 r9 = r10.playbackInfo
            long r14 = r9.OooO
            long r2 = r10.backBufferDurationUs
            long r14 = r14 - r2
            boolean r2 = r10.retainBackBufferFromKeyframe
            r4.discardBuffer(r14, r2)
            r2 = r13
            r9 = r2
            r3 = 0
        L_0x0377:
            oOOO0O0O.o0OOo0O.o0O0O00[] r4 = r10.renderers
            int r14 = r4.length
            if (r3 >= r14) goto L_0x03db
            r4 = r4[r3]
            boolean r14 = OooOOO(r4)
            if (r14 != 0) goto L_0x0385
            goto L_0x03d0
        L_0x0385:
            long r14 = r10.rendererPositionUs
            r4.render(r14, r7)
            if (r9 == 0) goto L_0x0394
            boolean r9 = r4.isEnded()
            if (r9 == 0) goto L_0x0394
            r9 = r13
            goto L_0x0395
        L_0x0394:
            r9 = 0
        L_0x0395:
            oOOO0O0O.o0Oo0.OoooOo0[] r14 = r0.eyd3OXAZgV
            r14 = r14[r3]
            r15 = r4
            oOOO0O0O.o0OOo0O.SJowARcXwM r15 = (oOOO0O0O.o0OOo0O.C4197SJowARcXwM) r15
            oOOO0O0O.o0Oo0.OoooOo0 r13 = r15.OooO0oO()
            if (r14 == r13) goto L_0x03a4
            r13 = 1
            goto L_0x03a5
        L_0x03a4:
            r13 = 0
        L_0x03a5:
            if (r13 != 0) goto L_0x03af
            boolean r14 = r15.OooOO0()
            if (r14 == 0) goto L_0x03af
            r14 = 1
            goto L_0x03b0
        L_0x03af:
            r14 = 0
        L_0x03b0:
            if (r13 != 0) goto L_0x03c3
            if (r14 != 0) goto L_0x03c3
            boolean r13 = r4.isReady()
            if (r13 != 0) goto L_0x03c3
            boolean r4 = r4.isEnded()
            if (r4 == 0) goto L_0x03c1
            goto L_0x03c3
        L_0x03c1:
            r4 = 0
            goto L_0x03c4
        L_0x03c3:
            r4 = 1
        L_0x03c4:
            if (r2 == 0) goto L_0x03ca
            if (r4 == 0) goto L_0x03ca
            r2 = 1
            goto L_0x03cb
        L_0x03ca:
            r2 = 0
        L_0x03cb:
            if (r4 != 0) goto L_0x03d0
            r15.OooOOO()
        L_0x03d0:
            int r3 = r3 + 1
            r13 = 1
            goto L_0x0377
        L_0x03d4:
            oOOO0O0O.o0Oo0.OooOOo0 r2 = r0.HISPj7KHQ7
            r2.maybeThrowPrepareError()
            r2 = 1
            r9 = 1
        L_0x03db:
            oOOO0O0O.o0OOo0O.OooooO0 r3 = r0.R7N8DF4OVS
            long r3 = r3.BsUTWEAMAI
            if (r9 == 0) goto L_0x03f8
            boolean r7 = r0.DxDJysLV5r
            if (r7 == 0) goto L_0x03f8
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r9 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r9 == 0) goto L_0x03f6
            oOOO0O0O.o0OOo0O.o00Oo0 r9 = r10.playbackInfo
            long r13 = r9.OooO
            int r3 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r3 > 0) goto L_0x03fd
        L_0x03f6:
            r9 = 1
            goto L_0x03fe
        L_0x03f8:
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x03fd:
            r9 = 0
        L_0x03fe:
            if (r9 == 0) goto L_0x040f
            boolean r3 = r10.pendingPauseAtEndOfPeriod
            if (r3 == 0) goto L_0x040f
            r3 = 0
            r10.pendingPauseAtEndOfPeriod = r3
            oOOO0O0O.o0OOo0O.o00Oo0 r4 = r10.playbackInfo
            int r4 = r4.OooO0Oo
            r13 = 5
            r10.OoooOo0(r4, r13, r3, r3)
        L_0x040f:
            r3 = 2
            r4 = 3
            if (r9 == 0) goto L_0x0421
            oOOO0O0O.o0OOo0O.OooooO0 r9 = r0.R7N8DF4OVS
            boolean r9 = r9.OyIbF7L6XB
            if (r9 == 0) goto L_0x0421
            r10.Oooooo0(r1)
            r46.o00O0O()
            goto L_0x052a
        L_0x0421:
            oOOO0O0O.o0OOo0O.o00Oo0 r9 = r10.playbackInfo
            int r13 = r9.BsUTWEAMAI
            if (r13 != r3) goto L_0x04df
            int r13 = r10.enabledRendererCount
            if (r13 != 0) goto L_0x0431
            boolean r9 = r46.OooOOOO()
            goto L_0x04cd
        L_0x0431:
            if (r2 != 0) goto L_0x0436
        L_0x0433:
            r9 = 0
            goto L_0x04cd
        L_0x0436:
            boolean r13 = r9.cWbN6pumKk
            if (r13 != 0) goto L_0x043d
        L_0x043a:
            r9 = 1
            goto L_0x04cd
        L_0x043d:
            oOOO0O0O.o0OOo0O.o00000oO r9 = r9.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.OooooOO r13 = r10.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r13 = r13.OooO0Oo()
            oOOO0O0O.o0OOo0O.OooooO0 r13 = r13.R7N8DF4OVS
            oOOO0O0O.o0Oo0.OooOo00 r13 = r13.HISPj7KHQ7
            boolean r9 = r10.OoooooO(r9, r13)
            if (r9 == 0) goto L_0x045a
            oOOO0O0O.o0OOo0O.Oooo0 r9 = r10.livePlaybackSpeedControl
            oOOO0O0O.o0OOo0O.OooO0o0 r9 = (oOOO0O0O.o0OOo0O.C4147OooO0o0) r9
            long r13 = r9.Wja3o2vx62()
            r27 = r13
            goto L_0x045c
        L_0x045a:
            r27 = r7
        L_0x045c:
            oOOO0O0O.o0OOo0O.OooooOO r9 = r10.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r9 = r9.cWbN6pumKk()
            boolean r13 = r9.DxDJysLV5r
            if (r13 == 0) goto L_0x047e
            boolean r13 = r9.BsUTWEAMAI
            if (r13 == 0) goto L_0x0476
            oOOO0O0O.o0Oo0.OooOOo0 r13 = r9.HISPj7KHQ7
            long r13 = r13.getBufferedPositionUs()
            r20 = -9223372036854775808
            int r13 = (r13 > r20 ? 1 : (r13 == r20 ? 0 : -1))
            if (r13 != 0) goto L_0x047e
        L_0x0476:
            oOOO0O0O.o0OOo0O.OooooO0 r13 = r9.R7N8DF4OVS
            boolean r13 = r13.OyIbF7L6XB
            if (r13 == 0) goto L_0x047e
            r13 = 1
            goto L_0x047f
        L_0x047e:
            r13 = 0
        L_0x047f:
            oOOO0O0O.o0OOo0O.OooooO0 r14 = r9.R7N8DF4OVS
            oOOO0O0O.o0Oo0.OooOo00 r14 = r14.HISPj7KHQ7
            boolean r14 = r14.HISPj7KHQ7()
            if (r14 == 0) goto L_0x048f
            boolean r9 = r9.DxDJysLV5r
            if (r9 != 0) goto L_0x048f
            r9 = 1
            goto L_0x0490
        L_0x048f:
            r9 = 0
        L_0x0490:
            if (r13 != 0) goto L_0x043a
            if (r9 != 0) goto L_0x043a
            oOOO0O0O.o0OOo0O.Oooo0O0 r9 = r10.loadControl
            oOOO0O0O.o0OOo0O.o00Oo0 r13 = r10.playbackInfo
            long r13 = r13.OooO0oO
            oOOO0O0O.o0OOo0O.OooooOO r15 = r10.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r15 = r15.cWbN6pumKk()
            r5 = 0
            if (r15 != 0) goto L_0x04a7
        L_0x04a4:
            r23 = r5
            goto L_0x04b3
        L_0x04a7:
            long r7 = r10.rendererPositionUs
            long r7 = r15.OooO(r7)
            long r13 = r13 - r7
            long r5 = java.lang.Math.max(r5, r13)
            goto L_0x04a4
        L_0x04b3:
            oOOO0O0O.o0OOo0O.OooO0oo r5 = r10.mediaClock
            oOOO0O0O.o0OOo0O.o00Ooo r5 = r5.getPlaybackParameters()
            float r5 = r5.o0000OO0
            boolean r6 = r10.isRebuffering
            r22 = r9
            oOOO0O0O.o0OOo0O.OooO0o r22 = (oOOO0O0O.o0OOo0O.C4146OooO0o) r22
            r25 = r5
            r26 = r6
            boolean r5 = r22.SJowARcXwM(r23, r25, r26, r27)
            if (r5 == 0) goto L_0x0433
            goto L_0x043a
        L_0x04cd:
            if (r9 == 0) goto L_0x04df
            r10.Oooooo0(r4)
            r2 = 0
            r10.pendingRecoverableRendererError = r2
            boolean r2 = r46.Oooooo()
            if (r2 == 0) goto L_0x052a
            r46.Ooooooo()
            goto L_0x052a
        L_0x04df:
            oOOO0O0O.o0OOo0O.o00Oo0 r5 = r10.playbackInfo
            int r5 = r5.BsUTWEAMAI
            if (r5 != r4) goto L_0x052a
            int r5 = r10.enabledRendererCount
            if (r5 != 0) goto L_0x04f0
            boolean r2 = r46.OooOOOO()
            if (r2 == 0) goto L_0x04f2
            goto L_0x052a
        L_0x04f0:
            if (r2 != 0) goto L_0x052a
        L_0x04f2:
            boolean r2 = r46.Oooooo()
            r10.isRebuffering = r2
            r10.Oooooo0(r3)
            boolean r2 = r10.isRebuffering
            if (r2 == 0) goto L_0x0527
            oOOO0O0O.o0OOo0O.OooooOO r2 = r10.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r2 = r2.OooO0Oo()
        L_0x0505:
            if (r2 == 0) goto L_0x0520
            oOOO0O0O.o0oOoo00.OooOOo r5 = r2.OooO0O0()
            oOOO0O0O.o0oOoo00.OooO[] r5 = r5.eyd3OXAZgV
            int r6 = r5.length
            r7 = 0
        L_0x050f:
            if (r7 >= r6) goto L_0x051b
            r8 = r5[r7]
            if (r8 == 0) goto L_0x0518
            r8.eyd3OXAZgV()
        L_0x0518:
            int r7 = r7 + 1
            goto L_0x050f
        L_0x051b:
            oOOO0O0O.o0OOo0O.Ooooo0o r2 = r2.cWbN6pumKk()
            goto L_0x0505
        L_0x0520:
            oOOO0O0O.o0OOo0O.Oooo0 r2 = r10.livePlaybackSpeedControl
            oOOO0O0O.o0OOo0O.OooO0o0 r2 = (oOOO0O0O.o0OOo0O.C4147OooO0o0) r2
            r2.DxDJysLV5r()
        L_0x0527:
            r46.o00O0O()
        L_0x052a:
            oOOO0O0O.o0OOo0O.o00Oo0 r2 = r10.playbackInfo
            int r2 = r2.BsUTWEAMAI
            if (r2 != r3) goto L_0x0571
            r2 = 0
        L_0x0531:
            oOOO0O0O.o0OOo0O.o0O0O00[] r5 = r10.renderers
            int r6 = r5.length
            if (r2 >= r6) goto L_0x055a
            r5 = r5[r2]
            boolean r5 = OooOOO(r5)
            if (r5 == 0) goto L_0x0557
            oOOO0O0O.o0OOo0O.o0O0O00[] r5 = r10.renderers
            r5 = r5[r2]
            oOOO0O0O.o0OOo0O.SJowARcXwM r5 = (oOOO0O0O.o0OOo0O.C4197SJowARcXwM) r5
            oOOO0O0O.o0Oo0.OoooOo0 r5 = r5.OooO0oO()
            oOOO0O0O.o0Oo0.OoooOo0[] r6 = r0.eyd3OXAZgV
            r6 = r6[r2]
            if (r5 != r6) goto L_0x0557
            oOOO0O0O.o0OOo0O.o0O0O00[] r5 = r10.renderers
            r5 = r5[r2]
            oOOO0O0O.o0OOo0O.SJowARcXwM r5 = (oOOO0O0O.o0OOo0O.C4197SJowARcXwM) r5
            r5.OooOOO()
        L_0x0557:
            int r2 = r2 + 1
            goto L_0x0531
        L_0x055a:
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r10.playbackInfo
            boolean r2 = r0.cWbN6pumKk
            if (r2 != 0) goto L_0x0571
            long r5 = r0.OooO0oo
            r7 = 500000(0x7a120, double:2.47033E-318)
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 >= 0) goto L_0x0571
            boolean r0 = r46.OooOOO0()
            if (r0 == 0) goto L_0x0571
            r9 = 1
            goto L_0x0572
        L_0x0571:
            r9 = 0
        L_0x0572:
            if (r9 != 0) goto L_0x057c
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10.playbackMaybeBecameStuckAtMs = r5
            goto L_0x05a9
        L_0x057c:
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r7 = r10.playbackMaybeBecameStuckAtMs
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x0595
            oOOO0O0O.o0Oo0Oo.eyd3OXAZgV r0 = r10.clock
            oOOO0O0O.o0Oo0Oo.Oooo00O r0 = (oOOO0O0O.o0Oo0Oo.C4646Oooo00O) r0
            r0.getClass()
            long r5 = android.os.SystemClock.elapsedRealtime()
            r10.playbackMaybeBecameStuckAtMs = r5
            goto L_0x05a9
        L_0x0595:
            oOOO0O0O.o0Oo0Oo.eyd3OXAZgV r0 = r10.clock
            oOOO0O0O.o0Oo0Oo.Oooo00O r0 = (oOOO0O0O.o0Oo0Oo.C4646Oooo00O) r0
            r0.getClass()
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r7 = r10.playbackMaybeBecameStuckAtMs
            long r5 = r5 - r7
            r7 = 4000(0xfa0, double:1.9763E-320)
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 >= 0) goto L_0x064a
        L_0x05a9:
            boolean r0 = r46.Oooooo()
            if (r0 == 0) goto L_0x05b7
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r10.playbackInfo
            int r0 = r0.BsUTWEAMAI
            if (r0 != r4) goto L_0x05b7
            r9 = 1
            goto L_0x05b8
        L_0x05b7:
            r9 = 0
        L_0x05b8:
            boolean r0 = r10.offloadSchedulingEnabled
            if (r0 == 0) goto L_0x05c4
            boolean r0 = r10.requestForRendererSleep
            if (r0 == 0) goto L_0x05c4
            if (r9 == 0) goto L_0x05c4
            r0 = 1
            goto L_0x05c5
        L_0x05c4:
            r0 = 0
        L_0x05c5:
            oOOO0O0O.o0OOo0O.o00Oo0 r2 = r10.playbackInfo
            boolean r5 = r2.OooO0o
            if (r5 == r0) goto L_0x061a
            oOOO0O0O.o0OOo0O.o00Oo0 r5 = new oOOO0O0O.o0OOo0O.o00Oo0
            r22 = r5
            oOOO0O0O.o0OOo0O.o00000oO r6 = r2.HISPj7KHQ7
            r23 = r6
            oOOO0O0O.o0Oo0.OooOo00 r6 = r2.Wja3o2vx62
            r24 = r6
            long r6 = r2.eyd3OXAZgV
            r25 = r6
            long r6 = r2.DxDJysLV5r
            r27 = r6
            int r6 = r2.BsUTWEAMAI
            r29 = r6
            com.google.android.exoplayer2.ExoPlaybackException r6 = r2.R7N8DF4OVS
            r30 = r6
            boolean r6 = r2.cWbN6pumKk
            r31 = r6
            oOOO0O0O.o0Oo0.o0OoOo0 r6 = r2.SJowARcXwM
            r32 = r6
            oOOO0O0O.o0oOoo00.OooOOo r6 = r2.OyIbF7L6XB
            r33 = r6
            java.util.List r6 = r2.OooO00o
            r34 = r6
            oOOO0O0O.o0Oo0.OooOo00 r6 = r2.OooO0O0
            r35 = r6
            boolean r6 = r2.OooO0OO
            r36 = r6
            int r6 = r2.OooO0Oo
            r37 = r6
            oOOO0O0O.o0OOo0O.o00Ooo r6 = r2.OooO0o0
            r38 = r6
            long r6 = r2.OooO0oO
            r39 = r6
            long r6 = r2.OooO0oo
            r41 = r6
            long r6 = r2.OooO
            r43 = r6
            r45 = r0
            r22.<init>(r23, r24, r25, r27, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r41, r43, r45)
            r10.playbackInfo = r5
        L_0x061a:
            r2 = 0
            r10.requestForRendererSleep = r2
            if (r0 != 0) goto L_0x0646
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r10.playbackInfo
            int r0 = r0.BsUTWEAMAI
            if (r0 != r1) goto L_0x0626
            goto L_0x0646
        L_0x0626:
            if (r9 != 0) goto L_0x063c
            if (r0 != r3) goto L_0x062b
            goto L_0x063c
        L_0x062b:
            if (r0 != r4) goto L_0x0646
            int r0 = r10.enabledRendererCount
            if (r0 == 0) goto L_0x0646
            oOOO0O0O.o0Oo0Oo.OooOO0 r0 = r10.handler
            r1 = 1000(0x3e8, double:4.94E-321)
            long r11 = r11 + r1
            oOOO0O0O.o0Oo0Oo.Oooo0 r0 = (oOOO0O0O.o0Oo0Oo.Oooo0) r0
            r0.OooO0O0(r11)
            goto L_0x0646
        L_0x063c:
            oOOO0O0O.o0Oo0Oo.OooOO0 r0 = r10.handler
            r1 = 10
            long r11 = r11 + r1
            oOOO0O0O.o0Oo0Oo.Oooo0 r0 = (oOOO0O0O.o0Oo0Oo.Oooo0) r0
            r0.OooO0O0(r11)
        L_0x0646:
            oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOo00()
            return
        L_0x064a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Playback stuck buffering and not loading"
            r0.<init>(r1)
            throw r0
        L_0x0652:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.HISPj7KHQ7.OyIbF7L6XB():void");
    }

    public final void R7N8DF4OVS(C4161OooOoO0 oooOoO0, int i) {
        this.playbackInfoUpdate.Wja3o2vx62(1);
        C4211ooOO oooo = this.mediaSourceList;
        if (i == -1) {
            i = oooo.SJowARcXwM();
        }
        OooO(oooo.DxDJysLV5r(i, oooOoO0.mediaSourceHolders, oooOoO0.shuffleOrder), false);
    }

    public final void SJowARcXwM(o0O0O00 o0o0o00) {
        if (OooOOO(o0o0o00)) {
            this.mediaClock.HISPj7KHQ7(o0o0o00);
            C4197SJowARcXwM sJowARcXwM = (C4197SJowARcXwM) o0o0o00;
            if (sJowARcXwM.OooO0o() == 2) {
                sJowARcXwM.OooOoo();
            }
            sJowARcXwM.OyIbF7L6XB();
            this.enabledRendererCount--;
        }
    }

    public final void Wja3o2vx62(C4513OooOOo0 oooOOo0) {
        ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).BsUTWEAMAI(8, oooOOo0).Wja3o2vx62();
    }

    public final boolean handleMessage(Message message) {
        C4187Ooooo0o OooO0o0;
        int i;
        int i2 = 1000;
        try {
            switch (message.what) {
                case 0:
                    OooOo();
                    break;
                case 1:
                    OoooOo0(message.arg2, 1, message.arg1 != 0, true);
                    break;
                case 2:
                    OyIbF7L6XB();
                    break;
                case 3:
                    Oooo0o((C4163OooOoo) message.obj);
                    break;
                case 4:
                    OoooOoo((o00Ooo) message.obj);
                    break;
                case 5:
                    this.seekParameters = (o000000O) message.obj;
                    break;
                case 6:
                    ooOO(false, true);
                    break;
                case 7:
                    OooOoO();
                    return true;
                case 8:
                    OooOO0((C4513OooOOo0) message.obj);
                    break;
                case 9:
                    OooO0o((C4513OooOOo0) message.obj);
                    break;
                case 10:
                    OooOoo0();
                    break;
                case 11:
                    Ooooo0o(message.arg1);
                    break;
                case 12:
                    OooooOO(message.arg1 != 0);
                    break;
                case 13:
                    OoooO0O(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    Oooo((o0OOO0o) message.obj);
                    break;
                case 15:
                    OoooO0((o0OOO0o) message.obj);
                    break;
                case 16:
                    o00Ooo o00ooo = (o00Ooo) message.obj;
                    OooOO0O(o00ooo, o00ooo.o0000OO0, true, false);
                    break;
                case 17:
                    OoooO((C4161OooOoO0) message.obj);
                    break;
                case 18:
                    R7N8DF4OVS((C4161OooOoO0) message.obj, message.arg1);
                    break;
                case 19:
                    C2371HISPj7KHQ7.OooOo00(message.obj);
                    OooOOoo();
                    throw null;
                case 20:
                    OooOoOO(message.arg1, message.arg2, (C4544Ooooo00) message.obj);
                    break;
                case 21:
                    OooooOo((C4544Ooooo00) message.obj);
                    break;
                case 22:
                    OooOOo();
                    break;
                case 23:
                    OoooOOO(message.arg1 != 0);
                    break;
                case 24:
                    o000oOoO(message.arg1 == 1);
                    break;
                case 25:
                    Oooo0o0(true);
                    break;
                default:
                    return false;
            }
        } catch (ExoPlaybackException e) {
            e = e;
            if (e.type == 1 && (OooO0o0 = this.queue.OooO0o0()) != null) {
                e = e.copyWithMediaPeriodId(OooO0o0.R7N8DF4OVS.HISPj7KHQ7);
            }
            if (!e.isRecoverable || this.pendingRecoverableRendererError != null) {
                ExoPlaybackException exoPlaybackException = this.pendingRecoverableRendererError;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.pendingRecoverableRendererError;
                }
                C4632OooOOOo.DxDJysLV5r(TAG, "Playback error", e);
                ooOO(true, false);
                this.playbackInfo = this.playbackInfo.DxDJysLV5r(e);
            } else {
                C4632OooOOOo.cWbN6pumKk(TAG, "Recoverable renderer error", e);
                this.pendingRecoverableRendererError = e;
                oOOO0O0O.o0Oo0Oo.Oooo0 oooo0 = (oOOO0O0O.o0Oo0Oo.Oooo0) this.handler;
                oooo0.OooO0OO(oooo0.BsUTWEAMAI(25, e));
            }
        } catch (DrmSession$DrmSessionException e2) {
            OooO0oO(e2, e2.errorCode);
        } catch (ParserException e3) {
            int i3 = e3.dataType;
            if (i3 == 1) {
                i = e3.contentIsMalformed ? 3001 : 3003;
            } else {
                if (i3 == 4) {
                    i = e3.contentIsMalformed ? 3002 : 3004;
                }
                OooO0oO(e3, i2);
            }
            i2 = i;
            OooO0oO(e3, i2);
        } catch (DataSourceException e4) {
            OooO0oO(e4, e4.reason);
        } catch (BehindLiveWindowException e5) {
            OooO0oO(e5, 1002);
        } catch (IOException e6) {
            OooO0oO(e6, 2000);
        } catch (RuntimeException e7) {
            if ((e7 instanceof IllegalStateException) || (e7 instanceof IllegalArgumentException)) {
                i2 = 1004;
            }
            ExoPlaybackException createForUnexpected = ExoPlaybackException.createForUnexpected(e7, i2);
            C4632OooOOOo.DxDJysLV5r(TAG, "Playback error", createForUnexpected);
            ooOO(true, false);
            this.playbackInfo = this.playbackInfo.DxDJysLV5r(createForUnexpected);
        }
        OooOOo0();
        return true;
    }

    public final void o000oOoO(boolean z) {
        if (z != this.offloadSchedulingEnabled) {
            this.offloadSchedulingEnabled = z;
            if (!z && this.playbackInfo.OooO0o) {
                ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).OooO00o(2);
            }
        }
    }

    public final void o00O0O() {
        this.mediaClock.R7N8DF4OVS();
        for (o0O0O00 o0o0o00 : this.renderers) {
            if (OooOOO(o0o0o00)) {
                C4197SJowARcXwM sJowARcXwM = (C4197SJowARcXwM) o0o0o00;
                if (sJowARcXwM.OooO0o() == 2) {
                    sJowARcXwM.OooOoo();
                }
            }
        }
    }

    public final void o00Oo0() {
        C4187Ooooo0o cWbN6pumKk = this.queue.cWbN6pumKk();
        boolean z = this.shouldContinueLoading || (cWbN6pumKk != null && cWbN6pumKk.HISPj7KHQ7.isLoading());
        o00Oo0 o00oo0 = this.playbackInfo;
        if (z != o00oo0.cWbN6pumKk) {
            o00Oo0 o00oo02 = r2;
            o00Oo0 o00oo03 = new o00Oo0(o00oo0.HISPj7KHQ7, o00oo0.Wja3o2vx62, o00oo0.eyd3OXAZgV, o00oo0.DxDJysLV5r, o00oo0.BsUTWEAMAI, o00oo0.R7N8DF4OVS, z, o00oo0.SJowARcXwM, o00oo0.OyIbF7L6XB, o00oo0.OooO00o, o00oo0.OooO0O0, o00oo0.OooO0OO, o00oo0.OooO0Oo, o00oo0.OooO0o0, o00oo0.OooO0oO, o00oo0.OooO0oo, o00oo0.OooO, o00oo0.OooO0o);
            this.playbackInfo = o00oo02;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:110:0x00cf A[EDGE_INSN: B:110:0x00cf->B:41:0x00cf ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00f7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o00Ooo() {
        /*
            r13 = this;
            oOOO0O0O.o0OOo0O.OooooOO r0 = r13.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r0 = r0.OooO0Oo()
            if (r0 != 0) goto L_0x0009
            return
        L_0x0009:
            boolean r1 = r0.DxDJysLV5r
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 == 0) goto L_0x001a
            oOOO0O0O.o0Oo0.OooOOo0 r1 = r0.HISPj7KHQ7
            long r4 = r1.readDiscontinuity()
            r7 = r4
            goto L_0x001b
        L_0x001a:
            r7 = r2
        L_0x001b:
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r11 = 0
            if (r1 == 0) goto L_0x003d
            r13.OooOooo(r7)
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r13.playbackInfo
            long r0 = r0.OooO
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x0150
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r13.playbackInfo
            oOOO0O0O.o0Oo0.OooOo00 r2 = r0.Wja3o2vx62
            long r5 = r0.eyd3OXAZgV
            r9 = 1
            r10 = 5
            r1 = r13
            r3 = r7
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r1.OooOO0o(r2, r3, r5, r7, r9, r10)
            r13.playbackInfo = r0
            goto L_0x0150
        L_0x003d:
            oOOO0O0O.o0OOo0O.OooO0oo r1 = r13.mediaClock
            oOOO0O0O.o0OOo0O.OooooOO r2 = r13.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r2 = r2.OooO0o0()
            if (r0 == r2) goto L_0x0049
            r2 = 1
            goto L_0x004a
        L_0x0049:
            r2 = r11
        L_0x004a:
            long r1 = r1.cWbN6pumKk(r2)
            r13.rendererPositionUs = r1
            long r0 = r0.OooO(r1)
            oOOO0O0O.o0OOo0O.o00Oo0 r2 = r13.playbackInfo
            long r2 = r2.OooO
            java.util.ArrayList<oOOO0O0O.o0OOo0O.OooOoO> r4 = r13.pendingMessages
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L_0x014c
            oOOO0O0O.o0OOo0O.o00Oo0 r4 = r13.playbackInfo
            oOOO0O0O.o0Oo0.OooOo00 r4 = r4.Wja3o2vx62
            boolean r4 = r4.HISPj7KHQ7()
            if (r4 == 0) goto L_0x006c
            goto L_0x014c
        L_0x006c:
            boolean r4 = r13.deliverPendingMessageAtStartPositionRequired
            if (r4 == 0) goto L_0x0075
            r4 = 1
            long r2 = r2 - r4
            r13.deliverPendingMessageAtStartPositionRequired = r11
        L_0x0075:
            oOOO0O0O.o0OOo0O.o00Oo0 r4 = r13.playbackInfo
            oOOO0O0O.o0OOo0O.o00000oO r5 = r4.HISPj7KHQ7
            oOOO0O0O.o0Oo0.OooOo00 r4 = r4.Wja3o2vx62
            java.lang.Object r4 = r4.HISPj7KHQ7
            int r4 = r5.Wja3o2vx62(r4)
            int r5 = r13.nextPendingMessageIndexHint
            java.util.ArrayList<oOOO0O0O.o0OOo0O.OooOoO> r6 = r13.pendingMessages
            int r6 = r6.size()
            int r5 = java.lang.Math.min(r5, r6)
            r6 = 0
            if (r5 <= 0) goto L_0x009b
            java.util.ArrayList<oOOO0O0O.o0OOo0O.OooOoO> r7 = r13.pendingMessages
            int r8 = r5 + -1
            java.lang.Object r7 = r7.get(r8)
            oOOO0O0O.o0OOo0O.OooOoO r7 = (oOOO0O0O.o0OOo0O.C4160OooOoO) r7
            goto L_0x009c
        L_0x009b:
            r7 = r6
        L_0x009c:
            if (r7 == 0) goto L_0x00be
            int r8 = r7.o0000OO
            if (r8 > r4) goto L_0x00aa
            if (r8 != r4) goto L_0x00be
            long r7 = r7.o0000OOO
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 <= 0) goto L_0x00be
        L_0x00aa:
            int r7 = r5 + -1
            if (r7 <= 0) goto L_0x00b9
            java.util.ArrayList<oOOO0O0O.o0OOo0O.OooOoO> r8 = r13.pendingMessages
            int r5 = r5 + -2
            java.lang.Object r5 = r8.get(r5)
            oOOO0O0O.o0OOo0O.OooOoO r5 = (oOOO0O0O.o0OOo0O.C4160OooOoO) r5
            goto L_0x00ba
        L_0x00b9:
            r5 = r6
        L_0x00ba:
            r12 = r7
            r7 = r5
            r5 = r12
            goto L_0x009c
        L_0x00be:
            java.util.ArrayList<oOOO0O0O.o0OOo0O.OooOoO> r7 = r13.pendingMessages
            int r7 = r7.size()
            if (r5 >= r7) goto L_0x00cf
            java.util.ArrayList<oOOO0O0O.o0OOo0O.OooOoO> r7 = r13.pendingMessages
            java.lang.Object r7 = r7.get(r5)
            oOOO0O0O.o0OOo0O.OooOoO r7 = (oOOO0O0O.o0OOo0O.C4160OooOoO) r7
            goto L_0x00d0
        L_0x00cf:
            r7 = r6
        L_0x00d0:
            if (r7 == 0) goto L_0x00f5
            java.lang.Object r8 = r7.o0000OOo
            if (r8 == 0) goto L_0x00f5
            int r8 = r7.o0000OO
            if (r8 < r4) goto L_0x00e2
            if (r8 != r4) goto L_0x00f5
            long r8 = r7.o0000OOO
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 > 0) goto L_0x00f5
        L_0x00e2:
            int r5 = r5 + 1
            java.util.ArrayList<oOOO0O0O.o0OOo0O.OooOoO> r7 = r13.pendingMessages
            int r7 = r7.size()
            if (r5 >= r7) goto L_0x00cf
            java.util.ArrayList<oOOO0O0O.o0OOo0O.OooOoO> r7 = r13.pendingMessages
            java.lang.Object r7 = r7.get(r5)
            oOOO0O0O.o0OOo0O.OooOoO r7 = (oOOO0O0O.o0OOo0O.C4160OooOoO) r7
            goto L_0x00d0
        L_0x00f5:
            if (r7 == 0) goto L_0x014a
            oOOO0O0O.o0OOo0O.o0OOO0o r8 = r7.o0000OO0
            java.lang.Object r9 = r7.o0000OOo
            if (r9 == 0) goto L_0x014a
            int r9 = r7.o0000OO
            if (r9 != r4) goto L_0x014a
            long r9 = r7.o0000OOO
            int r7 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r7 <= 0) goto L_0x014a
            int r7 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r7 > 0) goto L_0x014a
            r13.OoooO00(r8)     // Catch:{ all -> 0x0136 }
            boolean r7 = r8.Wja3o2vx62()
            if (r7 != 0) goto L_0x011e
            boolean r7 = r8.OooO00o()
            if (r7 == 0) goto L_0x011b
            goto L_0x011e
        L_0x011b:
            int r5 = r5 + 1
            goto L_0x0123
        L_0x011e:
            java.util.ArrayList<oOOO0O0O.o0OOo0O.OooOoO> r7 = r13.pendingMessages
            r7.remove(r5)
        L_0x0123:
            java.util.ArrayList<oOOO0O0O.o0OOo0O.OooOoO> r7 = r13.pendingMessages
            int r7 = r7.size()
            if (r5 >= r7) goto L_0x0134
            java.util.ArrayList<oOOO0O0O.o0OOo0O.OooOoO> r7 = r13.pendingMessages
            java.lang.Object r7 = r7.get(r5)
            oOOO0O0O.o0OOo0O.OooOoO r7 = (oOOO0O0O.o0OOo0O.C4160OooOoO) r7
            goto L_0x00f5
        L_0x0134:
            r7 = r6
            goto L_0x00f5
        L_0x0136:
            r0 = move-exception
            r1 = r0
            boolean r0 = r8.Wja3o2vx62()
            if (r0 != 0) goto L_0x0144
            boolean r0 = r8.OooO00o()
            if (r0 == 0) goto L_0x0149
        L_0x0144:
            java.util.ArrayList<oOOO0O0O.o0OOo0O.OooOoO> r0 = r13.pendingMessages
            r0.remove(r5)
        L_0x0149:
            throw r1
        L_0x014a:
            r13.nextPendingMessageIndexHint = r5
        L_0x014c:
            oOOO0O0O.o0OOo0O.o00Oo0 r2 = r13.playbackInfo
            r2.OooO = r0
        L_0x0150:
            oOOO0O0O.o0OOo0O.OooooOO r0 = r13.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r0 = r0.cWbN6pumKk()
            oOOO0O0O.o0OOo0O.o00Oo0 r1 = r13.playbackInfo
            long r2 = r0.R7N8DF4OVS()
            r1.OooO0oO = r2
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r13.playbackInfo
            long r1 = r0.OooO0oO
            oOOO0O0O.o0OOo0O.OooooOO r3 = r13.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r3 = r3.cWbN6pumKk()
            r4 = 0
            if (r3 != 0) goto L_0x016e
            r1 = r4
            goto L_0x0179
        L_0x016e:
            long r6 = r13.rendererPositionUs
            long r6 = r3.OooO(r6)
            long r1 = r1 - r6
            long r1 = java.lang.Math.max(r4, r1)
        L_0x0179:
            r0.OooO0oo = r1
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r13.playbackInfo
            boolean r1 = r0.OooO0OO
            if (r1 == 0) goto L_0x01f3
            int r1 = r0.BsUTWEAMAI
            r2 = 3
            if (r1 != r2) goto L_0x01f3
            oOOO0O0O.o0OOo0O.o00000oO r1 = r0.HISPj7KHQ7
            oOOO0O0O.o0Oo0.OooOo00 r0 = r0.Wja3o2vx62
            boolean r0 = r13.OoooooO(r1, r0)
            if (r0 == 0) goto L_0x01f3
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r13.playbackInfo
            oOOO0O0O.o0OOo0O.o00Ooo r1 = r0.OooO0o0
            float r1 = r1.o0000OO0
            r2 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L_0x01f3
            oOOO0O0O.o0OOo0O.Oooo0 r1 = r13.livePlaybackSpeedControl
            oOOO0O0O.o0OOo0O.o00000oO r2 = r0.HISPj7KHQ7
            oOOO0O0O.o0Oo0.OooOo00 r3 = r0.Wja3o2vx62
            java.lang.Object r3 = r3.HISPj7KHQ7
            long r6 = r0.OooO
            long r2 = r13.OooO0O0(r2, r3, r6)
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r13.playbackInfo
            long r6 = r0.OooO0oO
            oOOO0O0O.o0OOo0O.OooooOO r0 = r13.queue
            oOOO0O0O.o0OOo0O.Ooooo0o r0 = r0.cWbN6pumKk()
            if (r0 != 0) goto L_0x01b7
            goto L_0x01c2
        L_0x01b7:
            long r8 = r13.rendererPositionUs
            long r8 = r0.OooO(r8)
            long r6 = r6 - r8
            long r4 = java.lang.Math.max(r4, r6)
        L_0x01c2:
            oOOO0O0O.o0OOo0O.OooO0o0 r1 = (oOOO0O0O.o0OOo0O.C4147OooO0o0) r1
            float r0 = r1.HISPj7KHQ7(r2, r4)
            oOOO0O0O.o0OOo0O.OooO0oo r1 = r13.mediaClock
            oOOO0O0O.o0OOo0O.o00Ooo r1 = r1.getPlaybackParameters()
            float r1 = r1.o0000OO0
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 == 0) goto L_0x01f3
            oOOO0O0O.o0OOo0O.OooO0oo r1 = r13.mediaClock
            oOOO0O0O.o0OOo0O.o00Oo0 r2 = r13.playbackInfo
            oOOO0O0O.o0OOo0O.o00Ooo r2 = r2.OooO0o0
            oOOO0O0O.o0OOo0O.o00Ooo r3 = new oOOO0O0O.o0OOo0O.o00Ooo
            float r2 = r2.o0000OO
            r3.<init>(r0, r2)
            r1.eyd3OXAZgV(r3)
            oOOO0O0O.o0OOo0O.o00Oo0 r0 = r13.playbackInfo
            oOOO0O0O.o0OOo0O.o00Ooo r0 = r0.OooO0o0
            oOOO0O0O.o0OOo0O.OooO0oo r1 = r13.mediaClock
            oOOO0O0O.o0OOo0O.o00Ooo r1 = r1.getPlaybackParameters()
            float r1 = r1.o0000OO0
            r13.OooOO0O(r0, r1, r11, r11)
        L_0x01f3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.HISPj7KHQ7.o00Ooo():void");
    }

    public final void o00o0O(C4204o00000oO o00000oo, OooOo00 oooOo00, C4204o00000oO o00000oo2, OooOo00 oooOo002, long j) {
        if (!OoooooO(o00000oo, oooOo00)) {
            o00Ooo o00ooo = oooOo00.HISPj7KHQ7() ? o00Ooo.o0000OOO : this.playbackInfo.OooO0o0;
            if (!this.mediaClock.getPlaybackParameters().equals(o00ooo)) {
                this.mediaClock.eyd3OXAZgV(o00ooo);
                return;
            }
            return;
        }
        C4203o00000o0 o00000o0 = this.period;
        Object obj = oooOo00.HISPj7KHQ7;
        o00000oo.OooO0o(o00000oo.SJowARcXwM(obj, o00000o0).o0000OOO, this.window);
        Oooo0 oooo0 = this.livePlaybackSpeedControl;
        C4179OoooO0O ooooO0O = this.window.o0000o;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        ((C4147OooO0o0) oooo0).BsUTWEAMAI(ooooO0O);
        if (j != C.TIME_UNSET) {
            ((C4147OooO0o0) this.livePlaybackSpeedControl).R7N8DF4OVS(OooO0O0(o00000oo, obj, j));
            return;
        }
        if (!C4650Oooo0o0.HISPj7KHQ7(!o00000oo2.OooO0oo() ? o00000oo2.OooO0o0(o00000oo2.SJowARcXwM(oooOo002.HISPj7KHQ7, this.period).o0000OOO, this.window, 0).o0000OO0 : null, this.window.o0000OO0)) {
            ((C4147OooO0o0) this.livePlaybackSpeedControl).R7N8DF4OVS(C.TIME_UNSET);
        }
    }

    public final synchronized void o00ooo(oOOO0O0O.o00O00o0.OooOO0 oooOO0, long j) {
        ((C4646Oooo00O) this.clock).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() + j;
        boolean z = false;
        while (!Boolean.valueOf(((HISPj7KHQ7) oooOO0.o0000OO).released).booleanValue() && j > 0) {
            try {
                this.clock.getClass();
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            ((C4646Oooo00O) this.clock).getClass();
            j = elapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public final void o0OoOo0() {
        ((oOOO0O0O.o0Oo0Oo.Oooo0) this.handler).eyd3OXAZgV(6).Wja3o2vx62();
    }

    public final void ooOO(boolean z, boolean z2) {
        OooOoo(z || !this.foregroundMode, false, true, false);
        this.playbackInfoUpdate.Wja3o2vx62(z2 ? 1 : 0);
        ((C4146OooO0o) this.loadControl).BsUTWEAMAI(true);
        Oooooo0(1);
    }
}
