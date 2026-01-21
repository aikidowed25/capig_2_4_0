/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  com.google.gson.Gson
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.ahPixel;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelConfigDbManager;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelConfigSgwDbManager;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.SourceAndStorageConfig;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.plugins.AHPixelPluginName;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0000\u00a2\u0006\u0002\b\u000fJ&\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@\u00a2\u0006\u0002\u0010\u0016J&\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\fH\u0000\u00a2\u0006\u0002\b\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelConfigSgwDbManager;", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelConfigDbManager;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;", "(Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;)V", "fromStringify", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;", "configString", "", "fromStringify$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17", "loadSourceAndStorageConfig", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/SourceAndStorageConfig;", "tenantId", "dataSourceId", "loadForMigration", "", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "persistSourceAndStorageConfig", "", "source", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;", "config", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AHPixelStorageConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toStringify", "toStringify$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17", "Companion", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAhPixelConfigSgwDbManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AhPixelConfigSgwDbManager.kt\ncom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelConfigSgwDbManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,88:1\n1#2:89\n230#3,2:90\n*S KotlinDebug\n*F\n+ 1 AhPixelConfigSgwDbManager.kt\ncom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelConfigSgwDbManager\n*L\n56#1:90,2\n*E\n"})
public final class AhPixelConfigSgwDbManager
implements AhPixelConfigDbManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final DataSourceDbDao dataSourceDbDao;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final PipelineDbDao pipelineDbDao;
    @NotNull
    private final DataDestinationDbDao dataDestinationDbDao;
    @NotNull
    public static final String DEFAULT_CONFIG_KEY = "default";
    @NotNull
    private static ObjectMapper objectMapper = new ObjectMapper();

    @Inject
    public AhPixelConfigSgwDbManager(@NotNull DataSourceDbDao dataSourceDbDao, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull PipelineDbDao pipelineDbDao, @NotNull DataDestinationDbDao dataDestinationDbDao) {
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)dataDestinationDbDao, (String)"dataDestinationDbDao");
        this.dataSourceDbDao = dataSourceDbDao;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.pipelineDbDao = pipelineDbDao;
        this.dataDestinationDbDao = dataDestinationDbDao;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object loadSourceAndStorageConfig(@NotNull String var1_1, @NotNull String var2_2, boolean var3_3, @NotNull Continuation<? super SourceAndStorageConfig> $completion) {
        if (!($completion instanceof loadSourceAndStorageConfig.1)) ** GOTO lbl-1000
        var18_5 = $completion;
        if ((var18_5.label & -2147483648) != 0) {
            var18_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ AhPixelConfigSgwDbManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.loadSourceAndStorageConfig(null, null, false, (Continuation<? super SourceAndStorageConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var19_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceId;
                $continuation.Z$0 = loadForMigration;
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.getById(tenantId, dataSourceId, (Continuation)$continuation);
                if (v0 == var19_7) {
                    return var19_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                loadForMigration = $continuation.Z$0;
                dataSourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhPixelConfigSgwDbManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                if ((v1 = (dataSourceConfig = (DataSourceConfig)v0)) == null || (v1 = v1.getCustomConfigs()) == null) {
                    return new SourceAndStorageConfig(null, null);
                }
                sourceConfig = v1;
                v2 = (String)sourceConfig.get("default");
                if (v2 != null) {
                    it = v2;
                    $i$a$-let-AhPixelConfigSgwDbManager$loadSourceAndStorageConfig$pixelStorageConfig$1 = false;
                    v3 = this.fromStringify$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(it);
                } else {
                    v3 = pixelStorageConfig = null;
                }
                if (loadForMigration) ** GOTO lbl61
                v4 = pixelStorageConfig;
                if ((v4 != null ? v4.getMetaCAPIConfig() : null) != null || !Intrinsics.areEqual((Object)dataSourceConfig.getType(), (Object)DataSourceType.META_PIXEL.toString())) ** GOTO lbl121
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceId;
                $continuation.L$3 = dataSourceConfig;
                $continuation.L$4 = pixelStorageConfig;
                $continuation.label = 2;
                v5 = this.ahpConfigFeatures.isCapigDeprecated((Continuation)$continuation);
                if (v5 == var19_7) {
                    return var19_7;
                }
                ** GOTO lbl60
            }
            case 2: {
                pixelStorageConfig = (AHPixelStorageConfig)$continuation.L$4;
                dataSourceConfig = (DataSourceConfig)$continuation.L$3;
                dataSourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhPixelConfigSgwDbManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl60:
                // 2 sources

                if (!((Boolean)v5).booleanValue()) ** GOTO lbl121
lbl61:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceConfig;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 3;
                v6 = this.pipelineDbDao.getPipelineIdsForDataSource(tenantId, dataSourceId, (Continuation)$continuation);
                if (v6 == var19_7) {
                    return var19_7;
                }
                ** GOTO lbl77
            }
            case 3: {
                dataSourceConfig = (DataSourceConfig)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhPixelConfigSgwDbManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl77:
                // 2 sources

                pipelineId = (String)CollectionsKt.first((List)((List)v6));
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceConfig;
                $continuation.label = 4;
                v7 = this.pipelineDbDao.getById(tenantId, pipelineId, (Continuation)$continuation);
                if (v7 == var19_7) {
                    return var19_7;
                }
                ** GOTO lbl92
            }
            case 4: {
                dataSourceConfig = (DataSourceConfig)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (AhPixelConfigSgwDbManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl92:
                // 2 sources

                v8 = (pipelineConfig = (PipelineConfig)v7) != null ? pipelineConfig.getDestinationConfig() : null;
                Intrinsics.checkNotNull((Object)v8);
                $this$first$iv = v8;
                $i$f$first = false;
                for (T element$iv : $this$first$iv) {
                    it = (DestinationConfig)element$iv;
                    $i$a$-first-AhPixelConfigSgwDbManager$loadSourceAndStorageConfig$destinationId$1 = false;
                    if (!Intrinsics.areEqual((Object)it.getType(), (Object)DataDestinationType.META_CONVERSIONS_API.toString())) continue;
                    ** GOTO lbl102
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
lbl102:
                // 1 sources

                destinationId = ((DestinationConfig)element$iv).getId();
                $continuation.L$0 = dataSourceConfig;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 5;
                v9 = this.dataDestinationDbDao.getById(tenantId, destinationId, (Continuation)$continuation);
                if (v9 == var19_7) {
                    return var19_7;
                }
                ** GOTO lbl115
            }
            case 5: {
                dataSourceConfig = (DataSourceConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl115:
                // 2 sources

                Intrinsics.checkNotNull((Object)v9);
                destConfig = (DataDestinationConfig)v9;
                metaConfig = (MetaCAPIConfig)ConversionKt.readConfig((Map)destConfig.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                v10 = Instant.now().toString();
                Intrinsics.checkNotNullExpressionValue((Object)v10, (String)"toString(...)");
                pixelStorageConfig = new AHPixelStorageConfig(v10, null, CollectionsKt.listOf((Object)AHPixelPluginName.FIRST_PARTY_COOKIE.toString()), null, null, null, null, null, null, new Gson().toJson((Object)metaConfig), 506, null);
lbl121:
                // 3 sources

                return new SourceAndStorageConfig(dataSourceConfig, pixelStorageConfig);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object persistSourceAndStorageConfig(@NotNull String tenantId, @NotNull DataSourceConfig source, @NotNull AHPixelStorageConfig config, @NotNull Continuation<? super Unit> $completion) {
        String stringifySdkConfig = this.toStringify$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(config);
        source.getCustomConfigs().put(DEFAULT_CONFIG_KEY, stringifySdkConfig);
        Object object = this.dataSourceDbDao.insert(tenantId, source, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final String toStringify$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(@NotNull AHPixelStorageConfig config) {
        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
        String string = objectMapper.writeValueAsString((Object)config);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"writeValueAsString(...)");
        return string;
    }

    @NotNull
    public final AHPixelStorageConfig fromStringify$signals_cloudbridge_v2_pipeline_sources_pipeline_sources_common_jar_java17(@NotNull String configString) {
        Intrinsics.checkNotNullParameter((Object)configString, (String)"configString");
        Object object = objectMapper.readValue(configString, AHPixelStorageConfig.class);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"readValue(...)");
        return (AHPixelStorageConfig)object;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelConfigSgwDbManager$Companion;", "", "()V", "DEFAULT_CONFIG_KEY", "", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

