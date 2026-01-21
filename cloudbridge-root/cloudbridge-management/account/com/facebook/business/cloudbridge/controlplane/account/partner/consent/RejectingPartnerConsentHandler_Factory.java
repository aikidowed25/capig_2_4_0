/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account.partner.consent;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.controlplane.account.partner.consent.RejectingPartnerConsentHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class RejectingPartnerConsentHandler_Factory
implements Factory<RejectingPartnerConsentHandler> {
    private final Provider<ConfigAccessor> configAccessorProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;

    public RejectingPartnerConsentHandler_Factory(Provider<ConfigAccessor> configAccessorProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        this.configAccessorProvider = configAccessorProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
    }

    public RejectingPartnerConsentHandler get() {
        return RejectingPartnerConsentHandler_Factory.newInstance((ConfigAccessor)this.configAccessorProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get());
    }

    public static RejectingPartnerConsentHandler_Factory create(Provider<ConfigAccessor> configAccessorProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        return new RejectingPartnerConsentHandler_Factory(configAccessorProvider, clusterMetadataProvider, ahpConfigFeaturesProvider);
    }

    public static RejectingPartnerConsentHandler newInstance(ConfigAccessor configAccessor, ClusterMetadata clusterMetadata, AHPConfigFeatures ahpConfigFeatures) {
        return new RejectingPartnerConsentHandler(configAccessor, clusterMetadata, ahpConfigFeatures);
    }
}

