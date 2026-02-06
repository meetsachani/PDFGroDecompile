package com.grow.common.utilities.feedback.presentation.feedback.viewmodel;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackCategoryResponse;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.viewmodel.BaseViewModel;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO000.HISPj7KHQ7;
import oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7;
import oOOO0O0O.oO0Ooooo.C8060BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FeedbackViewModel extends BaseViewModel {
    /* access modifiers changed from: private */
    @NotNull
    public final MutableLiveData<String> _feedbackCategoryErrorResponse;
    /* access modifiers changed from: private */
    @NotNull
    public final MutableLiveData<FeedbackCategoryResponse> _feedbackCategoryResponse;
    /* access modifiers changed from: private */
    @Nullable
    public final HISPj7KHQ7 apiServices;
    @NotNull
    private String appName = "";
    @NotNull
    private String countryCode = "";
    @NotNull
    private final LiveData<String> feedbackCategoryErrorResponse;
    @NotNull
    private final LiveData<FeedbackCategoryResponse> feedbackCategoryResponse;
    @NotNull
    private String firebaseToken = "";
    @NotNull
    private String locale = "";
    @NotNull
    private String userEmailId = "";
    @NotNull
    private String userName = "";
    @NotNull
    private String version = "";

    public FeedbackViewModel(HISPj7KHQ7 hISPj7KHQ7) {
        this.apiServices = hISPj7KHQ7;
        MutableLiveData<FeedbackCategoryResponse> mutableLiveData = new MutableLiveData<>();
        this._feedbackCategoryResponse = mutableLiveData;
        this.feedbackCategoryResponse = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this._feedbackCategoryErrorResponse = mutableLiveData2;
        this.feedbackCategoryErrorResponse = mutableLiveData2;
    }

    public static HashMap OyIbF7L6XB(Context context) {
        HashMap hashMap = new HashMap();
        hashMap.put("appVersion", C8060BsUTWEAMAI.HISPj7KHQ7(Wja3o2vx62.OooOo0(context)));
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        hashMap.put("versionCode", C8060BsUTWEAMAI.HISPj7KHQ7(String.valueOf(((Number) C7893HISPj7KHQ7.Wja3o2vx62(0, C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_application_version_code, context))).intValue())));
        hashMap.put("deviceId", C8060BsUTWEAMAI.HISPj7KHQ7(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.BsUTWEAMAI(context)));
        hashMap.put("country", C8060BsUTWEAMAI.HISPj7KHQ7(C3595DxDJysLV5r.OooOO0o(Wja3o2vx62.OooOooo(context), "in")));
        hashMap.put("fcmToken", C8060BsUTWEAMAI.HISPj7KHQ7(PreferenceHolder.INSTANCE.getPreferenceFcmToken(context)));
        hashMap.put("sdkVersion", C8060BsUTWEAMAI.HISPj7KHQ7(String.valueOf(Build.VERSION.SDK_INT)));
        String str = Build.VERSION.RELEASE;
        C8255OooO0o0.OooOO0o(str, "RELEASE");
        hashMap.put("deviceVersion", C8060BsUTWEAMAI.HISPj7KHQ7(str));
        hashMap.put("deviceName", C8060BsUTWEAMAI.HISPj7KHQ7(C6676OooO0o.OooooO0()));
        return hashMap;
    }

    public static final String cWbN6pumKk(FeedbackViewModel feedbackViewModel, Context context) {
        feedbackViewModel.getClass();
        try {
            InputStream open = context.getAssets().open("default_feedback.json");
            C8255OooO0o0.OooOO0o(open, "open(...)");
            byte[] bArr = new byte[open.available()];
            open.read(bArr);
            open.close();
            Charset charset = StandardCharsets.UTF_8;
            C8255OooO0o0.OooOO0o(charset, "UTF_8");
            return new String(bArr, charset);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void OooO(String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.locale = str;
    }

    public final void OooO00o(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        if (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(activity)) {
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.BsUTWEAMAI(), (C9869SJowARcXwM) null, (CoroutineStart) null, new FeedbackViewModel$getFeedbackCategory$1(this, activity, (C9872eyd3OXAZgV<? super FeedbackViewModel$getFeedbackCategory$1>) null), 3);
        } else {
            this._feedbackCategoryErrorResponse.postValue(C3607eyd3OXAZgV.OooOo0o(R.string.error_network_connection, activity));
        }
    }

    public final LiveData OooO0OO() {
        return this.feedbackCategoryErrorResponse;
    }

    public final LiveData OooO0Oo() {
        return this.feedbackCategoryResponse;
    }

    public final void OooO0o(String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.appName = str;
    }

    public final void OooO0o0(Context context, Intent intent) {
        C8255OooO0o0.OooOOO0(context, "mContext");
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this, (C9869SJowARcXwM) null, (CoroutineStart) null, new FeedbackViewModel$getLocalFeedBackData$1(intent, this, context, (C9872eyd3OXAZgV<? super FeedbackViewModel$getLocalFeedBackData$1>) null), 3);
    }

    public final void OooO0oO(String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.countryCode = str;
    }

    public final void OooO0oo(String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.firebaseToken = str;
    }

    public final void OooOO0(String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.userEmailId = str;
    }

    public final void OooOO0O(String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.userName = str;
    }

    public final void OooOO0o(String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.version = str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v17, resolved type: kotlin.jvm.functions.Function2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v17, resolved type: android.app.Activity} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v21, resolved type: android.app.Activity} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v28, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v30, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v31, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v32, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v32, resolved type: kotlin.jvm.functions.Function2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v33, resolved type: kotlin.jvm.functions.Function2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v34, resolved type: long} */
    /* JADX WARNING: type inference failed for: r8v0 */
    /* JADX WARNING: type inference failed for: r8v12 */
    /* JADX WARNING: type inference failed for: r8v23 */
    /* JADX WARNING: type inference failed for: r2v30 */
    /* JADX WARNING: type inference failed for: r8v26 */
    /* JADX WARNING: type inference failed for: r8v27 */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0068, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0069, code lost:
        r5 = r6;
        r10 = r10;
        r8 = r8;
        r2 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x013b, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x013c, code lost:
        r8 = r2;
        r5 = r6;
        r16 = r10;
        r10 = r3;
        r2 = r16;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:19:0x0063, B:43:0x0114] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x014e A[Catch:{ all -> 0x013b, all -> 0x0068 }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x015c A[Catch:{ all -> 0x013b, all -> 0x0068 }] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x017c A[Catch:{ all -> 0x017a }] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0193  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01b6  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object SJowARcXwM(android.app.Activity r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.util.ArrayList r23, com.grow.common.utilities.feedback.presentation.feedback.view.activity.HISPj7KHQ7 r24, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r25) {
        /*
            r18 = this;
            r1 = r18
            r2 = r19
            r3 = r24
            r0 = r25
            boolean r4 = r0 instanceof com.grow.common.utilities.feedback.presentation.feedback.viewmodel.FeedbackViewModel$addFeedbackData$1
            if (r4 == 0) goto L_0x001b
            r4 = r0
            com.grow.common.utilities.feedback.presentation.feedback.viewmodel.FeedbackViewModel$addFeedbackData$1 r4 = (com.grow.common.utilities.feedback.presentation.feedback.viewmodel.FeedbackViewModel$addFeedbackData$1) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L_0x001b
            int r5 = r5 - r6
            r4.label = r5
            goto L_0x0020
        L_0x001b:
            com.grow.common.utilities.feedback.presentation.feedback.viewmodel.FeedbackViewModel$addFeedbackData$1 r4 = new com.grow.common.utilities.feedback.presentation.feedback.viewmodel.FeedbackViewModel$addFeedbackData$1
            r4.<init>(r1, r0)
        L_0x0020:
            java.lang.Object r0 = r4.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r5 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r6 = r4.label
            r7 = 2
            r8 = 1
            r9 = 0
            if (r6 == 0) goto L_0x006c
            if (r6 == r8) goto L_0x0051
            if (r6 != r7) goto L_0x0049
            long r2 = r4.J$0
            java.lang.Object r5 = r4.L$2
            java.util.HashMap r5 = (java.util.HashMap) r5
            java.lang.Object r6 = r4.L$1
            android.app.Activity r6 = (android.app.Activity) r6
            java.lang.Object r4 = r4.L$0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0044 }
            r10 = r4
            r8 = r6
            goto L_0x0176
        L_0x0044:
            r0 = move-exception
            r10 = r4
            r8 = r6
            goto L_0x0183
        L_0x0049:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0051:
            long r2 = r4.J$0
            java.lang.Object r6 = r4.L$3
            java.util.HashMap r6 = (java.util.HashMap) r6
            java.lang.Object r8 = r4.L$2
            android.app.Activity r8 = (android.app.Activity) r8
            java.lang.Object r10 = r4.L$1
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            java.lang.Object r11 = r4.L$0
            com.grow.common.utilities.feedback.presentation.feedback.viewmodel.FeedbackViewModel r11 = (com.grow.common.utilities.feedback.presentation.feedback.viewmodel.FeedbackViewModel) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0068 }
            goto L_0x0138
        L_0x0068:
            r0 = move-exception
            r5 = r6
            goto L_0x0183
        L_0x006c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            boolean r0 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OyIbF7L6XB(r19)
            if (r0 == 0) goto L_0x01cd
            java.util.HashMap r6 = OyIbF7L6XB(r19)
            r0 = 2131952032(0x7f1301a0, float:1.9540495E38)
            java.lang.String r0 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r0, r2)
            okhttp3.RequestBody r10 = oOOO0O0O.oO0Ooooo.C8060BsUTWEAMAI.HISPj7KHQ7(r22)
            r6.put(r0, r10)
            r0 = 2131952028(0x7f13019c, float:1.9540487E38)
            java.lang.String r0 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r0, r2)
            okhttp3.RequestBody r10 = oOOO0O0O.oO0Ooooo.C8060BsUTWEAMAI.HISPj7KHQ7(r20)
            r6.put(r0, r10)
            boolean r0 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOOO0(r21)
            if (r0 == 0) goto L_0x00a9
            r0 = 2131952033(0x7f1301a1, float:1.9540497E38)
            java.lang.String r0 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r0, r2)
            okhttp3.RequestBody r10 = oOOO0O0O.oO0Ooooo.C8060BsUTWEAMAI.HISPj7KHQ7(r21)
            r6.put(r0, r10)
        L_0x00a9:
            boolean r0 = r23.isEmpty()
            r0 = r0 ^ r8
            if (r0 == 0) goto L_0x010d
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r11 = r23.iterator()
        L_0x00be:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x00d5
            java.lang.Object r12 = r11.next()
            r13 = r12
            java.lang.String r13 = (java.lang.String) r13
            boolean r13 = oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooOOO0(r13)
            if (r13 == 0) goto L_0x00be
            r10.add(r12)
            goto L_0x00be
        L_0x00d5:
            java.util.Iterator r10 = r10.iterator()
        L_0x00d9:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x010e
            java.lang.Object r11 = r10.next()
            java.lang.String r11 = (java.lang.String) r11
            r12 = 2131952031(0x7f13019f, float:1.9540493E38)
            java.lang.String r12 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r12, r2)
            java.io.File r13 = new java.io.File
            r13.<init>(r11)
            okhttp3.RequestBody$Companion r11 = okhttp3.RequestBody.Companion
            okhttp3.MediaType$Companion r14 = okhttp3.MediaType.Companion
            java.lang.String r15 = "image/*"
            okhttp3.MediaType r14 = r14.parse(r15)
            okhttp3.RequestBody r11 = r11.create((java.io.File) r13, (okhttp3.MediaType) r14)
            okhttp3.MultipartBody$Part$Companion r14 = okhttp3.MultipartBody.Part.Companion
            java.lang.String r13 = r13.getName()
            okhttp3.MultipartBody$Part r11 = r14.createFormData(r12, r13, r11)
            r0.add(r11)
            goto L_0x00d9
        L_0x010d:
            r0 = r9
        L_0x010e:
            long r10 = java.lang.System.nanoTime()
            if (r0 == 0) goto L_0x0151
            oOOO0O0O.oO000.HISPj7KHQ7 r12 = r1.apiServices     // Catch:{ all -> 0x013b }
            if (r12 == 0) goto L_0x0144
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder r13 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder.INSTANCE     // Catch:{ all -> 0x013b }
            java.lang.String r13 = r13.getSelectedAppLanguageCode(r2)     // Catch:{ all -> 0x013b }
            r4.L$0 = r1     // Catch:{ all -> 0x013b }
            r4.L$1 = r3     // Catch:{ all -> 0x013b }
            r4.L$2 = r2     // Catch:{ all -> 0x013b }
            r4.L$3 = r6     // Catch:{ all -> 0x013b }
            r4.J$0 = r10     // Catch:{ all -> 0x013b }
            r4.label = r8     // Catch:{ all -> 0x013b }
            java.lang.Object r0 = r12.DxDJysLV5r(r13, r0, r6, r4)     // Catch:{ all -> 0x013b }
            if (r0 != r5) goto L_0x0131
            return r5
        L_0x0131:
            r8 = r2
            r16 = r10
            r11 = r1
            r10 = r3
            r2 = r16
        L_0x0138:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackResponse r0 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackResponse) r0     // Catch:{ all -> 0x0068 }
            goto L_0x014c
        L_0x013b:
            r0 = move-exception
            r8 = r2
            r5 = r6
            r16 = r10
            r10 = r3
            r2 = r16
            goto L_0x0183
        L_0x0144:
            r8 = r2
            r0 = r9
            r16 = r10
            r11 = r1
            r10 = r3
            r2 = r16
        L_0x014c:
            if (r0 != 0) goto L_0x014f
            goto L_0x0158
        L_0x014f:
            r5 = r6
            goto L_0x017e
        L_0x0151:
            r8 = r2
            r16 = r10
            r11 = r1
            r10 = r3
            r2 = r16
        L_0x0158:
            oOOO0O0O.oO000.HISPj7KHQ7 r0 = r11.apiServices     // Catch:{ all -> 0x0068 }
            if (r0 == 0) goto L_0x017c
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder r11 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder.INSTANCE     // Catch:{ all -> 0x0068 }
            java.lang.String r11 = r11.getSelectedAppLanguageCode(r8)     // Catch:{ all -> 0x0068 }
            r4.L$0 = r10     // Catch:{ all -> 0x0068 }
            r4.L$1 = r8     // Catch:{ all -> 0x0068 }
            r4.L$2 = r6     // Catch:{ all -> 0x0068 }
            r4.L$3 = r9     // Catch:{ all -> 0x0068 }
            r4.J$0 = r2     // Catch:{ all -> 0x0068 }
            r4.label = r7     // Catch:{ all -> 0x0068 }
            java.lang.Object r0 = r0.HISPj7KHQ7(r11, r6, r4)     // Catch:{ all -> 0x0068 }
            if (r0 != r5) goto L_0x0175
            return r5
        L_0x0175:
            r5 = r6
        L_0x0176:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackResponse r0 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackResponse) r0     // Catch:{ all -> 0x017a }
            r6 = r5
            goto L_0x014f
        L_0x017a:
            r0 = move-exception
            goto L_0x0183
        L_0x017c:
            r0 = r9
            goto L_0x014f
        L_0x017e:
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)     // Catch:{ all -> 0x017a }
            goto L_0x018b
        L_0x0183:
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
        L_0x018b:
            java.lang.Throwable r4 = kotlin.Result.m4394exceptionOrNullimpl(r0)
            java.lang.String r6 = ""
            if (r4 != 0) goto L_0x01b6
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackResponse r0 = (com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.FeedbackResponse) r0
            r5.clear()
            if (r0 == 0) goto L_0x019e
            java.lang.Boolean r9 = r0.getStatus()
        L_0x019e:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r9, r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L_0x01b2
            java.lang.String r0 = r0.getMessage()
            if (r0 != 0) goto L_0x01b1
            goto L_0x01b2
        L_0x01b1:
            r6 = r0
        L_0x01b2:
            r10.invoke(r2, r6)
            goto L_0x01e2
        L_0x01b6:
            r5.clear()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.String r5 = r4.getMessage()
            if (r5 != 0) goto L_0x01c2
            goto L_0x01c3
        L_0x01c2:
            r6 = r5
        L_0x01c3:
            r10.invoke(r0, r6)
            r0 = 2131951754(0x7f13008a, float:1.9539931E38)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0O0(r8, r0, r2, r4)
            goto L_0x01e2
        L_0x01cd:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            android.content.res.Resources r2 = r19.getResources()
            r4 = 2131952607(0x7f1303df, float:1.9541662E38)
            java.lang.String r2 = r2.getString(r4)
            java.lang.String r4 = "getString(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r4)
            r3.invoke(r0, r2)
        L_0x01e2:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.feedback.presentation.feedback.viewmodel.FeedbackViewModel.SJowARcXwM(android.app.Activity, java.lang.String, java.lang.String, java.lang.String, java.util.ArrayList, com.grow.common.utilities.feedback.presentation.feedback.view.activity.HISPj7KHQ7, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
