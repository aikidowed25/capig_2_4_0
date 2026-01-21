/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration;

import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.TenantDomainMigrationServiceImpl;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TenantDomainMigrationServiceImpl_Factory
implements Factory<TenantDomainMigrationServiceImpl> {
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<IngressDomainService> ingressDomainServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider;
    private final Provider<InfraTelemetryPublisher> telemetryLoggerProvider;

    public TenantDomainMigrationServiceImpl_Factory(Provider<TenantDbDao> tenantDbDaoProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<DomainHelper> domainHelperProvider, Provider<IngressDomainService> ingressDomainServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider) {
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.openBridgeClientDomainServiceProvider = openBridgeClientDomainServiceProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.ingressDomainServiceProvider = ingressDomainServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.tenantMigrationConfigDbDaoProvider = tenantMigrationConfigDbDaoProvider;
        this.telemetryLoggerProvider = telemetryLoggerProvider;
    }

    public TenantDomainMigrationServiceImpl get() {
        return TenantDomainMigrationServiceImpl_Factory.newInstance((TenantDbDao)this.tenantDbDaoProvider.get(), (OpenBridgeClientDomainService)this.openBridgeClientDomainServiceProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (IngressDomainService)this.ingressDomainServiceProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (TenantMigrationConfigDbDao)this.tenantMigrationConfigDbDaoProvider.get(), (InfraTelemetryPublisher)this.telemetryLoggerProvider.get());
    }

    public static TenantDomainMigrationServiceImpl_Factory create(Provider<TenantDbDao> tenantDbDaoProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<DomainHelper> domainHelperProvider, Provider<IngressDomainService> ingressDomainServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider) {
        return new TenantDomainMigrationServiceImpl_Factory(tenantDbDaoProvider, openBridgeClientDomainServiceProvider, domainHelperProvider, ingressDomainServiceProvider, clusterMetadataProvider, tenantMigrationConfigDbDaoProvider, telemetryLoggerProvider);
    }

    public static TenantDomainMigrationServiceImpl newInstance(TenantDbDao tenantDbDao, OpenBridgeClientDomainService openBridgeClientDomainService, DomainHelper domainHelper, IngressDomainService ingressDomainService, ClusterMetadata clusterMetadata, TenantMigrationConfigDbDao tenantMigrationConfigDbDao, InfraTelemetryPublisher telemetryLogger) {
        return new TenantDomainMigrationServiceImpl(tenantDbDao, openBridgeClientDomainService, domainHelper, ingressDomainService, clusterMetadata, tenantMigrationConfigDbDao, telemetryLogger);
    }
}

