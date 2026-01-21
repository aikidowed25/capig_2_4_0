/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantHelper
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PluginProcessorInfo
 *  com.facebook.business.cloudbridge.telemetry.FunnelEvent
 *  com.facebook.business.cloudbridge.telemetry.FunnelEventError
 *  com.facebook.business.cloudbridge.telemetry.FunnelEventPipelineData
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.DataFilterDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineDestinationFilterDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineFilterManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.utils.PluginUtilKt;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantHelper;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PluginProcessorInfo;
import com.facebook.business.cloudbridge.telemetry.FunnelEvent;
import com.facebook.business.cloudbridge.telemetry.FunnelEventError;
import com.facebook.business.cloudbridge.telemetry.FunnelEventPipelineData;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001BG\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012J\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0014J\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0014J\u0017\u0010\u0018\u001a\u0013\u0012\u000f\u0012\r\u0012\t\u0012\u00070\u0019\u00a2\u0006\u0002\b\u001a0\u00150\u0014J\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00150\u0014J\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00150\u0014J\u0012\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0014J\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00150\u0014J\u0012\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00150\u0014R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/DataPipelineMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "pipelineFilterManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineFilterManager;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "telemetryLogger", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineFilterManager;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "createConversionApiGatewayPipeline", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;", "createPipelineHandler", "deletePipelineHandler", "", "Lorg/jspecify/annotations/Nullable;", "updateDestinationPipelineFilterHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDestinationFilterDTO;", "updatePipelineFilterHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DataFilterDTO;", "updatePipelineHandler", "updatePipelineProcessorHandler", "", "upgradeSGWPipelineFromExistingMetaDest", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataPipelineMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final PipelineManager pipelineManager;
    @NotNull
    private final PipelineFilterManager pipelineFilterManager;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final DataSourceDbDao dataSourceDbDao;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final InfraTelemetryPublisher telemetryLogger;
    @NotNull
    private final CloudbridgeFlags flags;

    @Inject
    public DataPipelineMutations(@NotNull CloudBridgeScopes scopes, @NotNull PipelineManager pipelineManager, @NotNull PipelineFilterManager pipelineFilterManager, @NotNull TenantDbDao tenantDbDao, @NotNull DataSourceDbDao dataSourceDbDao, @NotNull ConfigDao configDao, @NotNull InfraTelemetryPublisher telemetryLogger, @NotNull CloudbridgeFlags flags) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        Intrinsics.checkNotNullParameter((Object)pipelineFilterManager, (String)"pipelineFilterManager");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)telemetryLogger, (String)"telemetryLogger");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        this.scopes = scopes;
        this.pipelineManager = pipelineManager;
        this.pipelineFilterManager = pipelineFilterManager;
        this.tenantDbDao = tenantDbDao;
        this.dataSourceDbDao = dataSourceDbDao;
        this.configDao = configDao;
        this.telemetryLogger = telemetryLogger;
        this.flags = flags;
    }

    @NotNull
    public final DataFetcher<CompletionStage<PipelineDTO>> createPipelineHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super PipelineDTO>, Object>(this, null){
            Object L$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataPipelineMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("name");
                        Intrinsics.checkNotNull((Object)object3);
                        String name = (String)object3;
                        PipelineManager pipelineManager = DataPipelineMutations.access$getPipelineManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        String string = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"id(...)");
                        this.L$0 = env;
                        this.L$1 = tenantId;
                        this.label = 1;
                        Object object4 = PipelineManager.createDataPipeline$default(pipelineManager, tenantId, name, null, string, (Continuation)this, 4, null);
                        Object object5 = object4;
                        PipelineDTO createdPipeline = (PipelineDTO)object5;
                        if (object4 != object2) return createdPipeline;
                        return object2;
                    }
                    case 1: {
                        Object object6;
                        void $result;
                        PipelineDTO createdPipeline;
                        Object object5;
                        String tenantId = (String)this.L$1;
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            object5 = $result;
                            return createdPipeline;
                        }
                        catch (Exception ex) {
                            void var3_4;
                            InfraTelemetryPublisher infraTelemetryPublisher = DataPipelineMutations.access$getTelemetryLogger$p(this.this$0);
                            String string = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                            FunnelEventError funnelEventError = new FunnelEventError(ex);
                            FunnelEventPipelineData funnelEventPipelineData = new FunnelEventPipelineData(null, null, null, null, null, PipelineType.GATEWAY_PIPELINE.toString(), null, null, 223, null);
                            Intrinsics.checkNotNull((Object)string);
                            Intrinsics.checkNotNull((Object)tenantId);
                            this.L$0 = ex;
                            this.L$1 = null;
                            this.label = 2;
                            Object object7 = infraTelemetryPublisher.logFunnelEvent(new FunnelEvent("pipeline_create", string, (String)var3_4, funnelEventError, funnelEventPipelineData, null, 32, null), (Continuation)this);
                            object6 = object7;
                            if (object7 != object2) throw new BadRequestSGException("Failed to create data pipeline, message = " + ex.getMessage(), null, 2, null);
                            return object2;
                        }
                    }
                    case 2: {
                        void $result;
                        Exception ex = (Exception)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object6 = $result;
                        throw new BadRequestSGException("Failed to create data pipeline, message = " + ex.getMessage(), null, 2, null);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super PipelineDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<String>> upgradeSGWPipelineFromExistingMetaDest() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super String>, Object>(this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataPipelineMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var10_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("dataSetId");
                        Intrinsics.checkNotNull((Object)v0);
                        dataSetId = (String)v0;
                        this.L$0 = env;
                        this.L$1 = dataSetId;
                        this.label = 1;
                        v1 = DataPipelineMutations.access$getDataSourceDbDao$p(this.this$0).getTenantId(dataSetId, (Continuation)this);
                        if (v1 == var10_2) {
                            return var10_2;
                        }
                        ** GOTO lbl21
                    }
                    case 1: {
                        dataSetId = (String)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl21:
                        // 2 sources

                        if ((var5_6 = (CharSequence)(tenantId = (String)v1)) == null || StringsKt.isBlank((CharSequence)var5_6) != false) {
                            throw new BadRequestSGException("Tenant not located for given data set.", null, 2, null);
                        }
                        this.L$0 = env;
                        this.L$1 = dataSetId;
                        this.L$2 = tenantId;
                        this.label = 2;
                        v2 = DataPipelineMutations.access$getPipelineManager$p(this.this$0).getPipelineIdsFromDataSource(tenantId, dataSetId, (Continuation<? super List<String>>)((Continuation)this));
                        if (v2 == var10_2) {
                            return var10_2;
                        }
                        ** GOTO lbl37
                    }
                    case 2: {
                        tenantId = (String)this.L$2;
                        dataSetId = (String)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl37:
                        // 2 sources

                        pipelineIds = (List)v2;
                        this.L$0 = env;
                        this.L$1 = dataSetId;
                        this.L$2 = tenantId;
                        this.L$3 = pipelineIds;
                        this.label = 3;
                        v3 = DataPipelineMutations.access$getPipelineManager$p(this.this$0).getPipelineConfig(tenantId, (String)CollectionsKt.first((List)pipelineIds), (Continuation<? super PipelineConfig>)((Continuation)this));
                        if (v3 == var10_2) {
                            return var10_2;
                        }
                        ** GOTO lbl54
                    }
                    case 3: {
                        pipelineIds = (List)this.L$3;
                        tenantId = (String)this.L$2;
                        dataSetId = (String)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl54:
                        // 2 sources

                        pipeline = (PipelineConfig)v3;
                        if (((Collection)pipelineIds).size() > 1 || ((Collection)pipeline.getDestinationConfig()).size() > 1 || !Intrinsics.areEqual((Object)((DestinationConfig)CollectionsKt.first((List)pipeline.getDestinationConfig())).getType(), (Object)DataDestinationType.META_CONVERSIONS_API.toString())) {
                            throw new BadRequestSGException("Please only use this end point for upgrading instance.", null, 2, null);
                        }
                        destinationId = ((DestinationConfig)CollectionsKt.first((List)pipeline.getDestinationConfig())).getId();
                        v4 = DataPipelineMutations.access$getPipelineManager$p(this.this$0);
                        v5 = "Signals Gateway(" + dataSetId + ")";
                        var9_9 = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                        Intrinsics.checkNotNullExpressionValue((Object)var9_9, (String)"id(...)");
                        this.L$0 = tenantId;
                        this.L$1 = destinationId;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 4;
                        v6 = PipelineManager.createDataPipeline$default(v4, tenantId, v5, null, var9_9, (Continuation)this, 4, null);
                        if (v6 == var10_2) {
                            return var10_2;
                        }
                        ** GOTO lbl76
                    }
                    case 4: {
                        destinationId = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl76:
                        // 2 sources

                        newFPP = (PipelineDTO)v6;
                        this.L$0 = tenantId;
                        this.L$1 = null;
                        this.label = 5;
                        v7 = DataPipelineMutations.access$getPipelineManager$p(this.this$0).addDataDestination(tenantId, newFPP.getId(), destinationId, DataDestinationType.META_CONVERSIONS_API.toString(), (Continuation<? super Unit>)((Continuation)this));
                        if (v7 == var10_2) {
                            return var10_2;
                        }
                        ** GOTO lbl88
                    }
                    case 5: {
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v7 = $result;
lbl88:
                        // 2 sources

                        return tenantId;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super String> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<PipelineDTO>> createConversionApiGatewayPipeline() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super PipelineDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataPipelineMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var21_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        this.L$0 = env;
                        this.label = 1;
                        v0 = DataPipelineMutations.access$getFlags$p(this.this$0).get("capig_deprecation", (Continuation)this);
                        if (v0 == var21_2) {
                            return var21_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        v1 = ((CloudbridgeFlagSet)v0).getBool("pipeline_migration_enabled");
                        v2 = isCapigDeprecationEnabled = v1 != null ? v1 : false;
                        if (isCapigDeprecationEnabled) {
                            throw new BadRequestSGException("Conversions API Gateway data pipeline is no longer supported", null, 2, null);
                        }
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        dataPipelineName = (String)env.getArgument("pipelineName");
                        v3 = env.getArgument("pixelId");
                        Intrinsics.checkNotNull((Object)v3);
                        metaPixelIdParam = (String)v3;
                        businessId = (String)env.getArgument("businessId");
                        externalId = (String)env.getArgument("externalId");
                        createOB = (Boolean)env.getArgument("createOB");
                        v4 = env.getArgument("accessToken");
                        Intrinsics.checkNotNull((Object)v4);
                        accessToken = (String)v4;
                        apiVersion = (String)env.getArgument("apiVersion");
                        var12_15 = apiVersion;
                        if (var12_15 == null || var12_15.length() == 0) {
                            apiVersion = "v21.0";
                        }
                        this.L$0 = env;
                        this.L$1 = tenantId;
                        this.L$2 = dataPipelineName;
                        this.L$3 = metaPixelIdParam;
                        this.L$4 = businessId;
                        this.L$5 = externalId;
                        this.L$6 = createOB;
                        this.L$7 = accessToken;
                        this.L$8 = apiVersion;
                        this.label = 2;
                        v5 = PluginUtilKt.isMetaCapiPluginEnabled(DataPipelineMutations.access$getConfigDao$p(this.this$0), (Continuation<? super Boolean>)((Continuation)this));
                        ** if (v5 != var21_2) goto lbl50
lbl49:
                        // 1 sources

                        return var21_2;
lbl50:
                        // 1 sources

                        ** GOTO lbl65
                    }
                    case 2: {
                        apiVersion = (String)this.L$8;
                        accessToken = (String)this.L$7;
                        createOB = (Boolean)this.L$6;
                        externalId = (String)this.L$5;
                        businessId = (String)this.L$4;
                        metaPixelIdParam = (String)this.L$3;
                        dataPipelineName = (String)this.L$2;
                        tenantId = (String)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl65:
                        // 2 sources

                        if (!((Boolean)v5).booleanValue()) {
                            throw new BadRequestSGException("Cannot create META_CAPI data pipeline when Meta Conversions API plugin is not enabled", null, 2, null);
                        }
                        this.L$0 = env;
                        this.L$1 = tenantId;
                        this.L$2 = dataPipelineName;
                        this.L$3 = metaPixelIdParam;
                        this.L$4 = businessId;
                        this.L$5 = externalId;
                        this.L$6 = createOB;
                        this.L$7 = accessToken;
                        this.L$8 = apiVersion;
                        this.label = 3;
                        v6 = DataPipelineMutations.access$getDataSourceDbDao$p(this.this$0).getTenantId(metaPixelIdParam, (Continuation)this);
                        ** if (v6 != var21_2) goto lbl80
lbl79:
                        // 1 sources

                        return var21_2;
lbl80:
                        // 1 sources

                        ** GOTO lbl95
                    }
                    case 3: {
                        apiVersion = (String)this.L$8;
                        accessToken = (String)this.L$7;
                        createOB = (Boolean)this.L$6;
                        externalId = (String)this.L$5;
                        businessId = (String)this.L$4;
                        metaPixelIdParam = (String)this.L$3;
                        dataPipelineName = (String)this.L$2;
                        tenantId = (String)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl95:
                        // 2 sources

                        if ((existTenantId = (String)v6) != null) {
                            throw new BadRequestSGException("Data source " + metaPixelIdParam + " already exist in tenant " + existTenantId, null, 2, null);
                        }
                        this.L$0 = env;
                        this.L$1 = tenantId;
                        this.L$2 = dataPipelineName;
                        this.L$3 = metaPixelIdParam;
                        this.L$4 = businessId;
                        this.L$5 = externalId;
                        this.L$6 = createOB;
                        this.L$7 = accessToken;
                        this.L$8 = apiVersion;
                        this.label = 4;
                        v7 = TenantHelper.INSTANCE.getTenantFromEnv(env, DataPipelineMutations.access$getTenantDbDao$p(this.this$0), (Continuation)this);
                        ** if (v7 != var21_2) goto lbl110
lbl109:
                        // 1 sources

                        return var21_2;
lbl110:
                        // 1 sources

                        ** GOTO lbl125
                    }
                    case 4: {
                        apiVersion = (String)this.L$8;
                        accessToken = (String)this.L$7;
                        createOB = (Boolean)this.L$6;
                        externalId = (String)this.L$5;
                        businessId = (String)this.L$4;
                        metaPixelIdParam = (String)this.L$3;
                        dataPipelineName = (String)this.L$2;
                        tenantId = (String)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v7 = $result;
lbl125:
                        // 2 sources

                        tenant = (Tenant)v7;
                        var14_18 = DataPipelineMutations.access$getPipelineManager$p(this.this$0);
                        var15_19 = "Meta Pixel (" + metaPixelIdParam + ")";
                        var16_20 = DataSourceType.META_PIXEL.toString();
                        var17_21 = "Meta Dataset (" + metaPixelIdParam + ")";
                        var18_22 = DataDestinationType.META_CONVERSIONS_API.toString();
                        var19_23 = apiVersion;
                        var20_24 = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                        Intrinsics.checkNotNull((Object)var20_24);
                        this.L$0 = env;
                        this.L$1 = tenantId;
                        this.L$2 = metaPixelIdParam;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.label = 5;
                        v8 = var14_18.createMetaCAPIDataPipeline(tenant, dataPipelineName, metaPixelIdParam, var15_19, var16_20, var17_21, var18_22, accessToken, var19_23, businessId, externalId, createOB, var20_24, (Continuation<? super PipelineDTO>)((Continuation)this));
                        ** if (v8 != var21_2) goto lbl147
lbl146:
                        // 1 sources

                        return var21_2;
lbl147:
                        // 1 sources

                        ** GOTO lbl156
                    }
                    case 5: {
                        metaPixelIdParam = (String)this.L$2;
                        tenantId = (String)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v8 = $result;
lbl156:
                            // 2 sources

                            var7_8 = (PipelineDTO)v8;
                            break;
                        }
                        catch (Exception ex) {
                            v9 = DataPipelineMutations.access$getTelemetryLogger$p(this.this$0);
                            var9_12 = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                            var10_13 = new FunnelEventError(ex);
                            var12_16 = PipelineType.META_CAPI_PIPELINE.toString();
                            var11_14 = new FunnelEventPipelineData(null, null, null, null, null, var12_16, metaPixelIdParam, null, 159, null);
                            Intrinsics.checkNotNull((Object)var9_12);
                            Intrinsics.checkNotNull((Object)tenantId);
                            this.L$0 = ex;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.L$8 = null;
                            this.label = 6;
                            v10 = v9.logFunnelEvent(new FunnelEvent("pipeline_create", var9_12, tenantId, var10_13, var11_14, null, 32, null), (Continuation)this);
                            if (v10 == var21_2) {
                                return var21_2;
                            }
                            ** GOTO lbl184
                        }
                    }
                    case 6: {
                        ex = (Exception)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v10 = $result;
lbl184:
                        // 2 sources

                        throw new BadRequestSGException("Failed to create Conversions API Gateway data pipeline, message = " + ex.getMessage(), null, 2, null);
                    }
                }
                return var7_8;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super PipelineDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<PipelineDTO>> updatePipelineHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super PipelineDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            boolean Z$0;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataPipelineMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var10_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputAsMap = (Map)v0;
                        v1 = inputAsMap.get("id");
                        Intrinsics.checkNotNull(v1, (String)"null cannot be cast to non-null type kotlin.String");
                        id = (String)v1;
                        v2 = DataPipelineMutations.access$getPipelineManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = tenantId;
                        this.L$1 = inputAsMap;
                        this.L$2 = id;
                        this.label = 1;
                        v3 = PipelineManager.getPipeline$default(v2, tenantId, id, null, null, null, false, (Continuation)this, 60, null);
                        if (v3 == var10_2) {
                            return var10_2;
                        }
                        ** GOTO lbl29
                    }
                    case 1: {
                        id = (String)this.L$2;
                        inputAsMap = (Map)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl29:
                        // 2 sources

                        pipeline = (PipelineDTO)v3;
                        if (inputAsMap.containsKey("name")) {
                            v4 = inputAsMap.get("name");
                            Intrinsics.checkNotNull(v4, (String)"null cannot be cast to non-null type kotlin.String");
                            v5 = (String)v4;
                        } else {
                            v5 = name = pipeline.getName();
                        }
                        if (inputAsMap.containsKey("active")) {
                            var9_9 = inputAsMap.get("active");
                            Intrinsics.checkNotNull(var9_9, (String)"null cannot be cast to non-null type kotlin.Boolean");
                            v6 = (Boolean)var9_9;
                        } else {
                            v6 = pipeline.getActive();
                        }
                        active = v6;
                        v7 = DataPipelineMutations.access$getPipelineManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = id;
                        this.L$1 = pipeline;
                        this.L$2 = name;
                        this.Z$0 = active;
                        this.label = 2;
                        v8 = v7.updatePipeline(tenantId, id, name, active != false, (Continuation<? super Unit>)((Continuation)this));
                        if (v8 == var10_2) {
                            return var10_2;
                        }
                        ** GOTO lbl61
                    }
                    case 2: {
                        active = this.Z$0;
                        name = (String)this.L$2;
                        pipeline = (PipelineDTO)this.L$1;
                        id = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v8 = $result;
lbl61:
                        // 2 sources

                        return new PipelineDTO(id, name, active != false, pipeline.getType(), pipeline.getDataSources(), pipeline.getDataDestinations(), pipeline.getDataFilter(), pipeline.getPipelineDestinationFilters());
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super PipelineDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> updatePipelineProcessorHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataPipelineMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void $this$mapTo$iv$iv;
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("id");
                        Intrinsics.checkNotNull((Object)object3);
                        String pipelineID = (String)object3;
                        Object object4 = env.getArgument("processorList");
                        Intrinsics.checkNotNull((Object)object4);
                        Iterable $this$map$iv = (Iterable)object4;
                        boolean $i$f$map = false;
                        Iterable iterable = $this$map$iv;
                        Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        boolean $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            void it;
                            LinkedHashMap linkedHashMap = (LinkedHashMap)item$iv$iv;
                            Collection collection = destination$iv$iv;
                            boolean bl = false;
                            V v = it.get("name");
                            Intrinsics.checkNotNull(v);
                            String string = (String)v;
                            V v2 = it.get("configurationJSON");
                            Intrinsics.checkNotNull(v2);
                            collection.add(new PluginProcessorInfo(string, (String)v2));
                        }
                        List processorList = (List)destination$iv$iv;
                        PipelineManager pipelineManager = DataPipelineMutations.access$getPipelineManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object5 = pipelineManager.updatePipelineProcessor(tenantId, pipelineID, processorList, (Continuation<? super Unit>)((Continuation)this));
                        if (object5 != object2) return Boxing.boxBoolean((boolean)true);
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object5 = $result;
                        return Boxing.boxBoolean((boolean)true);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<String>> deletePipelineHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super String>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataPipelineMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("id");
                        Intrinsics.checkNotNull((Object)object3);
                        String id = (String)object3;
                        PipelineManager pipelineManager = DataPipelineMutations.access$getPipelineManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        String string = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"id(...)");
                        this.L$0 = id;
                        this.label = 1;
                        Object object4 = pipelineManager.deletePipeline(tenantId, id, string, (Continuation<? super Unit>)((Continuation)this));
                        if (object4 != object2) return id;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        String id = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return id;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super String> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<DataFilterDTO>> updatePipelineFilterHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFilterDTO>, Object>(this, null){
            Object L$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataPipelineMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var22_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputAsMap = (Map)v0;
                        v1 = inputAsMap.get("pipelineId");
                        Intrinsics.checkNotNull(v1, (String)"null cannot be cast to non-null type kotlin.String");
                        pipelineId = (String)v1;
                        filterStatus = (Boolean)inputAsMap.get("filterStatus");
                        var8_8 = inputAsMap;
                        key$iv = "blockedEventTypes";
                        $i$f$getListOfType = false;
                        v2 = $this$getListOfType$iv.get(key$iv);
                        if (v2 == null) ** GOTO lbl38
                        it$iv = v2;
                        $i$a$-let-AsListOfTypeKt$getListOfType$1$iv = false;
                        $this$asListOfType$iv$iv = (List<E>)it$iv;
                        $i$f$asListOfType = false;
                        $this$all$iv$iv$iv = $this$asListOfType$iv$iv;
                        $i$f$all = false;
                        if (!($this$all$iv$iv$iv instanceof Collection) || !((Collection)$this$all$iv$iv$iv).isEmpty()) ** GOTO lbl28
                        v3 = true;
                        ** GOTO lbl36
lbl28:
                        // 1 sources

                        var17_20 = $this$all$iv$iv$iv.iterator();
                        while (var17_20.hasNext()) {
                            it$iv$iv = element$iv$iv$iv = var17_20.next();
                            $i$a$-all-AsListOfTypeKt$asListOfType$1$iv$iv = false;
                            if (it$iv$iv instanceof String) continue;
                            v3 = false;
                            ** GOTO lbl36
                        }
                        v3 = true;
lbl36:
                        // 3 sources

                        v4 = v3 ? $this$asListOfType$iv$iv : null;
                        ** GOTO lbl39
lbl38:
                        // 1 sources

                        v4 = null;
lbl39:
                        // 2 sources

                        if (v4 != null) {
                            $this$map$iv = v4;
                            $i$f$map = false;
                            $i$f$getListOfType = $this$map$iv;
                            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                            $i$f$mapTo = false;
                            for (T item$iv$iv : $this$mapTo$iv$iv) {
                                $this$all$iv$iv$iv = (String)item$iv$iv;
                                var21_24 = destination$iv$iv;
                                $i$a$-map-DataPipelineMutations$updatePipelineFilterHandler$1$blockedEventTypes$1 = false;
                                var21_24.add(it);
                            }
                            v5 = (List)destination$iv$iv;
                        } else {
                            v5 = blockedEventTypes = null;
                        }
                        if (blockedEventTypes != null) {
                            v6 = DataPipelineMutations.access$getPipelineFilterManager$p(this.this$0);
                            Intrinsics.checkNotNull((Object)tenantId);
                            this.L$0 = filterStatus;
                            this.L$1 = blockedEventTypes;
                            this.label = 1;
                            v7 = v6.updatePipelineFilterWithBlockedEventTypes((String)var3_4, pipelineId, blockedEventTypes, (Continuation<? super Unit>)((Continuation)this));
                            if (v7 == var22_2) {
                                return var22_2;
                            }
                        }
                        ** GOTO lbl71
                    }
                    case 1: {
                        blockedEventTypes = (List)this.L$1;
                        filterStatus = (Boolean)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v7 = $result;
lbl71:
                        // 2 sources

                        v8 = Intrinsics.areEqual((Object)filterStatus, (Object)Boxing.boxBoolean((boolean)true));
                        v9 = blockedEventTypes;
                        if (v9 == null) {
                            v9 = CollectionsKt.emptyList();
                        }
                        return new DataFilterDTO(v8, v9);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFilterDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<PipelineDestinationFilterDTO>> updateDestinationPipelineFilterHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super PipelineDestinationFilterDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataPipelineMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var23_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        v0 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v0);
                        inputAsMap = (Map)v0;
                        v1 = inputAsMap.get("pipelineId");
                        Intrinsics.checkNotNull(v1, (String)"null cannot be cast to non-null type kotlin.String");
                        pipelineId = (String)v1;
                        v2 = inputAsMap.get("destinationId");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                        destinationId = (String)v2;
                        var9_8 = inputAsMap;
                        key$iv = "destinationFilterBlockedEventTypes";
                        $i$f$getListOfType = false;
                        v3 = $this$getListOfType$iv.get(key$iv);
                        if (v3 == null) ** GOTO lbl40
                        it$iv = v3;
                        $i$a$-let-AsListOfTypeKt$getListOfType$1$iv = false;
                        $this$asListOfType$iv$iv = (List<E>)it$iv;
                        $i$f$asListOfType = false;
                        $this$all$iv$iv$iv = $this$asListOfType$iv$iv;
                        $i$f$all = false;
                        if (!($this$all$iv$iv$iv instanceof Collection) || !((Collection)$this$all$iv$iv$iv).isEmpty()) ** GOTO lbl30
                        v4 = true;
                        ** GOTO lbl38
lbl30:
                        // 1 sources

                        var18_20 = $this$all$iv$iv$iv.iterator();
                        while (var18_20.hasNext()) {
                            it$iv$iv = element$iv$iv$iv = var18_20.next();
                            $i$a$-all-AsListOfTypeKt$asListOfType$1$iv$iv = false;
                            if (it$iv$iv instanceof String) continue;
                            v4 = false;
                            ** GOTO lbl38
                        }
                        v4 = true;
lbl38:
                        // 3 sources

                        v5 = v4 ? $this$asListOfType$iv$iv : null;
                        ** GOTO lbl41
lbl40:
                        // 1 sources

                        v5 = null;
lbl41:
                        // 2 sources

                        if (v5 != null) {
                            $this$map$iv = v5;
                            $i$f$map = false;
                            $i$f$getListOfType = $this$map$iv;
                            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                            $i$f$mapTo = false;
                            for (T item$iv$iv : $this$mapTo$iv$iv) {
                                $this$all$iv$iv$iv = (String)item$iv$iv;
                                var22_24 = destination$iv$iv;
                                $i$a$-map-DataPipelineMutations$updateDestinationPipelineFilterHandler$1$destinationFilterBlockedEventTypes$1 = false;
                                var22_24.add(it);
                            }
                            v6 = (List)destination$iv$iv;
                        } else {
                            v6 = destinationFilterBlockedEventTypes = null;
                        }
                        if (destinationFilterBlockedEventTypes != null) {
                            v7 = DataPipelineMutations.access$getPipelineFilterManager$p(this.this$0);
                            Intrinsics.checkNotNull((Object)tenantId);
                            this.L$0 = pipelineId;
                            this.L$1 = destinationId;
                            this.L$2 = destinationFilterBlockedEventTypes;
                            this.label = 1;
                            v8 = v7.updatePipelineDestinationFilterWithBlockedEvents((String)var3_4, pipelineId, destinationId, destinationFilterBlockedEventTypes, (Continuation<? super Unit>)((Continuation)this));
                            if (v8 == var23_2) {
                                return var23_2;
                            }
                        }
                        ** GOTO lbl75
                    }
                    case 1: {
                        destinationFilterBlockedEventTypes = (List)this.L$2;
                        destinationId = (String)this.L$1;
                        pipelineId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v8 = $result;
lbl75:
                        // 2 sources

                        pipelineDestinationFilterId = "pipelineDestinationFilter:" + pipelineId + ":" + destinationId;
                        v9 = destinationFilterBlockedEventTypes;
                        if (v9 == null) {
                            v9 = CollectionsKt.emptyList();
                        }
                        return new PipelineDestinationFilterDTO(pipelineDestinationFilterId, destinationId, ((Collection)(blockedEvents = v9)).isEmpty() == false, blockedEvents);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super PipelineDestinationFilterDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ PipelineManager access$getPipelineManager$p(DataPipelineMutations $this) {
        return $this.pipelineManager;
    }

    public static final /* synthetic */ InfraTelemetryPublisher access$getTelemetryLogger$p(DataPipelineMutations $this) {
        return $this.telemetryLogger;
    }

    public static final /* synthetic */ DataSourceDbDao access$getDataSourceDbDao$p(DataPipelineMutations $this) {
        return $this.dataSourceDbDao;
    }

    public static final /* synthetic */ CloudbridgeFlags access$getFlags$p(DataPipelineMutations $this) {
        return $this.flags;
    }

    public static final /* synthetic */ ConfigDao access$getConfigDao$p(DataPipelineMutations $this) {
        return $this.configDao;
    }

    public static final /* synthetic */ TenantDbDao access$getTenantDbDao$p(DataPipelineMutations $this) {
        return $this.tenantDbDao;
    }

    public static final /* synthetic */ PipelineFilterManager access$getPipelineFilterManager$p(DataPipelineMutations $this) {
        return $this.pipelineFilterManager;
    }
}

