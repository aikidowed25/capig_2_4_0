/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigPerPlugin
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.plugins;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigPerPlugin;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006BK\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\u0010\t\u001a\u00060\nj\u0002`\u000b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0011J\t\u0010\u001c\u001a\u00020\bH\u00c6\u0003J\r\u0010\u001d\u001a\u00060\nj\u0002`\u000bH\u00c6\u0003J\t\u0010\u001e\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\bH\u00c6\u0003J\t\u0010 \u001a\u00020\bH\u00c6\u0003J\t\u0010!\u001a\u00020\bH\u00c6\u0003J\t\u0010\"\u001a\u00020\bH\u00c6\u0003J\t\u0010#\u001a\u00020\u0005H\u00c6\u0003J]\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\b2\f\b\u0002\u0010\t\u001a\u00060\nj\u0002`\u000b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010%\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010'\u001a\u00020(H\u00d6\u0001J\t\u0010)\u001a\u00020\bH\u00d6\u0001R\u0011\u0010\u000f\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\r\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0010\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0017R\u0011\u0010\f\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0015\u0010\t\u001a\u00060\nj\u0002`\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013\u00a8\u0006*"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/plugins/PluginDTO;", "", "plugin", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigPerPlugin;", "isSolutionInstalled", "", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigPerPlugin;Z)V", "id", "", "solutionType", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/SolutionTypeDTO;", "solutionName", "humanReadableName", "status", "description", "imageUrl", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getDescription", "()Ljava/lang/String;", "getHumanReadableName", "getId", "getImageUrl", "()Z", "getSolutionName", "getSolutionType", "()Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class PluginDTO {
    @NotNull
    private final String id;
    @NotNull
    private final BuiltinSolutionType solutionType;
    @NotNull
    private final String solutionName;
    @NotNull
    private final String humanReadableName;
    @NotNull
    private final String status;
    @NotNull
    private final String description;
    @NotNull
    private final String imageUrl;
    private final boolean isSolutionInstalled;

    public PluginDTO(@NotNull String id, @NotNull BuiltinSolutionType solutionType, @NotNull String solutionName, @NotNull String humanReadableName, @NotNull String status2, @NotNull String description, @NotNull String imageUrl, boolean isSolutionInstalled) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)solutionType, (String)"solutionType");
        Intrinsics.checkNotNullParameter((Object)solutionName, (String)"solutionName");
        Intrinsics.checkNotNullParameter((Object)humanReadableName, (String)"humanReadableName");
        Intrinsics.checkNotNullParameter((Object)status2, (String)"status");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)imageUrl, (String)"imageUrl");
        this.id = id;
        this.solutionType = solutionType;
        this.solutionName = solutionName;
        this.humanReadableName = humanReadableName;
        this.status = status2;
        this.description = description;
        this.imageUrl = imageUrl;
        this.isSolutionInstalled = isSolutionInstalled;
    }

    public /* synthetic */ PluginDTO(String string, BuiltinSolutionType builtinSolutionType, String string2, String string3, String string4, String string5, String string6, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x80) != 0) {
            bl = false;
        }
        this(string, builtinSolutionType, string2, string3, string4, string5, string6, bl);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final BuiltinSolutionType getSolutionType() {
        return this.solutionType;
    }

    @NotNull
    public final String getSolutionName() {
        return this.solutionName;
    }

    @NotNull
    public final String getHumanReadableName() {
        return this.humanReadableName;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final boolean isSolutionInstalled() {
        return this.isSolutionInstalled;
    }

    public PluginDTO(@NotNull ConfigPerPlugin plugin, boolean isSolutionInstalled) {
        Intrinsics.checkNotNullParameter((Object)plugin, (String)"plugin");
        String string = "pluginsConfig:" + plugin.getSolutionType();
        BuiltinSolutionType builtinSolutionType = BuiltinSolutionType.Companion.from(plugin.getSolutionType());
        Intrinsics.checkNotNull((Object)builtinSolutionType);
        this(string, builtinSolutionType, plugin.getSolutionName(), plugin.getHumanReadableName(), plugin.getStatus(), plugin.getDescription(), plugin.getImageUrl(), isSolutionInstalled);
    }

    public /* synthetic */ PluginDTO(ConfigPerPlugin configPerPlugin, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            bl = false;
        }
        this(configPerPlugin, bl);
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final BuiltinSolutionType component2() {
        return this.solutionType;
    }

    @NotNull
    public final String component3() {
        return this.solutionName;
    }

    @NotNull
    public final String component4() {
        return this.humanReadableName;
    }

    @NotNull
    public final String component5() {
        return this.status;
    }

    @NotNull
    public final String component6() {
        return this.description;
    }

    @NotNull
    public final String component7() {
        return this.imageUrl;
    }

    public final boolean component8() {
        return this.isSolutionInstalled;
    }

    @NotNull
    public final PluginDTO copy(@NotNull String id, @NotNull BuiltinSolutionType solutionType, @NotNull String solutionName, @NotNull String humanReadableName, @NotNull String status2, @NotNull String description, @NotNull String imageUrl, boolean isSolutionInstalled) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)solutionType, (String)"solutionType");
        Intrinsics.checkNotNullParameter((Object)solutionName, (String)"solutionName");
        Intrinsics.checkNotNullParameter((Object)humanReadableName, (String)"humanReadableName");
        Intrinsics.checkNotNullParameter((Object)status2, (String)"status");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)imageUrl, (String)"imageUrl");
        return new PluginDTO(id, solutionType, solutionName, humanReadableName, status2, description, imageUrl, isSolutionInstalled);
    }

    public static /* synthetic */ PluginDTO copy$default(PluginDTO pluginDTO, String string, BuiltinSolutionType builtinSolutionType, String string2, String string3, String string4, String string5, String string6, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = pluginDTO.id;
        }
        if ((n & 2) != 0) {
            builtinSolutionType = pluginDTO.solutionType;
        }
        if ((n & 4) != 0) {
            string2 = pluginDTO.solutionName;
        }
        if ((n & 8) != 0) {
            string3 = pluginDTO.humanReadableName;
        }
        if ((n & 0x10) != 0) {
            string4 = pluginDTO.status;
        }
        if ((n & 0x20) != 0) {
            string5 = pluginDTO.description;
        }
        if ((n & 0x40) != 0) {
            string6 = pluginDTO.imageUrl;
        }
        if ((n & 0x80) != 0) {
            bl = pluginDTO.isSolutionInstalled;
        }
        return pluginDTO.copy(string, builtinSolutionType, string2, string3, string4, string5, string6, bl);
    }

    @NotNull
    public String toString() {
        return "PluginDTO(id=" + this.id + ", solutionType=" + this.solutionType + ", solutionName=" + this.solutionName + ", humanReadableName=" + this.humanReadableName + ", status=" + this.status + ", description=" + this.description + ", imageUrl=" + this.imageUrl + ", isSolutionInstalled=" + this.isSolutionInstalled + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + this.solutionType.hashCode();
        result2 = result2 * 31 + this.solutionName.hashCode();
        result2 = result2 * 31 + this.humanReadableName.hashCode();
        result2 = result2 * 31 + this.status.hashCode();
        result2 = result2 * 31 + this.description.hashCode();
        result2 = result2 * 31 + this.imageUrl.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.isSolutionInstalled);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PluginDTO)) {
            return false;
        }
        PluginDTO pluginDTO = (PluginDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)pluginDTO.id)) {
            return false;
        }
        if (this.solutionType != pluginDTO.solutionType) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.solutionName, (Object)pluginDTO.solutionName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.humanReadableName, (Object)pluginDTO.humanReadableName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)pluginDTO.status)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.description, (Object)pluginDTO.description)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.imageUrl, (Object)pluginDTO.imageUrl)) {
            return false;
        }
        return this.isSolutionInstalled == pluginDTO.isSolutionInstalled;
    }
}

