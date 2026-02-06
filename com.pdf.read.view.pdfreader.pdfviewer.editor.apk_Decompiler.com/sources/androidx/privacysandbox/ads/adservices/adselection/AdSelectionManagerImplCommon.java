package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.AdSelectionManager;
import android.os.Build;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.o00OOooo.C2344DxDJysLV5r;
import oOOO0O0O.o00OOooo.C2345HISPj7KHQ7;
import oOOO0O0O.o00OOooo.C2346Wja3o2vx62;
import oOOO0O0O.o00OOooo.OooO00o;
import oOOO0O0O.o00OOooo.OooO0O0;
import oOOO0O0O.o00OOooo.OooO0OO;
import oOOO0O0O.o00OOooo.OyIbF7L6XB;
import oOOO0O0O.o00OOooo.R7N8DF4OVS;
import oOOO0O0O.o00OOooo.SJowARcXwM;
import oOOO0O0O.o00OOooo.cWbN6pumKk;
import oOOO0O0O.o00Oo00o.C2366HISPj7KHQ7;
import oOOO0O0O.o00Oo00o.C2367Wja3o2vx62;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class AdSelectionManagerImplCommon extends C2344DxDJysLV5r {
    private final AdSelectionManager mAdSelectionManager;

    public AdSelectionManagerImplCommon(AdSelectionManager adSelectionManager) {
        this.mAdSelectionManager = adSelectionManager;
    }

    public static Object DxDJysLV5r(AdSelectionManagerImplCommon adSelectionManagerImplCommon, OyIbF7L6XB oyIbF7L6XB, C9872eyd3OXAZgV<? super R7N8DF4OVS> eyd3oxazgv) {
        int i = 0;
        if ((Build.VERSION.SDK_INT >= 33 ? C2367Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7() : 0) < 10) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 31 || i2 == 32) {
                i = C2366HISPj7KHQ7.HISPj7KHQ7.HISPj7KHQ7();
            }
            if (i < 10) {
                throw new UnsupportedOperationException("API is not available. Min version is API 31 ext 10");
            }
        }
        return C2344DxDJysLV5r.HISPj7KHQ7.Wja3o2vx62(adSelectionManagerImplCommon.mAdSelectionManager, oyIbF7L6XB, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object OooO0O0(androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon r4, oOOO0O0O.o00OOooo.C2345HISPj7KHQ7 r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV<? super oOOO0O0O.o00OOooo.R7N8DF4OVS> r6) {
        /*
            boolean r0 = r6 instanceof androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$selectAds$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$selectAds$1 r0 = (androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$selectAds$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$selectAds$1 r0 = new androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$selectAds$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x002f
            if (r2 != r3) goto L_0x0027
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x005d
        L_0x0027:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x002f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            android.adservices.adselection.AdSelectionConfig r5 = r5.HISPj7KHQ7()
            r0.label = r3
            r4.getClass()
            oOOO0O0O.oO0oOoO0.OooO0O0 r6 = new oOOO0O0O.oO0oOoO0.OooO0O0
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r0 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r0)
            r6.<init>(r3, r0)
            r6.OooOO0()
            android.adservices.adselection.AdSelectionManager r4 = r4.mAdSelectionManager
            oOOO0O0O.OoooO0O.HISPj7KHQ7 r0 = new oOOO0O0O.OoooO0O.HISPj7KHQ7
            r2 = 2
            r0.<init>(r2)
            android.os.OutcomeReceiver r2 = androidx.core.os.HISPj7KHQ7.HISPj7KHQ7(r6)
            r4.selectAds(r5, r0, r2)
            java.lang.Object r6 = r6.OooO()
            if (r6 != r1) goto L_0x005d
            return r1
        L_0x005d:
            android.adservices.adselection.AdSelectionOutcome r4 = oOOO0O0O.o.Wja3o2vx62.OooO0OO(r6)
            oOOO0O0O.o00OOooo.R7N8DF4OVS r5 = new oOOO0O0O.o00OOooo.R7N8DF4OVS
            r5.<init>(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon.OooO0O0(androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon, oOOO0O0O.o00OOooo.HISPj7KHQ7, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static Object OooO0OO(AdSelectionManagerImplCommon adSelectionManagerImplCommon, C2346Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super R7N8DF4OVS> eyd3oxazgv) {
        int i = 0;
        if ((Build.VERSION.SDK_INT >= 33 ? C2367Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7() : 0) < 10) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 31 || i2 == 32) {
                i = C2366HISPj7KHQ7.HISPj7KHQ7.HISPj7KHQ7();
            }
            if (i < 10) {
                throw new UnsupportedOperationException("API is not available. Min version is API 31 ext 10");
            }
        }
        return C2344DxDJysLV5r.HISPj7KHQ7.eyd3OXAZgV(adSelectionManagerImplCommon.mAdSelectionManager, wja3o2vx62, eyd3oxazgv);
    }

    public static Object OooO0o0(AdSelectionManagerImplCommon adSelectionManagerImplCommon, OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        int i = 0;
        if ((Build.VERSION.SDK_INT >= 33 ? C2367Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7() : 0) < 8) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 31 || i2 == 32) {
                i = C2366HISPj7KHQ7.HISPj7KHQ7.HISPj7KHQ7();
            }
            if (i < 9) {
                throw new UnsupportedOperationException("API is unsupported. Min version is API 33 ext 8 or API 31/32 ext 9");
            }
        }
        Object Wja3o2vx62 = C2344DxDJysLV5r.Wja3o2vx62.Wja3o2vx62(adSelectionManagerImplCommon.mAdSelectionManager, oooO0OO, eyd3oxazgv);
        return Wja3o2vx62 == CoroutineSingletons.COROUTINE_SUSPENDED ? Wja3o2vx62 : Unit.INSTANCE;
    }

    public static Object R7N8DF4OVS(AdSelectionManagerImplCommon adSelectionManagerImplCommon, OooO00o oooO00o, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        int i = 0;
        if ((Build.VERSION.SDK_INT >= 33 ? C2367Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7() : 0) < 8) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 31 || i2 == 32) {
                i = C2366HISPj7KHQ7.HISPj7KHQ7.HISPj7KHQ7();
            }
            if (i < 9) {
                throw new UnsupportedOperationException("API is unsupported. Min version is API 33 ext 8 or API 31/32 ext 9");
            }
        }
        Object HISPj7KHQ7 = C2344DxDJysLV5r.Wja3o2vx62.HISPj7KHQ7(adSelectionManagerImplCommon.mAdSelectionManager, oooO00o, eyd3oxazgv);
        return HISPj7KHQ7 == CoroutineSingletons.COROUTINE_SUSPENDED ? HISPj7KHQ7 : Unit.INSTANCE;
    }

    public static Object SJowARcXwM(AdSelectionManagerImplCommon adSelectionManagerImplCommon, OooO0O0 oooO0O0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv)).OooOO0();
        AdSelectionManager adSelectionManager = adSelectionManagerImplCommon.mAdSelectionManager;
        throw null;
    }

    public static Object Wja3o2vx62(AdSelectionManagerImplCommon adSelectionManagerImplCommon, SJowARcXwM sJowARcXwM, C9872eyd3OXAZgV<? super cWbN6pumKk> eyd3oxazgv) {
        int i = 0;
        if ((Build.VERSION.SDK_INT >= 33 ? C2367Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7() : 0) < 10) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 31 || i2 == 32) {
                i = C2366HISPj7KHQ7.HISPj7KHQ7.HISPj7KHQ7();
            }
            if (i < 10) {
                throw new UnsupportedOperationException("API is not available. Min version is API 31 ext 10");
            }
        }
        return C2344DxDJysLV5r.HISPj7KHQ7.HISPj7KHQ7(adSelectionManagerImplCommon.mAdSelectionManager, sJowARcXwM, eyd3oxazgv);
    }

    public Object BsUTWEAMAI(OooO00o oooO00o, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return R7N8DF4OVS(this, oooO00o, eyd3oxazgv);
    }

    public Object HISPj7KHQ7(SJowARcXwM sJowARcXwM, C9872eyd3OXAZgV<? super cWbN6pumKk> eyd3oxazgv) {
        return Wja3o2vx62(this, sJowARcXwM, eyd3oxazgv);
    }

    public Object OooO00o(C2346Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super R7N8DF4OVS> eyd3oxazgv) {
        return OooO0OO(this, wja3o2vx62, eyd3oxazgv);
    }

    public Object OooO0Oo(OooO0OO oooO0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return OooO0o0(this, oooO0OO, eyd3oxazgv);
    }

    public Object OyIbF7L6XB(C2345HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super R7N8DF4OVS> eyd3oxazgv) {
        return OooO0O0(this, hISPj7KHQ7, eyd3oxazgv);
    }

    public Object cWbN6pumKk(OooO0O0 oooO0O0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return SJowARcXwM(this, oooO0O0, eyd3oxazgv);
    }

    public Object eyd3OXAZgV(OyIbF7L6XB oyIbF7L6XB, C9872eyd3OXAZgV<? super R7N8DF4OVS> eyd3oxazgv) {
        return DxDJysLV5r(this, oyIbF7L6XB, eyd3oxazgv);
    }
}
