package com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper;

import androidx.annotation.Keep;
import java.util.Arrays;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Keep
public final class FirebaseJsonArrayHelper {
    @NotNull
    public static final FirebaseJsonArrayHelper INSTANCE = new FirebaseJsonArrayHelper();

    private FirebaseJsonArrayHelper() {
    }

    /* JADX WARNING: Incorrect type for immutable var: ssa=org.json.JSONObject, code=java.lang.Object, for r6v0, types: [org.json.JSONObject, java.lang.Object] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object get(@org.jetbrains.annotations.NotNull java.lang.Object r6, @org.jetbrains.annotations.NotNull java.lang.String... r7) {
        /*
            r5 = this;
            java.lang.String r0 = "json"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            java.lang.String r0 = "path"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            int r0 = r7.length
            r1 = 0
        L_0x000c:
            if (r1 >= r0) goto L_0x0046
            r2 = r7[r1]
            boolean r3 = r6 instanceof org.json.JSONObject
            r4 = 0
            if (r3 == 0) goto L_0x0023
            org.json.JSONObject r6 = (org.json.JSONObject) r6
            boolean r3 = r6.has(r2)
            if (r3 == 0) goto L_0x0022
            java.lang.Object r6 = r6.get(r2)
            goto L_0x0042
        L_0x0022:
            return r4
        L_0x0023:
            boolean r3 = r6 instanceof org.json.JSONArray
            if (r3 == 0) goto L_0x0045
            java.lang.Integer r2 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOoO(r2)
            if (r2 == 0) goto L_0x0045
            int r2 = r2.intValue()
            if (r2 < 0) goto L_0x0045
            r3 = r6
            org.json.JSONArray r3 = (org.json.JSONArray) r3
            int r3 = r3.length()
            if (r2 >= r3) goto L_0x0045
            org.json.JSONArray r6 = (org.json.JSONArray) r6
            java.lang.Object r6 = r6.get(r2)
        L_0x0042:
            int r1 = r1 + 1
            goto L_0x000c
        L_0x0045:
            return r4
        L_0x0046:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.helper.FirebaseJsonArrayHelper.get(org.json.JSONObject, java.lang.String[]):java.lang.Object");
    }

    public final <T> T getTypedValueFromJson(String str, T t, String... strArr) {
        C8255OooO0o0.OooOOO0(str, "jsonString");
        C8255OooO0o0.OooOOO0(strArr, "path");
        if (get(new JSONObject(str), (String[]) Arrays.copyOf(strArr, strArr.length)) == null) {
            return null;
        }
        C8255OooO0o0.OoooOoo();
        throw null;
    }
}
