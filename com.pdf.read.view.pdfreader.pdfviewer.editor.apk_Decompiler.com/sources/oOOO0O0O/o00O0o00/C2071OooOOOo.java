package oOOO0O0O.o00O0O00;

import androidx.compose.ui.node.R7N8DF4OVS;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Comparator;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o00Oo0.C2362SJowARcXwM;
import oOOO0O0O.o00Oo0.C2364cWbN6pumKk;
import oOOO0O0O.o0OOoo0O.OooOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00O0O00.OooOOOo  reason: case insensitive filesystem */
public final /* synthetic */ class C2071OooOOOo implements Comparator {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C2071OooOOOo(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final int compare(Object obj, Object obj2) {
        switch (this.o0000OO0) {
            case 0:
                C2075OooOo0 oooOo0 = (C2075OooOo0) this.o0000OO;
                return oooOo0.BsUTWEAMAI(obj2) - oooOo0.BsUTWEAMAI(obj);
            case 1:
                C2362SJowARcXwM sJowARcXwM = (C2362SJowARcXwM) obj;
                C2362SJowARcXwM sJowARcXwM2 = (C2362SJowARcXwM) obj2;
                C1174OooO0Oo oooO0Oo = (C1174OooO0Oo) this.o0000OO;
                C8255OooO0o0.OooOOO0(oooO0Oo, "$containerLayoutCoordinates");
                C8255OooO0o0.OooOOO0(sJowARcXwM, "a");
                C8255OooO0o0.OooOOO0(sJowARcXwM2, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
                C1174OooO0Oo eyd3OXAZgV = ((C2364cWbN6pumKk) sJowARcXwM).eyd3OXAZgV();
                C1174OooO0Oo eyd3OXAZgV2 = ((C2364cWbN6pumKk) sJowARcXwM2).eyd3OXAZgV();
                long o00000oo = eyd3OXAZgV != null ? ((R7N8DF4OVS) oooO0Oo).o00000oo(eyd3OXAZgV, eyd3OXAZgV.Zero) : eyd3OXAZgV.Zero;
                long o00000oo2 = eyd3OXAZgV2 != null ? ((R7N8DF4OVS) oooO0Oo).o00000oo(eyd3OXAZgV2, eyd3OXAZgV.Zero) : eyd3OXAZgV.Zero;
                return eyd3OXAZgV.cWbN6pumKk(o00000oo) == eyd3OXAZgV.cWbN6pumKk(o00000oo2) ? oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooO0o0(Float.valueOf(eyd3OXAZgV.R7N8DF4OVS(o00000oo)), Float.valueOf(eyd3OXAZgV.R7N8DF4OVS(o00000oo2))) : oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooO0o0(Float.valueOf(eyd3OXAZgV.cWbN6pumKk(o00000oo)), Float.valueOf(eyd3OXAZgV.cWbN6pumKk(o00000oo2)));
            default:
                OooOOO oooOOO = (OooOOO) this.o0000OO;
                return oooOOO.BsUTWEAMAI(obj2) - oooOOO.BsUTWEAMAI(obj);
        }
    }
}
