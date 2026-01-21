/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.web.metrics;

import com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage;
import com.facebook.business.cloudbridge.hub.web.metrics.CloudbridgeMetricsTelemetryPayload;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/metrics/CloudbridgeMetricsTelemetryTransformer;", "", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "SYSTEM_VERSION", "", "getClusterMetadata", "()Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "createPayload", "Lcom/facebook/business/cloudbridge/commons/activeTelemetry/TelemetryMessage;", "Lcom/facebook/business/cloudbridge/hub/web/metrics/CloudbridgeMetricsTelemetryPayload;", "currentInterval", "Ljava/time/Instant;", "metrics", "", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudbridgeMetricsTelemetryTransformer {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final String SYSTEM_VERSION;
    @NotNull
    public static final String SYSTEM = "METRICS";
    @NotNull
    public static final String PAYLOAD_VERSION = "metrics-payload-v1";

    @Inject
    public CloudbridgeMetricsTelemetryTransformer(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.clusterMetadata = clusterMetadata;
        this.SYSTEM_VERSION = "metrics-" + this.clusterMetadata.getAppVersion();
    }

    @NotNull
    public final ClusterMetadata getClusterMetadata() {
        return this.clusterMetadata;
    }

    @NotNull
    public final TelemetryMessage<CloudbridgeMetricsTelemetryPayload> createPayload(@NotNull Instant currentInterval, @NotNull Map<String, String> metrics) {
        Intrinsics.checkNotNullParameter((Object)currentInterval, (String)"currentInterval");
        Intrinsics.checkNotNullParameter(metrics, (String)"metrics");
        CloudbridgeMetricsTelemetryPayload payload2 = new CloudbridgeMetricsTelemetryPayload(metrics);
        String string = this.SYSTEM_VERSION;
        String string2 = String.valueOf(currentInterval.getEpochSecond());
        List list = CollectionsKt.emptyList();
        return new TelemetryMessage(SYSTEM, string, string2, PAYLOAD_VERSION, list, (Object)payload2);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/metrics/CloudbridgeMetricsTelemetryTransformer$Companion;", "", "()V", "PAYLOAD_VERSION", "", "SYSTEM", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

