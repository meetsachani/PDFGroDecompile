package com.grow.pdfpro.photopick.ui;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.grow.pdfpro.photopick.internal.entity.Album;
import com.grow.pdfpro.photopick.internal.entity.Item;
import com.grow.pdfpro.photopick.internal.ui.AlbumPreviewActivity;
import com.grow.pdfpro.ui.activities.ReorderPhotoActivity;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o0OOOo0o.C4056HISPj7KHQ7;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0oO0Ooo.C4815DxDJysLV5r;
import oOOO0O0O.o0oOoO.C6368HISPj7KHQ7;
import oOOO0O0O.o0oOoOoO.C6404Wja3o2vx62;
import oOOO0O0O.o0oOooo0.C6432DxDJysLV5r;
import oOOO0O0O.o0oOooo0.C6433HISPj7KHQ7;
import oOOO0O0O.o0oOooo0.C6435eyd3OXAZgV;
import oOOO0O0O.o0oOoooO.C6436BsUTWEAMAI;
import oOOO0O0O.o0oOoooO.C6437DxDJysLV5r;
import oOOO0O0O.o0oOoooO.C6438HISPj7KHQ7;
import oOOO0O0O.o0oOoooO.C6439Wja3o2vx62;
import oOOO0O0O.o0oOoooO.C6440eyd3OXAZgV;
import oOOO0O0O.o0oo0000.BsUTWEAMAI;
import oOOO0O0O.o0oo0000.DxDJysLV5r;
import oOOO0O0O.o0oo0000.R7N8DF4OVS;
import oOOO0O0O.o0oo0000.Wja3o2vx62;
import oOOO0O0O.o0oo00O.C6450Wja3o2vx62;
import oOOO0O0O.o0oo00O0.C6453HISPj7KHQ7;
import oOOO0O0O.o0oo00Oo.C6457HISPj7KHQ7;
import oOOO0O0O.o0oo00Oo.C6459eyd3OXAZgV;
import oOOO0O0O.o0oooooo.C7164OooOOO0;
import oOOO0O0O.oO0OoOO0.C7961HISPj7KHQ7;
import oOOO0O0O.oO0Ooooo.C8061DxDJysLV5r;
import oOOO0O0O.oO0Ooooo.C8065Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

public class MatisseActivity extends ParentBaseActivity implements C6438HISPj7KHQ7, C6440eyd3OXAZgV, AdapterView.OnItemSelectedListener, View.OnClickListener, Wja3o2vx62, DxDJysLV5r {
    private static final int REQUEST_CODE_CAPTURE = 24;
    private static final int REQUEST_CODE_PREVIEW = 23;
    public static final /* synthetic */ int o0000OOO = 0;
    private C6404Wja3o2vx62 binding = null;
    /* access modifiers changed from: private */
    public BsUTWEAMAI mAdapter;
    /* access modifiers changed from: private */
    public final C6439Wja3o2vx62 mAlbumCollection = new Object();
    private final C6437DxDJysLV5r mAlbumMediaCollection = new C6437DxDJysLV5r();
    private R7N8DF4OVS mAlbumsAdapter;
    /* access modifiers changed from: private */
    public C6453HISPj7KHQ7 mAlbumsSpinner;
    private C6450Wja3o2vx62 mMediaStoreCompat;
    private boolean mOriginalEnable;
    /* access modifiers changed from: private */
    public final C6436BsUTWEAMAI mSelectedCollection = new C6436BsUTWEAMAI(this);
    private C6432DxDJysLV5r mSpec;
    private C6459eyd3OXAZgV previewAdapter = null;

    public static /* synthetic */ void OooO0o(MatisseActivity matisseActivity, Item item) {
        matisseActivity.getClass();
        Intent intent = new Intent(matisseActivity, AlbumPreviewActivity.class);
        C6433HISPj7KHQ7 hISPj7KHQ7 = Album.Companion;
        Cursor cursor = matisseActivity.mAlbumsAdapter.getCursor();
        hISPj7KHQ7.getClass();
        intent.putExtra("extra_album", C8061DxDJysLV5r.Wja3o2vx62(C6433HISPj7KHQ7.HISPj7KHQ7(cursor)));
        intent.putExtra("extra_item", C8061DxDJysLV5r.Wja3o2vx62(item));
        intent.putExtra("extra_default_bundle", C8061DxDJysLV5r.Wja3o2vx62(matisseActivity.mSelectedCollection.SJowARcXwM()));
        intent.putExtra("extra_result_original_enable", C8061DxDJysLV5r.Wja3o2vx62(Boolean.valueOf(matisseActivity.mOriginalEnable)));
        matisseActivity.startActivityForResult(intent, 23);
    }

    public static /* synthetic */ void OooO0o0(MatisseActivity matisseActivity) {
        if (matisseActivity.mAlbumsSpinner != null) {
            matisseActivity.binding.OyIbF7L6XB.performClick();
        }
    }

    public final void OooOO0O() {
    }

    public final void OooOO0o(Cursor cursor) {
        this.mAlbumsAdapter.swapCursor(cursor);
        C7961HISPj7KHQ7.HISPj7KHQ7(this);
        new Handler(Looper.getMainLooper()).post(new C4815DxDJysLV5r(1, this, cursor));
    }

    public final void OooOOO(Album album) {
        C6437DxDJysLV5r dxDJysLV5r;
        int i;
        if (!album.isAll() || !album.isEmpty()) {
            HISPj7KHQ7.DxDJysLV5r(this.binding.R7N8DF4OVS);
            HISPj7KHQ7.HISPj7KHQ7(this.binding.DxDJysLV5r);
            if (this.binding != null && this.mAdapter == null) {
                C6432DxDJysLV5r dxDJysLV5r2 = this.mSpec;
                int i2 = dxDJysLV5r2.Wja3o2vx62;
                if (i2 > 0) {
                    i = Math.round((float) (getResources().getDisplayMetrics().widthPixels / i2));
                    if (i == 0) {
                        i = 1;
                    }
                } else {
                    i = dxDJysLV5r2.OooO0O0;
                }
                BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(this, this.mSelectedCollection, this.binding.R7N8DF4OVS, new C4056HISPj7KHQ7(this, 6));
                this.mAdapter = bsUTWEAMAI;
                bsUTWEAMAI.SJowARcXwM(this);
                this.binding.R7N8DF4OVS.setHasFixedSize(true);
                this.binding.R7N8DF4OVS.setLayoutManager(new GridLayoutManager(i));
                this.binding.R7N8DF4OVS.addItemDecoration(new oOOO0O0O.o0oo00O0.BsUTWEAMAI(i, getResources().getDimensionPixelSize(R.dimen.media_grid_spacing)));
                this.binding.R7N8DF4OVS.setAdapter(this.mAdapter);
                this.mAlbumMediaCollection.BsUTWEAMAI(this, this);
                C6433HISPj7KHQ7 hISPj7KHQ7 = Album.Companion;
                Cursor cursor = this.mAlbumsAdapter.getCursor();
                hISPj7KHQ7.getClass();
                Album HISPj7KHQ7 = C6433HISPj7KHQ7.HISPj7KHQ7(cursor);
                C6437DxDJysLV5r dxDJysLV5r3 = this.mAlbumMediaCollection;
                this.mSpec.getClass();
                dxDJysLV5r3.DxDJysLV5r(HISPj7KHQ7);
            }
            if (this.mAdapter != null && (dxDJysLV5r = this.mAlbumMediaCollection) != null) {
                this.mSpec.getClass();
                dxDJysLV5r.DxDJysLV5r(album);
                return;
            }
            return;
        }
        C6404Wja3o2vx62 wja3o2vx62 = this.binding;
        if (wja3o2vx62 != null) {
            HISPj7KHQ7.HISPj7KHQ7(wja3o2vx62.R7N8DF4OVS);
            HISPj7KHQ7.DxDJysLV5r(this.binding.DxDJysLV5r);
        }
    }

    public final void OooOOO0() {
        this.mAlbumsAdapter.swapCursor((Cursor) null);
    }

    public final void OooOOOO() {
        OooOOOo();
        OooOOo0();
        this.mSpec.getClass();
    }

    public final void OooOOOo() {
        int R7N8DF4OVS = this.mSelectedCollection.R7N8DF4OVS();
        C6404Wja3o2vx62 wja3o2vx62 = this.binding;
        if (wja3o2vx62 == null) {
            return;
        }
        if (R7N8DF4OVS == 0) {
            wja3o2vx62.HISPj7KHQ7.setEnabled(false);
            this.binding.HISPj7KHQ7.setText(getString(R.string.import_));
            this.binding.HISPj7KHQ7.setTextColor(getColor(R.color.hint_color_already_exists));
            this.binding.HISPj7KHQ7.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.color_gray_4)));
            return;
        }
        if (R7N8DF4OVS == 1) {
            C6432DxDJysLV5r dxDJysLV5r = this.mSpec;
            if (!dxDJysLV5r.HISPj7KHQ7 && dxDJysLV5r.BsUTWEAMAI == 1) {
                wja3o2vx62.HISPj7KHQ7.setText(R.string.import_);
                this.binding.HISPj7KHQ7.setTextColor(getColor(R.color.hint_color_already_exists));
                this.binding.HISPj7KHQ7.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.color_gray_4)));
                this.binding.HISPj7KHQ7.setEnabled(true);
                return;
            }
        }
        wja3o2vx62.HISPj7KHQ7.setEnabled(true);
        this.binding.HISPj7KHQ7.setText(getString(R.string.button_import, new Object[]{Integer.valueOf(R7N8DF4OVS)}));
        this.binding.HISPj7KHQ7.setTextColor(getColor(R.color.white));
        this.binding.HISPj7KHQ7.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.app_color)));
    }

    public final void OooOOo0() {
        C6459eyd3OXAZgV eyd3oxazgv = this.previewAdapter;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.eyd3OXAZgV(this.mSelectedCollection.DxDJysLV5r());
            if (this.mSelectedCollection.R7N8DF4OVS() <= 0) {
                HISPj7KHQ7.DxDJysLV5r(this.binding.eyd3OXAZgV);
                HISPj7KHQ7.HISPj7KHQ7(this.binding.cWbN6pumKk);
                return;
            }
            HISPj7KHQ7.HISPj7KHQ7(this.binding.eyd3OXAZgV);
            HISPj7KHQ7.DxDJysLV5r(this.binding.cWbN6pumKk);
        }
    }

    public final void R7N8DF4OVS() {
        this.mAdapter.eyd3OXAZgV((Cursor) null);
    }

    public final void eyd3OXAZgV(Cursor cursor) {
        this.mAdapter.eyd3OXAZgV(cursor);
        C6404Wja3o2vx62 wja3o2vx62 = this.binding;
        if (!(wja3o2vx62 == null || this.mAdapter == null)) {
            wja3o2vx62.OooO00o.setText(this.mAdapter.getItemCount() + " Images");
        }
        C7961HISPj7KHQ7.HISPj7KHQ7(this);
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 23) {
                Bundle bundleExtra = intent.getBundleExtra("extra_result_bundle");
                ArrayList parcelableArrayList = bundleExtra.getParcelableArrayList("state_selection");
                this.mOriginalEnable = intent.getBooleanExtra("extra_result_original_enable", false);
                int i3 = bundleExtra.getInt("state_collection_type", 0);
                if (intent.getBooleanExtra("extra_result_apply", false)) {
                    Intent intent2 = new Intent();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    if (parcelableArrayList != null) {
                        Iterator it2 = parcelableArrayList.iterator();
                        while (it2.hasNext()) {
                            Item item = (Item) it2.next();
                            arrayList.add(item.getContentUri());
                            arrayList2.add(C8259OooOO0O.Oooo00o(this, item.getContentUri()));
                        }
                    }
                    intent2.putParcelableArrayListExtra("extra_result_selection", arrayList);
                    intent2.putStringArrayListExtra("extra_result_selection_path", arrayList2);
                    intent2.putExtra("extra_result_original_enable", this.mOriginalEnable);
                    setResult(-1, intent2);
                    finish();
                    return;
                }
                this.mSelectedCollection.OooO0o0(i3, parcelableArrayList);
                BsUTWEAMAI bsUTWEAMAI = this.mAdapter;
                if (bsUTWEAMAI != null) {
                    bsUTWEAMAI.notifyDataSetChanged();
                }
                OooOOOo();
                OooOOo0();
            } else if (i == 24) {
                Uri Wja3o2vx62 = this.mMediaStoreCompat.Wja3o2vx62();
                String HISPj7KHQ7 = this.mMediaStoreCompat.HISPj7KHQ7();
                ArrayList DxDJysLV5r = this.mSelectedCollection.DxDJysLV5r();
                DxDJysLV5r.add(Wja3o2vx62);
                ArrayList eyd3OXAZgV = this.mSelectedCollection.eyd3OXAZgV();
                eyd3OXAZgV.add(HISPj7KHQ7);
                Intent intent3 = new Intent(this, ReorderPhotoActivity.class);
                intent3.putParcelableArrayListExtra("extra_result_selection", DxDJysLV5r);
                intent3.putStringArrayListExtra("extra_result_selection_path", eyd3OXAZgV);
                startActivity(intent3);
                new oOOO0O0O.o0oo00O.BsUTWEAMAI(getApplicationContext(), HISPj7KHQ7, new C4456OooO0O0(27));
            }
        }
    }

    public final void onBackPressed() {
        setResult(0);
        super.onBackPressed();
    }

    public void onClick(View view) {
        if (view.getId() == R.id.button_apply) {
            int i = C8065Wja3o2vx62.HISPj7KHQ7;
            C8065Wja3o2vx62.DxDJysLV5r(view);
            Intent intent = new Intent(this, ReorderPhotoActivity.class);
            intent.putParcelableArrayListExtra("extra_result_selection", this.mSelectedCollection.DxDJysLV5r());
            intent.putStringArrayListExtra("extra_result_selection_path", this.mSelectedCollection.eyd3OXAZgV());
            intent.putExtra("extra_result_original_enable", this.mOriginalEnable);
            startActivity(intent);
            finish();
        } else if (view.getId() == R.id.btnBack) {
            int i2 = C8065Wja3o2vx62.HISPj7KHQ7;
            C8065Wja3o2vx62.DxDJysLV5r(view);
            onBackPressed();
        }
    }

    public final void onCreate(Bundle bundle) {
        Bundle bundle2 = bundle;
        C6432DxDJysLV5r HISPj7KHQ7 = C6435eyd3OXAZgV.INSTANCE;
        this.mSpec = HISPj7KHQ7;
        setTheme(HISPj7KHQ7.OooO0OO);
        super.onCreate(bundle);
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(R.string.screen_image_to_pdf, this);
        StatusbarColorUpdate(getColor(R.color.color_app_white));
        if (!this.mSpec.eyd3OXAZgV) {
            setResult(0);
            finish();
            return;
        }
        View inflate = getLayoutInflater().inflate(R.layout.activity_matisse, (ViewGroup) null, false);
        int i = R.id.bottom_toolbar;
        if (((RelativeLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.bottom_toolbar, inflate)) != null) {
            i = R.id.button_apply;
            TextView textView = (TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.button_apply, inflate);
            if (textView != null) {
                i = R.id.conAllMediaView;
                ConstraintLayout constraintLayout = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.conAllMediaView, inflate);
                if (constraintLayout != null) {
                    i = R.id.conNoDataFound;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.conNoDataFound, inflate);
                    if (constraintLayout2 != null) {
                        i = R.id.conSelectedPreview;
                        if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.conSelectedPreview, inflate)) != null) {
                            i = R.id.empty_view;
                            FrameLayout frameLayout = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.empty_view, inflate);
                            if (frameLayout != null) {
                                i = R.id.empty_view_content;
                                if (((TextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.empty_view_content, inflate)) != null) {
                                    i = R.id.flNative;
                                    FrameLayout frameLayout2 = (FrameLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.flNative, inflate);
                                    if (frameLayout2 != null) {
                                        i = R.id.ivAllMediaView;
                                        if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.ivAllMediaView, inflate)) != null) {
                                            i = R.id.lly_order_tips;
                                            if (((LinearLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.lly_order_tips, inflate)) != null) {
                                                i = R.id.rvImageList;
                                                RecyclerView recyclerView = (RecyclerView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.rvImageList, inflate);
                                                if (recyclerView != null) {
                                                    i = R.id.rvSelectedPreview;
                                                    RecyclerView recyclerView2 = (RecyclerView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.rvSelectedPreview, inflate);
                                                    if (recyclerView2 != null) {
                                                        i = R.id.toolbar_container;
                                                        View OooOO0o = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.toolbar_container, inflate);
                                                        if (OooOO0o != null) {
                                                            C7164OooOOO0 HISPj7KHQ72 = C7164OooOOO0.HISPj7KHQ7(OooOO0o);
                                                            i = R.id.tvAllMediaView;
                                                            AppCompatTextView appCompatTextView = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvAllMediaView, inflate);
                                                            if (appCompatTextView != null) {
                                                                i = R.id.tvNoDataFound;
                                                                if (((AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvNoDataFound, inflate)) != null) {
                                                                    i = R.id.tvTotalItem;
                                                                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvTotalItem, inflate);
                                                                    if (appCompatTextView2 != null) {
                                                                        i = R.id.view;
                                                                        View OooOO0o2 = oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.view, inflate);
                                                                        if (OooOO0o2 != null) {
                                                                            C6404Wja3o2vx62 wja3o2vx62 = new C6404Wja3o2vx62((ConstraintLayout) inflate, textView, constraintLayout, constraintLayout2, frameLayout, frameLayout2, recyclerView, recyclerView2, HISPj7KHQ72, appCompatTextView, appCompatTextView2, OooOO0o2);
                                                                            this.binding = wja3o2vx62;
                                                                            setContentView((View) wja3o2vx62.HISPj7KHQ7());
                                                                            int i2 = this.mSpec.SJowARcXwM;
                                                                            if (i2 != -1) {
                                                                                setRequestedOrientation(i2);
                                                                            }
                                                                            this.mSpec.getClass();
                                                                            C7961HISPj7KHQ7.Wja3o2vx62(this);
                                                                            this.binding.SJowARcXwM.Wja3o2vx62.setOnClickListener(this);
                                                                            this.binding.SJowARcXwM.cWbN6pumKk.setText(R.string.image_to_pdf);
                                                                            this.binding.SJowARcXwM.eyd3OXAZgV.setVisibility(8);
                                                                            this.binding.HISPj7KHQ7.setOnClickListener(this);
                                                                            this.mSelectedCollection.OooO0OO(bundle2);
                                                                            if (bundle2 != null) {
                                                                                this.mOriginalEnable = bundle2.getBoolean("checkState");
                                                                            }
                                                                            C6404Wja3o2vx62 wja3o2vx622 = this.binding;
                                                                            if (wja3o2vx622 != null) {
                                                                                HISPj7KHQ7.eyd3OXAZgV(wja3o2vx622.Wja3o2vx62, new eyd3OXAZgV(this, 11));
                                                                            }
                                                                            C6404Wja3o2vx62 wja3o2vx623 = this.binding;
                                                                            if (wja3o2vx623 != null && this.previewAdapter == null) {
                                                                                wja3o2vx623.cWbN6pumKk.setLayoutManager(new LinearLayoutManager(0, false));
                                                                                C6459eyd3OXAZgV eyd3oxazgv = new C6459eyd3OXAZgV(this, new C6457HISPj7KHQ7(this));
                                                                                this.previewAdapter = eyd3oxazgv;
                                                                                this.binding.cWbN6pumKk.setAdapter(eyd3oxazgv);
                                                                            }
                                                                            this.previewAdapter.eyd3OXAZgV(this.mSelectedCollection.DxDJysLV5r());
                                                                            OooOOOo();
                                                                            OooOOo0();
                                                                            this.mAlbumsAdapter = new R7N8DF4OVS(this);
                                                                            C6453HISPj7KHQ7 hISPj7KHQ7 = new C6453HISPj7KHQ7(this);
                                                                            this.mAlbumsSpinner = hISPj7KHQ7;
                                                                            hISPj7KHQ7.BsUTWEAMAI(this);
                                                                            this.mAlbumsSpinner.R7N8DF4OVS(this.binding.OyIbF7L6XB);
                                                                            this.mAlbumsSpinner.DxDJysLV5r(this.mAlbumsAdapter);
                                                                            this.mAlbumCollection.R7N8DF4OVS(this, this);
                                                                            this.mAlbumCollection.SJowARcXwM(bundle2);
                                                                            this.mAlbumCollection.BsUTWEAMAI();
                                                                            AdsControlModel HISPj7KHQ73 = oOOO0O0O.o.eyd3OXAZgV.HISPj7KHQ7();
                                                                            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV eyd3oxazgv2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.HISPj7KHQ7;
                                                                            String string = getString(R.string.screen_image_to_pdf);
                                                                            String smallType = HISPj7KHQ73.getType().getSmallType();
                                                                            boolean previewNativeBannerEnabled = HISPj7KHQ73.getControl().getImageToPdfScreen().getPreviewNativeBannerEnabled();
                                                                            boolean isSubscribed = PreferenceHolder.INSTANCE.isSubscribed(this);
                                                                            ViewGroup HISPj7KHQ74 = AdsLocalExtKt.HISPj7KHQ7(this, HISPj7KHQ73.getType().getSmallType(), "gen", new oOOO0O0O.o.HISPj7KHQ7(21));
                                                                            eyd3oxazgv2.OooO0oo(this, string, smallType, previewNativeBannerEnabled, isSubscribed, HISPj7KHQ74, this.binding.BsUTWEAMAI, true, true, false, new C6368HISPj7KHQ7(3), new C6368HISPj7KHQ7(3));
                                                                            return;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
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
        C7961HISPj7KHQ7.HISPj7KHQ7(this);
        this.mAlbumCollection.cWbN6pumKk();
        this.mSpec.getClass();
        this.mSpec.getClass();
        this.mAlbumMediaCollection.R7N8DF4OVS();
    }

    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        this.mAlbumCollection.OooO00o(i);
        this.mAlbumsAdapter.getCursor().moveToPosition(i);
        C6433HISPj7KHQ7 hISPj7KHQ7 = Album.Companion;
        Cursor cursor = this.mAlbumsAdapter.getCursor();
        hISPj7KHQ7.getClass();
        Album HISPj7KHQ7 = C6433HISPj7KHQ7.HISPj7KHQ7(cursor);
        if (HISPj7KHQ7.isAll()) {
            C6435eyd3OXAZgV.INSTANCE.getClass();
        }
        OooOOO(HISPj7KHQ7);
    }

    public final void onNothingSelected(AdapterView adapterView) {
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    public final void onResume() {
        super.onResume();
        if (PreferenceHolder.INSTANCE.isSubscribed(this) && this.binding.BsUTWEAMAI.getVisibility() == 0) {
            this.binding.BsUTWEAMAI.setVisibility(8);
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.mSelectedCollection.OooO0Oo(bundle);
        this.mAlbumCollection.OyIbF7L6XB(bundle);
        bundle.putBoolean("checkState", this.mOriginalEnable);
    }
}
