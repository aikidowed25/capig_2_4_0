/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.openbridge;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f\u00a2\u0006\u0002\u0010\u0010J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fH\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0092\u0001\u0010+\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00072\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000fH\u00c6\u0001\u00a2\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010/\u001a\u000200H\u00d6\u0001J\t\u00101\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\r\u0010\u001aR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014\u00a8\u00062"}, d2={"Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeConfig;", "", "id", "", "pixelId", "endpoint", "active", "", "fallbackDomain", "instanceId", "destinationId", "sgwAccountId", "instanceVersion", "isSGWPixelFromMetaPixel", "pixelBrowserAgent", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "getActive", "()Z", "getDestinationId", "()Ljava/lang/String;", "getEndpoint", "getFallbackDomain", "getId", "getInstanceId", "getInstanceVersion", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPixelBrowserAgent", "()Ljava/util/List;", "getPixelId", "getSgwAccountId", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeConfig;", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.common.openbridge-client.jar-java17"})
public final class OpenBridgeConfig {
    @NotNull
    private final String id;
    @NotNull
    private final String pixelId;
    @Nullable
    private final String endpoint;
    private final boolean active;
    @Nullable
    private final String fallbackDomain;
    @Nullable
    private final String instanceId;
    @Nullable
    private final String destinationId;
    @Nullable
    private final String sgwAccountId;
    @Nullable
    private final String instanceVersion;
    @Nullable
    private final Boolean isSGWPixelFromMetaPixel;
    @Nullable
    private final List<String> pixelBrowserAgent;

    public OpenBridgeConfig(@JsonProperty(value="id") @NotNull String id, @JsonProperty(value="pixel_id") @NotNull String pixelId, @JsonProperty(value="endpoint") @Nullable String endpoint, @JsonProperty(value="active") boolean active, @JsonProperty(value="fallback_domain") @Nullable String fallbackDomain, @JsonProperty(value="instance_id") @Nullable String instanceId, @JsonProperty(value="destination_id") @Nullable String destinationId, @JsonProperty(value="sgw_account_id") @Nullable String sgwAccountId, @JsonProperty(value="instance_version") @Nullable String instanceVersion, @JsonProperty(value="is_sgw_pixel_from_meta_pixel") @Nullable Boolean isSGWPixelFromMetaPixel, @JsonProperty(value="browser_agent") @Nullable List<String> pixelBrowserAgent) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        this.id = id;
        this.pixelId = pixelId;
        this.endpoint = endpoint;
        this.active = active;
        this.fallbackDomain = fallbackDomain;
        this.instanceId = instanceId;
        this.destinationId = destinationId;
        this.sgwAccountId = sgwAccountId;
        this.instanceVersion = instanceVersion;
        this.isSGWPixelFromMetaPixel = isSGWPixelFromMetaPixel;
        this.pixelBrowserAgent = pixelBrowserAgent;
    }

    public /* synthetic */ OpenBridgeConfig(String string, String string2, String string3, boolean bl, String string4, String string5, String string6, String string7, String string8, Boolean bl2, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            string3 = null;
        }
        if ((n & 0x10) != 0) {
            string4 = null;
        }
        if ((n & 0x20) != 0) {
            string5 = null;
        }
        if ((n & 0x40) != 0) {
            string6 = null;
        }
        if ((n & 0x80) != 0) {
            string7 = null;
        }
        if ((n & 0x100) != 0) {
            string8 = null;
        }
        if ((n & 0x200) != 0) {
            bl2 = null;
        }
        if ((n & 0x400) != 0) {
            list = null;
        }
        this(string, string2, string3, bl, string4, string5, string6, string7, string8, bl2, list);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getPixelId() {
        return this.pixelId;
    }

    @Nullable
    public final String getEndpoint() {
        return this.endpoint;
    }

    public final boolean getActive() {
        return this.active;
    }

    @Nullable
    public final String getFallbackDomain() {
        return this.fallbackDomain;
    }

    @Nullable
    public final String getInstanceId() {
        return this.instanceId;
    }

    @Nullable
    public final String getDestinationId() {
        return this.destinationId;
    }

    @Nullable
    public final String getSgwAccountId() {
        return this.sgwAccountId;
    }

    @Nullable
    public final String getInstanceVersion() {
        return this.instanceVersion;
    }

    @Nullable
    public final Boolean isSGWPixelFromMetaPixel() {
        return this.isSGWPixelFromMetaPixel;
    }

    @Nullable
    public final List<String> getPixelBrowserAgent() {
        return this.pixelBrowserAgent;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.pixelId;
    }

    @Nullable
    public final String component3() {
        return this.endpoint;
    }

    public final boolean component4() {
        return this.active;
    }

    @Nullable
    public final String component5() {
        return this.fallbackDomain;
    }

    @Nullable
    public final String component6() {
        return this.instanceId;
    }

    @Nullable
    public final String component7() {
        return this.destinationId;
    }

    @Nullable
    public final String component8() {
        return this.sgwAccountId;
    }

    @Nullable
    public final String component9() {
        return this.instanceVersion;
    }

    @Nullable
    public final Boolean component10() {
        return this.isSGWPixelFromMetaPixel;
    }

    @Nullable
    public final List<String> component11() {
        return this.pixelBrowserAgent;
    }

    @NotNull
    public final OpenBridgeConfig copy(@JsonProperty(value="id") @NotNull String id, @JsonProperty(value="pixel_id") @NotNull String pixelId, @JsonProperty(value="endpoint") @Nullable String endpoint, @JsonProperty(value="active") boolean active, @JsonProperty(value="fallback_domain") @Nullable String fallbackDomain, @JsonProperty(value="instance_id") @Nullable String instanceId, @JsonProperty(value="destination_id") @Nullable String destinationId, @JsonProperty(value="sgw_account_id") @Nullable String sgwAccountId, @JsonProperty(value="instance_version") @Nullable String instanceVersion, @JsonProperty(value="is_sgw_pixel_from_meta_pixel") @Nullable Boolean isSGWPixelFromMetaPixel, @JsonProperty(value="browser_agent") @Nullable List<String> pixelBrowserAgent) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        return new OpenBridgeConfig(id, pixelId, endpoint, active, fallbackDomain, instanceId, destinationId, sgwAccountId, instanceVersion, isSGWPixelFromMetaPixel, pixelBrowserAgent);
    }

    public static /* synthetic */ OpenBridgeConfig copy$default(OpenBridgeConfig openBridgeConfig, String string, String string2, String string3, boolean bl, String string4, String string5, String string6, String string7, String string8, Boolean bl2, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = openBridgeConfig.id;
        }
        if ((n & 2) != 0) {
            string2 = openBridgeConfig.pixelId;
        }
        if ((n & 4) != 0) {
            string3 = openBridgeConfig.endpoint;
        }
        if ((n & 8) != 0) {
            bl = openBridgeConfig.active;
        }
        if ((n & 0x10) != 0) {
            string4 = openBridgeConfig.fallbackDomain;
        }
        if ((n & 0x20) != 0) {
            string5 = openBridgeConfig.instanceId;
        }
        if ((n & 0x40) != 0) {
            string6 = openBridgeConfig.destinationId;
        }
        if ((n & 0x80) != 0) {
            string7 = openBridgeConfig.sgwAccountId;
        }
        if ((n & 0x100) != 0) {
            string8 = openBridgeConfig.instanceVersion;
        }
        if ((n & 0x200) != 0) {
            bl2 = openBridgeConfig.isSGWPixelFromMetaPixel;
        }
        if ((n & 0x400) != 0) {
            list = openBridgeConfig.pixelBrowserAgent;
        }
        return openBridgeConfig.copy(string, string2, string3, bl, string4, string5, string6, string7, string8, bl2, list);
    }

    @NotNull
    public String toString() {
        return "OpenBridgeConfig(id=" + this.id + ", pixelId=" + this.pixelId + ", endpoint=" + this.endpoint + ", active=" + this.active + ", fallbackDomain=" + this.fallbackDomain + ", instanceId=" + this.instanceId + ", destinationId=" + this.destinationId + ", sgwAccountId=" + this.sgwAccountId + ", instanceVersion=" + this.instanceVersion + ", isSGWPixelFromMetaPixel=" + this.isSGWPixelFromMetaPixel + ", pixelBrowserAgent=" + this.pixelBrowserAgent + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.pixelId.hashCode();
        result = result * 31 + (this.endpoint == null ? 0 : this.endpoint.hashCode());
        result = result * 31 + Boolean.hashCode(this.active);
        result = result * 31 + (this.fallbackDomain == null ? 0 : this.fallbackDomain.hashCode());
        result = result * 31 + (this.instanceId == null ? 0 : this.instanceId.hashCode());
        result = result * 31 + (this.destinationId == null ? 0 : this.destinationId.hashCode());
        result = result * 31 + (this.sgwAccountId == null ? 0 : this.sgwAccountId.hashCode());
        result = result * 31 + (this.instanceVersion == null ? 0 : this.instanceVersion.hashCode());
        result = result * 31 + (this.isSGWPixelFromMetaPixel == null ? 0 : ((Object)this.isSGWPixelFromMetaPixel).hashCode());
        result = result * 31 + (this.pixelBrowserAgent == null ? 0 : ((Object)this.pixelBrowserAgent).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenBridgeConfig)) {
            return false;
        }
        OpenBridgeConfig openBridgeConfig = (OpenBridgeConfig)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)openBridgeConfig.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pixelId, (Object)openBridgeConfig.pixelId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.endpoint, (Object)openBridgeConfig.endpoint)) {
            return false;
        }
        if (this.active != openBridgeConfig.active) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.fallbackDomain, (Object)openBridgeConfig.fallbackDomain)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.instanceId, (Object)openBridgeConfig.instanceId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.destinationId, (Object)openBridgeConfig.destinationId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sgwAccountId, (Object)openBridgeConfig.sgwAccountId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.instanceVersion, (Object)openBridgeConfig.instanceVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isSGWPixelFromMetaPixel, (Object)openBridgeConfig.isSGWPixelFromMetaPixel)) {
            return false;
        }
        return Intrinsics.areEqual(this.pixelBrowserAgent, openBridgeConfig.pixelBrowserAgent);
    }
}

