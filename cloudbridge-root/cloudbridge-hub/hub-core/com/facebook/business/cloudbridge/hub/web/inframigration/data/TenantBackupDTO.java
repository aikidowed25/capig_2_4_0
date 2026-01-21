/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.data;

import com.facebook.business.cloudbridge.hub.web.inframigration.data.BackupStatus;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.DatasetBackupDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/TenantBackupDTO;", "", "tenantId", "", "tenantName", "datasetBackups", "", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/DatasetBackupDTO;", "backupStatus", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/BackupStatus;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/BackupStatus;)V", "getBackupStatus", "()Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/BackupStatus;", "getDatasetBackups", "()Ljava/util/List;", "getTenantId", "()Ljava/lang/String;", "getTenantName", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantBackupDTO {
    @NotNull
    private final String tenantId;
    @NotNull
    private final String tenantName;
    @NotNull
    private final List<DatasetBackupDTO> datasetBackups;
    @NotNull
    private final BackupStatus backupStatus;

    public TenantBackupDTO(@NotNull String tenantId, @NotNull String tenantName, @NotNull List<DatasetBackupDTO> datasetBackups, @NotNull BackupStatus backupStatus) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)tenantName, (String)"tenantName");
        Intrinsics.checkNotNullParameter(datasetBackups, (String)"datasetBackups");
        Intrinsics.checkNotNullParameter((Object)((Object)backupStatus), (String)"backupStatus");
        this.tenantId = tenantId;
        this.tenantName = tenantName;
        this.datasetBackups = datasetBackups;
        this.backupStatus = backupStatus;
    }

    @NotNull
    public final String getTenantId() {
        return this.tenantId;
    }

    @NotNull
    public final String getTenantName() {
        return this.tenantName;
    }

    @NotNull
    public final List<DatasetBackupDTO> getDatasetBackups() {
        return this.datasetBackups;
    }

    @NotNull
    public final BackupStatus getBackupStatus() {
        return this.backupStatus;
    }
}

