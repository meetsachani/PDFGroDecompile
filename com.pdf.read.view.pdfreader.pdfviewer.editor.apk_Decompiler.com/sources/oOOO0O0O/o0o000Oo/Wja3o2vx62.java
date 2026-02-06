package oOOO0O0O.o0O000Oo;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.box.androidsdk.content.auth.AuthenticatedAccountsAdapter$DifferentAuthenticationInfo;
import com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo;
import com.box.androidsdk.content.models.BoxUser;
import com.box.androidsdk.content.utils.HISPj7KHQ7;
import com.box.androidsdk.content.views.OfflineAvatarController;
import java.util.ArrayList;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000o.C3585OooO0oO;

public final class Wja3o2vx62 extends ArrayAdapter {
    private OfflineAvatarController a;

    public Wja3o2vx62(Activity activity, ArrayList arrayList) {
        super(activity, 2131492905, arrayList);
        this.a = new OfflineAvatarController(activity);
    }

    /* renamed from: HISPj7KHQ7 */
    public final BoxAuthentication$BoxAuthenticationInfo getItem(int i) {
        return i == getCount() + -1 ? new AuthenticatedAccountsAdapter$DifferentAuthenticationInfo() : (BoxAuthentication$BoxAuthenticationInfo) super.getItem(i);
    }

    public final int getCount() {
        return super.getCount() + 1;
    }

    public final int getItemViewType(int i) {
        if (i == getCount() - 1) {
            return 2;
        }
        return super.getItemViewType(i);
    }

    /* JADX WARNING: type inference failed for: r5v6, types: [java.lang.Object, oOOO0O0O.o0O000Oo.HISPj7KHQ7] */
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (getItemViewType(i) == 2) {
            return LayoutInflater.from(getContext()).inflate(2131492906, viewGroup, false);
        }
        View inflate = LayoutInflater.from(getContext()).inflate(2131492905, viewGroup, false);
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) inflate.getTag();
        HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        if (hISPj7KHQ7 == null) {
            ? obj = new Object();
            obj.HISPj7KHQ7 = (TextView) inflate.findViewById(2131296350);
            obj.Wja3o2vx62 = (TextView) inflate.findViewById(2131296348);
            C2371HISPj7KHQ7.OooOOo(inflate.findViewById(2131296349));
            inflate.setTag(obj);
            hISPj7KHQ72 = obj;
        }
        BoxAuthentication$BoxAuthenticationInfo HISPj7KHQ7 = getItem(i);
        if (HISPj7KHQ7 == null || HISPj7KHQ7.g() == null) {
            if (HISPj7KHQ7 != null) {
                HISPj7KHQ7.j();
                C3585OooO0oO.cWbN6pumKk();
            }
            return inflate;
        }
        boolean z = !HISPj7KHQ7.BsUTWEAMAI(HISPj7KHQ7.g().a());
        BoxUser g = HISPj7KHQ7.g();
        hISPj7KHQ72.HISPj7KHQ7.setText(z ? g.a() : g.d());
        if (z) {
            hISPj7KHQ72.Wja3o2vx62.setText(HISPj7KHQ7.g().d());
        }
        HISPj7KHQ7.g();
        throw null;
    }

    public final int getViewTypeCount() {
        return 2;
    }
}
