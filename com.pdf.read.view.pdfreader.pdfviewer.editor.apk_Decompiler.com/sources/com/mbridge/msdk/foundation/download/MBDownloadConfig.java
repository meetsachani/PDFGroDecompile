package com.mbridge.msdk.foundation.download;

import android.os.Handler;
import com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper;
import com.mbridge.msdk.foundation.download.utils.ILogger;
import com.mbridge.msdk.foundation.download.utils.Objects;

public class MBDownloadConfig {
    private Handler databaseHandler;
    private IDatabaseOpenHelper databaseHelper;
    private long defaultConnectTimeout;
    private long defaultPingInterval;
    private long defaultReadTimeout;
    private long defaultWriteTimeout;
    private ILogger logger;
    private int maxRequests;
    private int maxRequestsPerHost;

    public static final class Builder {
        /* access modifiers changed from: private */
        public Handler databaseHandler;
        /* access modifiers changed from: private */
        public IDatabaseOpenHelper databaseHelper;
        private String databaseName;
        private int databaseVersion;
        /* access modifiers changed from: private */
        public long defaultConnectTimeout;
        /* access modifiers changed from: private */
        public long defaultPingInterval;
        /* access modifiers changed from: private */
        public long defaultReadTimeout;
        /* access modifiers changed from: private */
        public long defaultWriteTimeout;
        /* access modifiers changed from: private */
        public ILogger logger;
        /* access modifiers changed from: private */
        public int maxRequests;
        /* access modifiers changed from: private */
        public int maxRequestsPerHost;
        private String tableName;

        public Builder() {
            this((MBDownloadConfig) null);
        }

        public MBDownloadConfig build() {
            return new MBDownloadConfig(this);
        }

        public Builder setDatabaseHandler(Handler handler) {
            this.databaseHandler = handler;
            return this;
        }

        public Builder setDatabaseOpenHelper(IDatabaseOpenHelper iDatabaseOpenHelper) {
            this.databaseHelper = iDatabaseOpenHelper;
            return this;
        }

        public Builder setDefaultConnectTimeout(long j) {
            this.defaultConnectTimeout = j;
            return this;
        }

        public Builder setDefaultPingInterval(long j) {
            this.defaultPingInterval = j;
            return this;
        }

        public Builder setDefaultReadTimeout(long j) {
            this.defaultReadTimeout = j;
            return this;
        }

        public Builder setDefaultWriteTimeout(long j) {
            this.defaultWriteTimeout = j;
            return this;
        }

        public Builder setLogger(ILogger iLogger) {
            this.logger = iLogger;
            return this;
        }

        public Builder setMaxRequests(int i) {
            this.maxRequests = i;
            return this;
        }

        public Builder setMaxRequestsPerHost(int i) {
            this.maxRequestsPerHost = i;
            return this;
        }

        public Builder(MBDownloadConfig mBDownloadConfig) {
            this.databaseName = "";
            this.databaseVersion = -1;
            this.defaultConnectTimeout = 20000;
            this.defaultPingInterval = 10;
            this.defaultReadTimeout = 20000;
            this.defaultWriteTimeout = 20000;
            this.logger = new ILogger() {
                public void log(String str, Exception exc) {
                }

                public void log(String str, String str2) {
                }
            };
            this.maxRequests = 64;
            this.maxRequestsPerHost = 20;
            this.tableName = Command.DEFAULT_DATABASE_TABLE_NAME;
            if (Objects.isNotNull(mBDownloadConfig)) {
                this.databaseHandler = mBDownloadConfig.getDatabaseHandler();
                this.logger = mBDownloadConfig.getLogger();
                this.defaultReadTimeout = mBDownloadConfig.getDefaultReadTimeout();
                this.defaultConnectTimeout = mBDownloadConfig.getDefaultConnectTimeout();
                this.maxRequests = mBDownloadConfig.getMaxRequests();
                this.defaultWriteTimeout = mBDownloadConfig.getDefaultWriteTimeout();
                this.maxRequests = mBDownloadConfig.getMaxRequests();
                this.maxRequestsPerHost = mBDownloadConfig.getMaxRequestsPerHost();
                this.defaultPingInterval = mBDownloadConfig.getDefaultPingInterval();
            }
        }
    }

    public static Builder newBuilder() {
        return new Builder((MBDownloadConfig) null);
    }

    public Handler getDatabaseHandler() {
        return this.databaseHandler;
    }

    public IDatabaseOpenHelper getDatabaseHelper() {
        return this.databaseHelper;
    }

    public long getDefaultConnectTimeout() {
        return this.defaultConnectTimeout;
    }

    public long getDefaultPingInterval() {
        return this.defaultPingInterval;
    }

    public long getDefaultReadTimeout() {
        return this.defaultReadTimeout;
    }

    public long getDefaultWriteTimeout() {
        return this.defaultWriteTimeout;
    }

    public ILogger getLogger() {
        return this.logger;
    }

    public int getMaxRequests() {
        return this.maxRequests;
    }

    public int getMaxRequestsPerHost() {
        return this.maxRequestsPerHost;
    }

    private MBDownloadConfig(Builder builder) {
        this.databaseHelper = builder.databaseHelper;
        this.logger = builder.logger;
        this.databaseHandler = builder.databaseHandler;
        this.defaultConnectTimeout = builder.defaultConnectTimeout;
        this.defaultReadTimeout = builder.defaultReadTimeout;
        this.defaultWriteTimeout = builder.defaultWriteTimeout;
        this.maxRequests = builder.maxRequests;
        this.maxRequestsPerHost = builder.maxRequestsPerHost;
        this.defaultPingInterval = builder.defaultPingInterval;
    }

    public static Builder newBuilder(MBDownloadConfig mBDownloadConfig) {
        return new Builder(mBDownloadConfig);
    }
}
