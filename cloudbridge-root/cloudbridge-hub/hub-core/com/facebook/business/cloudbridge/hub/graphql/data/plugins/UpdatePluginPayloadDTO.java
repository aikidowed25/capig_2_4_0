/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.plugins;

import com.facebook.business.cloudbridge.hub.graphql.data.plugins.PluginDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/plugins/UpdatePluginPayloadDTO;", "", "success", "", "error", "", "plugin", "Lcom/facebook/business/cloudbridge/hub/graphql/data/plugins/PluginDTO;", "(ZLjava/lang/String;Lcom/facebook/business/cloudbridge/hub/graphql/data/plugins/PluginDTO;)V", "getError", "()Ljava/lang/String;", "getPlugin", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/plugins/PluginDTO;", "getSuccess", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class UpdatePluginPayloadDTO {
    private final boolean success;
    @Nullable
    private final String error;
    @Nullable
    private final PluginDTO plugin;

    public UpdatePluginPayloadDTO(boolean success, @Nullable String error, @Nullable PluginDTO plugin) {
        this.success = success;
        this.error = error;
        this.plugin = plugin;
    }

    public /* synthetic */ UpdatePluginPayloadDTO(boolean bl, String string, PluginDTO pluginDTO, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string = null;
        }
        if ((n & 4) != 0) {
            pluginDTO = null;
        }
        this(bl, string, pluginDTO);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    @Nullable
    public final String getError() {
        return this.error;
    }

    @Nullable
    public final PluginDTO getPlugin() {
        return this.plugin;
    }

    public final boolean component1() {
        return this.success;
    }

    @Nullable
    public final String component2() {
        return this.error;
    }

    @Nullable
    public final PluginDTO component3() {
        return this.plugin;
    }

    @NotNull
    public final UpdatePluginPayloadDTO copy(boolean success, @Nullable String error, @Nullable PluginDTO plugin) {
        return new UpdatePluginPayloadDTO(success, error, plugin);
    }

    public static /* synthetic */ UpdatePluginPayloadDTO copy$default(UpdatePluginPayloadDTO updatePluginPayloadDTO, boolean bl, String string, PluginDTO pluginDTO, int n, Object object) {
        if ((n & 1) != 0) {
            bl = updatePluginPayloadDTO.success;
        }
        if ((n & 2) != 0) {
            string = updatePluginPayloadDTO.error;
        }
        if ((n & 4) != 0) {
            pluginDTO = updatePluginPayloadDTO.plugin;
        }
        return updatePluginPayloadDTO.copy(bl, string, pluginDTO);
    }

    @NotNull
    public String toString() {
        return "UpdatePluginPayloadDTO(success=" + this.success + ", error=" + this.error + ", plugin=" + this.plugin + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.success);
        result2 = result2 * 31 + (this.error == null ? 0 : this.error.hashCode());
        result2 = result2 * 31 + (this.plugin == null ? 0 : this.plugin.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdatePluginPayloadDTO)) {
            return false;
        }
        UpdatePluginPayloadDTO updatePluginPayloadDTO = (UpdatePluginPayloadDTO)other;
        if (this.success != updatePluginPayloadDTO.success) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.error, (Object)updatePluginPayloadDTO.error)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.plugin, (Object)updatePluginPayloadDTO.plugin);
    }
}

