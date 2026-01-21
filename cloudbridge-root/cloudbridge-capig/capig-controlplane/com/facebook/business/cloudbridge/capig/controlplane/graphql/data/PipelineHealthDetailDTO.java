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
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineComponentType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J5\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineHealthDetailDTO;", "", "key", "", "message", "componentId", "componentType", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineComponentType;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineComponentType;)V", "getComponentId", "()Ljava/lang/String;", "getComponentType", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineComponentType;", "getKey", "getMessage", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class PipelineHealthDetailDTO {
    @NotNull
    private final String key;
    @NotNull
    private final String message;
    @Nullable
    private final String componentId;
    @Nullable
    private final PipelineComponentType componentType;

    public PipelineHealthDetailDTO(@NotNull String key, @NotNull String message, @Nullable String componentId, @Nullable PipelineComponentType componentType) {
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.key = key;
        this.message = message;
        this.componentId = componentId;
        this.componentType = componentType;
    }

    public /* synthetic */ PipelineHealthDetailDTO(String string, String string2, String string3, PipelineComponentType pipelineComponentType, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            string3 = null;
        }
        if ((n & 8) != 0) {
            pipelineComponentType = null;
        }
        this(string, string2, string3, pipelineComponentType);
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final String getComponentId() {
        return this.componentId;
    }

    @Nullable
    public final PipelineComponentType getComponentType() {
        return this.componentType;
    }

    @NotNull
    public final String component1() {
        return this.key;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    @Nullable
    public final String component3() {
        return this.componentId;
    }

    @Nullable
    public final PipelineComponentType component4() {
        return this.componentType;
    }

    @NotNull
    public final PipelineHealthDetailDTO copy(@NotNull String key, @NotNull String message, @Nullable String componentId, @Nullable PipelineComponentType componentType) {
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        return new PipelineHealthDetailDTO(key, message, componentId, componentType);
    }

    public static /* synthetic */ PipelineHealthDetailDTO copy$default(PipelineHealthDetailDTO pipelineHealthDetailDTO, String string, String string2, String string3, PipelineComponentType pipelineComponentType, int n, Object object) {
        if ((n & 1) != 0) {
            string = pipelineHealthDetailDTO.key;
        }
        if ((n & 2) != 0) {
            string2 = pipelineHealthDetailDTO.message;
        }
        if ((n & 4) != 0) {
            string3 = pipelineHealthDetailDTO.componentId;
        }
        if ((n & 8) != 0) {
            pipelineComponentType = pipelineHealthDetailDTO.componentType;
        }
        return pipelineHealthDetailDTO.copy(string, string2, string3, pipelineComponentType);
    }

    @NotNull
    public String toString() {
        return "PipelineHealthDetailDTO(key=" + this.key + ", message=" + this.message + ", componentId=" + this.componentId + ", componentType=" + this.componentType + ")";
    }

    public int hashCode() {
        int result = this.key.hashCode();
        result = result * 31 + this.message.hashCode();
        result = result * 31 + (this.componentId == null ? 0 : this.componentId.hashCode());
        result = result * 31 + (this.componentType == null ? 0 : this.componentType.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipelineHealthDetailDTO)) {
            return false;
        }
        PipelineHealthDetailDTO pipelineHealthDetailDTO = (PipelineHealthDetailDTO)other;
        if (!Intrinsics.areEqual((Object)this.key, (Object)pipelineHealthDetailDTO.key)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.message, (Object)pipelineHealthDetailDTO.message)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.componentId, (Object)pipelineHealthDetailDTO.componentId)) {
            return false;
        }
        return this.componentType == pipelineHealthDetailDTO.componentType;
    }
}

