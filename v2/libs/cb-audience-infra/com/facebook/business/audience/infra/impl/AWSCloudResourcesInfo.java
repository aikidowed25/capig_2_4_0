/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.CloudResourcesInfo
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.infra.impl;

import com.facebook.business.audience.infra.CloudResourcesInfo;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u0006\u0010\f\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/audience/infra/impl/AWSCloudResourcesInfo;", "Lcom/facebook/business/audience/infra/CloudResourcesInfo;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "getAudienceDeliveryStreamName", "", "getDatabaseBucket", "getDatabaseLocation", "getDatabaseName", "getTableLocation", "tableName", "getWorkgroupName", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
public final class AWSCloudResourcesInfo
implements CloudResourcesInfo {
    @NotNull
    private final ClusterMetadata clusterMetadata;

    @Inject
    public AWSCloudResourcesInfo(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.clusterMetadata = clusterMetadata;
    }

    @NotNull
    public String getAudienceDeliveryStreamName() {
        return "audience_data_delivery_" + this.clusterMetadata.getClusterName() + "_d0";
    }

    @NotNull
    public String getDatabaseName() {
        return "sgw_database_" + this.clusterMetadata.getClusterName();
    }

    @NotNull
    public final String getWorkgroupName() {
        return "sgw_workgroup_" + this.clusterMetadata.getClusterName();
    }

    private final String getDatabaseBucket() {
        return "s3://sgw-database-bucket-" + this.clusterMetadata.getClusterName();
    }

    @NotNull
    public String getDatabaseLocation() {
        return this.getDatabaseBucket() + "/sgw_database";
    }

    @NotNull
    public String getTableLocation(@NotNull String tableName) {
        Intrinsics.checkNotNullParameter((Object)tableName, (String)"tableName");
        if (!(((CharSequence)tableName).length() > 0)) {
            String string = "Failed requirement.";
            throw new IllegalArgumentException(string.toString());
        }
        return this.getDatabaseBucket() + "/sgw_database/tables/" + tableName;
    }
}

