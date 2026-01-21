/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.ratelimit.RateLimiter
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.dataplane.RateLimitHandler;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.ratelimit.RateLimiter;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class RateLimitHandler_Factory
implements Factory<RateLimitHandler> {
    private final Provider<RateLimiter> rateLimiterProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public RateLimitHandler_Factory(Provider<RateLimiter> rateLimiterProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.rateLimiterProvider = rateLimiterProvider;
        this.flagsProvider = flagsProvider;
    }

    public RateLimitHandler get() {
        return RateLimitHandler_Factory.newInstance((RateLimiter)this.rateLimiterProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static RateLimitHandler_Factory create(Provider<RateLimiter> rateLimiterProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new RateLimitHandler_Factory(rateLimiterProvider, flagsProvider);
    }

    public static RateLimitHandler newInstance(RateLimiter rateLimiter, CloudbridgeFlags flags) {
        return new RateLimitHandler(rateLimiter, flags);
    }
}

