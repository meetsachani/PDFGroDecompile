package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00OoO.C2410Oooo0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oOoOOo.C6384eyd3OXAZgV;
import oOOO0O0O.o0oOoo.C6411R7N8DF4OVS;
import oOOO0O0O.o0oOoo0O.C6424Wja3o2vx62;
import oOOO0O0O.o0oo00o.C6468eyd3OXAZgV;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.o0oooOo.C7032DxDJysLV5r;
import oOOO0O0O.o0oooOo.C7033HISPj7KHQ7;
import oOOO0O0O.o0oooOoO.C7051OooOOO;
import oOOO0O0O.o0oooOoO.C7052OooOOO0;
import oOOO0O0O.o0oooOoO.C7053OooOOOO;
import oOOO0O0O.o0oooo00.C7123OooOOOO;
import oOOO0O0O.o0oooooo.C7164OooOOO0;
import oOOO0O0O.oO000O0O.OooO;
import oOOO0O0O.oO000Ooo.SJowARcXwM;
import oOOO0O0O.oO0Ooooo.C8065Wja3o2vx62;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MergeReorderActivity extends ParentBaseActivity implements C6411R7N8DF4OVS, View.OnClickListener {
    public static final /* synthetic */ int o0000OOO = 0;
    @Nullable
    private C7123OooOOOO adapter;
    @NotNull
    private ArrayList<MasterDocsEntity> arrayList = new ArrayList<>();
    @NotNull
    private final C8218SJowARcXwM binding$delegate = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.NONE, new C6468eyd3OXAZgV(this, 3));

    public static final void OooO0o0(MergeReorderActivity mergeReorderActivity, int i) {
        ArrayList<MasterDocsEntity> arrayListMerge;
        mergeReorderActivity.arrayList.remove(i);
        C7123OooOOOO oooOOOO = mergeReorderActivity.adapter;
        if (oooOOOO != null) {
            oooOOOO.notifyItemRemoved(i);
        }
        C6384eyd3OXAZgV instance = C6384eyd3OXAZgV.getInstance();
        if (instance != null) {
            instance.setMergePdfList(mergeReorderActivity.arrayList);
        }
        mergeReorderActivity.OooO0oo();
        C6384eyd3OXAZgV instance2 = C6384eyd3OXAZgV.getInstance();
        if (instance2 != null && (arrayListMerge = instance2.getArrayListMerge()) != null && arrayListMerge.isEmpty()) {
            mergeReorderActivity.finish();
        }
    }

    public final SJowARcXwM OooO0o() {
        return (SJowARcXwM) this.binding$delegate.getValue();
    }

    public final void OooO0oO() {
        OooO oooO = new OooO(this, new C7051OooOOO(this, 1));
        String string = getString(R.string.quit_merging);
        C8255OooO0o0.OooOO0o(string, "getString(...)");
        String string2 = getString(R.string.quit_merging_des);
        C8255OooO0o0.OooOO0o(string2, "getString(...)");
        String string3 = getString(R.string.sodk_editor_yes);
        C8255OooO0o0.OooOO0o(string3, "getString(...)");
        String string4 = getString(R.string.zui_button_label_no);
        C8255OooO0o0.OooOO0o(string4, "getString(...)");
        oooO.OooO(string, string2, string3, string4);
        oooO.show();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r0 = r0.getArrayListMerge();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0oo() {
        /*
            r5 = this;
            oOOO0O0O.o0oOoOOo.eyd3OXAZgV r0 = oOOO0O0O.o0oOoOOo.C6384eyd3OXAZgV.getInstance()
            r1 = 0
            if (r0 == 0) goto L_0x0012
            java.util.ArrayList r0 = r0.getArrayListMerge()
            if (r0 == 0) goto L_0x0012
            int r0 = r0.size()
            goto L_0x0013
        L_0x0012:
            r0 = r1
        L_0x0013:
            oOOO0O0O.oO000Ooo.SJowARcXwM r2 = r5.OooO0o()
            androidx.appcompat.widget.AppCompatTextView r2 = r2.cWbN6pumKk
            java.lang.String r3 = java.lang.String.valueOf(r0)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r4 = 2131952737(0x7f130461, float:1.9541925E38)
            java.lang.String r3 = r5.getString(r4, r3)
            r2.setText(r3)
            r3 = 2
            if (r0 < r3) goto L_0x002f
            r1 = 1
        L_0x002f:
            r2.setEnabled(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.activities.MergeReorderActivity.OooO0oo():void");
    }

    public void onClick(@Nullable View view) {
        Integer valueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (valueOf != null && valueOf.intValue() == R.id.btnBack) {
            C8065Wja3o2vx62.Wja3o2vx62(view);
            finish();
        }
    }

    public final void onCreate(Bundle bundle) {
        Collection collection;
        super.onCreate(bundle);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(R.string.screen_reorder_merge_pdf, this);
        StatusbarColorUpdate(getColor(R.color.app_background_color));
        setContentView((View) OooO0o().HISPj7KHQ7());
        C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), (LifecycleOwner) null, new C7052OooOOO0(this, 0), 3);
        C7164OooOOO0 oooOOO0 = OooO0o().R7N8DF4OVS;
        AppCompatTextView appCompatTextView = oooOOO0.HISPj7KHQ7;
        C8255OooO0o0.OooOO0o(appCompatTextView, "btnAddMore");
        com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(appCompatTextView);
        oooOOO0.Wja3o2vx62.setOnClickListener(this);
        AppCompatTextView appCompatTextView2 = oooOOO0.HISPj7KHQ7;
        C8255OooO0o0.OooOO0o(appCompatTextView2, "btnAddMore");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView2, new C7052OooOOO0(this, 2));
        oooOOO0.cWbN6pumKk.setText(getResources().getString(R.string.merge_pdf));
        AppCompatImageView appCompatImageView = oooOOO0.eyd3OXAZgV;
        C8255OooO0o0.OooOO0o(appCompatImageView, "btnSearch");
        com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(appCompatImageView);
        C6384eyd3OXAZgV instance = C6384eyd3OXAZgV.getInstance();
        if (instance == null || (collection = instance.getArrayListMerge()) == null) {
            collection = EmptyList.INSTANCE;
        }
        ArrayList<MasterDocsEntity> arrayList2 = new ArrayList<>(collection);
        this.arrayList = arrayList2;
        this.adapter = new C7123OooOOOO(this, this, arrayList2, new C3471R7N8DF4OVS(this, 3));
        RecyclerView recyclerView = OooO0o().eyd3OXAZgV;
        recyclerView.setHasFixedSize(false);
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(this.adapter);
        C7123OooOOOO oooOOOO = this.adapter;
        if (oooOOOO != null) {
            new C2410Oooo0(new C6424Wja3o2vx62(oooOOOO)).R7N8DF4OVS(OooO0o().eyd3OXAZgV);
        }
        AppCompatTextView appCompatTextView3 = OooO0o().cWbN6pumKk;
        appCompatTextView3.setEnabled(true);
        appCompatTextView3.setTextColor(Wja3o2vx62.getColor(this, R.color.white));
        OooO0oo();
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView3, new C7052OooOOO0(this, 4));
        if (C7032DxDJysLV5r.instance == null) {
            C7032DxDJysLV5r.instance = new C7032DxDJysLV5r(this);
        }
        C7032DxDJysLV5r HISPj7KHQ7 = C7032DxDJysLV5r.instance;
        C8255OooO0o0.OooOO0(HISPj7KHQ7);
        if (HISPj7KHQ7.eyd3OXAZgV(C7033HISPj7KHQ7.Wja3o2vx62())) {
            OooO0o().BsUTWEAMAI.setVisibility(8);
        }
        AppCompatImageView appCompatImageView2 = OooO0o().DxDJysLV5r;
        C8255OooO0o0.OooOO0o(appCompatImageView2, "tipsCloseIv");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView2, new C7052OooOOO0(this, 3));
        AdsControlModel HISPj7KHQ72 = eyd3OXAZgV.HISPj7KHQ7();
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO(this, C3607eyd3OXAZgV.OooOo0o(R.string.screen_reorder_merge_pdf, this), HISPj7KHQ72.getType().getSmallType(), HISPj7KHQ72.getControl().getMergePdfReorderScreen().getNativeBannerEnabled(), AdsLocalExtKt.Wja3o2vx62(this, HISPj7KHQ72.getType().getSmallType(), (String) null, 6), OooO0o().Wja3o2vx62, false, new C7053OooOOOO(1), new C7053OooOOOO(2), 1808);
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        C8255OooO0o0.OooOOO0(menuItem, "item");
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        OooO0oO();
        return true;
    }

    public final void onResume() {
        super.onResume();
        if (PreferenceHolder.INSTANCE.isSubscribed(this)) {
            FrameLayout frameLayout = OooO0o().Wja3o2vx62;
            C8255OooO0o0.OooOO0o(frameLayout, "flNative");
            if (frameLayout.getVisibility() == 0) {
                FrameLayout frameLayout2 = OooO0o().Wja3o2vx62;
                C8255OooO0o0.OooOO0o(frameLayout2, "flNative");
                com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(frameLayout2);
            }
        }
    }
}
