/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.autoscaling.AutoScalingClient
 *  software.amazon.awssdk.services.eks.EksClient
 */
package com.facebook.business.cloudbridge.autoscale.impl.eks;

import com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSClientWrapper;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.autoscaling.AutoScalingClient;
import software.amazon.awssdk.services.eks.EksClient;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EKSClientWrapper_Factory
implements Factory<EKSClientWrapper> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<EksClient> eksClientProvider;
    private final Provider<AutoScalingClient> autoscalingClientProvider;
    private final Provider<ClusterAutoscaleService> clusterAutoscaleServiceProvider;

    public EKSClientWrapper_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<EksClient> eksClientProvider, Provider<AutoScalingClient> autoscalingClientProvider, Provider<ClusterAutoscaleService> clusterAutoscaleServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.eksClientProvider = eksClientProvider;
        this.autoscalingClientProvider = autoscalingClientProvider;
        this.clusterAutoscaleServiceProvider = clusterAutoscaleServiceProvider;
    }

    public EKSClientWrapper get() {
        return EKSClientWrapper_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (EksClient)this.eksClientProvider.get(), (AutoScalingClient)this.autoscalingClientProvider.get(), (ClusterAutoscaleService)this.clusterAutoscaleServiceProvider.get());
    }

    public static EKSClientWrapper_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<EksClient> eksClientProvider, Provider<AutoScalingClient> autoscalingClientProvider, Provider<ClusterAutoscaleService> clusterAutoscaleServiceProvider) {
        return new EKSClientWrapper_Factory(scopesProvider, eksClientProvider, autoscalingClientProvider, clusterAutoscaleServiceProvider);
    }

    public static EKSClientWrapper newInstance(CloudBridgeScopes scopes, EksClient eksClient, AutoScalingClient autoscalingClient, ClusterAutoscaleService clusterAutoscaleService) {
        return new EKSClientWrapper(scopes, eksClient, autoscalingClient, clusterAutoscaleService);
    }
}

