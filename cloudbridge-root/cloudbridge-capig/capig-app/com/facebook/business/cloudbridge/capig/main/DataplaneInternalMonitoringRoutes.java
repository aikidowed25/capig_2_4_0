/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.web.eventMetrics.EventMetricsHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.profileTelemetry.ProfileTelemetryHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.scheduler.CapigSchedulerTriggerHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTask
 *  io.vertx.core.Handler
 *  io.vertx.core.http.HttpServerResponse
 *  io.vertx.core.json.Json
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.controlplane.web.eventMetrics.EventMetricsHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.profileTelemetry.ProfileTelemetryHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.scheduler.CapigSchedulerTriggerHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTask;
import io.vertx.core.Handler;
import io.vertx.core.http.HttpServerResponse;
import io.vertx.core.json.Json;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/DataplaneInternalMonitoringRoutes;", "", "eventMetricsHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/eventMetrics/EventMetricsHandler;", "profileTelemetryHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/profileTelemetry/ProfileTelemetryHandler;", "schedulerTriggerHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/scheduler/CapigSchedulerTriggerHandler;", "schedulerTasks", "", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTask;", "(Lcom/facebook/business/cloudbridge/capig/controlplane/web/eventMetrics/EventMetricsHandler;Lcom/facebook/business/cloudbridge/capig/controlplane/web/profileTelemetry/ProfileTelemetryHandler;Lcom/facebook/business/cloudbridge/capig/controlplane/web/scheduler/CapigSchedulerTriggerHandler;Ljava/util/List;)V", "addOpenApiRoutes", "", "router", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDataplaneInternalMonitoringRoutes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataplaneInternalMonitoringRoutes.kt\ncom/facebook/business/cloudbridge/capig/main/DataplaneInternalMonitoringRoutes\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,56:1\n774#2:57\n865#2,2:58\n1557#2:60\n1628#2,3:61\n*S KotlinDebug\n*F\n+ 1 DataplaneInternalMonitoringRoutes.kt\ncom/facebook/business/cloudbridge/capig/main/DataplaneInternalMonitoringRoutes\n*L\n51#1:57\n51#1:58,2\n52#1:60\n52#1:61,3\n*E\n"})
public final class DataplaneInternalMonitoringRoutes {
    @NotNull
    private final EventMetricsHandler eventMetricsHandler;
    @NotNull
    private final ProfileTelemetryHandler profileTelemetryHandler;
    @NotNull
    private final CapigSchedulerTriggerHandler schedulerTriggerHandler;
    @NotNull
    private final List<SchedulerTask> schedulerTasks;

    @Inject
    public DataplaneInternalMonitoringRoutes(@NotNull EventMetricsHandler eventMetricsHandler, @NotNull ProfileTelemetryHandler profileTelemetryHandler, @NotNull CapigSchedulerTriggerHandler schedulerTriggerHandler, @Named(value="scheduler task list") @NotNull List<SchedulerTask> schedulerTasks) {
        Intrinsics.checkNotNullParameter((Object)eventMetricsHandler, (String)"eventMetricsHandler");
        Intrinsics.checkNotNullParameter((Object)profileTelemetryHandler, (String)"profileTelemetryHandler");
        Intrinsics.checkNotNullParameter((Object)schedulerTriggerHandler, (String)"schedulerTriggerHandler");
        Intrinsics.checkNotNullParameter(schedulerTasks, (String)"schedulerTasks");
        this.eventMetricsHandler = eventMetricsHandler;
        this.profileTelemetryHandler = profileTelemetryHandler;
        this.schedulerTriggerHandler = schedulerTriggerHandler;
        this.schedulerTasks = schedulerTasks;
    }

    public final void addOpenApiRoutes(@NotNull RouterBuilder router) {
        Intrinsics.checkNotNullParameter((Object)router, (String)"router");
        router.getRoute("publishProfileTelemetryMetrics").addHandler((Handler)this.profileTelemetryHandler);
        router.getRoute("triggerSchedulerJob").addHandler((Handler)this.schedulerTriggerHandler);
        router.getRoute("getEventMetrics").addHandler((Handler)this.eventMetricsHandler);
        router.getRoute("getSchedulerTasks").addHandler(arg_0 -> DataplaneInternalMonitoringRoutes.addOpenApiRoutes$lambda$2(this, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private static final void addOpenApiRoutes$lambda$2(DataplaneInternalMonitoringRoutes this$0, RoutingContext ctx) {
        void $this$mapTo$iv$iv;
        void $this$map$iv;
        SchedulerTask it;
        void $this$filterTo$iv$iv;
        Iterable $this$filter$iv = this$0.schedulerTasks;
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            it = (SchedulerTask)element$iv$iv;
            boolean bl = false;
            if (!it.getEnabled()) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        List currentTask = (List)destination$iv$iv;
        $this$filter$iv = currentTask;
        HttpServerResponse httpServerResponse = ctx.response();
        boolean $i$f$map = false;
        $this$filterTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            it = (SchedulerTask)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(new JsonObject(it.toMap()));
        }
        httpServerResponse.end(Json.encodePrettily((Object)((List)destination$iv$iv)));
    }
}

