package androidx.privacysandbox.ads.adservices.adid;

import android.adservices.adid.AdIdManager;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o00OOooO.C2342HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class AdIdManagerImplCommon extends eyd3OXAZgV {
    private final AdIdManager mAdIdManager;

    public AdIdManagerImplCommon(AdIdManager adIdManager) {
        this.mAdIdManager = adIdManager;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object OooOoOO(androidx.privacysandbox.ads.adservices.adid.AdIdManagerImplCommon r4, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV<? super oOOO0O0O.o00OOooO.C2342HISPj7KHQ7> r5) {
        /*
            boolean r0 = r5 instanceof androidx.privacysandbox.ads.adservices.adid.AdIdManagerImplCommon$getAdId$1
            if (r0 == 0) goto L_0x0013
            r0 = r5
            androidx.privacysandbox.ads.adservices.adid.AdIdManagerImplCommon$getAdId$1 r0 = (androidx.privacysandbox.ads.adservices.adid.AdIdManagerImplCommon$getAdId$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.privacysandbox.ads.adservices.adid.AdIdManagerImplCommon$getAdId$1 r0 = new androidx.privacysandbox.ads.adservices.adid.AdIdManagerImplCommon$getAdId$1
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r4 = r0.L$0
            androidx.privacysandbox.ads.adservices.adid.AdIdManagerImplCommon r4 = (androidx.privacysandbox.ads.adservices.adid.AdIdManagerImplCommon) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            goto L_0x005f
        L_0x002b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            r0.L$0 = r4
            r0.label = r3
            r4.getClass()
            oOOO0O0O.oO0oOoO0.OooO0O0 r5 = new oOOO0O0O.oO0oOoO0.OooO0O0
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r0 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r0)
            r5.<init>(r3, r0)
            r5.OooOO0()
            android.adservices.adid.AdIdManager r0 = r4.mAdIdManager
            oOOO0O0O.OoooO0O.HISPj7KHQ7 r2 = new oOOO0O0O.OoooO0O.HISPj7KHQ7
            r3 = 2
            r2.<init>(r3)
            android.os.OutcomeReceiver r3 = androidx.core.os.HISPj7KHQ7.HISPj7KHQ7(r5)
            r0.getAdId(r2, r3)
            java.lang.Object r5 = r5.OooO()
            if (r5 != r1) goto L_0x005f
            return r1
        L_0x005f:
            android.adservices.adid.AdId r5 = oOOO0O0O.o.Wja3o2vx62.Wja3o2vx62(r5)
            r4.getClass()
            oOOO0O0O.o00OOooO.HISPj7KHQ7 r4 = new oOOO0O0O.o00OOooO.HISPj7KHQ7
            java.lang.String r0 = r5.getAdId()
            java.lang.String r1 = "response.adId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            boolean r5 = r5.isLimitAdTrackingEnabled()
            r4.<init>(r0, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.privacysandbox.ads.adservices.adid.AdIdManagerImplCommon.OooOoOO(androidx.privacysandbox.ads.adservices.adid.AdIdManagerImplCommon, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public Object OooOoO(C9872eyd3OXAZgV<? super C2342HISPj7KHQ7> eyd3oxazgv) {
        return OooOoOO(this, eyd3oxazgv);
    }
}
