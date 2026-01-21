/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.K8sCertExpireTimeMetricsProvider;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class K8sCertExpireTimeMetricsProvider_Factory
implements Factory<K8sCertExpireTimeMetricsProvider> {
    private final Provider<CloudBridgeScopes> scopesProvider;

    public K8sCertExpireTimeMetricsProvider_Factory(Provider<CloudBridgeScopes> scopesProvider) {
        this.scopesProvider = scopesProvider;
    }

    public K8sCertExpireTimeMetricsProvider get() {
        return K8sCertExpireTimeMetricsProvider_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get());
    }

    public static K8sCertExpireTimeMetricsProvider_Factory create(Provider<CloudBridgeScopes> scopesProvider) {
        return new K8sCertExpireTimeMetricsProvider_Factory(scopesProvider);
    }

    public static K8sCertExpireTimeMetricsProvider newInstance(CloudBridgeScopes scopes) {
        return new K8sCertExpireTimeMetricsProvider(scopes);
    }
}

