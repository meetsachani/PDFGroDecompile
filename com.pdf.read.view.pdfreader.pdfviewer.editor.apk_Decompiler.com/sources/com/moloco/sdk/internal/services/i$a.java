package com.moloco.sdk.internal.services;

import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

public final class i$a extends Lambda implements Function0<Boolean> {
    public final /* synthetic */ C6899OooO0o0 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i$a(C6899OooO0o0 oooO0o0) {
        super(0);
        this.a = oooO0o0;
    }

    @NotNull
    /* renamed from: a */
    public final Boolean invoke() {
        return Boolean.valueOf(this.a.HISPj7KHQ7.getResources().getBoolean(R.bool.isTablet));
    }
}
