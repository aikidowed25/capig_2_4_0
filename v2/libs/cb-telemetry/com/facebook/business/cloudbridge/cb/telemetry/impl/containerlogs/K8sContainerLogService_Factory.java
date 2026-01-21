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
package com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs;

import com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs.K8sContainerLogService;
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
public final class K8sContainerLogService_Factory
implements Factory<K8sContainerLogService> {
    private final Provider<OpenShiftClient> kubernetesClientProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public K8sContainerLogService_Factory(Provider<OpenShiftClient> kubernetesClientProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.kubernetesClientProvider = kubernetesClientProvider;
        this.scopesProvider = scopesProvider;
    }

    public K8sContainerLogService get() {
        return K8sContainerLogService_Factory.newInstance((OpenShiftClient)this.kubernetesClientProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static K8sContainerLogService_Factory create(Provider<OpenShiftClient> kubernetesClientProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new K8sContainerLogService_Factory(kubernetesClientProvider, scopesProvider);
    }

    public static K8sContainerLogService newInstance(OpenShiftClient kubernetesClient, CloudBridgeScopes scopes) {
        return new K8sContainerLogService(kubernetesClient, scopes);
    }
}

