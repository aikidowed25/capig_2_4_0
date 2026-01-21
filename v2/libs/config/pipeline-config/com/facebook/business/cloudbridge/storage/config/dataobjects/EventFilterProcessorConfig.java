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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B%\u0012\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J)\u0010\f\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0004H\u00d6\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventFilterProcessorConfig;", "", "blockedEventTypes", "", "", "blockedDomains", "(Ljava/util/List;Ljava/util/List;)V", "getBlockedDomains", "()Ljava/util/List;", "getBlockedEventTypes", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.config.pipeline-config.jar-java17"})
public final class EventFilterProcessorConfig {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final List<String> blockedEventTypes;
    @NotNull
    private final List<String> blockedDomains;

    public EventFilterProcessorConfig(@JsonProperty(value="BLOCKED_EVENT_TYPES") @NotNull List<String> blockedEventTypes, @JsonProperty(value="BLOCKED_DOMAINS") @NotNull List<String> blockedDomains) {
        Intrinsics.checkNotNullParameter(blockedEventTypes, (String)"blockedEventTypes");
        Intrinsics.checkNotNullParameter(blockedDomains, (String)"blockedDomains");
        this.blockedEventTypes = blockedEventTypes;
        this.blockedDomains = blockedDomains;
    }

    public /* synthetic */ EventFilterProcessorConfig(List list, List list2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 2) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        this(list, list2);
    }

    @NotNull
    public final List<String> getBlockedEventTypes() {
        return this.blockedEventTypes;
    }

    @NotNull
    public final List<String> getBlockedDomains() {
        return this.blockedDomains;
    }

    @NotNull
    public final List<String> component1() {
        return this.blockedEventTypes;
    }

    @NotNull
    public final List<String> component2() {
        return this.blockedDomains;
    }

    @NotNull
    public final EventFilterProcessorConfig copy(@JsonProperty(value="BLOCKED_EVENT_TYPES") @NotNull List<String> blockedEventTypes, @JsonProperty(value="BLOCKED_DOMAINS") @NotNull List<String> blockedDomains) {
        Intrinsics.checkNotNullParameter(blockedEventTypes, (String)"blockedEventTypes");
        Intrinsics.checkNotNullParameter(blockedDomains, (String)"blockedDomains");
        return new EventFilterProcessorConfig(blockedEventTypes, blockedDomains);
    }

    public static /* synthetic */ EventFilterProcessorConfig copy$default(EventFilterProcessorConfig eventFilterProcessorConfig, List list, List list2, int n, Object object) {
        if ((n & 1) != 0) {
            list = eventFilterProcessorConfig.blockedEventTypes;
        }
        if ((n & 2) != 0) {
            list2 = eventFilterProcessorConfig.blockedDomains;
        }
        return eventFilterProcessorConfig.copy(list, list2);
    }

    @NotNull
    public String toString() {
        return "EventFilterProcessorConfig(blockedEventTypes=" + this.blockedEventTypes + ", blockedDomains=" + this.blockedDomains + ")";
    }

    public int hashCode() {
        int result = ((Object)this.blockedEventTypes).hashCode();
        result = result * 31 + ((Object)this.blockedDomains).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventFilterProcessorConfig)) {
            return false;
        }
        EventFilterProcessorConfig eventFilterProcessorConfig = (EventFilterProcessorConfig)other;
        if (!Intrinsics.areEqual(this.blockedEventTypes, eventFilterProcessorConfig.blockedEventTypes)) {
            return false;
        }
        return Intrinsics.areEqual(this.blockedDomains, eventFilterProcessorConfig.blockedDomains);
    }

    public EventFilterProcessorConfig() {
        this(null, null, 3, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventFilterProcessorConfig$Companion;", "", "()V", "getKey", "", "signals.cloudbridge.v2.libs.config.pipeline-config.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String getKey() {
            return "EVENT_FILTER_PROCESSOR_CONFIG";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

