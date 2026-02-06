package oOOO0O0O.Oooo0o0;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* renamed from: oOOO0O0O.Oooo0o0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C0651eyd3OXAZgV implements AdapterView.OnItemClickListener {
    public final /* synthetic */ C0617DxDJysLV5r o0000OO;
    public final /* synthetic */ C0647R7N8DF4OVS o0000OO0;

    public C0651eyd3OXAZgV(C0617DxDJysLV5r dxDJysLV5r, C0647R7N8DF4OVS r7n8df4ovs) {
        this.o0000OO = dxDJysLV5r;
        this.o0000OO0 = r7n8df4ovs;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        C0617DxDJysLV5r dxDJysLV5r = this.o0000OO;
        DialogInterface.OnClickListener onClickListener = dxDJysLV5r.OooO0OO;
        C0647R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        onClickListener.onClick(r7n8df4ovs.HISPj7KHQ7, i);
        if (!dxDJysLV5r.OooO0o0) {
            r7n8df4ovs.HISPj7KHQ7.dismiss();
        }
    }
}
