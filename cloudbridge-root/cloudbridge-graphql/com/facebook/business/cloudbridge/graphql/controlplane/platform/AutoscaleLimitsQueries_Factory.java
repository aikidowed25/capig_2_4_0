/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.dataPipelineBasedScale.DataPipelineBasedAutoscaleLimitsQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.eventBasedScale.EventBasedAutoscaleLimitsQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.nodeBasedScale.NodeBasedAutoscaleLimitsQuery
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.AutoscaleLimitsQueries;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.dataPipelineBasedScale.DataPipelineBasedAutoscaleLimitsQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.eventBasedScale.EventBasedAutoscaleLimitsQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.nodeBasedScale.NodeBasedAutoscaleLimitsQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AutoscaleLimitsQueries_Factory
implements Factory<AutoscaleLimitsQueries> {
    private final Provider<NodeBasedAutoscaleLimitsQuery> autoscaleLimitsQueryProvider;
    private final Provider<NodeBasedAutoscaleLimitsQuery> nodeBasedAutoscaleLimitsQueryProvider;
    private final Provider<EventBasedAutoscaleLimitsQuery> eventBasedAutoscaleLimitsQueryProvider;
    private final Provider<DataPipelineBasedAutoscaleLimitsQuery> dataPipelineBasedAutoscaleLimitsQueryProvider;

    public AutoscaleLimitsQueries_Factory(Provider<NodeBasedAutoscaleLimitsQuery> autoscaleLimitsQueryProvider, Provider<NodeBasedAutoscaleLimitsQuery> nodeBasedAutoscaleLimitsQueryProvider, Provider<EventBasedAutoscaleLimitsQuery> eventBasedAutoscaleLimitsQueryProvider, Provider<DataPipelineBasedAutoscaleLimitsQuery> dataPipelineBasedAutoscaleLimitsQueryProvider) {
        this.autoscaleLimitsQueryProvider = autoscaleLimitsQueryProvider;
        this.nodeBasedAutoscaleLimitsQueryProvider = nodeBasedAutoscaleLimitsQueryProvider;
        this.eventBasedAutoscaleLimitsQueryProvider = eventBasedAutoscaleLimitsQueryProvider;
        this.dataPipelineBasedAutoscaleLimitsQueryProvider = dataPipelineBasedAutoscaleLimitsQueryProvider;
    }

    public AutoscaleLimitsQueries get() {
        return AutoscaleLimitsQueries_Factory.newInstance((NodeBasedAutoscaleLimitsQuery)this.autoscaleLimitsQueryProvider.get(), (NodeBasedAutoscaleLimitsQuery)this.nodeBasedAutoscaleLimitsQueryProvider.get(), (EventBasedAutoscaleLimitsQuery)this.eventBasedAutoscaleLimitsQueryProvider.get(), (DataPipelineBasedAutoscaleLimitsQuery)this.dataPipelineBasedAutoscaleLimitsQueryProvider.get());
    }

    public static AutoscaleLimitsQueries_Factory create(Provider<NodeBasedAutoscaleLimitsQuery> autoscaleLimitsQueryProvider, Provider<NodeBasedAutoscaleLimitsQuery> nodeBasedAutoscaleLimitsQueryProvider, Provider<EventBasedAutoscaleLimitsQuery> eventBasedAutoscaleLimitsQueryProvider, Provider<DataPipelineBasedAutoscaleLimitsQuery> dataPipelineBasedAutoscaleLimitsQueryProvider) {
        return new AutoscaleLimitsQueries_Factory(autoscaleLimitsQueryProvider, nodeBasedAutoscaleLimitsQueryProvider, eventBasedAutoscaleLimitsQueryProvider, dataPipelineBasedAutoscaleLimitsQueryProvider);
    }

    public static AutoscaleLimitsQueries newInstance(NodeBasedAutoscaleLimitsQuery autoscaleLimitsQuery, NodeBasedAutoscaleLimitsQuery nodeBasedAutoscaleLimitsQuery, EventBasedAutoscaleLimitsQuery eventBasedAutoscaleLimitsQuery, DataPipelineBasedAutoscaleLimitsQuery dataPipelineBasedAutoscaleLimitsQuery) {
        return new AutoscaleLimitsQueries(autoscaleLimitsQuery, nodeBasedAutoscaleLimitsQuery, eventBasedAutoscaleLimitsQuery, dataPipelineBasedAutoscaleLimitsQuery);
    }
}

