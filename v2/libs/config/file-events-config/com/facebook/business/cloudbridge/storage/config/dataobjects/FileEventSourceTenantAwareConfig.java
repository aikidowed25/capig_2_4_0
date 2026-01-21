/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.storage.CloudStorageService$CloudStorageProvider
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantSpecificConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.databind.PropertyNamingStrategies$UpperSnakeCaseStrategy
 *  com.fasterxml.jackson.databind.annotation.JsonNaming
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.infra.core.storage.CloudStorageService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CsvHeaderMapping;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomizedS3Config;
import com.facebook.business.cloudbridge.storage.config.dataobjects.JobStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantSpecificConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonNaming(value=PropertyNamingStrategies.UpperSnakeCaseStrategy.class)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\f\b\u0002\u0010\f\u001a\u00060\rj\u0002`\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0005H\u00c6\u0003J\t\u0010!\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\"\u001a\u00020\tH\u00c6\u0003J\t\u0010#\u001a\u00020\u000bH\u00c6\u0003J\r\u0010$\u001a\u00060\rj\u0002`\u000eH\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J_\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\f\b\u0002\u0010\f\u001a\u00060\rj\u0002`\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010(\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010*H\u00d6\u0003J\b\u0010+\u001a\u00020\u0005H\u0017J\t\u0010,\u001a\u00020-H\u00d6\u0001J\t\u0010.\u001a\u00020\u0005H\u00d6\u0001R\u0015\u0010\f\u001a\u00060\rj\u0002`\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019\u00a8\u0006/"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/FileEventSourceTenantAwareConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantSpecificConfigObject;", "enabled", "", "filePrefixPattern", "", "customizedS3Config", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomizedS3Config;", "headerMapping", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CsvHeaderMapping;", "jobStatus", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobStatus;", "cloudStorageProvider", "Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageService$CloudStorageProvider;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/StorageProvider;", "isHostManaged", "tenantSpecificFolder", "(ZLjava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomizedS3Config;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CsvHeaderMapping;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobStatus;Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageService$CloudStorageProvider;ZLjava/lang/String;)V", "getCloudStorageProvider", "()Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageService$CloudStorageProvider;", "getCustomizedS3Config", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomizedS3Config;", "getEnabled", "()Z", "getFilePrefixPattern", "()Ljava/lang/String;", "getHeaderMapping", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CsvHeaderMapping;", "getJobStatus", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobStatus;", "getTenantSpecificFolder", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.file-events-config.jar-java17"})
public final class FileEventSourceTenantAwareConfig
extends TenantSpecificConfigObject {
    private final boolean enabled;
    @NotNull
    private final String filePrefixPattern;
    @NotNull
    private final CustomizedS3Config customizedS3Config;
    @NotNull
    private final CsvHeaderMapping headerMapping;
    @NotNull
    private final JobStatus jobStatus;
    @NotNull
    private final CloudStorageService.CloudStorageProvider cloudStorageProvider;
    private final boolean isHostManaged;
    @Nullable
    private final String tenantSpecificFolder;

    public FileEventSourceTenantAwareConfig(boolean enabled, @NotNull String filePrefixPattern, @NotNull CustomizedS3Config customizedS3Config, @NotNull CsvHeaderMapping headerMapping, @NotNull JobStatus jobStatus, @NotNull CloudStorageService.CloudStorageProvider cloudStorageProvider, boolean isHostManaged, @Nullable String tenantSpecificFolder) {
        Intrinsics.checkNotNullParameter((Object)filePrefixPattern, (String)"filePrefixPattern");
        Intrinsics.checkNotNullParameter((Object)customizedS3Config, (String)"customizedS3Config");
        Intrinsics.checkNotNullParameter((Object)headerMapping, (String)"headerMapping");
        Intrinsics.checkNotNullParameter((Object)jobStatus, (String)"jobStatus");
        Intrinsics.checkNotNullParameter((Object)cloudStorageProvider, (String)"cloudStorageProvider");
        this.enabled = enabled;
        this.filePrefixPattern = filePrefixPattern;
        this.customizedS3Config = customizedS3Config;
        this.headerMapping = headerMapping;
        this.jobStatus = jobStatus;
        this.cloudStorageProvider = cloudStorageProvider;
        this.isHostManaged = isHostManaged;
        this.tenantSpecificFolder = tenantSpecificFolder;
    }

    public /* synthetic */ FileEventSourceTenantAwareConfig(boolean bl, String string, CustomizedS3Config customizedS3Config, CsvHeaderMapping csvHeaderMapping, JobStatus jobStatus, CloudStorageService.CloudStorageProvider cloudStorageProvider, boolean bl2, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            string = "";
        }
        if ((n & 4) != 0) {
            customizedS3Config = new CustomizedS3Config(null, null, null, null, 15, null);
        }
        if ((n & 8) != 0) {
            csvHeaderMapping = new CsvHeaderMapping(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x3FFFFFFF, null);
        }
        if ((n & 0x10) != 0) {
            jobStatus = new JobStatus(null, null, null, 7, null);
        }
        if ((n & 0x20) != 0) {
            cloudStorageProvider = CloudStorageService.CloudStorageProvider.UNSET;
        }
        if ((n & 0x40) != 0) {
            bl2 = false;
        }
        if ((n & 0x80) != 0) {
            string2 = null;
        }
        this(bl, string, customizedS3Config, csvHeaderMapping, jobStatus, cloudStorageProvider, bl2, string2);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final String getFilePrefixPattern() {
        return this.filePrefixPattern;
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
    public final JobStatus getJobStatus() {
        return this.jobStatus;
    }

    @NotNull
    public final CloudStorageService.CloudStorageProvider getCloudStorageProvider() {
        return this.cloudStorageProvider;
    }

    public final boolean isHostManaged() {
        return this.isHostManaged;
    }

    @Nullable
    public final String getTenantSpecificFolder() {
        return this.tenantSpecificFolder;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "FILE_EVENT_SOURCE_TENANT_AWARE_CONFIG";
    }

    public final boolean component1() {
        return this.enabled;
    }

    @NotNull
    public final String component2() {
        return this.filePrefixPattern;
    }

    @NotNull
    public final CustomizedS3Config component3() {
        return this.customizedS3Config;
    }

    @NotNull
    public final CsvHeaderMapping component4() {
        return this.headerMapping;
    }

    @NotNull
    public final JobStatus component5() {
        return this.jobStatus;
    }

    @NotNull
    public final CloudStorageService.CloudStorageProvider component6() {
        return this.cloudStorageProvider;
    }

    public final boolean component7() {
        return this.isHostManaged;
    }

    @Nullable
    public final String component8() {
        return this.tenantSpecificFolder;
    }

    @NotNull
    public final FileEventSourceTenantAwareConfig copy(boolean enabled, @NotNull String filePrefixPattern, @NotNull CustomizedS3Config customizedS3Config, @NotNull CsvHeaderMapping headerMapping, @NotNull JobStatus jobStatus, @NotNull CloudStorageService.CloudStorageProvider cloudStorageProvider, boolean isHostManaged, @Nullable String tenantSpecificFolder) {
        Intrinsics.checkNotNullParameter((Object)filePrefixPattern, (String)"filePrefixPattern");
        Intrinsics.checkNotNullParameter((Object)customizedS3Config, (String)"customizedS3Config");
        Intrinsics.checkNotNullParameter((Object)headerMapping, (String)"headerMapping");
        Intrinsics.checkNotNullParameter((Object)jobStatus, (String)"jobStatus");
        Intrinsics.checkNotNullParameter((Object)cloudStorageProvider, (String)"cloudStorageProvider");
        return new FileEventSourceTenantAwareConfig(enabled, filePrefixPattern, customizedS3Config, headerMapping, jobStatus, cloudStorageProvider, isHostManaged, tenantSpecificFolder);
    }

    public static /* synthetic */ FileEventSourceTenantAwareConfig copy$default(FileEventSourceTenantAwareConfig fileEventSourceTenantAwareConfig, boolean bl, String string, CustomizedS3Config customizedS3Config, CsvHeaderMapping csvHeaderMapping, JobStatus jobStatus, CloudStorageService.CloudStorageProvider cloudStorageProvider, boolean bl2, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            bl = fileEventSourceTenantAwareConfig.enabled;
        }
        if ((n & 2) != 0) {
            string = fileEventSourceTenantAwareConfig.filePrefixPattern;
        }
        if ((n & 4) != 0) {
            customizedS3Config = fileEventSourceTenantAwareConfig.customizedS3Config;
        }
        if ((n & 8) != 0) {
            csvHeaderMapping = fileEventSourceTenantAwareConfig.headerMapping;
        }
        if ((n & 0x10) != 0) {
            jobStatus = fileEventSourceTenantAwareConfig.jobStatus;
        }
        if ((n & 0x20) != 0) {
            cloudStorageProvider = fileEventSourceTenantAwareConfig.cloudStorageProvider;
        }
        if ((n & 0x40) != 0) {
            bl2 = fileEventSourceTenantAwareConfig.isHostManaged;
        }
        if ((n & 0x80) != 0) {
            string2 = fileEventSourceTenantAwareConfig.tenantSpecificFolder;
        }
        return fileEventSourceTenantAwareConfig.copy(bl, string, customizedS3Config, csvHeaderMapping, jobStatus, cloudStorageProvider, bl2, string2);
    }

    @NotNull
    public String toString() {
        return "FileEventSourceTenantAwareConfig(enabled=" + this.enabled + ", filePrefixPattern=" + this.filePrefixPattern + ", customizedS3Config=" + this.customizedS3Config + ", headerMapping=" + this.headerMapping + ", jobStatus=" + this.jobStatus + ", cloudStorageProvider=" + this.cloudStorageProvider + ", isHostManaged=" + this.isHostManaged + ", tenantSpecificFolder=" + this.tenantSpecificFolder + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.enabled);
        result = result * 31 + this.filePrefixPattern.hashCode();
        result = result * 31 + this.customizedS3Config.hashCode();
        result = result * 31 + this.headerMapping.hashCode();
        result = result * 31 + this.jobStatus.hashCode();
        result = result * 31 + this.cloudStorageProvider.hashCode();
        result = result * 31 + Boolean.hashCode(this.isHostManaged);
        result = result * 31 + (this.tenantSpecificFolder == null ? 0 : this.tenantSpecificFolder.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileEventSourceTenantAwareConfig)) {
            return false;
        }
        FileEventSourceTenantAwareConfig fileEventSourceTenantAwareConfig = (FileEventSourceTenantAwareConfig)((Object)other);
        if (this.enabled != fileEventSourceTenantAwareConfig.enabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.filePrefixPattern, (Object)fileEventSourceTenantAwareConfig.filePrefixPattern)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.customizedS3Config, (Object)fileEventSourceTenantAwareConfig.customizedS3Config)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.headerMapping, (Object)fileEventSourceTenantAwareConfig.headerMapping)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.jobStatus, (Object)fileEventSourceTenantAwareConfig.jobStatus)) {
            return false;
        }
        if (this.cloudStorageProvider != fileEventSourceTenantAwareConfig.cloudStorageProvider) {
            return false;
        }
        if (this.isHostManaged != fileEventSourceTenantAwareConfig.isHostManaged) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.tenantSpecificFolder, (Object)fileEventSourceTenantAwareConfig.tenantSpecificFolder);
    }

    public FileEventSourceTenantAwareConfig() {
        this(false, null, null, null, null, null, false, null, 255, null);
    }
}

