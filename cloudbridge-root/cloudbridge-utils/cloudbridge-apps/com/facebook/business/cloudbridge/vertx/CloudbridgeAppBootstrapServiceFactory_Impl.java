/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.InstanceFactory
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppBootstrapService;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppBootstrapServiceFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppBootstrapService_Factory;
import dagger.internal.DaggerGenerated;
import dagger.internal.InstanceFactory;
import javax.inject.Provider;

@DaggerGenerated
public final class CloudbridgeAppBootstrapServiceFactory_Impl
implements CloudbridgeAppBootstrapServiceFactory {
    private final CloudbridgeAppBootstrapService_Factory delegateFactory;

    CloudbridgeAppBootstrapServiceFactory_Impl(CloudbridgeAppBootstrapService_Factory delegateFactory) {
        this.delegateFactory = delegateFactory;
    }

    @Override
    public CloudbridgeAppBootstrapService create(BuiltinSolution solution) {
        return this.delegateFactory.get(solution);
    }

    public static Provider<CloudbridgeAppBootstrapServiceFactory> create(CloudbridgeAppBootstrapService_Factory delegateFactory) {
        return InstanceFactory.create((Object)new CloudbridgeAppBootstrapServiceFactory_Impl(delegateFactory));
    }
}

