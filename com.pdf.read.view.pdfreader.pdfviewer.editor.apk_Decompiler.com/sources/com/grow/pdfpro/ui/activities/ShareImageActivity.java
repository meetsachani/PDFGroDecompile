package com.grow.pdfpro.ui.activities;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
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
import kotlin.Unit;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.Oooo0o0.C0618HISPj7KHQ7;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oOoO.C6368HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6384eyd3OXAZgV;
import oOOO0O0O.o0oOoOo.C6388R7N8DF4OVS;
import oOOO0O0O.o0oOoOoO.C6402R7N8DF4OVS;
import oOOO0O0O.o0oOoo.C6410OyIbF7L6XB;
import oOOO0O0O.o0oo00o.C6465OooO0oO;
import oOOO0O0O.o0oo00oO.SJowARcXwM;
import oOOO0O0O.o0oooooO.C7146HISPj7KHQ7;
import oOOO0O0O.o0oooooo.C7164OooOOO0;
import oOOO0O0O.oO0Ooooo.C8064SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ShareImageActivity extends ParentBaseActivity implements C6410OyIbF7L6XB {
    public static final /* synthetic */ int o0000OOO = 0;
    /* access modifiers changed from: private */
    public final String TAG = "ShareImageActivity";
    @Nullable
    private C6388R7N8DF4OVS adapter;
    @Nullable
    private C6402R7N8DF4OVS binding;
    @Nullable
    private MasterDocsEntity fileHolderModel;
    /* access modifiers changed from: private */
    @Nullable
    public String fileName;
    /* access modifiers changed from: private */
    public boolean finishLoad;
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<C7146HISPj7KHQ7> listPdfPages = new ArrayList<>();
    @Nullable
    private Context mContext;
    @Nullable
    private Menu menu;
    /* access modifiers changed from: private */
    @Nullable
    public String password;
    @Nullable
    private String strAllPdfPictureDir;
    private int toolType = 1;

    public static Unit OooO0o(ShareImageActivity shareImageActivity) {
        C6384eyd3OXAZgV instance = C6384eyd3OXAZgV.getInstance();
        if (instance != null) {
            C6388R7N8DF4OVS r7n8df4ovs = shareImageActivity.adapter;
            instance.setArraylistPdfToImage(r7n8df4ovs != null ? r7n8df4ovs.eyd3OXAZgV() : null);
        }
        new SJowARcXwM((MasterDocsEntity) null, shareImageActivity, shareImageActivity.getString(R.string.converting_pdf), C6378HISPj7KHQ7.OooO(), (String) null, (ArrayList) null, new C6465OooO0oO(shareImageActivity, 2), new C6368HISPj7KHQ7(14), (String) null, (String) null, 817).show();
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00a3, code lost:
        r0 = r0.getSelectPdfScreen();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static kotlin.Unit OooO0o0(com.grow.pdfpro.ui.activities.ShareImageActivity r9, android.view.View r10) {
        /*
            java.lang.String r0 = "it"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            int r10 = r9.toolType
            int r0 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooOO0o()
            r1 = 0
            if (r10 != r0) goto L_0x0086
            oOOO0O0O.o0oOoOo.R7N8DF4OVS r10 = r9.adapter
            if (r10 == 0) goto L_0x00c2
            java.util.ArrayList r10 = r10.eyd3OXAZgV()
            int r0 = r10.size()
            r2 = 50
            if (r0 >= r2) goto L_0x0077
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r10 = r10.iterator()
        L_0x0027:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto L_0x0056
            java.lang.Object r1 = r10.next()
            oOOO0O0O.o0oooooO.HISPj7KHQ7 r1 = (oOOO0O0O.o0oooooO.C7146HISPj7KHQ7) r1
            if (r1 == 0) goto L_0x0027
            android.net.Uri r1 = r1.Wja3o2vx62
            if (r1 == 0) goto L_0x0027
            java.lang.String r1 = r1.getPath()
            if (r1 == 0) goto L_0x0027
            java.lang.String r2 = r9.getPackageName()
            java.lang.String r3 = ".provider"
            java.lang.String r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r2, r3)
            java.io.File r3 = new java.io.File
            r3.<init>(r1)
            android.net.Uri r1 = androidx.core.content.FileProvider.getUriForFile(r9, r2, r3)
            r0.add(r1)
            goto L_0x0027
        L_0x0056:
            android.content.Intent r10 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.SEND_MULTIPLE"
            r10.<init>(r1)
            r1 = 2131953667(0x7f130803, float:1.9543811E38)
            java.lang.String r1 = r9.getString(r1)
            java.lang.String r2 = "android.intent.extra.SUBJECT"
            r10.putExtra(r2, r1)
            java.lang.String r1 = "image/jpeg"
            r10.setType(r1)
            java.lang.String r1 = "android.intent.extra.STREAM"
            r10.putParcelableArrayListExtra(r1, r0)
            r9.startActivity(r10)
            goto L_0x00c2
        L_0x0077:
            r10 = 2131953759(0x7f13085f, float:1.9543998E38)
            java.lang.String r10 = r9.getString(r10)
            android.widget.Toast r9 = android.widget.Toast.makeText(r9, r10, r1)
            r9.show()
            goto L_0x00c2
        L_0x0086:
            int r0 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooO()
            if (r10 != r0) goto L_0x00c2
            oOOO0O0O.o00OoOO0.Oooo000 r10 = new oOOO0O0O.o00OoOO0.Oooo000
            r0 = 5
            r10.<init>(r9, r0)
            r0 = 2131953170(0x7f130612, float:1.9542803E38)
            java.lang.String r3 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r0, r9)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel r0 = oOOO0O0O.o.eyd3OXAZgV.HISPj7KHQ7()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control r0 = r0.getControl()
            if (r0 == 0) goto L_0x00b2
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$SelectPdf r0 = r0.getSelectPdfScreen()
            if (r0 == 0) goto L_0x00b2
            boolean r0 = r0.getInterstitialEnabled()
            r2 = 1
            if (r0 != r2) goto L_0x00b2
            r5 = r2
            goto L_0x00b3
        L_0x00b2:
            r5 = r1
        L_0x00b3:
            oOOO0O0O.o0oo00o.cWbN6pumKk r7 = new oOOO0O0O.o0oo00o.cWbN6pumKk
            r0 = 1
            r7.<init>(r10, r0)
            r6 = 0
            r8 = 112(0x70, float:1.57E-43)
            java.lang.String r4 = "gen"
            r2 = r9
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOoo(r2, r3, r4, r5, r6, r7, r8)
        L_0x00c2:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.pdfpro.ui.activities.ShareImageActivity.OooO0o0(com.grow.pdfpro.ui.activities.ShareImageActivity, android.view.View):kotlin.Unit");
    }

    public static final void OooOO0o(ShareImageActivity shareImageActivity) {
        EmptyRecyclerView emptyRecyclerView;
        EmptyRecyclerView emptyRecyclerView2;
        shareImageActivity.adapter = new C6388R7N8DF4OVS(shareImageActivity, shareImageActivity.listPdfPages, shareImageActivity);
        int i = shareImageActivity.getResources().getBoolean(R.bool.isTablet) ? 6 : 3;
        C6402R7N8DF4OVS r7n8df4ovs = shareImageActivity.binding;
        if (!(r7n8df4ovs == null || (emptyRecyclerView2 = r7n8df4ovs.HISPj7KHQ7) == null)) {
            emptyRecyclerView2.setLayoutManager(new GridLayoutManager(i));
        }
        C6402R7N8DF4OVS r7n8df4ovs2 = shareImageActivity.binding;
        if (r7n8df4ovs2 != null && (emptyRecyclerView = r7n8df4ovs2.HISPj7KHQ7) != null) {
            emptyRecyclerView.setAdapter(shareImageActivity.adapter);
        }
    }

    public final void OooOOO(boolean z) {
        ProgressBar progressBar;
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        ProgressBar progressBar2;
        LottieAnimationView lottieAnimationView3;
        if (!z) {
            C6402R7N8DF4OVS r7n8df4ovs = this.binding;
            if (!(r7n8df4ovs == null || (lottieAnimationView3 = r7n8df4ovs.DxDJysLV5r) == null)) {
                HISPj7KHQ7.HISPj7KHQ7(lottieAnimationView3);
            }
            C6402R7N8DF4OVS r7n8df4ovs2 = this.binding;
            if (!(r7n8df4ovs2 == null || (progressBar2 = r7n8df4ovs2.BsUTWEAMAI) == null)) {
                HISPj7KHQ7.HISPj7KHQ7(progressBar2);
            }
            C6402R7N8DF4OVS r7n8df4ovs3 = this.binding;
            if (r7n8df4ovs3 != null && (lottieAnimationView2 = r7n8df4ovs3.DxDJysLV5r) != null) {
                lottieAnimationView2.OyIbF7L6XB();
                return;
            }
            return;
        }
        int i = DeviceExtKt.HISPj7KHQ7;
        C6402R7N8DF4OVS r7n8df4ovs4 = this.binding;
        if (!(r7n8df4ovs4 == null || (lottieAnimationView = r7n8df4ovs4.DxDJysLV5r) == null)) {
            lottieAnimationView.setVisibility(0);
            C8064SJowARcXwM.Wja3o2vx62(lottieAnimationView, this, "loading", 0, true);
        }
        C6402R7N8DF4OVS r7n8df4ovs5 = this.binding;
        if (r7n8df4ovs5 != null && (progressBar = r7n8df4ovs5.BsUTWEAMAI) != null) {
            HISPj7KHQ7.HISPj7KHQ7(progressBar);
        }
    }

    public final void OooOOO0() {
        C7164OooOOO0 oooOOO0;
        TextView textView;
        AppCompatTextView appCompatTextView;
        C6388R7N8DF4OVS r7n8df4ovs = this.adapter;
        boolean z = false;
        int size = r7n8df4ovs != null ? r7n8df4ovs.eyd3OXAZgV().size() : 0;
        if (size > 0) {
            z = true;
        }
        C6402R7N8DF4OVS r7n8df4ovs2 = this.binding;
        if (!(r7n8df4ovs2 == null || (appCompatTextView = r7n8df4ovs2.cWbN6pumKk) == null)) {
            appCompatTextView.setAlpha(size != 1 ? 1.0f : 0.9f);
            appCompatTextView.setEnabled(z);
            appCompatTextView.setClickable(z);
            appCompatTextView.setFocusable(z);
            appCompatTextView.setTextColor(Wja3o2vx62.getColor(appCompatTextView.getContext(), size == 0 ? R.color.onboard_title_color : R.color.white));
            appCompatTextView.setText(size == 0 ? getString(R.string.Save_as_image) : getString(R.string.Save_image_x, new Object[]{String.valueOf(size)}));
        }
        C6402R7N8DF4OVS r7n8df4ovs3 = this.binding;
        if (r7n8df4ovs3 != null && (oooOOO0 = r7n8df4ovs3.R7N8DF4OVS) != null && (textView = oooOOO0.cWbN6pumKk) != null) {
            textView.setText(getString(R.string.x_selected, new Object[]{String.valueOf(size)}));
        }
    }

    public final void Wja3o2vx62() {
        MenuItem item;
        int i;
        OooOOO0();
        C6388R7N8DF4OVS r7n8df4ovs = this.adapter;
        int size = r7n8df4ovs != null ? r7n8df4ovs.eyd3OXAZgV().size() : 0;
        Menu menu2 = this.menu;
        if (menu2 != null && (item = menu2.getItem(0)) != null) {
            if (size == this.listPdfPages.size()) {
                C6388R7N8DF4OVS r7n8df4ovs2 = this.adapter;
                if (r7n8df4ovs2 != null) {
                    r7n8df4ovs2.HISPj7KHQ7 = true;
                }
                i = 2131231660;
            } else {
                C6388R7N8DF4OVS r7n8df4ovs3 = this.adapter;
                if (r7n8df4ovs3 != null) {
                    r7n8df4ovs3.HISPj7KHQ7 = false;
                }
                i = 2131231590;
            }
            item.setIcon(Wja3o2vx62.getDrawable(this, i));
        }
    }

    public final void onBackPressedCallback(boolean z) {
    }

    public final void onCreate(Bundle bundle) {
        Object obj;
        String filePath;
        AppCompatTextView appCompatTextView;
        C7164OooOOO0 oooOOO0;
        TextView textView;
        C7164OooOOO0 oooOOO02;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView2;
        C7164OooOOO0 oooOOO03;
        AppCompatImageView appCompatImageView2;
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_share_image, (ViewGroup) null, false);
        int i = R.id.chooser_recycler_view;
        EmptyRecyclerView emptyRecyclerView = (EmptyRecyclerView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.chooser_recycler_view, inflate);
        if (emptyRecyclerView != null) {
            i = R.id.continue_fl;
            FrameLayout frameLayout = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.continue_fl, inflate);
            if (frameLayout != null) {
                i = R.id.flNative;
                FrameLayout frameLayout2 = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.flNative, inflate);
                if (frameLayout2 != null) {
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
                                    C6402R7N8DF4OVS r7n8df4ovs = new C6402R7N8DF4OVS((ConstraintLayout) inflate, emptyRecyclerView, frameLayout, frameLayout2, lottieAnimationView, progressBar, HISPj7KHQ7, appCompatTextView3);
                                    this.binding = r7n8df4ovs;
                                    setContentView((View) r7n8df4ovs.HISPj7KHQ7());
                                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(R.string.screen_select_pdf, this);
                                    StatusbarColorUpdate(Wja3o2vx62.getColor(this, R.color.app_background_color));
                                    this.mContext = this;
                                    this.strAllPdfPictureDir = Environment.getExternalStorageDirectory() + "/Pictures/AllPdf/tmp/";
                                    C0618HISPj7KHQ7 supportActionBar = getSupportActionBar();
                                    if (supportActionBar != null) {
                                        supportActionBar.OooO0Oo(true);
                                        supportActionBar.OooO0o0();
                                    }
                                    C6402R7N8DF4OVS r7n8df4ovs2 = this.binding;
                                    if (!(r7n8df4ovs2 == null || (oooOOO03 = r7n8df4ovs2.R7N8DF4OVS) == null || (appCompatImageView2 = oooOOO03.Wja3o2vx62) == null)) {
                                        HISPj7KHQ7.eyd3OXAZgV(appCompatImageView2, new C6465OooO0oO(this, 0));
                                    }
                                    C6402R7N8DF4OVS r7n8df4ovs3 = this.binding;
                                    if (!(r7n8df4ovs3 == null || (appCompatTextView2 = r7n8df4ovs3.cWbN6pumKk) == null)) {
                                        HISPj7KHQ7.eyd3OXAZgV(appCompatTextView2, new C6465OooO0oO(this, 1));
                                    }
                                    C6402R7N8DF4OVS r7n8df4ovs4 = this.binding;
                                    if (!(r7n8df4ovs4 == null || (oooOOO02 = r7n8df4ovs4.R7N8DF4OVS) == null || (appCompatImageView = oooOOO02.eyd3OXAZgV) == null)) {
                                        HISPj7KHQ7.HISPj7KHQ7(appCompatImageView);
                                    }
                                    C6402R7N8DF4OVS r7n8df4ovs5 = this.binding;
                                    if (!(r7n8df4ovs5 == null || (oooOOO0 = r7n8df4ovs5.R7N8DF4OVS) == null || (textView = oooOOO0.cWbN6pumKk) == null)) {
                                        textView.setText(getString(R.string.x_selected, new Object[]{"0"}));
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
                                        this.fileHolderModel = (MasterDocsEntity) obj;
                                        this.toolType = intent.getIntExtra(C6378HISPj7KHQ7.OooOOO(), 1);
                                        this.password = intent.getStringExtra(C6378HISPj7KHQ7.DxDJysLV5r());
                                        C6402R7N8DF4OVS r7n8df4ovs6 = this.binding;
                                        if (!(r7n8df4ovs6 == null || (appCompatTextView = r7n8df4ovs6.cWbN6pumKk) == null)) {
                                            appCompatTextView.setText(this.toolType == C6378HISPj7KHQ7.OooOO0o() ? R.string.str_action_share : R.string.tool_tittle_pdf_to_image);
                                        }
                                        MasterDocsEntity masterDocsEntity = this.fileHolderModel;
                                        this.fileName = masterDocsEntity != null ? masterDocsEntity.getName() : null;
                                        MasterDocsEntity masterDocsEntity2 = this.fileHolderModel;
                                        if (!(masterDocsEntity2 == null || (filePath = masterDocsEntity2.getFilePath()) == null)) {
                                            Uri fromFile = Uri.fromFile(new File(filePath));
                                            C8255OooO0o0.OooOO0(fromFile);
                                            OooOOO(true);
                                            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(this), (C9869SJowARcXwM) null, (CoroutineStart) null, new ShareImageActivity$loadPdfThumbnails$1(this, fromFile, (C9872eyd3OXAZgV<? super ShareImageActivity$loadPdfThumbnails$1>) null), 3);
                                        }
                                    }
                                    C6402R7N8DF4OVS r7n8df4ovs7 = this.binding;
                                    if (r7n8df4ovs7 != null) {
                                        AdsControlModel HISPj7KHQ72 = eyd3OXAZgV.HISPj7KHQ7();
                                        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO(this, C3607eyd3OXAZgV.OooOo0o(R.string.screen_select_pdf, this), HISPj7KHQ72.getType().getSmallType(), HISPj7KHQ72.getControl().getSelectPdfScreen().getNativeBannerEnabled(), AdsLocalExtKt.Wja3o2vx62(this, HISPj7KHQ72.getType().getSmallType(), (String) null, 6), r7n8df4ovs7.eyd3OXAZgV, false, new C6368HISPj7KHQ7(12), new C6368HISPj7KHQ7(13), 1808);
                                        return;
                                    }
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
        this.menu = menu2;
        getMenuInflater().inflate(R.menu.menu_activity_select, menu2);
        return true;
    }

    public final void onDestroy() {
        super.onDestroy();
        String str = this.TAG;
        String str2 = this.strAllPdfPictureDir;
        Log.d(str, "Deleting temp dir " + str2);
        C5505OooOOO0.OoooooO(this.strAllPdfPictureDir);
        this.adapter = null;
        this.mContext = null;
        this.fileName = null;
        this.strAllPdfPictureDir = null;
        this.fileHolderModel = null;
        this.menu = null;
        this.binding = null;
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        AppCompatTextView appCompatTextView;
        MenuItem item;
        AppCompatTextView appCompatTextView2;
        MenuItem item2;
        C8255OooO0o0.OooOOO0(menuItem, "item");
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            getOnBackPressedDispatcher().OyIbF7L6XB();
        } else if (itemId == R.id.item_select_all && this.finishLoad) {
            C6388R7N8DF4OVS r7n8df4ovs = this.adapter;
            if (r7n8df4ovs == null || !r7n8df4ovs.HISPj7KHQ7) {
                if (r7n8df4ovs != null) {
                    r7n8df4ovs.DxDJysLV5r();
                }
                Menu menu2 = this.menu;
                if (!(menu2 == null || (item = menu2.getItem(0)) == null)) {
                    item.setIcon(Wja3o2vx62.getDrawable(this, 2131231660));
                }
                C6402R7N8DF4OVS r7n8df4ovs2 = this.binding;
                if (!(r7n8df4ovs2 == null || (appCompatTextView = r7n8df4ovs2.cWbN6pumKk) == null)) {
                    appCompatTextView.setEnabled(true);
                    appCompatTextView.setClickable(true);
                    appCompatTextView.setFocusable(true);
                }
            } else {
                r7n8df4ovs.BsUTWEAMAI();
                Menu menu3 = this.menu;
                if (!(menu3 == null || (item2 = menu3.getItem(0)) == null)) {
                    item2.setIcon(Wja3o2vx62.getDrawable(this, 2131231590));
                }
                C6402R7N8DF4OVS r7n8df4ovs3 = this.binding;
                if (!(r7n8df4ovs3 == null || (appCompatTextView2 = r7n8df4ovs3.cWbN6pumKk) == null)) {
                    appCompatTextView2.setEnabled(false);
                    appCompatTextView2.setClickable(false);
                    appCompatTextView2.setFocusable(false);
                }
            }
            OooOOO0();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public final void onResume() {
        C6402R7N8DF4OVS r7n8df4ovs;
        FrameLayout frameLayout;
        C6402R7N8DF4OVS r7n8df4ovs2;
        FrameLayout frameLayout2;
        super.onResume();
        if (PreferenceHolder.INSTANCE.isSubscribed(this) && (r7n8df4ovs = this.binding) != null && (frameLayout = r7n8df4ovs.eyd3OXAZgV) != null && frameLayout.getVisibility() == 0 && (r7n8df4ovs2 = this.binding) != null && (frameLayout2 = r7n8df4ovs2.eyd3OXAZgV) != null) {
            HISPj7KHQ7.HISPj7KHQ7(frameLayout2);
        }
    }
}
