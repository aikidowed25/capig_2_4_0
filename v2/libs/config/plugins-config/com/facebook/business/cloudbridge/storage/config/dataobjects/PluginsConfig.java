/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigPerPlugin;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0003\u0012\u0014\b\u0003\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u00c6\u0003J=\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\u0014\b\u0003\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u00d6\u0003J\b\u0010\u0018\u001a\u00020\bH\u0017J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\bH\u00d6\u0001R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000f\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PluginsConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "isUiEnabled", "", "isGraphQLEnabled", "isGraphiQLEnabled", "configPerPlugin", "", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigPerPlugin;", "(ZZZLjava/util/Map;)V", "getConfigPerPlugin", "()Ljava/util/Map;", "setConfigPerPlugin", "(Ljava/util/Map;)V", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.plugins-config.jar-java17"})
public final class PluginsConfig
extends ConfigObject {
    private final boolean isUiEnabled;
    private final boolean isGraphQLEnabled;
    private final boolean isGraphiQLEnabled;
    @NotNull
    private Map<String, ConfigPerPlugin> configPerPlugin;

    public PluginsConfig(@JsonProperty(value="UI_ENABLED") boolean isUiEnabled, @JsonProperty(value="GRAPHQL_ENABLED") boolean isGraphQLEnabled, @JsonProperty(value="GRAPHIQL_ENABLED") boolean isGraphiQLEnabled, @JsonProperty(value="CONFIG_PER_PLUGIN") @NotNull Map<String, ConfigPerPlugin> configPerPlugin) {
        Intrinsics.checkNotNullParameter(configPerPlugin, (String)"configPerPlugin");
        this.isUiEnabled = isUiEnabled;
        this.isGraphQLEnabled = isGraphQLEnabled;
        this.isGraphiQLEnabled = isGraphiQLEnabled;
        this.configPerPlugin = configPerPlugin;
    }

    public /* synthetic */ PluginsConfig(boolean bl, boolean bl2, boolean bl3, Map map, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            bl2 = true;
        }
        if ((n & 4) != 0) {
            bl3 = false;
        }
        if ((n & 8) != 0) {
            map = MapsKt.mapOf((Pair)TuplesKt.to((Object)"CAPIG", (Object)new ConfigPerPlugin("CAPIG", "capig", "Conversions API Gateway", "capig", null, null, "ENABLED", "Setup Conversions API Gateway to share data from existing Meta pixels with your Meta Business Account", null, 304, null)));
        }
        this(bl, bl2, bl3, map);
    }

    public final boolean isUiEnabled() {
        return this.isUiEnabled;
    }

    public final boolean isGraphQLEnabled() {
        return this.isGraphQLEnabled;
    }

    public final boolean isGraphiQLEnabled() {
        return this.isGraphiQLEnabled;
    }

    @NotNull
    public final Map<String, ConfigPerPlugin> getConfigPerPlugin() {
        return this.configPerPlugin;
    }

    public final void setConfigPerPlugin(@NotNull Map<String, ConfigPerPlugin> map) {
        Intrinsics.checkNotNullParameter(map, (String)"<set-?>");
        this.configPerPlugin = map;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "PLUGINS_CONFIG";
    }

    public final boolean component1() {
        return this.isUiEnabled;
    }

    public final boolean component2() {
        return this.isGraphQLEnabled;
    }

    public final boolean component3() {
        return this.isGraphiQLEnabled;
    }

    @NotNull
    public final Map<String, ConfigPerPlugin> component4() {
        return this.configPerPlugin;
    }

    @NotNull
    public final PluginsConfig copy(@JsonProperty(value="UI_ENABLED") boolean isUiEnabled, @JsonProperty(value="GRAPHQL_ENABLED") boolean isGraphQLEnabled, @JsonProperty(value="GRAPHIQL_ENABLED") boolean isGraphiQLEnabled, @JsonProperty(value="CONFIG_PER_PLUGIN") @NotNull Map<String, ConfigPerPlugin> configPerPlugin) {
        Intrinsics.checkNotNullParameter(configPerPlugin, (String)"configPerPlugin");
        return new PluginsConfig(isUiEnabled, isGraphQLEnabled, isGraphiQLEnabled, configPerPlugin);
    }

    public static /* synthetic */ PluginsConfig copy$default(PluginsConfig pluginsConfig, boolean bl, boolean bl2, boolean bl3, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            bl = pluginsConfig.isUiEnabled;
        }
        if ((n & 2) != 0) {
            bl2 = pluginsConfig.isGraphQLEnabled;
        }
        if ((n & 4) != 0) {
            bl3 = pluginsConfig.isGraphiQLEnabled;
        }
        if ((n & 8) != 0) {
            map = pluginsConfig.configPerPlugin;
        }
        return pluginsConfig.copy(bl, bl2, bl3, map);
    }

    @NotNull
    public String toString() {
        return "PluginsConfig(isUiEnabled=" + this.isUiEnabled + ", isGraphQLEnabled=" + this.isGraphQLEnabled + ", isGraphiQLEnabled=" + this.isGraphiQLEnabled + ", configPerPlugin=" + this.configPerPlugin + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.isUiEnabled);
        result = result * 31 + Boolean.hashCode(this.isGraphQLEnabled);
        result = result * 31 + Boolean.hashCode(this.isGraphiQLEnabled);
        result = result * 31 + ((Object)this.configPerPlugin).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PluginsConfig)) {
            return false;
        }
        PluginsConfig pluginsConfig = (PluginsConfig)((Object)other);
        if (this.isUiEnabled != pluginsConfig.isUiEnabled) {
            return false;
        }
        if (this.isGraphQLEnabled != pluginsConfig.isGraphQLEnabled) {
            return false;
        }
        if (this.isGraphiQLEnabled != pluginsConfig.isGraphiQLEnabled) {
            return false;
        }
        return Intrinsics.areEqual(this.configPerPlugin, pluginsConfig.configPerPlugin);
    }

    public PluginsConfig() {
        this(false, false, false, null, 15, null);
    }
}

