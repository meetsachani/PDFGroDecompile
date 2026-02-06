package oOOO0O0O.o00ooOO;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import com.applovin.impl.sdk.k;
import com.applovin.impl.u1;
import com.artifex.sonui.ChoosePathActivity;
import com.artifex.sonui.FileBrowser;
import com.artifex.sonui.editor.SOEditText;

/* renamed from: oOOO0O0O.o00ooOO.OooOoO  reason: case insensitive filesystem */
public final /* synthetic */ class C3394OooOoO implements View.OnClickListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ KeyEvent.Callback o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ C3394OooOoO(Object obj, KeyEvent.Callback callback, Object obj2, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = callback;
        this.o0000OOo = obj2;
    }

    public final void onClick(View view) {
        switch (this.o0000OO0) {
            case 0:
                ((u1) this.o0000OO).a((Activity) this.o0000OOO, (k) this.o0000OOo, view);
                return;
            default:
                ((ChoosePathActivity) this.o0000OO).lambda$onCreate$1((FileBrowser) this.o0000OOO, (SOEditText) this.o0000OOo, view);
                return;
        }
    }
}
