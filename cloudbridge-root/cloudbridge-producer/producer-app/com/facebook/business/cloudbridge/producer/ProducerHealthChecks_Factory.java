/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.producer;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.producer.ProducerHealthChecks;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ProducerHealthChecks_Factory
implements Factory<ProducerHealthChecks> {
    private final Provider<Vertx> vertxProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CloudBridgeScopes> cloudBridgeScopesProvider;

    public ProducerHealthChecks_Factory(Provider<Vertx> vertxProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudBridgeScopes> cloudBridgeScopesProvider) {
        this.vertxProvider = vertxProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.cloudBridgeScopesProvider = cloudBridgeScopesProvider;
    }

    public ProducerHealthChecks get() {
        return ProducerHealthChecks_Factory.newInstance((Vertx)this.vertxProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (CloudBridgeScopes)this.cloudBridgeScopesProvider.get());
    }

    public static ProducerHealthChecks_Factory create(Provider<Vertx> vertxProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudBridgeScopes> cloudBridgeScopesProvider) {
        return new ProducerHealthChecks_Factory(vertxProvider, clusterMetadataProvider, cloudBridgeScopesProvider);
    }

    public static ProducerHealthChecks newInstance(Vertx vertx, ClusterMetadata clusterMetadata, CloudBridgeScopes cloudBridgeScopes) {
        return new ProducerHealthChecks(vertx, clusterMetadata, cloudBridgeScopes);
    }
}

