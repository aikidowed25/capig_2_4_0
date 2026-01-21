/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.commons.coroutine;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopesModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudBridgeScopesModule_CoroutineScopesFactory
implements Factory<CloudBridgeScopes> {
    private final CloudBridgeScopesModule module;
    private final Provider<Vertx> vertxProvider;

    public CloudBridgeScopesModule_CoroutineScopesFactory(CloudBridgeScopesModule module, Provider<Vertx> vertxProvider) {
        this.module = module;
        this.vertxProvider = vertxProvider;
    }

    public CloudBridgeScopes get() {
        return CloudBridgeScopesModule_CoroutineScopesFactory.coroutineScopes(this.module, (Vertx)this.vertxProvider.get());
    }

    public static CloudBridgeScopesModule_CoroutineScopesFactory create(CloudBridgeScopesModule module, Provider<Vertx> vertxProvider) {
        return new CloudBridgeScopesModule_CoroutineScopesFactory(module, vertxProvider);
    }

    public static CloudBridgeScopes coroutineScopes(CloudBridgeScopesModule instance, Vertx vertx) {
        return (CloudBridgeScopes)Preconditions.checkNotNullFromProvides((Object)instance.coroutineScopes(vertx));
    }
}

