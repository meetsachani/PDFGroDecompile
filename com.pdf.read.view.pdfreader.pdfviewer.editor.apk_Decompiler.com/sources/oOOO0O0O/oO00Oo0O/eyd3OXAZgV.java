package oOOO0O0O.oO00Oo0o;

import android.util.Log;
import com.tiktok.TikTokBusinessSdk$LogLevel;

public final class eyd3OXAZgV {
    public final TikTokBusinessSdk$LogLevel HISPj7KHQ7;
    private final String tag;

    public eyd3OXAZgV(String str, TikTokBusinessSdk$LogLevel tikTokBusinessSdk$LogLevel) {
        this.tag = str;
        this.HISPj7KHQ7 = tikTokBusinessSdk$LogLevel;
    }

    public final void HISPj7KHQ7(Throwable th, String str, Object... objArr) {
        if (this.HISPj7KHQ7.ordinal() >= TikTokBusinessSdk$LogLevel.INFO.ordinal()) {
            String str2 = this.tag;
            if (str == null) {
                str = "null";
            } else if (objArr.length != 0) {
                str = String.format(str, objArr);
            }
            Log.e(str2, str, th);
        }
    }

    public final void Wja3o2vx62(String str, Object... objArr) {
        if (this.HISPj7KHQ7.ordinal() >= TikTokBusinessSdk$LogLevel.INFO.ordinal()) {
            if (str == null) {
                str = "null";
            } else if (objArr.length != 0) {
                str = String.format(str, objArr);
            }
            if (str.length() > 1000) {
                Log.i(this.tag, str.substring(0, 1000));
                Wja3o2vx62(str.substring(1000), new Object[0]);
                return;
            }
            Log.i(this.tag, str);
        }
    }
}
