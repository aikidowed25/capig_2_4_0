/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.ratelimit;

import com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper;
import com.facebook.business.cloudbridge.ratelimit.RateLimitService;
import com.facebook.business.cloudbridge.ratelimit.RateLimiterImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class RateLimiterImpl_Factory
implements Factory<RateLimiterImpl> {
    private final Provider<RateLimitService> rateLimitServiceProvider;
    private final Provider<ConfigImageCacheWrapper> configImageWrapperProvider;

    public RateLimiterImpl_Factory(Provider<RateLimitService> rateLimitServiceProvider, Provider<ConfigImageCacheWrapper> configImageWrapperProvider) {
        this.rateLimitServiceProvider = rateLimitServiceProvider;
        this.configImageWrapperProvider = configImageWrapperProvider;
    }

    public RateLimiterImpl get() {
        return RateLimiterImpl_Factory.newInstance((RateLimitService)this.rateLimitServiceProvider.get(), (ConfigImageCacheWrapper)this.configImageWrapperProvider.get());
    }

    public static RateLimiterImpl_Factory create(Provider<RateLimitService> rateLimitServiceProvider, Provider<ConfigImageCacheWrapper> configImageWrapperProvider) {
        return new RateLimiterImpl_Factory(rateLimitServiceProvider, configImageWrapperProvider);
    }

    public static RateLimiterImpl newInstance(RateLimitService rateLimitService, ConfigImageCacheWrapper configImageWrapper) {
        return new RateLimiterImpl(rateLimitService, configImageWrapper);
    }
}

