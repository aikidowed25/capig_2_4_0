/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.Future
 *  io.vertx.core.Handler
 *  io.vertx.core.Vertx
 *  io.vertx.core.http.HttpMethod
 *  io.vertx.core.json.JsonArray
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.handler.BodyHandler
 *  io.vertx.ext.web.handler.CorsHandler
 *  io.vertx.ext.web.openapi.router.OpenAPIRoute
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  io.vertx.openapi.contract.OpenAPIContract
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.producer.main;

import com.facebook.business.cloudbridge.producer.main.ProducerOpenAPIRouteBuilder;
import io.vertx.core.Future;
import io.vertx.core.Handler;
import io.vertx.core.Vertx;
import io.vertx.core.http.HttpMethod;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.handler.BodyHandler;
import io.vertx.ext.web.handler.CorsHandler;
import io.vertx.ext.web.openapi.router.OpenAPIRoute;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import io.vertx.openapi.contract.OpenAPIContract;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/producer/main/ProducerOpenAPIRouteBuilder;", "", "vertx", "Lio/vertx/core/Vertx;", "(Lio/vertx/core/Vertx;)V", "addCorsHandler", "", "route", "Lio/vertx/ext/web/openapi/router/OpenAPIRoute;", "addHttpBodyHandler", "buildRouter", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "contractFileName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "httpMethodNeedsBodyHandler", "", "httpMethod", "Lio/vertx/core/http/HttpMethod;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-producer.producer-app.jar-java17"})
@SourceDebugExtension(value={"SMAP\nProducerOpenAPIRouteBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProducerOpenAPIRouteBuilder.kt\ncom/facebook/business/cloudbridge/producer/main/ProducerOpenAPIRouteBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1863#2:83\n1864#2:85\n1863#2,2:86\n1#3:84\n*S KotlinDebug\n*F\n+ 1 ProducerOpenAPIRouteBuilder.kt\ncom/facebook/business/cloudbridge/producer/main/ProducerOpenAPIRouteBuilder\n*L\n28#1:83\n28#1:85\n74#1:86,2\n*E\n"})
public final class ProducerOpenAPIRouteBuilder {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Vertx vertx;
    private static final int MAX_HEADER_SIZE = 16384;

    @Inject
    public ProducerOpenAPIRouteBuilder(@NotNull Vertx vertx) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        this.vertx = vertx;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object buildRouter(@NotNull String var1_1, @NotNull Continuation<? super RouterBuilder> $completion) {
        if (!($completion instanceof buildRouter.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ProducerOpenAPIRouteBuilder this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.buildRouter(null, (Continuation<? super RouterBuilder>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_6 = OpenAPIContract.from((Vertx)this.vertx, (String)contractFileName);
                Intrinsics.checkNotNullExpressionValue((Object)var4_6, (String)"from(...)");
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = VertxCoroutineKt.coAwait((Future)var4_6, (Continuation)$continuation);
                if (v0 == var17_5) {
                    return var17_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                this = (ProducerOpenAPIRouteBuilder)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                contract = (OpenAPIContract)v0;
                router = RouterBuilder.create((Vertx)this.vertx, (OpenAPIContract)contract);
                v1 = router.getRoutes();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getRoutes(...)");
                $this$forEach$iv = v1;
                $i$f$forEach = false;
                for (T element$iv : $this$forEach$iv) {
                    it = (OpenAPIRoute)element$iv;
                    $i$a$-forEach-ProducerOpenAPIRouteBuilder$buildRouter$2 = false;
                    it.setDoSecurity(false);
                    it.setDoValidation(false);
                    var11_14 = it.getOperation().getExtensions().get("x-authHandler");
                    opAuth = var11_14 instanceof String != false ? (String)var11_14 : null;
                    var13_16 = it.getOperation().getExtensions().get("x-useSessionHandler");
                    v2 = useSessionHandler = var13_16 instanceof Boolean != false ? (Boolean)var13_16 : null;
                    if (!Intrinsics.areEqual((Object)opAuth, (Object)"none")) {
                        $i$a$-require-ProducerOpenAPIRouteBuilder$buildRouter$2$1 = false;
                        $i$a$-require-ProducerOpenAPIRouteBuilder$buildRouter$2$1 = "x-authHandler value " + opAuth + " not supported";
                        throw new IllegalArgumentException($i$a$-require-ProducerOpenAPIRouteBuilder$buildRouter$2$1.toString());
                    }
                    if (!(useSessionHandler == null)) {
                        $i$a$-require-ProducerOpenAPIRouteBuilder$buildRouter$2$2 = false;
                        var14_20 = "x-useSessionHandler not supported";
                        throw new IllegalArgumentException(var14_20.toString());
                    }
                    Intrinsics.checkNotNull((Object)it);
                    this.addCorsHandler(it);
                    this.addHttpBodyHandler(it);
                }
                Intrinsics.checkNotNull((Object)router);
                return router;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void addHttpBodyHandler(OpenAPIRoute route) {
        HttpMethod httpMethod = route.getOperation().getHttpMethod();
        Intrinsics.checkNotNullExpressionValue((Object)httpMethod, (String)"getHttpMethod(...)");
        if (this.httpMethodNeedsBodyHandler(httpMethod)) {
            route.addHandler((Handler)BodyHandler.create().setBodyLimit(16384L));
        }
    }

    private final boolean httpMethodNeedsBodyHandler(HttpMethod httpMethod) {
        HttpMethod httpMethod2 = httpMethod;
        return ((Intrinsics.areEqual((Object)httpMethod2, (Object)HttpMethod.POST) ? true : Intrinsics.areEqual((Object)httpMethod2, (Object)HttpMethod.PUT)) ? true : Intrinsics.areEqual((Object)httpMethod2, (Object)HttpMethod.OPTIONS)) ? true : ((Intrinsics.areEqual((Object)httpMethod2, (Object)HttpMethod.GET) ? true : Intrinsics.areEqual((Object)httpMethod2, (Object)HttpMethod.DELETE)) ? false : false);
    }

    private final void addCorsHandler(OpenAPIRoute route) {
        Object corsConfig;
        Map map = route.getOperation().getExtensions();
        Object object = corsConfig = map != null ? map.get("x-cors") : null;
        if (corsConfig != null) {
            JsonObject deserializedCorsConfig = JsonObject.mapFrom(corsConfig);
            CorsHandler corsHandler = CorsHandler.create();
            Boolean bl = deserializedCorsConfig.getBoolean("allowCredentials");
            Intrinsics.checkNotNullExpressionValue((Object)bl, (String)"getBoolean(...)");
            CorsHandler corsHandler2 = corsHandler.allowCredentials(bl.booleanValue());
            JsonArray jsonArray = deserializedCorsConfig.getJsonArray("allowedMethods");
            Intrinsics.checkNotNullExpressionValue((Object)jsonArray, (String)"getJsonArray(...)");
            Iterable $this$forEach$iv = (Iterable)jsonArray;
            boolean $i$f$forEach = false;
            Iterator iterator = $this$forEach$iv.iterator();
            while (iterator.hasNext()) {
                Object element$iv;
                Object it = element$iv = iterator.next();
                boolean bl2 = false;
                corsHandler2.allowedMethod(HttpMethod.valueOf((String)it.toString()));
            }
            route.addHandler((Handler)corsHandler2);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/producer/main/ProducerOpenAPIRouteBuilder$Companion;", "", "()V", "MAX_HEADER_SIZE", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-producer.producer-app.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

