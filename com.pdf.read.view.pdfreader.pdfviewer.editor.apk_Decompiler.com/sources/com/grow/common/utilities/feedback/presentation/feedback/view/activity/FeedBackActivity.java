package com.grow.common.utilities.feedback.presentation.feedback.view.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.internal.NativeProtocol;
import com.facebook.internal.ServerProtocol;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.Gson;
import com.grow.common.utilities.feedback.custom.CustomEditText;
import com.grow.common.utilities.feedback.custom.CustomTextView;
import com.grow.common.utilities.feedback.presentation.feedback.viewmodel.FeedbackViewModel;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackCategoryData;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackCategoryResponse;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackSubCategoryData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.Oooo0.OooO0OO;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.Oooo0O0.C0611DxDJysLV5r;
import oOOO0O0O.Oooo0O0.OyIbF7L6XB;
import oOOO0O0O.Oooo0O0.cWbN6pumKk;
import oOOO0O0O.o000OOO.eyd3OXAZgV;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0oOo.C6338HISPj7KHQ7;
import oOOO0O0O.o0oOo0O.C6345HISPj7KHQ7;
import oOOO0O0O.o0oOo0OO.C6349BsUTWEAMAI;
import oOOO0O0O.o0oOo0OO.C6350DxDJysLV5r;
import oOOO0O0O.o0oOo0OO.C6351HISPj7KHQ7;
import oOOO0O0O.o0oOo0OO.C6352R7N8DF4OVS;
import oOOO0O0O.o0oOo0OO.C6353Wja3o2vx62;
import oOOO0O0O.o0oOo0OO.C6354cWbN6pumKk;
import oOOO0O0O.o0oOo0OO.C6355eyd3OXAZgV;
import oOOO0O0O.o0oOo0Oo.C6361cWbN6pumKk;
import oOOO0O0O.o0oOo0Oo.C6362eyd3OXAZgV;
import oOOO0O0O.o0oOo0o.C6363HISPj7KHQ7;
import oOOO0O0O.o0oOo0o.C6365eyd3OXAZgV;
import oOOO0O0O.o0oooo0.C7102DxDJysLV5r;
import oOOO0O0O.oO000.R7N8DF4OVS;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOOOOo.C9258HISPj7KHQ7;
import oOOO0O0O.oOOOOo0o.C9283Oooo;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FeedBackActivity extends ParentBaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    @NotNull
    private String appLocal = "";
    @NotNull
    private String appName = "";
    @Nullable
    private DxDJysLV5r appSettingsLauncher;
    @NotNull
    private String appVersion = "";
    /* access modifiers changed from: private */
    @Nullable
    public C6345HISPj7KHQ7 binding;
    @NotNull
    private String countryCode = "";
    @Nullable
    private C6365eyd3OXAZgV exitDialog;
    @NotNull
    private String fcmToken = "";
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<FeedbackCategoryData> feedbackCategories = new ArrayList<>();
    @Nullable
    private C6361cWbN6pumKk feedbackPreviewAdapter;
    private boolean isForContentRequest;
    private boolean isPrivacyPolicyChecked;
    private boolean isWithImages;
    /* access modifiers changed from: private */
    @Nullable
    public C6362eyd3OXAZgV mAdapter;
    @Nullable
    private DxDJysLV5r mGalleryLauncher;
    @Nullable
    private DxDJysLV5r mStoragePermissionLauncher;
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<String> newPaths = new ArrayList<>();
    /* access modifiers changed from: private */
    @NotNull
    public final ArrayList<String> paths = new ArrayList<>();
    @Nullable
    private String selectedCategoryName;
    @NotNull
    private String subCatID = "";
    @NotNull
    private String userEmailId = "";
    @NotNull
    private String userName = "";
    /* access modifiers changed from: private */
    @Nullable
    public FeedbackViewModel viewModel;

    public static Unit OooO(FeedBackActivity feedBackActivity, boolean z) {
        CustomTextView customTextView;
        if (z) {
            C6345HISPj7KHQ7 hISPj7KHQ7 = feedBackActivity.binding;
            if (!(hISPj7KHQ7 == null || (customTextView = hISPj7KHQ7.DxDJysLV5r) == null)) {
                customTextView.setText("");
            }
            feedBackActivity.subCatID = "";
        }
        feedBackActivity.OooOoOO();
        return Unit.INSTANCE;
    }

    public static Unit OooO0o(FeedBackActivity feedBackActivity, View view) {
        ConstraintLayout constraintLayout;
        ArrayList<FeedbackSubCategoryData> subCategories;
        CustomEditText customEditText;
        CustomTextView customTextView;
        C8255OooO0o0.OooOOO0(view, "it");
        feedBackActivity.getClass();
        if (!HISPj7KHQ7.OyIbF7L6XB(feedBackActivity)) {
            feedBackActivity.OooOooO();
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0OO(R.string.lib_feedback_network_not_available, feedBackActivity);
        } else if (!feedBackActivity.isPrivacyPolicyChecked) {
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0OO(R.string.permission_toast, feedBackActivity);
        } else if (feedBackActivity.feedbackCategories.isEmpty()) {
            feedBackActivity.OooOooO();
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0OO(R.string.lib_feedback_feed_back_cat_not_available, feedBackActivity);
        } else {
            C6362eyd3OXAZgV eyd3oxazgv = feedBackActivity.mAdapter;
            FeedbackCategoryData feedbackCategoryData = (FeedbackCategoryData) OooOO0.o0000O00(eyd3oxazgv != null ? eyd3oxazgv.Wja3o2vx62() : 0, feedBackActivity.feedbackCategories);
            C6345HISPj7KHQ7 hISPj7KHQ7 = feedBackActivity.binding;
            String obj = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(String.valueOf((hISPj7KHQ7 == null || (customTextView = hISPj7KHQ7.DxDJysLV5r) == null) ? null : customTextView.getText())).toString();
            C6345HISPj7KHQ7 hISPj7KHQ72 = feedBackActivity.binding;
            String obj2 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(String.valueOf((hISPj7KHQ72 == null || (customEditText = hISPj7KHQ72.OooO0Oo) == null) ? null : customEditText.getText())).toString();
            if (feedbackCategoryData != null && (subCategories = feedbackCategoryData.getSubCategories()) != null && (!subCategories.isEmpty()) && obj.length() == 0) {
                feedBackActivity.OooOooO();
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0OO(R.string.lib_feedback_please_select_your_request_category, feedBackActivity);
            } else if (obj2.length() == 0) {
                feedBackActivity.OooOooO();
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0OO(R.string.lib_feedback_please_enter_your_opinion, feedBackActivity);
            } else {
                C8182OooOOOo.oo0o0Oo(new oOOO0O0O.o.HISPj7KHQ7(17), feedBackActivity.paths);
                C6345HISPj7KHQ7 hISPj7KHQ73 = feedBackActivity.binding;
                if (!(hISPj7KHQ73 == null || (constraintLayout = hISPj7KHQ73.OyIbF7L6XB) == null)) {
                    constraintLayout.setVisibility(0);
                }
                String name = feedbackCategoryData != null ? feedbackCategoryData.getName() : null;
                if (name == null) {
                    name = "";
                }
                kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(feedBackActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new FeedBackActivity$compressImagesAndSubmitFeedback$1(feedBackActivity, name, feedBackActivity.subCatID, obj2, (C9872eyd3OXAZgV<? super FeedBackActivity$compressImagesAndSubmitFeedback$1>) null), 3);
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0o0(FeedBackActivity feedBackActivity, C6345HISPj7KHQ7 hISPj7KHQ7, View view) {
        ArrayList<FeedbackSubCategoryData> subCategories;
        C8255OooO0o0.OooOOO0(view, "it");
        C6362eyd3OXAZgV eyd3oxazgv = feedBackActivity.mAdapter;
        FeedbackCategoryData feedbackCategoryData = (FeedbackCategoryData) OooOO0.o0000O00(eyd3oxazgv != null ? eyd3oxazgv.Wja3o2vx62() : 0, feedBackActivity.feedbackCategories);
        if (!(feedbackCategoryData == null || (subCategories = feedbackCategoryData.getSubCategories()) == null || subCategories.isEmpty())) {
            new C6363HISPj7KHQ7(feedBackActivity, feedbackCategoryData, new C6355eyd3OXAZgV(0, hISPj7KHQ7, feedBackActivity)).show();
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0oO(FeedBackActivity feedBackActivity, FeedbackCategoryResponse feedbackCategoryResponse) {
        ArrayList<FeedbackCategoryData> data;
        ConstraintLayout constraintLayout;
        C6345HISPj7KHQ7 hISPj7KHQ7 = feedBackActivity.binding;
        if (!(hISPj7KHQ7 == null || (constraintLayout = hISPj7KHQ7.OyIbF7L6XB) == null)) {
            constraintLayout.setVisibility(8);
        }
        if (C8255OooO0o0.OooO0o(feedbackCategoryResponse != null ? feedbackCategoryResponse.getStatus() : null, Boolean.TRUE)) {
            if (!(feedbackCategoryResponse == null || (data = feedbackCategoryResponse.getData()) == null)) {
                feedBackActivity.feedbackCategories.clear();
                feedBackActivity.feedbackCategories.addAll(data);
            }
            C6362eyd3OXAZgV eyd3oxazgv = feedBackActivity.mAdapter;
            if (eyd3oxazgv != null) {
                eyd3oxazgv.eyd3OXAZgV(feedBackActivity.feedbackCategories);
            }
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(LifecycleOwnerKt.getLifecycleScope(feedBackActivity), (C9869SJowARcXwM) null, (CoroutineStart) null, new FeedBackActivity$initObserver$1$2(feedBackActivity, (C9872eyd3OXAZgV<? super FeedBackActivity$initObserver$1$2>) null), 3);
        }
        return Unit.INSTANCE;
    }

    public static Unit OooO0oo(FeedBackActivity feedBackActivity, View view) {
        AppCompatImageView appCompatImageView;
        C8255OooO0o0.OooOOO0(view, "it");
        boolean z = !feedBackActivity.isPrivacyPolicyChecked;
        feedBackActivity.isPrivacyPolicyChecked = z;
        C6345HISPj7KHQ7 hISPj7KHQ7 = feedBackActivity.binding;
        if (!(hISPj7KHQ7 == null || (appCompatImageView = hISPj7KHQ7.eyd3OXAZgV) == null)) {
            appCompatImageView.setSelected(z);
        }
        feedBackActivity.OooOooo();
        return Unit.INSTANCE;
    }

    public static void OooOO0(FeedBackActivity feedBackActivity, Uri uri) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        if (uri != null) {
            try {
                String OooOo = feedBackActivity.OooOo(uri);
                if (OooOo.length() > 0) {
                    if (feedBackActivity.paths.contains("")) {
                        feedBackActivity.paths.set(feedBackActivity.paths.indexOf(""), OooOo);
                    } else {
                        feedBackActivity.paths.add(OooOo);
                    }
                    if (feedBackActivity.paths.size() < 5) {
                        feedBackActivity.paths.add("");
                    }
                    C6345HISPj7KHQ7 hISPj7KHQ7 = feedBackActivity.binding;
                    if (!(hISPj7KHQ7 == null || (constraintLayout2 = hISPj7KHQ7.OooO0OO) == null)) {
                        constraintLayout2.setVisibility(8);
                    }
                    C6345HISPj7KHQ7 hISPj7KHQ72 = feedBackActivity.binding;
                    if (!(hISPj7KHQ72 == null || (constraintLayout = hISPj7KHQ72.SJowARcXwM) == null)) {
                        constraintLayout.setVisibility(0);
                    }
                    C6361cWbN6pumKk cwbn6pumkk = feedBackActivity.feedbackPreviewAdapter;
                    if (cwbn6pumkk != null) {
                        cwbn6pumkk.notifyDataSetChanged();
                    }
                }
            } catch (Exception unused) {
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0OO(R.string.lib_feedback_something_went_wrong, feedBackActivity);
            }
        }
    }

    public static Unit OooOO0O(FeedBackActivity feedBackActivity, int i) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        feedBackActivity.paths.remove(i);
        C6361cWbN6pumKk cwbn6pumkk = feedBackActivity.feedbackPreviewAdapter;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.notifyDataSetChanged();
        }
        if (feedBackActivity.paths.isEmpty()) {
            feedBackActivity.paths.clear();
            C6345HISPj7KHQ7 hISPj7KHQ7 = feedBackActivity.binding;
            if (!(hISPj7KHQ7 == null || (constraintLayout2 = hISPj7KHQ7.OooO0OO) == null)) {
                constraintLayout2.setVisibility(0);
            }
            C6345HISPj7KHQ7 hISPj7KHQ72 = feedBackActivity.binding;
            if (!(hISPj7KHQ72 == null || (constraintLayout = hISPj7KHQ72.SJowARcXwM) == null)) {
                constraintLayout.setVisibility(8);
            }
        } else {
            if (feedBackActivity.paths.size() == 1) {
                ArrayList<String> arrayList = feedBackActivity.paths;
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    Iterator<T> it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((String) it2.next()).length() == 0) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    feedBackActivity.paths.clear();
                    C6345HISPj7KHQ7 hISPj7KHQ73 = feedBackActivity.binding;
                    constraintLayout2.setVisibility(0);
                    C6345HISPj7KHQ7 hISPj7KHQ722 = feedBackActivity.binding;
                    constraintLayout.setVisibility(8);
                }
            }
            if (feedBackActivity.paths.size() < 5) {
                ArrayList<String> arrayList2 = feedBackActivity.paths;
                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                    Iterator<T> it3 = arrayList2.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (((String) it3.next()).length() == 0) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                feedBackActivity.paths.add("");
                C6361cWbN6pumKk cwbn6pumkk2 = feedBackActivity.feedbackPreviewAdapter;
                if (cwbn6pumkk2 != null) {
                    cwbn6pumkk2.notifyDataSetChanged();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit OooOO0o(C6345HISPj7KHQ7 hISPj7KHQ7, FeedBackActivity feedBackActivity, String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "title");
        C8255OooO0o0.OooOOO0(str2, "<unused var>");
        hISPj7KHQ7.DxDJysLV5r.setText(str);
        feedBackActivity.subCatID = str;
        feedBackActivity.Oooo000();
        return Unit.INSTANCE;
    }

    public static Unit OooOOO(FeedBackActivity feedBackActivity, OooOo00 oooOo00) {
        C8255OooO0o0.OooOOO0(oooOo00, "$this$addCallback");
        if (feedBackActivity.exitDialog == null) {
            feedBackActivity.exitDialog = new C6365eyd3OXAZgV(feedBackActivity, new C6350DxDJysLV5r(feedBackActivity, 0));
        }
        C6365eyd3OXAZgV eyd3oxazgv = feedBackActivity.exitDialog;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.show();
        }
        return Unit.INSTANCE;
    }

    public static Unit OooOOO0(FeedBackActivity feedBackActivity, Throwable th) {
        ConstraintLayout constraintLayout;
        C6345HISPj7KHQ7 hISPj7KHQ7 = feedBackActivity.binding;
        if (!(hISPj7KHQ7 == null || (constraintLayout = hISPj7KHQ7.OyIbF7L6XB) == null)) {
            constraintLayout.setVisibility(8);
        }
        String message = th.getMessage();
        if (message != null) {
            if (!(!oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(message))) {
                message = null;
            }
            if (message != null) {
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0Oo(feedBackActivity, message);
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit OooOOOO(FeedBackActivity feedBackActivity) {
        C6365eyd3OXAZgV eyd3oxazgv = feedBackActivity.exitDialog;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.dismiss();
        }
        feedBackActivity.finish();
        return Unit.INSTANCE;
    }

    public static final void OooOo0O(FeedBackActivity feedBackActivity) {
        C6362eyd3OXAZgV eyd3oxazgv;
        if (feedBackActivity.isForContentRequest) {
            Iterator<FeedbackCategoryData> it2 = feedBackActivity.feedbackCategories.iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i = -1;
                    break;
                }
                FeedbackCategoryData next = it2.next();
                if (C3595DxDJysLV5r.OooOOO0(feedBackActivity.selectedCategoryName) ? C8255OooO0o0.OooO0o(next.getName(), feedBackActivity.selectedCategoryName) : C8255OooO0o0.OooO0o(next.getId(), "65e718d2134d42a445310c23")) {
                    break;
                }
                i++;
            }
            if (!(i == -1 || (eyd3oxazgv = feedBackActivity.mAdapter) == null)) {
                eyd3oxazgv.DxDJysLV5r(i);
            }
            feedBackActivity.OooOoOO();
        }
    }

    public static final void OooOo0o(FeedBackActivity feedBackActivity) {
        CustomTextView customTextView;
        CustomTextView customTextView2;
        CustomTextView customTextView3;
        CustomTextView customTextView4;
        int i = 8;
        if (feedBackActivity.feedbackCategories.isEmpty()) {
            C6345HISPj7KHQ7 hISPj7KHQ7 = feedBackActivity.binding;
            if (!(hISPj7KHQ7 == null || (customTextView4 = hISPj7KHQ7.R7N8DF4OVS) == null)) {
                customTextView4.setVisibility(8);
            }
            C6345HISPj7KHQ7 hISPj7KHQ72 = feedBackActivity.binding;
            if (hISPj7KHQ72 != null && (customTextView3 = hISPj7KHQ72.DxDJysLV5r) != null) {
                customTextView3.setVisibility(8);
                return;
            }
            return;
        }
        C6362eyd3OXAZgV eyd3oxazgv = feedBackActivity.mAdapter;
        FeedbackCategoryData feedbackCategoryData = (FeedbackCategoryData) OooOO0.o0000O00(eyd3oxazgv != null ? eyd3oxazgv.Wja3o2vx62() : 0, feedBackActivity.feedbackCategories);
        ArrayList<FeedbackSubCategoryData> subCategories = feedbackCategoryData != null ? feedbackCategoryData.getSubCategories() : null;
        boolean z = !(subCategories == null || subCategories.isEmpty());
        C6345HISPj7KHQ7 hISPj7KHQ73 = feedBackActivity.binding;
        if (!(hISPj7KHQ73 == null || (customTextView2 = hISPj7KHQ73.R7N8DF4OVS) == null)) {
            customTextView2.setVisibility(z ? 0 : 8);
        }
        C6345HISPj7KHQ7 hISPj7KHQ74 = feedBackActivity.binding;
        if (hISPj7KHQ74 != null && (customTextView = hISPj7KHQ74.DxDJysLV5r) != null) {
            if (z) {
                i = 0;
            }
            customTextView.setVisibility(i);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0042, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0046, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0048, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r7, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x004c, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String OooOo(android.net.Uri r7) {
        /*
            r6 = this;
            java.lang.String r0 = "temp_image_"
            android.content.ContentResolver r1 = r6.getContentResolver()     // Catch:{ Exception -> 0x003c }
            java.io.InputStream r7 = r1.openInputStream(r7)     // Catch:{ Exception -> 0x003c }
            java.io.File r1 = new java.io.File     // Catch:{ Exception -> 0x003c }
            java.io.File r2 = r6.getCacheDir()     // Catch:{ Exception -> 0x003c }
            long r3 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x003c }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003c }
            r5.<init>(r0)     // Catch:{ Exception -> 0x003c }
            r5.append(r3)     // Catch:{ Exception -> 0x003c }
            java.lang.String r0 = ".jpg"
            r5.append(r0)     // Catch:{ Exception -> 0x003c }
            java.lang.String r0 = r5.toString()     // Catch:{ Exception -> 0x003c }
            r1.<init>(r2, r0)     // Catch:{ Exception -> 0x003c }
            if (r7 == 0) goto L_0x004d
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch:{ all -> 0x003e }
            r0.<init>(r1)     // Catch:{ all -> 0x003e }
            r2 = 8192(0x2000, float:1.14794E-41)
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOo(r7, r0, r2)     // Catch:{ all -> 0x0040 }
            r2 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r2)     // Catch:{ all -> 0x003e }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r7, r2)     // Catch:{ Exception -> 0x003c }
            goto L_0x004d
        L_0x003c:
            r7 = move-exception
            goto L_0x0055
        L_0x003e:
            r0 = move-exception
            goto L_0x0047
        L_0x0040:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0042 }
        L_0x0042:
            r2 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r1)     // Catch:{ all -> 0x003e }
            throw r2     // Catch:{ all -> 0x003e }
        L_0x0047:
            throw r0     // Catch:{ all -> 0x0048 }
        L_0x0048:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r7, r0)     // Catch:{ Exception -> 0x003c }
            throw r1     // Catch:{ Exception -> 0x003c }
        L_0x004d:
            java.lang.String r7 = r1.getAbsolutePath()     // Catch:{ Exception -> 0x003c }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)     // Catch:{ Exception -> 0x003c }
            goto L_0x005a
        L_0x0055:
            r7.printStackTrace()
            java.lang.String r7 = ""
        L_0x005a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.feedback.presentation.feedback.view.activity.FeedBackActivity.OooOo(android.net.Uri):java.lang.String");
    }

    public final void OooOoO(boolean z) {
        AppCompatTextView appCompatTextView;
        if (z) {
            C6345HISPj7KHQ7 hISPj7KHQ7 = this.binding;
            if (hISPj7KHQ7 != null && (appCompatTextView = hISPj7KHQ7.Wja3o2vx62) != null) {
                appCompatTextView.setTextColor(Wja3o2vx62.getColor(this, R.color.lib_feedback_actionbarDividerColor));
                return;
            }
            return;
        }
        OooOooO();
    }

    public final void OooOoO0() {
        FeedbackViewModel feedbackViewModel = this.viewModel;
        if (feedbackViewModel != null) {
            feedbackViewModel.OooO0o0(this, getIntent());
        }
    }

    public final void OooOoOO() {
        CustomTextView customTextView;
        CustomTextView customTextView2;
        C6362eyd3OXAZgV eyd3oxazgv = this.mAdapter;
        int i = 0;
        FeedbackCategoryData feedbackCategoryData = (FeedbackCategoryData) OooOO0.o0000O00(eyd3oxazgv != null ? eyd3oxazgv.Wja3o2vx62() : 0, this.feedbackCategories);
        ArrayList<FeedbackSubCategoryData> subCategories = feedbackCategoryData != null ? feedbackCategoryData.getSubCategories() : null;
        boolean z = !(subCategories == null || subCategories.isEmpty());
        C6345HISPj7KHQ7 hISPj7KHQ7 = this.binding;
        if (!(hISPj7KHQ7 == null || (customTextView2 = hISPj7KHQ7.R7N8DF4OVS) == null)) {
            customTextView2.setVisibility(z ? 0 : 8);
        }
        C6345HISPj7KHQ7 hISPj7KHQ72 = this.binding;
        if (hISPj7KHQ72 != null && (customTextView = hISPj7KHQ72.DxDJysLV5r) != null) {
            if (!z) {
                i = 8;
            }
            customTextView.setVisibility(i);
        }
    }

    public final void OooOoo() {
        if (DeviceExtKt.cWbN6pumKk()) {
            OooOoo0();
        } else if (Wja3o2vx62.checkSelfPermission(this, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
            OooOoo0();
            Unit unit = Unit.INSTANCE;
        } else if (eyd3OXAZgV.Wja3o2vx62(this, "android.permission.READ_EXTERNAL_STORAGE")) {
            Unit unit2 = Unit.INSTANCE;
        } else {
            DxDJysLV5r dxDJysLV5r = this.mStoragePermissionLauncher;
            if (dxDJysLV5r != null) {
                dxDJysLV5r.Wja3o2vx62(new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
            }
            Unit unit3 = Unit.INSTANCE;
        }
    }

    public final void OooOoo0() {
        DxDJysLV5r dxDJysLV5r = this.mGalleryLauncher;
        if (dxDJysLV5r != null) {
            cWbN6pumKk cwbn6pumkk = cWbN6pumKk.HISPj7KHQ7;
            int i = Build.VERSION.SDK_INT;
            int HISPj7KHQ7 = (i < 33 && (i < 30 || SdkExtensions.getExtensionVersion(30) < 2)) ? Integer.MAX_VALUE : MediaStore.getPickImagesMaxLimit();
            C0611DxDJysLV5r dxDJysLV5r2 = C0611DxDJysLV5r.HISPj7KHQ7;
            OooO0OO oooO0OO = new OooO0OO();
            oooO0OO.DxDJysLV5r(cwbn6pumkk);
            oooO0OO.eyd3OXAZgV(HISPj7KHQ7);
            oooO0OO.BsUTWEAMAI(false);
            oooO0OO.Wja3o2vx62(dxDJysLV5r2);
            dxDJysLV5r.Wja3o2vx62(oooO0OO.HISPj7KHQ7());
        }
    }

    public final void OooOooO() {
        AppCompatTextView appCompatTextView;
        C6345HISPj7KHQ7 hISPj7KHQ7 = this.binding;
        if (hISPj7KHQ7 != null && (appCompatTextView = hISPj7KHQ7.Wja3o2vx62) != null) {
            appCompatTextView.setTextColor(Wja3o2vx62.getColor(this, R.color.lib_feedback_actionbarDividerColor));
        }
    }

    public final void OooOooo() {
        AppCompatTextView appCompatTextView;
        C6345HISPj7KHQ7 hISPj7KHQ7 = this.binding;
        if (hISPj7KHQ7 != null && (appCompatTextView = hISPj7KHQ7.Wja3o2vx62) != null) {
            appCompatTextView.setBackgroundResource(this.isPrivacyPolicyChecked ? R.drawable.lib_feedback_btn_permission : R.drawable.lib_feedback_btn_disable_permission);
            appCompatTextView.setTextColor(this.isPrivacyPolicyChecked ? Wja3o2vx62.getColor(appCompatTextView.getContext(), R.color.white) : Wja3o2vx62.getColor(appCompatTextView.getContext(), R.color.color_gray_1));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r0.DxDJysLV5r;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo000() {
        /*
            r3 = this;
            oOOO0O0O.o0oOo0O.HISPj7KHQ7 r0 = r3.binding
            r1 = 0
            if (r0 == 0) goto L_0x000e
            com.grow.common.utilities.feedback.custom.CustomTextView r0 = r0.DxDJysLV5r
            if (r0 == 0) goto L_0x000e
            java.lang.CharSequence r0 = r0.getText()
            goto L_0x000f
        L_0x000e:
            r0 = r1
        L_0x000f:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.CharSequence r0 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r0)
            java.lang.String r0 = r0.toString()
            oOOO0O0O.o0oOo0O.HISPj7KHQ7 r2 = r3.binding
            if (r2 == 0) goto L_0x0027
            com.grow.common.utilities.feedback.custom.CustomEditText r2 = r2.OooO0Oo
            if (r2 == 0) goto L_0x0027
            android.text.Editable r1 = r2.getText()
        L_0x0027:
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.CharSequence r1 = oOOO0O0O.oO0oOo00.OooOO0.o0000ooO(r1)
            java.lang.String r1 = r1.toString()
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0041
            int r0 = r1.length()
            if (r0 <= 0) goto L_0x0041
            r0 = 1
            goto L_0x0042
        L_0x0041:
            r0 = 0
        L_0x0042:
            r3.OooOoO(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.feedback.presentation.feedback.view.activity.FeedBackActivity.Oooo000():void");
    }

    public final void onBackPressedCallback(boolean z) {
    }

    /* JADX WARNING: type inference failed for: r8v11, types: [oOOO0O0O.oO00000.Wja3o2vx62, java.lang.Object] */
    public final void onCreate(Bundle bundle) {
        Object obj;
        ConstraintLayout constraintLayout;
        AppCompatImageView appCompatImageView;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        AppCompatTextView appCompatTextView5;
        ConstraintLayout constraintLayout2;
        ConstraintLayout constraintLayout3;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        MutableLiveData Wja3o2vx62;
        LiveData OooO0OO;
        LiveData OooO0Oo;
        ConstraintLayout constraintLayout4;
        AppCompatTextView appCompatTextView6;
        super.onCreate(bundle);
        View inflate = getLayoutInflater().inflate(R.layout.activity_feed_back, (ViewGroup) null, false);
        int i = R.id.backBtn;
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.backBtn, inflate);
        if (appCompatImageView2 != null) {
            i = R.id.btnSubmit;
            AppCompatTextView appCompatTextView7 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.btnSubmit, inflate);
            if (appCompatTextView7 != null) {
                i = R.id.checkboxImageView;
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.checkboxImageView, inflate);
                if (appCompatImageView3 != null) {
                    i = R.id.featureTypeText;
                    if (((CustomTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.featureTypeText, inflate)) != null) {
                        i = R.id.feedbackCategory;
                        CustomTextView customTextView = (CustomTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.feedbackCategory, inflate);
                        if (customTextView != null) {
                            i = R.id.feedbackImproveText;
                            if (((CustomTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.feedbackImproveText, inflate)) != null) {
                                i = R.id.feedbackRecycler;
                                RecyclerView recyclerView3 = (RecyclerView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.feedbackRecycler, inflate);
                                if (recyclerView3 != null) {
                                    i = R.id.feedbackSubCatTitle;
                                    CustomTextView customTextView2 = (CustomTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.feedbackSubCatTitle, inflate);
                                    if (customTextView2 != null) {
                                        i = R.id.feedbackTypeRecycler;
                                        RecyclerView recyclerView4 = (RecyclerView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.feedbackTypeRecycler, inflate);
                                        if (recyclerView4 != null) {
                                            i = R.id.imagePickerSet;
                                            ConstraintLayout constraintLayout5 = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.imagePickerSet, inflate);
                                            if (constraintLayout5 != null) {
                                                i = R.id.privacyPolicyContainer;
                                                if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.privacyPolicyContainer, inflate)) != null) {
                                                    i = R.id.progressBar;
                                                    ConstraintLayout constraintLayout6 = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.progressBar, inflate);
                                                    if (constraintLayout6 != null) {
                                                        i = R.id.scrollView;
                                                        if (((NestedScrollView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.scrollView, inflate)) != null) {
                                                            i = R.id.sendUsText;
                                                            if (((CustomTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.sendUsText, inflate)) != null) {
                                                                i = R.id.title;
                                                                AppCompatTextView appCompatTextView8 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.title, inflate);
                                                                if (appCompatTextView8 != null) {
                                                                    i = R.id.toolbar;
                                                                    if (((ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.toolbar, inflate)) != null) {
                                                                        i = R.id.tvPrivacyPolicy;
                                                                        AppCompatTextView appCompatTextView9 = (AppCompatTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.tvPrivacyPolicy, inflate);
                                                                        if (appCompatTextView9 != null) {
                                                                            i = R.id.uploadIcon;
                                                                            if (((AppCompatImageView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.uploadIcon, inflate)) != null) {
                                                                                i = R.id.uploadImage;
                                                                                ConstraintLayout constraintLayout7 = (ConstraintLayout) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.uploadImage, inflate);
                                                                                if (constraintLayout7 != null) {
                                                                                    i = R.id.uploadReferenceText;
                                                                                    if (((CustomTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.uploadReferenceText, inflate)) != null) {
                                                                                        i = R.id.uploadText;
                                                                                        if (((CustomTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.uploadText, inflate)) != null) {
                                                                                            i = R.id.userFeedback;
                                                                                            CustomEditText customEditText = (CustomEditText) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.userFeedback, inflate);
                                                                                            if (customEditText != null) {
                                                                                                i = R.id.yourFeedbackText;
                                                                                                if (((CustomTextView) oOOO0O0O.o00O00O.HISPj7KHQ7.OooOO0o(R.id.yourFeedbackText, inflate)) != null) {
                                                                                                    C6345HISPj7KHQ7 hISPj7KHQ7 = new C6345HISPj7KHQ7((ConstraintLayout) inflate, appCompatImageView2, appCompatTextView7, appCompatImageView3, customTextView, recyclerView3, customTextView2, recyclerView4, constraintLayout5, constraintLayout6, appCompatTextView8, appCompatTextView9, constraintLayout7, customEditText);
                                                                                                    this.binding = hISPj7KHQ7;
                                                                                                    setContentView((View) hISPj7KHQ7.HISPj7KHQ7());
                                                                                                    HISPj7KHQ7.OooO0Oo(R.string.screen_feedback, this);
                                                                                                    HISPj7KHQ7.OooO0OO(R.string.screen_feedback, this);
                                                                                                    StatusbarColorUpdate(getColor(R.color.common_background_color));
                                                                                                    ViewModelStore viewModelStore = new ViewModelStore();
                                                                                                    OkHttpClient Wja3o2vx622 = R7N8DF4OVS.HISPj7KHQ7(30, TimeUnit.SECONDS);
                                                                                                    if (C7102DxDJysLV5r.baseModuleBuilder == null) {
                                                                                                        C7102DxDJysLV5r.baseModuleBuilder = new C7102DxDJysLV5r();
                                                                                                    }
                                                                                                    C7102DxDJysLV5r HISPj7KHQ7 = C7102DxDJysLV5r.baseModuleBuilder;
                                                                                                    C8255OooO0o0.OooOO0(HISPj7KHQ7);
                                                                                                    String DxDJysLV5r = HISPj7KHQ7.DxDJysLV5r();
                                                                                                    if (oOOO0O0O.oO00000.Wja3o2vx62.instance == null) {
                                                                                                        oOOO0O0O.oO00000.Wja3o2vx62.instance = new Object();
                                                                                                    }
                                                                                                    oOOO0O0O.oO00000.Wja3o2vx62 HISPj7KHQ72 = oOOO0O0O.oO00000.Wja3o2vx62.instance;
                                                                                                    C8255OooO0o0.OooOO0(HISPj7KHQ72);
                                                                                                    String OooOO0o = C3595DxDJysLV5r.OooOO0o(DxDJysLV5r, HISPj7KHQ72.cWbN6pumKk());
                                                                                                    if (C3595DxDJysLV5r.OooOOO0(OooOO0o)) {
                                                                                                        C9283Oooo oooo = new C9283Oooo();
                                                                                                        oooo.Wja3o2vx62(C6887OooO0oo.o000oOoO(OooOO0o));
                                                                                                        oooo.DxDJysLV5r(Wja3o2vx622);
                                                                                                        oooo.HISPj7KHQ7(new C9258HISPj7KHQ7(new Gson()));
                                                                                                        obj = oooo.eyd3OXAZgV().Wja3o2vx62(oOOO0O0O.oO000.HISPj7KHQ7.class);
                                                                                                    } else {
                                                                                                        obj = null;
                                                                                                    }
                                                                                                    this.viewModel = (FeedbackViewModel) new ViewModelProvider(viewModelStore, new C6338HISPj7KHQ7((oOOO0O0O.oO000.HISPj7KHQ7) obj), (CreationExtras) null, 4, (C8263OyIbF7L6XB) null).get(FeedbackViewModel.class);
                                                                                                    this.mGalleryLauncher = registerForActivityResult(new OyIbF7L6XB(0), new C6351HISPj7KHQ7(this, 0));
                                                                                                    OooOooO();
                                                                                                    C6345HISPj7KHQ7 hISPj7KHQ72 = this.binding;
                                                                                                    if (!(hISPj7KHQ72 == null || (appCompatTextView6 = hISPj7KHQ72.OooO00o) == null)) {
                                                                                                        appCompatTextView6.setText(getResources().getString(R.string.lib_feedback_feedback));
                                                                                                    }
                                                                                                    Intent intent = getIntent();
                                                                                                    String stringExtra = intent.getStringExtra("user_name");
                                                                                                    if (stringExtra == null) {
                                                                                                        stringExtra = "";
                                                                                                    }
                                                                                                    this.userName = stringExtra;
                                                                                                    String stringExtra2 = intent.getStringExtra("user_email");
                                                                                                    if (stringExtra2 == null) {
                                                                                                        stringExtra2 = "";
                                                                                                    }
                                                                                                    this.userEmailId = stringExtra2;
                                                                                                    String stringExtra3 = intent.getStringExtra("user_country");
                                                                                                    if (stringExtra3 == null) {
                                                                                                        stringExtra3 = "";
                                                                                                    }
                                                                                                    this.countryCode = stringExtra3;
                                                                                                    String stringExtra4 = intent.getStringExtra(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING);
                                                                                                    if (stringExtra4 == null) {
                                                                                                        stringExtra4 = "";
                                                                                                    }
                                                                                                    this.appName = stringExtra4;
                                                                                                    String stringExtra5 = intent.getStringExtra(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
                                                                                                    if (stringExtra5 == null) {
                                                                                                        stringExtra5 = "";
                                                                                                    }
                                                                                                    this.appVersion = stringExtra5;
                                                                                                    String stringExtra6 = intent.getStringExtra(ImagesContract.LOCAL);
                                                                                                    if (stringExtra6 == null) {
                                                                                                        stringExtra6 = "";
                                                                                                    }
                                                                                                    this.appLocal = stringExtra6;
                                                                                                    String stringExtra7 = intent.getStringExtra("fcmToken");
                                                                                                    if (stringExtra7 == null) {
                                                                                                        stringExtra7 = "";
                                                                                                    }
                                                                                                    this.fcmToken = stringExtra7;
                                                                                                    this.isForContentRequest = intent.getBooleanExtra("content_request", false);
                                                                                                    this.isWithImages = intent.getBooleanExtra("upload_image", false);
                                                                                                    this.selectedCategoryName = intent.getStringExtra("selected_category_name");
                                                                                                    Bundle bundleExtra = intent.getBundleExtra("images_path");
                                                                                                    if (bundleExtra == null) {
                                                                                                        bundleExtra = new Bundle(0);
                                                                                                    }
                                                                                                    ArrayList<String> arrayList = this.paths;
                                                                                                    ArrayList<String> stringArrayList = bundleExtra.getStringArrayList("images_path");
                                                                                                    if (stringArrayList == null) {
                                                                                                        stringArrayList = new ArrayList<>();
                                                                                                    }
                                                                                                    arrayList.addAll(stringArrayList);
                                                                                                    FeedbackViewModel feedbackViewModel = this.viewModel;
                                                                                                    if (feedbackViewModel != null) {
                                                                                                        feedbackViewModel.OooOO0O(this.userName);
                                                                                                        feedbackViewModel.OooOO0(this.userEmailId);
                                                                                                        feedbackViewModel.OooO0oO(this.countryCode);
                                                                                                        feedbackViewModel.OooO0o(this.appName);
                                                                                                        feedbackViewModel.OooO(this.appLocal);
                                                                                                        feedbackViewModel.OooOO0o(this.appVersion);
                                                                                                        feedbackViewModel.OooO0oo(this.fcmToken);
                                                                                                    }
                                                                                                    C6345HISPj7KHQ7 hISPj7KHQ73 = this.binding;
                                                                                                    if (!(hISPj7KHQ73 == null || (constraintLayout4 = hISPj7KHQ73.OyIbF7L6XB) == null)) {
                                                                                                        constraintLayout4.setVisibility(0);
                                                                                                    }
                                                                                                    FeedbackViewModel feedbackViewModel2 = this.viewModel;
                                                                                                    if (!(feedbackViewModel2 == null || (OooO0Oo = feedbackViewModel2.OooO0Oo()) == null)) {
                                                                                                        OooO0Oo.observe(this, new C6352R7N8DF4OVS(new C6353Wja3o2vx62(this, 5)));
                                                                                                    }
                                                                                                    FeedbackViewModel feedbackViewModel3 = this.viewModel;
                                                                                                    if (!(feedbackViewModel3 == null || (OooO0OO = feedbackViewModel3.OooO0OO()) == null)) {
                                                                                                        OooO0OO.observe(this, new C6352R7N8DF4OVS(new C6353Wja3o2vx62(this, 6)));
                                                                                                    }
                                                                                                    FeedbackViewModel feedbackViewModel4 = this.viewModel;
                                                                                                    if (!(feedbackViewModel4 == null || (Wja3o2vx62 = feedbackViewModel4.Wja3o2vx62()) == null)) {
                                                                                                        Wja3o2vx62.observe(this, new C6352R7N8DF4OVS(new C6353Wja3o2vx62(this, 7)));
                                                                                                    }
                                                                                                    this.mAdapter = new C6362eyd3OXAZgV(this.feedbackCategories, new C6353Wja3o2vx62(this, 3));
                                                                                                    C6345HISPj7KHQ7 hISPj7KHQ74 = this.binding;
                                                                                                    if (!(hISPj7KHQ74 == null || (recyclerView2 = hISPj7KHQ74.cWbN6pumKk) == null)) {
                                                                                                        recyclerView2.setLayoutManager(new GridLayoutManager(2));
                                                                                                        recyclerView2.setAdapter(this.mAdapter);
                                                                                                    }
                                                                                                    C6361cWbN6pumKk cwbn6pumkk = new C6361cWbN6pumKk(this.paths, new C6350DxDJysLV5r(this, 1), new C6353Wja3o2vx62(this, 4));
                                                                                                    this.feedbackPreviewAdapter = cwbn6pumkk;
                                                                                                    C6345HISPj7KHQ7 hISPj7KHQ75 = this.binding;
                                                                                                    if (!(hISPj7KHQ75 == null || (recyclerView = hISPj7KHQ75.BsUTWEAMAI) == null)) {
                                                                                                        recyclerView.setAdapter(cwbn6pumkk);
                                                                                                    }
                                                                                                    if (!this.paths.isEmpty()) {
                                                                                                        if (this.paths.size() != 5) {
                                                                                                            this.paths.add("");
                                                                                                        }
                                                                                                        C6345HISPj7KHQ7 hISPj7KHQ76 = this.binding;
                                                                                                        if (!(hISPj7KHQ76 == null || (constraintLayout3 = hISPj7KHQ76.OooO0OO) == null)) {
                                                                                                            constraintLayout3.setVisibility(8);
                                                                                                        }
                                                                                                        C6345HISPj7KHQ7 hISPj7KHQ77 = this.binding;
                                                                                                        if (!(hISPj7KHQ77 == null || (constraintLayout2 = hISPj7KHQ77.SJowARcXwM) == null)) {
                                                                                                            constraintLayout2.setVisibility(0);
                                                                                                        }
                                                                                                        C6361cWbN6pumKk cwbn6pumkk2 = this.feedbackPreviewAdapter;
                                                                                                        if (cwbn6pumkk2 != null) {
                                                                                                            cwbn6pumkk2.notifyDataSetChanged();
                                                                                                        }
                                                                                                    }
                                                                                                    C6345HISPj7KHQ7 hISPj7KHQ78 = this.binding;
                                                                                                    if (hISPj7KHQ78 != null) {
                                                                                                        AppCompatImageView appCompatImageView4 = hISPj7KHQ78.eyd3OXAZgV;
                                                                                                        if (appCompatImageView4 != null) {
                                                                                                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView4, new C6353Wja3o2vx62(this, 8));
                                                                                                        }
                                                                                                        C6345HISPj7KHQ7 hISPj7KHQ79 = this.binding;
                                                                                                        if (!(hISPj7KHQ79 == null || (appCompatTextView5 = hISPj7KHQ79.OooO0O0) == null)) {
                                                                                                            com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView5, new com.moloco.sdk.acm.db.eyd3OXAZgV(hISPj7KHQ78, 8));
                                                                                                        }
                                                                                                        C9591OooOO0o.SJowARcXwM(getOnBackPressedDispatcher(), (LifecycleOwner) null, new C6353Wja3o2vx62(this, 9), 3);
                                                                                                        AppCompatImageView appCompatImageView5 = hISPj7KHQ78.HISPj7KHQ7;
                                                                                                        C8255OooO0o0.OooOO0o(appCompatImageView5, "backBtn");
                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatImageView5, new C6353Wja3o2vx62(this, 0));
                                                                                                        ConstraintLayout constraintLayout8 = hISPj7KHQ78.OooO0OO;
                                                                                                        C8255OooO0o0.OooOO0o(constraintLayout8, "uploadImage");
                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(constraintLayout8, new C6353Wja3o2vx62(this, 1));
                                                                                                        CustomTextView customTextView3 = hISPj7KHQ78.DxDJysLV5r;
                                                                                                        C8255OooO0o0.OooOO0o(customTextView3, "feedbackCategory");
                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(customTextView3, new C2516DxDJysLV5r(4, this, hISPj7KHQ78));
                                                                                                        AppCompatTextView appCompatTextView10 = hISPj7KHQ78.Wja3o2vx62;
                                                                                                        C8255OooO0o0.OooOO0o(appCompatTextView10, "btnSubmit");
                                                                                                        com.grow.commondata.utils.HISPj7KHQ7.eyd3OXAZgV(appCompatTextView10, new C6353Wja3o2vx62(this, 2));
                                                                                                        CustomEditText customEditText2 = hISPj7KHQ78.OooO0Oo;
                                                                                                        C8255OooO0o0.OooOO0o(customEditText2, "userFeedback");
                                                                                                        customEditText2.addTextChangedListener(new C6349BsUTWEAMAI(this, 0));
                                                                                                    }
                                                                                                    this.mStoragePermissionLauncher = registerForActivityResult(new OyIbF7L6XB(1), new C6351HISPj7KHQ7(this, 1));
                                                                                                    this.appSettingsLauncher = registerForActivityResult(new OyIbF7L6XB(2), new C6351HISPj7KHQ7(this, 2));
                                                                                                    String OooOo0o = C3607eyd3OXAZgV.OooOo0o(R.string.privacy_policy_sub, this);
                                                                                                    String OooOo0o2 = C3607eyd3OXAZgV.OooOo0o(R.string.terms_and_conditions, this);
                                                                                                    String str = C3607eyd3OXAZgV.OooOo0o(R.string.i_agree_to, this) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + OooOo0o + " & " + OooOo0o2;
                                                                                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                                                                                                    int o00000Oo = oOOO0O0O.oO0oOo00.OooOO0.o00000Oo(str, OooOo0o, 0, false, 6);
                                                                                                    int length = OooOo0o.length() + o00000Oo;
                                                                                                    C6354cWbN6pumKk cwbn6pumkk3 = new C6354cWbN6pumKk(this, 0);
                                                                                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(getColor(R.color.feedback_tittle)), o00000Oo, length, 33);
                                                                                                    spannableStringBuilder.setSpan(cwbn6pumkk3, o00000Oo, length, 33);
                                                                                                    spannableStringBuilder.setSpan(new UnderlineSpan(), o00000Oo, length, 33);
                                                                                                    int o00000Oo2 = oOOO0O0O.oO0oOo00.OooOO0.o00000Oo(str, OooOo0o2, 0, false, 6);
                                                                                                    int length2 = OooOo0o2.length() + o00000Oo2;
                                                                                                    C6354cWbN6pumKk cwbn6pumkk4 = new C6354cWbN6pumKk(this, 1);
                                                                                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(getColor(R.color.feedback_tittle)), o00000Oo2, length2, 33);
                                                                                                    spannableStringBuilder.setSpan(cwbn6pumkk4, o00000Oo2, length2, 33);
                                                                                                    spannableStringBuilder.setSpan(new UnderlineSpan(), o00000Oo2, length2, 33);
                                                                                                    C6345HISPj7KHQ7 hISPj7KHQ710 = this.binding;
                                                                                                    if (!(hISPj7KHQ710 == null || (appCompatTextView4 = hISPj7KHQ710.OooO0O0) == null)) {
                                                                                                        appCompatTextView4.setText(spannableStringBuilder);
                                                                                                    }
                                                                                                    C6345HISPj7KHQ7 hISPj7KHQ711 = this.binding;
                                                                                                    if (!(hISPj7KHQ711 == null || (appCompatTextView3 = hISPj7KHQ711.OooO0O0) == null)) {
                                                                                                        appCompatTextView3.setMovementMethod(LinkMovementMethod.getInstance());
                                                                                                    }
                                                                                                    C6345HISPj7KHQ7 hISPj7KHQ712 = this.binding;
                                                                                                    if (!(hISPj7KHQ712 == null || (appCompatTextView2 = hISPj7KHQ712.OooO0O0) == null)) {
                                                                                                        appCompatTextView2.setHighlightColor(0);
                                                                                                    }
                                                                                                    C6345HISPj7KHQ7 hISPj7KHQ713 = this.binding;
                                                                                                    if (!(hISPj7KHQ713 == null || (appCompatTextView = hISPj7KHQ713.OooO0O0) == null)) {
                                                                                                        appCompatTextView.setLongClickable(false);
                                                                                                    }
                                                                                                    C6345HISPj7KHQ7 hISPj7KHQ714 = this.binding;
                                                                                                    if (!(hISPj7KHQ714 == null || (appCompatImageView = hISPj7KHQ714.eyd3OXAZgV) == null)) {
                                                                                                        appCompatImageView.setSelected(this.isPrivacyPolicyChecked);
                                                                                                    }
                                                                                                    OooOooo();
                                                                                                    if (HISPj7KHQ7.OyIbF7L6XB(this)) {
                                                                                                        C6345HISPj7KHQ7 hISPj7KHQ715 = this.binding;
                                                                                                        if (!(hISPj7KHQ715 == null || (constraintLayout = hISPj7KHQ715.OyIbF7L6XB) == null)) {
                                                                                                            constraintLayout.setVisibility(0);
                                                                                                        }
                                                                                                        FeedbackViewModel feedbackViewModel5 = this.viewModel;
                                                                                                        if (feedbackViewModel5 != null) {
                                                                                                            feedbackViewModel5.OooO00o(this);
                                                                                                            return;
                                                                                                        }
                                                                                                        return;
                                                                                                    }
                                                                                                    OooOoO0();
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
        DxDJysLV5r dxDJysLV5r = this.mGalleryLauncher;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.eyd3OXAZgV();
        }
        this.mGalleryLauncher = null;
        DxDJysLV5r dxDJysLV5r2 = this.mStoragePermissionLauncher;
        if (dxDJysLV5r2 != null) {
            dxDJysLV5r2.eyd3OXAZgV();
        }
        this.mStoragePermissionLauncher = null;
        DxDJysLV5r dxDJysLV5r3 = this.appSettingsLauncher;
        if (dxDJysLV5r3 != null) {
            dxDJysLV5r3.eyd3OXAZgV();
        }
        this.appSettingsLauncher = null;
        this.mAdapter = null;
        this.feedbackPreviewAdapter = null;
        this.exitDialog = null;
        this.viewModel = null;
        this.binding = null;
    }
}
