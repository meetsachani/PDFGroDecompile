package com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.C0369OooO0o0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.eventbus.EventBusCommand;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.eventbus.LoadAutoIntClickEvent;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.eventbus.ReloadDocumentEvent;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.eventbus.RemoveFavoriteEvent;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.eventbus.SetSortingEvent;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.di.vm.MasterDataViewModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.o00OoO.C2382OooO0Oo;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoOo0.C6391HISPj7KHQ7;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.o0oooOo.C7034Wja3o2vx62;
import oOOO0O0O.o0oooOo.C7035eyd3OXAZgV;
import oOOO0O0O.o0oooOoO.C7036BsUTWEAMAI;
import oOOO0O0O.o0oooo.C7098Wja3o2vx62;
import oOOO0O0O.o0oooo00.C7116OooO0oO;
import oOOO0O0O.o0oooo0O.C7136eyd3OXAZgV;
import oOOO0O0O.oO00000o.Wja3o2vx62;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000O0O.R7N8DF4OVS;
import oOOO0O0O.oO000Ooo.C7220OooOOOo;
import oOOO0O0O.oO000Ooo.C7225OooOo0O;
import oOOO0O0O.oO000o0.C7237OooO0Oo;
import oOOO0O0O.oO000oOo.C7245R7N8DF4OVS;
import oOOO0O0O.oO0OO0oo.C7776cWbN6pumKk;
import oOOO0O0O.oO0Oo0oo.C7939eyd3OXAZgV;
import oOOO0O0O.oO0Ooo0O.C8007eyd3OXAZgV;
import oOOO0O0O.oO0oO0.OooOOOO;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oOOO0OO.C9203BsUTWEAMAI;
import oOOO0O0O.oOOO0OO.C9210OooO0o0;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MasterDocsFragment extends C7136eyd3OXAZgV implements C8007eyd3OXAZgV, C7245R7N8DF4OVS, C7035eyd3OXAZgV {
    /* access modifiers changed from: private */
    @Nullable
    public ArrayList<MasterDocsEntity> arrayList = new ArrayList<>();
    /* access modifiers changed from: private */
    @Nullable
    public C7220OooOOOo binding;
    @Nullable
    private C2382OooO0Oo concatAdapter;
    @Nullable
    private R7N8DF4OVS confirmDeleteDialog;
    @Nullable
    private DxDJysLV5r defaultSetLauncher;
    @Nullable
    private DxDJysLV5r documentViewLauncher;
    @NotNull
    private final C8218SJowARcXwM documentViewModel$delegate = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.NONE, new MasterDocsFragment$special$$inlined$viewModel$default$2(this, (C9249HISPj7KHQ7) null, new MasterDocsFragment$special$$inlined$viewModel$default$1(this), (Function0) null, (Function0) null));
    /* access modifiers changed from: private */
    @Nullable
    public com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 masterAdapter;
    @Nullable
    private C7116OooO0oO permissionAdapter;
    @NotNull
    private cWbN6pumKk permissionManager = new Object();

    public static void BsUTWEAMAI(MasterDocsFragment masterDocsFragment) {
        ProgressBar progressBar;
        C7220OooOOOo oooOOOo = masterDocsFragment.binding;
        if (oooOOOo != null && (progressBar = oooOOOo.DxDJysLV5r) != null) {
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(progressBar);
        }
    }

    public static final void OooO0Oo(MasterDocsFragment masterDocsFragment, int i) {
        C7225OooOo0O oooOo0O;
        TextView textView;
        C7225OooOo0O oooOo0O2;
        TextView textView2;
        C7225OooOo0O oooOo0O3;
        AppCompatImageView appCompatImageView;
        C7225OooOo0O oooOo0O4;
        TextView textView3;
        C7225OooOo0O oooOo0O5;
        AppCompatImageView appCompatImageView2;
        C7225OooOo0O oooOo0O6;
        TextView textView4;
        C7225OooOo0O oooOo0O7;
        TextView textView5;
        C7225OooOo0O oooOo0O8;
        TextView textView6;
        C7225OooOo0O oooOo0O9;
        AppCompatImageView appCompatImageView3;
        C7225OooOo0O oooOo0O10;
        TextView textView7;
        C7225OooOo0O oooOo0O11;
        TextView textView8;
        C7225OooOo0O oooOo0O12;
        ConstraintLayout constraintLayout;
        C7220OooOOOo oooOOOo = masterDocsFragment.binding;
        if (!(oooOOOo == null || (oooOo0O12 = oooOOOo.Wja3o2vx62) == null || (constraintLayout = oooOo0O12.Wja3o2vx62) == null)) {
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(constraintLayout);
        }
        if (i == 0) {
            C7220OooOOOo oooOOOo2 = masterDocsFragment.binding;
            if (!(oooOOOo2 == null || (oooOo0O3 = oooOOOo2.Wja3o2vx62) == null || (appCompatImageView = oooOo0O3.HISPj7KHQ7) == null)) {
                OooO0O0.OooOoOO(appCompatImageView, R.drawable.image_no_data_found);
            }
            C7220OooOOOo oooOOOo3 = masterDocsFragment.binding;
            if (!(oooOOOo3 == null || (oooOo0O2 = oooOOOo3.Wja3o2vx62) == null || (textView2 = oooOo0O2.DxDJysLV5r) == null)) {
                textView2.setVisibility(8);
            }
            C7220OooOOOo oooOOOo4 = masterDocsFragment.binding;
            if (oooOOOo4 != null && (oooOo0O = oooOOOo4.Wja3o2vx62) != null && (textView = oooOo0O.eyd3OXAZgV) != null) {
                textView.setText(R.string.no_files);
            }
        } else if (i == 1) {
            C7220OooOOOo oooOOOo5 = masterDocsFragment.binding;
            if (!(oooOOOo5 == null || (oooOo0O7 = oooOOOo5.Wja3o2vx62) == null || (textView5 = oooOo0O7.DxDJysLV5r) == null)) {
                textView5.setVisibility(0);
            }
            C7220OooOOOo oooOOOo6 = masterDocsFragment.binding;
            if (!(oooOOOo6 == null || (oooOo0O6 = oooOOOo6.Wja3o2vx62) == null || (textView4 = oooOo0O6.DxDJysLV5r) == null)) {
                textView4.setText(R.string.no_recent);
            }
            C7220OooOOOo oooOOOo7 = masterDocsFragment.binding;
            if (!(oooOOOo7 == null || (oooOo0O5 = oooOOOo7.Wja3o2vx62) == null || (appCompatImageView2 = oooOo0O5.HISPj7KHQ7) == null)) {
                appCompatImageView2.setImageResource(R.drawable.image_no_data_found);
            }
            C7220OooOOOo oooOOOo8 = masterDocsFragment.binding;
            if (oooOOOo8 != null && (oooOo0O4 = oooOOOo8.Wja3o2vx62) != null && (textView3 = oooOo0O4.eyd3OXAZgV) != null) {
                textView3.setText(R.string.no_recent_desc);
            }
        } else if (i == 2) {
            C7220OooOOOo oooOOOo9 = masterDocsFragment.binding;
            if (!(oooOOOo9 == null || (oooOo0O11 = oooOOOo9.Wja3o2vx62) == null || (textView8 = oooOo0O11.DxDJysLV5r) == null)) {
                textView8.setVisibility(0);
            }
            C7220OooOOOo oooOOOo10 = masterDocsFragment.binding;
            if (!(oooOOOo10 == null || (oooOo0O10 = oooOOOo10.Wja3o2vx62) == null || (textView7 = oooOo0O10.DxDJysLV5r) == null)) {
                textView7.setText(R.string.no_favorites);
            }
            C7220OooOOOo oooOOOo11 = masterDocsFragment.binding;
            if (!(oooOOOo11 == null || (oooOo0O9 = oooOOOo11.Wja3o2vx62) == null || (appCompatImageView3 = oooOo0O9.HISPj7KHQ7) == null)) {
                appCompatImageView3.setImageResource(R.drawable.image_no_data_found);
            }
            C7220OooOOOo oooOOOo12 = masterDocsFragment.binding;
            if (oooOOOo12 != null && (oooOo0O8 = oooOOOo12.Wja3o2vx62) != null && (textView6 = oooOo0O8.eyd3OXAZgV) != null) {
                textView6.setText(R.string.no_favorites_desc);
            }
        }
    }

    public static Unit OyIbF7L6XB(MasterDocsFragment masterDocsFragment, int i, MasterDocsEntity.AdContent adContent, boolean z) {
        C8255OooO0o0.OooOOO0(adContent, "adContentNew");
        com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 hISPj7KHQ7 = masterDocsFragment.masterAdapter;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.OooO0OO(i, adContent);
        }
        return Unit.INSTANCE;
    }

    public static Unit R7N8DF4OVS(MasterDocsFragment masterDocsFragment, MasterDocsEntity masterDocsEntity) {
        C8255OooO0o0.OooOOO0(masterDocsEntity, "currentItem");
        if (C6391HISPj7KHQ7.Wja3o2vx62(masterDocsFragment)) {
            FragmentActivity requireActivity = masterDocsFragment.requireActivity();
            C8255OooO0o0.OooOO0o(requireActivity, "requireActivity(...)");
            eyd3OXAZgV.SJowARcXwM(requireActivity, masterDocsEntity, masterDocsFragment.documentViewLauncher);
        }
        return Unit.INSTANCE;
    }

    public static Unit SJowARcXwM(MasterDocsFragment masterDocsFragment, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new LoadAutoIntClickEvent());
        com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 hISPj7KHQ7 = masterDocsFragment.masterAdapter;
        if (hISPj7KHQ7 == null || hISPj7KHQ7.getItemCount() != 0) {
            FragmentActivity activity = masterDocsFragment.getActivity();
            Window window = null;
            C7237OooO0Oo oooO0Oo = activity != null ? new C7237OooO0Oo(activity, masterDocsFragment, eyd3OXAZgV.Wja3o2vx62()) : null;
            if (oooO0Oo != null) {
                window = oooO0Oo.getWindow();
            }
            if (window != null) {
                C3038OoooO.OooOO0o(window, 0);
            }
            if (window != null) {
                window.setLayout(-1, -2);
            }
            if (oooO0Oo != null) {
                oooO0Oo.show();
            }
        } else {
            FragmentActivity activity2 = masterDocsFragment.getActivity();
            if (activity2 != null) {
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0OO(R.string.str_no_files_yet, activity2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0063, code lost:
        r3 = r3.activityInfo;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void cWbN6pumKk(com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment r8, androidx.activity.result.ActivityResult r9) {
        /*
            java.lang.String r0 = "activityResult"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            androidx.fragment.app.FragmentActivity r0 = r8.getActivity()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0085
            boolean r0 = oOOO0O0O.oO000O0o.C7213Wja3o2vx62.HISPj7KHQ7(r0)
            if (r0 != r2) goto L_0x0085
            androidx.fragment.app.FragmentActivity r0 = r8.getActivity()
            if (r0 == 0) goto L_0x0085
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r4 = "android.intent.action.VIEW"
            r3.<init>(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.io.File r5 = new java.io.File
            java.io.File r6 = r0.getCacheDir()
            java.lang.String r7 = "shared_documents"
            r5.<init>(r6, r7)
            boolean r6 = r5.exists()
            if (r6 != 0) goto L_0x0039
            r5.mkdirs()
        L_0x0039:
            java.lang.String r5 = r5.getAbsolutePath()
            r4.append(r5)
            java.lang.String r5 = "/pdf_reader_demo.pdf"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            android.net.Uri r4 = android.net.Uri.parse(r4)
            java.lang.String r5 = "application/pdf"
            r3.setDataAndType(r4, r5)
            java.lang.String r4 = "android.intent.category.DEFAULT"
            r3.addCategory(r4)
            android.content.pm.PackageManager r4 = r0.getPackageManager()
            r5 = 65536(0x10000, float:9.18355E-41)
            android.content.pm.ResolveInfo r3 = r4.resolveActivity(r3, r5)
            if (r3 == 0) goto L_0x006a
            android.content.pm.ActivityInfo r3 = r3.activityInfo
            if (r3 == 0) goto L_0x006a
            java.lang.String r3 = r3.packageName
            goto L_0x006b
        L_0x006a:
            r3 = r1
        L_0x006b:
            java.lang.String r0 = r0.getPackageName()
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r0)
            if (r0 != 0) goto L_0x0085
            androidx.fragment.app.FragmentActivity r0 = r8.getActivity()
            if (r0 == 0) goto L_0x0085
            oOOO0O0O.oO000O0O.OooOo0 r3 = new oOOO0O0O.oO000O0O.OooOo0
            oOOO0O0O.Oooo0.DxDJysLV5r r4 = r8.defaultSetLauncher
            r3.<init>(r0, r4)
            r3.show()
        L_0x0085:
            int r0 = r9.eyd3OXAZgV()
            r3 = -1
            if (r0 != r3) goto L_0x00c8
            android.content.Intent r9 = r9.HISPj7KHQ7()
            if (r9 == 0) goto L_0x0096
            java.lang.String r1 = r9.getAction()
        L_0x0096:
            if (r1 == 0) goto L_0x00c8
            int r9 = r1.hashCode()
            r0 = -427955415(0xffffffffe67deb29, float:-2.9977416E23)
            if (r9 == r0) goto L_0x00b4
            r0 = -269505233(0xffffffffefefad2f, float:-1.4835257E29)
            if (r9 == r0) goto L_0x00a7
            goto L_0x00c8
        L_0x00a7:
            java.lang.String r9 = "delete_document"
            boolean r9 = r1.equals(r9)
            if (r9 != 0) goto L_0x00b0
            goto L_0x00c8
        L_0x00b0:
            r8.OooOOoo(r2)
            goto L_0x00c8
        L_0x00b4:
            java.lang.String r9 = "stared_document"
            boolean r9 = r1.equals(r9)
            if (r9 != 0) goto L_0x00bd
            goto L_0x00c8
        L_0x00bd:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.OperationTypes r9 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.Wja3o2vx62()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.OperationTypes r0 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.OperationTypes.FAVORITE
            if (r9 != r0) goto L_0x00c8
            r8.OooOOoo(r2)
        L_0x00c8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment.cWbN6pumKk(com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment, androidx.activity.result.ActivityResult):void");
    }

    public static void eyd3OXAZgV(MasterDocsFragment masterDocsFragment, C7776cWbN6pumKk cwbn6pumkk) {
        SmartRefreshLayout smartRefreshLayout;
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "it");
        FragmentActivity activity = masterDocsFragment.getActivity();
        if (activity != null) {
            eyd3OXAZgV.DxDJysLV5r(activity, new oOOO0O0O.oO000oO0.HISPj7KHQ7(masterDocsFragment, 1));
        }
        C7220OooOOOo oooOOOo = masterDocsFragment.binding;
        if (oooOOOo != null && (smartRefreshLayout = oooOOOo.R7N8DF4OVS) != null) {
            smartRefreshLayout.o000ooo0.postDelayed(new C7939eyd3OXAZgV(smartRefreshLayout, 0, Boolean.FALSE), (long) 1);
        }
    }

    public final void DxDJysLV5r(MasterDocsEntity masterDocsEntity) {
        C8255OooO0o0.OooOOO0(masterDocsEntity, "document");
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new ReloadDocumentEvent());
    }

    public final void HISPj7KHQ7() {
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new ReloadDocumentEvent());
    }

    public final void OooO() {
        com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 hISPj7KHQ7 = this.masterAdapter;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.OooO0oo();
        }
    }

    public final void OooO0o() {
        com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 hISPj7KHQ7 = this.masterAdapter;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.OooO0o0();
        }
    }

    public final void OooO0o0() {
        C7034Wja3o2vx62 OooO0oO;
        Window window;
        com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 hISPj7KHQ7 = this.masterAdapter;
        if (hISPj7KHQ7 != null && (OooO0oO = hISPj7KHQ7.OooO0oO()) != null) {
            if (OooO0oO.Wja3o2vx62().size() > 0) {
                FragmentActivity activity = getActivity();
                Window window2 = null;
                R7N8DF4OVS r7n8df4ovs = activity != null ? new R7N8DF4OVS(activity, new oOOO0O0O.oO000oO0.eyd3OXAZgV(this)) : null;
                this.confirmDeleteDialog = r7n8df4ovs;
                if (r7n8df4ovs != null) {
                    window2 = r7n8df4ovs.getWindow();
                }
                if (window2 != null) {
                    R7N8DF4OVS r7n8df4ovs2 = this.confirmDeleteDialog;
                    if (!(r7n8df4ovs2 == null || (window = r7n8df4ovs2.getWindow()) == null)) {
                        C3038OoooO.OooOO0o(window, 0);
                    }
                    window2.setLayout(-1, -2);
                    R7N8DF4OVS r7n8df4ovs3 = this.confirmDeleteDialog;
                    if (r7n8df4ovs3 != null) {
                        r7n8df4ovs3.show();
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("Required value was null.".toString());
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                C8255OooO0o0.OooooOO(activity2, 0, "No Any Item Selected !!");
            }
        }
    }

    public final String OooO0oO() {
        String string;
        Bundle arguments = getArguments();
        String str = null;
        if (!(arguments == null || (string = arguments.getString("category")) == null || !C3595DxDJysLV5r.OooOOO0(string))) {
            String lowerCase = string.toLowerCase(Locale.ROOT);
            C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
            if (!lowerCase.equals("all")) {
                str = string;
            }
        }
        if (str == null) {
            return str;
        }
        String lowerCase2 = str.toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase2, "toLowerCase(...)");
        return OooOO0.o0Oo0oo(lowerCase2, "other", false) ? "Other" : str;
    }

    public final void OooO0oo(boolean z) {
        List Wja3o2vx62;
        List Wja3o2vx622;
        C2382OooO0Oo oooO0Oo = this.concatAdapter;
        if (oooO0Oo == null) {
            return;
        }
        if (z) {
            if (this.permissionAdapter != null && (Wja3o2vx622 = oooO0Oo.Wja3o2vx62()) != null && oOOO0O0O.oO0oO0.OooOO0.o00000(Wja3o2vx622, this.permissionAdapter)) {
                C2382OooO0Oo oooO0Oo2 = this.concatAdapter;
                if (oooO0Oo2 != null) {
                    C7116OooO0oO oooO0oO = this.permissionAdapter;
                    C8255OooO0o0.OooOO0(oooO0oO);
                    oooO0Oo2.DxDJysLV5r(oooO0oO);
                }
                this.permissionAdapter = null;
                if (getActivity() != null) {
                    FragmentActivity requireActivity = requireActivity();
                    C8255OooO0o0.OooOO0o(requireActivity, "requireActivity(...)");
                    eyd3OXAZgV.DxDJysLV5r(requireActivity, new C7098Wja3o2vx62(20));
                }
            }
        } else if (this.permissionAdapter == null && (Wja3o2vx62 = oooO0Oo.Wja3o2vx62()) != null && !oOOO0O0O.oO0oO0.OooOO0.o00000(Wja3o2vx62, this.permissionAdapter)) {
            FragmentActivity requireActivity2 = requireActivity();
            C8255OooO0o0.OooOO0o(requireActivity2, "requireActivity(...)");
            C7116OooO0oO oooO0oO2 = new C7116OooO0oO(requireActivity2, new oOOO0O0O.oO000oO0.eyd3OXAZgV(this));
            this.permissionAdapter = oooO0oO2;
            C2382OooO0Oo oooO0Oo3 = this.concatAdapter;
            if (oooO0Oo3 != null) {
                oooO0Oo3.HISPj7KHQ7(oooO0oO2);
            }
        }
    }

    public final void OooOO0(int i, boolean z) {
        FragmentActivity activity = getActivity();
        HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
        if (homeActivity != null) {
            homeActivity.OoooO00(i, z);
        }
    }

    public final void OooOO0O() {
        ConstraintLayout constraintLayout;
        SmartRefreshLayout smartRefreshLayout;
        FragmentActivity activity = getActivity();
        HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
        if (homeActivity != null) {
            homeActivity.Oooo0o0(this, 0);
        }
        C7220OooOOOo oooOOOo = this.binding;
        if (!(oooOOOo == null || (smartRefreshLayout = oooOOOo.R7N8DF4OVS) == null)) {
            smartRefreshLayout.o000O0o0 = true;
        }
        if (oooOOOo != null && (constraintLayout = oooOOOo.HISPj7KHQ7) != null) {
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(constraintLayout);
        }
    }

    public final void OooOO0o() {
        C7220OooOOOo oooOOOo;
        if (isAdded() && getActivity() != null && (oooOOOo = this.binding) != null) {
            List list = null;
            RecyclerView recyclerView = oooOOOo.BsUTWEAMAI;
            C0369OooO0o0 layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                if (findFirstVisibleItemPosition != -1 && findLastVisibleItemPosition != -1) {
                    com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 hISPj7KHQ7 = this.masterAdapter;
                    if (hISPj7KHQ7 != null) {
                        list = hISPj7KHQ7.OooO0o();
                    }
                    Collection collection = list;
                    if (collection != null && !collection.isEmpty() && findFirstVisibleItemPosition <= findLastVisibleItemPosition) {
                        while (true) {
                            if (findFirstVisibleItemPosition != -1 && findFirstVisibleItemPosition < list.size()) {
                                MasterDocsEntity.AdContent adContent = ((MasterDocsEntity) list.get(findFirstVisibleItemPosition)).getAdContent();
                                if (adContent != null && !adContent.isAdGotLoaded() && !adContent.isAdRequested() && !adContent.isAdGotFailed()) {
                                    adContent.setAdRequested(true);
                                    adContent.setAdGotLoaded(false);
                                    adContent.setAdGotFailed(false);
                                    adContent.setBannerAdGotLoaded(false);
                                    adContent.setBannerAdGotFailed(false);
                                    FragmentActivity requireActivity = requireActivity();
                                    C8255OooO0o0.OooOO0o(requireActivity, "requireActivity(...)");
                                    String string = getResources().getString(R.string.screen_master_docs_fragment);
                                    C8255OooO0o0.OooOO0o(string, "getString(...)");
                                    Wja3o2vx62.HISPj7KHQ7(requireActivity, string, findFirstVisibleItemPosition, adContent, new C7036BsUTWEAMAI(this, 2));
                                }
                            }
                            if (findFirstVisibleItemPosition != findLastVisibleItemPosition) {
                                findFirstVisibleItemPosition++;
                            } else {
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void OooOOO() {
        ArrayList<MasterDocsEntity> arrayList2 = this.arrayList;
        if (arrayList2 != null) {
            MasterDocsEntity.Companion.getClass();
            OooOOOO.o0ooOoO(arrayList2, MasterDocsEntity.sortDateComparator);
        }
        com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 hISPj7KHQ7 = this.masterAdapter;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.OooOO0o((Function1) null, this.arrayList);
        }
        eyd3OXAZgV.OooO00o(1);
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new SetSortingEvent());
    }

    public final void OooOOO0() {
        ArrayList<MasterDocsEntity> arrayList2 = this.arrayList;
        if (arrayList2 != null) {
            MasterDocsEntity.Companion.getClass();
            OooOOOO.o0ooOoO(arrayList2, MasterDocsEntity.sortNameAZComparator);
        }
        com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 hISPj7KHQ7 = this.masterAdapter;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.OooOO0o((Function1) null, this.arrayList);
        }
        eyd3OXAZgV.OooO00o(2);
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new SetSortingEvent());
    }

    public final void OooOOOO() {
        ArrayList<MasterDocsEntity> arrayList2 = this.arrayList;
        if (arrayList2 != null) {
            MasterDocsEntity.Companion.getClass();
            Comparator reversed = MasterDocsEntity.sortDateComparator.reversed();
            C8255OooO0o0.OooOO0o(reversed, "reversed(...)");
            OooOOOO.o0ooOoO(arrayList2, reversed);
        }
        com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 hISPj7KHQ7 = this.masterAdapter;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.OooOO0o((Function1) null, this.arrayList);
        }
        eyd3OXAZgV.OooO00o(0);
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new SetSortingEvent());
    }

    public final void OooOOOo() {
        ArrayList<MasterDocsEntity> arrayList2 = this.arrayList;
        if (arrayList2 != null) {
            MasterDocsEntity.Companion.getClass();
            OooOOOO.o0ooOoO(arrayList2, MasterDocsEntity.sortFileSizeAscendingComparator);
        }
        com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 hISPj7KHQ7 = this.masterAdapter;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.OooOO0o((Function1) null, this.arrayList);
        }
        eyd3OXAZgV.OooO00o(5);
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new SetSortingEvent());
    }

    public final void OooOOo() {
        ArrayList<MasterDocsEntity> arrayList2 = this.arrayList;
        if (arrayList2 != null) {
            MasterDocsEntity.Companion.getClass();
            OooOOOO.o0ooOoO(arrayList2, MasterDocsEntity.sortNameZAComparator);
        }
        com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 hISPj7KHQ7 = this.masterAdapter;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.OooOO0o((Function1) null, this.arrayList);
        }
        eyd3OXAZgV.OooO00o(3);
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new SetSortingEvent());
    }

    public final void OooOOo0() {
        ArrayList<MasterDocsEntity> arrayList2 = this.arrayList;
        if (arrayList2 != null) {
            MasterDocsEntity.Companion.getClass();
            OooOOOO.o0ooOoO(arrayList2, MasterDocsEntity.sortFileSizeDescendingComparator);
        }
        com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 hISPj7KHQ7 = this.masterAdapter;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.OooOO0o((Function1) null, this.arrayList);
        }
        eyd3OXAZgV.OooO00o(4);
        C9203BsUTWEAMAI.Wja3o2vx62().R7N8DF4OVS(new SetSortingEvent());
    }

    public final void OooOOoo(boolean z) {
        C6378HISPj7KHQ7.OooOo0o(0);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new C6600OooOo00((Object) this, 17));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            ((MasterDataViewModel) this.documentViewModel$delegate.getValue()).DxDJysLV5r(activity2, OooO0oO(), C6378HISPj7KHQ7.Wja3o2vx62(), new HISPj7KHQ7(this, z));
        }
    }

    public final void OooOo0() {
        com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 hISPj7KHQ7 = this.masterAdapter;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.OooOO0();
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oOo00OoO.eyd3OXAZgV, kotlinx.coroutines.CoroutineStart, oOOO0O0O.oOo00OoO.SJowARcXwM] */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0030, code lost:
        r2 = r0.getHomeScreen();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOo00(java.util.ArrayList r17) {
        /*
            r16 = this;
            r11 = r16
            r12 = 1
            r13 = 0
            boolean r0 = r17.isEmpty()
            r0 = r0 ^ r12
            if (r0 == 0) goto L_0x00ea
            com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 r0 = r11.masterAdapter
            if (r0 != 0) goto L_0x00d9
            boolean r0 = oOOO0O0O.o0oOoOo0.C6391HISPj7KHQ7.Wja3o2vx62(r16)
            if (r0 == 0) goto L_0x00d9
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel r0 = oOOO0O0O.o.eyd3OXAZgV.HISPj7KHQ7()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control r0 = r0.getControl()
            com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 r10 = new com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7
            androidx.fragment.app.FragmentActivity r1 = r16.requireActivity()
            java.lang.String r9 = "requireActivity(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r9)
            java.lang.String r3 = r16.OooO0oO()
            oOOO0O0O.oO0000oO.cWbN6pumKk r4 = r11.permissionManager
            if (r0 == 0) goto L_0x003e
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Home r2 = r0.getHomeScreen()
            if (r2 == 0) goto L_0x003e
            boolean r2 = r2.getShowNativeAdInList()
            if (r2 != r12) goto L_0x003e
            r5 = r12
            goto L_0x003f
        L_0x003e:
            r5 = r13
        L_0x003f:
            if (r0 == 0) goto L_0x004d
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel$Control$Home r0 = r0.getHomeScreen()
            if (r0 == 0) goto L_0x004d
            int r0 = r0.getHomeListAdInterval()
        L_0x004b:
            r6 = r0
            goto L_0x004f
        L_0x004d:
            r0 = -1
            goto L_0x004b
        L_0x004f:
            oOOO0O0O.oO000oO0.HISPj7KHQ7 r8 = new oOOO0O0O.oO000oO0.HISPj7KHQ7
            r8.<init>(r11, r13)
            r2 = 2131951708(0x7f13005c, float:1.9539838E38)
            r0 = r10
            r7 = r16
            r14 = r9
            r9 = r16
            r15 = r10
            r10 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.masterAdapter = r15
            androidx.fragment.app.FragmentActivity r0 = r16.requireActivity()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r14)
            boolean r1 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt.BsUTWEAMAI()
            if (r1 == 0) goto L_0x0077
            boolean r0 = android.os.Environment.isExternalStorageManager()
            goto L_0x0094
        L_0x0077:
            java.lang.String r1 = "android.permission.WRITE_EXTERNAL_STORAGE"
            int r1 = oOOO0O0O.o000OOo0.Wja3o2vx62.checkSelfPermission(r0, r1)
            if (r1 != 0) goto L_0x0081
            r1 = r12
            goto L_0x0082
        L_0x0081:
            r1 = r13
        L_0x0082:
            java.lang.String r2 = "android.permission.READ_EXTERNAL_STORAGE"
            int r0 = oOOO0O0O.o000OOo0.Wja3o2vx62.checkSelfPermission(r0, r2)
            if (r0 != 0) goto L_0x008c
            r0 = r12
            goto L_0x008d
        L_0x008c:
            r0 = r13
        L_0x008d:
            if (r1 == 0) goto L_0x0093
            if (r0 == 0) goto L_0x0093
            r0 = r12
            goto L_0x0094
        L_0x0093:
            r0 = r13
        L_0x0094:
            if (r0 != 0) goto L_0x00b8
            oOOO0O0O.o0oooo00.OooO0oO r0 = new oOOO0O0O.o0oooo00.OooO0oO
            androidx.fragment.app.FragmentActivity r1 = r16.requireActivity()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r14)
            oOOO0O0O.oO000oO0.eyd3OXAZgV r2 = new oOOO0O0O.oO000oO0.eyd3OXAZgV
            r2.<init>(r11)
            r0.<init>(r1, r2)
            r11.permissionAdapter = r0
            oOOO0O0O.o00OoO.OooO0Oo r1 = new oOOO0O0O.o00OoO.OooO0Oo
            com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 r2 = r11.masterAdapter
            r3 = 2
            androidx.recyclerview.widget.OooO0OO[] r3 = new androidx.recyclerview.widget.OooO0OO[r3]
            r3[r13] = r0
            r3[r12] = r2
            r1.<init>(r3)
            goto L_0x00c3
        L_0x00b8:
            oOOO0O0O.o00OoO.OooO0Oo r1 = new oOOO0O0O.o00OoO.OooO0Oo
            com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7 r0 = r11.masterAdapter
            androidx.recyclerview.widget.OooO0OO[] r2 = new androidx.recyclerview.widget.OooO0OO[r12]
            r2[r13] = r0
            r1.<init>(r2)
        L_0x00c3:
            r11.concatAdapter = r1
            oOOO0O0O.oO000Ooo.OooOOOo r0 = r11.binding
            if (r0 == 0) goto L_0x00cc
            androidx.recyclerview.widget.RecyclerView r0 = r0.BsUTWEAMAI
            goto L_0x00cd
        L_0x00cc:
            r0 = 0
        L_0x00cd:
            if (r0 == 0) goto L_0x00d2
            r0.setAdapter(r1)
        L_0x00d2:
            if (r0 == 0) goto L_0x00d9
            r1 = 0
            r0.setItemAnimator(r1)
            goto L_0x00da
        L_0x00d9:
            r1 = 0
        L_0x00da:
            androidx.lifecycle.LifecycleCoroutineScope r0 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r16)
            com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment$setupAdapter$3 r2 = new com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment$setupAdapter$3
            r3 = r17
            r2.<init>(r11, r3, r1)
            r3 = 3
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r0, r1, r1, r2, r3)
            goto L_0x00f8
        L_0x00ea:
            r1 = 0
            r3 = 3
            androidx.lifecycle.LifecycleCoroutineScope r0 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r16)
            com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment$setupAdapter$4 r2 = new com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment$setupAdapter$4
            r2.<init>(r11, r1)
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r0, r1, r1, r2, r3)
        L_0x00f8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment.OooOo00(java.util.ArrayList):void");
    }

    @C9210OooO0o0(sticky = true, threadMode = ThreadMode.MAIN)
    public final void handleEvents(@NotNull EventBusCommand eventBusCommand) {
        ArrayList<MasterDocsEntity> arrayList2;
        Object obj;
        C8255OooO0o0.OooOOO0(eventBusCommand, NotificationCompat.CATEGORY_EVENT);
        if (eventBusCommand instanceof ReloadDocumentEvent) {
            OooOOoo(true);
        } else if (eventBusCommand instanceof SetSortingEvent) {
            OooOOoo(false);
        } else if ((eventBusCommand instanceof RemoveFavoriteEvent) && (arrayList2 = this.arrayList) != null && !arrayList2.isEmpty()) {
            Iterator it2 = new ArrayList(this.arrayList).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (((MasterDocsEntity) obj).getId() == ((RemoveFavoriteEvent) eventBusCommand).getDocumentId()) {
                    break;
                }
            }
            MasterDocsEntity masterDocsEntity = (MasterDocsEntity) obj;
            if (masterDocsEntity != null) {
                ArrayList<MasterDocsEntity> arrayList3 = this.arrayList;
                if (arrayList3 != null) {
                    arrayList3.remove(masterDocsEntity);
                }
                ArrayList<MasterDocsEntity> arrayList4 = this.arrayList;
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList<>();
                }
                OooOo00(arrayList4);
            }
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C8255OooO0o0.OooOOO0(layoutInflater, "inflater");
        C9203BsUTWEAMAI.Wja3o2vx62().OooO00o(this);
        View inflate = layoutInflater.inflate(R.layout.fragment_master_docs, viewGroup, false);
        int i = R.id.docCountContainer;
        ConstraintLayout constraintLayout = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.docCountContainer, inflate);
        if (constraintLayout != null) {
            i = R.id.includeLayoutNoFile;
            View OooOO0o = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.includeLayoutNoFile, inflate);
            if (OooOO0o != null) {
                C7225OooOo0O HISPj7KHQ7 = C7225OooOo0O.HISPj7KHQ7(OooOO0o);
                i = R.id.ivSort;
                AppCompatImageView appCompatImageView = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ivSort, inflate);
                if (appCompatImageView != null) {
                    i = R.id.progress_bar;
                    ProgressBar progressBar = (ProgressBar) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.progress_bar, inflate);
                    if (progressBar != null) {
                        i = R.id.recyclerView;
                        RecyclerView recyclerView = (RecyclerView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.recyclerView, inflate);
                        if (recyclerView != null) {
                            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) inflate;
                            i = R.id.tvDocCount;
                            TextView textView = (TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvDocCount, inflate);
                            if (textView != null) {
                                C7220OooOOOo oooOOOo = new C7220OooOOOo(smartRefreshLayout, constraintLayout, HISPj7KHQ7, appCompatImageView, progressBar, recyclerView, smartRefreshLayout, textView);
                                this.binding = oooOOOo;
                                return oooOOOo.HISPj7KHQ7();
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onDestroy() {
        super.onDestroy();
        DxDJysLV5r dxDJysLV5r = this.documentViewLauncher;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.eyd3OXAZgV();
        }
        this.documentViewLauncher = null;
    }

    public final void onDestroyView() {
        super.onDestroyView();
        C9203BsUTWEAMAI.Wja3o2vx62().OooO0OO(this);
    }

    public final void onResume() {
        FragmentActivity activity;
        super.onResume();
        int OooOOo0 = C6378HISPj7KHQ7.OooOOo0();
        if (OooOOo0 == 1) {
            OooOOoo(false);
        } else if (OooOOo0 == 2 && (activity = getActivity()) != null) {
            eyd3OXAZgV.DxDJysLV5r(activity, new C7098Wja3o2vx62(19));
        }
    }

    /* JADX WARNING: type inference failed for: r6v0, types: [oOOO0O0O.oO0OoOoO.BsUTWEAMAI, oOOO0O0O.oO0OOo0o.eyd3OXAZgV, oOOO0O0O.oO0OOo0o.Wja3o2vx62, oOOO0O0O.oO0OO0oo.R7N8DF4OVS, android.widget.RelativeLayout, android.view.View, oOOO0O0O.oO0OO0oo.BsUTWEAMAI, android.view.ViewGroup] */
    /* JADX WARNING: type inference failed for: r8v13, types: [oOOO0O0O.o00o000.SJowARcXwM, oOOO0O0O.oO0OOo0o.DxDJysLV5r] */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x03aa  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x03b4  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x03cb  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x03e0  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x03f9  */
    /* JADX WARNING: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onViewCreated(android.view.View r17, android.os.Bundle r18) {
        /*
            r16 = this;
            r1 = r16
            r2 = 0
            r3 = 1
            r4 = 2
            java.lang.String r0 = "view"
            r5 = r17
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            super.onViewCreated(r17, r18)
            oOOO0O0O.oO0000oO.cWbN6pumKk r0 = r1.permissionManager
            r0.SJowARcXwM(r1)
            oOOO0O0O.oO000Ooo.OooOOOo r0 = r1.binding
            r5 = 8
            if (r0 == 0) goto L_0x002a
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.HISPj7KHQ7
            if (r0 == 0) goto L_0x002a
            int r6 = com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV.R7N8DF4OVS()
            if (r6 != 0) goto L_0x0026
            r6 = r2
            goto L_0x0027
        L_0x0026:
            r6 = r5
        L_0x0027:
            r0.setVisibility(r6)
        L_0x002a:
            oOOO0O0O.oO000Ooo.OooOOOo r0 = r1.binding
            if (r0 == 0) goto L_0x003d
            androidx.recyclerview.widget.RecyclerView r0 = r0.BsUTWEAMAI
            if (r0 == 0) goto L_0x003d
            androidx.recyclerview.widget.LinearLayoutManager r6 = new androidx.recyclerview.widget.LinearLayoutManager
            r16.getActivity()
            r6.<init>(r3, r2)
            r0.setLayoutManager(r6)
        L_0x003d:
            oOOO0O0O.oO000Ooo.OooOOOo r0 = r1.binding
            if (r0 == 0) goto L_0x004d
            androidx.recyclerview.widget.RecyclerView r0 = r0.BsUTWEAMAI
            if (r0 == 0) goto L_0x004d
            oOOO0O0O.oO000oO0.DxDJysLV5r r6 = new oOOO0O0O.oO000oO0.DxDJysLV5r
            r6.<init>(r1)
            r0.addOnScrollListener(r6)
        L_0x004d:
            oOOO0O0O.oO0OoOoO.BsUTWEAMAI r6 = new oOOO0O0O.oO0OoOoO.BsUTWEAMAI
            androidx.fragment.app.FragmentActivity r7 = r16.getActivity()
            r8 = 0
            r6.<init>(r7, r8, r2)
            r0 = 500(0x1f4, float:7.0E-43)
            r6.o0000oOO = r0
            r0 = 20
            r6.o0000oOo = r0
            r6.o0000oo0 = r0
            r6.o0000ooO = r2
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r9 = oOOO0O0O.oO0OOooO.C7892Wja3o2vx62.DxDJysLV5r
            r6.o0000OO = r9
            java.lang.String r9 = "LAST_UPDATE_TIME"
            r6.o000 = r9
            r6.o000O0O = r3
            r9 = 2131558873(0x7f0d01d9, float:1.8743074E38)
            android.view.View.inflate(r7, r9, r6)
            r9 = 2131363451(0x7f0a067b, float:1.8346711E38)
            android.view.View r9 = r6.findViewById(r9)
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            r6.o0000Oo0 = r9
            r10 = 2131363455(0x7f0a067f, float:1.834672E38)
            android.view.View r10 = r6.findViewById(r10)
            android.widget.TextView r10 = (android.widget.TextView) r10
            r6.o000OoO = r10
            r11 = 2131363453(0x7f0a067d, float:1.8346715E38)
            android.view.View r11 = r6.findViewById(r11)
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            r6.o0000Oo = r11
            r12 = 2131363454(0x7f0a067e, float:1.8346717E38)
            android.view.View r12 = r6.findViewById(r12)
            android.widget.TextView r12 = (android.widget.TextView) r12
            r6.o0000OOo = r12
            int[] r12 = oOOO0O0O.o0oooo0.C7101BsUTWEAMAI.DxDJysLV5r
            android.content.res.TypedArray r12 = r7.obtainStyledAttributes(r8, r12)
            android.view.ViewGroup$LayoutParams r13 = r9.getLayoutParams()
            android.widget.RelativeLayout$LayoutParams r13 = (android.widget.RelativeLayout.LayoutParams) r13
            android.view.ViewGroup$LayoutParams r14 = r11.getLayoutParams()
            android.widget.RelativeLayout$LayoutParams r14 = (android.widget.RelativeLayout.LayoutParams) r14
            android.widget.LinearLayout$LayoutParams r15 = new android.widget.LinearLayout$LayoutParams
            r0 = -2
            r15.<init>(r0, r0)
            r0 = 0
            int r0 = oOOO0O0O.oO000Oo.HISPj7KHQ7.eyd3OXAZgV(r0)
            r8 = 21
            int r0 = r12.getDimensionPixelSize(r8, r0)
            r15.topMargin = r0
            r0 = 1101004800(0x41a00000, float:20.0)
            int r0 = oOOO0O0O.oO000Oo.HISPj7KHQ7.eyd3OXAZgV(r0)
            r8 = 4
            int r0 = r12.getDimensionPixelSize(r8, r0)
            r14.rightMargin = r0
            r13.rightMargin = r0
            int r0 = r13.width
            r8 = 3
            int r0 = r12.getLayoutDimension(r8, r0)
            r13.width = r0
            int r0 = r13.height
            int r0 = r12.getLayoutDimension(r8, r0)
            r13.height = r0
            int r0 = r14.width
            r8 = 6
            int r0 = r12.getLayoutDimension(r8, r0)
            r14.width = r0
            int r0 = r14.height
            int r0 = r12.getLayoutDimension(r8, r0)
            r14.height = r0
            int r0 = r13.width
            r8 = 7
            int r0 = r12.getLayoutDimension(r8, r0)
            r13.width = r0
            int r0 = r13.height
            int r0 = r12.getLayoutDimension(r8, r0)
            r13.height = r0
            int r0 = r14.width
            int r0 = r12.getLayoutDimension(r8, r0)
            r14.width = r0
            int r0 = r14.height
            int r0 = r12.getLayoutDimension(r8, r0)
            r14.height = r0
            r0 = 9
            int r8 = r6.o0000oOO
            int r0 = r12.getInt(r0, r8)
            r6.o0000oOO = r0
            boolean r0 = r12.getBoolean(r5, r3)
            r6.o000O0O = r0
            oOOO0O0O.oO0OOooO.Wja3o2vx62[] r8 = oOOO0O0O.oO0OOooO.C7892Wja3o2vx62.SJowARcXwM
            oOOO0O0O.oO0OOooO.Wja3o2vx62 r13 = r6.o0000OO
            int r13 = r13.HISPj7KHQ7
            int r13 = r12.getInt(r3, r13)
            r8 = r8[r13]
            r6.o0000OO = r8
            boolean r8 = r12.hasValue(r4)
            r13 = 2131099907(0x7f060103, float:1.781218E38)
            if (r8 == 0) goto L_0x0147
            android.widget.ImageView r8 = r6.o0000Oo0
            android.graphics.drawable.Drawable r14 = r12.getDrawable(r4)
            r8.setImageDrawable(r14)
            goto L_0x016c
        L_0x0147:
            android.widget.ImageView r8 = r6.o0000Oo0
            android.graphics.drawable.Drawable r8 = r8.getDrawable()
            if (r8 != 0) goto L_0x016c
            oOOO0O0O.oO0OOo0o.HISPj7KHQ7 r8 = new oOOO0O0O.oO0OOo0o.HISPj7KHQ7
            r8.<init>()
            r6.o0000o0 = r8
            android.content.res.Resources r14 = r6.getResources()
            int r14 = r14.getColor(r13)
            java.lang.Object r8 = r8.o0000OO
            android.graphics.Paint r8 = (android.graphics.Paint) r8
            r8.setColor(r14)
            android.widget.ImageView r8 = r6.o0000Oo0
            oOOO0O0O.oO0OOo0o.HISPj7KHQ7 r14 = r6.o0000o0
            r8.setImageDrawable(r14)
        L_0x016c:
            r8 = 5
            boolean r14 = r12.hasValue(r8)
            if (r14 == 0) goto L_0x017f
            android.widget.ImageView r13 = r6.o0000Oo
            android.graphics.drawable.Drawable r8 = r12.getDrawable(r8)
            r13.setImageDrawable(r8)
        L_0x017c:
            r4 = 20
            goto L_0x01d0
        L_0x017f:
            android.widget.ImageView r8 = r6.o0000Oo
            android.graphics.drawable.Drawable r8 = r8.getDrawable()
            if (r8 != 0) goto L_0x017c
            oOOO0O0O.oO0OOo0o.DxDJysLV5r r8 = new oOOO0O0O.oO0OOo0o.DxDJysLV5r
            r8.<init>(r3)
            r8.o0000OOO = r2
            r8.o0000OOo = r2
            r8.o0000Oo0 = r2
            android.graphics.Path r14 = new android.graphics.Path
            r14.<init>()
            r8.o0000OoO = r14
            r14 = 30
            r15 = 3600(0xe10, float:5.045E-42)
            int[] r14 = new int[]{r14, r15}
            android.animation.ValueAnimator r14 = android.animation.ValueAnimator.ofInt(r14)
            r8.o0000Oo = r14
            r4 = 10000(0x2710, double:4.9407E-320)
            r14.setDuration(r4)
            r4 = 0
            r14.setInterpolator(r4)
            r4 = -1
            r14.setRepeatCount(r4)
            r14.setRepeatMode(r3)
            r6.o0000o0O = r8
            android.content.res.Resources r4 = r6.getResources()
            int r4 = r4.getColor(r13)
            java.lang.Object r5 = r8.o0000OO
            android.graphics.Paint r5 = (android.graphics.Paint) r5
            r5.setColor(r4)
            android.widget.ImageView r4 = r6.o0000Oo
            oOOO0O0O.oO0OOo0o.DxDJysLV5r r5 = r6.o0000o0O
            r4.setImageDrawable(r5)
            goto L_0x017c
        L_0x01d0:
            boolean r5 = r12.hasValue(r4)
            if (r5 == 0) goto L_0x01e6
            android.widget.TextView r5 = r6.o0000OOo
            r8 = 1098907648(0x41800000, float:16.0)
            int r8 = oOOO0O0O.oO000Oo.HISPj7KHQ7.eyd3OXAZgV(r8)
            int r4 = r12.getDimensionPixelSize(r4, r8)
            float r4 = (float) r4
            r5.setTextSize(r2, r4)
        L_0x01e6:
            r4 = 19
            boolean r5 = r12.hasValue(r4)
            if (r5 == 0) goto L_0x01fc
            r5 = 1094713344(0x41400000, float:12.0)
            int r5 = oOOO0O0O.oO000Oo.HISPj7KHQ7.eyd3OXAZgV(r5)
            int r4 = r12.getDimensionPixelSize(r4, r5)
            float r4 = (float) r4
            r10.setTextSize(r2, r4)
        L_0x01fc:
            r4 = 10
            boolean r5 = r12.hasValue(r4)
            if (r5 == 0) goto L_0x0213
            int r4 = r12.getColor(r4, r2)
            r6.o0000o = r3
            r6.o0000oO0 = r4
            oOOO0O0O.o0ooOO.R7N8DF4OVS r5 = r6.o0000OoO
            if (r5 == 0) goto L_0x0213
            r5.OooOOOo(r6, r4)
        L_0x0213:
            boolean r4 = r12.hasValue(r2)
            if (r4 == 0) goto L_0x0220
            int r4 = r12.getColor(r2, r2)
            r6.OooO00o(r4)
        L_0x0220:
            r4 = 15
            boolean r5 = r12.hasValue(r4)
            if (r5 == 0) goto L_0x022f
            java.lang.String r4 = r12.getString(r4)
            r6.o000Oo0 = r4
            goto L_0x0238
        L_0x022f:
            r4 = 2131953585(0x7f1307b1, float:1.9543645E38)
            java.lang.String r4 = r7.getString(r4)
            r6.o000Oo0 = r4
        L_0x0238:
            r4 = 13
            boolean r5 = r12.hasValue(r4)
            if (r5 == 0) goto L_0x0247
            java.lang.String r4 = r12.getString(r4)
            r6.o000O00O = r4
            goto L_0x0250
        L_0x0247:
            r4 = 2131953584(0x7f1307b0, float:1.9543643E38)
            java.lang.String r4 = r7.getString(r4)
            r6.o000O00O = r4
        L_0x0250:
            r4 = 17
            boolean r5 = r12.hasValue(r4)
            if (r5 == 0) goto L_0x025f
            java.lang.String r4 = r12.getString(r4)
            r6.o000O0 = r4
            goto L_0x0268
        L_0x025f:
            r4 = 2131953587(0x7f1307b3, float:1.954365E38)
            java.lang.String r4 = r7.getString(r4)
            r6.o000O0 = r4
        L_0x0268:
            r4 = 12
            boolean r5 = r12.hasValue(r4)
            if (r5 == 0) goto L_0x0277
            java.lang.String r4 = r12.getString(r4)
            r6.o000O0Oo = r4
            goto L_0x0280
        L_0x0277:
            r4 = 2131953583(0x7f1307af, float:1.9543641E38)
            java.lang.String r4 = r7.getString(r4)
            r6.o000O0Oo = r4
        L_0x0280:
            r4 = 11
            boolean r5 = r12.hasValue(r4)
            if (r5 == 0) goto L_0x028f
            java.lang.String r4 = r12.getString(r4)
            r6.o000OO0O = r4
            goto L_0x0298
        L_0x028f:
            r4 = 2131953582(0x7f1307ae, float:1.954364E38)
            java.lang.String r4 = r7.getString(r4)
            r6.o000OO0O = r4
        L_0x0298:
            r4 = 18
            boolean r5 = r12.hasValue(r4)
            if (r5 == 0) goto L_0x02a7
            java.lang.String r4 = r12.getString(r4)
            r6.o000O0o0 = r4
            goto L_0x02b0
        L_0x02a7:
            r4 = 2131953588(0x7f1307b4, float:1.9543651E38)
            java.lang.String r4 = r7.getString(r4)
            r6.o000O0o0 = r4
        L_0x02b0:
            r4 = 16
            boolean r5 = r12.hasValue(r4)
            if (r5 == 0) goto L_0x02bf
            java.lang.String r4 = r12.getString(r4)
            r6.o000O00 = r4
            goto L_0x02c8
        L_0x02bf:
            r4 = 2131953586(0x7f1307b2, float:1.9543647E38)
            java.lang.String r4 = r7.getString(r4)
            r6.o000O00 = r4
        L_0x02c8:
            r4 = 22
            boolean r5 = r12.hasValue(r4)
            if (r5 == 0) goto L_0x02d7
            java.lang.String r4 = r12.getString(r4)
            r6.o000O0O0 = r4
            goto L_0x02e0
        L_0x02d7:
            r4 = 2131953589(0x7f1307b5, float:1.9543653E38)
            java.lang.String r4 = r7.getString(r4)
            r6.o000O0O0 = r4
        L_0x02e0:
            java.text.SimpleDateFormat r4 = new java.text.SimpleDateFormat
            java.lang.String r5 = r6.o000O0O0
            java.util.Locale r8 = java.util.Locale.getDefault()
            r4.<init>(r5, r8)
            r6.o000Ooo = r4
            r12.recycle()
            android.view.ViewPropertyAnimator r4 = r11.animate()
            r5 = 0
            r4.setInterpolator(r5)
            if (r0 == 0) goto L_0x02fc
            r0 = r2
            goto L_0x02fe
        L_0x02fc:
            r0 = 8
        L_0x02fe:
            r10.setVisibility(r0)
            android.widget.TextView r0 = r6.o0000OOo
            boolean r4 = r6.isInEditMode()
            if (r4 == 0) goto L_0x030c
            java.lang.String r4 = r6.o000O00
            goto L_0x030e
        L_0x030c:
            java.lang.String r4 = r6.o000Oo0
        L_0x030e:
            r0.setText(r4)
            boolean r0 = r6.isInEditMode()
            if (r0 == 0) goto L_0x031d
            r0 = 8
            r9.setVisibility(r0)
            goto L_0x0322
        L_0x031d:
            r0 = 8
            r11.setVisibility(r0)
        L_0x0322:
            androidx.fragment.app.OooOO0O r0 = r7.getSupportFragmentManager()     // Catch:{ all -> 0x0339 }
            java.util.List r0 = r0.Oooo0o()     // Catch:{ all -> 0x0339 }
            int r0 = r0.size()     // Catch:{ all -> 0x0339 }
            if (r0 <= 0) goto L_0x033d
            java.util.Date r0 = new java.util.Date     // Catch:{ all -> 0x0339 }
            r0.<init>()     // Catch:{ all -> 0x0339 }
            r6.OooO0O0(r0)     // Catch:{ all -> 0x0339 }
            goto L_0x0370
        L_0x0339:
            r0 = move-exception
            r0.printStackTrace()
        L_0x033d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = r6.o000
            r0.append(r4)
            java.lang.Class r4 = r7.getClass()
            java.lang.String r4 = r4.getName()
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            r6.o000 = r0
            java.lang.String r4 = "ClassicsHeader"
            android.content.SharedPreferences r4 = r7.getSharedPreferences(r4, r2)
            r6.o000O0o = r4
            java.util.Date r5 = new java.util.Date
            long r7 = java.lang.System.currentTimeMillis()
            long r7 = r4.getLong(r0, r7)
            r5.<init>(r7)
            r6.OooO0O0(r5)
        L_0x0370:
            android.content.res.Resources r0 = r16.getResources()
            int r4 = oOOO0O0O.o000OOoO.C1447OooO0oO.HISPj7KHQ7
            r4 = 2131100120(0x7f0601d8, float:1.7812612E38)
            r5 = 0
            int r0 = r0.getColor(r4, r5)
            r6.OooO00o(r0)
            oOOO0O0O.oO000Ooo.OooOOOo r0 = r1.binding
            if (r0 == 0) goto L_0x038c
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout r0 = r0.R7N8DF4OVS
            if (r0 == 0) goto L_0x038c
            r0.OooOOO0(r6)
        L_0x038c:
            oOOO0O0O.oO000Ooo.OooOOOo r0 = r1.binding
            if (r0 == 0) goto L_0x03a2
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout r0 = r0.R7N8DF4OVS
            if (r0 == 0) goto L_0x03a2
            android.content.res.Resources r4 = r16.getResources()
            r5 = 2131099700(0x7f060034, float:1.781176E38)
            int r4 = r4.getColor(r5)
            r0.setBackgroundColor(r4)
        L_0x03a2:
            oOOO0O0O.oO000Ooo.OooOOOo r0 = r1.binding
            if (r0 == 0) goto L_0x03b4
            androidx.appcompat.widget.AppCompatImageView r0 = r0.eyd3OXAZgV
            if (r0 == 0) goto L_0x03b4
            oOOO0O0O.oO000oO0.HISPj7KHQ7 r4 = new oOOO0O0O.oO000oO0.HISPj7KHQ7
            r5 = 2
            r4.<init>(r1, r5)
            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(r0, r4)
            goto L_0x03b5
        L_0x03b4:
            r5 = 2
        L_0x03b5:
            oOOO0O0O.oO000Ooo.OooOOOo r0 = r1.binding
            if (r0 == 0) goto L_0x03c4
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout r0 = r0.R7N8DF4OVS
            if (r0 == 0) goto L_0x03c4
            oOOO0O0O.oO000oO0.Wja3o2vx62 r4 = new oOOO0O0O.oO000oO0.Wja3o2vx62
            r4.<init>(r1, r5)
            r0.o000o00O = r4
        L_0x03c4:
            r1.OooOOoo(r3)
            oOOO0O0O.Oooo0.DxDJysLV5r r0 = r1.documentViewLauncher
            if (r0 != 0) goto L_0x03dc
            oOOO0O0O.Oooo0O0.OyIbF7L6XB r0 = new oOOO0O0O.Oooo0O0.OyIbF7L6XB
            r4 = 2
            r0.<init>(r4)
            oOOO0O0O.oO000oO0.Wja3o2vx62 r4 = new oOOO0O0O.oO000oO0.Wja3o2vx62
            r4.<init>(r1, r2)
            oOOO0O0O.Oooo0.DxDJysLV5r r0 = r1.registerForActivityResult(r0, r4)
            r1.documentViewLauncher = r0
        L_0x03dc:
            oOOO0O0O.Oooo0.DxDJysLV5r r0 = r1.defaultSetLauncher
            if (r0 != 0) goto L_0x03f1
            oOOO0O0O.Oooo0O0.OyIbF7L6XB r0 = new oOOO0O0O.Oooo0O0.OyIbF7L6XB
            r2 = 2
            r0.<init>(r2)
            oOOO0O0O.oO000oO0.Wja3o2vx62 r2 = new oOOO0O0O.oO000oO0.Wja3o2vx62
            r2.<init>(r1, r3)
            oOOO0O0O.Oooo0.DxDJysLV5r r0 = r1.registerForActivityResult(r0, r2)
            r1.defaultSetLauncher = r0
        L_0x03f1:
            oOOO0O0O.oO000Ooo.OooOOOo r0 = r1.binding
            if (r0 == 0) goto L_0x0401
            androidx.recyclerview.widget.RecyclerView r0 = r0.BsUTWEAMAI
            if (r0 == 0) goto L_0x0401
            oOOO0O0O.oO000oO0.R7N8DF4OVS r2 = new oOOO0O0O.oO000oO0.R7N8DF4OVS
            r2.<init>(r1)
            r0.addOnScrollListener(r2)
        L_0x0401:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
