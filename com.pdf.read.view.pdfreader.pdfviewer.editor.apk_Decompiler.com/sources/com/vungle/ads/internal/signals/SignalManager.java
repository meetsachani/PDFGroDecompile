package com.vungle.ads.internal.signals;

import android.content.Context;
import com.ironsource.d9;
import com.vungle.ads.ServiceLocator$Companion;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.session.HISPj7KHQ7;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.oO00oO0.o0000OOO;
import oOOO0O0O.oO00oOOo.C7520BsUTWEAMAI;
import oOOO0O0O.oO00oOOo.C7521DxDJysLV5r;
import oOOO0O0O.oO00oOOo.C7524SJowARcXwM;
import oOOO0O0O.oO00oOOo.C7527eyd3OXAZgV;
import oOOO0O0O.oO0OO00O.DxDJysLV5r;
import oOOO0O0O.oO0OO00O.OooOO0O;
import oOOO0O0O.oO0OO0oO.C7768HISPj7KHQ7;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OooOo.C8033Wja3o2vx62;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0ooO0.C8626OooO0Oo;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SignalManager {
    @NotNull
    public static final C7521DxDJysLV5r Companion = new C7521DxDJysLV5r((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String SESSION_COUNT_KEY = "vungle_signal_session_count";
    private static final int SESSION_COUNT_NOT_SET = -1;
    @NotNull
    public static final String SESSION_TIME_KEY = "vungle_signal_session_creation_time";
    public static final int SIGNAL_VERSION = 1;
    @NotNull
    private static final String TAG = "SignalManager";
    public static final long TWENTY_FOUR_HOURS_MILLIS = 86400000;
    @NotNull
    private final Context context;
    @NotNull
    private C7527eyd3OXAZgV currentSession;
    private long enterBackgroundTime;
    private long enterForegroundTime = System.currentTimeMillis();
    @NotNull
    private final C8218SJowARcXwM filePreferences$delegate;
    @NotNull
    private final C8639Wja3o2vx62 json = C8626OooO0Oo.HISPj7KHQ7(SignalManager$json$1.INSTANCE);
    @NotNull
    private ConcurrentHashMap<String, Long> mapOfLastLoadTimes = new ConcurrentHashMap<>();
    private int sessionCount = -1;
    private long sessionDuration;
    private long sessionSeriesCreatedTime;
    @NotNull
    private HISPj7KHQ7 unclosedAdDetector;

    public SignalManager(@NotNull Context context2) {
        C8255OooO0o0.OooOOO0(context2, "context");
        this.context = context2;
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.filePreferences$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new SignalManager$special$$inlined$inject$1(context2));
        registerNotifications();
        this.sessionSeriesCreatedTime = getFilePreferences().getLong(SESSION_TIME_KEY, -1);
        updateSessionCount();
        this.currentSession = new C7527eyd3OXAZgV(this.sessionCount);
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(context2, this.currentSession.getSessionId(), m4380_init_$lambda0(kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new SignalManager$special$$inlined$inject$2(context2))), m4381_init_$lambda1(kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new SignalManager$special$$inlined$inject$3(context2))));
        this.unclosedAdDetector = hISPj7KHQ7;
        this.currentSession.setUnclosedAd(hISPj7KHQ7.retrieveUnclosedAd());
    }

    /* renamed from: _init_$lambda-0  reason: not valid java name */
    private static final C7768HISPj7KHQ7 m4380_init_$lambda0(C8218SJowARcXwM sJowARcXwM) {
        return (C7768HISPj7KHQ7) sJowARcXwM.getValue();
    }

    /* renamed from: _init_$lambda-1  reason: not valid java name */
    private static final OooOO0O m4381_init_$lambda1(C8218SJowARcXwM sJowARcXwM) {
        return (OooOO0O) sJowARcXwM.getValue();
    }

    public static /* synthetic */ void getCurrentSession$vungle_ads_release$annotations() {
    }

    private final void registerNotifications() {
        DxDJysLV5r.Companion.addLifecycleListener(new C7520BsUTWEAMAI(this));
    }

    private final void updateSessionCount() {
        if (this.sessionCount == -1) {
            this.sessionCount = getFilePreferences().getInt(SESSION_COUNT_KEY, 0);
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.sessionSeriesCreatedTime;
        long j2 = currentTimeMillis - j;
        if (j < 0 || j2 >= TWENTY_FOUR_HOURS_MILLIS) {
            this.sessionCount = 1;
            getFilePreferences().put(SESSION_TIME_KEY, currentTimeMillis);
            this.sessionSeriesCreatedTime = currentTimeMillis;
        } else {
            this.sessionCount++;
        }
        getFilePreferences().put(SESSION_COUNT_KEY, this.sessionCount);
        getFilePreferences().apply();
    }

    private final void updateSessionDuration() {
        this.currentSession.setSessionDuration((System.currentTimeMillis() + this.sessionDuration) - this.enterForegroundTime);
    }

    public final void createNewSessionData() {
        updateSessionCount();
        this.currentSession = new C7527eyd3OXAZgV(this.sessionCount);
    }

    @Nullable
    public final String generateSignals() {
        updateSessionDuration();
        try {
            C8639Wja3o2vx62 wja3o2vx62 = this.json;
            return "1:".concat(wja3o2vx62.Wja3o2vx62(C8368OooOo0o.OoooOoo(wja3o2vx62.DxDJysLV5r(), C8256OooO0oO.OooO0Oo(C7527eyd3OXAZgV.class)), this.currentSession));
        } catch (Error | Exception unused) {
            return null;
        }
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final C7527eyd3OXAZgV getCurrentSession$vungle_ads_release() {
        return this.currentSession;
    }

    public final long getEnterBackgroundTime() {
        return this.enterBackgroundTime;
    }

    public final long getEnterForegroundTime() {
        return this.enterForegroundTime;
    }

    @NotNull
    public final C8033Wja3o2vx62 getFilePreferences() {
        return (C8033Wja3o2vx62) this.filePreferences$delegate.getValue();
    }

    @NotNull
    public final ConcurrentHashMap<String, Long> getMapOfLastLoadTimes() {
        return this.mapOfLastLoadTimes;
    }

    public final int getSessionCount() {
        return this.sessionCount;
    }

    public final long getSessionDuration() {
        return this.sessionDuration;
    }

    public final long getSessionSeriesCreatedTime() {
        return this.sessionSeriesCreatedTime;
    }

    @NotNull
    public final synchronized C7524SJowARcXwM getSignaledAd(@NotNull String str) {
        long currentTimeMillis;
        Long l;
        try {
            C8255OooO0o0.OooOOO0(str, d9.j);
            currentTimeMillis = System.currentTimeMillis();
            l = this.mapOfLastLoadTimes.containsKey(str) ? this.mapOfLastLoadTimes.get(str) : null;
            this.mapOfLastLoadTimes.put(str, Long.valueOf(currentTimeMillis));
        } catch (Throwable th) {
            throw th;
        }
        return new C7524SJowARcXwM(l, currentTimeMillis);
    }

    @NotNull
    public final String getUuid() {
        return this.currentSession.getSessionId();
    }

    public final synchronized void increaseSessionDepthCounter() {
        C7527eyd3OXAZgV eyd3oxazgv = this.currentSession;
        eyd3oxazgv.setSessionDepthCounter(eyd3oxazgv.getSessionDepthCounter() + 1);
    }

    public final void recordUnclosedAd(@NotNull o0000OOO o0000ooo) {
        C8255OooO0o0.OooOOO0(o0000ooo, "unclosedAd");
        if (!ConfigManager.INSTANCE.signalsDisabled()) {
            this.unclosedAdDetector.addUnclosedAd(o0000ooo);
        }
    }

    public final void registerSignaledAd(@Nullable Context context2, @NotNull C7524SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "signaledAd");
        this.currentSession.getSignaledAd().clear();
        this.currentSession.getSignaledAd().add(sJowARcXwM);
        this.currentSession.getSignaledAd().get(0).setScreenOrientation(screenOrientation(context2));
    }

    public final void removeUnclosedAd(@NotNull o0000OOO o0000ooo) {
        C8255OooO0o0.OooOOO0(o0000ooo, "unclosedAd");
        if (!ConfigManager.INSTANCE.signalsDisabled()) {
            this.unclosedAdDetector.removeUnclosedAd(o0000ooo);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r3 = r3.getConfiguration();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int screenOrientation(@org.jetbrains.annotations.Nullable android.content.Context r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L_0x0004
            android.content.Context r3 = r2.context
        L_0x0004:
            android.content.res.Resources r3 = r3.getResources()
            if (r3 == 0) goto L_0x0017
            android.content.res.Configuration r3 = r3.getConfiguration()
            if (r3 == 0) goto L_0x0017
            int r3 = r3.orientation
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L_0x0018
        L_0x0017:
            r3 = 0
        L_0x0018:
            if (r3 != 0) goto L_0x001b
            goto L_0x0023
        L_0x001b:
            int r0 = r3.intValue()
            r1 = 2
            if (r0 != r1) goto L_0x0023
            goto L_0x003a
        L_0x0023:
            if (r3 != 0) goto L_0x0026
            goto L_0x002e
        L_0x0026:
            int r0 = r3.intValue()
            r1 = 1
            if (r0 != r1) goto L_0x002e
            goto L_0x003a
        L_0x002e:
            if (r3 != 0) goto L_0x0031
            goto L_0x0039
        L_0x0031:
            int r3 = r3.intValue()
            if (r3 != 0) goto L_0x0039
            r1 = 0
            goto L_0x003a
        L_0x0039:
            r1 = -1
        L_0x003a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.signals.SignalManager.screenOrientation(android.content.Context):int");
    }

    public final void setCurrentSession$vungle_ads_release(@NotNull C7527eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "<set-?>");
        this.currentSession = eyd3oxazgv;
    }

    public final void setEnterBackgroundTime(long j) {
        this.enterBackgroundTime = j;
    }

    public final void setEnterForegroundTime(long j) {
        this.enterForegroundTime = j;
    }

    public final void setMapOfLastLoadTimes(@NotNull ConcurrentHashMap<String, Long> concurrentHashMap) {
        C8255OooO0o0.OooOOO0(concurrentHashMap, "<set-?>");
        this.mapOfLastLoadTimes = concurrentHashMap;
    }

    public final void setSessionCount(int i) {
        this.sessionCount = i;
    }

    public final void setSessionDuration(long j) {
        this.sessionDuration = j;
    }

    public final void setSessionSeriesCreatedTime(long j) {
        this.sessionSeriesCreatedTime = j;
    }

    public final void updateTemplateSignals(@Nullable String str) {
        if (str != null && str.length() != 0 && (!this.currentSession.getSignaledAd().isEmpty())) {
            this.currentSession.getSignaledAd().get(0).setTemplateSignals(str);
        }
    }
}
