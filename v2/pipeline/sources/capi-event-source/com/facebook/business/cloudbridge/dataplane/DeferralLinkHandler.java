/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.capig.common.vertx.ExtractIpAddressKt
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.meta.business.cloudbridge.util.PipelineUtilsKt
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.http.HttpServerRequest
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.client.HttpRequest
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.capig.common.vertx.ExtractIpAddressKt;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dataplane.DeferralLinkHandler;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.meta.business.cloudbridge.util.PipelineUtilsKt;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.http.HttpServerRequest;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.client.HttpRequest;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0094@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/DeferralLinkHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "(Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;Lio/vertx/ext/web/client/WebClient;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDeferralLinkHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeferralLinkHandler.kt\ncom/facebook/business/cloudbridge/dataplane/DeferralLinkHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,154:1\n295#2,2:155\n1#3:157\n*S KotlinDebug\n*F\n+ 1 DeferralLinkHandler.kt\ncom/facebook/business/cloudbridge/dataplane/DeferralLinkHandler\n*L\n103#1:155,2\n*E\n"})
public final class DeferralLinkHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final DataSourceDbDao dataSourceDbDao;
    @NotNull
    private final PipelineDbDao pipelineDbDao;
    @NotNull
    private final DataDestinationDbDao dataDestinationDbDao;
    @NotNull
    private final WebClient webClient;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public DeferralLinkHandler(@NotNull DataSourceDbDao dataSourceDbDao, @NotNull PipelineDbDao pipelineDbDao, @NotNull DataDestinationDbDao dataDestinationDbDao, @NotNull WebClient webClient) {
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)dataDestinationDbDao, (String)"dataDestinationDbDao");
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        this.dataSourceDbDao = dataSourceDbDao;
        this.pipelineDbDao = pipelineDbDao;
        this.dataDestinationDbDao = dataDestinationDbDao;
        this.webClient = webClient;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var20_3 = $completion;
        if ((var20_3.label & -2147483648) != 0) {
            var20_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ DeferralLinkHandler this$0;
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
        var21_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (ctx.response().ended()) {
                    return Unit.INSTANCE;
                }
                ctx.response().putHeader("Content-Type", "application/json");
                params = ctx.queryParams();
                clientIp = new Ref.ObjectRef();
                clientIp.element = params.get("client_ip");
                if (clientIp.element == null || ((String)clientIp.element).length() == 0) {
                    v0 = ctx.request();
                    Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"request(...)");
                    clientIp.element = ExtractIpAddressKt.extractIpAddress((HttpServerRequest)v0);
                }
                sgwDataSourceId = params.get("data_source_id");
                DeferralLinkHandler.logger.debug((Function0)new Function0<Object>((Ref.ObjectRef<String>)clientIp, sgwDataSourceId){
                    final /* synthetic */ Ref.ObjectRef<String> $clientIp;
                    final /* synthetic */ String $sgwDataSourceId;
                    {
                        this.$clientIp = $clientIp;
                        this.$sgwDataSourceId = $sgwDataSourceId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Deferral Link Post Request Received, params: client_ip: " + this.$clientIp.element + ", data_source_id: " + this.$sgwDataSourceId;
                    }
                });
                if (clientIp.element == null) {
                    throw new Exception("Unable to extract IP address.");
                }
                if (sgwDataSourceId == null) {
                    throw new Exception("Datasource Id parameter is missing.");
                }
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = clientIp;
                $continuation.L$3 = sgwDataSourceId;
                $continuation.label = 1;
                v1 = this.dataSourceDbDao.getTenantId(sgwDataSourceId, (Continuation)$continuation);
                ** if (v1 != var21_5) goto lbl39
lbl38:
                // 1 sources

                return var21_5;
lbl39:
                // 1 sources

                ** GOTO lbl49
            }
            case 1: {
                sgwDataSourceId = (String)$continuation.L$3;
                clientIp = (Ref.ObjectRef)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (DeferralLinkHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl49:
                // 2 sources

                if ((tenantId = (String)v1) == null) {
                    DeferralLinkHandler.logger.debug((Function0)handleCoro.3.INSTANCE);
                    throw new Exception("No tenant is associated with this datasource id.");
                }
                Intrinsics.checkNotNull((Object)sgwDataSourceId);
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = clientIp;
                $continuation.L$3 = sgwDataSourceId;
                $continuation.L$4 = tenantId;
                $continuation.label = 2;
                v2 = this.dataSourceDbDao.getById(tenantId, sgwDataSourceId, (Continuation)$continuation);
                ** if (v2 != var21_5) goto lbl62
lbl61:
                // 1 sources

                return var21_5;
lbl62:
                // 1 sources

                ** GOTO lbl73
            }
            case 2: {
                tenantId = (String)$continuation.L$4;
                sgwDataSourceId = (String)$continuation.L$3;
                clientIp = (Ref.ObjectRef)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (DeferralLinkHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl73:
                // 2 sources

                v3 = dataSource = (DataSourceConfig)v2;
                if (!Intrinsics.areEqual((Object)(v3 != null ? v3.getType() : null), (Object)DataSourceType.ADVERTISER_HOSTED_SDK.toString())) {
                    DeferralLinkHandler.logger.debug((Function0)handleCoro.4.INSTANCE);
                    throw new Exception("Data Source must be of SDK type.");
                }
                Intrinsics.checkNotNull((Object)sgwDataSourceId);
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = clientIp;
                $continuation.L$3 = tenantId;
                $continuation.L$4 = null;
                $continuation.label = 3;
                v4 = this.pipelineDbDao.getPipelineIdsForDataSource(tenantId, sgwDataSourceId, (Continuation)$continuation);
                ** if (v4 != var21_5) goto lbl87
lbl86:
                // 1 sources

                return var21_5;
lbl87:
                // 1 sources

                ** GOTO lbl97
            }
            case 3: {
                tenantId = (String)$continuation.L$3;
                clientIp = (Ref.ObjectRef)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (DeferralLinkHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl97:
                // 2 sources

                pipelineId = (String)CollectionsKt.first((List)((List)v4));
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = clientIp;
                $continuation.L$3 = tenantId;
                $continuation.label = 4;
                v5 = this.pipelineDbDao.getById(tenantId, pipelineId, (Continuation)$continuation);
                ** if (v5 != var21_5) goto lbl106
lbl105:
                // 1 sources

                return var21_5;
lbl106:
                // 1 sources

                ** GOTO lbl116
            }
            case 4: {
                tenantId = (String)$continuation.L$3;
                clientIp = (Ref.ObjectRef)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (DeferralLinkHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl116:
                // 2 sources

                if ((pipelineConfig = (PipelineConfig)v5) == null || (var11_14 = pipelineConfig.getDestinationConfig()) == null) ** GOTO lbl-1000
                $this$firstOrNull$iv = var11_14;
                $i$f$firstOrNull = false;
                var15_19 = $this$firstOrNull$iv.iterator();
                while (var15_19.hasNext()) {
                    element$iv = var15_19.next();
                    it = (DestinationConfig)element$iv;
                    $i$a$-firstOrNull-DeferralLinkHandler$handleCoro$metaConfig$1 = false;
                    if (!Intrinsics.areEqual((Object)it.getType(), (Object)DataDestinationType.META_CONVERSIONS_API.toString())) continue;
                    v6 = element$iv;
                    ** GOTO lbl128
                }
                v6 = null;
lbl128:
                // 2 sources

                var12_25 = v6;
                if (var12_25 == null) ** GOTO lbl-1000
                it = var12_25;
                $i$a$-let-DeferralLinkHandler$handleCoro$metaConfig$2 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = clientIp;
                $continuation.L$3 = null;
                $continuation.label = 5;
                v7 = this.dataDestinationDbDao.getById(tenantId, it.getId(), (Continuation)$continuation);
                ** if (v7 != var21_5) goto lbl140
lbl139:
                // 1 sources

                return var21_5;
lbl140:
                // 1 sources

                ** GOTO lbl151
            }
            case 5: {
                $i$a$-let-DeferralLinkHandler$handleCoro$metaConfig$2 = false;
                clientIp = (Ref.ObjectRef)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (DeferralLinkHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl151:
                // 2 sources

                $this$firstOrNull$iv = (DataDestinationConfig)v7;
                if ($this$firstOrNull$iv != null && ($i$f$firstOrNull = $this$firstOrNull$iv.getCustomConfigs()) != null) {
                    v8 = (MetaCAPIConfig)ConversionKt.readConfig((Map)$i$f$firstOrNull, (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                } else lbl-1000:
                // 3 sources

                {
                    v8 = metaConfig = null;
                }
                if (metaConfig == null) {
                    throw new Exception("The pipeline associted with this datasource id has no Meta destination.");
                }
                accessToken = metaConfig.getAccessToken();
                dataSetId = metaConfig.getDestinationId();
                url = "https://graph.facebook.com/v21.0/533664028219413/sgw_install_deferral_link?dataset_id=" + dataSetId + "&access_token=" + accessToken + "&client_ip=" + clientIp.element;
                graphApiRequest = this.webClient.getAbs(url);
                $continuation.L$0 = ctx;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 6;
                v9 = PipelineUtilsKt.requestWithRetry((int)1, (Function1)handleCoro.response.1.INSTANCE, (long)1000L, (Function0)handleCoro.response.2.INSTANCE, (Function0)((Function0)new Function0<Future<HttpResponse<Buffer>>>((HttpRequest<Buffer>)graphApiRequest){
                    final /* synthetic */ HttpRequest<Buffer> $graphApiRequest;
                    {
                        this.$graphApiRequest = $graphApiRequest;
                        super(0);
                    }

                    public final Future<HttpResponse<Buffer>> invoke() {
                        Future future = this.$graphApiRequest.send();
                        Intrinsics.checkNotNullExpressionValue((Object)future, (String)"send(...)");
                        return future;
                    }
                }), (Continuation)$continuation);
                ** if (v9 != var21_5) goto lbl170
lbl169:
                // 1 sources

                return var21_5;
lbl170:
                // 1 sources

                ** GOTO lbl177
            }
            case 6: {
                ctx = (RoutingContext)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v9 = $result;
lbl177:
                    // 2 sources

                    response = (HttpResponse)v9;
                    DeferralLinkHandler.logger.debug((Function0)new Function0<Object>((HttpResponse<Buffer>)response){
                        final /* synthetic */ HttpResponse<Buffer> $response;
                        {
                            this.$response = $response;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Deferral Link request sent, response code: " + this.$response.statusCode();
                        }
                    });
                    responseBody = (Buffer)response.body();
                    ctx.response().setStatusCode(HttpResponseStatus.OK.code()).end(responseBody.toString());
                }
                catch (Exception e) {
                    DeferralLinkHandler.logger.error("Deferral link request returns an error:", (Throwable)e);
                    ctx.response().setStatusCode(HttpResponseStatus.INTERNAL_SERVER_ERROR.code()).end(JsonObject.of((String)"error", (Object)MapsKt.mapOf((Pair)TuplesKt.to((Object)"message", (Object)e.getMessage()))).toString());
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/DeferralLinkHandler$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

