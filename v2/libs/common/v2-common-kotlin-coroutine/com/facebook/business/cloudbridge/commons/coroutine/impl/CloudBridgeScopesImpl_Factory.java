/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.commons.coroutine.impl;

import com.facebook.business.cloudbridge.commons.coroutine.impl.CloudBridgeScopesImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudBridgeScopesImpl_Factory
implements Factory<CloudBridgeScopesImpl> {
    private final Provider<Vertx> vertxProvider;

    public CloudBridgeScopesImpl_Factory(Provider<Vertx> vertxProvider) {
        this.vertxProvider = vertxProvider;
    }

    public CloudBridgeScopesImpl get() {
        return CloudBridgeScopesImpl_Factory.newInstance((Vertx)this.vertxProvider.get());
    }

    public static CloudBridgeScopesImpl_Factory create(Provider<Vertx> vertxProvider) {
        return new CloudBridgeScopesImpl_Factory(vertxProvider);
    }

    public static CloudBridgeScopesImpl newInstance(Vertx vertx) {
        return new CloudBridgeScopesImpl(vertx);
    }
}

