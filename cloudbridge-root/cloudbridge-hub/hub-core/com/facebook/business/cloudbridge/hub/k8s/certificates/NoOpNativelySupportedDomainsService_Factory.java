/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates;

import com.facebook.business.cloudbridge.hub.k8s.certificates.NoOpNativelySupportedDomainsService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NoOpNativelySupportedDomainsService_Factory
implements Factory<NoOpNativelySupportedDomainsService> {
    public NoOpNativelySupportedDomainsService get() {
        return NoOpNativelySupportedDomainsService_Factory.newInstance();
    }

    public static NoOpNativelySupportedDomainsService_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoOpNativelySupportedDomainsService newInstance() {
        return new NoOpNativelySupportedDomainsService();
    }

    private static final class InstanceHolder {
        private static final NoOpNativelySupportedDomainsService_Factory INSTANCE = new NoOpNativelySupportedDomainsService_Factory();

        private InstanceHolder() {
        }
    }
}

