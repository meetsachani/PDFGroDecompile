package oOOO0O0O.oO000O0O;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0oooooo.C7187cWbN6pumKk;

public final /* synthetic */ class HISPj7KHQ7 implements Function1 {
    public final /* synthetic */ DxDJysLV5r o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ HISPj7KHQ7(DxDJysLV5r dxDJysLV5r, int i) {
        this.o0000OO0 = i;
        this.o0000OO = dxDJysLV5r;
    }

    public final Object invoke(Object obj) {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        switch (this.o0000OO0) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                DxDJysLV5r dxDJysLV5r = this.o0000OO;
                if (booleanValue) {
                    C7187cWbN6pumKk cwbn6pumkk = (C7187cWbN6pumKk) dxDJysLV5r.OooO0o();
                    if (!(cwbn6pumkk == null || (appCompatImageView2 = cwbn6pumkk.OooO0O0) == null)) {
                        appCompatImageView2.setImageResource(R.drawable.ic_stars);
                    }
                } else {
                    C7187cWbN6pumKk cwbn6pumkk2 = (C7187cWbN6pumKk) dxDJysLV5r.OooO0o();
                    if (!(cwbn6pumkk2 == null || (appCompatImageView = cwbn6pumkk2.OooO0O0) == null)) {
                        appCompatImageView.setImageResource(R.drawable.ic_star_unfill);
                    }
                }
                return Unit.INSTANCE;
            case 1:
                return DxDJysLV5r.OooOOo0(this.o0000OO, (View) obj);
            case 2:
                return DxDJysLV5r.OooO0oo(this.o0000OO, (View) obj);
            case 3:
                return DxDJysLV5r.OooOO0o(this.o0000OO, (View) obj);
            case 4:
                return DxDJysLV5r.OooOOOo(this.o0000OO, (View) obj);
            case 5:
                return DxDJysLV5r.OooOO0(this.o0000OO, (View) obj);
            case 6:
                return DxDJysLV5r.OooO(this.o0000OO, (View) obj);
            case 7:
                return DxDJysLV5r.OooOOO0(this.o0000OO, (View) obj);
            case 8:
                return DxDJysLV5r.OooOOO(this.o0000OO, (View) obj);
            default:
                Long l = (Long) obj;
                this.o0000OO.onMoreButtonListener.onDeleteButtonClick();
                return Unit.INSTANCE;
        }
    }
}
