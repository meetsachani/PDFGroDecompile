package com.google.android.exoplayer2.drm;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import oOOO0O0O.OooOO0.SJowARcXwM;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0OO.C4223OooO0oo;
import oOOO0O0O.o0OOo0o.C4270DxDJysLV5r;
import oOOO0O0O.o0OOo0o.C4271HISPj7KHQ7;
import oOOO0O0O.o0OOo0o.C4273OooO00o;
import oOOO0O0O.o0OOo0o.C4275OooO0OO;
import oOOO0O0O.o0OOo0o.C4277OooO0o;
import oOOO0O0O.o0OOo0o.C4283OooOO0o;
import oOOO0O0O.o0OOo0o.C4284OooOOO;
import oOOO0O0O.o0OOo0o.C4285OooOOO0;
import oOOO0O0O.o0OOo0o.C4287OooOOOo;
import oOOO0O0O.o0OOo0o.C4288OooOOo;
import oOOO0O0O.o0OOo0o.C4294OooOo0o;
import oOOO0O0O.o0OOo0o.C4295OyIbF7L6XB;
import oOOO0O0O.o0OOo0o.C4298Wja3o2vx62;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0OOo0o.C4300eyd3OXAZgV;
import oOOO0O0O.o0OOo0o0.C4305Wja3o2vx62;
import oOOO0O0O.o0Oo0.OooOO0;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo0.C4666OooOo0O;

public final class HISPj7KHQ7 implements C4275OooO0OO {
    private static final int MAX_LICENSE_DURATION_TO_RENEW_SECONDS = 60;
    private static final int MSG_KEYS = 1;
    private static final int MSG_PROVISION = 0;
    private static final String TAG = "DefaultDrmSession";
    public final SJowARcXwM DxDJysLV5r;
    public final List HISPj7KHQ7;
    public final C4294OooOo0o Wja3o2vx62;
    @Nullable
    private C4305Wja3o2vx62 cryptoConfig;
    @Nullable
    private C4287OooOOOo currentKeyRequest;
    @Nullable
    private C4288OooOOo currentProvisionRequest;
    private final oOOO0O0O.o0Oo0Oo.SJowARcXwM eventDispatchers;
    public final UUID eyd3OXAZgV;
    private final boolean isPlaceholderSession;
    private final HashMap<String, String> keyRequestParameters;
    @Nullable
    private DrmSession$DrmSessionException lastException;
    /* access modifiers changed from: private */
    public final C4666OooOo0O loadErrorHandlingPolicy;
    private final BsUTWEAMAI mediaDrm;
    private final int mode;
    private byte[] offlineLicenseKeySetId;
    private final boolean playClearSamplesWithoutKeys;
    private final C4223OooO0oo playerId;
    private final C4271HISPj7KHQ7 provisioningManager;
    private int referenceCount;
    private final C4298Wja3o2vx62 referenceCountListener;
    @Nullable
    private C4300eyd3OXAZgV requestHandler;
    @Nullable
    private HandlerThread requestHandlerThread;
    @Nullable
    private byte[] sessionId;
    private int state;

    public HISPj7KHQ7(UUID uuid, BsUTWEAMAI bsUTWEAMAI, C4271HISPj7KHQ7 hISPj7KHQ7, C4298Wja3o2vx62 wja3o2vx62, List list, int i, boolean z, boolean z2, byte[] bArr, HashMap hashMap, C4294OooOo0o oooOo0o, Looper looper, C4666OooOo0O oooOo0O, C4223OooO0oo oooO0oo) {
        if (i == 1 || i == 3) {
            bArr.getClass();
        }
        this.eyd3OXAZgV = uuid;
        this.provisioningManager = hISPj7KHQ7;
        this.referenceCountListener = wja3o2vx62;
        this.mediaDrm = bsUTWEAMAI;
        this.mode = i;
        this.playClearSamplesWithoutKeys = z;
        this.isPlaceholderSession = z2;
        if (bArr != null) {
            this.offlineLicenseKeySetId = bArr;
            this.HISPj7KHQ7 = null;
        } else {
            list.getClass();
            this.HISPj7KHQ7 = Collections.unmodifiableList(list);
        }
        this.keyRequestParameters = hashMap;
        this.Wja3o2vx62 = oooOo0o;
        this.eventDispatchers = new oOOO0O0O.o0Oo0Oo.SJowARcXwM();
        this.loadErrorHandlingPolicy = oooOo0O;
        this.playerId = oooO0oo;
        this.state = 2;
        this.DxDJysLV5r = new SJowARcXwM(this, looper, 3);
    }

    public static void SJowARcXwM(HISPj7KHQ7 hISPj7KHQ7, Object obj, Object obj2) {
        if (obj == hISPj7KHQ7.currentKeyRequest && hISPj7KHQ7.OooO0OO()) {
            hISPj7KHQ7.currentKeyRequest = null;
            if (obj2 instanceof Exception) {
                hISPj7KHQ7.OooO0o0((Exception) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (hISPj7KHQ7.mode == 3) {
                    BsUTWEAMAI bsUTWEAMAI = hISPj7KHQ7.mediaDrm;
                    byte[] bArr2 = hISPj7KHQ7.offlineLicenseKeySetId;
                    int i = C4650Oooo0o0.HISPj7KHQ7;
                    bsUTWEAMAI.provideKeyResponse(bArr2, bArr);
                    for (C4277OooO0o eyd3OXAZgV2 : hISPj7KHQ7.eventDispatchers.elementSet()) {
                        eyd3OXAZgV2.eyd3OXAZgV();
                    }
                    return;
                }
                byte[] provideKeyResponse = hISPj7KHQ7.mediaDrm.provideKeyResponse(hISPj7KHQ7.sessionId, bArr);
                int i2 = hISPj7KHQ7.mode;
                if (!((i2 != 2 && (i2 != 0 || hISPj7KHQ7.offlineLicenseKeySetId == null)) || provideKeyResponse == null || provideKeyResponse.length == 0)) {
                    hISPj7KHQ7.offlineLicenseKeySetId = provideKeyResponse;
                }
                hISPj7KHQ7.state = 4;
                for (C4277OooO0o Wja3o2vx622 : hISPj7KHQ7.eventDispatchers.elementSet()) {
                    Wja3o2vx622.Wja3o2vx62();
                }
            } catch (Exception e) {
                hISPj7KHQ7.OooO0o0(e, true);
            }
        }
    }

    public static void cWbN6pumKk(HISPj7KHQ7 hISPj7KHQ7, Object obj, Object obj2) {
        if (obj != hISPj7KHQ7.currentProvisionRequest) {
            return;
        }
        if (hISPj7KHQ7.state == 2 || hISPj7KHQ7.OooO0OO()) {
            hISPj7KHQ7.currentProvisionRequest = null;
            if (obj2 instanceof Exception) {
                ((C4295OyIbF7L6XB) hISPj7KHQ7.provisioningManager).Wja3o2vx62((Exception) obj2, false);
                return;
            }
            try {
                hISPj7KHQ7.mediaDrm.provideProvisionResponse((byte[]) obj2);
                ((C4295OyIbF7L6XB) hISPj7KHQ7.provisioningManager).HISPj7KHQ7();
            } catch (Exception e) {
                ((C4295OyIbF7L6XB) hISPj7KHQ7.provisioningManager).Wja3o2vx62(e, true);
            }
        }
    }

    public final void BsUTWEAMAI(C4277OooO0o oooO0o) {
        int i = this.referenceCount;
        if (i <= 0) {
            C4632OooOOOo.eyd3OXAZgV(TAG, "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.referenceCount = i2;
        if (i2 == 0) {
            this.state = 0;
            int i3 = C4650Oooo0o0.HISPj7KHQ7;
            this.DxDJysLV5r.removeCallbacksAndMessages((Object) null);
            this.requestHandler.HISPj7KHQ7();
            this.requestHandler = null;
            this.requestHandlerThread.quit();
            this.requestHandlerThread = null;
            this.cryptoConfig = null;
            this.lastException = null;
            this.currentKeyRequest = null;
            this.currentProvisionRequest = null;
            byte[] bArr = this.sessionId;
            if (bArr != null) {
                this.mediaDrm.closeSession(bArr);
                this.sessionId = null;
            }
        }
        if (oooO0o != null) {
            this.eventDispatchers.Wja3o2vx62(oooO0o);
            if (this.eventDispatchers.count(oooO0o) == 0) {
                oooO0o.cWbN6pumKk();
            }
        }
        C4298Wja3o2vx62 wja3o2vx62 = this.referenceCountListener;
        int i4 = this.referenceCount;
        Wja3o2vx62 wja3o2vx622 = ((C4273OooO00o) wja3o2vx62).HISPj7KHQ7;
        if (i4 == 1 && wja3o2vx622.prepareCallsCount > 0 && wja3o2vx622.sessionKeepaliveMs != C.TIME_UNSET) {
            wja3o2vx622.keepaliveSessions.add(this);
            Handler OooO0o0 = wja3o2vx622.playbackHandler;
            OooO0o0.getClass();
            OooO0o0.postAtTime(new C4299cWbN6pumKk(this, 1), this, wja3o2vx622.sessionKeepaliveMs + SystemClock.uptimeMillis());
        } else if (i4 == 0) {
            wja3o2vx622.sessions.remove(this);
            if (wja3o2vx622.placeholderDrmSession == this) {
                wja3o2vx622.placeholderDrmSession = null;
            }
            if (wja3o2vx622.noMultiSessionDrmSession == this) {
                wja3o2vx622.noMultiSessionDrmSession = null;
            }
            wja3o2vx622.provisioningManagerImpl.eyd3OXAZgV(this);
            if (wja3o2vx622.sessionKeepaliveMs != C.TIME_UNSET) {
                Handler OooO0o02 = wja3o2vx622.playbackHandler;
                OooO0o02.getClass();
                OooO0o02.removeCallbacksAndMessages(this);
                wja3o2vx622.keepaliveSessions.remove(this);
            }
        }
        wja3o2vx622.OooOOO();
    }

    public final boolean DxDJysLV5r(String str) {
        BsUTWEAMAI bsUTWEAMAI = this.mediaDrm;
        byte[] bArr = this.sessionId;
        C3607eyd3OXAZgV.OooO0o0(bArr);
        return bsUTWEAMAI.DxDJysLV5r(str, bArr);
    }

    public final UUID HISPj7KHQ7() {
        return this.eyd3OXAZgV;
    }

    public final void OooO() {
        C4288OooOOo provisionRequest = this.mediaDrm.getProvisionRequest();
        this.currentProvisionRequest = provisionRequest;
        C4300eyd3OXAZgV eyd3oxazgv = this.requestHandler;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        provisionRequest.getClass();
        eyd3oxazgv.getClass();
        eyd3oxazgv.obtainMessage(0, new C4270DxDJysLV5r(OooOO0.HISPj7KHQ7(), true, SystemClock.elapsedRealtime(), provisionRequest)).sendToTarget();
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x0095 A[Catch:{ NumberFormatException -> 0x0099 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO00o(boolean r11) {
        /*
            r10 = this;
            boolean r0 = r10.isPlaceholderSession
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            byte[] r0 = r10.sessionId
            int r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            int r1 = r10.mode
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L_0x003e
            if (r1 == r2) goto L_0x003e
            if (r1 == r3) goto L_0x0029
            r0 = 3
            if (r1 == r0) goto L_0x0018
            goto L_0x0104
        L_0x0018:
            byte[] r1 = r10.offlineLicenseKeySetId
            r1.getClass()
            byte[] r1 = r10.sessionId
            r1.getClass()
            byte[] r1 = r10.offlineLicenseKeySetId
            r10.OooO0oo(r1, r0, r11)
            goto L_0x0104
        L_0x0029:
            byte[] r1 = r10.offlineLicenseKeySetId
            if (r1 == 0) goto L_0x0039
            com.google.android.exoplayer2.drm.BsUTWEAMAI r4 = r10.mediaDrm     // Catch:{ Exception -> 0x0033 }
            r4.restoreKeys(r0, r1)     // Catch:{ Exception -> 0x0033 }
            goto L_0x0039
        L_0x0033:
            r11 = move-exception
            r10.OooO0Oo(r11, r2)
            goto L_0x0104
        L_0x0039:
            r10.OooO0oo(r0, r3, r11)
            goto L_0x0104
        L_0x003e:
            byte[] r1 = r10.offlineLicenseKeySetId
            if (r1 != 0) goto L_0x0047
            r10.OooO0oo(r0, r2, r11)
            goto L_0x0104
        L_0x0047:
            int r4 = r10.state
            r5 = 4
            if (r4 == r5) goto L_0x0058
            com.google.android.exoplayer2.drm.BsUTWEAMAI r4 = r10.mediaDrm     // Catch:{ Exception -> 0x0052 }
            r4.restoreKeys(r0, r1)     // Catch:{ Exception -> 0x0052 }
            goto L_0x0058
        L_0x0052:
            r11 = move-exception
            r10.OooO0Oo(r11, r2)
            goto L_0x0104
        L_0x0058:
            java.util.UUID r1 = oOOO0O0O.o0OOo0O.C4144OooO0OO.DxDJysLV5r
            java.util.UUID r2 = r10.eyd3OXAZgV
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0068
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L_0x00b8
        L_0x0068:
            java.util.Map r1 = r10.OooOO0()
            if (r1 != 0) goto L_0x0070
            r1 = 0
            goto L_0x00a1
        L_0x0070:
            android.util.Pair r2 = new android.util.Pair
            java.lang.String r4 = "LicenseDurationRemaining"
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            java.lang.Object r4 = r1.get(r4)     // Catch:{ NumberFormatException -> 0x0086 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ NumberFormatException -> 0x0086 }
            if (r4 == 0) goto L_0x0086
            long r8 = java.lang.Long.parseLong(r4)     // Catch:{ NumberFormatException -> 0x0086 }
            goto L_0x0087
        L_0x0086:
            r8 = r6
        L_0x0087:
            java.lang.Long r4 = java.lang.Long.valueOf(r8)
            java.lang.String r8 = "PlaybackDurationRemaining"
            java.lang.Object r1 = r1.get(r8)     // Catch:{ NumberFormatException -> 0x0099 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ NumberFormatException -> 0x0099 }
            if (r1 == 0) goto L_0x0099
            long r6 = java.lang.Long.parseLong(r1)     // Catch:{ NumberFormatException -> 0x0099 }
        L_0x0099:
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            r2.<init>(r4, r1)
            r1 = r2
        L_0x00a1:
            r1.getClass()
            java.lang.Object r2 = r1.first
            java.lang.Long r2 = (java.lang.Long) r2
            long r6 = r2.longValue()
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            long r1 = java.lang.Math.min(r6, r1)
        L_0x00b8:
            int r4 = r10.mode
            if (r4 != 0) goto L_0x00d9
            r6 = 60
            int r4 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r4 > 0) goto L_0x00d9
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Offline license has expired or will expire soon. Remaining seconds: "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            java.lang.String r2 = "DefaultDrmSession"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.Wja3o2vx62(r2, r1)
            r10.OooO0oo(r0, r3, r11)
            goto L_0x0104
        L_0x00d9:
            r6 = 0
            int r11 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r11 > 0) goto L_0x00e8
            com.google.android.exoplayer2.drm.KeysExpiredException r11 = new com.google.android.exoplayer2.drm.KeysExpiredException
            r11.<init>()
            r10.OooO0Oo(r11, r3)
            goto L_0x0104
        L_0x00e8:
            r10.state = r5
            oOOO0O0O.o0Oo0Oo.SJowARcXwM r11 = r10.eventDispatchers
            java.util.Set r11 = r11.elementSet()
            java.util.Iterator r11 = r11.iterator()
        L_0x00f4:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L_0x0104
            java.lang.Object r0 = r11.next()
            oOOO0O0O.o0OOo0o.OooO0o r0 = (oOOO0O0O.o0OOo0o.C4277OooO0o) r0
            r0.DxDJysLV5r()
            goto L_0x00f4
        L_0x0104:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.drm.HISPj7KHQ7.OooO00o(boolean):void");
    }

    public final boolean OooO0O0(byte[] bArr) {
        return Arrays.equals(this.sessionId, bArr);
    }

    public final boolean OooO0OO() {
        int i = this.state;
        return i == 3 || i == 4;
    }

    public final void OooO0Oo(Exception exc, int i) {
        int i2;
        int i3 = C4650Oooo0o0.HISPj7KHQ7;
        if (i3 < 21 || !C4285OooOOO0.HISPj7KHQ7(exc)) {
            if (i3 < 23 || !C4284OooOOO.HISPj7KHQ7(exc)) {
                if (i3 < 18 || !C4283OooOO0o.Wja3o2vx62(exc)) {
                    if (i3 >= 18 && C4283OooOO0o.HISPj7KHQ7(exc)) {
                        i2 = 6007;
                    } else if (exc instanceof UnsupportedDrmException) {
                        i2 = 6001;
                    } else if (exc instanceof DefaultDrmSessionManager$MissingSchemeDataException) {
                        i2 = 6003;
                    } else if (exc instanceof KeysExpiredException) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            throw new IllegalArgumentException();
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        } else {
            i2 = C4285OooOOO0.Wja3o2vx62(exc);
        }
        this.lastException = new DrmSession$DrmSessionException(exc, i2);
        C4632OooOOOo.DxDJysLV5r(TAG, "DRM session error", exc);
        for (C4277OooO0o R7N8DF4OVS : this.eventDispatchers.elementSet()) {
            R7N8DF4OVS.R7N8DF4OVS(exc);
        }
        if (this.state != 4) {
            this.state = 1;
        }
    }

    public final void OooO0o(int i) {
        if (i == 2 && this.mode == 0 && this.state == 4) {
            int i2 = C4650Oooo0o0.HISPj7KHQ7;
            OooO00o(false);
        }
    }

    public final void OooO0o0(Exception exc, boolean z) {
        if (exc instanceof NotProvisionedException) {
            ((C4295OyIbF7L6XB) this.provisioningManager).DxDJysLV5r(this);
        } else {
            OooO0Oo(exc, z ? 1 : 2);
        }
    }

    public final boolean OooO0oO() {
        if (OooO0OO()) {
            return true;
        }
        try {
            byte[] openSession = this.mediaDrm.openSession();
            this.sessionId = openSession;
            this.mediaDrm.BsUTWEAMAI(openSession, this.playerId);
            this.cryptoConfig = this.mediaDrm.Wja3o2vx62(this.sessionId);
            this.state = 3;
            for (C4277OooO0o BsUTWEAMAI : this.eventDispatchers.elementSet()) {
                BsUTWEAMAI.BsUTWEAMAI(3);
            }
            this.sessionId.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            ((C4295OyIbF7L6XB) this.provisioningManager).DxDJysLV5r(this);
            return false;
        } catch (Exception e) {
            OooO0Oo(e, 1);
            return false;
        }
    }

    public final void OooO0oo(byte[] bArr, int i, boolean z) {
        try {
            C4287OooOOOo eyd3OXAZgV2 = this.mediaDrm.eyd3OXAZgV(bArr, this.HISPj7KHQ7, i, this.keyRequestParameters);
            this.currentKeyRequest = eyd3OXAZgV2;
            C4300eyd3OXAZgV eyd3oxazgv = this.requestHandler;
            int i2 = C4650Oooo0o0.HISPj7KHQ7;
            eyd3OXAZgV2.getClass();
            eyd3oxazgv.getClass();
            eyd3oxazgv.obtainMessage(1, new C4270DxDJysLV5r(OooOO0.HISPj7KHQ7(), z, SystemClock.elapsedRealtime(), eyd3OXAZgV2)).sendToTarget();
        } catch (Exception e) {
            OooO0o0(e, true);
        }
    }

    public final Map OooOO0() {
        byte[] bArr = this.sessionId;
        if (bArr == null) {
            return null;
        }
        return this.mediaDrm.queryKeyStatus(bArr);
    }

    public final void R7N8DF4OVS(C4277OooO0o oooO0o) {
        boolean z = false;
        if (this.referenceCount < 0) {
            C4632OooOOOo.eyd3OXAZgV(TAG, "Session reference count less than zero: " + this.referenceCount);
            this.referenceCount = 0;
        }
        if (oooO0o != null) {
            this.eventDispatchers.HISPj7KHQ7(oooO0o);
        }
        int i = this.referenceCount + 1;
        this.referenceCount = i;
        if (i == 1) {
            if (this.state == 2) {
                z = true;
            }
            C3607eyd3OXAZgV.OooO0Oo(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.requestHandlerThread = handlerThread;
            handlerThread.start();
            this.requestHandler = new C4300eyd3OXAZgV(this, this.requestHandlerThread.getLooper());
            if (OooO0oO()) {
                OooO00o(true);
            }
        } else if (oooO0o != null && OooO0OO() && this.eventDispatchers.count(oooO0o) == 1) {
            oooO0o.BsUTWEAMAI(this.state);
        }
        Wja3o2vx62 wja3o2vx62 = ((C4273OooO00o) this.referenceCountListener).HISPj7KHQ7;
        if (wja3o2vx62.sessionKeepaliveMs != C.TIME_UNSET) {
            wja3o2vx62.keepaliveSessions.remove(this);
            Handler OooO0o0 = wja3o2vx62.playbackHandler;
            OooO0o0.getClass();
            OooO0o0.removeCallbacksAndMessages(this);
        }
    }

    public final boolean Wja3o2vx62() {
        return this.playClearSamplesWithoutKeys;
    }

    public final C4305Wja3o2vx62 eyd3OXAZgV() {
        return this.cryptoConfig;
    }

    public final DrmSession$DrmSessionException getError() {
        if (this.state == 1) {
            return this.lastException;
        }
        return null;
    }

    public final int getState() {
        return this.state;
    }
}
