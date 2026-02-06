package oOOO0O0O.OooOO0;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.OooOo0.C0450Wja3o2vx62;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;

public final class OooOo implements Runnable {
    public final /* synthetic */ Map o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ ArrayList o0000OOO;

    public /* synthetic */ OooOo(ArrayList arrayList, C0450Wja3o2vx62 wja3o2vx62, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = arrayList;
        this.o0000OO = wja3o2vx62;
    }

    public final void run() {
        String str;
        Map map = this.o0000OO;
        int i = 0;
        ArrayList arrayList = this.o0000OOO;
        switch (this.o0000OO0) {
            case 0:
                int size = arrayList.size();
                while (i < size) {
                    View view = (View) arrayList.get(i);
                    int i2 = C0456R7N8DF4OVS.HISPj7KHQ7;
                    String transitionName = view.getTransitionName();
                    if (transitionName != null) {
                        Iterator it2 = map.entrySet().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                Map.Entry entry = (Map.Entry) it2.next();
                                if (transitionName.equals(entry.getValue())) {
                                    str = (String) entry.getKey();
                                }
                            } else {
                                str = null;
                            }
                        }
                        view.setTransitionName(str);
                    }
                    i++;
                }
                return;
            default:
                int size2 = arrayList.size();
                while (i < size2) {
                    View view2 = (View) arrayList.get(i);
                    int i3 = C0456R7N8DF4OVS.HISPj7KHQ7;
                    view2.setTransitionName((String) map.get(view2.getTransitionName()));
                    i++;
                }
                return;
        }
    }
}
