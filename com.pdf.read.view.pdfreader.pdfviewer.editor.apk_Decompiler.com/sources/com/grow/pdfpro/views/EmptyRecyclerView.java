package com.grow.pdfpro.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.OooO0OO;
import androidx.recyclerview.widget.RecyclerView;
import oOOO0O0O.o00OoO.C2421OoooO0;
import oOOO0O0O.o00OoO.C2427OoooOo0;

public class EmptyRecyclerView extends RecyclerView {
    private View emptyView;
    private final C2427OoooOo0 observer = new C2421OoooO0(this, 3);

    public EmptyRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void HISPj7KHQ7() {
        if (this.emptyView != null && getAdapter() != null) {
            int i = 0;
            boolean z = getAdapter().getItemCount() == 0;
            this.emptyView.setVisibility(z ? 0 : 8);
            if (z) {
                i = 8;
            }
            setVisibility(i);
        }
    }

    public void setAdapter(OooO0OO oooO0OO) {
        OooO0OO adapter = getAdapter();
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(this.observer);
        }
        super.setAdapter(oooO0OO);
        if (oooO0OO != null) {
            oooO0OO.registerAdapterDataObserver(this.observer);
        }
        HISPj7KHQ7();
    }

    public void setEmptyView(View view) {
        this.emptyView = view;
        HISPj7KHQ7();
    }
}
