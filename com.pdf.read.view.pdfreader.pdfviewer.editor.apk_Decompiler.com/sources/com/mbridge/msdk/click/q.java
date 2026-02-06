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

public class q {
    public static String a(CampaignEx campaignEx, String str) {
        return str;
    }

    public static void a(CampaignEx campaignEx, JumpLoaderResult jumpLoaderResult, a aVar, String str, String str2, Context context, o.f fVar, Semaphore semaphore) {
        JumpLoaderResult jumpLoaderResult2 = jumpLoaderResult;
        a aVar2 = aVar;
        if (a(jumpLoaderResult.getUrl()) || 200 != aVar2.f || TextUtils.isEmpty(jumpLoaderResult.getContent()) || jumpLoaderResult.getContent().contains("EXCEPTION_CAMPAIGN_NOT_ACTIVE")) {
            if (aVar2 != null) {
                jumpLoaderResult.setType(1);
                jumpLoaderResult.setExceptionMsg(aVar2.h);
                jumpLoaderResult.setStatusCode(aVar2.f);
                jumpLoaderResult.setHeader(aVar.a());
                jumpLoaderResult.setContent(aVar2.g);
            }
            CampaignEx campaignEx2 = campaignEx;
            a(jumpLoaderResult.getUrl(), campaignEx, jumpLoaderResult);
            return;
        }
        jumpLoaderResult.setType(2);
        if (!TextUtils.isEmpty(jumpLoaderResult.getContent())) {
            new o().a(str, str2, context, jumpLoaderResult.getUrl(), jumpLoaderResult.getContent(), fVar);
        } else {
            try {
                new o().a(str, str2, context, jumpLoaderResult.getUrl(), fVar);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("WebViewSpiderLoaderDiff", e.getMessage());
                }
            }
        }
        semaphore.acquireUninterruptibly();
    }

    private static boolean a(String str) {
        return s0.a.b(str);
    }

    public static boolean a(String str, CampaignEx campaignEx, JumpLoaderResult jumpLoaderResult) {
        if (campaignEx != null) {
            campaignEx.getLinkType();
        }
        if (a(str)) {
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
