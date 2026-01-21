/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.DataSourceMutations;
import com.facebook.business.cloudbridge.capig.controlplane.service.DataSourceGatewayPixelService;
import com.facebook.business.cloudbridge.capig.controlplane.service.DataSourceLifecycleService;
import com.facebook.business.cloudbridge.capig.controlplane.service.DataSourceMigrationService;
import com.facebook.business.cloudbridge.capig.controlplane.service.DataSourceWebhookService;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataSourceMutations_Factory
implements Factory<DataSourceMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<DataSourceLifecycleService> dataSourceLifecycleServiceProvider;
    private final Provider<DataSourceMigrationService> dataSourceMigrationServiceProvider;
    private final Provider<DataSourceGatewayPixelService> dataSourceGatewayPixelServiceProvider;
    private final Provider<DataSourceWebhookService> dataSourceWebhookServiceProvider;

    public DataSourceMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<DataSourceLifecycleService> dataSourceLifecycleServiceProvider, Provider<DataSourceMigrationService> dataSourceMigrationServiceProvider, Provider<DataSourceGatewayPixelService> dataSourceGatewayPixelServiceProvider, Provider<DataSourceWebhookService> dataSourceWebhookServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.dataSourceLifecycleServiceProvider = dataSourceLifecycleServiceProvider;
        this.dataSourceMigrationServiceProvider = dataSourceMigrationServiceProvider;
        this.dataSourceGatewayPixelServiceProvider = dataSourceGatewayPixelServiceProvider;
        this.dataSourceWebhookServiceProvider = dataSourceWebhookServiceProvider;
    }

    public DataSourceMutations get() {
        return DataSourceMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (DataSourceLifecycleService)this.dataSourceLifecycleServiceProvider.get(), (DataSourceMigrationService)this.dataSourceMigrationServiceProvider.get(), (DataSourceGatewayPixelService)this.dataSourceGatewayPixelServiceProvider.get(), (DataSourceWebhookService)this.dataSourceWebhookServiceProvider.get());
    }

    public static DataSourceMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<DataSourceLifecycleService> dataSourceLifecycleServiceProvider, Provider<DataSourceMigrationService> dataSourceMigrationServiceProvider, Provider<DataSourceGatewayPixelService> dataSourceGatewayPixelServiceProvider, Provider<DataSourceWebhookService> dataSourceWebhookServiceProvider) {
        return new DataSourceMutations_Factory(scopesProvider, dataSourceLifecycleServiceProvider, dataSourceMigrationServiceProvider, dataSourceGatewayPixelServiceProvider, dataSourceWebhookServiceProvider);
    }

    public static DataSourceMutations newInstance(CloudBridgeScopes scopes, DataSourceLifecycleService dataSourceLifecycleService, DataSourceMigrationService dataSourceMigrationService, DataSourceGatewayPixelService dataSourceGatewayPixelService, DataSourceWebhookService dataSourceWebhookService) {
        return new DataSourceMutations(scopes, dataSourceLifecycleService, dataSourceMigrationService, dataSourceGatewayPixelService, dataSourceWebhookService);
    }
}

