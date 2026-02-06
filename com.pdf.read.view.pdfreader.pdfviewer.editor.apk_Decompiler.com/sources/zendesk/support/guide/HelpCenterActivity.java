package zendesk.support.guide;

import android.content.res.Resources;
import android.os.Bundle;
import android.supportv1.v7.app.AppCompatActivity;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OooO0oo.OooO0O0;
import oOOO0O0O.OooO0oo.R7N8DF4OVS;
import oOOO0O0O.OooO0oo.cWbN6pumKk;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oOOOOoo.C9360Oooo0oo;
import oOOO0O0O.oOOOOoo0.C9462HISPj7KHQ7;
import oOOO0O0O.oOOOOooo.C9541BsUTWEAMAI;
import oOOO0O0O.oOOOOooo.C9542DxDJysLV5r;
import oOOO0O0O.oOOOOooo.C9550eyd3OXAZgV;
import oOOO0O0O.oOOOo00.C5679OooOOOo;
import zendesk.support.HISPj7KHQ7;
import zendesk.support.SdkDependencyProvider;

public class HelpCenterActivity extends AppCompatActivity implements C9542DxDJysLV5r {
    public static final /* synthetic */ int o0000o0O = 0;
    private R7N8DF4OVS contactUsButton;
    private MenuItem conversationsMenuItem;
    private cWbN6pumKk errorSnackbar;
    private HelpCenterUiConfig helpCenterUiConfig;
    private View loadingView;
    public C9360Oooo0oo o0000o0;
    private C9550eyd3OXAZgV presenter;
    private MenuItem searchViewMenuItem;
    private SnackbarStatus snackbarStatus = SnackbarStatus.NONE;

    public enum SnackbarStatus {
        NO_CONNECTION,
        NONE,
        CONTENT_ERROR
    }

    public final void R7N8DF4OVS() {
        startActivity(new C5679OooOOOo().Wja3o2vx62(this, this.helpCenterUiConfig.getUiConfigs()));
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Resources.Theme theme = getTheme();
        theme.applyStyle(2131689983, true);
        theme.applyStyle(2131690030, false);
        setContentView(2131493032);
        SdkDependencyProvider sdkDependencyProvider = SdkDependencyProvider.INSTANCE;
        if (!sdkDependencyProvider.isInitialized()) {
            C7543eyd3OXAZgV.DxDJysLV5r("HelpCenterActivity", "Zendesk is not initialized or no identity was set. Make sure Zendesk.INSTANCE.init(...), Zendesk.INSTANCE.setIdentity(...), Support.INSTANCE.init(...) was called ", new Object[0]);
        } else {
            HelpCenterUiConfig helpCenterUiConfig2 = (HelpCenterUiConfig) C9462HISPj7KHQ7.Wja3o2vx62(getIntent().getExtras(), HelpCenterUiConfig.class);
            this.helpCenterUiConfig = helpCenterUiConfig2;
            if (helpCenterUiConfig2 == null) {
                C7543eyd3OXAZgV.DxDJysLV5r("HelpCenterActivity", "No configuration found. Please use HelpCenterActivity.builder()", new Object[0]);
            } else {
                ((HISPj7KHQ7) sdkDependencyProvider.provideSupportSdkComponent()).OooO0OO(this);
                C2371HISPj7KHQ7.OooOOo(findViewById(2131296892));
                findViewById(2131296891).setVisibility(8);
                BsUTWEAMAI();
                DxDJysLV5r();
                throw null;
            }
        }
        finish();
    }

    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.layout.abc_action_bar_title_item, menu);
        this.conversationsMenuItem = menu.findItem(2131296532);
        MenuItem findItem = menu.findItem(2131296533);
        this.searchViewMenuItem = findItem;
        if (findItem == null) {
            return true;
        }
        if (!((zendesk.core.HISPj7KHQ7) this.o0000o0).DxDJysLV5r()) {
            this.searchViewMenuItem.setEnabled(false);
        }
        C2371HISPj7KHQ7.OooOOo(this.searchViewMenuItem.getActionView());
        throw null;
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        } else if (itemId != 2131296532) {
            return false;
        } else {
            R7N8DF4OVS();
            return true;
        }
    }

    public final void onPause() {
        super.onPause();
        C9550eyd3OXAZgV eyd3oxazgv = this.presenter;
        if (eyd3oxazgv != null) {
            ((C9541BsUTWEAMAI) eyd3oxazgv).eyd3OXAZgV();
        }
    }

    public final boolean onPrepareOptionsMenu(Menu menu) {
        MenuItem menuItem;
        MenuItem menuItem2;
        C9550eyd3OXAZgV eyd3oxazgv = this.presenter;
        if (!(eyd3oxazgv == null || (menuItem2 = this.searchViewMenuItem) == null)) {
            menuItem2.setVisible(((C9541BsUTWEAMAI) eyd3oxazgv).R7N8DF4OVS());
        }
        C9550eyd3OXAZgV eyd3oxazgv2 = this.presenter;
        if (!(eyd3oxazgv2 == null || (menuItem = this.conversationsMenuItem) == null)) {
            menuItem.setVisible(((C9541BsUTWEAMAI) eyd3oxazgv2).BsUTWEAMAI());
        }
        return super.onPrepareOptionsMenu(menu);
    }

    public final void onResume() {
        super.onResume();
        C9550eyd3OXAZgV eyd3oxazgv = this.presenter;
        if (eyd3oxazgv != null) {
            ((C9541BsUTWEAMAI) eyd3oxazgv).DxDJysLV5r(this);
        }
    }

    public final void onStart() {
        cWbN6pumKk cwbn6pumkk;
        super.onStart();
        if (this.snackbarStatus != SnackbarStatus.NONE && (cwbn6pumkk = this.errorSnackbar) != null) {
            OooO0O0.HISPj7KHQ7().Wja3o2vx62(cwbn6pumkk.HISPj7KHQ7(), cwbn6pumkk.HISPj7KHQ7);
        }
    }
}
