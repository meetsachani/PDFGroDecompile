package com.grow.pdfpro.ui.activities;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.text.Editable;
import android.util.Log;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewAnimator;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.artifex.mupdfdemo.Annotation;
import com.artifex.mupdfdemo.FilePicker;
import com.artifex.mupdfdemo.MuPDFAlert;
import com.artifex.mupdfdemo.MuPDFCore;
import com.artifex.mupdfdemo.MuPDFPageAdapter;
import com.artifex.mupdfdemo.MuPDFReaderView;
import com.artifex.mupdfdemo.MuPDFView;
import com.artifex.mupdfdemo.SafeAnimatorInflater;
import com.artifex.mupdfdemo.SearchTask;
import com.artifex.mupdfdemo.SearchTaskResult;
import com.artifex.mupdfdemo.ThreadPerTaskExecutor;
import com.artifex.mupdfdemo.ToolbarPreviewAdapter;
import com.artifex.mupdfdemo.ViewMapper;
import com.facebook.share.internal.ShareConstants;
import com.grow.pdfpro.views.BottomBtn;
import com.grow.pdfpro.views.ToastView;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.daos.DocumentsDao;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.enums.DocumentType;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.dialogs.ViewMode;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RcDocumentFunctionManager;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o0000Oo0.OooO0OO;
import oOOO0O0O.o000OOoO.C1447OooO0oO;
import oOOO0O0O.o00OOoo.OooO0o;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;
import oOOO0O0O.o0OOOo0o.C4056HISPj7KHQ7;
import oOOO0O0O.o0OOoooO.C4504eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0OoO0o0.C5020SJowARcXwM;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oOo0OO.C6349BsUTWEAMAI;
import oOOO0O0O.o0oOoO.C6368HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6377DxDJysLV5r;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oo00o.C6460BsUTWEAMAI;
import oOOO0O0O.o0oo00o.C6461DxDJysLV5r;
import oOOO0O0O.o0oo00o.C6463OooO0Oo;
import oOOO0O0O.o0oo00o.OooO0O0;
import oOOO0O0O.o0oo00o.R7N8DF4OVS;
import oOOO0O0O.o0oo00o.cWbN6pumKk;
import oOOO0O0O.o0oo00oO.C6475Wja3o2vx62;
import oOOO0O0O.o0oo00oO.OyIbF7L6XB;
import oOOO0O0O.oO000O0O.C7201OooO0oO;
import oOOO0O0O.oO000O0O.C7206OooOOo0;
import oOOO0O0O.oO000O0O.C7211OooOoO0;
import oOOO0O0O.oO000O0O.DxDJysLV5r;
import oOOO0O0O.oO000O0O.OooO00o;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PdfViewActivity extends AppCompatActivity implements View.OnClickListener, FilePicker.FilePickerSupport, BottomNavCallback {
    public static final /* synthetic */ int o0000OO = 0;
    private final int FILEPICK_REQUEST = 2;
    @NotNull
    private String TAG = PdfViewActivity.class.getName();
    @Nullable
    private AppCompatImageView btnAccept;
    @Nullable
    private AppCompatImageView btnBack;
    @Nullable
    private AppCompatImageView btnCancelDelete;
    @Nullable
    private AppCompatTextView btnCancelSearch;
    /* access modifiers changed from: private */
    @Nullable
    public AppCompatImageView btnClearSearch;
    @Nullable
    private BottomBtn btnCopy;
    @Nullable
    private BottomBtn btnCopy1;
    @Nullable
    private AppCompatImageView btnDelete;
    @Nullable
    private BottomBtn btnDraw;
    @Nullable
    private ConstraintLayout btnEdit;
    @Nullable
    private BottomBtn btnEraser;
    @Nullable
    private AppCompatImageView btnExitEdit;
    @Nullable
    private BottomBtn btnGoPage;
    @Nullable
    private BottomBtn btnHighLight;
    @Nullable
    private ImageView btnMore;
    @Nullable
    private ImageView btnPdfToImage;
    @Nullable
    private ImageView btnRotate;
    @Nullable
    private AppCompatImageView btnRotation;
    @Nullable
    private AppCompatTextView btnSave;
    @Nullable
    private ImageView btnSearch;
    @Nullable
    private ImageView btnSearchText;
    @Nullable
    private BottomBtn btnStrike;
    @Nullable
    private BottomBtn btnThumbnail;
    @Nullable
    private BottomBtn btnUnderLine;
    @Nullable
    private ImageView btnVertical;
    @Nullable
    private MuPDFCore core;
    @Nullable
    private DxDJysLV5r dialogDocMore;
    @Nullable
    private RcDocumentFunctionManager documentFunctionControl;
    @Nullable
    private FrameLayout flNative;
    @Nullable
    private FrameLayout flPdfPageView;
    @Nullable
    private String inputPath;
    @Nullable
    private AppCompatImageView ivSearchBack;
    @NotNull
    private final ViewTreeObserver.OnGlobalLayoutListener keyboardVisibilityListener = new OooO0OO(this, 1);
    @Nullable
    private LinearLayout layoutBottomEdit;
    @Nullable
    private AcceptMode mAcceptMode;
    @Nullable
    private PdfViewActivity mActivity;
    @Nullable
    private AlertDialog mAlertDialog;
    @Nullable
    private AsyncTask<Void, Void, MuPDFAlert> mAlertTask;
    /* access modifiers changed from: private */
    public boolean mAlertsActive;
    @NotNull
    private BottomMode mBottomMode = BottomMode.Main;
    @Nullable
    private ViewAnimator mBottomSwitcher;
    /* access modifiers changed from: private */
    public boolean mButtonsVisible;
    @Nullable
    private MuPDFReaderView mDocView;
    @Nullable
    private String mFileName;
    @Nullable
    private final FilePicker mFilePicker;
    @NotNull
    private final Handler mHandler = new Handler();
    /* access modifiers changed from: private */
    @Nullable
    public TextView mPageNumberView;
    @Nullable
    private View mRootView;
    /* access modifiers changed from: private */
    @Nullable
    public AppCompatImageView mSearchBack;
    /* access modifiers changed from: private */
    @Nullable
    public AppCompatImageView mSearchFwd;
    @Nullable
    private SearchTask mSearchTask;
    /* access modifiers changed from: private */
    @Nullable
    public EditText mSearchText;
    @NotNull
    private TopBarMode mTopBarMode = TopBarMode.Main;
    @Nullable
    private ViewAnimator mTopBarSwitcher;
    @Nullable
    private RecyclerView mpriviewreycler;
    @Nullable
    private OyIbF7L6XB passwordDialog;
    @Nullable
    private ToolbarPreviewAdapter pdfPreviewPagerAdapter;
    @Nullable
    private LinearLayout progressbar;
    private int saveCounter;
    /* access modifiers changed from: private */
    @Nullable
    public ConstraintLayout searchButtonContainer;
    private boolean sliderLay;
    @Nullable
    private ToastView toastView;
    @Nullable
    private ToolbarPreviewAdapter toolbarPreviewAdapter;
    @Nullable
    private TextView tvTittle;
    @Nullable
    private Uri uri;

    public enum AcceptMode {
        Highlight,
        UnderLine,
        StrikeOut,
        Ink,
        CopyText;

        static {
            AcceptMode[] $values;
            $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
        }

        @NotNull
        public static C8242HISPj7KHQ7 getEntries() {
            return $ENTRIES;
        }
    }

    public enum BottomMode {
        Main,
        Edit;

        static {
            BottomMode[] $values;
            $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
        }

        @NotNull
        public static C8242HISPj7KHQ7 getEntries() {
            return $ENTRIES;
        }
    }

    public enum TopBarMode {
        Main,
        Search,
        Annot,
        Delete,
        Accept;

        static {
            TopBarMode[] $values;
            $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
        }

        @NotNull
        public static C8242HISPj7KHQ7 getEntries() {
            return $ENTRIES;
        }
    }

    public static void OooO(Ref$ObjectRef ref$ObjectRef, PdfViewActivity pdfViewActivity) {
        Integer num = (Integer) ref$ObjectRef.element;
        if (num != null) {
            int intValue = num.intValue();
            ToolbarPreviewAdapter toolbarPreviewAdapter2 = pdfViewActivity.pdfPreviewPagerAdapter;
            if (toolbarPreviewAdapter2 != null) {
                toolbarPreviewAdapter2.setCurrentlyViewing(intValue);
            }
        }
    }

    public static void OooO0Oo(PdfViewActivity pdfViewActivity) {
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.HISPj7KHQ7(pdfViewActivity);
        EditText editText = pdfViewActivity.mSearchText;
        if (editText != null) {
            editText.setText("");
        }
    }

    public static Unit OooO0o(PdfViewActivity pdfViewActivity, ViewMode viewMode) {
        C8255OooO0o0.OooOOO0(viewMode, "it");
        MuPDFReaderView muPDFReaderView = pdfViewActivity.mDocView;
        if (muPDFReaderView == null || !muPDFReaderView.getScrollingDirection()) {
            MuPDFReaderView muPDFReaderView2 = pdfViewActivity.mDocView;
            if (muPDFReaderView2 != null) {
                muPDFReaderView2.setScrollingDirectionHorizontal(true);
            }
        } else {
            MuPDFReaderView muPDFReaderView3 = pdfViewActivity.mDocView;
            if (muPDFReaderView3 != null) {
                muPDFReaderView3.setScrollingDirectionHorizontal(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0o0(PdfViewActivity pdfViewActivity) {
        MuPDFCore muPDFCore = pdfViewActivity.core;
        if (muPDFCore != null) {
            muPDFCore.save();
        }
        pdfViewActivity.saveCounter = 0;
        BottomMode bottomMode = BottomMode.Main;
        pdfViewActivity.mBottomMode = bottomMode;
        ViewAnimator viewAnimator = pdfViewActivity.mBottomSwitcher;
        if (viewAnimator != null) {
            viewAnimator.setDisplayedChild(bottomMode.ordinal());
        }
        ViewAnimator viewAnimator2 = pdfViewActivity.mBottomSwitcher;
        if (viewAnimator2 != null) {
            viewAnimator2.setDisplayedChild(pdfViewActivity.mBottomMode.ordinal());
        }
        if (!C5505OooOOO0.Ooooo00(pdfViewActivity.mpriviewreycler)) {
            C5505OooOOO0.o0000O0O(pdfViewActivity.mpriviewreycler);
            C5505OooOOO0.o00ooo(pdfViewActivity.mBottomSwitcher);
        }
        TopBarMode topBarMode = TopBarMode.Main;
        pdfViewActivity.mTopBarMode = topBarMode;
        ViewAnimator viewAnimator3 = pdfViewActivity.mTopBarSwitcher;
        if (viewAnimator3 != null) {
            viewAnimator3.setDisplayedChild(topBarMode.ordinal());
        }
        MuPDFReaderView muPDFReaderView = pdfViewActivity.mDocView;
        if (muPDFReaderView != null) {
            muPDFReaderView.setMode(MuPDFReaderView.Mode.Viewing);
        }
        pdfViewActivity.OooOooO(0);
        pdfViewActivity.Oooo0(false, false);
        String string = pdfViewActivity.getString(R.string.pdf_saved_successfully);
        C8255OooO0o0.OooOO0o(string, "getString(...)");
        C4651Wja3o2vx62.OoooOOo(pdfViewActivity, string);
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new PdfViewActivity$onClick$2$1(pdfViewActivity, (C9872eyd3OXAZgV<? super PdfViewActivity$onClick$2$1>) null), 3);
        C6378HISPj7KHQ7.OooOo0o(1);
        C6378HISPj7KHQ7.OooOo0();
        pdfViewActivity.finish();
        return Unit.INSTANCE;
    }

    public static Unit OooO0oO(PdfViewActivity pdfViewActivity) {
        super.onBackPressed();
        return Unit.INSTANCE;
    }

    public static void OooO0oo(PdfViewActivity pdfViewActivity) {
        ConstraintLayout constraintLayout = pdfViewActivity.searchButtonContainer;
        if (constraintLayout != null && constraintLayout.getVisibility() == 0) {
            Rect rect = new Rect();
            pdfViewActivity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            int height = pdfViewActivity.getWindow().getDecorView().getHeight();
            int i = height - rect.bottom;
            if (((double) i) > ((double) height) * 0.15d) {
                ConstraintLayout constraintLayout2 = pdfViewActivity.searchButtonContainer;
                if (constraintLayout2 != null) {
                    constraintLayout2.setTranslationY(-(((float) i) * 0.95f));
                    return;
                }
                return;
            }
            ConstraintLayout constraintLayout3 = pdfViewActivity.searchButtonContainer;
            if (constraintLayout3 != null) {
                constraintLayout3.setTranslationY(0.0f);
            }
        }
    }

    public static final void OooOOo(PdfViewActivity pdfViewActivity) {
        pdfViewActivity.getClass();
        C6463OooO0Oo oooO0Oo = new C6463OooO0Oo(pdfViewActivity);
        ToolbarPreviewAdapter toolbarPreviewAdapter2 = pdfViewActivity.toolbarPreviewAdapter;
        C7201OooO0oO oooO0oO = new C7201OooO0oO(pdfViewActivity, oooO0Oo, toolbarPreviewAdapter2 != null ? toolbarPreviewAdapter2.getItemCount() : 0);
        Window window = oooO0oO.getWindow();
        if (window != null) {
            Window window2 = oooO0oO.getWindow();
            if (window2 != null) {
                C3038OoooO.OooOO0o(window2, 0);
            }
            window.setLayout(-1, -2);
            oooO0oO.show();
            return;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public static MasterDocsEntity OooOo0o(File file) {
        MasterDocsEntity masterDocsEntity = r0;
        MasterDocsEntity masterDocsEntity2 = new MasterDocsEntity(0, (String) null, (String) null, false, 0, 0, (String) null, (String) null, false, false, 0, false, false, false, (MasterDocsEntity.AdContent) null, 32767, (C8263OyIbF7L6XB) null);
        MasterDocsEntity masterDocsEntity3 = masterDocsEntity;
        masterDocsEntity3.setName(file.getName());
        masterDocsEntity3.setFilePath(file.getAbsolutePath());
        masterDocsEntity3.setFilePath(file.getAbsolutePath());
        masterDocsEntity3.setLength(file.length());
        masterDocsEntity3.setLastModified(file.lastModified());
        masterDocsEntity3.setDirectory(file.isDirectory());
        masterDocsEntity3.setFormat(C8259OooOO0O.OooOoo(file));
        return masterDocsEntity3;
    }

    public final void OooOOoo() {
        setRequestedOrientation(getResources().getConfiguration().orientation == 1 ? 0 : -1);
    }

    public final MuPDFCore OooOo() {
        return this.core;
    }

    public final void OooOo0(Bundle bundle) {
        int i;
        Configuration configuration;
        Log.e(this.TAG, "createUI: " + this.core);
        if (this.core != null) {
            eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this);
            this.mDocView = eyd3oxazgv;
            eyd3oxazgv.setAdapter(new MuPDFPageAdapter(this, this, this.core));
            MuPDFReaderView muPDFReaderView = this.mDocView;
            if (muPDFReaderView != null) {
                muPDFReaderView.setVisibility(0);
            }
            FrameLayout frameLayout = this.flPdfPageView;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            MuPDFReaderView muPDFReaderView2 = this.mDocView;
            if (muPDFReaderView2 != null) {
                Resources resources = getResources();
                int i2 = C1447OooO0oO.HISPj7KHQ7;
                muPDFReaderView2.setBackground(resources.getDrawable(R.color.backgroundPdfViewColor, (Resources.Theme) null));
            }
            this.mSearchTask = new OooO0O0(this, this.core);
            View inflate = getLayoutInflater().inflate(R.layout.activity_pdf_view, (ViewGroup) null);
            this.mRootView = inflate;
            this.mpriviewreycler = inflate != null ? (RecyclerView) inflate.findViewById(R.id.recyclerView) : null;
            View view = this.mRootView;
            this.btnRotation = view != null ? (AppCompatImageView) view.findViewById(R.id.btn_rotation) : null;
            View view2 = this.mRootView;
            this.flNative = view2 != null ? (FrameLayout) view2.findViewById(R.id.flNative) : null;
            ToolbarPreviewAdapter toolbarPreviewAdapter2 = new ToolbarPreviewAdapter(this, this.core, new C6463OooO0Oo(this));
            this.toolbarPreviewAdapter = toolbarPreviewAdapter2;
            this.pdfPreviewPagerAdapter = toolbarPreviewAdapter2;
            RecyclerView recyclerView = this.mpriviewreycler;
            if (recyclerView != null) {
                recyclerView.setAdapter(toolbarPreviewAdapter2);
            }
            View view3 = this.mRootView;
            if (view3 != null) {
                View findViewById = view3.findViewById(R.id.toastView);
                C8255OooO0o0.OooOO0O(findViewById, "null cannot be cast to non-null type com.grow.pdfpro.views.ToastView");
                this.toastView = (ToastView) findViewById;
                View findViewById2 = view3.findViewById(R.id.tvTittle);
                C8255OooO0o0.OooOO0O(findViewById2, "null cannot be cast to non-null type android.widget.TextView");
                this.tvTittle = (TextView) findViewById2;
                View findViewById3 = view3.findViewById(R.id.img_back);
                if (findViewById3 != null) {
                    findViewById3.setOnClickListener(this);
                }
                this.btnBack = (AppCompatImageView) findViewById3;
                View findViewById4 = view3.findViewById(R.id.btnMore);
                if (findViewById4 != null) {
                    findViewById4.setOnClickListener(this);
                }
                this.btnMore = (ImageView) findViewById4;
                View findViewById5 = view3.findViewById(R.id.btnVertical);
                if (findViewById5 != null) {
                    findViewById5.setOnClickListener(this);
                }
                C8255OooO0o0.OooOO0O(findViewById5, "null cannot be cast to non-null type android.widget.ImageView");
                this.btnVertical = (ImageView) findViewById5;
                View findViewById6 = view3.findViewById(R.id.btnPdfToImage);
                if (findViewById6 != null) {
                    findViewById6.setOnClickListener(this);
                }
                C8255OooO0o0.OooOO0O(findViewById6, "null cannot be cast to non-null type android.widget.ImageView");
                this.btnPdfToImage = (ImageView) findViewById6;
                View findViewById7 = view3.findViewById(R.id.btnRotate);
                if (findViewById7 != null) {
                    findViewById7.setOnClickListener(this);
                }
                C8255OooO0o0.OooOO0O(findViewById7, "null cannot be cast to non-null type android.widget.ImageView");
                this.btnRotate = (ImageView) findViewById7;
                View findViewById8 = view3.findViewById(R.id.btnsearch);
                if (findViewById8 != null) {
                    findViewById8.setOnClickListener(this);
                }
                C8255OooO0o0.OooOO0O(findViewById8, "null cannot be cast to non-null type android.widget.ImageView");
                this.btnSearch = (ImageView) findViewById8;
                View findViewById9 = view3.findViewById(R.id.clFloatingEdit);
                if (findViewById9 != null) {
                    findViewById9.setOnClickListener(this);
                }
                C8255OooO0o0.OooOO0O(findViewById9, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                this.btnEdit = (ConstraintLayout) findViewById9;
                this.progressbar = (LinearLayout) view3.findViewById(R.id.progressbar);
                View findViewById10 = view3.findViewById(R.id.tv_edit_done);
                if (findViewById10 != null) {
                    findViewById10.setOnClickListener(this);
                }
                this.btnSave = (AppCompatTextView) findViewById10;
                View findViewById11 = view3.findViewById(R.id.iv_edit_done);
                if (findViewById11 != null) {
                    findViewById11.setOnClickListener(this);
                }
                this.btnAccept = (AppCompatImageView) findViewById11;
                View findViewById12 = view3.findViewById(R.id.iv_exit_edit);
                if (findViewById12 != null) {
                    findViewById12.setOnClickListener(this);
                }
                this.btnExitEdit = (AppCompatImageView) findViewById12;
                View findViewById13 = view3.findViewById(R.id.iv_delete);
                if (findViewById13 != null) {
                    findViewById13.setOnClickListener(this);
                }
                this.btnDelete = (AppCompatImageView) findViewById13;
                View findViewById14 = view3.findViewById(R.id.iv_exit_delete);
                if (findViewById14 != null) {
                    findViewById14.setOnClickListener(this);
                }
                this.btnCancelDelete = (AppCompatImageView) findViewById14;
                View findViewById15 = view3.findViewById(R.id.btnCopy);
                if (findViewById15 != null) {
                    findViewById15.setOnClickListener(this);
                }
                this.btnCopy = (BottomBtn) findViewById15;
                View findViewById16 = view3.findViewById(R.id.btnCopy1);
                if (findViewById16 != null) {
                    findViewById16.setOnClickListener(this);
                }
                this.btnCopy1 = (BottomBtn) findViewById16;
                ImageView imageView = (ImageView) findViewById(R.id.btnSearchText);
                this.btnSearchText = imageView;
                if (imageView != null) {
                    com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(imageView, new oOOO0O0O.o.HISPj7KHQ7(22));
                }
                View findViewById17 = view3.findViewById(R.id.btnJumpPageGo);
                if (findViewById17 != null) {
                    findViewById17.setOnClickListener(this);
                }
                this.btnGoPage = (BottomBtn) findViewById17;
                View findViewById18 = view3.findViewById(R.id.btnThumbnail);
                if (findViewById18 != null) {
                    findViewById18.setOnClickListener(this);
                }
                this.btnThumbnail = (BottomBtn) findViewById18;
                View findViewById19 = view3.findViewById(R.id.btnHighLight);
                if (findViewById19 != null) {
                    findViewById19.setOnClickListener(this);
                }
                this.btnHighLight = (BottomBtn) findViewById19;
                View findViewById20 = view3.findViewById(R.id.btnDelete);
                if (findViewById20 != null) {
                    findViewById20.setOnClickListener(this);
                }
                this.btnEraser = (BottomBtn) findViewById20;
                View findViewById21 = view3.findViewById(R.id.btnStroke);
                if (findViewById21 != null) {
                    findViewById21.setOnClickListener(this);
                }
                this.btnStrike = (BottomBtn) findViewById21;
                View findViewById22 = view3.findViewById(R.id.btnDraw);
                if (findViewById22 != null) {
                    findViewById22.setOnClickListener(this);
                }
                this.btnDraw = (BottomBtn) findViewById22;
                View findViewById23 = view3.findViewById(R.id.btnUnder);
                if (findViewById23 != null) {
                    findViewById23.setOnClickListener(this);
                }
                this.btnUnderLine = (BottomBtn) findViewById23;
                View findViewById24 = view3.findViewById(R.id.et_search_text);
                C8255OooO0o0.OooOO0O(findViewById24, "null cannot be cast to non-null type android.widget.EditText");
                this.mSearchText = (EditText) findViewById24;
                View findViewById25 = view3.findViewById(R.id.tv_cancel_search);
                if (findViewById25 != null) {
                    findViewById25.setOnClickListener(this);
                }
                this.btnCancelSearch = (AppCompatTextView) findViewById25;
                View findViewById26 = view3.findViewById(R.id.iv_clear_search);
                if (findViewById26 != null) {
                    findViewById26.setOnClickListener(this);
                }
                C8255OooO0o0.OooOO0O(findViewById26, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatImageView");
                this.btnClearSearch = (AppCompatImageView) findViewById26;
                View findViewById27 = view3.findViewById(R.id.ivSearchBack);
                if (findViewById27 != null) {
                    findViewById27.setOnClickListener(this);
                }
                C8255OooO0o0.OooOO0O(findViewById27, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatImageView");
                this.ivSearchBack = (AppCompatImageView) findViewById27;
                View findViewById28 = view3.findViewById(R.id.btn_search_back);
                if (findViewById28 != null) {
                    findViewById28.setOnClickListener(this);
                }
                C8255OooO0o0.OooOO0O(findViewById28, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatImageView");
                this.mSearchBack = (AppCompatImageView) findViewById28;
                View findViewById29 = view3.findViewById(R.id.btn_search_forward);
                if (findViewById29 != null) {
                    findViewById29.setOnClickListener(this);
                }
                C8255OooO0o0.OooOO0O(findViewById29, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatImageView");
                this.mSearchFwd = (AppCompatImageView) findViewById29;
                View findViewById30 = view3.findViewById(R.id.ll_search_back_forward);
                C8255OooO0o0.OooOO0O(findViewById30, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
                this.searchButtonContainer = (ConstraintLayout) findViewById30;
                View findViewById31 = view3.findViewById(R.id.layBottomMenuBar);
                C8255OooO0o0.OooOO0O(findViewById31, "null cannot be cast to non-null type android.widget.ViewAnimator");
                this.mBottomSwitcher = (ViewAnimator) findViewById31;
                View view4 = this.mRootView;
                View findViewById32 = view4 != null ? view4.findViewById(R.id.tvPdfPageNumbers) : null;
                C8255OooO0o0.OooOO0O(findViewById32, "null cannot be cast to non-null type android.widget.TextView");
                this.mPageNumberView = (TextView) findViewById32;
                int i3 = DeviceExtKt.HISPj7KHQ7;
                Resources resources2 = getResources();
                if (resources2 == null || (configuration = resources2.getConfiguration()) == null || configuration.getLayoutDirection() != 1) {
                    TextView textView = this.mPageNumberView;
                    if (textView != null) {
                        textView.setBackground(Wja3o2vx62.OooOoo0(this, 2131232010));
                    }
                } else {
                    TextView textView2 = this.mPageNumberView;
                    if (textView2 != null) {
                        textView2.setBackground(Wja3o2vx62.OooOoo0(this, R.drawable.page_number_bg_rtl));
                    }
                }
                View findViewById33 = view3.findViewById(R.id.switcher);
                C8255OooO0o0.OooOO0O(findViewById33, "null cannot be cast to non-null type android.widget.ViewAnimator");
                this.mTopBarSwitcher = (ViewAnimator) findViewById33;
                View findViewById34 = view3.findViewById(R.id.layoutBottomEdit);
                C8255OooO0o0.OooOO0O(findViewById34, "null cannot be cast to non-null type android.widget.LinearLayout");
                this.layoutBottomEdit = (LinearLayout) findViewById34;
                this.flPdfPageView = (FrameLayout) view3.findViewById(R.id.flPdfPageView);
                this.sliderLay = !C5505OooOOO0.Ooooo00(this.mpriviewreycler);
            }
            TextView textView3 = this.tvTittle;
            if (textView3 != null) {
                textView3.setText(this.mFileName);
            }
            AppCompatImageView appCompatImageView = this.mSearchBack;
            if (appCompatImageView != null) {
                appCompatImageView.setEnabled(false);
            }
            AppCompatImageView appCompatImageView2 = this.mSearchFwd;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setEnabled(false);
            }
            EditText editText = this.mSearchText;
            if (editText != null) {
                editText.addTextChangedListener(new C6349BsUTWEAMAI(this, 1));
            }
            EditText editText2 = this.mSearchText;
            if (editText2 != null) {
                editText2.setOnEditorActionListener(new oOOO0O0O.o0oo00o.OooO0OO(this));
            }
            EditText editText3 = this.mSearchText;
            if (editText3 != null) {
                editText3.setOnKeyListener(new OooO0o(this, 1));
            }
            PdfViewActivity pdfViewActivity = this.mActivity;
            if (pdfViewActivity != null) {
                if (C6377DxDJysLV5r.instance == null) {
                    C6377DxDJysLV5r.instance = new C6377DxDJysLV5r(pdfViewActivity);
                }
                C6377DxDJysLV5r HISPj7KHQ7 = C6377DxDJysLV5r.instance;
                C8255OooO0o0.OooOO0(HISPj7KHQ7);
                i = HISPj7KHQ7.DxDJysLV5r("page" + this.mFileName);
            } else {
                i = 0;
            }
            MuPDFReaderView muPDFReaderView3 = this.mDocView;
            if (muPDFReaderView3 != null) {
                muPDFReaderView3.setDisplayedViewIndex(i);
            }
            if (bundle == null || !bundle.getBoolean("ButtonsHidden", false)) {
                OoooO00();
            }
            if (bundle != null) {
                this.saveCounter = bundle.getInt("saveCounter", 0);
                String string = bundle.getString(ShareConstants.MEDIA_URI);
                this.uri = string != null ? Uri.parse(string) : null;
            }
            if (bundle != null && bundle.getBoolean("SearchMode", false)) {
                Oooo0o();
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            float f = getResources().getDisplayMetrics().density;
            marginLayoutParams.setMargins(0, 0, 0, 0);
            MuPDFReaderView muPDFReaderView4 = this.mDocView;
            if (muPDFReaderView4 != null) {
                muPDFReaderView4.setLayoutParams(marginLayoutParams);
            }
            FrameLayout frameLayout2 = this.flPdfPageView;
            if (frameLayout2 != null) {
                frameLayout2.addView(this.mDocView);
            }
            setContentView(this.mRootView);
            AdsControlModel HISPj7KHQ72 = eyd3OXAZgV.HISPj7KHQ7();
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV eyd3oxazgv2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.HISPj7KHQ7;
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooO(this, C3607eyd3OXAZgV.OooOo0o(R.string.screen_pdf_view, this), "large_banner", HISPj7KHQ72.getControl().getEditPdfScreen().getNativeBannerEnabled(), AdsLocalExtKt.Wja3o2vx62(this, HISPj7KHQ72.getType().getSmallType(), (String) null, 6), this.flNative, false, new C6368HISPj7KHQ7(8), new C6368HISPj7KHQ7(9), 1808);
            eyd3oxazgv2.OooO0OO(this, C3607eyd3OXAZgV.OooOo0o(R.string.screen_pdf_view, this), "gen", HISPj7KHQ72.getControl().getEditPdfScreen().getRewardEnabled());
            OooOooO(0);
        }
    }

    public final void OooOo00(File file) {
        MasterDocsEntity OooOo0o = OooOo0o(file);
        String filePath = OooOo0o.getFilePath();
        if (C8259OooOO0O.Oooo0oo(file)) {
            new OooO00o(this, OooOo0o.getName()).show();
            return;
        }
        C4056HISPj7KHQ7 hISPj7KHQ7 = new C4056HISPj7KHQ7(this, 7);
        if (C6378HISPj7KHQ7.OooOOoo(this, filePath)) {
            C5505OooOOO0.o0000O0(0, this, OooOo0o, new BsUTWEAMAI(this, filePath, hISPj7KHQ7, OooOo0o, 12));
        } else {
            hISPj7KHQ7.invoke(OooOo0o, "");
        }
    }

    public final void OooOo0O() {
        MuPDFReaderView muPDFReaderView = this.mDocView;
        MuPDFView muPDFView = (MuPDFView) (muPDFReaderView != null ? muPDFReaderView.getDisplayedView() : null);
        if (muPDFView != null) {
            muPDFView.deselectText();
            muPDFView.cancelDraw();
            BottomMode bottomMode = BottomMode.Main;
            this.mBottomMode = bottomMode;
            ViewAnimator viewAnimator = this.mBottomSwitcher;
            if (viewAnimator != null) {
                viewAnimator.setDisplayedChild(bottomMode.ordinal());
            }
            OooOooO(0);
            if (!C5505OooOOO0.Ooooo00(this.mpriviewreycler)) {
                C5505OooOOO0.o0000O0O(this.mpriviewreycler);
                C5505OooOOO0.o00ooo(this.mBottomSwitcher);
            }
        }
        MuPDFReaderView muPDFReaderView2 = this.mDocView;
        if (muPDFReaderView2 != null) {
            muPDFReaderView2.setMode(MuPDFReaderView.Mode.Viewing);
        }
        this.mTopBarMode = TopBarMode.Main;
        OooOooO(0);
        ViewAnimator viewAnimator2 = this.mTopBarSwitcher;
        if (viewAnimator2 != null) {
            viewAnimator2.setDisplayedChild(this.mTopBarMode.ordinal());
        }
    }

    public final MuPDFReaderView OooOoO() {
        return this.mDocView;
    }

    public final long OooOoO0() {
        Intent intent = getIntent();
        if (intent != null) {
            return intent.getLongExtra("id", 0);
        }
        return 0;
    }

    public final TopBarMode OooOoOO() {
        return this.mTopBarMode;
    }

    public final Uri OooOoo() {
        return this.uri;
    }

    public final ViewAnimator OooOoo0() {
        return this.mTopBarSwitcher;
    }

    public final void OooOooO(int i) {
        if (this.btnEdit != null) {
            RcDocumentFunctionManager rcDocumentFunctionManager = this.documentFunctionControl;
            if (rcDocumentFunctionManager == null) {
                synchronized (this) {
                    try {
                        rcDocumentFunctionManager = eyd3OXAZgV.BsUTWEAMAI().OyIbF7L6XB();
                        if (rcDocumentFunctionManager == null) {
                            rcDocumentFunctionManager = new RcDocumentFunctionManager(false, false, 3, (C8263OyIbF7L6XB) null);
                        }
                        this.documentFunctionControl = rcDocumentFunctionManager;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (rcDocumentFunctionManager.getEnableEditForPdfDocuments()) {
                ConstraintLayout constraintLayout = this.btnEdit;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(i);
                    return;
                }
                return;
            }
            ConstraintLayout constraintLayout2 = this.btnEdit;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(8);
            }
        }
    }

    public final void OooOooo() {
        if (this.mButtonsVisible && this.mBottomMode != BottomMode.Edit && this.mTopBarMode != TopBarMode.Search) {
            this.mButtonsVisible = false;
            Oooo000();
            C5505OooOOO0.oo000o(this.mTopBarSwitcher);
            C5505OooOOO0.o00ooo(this.mpriviewreycler);
            if (C5505OooOOO0.Ooooo00(this.searchButtonContainer)) {
                C5505OooOOO0.oo000o(this.searchButtonContainer);
            }
            OooOooO(8);
        }
    }

    public final void Oooo(Function0 function0) {
        AdsControlModel.Control.EditPdf editPdfScreen;
        AdsControlModel.Control control = eyd3OXAZgV.HISPj7KHQ7().getControl();
        if (control == null || (editPdfScreen = control.getEditPdfScreen()) == null || !editPdfScreen.getInterstitialEnabled()) {
            function0.invoke();
            return;
        }
        int i = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.HISPj7KHQ7;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.OooO0oO(this, R.string.screen_pdf_view, false, function0);
    }

    public final void Oooo0(boolean z, boolean z2) {
        if (z && this.saveCounter > 0) {
            AppCompatTextView appCompatTextView = this.btnSave;
            if (appCompatTextView != null) {
                appCompatTextView.setVisibility(0);
            }
            AppCompatImageView appCompatImageView = this.btnAccept;
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(8);
            }
        } else if (z2) {
            AppCompatTextView appCompatTextView2 = this.btnSave;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setVisibility(8);
            }
            AppCompatImageView appCompatImageView2 = this.btnAccept;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setVisibility(0);
            }
        } else {
            AppCompatTextView appCompatTextView3 = this.btnSave;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setVisibility(8);
            }
            AppCompatImageView appCompatImageView3 = this.btnAccept;
            if (appCompatImageView3 != null) {
                appCompatImageView3.setVisibility(8);
            }
        }
    }

    public final void Oooo000() {
        InputMethodManager inputMethodManager;
        EditText editText = this.mSearchText;
        IBinder iBinder = null;
        if ((editText != null ? editText.getWindowToken() : null) != null && (inputMethodManager = (InputMethodManager) oOOO0O0O.o000OOo0.Wja3o2vx62.getSystemService(this, InputMethodManager.class)) != null) {
            EditText editText2 = this.mSearchText;
            if (editText2 != null) {
                iBinder = editText2.getWindowToken();
            }
            inputMethodManager.hideSoftInputFromWindow(iBinder, 0);
        }
    }

    public final void Oooo00O(int i) {
        MuPDFReaderView muPDFReaderView = this.mDocView;
        if (muPDFReaderView != null) {
            muPDFReaderView.setDisplayedViewIndex(i);
        }
    }

    public final void Oooo00o(int i) {
        if (i == R.id.btnHighLight) {
            BottomBtn bottomBtn = this.btnHighLight;
            if (bottomBtn != null) {
                bottomBtn.setSelected(true);
            }
            BottomBtn bottomBtn2 = this.btnStrike;
            if (bottomBtn2 != null) {
                bottomBtn2.setSelected(false);
            }
            BottomBtn bottomBtn3 = this.btnUnderLine;
            if (bottomBtn3 != null) {
                bottomBtn3.setSelected(false);
            }
            BottomBtn bottomBtn4 = this.btnDraw;
            if (bottomBtn4 != null) {
                bottomBtn4.setSelected(false);
            }
            BottomBtn bottomBtn5 = this.btnCopy1;
            if (bottomBtn5 != null) {
                bottomBtn5.setSelected(false);
            }
        } else if (i == R.id.btnStroke) {
            BottomBtn bottomBtn6 = this.btnHighLight;
            if (bottomBtn6 != null) {
                bottomBtn6.setSelected(false);
            }
            BottomBtn bottomBtn7 = this.btnStrike;
            if (bottomBtn7 != null) {
                bottomBtn7.setSelected(true);
            }
            BottomBtn bottomBtn8 = this.btnUnderLine;
            if (bottomBtn8 != null) {
                bottomBtn8.setSelected(false);
            }
            BottomBtn bottomBtn9 = this.btnDraw;
            if (bottomBtn9 != null) {
                bottomBtn9.setSelected(false);
            }
            BottomBtn bottomBtn10 = this.btnCopy1;
            if (bottomBtn10 != null) {
                bottomBtn10.setSelected(false);
            }
        } else if (i == R.id.btnUnder) {
            BottomBtn bottomBtn11 = this.btnHighLight;
            if (bottomBtn11 != null) {
                bottomBtn11.setSelected(false);
            }
            BottomBtn bottomBtn12 = this.btnStrike;
            if (bottomBtn12 != null) {
                bottomBtn12.setSelected(false);
            }
            BottomBtn bottomBtn13 = this.btnUnderLine;
            if (bottomBtn13 != null) {
                bottomBtn13.setSelected(true);
            }
            BottomBtn bottomBtn14 = this.btnDraw;
            if (bottomBtn14 != null) {
                bottomBtn14.setSelected(false);
            }
            BottomBtn bottomBtn15 = this.btnCopy1;
            if (bottomBtn15 != null) {
                bottomBtn15.setSelected(false);
            }
        } else if (i == R.id.btnDraw) {
            BottomBtn bottomBtn16 = this.btnHighLight;
            if (bottomBtn16 != null) {
                bottomBtn16.setSelected(false);
            }
            BottomBtn bottomBtn17 = this.btnStrike;
            if (bottomBtn17 != null) {
                bottomBtn17.setSelected(false);
            }
            BottomBtn bottomBtn18 = this.btnUnderLine;
            if (bottomBtn18 != null) {
                bottomBtn18.setSelected(false);
            }
            BottomBtn bottomBtn19 = this.btnDraw;
            if (bottomBtn19 != null) {
                bottomBtn19.setSelected(true);
            }
            BottomBtn bottomBtn20 = this.btnCopy1;
            if (bottomBtn20 != null) {
                bottomBtn20.setSelected(false);
            }
        } else if (i == R.id.btnCopy1) {
            BottomBtn bottomBtn21 = this.btnHighLight;
            if (bottomBtn21 != null) {
                bottomBtn21.setSelected(false);
            }
            BottomBtn bottomBtn22 = this.btnStrike;
            if (bottomBtn22 != null) {
                bottomBtn22.setSelected(false);
            }
            BottomBtn bottomBtn23 = this.btnUnderLine;
            if (bottomBtn23 != null) {
                bottomBtn23.setSelected(false);
            }
            BottomBtn bottomBtn24 = this.btnDraw;
            if (bottomBtn24 != null) {
                bottomBtn24.setSelected(false);
            }
            BottomBtn bottomBtn25 = this.btnCopy1;
            if (bottomBtn25 != null) {
                bottomBtn25.setSelected(true);
            }
        } else {
            BottomBtn bottomBtn26 = this.btnHighLight;
            if (bottomBtn26 != null) {
                bottomBtn26.setSelected(false);
            }
            BottomBtn bottomBtn27 = this.btnStrike;
            if (bottomBtn27 != null) {
                bottomBtn27.setSelected(false);
            }
            BottomBtn bottomBtn28 = this.btnUnderLine;
            if (bottomBtn28 != null) {
                bottomBtn28.setSelected(false);
            }
            BottomBtn bottomBtn29 = this.btnDraw;
            if (bottomBtn29 != null) {
                bottomBtn29.setSelected(false);
            }
            BottomBtn bottomBtn30 = this.btnCopy1;
            if (bottomBtn30 != null) {
                bottomBtn30.setSelected(false);
            }
        }
    }

    public final void Oooo0O0(int i) {
        MuPDFReaderView muPDFReaderView = this.mDocView;
        Editable editable = null;
        Integer valueOf = muPDFReaderView != null ? Integer.valueOf(muPDFReaderView.getDisplayedViewIndex()) : null;
        SearchTaskResult searchTaskResult = SearchTaskResult.get();
        int i2 = searchTaskResult != null ? searchTaskResult.pageNumber : -1;
        if (valueOf != null) {
            int intValue = valueOf.intValue();
            SearchTask searchTask = this.mSearchTask;
            if (searchTask != null) {
                EditText editText = this.mSearchText;
                if (editText != null) {
                    editable = editText.getText();
                }
                searchTask.go(String.valueOf(editable), i, intValue, i2, new R7N8DF4OVS(this, 0), new R7N8DF4OVS(this, 1));
            }
        }
    }

    public final void Oooo0OO() {
        Editable text;
        RecyclerView recyclerView = this.mpriviewreycler;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        EditText editText = this.mSearchText;
        if (!(editText == null || (text = editText.getText()) == null)) {
            text.clear();
        }
        Oooo0o0();
    }

    public final void Oooo0o() {
        TopBarMode topBarMode = this.mTopBarMode;
        TopBarMode topBarMode2 = TopBarMode.Search;
        if (topBarMode != topBarMode2) {
            this.mTopBarMode = topBarMode2;
            ((InputMethodManager) this.mActivity.getSystemService("input_method")).toggleSoftInput(2, 1);
            RecyclerView recyclerView = this.mpriviewreycler;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            OooOooO(8);
            EditText editText = this.mSearchText;
            if (editText != null) {
                editText.requestFocus();
            }
            ViewAnimator viewAnimator = this.mTopBarSwitcher;
            if (viewAnimator != null) {
                viewAnimator.setDisplayedChild(this.mTopBarMode.ordinal());
            }
        }
    }

    public final void Oooo0o0() {
        if (this.mTopBarMode == TopBarMode.Search) {
            this.mTopBarMode = TopBarMode.Main;
            Oooo000();
            ViewAnimator viewAnimator = this.mTopBarSwitcher;
            if (viewAnimator != null) {
                viewAnimator.setDisplayedChild(this.mTopBarMode.ordinal());
            }
            OooOooO(0);
            SearchTaskResult.set((SearchTaskResult) null);
            ConstraintLayout constraintLayout = this.searchButtonContainer;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            MuPDFReaderView muPDFReaderView = this.mDocView;
            if (muPDFReaderView != null) {
                muPDFReaderView.resetupChildren();
            }
        }
    }

    public final void Oooo0oO() {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        MuPDFReaderView muPDFReaderView = this.mDocView;
        T t = null;
        ref$ObjectRef.element = muPDFReaderView != null ? Integer.valueOf(muPDFReaderView.getDisplayedViewIndex()) : null;
        MuPDFCore muPDFCore = this.core;
        if (muPDFCore != null && muPDFCore.getDisplayPages() == 2) {
            Integer num = (Integer) ref$ObjectRef.element;
            if (num != null) {
                t = Integer.valueOf((num.intValue() * 2) - 1);
            }
            ref$ObjectRef.element = t;
        }
        RecyclerView recyclerView = this.mpriviewreycler;
        if (recyclerView != null) {
            recyclerView.post(new C4504eyd3OXAZgV(15, ref$ObjectRef, this));
        }
    }

    public final void Oooo0oo(TopBarMode topBarMode) {
        C8255OooO0o0.OooOOO0(topBarMode, "<set-?>");
        this.mTopBarMode = topBarMode;
    }

    public final void OoooO0(Function0 function0) {
        AdsControlModel.Control.EditPdf editPdfScreen;
        AdsControlModel.Control control = eyd3OXAZgV.HISPj7KHQ7().getControl();
        if (control == null || (editPdfScreen = control.getEditPdfScreen()) == null || !editPdfScreen.getInterstitialOnBackEnabled()) {
            function0.invoke();
            return;
        }
        String string = getResources().getString(R.string.screen_pdf_view);
        C8255OooO0o0.OooOO0o(string, "getString(...)");
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOoo(this, string, "gen", true, true, new cWbN6pumKk(function0, 0), 96);
    }

    public final void OoooO00() {
        TopBarMode topBarMode;
        TextView textView;
        if (this.core != null && !this.mButtonsVisible && this.mBottomMode != BottomMode.Edit && this.mTopBarMode != (topBarMode = TopBarMode.Search)) {
            this.mButtonsVisible = true;
            MuPDFReaderView muPDFReaderView = this.mDocView;
            Integer valueOf = muPDFReaderView != null ? Integer.valueOf(muPDFReaderView.getDisplayedViewIndex()) : null;
            if (valueOf != null) {
                int intValue = valueOf.intValue();
                if (!(this.core == null || (textView = this.mPageNumberView) == null)) {
                    Locale locale = Locale.getDefault();
                    Integer valueOf2 = Integer.valueOf(intValue + 1);
                    MuPDFCore muPDFCore = this.core;
                    textView.setText(String.format(locale, "%d / %d", Arrays.copyOf(new Object[]{valueOf2, muPDFCore != null ? Integer.valueOf(muPDFCore.countPages()) : null}, 2)));
                }
            }
            if (this.mTopBarMode == topBarMode) {
                EditText editText = this.mSearchText;
                if (editText != null) {
                    editText.requestFocus();
                }
                InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(this.mSearchText, 0);
                }
            }
            C5505OooOOO0.o000OO(this.mTopBarSwitcher, this.mPageNumberView);
            C5505OooOOO0.o0000O0O(this.mpriviewreycler);
            if (this.mTopBarMode == topBarMode && !C5505OooOOO0.Ooooo00(this.searchButtonContainer)) {
                C5505OooOOO0.o000OO(this.searchButtonContainer, (View) null);
            }
            OooOooO(0);
        }
    }

    public final void OoooO0O(int i) {
        ToastView toastView2 = this.toastView;
        if (toastView2 != null) {
            toastView2.setTvToast(i);
        }
        new SafeAnimatorInflater(this, R.animator.info, this.toastView);
    }

    public final void onBackPressed() {
        if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.cWbN6pumKk(this)) {
            OooOOoo();
            return;
        }
        TopBarMode topBarMode = this.mTopBarMode;
        if (topBarMode == TopBarMode.Accept) {
            OooOo0O();
        } else if (topBarMode == TopBarMode.Search) {
            Oooo0OO();
        } else if (this.saveCounter > 0) {
            Oooo000();
            C7206OooOOo0 oooOOo0 = new C7206OooOOo0(this, new C6463OooO0Oo(this));
            Window window = oooOOo0.getWindow();
            window.getClass();
            Window window2 = oooOOo0.getWindow();
            if (window2 != null) {
                C3038OoooO.OooOO0o(window2, 0);
            }
            window.setLayout(-1, -2);
            oooOOo0.show();
        } else {
            Oooo000();
            OoooO0(new C6461DxDJysLV5r(this, 0));
        }
    }

    public final void onBottomNavPosChanged(int i) {
        BottomBtn bottomBtn = this.btnHighLight;
        if (bottomBtn != null) {
            bottomBtn.setSelected(false);
        }
        BottomBtn bottomBtn2 = this.btnStrike;
        if (bottomBtn2 != null) {
            bottomBtn2.setSelected(false);
        }
        BottomBtn bottomBtn3 = this.btnUnderLine;
        if (bottomBtn3 != null) {
            bottomBtn3.setSelected(false);
        }
        BottomBtn bottomBtn4 = this.btnDraw;
        if (bottomBtn4 != null) {
            bottomBtn4.setSelected(false);
        }
        BottomBtn bottomBtn5 = this.btnCopy1;
        if (bottomBtn5 != null) {
            bottomBtn5.setSelected(false);
        }
    }

    /* JADX WARNING: type inference failed for: r2v33, types: [oOOO0O0O.o0OoO0o0.SJowARcXwM, android.app.Dialog, oOOO0O0O.oO000O0O.OooOoO0] */
    public void onClick(@NotNull View view) {
        Editable text;
        C8255OooO0o0.OooOOO0(view, "view");
        int id = view.getId();
        if (id == R.id.btnCopy) {
            this.sliderLay = true;
            if (C5505OooOOO0.Ooooo00(this.mpriviewreycler)) {
                C5505OooOOO0.o00ooo(this.mpriviewreycler);
            }
            TopBarMode topBarMode = TopBarMode.Accept;
            this.mTopBarMode = topBarMode;
            ViewAnimator viewAnimator = this.mTopBarSwitcher;
            if (viewAnimator != null) {
                viewAnimator.setDisplayedChild(topBarMode.ordinal());
            }
            this.mAcceptMode = AcceptMode.CopyText;
            MuPDFReaderView muPDFReaderView = this.mDocView;
            if (muPDFReaderView != null) {
                muPDFReaderView.setMode(MuPDFReaderView.Mode.Selecting);
            }
            OoooO0O(R.string.select_text);
            return;
        }
        View view2 = null;
        if (id == R.id.clFloatingEdit) {
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_pdf_edit, this));
            Oooo0(true, false);
            Oooo00o(id);
            OooOooO(8);
            BottomMode bottomMode = BottomMode.Edit;
            this.mBottomMode = bottomMode;
            ViewAnimator viewAnimator2 = this.mBottomSwitcher;
            if (viewAnimator2 != null) {
                viewAnimator2.setDisplayedChild(bottomMode.ordinal());
            }
            TopBarMode topBarMode2 = TopBarMode.Accept;
            this.mTopBarMode = topBarMode2;
            ViewAnimator viewAnimator3 = this.mTopBarSwitcher;
            if (viewAnimator3 != null) {
                viewAnimator3.setDisplayedChild(topBarMode2.ordinal());
            }
            if (C5505OooOOO0.Ooooo00(this.mpriviewreycler)) {
                C5505OooOOO0.o00ooo(this.mpriviewreycler);
                C5505OooOOO0.o0000O0O(this.mBottomSwitcher);
            }
        } else if (id == R.id.btnsearch) {
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_pdf_search, this));
            this.sliderLay = true;
            if (C5505OooOOO0.Ooooo00(this.mpriviewreycler)) {
                C5505OooOOO0.o00ooo(this.mpriviewreycler);
            }
            Oooo0o();
        } else if (id == R.id.tv_cancel_search) {
            Oooo0o0();
        } else if (id == R.id.btnJumpPageGo) {
            this.sliderLay = true;
            if (C5505OooOOO0.Ooooo00(this.mpriviewreycler)) {
                C5505OooOOO0.o00ooo(this.mpriviewreycler);
            }
            MuPDFCore muPDFCore = this.core;
            if (muPDFCore != null) {
                int countPages = muPDFCore.countPages();
                PdfViewActivity pdfViewActivity = this.mActivity;
                C6463OooO0Oo oooO0Oo = new C6463OooO0Oo(this);
                if (pdfViewActivity != null) {
                    C6475Wja3o2vx62 wja3o2vx62 = new C6475Wja3o2vx62(pdfViewActivity, countPages, oooO0Oo);
                    Window window = wja3o2vx62.getWindow();
                    if (window != null) {
                        window.setBackgroundDrawable(new ColorDrawable(0));
                        window.setLayout(-1, -2);
                    }
                    wja3o2vx62.show();
                }
            }
        } else if (id == R.id.btnThumbnail) {
            if (!this.sliderLay) {
                C5505OooOOO0.o00ooo(this.mpriviewreycler);
                this.sliderLay = true;
                return;
            }
            C5505OooOOO0.o0000O0O(this.mpriviewreycler);
            this.sliderLay = false;
        } else if (id == R.id.btnDelete) {
            TopBarMode topBarMode3 = TopBarMode.Delete;
            this.mTopBarMode = topBarMode3;
            ViewAnimator viewAnimator4 = this.mTopBarSwitcher;
            if (viewAnimator4 != null) {
                viewAnimator4.setDisplayedChild(topBarMode3.ordinal());
            }
            OoooO0O(R.string.select_area_to_delete);
        } else if (id == R.id.iv_clear_search) {
            EditText editText = this.mSearchText;
            if (editText != null && (text = editText.getText()) != null) {
                text.clear();
            }
        } else if (id == R.id.btnHighLight) {
            BottomBtn bottomBtn = this.btnHighLight;
            if (bottomBtn != null) {
                bottomBtn.setSelected(true);
            }
            Oooo00o(id);
            TopBarMode topBarMode4 = TopBarMode.Accept;
            this.mTopBarMode = topBarMode4;
            ViewAnimator viewAnimator5 = this.mTopBarSwitcher;
            if (viewAnimator5 != null) {
                viewAnimator5.setDisplayedChild(topBarMode4.ordinal());
            }
            this.mAcceptMode = AcceptMode.Highlight;
            MuPDFReaderView muPDFReaderView2 = this.mDocView;
            if (muPDFReaderView2 != null) {
                muPDFReaderView2.setMode(MuPDFReaderView.Mode.Selecting);
            }
            OoooO0O(R.string.select_text);
            Oooo0(false, true);
        } else if (id == R.id.btnCopy1) {
            Oooo00o(id);
            TopBarMode topBarMode5 = TopBarMode.Accept;
            this.mTopBarMode = topBarMode5;
            ViewAnimator viewAnimator6 = this.mTopBarSwitcher;
            if (viewAnimator6 != null) {
                viewAnimator6.setDisplayedChild(topBarMode5.ordinal());
            }
            this.mAcceptMode = AcceptMode.CopyText;
            MuPDFReaderView muPDFReaderView3 = this.mDocView;
            if (muPDFReaderView3 != null) {
                muPDFReaderView3.setMode(MuPDFReaderView.Mode.Selecting);
            }
            OoooO0O(R.string.select_text);
            Oooo0(false, true);
        } else if (id == R.id.btnStroke) {
            Oooo00o(id);
            TopBarMode topBarMode6 = TopBarMode.Accept;
            this.mTopBarMode = topBarMode6;
            ViewAnimator viewAnimator7 = this.mTopBarSwitcher;
            if (viewAnimator7 != null) {
                viewAnimator7.setDisplayedChild(topBarMode6.ordinal());
            }
            this.mAcceptMode = AcceptMode.StrikeOut;
            MuPDFReaderView muPDFReaderView4 = this.mDocView;
            if (muPDFReaderView4 != null) {
                muPDFReaderView4.setMode(MuPDFReaderView.Mode.Selecting);
            }
            OoooO0O(R.string.select_text);
            Oooo0(false, true);
        } else if (id == R.id.btnUnder) {
            Oooo00o(id);
            TopBarMode topBarMode7 = TopBarMode.Accept;
            this.mTopBarMode = topBarMode7;
            ViewAnimator viewAnimator8 = this.mTopBarSwitcher;
            if (viewAnimator8 != null) {
                viewAnimator8.setDisplayedChild(topBarMode7.ordinal());
            }
            this.mAcceptMode = AcceptMode.UnderLine;
            MuPDFReaderView muPDFReaderView5 = this.mDocView;
            if (muPDFReaderView5 != null) {
                muPDFReaderView5.setMode(MuPDFReaderView.Mode.Selecting);
            }
            OoooO0O(R.string.select_text);
            Oooo0(false, true);
        } else if (id == R.id.btnDraw) {
            Oooo00o(id);
            TopBarMode topBarMode8 = TopBarMode.Accept;
            this.mTopBarMode = topBarMode8;
            ViewAnimator viewAnimator9 = this.mTopBarSwitcher;
            if (viewAnimator9 != null) {
                viewAnimator9.setDisplayedChild(topBarMode8.ordinal());
            }
            this.mAcceptMode = AcceptMode.Ink;
            MuPDFReaderView muPDFReaderView6 = this.mDocView;
            if (muPDFReaderView6 != null) {
                muPDFReaderView6.setMode(MuPDFReaderView.Mode.Drawing);
            }
            OoooO0O(R.string.draw_annotation);
            Oooo0(false, true);
        } else if (id == R.id.iv_delete) {
            int i = this.saveCounter;
            if (i == 0) {
                this.saveCounter = i + 1;
            } else {
                this.saveCounter = i - 1;
            }
            Oooo0(true, false);
            MuPDFReaderView muPDFReaderView7 = this.mDocView;
            if (muPDFReaderView7 != null) {
                view2 = muPDFReaderView7.getDisplayedView();
            }
            MuPDFView muPDFView = (MuPDFView) view2;
            if (muPDFView != null) {
                muPDFView.deleteSelectedAnnotation();
            }
            TopBarMode topBarMode9 = TopBarMode.Accept;
            this.mTopBarMode = topBarMode9;
            ViewAnimator viewAnimator10 = this.mTopBarSwitcher;
            if (viewAnimator10 != null) {
                viewAnimator10.setDisplayedChild(topBarMode9.ordinal());
            }
        } else if (id == R.id.iv_exit_delete) {
            MuPDFReaderView muPDFReaderView8 = this.mDocView;
            if (muPDFReaderView8 != null) {
                view2 = muPDFReaderView8.getDisplayedView();
            }
            MuPDFView muPDFView2 = (MuPDFView) view2;
            if (muPDFView2 != null) {
                muPDFView2.deselectAnnotation();
            }
            TopBarMode topBarMode10 = TopBarMode.Accept;
            this.mTopBarMode = topBarMode10;
            ViewAnimator viewAnimator11 = this.mTopBarSwitcher;
            if (viewAnimator11 != null) {
                viewAnimator11.setDisplayedChild(topBarMode10.ordinal());
            }
        } else if (id == R.id.iv_exit_edit) {
            OooOo0O();
        } else {
            if (id == R.id.ivSearchBack) {
                Oooo0OO();
            }
            if (id == R.id.iv_edit_done) {
                MuPDFReaderView muPDFReaderView9 = this.mDocView;
                if (muPDFReaderView9 != null) {
                    view2 = muPDFReaderView9.getDisplayedView();
                }
                MuPDFView muPDFView3 = (MuPDFView) view2;
                AcceptMode acceptMode = this.mAcceptMode;
                int i2 = acceptMode == null ? -1 : Wja3o2vx62.HISPj7KHQ7[acceptMode.ordinal()];
                if (i2 != -1) {
                    if (i2 == 1) {
                        boolean markupSelection = muPDFView3 != null ? muPDFView3.markupSelection(Annotation.Type.HIGHLIGHT) : false;
                        this.mTopBarMode = TopBarMode.Accept;
                        if (!markupSelection) {
                            OoooO0O(R.string.no_text_selected);
                        } else {
                            this.saveCounter++;
                        }
                    } else if (i2 == 2) {
                        boolean markupSelection2 = muPDFView3 != null ? muPDFView3.markupSelection(Annotation.Type.UNDERLINE) : false;
                        this.mTopBarMode = TopBarMode.Accept;
                        if (!markupSelection2) {
                            OoooO0O(R.string.no_text_selected);
                        } else {
                            this.saveCounter++;
                        }
                    } else if (i2 == 3) {
                        boolean markupSelection3 = muPDFView3 != null ? muPDFView3.markupSelection(Annotation.Type.STRIKEOUT) : false;
                        this.mTopBarMode = TopBarMode.Accept;
                        if (!markupSelection3) {
                            OoooO0O(R.string.no_text_selected);
                        } else {
                            this.saveCounter++;
                        }
                    } else if (i2 == 4) {
                        boolean saveDraw = muPDFView3 != null ? muPDFView3.saveDraw() : false;
                        this.mTopBarMode = TopBarMode.Accept;
                        if (!saveDraw) {
                            OoooO0O(R.string.nothing_to_save);
                        } else {
                            this.saveCounter++;
                        }
                    } else if (i2 == 5) {
                        boolean copySelection = muPDFView3 != null ? muPDFView3.copySelection() : false;
                        this.mTopBarMode = TopBarMode.Accept;
                        if (copySelection) {
                            OoooO0O(R.string.copied_to_clipboard);
                        } else {
                            OoooO0O(R.string.no_text_selected);
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                ViewAnimator viewAnimator12 = this.mTopBarSwitcher;
                if (viewAnimator12 != null) {
                    viewAnimator12.setDisplayedChild(this.mTopBarMode.ordinal());
                }
                MuPDFReaderView muPDFReaderView10 = this.mDocView;
                if (muPDFReaderView10 != null) {
                    muPDFReaderView10.setMode(MuPDFReaderView.Mode.Viewing);
                }
                Oooo00o(id);
                Oooo0(true, false);
            } else if (id == R.id.tv_edit_done) {
                Oooo(new C6461DxDJysLV5r(this, 1));
            } else if (id == R.id.btn_search_back) {
                Oooo0O0(-1);
            } else if (id == R.id.btn_search_forward) {
                Oooo0O0(1);
            } else if (id == R.id.img_back) {
                Oooo000();
                onBackPressed();
            } else {
                if (id == R.id.btnVertical) {
                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_pdf_scroll, this));
                    int i3 = C7211OooOoO0.o0000OO;
                    MuPDFReaderView muPDFReaderView11 = this.mDocView;
                    C7211OooOoO0.scrollingDirection = muPDFReaderView11 != null ? muPDFReaderView11.getScrollingDirection() : false;
                    ? sJowARcXwM = new C5020SJowARcXwM(this);
                    sJowARcXwM.OooOO0o(new C6460BsUTWEAMAI(this, 0));
                    sJowARcXwM.show();
                }
                if (id == R.id.btnPdfToImage) {
                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_pdf_p2i, this));
                    Uri uri2 = this.uri;
                    File file = new File(Uri.decode(uri2 != null ? uri2.getEncodedPath() : null));
                    if (PreferenceHolder.INSTANCE.isSubscribed(this)) {
                        OooOo00(file);
                    } else {
                        oOOO0O0O.oO000O0O.OyIbF7L6XB oyIbF7L6XB = new oOOO0O0O.oO000O0O.OyIbF7L6XB(this, DocumentType.PDF, new oOOO0O0O.o0oo00o.OyIbF7L6XB(this, file));
                        if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7.eyd3OXAZgV(this)) {
                            oyIbF7L6XB.show();
                        }
                    }
                }
                if (id == R.id.btnMore) {
                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_pdf_setting, this));
                    Uri uri3 = this.uri;
                    MasterDocsEntity OooOo0o = OooOo0o(new File(Uri.decode(uri3 != null ? uri3.getEncodedPath() : null)));
                    if (this.uri != null) {
                        DxDJysLV5r dxDJysLV5r = this.dialogDocMore;
                        if (dxDJysLV5r == null) {
                            long OooOoO0 = OooOoO0();
                            DocumentsDao OooOooo = C8255OooO0o0.OooOooo(this);
                            Uri uri4 = this.uri;
                            DxDJysLV5r dxDJysLV5r2 = new DxDJysLV5r(this, OooOoO0, OooOooo, new File(Uri.decode(uri4 != null ? uri4.getEncodedPath() : null)), new C4022HISPj7KHQ7(6, this, OooOo0o));
                            this.dialogDocMore = dxDJysLV5r2;
                            dxDJysLV5r2.show();
                        } else {
                            dxDJysLV5r.show();
                        }
                    }
                }
                if (id == R.id.btnRotate) {
                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_pdf_orientation, this));
                    OooOOoo();
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:55:0x0137 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0158  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01ac  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01ca  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r14) {
        /*
            r13 = this;
            super.onCreate(r14)
            r13.mActivity = r13
            android.view.Window r0 = r13.getWindow()
            r1 = 2131100081(0x7f0601b1, float:1.7812533E38)
            int r2 = r13.getColor(r1)
            r0.setStatusBarColor(r2)
            r0 = 2131953165(0x7f13060d, float:1.9542793E38)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0Oo(r0, r13)
            int r0 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColor(r13, r1)
            boolean r0 = oOOO0O0O.o0OoOO.C5032HISPj7KHQ7.DxDJysLV5r(r0)
            android.view.Window r1 = r13.getWindow()
            android.view.View r1 = r1.getDecorView()
            java.lang.String r2 = "getDecorView(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r2)
            int r2 = r1.getSystemUiVisibility()
            if (r0 == 0) goto L_0x0037
            r0 = r2 | 8192(0x2000, float:1.14794E-41)
            goto L_0x0039
        L_0x0037:
            r0 = r2 & -8193(0xffffffffffffdfff, float:NaN)
        L_0x0039:
            r1.setSystemUiVisibility(r0)
            com.artifex.mupdfdemo.MuPDFCore r0 = r13.core
            if (r0 != 0) goto L_0x0058
            java.lang.Object r0 = r13.getLastCustomNonConfigurationInstance()
            com.artifex.mupdfdemo.MuPDFCore r0 = (com.artifex.mupdfdemo.MuPDFCore) r0
            r13.core = r0
            if (r14 == 0) goto L_0x0058
            java.lang.String r0 = "FileName"
            boolean r1 = r14.containsKey(r0)
            if (r1 == 0) goto L_0x0058
            java.lang.String r0 = r14.getString(r0)
            r13.mFileName = r0
        L_0x0058:
            com.artifex.mupdfdemo.MuPDFCore r0 = r13.core
            if (r0 != 0) goto L_0x01d6
            android.content.Intent r0 = r13.getIntent()
            java.lang.String r1 = r0.getAction()
            java.lang.String r2 = "android.intent.action.VIEW"
            boolean r1 = r2.equals(r1)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x01a2
            android.net.Uri r1 = r0.getData()
            r13.uri = r1
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "URI to open is: "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            java.io.PrintStream r4 = java.lang.System.out
            r4.println(r1)
            android.net.Uri r1 = r13.uri
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r4 = "content://"
            r5 = 0
            boolean r1 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r1, r4, r5)
            if (r1 == 0) goto L_0x0138
            android.net.Uri r1 = r13.uri     // Catch:{ Exception -> 0x00b0, OutOfMemoryError -> 0x00ad }
            if (r1 == 0) goto L_0x00cb
            android.content.ContentResolver r4 = r13.getContentResolver()     // Catch:{ Exception -> 0x00b0, OutOfMemoryError -> 0x00ad }
            java.io.InputStream r1 = r4.openInputStream(r1)     // Catch:{ Exception -> 0x00b0, OutOfMemoryError -> 0x00ad }
            if (r1 == 0) goto L_0x00b3
            int r4 = r1.available()     // Catch:{ Exception -> 0x00b0, OutOfMemoryError -> 0x00ad }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x00b0, OutOfMemoryError -> 0x00ad }
            goto L_0x00b4
        L_0x00ad:
            r1 = move-exception
            r6 = r2
            goto L_0x00ce
        L_0x00b0:
            r1 = move-exception
            r6 = r2
            goto L_0x00da
        L_0x00b3:
            r4 = r2
        L_0x00b4:
            if (r4 == 0) goto L_0x00c7
            int r4 = r4.intValue()     // Catch:{ Exception -> 0x00b0, OutOfMemoryError -> 0x00ad }
            byte[] r6 = new byte[r4]     // Catch:{ Exception -> 0x00b0, OutOfMemoryError -> 0x00ad }
            r1.read(r6, r5, r4)     // Catch:{ Exception -> 0x00c5, OutOfMemoryError -> 0x00c3 }
            r1.close()     // Catch:{ Exception -> 0x00c5, OutOfMemoryError -> 0x00c3 }
            goto L_0x00c8
        L_0x00c3:
            r1 = move-exception
            goto L_0x00ce
        L_0x00c5:
            r1 = move-exception
            goto L_0x00da
        L_0x00c7:
            r6 = r2
        L_0x00c8:
            r1 = r2
            goto L_0x0135
        L_0x00cb:
            r1 = r2
            r6 = r1
            goto L_0x0135
        L_0x00ce:
            java.lang.String r4 = "Out of memory during buffer reading"
            java.io.PrintStream r7 = java.lang.System.out
            r7.println(r4)
            java.lang.String r1 = r1.toString()
            goto L_0x0135
        L_0x00da:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "Exception reading from stream: "
            r4.<init>(r7)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            java.io.PrintStream r4 = java.lang.System.out
            r4.println(r1)
            android.net.Uri r8 = r13.uri     // Catch:{ Exception -> 0x0103 }
            if (r8 == 0) goto L_0x0105
            android.content.ContentResolver r7 = r13.getContentResolver()     // Catch:{ Exception -> 0x0103 }
            java.lang.String r1 = "_data"
            java.lang.String[] r9 = new java.lang.String[]{r1}     // Catch:{ Exception -> 0x0103 }
            r12 = 0
            r10 = 0
            r11 = 0
            android.database.Cursor r1 = r7.query(r8, r9, r10, r11, r12)     // Catch:{ Exception -> 0x0103 }
            goto L_0x0106
        L_0x0103:
            r1 = move-exception
            goto L_0x011e
        L_0x0105:
            r1 = r2
        L_0x0106:
            if (r1 == 0) goto L_0x00c8
            boolean r4 = r1.moveToFirst()     // Catch:{ Exception -> 0x0103 }
            if (r4 != r3) goto L_0x00c8
            java.lang.String r1 = r1.getString(r5)     // Catch:{ Exception -> 0x0103 }
            if (r1 != 0) goto L_0x0117
            java.lang.String r1 = "Couldn't parse data in intent"
            goto L_0x0135
        L_0x0117:
            android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch:{ Exception -> 0x0103 }
            r13.uri = r1     // Catch:{ Exception -> 0x0103 }
            goto L_0x00c8
        L_0x011e:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "Exception in Transformer Prime file manager code: "
            r4.<init>(r7)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            java.io.PrintStream r7 = java.lang.System.out
            r7.println(r4)
            java.lang.String r1 = r1.toString()
        L_0x0135:
            if (r1 == 0) goto L_0x0139
            return
        L_0x0138:
            r6 = r2
        L_0x0139:
            if (r6 == 0) goto L_0x0158
            java.lang.String r0 = r0.getType()
            java.lang.String r1 = "Trying to open byte buffer"
            java.io.PrintStream r4 = java.lang.System.out
            r4.println(r1)
            com.artifex.mupdfdemo.MuPDFCore r1 = new com.artifex.mupdfdemo.MuPDFCore     // Catch:{ Exception -> 0x014e }
            r1.<init>(r13, r6, r0)     // Catch:{ Exception -> 0x014e }
            r13.core = r1     // Catch:{ Exception -> 0x014e }
            goto L_0x0155
        L_0x014e:
            r0 = move-exception
            java.io.PrintStream r1 = java.lang.System.out
            r1.println(r0)
            r1 = r2
        L_0x0155:
            r13.core = r1
            goto L_0x019f
        L_0x0158:
            android.net.Uri r0 = r13.uri
            if (r0 == 0) goto L_0x0161
            java.lang.String r0 = r0.getEncodedPath()
            goto L_0x0162
        L_0x0161:
            r0 = r2
        L_0x0162:
            java.lang.String r0 = android.net.Uri.decode(r0)
            java.lang.String r1 = "decode(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            r1 = 47
            r4 = 6
            int r1 = oOOO0O0O.oO0oOo00.OooOO0.o00000oo(r0, r1, r5, r4)
            r4 = -1
            if (r1 != r4) goto L_0x0177
            r1 = r0
            goto L_0x0181
        L_0x0177:
            int r1 = r1 + r3
            java.lang.String r1 = r0.substring(r1)
            java.lang.String r4 = "substring(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r4)
        L_0x0181:
            r13.mFileName = r1
            java.lang.String r1 = "Trying to open "
            java.lang.String r1 = r1.concat(r0)
            java.io.PrintStream r4 = java.lang.System.out
            r4.println(r1)
            com.artifex.mupdfdemo.MuPDFCore r1 = new com.artifex.mupdfdemo.MuPDFCore     // Catch:{ Exception -> 0x0196 }
            r1.<init>(r13, r0)     // Catch:{ Exception -> 0x0196 }
            r13.core = r1     // Catch:{ Exception -> 0x0196 }
            goto L_0x019d
        L_0x0196:
            r0 = move-exception
            java.io.PrintStream r1 = java.lang.System.out
            r1.println(r0)
            r1 = r2
        L_0x019d:
            r13.core = r1
        L_0x019f:
            com.artifex.mupdfdemo.SearchTaskResult.set(r2)
        L_0x01a2:
            com.artifex.mupdfdemo.MuPDFCore r0 = r13.core
            if (r0 == 0) goto L_0x01ca
            boolean r0 = r0.needsPassword()
            if (r0 != r3) goto L_0x01ca
            com.artifex.mupdfdemo.MuPDFCore r0 = r13.core
            if (r0 == 0) goto L_0x01c9
            android.content.Intent r1 = r13.getIntent()
            if (r1 == 0) goto L_0x01bc
            java.lang.String r2 = "password"
            java.lang.String r2 = r1.getStringExtra(r2)
        L_0x01bc:
            if (r2 != 0) goto L_0x01c0
            java.lang.String r2 = ""
        L_0x01c0:
            boolean r0 = r0.authenticatePassword(r2)
            if (r0 != r3) goto L_0x01c9
            r13.OooOo0(r14)
        L_0x01c9:
            return
        L_0x01ca:
            com.artifex.mupdfdemo.MuPDFCore r0 = r13.core
            if (r0 == 0) goto L_0x01d6
            int r0 = r0.countPages()
            if (r0 != 0) goto L_0x01d6
            r13.core = r2
        L_0x01d6:
            com.artifex.mupdfdemo.MuPDFCore r0 = r13.core
            if (r0 != 0) goto L_0x01db
            goto L_0x01de
        L_0x01db:
            r13.OooOo0(r14)
        L_0x01de:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.pdfpro.ui.activities.PdfViewActivity.onCreate(android.os.Bundle):void");
    }

    public final void onDestroy() {
        MuPDFReaderView muPDFReaderView = this.mDocView;
        if (!(muPDFReaderView == null || muPDFReaderView == null)) {
            muPDFReaderView.applyToChildren(new ViewMapper());
        }
        MuPDFCore muPDFCore = this.core;
        if (!(muPDFCore == null || muPDFCore == null)) {
            muPDFCore.onDestroy();
        }
        AsyncTask<Void, Void, MuPDFAlert> asyncTask = this.mAlertTask;
        if (asyncTask != null) {
            if (asyncTask != null) {
                asyncTask.cancel(true);
            }
            this.mAlertTask = null;
        }
        this.core = null;
        this.saveCounter = 0;
        super.onDestroy();
    }

    public final void onPause() {
        MuPDFReaderView muPDFReaderView;
        super.onPause();
        SearchTask searchTask = this.mSearchTask;
        if (searchTask != null) {
            searchTask.stop();
        }
        if (!(this.mFileName == null || (muPDFReaderView = this.mDocView) == null)) {
            int displayedViewIndex = muPDFReaderView.getDisplayedViewIndex();
            if (C6377DxDJysLV5r.instance == null) {
                C6377DxDJysLV5r.instance = new C6377DxDJysLV5r(this);
            }
            C6377DxDJysLV5r HISPj7KHQ7 = C6377DxDJysLV5r.instance;
            C8255OooO0o0.OooOO0(HISPj7KHQ7);
            String str = this.mFileName;
            HISPj7KHQ7.R7N8DF4OVS(displayedViewIndex, "page" + str);
        }
        getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this.keyboardVisibilityListener);
    }

    public final boolean onPrepareOptionsMenu(Menu menu) {
        if (!this.mButtonsVisible || this.mTopBarMode == TopBarMode.Search) {
            OoooO00();
            Oooo0o0();
        } else {
            OooOooo();
        }
        return super.onPrepareOptionsMenu(menu);
    }

    public final void onResume() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        super.onResume();
        getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(this.keyboardVisibilityListener);
        if (PreferenceHolder.INSTANCE.isSubscribed(this) && (frameLayout = this.flNative) != null && frameLayout.getVisibility() == 0 && (frameLayout2 = this.flNative) != null) {
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(frameLayout2);
        }
    }

    public final Object onRetainCustomNonConfigurationInstance() {
        MuPDFCore muPDFCore = this.core;
        this.core = null;
        return muPDFCore;
    }

    public final void onSaveInstanceState(Bundle bundle) {
        C8255OooO0o0.OooOOO0(bundle, "outState");
        super.onSaveInstanceState(bundle);
        String str = this.mFileName;
        if (!(str == null || this.mDocView == null)) {
            bundle.putString("FileName", str);
            MuPDFReaderView muPDFReaderView = this.mDocView;
            if (muPDFReaderView != null) {
                int displayedViewIndex = muPDFReaderView.getDisplayedViewIndex();
                if (C6377DxDJysLV5r.instance == null) {
                    C6377DxDJysLV5r.instance = new C6377DxDJysLV5r(this);
                }
                C6377DxDJysLV5r HISPj7KHQ7 = C6377DxDJysLV5r.instance;
                C8255OooO0o0.OooOO0(HISPj7KHQ7);
                String str2 = this.mFileName;
                HISPj7KHQ7.R7N8DF4OVS(displayedViewIndex, "page" + str2);
            }
        }
        if (!this.mButtonsVisible) {
            bundle.putBoolean("ButtonsHidden", true);
        }
        if (this.mTopBarMode == TopBarMode.Search) {
            bundle.putBoolean("SearchMode", true);
        }
        bundle.putString(ShareConstants.MEDIA_URI, String.valueOf(this.uri));
        bundle.putInt("saveCounter", this.saveCounter);
    }

    public final boolean onSearchRequested() {
        if (!this.mButtonsVisible || this.mTopBarMode != TopBarMode.Search) {
            OoooO00();
            Oooo0o();
        } else {
            OooOooo();
        }
        return super.onSearchRequested();
    }

    public final void onStart() {
        MuPDFCore muPDFCore = this.core;
        if (muPDFCore != null) {
            if (muPDFCore != null) {
                muPDFCore.startAlerts();
            }
            this.mAlertsActive = true;
            AsyncTask<Void, Void, MuPDFAlert> asyncTask = this.mAlertTask;
            if (asyncTask != null) {
                asyncTask.cancel(true);
                this.mAlertTask = null;
            }
            AlertDialog alertDialog = this.mAlertDialog;
            if (alertDialog != null) {
                alertDialog.cancel();
                this.mAlertDialog = null;
            }
            oOOO0O0O.o0oo00o.OooO00o oooO00o = new oOOO0O0O.o0oo00o.OooO00o(this);
            this.mAlertTask = oooO00o;
            oooO00o.executeOnExecutor(new ThreadPerTaskExecutor(), new Void[0]);
        }
        super.onStart();
    }

    public final void onStop() {
        if (this.core != null) {
            this.mAlertsActive = false;
            AlertDialog alertDialog = this.mAlertDialog;
            if (alertDialog != null) {
                alertDialog.cancel();
                this.mAlertDialog = null;
            }
            AsyncTask<Void, Void, MuPDFAlert> asyncTask = this.mAlertTask;
            if (asyncTask != null) {
                asyncTask.cancel(true);
                this.mAlertTask = null;
            }
            MuPDFCore muPDFCore = this.core;
            if (muPDFCore != null) {
                muPDFCore.stopAlerts();
            }
        }
        super.onStop();
    }

    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.cWbN6pumKk(this)) {
            AppCompatImageView appCompatImageView = this.btnRotation;
            if (appCompatImageView != null) {
                com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(appCompatImageView);
            }
            AppCompatImageView appCompatImageView2 = this.btnRotation;
            if (appCompatImageView2 != null) {
                com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView2, new C6460BsUTWEAMAI(this, 1));
            }
            ViewAnimator viewAnimator = this.mTopBarSwitcher;
            if (viewAnimator != null) {
                com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(viewAnimator);
            }
            RecyclerView recyclerView = this.mpriviewreycler;
            if (recyclerView != null) {
                com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(recyclerView);
            }
            OooOooO(8);
            TopBarMode topBarMode = this.mTopBarMode;
            TopBarMode topBarMode2 = TopBarMode.Search;
            if (topBarMode != topBarMode2) {
                this.mTopBarMode = topBarMode2;
                ViewAnimator viewAnimator2 = this.mTopBarSwitcher;
                if (viewAnimator2 != null) {
                    viewAnimator2.setDisplayedChild(topBarMode2.ordinal());
                    return;
                }
                return;
            }
            return;
        }
        if (this.mTopBarMode == TopBarMode.Search) {
            TopBarMode topBarMode3 = TopBarMode.Main;
            this.mTopBarMode = topBarMode3;
            ViewAnimator viewAnimator3 = this.mTopBarSwitcher;
            if (viewAnimator3 != null) {
                viewAnimator3.setDisplayedChild(topBarMode3.ordinal());
            }
        }
        OooOooO(0);
        AppCompatImageView appCompatImageView3 = this.btnRotation;
        if (appCompatImageView3 != null) {
            com.grow.commondata.utils.HISPj7KHQ7.HISPj7KHQ7(appCompatImageView3);
        }
        ViewAnimator viewAnimator4 = this.mTopBarSwitcher;
        if (viewAnimator4 != null) {
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(viewAnimator4);
        }
        RecyclerView recyclerView2 = this.mpriviewreycler;
        if (recyclerView2 != null) {
            com.grow.commondata.utils.HISPj7KHQ7.DxDJysLV5r(recyclerView2);
        }
    }

    public final void performPickFor(FilePicker filePicker) {
    }
}
