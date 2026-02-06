package com.artifex.sonui.editor;

import com.artifex.solib.SODocSaveListener;
import com.artifex.sonui.editor.NUIDocView;

public final /* synthetic */ class HISPj7KHQ7 implements SODocSaveListener, SOSaveAsComplete {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ NUIDocView.AnonymousClass11 o0000OO0;

    public /* synthetic */ HISPj7KHQ7(NUIDocView.AnonymousClass11 r1, boolean z) {
        this.o0000OO0 = r1;
        this.o0000OO = z;
    }

    public void onComplete(int i, int i2) {
        this.o0000OO0.lambda$onSave$4(this.o0000OO, i, i2);
    }

    public void onComplete(int i, String str) {
        this.o0000OO0.lambda$onSave$2(this.o0000OO, i, str);
    }
}
