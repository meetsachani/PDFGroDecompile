package com.bytedance.sdk.component.adexpress.EM;

import android.content.Context;
import android.text.TextUtils;
import com.itextpdf.text.pdf.PdfFormField;

public class vDE {
    public static boolean Is(Context context) {
        return context != null && TextUtils.getLayoutDirectionFromLocale(context.getResources().getConfiguration().locale) == 1 && (context.getApplicationInfo().flags & PdfFormField.FF_DONOTSPELLCHECK) == 4194304;
    }
}
