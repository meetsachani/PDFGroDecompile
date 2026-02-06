package oOOO0O0O.o00o00o;

import android.content.pm.PackageInfo;
import android.os.Build;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import oOOO0O0O.o00o00o0.C2756OooO0OO;

/* renamed from: oOOO0O0O.o00o00o.OooOO0o  reason: case insensitive filesystem */
public final class C2737OooOO0o extends C2750eyd3OXAZgV {
    private final Pattern mVersionPattern = Pattern.compile("\\A\\d+");

    public C2737OooOO0o() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
    }

    public final boolean Wja3o2vx62() {
        return Build.VERSION.SDK_INT >= 33;
    }

    public final boolean eyd3OXAZgV() {
        boolean eyd3OXAZgV = super.eyd3OXAZgV();
        if (!eyd3OXAZgV || Build.VERSION.SDK_INT >= 29) {
            return eyd3OXAZgV;
        }
        int i = C2756OooO0OO.HISPj7KHQ7;
        PackageInfo HISPj7KHQ7 = C2747SJowARcXwM.HISPj7KHQ7();
        if (HISPj7KHQ7 == null) {
            return false;
        }
        Matcher matcher = this.mVersionPattern.matcher(HISPj7KHQ7.versionName);
        return matcher.find() && Integer.parseInt(HISPj7KHQ7.versionName.substring(matcher.start(), matcher.end())) >= 105;
    }
}
