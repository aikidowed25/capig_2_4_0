/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cdn.CDNInvalidationResult
 *  com.facebook.business.cloudbridge.cdn.CDNInvalidationStatus
 *  com.facebook.business.cloudbridge.cdn.CDNService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.google.cloud.compute.v1.CacheInvalidationRule
 *  com.google.cloud.compute.v1.UrlMapsClient
 *  io.fabric8.kubernetes.api.model.networking.v1.Ingress
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  io.fabric8.kubernetes.client.dsl.Resource
 *  javax.inject.Inject
 *  javax.inject.Named
 *  javax.inject.Singleton
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jdk7.AutoCloseableKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cdn;

import com.facebook.business.cloudbridge.cdn.CDNInvalidationResult;
import com.facebook.business.cloudbridge.cdn.CDNInvalidationStatus;
import com.facebook.business.cloudbridge.cdn.CDNService;
import com.facebook.business.cloudbridge.cdn.GKECDNService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.google.cloud.compute.v1.CacheInvalidationRule;
import com.google.cloud.compute.v1.UrlMapsClient;
import io.fabric8.kubernetes.api.model.networking.v1.Ingress;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.dsl.Resource;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u000e\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/cdn/GKECDNService;", "Lcom/facebook/business/cloudbridge/cdn/CDNService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "kubernetesClient", "Lio/fabric8/kubernetes/client/KubernetesClient;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lio/fabric8/kubernetes/client/KubernetesClient;)V", "getUrlMap", "", "invalidateCDN", "Lcom/facebook/business/cloudbridge/cdn/CDNInvalidationResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidateSinglePath", "urlMapsClient", "Lcom/google/cloud/compute/v1/UrlMapsClient;", "Companion", "signals.cloudbridge.v2.libs.cb-cdn.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGKECDNService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GKECDNService.kt\ncom/facebook/business/cloudbridge/cdn/GKECDNService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
public final class GKECDNService
implements CDNService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final KubernetesClient kubernetesClient;
    public static final long TIMEOUT = 15L;
    @NotNull
    public static final String GCP_INGRESS = "gce-ingress";
    @NotNull
    public static final String URL_MAP_ANNOTATION = "ingress.kubernetes.io/url-map";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public GKECDNService(@NotNull ClusterMetadata clusterMetadata, @Named(value="Infra Core KubeClient") @NotNull KubernetesClient kubernetesClient) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)kubernetesClient, (String)"kubernetesClient");
        this.clusterMetadata = clusterMetadata;
        this.kubernetesClient = kubernetesClient;
    }

    private final String getUrlMap() {
        return (String)((Ingress)((Resource)this.kubernetesClient.network().v1().ingresses().withName(GCP_INGRESS)).get()).getMetadata().getAnnotations().get(URL_MAP_ANNOTATION);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Nullable
    public Object invalidateCDN(@NotNull Continuation<? super CDNInvalidationResult> $completion) {
        CDNInvalidationResult cDNInvalidationResult;
        AutoCloseable autoCloseable = (AutoCloseable)UrlMapsClient.create();
        Throwable throwable = null;
        try {
            UrlMapsClient urlMapsClient = (UrlMapsClient)autoCloseable;
            boolean bl = false;
            Intrinsics.checkNotNull((Object)urlMapsClient);
            cDNInvalidationResult = this.invalidateSinglePath(urlMapsClient);
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, (Throwable)throwable);
        }
        return cDNInvalidationResult;
    }

    private final CDNInvalidationResult invalidateSinglePath(UrlMapsClient urlMapsClient) {
        String path = "/*";
        CacheInvalidationRule cacheInvalidationRule = CacheInvalidationRule.newBuilder().setPath(path).build();
        Object object = this;
        try {
            GKECDNService $this$invalidateSinglePath_u24lambda_u241 = object;
            boolean bl = false;
            urlMapsClient.invalidateCacheAsync($this$invalidateSinglePath_u24lambda_u241.clusterMetadata.getProjectID(), $this$invalidateSinglePath_u24lambda_u241.getUrlMap(), cacheInvalidationRule);
            return new CDNInvalidationResult(CDNInvalidationStatus.SUCCESS, null, 2, null);
        }
        catch (Throwable bl) {
            Object $this$invalidateSinglePath_u24lambda_u241;
            object = $this$invalidateSinglePath_u24lambda_u241 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
            Throwable throwable = Result.exceptionOrNull-impl((Object)object);
            if (throwable != null) {
                Throwable exception = throwable;
                boolean bl2 = false;
                String errorMessage = "GCP CDN invalidation request throws exception: " + exception.getMessage();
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

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/cdn/GKECDNService$Companion;", "", "()V", "GCP_INGRESS", "", "TIMEOUT", "", "URL_MAP_ANNOTATION", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-cdn.jar-java17"})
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

