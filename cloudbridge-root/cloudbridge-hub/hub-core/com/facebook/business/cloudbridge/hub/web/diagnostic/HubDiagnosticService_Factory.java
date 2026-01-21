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
package com.facebook.business.cloudbridge.hub.web.diagnostic;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.web.diagnostic.HubDiagnosticService;
import com.facebook.business.cloudbridge.hub.web.diagnostic.repositories.HubSystemDiagnosticRuleRepository;
import com.facebook.business.cloudbridge.hub.web.diagnostic.repositories.HubTenantDiagnosticRuleRepository;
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
public final class HubDiagnosticService_Factory
implements Factory<HubDiagnosticService> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<NotificationService> notificationServiceProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<HubTenantDiagnosticRuleRepository> hubTenantDiagnosticRuleRepositoryProvider;
    private final Provider<HubSystemDiagnosticRuleRepository> hubSystemDiagnosticRuleRepositoryProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public HubDiagnosticService_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<NotificationService> notificationServiceProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<HubTenantDiagnosticRuleRepository> hubTenantDiagnosticRuleRepositoryProvider, Provider<HubSystemDiagnosticRuleRepository> hubSystemDiagnosticRuleRepositoryProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.scopesProvider = scopesProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.notificationServiceProvider = notificationServiceProvider;
        this.metricsProvider = metricsProvider;
        this.hubTenantDiagnosticRuleRepositoryProvider = hubTenantDiagnosticRuleRepositoryProvider;
        this.hubSystemDiagnosticRuleRepositoryProvider = hubSystemDiagnosticRuleRepositoryProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.flagsProvider = flagsProvider;
    }

    public HubDiagnosticService get() {
        return HubDiagnosticService_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (NotificationService)this.notificationServiceProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (HubTenantDiagnosticRuleRepository)this.hubTenantDiagnosticRuleRepositoryProvider.get(), (HubSystemDiagnosticRuleRepository)this.hubSystemDiagnosticRuleRepositoryProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static HubDiagnosticService_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<NotificationService> notificationServiceProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<HubTenantDiagnosticRuleRepository> hubTenantDiagnosticRuleRepositoryProvider, Provider<HubSystemDiagnosticRuleRepository> hubSystemDiagnosticRuleRepositoryProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new HubDiagnosticService_Factory(scopesProvider, tenantDbDaoProvider, notificationServiceProvider, metricsProvider, hubTenantDiagnosticRuleRepositoryProvider, hubSystemDiagnosticRuleRepositoryProvider, ahpConfigFeaturesProvider, flagsProvider);
    }

    public static HubDiagnosticService newInstance(CloudBridgeScopes scopes, TenantDbDao tenantDbDao, NotificationService notificationService, CloudbridgeMetrics metrics, HubTenantDiagnosticRuleRepository hubTenantDiagnosticRuleRepository, HubSystemDiagnosticRuleRepository hubSystemDiagnosticRuleRepository, AHPConfigFeatures ahpConfigFeatures, CloudbridgeFlags flags) {
        return new HubDiagnosticService(scopes, tenantDbDao, notificationService, metrics, hubTenantDiagnosticRuleRepository, hubSystemDiagnosticRuleRepository, ahpConfigFeatures, flags);
    }
}

