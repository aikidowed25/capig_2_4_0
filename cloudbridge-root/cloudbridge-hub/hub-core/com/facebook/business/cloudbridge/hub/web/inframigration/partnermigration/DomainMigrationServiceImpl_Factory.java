/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration;

import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareDnsRecordsCreator;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareFallbackDomainCreator;
import com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandler;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.DomainMigrationServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.TenantDomainMigrationService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DomainMigrationServiceImpl_Factory
implements Factory<DomainMigrationServiceImpl> {
    private final Provider<RemoteInstanceClient> remoteInstanceClientProvider;
    private final Provider<CloudflareDnsRecordsCreator> cloudflareDnsRecordsCreatorProvider;
    private final Provider<CloudflareFallbackDomainCreator> cloudflareFallbackDomainCreatorProvider;
    private final Provider<TenantDomainMigrationService> tenantDomainMigrationServiceImplProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<InfraTelemetryPublisher> telemetryLoggerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<DomainHandler> domainHandlerProvider;
    private final Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider;

    public DomainMigrationServiceImpl_Factory(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<CloudflareDnsRecordsCreator> cloudflareDnsRecordsCreatorProvider, Provider<CloudflareFallbackDomainCreator> cloudflareFallbackDomainCreatorProvider, Provider<TenantDomainMigrationService> tenantDomainMigrationServiceImplProvider, Provider<ConfigDao> configDaoProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DomainHandler> domainHandlerProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider) {
        this.remoteInstanceClientProvider = remoteInstanceClientProvider;
        this.cloudflareDnsRecordsCreatorProvider = cloudflareDnsRecordsCreatorProvider;
        this.cloudflareFallbackDomainCreatorProvider = cloudflareFallbackDomainCreatorProvider;
        this.tenantDomainMigrationServiceImplProvider = tenantDomainMigrationServiceImplProvider;
        this.configDaoProvider = configDaoProvider;
        this.telemetryLoggerProvider = telemetryLoggerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.domainHandlerProvider = domainHandlerProvider;
        this.infraMigrationConfigDbDaoProvider = infraMigrationConfigDbDaoProvider;
    }

    public DomainMigrationServiceImpl get() {
        return DomainMigrationServiceImpl_Factory.newInstance((RemoteInstanceClient)this.remoteInstanceClientProvider.get(), (CloudflareDnsRecordsCreator)this.cloudflareDnsRecordsCreatorProvider.get(), (CloudflareFallbackDomainCreator)this.cloudflareFallbackDomainCreatorProvider.get(), (TenantDomainMigrationService)this.tenantDomainMigrationServiceImplProvider.get(), (ConfigDao)this.configDaoProvider.get(), (InfraTelemetryPublisher)this.telemetryLoggerProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (DomainHandler)this.domainHandlerProvider.get(), (InfraMigrationConfigDbDao)this.infraMigrationConfigDbDaoProvider.get());
    }

    public static DomainMigrationServiceImpl_Factory create(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<CloudflareDnsRecordsCreator> cloudflareDnsRecordsCreatorProvider, Provider<CloudflareFallbackDomainCreator> cloudflareFallbackDomainCreatorProvider, Provider<TenantDomainMigrationService> tenantDomainMigrationServiceImplProvider, Provider<ConfigDao> configDaoProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DomainHandler> domainHandlerProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider) {
        return new DomainMigrationServiceImpl_Factory(remoteInstanceClientProvider, cloudflareDnsRecordsCreatorProvider, cloudflareFallbackDomainCreatorProvider, tenantDomainMigrationServiceImplProvider, configDaoProvider, telemetryLoggerProvider, clusterMetadataProvider, domainHandlerProvider, infraMigrationConfigDbDaoProvider);
    }

    public static DomainMigrationServiceImpl newInstance(RemoteInstanceClient remoteInstanceClient, CloudflareDnsRecordsCreator cloudflareDnsRecordsCreator, CloudflareFallbackDomainCreator cloudflareFallbackDomainCreator, TenantDomainMigrationService tenantDomainMigrationServiceImpl, ConfigDao configDao, InfraTelemetryPublisher telemetryLogger, ClusterMetadata clusterMetadata, DomainHandler domainHandler, InfraMigrationConfigDbDao infraMigrationConfigDbDao) {
        return new DomainMigrationServiceImpl(remoteInstanceClient, cloudflareDnsRecordsCreator, cloudflareFallbackDomainCreator, tenantDomainMigrationServiceImpl, configDao, telemetryLogger, clusterMetadata, domainHandler, infraMigrationConfigDbDao);
    }
}

