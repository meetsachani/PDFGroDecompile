package oOOO0O0O.o000oOoO;

import android.os.LocaleList;

/* renamed from: oOOO0O0O.o000oOoO.OooO0Oo  reason: case insensitive filesystem */
public abstract class C1655OooO0Oo {
    public static String HISPj7KHQ7() {
        LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
        if (adjustedDefault.size() > 0) {
            return adjustedDefault.get(0).toLanguageTag();
        }
        return null;
    }
}
