/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfigCacheWrapper
 *  com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfigReadManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.PlatformGraphQLModule;
import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfigCacheWrapper;
import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfigReadManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class PlatformGraphQLModule_ProvideRolloutConfigCacheWrapperFactory
implements Factory<RolloutConfigCacheWrapper> {
    private final Provider<RolloutConfigReadManager> rolloutConfigReadManagerProvider;

    public PlatformGraphQLModule_ProvideRolloutConfigCacheWrapperFactory(Provider<RolloutConfigReadManager> rolloutConfigReadManagerProvider) {
        this.rolloutConfigReadManagerProvider = rolloutConfigReadManagerProvider;
    }

    public RolloutConfigCacheWrapper get() {
        return PlatformGraphQLModule_ProvideRolloutConfigCacheWrapperFactory.provideRolloutConfigCacheWrapper((RolloutConfigReadManager)this.rolloutConfigReadManagerProvider.get());
    }

    public static PlatformGraphQLModule_ProvideRolloutConfigCacheWrapperFactory create(Provider<RolloutConfigReadManager> rolloutConfigReadManagerProvider) {
        return new PlatformGraphQLModule_ProvideRolloutConfigCacheWrapperFactory(rolloutConfigReadManagerProvider);
    }

    public static RolloutConfigCacheWrapper provideRolloutConfigCacheWrapper(RolloutConfigReadManager rolloutConfigReadManager) {
        return (RolloutConfigCacheWrapper)Preconditions.checkNotNullFromProvides((Object)PlatformGraphQLModule.INSTANCE.provideRolloutConfigCacheWrapper(rolloutConfigReadManager));
    }
}

