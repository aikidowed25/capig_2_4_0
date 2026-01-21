/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.cloudbridge.plugin.PluginType
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.facebook.cloudbridge.plugin.PluginType;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/Plugin;", "", "pluginType", "Lcom/facebook/cloudbridge/plugin/PluginType;", "isEnabled", "", "(Lcom/facebook/cloudbridge/plugin/PluginType;Z)V", "()Z", "getPluginType", "()Lcom/facebook/cloudbridge/plugin/PluginType;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class Plugin {
    @NotNull
    private final PluginType pluginType;
    private final boolean isEnabled;

    public Plugin(@JsonProperty(value="pluginType") @NotNull PluginType pluginType, @JsonProperty(value="isEnabled") boolean isEnabled) {
        Intrinsics.checkNotNullParameter((Object)pluginType, (String)"pluginType");
        this.pluginType = pluginType;
        this.isEnabled = isEnabled;
    }

    @NotNull
    public final PluginType getPluginType() {
        return this.pluginType;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public final PluginType component1() {
        return this.pluginType;
    }

    public final boolean component2() {
        return this.isEnabled;
    }

    @NotNull
    public final Plugin copy(@JsonProperty(value="pluginType") @NotNull PluginType pluginType, @JsonProperty(value="isEnabled") boolean isEnabled) {
        Intrinsics.checkNotNullParameter((Object)pluginType, (String)"pluginType");
        return new Plugin(pluginType, isEnabled);
    }

    public static /* synthetic */ Plugin copy$default(Plugin plugin, PluginType pluginType, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            pluginType = plugin.pluginType;
        }
        if ((n & 2) != 0) {
            bl = plugin.isEnabled;
        }
        return plugin.copy(pluginType, bl);
    }

    @NotNull
    public String toString() {
        return "Plugin(pluginType=" + this.pluginType + ", isEnabled=" + this.isEnabled + ")";
    }

    public int hashCode() {
        int result = this.pluginType.hashCode();
        result = result * 31 + Boolean.hashCode(this.isEnabled);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Plugin)) {
            return false;
        }
        Plugin plugin = (Plugin)other;
        if (this.pluginType != plugin.pluginType) {
            return false;
        }
        return this.isEnabled == plugin.isEnabled;
    }
}

