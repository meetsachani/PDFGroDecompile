package oOOO0O0O.o0O000Oo;

import android.app.Fragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import com.box.androidsdk.content.auth.BoxAuthentication$BoxAuthenticationInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.OooOooo.C0521OooOo0;

/* renamed from: oOOO0O0O.o0O000Oo.OooO0Oo  reason: case insensitive filesystem */
public final class C3579OooO0Oo extends Fragment {
    private ListView a;

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ArrayList arrayList;
        if (getArguments() == null || getArguments().getCharSequenceArrayList("boxAuthenticationInfos") == null) {
            ConcurrentHashMap OooO0o0 = SJowARcXwM.DxDJysLV5r().OooO0o0(getActivity());
            if (OooO0o0 != null) {
                arrayList = new ArrayList(OooO0o0.size());
                for (String str : OooO0o0.keySet()) {
                    arrayList.add(OooO0o0.get(str));
                }
            } else {
                arrayList = null;
            }
        } else {
            ArrayList<CharSequence> charSequenceArrayList = getArguments().getCharSequenceArrayList("boxAuthenticationInfos");
            arrayList = new ArrayList(charSequenceArrayList.size());
            Iterator<CharSequence> it2 = charSequenceArrayList.iterator();
            while (it2.hasNext()) {
                BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo = new BoxAuthentication$BoxAuthenticationInfo();
                boxAuthentication$BoxAuthenticationInfo.e(it2.next().toString());
                arrayList.add(boxAuthentication$BoxAuthenticationInfo);
            }
        }
        View inflate = layoutInflater.inflate(2131492904, (ViewGroup) null);
        ListView listView = (ListView) inflate.findViewById(2131296353);
        this.a = listView;
        if (arrayList == null) {
            getActivity().getFragmentManager().beginTransaction().remove(this).commit();
        } else {
            listView.setAdapter(new Wja3o2vx62(getActivity(), arrayList));
            this.a.setOnItemClickListener(new C0521OooOo0(this, 2));
        }
        return inflate;
    }
}
