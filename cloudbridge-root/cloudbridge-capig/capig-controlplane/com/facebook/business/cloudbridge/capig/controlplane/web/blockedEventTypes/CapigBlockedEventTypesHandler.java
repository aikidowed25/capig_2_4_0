/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.pipeline.source.util.BlockedEventTypesHelper
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.http.HttpHeaders
 *  io.vertx.core.http.HttpServerResponse
 *  io.vertx.core.json.Json
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.blockedEventTypes;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.blockedEventTypes.CapigBlockedEventTypesHandler;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.pipeline.source.util.BlockedEventTypesHelper;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.http.HttpHeaders;
import io.vertx.core.http.HttpServerResponse;
import io.vertx.core.json.Json;
import io.vertx.ext.web.RoutingContext;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0094@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/blockedEventTypes/CapigBlockedEventTypesHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "dataSourceDbDaoCacheWrapper", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;", "blockedEventTypesHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/BlockedEventTypesHelper;", "(Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/pipeline/source/util/BlockedEventTypesHelper;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class CapigBlockedEventTypesHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    private final DataSourceDbDaoCacheWrapper dataSourceDbDaoCacheWrapper;
    @NotNull
    private final BlockedEventTypesHelper blockedEventTypesHelper;

    @Inject
    public CapigBlockedEventTypesHandler(@NotNull DataSourceDbDaoCacheWrapper dataSourceDbDaoCacheWrapper, @NotNull BlockedEventTypesHelper blockedEventTypesHelper) {
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDaoCacheWrapper, (String)"dataSourceDbDaoCacheWrapper");
        Intrinsics.checkNotNullParameter((Object)blockedEventTypesHelper, (String)"blockedEventTypesHelper");
        this.dataSourceDbDaoCacheWrapper = dataSourceDbDaoCacheWrapper;
        this.blockedEventTypesHelper = blockedEventTypesHelper;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ CapigBlockedEventTypesHandler this$0;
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
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                dataSourceId = ctx.pathParam("pixelId");
                emptyList = Json.encode((Object)CollectionsKt.emptyList());
                response = ctx.response();
                ctx.response().putHeader("Cache-Control", "max-age=3600");
                var6_9 = dataSourceId;
                if (!(var6_9 == null || StringsKt.isBlank((CharSequence)var6_9) != false)) ** GOTO lbl22
                response.setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end(emptyList);
                ** GOTO lbl64
lbl22:
                // 1 sources

                Intrinsics.checkNotNull((Object)dataSourceId);
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceId;
                $continuation.L$2 = emptyList;
                $continuation.L$3 = response;
                $continuation.label = 1;
                v0 = this.dataSourceDbDaoCacheWrapper.getTenantId(dataSourceId, (Continuation)$continuation);
                if (v0 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl39
            }
            case 1: {
                response = (HttpServerResponse)$continuation.L$3;
                emptyList = (String)$continuation.L$2;
                dataSourceId = (String)$continuation.L$1;
                this = (CapigBlockedEventTypesHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl39:
                // 2 sources

                if ((tenantId = (String)v0) != null) ** GOTO lbl43
                response.setStatusCode(HttpResponseStatus.NOT_FOUND.code()).end(emptyList);
                ** GOTO lbl64
lbl43:
                // 1 sources

                Intrinsics.checkNotNull((Object)dataSourceId);
                $continuation.L$0 = emptyList;
                $continuation.L$1 = response;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = this.blockedEventTypesHelper.getBlockedEventTypesForDataSource(tenantId, dataSourceId, (Continuation)$continuation);
                if (v1 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl58
            }
            case 2: {
                response = (HttpServerResponse)$continuation.L$1;
                emptyList = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl58:
                // 2 sources

                if ((blockedEventTypes = (List)v1) == null) {
                    response.setStatusCode(HttpResponseStatus.NOT_FOUND.code()).end(emptyList);
                } else {
                    response.putHeader(HttpHeaders.CONTENT_TYPE, (CharSequence)"application/json").setStatusCode(HttpResponseStatus.OK.code()).end(Json.encode((Object)blockedEventTypes));
                }
lbl64:
                // 4 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

