package com.artifex.sonui.editor;

import com.artifex.sonui.editor.NUIDocView;

public final /* synthetic */ class Wja3o2vx62 implements Runnable {
    public final /* synthetic */ NUIDocView.AnonymousClass11 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ Wja3o2vx62(NUIDocView.AnonymousClass11 r1, int i) {
        this.o0000OO0 = i;
        this.o0000OO = r1;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.lambda$onDiscard$0();
                return;
            case 1:
                this.o0000OO.lambda$onSave$3();
                return;
            default:
                this.o0000OO.lambda$onSave$1();
                return;
        }
    }
}
