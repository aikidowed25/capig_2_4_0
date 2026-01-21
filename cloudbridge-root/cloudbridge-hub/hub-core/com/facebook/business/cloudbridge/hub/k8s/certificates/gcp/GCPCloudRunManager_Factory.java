/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.google.cloud.run.v2.ServicesClient
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.gcp;

import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPCloudRunManager;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.google.cloud.run.v2.ServicesClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class GCPCloudRunManager_Factory
implements Factory<GCPCloudRunManager> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<ServicesClient> cloudRunServiceClientProvider;

    public GCPCloudRunManager_Factory(Provider<ConfigDao> configDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<ServicesClient> cloudRunServiceClientProvider) {
        this.configDaoProvider = configDaoProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.cloudRunServiceClientProvider = cloudRunServiceClientProvider;
    }

    public GCPCloudRunManager get() {
        return GCPCloudRunManager_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (ServicesClient)this.cloudRunServiceClientProvider.get());
    }

    public static GCPCloudRunManager_Factory create(Provider<ConfigDao> configDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<ServicesClient> cloudRunServiceClientProvider) {
        return new GCPCloudRunManager_Factory(configDaoProvider, clusterMetadataProvider, tenantDbDaoProvider, cloudRunServiceClientProvider);
    }

    public static GCPCloudRunManager newInstance(ConfigDao configDao, ClusterMetadata clusterMetadata, TenantDbDao tenantDbDao, ServicesClient cloudRunServiceClient) {
        return new GCPCloudRunManager(configDao, clusterMetadata, tenantDbDao, cloudRunServiceClient);
    }
}

