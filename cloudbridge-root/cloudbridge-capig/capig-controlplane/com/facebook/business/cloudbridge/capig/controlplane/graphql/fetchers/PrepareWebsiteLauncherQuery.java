/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.auth.usertoken.UserTokenManager
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  io.vertx.core.Future
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.auth.usertoken.UserTokenManager;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PrepareWebsiteLauncherResponseDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PrepareWebsiteLauncherQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import io.vertx.core.Future;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\u000fB\u001f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PrepareWebsiteLauncherQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PrepareWebsiteLauncherResponseDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "userTokenManager", "Lcom/facebook/business/cloudbridge/auth/usertoken/UserTokenManager;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/auth/usertoken/UserTokenManager;Lio/vertx/ext/web/client/WebClient;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class PrepareWebsiteLauncherQuery
implements DataFetcher<CompletionStage<PrepareWebsiteLauncherResponseDTO>> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final UserTokenManager userTokenManager;
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final DataFetcher<CompletionStage<PrepareWebsiteLauncherResponseDTO>> fetcher;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public PrepareWebsiteLauncherQuery(@NotNull CloudBridgeScopes scopes, @NotNull UserTokenManager userTokenManager, @NotNull WebClient webClient) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)userTokenManager, (String)"userTokenManager");
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        this.userTokenManager = userTokenManager;
        this.webClient = webClient;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super PrepareWebsiteLauncherResponseDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PrepareWebsiteLauncherQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var6_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        v0 = env.getArgument("targetUrl");
                        Intrinsics.checkNotNull((Object)v0);
                        targetUrl = (String)v0;
                        this.label = 1;
                        v1 = PrepareWebsiteLauncherQuery.Companion.getRedirectUrls(PrepareWebsiteLauncherQuery.access$getWebClient$p(this.this$0), targetUrl, (Continuation<? super List<String>>)((Continuation)this));
                        if (v1 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl17
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl17:
                        // 2 sources

                        redirectUrls = (List)v1;
                        token = PrepareWebsiteLauncherQuery.access$getUserTokenManager$p(this.this$0).getUserToken(CollectionsKt.listOf((Object)"ESTSetupAccess"), 1800);
                        return new PrepareWebsiteLauncherResponseDTO(redirectUrls, token);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super PrepareWebsiteLauncherResponseDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public CompletionStage<PrepareWebsiteLauncherResponseDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ WebClient access$getWebClient$p(PrepareWebsiteLauncherQuery $this) {
        return $this.webClient;
    }

    public static final /* synthetic */ UserTokenManager access$getUserTokenManager$p(PrepareWebsiteLauncherQuery $this) {
        return $this.userTokenManager;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PrepareWebsiteLauncherQuery$Companion;", "", "()V", "logger", "Lmu/KLogger;", "getRedirectUrls", "", "", "webClient", "Lio/vertx/ext/web/client/WebClient;", "urlToCheck", "(Lio/vertx/ext/web/client/WebClient;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * Unable to fully structure code
         */
        @Nullable
        public final Object getRedirectUrls(@NotNull WebClient var1_1, @NotNull String var2_2, @NotNull Continuation<? super List<String>> $completion) {
            if (!($completion instanceof getRedirectUrls.1)) ** GOTO lbl-1000
            var7_4 = $completion;
            if ((var7_4.label & -2147483648) != 0) {
                var7_4.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ Companion this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.getRedirectUrls(null, null, (Continuation<? super List<String>>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    var5_7 = webClient.getAbs(urlToCheck).send();
                    Intrinsics.checkNotNullExpressionValue((Object)var5_7, (String)"send(...)");
                    $continuation.L$0 = urlToCheck;
                    $continuation.label = 1;
                    v0 = VertxCoroutineKt.coAwait((Future)var5_7, (Continuation)$continuation);
                    ** if (v0 != var8_6) goto lbl21
lbl20:
                    // 1 sources

                    return var8_6;
lbl21:
                    // 1 sources

                    ** GOTO lbl28
                }
                case 1: {
                    urlToCheck = (String)$continuation.L$0;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl28:
                        // 2 sources

                        response = (HttpResponse)v0;
                        redirects = response.followedRedirects();
                        Intrinsics.checkNotNull((Object)redirects);
                        return redirects;
                    }
                    catch (Exception e) {
                        PrepareWebsiteLauncherQuery.access$getLogger$cp().error((Function0)new Function0<Object>(urlToCheck, e){
                            final /* synthetic */ String $urlToCheck;
                            final /* synthetic */ Exception $e;
                            {
                                this.$urlToCheck = $urlToCheck;
                                this.$e = $e;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Failed to fetch redirect urls for given url: " + this.$urlToCheck + ", exception: " + this.$e.getMessage() + ", " + this.$e.getCause();
                            }
                        });
                        throw e;
                    }
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

