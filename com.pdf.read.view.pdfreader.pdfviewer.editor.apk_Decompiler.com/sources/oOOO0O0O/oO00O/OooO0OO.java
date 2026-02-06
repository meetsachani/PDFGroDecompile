package oOOO0O0O.oo00o;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Wja3o2vx62;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager$MissingSchemeDataException;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import com.google.common.collect.C4924OoooOoO;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import oOOO0O0O.OooOO0.SJowARcXwM;
import oOOO0O0O.o00O000.C1886Oooo00O;
import oOOO0O0O.o00O000.OooO00o;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00o.C1953OooOOOo;
import oOOO0O0O.o00O0Oo0.C2152OooO0Oo;
import oOOO0O0O.o0Ooo.oOO00O;
import oOOO0O0O.oO000O0O.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooO0OO implements C3524OooOO0o {
    private static final String TAG = "DefaultDrmSessionMgr";
    public volatile SJowARcXwM Wja3o2vx62;
    private final C3532OooOoO callback;
    private C3529OooOo0 exoMediaDrm;
    private final C3528OooOOoo exoMediaDrmProvider;
    /* access modifiers changed from: private */
    public final Set<R7N8DF4OVS> keepaliveSessions = C4924OoooOoO.OooOOO0();
    private final HashMap<String, String> keyRequestParameters;
    private final C2152OooO0Oo loadErrorHandlingPolicy;
    private int mode = 0;
    private final boolean multiSession;
    /* access modifiers changed from: private */
    public R7N8DF4OVS noMultiSessionDrmSession;
    private byte[] offlineLicenseKeySetId;
    /* access modifiers changed from: private */
    public R7N8DF4OVS placeholderDrmSession;
    private final boolean playClearSamplesWithoutKeys;
    /* access modifiers changed from: private */
    public Handler playbackHandler;
    /* access modifiers changed from: private */
    public Looper playbackLooper;
    private C1953OooOOOo playerId;
    /* access modifiers changed from: private */
    public final Set<OyIbF7L6XB> preacquiredSessionReferences = C4924OoooOoO.OooOOO0();
    /* access modifiers changed from: private */
    public int prepareCallsCount;
    /* access modifiers changed from: private */
    public final OooO00o provisioningManagerImpl = new OooO00o();
    private final OooO0O0 referenceCountListener = new OooO0O0(this);
    /* access modifiers changed from: private */
    public final long sessionKeepaliveMs;
    /* access modifiers changed from: private */
    public final List<R7N8DF4OVS> sessions = new ArrayList();
    private final int[] useDrmSessionsForClearContentTrackTypes;
    private final UUID uuid;

    public OooO0OO(UUID uuid2, C3528OooOOoo oooOOoo, C3533OooOoO0 oooOoO0, HashMap hashMap, boolean z, int[] iArr, boolean z2, C2152OooO0Oo oooO0Oo, long j) {
        uuid2.getClass();
        C8253OooO0Oo.OooO(!OooO00o.Wja3o2vx62.equals(uuid2), "Use C.CLEARKEY_UUID instead");
        this.uuid = uuid2;
        this.exoMediaDrmProvider = oooOOoo;
        this.callback = oooOoO0;
        this.keyRequestParameters = hashMap;
        this.multiSession = z;
        this.useDrmSessionsForClearContentTrackTypes = iArr;
        this.playClearSamplesWithoutKeys = z2;
        this.loadErrorHandlingPolicy = oooO0Oo;
        this.sessionKeepaliveMs = j;
    }

    public static boolean OooOO0(R7N8DF4OVS r7n8df4ovs) {
        if (r7n8df4ovs.getState() != 1) {
            return false;
        }
        DrmSession$DrmSessionException error = r7n8df4ovs.getError();
        error.getClass();
        Throwable cause = error.getCause();
        return (cause instanceof ResourceBusyException) || C8252OooO0OO.OooOOo0(cause);
    }

    public static ArrayList OooOOO0(DrmInitData drmInitData, UUID uuid2, boolean z) {
        ArrayList arrayList = new ArrayList(drmInitData.o0000OO);
        for (int i = 0; i < drmInitData.o0000OO; i++) {
            DrmInitData.SchemeData eyd3OXAZgV = drmInitData.eyd3OXAZgV(i);
            if ((eyd3OXAZgV.HISPj7KHQ7(uuid2) || (OooO00o.eyd3OXAZgV.equals(uuid2) && eyd3OXAZgV.HISPj7KHQ7(OooO00o.Wja3o2vx62))) && (eyd3OXAZgV.o0000OOo != null || z)) {
                arrayList.add(eyd3OXAZgV);
            }
        }
        return arrayList;
    }

    public final int BsUTWEAMAI(Wja3o2vx62 wja3o2vx62) {
        OooOOOo(false);
        C3529OooOo0 oooOo0 = this.exoMediaDrm;
        oooOo0.getClass();
        int HISPj7KHQ7 = oooOo0.HISPj7KHQ7();
        DrmInitData drmInitData = wja3o2vx62.OooO;
        if (drmInitData == null) {
            int BsUTWEAMAI = C1886Oooo00O.BsUTWEAMAI(wja3o2vx62.OooO0o0);
            int[] iArr = this.useDrmSessionsForClearContentTrackTypes;
            int i = 0;
            while (true) {
                if (i >= iArr.length) {
                    i = -1;
                    break;
                } else if (iArr[i] == BsUTWEAMAI) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                return HISPj7KHQ7;
            }
            return 0;
        } else if (this.offlineLicenseKeySetId != null) {
            return HISPj7KHQ7;
        } else {
            if (OooOOO0(drmInitData, this.uuid, true).isEmpty()) {
                if (drmInitData.o0000OO == 1 && drmInitData.eyd3OXAZgV(0).HISPj7KHQ7(OooO00o.Wja3o2vx62)) {
                    OooO.R7N8DF4OVS(TAG, "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.uuid);
                }
                return 1;
            }
            String str = drmInitData.o0000OO0;
            if (str == null || C.CENC_TYPE_cenc.equals(str)) {
                return HISPj7KHQ7;
            }
            if (C.CENC_TYPE_cbcs.equals(str)) {
                if (C1919OooOo0o.HISPj7KHQ7 >= 25) {
                    return HISPj7KHQ7;
                }
            } else if (!C.CENC_TYPE_cbc1.equals(str) && !C.CENC_TYPE_cens.equals(str)) {
                return HISPj7KHQ7;
            }
            return 1;
        }
    }

    public final OooOO0O DxDJysLV5r(C3523OooO0oo oooO0oo, Wja3o2vx62 wja3o2vx62) {
        C8253OooO0Oo.OooOOO0(this.prepareCallsCount > 0);
        C8253OooO0Oo.OooOOOO(this.playbackLooper);
        OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(this, oooO0oo);
        Handler handler = this.playbackHandler;
        handler.getClass();
        handler.post(new OooOO0O(12, oyIbF7L6XB, wja3o2vx62));
        return oyIbF7L6XB;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: oOOO0O0O.oo00o.OooOo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: oOOO0O0O.oo00o.OooOo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v18, resolved type: oOOO0O0O.oo00o.OooOo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7() {
        /*
            r4 = this;
            r0 = 1
            r4.OooOOOo(r0)
            int r1 = r4.prepareCallsCount
            int r2 = r1 + 1
            r4.prepareCallsCount = r2
            if (r1 == 0) goto L_0x000d
            return
        L_0x000d:
            oOOO0O0O.oo00o.OooOo0 r1 = r4.exoMediaDrm
            if (r1 != 0) goto L_0x005b
            oOOO0O0O.oo00o.OooOOoo r1 = r4.exoMediaDrmProvider
            java.util.UUID r2 = r4.uuid
            oOOO0O0O.o0oooOoO.OooO0o r1 = (oOOO0O0O.o0oooOoO.C7044OooO0o) r1
            r1.getClass()
            oOOO0O0O.oo00o.OooOo r1 = new oOOO0O0O.oo00o.OooOo     // Catch:{ UnsupportedSchemeException -> 0x0022, Exception -> 0x0020 }
            r1.<init>(r2)     // Catch:{ UnsupportedSchemeException -> 0x0022, Exception -> 0x0020 }
            goto L_0x004e
        L_0x0020:
            r0 = move-exception
            goto L_0x0024
        L_0x0022:
            r1 = move-exception
            goto L_0x002b
        L_0x0024:
            androidx.media3.exoplayer.drm.UnsupportedDrmException r1 = new androidx.media3.exoplayer.drm.UnsupportedDrmException     // Catch:{ UnsupportedDrmException -> 0x0031 }
            r3 = 2
            r1.<init>(r3, r0)     // Catch:{ UnsupportedDrmException -> 0x0031 }
            throw r1     // Catch:{ UnsupportedDrmException -> 0x0031 }
        L_0x002b:
            androidx.media3.exoplayer.drm.UnsupportedDrmException r3 = new androidx.media3.exoplayer.drm.UnsupportedDrmException     // Catch:{ UnsupportedDrmException -> 0x0031 }
            r3.<init>(r0, r1)     // Catch:{ UnsupportedDrmException -> 0x0031 }
            throw r3     // Catch:{ UnsupportedDrmException -> 0x0031 }
        L_0x0031:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to instantiate a FrameworkMediaDrm for uuid: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = "."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "FrameworkMediaDrm"
            oOOO0O0O.o00O00O.OooO.eyd3OXAZgV(r1, r0)
            oOOO0O0O.oo00o.OooOOOo r1 = new oOOO0O0O.oo00o.OooOOOo
            r1.<init>()
        L_0x004e:
            r4.exoMediaDrm = r1
            oOOO0O0O.o0ooOO.R7N8DF4OVS r0 = new oOOO0O0O.o0ooOO.R7N8DF4OVS
            r2 = 26
            r0.<init>(r4, r2)
            r1.R7N8DF4OVS(r0)
            goto L_0x007e
        L_0x005b:
            long r0 = r4.sessionKeepaliveMs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x007e
            r0 = 0
        L_0x0067:
            java.util.List<oOOO0O0O.oo00o.R7N8DF4OVS> r1 = r4.sessions
            int r1 = r1.size()
            if (r0 >= r1) goto L_0x007e
            java.util.List<oOOO0O0O.oo00o.R7N8DF4OVS> r1 = r4.sessions
            java.lang.Object r1 = r1.get(r0)
            oOOO0O0O.oo00o.R7N8DF4OVS r1 = (oOOO0O0O.oo00o.R7N8DF4OVS) r1
            r2 = 0
            r1.R7N8DF4OVS(r2)
            int r0 = r0 + 1
            goto L_0x0067
        L_0x007e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oo00o.OooO0OO.HISPj7KHQ7():void");
    }

    public final C3521OooO0o0 OooO(Looper looper, C3523OooO0oo oooO0oo, Wja3o2vx62 wja3o2vx62, boolean z) {
        ArrayList arrayList;
        if (this.Wja3o2vx62 == null) {
            this.Wja3o2vx62 = new SJowARcXwM(this, looper, 6);
        }
        DrmInitData drmInitData = wja3o2vx62.OooO;
        int i = 0;
        R7N8DF4OVS r7n8df4ovs = null;
        if (drmInitData == null) {
            int BsUTWEAMAI = C1886Oooo00O.BsUTWEAMAI(wja3o2vx62.OooO0o0);
            C3529OooOo0 oooOo0 = this.exoMediaDrm;
            oooOo0.getClass();
            if (oooOo0.HISPj7KHQ7() == 2 && C3530OooOo0O.eyd3OXAZgV) {
                return null;
            }
            int[] iArr = this.useDrmSessionsForClearContentTrackTypes;
            while (true) {
                if (i >= iArr.length) {
                    i = -1;
                    break;
                } else if (iArr[i] == BsUTWEAMAI) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1 || oooOo0.HISPj7KHQ7() == 1) {
                return null;
            }
            R7N8DF4OVS r7n8df4ovs2 = this.placeholderDrmSession;
            if (r7n8df4ovs2 == null) {
                R7N8DF4OVS OooOO0o = OooOO0o(ImmutableList.of(), true, (C3523OooO0oo) null, z);
                this.sessions.add(OooOO0o);
                this.placeholderDrmSession = OooOO0o;
            } else {
                r7n8df4ovs2.R7N8DF4OVS((C3523OooO0oo) null);
            }
            return this.placeholderDrmSession;
        }
        if (this.offlineLicenseKeySetId == null) {
            arrayList = OooOOO0(drmInitData, this.uuid, false);
            if (arrayList.isEmpty()) {
                DefaultDrmSessionManager$MissingSchemeDataException defaultDrmSessionManager$MissingSchemeDataException = new DefaultDrmSessionManager$MissingSchemeDataException(this.uuid);
                OooO.DxDJysLV5r(TAG, "DRM error", defaultDrmSessionManager$MissingSchemeDataException);
                if (oooO0oo != null) {
                    oooO0oo.R7N8DF4OVS(defaultDrmSessionManager$MissingSchemeDataException);
                }
                return new C3527OooOOo0(new DrmSession$DrmSessionException(defaultDrmSessionManager$MissingSchemeDataException, 6003));
            }
        } else {
            arrayList = null;
        }
        if (this.multiSession) {
            Iterator<R7N8DF4OVS> it2 = this.sessions.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                R7N8DF4OVS next = it2.next();
                if (C1919OooOo0o.HISPj7KHQ7(next.HISPj7KHQ7, arrayList)) {
                    r7n8df4ovs = next;
                    break;
                }
            }
        } else {
            r7n8df4ovs = this.noMultiSessionDrmSession;
        }
        if (r7n8df4ovs == null) {
            r7n8df4ovs = OooOO0o(arrayList, false, oooO0oo, z);
            if (!this.multiSession) {
                this.noMultiSessionDrmSession = r7n8df4ovs;
            }
            this.sessions.add(r7n8df4ovs);
        } else {
            r7n8df4ovs.R7N8DF4OVS(oooO0oo);
        }
        return r7n8df4ovs;
    }

    public final R7N8DF4OVS OooOO0O(List list, boolean z, C3523OooO0oo oooO0oo) {
        this.exoMediaDrm.getClass();
        UUID uuid2 = this.uuid;
        C3529OooOo0 oooOo0 = this.exoMediaDrm;
        OooO00o oooO00o = this.provisioningManagerImpl;
        OooO0O0 oooO0O0 = this.referenceCountListener;
        int i = this.mode;
        byte[] bArr = this.offlineLicenseKeySetId;
        HashMap<String, String> hashMap = this.keyRequestParameters;
        C3532OooOoO oooOoO = this.callback;
        Looper looper = this.playbackLooper;
        looper.getClass();
        C2152OooO0Oo oooO0Oo = this.loadErrorHandlingPolicy;
        C1953OooOOOo oooOOOo = this.playerId;
        oooOOOo.getClass();
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(uuid2, oooOo0, oooO00o, oooO0O0, list, i, this.playClearSamplesWithoutKeys | z, z, bArr, hashMap, oooOoO, looper, oooO0Oo, oooOOOo);
        r7n8df4ovs.R7N8DF4OVS(oooO0oo);
        if (this.sessionKeepaliveMs != C.TIME_UNSET) {
            r7n8df4ovs.R7N8DF4OVS((C3523OooO0oo) null);
        }
        return r7n8df4ovs;
    }

    public final R7N8DF4OVS OooOO0o(List list, boolean z, C3523OooO0oo oooO0oo, boolean z2) {
        R7N8DF4OVS OooOO0O = OooOO0O(list, z, oooO0oo);
        if (OooOO0(OooOO0O) && !this.keepaliveSessions.isEmpty()) {
            oOO00O it2 = ImmutableSet.copyOf(this.keepaliveSessions).iterator();
            while (it2.hasNext()) {
                ((C3521OooO0o0) it2.next()).BsUTWEAMAI((C3523OooO0oo) null);
            }
            OooOO0O.BsUTWEAMAI(oooO0oo);
            if (this.sessionKeepaliveMs != C.TIME_UNSET) {
                OooOO0O.BsUTWEAMAI((C3523OooO0oo) null);
            }
            OooOO0O = OooOO0O(list, z, oooO0oo);
        }
        if (!OooOO0(OooOO0O) || !z2 || this.preacquiredSessionReferences.isEmpty()) {
            return OooOO0O;
        }
        oOO00O it3 = ImmutableSet.copyOf(this.preacquiredSessionReferences).iterator();
        while (it3.hasNext()) {
            ((OyIbF7L6XB) it3.next()).release();
        }
        if (!this.keepaliveSessions.isEmpty()) {
            oOO00O it4 = ImmutableSet.copyOf(this.keepaliveSessions).iterator();
            while (it4.hasNext()) {
                ((C3521OooO0o0) it4.next()).BsUTWEAMAI((C3523OooO0oo) null);
            }
        }
        OooOO0O.BsUTWEAMAI(oooO0oo);
        if (this.sessionKeepaliveMs != C.TIME_UNSET) {
            OooOO0O.BsUTWEAMAI((C3523OooO0oo) null);
        }
        return OooOO0O(list, z, oooO0oo);
    }

    public final void OooOOO() {
        if (this.exoMediaDrm != null && this.prepareCallsCount == 0 && this.sessions.isEmpty() && this.preacquiredSessionReferences.isEmpty()) {
            C3529OooOo0 oooOo0 = this.exoMediaDrm;
            oooOo0.getClass();
            oooOo0.release();
            this.exoMediaDrm = null;
        }
    }

    public final void OooOOOO(byte[] bArr) {
        C8253OooO0Oo.OooOOO0(this.sessions.isEmpty());
        this.mode = 0;
        this.offlineLicenseKeySetId = bArr;
    }

    public final void OooOOOo(boolean z) {
        if (!z || this.playbackLooper != null) {
            Thread currentThread = Thread.currentThread();
            Looper looper = this.playbackLooper;
            looper.getClass();
            if (currentThread != looper.getThread()) {
                OooO.cWbN6pumKk(TAG, "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.playbackLooper.getThread().getName(), new IllegalStateException());
                return;
            }
            return;
        }
        OooO.cWbN6pumKk(TAG, "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
    }

    public final void Wja3o2vx62(Looper looper, C1953OooOOOo oooOOOo) {
        synchronized (this) {
            try {
                Looper looper2 = this.playbackLooper;
                if (looper2 == null) {
                    this.playbackLooper = looper;
                    this.playbackHandler = new Handler(looper);
                } else {
                    C8253OooO0Oo.OooOOO0(looper2 == looper);
                    this.playbackHandler.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.playerId = oooOOOo;
    }

    public final C3521OooO0o0 eyd3OXAZgV(C3523OooO0oo oooO0oo, Wja3o2vx62 wja3o2vx62) {
        boolean z = false;
        OooOOOo(false);
        if (this.prepareCallsCount > 0) {
            z = true;
        }
        C8253OooO0Oo.OooOOO0(z);
        C8253OooO0Oo.OooOOOO(this.playbackLooper);
        return OooO(this.playbackLooper, oooO0oo, wja3o2vx62, true);
    }

    public final void release() {
        OooOOOo(true);
        int i = this.prepareCallsCount - 1;
        this.prepareCallsCount = i;
        if (i == 0) {
            if (this.sessionKeepaliveMs != C.TIME_UNSET) {
                ArrayList arrayList = new ArrayList(this.sessions);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((R7N8DF4OVS) arrayList.get(i2)).BsUTWEAMAI((C3523OooO0oo) null);
                }
            }
            oOO00O it2 = ImmutableSet.copyOf(this.preacquiredSessionReferences).iterator();
            while (it2.hasNext()) {
                ((OyIbF7L6XB) it2.next()).release();
            }
            OooOOO();
        }
    }
}
