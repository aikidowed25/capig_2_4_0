/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.InlineMetricsProvider
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList
 *  com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage
 *  com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionRolloutPolicy
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EndpointMetricsSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter
 *  com.facebook.business.cloudbridge.metricsAggregators.data.HeadlessAPISnapshot
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CertificateConfig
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
 *  kotlinx.coroutines.AwaitKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Deferred
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.activeTelemetry;

import com.facebook.business.cloudbridge.cb.telemetry.InlineMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList;
import com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.hub.k8s.certificates.NativelySupportedDomainsService;
import com.facebook.business.cloudbridge.hub.web.activeTelemetry.EndpointMetric;
import com.facebook.business.cloudbridge.hub.web.activeTelemetry.HubTelemetryService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionRolloutPolicy;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.EndpointMetricsSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import com.facebook.business.cloudbridge.metricsAggregators.data.HeadlessAPISnapshot;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CertificateConfig;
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
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 #2\u00020\u0001:\u0001#BQ\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@\u00a2\u0006\u0002\u0010\u001aJ\"\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0016H\u0086@\u00a2\u0006\u0002\u0010 J\u000e\u0010!\u001a\u00020\u001fH\u0082@\u00a2\u0006\u0002\u0010\"R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/activeTelemetry/HubTelemetryService;", "", "solutionRolloutPolicy", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionRolloutPolicy;", "tenantAwareConfigAccessor", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigAccessor;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "clusterMetaData", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "builtinSolutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "accountManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;", "metricProviderList", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProviderList;", "nativelySupportedDomainsService", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/NativelySupportedDomainsService;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;", "(Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionRolloutPolicy;Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigAccessor;Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProviderList;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/NativelySupportedDomainsService;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;)V", "getInlineMetricsProviders", "", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "clusterType", "Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMessage", "Lcom/facebook/business/cloudbridge/commons/activeTelemetry/TelemetryMessage;", "Lio/vertx/core/json/JsonObject;", "tenantIds", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVersion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class HubTelemetryService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final SolutionRolloutPolicy solutionRolloutPolicy;
    @NotNull
    private final TenantAwareConfigAccessor tenantAwareConfigAccessor;
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final ClusterMetadata clusterMetaData;
    @NotNull
    private final BuiltinSolutionsManager builtinSolutionsManager;
    @NotNull
    private final AccountManagementService accountManagementService;
    @NotNull
    private final MetricsProviderList metricProviderList;
    @NotNull
    private final NativelySupportedDomainsService nativelySupportedDomainsService;
    @NotNull
    private final DataSourceDbDaoCacheWrapper dataSourceDbDao;
    @NotNull
    public static final String SYSTEM = "HUB";
    @NotNull
    public static final String PAYLOAD_VERSION = "hub-payload-v3";
    public static final int FETCH_LAST_MINS = 15;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    private static boolean metricStoreStatus = true;
    private static boolean databaseStatus = true;
    private static boolean configStoreStatus;
    private static boolean accountServiceStatus;

    @Inject
    public HubTelemetryService(@NotNull SolutionRolloutPolicy solutionRolloutPolicy, @NotNull TenantAwareConfigAccessor tenantAwareConfigAccessor, @NotNull MetricsAggregator metricsAggregator, @NotNull ClusterMetadata clusterMetaData, @NotNull BuiltinSolutionsManager builtinSolutionsManager, @NotNull AccountManagementService accountManagementService, @Named(value="hub telemetry metrics provider list") @NotNull MetricsProviderList metricProviderList, @NotNull NativelySupportedDomainsService nativelySupportedDomainsService, @NotNull DataSourceDbDaoCacheWrapper dataSourceDbDao) {
        Intrinsics.checkNotNullParameter((Object)solutionRolloutPolicy, (String)"solutionRolloutPolicy");
        Intrinsics.checkNotNullParameter((Object)tenantAwareConfigAccessor, (String)"tenantAwareConfigAccessor");
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        Intrinsics.checkNotNullParameter((Object)clusterMetaData, (String)"clusterMetaData");
        Intrinsics.checkNotNullParameter((Object)builtinSolutionsManager, (String)"builtinSolutionsManager");
        Intrinsics.checkNotNullParameter((Object)accountManagementService, (String)"accountManagementService");
        Intrinsics.checkNotNullParameter((Object)metricProviderList, (String)"metricProviderList");
        Intrinsics.checkNotNullParameter((Object)nativelySupportedDomainsService, (String)"nativelySupportedDomainsService");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        this.solutionRolloutPolicy = solutionRolloutPolicy;
        this.tenantAwareConfigAccessor = tenantAwareConfigAccessor;
        this.metricsAggregator = metricsAggregator;
        this.clusterMetaData = clusterMetaData;
        this.builtinSolutionsManager = builtinSolutionsManager;
        this.accountManagementService = accountManagementService;
        this.metricProviderList = metricProviderList;
        this.nativelySupportedDomainsService = nativelySupportedDomainsService;
        this.dataSourceDbDao = dataSourceDbDao;
    }

    @Nullable
    public final Object getMessage(@NotNull List<String> tenantIds, @NotNull Continuation<? super TelemetryMessage<JsonObject>> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super TelemetryMessage<JsonObject>>, Object>(this, tenantIds, null){
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ HubTelemetryService this$0;
            final /* synthetic */ List<String> $tenantIds;
            {
                this.this$0 = $receiver;
                this.$tenantIds = $tenantIds;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object var1_1) {
                var28_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        pixels = BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object>(this.$tenantIds, this.this$0, null){
                            int label;
                            final /* synthetic */ List<String> $tenantIds;
                            final /* synthetic */ HubTelemetryService this$0;
                            {
                                this.$tenantIds = $tenantIds;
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
                                        this.label = 1;
                                        Object object3 = GetPixelsForAllTenantsKt.getPixelsForAllTenants(this.$tenantIds, (DataSourceDbDaoCacheWrapper)HubTelemetryService.access$getDataSourceDbDao$p(this.this$0), (Continuation)((Continuation)this));
                                        Object object4 = object3;
                                        if (object3 != object2) return (List)object4;
                                        return object2;
                                    }
                                    case 1: {
                                        Object object4;
                                        try {
                                            void $result;
                                            ResultKt.throwOnFailure((Object)$result);
                                            object4 = $result;
                                            return (List)object4;
                                        }
                                        catch (Exception e) {
                                            HubTelemetryService.access$getLogger$cp().error((Throwable)e, (Function0)getMessage.pixels.1.INSTANCE);
                                            HubTelemetryService.access$setDatabaseStatus$cp(false);
                                            return CollectionsKt.emptyList();
                                        }
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(CoroutineScope p1, Continuation<? super List<String>> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)3, null);
                        this.L$0 = $this$coroutineScope;
                        this.L$1 = pixels;
                        this.label = 1;
                        v0 = HubTelemetryService.access$getInlineMetricsProviders(this.this$0, HubTelemetryService.access$getClusterMetaData$p(this.this$0).getClusterType(), (Continuation)this);
                        if (v0 == var28_2) {
                            return var28_2;
                        }
                        ** GOTO lbl19
                    }
                    case 1: {
                        pixels = (Deferred)this.L$1;
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl19:
                        // 2 sources

                        hubInlineMetricsProviders = (List)v0;
                        this.L$0 = $this$coroutineScope;
                        this.L$1 = pixels;
                        this.label = 2;
                        v1 = HubTelemetryService.access$getMetricProviderList$p(this.this$0).getProviders(hubInlineMetricsProviders, (Continuation)this);
                        if (v1 == var28_2) {
                            return var28_2;
                        }
                        ** GOTO lbl32
                    }
                    case 2: {
                        pixels = (Deferred)this.L$1;
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl32:
                        // 2 sources

                        $this$map$iv = (Iterable)v1;
                        $i$f$map = false;
                        var8_9 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (Iterator<T> item$iv$iv : $this$mapTo$iv$iv) {
                            var13_19 = (MetricsProvider)item$iv$iv /* !! */ ;
                            var16_22 = destination$iv$iv;
                            $i$a$-map-HubTelemetryService$getMessage$2$metricsList$1 = false;
                            var16_22.add(BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super JsonObject>, Object>((MetricsProvider)provider, null){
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
                                                HubTelemetryService.access$getLogger$cp().error((Throwable)e, (Function0)getMessage.metricsList.1.1.INSTANCE);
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
                        this.label = 3;
                        v2 = AwaitKt.awaitAll((Collection)metricsList, (Continuation)((Continuation)this));
                        if (v2 == var28_2) {
                            return var28_2;
                        }
                        ** GOTO lbl59
                    }
                    case 3: {
                        payload = (JsonObject)this.L$1;
                        pixels = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl59:
                        // 2 sources

                        $this$filterNot$iv = (Iterable)v2;
                        $i$f$filterNot = false;
                        destination$iv$iv = $this$filterNot$iv;
                        destination$iv$iv = new ArrayList<E>();
                        $i$f$filterNotTo = false;
                        for (T element$iv$iv : $this$filterNotTo$iv$iv) {
                            it = (JsonObject)element$iv$iv;
                            $i$a$-filterNot-HubTelemetryService$getMessage$2$1 = false;
                            if (it.isEmpty()) continue;
                            destination$iv$iv.add(element$iv$iv);
                        }
                        $this$forEach$iv = (List)destination$iv$iv;
                        $i$f$forEach = false;
                        for (T element$iv : $this$forEach$iv) {
                            metric = (JsonObject)element$iv;
                            $i$a$-forEach-HubTelemetryService$getMessage$2$2 = false;
                            payload.mergeIn(metric);
                        }
                        var17_25 = "HUB";
                        this.L$0 = pixels;
                        this.L$1 = payload;
                        this.L$2 = var17_25;
                        this.label = 4;
                        v3 = HubTelemetryService.access$getVersion(this.this$0, (Continuation)this);
                        if (v3 == var28_2) {
                            return var28_2;
                        }
                        ** GOTO lbl94
                    }
                    case 4: {
                        var17_25 = (String)this.L$2;
                        payload = (JsonObject)this.L$1;
                        pixels = (Deferred)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl94:
                        // 2 sources

                        var20_26 = "hub-payload-v3";
                        var19_27 = String.valueOf(Instant.now().getEpochSecond());
                        var18_28 = (String)v3;
                        this.L$0 = payload;
                        this.L$1 = var17_25;
                        this.L$2 = var18_28;
                        this.L$3 = var19_27;
                        this.L$4 = var20_26;
                        this.label = 5;
                        v4 = pixels.await((Continuation)this);
                        if (v4 == var28_2) {
                            return var28_2;
                        }
                        ** GOTO lbl115
                    }
                    case 5: {
                        var20_26 = (String)this.L$4;
                        var19_27 = (String)this.L$3;
                        var18_28 = (String)this.L$2;
                        var17_25 = (String)this.L$1;
                        payload = (JsonObject)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl115:
                        // 2 sources

                        var21_29 = v4;
                        var22_30 = payload;
                        var23_31 = (List)var21_29;
                        var24_32 = var20_26;
                        var25_33 = var19_27;
                        var26_34 = var18_28;
                        var27_35 = var17_25;
                        return new TelemetryMessage(var27_35, var26_34, var25_33, var24_32, var23_31, (Object)var22_30);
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
                final /* synthetic */ HubTelemetryService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return HubTelemetryService.access$getVersion(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.builtinSolutionsManager.getSolutionCurrentVersion(BuiltinSolution.HUB, (Continuation)$continuation);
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
                return "hub-" + version;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getInlineMetricsProviders(ClusterType var1_1, Continuation<? super List<? extends MetricsProvider>> $completion) {
        if (!($completion instanceof getInlineMetricsProviders.1)) ** GOTO lbl-1000
        var12_3 = $completion;
        if ((var12_3.label & -2147483648) != 0) {
            var12_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ HubTelemetryService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return HubTelemetryService.access$getInlineMetricsProviders(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var13_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = clusterType;
                $continuation.label = 1;
                v0 = this.accountManagementService.getRoleByName("agency-admin", (Continuation)$continuation);
                ** if (v0 != var13_5) goto lbl20
lbl19:
                // 1 sources

                return var13_5;
lbl20:
                // 1 sources

                ** GOTO lbl33
            }
            case 1: {
                clusterType = (ClusterType)$continuation.L$1;
                this = (HubTelemetryService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
                }
                catch (Exception e) {
                    HubTelemetryService.logger.error((Throwable)e, (Function0)getInlineMetricsProviders.2.INSTANCE);
                    HubTelemetryService.accountServiceStatus = false;
                }
lbl33:
                // 3 sources

                infraServiceStatusMetricsProvider = new InlineMetricsProvider("infra_service_health", (Function1)new Function1<Continuation<? super JsonObject>, Object>(null){
                    int label;

                    public final Object invokeSuspend(Object object) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)object);
                                Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"metric_store_status", (Object)Boxing.boxBoolean((boolean)HubTelemetryService.access$getMetricStoreStatus$cp())), TuplesKt.to((Object)"database_status", (Object)Boxing.boxBoolean((boolean)HubTelemetryService.access$getDatabaseStatus$cp())), TuplesKt.to((Object)"config_store_status", (Object)Boxing.boxBoolean((boolean)HubTelemetryService.access$getConfigStoreStatus$cp())), TuplesKt.to((Object)"account_store_status", (Object)Boxing.boxBoolean((boolean)HubTelemetryService.access$getAccountServiceStatus$cp()))};
                                Map infraServiceHealth = MapsKt.mapOf((Pair[])pairArray);
                                JsonObject jsonObject = JsonObject.of((String)"infra_service_health", (Object)infraServiceHealth);
                                Intrinsics.checkNotNullExpressionValue((Object)jsonObject, (String)"of(...)");
                                return jsonObject;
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
                    final /* synthetic */ HubTelemetryService this$0;
                    {
                        this.this$0 = $receiver;
                        super(1, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     * Could not resolve type clashes
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var15_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                this.label = 1;
                                v0 = HubTelemetryService.access$getMetricsAggregator$p(this.this$0).fetchEndpointMetrics(15, "hub", (Continuation)this);
                                ** if (v0 != var15_2) goto lbl11
lbl10:
                                // 1 sources

                                return var15_2;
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

                                    endpointMetric = (EndpointMetricsSnapshot)v0;
                                    endpointMetricMap = new LinkedHashMap<K, V>();
                                    $this$forEach$iv = endpointMetricSnapshot = endpointMetric.getHubEndpointMetric();
                                    $i$f$forEach = false;
                                    var8_9 = $this$forEach$iv.entrySet().iterator();
                                    while (var8_9.hasNext()) {
                                        it = element$iv = var8_9.next();
                                        $i$a$-forEach-HubTelemetryService$getInlineMetricsProviders$endpointMetricsProvider$1$endpointMetrics$1 = false;
                                        var12_13 = endpointMetricMap;
                                        var13_14 = it.getKey();
                                        v1 = (Long)((Map)it.getValue()).get("_total");
                                        v2 = (Long)((Map)it.getValue()).get("_error");
                                        var14_15 = new EndpointMetric(v1 != null ? v1 : 0L, v2 != null ? v2 : 0L);
                                        var12_13.put(var13_14, var14_15);
                                    }
                                    var3_3 /* !! */  = endpointMetricMap;
                                }
                                catch (Exception e) {
                                    HubTelemetryService.access$getLogger$cp().error((Throwable)e, (Function0)getInlineMetricsProviders.endpointMetricsProvider.endpointMetrics.2.INSTANCE);
                                    HubTelemetryService.access$setMetricStoreStatus$cp(false);
                                    var3_3 /* !! */  = new EndpointMetricsSnapshot(MapsKt.emptyMap());
                                }
                                endpointMetrics = var3_3 /* !! */ ;
                                v3 = JsonObject.of((String)"endpoint_metric_map", (Object)endpointMetrics);
                                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"of(...)");
                                return v3;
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
                headlessMetricsProvider = new InlineMetricsProvider("headless_api_calls_map_provider", (Function1)new Function1<Continuation<? super JsonObject>, Object>(this, null){
                    int label;
                    final /* synthetic */ HubTelemetryService this$0;
                    {
                        this.this$0 = $receiver;
                        super(1, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var20_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                this.label = 1;
                                v0 = HubTelemetryService.access$getMetricsAggregator$p(this.this$0).fetchHeadlessAPIMetrics(15, (Continuation)this);
                                ** if (v0 != var20_2) goto lbl11
lbl10:
                                // 1 sources

                                return var20_2;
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

                                    $this$mapValues$iv = ((HeadlessAPISnapshot)v0).getEndpointHitMap();
                                    $i$f$mapValues = false;
                                    var5_6 = $this$mapValues$iv;
                                    destination$iv$iv = new LinkedHashMap<K, V>(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
                                    $i$f$mapValuesTo = false;
                                    $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
                                    $i$f$associateByTo = false;
                                    for (T element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                                        var12_13 = (Map.Entry)element$iv$iv$iv;
                                        var13_14 = destination$iv$iv;
                                        $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv = false;
                                        var15_16 = (Map.Entry)element$iv$iv$iv;
                                        var18_19 = it$iv$iv.getKey();
                                        var17_18 = var13_14;
                                        $i$a$-mapValues-HubTelemetryService$getInlineMetricsProviders$headlessMetricsProvider$1$headlessAPIMetrics$1 = false;
                                        var19_20 = Boxing.boxLong((long)((EventCounter)it.getValue()).getCount());
                                        var17_18.put(var18_19, var19_20);
                                    }
                                    var3_3 = destination$iv$iv;
                                }
                                catch (Exception e) {
                                    HubTelemetryService.access$getLogger$cp().error((Throwable)e, (Function0)getInlineMetricsProviders.headlessMetricsProvider.headlessAPIMetrics.2.INSTANCE);
                                    HubTelemetryService.access$setMetricStoreStatus$cp(false);
                                    var3_3 = MapsKt.emptyMap();
                                }
                                headlessAPIMetrics = var3_3;
                                v1 = JsonObject.of((String)"headless_api_calls_map", (Object)headlessAPIMetrics);
                                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"of(...)");
                                return v1;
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
                acmMetricsProvider = new InlineMetricsProvider("acm_certificate_detail_provider", (Function1)new Function1<Continuation<? super JsonObject>, Object>(this, null){
                    int label;
                    final /* synthetic */ HubTelemetryService this$0;
                    {
                        this.this$0 = $receiver;
                        super(1, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                this.label = 1;
                                v0 = HubTelemetryService.access$getTenantAwareConfigAccessor$p(this.this$0).readConfigFast(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)this);
                                ** if (v0 != var5_2) goto lbl11
lbl10:
                                // 1 sources

                                return var5_2;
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

                                    certDetail = (CertificateConfig)v0;
                                    var4_4 = new Pair[]{TuplesKt.to((Object)"renewal_eligibility", (Object)certDetail.getRenewalEligibility()), TuplesKt.to((Object)"issued_at", (Object)String.valueOf(certDetail.getIssuedAt())), TuplesKt.to((Object)"not_after", (Object)String.valueOf(certDetail.getNotAfter()))};
                                    var3_3 = MapsKt.mapOf((Pair[])var4_4);
                                }
                                catch (Exception e) {
                                    HubTelemetryService.access$getLogger$cp().error((Throwable)e, (Function0)getInlineMetricsProviders.acmMetricsProvider.acmMetrics.1.INSTANCE);
                                    HubTelemetryService.access$setConfigStoreStatus$cp(false);
                                    var3_3 = MapsKt.emptyMap();
                                }
                                acmMetrics = var3_3;
                                v1 = JsonObject.of((String)"acm_certificate_detail", (Object)acmMetrics);
                                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"of(...)");
                                return v1;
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
                phasedRolloutProvider = new InlineMetricsProvider("phased_rollout_metrics_provider", (Function1)new Function1<Continuation<? super JsonObject>, Object>(this, null){
                    int label;
                    final /* synthetic */ HubTelemetryService this$0;
                    {
                        this.this$0 = $receiver;
                        super(1, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                this.label = 1;
                                v0 = HubTelemetryService.access$getSolutionRolloutPolicy$p(this.this$0).getRolloutIndex((Continuation)this);
                                if (v0 == var3_2) {
                                    return var3_2;
                                }
                                ** GOTO lbl13
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = $result;
lbl13:
                                // 2 sources

                                rolloutIndexMetric = ((Number)v0).intValue();
                                v1 = JsonObject.of((String)"phased_rollout_index", (Object)Boxing.boxInt((int)rolloutIndexMetric));
                                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"of(...)");
                                return v1;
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
                nativelySupportedDomainsMetricsProvider = new InlineMetricsProvider("natively_supported_domains_detail_provider", (Function1)new Function1<Continuation<? super JsonObject>, Object>(this, null){
                    int label;
                    final /* synthetic */ HubTelemetryService this$0;
                    {
                        this.this$0 = $receiver;
                        super(1, $completion);
                    }

                    public final Object invokeSuspend(Object object) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                Map map;
                                ResultKt.throwOnFailure((Object)object);
                                try {
                                    String defaultDomain = HubTelemetryService.access$getNativelySupportedDomainsService$p(this.this$0).getDefaultDomain();
                                    List<String> addedDomains = HubTelemetryService.access$getNativelySupportedDomainsService$p(this.this$0).getAddedDomains();
                                    Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"default_domain", (Object)defaultDomain), TuplesKt.to((Object)"added_domains", addedDomains)};
                                    map = MapsKt.mapOf((Pair[])pairArray);
                                }
                                catch (Exception e) {
                                    HubTelemetryService.access$getLogger$cp().error((Throwable)e, (Function0)getInlineMetricsProviders.nativelySupportedDomainsMetricsProvider.nativelySupportedDomainsMetrics.1.INSTANCE);
                                    map = MapsKt.emptyMap();
                                }
                                Map nativelySupportedDomainsMetrics2 = map;
                                JsonObject jsonObject = JsonObject.of((String)"natively_supported_domains_detail", (Object)nativelySupportedDomainsMetrics2);
                                Intrinsics.checkNotNullExpressionValue((Object)jsonObject, (String)"of(...)");
                                return jsonObject;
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
                var9_13 = clusterType;
                switch (WhenMappings.$EnumSwitchMapping$0[var9_13.ordinal()]) {
                    case 1: {
                        var10_14 = new InlineMetricsProvider[]{infraServiceStatusMetricsProvider, endpointMetricsProvider, headlessMetricsProvider, acmMetricsProvider, phasedRolloutProvider, nativelySupportedDomainsMetricsProvider};
                        v1 = CollectionsKt.listOf((Object[])var10_14);
                        break;
                    }
                    case 2: {
                        var10_15 = new InlineMetricsProvider[]{infraServiceStatusMetricsProvider, endpointMetricsProvider, phasedRolloutProvider, headlessMetricsProvider};
                        v1 = CollectionsKt.listOf((Object[])var10_15);
                        break;
                    }
                    case 3: {
                        var10_16 = new InlineMetricsProvider[]{infraServiceStatusMetricsProvider, phasedRolloutProvider, headlessMetricsProvider};
                        v1 = CollectionsKt.listOf((Object[])var10_16);
                        break;
                    }
                    default: {
                        var10_17 = new InlineMetricsProvider[]{infraServiceStatusMetricsProvider, phasedRolloutProvider};
                        v1 = CollectionsKt.listOf((Object[])var10_17);
                    }
                }
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ DataSourceDbDaoCacheWrapper access$getDataSourceDbDao$p(HubTelemetryService $this) {
        return $this.dataSourceDbDao;
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ void access$setDatabaseStatus$cp(boolean bl) {
        databaseStatus = bl;
    }

    public static final /* synthetic */ Object access$getInlineMetricsProviders(HubTelemetryService $this, ClusterType clusterType, Continuation $completion) {
        return $this.getInlineMetricsProviders(clusterType, (Continuation<? super List<? extends MetricsProvider>>)$completion);
    }

    public static final /* synthetic */ ClusterMetadata access$getClusterMetaData$p(HubTelemetryService $this) {
        return $this.clusterMetaData;
    }

    public static final /* synthetic */ MetricsProviderList access$getMetricProviderList$p(HubTelemetryService $this) {
        return $this.metricProviderList;
    }

    public static final /* synthetic */ Object access$getVersion(HubTelemetryService $this, Continuation $completion) {
        return $this.getVersion((Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ boolean access$getMetricStoreStatus$cp() {
        return metricStoreStatus;
    }

    public static final /* synthetic */ boolean access$getDatabaseStatus$cp() {
        return databaseStatus;
    }

    public static final /* synthetic */ boolean access$getConfigStoreStatus$cp() {
        return configStoreStatus;
    }

    public static final /* synthetic */ boolean access$getAccountServiceStatus$cp() {
        return accountServiceStatus;
    }

    public static final /* synthetic */ MetricsAggregator access$getMetricsAggregator$p(HubTelemetryService $this) {
        return $this.metricsAggregator;
    }

    public static final /* synthetic */ void access$setMetricStoreStatus$cp(boolean bl) {
        metricStoreStatus = bl;
    }

    public static final /* synthetic */ TenantAwareConfigAccessor access$getTenantAwareConfigAccessor$p(HubTelemetryService $this) {
        return $this.tenantAwareConfigAccessor;
    }

    public static final /* synthetic */ void access$setConfigStoreStatus$cp(boolean bl) {
        configStoreStatus = bl;
    }

    public static final /* synthetic */ SolutionRolloutPolicy access$getSolutionRolloutPolicy$p(HubTelemetryService $this) {
        return $this.solutionRolloutPolicy;
    }

    public static final /* synthetic */ NativelySupportedDomainsService access$getNativelySupportedDomainsService$p(HubTelemetryService $this) {
        return $this.nativelySupportedDomainsService;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/activeTelemetry/HubTelemetryService$Companion;", "", "()V", "FETCH_LAST_MINS", "", "PAYLOAD_VERSION", "", "SYSTEM", "accountServiceStatus", "", "configStoreStatus", "databaseStatus", "logger", "Lmu/KLogger;", "metricStoreStatus", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ClusterType.values().length];
            try {
                nArray[ClusterType.AWS_EKS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.GCP_GKE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.AWS_APPRUNNER.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

