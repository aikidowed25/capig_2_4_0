/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.BuildType
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  io.vertx.core.Promise
 *  io.vertx.core.Vertx
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.healthchecks.HealthChecks
 *  io.vertx.ext.healthchecks.Status
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.producer;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.BuildType;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import io.vertx.core.Promise;
import io.vertx.core.Vertx;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.healthchecks.HealthChecks;
import io.vertx.ext.healthchecks.Status;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/producer/ProducerHealthChecks;", "", "vertx", "Lio/vertx/core/Vertx;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "cloudBridgeScopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lio/vertx/core/Vertx;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "create", "Lio/vertx/ext/healthchecks/HealthChecks;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-producer.producer-app.jar-java17"})
public final class ProducerHealthChecks {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Vertx vertx;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final CloudBridgeScopes cloudBridgeScopes;

    @Inject
    public ProducerHealthChecks(@NotNull Vertx vertx, @NotNull ClusterMetadata clusterMetadata, @NotNull CloudBridgeScopes cloudBridgeScopes) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)cloudBridgeScopes, (String)"cloudBridgeScopes");
        this.vertx = vertx;
        this.clusterMetadata = clusterMetadata;
        this.cloudBridgeScopes = cloudBridgeScopes;
    }

    @NotNull
    public final HealthChecks create() {
        HealthChecks hc = HealthChecks.create((Vertx)this.vertx);
        JsonObject livenessContext = new JsonObject();
        hc.register("liveness", arg_0 -> ProducerHealthChecks.create$lambda$0(this, livenessContext, arg_0));
        hc.register("readiness", ProducerHealthChecks::create$lambda$1);
        Intrinsics.checkNotNull((Object)hc);
        return hc;
    }

    private static final void create$lambda$0(ProducerHealthChecks this$0, JsonObject $livenessContext, Promise it) {
        BuildersKt.launch$default((CoroutineScope)this$0.cloudBridgeScopes.newScope("healthcheck"), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this$0, $livenessContext, (Promise<Status>)it, null){
            int label;
            final /* synthetic */ ProducerHealthChecks this$0;
            final /* synthetic */ JsonObject $livenessContext;
            final /* synthetic */ Promise<Status> $it;
            {
                this.this$0 = $receiver;
                this.$livenessContext = $livenessContext;
                this.$it = $it;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        if (ProducerHealthChecks.access$getClusterMetadata$p(this.this$0).getBuildType() == BuildType.DEV) {
                            String string = ProducerHealthChecks.Companion.getSystemEnvVar("topDiff");
                            if (string == null) {
                                string = "unknown";
                            }
                            String topDiff = string;
                            this.$livenessContext.put("top_diff", (Object)topDiff);
                        }
                        this.$it.complete((Object)Status.OK((JsonObject)this.$livenessContext));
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

    public static final /* synthetic */ ClusterMetadata access$getClusterMetadata$p(ProducerHealthChecks $this) {
        return $this.clusterMetadata;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/producer/ProducerHealthChecks$Companion;", "", "()V", "getSystemEnvVar", "", "varName", "signals.cloudbridge.cloudbridge-root.cloudbridge-producer.producer-app.jar-java17"})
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

