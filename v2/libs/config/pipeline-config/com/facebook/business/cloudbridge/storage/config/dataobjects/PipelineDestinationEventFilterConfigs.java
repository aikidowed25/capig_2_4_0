/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0015\u0012\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0004H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineDestinationEventFilterConfigs;", "", "pipelineDestinationBlockedEvents", "", "", "(Ljava/util/List;)V", "getPipelineDestinationBlockedEvents", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.config.pipeline-config.jar-java17"})
public final class PipelineDestinationEventFilterConfigs {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final List<String> pipelineDestinationBlockedEvents;

    public PipelineDestinationEventFilterConfigs(@JsonProperty(value="PIPELINE_DESTINATION_BLOCKED_EVENTS") @NotNull List<String> pipelineDestinationBlockedEvents) {
        Intrinsics.checkNotNullParameter(pipelineDestinationBlockedEvents, (String)"pipelineDestinationBlockedEvents");
        this.pipelineDestinationBlockedEvents = pipelineDestinationBlockedEvents;
    }

    public /* synthetic */ PipelineDestinationEventFilterConfigs(List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(list);
    }

    @NotNull
    public final List<String> getPipelineDestinationBlockedEvents() {
        return this.pipelineDestinationBlockedEvents;
    }

    @NotNull
    public final List<String> component1() {
        return this.pipelineDestinationBlockedEvents;
    }

    @NotNull
    public final PipelineDestinationEventFilterConfigs copy(@JsonProperty(value="PIPELINE_DESTINATION_BLOCKED_EVENTS") @NotNull List<String> pipelineDestinationBlockedEvents) {
        Intrinsics.checkNotNullParameter(pipelineDestinationBlockedEvents, (String)"pipelineDestinationBlockedEvents");
        return new PipelineDestinationEventFilterConfigs(pipelineDestinationBlockedEvents);
    }

    public static /* synthetic */ PipelineDestinationEventFilterConfigs copy$default(PipelineDestinationEventFilterConfigs pipelineDestinationEventFilterConfigs, List list, int n, Object object) {
        if ((n & 1) != 0) {
            list = pipelineDestinationEventFilterConfigs.pipelineDestinationBlockedEvents;
        }
        return pipelineDestinationEventFilterConfigs.copy(list);
    }

    @NotNull
    public String toString() {
        return "PipelineDestinationEventFilterConfigs(pipelineDestinationBlockedEvents=" + this.pipelineDestinationBlockedEvents + ")";
    }

    public int hashCode() {
        return ((Object)this.pipelineDestinationBlockedEvents).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipelineDestinationEventFilterConfigs)) {
            return false;
        }
        PipelineDestinationEventFilterConfigs pipelineDestinationEventFilterConfigs = (PipelineDestinationEventFilterConfigs)other;
        return Intrinsics.areEqual(this.pipelineDestinationBlockedEvents, pipelineDestinationEventFilterConfigs.pipelineDestinationBlockedEvents);
    }

    public PipelineDestinationEventFilterConfigs() {
        this(null, 1, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineDestinationEventFilterConfigs$Companion;", "", "()V", "getKey", "", "signals.cloudbridge.v2.libs.config.pipeline-config.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String getKey() {
            return "PIPELINE_DESTINATION_LEVEL_FILTER_CONFIG";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

