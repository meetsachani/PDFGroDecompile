package com.vungle.ads.internal.presenter;

import com.vungle.ads.MraidTemplateError;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class MRAIDPresenter$processCommand$8 extends Lambda implements Function0<Unit> {
    final /* synthetic */ MraidTemplateError $exception;
    final /* synthetic */ boolean $isFatal;
    final /* synthetic */ String $message;
    final /* synthetic */ MRAIDPresenter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MRAIDPresenter$processCommand$8(MRAIDPresenter mRAIDPresenter, MraidTemplateError mraidTemplateError, boolean z, String str) {
        super(0);
        this.this$0 = mRAIDPresenter;
        this.$exception = mraidTemplateError;
        this.$isFatal = z;
        this.$message = str;
    }

    public final void invoke() {
        this.this$0.handleWebViewException(this.$exception, this.$isFatal, this.$message);
    }
}
