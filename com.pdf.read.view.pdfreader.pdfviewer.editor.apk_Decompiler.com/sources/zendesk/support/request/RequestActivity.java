package zendesk.support.request;

import android.os.Bundle;
import android.supportv1.v7.app.AppCompatActivity;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import oOOO0O0O.OooO0oo.SJowARcXwM;
import oOOO0O0O.OooOO0.cWbN6pumKk;
import oOOO0O0O.OooOO0.eyd3OXAZgV;
import oOOO0O0O.oOOOOoO.C9301HISPj7KHQ7;
import oOOO0O0O.oOOOOoOO.C9308DxDJysLV5r;
import oOOO0O0O.oOOOOoOO.OyIbF7L6XB;
import oOOO0O0O.oOOOo000.BsUTWEAMAI;
import oOOO0O0O.oOOOo000.DxDJysLV5r;
import oOOO0O0O.oOOOo000.HISPj7KHQ7;
import oOOO0O0O.oOOOo000.Wja3o2vx62;

public class RequestActivity extends AppCompatActivity {
    public static final /* synthetic */ int o0000o0 = 0;
    private Wja3o2vx62 accessibilityHerald;
    private DxDJysLV5r refreshActionHandler;
    private BsUTWEAMAI requestComponent;
    private HISPj7KHQ7 requestRouter;
    private C9301HISPj7KHQ7 subscription;

    public final void onBackPressed() {
        this.requestRouter.getClass();
        super.onBackPressed();
    }

    public final void onCreate(Bundle bundle) {
        C9308DxDJysLV5r dxDJysLV5r;
        OyIbF7L6XB oyIbF7L6XB;
        super.onCreate(bundle);
        getTheme().applyStyle(2131689983, true);
        setContentView(2131493033);
        android.supportv1.v4.app.Wja3o2vx62 OooOO0O = this.o0000OO.OooOO0O();
        cWbN6pumKk OooOoo = OooOO0O.OooOoo("belvedere_image_stream");
        int i = 0;
        if (OooOoo instanceof C9308DxDJysLV5r) {
            dxDJysLV5r = (C9308DxDJysLV5r) OooOoo;
        } else {
            dxDJysLV5r = new C9308DxDJysLV5r();
            eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(OooOO0O);
            eyd3oxazgv.DxDJysLV5r(0, dxDJysLV5r, "belvedere_image_stream");
            eyd3oxazgv.eyd3OXAZgV();
        }
        int i2 = OyIbF7L6XB.o0000OO0;
        ViewGroup viewGroup = (ViewGroup) getWindow().getDecorView();
        int childCount = viewGroup.getChildCount();
        while (true) {
            if (i < childCount) {
                if (viewGroup.getChildAt(i) instanceof OyIbF7L6XB) {
                    oyIbF7L6XB = (OyIbF7L6XB) viewGroup.getChildAt(i);
                    break;
                }
                i++;
            } else {
                OyIbF7L6XB oyIbF7L6XB2 = new OyIbF7L6XB(this);
                viewGroup.addView(oyIbF7L6XB2);
                oyIbF7L6XB = oyIbF7L6XB2;
                break;
            }
        }
        dxDJysLV5r.OooOo0O(oyIbF7L6XB);
        if (findViewById(2131296293).getLayoutParams() == null) {
            new SJowARcXwM();
            throw null;
        }
        throw new ClassCastException();
    }

    public final boolean onCreateOptionsMenu(Menu menu) {
        this.requestRouter.getClass();
        return false;
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        this.requestRouter.getClass();
        return super.onOptionsItemSelected(menuItem);
    }

    public final void onPause() {
        super.onPause();
        C9301HISPj7KHQ7 hISPj7KHQ7 = this.subscription;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.a();
        }
    }

    public final void onResume() {
        super.onResume();
        throw null;
    }

    public final void onSaveInstanceState(Bundle bundle) {
        throw null;
    }
}
