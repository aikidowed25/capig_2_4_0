/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader$DefaultImpls
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.ArraysKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$LongRef
 *  kotlinx.coroutines.future.FutureKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.K8sCertExpireTimeMetricsProvider;
import com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt;
import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import io.vertx.core.json.JsonObject;
import java.net.URI;
import java.net.URLConnection;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.time.Duration;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.future.FutureKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\t\u001a\u00020\bH\u0082@\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\nJ\b\u0010\r\u001a\u00020\u0007H\u0016J\u0010\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fH\u0002R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/K8sCertExpireTimeMetricsProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "cacheHostSvcCertExpiryTime", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "", "", "getHostSvcCertExpiryTimeImpl", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetrics", "Lio/vertx/core/json/JsonObject;", "getName", "trustAllSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "kotlin.jvm.PlatformType", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class K8sCertExpireTimeMetricsProvider
implements MetricsProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AsyncLoadingCache<String, Long> cacheHostSvcCertExpiryTime;
    @NotNull
    public static final String K8S_SVC_ENDPOINT = "https://kubernetes.default.svc";
    public static final int K8S_SVC_TIMEOUT_MS = 1000;
    public static final long K8S_SVC_CERT_EXPIRY_TIME_CACHE_TTL = 43200L;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public K8sCertExpireTimeMetricsProvider(@NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.scopes = scopes;
        Caffeine caffeine = Caffeine.newBuilder().expireAfterWrite(Duration.ofSeconds(43200L));
        Intrinsics.checkNotNullExpressionValue((Object)caffeine, (String)"expireAfterWrite(...)");
        this.cacheHostSvcCertExpiryTime = BuildSuspendKt.buildSuspend$default((Caffeine)caffeine, null, (SuspendCacheLoader)new SuspendCacheLoader(this){
            final /* synthetic */ K8sCertExpireTimeMetricsProvider this$0;
            {
                this.this$0 = $receiver;
            }

            public final Object load(String string, Continuation<? super Long> $completion) {
                return K8sCertExpireTimeMetricsProvider.access$getHostSvcCertExpiryTimeImpl(this.this$0, $completion);
            }

            public Object reload(K key, V oldValue, Continuation<? super V> $completion) {
                return SuspendCacheLoader.DefaultImpls.reload((SuspendCacheLoader)this, key, oldValue, $completion);
            }
        }, (int)1, null);
    }

    @NotNull
    public String getName() {
        return "host_svc_cert_expiry_time_metrics_provider";
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getMetrics(@NotNull Continuation<? super JsonObject> $completion) {
        if (!($completion instanceof getMetrics.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ K8sCertExpireTimeMetricsProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getMetrics((Continuation<? super JsonObject>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_5 = this.cacheHostSvcCertExpiryTime.get((Object)"host_svc_cert_expiry_time");
                Intrinsics.checkNotNullExpressionValue((Object)var3_5, (String)"get(...)");
                $continuation.label = 1;
                v0 = FutureKt.await((CompletionStage)var3_5, (Continuation)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                metric = (Long)v0;
                v1 = JsonObject.of((String)"host_svc_cert_expiry_time", (Object)metric);
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"of(...)");
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getHostSvcCertExpiryTimeImpl(Continuation<? super Long> $completion) {
        if (!($completion instanceof getHostSvcCertExpiryTimeImpl.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ K8sCertExpireTimeMetricsProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return K8sCertExpireTimeMetricsProvider.access$getHostSvcCertExpiryTimeImpl(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                expiryTime = new Ref.LongRef();
                $continuation.L$0 = expiryTime;
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<Object>(expiryTime, this){
                    final /* synthetic */ Ref.LongRef $expiryTime;
                    final /* synthetic */ K8sCertExpireTimeMetricsProvider this$0;
                    {
                        this.$expiryTime = $expiryTime;
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final Object invoke() {
                        HttpsURLConnection httpsURLConnection;
                        try {
                            URLConnection uRLConnection = new URI("https://kubernetes.default.svc").toURL().openConnection();
                            Intrinsics.checkNotNull((Object)uRLConnection, (String)"null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                            httpsURLConnection = (HttpsURLConnection)uRLConnection;
                            K8sCertExpireTimeMetricsProvider k8sCertExpireTimeMetricsProvider = this.this$0;
                            Ref.LongRef longRef = this.$expiryTime;
                            HttpsURLConnection $this$invoke_u24lambda_u241 = httpsURLConnection;
                            boolean bl = false;
                            $this$invoke_u24lambda_u241.setSSLSocketFactory(K8sCertExpireTimeMetricsProvider.access$trustAllSocketFactory(k8sCertExpireTimeMetricsProvider));
                            $this$invoke_u24lambda_u241.setConnectTimeout(1000);
                            $this$invoke_u24lambda_u241.connect();
                            Certificate[] certificateArray = $this$invoke_u24lambda_u241.getServerCertificates();
                            Intrinsics.checkNotNullExpressionValue((Object)certificateArray, (String)"getServerCertificates(...)");
                            X509Certificate x509Certificate = (X509Certificate)ArraysKt.firstOrNull((Object[])certificateArray);
                            if (x509Certificate != null) {
                                X509Certificate cert = x509Certificate;
                                boolean bl2 = false;
                                longRef.element = cert.getNotAfter().toInstant().getEpochSecond();
                            }
                            $this$invoke_u24lambda_u241.disconnect();
                        }
                        catch (Throwable e) {
                            K8sCertExpireTimeMetricsProvider.access$getLogger$cp().error(e, (Function0)getHostSvcCertExpiryTimeImpl.2.INSTANCE);
                            this.$expiryTime.element = 0L;
                            httpsURLConnection = Unit.INSTANCE;
                        }
                        return httpsURLConnection;
                    }
                }, (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                expiryTime = (Ref.LongRef)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                return Boxing.boxLong((long)expiryTime.element);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final SSLSocketFactory trustAllSocketFactory() {
        SSLContext sSLContext;
        SSLContext $this$trustAllSocketFactory_u24lambda_u240 = sSLContext = SSLContext.getInstance("TLS");
        boolean bl = false;
        TrustManager[] trustManagerArray = new TrustManager[]{new X509TrustManager(){

            public X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }

            public void checkClientTrusted(X509Certificate[] certs, String authType) {
                Intrinsics.checkNotNullParameter((Object)certs, (String)"certs");
                Intrinsics.checkNotNullParameter((Object)authType, (String)"authType");
            }

            public void checkServerTrusted(X509Certificate[] certs, String authType) {
                Intrinsics.checkNotNullParameter((Object)certs, (String)"certs");
                Intrinsics.checkNotNullParameter((Object)authType, (String)"authType");
            }
        }};
        TrustManager[] trustAllCerts2 = trustManagerArray;
        $this$trustAllSocketFactory_u24lambda_u240.init(null, trustAllCerts2, new SecureRandom());
        return sSLContext.getSocketFactory();
    }

    public static final /* synthetic */ Object access$getHostSvcCertExpiryTimeImpl(K8sCertExpireTimeMetricsProvider $this, Continuation $completion) {
        return $this.getHostSvcCertExpiryTimeImpl((Continuation<? super Long>)$completion);
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ SSLSocketFactory access$trustAllSocketFactory(K8sCertExpireTimeMetricsProvider $this) {
        return $this.trustAllSocketFactory();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/k8s/K8sCertExpireTimeMetricsProvider$Companion;", "", "()V", "K8S_SVC_CERT_EXPIRY_TIME_CACHE_TTL", "", "K8S_SVC_ENDPOINT", "", "K8S_SVC_TIMEOUT_MS", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

