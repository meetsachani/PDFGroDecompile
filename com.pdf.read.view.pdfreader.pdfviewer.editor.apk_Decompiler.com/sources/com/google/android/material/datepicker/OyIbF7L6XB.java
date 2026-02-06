package com.google.android.material.datepicker;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;

public final class OyIbF7L6XB extends RecyclerView.OnScrollListener {
    public final /* synthetic */ OooO0o HISPj7KHQ7;
    public final /* synthetic */ MaterialButton Wja3o2vx62;
    public final /* synthetic */ MaterialCalendar eyd3OXAZgV;

    public OyIbF7L6XB(MaterialCalendar materialCalendar, OooO0o oooO0o, MaterialButton materialButton) {
        this.eyd3OXAZgV = materialCalendar;
        this.HISPj7KHQ7 = oooO0o;
        this.Wja3o2vx62 = materialButton;
    }

    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        if (i == 0) {
            recyclerView.announceForAccessibility(this.Wja3o2vx62.getText());
        }
    }

    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        MaterialCalendar materialCalendar = this.eyd3OXAZgV;
        int findFirstVisibleItemPosition = i < 0 ? materialCalendar.OooO0oO().findFirstVisibleItemPosition() : materialCalendar.OooO0oO().findLastVisibleItemPosition();
        OooO0o oooO0o = this.HISPj7KHQ7;
        materialCalendar.current = oooO0o.Wja3o2vx62(findFirstVisibleItemPosition);
        this.Wja3o2vx62.setText(oooO0o.Wja3o2vx62(findFirstVisibleItemPosition).OyIbF7L6XB());
    }
}
