/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.infra.core;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/ClusterDataServiceConfigs;", "", "()V", "CODEBUILD_CONFIG", "", "SYSTEM_ADMIN_CREATION_CONFIG", "APP_RUNNER_CONFIG", "EVENT_BRIDGE_SCHEDULER_CONFIG", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public final class ClusterDataServiceConfigs {
    @NotNull
    public static final ClusterDataServiceConfigs INSTANCE = new ClusterDataServiceConfigs();
    @NotNull
    public static final String SYSTEM_ADMIN_CREATION_CONFIG = "ADMIN_CONFIG";
    @NotNull
    public static final String CODEBUILD_CONFIG = "CODEBUILD_CONFIG";

    private ClusterDataServiceConfigs() {
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/ClusterDataServiceConfigs$APP_RUNNER_CONFIG;", "", "()V", "CAPIG_SERVICE_ARN", "", "configName", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
    public static final class APP_RUNNER_CONFIG {
        @NotNull
        public static final APP_RUNNER_CONFIG INSTANCE = new APP_RUNNER_CONFIG();
        @NotNull
        public static final String configName = "APPRUNNER_CONFIG";
        @NotNull
        public static final String CAPIG_SERVICE_ARN = "CAPIG_SERVICE_ARN";

        private APP_RUNNER_CONFIG() {
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/ClusterDataServiceConfigs$EVENT_BRIDGE_SCHEDULER_CONFIG;", "", "()V", "SCHEDULER_ENABLED", "", "configName", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
    public static final class EVENT_BRIDGE_SCHEDULER_CONFIG {
        @NotNull
        public static final EVENT_BRIDGE_SCHEDULER_CONFIG INSTANCE = new EVENT_BRIDGE_SCHEDULER_CONFIG();
        @NotNull
        public static final String configName = "EVENT_BRIDGE_SCHEDULER_CONFIG";
        @NotNull
        public static final String SCHEDULER_ENABLED = "SCHEDULER_ENABLED";

        private EVENT_BRIDGE_SCHEDULER_CONFIG() {
        }
    }
}

