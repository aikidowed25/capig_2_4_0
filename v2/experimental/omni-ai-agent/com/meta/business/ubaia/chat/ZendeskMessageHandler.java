/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.ubaia.chat;

import com.meta.business.ubaia.chat.ChatMessageHandler;
import com.meta.business.ubaia.chat.ZendeskMessageHandler;
import com.meta.business.ubaia.partners.MetaAIClient;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.ext.web.RoutingContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/meta/business/ubaia/chat/ZendeskMessageHandler;", "Lcom/meta/business/ubaia/chat/ChatMessageHandler;", "aiClient", "Lcom/meta/business/ubaia/partners/MetaAIClient;", "(Lcom/meta/business/ubaia/partners/MetaAIClient;)V", "handleMessage", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.experimental.omni-ai-agent.jar-java17"})
public final class ZendeskMessageHandler
implements ChatMessageHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final MetaAIClient aiClient;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public ZendeskMessageHandler(@NotNull MetaAIClient aiClient) {
        Intrinsics.checkNotNullParameter((Object)aiClient, (String)"aiClient");
        this.aiClient = aiClient;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object handleMessage(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleMessage.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ZendeskMessageHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.handleMessage(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                ctx.response().setStatusCode(HttpResponseStatus.OK.code());
                msg = new Ref.ObjectRef();
                msg.element = "successful";
                var4_7 = this;
                $this$handleMessage_u24lambda_u240 = (ZendeskMessageHandler)var4_7;
                $i$a$-runCatching-ZendeskMessageHandler$handleMessage$2 = false;
                v0 = $this$handleMessage_u24lambda_u240.aiClient;
                var7_12 = ctx.request();
                Intrinsics.checkNotNullExpressionValue((Object)var7_12, (String)"request(...)");
                v1 = ctx.body();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"body(...)");
                $continuation.L$0 = ctx;
                $continuation.L$1 = msg;
                $continuation.label = 1;
                v2 = v0.initiateMessage("ZENDESK", var7_12, v1, (Continuation<? super Unit>)$continuation);
                ** if (v2 != var10_5) goto lbl33
lbl32:
                // 1 sources

                return var10_5;
lbl33:
                // 1 sources

                ** GOTO lbl42
            }
            case 1: {
                $i$a$-runCatching-ZendeskMessageHandler$handleMessage$2 = false;
                msg = (Ref.ObjectRef)$continuation.L$1;
                ctx = (RoutingContext)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl42:
                    // 2 sources

                    var5_8 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable $i$a$-runCatching-ZendeskMessageHandler$handleMessage$2) {
                    var5_8 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-ZendeskMessageHandler$handleMessage$2));
                }
                var4_7 = var5_8;
                v3 = Result.exceptionOrNull-impl((Object)var4_7);
                if (v3 != null) {
                    it = var5_8 = v3;
                    $i$a$-onFailure-ZendeskMessageHandler$handleMessage$3 = false;
                    ZendeskMessageHandler.logger.error((Throwable)it, (Function0)handleMessage.3.1.INSTANCE);
                    ctx.response().setStatusCode(HttpResponseStatus.INTERNAL_SERVER_ERROR.code());
                    v4 = it.getMessage();
                    if (v4 == null) {
                        v4 = "failed";
                    }
                    msg.element = v4;
                }
                ctx.response().end((String)msg.element);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/meta/business/ubaia/chat/ZendeskMessageHandler$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.experimental.omni-ai-agent.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

