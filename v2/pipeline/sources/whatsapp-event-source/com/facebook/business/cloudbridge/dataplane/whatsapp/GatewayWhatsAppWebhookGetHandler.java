/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.vos.GatewayWhatsAppConfigVO
 *  com.facebook.business.cloudbridge.pipeline.source.model.WhatsAppConfig
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.whatsapp;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dataplane.whatsapp.GatewayWhatsAppWebhookGetHandler;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.vos.GatewayWhatsAppConfigVO;
import com.facebook.business.cloudbridge.pipeline.source.model.WhatsAppConfig;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.ext.web.RoutingContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0094@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/whatsapp/GatewayWhatsAppWebhookGetHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "(Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.whatsapp-event-source.jar-java17"})
public final class GatewayWhatsAppWebhookGetHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final DataSourceDbDaoCacheWrapper dataSourceDbDao;
    @NotNull
    private final DataSourceIdHelper dataSourceIdHelper;
    @NotNull
    private static ObjectMapper objectMapper = new ObjectMapper();

    @Inject
    public GatewayWhatsAppWebhookGetHandler(@NotNull DataSourceDbDaoCacheWrapper dataSourceDbDao, @NotNull DataSourceIdHelper dataSourceIdHelper) {
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        this.dataSourceDbDao = dataSourceDbDao;
        this.dataSourceIdHelper = dataSourceIdHelper;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var11_3 = $completion;
        if ((var11_3.label & -2147483648) != 0) {
            var11_3.label -= -2147483648;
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
                final /* synthetic */ GatewayWhatsAppWebhookGetHandler this$0;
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
        var12_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = ctx.queryParams();
                dataSourceId = v0 != null ? v0.get("data_source_id") : null;
                v1 = ctx.queryParams();
                verifyToken = v1 != null ? v1.get("hub.verify_token") : null;
                v2 = ctx.queryParams();
                v3 = challenge = v2 != null ? v2.get("hub.challenge") : null;
                if (dataSourceId == null || verifyToken == null || challenge == null) {
                    ctx.response().setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end();
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = dataSourceId;
                $continuation.L$3 = verifyToken;
                $continuation.L$4 = challenge;
                $continuation.label = 1;
                v4 = this.dataSourceIdHelper.getTenantId(dataSourceId, (Continuation)$continuation);
                if (v4 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl40
            }
            case 1: {
                challenge = (String)$continuation.L$4;
                verifyToken = (String)$continuation.L$3;
                dataSourceId = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (GatewayWhatsAppWebhookGetHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl40:
                // 2 sources

                Intrinsics.checkNotNull((Object)v4);
                tenantId = (String)v4;
                $continuation.L$0 = ctx;
                $continuation.L$1 = dataSourceId;
                $continuation.L$2 = verifyToken;
                $continuation.L$3 = challenge;
                $continuation.L$4 = null;
                $continuation.label = 2;
                v5 = this.dataSourceDbDao.getById(tenantId, dataSourceId, (Continuation)$continuation);
                if (v5 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl59
            }
            case 2: {
                challenge = (String)$continuation.L$3;
                verifyToken = (String)$continuation.L$2;
                dataSourceId = (String)$continuation.L$1;
                ctx = (RoutingContext)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl59:
                // 2 sources

                whatsAppConfig = (WhatsAppConfig)GatewayWhatsAppWebhookGetHandler.objectMapper.readValue((v6 = (dataSourceDTO = (DataSourceConfig)v5)) != null && (v6 = v6.getCustomConfigs()) != null ? (String)v6.get("default") : null, WhatsAppConfig.class);
                Intrinsics.checkNotNull((Object)whatsAppConfig);
                configVO = GatewayWhatsAppConfigVO.Companion.fromConfigObj(dataSourceId, whatsAppConfig);
                if (Intrinsics.areEqual((Object)configVO.getVerifyToken(), (Object)verifyToken)) {
                    ctx.response().send(challenge);
                } else {
                    ctx.response().setStatusCode(HttpResponseStatus.UNAUTHORIZED.code()).end();
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/whatsapp/GatewayWhatsAppWebhookGetHandler$Companion;", "", "()V", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "signals.cloudbridge.v2.pipeline.sources.whatsapp-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

