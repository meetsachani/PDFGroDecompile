package com.mbridge.msdk.dycreator.wrapper;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.dycreator.engine.b;
import com.mbridge.msdk.dycreator.error.a;
import com.mbridge.msdk.dycreator.utils.f;
import com.mbridge.msdk.dycreator.viewmodel.BaseViewModel;
import com.mbridge.msdk.dycreator.viewmodel.MBCommonViewVModel;
import com.mbridge.msdk.dycreator.viewmodel.MBRewardViewVModel;
import com.mbridge.msdk.dycreator.viewmodel.MBSplashViewVModel;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.o0;
import java.io.File;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class DynamicViewCreator {
    private static volatile DynamicViewCreator a = null;

    /* renamed from: b  reason: collision with root package name */
    private static int f5519b = -201;

    /* renamed from: com.mbridge.msdk.dycreator.wrapper.DynamicViewCreator$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.mbridge.msdk.dycreator.wrapper.DyAdType[] r0 = com.mbridge.msdk.dycreator.wrapper.DyAdType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.mbridge.msdk.dycreator.wrapper.DyAdType r1 = com.mbridge.msdk.dycreator.wrapper.DyAdType.SPLASH     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.mbridge.msdk.dycreator.wrapper.DyAdType r1 = com.mbridge.msdk.dycreator.wrapper.DyAdType.REWARD     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.dycreator.wrapper.DynamicViewCreator.AnonymousClass1.<clinit>():void");
        }
    }

    private DynamicViewCreator() {
        b.a().a(c.m().d());
    }

    private View a(Context context, DyOption dyOption) {
        List<String> fileDirs;
        ViewGroup viewGroup = null;
        if (dyOption == null || (fileDirs = dyOption.getFileDirs()) == null) {
            return null;
        }
        int i = 0;
        while (i < fileDirs.size()) {
            try {
                if (!TextUtils.isEmpty(fileDirs.get(i))) {
                    if (i == 0) {
                        viewGroup = (ViewGroup) f.a(context).a(fileDirs.get(i));
                    } else {
                        a(context, viewGroup, fileDirs.get(i));
                    }
                }
                i++;
            } catch (Exception e) {
                o0.b("DynamicViewCreator", e.getMessage());
            }
        }
        return viewGroup;
    }

    public static DynamicViewCreator getInstance() {
        if (a == null) {
            synchronized (DynamicViewCreator.class) {
                try {
                    if (a == null) {
                        a = new DynamicViewCreator();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public void createDynamicView(DyOption dyOption, DynamicViewBackListener dynamicViewBackListener) {
        BaseViewModel baseViewModel;
        BaseViewModel mBSplashViewVModel;
        if (dyOption == null) {
            dynamicViewBackListener.viewCreateFail(new a(com.mbridge.msdk.dycreator.error.b.NOT_FOUND_DYNAMIC_OPTION));
        } else if (dynamicViewBackListener != null) {
            Context d = c.m().d();
            if (d == null) {
                dynamicViewBackListener.viewCreateFail(new a(com.mbridge.msdk.dycreator.error.b.NOT_FOUND_CONTEXT));
            } else if (a(dyOption, dynamicViewBackListener, new String[0])) {
                try {
                    View a2 = a(d, dyOption);
                    if (a2 == null) {
                        dynamicViewBackListener.viewCreateFail(new a(com.mbridge.msdk.dycreator.error.b.FILE_CREATE_VIEW_FILE));
                        return;
                    }
                    int i = AnonymousClass1.a[dyOption.getDyAdType().ordinal()];
                    if (i == 1) {
                        mBSplashViewVModel = new MBSplashViewVModel(dyOption);
                    } else if (i != 2) {
                        baseViewModel = new MBCommonViewVModel();
                        baseViewModel.setDynamicViewBackListener(dynamicViewBackListener);
                        com.mbridge.msdk.dycreator.binding.b.a().a(baseViewModel);
                        baseViewModel.setModelDataAndBind();
                        dynamicViewBackListener.viewCreatedSuccess(a2);
                    } else {
                        mBSplashViewVModel = new MBRewardViewVModel(dyOption);
                    }
                    baseViewModel = mBSplashViewVModel;
                    baseViewModel.setDynamicViewBackListener(dynamicViewBackListener);
                    com.mbridge.msdk.dycreator.binding.b.a().a(baseViewModel);
                    baseViewModel.setModelDataAndBind();
                    dynamicViewBackListener.viewCreatedSuccess(a2);
                } catch (Exception e) {
                    o0.b("DynamicViewCreator", e.getMessage());
                    dynamicViewBackListener.viewCreateFail(new a(f5519b, e.getMessage()));
                }
            }
        }
    }

    private void a(Context context, ViewGroup viewGroup, String str) {
        if (context != null && viewGroup != null && !TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("folder_dir");
                if (!TextUtils.isEmpty(string)) {
                    JSONArray jSONArray = new JSONArray(jSONObject.optString("ext_template"));
                    if (jSONArray.length() != 0) {
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                            if (jSONObject2 != null) {
                                View a2 = f.a(context).a(string + File.separator + jSONObject2.optString("name"));
                                if (a2 != null) {
                                    JSONObject jSONObject3 = jSONObject2.getJSONObject(TtmlNode.TAG_LAYOUT);
                                    if (jSONObject3 != null) {
                                        a(context, viewGroup, a2, jSONObject3);
                                    } else {
                                        viewGroup.addView(a2, 3);
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                o0.b("DynamicViewCreator", e.getMessage());
            }
        }
    }

    public View createDynamicView(DyOption dyOption) {
        Context d;
        if (dyOption == null || (d = c.m().d()) == null) {
            return null;
        }
        return a(d, dyOption);
    }

    /* JADX WARNING: type inference failed for: r5v6, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(android.content.Context r5, android.view.ViewGroup r6, android.view.View r7, org.json.JSONObject r8) {
        /*
            r4 = this;
            java.lang.String r0 = ""
            if (r5 == 0) goto L_0x0091
            if (r6 == 0) goto L_0x0091
            if (r7 == 0) goto L_0x0091
            if (r8 != 0) goto L_0x000c
            goto L_0x0091
        L_0x000c:
            java.lang.String r1 = "parent_id"
            java.lang.String r1 = r8.optString(r1)     // Catch:{ Exception -> 0x0024 }
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x0024 }
            if (r2 != 0) goto L_0x0026
            com.mbridge.msdk.dycreator.utils.f r5 = com.mbridge.msdk.dycreator.utils.f.a((android.content.Context) r5)     // Catch:{ Exception -> 0x0024 }
            android.view.View r5 = r5.a(r6, r1)     // Catch:{ Exception -> 0x0024 }
            r6 = r5
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6     // Catch:{ Exception -> 0x0024 }
            goto L_0x0026
        L_0x0024:
            r5 = move-exception
            goto L_0x0088
        L_0x0026:
            android.view.ViewGroup$LayoutParams r5 = r6.getLayoutParams()     // Catch:{ Exception -> 0x0024 }
            android.widget.RelativeLayout$LayoutParams r5 = (android.widget.RelativeLayout.LayoutParams) r5     // Catch:{ Exception -> 0x0024 }
            if (r5 != 0) goto L_0x002f
            return
        L_0x002f:
            java.lang.String r1 = "below"
            java.lang.String r1 = r8.optString(r1, r0)     // Catch:{ Exception -> 0x0024 }
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x0024 }
            if (r2 != 0) goto L_0x0043
            int r1 = r1.hashCode()     // Catch:{ Exception -> 0x0024 }
            r2 = 3
            r5.addRule(r2, r1)     // Catch:{ Exception -> 0x0024 }
        L_0x0043:
            java.lang.String r1 = "left_of"
            java.lang.String r1 = r8.optString(r1, r0)     // Catch:{ Exception -> 0x0024 }
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x0024 }
            if (r2 != 0) goto L_0x0057
            int r1 = r1.hashCode()     // Catch:{ Exception -> 0x0024 }
            r2 = 0
            r5.addRule(r2, r1)     // Catch:{ Exception -> 0x0024 }
        L_0x0057:
            java.lang.String r1 = "right_of"
            java.lang.String r0 = r8.optString(r1, r0)     // Catch:{ Exception -> 0x0024 }
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x0024 }
            if (r1 != 0) goto L_0x006b
            int r0 = r0.hashCode()     // Catch:{ Exception -> 0x0024 }
            r1 = 1
            r5.addRule(r1, r0)     // Catch:{ Exception -> 0x0024 }
        L_0x006b:
            java.lang.String r0 = "index"
            r1 = -2
            int r0 = r8.optInt(r0, r1)     // Catch:{ Exception -> 0x0024 }
            java.lang.String r2 = "visibility"
            r3 = -1
            int r8 = r8.optInt(r2, r3)     // Catch:{ Exception -> 0x0024 }
            if (r8 == r3) goto L_0x007e
            r7.setVisibility(r8)     // Catch:{ Exception -> 0x0024 }
        L_0x007e:
            if (r0 == r1) goto L_0x0084
            r6.addView(r7, r0, r5)     // Catch:{ Exception -> 0x0024 }
            goto L_0x0091
        L_0x0084:
            r6.addView(r7, r5)     // Catch:{ Exception -> 0x0024 }
            goto L_0x0091
        L_0x0088:
            java.lang.String r5 = r5.getMessage()
            java.lang.String r6 = "DynamicViewCreator"
            com.mbridge.msdk.foundation.tools.o0.b(r6, r5)
        L_0x0091:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.dycreator.wrapper.DynamicViewCreator.a(android.content.Context, android.view.ViewGroup, android.view.View, org.json.JSONObject):void");
    }

    private boolean a(DyOption dyOption, DynamicViewBackListener dynamicViewBackListener, String... strArr) {
        boolean z = true;
        if (dyOption != null) {
            if (dyOption.getCampaignEx() == null) {
                dynamicViewBackListener.viewCreateFail(new a(com.mbridge.msdk.dycreator.error.b.NOT_FOUND_CAMPAIGN));
                z = false;
            }
            if (dyOption.getFile() == null && dyOption.getFileDirs() != null) {
                dynamicViewBackListener.viewCreateFail(new a(com.mbridge.msdk.dycreator.error.b.BIND_DATA_FILE_OR_DIR));
                z = false;
            }
            if (strArr != null && strArr.length > 0) {
                for (String isEmpty : strArr) {
                    if (TextUtils.isEmpty(isEmpty)) {
                        z = false;
                    }
                }
            }
        }
        return z;
    }
}
