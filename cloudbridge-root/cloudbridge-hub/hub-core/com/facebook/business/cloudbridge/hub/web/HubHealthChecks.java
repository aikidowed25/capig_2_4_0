/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.infra.core.BuildType
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType
 *  com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionRolloutPolicy
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdatePlan
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HostMetaData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
 *  io.vertx.core.Promise
 *  io.vertx.core.Vertx
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.healthchecks.HealthChecks
 *  io.vertx.ext.healthchecks.Status
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.infra.core.BuildType;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionRolloutPolicy;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdatePlan;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.HostMetaData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import io.vertx.core.Promise;
import io.vertx.core.Vertx;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.healthchecks.HealthChecks;
import io.vertx.ext.healthchecks.Status;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/HubHealthChecks;", "", "vertx", "Lio/vertx/core/Vertx;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "cloudBridgeScopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "automaticUpdateManager", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/AutomaticUpdateManager;", "solutionRolloutPolicy", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionRolloutPolicy;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "(Lio/vertx/core/Vertx;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/infra/solutions/updates/AutomaticUpdateManager;Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionRolloutPolicy;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;)V", "create", "Lio/vertx/ext/healthchecks/HealthChecks;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class HubHealthChecks {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Vertx vertx;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final CloudBridgeScopes cloudBridgeScopes;
    @NotNull
    private final AutomaticUpdateManager automaticUpdateManager;
    @NotNull
    private final SolutionRolloutPolicy solutionRolloutPolicy;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    private static final long LIVENESS_TIMEOUT = 60000L;

    @Inject
    public HubHealthChecks(@NotNull Vertx vertx, @NotNull ClusterMetadata clusterMetadata, @NotNull ConfigAccessor configAccessor, @NotNull CloudBridgeScopes cloudBridgeScopes, @NotNull AutomaticUpdateManager automaticUpdateManager, @NotNull SolutionRolloutPolicy solutionRolloutPolicy, @NotNull AHPConfigFeatures ahpConfigFeatures) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)cloudBridgeScopes, (String)"cloudBridgeScopes");
        Intrinsics.checkNotNullParameter((Object)automaticUpdateManager, (String)"automaticUpdateManager");
        Intrinsics.checkNotNullParameter((Object)solutionRolloutPolicy, (String)"solutionRolloutPolicy");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        this.vertx = vertx;
        this.clusterMetadata = clusterMetadata;
        this.configAccessor = configAccessor;
        this.cloudBridgeScopes = cloudBridgeScopes;
        this.automaticUpdateManager = automaticUpdateManager;
        this.solutionRolloutPolicy = solutionRolloutPolicy;
        this.ahpConfigFeatures = ahpConfigFeatures;
    }

    @NotNull
    public final HealthChecks create() {
        HealthChecks hc = HealthChecks.create((Vertx)this.vertx);
        hc.register("liveness", 60000L, arg_0 -> HubHealthChecks.create$lambda$0(this, arg_0));
        hc.register("readiness", HubHealthChecks::create$lambda$1);
        Intrinsics.checkNotNull((Object)hc);
        return hc;
    }

    private static final void create$lambda$0(HubHealthChecks this$0, Promise it) {
        BuildersKt.launch$default((CoroutineScope)this$0.cloudBridgeScopes.newScope("healthcheck"), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this$0, (Promise<Status>)it, null){
            Object L$0;
            int label;
            final /* synthetic */ HubHealthChecks this$0;
            final /* synthetic */ Promise<Status> $it;
            {
                this.this$0 = $receiver;
                this.$it = $it;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var11_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = HubHealthChecks.access$getConfigAccessor$p(this.this$0).readConfigFast(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)this);
                        if (v0 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        hubConfig = (SolutionsHubConfig)v0;
                        livenessContext = new JsonObject();
                        livenessContext.put("instance_id", (Object)HubHealthChecks.access$getClusterMetadata$p(this.this$0).getInstanceId());
                        livenessContext.put("telemetry_status", (Object)Boxing.boxBoolean((boolean)hubConfig.getShouldUseActiveTelemetry()));
                        livenessContext.put("feature_rollout_status", (Object)Boxing.boxBoolean((boolean)hubConfig.getShouldUseFeatureBasedRollouts()));
                        this.L$0 = livenessContext;
                        this.label = 2;
                        v1 = HubHealthChecks.access$getSolutionRolloutPolicy$p(this.this$0).getRolloutIndex((Continuation)this);
                        if (v1 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl31
                    }
                    case 2: {
                        livenessContext = (JsonObject)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl31:
                        // 2 sources

                        rolloutBucket = ((Number)v1).intValue();
                        livenessContext.put("rollout_bucket", (Object)Boxing.boxInt((int)rolloutBucket));
                        this.L$0 = livenessContext;
                        this.label = 3;
                        v2 = HubHealthChecks.access$getAutomaticUpdateManager$p(this.this$0).getSolutionUpdatePlan(BuiltinSolutionType.FSH, (Continuation)this);
                        if (v2 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl44
                    }
                    case 3: {
                        livenessContext = (JsonObject)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl44:
                        // 2 sources

                        livenessContext.put("automatic_updates_status", (Object)Boxing.boxBoolean((boolean)((automaticUpdatesStatus = ((SolutionUpdatePlan)v2).isAutomatic()) != false)));
                        clusterType = HubHealthChecks.access$getClusterMetadata$p(this.this$0).getClusterType();
                        livenessContext.put("cluster_type", (Object)clusterType);
                        this.L$0 = livenessContext;
                        this.label = 4;
                        v3 = HubHealthChecks.access$getConfigAccessor$p(this.this$0).readConfigFast(Reflection.getOrCreateKotlinClass(HostMetaData.class), (Continuation)this);
                        if (v3 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl59
                    }
                    case 4: {
                        livenessContext = (JsonObject)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl59:
                        // 2 sources

                        hostMetaData = (HostMetaData)v3;
                        livenessContext.put("is_agency_setup", (Object)Boxing.boxBoolean((boolean)hostMetaData.isAgencySetup()));
                        this.L$0 = livenessContext;
                        this.label = 5;
                        v4 = HubHealthChecks.access$getAhpConfigFeatures$p(this.this$0).isSignalsGatewayPlatform((Continuation)this);
                        if (v4 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl72
                    }
                    case 5: {
                        livenessContext = (JsonObject)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl72:
                        // 2 sources

                        livenessContext.put("ahp_enabled", (Object)Boxing.boxBoolean((boolean)((isAHP = ((Boolean)v4).booleanValue()) != false)));
                        this.L$0 = livenessContext;
                        this.label = 6;
                        v5 = HubHealthChecks.access$getAhpConfigFeatures$p(this.this$0).isMigrationCompleted((Continuation)this);
                        if (v5 == var11_2) {
                            return var11_2;
                        }
                        ** GOTO lbl84
                    }
                    case 6: {
                        livenessContext = (JsonObject)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl84:
                        // 2 sources

                        livenessContext.put("fp_migration_completed", (Object)Boxing.boxBoolean((boolean)((isFirstPartyMigrated = ((Boolean)v5).booleanValue()) != false)));
                        if (HubHealthChecks.access$getClusterMetadata$p(this.this$0).getBuildType() == BuildType.DEV) {
                            v6 = HubHealthChecks.Companion.getSystemEnvVar("topDiff");
                            if (v6 == null) {
                                v6 = "unknown";
                            }
                            topDiff = v6;
                            livenessContext.put("top_diff", (Object)topDiff);
                        }
                        livenessContext.put("is_tls_enabled", (Object)Boxing.boxBoolean((boolean)true));
                        this.$it.complete((Object)Status.OK((JsonObject)livenessContext));
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    private static final void create$lambda$1(Promise it) {
        it.complete((Object)Status.OK());
    }

    public static final /* synthetic */ ConfigAccessor access$getConfigAccessor$p(HubHealthChecks $this) {
        return $this.configAccessor;
    }

    public static final /* synthetic */ ClusterMetadata access$getClusterMetadata$p(HubHealthChecks $this) {
        return $this.clusterMetadata;
    }

    public static final /* synthetic */ SolutionRolloutPolicy access$getSolutionRolloutPolicy$p(HubHealthChecks $this) {
        return $this.solutionRolloutPolicy;
    }

    public static final /* synthetic */ AutomaticUpdateManager access$getAutomaticUpdateManager$p(HubHealthChecks $this) {
        return $this.automaticUpdateManager;
    }

    public static final /* synthetic */ AHPConfigFeatures access$getAhpConfigFeatures$p(HubHealthChecks $this) {
        return $this.ahpConfigFeatures;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/HubHealthChecks$Companion;", "", "()V", "LIVENESS_TIMEOUT", "", "getSystemEnvVar", "", "varName", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final String getSystemEnvVar(@NotNull String varName) {
            Intrinsics.checkNotNullParameter((Object)varName, (String)"varName");
            return System.getenv(varName);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

