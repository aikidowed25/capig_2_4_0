/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.handler;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.web.inframigration.handler.InstanceMetadataHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class InstanceMetadataHandler_Factory
implements Factory<InstanceMetadataHandler> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<DomainHelper> domainHelperProvider;

    public InstanceMetadataHandler_Factory(Provider<ClusterMetadata> clusterMetadataProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<DomainHelper> domainHelperProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.domainHelperProvider = domainHelperProvider;
    }

    public InstanceMetadataHandler get() {
        return InstanceMetadataHandler_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (DomainHelper)this.domainHelperProvider.get());
    }

    public static InstanceMetadataHandler_Factory create(Provider<ClusterMetadata> clusterMetadataProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<DomainHelper> domainHelperProvider) {
        return new InstanceMetadataHandler_Factory(clusterMetadataProvider, ahpConfigFeaturesProvider, domainHelperProvider);
    }

    public static InstanceMetadataHandler newInstance(ClusterMetadata clusterMetadata, AHPConfigFeatures ahpConfigFeatures, DomainHelper domainHelper) {
        return new InstanceMetadataHandler(clusterMetadata, ahpConfigFeatures, domainHelper);
    }
}

