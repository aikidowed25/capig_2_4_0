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
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.DomainFilterDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/UpdateDomainFilterResultDTO;", "", "updatedFilter", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DomainFilterDTO;", "(Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DomainFilterDTO;)V", "getUpdatedFilter", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DomainFilterDTO;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class UpdateDomainFilterResultDTO {
    @Nullable
    private final DomainFilterDTO updatedFilter;

    public UpdateDomainFilterResultDTO(@Nullable DomainFilterDTO updatedFilter) {
        this.updatedFilter = updatedFilter;
    }

    public /* synthetic */ UpdateDomainFilterResultDTO(DomainFilterDTO domainFilterDTO, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            domainFilterDTO = null;
        }
        this(domainFilterDTO);
    }

    @Nullable
    public final DomainFilterDTO getUpdatedFilter() {
        return this.updatedFilter;
    }

    @Nullable
    public final DomainFilterDTO component1() {
        return this.updatedFilter;
    }

    @NotNull
    public final UpdateDomainFilterResultDTO copy(@Nullable DomainFilterDTO updatedFilter) {
        return new UpdateDomainFilterResultDTO(updatedFilter);
    }

    public static /* synthetic */ UpdateDomainFilterResultDTO copy$default(UpdateDomainFilterResultDTO updateDomainFilterResultDTO, DomainFilterDTO domainFilterDTO, int n, Object object) {
        if ((n & 1) != 0) {
            domainFilterDTO = updateDomainFilterResultDTO.updatedFilter;
        }
        return updateDomainFilterResultDTO.copy(domainFilterDTO);
    }

    @NotNull
    public String toString() {
        return "UpdateDomainFilterResultDTO(updatedFilter=" + this.updatedFilter + ")";
    }

    public int hashCode() {
        return this.updatedFilter == null ? 0 : this.updatedFilter.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateDomainFilterResultDTO)) {
            return false;
        }
        UpdateDomainFilterResultDTO updateDomainFilterResultDTO = (UpdateDomainFilterResultDTO)other;
        return Intrinsics.areEqual((Object)this.updatedFilter, (Object)updateDomainFilterResultDTO.updatedFilter);
    }

    public UpdateDomainFilterResultDTO() {
        this(null, 1, null);
    }
}

