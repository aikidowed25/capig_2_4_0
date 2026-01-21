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
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PluginProcessorInfo;", "", "name", "", "configurationJSON", "(Ljava/lang/String;Ljava/lang/String;)V", "getConfigurationJSON", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.pipeline-config.jar-java17"})
public final class PluginProcessorInfo {
    @NotNull
    private final String name;
    @NotNull
    private final String configurationJSON;

    public PluginProcessorInfo(@JsonProperty(value="NAME") @NotNull String name, @JsonProperty(value="CONFIG") @NotNull String configurationJSON) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)configurationJSON, (String)"configurationJSON");
        this.name = name;
        this.configurationJSON = configurationJSON;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getConfigurationJSON() {
        return this.configurationJSON;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.configurationJSON;
    }

    @NotNull
    public final PluginProcessorInfo copy(@JsonProperty(value="NAME") @NotNull String name, @JsonProperty(value="CONFIG") @NotNull String configurationJSON) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)configurationJSON, (String)"configurationJSON");
        return new PluginProcessorInfo(name, configurationJSON);
    }

    public static /* synthetic */ PluginProcessorInfo copy$default(PluginProcessorInfo pluginProcessorInfo, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = pluginProcessorInfo.name;
        }
        if ((n & 2) != 0) {
            string2 = pluginProcessorInfo.configurationJSON;
        }
        return pluginProcessorInfo.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "PluginProcessorInfo(name=" + this.name + ", configurationJSON=" + this.configurationJSON + ")";
    }

    public int hashCode() {
        int result = this.name.hashCode();
        result = result * 31 + this.configurationJSON.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PluginProcessorInfo)) {
            return false;
        }
        PluginProcessorInfo pluginProcessorInfo = (PluginProcessorInfo)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)pluginProcessorInfo.name)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.configurationJSON, (Object)pluginProcessorInfo.configurationJSON);
    }
}

