/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader$DefaultImpls
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.meta.business.cloudbridge.util.CacheUtilsKt
 *  com.meta.business.cloudbridge.util.GraphVersionKt
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.JsonArray
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  javax.inject.Singleton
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
 *  kotlin.jvm.internal.Reflection
 *  kotlin.reflect.KClass
 *  kotlin.text.Charsets
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
 *  kotlin.text.RegexOption
 *  kotlin.text.StringsKt
 *  kotlin.time.Duration
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  kotlinx.coroutines.future.FutureKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  okhttp3.HttpUrl
 *  org.apache.commons.codec.binary.Hex
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.processors;

import com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt;
import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dataplane.processors.AhintegrityProcessorUtil;
import com.facebook.business.cloudbridge.dataplane.processors.entities.CCWCARuleConfig;
import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.meta.business.cloudbridge.util.CacheUtilsKt;
import com.meta.business.cloudbridge.util.GraphVersionKt;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonArray;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import javax.inject.Singleton;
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
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.future.FutureKt;
import mu.KLogger;
import mu.KotlinLogging;
import okhttp3.HttpUrl;
import org.apache.commons.codec.binary.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002%&B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fJ\u001e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0010J \u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\fJ\u0016\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\fJ\u001e\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020 H\u0086@\u00a2\u0006\u0002\u0010!J\u0016\u0010\"\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fR\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/AhintegrityProcessorUtil;", "", "webClient", "Lio/vertx/ext/web/client/WebClient;", "dataDestDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;", "(Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;)V", "configOverrideCacheForApp", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "Lcom/facebook/business/cloudbridge/dataplane/processors/AhintegrityProcessorUtil$CacheKey;", "Lio/vertx/core/json/JsonArray;", "configOverrideCacheForPixel", "", "getAppIntegrityData", "destinationId", "tenantId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCCWCAConfig", "Lcom/facebook/business/cloudbridge/dataplane/processors/entities/CCWCARuleConfig;", "responseBody", "getCachedIntegrityAppResponse", "getCachedPixelIntegrityResponse", "metaPixelId", "queryParam", "getHashUrl", "url", "getJsonString", "startingKey", "getMetaPixelIntegrityConfig", "params", "getPixelId", "event", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isOptinPixelIntegrityFeature", "", "optinStatus", "CacheKey", "Companion", "signals.cloudbridge.v2.pipeline.processors.ah-integrity-processor.jar-java17"})
public final class AhintegrityProcessorUtil {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final DataDestinationDbDaoCacheWrapper dataDestDbDao;
    @NotNull
    private final AsyncLoadingCache<CacheKey, String> configOverrideCacheForPixel;
    @NotNull
    private final AsyncLoadingCache<CacheKey, JsonArray> configOverrideCacheForApp;
    private static final long INTEGRITY_FEATURE_CACHE_REFRESH = DurationKt.toDuration((int)1, (DurationUnit)DurationUnit.HOURS);
    private static final long INTEGRITY_FEATURE_CACHE_EXPIRE = Duration.plus-LRDsOJo((long)DurationKt.toDuration((int)1, (DurationUnit)DurationUnit.HOURS), (long)DurationKt.toDuration((int)10, (DurationUnit)DurationUnit.MINUTES));
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    public static final String FBEVENTS_URL_PREFIX = "https://connect.facebook.net/signals/config/";

    @Inject
    public AhintegrityProcessorUtil(@NotNull WebClient webClient, @NotNull DataDestinationDbDaoCacheWrapper dataDestDbDao) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)dataDestDbDao, (String)"dataDestDbDao");
        this.webClient = webClient;
        this.dataDestDbDao = dataDestDbDao;
        Caffeine caffeine = CacheUtilsKt.defaultCache-QTBD994((long)INTEGRITY_FEATURE_CACHE_REFRESH, (long)INTEGRITY_FEATURE_CACHE_EXPIRE);
        Intrinsics.checkNotNullExpressionValue((Object)caffeine, (String)"defaultCache-QTBD994(...)");
        this.configOverrideCacheForPixel = BuildSuspendKt.buildSuspend$default((Caffeine)caffeine, null, (SuspendCacheLoader)new SuspendCacheLoader(this){
            final /* synthetic */ AhintegrityProcessorUtil this$0;
            {
                this.this$0 = $receiver;
            }

            public final Object load(CacheKey key, Continuation<? super String> $completion) {
                return this.this$0.getMetaPixelIntegrityConfig(key.getPixelId(), key.getSecondaryKey(), $completion);
            }

            public Object reload(K key, V oldValue, Continuation<? super V> $completion) {
                return SuspendCacheLoader.DefaultImpls.reload((SuspendCacheLoader)this, key, oldValue, $completion);
            }
        }, (int)1, null);
        Caffeine caffeine2 = CacheUtilsKt.defaultCache-QTBD994((long)INTEGRITY_FEATURE_CACHE_REFRESH, (long)INTEGRITY_FEATURE_CACHE_EXPIRE);
        Intrinsics.checkNotNullExpressionValue((Object)caffeine2, (String)"defaultCache-QTBD994(...)");
        this.configOverrideCacheForApp = BuildSuspendKt.buildSuspend$default((Caffeine)caffeine2, null, (SuspendCacheLoader)new SuspendCacheLoader(this){
            final /* synthetic */ AhintegrityProcessorUtil this$0;
            {
                this.this$0 = $receiver;
            }

            public final Object load(CacheKey key, Continuation<? super JsonArray> $completion) {
                return this.this$0.getAppIntegrityData(key.getPixelId(), key.getSecondaryKey(), $completion);
            }

            public Object reload(K key, V oldValue, Continuation<? super V> $completion) {
                return SuspendCacheLoader.DefaultImpls.reload((SuspendCacheLoader)this, key, oldValue, $completion);
            }
        }, (int)1, null);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object getPixelId(@NotNull ProcessableEvent var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getPixelId.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AhintegrityProcessorUtil this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getPixelId(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (event.getMetaDestinationDataSourceId() != null) {
                    v0 = event.getMetaDestinationDataSourceId();
                    Intrinsics.checkNotNull((Object)v0);
                    return v0;
                }
                tenantId = event.getTenantId();
                destinationId = event.getDestinationId();
                $continuation.L$0 = event;
                $continuation.label = 1;
                v1 = this.dataDestDbDao.getById(tenantId, destinationId, (Continuation)$continuation);
                if (v1 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl28
            }
            case 1: {
                event = (ProcessableEvent)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl28:
                // 2 sources

                if ((v2 /* !! */  = (capiConfig = (v3 /* !! */  = (config = (DataDestinationConfig)v1)) != null && (v3 /* !! */  = v3 /* !! */ .getCustomConfigs()) != null ? (MetaCAPIConfig)ConversionKt.readConfig((Map)v3 /* !! */ , (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class)) : null)) == null || (v2 /* !! */  = v2 /* !! */ .getDestinationId()) == null) {
                    v2 /* !! */  = "";
                }
                event.setMetaDestinationDataSourceId((String)v2 /* !! */ );
                v4 = event.getMetaDestinationDataSourceId();
                Intrinsics.checkNotNull((Object)v4);
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getMetaPixelIntegrityConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getMetaPixelIntegrityConfig.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AhintegrityProcessorUtil this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getMetaPixelIntegrityConfig(null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (((CharSequence)metaPixelId).length() == 0) {
                    return "";
                }
                v0 = this.webClient.getAbs("https://connect.facebook.net/signals/config/" + (String)metaPixelId + "?integrity_config" + (String)params).send();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"send(...)");
                $continuation.label = 1;
                v1 = VertxCoroutineKt.coAwait((Future)v0, (Continuation)$continuation);
                if (v1 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl24:
                // 2 sources

                if ((response = (HttpResponse)v1).statusCode() == HttpResponseStatus.OK.code() && (responseBody = (Buffer)response.body()) != null) {
                    return responseBody.toString();
                }
                return "";
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object getAppIntegrityData(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super JsonArray> $completion) {
        if (!($completion instanceof getAppIntegrityData.1)) ** GOTO lbl-1000
        var16_4 = $completion;
        if ((var16_4.label & -2147483648) != 0) {
            var16_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AhintegrityProcessorUtil this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAppIntegrityData(null, null, (Continuation<? super JsonArray>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (((CharSequence)destinationId).length() == 0 || ((CharSequence)tenantId).length() == 0) {
                    return new JsonArray();
                }
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.dataDestDbDao.getById((String)tenantId, (String)destinationId, (Continuation)$continuation);
                if (v0 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                this = (AhintegrityProcessorUtil)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                v1 = capiConfig = (v2 /* !! */  = (config = (DataDestinationConfig)v0)) != null && (v2 /* !! */  = v2 /* !! */ .getCustomConfigs()) != null ? (MetaCAPIConfig)ConversionKt.readConfig((Map)v2 /* !! */ , (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class)) : null;
                accessToken = v1 != null ? v1.getAccessToken() : null;
                v3 = capiConfig;
                version = GraphVersionKt.getSupportedGraphVersion((String)(v3 != null ? v3.getApiVersion() : null));
                v4 = capiConfig;
                dataSetId = v4 != null ? v4.getDestinationId() : null;
                var9_12 = accessToken;
                if (var9_12 == null || var9_12.length() == 0 || (var9_12 = (CharSequence)dataSetId) == null || var9_12.length() == 0) {
                    return new JsonArray();
                }
                var9_12 = this;
                $this$getAppIntegrityData_u24lambda_u240 = (AhintegrityProcessorUtil)var9_12;
                $i$a$-runCatching-AhintegrityProcessorUtil$getAppIntegrityData$2 = false;
                v5 = $this$getAppIntegrityData_u24lambda_u240.webClient.getAbs("https://graph.facebook.com/" + version + "/" + dataSetId + "/cloudbridge_dataset_status").addQueryParam("access_token", accessToken).send();
                Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"send(...)");
                $continuation.L$0 = dataSetId;
                $continuation.label = 2;
                v6 = VertxCoroutineKt.coAwait((Future)v5, (Continuation)$continuation);
                ** if (v6 != var17_6) goto lbl46
lbl45:
                // 1 sources

                return var17_6;
lbl46:
                // 1 sources

                ** GOTO lbl54
            }
            case 2: {
                $i$a$-runCatching-AhintegrityProcessorUtil$getAppIntegrityData$2 = false;
                dataSetId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v6 = $result;
lbl54:
                    // 2 sources

                    if ((response = (HttpResponse)v6).statusCode() == HttpResponseStatus.OK.code()) {
                        responseBody = response.bodyAsJsonObject();
                        responseBodyData = responseBody.getJsonArray("data");
                        Intrinsics.checkNotNull((Object)responseBodyData);
                        return responseBodyData;
                    }
                    var10_13 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable $i$a$-runCatching-AhintegrityProcessorUtil$getAppIntegrityData$2) {
                    var10_13 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AhintegrityProcessorUtil$getAppIntegrityData$2));
                }
                var9_12 = var10_13;
                v7 = Result.exceptionOrNull-impl((Object)var9_12);
                if (v7 != null) {
                    it = var10_13 = v7;
                    $i$a$-onFailure-AhintegrityProcessorUtil$getAppIntegrityData$3 = false;
                    AhintegrityProcessorUtil.logger.error((Throwable)it, (Function0)new Function0<Object>(dataSetId){
                        final /* synthetic */ String $dataSetId;
                        {
                            this.$dataSetId = $dataSetId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Error while parsing response from " + this.$dataSetId + "/cloudbridge_dataset_status, skipping";
                        }
                    });
                }
                return new JsonArray();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getCachedPixelIntegrityResponse(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getCachedPixelIntegrityResponse.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AhintegrityProcessorUtil this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCachedPixelIntegrityResponse(null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_7 = this.configOverrideCacheForPixel.get((Object)new CacheKey((String)metaPixelId, (String)queryParam));
                Intrinsics.checkNotNullExpressionValue((Object)var4_7, (String)"get(...)");
                $continuation.label = 1;
                v0 = FutureKt.await((CompletionStage)var4_7, (Continuation)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl22
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"await(...)");
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object getCachedPixelIntegrityResponse$default(AhintegrityProcessorUtil ahintegrityProcessorUtil, String string, String string2, Continuation continuation, int n, Object object) {
        if ((n & 2) != 0) {
            string2 = "";
        }
        return ahintegrityProcessorUtil.getCachedPixelIntegrityResponse(string, string2, (Continuation<? super String>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getCachedIntegrityAppResponse(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super JsonArray> $completion) {
        if (!($completion instanceof getCachedIntegrityAppResponse.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AhintegrityProcessorUtil this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCachedIntegrityAppResponse(null, null, (Continuation<? super JsonArray>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                cacheKey = new CacheKey((String)destinationId, (String)tenantId);
                var5_8 = this.configOverrideCacheForApp.get((Object)cacheKey);
                Intrinsics.checkNotNullExpressionValue((Object)var5_8, (String)"get(...)");
                $continuation.label = 1;
                v0 = FutureKt.await((CompletionStage)var5_8, (Continuation)$continuation);
                if (v0 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl23
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"await(...)");
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final String getJsonString(@NotNull String responseBody, @NotNull String startingKey) {
        Intrinsics.checkNotNullParameter((Object)responseBody, (String)"responseBody");
        Intrinsics.checkNotNullParameter((Object)startingKey, (String)"startingKey");
        if (StringsKt.contains$default((CharSequence)responseBody, (CharSequence)startingKey, (boolean)false, (int)2, null)) {
            int startingIndex = StringsKt.indexOf$default((CharSequence)responseBody, (String)startingKey, (int)0, (boolean)false, (int)6, null);
            String string = responseBody.substring(startingIndex + startingKey.length());
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"substring(...)");
            String subResponseString = string;
            String string2 = subResponseString.substring(StringsKt.indexOf$default((CharSequence)subResponseString, (String)"{", (int)0, (boolean)false, (int)6, null));
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"substring(...)");
            String secondSubStr = string2;
            int endIndex = StringsKt.indexOf$default((CharSequence)secondSubStr, (String)");", (int)0, (boolean)false, (int)6, null);
            if (endIndex > 0) {
                String string3 = secondSubStr.substring(0, endIndex);
                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"substring(...)");
                String jsonString = string3;
                return jsonString;
            }
        }
        return "";
    }

    @NotNull
    public final String getHashUrl(@Nullable String url) {
        String string = url;
        if (string == null || (string = HttpUrl.Companion.parse(string)) == null) {
            return "";
        }
        String urlParts = string;
        String urlDomain = urlParts.host();
        try {
            MessageDigest sha256Digest = MessageDigest.getInstance("SHA-256");
            String string2 = urlDomain;
            byte[] byArray = string2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            String string3 = Hex.encodeHexString((byte[])sha256Digest.digest(byArray));
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"encodeHexString(...)");
            return string3;
        }
        catch (Exception e) {
            Base64.Encoder encoder = Base64.getEncoder();
            String string4 = url;
            byte[] byArray = string4.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            String base64EncodedUrl = encoder.encodeToString(byArray);
            logger.error((Throwable)e, (Function0)new Function0<Object>(base64EncodedUrl){
                final /* synthetic */ String $base64EncodedUrl;
                {
                    this.$base64EncodedUrl = $base64EncodedUrl;
                    super(0);
                }

                public final Object invoke() {
                    return "Error while encoding domain of url " + this.$base64EncodedUrl;
                }
            });
            return "";
        }
    }

    public final boolean isOptinPixelIntegrityFeature(@NotNull String responseBody, @NotNull String optinStatus) {
        Intrinsics.checkNotNullParameter((Object)responseBody, (String)"responseBody");
        Intrinsics.checkNotNullParameter((Object)optinStatus, (String)"optinStatus");
        return StringsKt.contains$default((CharSequence)responseBody, (CharSequence)optinStatus, (boolean)false, (int)2, null);
    }

    @NotNull
    public final CCWCARuleConfig getCCWCAConfig(@NotNull String responseBody) {
        Intrinsics.checkNotNullParameter((Object)responseBody, (String)"responseBody");
        Regex regex = new Regex("config\\.set\\(\"\\d+\", \"ccRuleEvaluator\", (.+?)\\);$", RegexOption.MULTILINE);
        MatchResult matchResult = Regex.find$default((Regex)regex, (CharSequence)responseBody, (int)0, (int)2, null);
        String configJSON = matchResult != null && (matchResult = matchResult.getGroups()) != null && (matchResult = matchResult.get(1)) != null ? matchResult.getValue() : null;
        CharSequence charSequence = configJSON;
        return charSequence == null || charSequence.length() == 0 ? new CCWCARuleConfig(null, null, null, null, 15, null) : CCWCARuleConfig.Companion.parseCCWCAConfig(configJSON);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/AhintegrityProcessorUtil$CacheKey;", "", "pixelId", "", "secondaryKey", "(Ljava/lang/String;Ljava/lang/String;)V", "getPixelId", "()Ljava/lang/String;", "getSecondaryKey", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.processors.ah-integrity-processor.jar-java17"})
    private static final class CacheKey {
        @NotNull
        private final String pixelId;
        @NotNull
        private final String secondaryKey;

        public CacheKey(@NotNull String pixelId, @NotNull String secondaryKey) {
            Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
            Intrinsics.checkNotNullParameter((Object)secondaryKey, (String)"secondaryKey");
            this.pixelId = pixelId;
            this.secondaryKey = secondaryKey;
        }

        public /* synthetic */ CacheKey(String string, String string2, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 2) != 0) {
                string2 = "";
            }
            this(string, string2);
        }

        @NotNull
        public final String getPixelId() {
            return this.pixelId;
        }

        @NotNull
        public final String getSecondaryKey() {
            return this.secondaryKey;
        }

        @NotNull
        public final String component1() {
            return this.pixelId;
        }

        @NotNull
        public final String component2() {
            return this.secondaryKey;
        }

        @NotNull
        public final CacheKey copy(@NotNull String pixelId, @NotNull String secondaryKey) {
            Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
            Intrinsics.checkNotNullParameter((Object)secondaryKey, (String)"secondaryKey");
            return new CacheKey(pixelId, secondaryKey);
        }

        public static /* synthetic */ CacheKey copy$default(CacheKey cacheKey, String string, String string2, int n, Object object) {
            if ((n & 1) != 0) {
                string = cacheKey.pixelId;
            }
            if ((n & 2) != 0) {
                string2 = cacheKey.secondaryKey;
            }
            return cacheKey.copy(string, string2);
        }

        @NotNull
        public String toString() {
            return "CacheKey(pixelId=" + this.pixelId + ", secondaryKey=" + this.secondaryKey + ")";
        }

        public int hashCode() {
            int result = this.pixelId.hashCode();
            result = result * 31 + this.secondaryKey.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CacheKey)) {
                return false;
            }
            CacheKey cacheKey = (CacheKey)other;
            if (!Intrinsics.areEqual((Object)this.pixelId, (Object)cacheKey.pixelId)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.secondaryKey, (Object)cacheKey.secondaryKey);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\n\u0002\u0010\u0007R\u0016\u0010\b\u001a\u00020\u0006X\u0082\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/AhintegrityProcessorUtil$Companion;", "", "()V", "FBEVENTS_URL_PREFIX", "", "INTEGRITY_FEATURE_CACHE_EXPIRE", "Lkotlin/time/Duration;", "J", "INTEGRITY_FEATURE_CACHE_REFRESH", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.processors.ah-integrity-processor.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

