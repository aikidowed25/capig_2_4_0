/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageDao
 *  com.facebook.business.cloudbridge.infra.core.BuildType
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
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
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageDao;
import com.facebook.business.cloudbridge.infra.core.BuildType;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/CapigHealthChecks;", "", "vertx", "Lio/vertx/core/Vertx;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "cloudBridgeScopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configImageDao", "Lcom/facebook/business/cloudbridge/dao/cache/ConfigImageDao;", "(Lio/vertx/core/Vertx;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/dao/cache/ConfigImageDao;)V", "create", "Lio/vertx/ext/healthchecks/HealthChecks;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
public final class CapigHealthChecks {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Vertx vertx;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final CloudBridgeScopes cloudBridgeScopes;
    @NotNull
    private final ConfigImageDao configImageDao;

    @Inject
    public CapigHealthChecks(@NotNull Vertx vertx, @NotNull ClusterMetadata clusterMetadata, @NotNull CloudBridgeScopes cloudBridgeScopes, @NotNull ConfigImageDao configImageDao) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)cloudBridgeScopes, (String)"cloudBridgeScopes");
        Intrinsics.checkNotNullParameter((Object)configImageDao, (String)"configImageDao");
        this.vertx = vertx;
        this.clusterMetadata = clusterMetadata;
        this.cloudBridgeScopes = cloudBridgeScopes;
        this.configImageDao = configImageDao;
    }

    @NotNull
    public final HealthChecks create() {
        HealthChecks hc = HealthChecks.create((Vertx)this.vertx);
        hc.register("liveness", arg_0 -> CapigHealthChecks.create$lambda$0(this, arg_0));
        hc.register("readiness", arg_0 -> CapigHealthChecks.create$lambda$1(this, arg_0));
        Intrinsics.checkNotNull((Object)hc);
        return hc;
    }

    private static final void create$lambda$0(CapigHealthChecks this$0, Promise it) {
        BuildersKt.launch$default((CoroutineScope)this$0.cloudBridgeScopes.newScope("healthcheck"), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this$0, (Promise<Status>)it, null){
            int label;
            final /* synthetic */ CapigHealthChecks this$0;
            final /* synthetic */ Promise<Status> $it;
            {
                this.this$0 = $receiver;
                this.$it = $it;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        JsonObject livenessContext = new JsonObject();
                        if (CapigHealthChecks.access$getClusterMetadata$p(this.this$0).getBuildType() == BuildType.DEV) {
                            String string = CapigHealthChecks.Companion.getSystemEnvVar("topDiff");
                            if (string == null) {
                                string = "unknown";
                            }
                            String topDiff = string;
                            livenessContext.put("top_diff", (Object)topDiff);
                        }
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

    private static final void create$lambda$1(CapigHealthChecks this$0, Promise it) {
        if (this$0.configImageDao.isConfigImageLoadSuccessful()) {
            it.complete((Object)Status.OK());
        } else {
            it.complete((Object)Status.KO((JsonObject)new JsonObject().put("error", (Object)"Config image load failed")));
        }
    }

    public static final /* synthetic */ ClusterMetadata access$getClusterMetadata$p(CapigHealthChecks $this) {
        return $this.clusterMetadata;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/CapigHealthChecks$Companion;", "", "()V", "getSystemEnvVar", "", "varName", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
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

