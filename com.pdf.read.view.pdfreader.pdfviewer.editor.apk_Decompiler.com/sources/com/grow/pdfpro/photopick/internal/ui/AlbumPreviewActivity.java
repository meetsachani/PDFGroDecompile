package com.grow.pdfpro.photopick.internal.ui;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.grow.pdfpro.photopick.internal.entity.Album;
import com.grow.pdfpro.photopick.internal.entity.Item;
import com.grow.pdfpro.photopick.internal.ui.widget.CheckView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oOoO.C6368HISPj7KHQ7;
import oOOO0O0O.o0oOoOoO.C6406eyd3OXAZgV;
import oOOO0O0O.o0oOooo0.C6432DxDJysLV5r;
import oOOO0O0O.o0oOooo0.C6435eyd3OXAZgV;
import oOOO0O0O.o0oOoooO.C6436BsUTWEAMAI;
import oOOO0O0O.o0oOoooO.C6437DxDJysLV5r;
import oOOO0O0O.o0oOoooO.C6440eyd3OXAZgV;
import oOOO0O0O.oO0Ooooo.C8061DxDJysLV5r;
import org.jetbrains.annotations.NotNull;

public final class AlbumPreviewActivity extends BasePreviewActivity implements C6440eyd3OXAZgV {
    public static final /* synthetic */ int o0000OOO = 0;
    @NotNull
    private final C6437DxDJysLV5r mCollection = new C6437DxDJysLV5r();
    private boolean mIsAlreadySetPosition;

    public final void R7N8DF4OVS() {
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: com.grow.pdfpro.photopick.internal.entity.Item} */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0026, code lost:
        r7 = r7.R7N8DF4OVS;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV(android.database.Cursor r7) {
        /*
            r6 = this;
            java.lang.String r0 = "cursor"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L_0x000a:
            boolean r1 = r7.moveToNext()
            if (r1 == 0) goto L_0x0018
            com.grow.pdfpro.photopick.internal.entity.Item r1 = com.grow.pdfpro.photopick.internal.entity.Item.valueOf(r7)
            r0.add(r1)
            goto L_0x000a
        L_0x0018:
            boolean r7 = r0.isEmpty()
            if (r7 == 0) goto L_0x001f
            return
        L_0x001f:
            oOOO0O0O.o0oOoOoO.eyd3OXAZgV r7 = r6.OooO0o()
            r1 = 0
            if (r7 == 0) goto L_0x002f
            com.grow.pdfpro.photopick.internal.ui.widget.PreviewViewPager r7 = r7.R7N8DF4OVS
            if (r7 == 0) goto L_0x002f
            androidx.viewpager.widget.PagerAdapter r7 = r7.getAdapter()
            goto L_0x0030
        L_0x002f:
            r7 = r1
        L_0x0030:
            oOOO0O0O.o0oo0000.OooO00o r7 = (oOOO0O0O.o0oo0000.OooO00o) r7
            if (r7 == 0) goto L_0x0037
            r7.Wja3o2vx62(r0)
        L_0x0037:
            oOOO0O0O.o0oOoOoO.eyd3OXAZgV r2 = r6.OooO0o()
            if (r2 == 0) goto L_0x005a
            android.widget.TextView r2 = r2.SJowARcXwM
            if (r2 == 0) goto L_0x005a
            int r3 = r0.size()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "1/"
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.setText(r3)
        L_0x005a:
            if (r7 == 0) goto L_0x005f
            r7.notifyDataSetChanged()
        L_0x005f:
            boolean r7 = r6.mIsAlreadySetPosition
            if (r7 != 0) goto L_0x009b
            r7 = 1
            r6.mIsAlreadySetPosition = r7
            android.content.Intent r7 = r6.getIntent()
            java.lang.String r2 = "extra_item"
            java.lang.String r7 = r7.getStringExtra(r2)
            if (r7 == 0) goto L_0x0086
            com.google.gson.Gson r1 = oOOO0O0O.oO0Ooooo.C8061DxDJysLV5r.HISPj7KHQ7()
            com.grow.pdfpro.photopick.internal.ui.AlbumPreviewActivity$onAlbumMediaLoad$$inlined$fromJson$1 r2 = new com.grow.pdfpro.photopick.internal.ui.AlbumPreviewActivity$onAlbumMediaLoad$$inlined$fromJson$1
            r2.<init>()
            java.lang.reflect.Type r2 = r2.getType()
            java.lang.Object r7 = r1.fromJson((java.lang.String) r7, (java.lang.reflect.Type) r2)
            r1 = r7
            com.grow.pdfpro.photopick.internal.entity.Item r1 = (com.grow.pdfpro.photopick.internal.entity.Item) r1
        L_0x0086:
            int r7 = r0.indexOf(r1)
            oOOO0O0O.o0oOoOoO.eyd3OXAZgV r0 = r6.OooO0o()
            if (r0 == 0) goto L_0x0098
            com.grow.pdfpro.photopick.internal.ui.widget.PreviewViewPager r0 = r0.R7N8DF4OVS
            if (r0 == 0) goto L_0x0098
            r1 = 0
            r0.setCurrentItem(r7, r1)
        L_0x0098:
            r6.OooOO0O(r7)
        L_0x009b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.pdfpro.photopick.internal.ui.AlbumPreviewActivity.eyd3OXAZgV(android.database.Cursor):void");
    }

    public final void onBackPressedCallback(boolean z) {
    }

    public final void onCreate(Bundle bundle) {
        CheckView checkView;
        CheckView checkView2;
        super.onCreate(bundle);
        if (!C6435eyd3OXAZgV.INSTANCE.eyd3OXAZgV) {
            setResult(0);
            finish();
            return;
        }
        StatusbarColorUpdate(getColor(R.color.color_app_white));
        this.mCollection.BsUTWEAMAI(this, this);
        String stringExtra = getIntent().getStringExtra("extra_album");
        FrameLayout frameLayout = null;
        this.mCollection.DxDJysLV5r(stringExtra != null ? (Album) C8061DxDJysLV5r.HISPj7KHQ7().fromJson(stringExtra, new AlbumPreviewActivity$onCreate$$inlined$fromJson$1().getType()) : null);
        String stringExtra2 = getIntent().getStringExtra("extra_item");
        Item item = stringExtra2 != null ? (Item) C8061DxDJysLV5r.HISPj7KHQ7().fromJson(stringExtra2, new AlbumPreviewActivity$onCreate$$inlined$fromJson$2().getType()) : null;
        C6432DxDJysLV5r OooO = OooO();
        if (OooO == null || !OooO.HISPj7KHQ7) {
            boolean OooO00o = OooO0oo().OooO00o(item);
            C6406eyd3OXAZgV OooO0o = OooO0o();
            if (!(OooO0o == null || (checkView = OooO0o.DxDJysLV5r) == null)) {
                checkView.setChecked(OooO00o);
            }
        } else {
            C6436BsUTWEAMAI OooO0oo = OooO0oo();
            if (OooO0oo != null) {
                int BsUTWEAMAI = OooO0oo.BsUTWEAMAI(item);
                C6406eyd3OXAZgV OooO0o2 = OooO0o();
                if (!(OooO0o2 == null || (checkView2 = OooO0o2.DxDJysLV5r) == null)) {
                    checkView2.setCheckedNum(BsUTWEAMAI);
                }
            }
        }
        AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
        String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.screen_image_to_pdf_preview, this);
        String smallType = HISPj7KHQ7.getType().getSmallType();
        boolean previewNativeBannerEnabled = HISPj7KHQ7.getControl().getImageToPdfScreen().getPreviewNativeBannerEnabled();
        ViewGroup Wja3o2vx62 = AdsLocalExtKt.Wja3o2vx62(this, HISPj7KHQ7.getType().getSmallType(), (String) null, 6);
        C6406eyd3OXAZgV OooO0o3 = OooO0o();
        if (OooO0o3 != null) {
            frameLayout = OooO0o3.BsUTWEAMAI;
        }
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO(this, OooOo0o, smallType, previewNativeBannerEnabled, Wja3o2vx62, frameLayout, false, new C6368HISPj7KHQ7(1), new C6368HISPj7KHQ7(2), 1808);
    }

    public final void onDestroy() {
        super.onDestroy();
        this.mCollection.R7N8DF4OVS();
    }
}
