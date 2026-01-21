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
package com.facebook.business.cloudbridge.producer.main;

import com.facebook.business.cloudbridge.producer.main.ProducerOpenAPIRouteBuilder;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ProducerOpenAPIRouteBuilder_Factory
implements Factory<ProducerOpenAPIRouteBuilder> {
    private final Provider<Vertx> vertxProvider;

    public ProducerOpenAPIRouteBuilder_Factory(Provider<Vertx> vertxProvider) {
        this.vertxProvider = vertxProvider;
    }

    public ProducerOpenAPIRouteBuilder get() {
        return ProducerOpenAPIRouteBuilder_Factory.newInstance((Vertx)this.vertxProvider.get());
    }

    public static ProducerOpenAPIRouteBuilder_Factory create(Provider<Vertx> vertxProvider) {
        return new ProducerOpenAPIRouteBuilder_Factory(vertxProvider);
    }

    public static ProducerOpenAPIRouteBuilder newInstance(Vertx vertx) {
        return new ProducerOpenAPIRouteBuilder(vertx);
    }
}

