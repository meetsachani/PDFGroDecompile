package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.itextpdf.text.pdf.PdfObject;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.di.vm.MasterDataViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oOo0OO.C6349BsUTWEAMAI;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oo00o.C6468eyd3OXAZgV;
import oOOO0O0O.o0oooOo.C7035eyd3OXAZgV;
import oOOO0O0O.o0oooOoO.C7053OooOOOO;
import oOOO0O0O.o0oooOoO.C7066OooOoo0;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000Ooo.C7225OooOo0O;
import oOOO0O0O.oO000Ooo.eyd3OXAZgV;
import oOOO0O0O.oO000oOo.C7245R7N8DF4OVS;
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

public final class SearchActivity extends ParentBaseActivity implements View.OnClickListener, C7245R7N8DF4OVS {
    public static final /* synthetic */ int o0000OOO = 0;
    @Nullable
    private ArrayList<MasterDocsEntity> arrayList;
    @NotNull
    private final C8218SJowARcXwM binding$delegate;
    @NotNull
    private final C8218SJowARcXwM documentViewModel$delegate;
    /* access modifiers changed from: private */
    @Nullable
    public ArrayList<MasterDocsEntity> filteredList;
    /* access modifiers changed from: private */
    @Nullable
    public HISPj7KHQ7 masterAdapter;
    @NotNull
    private cWbN6pumKk permissionManager;
    private int typeTool = 12;

    /* JADX WARNING: type inference failed for: r1v4, types: [oOOO0O0O.oO0000oO.cWbN6pumKk, java.lang.Object] */
    public SearchActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.documentViewModel$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new SearchActivity$special$$inlined$viewModel$default$1(this, (C9249HISPj7KHQ7) null, (Function0) null, (Function0) null));
        this.arrayList = new ArrayList<>();
        this.filteredList = new ArrayList<>();
        this.permissionManager = new Object();
        this.binding$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new C6468eyd3OXAZgV(this, 4));
    }

    public static Unit OooO0o(SearchActivity searchActivity, ArrayList arrayList2) {
        C8255OooO0o0.OooOOO0(arrayList2, "it");
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(searchActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new SearchActivity$updateDocument$1$1(searchActivity, arrayList2, (C9872eyd3OXAZgV<? super SearchActivity$updateDocument$1$1>) null), 3);
        ArrayList<MasterDocsEntity> arrayList3 = searchActivity.arrayList;
        if (arrayList3 != null) {
            arrayList3.addAll(arrayList2);
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0o0(SearchActivity searchActivity, ArrayList arrayList2) {
        C8255OooO0o0.OooOOO0(arrayList2, "it");
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(searchActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new SearchActivity$removeDocument$1$1(searchActivity, arrayList2, (C9872eyd3OXAZgV<? super SearchActivity$removeDocument$1$1>) null), 3);
        ArrayList<MasterDocsEntity> arrayList3 = searchActivity.arrayList;
        if (arrayList3 != null) {
            arrayList3.addAll(arrayList2);
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0oO(SearchActivity searchActivity, ArrayList arrayList2) {
        C8255OooO0o0.OooOOO0(arrayList2, "it");
        searchActivity.getClass();
        if (!arrayList2.isEmpty()) {
            if (searchActivity.masterAdapter == null && com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.eyd3OXAZgV(searchActivity)) {
                searchActivity.masterAdapter = new HISPj7KHQ7(searchActivity, R.string.activity_home, (String) null, searchActivity.permissionManager, true, -1, searchActivity, new C7066OooOoo0(searchActivity, 5), (C7035eyd3OXAZgV) null, searchActivity.arrayList);
                searchActivity.OooOO0O().BsUTWEAMAI.setAdapter(searchActivity.masterAdapter);
            }
            ArrayList<MasterDocsEntity> arrayList3 = searchActivity.arrayList;
            if (arrayList3 != null) {
                arrayList3.addAll(arrayList2);
            }
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(searchActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new SearchActivity$setupAdapter$2(searchActivity, arrayList2, (C9872eyd3OXAZgV<? super SearchActivity$setupAdapter$2>) null), 3);
        } else {
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(searchActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new SearchActivity$setupAdapter$3(searchActivity, (C9872eyd3OXAZgV<? super SearchActivity$setupAdapter$3>) null), 3);
        }
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(searchActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new SearchActivity$reloadDocuments$2$1(searchActivity, (C9872eyd3OXAZgV<? super SearchActivity$reloadDocuments$2$1>) null), 3);
        return Unit.INSTANCE;
    }

    public static final void OooO0oo(SearchActivity searchActivity, String str) {
        ArrayList<MasterDocsEntity> arrayList2;
        ArrayList<MasterDocsEntity> arrayList3;
        ArrayList<MasterDocsEntity> arrayList4 = searchActivity.filteredList;
        if (arrayList4 != null) {
            arrayList4.clear();
        }
        ArrayList<MasterDocsEntity> arrayList5 = searchActivity.arrayList;
        boolean z = false;
        if (str.length() == 0) {
            if (!(arrayList5 == null || (arrayList3 = searchActivity.filteredList) == null)) {
                arrayList3.addAll(arrayList5);
            }
        } else if (arrayList5 != null) {
            Iterator<MasterDocsEntity> it2 = arrayList5.iterator();
            C8255OooO0o0.OooOO0o(it2, "iterator(...)");
            while (it2.hasNext()) {
                MasterDocsEntity next = it2.next();
                C8255OooO0o0.OooOO0o(next, "next(...)");
                MasterDocsEntity masterDocsEntity = next;
                String name = masterDocsEntity.getName();
                Locale locale = Locale.ROOT;
                String lowerCase = name.toLowerCase(locale);
                C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
                String lowerCase2 = str.toLowerCase(locale);
                C8255OooO0o0.OooOO0o(lowerCase2, "toLowerCase(...)");
                if (OooOO0.o0Oo0oo(lowerCase, lowerCase2, false) && (arrayList2 = searchActivity.filteredList) != null) {
                    arrayList2.add(masterDocsEntity);
                }
            }
        }
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(searchActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new SearchActivity$filterPdfFiles$2(searchActivity, (C9872eyd3OXAZgV<? super SearchActivity$filterPdfFiles$2>) null), 3);
        ArrayList<MasterDocsEntity> arrayList6 = searchActivity.filteredList;
        if ((arrayList6 != null ? arrayList6.size() : 0) > 0) {
            z = true;
        }
        searchActivity.OooOO0o(z);
    }

    public final void DxDJysLV5r(MasterDocsEntity masterDocsEntity) {
        C8255OooO0o0.OooOOO0(masterDocsEntity, "document");
        ((MasterDataViewModel) this.documentViewModel$delegate.getValue()).DxDJysLV5r(this, PdfObject.TEXT_PDFDOCENCODING, C6378HISPj7KHQ7.Wja3o2vx62(), new C7066OooOoo0(this, 3));
    }

    public final void HISPj7KHQ7() {
        ((MasterDataViewModel) this.documentViewModel$delegate.getValue()).DxDJysLV5r(this, PdfObject.TEXT_PDFDOCENCODING, C6378HISPj7KHQ7.Wja3o2vx62(), new C7066OooOoo0(this, 0));
    }

    public final eyd3OXAZgV OooOO0O() {
        return (eyd3OXAZgV) this.binding$delegate.getValue();
    }

    public final void OooOO0o(boolean z) {
        eyd3OXAZgV OooOO0O = OooOO0O();
        if (z) {
            OooOO0O.Wja3o2vx62.Wja3o2vx62.setVisibility(8);
            return;
        }
        OooOO0O.Wja3o2vx62.HISPj7KHQ7.setImageResource(R.drawable.image_no_data_found);
        C7225OooOo0O oooOo0O = OooOO0O.Wja3o2vx62;
        oooOo0O.DxDJysLV5r.setVisibility(8);
        oooOo0O.eyd3OXAZgV.setText(R.string.no_files);
        oooOo0O.Wja3o2vx62.setVisibility(0);
    }

    public final void onBackPressedCallback(boolean z) {
    }

    public void onClick(@Nullable View view) {
        Integer valueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (valueOf != null && valueOf.intValue() == R.id.btnBack) {
            C8065Wja3o2vx62.Wja3o2vx62(view);
            hideKeyboard(this);
            getOnBackPressedDispatcher().OyIbF7L6XB();
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.permissionManager.cWbN6pumKk(this);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(R.string.screen_search, this);
        setContentView((View) OooOO0O().HISPj7KHQ7());
        StatusbarColorUpdate(getColor(R.color.app_background_color));
        OooOO0O().BsUTWEAMAI.setLayoutManager(new LinearLayoutManager(1, false));
        RecyclerView recyclerView = OooOO0O().BsUTWEAMAI;
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(this, R.string.activity_home, (String) null, this.permissionManager, false, -1, this, new C7066OooOoo0(this, 4), (C7035eyd3OXAZgV) null, this.arrayList);
        this.masterAdapter = hISPj7KHQ7;
        recyclerView.setAdapter(hISPj7KHQ7);
        OooOO0O().R7N8DF4OVS.cWbN6pumKk.setVisibility(8);
        OooOO0O().R7N8DF4OVS.eyd3OXAZgV.setVisibility(8);
        OooOO0O().R7N8DF4OVS.DxDJysLV5r.setVisibility(0);
        EditText editText = OooOO0O().R7N8DF4OVS.BsUTWEAMAI;
        C8255OooO0o0.OooOO0o(editText, "etSearchText");
        showKeyboard(editText);
        ImageView imageView = OooOO0O().R7N8DF4OVS.R7N8DF4OVS;
        C8255OooO0o0.OooOO0o(imageView, "ivClearSearch");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(imageView, new C7066OooOoo0(this, 6));
        OooOO0O().R7N8DF4OVS.BsUTWEAMAI.addTextChangedListener(new C6349BsUTWEAMAI(this, 3));
        OooOO0O().R7N8DF4OVS.Wja3o2vx62.setOnClickListener(this);
        C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), (LifecycleOwner) null, new C7066OooOoo0(this, 1), 3);
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(this), (C9869SJowARcXwM) null, (CoroutineStart) null, new SearchActivity$reloadDocuments$1(this, (C9872eyd3OXAZgV<? super SearchActivity$reloadDocuments$1>) null), 3);
        ((MasterDataViewModel) this.documentViewModel$delegate.getValue()).DxDJysLV5r(this, "", C6378HISPj7KHQ7.Wja3o2vx62(), new C7066OooOoo0(this, 2));
        OooOO0O().R7N8DF4OVS.cWbN6pumKk.setText((CharSequence) C6378HISPj7KHQ7.OooOo(this).get(this.typeTool));
        AdsControlModel HISPj7KHQ7 = oOOO0O0O.o.eyd3OXAZgV.HISPj7KHQ7();
        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.screen_search, this);
        String smallType = HISPj7KHQ7.getType().getSmallType();
        boolean nativeBannerEnabled = HISPj7KHQ7.getControl().getSearchScreen().getNativeBannerEnabled();
        ViewGroup Wja3o2vx62 = AdsLocalExtKt.Wja3o2vx62(this, HISPj7KHQ7.getType().getSmallType(), (String) null, 6);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO(this, OooOo0o, smallType, nativeBannerEnabled, Wja3o2vx62, OooOO0O().HISPj7KHQ7, false, new C7053OooOOOO(15), new C7053OooOOOO(16), 1808);
    }

    public final void onDestroy() {
        super.onDestroy();
        LottieAnimationView lottieAnimationView = OooOO0O().eyd3OXAZgV;
        C8255OooO0o0.OooOO0o(lottieAnimationView, "loadingViewFile");
        ProgressBar progressBar = OooOO0O().DxDJysLV5r;
        C8255OooO0o0.OooOO0o(progressBar, "progressBar");
        com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(lottieAnimationView);
        com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(progressBar);
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        C8255OooO0o0.OooOOO0(menuItem, "item");
        if (menuItem.getItemId() == 16908332) {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public final void onResume() {
        super.onResume();
        if (PreferenceHolder.INSTANCE.isSubscribed(this)) {
            FrameLayout frameLayout = OooOO0O().HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(frameLayout, "flNative");
            if (frameLayout.getVisibility() == 0) {
                FrameLayout frameLayout2 = OooOO0O().HISPj7KHQ7;
                C8255OooO0o0.OooOO0o(frameLayout2, "flNative");
                com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(frameLayout2);
            }
        }
    }
}
