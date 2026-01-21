/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.access.user.UserAccessPatterns
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.user;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.access.user.UserAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.user.UserAccessPatterns;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class UserAccessDaoImpl_Factory
implements Factory<UserAccessDaoImpl> {
    private final Provider<UserAccessPatterns> userAccessPatternsProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public UserAccessDaoImpl_Factory(Provider<UserAccessPatterns> userAccessPatternsProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.userAccessPatternsProvider = userAccessPatternsProvider;
        this.metricsProvider = metricsProvider;
        this.scopesProvider = scopesProvider;
    }

    public UserAccessDaoImpl get() {
        return UserAccessDaoImpl_Factory.newInstance((UserAccessPatterns)this.userAccessPatternsProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static UserAccessDaoImpl_Factory create(Provider<UserAccessPatterns> userAccessPatternsProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new UserAccessDaoImpl_Factory(userAccessPatternsProvider, metricsProvider, scopesProvider);
    }

    public static UserAccessDaoImpl newInstance(UserAccessPatterns userAccessPatterns, CloudbridgeMetrics metrics, CloudBridgeScopes scopes) {
        return new UserAccessDaoImpl(userAccessPatterns, metrics, scopes);
    }
}

