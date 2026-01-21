/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.autoscale.impl.eks;

import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSClientWrapper;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSNodeBasedAutoscale;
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
public final class EKSNodeBasedAutoscale_Factory
implements Factory<EKSNodeBasedAutoscale> {
    private final Provider<EKSClientWrapper> eksClientWrapperProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public EKSNodeBasedAutoscale_Factory(Provider<EKSClientWrapper> eksClientWrapperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ConfigDao> configDaoProvider) {
        this.eksClientWrapperProvider = eksClientWrapperProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public EKSNodeBasedAutoscale get() {
        return EKSNodeBasedAutoscale_Factory.newInstance((EKSClientWrapper)this.eksClientWrapperProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static EKSNodeBasedAutoscale_Factory create(Provider<EKSClientWrapper> eksClientWrapperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ConfigDao> configDaoProvider) {
        return new EKSNodeBasedAutoscale_Factory(eksClientWrapperProvider, clusterMetadataProvider, configDaoProvider);
    }

    public static EKSNodeBasedAutoscale newInstance(EKSClientWrapper eksClientWrapper, ClusterMetadata clusterMetadata, ConfigDao configDao) {
        return new EKSNodeBasedAutoscale(eksClientWrapper, clusterMetadata, configDao);
    }
}

