/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.config.ConfigCacheQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.config.PartnerConfigObjectQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.config.TenantCacheQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.config.TenantConfigObjectQuery
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.config.PartnerConfigObjectMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.config.TenantConfigObjectMutations
 *  graphql.schema.DataFetcher
 *  graphql.schema.idl.RuntimeWiring$Builder
 *  graphql.schema.idl.TypeRuntimeWiring$Builder
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring;

import com.facebook.business.cloudbridge.graphql.controlplane.GraphQLWiring;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.config.ConfigCacheQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.config.PartnerConfigObjectQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.config.TenantCacheQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.config.TenantConfigObjectQuery;
import com.facebook.business.cloudbridge.hub.graphql.mutators.config.PartnerConfigObjectMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.config.TenantConfigObjectMutations;
import graphql.schema.DataFetcher;
import graphql.schema.idl.RuntimeWiring;
import graphql.schema.idl.TypeRuntimeWiring;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/ConfigObjectWiring;", "Lcom/facebook/business/cloudbridge/graphql/controlplane/GraphQLWiring;", "partnerConfigObjectQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/config/PartnerConfigObjectQuery;", "configCacheQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/config/ConfigCacheQuery;", "tenantConfigObjectQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/config/TenantConfigObjectQuery;", "partnerConfigObjectMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/config/PartnerConfigObjectMutations;", "tenantConfigObjectMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/config/TenantConfigObjectMutations;", "tenantCacheQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/config/TenantCacheQuery;", "(Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/config/PartnerConfigObjectQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/config/ConfigCacheQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/config/TenantConfigObjectQuery;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/config/PartnerConfigObjectMutations;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/config/TenantConfigObjectMutations;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/config/TenantCacheQuery;)V", "configure", "", "wiringBuilder", "Lgraphql/schema/idl/RuntimeWiring$Builder;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class ConfigObjectWiring
implements GraphQLWiring {
    @NotNull
    private final PartnerConfigObjectQuery partnerConfigObjectQuery;
    @NotNull
    private final ConfigCacheQuery configCacheQuery;
    @NotNull
    private final TenantConfigObjectQuery tenantConfigObjectQuery;
    @NotNull
    private final PartnerConfigObjectMutations partnerConfigObjectMutations;
    @NotNull
    private final TenantConfigObjectMutations tenantConfigObjectMutations;
    @NotNull
    private final TenantCacheQuery tenantCacheQuery;

    @Inject
    public ConfigObjectWiring(@NotNull PartnerConfigObjectQuery partnerConfigObjectQuery, @NotNull ConfigCacheQuery configCacheQuery, @NotNull TenantConfigObjectQuery tenantConfigObjectQuery, @NotNull PartnerConfigObjectMutations partnerConfigObjectMutations, @NotNull TenantConfigObjectMutations tenantConfigObjectMutations, @NotNull TenantCacheQuery tenantCacheQuery) {
        Intrinsics.checkNotNullParameter((Object)partnerConfigObjectQuery, (String)"partnerConfigObjectQuery");
        Intrinsics.checkNotNullParameter((Object)configCacheQuery, (String)"configCacheQuery");
        Intrinsics.checkNotNullParameter((Object)tenantConfigObjectQuery, (String)"tenantConfigObjectQuery");
        Intrinsics.checkNotNullParameter((Object)partnerConfigObjectMutations, (String)"partnerConfigObjectMutations");
        Intrinsics.checkNotNullParameter((Object)tenantConfigObjectMutations, (String)"tenantConfigObjectMutations");
        Intrinsics.checkNotNullParameter((Object)tenantCacheQuery, (String)"tenantCacheQuery");
        this.partnerConfigObjectQuery = partnerConfigObjectQuery;
        this.configCacheQuery = configCacheQuery;
        this.tenantConfigObjectQuery = tenantConfigObjectQuery;
        this.partnerConfigObjectMutations = partnerConfigObjectMutations;
        this.tenantConfigObjectMutations = tenantConfigObjectMutations;
        this.tenantCacheQuery = tenantCacheQuery;
    }

    @Override
    public void configure(@NotNull RuntimeWiring.Builder wiringBuilder) {
        Intrinsics.checkNotNullParameter((Object)wiringBuilder, (String)"wiringBuilder");
        wiringBuilder.type("ConfigObjectMutations", arg_0 -> ConfigObjectWiring.configure$lambda$0(this, arg_0)).type("ConfigObjectQueries", arg_0 -> ConfigObjectWiring.configure$lambda$1(this, arg_0));
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$0(ConfigObjectWiring this$0, TypeRuntimeWiring.Builder it) {
        it.dataFetcher("configObject", (DataFetcher)this$0.partnerConfigObjectMutations);
        return it.dataFetcher("tenantConfigObject", (DataFetcher)this$0.tenantConfigObjectMutations);
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$1(ConfigObjectWiring this$0, TypeRuntimeWiring.Builder it) {
        it.dataFetcher("configObject", (DataFetcher)this$0.partnerConfigObjectQuery);
        it.dataFetcher("tenantConfigObject", (DataFetcher)this$0.tenantConfigObjectQuery);
        it.dataFetcher("configCache", (DataFetcher)this$0.configCacheQuery);
        return it.dataFetcher("tenantCache", (DataFetcher)this$0.tenantCacheQuery);
    }
}

