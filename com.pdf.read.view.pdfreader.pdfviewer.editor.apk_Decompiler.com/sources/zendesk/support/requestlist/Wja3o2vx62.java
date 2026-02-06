package zendesk.support.requestlist;

import android.os.Bundle;
import android.os.Parcelable;
import android.supportv1.v7.app.AppCompatActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import oOOO0O0O.OooO.OooO0O0;
import oOOO0O0O.OooO.OooOOO0;
import oOOO0O0O.OooO.OooOo00;
import oOOO0O0O.OooO0oo.R7N8DF4OVS;
import oOOO0O0O.OooO0oo.cWbN6pumKk;
import oOOO0O0O.OooOooo.C0566o00oO0o;
import oOOO0O0O.OooOooo.o00O0O;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O0oOo.C3938Wja3o2vx62;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oOOOo00.C5667OooO0OO;
import oOOO0O0O.oOOOo00.C5681OooOOo0;
import oOOO0O0O.oOOOo000.OooO00o;

public final class Wja3o2vx62 extends FrameLayout {
    private final AppCompatActivity activity;
    private final C5667OooO0OO adapter;
    private final RequestListUiConfig config;
    private final R7N8DF4OVS createTicketFab;
    private final OooOo00 emptyScene;
    private final OooOOO0 fade = new OooO0O0();
    private boolean isLoading = false;
    private boolean isStopped = true;
    private C5681OooOOo0 itemClickListener = null;
    private final OooOo00 listScene;
    private final View listSceneView;
    private final View logoImage;
    private final View logoImageEmpty;
    private final OooO00o progressBar;
    private final o00O0O recyclerView;
    private View.OnClickListener retryClickListener = null;
    private final ViewGroup rootLayout;
    private final ViewGroup sceneRoot;
    private RequestListView$SceneState sceneState = RequestListView$SceneState.NONE;
    private final View startConversationButton;
    private final oOOO0O0O.OooOo.R7N8DF4OVS swipeRefreshLayout;
    private final oOOO0O0O.OooOo.R7N8DF4OVS swipeRefreshLayoutEmpty;
    private final C0566o00oO0o toolbar;

    /* JADX WARNING: type inference failed for: r2v1, types: [oOOO0O0O.OooO.OooO0O0, oOOO0O0O.OooO.OooOOO0] */
    public Wja3o2vx62(AppCompatActivity appCompatActivity, RequestListUiConfig requestListUiConfig, C3938Wja3o2vx62 wja3o2vx62) {
        super(appCompatActivity);
        this.activity = appCompatActivity;
        this.config = requestListUiConfig;
        setId(2131296772);
        View.inflate(appCompatActivity, 2131493034, this);
        ViewGroup viewGroup = (ViewGroup) findViewById(2131296767);
        this.sceneRoot = viewGroup;
        LayoutInflater from = LayoutInflater.from(appCompatActivity);
        View inflate = from.inflate(2131493036, viewGroup, false);
        this.listSceneView = inflate;
        View inflate2 = from.inflate(2131493037, viewGroup, false);
        this.listScene = new OooOo00(viewGroup, inflate);
        this.emptyScene = new OooOo00(viewGroup, inflate2);
        C2371HISPj7KHQ7.OooOOo(findViewById(2131296765));
        C2371HISPj7KHQ7.OooOOo(findViewById(2131296771));
        this.rootLayout = (ViewGroup) findViewById(2131296755);
        C2371HISPj7KHQ7.OooOOo(findViewById(2131296756));
        this.logoImage = inflate.findViewById(2131296773);
        C2371HISPj7KHQ7.OooOOo(inflate.findViewById(2131296766));
        C2371HISPj7KHQ7.OooOOo(inflate.findViewById(2131296769));
        this.startConversationButton = inflate2.findViewById(2131296758);
        C2371HISPj7KHQ7.OooOOo(inflate2.findViewById(2131296770));
        this.logoImageEmpty = inflate2.findViewById(2131296774);
        this.adapter = new C5667OooO0OO(new oOOO0O0O.oOO0OO0O.Wja3o2vx62(16), wja3o2vx62);
        throw null;
    }

    public final void BsUTWEAMAI(oOOO0O0O.oOO0OO0O.Wja3o2vx62 wja3o2vx62) {
        this.itemClickListener = wja3o2vx62;
    }

    public final void DxDJysLV5r() {
        this.isStopped = true;
    }

    public final void HISPj7KHQ7() {
        if (!this.activity.isFinishing()) {
            this.activity.finish();
        }
    }

    public final void R7N8DF4OVS(boolean z) {
        if (this.isLoading == z) {
            this.isLoading = z;
            return;
        }
        throw null;
    }

    public final void Wja3o2vx62() {
        if (C7545DxDJysLV5r.HISPj7KHQ7("Conversations are disabled in sdk settings, closing the request list screen!")) {
            C7543eyd3OXAZgV.Wja3o2vx62("RequestListActivity", "Conversations are disabled in sdk settings, closing the request list screen!", new Object[0]);
        }
        HISPj7KHQ7();
    }

    public final void cWbN6pumKk() {
        if (!this.isStopped) {
            announceForAccessibility(getResources().getString(2131624489));
            ViewGroup viewGroup = this.rootLayout;
            int i = cWbN6pumKk.eyd3OXAZgV;
            viewGroup.getResources().getText(2131624109);
            cWbN6pumKk.DxDJysLV5r(viewGroup);
            throw null;
        }
    }

    public final void eyd3OXAZgV() {
        this.isStopped = false;
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            boolean z = bundle.getBoolean("is_showing_snackbar");
            parcelable = bundle.getParcelable("request_list_view_superstate");
            if (z) {
                cWbN6pumKk();
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("request_list_view_superstate", super.onSaveInstanceState());
        bundle.putBoolean("is_showing_snackbar", false);
        return bundle;
    }
}
