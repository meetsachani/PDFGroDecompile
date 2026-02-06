package com.pdf.read.view.pdfreader.pdfviewer.editor.adapter;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o00O00oO.C2013OooO;
import oOOO0O0O.o0oooOo.C7034Wja3o2vx62;
import oOOO0O0O.o0oooOo.C7035eyd3OXAZgV;
import oOOO0O0O.o0oooOoO.C7036BsUTWEAMAI;
import oOOO0O0O.o0oooo.C7085OooO0O0;
import oOOO0O0O.o0oooo00.C7118OooOO0;
import oOOO0O0O.o0oooo00.C7120OooOO0o;
import oOOO0O0O.o0oooo00.C7122OooOOO0;
import oOOO0O0O.o0oooooo.C7179OooOoo0;
import oOOO0O0O.oO00000o.Wja3o2vx62;
import oOOO0O0O.oO0000oO.cWbN6pumKk;
import oOOO0O0O.oO000O0O.OooOO0;
import oOOO0O0O.oO000Ooo.C7223OooOOoo;
import oOOO0O0O.oO000o0.eyd3OXAZgV;
import oOOO0O0O.oO000oOo.C7245R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HISPj7KHQ7 extends OooO0OO {
    /* access modifiers changed from: private */
    public final int actName;
    private final int adInterval;
    @NotNull
    private final Map<Integer, MasterDocsEntity.AdContent> adItemList;
    @Nullable
    private final String currentFileType;
    /* access modifiers changed from: private */
    @NotNull
    public final C7245R7N8DF4OVS documentDataUpdater;
    /* access modifiers changed from: private */
    @NotNull
    public ArrayList<MasterDocsEntity> documentList = new ArrayList<>();
    private boolean isAllSelect;
    private boolean isScrolling;
    /* access modifiers changed from: private */
    @NotNull
    public final Activity mActivity;
    @NotNull
    private final C7034Wja3o2vx62 multiSelectHelper;
    /* access modifiers changed from: private */
    @Nullable
    public final C7035eyd3OXAZgV multiSelectListener;
    /* access modifiers changed from: private */
    @NotNull
    public final Function1<MasterDocsEntity, Unit> openDocument;
    /* access modifiers changed from: private */
    @NotNull
    public final cWbN6pumKk permissionManager;
    private final boolean wantToShowAds;

    public HISPj7KHQ7(Activity activity, int i, String str, cWbN6pumKk cwbn6pumkk, boolean z, int i2, C7245R7N8DF4OVS r7n8df4ovs, Function1 function1, C7035eyd3OXAZgV eyd3oxazgv, ArrayList arrayList) {
        C8255OooO0o0.OooOOO0(activity, "mActivity");
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "permissionManager");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "documentDataUpdater");
        this.mActivity = activity;
        this.actName = i;
        this.currentFileType = str;
        this.permissionManager = cwbn6pumkk;
        this.wantToShowAds = z;
        this.adInterval = i2;
        this.documentDataUpdater = r7n8df4ovs;
        this.openDocument = function1;
        this.multiSelectListener = eyd3oxazgv;
        this.multiSelectHelper = new C7034Wja3o2vx62(arrayList);
        this.adItemList = new LinkedHashMap();
    }

    public static Unit HISPj7KHQ7(ArrayList arrayList, HISPj7KHQ7 hISPj7KHQ7, int i) {
        MasterDocsEntity.AdContent adContent = ((MasterDocsEntity) arrayList.get(i)).getAdContent();
        if (adContent != null) {
            adContent.setAdRequested(true);
            adContent.setAdGotLoaded(false);
            adContent.setAdGotFailed(false);
            adContent.setBannerAdGotLoaded(false);
            adContent.setBannerAdGotFailed(false);
            Activity activity = hISPj7KHQ7.mActivity;
            String string = activity.getResources().getString(R.string.screen_master_docs_fragment);
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            Wja3o2vx62.HISPj7KHQ7(activity, string, i, adContent, new C7036BsUTWEAMAI(hISPj7KHQ7, 1));
        }
        return Unit.INSTANCE;
    }

    public static final void OooO0O0(HISPj7KHQ7 hISPj7KHQ7, oOOO0O0O.o0O00000.HISPj7KHQ7 hISPj7KHQ72) {
        if (C8255OooO0o0.OooO0oO(hISPj7KHQ7.mActivity)) {
            OooOO0 oooOO0 = new OooOO0(hISPj7KHQ7.mActivity, hISPj7KHQ7.permissionManager, false, new C7085OooO0O0(hISPj7KHQ72, 2), 4);
            oooOO0.show();
            Activity activity = hISPj7KHQ7.mActivity;
            HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
            if (homeActivity != null) {
                homeActivity.Oooo0o(oooOO0);
                return;
            }
            return;
        }
        hISPj7KHQ72.invoke();
    }

    public static Unit Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, int i, MasterDocsEntity.AdContent adContent) {
        C8255OooO0o0.OooOOO0(adContent, "adContentNew");
        if (i >= 0 && i < hISPj7KHQ7.documentList.size()) {
            hISPj7KHQ7.adItemList.put(Integer.valueOf(i), adContent);
            hISPj7KHQ7.notifyItemChanged(i);
        }
        return Unit.INSTANCE;
    }

    public final void OooO(boolean z) {
        this.isScrolling = z;
    }

    public final void OooO0OO(int i, MasterDocsEntity.AdContent adContent) {
        C8255OooO0o0.OooOOO0(adContent, "adContent");
        if (i >= 0 && i < this.documentList.size()) {
            this.adItemList.put(Integer.valueOf(i), adContent);
            notifyItemChanged(i);
        }
    }

    public final void OooO0Oo() {
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this.mActivity);
        if (!this.mActivity.isDestroyed() && !this.mActivity.isFinishing()) {
            eyd3oxazgv.show();
        }
        ArrayList Wja3o2vx62 = this.multiSelectHelper.Wja3o2vx62();
        this.multiSelectHelper.SJowARcXwM();
        C7035eyd3OXAZgV eyd3oxazgv2 = this.multiSelectListener;
        if (eyd3oxazgv2 != null) {
            ((MasterDocsFragment) eyd3oxazgv2).OooOO0O();
        }
        OooO0o0();
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new MasterDocsAdapter2$deleteSelectedDocuments$1(Wja3o2vx62, this, eyd3oxazgv, (C9872eyd3OXAZgV<? super MasterDocsAdapter2$deleteSelectedDocuments$1>) null), 3);
    }

    public final List OooO0o() {
        return oOOO0O0O.oO0oO0.OooOO0.o0000oo0(this.documentList);
    }

    public final void OooO0o0() {
        if (this.multiSelectHelper.BsUTWEAMAI()) {
            this.multiSelectHelper.SJowARcXwM();
            C7035eyd3OXAZgV eyd3oxazgv = this.multiSelectListener;
            if (eyd3oxazgv != null) {
                ((MasterDocsFragment) eyd3oxazgv).OooOO0O();
            }
        }
        notifyDataSetChanged();
    }

    public final C7034Wja3o2vx62 OooO0oO() {
        return this.multiSelectHelper;
    }

    public final void OooO0oo() {
        if (!this.multiSelectHelper.BsUTWEAMAI() || this.isAllSelect) {
            this.isAllSelect = false;
            if (this.multiSelectHelper.BsUTWEAMAI()) {
                this.multiSelectHelper.HISPj7KHQ7();
                C7035eyd3OXAZgV eyd3oxazgv = this.multiSelectListener;
                if (eyd3oxazgv != null) {
                    ((MasterDocsFragment) eyd3oxazgv).OooOO0(this.multiSelectHelper.eyd3OXAZgV(), eyd3OXAZgV());
                }
                notifyDataSetChanged();
            }
            notifyDataSetChanged();
            return;
        }
        this.isAllSelect = true;
        this.multiSelectHelper.cWbN6pumKk(this.documentList.size());
        C7035eyd3OXAZgV eyd3oxazgv2 = this.multiSelectListener;
        if (eyd3oxazgv2 != null) {
            ((MasterDocsFragment) eyd3oxazgv2).OooOO0(this.multiSelectHelper.eyd3OXAZgV(), eyd3OXAZgV());
        }
        notifyDataSetChanged();
    }

    public final void OooOO0() {
        ArrayList Wja3o2vx62 = this.multiSelectHelper.Wja3o2vx62();
        if (Wja3o2vx62.isEmpty()) {
            C8255OooO0o0.OooooOO(this.mActivity, 0, "No items selected");
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = Wja3o2vx62.iterator();
            while (it2.hasNext()) {
                File file = new File(((MasterDocsEntity) it2.next()).getFilePath());
                if (file.exists()) {
                    try {
                        Activity activity = this.mActivity;
                        arrayList.add(FileProvider.getUriForFile(activity, activity.getPackageName() + ".provider", file));
                    } catch (Exception unused) {
                    }
                }
            }
            String string = this.mActivity.getString(R.string.sharecontent);
            String str = string + ("https://play.google.com/store/apps/details?id=" + this.mActivity.getPackageName());
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND_MULTIPLE");
            intent.putExtra("android.intent.extra.SUBJECT", "Here are some files.");
            intent.setType("application/*");
            intent.putExtra("android.intent.extra.TEXT", str);
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
            intent.addFlags(1);
            this.mActivity.startActivity(Intent.createChooser(intent, "Share files via"));
        } catch (Exception e) {
            C8255OooO0o0.OooooOO(this.mActivity, 0, "Error sharing files: " + e.getMessage());
        }
    }

    public final void OooOO0O(long j, View view, boolean z) {
        view.clearAnimation();
        if (z) {
            int color = oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(this.mActivity, R.color.highlight_primary);
            view.setBackgroundColor(color);
            Animation loadAnimation = AnimationUtils.loadAnimation(this.mActivity, R.anim.pulse_animation);
            loadAnimation.setAnimationListener(new C7122OooOOO0(color, view));
            view.startAnimation(loadAnimation);
            view.setTag(Long.valueOf(j));
            new Handler(Looper.getMainLooper()).postDelayed(new C2013OooO(view, j, 8), 5000);
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new MasterDocsAdapter2$startItemAnimation$3(this, j, (C9872eyd3OXAZgV<? super MasterDocsAdapter2$startItemAnimation$3>) null), 3);
            return;
        }
        view.setBackgroundColor(0);
        view.clearAnimation();
        view.setTag((Object) null);
    }

    public final void OooOO0o(Function1 function1, ArrayList arrayList) {
        MasterDocsEntity.AdContent adContent;
        MasterDocsEntity.AdContent adContent2;
        MasterDocsEntity.AdContent adContent3;
        MasterDocsEntity.AdContent adContent4;
        MasterDocsEntity.AdContent adContent5;
        Function1 function12 = function1;
        List<MasterDocsEntity> list = arrayList == null ? EmptyList.INSTANCE : arrayList;
        int i = 0;
        int i2 = -1;
        if (!PreferenceHolder.INSTANCE.isSubscribed(this.mActivity) && this.wantToShowAds && this.adInterval != -1) {
            if (list.isEmpty()) {
                list = EmptyList.INSTANCE;
            } else {
                ArrayList arrayList2 = new ArrayList();
                int i3 = 0;
                for (MasterDocsEntity add : list) {
                    arrayList2.add(add);
                    i3++;
                    if (i3 % this.adInterval == 0) {
                        int size = arrayList2.size();
                        MasterDocsEntity.AdContent adContent6 = this.adItemList.get(Integer.valueOf(size));
                        if (adContent6 != null) {
                            arrayList2.add(new MasterDocsEntity(0, (String) null, (String) null, false, 0, 0, (String) null, (String) null, false, false, 0, false, false, false, adContent6, 16383, (C8263OyIbF7L6XB) null));
                        } else {
                            MasterDocsEntity.AdContent adContent7 = r32;
                            MasterDocsEntity.AdContent adContent8 = new MasterDocsEntity.AdContent(false, false, false, false, false, (AdDataModel) null, 63, (C8263OyIbF7L6XB) null);
                            this.adItemList.put(Integer.valueOf(size), adContent8);
                            arrayList2.add(new MasterDocsEntity(0, (String) null, (String) null, false, 0, 0, (String) null, (String) null, false, false, 0, false, false, false, adContent7, 16383, (C8263OyIbF7L6XB) null));
                        }
                    }
                }
                list = arrayList2;
            }
        }
        this.documentList.clear();
        this.documentList.addAll(list);
        ArrayList<MasterDocsEntity> arrayList3 = this.documentList;
        if (!com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OyIbF7L6XB()) {
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0O0(true);
            Iterator<MasterDocsEntity> it2 = arrayList3.iterator();
            int i4 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i4 = -1;
                    break;
                } else if (it2.next().getAdContent() != null) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 >= 0 && arrayList3.size() > i4 && (adContent = arrayList3.get(i4).getAdContent()) != null && !adContent.isAdRequested() && (adContent2 = arrayList3.get(i4).getAdContent()) != null && !adContent2.isAdGotLoaded()) {
                HISPj7KHQ7(arrayList3, this, i4);
                Iterator<MasterDocsEntity> it3 = arrayList3.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    MasterDocsEntity next = it3.next();
                    if (next.getAdContent() != null && (adContent5 = next.getAdContent()) != null && !adContent5.isAdGotLoaded()) {
                        i2 = i;
                        break;
                    }
                    i++;
                }
                if (i2 >= 0 && arrayList3.size() > i2 && (adContent3 = arrayList3.get(i2).getAdContent()) != null && !adContent3.isAdRequested() && (adContent4 = arrayList3.get(i2).getAdContent()) != null && !adContent4.isAdGotLoaded()) {
                    HISPj7KHQ7(arrayList3, this, i2);
                }
            }
            if (function12 != null) {
                function12.invoke(Boolean.TRUE);
            }
        } else if (function12 != null) {
            function12.invoke(Boolean.FALSE);
        }
        notifyDataSetChanged();
    }

    public final boolean eyd3OXAZgV() {
        return this.multiSelectHelper.DxDJysLV5r().size() == this.documentList.size();
    }

    public final int getItemCount() {
        return this.documentList.size();
    }

    public final int getItemViewType(int i) {
        MasterDocsEntity masterDocsEntity = (MasterDocsEntity) oOOO0O0O.oO0oO0.OooOO0.o0000O00(i, this.documentList);
        return (masterDocsEntity != null ? masterDocsEntity.getAdContent() : null) != null ? MasterDocsAdapter2$ViewType.ADS.ordinal() : MasterDocsAdapter2$ViewType.DOCUMENTS.ordinal();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: oOOO0O0O.o0oooo00.OooOO0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: oOOO0O0O.o0oooo00.OooOO0o} */
    /* JADX WARNING: type inference failed for: r3v0 */
    /* JADX WARNING: type inference failed for: r3v7 */
    /* JADX WARNING: type inference failed for: r3v8 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onBindViewHolder(androidx.recyclerview.widget.C0372OooOO0o r5, int r6) {
        /*
            r4 = this;
            java.lang.String r0 = "holder"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            if (r6 < 0) goto L_0x008d
            java.util.ArrayList<com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity> r0 = r4.documentList
            int r0 = r0.size()
            if (r6 >= r0) goto L_0x008d
            java.util.ArrayList<com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity> r0 = r4.documentList
            java.lang.Object r0 = r0.get(r6)
            java.lang.String r1 = "get(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r0 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity) r0
            android.view.View r1 = r5.itemView
            android.view.animation.Animation r1 = r1.getAnimation()
            if (r1 == 0) goto L_0x0029
            android.view.View r1 = r5.itemView
            r1.clearAnimation()
        L_0x0029:
            int r1 = r4.getItemViewType(r6)
            com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.MasterDocsAdapter2$ViewType r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.MasterDocsAdapter2$ViewType.ADS
            int r2 = r2.ordinal()
            r3 = 0
            if (r1 != r2) goto L_0x0049
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity$AdContent r0 = r0.getAdContent()
            if (r0 == 0) goto L_0x005d
            boolean r1 = r5 instanceof oOOO0O0O.o0oooo00.C7120OooOO0o
            if (r1 == 0) goto L_0x0043
            r3 = r5
            oOOO0O0O.o0oooo00.OooOO0o r3 = (oOOO0O0O.o0oooo00.C7120OooOO0o) r3
        L_0x0043:
            if (r3 == 0) goto L_0x005d
            r3.HISPj7KHQ7(r0)
            goto L_0x005d
        L_0x0049:
            com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.MasterDocsAdapter2$ViewType r2 = com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.MasterDocsAdapter2$ViewType.DOCUMENTS
            int r2 = r2.ordinal()
            if (r1 != r2) goto L_0x005d
            boolean r1 = r5 instanceof oOOO0O0O.o0oooo00.C7118OooOO0
            if (r1 == 0) goto L_0x0058
            r3 = r5
            oOOO0O0O.o0oooo00.OooOO0 r3 = (oOOO0O0O.o0oooo00.C7118OooOO0) r3
        L_0x0058:
            if (r3 == 0) goto L_0x005d
            r3.Wja3o2vx62(r6, r0)
        L_0x005d:
            boolean r0 = r4.isScrolling
            if (r0 == 0) goto L_0x008d
            oOOO0O0O.o0oooOo.Wja3o2vx62 r0 = r4.multiSelectHelper
            boolean r0 = r0.BsUTWEAMAI()
            if (r0 != 0) goto L_0x008d
            java.util.ArrayList<com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity> r0 = r4.documentList
            int r0 = r0.size()
            int r0 = r0 + -1
            if (r6 != r0) goto L_0x0077
            r6 = 2130772019(0x7f010033, float:1.7147145E38)
            goto L_0x007a
        L_0x0077:
            r6 = 2130772020(0x7f010034, float:1.7147147E38)
        L_0x007a:
            android.view.View r0 = r5.itemView
            android.content.Context r0 = r0.getContext()
            android.view.animation.Animation r6 = android.view.animation.AnimationUtils.loadAnimation(r0, r6)
            r0 = 0
            r6.setFillAfter(r0)
            android.view.View r5 = r5.itemView
            r5.startAnimation(r6)
        L_0x008d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.adapter.HISPj7KHQ7.onBindViewHolder(androidx.recyclerview.widget.OooOO0o, int):void");
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        if (i != MasterDocsAdapter2$ViewType.ADS.ordinal()) {
            return new C7118OooOO0(this, C7179OooOoo0.eyd3OXAZgV(from, viewGroup));
        }
        View inflate = from.inflate(R.layout.item_document_view_ad, viewGroup, false);
        FrameLayout frameLayout = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ad_frame_container, inflate);
        if (frameLayout != null) {
            return new C7120OooOO0o(this, new C7223OooOOoo((ConstraintLayout) inflate, frameLayout));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(R.id.ad_frame_container)));
    }
}
