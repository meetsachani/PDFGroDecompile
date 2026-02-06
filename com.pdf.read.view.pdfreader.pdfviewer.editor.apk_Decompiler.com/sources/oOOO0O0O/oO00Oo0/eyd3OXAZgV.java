package oOOO0O0O.oO00Oo0;

import com.tiktok.TikTokBusinessSdk$LogLevel;
import com.tiktok.appevents.HISPj7KHQ7;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class eyd3OXAZgV {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static String apiAvailableVersion = "v1.2";
    private static String apiTrackDomain = "analytics.us.tiktok.com";
    private static Wja3o2vx62 config;
    private static final AtomicBoolean globalConfigFetched = new AtomicBoolean(false);
    private static TikTokBusinessSdk$LogLevel logLevel = TikTokBusinessSdk$LogLevel.INFO;
    private static oOOO0O0O.oO00Oo0o.eyd3OXAZgV logger;
    private static AtomicBoolean networkSwitch;
    private static HISPj7KHQ7 onCrashListener;
    private static AtomicBoolean sdkDebugModeSwitch = new AtomicBoolean(false);
    private static Boolean sdkGlobalSwitch = Boolean.TRUE;
    private static AtomicBoolean sdkInitialized = new AtomicBoolean(false);
    private static AtomicBoolean sdkLDUModeSwitch = new AtomicBoolean(false);
    private static final String sessionID = UUID.randomUUID().toString();
    private static String testEventCode = "";

    public static void HISPj7KHQ7() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) Arrays.copyOfRange(stackTrace, 3, stackTrace.length);
        int i = HISPj7KHQ7.HISPj7KHQ7;
        if (stackTraceElementArr != null) {
            int length = stackTraceElementArr.length;
            int i2 = 0;
            while (i2 < length && !stackTraceElementArr[i2].getClassName().startsWith("com.tiktok")) {
                i2++;
            }
        }
    }

    public static TikTokBusinessSdk$LogLevel Wja3o2vx62() {
        return logLevel;
    }
}
