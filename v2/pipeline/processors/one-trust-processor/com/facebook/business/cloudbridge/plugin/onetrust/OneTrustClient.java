/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader$DefaultImpls
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.OneTrustConfig
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.future.FutureKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.plugin.onetrust;

import com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt;
import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.plugin.onetrust.DataSubjectProfile;
import com.facebook.business.cloudbridge.plugin.onetrust.DataSubjectResponse;
import com.facebook.business.cloudbridge.plugin.onetrust.OneTrustClient;
import com.facebook.business.cloudbridge.plugin.onetrust.OneTrustPurpose;
import com.facebook.business.cloudbridge.plugin.onetrust.OneTrustPurposeResult;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.OneTrustConfig;
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.future.FutureKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\u0019R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/plugin/onetrust/OneTrustClient;", "Ljava/lang/AutoCloseable;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "cache", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "", "Lcom/facebook/business/cloudbridge/plugin/onetrust/OneTrustPurposeResult;", "getConfigAccessor", "()Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "logger", "Lmu/KLogger;", "getScopes", "()Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "getWebClient", "()Lio/vertx/ext/web/client/WebClient;", "close", "", "getDataSubjectPurposes", "identifier", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataSubjectPurposesActual", "Companion", "signals.cloudbridge.v2.pipeline.processors.one-trust-processor.jar-java17"})
@SourceDebugExtension(value={"SMAP\nOneTrustClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneTrustClient.kt\ncom/facebook/business/cloudbridge/plugin/onetrust/OneTrustClient\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,87:1\n295#2,2:88\n*S KotlinDebug\n*F\n+ 1 OneTrustClient.kt\ncom/facebook/business/cloudbridge/plugin/onetrust/OneTrustClient\n*L\n64#1:88,2\n*E\n"})
public final class OneTrustClient
implements AutoCloseable {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final KLogger logger;
    @NotNull
    private final AsyncLoadingCache<String, OneTrustPurposeResult> cache;
    private static final long MAX_CACHE_SIZE = 2000L;
    @NotNull
    private static final Duration CACHE_EXPIRE_DURATION;

    @Inject
    public OneTrustClient(@NotNull WebClient webClient, @NotNull ConfigAccessor configAccessor, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.webClient = webClient;
        this.configAccessor = configAccessor;
        this.scopes = scopes;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
        Caffeine caffeine = Caffeine.newBuilder().maximumSize(2000L).expireAfterWrite(CACHE_EXPIRE_DURATION);
        Intrinsics.checkNotNullExpressionValue((Object)caffeine, (String)"expireAfterWrite(...)");
        this.cache = BuildSuspendKt.buildSuspend$default((Caffeine)caffeine, null, (SuspendCacheLoader)new SuspendCacheLoader(this){
            final /* synthetic */ OneTrustClient this$0;
            {
                this.this$0 = $receiver;
            }

            public final Object load(String identifier, Continuation<? super OneTrustPurposeResult> $completion) {
                return this.this$0.getDataSubjectPurposesActual(identifier, $completion);
            }

            public Object reload(K key, V oldValue, Continuation<? super V> $completion) {
                return SuspendCacheLoader.DefaultImpls.reload((SuspendCacheLoader)this, key, oldValue, $completion);
            }
        }, (int)1, null);
    }

    @NotNull
    public final WebClient getWebClient() {
        return this.webClient;
    }

    @NotNull
    public final ConfigAccessor getConfigAccessor() {
        return this.configAccessor;
    }

    @NotNull
    public final CloudBridgeScopes getScopes() {
        return this.scopes;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getDataSubjectPurposes(@Nullable String var1_1, @NotNull Continuation<? super OneTrustPurposeResult> $completion) {
        if (!($completion instanceof getDataSubjectPurposes.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ OneTrustClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDataSubjectPurposes(null, (Continuation<? super OneTrustPurposeResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = (CharSequence)identifier;
                if (!(var3_6 == null || var3_6.length() == 0)) ** GOTO lbl16
                v0 = new OneTrustPurposeResult(false, null, 2, null);
                ** GOTO lbl29
lbl16:
                // 1 sources

                var4_7 = this.cache.get((Object)identifier);
                Intrinsics.checkNotNullExpressionValue((Object)var4_7, (String)"get(...)");
                $continuation.label = 1;
                v1 = FutureKt.await((CompletionStage)var4_7, (Continuation)$continuation);
                if (v1 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl26
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl26:
                // 2 sources

                var3_6 = v1;
                Intrinsics.checkNotNull((Object)var3_6);
                v0 = (OneTrustPurposeResult)var3_6;
lbl29:
                // 2 sources

                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getDataSubjectPurposesActual(@NotNull String var1_1, @NotNull Continuation<? super OneTrustPurposeResult> $completion) {
        if (!($completion instanceof getDataSubjectPurposesActual.1)) ** GOTO lbl-1000
        var15_3 = $completion;
        if ((var15_3.label & -2147483648) != 0) {
            var15_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ OneTrustClient this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDataSubjectPurposesActual(null, (Continuation<? super OneTrustPurposeResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = identifier;
                $continuation.label = 1;
                v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(OneTrustConfig.class), (Continuation)$continuation);
                ** if (v0 != var16_5) goto lbl20
lbl19:
                // 1 sources

                return var16_5;
lbl20:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                identifier = (String)$continuation.L$1;
                this = (OneTrustClient)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                config = (OneTrustConfig)v0;
                token = config.getApiKey();
                v1 = this.webClient.getAbs(config.getAccountUrl() + config.getDataSubjectProfilePath()).putHeader("Accept", "application/json").putHeader("Authorization", "Bearer " + token).putHeader("identifier", identifier).send();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"send(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = identifier;
                $continuation.label = 2;
                v2 = VertxCoroutineKt.coAwait((Future)v1, (Continuation)$continuation);
                ** if (v2 != var16_5) goto lbl38
lbl37:
                // 1 sources

                return var16_5;
lbl38:
                // 1 sources

                ** GOTO lbl46
            }
            case 2: {
                identifier = (String)$continuation.L$1;
                this = (OneTrustClient)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl46:
                    // 2 sources

                    if ((res = (HttpResponse)v2).statusCode() != HttpResponseStatus.OK.code()) ** GOTO lbl64
                    body = res.bodyAsJsonObject();
                    $this$firstOrNull$iv = ((DataSubjectResponse)body.mapTo(DataSubjectResponse.class)).getContent();
                    $i$f$firstOrNull = false;
                    for (T element$iv : $this$firstOrNull$iv) {
                        it = (DataSubjectProfile)element$iv;
                        $i$a$-firstOrNull-OneTrustClient$getDataSubjectPurposesActual$profile$1 = false;
                        if (!Intrinsics.areEqual((Object)it.getIdentifier(), (Object)identifier)) continue;
                        v3 = element$iv;
                        ** GOTO lbl57
                    }
                    v3 = null;
lbl57:
                    // 2 sources

                    profile = v3;
                    v4 = profile != null;
                    v5 = profile;
                    if (v5 == null || (v5 = v5.getPurposes()) == null) {
                        v5 = CollectionsKt.emptyList();
                    }
                    v6 = new OneTrustPurposeResult(v4, (List<OneTrustPurpose>)v5);
                    ** GOTO lbl66
lbl64:
                    // 1 sources

                    this.logger.error((Function0)new Function0<Object>((HttpResponse<Buffer>)res){
                        final /* synthetic */ HttpResponse<Buffer> $res;
                        {
                            this.$res = $res;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Get DataSubject profile failed with status code --> " + this.$res.statusCode();
                        }
                    });
                    v6 = new OneTrustPurposeResult(false, CollectionsKt.emptyList());
lbl66:
                    // 2 sources

                    var3_6 = v6;
                }
                catch (Exception e) {
                    this.logger.error((Throwable)e, (Function0)getDataSubjectPurposesActual.3.INSTANCE);
                    var3_6 = new OneTrustPurposeResult(false, CollectionsKt.emptyList());
                }
                return var3_6;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    public void close() {
        try {
            this.webClient.close();
        }
        catch (Exception e) {
            this.logger.error((Throwable)e, (Function0)close.1.INSTANCE);
            throw e;
        }
    }

    static {
        Duration duration = Duration.ofMinutes(120L);
        Intrinsics.checkNotNullExpressionValue((Object)duration, (String)"ofMinutes(...)");
        CACHE_EXPIRE_DURATION = duration;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/plugin/onetrust/OneTrustClient$Companion;", "", "()V", "CACHE_EXPIRE_DURATION", "Ljava/time/Duration;", "MAX_CACHE_SIZE", "", "signals.cloudbridge.v2.pipeline.processors.one-trust-processor.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

