/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.activeTelemetry;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0014\b\u0001\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0006J\u0015\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0004H\u00c6\u0003J)\u0010\r\u001a\u00020\u00002\u0014\b\u0003\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0004H\u00d6\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/activeTelemetry/LogsTelemetryPayload;", "", "containerLogs", "", "", "feedbackID", "(Ljava/util/Map;Ljava/lang/String;)V", "getContainerLogs", "()Ljava/util/Map;", "getFeedbackID", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class LogsTelemetryPayload {
    @NotNull
    private final Map<String, String> containerLogs;
    @NotNull
    private final String feedbackID;

    public LogsTelemetryPayload(@JsonProperty(value="container_logs") @NotNull Map<String, String> containerLogs, @JsonProperty(value="feedback_id") @NotNull String feedbackID) {
        Intrinsics.checkNotNullParameter(containerLogs, (String)"containerLogs");
        Intrinsics.checkNotNullParameter((Object)feedbackID, (String)"feedbackID");
        this.containerLogs = containerLogs;
        this.feedbackID = feedbackID;
    }

    @NotNull
    public final Map<String, String> getContainerLogs() {
        return this.containerLogs;
    }

    @NotNull
    public final String getFeedbackID() {
        return this.feedbackID;
    }

    @NotNull
    public final Map<String, String> component1() {
        return this.containerLogs;
    }

    @NotNull
    public final String component2() {
        return this.feedbackID;
    }

    @NotNull
    public final LogsTelemetryPayload copy(@JsonProperty(value="container_logs") @NotNull Map<String, String> containerLogs, @JsonProperty(value="feedback_id") @NotNull String feedbackID) {
        Intrinsics.checkNotNullParameter(containerLogs, (String)"containerLogs");
        Intrinsics.checkNotNullParameter((Object)feedbackID, (String)"feedbackID");
        return new LogsTelemetryPayload(containerLogs, feedbackID);
    }

    public static /* synthetic */ LogsTelemetryPayload copy$default(LogsTelemetryPayload logsTelemetryPayload, Map map, String string, int n, Object object) {
        if ((n & 1) != 0) {
            map = logsTelemetryPayload.containerLogs;
        }
        if ((n & 2) != 0) {
            string = logsTelemetryPayload.feedbackID;
        }
        return logsTelemetryPayload.copy(map, string);
    }

    @NotNull
    public String toString() {
        return "LogsTelemetryPayload(containerLogs=" + this.containerLogs + ", feedbackID=" + this.feedbackID + ")";
    }

    public int hashCode() {
        int result2 = ((Object)this.containerLogs).hashCode();
        result2 = result2 * 31 + this.feedbackID.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogsTelemetryPayload)) {
            return false;
        }
        LogsTelemetryPayload logsTelemetryPayload = (LogsTelemetryPayload)other;
        if (!Intrinsics.areEqual(this.containerLogs, logsTelemetryPayload.containerLogs)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.feedbackID, (Object)logsTelemetryPayload.feedbackID);
    }
}

