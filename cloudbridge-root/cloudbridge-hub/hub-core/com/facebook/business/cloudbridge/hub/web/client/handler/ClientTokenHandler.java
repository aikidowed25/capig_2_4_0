/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.controlplane.account.error.ElementNotFoundException
 *  com.facebook.business.cloudbridge.controlplane.account.headless.ClientTokenResponse
 *  com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService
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
package com.facebook.business.cloudbridge.hub.web.client.handler;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.controlplane.account.error.ElementNotFoundException;
import com.facebook.business.cloudbridge.controlplane.account.headless.ClientTokenResponse;
import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import com.facebook.business.cloudbridge.hub.web.client.handler.ClientTokenHandler;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0094@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/client/handler/ClientTokenHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "headlessClientManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;", "(Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class ClientTokenHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final HeadlessClientManagementService headlessClientManagementService;
    @NotNull
    private static final String ATTR_CLIENT_ID = "client_id";
    @NotNull
    private static final String ATTR_CLIENT_SECRET = "client_secret";
    @NotNull
    private static final String ATTR_GRANT_TYPE = "grant_type";
    @NotNull
    public static final String CLIENT_CREDENTIALS = "client_credentials";
    @NotNull
    public static final String INVALID_CREDENTIALS_MSG = "Invalid client_id or client_secret";
    @NotNull
    public static final String INVALID_GRANT_TYPE_MSG = "Invalid grant_type provided";

    @Inject
    public ClientTokenHandler(@NotNull HeadlessClientManagementService headlessClientManagementService) {
        Intrinsics.checkNotNullParameter((Object)headlessClientManagementService, (String)"headlessClientManagementService");
        this.headlessClientManagementService = headlessClientManagementService;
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
                /* synthetic */ Object result;
                final /* synthetic */ ClientTokenHandler this$0;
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
                clientId = ctx.request().formAttributes().get("client_id");
                clientSecret = ctx.request().formAttributes().get("client_secret");
                grantType = ctx.request().formAttributes().get("grant_type");
                var6_9 = clientId;
                if (var6_9 == null || var6_9.length() == 0 || (var6_9 = (CharSequence)clientSecret) == null || var6_9.length() == 0) {
                    ctx.response().setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end("Invalid client_id or client_secret");
                    return Unit.INSTANCE;
                }
                if (!Intrinsics.areEqual((Object)grantType, (Object)"client_credentials")) {
                    ctx.response().setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end("Invalid grant_type provided");
                    return Unit.INSTANCE;
                }
                Intrinsics.checkNotNull((Object)clientId);
                Intrinsics.checkNotNull((Object)clientSecret);
                $continuation.L$0 = ctx;
                $continuation.label = 1;
                v0 = this.headlessClientManagementService.generateClientCredentialsAccessToken((String)var3_6, clientSecret, (Continuation)$continuation);
                ** if (v0 != var10_5) goto lbl33
lbl32:
                // 1 sources

                return var10_5;
lbl33:
                // 1 sources

                ** GOTO lbl40
            }
            case 1: {
                ctx = (RoutingContext)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl40:
                    // 2 sources

                    accessTokenObject = (ClientTokenResponse)v0;
                    ctx.response().setStatusCode(HttpResponseStatus.OK.code()).putHeader("Content-Type", "application/json").end(accessTokenObject.toJson().encode());
                }
                catch (IllegalStateException accessTokenObject) {
                    ctx.response().setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end("This client is disabled. Please enable it and try again.");
                }
                catch (Exception e) {
                    var7_12 = e;
                    if (!(var7_12 instanceof ElementNotFoundException != false ? true : var7_12 instanceof IllegalArgumentException)) ** GOTO lbl54
                    ctx.response().setStatusCode(HttpResponseStatus.UNAUTHORIZED.code()).end("Invalid client_id or client_secret");
                    ** GOTO lbl56
lbl54:
                    // 1 sources

                    ctx.response().setStatusCode(HttpResponseStatus.INTERNAL_SERVER_ERROR.code()).end();
                }
lbl56:
                // 4 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/client/handler/ClientTokenHandler$Companion;", "", "()V", "ATTR_CLIENT_ID", "", "ATTR_CLIENT_SECRET", "ATTR_GRANT_TYPE", "CLIENT_CREDENTIALS", "INVALID_CREDENTIALS_MSG", "INVALID_GRANT_TYPE_MSG", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

