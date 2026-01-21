/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.ContainerLogModel
 *  com.facebook.business.cloudbridge.cb.telemetry.ContainerLogService
 *  com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.telemetry.util.web.GetPixelsForAllTenantsKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.web.activeTelemetry;

import com.facebook.business.cloudbridge.cb.telemetry.ContainerLogModel;
import com.facebook.business.cloudbridge.cb.telemetry.ContainerLogService;
import com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.hub.web.activeTelemetry.LogsTelemetryPayload;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.telemetry.util.web.GetPixelsForAllTenantsKt;
import java.time.Instant;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ(\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/activeTelemetry/LogsTelemetryService;", "", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "containerLogService", "Lcom/facebook/business/cloudbridge/cb/telemetry/ContainerLogService;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/cb/telemetry/ContainerLogService;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;)V", "getMessage", "Lkotlinx/coroutines/flow/Flow;", "Lcom/facebook/business/cloudbridge/commons/activeTelemetry/TelemetryMessage;", "Lcom/facebook/business/cloudbridge/hub/web/activeTelemetry/LogsTelemetryPayload;", "tenantIds", "", "", "feedbackID", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class LogsTelemetryService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final ContainerLogService containerLogService;
    @NotNull
    private final DataSourceDbDaoCacheWrapper dataSourceDbDao;
    @NotNull
    public static final String SYSTEM = "LOGS";
    @NotNull
    public static final String PAYLOAD_VERSION = "log-payload-v1";

    @Inject
    public LogsTelemetryService(@NotNull ClusterMetadata clusterMetadata, @NotNull ContainerLogService containerLogService, @NotNull DataSourceDbDaoCacheWrapper dataSourceDbDao) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)containerLogService, (String)"containerLogService");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        this.clusterMetadata = clusterMetadata;
        this.containerLogService = containerLogService;
        this.dataSourceDbDao = dataSourceDbDao;
    }

    @NotNull
    public final Flow<TelemetryMessage<LogsTelemetryPayload>> getMessage(@NotNull List<String> tenantIds, @NotNull String feedbackID) {
        Intrinsics.checkNotNullParameter(tenantIds, (String)"tenantIds");
        Intrinsics.checkNotNullParameter((Object)feedbackID, (String)"feedbackID");
        return FlowKt.flow((Function2)((Function2)new Function2<FlowCollector<? super TelemetryMessage<LogsTelemetryPayload>>, Continuation<? super Unit>, Object>(tenantIds, this, feedbackID, null){
            Object L$1;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ List<String> $tenantIds;
            final /* synthetic */ LogsTelemetryService this$0;
            final /* synthetic */ String $feedbackID;
            {
                this.$tenantIds = $tenantIds;
                this.this$0 = $receiver;
                this.$feedbackID = $feedbackID;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$flow = (FlowCollector)this.L$0;
                        this.L$0 = $this$flow;
                        this.label = 1;
                        v0 = GetPixelsForAllTenantsKt.getPixelsForAllTenants(this.$tenantIds, (DataSourceDbDaoCacheWrapper)LogsTelemetryService.access$getDataSourceDbDao$p(this.this$0), (Continuation)((Continuation)this));
                        if (v0 == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        $this$flow = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        pixels = (List)v0;
                        this.L$0 = $this$flow;
                        this.L$1 = pixels;
                        this.label = 2;
                        v1 = LogsTelemetryService.access$getContainerLogService$p(this.this$0).getLogs((Continuation)this);
                        if (v1 == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl29
                    }
                    case 2: {
                        pixels = (List)this.L$1;
                        $this$flow = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl29:
                        // 2 sources

                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 3;
                        v2 = ((Flow)v1).collect(new FlowCollector((FlowCollector<? super TelemetryMessage<LogsTelemetryPayload>>)$this$flow, this.this$0, pixels, this.$feedbackID){
                            final /* synthetic */ FlowCollector<TelemetryMessage<LogsTelemetryPayload>> $$this$flow;
                            final /* synthetic */ LogsTelemetryService this$0;
                            final /* synthetic */ List<String> $pixels;
                            final /* synthetic */ String $feedbackID;
                            {
                                this.$$this$flow = $$this$flow;
                                this.this$0 = $receiver;
                                this.$pixels = $pixels;
                                this.$feedbackID = $feedbackID;
                            }

                            public final Object emit(ContainerLogModel containerLog, Continuation<? super Unit> $completion) {
                                Pair[] pairArray = new Pair[]{TuplesKt.to((Object)(containerLog.getNameSpace() + "/" + containerLog.getPodName() + "/" + containerLog.getContainerName()), (Object)containerLog.getPIIRedactedLogs())};
                                Object object = this.$$this$flow.emit((Object)new TelemetryMessage("LOGS", "logs-" + LogsTelemetryService.access$getClusterMetadata$p(this.this$0).getAppVersion(), String.valueOf(Instant.now().getEpochSecond()), "log-payload-v1", this.$pixels, (Object)new LogsTelemetryPayload(MapsKt.mutableMapOf((Pair[])pairArray), this.$feedbackID)), $completion);
                                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    return object;
                                }
                                return Unit.INSTANCE;
                            }
                        }, (Continuation)this);
                        if (v2 == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl39
                    }
                    case 3: {
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl39:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(FlowCollector<? super TelemetryMessage<LogsTelemetryPayload>> p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ DataSourceDbDaoCacheWrapper access$getDataSourceDbDao$p(LogsTelemetryService $this) {
        return $this.dataSourceDbDao;
    }

    public static final /* synthetic */ ContainerLogService access$getContainerLogService$p(LogsTelemetryService $this) {
        return $this.containerLogService;
    }

    public static final /* synthetic */ ClusterMetadata access$getClusterMetadata$p(LogsTelemetryService $this) {
        return $this.clusterMetadata;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/activeTelemetry/LogsTelemetryService$Companion;", "", "()V", "PAYLOAD_VERSION", "", "SYSTEM", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

