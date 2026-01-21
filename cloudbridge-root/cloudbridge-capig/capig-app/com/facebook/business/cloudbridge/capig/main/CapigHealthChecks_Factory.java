/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageDao
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.main.CapigHealthChecks;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageDao;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CapigHealthChecks_Factory
implements Factory<CapigHealthChecks> {
    private final Provider<Vertx> vertxProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CloudBridgeScopes> cloudBridgeScopesProvider;
    private final Provider<ConfigImageDao> configImageDaoProvider;

    public CapigHealthChecks_Factory(Provider<Vertx> vertxProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudBridgeScopes> cloudBridgeScopesProvider, Provider<ConfigImageDao> configImageDaoProvider) {
        this.vertxProvider = vertxProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.cloudBridgeScopesProvider = cloudBridgeScopesProvider;
        this.configImageDaoProvider = configImageDaoProvider;
    }

    public CapigHealthChecks get() {
        return CapigHealthChecks_Factory.newInstance((Vertx)this.vertxProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (CloudBridgeScopes)this.cloudBridgeScopesProvider.get(), (ConfigImageDao)this.configImageDaoProvider.get());
    }

    public static CapigHealthChecks_Factory create(Provider<Vertx> vertxProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudBridgeScopes> cloudBridgeScopesProvider, Provider<ConfigImageDao> configImageDaoProvider) {
        return new CapigHealthChecks_Factory(vertxProvider, clusterMetadataProvider, cloudBridgeScopesProvider, configImageDaoProvider);
    }

    public static CapigHealthChecks newInstance(Vertx vertx, ClusterMetadata clusterMetadata, CloudBridgeScopes cloudBridgeScopes, ConfigImageDao configImageDao) {
        return new CapigHealthChecks(vertx, clusterMetadata, cloudBridgeScopes, configImageDao);
    }
}

