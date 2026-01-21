/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient$DefaultImpls
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.webdetect.WebDetector
 *  com.facebook.business.cloudbridge.webdetect.WebDetector$Companion$CMSPlatform
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.WebDetectionDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.WebDetectionQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.webdetect.WebDetector;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u001b\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0015R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/WebDetectionQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/WebDetectionDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "openBridgeClient", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;)V", "detector", "Lcom/facebook/business/cloudbridge/webdetect/WebDetector;", "getDetector", "()Lcom/facebook/business/cloudbridge/webdetect/WebDetector;", "fetcher", "getScopes", "()Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getWebDetection", "env", "(Lgraphql/schema/DataFetchingEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nWebDetectionQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebDetectionQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/WebDetectionQuery\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
public final class WebDetectionQuery
implements DataFetcher<CompletionStage<WebDetectionDTO>> {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final OpenBridgeClient openBridgeClient;
    @NotNull
    private final DataFetcher<CompletionStage<WebDetectionDTO>> fetcher;
    @NotNull
    private final WebDetector detector;

    @Inject
    public WebDetectionQuery(@NotNull CloudBridgeScopes scopes, @NotNull OpenBridgeClient openBridgeClient) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)openBridgeClient, (String)"openBridgeClient");
        this.scopes = scopes;
        this.openBridgeClient = openBridgeClient;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super WebDetectionDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ WebDetectionQuery this$0;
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
                        this.label = 1;
                        Object object3 = WebDetectionQuery.access$getWebDetection(this.this$0, env, (Continuation)this);
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super WebDetectionDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
        this.detector = new WebDetector();
    }

    @NotNull
    public final CloudBridgeScopes getScopes() {
        return this.scopes;
    }

    @NotNull
    public final WebDetector getDetector() {
        return this.detector;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object getWebDetection(DataFetchingEnvironment var1_1, Continuation<? super WebDetectionDTO> $completion) {
        block18: {
            block20: {
                block19: {
                    if (!($completion instanceof getWebDetection.1)) ** GOTO lbl-1000
                    var11_3 = $completion;
                    if ((var11_3.label & -2147483648) != 0) {
                        var11_3.label -= -2147483648;
                    } else lbl-1000:
                    // 2 sources

                    {
                        $continuation = new ContinuationImpl(this, $completion){
                            /* synthetic */ Object result;
                            final /* synthetic */ WebDetectionQuery this$0;
                            int label;
                            {
                                this.this$0 = this$0;
                                super($completion);
                            }

                            @Nullable
                            public final Object invokeSuspend(@NotNull Object $result) {
                                this.result = $result;
                                this.label |= Integer.MIN_VALUE;
                                return WebDetectionQuery.access$getWebDetection(this.this$0, null, (Continuation)this);
                            }
                        };
                    }
                    $result = $continuation.result;
                    var13_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch ($continuation.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                            v0 = env.getArgument("pixelID");
                            Intrinsics.checkNotNull((Object)v0);
                            pixelId = (String)v0;
                            v1 = urlForDetection = (String)env.getArgument("urlForDetection");
                            v2 = v1 != null ? ((CharSequence)v1).length() > 0 : false;
                            if (!v2) break;
                            var6_9 = this;
                            $this$getWebDetection_u24lambda_u240 = (WebDetectionQuery)var6_9;
                            $i$a$-runCatching-WebDetectionQuery$getWebDetection$2 = false;
                            $continuation.label = 1;
                            v3 = $this$getWebDetection_u24lambda_u240.detector.detectPartnerAgent(urlForDetection, (Continuation)$continuation);
                            ** if (v3 != var13_5) goto lbl29
lbl28:
                            // 1 sources

                            return var13_5;
lbl29:
                            // 1 sources

                            ** GOTO lbl36
                        }
                        case 1: {
                            $i$a$-runCatching-WebDetectionQuery$getWebDetection$2 = false;
                            try {
                                ResultKt.throwOnFailure((Object)$result);
                                v3 = $result;
lbl36:
                                // 2 sources

                                var7_11 = Result.constructor-impl((Object)CollectionsKt.listOf((Object)((WebDetector.Companion.CMSPlatform)v3).toString()));
                            }
                            catch (Throwable $i$a$-runCatching-WebDetectionQuery$getWebDetection$2) {
                                var7_11 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-WebDetectionQuery$getWebDetection$2));
                            }
                            var6_9 = var7_11;
                            if (Result.exceptionOrNull-impl((Object)var6_9) == null) {
                                v4 = var6_9;
                            } else {
                                $i$a$-getOrElse-WebDetectionQuery$getWebDetection$3 = false;
                                v4 = CollectionsKt.emptyList();
                            }
                            var12_16 = (List)v4;
                            v5 = new WebDetectionDTO(var12_16);
                            break block18;
                        }
                    }
                    if (!(StringsKt.isBlank((CharSequence)pixelId) == false)) break block19;
                    var7_12 = this;
                    $this$getWebDetection_u24lambda_u242 = (WebDetectionQuery)var7_12;
                    $i$a$-runCatching-WebDetectionQuery$getWebDetection$openBridgeConfig$1 = false;
                    v6 = $this$getWebDetection_u24lambda_u242.openBridgeClient;
                    Intrinsics.checkNotNull((Object)tenantId);
                    $continuation.label = 2;
                    v7 = OpenBridgeClient.DefaultImpls.getOpenBridgeForPixel$default((OpenBridgeClient)v6, (String)var3_6, (String)pixelId, null, (List)CollectionsKt.listOf((Object)"browser_agent"), (Continuation)$continuation, (int)4, null);
                    ** if (v7 != var13_5) goto lbl64
lbl63:
                    // 1 sources

                    return var13_5;
lbl64:
                    // 1 sources

                    ** GOTO lbl72
                    {
                        case 2: {
                            $i$a$-runCatching-WebDetectionQuery$getWebDetection$openBridgeConfig$1 = false;
                            try {
                                ResultKt.throwOnFailure((Object)$result);
                                v7 = $result;
lbl72:
                                // 2 sources

                                var8_15 = Result.constructor-impl((Object)((OpenBridgeConfig)v7));
                            }
                            catch (Throwable var9_19) {
                                var8_15 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var9_19));
                            }
                            var7_12 = var8_15;
                            v8 = (OpenBridgeConfig)(Result.isFailure-impl((Object)var7_12) != false ? null : var7_12);
                            break block20;
                        }
                    }
                }
                v8 = null;
            }
            if ((v9 /* !! */  = (openBridgeConfig = v8)) == null || (v9 /* !! */  = v9 /* !! */ .getPixelBrowserAgent()) == null) {
                v9 /* !! */  = CollectionsKt.emptyList();
            }
            v5 = new WebDetectionDTO((List<String>)v9 /* !! */ );
        }
        return v5;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public CompletionStage<WebDetectionDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$getWebDetection(WebDetectionQuery $this, DataFetchingEnvironment env, Continuation $completion) {
        return $this.getWebDetection(env, (Continuation<? super WebDetectionDTO>)$completion);
    }
}

