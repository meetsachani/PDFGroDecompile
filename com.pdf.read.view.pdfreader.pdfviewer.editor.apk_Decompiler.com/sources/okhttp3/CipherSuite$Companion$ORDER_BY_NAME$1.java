package okhttp3;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Comparator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class CipherSuite$Companion$ORDER_BY_NAME$1 implements Comparator<String> {
    public int compare(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "a");
        C8255OooO0o0.OooOOO0(str2, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
        int min = Math.min(str.length(), str2.length());
        int i = 4;
        while (i < min) {
            char charAt = str.charAt(i);
            char charAt2 = str2.charAt(i);
            if (charAt == charAt2) {
                i++;
            } else if (C8255OooO0o0.OooOOo(charAt, charAt2) < 0) {
                return -1;
            } else {
                return 1;
            }
        }
        int length = str.length();
        int length2 = str2.length();
        if (length == length2) {
            return 0;
        }
        if (length < length2) {
            return -1;
        }
        return 1;
    }
}
