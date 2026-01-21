/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.inframigration;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000b\u001a\u00020\fH\u00d6\u0001J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/HandleDuplicateTenantsResultDTO;", "", "tenantsDuplicateMigrationActionUpdated", "", "(Z)V", "getTenantsDuplicateMigrationActionUpdated", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class HandleDuplicateTenantsResultDTO {
    private final boolean tenantsDuplicateMigrationActionUpdated;

    public HandleDuplicateTenantsResultDTO(boolean tenantsDuplicateMigrationActionUpdated) {
        this.tenantsDuplicateMigrationActionUpdated = tenantsDuplicateMigrationActionUpdated;
    }

    public final boolean getTenantsDuplicateMigrationActionUpdated() {
        return this.tenantsDuplicateMigrationActionUpdated;
    }

    public final boolean component1() {
        return this.tenantsDuplicateMigrationActionUpdated;
    }

    @NotNull
    public final HandleDuplicateTenantsResultDTO copy(boolean tenantsDuplicateMigrationActionUpdated) {
        return new HandleDuplicateTenantsResultDTO(tenantsDuplicateMigrationActionUpdated);
    }

    public static /* synthetic */ HandleDuplicateTenantsResultDTO copy$default(HandleDuplicateTenantsResultDTO handleDuplicateTenantsResultDTO, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = handleDuplicateTenantsResultDTO.tenantsDuplicateMigrationActionUpdated;
        }
        return handleDuplicateTenantsResultDTO.copy(bl);
    }

    @NotNull
    public String toString() {
        return "HandleDuplicateTenantsResultDTO(tenantsDuplicateMigrationActionUpdated=" + this.tenantsDuplicateMigrationActionUpdated + ")";
    }

    public int hashCode() {
        return Boolean.hashCode(this.tenantsDuplicateMigrationActionUpdated);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HandleDuplicateTenantsResultDTO)) {
            return false;
        }
        HandleDuplicateTenantsResultDTO handleDuplicateTenantsResultDTO = (HandleDuplicateTenantsResultDTO)other;
        return this.tenantsDuplicateMigrationActionUpdated == handleDuplicateTenantsResultDTO.tenantsDuplicateMigrationActionUpdated;
    }
}

