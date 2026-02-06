package com.pdf.read.view.pdfreader.pdfviewer.editor.base.features.redirection;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.Keep;
import com.itextpdf.text.pdf.PdfBoolean;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RedirectionUtilsKt {
    public static /* synthetic */ void HISPj7KHQ7(Intent intent, Context context, String str, String str2, String str3, int i) {
        if ((i & 2) != 0) {
            str = context.getResources().getString(R.string.key_open_from_application);
        }
        modifyRedirectionIntent(intent, context, str, str2, str3, "");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @androidx.annotation.Keep
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean checkRedirection(@org.jetbrains.annotations.Nullable android.content.Intent r7, @org.jetbrains.annotations.NotNull android.content.Context r8) {
        /*
            java.lang.String r0 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            java.lang.String r0 = isFrom(r7, r8)
            android.content.res.Resources r1 = r8.getResources()
            r2 = 2131952566(0x7f1303b6, float:1.9541578E38)
            java.lang.String r1 = r1.getString(r2)
            android.content.res.Resources r2 = r8.getResources()
            r3 = 2131952569(0x7f1303b9, float:1.9541584E38)
            java.lang.String r2 = r2.getString(r3)
            android.content.res.Resources r3 = r8.getResources()
            r4 = 2131952570(0x7f1303ba, float:1.9541586E38)
            java.lang.String r3 = r3.getString(r4)
            android.content.res.Resources r4 = r8.getResources()
            r5 = 2131952568(0x7f1303b8, float:1.9541582E38)
            java.lang.String r4 = r4.getString(r5)
            android.content.res.Resources r5 = r8.getResources()
            r6 = 2131952567(0x7f1303b7, float:1.954158E38)
            java.lang.String r5 = r5.getString(r6)
            java.lang.String[] r1 = new java.lang.String[]{r1, r2, r3, r4, r5}
            java.util.List r1 = oOOO0O0O.oO0oO0.OooOO0O.o00Ooo(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r2 = r1 instanceof java.util.Collection
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x005b
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x005b
        L_0x0059:
            r0 = r4
            goto L_0x0072
        L_0x005b:
            java.util.Iterator r1 = r1.iterator()
        L_0x005f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0059
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r0)
            if (r2 == 0) goto L_0x005f
            r0 = r3
        L_0x0072:
            java.lang.String r7 = getInternalExternalValue(r7, r8)
            if (r0 == 0) goto L_0x007f
            boolean r7 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOOO0(r7)
            if (r7 == 0) goto L_0x007f
            goto L_0x0080
        L_0x007f:
            r3 = r4
        L_0x0080:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.features.redirection.RedirectionUtilsKt.checkRedirection(android.content.Intent, android.content.Context):boolean");
    }

    @NotNull
    @Keep
    public static final String getExtraId(@Nullable Intent intent, @NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (intent == null) {
            return "";
        }
        String stringExtra = intent.hasExtra(context.getResources().getString(R.string.key_id)) ? intent.getStringExtra(context.getResources().getString(R.string.key_id)) : "";
        return stringExtra == null ? "" : stringExtra;
    }

    @NotNull
    @Keep
    public static final String getInternalExternalValue(@Nullable Intent intent, @NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (intent == null) {
            return "";
        }
        String stringExtra = intent.hasExtra(context.getResources().getString(R.string.key_internal_external_value)) ? intent.getStringExtra(context.getResources().getString(R.string.key_internal_external_value)) : "";
        return stringExtra == null ? "" : stringExtra;
    }

    @NotNull
    @Keep
    public static final String isFrom(@Nullable Intent intent, @NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (intent == null) {
            return "";
        }
        String stringExtra = intent.hasExtra(context.getResources().getString(R.string.key_is_from)) ? intent.getStringExtra(context.getResources().getString(R.string.key_is_from)) : "";
        return stringExtra == null ? "" : stringExtra;
    }

    @Keep
    public static final boolean isInternalRedirection(@Nullable Intent intent, @NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return Boolean.parseBoolean(intent != null ? intent.hasExtra(context.getResources().getString(R.string.key_internal_redirection)) ? intent.getStringExtra(context.getResources().getString(R.string.key_internal_redirection)) : PdfBoolean.FALSE : null);
    }

    @NotNull
    @Keep
    public static final Intent modifyRedirectionIntent(@NotNull Intent intent, @NotNull Context context, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        C8255OooO0o0.OooOOO0(intent, "<this>");
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "isFrom");
        C8255OooO0o0.OooOOO0(str2, "isInternalRedirect");
        C8255OooO0o0.OooOOO0(str3, "internalExternalValue");
        C8255OooO0o0.OooOOO0(str4, "extras");
        if (C3595DxDJysLV5r.OooOOO0(str3)) {
            intent.putExtra(context.getResources().getString(R.string.key_is_from), str);
            intent.putExtra(context.getResources().getString(R.string.key_internal_redirection), str2);
            intent.putExtra(context.getResources().getString(R.string.key_internal_external_value), str3);
            intent.putExtra(context.getResources().getString(R.string.key_id), str4);
        }
        return intent;
    }
}
