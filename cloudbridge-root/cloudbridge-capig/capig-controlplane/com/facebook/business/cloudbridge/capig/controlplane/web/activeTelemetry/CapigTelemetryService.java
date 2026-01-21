/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.InlineMetricsProvider
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList
 *  com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EndpointMetricsSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.facebook.business.cloudbridge.telemetry.util.web.GetPixelsForAllTenantsKt
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.reflect.KClass
 *  kotlinx.coroutines.AwaitKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.activeTelemetry;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.utils.PipelineFilterUtilKt;
import com.facebook.business.cloudbridge.capig.controlplane.web.activeTelemetry.CapigTelemetryService;
import com.facebook.business.cloudbridge.capig.controlplane.web.activeTelemetry.SystemIdentifierType;
import com.facebook.business.cloudbridge.cb.telemetry.InlineMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList;
import com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.EndpointMetricsSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.facebook.business.cloudbridge.telemetry.util.web.GetPixelsForAllTenantsKt;
import io.vertx.core.json.JsonObject;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 %2\u00020\u0001:\u0001%BY\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\u0002\u0010\u0016J2\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00182\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@\u00a2\u0006\u0002\u0010\u001eJ\"\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0018H\u0086@\u00a2\u0006\u0002\u0010\"J\u000e\u0010#\u001a\u00020\u001bH\u0082@\u00a2\u0006\u0002\u0010$R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/activeTelemetry/CapigTelemetryService;", "", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "tenantAwareConfigAccessor", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigAccessor;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "builtinSolutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "metricProviderList", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProviderList;", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDaoCacheWrapper;", "(Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigAccessor;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProviderList;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDaoCacheWrapper;)V", "getInlineMetricsProviders", "", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "tenantIds", "", "signalsGatewayTermsAccepted", "", "(Ljava/util/List;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMessage", "Lcom/facebook/business/cloudbridge/commons/activeTelemetry/TelemetryMessage;", "Lio/vertx/core/json/JsonObject;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVersion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class CapigTelemetryService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final TenantAwareConfigAccessor tenantAwareConfigAccessor;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final BuiltinSolutionsManager builtinSolutionsManager;
    @NotNull
    private final PipelineManager pipelineManager;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final MetricsProviderList metricProviderList;
    @NotNull
    private final DataDestinationDbDaoCacheWrapper dataDestinationDbDao;
    @NotNull
    private final DataSourceDbDaoCacheWrapper dataSourceDbDao;
    @NotNull
    private final PipelineDbDaoCacheWrapper pipelineDbDao;
    @NotNull
    public static final String SYSTEM = "CAPIG";
    @NotNull
    public static final String PAYLOAD_VERSION = "capig-payload-v1";
    public static final int FETCH_LAST_MINS = 15;
    @NotNull
    public static final String DEBUG_LEVEL = "debug";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CapigTelemetryService(@NotNull MetricsAggregator metricsAggregator, @NotNull TenantAwareConfigAccessor tenantAwareConfigAccessor, @NotNull ClusterMetadata clusterMetadata, @NotNull BuiltinSolutionsManager builtinSolutionsManager, @NotNull PipelineManager pipelineManager, @NotNull CloudbridgeFlags flags, @Named(value="capig telemetry metrics provider list") @NotNull MetricsProviderList metricProviderList, @NotNull DataDestinationDbDaoCacheWrapper dataDestinationDbDao, @NotNull DataSourceDbDaoCacheWrapper dataSourceDbDao, @NotNull PipelineDbDaoCacheWrapper pipelineDbDao) {
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        Intrinsics.checkNotNullParameter((Object)tenantAwareConfigAccessor, (String)"tenantAwareConfigAccessor");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)builtinSolutionsManager, (String)"builtinSolutionsManager");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)metricProviderList, (String)"metricProviderList");
        Intrinsics.checkNotNullParameter((Object)dataDestinationDbDao, (String)"dataDestinationDbDao");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        this.metricsAggregator = metricsAggregator;
        this.tenantAwareConfigAccessor = tenantAwareConfigAccessor;
        this.clusterMetadata = clusterMetadata;
        this.builtinSolutionsManager = builtinSolutionsManager;
        this.pipelineManager = pipelineManager;
        this.flags = flags;
        this.metricProviderList = metricProviderList;
        this.dataDestinationDbDao = dataDestinationDbDao;
        this.dataSourceDbDao = dataSourceDbDao;
        this.pipelineDbDao = pipelineDbDao;
    }

    @Nullable
    public final Object getMessage(@NotNull List<String> tenantIds, @NotNull Continuation<? super TelemetryMessage<JsonObject>> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super TelemetryMessage<JsonObject>>, Object>(this, tenantIds, null){
            Object L$1;
            boolean Z$0;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ CapigTelemetryService this$0;
            final /* synthetic */ List<String> $tenantIds;
            {
                this.this$0 = $receiver;
                this.$tenantIds = $tenantIds;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var17_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        this.L$0 = $this$coroutineScope;
                        this.label = 1;
                        v0 = CapigTelemetryService.access$getTenantAwareConfigAccessor$p(this.this$0).readConfigFast(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)this);
                        if (v0 == var17_2) {
                            return var17_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        signalsGatewayTermsAccepted = ((PartnerConfig)v0).getSignalsGatewayTermsAccepted();
                        this.L$0 = $this$coroutineScope;
                        this.Z$0 = signalsGatewayTermsAccepted;
                        this.label = 2;
                        v1 = GetPixelsForAllTenantsKt.getPixelsForAllTenants(this.$tenantIds, (DataSourceDbDaoCacheWrapper)CapigTelemetryService.access$getDataSourceDbDao$p(this.this$0), (Continuation)((Continuation)this));
                        ** if (v1 != var17_2) goto lbl25
lbl24:
                        // 1 sources

                        return var17_2;
lbl25:
                        // 1 sources

                        ** GOTO lbl33
                    }
                    case 2: {
                        signalsGatewayTermsAccepted = this.Z$0;
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v1 = $result;
lbl33:
                            // 2 sources

                            var5_5 = (List)v1;
                        }
                        catch (Exception e) {
                            CapigTelemetryService.access$getLogger$cp().error((Throwable)e, (Function0)getMessage.pixels.1.INSTANCE);
                            var5_5 = CollectionsKt.emptyList();
                        }
                        pixels = var5_5;
                        this.L$0 = $this$coroutineScope;
                        this.L$1 = pixels;
                        this.label = 3;
                        v2 = CapigTelemetryService.access$getInlineMetricsProviders(this.this$0, this.$tenantIds, CapigTelemetryService.access$getFlags$p(this.this$0), signalsGatewayTermsAccepted != false, (Continuation)this);
                        if (v2 == var17_2) {
                            return var17_2;
                        }
                        ** GOTO lbl51
                    }
                    case 3: {
                        pixels = (List)this.L$1;
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl51:
                        // 2 sources

                        capigInlineMetricsProviders = (List)v2;
                        this.L$0 = $this$coroutineScope;
                        this.L$1 = pixels;
                        this.label = 4;
                        v3 = CapigTelemetryService.access$getMetricProviderList$p(this.this$0).getProviders(capigInlineMetricsProviders, (Continuation)this);
                        if (v3 == var17_2) {
                            return var17_2;
                        }
                        ** GOTO lbl64
                    }
                    case 4: {
                        pixels = (List)this.L$1;
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl64:
                        // 2 sources

                        $this$map$iv = (Iterable)v3;
                        $i$f$map = false;
                        var9_12 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            var14_21 = (MetricsProvider)item$iv$iv;
                            var16_23 = destination$iv$iv;
                            $i$a$-map-CapigTelemetryService$getMessage$2$metricsList$1 = false;
                            var16_23.add(BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super JsonObject>, Object>((MetricsProvider)provider, null){
                                int label;
                                final /* synthetic */ MetricsProvider $provider;
                                {
                                    this.$provider = $provider;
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
                                            this.label = 1;
                                            Object object3 = this.$provider.getMetrics((Continuation)this);
                                            Object object4 = object3;
                                            if (object3 != object2) return (JsonObject)object4;
                                            return object2;
                                        }
                                        case 1: {
                                            Object object4;
                                            try {
                                                void $result;
                                                ResultKt.throwOnFailure((Object)$result);
                                                object4 = $result;
                                                return (JsonObject)object4;
                                            }
                                            catch (Exception e) {
                                                CapigTelemetryService.access$getLogger$cp().error((Throwable)e, (Function0)getMessage.metricsList.1.1.INSTANCE);
                                                return new JsonObject();
                                            }
                                        }
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }

                                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                }

                                public final Object invoke(CoroutineScope p1, Continuation<? super JsonObject> p2) {
                                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }), (int)3, null));
                        }
                        metricsList = (List)destination$iv$iv;
                        payload = new JsonObject();
                        this.L$0 = pixels;
                        this.L$1 = payload;
                        this.label = 5;
                        v4 = AwaitKt.awaitAll((Collection)metricsList, (Continuation)((Continuation)this));
                        if (v4 == var17_2) {
                            return var17_2;
                        }
                        ** GOTO lbl91
                    }
                    case 5: {
                        payload = (JsonObject)this.L$1;
                        pixels = (List)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl91:
                        // 2 sources

                        $this$forEach$iv = (Iterable)v4;
                        $i$f$forEach = false;
                        for (T element$iv : $this$forEach$iv) {
                            metric = (JsonObject)element$iv;
                            $i$a$-forEach-CapigTelemetryService$getMessage$2$1 = false;
                            payload.mergeIn(metric);
                        }
                        this.L$0 = pixels;
                        this.L$1 = payload;
                        this.label = 6;
                        v5 = CapigTelemetryService.access$getVersion(this.this$0, (Continuation)this);
                        if (v5 == var17_2) {
                            return var17_2;
                        }
                        ** GOTO lbl111
                    }
                    case 6: {
                        payload = (JsonObject)this.L$1;
                        pixels = (List)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl111:
                        // 2 sources

                        var8_11 = (String)v5;
                        var9_14 = String.valueOf(Instant.now().getEpochSecond());
                        return new TelemetryMessage("CAPIG", var8_11, var9_14, "capig-payload-v1", pixels, (Object)payload);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super TelemetryMessage<JsonObject>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    /*
     * Unable to fully structure code
     */
    private final Object getVersion(Continuation<? super String> $completion) {
        if (!($completion instanceof getVersion.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ CapigTelemetryService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CapigTelemetryService.access$getVersion(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.builtinSolutionsManager.getSolutionCurrentVersion(BuiltinSolution.CAPIG, (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                version = ((BuiltinSolutionVersion)v0).getVersionNumber();
                return "capig-" + version;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getInlineMetricsProviders(List<String> var1_1, CloudbridgeFlags var2_2, boolean var3_3, Continuation<? super List<? extends MetricsProvider>> $completion) {
        if (!($completion instanceof getInlineMetricsProviders.1)) ** GOTO lbl-1000
        var19_5 = $completion;
        if ((var19_5.label & -2147483648) != 0) {
            var19_5.label -= -2147483648;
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
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ CapigTelemetryService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CapigTelemetryService.access$getInlineMetricsProviders(this.this$0, null, null, false, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var20_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantIds;
                $continuation.L$2 = flags;
                $continuation.Z$0 = signalsGatewayTermsAccepted;
                $continuation.label = 1;
                v0 = flags.get("telemetry", (Continuation)$continuation);
                if (v0 == var20_7) {
                    return var20_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                signalsGatewayTermsAccepted = $continuation.Z$0;
                flags = (CloudbridgeFlags)$continuation.L$2;
                tenantIds = (List)$continuation.L$1;
                this = (CapigTelemetryService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                if ((v1 = ((CloudbridgeFlagSet)v0).getString("capig_telemetry_level")) == null) {
                    v1 = "info";
                }
                telemetryLevel = v1;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantIds;
                $continuation.L$2 = flags;
                $continuation.L$3 = telemetryLevel;
                $continuation.Z$0 = signalsGatewayTermsAccepted;
                $continuation.label = 2;
                v2 = flags.get("telemetry", (Continuation)$continuation);
                if (v2 == var20_7) {
                    return var20_7;
                }
                ** GOTO lbl49
            }
            case 2: {
                signalsGatewayTermsAccepted = $continuation.Z$0;
                telemetryLevel = (String)$continuation.L$3;
                flags = (CloudbridgeFlags)$continuation.L$2;
                tenantIds = (List)$continuation.L$1;
                this = (CapigTelemetryService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl49:
                // 2 sources

                v3 = ((CloudbridgeFlagSet)v2).getBool("disable_metrics_query");
                disableMetricsQuery = v3 != null ? v3 : false;
                identifierProvider = new InlineMetricsProvider("identifier_provider", (Function1)new Function1<Continuation<? super JsonObject>, Object>(this, null){
                    Object L$0;
                    Object L$1;
                    int label;
                    final /* synthetic */ CapigTelemetryService this$0;
                    {
                        this.this$0 = $receiver;
                        super(1, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                var7_3 = SystemIdentifierType.PARTNER_NAME;
                                this.L$0 = var7_3;
                                this.label = 1;
                                v0 = CapigTelemetryService.access$getTenantAwareConfigAccessor$p(this.this$0).readConfigFast(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)this);
                                if (v0 == var8_2) {
                                    return var8_2;
                                }
                                ** GOTO lbl16
                            }
                            case 1: {
                                var7_3 = (SystemIdentifierType)this.L$0;
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = $result;
lbl16:
                                // 2 sources

                                v1 = var7_3;
                                var3_4 = ((PartnerConfig)v0).getPartnerName();
                                var4_5 = this.this$0;
                                if (var3_4.length() == 0) {
                                    var7_3 = v1;
                                    $i$a$-ifEmpty-CapigTelemetryService$getInlineMetricsProviders$identifierProvider$1$1 = false;
                                    v2 = CapigTelemetryService.access$getClusterMetadata$p(var4_5).getInstanceId();
                                    v1 = var7_3;
                                } else {
                                    v2 = var3_4;
                                }
                                var2_8 = TuplesKt.to((Object)v1, (Object)v2);
                                systemIdentifierType = (SystemIdentifierType)var2_8.component1();
                                identifier = (String)var2_8.component2();
                                this.L$0 = systemIdentifierType;
                                this.L$1 = identifier;
                                this.label = 2;
                                v3 = CapigTelemetryService.access$getTenantAwareConfigAccessor$p(this.this$0).readConfigFast(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)this);
                                if (v3 == var8_2) {
                                    return var8_2;
                                }
                                ** GOTO lbl41
                            }
                            case 2: {
                                identifier = (String)this.L$1;
                                systemIdentifierType = (SystemIdentifierType)this.L$0;
                                ResultKt.throwOnFailure((Object)$result);
                                v3 = $result;
lbl41:
                                // 2 sources

                                partnerIdIdentifier = ((PartnerConfig)v3).getMetaBusinessId();
                                var6_9 = new Pair[]{TuplesKt.to((Object)"system_identifier", (Object)identifier), TuplesKt.to((Object)"system_identifier_type", (Object)systemIdentifierType), TuplesKt.to((Object)"partner_id", (Object)partnerIdIdentifier)};
                                return new JsonObject(MapsKt.mapOf((Pair[])var6_9));
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(Continuation<? super JsonObject> p1) {
                        return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
                    }
                });
                endpointMetricsProvider = new InlineMetricsProvider("endpoint_metric_map_provider", (Function1)new Function1<Continuation<? super JsonObject>, Object>(this, null){
                    int label;
                    final /* synthetic */ CapigTelemetryService this$0;
                    {
                        this.this$0 = $receiver;
                        super(1, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var14_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                this.label = 1;
                                v0 = CapigTelemetryService.access$getMetricsAggregator$p(this.this$0).fetchEndpointMetrics(15, "capig", (Continuation)this);
                                ** if (v0 != var14_2) goto lbl11
lbl10:
                                // 1 sources

                                return var14_2;
lbl11:
                                // 1 sources

                                ** GOTO lbl17
                            }
                            case 1: {
                                try {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = $result;
lbl17:
                                    // 2 sources

                                    var3_3 = (EndpointMetricsSnapshot)v0;
                                }
                                catch (Exception e) {
                                    CapigTelemetryService.access$getLogger$cp().error((Throwable)e, (Function0)getInlineMetricsProviders.endpointMetricsProvider.endpointMetrics.1.INSTANCE);
                                    var3_3 = new EndpointMetricsSnapshot(MapsKt.emptyMap());
                                }
                                endpointMetrics = var3_3;
                                v1 = (EventCounter)endpointMetrics.getEndpointHitMap().get("capi_endpoint");
                                capiEndpointHit = v1 != null ? v1.getCount() : 0L;
                                v2 = (EventCounter)endpointMetrics.getEndpointHitMap().get("events_endpoint");
                                eventsEndpointHit = v2 != null ? v2.getCount() : 0L;
                                v3 = (EventCounter)endpointMetrics.getEndpointHitMap().get("img_endpoint");
                                imgEndpointHit = v3 != null ? v3.getCount() : 0L;
                                v4 = (EventCounter)endpointMetrics.getEndpointHitMap().get("capi_endpoint_batch_upload");
                                capiEndpointBatchUploadHit = v4 != null ? v4.getCount() : 0L;
                                v5 = (EventCounter)endpointMetrics.getEndpointHitMap().get("browser_sdk_endpoint");
                                browserSdkEndpointHit = v5 != null ? v5.getCount() : 0L;
                                var13_11 = new Pair[]{TuplesKt.to((Object)"capi_endpoint_hit", (Object)Boxing.boxLong((long)capiEndpointHit)), TuplesKt.to((Object)"events_endpoint_hit", (Object)Boxing.boxLong((long)eventsEndpointHit)), TuplesKt.to((Object)"img_endpoint_hit", (Object)Boxing.boxLong((long)imgEndpointHit)), TuplesKt.to((Object)"capi_endpoint_batch_upload_hit", (Object)Boxing.boxLong((long)capiEndpointBatchUploadHit)), TuplesKt.to((Object)"browser_sdk_endpoint_hit", (Object)Boxing.boxLong((long)browserSdkEndpointHit))};
                                return new JsonObject(MapsKt.mapOf((Pair[])var13_11));
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(Continuation<? super JsonObject> p1) {
                        return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
                    }
                });
                ahpBlockedEventTypesPerPixelProvider = new InlineMetricsProvider("ahp_blocked_event_types_per_pixel_provider", (Function1)new Function1<Continuation<? super JsonObject>, Object>((List<String>)tenantIds, this, null){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    final /* synthetic */ List<String> $tenantIds;
                    final /* synthetic */ CapigTelemetryService this$0;
                    {
                        this.$tenantIds = $tenantIds;
                        this.this$0 = $receiver;
                        super(1, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var16_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                blockedEventTypesPerPixel = new LinkedHashMap<K, V>();
                                var4_4 = this.$tenantIds;
                                var5_5 = this.this$0;
                                $i$f$flatMap = false;
                                var7_9 = $this$flatMap$iv;
                                destination$iv$iv = new ArrayList<E>();
                                $i$f$flatMapTo = false;
                                var10_12 = $this$flatMapTo$iv$iv.iterator();
lbl13:
                                // 2 sources

                                while (var10_12.hasNext()) {
                                    element$iv$iv = var10_12.next();
                                    tenantId = (String)element$iv$iv;
                                    $i$a$-flatMap-CapigTelemetryService$getInlineMetricsProviders$ahpBlockedEventTypesPerPixelProvider$1$pipelines$1 = false;
                                    this.L$0 = blockedEventTypesPerPixel;
                                    this.L$1 = var5_5;
                                    this.L$2 = destination$iv$iv;
                                    this.L$3 = var10_12;
                                    this.label = 1;
                                    v0 = CapigTelemetryService.access$getPipelineManager$p(var5_5).getPipelines(tenantId, (Continuation<? super List<PipelineDTO>>)this);
                                    if (v0 == var16_2) {
                                        return var16_2;
                                    }
                                    ** GOTO lbl37
                                }
                                break;
                            }
                            case 1: {
                                $i$f$flatMap = false;
                                $i$f$flatMapTo = false;
                                $i$a$-flatMap-CapigTelemetryService$getInlineMetricsProviders$ahpBlockedEventTypesPerPixelProvider$1$pipelines$1 = false;
                                var10_12 = (Iterator<T>)this.L$3;
                                destination$iv$iv = (Collection)this.L$2;
                                var5_5 = (CapigTelemetryService)this.L$1;
                                blockedEventTypesPerPixel = (Map)this.L$0;
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = $result;
lbl37:
                                // 2 sources

                                list$iv$iv = (List)v0;
                                CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                                ** GOTO lbl13
                            }
                        }
                        pipelines = (List)destination$iv$iv;
                        $this$forEach$iv = pipelines;
                        $i$f$forEach = false;
                        for (T element$iv : $this$forEach$iv) {
                            pipeline = (PipelineDTO)element$iv;
                            $i$a$-forEach-CapigTelemetryService$getInlineMetricsProviders$ahpBlockedEventTypesPerPixelProvider$1$1 = false;
                            if (!(((Collection)pipeline.getDataFilter().getBlockedEventTypes()).isEmpty() == false) || !pipeline.getDataFilter().getFilterStatus()) continue;
                            $this$forEach$iv = pipeline.getDataDestinations();
                            $i$f$forEach = false;
                            for (T element$iv : $this$forEach$iv) {
                                dataDestination = (DataDestinationDTO)element$iv;
                                $i$a$-forEach-CapigTelemetryService$getInlineMetricsProviders$ahpBlockedEventTypesPerPixelProvider$1$1$1 = false;
                                blockedEventTypesPerPixel.put(dataDestination.getId(), CollectionsKt.toSet((Iterable)pipeline.getDataFilter().getBlockedEventTypes()));
                            }
                        }
                        return new JsonObject(MapsKt.mapOf((Pair)TuplesKt.to((Object)"blocked_event_types_per_pixel", (Object)blockedEventTypesPerPixel)));
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(Continuation<? super JsonObject> p1) {
                        return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
                    }
                });
                ahpBlockedDomainsProvider = new InlineMetricsProvider("ahp_blocked_domains_provider", (Function1)new Function1<Continuation<? super JsonObject>, Object>((List<String>)tenantIds, this, null){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    final /* synthetic */ List<String> $tenantIds;
                    final /* synthetic */ CapigTelemetryService this$0;
                    {
                        this.$tenantIds = $tenantIds;
                        this.this$0 = $receiver;
                        super(1, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var13_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                var3_3 = this.$tenantIds;
                                var4_4 = this.this$0;
                                $i$f$flatMap = false;
                                var6_6 = $this$flatMap$iv;
                                destination$iv$iv = new ArrayList<E>();
                                $i$f$flatMapTo = false;
                                var9_9 = $this$flatMapTo$iv$iv.iterator();
lbl12:
                                // 2 sources

                                while (var9_9.hasNext()) {
                                    element$iv$iv = var9_9.next();
                                    it = (String)element$iv$iv;
                                    $i$a$-flatMap-CapigTelemetryService$getInlineMetricsProviders$ahpBlockedDomainsProvider$1$pipelineConfigs$1 = false;
                                    this.L$0 = var4_4;
                                    this.L$1 = destination$iv$iv;
                                    this.L$2 = var9_9;
                                    this.label = 1;
                                    v0 = CapigTelemetryService.access$getPipelineDbDao$p(var4_4).getAllForTenant(it, (Continuation)this);
                                    if (v0 == var13_2) {
                                        return var13_2;
                                    }
                                    ** GOTO lbl34
                                }
                                break;
                            }
                            case 1: {
                                $i$f$flatMap = false;
                                $i$f$flatMapTo = false;
                                $i$a$-flatMap-CapigTelemetryService$getInlineMetricsProviders$ahpBlockedDomainsProvider$1$pipelineConfigs$1 = false;
                                var9_9 = (Iterator<T>)this.L$2;
                                destination$iv$iv = (Collection)this.L$1;
                                var4_4 = (CapigTelemetryService)this.L$0;
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = $result;
lbl34:
                                // 2 sources

                                list$iv$iv = (List)v0;
                                CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                                ** GOTO lbl12
                            }
                        }
                        pipelineConfigs = (List)destination$iv$iv;
                        $this$toTypedArray$iv = PipelineFilterUtilKt.getBlockedDomainsForAllPipelines(pipelineConfigs);
                        $i$f$toTypedArray = false;
                        thisCollection$iv = $this$toTypedArray$iv;
                        blockedDomainsArray = thisCollection$iv.toArray(new String[0]);
                        return new JsonObject(MapsKt.mapOf((Pair)TuplesKt.to((Object)"blocked_domains", (Object)blockedDomainsArray)));
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(Continuation<? super JsonObject> p1) {
                        return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
                    }
                });
                ahpPublishingToCapiProvider = new InlineMetricsProvider("ahp_publishing_to_capi_provider", (Function1)new Function1<Continuation<? super JsonObject>, Object>((List<String>)tenantIds, this, null){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    final /* synthetic */ List<String> $tenantIds;
                    final /* synthetic */ CapigTelemetryService this$0;
                    {
                        this.$tenantIds = $tenantIds;
                        this.this$0 = $receiver;
                        super(1, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     * Could not resolve type clashes
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var19_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                publishingDisabledDatasets = new ArrayList<E>();
                                var3_4 = this.$tenantIds;
                                var4_5 = this.this$0;
                                $i$f$forEach = false;
                                var6_7 = $this$forEach$iv.iterator();
lbl10:
                                // 2 sources

                                while (var6_7.hasNext()) {
                                    element$iv = var6_7.next();
                                    tenantId = (String)element$iv;
                                    $i$a$-forEach-CapigTelemetryService$getInlineMetricsProviders$ahpPublishingToCapiProvider$1$1 = false;
                                    this.L$0 = publishingDisabledDatasets;
                                    this.L$1 = var4_5;
                                    this.L$2 = var6_7;
                                    this.label = 1;
                                    v0 = CapigTelemetryService.access$getDataDestinationDbDao$p(var4_5).getAllForTenant(tenantId, (Continuation)this);
                                    if (v0 == var19_2) {
                                        return var19_2;
                                    }
                                    ** GOTO lbl31
                                }
                                break;
                            }
                            case 1: {
                                $i$f$forEach = false;
                                $i$a$-forEach-CapigTelemetryService$getInlineMetricsProviders$ahpPublishingToCapiProvider$1$1 = false;
                                var6_7 = (Iterator<T>)this.L$2;
                                var4_5 = (CapigTelemetryService)this.L$1;
                                publishingDisabledDatasets = (List)this.L$0;
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = $result;
lbl31:
                                // 2 sources

                                $this$filter$iv = (Iterable)v0;
                                $i$f$filter = false;
                                var12_13 = $this$filter$iv;
                                destination$iv$iv = new ArrayList<E>();
                                $i$f$filterTo = false;
                                for (T element$iv$iv : $this$filterTo$iv$iv) {
                                    it = (DataDestinationConfig)element$iv$iv;
                                    $i$a$-filter-CapigTelemetryService$getInlineMetricsProviders$ahpPublishingToCapiProvider$1$1$1 = false;
                                    if (!Intrinsics.areEqual((Object)it.getType(), (Object)"META_CONVERSIONS_API")) continue;
                                    destination$iv$iv.add(element$iv$iv);
                                }
                                $this$forEach$iv = (List)destination$iv$iv;
                                $i$f$forEach = false;
                                for (E element$iv : $this$forEach$iv) {
                                    dataDestination = (DataDestinationConfig)element$iv;
                                    $i$a$-forEach-CapigTelemetryService$getInlineMetricsProviders$ahpPublishingToCapiProvider$1$1$2 = false;
                                    if (dataDestination.getEnabled()) continue;
                                    customConfig = (MetaCAPIConfig)ConversionKt.readConfig((Map)dataDestination.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                                    v1 /* !! */  = customConfig;
                                    if (v1 /* !! */  == null || (v1 /* !! */  = v1 /* !! */ .getDestinationId()) == null) {
                                        v1 /* !! */  = dataDestination.getId() + "_WARNING_META_DATASET_ID_MISSING";
                                    }
                                    metaDatasetId /* !! */  = v1 /* !! */ ;
                                    publishingDisabledDatasets.add(metaDatasetId /* !! */ );
                                }
                                ** GOTO lbl10
                            }
                        }
                        return new JsonObject(MapsKt.mapOf((Pair)TuplesKt.to((Object)"pixels_publishing_to_capi_disabled", (Object)publishingDisabledDatasets)));
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(Continuation<? super JsonObject> p1) {
                        return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
                    }
                });
                pixelsEnrichmentEnabledProvider = new InlineMetricsProvider("pixels_enrichment_enabled_provider", (Function1)new Function1<Continuation<? super JsonObject>, Object>((List<String>)tenantIds, this, null){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    final /* synthetic */ List<String> $tenantIds;
                    final /* synthetic */ CapigTelemetryService this$0;
                    {
                        this.$tenantIds = $tenantIds;
                        this.this$0 = $receiver;
                        super(1, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var12_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                pixelsEnrichmentEnabled = new ArrayList<E>();
                                var3_4 = this.$tenantIds;
                                var4_5 = this.this$0;
                                $i$f$forEach = false;
                                var6_7 = $this$forEach$iv.iterator();
lbl10:
                                // 3 sources

                                while (var6_7.hasNext()) {
                                    element$iv = var6_7.next();
                                    t = (String)element$iv;
                                    $i$a$-forEach-CapigTelemetryService$getInlineMetricsProviders$pixelsEnrichmentEnabledProvider$1$1 = false;
                                    this.L$0 = pixelsEnrichmentEnabled;
                                    this.L$1 = var4_5;
                                    this.L$2 = var6_7;
                                    this.L$3 = t;
                                    this.label = 1;
                                    v0 = CapigTelemetryService.access$getTenantAwareConfigAccessor$p(var4_5).forTenant(t).readConfigFast(Reflection.getOrCreateKotlinClass(EventBridgeConfig.class), (Continuation)this);
                                    if (v0 == var12_2) {
                                        return var12_2;
                                    }
                                    ** GOTO lbl33
                                }
                                break;
                            }
                            case 1: {
                                $i$f$forEach = false;
                                $i$a$-forEach-CapigTelemetryService$getInlineMetricsProviders$pixelsEnrichmentEnabledProvider$1$1 = false;
                                t = (String)this.L$3;
                                var6_7 = (Iterator<T>)this.L$2;
                                var4_5 = (CapigTelemetryService)this.L$1;
                                pixelsEnrichmentEnabled = (List)this.L$0;
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = $result;
lbl33:
                                // 2 sources

                                if (!(eventBridgeConfig = (EventBridgeConfig)v0).getEventEnrichment()) ** GOTO lbl10
                                var11_12 = pixelsEnrichmentEnabled;
                                this.L$0 = pixelsEnrichmentEnabled;
                                this.L$1 = var4_5;
                                this.L$2 = var6_7;
                                this.L$3 = var11_12;
                                this.label = 2;
                                v1 = CapigTelemetryService.access$getDataSourceDbDao$p(var4_5).getAllSourceIdsByTenantId(t, (Continuation)this);
                                if (v1 == var12_2) {
                                    return var12_2;
                                }
                                ** GOTO lbl53
                            }
                            case 2: {
                                $i$f$forEach = false;
                                $i$a$-forEach-CapigTelemetryService$getInlineMetricsProviders$pixelsEnrichmentEnabledProvider$1$1 = false;
                                var11_12 = (List)this.L$3;
                                var6_7 = (Iterator)this.L$2;
                                var4_5 = (CapigTelemetryService)this.L$1;
                                pixelsEnrichmentEnabled = (List)this.L$0;
                                ResultKt.throwOnFailure((Object)$result);
                                v1 = $result;
lbl53:
                                // 2 sources

                                var11_12.addAll((Collection)v1);
                                ** GOTO lbl10
                            }
                        }
                        return new JsonObject(MapsKt.mapOf((Pair)TuplesKt.to((Object)"pixels_enrichment_enabled", (Object)pixelsEnrichmentEnabled)));
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(Continuation<? super JsonObject> p1) {
                        return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
                    }
                });
                ahpSchemaEnabled = new InlineMetricsProvider("is_ahp_schema_enabled_provider", (Function1)new Function1<Continuation<? super JsonObject>, Object>(null){
                    int label;

                    public final Object invokeSuspend(Object object) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)object);
                                return new JsonObject(MapsKt.mapOf((Pair)TuplesKt.to((Object)"is_ahp_schema_enabled", (Object)Boxing.boxBoolean((boolean)true))));
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(Continuation<? super JsonObject> p1) {
                        return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
                    }
                });
                isSGWTermsAcceptedProvider = new InlineMetricsProvider("is_signals_gateway_terms_accepted_provider", (Function1)new Function1<Continuation<? super JsonObject>, Object>(signalsGatewayTermsAccepted != false, null){
                    int label;
                    final /* synthetic */ boolean $signalsGatewayTermsAccepted;
                    {
                        this.$signalsGatewayTermsAccepted = $signalsGatewayTermsAccepted;
                        super(1, $completion);
                    }

                    public final Object invokeSuspend(Object object) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)object);
                                return new JsonObject(MapsKt.mapOf((Pair)TuplesKt.to((Object)"is_signals_gateway_terms_accepted", (Object)Boxing.boxBoolean((boolean)this.$signalsGatewayTermsAccepted))));
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(Continuation<? super JsonObject> p1) {
                        return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
                    }
                });
                if (this.clusterMetadata.getClusterType() != ClusterType.AWS_APPRUNNER || !disableMetricsQuery) ** GOTO lbl63
                var15_18 = new InlineMetricsProvider[]{identifierProvider, pixelsEnrichmentEnabledProvider, ahpSchemaEnabled, isSGWTermsAcceptedProvider};
                v4 = CollectionsKt.listOf((Object[])var15_18);
                ** GOTO lbl92
lbl63:
                // 1 sources

                if (!Intrinsics.areEqual((Object)telemetryLevel, (Object)"debug")) ** GOTO lbl67
                var15_19 = new InlineMetricsProvider[]{identifierProvider, pixelsEnrichmentEnabledProvider, endpointMetricsProvider, ahpBlockedEventTypesPerPixelProvider, ahpBlockedDomainsProvider, ahpPublishingToCapiProvider, ahpSchemaEnabled, isSGWTermsAcceptedProvider};
                v4 = CollectionsKt.listOf((Object[])var15_19);
                ** GOTO lbl92
lbl67:
                // 1 sources

                $continuation.L$0 = identifierProvider;
                $continuation.L$1 = endpointMetricsProvider;
                $continuation.L$2 = ahpPublishingToCapiProvider;
                $continuation.L$3 = pixelsEnrichmentEnabledProvider;
                $continuation.L$4 = ahpSchemaEnabled;
                $continuation.L$5 = isSGWTermsAcceptedProvider;
                $continuation.label = 3;
                v5 = flags.get("default_publish_to_capi_telemetry", (Continuation)$continuation);
                if (v5 == var20_7) {
                    return var20_7;
                }
                ** GOTO lbl87
            }
            case 3: {
                isSGWTermsAcceptedProvider = (InlineMetricsProvider)$continuation.L$5;
                ahpSchemaEnabled = (InlineMetricsProvider)$continuation.L$4;
                pixelsEnrichmentEnabledProvider = (InlineMetricsProvider)$continuation.L$3;
                ahpPublishingToCapiProvider = (InlineMetricsProvider)$continuation.L$2;
                endpointMetricsProvider = (InlineMetricsProvider)$continuation.L$1;
                identifierProvider = (InlineMetricsProvider)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl87:
                // 2 sources

                v6 = ((CloudbridgeFlagSet)v5).getBool("enabled");
                defaultPublishToCAPIOn = v6 != null ? v6 : false;
                var17_21 = new InlineMetricsProvider[]{identifierProvider, endpointMetricsProvider, ahpSchemaEnabled, pixelsEnrichmentEnabledProvider, isSGWTermsAcceptedProvider};
                providers = CollectionsKt.listOf((Object[])var17_21);
                v4 = defaultPublishToCAPIOn != false ? CollectionsKt.plus((Collection)providers, (Object)ahpPublishingToCapiProvider) : providers;
lbl92:
                // 3 sources

                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ TenantAwareConfigAccessor access$getTenantAwareConfigAccessor$p(CapigTelemetryService $this) {
        return $this.tenantAwareConfigAccessor;
    }

    public static final /* synthetic */ DataSourceDbDaoCacheWrapper access$getDataSourceDbDao$p(CapigTelemetryService $this) {
        return $this.dataSourceDbDao;
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ Object access$getInlineMetricsProviders(CapigTelemetryService $this, List tenantIds, CloudbridgeFlags flags, boolean signalsGatewayTermsAccepted, Continuation $completion) {
        return $this.getInlineMetricsProviders(tenantIds, flags, signalsGatewayTermsAccepted, (Continuation<? super List<? extends MetricsProvider>>)$completion);
    }

    public static final /* synthetic */ CloudbridgeFlags access$getFlags$p(CapigTelemetryService $this) {
        return $this.flags;
    }

    public static final /* synthetic */ MetricsProviderList access$getMetricProviderList$p(CapigTelemetryService $this) {
        return $this.metricProviderList;
    }

    public static final /* synthetic */ Object access$getVersion(CapigTelemetryService $this, Continuation $completion) {
        return $this.getVersion((Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ ClusterMetadata access$getClusterMetadata$p(CapigTelemetryService $this) {
        return $this.clusterMetadata;
    }

    public static final /* synthetic */ MetricsAggregator access$getMetricsAggregator$p(CapigTelemetryService $this) {
        return $this.metricsAggregator;
    }

    public static final /* synthetic */ PipelineManager access$getPipelineManager$p(CapigTelemetryService $this) {
        return $this.pipelineManager;
    }

    public static final /* synthetic */ PipelineDbDaoCacheWrapper access$getPipelineDbDao$p(CapigTelemetryService $this) {
        return $this.pipelineDbDao;
    }

    public static final /* synthetic */ DataDestinationDbDaoCacheWrapper access$getDataDestinationDbDao$p(CapigTelemetryService $this) {
        return $this.dataDestinationDbDao;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/activeTelemetry/CapigTelemetryService$Companion;", "", "()V", "DEBUG_LEVEL", "", "FETCH_LAST_MINS", "", "PAYLOAD_VERSION", "SYSTEM", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

