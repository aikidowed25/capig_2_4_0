/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.elasticloadbalancingv2.ElasticLoadBalancingV2Client
 */
package com.facebook.business.cloudbridge.aws;

import com.facebook.business.cloudbridge.aws.ALBManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.kubernetes.client.KubernetesClient;
import javax.inject.Provider;
import software.amazon.awssdk.services.elasticloadbalancingv2.ElasticLoadBalancingV2Client;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ALBManager_Factory
implements Factory<ALBManager> {
    private final Provider<KubernetesClient> kubernetesClientProvider;
    private final Provider<ElasticLoadBalancingV2Client> elbClientProvider;

    public ALBManager_Factory(Provider<KubernetesClient> kubernetesClientProvider, Provider<ElasticLoadBalancingV2Client> elbClientProvider) {
        this.kubernetesClientProvider = kubernetesClientProvider;
        this.elbClientProvider = elbClientProvider;
    }

    public ALBManager get() {
        return ALBManager_Factory.newInstance((KubernetesClient)this.kubernetesClientProvider.get(), (ElasticLoadBalancingV2Client)this.elbClientProvider.get());
    }

    public static ALBManager_Factory create(Provider<KubernetesClient> kubernetesClientProvider, Provider<ElasticLoadBalancingV2Client> elbClientProvider) {
        return new ALBManager_Factory(kubernetesClientProvider, elbClientProvider);
    }

    public static ALBManager newInstance(KubernetesClient kubernetesClient, ElasticLoadBalancingV2Client elbClient) {
        return new ALBManager(kubernetesClient, elbClient);
    }
}

