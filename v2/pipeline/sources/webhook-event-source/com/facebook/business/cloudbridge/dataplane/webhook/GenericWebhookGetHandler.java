/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.webhook;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dataplane.webhook.GenericWebhookGetHandler;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.ext.web.RoutingContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0094@\u00a2\u0006\u0002\u0010\rJ \u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/webhook/GenericWebhookGetHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "configFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "(Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reponseWithError", "errorCode", "", "error", "", "signals.cloudbridge.v2.pipeline.sources.webhook-event-source.jar-java17"})
public final class GenericWebhookGetHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    private final DataSourceDbDaoCacheWrapper dataSourceDbDao;
    @NotNull
    private final DataSourceIdHelper dataSourceIdHelper;
    @NotNull
    private final AHPConfigFeatures configFeatures;

    @Inject
    public GenericWebhookGetHandler(@NotNull DataSourceDbDaoCacheWrapper dataSourceDbDao, @NotNull DataSourceIdHelper dataSourceIdHelper, @NotNull AHPConfigFeatures configFeatures) {
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        Intrinsics.checkNotNullParameter((Object)configFeatures, (String)"configFeatures");
        this.dataSourceDbDao = dataSourceDbDao;
        this.dataSourceIdHelper = dataSourceIdHelper;
        this.configFeatures = configFeatures;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ GenericWebhookGetHandler this$0;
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
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = ctx.queryParams();
                dataSourceId = v0 != null ? v0.get("data_source_id") : null;
                var4_7 = dataSourceId;
                if (var4_7 == null || StringsKt.isBlank((CharSequence)var4_7) != false) {
                    this.reponseWithError(ctx, HttpResponseStatus.BAD_REQUEST.code(), "data_source_id is missing");
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = dataSourceId;
                $continuation.label = 1;
                v1 = this.configFeatures.isSGWWebhookSourceEnabled((Continuation)$continuation);
                if (v1 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl32
            }
            case 1: {
                dataSourceId = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (GenericWebhookGetHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl32:
                // 2 sources

                if (!((Boolean)v1).booleanValue()) {
                    this.reponseWithError(ctx, HttpResponseStatus.NOT_FOUND.code(), "Feature not available");
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = dataSourceId;
                $continuation.label = 2;
                v2 = this.dataSourceIdHelper.getTenantId(dataSourceId, (Continuation)$continuation);
                if (v2 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl49
            }
            case 2: {
                dataSourceId = (String)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (GenericWebhookGetHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl49:
                // 2 sources

                if ((tenantId = (String)v2) == null) {
                    this.reponseWithError(ctx, HttpResponseStatus.NOT_FOUND.code(), "Invalid data_source_id");
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v3 = this.dataSourceDbDao.getById(tenantId, dataSourceId, (Continuation)$continuation);
                if (v3 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl65
            }
            case 3: {
                ctx = (RoutingContext)$continuation.L$1;
                this = (GenericWebhookGetHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl65:
                // 2 sources

                if ((dataSourceDTO = (DataSourceConfig)v3) == null) {
                    this.reponseWithError(ctx, HttpResponseStatus.NOT_FOUND.code(), "Data source not found");
                    return Unit.INSTANCE;
                }
                if (!dataSourceDTO.getEnabled()) {
                    this.reponseWithError(ctx, HttpResponseStatus.FORBIDDEN.code(), "Data source is disabled");
                    return Unit.INSTANCE;
                }
                ctx.response().setStatusCode(HttpResponseStatus.OK.code()).putHeader("Content-Type", "application/json").end("{\"status\": \"active\", \"service\": \"generic-webhook\"}");
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void reponseWithError(RoutingContext ctx, int errorCode, String error) {
        ctx.response().setStatusCode(errorCode).putHeader("Content-Type", "application/json").end("{\"error\": \"" + error + "\"}");
    }
}

