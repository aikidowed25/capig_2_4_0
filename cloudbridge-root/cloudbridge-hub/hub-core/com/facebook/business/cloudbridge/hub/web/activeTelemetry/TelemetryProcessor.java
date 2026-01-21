/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.web.activeTelemetry.CapigTelemetryService
 *  com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.producer.telemetry.ProducerTelemetryService
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
 *  com.facebook.business.cloudbridge.telemetry.InfraEvent
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.TimeoutKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.activeTelemetry;

import com.facebook.business.cloudbridge.capig.controlplane.web.activeTelemetry.CapigTelemetryService;
import com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.hub.web.activeTelemetry.HubTelemetryService;
import com.facebook.business.cloudbridge.hub.web.activeTelemetry.TelemetryProcessor;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.producer.telemetry.ProducerTelemetryService;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import com.facebook.business.cloudbridge.telemetry.InfraEvent;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import io.vertx.core.json.JsonObject;
import java.time.Clock;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 !2\u00020\u0001:\u0001!BW\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\u0002\u0010\u0016J\u000e\u0010\u001b\u001a\u00020\u001cH\u0082@\u00a2\u0006\u0002\u0010\u001dJ\u000e\u0010\u001e\u001a\u00020\u001cH\u0082@\u00a2\u0006\u0002\u0010\u001dJ\u000e\u0010\u001f\u001a\u00020\u001cH\u0082@\u00a2\u0006\u0002\u0010\u001dJ\u000e\u0010 \u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010\u001dR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/hub/web/activeTelemetry/TelemetryProcessor;", "", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "telemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "hubTelemetryService", "Lcom/facebook/business/cloudbridge/hub/web/activeTelemetry/HubTelemetryService;", "capigTelemetryService", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/activeTelemetry/CapigTelemetryService;", "producerTelemetryService", "Lcom/facebook/business/cloudbridge/producer/telemetry/ProducerTelemetryService;", "telemetryLogger", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/telemetry/web/TelemetryPublisher;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/hub/web/activeTelemetry/HubTelemetryService;Lcom/facebook/business/cloudbridge/capig/controlplane/web/activeTelemetry/CapigTelemetryService;Lcom/facebook/business/cloudbridge/producer/telemetry/ProducerTelemetryService;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;)V", "queryTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "responseTracker", "tenantsTracker", "publishCapigTelemetry", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publishHubTelemetry", "publishProducerTelemetry", "publishTelemetry", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTelemetryProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryProcessor.kt\ncom/facebook/business/cloudbridge/hub/web/activeTelemetry/TelemetryProcessor\n+ 2 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n59#2,2:143\n61#2:148\n62#2,2:150\n66#2:153\n59#2,2:154\n61#2:159\n62#2,2:161\n66#2:164\n55#3,3:145\n59#3:152\n55#3,3:156\n59#3:163\n1#4:149\n1#4:160\n*S KotlinDebug\n*F\n+ 1 TelemetryProcessor.kt\ncom/facebook/business/cloudbridge/hub/web/activeTelemetry/TelemetryProcessor\n*L\n95#1:143,2\n95#1:148\n95#1:150,2\n95#1:153\n124#1:154,2\n124#1:159\n124#1:161,2\n124#1:164\n95#1:145,3\n95#1:152\n124#1:156,3\n124#1:163\n95#1:149\n124#1:160\n*E\n"})
public final class TelemetryProcessor {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final TelemetryPublisher telemetryPublisher;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final HubTelemetryService hubTelemetryService;
    @NotNull
    private final CapigTelemetryService capigTelemetryService;
    @NotNull
    private final ProducerTelemetryService producerTelemetryService;
    @NotNull
    private final InfraTelemetryPublisher telemetryLogger;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final CloudbridgeMetricsTracker queryTracker;
    @NotNull
    private final CloudbridgeMetricsTracker responseTracker;
    @NotNull
    private final CloudbridgeMetricsTracker tenantsTracker;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    public static final long TELEMETRY_TIMEOUT_MS = 300000L;

    @Inject
    public TelemetryProcessor(@NotNull ConfigAccessor configAccessor, @NotNull TelemetryPublisher telemetryPublisher, @NotNull TenantDbDao tenantDbDao, @NotNull HubTelemetryService hubTelemetryService, @NotNull CapigTelemetryService capigTelemetryService, @NotNull ProducerTelemetryService producerTelemetryService, @NotNull InfraTelemetryPublisher telemetryLogger, @NotNull CloudBridgeScopes scopes, @NotNull ClusterMetadata clusterMetadata, @NotNull CloudbridgeMetrics metrics) {
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)telemetryPublisher, (String)"telemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)hubTelemetryService, (String)"hubTelemetryService");
        Intrinsics.checkNotNullParameter((Object)capigTelemetryService, (String)"capigTelemetryService");
        Intrinsics.checkNotNullParameter((Object)producerTelemetryService, (String)"producerTelemetryService");
        Intrinsics.checkNotNullParameter((Object)telemetryLogger, (String)"telemetryLogger");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        this.configAccessor = configAccessor;
        this.telemetryPublisher = telemetryPublisher;
        this.tenantDbDao = tenantDbDao;
        this.hubTelemetryService = hubTelemetryService;
        this.capigTelemetryService = capigTelemetryService;
        this.producerTelemetryService = producerTelemetryService;
        this.telemetryLogger = telemetryLogger;
        this.scopes = scopes;
        this.clusterMetadata = clusterMetadata;
        this.queryTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"capig_telemetry_query", (boolean)false, (int)2, null);
        this.responseTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"capig_telemetry_response", (boolean)false, (int)2, null);
        this.tenantsTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)metrics, (String)"capig_telemetry_tenants", (boolean)false, (int)2, null);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object publishTelemetry(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof publishTelemetry.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ TelemetryProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.publishTelemetry((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (TelemetryProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (((SolutionsHubConfig)v0).getShouldUseActiveTelemetry()) {
                    v1 = this.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getSimpleName(...)");
                    BuildersKt.launch$default((CoroutineScope)this.scopes.newScope(v1), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
                        int label;
                        final /* synthetic */ TelemetryProcessor this$0;
                        {
                            this.this$0 = $receiver;
                            super(2, $completion);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object var1_1) {
                            var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)var1_1);
                                    this.label = 1;
                                    v0 = TelemetryProcessor.access$publishHubTelemetry(this.this$0, (Continuation)this);
                                    if (v0 == var2_2) {
                                        return var2_2;
                                    }
                                    ** GOTO lbl13
                                }
                                case 1: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = $result;
lbl13:
                                    // 2 sources

                                    this.label = 2;
                                    v1 = TelemetryProcessor.access$publishCapigTelemetry(this.this$0, (Continuation)this);
                                    if (v1 == var2_2) {
                                        return var2_2;
                                    }
                                    ** GOTO lbl21
                                }
                                case 2: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v1 = $result;
lbl21:
                                    // 2 sources

                                    if (TelemetryProcessor.access$getClusterMetadata$p(this.this$0).isQueueEnabled()) {
                                        this.label = 3;
                                        v2 = TelemetryProcessor.access$publishProducerTelemetry(this.this$0, (Continuation)this);
                                        if (v2 == var2_2) {
                                            return var2_2;
                                        }
                                    }
                                    ** GOTO lbl30
                                }
                                case 3: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v2 = $result;
lbl30:
                                    // 2 sources

                                    return Unit.INSTANCE;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                            return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }), (int)3, null);
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object publishHubTelemetry(Continuation<? super Unit> $completion) {
        if (!($completion instanceof publishHubTelemetry.1)) ** GOTO lbl-1000
        var11_2 = $completion;
        if ((var11_2.label & -2147483648) != 0) {
            var11_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ TelemetryProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TelemetryProcessor.access$publishHubTelemetry(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var12_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                TelemetryProcessor.logger.info((Function0)publishHubTelemetry.2.INSTANCE);
                var2_5 = this;
                $this$publishHubTelemetry_u24lambda_u240 = var2_5;
                $i$a$-runCatching-TelemetryProcessor$publishHubTelemetry$3 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = $this$publishHubTelemetry_u24lambda_u240;
                $continuation.label = 1;
                v0 = TimeoutKt.withTimeout((long)300000L, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super JsonObject>, Object>($this$publishHubTelemetry_u24lambda_u240, null){
                    int label;
                    final /* synthetic */ TelemetryProcessor $this_runCatching;
                    {
                        this.$this_runCatching = $receiver;
                        super(2, $completion);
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
                                v0 = TelemetryProcessor.access$getTenantDbDao$p(this.$this_runCatching).getAllTenantIds((Continuation)this);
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

                                tenantIds = (List)v0;
                                this.label = 2;
                                v1 = TelemetryProcessor.access$getHubTelemetryService$p(this.$this_runCatching).getMessage(tenantIds, (Continuation<? super TelemetryMessage<JsonObject>>)((Continuation)this));
                                if (v1 == var3_2) {
                                    return var3_2;
                                }
                                ** GOTO lbl22
                            }
                            case 2: {
                                ResultKt.throwOnFailure((Object)$result);
                                v1 = $result;
lbl22:
                                // 2 sources

                                return JsonObject.mapFrom((Object)v1);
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
                }), (Continuation)$continuation);
                ** if (v0 != var12_4) goto lbl25
lbl24:
                // 1 sources

                return var12_4;
lbl25:
                // 1 sources

                ** GOTO lbl34
            }
            case 1: {
                $i$a$-runCatching-TelemetryProcessor$publishHubTelemetry$3 = false;
                $this$publishHubTelemetry_u24lambda_u240 = (TelemetryProcessor)$continuation.L$1;
                this = (TelemetryProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl34:
                // 2 sources

                payload = (JsonObject)v0;
                v1 = $this$publishHubTelemetry_u24lambda_u240.telemetryPublisher;
                Intrinsics.checkNotNull((Object)payload);
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v2 = v1.publishTelemetryData(payload, (Continuation)$continuation);
                ** if (v2 != var12_4) goto lbl43
lbl42:
                // 1 sources

                return var12_4;
lbl43:
                // 1 sources

                ** GOTO lbl51
            }
            case 2: {
                $i$a$-runCatching-TelemetryProcessor$publishHubTelemetry$3 = false;
                this = (TelemetryProcessor)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl51:
                    // 2 sources

                    var3_7 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)((Boolean)v2)));
                }
                catch (Throwable $i$a$-runCatching-TelemetryProcessor$publishHubTelemetry$3) {
                    var3_7 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-TelemetryProcessor$publishHubTelemetry$3));
                }
                var2_5 = var3_7;
                v3 = Result.exceptionOrNull-impl((Object)var2_5);
                if (v3 == null) break;
                e = var3_7 = v3;
                $i$a$-onFailure-TelemetryProcessor$publishHubTelemetry$4 = false;
                $this$publishHubTelemetry_u24lambda_u242_u24lambda_u241 = this;
                $i$a$-run-TelemetryProcessor$publishHubTelemetry$4$1 = false;
                errorMessage = "Failed to get telemetry metrics data";
                TelemetryProcessor.logger.error((Throwable)e, (Function0)new Function0<Object>(errorMessage){
                    final /* synthetic */ String $errorMessage;
                    {
                        this.$errorMessage = $errorMessage;
                        super(0);
                    }

                    public final Object invoke() {
                        return this.$errorMessage;
                    }
                });
                sessionId = String.valueOf(Clock.systemUTC().millis());
                $continuation.L$0 = var2_5;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v4 = $this$publishHubTelemetry_u24lambda_u242_u24lambda_u241.telemetryLogger.log(new InfraEvent(sessionId, "sendTelemetry", "failed", "Error message: " + e.getMessage()), (Continuation)$continuation);
                if (v4 == var12_4) {
                    return var12_4;
                }
                break;
            }
            case 3: {
                $i$a$-onFailure-TelemetryProcessor$publishHubTelemetry$4 = false;
                $i$a$-run-TelemetryProcessor$publishHubTelemetry$4$1 = false;
                var2_6 = $continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
                break;
            }
        }
        TelemetryProcessor.logger.info((Function0)publishHubTelemetry.5.INSTANCE);
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    private final Object publishCapigTelemetry(Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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
     * Exception decompiling
     */
    private final Object publishProducerTelemetry(Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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

    public static final /* synthetic */ Object access$publishHubTelemetry(TelemetryProcessor $this, Continuation $completion) {
        return $this.publishHubTelemetry((Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$publishCapigTelemetry(TelemetryProcessor $this, Continuation $completion) {
        return $this.publishCapigTelemetry((Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ ClusterMetadata access$getClusterMetadata$p(TelemetryProcessor $this) {
        return $this.clusterMetadata;
    }

    public static final /* synthetic */ Object access$publishProducerTelemetry(TelemetryProcessor $this, Continuation $completion) {
        return $this.publishProducerTelemetry((Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ TenantDbDao access$getTenantDbDao$p(TelemetryProcessor $this) {
        return $this.tenantDbDao;
    }

    public static final /* synthetic */ HubTelemetryService access$getHubTelemetryService$p(TelemetryProcessor $this) {
        return $this.hubTelemetryService;
    }

    public static final /* synthetic */ CloudbridgeMetricsTracker access$getTenantsTracker$p(TelemetryProcessor $this) {
        return $this.tenantsTracker;
    }

    public static final /* synthetic */ CloudbridgeMetricsTracker access$getQueryTracker$p(TelemetryProcessor $this) {
        return $this.queryTracker;
    }

    public static final /* synthetic */ CapigTelemetryService access$getCapigTelemetryService$p(TelemetryProcessor $this) {
        return $this.capigTelemetryService;
    }

    public static final /* synthetic */ ProducerTelemetryService access$getProducerTelemetryService$p(TelemetryProcessor $this) {
        return $this.producerTelemetryService;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/activeTelemetry/TelemetryProcessor$Companion;", "", "()V", "TELEMETRY_TIMEOUT_MS", "", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final KLogger getLogger() {
            return logger;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

