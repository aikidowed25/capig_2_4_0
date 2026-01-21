/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.cloudbridge.plugin.dataobjects;

import com.facebook.cloudbridge.plugin.dataobjects.PipelineUsingPluginDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/cloudbridge/plugin/dataobjects/UpdatePluginResultDTO;", "", "isSuccess", "", "pipelinesUsingPlugin", "", "Lcom/facebook/cloudbridge/plugin/dataobjects/PipelineUsingPluginDTO;", "(ZLjava/util/List;)V", "()Z", "getPipelinesUsingPlugin", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.plugin-manager.jar-java17"})
public final class UpdatePluginResultDTO {
    private final boolean isSuccess;
    @NotNull
    private final List<PipelineUsingPluginDTO> pipelinesUsingPlugin;

    public UpdatePluginResultDTO(boolean isSuccess, @NotNull List<PipelineUsingPluginDTO> pipelinesUsingPlugin) {
        Intrinsics.checkNotNullParameter(pipelinesUsingPlugin, (String)"pipelinesUsingPlugin");
        this.isSuccess = isSuccess;
        this.pipelinesUsingPlugin = pipelinesUsingPlugin;
    }

    public /* synthetic */ UpdatePluginResultDTO(boolean bl, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(bl, list);
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    @NotNull
    public final List<PipelineUsingPluginDTO> getPipelinesUsingPlugin() {
        return this.pipelinesUsingPlugin;
    }

    public final boolean component1() {
        return this.isSuccess;
    }

    @NotNull
    public final List<PipelineUsingPluginDTO> component2() {
        return this.pipelinesUsingPlugin;
    }

    @NotNull
    public final UpdatePluginResultDTO copy(boolean isSuccess, @NotNull List<PipelineUsingPluginDTO> pipelinesUsingPlugin) {
        Intrinsics.checkNotNullParameter(pipelinesUsingPlugin, (String)"pipelinesUsingPlugin");
        return new UpdatePluginResultDTO(isSuccess, pipelinesUsingPlugin);
    }

    public static /* synthetic */ UpdatePluginResultDTO copy$default(UpdatePluginResultDTO updatePluginResultDTO, boolean bl, List list, int n, Object object) {
        if ((n & 1) != 0) {
            bl = updatePluginResultDTO.isSuccess;
        }
        if ((n & 2) != 0) {
            list = updatePluginResultDTO.pipelinesUsingPlugin;
        }
        return updatePluginResultDTO.copy(bl, list);
    }

    @NotNull
    public String toString() {
        return "UpdatePluginResultDTO(isSuccess=" + this.isSuccess + ", pipelinesUsingPlugin=" + this.pipelinesUsingPlugin + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.isSuccess);
        result = result * 31 + ((Object)this.pipelinesUsingPlugin).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdatePluginResultDTO)) {
            return false;
        }
        UpdatePluginResultDTO updatePluginResultDTO = (UpdatePluginResultDTO)other;
        if (this.isSuccess != updatePluginResultDTO.isSuccess) {
            return false;
        }
        return Intrinsics.areEqual(this.pipelinesUsingPlugin, updatePluginResultDTO.pipelinesUsingPlugin);
    }

    public UpdatePluginResultDTO() {
        this(false, null, 3, null);
    }
}

