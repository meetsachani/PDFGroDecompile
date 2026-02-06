package oOOO0O0O.o0o0OO;

import com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.ads.model.AdsCachedModel;
import com.ironsource.s;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0o0OoO0.BsUTWEAMAI;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

/* renamed from: oOOO0O0O.o0o0OO.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C6264eyd3OXAZgV implements Function0 {
    public final /* synthetic */ AdDataModel o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ String o0000OOO;

    public /* synthetic */ C6264eyd3OXAZgV(AdDataModel adDataModel, String str, int i) {
        this.o0000OO0 = i;
        this.o0000OO = adDataModel;
        this.o0000OOO = str;
    }

    public final Object invoke() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        switch (this.o0000OO0) {
            case 0:
                ArrayList arrayList = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("native");
                ArrayList<AdDataModel> arrayList2 = null;
                if (arrayList != null) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj = it2.next();
                            if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), this.o0000OOO)) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    AdsCachedModel adsCachedModel = (AdsCachedModel) obj;
                    if (adsCachedModel != null) {
                        arrayList2 = adsCachedModel.getCachedAdList();
                    }
                }
                if (arrayList2 != null) {
                    AdDataModel adDataModel = this.o0000OO;
                    if (OooOO0.o00000(arrayList2, adDataModel)) {
                        C8259OooOO0O.OyIbF7L6XB(arrayList2).remove(adDataModel);
                    }
                }
                return Unit.INSTANCE;
            case 1:
                return AppOpenAdManager.showAdIfAvailable$lambda$10(this.o0000OO, this.o0000OOO);
            case 2:
                ArrayList arrayList3 = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("banner");
                ArrayList<AdDataModel> arrayList4 = null;
                if (arrayList3 != null) {
                    Iterator it3 = arrayList3.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            obj2 = it3.next();
                            if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj2).getKeyFrom(), this.o0000OOO)) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    AdsCachedModel adsCachedModel2 = (AdsCachedModel) obj2;
                    if (adsCachedModel2 != null) {
                        arrayList4 = adsCachedModel2.getCachedAdList();
                    }
                }
                if (arrayList4 != null) {
                    AdDataModel adDataModel2 = this.o0000OO;
                    if (OooOO0.o00000(arrayList4, adDataModel2)) {
                        C8259OooOO0O.OyIbF7L6XB(arrayList4).remove(adDataModel2);
                    }
                }
                return Unit.INSTANCE;
            case 3:
                ArrayList arrayList5 = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("interstitial");
                ArrayList<AdDataModel> arrayList6 = null;
                if (arrayList5 != null) {
                    Iterator it4 = arrayList5.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            obj3 = it4.next();
                            if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj3).getKeyFrom(), this.o0000OOO)) {
                            }
                        } else {
                            obj3 = null;
                        }
                    }
                    AdsCachedModel adsCachedModel3 = (AdsCachedModel) obj3;
                    if (adsCachedModel3 != null) {
                        arrayList6 = adsCachedModel3.getCachedAdList();
                    }
                }
                if (arrayList6 != null) {
                    AdDataModel adDataModel3 = this.o0000OO;
                    if (OooOO0.o00000(arrayList6, adDataModel3)) {
                        C8259OooOO0O.OyIbF7L6XB(arrayList6).remove(adDataModel3);
                    }
                }
                return Unit.INSTANCE;
            default:
                ArrayList arrayList7 = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get(s.j);
                ArrayList<AdDataModel> arrayList8 = null;
                if (arrayList7 != null) {
                    Iterator it5 = arrayList7.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            obj4 = it5.next();
                            if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj4).getKeyFrom(), this.o0000OOO)) {
                            }
                        } else {
                            obj4 = null;
                        }
                    }
                    AdsCachedModel adsCachedModel4 = (AdsCachedModel) obj4;
                    if (adsCachedModel4 != null) {
                        arrayList8 = adsCachedModel4.getCachedAdList();
                    }
                }
                if (arrayList8 != null) {
                    AdDataModel adDataModel4 = this.o0000OO;
                    if (arrayList8.contains(adDataModel4)) {
                        arrayList8.remove(adDataModel4);
                    }
                }
                return Unit.INSTANCE;
        }
    }
}
