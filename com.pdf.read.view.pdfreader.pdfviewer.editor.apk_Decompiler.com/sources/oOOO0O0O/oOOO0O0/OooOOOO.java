package oOOO0O0O.Oooo0o0;

import android.content.res.Configuration;
import android.os.LocaleList;
import oOOO0O0O.o000OoOO.C1456BsUTWEAMAI;

public abstract class OooOOOO {
    public static void DxDJysLV5r(Configuration configuration, C1456BsUTWEAMAI bsUTWEAMAI) {
        configuration.setLocales(LocaleList.forLanguageTags(bsUTWEAMAI.R7N8DF4OVS()));
    }

    public static void HISPj7KHQ7(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (!locales.equals(locales2)) {
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    public static C1456BsUTWEAMAI Wja3o2vx62(Configuration configuration) {
        return C1456BsUTWEAMAI.HISPj7KHQ7(configuration.getLocales().toLanguageTags());
    }

    public static void eyd3OXAZgV(C1456BsUTWEAMAI bsUTWEAMAI) {
        LocaleList.setDefault(LocaleList.forLanguageTags(bsUTWEAMAI.R7N8DF4OVS()));
    }
}
