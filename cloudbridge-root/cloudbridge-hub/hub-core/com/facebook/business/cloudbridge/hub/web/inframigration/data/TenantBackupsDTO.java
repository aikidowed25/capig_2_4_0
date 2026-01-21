/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.data;

import com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantBackupDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0006H\u00c6\u0003J7\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/TenantBackupsDTO;", "", "tenantBackups", "", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/TenantBackupDTO;", "tenantBackupsSuccessCount", "", "tenantBackupsFailedCount", "tenantBackupsInProgressCount", "(Ljava/util/List;III)V", "getTenantBackups", "()Ljava/util/List;", "getTenantBackupsFailedCount", "()I", "getTenantBackupsInProgressCount", "getTenantBackupsSuccessCount", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantBackupsDTO {
    @NotNull
    private final List<TenantBackupDTO> tenantBackups;
    private final int tenantBackupsSuccessCount;
    private final int tenantBackupsFailedCount;
    private final int tenantBackupsInProgressCount;

    public TenantBackupsDTO(@NotNull List<TenantBackupDTO> tenantBackups2, int tenantBackupsSuccessCount, int tenantBackupsFailedCount, int tenantBackupsInProgressCount) {
        Intrinsics.checkNotNullParameter(tenantBackups2, (String)"tenantBackups");
        this.tenantBackups = tenantBackups2;
        this.tenantBackupsSuccessCount = tenantBackupsSuccessCount;
        this.tenantBackupsFailedCount = tenantBackupsFailedCount;
        this.tenantBackupsInProgressCount = tenantBackupsInProgressCount;
    }

    @NotNull
    public final List<TenantBackupDTO> getTenantBackups() {
        return this.tenantBackups;
    }

    public final int getTenantBackupsSuccessCount() {
        return this.tenantBackupsSuccessCount;
    }

    public final int getTenantBackupsFailedCount() {
        return this.tenantBackupsFailedCount;
    }

    public final int getTenantBackupsInProgressCount() {
        return this.tenantBackupsInProgressCount;
    }

    @NotNull
    public final List<TenantBackupDTO> component1() {
        return this.tenantBackups;
    }

    public final int component2() {
        return this.tenantBackupsSuccessCount;
    }

    public final int component3() {
        return this.tenantBackupsFailedCount;
    }

    public final int component4() {
        return this.tenantBackupsInProgressCount;
    }

    @NotNull
    public final TenantBackupsDTO copy(@NotNull List<TenantBackupDTO> tenantBackups2, int tenantBackupsSuccessCount, int tenantBackupsFailedCount, int tenantBackupsInProgressCount) {
        Intrinsics.checkNotNullParameter(tenantBackups2, (String)"tenantBackups");
        return new TenantBackupsDTO(tenantBackups2, tenantBackupsSuccessCount, tenantBackupsFailedCount, tenantBackupsInProgressCount);
    }

    public static /* synthetic */ TenantBackupsDTO copy$default(TenantBackupsDTO tenantBackupsDTO, List list, int n, int n2, int n3, int n4, Object object) {
        if ((n4 & 1) != 0) {
            list = tenantBackupsDTO.tenantBackups;
        }
        if ((n4 & 2) != 0) {
            n = tenantBackupsDTO.tenantBackupsSuccessCount;
        }
        if ((n4 & 4) != 0) {
            n2 = tenantBackupsDTO.tenantBackupsFailedCount;
        }
        if ((n4 & 8) != 0) {
            n3 = tenantBackupsDTO.tenantBackupsInProgressCount;
        }
        return tenantBackupsDTO.copy(list, n, n2, n3);
    }

    @NotNull
    public String toString() {
        return "TenantBackupsDTO(tenantBackups=" + this.tenantBackups + ", tenantBackupsSuccessCount=" + this.tenantBackupsSuccessCount + ", tenantBackupsFailedCount=" + this.tenantBackupsFailedCount + ", tenantBackupsInProgressCount=" + this.tenantBackupsInProgressCount + ")";
    }

    public int hashCode() {
        int result2 = ((Object)this.tenantBackups).hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.tenantBackupsSuccessCount);
        result2 = result2 * 31 + Integer.hashCode(this.tenantBackupsFailedCount);
        result2 = result2 * 31 + Integer.hashCode(this.tenantBackupsInProgressCount);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantBackupsDTO)) {
            return false;
        }
        TenantBackupsDTO tenantBackupsDTO = (TenantBackupsDTO)other;
        if (!Intrinsics.areEqual(this.tenantBackups, tenantBackupsDTO.tenantBackups)) {
            return false;
        }
        if (this.tenantBackupsSuccessCount != tenantBackupsDTO.tenantBackupsSuccessCount) {
            return false;
        }
        if (this.tenantBackupsFailedCount != tenantBackupsDTO.tenantBackupsFailedCount) {
            return false;
        }
        return this.tenantBackupsInProgressCount == tenantBackupsDTO.tenantBackupsInProgressCount;
    }
}

