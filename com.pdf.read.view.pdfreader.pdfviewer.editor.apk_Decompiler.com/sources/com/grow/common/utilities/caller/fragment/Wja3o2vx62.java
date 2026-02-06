package com.grow.common.utilities.caller.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.util.ArrayList;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0o0OoO.C6306DxDJysLV5r;
import oOOO0O0O.o0o0OoOO.C6319cWbN6pumKk;
import oOOO0O0O.o0oooo0O.C7136eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Wja3o2vx62 extends C7136eyd3OXAZgV {
    private C6319cWbN6pumKk binding;
    /* access modifiers changed from: private */
    @Nullable
    public C6306DxDJysLV5r documentAdapter;
    /* access modifiers changed from: private */
    @NotNull
    public ArrayList<MasterDocsEntity> documentList = new ArrayList<>();

    public final void R7N8DF4OVS() {
        if (this.documentList.isEmpty()) {
            C6319cWbN6pumKk cwbn6pumkk = this.binding;
            if (cwbn6pumkk != null) {
                ConstraintLayout constraintLayout = cwbn6pumkk.HISPj7KHQ7;
                C8255OooO0o0.OooOO0o(constraintLayout, "clNoDataFound");
                constraintLayout.setVisibility(0);
                C6319cWbN6pumKk cwbn6pumkk2 = this.binding;
                if (cwbn6pumkk2 != null) {
                    RecyclerView recyclerView = cwbn6pumkk2.Wja3o2vx62;
                    C8255OooO0o0.OooOO0o(recyclerView, "rvDocument");
                    recyclerView.setVisibility(8);
                    return;
                }
                C8255OooO0o0.Ooooo00("binding");
                throw null;
            }
            C8255OooO0o0.Ooooo00("binding");
            throw null;
        }
        C6319cWbN6pumKk cwbn6pumkk3 = this.binding;
        if (cwbn6pumkk3 != null) {
            ConstraintLayout constraintLayout2 = cwbn6pumkk3.HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(constraintLayout2, "clNoDataFound");
            constraintLayout2.setVisibility(8);
            C6319cWbN6pumKk cwbn6pumkk4 = this.binding;
            if (cwbn6pumkk4 != null) {
                RecyclerView recyclerView2 = cwbn6pumkk4.Wja3o2vx62;
                C8255OooO0o0.OooOO0o(recyclerView2, "rvDocument");
                recyclerView2.setVisibility(0);
                return;
            }
            C8255OooO0o0.Ooooo00("binding");
            throw null;
        }
        C8255OooO0o0.Ooooo00("binding");
        throw null;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C8255OooO0o0.OooOOO0(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_whatsapp_recovery, viewGroup, false);
        int i = R.id.clNoDataFound;
        ConstraintLayout constraintLayout = (ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.clNoDataFound, inflate);
        if (constraintLayout != null) {
            i = R.id.imgNoItems;
            if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgNoItems, inflate)) != null) {
                i = R.id.rvDocument;
                RecyclerView recyclerView = (RecyclerView) HISPj7KHQ7.OooOO0o(R.id.rvDocument, inflate);
                if (recyclerView != null) {
                    i = R.id.tvDescription;
                    if (((TextView) HISPj7KHQ7.OooOO0o(R.id.tvDescription, inflate)) != null) {
                        i = R.id.tvTitle;
                        if (((TextView) HISPj7KHQ7.OooOO0o(R.id.tvTitle, inflate)) != null) {
                            C6319cWbN6pumKk cwbn6pumkk = new C6319cWbN6pumKk((NestedScrollView) inflate, constraintLayout, recyclerView);
                            this.binding = cwbn6pumkk;
                            NestedScrollView HISPj7KHQ7 = cwbn6pumkk.HISPj7KHQ7();
                            C8255OooO0o0.OooOO0o(HISPj7KHQ7, "getRoot(...)");
                            return HISPj7KHQ7;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        C8255OooO0o0.OooOOO0(view, "view");
        super.onViewCreated(view, bundle);
        C6319cWbN6pumKk cwbn6pumkk = this.binding;
        if (cwbn6pumkk != null) {
            requireContext();
            cwbn6pumkk.Wja3o2vx62.setLayoutManager(new LinearLayoutManager(1, false));
            C6306DxDJysLV5r dxDJysLV5r = new C6306DxDJysLV5r(getContext(), this.documentList, new eyd3OXAZgV(this, 7));
            this.documentAdapter = dxDJysLV5r;
            C6319cWbN6pumKk cwbn6pumkk2 = this.binding;
            if (cwbn6pumkk2 != null) {
                cwbn6pumkk2.Wja3o2vx62.setAdapter(dxDJysLV5r);
                R7N8DF4OVS();
                kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new DocumentFragment$loadRecentFiles$1(this, (C9872eyd3OXAZgV<? super DocumentFragment$loadRecentFiles$1>) null), 3);
                return;
            }
            C8255OooO0o0.Ooooo00("binding");
            throw null;
        }
        C8255OooO0o0.Ooooo00("binding");
        throw null;
    }
}
