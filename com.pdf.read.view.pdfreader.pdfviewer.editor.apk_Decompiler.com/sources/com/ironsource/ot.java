package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.mediationsdk.server.ServerURL;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.qt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.firebase.EventKeys;
import java.util.ArrayList;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

public final class ot {
    private final at a(Context context, ft ftVar, vs vsVar) {
        try {
            String a = ftVar.a(context);
            if (TextUtils.isEmpty(a)) {
                a = ftVar.b(context);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "using custom identifier", 1);
            }
            String str = a;
            IronSourceSegment d = ftVar.d();
            ArrayList<Pair<String, String>> segmentData = d != null ? d.getSegmentData() : null;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            String sendPostRequest = HttpFunctions.sendPostRequest(ServerURL.buildInitURL(context, vsVar.d(), vsVar.f(), str, (String) null, true, segmentData, false), yi.a().toString(), (p.c) new C4762BsUTWEAMAI(ref$ObjectRef, 16));
            if (sendPostRequest == null) {
                IronLog.INTERNAL.warning("serverResponseString is null");
                return new at(a((String) ref$ObjectRef.element));
            }
            if (ftVar.e()) {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("encrypt");
                JSONObject jSONObject = new JSONObject(sendPostRequest);
                String optString = jSONObject.optString(qt.n);
                if (TextUtils.isEmpty(optString)) {
                    ironLog.warning("encryptedResponse is empty - return null");
                    return new at(new ps(2100, ss.h));
                }
                boolean optBoolean = jSONObject.optBoolean("compression", false);
                C8255OooO0o0.OooOO0o(optString, "encryptedResponse");
                sendPostRequest = a(optString, optBoolean);
                if (TextUtils.isEmpty(sendPostRequest)) {
                    ironLog.warning("encoded response invalid - return null");
                    ftVar.f();
                    return new at(new ps(ps.f, ss.g));
                }
            }
            qt qtVar = new qt(context, vsVar.d(), vsVar.f(), sendPostRequest);
            qtVar.a(qt.a.SERVER);
            if (qtVar.p()) {
                return new at(new ws(qtVar));
            }
            IronLog.INTERNAL.warning("response invalid - return null");
            return new at(new ps(ps.e, "serverResponseIsNotValid"));
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog ironLog2 = IronLog.INTERNAL;
            ironLog2.warning("exception = " + e);
            return new at(e instanceof JSONException ? new ps(ps.e, "serverResponseIsNotValid") : new ps(510, "internal error"));
        }
    }

    private final at b(Context context, ft ftVar, vs vsVar) {
        at a = a(context, ftVar, vsVar);
        if (a.c()) {
            return a;
        }
        IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
        logger.log(ironSourceTag, "Null or invalid response. Trying to get cached response", 0);
        qt a2 = ftVar.a(context, vsVar.d());
        if (a2 == null) {
            return a;
        }
        at atVar = new at(new ws(a2));
        IronSourceError buildUsingCachedConfigurationError = ErrorBuilder.buildUsingCachedConfigurationError(vsVar.d(), vsVar.f());
        IronSourceLoggerManager logger2 = IronSourceLoggerManager.getLogger();
        logger2.log(ironSourceTag, buildUsingCachedConfigurationError + ": " + atVar.b(), 1);
        ftVar.g();
        return atVar;
    }

    private final ps a(String str) {
        ps psVar;
        if (str == null) {
            psVar = new ps(ps.d, "noServerResponse");
        }
        return psVar;
    }

    private final String a(String str, boolean z) {
        String decryptAndDecompress = z ? IronSourceAES.decryptAndDecompress(mb.b().c(), str) : IronSourceAES.decode(mb.b().c(), str);
        C8255OooO0o0.OooOO0o(decryptAndDecompress, "{\n      IronSourceAES.de… encryptedResponse)\n    }");
        return decryptAndDecompress;
    }

    public final void a(@NotNull Context context, @NotNull vs vsVar, @NotNull ft ftVar, @NotNull ts tsVar) {
        ps a;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(vsVar, "request");
        C8255OooO0o0.OooOOO0(ftVar, EventKeys.tools);
        C8255OooO0o0.OooOOO0(tsVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        String f = vsVar.f();
        if (f == null) {
            f = "";
        }
        ftVar.a("userId", f);
        ftVar.a("appKey", vsVar.d());
        ftVar.c().i(vsVar.f());
        ftVar.a();
        at b2 = b(context, ftVar, vsVar);
        if (b2.b() != null) {
            ns nsVar = new ns(b2.b());
            if (b2.c()) {
                tsVar.a(nsVar);
                return;
            }
            a = new ps(ps.e, "serverResponseIsNotValid");
        } else {
            a = b2.a();
            if (a == null) {
                a = new ps(510, "unknown error");
            }
        }
        tsVar.a(a);
    }

    /* access modifiers changed from: private */
    public static final void a(Ref$ObjectRef ref$ObjectRef, String str) {
        C8255OooO0o0.OooOOO0(ref$ObjectRef, "$reason");
        C8255OooO0o0.OooOOO0(str, "errorMessage");
        ref$ObjectRef.element = str;
    }
}
