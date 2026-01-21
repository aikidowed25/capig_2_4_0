/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.commons.web.error.IllegalArgumentSGException
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.telemetry.FunnelEvent
 *  com.facebook.business.cloudbridge.telemetry.FunnelEventError
 *  com.facebook.business.cloudbridge.telemetry.FunnelEventPipelineData
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.service;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataSourceManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.service.DataSourceLifecycleService;
import com.facebook.business.cloudbridge.capig.controlplane.utils.PluginUtilKt;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.commons.web.error.IllegalArgumentSGException;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.telemetry.FunnelEvent;
import com.facebook.business.cloudbridge.telemetry.FunnelEventError;
import com.facebook.business.cloudbridge.telemetry.FunnelEventPipelineData;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator;
import java.util.Collection;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J@\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010\u001cJ6\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0016H\u0082@\u00a2\u0006\u0002\u0010\"J\u001e\u0010#\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010%J\u001e\u0010&\u001a\u00020'2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010%J\u001a\u0010)\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016H\u0002J&\u0010*\u001a\u00020+2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0082@\u00a2\u0006\u0002\u0010,J6\u0010-\u001a\u00020.2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010/\u001a\u00020+2\u0006\u0010\u001b\u001a\u00020\u0016H\u0082@\u00a2\u0006\u0002\u00100J2\u00101\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00162\b\u00102\u001a\u0004\u0018\u00010\u00162\b\u00103\u001a\u0004\u0018\u00010'H\u0086@\u00a2\u0006\u0002\u00104J&\u00105\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00162\u0006\u00106\u001a\u000207H\u0086@\u00a2\u0006\u0002\u00108J\u0016\u00109\u001a\u00020.2\u0006\u0010\u001f\u001a\u00020\u0016H\u0082@\u00a2\u0006\u0002\u0010:J\u0012\u0010;\u001a\u00020.2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002J\u0016\u0010<\u001a\u00020.2\u0006\u0010 \u001a\u00020!H\u0082@\u00a2\u0006\u0002\u0010=J\u0012\u0010>\u001a\u00020.2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006?"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceLifecycleService;", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "telemetryLogger", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "idGenerator", "Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;", "dataSourceManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataSourceManager;", "ahPixelService", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;", "ahSdkManager", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkService;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataSourceManager;Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkService;)V", "logger", "Lmu/KLogger;", "createDataSource", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;", "tenantId", "", "dataSourceName", "dataSourceType", "pipelineId", "dataSourceIdParam", "sessionId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createDataSourceConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;", "dataSourceID", "dataSourceTypeEnum", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteDataSource", "id", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteRateLimitQps", "", "dataSourceId", "generateDataSourceId", "getAndValidatePipelineDataSource", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logDataPipelineEvents", "", "pipeline", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDataSource", "name", "active", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRateLimitQps", "qps", "", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateDataSourceIdUniqueness", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateDataSourceName", "validateMetaPixelConfig", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validatePipelineId", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDataSourceLifecycleService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataSourceLifecycleService.kt\ncom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceLifecycleService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,305:1\n1755#2,3:306\n*S KotlinDebug\n*F\n+ 1 DataSourceLifecycleService.kt\ncom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceLifecycleService\n*L\n207#1:306,3\n*E\n"})
public final class DataSourceLifecycleService {
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final InfraTelemetryPublisher telemetryLogger;
    @NotNull
    private final PipelineManager pipelineManager;
    @NotNull
    private final PipelineServiceIdGenerator idGenerator;
    @NotNull
    private final DataSourceManager dataSourceManager;
    @NotNull
    private final AhPixelService ahPixelService;
    @NotNull
    private final AhSdkService ahSdkManager;
    @NotNull
    private final KLogger logger;

    @Inject
    public DataSourceLifecycleService(@NotNull ConfigDao configDao, @NotNull InfraTelemetryPublisher telemetryLogger, @NotNull PipelineManager pipelineManager, @NotNull PipelineServiceIdGenerator idGenerator, @NotNull DataSourceManager dataSourceManager, @NotNull AhPixelService ahPixelService, @NotNull AhSdkService ahSdkManager) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)telemetryLogger, (String)"telemetryLogger");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        Intrinsics.checkNotNullParameter((Object)idGenerator, (String)"idGenerator");
        Intrinsics.checkNotNullParameter((Object)dataSourceManager, (String)"dataSourceManager");
        Intrinsics.checkNotNullParameter((Object)ahPixelService, (String)"ahPixelService");
        Intrinsics.checkNotNullParameter((Object)ahSdkManager, (String)"ahSdkManager");
        this.configDao = configDao;
        this.telemetryLogger = telemetryLogger;
        this.pipelineManager = pipelineManager;
        this.idGenerator = idGenerator;
        this.dataSourceManager = dataSourceManager;
        this.ahPixelService = ahPixelService;
        this.ahSdkManager = ahSdkManager;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createDataSource(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @Nullable String var5_5, @NotNull String var6_6, @NotNull Continuation<? super DataSourceDTO> $completion) {
        if (!($completion instanceof createDataSource.1)) ** GOTO lbl-1000
        var13_8 = $completion;
        if ((var13_8.label & -2147483648) != 0) {
            var13_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                Object L$8;
                Object L$9;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceLifecycleService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createDataSource(null, null, null, null, null, null, (Continuation<? super DataSourceDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                dataSourceTypeEnum = DataSourceType.valueOf((String)dataSourceType);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceName;
                $continuation.L$3 = dataSourceType;
                $continuation.L$4 = pipelineId;
                $continuation.L$5 = dataSourceIdParam;
                $continuation.L$6 = sessionId;
                $continuation.L$7 = dataSourceTypeEnum;
                $continuation.label = 1;
                v0 = this.validateMetaPixelConfig(dataSourceTypeEnum, (Continuation<? super Unit>)$continuation);
                ** if (v0 != var14_10) goto lbl27
lbl26:
                // 1 sources

                return var14_10;
lbl27:
                // 1 sources

                ** GOTO lbl41
            }
            case 1: {
                dataSourceTypeEnum = (DataSourceType)$continuation.L$7;
                sessionId = (String)$continuation.L$6;
                dataSourceIdParam = (String)$continuation.L$5;
                pipelineId = (String)$continuation.L$4;
                dataSourceType = (String)$continuation.L$3;
                dataSourceName = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceLifecycleService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl41:
                // 2 sources

                this.validateDataSourceName(dataSourceName);
                this.validatePipelineId(pipelineId);
                dataSourceID = this.generateDataSourceId(dataSourceTypeEnum, dataSourceIdParam);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceName;
                $continuation.L$3 = dataSourceType;
                $continuation.L$4 = pipelineId;
                $continuation.L$5 = sessionId;
                $continuation.L$6 = dataSourceTypeEnum;
                $continuation.L$7 = dataSourceID;
                $continuation.label = 2;
                v1 = this.validateDataSourceIdUniqueness(dataSourceID, (Continuation<? super Unit>)$continuation);
                ** if (v1 != var14_10) goto lbl56
lbl55:
                // 1 sources

                return var14_10;
lbl56:
                // 1 sources

                ** GOTO lbl70
            }
            case 2: {
                dataSourceID = (String)$continuation.L$7;
                dataSourceTypeEnum = (DataSourceType)$continuation.L$6;
                sessionId = (String)$continuation.L$5;
                pipelineId = (String)$continuation.L$4;
                dataSourceType = (String)$continuation.L$3;
                dataSourceName = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceLifecycleService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl70:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceName;
                $continuation.L$3 = dataSourceType;
                $continuation.L$4 = pipelineId;
                $continuation.L$5 = sessionId;
                $continuation.L$6 = dataSourceTypeEnum;
                $continuation.L$7 = dataSourceID;
                $continuation.label = 3;
                v2 = this.getAndValidatePipelineDataSource(tenantId, pipelineId, dataSourceType, (Continuation<? super PipelineDTO>)$continuation);
                ** if (v2 != var14_10) goto lbl82
lbl81:
                // 1 sources

                return var14_10;
lbl82:
                // 1 sources

                ** GOTO lbl96
            }
            case 3: {
                dataSourceID = (String)$continuation.L$7;
                dataSourceTypeEnum = (DataSourceType)$continuation.L$6;
                sessionId = (String)$continuation.L$5;
                pipelineId = (String)$continuation.L$4;
                dataSourceType = (String)$continuation.L$3;
                dataSourceName = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceLifecycleService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl96:
                // 2 sources

                pipeline = (PipelineDTO)v2;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceName;
                $continuation.L$3 = dataSourceType;
                $continuation.L$4 = pipelineId;
                $continuation.L$5 = sessionId;
                $continuation.L$6 = dataSourceTypeEnum;
                $continuation.L$7 = dataSourceID;
                $continuation.L$8 = pipeline;
                $continuation.label = 4;
                v3 = this.createDataSourceConfig(tenantId, dataSourceID, dataSourceName, dataSourceTypeEnum, pipelineId, (Continuation<? super DataSourceConfig>)$continuation);
                ** if (v3 != var14_10) goto lbl110
lbl109:
                // 1 sources

                return var14_10;
lbl110:
                // 1 sources

                ** GOTO lbl125
            }
            case 4: {
                pipeline = (PipelineDTO)$continuation.L$8;
                dataSourceID = (String)$continuation.L$7;
                dataSourceTypeEnum = (DataSourceType)$continuation.L$6;
                sessionId = (String)$continuation.L$5;
                pipelineId = (String)$continuation.L$4;
                dataSourceType = (String)$continuation.L$3;
                dataSourceName = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceLifecycleService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl125:
                // 2 sources

                config = (DataSourceConfig)v3;
                this.logger.info((Function0)new Function0<Object>(config, pipelineId){
                    final /* synthetic */ DataSourceConfig $config;
                    final /* synthetic */ String $pipelineId;
                    {
                        this.$config = $config;
                        this.$pipelineId = $pipelineId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Adding data source: " + this.$config.getId() + " to pipeline: " + this.$pipelineId;
                    }
                });
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceName;
                $continuation.L$3 = dataSourceType;
                $continuation.L$4 = pipelineId;
                $continuation.L$5 = sessionId;
                $continuation.L$6 = dataSourceTypeEnum;
                $continuation.L$7 = dataSourceID;
                $continuation.L$8 = pipeline;
                $continuation.L$9 = config;
                $continuation.label = 5;
                v4 = this.pipelineManager.addDataSource(tenantId, pipelineId, config.getId(), config.getType(), (Continuation<? super Unit>)$continuation);
                ** if (v4 != var14_10) goto lbl141
lbl140:
                // 1 sources

                return var14_10;
lbl141:
                // 1 sources

                ** GOTO lbl157
            }
            case 5: {
                config = (DataSourceConfig)$continuation.L$9;
                pipeline = (PipelineDTO)$continuation.L$8;
                dataSourceID = (String)$continuation.L$7;
                dataSourceTypeEnum = (DataSourceType)$continuation.L$6;
                sessionId = (String)$continuation.L$5;
                pipelineId = (String)$continuation.L$4;
                dataSourceType = (String)$continuation.L$3;
                dataSourceName = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceLifecycleService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl157:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceName;
                $continuation.L$3 = dataSourceType;
                $continuation.L$4 = pipelineId;
                $continuation.L$5 = sessionId;
                $continuation.L$6 = dataSourceTypeEnum;
                $continuation.L$7 = config;
                $continuation.L$8 = null;
                $continuation.L$9 = null;
                $continuation.label = 6;
                v5 = this.logDataPipelineEvents(tenantId, dataSourceID, dataSourceType, pipeline, sessionId, (Continuation<? super Unit>)$continuation);
                ** if (v5 != var14_10) goto lbl171
lbl170:
                // 1 sources

                return var14_10;
lbl171:
                // 1 sources

                ** GOTO lbl185
            }
            case 6: {
                config = (DataSourceConfig)$continuation.L$7;
                dataSourceTypeEnum = (DataSourceType)$continuation.L$6;
                sessionId = (String)$continuation.L$5;
                pipelineId = (String)$continuation.L$4;
                dataSourceType = (String)$continuation.L$3;
                dataSourceName = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceLifecycleService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
lbl185:
                    // 2 sources

                    var8_11 = new DataSourceDTO(config.getId(), dataSourceName, dataSourceTypeEnum, true, null, null, 48, null);
                    break;
                }
                catch (Exception ex) {
                    var10_15 = new FunnelEventError(ex);
                    var11_16 = new FunnelEventPipelineData(null, dataSourceType, null, null, pipelineId, null, null, null, 237, null);
                    $continuation.L$0 = ex;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.L$4 = null;
                    $continuation.L$5 = null;
                    $continuation.L$6 = null;
                    $continuation.L$7 = null;
                    $continuation.L$8 = null;
                    $continuation.L$9 = null;
                    $continuation.label = 7;
                    v6 = this.telemetryLogger.logFunnelEvent(new FunnelEvent("source_create", sessionId, var1_1, var10_15, var11_16, null, 32, null), (Continuation)$continuation);
                    if (v6 == var14_10) {
                        return var14_10;
                    }
                    ** GOTO lbl209
                }
            }
            case 7: {
                ex = (Exception)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl209:
                // 2 sources

                throw ex;
            }
        }
        return var8_11;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object updateDataSource(@NotNull String tenantId, @NotNull String dataSourceId, @Nullable String name, @Nullable Boolean active, @NotNull Continuation<? super DataSourceDTO> $completion) {
        return this.dataSourceManager.updateDataSource(tenantId, dataSourceId, name, active, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object deleteDataSource(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof deleteDataSource.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceLifecycleService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.deleteDataSource(null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = id;
                $continuation.label = 1;
                v0 = this.dataSourceManager.getDataSource(tenantId, id, (Continuation<? super DataSourceDTO>)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                id = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceLifecycleService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                if ((dataSource = (DataSourceDTO)v0).getType() == DataSourceType.META_PIXEL) {
                    throw new BadRequestSGException("Cannot delete Meta Pixel data source, delete the data pipeline that it's a part of instead", null, 2, null);
                }
                $continuation.L$0 = id;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.dataSourceManager.deleteDataSource(tenantId, id, (Continuation<? super Unit>)$continuation);
                if (v1 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl40
            }
            case 2: {
                id = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl40:
                // 2 sources

                return id;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateRateLimitQps(@NotNull String var1_1, @NotNull String var2_2, int var3_3, @NotNull Continuation<? super DataSourceDTO> $completion) {
        if (!($completion instanceof updateRateLimitQps.1)) ** GOTO lbl-1000
        var7_5 = $completion;
        if ((var7_5.label & -2147483648) != 0) {
            var7_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceLifecycleService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateRateLimitQps(null, null, 0, (Continuation<? super DataSourceDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (qps <= 0) {
                    throw new BadRequestSGException("Error updating rate limit QPS: Value must be greater than 0.", null, 2, null);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.I$0 = qps;
                $continuation.label = 1;
                v0 = this.dataSourceManager.getDataSourceConfig(tenantId, (String)dataSourceId, (Continuation<? super DataSourceConfig>)$continuation);
                if (v0 == var8_7) {
                    return var8_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                qps = $continuation.I$0;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceLifecycleService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                dataSource = (DataSourceConfig)v0;
                dataSource.getCustomConfigs().put("rateLimitQps", String.valueOf(qps));
                $continuation.L$0 = dataSource;
                $continuation.L$1 = null;
                $continuation.I$0 = qps;
                $continuation.label = 2;
                v1 = this.dataSourceManager.updateDataSourceByConfig(tenantId, dataSource, (Continuation<? super Unit>)$continuation);
                if (v1 == var8_7) {
                    return var8_7;
                }
                ** GOTO lbl44
            }
            case 2: {
                qps = $continuation.I$0;
                dataSource = (DataSourceConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl44:
                // 2 sources

                return new DataSourceDTO(dataSource.getId(), dataSource.getName(), DataSourceType.valueOf((String)dataSource.getType()), dataSource.getEnabled(), null, Boxing.boxInt((int)qps), 16, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object deleteRateLimitQps(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof deleteRateLimitQps.1)) ** GOTO lbl-1000
        var8_4 = $completion;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceLifecycleService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.deleteRateLimitQps(null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v0 = this.dataSourceManager.getDataSourceConfig(tenantId, (String)dataSourceId, (Continuation<? super DataSourceConfig>)$continuation);
                ** if (v0 != var9_6) goto lbl20
lbl19:
                // 1 sources

                return var9_6;
lbl20:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (DataSourceLifecycleService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                dataSource = (DataSourceConfig)v0;
                dataSource.getCustomConfigs().remove("rateLimitQps");
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.dataSourceManager.updateDataSourceByConfig(tenantId, dataSource, (Continuation<? super Unit>)$continuation);
                ** if (v1 != var9_6) goto lbl37
lbl36:
                // 1 sources

                return var9_6;
lbl37:
                // 1 sources

                ** GOTO lbl49
            }
            case 2: {
                this = (DataSourceLifecycleService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
                }
                catch (Exception e) {
                    errorMessage = "Error deleting rate limit QPS: " + e.getMessage();
                    this.logger.error((Throwable)e, (Function0)new Function0<Object>(errorMessage){
                        final /* synthetic */ String $errorMessage;
                        {
                            this.$errorMessage = $errorMessage;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$errorMessage;
                        }
                    });
                    throw new BadRequestSGException(errorMessage, (Throwable)e);
                }
lbl49:
                // 2 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object validateMetaPixelConfig(DataSourceType var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof validateMetaPixelConfig.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceLifecycleService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DataSourceLifecycleService.access$validateMetaPixelConfig(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (dataSourceTypeEnum != DataSourceType.META_PIXEL) ** GOTO lbl23
                $continuation.label = 1;
                v0 = PluginUtilKt.isMetaCapiPluginEnabled(this.configDao, (Continuation<? super Boolean>)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl21
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl21:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    throw new BadRequestSGException("Cannot create META_PIXEL data source when Meta Conversions API plugin is not enabled", null, 2, null);
                }
lbl23:
                // 3 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void validateDataSourceName(String dataSourceName) {
        CharSequence charSequence = dataSourceName;
        if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) {
            throw new IllegalArgumentSGException("Cannot create data source with an empty name", null, 2, null);
        }
    }

    private final void validatePipelineId(String pipelineId) {
        CharSequence charSequence = pipelineId;
        if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) {
            throw new BadRequestSGException("Cannot create data source when pipeline ID is null or empty", null, 2, null);
        }
    }

    private final String generateDataSourceId(DataSourceType dataSourceTypeEnum, String dataSourceIdParam) {
        String string = dataSourceIdParam;
        if (string == null) {
            switch (WhenMappings.$EnumSwitchMapping$0[dataSourceTypeEnum.ordinal()]) {
                case 1: 
                case 2: 
                case 3: 
                case 4: 
                case 5: {
                    string = this.idGenerator.generateLongIdForDataSource();
                    break;
                }
                default: {
                    string = this.idGenerator.generateIdForDataSource();
                }
            }
        }
        return string;
    }

    /*
     * Unable to fully structure code
     */
    private final Object getAndValidatePipelineDataSource(String var1_1, String var2_2, String var3_3, Continuation<? super PipelineDTO> $completion) {
        if (!($completion instanceof getAndValidatePipelineDataSource.1)) ** GOTO lbl-1000
        var13_5 = $completion;
        if ((var13_5.label & -2147483648) != 0) {
            var13_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceLifecycleService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DataSourceLifecycleService.access$getAndValidatePipelineDataSource(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var14_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = dataSourceType;
                $continuation.label = 1;
                v0 = PipelineManager.getPipeline$default(this.pipelineManager, (String)tenantId, (String)pipelineId, null, null, null, false, (Continuation)$continuation, 60, null);
                if (v0 == var14_7) {
                    return var14_7;
                }
                ** GOTO lbl22
            }
            case 1: {
                dataSourceType = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                pipeline = (PipelineDTO)v0;
                $this$any$iv = pipeline.getDataSources();
                $i$f$any = false;
                if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) ** GOTO lbl28
                v1 = false;
                ** GOTO lbl35
lbl28:
                // 2 sources

                for (T element$iv : $this$any$iv) {
                    it = (DataSourceDTO)element$iv;
                    $i$a$-any-DataSourceLifecycleService$getAndValidatePipelineDataSource$2 = false;
                    if (!Intrinsics.areEqual((Object)it.getType().toString(), (Object)dataSourceType)) continue;
                    v1 = true;
                    ** GOTO lbl35
                }
                v1 = false;
lbl35:
                // 3 sources

                if (v1) {
                    throw new BadRequestSGException("The pipeline already has a data source of type " + dataSourceType + ".", null, 2, null);
                }
                return pipeline;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object validateDataSourceIdUniqueness(String var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof validateDataSourceIdUniqueness.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceLifecycleService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DataSourceLifecycleService.access$validateDataSourceIdUniqueness(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = dataSourceID;
                $continuation.label = 1;
                v0 = this.dataSourceManager.getTenantIdFromDataSourceId(dataSourceID, (Continuation<? super String>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                dataSourceID = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((existingTenantId = (String)v0) != null) {
                    throw new BadRequestSGException("Data source " + dataSourceID + " already exists in tenant " + existingTenantId, null, 2, null);
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    private final Object createDataSourceConfig(String var1_1, String var2_2, String var3_3, DataSourceType var4_4, String var5_5, Continuation<? super DataSourceConfig> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    private final Object logDataPipelineEvents(String var1_1, String var2_2, String var3_3, PipelineDTO var4_4, String var5_5, Continuation<? super Unit> $completion) {
        if (!($completion instanceof logDataPipelineEvents.1)) ** GOTO lbl-1000
        var11_7 = $completion;
        if ((var11_7.label & -2147483648) != 0) {
            var11_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceLifecycleService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DataSourceLifecycleService.access$logDataPipelineEvents(this.this$0, null, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var12_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var8_10 = pipeline.getId();
                var9_11 = pipeline.getType().toString();
                var7_12 = new FunnelEventPipelineData(dataSourceId, dataSourceType, null, null, var8_10, var9_11, null, null, 204, null);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceId;
                $continuation.L$3 = dataSourceType;
                $continuation.L$4 = pipeline;
                $continuation.L$5 = sessionId;
                $continuation.label = 1;
                v0 = this.telemetryLogger.logFunnelEvent(new FunnelEvent("source_create", sessionId, tenantId, null, var7_12, null, 40, null), (Continuation)$continuation);
                if (v0 == var12_9) {
                    return var12_9;
                }
                ** GOTO lbl35
            }
            case 1: {
                sessionId = (String)$continuation.L$5;
                pipeline = (PipelineDTO)$continuation.L$4;
                dataSourceType = (String)$continuation.L$3;
                dataSourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceLifecycleService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl35:
                // 2 sources

                if (!(((Collection)pipeline.getDataDestinations()).isEmpty() == false)) break;
                var8_10 = pipeline.getId();
                var9_11 = pipeline.getType().toString();
                var7_12 = new FunnelEventPipelineData(var2_2, var3_3, null, null, var8_10, var9_11, null, null, 204, null);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.label = 2;
                v1 = this.telemetryLogger.logFunnelEvent(new FunnelEvent("pipeline_complete_setup", sessionId, var1_1, null, var7_12, null, 40, null), (Continuation)$continuation);
                if (v1 == var12_9) {
                    return var12_9;
                }
                ** GOTO lbl53
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl53:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$validateMetaPixelConfig(DataSourceLifecycleService $this, DataSourceType dataSourceTypeEnum, Continuation $completion) {
        return $this.validateMetaPixelConfig(dataSourceTypeEnum, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$getAndValidatePipelineDataSource(DataSourceLifecycleService $this, String tenantId, String pipelineId, String dataSourceType, Continuation $completion) {
        return $this.getAndValidatePipelineDataSource(tenantId, pipelineId, dataSourceType, (Continuation<? super PipelineDTO>)$completion);
    }

    public static final /* synthetic */ Object access$validateDataSourceIdUniqueness(DataSourceLifecycleService $this, String dataSourceID, Continuation $completion) {
        return $this.validateDataSourceIdUniqueness(dataSourceID, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$createDataSourceConfig(DataSourceLifecycleService $this, String tenantId, String dataSourceID, String dataSourceName, DataSourceType dataSourceTypeEnum, String pipelineId, Continuation $completion) {
        return $this.createDataSourceConfig(tenantId, dataSourceID, dataSourceName, dataSourceTypeEnum, pipelineId, (Continuation<? super DataSourceConfig>)$completion);
    }

    public static final /* synthetic */ Object access$logDataPipelineEvents(DataSourceLifecycleService $this, String tenantId, String dataSourceId, String dataSourceType, PipelineDTO pipeline, String sessionId, Continuation $completion) {
        return $this.logDataPipelineEvents(tenantId, dataSourceId, dataSourceType, pipeline, sessionId, (Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DataSourceType.values().length];
            try {
                nArray[DataSourceType.ADVERTISER_HOSTED_PIXEL.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DataSourceType.ADVERTISER_HOSTED_SDK.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DataSourceType.WHATSAPP_CLOUD_API.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DataSourceType.WEBHOOK.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DataSourceType.FILE_PLTV.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

