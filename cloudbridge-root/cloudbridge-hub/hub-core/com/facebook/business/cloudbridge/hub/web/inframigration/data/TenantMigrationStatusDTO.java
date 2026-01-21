/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.data;

import com.facebook.business.cloudbridge.hub.web.inframigration.data.DatasetMigrationStatusDTO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0012J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0006H\u00c6\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003J\t\u0010'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\fH\u00c6\u0003J\t\u0010)\u001a\u00020\fH\u00c6\u0003J\t\u0010*\u001a\u00020\fH\u00c6\u0003J\t\u0010+\u001a\u00020\u0010H\u00c6\u0003Ju\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010-\u001a\u00020\u00102\b\u0010.\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010/\u001a\u00020\fH\u00d6\u0001J\t\u00100\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\r\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001a\u00a8\u00061"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/TenantMigrationStatusDTO;", "", "tenantName", "", "tenantId", "tenantMigrationStatus", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationStatus;", "datasetsMigrationStatus", "", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/DatasetMigrationStatusDTO;", "message", "retryAttempts", "", "totalDatasetsCount", "migratedDatasetsCount", "hasCompleted1PDomainSetup", "", "newTenantId", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationStatus;Ljava/util/List;Ljava/lang/String;IIIZLjava/lang/String;)V", "getDatasetsMigrationStatus", "()Ljava/util/List;", "getHasCompleted1PDomainSetup", "()Z", "getMessage", "()Ljava/lang/String;", "getMigratedDatasetsCount", "()I", "getNewTenantId", "getRetryAttempts", "getTenantId", "getTenantMigrationStatus", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationStatus;", "getTenantName", "getTotalDatasetsCount", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantMigrationStatusDTO {
    @NotNull
    private final String tenantName;
    @NotNull
    private final String tenantId;
    @NotNull
    private final EntityMigrationStatus tenantMigrationStatus;
    @NotNull
    private final List<DatasetMigrationStatusDTO> datasetsMigrationStatus;
    @NotNull
    private final String message;
    private final int retryAttempts;
    private final int totalDatasetsCount;
    private final int migratedDatasetsCount;
    private final boolean hasCompleted1PDomainSetup;
    @Nullable
    private final String newTenantId;

    public TenantMigrationStatusDTO(@NotNull String tenantName, @NotNull String tenantId, @NotNull EntityMigrationStatus tenantMigrationStatus, @NotNull List<DatasetMigrationStatusDTO> datasetsMigrationStatus, @NotNull String message, int retryAttempts, int totalDatasetsCount, int migratedDatasetsCount, boolean hasCompleted1PDomainSetup, @Nullable String newTenantId) {
        Intrinsics.checkNotNullParameter((Object)tenantName, (String)"tenantName");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)tenantMigrationStatus, (String)"tenantMigrationStatus");
        Intrinsics.checkNotNullParameter(datasetsMigrationStatus, (String)"datasetsMigrationStatus");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.tenantName = tenantName;
        this.tenantId = tenantId;
        this.tenantMigrationStatus = tenantMigrationStatus;
        this.datasetsMigrationStatus = datasetsMigrationStatus;
        this.message = message;
        this.retryAttempts = retryAttempts;
        this.totalDatasetsCount = totalDatasetsCount;
        this.migratedDatasetsCount = migratedDatasetsCount;
        this.hasCompleted1PDomainSetup = hasCompleted1PDomainSetup;
        this.newTenantId = newTenantId;
    }

    public /* synthetic */ TenantMigrationStatusDTO(String string, String string2, EntityMigrationStatus entityMigrationStatus, List list, String string3, int n, int n2, int n3, boolean bl, String string4, int n4, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n4 & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n4 & 0x10) != 0) {
            string3 = "";
        }
        if ((n4 & 0x20) != 0) {
            n = 1;
        }
        if ((n4 & 0x40) != 0) {
            n2 = 0;
        }
        if ((n4 & 0x80) != 0) {
            n3 = 0;
        }
        if ((n4 & 0x100) != 0) {
            bl = false;
        }
        if ((n4 & 0x200) != 0) {
            string4 = null;
        }
        this(string, string2, entityMigrationStatus, list, string3, n, n2, n3, bl, string4);
    }

    @NotNull
    public final String getTenantName() {
        return this.tenantName;
    }

    @NotNull
    public final String getTenantId() {
        return this.tenantId;
    }

    @NotNull
    public final EntityMigrationStatus getTenantMigrationStatus() {
        return this.tenantMigrationStatus;
    }

    @NotNull
    public final List<DatasetMigrationStatusDTO> getDatasetsMigrationStatus() {
        return this.datasetsMigrationStatus;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final int getRetryAttempts() {
        return this.retryAttempts;
    }

    public final int getTotalDatasetsCount() {
        return this.totalDatasetsCount;
    }

    public final int getMigratedDatasetsCount() {
        return this.migratedDatasetsCount;
    }

    public final boolean getHasCompleted1PDomainSetup() {
        return this.hasCompleted1PDomainSetup;
    }

    @Nullable
    public final String getNewTenantId() {
        return this.newTenantId;
    }

    @NotNull
    public final String component1() {
        return this.tenantName;
    }

    @NotNull
    public final String component2() {
        return this.tenantId;
    }

    @NotNull
    public final EntityMigrationStatus component3() {
        return this.tenantMigrationStatus;
    }

    @NotNull
    public final List<DatasetMigrationStatusDTO> component4() {
        return this.datasetsMigrationStatus;
    }

    @NotNull
    public final String component5() {
        return this.message;
    }

    public final int component6() {
        return this.retryAttempts;
    }

    public final int component7() {
        return this.totalDatasetsCount;
    }

    public final int component8() {
        return this.migratedDatasetsCount;
    }

    public final boolean component9() {
        return this.hasCompleted1PDomainSetup;
    }

    @Nullable
    public final String component10() {
        return this.newTenantId;
    }

    @NotNull
    public final TenantMigrationStatusDTO copy(@NotNull String tenantName, @NotNull String tenantId, @NotNull EntityMigrationStatus tenantMigrationStatus, @NotNull List<DatasetMigrationStatusDTO> datasetsMigrationStatus, @NotNull String message, int retryAttempts, int totalDatasetsCount, int migratedDatasetsCount, boolean hasCompleted1PDomainSetup, @Nullable String newTenantId) {
        Intrinsics.checkNotNullParameter((Object)tenantName, (String)"tenantName");
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)tenantMigrationStatus, (String)"tenantMigrationStatus");
        Intrinsics.checkNotNullParameter(datasetsMigrationStatus, (String)"datasetsMigrationStatus");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new TenantMigrationStatusDTO(tenantName, tenantId, tenantMigrationStatus, datasetsMigrationStatus, message, retryAttempts, totalDatasetsCount, migratedDatasetsCount, hasCompleted1PDomainSetup, newTenantId);
    }

    public static /* synthetic */ TenantMigrationStatusDTO copy$default(TenantMigrationStatusDTO tenantMigrationStatusDTO, String string, String string2, EntityMigrationStatus entityMigrationStatus, List list, String string3, int n, int n2, int n3, boolean bl, String string4, int n4, Object object) {
        if ((n4 & 1) != 0) {
            string = tenantMigrationStatusDTO.tenantName;
        }
        if ((n4 & 2) != 0) {
            string2 = tenantMigrationStatusDTO.tenantId;
        }
        if ((n4 & 4) != 0) {
            entityMigrationStatus = tenantMigrationStatusDTO.tenantMigrationStatus;
        }
        if ((n4 & 8) != 0) {
            list = tenantMigrationStatusDTO.datasetsMigrationStatus;
        }
        if ((n4 & 0x10) != 0) {
            string3 = tenantMigrationStatusDTO.message;
        }
        if ((n4 & 0x20) != 0) {
            n = tenantMigrationStatusDTO.retryAttempts;
        }
        if ((n4 & 0x40) != 0) {
            n2 = tenantMigrationStatusDTO.totalDatasetsCount;
        }
        if ((n4 & 0x80) != 0) {
            n3 = tenantMigrationStatusDTO.migratedDatasetsCount;
        }
        if ((n4 & 0x100) != 0) {
            bl = tenantMigrationStatusDTO.hasCompleted1PDomainSetup;
        }
        if ((n4 & 0x200) != 0) {
            string4 = tenantMigrationStatusDTO.newTenantId;
        }
        return tenantMigrationStatusDTO.copy(string, string2, entityMigrationStatus, list, string3, n, n2, n3, bl, string4);
    }

    @NotNull
    public String toString() {
        return "TenantMigrationStatusDTO(tenantName=" + this.tenantName + ", tenantId=" + this.tenantId + ", tenantMigrationStatus=" + this.tenantMigrationStatus + ", datasetsMigrationStatus=" + this.datasetsMigrationStatus + ", message=" + this.message + ", retryAttempts=" + this.retryAttempts + ", totalDatasetsCount=" + this.totalDatasetsCount + ", migratedDatasetsCount=" + this.migratedDatasetsCount + ", hasCompleted1PDomainSetup=" + this.hasCompleted1PDomainSetup + ", newTenantId=" + this.newTenantId + ")";
    }

    public int hashCode() {
        int result2 = this.tenantName.hashCode();
        result2 = result2 * 31 + this.tenantId.hashCode();
        result2 = result2 * 31 + this.tenantMigrationStatus.hashCode();
        result2 = result2 * 31 + ((Object)this.datasetsMigrationStatus).hashCode();
        result2 = result2 * 31 + this.message.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.retryAttempts);
        result2 = result2 * 31 + Integer.hashCode(this.totalDatasetsCount);
        result2 = result2 * 31 + Integer.hashCode(this.migratedDatasetsCount);
        result2 = result2 * 31 + Boolean.hashCode(this.hasCompleted1PDomainSetup);
        result2 = result2 * 31 + (this.newTenantId == null ? 0 : this.newTenantId.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantMigrationStatusDTO)) {
            return false;
        }
        TenantMigrationStatusDTO tenantMigrationStatusDTO = (TenantMigrationStatusDTO)other;
        if (!Intrinsics.areEqual((Object)this.tenantName, (Object)tenantMigrationStatusDTO.tenantName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantId, (Object)tenantMigrationStatusDTO.tenantId)) {
            return false;
        }
        if (this.tenantMigrationStatus != tenantMigrationStatusDTO.tenantMigrationStatus) {
            return false;
        }
        if (!Intrinsics.areEqual(this.datasetsMigrationStatus, tenantMigrationStatusDTO.datasetsMigrationStatus)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.message, (Object)tenantMigrationStatusDTO.message)) {
            return false;
        }
        if (this.retryAttempts != tenantMigrationStatusDTO.retryAttempts) {
            return false;
        }
        if (this.totalDatasetsCount != tenantMigrationStatusDTO.totalDatasetsCount) {
            return false;
        }
        if (this.migratedDatasetsCount != tenantMigrationStatusDTO.migratedDatasetsCount) {
            return false;
        }
        if (this.hasCompleted1PDomainSetup != tenantMigrationStatusDTO.hasCompleted1PDomainSetup) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.newTenantId, (Object)tenantMigrationStatusDTO.newTenantId);
    }
}

