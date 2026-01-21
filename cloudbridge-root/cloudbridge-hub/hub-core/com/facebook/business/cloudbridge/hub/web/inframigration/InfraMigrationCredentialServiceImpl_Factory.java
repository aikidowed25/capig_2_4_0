/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationCredentialServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class InfraMigrationCredentialServiceImpl_Factory
implements Factory<InfraMigrationCredentialServiceImpl> {
    private final Provider<RemoteInstanceClient> remoteInstanceClientProvider;
    private final Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider;
    private final Provider<InfraMigrationBackupService> infraMigrationBackupServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public InfraMigrationCredentialServiceImpl_Factory(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider, Provider<InfraMigrationBackupService> infraMigrationBackupServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.remoteInstanceClientProvider = remoteInstanceClientProvider;
        this.infraMigrationConfigDbDaoProvider = infraMigrationConfigDbDaoProvider;
        this.infraMigrationBackupServiceProvider = infraMigrationBackupServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public InfraMigrationCredentialServiceImpl get() {
        return InfraMigrationCredentialServiceImpl_Factory.newInstance((RemoteInstanceClient)this.remoteInstanceClientProvider.get(), (InfraMigrationConfigDbDao)this.infraMigrationConfigDbDaoProvider.get(), (InfraMigrationBackupService)this.infraMigrationBackupServiceProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static InfraMigrationCredentialServiceImpl_Factory create(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider, Provider<InfraMigrationBackupService> infraMigrationBackupServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new InfraMigrationCredentialServiceImpl_Factory(remoteInstanceClientProvider, infraMigrationConfigDbDaoProvider, infraMigrationBackupServiceProvider, clusterMetadataProvider);
    }

    public static InfraMigrationCredentialServiceImpl newInstance(RemoteInstanceClient remoteInstanceClient, InfraMigrationConfigDbDao infraMigrationConfigDbDao, InfraMigrationBackupService infraMigrationBackupService, ClusterMetadata clusterMetadata) {
        return new InfraMigrationCredentialServiceImpl(remoteInstanceClient, infraMigrationConfigDbDao, infraMigrationBackupService, clusterMetadata);
    }
}

