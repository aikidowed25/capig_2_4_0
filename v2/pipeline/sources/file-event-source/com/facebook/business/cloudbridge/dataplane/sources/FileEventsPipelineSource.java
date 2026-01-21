/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.pipeline.api.PipelineSource
 *  com.facebook.business.pipeline.api.PipelineSource$DefaultImpls
 *  io.vertx.core.Vertx
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.sources;

import com.facebook.business.cloudbridge.dataplane.FileEventsHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.pipeline.api.PipelineSource;
import io.vertx.core.Vertx;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/sources/FileEventsPipelineSource;", "Lcom/facebook/business/pipeline/api/PipelineSource;", "vertx", "Lio/vertx/core/Vertx;", "handler", "Lcom/facebook/business/cloudbridge/dataplane/FileEventsHandler;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lio/vertx/core/Vertx;Lcom/facebook/business/cloudbridge/dataplane/FileEventsHandler;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "addRoutes", "", "router", "Lio/vertx/ext/web/openapi/router/RouterBuilder;", "(Lio/vertx/ext/web/openapi/router/RouterBuilder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.file-event-source.jar-java17"})
public final class FileEventsPipelineSource
implements PipelineSource {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Vertx vertx;
    @NotNull
    private final FileEventsHandler handler;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    public static final long POLLING_TIME_INTERVAL_MS = 3600000L;
    public static final long RUN_ONCE_INTERVAL_MS = 60000L;
    @NotNull
    public static final String OFFLINE_FEATURE_NAME = "Offline";
    @NotNull
    public static final String OFFLINE_ENABLED = "offlineBeta";

    @Inject
    public FileEventsPipelineSource(@NotNull Vertx vertx, @NotNull FileEventsHandler handler, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)handler, (String)"handler");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.vertx = vertx;
        this.handler = handler;
        this.clusterMetadata = clusterMetadata;
    }

    @Nullable
    public Object start(@NotNull Continuation<? super Unit> $completion) {
        if (this.clusterMetadata.getClusterType() != ClusterType.AWS_APPRUNNER) {
            this.vertx.setPeriodic(60000L, arg_0 -> FileEventsPipelineSource.start$lambda$0(this, arg_0));
            this.vertx.setPeriodic(3600000L, arg_0 -> FileEventsPipelineSource.start$lambda$1(this, arg_0));
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public Object addRoutes(@NotNull RouterBuilder router, @NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PipelineSource.DefaultImpls.stop((PipelineSource)this, $completion);
    }

    private static final void start$lambda$0(FileEventsPipelineSource this$0, Long it) {
        this$0.handler.handleOnce();
    }

    private static final void start$lambda$1(FileEventsPipelineSource this$0, Long it) {
        FileEventsHandler fileEventsHandler = this$0.handler;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        FileEventsHandler.handle$default(fileEventsHandler, string, false, 2, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/sources/FileEventsPipelineSource$Companion;", "", "()V", "OFFLINE_ENABLED", "", "OFFLINE_FEATURE_NAME", "POLLING_TIME_INTERVAL_MS", "", "RUN_ONCE_INTERVAL_MS", "signals.cloudbridge.v2.pipeline.sources.file-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

