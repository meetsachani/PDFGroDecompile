package zendesk.support.requestlist;

import android.os.Bundle;
import android.supportv1.v7.app.AppCompatActivity;
import android.view.View;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oOOOOoo.C9384cWbN6pumKk;
import oOOO0O0O.oOOOOoo.C9449o00o0O;
import oOOO0O0O.oOOOOoo0.C9462HISPj7KHQ7;
import oOOO0O0O.oOOOOooO.C9468OooO0OO;
import oOOO0O0O.oOOOOooO.C9514Oooooo0;
import oOOO0O0O.oOOOo00.C5671OooO0oO;
import oOOO0O0O.oOOOo00.C5676OooOOO;
import oOOO0O0O.oOOOo00.C5677OooOOO0;
import zendesk.support.HISPj7KHQ7;
import zendesk.support.SdkDependencyProvider;

public class RequestListActivity extends AppCompatActivity {
    public static final /* synthetic */ int o0000oO0 = 0;
    public Wja3o2vx62 o0000o;
    public C9384cWbN6pumKk o0000o0;
    public C5677OooOOO0 o0000o0O;
    public C5676OooOOO o0000o0o;

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getTheme().applyStyle(2131689983, true);
        SdkDependencyProvider sdkDependencyProvider = SdkDependencyProvider.INSTANCE;
        if (!sdkDependencyProvider.isInitialized()) {
            C7543eyd3OXAZgV.DxDJysLV5r("RequestListActivity", "Zendesk is not initialized or no identity was set. Make sure Zendesk.INSTANCE.init(...), Zendesk.INSTANCE.setIdentity(...), Support.INSTANCE.init(...) was called ", new Object[0]);
        } else {
            RequestListUiConfig requestListUiConfig = (RequestListUiConfig) C9462HISPj7KHQ7.Wja3o2vx62(getIntent().getExtras(), RequestListUiConfig.class);
            if (requestListUiConfig == null) {
                C7543eyd3OXAZgV.DxDJysLV5r("RequestListActivity", "No configuration found. Please use RequestListActivity.builder()", new Object[0]);
            } else {
                C9514Oooooo0 provideSupportSdkComponent = sdkDependencyProvider.provideSupportSdkComponent();
                C5671OooO0oO oooO0oO = new C5671OooO0oO(this, requestListUiConfig);
                HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) provideSupportSdkComponent;
                hISPj7KHQ7.getClass();
                new C9468OooO0OO(hISPj7KHQ7, oooO0oO).HISPj7KHQ7(this);
                setContentView((View) this.o0000o);
                this.o0000o0O.DxDJysLV5r();
                throw null;
            }
        }
        finish();
    }

    public final void onDestroy() {
        super.onDestroy();
        C9384cWbN6pumKk cwbn6pumkk = this.o0000o0;
        if (cwbn6pumkk != null) {
            ((C9449o00o0O) cwbn6pumkk).eyd3OXAZgV(this.o0000o0o);
        }
        C5677OooOOO0 oooOOO0 = this.o0000o0O;
        if (oooOOO0 != null) {
            oooOOO0.BsUTWEAMAI(isChangingConfigurations());
        }
    }

    public final void onPause() {
        super.onPause();
        this.o0000o0o.eyd3OXAZgV(false);
    }

    public final void onResume() {
        super.onResume();
        this.o0000o0o.eyd3OXAZgV(true);
    }

    public final void onStart() {
        super.onStart();
        this.o0000o.eyd3OXAZgV();
    }

    public final void onStop() {
        super.onStop();
        this.o0000o.DxDJysLV5r();
    }
}
