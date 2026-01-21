/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.ConnectionStatusDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/UpdateSignalConfigStatusPayloadDTO;", "", "success", "", "connectionStatus", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/ConnectionStatusDTO;", "(ZLcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/ConnectionStatusDTO;)V", "getConnectionStatus", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/ConnectionStatusDTO;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class UpdateSignalConfigStatusPayloadDTO {
    private final boolean success;
    @NotNull
    private final ConnectionStatusDTO connectionStatus;

    public UpdateSignalConfigStatusPayloadDTO(boolean success, @NotNull ConnectionStatusDTO connectionStatus) {
        Intrinsics.checkNotNullParameter((Object)connectionStatus, (String)"connectionStatus");
        this.success = success;
        this.connectionStatus = connectionStatus;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    @NotNull
    public final ConnectionStatusDTO getConnectionStatus() {
        return this.connectionStatus;
    }

    public final boolean component1() {
        return this.success;
    }

    @NotNull
    public final ConnectionStatusDTO component2() {
        return this.connectionStatus;
    }

    @NotNull
    public final UpdateSignalConfigStatusPayloadDTO copy(boolean success, @NotNull ConnectionStatusDTO connectionStatus) {
        Intrinsics.checkNotNullParameter((Object)connectionStatus, (String)"connectionStatus");
        return new UpdateSignalConfigStatusPayloadDTO(success, connectionStatus);
    }

    public static /* synthetic */ UpdateSignalConfigStatusPayloadDTO copy$default(UpdateSignalConfigStatusPayloadDTO updateSignalConfigStatusPayloadDTO, boolean bl, ConnectionStatusDTO connectionStatusDTO, int n, Object object) {
        if ((n & 1) != 0) {
            bl = updateSignalConfigStatusPayloadDTO.success;
        }
        if ((n & 2) != 0) {
            connectionStatusDTO = updateSignalConfigStatusPayloadDTO.connectionStatus;
        }
        return updateSignalConfigStatusPayloadDTO.copy(bl, connectionStatusDTO);
    }

    @NotNull
    public String toString() {
        return "UpdateSignalConfigStatusPayloadDTO(success=" + this.success + ", connectionStatus=" + this.connectionStatus + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.success);
        result = result * 31 + this.connectionStatus.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateSignalConfigStatusPayloadDTO)) {
            return false;
        }
        UpdateSignalConfigStatusPayloadDTO updateSignalConfigStatusPayloadDTO = (UpdateSignalConfigStatusPayloadDTO)other;
        if (this.success != updateSignalConfigStatusPayloadDTO.success) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.connectionStatus, (Object)updateSignalConfigStatusPayloadDTO.connectionStatus);
    }
}

