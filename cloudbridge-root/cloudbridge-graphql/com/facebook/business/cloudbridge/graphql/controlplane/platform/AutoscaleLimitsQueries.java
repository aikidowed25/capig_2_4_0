/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.dataPipelineBasedScale.DataPipelineBasedAutoscaleLimitsQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.eventBasedScale.EventBasedAutoscaleLimitsQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.nodeBasedScale.NodeBasedAutoscaleLimitsQuery
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.dataPipelineBasedScale.DataPipelineBasedAutoscaleLimitsQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.eventBasedScale.EventBasedAutoscaleLimitsQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.autoscalelimits.nodeBasedScale.NodeBasedAutoscaleLimitsQuery;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/AutoscaleLimitsQueries;", "", "autoscaleLimitsQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/nodeBasedScale/NodeBasedAutoscaleLimitsQuery;", "nodeBasedAutoscaleLimitsQuery", "eventBasedAutoscaleLimitsQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/eventBasedScale/EventBasedAutoscaleLimitsQuery;", "dataPipelineBasedAutoscaleLimitsQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/dataPipelineBasedScale/DataPipelineBasedAutoscaleLimitsQuery;", "(Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/nodeBasedScale/NodeBasedAutoscaleLimitsQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/nodeBasedScale/NodeBasedAutoscaleLimitsQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/eventBasedScale/EventBasedAutoscaleLimitsQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/dataPipelineBasedScale/DataPipelineBasedAutoscaleLimitsQuery;)V", "getAutoscaleLimitsQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/nodeBasedScale/NodeBasedAutoscaleLimitsQuery;", "getDataPipelineBasedAutoscaleLimitsQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/dataPipelineBasedScale/DataPipelineBasedAutoscaleLimitsQuery;", "getEventBasedAutoscaleLimitsQuery", "()Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/autoscalelimits/eventBasedScale/EventBasedAutoscaleLimitsQuery;", "getNodeBasedAutoscaleLimitsQuery", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class AutoscaleLimitsQueries {
    @NotNull
    private final NodeBasedAutoscaleLimitsQuery autoscaleLimitsQuery;
    @NotNull
    private final NodeBasedAutoscaleLimitsQuery nodeBasedAutoscaleLimitsQuery;
    @NotNull
    private final EventBasedAutoscaleLimitsQuery eventBasedAutoscaleLimitsQuery;
    @NotNull
    private final DataPipelineBasedAutoscaleLimitsQuery dataPipelineBasedAutoscaleLimitsQuery;

    @Inject
    public AutoscaleLimitsQueries(@NotNull NodeBasedAutoscaleLimitsQuery autoscaleLimitsQuery, @NotNull NodeBasedAutoscaleLimitsQuery nodeBasedAutoscaleLimitsQuery, @NotNull EventBasedAutoscaleLimitsQuery eventBasedAutoscaleLimitsQuery, @NotNull DataPipelineBasedAutoscaleLimitsQuery dataPipelineBasedAutoscaleLimitsQuery) {
        Intrinsics.checkNotNullParameter((Object)autoscaleLimitsQuery, (String)"autoscaleLimitsQuery");
        Intrinsics.checkNotNullParameter((Object)nodeBasedAutoscaleLimitsQuery, (String)"nodeBasedAutoscaleLimitsQuery");
        Intrinsics.checkNotNullParameter((Object)eventBasedAutoscaleLimitsQuery, (String)"eventBasedAutoscaleLimitsQuery");
        Intrinsics.checkNotNullParameter((Object)dataPipelineBasedAutoscaleLimitsQuery, (String)"dataPipelineBasedAutoscaleLimitsQuery");
        this.autoscaleLimitsQuery = autoscaleLimitsQuery;
        this.nodeBasedAutoscaleLimitsQuery = nodeBasedAutoscaleLimitsQuery;
        this.eventBasedAutoscaleLimitsQuery = eventBasedAutoscaleLimitsQuery;
        this.dataPipelineBasedAutoscaleLimitsQuery = dataPipelineBasedAutoscaleLimitsQuery;
    }

    @NotNull
    public final NodeBasedAutoscaleLimitsQuery getAutoscaleLimitsQuery() {
        return this.autoscaleLimitsQuery;
    }

    @NotNull
    public final NodeBasedAutoscaleLimitsQuery getNodeBasedAutoscaleLimitsQuery() {
        return this.nodeBasedAutoscaleLimitsQuery;
    }

    @NotNull
    public final EventBasedAutoscaleLimitsQuery getEventBasedAutoscaleLimitsQuery() {
        return this.eventBasedAutoscaleLimitsQuery;
    }

    @NotNull
    public final DataPipelineBasedAutoscaleLimitsQuery getDataPipelineBasedAutoscaleLimitsQuery() {
        return this.dataPipelineBasedAutoscaleLimitsQuery;
    }
}

