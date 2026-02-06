package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import androidx.compose.ui.node.BsUTWEAMAI;
import androidx.media3.common.Wja3o2vx62;
import com.applovin.impl.p7;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.internal.instrument.anrreport.ANRHandler;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.persistence.CrashlyticsReportPersistence;
import com.google.firebase.inappmessaging.internal.InAppMessageStreamManager;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6943OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6952OooOo0o;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import oOOO0O0O.o00O0OOo.C2132OooO0o0;
import oOOO0O0O.o00O0OOo.C2134OooO0oo;
import oOOO0O0O.o00O0OOo.C2140SJowARcXwM;
import oOOO0O0O.o00O0OOo.C2142cWbN6pumKk;
import oOOO0O0O.o00O0Oo0.C2159OooOO0o;
import oOOO0O0O.o00OO0oO.C2277DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3027OooOooO;
import oOOO0O0O.o0Oo0O0O.C4572DxDJysLV5r;
import oOOO0O0O.o0Oo0OOo.C4619OyIbF7L6XB;
import oOOO0O0O.o0Oo0Oo0.C4674OooOooo;
import oOOO0O0O.o0Ooo.C5193Oooo00o;
import oOOO0O0O.o0o00oO.C5556R7N8DF4OVS;
import oOOO0O0O.o0o0Oo.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0Oo  reason: case insensitive filesystem */
public final /* synthetic */ class C6937OooO0Oo implements Comparator {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6937OooO0Oo(int i) {
        this.o0000OO0 = i;
    }

    public final int compare(Object obj, Object obj2) {
        switch (this.o0000OO0) {
            case 0:
                C6952OooOo0o oooOo0o = (C6952OooOo0o) obj;
                C6952OooOo0o oooOo0o2 = (C6952OooOo0o) obj2;
                C8255OooO0o0.OooOO0o(oooOo0o2, "vr2");
                int HISPj7KHQ7 = C6938OooO0o0.HISPj7KHQ7(oooOo0o2);
                C8255OooO0o0.OooOO0o(oooOo0o, "vr1");
                return C8255OooO0o0.OooOOo(HISPj7KHQ7, C6938OooO0o0.HISPj7KHQ7(oooOo0o));
            case 1:
                C6952OooOo0o oooOo0o3 = ((C6943OooO0oO) obj).SJowARcXwM;
                C6952OooOo0o oooOo0o4 = ((C6943OooO0oO) obj2).SJowARcXwM;
                C8255OooO0o0.OooOO0o(oooOo0o4, "vr2");
                int HISPj7KHQ72 = C6938OooO0o0.HISPj7KHQ7(oooOo0o4);
                C8255OooO0o0.OooOO0o(oooOo0o3, "vr1");
                return C8255OooO0o0.OooOOo(HISPj7KHQ72, C6938OooO0o0.HISPj7KHQ7(oooOo0o3));
            case 2:
                return BsUTWEAMAI.R7N8DF4OVS((BsUTWEAMAI) obj, (BsUTWEAMAI) obj2);
            case 3:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                return (((Number) pair.getSecond()).intValue() - ((Number) pair.getFirst()).intValue()) - (((Number) pair2.getSecond()).intValue() - ((Number) pair2.getFirst()).intValue());
            case 4:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b2 = bArr[i];
                    byte b3 = bArr2[i];
                    if (b2 != b3) {
                        return b2 - b3;
                    }
                }
                return 0;
            case 5:
                return ((Wja3o2vx62) obj2).OyIbF7L6XB - ((Wja3o2vx62) obj).OyIbF7L6XB;
            case 6:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 7:
                return ((C2140SJowARcXwM) ((List) obj).get(0)).compareTo((C2140SJowARcXwM) ((List) obj2).get(0));
            case 8:
                return ((C2142cWbN6pumKk) Collections.max((List) obj)).compareTo((C2142cWbN6pumKk) Collections.max((List) obj2));
            case 9:
                List list = (List) obj;
                List list2 = (List) obj2;
                return C5193Oooo00o.OooO00o().R7N8DF4OVS((C2134OooO0oo) Collections.max(list, new C6937OooO0Oo(11)), (C2134OooO0oo) Collections.max(list2, new C6937OooO0Oo(11)), new C6937OooO0Oo(11)).DxDJysLV5r(list.size(), list2.size()).R7N8DF4OVS((C2134OooO0oo) Collections.max(list, new C6937OooO0Oo(12)), (C2134OooO0oo) Collections.max(list2, new C6937OooO0Oo(12)), new C6937OooO0Oo(12)).OyIbF7L6XB();
            case 10:
                return ((C2132OooO0o0) ((List) obj).get(0)).compareTo((C2132OooO0o0) ((List) obj2).get(0));
            case 11:
                return C2134OooO0oo.DxDJysLV5r((C2134OooO0oo) obj, (C2134OooO0oo) obj2);
            case 12:
                return C2134OooO0oo.eyd3OXAZgV((C2134OooO0oo) obj, (C2134OooO0oo) obj2);
            case 13:
                return ((C2159OooOO0o) obj).HISPj7KHQ7 - ((C2159OooOO0o) obj2).HISPj7KHQ7;
            case 14:
                return Float.compare(((C2159OooOO0o) obj).eyd3OXAZgV, ((C2159OooOO0o) obj2).eyd3OXAZgV);
            case 15:
                return Integer.compare(((C2277DxDJysLV5r) obj2).Wja3o2vx62, ((C2277DxDJysLV5r) obj).Wja3o2vx62);
            case 16:
                return C8255OooO0o0.OooOOo(((C3027OooOooO) obj).Wja3o2vx62(), ((C3027OooOooO) obj2).Wja3o2vx62());
            case 17:
                return Long.compare(((p7) obj).b(), ((p7) obj2).b());
            case 18:
                InstrumentData instrumentData = (InstrumentData) obj;
                InstrumentData instrumentData2 = (InstrumentData) obj2;
                ANRHandler aNRHandler = ANRHandler.INSTANCE;
                Class<ANRHandler> cls = ANRHandler.class;
                if (CrashShieldHandler.isObjectCrashing(cls)) {
                    return 0;
                }
                try {
                    C8255OooO0o0.OooOO0o(instrumentData2, "o2");
                    return instrumentData.compareTo(instrumentData2);
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, cls);
                    return 0;
                }
            case 19:
                return Integer.compare(((C4572DxDJysLV5r) obj2).Wja3o2vx62, ((C4572DxDJysLV5r) obj).Wja3o2vx62);
            case 20:
                C4619OyIbF7L6XB oyIbF7L6XB = (C4619OyIbF7L6XB) obj;
                C4619OyIbF7L6XB oyIbF7L6XB2 = (C4619OyIbF7L6XB) obj2;
                int compare = Integer.compare(oyIbF7L6XB2.Wja3o2vx62, oyIbF7L6XB.Wja3o2vx62);
                if (compare != 0) {
                    return compare;
                }
                int compareTo = oyIbF7L6XB.eyd3OXAZgV.compareTo(oyIbF7L6XB2.eyd3OXAZgV);
                return compareTo != 0 ? compareTo : oyIbF7L6XB.DxDJysLV5r.compareTo(oyIbF7L6XB2.DxDJysLV5r);
            case 21:
                C4619OyIbF7L6XB oyIbF7L6XB3 = (C4619OyIbF7L6XB) obj;
                C4619OyIbF7L6XB oyIbF7L6XB4 = (C4619OyIbF7L6XB) obj2;
                int compare2 = Integer.compare(oyIbF7L6XB4.HISPj7KHQ7, oyIbF7L6XB3.HISPj7KHQ7);
                if (compare2 != 0) {
                    return compare2;
                }
                int compareTo2 = oyIbF7L6XB4.eyd3OXAZgV.compareTo(oyIbF7L6XB3.eyd3OXAZgV);
                return compareTo2 != 0 ? compareTo2 : oyIbF7L6XB4.DxDJysLV5r.compareTo(oyIbF7L6XB3.DxDJysLV5r);
            case 22:
                return ((C4674OooOooo) obj).HISPj7KHQ7 - ((C4674OooOooo) obj2).HISPj7KHQ7;
            case 23:
                return Float.compare(((C4674OooOooo) obj).eyd3OXAZgV, ((C4674OooOooo) obj2).eyd3OXAZgV);
            case 24:
                return ((CrashlyticsReport.CustomAttribute) obj).getKey().compareTo(((CrashlyticsReport.CustomAttribute) obj2).getKey());
            case 25:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 26:
                return CrashlyticsReportPersistence.oldestEventFileFirst((File) obj, (File) obj2);
            case 27:
                return InAppMessageStreamManager.compareByPriority((C5556R7N8DF4OVS) obj, (C5556R7N8DF4OVS) obj2);
            case 28:
                return Integer.compare(((oOOO0O0O.o0o0Oo.BsUTWEAMAI) obj).startTag.Wja3o2vx62, ((oOOO0O0O.o0o0Oo.BsUTWEAMAI) obj2).startTag.Wja3o2vx62);
            default:
                return Long.compare(((DxDJysLV5r) obj).Wja3o2vx62, ((DxDJysLV5r) obj2).Wja3o2vx62);
        }
    }
}
