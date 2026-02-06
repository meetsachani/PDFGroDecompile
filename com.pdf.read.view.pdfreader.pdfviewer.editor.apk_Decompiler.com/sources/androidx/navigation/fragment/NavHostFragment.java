package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.OooOO0O;
import androidx.navigation.OyIbF7L6XB;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.HISPj7KHQ7;
import kotlin.Unit;
import oOOO0O0O.o00OOOo.OooO0OO;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOooo0o.C3495OooOO0;
import oOOO0O0O.oOooo0o.C3512OooOoo;

public class NavHostFragment extends Fragment {
    private static final String KEY_DEFAULT_NAV_HOST = "android-support-nav:fragment:defaultHost";
    private static final String KEY_NAV_CONTROLLER_STATE = "android-support-nav:fragment:navControllerState";
    private boolean defaultNavHost;
    /* access modifiers changed from: private */
    public int graphId;
    private final C8218SJowARcXwM navHostController$delegate = HISPj7KHQ7.Wja3o2vx62(new NavHostFragment$navHostController$2(this));
    private View viewParent;

    public final C3495OooOO0 R7N8DF4OVS() {
        return (C3495OooOO0) this.navHostController$delegate.getValue();
    }

    public final void onAttach(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        super.onAttach(context);
        if (this.defaultNavHost) {
            OooOO0O parentFragmentManager = getParentFragmentManager();
            parentFragmentManager.getClass();
            androidx.fragment.app.HISPj7KHQ7 hISPj7KHQ7 = new androidx.fragment.app.HISPj7KHQ7(parentFragmentManager);
            hISPj7KHQ7.OooO0O0(this);
            hISPj7KHQ7.R7N8DF4OVS(false);
        }
    }

    public final void onCreate(Bundle bundle) {
        R7N8DF4OVS();
        if (bundle != null && bundle.getBoolean(KEY_DEFAULT_NAV_HOST, false)) {
            this.defaultNavHost = true;
            OooOO0O parentFragmentManager = getParentFragmentManager();
            parentFragmentManager.getClass();
            androidx.fragment.app.HISPj7KHQ7 hISPj7KHQ7 = new androidx.fragment.app.HISPj7KHQ7(parentFragmentManager);
            hISPj7KHQ7.OooO0O0(this);
            hISPj7KHQ7.R7N8DF4OVS(false);
        }
        super.onCreate(bundle);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C8255OooO0o0.OooOOO0(layoutInflater, "inflater");
        Context context = layoutInflater.getContext();
        C8255OooO0o0.OooOO0o(context, "inflater.context");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        int id = getId();
        if (id == 0 || id == -1) {
            id = R.id.nav_host_fragment_container;
        }
        fragmentContainerView.setId(id);
        return fragmentContainerView;
    }

    public final void onDestroyView() {
        super.onDestroyView();
        View view = this.viewParent;
        if (view != null && OyIbF7L6XB.HISPj7KHQ7(view) == R7N8DF4OVS()) {
            view.setTag(R.id.nav_controller_view_tag, (Object) null);
        }
        this.viewParent = null;
    }

    public final void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(attributeSet, "attrs");
        super.onInflate(context, attributeSet, bundle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3512OooOoo.Wja3o2vx62);
        C8255OooO0o0.OooOO0o(obtainStyledAttributes, "context.obtainStyledAttr…tion.R.styleable.NavHost)");
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            this.graphId = resourceId;
        }
        Unit unit = Unit.INSTANCE;
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, OooO0OO.eyd3OXAZgV);
        C8255OooO0o0.OooOO0o(obtainStyledAttributes2, "context.obtainStyledAttr…tyleable.NavHostFragment)");
        if (obtainStyledAttributes2.getBoolean(0, false)) {
            this.defaultNavHost = true;
        }
        obtainStyledAttributes2.recycle();
    }

    public final void onSaveInstanceState(Bundle bundle) {
        C8255OooO0o0.OooOOO0(bundle, "outState");
        super.onSaveInstanceState(bundle);
        if (this.defaultNavHost) {
            bundle.putBoolean(KEY_DEFAULT_NAV_HOST, true);
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        C8255OooO0o0.OooOOO0(view, "view");
        super.onViewCreated(view, bundle);
        if (view instanceof ViewGroup) {
            view.setTag(R.id.nav_controller_view_tag, R7N8DF4OVS());
            if (view.getParent() != null) {
                ViewParent parent = view.getParent();
                C8255OooO0o0.OooOO0O(parent, "null cannot be cast to non-null type android.view.View");
                View view2 = (View) parent;
                this.viewParent = view2;
                if (view2.getId() == getId()) {
                    View view3 = this.viewParent;
                    C8255OooO0o0.OooOO0(view3);
                    view3.setTag(R.id.nav_controller_view_tag, R7N8DF4OVS());
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException(("created host view " + view + " is not a ViewGroup").toString());
    }
}
