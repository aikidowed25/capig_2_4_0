/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.cloudbridge.queue.QueueService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.producer.main;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.producer.main.ProducerRouteHandler;
import com.facebook.business.cloudbridge.queue.QueueService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ProducerRouteHandler_Factory
implements Factory<ProducerRouteHandler> {
    private final Provider<Meters> metersProvider;
    private final Provider<QueueService> queueServiceProvider;

    public ProducerRouteHandler_Factory(Provider<Meters> metersProvider, Provider<QueueService> queueServiceProvider) {
        this.metersProvider = metersProvider;
        this.queueServiceProvider = queueServiceProvider;
    }

    public ProducerRouteHandler get() {
        return ProducerRouteHandler_Factory.newInstance((Meters)this.metersProvider.get(), (QueueService)this.queueServiceProvider.get());
    }

    public static ProducerRouteHandler_Factory create(Provider<Meters> metersProvider, Provider<QueueService> queueServiceProvider) {
        return new ProducerRouteHandler_Factory(metersProvider, queueServiceProvider);
    }

    public static ProducerRouteHandler newInstance(Meters meters, QueueService queueService) {
        return new ProducerRouteHandler(meters, queueService);
    }
}

