package oOOO0O0O.oO0O0O;

import io.ktor.util.date.InvalidDateStringException;
import java.util.List;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oOo0o0oO.C9924DxDJysLV5r;
import oOOO0O0O.oOo0o0oO.C9927Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

public abstract class SJowARcXwM {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    @NotNull
    private static final List<String> HTTP_DATE_FORMATS = OooOO0O.o00Ooo("***, dd MMM YYYY hh:mm:ss zzz", "****, dd-MMM-YYYY hh:mm:ss zzz", "*** MMM d hh:mm:ss YYYY", "***, dd-MMM-YYYY hh:mm:ss zzz", "***, dd-MMM-YYYY hh-mm-ss zzz", "***, dd MMM YYYY hh:mm:ss zzz", "*** dd-MMM-YYYY hh:mm:ss zzz", "*** dd MMM YYYY hh:mm:ss zzz", "*** dd-MMM-YYYY hh-mm-ss zzz", "***,dd-MMM-YYYY hh:mm:ss zzz", "*** MMM d YYYY hh:mm:ss zzz");

    public static final C9927Wja3o2vx62 HISPj7KHQ7(String str) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        String obj = OooOO0.o0000ooO(str).toString();
        for (String dxDJysLV5r : HTTP_DATE_FORMATS) {
            try {
                return new C9924DxDJysLV5r(dxDJysLV5r).Wja3o2vx62(str);
            } catch (InvalidDateStringException unused) {
            }
        }
        throw new IllegalStateException(("Failed to parse date: " + obj).toString());
    }
}
