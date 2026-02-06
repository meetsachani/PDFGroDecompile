package androidx.navigation.fragment;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.OooOO0O;
import androidx.lifecycle.ViewModelStore;
import androidx.navigation.BsUTWEAMAI;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00OOOo.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oOooo0o.C3495OooOO0;
import oOOO0O0O.oOooo0o.C3509OooOoO;

public final class NavHostFragment$navHostController$2 extends Lambda implements Function0<C3495OooOO0> {
    final /* synthetic */ NavHostFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavHostFragment$navHostController$2(NavHostFragment navHostFragment) {
        super(0);
        this.this$0 = navHostFragment;
    }

    /* access modifiers changed from: private */
    public static final Bundle invoke$lambda$5$lambda$2(C3495OooOO0 oooOO0) {
        C8255OooO0o0.OooOOO0(oooOO0, "$this_apply");
        Bundle OooOoo = oooOO0.OooOoo();
        if (OooOoo != null) {
            return OooOoo;
        }
        Bundle bundle = Bundle.EMPTY;
        C8255OooO0o0.OooOO0o(bundle, "EMPTY");
        return bundle;
    }

    /* access modifiers changed from: private */
    public static final Bundle invoke$lambda$5$lambda$4(NavHostFragment navHostFragment) {
        C8255OooO0o0.OooOOO0(navHostFragment, "this$0");
        if (navHostFragment.graphId != 0) {
            return C8258OooOO0.OooO00o(new Pair("android-support-nav:fragment:graphId", Integer.valueOf(navHostFragment.graphId)));
        }
        Bundle bundle = Bundle.EMPTY;
        C8255OooO0o0.OooOO0o(bundle, "{\n                    Bu…e.EMPTY\n                }");
        return bundle;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [androidx.navigation.BsUTWEAMAI, oOOO0O0O.oOooo0o.OooOO0, java.lang.Object] */
    public final C3495OooOO0 invoke() {
        Context context = this.this$0.getContext();
        if (context != null) {
            ? bsUTWEAMAI = new BsUTWEAMAI(context);
            NavHostFragment navHostFragment = this.this$0;
            bsUTWEAMAI.OooOooo(navHostFragment);
            ViewModelStore viewModelStore = navHostFragment.getViewModelStore();
            C8255OooO0o0.OooOO0o(viewModelStore, "viewModelStore");
            bsUTWEAMAI.Oooo000(viewModelStore);
            C3509OooOoO OooOOo0 = bsUTWEAMAI.OooOOo0();
            Context requireContext = navHostFragment.requireContext();
            C8255OooO0o0.OooOO0o(requireContext, "requireContext()");
            OooOO0O childFragmentManager = navHostFragment.getChildFragmentManager();
            C8255OooO0o0.OooOO0o(childFragmentManager, "childFragmentManager");
            OooOOo0.Wja3o2vx62(new R7N8DF4OVS(requireContext, childFragmentManager));
            C3509OooOoO OooOOo02 = bsUTWEAMAI.OooOOo0();
            Context requireContext2 = navHostFragment.requireContext();
            C8255OooO0o0.OooOO0o(requireContext2, "requireContext()");
            OooOO0O childFragmentManager2 = navHostFragment.getChildFragmentManager();
            C8255OooO0o0.OooOO0o(childFragmentManager2, "childFragmentManager");
            int id = navHostFragment.getId();
            if (id == 0 || id == -1) {
                id = R.id.nav_host_fragment_container;
            }
            OooOOo02.Wja3o2vx62(new FragmentNavigator(requireContext2, childFragmentManager2, id));
            Bundle Wja3o2vx62 = navHostFragment.getSavedStateRegistry().Wja3o2vx62("android-support-nav:fragment:navControllerState");
            if (Wja3o2vx62 != null) {
                bsUTWEAMAI.OooOoOO(Wja3o2vx62);
            }
            navHostFragment.getSavedStateRegistry().cWbN6pumKk("android-support-nav:fragment:navControllerState", new Wja3o2vx62(bsUTWEAMAI, 0));
            Bundle Wja3o2vx622 = navHostFragment.getSavedStateRegistry().Wja3o2vx62("android-support-nav:fragment:graphId");
            if (Wja3o2vx622 != null) {
                navHostFragment.graphId = Wja3o2vx622.getInt("android-support-nav:fragment:graphId");
            }
            navHostFragment.getSavedStateRegistry().cWbN6pumKk("android-support-nav:fragment:graphId", new Wja3o2vx62(navHostFragment, 1));
            Bundle bundle = null;
            if (navHostFragment.graphId != 0) {
                bsUTWEAMAI.OooOooO(bsUTWEAMAI.OooOOOo().Wja3o2vx62(navHostFragment.graphId), (Bundle) null);
            } else {
                Bundle arguments = navHostFragment.getArguments();
                int i = arguments != null ? arguments.getInt("android-support-nav:fragment:graphId") : 0;
                if (arguments != null) {
                    bundle = arguments.getBundle("android-support-nav:fragment:startDestinationArgs");
                }
                if (i != 0) {
                    bsUTWEAMAI.OooOooO(bsUTWEAMAI.OooOOOo().Wja3o2vx62(i), bundle);
                }
            }
            return bsUTWEAMAI;
        }
        throw new IllegalStateException("NavController cannot be created before the fragment is attached".toString());
    }
}
