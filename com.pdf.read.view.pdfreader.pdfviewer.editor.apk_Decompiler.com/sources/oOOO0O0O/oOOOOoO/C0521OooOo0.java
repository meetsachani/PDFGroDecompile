package oOOO0O0O.OooOooo;

import android.view.View;
import android.widget.AdapterView;
import com.box.androidsdk.content.auth.AuthenticatedAccountsAdapter$DifferentAuthenticationInfo;
import com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo;
import com.box.androidsdk.content.auth.OAuthActivity;
import oOOO0O0O.OooOO0o.R7N8DF4OVS;
import oOOO0O0O.OoooO0.C0695Oooo00O;
import oOOO0O0O.OoooO0.C0738o00oO0o;
import oOOO0O0O.o0O000Oo.C3579OooO0Oo;
import oOOO0O0O.o0O000Oo.OooO0OO;
import oOOO0O0O.o0O000Oo.SJowARcXwM;
import oOOO0O0O.o0O000Oo.Wja3o2vx62;
import oOOO0O0O.o0oOoOoo.C5634OooOO0;

/* renamed from: oOOO0O0O.OooOooo.OooOo0  reason: case insensitive filesystem */
public final class C0521OooOo0 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0521OooOo0(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Object obj;
        switch (this.o0000OO0) {
            case 0:
                OooOo oooOo = (OooOo) this.o0000OO;
                oooOo.cWbN6pumKk.setSelection(i);
                if (oooOo.cWbN6pumKk.getOnItemClickListener() != null) {
                    oooOo.cWbN6pumKk.performItemClick(view, i, oooOo.R7N8DF4OVS.getItemId(i));
                }
                oooOo.dismiss();
                return;
            case 1:
                C0695Oooo00O oooo00O = (C0695Oooo00O) this.o0000OO;
                oooo00O.o0000OoO.setSelection(i);
                if (oooo00O.o0000OoO.getOnItemClickListener() != null) {
                    oooo00O.o0000OoO.performItemClick(view, i, oooo00O.o0000Oo.getItemId(i));
                }
                oooo00O.dismiss();
                return;
            case 2:
                if (adapterView.getAdapter() instanceof Wja3o2vx62) {
                    BoxAuthentication$BoxAuthenticationInfo HISPj7KHQ7 = ((Wja3o2vx62) adapterView.getAdapter()).getItem(i);
                    boolean z = HISPj7KHQ7 instanceof AuthenticatedAccountsAdapter$DifferentAuthenticationInfo;
                    C3579OooO0Oo oooO0Oo = (C3579OooO0Oo) this.o0000OO;
                    if (z) {
                        if (oooO0Oo.getActivity() instanceof OooO0OO) {
                            OAuthActivity oAuthActivity = (OAuthActivity) ((OooO0OO) oooO0Oo.getActivity());
                            if (oAuthActivity.getFragmentManager().findFragmentByTag("choose_auth") != null) {
                                oAuthActivity.getFragmentManager().popBackStack();
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (oooO0Oo.getActivity() instanceof OooO0OO) {
                        OAuthActivity oAuthActivity2 = (OAuthActivity) ((OooO0OO) oooO0Oo.getActivity());
                        oAuthActivity2.getClass();
                        if (HISPj7KHQ7 != null) {
                            SJowARcXwM.DxDJysLV5r().BsUTWEAMAI(HISPj7KHQ7, oAuthActivity2);
                            oAuthActivity2.runOnUiThread(new R7N8DF4OVS(oAuthActivity2, 18, HISPj7KHQ7, false));
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            default:
                View view2 = null;
                C5634OooOO0 oooOO0 = (C5634OooOO0) this.o0000OO;
                if (i < 0) {
                    C0738o00oO0o HISPj7KHQ72 = oooOO0.modalListPopup;
                    obj = !HISPj7KHQ72.o0000Oo0.isShowing() ? null : HISPj7KHQ72.o0000OO0.getSelectedItem();
                } else {
                    obj = oooOO0.getAdapter().getItem(i);
                }
                C5634OooOO0.Wja3o2vx62(oooOO0, obj);
                AdapterView.OnItemClickListener onItemClickListener = oooOO0.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        C0738o00oO0o HISPj7KHQ73 = oooOO0.modalListPopup;
                        if (HISPj7KHQ73.o0000Oo0.isShowing()) {
                            view2 = HISPj7KHQ73.o0000OO0.getSelectedView();
                        }
                        view = view2;
                        C0738o00oO0o HISPj7KHQ74 = oooOO0.modalListPopup;
                        i = !HISPj7KHQ74.o0000Oo0.isShowing() ? -1 : HISPj7KHQ74.o0000OO0.getSelectedItemPosition();
                        C0738o00oO0o HISPj7KHQ75 = oooOO0.modalListPopup;
                        j = !HISPj7KHQ75.o0000Oo0.isShowing() ? Long.MIN_VALUE : HISPj7KHQ75.o0000OO0.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(oooOO0.modalListPopup.o0000OO0, view, i, j);
                }
                oooOO0.modalListPopup.dismiss();
                return;
        }
    }
}
