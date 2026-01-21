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
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u00c6\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\u0014\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0007H\u00d6\u0001R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/SignalsGatewayPluginConfig;", "", "enabled", "", "pluginConfirmed", "customConfig", "", "", "(ZZLjava/util/Map;)V", "getCustomConfig", "()Ljava/util/Map;", "getEnabled", "()Z", "getPluginConfirmed", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.partner-config.jar-java17"})
public final class SignalsGatewayPluginConfig {
    private final boolean enabled;
    private final boolean pluginConfirmed;
    @NotNull
    private final Map<String, String> customConfig;

    public SignalsGatewayPluginConfig(@JsonProperty(value="ENABLED") boolean enabled, @JsonProperty(value="PLUGIN_CONFIRMED") boolean pluginConfirmed, @JsonProperty(value="CUSTOM_CONFIG") @NotNull Map<String, String> customConfig) {
        Intrinsics.checkNotNullParameter(customConfig, (String)"customConfig");
        this.enabled = enabled;
        this.pluginConfirmed = pluginConfirmed;
        this.customConfig = customConfig;
    }

    public /* synthetic */ SignalsGatewayPluginConfig(boolean bl, boolean bl2, Map map, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            bl2 = false;
        }
        if ((n & 4) != 0) {
            map = new LinkedHashMap();
        }
        this(bl, bl2, map);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getPluginConfirmed() {
        return this.pluginConfirmed;
    }

    @NotNull
    public final Map<String, String> getCustomConfig() {
        return this.customConfig;
    }

    public final boolean component1() {
        return this.enabled;
    }

    public final boolean component2() {
        return this.pluginConfirmed;
    }

    @NotNull
    public final Map<String, String> component3() {
        return this.customConfig;
    }

    @NotNull
    public final SignalsGatewayPluginConfig copy(@JsonProperty(value="ENABLED") boolean enabled, @JsonProperty(value="PLUGIN_CONFIRMED") boolean pluginConfirmed, @JsonProperty(value="CUSTOM_CONFIG") @NotNull Map<String, String> customConfig) {
        Intrinsics.checkNotNullParameter(customConfig, (String)"customConfig");
        return new SignalsGatewayPluginConfig(enabled, pluginConfirmed, customConfig);
    }

    public static /* synthetic */ SignalsGatewayPluginConfig copy$default(SignalsGatewayPluginConfig signalsGatewayPluginConfig, boolean bl, boolean bl2, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            bl = signalsGatewayPluginConfig.enabled;
        }
        if ((n & 2) != 0) {
            bl2 = signalsGatewayPluginConfig.pluginConfirmed;
        }
        if ((n & 4) != 0) {
            map = signalsGatewayPluginConfig.customConfig;
        }
        return signalsGatewayPluginConfig.copy(bl, bl2, map);
    }

    @NotNull
    public String toString() {
        return "SignalsGatewayPluginConfig(enabled=" + this.enabled + ", pluginConfirmed=" + this.pluginConfirmed + ", customConfig=" + this.customConfig + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.enabled);
        result = result * 31 + Boolean.hashCode(this.pluginConfirmed);
        result = result * 31 + ((Object)this.customConfig).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignalsGatewayPluginConfig)) {
            return false;
        }
        SignalsGatewayPluginConfig signalsGatewayPluginConfig = (SignalsGatewayPluginConfig)other;
        if (this.enabled != signalsGatewayPluginConfig.enabled) {
            return false;
        }
        if (this.pluginConfirmed != signalsGatewayPluginConfig.pluginConfirmed) {
            return false;
        }
        return Intrinsics.areEqual(this.customConfig, signalsGatewayPluginConfig.customConfig);
    }

    public SignalsGatewayPluginConfig() {
        this(false, false, null, 7, null);
    }
}

