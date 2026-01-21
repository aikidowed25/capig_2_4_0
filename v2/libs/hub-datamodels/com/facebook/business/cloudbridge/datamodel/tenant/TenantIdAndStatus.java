/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.datamodel.tenant;

import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/datamodel/tenant/TenantIdAndStatus;", "", "tenantId", "", "status", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantStatus;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantStatus;)V", "getStatus", "()Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantStatus;", "getTenantId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
public final class TenantIdAndStatus {
    @NotNull
    private final String tenantId;
    @NotNull
    private final TenantStatus status;

    public TenantIdAndStatus(@NotNull String tenantId, @NotNull TenantStatus status) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        this.tenantId = tenantId;
        this.status = status;
    }

    @NotNull
    public final String getTenantId() {
        return this.tenantId;
    }

    @NotNull
    public final TenantStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final String component1() {
        return this.tenantId;
    }

    @NotNull
    public final TenantStatus component2() {
        return this.status;
    }

    @NotNull
    public final TenantIdAndStatus copy(@NotNull String tenantId, @NotNull TenantStatus status) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        return new TenantIdAndStatus(tenantId, status);
    }

    public static /* synthetic */ TenantIdAndStatus copy$default(TenantIdAndStatus tenantIdAndStatus, String string, TenantStatus tenantStatus, int n, Object object) {
        if ((n & 1) != 0) {
            string = tenantIdAndStatus.tenantId;
        }
        if ((n & 2) != 0) {
            tenantStatus = tenantIdAndStatus.status;
        }
        return tenantIdAndStatus.copy(string, tenantStatus);
    }

    @NotNull
    public String toString() {
        return "TenantIdAndStatus(tenantId=" + this.tenantId + ", status=" + this.status + ")";
    }

    public int hashCode() {
        int result = this.tenantId.hashCode();
        result = result * 31 + this.status.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantIdAndStatus)) {
            return false;
        }
        TenantIdAndStatus tenantIdAndStatus = (TenantIdAndStatus)other;
        if (!Intrinsics.areEqual((Object)this.tenantId, (Object)tenantIdAndStatus.tenantId)) {
            return false;
        }
        return this.status == tenantIdAndStatus.status;
    }
}

