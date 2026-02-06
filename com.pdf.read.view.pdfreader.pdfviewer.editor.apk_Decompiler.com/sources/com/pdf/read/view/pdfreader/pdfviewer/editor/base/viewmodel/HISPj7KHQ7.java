package com.pdf.read.view.pdfreader.pdfviewer.editor.base.viewmodel;

import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

public final /* synthetic */ class HISPj7KHQ7 implements Function1 {
    public final /* synthetic */ Function2 o0000OO0;

    public /* synthetic */ HISPj7KHQ7(Function2 function2) {
        this.o0000OO0 = function2;
    }

    public final Object invoke(Object obj) {
        return BaseViewModel$executeTokenEncodingProcess$1.invokeSuspend$lambda$0(this.o0000OO0, (Result) obj);
    }
}
