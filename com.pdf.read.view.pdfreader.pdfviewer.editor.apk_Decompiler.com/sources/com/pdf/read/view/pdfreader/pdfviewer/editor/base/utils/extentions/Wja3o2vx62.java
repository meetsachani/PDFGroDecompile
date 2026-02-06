package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions;

import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class Wja3o2vx62 implements Function0 {
    public final /* synthetic */ File o0000OO;
    public final /* synthetic */ Function1 o0000OO0;

    public /* synthetic */ Wja3o2vx62(Function1 function1, File file) {
        this.o0000OO0 = function1;
        this.o0000OO = file;
    }

    public final Object invoke() {
        return ImageExtKt$downloadImageFromUrlInBackground$1.invokeSuspend$lambda$1$lambda$0(this.o0000OO0, this.o0000OO);
    }
}
