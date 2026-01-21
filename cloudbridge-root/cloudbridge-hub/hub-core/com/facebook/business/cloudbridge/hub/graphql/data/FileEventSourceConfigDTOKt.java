/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CustomizedS3Config
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.FileEventSourceTenantAwareConfig
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.data;

import com.facebook.business.cloudbridge.hub.graphql.data.FileEventSourceConfigDTO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomizedS3Config;
import com.facebook.business.cloudbridge.storage.config.dataobjects.FileEventSourceTenantAwareConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u00a8\u0006\u0004"}, d2={"fromConfig", "Lcom/facebook/business/cloudbridge/hub/graphql/data/FileEventSourceConfigDTO;", "fileEventSourceConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/FileEventSourceTenantAwareConfig;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class FileEventSourceConfigDTOKt {
    @NotNull
    public static final FileEventSourceConfigDTO fromConfig(@NotNull FileEventSourceTenantAwareConfig fileEventSourceConfig) {
        Intrinsics.checkNotNullParameter((Object)fileEventSourceConfig, (String)"fileEventSourceConfig");
        CustomizedS3Config storageConfig = fileEventSourceConfig.getCustomizedS3Config();
        String string = storageConfig.getAccessKey();
        String string2 = storageConfig.getBucket();
        String string3 = storageConfig.getRegion();
        return new FileEventSourceConfigDTO(fileEventSourceConfig.getEnabled(), new CustomizedS3Config(string3, string2, string, null, 8, null), fileEventSourceConfig.getHeaderMapping(), fileEventSourceConfig.getFilePrefixPattern(), fileEventSourceConfig.getJobStatus(), fileEventSourceConfig.getCloudStorageProvider());
    }
}

