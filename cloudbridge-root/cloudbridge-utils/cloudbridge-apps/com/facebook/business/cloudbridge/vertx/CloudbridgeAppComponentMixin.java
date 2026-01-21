/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import com.facebook.business.cloudbridge.vertx.CloudbridgeApplication;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00052\u00020\u0001:\u0002\u0004\u0005J\b\u0010\u0002\u001a\u00020\u0003H&\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/vertx/CloudbridgeAppComponentMixin;", "", "application", "Lcom/facebook/business/cloudbridge/vertx/CloudbridgeApplication;", "BuilderMixin", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-apps.jar-java17"})
public interface CloudbridgeAppComponentMixin {
    @NotNull
    public static final Companion Companion = com.facebook.business.cloudbridge.vertx.CloudbridgeAppComponentMixin$Companion.$$INSTANCE;
    @NotNull
    public static final String MAIN_VERTICLE_NAME = "main verticle";

    @NotNull
    public CloudbridgeApplication application();

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/vertx/CloudbridgeAppComponentMixin$BuilderMixin;", "T", "", "cloudbridgeAppSupportModule", "Lcom/facebook/business/cloudbridge/vertx/CloudbridgeAppSupportModule;", "(Lcom/facebook/business/cloudbridge/vertx/CloudbridgeAppSupportModule;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-apps.jar-java17"})
    public static interface BuilderMixin<T> {
        public T cloudbridgeAppSupportModule(@NotNull CloudbridgeAppSupportModule var1);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/vertx/CloudbridgeAppComponentMixin$Companion;", "", "()V", "MAIN_VERTICLE_NAME", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-apps.jar-java17"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE;
        @NotNull
        public static final String MAIN_VERTICLE_NAME = "main verticle";

        private Companion() {
        }

        static {
            $$INSTANCE = new Companion();
        }
    }
}

