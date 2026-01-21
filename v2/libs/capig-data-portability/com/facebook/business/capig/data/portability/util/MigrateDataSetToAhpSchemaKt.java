/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.datamodels.dataset.DataSet
 *  com.facebook.business.cloudbridge.datamodels.dataset.DataSetType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CAPIConfigPerPixel
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfigPerPixel
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventFilterProcessorConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ProcessorConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig
 *  com.facebook.business.cloudbridge.telemetry.InfraEvent
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.reflect.KClass
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.capig.data.portability.util;

import com.facebook.business.capig.data.portability.util.MigrateDataSetToAhpSchemaKt;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.datamodels.dataset.DataSet;
import com.facebook.business.cloudbridge.datamodels.dataset.DataSetType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CAPIConfigPerPixel;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfigPerPixel;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventFilterProcessorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ProcessorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig;
import com.facebook.business.cloudbridge.telemetry.InfraEvent;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0088\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0002\u001a:\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0002\u001a2\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00072\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017H\u0002\u001a\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00072\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H\u0002\u001a\u008c\u0001\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00032\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020(0'2\u0006\u0010)\u001a\u00020*2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010+\u001a\u00020,2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0'2\u0006\u0010.\u001a\u00020/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0017H\u0086@\u00a2\u0006\u0002\u00101\u001aj\u00102\u001a\u0004\u0018\u00010\u000b2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0'2\u0006\u0010 \u001a\u00020!2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010.\u001a\u00020/2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020#2\u0006\u00103\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00032\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0017H\u0082@\u00a2\u0006\u0002\u00104\u001aT\u00105\u001a\u0004\u0018\u0001062\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u00032\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020(0'2\u0006\u0010\"\u001a\u00020#2\u0006\u0010)\u001a\u00020*2\u0006\u00103\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u0003H\u0082@\u00a2\u0006\u0002\u00107\u001aV\u00108\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\r2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020(0'2\u0006\u0010 \u001a\u00020!2\b\u00109\u001a\u0004\u0018\u0001062\u0006\u0010+\u001a\u00020,2\u0006\u0010\u001f\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bH\u0082@\u00a2\u0006\u0002\u0010:\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006;"}, d2={"logger", "Lmu/KLogger;", "convertDataSetTypeToDataSourceType", "", "dataSetType", "Lcom/facebook/business/cloudbridge/datamodels/dataset/DataSetType;", "getCAPIDestinationConfig", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DestinationConfig;", "destinationId", "getDataDestinationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;", "idGenerator", "Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;", "apiConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CAPIConfigPerPixel;", "dataSetId", "name", "businessId", "dataDestination", "getProcessorConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ProcessorConfig;", "blockedEventTypes", "", "blockedDomains", "getSourceConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/SourceConfig;", "dataSourceId", "dataSourceType", "migrateDataSetToAhpSchema", "", "tenantId", "dataSet", "Lcom/facebook/business/cloudbridge/datamodels/dataset/DataSet;", "telemetryLogger", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "infraEventSource", "sessionId", "eventBridgePixels", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventBridgeConfigPerPixel;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "configConfigPixels", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;", "existingDestinations", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/datamodels/dataset/DataSet;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;Ljava/util/Map;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "migrateToDataDestination", "infraEventName", "(Ljava/util/Map;Lcom/facebook/business/cloudbridge/datamodels/dataset/DataSet;Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;Ljava/lang/String;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "migrateToDataSource", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;", "(Lcom/facebook/business/cloudbridge/datamodels/dataset/DataSet;Ljava/lang/String;Ljava/util/Map;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "migrateToPipeline", "dataSource", "(Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;Ljava/util/Map;Lcom/facebook/business/cloudbridge/datamodels/dataset/DataSet;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.capig-data-portability.jar-java17"})
public final class MigrateDataSetToAhpSchemaKt {
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final Object migrateDataSetToAhpSchema(@NotNull String var0, @NotNull DataSet var1_1, @NotNull InfraTelemetryPublisher var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull Map<String, EventBridgeConfigPerPixel> var5_5, @NotNull DataSourceDbDao var6_6, @NotNull PipelineServiceIdGenerator var7_7, @NotNull PipelineDbDao var8_8, @NotNull Map<String, CAPIConfigPerPixel> var9_9, @NotNull DataDestinationDbDao var10_10, @NotNull List<DataDestinationConfig> var11_11, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof migrateDataSetToAhpSchema.1)) ** GOTO lbl-1000
        var17_13 = $completion;
        if ((var17_13.label & -2147483648) != 0) {
            var17_13.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($completion){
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
                Object L$10;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return MigrateDataSetToAhpSchemaKt.migrateDataSetToAhpSchema(null, null, null, null, null, null, null, null, null, null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var18_15 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                MigrateDataSetToAhpSchemaKt.logger.info((Function0)new Function0<Object>(tenantId, dataSet){
                    final /* synthetic */ String $tenantId;
                    final /* synthetic */ DataSet $dataSet;
                    {
                        this.$tenantId = $tenantId;
                        this.$dataSet = $dataSet;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Dataset migration started for tenant: " + this.$tenantId + " and dataSet: " + this.$dataSet.getId();
                    }
                });
                infraEventName = (String)infraEventSource + "-dataSetMigrateToAhpSchema";
                $continuation.L$0 = tenantId;
                $continuation.L$1 = dataSet;
                $continuation.L$2 = telemetryLogger;
                $continuation.L$3 = sessionId;
                $continuation.L$4 = eventBridgePixels;
                $continuation.L$5 = idGenerator;
                $continuation.L$6 = pipelineDbDao;
                $continuation.L$7 = configConfigPixels;
                $continuation.L$8 = dataDestinationDbDao;
                $continuation.L$9 = existingDestinations;
                $continuation.L$10 = infraEventName;
                $continuation.label = 1;
                v0 = MigrateDataSetToAhpSchemaKt.migrateToDataSource(dataSet, tenantId, eventBridgePixels, telemetryLogger, (DataSourceDbDao)dataSourceDbDao, (String)infraEventName, sessionId, (Continuation<? super DataSourceConfig>)$continuation);
                if (v0 == var18_15) {
                    return var18_15;
                }
                ** GOTO lbl44
            }
            case 1: {
                infraEventName = (String)$continuation.L$10;
                existingDestinations = (List)$continuation.L$9;
                dataDestinationDbDao = (DataDestinationDbDao)$continuation.L$8;
                configConfigPixels = (Map)$continuation.L$7;
                pipelineDbDao = (PipelineDbDao)$continuation.L$6;
                idGenerator = (PipelineServiceIdGenerator)$continuation.L$5;
                eventBridgePixels = (Map)$continuation.L$4;
                sessionId = (String)$continuation.L$3;
                telemetryLogger = (InfraTelemetryPublisher)$continuation.L$2;
                dataSet = (DataSet)$continuation.L$1;
                tenantId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl44:
                // 2 sources

                dataSource = (DataSourceConfig)v0;
                $continuation.L$0 = tenantId;
                $continuation.L$1 = dataSet;
                $continuation.L$2 = eventBridgePixels;
                $continuation.L$3 = idGenerator;
                $continuation.L$4 = pipelineDbDao;
                $continuation.L$5 = dataSource;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.L$9 = null;
                $continuation.L$10 = null;
                $continuation.label = 2;
                v1 = MigrateDataSetToAhpSchemaKt.migrateToDataDestination(configConfigPixels, dataSet, idGenerator, dataDestinationDbDao, tenantId, var2_2, (String)infraEventName, sessionId, existingDestinations, (Continuation<? super DataDestinationConfig>)$continuation);
                if (v1 == var18_15) {
                    return var18_15;
                }
                ** GOTO lbl70
            }
            case 2: {
                dataSource = (DataSourceConfig)$continuation.L$5;
                pipelineDbDao = (PipelineDbDao)$continuation.L$4;
                idGenerator = (PipelineServiceIdGenerator)$continuation.L$3;
                eventBridgePixels = (Map)$continuation.L$2;
                dataSet = (DataSet)$continuation.L$1;
                tenantId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl70:
                // 2 sources

                dataDestination = (DataDestinationConfig)v1;
                $continuation.L$0 = tenantId;
                $continuation.L$1 = dataSet;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.label = 3;
                v2 = MigrateDataSetToAhpSchemaKt.migrateToPipeline(idGenerator, eventBridgePixels, dataSet, dataSource, pipelineDbDao, tenantId, dataDestination, (Continuation<? super Unit>)$continuation);
                if (v2 == var18_15) {
                    return var18_15;
                }
                ** GOTO lbl87
            }
            case 3: {
                dataSet = (DataSet)$continuation.L$1;
                tenantId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl87:
                // 2 sources

                MigrateDataSetToAhpSchemaKt.logger.info((Function0)new Function0<Object>(tenantId, dataSet){
                    final /* synthetic */ String $tenantId;
                    final /* synthetic */ DataSet $dataSet;
                    {
                        this.$tenantId = $tenantId;
                        this.$dataSet = $dataSet;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Dataset migration completed for tenant: " + this.$tenantId + " and dataSet: " + this.$dataSet.getId();
                    }
                });
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static final Object migrateToPipeline(PipelineServiceIdGenerator var0, Map<String, EventBridgeConfigPerPixel> var1_1, DataSet var2_2, DataSourceConfig var3_3, PipelineDbDao var4_4, String var5_5, DataDestinationConfig var6_6, Continuation<? super Unit> $completion) {
        if (!($completion instanceof migrateToPipeline.1)) ** GOTO lbl-1000
        var14_8 = $completion;
        if ((var14_8.label & -2147483648) != 0) {
            var14_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return MigrateDataSetToAhpSchemaKt.access$migrateToPipeline(null, null, null, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var15_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                pipelineId = "";
                if (dataSource == null) ** GOTO lbl39
                $continuation.L$0 = idGenerator;
                $continuation.L$1 = eventBridgePixels;
                $continuation.L$2 = dataSet;
                $continuation.L$3 = dataSource;
                $continuation.L$4 = pipelineDbDao;
                $continuation.L$5 = tenantId;
                $continuation.L$6 = dataDestination;
                $continuation.label = 1;
                v0 = pipelineDbDao.getPipelineIdsForDataSource(tenantId, dataSource.getId(), (Continuation)$continuation);
                if (v0 == var15_10) {
                    return var15_10;
                }
                ** GOTO lbl36
            }
            case 1: {
                dataDestination = (DataDestinationConfig)$continuation.L$6;
                tenantId = (String)$continuation.L$5;
                pipelineDbDao = (PipelineDbDao)$continuation.L$4;
                dataSource = (DataSourceConfig)$continuation.L$3;
                dataSet = (DataSet)$continuation.L$2;
                eventBridgePixels = (Map)$continuation.L$1;
                idGenerator = (PipelineServiceIdGenerator)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl36:
                // 2 sources

                if ((v1 = (existingPipeline = (String)CollectionsKt.firstOrNull((List)((List)v0)))) == null) {
                    v1 = "";
                }
                pipelineId = v1;
lbl39:
                // 2 sources

                pipelineName = DataSetType.getDataSetType((String)dataSet.getType()) == DataSetType.PIXEL ? "Meta Pixel to Conversions API(" + dataSet.getId() + ")" : dataSet.getName();
                if (((CharSequence)pipelineId).length() == 0) {
                    pipelineId = idGenerator.generateIdForPipeline();
                }
                pipelineConfig = new PipelineConfig(pipelineId, null, (String)pipelineName, PipelineType.META_CAPI_PIPELINE.toString(), null, null, null, null, null, 498, null);
                v2 /* !! */  = (EventBridgeConfigPerPixel)eventBridgePixels.get(dataSet.getId());
                if (v2 /* !! */  == null || (v2 /* !! */  = v2 /* !! */ .getBlockedEventTypes()) == null) {
                    v2 /* !! */  = blockedEventTypes /* !! */  = CollectionsKt.emptyList();
                }
                if ((v3 /* !! */  = (EventBridgeConfigPerPixel)eventBridgePixels.get(dataSet.getId())) == null || (v3 /* !! */  = v3 /* !! */ .getBlockedDomains()) == null) {
                    v3 /* !! */  = CollectionsKt.emptyList();
                }
                blockedDomains /* !! */  = v3 /* !! */ ;
                pipelineConfig.setProcessorConfig(MigrateDataSetToAhpSchemaKt.getProcessorConfig(idGenerator, (List<String>)blockedEventTypes /* !! */ , (List<String>)blockedDomains /* !! */ ));
                if (dataSource != null) {
                    v4 = dataSet.getId();
                    Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"getId(...)");
                    pipelineConfig.setSourceConfig(MigrateDataSetToAhpSchemaKt.getSourceConfig(v4, dataSource.getType()));
                    v5 = dataSet.getId();
                    Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"getId(...)");
                    $continuation.L$0 = dataSet;
                    $continuation.L$1 = pipelineDbDao;
                    $continuation.L$2 = tenantId;
                    $continuation.L$3 = dataDestination;
                    $continuation.L$4 = pipelineId;
                    $continuation.L$5 = pipelineConfig;
                    $continuation.L$6 = null;
                    $continuation.label = 2;
                    v6 = pipelineDbDao.createPipelineDataSourceEdge(tenantId, pipelineId, v5, (Continuation)$continuation);
                    if (v6 == var15_10) {
                        return var15_10;
                    }
                }
                ** GOTO lbl77
            }
            case 2: {
                pipelineConfig = (PipelineConfig)$continuation.L$5;
                pipelineId = (String)$continuation.L$4;
                dataDestination = (DataDestinationConfig)$continuation.L$3;
                tenantId = (String)$continuation.L$2;
                pipelineDbDao = (PipelineDbDao)$continuation.L$1;
                dataSet = (DataSet)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl77:
                // 2 sources

                if (dataDestination != null) {
                    pipelineConfig.setDestinationConfig(MigrateDataSetToAhpSchemaKt.getCAPIDestinationConfig(dataDestination.getId()));
                    $continuation.L$0 = dataSet;
                    $continuation.L$1 = pipelineDbDao;
                    $continuation.L$2 = tenantId;
                    $continuation.L$3 = pipelineConfig;
                    $continuation.L$4 = null;
                    $continuation.L$5 = null;
                    $continuation.L$6 = null;
                    $continuation.label = 3;
                    v7 = pipelineDbDao.createPipelineDataDestinationEdge(tenantId, pipelineId, dataDestination.getId(), (Continuation)$continuation);
                    if (v7 == var15_10) {
                        return var15_10;
                    }
                }
                ** GOTO lbl98
            }
            case 3: {
                pipelineConfig = (PipelineConfig)$continuation.L$3;
                tenantId = (String)$continuation.L$2;
                pipelineDbDao = (PipelineDbDao)$continuation.L$1;
                dataSet = (DataSet)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl98:
                // 2 sources

                $continuation.L$0 = dataSet;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.label = 4;
                v8 = pipelineDbDao.insert(tenantId, pipelineConfig, (Continuation)$continuation);
                if (v8 == var15_10) {
                    return var15_10;
                }
                ** GOTO lbl115
            }
            case 4: {
                tenantId = (String)$continuation.L$1;
                dataSet = (DataSet)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl115:
                // 2 sources

                MigrateDataSetToAhpSchemaKt.logger.info((Function0)new Function0<Object>(tenantId, dataSet){
                    final /* synthetic */ String $tenantId;
                    final /* synthetic */ DataSet $dataSet;
                    {
                        this.$tenantId = $tenantId;
                        this.$dataSet = $dataSet;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Created pipeline for tenant: " + this.$tenantId + " and dataSet: " + this.$dataSet.getId();
                    }
                });
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static final Object migrateToDataDestination(Map<String, CAPIConfigPerPixel> var0, DataSet var1_1, PipelineServiceIdGenerator var2_2, DataDestinationDbDao var3_3, String var4_4, InfraTelemetryPublisher var5_5, String var6_6, String var7_7, List<DataDestinationConfig> var8_8, Continuation<? super DataDestinationConfig> $completion) {
        if (!($completion instanceof migrateToDataDestination.1)) ** GOTO lbl-1000
        var19_10 = $completion;
        if ((var19_10.label & -2147483648) != 0) {
            var19_10.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($completion){
                Object L$0;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return MigrateDataSetToAhpSchemaKt.access$migrateToDataDestination(null, null, null, null, null, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var20_12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var12_13 = (Iterable)existingDestinations;
                for (T var14_15 : var12_13) {
                    it = (DataDestinationConfig)var14_15 /* !! */ ;
                    $i$a$-find-MigrateDataSetToAhpSchemaKt$migrateToDataDestination$existingDestination$1 = false;
                    var17_18 = (MetaCAPIConfig)ConversionKt.readConfig((Map)it.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                    v0 = var17_18 != null ? var17_18.getDestinationId() : null;
                    if (!Intrinsics.areEqual((Object)v0, (Object)dataSet.getId())) continue;
                    v1 = var14_15 /* !! */ ;
                    ** GOTO lbl22
                }
                v1 = null;
lbl22:
                // 2 sources

                existingDestination = v1;
                apiConfig = configConfigPixels.get(dataSet.getId());
                if (apiConfig == null) break;
                v2 = apiConfig.getTargetId();
                if (v2 == null) {
                    v2 = dataSet.getId();
                }
                destinationId = v2;
                Intrinsics.checkNotNull((Object)destinationId);
                v3 = "Meta Dataset (" + destinationId + ")";
                var14_15 /* !! */  = dataSet.getBusinessId();
                Intrinsics.checkNotNullExpressionValue(var14_15 /* !! */ , (String)"getBusinessId(...)");
                dataDestinationConfig = MigrateDataSetToAhpSchemaKt.getDataDestinationConfig(var2_2, apiConfig, destinationId, v3, var14_15 /* !! */ , existingDestination);
                $continuation.L$0 = dataDestinationConfig;
                $continuation.label = 1;
                v4 = dataDestinationDbDao.insert((String)tenantId, dataDestinationConfig, (Continuation)$continuation);
                if (v4 == var20_12) {
                    return var20_12;
                }
                ** GOTO lbl44
            }
            case 1: {
                dataDestinationConfig = (DataDestinationConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl44:
                // 2 sources

                return dataDestinationConfig;
            }
        }
        noApiConfigMsg = "No api config available";
        MigrateDataSetToAhpSchemaKt.logger.info((Function0)new Function0<Object>(noApiConfigMsg){
            final /* synthetic */ String $noApiConfigMsg;
            {
                this.$noApiConfigMsg = $noApiConfigMsg;
                super(0);
            }

            public final Object invoke() {
                return this.$noApiConfigMsg;
            }
        });
        $continuation.label = 2;
        v5 = telemetryLogger.log(new InfraEvent((String)sessionId, (String)infraEventName, "IN_PROGRESS", noApiConfigMsg), (Continuation)$continuation);
        if (v5 == var20_12) {
            return var20_12;
        }
        ** GOTO lbl55
        {
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl55:
                // 2 sources

                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private static final Object migrateToDataSource(DataSet var0, String var1_1, Map<String, EventBridgeConfigPerPixel> var2_2, InfraTelemetryPublisher var3_3, DataSourceDbDao var4_4, String var5_5, String var6_6, Continuation<? super DataSourceConfig> $completion) {
        if (!($completion instanceof migrateToDataSource.1)) ** GOTO lbl-1000
        var15_8 = $completion;
        if ((var15_8.label & -2147483648) != 0) {
            var15_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return MigrateDataSetToAhpSchemaKt.access$migrateToDataSource(null, null, null, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                dataSourceName = dataSet.getName();
                customConfig = new LinkedHashMap<K, V>();
                v0 = DataSetType.getDataSetType((String)dataSet.getType());
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getDataSetType(...)");
                var11_14 = dataSourceType = MigrateDataSetToAhpSchemaKt.convertDataSetTypeToDataSourceType(v0);
                if (!Intrinsics.areEqual((Object)var11_14, (Object)DataSourceType.UNKNOWN.toString())) break;
                MigrateDataSetToAhpSchemaKt.logger.info((Function0)new Function0<Object>(tenantId, dataSet){
                    final /* synthetic */ String $tenantId;
                    final /* synthetic */ DataSet $dataSet;
                    {
                        this.$tenantId = $tenantId;
                        this.$dataSet = $dataSet;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Data source type: " + DataSourceType.UNKNOWN + ", Skipped data source for tenant: " + this.$tenantId + " and dataSet: " + this.$dataSet.getId();
                    }
                });
                $continuation.label = 1;
                v1 = var3_3.log(new InfraEvent((String)sessionId, (String)infraEventName, "SKIPPED", "Data source type: " + DataSourceType.UNKNOWN + ", Skipped data source for tenant: " + tenantId + " and dataSet: " + dataSet.getId()), (Continuation)$continuation);
                if (v1 == var16_10) {
                    return var16_10;
                }
                ** GOTO lbl27
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl27:
                // 2 sources

                return null;
            }
        }
        if (Intrinsics.areEqual((Object)var11_14, (Object)DataSourceType.META_PIXEL.toString())) {
            dataSourceName = "Meta Pixel (" + dataSet.getId() + ")";
        }
        v2 = dataSet.getId();
        Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"getId(...)");
        $continuation.L$0 = dataSet;
        $continuation.L$1 = tenantId;
        $continuation.L$2 = eventBridgePixels;
        $continuation.L$3 = dataSourceDbDao;
        $continuation.L$4 = dataSourceName;
        $continuation.L$5 = customConfig;
        $continuation.L$6 = dataSourceType;
        $continuation.label = 2;
        v3 = dataSourceDbDao.getById(tenantId, v2, (Continuation)$continuation);
        if (v3 == var16_10) {
            return var16_10;
        }
        ** GOTO lbl54
        {
            case 2: {
                dataSourceType = (String)$continuation.L$6;
                customConfig = (Map)$continuation.L$5;
                dataSourceName = (String)$continuation.L$4;
                dataSourceDbDao = (DataSourceDbDao)$continuation.L$3;
                eventBridgePixels = (Map)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                dataSet = (DataSet)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl54:
                // 2 sources

                existingDataSource = (DataSourceConfig)v3;
                v4 = dataSet.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"getId(...)");
                var13_15 = dataSourceName;
                Intrinsics.checkNotNull((Object)var13_15);
                v5 = (EventBridgeConfigPerPixel)eventBridgePixels.get(dataSet.getId());
                dataSource = new DataSourceConfig(v4, (String)var13_15, dataSourceType, v5 != null ? v5.getEnabled() : false, customConfig);
                if (existingDataSource != null) break;
                $continuation.L$0 = dataSet;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSource;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.label = 3;
                v6 = dataSourceDbDao.insert(tenantId, dataSource, (Continuation)$continuation);
                if (v6 == var16_10) {
                    return var16_10;
                }
                ** GOTO lbl99
            }
            case 3: {
                dataSource = (DataSourceConfig)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                dataSet = (DataSet)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
                ** GOTO lbl99
            }
        }
        $continuation.L$0 = dataSet;
        $continuation.L$1 = tenantId;
        $continuation.L$2 = dataSource;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.L$6 = null;
        $continuation.label = 4;
        v7 = dataSourceDbDao.update(tenantId, dataSource, (Continuation)$continuation);
        if (v7 == var16_10) {
            return var16_10;
        }
        ** GOTO lbl99
        {
            case 4: {
                dataSource = (DataSourceConfig)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                dataSet = (DataSet)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl99:
                // 4 sources

                MigrateDataSetToAhpSchemaKt.logger.info((Function0)new Function0<Object>(tenantId, dataSet){
                    final /* synthetic */ String $tenantId;
                    final /* synthetic */ DataSet $dataSet;
                    {
                        this.$tenantId = $tenantId;
                        this.$dataSet = $dataSet;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Created data source for tenant: " + this.$tenantId + ", dataSet: " + this.$dataSet.getId() + " and type: " + this.$dataSet.getType();
                    }
                });
                return dataSource;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static final List<SourceConfig> getSourceConfig(String dataSourceId, String dataSourceType) {
        List newSources = new ArrayList();
        newSources.add(new SourceConfig(dataSourceId, dataSourceType));
        return newSources;
    }

    private static final List<DestinationConfig> getCAPIDestinationConfig(String destinationId) {
        List newDestinations = new ArrayList();
        newDestinations.add(new DestinationConfig(destinationId, "META_CONVERSIONS_API", null, 4, null));
        return newDestinations;
    }

    private static final List<ProcessorConfig> getProcessorConfig(PipelineServiceIdGenerator idGenerator, List<String> blockedEventTypes, List<String> blockedDomains) {
        EventFilterProcessorConfig newBlockedEventTypesConfig = new EventFilterProcessorConfig(blockedEventTypes, blockedDomains);
        String processorConfigId = idGenerator.generateIdForProcessorConfig();
        ProcessorConfig newEventFilterProcessorConfig = new ProcessorConfig(processorConfigId, "P-PipelineServiceEventFilterProcessor", null, 4, null);
        ConversionKt.writeConfig((Map)newEventFilterProcessorConfig.getCustomConfigs(), (String)EventFilterProcessorConfig.Companion.getKey(), (Object)newBlockedEventTypesConfig);
        List newProcessorConfigs = new ArrayList();
        newProcessorConfigs.add(newEventFilterProcessorConfig);
        return newProcessorConfigs;
    }

    private static final DataDestinationConfig getDataDestinationConfig(PipelineServiceIdGenerator idGenerator, CAPIConfigPerPixel apiConfig, String dataSetId, String name, String businessId, DataDestinationConfig dataDestination) {
        Map map;
        String string = apiConfig.getTargetId();
        if (string == null) {
            string = dataSetId;
        }
        String id = string;
        Map it = map = (Map)new LinkedHashMap();
        boolean bl = false;
        ConversionKt.writeConfig((Map)it, (String)MetaCAPIConfig.Companion.getKey(), (Object)new MetaCAPIConfig(apiConfig.getAccessToken(), id, apiConfig.getApiVersion(), businessId, null, 16, null));
        Map capiCustomConfig = map;
        Object object = dataDestination;
        if (object == null || (object = object.getId()) == null) {
            object = idGenerator.generateIdForDataDestination();
        }
        return new DataDestinationConfig((String)object, name, "META_CONVERSIONS_API", apiConfig.getPublishToAPI(), capiCustomConfig);
    }

    private static final String convertDataSetTypeToDataSourceType(DataSetType dataSetType) {
        if (dataSetType == DataSetType.PIXEL) {
            return DataSourceType.META_PIXEL.toString();
        }
        if (dataSetType == DataSetType.INDEPENDENT_PIXEL) {
            return DataSourceType.ADVERTISER_HOSTED_PIXEL.toString();
        }
        if (dataSetType == DataSetType.ADVERTISER_HOSTED_SDK) {
            return DataSourceType.ADVERTISER_HOSTED_SDK.toString();
        }
        return DataSourceType.UNKNOWN.toString();
    }

    public static final /* synthetic */ Object access$migrateToPipeline(PipelineServiceIdGenerator idGenerator, Map eventBridgePixels, DataSet dataSet, DataSourceConfig dataSource, PipelineDbDao pipelineDbDao, String tenantId, DataDestinationConfig dataDestination, Continuation $completion) {
        return MigrateDataSetToAhpSchemaKt.migrateToPipeline(idGenerator, eventBridgePixels, dataSet, dataSource, pipelineDbDao, tenantId, dataDestination, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$migrateToDataDestination(Map configConfigPixels, DataSet dataSet, PipelineServiceIdGenerator idGenerator, DataDestinationDbDao dataDestinationDbDao, String tenantId, InfraTelemetryPublisher telemetryLogger, String infraEventName, String sessionId, List existingDestinations, Continuation $completion) {
        return MigrateDataSetToAhpSchemaKt.migrateToDataDestination(configConfigPixels, dataSet, idGenerator, dataDestinationDbDao, tenantId, telemetryLogger, infraEventName, sessionId, existingDestinations, (Continuation<? super DataDestinationConfig>)$completion);
    }

    public static final /* synthetic */ Object access$migrateToDataSource(DataSet dataSet, String tenantId, Map eventBridgePixels, InfraTelemetryPublisher telemetryLogger, DataSourceDbDao dataSourceDbDao, String infraEventName, String sessionId, Continuation $completion) {
        return MigrateDataSetToAhpSchemaKt.migrateToDataSource(dataSet, tenantId, eventBridgePixels, telemetryLogger, dataSourceDbDao, infraEventName, sessionId, (Continuation<? super DataSourceConfig>)$completion);
    }
}

