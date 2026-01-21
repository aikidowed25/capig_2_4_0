/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.account;

import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/CreateTenantResponseDTO;", "", "tenant", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantDTO;", "invitationLink", "", "eventEnrichmentStatus", "(Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantDTO;Ljava/lang/String;Ljava/lang/String;)V", "getEventEnrichmentStatus", "()Ljava/lang/String;", "getInvitationLink", "getTenant", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantDTO;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CreateTenantResponseDTO {
    @NotNull
    private final TenantDTO tenant;
    @Nullable
    private final String invitationLink;
    @Nullable
    private final String eventEnrichmentStatus;

    public CreateTenantResponseDTO(@NotNull TenantDTO tenant, @Nullable String invitationLink, @Nullable String eventEnrichmentStatus) {
        Intrinsics.checkNotNullParameter((Object)tenant, (String)"tenant");
        this.tenant = tenant;
        this.invitationLink = invitationLink;
        this.eventEnrichmentStatus = eventEnrichmentStatus;
    }

    public /* synthetic */ CreateTenantResponseDTO(TenantDTO tenantDTO, String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string = null;
        }
        if ((n & 4) != 0) {
            string2 = null;
        }
        this(tenantDTO, string, string2);
    }

    @NotNull
    public final TenantDTO getTenant() {
        return this.tenant;
    }

    @Nullable
    public final String getInvitationLink() {
        return this.invitationLink;
    }

    @Nullable
    public final String getEventEnrichmentStatus() {
        return this.eventEnrichmentStatus;
    }

    @NotNull
    public final TenantDTO component1() {
        return this.tenant;
    }

    @Nullable
    public final String component2() {
        return this.invitationLink;
    }

    @Nullable
    public final String component3() {
        return this.eventEnrichmentStatus;
    }

    @NotNull
    public final CreateTenantResponseDTO copy(@NotNull TenantDTO tenant, @Nullable String invitationLink, @Nullable String eventEnrichmentStatus) {
        Intrinsics.checkNotNullParameter((Object)tenant, (String)"tenant");
        return new CreateTenantResponseDTO(tenant, invitationLink, eventEnrichmentStatus);
    }

    public static /* synthetic */ CreateTenantResponseDTO copy$default(CreateTenantResponseDTO createTenantResponseDTO, TenantDTO tenantDTO, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            tenantDTO = createTenantResponseDTO.tenant;
        }
        if ((n & 2) != 0) {
            string = createTenantResponseDTO.invitationLink;
        }
        if ((n & 4) != 0) {
            string2 = createTenantResponseDTO.eventEnrichmentStatus;
        }
        return createTenantResponseDTO.copy(tenantDTO, string, string2);
    }

    @NotNull
    public String toString() {
        return "CreateTenantResponseDTO(tenant=" + this.tenant + ", invitationLink=" + this.invitationLink + ", eventEnrichmentStatus=" + this.eventEnrichmentStatus + ")";
    }

    public int hashCode() {
        int result2 = this.tenant.hashCode();
        result2 = result2 * 31 + (this.invitationLink == null ? 0 : this.invitationLink.hashCode());
        result2 = result2 * 31 + (this.eventEnrichmentStatus == null ? 0 : this.eventEnrichmentStatus.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateTenantResponseDTO)) {
            return false;
        }
        CreateTenantResponseDTO createTenantResponseDTO = (CreateTenantResponseDTO)other;
        if (!Intrinsics.areEqual((Object)this.tenant, (Object)createTenantResponseDTO.tenant)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.invitationLink, (Object)createTenantResponseDTO.invitationLink)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.eventEnrichmentStatus, (Object)createTenantResponseDTO.eventEnrichmentStatus);
    }
}

