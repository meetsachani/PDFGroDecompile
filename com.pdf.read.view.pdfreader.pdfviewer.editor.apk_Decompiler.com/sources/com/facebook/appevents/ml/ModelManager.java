package com.facebook.appevents.ml;

import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.Wja3o2vx62;
import com.facebook.appevents.integrity.IntegrityManager;
import com.facebook.appevents.internal.FileDownloadTask;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.o00O00o.C1955R7N8DF4OVS;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import oOOO0O0O.oO0oOOoO.C8304cWbN6pumKk;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class ModelManager {
    @NotNull
    private static final String ASSET_URI_KEY = "asset_uri";
    @NotNull
    private static final String CACHE_KEY_MODELS = "models";
    @NotNull
    private static final String CACHE_KEY_REQUEST_TIMESTAMP = "model_request_timestamp";
    @NotNull
    public static final ModelManager INSTANCE = new Object();
    @NotNull
    private static final String MODEL_ASSERT_STORE = "com.facebook.internal.MODEL_STORE";
    public static final int MODEL_REQUEST_INTERVAL_MILLISECONDS = 259200000;
    @NotNull
    private static final List<String> MTML_INTEGRITY_DETECT_PREDICTION = OooOO0O.o00Ooo("none", IntegrityManager.INTEGRITY_TYPE_ADDRESS, IntegrityManager.INTEGRITY_TYPE_HEALTH);
    @NotNull
    private static final List<String> MTML_SUGGESTED_EVENTS_PREDICTION = OooOO0O.o00Ooo("other", AppEventsConstants.EVENT_NAME_COMPLETED_REGISTRATION, AppEventsConstants.EVENT_NAME_ADDED_TO_CART, AppEventsConstants.EVENT_NAME_PURCHASED, AppEventsConstants.EVENT_NAME_INITIATED_CHECKOUT);
    @NotNull
    private static final String MTML_USE_CASE = "MTML";
    @NotNull
    private static final String RULES_URI_KEY = "rules_uri";
    @NotNull
    private static final String THRESHOLD_KEY = "thresholds";
    @NotNull
    private static final String USE_CASE_KEY = "use_case";
    @NotNull
    private static final String VERSION_ID_KEY = "version_id";
    @NotNull
    private static final Map<String, TaskHandler> taskHandlers = new ConcurrentHashMap();

    public enum Task {
        MTML_INTEGRITY_DETECT,
        MTML_APP_EVENT_PREDICTION;

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            static {
                /*
                    com.facebook.appevents.ml.ModelManager$Task[] r0 = com.facebook.appevents.ml.ModelManager.Task.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.facebook.appevents.ml.ModelManager$Task r1 = com.facebook.appevents.ml.ModelManager.Task.MTML_INTEGRITY_DETECT     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    com.facebook.appevents.ml.ModelManager$Task r1 = com.facebook.appevents.ml.ModelManager.Task.MTML_APP_EVENT_PREDICTION     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    $EnumSwitchMapping$0 = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.ml.ModelManager.Task.WhenMappings.<clinit>():void");
            }
        }

        @NotNull
        public final String toKey() {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return "integrity_detect";
            }
            if (i == 2) {
                return "app_event_pred";
            }
            throw new NoWhenBranchMatchedException();
        }

        @NotNull
        public final String toUseCase() {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return "MTML_INTEGRITY_DETECT";
            }
            if (i == 2) {
                return "MTML_APP_EVENT_PRED";
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public static final class TaskHandler {
        @NotNull
        public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
        @NotNull
        private String assetUri;
        @Nullable
        private Model model;
        /* access modifiers changed from: private */
        @Nullable
        public Runnable onPostExecute;
        @Nullable
        private File ruleFile;
        @Nullable
        private String ruleUri;
        @Nullable
        private float[] thresholds;
        @NotNull
        private String useCase;
        private int versionId;

        public static final class Companion {
            public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            }

            public static void HISPj7KHQ7(String str, String str2, FileDownloadTask.Callback callback) {
                File file = new File(Utils.getMlDir(), str2);
                if (str == null || file.exists()) {
                    callback.onComplete(file);
                } else {
                    new FileDownloadTask(str, file, callback).execute(new String[0]);
                }
            }

            @Nullable
            public final TaskHandler build(@Nullable JSONObject jSONObject) {
                if (jSONObject == null) {
                    return null;
                }
                try {
                    String string = jSONObject.getString(ModelManager.USE_CASE_KEY);
                    String string2 = jSONObject.getString(ModelManager.ASSET_URI_KEY);
                    String optString = jSONObject.optString(ModelManager.RULES_URI_KEY, (String) null);
                    int i = jSONObject.getInt(ModelManager.VERSION_ID_KEY);
                    float[] access$parseJsonArray = ModelManager.access$parseJsonArray(ModelManager.INSTANCE, jSONObject.getJSONArray(ModelManager.THRESHOLD_KEY));
                    C8255OooO0o0.OooOO0o(string, "useCase");
                    C8255OooO0o0.OooOO0o(string2, "assetUri");
                    return new TaskHandler(string, string2, optString, i, access$parseJsonArray);
                } catch (Exception unused) {
                    return null;
                }
            }

            public final void execute(@NotNull TaskHandler taskHandler) {
                C8255OooO0o0.OooOOO0(taskHandler, "handler");
                execute(taskHandler, C8368OooOo0o.Oooo0o0(taskHandler));
            }

            public final void execute(@NotNull TaskHandler taskHandler, @NotNull List<TaskHandler> list) {
                File[] listFiles;
                C8255OooO0o0.OooOOO0(taskHandler, "master");
                C8255OooO0o0.OooOOO0(list, "slaves");
                String useCase = taskHandler.getUseCase();
                int versionId = taskHandler.getVersionId();
                File mlDir = Utils.getMlDir();
                if (!(mlDir == null || (listFiles = mlDir.listFiles()) == null || listFiles.length == 0)) {
                    String str = useCase + '_' + versionId;
                    for (File file : listFiles) {
                        String name = file.getName();
                        C8255OooO0o0.OooOO0o(name, "name");
                        if (C8337OooOOo0.o0ooOOo(name, useCase, false) && !C8337OooOOo0.o0ooOOo(name, str, false)) {
                            file.delete();
                        }
                    }
                }
                HISPj7KHQ7(taskHandler.getAssetUri(), taskHandler.getUseCase() + '_' + taskHandler.getVersionId(), new C1955R7N8DF4OVS(list, 2));
            }
        }

        public TaskHandler(@NotNull String str, @NotNull String str2, @Nullable String str3, int i, @Nullable float[] fArr) {
            C8255OooO0o0.OooOOO0(str, "useCase");
            C8255OooO0o0.OooOOO0(str2, "assetUri");
            this.useCase = str;
            this.assetUri = str2;
            this.ruleUri = str3;
            this.versionId = i;
            this.thresholds = fArr;
        }

        @NotNull
        public final String getAssetUri() {
            return this.assetUri;
        }

        @Nullable
        public final Model getModel() {
            return this.model;
        }

        @Nullable
        public final File getRuleFile() {
            return this.ruleFile;
        }

        @Nullable
        public final String getRuleUri() {
            return this.ruleUri;
        }

        @Nullable
        public final float[] getThresholds() {
            return this.thresholds;
        }

        @NotNull
        public final String getUseCase() {
            return this.useCase;
        }

        public final int getVersionId() {
            return this.versionId;
        }

        public final void setAssetUri(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "<set-?>");
            this.assetUri = str;
        }

        public final void setModel(@Nullable Model model2) {
            this.model = model2;
        }

        @NotNull
        public final TaskHandler setOnPostExecute(@Nullable Runnable runnable) {
            this.onPostExecute = runnable;
            return this;
        }

        public final void setRuleFile(@Nullable File file) {
            this.ruleFile = file;
        }

        public final void setRuleUri(@Nullable String str) {
            this.ruleUri = str;
        }

        public final void setThresholds(@Nullable float[] fArr) {
            this.thresholds = fArr;
        }

        public final void setUseCase(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "<set-?>");
            this.useCase = str;
        }

        public final void setVersionId(int i) {
            this.versionId = i;
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.facebook.appevents.ml.ModelManager$Task[] r0 = com.facebook.appevents.ml.ModelManager.Task.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.facebook.appevents.ml.ModelManager$Task r1 = com.facebook.appevents.ml.ModelManager.Task.MTML_APP_EVENT_PREDICTION     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.facebook.appevents.ml.ModelManager$Task r1 = com.facebook.appevents.ml.ModelManager.Task.MTML_INTEGRITY_DETECT     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                $EnumSwitchMapping$0 = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.ml.ModelManager.WhenMappings.<clinit>():void");
        }
    }

    public static final float[] access$parseJsonArray(ModelManager modelManager, JSONArray jSONArray) {
        Class<ModelManager> cls = ModelManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            modelManager.getClass();
            if (CrashShieldHandler.isObjectCrashing(modelManager) || jSONArray == null) {
                return null;
            }
            float[] fArr = new float[jSONArray.length()];
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    String string = jSONArray.getString(i);
                    C8255OooO0o0.OooOO0o(string, "jsonArray.getString(i)");
                    fArr[i] = Float.parseFloat(string);
                } catch (JSONException unused) {
                }
            }
            return fArr;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final void enable() {
        Class<ModelManager> cls = ModelManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                Utility.runOnNonUiThread(new Wja3o2vx62(13));
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    @Nullable
    public static final File getRuleFile(@NotNull Task task) {
        Class<ModelManager> cls = ModelManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(task, "task");
            TaskHandler taskHandler = taskHandlers.get(task.toUseCase());
            if (taskHandler == null) {
                return null;
            }
            return taskHandler.getRuleFile();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @Nullable
    public static final String[] predict(@NotNull Task task, @NotNull float[][] fArr, @NotNull String[] strArr) {
        Class<ModelManager> cls = ModelManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(task, "task");
            C8255OooO0o0.OooOOO0(fArr, "denses");
            C8255OooO0o0.OooOOO0(strArr, "texts");
            TaskHandler taskHandler = taskHandlers.get(task.toUseCase());
            if (taskHandler == null) {
                return null;
            }
            Model model = taskHandler.getModel();
            if (model == null) {
                return null;
            }
            float[] thresholds = taskHandler.getThresholds();
            int length = strArr.length;
            int length2 = fArr[0].length;
            MTensor mTensor = new MTensor(new int[]{length, length2});
            for (int i = 0; i < length; i++) {
                System.arraycopy(fArr[i], 0, mTensor.getData(), i * length2, length2);
            }
            MTensor predictOnMTML = model.predictOnMTML(mTensor, strArr, task.toKey());
            if (predictOnMTML == null || thresholds == null) {
                return null;
            }
            if (predictOnMTML.getData().length == 0) {
                return null;
            }
            if (thresholds.length == 0) {
                return null;
            }
            int i2 = WhenMappings.$EnumSwitchMapping$0[task.ordinal()];
            if (i2 == 1) {
                return INSTANCE.R7N8DF4OVS(predictOnMTML, thresholds);
            }
            if (i2 == 2) {
                return INSTANCE.BsUTWEAMAI(predictOnMTML, thresholds);
            }
            throw new NoWhenBranchMatchedException();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public final String[] BsUTWEAMAI(MTensor mTensor, float[] fArr) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            int shape = mTensor.getShape(0);
            int shape2 = mTensor.getShape(1);
            float[] data = mTensor.getData();
            if (shape2 != fArr.length) {
                return null;
            }
            C8302SJowARcXwM o0000oo = C6676OooO0o.o0000oo(0, shape);
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(o0000oo, 10));
            C8304cWbN6pumKk R7N8DF4OVS = o0000oo.iterator();
            while (R7N8DF4OVS.hasNext()) {
                int HISPj7KHQ7 = R7N8DF4OVS.HISPj7KHQ7();
                String str = "none";
                int length = fArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    int i3 = i2 + 1;
                    if (data[(HISPj7KHQ7 * shape2) + i2] >= fArr[i]) {
                        str = MTML_INTEGRITY_DETECT_PREDICTION.get(i2);
                    }
                    i++;
                    i2 = i3;
                }
                arrayList.add(str);
            }
            return (String[]) arrayList.toArray(new String[0]);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:16|17|21) */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        return new org.json.JSONObject();
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x0063 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final org.json.JSONObject DxDJysLV5r(org.json.JSONObject r13) {
        /*
            r12 = this;
            java.lang.String r0 = "asset_uri"
            java.lang.String r1 = "thresholds"
            java.lang.String r2 = "version_id"
            java.lang.String r3 = "rules_uri"
            java.lang.String r4 = "use_case"
            boolean r5 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r12)
            r6 = 0
            if (r5 == 0) goto L_0x0012
            return r6
        L_0x0012:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ all -> 0x0057 }
            r5.<init>()     // Catch:{ all -> 0x0057 }
            java.lang.String r7 = "data"
            org.json.JSONArray r13 = r13.getJSONArray(r7)     // Catch:{ JSONException -> 0x0063 }
            int r7 = r13.length()     // Catch:{ JSONException -> 0x0063 }
            r8 = 0
        L_0x0022:
            if (r8 >= r7) goto L_0x0068
            org.json.JSONObject r9 = r13.getJSONObject(r8)     // Catch:{ JSONException -> 0x0063 }
            org.json.JSONObject r10 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0063 }
            r10.<init>()     // Catch:{ JSONException -> 0x0063 }
            java.lang.String r11 = r9.getString(r2)     // Catch:{ JSONException -> 0x0063 }
            r10.put(r2, r11)     // Catch:{ JSONException -> 0x0063 }
            java.lang.String r11 = r9.getString(r4)     // Catch:{ JSONException -> 0x0063 }
            r10.put(r4, r11)     // Catch:{ JSONException -> 0x0063 }
            org.json.JSONArray r11 = r9.getJSONArray(r1)     // Catch:{ JSONException -> 0x0063 }
            r10.put(r1, r11)     // Catch:{ JSONException -> 0x0063 }
            java.lang.String r11 = r9.getString(r0)     // Catch:{ JSONException -> 0x0063 }
            r10.put(r0, r11)     // Catch:{ JSONException -> 0x0063 }
            boolean r11 = r9.has(r3)     // Catch:{ JSONException -> 0x0063 }
            if (r11 == 0) goto L_0x0059
            java.lang.String r11 = r9.getString(r3)     // Catch:{ JSONException -> 0x0063 }
            r10.put(r3, r11)     // Catch:{ JSONException -> 0x0063 }
            goto L_0x0059
        L_0x0057:
            r13 = move-exception
            goto L_0x0069
        L_0x0059:
            java.lang.String r9 = r9.getString(r4)     // Catch:{ JSONException -> 0x0063 }
            r5.put(r9, r10)     // Catch:{ JSONException -> 0x0063 }
            int r8 = r8 + 1
            goto L_0x0022
        L_0x0063:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ all -> 0x0057 }
            r5.<init>()     // Catch:{ all -> 0x0057 }
        L_0x0068:
            return r5
        L_0x0069:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r13, r12)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.ml.ModelManager.DxDJysLV5r(org.json.JSONObject):org.json.JSONObject");
    }

    public final void HISPj7KHQ7(JSONObject jSONObject) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    try {
                        TaskHandler build = TaskHandler.Companion.build(jSONObject.getJSONObject(keys.next()));
                        if (build != null) {
                            taskHandlers.put(build.getUseCase(), build);
                        }
                    } catch (JSONException unused) {
                        return;
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final String[] R7N8DF4OVS(MTensor mTensor, float[] fArr) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            int shape = mTensor.getShape(0);
            int shape2 = mTensor.getShape(1);
            float[] data = mTensor.getData();
            if (shape2 != fArr.length) {
                return null;
            }
            C8302SJowARcXwM o0000oo = C6676OooO0o.o0000oo(0, shape);
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(o0000oo, 10));
            C8304cWbN6pumKk R7N8DF4OVS = o0000oo.iterator();
            while (R7N8DF4OVS.hasNext()) {
                int HISPj7KHQ7 = R7N8DF4OVS.HISPj7KHQ7();
                String str = "other";
                int length = fArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    int i3 = i2 + 1;
                    if (data[(HISPj7KHQ7 * shape2) + i2] >= fArr[i]) {
                        str = MTML_SUGGESTED_EVENTS_PREDICTION.get(i2);
                    }
                    i++;
                    i2 = i3;
                }
                arrayList.add(str);
            }
            return (String[]) arrayList.toArray(new String[0]);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x006e, code lost:
        if (oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r6, "en", false) != false) goto L_0x0073;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62() {
        /*
            r10 = this;
            boolean r0 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r10)
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ all -> 0x0082 }
            r0.<init>()     // Catch:{ all -> 0x0082 }
            java.util.Map<java.lang.String, com.facebook.appevents.ml.ModelManager$TaskHandler> r1 = taskHandlers     // Catch:{ all -> 0x0082 }
            java.util.Set r1 = r1.entrySet()     // Catch:{ all -> 0x0082 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x0082 }
            r2 = 0
            r3 = 0
            r8 = r2
            r6 = r3
        L_0x001a:
            boolean r3 = r1.hasNext()     // Catch:{ all -> 0x0082 }
            if (r3 == 0) goto L_0x00b8
            java.lang.Object r3 = r1.next()     // Catch:{ all -> 0x0082 }
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch:{ all -> 0x0082 }
            java.lang.Object r4 = r3.getKey()     // Catch:{ all -> 0x0082 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0082 }
            java.lang.Object r3 = r3.getValue()     // Catch:{ all -> 0x0082 }
            com.facebook.appevents.ml.ModelManager$TaskHandler r3 = (com.facebook.appevents.ml.ModelManager.TaskHandler) r3     // Catch:{ all -> 0x0082 }
            com.facebook.appevents.ml.ModelManager$Task r5 = com.facebook.appevents.ml.ModelManager.Task.MTML_APP_EVENT_PREDICTION     // Catch:{ all -> 0x0082 }
            java.lang.String r5 = r5.toUseCase()     // Catch:{ all -> 0x0082 }
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)     // Catch:{ all -> 0x0082 }
            if (r5 == 0) goto L_0x0088
            java.lang.String r5 = r3.getAssetUri()     // Catch:{ all -> 0x0082 }
            int r6 = r3.getVersionId()     // Catch:{ all -> 0x0082 }
            int r8 = java.lang.Math.max(r8, r6)     // Catch:{ all -> 0x0082 }
            com.facebook.internal.FeatureManager$Feature r6 = com.facebook.internal.FeatureManager.Feature.SuggestedEvents     // Catch:{ all -> 0x0082 }
            boolean r6 = com.facebook.internal.FeatureManager.isEnabled(r6)     // Catch:{ all -> 0x0082 }
            if (r6 == 0) goto L_0x0087
            boolean r6 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r10)     // Catch:{ all -> 0x0082 }
            if (r6 == 0) goto L_0x0059
            goto L_0x0087
        L_0x0059:
            java.util.Locale r6 = com.facebook.internal.Utility.getResourceLocale()     // Catch:{ all -> 0x0071 }
            if (r6 == 0) goto L_0x0073
            java.lang.String r6 = r6.getLanguage()     // Catch:{ all -> 0x0071 }
            java.lang.String r7 = "locale.language"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r7)     // Catch:{ all -> 0x0071 }
            java.lang.String r7 = "en"
            boolean r6 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r6, r7, r2)     // Catch:{ all -> 0x0071 }
            if (r6 == 0) goto L_0x0087
            goto L_0x0073
        L_0x0071:
            r6 = move-exception
            goto L_0x0084
        L_0x0073:
            com.facebook.appevents.Wja3o2vx62 r6 = new com.facebook.appevents.Wja3o2vx62     // Catch:{ all -> 0x0082 }
            r7 = 14
            r6.<init>(r7)     // Catch:{ all -> 0x0082 }
            com.facebook.appevents.ml.ModelManager$TaskHandler r6 = r3.setOnPostExecute(r6)     // Catch:{ all -> 0x0082 }
            r0.add(r6)     // Catch:{ all -> 0x0082 }
            goto L_0x0087
        L_0x0082:
            r0 = move-exception
            goto L_0x00d2
        L_0x0084:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r6, r10)     // Catch:{ all -> 0x0082 }
        L_0x0087:
            r6 = r5
        L_0x0088:
            com.facebook.appevents.ml.ModelManager$Task r5 = com.facebook.appevents.ml.ModelManager.Task.MTML_INTEGRITY_DETECT     // Catch:{ all -> 0x0082 }
            java.lang.String r5 = r5.toUseCase()     // Catch:{ all -> 0x0082 }
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)     // Catch:{ all -> 0x0082 }
            if (r4 == 0) goto L_0x001a
            java.lang.String r6 = r3.getAssetUri()     // Catch:{ all -> 0x0082 }
            int r4 = r3.getVersionId()     // Catch:{ all -> 0x0082 }
            int r8 = java.lang.Math.max(r8, r4)     // Catch:{ all -> 0x0082 }
            com.facebook.internal.FeatureManager$Feature r4 = com.facebook.internal.FeatureManager.Feature.IntelligentIntegrity     // Catch:{ all -> 0x0082 }
            boolean r4 = com.facebook.internal.FeatureManager.isEnabled(r4)     // Catch:{ all -> 0x0082 }
            if (r4 == 0) goto L_0x001a
            com.facebook.appevents.Wja3o2vx62 r4 = new com.facebook.appevents.Wja3o2vx62     // Catch:{ all -> 0x0082 }
            r5 = 15
            r4.<init>(r5)     // Catch:{ all -> 0x0082 }
            com.facebook.appevents.ml.ModelManager$TaskHandler r3 = r3.setOnPostExecute(r4)     // Catch:{ all -> 0x0082 }
            r0.add(r3)     // Catch:{ all -> 0x0082 }
            goto L_0x001a
        L_0x00b8:
            if (r6 == 0) goto L_0x00d1
            if (r8 <= 0) goto L_0x00d1
            boolean r1 = r0.isEmpty()     // Catch:{ all -> 0x0082 }
            if (r1 != 0) goto L_0x00d1
            com.facebook.appevents.ml.ModelManager$TaskHandler r1 = new com.facebook.appevents.ml.ModelManager$TaskHandler     // Catch:{ all -> 0x0082 }
            java.lang.String r5 = "MTML"
            r7 = 0
            r9 = 0
            r4 = r1
            r4.<init>(r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0082 }
            com.facebook.appevents.ml.ModelManager$TaskHandler$Companion r2 = com.facebook.appevents.ml.ModelManager.TaskHandler.Companion     // Catch:{ all -> 0x0082 }
            r2.execute(r1, r0)     // Catch:{ all -> 0x0082 }
        L_0x00d1:
            return
        L_0x00d2:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r0, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.ml.ModelManager.Wja3o2vx62():void");
    }

    public final JSONObject eyd3OXAZgV() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            String[] strArr = {USE_CASE_KEY, VERSION_ID_KEY, ASSET_URI_KEY, RULES_URI_KEY, THRESHOLD_KEY};
            Bundle bundle = new Bundle();
            bundle.putString(GraphRequest.FIELDS_PARAM, TextUtils.join(",", strArr));
            GraphRequest newGraphPathRequest = GraphRequest.Companion.newGraphPathRequest((AccessToken) null, "app/model_asset", (GraphRequest.Callback) null);
            newGraphPathRequest.setParameters(bundle);
            JSONObject jSONObject = newGraphPathRequest.executeAndWait().getJSONObject();
            if (jSONObject == null) {
                return null;
            }
            return DxDJysLV5r(jSONObject);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }
}
