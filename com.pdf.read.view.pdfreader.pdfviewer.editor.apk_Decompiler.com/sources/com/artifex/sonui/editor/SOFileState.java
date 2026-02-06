package com.artifex.sonui.editor;

import android.content.Context;
import android.util.Base64;
import com.artifex.solib.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class SOFileState {
    public static boolean mDontAutoOpen;
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private String f3877b;
    private String c;
    private final String d;
    private boolean e;
    private long f;
    private String g;
    private final SOFileDatabase h;
    private int i;

    public SOFileState(SOFileState sOFileState) {
        this.i = 0;
        this.a = sOFileState.a;
        this.d = sOFileState.d;
        this.f = sOFileState.f;
        this.e = sOFileState.e;
        this.h = sOFileState.h;
        this.g = sOFileState.g;
        this.f3877b = sOFileState.f3877b;
        this.c = sOFileState.getForeignData();
        this.i = sOFileState.i;
    }

    private static String a(String str) {
        if (str == null) {
            return "--null--";
        }
        if (str.isEmpty()) {
            return "--empty--";
        }
        try {
            return Base64.encodeToString(str.getBytes(C.UTF8_NAME), 0);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    private static String b(String str) {
        if (str.equals("--null--")) {
            return null;
        }
        if (str.equals("--empty--")) {
            return "";
        }
        try {
            return new String(Base64.decode(str, 0), C.UTF8_NAME);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    public static void clearAutoOpen(Context context) {
        Utilities.setStringPreference(Utilities.getPreferencesObject(context, Utilities.generalStore), "autoOpen", "");
    }

    public static SOFileState fromString(String str, SOFileDatabase sOFileDatabase) {
        String str2 = str;
        if (str2 == null || str.isEmpty()) {
            return null;
        }
        String[] split = str2.split("\\|");
        if (split.length < 6) {
            return null;
        }
        int i2 = 0;
        String str3 = "";
        String b2 = split.length >= 1 ? b(split[0]) : str3;
        String b3 = split.length >= 2 ? b(split[1]) : str3;
        long parseLong = split.length >= 3 ? Long.parseLong(split[2], 10) : 0;
        boolean equals = split.length >= 4 ? split[3].equals("TRUE") : false;
        String b4 = split.length >= 5 ? b(split[4]) : str3;
        String b5 = split.length >= 6 ? b(split[5]) : str3;
        if (split.length >= 7) {
            str3 = b(split[6]);
        }
        if (split.length >= 8) {
            i2 = Integer.parseInt(split[7], 10);
        }
        SOFileState sOFileState = new SOFileState(b2, b3, b5, parseLong, equals, b4, sOFileDatabase, i2);
        sOFileState.setForeignData(str3);
        return sOFileState;
    }

    public static SOFileState getAutoOpen(Context context) {
        String stringPreference = Utilities.getStringPreference(Utilities.getPreferencesObject(context, Utilities.generalStore), "autoOpen", "");
        if (stringPreference == null || stringPreference.isEmpty()) {
            return null;
        }
        return fromString(stringPreference, SOFileDatabase.getDatabase());
    }

    public static void setAutoOpen(Context context, SOFileState sOFileState) {
        if (!mDontAutoOpen) {
            Utilities.setStringPreference(Utilities.getPreferencesObject(context, Utilities.generalStore), "autoOpen", toString(sOFileState));
        }
    }

    public static String toString(SOFileState sOFileState) {
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OooO0oO(new StringBuilder(""), a(sOFileState.a), "|")), a(sOFileState.d), "|"));
        OooOO0O.append(String.valueOf(sOFileState.f));
        OooOO0O.append("|");
        StringBuilder OooOO0O2 = C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0O(OooOO0O.toString()), sOFileState.e ? "TRUE" : "FALSE", "|")), a(sOFileState.g), "|")), a(sOFileState.f3877b), "|")), a(sOFileState.c), "|"));
        OooOO0O2.append(String.valueOf(sOFileState.i));
        OooOO0O2.append("|");
        return OooOO0O2.toString();
    }

    public void closeFile() {
        a.e(this.d);
        updateAccess();
        a();
    }

    public SOFileState copy() {
        return fromString(toString(this), SOFileDatabase.getDatabase());
    }

    public void deleteThumbnailFile() {
        if (a.b(this.g)) {
            a.e(this.g);
        }
    }

    public String getForeignData() {
        return this.c;
    }

    public String getInternalPath() {
        return this.d;
    }

    public long getLastAccess() {
        return this.f;
    }

    public String getOpenedPath() {
        return this.f3877b;
    }

    public int getPageNumber() {
        return this.i;
    }

    public String getThumbnail() {
        return this.g;
    }

    public String getUserPath() {
        return this.a;
    }

    public boolean hasChanges() {
        return this.e;
    }

    public boolean isTemplate() {
        String str = this.a;
        return str == null || str.isEmpty();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0017, code lost:
        if (com.artifex.solib.a.a(r0) > r4.f) goto L_0x0019;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void openFile(boolean r5) {
        /*
            r4 = this;
            java.lang.String r0 = r4.d
            boolean r0 = com.artifex.solib.a.b((java.lang.String) r0)
            if (r0 != 0) goto L_0x0009
            goto L_0x0019
        L_0x0009:
            java.lang.String r0 = r4.a
            if (r0 != 0) goto L_0x000f
            java.lang.String r0 = r4.f3877b
        L_0x000f:
            long r0 = com.artifex.solib.a.a((java.lang.String) r0)
            long r2 = r4.f
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x0021
        L_0x0019:
            java.lang.String r0 = r4.a
            java.lang.String r1 = r4.d
            r2 = 1
            com.artifex.solib.a.a((java.lang.String) r0, (java.lang.String) r1, (boolean) r2)
        L_0x0021:
            if (r5 == 0) goto L_0x0027
            r5 = 0
            r4.a = r5
            goto L_0x002d
        L_0x0027:
            r4.updateAccess()
            r4.a()
        L_0x002d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.SOFileState.openFile(boolean):void");
    }

    public void saveFile() {
        if (a.b(this.d)) {
            a.b(this.d, this.a);
            this.f3877b = this.a;
            this.e = false;
            updateAccess();
            a();
        }
    }

    public void setForeignData(String str) {
        this.c = str;
        a();
    }

    public void setHasChanges(boolean z) {
        this.e = z;
    }

    public void setOpenedPath(String str) {
        this.f3877b = str;
    }

    public void setPageNumber(int i2) {
        this.i = i2;
    }

    public void setThumbnail(String str) {
        this.g = str;
        a();
    }

    public void setUserPath(String str) {
        this.a = str;
    }

    public void updateAccess() {
        this.f = System.currentTimeMillis();
    }

    public SOFileState(String str, String str2, SOFileDatabase sOFileDatabase, int i2) {
        this(str, str2, str, 0, false, "", sOFileDatabase, i2);
    }

    private void a() {
        String str;
        SOFileDatabase sOFileDatabase = this.h;
        if (sOFileDatabase != null && (str = this.a) != null) {
            sOFileDatabase.setValue(str, this);
        }
    }

    private SOFileState(String str, String str2, String str3, long j, boolean z, String str4, SOFileDatabase sOFileDatabase, int i2) {
        this.a = str;
        this.d = str2;
        this.f = j;
        this.e = z;
        this.h = sOFileDatabase;
        this.g = str4;
        this.f3877b = str3;
        this.c = null;
        this.i = i2;
    }
}
