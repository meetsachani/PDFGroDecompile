package com.grow.pdfpro.ui.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0oOoO.C6368HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6377DxDJysLV5r;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoOo.C6386DxDJysLV5r;
import oOOO0O0O.o0oOoOoO.C6392BsUTWEAMAI;
import oOOO0O0O.o0oo00o.OooO0o;
import oOOO0O0O.o0oo0O0.C6479DxDJysLV5r;
import oOOO0O0O.o0oo0O0o.C6511SJowARcXwM;
import oOOO0O0O.o0oo0O0o.OooOO0O;
import oOOO0O0O.o0oooooO.C7147Wja3o2vx62;
import oOOO0O0O.oO000O0O.C7200OooO0o0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ReorderPhotoActivity extends ParentBaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    @Nullable
    private C6392BsUTWEAMAI _binding;
    /* access modifiers changed from: private */
    @Nullable
    public C6386DxDJysLV5r adapter;
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<C7147Wja3o2vx62> arrayListPhoto = new ArrayList<>();
    @Nullable
    private OooOO0O dragDropManager;

    public static Unit OooO0o0(ReorderPhotoActivity reorderPhotoActivity, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        ArrayList arrayList = new ArrayList();
        ArrayList<C7147Wja3o2vx62> arrayList2 = reorderPhotoActivity.arrayListPhoto;
        ArrayList arrayList3 = new ArrayList();
        for (C7147Wja3o2vx62 wja3o2vx62 : arrayList2) {
            String str = wja3o2vx62.HISPj7KHQ7;
            if (str != null) {
                arrayList3.add(str);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList.add((String) it2.next());
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = OooOOO0.BsUTWEAMAI(System.currentTimeMillis(), "Photo2PDF");
        new C7200OooO0o0(reorderPhotoActivity, (String) ref$ObjectRef.element, new cWbN6pumKk(reorderPhotoActivity, ref$ObjectRef, arrayList), C3607eyd3OXAZgV.OooOo0o(R.string.screen_convert_pdf, reorderPhotoActivity), true).show();
        return Unit.INSTANCE;
    }

    public final C6392BsUTWEAMAI OooO0oo() {
        C6392BsUTWEAMAI bsUTWEAMAI = this._binding;
        if (bsUTWEAMAI == null || isDestroyed() || isFinishing()) {
            return null;
        }
        return bsUTWEAMAI;
    }

    /* JADX WARNING: type inference failed for: r6v3, types: [java.lang.Object, oOOO0O0O.o0oooooO.Wja3o2vx62] */
    public final void onCreate(Bundle bundle) {
        ArrayList<String> stringArrayListExtra;
        super.onCreate(bundle);
        FrameLayout frameLayout = null;
        int i = 0;
        View inflate = getLayoutInflater().inflate(R.layout.activity_reorder_photo, (ViewGroup) null, false);
        int i2 = R.id.continueFl;
        FrameLayout frameLayout2 = (FrameLayout) HISPj7KHQ7.OooOO0o(R.id.continueFl, inflate);
        if (frameLayout2 != null) {
            i2 = R.id.continueTv;
            AppCompatTextView appCompatTextView = (AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.continueTv, inflate);
            if (appCompatTextView != null) {
                i2 = R.id.flNative;
                FrameLayout frameLayout3 = (FrameLayout) HISPj7KHQ7.OooOO0o(R.id.flNative, inflate);
                if (frameLayout3 != null) {
                    i2 = R.id.galleryRv;
                    RecyclerView recyclerView = (RecyclerView) HISPj7KHQ7.OooOO0o(R.id.galleryRv, inflate);
                    if (recyclerView != null) {
                        i2 = R.id.ivBack;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.ivBack, inflate);
                        if (appCompatImageView != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                            i2 = R.id.tipsCloseIv;
                            AppCompatImageView appCompatImageView2 = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.tipsCloseIv, inflate);
                            if (appCompatImageView2 != null) {
                                i2 = R.id.tipsLl;
                                LinearLayout linearLayout = (LinearLayout) HISPj7KHQ7.OooOO0o(R.id.tipsLl, inflate);
                                if (linearLayout != null) {
                                    i2 = R.id.tvHeader;
                                    if (((AppCompatTextView) HISPj7KHQ7.OooOO0o(R.id.tvHeader, inflate)) != null) {
                                        this._binding = new C6392BsUTWEAMAI(constraintLayout, frameLayout2, appCompatTextView, frameLayout3, recyclerView, appCompatImageView, appCompatImageView2, linearLayout);
                                        C6392BsUTWEAMAI OooO0oo = OooO0oo();
                                        setContentView((View) OooO0oo != null ? OooO0oo.HISPj7KHQ7() : null);
                                        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(R.string.screen_convert_pdf, this);
                                        StatusbarColorUpdate(getColor(R.color.color_app_white));
                                        C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), this, new OooO0o(this, 1), 2);
                                        C6392BsUTWEAMAI OooO0oo2 = OooO0oo();
                                        if (OooO0oo2 != null) {
                                            if (C6377DxDJysLV5r.instance == null) {
                                                C6377DxDJysLV5r.instance = new C6377DxDJysLV5r(this);
                                            }
                                            C6377DxDJysLV5r HISPj7KHQ7 = C6377DxDJysLV5r.instance;
                                            C8255OooO0o0.OooOO0(HISPj7KHQ7);
                                            if (HISPj7KHQ7.eyd3OXAZgV(C6378HISPj7KHQ7.BsUTWEAMAI())) {
                                                OooO0oo2.cWbN6pumKk.setVisibility(8);
                                            }
                                            AppCompatImageView appCompatImageView3 = OooO0oo2.R7N8DF4OVS;
                                            C8255OooO0o0.OooOO0o(appCompatImageView3, "tipsCloseIv");
                                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView3, new C2516DxDJysLV5r(19, OooO0oo2, this));
                                            GridLayoutManager gridLayoutManager = new GridLayoutManager(3, 0);
                                            OooOO0O oooOO0O = new OooOO0O();
                                            oooOO0O.OooOo00();
                                            oooOO0O.OooOo0();
                                            oooOO0O.OooOOOo();
                                            oooOO0O.OooOOo0();
                                            oooOO0O.OooOOoo();
                                            oooOO0O.OooOOo();
                                            this.dragDropManager = oooOO0O;
                                            C6386DxDJysLV5r dxDJysLV5r = new C6386DxDJysLV5r(this, this.arrayListPhoto, new SJowARcXwM(this, 27));
                                            this.adapter = dxDJysLV5r;
                                            OooOO0O oooOO0O2 = this.dragDropManager;
                                            C6511SJowARcXwM R7N8DF4OVS = oooOO0O2 != null ? oooOO0O2.R7N8DF4OVS(dxDJysLV5r) : null;
                                            C6479DxDJysLV5r dxDJysLV5r2 = new C6479DxDJysLV5r();
                                            RecyclerView recyclerView2 = OooO0oo2.DxDJysLV5r;
                                            recyclerView2.setLayoutManager(gridLayoutManager);
                                            recyclerView2.setAdapter(R7N8DF4OVS);
                                            recyclerView2.setItemAnimator(dxDJysLV5r2);
                                            OooOO0O oooOO0O3 = this.dragDropManager;
                                            if (oooOO0O3 != null) {
                                                oooOO0O3.HISPj7KHQ7(recyclerView2);
                                            }
                                            AppCompatTextView appCompatTextView2 = OooO0oo2.Wja3o2vx62;
                                            appCompatTextView2.setEnabled(true);
                                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView2, new OooO0o(this, 2));
                                            AppCompatImageView appCompatImageView4 = OooO0oo2.BsUTWEAMAI;
                                            C8255OooO0o0.OooOO0o(appCompatImageView4, "ivBack");
                                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView4, new OooO0o(this, 0));
                                        }
                                        Intent intent = getIntent();
                                        if (!(intent == null || (stringArrayListExtra = intent.getStringArrayListExtra("extra_result_selection_path")) == null)) {
                                            for (String next : stringArrayListExtra) {
                                                int i3 = i + 1;
                                                if (i >= 0) {
                                                    ArrayList<C7147Wja3o2vx62> arrayList = this.arrayListPhoto;
                                                    ? obj = new Object();
                                                    obj.HISPj7KHQ7 = next;
                                                    obj.Wja3o2vx62 = i;
                                                    arrayList.add(obj);
                                                    i = i3;
                                                } else {
                                                    oOOO0O0O.oO0oO0.OooOO0O.o00oO0O();
                                                    throw null;
                                                }
                                            }
                                        }
                                        AdsControlModel HISPj7KHQ72 = eyd3OXAZgV.HISPj7KHQ7();
                                        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.screen_convert_pdf, this);
                                        String smallType = HISPj7KHQ72.getType().getSmallType();
                                        boolean nativeBannerEnabled = HISPj7KHQ72.getControl().getConvertPdfScreen().getNativeBannerEnabled();
                                        ViewGroup Wja3o2vx62 = AdsLocalExtKt.Wja3o2vx62(this, HISPj7KHQ72.getType().getSmallType(), (String) null, 6);
                                        C6392BsUTWEAMAI OooO0oo3 = OooO0oo();
                                        if (OooO0oo3 != null) {
                                            frameLayout = OooO0oo3.eyd3OXAZgV;
                                        }
                                        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO(this, OooOo0o, smallType, nativeBannerEnabled, Wja3o2vx62, frameLayout, false, new C6368HISPj7KHQ7(10), new C6368HISPj7KHQ7(11), 1808);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i2)));
    }

    public final void onDestroy() {
        super.onDestroy();
        OooOO0O oooOO0O = this.dragDropManager;
        if (oooOO0O != null) {
            oooOO0O.OooOOOO();
        }
        this.dragDropManager = null;
        this._binding = null;
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        C8255OooO0o0.OooOOO0(menuItem, "item");
        if (menuItem.getItemId() == 16908332) {
            getOnBackPressedDispatcher().OyIbF7L6XB();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public final void onResume() {
        C6392BsUTWEAMAI OooO0oo;
        FrameLayout frameLayout;
        C6392BsUTWEAMAI OooO0oo2;
        FrameLayout frameLayout2;
        super.onResume();
        if (PreferenceHolder.INSTANCE.isSubscribed(this) && (OooO0oo = OooO0oo()) != null && (frameLayout = OooO0oo.eyd3OXAZgV) != null && frameLayout.getVisibility() == 0 && (OooO0oo2 = OooO0oo()) != null && (frameLayout2 = OooO0oo2.eyd3OXAZgV) != null) {
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(frameLayout2);
        }
    }
}
