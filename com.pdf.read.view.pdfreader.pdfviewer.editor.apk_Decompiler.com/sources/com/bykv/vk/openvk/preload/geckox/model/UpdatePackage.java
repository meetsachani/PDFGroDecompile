package com.bykv.vk.openvk.preload.geckox.model;

import com.bykv.vk.openvk.preload.a.a.b;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class UpdatePackage {
    private String accessKey;
    @b(a = "channel")
    private String channel;
    @b(a = "channel_index")
    private int channelIndex;
    @b(a = "content")
    private Content content;
    @b(a = "group_name")
    private String groupName;
    private long localVersion;
    @b(a = "package_type")
    private int packageType;
    @b(a = "package_version")
    private long version;

    public static class Content {
        /* access modifiers changed from: private */
        @b(a = "package")
        public Package fullPackage;
        /* access modifiers changed from: private */
        @b(a = "patch")
        public Package patch;
        /* access modifiers changed from: private */
        @b(a = "strategies")
        public Strategy strategy;
    }

    public static final class FileType {
        public static final int COMPRESSED_FILE = 0;
        public static final int MY_ARCHIVE_FILE = 2;
        public static final int UNCOMPRESSED_FILE = 1;
    }

    public static class Package {
        @b(a = "id")
        long id;
        @b(a = "size")
        long length;
        @b(a = "md5")
        String md5;
        @Deprecated
        String url;
        @b(a = "url_list")
        List<String> urlList;

        public Package() {
        }

        public long getId() {
            return this.id;
        }

        public long getLength() {
            return this.length;
        }

        public String getMd5() {
            return this.md5;
        }

        public String getUrl() {
            return this.url;
        }

        public List<String> getUrlList() {
            return this.urlList;
        }

        public void setId(int i) {
            this.id = (long) i;
        }

        public void setMd5(String str) {
            this.md5 = str;
        }

        public void setUrl(String str) {
            this.url = str;
        }

        public void setUrlList(List<String> list) {
            this.urlList = list;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Package{url='");
            sb.append(this.url);
            sb.append("', md5='");
            return C2371HISPj7KHQ7.OooO0oO(sb, this.md5, "'}");
        }

        public Package(int i, List<String> list, String str) {
            this.id = (long) i;
            this.urlList = list;
            this.md5 = str;
        }
    }

    public static class Strategy {
        @b(a = "del_if_download_failed")
        private boolean deleteIfFail;
        @b(a = "del_old_pkg_before_download")
        private boolean deleteOldPackageBeforeDownload;
        @b(a = "need_unzip")
        private boolean needUnzip;

        public Strategy(int i) {
            this.deleteIfFail = i != 1 ? false : true;
        }

        public boolean isDeleteIfFail() {
            return this.deleteIfFail;
        }

        public boolean isDeleteOldPackageBeforeDownload() {
            return this.deleteOldPackageBeforeDownload;
        }

        public boolean isNeedUnzip() {
            return this.needUnzip;
        }

        public void setDeleteIfFail(boolean z) {
            this.deleteIfFail = z;
        }

        public void setDeleteOldPackageBeforeDownload(boolean z) {
            this.deleteOldPackageBeforeDownload = z;
        }

        public void setNeedUnzip(boolean z) {
            this.needUnzip = z;
        }
    }

    public UpdatePackage() {
    }

    public String getAccessKey() {
        return this.accessKey;
    }

    public String getChannel() {
        return this.channel;
    }

    public int getChannelIndex() {
        return this.channelIndex;
    }

    public Package getFullPackage() {
        return this.content.fullPackage;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public long getLocalVersion() {
        return this.localVersion;
    }

    public int getPackageType() {
        return this.packageType;
    }

    public Package getPatch() {
        return this.content.patch;
    }

    public Strategy getStrategy() {
        return this.content.strategy;
    }

    public long getVersion() {
        return this.version;
    }

    public boolean isFullUpdate() {
        return getFullPackage() != null && getFullPackage().getUrlList().size() > 0;
    }

    public boolean isPatchUpdate() {
        return getPatch() != null && getPatch().getUrlList().size() > 0;
    }

    public void setAccessKey(String str) {
        this.accessKey = str;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public void setChannelIndex(int i) {
        this.channelIndex = i;
    }

    public void setFullPackage(Package packageR) {
        Package unused = this.content.fullPackage = packageR;
    }

    public void setGroupName(String str) {
        this.groupName = str;
    }

    public void setLocalVersion(long j) {
        this.localVersion = j;
    }

    public void setPatch(Package packageR) {
        Package unused = this.content.patch = packageR;
    }

    public void setStrategy(Strategy strategy) {
        Strategy unused = this.content.strategy = strategy;
    }

    public void setVersion(long j) {
        this.version = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UpdatePackage{version=");
        sb.append(this.version);
        sb.append(", channel='");
        sb.append(this.channel);
        sb.append("', content=");
        sb.append(this.content);
        sb.append(", packageType=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.packageType, '}');
    }

    public UpdatePackage(long j, String str, Package packageR, Package packageR2) {
        this.version = j;
        this.channel = str;
        Content content2 = new Content();
        this.content = content2;
        Package unused = content2.fullPackage = packageR;
        Package unused2 = this.content.patch = packageR2;
    }
}
