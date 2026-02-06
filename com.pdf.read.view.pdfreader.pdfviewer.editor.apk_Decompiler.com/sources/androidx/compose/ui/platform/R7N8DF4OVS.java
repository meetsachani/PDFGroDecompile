package androidx.compose.ui.platform;

import android.view.ActionMode;
import android.view.View;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o0000Oo.C1216HISPj7KHQ7;
import oOOO0O0O.o0000Oo.C1218eyd3OXAZgV;
import oOOO0O0O.o0000Oo0.C1261OooooOO;
import oOOO0O0O.o0000Oo0.C1262OooooOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7N8DF4OVS implements C1261OooooOO {
    /* access modifiers changed from: private */
    public ActionMode actionMode;
    private TextToolbarStatus status = TextToolbarStatus.Hidden;
    private final C1218eyd3OXAZgV textActionModeCallback = new C1218eyd3OXAZgV(new AndroidTextToolbar$textActionModeCallback$1(this));
    private final View view;

    public R7N8DF4OVS(View view2) {
        C8255OooO0o0.OooOOO0(view2, "view");
        this.view = view2;
    }

    public final void DxDJysLV5r(DxDJysLV5r dxDJysLV5r, Function0 function0, Function0 function02, Function0 function03, Function0 function04) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "rect");
        this.textActionModeCallback.OooO0OO(dxDJysLV5r);
        this.textActionModeCallback.SJowARcXwM(function0);
        this.textActionModeCallback.OyIbF7L6XB(function03);
        this.textActionModeCallback.OooO00o(function02);
        this.textActionModeCallback.OooO0O0(function04);
        ActionMode actionMode2 = this.actionMode;
        if (actionMode2 == null) {
            this.status = TextToolbarStatus.Shown;
            this.actionMode = C1262OooooOo.HISPj7KHQ7.Wja3o2vx62(this.view, new C1216HISPj7KHQ7(this.textActionModeCallback), 1);
        } else if (actionMode2 != null) {
            actionMode2.invalidate();
        }
    }

    public final TextToolbarStatus Wja3o2vx62() {
        return this.status;
    }

    public final void eyd3OXAZgV() {
        this.status = TextToolbarStatus.Hidden;
        ActionMode actionMode2 = this.actionMode;
        if (actionMode2 != null) {
            actionMode2.finish();
        }
        this.actionMode = null;
    }
}
