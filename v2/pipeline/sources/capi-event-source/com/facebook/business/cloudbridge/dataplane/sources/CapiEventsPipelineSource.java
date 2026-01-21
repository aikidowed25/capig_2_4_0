/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.pipeline.api.PipelineSource
 *  com.facebook.business.pipeline.api.PipelineSource$DefaultImpls
 *  com.facebook.business.pipeline.metrics.PipelineSourceMetricsHandler
 *  io.vertx.core.Handler
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.sources;

import com.facebook.business.cloudbridge.dataplane.AppInstrumentHandler;
import com.facebook.business.cloudbridge.dataplane.CapiEventsRequestBodyHandler;
import com.facebook.business.cloudbridge.dataplane.CrashMinidumpHandler;
import com.facebook.business.cloudbridge.dataplane.DataSourceIdPathParamHandler;
import com.facebook.business.cloudbridge.dataplane.DataSourceIdPayloadParamHandler;
import com.facebook.business.cloudbridge.dataplane.DeferralLinkHandler;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.pipeline.api.PipelineSource;
import com.facebook.business.pipeline.metrics.PipelineSourceMetricsHandler;
import io.vertx.core.Handler;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@\u00a2\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u0019R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/sources/CapiEventsPipelineSource;", "Lcom/facebook/business/pipeline/api/PipelineSource;", "capiRequestHandler", "Lcom/facebook/business/cloudbridge/dataplane/CapiEventsRequestBodyHandler;", "dataSourceIdPathParamHandler", "Lcom/facebook/business/cloudbridge/dataplane/DataSourceIdPathParamHandler;", "dataSourceIdPayloadParamHandler", "Lcom/facebook/business/cloudbridge/dataplane/DataSourceIdPayloadParamHandler;", "deferralLinkHandler", "Lcom/facebook/business/cloudbridge/dataplane/DeferralLinkHandler;", "appInstrumentHandler", "Lcom/facebook/business/cloudbridge/dataplane/AppInstrumentHandler;", "crashMinidumpHandler", "Lcom/facebook/business/cloudbridge/dataplane/CrashMinidumpHandler;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "(Lcom/facebook/business/cloudbridge/dataplane/CapiEventsRequestBodyHandler;Lcom/facebook/business/cloudbridge/dataplane/DataSourceIdPathParamHandler;Lcom/facebook/business/cloudbridge/dataplane/DataSourceIdPayloadParamHandler;Lcom/facebook/business/cloudbridge/dataplane/DeferralLinkHandler;Lcom/facebook/business/cloudbridge/dataplane/AppInstrumentHandler;Lcom/facebook/business/cloudbridge/dataplane/CrashMinidumpHandler;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;)V", "trackingHandler", "Lcom/facebook/business/pipeline/metrics/PipelineSourceMetricsHandler;", "addRoutes", "", "router", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "(Lio/vertx/ext/web/openapi/router/RouterBuilder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
public final class CapiEventsPipelineSource
implements PipelineSource {
    @NotNull
    private final CapiEventsRequestBodyHandler capiRequestHandler;
    @NotNull
    private final DataSourceIdPathParamHandler dataSourceIdPathParamHandler;
    @NotNull
    private final DataSourceIdPayloadParamHandler dataSourceIdPayloadParamHandler;
    @NotNull
    private final DeferralLinkHandler deferralLinkHandler;
    @NotNull
    private final AppInstrumentHandler appInstrumentHandler;
    @NotNull
    private final CrashMinidumpHandler crashMinidumpHandler;
    @NotNull
    private final PipelineSourceMetricsHandler trackingHandler;

    @Inject
    public CapiEventsPipelineSource(@NotNull CapiEventsRequestBodyHandler capiRequestHandler, @NotNull DataSourceIdPathParamHandler dataSourceIdPathParamHandler, @NotNull DataSourceIdPayloadParamHandler dataSourceIdPayloadParamHandler, @NotNull DeferralLinkHandler deferralLinkHandler, @NotNull AppInstrumentHandler appInstrumentHandler, @NotNull CrashMinidumpHandler crashMinidumpHandler, @NotNull CloudbridgeMetrics metrics) {
        Intrinsics.checkNotNullParameter((Object)((Object)capiRequestHandler), (String)"capiRequestHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)dataSourceIdPathParamHandler), (String)"dataSourceIdPathParamHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)dataSourceIdPayloadParamHandler), (String)"dataSourceIdPayloadParamHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)deferralLinkHandler), (String)"deferralLinkHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)appInstrumentHandler), (String)"appInstrumentHandler");
        Intrinsics.checkNotNullParameter((Object)((Object)crashMinidumpHandler), (String)"crashMinidumpHandler");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        this.capiRequestHandler = capiRequestHandler;
        this.dataSourceIdPathParamHandler = dataSourceIdPathParamHandler;
        this.dataSourceIdPayloadParamHandler = dataSourceIdPayloadParamHandler;
        this.deferralLinkHandler = deferralLinkHandler;
        this.appInstrumentHandler = appInstrumentHandler;
        this.crashMinidumpHandler = crashMinidumpHandler;
        this.trackingHandler = new PipelineSourceMetricsHandler("capi_events", metrics);
    }

    @Nullable
    public Object start(@NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object addRoutes(@NotNull RouterBuilder router, @NotNull Continuation<? super Unit> $completion) {
        router.getRoute("postCapiEvents").addHandler((Handler)this.trackingHandler).addHandler((Handler)this.dataSourceIdPathParamHandler).addHandler((Handler)this.capiRequestHandler);
        router.getRoute("postAppEvents").addHandler((Handler)this.trackingHandler).addHandler((Handler)this.dataSourceIdPayloadParamHandler).addHandler((Handler)this.capiRequestHandler);
        router.getRoute("postAppEventsWithVersion").addHandler((Handler)this.trackingHandler).addHandler((Handler)this.dataSourceIdPayloadParamHandler).addHandler((Handler)this.capiRequestHandler);
        router.getRoute("postAppCrashShield").addHandler((Handler)this.trackingHandler).addHandler((Handler)this.dataSourceIdPayloadParamHandler).addHandler((Handler)this.appInstrumentHandler);
        router.getRoute("postAppCrashShieldWithVersion").addHandler((Handler)this.trackingHandler).addHandler((Handler)this.dataSourceIdPayloadParamHandler).addHandler((Handler)this.appInstrumentHandler);
        router.getRoute("postAppCrashMinidump").addHandler((Handler)this.trackingHandler).addHandler((Handler)this.crashMinidumpHandler);
        router.getRoute("postAppCrashMinidumpWithVersion").addHandler((Handler)this.trackingHandler).addHandler((Handler)this.crashMinidumpHandler);
        router.getRoute("getAppDeferralLink").addHandler((Handler)this.trackingHandler).addHandler((Handler)this.deferralLinkHandler);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PipelineSource.DefaultImpls.stop((PipelineSource)this, $completion);
    }
}

