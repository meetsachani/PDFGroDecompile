package com.google.android.exoplayer2.drm;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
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
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4144OooO0OO;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0OO.C4223OooO0oo;
import oOOO0O0O.o0OOo0o.C4272OooO;
import oOOO0O0O.o0OOo0o.C4273OooO00o;
import oOOO0O0O.o0OOo0o.C4275OooO0OO;
import oOOO0O0O.o0OOo0o.C4277OooO0o;
import oOOO0O0O.o0OOo0o.C4281OooOO0;
import oOOO0O0O.o0OOo0o.C4286OooOOOO;
import oOOO0O0O.o0OOo0o.C4289OooOOo0;
import oOOO0O0O.o0OOo0o.C4290OooOOoo;
import oOOO0O0O.o0OOo0o.C4293OooOo0O;
import oOOO0O0O.o0OOo0o.C4294OooOo0o;
import oOOO0O0O.o0OOo0o.C4295OyIbF7L6XB;
import oOOO0O0O.o0OOo0o.C4297SJowARcXwM;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.OooOo00;
import oOOO0O0O.o0Oo0Oo0.C4666OooOo0O;
import oOOO0O0O.o0Ooo.oOO00O;

public final class Wja3o2vx62 implements C4281OooOO0 {
    private static final String TAG = "DefaultDrmSessionMgr";
    public volatile SJowARcXwM Wja3o2vx62;
    private final C4294OooOo0o callback;
    @Nullable
    private BsUTWEAMAI exoMediaDrm;
    private final C4289OooOOo0 exoMediaDrmProvider;
    /* access modifiers changed from: private */
    public final Set<HISPj7KHQ7> keepaliveSessions = C4924OoooOoO.OooOOO0();
    private final HashMap<String, String> keyRequestParameters;
    private final C4666OooOo0O loadErrorHandlingPolicy;
    private int mode = 0;
    private final boolean multiSession;
    /* access modifiers changed from: private */
    @Nullable
    public HISPj7KHQ7 noMultiSessionDrmSession;
    @Nullable
    private byte[] offlineLicenseKeySetId;
    /* access modifiers changed from: private */
    @Nullable
    public HISPj7KHQ7 placeholderDrmSession;
    private final boolean playClearSamplesWithoutKeys;
    /* access modifiers changed from: private */
    public Handler playbackHandler;
    /* access modifiers changed from: private */
    public Looper playbackLooper;
    private C4223OooO0oo playerId;
    /* access modifiers changed from: private */
    public final Set<C4297SJowARcXwM> preacquiredSessionReferences = C4924OoooOoO.OooOOO0();
    /* access modifiers changed from: private */
    public int prepareCallsCount;
    /* access modifiers changed from: private */
    public final C4295OyIbF7L6XB provisioningManagerImpl = new C4295OyIbF7L6XB();
    private final C4273OooO00o referenceCountListener = new C4273OooO00o(this);
    /* access modifiers changed from: private */
    public final long sessionKeepaliveMs;
    /* access modifiers changed from: private */
    public final List<HISPj7KHQ7> sessions = new ArrayList();
    private final int[] useDrmSessionsForClearContentTrackTypes;
    private final UUID uuid;

    public Wja3o2vx62(UUID uuid2, C4289OooOOo0 oooOOo0, C4293OooOo0O oooOo0O, HashMap hashMap, boolean z, int[] iArr, boolean z2, C4666OooOo0O oooOo0O2, long j) {
        uuid2.getClass();
        C3607eyd3OXAZgV.OooO0O0(!C4144OooO0OO.Wja3o2vx62.equals(uuid2), "Use C.CLEARKEY_UUID instead");
        this.uuid = uuid2;
        this.exoMediaDrmProvider = oooOOo0;
        this.callback = oooOo0O;
        this.keyRequestParameters = hashMap;
        this.multiSession = z;
        this.useDrmSessionsForClearContentTrackTypes = iArr;
        this.playClearSamplesWithoutKeys = z2;
        this.loadErrorHandlingPolicy = oooOo0O2;
        this.sessionKeepaliveMs = j;
    }

    public static boolean OooOO0(HISPj7KHQ7 hISPj7KHQ7) {
        if (hISPj7KHQ7.getState() == 1) {
            if (C4650Oooo0o0.HISPj7KHQ7 < 19) {
                return true;
            }
            DrmSession$DrmSessionException error = hISPj7KHQ7.getError();
            error.getClass();
            if (error.getCause() instanceof ResourceBusyException) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList OooOOO0(DrmInitData drmInitData, UUID uuid2, boolean z) {
        ArrayList arrayList = new ArrayList(drmInitData.o0000OO);
        for (int i = 0; i < drmInitData.o0000OO; i++) {
            DrmInitData.SchemeData eyd3OXAZgV = drmInitData.eyd3OXAZgV(i);
            if ((eyd3OXAZgV.HISPj7KHQ7(uuid2) || (C4144OooO0OO.eyd3OXAZgV.equals(uuid2) && eyd3OXAZgV.HISPj7KHQ7(C4144OooO0OO.Wja3o2vx62))) && (eyd3OXAZgV.o0000OOo != null || z)) {
                arrayList.add(eyd3OXAZgV);
            }
        }
        return arrayList;
    }

    public final C4275OooO0OO BsUTWEAMAI(C4277OooO0o oooO0o, Oooo000 oooo000) {
        C3607eyd3OXAZgV.OooO0Oo(this.prepareCallsCount > 0);
        C3607eyd3OXAZgV.OooO0o0(this.playbackLooper);
        return OooO(this.playbackLooper, oooO0o, oooo000, true);
    }

    public final int DxDJysLV5r(Oooo000 oooo000) {
        BsUTWEAMAI bsUTWEAMAI = this.exoMediaDrm;
        bsUTWEAMAI.getClass();
        int HISPj7KHQ7 = bsUTWEAMAI.HISPj7KHQ7();
        DrmInitData drmInitData = oooo000.o0000oo0;
        if (drmInitData == null) {
            int R7N8DF4OVS = OooOo00.R7N8DF4OVS(oooo000.o0000oO0);
            int[] iArr = this.useDrmSessionsForClearContentTrackTypes;
            int i = 0;
            while (true) {
                if (i >= iArr.length) {
                    i = -1;
                    break;
                } else if (iArr[i] == R7N8DF4OVS) {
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
                if (drmInitData.o0000OO == 1 && drmInitData.eyd3OXAZgV(0).HISPj7KHQ7(C4144OooO0OO.Wja3o2vx62)) {
                    C4632OooOOOo.R7N8DF4OVS(TAG, "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.uuid);
                }
                return 1;
            }
            String str = drmInitData.o0000OO0;
            if (str == null || C.CENC_TYPE_cenc.equals(str)) {
                return HISPj7KHQ7;
            }
            if (C.CENC_TYPE_cbcs.equals(str)) {
                if (C4650Oooo0o0.HISPj7KHQ7 >= 25) {
                    return HISPj7KHQ7;
                }
            } else if (!C.CENC_TYPE_cbc1.equals(str) && !C.CENC_TYPE_cens.equals(str)) {
                return HISPj7KHQ7;
            }
            return 1;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: com.google.android.exoplayer2.drm.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v16, resolved type: com.google.android.exoplayer2.drm.R7N8DF4OVS} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v17, resolved type: com.google.android.exoplayer2.drm.R7N8DF4OVS} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7() {
        /*
            r4 = this;
            int r0 = r4.prepareCallsCount
            int r1 = r0 + 1
            r4.prepareCallsCount = r1
            if (r0 == 0) goto L_0x0009
            return
        L_0x0009:
            com.google.android.exoplayer2.drm.BsUTWEAMAI r0 = r4.exoMediaDrm
            if (r0 != 0) goto L_0x0058
            oOOO0O0O.o0OOo0o.OooOOo0 r0 = r4.exoMediaDrmProvider
            java.util.UUID r1 = r4.uuid
            oOOO0O0O.o0OOo0OO.R7N8DF4OVS r0 = (oOOO0O0O.o0OOo0OO.R7N8DF4OVS) r0
            r0.getClass()
            com.google.android.exoplayer2.drm.R7N8DF4OVS r0 = new com.google.android.exoplayer2.drm.R7N8DF4OVS     // Catch:{ UnsupportedSchemeException -> 0x001e, Exception -> 0x001c }
            r0.<init>(r1)     // Catch:{ UnsupportedSchemeException -> 0x001e, Exception -> 0x001c }
            goto L_0x004b
        L_0x001c:
            r0 = move-exception
            goto L_0x0020
        L_0x001e:
            r0 = move-exception
            goto L_0x0027
        L_0x0020:
            com.google.android.exoplayer2.drm.UnsupportedDrmException r2 = new com.google.android.exoplayer2.drm.UnsupportedDrmException     // Catch:{ UnsupportedDrmException -> 0x002e }
            r3 = 2
            r2.<init>(r3, r0)     // Catch:{ UnsupportedDrmException -> 0x002e }
            throw r2     // Catch:{ UnsupportedDrmException -> 0x002e }
        L_0x0027:
            com.google.android.exoplayer2.drm.UnsupportedDrmException r2 = new com.google.android.exoplayer2.drm.UnsupportedDrmException     // Catch:{ UnsupportedDrmException -> 0x002e }
            r3 = 1
            r2.<init>(r3, r0)     // Catch:{ UnsupportedDrmException -> 0x002e }
            throw r2     // Catch:{ UnsupportedDrmException -> 0x002e }
        L_0x002e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to instantiate a FrameworkMediaDrm for uuid: "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r1 = "."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "FrameworkMediaDrm"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.eyd3OXAZgV(r1, r0)
            com.google.android.exoplayer2.drm.DxDJysLV5r r0 = new com.google.android.exoplayer2.drm.DxDJysLV5r
            r0.<init>()
        L_0x004b:
            r4.exoMediaDrm = r0
            oOOO0O0O.o0OO.SJowARcXwM r1 = new oOOO0O0O.o0OO.SJowARcXwM
            r2 = 11
            r1.<init>(r4, r2)
            r0.R7N8DF4OVS(r1)
            goto L_0x007b
        L_0x0058:
            long r0 = r4.sessionKeepaliveMs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x007b
            r0 = 0
        L_0x0064:
            java.util.List<com.google.android.exoplayer2.drm.HISPj7KHQ7> r1 = r4.sessions
            int r1 = r1.size()
            if (r0 >= r1) goto L_0x007b
            java.util.List<com.google.android.exoplayer2.drm.HISPj7KHQ7> r1 = r4.sessions
            java.lang.Object r1 = r1.get(r0)
            com.google.android.exoplayer2.drm.HISPj7KHQ7 r1 = (com.google.android.exoplayer2.drm.HISPj7KHQ7) r1
            r2 = 0
            r1.R7N8DF4OVS(r2)
            int r0 = r0 + 1
            goto L_0x0064
        L_0x007b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.drm.Wja3o2vx62.HISPj7KHQ7():void");
    }

    public final C4275OooO0OO OooO(Looper looper, C4277OooO0o oooO0o, Oooo000 oooo000, boolean z) {
        ArrayList arrayList;
        if (this.Wja3o2vx62 == null) {
            this.Wja3o2vx62 = new SJowARcXwM(this, looper, 4);
        }
        DrmInitData drmInitData = oooo000.o0000oo0;
        int i = 0;
        HISPj7KHQ7 hISPj7KHQ7 = null;
        if (drmInitData == null) {
            int R7N8DF4OVS = OooOo00.R7N8DF4OVS(oooo000.o0000oO0);
            BsUTWEAMAI bsUTWEAMAI = this.exoMediaDrm;
            bsUTWEAMAI.getClass();
            if (bsUTWEAMAI.HISPj7KHQ7() == 2 && C4290OooOOoo.DxDJysLV5r) {
                return null;
            }
            int[] iArr = this.useDrmSessionsForClearContentTrackTypes;
            while (true) {
                if (i >= iArr.length) {
                    i = -1;
                    break;
                } else if (iArr[i] == R7N8DF4OVS) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1 || bsUTWEAMAI.HISPj7KHQ7() == 1) {
                return null;
            }
            HISPj7KHQ7 hISPj7KHQ72 = this.placeholderDrmSession;
            if (hISPj7KHQ72 == null) {
                HISPj7KHQ7 OooOO0o = OooOO0o(ImmutableList.of(), true, (C4277OooO0o) null, z);
                this.sessions.add(OooOO0o);
                this.placeholderDrmSession = OooOO0o;
            } else {
                hISPj7KHQ72.R7N8DF4OVS((C4277OooO0o) null);
            }
            return this.placeholderDrmSession;
        }
        if (this.offlineLicenseKeySetId == null) {
            arrayList = OooOOO0(drmInitData, this.uuid, false);
            if (arrayList.isEmpty()) {
                DefaultDrmSessionManager$MissingSchemeDataException defaultDrmSessionManager$MissingSchemeDataException = new DefaultDrmSessionManager$MissingSchemeDataException(this.uuid);
                C4632OooOOOo.DxDJysLV5r(TAG, "DRM error", defaultDrmSessionManager$MissingSchemeDataException);
                if (oooO0o != null) {
                    oooO0o.R7N8DF4OVS(defaultDrmSessionManager$MissingSchemeDataException);
                }
                return new C4286OooOOOO(new DrmSession$DrmSessionException(defaultDrmSessionManager$MissingSchemeDataException, 6003));
            }
        } else {
            arrayList = null;
        }
        if (this.multiSession) {
            Iterator<HISPj7KHQ7> it2 = this.sessions.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                HISPj7KHQ7 next = it2.next();
                if (C4650Oooo0o0.HISPj7KHQ7(next.HISPj7KHQ7, arrayList)) {
                    hISPj7KHQ7 = next;
                    break;
                }
            }
        } else {
            hISPj7KHQ7 = this.noMultiSessionDrmSession;
        }
        if (hISPj7KHQ7 == null) {
            hISPj7KHQ7 = OooOO0o(arrayList, false, oooO0o, z);
            if (!this.multiSession) {
                this.noMultiSessionDrmSession = hISPj7KHQ7;
            }
            this.sessions.add(hISPj7KHQ7);
        } else {
            hISPj7KHQ7.R7N8DF4OVS(oooO0o);
        }
        return hISPj7KHQ7;
    }

    public final HISPj7KHQ7 OooOO0O(List list, boolean z, C4277OooO0o oooO0o) {
        this.exoMediaDrm.getClass();
        UUID uuid2 = this.uuid;
        BsUTWEAMAI bsUTWEAMAI = this.exoMediaDrm;
        C4295OyIbF7L6XB oyIbF7L6XB = this.provisioningManagerImpl;
        C4273OooO00o oooO00o = this.referenceCountListener;
        int i = this.mode;
        byte[] bArr = this.offlineLicenseKeySetId;
        HashMap<String, String> hashMap = this.keyRequestParameters;
        C4294OooOo0o oooOo0o = this.callback;
        Looper looper = this.playbackLooper;
        looper.getClass();
        C4666OooOo0O oooOo0O = this.loadErrorHandlingPolicy;
        C4223OooO0oo oooO0oo = this.playerId;
        oooO0oo.getClass();
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(uuid2, bsUTWEAMAI, oyIbF7L6XB, oooO00o, list, i, this.playClearSamplesWithoutKeys | z, z, bArr, hashMap, oooOo0o, looper, oooOo0O, oooO0oo);
        hISPj7KHQ7.R7N8DF4OVS(oooO0o);
        if (this.sessionKeepaliveMs != C.TIME_UNSET) {
            hISPj7KHQ7.R7N8DF4OVS((C4277OooO0o) null);
        }
        return hISPj7KHQ7;
    }

    public final HISPj7KHQ7 OooOO0o(List list, boolean z, C4277OooO0o oooO0o, boolean z2) {
        HISPj7KHQ7 OooOO0O = OooOO0O(list, z, oooO0o);
        if (OooOO0(OooOO0O) && !this.keepaliveSessions.isEmpty()) {
            oOO00O it2 = ImmutableSet.copyOf(this.keepaliveSessions).iterator();
            while (it2.hasNext()) {
                ((C4275OooO0OO) it2.next()).BsUTWEAMAI((C4277OooO0o) null);
            }
            OooOO0O.BsUTWEAMAI(oooO0o);
            if (this.sessionKeepaliveMs != C.TIME_UNSET) {
                OooOO0O.BsUTWEAMAI((C4277OooO0o) null);
            }
            OooOO0O = OooOO0O(list, z, oooO0o);
        }
        if (!OooOO0(OooOO0O) || !z2 || this.preacquiredSessionReferences.isEmpty()) {
            return OooOO0O;
        }
        oOO00O it3 = ImmutableSet.copyOf(this.preacquiredSessionReferences).iterator();
        while (it3.hasNext()) {
            ((C4297SJowARcXwM) it3.next()).release();
        }
        if (!this.keepaliveSessions.isEmpty()) {
            oOO00O it4 = ImmutableSet.copyOf(this.keepaliveSessions).iterator();
            while (it4.hasNext()) {
                ((C4275OooO0OO) it4.next()).BsUTWEAMAI((C4277OooO0o) null);
            }
        }
        OooOO0O.BsUTWEAMAI(oooO0o);
        if (this.sessionKeepaliveMs != C.TIME_UNSET) {
            OooOO0O.BsUTWEAMAI((C4277OooO0o) null);
        }
        return OooOO0O(list, z, oooO0o);
    }

    public final void OooOOO() {
        if (this.exoMediaDrm != null && this.prepareCallsCount == 0 && this.sessions.isEmpty() && this.preacquiredSessionReferences.isEmpty()) {
            BsUTWEAMAI bsUTWEAMAI = this.exoMediaDrm;
            bsUTWEAMAI.getClass();
            bsUTWEAMAI.release();
            this.exoMediaDrm = null;
        }
    }

    public final void OooOOOO(byte[] bArr) {
        C3607eyd3OXAZgV.OooO0Oo(this.sessions.isEmpty());
        this.mode = 0;
        this.offlineLicenseKeySetId = bArr;
    }

    public final C4272OooO Wja3o2vx62(C4277OooO0o oooO0o, Oooo000 oooo000) {
        C3607eyd3OXAZgV.OooO0Oo(this.prepareCallsCount > 0);
        C3607eyd3OXAZgV.OooO0o0(this.playbackLooper);
        C4297SJowARcXwM sJowARcXwM = new C4297SJowARcXwM(this, oooO0o);
        Handler handler = this.playbackHandler;
        handler.getClass();
        handler.post(new C3419BsUTWEAMAI(29, sJowARcXwM, oooo000));
        return sJowARcXwM;
    }

    public final void eyd3OXAZgV(Looper looper, C4223OooO0oo oooO0oo) {
        synchronized (this) {
            try {
                Looper looper2 = this.playbackLooper;
                if (looper2 == null) {
                    this.playbackLooper = looper;
                    this.playbackHandler = new Handler(looper);
                } else {
                    C3607eyd3OXAZgV.OooO0Oo(looper2 == looper);
                    this.playbackHandler.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.playerId = oooO0oo;
    }

    public final void release() {
        int i = this.prepareCallsCount - 1;
        this.prepareCallsCount = i;
        if (i == 0) {
            if (this.sessionKeepaliveMs != C.TIME_UNSET) {
                ArrayList arrayList = new ArrayList(this.sessions);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((HISPj7KHQ7) arrayList.get(i2)).BsUTWEAMAI((C4277OooO0o) null);
                }
            }
            oOO00O it2 = ImmutableSet.copyOf(this.preacquiredSessionReferences).iterator();
            while (it2.hasNext()) {
                ((C4297SJowARcXwM) it2.next()).release();
            }
            OooOOO();
        }
    }
}
