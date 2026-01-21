/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.features;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AHPConfigFeatures_Factory
implements Factory<AHPConfigFeatures> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AHPConfigFeatures_Factory(Provider<ConfigDao> configDaoProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.configDaoProvider = configDaoProvider;
        this.flagsProvider = flagsProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public AHPConfigFeatures get() {
        return AHPConfigFeatures_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AHPConfigFeatures_Factory create(Provider<ConfigDao> configDaoProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AHPConfigFeatures_Factory(configDaoProvider, flagsProvider, clusterMetadataProvider);
    }

    public static AHPConfigFeatures newInstance(ConfigDao configDao, CloudbridgeFlags flags, ClusterMetadata clusterMetadata) {
        return new AHPConfigFeatures(configDao, flags, clusterMetadata);
    }
}

