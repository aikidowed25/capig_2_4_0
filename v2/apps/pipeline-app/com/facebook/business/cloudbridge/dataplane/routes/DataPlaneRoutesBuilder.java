/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.ext.web.Router
 *  javax.inject.Inject
 *  javax.inject.Provider
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane.routes;

import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneComponent;
import com.facebook.business.cloudbridge.dataplane.routes.DataPlaneRoutes;
import io.vertx.ext.web.Router;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/DataPlaneRoutesBuilder;", "", "subcomponentProvider", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/dataplane/daggers/DataPlaneComponent$Builder;", "(Ljavax/inject/Provider;)V", "build", "Lcom/facebook/business/cloudbridge/dataplane/routes/DataPlaneRoutes;", "router", "Lio/vertx/ext/web/Router;", "signals.cloudbridge.v2.apps.pipeline-app.jar-java17"})
public final class DataPlaneRoutesBuilder {
    @NotNull
    private final Provider<DataPlaneComponent.Builder> subcomponentProvider;

    @Inject
    public DataPlaneRoutesBuilder(@NotNull Provider<DataPlaneComponent.Builder> subcomponentProvider) {
        Intrinsics.checkNotNullParameter(subcomponentProvider, (String)"subcomponentProvider");
        this.subcomponentProvider = subcomponentProvider;
    }

    @NotNull
    public final DataPlaneRoutes build(@NotNull Router router) {
        Intrinsics.checkNotNullParameter((Object)router, (String)"router");
        DataPlaneComponent capigPipelineComponent = ((DataPlaneComponent.Builder)this.subcomponentProvider.get()).router(router).build();
        return capigPipelineComponent.dataPlaneRoutes();
    }
}

