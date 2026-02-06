package oOOO0O0O.o0oooo00;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import oOOO0O0O.o00OoO.C2409Oooo;
import oOOO0O0O.o00OoO.C2439OyIbF7L6XB;
import oOOO0O0O.o0oooooo.C7179OooOoo0;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000oOo.C7245R7N8DF4OVS;
import oOOO0O0O.oO0Ooo0O.C8006Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oooo00.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C7124OyIbF7L6XB extends C2409Oooo {
    /* access modifiers changed from: private */
    @NotNull
    public final C7245R7N8DF4OVS DocumentDataUpdater;
    /* access modifiers changed from: private */
    public final int actName = R.string.activity_home;
    private boolean isScrolling;
    /* access modifiers changed from: private */
    @Nullable
    public final C8006Wja3o2vx62 listener;
    /* access modifiers changed from: private */
    @NotNull
    public final Activity mActivity;
    /* access modifiers changed from: private */
    @NotNull
    public final cWbN6pumKk permissionManager;

    public C7124OyIbF7L6XB(cWbN6pumKk cwbn6pumkk, Activity activity, C7245R7N8DF4OVS r7n8df4ovs, C8006Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "permissionManager");
        C8255OooO0o0.OooOOO0(activity, "mActivity");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "DocumentDataUpdater");
        this.permissionManager = cwbn6pumkk;
        this.mActivity = activity;
        this.DocumentDataUpdater = r7n8df4ovs;
        this.listener = wja3o2vx62;
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C7126SJowARcXwM sJowARcXwM = (C7126SJowARcXwM) oooOO0o;
        C8255OooO0o0.OooOOO0(sJowARcXwM, "holder");
        C2439OyIbF7L6XB oyIbF7L6XB = this.HISPj7KHQ7;
        MasterDocsEntity masterDocsEntity = (MasterDocsEntity) oyIbF7L6XB.Wja3o2vx62().get(i);
        if (masterDocsEntity != null) {
            sJowARcXwM.HISPj7KHQ7(i, masterDocsEntity);
            if (this.isScrolling) {
                AnimationUtils.loadAnimation(sJowARcXwM.itemView.getContext(), i == oyIbF7L6XB.Wja3o2vx62().size() + -1 ? R.anim.item_bounce_animation : R.anim.item_scroll_animation);
            }
        }
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        return new C7126SJowARcXwM(this, C7179OooOoo0.eyd3OXAZgV(LayoutInflater.from(viewGroup.getContext()), viewGroup));
    }
}
