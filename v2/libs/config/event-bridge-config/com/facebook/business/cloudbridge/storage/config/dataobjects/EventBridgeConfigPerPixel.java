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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0006H\u00d6\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventBridgeConfigPerPixel;", "", "enabled", "", "blockedEventTypes", "", "", "blockedDomains", "(ZLjava/util/List;Ljava/util/List;)V", "getBlockedDomains", "()Ljava/util/List;", "getBlockedEventTypes", "getEnabled", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.event-bridge-config.jar-java17"})
public final class EventBridgeConfigPerPixel {
    private final boolean enabled;
    @NotNull
    private final List<String> blockedEventTypes;
    @NotNull
    private final List<String> blockedDomains;

    public EventBridgeConfigPerPixel(@JsonProperty(value="ENABLED") boolean enabled, @JsonProperty(value="BLOCKED_EVENT_TYPES") @NotNull List<String> blockedEventTypes, @JsonProperty(value="BLOCKED_DOMAINS") @NotNull List<String> blockedDomains) {
        Intrinsics.checkNotNullParameter(blockedEventTypes, (String)"blockedEventTypes");
        Intrinsics.checkNotNullParameter(blockedDomains, (String)"blockedDomains");
        this.enabled = enabled;
        this.blockedEventTypes = blockedEventTypes;
        this.blockedDomains = blockedDomains;
    }

    public /* synthetic */ EventBridgeConfigPerPixel(boolean bl, List list, List list2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 4) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        this(bl, list, list2);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final List<String> getBlockedEventTypes() {
        return this.blockedEventTypes;
    }

    @NotNull
    public final List<String> getBlockedDomains() {
        return this.blockedDomains;
    }

    public final boolean component1() {
        return this.enabled;
    }

    @NotNull
    public final List<String> component2() {
        return this.blockedEventTypes;
    }

    @NotNull
    public final List<String> component3() {
        return this.blockedDomains;
    }

    @NotNull
    public final EventBridgeConfigPerPixel copy(@JsonProperty(value="ENABLED") boolean enabled, @JsonProperty(value="BLOCKED_EVENT_TYPES") @NotNull List<String> blockedEventTypes, @JsonProperty(value="BLOCKED_DOMAINS") @NotNull List<String> blockedDomains) {
        Intrinsics.checkNotNullParameter(blockedEventTypes, (String)"blockedEventTypes");
        Intrinsics.checkNotNullParameter(blockedDomains, (String)"blockedDomains");
        return new EventBridgeConfigPerPixel(enabled, blockedEventTypes, blockedDomains);
    }

    public static /* synthetic */ EventBridgeConfigPerPixel copy$default(EventBridgeConfigPerPixel eventBridgeConfigPerPixel, boolean bl, List list, List list2, int n, Object object) {
        if ((n & 1) != 0) {
            bl = eventBridgeConfigPerPixel.enabled;
        }
        if ((n & 2) != 0) {
            list = eventBridgeConfigPerPixel.blockedEventTypes;
        }
        if ((n & 4) != 0) {
            list2 = eventBridgeConfigPerPixel.blockedDomains;
        }
        return eventBridgeConfigPerPixel.copy(bl, list, list2);
    }

    @NotNull
    public String toString() {
        return "EventBridgeConfigPerPixel(enabled=" + this.enabled + ", blockedEventTypes=" + this.blockedEventTypes + ", blockedDomains=" + this.blockedDomains + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.enabled);
        result = result * 31 + ((Object)this.blockedEventTypes).hashCode();
        result = result * 31 + ((Object)this.blockedDomains).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventBridgeConfigPerPixel)) {
            return false;
        }
        EventBridgeConfigPerPixel eventBridgeConfigPerPixel = (EventBridgeConfigPerPixel)other;
        if (this.enabled != eventBridgeConfigPerPixel.enabled) {
            return false;
        }
        if (!Intrinsics.areEqual(this.blockedEventTypes, eventBridgeConfigPerPixel.blockedEventTypes)) {
            return false;
        }
        return Intrinsics.areEqual(this.blockedDomains, eventBridgeConfigPerPixel.blockedDomains);
    }

    public EventBridgeConfigPerPixel() {
        this(false, null, null, 7, null);
    }
}

