/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreener
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.vertx.WebClientModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class WebClientModule_ProvideWebRequestScreenerFactory
implements Factory<WebRequestScreener> {
    private final WebClientModule module;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public WebClientModule_ProvideWebRequestScreenerFactory(WebClientModule module, Provider<CloudbridgeFlags> flagsProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.flagsProvider = flagsProvider;
        this.scopesProvider = scopesProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public WebRequestScreener get() {
        return WebClientModule_ProvideWebRequestScreenerFactory.provideWebRequestScreener(this.module, (CloudbridgeFlags)this.flagsProvider.get(), (CloudBridgeScopes)this.scopesProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static WebClientModule_ProvideWebRequestScreenerFactory create(WebClientModule module, Provider<CloudbridgeFlags> flagsProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new WebClientModule_ProvideWebRequestScreenerFactory(module, flagsProvider, scopesProvider, clusterMetadataProvider);
    }

    public static WebRequestScreener provideWebRequestScreener(WebClientModule instance, CloudbridgeFlags flags, CloudBridgeScopes scopes, ClusterMetadata clusterMetadata) {
        return (WebRequestScreener)Preconditions.checkNotNullFromProvides((Object)instance.provideWebRequestScreener(flags, scopes, clusterMetadata));
    }
}

