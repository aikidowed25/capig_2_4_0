/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.notification.NotificationService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.NotificationQueryEngine;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.notification.NotificationService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NotificationQueryEngine_Factory
implements Factory<NotificationQueryEngine> {
    private final Provider<AuthzEngine> authEngineProvider;
    private final Provider<TenantManager> tenantManagerProvider;
    private final Provider<AccountManagementService> accountManagerProvider;
    private final Provider<NotificationService> notificationServiceProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;

    public NotificationQueryEngine_Factory(Provider<AuthzEngine> authEngineProvider, Provider<TenantManager> tenantManagerProvider, Provider<AccountManagementService> accountManagerProvider, Provider<NotificationService> notificationServiceProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        this.authEngineProvider = authEngineProvider;
        this.tenantManagerProvider = tenantManagerProvider;
        this.accountManagerProvider = accountManagerProvider;
        this.notificationServiceProvider = notificationServiceProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
    }

    public NotificationQueryEngine get() {
        return NotificationQueryEngine_Factory.newInstance((AuthzEngine)this.authEngineProvider.get(), (TenantManager)this.tenantManagerProvider.get(), (AccountManagementService)this.accountManagerProvider.get(), (NotificationService)this.notificationServiceProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get());
    }

    public static NotificationQueryEngine_Factory create(Provider<AuthzEngine> authEngineProvider, Provider<TenantManager> tenantManagerProvider, Provider<AccountManagementService> accountManagerProvider, Provider<NotificationService> notificationServiceProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        return new NotificationQueryEngine_Factory(authEngineProvider, tenantManagerProvider, accountManagerProvider, notificationServiceProvider, ahpConfigFeaturesProvider);
    }

    public static NotificationQueryEngine newInstance(AuthzEngine authEngine, TenantManager tenantManager, AccountManagementService accountManager, NotificationService notificationService, AHPConfigFeatures ahpConfigFeatures) {
        return new NotificationQueryEngine(authEngine, tenantManager, accountManager, notificationService, ahpConfigFeatures);
    }
}

