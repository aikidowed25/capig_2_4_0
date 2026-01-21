/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.notification.NotificationService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.DiagnosticQueries;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataSourceManager;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigNotificationDiagnosticRuleRepository;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.notification.NotificationService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DiagnosticQueries_Factory
implements Factory<DiagnosticQueries> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<NotificationService> notificationServiceProvider;
    private final Provider<CapigNotificationDiagnosticRuleRepository<DataSourceDTO>> dataSourceRulesRepositoryProvider;
    private final Provider<CapigNotificationDiagnosticRuleRepository<DataDestinationDTO>> dataDestinationRulesRepositoryProvider;
    private final Provider<TenantDbDaoCacheWrapper> tenantDbDaoCacheWrapperProvider;
    private final Provider<DataSourceManager> dataSourceManagerProvider;
    private final Provider<DataDestinationManager> dataDestinationManagerProvider;

    public DiagnosticQueries_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<NotificationService> notificationServiceProvider, Provider<CapigNotificationDiagnosticRuleRepository<DataSourceDTO>> dataSourceRulesRepositoryProvider, Provider<CapigNotificationDiagnosticRuleRepository<DataDestinationDTO>> dataDestinationRulesRepositoryProvider, Provider<TenantDbDaoCacheWrapper> tenantDbDaoCacheWrapperProvider, Provider<DataSourceManager> dataSourceManagerProvider, Provider<DataDestinationManager> dataDestinationManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.notificationServiceProvider = notificationServiceProvider;
        this.dataSourceRulesRepositoryProvider = dataSourceRulesRepositoryProvider;
        this.dataDestinationRulesRepositoryProvider = dataDestinationRulesRepositoryProvider;
        this.tenantDbDaoCacheWrapperProvider = tenantDbDaoCacheWrapperProvider;
        this.dataSourceManagerProvider = dataSourceManagerProvider;
        this.dataDestinationManagerProvider = dataDestinationManagerProvider;
    }

    public DiagnosticQueries get() {
        return DiagnosticQueries_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (NotificationService)this.notificationServiceProvider.get(), (CapigNotificationDiagnosticRuleRepository)this.dataSourceRulesRepositoryProvider.get(), (CapigNotificationDiagnosticRuleRepository)this.dataDestinationRulesRepositoryProvider.get(), (TenantDbDaoCacheWrapper)this.tenantDbDaoCacheWrapperProvider.get(), (DataSourceManager)this.dataSourceManagerProvider.get(), (DataDestinationManager)this.dataDestinationManagerProvider.get());
    }

    public static DiagnosticQueries_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<NotificationService> notificationServiceProvider, Provider<CapigNotificationDiagnosticRuleRepository<DataSourceDTO>> dataSourceRulesRepositoryProvider, Provider<CapigNotificationDiagnosticRuleRepository<DataDestinationDTO>> dataDestinationRulesRepositoryProvider, Provider<TenantDbDaoCacheWrapper> tenantDbDaoCacheWrapperProvider, Provider<DataSourceManager> dataSourceManagerProvider, Provider<DataDestinationManager> dataDestinationManagerProvider) {
        return new DiagnosticQueries_Factory(scopesProvider, notificationServiceProvider, dataSourceRulesRepositoryProvider, dataDestinationRulesRepositoryProvider, tenantDbDaoCacheWrapperProvider, dataSourceManagerProvider, dataDestinationManagerProvider);
    }

    public static DiagnosticQueries newInstance(CloudBridgeScopes scopes, NotificationService notificationService, CapigNotificationDiagnosticRuleRepository<DataSourceDTO> dataSourceRulesRepository, CapigNotificationDiagnosticRuleRepository<DataDestinationDTO> dataDestinationRulesRepository, TenantDbDaoCacheWrapper tenantDbDaoCacheWrapper, DataSourceManager dataSourceManager, DataDestinationManager dataDestinationManager) {
        return new DiagnosticQueries(scopes, notificationService, dataSourceRulesRepository, dataDestinationRulesRepository, tenantDbDaoCacheWrapper, dataSourceManager, dataDestinationManager);
    }
}

