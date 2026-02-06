package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookSdk;
import com.facebook.appevents.Wja3o2vx62;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.login.DefaultAudience;
import com.facebook.login.LoginTargetApp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NativeProtocol {
    @NotNull
    public static final String ACTION_APPINVITE_DIALOG = "com.facebook.platform.action.request.APPINVITES_DIALOG";
    @NotNull
    public static final String ACTION_CAMERA_EFFECT = "com.facebook.platform.action.request.CAMERA_EFFECT";
    @NotNull
    public static final String ACTION_FEED_DIALOG = "com.facebook.platform.action.request.FEED_DIALOG";
    @NotNull
    public static final String ACTION_LIKE_DIALOG = "com.facebook.platform.action.request.LIKE_DIALOG";
    @NotNull
    public static final String ACTION_MESSAGE_DIALOG = "com.facebook.platform.action.request.MESSAGE_DIALOG";
    @NotNull
    public static final String ACTION_OGACTIONPUBLISH_DIALOG = "com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG";
    @NotNull
    public static final String ACTION_OGMESSAGEPUBLISH_DIALOG = "com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG";
    @NotNull
    public static final String ACTION_SHARE_STORY = "com.facebook.platform.action.request.SHARE_STORY";
    @NotNull
    public static final String AUDIENCE_EVERYONE = "everyone";
    @NotNull
    public static final String AUDIENCE_FRIENDS = "friends";
    @NotNull
    public static final String AUDIENCE_ME = "only_me";
    @NotNull
    public static final String BRIDGE_ARG_ACTION_ID_STRING = "action_id";
    @NotNull
    public static final String BRIDGE_ARG_APP_NAME_STRING = "app_name";
    @NotNull
    public static final String BRIDGE_ARG_ERROR_BUNDLE = "error";
    @NotNull
    public static final String BRIDGE_ARG_ERROR_CODE = "error_code";
    @NotNull
    public static final String BRIDGE_ARG_ERROR_DESCRIPTION = "error_description";
    @NotNull
    public static final String BRIDGE_ARG_ERROR_JSON = "error_json";
    @NotNull
    public static final String BRIDGE_ARG_ERROR_SUBCODE = "error_subcode";
    @NotNull
    public static final String BRIDGE_ARG_ERROR_TYPE = "error_type";
    @NotNull
    private static final String CONTENT_SCHEME = "content://";
    @NotNull
    public static final String ERROR_APPLICATION_ERROR = "ApplicationError";
    @NotNull
    public static final String ERROR_NETWORK_ERROR = "NetworkError";
    @NotNull
    public static final String ERROR_PERMISSION_DENIED = "PermissionDenied";
    @NotNull
    public static final String ERROR_PROTOCOL_ERROR = "ProtocolError";
    @NotNull
    public static final String ERROR_SERVICE_DISABLED = "ServiceDisabled";
    @NotNull
    public static final String ERROR_UNKNOWN_ERROR = "UnknownError";
    @NotNull
    public static final String ERROR_USER_CANCELED = "UserCanceled";
    @NotNull
    public static final String EXTRA_ACCESS_TOKEN = "com.facebook.platform.extra.ACCESS_TOKEN";
    @NotNull
    public static final String EXTRA_APPLICATION_ID = "com.facebook.platform.extra.APPLICATION_ID";
    @NotNull
    public static final String EXTRA_APPLICATION_NAME = "com.facebook.platform.extra.APPLICATION_NAME";
    @NotNull
    public static final String EXTRA_AUTHENTICATION_TOKEN = "com.facebook.platform.extra.ID_TOKEN";
    @NotNull
    public static final String EXTRA_DATA_ACCESS_EXPIRATION_TIME = "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME";
    @NotNull
    public static final String EXTRA_DIALOG_COMPLETE_KEY = "com.facebook.platform.extra.DID_COMPLETE";
    @NotNull
    public static final String EXTRA_DIALOG_COMPLETION_GESTURE_KEY = "com.facebook.platform.extra.COMPLETION_GESTURE";
    @NotNull
    public static final String EXTRA_EXPIRES_SECONDS_SINCE_EPOCH = "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH";
    @NotNull
    public static final String EXTRA_GET_INSTALL_DATA_PACKAGE = "com.facebook.platform.extra.INSTALLDATA_PACKAGE";
    @NotNull
    public static final String EXTRA_GRAPH_API_VERSION = "com.facebook.platform.extra.GRAPH_API_VERSION";
    @NotNull
    public static final String EXTRA_LOGGER_REF = "com.facebook.platform.extra.LOGGER_REF";
    @NotNull
    public static final String EXTRA_NONCE = "com.facebook.platform.extra.NONCE";
    @NotNull
    public static final String EXTRA_PERMISSIONS = "com.facebook.platform.extra.PERMISSIONS";
    @NotNull
    public static final String EXTRA_PROTOCOL_ACTION = "com.facebook.platform.protocol.PROTOCOL_ACTION";
    @NotNull
    public static final String EXTRA_PROTOCOL_BRIDGE_ARGS = "com.facebook.platform.protocol.BRIDGE_ARGS";
    @NotNull
    public static final String EXTRA_PROTOCOL_CALL_ID = "com.facebook.platform.protocol.CALL_ID";
    @NotNull
    public static final String EXTRA_PROTOCOL_METHOD_ARGS = "com.facebook.platform.protocol.METHOD_ARGS";
    @NotNull
    public static final String EXTRA_PROTOCOL_METHOD_RESULTS = "com.facebook.platform.protocol.RESULT_ARGS";
    @NotNull
    public static final String EXTRA_PROTOCOL_VERSION = "com.facebook.platform.protocol.PROTOCOL_VERSION";
    @NotNull
    public static final String EXTRA_PROTOCOL_VERSIONS = "com.facebook.platform.extra.PROTOCOL_VERSIONS";
    @NotNull
    public static final String EXTRA_TOAST_DURATION_MS = "com.facebook.platform.extra.EXTRA_TOAST_DURATION_MS";
    @NotNull
    public static final String EXTRA_USER_ID = "com.facebook.platform.extra.USER_ID";
    @NotNull
    private static final String FACEBOOK_PROXY_AUTH_ACTIVITY = "com.facebook.katana.ProxyAuth";
    @NotNull
    public static final String FACEBOOK_PROXY_AUTH_APP_ID_KEY = "client_id";
    @NotNull
    public static final String FACEBOOK_PROXY_AUTH_E2E_KEY = "e2e";
    @NotNull
    public static final String FACEBOOK_PROXY_AUTH_PERMISSIONS_KEY = "scope";
    @NotNull
    public static final String FACEBOOK_SDK_VERSION_KEY = "facebook_sdk_version";
    @NotNull
    private static final String FACEBOOK_TOKEN_REFRESH_ACTIVITY = "com.facebook.katana.platform.TokenRefreshService";
    @NotNull
    public static final String IMAGE_URL_KEY = "url";
    @NotNull
    public static final String IMAGE_USER_GENERATED_KEY = "user_generated";
    @NotNull
    public static final NativeProtocol INSTANCE;
    @NotNull
    public static final String INTENT_ACTION_PLATFORM_ACTIVITY = "com.facebook.platform.PLATFORM_ACTIVITY";
    @NotNull
    public static final String INTENT_ACTION_PLATFORM_SERVICE = "com.facebook.platform.PLATFORM_SERVICE";
    @NotNull
    private static final Integer[] KNOWN_PROTOCOL_VERSIONS = {Integer.valueOf(PROTOCOL_VERSION_20210906), Integer.valueOf(PROTOCOL_VERSION_20171115), Integer.valueOf(PROTOCOL_VERSION_20170417), Integer.valueOf(PROTOCOL_VERSION_20170411), Integer.valueOf(PROTOCOL_VERSION_20170213), Integer.valueOf(PROTOCOL_VERSION_20161017), Integer.valueOf(PROTOCOL_VERSION_20160327), Integer.valueOf(PROTOCOL_VERSION_20150702), Integer.valueOf(PROTOCOL_VERSION_20150401), Integer.valueOf(PROTOCOL_VERSION_20141218), Integer.valueOf(PROTOCOL_VERSION_20141107), Integer.valueOf(PROTOCOL_VERSION_20141028), Integer.valueOf(PROTOCOL_VERSION_20141001), Integer.valueOf(PROTOCOL_VERSION_20140701), Integer.valueOf(PROTOCOL_VERSION_20140324), Integer.valueOf(PROTOCOL_VERSION_20140313), Integer.valueOf(PROTOCOL_VERSION_20140204), Integer.valueOf(PROTOCOL_VERSION_20131107), Integer.valueOf(PROTOCOL_VERSION_20131024), Integer.valueOf(PROTOCOL_VERSION_20130618), Integer.valueOf(PROTOCOL_VERSION_20130502), Integer.valueOf(PROTOCOL_VERSION_20121101)};
    public static final int MESSAGE_GET_ACCESS_TOKEN_REPLY = 65537;
    public static final int MESSAGE_GET_ACCESS_TOKEN_REQUEST = 65536;
    public static final int MESSAGE_GET_AK_SEAMLESS_TOKEN_REPLY = 65545;
    public static final int MESSAGE_GET_AK_SEAMLESS_TOKEN_REQUEST = 65544;
    public static final int MESSAGE_GET_INSTALL_DATA_REPLY = 65541;
    public static final int MESSAGE_GET_INSTALL_DATA_REQUEST = 65540;
    public static final int MESSAGE_GET_LIKE_STATUS_REPLY = 65543;
    public static final int MESSAGE_GET_LIKE_STATUS_REQUEST = 65542;
    public static final int MESSAGE_GET_LOGIN_STATUS_REPLY = 65547;
    public static final int MESSAGE_GET_LOGIN_STATUS_REQUEST = 65546;
    public static final int MESSAGE_GET_PROTOCOL_VERSIONS_REPLY = 65539;
    public static final int MESSAGE_GET_PROTOCOL_VERSIONS_REQUEST = 65538;
    public static final int NO_PROTOCOL_AVAILABLE = -1;
    @NotNull
    public static final String OPEN_GRAPH_CREATE_OBJECT_KEY = "fbsdk:create_object";
    @NotNull
    private static final String PLATFORM_PROVIDER = ".provider.PlatformProvider";
    @NotNull
    private static final String PLATFORM_PROVIDER_VERSIONS = ".provider.PlatformProvider/versions";
    @NotNull
    private static final String PLATFORM_PROVIDER_VERSION_COLUMN = "version";
    public static final int PROTOCOL_VERSION_20121101 = 20121101;
    public static final int PROTOCOL_VERSION_20130502 = 20130502;
    public static final int PROTOCOL_VERSION_20130618 = 20130618;
    public static final int PROTOCOL_VERSION_20131024 = 20131024;
    public static final int PROTOCOL_VERSION_20131107 = 20131107;
    public static final int PROTOCOL_VERSION_20140204 = 20140204;
    public static final int PROTOCOL_VERSION_20140313 = 20140313;
    public static final int PROTOCOL_VERSION_20140324 = 20140324;
    public static final int PROTOCOL_VERSION_20140701 = 20140701;
    public static final int PROTOCOL_VERSION_20141001 = 20141001;
    public static final int PROTOCOL_VERSION_20141028 = 20141028;
    public static final int PROTOCOL_VERSION_20141107 = 20141107;
    public static final int PROTOCOL_VERSION_20141218 = 20141218;
    public static final int PROTOCOL_VERSION_20150401 = 20150401;
    public static final int PROTOCOL_VERSION_20150702 = 20150702;
    public static final int PROTOCOL_VERSION_20160327 = 20160327;
    public static final int PROTOCOL_VERSION_20161017 = 20161017;
    public static final int PROTOCOL_VERSION_20170213 = 20170213;
    public static final int PROTOCOL_VERSION_20170411 = 20170411;
    public static final int PROTOCOL_VERSION_20170417 = 20170417;
    public static final int PROTOCOL_VERSION_20171115 = 20171115;
    public static final int PROTOCOL_VERSION_20210906 = 20210906;
    @NotNull
    public static final String RESULT_ARGS_ACCESS_TOKEN = "access_token";
    @NotNull
    public static final String RESULT_ARGS_DIALOG_COMPLETE_KEY = "didComplete";
    @NotNull
    public static final String RESULT_ARGS_DIALOG_COMPLETION_GESTURE_KEY = "completionGesture";
    @NotNull
    public static final String RESULT_ARGS_EXPIRES_SECONDS_SINCE_EPOCH = "expires_seconds_since_epoch";
    @NotNull
    public static final String RESULT_ARGS_GRAPH_DOMAIN = "graph_domain";
    @NotNull
    public static final String RESULT_ARGS_PERMISSIONS = "permissions";
    @NotNull
    public static final String RESULT_ARGS_SIGNED_REQUEST = "signed request";
    @NotNull
    public static final String STATUS_ERROR_CODE = "com.facebook.platform.status.ERROR_CODE";
    @NotNull
    public static final String STATUS_ERROR_DESCRIPTION = "com.facebook.platform.status.ERROR_DESCRIPTION";
    @NotNull
    public static final String STATUS_ERROR_JSON = "com.facebook.platform.status.ERROR_JSON";
    @NotNull
    public static final String STATUS_ERROR_SUBCODE = "com.facebook.platform.status.ERROR_SUBCODE";
    @NotNull
    public static final String STATUS_ERROR_TYPE = "com.facebook.platform.status.ERROR_TYPE";
    private static final String TAG = "com.facebook.internal.NativeProtocol";
    @NotNull
    public static final String WEB_DIALOG_ACTION = "action";
    @NotNull
    public static final String WEB_DIALOG_IS_FALLBACK = "is_fallback";
    @NotNull
    public static final String WEB_DIALOG_PARAMS = "params";
    @NotNull
    public static final String WEB_DIALOG_URL = "url";
    @NotNull
    private static final Map<String, List<NativeAppInfo>> actionToAppInfoMap;
    @NotNull
    private static final List<NativeAppInfo> effectCameraAppInfoList;
    @NotNull
    private static final List<NativeAppInfo> facebookAppInfoList;
    @NotNull
    private static final AtomicBoolean protocolVersionsAsyncUpdating = new AtomicBoolean(false);

    public static abstract class NativeAppInfo {
        @Nullable
        private TreeSet<Integer> availableVersions;

        public final synchronized void fetchAvailableVersions(boolean z) {
            if (!z) {
                try {
                    TreeSet<Integer> treeSet = this.availableVersions;
                    if (!(treeSet == null || treeSet == null || treeSet.isEmpty())) {
                        TreeSet<Integer> treeSet2 = this.availableVersions;
                        if (treeSet2 == null || treeSet2.isEmpty()) {
                            onAvailableVersionsNullOrEmpty();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.availableVersions = NativeProtocol.access$fetchAllAvailableProtocolVersionsForAppInfo(NativeProtocol.INSTANCE, this);
            TreeSet<Integer> treeSet22 = this.availableVersions;
            onAvailableVersionsNullOrEmpty();
        }

        @Nullable
        public final TreeSet<Integer> getAvailableVersions() {
            TreeSet<Integer> treeSet = this.availableVersions;
            if (treeSet == null || treeSet == null || treeSet.isEmpty()) {
                fetchAvailableVersions(false);
            }
            return this.availableVersions;
        }

        @Nullable
        public abstract String getLoginActivity();

        @NotNull
        public abstract String getPackage();

        @NotNull
        public String getResponseType() {
            return ServerProtocol.DIALOG_RESPONSE_TYPE_ID_TOKEN_AND_SIGNED_REQUEST;
        }

        public void onAvailableVersionsNullOrEmpty() {
        }
    }

    public static final class ProtocolVersionQueryResult {
        @NotNull
        public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
        /* access modifiers changed from: private */
        @Nullable
        public NativeAppInfo appInfo;
        /* access modifiers changed from: private */
        public int protocolVersion;

        public static final class Companion {
            public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            }

            @NotNull
            public final ProtocolVersionQueryResult create(@Nullable NativeAppInfo nativeAppInfo, int i) {
                ProtocolVersionQueryResult protocolVersionQueryResult = new ProtocolVersionQueryResult((C8263OyIbF7L6XB) null);
                protocolVersionQueryResult.appInfo = nativeAppInfo;
                protocolVersionQueryResult.protocolVersion = i;
                return protocolVersionQueryResult;
            }

            @NotNull
            public final ProtocolVersionQueryResult createEmpty() {
                ProtocolVersionQueryResult protocolVersionQueryResult = new ProtocolVersionQueryResult((C8263OyIbF7L6XB) null);
                protocolVersionQueryResult.protocolVersion = -1;
                return protocolVersionQueryResult;
            }
        }

        public ProtocolVersionQueryResult(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public static final ProtocolVersionQueryResult create(@Nullable NativeAppInfo nativeAppInfo, int i) {
            return Companion.create(nativeAppInfo, i);
        }

        @NotNull
        public static final ProtocolVersionQueryResult createEmpty() {
            return Companion.createEmpty();
        }

        @Nullable
        public final NativeAppInfo getAppInfo() {
            return this.appInfo;
        }

        public final int getProtocolVersion() {
            return this.protocolVersion;
        }
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [com.facebook.internal.NativeProtocol, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0040 A[SYNTHETIC, Splitter:B:9:0x0040] */
    static {
        /*
            r1 = 0
            com.facebook.internal.NativeProtocol r2 = new com.facebook.internal.NativeProtocol
            r2.<init>()
            INSTANCE = r2
            java.util.ArrayList r0 = r2.Wja3o2vx62()
            facebookAppInfoList = r0
            boolean r0 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r2)
            r3 = 0
            if (r0 == 0) goto L_0x0017
        L_0x0015:
            r0 = r3
            goto L_0x0032
        L_0x0017:
            com.facebook.internal.OooOO0O r0 = new com.facebook.internal.OooOO0O     // Catch:{ all -> 0x002d }
            r0.<init>()     // Catch:{ all -> 0x002d }
            r4 = 1
            com.facebook.internal.NativeProtocol$NativeAppInfo[] r4 = new com.facebook.internal.NativeProtocol.NativeAppInfo[r4]     // Catch:{ all -> 0x002d }
            r4[r1] = r0     // Catch:{ all -> 0x002d }
            java.util.ArrayList r0 = oOOO0O0O.oO0oO0.OooOO0O.ooOO(r4)     // Catch:{ all -> 0x002d }
            java.util.ArrayList r4 = r2.Wja3o2vx62()     // Catch:{ all -> 0x002d }
            r0.addAll(r4)     // Catch:{ all -> 0x002d }
            goto L_0x0032
        L_0x002d:
            r0 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r0, r2)
            goto L_0x0015
        L_0x0032:
            effectCameraAppInfoList = r0
            com.facebook.internal.NativeProtocol r2 = INSTANCE
            r2.getClass()
            boolean r4 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r2)
            if (r4 == 0) goto L_0x0040
            goto L_0x0082
        L_0x0040:
            java.util.HashMap r4 = new java.util.HashMap     // Catch:{ all -> 0x007e }
            r4.<init>()     // Catch:{ all -> 0x007e }
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ all -> 0x007e }
            r5.<init>()     // Catch:{ all -> 0x007e }
            com.facebook.internal.OooOOO r6 = new com.facebook.internal.OooOOO     // Catch:{ all -> 0x007e }
            r6.<init>()     // Catch:{ all -> 0x007e }
            r5.add(r6)     // Catch:{ all -> 0x007e }
            java.lang.String r6 = "com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG"
            java.util.List<com.facebook.internal.NativeProtocol$NativeAppInfo> r7 = facebookAppInfoList     // Catch:{ all -> 0x007e }
            r4.put(r6, r7)     // Catch:{ all -> 0x007e }
            java.lang.String r6 = "com.facebook.platform.action.request.FEED_DIALOG"
            r4.put(r6, r7)     // Catch:{ all -> 0x007e }
            java.lang.String r6 = "com.facebook.platform.action.request.LIKE_DIALOG"
            r4.put(r6, r7)     // Catch:{ all -> 0x007e }
            java.lang.String r6 = "com.facebook.platform.action.request.APPINVITES_DIALOG"
            r4.put(r6, r7)     // Catch:{ all -> 0x007e }
            java.lang.String r6 = "com.facebook.platform.action.request.MESSAGE_DIALOG"
            r4.put(r6, r5)     // Catch:{ all -> 0x007e }
            java.lang.String r6 = "com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG"
            r4.put(r6, r5)     // Catch:{ all -> 0x007e }
            java.lang.String r5 = "com.facebook.platform.action.request.CAMERA_EFFECT"
            r4.put(r5, r0)     // Catch:{ all -> 0x007e }
            java.lang.String r0 = "com.facebook.platform.action.request.SHARE_STORY"
            r4.put(r0, r7)     // Catch:{ all -> 0x007e }
            r3 = r4
            goto L_0x0082
        L_0x007e:
            r0 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r0, r2)
        L_0x0082:
            actionToAppInfoMap = r3
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>(r1)
            protocolVersionsAsyncUpdating = r0
            r0 = 20210906(0x13464da, float:3.3133136E-38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 20171115(0x133c96b, float:3.3021618E-38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r0 = 20170417(0x133c6b1, float:3.3019662E-38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r0 = 20170411(0x133c6ab, float:3.3019645E-38)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            r0 = 20170213(0x133c5e5, float:3.301909E-38)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            r0 = 20161017(0x133a1f9, float:3.2993317E-38)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            r0 = 20160327(0x1339f47, float:3.2991384E-38)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            r0 = 20150702(0x13379ae, float:3.2964409E-38)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            r0 = 20150401(0x1337881, float:3.2963565E-38)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            r0 = 20141218(0x13354a2, float:3.293783E-38)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            r0 = 20141107(0x1335433, float:3.2937518E-38)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            r0 = 20141028(0x13353e4, float:3.2937296E-38)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r0)
            r0 = 20141001(0x13353c9, float:3.293722E-38)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r0)
            r0 = 20140701(0x133529d, float:3.293638E-38)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r0)
            r0 = 20140324(0x1335124, float:3.2935323E-38)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r0)
            r0 = 20140313(0x1335119, float:3.2935292E-38)
            java.lang.Integer r16 = java.lang.Integer.valueOf(r0)
            r0 = 20140204(0x13350ac, float:3.2934987E-38)
            java.lang.Integer r17 = java.lang.Integer.valueOf(r0)
            r0 = 20131107(0x1332d23, float:3.2909492E-38)
            java.lang.Integer r18 = java.lang.Integer.valueOf(r0)
            r0 = 20131024(0x1332cd0, float:3.290926E-38)
            java.lang.Integer r19 = java.lang.Integer.valueOf(r0)
            r0 = 20130618(0x1332b3a, float:3.290812E-38)
            java.lang.Integer r20 = java.lang.Integer.valueOf(r0)
            r0 = 20130502(0x1332ac6, float:3.2907796E-38)
            java.lang.Integer r21 = java.lang.Integer.valueOf(r0)
            r0 = 20121101(0x133060d, float:3.288145E-38)
            java.lang.Integer r22 = java.lang.Integer.valueOf(r0)
            java.lang.Integer[] r0 = new java.lang.Integer[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22}
            KNOWN_PROTOCOL_VERSIONS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.NativeProtocol.<clinit>():void");
    }

    public static void HISPj7KHQ7() {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                for (NativeAppInfo fetchAvailableVersions : facebookAppInfoList) {
                    fetchAvailableVersions.fetchAvailableVersions(true);
                }
                protocolVersionsAsyncUpdating.set(false);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final /* synthetic */ TreeSet access$fetchAllAvailableProtocolVersionsForAppInfo(NativeProtocol nativeProtocol, NativeAppInfo nativeAppInfo) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return nativeProtocol.DxDJysLV5r(nativeAppInfo);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ String access$getTAG$p() {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return TAG;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final int computeLatestAvailableVersionFromVersionSpec(@Nullable TreeSet<Integer> treeSet, int i, @NotNull int[] iArr) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return 0;
        }
        try {
            C8255OooO0o0.OooOOO0(iArr, "versionSpec");
            if (treeSet == null) {
                return -1;
            }
            int length = iArr.length - 1;
            Iterator<Integer> descendingIterator = treeSet.descendingIterator();
            int i2 = -1;
            while (descendingIterator.hasNext()) {
                Integer next = descendingIterator.next();
                C8255OooO0o0.OooOO0o(next, "fbAppVersion");
                i2 = Math.max(i2, next.intValue());
                while (length >= 0 && iArr[length] > next.intValue()) {
                    length--;
                }
                if (length < 0) {
                    return -1;
                }
                if (iArr[length] == next.intValue()) {
                    if (length % 2 == 0) {
                        return Math.min(i2, i);
                    }
                    return -1;
                }
            }
            return -1;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return 0;
        }
    }

    @Nullable
    public static final Bundle createBundleForException(@Nullable FacebookException facebookException) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls) || facebookException == null) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString(BRIDGE_ARG_ERROR_DESCRIPTION, facebookException.toString());
            if (facebookException instanceof FacebookOperationCanceledException) {
                bundle.putString("error_type", ERROR_USER_CANCELED);
            }
            return bundle;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @Nullable
    public static final Intent createInstagramIntent(@NotNull Context context, @NotNull String str, @NotNull Collection<String> collection, @NotNull String str2, boolean z, boolean z2, @NotNull DefaultAudience defaultAudience, @NotNull String str3, @NotNull String str4, @Nullable String str5, boolean z3, boolean z4, boolean z5) {
        Context context2 = context;
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(context2, "context");
            C8255OooO0o0.OooOOO0(str, "applicationId");
            C8255OooO0o0.OooOOO0(collection, "permissions");
            C8255OooO0o0.OooOOO0(str2, "e2e");
            C8255OooO0o0.OooOOO0(defaultAudience, "defaultAudience");
            C8255OooO0o0.OooOOO0(str3, "clientState");
            C8255OooO0o0.OooOOO0(str4, "authType");
            NativeAppInfo nativeAppInfo = new NativeAppInfo();
            return validateActivityIntent(context2, INSTANCE.eyd3OXAZgV(nativeAppInfo, str, collection, str2, z2, defaultAudience, str3, str4, false, str5, z3, LoginTargetApp.INSTAGRAM, z4, z5, ""), nativeAppInfo);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @Nullable
    public static final Intent createPlatformActivityIntent(@NotNull Context context, @Nullable String str, @Nullable String str2, @Nullable ProtocolVersionQueryResult protocolVersionQueryResult, @Nullable Bundle bundle) {
        NativeAppInfo appInfo;
        Intent validateActivityIntent;
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(context, "context");
            if (protocolVersionQueryResult == null || (appInfo = protocolVersionQueryResult.getAppInfo()) == null || (validateActivityIntent = validateActivityIntent(context, new Intent().setAction(INTENT_ACTION_PLATFORM_ACTIVITY).setPackage(appInfo.getPackage()).addCategory("android.intent.category.DEFAULT"), appInfo)) == null) {
                return null;
            }
            setupProtocolRequestIntent(validateActivityIntent, str, str2, protocolVersionQueryResult.getProtocolVersion(), bundle);
            return validateActivityIntent;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @Nullable
    public static final Intent createPlatformServiceIntent(@NotNull Context context) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(context, "context");
            for (NativeAppInfo next : facebookAppInfoList) {
                Intent validateServiceIntent = validateServiceIntent(context, new Intent(INTENT_ACTION_PLATFORM_SERVICE).setPackage(next.getPackage()).addCategory("android.intent.category.DEFAULT"), next);
                if (validateServiceIntent != null) {
                    return validateServiceIntent;
                }
            }
            return null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @Nullable
    public static final Intent createProtocolResultIntent(@NotNull Intent intent, @Nullable Bundle bundle, @Nullable FacebookException facebookException) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(intent, "requestIntent");
            UUID callIdFromIntent = getCallIdFromIntent(intent);
            if (callIdFromIntent == null) {
                return null;
            }
            Intent intent2 = new Intent();
            intent2.putExtra(EXTRA_PROTOCOL_VERSION, getProtocolVersionFromIntent(intent));
            Bundle bundle2 = new Bundle();
            bundle2.putString("action_id", callIdFromIntent.toString());
            if (facebookException != null) {
                bundle2.putBundle("error", createBundleForException(facebookException));
            }
            intent2.putExtra(EXTRA_PROTOCOL_BRIDGE_ARGS, bundle2);
            if (bundle != null) {
                intent2.putExtra(EXTRA_PROTOCOL_METHOD_RESULTS, bundle);
            }
            return intent2;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @NotNull
    public static final List<Intent> createProxyAuthIntents(@Nullable Context context, @NotNull String str, @NotNull Collection<String> collection, @NotNull String str2, boolean z, boolean z2, @NotNull DefaultAudience defaultAudience, @NotNull String str3, @NotNull String str4, boolean z3, @Nullable String str5, boolean z4, boolean z5, boolean z6, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(str, "applicationId");
            C8255OooO0o0.OooOOO0(collection, "permissions");
            C8255OooO0o0.OooOOO0(str2, "e2e");
            C8255OooO0o0.OooOOO0(defaultAudience, "defaultAudience");
            C8255OooO0o0.OooOOO0(str3, "clientState");
            C8255OooO0o0.OooOOO0(str4, "authType");
            ArrayList arrayList = new ArrayList();
            for (NativeAppInfo eyd3OXAZgV : facebookAppInfoList) {
                ArrayList arrayList2 = arrayList;
                Intent eyd3OXAZgV2 = INSTANCE.eyd3OXAZgV(eyd3OXAZgV, str, collection, str2, z2, defaultAudience, str3, str4, z3, str5, z4, LoginTargetApp.FACEBOOK, z5, z6, str6);
                if (eyd3OXAZgV2 != null) {
                    arrayList2.add(eyd3OXAZgV2);
                }
                String str9 = str;
                Collection<String> collection2 = collection;
                String str10 = str2;
                DefaultAudience defaultAudience2 = defaultAudience;
                String str11 = str3;
                String str12 = str4;
                arrayList = arrayList2;
            }
            return arrayList;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static /* synthetic */ List createProxyAuthIntents$default(Context context, String str, Collection collection, String str2, boolean z, boolean z2, DefaultAudience defaultAudience, String str3, String str4, boolean z3, String str5, boolean z4, boolean z5, boolean z6, String str6, String str7, String str8, int i, Object obj) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return createProxyAuthIntents(context, str, collection, str2, z, z2, defaultAudience, str3, str4, z3, str5, z4, z5, z6, str6, str7, (i & 65536) != 0 ? "S256" : str8);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @Nullable
    public static final Bundle getBridgeArgumentsFromIntent(@NotNull Intent intent) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
            if (!isVersionCompatibleWithBucketedIntent(getProtocolVersionFromIntent(intent))) {
                return null;
            }
            return intent.getBundleExtra(EXTRA_PROTOCOL_BRIDGE_ARGS);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @Nullable
    public static final UUID getCallIdFromIntent(@Nullable Intent intent) {
        String str;
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls) || intent == null) {
            return null;
        }
        try {
            if (isVersionCompatibleWithBucketedIntent(getProtocolVersionFromIntent(intent))) {
                Bundle bundleExtra = intent.getBundleExtra(EXTRA_PROTOCOL_BRIDGE_ARGS);
                str = bundleExtra != null ? bundleExtra.getString("action_id") : null;
            } else {
                str = intent.getStringExtra(EXTRA_PROTOCOL_CALL_ID);
            }
            if (str == null) {
                return null;
            }
            try {
                return UUID.fromString(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @Nullable
    public static final Bundle getErrorDataFromResultIntent(@NotNull Intent intent) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(intent, "resultIntent");
            if (!isErrorResult(intent)) {
                return null;
            }
            Bundle bridgeArgumentsFromIntent = getBridgeArgumentsFromIntent(intent);
            return bridgeArgumentsFromIntent != null ? bridgeArgumentsFromIntent.getBundle("error") : intent.getExtras();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @Nullable
    public static final FacebookException getExceptionFromErrorData(@Nullable Bundle bundle) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls) || bundle == null) {
            return null;
        }
        try {
            String string = bundle.getString("error_type");
            if (string == null) {
                string = bundle.getString(STATUS_ERROR_TYPE);
            }
            String string2 = bundle.getString(BRIDGE_ARG_ERROR_DESCRIPTION);
            if (string2 == null) {
                string2 = bundle.getString(STATUS_ERROR_DESCRIPTION);
            }
            return (string == null || !string.equalsIgnoreCase(ERROR_USER_CANCELED)) ? new FacebookException(string2) : new FacebookOperationCanceledException(string2);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @NotNull
    public static final ProtocolVersionQueryResult getLatestAvailableProtocolVersionForAction(@NotNull String str, @NotNull int[] iArr) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(str, "action");
            C8255OooO0o0.OooOOO0(iArr, "versionSpec");
            List list = actionToAppInfoMap.get(str);
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            return INSTANCE.BsUTWEAMAI(list, iArr);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final int getLatestAvailableProtocolVersionForService(int i) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return 0;
        }
        try {
            return INSTANCE.BsUTWEAMAI(facebookAppInfoList, new int[]{i}).getProtocolVersion();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return 0;
        }
    }

    public static final int getLatestKnownVersion() {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return 0;
        }
        try {
            return KNOWN_PROTOCOL_VERSIONS[0].intValue();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return 0;
        }
    }

    @Nullable
    public static final Bundle getMethodArgumentsFromIntent(@NotNull Intent intent) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
            return !isVersionCompatibleWithBucketedIntent(getProtocolVersionFromIntent(intent)) ? intent.getExtras() : intent.getBundleExtra(EXTRA_PROTOCOL_METHOD_ARGS);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final int getProtocolVersionFromIntent(@NotNull Intent intent) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return 0;
        }
        try {
            C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
            return intent.getIntExtra(EXTRA_PROTOCOL_VERSION, 0);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return 0;
        }
    }

    @Nullable
    public static final Bundle getSuccessResultsFromIntent(@NotNull Intent intent) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(intent, "resultIntent");
            int protocolVersionFromIntent = getProtocolVersionFromIntent(intent);
            Bundle extras = intent.getExtras();
            return isVersionCompatibleWithBucketedIntent(protocolVersionFromIntent) ? extras == null ? extras : extras.getBundle(EXTRA_PROTOCOL_METHOD_RESULTS) : extras;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final boolean isErrorResult(@NotNull Intent intent) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            C8255OooO0o0.OooOOO0(intent, "resultIntent");
            Bundle bridgeArgumentsFromIntent = getBridgeArgumentsFromIntent(intent);
            return bridgeArgumentsFromIntent != null ? bridgeArgumentsFromIntent.containsKey("error") : intent.hasExtra(STATUS_ERROR_TYPE);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public static final boolean isVersionCompatibleWithBucketedIntent(int i) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            return C8179OooO0oO.Ooooo00(KNOWN_PROTOCOL_VERSIONS, Integer.valueOf(i)) && i >= 20140701;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public static final void setupProtocolRequestIntent(@NotNull Intent intent, @Nullable String str, @Nullable String str2, int i, @Nullable Bundle bundle) {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
                String applicationId = FacebookSdk.getApplicationId();
                String applicationName = FacebookSdk.getApplicationName();
                intent.putExtra(EXTRA_PROTOCOL_VERSION, i).putExtra(EXTRA_PROTOCOL_ACTION, str2).putExtra(EXTRA_APPLICATION_ID, applicationId);
                if (isVersionCompatibleWithBucketedIntent(i)) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("action_id", str);
                    Utility.putNonEmptyString(bundle2, BRIDGE_ARG_APP_NAME_STRING, applicationName);
                    intent.putExtra(EXTRA_PROTOCOL_BRIDGE_ARGS, bundle2);
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    intent.putExtra(EXTRA_PROTOCOL_METHOD_ARGS, bundle);
                    return;
                }
                intent.putExtra(EXTRA_PROTOCOL_CALL_ID, str);
                if (!Utility.isNullOrEmpty(applicationName)) {
                    intent.putExtra(EXTRA_APPLICATION_NAME, applicationName);
                }
                if (bundle != null) {
                    intent.putExtras(bundle);
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void updateAllAvailableProtocolVersionsAsync() {
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                if (protocolVersionsAsyncUpdating.compareAndSet(false, true)) {
                    FacebookSdk.getExecutor().execute(new Wja3o2vx62(5));
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    @Nullable
    public static final Intent validateActivityIntent(@NotNull Context context, @Nullable Intent intent, @Nullable NativeAppInfo nativeAppInfo) {
        ResolveInfo resolveActivity;
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(context, "context");
            if (intent == null || (resolveActivity = context.getPackageManager().resolveActivity(intent, 0)) == null) {
                return null;
            }
            String str = resolveActivity.activityInfo.packageName;
            C8255OooO0o0.OooOO0o(str, "resolveInfo.activityInfo.packageName");
            if (!FacebookSignatureValidator.validateSignature(context, str)) {
                return null;
            }
            return intent;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    @Nullable
    public static final Intent validateServiceIntent(@NotNull Context context, @Nullable Intent intent, @Nullable NativeAppInfo nativeAppInfo) {
        ResolveInfo resolveService;
        Class<NativeProtocol> cls = NativeProtocol.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(context, "context");
            if (intent == null || (resolveService = context.getPackageManager().resolveService(intent, 0)) == null) {
                return null;
            }
            String str = resolveService.serviceInfo.packageName;
            C8255OooO0o0.OooOO0o(str, "resolveInfo.serviceInfo.packageName");
            if (!FacebookSignatureValidator.validateSignature(context, str)) {
                return null;
            }
            return intent;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public final ProtocolVersionQueryResult BsUTWEAMAI(List list, int[] iArr) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            updateAllAvailableProtocolVersionsAsync();
            if (list == null) {
                return ProtocolVersionQueryResult.Companion.createEmpty();
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                NativeAppInfo nativeAppInfo = (NativeAppInfo) it2.next();
                int computeLatestAvailableVersionFromVersionSpec = computeLatestAvailableVersionFromVersionSpec(nativeAppInfo.getAvailableVersions(), getLatestKnownVersion(), iArr);
                if (computeLatestAvailableVersionFromVersionSpec != -1) {
                    return ProtocolVersionQueryResult.Companion.create(nativeAppInfo, computeLatestAvailableVersionFromVersionSpec);
                }
            }
            return ProtocolVersionQueryResult.Companion.createEmpty();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:28:0x0083 */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0098 A[LOOP:0: B:36:0x0098->B:39:0x009e, LOOP_START, SYNTHETIC, Splitter:B:36:0x0098] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00b6 A[SYNTHETIC, Splitter:B:44:0x00b6] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00bf A[Catch:{ all -> 0x0047, all -> 0x00ba }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.TreeSet DxDJysLV5r(com.facebook.internal.NativeProtocol.NativeAppInfo r13) {
        /*
            r12 = this;
            java.lang.String r0 = "version"
            java.lang.String r1 = "Failed to query content resolver."
            boolean r2 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r12)
            r3 = 0
            if (r2 == 0) goto L_0x000c
            return r3
        L_0x000c:
            java.util.TreeSet r2 = new java.util.TreeSet     // Catch:{ all -> 0x00ba }
            r2.<init>()     // Catch:{ all -> 0x00ba }
            android.content.Context r4 = com.facebook.FacebookSdk.getApplicationContext()     // Catch:{ all -> 0x00ba }
            android.content.ContentResolver r5 = r4.getContentResolver()     // Catch:{ all -> 0x00ba }
            java.lang.String[] r7 = new java.lang.String[]{r0}     // Catch:{ all -> 0x00ba }
            java.lang.String r4 = "content://"
            boolean r6 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r12)     // Catch:{ all -> 0x00ba }
            if (r6 == 0) goto L_0x0027
        L_0x0025:
            r6 = r3
            goto L_0x004c
        L_0x0027:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0047 }
            r6.<init>(r4)     // Catch:{ all -> 0x0047 }
            java.lang.String r4 = r13.getPackage()     // Catch:{ all -> 0x0047 }
            r6.append(r4)     // Catch:{ all -> 0x0047 }
            java.lang.String r4 = ".provider.PlatformProvider/versions"
            r6.append(r4)     // Catch:{ all -> 0x0047 }
            java.lang.String r4 = r6.toString()     // Catch:{ all -> 0x0047 }
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch:{ all -> 0x0047 }
            java.lang.String r6 = "parse(CONTENT_SCHEME + a…ATFORM_PROVIDER_VERSIONS)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r6)     // Catch:{ all -> 0x0047 }
            r6 = r4
            goto L_0x004c
        L_0x0047:
            r4 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r4, r12)     // Catch:{ all -> 0x00ba }
            goto L_0x0025
        L_0x004c:
            android.content.Context r4 = com.facebook.FacebookSdk.getApplicationContext()     // Catch:{ all -> 0x006f }
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch:{ all -> 0x006f }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x006f }
            r8.<init>()     // Catch:{ all -> 0x006f }
            java.lang.String r13 = r13.getPackage()     // Catch:{ all -> 0x006f }
            r8.append(r13)     // Catch:{ all -> 0x006f }
            java.lang.String r13 = ".provider.PlatformProvider"
            r8.append(r13)     // Catch:{ all -> 0x006f }
            java.lang.String r13 = r8.toString()     // Catch:{ all -> 0x006f }
            r8 = 0
            android.content.pm.ProviderInfo r13 = r4.resolveContentProvider(r13, r8)     // Catch:{ RuntimeException -> 0x0072 }
            goto L_0x0079
        L_0x006f:
            r13 = move-exception
            r0 = r3
            goto L_0x00bd
        L_0x0072:
            r13 = move-exception
            java.lang.String r4 = TAG     // Catch:{ all -> 0x006f }
            android.util.Log.e(r4, r1, r13)     // Catch:{ all -> 0x006f }
            r13 = r3
        L_0x0079:
            if (r13 == 0) goto L_0x00b3
            r9 = 0
            r10 = 0
            r8 = 0
            android.database.Cursor r13 = r5.query(r6, r7, r8, r9, r10)     // Catch:{ NullPointerException -> 0x0090, SecurityException -> 0x008a, IllegalArgumentException -> 0x0083 }
            goto L_0x0096
        L_0x0083:
            java.lang.String r13 = TAG     // Catch:{ all -> 0x006f }
            android.util.Log.e(r13, r1)     // Catch:{ all -> 0x006f }
        L_0x0088:
            r13 = r3
            goto L_0x0096
        L_0x008a:
            java.lang.String r13 = TAG     // Catch:{ all -> 0x006f }
            android.util.Log.e(r13, r1)     // Catch:{ all -> 0x006f }
            goto L_0x0088
        L_0x0090:
            java.lang.String r13 = TAG     // Catch:{ all -> 0x006f }
            android.util.Log.e(r13, r1)     // Catch:{ all -> 0x006f }
            goto L_0x0088
        L_0x0096:
            if (r13 == 0) goto L_0x00b4
        L_0x0098:
            boolean r1 = r13.moveToNext()     // Catch:{ all -> 0x00ae }
            if (r1 == 0) goto L_0x00b4
            int r1 = r13.getColumnIndex(r0)     // Catch:{ all -> 0x00ae }
            int r1 = r13.getInt(r1)     // Catch:{ all -> 0x00ae }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x00ae }
            r2.add(r1)     // Catch:{ all -> 0x00ae }
            goto L_0x0098
        L_0x00ae:
            r0 = move-exception
            r11 = r0
            r0 = r13
            r13 = r11
            goto L_0x00bd
        L_0x00b3:
            r13 = r3
        L_0x00b4:
            if (r13 == 0) goto L_0x00bc
            r13.close()     // Catch:{ all -> 0x00ba }
            goto L_0x00bc
        L_0x00ba:
            r13 = move-exception
            goto L_0x00c3
        L_0x00bc:
            return r2
        L_0x00bd:
            if (r0 == 0) goto L_0x00c2
            r0.close()     // Catch:{ all -> 0x00ba }
        L_0x00c2:
            throw r13     // Catch:{ all -> 0x00ba }
        L_0x00c3:
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r13, r12)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.NativeProtocol.DxDJysLV5r(com.facebook.internal.NativeProtocol$NativeAppInfo):java.util.TreeSet");
    }

    public final ArrayList Wja3o2vx62() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            return OooOO0O.ooOO(new NativeAppInfo(), new NativeAppInfo());
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final Intent eyd3OXAZgV(NativeAppInfo nativeAppInfo, String str, Collection collection, String str2, boolean z, DefaultAudience defaultAudience, String str3, String str4, boolean z2, String str5, boolean z3, LoginTargetApp loginTargetApp, boolean z4, boolean z5, String str6) {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            String loginActivity = nativeAppInfo.getLoginActivity();
            if (loginActivity == null) {
                return null;
            }
            String str7 = str;
            Intent putExtra = new Intent().setClassName(nativeAppInfo.getPackage(), loginActivity).putExtra("client_id", str);
            C8255OooO0o0.OooOO0o(putExtra, "Intent()\n            .se…PP_ID_KEY, applicationId)");
            putExtra.putExtra(FACEBOOK_SDK_VERSION_KEY, FacebookSdk.getSdkVersion());
            if (!Utility.isNullOrEmpty((Collection<?>) collection)) {
                putExtra.putExtra("scope", TextUtils.join(",", collection));
            }
            if (!Utility.isNullOrEmpty(str2)) {
                String str8 = str2;
                putExtra.putExtra("e2e", str2);
            }
            String str9 = str3;
            putExtra.putExtra("state", str3);
            putExtra.putExtra(ServerProtocol.DIALOG_PARAM_RESPONSE_TYPE, nativeAppInfo.getResponseType());
            putExtra.putExtra("nonce", str6);
            putExtra.putExtra(ServerProtocol.DIALOG_PARAM_RETURN_SCOPES, "true");
            if (z) {
                putExtra.putExtra("default_audience", defaultAudience.getNativeProtocolAudience());
            }
            putExtra.putExtra(ServerProtocol.DIALOG_PARAM_LEGACY_OVERRIDE, FacebookSdk.getGraphApiVersion());
            String str10 = str4;
            putExtra.putExtra(ServerProtocol.DIALOG_PARAM_AUTH_TYPE, str4);
            if (z2) {
                putExtra.putExtra(ServerProtocol.DIALOG_PARAM_FAIL_ON_LOGGED_OUT, true);
            }
            String str11 = str5;
            putExtra.putExtra(ServerProtocol.DIALOG_PARAM_MESSENGER_PAGE_ID, str5);
            putExtra.putExtra(ServerProtocol.DIALOG_PARAM_RESET_MESSENGER_STATE, z3);
            if (z4) {
                putExtra.putExtra(ServerProtocol.DIALOG_PARAM_FX_APP, loginTargetApp.toString());
            }
            if (z5) {
                putExtra.putExtra(ServerProtocol.DIALOG_PARAM_SKIP_DEDUPE, true);
            }
            return putExtra;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }
}
