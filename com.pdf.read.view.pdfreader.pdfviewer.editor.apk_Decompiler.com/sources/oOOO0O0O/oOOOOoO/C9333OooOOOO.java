package oOOO0O0O.oOOOOoo;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: oOOO0O0O.oOOOOoo.OooOOOO  reason: case insensitive filesystem */
public final class C9333OooOOOO implements Interceptor {
    private final C9325OooO0o0 cache;
    private final Map<String, Lock> locks = new HashMap();

    public C9333OooOOOO(C9325OooO0o0 oooO0o0) {
        this.cache = oooO0o0;
    }

    public final Response HISPj7KHQ7(String str, Interceptor.Chain chain) {
        ResponseBody responseBody;
        int i;
        ResponseBody responseBody2 = (ResponseBody) this.cache.DxDJysLV5r(ResponseBody.class, str);
        if (responseBody2 == null) {
            C7543eyd3OXAZgV.Wja3o2vx62("CachingInterceptor", "Response not cached, loading it from the network. | %s", str);
            Response proceed = chain.proceed(chain.request());
            if (proceed.isSuccessful()) {
                MediaType contentType = proceed.body().contentType();
                byte[] bytes = proceed.body().bytes();
                this.cache.Wja3o2vx62(ResponseBody.create(contentType, bytes), str);
                responseBody = ResponseBody.create(contentType, bytes);
            } else {
                C7543eyd3OXAZgV.Wja3o2vx62("CachingInterceptor", "Unable to load data from network. | %s", str);
                responseBody = proceed.body();
            }
            i = proceed.code();
        } else {
            ResponseBody responseBody3 = responseBody2;
            i = 200;
            responseBody = responseBody3;
        }
        Request request = chain.request();
        Response.Builder builder = new Response.Builder();
        if (responseBody != null) {
            builder.body(responseBody);
        } else {
            C7543eyd3OXAZgV.OyIbF7L6XB("CachingInterceptor", "Response body is null", new Object[0]);
        }
        return builder.code(i).message(request.method()).request(request).protocol(Protocol.HTTP_1_1).build();
    }

    public final Response intercept(Interceptor.Chain chain) {
        Lock lock;
        String httpUrl = chain.request().url().toString();
        synchronized (this.locks) {
            try {
                if (this.locks.containsKey(httpUrl)) {
                    lock = this.locks.get(httpUrl);
                } else {
                    lock = new ReentrantLock();
                    this.locks.put(httpUrl, lock);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        try {
            lock.lock();
            return HISPj7KHQ7(httpUrl, chain);
        } finally {
            lock.unlock();
        }
    }
}
