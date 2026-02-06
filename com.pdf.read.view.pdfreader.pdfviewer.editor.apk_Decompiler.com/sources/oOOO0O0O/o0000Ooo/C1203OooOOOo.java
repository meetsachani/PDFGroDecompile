package oOOO0O0O.o0000OOo;

import androidx.compose.ui.node.BsUTWEAMAI;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Comparator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000OOo.OooOOOo  reason: case insensitive filesystem */
public final class C1203OooOOOo implements Comparator {
    public static final C1203OooOOOo o0000OO = new C1203OooOOOo(0);
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C1203OooOOOo(int i) {
        this.o0000OO0 = i;
    }

    public final int compare(Object obj, Object obj2) {
        switch (this.o0000OO0) {
            case 0:
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
                BsUTWEAMAI bsUTWEAMAI2 = (BsUTWEAMAI) obj2;
                C8255OooO0o0.OooOOO0(bsUTWEAMAI, "a");
                C8255OooO0o0.OooOOO0(bsUTWEAMAI2, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
                int OooOOo = C8255OooO0o0.OooOOo(bsUTWEAMAI2.OooOo0O(), bsUTWEAMAI.OooOo0O());
                return OooOOo != 0 ? OooOOo : C8255OooO0o0.OooOOo(bsUTWEAMAI.hashCode(), bsUTWEAMAI2.hashCode());
            default:
                BsUTWEAMAI bsUTWEAMAI3 = (BsUTWEAMAI) obj;
                BsUTWEAMAI bsUTWEAMAI4 = (BsUTWEAMAI) obj2;
                C8255OooO0o0.OooOOO0(bsUTWEAMAI3, "l1");
                C8255OooO0o0.OooOOO0(bsUTWEAMAI4, "l2");
                int OooOOo2 = C8255OooO0o0.OooOOo(bsUTWEAMAI3.OooOo0O(), bsUTWEAMAI4.OooOo0O());
                return OooOOo2 != 0 ? OooOOo2 : C8255OooO0o0.OooOOo(bsUTWEAMAI3.hashCode(), bsUTWEAMAI4.hashCode());
        }
    }
}
