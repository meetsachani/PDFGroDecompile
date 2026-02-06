package com.grow.pdfpro.ui.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.GridLayoutManager;
import com.airbnb.lottie.LottieAnimationView;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.grow.pdfpro.views.EmptyRecyclerView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oOoO.C6368HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6384eyd3OXAZgV;
import oOOO0O0O.o0oOoOo.C6388R7N8DF4OVS;
import oOOO0O0O.o0oOoOoO.C6405cWbN6pumKk;
import oOOO0O0O.o0oOoo.C6410OyIbF7L6XB;
import oOOO0O0O.o0oo00o.C6466OooO0oo;
import oOOO0O0O.o0oo00oO.SJowARcXwM;
import oOOO0O0O.o0oooooO.C7146HISPj7KHQ7;
import oOOO0O0O.o0oooooo.C7164OooOOO0;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SplitChooseFileActivity extends ParentBaseActivity implements C6410OyIbF7L6XB {
    public static final /* synthetic */ int o0000OOO = 0;
    @Nullable
    private C6388R7N8DF4OVS adapter;
    @Nullable
    private C6405cWbN6pumKk binding;
    @Nullable
    private MasterDocsEntity fileHolderModel;
    @Nullable
    private String fileName;
    /* access modifiers changed from: private */
    public boolean finishLoad;
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<C7146HISPj7KHQ7> listPdfPages = new ArrayList<>();
    @Nullable
    private Menu menu;
    /* access modifiers changed from: private */
    @Nullable
    public String password;
    @Nullable
    private String pdfPath;
    @Nullable
    private String strAllPdfPictureDir;

    public static final void OooO(SplitChooseFileActivity splitChooseFileActivity) {
        EmptyRecyclerView emptyRecyclerView;
        EmptyRecyclerView emptyRecyclerView2;
        splitChooseFileActivity.adapter = new C6388R7N8DF4OVS(splitChooseFileActivity, splitChooseFileActivity.listPdfPages, splitChooseFileActivity);
        int i = splitChooseFileActivity.getResources().getBoolean(R.bool.isTablet) ? 6 : 3;
        C6405cWbN6pumKk cwbn6pumkk = splitChooseFileActivity.binding;
        if (!(cwbn6pumkk == null || (emptyRecyclerView2 = cwbn6pumkk.HISPj7KHQ7) == null)) {
            emptyRecyclerView2.setLayoutManager(new GridLayoutManager(i));
        }
        C6405cWbN6pumKk cwbn6pumkk2 = splitChooseFileActivity.binding;
        if (cwbn6pumkk2 != null && (emptyRecyclerView = cwbn6pumkk2.HISPj7KHQ7) != null) {
            emptyRecyclerView.setAdapter(splitChooseFileActivity.adapter);
        }
    }

    public static final void OooO0oO(SplitChooseFileActivity splitChooseFileActivity, String str, String str2) {
        splitChooseFileActivity.getClass();
        C6384eyd3OXAZgV instance = C6384eyd3OXAZgV.getInstance();
        if (instance != null) {
            C6388R7N8DF4OVS r7n8df4ovs = splitChooseFileActivity.adapter;
            instance.setArraylistSplit(r7n8df4ovs != null ? r7n8df4ovs.Wja3o2vx62() : null);
        }
        new SJowARcXwM(splitChooseFileActivity.fileHolderModel, splitChooseFileActivity, str, C6378HISPj7KHQ7.OooOOO0(), str2, (ArrayList) null, new C6466OooO0oo(splitChooseFileActivity, 2), new C6368HISPj7KHQ7(17), "", String.valueOf(splitChooseFileActivity.password), 32).show();
    }

    public static final void OooOO0(SplitChooseFileActivity splitChooseFileActivity, boolean z) {
        ProgressBar progressBar;
        LottieAnimationView lottieAnimationView;
        ProgressBar progressBar2;
        LottieAnimationView lottieAnimationView2;
        LottieAnimationView lottieAnimationView3;
        if (!z) {
            C6405cWbN6pumKk cwbn6pumkk = splitChooseFileActivity.binding;
            if (!(cwbn6pumkk == null || (lottieAnimationView3 = cwbn6pumkk.DxDJysLV5r) == null)) {
                HISPj7KHQ7.HISPj7KHQ7(lottieAnimationView3);
            }
            C6405cWbN6pumKk cwbn6pumkk2 = splitChooseFileActivity.binding;
            if (!(cwbn6pumkk2 == null || (lottieAnimationView2 = cwbn6pumkk2.DxDJysLV5r) == null)) {
                lottieAnimationView2.OyIbF7L6XB();
            }
            C6405cWbN6pumKk cwbn6pumkk3 = splitChooseFileActivity.binding;
            if (cwbn6pumkk3 != null && (progressBar2 = cwbn6pumkk3.BsUTWEAMAI) != null) {
                HISPj7KHQ7.HISPj7KHQ7(progressBar2);
                return;
            }
            return;
        }
        splitChooseFileActivity.getClass();
        int i = DeviceExtKt.HISPj7KHQ7;
        C6405cWbN6pumKk cwbn6pumkk4 = splitChooseFileActivity.binding;
        if (!(cwbn6pumkk4 == null || (lottieAnimationView = cwbn6pumkk4.DxDJysLV5r) == null)) {
            lottieAnimationView.setVisibility(0);
            C8064SJowARcXwM.Wja3o2vx62(lottieAnimationView, splitChooseFileActivity, "loading", 0, true);
        }
        C6405cWbN6pumKk cwbn6pumkk5 = splitChooseFileActivity.binding;
        if (cwbn6pumkk5 != null && (progressBar = cwbn6pumkk5.BsUTWEAMAI) != null) {
            HISPj7KHQ7.HISPj7KHQ7(progressBar);
        }
    }

    public final void OooOO0O(boolean z) {
        AppCompatTextView appCompatTextView;
        C6405cWbN6pumKk cwbn6pumkk = this.binding;
        if (cwbn6pumkk != null && (appCompatTextView = cwbn6pumkk.cWbN6pumKk) != null) {
            appCompatTextView.setEnabled(z);
            appCompatTextView.setClickable(z);
            appCompatTextView.setFocusable(z);
            appCompatTextView.setTextColor(Wja3o2vx62.getColor(appCompatTextView.getContext(), !z ? R.color.onboard_title_color : R.color.white));
        }
    }

    public final void Wja3o2vx62() {
        MenuItem item;
        int i;
        AppCompatTextView appCompatTextView;
        C7164OooOOO0 oooOOO0;
        TextView textView;
        C6388R7N8DF4OVS r7n8df4ovs = this.adapter;
        Integer num = null;
        ArrayList eyd3OXAZgV = r7n8df4ovs != null ? r7n8df4ovs.eyd3OXAZgV() : null;
        if (eyd3OXAZgV != null) {
            OooOO0O(!eyd3OXAZgV.isEmpty());
        }
        C6405cWbN6pumKk cwbn6pumkk = this.binding;
        if (!(cwbn6pumkk == null || (oooOOO0 = cwbn6pumkk.R7N8DF4OVS) == null || (textView = oooOOO0.cWbN6pumKk) == null)) {
            if (eyd3OXAZgV != null) {
                num = Integer.valueOf(eyd3OXAZgV.size());
            }
            textView.setText(getString(R.string.x_selected, new Object[]{String.valueOf(num)}));
        }
        C6405cWbN6pumKk cwbn6pumkk2 = this.binding;
        if (!(cwbn6pumkk2 == null || (appCompatTextView = cwbn6pumkk2.cWbN6pumKk) == null)) {
            appCompatTextView.setText(getString(R.string.tool_tittle_split, new Object[]{Integer.valueOf(eyd3OXAZgV != null ? eyd3OXAZgV.size() : 0)}));
        }
        Menu menu2 = this.menu;
        if (menu2 != null && (item = menu2.getItem(0)) != null) {
            if (eyd3OXAZgV == null || eyd3OXAZgV.size() != this.listPdfPages.size()) {
                C6388R7N8DF4OVS r7n8df4ovs2 = this.adapter;
                if (r7n8df4ovs2 != null) {
                    r7n8df4ovs2.HISPj7KHQ7 = false;
                }
                i = 2131231590;
            } else {
                C6388R7N8DF4OVS r7n8df4ovs3 = this.adapter;
                if (r7n8df4ovs3 != null) {
                    r7n8df4ovs3.HISPj7KHQ7 = true;
                }
                i = 2131231660;
            }
            item.setIcon(Wja3o2vx62.getDrawable(this, i));
        }
    }

    public final void onBackPressedCallback(boolean z) {
    }

    public final void onCreate(Bundle bundle) {
        Object obj;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        C7164OooOOO0 oooOOO0;
        AppCompatImageView appCompatImageView;
        C7164OooOOO0 oooOOO02;
        TextView textView;
        C7164OooOOO0 oooOOO03;
        AppCompatImageView appCompatImageView2;
        super.onCreate(bundle);
        FrameLayout frameLayout = null;
        View inflate = getLayoutInflater().inflate(R.layout.activity_split_choose_file, (ViewGroup) null, false);
        int i = R.id.chooser_recycler_view;
        EmptyRecyclerView emptyRecyclerView = (EmptyRecyclerView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.chooser_recycler_view, inflate);
        if (emptyRecyclerView != null) {
            i = R.id.continue_fl;
            FrameLayout frameLayout2 = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.continue_fl, inflate);
            if (frameLayout2 != null) {
                i = R.id.flNative;
                FrameLayout frameLayout3 = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.flNative, inflate);
                if (frameLayout3 != null) {
                    i = R.id.loadingViewFile;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.loadingViewFile, inflate);
                    if (lottieAnimationView != null) {
                        i = R.id.progress_bar;
                        ProgressBar progressBar = (ProgressBar) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.progress_bar, inflate);
                        if (progressBar != null) {
                            i = R.id.toolbar_container;
                            View OooOO0o = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.toolbar_container, inflate);
                            if (OooOO0o != null) {
                                C7164OooOOO0 HISPj7KHQ7 = C7164OooOOO0.HISPj7KHQ7(OooOO0o);
                                i = R.id.tv_continue;
                                AppCompatTextView appCompatTextView3 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tv_continue, inflate);
                                if (appCompatTextView3 != null) {
                                    C6405cWbN6pumKk cwbn6pumkk = new C6405cWbN6pumKk((ConstraintLayout) inflate, emptyRecyclerView, frameLayout2, frameLayout3, lottieAnimationView, progressBar, HISPj7KHQ7, appCompatTextView3);
                                    this.binding = cwbn6pumkk;
                                    setContentView((View) cwbn6pumkk.HISPj7KHQ7());
                                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(R.string.screen_split_pdf, this);
                                    StatusbarColorUpdate(Wja3o2vx62.getColor(this, R.color.app_background_color));
                                    this.strAllPdfPictureDir = Environment.getExternalStorageDirectory() + "/Pictures/AllPdf/tmp/";
                                    C6405cWbN6pumKk cwbn6pumkk2 = this.binding;
                                    if (!(cwbn6pumkk2 == null || (oooOOO03 = cwbn6pumkk2.R7N8DF4OVS) == null || (appCompatImageView2 = oooOOO03.eyd3OXAZgV) == null)) {
                                        HISPj7KHQ7.HISPj7KHQ7(appCompatImageView2);
                                    }
                                    C6405cWbN6pumKk cwbn6pumkk3 = this.binding;
                                    if (!(cwbn6pumkk3 == null || (oooOOO02 = cwbn6pumkk3.R7N8DF4OVS) == null || (textView = oooOOO02.cWbN6pumKk) == null)) {
                                        textView.setText(getString(R.string.x_selected, new Object[]{"0"}));
                                    }
                                    C6405cWbN6pumKk cwbn6pumkk4 = this.binding;
                                    if (!(cwbn6pumkk4 == null || (oooOOO0 = cwbn6pumkk4.R7N8DF4OVS) == null || (appCompatImageView = oooOOO0.Wja3o2vx62) == null)) {
                                        HISPj7KHQ7.eyd3OXAZgV(appCompatImageView, new C6466OooO0oo(this, 1));
                                    }
                                    C6405cWbN6pumKk cwbn6pumkk5 = this.binding;
                                    if (!(cwbn6pumkk5 == null || (appCompatTextView2 = cwbn6pumkk5.cWbN6pumKk) == null)) {
                                        appCompatTextView2.setText(getString(R.string.tool_tittle_split, new Object[]{0}));
                                    }
                                    C6405cWbN6pumKk cwbn6pumkk6 = this.binding;
                                    if (!(cwbn6pumkk6 == null || (appCompatTextView = cwbn6pumkk6.cWbN6pumKk) == null)) {
                                        HISPj7KHQ7.eyd3OXAZgV(appCompatTextView, new C6466OooO0oo(this, 0));
                                    }
                                    Intent intent = getIntent();
                                    if (intent != null) {
                                        String eyd3OXAZgV = C6378HISPj7KHQ7.eyd3OXAZgV();
                                        if (Build.VERSION.SDK_INT >= 33) {
                                            obj = intent.getSerializableExtra(eyd3OXAZgV, MasterDocsEntity.class);
                                        } else {
                                            Serializable serializableExtra = intent.getSerializableExtra(eyd3OXAZgV);
                                            if (!(serializableExtra instanceof MasterDocsEntity)) {
                                                serializableExtra = null;
                                            }
                                            obj = (MasterDocsEntity) serializableExtra;
                                        }
                                        MasterDocsEntity masterDocsEntity = (MasterDocsEntity) obj;
                                        if (masterDocsEntity != null) {
                                            this.fileHolderModel = masterDocsEntity;
                                            this.fileName = masterDocsEntity.getName();
                                            this.pdfPath = masterDocsEntity.getFilePath();
                                            Uri fromFile = Uri.fromFile(new File(masterDocsEntity.getFilePath()));
                                            C8255OooO0o0.OooOO0o(fromFile, "fromFile(...)");
                                            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(this), (C9869SJowARcXwM) null, (CoroutineStart) null, new SplitChooseFileActivity$loadPdfThumbnails$1(this, fromFile, (C9872eyd3OXAZgV<? super SplitChooseFileActivity$loadPdfThumbnails$1>) null), 3);
                                        }
                                    }
                                    Intent intent2 = getIntent();
                                    this.password = intent2 != null ? intent2.getStringExtra(C6378HISPj7KHQ7.DxDJysLV5r()) : null;
                                    AdsControlModel HISPj7KHQ72 = eyd3OXAZgV.HISPj7KHQ7();
                                    String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.screen_split_pdf, this);
                                    String smallType = HISPj7KHQ72.getType().getSmallType();
                                    boolean nativeBannerEnabled = HISPj7KHQ72.getControl().getSplitPdfScreen().getNativeBannerEnabled();
                                    ViewGroup Wja3o2vx62 = AdsLocalExtKt.Wja3o2vx62(this, HISPj7KHQ72.getType().getSmallType(), (String) null, 6);
                                    C6405cWbN6pumKk cwbn6pumkk7 = this.binding;
                                    if (cwbn6pumkk7 != null) {
                                        frameLayout = cwbn6pumkk7.eyd3OXAZgV;
                                    }
                                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO(this, OooOo0o, smallType, nativeBannerEnabled, Wja3o2vx62, frameLayout, false, new C6368HISPj7KHQ7(15), new C6368HISPj7KHQ7(16), 1808);
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final boolean onCreateOptionsMenu(Menu menu2) {
        C8255OooO0o0.OooOOO0(menu2, "menu");
        getMenuInflater().inflate(R.menu.menu_activity_select, menu2);
        this.menu = menu2;
        return true;
    }

    public final void onDestroy() {
        super.onDestroy();
        C5505OooOOO0.OoooooO(this.strAllPdfPictureDir);
        this.adapter = null;
        this.menu = null;
        this.fileName = null;
        this.strAllPdfPictureDir = null;
        this.fileHolderModel = null;
        this.pdfPath = null;
        this.binding = null;
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        AppCompatTextView appCompatTextView;
        C7164OooOOO0 oooOOO0;
        TextView textView;
        MenuItem item;
        MenuItem item2;
        C8255OooO0o0.OooOOO0(menuItem, "item");
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            getOnBackPressedDispatcher().OyIbF7L6XB();
        } else if (itemId == R.id.item_select_all && this.finishLoad) {
            C6388R7N8DF4OVS r7n8df4ovs = this.adapter;
            int i = 0;
            if (r7n8df4ovs == null || !r7n8df4ovs.HISPj7KHQ7) {
                if (r7n8df4ovs != null) {
                    r7n8df4ovs.DxDJysLV5r();
                }
                Menu menu2 = this.menu;
                if (!(menu2 == null || (item = menu2.getItem(0)) == null)) {
                    item.setIcon(Wja3o2vx62.getDrawable(this, 2131231660));
                }
                OooOO0O(true);
            } else {
                r7n8df4ovs.BsUTWEAMAI();
                Menu menu3 = this.menu;
                if (!(menu3 == null || (item2 = menu3.getItem(0)) == null)) {
                    item2.setIcon(Wja3o2vx62.getDrawable(this, 2131231590));
                }
                OooOO0O(false);
            }
            C6405cWbN6pumKk cwbn6pumkk = this.binding;
            if (!(cwbn6pumkk == null || (oooOOO0 = cwbn6pumkk.R7N8DF4OVS) == null || (textView = oooOOO0.cWbN6pumKk) == null)) {
                C6388R7N8DF4OVS r7n8df4ovs2 = this.adapter;
                textView.setText(getString(R.string.x_selected, new Object[]{String.valueOf(r7n8df4ovs2 != null ? Integer.valueOf(r7n8df4ovs2.eyd3OXAZgV().size()) : null)}));
            }
            C6405cWbN6pumKk cwbn6pumkk2 = this.binding;
            if (!(cwbn6pumkk2 == null || (appCompatTextView = cwbn6pumkk2.cWbN6pumKk) == null)) {
                C6388R7N8DF4OVS r7n8df4ovs3 = this.adapter;
                if (r7n8df4ovs3 != null) {
                    i = r7n8df4ovs3.eyd3OXAZgV().size();
                }
                appCompatTextView.setText(getString(R.string.tool_tittle_split, new Object[]{Integer.valueOf(i)}));
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public final void onResume() {
        C6405cWbN6pumKk cwbn6pumkk;
        FrameLayout frameLayout;
        C6405cWbN6pumKk cwbn6pumkk2;
        FrameLayout frameLayout2;
        super.onResume();
        if (PreferenceHolder.INSTANCE.isSubscribed(this) && (cwbn6pumkk = this.binding) != null && (frameLayout = cwbn6pumkk.eyd3OXAZgV) != null && frameLayout.getVisibility() == 0 && (cwbn6pumkk2 = this.binding) != null && (frameLayout2 = cwbn6pumkk2.eyd3OXAZgV) != null) {
            HISPj7KHQ7.HISPj7KHQ7(frameLayout2);
        }
    }
}
