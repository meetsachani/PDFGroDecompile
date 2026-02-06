package oOOO0O0O.OoooO00;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;

public final class SJowARcXwM extends BaseAdapter {
    private int mExpandedIndex = -1;
    public final /* synthetic */ OyIbF7L6XB o0000OO0;

    public SJowARcXwM(OyIbF7L6XB oyIbF7L6XB) {
        this.o0000OO0 = oyIbF7L6XB;
        HISPj7KHQ7();
    }

    public final void HISPj7KHQ7() {
        OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
        OooO0o OooO0o = oyIbF7L6XB.o0000OOO.OooO0o();
        if (OooO0o != null) {
            ArrayList OooO0oO = oyIbF7L6XB.o0000OOO.OooO0oO();
            int size = OooO0oO.size();
            for (int i = 0; i < size; i++) {
                if (((OooO0o) OooO0oO.get(i)) == OooO0o) {
                    this.mExpandedIndex = i;
                    return;
                }
            }
        }
        this.mExpandedIndex = -1;
    }

    /* renamed from: Wja3o2vx62 */
    public final OooO0o getItem(int i) {
        OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
        ArrayList OooO0oO = oyIbF7L6XB.o0000OOO.OooO0oO();
        oyIbF7L6XB.getClass();
        int i2 = this.mExpandedIndex;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (OooO0o) OooO0oO.get(i);
    }

    public final int getCount() {
        OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
        int size = oyIbF7L6XB.o0000OOO.OooO0oO().size();
        oyIbF7L6XB.getClass();
        return this.mExpandedIndex < 0 ? size : size - 1;
    }

    public final long getItemId(int i) {
        return (long) i;
    }

    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.o0000OO0.o0000OO.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((C0751OooOOo0) view).eyd3OXAZgV(getItem(i));
        return view;
    }

    public final void notifyDataSetChanged() {
        HISPj7KHQ7();
        super.notifyDataSetChanged();
    }
}
