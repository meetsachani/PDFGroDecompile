package com.mbridge.msdk.foundation.download.core;

import android.content.Context;
import android.database.Cursor;
import com.mbridge.msdk.foundation.download.MBDownloadConfig;
import com.mbridge.msdk.foundation.download.database.DatabaseHelper;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import com.mbridge.msdk.foundation.download.utils.ILogger;
import com.mbridge.msdk.foundation.download.utils.Objects;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.thrid.okhttp.h;
import com.mbridge.msdk.thrid.okhttp.internal.c;
import com.mbridge.msdk.thrid.okhttp.l;
import com.mbridge.msdk.thrid.okhttp.t;
import com.mbridge.msdk.thrid.okhttp.u;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class GlobalComponent {
    private static volatile GlobalComponent INSTANCE;
    private int byteBufferSize = 4096;
    private MBDownloadConfig config;
    private Context context;
    private IDatabaseHelper databaseHelper;
    private String databaseTableName = DownloadModel.TABLE_NAME;
    private ILogger logger;
    private volatile t okHttpClient;

    private GlobalComponent() {
    }

    public static GlobalComponent getInstance() {
        if (Objects.isNull(INSTANCE)) {
            synchronized (GlobalComponent.class) {
                try {
                    if (Objects.isNull(INSTANCE)) {
                        INSTANCE = new GlobalComponent();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return INSTANCE;
    }

    public int getByteBufferSize() {
        return this.byteBufferSize;
    }

    public Context getContext() {
        return this.context;
    }

    public IDatabaseHelper getDatabaseHelper() {
        return this.databaseHelper;
    }

    public String getDatabaseTableName() {
        return this.databaseTableName;
    }

    public ILogger getLogger() {
        if (this.logger == null) {
            this.logger = new ILogger() {
                public void log(String str, String str2) {
                    o0.a(str, str2);
                }

                public void log(String str, Exception exc) {
                    o0.a(str, exc.getMessage());
                }
            };
        }
        return this.logger;
    }

    public t getOkHttpClient() {
        if (this.okHttpClient == null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(u.HTTP_1_1);
            l lVar = new l(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), c.a("OkHttp Dispatcher", false)));
            lVar.a(this.config.getMaxRequests());
            lVar.b(this.config.getMaxRequestsPerHost());
            t.b bVar = new t.b();
            long defaultConnectTimeout = this.config.getDefaultConnectTimeout();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.okHttpClient = bVar.b(defaultConnectTimeout, timeUnit).d(this.config.getDefaultConnectTimeout(), timeUnit).e(this.config.getDefaultWriteTimeout(), timeUnit).a(lVar).c(this.config.getDefaultPingInterval(), timeUnit).a(true).a(new h(32, 5, TimeUnit.MINUTES)).a((List<u>) arrayList).a();
        }
        return this.okHttpClient;
    }

    public void initialize(Context context2, MBDownloadConfig mBDownloadConfig) {
        this.context = context2.getApplicationContext();
        this.logger = mBDownloadConfig.getLogger();
        this.config = mBDownloadConfig;
        if (mBDownloadConfig.getDatabaseHandler() == null || mBDownloadConfig.getDatabaseHelper() == null) {
            this.databaseHelper = new IDatabaseHelper() {
                public void clear() {
                }

                public void find(String str, String str2, IDatabaseHelper.IDatabaseListener iDatabaseListener) {
                }

                public List<DownloadModel> findAll() {
                    return null;
                }

                public void findByDownloadUrl(String str, IDatabaseHelper.IDatabaseListener iDatabaseListener) {
                }

                public List<DownloadModel> getUnwantedModels(long j) {
                    return null;
                }

                public void insert(DownloadModel downloadModel) {
                }

                public Cursor rawQuery(String str, String[] strArr) {
                    return null;
                }

                public void remove(String str) {
                }

                public void update(DownloadModel downloadModel, String str) {
                }

                public void updateProgress(String str, String str2, DownloadModel downloadModel) {
                }

                public void updateUnzipResource(String str, String str2, long j) {
                }

                public void remove(String str, String str2) {
                }
            };
        } else {
            this.databaseHelper = new DatabaseHelper(context2, mBDownloadConfig.getDatabaseHandler(), mBDownloadConfig.getDatabaseHelper());
        }
    }
}
