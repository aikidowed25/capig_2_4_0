/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AutomaticUpdatesConfig
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.DecodeException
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
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.updates.phasedrollouts;

import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfig;
import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.RolloutConfigReadManager;
import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.S3ConfigReadService;
import com.facebook.business.cloudbridge.hub.updates.phasedrollouts.S3ConfigReadServiceKt;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AutomaticUpdatesConfig;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.DecodeException;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/S3ConfigReadService;", "Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/RolloutConfigReadManager;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "disableAllRolloutConfig", "Lcom/facebook/business/cloudbridge/hub/updates/phasedrollouts/RolloutConfig;", "getConfigByVersion", "version", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class S3ConfigReadService
implements RolloutConfigReadManager {
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final RolloutConfig disableAllRolloutConfig;

    @Inject
    public S3ConfigReadService(@NotNull WebClient webClient, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.webClient = webClient;
        this.configDao = configDao;
        this.disableAllRolloutConfig = new RolloutConfig(CollectionsKt.emptyList(), false, CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getConfigByVersion(@NotNull String var1_1, @NotNull Continuation<? super RolloutConfig> $completion) {
        if (!($completion instanceof getConfigByVersion.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ S3ConfigReadService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getConfigByVersion(null, (Continuation<? super RolloutConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = version;
                $continuation.label = 1;
                v0 = this.configDao.readConfigFast(Reflection.getOrCreateKotlinClass(AutomaticUpdatesConfig.class), (Continuation)$continuation);
                ** if (v0 != var9_5) goto lbl20
lbl19:
                // 1 sources

                return var9_5;
lbl20:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                version = (String)$continuation.L$1;
                this = (S3ConfigReadService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                baseUrl = ((AutomaticUpdatesConfig)v0).getBaseConfigUrl();
                url = baseUrl + "config-" + version + ".json";
                v1 = this.webClient.getAbs((String)url).putHeader("content-type", "text/plain").send();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"send(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = url;
                $continuation.label = 2;
                v2 = VertxCoroutineKt.coAwait((Future)v1, (Continuation)$continuation);
                ** if (v2 != var9_5) goto lbl38
lbl37:
                // 1 sources

                return var9_5;
lbl38:
                // 1 sources

                ** GOTO lbl46
            }
            case 2: {
                url = (String)$continuation.L$1;
                this = (S3ConfigReadService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl46:
                    // 2 sources

                    if ((response = (HttpResponse)v2).statusCode() == HttpResponseStatus.OK.code()) {
                        v3 = (RolloutConfig)response.bodyAsJsonObject().mapTo(RolloutConfig.class);
                    } else {
                        S3ConfigReadServiceKt.access$getLogger$p().error((Function0)new Function0<Object>((String)url, (HttpResponse<Buffer>)response){
                            final /* synthetic */ String $url;
                            final /* synthetic */ HttpResponse<Buffer> $response;
                            {
                                this.$url = $url;
                                this.$response = $response;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Fetching S3 config " + this.$url + " http error: " + this.$response.statusCode();
                            }
                        });
                        v3 = this.disableAllRolloutConfig;
                    }
                    var3_11 = v3;
                    Intrinsics.checkNotNull((Object)var3_11);
                }
                catch (DecodeException e) {
                    S3ConfigReadServiceKt.access$getLogger$p().error((Throwable)e, (Function0)getConfigByVersion.3.INSTANCE);
                    var3_11 = this.disableAllRolloutConfig;
                }
                catch (Throwable e) {
                    S3ConfigReadServiceKt.access$getLogger$p().error(e, (Function0)getConfigByVersion.4.INSTANCE);
                    var3_11 = this.disableAllRolloutConfig;
                }
                return var3_11;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

