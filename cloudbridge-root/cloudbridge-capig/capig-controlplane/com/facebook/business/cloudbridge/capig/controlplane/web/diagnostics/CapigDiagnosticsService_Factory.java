/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.notification.NotificationService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataSourceManager;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigDiagnosticsService;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRuleRepository;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.notification.NotificationService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CapigDiagnosticsService_Factory
implements Factory<CapigDiagnosticsService> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<DataSourceManager> dataSourceManagerProvider;
    private final Provider<DataDestinationManager> dataDestinationManagerProvider;
    private final Provider<NotificationService> notificationServiceProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<CapigNotificationDiagnosticRuleRepository<DataSourceDTO>> dataSourceRuleRepositoryProvider;
    private final Provider<CapigNotificationDiagnosticRuleRepository<DataDestinationDTO>> dataDestinationRuleRepositoryProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public CapigDiagnosticsService_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<DataSourceManager> dataSourceManagerProvider, Provider<DataDestinationManager> dataDestinationManagerProvider, Provider<NotificationService> notificationServiceProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<CapigNotificationDiagnosticRuleRepository<DataSourceDTO>> dataSourceRuleRepositoryProvider, Provider<CapigNotificationDiagnosticRuleRepository<DataDestinationDTO>> dataDestinationRuleRepositoryProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.scopesProvider = scopesProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.dataSourceManagerProvider = dataSourceManagerProvider;
        this.dataDestinationManagerProvider = dataDestinationManagerProvider;
        this.notificationServiceProvider = notificationServiceProvider;
        this.metricsProvider = metricsProvider;
        this.dataSourceRuleRepositoryProvider = dataSourceRuleRepositoryProvider;
        this.dataDestinationRuleRepositoryProvider = dataDestinationRuleRepositoryProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.flagsProvider = flagsProvider;
    }

    public CapigDiagnosticsService get() {
        return CapigDiagnosticsService_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (DataSourceManager)this.dataSourceManagerProvider.get(), (DataDestinationManager)this.dataDestinationManagerProvider.get(), (NotificationService)this.notificationServiceProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (CapigNotificationDiagnosticRuleRepository)this.dataSourceRuleRepositoryProvider.get(), (CapigNotificationDiagnosticRuleRepository)this.dataDestinationRuleRepositoryProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static CapigDiagnosticsService_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<DataSourceManager> dataSourceManagerProvider, Provider<DataDestinationManager> dataDestinationManagerProvider, Provider<NotificationService> notificationServiceProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<CapigNotificationDiagnosticRuleRepository<DataSourceDTO>> dataSourceRuleRepositoryProvider, Provider<CapigNotificationDiagnosticRuleRepository<DataDestinationDTO>> dataDestinationRuleRepositoryProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new CapigDiagnosticsService_Factory(scopesProvider, tenantDbDaoProvider, dataSourceManagerProvider, dataDestinationManagerProvider, notificationServiceProvider, metricsProvider, dataSourceRuleRepositoryProvider, dataDestinationRuleRepositoryProvider, ahpConfigFeaturesProvider, flagsProvider);
    }

    public static CapigDiagnosticsService newInstance(CloudBridgeScopes scopes, TenantDbDao tenantDbDao, DataSourceManager dataSourceManager, DataDestinationManager dataDestinationManager, NotificationService notificationService, CloudbridgeMetrics metrics2, CapigNotificationDiagnosticRuleRepository<DataSourceDTO> dataSourceRuleRepository, CapigNotificationDiagnosticRuleRepository<DataDestinationDTO> dataDestinationRuleRepository, AHPConfigFeatures ahpConfigFeatures, CloudbridgeFlags flags) {
        return new CapigDiagnosticsService(scopes, tenantDbDao, dataSourceManager, dataDestinationManager, notificationService, metrics2, dataSourceRuleRepository, dataDestinationRuleRepository, ahpConfigFeatures, flags);
    }
}

