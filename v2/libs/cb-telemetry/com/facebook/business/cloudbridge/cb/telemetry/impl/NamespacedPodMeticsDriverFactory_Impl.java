/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.InstanceFactory
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl;

import com.facebook.business.cloudbridge.cb.telemetry.impl.NamespacedPodMeticsDriverFactory;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.NamespacedPodsMeticsDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.NamespacedPodsMeticsDriver_Factory;
import dagger.internal.DaggerGenerated;
import dagger.internal.InstanceFactory;
import javax.inject.Provider;

@DaggerGenerated
public final class NamespacedPodMeticsDriverFactory_Impl
implements NamespacedPodMeticsDriverFactory {
    private final NamespacedPodsMeticsDriver_Factory delegateFactory;

    NamespacedPodMeticsDriverFactory_Impl(NamespacedPodsMeticsDriver_Factory delegateFactory) {
        this.delegateFactory = delegateFactory;
    }

    @Override
    public NamespacedPodsMeticsDriver create(String[] namespaces) {
        return this.delegateFactory.get(namespaces);
    }

    public static Provider<NamespacedPodMeticsDriverFactory> create(NamespacedPodsMeticsDriver_Factory delegateFactory) {
        return InstanceFactory.create((Object)new NamespacedPodMeticsDriverFactory_Impl(delegateFactory));
    }
}

