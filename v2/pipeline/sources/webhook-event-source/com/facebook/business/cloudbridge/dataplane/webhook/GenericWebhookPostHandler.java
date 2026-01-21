/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.capig.common.vertx.ExtractIpAddressKt
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.impl.db.ClusterEncryptionService
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.GenericWebhookManager
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.vos.GenericWebhookConfigVO
 *  com.facebook.business.cloudbridge.pipeline.source.model.WebhookAuthenticationType
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.pipeline.api.PipelineDispatcher
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.http.HttpServerRequest
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.IntProgression
 *  kotlin.ranges.RangesKt
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.webhook;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.capig.common.vertx.ExtractIpAddressKt;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dataplane.webhook.GenericWebhookPostHandler;
import com.facebook.business.cloudbridge.dataplane.webhook.mapper.WebhookPayloadMapper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.db.ClusterEncryptionService;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.GenericWebhookManager;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.vos.GenericWebhookConfigVO;
import com.facebook.business.cloudbridge.pipeline.source.model.WebhookAuthenticationType;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.pipeline.api.PipelineDispatcher;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.http.HttpServerRequest;
import io.vertx.ext.web.RoutingContext;
import java.security.MessageDigest;
import java.util.UUID;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001BO\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0094@\u00a2\u0006\u0002\u0010 J\u0010\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u001aH\u0002J \u0010#\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001aH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/webhook/GenericWebhookPostHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "configFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "dispatcher", "Lcom/facebook/business/pipeline/api/PipelineDispatcher;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "webhookPayloadMapper", "Lcom/facebook/business/cloudbridge/dataplane/webhook/mapper/WebhookPayloadMapper;", "webhookManager", "Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWebhook/GenericWebhookManager;", "encryptionService", "Lcom/facebook/business/cloudbridge/infra/core/impl/db/ClusterEncryptionService;", "(Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/pipeline/api/PipelineDispatcher;Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;Lcom/facebook/business/cloudbridge/dataplane/webhook/mapper/WebhookPayloadMapper;Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWebhook/GenericWebhookManager;Lcom/facebook/business/cloudbridge/infra/core/impl/db/ClusterEncryptionService;)V", "logger", "Lmu/KLogger;", "generateSHA256Signature", "", "payload", "", "secret", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hexStringToByteArray", "s", "reponseWithError", "errorCode", "", "error", "signals.cloudbridge.v2.pipeline.sources.webhook-event-source.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGenericWebhookPostHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericWebhookPostHandler.kt\ncom/facebook/business/cloudbridge/dataplane/webhook/GenericWebhookPostHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,204:1\n1863#2,2:205\n*S KotlinDebug\n*F\n+ 1 GenericWebhookPostHandler.kt\ncom/facebook/business/cloudbridge/dataplane/webhook/GenericWebhookPostHandler\n*L\n153#1:205,2\n*E\n"})
public final class GenericWebhookPostHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    private final AHPConfigFeatures configFeatures;
    @NotNull
    private final PipelineDispatcher dispatcher;
    @NotNull
    private final DataSourceIdHelper dataSourceIdHelper;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final Counters counters;
    @NotNull
    private final WebhookPayloadMapper webhookPayloadMapper;
    @NotNull
    private final GenericWebhookManager webhookManager;
    @NotNull
    private final ClusterEncryptionService encryptionService;
    @NotNull
    private final KLogger logger;

    @Inject
    public GenericWebhookPostHandler(@NotNull AHPConfigFeatures configFeatures, @NotNull PipelineDispatcher dispatcher, @NotNull DataSourceIdHelper dataSourceIdHelper, @NotNull ClusterMetadata clusterMetadata, @NotNull CloudbridgeMetrics metrics, @NotNull Counters counters, @NotNull WebhookPayloadMapper webhookPayloadMapper, @NotNull GenericWebhookManager webhookManager, @NotNull ClusterEncryptionService encryptionService) {
        Intrinsics.checkNotNullParameter((Object)configFeatures, (String)"configFeatures");
        Intrinsics.checkNotNullParameter((Object)dispatcher, (String)"dispatcher");
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        Intrinsics.checkNotNullParameter((Object)webhookPayloadMapper, (String)"webhookPayloadMapper");
        Intrinsics.checkNotNullParameter((Object)webhookManager, (String)"webhookManager");
        Intrinsics.checkNotNullParameter((Object)encryptionService, (String)"encryptionService");
        this.configFeatures = configFeatures;
        this.dispatcher = dispatcher;
        this.dataSourceIdHelper = dataSourceIdHelper;
        this.clusterMetadata = clusterMetadata;
        this.metrics = metrics;
        this.counters = counters;
        this.webhookPayloadMapper = webhookPayloadMapper;
        this.webhookManager = webhookManager;
        this.encryptionService = encryptionService;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        block30: {
            if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
            var17_3 = $completion;
            if ((var17_3.label & -2147483648) != 0) {
                var17_3.label -= -2147483648;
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
                    /* synthetic */ Object result;
                    final /* synthetic */ GenericWebhookPostHandler this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.handleCoro(null, (Continuation<? super Unit>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var18_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"toString(...)");
                    requestId = v0;
                    v1 = ctx.queryParams();
                    v2 = dataSourceId = v1 != null ? v1.get("data_source_id") : null;
                    if (dataSourceId == null) {
                        this.reponseWithError(ctx, HttpResponseStatus.BAD_REQUEST.code(), "data_source_id is required");
                        return Unit.INSTANCE;
                    }
                    $continuation.L$0 = this;
                    $continuation.L$1 = ctx;
                    $continuation.L$2 = requestId;
                    $continuation.L$3 = dataSourceId;
                    $continuation.label = 1;
                    v3 = DataSourceIdHelper.processWithContext$default((DataSourceIdHelper)this.dataSourceIdHelper, (String)dataSourceId, (RoutingContext)ctx, (boolean)false, (Continuation)$continuation, (int)4, null);
                    if (v3 == var18_5) {
                        return var18_5;
                    }
                    ** GOTO lbl36
                }
                case 1: {
                    dataSourceId = (String)$continuation.L$3;
                    requestId = (String)$continuation.L$2;
                    ctx = (RoutingContext)$continuation.L$1;
                    this = (GenericWebhookPostHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl36:
                    // 2 sources

                    if (!((Boolean)v3).booleanValue()) {
                        return Unit.INSTANCE;
                    }
                    $continuation.L$0 = this;
                    $continuation.L$1 = ctx;
                    $continuation.L$2 = requestId;
                    $continuation.L$3 = dataSourceId;
                    $continuation.label = 2;
                    v4 = this.configFeatures.isSGWWebhookSourceEnabled((Continuation)$continuation);
                    if (v4 == var18_5) {
                        return var18_5;
                    }
                    ** GOTO lbl54
                }
                case 2: {
                    dataSourceId = (String)$continuation.L$3;
                    requestId = (String)$continuation.L$2;
                    ctx = (RoutingContext)$continuation.L$1;
                    this = (GenericWebhookPostHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl54:
                    // 2 sources

                    if (!((Boolean)v4).booleanValue()) {
                        this.reponseWithError(ctx, HttpResponseStatus.NOT_FOUND.code(), "Feature not available");
                        return Unit.INSTANCE;
                    }
                    rawPayloadBody = ctx.body().asString();
                    var6_9 = rawPayloadBody;
                    if (var6_9 == null || StringsKt.isBlank((CharSequence)var6_9) != false) {
                        this.reponseWithError(ctx, HttpResponseStatus.BAD_REQUEST.code(), "Request body cannot be empty");
                        return Unit.INSTANCE;
                    }
                    $continuation.L$0 = this;
                    $continuation.L$1 = ctx;
                    $continuation.L$2 = requestId;
                    $continuation.L$3 = dataSourceId;
                    $continuation.L$4 = rawPayloadBody;
                    $continuation.label = 3;
                    v5 = this.dataSourceIdHelper.getTenantId(dataSourceId, (Continuation)$continuation);
                    if (v5 == var18_5) {
                        return var18_5;
                    }
                    ** GOTO lbl80
                }
                case 3: {
                    rawPayloadBody = (String)$continuation.L$4;
                    dataSourceId = (String)$continuation.L$3;
                    requestId = (String)$continuation.L$2;
                    ctx = (RoutingContext)$continuation.L$1;
                    this = (GenericWebhookPostHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
lbl80:
                    // 2 sources

                    Intrinsics.checkNotNull((Object)v5);
                    tenantId = (String)v5;
                    $continuation.L$0 = this;
                    $continuation.L$1 = ctx;
                    $continuation.L$2 = requestId;
                    $continuation.L$3 = dataSourceId;
                    $continuation.L$4 = rawPayloadBody;
                    $continuation.L$5 = tenantId;
                    $continuation.label = 4;
                    v6 = this.webhookManager.fetchWebhookConfig(tenantId, dataSourceId, (Continuation)$continuation);
                    if (v6 == var18_5) {
                        return var18_5;
                    }
                    ** GOTO lbl102
                }
                case 4: {
                    tenantId = (String)$continuation.L$5;
                    rawPayloadBody = (String)$continuation.L$4;
                    dataSourceId = (String)$continuation.L$3;
                    requestId = (String)$continuation.L$2;
                    ctx = (RoutingContext)$continuation.L$1;
                    this = (GenericWebhookPostHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v6 = $result;
lbl102:
                    // 2 sources

                    v7 = webhookConfig = (GenericWebhookConfigVO)v6;
                    if ((v7 != null ? v7.getAuthenticationType() : null) != WebhookAuthenticationType.API_KEY) break block30;
                    v8 = apiKeyAuth = webhookConfig.getApiKeyAuth();
                    if ((v8 != null ? v8.getHeaderName() : null) == null || apiKeyAuth.getHeaderValue() == null) break;
                    signatureHeaderName = apiKeyAuth.getHeaderName();
                    encryptedSecret = apiKeyAuth.getHeaderValue();
                    payloadSignature = ctx.request().getHeader(signatureHeaderName);
                    if (payloadSignature == null) {
                        this.reponseWithError(ctx, HttpResponseStatus.UNAUTHORIZED.code(), "Missing required signature header: " + signatureHeaderName);
                        return Unit.INSTANCE;
                    }
                    if (encryptedSecret == null) {
                        this.logger.error((Function0)new Function0<Object>(dataSourceId){
                            final /* synthetic */ String $dataSourceId;
                            {
                                this.$dataSourceId = $dataSourceId;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Webhook configured for signature auth but secret is null for dataSourceId: " + this.$dataSourceId;
                            }
                        });
                        this.reponseWithError(ctx, HttpResponseStatus.INTERNAL_SERVER_ERROR.code(), "Webhook authentication configuration is incomplete");
                        return Unit.INSTANCE;
                    }
                    $continuation.L$0 = this;
                    $continuation.L$1 = ctx;
                    $continuation.L$2 = requestId;
                    $continuation.L$3 = dataSourceId;
                    $continuation.L$4 = rawPayloadBody;
                    $continuation.L$5 = tenantId;
                    $continuation.L$6 = webhookConfig;
                    $continuation.L$7 = payloadSignature;
                    $continuation.label = 5;
                    v9 = this.encryptionService.decrypt(encryptedSecret, (Continuation)$continuation);
                    if (v9 == var18_5) {
                        return var18_5;
                    }
                    ** GOTO lbl140
                }
                case 5: {
                    payloadSignature = (String)$continuation.L$7;
                    webhookConfig = (GenericWebhookConfigVO)$continuation.L$6;
                    tenantId = (String)$continuation.L$5;
                    rawPayloadBody = (String)$continuation.L$4;
                    dataSourceId = (String)$continuation.L$3;
                    requestId = (String)$continuation.L$2;
                    ctx = (RoutingContext)$continuation.L$1;
                    this = (GenericWebhookPostHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v9 = $result;
lbl140:
                    // 2 sources

                    decryptedSecret = (String)v9;
                    Intrinsics.checkNotNull((Object)rawPayloadBody);
                    expectedSignature = this.generateSHA256Signature(rawPayloadBody, decryptedSecret);
                    Intrinsics.checkNotNull((Object)payloadSignature);
                    v10 = receivedSignatureHex = StringsKt.startsWith$default((String)payloadSignature, (String)"sha256=", (boolean)false, (int)2, null) != false ? this.hexStringToByteArray(StringsKt.replace$default((String)payloadSignature, (String)"sha256=", (String)"", (boolean)false, (int)4, null)) : this.hexStringToByteArray(payloadSignature);
                    if (!MessageDigest.isEqual(receivedSignatureHex, expectedSignature)) {
                        this.reponseWithError(ctx, HttpResponseStatus.UNAUTHORIZED.code(), "Invalid webhook signature");
                        return Unit.INSTANCE;
                    }
                    break block30;
                }
            }
            this.logger.error((Function0)new Function0<Object>(dataSourceId){
                final /* synthetic */ String $dataSourceId;
                {
                    this.$dataSourceId = $dataSourceId;
                    super(0);
                }

                public final Object invoke() {
                    return "Webhook configured for signature auth but missing header name or secret for dataSourceId: " + this.$dataSourceId;
                }
            });
            this.reponseWithError(ctx, HttpResponseStatus.INTERNAL_SERVER_ERROR.code(), "Webhook authentication configuration is incomplete");
            return Unit.INSTANCE;
        }
        v11 = webhookConfig;
        template = v11 != null ? v11.getTemplate() : null;
        Intrinsics.checkNotNull((Object)rawPayloadBody);
        serverSideEvents = this.webhookPayloadMapper.mapToServerSideEvents(rawPayloadBody, template);
        if (!this.webhookPayloadMapper.validateEvents(serverSideEvents)) {
            this.reponseWithError(ctx, HttpResponseStatus.BAD_REQUEST.code(), "Invalid events: missing required fields or empty event list");
            return Unit.INSTANCE;
        }
        $this$forEach$iv = serverSideEvents;
        $i$f$forEach = false;
        for (T element$iv : $this$forEach$iv) {
            event = (ServerSideEvent)element$iv;
            $i$a$-forEach-GenericWebhookPostHandler$handleCoro$4 = false;
            v12 = event.getEventName();
            if (v12 == null) {
                v12 = "unknown";
            }
            this.counters.incWebhookEventReceived(dataSourceId, v12);
        }
        v13 = ctx.request();
        Intrinsics.checkNotNullExpressionValue((Object)v13, (String)"request(...)");
        var11_17 = ExtractIpAddressKt.extractIpAddress((HttpServerRequest)v13);
        var12_18 = ctx.request().getHeader("User-Agent");
        v14 = (Long)ctx.get("eventProcessingStartTime");
        var13_20 = v14 != null ? v14.longValue() : this.metrics.start().getValue();
        var15_23 = this.clusterMetadata.getInstanceId();
        requestVO = new PipelineDataRequestVO((String)var3_6, dataSourceId, tenantId, var11_17, var12_18, serverSideEvents, "WEBHOOK", var13_20, var15_23, null, null, null, 3584, null);
        $continuation.L$0 = this;
        $continuation.L$1 = ctx;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.L$6 = null;
        $continuation.L$7 = null;
        $continuation.label = 6;
        v15 = this.dispatcher.dispatch(requestVO, (Continuation)$continuation);
        ** if (v15 != var18_5) goto lbl193
lbl192:
        // 1 sources

        return var18_5;
lbl193:
        // 1 sources

        ** GOTO lbl201
        {
            case 6: {
                ctx = (RoutingContext)$continuation.L$1;
                this = (GenericWebhookPostHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v15 = $result;
lbl201:
                    // 2 sources

                    ctx.response().setStatusCode(HttpResponseStatus.OK.code()).end();
                }
                catch (Exception e) {
                    this.logger.error((Throwable)e, (Function0)new Function0<Object>(e){
                        final /* synthetic */ Exception $e;
                        {
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Error processing webhook events: " + this.$e.getMessage();
                        }
                    });
                    v16 = HttpResponseStatus.INTERNAL_SERVER_ERROR.code();
                    v17 = e.getMessage();
                    Intrinsics.checkNotNull((Object)v17);
                    this.reponseWithError(ctx, v16, v17);
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final byte[] generateSHA256Signature(String payload, String secret) {
        byte[] byArray;
        Mac hmacSHA256 = Mac.getInstance("HmacSHA256");
        String string = secret;
        if (string != null) {
            String string2 = string;
            byte[] byArray2 = string2.getBytes(Charsets.UTF_8);
            byArray = byArray2;
            Intrinsics.checkNotNullExpressionValue((Object)byArray2, (String)"getBytes(...)");
        } else {
            byArray = null;
        }
        SecretKeySpec secretKey = new SecretKeySpec(byArray, "HmacSHA256");
        hmacSHA256.init(secretKey);
        String string3 = payload;
        byte[] byArray3 = string3.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue((Object)byArray3, (String)"getBytes(...)");
        byte[] byArray4 = hmacSHA256.doFinal(byArray3);
        Intrinsics.checkNotNullExpressionValue((Object)byArray4, (String)"doFinal(...)");
        return byArray4;
    }

    private final byte[] hexStringToByteArray(String s) {
        int len = s.length();
        byte[] data = new byte[len / 2];
        IntProgression intProgression = RangesKt.step((IntProgression)((IntProgression)RangesKt.until((int)0, (int)len)), (int)2);
        int i = intProgression.getFirst();
        int n = intProgression.getLast();
        int n2 = intProgression.getStep();
        if (n2 > 0 && i <= n || n2 < 0 && n <= i) {
            while (true) {
                data[i / 2] = (byte)((Character.digit(s.charAt(i), 16) << 4) + Character.digit(s.charAt(i + 1), 16));
                if (i == n) break;
                i += n2;
            }
        }
        return data;
    }

    private final void reponseWithError(RoutingContext ctx, int errorCode, String error) {
        ctx.response().setStatusCode(errorCode).putHeader("Content-Type", "application/json").end("{\"error\": \"" + error + "\"}");
    }
}

