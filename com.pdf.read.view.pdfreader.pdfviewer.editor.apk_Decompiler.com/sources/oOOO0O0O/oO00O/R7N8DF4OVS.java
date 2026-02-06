package oOOO0O0O.oo00o;

import android.media.DeniedByServerException;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager$MissingSchemeDataException;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.drm.KeysExpiredException;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00O.cWbN6pumKk;
import oOOO0O0O.o00O00Oo.C1932Wja3o2vx62;
import oOOO0O0O.o00O00o.C1953OooOOOo;
import oOOO0O0O.o00O0OO0.OooOOOO;
import oOOO0O0O.o00O0Oo0.C2152OooO0Oo;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class R7N8DF4OVS implements C3521OooO0o0 {
    private static final int MAX_LICENSE_DURATION_TO_RENEW_SECONDS = 60;
    private static final int MSG_KEYS = 2;
    private static final int MSG_PROVISION = 1;
    private static final String TAG = "DefaultDrmSession";
    public final List HISPj7KHQ7;
    /* access modifiers changed from: private */
    public final C3532OooOoO callback;
    private C1932Wja3o2vx62 cryptoConfig;
    private C3526OooOOo currentKeyRequest;
    private OooOo00 currentProvisionRequest;
    private final cWbN6pumKk eventDispatchers;
    private final boolean isPlaceholderSession;
    private final HashMap<String, String> keyRequestParameters;
    private DrmSession$DrmSessionException lastException;
    /* access modifiers changed from: private */
    public final C2152OooO0Oo loadErrorHandlingPolicy;
    private final C3529OooOo0 mediaDrm;
    private final int mode;
    private byte[] offlineLicenseKeySetId;
    private final boolean playClearSamplesWithoutKeys;
    private final Looper playbackLooper;
    private final C1953OooOOOo playerId;
    private final HISPj7KHQ7 provisioningManager;
    private int referenceCount;
    private final Wja3o2vx62 referenceCountListener;
    private eyd3OXAZgV requestHandler;
    private HandlerThread requestHandlerThread;
    /* access modifiers changed from: private */
    public final BsUTWEAMAI responseHandler;
    private byte[] sessionId;
    private int state;
    /* access modifiers changed from: private */
    public final UUID uuid;

    public R7N8DF4OVS(UUID uuid2, C3529OooOo0 oooOo0, HISPj7KHQ7 hISPj7KHQ7, Wja3o2vx62 wja3o2vx62, List list, int i, boolean z, boolean z2, byte[] bArr, HashMap hashMap, C3532OooOoO oooOoO, Looper looper, C2152OooO0Oo oooO0Oo, C1953OooOOOo oooOOOo) {
        if (i == 1 || i == 3) {
            bArr.getClass();
        }
        this.uuid = uuid2;
        this.provisioningManager = hISPj7KHQ7;
        this.referenceCountListener = wja3o2vx62;
        this.mediaDrm = oooOo0;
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
        this.callback = oooOoO;
        this.eventDispatchers = new cWbN6pumKk();
        this.loadErrorHandlingPolicy = oooO0Oo;
        this.playerId = oooOOOo;
        this.state = 2;
        this.playbackLooper = looper;
        this.responseHandler = new BsUTWEAMAI(this, looper);
    }

    public static void SJowARcXwM(R7N8DF4OVS r7n8df4ovs, Object obj, Object obj2) {
        if (obj == r7n8df4ovs.currentKeyRequest && r7n8df4ovs.OooO0o()) {
            r7n8df4ovs.currentKeyRequest = null;
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                r7n8df4ovs.OooO0oo(false, (Throwable) obj2);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (r7n8df4ovs.mode == 3) {
                    C3529OooOo0 oooOo0 = r7n8df4ovs.mediaDrm;
                    byte[] bArr2 = r7n8df4ovs.offlineLicenseKeySetId;
                    int i = C1919OooOo0o.HISPj7KHQ7;
                    oooOo0.provideKeyResponse(bArr2, bArr);
                    for (C3523OooO0oo eyd3OXAZgV : r7n8df4ovs.eventDispatchers.elementSet()) {
                        eyd3OXAZgV.eyd3OXAZgV();
                    }
                    return;
                }
                byte[] provideKeyResponse = r7n8df4ovs.mediaDrm.provideKeyResponse(r7n8df4ovs.sessionId, bArr);
                int i2 = r7n8df4ovs.mode;
                if (!((i2 != 2 && (i2 != 0 || r7n8df4ovs.offlineLicenseKeySetId == null)) || provideKeyResponse == null || provideKeyResponse.length == 0)) {
                    r7n8df4ovs.offlineLicenseKeySetId = provideKeyResponse;
                }
                r7n8df4ovs.state = 4;
                for (C3523OooO0oo Wja3o2vx62 : r7n8df4ovs.eventDispatchers.elementSet()) {
                    Wja3o2vx62.Wja3o2vx62();
                }
            } catch (Exception e) {
                e = e;
                r7n8df4ovs.OooO0oo(true, e);
            } catch (NoSuchMethodError e2) {
                e = e2;
                r7n8df4ovs.OooO0oo(true, e);
            }
        }
    }

    public static void cWbN6pumKk(R7N8DF4OVS r7n8df4ovs, Object obj, Object obj2) {
        if (obj != r7n8df4ovs.currentProvisionRequest) {
            return;
        }
        if (r7n8df4ovs.state == 2 || r7n8df4ovs.OooO0o()) {
            r7n8df4ovs.currentProvisionRequest = null;
            if (obj2 instanceof Exception) {
                ((OooO00o) r7n8df4ovs.provisioningManager).Wja3o2vx62((Exception) obj2, false);
                return;
            }
            try {
                r7n8df4ovs.mediaDrm.provideProvisionResponse((byte[]) obj2);
                ((OooO00o) r7n8df4ovs.provisioningManager).HISPj7KHQ7();
            } catch (Exception e) {
                ((OooO00o) r7n8df4ovs.provisioningManager).Wja3o2vx62(e, true);
            }
        }
    }

    public final void BsUTWEAMAI(C3523OooO0oo oooO0oo) {
        OooOOOO();
        int i = this.referenceCount;
        if (i <= 0) {
            OooO.eyd3OXAZgV(TAG, "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.referenceCount = i2;
        if (i2 == 0) {
            this.state = 0;
            BsUTWEAMAI bsUTWEAMAI = this.responseHandler;
            int i3 = C1919OooOo0o.HISPj7KHQ7;
            bsUTWEAMAI.removeCallbacksAndMessages((Object) null);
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
        if (oooO0oo != null) {
            this.eventDispatchers.Wja3o2vx62(oooO0oo);
            if (this.eventDispatchers.count(oooO0oo) == 0) {
                oooO0oo.cWbN6pumKk();
            }
        }
        Wja3o2vx62 wja3o2vx62 = this.referenceCountListener;
        int i4 = this.referenceCount;
        OooO0OO oooO0OO = ((OooO0O0) wja3o2vx62).HISPj7KHQ7;
        if (i4 == 1 && oooO0OO.prepareCallsCount > 0 && oooO0OO.sessionKeepaliveMs != C.TIME_UNSET) {
            oooO0OO.keepaliveSessions.add(this);
            Handler OooO0o0 = oooO0OO.playbackHandler;
            OooO0o0.getClass();
            OooO0o0.postAtTime(new C6600OooOo00((Object) this, 29), this, oooO0OO.sessionKeepaliveMs + SystemClock.uptimeMillis());
        } else if (i4 == 0) {
            oooO0OO.sessions.remove(this);
            if (oooO0OO.placeholderDrmSession == this) {
                oooO0OO.placeholderDrmSession = null;
            }
            if (oooO0OO.noMultiSessionDrmSession == this) {
                oooO0OO.noMultiSessionDrmSession = null;
            }
            oooO0OO.provisioningManagerImpl.eyd3OXAZgV(this);
            if (oooO0OO.sessionKeepaliveMs != C.TIME_UNSET) {
                Handler OooO0o02 = oooO0OO.playbackHandler;
                OooO0o02.getClass();
                OooO0o02.removeCallbacksAndMessages(this);
                oooO0OO.keepaliveSessions.remove(this);
            }
        }
        oooO0OO.OooOOO();
    }

    public final boolean DxDJysLV5r(String str) {
        OooOOOO();
        C3529OooOo0 oooOo0 = this.mediaDrm;
        byte[] bArr = this.sessionId;
        C8253OooO0Oo.OooOOOO(bArr);
        return oooOo0.DxDJysLV5r(str, bArr);
    }

    public final UUID HISPj7KHQ7() {
        OooOOOO();
        return this.uuid;
    }

    public final void OooO(int i) {
        if (i == 2 && this.mode == 0 && this.state == 4) {
            int i2 = C1919OooOo0o.HISPj7KHQ7;
            OooO0Oo(false);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x0089 A[Catch:{ NumberFormatException -> 0x008d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0Oo(boolean r11) {
        /*
            r10 = this;
            boolean r0 = r10.isPlaceholderSession
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            byte[] r0 = r10.sessionId
            int r1 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            int r1 = r10.mode
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L_0x0038
            if (r1 == r2) goto L_0x0038
            if (r1 == r3) goto L_0x0029
            r0 = 3
            if (r1 == r0) goto L_0x0018
            goto L_0x00f8
        L_0x0018:
            byte[] r1 = r10.offlineLicenseKeySetId
            r1.getClass()
            byte[] r1 = r10.sessionId
            r1.getClass()
            byte[] r1 = r10.offlineLicenseKeySetId
            r10.OooOO0O(r1, r0, r11)
            goto L_0x00f8
        L_0x0029:
            byte[] r1 = r10.offlineLicenseKeySetId
            if (r1 == 0) goto L_0x0033
            boolean r1 = r10.OooOOO()
            if (r1 == 0) goto L_0x00f8
        L_0x0033:
            r10.OooOO0O(r0, r3, r11)
            goto L_0x00f8
        L_0x0038:
            byte[] r1 = r10.offlineLicenseKeySetId
            if (r1 != 0) goto L_0x0041
            r10.OooOO0O(r0, r2, r11)
            goto L_0x00f8
        L_0x0041:
            int r1 = r10.state
            r2 = 4
            if (r1 == r2) goto L_0x004c
            boolean r1 = r10.OooOOO()
            if (r1 == 0) goto L_0x00f8
        L_0x004c:
            java.util.UUID r1 = oOOO0O0O.o00O000.OooO00o.DxDJysLV5r
            java.util.UUID r4 = r10.uuid
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L_0x005c
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L_0x00ac
        L_0x005c:
            java.util.Map r1 = r10.OooOOO0()
            if (r1 != 0) goto L_0x0064
            r1 = 0
            goto L_0x0095
        L_0x0064:
            android.util.Pair r4 = new android.util.Pair
            java.lang.String r5 = "LicenseDurationRemaining"
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            java.lang.Object r5 = r1.get(r5)     // Catch:{ NumberFormatException -> 0x007a }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ NumberFormatException -> 0x007a }
            if (r5 == 0) goto L_0x007a
            long r8 = java.lang.Long.parseLong(r5)     // Catch:{ NumberFormatException -> 0x007a }
            goto L_0x007b
        L_0x007a:
            r8 = r6
        L_0x007b:
            java.lang.Long r5 = java.lang.Long.valueOf(r8)
            java.lang.String r8 = "PlaybackDurationRemaining"
            java.lang.Object r1 = r1.get(r8)     // Catch:{ NumberFormatException -> 0x008d }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ NumberFormatException -> 0x008d }
            if (r1 == 0) goto L_0x008d
            long r6 = java.lang.Long.parseLong(r1)     // Catch:{ NumberFormatException -> 0x008d }
        L_0x008d:
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            r4.<init>(r5, r1)
            r1 = r4
        L_0x0095:
            r1.getClass()
            java.lang.Object r4 = r1.first
            java.lang.Long r4 = (java.lang.Long) r4
            long r4 = r4.longValue()
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r6 = r1.longValue()
            long r4 = java.lang.Math.min(r4, r6)
        L_0x00ac:
            int r1 = r10.mode
            if (r1 != 0) goto L_0x00cd
            r6 = 60
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 > 0) goto L_0x00cd
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Offline license has expired or will expire soon. Remaining seconds: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "DefaultDrmSession"
            oOOO0O0O.o00O00O.OooO.Wja3o2vx62(r2, r1)
            r10.OooOO0O(r0, r3, r11)
            goto L_0x00f8
        L_0x00cd:
            r0 = 0
            int r11 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r11 > 0) goto L_0x00dc
            androidx.media3.exoplayer.drm.KeysExpiredException r11 = new androidx.media3.exoplayer.drm.KeysExpiredException
            r11.<init>()
            r10.OooO0oO(r11, r3)
            goto L_0x00f8
        L_0x00dc:
            r10.state = r2
            oOOO0O0O.o00O00O.cWbN6pumKk r11 = r10.eventDispatchers
            java.util.Set r11 = r11.elementSet()
            java.util.Iterator r11 = r11.iterator()
        L_0x00e8:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L_0x00f8
            java.lang.Object r0 = r11.next()
            oOOO0O0O.oo00o.OooO0oo r0 = (oOOO0O0O.oo00o.C3523OooO0oo) r0
            r0.DxDJysLV5r()
            goto L_0x00e8
        L_0x00f8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oo00o.R7N8DF4OVS.OooO0Oo(boolean):void");
    }

    public final boolean OooO0o() {
        int i = this.state;
        return i == 3 || i == 4;
    }

    public final boolean OooO0o0(byte[] bArr) {
        OooOOOO();
        return Arrays.equals(this.sessionId, bArr);
    }

    public final void OooO0oO(Throwable th, int i) {
        int i2;
        int i3 = C1919OooOo0o.HISPj7KHQ7;
        if (i3 < 21 || !OooOOO.HISPj7KHQ7(th)) {
            if (i3 < 23 || !OooOOOO.HISPj7KHQ7(th)) {
                if (!(th instanceof NotProvisionedException) && !C8252OooO0OO.OooOOOo(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof UnsupportedDrmException) {
                        i2 = 6001;
                    } else if (th instanceof DefaultDrmSessionManager$MissingSchemeDataException) {
                        i2 = 6003;
                    } else if (th instanceof KeysExpiredException) {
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
            i2 = OooOOO.Wja3o2vx62(th);
        }
        this.lastException = new DrmSession$DrmSessionException(th, i2);
        OooO.DxDJysLV5r(TAG, "DRM session error", th);
        if (th instanceof Exception) {
            for (C3523OooO0oo R7N8DF4OVS : this.eventDispatchers.elementSet()) {
                R7N8DF4OVS.R7N8DF4OVS((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            throw new IllegalStateException("Unexpected Throwable subclass", th);
        } else if (!C8252OooO0OO.OooOOo0(th) && !C8252OooO0OO.OooOOOo(th)) {
            throw ((Error) th);
        }
        if (this.state != 4) {
            this.state = 1;
        }
    }

    public final void OooO0oo(boolean z, Throwable th) {
        if ((th instanceof NotProvisionedException) || C8252OooO0OO.OooOOOo(th)) {
            ((OooO00o) this.provisioningManager).DxDJysLV5r(this);
        } else {
            OooO0oO(th, z ? 1 : 2);
        }
    }

    public final boolean OooOO0() {
        if (OooO0o()) {
            return true;
        }
        try {
            byte[] openSession = this.mediaDrm.openSession();
            this.sessionId = openSession;
            this.mediaDrm.BsUTWEAMAI(openSession, this.playerId);
            this.cryptoConfig = this.mediaDrm.Wja3o2vx62(this.sessionId);
            this.state = 3;
            for (C3523OooO0oo BsUTWEAMAI : this.eventDispatchers.elementSet()) {
                BsUTWEAMAI.BsUTWEAMAI(3);
            }
            this.sessionId.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            ((OooO00o) this.provisioningManager).DxDJysLV5r(this);
            return false;
        } catch (Exception | NoSuchMethodError e) {
            if (C8252OooO0OO.OooOOOo(e)) {
                ((OooO00o) this.provisioningManager).DxDJysLV5r(this);
                return false;
            }
            OooO0oO(e, 1);
            return false;
        }
    }

    public final void OooOO0O(byte[] bArr, int i, boolean z) {
        try {
            C3526OooOOo eyd3OXAZgV = this.mediaDrm.eyd3OXAZgV(bArr, this.HISPj7KHQ7, i, this.keyRequestParameters);
            this.currentKeyRequest = eyd3OXAZgV;
            eyd3OXAZgV eyd3oxazgv = this.requestHandler;
            int i2 = C1919OooOo0o.HISPj7KHQ7;
            eyd3OXAZgV.getClass();
            eyd3oxazgv.getClass();
            eyd3oxazgv.obtainMessage(2, new DxDJysLV5r(OooOOOO.HISPj7KHQ7(), z, SystemClock.elapsedRealtime(), eyd3OXAZgV)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            OooO0oo(true, e);
        }
    }

    public final void OooOO0o() {
        OooOo00 provisionRequest = this.mediaDrm.getProvisionRequest();
        this.currentProvisionRequest = provisionRequest;
        eyd3OXAZgV eyd3oxazgv = this.requestHandler;
        int i = C1919OooOo0o.HISPj7KHQ7;
        provisionRequest.getClass();
        eyd3oxazgv.getClass();
        eyd3oxazgv.obtainMessage(1, new DxDJysLV5r(OooOOOO.HISPj7KHQ7(), true, SystemClock.elapsedRealtime(), provisionRequest)).sendToTarget();
    }

    public final boolean OooOOO() {
        try {
            this.mediaDrm.restoreKeys(this.sessionId, this.offlineLicenseKeySetId);
            return true;
        } catch (Exception | NoSuchMethodError e) {
            OooO0oO(e, 1);
            return false;
        }
    }

    public final Map OooOOO0() {
        OooOOOO();
        byte[] bArr = this.sessionId;
        if (bArr == null) {
            return null;
        }
        return this.mediaDrm.queryKeyStatus(bArr);
    }

    public final void OooOOOO() {
        if (Thread.currentThread() != this.playbackLooper.getThread()) {
            OooO.cWbN6pumKk(TAG, "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.playbackLooper.getThread().getName(), new IllegalStateException());
        }
    }

    public final void R7N8DF4OVS(C3523OooO0oo oooO0oo) {
        OooOOOO();
        boolean z = false;
        if (this.referenceCount < 0) {
            OooO.eyd3OXAZgV(TAG, "Session reference count less than zero: " + this.referenceCount);
            this.referenceCount = 0;
        }
        if (oooO0oo != null) {
            this.eventDispatchers.HISPj7KHQ7(oooO0oo);
        }
        int i = this.referenceCount + 1;
        this.referenceCount = i;
        if (i == 1) {
            if (this.state == 2) {
                z = true;
            }
            C8253OooO0Oo.OooOOO0(z);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.requestHandlerThread = handlerThread;
            handlerThread.start();
            this.requestHandler = new eyd3OXAZgV(this, this.requestHandlerThread.getLooper());
            if (OooOO0()) {
                OooO0Oo(true);
            }
        } else if (oooO0oo != null && OooO0o() && this.eventDispatchers.count(oooO0oo) == 1) {
            oooO0oo.BsUTWEAMAI(this.state);
        }
        OooO0OO oooO0OO = ((OooO0O0) this.referenceCountListener).HISPj7KHQ7;
        if (oooO0OO.sessionKeepaliveMs != C.TIME_UNSET) {
            oooO0OO.keepaliveSessions.remove(this);
            Handler OooO0o0 = oooO0OO.playbackHandler;
            OooO0o0.getClass();
            OooO0o0.removeCallbacksAndMessages(this);
        }
    }

    public final boolean Wja3o2vx62() {
        OooOOOO();
        return this.playClearSamplesWithoutKeys;
    }

    public final C1932Wja3o2vx62 eyd3OXAZgV() {
        OooOOOO();
        return this.cryptoConfig;
    }

    public final DrmSession$DrmSessionException getError() {
        OooOOOO();
        if (this.state == 1) {
            return this.lastException;
        }
        return null;
    }

    public final int getState() {
        OooOOOO();
        return this.state;
    }
}
