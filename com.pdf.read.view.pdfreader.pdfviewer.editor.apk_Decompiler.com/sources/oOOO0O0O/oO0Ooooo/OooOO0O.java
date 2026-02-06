package oOOO0O0O.oO0OoooO;

import com.vungle.ads.TpatError;
import com.vungle.ads.internal.network.HttpMethod;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.reflect.KTypeProjection;
import kotlin.text.Regex;
import oOOO0O0O.o000ooo0.C1827HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00oO0.C7490o00000Oo;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0OooOo.C8033Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0ooO0.C8621HISPj7KHQ7;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import oOOO0O0O.oO0ooO0o.C8752eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooOO0O {
    @NotNull
    public static final OooOO0 Companion = new OooOO0((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String FAILED_TPATS = "FAILED_TPATS";
    @NotNull
    private static final String TAG = "TpatSender";
    @NotNull
    private final Executor jobExecutor;
    @Nullable
    private final SignalManager signalManager;
    @NotNull
    private final C8033Wja3o2vx62 tpatFilePreferences;
    @NotNull
    private final Object tpatLock;
    @NotNull
    private final VungleApiClient vungleApiClient;

    public OooOO0O(@NotNull VungleApiClient vungleApiClient2, @NotNull Executor executor, @NotNull Executor executor2, @NotNull oOOO0O0O.oO0OO00O.OooOO0O oooOO0O, @Nullable SignalManager signalManager2) {
        C8255OooO0o0.OooOOO0(vungleApiClient2, "vungleApiClient");
        C8255OooO0o0.OooOOO0(executor, "ioExecutor");
        C8255OooO0o0.OooOOO0(executor2, "jobExecutor");
        C8255OooO0o0.OooOOO0(oooOO0O, "pathProvider");
        this.vungleApiClient = vungleApiClient2;
        this.jobExecutor = executor2;
        this.signalManager = signalManager2;
        this.tpatFilePreferences = C8033Wja3o2vx62.Companion.get(executor, oooOO0O, C8033Wja3o2vx62.TPAT_FAILED_FILENAME);
        this.tpatLock = new Object();
    }

    private final Map<String, C8036BsUTWEAMAI> getStoredTpats() {
        Object obj;
        String string = this.tpatFilePreferences.getString(FAILED_TPATS);
        if (string != null) {
            try {
                C8621HISPj7KHQ7 hISPj7KHQ7 = C8639Wja3o2vx62.HISPj7KHQ7;
                C8752eyd3OXAZgV DxDJysLV5r = hISPj7KHQ7.DxDJysLV5r();
                KTypeProjection.Companion companion = KTypeProjection.Companion;
                obj = Result.m4391constructorimpl((Map) hISPj7KHQ7.HISPj7KHQ7(string, C8368OooOo0o.OoooOoo(DxDJysLV5r, C8256OooO0oO.DxDJysLV5r(C8256OooO0oO.OooO0o(companion.invariant(C8256OooO0oO.OooO0Oo(String.class)), companion.invariant(C8256OooO0oO.OooO0Oo(C8036BsUTWEAMAI.class)))))));
            } catch (Throwable th) {
                obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
            }
            Throwable r1 = Result.m4394exceptionOrNullimpl(obj);
            if (r1 != null) {
                C7754OooO0oo oooO0oo = OooO.Companion;
                oooO0oo.e(TAG, "Failed to decode stored tpats: " + r1);
            }
            if (Result.m4394exceptionOrNullimpl(obj) != null) {
                obj = new LinkedHashMap();
            }
            Map<String, C8036BsUTWEAMAI> map = (Map) obj;
            if (map != null) {
                return map;
            }
        }
        return new LinkedHashMap();
    }

    private final boolean isPriorityTpat(String str) {
        return C8255OooO0o0.OooO0o(str, C7804OooO0Oo.CHECKPOINT_0) || C8255OooO0o0.OooO0o(str, C7804OooO0Oo.CLICK_URL) || C8255OooO0o0.OooO0o(str, "impression") || C8255OooO0o0.OooO0o(str, C7804OooO0Oo.LOAD_AD);
    }

    private final void logTpatError(OooO oooO, String str, C7490o00000Oo o00000oo, Sdk$SDKError.Reason reason) {
        StringBuilder sb = new StringBuilder("tpat key: ");
        sb.append(oooO.getTpatKey());
        sb.append(", error: ");
        sb.append(o00000oo.getDescription());
        sb.append(", errorIsTerminal: ");
        sb.append(o00000oo.getErrorIsTerminal());
        String OooO0oO = C2371HISPj7KHQ7.OooO0oO(sb, " url: ", str);
        OooO.Companion.e(TAG, OooO0oO);
        new TpatError(reason, OooO0oO).setLogEntry$vungle_ads_release(oooO.getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x004d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final oOOO0O0O.oO00oO0.C7490o00000Oo performPriorityRetry(oOOO0O0O.oO0OoooO.OooO r11, java.lang.String r12) {
        /*
            r10 = this;
            java.lang.Boolean r0 = r11.getPriorityRetry()
            if (r0 == 0) goto L_0x000b
            boolean r0 = r0.booleanValue()
            goto L_0x0013
        L_0x000b:
            java.lang.String r0 = r11.getTpatKey()
            boolean r0 = r10.isPriorityTpat(r0)
        L_0x0013:
            com.vungle.ads.internal.ConfigManager r1 = com.vungle.ads.internal.ConfigManager.INSTANCE
            boolean r1 = r1.retryPriorityTPATs()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x0021
            if (r0 == 0) goto L_0x0021
            r0 = r3
            goto L_0x0022
        L_0x0021:
            r0 = r2
        L_0x0022:
            com.vungle.ads.internal.network.VungleApiClient r4 = r10.vungleApiClient
            java.util.Map r6 = r11.getHeaders()
            java.lang.String r7 = r11.getBody()
            com.vungle.ads.internal.network.HttpMethod r8 = r11.getMethod()
            oOOO0O0O.oO0OO00O.OooO0oO r9 = r11.getLogEntry()
            r5 = r12
            oOOO0O0O.oO00oO0.o00000Oo r1 = r4.pingTPAT(r5, r6, r7, r8, r9)
            if (r0 == 0) goto L_0x004b
            if (r1 == 0) goto L_0x004b
            boolean r4 = r1.isRetryCode()
            if (r4 != r3) goto L_0x004b
            int r2 = r2 + 1
            int r4 = r11.getPriorityRetryCount()
            if (r2 < r4) goto L_0x0022
        L_0x004b:
            if (r1 == 0) goto L_0x005b
            int r0 = r11.getPriorityRetryCount()
            if (r2 < r0) goto L_0x0056
            com.vungle.ads.internal.protos.Sdk$SDKError$Reason r0 = com.vungle.ads.internal.protos.Sdk$SDKError.Reason.TPAT_RETRY_FAILED
            goto L_0x0058
        L_0x0056:
            com.vungle.ads.internal.protos.Sdk$SDKError$Reason r0 = com.vungle.ads.internal.protos.Sdk$SDKError.Reason.TPAT_ERROR
        L_0x0058:
            r10.logTpatError(r11, r12, r1, r0)
        L_0x005b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0OoooO.OooOO0O.performPriorityRetry(oOOO0O0O.oO0OoooO.OooO, java.lang.String):oOOO0O0O.oO00oO0.o00000Oo");
    }

    private final void saveStoredTpats(Map<String, C8036BsUTWEAMAI> map) {
        Object obj;
        try {
            C8033Wja3o2vx62 wja3o2vx62 = this.tpatFilePreferences;
            C8621HISPj7KHQ7 hISPj7KHQ7 = C8639Wja3o2vx62.HISPj7KHQ7;
            C8752eyd3OXAZgV DxDJysLV5r = hISPj7KHQ7.DxDJysLV5r();
            KTypeProjection.Companion companion = KTypeProjection.Companion;
            wja3o2vx62.put(FAILED_TPATS, hISPj7KHQ7.Wja3o2vx62(C8368OooOo0o.OoooOoo(DxDJysLV5r, C8256OooO0oO.DxDJysLV5r(C8256OooO0oO.OooO0o(companion.invariant(C8256OooO0oO.OooO0Oo(String.class)), companion.invariant(C8256OooO0oO.OooO0Oo(C8036BsUTWEAMAI.class))))), map)).apply();
            obj = Result.m4391constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
        }
        if (Result.m4394exceptionOrNullimpl(obj) != null) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.e(TAG, "Failed to encode the about to storing tpats: " + map);
        }
    }

    public static /* synthetic */ void sendTpat$default(OooOO0O oooOO0O, OooO oooO, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        oooOO0O.sendTpat(oooO, z);
    }

    /* access modifiers changed from: private */
    /* renamed from: sendTpat$lambda-1  reason: not valid java name */
    public static final void m4427sendTpat$lambda1(OooOO0O oooOO0O, OooO oooO, String str, boolean z) {
        C8036BsUTWEAMAI bsUTWEAMAI;
        OooOO0O oooOO0O2 = oooOO0O;
        OooO oooO2 = oooO;
        String str2 = str;
        C8255OooO0o0.OooOOO0(oooOO0O2, "this$0");
        C8255OooO0o0.OooOOO0(oooO2, "$request");
        C8255OooO0o0.OooOOO0(str2, "$urlWithSessionId");
        C7490o00000Oo performPriorityRetry = oooOO0O.performPriorityRetry(oooO, str);
        if (oooO.getRegularRetry()) {
            if (performPriorityRetry != null && performPriorityRetry.getErrorIsTerminal()) {
                return;
            }
            if (performPriorityRetry != null || z) {
                synchronized (oooOO0O2.tpatLock) {
                    try {
                        Map<String, C8036BsUTWEAMAI> storedTpats = oooOO0O.getStoredTpats();
                        C8036BsUTWEAMAI bsUTWEAMAI2 = storedTpats.get(oooO.getUrl());
                        int retryAttempt = bsUTWEAMAI2 != null ? bsUTWEAMAI2.getRetryAttempt() : 0;
                        if (performPriorityRetry == null && retryAttempt > 0) {
                            storedTpats.remove(oooO.getUrl());
                            oooOO0O2.saveStoredTpats(storedTpats);
                        } else if (performPriorityRetry != null && retryAttempt >= oooO.getRegularRetryCount()) {
                            storedTpats.remove(oooO.getUrl());
                            oooOO0O2.saveStoredTpats(storedTpats);
                            oooOO0O2.logTpatError(oooO2, str2, performPriorityRetry, Sdk$SDKError.Reason.TPAT_RETRY_FAILED);
                        } else if (performPriorityRetry != null) {
                            C8036BsUTWEAMAI bsUTWEAMAI3 = storedTpats.get(oooO.getUrl());
                            if (bsUTWEAMAI3 == null || (bsUTWEAMAI = C8036BsUTWEAMAI.copy$default(bsUTWEAMAI3, (HttpMethod) null, (Map) null, (String) null, retryAttempt + 1, 0, (String) null, 55, (Object) null)) == null) {
                                bsUTWEAMAI = new C8036BsUTWEAMAI(oooO.getMethod(), oooO.getHeaders(), oooO.getBody(), 1, oooO.getRegularRetryCount(), oooO.getTpatKey());
                            }
                            storedTpats.put(oooO.getUrl(), bsUTWEAMAI);
                            oooOO0O2.saveStoredTpats(storedTpats);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    @NotNull
    public final Executor getJobExecutor() {
        return this.jobExecutor;
    }

    @Nullable
    public final SignalManager getSignalManager() {
        return this.signalManager;
    }

    @NotNull
    public final VungleApiClient getVungleApiClient() {
        return this.vungleApiClient;
    }

    @NotNull
    public final String injectSessionIdToUrl(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "url");
        SignalManager signalManager2 = this.signalManager;
        String uuid = signalManager2 != null ? signalManager2.getUuid() : null;
        if (uuid == null) {
            uuid = "";
        }
        if (uuid.length() <= 0) {
            return str;
        }
        String quote = Pattern.quote(C7804OooO0Oo.SESSION_ID);
        C8255OooO0o0.OooOO0o(quote, "quote(Constants.SESSION_ID)");
        return new Regex(quote).replace((CharSequence) str, uuid);
    }

    public final void resendStoredTpats$vungle_ads_release() {
        for (Map.Entry next : getStoredTpats().entrySet()) {
            C8036BsUTWEAMAI bsUTWEAMAI = (C8036BsUTWEAMAI) next.getValue();
            sendTpat(new C8044OooO0oO((String) next.getKey()).regularRetry(true).priorityRetry(false).headers(bsUTWEAMAI.getHeaders()).body(bsUTWEAMAI.getBody()).regularRetryCount(bsUTWEAMAI.getRetryCount()).method(bsUTWEAMAI.getMethod()).tpatKey(bsUTWEAMAI.getTpatKey()).build(), true);
        }
    }

    public final void sendTpat(@NotNull OooO oooO, boolean z) {
        C8255OooO0o0.OooOOO0(oooO, "request");
        this.jobExecutor.execute(new C1827HISPj7KHQ7((Object) this, (Object) oooO, (Object) injectSessionIdToUrl(oooO.getUrl()), z, 11));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OooOO0O(VungleApiClient vungleApiClient2, Executor executor, Executor executor2, oOOO0O0O.oO0OO00O.OooOO0O oooOO0O, SignalManager signalManager2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(vungleApiClient2, executor, executor2, oooOO0O, (i & 16) != 0 ? null : signalManager2);
    }
}
