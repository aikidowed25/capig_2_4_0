/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantSpecificConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfigPerPixel;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantSpecificConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0014\b\u0003\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\nJ\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0007H\u00c6\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010JD\u0010\u0017\u001a\u00020\u00002\u0014\b\u0003\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u00d6\u0003J\b\u0010\u001c\u001a\u00020\u0004H\u0017J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0004H\u00d6\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventBridgeConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantSpecificConfigObject;", "configPerPixel", "", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventBridgeConfigPerPixel;", "generateExternalId", "", "eventEnrichment", "fbLoginIDFlag", "(Ljava/util/Map;ZZLjava/lang/Boolean;)V", "getConfigPerPixel", "()Ljava/util/Map;", "getEventEnrichment", "()Z", "getFbLoginIDFlag", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getGenerateExternalId", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/Map;ZZLjava/lang/Boolean;)Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventBridgeConfig;", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.event-bridge-config.jar-java17"})
public final class EventBridgeConfig
extends TenantSpecificConfigObject {
    @NotNull
    private final Map<String, EventBridgeConfigPerPixel> configPerPixel;
    private final boolean generateExternalId;
    private final boolean eventEnrichment;
    @Nullable
    private final Boolean fbLoginIDFlag;

    public EventBridgeConfig(@JsonProperty(value="CONFIG_PER_PIXEL") @NotNull Map<String, EventBridgeConfigPerPixel> configPerPixel, @JsonProperty(value="GENERATE_EXTERNAL_ID") boolean generateExternalId, @JsonProperty(value="EVENT_ENRICHMENT") boolean eventEnrichment, @JsonProperty(value="FB_LOGIN_ID_FLAG") @Nullable Boolean fbLoginIDFlag) {
        Intrinsics.checkNotNullParameter(configPerPixel, (String)"configPerPixel");
        this.configPerPixel = configPerPixel;
        this.generateExternalId = generateExternalId;
        this.eventEnrichment = eventEnrichment;
        this.fbLoginIDFlag = fbLoginIDFlag;
    }

    public /* synthetic */ EventBridgeConfig(Map map, boolean bl, boolean bl2, Boolean bl3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((n & 2) != 0) {
            bl = false;
        }
        if ((n & 4) != 0) {
            bl2 = false;
        }
        if ((n & 8) != 0) {
            bl3 = null;
        }
        this(map, bl, bl2, bl3);
    }

    @NotNull
    public final Map<String, EventBridgeConfigPerPixel> getConfigPerPixel() {
        return this.configPerPixel;
    }

    public final boolean getGenerateExternalId() {
        return this.generateExternalId;
    }

    public final boolean getEventEnrichment() {
        return this.eventEnrichment;
    }

    @Nullable
    public final Boolean getFbLoginIDFlag() {
        return this.fbLoginIDFlag;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "EVENT_BRIDGE_CONFIG";
    }

    @NotNull
    public final Map<String, EventBridgeConfigPerPixel> component1() {
        return this.configPerPixel;
    }

    public final boolean component2() {
        return this.generateExternalId;
    }

    public final boolean component3() {
        return this.eventEnrichment;
    }

    @Nullable
    public final Boolean component4() {
        return this.fbLoginIDFlag;
    }

    @NotNull
    public final EventBridgeConfig copy(@JsonProperty(value="CONFIG_PER_PIXEL") @NotNull Map<String, EventBridgeConfigPerPixel> configPerPixel, @JsonProperty(value="GENERATE_EXTERNAL_ID") boolean generateExternalId, @JsonProperty(value="EVENT_ENRICHMENT") boolean eventEnrichment, @JsonProperty(value="FB_LOGIN_ID_FLAG") @Nullable Boolean fbLoginIDFlag) {
        Intrinsics.checkNotNullParameter(configPerPixel, (String)"configPerPixel");
        return new EventBridgeConfig(configPerPixel, generateExternalId, eventEnrichment, fbLoginIDFlag);
    }

    public static /* synthetic */ EventBridgeConfig copy$default(EventBridgeConfig eventBridgeConfig, Map map, boolean bl, boolean bl2, Boolean bl3, int n, Object object) {
        if ((n & 1) != 0) {
            map = eventBridgeConfig.configPerPixel;
        }
        if ((n & 2) != 0) {
            bl = eventBridgeConfig.generateExternalId;
        }
        if ((n & 4) != 0) {
            bl2 = eventBridgeConfig.eventEnrichment;
        }
        if ((n & 8) != 0) {
            bl3 = eventBridgeConfig.fbLoginIDFlag;
        }
        return eventBridgeConfig.copy(map, bl, bl2, bl3);
    }

    @NotNull
    public String toString() {
        return "EventBridgeConfig(configPerPixel=" + this.configPerPixel + ", generateExternalId=" + this.generateExternalId + ", eventEnrichment=" + this.eventEnrichment + ", fbLoginIDFlag=" + this.fbLoginIDFlag + ")";
    }

    public int hashCode() {
        int result = ((Object)this.configPerPixel).hashCode();
        result = result * 31 + Boolean.hashCode(this.generateExternalId);
        result = result * 31 + Boolean.hashCode(this.eventEnrichment);
        result = result * 31 + (this.fbLoginIDFlag == null ? 0 : ((Object)this.fbLoginIDFlag).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventBridgeConfig)) {
            return false;
        }
        EventBridgeConfig eventBridgeConfig = (EventBridgeConfig)((Object)other);
        if (!Intrinsics.areEqual(this.configPerPixel, eventBridgeConfig.configPerPixel)) {
            return false;
        }
        if (this.generateExternalId != eventBridgeConfig.generateExternalId) {
            return false;
        }
        if (this.eventEnrichment != eventBridgeConfig.eventEnrichment) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.fbLoginIDFlag, (Object)eventBridgeConfig.fbLoginIDFlag);
    }

    public EventBridgeConfig() {
        this(null, false, false, null, 15, null);
    }
}

