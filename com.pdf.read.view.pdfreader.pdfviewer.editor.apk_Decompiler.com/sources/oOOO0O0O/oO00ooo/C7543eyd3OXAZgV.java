package oOOO0O0O.oO00ooO;

import com.zendesk.logger.Logger$Priority;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oOo000Oo.C9738HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO00ooO.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C7543eyd3OXAZgV {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String ISO_8601_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'";
    private static final List<C7541HISPj7KHQ7> USER_DEFINED_APPENDER = new ArrayList();
    /* access modifiers changed from: private */
    public static final TimeZone UTC_TIMEZONE = TimeZone.getTimeZone("UTC");
    private static boolean loggable = false;
    private static C7541HISPj7KHQ7 platformLogger;

    static {
        try {
            Class.forName("android.os.Build");
            platformLogger = new C7542Wja3o2vx62(0);
        } catch (ClassNotFoundException unused) {
            if (platformLogger == null) {
                platformLogger = new C7542Wja3o2vx62(1);
            }
        } catch (Throwable th) {
            if (platformLogger == null) {
                platformLogger = new C7542Wja3o2vx62(1);
            }
            throw th;
        }
    }

    public static void BsUTWEAMAI(String str, C9738HISPj7KHQ7 hISPj7KHQ7) {
        StringBuilder sb = new StringBuilder();
        if (hISPj7KHQ7 != null) {
            sb.append("Network Error: ");
            sb.append(hISPj7KHQ7.HISPj7KHQ7());
            sb.append(", Status Code: ");
            sb.append(hISPj7KHQ7.getStatus());
            if (C7545DxDJysLV5r.HISPj7KHQ7(hISPj7KHQ7.getReason())) {
                sb.append(", Reason: ");
                sb.append(hISPj7KHQ7.getReason());
            }
        }
        String sb2 = sb.toString();
        Logger$Priority logger$Priority = Logger$Priority.ERROR;
        if (!C7545DxDJysLV5r.HISPj7KHQ7(sb2)) {
            sb2 = "Unknown error";
        }
        cWbN6pumKk(logger$Priority, str, sb2, (Exception) null, new Object[0]);
    }

    public static void DxDJysLV5r(String str, String str2, Object... objArr) {
        cWbN6pumKk(Logger$Priority.ERROR, str, str2, (Exception) null, objArr);
    }

    public static void OyIbF7L6XB(String str, String str2, Object... objArr) {
        cWbN6pumKk(Logger$Priority.WARN, str, str2, (Exception) null, objArr);
    }

    public static boolean R7N8DF4OVS() {
        return loggable;
    }

    public static void SJowARcXwM(String str, String str2, Exception exc, Object... objArr) {
        cWbN6pumKk(Logger$Priority.WARN, str, str2, exc, objArr);
    }

    public static void Wja3o2vx62(String str, String str2, Object... objArr) {
        cWbN6pumKk(Logger$Priority.DEBUG, str, str2, (Exception) null, objArr);
    }

    public static void cWbN6pumKk(Logger$Priority logger$Priority, String str, String str2, Exception exc, Object... objArr) {
        if (objArr.length > 0) {
            str2 = String.format(Locale.US, str2, objArr);
        }
        if (loggable) {
            platformLogger.HISPj7KHQ7(logger$Priority, str, str2, exc);
            for (C7541HISPj7KHQ7 HISPj7KHQ72 : USER_DEFINED_APPENDER) {
                HISPj7KHQ72.HISPj7KHQ7(logger$Priority, str, str2, exc);
            }
        }
    }

    public static void eyd3OXAZgV(String str, String str2, Exception exc, Object... objArr) {
        cWbN6pumKk(Logger$Priority.ERROR, str, str2, exc, objArr);
    }
}
