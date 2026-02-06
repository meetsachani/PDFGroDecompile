package oOOO0O0O.oO0oO0O;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Comparator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oO0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8222HISPj7KHQ7 implements Comparator {
    public static final C8222HISPj7KHQ7 o0000OO = new C8222HISPj7KHQ7(0);
    public static final C8222HISPj7KHQ7 o0000OOO = new C8222HISPj7KHQ7(1);
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C8222HISPj7KHQ7(int i) {
        this.o0000OO0 = i;
    }

    public final int compare(Object obj, Object obj2) {
        switch (this.o0000OO0) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                C8255OooO0o0.OooOOO0(comparable, "a");
                C8255OooO0o0.OooOOO0(comparable2, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                C8255OooO0o0.OooOOO0(comparable3, "a");
                C8255OooO0o0.OooOOO0(comparable4, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
                return comparable4.compareTo(comparable3);
        }
    }

    public final Comparator reversed() {
        switch (this.o0000OO0) {
            case 0:
                return o0000OOO;
            default:
                return o0000OO;
        }
    }
}
