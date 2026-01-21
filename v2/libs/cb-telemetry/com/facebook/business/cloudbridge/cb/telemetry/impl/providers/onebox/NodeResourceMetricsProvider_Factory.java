/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.fabric8.openshift.client.OpenShiftClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.onebox;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.onebox.NodeResourceMetricsProvider;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.openshift.client.OpenShiftClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class NodeResourceMetricsProvider_Factory
implements Factory<NodeResourceMetricsProvider> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<OpenShiftClient> kubernetesClientProvider;

    public NodeResourceMetricsProvider_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<OpenShiftClient> kubernetesClientProvider) {
        this.scopesProvider = scopesProvider;
        this.kubernetesClientProvider = kubernetesClientProvider;
    }

    public NodeResourceMetricsProvider get() {
        return NodeResourceMetricsProvider_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (OpenShiftClient)this.kubernetesClientProvider.get());
    }

    public static NodeResourceMetricsProvider_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<OpenShiftClient> kubernetesClientProvider) {
        return new NodeResourceMetricsProvider_Factory(scopesProvider, kubernetesClientProvider);
    }

    public static NodeResourceMetricsProvider newInstance(CloudBridgeScopes scopes, OpenShiftClient kubernetesClient) {
        return new NodeResourceMetricsProvider(scopes, kubernetesClient);
    }
}

