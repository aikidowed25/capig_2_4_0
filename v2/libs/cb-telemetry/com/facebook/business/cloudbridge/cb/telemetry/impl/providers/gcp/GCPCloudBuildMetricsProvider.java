/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.google.auth.oauth2.GoogleCredentials
 *  com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient
 *  com.google.cloudbuild.v1.BuildTrigger
 *  com.google.cloudbuild.v1.ListBuildTriggersRequest
 *  com.google.cloudbuild.v1.LocationName
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jdk7.AutoCloseableKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.gcp;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.gcp.GCPCloudBuildMetricsProvider;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient;
import com.google.cloudbuild.v1.BuildTrigger;
import com.google.cloudbuild.v1.ListBuildTriggersRequest;
import com.google.cloudbuild.v1.LocationName;
import io.vertx.core.json.JsonObject;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0082@\u00a2\u0006\u0002\u0010\tJ\n\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010\f\u001a\u00020\bH\u0002J\u000e\u0010\r\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010\tJ\b\u0010\u000f\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/gcp/GCPCloudBuildMetricsProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "getCloudBuildTopic", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCloudBuildTrigger", "Lcom/google/cloudbuild/v1/BuildTrigger;", "getCloudBuildTriggerName", "getMetrics", "Lio/vertx/core/json/JsonObject;", "getName", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGCPCloudBuildMetricsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GCPCloudBuildMetricsProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/gcp/GCPCloudBuildMetricsProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,79:1\n295#2,2:80\n*S KotlinDebug\n*F\n+ 1 GCPCloudBuildMetricsProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/gcp/GCPCloudBuildMetricsProvider\n*L\n45#1:80,2\n*E\n"})
public final class GCPCloudBuildMetricsProvider
implements MetricsProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private static final String TRIGGER_NAME_SUFFIX = "-build";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public GCPCloudBuildMetricsProvider(@NotNull ClusterMetadata clusterMetadata, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.clusterMetadata = clusterMetadata;
        this.scopes = scopes;
    }

    private final String getCloudBuildTriggerName() {
        return StringsKt.substringBeforeLast$default((String)this.clusterMetadata.getClusterName(), (String)"-", null, (int)2, null) + TRIGGER_NAME_SUFFIX;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final BuildTrigger getCloudBuildTrigger() {
        BuildTrigger buildTrigger;
        Object object = new String[]{"https://www.googleapis.com/auth/cloud-platform"};
        GoogleCredentials googleCredentials = GoogleCredentials.getApplicationDefault().createScoped(object);
        Intrinsics.checkNotNullExpressionValue((Object)googleCredentials, (String)"createScoped(...)");
        GoogleCredentials credentials = googleCredentials;
        credentials.refreshIfExpired();
        AutoCloseable autoCloseable = (AutoCloseable)CloudBuildClient.create();
        object = null;
        try {
            BuildTrigger trigger;
            Object v2;
            block6: {
                CloudBuildClient cloudBuildClient = (CloudBuildClient)autoCloseable;
                boolean bl = false;
                ListBuildTriggersRequest listBuildTriggersRequest = ListBuildTriggersRequest.newBuilder().setParent(LocationName.of((String)this.clusterMetadata.getProjectID(), (String)this.clusterMetadata.getClusterRegion()).toString()).build();
                Iterable iterable = cloudBuildClient.listBuildTriggers(listBuildTriggersRequest).iterateAll();
                Intrinsics.checkNotNullExpressionValue((Object)iterable, (String)"iterateAll(...)");
                Iterable $this$firstOrNull$iv = iterable;
                boolean $i$f$firstOrNull = false;
                for (Object element$iv : $this$firstOrNull$iv) {
                    BuildTrigger it = (BuildTrigger)element$iv;
                    boolean bl2 = false;
                    if (!Intrinsics.areEqual((Object)it.getName(), (Object)this.getCloudBuildTriggerName())) continue;
                    v2 = element$iv;
                    break block6;
                }
                v2 = null;
            }
            buildTrigger = trigger = (BuildTrigger)v2;
        }
        catch (Throwable throwable) {
            object = throwable;
            throw throwable;
        }
        finally {
            AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, (Throwable)object);
        }
        return buildTrigger;
    }

    /*
     * Unable to fully structure code
     */
    private final Object getCloudBuildTopic(Continuation<? super String> $completion) {
        if (!($completion instanceof getCloudBuildTopic.1)) ** GOTO lbl-1000
        var6_2 = $completion;
        if ((var6_2.label & -2147483648) != 0) {
            var6_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ GCPCloudBuildMetricsProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return GCPCloudBuildMetricsProvider.access$getCloudBuildTopic(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var2_5 = this;
                $this$getCloudBuildTopic_u24lambda_u242 = var2_5;
                $i$a$-runCatching-GCPCloudBuildMetricsProvider$getCloudBuildTopic$2 = false;
                $continuation.label = 1;
                v0 = $this$getCloudBuildTopic_u24lambda_u242.scopes.runBlocking((Function0)new Function0<String>((GCPCloudBuildMetricsProvider)$this$getCloudBuildTopic_u24lambda_u242){
                    final /* synthetic */ GCPCloudBuildMetricsProvider $this_runCatching;
                    {
                        this.$this_runCatching = $receiver;
                        super(0);
                    }

                    public final String invoke() {
                        String string;
                        BuildTrigger buildTrigger = GCPCloudBuildMetricsProvider.access$getCloudBuildTrigger(this.$this_runCatching);
                        if (buildTrigger != null) {
                            BuildTrigger buildTrigger2 = buildTrigger;
                            boolean bl = false;
                            string = buildTrigger2.hasPubsubConfig() ? buildTrigger2.getPubsubConfig().getTopic() : "";
                        } else {
                            string = null;
                        }
                        String string2 = string;
                        return string2 == null ? "" : string2;
                    }
                }, (Continuation)$continuation);
                ** if (v0 != var7_4) goto lbl22
lbl21:
                // 1 sources

                return var7_4;
lbl22:
                // 1 sources

                ** GOTO lbl30
            }
            case 1: {
                $i$a$-runCatching-GCPCloudBuildMetricsProvider$getCloudBuildTopic$2 = false;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl30:
                    // 2 sources

                    $this$getCloudBuildTopic_u24lambda_u242 = Result.constructor-impl((Object)((String)v0));
                }
                catch (Throwable $i$a$-runCatching-GCPCloudBuildMetricsProvider$getCloudBuildTopic$2) {
                    $this$getCloudBuildTopic_u24lambda_u242 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-GCPCloudBuildMetricsProvider$getCloudBuildTopic$2));
                }
                var2_5 = $this$getCloudBuildTopic_u24lambda_u242;
                v1 = Result.exceptionOrNull-impl((Object)var2_5);
                if (v1 == null) {
                    v2 = var2_5;
                } else {
                    ex = v1;
                    $i$a$-getOrElse-GCPCloudBuildMetricsProvider$getCloudBuildTopic$3 = false;
                    GCPCloudBuildMetricsProvider.logger.error(ex, (Function0)getCloudBuildTopic.3.1.INSTANCE);
                    v2 = "";
                }
                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public String getName() {
        return "gcp_cloud_build_metrics_provider";
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getMetrics(@NotNull Continuation<? super JsonObject> $completion) {
        if (!($completion instanceof getMetrics.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ GCPCloudBuildMetricsProvider this$0;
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
                var2_5 = "cloudbuild_topic";
                $continuation.L$0 = var2_5;
                $continuation.label = 1;
                v0 = this.getCloudBuildTopic((Continuation<? super String>)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                var2_5 = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                var5_6 = MapsKt.mapOf((Pair)TuplesKt.to((Object)var2_5, (Object)v0));
                return new JsonObject(var5_6);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getCloudBuildTopic(GCPCloudBuildMetricsProvider $this, Continuation $completion) {
        return $this.getCloudBuildTopic((Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ BuildTrigger access$getCloudBuildTrigger(GCPCloudBuildMetricsProvider $this) {
        return $this.getCloudBuildTrigger();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/gcp/GCPCloudBuildMetricsProvider$Companion;", "", "()V", "TRIGGER_NAME_SUFFIX", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

