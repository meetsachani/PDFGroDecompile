package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.grow.pdfpro.views.EmptyRecyclerView;
import com.itextpdf.text.pdf.PdfObject;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.di.vm.MasterDataViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oOoO.C6367DxDJysLV5r;
import oOOO0O0O.o0oOoO.C6368HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oo00o.C6468eyd3OXAZgV;
import oOOO0O0O.o0oo00oO.C6470DxDJysLV5r;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.o0oooOoO.C7048OooOO0;
import oOOO0O0O.o0oooOoO.C7050OooOO0o;
import oOOO0O0O.o0oooOoO.C7074OyIbF7L6XB;
import oOOO0O0O.o0oooo00.C7127Wja3o2vx62;
import oOOO0O0O.o0oooooo.C7164OooOOO0;
import oOOO0O0O.oO000Ooo.C7225OooOo0O;
import oOOO0O0O.oO000Ooo.cWbN6pumKk;
import oOOO0O0O.oO0Ooooo.C8065Wja3o2vx62;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MergeChooseFileActivity extends ParentBaseActivity implements View.OnClickListener {
    private static final float ALPHA_DISABLED = 0.9f;
    private static final float ALPHA_ENABLED = 1.0f;
    private static final int PADDING_DEFAULT = 5;
    private static final int REQUIRE_MINIMUM_N_FILES_FOR_MERGING = 2;
    public static final /* synthetic */ int o0000OOO = 0;
    @Nullable
    private C7127Wja3o2vx62 adapter;
    @NotNull
    private ArrayList<MasterDocsEntity> arrayList = new ArrayList<>();
    @NotNull
    private final C8218SJowARcXwM binding$delegate;
    @NotNull
    private final C8218SJowARcXwM documentViewModel$delegate;
    @NotNull
    private ArrayList<MasterDocsEntity> filteredList = new ArrayList<>();
    @Nullable
    private C6470DxDJysLV5r multiDocumentPasswordDialog;

    public MergeChooseFileActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.binding$delegate = HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new C6468eyd3OXAZgV(this, 2));
        this.documentViewModel$delegate = HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new MergeChooseFileActivity$special$$inlined$viewModel$default$1(this, (C9249HISPj7KHQ7) null, (Function0) null, (Function0) null));
    }

    public static Unit OooO0o(MergeChooseFileActivity mergeChooseFileActivity, View view) {
        C6470DxDJysLV5r dxDJysLV5r;
        C8255OooO0o0.OooOOO0(view, "it");
        int i = C8065Wja3o2vx62.HISPj7KHQ7;
        C8065Wja3o2vx62.DxDJysLV5r(view);
        C7127Wja3o2vx62 wja3o2vx62 = mergeChooseFileActivity.adapter;
        if (wja3o2vx62 != null) {
            ArrayList HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7();
            C7048OooOO0 oooOO0 = new C7048OooOO0(mergeChooseFileActivity, 3);
            if (HISPj7KHQ7.size() >= 2) {
                ArrayList arrayList2 = new ArrayList(HISPj7KHQ7);
                if (!arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        MasterDocsEntity masterDocsEntity = (MasterDocsEntity) it2.next();
                        if (masterDocsEntity.isProtected() && masterDocsEntity.getPassword().length() == 0) {
                            C6367DxDJysLV5r dxDJysLV5r2 = new C6367DxDJysLV5r(oooOO0, 2);
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                Object next = it3.next();
                                MasterDocsEntity masterDocsEntity2 = (MasterDocsEntity) next;
                                if (masterDocsEntity2.isProtected() && masterDocsEntity2.getPassword().length() == 0) {
                                    arrayList3.add(next);
                                }
                            }
                            if (arrayList3.isEmpty()) {
                                dxDJysLV5r2.invoke(arrayList2);
                            } else {
                                mergeChooseFileActivity.multiDocumentPasswordDialog = new C6470DxDJysLV5r(mergeChooseFileActivity, new ArrayList(arrayList3), new C2516DxDJysLV5r(21, dxDJysLV5r2, arrayList2), new C6368HISPj7KHQ7(28));
                                if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.eyd3OXAZgV(mergeChooseFileActivity) && (dxDJysLV5r = mergeChooseFileActivity.multiDocumentPasswordDialog) != null) {
                                    dxDJysLV5r.show();
                                }
                            }
                        }
                    }
                }
                oooOO0.invoke(arrayList2);
            } else {
                C8255OooO0o0.OooooO0(mergeChooseFileActivity, R.string.please_chose_more_than_x_file_to_continue, 0);
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0o0(MergeChooseFileActivity mergeChooseFileActivity, ArrayList arrayList2) {
        C8255OooO0o0.OooOOO0(arrayList2, "documents");
        mergeChooseFileActivity.arrayList = arrayList2;
        mergeChooseFileActivity.runOnUiThread(new C6600OooOo00((Object) mergeChooseFileActivity, 9));
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(mergeChooseFileActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new MergeChooseFileActivity$reloadDocuments$2$1(mergeChooseFileActivity, (C9872eyd3OXAZgV<? super MergeChooseFileActivity$reloadDocuments$2$1>) null), 3);
        return Unit.INSTANCE;
    }

    public static void OooO0oO(MergeChooseFileActivity mergeChooseFileActivity) {
        mergeChooseFileActivity.adapter = new C7127Wja3o2vx62(mergeChooseFileActivity, mergeChooseFileActivity.arrayList, new C3471R7N8DF4OVS(mergeChooseFileActivity, 2));
        mergeChooseFileActivity.OooOO0().HISPj7KHQ7.setAdapter(mergeChooseFileActivity.adapter);
    }

    public static final void OooO0oo(MergeChooseFileActivity mergeChooseFileActivity) {
        C7127Wja3o2vx62 wja3o2vx62 = mergeChooseFileActivity.adapter;
        boolean z = false;
        int size = wja3o2vx62 != null ? wja3o2vx62.HISPj7KHQ7().size() : 0;
        if (size > 0) {
            z = true;
        }
        AppCompatTextView appCompatTextView = mergeChooseFileActivity.OooOO0().cWbN6pumKk;
        appCompatTextView.setAlpha(size != 1 ? 1.0f : ALPHA_DISABLED);
        appCompatTextView.setEnabled(z);
        appCompatTextView.setClickable(appCompatTextView.isEnabled());
        appCompatTextView.setFocusable(appCompatTextView.isEnabled());
        appCompatTextView.setTextColor(Wja3o2vx62.getColor(mergeChooseFileActivity, size == 0 ? R.color.onboard_title_color : R.color.white));
        appCompatTextView.setText(size == 0 ? mergeChooseFileActivity.getString(R.string.continue_now_) : mergeChooseFileActivity.getString(R.string.continue_now_x, new Object[]{String.valueOf(size)}));
    }

    public final void OooO(String str) {
        ArrayList<MasterDocsEntity> arrayList2;
        this.filteredList.clear();
        ArrayList<MasterDocsEntity> arrayList3 = this.filteredList;
        if (str.length() == 0) {
            arrayList2 = this.arrayList;
        } else {
            ArrayList<MasterDocsEntity> arrayList4 = this.arrayList;
            ArrayList<MasterDocsEntity> arrayList5 = new ArrayList<>();
            for (T next : arrayList4) {
                String name = ((MasterDocsEntity) next).getName();
                Locale locale = Locale.ROOT;
                String lowerCase = name.toLowerCase(locale);
                C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
                String lowerCase2 = str.toLowerCase(locale);
                C8255OooO0o0.OooOO0o(lowerCase2, "toLowerCase(...)");
                if (OooOO0.o0Oo0oo(lowerCase, lowerCase2, false)) {
                    arrayList5.add(next);
                }
            }
            arrayList2 = arrayList5;
        }
        arrayList3.addAll(arrayList2);
        C7127Wja3o2vx62 wja3o2vx62 = this.adapter;
        if (wja3o2vx62 != null) {
            wja3o2vx62.Wja3o2vx62(this.filteredList);
        }
        boolean z = !this.filteredList.isEmpty();
        cWbN6pumKk OooOO0 = OooOO0();
        if (z) {
            ConstraintLayout constraintLayout = OooOO0.DxDJysLV5r.Wja3o2vx62;
            C8255OooO0o0.OooOO0o(constraintLayout, "layoutNoItems");
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(constraintLayout);
            AppCompatTextView appCompatTextView = OooOO0.cWbN6pumKk;
            C8255OooO0o0.OooOO0o(appCompatTextView, "tvContinue");
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(appCompatTextView);
            return;
        }
        AppCompatTextView appCompatTextView2 = OooOO0.cWbN6pumKk;
        C8255OooO0o0.OooOO0o(appCompatTextView2, "tvContinue");
        com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(appCompatTextView2);
        C7225OooOo0O oooOo0O = OooOO0.DxDJysLV5r;
        oooOo0O.HISPj7KHQ7.setImageResource(R.drawable.image_no_data_found);
        TextView textView = oooOo0O.DxDJysLV5r;
        C8255OooO0o0.OooOO0o(textView, "tvTitle");
        com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(textView);
        TextView textView2 = oooOo0O.eyd3OXAZgV;
        textView2.setText(R.string.no_files);
        textView2.setPadding(5, 5, 5, 5);
        ConstraintLayout constraintLayout2 = oooOo0O.Wja3o2vx62;
        C8255OooO0o0.OooOO0o(constraintLayout2, "layoutNoItems");
        com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(constraintLayout2);
    }

    public final cWbN6pumKk OooOO0() {
        return (cWbN6pumKk) this.binding$delegate.getValue();
    }

    public void onClick(@Nullable View view) {
        Integer valueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (valueOf != null && valueOf.intValue() == R.id.btnBack) {
            C8065Wja3o2vx62.Wja3o2vx62(view);
            getOnBackPressedDispatcher().OyIbF7L6XB();
        } else if (valueOf != null && valueOf.intValue() == R.id.btnSearch) {
            C8065Wja3o2vx62.Wja3o2vx62(view);
            C7164OooOOO0 oooOOO0 = OooOO0().R7N8DF4OVS;
            ConstraintLayout constraintLayout = oooOOO0.DxDJysLV5r;
            C8255OooO0o0.OooOO0o(constraintLayout, "containerSerchview");
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(constraintLayout);
            TextView textView = oooOOO0.cWbN6pumKk;
            C8255OooO0o0.OooOO0o(textView, "tvTitle");
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(textView);
            AppCompatImageView appCompatImageView = oooOOO0.eyd3OXAZgV;
            C8255OooO0o0.OooOO0o(appCompatImageView, "btnSearch");
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(appCompatImageView);
            oooOOO0.BsUTWEAMAI.requestFocus();
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(R.string.screen_merge_pdf, this);
        setContentView((View) OooOO0().HISPj7KHQ7());
        C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), this, new C7048OooOO0(this, 0), 2);
        EmptyRecyclerView emptyRecyclerView = OooOO0().HISPj7KHQ7;
        emptyRecyclerView.setHasFixedSize(true);
        emptyRecyclerView.setLayoutManager(new LinearLayoutManager());
        cWbN6pumKk OooOO0 = OooOO0();
        AppCompatTextView appCompatTextView = OooOO0.cWbN6pumKk;
        C8255OooO0o0.OooOO0o(appCompatTextView, "tvContinue");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView, new C7048OooOO0(this, 2));
        C7164OooOOO0 oooOOO0 = OooOO0.R7N8DF4OVS;
        oooOOO0.Wja3o2vx62.setOnClickListener(this);
        oooOOO0.eyd3OXAZgV.setOnClickListener(this);
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(this), (C9869SJowARcXwM) null, (CoroutineStart) null, new MergeChooseFileActivity$reloadDocuments$1(this, (C9872eyd3OXAZgV<? super MergeChooseFileActivity$reloadDocuments$1>) null), 3);
        ((MasterDataViewModel) this.documentViewModel$delegate.getValue()).DxDJysLV5r(this, PdfObject.TEXT_PDFDOCENCODING, C6378HISPj7KHQ7.Wja3o2vx62(), new C7048OooOO0(this, 1));
        C7164OooOOO0 oooOOO02 = OooOO0().R7N8DF4OVS;
        oooOOO02.BsUTWEAMAI.addTextChangedListener(new C7050OooOO0o(oooOOO02, this));
        ImageView imageView = oooOOO02.R7N8DF4OVS;
        C8255OooO0o0.OooOO0o(imageView, "ivClearSearch");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(imageView, new C7074OyIbF7L6XB(oooOOO02, 1));
        StatusbarColorUpdate(getColor(R.color.app_background_color));
        AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO(this, C3607eyd3OXAZgV.OooOo0o(R.string.screen_merge_pdf, this), HISPj7KHQ7.getType().getSmallType(), HISPj7KHQ7.getControl().getMergePdfScreen().getNativeBannerEnabled(), AdsLocalExtKt.Wja3o2vx62(this, HISPj7KHQ7.getType().getSmallType(), (String) null, 6), OooOO0().eyd3OXAZgV, false, new C6368HISPj7KHQ7(27), new C6368HISPj7KHQ7(29), 1808);
    }

    public final void onDestroy() {
        C6470DxDJysLV5r dxDJysLV5r;
        super.onDestroy();
        C6470DxDJysLV5r dxDJysLV5r2 = this.multiDocumentPasswordDialog;
        if (dxDJysLV5r2 != null && dxDJysLV5r2.isShowing() && (dxDJysLV5r = this.multiDocumentPasswordDialog) != null) {
            dxDJysLV5r.dismiss();
        }
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        C8255OooO0o0.OooOOO0(menuItem, "item");
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    public final void onResume() {
        super.onResume();
        if (PreferenceHolder.INSTANCE.isSubscribed(this)) {
            FrameLayout frameLayout = OooOO0().eyd3OXAZgV;
            C8255OooO0o0.OooOO0o(frameLayout, "flNative");
            if (frameLayout.getVisibility() == 0) {
                FrameLayout frameLayout2 = OooOO0().eyd3OXAZgV;
                C8255OooO0o0.OooOO0o(frameLayout2, "flNative");
                com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(frameLayout2);
            }
        }
    }
}
