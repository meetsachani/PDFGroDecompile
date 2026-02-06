package oOOO0O0O.o0oooOoO;

import android.text.Editable;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SearchActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.oO0Ooooo.C8065Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.OooOoo0  reason: case insensitive filesystem */
public final /* synthetic */ class C7066OooOoo0 implements Function1 {
    public final /* synthetic */ SearchActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7066OooOoo0(SearchActivity searchActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = searchActivity;
    }

    public final Object invoke(Object obj) {
        SearchActivity searchActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                return SearchActivity.OooO0o0(searchActivity, (ArrayList) obj);
            case 1:
                int i = SearchActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((OooOo00) obj, "$this$addCallback");
                Oooo000 oooo000 = new Oooo000(searchActivity, 13);
                searchActivity.getClass();
                int i2 = HISPj7KHQ7.HISPj7KHQ7;
                HISPj7KHQ7.OooO0oO(searchActivity, R.string.screen_search, true, oooo000);
                return Unit.INSTANCE;
            case 2:
                return SearchActivity.OooO0oO(searchActivity, (ArrayList) obj);
            case 3:
                return SearchActivity.OooO0o(searchActivity, (ArrayList) obj);
            case 4:
                MasterDocsEntity masterDocsEntity = (MasterDocsEntity) obj;
                int i3 = SearchActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(masterDocsEntity, "currentItem");
                eyd3OXAZgV.SJowARcXwM(searchActivity, masterDocsEntity, (DxDJysLV5r) null);
                return Unit.INSTANCE;
            case 5:
                MasterDocsEntity masterDocsEntity2 = (MasterDocsEntity) obj;
                int i4 = SearchActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(masterDocsEntity2, "currentItem");
                eyd3OXAZgV.SJowARcXwM(searchActivity, masterDocsEntity2, (DxDJysLV5r) null);
                return Unit.INSTANCE;
            default:
                View view = (View) obj;
                int i5 = SearchActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(view, "it");
                Editable text = searchActivity.OooOO0O().R7N8DF4OVS.BsUTWEAMAI.getText();
                C8255OooO0o0.OooOO0o(text, "getText(...)");
                if (text.length() > 0) {
                    int i6 = C8065Wja3o2vx62.HISPj7KHQ7;
                    C8065Wja3o2vx62.DxDJysLV5r(view);
                }
                searchActivity.OooOO0O().R7N8DF4OVS.BsUTWEAMAI.getText().clear();
                return Unit.INSTANCE;
        }
    }
}
