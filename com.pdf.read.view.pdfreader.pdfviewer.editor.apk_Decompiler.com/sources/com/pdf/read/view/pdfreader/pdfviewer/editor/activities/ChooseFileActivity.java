package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.pdf.PdfRenderer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.itextpdf.text.pdf.PdfObject;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.di.vm.MasterDataViewModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.Oooo000.C0600OooOoO0;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oOo0OO.C6349BsUTWEAMAI;
import oOOO0O0O.o0oOo0Oo.C6358HISPj7KHQ7;
import oOOO0O0O.o0oOoO.C6368HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oo00o.C6468eyd3OXAZgV;
import oOOO0O0O.o0oo00oO.OooO0o;
import oOOO0O0O.o0oo00oO.SJowARcXwM;
import oOOO0O0O.o0oooOoO.C7036BsUTWEAMAI;
import oOOO0O0O.o0oooOoO.C7037DxDJysLV5r;
import oOOO0O0O.o0oooOoO.C7041OooO0O0;
import oOOO0O0O.o0oooOoO.C7042OooO0OO;
import oOOO0O0O.o0oooOoO.C7074OyIbF7L6XB;
import oOOO0O0O.o0oooOoO.C7076SJowARcXwM;
import oOOO0O0O.o0oooOoO.C7078cWbN6pumKk;
import oOOO0O0O.o0oooo00.C7124OyIbF7L6XB;
import oOOO0O0O.o0oooooo.C7164OooOOO0;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000O0O.OooO00o;
import oOOO0O0O.oO000Ooo.C7225OooOo0O;
import oOOO0O0O.oO000Ooo.eyd3OXAZgV;
import oOOO0O0O.oO000oOo.C7245R7N8DF4OVS;
import oOOO0O0O.oO0Ooo0O.C8006Wja3o2vx62;
import oOOO0O0O.oO0Ooooo.C8065Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ChooseFileActivity extends ParentBaseActivity implements View.OnClickListener, C7245R7N8DF4OVS, C8006Wja3o2vx62 {
    public static final /* synthetic */ int o0000OOO = 0;
    /* access modifiers changed from: private */
    @Nullable
    public ArrayList<MasterDocsEntity> arrayList;
    @NotNull
    private final C8218SJowARcXwM binding$delegate;
    @NotNull
    private final C8218SJowARcXwM documentViewModel$delegate;
    /* access modifiers changed from: private */
    @Nullable
    public ArrayList<MasterDocsEntity> filteredList;
    private int mPosition;
    /* access modifiers changed from: private */
    @Nullable
    public C7124OyIbF7L6XB masterAdapter;
    @Nullable
    private MasterDocsEntity oldFileHolderModel;
    @NotNull
    private cWbN6pumKk permissionManager;
    @Nullable
    private Context primaryBaseActivity;
    private int typeTool = 1;

    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.oO0000oO.cWbN6pumKk, java.lang.Object] */
    public ChooseFileActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.binding$delegate = HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new C6468eyd3OXAZgV(this, 1));
        this.permissionManager = new Object();
        this.documentViewModel$delegate = HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new ChooseFileActivity$special$$inlined$viewModel$default$1(this, (C9249HISPj7KHQ7) null, (Function0) null, (Function0) null));
        this.arrayList = new ArrayList<>();
        this.filteredList = new ArrayList<>();
    }

    public static Unit OooO0o(ChooseFileActivity chooseFileActivity, ArrayList arrayList2) {
        C8255OooO0o0.OooOOO0(arrayList2, "it");
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(chooseFileActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new ChooseFileActivity$updateDocument$1$1(chooseFileActivity, arrayList2, (C9872eyd3OXAZgV<? super ChooseFileActivity$updateDocument$1$1>) null), 3);
        chooseFileActivity.arrayList = arrayList2;
        return Unit.INSTANCE;
    }

    public static Unit OooO0o0(ChooseFileActivity chooseFileActivity, ArrayList arrayList2) {
        C8255OooO0o0.OooOOO0(arrayList2, "it");
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(chooseFileActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new ChooseFileActivity$removeDocument$1$1(chooseFileActivity, arrayList2, (C9872eyd3OXAZgV<? super ChooseFileActivity$removeDocument$1$1>) null), 3);
        chooseFileActivity.arrayList = arrayList2;
        return Unit.INSTANCE;
    }

    public static Unit OooO0oO(ChooseFileActivity chooseFileActivity, ArrayList arrayList2) {
        ArrayList<MasterDocsEntity> arrayList3;
        ArrayList<MasterDocsEntity> arrayList4;
        C8255OooO0o0.OooOOO0(arrayList2, "it");
        chooseFileActivity.getClass();
        if (!arrayList2.isEmpty()) {
            int i = 0;
            for (Object next : arrayList2) {
                int i2 = i + 1;
                if (i >= 0) {
                    MasterDocsEntity masterDocsEntity = (MasterDocsEntity) next;
                    int i3 = chooseFileActivity.typeTool;
                    if (i3 == C6378HISPj7KHQ7.OooOOOO()) {
                        if (masterDocsEntity.isProtected() && (arrayList4 = chooseFileActivity.arrayList) != null) {
                            arrayList4.add(masterDocsEntity);
                        }
                    } else if (i3 != C6378HISPj7KHQ7.OooO0o()) {
                        chooseFileActivity.arrayList = arrayList2;
                    } else if (!masterDocsEntity.isProtected() && (arrayList3 = chooseFileActivity.arrayList) != null) {
                        arrayList3.add(masterDocsEntity);
                    }
                    i = i2;
                } else {
                    OooOO0O.o00oO0O();
                    throw null;
                }
            }
            if (chooseFileActivity.masterAdapter == null && com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.eyd3OXAZgV(chooseFileActivity)) {
                chooseFileActivity.masterAdapter = new C7124OyIbF7L6XB(chooseFileActivity.permissionManager, chooseFileActivity, chooseFileActivity, chooseFileActivity);
                chooseFileActivity.OooOOO0().BsUTWEAMAI.setAdapter(chooseFileActivity.masterAdapter);
            }
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(chooseFileActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new ChooseFileActivity$setupAdapter$2(chooseFileActivity, (C9872eyd3OXAZgV<? super ChooseFileActivity$setupAdapter$2>) null), 3);
        } else {
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(chooseFileActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new ChooseFileActivity$setupAdapter$3(chooseFileActivity, (C9872eyd3OXAZgV<? super ChooseFileActivity$setupAdapter$3>) null), 3);
        }
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(chooseFileActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new ChooseFileActivity$reloadDocuments$2$1(chooseFileActivity, (C9872eyd3OXAZgV<? super ChooseFileActivity$reloadDocuments$2$1>) null), 3);
        return Unit.INSTANCE;
    }

    public static final void OooO0oo(ChooseFileActivity chooseFileActivity, String str) {
        ArrayList<MasterDocsEntity> arrayList2;
        ArrayList<MasterDocsEntity> arrayList3;
        ArrayList<MasterDocsEntity> arrayList4 = chooseFileActivity.filteredList;
        if (arrayList4 != null) {
            arrayList4.clear();
        }
        ArrayList<MasterDocsEntity> arrayList5 = chooseFileActivity.arrayList;
        boolean z = false;
        if (str.length() == 0) {
            if (!(arrayList5 == null || (arrayList3 = chooseFileActivity.filteredList) == null)) {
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
                if (OooOO0.o0Oo0oo(lowerCase, lowerCase2, false) && (arrayList2 = chooseFileActivity.filteredList) != null) {
                    arrayList2.add(masterDocsEntity);
                }
            }
        }
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(chooseFileActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new ChooseFileActivity$filterPdfFiles$2(chooseFileActivity, (C9872eyd3OXAZgV<? super ChooseFileActivity$filterPdfFiles$2>) null), 3);
        ArrayList<MasterDocsEntity> arrayList6 = chooseFileActivity.filteredList;
        if ((arrayList6 != null ? arrayList6.size() : 0) > 0) {
            z = true;
        }
        chooseFileActivity.OooOOo0(z);
    }

    public static final void OooOO0o(ChooseFileActivity chooseFileActivity, MasterDocsEntity masterDocsEntity, String str, int i) {
        chooseFileActivity.getClass();
        String filePath = masterDocsEntity != null ? masterDocsEntity.getFilePath() : null;
        if (filePath == null) {
            filePath = "";
        }
        String str2 = filePath;
        if (str2.length() != 0) {
            ChooseFileActivity chooseFileActivity2 = chooseFileActivity;
            new SJowARcXwM(masterDocsEntity, chooseFileActivity, str, i, (String) null, (ArrayList) null, new C6358HISPj7KHQ7(chooseFileActivity, i, 2), new C6368HISPj7KHQ7(20), str2, (String) null, 560).show();
        }
    }

    public static final void OooOOO(Activity activity, ChooseFileActivity chooseFileActivity, MasterDocsEntity masterDocsEntity) {
        C7041OooO0O0 oooO0O0 = new C7041OooO0O0(chooseFileActivity, masterDocsEntity, 0);
        if (activity != null) {
            OooO0o oooO0o = new OooO0o(activity, oooO0O0);
            Window window = oooO0o.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.setLayout(-1, -2);
            }
            oooO0o.show();
        }
    }

    public final void DxDJysLV5r(MasterDocsEntity masterDocsEntity) {
        C8255OooO0o0.OooOOO0(masterDocsEntity, "document");
        ((MasterDataViewModel) this.documentViewModel$delegate.getValue()).DxDJysLV5r(this, PdfObject.TEXT_PDFDOCENCODING, C6378HISPj7KHQ7.Wja3o2vx62(), new C7076SJowARcXwM(this, 0));
    }

    public final void HISPj7KHQ7() {
        ((MasterDataViewModel) this.documentViewModel$delegate.getValue()).DxDJysLV5r(this, PdfObject.TEXT_PDFDOCENCODING, C6378HISPj7KHQ7.Wja3o2vx62(), new C7076SJowARcXwM(this, 3));
    }

    public final eyd3OXAZgV OooOOO0() {
        return (eyd3OXAZgV) this.binding$delegate.getValue();
    }

    public final void OooOOOO(int i, MasterDocsEntity masterDocsEntity) {
        int i2;
        this.mPosition = i;
        this.oldFileHolderModel = masterDocsEntity;
        int i3 = this.typeTool;
        if (i3 == C6378HISPj7KHQ7.OooO0oo()) {
            File file = new File(masterDocsEntity.getFilePath());
            if (file.exists() && file.canRead()) {
                com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV.SJowARcXwM(this, masterDocsEntity, (DxDJysLV5r) null);
            }
        } else if (i3 == C6378HISPj7KHQ7.OooO()) {
            if (C8259OooOO0O.Oooo0oo(new File(masterDocsEntity.getFilePath()))) {
                new OooO00o(this, masterDocsEntity.getName()).show();
                return;
            }
            C7037DxDJysLV5r dxDJysLV5r = new C7037DxDJysLV5r(this, 0);
            String filePath = masterDocsEntity.getFilePath();
            if (C6378HISPj7KHQ7.OooOOoo(this, filePath)) {
                C5505OooOOO0.o0000O0(0, this, masterDocsEntity, new C7042OooO0OO(this, filePath, dxDJysLV5r, masterDocsEntity, this, 0));
            } else {
                dxDJysLV5r.invoke(masterDocsEntity, "");
            }
        } else if (i3 == C6378HISPj7KHQ7.OooOOO0()) {
            if (C8259OooOO0O.Oooo0oo(new File(masterDocsEntity.getFilePath()))) {
                new OooO00o(this, masterDocsEntity.getName()).show();
                return;
            }
            String filePath2 = masterDocsEntity.getFilePath();
            try {
                ParcelFileDescriptor open = ParcelFileDescriptor.open(new File(filePath2), 268435456);
                PdfRenderer pdfRenderer = new PdfRenderer(open);
                i2 = pdfRenderer.getPageCount();
                pdfRenderer.close();
                open.close();
            } catch (Exception e) {
                e.printStackTrace();
                i2 = -1;
            }
            if (i2 > 1 || C6378HISPj7KHQ7.OooOOoo(this, filePath2)) {
                C7037DxDJysLV5r dxDJysLV5r2 = new C7037DxDJysLV5r(this, 1);
                if (C6378HISPj7KHQ7.OooOOoo(this, filePath2)) {
                    C5505OooOOO0.o0000O0(0, this, masterDocsEntity, new C7042OooO0OO(this, filePath2, dxDJysLV5r2, masterDocsEntity, this, 1));
                } else {
                    dxDJysLV5r2.invoke(masterDocsEntity, "");
                }
            } else {
                View findViewById = findViewById(16908290);
                C8255OooO0o0.OooOO0o(findViewById, "findViewById(...)");
                View inflate = LayoutInflater.from(findViewById.getContext()).inflate(R.layout.toast_split_layout, (ViewGroup) null);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 81;
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen._30sdp);
                layoutParams.rightMargin = getResources().getDimensionPixelSize(R.dimen._25sdp);
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen._25sdp);
                ((ViewGroup) findViewById).addView(inflate, layoutParams);
                new Handler(Looper.getMainLooper()).postDelayed(new oOOO0O0O.oO000O0O.OooOO0O(7, findViewById, inflate), 3000);
            }
        } else if (i3 == C6378HISPj7KHQ7.OooO0o0()) {
            if (C8259OooOO0O.Oooo0oo(new File(masterDocsEntity.getFilePath()))) {
                new OooO00o(this, masterDocsEntity.getName()).show();
                return;
            }
            String filePath3 = masterDocsEntity.getFilePath();
            if (filePath3.length() != 0) {
                C7036BsUTWEAMAI bsUTWEAMAI = new C7036BsUTWEAMAI(this, 0);
                if (C6378HISPj7KHQ7.OooOOoo(this, filePath3)) {
                    C5505OooOOO0.o0000O0(0, this, masterDocsEntity, new BsUTWEAMAI(this, filePath3, bsUTWEAMAI, this, 13));
                } else {
                    bsUTWEAMAI.invoke(this, filePath3, "");
                }
            }
        } else if (i3 == C6378HISPj7KHQ7.OooO0o()) {
            if (C8259OooOO0O.Oooo0oo(new File(masterDocsEntity.getFilePath()))) {
                new OooO00o(this, masterDocsEntity.getName()).show();
            } else if (!masterDocsEntity.isProtected()) {
                OooOOO(this, this, masterDocsEntity);
            } else if (C6378HISPj7KHQ7.OooOOoo(this, masterDocsEntity.getFilePath().toString())) {
                C5505OooOOO0.o0000O0(0, this, masterDocsEntity, new R7N8DF4OVS((Object) this, 16, (Object) masterDocsEntity, (Object) this));
            }
        } else if (i3 == C6378HISPj7KHQ7.OooOOOO()) {
            String filePath4 = masterDocsEntity.getFilePath();
            if (filePath4 == null || !C8259OooOO0O.Oooo0oo(new File(filePath4))) {
                C5505OooOOO0.o0000O0(1, this, masterDocsEntity, new C7041OooO0O0(this, masterDocsEntity, 1));
            } else {
                new OooO00o(this, masterDocsEntity.getName()).show();
            }
        } else if (i3 != C6378HISPj7KHQ7.OooOO0O()) {
        } else {
            if (C8259OooOO0O.Oooo0oo(new File(masterDocsEntity.getFilePath()))) {
                new OooO00o(this, masterDocsEntity.getName()).show();
                return;
            }
            C7078cWbN6pumKk cwbn6pumkk = new C7078cWbN6pumKk(this, 1);
            String filePath5 = masterDocsEntity.getFilePath();
            if (C6378HISPj7KHQ7.OooOOoo(this, filePath5)) {
                C5505OooOOO0.o0000O0(0, this, masterDocsEntity, new R7N8DF4OVS((Object) this, 17, (Object) filePath5, (Object) this));
            } else {
                OooOOOo(false, new oOOO0O0O.o0O00000.HISPj7KHQ7(3, cwbn6pumkk, filePath5));
            }
        }
    }

    public final void OooOOOo(boolean z, Function0 function0) {
        AdsControlModel.Control.Tools toolsScreen;
        AdsControlModel.Control control = oOOO0O0O.o.eyd3OXAZgV.HISPj7KHQ7().getControl();
        if (control == null || (toolsScreen = control.getToolsScreen()) == null || !toolsScreen.getInterstitialEnabled()) {
            function0.invoke();
            return;
        }
        int i = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.HISPj7KHQ7;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.OooO0oO(this, R.string.screen_tools, z, function0);
    }

    public final void OooOOo0(boolean z) {
        C7225OooOo0O oooOo0O = OooOOO0().Wja3o2vx62;
        if (z) {
            ConstraintLayout constraintLayout = oooOo0O.Wja3o2vx62;
            C8255OooO0o0.OooOO0o(constraintLayout, "layoutNoItems");
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(constraintLayout);
            return;
        }
        oooOo0O.HISPj7KHQ7.setImageResource(R.drawable.image_no_data_found);
        TextView textView = oooOo0O.DxDJysLV5r;
        C8255OooO0o0.OooOO0o(textView, "tvTitle");
        com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(textView);
        TextView textView2 = oooOo0O.eyd3OXAZgV;
        textView2.setText(R.string.no_files);
        C8255OooO0o0.OooOO0o(textView2, "tvDescription");
        textView2.setPadding(5, 5, 5, 5);
        ConstraintLayout constraintLayout2 = oooOo0O.Wja3o2vx62;
        C8255OooO0o0.OooOO0o(constraintLayout2, "layoutNoItems");
        com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(constraintLayout2);
    }

    public final void attachBaseContext(Context context) {
        C8255OooO0o0.OooOOO0(context, "newBase");
        this.primaryBaseActivity = context;
        super.attachBaseContext(context);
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
        setContentView((View) OooOOO0().HISPj7KHQ7());
        this.permissionManager.cWbN6pumKk(this);
        getOnBackPressedDispatcher().R7N8DF4OVS(this, new C0600OooOoO0((AppCompatActivity) this, 3));
        StatusbarColorUpdate(getColor(R.color.color_app_white));
        int i = 1;
        OooOOO0().BsUTWEAMAI.setLayoutManager(new LinearLayoutManager(1, false));
        RecyclerView recyclerView = OooOOO0().BsUTWEAMAI;
        C7124OyIbF7L6XB oyIbF7L6XB = new C7124OyIbF7L6XB(this.permissionManager, this, this, this);
        this.masterAdapter = oyIbF7L6XB;
        recyclerView.setAdapter(oyIbF7L6XB);
        C7164OooOOO0 oooOOO0 = OooOOO0().R7N8DF4OVS;
        AppCompatImageView appCompatImageView = oooOOO0.eyd3OXAZgV;
        C8255OooO0o0.OooOO0o(appCompatImageView, "btnSearch");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView, new C2516DxDJysLV5r(20, oooOOO0, this));
        ImageView imageView = oooOOO0.R7N8DF4OVS;
        C8255OooO0o0.OooOO0o(imageView, "ivClearSearch");
        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(imageView, new C7074OyIbF7L6XB(oooOOO0, 0));
        oooOOO0.BsUTWEAMAI.addTextChangedListener(new C6349BsUTWEAMAI(this, 2));
        Intent intent = getIntent();
        if (intent != null) {
            i = intent.getIntExtra(C6378HISPj7KHQ7.OooOOO(), 1);
        }
        this.typeTool = i;
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(this), (C9869SJowARcXwM) null, (CoroutineStart) null, new ChooseFileActivity$reloadDocuments$1(this, (C9872eyd3OXAZgV<? super ChooseFileActivity$reloadDocuments$1>) null), 3);
        ((MasterDataViewModel) this.documentViewModel$delegate.getValue()).DxDJysLV5r(this, PdfObject.TEXT_PDFDOCENCODING, C6378HISPj7KHQ7.Wja3o2vx62(), new C7076SJowARcXwM(this, 1));
        OooOOO0().R7N8DF4OVS.Wja3o2vx62.setOnClickListener(this);
        C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), (LifecycleOwner) null, new C7076SJowARcXwM(this, 2), 3);
        AdsControlModel HISPj7KHQ7 = oOOO0O0O.o.eyd3OXAZgV.HISPj7KHQ7();
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO(this, C3607eyd3OXAZgV.OooOo0o(R.string.screen_tools, this), HISPj7KHQ7.getType().getSmallType(), HISPj7KHQ7.getControl().getToolsScreen().getNativeBannerEnabled(), AdsLocalExtKt.Wja3o2vx62(this, HISPj7KHQ7.getType().getSmallType(), (String) null, 6), OooOOO0().HISPj7KHQ7, false, new C6368HISPj7KHQ7(19), new C6368HISPj7KHQ7(22), 1808);
        int i2 = this.typeTool;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(i2 == C6378HISPj7KHQ7.OooO0oo() ? R.string.screen_view_pdf : i2 == C6378HISPj7KHQ7.OooO() ? R.string.screen_pdf_to_img : i2 == C6378HISPj7KHQ7.OooOOO0() ? R.string.screen_split_pdf : i2 == C6378HISPj7KHQ7.OooO0o0() ? R.string.screen_compress_pdf : i2 == C6378HISPj7KHQ7.OooO0o() ? R.string.screen_lock_pdf : i2 == C6378HISPj7KHQ7.OooOOOO() ? R.string.screen_unlock_pdf : i2 == C6378HISPj7KHQ7.OooOO0O() ? R.string.screen_print_pdf : R.string.screen_choose_file, this);
        TextView textView = OooOOO0().R7N8DF4OVS.cWbN6pumKk;
        String str = (String) oOOO0O0O.oO0oO0.OooOO0.o0000O00(this.typeTool, C6378HISPj7KHQ7.OooOo(this));
        if (str == null) {
            str = "";
        }
        textView.setText(str);
    }

    public final void onDestroy() {
        super.onDestroy();
        LottieAnimationView lottieAnimationView = OooOOO0().eyd3OXAZgV;
        C8255OooO0o0.OooOO0o(lottieAnimationView, "loadingViewFile");
        ProgressBar progressBar = OooOOO0().DxDJysLV5r;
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
            FrameLayout frameLayout = OooOOO0().HISPj7KHQ7;
            C8255OooO0o0.OooOO0o(frameLayout, "flNative");
            if (frameLayout.getVisibility() == 0) {
                FrameLayout frameLayout2 = OooOOO0().HISPj7KHQ7;
                C8255OooO0o0.OooOO0o(frameLayout2, "flNative");
                com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(frameLayout2);
            }
        }
    }
}
