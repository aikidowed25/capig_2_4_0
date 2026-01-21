/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.AutoscaleManager
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.nodeBasedScale;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.nodeBasedScale.NodeBasedAutoscaleLimitsQuery;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NodeBasedAutoscaleLimitsQuery_Factory
implements Factory<NodeBasedAutoscaleLimitsQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AutoscaleManager> autoscaleManagerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public NodeBasedAutoscaleLimitsQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AutoscaleManager> autoscaleManagerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.scopesProvider = scopesProvider;
        this.autoscaleManagerProvider = autoscaleManagerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public NodeBasedAutoscaleLimitsQuery get() {
        return NodeBasedAutoscaleLimitsQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AutoscaleManager)this.autoscaleManagerProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static NodeBasedAutoscaleLimitsQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AutoscaleManager> autoscaleManagerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new NodeBasedAutoscaleLimitsQuery_Factory(scopesProvider, autoscaleManagerProvider, clusterMetadataProvider);
    }

    public static NodeBasedAutoscaleLimitsQuery newInstance(CloudBridgeScopes scopes, AutoscaleManager autoscaleManager, ClusterMetadata clusterMetadata) {
        return new NodeBasedAutoscaleLimitsQuery(scopes, autoscaleManager, clusterMetadata);
    }
}

