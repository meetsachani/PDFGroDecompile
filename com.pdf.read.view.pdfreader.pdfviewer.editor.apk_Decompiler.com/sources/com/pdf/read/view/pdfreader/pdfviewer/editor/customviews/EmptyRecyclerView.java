package com.pdf.read.view.pdfreader.pdfviewer.editor.customviews;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.OooO0OO;
import androidx.recyclerview.widget.RecyclerView;
import oOOO0O0O.o00OoO.C2421OoooO0;
import oOOO0O0O.o00OoO.C2427OoooOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EmptyRecyclerView extends RecyclerView {
    @NotNull
    private static final String TAG = "hiwhitley";
    public static final /* synthetic */ int o0000OO0 = 0;
    @Nullable
    private View emptyView;
    @NotNull
    private final C2427OoooOo0 observer = new C2421OoooO0(this, 4);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EmptyRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    public final void HISPj7KHQ7() {
        if (this.emptyView != null && getAdapter() != null) {
            OooO0OO adapter = getAdapter();
            C8255OooO0o0.OooOO0(adapter);
            int i = 0;
            boolean z = adapter.getItemCount() == 0;
            View view = this.emptyView;
            C8255OooO0o0.OooOO0(view);
            view.setVisibility(z ? 0 : 8);
            if (z) {
                i = 8;
            }
            setVisibility(i);
        }
    }

    public void setAdapter(@Nullable OooO0OO oooO0OO) {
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

    public final void setEmptyView(@Nullable View view) {
        this.emptyView = view;
        HISPj7KHQ7();
    }
}
