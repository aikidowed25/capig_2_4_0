/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.DnsCNameResolver;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DnsCNameResolver_Factory
implements Factory<DnsCNameResolver> {
    private final Provider<Vertx> vertxProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public DnsCNameResolver_Factory(Provider<Vertx> vertxProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.vertxProvider = vertxProvider;
        this.scopesProvider = scopesProvider;
    }

    public DnsCNameResolver get() {
        return DnsCNameResolver_Factory.newInstance((Vertx)this.vertxProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static DnsCNameResolver_Factory create(Provider<Vertx> vertxProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new DnsCNameResolver_Factory(vertxProvider, scopesProvider);
    }

    public static DnsCNameResolver newInstance(Vertx vertx, CloudBridgeScopes scopes) {
        return new DnsCNameResolver(vertx, scopes);
    }
}

