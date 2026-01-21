/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.queue.QueueServiceModule
 *  com.facebook.business.cloudbridge.ratelimit.RateLimitModule
 *  dagger.BindsInstance
 *  dagger.Subcomponent
 *  dagger.Subcomponent$Builder
 *  io.vertx.ext.web.Router
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane.daggers;

import com.facebook.business.cloudbridge.dataplane.DataPlaneScoped;
import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule;
import com.facebook.business.cloudbridge.dataplane.routes.DataPlaneRoutes;
import com.facebook.business.cloudbridge.queue.QueueServiceModule;
import com.facebook.business.cloudbridge.ratelimit.RateLimitModule;
import dagger.BindsInstance;
import dagger.Subcomponent;
import io.vertx.ext.web.Router;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@DataPlaneScoped
@Subcomponent(modules={DataPlaneModule.class, QueueServiceModule.class, RateLimitModule.class})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/daggers/DataPlaneComponent;", "", "dataPlaneRoutes", "Lcom/facebook/business/cloudbridge/dataplane/routes/DataPlaneRoutes;", "Builder", "signals.cloudbridge.v2.apps.pipeline-app.jar-java17"})
public interface DataPlaneComponent {
    @NotNull
    public DataPlaneRoutes dataPlaneRoutes();

    @Subcomponent.Builder
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005H'\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/daggers/DataPlaneComponent$Builder;", "", "build", "Lcom/facebook/business/cloudbridge/dataplane/daggers/DataPlaneComponent;", "router", "Lio/vertx/ext/web/Router;", "signals.cloudbridge.v2.apps.pipeline-app.jar-java17"})
    public static interface Builder {
        @BindsInstance
        @NotNull
        public Builder router(@NotNull Router var1);

        @NotNull
        public DataPlaneComponent build();
    }
}

