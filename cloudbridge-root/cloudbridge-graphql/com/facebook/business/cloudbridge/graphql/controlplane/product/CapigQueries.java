/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.DnsCNameResolver
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.DomainConfigQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PartnerDomainNameQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PartnerIntegrationsQuery
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.graphql.controlplane.product;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.DnsCNameResolver;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.DomainConfigQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PartnerDomainNameQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PartnerIntegrationsQuery;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u000bH\u00c6\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020#H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/product/CapigQueries;", "", "dnsCNameResolver", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/DnsCNameResolver;", "partnerIntegrationsQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PartnerIntegrationsQuery;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "partnerDomainNameQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PartnerDomainNameQuery;", "domainConfigQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/DomainConfigQuery;", "(Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/DnsCNameResolver;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PartnerIntegrationsQuery;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PartnerDomainNameQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/DomainConfigQuery;)V", "getClusterMetadata", "()Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "getDnsCNameResolver", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/DnsCNameResolver;", "getDomainConfigQuery", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/DomainConfigQuery;", "getPartnerDomainNameQuery", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PartnerDomainNameQuery;", "getPartnerIntegrationsQuery", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PartnerIntegrationsQuery;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class CapigQueries {
    @NotNull
    private final DnsCNameResolver dnsCNameResolver;
    @NotNull
    private final PartnerIntegrationsQuery partnerIntegrationsQuery;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final PartnerDomainNameQuery partnerDomainNameQuery;
    @NotNull
    private final DomainConfigQuery domainConfigQuery;

    @Inject
    public CapigQueries(@NotNull DnsCNameResolver dnsCNameResolver, @NotNull PartnerIntegrationsQuery partnerIntegrationsQuery, @NotNull ClusterMetadata clusterMetadata, @NotNull PartnerDomainNameQuery partnerDomainNameQuery, @NotNull DomainConfigQuery domainConfigQuery) {
        Intrinsics.checkNotNullParameter((Object)dnsCNameResolver, (String)"dnsCNameResolver");
        Intrinsics.checkNotNullParameter((Object)partnerIntegrationsQuery, (String)"partnerIntegrationsQuery");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)partnerDomainNameQuery, (String)"partnerDomainNameQuery");
        Intrinsics.checkNotNullParameter((Object)domainConfigQuery, (String)"domainConfigQuery");
        this.dnsCNameResolver = dnsCNameResolver;
        this.partnerIntegrationsQuery = partnerIntegrationsQuery;
        this.clusterMetadata = clusterMetadata;
        this.partnerDomainNameQuery = partnerDomainNameQuery;
        this.domainConfigQuery = domainConfigQuery;
    }

    @NotNull
    public final DnsCNameResolver getDnsCNameResolver() {
        return this.dnsCNameResolver;
    }

    @NotNull
    public final PartnerIntegrationsQuery getPartnerIntegrationsQuery() {
        return this.partnerIntegrationsQuery;
    }

    @NotNull
    public final ClusterMetadata getClusterMetadata() {
        return this.clusterMetadata;
    }

    @NotNull
    public final PartnerDomainNameQuery getPartnerDomainNameQuery() {
        return this.partnerDomainNameQuery;
    }

    @NotNull
    public final DomainConfigQuery getDomainConfigQuery() {
        return this.domainConfigQuery;
    }

    @NotNull
    public final DnsCNameResolver component1() {
        return this.dnsCNameResolver;
    }

    @NotNull
    public final PartnerIntegrationsQuery component2() {
        return this.partnerIntegrationsQuery;
    }

    @NotNull
    public final ClusterMetadata component3() {
        return this.clusterMetadata;
    }

    @NotNull
    public final PartnerDomainNameQuery component4() {
        return this.partnerDomainNameQuery;
    }

    @NotNull
    public final DomainConfigQuery component5() {
        return this.domainConfigQuery;
    }

    @NotNull
    public final CapigQueries copy(@NotNull DnsCNameResolver dnsCNameResolver, @NotNull PartnerIntegrationsQuery partnerIntegrationsQuery, @NotNull ClusterMetadata clusterMetadata, @NotNull PartnerDomainNameQuery partnerDomainNameQuery, @NotNull DomainConfigQuery domainConfigQuery) {
        Intrinsics.checkNotNullParameter((Object)dnsCNameResolver, (String)"dnsCNameResolver");
        Intrinsics.checkNotNullParameter((Object)partnerIntegrationsQuery, (String)"partnerIntegrationsQuery");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)partnerDomainNameQuery, (String)"partnerDomainNameQuery");
        Intrinsics.checkNotNullParameter((Object)domainConfigQuery, (String)"domainConfigQuery");
        return new CapigQueries(dnsCNameResolver, partnerIntegrationsQuery, clusterMetadata, partnerDomainNameQuery, domainConfigQuery);
    }

    public static /* synthetic */ CapigQueries copy$default(CapigQueries capigQueries, DnsCNameResolver dnsCNameResolver, PartnerIntegrationsQuery partnerIntegrationsQuery, ClusterMetadata clusterMetadata, PartnerDomainNameQuery partnerDomainNameQuery, DomainConfigQuery domainConfigQuery, int n, Object object) {
        if ((n & 1) != 0) {
            dnsCNameResolver = capigQueries.dnsCNameResolver;
        }
        if ((n & 2) != 0) {
            partnerIntegrationsQuery = capigQueries.partnerIntegrationsQuery;
        }
        if ((n & 4) != 0) {
            clusterMetadata = capigQueries.clusterMetadata;
        }
        if ((n & 8) != 0) {
            partnerDomainNameQuery = capigQueries.partnerDomainNameQuery;
        }
        if ((n & 0x10) != 0) {
            domainConfigQuery = capigQueries.domainConfigQuery;
        }
        return capigQueries.copy(dnsCNameResolver, partnerIntegrationsQuery, clusterMetadata, partnerDomainNameQuery, domainConfigQuery);
    }

    @NotNull
    public String toString() {
        return "CapigQueries(dnsCNameResolver=" + this.dnsCNameResolver + ", partnerIntegrationsQuery=" + this.partnerIntegrationsQuery + ", clusterMetadata=" + this.clusterMetadata + ", partnerDomainNameQuery=" + this.partnerDomainNameQuery + ", domainConfigQuery=" + this.domainConfigQuery + ")";
    }

    public int hashCode() {
        int result = this.dnsCNameResolver.hashCode();
        result = result * 31 + this.partnerIntegrationsQuery.hashCode();
        result = result * 31 + this.clusterMetadata.hashCode();
        result = result * 31 + this.partnerDomainNameQuery.hashCode();
        result = result * 31 + this.domainConfigQuery.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CapigQueries)) {
            return false;
        }
        CapigQueries capigQueries = (CapigQueries)other;
        if (!Intrinsics.areEqual((Object)this.dnsCNameResolver, (Object)capigQueries.dnsCNameResolver)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.partnerIntegrationsQuery, (Object)capigQueries.partnerIntegrationsQuery)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clusterMetadata, (Object)capigQueries.clusterMetadata)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.partnerDomainNameQuery, (Object)capigQueries.partnerDomainNameQuery)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.domainConfigQuery, (Object)capigQueries.domainConfigQuery);
    }
}

