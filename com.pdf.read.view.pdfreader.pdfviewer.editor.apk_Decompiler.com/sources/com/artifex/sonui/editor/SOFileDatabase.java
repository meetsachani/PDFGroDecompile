package com.artifex.sonui.editor;

import android.content.Context;
import com.artifex.solib.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class SOFileDatabase {
    private static Context a;

    /* renamed from: b  reason: collision with root package name */
    private static Object f3876b;
    private static SOFileDatabase c;
    private static String d;
    private static String e;

    public class StateAndKey {
        public String key;
        public SOFileState state;

        public StateAndKey() {
        }
    }

    private Object a() {
        return f3876b;
    }

    private String b(String str) {
        if (!a.b(d)) {
            a.c(d);
        }
        if (!a.b(d)) {
            return "";
        }
        return d + UUID.randomUUID().toString() + str;
    }

    public static SOFileDatabase getDatabase() {
        return c;
    }

    public static void init(Context context) {
        if (c == null) {
            a = context;
            c = new SOFileDatabase();
            f3876b = Utilities.getPreferencesObject(a, "fileDatabase2");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(a.c(a));
        String str = File.separator;
        d = C0810OooO0o.OooOO0O(sb, str, ".tmpint", str);
        e = a.c(a) + str + ".thumbs" + str;
        if (!a.b(d)) {
            a.c(d);
        }
        if (!a.b(e)) {
            a.c(e);
        }
    }

    public static String uniqueThumbFilePath() {
        if (!a.b(e)) {
            a.c(e);
        }
        if (!a.b(e)) {
            return "";
        }
        return e + UUID.randomUUID().toString() + ".png";
    }

    public void clearAll() {
        for (Map.Entry next : Utilities.getAllStringPreferences(a()).entrySet()) {
            SOFileState value = getValue((String) next.getKey());
            if (value != null) {
                a.e(value.getInternalPath());
                a.e(value.getThumbnail());
                a((String) next.getKey());
            }
        }
    }

    public void deleteEntry(String str) {
        a(str);
    }

    public ArrayList<StateAndKey> getStatesAndKeys() {
        ArrayList<StateAndKey> arrayList = new ArrayList<>();
        Map<String, ?> allStringPreferences = Utilities.getAllStringPreferences(a());
        if (allStringPreferences == null) {
            return arrayList;
        }
        for (Map.Entry next : allStringPreferences.entrySet()) {
            StateAndKey stateAndKey = new StateAndKey();
            stateAndKey.state = getValue((String) next.getKey());
            stateAndKey.key = (String) next.getKey();
            arrayList.add(stateAndKey);
        }
        return arrayList;
    }

    public SOFileState getValue(String str) {
        return SOFileState.fromString(Utilities.getStringPreference(a(), str, ""), this);
    }

    public void setValue(String str, SOFileState sOFileState) {
        Utilities.setStringPreference(a(), str, SOFileState.toString(sOFileState));
    }

    public SOFileState stateForPath(String str, boolean z) {
        return stateForPath(str, z, false);
    }

    private void a(String str) {
        Utilities.removePreference(a(), str);
    }

    public SOFileState stateForPath(String str, boolean z, boolean z2) {
        SOFileState value = !z2 ? getValue(str) : null;
        if (value == null || value.getUserPath().isEmpty()) {
            String b2 = b("." + a.g(str));
            if (!b2.equals("")) {
                value = new SOFileState(str, b2, this, 0);
                a.e(b2);
                if (!z) {
                    setValue(str, value);
                }
            }
        }
        return value;
    }
}
