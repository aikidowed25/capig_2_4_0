/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.producer.main;

import com.facebook.business.cloudbridge.producer.main.ProducerMainVerticle;
import com.facebook.business.cloudbridge.producer.main.ProducerOpenAPIRouteBuilder;
import com.facebook.business.cloudbridge.producer.main.ProducerPublicRoutes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ProducerMainVerticle_Factory
implements Factory<ProducerMainVerticle> {
    private final Provider<ProducerPublicRoutes> producerPublicRoutesProvider;
    private final Provider<ProducerOpenAPIRouteBuilder> routeBuilderProvider;

    public ProducerMainVerticle_Factory(Provider<ProducerPublicRoutes> producerPublicRoutesProvider, Provider<ProducerOpenAPIRouteBuilder> routeBuilderProvider) {
        this.producerPublicRoutesProvider = producerPublicRoutesProvider;
        this.routeBuilderProvider = routeBuilderProvider;
    }

    public ProducerMainVerticle get() {
        return ProducerMainVerticle_Factory.newInstance((ProducerPublicRoutes)this.producerPublicRoutesProvider.get(), (ProducerOpenAPIRouteBuilder)this.routeBuilderProvider.get());
    }

    public static ProducerMainVerticle_Factory create(Provider<ProducerPublicRoutes> producerPublicRoutesProvider, Provider<ProducerOpenAPIRouteBuilder> routeBuilderProvider) {
        return new ProducerMainVerticle_Factory(producerPublicRoutesProvider, routeBuilderProvider);
    }

    public static ProducerMainVerticle newInstance(ProducerPublicRoutes producerPublicRoutes, ProducerOpenAPIRouteBuilder routeBuilder) {
        return new ProducerMainVerticle(producerPublicRoutes, routeBuilder);
    }
}

