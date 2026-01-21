/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.storage.CloudStorageService$CloudStorageProvider
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CsvHeaderMapping
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CustomizedS3Config
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.JobStatus
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data;

import com.facebook.business.cloudbridge.infra.core.storage.CloudStorageService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CsvHeaderMapping;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomizedS3Config;
import com.facebook.business.cloudbridge.storage.config.dataobjects.JobStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\f\b\u0002\u0010\f\u001a\u00060\rj\u0002`\u000e\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\tH\u00c6\u0003J\t\u0010 \u001a\u00020\u000bH\u00c6\u0003J\r\u0010!\u001a\u00060\rj\u0002`\u000eH\u00c6\u0003JI\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\f\b\u0002\u0010\f\u001a\u00060\rj\u0002`\u000eH\u00c6\u0001J\u0013\u0010#\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010%\u001a\u00020&H\u00d6\u0001J\t\u0010'\u001a\u00020\tH\u00d6\u0001R\u0015\u0010\f\u001a\u00060\rj\u0002`\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u00a8\u0006("}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/FileEventSourceConfigDTO;", "", "enabled", "", "customizedS3Config", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomizedS3Config;", "headerMapping", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CsvHeaderMapping;", "filePrefixPattern", "", "jobStatus", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobStatus;", "cloudStorageProvider", "Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageService$CloudStorageProvider;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/StorageProvider;", "(ZLcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomizedS3Config;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CsvHeaderMapping;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobStatus;Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageService$CloudStorageProvider;)V", "getCloudStorageProvider", "()Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageService$CloudStorageProvider;", "getCustomizedS3Config", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomizedS3Config;", "getEnabled", "()Z", "getFilePrefixPattern", "()Ljava/lang/String;", "getHeaderMapping", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CsvHeaderMapping;", "getJobStatus", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class FileEventSourceConfigDTO {
    private final boolean enabled;
    @NotNull
    private final CustomizedS3Config customizedS3Config;
    @NotNull
    private final CsvHeaderMapping headerMapping;
    @NotNull
    private final String filePrefixPattern;
    @NotNull
    private final JobStatus jobStatus;
    @NotNull
    private final CloudStorageService.CloudStorageProvider cloudStorageProvider;

    public FileEventSourceConfigDTO(boolean enabled, @NotNull CustomizedS3Config customizedS3Config, @NotNull CsvHeaderMapping headerMapping, @NotNull String filePrefixPattern, @NotNull JobStatus jobStatus, @NotNull CloudStorageService.CloudStorageProvider cloudStorageProvider) {
        Intrinsics.checkNotNullParameter((Object)customizedS3Config, (String)"customizedS3Config");
        Intrinsics.checkNotNullParameter((Object)headerMapping, (String)"headerMapping");
        Intrinsics.checkNotNullParameter((Object)filePrefixPattern, (String)"filePrefixPattern");
        Intrinsics.checkNotNullParameter((Object)jobStatus, (String)"jobStatus");
        Intrinsics.checkNotNullParameter((Object)cloudStorageProvider, (String)"cloudStorageProvider");
        this.enabled = enabled;
        this.customizedS3Config = customizedS3Config;
        this.headerMapping = headerMapping;
        this.filePrefixPattern = filePrefixPattern;
        this.jobStatus = jobStatus;
        this.cloudStorageProvider = cloudStorageProvider;
    }

    public /* synthetic */ FileEventSourceConfigDTO(boolean bl, CustomizedS3Config customizedS3Config, CsvHeaderMapping csvHeaderMapping, String string, JobStatus jobStatus, CloudStorageService.CloudStorageProvider cloudStorageProvider, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            customizedS3Config = new CustomizedS3Config(null, null, null, null, 15, null);
        }
        if ((n & 4) != 0) {
            csvHeaderMapping = new CsvHeaderMapping(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x3FFFFFFF, null);
        }
        if ((n & 0x10) != 0) {
            jobStatus = new JobStatus(null, null, null, 7, null);
        }
        if ((n & 0x20) != 0) {
            cloudStorageProvider = CloudStorageService.CloudStorageProvider.UNSET;
        }
        this(bl, customizedS3Config, csvHeaderMapping, string, jobStatus, cloudStorageProvider);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final CustomizedS3Config getCustomizedS3Config() {
        return this.customizedS3Config;
    }

    @NotNull
    public final CsvHeaderMapping getHeaderMapping() {
        return this.headerMapping;
    }

    @NotNull
    public final String getFilePrefixPattern() {
        return this.filePrefixPattern;
    }

    @NotNull
    public final JobStatus getJobStatus() {
        return this.jobStatus;
    }

    @NotNull
    public final CloudStorageService.CloudStorageProvider getCloudStorageProvider() {
        return this.cloudStorageProvider;
    }

    public final boolean component1() {
        return this.enabled;
    }

    @NotNull
    public final CustomizedS3Config component2() {
        return this.customizedS3Config;
    }

    @NotNull
    public final CsvHeaderMapping component3() {
        return this.headerMapping;
    }

    @NotNull
    public final String component4() {
        return this.filePrefixPattern;
    }

    @NotNull
    public final JobStatus component5() {
        return this.jobStatus;
    }

    @NotNull
    public final CloudStorageService.CloudStorageProvider component6() {
        return this.cloudStorageProvider;
    }

    @NotNull
    public final FileEventSourceConfigDTO copy(boolean enabled, @NotNull CustomizedS3Config customizedS3Config, @NotNull CsvHeaderMapping headerMapping, @NotNull String filePrefixPattern, @NotNull JobStatus jobStatus, @NotNull CloudStorageService.CloudStorageProvider cloudStorageProvider) {
        Intrinsics.checkNotNullParameter((Object)customizedS3Config, (String)"customizedS3Config");
        Intrinsics.checkNotNullParameter((Object)headerMapping, (String)"headerMapping");
        Intrinsics.checkNotNullParameter((Object)filePrefixPattern, (String)"filePrefixPattern");
        Intrinsics.checkNotNullParameter((Object)jobStatus, (String)"jobStatus");
        Intrinsics.checkNotNullParameter((Object)cloudStorageProvider, (String)"cloudStorageProvider");
        return new FileEventSourceConfigDTO(enabled, customizedS3Config, headerMapping, filePrefixPattern, jobStatus, cloudStorageProvider);
    }

    public static /* synthetic */ FileEventSourceConfigDTO copy$default(FileEventSourceConfigDTO fileEventSourceConfigDTO, boolean bl, CustomizedS3Config customizedS3Config, CsvHeaderMapping csvHeaderMapping, String string, JobStatus jobStatus, CloudStorageService.CloudStorageProvider cloudStorageProvider, int n, Object object) {
        if ((n & 1) != 0) {
            bl = fileEventSourceConfigDTO.enabled;
        }
        if ((n & 2) != 0) {
            customizedS3Config = fileEventSourceConfigDTO.customizedS3Config;
        }
        if ((n & 4) != 0) {
            csvHeaderMapping = fileEventSourceConfigDTO.headerMapping;
        }
        if ((n & 8) != 0) {
            string = fileEventSourceConfigDTO.filePrefixPattern;
        }
        if ((n & 0x10) != 0) {
            jobStatus = fileEventSourceConfigDTO.jobStatus;
        }
        if ((n & 0x20) != 0) {
            cloudStorageProvider = fileEventSourceConfigDTO.cloudStorageProvider;
        }
        return fileEventSourceConfigDTO.copy(bl, customizedS3Config, csvHeaderMapping, string, jobStatus, cloudStorageProvider);
    }

    @NotNull
    public String toString() {
        return "FileEventSourceConfigDTO(enabled=" + this.enabled + ", customizedS3Config=" + this.customizedS3Config + ", headerMapping=" + this.headerMapping + ", filePrefixPattern=" + this.filePrefixPattern + ", jobStatus=" + this.jobStatus + ", cloudStorageProvider=" + this.cloudStorageProvider + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.enabled);
        result2 = result2 * 31 + this.customizedS3Config.hashCode();
        result2 = result2 * 31 + this.headerMapping.hashCode();
        result2 = result2 * 31 + this.filePrefixPattern.hashCode();
        result2 = result2 * 31 + this.jobStatus.hashCode();
        result2 = result2 * 31 + this.cloudStorageProvider.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileEventSourceConfigDTO)) {
            return false;
        }
        FileEventSourceConfigDTO fileEventSourceConfigDTO = (FileEventSourceConfigDTO)other;
        if (this.enabled != fileEventSourceConfigDTO.enabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.customizedS3Config, (Object)fileEventSourceConfigDTO.customizedS3Config)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.headerMapping, (Object)fileEventSourceConfigDTO.headerMapping)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.filePrefixPattern, (Object)fileEventSourceConfigDTO.filePrefixPattern)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.jobStatus, (Object)fileEventSourceConfigDTO.jobStatus)) {
            return false;
        }
        return this.cloudStorageProvider == fileEventSourceConfigDTO.cloudStorageProvider;
    }
}

