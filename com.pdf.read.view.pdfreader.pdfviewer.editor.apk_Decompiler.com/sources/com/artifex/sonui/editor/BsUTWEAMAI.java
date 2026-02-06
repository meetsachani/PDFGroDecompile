package com.artifex.sonui.editor;

import com.artifex.sonui.editor.NUIDocView;

public final /* synthetic */ class BsUTWEAMAI implements Runnable {
    public final /* synthetic */ NUIDocView.AnonymousClass12 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ BsUTWEAMAI(NUIDocView.AnonymousClass12 r1, int i) {
        this.o0000OO0 = i;
        this.o0000OO = r1;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.lambda$onDeleteButtonClick$1();
                return;
            default:
                this.o0000OO.lambda$onPrintButtonClick$0();
                return;
        }
    }
}
