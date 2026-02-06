package oOOO0O0O.OooOoo;

import android.content.Context;
import android.supportv1.v4.util.SimpleArrayMap;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.util.ArrayList;
import oOOO0O0O.OooOooO.C0496OyIbF7L6XB;
import oOOO0O0O.OooOooO.C0499Wja3o2vx62;
import oOOO0O0O.OooOooO.C0500cWbN6pumKk;
import oOOO0O0O.OooOooO.OooO;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

/* renamed from: oOOO0O0O.OooOoo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C0482R7N8DF4OVS implements C0483Wja3o2vx62 {
    public final ActionMode.Callback DxDJysLV5r;
    public final ArrayList HISPj7KHQ7 = new ArrayList();
    public final Context Wja3o2vx62;
    public final SimpleArrayMap eyd3OXAZgV = new SimpleArrayMap();

    public C0482R7N8DF4OVS(Context context, ActionMode.Callback callback) {
        this.Wja3o2vx62 = context;
        this.DxDJysLV5r = callback;
    }

    public final cWbN6pumKk BsUTWEAMAI(C0484eyd3OXAZgV eyd3oxazgv) {
        ArrayList arrayList = this.HISPj7KHQ7;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) arrayList.get(i);
            if (cwbn6pumkk != null && cwbn6pumkk.Wja3o2vx62 == eyd3oxazgv) {
                return cwbn6pumkk;
            }
        }
        cWbN6pumKk cwbn6pumkk2 = new cWbN6pumKk(this.Wja3o2vx62, eyd3oxazgv);
        arrayList.add(cwbn6pumkk2);
        return cwbn6pumkk2;
    }

    public final void DxDJysLV5r(C0484eyd3OXAZgV eyd3oxazgv) {
        this.DxDJysLV5r.onDestroyActionMode(BsUTWEAMAI(eyd3oxazgv));
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.OooOooO.Wja3o2vx62, android.view.MenuItem] */
    public final boolean HISPj7KHQ7(C0484eyd3OXAZgV eyd3oxazgv, MenuItem menuItem) {
        return this.DxDJysLV5r.onActionItemClicked(BsUTWEAMAI(eyd3oxazgv), new C0499Wja3o2vx62(this.Wja3o2vx62, (C0496OyIbF7L6XB) menuItem));
    }

    public final Menu R7N8DF4OVS(Menu menu) {
        Menu menu2 = (Menu) this.eyd3OXAZgV.get(menu);
        if (menu2 != null) {
            return menu2;
        }
        OooO o0ooOO0 = C8259OooOO0O.o0ooOO0(this.Wja3o2vx62, (C0500cWbN6pumKk) menu);
        this.eyd3OXAZgV.put(menu, o0ooOO0);
        return o0ooOO0;
    }

    public final boolean Wja3o2vx62(C0479BsUTWEAMAI bsUTWEAMAI, Menu menu) {
        return this.DxDJysLV5r.onCreateActionMode(BsUTWEAMAI(bsUTWEAMAI), R7N8DF4OVS(menu));
    }

    public final boolean eyd3OXAZgV(C0484eyd3OXAZgV eyd3oxazgv, Menu menu) {
        return this.DxDJysLV5r.onPrepareActionMode(BsUTWEAMAI(eyd3oxazgv), R7N8DF4OVS(menu));
    }
}
