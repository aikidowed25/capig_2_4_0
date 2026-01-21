/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage
 *  com.facebook.business.cloudbridge.commons.healthcheck.HealthCheckTelemetryPayload
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.telemetry;

import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.rules.DataSourceBasedCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.telemetry.HealthCheckTelemetryService;
import com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage;
import com.facebook.business.cloudbridge.commons.healthcheck.HealthCheckTelemetryPayload;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dBB\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0011\u0010\b\u001a\r\u0012\t\u0012\u00070\n\u00a2\u0006\u0002\b\u000b0\t\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\tH\u0086@\u00a2\u0006\u0002\u0010\u0017J.\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\t0\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001cH\u0082@\u00a2\u0006\u0002\u0010\u0017R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\b\u001a\r\u0012\t\u0012\u00070\n\u00a2\u0006\u0002\b\u000b0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/telemetry/HealthCheckTelemetryService;", "", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDaoCacheWrapper;", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;", "dataSourceChecks", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/rules/DataSourceBasedCheck;", "Lkotlin/jvm/JvmSuppressWildcards;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;Ljava/util/List;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "SYSTEM_VERSION", "", "getMessage", "Lcom/facebook/business/cloudbridge/commons/activeTelemetry/TelemetryMessage;", "Lcom/facebook/business/cloudbridge/commons/healthcheck/HealthCheckTelemetryPayload;", "tenantIds", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantCapiConfigMapping", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;", "pixelIds", "", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nHealthCheckTelemetryService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthCheckTelemetryService.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/telemetry/HealthCheckTelemetryService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n1863#2,2:87\n1863#2:89\n295#2,2:90\n1864#2:92\n*S KotlinDebug\n*F\n+ 1 HealthCheckTelemetryService.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/telemetry/HealthCheckTelemetryService\n*L\n47#1:87,2\n66#1:89\n72#1:90,2\n66#1:92\n*E\n"})
public final class HealthCheckTelemetryService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final PipelineDbDaoCacheWrapper pipelineDbDao;
    @NotNull
    private final DataDestinationDbDaoCacheWrapper dataDestinationDbDao;
    @NotNull
    private final List<DataSourceBasedCheck> dataSourceChecks;
    @NotNull
    private final DataSourceDbDaoCacheWrapper dataSourceDbDao;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final String SYSTEM_VERSION;
    @NotNull
    public static final String SYSTEM = "HEALTH";
    @NotNull
    public static final String PAYLOAD_VERSION = "health-payload-v1";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public HealthCheckTelemetryService(@NotNull TenantDbDao tenantDbDao, @NotNull PipelineDbDaoCacheWrapper pipelineDbDao, @NotNull DataDestinationDbDaoCacheWrapper dataDestinationDbDao, @NotNull List<DataSourceBasedCheck> dataSourceChecks, @NotNull DataSourceDbDaoCacheWrapper dataSourceDbDao, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)dataDestinationDbDao, (String)"dataDestinationDbDao");
        Intrinsics.checkNotNullParameter(dataSourceChecks, (String)"dataSourceChecks");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.tenantDbDao = tenantDbDao;
        this.pipelineDbDao = pipelineDbDao;
        this.dataDestinationDbDao = dataDestinationDbDao;
        this.dataSourceChecks = dataSourceChecks;
        this.dataSourceDbDao = dataSourceDbDao;
        this.clusterMetadata = clusterMetadata;
        this.SYSTEM_VERSION = "health-" + this.clusterMetadata.getAppVersion();
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Object getMessage(@NotNull List<String> var1_1, @NotNull Continuation<? super TelemetryMessage<HealthCheckTelemetryPayload>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 10[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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
     * Could not resolve type clashes
     */
    private final Object getTenantCapiConfigMapping(List<String> var1_1, Continuation<? super Map<String, ? extends List<MetaCAPIConfig>>> $completion) {
        if (!($completion instanceof getTenantCapiConfigMapping.1)) ** GOTO lbl-1000
        var24_3 = $completion;
        if ((var24_3.label & -2147483648) != 0) {
            var24_3.label -= -2147483648;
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
                final /* synthetic */ HealthCheckTelemetryService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return HealthCheckTelemetryService.access$getTenantCapiConfigMapping(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var25_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                tenantMap = new LinkedHashMap<K, V>();
                $continuation.L$0 = this;
                $continuation.L$1 = pixelIds;
                $continuation.L$2 = tenantMap;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getAll((Continuation)$continuation);
                if (v0 == var25_5) {
                    return var25_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                tenantMap = (Map)$continuation.L$2;
                pixelIds = (List)$continuation.L$1;
                this = (HealthCheckTelemetryService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                tenants = (List)v0;
                $this$forEach$iv = tenants;
                $i$f$forEach = false;
                var7_10 = $this$forEach$iv.iterator();
lbl31:
                // 2 sources

                while (var7_10.hasNext()) {
                    element$iv = var7_10.next();
                    tenant = (Tenant)element$iv;
                    $i$a$-forEach-HealthCheckTelemetryService$getTenantCapiConfigMapping$2 = false;
                    v1 = tenant.getId();
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getId(...)");
                    $continuation.L$0 = this;
                    $continuation.L$1 = pixelIds;
                    $continuation.L$2 = tenantMap;
                    $continuation.L$3 = var7_10;
                    $continuation.L$4 = tenant;
                    $continuation.L$5 = null;
                    $continuation.label = 2;
                    v2 = this.pipelineDbDao.getAllForTenant(v1, (Continuation)$continuation);
                    if (v2 == var25_5) {
                        return var25_5;
                    }
                    ** GOTO lbl59
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-HealthCheckTelemetryService$getTenantCapiConfigMapping$2 = false;
                tenant = (Tenant)$continuation.L$4;
                var7_10 = (Iterator<T>)$continuation.L$3;
                tenantMap = (Map)$continuation.L$2;
                pixelIds = (List)$continuation.L$1;
                this = (HealthCheckTelemetryService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl59:
                // 2 sources

                pipelines = (List)v2;
                v3 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"getId(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = pixelIds;
                $continuation.L$2 = tenantMap;
                $continuation.L$3 = var7_10;
                $continuation.L$4 = tenant;
                $continuation.L$5 = pipelines;
                $continuation.label = 3;
                v4 = this.dataDestinationDbDao.getAllForTenant(v3, (Continuation)$continuation);
                if (v4 == var25_5) {
                    return var25_5;
                }
                ** GOTO lbl84
            }
            case 3: {
                $i$f$forEach = false;
                $i$a$-forEach-HealthCheckTelemetryService$getTenantCapiConfigMapping$2 = false;
                pipelines = (List)$continuation.L$5;
                tenant = (Tenant)$continuation.L$4;
                var7_10 = (Iterator)$continuation.L$3;
                tenantMap = (Map)$continuation.L$2;
                pixelIds = (List)$continuation.L$1;
                this = (HealthCheckTelemetryService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl84:
                // 2 sources

                dests = (List)v4;
                configs = new ArrayList<E>();
                for (PipelineConfig pipeline : pipelines) {
                    if (!(((Collection)pipeline.getDestinationConfig()).isEmpty() == false)) continue;
                    $this$firstOrNull$iv = dests;
                    $i$f$firstOrNull = false;
                    for (T element$iv : $this$firstOrNull$iv) {
                        it = (DataDestinationConfig)element$iv;
                        $i$a$-firstOrNull-HealthCheckTelemetryService$getTenantCapiConfigMapping$2$dest$1 = false;
                        if (!Intrinsics.areEqual((Object)it.getId(), (Object)((DestinationConfig)CollectionsKt.first((List)pipeline.getDestinationConfig())).getId())) continue;
                        v5 = element$iv;
                        ** GOTO lbl97
                    }
                    v5 = null;
lbl97:
                    // 2 sources

                    if ((capiConfig = (v6 /* !! */  = (dest = (DataDestinationConfig)v5)) != null && (v6 /* !! */  = v6 /* !! */ .getCustomConfigs()) != null ? (MetaCAPIConfig)ConversionKt.readConfig((Map)v6 /* !! */ , (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class)) : null) == null) continue;
                    configs.add(capiConfig);
                    v7 = capiConfig.getDestinationId();
                    if (v7 == null) {
                        v7 = "";
                    }
                    pixelIds.add(v7);
                }
                var14_17 = tenantMap;
                v8 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v8, (String)"getId(...)");
                var14_17.put(v8, configs);
                ** GOTO lbl31
            }
        }
        return tenantMap;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getTenantCapiConfigMapping(HealthCheckTelemetryService $this, List pixelIds, Continuation $completion) {
        return $this.getTenantCapiConfigMapping(pixelIds, (Continuation<? super Map<String, ? extends List<MetaCAPIConfig>>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/telemetry/HealthCheckTelemetryService$Companion;", "", "()V", "PAYLOAD_VERSION", "", "SYSTEM", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

