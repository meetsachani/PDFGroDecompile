package oOOO0O0O.oOOOOoo;

import android.content.Context;
import java.io.File;
import java.util.Locale;
import oOOO0O0O.o000ooo0.OooOOO0;

/* renamed from: oOOO0O0O.oOOOOoo.o000OoOo  reason: case insensitive filesystem */
public abstract class C9420o000OoOo {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String STORAGE_BELVEDERE_CACHE;

    static {
        StringBuilder sb = new StringBuilder("belvedere-data-v2");
        String str = File.separator;
        STORAGE_BELVEDERE_CACHE = OooOOO0.OooO0Oo(sb, str, "user", str, "zendesk");
    }

    public static File HISPj7KHQ7(Context context) {
        return new File(context.getCacheDir(), STORAGE_BELVEDERE_CACHE);
    }

    public static String Wja3o2vx62(String str) {
        Locale locale = Locale.US;
        return "zendesk_".concat(str);
    }
}
