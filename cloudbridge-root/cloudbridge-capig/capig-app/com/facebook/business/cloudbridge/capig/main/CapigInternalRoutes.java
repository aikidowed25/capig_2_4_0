/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.web.audience.CustomAudienceAggregationHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.audience.CustomAudienceHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.audience.CustomAudienceOptimizationHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.DiagnosticsRoutesHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.offlineEvent.FileEventsAsyncJobHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.pipelineHealth.PipelineHealthMetricsHandler
 *  com.facebook.business.cloudbridge.commons.kover.CoverageIgnore
 *  io.vertx.core.Handler
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.controlplane.web.audience.CustomAudienceAggregationHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.audience.CustomAudienceHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.audience.CustomAudienceOptimizationHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.DiagnosticsRoutesHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.offlineEvent.FileEventsAsyncJobHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.pipelineHealth.PipelineHealthMetricsHandler;
import com.facebook.business.cloudbridge.commons.kover.CoverageIgnore;
import io.vertx.core.Handler;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@CoverageIgnore(reason="This class adds routes to router. We write integration tests for these APIs")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/CapigInternalRoutes;", "", "diagnosticsHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/DiagnosticsRoutesHandler;", "fileEventsAsyncJobHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/offlineEvent/FileEventsAsyncJobHandler;", "customAudienceHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/audience/CustomAudienceHandler;", "customAudienceAggregationHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/audience/CustomAudienceAggregationHandler;", "pipelineHealthMetricsHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/pipelineHealth/PipelineHealthMetricsHandler;", "customAudienceOptimizationHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/audience/CustomAudienceOptimizationHandler;", "(Lcom/facebook/business/cloudbridge/capig/controlplane/web/diagnostics/DiagnosticsRoutesHandler;Lcom/facebook/business/cloudbridge/capig/controlplane/web/offlineEvent/FileEventsAsyncJobHandler;Lcom/facebook/business/cloudbridge/capig/controlplane/web/audience/CustomAudienceHandler;Lcom/facebook/business/cloudbridge/capig/controlplane/web/audience/CustomAudienceAggregationHandler;Lcom/facebook/business/cloudbridge/capig/controlplane/web/pipelineHealth/PipelineHealthMetricsHandler;Lcom/facebook/business/cloudbridge/capig/controlplane/web/audience/CustomAudienceOptimizationHandler;)V", "addInternalOpenApiRoutes", "", "router", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
public final class CapigInternalRoutes {
    @NotNull
    private final DiagnosticsRoutesHandler diagnosticsHandler;
    @NotNull
    private final FileEventsAsyncJobHandler fileEventsAsyncJobHandler;
    @NotNull
    private final CustomAudienceHandler customAudienceHandler;
    @NotNull
    private final CustomAudienceAggregationHandler customAudienceAggregationHandler;
    @NotNull
    private final PipelineHealthMetricsHandler pipelineHealthMetricsHandler;
    @NotNull
    private final CustomAudienceOptimizationHandler customAudienceOptimizationHandler;

    @Inject
    public CapigInternalRoutes(@NotNull DiagnosticsRoutesHandler diagnosticsHandler, @NotNull FileEventsAsyncJobHandler fileEventsAsyncJobHandler, @NotNull CustomAudienceHandler customAudienceHandler, @NotNull CustomAudienceAggregationHandler customAudienceAggregationHandler, @NotNull PipelineHealthMetricsHandler pipelineHealthMetricsHandler, @NotNull CustomAudienceOptimizationHandler customAudienceOptimizationHandler) {
        Intrinsics.checkNotNullParameter((Object)diagnosticsHandler, (String)"diagnosticsHandler");
        Intrinsics.checkNotNullParameter((Object)fileEventsAsyncJobHandler, (String)"fileEventsAsyncJobHandler");
        Intrinsics.checkNotNullParameter((Object)customAudienceHandler, (String)"customAudienceHandler");
        Intrinsics.checkNotNullParameter((Object)customAudienceAggregationHandler, (String)"customAudienceAggregationHandler");
        Intrinsics.checkNotNullParameter((Object)pipelineHealthMetricsHandler, (String)"pipelineHealthMetricsHandler");
        Intrinsics.checkNotNullParameter((Object)customAudienceOptimizationHandler, (String)"customAudienceOptimizationHandler");
        this.diagnosticsHandler = diagnosticsHandler;
        this.fileEventsAsyncJobHandler = fileEventsAsyncJobHandler;
        this.customAudienceHandler = customAudienceHandler;
        this.customAudienceAggregationHandler = customAudienceAggregationHandler;
        this.pipelineHealthMetricsHandler = pipelineHealthMetricsHandler;
        this.customAudienceOptimizationHandler = customAudienceOptimizationHandler;
    }

    public final void addInternalOpenApiRoutes(@NotNull RouterBuilder router) {
        Intrinsics.checkNotNullParameter((Object)router, (String)"router");
        router.getRoute("submitPipelineHealthMetrics").addHandler((Handler)this.pipelineHealthMetricsHandler);
        router.getRoute("submitDiagnostics").addHandler((Handler)this.diagnosticsHandler);
        router.getRoute("submitOfflineEvent").addHandler((Handler)this.fileEventsAsyncJobHandler);
        router.getRoute("createCustomAudience").addHandler((Handler)this.customAudienceHandler);
        router.getRoute("aggregateCustomAudience").addHandler((Handler)this.customAudienceAggregationHandler);
        router.getRoute("optimizeCustomAudience").addHandler((Handler)this.customAudienceOptimizationHandler);
    }
}

