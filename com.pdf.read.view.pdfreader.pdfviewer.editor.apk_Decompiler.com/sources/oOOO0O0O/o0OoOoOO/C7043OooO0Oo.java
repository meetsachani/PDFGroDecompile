package oOOO0O0O.o0oooOoO;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.grow.pdfpro.photopick.MimeType;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.MergeChooseFileActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SearchActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SettingActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6384eyd3OXAZgV;
import oOOO0O0O.o0oOooO.C6425HISPj7KHQ7;
import oOOO0O0O.o0oOooO.C6426Wja3o2vx62;
import oOOO0O0O.o0oOooO.C6427eyd3OXAZgV;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.OooO0Oo  reason: case insensitive filesystem */
public final /* synthetic */ class C7043OooO0Oo implements Function0 {
    public final /* synthetic */ HomeActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7043OooO0Oo(HomeActivity homeActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = homeActivity;
    }

    public final Object invoke() {
        HomeActivity homeActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = HomeActivity.o0000OOO;
                homeActivity.getClass();
                C6425HISPj7KHQ7 hISPj7KHQ7 = new C6425HISPj7KHQ7(homeActivity, (Fragment) null);
                MimeType.Companion.getClass();
                C6427eyd3OXAZgV eyd3oxazgv = new C6427eyd3OXAZgV(hISPj7KHQ7, OooOO0.o000O000(C6426Wja3o2vx62.HISPj7KHQ7()));
                eyd3oxazgv.HISPj7KHQ7();
                eyd3oxazgv.BsUTWEAMAI();
                eyd3oxazgv.SJowARcXwM();
                eyd3oxazgv.eyd3OXAZgV(homeActivity.getResources().getDimensionPixelSize(R.dimen.grid_expected_size));
                eyd3oxazgv.R7N8DF4OVS();
                eyd3oxazgv.OyIbF7L6XB();
                eyd3oxazgv.DxDJysLV5r(new C4456OooO0O0(25));
                eyd3oxazgv.cWbN6pumKk();
                eyd3oxazgv.Wja3o2vx62();
                return Unit.INSTANCE;
            case 1:
                return HomeActivity.OooO0o0(homeActivity);
            case 2:
                HomeActivity.Oooo0oo(homeActivity);
                return Unit.INSTANCE;
            case 3:
                int i2 = HomeActivity.o0000OOO;
                homeActivity.finishAffinity();
                return Unit.INSTANCE;
            case 4:
                int i3 = HomeActivity.o0000OOO;
                homeActivity.Oooo0OO(0);
                homeActivity.OooOoo(false);
                return Unit.INSTANCE;
            case 5:
                int i4 = HomeActivity.o0000OOO;
                homeActivity.Oooo(C6378HISPj7KHQ7.OooO());
                C6384eyd3OXAZgV instance = C6384eyd3OXAZgV.getInstance();
                if (instance != null) {
                    instance.clearArrayListSplit();
                }
                return Unit.INSTANCE;
            case 6:
                int i5 = HomeActivity.o0000OOO;
                homeActivity.Oooo(C6378HISPj7KHQ7.OooOOO0());
                C6384eyd3OXAZgV instance2 = C6384eyd3OXAZgV.getInstance();
                if (instance2 != null) {
                    instance2.clearArrayListSplit();
                }
                return Unit.INSTANCE;
            case 7:
                int i6 = HomeActivity.o0000OOO;
                HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_home_search, homeActivity));
                Intent intent = new Intent(homeActivity, SearchActivity.class);
                Unit unit = Unit.INSTANCE;
                homeActivity.startActivity(intent, (Bundle) null);
                return Unit.INSTANCE;
            case 8:
                int i7 = HomeActivity.o0000OOO;
                HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_home_setting, homeActivity));
                Intent intent2 = new Intent(homeActivity, SettingActivity.class);
                Unit unit2 = Unit.INSTANCE;
                homeActivity.startActivity(intent2, (Bundle) null);
                return Unit.INSTANCE;
            case 9:
                int i8 = HomeActivity.o0000OOO;
                homeActivity.OooOoOO();
                return Unit.INSTANCE;
            case 10:
                int i9 = HomeActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(homeActivity, "context");
                Intent intent3 = new Intent(homeActivity, MergeChooseFileActivity.class);
                Unit unit3 = Unit.INSTANCE;
                homeActivity.startActivity(intent3);
                C6384eyd3OXAZgV instance3 = C6384eyd3OXAZgV.getInstance();
                if (instance3 != null) {
                    instance3.clearArrayListMerge();
                }
                return Unit.INSTANCE;
            case 11:
                int i10 = HomeActivity.o0000OOO;
                homeActivity.Oooo(C6378HISPj7KHQ7.OooO0o0());
                return Unit.INSTANCE;
            case 12:
                int i11 = HomeActivity.o0000OOO;
                homeActivity.Oooo(C6378HISPj7KHQ7.OooO0o());
                return Unit.INSTANCE;
            case 13:
                int i12 = HomeActivity.o0000OOO;
                homeActivity.Oooo(C6378HISPj7KHQ7.OooOOOO());
                return Unit.INSTANCE;
            default:
                int i13 = HomeActivity.o0000OOO;
                homeActivity.Oooo(C6378HISPj7KHQ7.OooO0oo());
                return Unit.INSTANCE;
        }
    }
}
