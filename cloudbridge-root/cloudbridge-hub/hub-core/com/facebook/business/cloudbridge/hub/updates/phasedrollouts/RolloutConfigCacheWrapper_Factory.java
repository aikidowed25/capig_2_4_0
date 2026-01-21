/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Ticker
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  kotlin.coroutines.CoroutineContext
 */
package com.facebook.business.cloudbridge.hub.updates.phasedrollouts;

import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfigCacheWrapper;
import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfigReadManager;
import com.github.benmanes.caffeine.cache.Ticker;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.time.Duration;
import javax.inject.Provider;
import kotlin.coroutines.CoroutineContext;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class RolloutConfigCacheWrapper_Factory
implements Factory<RolloutConfigCacheWrapper> {
    private final Provider<RolloutConfigReadManager> configManagerProvider;
    private final Provider<Duration> timeToRefreshProvider;
    private final Provider<Ticker> tickerProvider;
    private final Provider<CoroutineContext> loaderContextProvider;

    public RolloutConfigCacheWrapper_Factory(Provider<RolloutConfigReadManager> configManagerProvider, Provider<Duration> timeToRefreshProvider, Provider<Ticker> tickerProvider, Provider<CoroutineContext> loaderContextProvider) {
        this.configManagerProvider = configManagerProvider;
        this.timeToRefreshProvider = timeToRefreshProvider;
        this.tickerProvider = tickerProvider;
        this.loaderContextProvider = loaderContextProvider;
    }

    public RolloutConfigCacheWrapper get() {
        return RolloutConfigCacheWrapper_Factory.newInstance((RolloutConfigReadManager)this.configManagerProvider.get(), (Duration)this.timeToRefreshProvider.get(), (Ticker)this.tickerProvider.get(), (CoroutineContext)this.loaderContextProvider.get());
    }

    public static RolloutConfigCacheWrapper_Factory create(Provider<RolloutConfigReadManager> configManagerProvider, Provider<Duration> timeToRefreshProvider, Provider<Ticker> tickerProvider, Provider<CoroutineContext> loaderContextProvider) {
        return new RolloutConfigCacheWrapper_Factory(configManagerProvider, timeToRefreshProvider, tickerProvider, loaderContextProvider);
    }

    public static RolloutConfigCacheWrapper newInstance(RolloutConfigReadManager configManager, Duration timeToRefresh, Ticker ticker, CoroutineContext loaderContext) {
        return new RolloutConfigCacheWrapper(configManager, timeToRefresh, ticker, loaderContext);
    }
}

