/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  io.vertx.core.MultiMap
 *  io.vertx.ext.web.RoutingContext
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.handler;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.controlplane.account.handler.CloudbridgeAuthHandler;
import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import io.vertx.core.MultiMap;
import io.vertx.ext.web.RoutingContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u0005H\u0004J\u001a\u0010\u0006\u001a\u00020\u0007*\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0084@\u00a2\u0006\u0002\u0010\n\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/handler/CloudbridgeAuthHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "()V", "accessToken", "", "Lio/vertx/ext/web/RoutingContext;", "hasValidAccessToken", "", "headlessClientManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;", "(Lio/vertx/ext/web/RoutingContext;Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public abstract class CloudbridgeAuthHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int HEADER_OFFSET = 7;

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected final Object hasValidAccessToken(@NotNull RoutingContext var1_1, @NotNull HeadlessClientManagementService var2_2, @NotNull Continuation<? super Boolean> $completion) {
        block7: {
            if (!($completion instanceof hasValidAccessToken.1)) ** GOTO lbl-1000
            var7_4 = $completion;
            if ((var7_4.label & -2147483648) != 0) {
                var7_4.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    /* synthetic */ Object result;
                    final /* synthetic */ CloudbridgeAuthHandler this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.hasValidAccessToken(null, null, (Continuation<? super Boolean>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = this.accessToken((RoutingContext)$this$hasValidAccessToken);
                    if (v0 == null) break;
                    it = v0;
                    $i$a$-let-CloudbridgeAuthHandler$hasValidAccessToken$2 = false;
                    $continuation.label = 1;
                    v1 = var2_2.isAccessTokenValid(it, CollectionsKt.listOf((Object)"cloudbridge-headless"), (Continuation<? super Boolean>)$continuation);
                    if (v1 == var8_6) {
                        return var8_6;
                    }
                    ** GOTO lbl25
                }
                case 1: {
                    $i$a$-let-CloudbridgeAuthHandler$hasValidAccessToken$2 = false;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl25:
                    // 2 sources

                    v2 = (Boolean)v1;
                    break block7;
                }
            }
            v2 = false;
        }
        return Boxing.boxBoolean((boolean)v2);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    protected final String accessToken(@NotNull RoutingContext $this$accessToken) {
        String string;
        Intrinsics.checkNotNullParameter((Object)$this$accessToken, (String)"<this>");
        String authHeader = "Authorization";
        MultiMap headers = $this$accessToken.request().headers();
        String authorizationHeader = headers.get(authHeader);
        String string2 = headers.get(authHeader);
        if (string2 != null) {
            String string3 = string2.substring(7, authorizationHeader.length());
            string = string3;
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"substring(...)");
        } else {
            string = null;
        }
        return string;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/handler/CloudbridgeAuthHandler$Companion;", "", "()V", "HEADER_OFFSET", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

