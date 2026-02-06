package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers;

import android.content.Context;
import androidx.annotation.Keep;
import oOOO0O0O.oO0o0o.C8133HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class BaseVariableHolder {
    @NotNull
    public static final C8133HISPj7KHQ7 Companion = new Object();
    /* access modifiers changed from: private */
    @Nullable
    public static volatile BaseVariableHolder instance;
    @Nullable
    private Context appContext;

    @Nullable
    public final Context getAppContext() {
        return this.appContext;
    }

    public final void setAppContext(@Nullable Context context) {
        this.appContext = context;
    }
}
