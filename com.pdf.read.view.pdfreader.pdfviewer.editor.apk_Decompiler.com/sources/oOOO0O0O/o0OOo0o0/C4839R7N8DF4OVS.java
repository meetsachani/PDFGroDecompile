package oOOO0O0O.o0oOo0o0;

import com.facebook.internal.instrument.InstrumentData;
import com.facebook.internal.instrument.errorreport.ErrorReportData;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.uuid.Uuid;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0Ooo.C5193Oooo00o;
import oOOO0O0O.o0oOoo00.C4844BsUTWEAMAI;
import oOOO0O0O.o0oOoo00.C4849OooO0o0;
import oOOO0O0O.o0oOoo00.OooO0O0;
import oOOO0O0O.o0oOoo00.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oOo0o0.R7N8DF4OVS  reason: case insensitive filesystem */
public final /* synthetic */ class C4839R7N8DF4OVS implements Comparator {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4839R7N8DF4OVS(int i) {
        this.o0000OO0 = i;
    }

    public final int compare(Object obj, Object obj2) {
        switch (this.o0000OO0) {
            case 0:
                return Integer.compare(((C4842cWbN6pumKk) obj).startTag.Wja3o2vx62, ((C4842cWbN6pumKk) obj2).startTag.Wja3o2vx62);
            case 1:
                return Long.compare(((C4832BsUTWEAMAI) obj).Wja3o2vx62, ((C4832BsUTWEAMAI) obj2).Wja3o2vx62);
            case 2:
                return ((Oooo000) obj2).o0000o0 - ((Oooo000) obj).o0000o0;
            case 3:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 4:
                Integer num3 = (Integer) obj;
                Integer num4 = (Integer) obj2;
                int i = OooO0o.Wja3o2vx62;
                return 0;
            case 5:
                List list = (List) obj;
                List list2 = (List) obj2;
                return C5193Oooo00o.OooO00o().R7N8DF4OVS((C4849OooO0o0) Collections.max(list, new C4839R7N8DF4OVS(8)), (C4849OooO0o0) Collections.max(list2, new C4839R7N8DF4OVS(8)), new C4839R7N8DF4OVS(8)).DxDJysLV5r(list.size(), list2.size()).R7N8DF4OVS((C4849OooO0o0) Collections.max(list, new C4839R7N8DF4OVS(9)), (C4849OooO0o0) Collections.max(list2, new C4839R7N8DF4OVS(9)), new C4839R7N8DF4OVS(9)).OyIbF7L6XB();
            case 6:
                return ((C4844BsUTWEAMAI) Collections.max((List) obj)).compareTo((C4844BsUTWEAMAI) Collections.max((List) obj2));
            case 7:
                return ((OooO0O0) ((List) obj).get(0)).compareTo((OooO0O0) ((List) obj2).get(0));
            case 8:
                return C4849OooO0o0.DxDJysLV5r((C4849OooO0o0) obj, (C4849OooO0o0) obj2);
            case 9:
                return C4849OooO0o0.eyd3OXAZgV((C4849OooO0o0) obj, (C4849OooO0o0) obj2);
            case 10:
                return Uuid.LEXICAL_ORDER$lambda$0((Uuid) obj, (Uuid) obj2);
            case 11:
                InstrumentData instrumentData = (InstrumentData) obj2;
                C8255OooO0o0.OooOO0o(instrumentData, "o2");
                return ((InstrumentData) obj).compareTo(instrumentData);
            default:
                ErrorReportData errorReportData = (ErrorReportData) obj2;
                C8255OooO0o0.OooOO0o(errorReportData, "o2");
                return ((ErrorReportData) obj).compareTo(errorReportData);
        }
    }
}
