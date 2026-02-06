package oOOO0O0O.o0O0000O;

import android.view.View;
import com.artifex.sonui.editor.NUIDocView;

public final /* synthetic */ class DxDJysLV5r implements View.OnClickListener {
    public final /* synthetic */ NUIDocView o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ DxDJysLV5r(NUIDocView nUIDocView, int i) {
        this.o0000OO0 = i;
        this.o0000OO = nUIDocView;
    }

    public final void onClick(View view) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.lambda$onOrientationChange$19(view);
                return;
            default:
                this.o0000OO.lambda$afterFirstLayoutComplete$6(view);
                return;
        }
    }
}
