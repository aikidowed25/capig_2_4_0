/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.DomainFilterStateDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0006H\u00c6\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\t\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DomainFilterDTO;", "", "domain", "", "pixelId", "filterState", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DomainFilterStateDTO;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DomainFilterStateDTO;)V", "getDomain", "()Ljava/lang/String;", "getFilterState", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DomainFilterStateDTO;", "id", "getId", "getPixelId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DomainFilterDTO {
    @NotNull
    private final String domain;
    @Nullable
    private final String pixelId;
    @NotNull
    private final DomainFilterStateDTO filterState;
    @NotNull
    private final String id;

    public DomainFilterDTO(@NotNull String domain, @Nullable String pixelId, @NotNull DomainFilterStateDTO filterState) {
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        Intrinsics.checkNotNullParameter((Object)((Object)filterState), (String)"filterState");
        this.domain = domain;
        this.pixelId = pixelId;
        this.filterState = filterState;
        String string = this.pixelId;
        if (string == null) {
            string = "global";
        }
        this.id = "DomainFilter:" + this.domain + ":" + string;
    }

    @NotNull
    public final String getDomain() {
        return this.domain;
    }

    @Nullable
    public final String getPixelId() {
        return this.pixelId;
    }

    @NotNull
    public final DomainFilterStateDTO getFilterState() {
        return this.filterState;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String component1() {
        return this.domain;
    }

    @Nullable
    public final String component2() {
        return this.pixelId;
    }

    @NotNull
    public final DomainFilterStateDTO component3() {
        return this.filterState;
    }

    @NotNull
    public final DomainFilterDTO copy(@NotNull String domain, @Nullable String pixelId, @NotNull DomainFilterStateDTO filterState) {
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        Intrinsics.checkNotNullParameter((Object)((Object)filterState), (String)"filterState");
        return new DomainFilterDTO(domain, pixelId, filterState);
    }

    public static /* synthetic */ DomainFilterDTO copy$default(DomainFilterDTO domainFilterDTO, String string, String string2, DomainFilterStateDTO domainFilterStateDTO, int n, Object object) {
        if ((n & 1) != 0) {
            string = domainFilterDTO.domain;
        }
        if ((n & 2) != 0) {
            string2 = domainFilterDTO.pixelId;
        }
        if ((n & 4) != 0) {
            domainFilterStateDTO = domainFilterDTO.filterState;
        }
        return domainFilterDTO.copy(string, string2, domainFilterStateDTO);
    }

    @NotNull
    public String toString() {
        return "DomainFilterDTO(domain=" + this.domain + ", pixelId=" + this.pixelId + ", filterState=" + this.filterState + ")";
    }

    public int hashCode() {
        int result = this.domain.hashCode();
        result = result * 31 + (this.pixelId == null ? 0 : this.pixelId.hashCode());
        result = result * 31 + this.filterState.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DomainFilterDTO)) {
            return false;
        }
        DomainFilterDTO domainFilterDTO = (DomainFilterDTO)other;
        if (!Intrinsics.areEqual((Object)this.domain, (Object)domainFilterDTO.domain)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pixelId, (Object)domainFilterDTO.pixelId)) {
            return false;
        }
        return this.filterState == domainFilterDTO.filterState;
    }
}

