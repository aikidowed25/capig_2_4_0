/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.NotificationQueryEngine
 *  com.facebook.business.cloudbridge.common.ConnectionDTO
 *  com.facebook.business.cloudbridge.common.PaginationInput
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.notification.NotificationDTO
 *  com.facebook.business.cloudbridge.notification.NotificationFilter
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.notification;

import com.facebook.business.cloudbridge.NotificationQueryEngine;
import com.facebook.business.cloudbridge.common.ConnectionDTO;
import com.facebook.business.cloudbridge.common.PaginationInput;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.notification.NotificationDTO;
import com.facebook.business.cloudbridge.notification.NotificationFilter;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/notification/NotificationQueries;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "notificationQueryEngine", "Lcom/facebook/business/cloudbridge/NotificationQueryEngine;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/NotificationQueryEngine;)V", "getNotifications", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/common/ConnectionDTO;", "Lcom/facebook/business/cloudbridge/notification/NotificationDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class NotificationQueries {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final NotificationQueryEngine notificationQueryEngine;

    @Inject
    public NotificationQueries(@NotNull CloudBridgeScopes scopes, @NotNull NotificationQueryEngine notificationQueryEngine) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)notificationQueryEngine, (String)"notificationQueryEngine");
        this.scopes = scopes;
        this.notificationQueryEngine = notificationQueryEngine;
    }

    @NotNull
    public final DataFetcher<CompletionStage<ConnectionDTO<NotificationDTO>>> getNotifications() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super ConnectionDTO<NotificationDTO>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ NotificationQueries this$0;
            {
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
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        Map inputMap = (Map)object3;
                        NotificationFilter filter = NotificationFilter.Companion.fromMap(inputMap);
                        NotificationQueryEngine notificationQueryEngine = NotificationQueries.access$getNotificationQueryEngine$p(this.this$0);
                        Map map = env.getArguments();
                        Intrinsics.checkNotNullExpressionValue((Object)map, (String)"getArguments(...)");
                        this.label = 1;
                        Object object4 = notificationQueryEngine.getNotifications(filter, PaginationInput.Companion.fromMap(map), VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env), (Continuation)this);
                        if (object4 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return object4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super ConnectionDTO<NotificationDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ NotificationQueryEngine access$getNotificationQueryEngine$p(NotificationQueries $this) {
        return $this.notificationQueryEngine;
    }
}

