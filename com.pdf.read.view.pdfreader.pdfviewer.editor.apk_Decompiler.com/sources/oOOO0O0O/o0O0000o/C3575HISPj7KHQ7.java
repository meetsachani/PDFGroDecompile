package oOOO0O0O.o0O0000O;

import android.view.KeyEvent;
import com.artifex.solib.SODocSaveListener;
import com.artifex.sonui.editor.NUIDocView;
import com.artifex.sonui.editor.SOEditText;
import com.artifex.sonui.editor.SOEditTextOnEditorActionListener;
import com.artifex.sonui.editor.SOSaveAsComplete;
import oOOO0O0O.oO000O0O.OooO0o;

/* renamed from: oOOO0O0O.o0O0000O.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C3575HISPj7KHQ7 implements OooO0o, SODocSaveListener, SOSaveAsComplete, SOEditTextOnEditorActionListener {
    public final /* synthetic */ NUIDocView o0000OO0;

    public /* synthetic */ C3575HISPj7KHQ7(NUIDocView nUIDocView) {
        this.o0000OO0 = nUIDocView;
    }

    public void HISPj7KHQ7(int i) {
        this.o0000OO0.lambda$showGotoPageDialog$8(i);
    }

    public void onComplete(int i, int i2) {
        this.o0000OO0.lambda$doSave$10(i, i2);
    }

    public boolean onEditorAction(SOEditText sOEditText, int i, KeyEvent keyEvent) {
        return this.o0000OO0.lambda$afterFirstLayoutComplete$7(sOEditText, i, keyEvent);
    }

    public void onComplete(int i, String str) {
        this.o0000OO0.lambda$doSave$9(i, str);
    }
}
