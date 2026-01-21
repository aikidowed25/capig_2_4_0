/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.cloudbridge.service.pipeline;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import com.meta.business.cloudbridge.service.pipeline.PartnerAgentService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PartnerAgentService_Factory
implements Factory<PartnerAgentService> {
    private final Provider<TenantAwareConfigAccessor> configAccessorProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public PartnerAgentService_Factory(Provider<TenantAwareConfigAccessor> configAccessorProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.configAccessorProvider = configAccessorProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public PartnerAgentService get() {
        return PartnerAgentService_Factory.newInstance((TenantAwareConfigAccessor)this.configAccessorProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static PartnerAgentService_Factory create(Provider<TenantAwareConfigAccessor> configAccessorProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new PartnerAgentService_Factory(configAccessorProvider, clusterMetadataProvider);
    }

    public static PartnerAgentService newInstance(TenantAwareConfigAccessor configAccessor, ClusterMetadata clusterMetadata) {
        return new PartnerAgentService(configAccessor, clusterMetadata);
    }
}

