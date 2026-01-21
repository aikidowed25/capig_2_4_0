/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cdn.CDNInvalidationResult
 *  com.facebook.business.cloudbridge.cdn.CDNInvalidationStatus
 *  com.facebook.business.cloudbridge.cdn.CDNService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.io.CloseableKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  okhttp3.MediaType
 *  okhttp3.OkHttpClient
 *  okhttp3.Request
 *  okhttp3.Request$Builder
 *  okhttp3.RequestBody
 *  okhttp3.Response
 *  okhttp3.ResponseBody
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cdn;

import com.facebook.business.cloudbridge.cdn.CDNInvalidationResult;
import com.facebook.business.cloudbridge.cdn.CDNInvalidationStatus;
import com.facebook.business.cloudbridge.cdn.CDNService;
import com.facebook.business.cloudbridge.cdn.CloudflareCDNService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import java.io.Closeable;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0002J\u000e\u0010\u000e\u001a\u00020\nH\u0082@\u00a2\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/cdn/CloudflareCDNService;", "Lcom/facebook/business/cloudbridge/cdn/CDNService;", "okHttpClient", "Lokhttp3/OkHttpClient;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lokhttp3/OkHttpClient;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "buildRequest", "Lokhttp3/Request;", "config", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CloudflareConfig;", "executeRequest", "Lcom/facebook/business/cloudbridge/cdn/CDNInvalidationResult;", "request", "getConfig", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidateCDN", "Companion", "signals.cloudbridge.v2.libs.cb-cdn.jar-java17"})
public final class CloudflareCDNService
implements CDNService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final OkHttpClient okHttpClient;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CloudflareCDNService(@NotNull OkHttpClient okHttpClient, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)okHttpClient, (String)"okHttpClient");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.okHttpClient = okHttpClient;
        this.configDao = configDao;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object invalidateCDN(@NotNull Continuation<? super CDNInvalidationResult> $completion) {
        if (!($completion instanceof invalidateCDN.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareCDNService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.invalidateCDN((Continuation<? super CDNInvalidationResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getConfig((Continuation<? super CloudflareConfig>)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (CloudflareCDNService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((var3_6 = (CharSequence)(cloudflareConfig = (CloudflareConfig)v0).getZoneId()) == null || StringsKt.isBlank((CharSequence)var3_6) != false) {
                    return new CDNInvalidationResult(CDNInvalidationStatus.FAIL, "Cloudflare zoneId is null");
                }
                request = this.buildRequest(cloudflareConfig);
                return this.executeRequest(request);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object getConfig(Continuation<? super CloudflareConfig> $completion) {
        return this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), $completion);
    }

    private final Request buildRequest(CloudflareConfig config) {
        String apiUrl = "https://api.cloudflare.com/client/v4/zones/" + config.getZoneId() + "/purge_cache";
        String requestBody = "{\n    \"purge_everything\": true\n}";
        MediaType mediaType = MediaType.Companion.get("application/json");
        return new Request.Builder().url(apiUrl).post(RequestBody.Companion.create(requestBody, mediaType)).addHeader("Authorization", "Bearer " + config.getToken()).build();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final CDNInvalidationResult executeRequest(Request request) {
        Object object = this;
        try {
            CloudflareCDNService $this$executeRequest_u24lambda_u241 = object;
            boolean bl = false;
            Closeable closeable = (Closeable)$this$executeRequest_u24lambda_u241.okHttpClient.newCall(request).execute();
            Throwable throwable = null;
            try {
                String responseBody;
                Response response = (Response)closeable;
                boolean bl2 = false;
                ResponseBody responseBody2 = response.body();
                String string = responseBody = responseBody2 != null ? responseBody2.string() : null;
                if (response.isSuccessful()) {
                    CDNInvalidationResult cDNInvalidationResult = new CDNInvalidationResult(CDNInvalidationStatus.SUCCESS, null, 2, null);
                    return cDNInvalidationResult;
                }
                try {
                    String errorMessage = "Failed to invalidate CDN. Status code: " + response.code() + ". Error response body: " + responseBody + ".";
                    logger.error((Function0)new Function0<Object>(errorMessage){
                        final /* synthetic */ String $errorMessage;
                        {
                            this.$errorMessage = $errorMessage;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$errorMessage;
                        }
                    });
                    throw new Exception(errorMessage);
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
            }
            finally {
                CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
            }
        }
        catch (Throwable bl) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
            Throwable throwable = Result.exceptionOrNull-impl((Object)object);
            if (throwable != null) {
                Throwable exception = throwable;
                boolean bl3 = false;
                String errorMessage = "Cloudflare CDN invalidation request throws exception: " + exception.getMessage();
                logger.error(exception, (Function0)new Function0<Object>(errorMessage){
                    final /* synthetic */ String $errorMessage;
                    {
                        this.$errorMessage = $errorMessage;
                        super(0);
                    }

                    public final Object invoke() {
                        return this.$errorMessage;
                    }
                });
                return new CDNInvalidationResult(CDNInvalidationStatus.FAIL, errorMessage);
            }
            throw new KotlinNothingValueException();
        }
    }

    public static final /* synthetic */ Object access$getConfig(CloudflareCDNService $this, Continuation $completion) {
        return $this.getConfig((Continuation<? super CloudflareConfig>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/cdn/CloudflareCDNService$Companion;", "", "()V", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-cdn.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final KLogger getLogger() {
            return logger;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

