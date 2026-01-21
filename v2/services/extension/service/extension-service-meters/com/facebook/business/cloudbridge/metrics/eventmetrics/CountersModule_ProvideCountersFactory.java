/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.metrics.eventmetrics;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.metrics.eventmetrics.CountersModule;
import com.facebook.business.cloudbridge.metrics.eventmetrics.InMemoryCounters;
import com.facebook.business.cloudbridge.metrics.eventmetrics.LiteInMemoryCounters;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CountersModule_ProvideCountersFactory
implements Factory<Counters> {
    private final CountersModule module;
    private final Provider<LiteInMemoryCounters> liteProvider;
    private final Provider<InMemoryCounters> inMemoryProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public CountersModule_ProvideCountersFactory(CountersModule module, Provider<LiteInMemoryCounters> liteProvider, Provider<InMemoryCounters> inMemoryProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.liteProvider = liteProvider;
        this.inMemoryProvider = inMemoryProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public Counters get() {
        return CountersModule_ProvideCountersFactory.provideCounters(this.module, this.liteProvider, this.inMemoryProvider, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static CountersModule_ProvideCountersFactory create(CountersModule module, Provider<LiteInMemoryCounters> liteProvider, Provider<InMemoryCounters> inMemoryProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new CountersModule_ProvideCountersFactory(module, liteProvider, inMemoryProvider, clusterMetadataProvider);
    }

    public static Counters provideCounters(CountersModule instance, Provider<LiteInMemoryCounters> liteProvider, Provider<InMemoryCounters> inMemoryProvider, ClusterMetadata clusterMetadata) {
        return (Counters)Preconditions.checkNotNullFromProvides((Object)instance.provideCounters(liteProvider, inMemoryProvider, clusterMetadata));
    }
}

