package com.mbridge.msdk.click;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.entity.a;
import com.mbridge.msdk.click.o;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.s0;
import java.util.concurrent.Semaphore;

public class m {
    public static String a(CampaignEx campaignEx, String str) {
        return str;
    }

    public static void a(CampaignEx campaignEx, JumpLoaderResult jumpLoaderResult, a aVar, String str, String str2, Context context, o.f fVar, k kVar, Semaphore semaphore) {
        JumpLoaderResult jumpLoaderResult2 = jumpLoaderResult;
        a aVar2 = aVar;
        k kVar2 = kVar;
        if (s0.a.b(jumpLoaderResult.getUrl()) || 200 != aVar2.f || TextUtils.isEmpty(jumpLoaderResult.getContent()) || jumpLoaderResult.getContent().contains("EXCEPTION_CAMPAIGN_NOT_ACTIVE")) {
            if (aVar2 != null) {
                jumpLoaderResult.setType(1);
                jumpLoaderResult.setExceptionMsg(aVar2.h);
                jumpLoaderResult.setStatusCode(aVar2.f);
                jumpLoaderResult.setHeader(aVar.a());
                jumpLoaderResult.setContent(aVar2.g);
            }
            String url = jumpLoaderResult.getUrl();
            if (s0.a.b(url)) {
                jumpLoaderResult.setCode(1);
                jumpLoaderResult.setUrl(url);
                jumpLoaderResult.setjumpDone(true);
            } else {
                jumpLoaderResult.setCode(2);
                jumpLoaderResult.setUrl(url);
            }
            if (kVar2 != null) {
                kVar2.a(jumpLoaderResult);
                return;
            }
            return;
        }
        jumpLoaderResult.setType(2);
        if (!TextUtils.isEmpty(jumpLoaderResult.getContent())) {
            new o().a(str, str2, context, jumpLoaderResult.getUrl(), jumpLoaderResult.getContent(), fVar);
        } else {
            try {
                new o().a(str, str2, context, jumpLoaderResult.getUrl(), fVar);
            } catch (Exception unused) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("TAG", "webview spider start error");
                }
            }
        }
        semaphore.acquireUninterruptibly();
    }

    public static boolean a(String str, CampaignEx campaignEx, JumpLoaderResult jumpLoaderResult) {
        if (s0.a.b(jumpLoaderResult.getUrl())) {
            jumpLoaderResult.setCode(1);
            jumpLoaderResult.setUrl(str);
            jumpLoaderResult.setjumpDone(true);
            return true;
        }
        jumpLoaderResult.setCode(2);
        jumpLoaderResult.setUrl(str);
        return false;
    }
}
