/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.infra.core.impl.ClusterSecretServiceCacheWrapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ClusterSecretServiceCacheWrapper_Factory
implements Factory<ClusterSecretServiceCacheWrapper> {
    private final Provider<ClusterSecretService> delegateProvider;

    public ClusterSecretServiceCacheWrapper_Factory(Provider<ClusterSecretService> delegateProvider) {
        this.delegateProvider = delegateProvider;
    }

    public ClusterSecretServiceCacheWrapper get() {
        return ClusterSecretServiceCacheWrapper_Factory.newInstance((ClusterSecretService)this.delegateProvider.get());
    }

    public static ClusterSecretServiceCacheWrapper_Factory create(Provider<ClusterSecretService> delegateProvider) {
        return new ClusterSecretServiceCacheWrapper_Factory(delegateProvider);
    }

    public static ClusterSecretServiceCacheWrapper newInstance(ClusterSecretService delegate) {
        return new ClusterSecretServiceCacheWrapper(delegate);
    }
}

