/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AutomaticUpdatesConfig
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp;

import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.BuildTopicConfig;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.BuildTopicConfigBucketProvider;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.BuildTopicConfigProvider;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.GCPUpdateGlobals;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AutomaticUpdatesConfig;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH\u0082@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\f\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTopicConfigBucketProvider;", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTopicConfigProvider;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "get", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTopicConfig;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConfigEndpointUrl", "", "testConfigEndpointUrl", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class BuildTopicConfigBucketProvider
implements BuildTopicConfigProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private static final BuildTopicConfig EMPTY_CONFIG = new BuildTopicConfig(null, 1, null);
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public BuildTopicConfigBucketProvider(@NotNull WebClient webClient, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.webClient = webClient;
        this.configDao = configDao;
    }

    /*
     * Unable to fully structure code
     */
    private final Object getConfigEndpointUrl(Continuation<? super String> $completion) {
        if (!($completion instanceof getConfigEndpointUrl.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ BuildTopicConfigBucketProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return BuildTopicConfigBucketProvider.access$getConfigEndpointUrl(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(AutomaticUpdatesConfig.class), (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                if (((CharSequence)(overrideConfigEndpointUrl = ((AutomaticUpdatesConfig)v0).getConfigEndpoint())).length() > 0) {
                    return overrideConfigEndpointUrl;
                }
                return GCPUpdateGlobals.INSTANCE.getBUILDTOPIC_CONFIG_ENDPOINT();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object get(@NotNull Continuation<? super BuildTopicConfig> $completion) {
        if (!($completion instanceof get.1)) ** GOTO lbl-1000
        var9_2 = $completion;
        if ((var9_2.label & -2147483648) != 0) {
            var9_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ BuildTopicConfigBucketProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.get((Continuation<? super BuildTopicConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_5 = this;
                $this$get_u24lambda_u240 = var2_5;
                $i$a$-runCatching-BuildTopicConfigBucketProvider$get$2 = false;
                $continuation.L$0 = $this$get_u24lambda_u240;
                $continuation.label = 1;
                v0 = super.getConfigEndpointUrl((Continuation<? super String>)$continuation);
                ** if (v0 != var10_4) goto lbl23
lbl22:
                // 1 sources

                return var10_4;
lbl23:
                // 1 sources

                ** GOTO lbl31
            }
            case 1: {
                $i$a$-runCatching-BuildTopicConfigBucketProvider$get$2 = false;
                $this$get_u24lambda_u240 = (BuildTopicConfigBucketProvider)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl31:
                // 2 sources

                endpointUrl = (String)v0;
                BuildTopicConfigBucketProvider.logger.info((Function0)new Function0<Object>(endpointUrl){
                    final /* synthetic */ String $endpointUrl;
                    {
                        this.$endpointUrl = $endpointUrl;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Fetch GCP Config from endPoint " + this.$endpointUrl;
                    }
                });
                var6_10 = $this$get_u24lambda_u240.webClient.getAbs(endpointUrl).putHeader("content-type", "text/plain").send();
                Intrinsics.checkNotNullExpressionValue((Object)var6_10, (String)"send(...)");
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = VertxCoroutineKt.coAwait((Future)var6_10, (Continuation)$continuation);
                ** if (v1 != var10_4) goto lbl40
lbl39:
                // 1 sources

                return var10_4;
lbl40:
                // 1 sources

                ** GOTO lbl47
            }
            case 2: {
                $i$a$-runCatching-BuildTopicConfigBucketProvider$get$2 = false;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl47:
                    // 2 sources

                    if ((response = (HttpResponse)v1).statusCode() == HttpResponseStatus.OK.code()) {
                        v2 = (BuildTopicConfig)response.bodyAsJsonObject().mapTo(BuildTopicConfig.class);
                    } else {
                        BuildTopicConfigBucketProvider.logger.error((Function0)new Function0<Object>((HttpResponse<Buffer>)response){
                            final /* synthetic */ HttpResponse<Buffer> $response;
                            {
                                this.$response = $response;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Failed to fetch GCP buildTopic config due to http error: " + this.$response.statusCode();
                            }
                        });
                        v2 = BuildTopicConfigBucketProvider.EMPTY_CONFIG;
                    }
                    $this$get_u24lambda_u240 = Result.constructor-impl((Object)v2);
                }
                catch (Throwable $i$a$-runCatching-BuildTopicConfigBucketProvider$get$2) {
                    $this$get_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-BuildTopicConfigBucketProvider$get$2));
                }
                var2_5 = $this$get_u24lambda_u240;
                v3 = Result.exceptionOrNull-impl((Object)var2_5);
                if (v3 == null) {
                    v4 = var2_5;
                } else {
                    ex = v3;
                    $i$a$-getOrElse-BuildTopicConfigBucketProvider$get$3 = false;
                    BuildTopicConfigBucketProvider.logger.error(ex, (Function0)get.3.1.INSTANCE);
                    v4 = BuildTopicConfigBucketProvider.EMPTY_CONFIG;
                }
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object testConfigEndpointUrl(@NotNull Continuation<? super String> $completion) {
        return this.getConfigEndpointUrl($completion);
    }

    public static final /* synthetic */ Object access$getConfigEndpointUrl(BuildTopicConfigBucketProvider $this, Continuation $completion) {
        return $this.getConfigEndpointUrl((Continuation<? super String>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTopicConfigBucketProvider$Companion;", "", "()V", "EMPTY_CONFIG", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTopicConfig;", "getEMPTY_CONFIG", "()Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTopicConfig;", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final BuildTopicConfig getEMPTY_CONFIG() {
            return EMPTY_CONFIG;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

