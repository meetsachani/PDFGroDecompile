package com.artifex.sonui.editor;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.artifex.solib.ConfigOptions;
import com.artifex.solib.SOBitmap;
import com.artifex.solib.SODoc;
import com.artifex.solib.SODocSaveListener;
import com.artifex.solib.SOSelectionLimits;
import com.artifex.solib.a;
import com.artifex.solib.k;
import com.artifex.solib.p;
import com.artifex.sonui.editor.NUIView;
import com.artifex.sonui.editor.SODocSession;
import com.ironsource.d9;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.enums.DocumentType;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.AdsLocalExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.BackgroundTaskKt$callInCoroutine$1;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.Wja3o2vx62;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.rc_module.AdsControlModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RcDocumentFunctionManager;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.BottomBtn;
import com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o00O00oO.C2023OooOO0O;
import oOOO0O0O.o00OoOO0.C2490Oooo0o0;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0O0000O.BsUTWEAMAI;
import oOOO0O0O.o0O0000O.C3575HISPj7KHQ7;
import oOOO0O0O.o0O0000O.C3576Wja3o2vx62;
import oOOO0O0O.o0O0000O.C3577eyd3OXAZgV;
import oOOO0O0O.o0O0000O.R7N8DF4OVS;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oooOo.C7033HISPj7KHQ7;
import oOOO0O0O.o0oooo00.C7106BsUTWEAMAI;
import oOOO0O0O.o0oooo00.C7129eyd3OXAZgV;
import oOOO0O0O.oO000O0O.C7201OooO0oO;
import oOOO0O0O.oO000O0O.C7204OooOOOo;
import oOOO0O0O.oO000O0O.C7206OooOOo0;
import oOOO0O0O.oO000O0O.C7207OooOOoo;
import oOOO0O0O.oO000O0O.DxDJysLV5r;
import oOOO0O0O.oO000o0.OooO0O0;
import oOOO0O0O.oO000oOO.C7240HISPj7KHQ7;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class NUIDocView extends FrameLayout implements View.OnClickListener, DocViewHost {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static int OVERSIZE_MARGIN;
    private static NUIDocView mNUIDocView;
    private int RS = 0;
    private final SOBitmap[] S = {null, null};
    /* access modifiers changed from: private */
    public boolean T = false;
    /* access modifiers changed from: private */
    public String U = null;
    private int V = -1;
    private boolean W = false;
    private boolean aa = false;
    /* access modifiers changed from: private */
    public k ah;
    private final ArrayList<String> ai = new ArrayList<>();
    private int an = 0;
    private boolean ao = false;
    /* access modifiers changed from: private */
    public boolean ap = false;
    private boolean au = false;
    private boolean aw = false;
    protected ConstraintLayout bottomContainer;
    public ConstraintLayout bottomToolBar;
    private ConstraintLayout bottomToolBarEdit;
    protected EditBtn btnAlignCenter;
    protected EditBtn btnAlignJustify;
    protected EditBtn btnAlignLeft;
    protected EditBtn btnAlignRight;
    protected ImageView btnBack;
    /* access modifiers changed from: private */
    public AppCompatImageView btnClearSearchText;
    protected AppCompatImageView btnCloseEdit;
    protected EditBtn btnCopy;
    protected EditBtn btnCut;
    private ImageView btnDocMore;
    protected ImageView btnEditRedo;
    protected AppCompatTextView btnEditSave;
    protected BottomBtn btnEditTab;
    protected ImageView btnEditUndo;
    protected EditBtn btnFontDown;
    protected EditBtn btnFontUp;
    protected AppCompatImageView btnFullScreen;
    protected EditBtn btnIndentDecrease;
    protected EditBtn btnIndentIncrease;
    protected EditBtn btnInsertImage;
    protected EditBtn btnInsertPhoto;
    protected EditBtn btnListBullets;
    protected EditBtn btnListNumbers;
    private ImageView btnMore;
    protected ImageView btnPagePreview;
    protected EditBtn btnPaste;
    protected ImageView btnRedo;
    protected BottomBtn btnRotateTab;
    protected AppCompatTextView btnSave;
    protected ImageView btnSaveAsPdf;
    private ImageView btnSearch;
    /* access modifiers changed from: private */
    public AppCompatImageView btnSearchNext;
    /* access modifiers changed from: private */
    public AppCompatImageView btnSearchPrevious;
    protected BottomBtn btnSearchTab;
    protected EditBtn btnTextBg;
    protected EditBtn btnTextBold;
    protected EditBtn btnTextColor;
    protected EditBtn btnTextItalic;
    protected EditBtn btnTextStrikeTrough;
    protected EditBtn btnTextUnder;
    protected BottomBtn btnThumbnailTab;
    protected ImageView btnUndo;
    /* access modifiers changed from: private */
    public boolean c = false;
    private ConstraintLayout clFloatingEdit;
    private DxDJysLV5r dialogDocMore;
    private RcDocumentFunctionManager documentFunctionControl = null;
    private long documentId = 0;
    /* access modifiers changed from: private */
    public Boolean e;
    /* access modifiers changed from: private */
    public SOEditText edtSearchTextInput;
    private String fileExtension = "";
    private FrameLayout flNative;
    protected ConstraintLayout headerContainer;
    private InputView inputView = null;
    private boolean isPageVisible = true;
    private ImageView ivRotate;
    private AppCompatImageView ivRotation;
    /* access modifiers changed from: private */
    public String k;
    protected boolean keyboardShown = false;
    /* access modifiers changed from: private */
    public String l;
    /* access modifiers changed from: private */
    public LinearLayout llBgColorContainer;
    /* access modifiers changed from: private */
    public LinearLayout llTextColorContainer;
    private p m = null;
    protected PageAdapter mAdapter;
    protected ConfigOptions mConfigOptions = null;
    /* access modifiers changed from: private */
    public DocListPagesView mDocListPageViews;
    /* access modifiers changed from: private */
    public DocView mDocView;
    NUIView.OnDoneListener mDoneListener = null;
    protected boolean mFinished = false;
    protected boolean mIsSession = false;
    private int mKeyboardHeight = 0;
    protected int mPageCount;
    private OooO0O0 mProgressDialog;
    /* access modifiers changed from: private */
    public Runnable mRunnable = null;
    /* access modifiers changed from: private */
    public SOFileState mSOFileState;
    protected SODocSession mSession;
    /* access modifiers changed from: private */
    public SOFileDatabase mSoFileDatabase;
    protected Uri mStartUri = null;
    protected SOFileState mState = null;
    private View mView = null;
    /* access modifiers changed from: private */
    public SODataLeakHandlers n;
    private int pageNumber = 0;
    /* access modifiers changed from: private */
    public ProgressDialog progressDialog = null;
    /* access modifiers changed from: private */
    public ConstraintLayout searchBackForwardContainer;
    protected AppCompatImageView shadowBottom;
    protected ConstraintLayout toolbarContainer;
    protected ConstraintLayout toolbarEditContainer;
    protected ConstraintLayout toolbarSearchContainer;
    private AppCompatImageView tvCancelSearch;
    protected TextView tvPageNumber;

    public class TabData {
        public int contentId;
        public int layoutId;
        public String name;
        public int visibility;

        public TabData(String str, int i, int i2, int i3) {
            this.name = str;
            this.contentId = i;
            this.layoutId = i2;
            this.visibility = i3;
        }
    }

    public NUIDocView(Context context) {
        super(context);
        init(context);
    }

    private void a() {
        int height = this.mView.getHeight();
        int i = (height * 15) / 100;
        Rect rect = new Rect();
        this.mView.getWindowVisibleDisplayFrame(rect);
        this.mKeyboardHeight = height - rect.bottom;
        Resources resources = getContext().getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
        if ((identifier > 0 && resources.getBoolean(identifier)) || Utilities.isEmulator()) {
            int identifier2 = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            this.mKeyboardHeight -= identifier2 > 0 ? resources.getDimensionPixelSize(identifier2) : 0;
        }
        if (this.mKeyboardHeight < i) {
            this.mKeyboardHeight = 0;
            if (this.keyboardShown) {
                onShowKeyboard(false);
            }
        } else if (!this.keyboardShown) {
            onShowKeyboard(true);
        }
    }

    private void c() {
        this.c = false;
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(getLayoutId(), (ViewGroup) null);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                NUIDocView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                if (!NUIDocView.this.c) {
                    NUIDocView.this.mConfigOptions.b();
                    NUIDocView.this.afterFirstLayoutComplete();
                    NUIDocView.this.c = true;
                }
            }
        });
        addView(viewGroup);
        onCreatedView(viewGroup);
    }

    /* access modifiers changed from: private */
    public void cancelSearchClick() {
        activity().runOnUiThread(new C3576Wja3o2vx62(this, 2));
    }

    private void clickRotation() {
        h();
        changeOrientationOnClick();
        onSelectionChanged();
        hidePages();
        layoutNow();
    }

    public static NUIDocView currentNUIDocView() {
        return mNUIDocView;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0040, code lost:
        android.util.Log.i("NUIDocView", "initClipboardHandler implementation unavailable");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0045, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0049, code lost:
        r1 = "initClipboardHandler() experienced unexpected exception [LinkageError]";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004c, code lost:
        r1 = "initClipboardHandler() experienced unexpected exception [ExceptionInInitializerError]";
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:11:? A[ExcHandler: Exception (unused java.lang.Exception), SYNTHETIC, Splitter:B:1:0x0002] */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[ExcHandler: LinkageError (unused java.lang.LinkageError), SYNTHETIC, Splitter:B:1:0x0002] */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[ExcHandler: ExceptionInInitializerError (unused java.lang.ExceptionInInitializerError), SYNTHETIC, Splitter:B:1:0x0002] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void d() {
        /*
            r5 = this;
            java.lang.String r0 = "NUIDocView"
            android.app.Activity r1 = r5.activity()     // Catch:{ ExceptionInInitializerError -> 0x004c, LinkageError -> 0x0049, SecurityException -> 0x0046, Exception -> 0x0040 }
            com.artifex.solib.k.b((android.app.Activity) r1)     // Catch:{ ExceptionInInitializerError -> 0x004c, LinkageError -> 0x0049, SecurityException -> 0x0046, Exception -> 0x0040 }
            com.artifex.solib.j r1 = com.artifex.solib.SOLib.e()     // Catch:{ ExceptionInInitializerError -> 0x004c, LinkageError -> 0x0049, SecurityException -> 0x0046, Exception -> 0x0040 }
            if (r1 == 0) goto L_0x0032
            android.app.Activity r2 = r5.activity()     // Catch:{ ExceptionInInitializerError -> 0x004c, LinkageError -> 0x0049, SecurityException -> 0x0017, Exception -> 0x0040 }
            r1.a((android.app.Activity) r2)     // Catch:{ ExceptionInInitializerError -> 0x004c, LinkageError -> 0x0049, SecurityException -> 0x0017, Exception -> 0x0040 }
            return
        L_0x0017:
            r1 = move-exception
            java.lang.Class r2 = r5.getClass()
            java.lang.String r2 = r2.getSimpleName()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "d: ERROR: "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            android.util.Log.e(r2, r1)
            goto L_0x0046
        L_0x0032:
            java.lang.Class r1 = r5.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r2 = "d: (var1 == null)"
            android.util.Log.e(r1, r2)
            goto L_0x0046
        L_0x0040:
            java.lang.String r1 = "initClipboardHandler implementation unavailable"
            android.util.Log.i(r0, r1)
            return
        L_0x0046:
            java.lang.String r1 = "initClipboardHandler() experienced unexpected exception [SecurityException]"
            goto L_0x004e
        L_0x0049:
            java.lang.String r1 = "initClipboardHandler() experienced unexpected exception [LinkageError]"
            goto L_0x004e
        L_0x004c:
            java.lang.String r1 = "initClipboardHandler() experienced unexpected exception [ExceptionInInitializerError]"
        L_0x004e:
            android.util.Log.e(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.NUIDocView.d():void");
    }

    /* access modifiers changed from: private */
    public void dismissProgressDialog() {
        activity().runOnUiThread(new C3576Wja3o2vx62(this, 7));
    }

    private RcDocumentFunctionManager documentFunctionControl() {
        if (this.documentFunctionControl == null) {
            this.documentFunctionControl = eyd3OXAZgV.BsUTWEAMAI().OyIbF7L6XB();
        }
        return this.documentFunctionControl;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0043, code lost:
        r1 = "setDataLeakHandlers() experienced unexpected exception [SecurityException]";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0046, code lost:
        r1 = "setDataLeakHandlers() experienced unexpected exception [LinkageError]";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0049, code lost:
        r1 = "setDataLeakHandlers() experienced unexpected exception [ExceptionInInitializerError]";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004b, code lost:
        android.util.Log.e("NUIDocView", r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x004e, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0012, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0013, code lost:
        r2 = getClass().getSimpleName();
        android.util.Log.e(r2, "e: ERROR " + r1);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[ExcHandler: SecurityException (unused java.lang.SecurityException), SYNTHETIC, Splitter:B:1:0x0002] */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[ExcHandler: LinkageError (unused java.lang.LinkageError), SYNTHETIC, Splitter:B:1:0x0002] */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[ExcHandler: ExceptionInInitializerError (unused java.lang.ExceptionInInitializerError), SYNTHETIC, Splitter:B:1:0x0002] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void e() {
        /*
            r5 = this;
            java.lang.String r0 = "NUIDocView"
            com.artifex.sonui.editor.SODataLeakHandlers r1 = com.artifex.sonui.editor.Utilities.getDataLeakHandlers()     // Catch:{ ExceptionInInitializerError -> 0x0049, LinkageError -> 0x0046, SecurityException -> 0x0043, Exception -> 0x003d }
            r5.n = r1     // Catch:{ ExceptionInInitializerError -> 0x0049, LinkageError -> 0x0046, SecurityException -> 0x0043, Exception -> 0x003d }
            if (r1 == 0) goto L_0x002d
            android.app.Activity r2 = r5.activity()     // Catch:{ ExceptionInInitializerError -> 0x0049, LinkageError -> 0x0046, SecurityException -> 0x0043, IOException -> 0x0012 }
            r1.initDataLeakHandlers(r2)     // Catch:{ ExceptionInInitializerError -> 0x0049, LinkageError -> 0x0046, SecurityException -> 0x0043, IOException -> 0x0012 }
            return
        L_0x0012:
            r1 = move-exception
            java.lang.Class r2 = r5.getClass()
            java.lang.String r2 = r2.getSimpleName()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "e: ERROR "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            android.util.Log.e(r2, r1)
            goto L_0x003a
        L_0x002d:
            java.lang.Class r1 = r5.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r2 = "e: (var1 == null)"
            android.util.Log.e(r1, r2)
        L_0x003a:
            java.lang.String r1 = "DataLeakHandlers IOException"
            goto L_0x003f
        L_0x003d:
            java.lang.String r1 = "DataLeakHandlers implementation unavailable"
        L_0x003f:
            android.util.Log.i(r0, r1)
            return
        L_0x0043:
            java.lang.String r1 = "setDataLeakHandlers() experienced unexpected exception [SecurityException]"
            goto L_0x004b
        L_0x0046:
            java.lang.String r1 = "setDataLeakHandlers() experienced unexpected exception [LinkageError]"
            goto L_0x004b
        L_0x0049:
            java.lang.String r1 = "setDataLeakHandlers() experienced unexpected exception [ExceptionInInitializerError]"
        L_0x004b:
            android.util.Log.e(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.NUIDocView.e():void");
    }

    /* access modifiers changed from: private */
    public void f() {
        int i;
        Point realScreenSize = Utilities.getRealScreenSize(activity());
        int i2 = realScreenSize.x > realScreenSize.y ? 2 : 1;
        if (this.ao || !(i2 == (i = this.an) || i == 0)) {
            onOrientationChange();
        }
        this.ao = false;
        this.an = i2;
    }

    private void g() {
        this.mDocView.requestLayout();
        if (usePagesView() && isPageListVisible()) {
            this.mDocListPageViews.requestLayout();
        }
    }

    private void h() {
        Utilities.hideKeyboard(getContext());
    }

    private void handleEditDocumentButton(int i) {
        if (this.clFloatingEdit == null) {
            return;
        }
        if (documentFunctionControl().getEnableEditForOtherDocuments()) {
            this.clFloatingEdit.setVisibility(i);
        } else {
            this.clFloatingEdit.setVisibility(8);
        }
    }

    private void init(Context context) {
        this.mView = ((Activity) getContext()).getWindow().getDecorView();
        a.a(context);
        this.V = context.getResources().getConfiguration().keyboard;
        this.mConfigOptions = ConfigOptions.a();
        Intent intent = activity().getIntent();
        if (intent != null && intent.hasExtra("ID")) {
            this.documentId = intent.getLongExtra("ID", 0);
        }
    }

    private void k() {
        if (this.m == null) {
            this.m = new p() {
                /* access modifiers changed from: private */
                public /* synthetic */ Unit lambda$a$0() {
                    NUIDocView.this.edtSearchTextInput.requestFocus();
                    Utilities.showKeyboard(NUIDocView.this.getContext());
                    return null;
                }

                /* access modifiers changed from: private */
                public /* synthetic */ Unit lambda$a$1() {
                    NUIDocView.this.cancelSearchClick();
                    return null;
                }

                public void a(int i) {
                }

                public boolean b() {
                    NUIDocView.this.searchText();
                    return true;
                }

                public boolean c() {
                    NUIDocView.this.searchText();
                    return true;
                }

                public void d() {
                    NUIDocView.this.v();
                }

                public void e() {
                    NUIDocView.this.v();
                }

                public void a() {
                    NUIDocView.this.v();
                    Utilities.hideKeyboard(NUIDocView.this.getContext());
                    new C7207OooOOoo(NUIDocView.this.getContext(), new R7N8DF4OVS(this, 0), new R7N8DF4OVS(this, 1)).show();
                }

                public void a(int i, RectF rectF) {
                    NUIDocView.this.v();
                    NUIDocView.this.getDocView().onFoundText(i, rectF);
                }
            };
            this.mSession.getDoc().a(this.m);
        }
        this.mSession.getDoc().c(false);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$a$0() {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$afterFirstLayoutComplete$6(View view) {
        showGotoPageDialog();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean lambda$afterFirstLayoutComplete$7(SOEditText sOEditText, int i, KeyEvent keyEvent) {
        if (i != 5) {
            return false;
        }
        onSearchNext();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$cancelSearchClick$17() {
        h();
        if (this.clFloatingEdit != null) {
            handleEditDocumentButton(0);
        }
        AppCompatImageView appCompatImageView = this.btnFullScreen;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(0);
        }
        if (this.bottomToolBar != null) {
            this.bottomContainer.setVisibility(0);
        }
        ConstraintLayout constraintLayout = this.toolbarContainer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.toolbarSearchContainer;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        ConstraintLayout constraintLayout3 = this.searchBackForwardContainer;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        showPages();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$closeEditClick$18() {
        AppCompatImageView appCompatImageView = this.btnFullScreen;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(0);
        }
        ConstraintLayout constraintLayout = this.bottomContainer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.toolbarContainer;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        ConstraintLayout constraintLayout3 = this.bottomContainer;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(0);
        }
        if (this.clFloatingEdit != null) {
            handleEditDocumentButton(0);
        }
        ConstraintLayout constraintLayout4 = this.bottomToolBar;
        if (constraintLayout4 != null) {
            constraintLayout4.setFocusable(true);
            this.bottomToolBar.setClickable(true);
        }
        ConstraintLayout constraintLayout5 = this.bottomToolBarEdit;
        if (constraintLayout5 != null) {
            constraintLayout5.setVisibility(8);
        }
        setEnableBottomBtn(true);
        ConstraintLayout constraintLayout6 = this.toolbarSearchContainer;
        if (constraintLayout6 != null) {
            constraintLayout6.setVisibility(8);
        }
        ConstraintLayout constraintLayout7 = this.toolbarEditContainer;
        if (constraintLayout7 != null) {
            constraintLayout7.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$dismissProgressDialog$5() {
        OooO0O0 oooO0O0;
        if (HISPj7KHQ7.eyd3OXAZgV(activity()) && (oooO0O0 = this.mProgressDialog) != null && oooO0O0.isShowing() && this.mProgressDialog.getWindow() != null && this.mProgressDialog.getWindow().getDecorView().isAttachedToWindow()) {
            this.mProgressDialog.dismiss();
        }
        this.mProgressDialog = null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$doSave$10(int i, int i2) {
        if (i == 0) {
            this.mSOFileState.saveFile();
            SODataLeakHandlers sODataLeakHandlers = this.n;
            if (sODataLeakHandlers != null) {
                sODataLeakHandlers.postSaveHandler(new C3575HISPj7KHQ7(this));
                return;
            }
            this.mSOFileState.closeFile();
            prefinish();
            return;
        }
        this.mSOFileState.closeFile();
        Utilities.showMessage(activity(), activity().getString(R.string.sodk_editor_error), String.format(activity().getString(R.string.sodk_editor_error_saving_document_code), new Object[]{Integer.valueOf(i2)}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$doSave$11() {
        Utilities.createAndShowWaitSpinner(getContext());
        SODocSession sODocSession = this.mSession;
        SODoc doc = sODocSession != null ? sODocSession.getDoc() : null;
        if (doc != null) {
            doc.a(this.mSOFileState.getInternalPath(), (SODocSaveListener) new C3575HISPj7KHQ7(this));
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$doSave$12() {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$doSave$9(int i, String str) {
        this.mSOFileState.closeFile();
        prefinish();
    }

    /* access modifiers changed from: private */
    public void lambda$goBack$13(final boolean z) {
        C7206OooOOo0 oooOOo0 = new C7206OooOOo0(getContext(), new C7204OooOOOo() {
            /* access modifiers changed from: private */
            public /* synthetic */ void lambda$onDiscard$0() {
                NUIDocView.this.mSOFileState.closeFile();
                NUIDocView.this.e = Boolean.FALSE;
                NUIDocView.this.prefinish();
            }

            /* access modifiers changed from: private */
            public /* synthetic */ void lambda$onSave$1() {
                NUIDocView.this.mSOFileState.closeFile();
                NUIDocView.this.prefinish();
            }

            /* access modifiers changed from: private */
            public /* synthetic */ void lambda$onSave$2(boolean z, int i, String str) {
                NUIDocView.this.showGeneralInterstitialAdOnBackPress(z, new Wja3o2vx62(this, 2));
            }

            /* access modifiers changed from: private */
            public /* synthetic */ void lambda$onSave$3() {
                NUIDocView.this.mSOFileState.closeFile();
                NUIDocView.this.prefinish();
            }

            /* access modifiers changed from: private */
            public /* synthetic */ void lambda$onSave$4(boolean z, int i, int i2) {
                if (i == 0) {
                    NUIDocView.this.mSOFileState.saveFile();
                    if (NUIDocView.this.n != null) {
                        NUIDocView.this.n.postSaveHandler(new HISPj7KHQ7(this, z));
                    } else {
                        NUIDocView.this.showGeneralInterstitialAdOnBackPress(z, new Wja3o2vx62(this, 1));
                    }
                } else {
                    NUIDocView.this.mSOFileState.closeFile();
                    Utilities.showMessage(NUIDocView.this.activity(), NUIDocView.this.activity().getString(R.string.sodk_editor_error), String.format(NUIDocView.this.activity().getString(R.string.sodk_editor_error_saving_document_code), new Object[]{Integer.valueOf(i2)}));
                }
            }

            /* access modifiers changed from: private */
            public /* synthetic */ void lambda$onSave$5(boolean z) {
                if (NUIDocView.this.k != null) {
                    NUIDocView.this.onCustomSaveButton();
                } else if (NUIDocView.this.T) {
                    NUIDocView.this.a(true);
                } else {
                    NUIDocView.this.mSession.getDoc().a(NUIDocView.this.mSOFileState.getInternalPath(), (SODocSaveListener) new HISPj7KHQ7(this, z));
                }
            }

            /* access modifiers changed from: private */
            public static /* synthetic */ void lambda$onSave$6() {
            }

            public void onContinueEditing() {
            }

            public void onDiscard() {
                NUIDocView.this.showGeneralInterstitialAdOnBackPress(z, new Wja3o2vx62(this, 0));
            }

            /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, java.lang.Runnable] */
            public void onSave() {
                NUIDocView.this.preSaveQuestion(new eyd3OXAZgV(this, z), new Object());
            }
        });
        Window window = oooOOo0.getWindow();
        window.getClass();
        oooOOo0.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        window.setLayout(-1, -2);
        oooOOo0.show();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$goBack$14() {
        this.e = Boolean.FALSE;
        prefinish();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$loadAds$23(C2695HISPj7KHQ7 hISPj7KHQ7) {
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$loadAds$24() {
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$loadAds$25() {
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onClick$15() {
        h();
        onSelectionChanged();
        this.bottomToolBar.setClickable(false);
        this.bottomToolBar.setFocusable(false);
        setEnableBottomBtn(false);
        this.bottomToolBarEdit.setVisibility(0);
        handleEditDocumentButton(8);
        this.toolbarSearchContainer.setVisibility(8);
        AppCompatImageView appCompatImageView = this.btnFullScreen;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(0);
        }
        if (this.bottomToolBar != null) {
            this.bottomContainer.setVisibility(0);
        }
        this.toolbarContainer.setVisibility(8);
        this.toolbarEditContainer.setVisibility(0);
        layoutNow();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onClick$16() {
        onSelectionChanged();
        hidePages();
        Utilities.showKeyboard(getContext());
        if (this.clFloatingEdit != null) {
            handleEditDocumentButton(8);
        }
        this.toolbarContainer.setVisibility(8);
        this.toolbarSearchContainer.setVisibility(0);
        AppCompatImageView appCompatImageView = this.btnFullScreen;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(8);
        }
        if (this.bottomToolBar != null) {
            this.bottomContainer.setVisibility(8);
        }
        this.edtSearchTextInput.getText().clear();
        this.edtSearchTextInput.requestFocus();
        layoutNow();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onOrientationChange$19(View view) {
        clickRotation();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit lambda$onSavePDFButtonWithRewardAd$20(Activity activity, Integer num) {
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue == 1) {
                onSavePDFButton();
                return null;
            } else if (intValue != 2) {
                if (intValue == 3) {
                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0OO(R.string.no_internet_connection, activity);
                    return null;
                } else if (intValue != 4) {
                    return null;
                } else {
                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0OO(R.string.watch_full_ads_to_unlock_feature, activity);
                    return null;
                }
            }
        }
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0OO(R.string.ad_is_loading_please_wait, activity);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onSavePDFButtonWithRewardAd$21(Activity activity, AdsControlModel adsControlModel) {
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOo00(activity, getResources().getString(R.string.screen_edit_document), new C2516DxDJysLV5r(2, this, activity), adsControlModel.getControl().getEditDocumentScreen().getRewardEnabled());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$prefinish$22(final ProgressDialog progressDialog2, DialogInterface dialogInterface) {
        new Handler().post(new Runnable() {
            public void run() {
                SODocSession sODocSession = NUIDocView.this.mSession;
                if (sODocSession != null) {
                    sODocSession.destroy();
                }
                Context context = NUIDocView.this.getContext();
                boolean z = false;
                boolean z2 = context != null;
                if (context instanceof Activity) {
                    Activity activity = (Activity) context;
                    if (!activity.isFinishing() && !activity.isDestroyed()) {
                        z = true;
                    }
                    z2 = z;
                }
                if (!(!progressDialog2.isShowing() || !z2 || progressDialog2.getWindow() == null || progressDialog2.getWindow().getDecorView() == null || progressDialog2.getWindow().getDecorView().getWindowToken() == null)) {
                    progressDialog2.dismiss();
                }
                NUIView.OnDoneListener onDoneListener = NUIDocView.this.mDoneListener;
                if (onDoneListener != null) {
                    onDoneListener.done();
                }
            }
        });
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [androidx.room.BsUTWEAMAI] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object lambda$saveIntoDatabase$1(com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity r8) {
        /*
            r7 = this;
            r0 = 2
            r1 = 0
            r2 = 1
            android.content.Context r3 = r7.getContext()
            java.lang.String r4 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r4)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.RoomAppSingleton r4 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.RoomAppSingleton.mInstance
            if (r4 == 0) goto L_0x0013
            goto L_0x0039
        L_0x0013:
            java.lang.Class<com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.RoomAppSingleton> r4 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.RoomAppSingleton.class
            java.lang.String r5 = "pdf_database"
            oOOO0O0O.o00OoOO0.OooOo00 r3 = oOOO0O0O.o00OoOO0.C2495eyd3OXAZgV.HISPj7KHQ7(r3, r4, r5)
            oOOO0O0O.ooo0Oo0.Wja3o2vx62 r4 = new oOOO0O0O.ooo0Oo0.Wja3o2vx62
            r4.<init>(r2, r0, r1)
            oOOO0O0O.ooo0Oo0.Wja3o2vx62 r5 = new oOOO0O0O.ooo0Oo0.Wja3o2vx62
            r6 = 3
            r5.<init>(r0, r6, r2)
            oOOO0O0O.o00OoOo0.Wja3o2vx62[] r0 = new oOOO0O0O.o00OoOo0.C2530Wja3o2vx62[r0]
            r0[r1] = r4
            r0[r2] = r5
            r3.Wja3o2vx62(r0)
            androidx.room.BsUTWEAMAI r0 = r3.DxDJysLV5r()
            r4 = r0
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.RoomAppSingleton r4 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.RoomAppSingleton) r4
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.RoomAppSingleton.mInstance = r4
        L_0x0039:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.daos.DocumentsDao r0 = r4.OooOoO0()
            r0.insert(r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.NUIDocView.lambda$saveIntoDatabase$1(com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit lambda$saveIntoDatabase$2(String str, boolean z, Object obj) {
        this.mSOFileState.setUserPath(str);
        if (z) {
            prefinish();
        }
        if (this.mFinished) {
            return null;
        }
        this.mSOFileState.setHasChanges(false);
        onSelectionChanged();
        reloadFile();
        return null;
    }

    /* access modifiers changed from: private */
    public Unit lambda$saveIntoDatabase$3(File file, String str, boolean z, Long l2) {
        if (l2 != null) {
            MasterDocsEntity masterDocsEntity = new MasterDocsEntity();
            masterDocsEntity.setId(l2.longValue());
            masterDocsEntity.setName(file.getName());
            masterDocsEntity.setFilePath(file.getAbsolutePath());
            masterDocsEntity.setDirectory(file.isDirectory());
            masterDocsEntity.setLastModified(file.lastModified());
            masterDocsEntity.setLength(file.length());
            masterDocsEntity.setExtension(OyIbF7L6XB.Oooo0(file));
            masterDocsEntity.setFormat(C8259OooOO0O.OooOoo(file));
            masterDocsEntity.setLastOpened(System.currentTimeMillis());
            oOOO0O0O.o0O00000.HISPj7KHQ7 hISPj7KHQ7 = new oOOO0O0O.o0O00000.HISPj7KHQ7(1, this, masterDocsEntity);
            C3577eyd3OXAZgV eyd3oxazgv = new C3577eyd3OXAZgV(this, str, z, 0);
            int i = Wja3o2vx62.HISPj7KHQ7;
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62()), (C9869SJowARcXwM) null, (CoroutineStart) null, new BackgroundTaskKt$callInCoroutine$1(hISPj7KHQ7, eyd3oxazgv, (C9872eyd3OXAZgV<? super BackgroundTaskKt$callInCoroutine$1>) null), 3);
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.app.Dialog, oOOO0O0O.oO000o0.OooO0O0] */
    /* access modifiers changed from: private */
    public void lambda$showProgressDialog$4() {
        OooO0O0 oooO0O0;
        Window window;
        Context context = getContext();
        C8255OooO0o0.OooOOO0(context, "context");
        ? dialog = new Dialog(context);
        dialog.setContentView(R.layout.dialog_loading);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        this.mProgressDialog = dialog;
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
            window2.setLayout(-1, -2);
        }
        if (HISPj7KHQ7.eyd3OXAZgV(activity()) && (oooO0O0 = this.mProgressDialog) != null && !oooO0O0.isShowing() && (window = this.mProgressDialog.getWindow()) != null && window.getDecorView().isAttachedToWindow()) {
            this.mProgressDialog.show();
        }
    }

    private void loadAds() {
        AdsControlModel HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7();
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.HISPj7KHQ7.OooO0oo(activity(), getResources().getString(R.string.screen_edit_document), "large_banner", HISPj7KHQ7.getControl().getEditDocumentScreen().getNativeBannerEnabled(), PreferenceHolder.INSTANCE.isSubscribed(activity()), AdsLocalExtKt.HISPj7KHQ7(activity(), HISPj7KHQ7.getType().getSmallType(), "gen", new oOOO0O0O.o.HISPj7KHQ7(8)), this.flNative, true, true, false, new C2490Oooo0o0(3), new C2490Oooo0o0(4));
    }

    private void manageVisiblityTextColorView() {
        if (this.llTextColorContainer.getVisibility() == 0) {
            com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV.OooO0o0(getContext(), this.llTextColorContainer, false, R.dimen.cm_dp_44);
            this.btnTextColor.setChoose(false);
            this.btnTextBg.setEnable(true);
            return;
        }
        com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV.OooO0o0(getContext(), this.llTextColorContainer, true, R.dimen.cm_dp_44);
        this.btnTextColor.setChoose(true);
        this.btnTextBg.setEnable(false);
    }

    private void n() {
        if (this.btnListNumbers.isSelected()) {
            this.mSession.getDoc().B();
        } else if (this.btnListBullets.isSelected()) {
            this.mSession.getDoc().C();
        } else {
            this.mSession.getDoc().A();
        }
    }

    private boolean o() {
        int[] indentationLevel = this.mSession.getDoc().getIndentationLevel();
        return indentationLevel != null && indentationLevel[0] < indentationLevel[1];
    }

    /* access modifiers changed from: private */
    public void onSavePDFButtonWithRewardAd() {
        Activity activity = activity();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            if (PreferenceHolder.INSTANCE.isSubscribed(activity)) {
                onSavePDFButton();
                return;
            }
            oOOO0O0O.oO000O0O.OyIbF7L6XB oyIbF7L6XB = new oOOO0O0O.oO000O0O.OyIbF7L6XB(activity, documentType(), new oOOO0O0O.o00o0000.OyIbF7L6XB(this, 7, activity, eyd3OXAZgV.HISPj7KHQ7()));
            if (!activity.isFinishing() && !activity.isDestroyed()) {
                oyIbF7L6XB.show();
            }
        }
    }

    private boolean p() {
        int[] indentationLevel = this.mSession.getDoc().getIndentationLevel();
        return indentationLevel != null && indentationLevel[0] > 0;
    }

    private void preloadAds() {
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.HISPj7KHQ7.OooO0OO(activity(), C3607eyd3OXAZgV.OooOo0o(R.string.screen_edit_document, activity()), "gen", eyd3OXAZgV.HISPj7KHQ7().getControl().getEditDocumentScreen().getRewardEnabled());
    }

    private void q() {
        DocListPagesView docListPagesView;
        DocView docView = this.mDocView;
        if (docView != null) {
            docView.releaseBitmaps();
        }
        if (usePagesView() && (docListPagesView = this.mDocListPageViews) != null) {
            docListPagesView.releaseBitmaps();
        }
        int i = 0;
        while (true) {
            SOBitmap[] sOBitmapArr = this.S;
            if (i < sOBitmapArr.length) {
                SOBitmap sOBitmap = sOBitmapArr[i];
                if (sOBitmap != null) {
                    sOBitmap.a().recycle();
                    this.S[i] = null;
                }
                i++;
            } else {
                return;
            }
        }
    }

    private void s() {
        DocListPagesView docListPagesView;
        DocView docView = this.mDocView;
        if (docView != null) {
            docView.setBitmaps(this.S);
        }
        if (usePagesView() && (docListPagesView = this.mDocListPageViews) != null) {
            docListPagesView.setBitmaps(this.S);
        }
    }

    /* access modifiers changed from: private */
    public void saveIntoDatabase(String str, boolean z) {
        File file = new File(str);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String Oooo0 = OyIbF7L6XB.Oooo0(file);
        Locale locale = Locale.getDefault();
        C8255OooO0o0.OooOO0o(locale, "getDefault(...)");
        String lowerCase = Oooo0.toLowerCase(locale);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        arrayList2.add(String.valueOf(singleton.getMimeTypeFromExtension(lowerCase)));
        arrayList.add(file);
        C8259OooOO0O.o00Oo0(getContext(), arrayList, arrayList2, new R7N8DF4OVS(this, file, str, z));
    }

    /* access modifiers changed from: private */
    public void searchText() {
        this.edtSearchTextInput.requestFocus();
        Utilities.showKeyboard(getContext());
        u();
        String obj = this.edtSearchTextInput.getText().toString();
        SODoc doc = getDoc();
        try {
            if (!doc.p() && !obj.isEmpty()) {
                doc.b(obj);
                doc.q();
            }
        } catch (Exception unused) {
        }
    }

    /* access modifiers changed from: private */
    public void setActionToActivity(String str) {
        if (str != null) {
            Intent intent = new Intent();
            intent.setAction(str);
            intent.putExtra("action", str);
            activity().setResult(-1, intent);
        }
    }

    /* access modifiers changed from: private */
    public void setDisableClick() {
        setEnableButton(this, false);
    }

    private void setEnableButton(View view, boolean z) {
        view.setEnabled(z);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != this.btnBack) {
                    setEnableButton(childAt, z);
                }
            }
        }
    }

    private void setValid(boolean z) {
        DocListPagesView docListPagesView;
        DocView docView = this.mDocView;
        if (docView != null) {
            docView.setValid(z);
        }
        if (usePagesView() && (docListPagesView = this.mDocListPageViews) != null) {
            docListPagesView.setValid(z);
        }
    }

    /* access modifiers changed from: private */
    public void setupForDocType(String str) {
        a(str);
        s();
    }

    /* access modifiers changed from: private */
    public void showAutoInterstitialAd(Boolean bool, Runnable runnable) {
        eyd3OXAZgV.HISPj7KHQ7();
        int i = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.HISPj7KHQ7;
        com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.OooO0oO(activity(), R.string.screen_edit_document, bool.booleanValue(), new Oooo000(runnable, 2));
    }

    /* access modifiers changed from: private */
    public void showGeneralInterstitialAdOnBackPress(boolean z, Runnable runnable) {
        if (!z) {
            runnable.run();
            return;
        }
        Activity activity = activity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            runnable.run();
        } else if (!eyd3OXAZgV.HISPj7KHQ7().getControl().getEditDocumentScreen().getInterstitialOnBackEnabled()) {
            runnable.run();
        } else {
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.OooOOo(activity, activity().getResources().getString(R.string.screen_edit_document), "gen", true, true, true, true, new com.moloco.sdk.acm.db.eyd3OXAZgV(runnable, 5));
        }
    }

    /* access modifiers changed from: private */
    public void showGotoPageDialog() {
        C7201OooO0oO oooO0oO = new C7201OooO0oO(getContext(), new C3575HISPj7KHQ7(this), getPageCount());
        Window window = oooO0oO.getWindow();
        oooO0oO.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        window.setLayout(-1, -2);
        oooO0oO.show();
    }

    /* access modifiers changed from: private */
    public void showProgressDialog() {
        activity().runOnUiThread(new C3576Wja3o2vx62(this, 4));
    }

    private void u() {
        if (this.progressDialog == null) {
            new Handler().postDelayed(new Runnable() {
                public void run() {
                    SODoc doc = NUIDocView.this.getDoc();
                    if (doc != null && NUIDocView.this.progressDialog == null && doc.p()) {
                        NUIDocView nUIDocView = NUIDocView.this;
                        nUIDocView.progressDialog = new ProgressDialog(nUIDocView.getContext(), R.style.sodk_editor_alert_dialog_style);
                        ProgressDialog Oooo0o0 = NUIDocView.this.progressDialog;
                        Oooo0o0.setMessage(NUIDocView.this.getResources().getString(R.string.sodk_editor_searching) + "...");
                        NUIDocView.this.progressDialog.setCancelable(false);
                        NUIDocView.this.progressDialog.setButton(-2, NUIDocView.this.getResources().getString(R.string.sodk_editor_cancel), new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialogInterface, int i) {
                                NUIDocView.this.getDoc().cancelSearch();
                            }
                        });
                        NUIDocView.this.progressDialog.show();
                    }
                }
            }, 1000);
        }
    }

    private void unselectTextBg() {
        EditBtn editBtn = this.btnTextBg;
        if (!(editBtn == null || this.btnTextColor == null)) {
            editBtn.setChoose(false);
            this.btnTextColor.setChoose(false);
        }
        com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV.OooO0o0(getContext(), this.llBgColorContainer, false, R.dimen.cm_dp_44);
        com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV.OooO0o0(getContext(), this.llTextColorContainer, false, R.dimen.cm_dp_44);
    }

    /* access modifiers changed from: private */
    public void v() {
        ProgressDialog progressDialog2 = this.progressDialog;
        if (progressDialog2 != null) {
            progressDialog2.dismiss();
            this.progressDialog = null;
        }
    }

    /* access modifiers changed from: private */
    public void visiblePagePreviewOnCreate() {
        this.isPageVisible = !this.isPageVisible;
        onSelectionChanged();
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.pages_container);
        if (relativeLayout != null && relativeLayout.getVisibility() != 0) {
            final int mostVisiblePage = this.mDocView.getMostVisiblePage();
            this.mDocView.onShowPages();
            relativeLayout.setVisibility(0);
            final ViewTreeObserver viewTreeObserver = this.mDocView.getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                public void onGlobalLayout() {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    NUIDocView.this.mDocListPageViews.setCurrentPage(mostVisiblePage);
                    NUIDocView.this.mDocListPageViews.scrollToPage(mostVisiblePage, false);
                    NUIDocView.this.mDocListPageViews.fitToColumns();
                    NUIDocView.this.mDocListPageViews.layoutNow();
                }
            });
        } else if (!(relativeLayout == null || relativeLayout.getVisibility() == 8)) {
            this.mDocView.onHidePages();
            relativeLayout.setVisibility(8);
        }
        layoutNow();
    }

    private void w() {
        DocView docView = getDocView();
        docView.smoothScrollBy(0, (docView.getHeight() * 9) / 10, 400);
    }

    private void x() {
        DocView docView = getDocView();
        docView.smoothScrollBy(0, ((-docView.getHeight()) * 9) / 10, 400);
    }

    private void y() {
        DocView docView = getDocView();
        docView.smoothScrollBy(0, docView.getHeight() / 20, 100);
    }

    private void z() {
        DocView docView = getDocView();
        docView.smoothScrollBy(0, (-docView.getHeight()) / 20, 100);
    }

    public Activity activity() {
        return (Activity) getContext();
    }

    public void addDeleteOnClose(String str) {
        this.ai.add(str);
    }

    public void afterFirstLayoutComplete() {
        Resources resources;
        Configuration configuration;
        this.mFinished = false;
        if (this.mConfigOptions.r()) {
            SOFileDatabase.init(activity());
        }
        createEditButtons();
        createEditButtons2();
        createInsertButtons();
        createRecyclerColor();
        this.btnBack = (ImageView) createToolbarButton(R.id.img_back);
        this.btnUndo = (ImageView) createToolbarButton(R.id.btnUndo);
        this.btnRedo = (ImageView) createToolbarButton(R.id.btnRedo);
        this.btnEditUndo = (ImageView) createToolbarButton(R.id.btnEditUndo);
        this.btnEditRedo = (ImageView) createToolbarButton(R.id.btnEditRedo);
        this.btnFullScreen = (AppCompatImageView) createToolbarButton(R.id.btn_full_screen);
        this.headerContainer = (ConstraintLayout) findViewById(R.id.header);
        this.bottomContainer = (ConstraintLayout) findViewById(R.id.bottom_container);
        this.shadowBottom = (AppCompatImageView) findViewById(R.id.shadow_bottom);
        this.btnCloseEdit = (AppCompatImageView) createToolbarButton(R.id.iv_exit_edit);
        this.bottomToolBar = (ConstraintLayout) findViewById(R.id.bottomToolBar);
        this.bottomToolBarEdit = (ConstraintLayout) findViewById(R.id.bottomEditToolBar);
        this.btnRotateTab = (BottomBtn) createToolbarButton(R.id.btnRotateTab);
        this.btnEditTab = (BottomBtn) createToolbarButton(R.id.btnEditTab);
        this.btnSearchTab = (BottomBtn) createToolbarButton(R.id.btnSearchTab);
        this.btnThumbnailTab = (BottomBtn) createToolbarButton(R.id.btnThumbnailTab);
        this.toolbarSearchContainer = (ConstraintLayout) findViewById(R.id.search_container);
        this.toolbarContainer = (ConstraintLayout) findViewById(R.id.toolbar_container);
        this.toolbarEditContainer = (ConstraintLayout) findViewById(R.id.cl_toolbar_edit);
        this.searchBackForwardContainer = (ConstraintLayout) findViewById(R.id.ll_search_back_forward);
        this.btnClearSearchText = (AppCompatImageView) createToolbarButton(R.id.iv_clear_search);
        this.tvCancelSearch = (AppCompatImageView) createToolbarButton(R.id.ivSearchBack);
        this.btnSearchNext = (AppCompatImageView) createToolbarButton(R.id.btn_search_forward);
        this.btnSearchPrevious = (AppCompatImageView) createToolbarButton(R.id.btn_search_back);
        this.btnSearch = (AppCompatImageView) createToolbarButton(R.id.btnSearch);
        this.clFloatingEdit = (ConstraintLayout) createToolbarButton(R.id.clFloatingEdit);
        this.ivRotation = (AppCompatImageView) findViewById(R.id.btn_rotation);
        this.ivRotate = (AppCompatImageView) createToolbarButton(R.id.ivRotate);
        this.btnMore = (AppCompatImageView) createToolbarButton(R.id.ivMore);
        this.btnDocMore = (AppCompatImageView) createToolbarButton(R.id.btnMore);
        this.btnPagePreview = (ImageView) createToolbarButton(R.id.btnPagePreview);
        this.btnSearch = (ImageView) createToolbarButton(R.id.btnSearch);
        this.btnSave = (AppCompatTextView) createToolbarButton(R.id.btnSave);
        this.btnEditSave = (AppCompatTextView) createToolbarButton(R.id.btnEditSave);
        this.btnSaveAsPdf = (ImageView) createToolbarButton(R.id.btnSaveAsPdf);
        this.flNative = (FrameLayout) findViewById(R.id.flNative);
        if (!this.mConfigOptions.c()) {
            ImageView imageView = this.btnUndo;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.btnRedo;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        }
        this.edtSearchTextInput = (SOEditText) findViewById(R.id.et_search_text);
        this.tvPageNumber = (TextView) findViewById(R.id.footer_page_text);
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null || (configuration = resources.getConfiguration()) == null || configuration.getLayoutDirection() != 1) {
            this.tvPageNumber.setBackground(oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(getContext(), 2131232010));
        } else {
            this.tvPageNumber.setBackground(oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(getContext(), R.drawable.page_number_bg_rtl));
        }
        this.tvPageNumber.setOnClickListener(new oOOO0O0O.o0O0000O.DxDJysLV5r(this, 1));
        this.edtSearchTextInput.setOnEditorActionListener(new C3575HISPj7KHQ7(this));
        this.edtSearchTextInput.setOnKeyListener(new View.OnKeyListener() {
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                return i == 67 && NUIDocView.this.edtSearchTextInput.getSelectionStart() == 0 && NUIDocView.this.edtSearchTextInput.getSelectionEnd() == 0;
            }
        });
        this.btnSearchNext.setEnabled(false);
        this.btnSearchPrevious.setEnabled(false);
        this.edtSearchTextInput.addTextChangedListener(new TextWatcher() {
            public void afterTextChanged(Editable editable) {
            }

            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                boolean z = false;
                if (charSequence.length() > 0) {
                    NUIDocView.this.btnClearSearchText.setVisibility(0);
                    if (NUIDocView.this.searchBackForwardContainer != null) {
                        NUIDocView.this.searchBackForwardContainer.setVisibility(0);
                    }
                } else if (charSequence.length() == 0) {
                    if (NUIDocView.this.searchBackForwardContainer != null) {
                        NUIDocView.this.searchBackForwardContainer.setVisibility(8);
                    }
                    NUIDocView.this.btnClearSearchText.setVisibility(8);
                }
                NUIDocView.this.setSearchStart();
                NUIDocView.this.btnSearchNext.setEnabled(charSequence.toString().length() > 0);
                if (charSequence.toString().length() > 0) {
                    z = true;
                }
                NUIDocView.this.btnSearchPrevious.setEnabled(z);
            }
        });
        this.edtSearchTextInput.setCustomSelectionActionModeCallback(Utilities.editFieldDlpHandler);
        onDeviceSizeChange();
        setConfigurableButtons();
        this.mAdapter = createAdapter();
        DocView createMainView = createMainView(activity());
        this.mDocView = createMainView;
        createMainView.setHost(this);
        this.mDocView.setAdapter(this.mAdapter);
        this.mDocView.setConfigOptions(this.mConfigOptions);
        if (usePagesView()) {
            DocListPagesView docListPagesView = new DocListPagesView(activity());
            this.mDocListPageViews = docListPagesView;
            docListPagesView.setHost(this);
            this.mDocListPageViews.setAdapter(this.mAdapter);
            this.mDocListPageViews.setMainView(this.mDocView);
            this.mDocListPageViews.setBorderColor(this.mDocView.getBorderColor());
        }
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.doc_inner_container);
        this.mDocView.setBackgroundColor(C3607eyd3OXAZgV.OooOo0(R.color.backgroundOtherViewColor, getContext()));
        relativeLayout.addView(this.mDocView, 0);
        this.mDocView.setup(relativeLayout);
        if (usePagesView()) {
            RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(R.id.pages_container);
            this.mDocListPageViews.setBorderColor(getContext().getColor(R.color.app_color));
            this.mDocListPageViews.setBackgroundColor(C3607eyd3OXAZgV.OooOo0(R.color.bg_pdf_preview, getContext()));
            relativeLayout2.addView(this.mDocListPageViews);
            this.mDocListPageViews.setup(relativeLayout2);
            this.mDocListPageViews.setCanManipulatePages(canCanManipulatePages());
        }
        if (this.mConfigOptions.r()) {
            this.mSoFileDatabase = SOFileDatabase.getDatabase();
        }
        final Activity activity = activity();
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                NUIDocView nUIDocView = NUIDocView.this;
                if (nUIDocView.mFinished) {
                    nUIDocView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                } else {
                    nUIDocView.f();
                }
            }
        });
        ViewTreeObserver viewTreeObserver = this.mDocView.getViewTreeObserver();
        if (!(this.mDocView == null || viewTreeObserver == null)) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                public void onGlobalLayout() {
                    SOFileState sOFileState;
                    NUIDocView nUIDocView;
                    ViewTreeObserver viewTreeObserver;
                    if (!(NUIDocView.this.mDocView == null || (viewTreeObserver = NUIDocView.this.mDocView.getViewTreeObserver()) == null || !viewTreeObserver.isAlive())) {
                        viewTreeObserver.removeOnGlobalLayoutListener(this);
                    }
                    NUIDocView nUIDocView2 = NUIDocView.this;
                    if (nUIDocView2.mIsSession) {
                        nUIDocView2.l = nUIDocView2.mSession.getUserPath();
                        NUIDocView nUIDocView3 = NUIDocView.this;
                        nUIDocView3.setupForDocType(nUIDocView3.l);
                        if (!NUIDocView.this.mConfigOptions.r()) {
                            Log.e(getClass().getSimpleName(), "onGlobalLayout: (NUIDocView.this.mConfigOptions.r())");
                        }
                        NUIDocView.this.showProgressDialog();
                        NUIDocView nUIDocView4 = NUIDocView.this;
                        nUIDocView4.mSOFileState = nUIDocView4.mSoFileDatabase.stateForPath(NUIDocView.this.l, NUIDocView.this.T);
                        NUIDocView.this.mSOFileState.setForeignData(NUIDocView.this.U);
                        NUIDocView nUIDocView5 = NUIDocView.this;
                        nUIDocView5.mSession.setFileState(nUIDocView5.mSOFileState);
                        NUIDocView.this.mSOFileState.openFile(NUIDocView.this.T);
                        NUIDocView.this.mSOFileState.setHasChanges(false);
                        NUIDocView.this.mDocView.setDoc(NUIDocView.this.mSession.getDoc());
                        if (NUIDocView.this.usePagesView()) {
                            NUIDocView.this.mDocListPageViews.setDoc(NUIDocView.this.mSession.getDoc());
                        }
                        NUIDocView nUIDocView6 = NUIDocView.this;
                        nUIDocView6.mAdapter.setDoc(nUIDocView6.mSession.getDoc());
                        NUIDocView.this.mSession.setSODocSessionLoadListener(new SODocSession.SODocSessionLoadListener() {
                            public void onCancel() {
                                NUIDocView.this.dismissProgressDialog();
                            }

                            public void onDocComplete() {
                                NUIDocView.this.dismissProgressDialog();
                                NUIDocView.this.onDocCompleted();
                                NUIDocView.this.setPageNumberText();
                            }

                            public void onError(int i, int i2) {
                                if (NUIDocView.this.mSession.isOpen()) {
                                    NUIDocView.this.setDisableClick();
                                    NUIDocView.this.dismissProgressDialog();
                                    if (!NUIDocView.this.mSession.isCancelled() || i != 6) {
                                        String openErrorDescription = Utilities.getOpenErrorDescription(NUIDocView.this.getContext(), i);
                                        AnonymousClass8 r4 = AnonymousClass8.this;
                                        Utilities.showMessage(activity, NUIDocView.this.getContext().getString(R.string.sodk_editor_error), openErrorDescription);
                                    }
                                }
                            }

                            public void onLayoutCompleted() {
                                NUIDocView.this.onLayoutChanged();
                            }

                            public void onPageLoad(int i) {
                                NUIDocView.this.dismissProgressDialog();
                                NUIDocView.this.onPageLoaded(i);
                            }

                            public void onSelectionChanged(int i, int i2) {
                                NUIDocView.this.onSelectionMonitor();
                            }
                        });
                        if (NUIDocView.this.usePagesView()) {
                            NUIDocView.this.mDocListPageViews.setScale(((float) NUIDocView.this.getResources().getInteger(R.integer.sodk_editor_pagelist_width_percentage)) / 100.0f);
                        }
                    } else {
                        if (nUIDocView2.mState != null) {
                            if (!nUIDocView2.mConfigOptions.r()) {
                                Log.e(getClass().getSimpleName(), "onGlobalLayout: (NUIDocView.this.mConfigOptions.r())");
                            }
                            NUIDocView nUIDocView7 = NUIDocView.this;
                            nUIDocView7.l = nUIDocView7.mState.getOpenedPath();
                            nUIDocView7.setupForDocType(nUIDocView7.l);
                            NUIDocView.this.showProgressDialog();
                            nUIDocView7.mSOFileState = nUIDocView7.mState;
                            NUIDocView.this.mSOFileState.openFile(NUIDocView.this.T);
                            nUIDocView7.mSession = new SODocSession(activity, nUIDocView7.ah);
                            NUIDocView nUIDocView8 = NUIDocView.this;
                            nUIDocView8.mSession.setFileState(nUIDocView8.mSOFileState);
                            NUIDocView.this.mSession.setSODocSessionLoadListener(new SODocSession.SODocSessionLoadListener() {
                                public void onCancel() {
                                    NUIDocView.this.dismissProgressDialog();
                                }

                                public void onDocComplete() {
                                    NUIDocView nUIDocView = NUIDocView.this;
                                    if (!nUIDocView.mFinished) {
                                        nUIDocView.dismissProgressDialog();
                                        NUIDocView.this.onDocCompleted();
                                    }
                                }

                                public void onError(int i, int i2) {
                                    NUIDocView nUIDocView = NUIDocView.this;
                                    if (!nUIDocView.mFinished) {
                                        nUIDocView.setDisableClick();
                                        NUIDocView.this.dismissProgressDialog();
                                        if (!NUIDocView.this.mSession.isCancelled() || i != 6) {
                                            String openErrorDescription = Utilities.getOpenErrorDescription(NUIDocView.this.getContext(), i);
                                            AnonymousClass8 r4 = AnonymousClass8.this;
                                            Utilities.showMessage(activity, NUIDocView.this.getContext().getString(R.string.sodk_editor_error), openErrorDescription);
                                        }
                                    }
                                }

                                public void onLayoutCompleted() {
                                    NUIDocView.this.onLayoutChanged();
                                }

                                public void onPageLoad(int i) {
                                    NUIDocView nUIDocView = NUIDocView.this;
                                    if (!nUIDocView.mFinished) {
                                        nUIDocView.dismissProgressDialog();
                                        NUIDocView.this.onPageLoaded(i);
                                    }
                                }

                                public void onSelectionChanged(int i, int i2) {
                                    NUIDocView.this.onSelectionMonitor();
                                }
                            });
                        } else {
                            Uri uri = nUIDocView2.mStartUri;
                            if (uri != null) {
                                String scheme = uri.getScheme();
                                if (scheme == null || !scheme.equalsIgnoreCase("content")) {
                                    NUIDocView.this.l = uri.getPath();
                                    if (NUIDocView.this.l == null) {
                                        Utilities.showMessage(activity, NUIDocView.this.getContext().getString(R.string.sodk_editor_invalid_file_name), NUIDocView.this.getContext().getString(R.string.sodk_editor_error_opening_from_other_app));
                                        Log.e("NUIDocView", " Uri has no path: " + uri);
                                        return;
                                    }
                                } else {
                                    String b2 = a.b(NUIDocView.this.getContext(), uri);
                                    if (b2.equals("---fileOpen")) {
                                        Utilities.showMessage(activity, NUIDocView.this.getContext().getString(R.string.sodk_editor_content_error), NUIDocView.this.getContext().getString(R.string.sodk_editor_error_opening_from_other_app));
                                        return;
                                    } else if (b2.startsWith("---")) {
                                        String string = NUIDocView.this.getResources().getString(R.string.sodk_editor_cant_create_temp_file);
                                        String string2 = NUIDocView.this.getContext().getString(R.string.sodk_editor_content_error);
                                        Utilities.showMessage(activity, string2, NUIDocView.this.getContext().getString(R.string.sodk_editor_error_opening_from_other_app) + ": \n\n" + string);
                                        return;
                                    } else {
                                        NUIDocView.this.l = b2;
                                        if (NUIDocView.this.T) {
                                            NUIDocView.this.addDeleteOnClose(b2);
                                        }
                                    }
                                }
                                NUIDocView nUIDocView9 = NUIDocView.this;
                                nUIDocView9.setupForDocType(nUIDocView9.l);
                                NUIDocView.this.showProgressDialog();
                                if (NUIDocView.this.mConfigOptions.r()) {
                                    nUIDocView = NUIDocView.this;
                                    sOFileState = nUIDocView.mSoFileDatabase.stateForPath(NUIDocView.this.l, NUIDocView.this.T);
                                } else {
                                    nUIDocView = NUIDocView.this;
                                    sOFileState = new SOFileStateDummy(nUIDocView.l);
                                }
                                nUIDocView.mSOFileState = sOFileState;
                                NUIDocView.this.mSOFileState.openFile(NUIDocView.this.T);
                                NUIDocView.this.mSOFileState.setHasChanges(false);
                                nUIDocView9.mSession = new SODocSession(activity, nUIDocView9.ah);
                                NUIDocView nUIDocView10 = NUIDocView.this;
                                nUIDocView10.mSession.setFileState(nUIDocView10.mSOFileState);
                                NUIDocView.this.mSession.setSODocSessionLoadListener(new SODocSession.SODocSessionLoadListener() {
                                    public void onCancel() {
                                        NUIDocView.this.setDisableClick();
                                        NUIDocView.this.dismissProgressDialog();
                                    }

                                    public void onDocComplete() {
                                        NUIDocView nUIDocView = NUIDocView.this;
                                        if (!nUIDocView.mFinished) {
                                            nUIDocView.dismissProgressDialog();
                                            NUIDocView.this.onDocCompleted();
                                            NUIDocView.this.visiblePagePreviewOnCreate();
                                        }
                                    }

                                    public void onError(int i, int i2) {
                                        NUIDocView nUIDocView = NUIDocView.this;
                                        if (!nUIDocView.mFinished) {
                                            nUIDocView.setDisableClick();
                                            NUIDocView.this.dismissProgressDialog();
                                            if (!NUIDocView.this.mSession.isCancelled() || i != 6) {
                                                String openErrorDescription = Utilities.getOpenErrorDescription(NUIDocView.this.getContext(), i);
                                                AnonymousClass8 r4 = AnonymousClass8.this;
                                                Utilities.showMessage(activity, NUIDocView.this.getContext().getString(R.string.sodk_editor_error), openErrorDescription);
                                            }
                                        }
                                    }

                                    public void onLayoutCompleted() {
                                        NUIDocView.this.onLayoutChanged();
                                    }

                                    public void onPageLoad(int i) {
                                        NUIDocView nUIDocView = NUIDocView.this;
                                        if (!nUIDocView.mFinished) {
                                            nUIDocView.dismissProgressDialog();
                                            NUIDocView.this.onPageLoaded(i);
                                        }
                                    }

                                    public void onSelectionChanged(int i, int i2) {
                                        NUIDocView.this.onSelectionMonitor();
                                    }
                                });
                            } else {
                                return;
                            }
                        }
                        NUIDocView nUIDocView11 = NUIDocView.this;
                        nUIDocView11.mSession.open(nUIDocView11.mSOFileState.getInternalPath());
                        if (NUIDocView.this.mDocView == null) {
                            NUIDocView.this.onBackPressed(false);
                            return;
                        }
                        NUIDocView.this.mDocView.setDoc(NUIDocView.this.mSession.getDoc());
                        if (NUIDocView.this.usePagesView()) {
                            NUIDocView.this.mDocListPageViews.setDoc(NUIDocView.this.mSession.getDoc());
                        }
                        NUIDocView nUIDocView12 = NUIDocView.this;
                        nUIDocView12.mAdapter.setDoc(nUIDocView12.mSession.getDoc());
                        if (NUIDocView.this.usePagesView()) {
                            NUIDocView.this.mDocListPageViews.setScale(0.2f);
                        }
                    }
                    NUIDocView.this.createInputView();
                }
            });
        }
        if (Utilities.isPhoneDevice(activity())) {
            scaleHeader();
        }
        handleEditDocumentButton(0);
        loadAds();
    }

    public boolean canCanManipulatePages() {
        return false;
    }

    public void changeOrientationOnClick() {
        if (getResources().getConfiguration().orientation == 1) {
            activity().setRequestedOrientation(0);
        } else {
            activity().setRequestedOrientation(-1);
        }
    }

    public void clickSheetButton(int i, boolean z) {
    }

    public void closeEditClick() {
        activity().runOnUiThread(new C3576Wja3o2vx62(this, 6));
    }

    public PageAdapter createAdapter() {
        return new PageAdapter(getContext(), this, 1);
    }

    public void createEditButtons() {
        this.btnFontUp = (EditBtn) createToolbarButton(R.id.btn_text_size_up);
        this.btnFontDown = (EditBtn) createToolbarButton(R.id.btn_text_size_down);
        this.btnTextColor = (EditBtn) createToolbarButton(R.id.btn_text_color);
        this.btnTextBg = (EditBtn) createToolbarButton(R.id.btn_text_bg);
        this.btnCut = (EditBtn) createToolbarButton(R.id.btn_cut);
        this.btnCopy = (EditBtn) createToolbarButton(R.id.btn_copy);
        this.btnPaste = (EditBtn) createToolbarButton(R.id.btn_paste);
        this.btnTextBold = (EditBtn) createToolbarButton(R.id.btn_text_bold);
        this.btnTextItalic = (EditBtn) createToolbarButton(R.id.btn_text_italic);
        this.btnTextUnder = (EditBtn) createToolbarButton(R.id.btn_text_under);
        this.btnTextStrikeTrough = (EditBtn) createToolbarButton(R.id.btn_striketrough);
    }

    public void createEditButtons2() {
        this.btnListBullets = (EditBtn) createToolbarButton(R.id.btn_list_bullets);
        this.btnListNumbers = (EditBtn) createToolbarButton(R.id.btn_list_numbers);
        this.btnAlignLeft = (EditBtn) createToolbarButton(R.id.btn_align_left);
        this.btnAlignCenter = (EditBtn) createToolbarButton(R.id.btn_align_center);
        this.btnAlignRight = (EditBtn) createToolbarButton(R.id.btn_align_right);
        this.btnAlignJustify = (EditBtn) createToolbarButton(R.id.btn_align_justify);
        this.btnIndentIncrease = (EditBtn) createToolbarButton(R.id.btn_indent_increase);
        this.btnIndentDecrease = (EditBtn) createToolbarButton(R.id.btn_indent_decrease);
    }

    public void createInputView() {
        InputView inputView2 = new InputView(getContext(), this.mSession.getDoc(), this);
        this.inputView = inputView2;
        ((RelativeLayout) findViewById(R.id.doc_inner_container)).addView(inputView2);
    }

    public void createInsertButtons() {
        this.btnInsertImage = (EditBtn) createToolbarButton(R.id.btn_insert_image);
        this.btnInsertPhoto = (EditBtn) createToolbarButton(R.id.btn_insert_photo);
    }

    public DocView createMainView(Activity activity) {
        return new DocView(activity);
    }

    public void createRecyclerColor() {
        this.llTextColorContainer = (LinearLayout) findViewById(R.id.text_color_recyclerView);
        this.llBgColorContainer = (LinearLayout) findViewById(R.id.bg_color_recyclerView);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recyclerBgColor);
        getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(0, false));
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(new C7106BsUTWEAMAI(C7033HISPj7KHQ7.HISPj7KHQ7(), 0, new C7129eyd3OXAZgV() {
            public void onColorChanged(String str) {
                if (str.equals(d9.h.T)) {
                    NUIDocView.this.mSession.getDoc().setSelectionBackgroundTransparent();
                } else {
                    NUIDocView.this.mSession.getDoc().setSelectionBackgroundColor(str);
                }
                com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV.OooO0o0(NUIDocView.this.getContext(), NUIDocView.this.llBgColorContainer, false, R.dimen.cm_dp_44);
                NUIDocView.this.btnTextBg.setChoose(false);
            }
        }));
        RecyclerView recyclerView2 = (RecyclerView) findViewById(R.id.recyclerColor);
        getContext();
        recyclerView2.setLayoutManager(new LinearLayoutManager(0, false));
        recyclerView2.setHasFixedSize(true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_1, "#000000", false));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_2, "#ffffff", true));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_3, "#888888", false));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_4, "#fe0000", false));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_5, "#00f402", false));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_6, "#1f20fb", false));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_7, "#ff00aa", false));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_8, "#00effe", false));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_9, "#ff5c02", false));
        arrayList.add(new C7240HISPj7KHQ7(R.drawable.bg_color_10, "#ffc44e", false));
        recyclerView2.setAdapter(new C7106BsUTWEAMAI(arrayList, 0, new C7129eyd3OXAZgV() {
            public void onColorChanged(String str) {
                NUIDocView.this.mSession.getDoc().setSelectionFontColor(str);
                com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV.OooO0o0(NUIDocView.this.getContext(), NUIDocView.this.llTextColorContainer, false, R.dimen.cm_dp_44);
                NUIDocView.this.btnTextColor.setChoose(false);
            }
        }));
    }

    public View createToolbarButton(int i) {
        View findViewById = findViewById(i);
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        return findViewById;
    }

    public void defocusInputView() {
        InputView inputView2 = this.inputView;
        if (inputView2 != null) {
            inputView2.clearFocus();
        }
    }

    public void doArrowKey(KeyEvent keyEvent) {
        boolean isShiftPressed = keyEvent.isShiftPressed();
        boolean isAltPressed = keyEvent.isAltPressed();
        switch (keyEvent.getKeyCode()) {
            case 19:
                if (!isShiftPressed && !isAltPressed) {
                    this.mSession.getDoc().processKeyCommand(2);
                }
                if (isShiftPressed && !isAltPressed) {
                    this.mSession.getDoc().processKeyCommand(12);
                }
                if (!isShiftPressed && isAltPressed) {
                    this.mSession.getDoc().processKeyCommand(6);
                }
                if (isShiftPressed && isAltPressed) {
                    this.mSession.getDoc().processKeyCommand(14);
                }
                onTyping();
                return;
            case 20:
                if (!isShiftPressed && !isAltPressed) {
                    this.mSession.getDoc().processKeyCommand(3);
                }
                if (isShiftPressed && !isAltPressed) {
                    this.mSession.getDoc().processKeyCommand(13);
                }
                if (!isShiftPressed && isAltPressed) {
                    this.mSession.getDoc().processKeyCommand(7);
                }
                if (isShiftPressed && isAltPressed) {
                    this.mSession.getDoc().processKeyCommand(15);
                }
                onTyping();
                return;
            case 21:
                if (!isShiftPressed && !isAltPressed) {
                    this.mSession.getDoc().processKeyCommand(0);
                }
                if (isShiftPressed && !isAltPressed) {
                    this.mSession.getDoc().processKeyCommand(8);
                }
                if (!isShiftPressed && isAltPressed) {
                    this.mSession.getDoc().processKeyCommand(4);
                }
                if (isShiftPressed && isAltPressed) {
                    this.mSession.getDoc().processKeyCommand(10);
                }
                onTyping();
                return;
            case 22:
                if (!isShiftPressed && !isAltPressed) {
                    this.mSession.getDoc().processKeyCommand(1);
                }
                if (isShiftPressed && !isAltPressed) {
                    this.mSession.getDoc().processKeyCommand(9);
                }
                if (!isShiftPressed && isAltPressed) {
                    this.mSession.getDoc().processKeyCommand(5);
                }
                if (isShiftPressed && isAltPressed) {
                    this.mSession.getDoc().processKeyCommand(11);
                }
                onTyping();
                return;
            default:
                return;
        }
    }

    public void doBold() {
        SODoc doc = this.mSession.getDoc();
        boolean z = !doc.getSelectionIsBold();
        this.btnTextBold.setSelected(z);
        doc.setSelectionIsBold(z);
    }

    public void doCopy() {
        this.mSession.getDoc().I();
    }

    public void doCut() {
        this.mSession.getDoc().H();
    }

    public void doInsertImage(String str) {
        if (!a.b(str)) {
            Utilities.showMessage((Activity) getContext(), getContext().getString(R.string.sodk_editor_insert_image_gone_title), getContext().getString(R.string.sodk_editor_insert_image_gone_body));
            return;
        }
        String preInsertImage = Utilities.preInsertImage(getContext(), str);
        getDoc().d(preInsertImage);
        if (!str.equalsIgnoreCase(preInsertImage)) {
            addDeleteOnClose(preInsertImage);
        }
    }

    public void doItalic() {
        SODoc doc = this.mSession.getDoc();
        boolean z = !doc.getSelectionIsItalic();
        this.btnTextItalic.setSelected(z);
        doc.setSelectionIsItalic(z);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0062, code lost:
        if (inputViewHasFocus() != false) goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0064, code lost:
        if (r0 != false) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0066, code lost:
        if (r1 != false) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0068, code lost:
        z();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x006c, code lost:
        x();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x006f, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0074, code lost:
        if (inputViewHasFocus() == false) goto L_0x00c9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0076, code lost:
        onTyping();
        doArrowKey(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x007c, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean doKeyDown(int r8, android.view.KeyEvent r9) {
        /*
            r7 = this;
            boolean r0 = r9.isAltPressed()
            boolean r1 = r9.isCtrlPressed()
            boolean r2 = r9.isShiftPressed()
            android.content.Context r3 = r7.getContext()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity r3 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity) r3
            int r4 = r9.getKeyCode()
            r5 = 4
            r6 = 1
            if (r4 == r5) goto L_0x0155
            r8 = 37
            r3 = 0
            if (r4 == r8) goto L_0x0127
            r8 = 47
            if (r4 == r8) goto L_0x011f
            r8 = 52
            if (r4 == r8) goto L_0x010d
            r8 = 54
            if (r4 == r8) goto L_0x00fb
            r8 = 62
            if (r4 == r8) goto L_0x00eb
            r8 = 30
            if (r4 == r8) goto L_0x00d9
            r8 = 31
            if (r4 == r8) goto L_0x00c9
            r8 = 49
            if (r4 == r8) goto L_0x00b6
            r8 = 50
            if (r4 == r8) goto L_0x00a3
            r8 = 66
            if (r4 == r8) goto L_0x008f
            r8 = 67
            if (r4 == r8) goto L_0x007d
            switch(r4) {
                case 19: goto L_0x004c;
                case 20: goto L_0x005e;
                case 21: goto L_0x0070;
                case 22: goto L_0x0070;
                default: goto L_0x004a;
            }
        L_0x004a:
            goto L_0x0139
        L_0x004c:
            boolean r8 = r7.inputViewHasFocus()
            if (r8 != 0) goto L_0x005e
            if (r0 != 0) goto L_0x005a
            if (r1 != 0) goto L_0x005a
            r7.y()
            goto L_0x005d
        L_0x005a:
            r7.w()
        L_0x005d:
            return r6
        L_0x005e:
            boolean r8 = r7.inputViewHasFocus()
            if (r8 != 0) goto L_0x0070
            if (r0 != 0) goto L_0x006c
            if (r1 != 0) goto L_0x006c
            r7.z()
            goto L_0x006f
        L_0x006c:
            r7.x()
        L_0x006f:
            return r6
        L_0x0070:
            boolean r8 = r7.inputViewHasFocus()
            if (r8 == 0) goto L_0x00c9
            r7.onTyping()
            r7.doArrowKey(r9)
            return r6
        L_0x007d:
            boolean r8 = r7.inputViewHasFocus()
            if (r8 == 0) goto L_0x008e
            r7.onTyping()
            com.artifex.solib.SODoc r8 = r7.getDoc()
            r8.N()
            return r6
        L_0x008e:
            return r3
        L_0x008f:
            boolean r8 = r7.inputViewHasFocus()
            if (r8 == 0) goto L_0x0139
            r7.W = r3
            int r8 = r9.getFlags()
            r8 = r8 & 2
            if (r8 == 0) goto L_0x0139
            r7.onTyping()
            return r6
        L_0x00a3:
            boolean r8 = r7.inputViewHasFocus()
            if (r8 == 0) goto L_0x0139
            if (r1 != 0) goto L_0x00af
            if (r0 != 0) goto L_0x00af
            goto L_0x0139
        L_0x00af:
            r7.onTyping()
            r7.doPaste()
            return r6
        L_0x00b6:
            boolean r8 = r7.inputViewHasFocus()
            if (r8 == 0) goto L_0x0139
            if (r1 != 0) goto L_0x00c2
            if (r0 != 0) goto L_0x00c2
            goto L_0x0139
        L_0x00c2:
            r7.onTyping()
            r7.doUnderline()
            return r6
        L_0x00c9:
            boolean r8 = r7.inputViewHasFocus()
            if (r8 == 0) goto L_0x0139
            if (r1 != 0) goto L_0x00d5
            if (r0 != 0) goto L_0x00d5
            goto L_0x0139
        L_0x00d5:
            r7.doCopy()
            return r6
        L_0x00d9:
            boolean r8 = r7.inputViewHasFocus()
            if (r8 == 0) goto L_0x0139
            if (r1 != 0) goto L_0x00e4
            if (r0 != 0) goto L_0x00e4
            goto L_0x0139
        L_0x00e4:
            r7.onTyping()
            r7.doBold()
            return r6
        L_0x00eb:
            boolean r8 = r7.inputViewHasFocus()
            if (r8 != 0) goto L_0x0139
            if (r2 == 0) goto L_0x00f7
            r7.w()
            goto L_0x00fa
        L_0x00f7:
            r7.x()
        L_0x00fa:
            return r6
        L_0x00fb:
            if (r1 != 0) goto L_0x0100
            if (r0 != 0) goto L_0x0100
            goto L_0x0139
        L_0x0100:
            r7.onTyping()
            if (r2 == 0) goto L_0x0109
            r7.doRedo()
            goto L_0x010c
        L_0x0109:
            r7.doUndo()
        L_0x010c:
            return r6
        L_0x010d:
            boolean r8 = r7.inputViewHasFocus()
            if (r8 == 0) goto L_0x0139
            if (r1 != 0) goto L_0x0118
            if (r0 != 0) goto L_0x0118
            goto L_0x0139
        L_0x0118:
            r7.onTyping()
            r7.doCut()
            return r6
        L_0x011f:
            if (r1 != 0) goto L_0x0123
            if (r0 == 0) goto L_0x0139
        L_0x0123:
            r7.doSave()
            return r6
        L_0x0127:
            boolean r8 = r7.inputViewHasFocus()
            if (r8 == 0) goto L_0x0139
            if (r1 != 0) goto L_0x0132
            if (r0 != 0) goto L_0x0132
            goto L_0x0139
        L_0x0132:
            r7.onTyping()
            r7.doItalic()
            return r6
        L_0x0139:
            boolean r8 = r7.inputViewHasFocus()
            if (r8 == 0) goto L_0x0154
            int r8 = r9.getUnicodeChar()
            char r8 = (char) r8
            if (r8 == 0) goto L_0x0154
            r7.onTyping()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            com.artifex.solib.SODoc r9 = r7.getDoc()
            r9.setSelectionText(r8, r3, r6)
        L_0x0154:
            return r6
        L_0x0155:
            boolean r8 = r3.onKeyDown(r8, r9)
            if (r8 == 0) goto L_0x015f
            r3.finish()
            goto L_0x0162
        L_0x015f:
            r7.onBackPressed()
        L_0x0162:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.NUIDocView.doKeyDown(int, android.view.KeyEvent):boolean");
    }

    public void doPaste() {
        this.mSession.getDoc().a(getContext(), getTargetPageNumber());
    }

    public void doRedo() {
        int currentEdit;
        SODocSession sODocSession = this.mSession;
        if (sODocSession != null && (currentEdit = sODocSession.getDoc().getCurrentEdit()) < this.mSession.getDoc().getNumEdits()) {
            resetInputView();
            getDoc().clearSelection();
            this.mSession.getDoc().setCurrentEdit(currentEdit + 1);
        }
    }

    public void doSave() {
        if (getContext() != null) {
            C8259OooOO0O.OooOOOo(getContext());
        }
        if (this.T) {
            a(true);
        } else {
            preSaveQuestion(new C3576Wja3o2vx62(this, 5), new com.facebook.appevents.Wja3o2vx62(8));
        }
    }

    public void doStrikethrough() {
        SODoc doc = this.mSession.getDoc();
        boolean z = !doc.getSelectionIsLinethrough();
        this.btnTextStrikeTrough.setSelected(z);
        doc.setSelectionIsLinethrough(z);
    }

    public void doUnderline() {
        SODoc doc = this.mSession.getDoc();
        boolean z = !doc.getSelectionIsUnderlined();
        this.btnTextUnder.setSelected(z);
        doc.setSelectionIsUnderlined(z);
    }

    public void doUndo() {
        int currentEdit = this.mSession.getDoc().getCurrentEdit();
        if (currentEdit > 0) {
            resetInputView();
            getDoc().clearSelection();
            this.mSession.getDoc().setCurrentEdit(currentEdit - 1);
        }
    }

    public boolean documentHasBeenModified() {
        SODocSession sODocSession = this.mSession;
        return (sODocSession == null || sODocSession.getDoc() == null || this.mSOFileState == null || (!this.mSession.getDoc().getHasBeenModified() && !this.mSOFileState.hasChanges())) ? false : true;
    }

    public abstract DocumentType documentType();

    public void endDocSession(boolean z) {
        DocListPagesView docListPagesView;
        DocView docView = this.mDocView;
        if (docView != null) {
            docView.finish();
        }
        if (usePagesView() && (docListPagesView = this.mDocListPageViews) != null) {
            docListPagesView.finish();
        }
        SODocSession sODocSession = this.mSession;
        if (sODocSession != null) {
            sODocSession.endSession(z);
        }
        dismissProgressDialog();
    }

    public void focusInputView() {
        if (!ConfigOptions.a().c()) {
            defocusInputView();
            return;
        }
        InputView inputView2 = this.inputView;
        if (inputView2 != null) {
            inputView2.setFocus();
        }
    }

    public void forceReload() {
        this.au = true;
    }

    public int getBorderColor() {
        return C3607eyd3OXAZgV.OooOo0(R.color.sodk_editor_selected_page_border_color, getContext());
    }

    public SODoc getDoc() {
        SODocSession sODocSession = this.mSession;
        if (sODocSession == null) {
            return null;
        }
        return sODocSession.getDoc();
    }

    public DocListPagesView getDocListPagesView() {
        return this.mDocListPageViews;
    }

    public DocView getDocView() {
        return this.mDocView;
    }

    public InputView getInputView() {
        return this.inputView;
    }

    public boolean getIsComposing() {
        return this.W;
    }

    public int getKeyboardHeight() {
        return this.mKeyboardHeight;
    }

    public int getLayoutId() {
        return 0;
    }

    public int getPageCount() {
        return this.mPageCount;
    }

    public String getPageNumberText() {
        return (this.pageNumber + 1) + " / " + getPageCount();
    }

    public SODocSession getSession() {
        return this.mSession;
    }

    public int getStartPage() {
        return this.RS;
    }

    public int getTargetPageNumber() {
        DocPageView findPageContainingSelection = getDocView().findPageContainingSelection();
        if (findPageContainingSelection != null) {
            return findPageContainingSelection.getPageNumber();
        }
        Rect rect = new Rect();
        getDocView().getGlobalVisibleRect(rect);
        DocPageView findPageViewContainingPoint = getDocView().findPageViewContainingPoint((rect.left + rect.right) / 2, (rect.top + rect.bottom) / 2, true);
        if (findPageViewContainingPoint != null) {
            return findPageViewContainingPoint.getPageNumber();
        }
        return 0;
    }

    public void goBack(boolean z) {
        if (this.toolbarEditContainer.getVisibility() == 0) {
            closeEditClick();
        } else if (this.toolbarSearchContainer.getVisibility() == 0) {
            cancelSearchClick();
        } else if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.cWbN6pumKk(activity())) {
            clickRotation();
        } else {
            ConstraintLayout constraintLayout = this.headerContainer;
            if (constraintLayout == null || constraintLayout.getVisibility() != 8) {
                prepareToGoBack();
                if (documentHasBeenModified()) {
                    activity().runOnUiThread(new C2023OooOO0O(2, this, z));
                } else {
                    showGeneralInterstitialAdOnBackPress(z, new C3576Wja3o2vx62(this, 3));
                }
            } else {
                onFullScreenShow();
            }
        }
    }

    /* renamed from: goToPage */
    public void lambda$showGotoPageDialog$8(int i) {
        goToPage(i, false);
    }

    public void handleStartPage() {
        int startPage = getStartPage();
        if (getStartPage() > 0 && getPageCount() >= getStartPage()) {
            setStartPage(0);
            this.mDocView.setStartPage(startPage);
            this.pageNumber = startPage - 1;
            setPageNumberText();
            this.mDocView.requestLayout();
        }
    }

    public boolean hasRedo() {
        return true;
    }

    public boolean hasSearch() {
        return true;
    }

    public boolean hasUndo() {
        return true;
    }

    public void hidePages() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.pages_container);
        if (relativeLayout != null && relativeLayout.getVisibility() != 8) {
            this.mDocView.onHidePages();
            relativeLayout.setVisibility(8);
        }
    }

    public boolean inputViewHasFocus() {
        InputView inputView2 = this.inputView;
        return inputView2 != null && inputView2.hasFocus();
    }

    public boolean isActivityActive() {
        return this.aa;
    }

    public boolean isFullScreen() {
        return this.mConfigOptions.A() && this.aw;
    }

    public boolean isKeyboardVisible() {
        return this.keyboardShown;
    }

    public boolean isLandscapePhone() {
        return this.an == 2 && Utilities.isPhoneDevice(getContext());
    }

    public boolean isPageListVisible() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.pages_container);
        return relativeLayout != null && relativeLayout.getVisibility() == 0;
    }

    public boolean isRedactionMode() {
        return false;
    }

    public boolean isSearchVisible() {
        View findViewById = findViewById(R.id.et_search_text);
        return findViewById != null && findViewById.getVisibility() == 0 && findViewById.isShown();
    }

    public void layoutAfterPageLoad() {
        layoutNow();
    }

    public void layoutNow() {
        DocView docView = this.mDocView;
        if (docView != null) {
            docView.layoutNow();
        }
        if (this.mDocListPageViews != null && usePagesView() && isPageListVisible()) {
            this.mDocListPageViews.layoutNow();
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        SODataLeakHandlers sODataLeakHandlers = this.n;
        if (sODataLeakHandlers != null) {
            sODataLeakHandlers.onActivityResult(i, i2, intent);
        } else {
            Log.e(getClass().getSimpleName(), "onActivityResult: (var4 == null)");
        }
    }

    public void onAddCameraClicked() {
        ArrayList arrayList = new ArrayList();
        String str = new String[]{"android.permission.CAMERA"}[0];
        if (oOOO0O0O.o000OOo0.Wja3o2vx62.checkSelfPermission(activity(), str) != 0) {
            arrayList.add(str);
        }
        if (!arrayList.isEmpty()) {
            oOOO0O0O.o000OOO.eyd3OXAZgV.HISPj7KHQ7(activity(), (String[]) arrayList.toArray(new String[0]), 69905);
        } else {
            onInsertPhotoButton();
        }
    }

    public void onAlignCenterButton() {
        this.mSession.getDoc().E();
    }

    public void onAlignJustifyButton() {
        this.mSession.getDoc().G();
    }

    public void onAlignLeftButton() {
        this.mSession.getDoc().D();
    }

    public void onAlignRightButton() {
        this.mSession.getDoc().F();
    }

    public void onBackPressed() {
        onBackPressed(true);
    }

    /* JADX WARNING: type inference failed for: r0v49, types: [androidx.room.BsUTWEAMAI] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onClick(android.view.View r13) {
        /*
            r12 = this;
            r0 = 2
            r1 = 1
            r2 = 0
            if (r13 == 0) goto L_0x028b
            androidx.appcompat.widget.AppCompatImageView r3 = r12.btnClearSearchText
            if (r13 != r3) goto L_0x0019
            com.artifex.sonui.editor.SOEditText r3 = r12.edtSearchTextInput
            java.lang.String r4 = ""
            r3.setText(r4)
            r12.onSelectionChanged()
            r12.hidePages()
            r12.layoutNow()
        L_0x0019:
            androidx.appcompat.widget.AppCompatImageView r3 = r12.btnFullScreen
            if (r13 != r3) goto L_0x002c
            androidx.constraintlayout.widget.ConstraintLayout r3 = r12.headerContainer
            int r3 = r3.getVisibility()
            if (r3 != 0) goto L_0x0029
            r12.onFullScreenHide()
            goto L_0x002c
        L_0x0029:
            r12.onFullScreenShow()
        L_0x002c:
            android.widget.ImageView r3 = r12.btnPagePreview
            if (r13 != r3) goto L_0x0033
            r12.visiblePagePreviewOnCreate()
        L_0x0033:
            androidx.constraintlayout.widget.ConstraintLayout r3 = r12.clFloatingEdit
            if (r13 != r3) goto L_0x0070
            android.content.Context r3 = r12.getContext()
            if (r3 == 0) goto L_0x0061
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r12.fileExtension
            r3.append(r4)
            android.content.Context r4 = r12.getContext()
            r5 = 2131952272(0x7f130290, float:1.9540982E38)
            java.lang.String r4 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r5, r4)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o(r4, r3)
        L_0x0061:
            r12.prepareToGoBack()
            android.app.Activity r3 = r12.activity()
            oOOO0O0O.o0O0000O.Wja3o2vx62 r4 = new oOOO0O0O.o0O0000O.Wja3o2vx62
            r4.<init>(r12, r2)
            r3.runOnUiThread(r4)
        L_0x0070:
            android.widget.ImageView r3 = r12.btnSearch
            if (r13 != r3) goto L_0x00aa
            android.content.Context r3 = r12.getContext()
            if (r3 == 0) goto L_0x009e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r12.fileExtension
            r3.append(r4)
            android.content.Context r4 = r12.getContext()
            r5 = 2131952344(0x7f1302d8, float:1.9541128E38)
            java.lang.String r4 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r5, r4)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o(r4, r3)
        L_0x009e:
            android.app.Activity r3 = r12.activity()
            oOOO0O0O.o0O0000O.Wja3o2vx62 r4 = new oOOO0O0O.o0O0000O.Wja3o2vx62
            r4.<init>(r12, r1)
            r3.runOnUiThread(r4)
        L_0x00aa:
            android.widget.ImageView r3 = r12.ivRotate
            if (r13 != r3) goto L_0x00b1
            r12.clickRotation()
        L_0x00b1:
            android.widget.ImageView r3 = r12.btnMore
            if (r13 == r3) goto L_0x00b9
            android.widget.ImageView r3 = r12.btnDocMore
            if (r13 != r3) goto L_0x012c
        L_0x00b9:
            android.net.Uri r3 = r12.mStartUri
            if (r3 != 0) goto L_0x00be
            return
        L_0x00be:
            oOOO0O0O.oO000O0O.DxDJysLV5r r3 = r12.dialogDocMore
            if (r3 != 0) goto L_0x0129
            android.content.Context r3 = r12.getContext()
            com.artifex.sonui.editor.Utilities.hideKeyboard(r3)
            android.content.Context r3 = r12.getContext()
            java.lang.String r4 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r4)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.RoomAppSingleton r4 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.RoomAppSingleton.mInstance
            if (r4 == 0) goto L_0x00d9
            goto L_0x00ff
        L_0x00d9:
            java.lang.Class<com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.RoomAppSingleton> r4 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.RoomAppSingleton.class
            java.lang.String r5 = "pdf_database"
            oOOO0O0O.o00OoOO0.OooOo00 r3 = oOOO0O0O.o00OoOO0.C2495eyd3OXAZgV.HISPj7KHQ7(r3, r4, r5)
            oOOO0O0O.ooo0Oo0.Wja3o2vx62 r4 = new oOOO0O0O.ooo0Oo0.Wja3o2vx62
            r4.<init>(r1, r0, r2)
            oOOO0O0O.ooo0Oo0.Wja3o2vx62 r5 = new oOOO0O0O.ooo0Oo0.Wja3o2vx62
            r6 = 3
            r5.<init>(r0, r6, r1)
            oOOO0O0O.o00OoOo0.Wja3o2vx62[] r0 = new oOOO0O0O.o00OoOo0.C2530Wja3o2vx62[r0]
            r0[r2] = r4
            r0[r1] = r5
            r3.Wja3o2vx62(r0)
            androidx.room.BsUTWEAMAI r0 = r3.DxDJysLV5r()
            r4 = r0
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.RoomAppSingleton r4 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.RoomAppSingleton) r4
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.RoomAppSingleton.mInstance = r4
        L_0x00ff:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.daos.DocumentsDao r9 = r4.OooOoO0()
            java.io.File r10 = new java.io.File
            android.net.Uri r0 = r12.mStartUri
            java.lang.String r0 = r0.getEncodedPath()
            java.lang.String r0 = android.net.Uri.decode(r0)
            r10.<init>(r0)
            oOOO0O0O.oO000O0O.DxDJysLV5r r0 = new oOOO0O0O.oO000O0O.DxDJysLV5r
            android.content.Context r6 = r12.getContext()
            long r7 = r12.documentId
            com.artifex.sonui.editor.NUIDocView$12 r11 = new com.artifex.sonui.editor.NUIDocView$12
            r11.<init>()
            r5 = r0
            r5.<init>(r6, r7, r9, r10, r11)
            r12.dialogDocMore = r0
            r0.show()
            goto L_0x012c
        L_0x0129:
            r3.show()
        L_0x012c:
            androidx.appcompat.widget.AppCompatImageView r0 = r12.tvCancelSearch
            if (r13 != r0) goto L_0x0133
            r12.cancelSearchClick()
        L_0x0133:
            androidx.appcompat.widget.AppCompatImageView r0 = r12.btnCloseEdit
            if (r13 != r0) goto L_0x013a
            r12.closeEditClick()
        L_0x013a:
            androidx.appcompat.widget.AppCompatTextView r0 = r12.btnSave
            if (r13 != r0) goto L_0x0141
            r12.onSaveButton()
        L_0x0141:
            androidx.appcompat.widget.AppCompatTextView r0 = r12.btnEditSave
            if (r13 != r0) goto L_0x0148
            r12.onSaveButton()
        L_0x0148:
            android.widget.ImageView r0 = r12.btnSaveAsPdf
            if (r13 != r0) goto L_0x014f
            r12.onSavePDFButtonWithRewardAd()
        L_0x014f:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnFontUp
            if (r13 != r0) goto L_0x0159
            r12.unselectTextBg()
            r12.onFontUpButton()
        L_0x0159:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnFontDown
            if (r13 != r0) goto L_0x0163
            r12.unselectTextBg()
            r12.onFontDownButton()
        L_0x0163:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnTextColor
            if (r13 != r0) goto L_0x016f
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnTextBg
            r0.setChoose(r2)
            r12.manageVisiblityTextColorView()
        L_0x016f:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnTextBg
            if (r13 != r0) goto L_0x01aa
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnTextColor
            r0.setChoose(r2)
            android.widget.LinearLayout r0 = r12.llBgColorContainer
            int r0 = r0.getVisibility()
            r3 = 2131166063(0x7f07036f, float:1.794636E38)
            if (r0 != 0) goto L_0x0197
            android.content.Context r0 = r12.getContext()
            android.widget.LinearLayout r4 = r12.llBgColorContainer
            com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV.OooO0o0(r0, r4, r2, r3)
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnTextBg
            r0.setChoose(r2)
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnTextColor
            r0.setEnable(r1)
            goto L_0x01aa
        L_0x0197:
            android.content.Context r0 = r12.getContext()
            android.widget.LinearLayout r4 = r12.llBgColorContainer
            com.pdf.read.view.pdfreader.pdfviewer.editor.utils.eyd3OXAZgV.OooO0o0(r0, r4, r1, r3)
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnTextBg
            r0.setChoose(r1)
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnTextColor
            r0.setEnable(r2)
        L_0x01aa:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnCut
            if (r13 != r0) goto L_0x01b4
            r12.unselectTextBg()
            r12.onCutButton()
        L_0x01b4:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnCopy
            if (r13 != r0) goto L_0x01be
            r12.unselectTextBg()
            r12.onCopyButton()
        L_0x01be:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnPaste
            if (r13 != r0) goto L_0x01c8
            r12.unselectTextBg()
            r12.onPasteButton()
        L_0x01c8:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnTextBold
            if (r13 != r0) goto L_0x01d2
            r12.unselectTextBg()
            r12.doBold()
        L_0x01d2:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnTextItalic
            if (r13 != r0) goto L_0x01dc
            r12.unselectTextBg()
            r12.doItalic()
        L_0x01dc:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnTextUnder
            if (r13 != r0) goto L_0x01e6
            r12.unselectTextBg()
            r12.doUnderline()
        L_0x01e6:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnTextStrikeTrough
            if (r13 != r0) goto L_0x01f0
            r12.unselectTextBg()
            r12.doStrikethrough()
        L_0x01f0:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnListBullets
            if (r13 != r0) goto L_0x01fa
            r12.unselectTextBg()
            r12.onListBulletsButton()
        L_0x01fa:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnListNumbers
            if (r13 != r0) goto L_0x0204
            r12.unselectTextBg()
            r12.onListNumbersButton()
        L_0x0204:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnAlignLeft
            if (r13 != r0) goto L_0x020e
            r12.unselectTextBg()
            r12.onAlignLeftButton()
        L_0x020e:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnAlignCenter
            if (r13 != r0) goto L_0x0218
            r12.unselectTextBg()
            r12.onAlignCenterButton()
        L_0x0218:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnAlignRight
            if (r13 != r0) goto L_0x0222
            r12.unselectTextBg()
            r12.onAlignRightButton()
        L_0x0222:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnAlignJustify
            if (r13 != r0) goto L_0x022c
            r12.unselectTextBg()
            r12.onAlignJustifyButton()
        L_0x022c:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnIndentIncrease
            if (r13 != r0) goto L_0x0236
            r12.unselectTextBg()
            r12.onIndentIncreaseButton()
        L_0x0236:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnIndentDecrease
            if (r13 != r0) goto L_0x0240
            r12.unselectTextBg()
            r12.onIndentDecreaseButton()
        L_0x0240:
            android.widget.ImageView r0 = r12.btnUndo
            if (r13 == r0) goto L_0x0248
            android.widget.ImageView r0 = r12.btnEditUndo
            if (r13 != r0) goto L_0x024e
        L_0x0248:
            r12.unselectTextBg()
            r12.onUndoButton(r13)
        L_0x024e:
            android.widget.ImageView r0 = r12.btnRedo
            if (r13 == r0) goto L_0x0256
            android.widget.ImageView r0 = r12.btnEditRedo
            if (r13 != r0) goto L_0x025c
        L_0x0256:
            r12.unselectTextBg()
            r12.onRedoButton(r13)
        L_0x025c:
            androidx.appcompat.widget.AppCompatImageView r0 = r12.btnSearchNext
            if (r13 != r0) goto L_0x0266
            r12.unselectTextBg()
            r12.onSearchNext()
        L_0x0266:
            androidx.appcompat.widget.AppCompatImageView r0 = r12.btnSearchPrevious
            if (r13 != r0) goto L_0x0270
            r12.unselectTextBg()
            r12.onSearchPrevious()
        L_0x0270:
            android.widget.ImageView r0 = r12.btnBack
            if (r13 != r0) goto L_0x0277
            r12.goBack(r1)
        L_0x0277:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnInsertImage
            if (r13 != r0) goto L_0x0281
            r12.unselectTextBg()
            r12.onInsertImageButton()
        L_0x0281:
            com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.EditBtn r0 = r12.btnInsertPhoto
            if (r13 != r0) goto L_0x028b
            r12.unselectTextBg()
            r12.onAddCameraClicked()
        L_0x028b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.NUIDocView.onClick(android.view.View):void");
    }

    public void onConfigurationChange(Configuration configuration) {
        DocListPagesView docListPagesView;
        if (!(configuration == null || configuration.keyboard == this.V)) {
            resetInputView();
            this.V = configuration.keyboard;
        }
        DocView docView = this.mDocView;
        if (docView != null) {
            docView.onConfigurationChange();
        }
        if (usePagesView() && (docListPagesView = this.mDocListPageViews) != null) {
            docListPagesView.onConfigurationChange();
        }
    }

    public void onCopyButton() {
        doCopy();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x004d, code lost:
        if (r0.equals("xls") == false) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0050, code lost:
        r4 = "excel";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0063, code lost:
        if (r0.equals("ppt") == false) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0066, code lost:
        r4 = "ppt";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0079, code lost:
        if (r0.equals("doc") == false) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x007c, code lost:
        r4 = "word";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0032, code lost:
        if (r0.equals("xlsx") == false) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x003b, code lost:
        if (r0.equals("pptx") == false) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0044, code lost:
        if (r0.equals("docx") == false) goto L_0x007e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreatedView(android.view.ViewGroup r4) {
        /*
            r3 = this;
            android.net.Uri r4 = r3.mStartUri
            if (r4 == 0) goto L_0x0080
            java.io.File r4 = new java.io.File
            android.net.Uri r0 = r3.mStartUri
            java.lang.String r0 = r0.getEncodedPath()
            java.lang.String r0 = android.net.Uri.decode(r0)
            r4.<init>(r0)
            java.lang.String r4 = oOOO0O0O.oO0oO.OyIbF7L6XB.Oooo0(r4)
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r0 = r4.toLowerCase(r0)
            java.lang.String r1 = "toLowerCase(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            int r1 = r0.hashCode()
            java.lang.String r2 = "ppt"
            switch(r1) {
                case 99640: goto L_0x0073;
                case 110834: goto L_0x0068;
                case 111220: goto L_0x005f;
                case 115312: goto L_0x0053;
                case 118783: goto L_0x0047;
                case 3088960: goto L_0x003e;
                case 3447940: goto L_0x0035;
                case 3682393: goto L_0x002c;
                default: goto L_0x002b;
            }
        L_0x002b:
            goto L_0x007e
        L_0x002c:
            java.lang.String r1 = "xlsx"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0050
            goto L_0x007e
        L_0x0035:
            java.lang.String r1 = "pptx"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0066
            goto L_0x007e
        L_0x003e:
            java.lang.String r1 = "docx"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x007c
            goto L_0x007e
        L_0x0047:
            java.lang.String r1 = "xls"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0050
            goto L_0x007e
        L_0x0050:
            java.lang.String r4 = "excel"
            goto L_0x007e
        L_0x0053:
            java.lang.String r1 = "txt"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x005c
            goto L_0x007e
        L_0x005c:
            java.lang.String r4 = "text"
            goto L_0x007e
        L_0x005f:
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x0066
            goto L_0x007e
        L_0x0066:
            r4 = r2
            goto L_0x007e
        L_0x0068:
            java.lang.String r1 = "pdf"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0071
            goto L_0x007e
        L_0x0071:
            r4 = r1
            goto L_0x007e
        L_0x0073:
            java.lang.String r1 = "doc"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x007c
            goto L_0x007e
        L_0x007c:
            java.lang.String r4 = "word"
        L_0x007e:
            r3.fileExtension = r4
        L_0x0080:
            r3.preloadAds()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.NUIDocView.onCreatedView(android.view.ViewGroup):void");
    }

    public void onCustomSaveButton() {
        if (this.n != null) {
            preSaveQuestion(new Runnable() {
                public void run() {
                    String userPath = NUIDocView.this.mSOFileState.getUserPath();
                    if (userPath == null) {
                        userPath = NUIDocView.this.mSOFileState.getOpenedPath();
                    }
                    File file = new File(userPath);
                    NUIDocView.this.preSave();
                    try {
                        NUIDocView.this.n.customSaveHandler(file.getName(), NUIDocView.this.mSession.getDoc(), NUIDocView.this.k, new SOCustomSaveComplete() {
                            public void onComplete(int i, String str, boolean z) {
                                NUIDocView.this.mSOFileState.setHasChanges(false);
                                if (i == 0) {
                                    NUIDocView.this.mSOFileState.setHasChanges(false);
                                }
                                if (z) {
                                    NUIDocView.this.prefinish();
                                }
                            }
                        });
                    } catch (IOException | UnsupportedOperationException e) {
                        e.printStackTrace();
                    }
                }
            }, new Runnable() {
                public void run() {
                }
            });
        }
    }

    public void onCutButton() {
        doCut();
    }

    public void onDestroy() {
        q();
        for (int i = 0; i < this.ai.size(); i++) {
            a.e(this.ai.get(i));
        }
        this.ai.clear();
        SODataLeakHandlers sODataLeakHandlers = this.n;
        if (sODataLeakHandlers != null) {
            sODataLeakHandlers.finaliseDataLeakHandlers();
        }
    }

    public void onDeviceSizeChange() {
        int i;
        Resources resources;
        if (Utilities.isPhoneDevice(activity())) {
            scaleHeader();
            resources = getContext().getResources();
            i = R.dimen.sodk_editor_after_back_button_phone;
        } else {
            resources = getContext().getResources();
            i = R.dimen.sodk_editor_after_back_button;
        }
        resources.getDimension(i);
    }

    public void onDocCompleted() {
        if (!this.mFinished) {
            int r = this.mSession.getDoc().r();
            this.mPageCount = r;
            this.mAdapter.setCount(r);
            layoutNow();
            if (k.e(activity())) {
                this.mSession.getDoc().setAuthor(Utilities.getStringPreference(Utilities.getPreferencesObject(activity(), Utilities.generalStore), "DocAuthKey", Utilities.getApplicationName(activity())));
            }
        }
    }

    public void onFontDownButton() {
        double selectionFontSize = this.mSession.getDoc().getSelectionFontSize();
        if (((int) selectionFontSize) > 6) {
            this.mSession.getDoc().setSelectionFontSize(selectionFontSize - 1.0d);
        }
    }

    public void onFontUpButton() {
        double selectionFontSize = this.mSession.getDoc().getSelectionFontSize();
        if (((int) selectionFontSize) < 72) {
            this.mSession.getDoc().setSelectionFontSize(selectionFontSize + 1.0d);
        }
    }

    public void onFullScreenHide() {
        if (findViewById(R.id.header) != null) {
            findViewById(R.id.header).setVisibility(8);
        }
        if (findViewById(R.id.bottom_container) != null) {
            findViewById(R.id.bottom_container).setVisibility(8);
        }
        if (findViewById(R.id.shadow_bottom) != null) {
            findViewById(R.id.shadow_bottom).setVisibility(8);
        }
        hidePages();
        layoutNow();
    }

    public void onFullScreenShow() {
        if (findViewById(R.id.header) != null) {
            findViewById(R.id.header).setVisibility(0);
        }
        if (findViewById(R.id.bottom_container) != null) {
            findViewById(R.id.bottom_container).setVisibility(0);
        }
        if (findViewById(R.id.shadow_bottom) != null) {
            findViewById(R.id.shadow_bottom).setVisibility(0);
        }
        showPages();
        layoutNow();
    }

    public void onHideKeyBoard(Runnable runnable) {
        boolean z = getKeyboardHeight() > 0;
        Utilities.hideKeyboard(getContext());
        if (!z) {
            runnable.run();
        } else {
            this.mRunnable = runnable;
        }
    }

    public void onIndentDecreaseButton() {
        int[] indentationLevel = this.mSession.getDoc().getIndentationLevel();
        if (indentationLevel != null && indentationLevel[0] > 0) {
            this.mSession.getDoc().setIndentationLevel(indentationLevel[0] - 1);
        }
    }

    public void onIndentIncreaseButton() {
        int[] indentationLevel = this.mSession.getDoc().getIndentationLevel();
        if (indentationLevel != null && indentationLevel[0] < indentationLevel[1]) {
            this.mSession.getDoc().setIndentationLevel(indentationLevel[0] + 1);
        }
    }

    public void onInsertImageButton() {
        onHideKeyBoard(new Runnable() {
            public void run() {
                if (NUIDocView.this.n != null) {
                    try {
                        NUIDocView.this.n.insertImageHandler(NUIDocView.this);
                    } catch (UnsupportedOperationException e) {
                        String simpleName = getClass().getSimpleName();
                        Log.e(simpleName, "run: ERROR " + e);
                    }
                } else {
                    Log.e(getClass().getSimpleName(), "run: (NUIDocView.this.n == null)");
                }
            }
        });
    }

    public void onInsertPhotoButton() {
        onHideKeyBoard(new Runnable() {
            public void run() {
                if (NUIDocView.this.n != null) {
                    try {
                        NUIDocView.this.n.insertPhotoHandler(NUIDocView.this);
                    } catch (UnsupportedOperationException e) {
                        String simpleName = getClass().getSimpleName();
                        Log.e(simpleName, "run: ERROR " + e);
                    }
                } else {
                    Log.e(getClass().getSimpleName(), "run: (NUIDocView.this.n == null)");
                }
            }
        });
    }

    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        View currentFocus;
        BaseActivity baseActivity = (BaseActivity) getContext();
        if (baseActivity.isSlideShow() || (currentFocus = baseActivity.getCurrentFocus()) == null || keyEvent.getKeyCode() != 4) {
            return super.onKeyPreIme(i, keyEvent);
        }
        currentFocus.clearFocus();
        Utilities.hideKeyboard(getContext());
        return true;
    }

    public void onLayoutChanged() {
        SODocSession sODocSession = this.mSession;
        if (sODocSession != null && sODocSession.getDoc() != null && !this.mFinished) {
            this.mDocView.onLayoutChanged();
        }
    }

    public void onListBulletsButton() {
        EditBtn editBtn;
        if (this.btnListBullets.isSelected()) {
            editBtn = this.btnListBullets;
        } else {
            this.btnListBullets.setSelected(true);
            editBtn = this.btnListNumbers;
        }
        editBtn.setSelected(false);
        n();
    }

    public void onListNumbersButton() {
        EditBtn editBtn;
        if (this.btnListNumbers.isSelected()) {
            editBtn = this.btnListNumbers;
        } else {
            this.btnListNumbers.setSelected(true);
            editBtn = this.btnListBullets;
        }
        editBtn.setSelected(false);
        n();
    }

    public void onMeasure(int i, int i2) {
        a();
        super.onMeasure(i, i2);
    }

    public void onOrientationChange() {
        DocView docView = this.mDocView;
        if (docView != null) {
            docView.onOrientationChange();
            if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.cWbN6pumKk(activity())) {
                onFullScreenHide();
                AppCompatImageView appCompatImageView = this.btnFullScreen;
                if (appCompatImageView != null) {
                    appCompatImageView.setVisibility(8);
                }
                if (this.clFloatingEdit != null) {
                    handleEditDocumentButton(8);
                }
                ConstraintLayout constraintLayout = this.headerContainer;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(8);
                }
                AppCompatImageView appCompatImageView2 = this.ivRotation;
                if (appCompatImageView2 != null) {
                    appCompatImageView2.setVisibility(0);
                    this.ivRotation.setOnClickListener(new oOOO0O0O.o0O0000O.DxDJysLV5r(this, 0));
                }
            } else {
                onFullScreenShow();
                AppCompatImageView appCompatImageView3 = this.btnFullScreen;
                if (appCompatImageView3 != null) {
                    appCompatImageView3.setVisibility(0);
                }
                if (this.clFloatingEdit != null) {
                    handleEditDocumentButton(0);
                }
                ConstraintLayout constraintLayout2 = this.headerContainer;
                if (constraintLayout2 != null) {
                    constraintLayout2.setVisibility(0);
                }
                AppCompatImageView appCompatImageView4 = this.ivRotation;
                if (appCompatImageView4 != null) {
                    appCompatImageView4.setVisibility(8);
                }
            }
            if (usePagesView()) {
                this.mDocListPageViews.onOrientationChange();
            }
            if (!isFullScreen()) {
                showUI(!this.keyboardShown);
            }
            onDeviceSizeChange();
        }
    }

    public void onPageLoaded(int i) {
        boolean z = false;
        boolean z2 = this.mPageCount == 0;
        this.mPageCount = i;
        if (z2) {
            k();
            updateUIAppearance();
        }
        int count = this.mAdapter.getCount();
        int i2 = this.mPageCount;
        if (i2 != count) {
            z = true;
        }
        if (i2 < count) {
            this.mDocView.removeAllViewsInLayout();
            if (usePagesView()) {
                this.mDocListPageViews.removeAllViewsInLayout();
            }
        }
        this.mAdapter.setCount(this.mPageCount);
        if (z) {
            final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                public void onGlobalLayout() {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    NUIDocView nUIDocView = NUIDocView.this;
                    if (nUIDocView.mFinished) {
                        return;
                    }
                    if (nUIDocView.mDocView.getReflowMode()) {
                        NUIDocView.this.onReflowScale();
                    } else {
                        NUIDocView.this.mDocView.scrollSelectionIntoView();
                    }
                }
            });
            layoutAfterPageLoad();
        } else {
            g();
        }
        handleStartPage();
        if (!this.ap) {
            this.ap = true;
            new Handler().postDelayed(new Runnable() {
                public void run() {
                    NUIDocView.this.setPageNumberText();
                    NUIDocView.this.ap = false;
                }
            }, 1000);
        }
    }

    public void onPasteButton() {
        doPaste();
    }

    public void onPause() {
        DocView docView;
        onPauseCommon();
        DocView docView2 = this.mDocView;
        if ((docView2 == null || !docView2.finished()) && this.mSOFileState != null && (docView = this.mDocView) != null && docView.getDoc() != null && this.n != null) {
            SODoc doc = this.mDocView.getDoc();
            this.n.pauseHandler(doc, doc.getHasBeenModified());
        }
    }

    public void onPauseCommon() {
        this.aa = false;
        resetInputView();
    }

    public void onPrintButton() {
        SODataLeakHandlers sODataLeakHandlers = this.n;
        if (sODataLeakHandlers != null) {
            try {
                sODataLeakHandlers.printHandler(this.mSession.getDoc());
            } catch (UnsupportedOperationException e2) {
                String simpleName = getClass().getSimpleName();
                Log.e(simpleName, "onPrintButton: " + e2);
            }
        } else {
            Log.e(getClass().getSimpleName(), "onPrintButton: (var3 == null)");
        }
    }

    public void onRedoButton(View view) {
        doRedo();
    }

    public void onReflowScale() {
        this.mDocView.onReflowScale();
        if (usePagesView()) {
            this.mDocListPageViews.onReflowScale();
        }
    }

    public void onResume() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        onResumeCommon();
        this.mKeyboardHeight = 0;
        onShowKeyboard(false);
        SOFileState autoOpen = SOFileState.getAutoOpen(getContext());
        if (!(autoOpen == null || this.mSOFileState == null || autoOpen.getLastAccess() <= this.mSOFileState.getLastAccess())) {
            this.mSOFileState.setHasChanges(autoOpen.hasChanges());
        }
        SOFileState.clearAutoOpen(getContext());
        SODataLeakHandlers sODataLeakHandlers = this.n;
        if (sODataLeakHandlers != null) {
            sODataLeakHandlers.doInsert();
        }
        if (PreferenceHolder.INSTANCE.isSubscribed(getContext()) && (frameLayout = this.flNative) != null && frameLayout.getVisibility() == 0 && (frameLayout2 = this.flNative) != null) {
            frameLayout2.setVisibility(8);
        }
    }

    public void onResumeCommon() {
        DocListPagesView docListPagesView;
        mNUIDocView = this;
        String str = this.l;
        if (str != null) {
            a(str);
            s();
        }
        if (this.au) {
            this.au = false;
            getDoc().a(true);
            reloadFile();
        }
        this.aa = true;
        focusInputView();
        DocView docView = getDocView();
        if (docView != null) {
            docView.forceLayout();
        }
        if (usePagesView() && (docListPagesView = getDocListPagesView()) != null) {
            docListPagesView.forceLayout();
        }
    }

    public void onSaveButton() {
        preSave();
        doSave();
    }

    public void onSavePDFButton() {
        if (getContext() != null) {
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o(new Bundle(), this.fileExtension + C3607eyd3OXAZgV.OooOo0o(R.string.event_key_pdf, getContext()));
        }
        if (getContext() != null) {
            C8259OooOO0O.OooOOOo(getContext());
        }
        if (this.n != null) {
            try {
                this.n.saveAsPdfHandler(new File(this.mSOFileState.getOpenedPath()).getName(), this.mSession.getDoc());
            } catch (UnsupportedOperationException e2) {
                String simpleName = getClass().getSimpleName();
                Log.e(simpleName, "onSavePDFButton: " + e2);
            }
        } else {
            Log.e(getClass().getSimpleName(), "onSavePDFButton: (this.n == null)");
        }
    }

    public void onSearch() {
        ConstraintLayout constraintLayout = this.searchBackForwardContainer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.toolbarContainer;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        ConstraintLayout constraintLayout3 = this.toolbarSearchContainer;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(0);
        }
        AppCompatImageView appCompatImageView = this.btnFullScreen;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(8);
        }
        if (this.bottomToolBar != null) {
            this.bottomContainer.setVisibility(8);
        }
        this.edtSearchTextInput.getText().clear();
        this.edtSearchTextInput.requestFocus();
        Utilities.showKeyboard(getContext());
    }

    public void onSearchNext() {
        SODoc doc = getDoc();
        if (doc != null && !doc.p()) {
            doc.d(false);
            searchText();
        }
    }

    public void onSearchPrevious() {
        SODoc doc = getDoc();
        if (doc != null && !doc.p()) {
            doc.d(true);
            searchText();
        }
    }

    public void onSelectionChanged() {
        try {
            SODocSession sODocSession = this.mSession;
            if (sODocSession != null && sODocSession.getDoc() != null && !this.mFinished) {
                this.mDocView.onSelectionChanged();
                if (usePagesView() && isPageListVisible()) {
                    this.mDocListPageViews.onSelectionChanged();
                }
                updateUIAppearance();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void onSelectionMonitor() {
        if (!this.mFinished && this.mDocView != null) {
            onSelectionChanged();
            if (this.mDocView.getSelectionLimits() == null) {
                defocusInputView();
            } else {
                focusInputView();
            }
        }
    }

    public void onShowKeyBoard(Runnable runnable) {
        boolean z = getKeyboardHeight() > 0;
        Utilities.showKeyboard(getContext());
        if (z) {
            runnable.run();
        } else {
            this.mRunnable = runnable;
        }
    }

    public void onShowKeyboard(final boolean z) {
        DocListPagesView docListPagesView;
        if (isActivityActive() && getPageCount() > 0) {
            this.keyboardShown = z;
            onShowKeyboardPreventPush();
            if (!isFullScreen()) {
                showUI(!z);
            }
            if (usePagesView() && (docListPagesView = getDocListPagesView()) != null) {
                docListPagesView.onShowKeyboard(z);
            }
            final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                public void onGlobalLayout() {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    DocView docView = NUIDocView.this.getDocView();
                    if (docView != null) {
                        docView.onShowKeyboard(z);
                    }
                    if (NUIDocView.this.mRunnable != null) {
                        NUIDocView.this.mRunnable.run();
                        NUIDocView.this.mRunnable = null;
                    }
                }
            });
        }
    }

    public void onShowKeyboardPreventPush() {
        int i = activity().getWindow().getAttributes().flags;
    }

    public void onSlideShowClicked() {
    }

    public void onTyping() {
        System.currentTimeMillis();
    }

    public void onUndoButton(View view) {
        doUndo();
    }

    public void preSave() {
    }

    public void preSaveQuestion(Runnable runnable, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        }
    }

    public void prefinish() {
        DocListPagesView docListPagesView;
        if (!this.mFinished) {
            this.mFinished = true;
            SODocSession sODocSession = this.mSession;
            if (!(sODocSession == null || sODocSession.getDoc() == null)) {
                this.mSession.getDoc().a((p) null);
            }
            this.m = null;
            dismissProgressDialog();
            SOFileState sOFileState = this.mSOFileState;
            if (sOFileState != null) {
                sOFileState.closeFile();
            }
            Utilities.hideKeyboard(getContext());
            DocView docView = this.mDocView;
            if (docView != null) {
                docView.finish();
                this.mDocView = null;
            }
            if (usePagesView() && (docListPagesView = this.mDocListPageViews) != null) {
                docListPagesView.finish();
                this.mDocListPageViews = null;
            }
            SODocSession sODocSession2 = this.mSession;
            if (sODocSession2 != null) {
                sODocSession2.abort();
            }
            SODoc doc = getDoc();
            if (doc != null) {
                try {
                    doc.M();
                } catch (Exception unused) {
                }
            }
            PageAdapter pageAdapter = this.mAdapter;
            if (pageAdapter != null) {
                pageAdapter.setDoc((SODoc) null);
            }
            this.mAdapter = null;
            Boolean bool = this.e;
            if (bool != null) {
                endDocSession(bool.booleanValue());
                this.e = null;
            }
            if (this.mSession != null) {
                ProgressDialog progressDialog2 = new ProgressDialog(getContext(), R.style.sodk_editor_alert_dialog_style);
                progressDialog2.setMessage(getContext().getString(R.string.sodk_editor_wait));
                progressDialog2.setCancelable(false);
                progressDialog2.setIndeterminate(true);
                if (progressDialog2.getWindow() != null) {
                    progressDialog2.getWindow().clearFlags(2);
                }
                progressDialog2.setOnShowListener(new BsUTWEAMAI(0, this, progressDialog2));
                progressDialog2.show();
                return;
            }
            NUIView.OnDoneListener onDoneListener = this.mDoneListener;
            if (onDoneListener != null) {
                onDoneListener.done();
            }
        }
    }

    public void prepareToGoBack() {
    }

    public void releaseBitmaps() {
        setValid(false);
        q();
        s();
    }

    public void reloadFile() {
    }

    public void resetInputView() {
        InputView inputView2 = this.inputView;
        if (inputView2 != null) {
            inputView2.resetEditable();
        }
    }

    public void scaleHeader() {
    }

    public void scaleToolbar() {
    }

    public void selectionupdated() {
        onSelectionChanged();
    }

    public void setConfigurableButtons() {
        if (this.btnSave != null) {
            if (this.mConfigOptions.p()) {
                this.btnSave.setVisibility(0);
            } else {
                this.btnSave.setVisibility(8);
            }
        }
        if (shouldConfigureSaveAsPDFButton() && this.btnSaveAsPdf != null) {
            if (this.mConfigOptions.e()) {
                this.btnSaveAsPdf.setVisibility(0);
            } else {
                this.btnSaveAsPdf.setVisibility(8);
            }
        }
        if (!this.mConfigOptions.c()) {
            ImageView imageView = this.btnUndo;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ImageView imageView2 = this.btnRedo;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        if (this.btnInsertImage != null) {
            if (this.mConfigOptions.k()) {
                this.btnInsertImage.setVisibility(0);
            } else {
                this.btnInsertImage.setVisibility(8);
            }
        }
        if (this.btnInsertPhoto == null) {
            return;
        }
        if (this.mConfigOptions.l()) {
            this.btnInsertPhoto.setVisibility(8);
        } else {
            this.btnInsertPhoto.setVisibility(8);
        }
    }

    public void setCurrentPage(int i) {
        if (usePagesView()) {
            this.mDocListPageViews.setCurrentPage(i);
            this.mDocListPageViews.scrollToPage(i, false);
        }
        this.pageNumber = i;
        setPageNumberText();
        this.mSession.getFileState().setPageNumber(this.pageNumber);
    }

    public void setEnableBottomBtn(boolean z) {
    }

    public void setIsComposing(boolean z) {
        this.W = z;
    }

    public void setPageCount(int i) {
        this.mPageCount = i;
        this.mAdapter.setCount(i);
        g();
    }

    public void setPageNumberText() {
        new Handler().post(new Runnable() {
            public void run() {
                NUIDocView nUIDocView = NUIDocView.this;
                nUIDocView.tvPageNumber.setText(nUIDocView.getPageNumberText());
                NUIDocView.this.tvPageNumber.measure(0, 0);
            }
        });
    }

    public void setSearchStart() {
    }

    public void setStartPage(int i) {
        this.RS = i;
    }

    public boolean shouldConfigureSaveAsPDFButton() {
        return true;
    }

    public boolean showKeyboard() {
        Utilities.showKeyboard(getContext());
        return true;
    }

    public void showPages() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.pages_container);
        if (relativeLayout != null && relativeLayout.getVisibility() == 8 && this.isPageVisible) {
            this.mDocView.onShowPages();
            relativeLayout.setVisibility(0);
        }
    }

    public void showUI(boolean z) {
        View findViewById = findViewById(R.id.header);
        if (isLandscapePhone() || findViewById.getVisibility() != 0) {
            layoutNow();
        }
        if (this.mConfigOptions.A() && z) {
            this.aw = false;
            if (getDocView() != null) {
                getDocView().onFullscreen(false);
            }
            layoutNow();
        }
    }

    public void start(Uri uri, boolean z, int i, String str, NUIView.OnDoneListener onDoneListener) {
        this.T = z;
        this.mStartUri = uri;
        this.k = str;
        this.mDoneListener = onDoneListener;
        c();
        e();
        d();
    }

    public void triggerOrientationChange() {
        this.ao = true;
    }

    public void triggerRender() {
        DocView docView = this.mDocView;
        if (docView != null) {
            docView.triggerRender();
        }
        if (this.mDocListPageViews != null && usePagesView() && isPageListVisible()) {
            this.mDocListPageViews.triggerRender();
        }
    }

    public void updateEditUIAppearance() {
        boolean z;
        boolean z2;
        SOSelectionLimits selectionLimits = getDocView().getSelectionLimits();
        boolean z3 = false;
        if (selectionLimits != null) {
            z2 = selectionLimits.getIsActive();
            z = z2 && !selectionLimits.getIsCaret();
            if (z2) {
                selectionLimits.getIsCaret();
                z2 = true;
            }
        } else {
            z2 = false;
            z = false;
        }
        SODoc doc = this.mSession.getDoc();
        boolean z4 = z && !doc.selectionIsAutoshapeOrImage();
        this.btnTextBold.setEnable(z4);
        this.btnTextBold.setSelected(z4 && doc.getSelectionIsBold());
        this.btnTextItalic.setEnable(z4);
        this.btnTextItalic.setSelected(z4 && doc.getSelectionIsItalic());
        this.btnTextUnder.setEnable(z4);
        this.btnTextUnder.setSelected(z4 && doc.getSelectionIsUnderlined());
        this.btnTextStrikeTrough.setEnable(z4);
        this.btnTextStrikeTrough.setSelected(z4 && doc.getSelectionIsLinethrough());
        this.btnAlignLeft.setEnable(z2);
        this.btnAlignLeft.setSelected(z2 && doc.getSelectionIsAlignLeft());
        this.btnAlignCenter.setEnable(z2);
        this.btnAlignCenter.setSelected(z2 && doc.getSelectionIsAlignCenter());
        this.btnAlignRight.setEnable(z2);
        this.btnAlignRight.setSelected(z2 && doc.getSelectionIsAlignRight());
        this.btnAlignJustify.setEnable(z2);
        this.btnAlignJustify.setSelected(z2 && doc.getSelectionIsAlignJustify());
        this.btnListBullets.setEnable(z2);
        this.btnListBullets.setSelected(z2 && doc.getSelectionListStyleIsDisc());
        this.btnListNumbers.setEnable(z2);
        this.btnListNumbers.setSelected(z2 && doc.getSelectionListStyleIsDecimal());
        this.btnIndentIncrease.setEnable(z2 && o());
        EditBtn editBtn = this.btnIndentDecrease;
        if (z2 && p()) {
            z3 = true;
        }
        editBtn.setEnable(z3);
    }

    public void updateInsertUIAppearance() {
        SOSelectionLimits selectionLimits = getDocView().getSelectionLimits();
        boolean z = selectionLimits != null && selectionLimits.getIsActive() && selectionLimits.getIsCaret();
        if (this.btnInsertImage != null && this.mConfigOptions.k()) {
            this.btnInsertImage.setEnable(z);
        }
        if (this.btnInsertPhoto != null && this.mConfigOptions.l()) {
            this.btnInsertPhoto.setEnable(z);
        }
    }

    public void updateReviewUIAppearance() {
    }

    public void updateSaveUIAppearance() {
        if (this.btnSave != null) {
            documentHasBeenModified();
            this.mConfigOptions.c();
        }
    }

    public void updateUIAppearance() {
        boolean z;
        boolean z2;
        if (getDocView() != null) {
            updateSaveUIAppearance();
            SOSelectionLimits selectionLimits = getDocView().getSelectionLimits();
            boolean z3 = true;
            if (selectionLimits != null) {
                boolean isActive = selectionLimits.getIsActive();
                z = isActive && !selectionLimits.getIsCaret();
                z2 = isActive && selectionLimits.getIsCaret();
            } else {
                z2 = false;
                z = false;
            }
            if (this.mConfigOptions.c()) {
                updateEditUIAppearance();
                updateUndoUIAppearance();
                boolean selectionIsAutoshapeOrImage = getDoc().selectionIsAutoshapeOrImage();
                boolean z4 = z && !selectionIsAutoshapeOrImage;
                long round = Math.round(this.mSession.getDoc().getSelectionFontSize());
                if (z4) {
                    this.btnFontUp.setEnable(round < 72);
                    this.btnFontDown.setEnable(round > 6);
                } else {
                    this.btnFontUp.setEnable(false);
                    this.btnFontDown.setEnable(false);
                }
                this.btnTextColor.setEnable(z4);
                this.btnTextBg.setEnable(z4);
                this.btnCut.setEnable(z && this.mSession.getDoc().getSelectionCanBeDeleted());
                this.btnCopy.setEnable(z && this.mSession.getDoc().getSelectionCanBeCopied());
                if (selectionIsAutoshapeOrImage || ((!z2 && !z) || !this.mSession.getDoc().J())) {
                    z3 = false;
                }
                this.btnPaste.setEnable(z3);
                updateInsertUIAppearance();
            }
        }
    }

    public void updateUndoUIAppearance() {
        SODocSession sODocSession = this.mSession;
        if (sODocSession != null && sODocSession.getDoc() != null) {
            int currentEdit = this.mSession.getDoc().getCurrentEdit();
            int numEdits = this.mSession.getDoc().getNumEdits();
            boolean z = true;
            setEnableButton(this.btnUndo, currentEdit > 0);
            if (currentEdit >= numEdits) {
                z = false;
            }
            setEnableButton(this.btnRedo, z);
        }
    }

    public boolean usePagesView() {
        return true;
    }

    public boolean wasTyping() {
        return System.currentTimeMillis() < 500;
    }

    public void goToPage(int i, boolean z) {
        this.mDocView.scrollToPage(i, z);
        if (usePagesView()) {
            this.mDocListPageViews.scrollToPage(i, z);
        }
    }

    public void onBackPressed(boolean z) {
        goBack(z);
    }

    public void start(SODocSession sODocSession, int i, String str, NUIView.OnDoneListener onDoneListener) {
        this.mIsSession = true;
        this.mSession = sODocSession;
        this.T = false;
        setStartPage(i);
        this.mDoneListener = onDoneListener;
        this.U = str;
        c();
        e();
        d();
    }

    public void start(SOFileState sOFileState, int i, NUIView.OnDoneListener onDoneListener) {
        this.mIsSession = false;
        this.T = sOFileState.isTemplate();
        this.mState = sOFileState;
        setStartPage(i);
        this.mDoneListener = onDoneListener;
        c();
        e();
        d();
    }

    private void a(String str) {
        this.ah = k.a(activity(), str);
        Point realScreenSize = Utilities.getRealScreenSize(activity());
        int max = Math.max(realScreenSize.x, realScreenSize.y);
        int i = (max * R.styleable.AppCompatTheme_windowNoTitle) / 100;
        OVERSIZE_MARGIN = (i - max) / 2;
        int i2 = 0;
        while (true) {
            SOBitmap[] sOBitmapArr = this.S;
            if (i2 < sOBitmapArr.length) {
                sOBitmapArr[i2] = this.ah.a(i, i);
                i2++;
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public void a(final boolean z) {
        if (this.n != null) {
            preSaveQuestion(new Runnable() {
                public void run() {
                    try {
                        String userPath = NUIDocView.this.mSOFileState.getUserPath();
                        if (userPath == null) {
                            try {
                                userPath = NUIDocView.this.mSOFileState.getOpenedPath();
                            } catch (UnsupportedOperationException unused) {
                                return;
                            }
                        }
                        try {
                            NUIDocView.this.n.saveAsHandler(new File(userPath).getName(), NUIDocView.this.mSession.getDoc(), new SOSaveAsComplete() {
                                public void onComplete(int i, String str) {
                                    if (i == 0) {
                                        AnonymousClass1 r2 = AnonymousClass1.this;
                                        NUIDocView.this.saveIntoDatabase(str, z);
                                    } else {
                                        NUIDocView.this.mSOFileState.setUserPath((String) null);
                                    }
                                    NUIDocView nUIDocView = NUIDocView.this;
                                    nUIDocView.T = nUIDocView.mSOFileState.isTemplate();
                                }
                            });
                        } catch (UnsupportedOperationException e) {
                            String simpleName = getClass().getSimpleName();
                            Log.e(simpleName, "run: " + e);
                        }
                    } catch (UnsupportedOperationException unused2) {
                    }
                }
            }, new com.facebook.appevents.Wja3o2vx62(9));
        } else {
            Log.e(getClass().getSimpleName(), "this.n != null");
        }
    }

    public NUIDocView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public NUIDocView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }
}
