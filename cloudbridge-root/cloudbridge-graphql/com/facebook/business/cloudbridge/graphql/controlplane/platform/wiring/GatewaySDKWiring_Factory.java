/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.sgwsdk.SDKInstallationResultQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.sgwsdk.SDKVersionInfoQuery
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.sgwsdk.SDKMutations
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring.GatewaySDKWiring;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.sgwsdk.SDKInstallationResultQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.sgwsdk.SDKVersionInfoQuery;
import com.facebook.business.cloudbridge.hub.graphql.mutators.sgwsdk.SDKMutations;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GatewaySDKWiring_Factory
implements Factory<GatewaySDKWiring> {
    private final Provider<SDKVersionInfoQuery> versionQueryProvider;
    private final Provider<SDKInstallationResultQuery> installationResultQueryProvider;
    private final Provider<SDKMutations> mutationsProvider;

    public GatewaySDKWiring_Factory(Provider<SDKVersionInfoQuery> versionQueryProvider, Provider<SDKInstallationResultQuery> installationResultQueryProvider, Provider<SDKMutations> mutationsProvider) {
        this.versionQueryProvider = versionQueryProvider;
        this.installationResultQueryProvider = installationResultQueryProvider;
        this.mutationsProvider = mutationsProvider;
    }

    public GatewaySDKWiring get() {
        return GatewaySDKWiring_Factory.newInstance((SDKVersionInfoQuery)this.versionQueryProvider.get(), (SDKInstallationResultQuery)this.installationResultQueryProvider.get(), (SDKMutations)this.mutationsProvider.get());
    }

    public static GatewaySDKWiring_Factory create(Provider<SDKVersionInfoQuery> versionQueryProvider, Provider<SDKInstallationResultQuery> installationResultQueryProvider, Provider<SDKMutations> mutationsProvider) {
        return new GatewaySDKWiring_Factory(versionQueryProvider, installationResultQueryProvider, mutationsProvider);
    }

    public static GatewaySDKWiring newInstance(SDKVersionInfoQuery versionQuery, SDKInstallationResultQuery installationResultQuery, SDKMutations mutations) {
        return new GatewaySDKWiring(versionQuery, installationResultQuery, mutations);
    }
}

