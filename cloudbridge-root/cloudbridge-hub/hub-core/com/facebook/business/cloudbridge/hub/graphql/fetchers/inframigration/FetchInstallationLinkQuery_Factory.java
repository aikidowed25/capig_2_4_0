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
package com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.FetchInstallationLinkQuery;
import com.facebook.business.cloudbridge.hub.web.inframigration.AutomaticInfraMigrationService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class FetchInstallationLinkQuery_Factory
implements Factory<FetchInstallationLinkQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AutomaticInfraMigrationService> automaticInfraMigrationServiceProvider;

    public FetchInstallationLinkQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AutomaticInfraMigrationService> automaticInfraMigrationServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.automaticInfraMigrationServiceProvider = automaticInfraMigrationServiceProvider;
    }

    public FetchInstallationLinkQuery get() {
        return FetchInstallationLinkQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AutomaticInfraMigrationService)this.automaticInfraMigrationServiceProvider.get());
    }

    public static FetchInstallationLinkQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AutomaticInfraMigrationService> automaticInfraMigrationServiceProvider) {
        return new FetchInstallationLinkQuery_Factory(scopesProvider, automaticInfraMigrationServiceProvider);
    }

    public static FetchInstallationLinkQuery newInstance(CloudBridgeScopes scopes, AutomaticInfraMigrationService automaticInfraMigrationService) {
        return new FetchInstallationLinkQuery(scopes, automaticInfraMigrationService);
    }
}

