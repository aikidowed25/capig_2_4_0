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
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003JC\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/SignalConfigDTO;", "", "id", "", "connectionId", "domains", "", "connectionStatus", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/ConnectionStatusDTO;", "dataSetType", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/ConnectionStatusDTO;Ljava/lang/String;)V", "getConnectionId", "()Ljava/lang/String;", "getConnectionStatus", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/ConnectionStatusDTO;", "getDataSetType", "getDomains", "()Ljava/util/List;", "getId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class SignalConfigDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String connectionId;
    @NotNull
    private final List<String> domains;
    @Nullable
    private final ConnectionStatusDTO connectionStatus;
    @NotNull
    private final String dataSetType;

    public SignalConfigDTO(@NotNull String id, @NotNull String connectionId, @NotNull List<String> domains, @Nullable ConnectionStatusDTO connectionStatus, @NotNull String dataSetType) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)connectionId, (String)"connectionId");
        Intrinsics.checkNotNullParameter(domains, (String)"domains");
        Intrinsics.checkNotNullParameter((Object)dataSetType, (String)"dataSetType");
        this.id = id;
        this.connectionId = connectionId;
        this.domains = domains;
        this.connectionStatus = connectionStatus;
        this.dataSetType = dataSetType;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getConnectionId() {
        return this.connectionId;
    }

    @NotNull
    public final List<String> getDomains() {
        return this.domains;
    }

    @Nullable
    public final ConnectionStatusDTO getConnectionStatus() {
        return this.connectionStatus;
    }

    @NotNull
    public final String getDataSetType() {
        return this.dataSetType;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.connectionId;
    }

    @NotNull
    public final List<String> component3() {
        return this.domains;
    }

    @Nullable
    public final ConnectionStatusDTO component4() {
        return this.connectionStatus;
    }

    @NotNull
    public final String component5() {
        return this.dataSetType;
    }

    @NotNull
    public final SignalConfigDTO copy(@NotNull String id, @NotNull String connectionId, @NotNull List<String> domains, @Nullable ConnectionStatusDTO connectionStatus, @NotNull String dataSetType) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)connectionId, (String)"connectionId");
        Intrinsics.checkNotNullParameter(domains, (String)"domains");
        Intrinsics.checkNotNullParameter((Object)dataSetType, (String)"dataSetType");
        return new SignalConfigDTO(id, connectionId, domains, connectionStatus, dataSetType);
    }

    public static /* synthetic */ SignalConfigDTO copy$default(SignalConfigDTO signalConfigDTO, String string, String string2, List list, ConnectionStatusDTO connectionStatusDTO, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = signalConfigDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = signalConfigDTO.connectionId;
        }
        if ((n & 4) != 0) {
            list = signalConfigDTO.domains;
        }
        if ((n & 8) != 0) {
            connectionStatusDTO = signalConfigDTO.connectionStatus;
        }
        if ((n & 0x10) != 0) {
            string3 = signalConfigDTO.dataSetType;
        }
        return signalConfigDTO.copy(string, string2, list, connectionStatusDTO, string3);
    }

    @NotNull
    public String toString() {
        return "SignalConfigDTO(id=" + this.id + ", connectionId=" + this.connectionId + ", domains=" + this.domains + ", connectionStatus=" + this.connectionStatus + ", dataSetType=" + this.dataSetType + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.connectionId.hashCode();
        result = result * 31 + ((Object)this.domains).hashCode();
        result = result * 31 + (this.connectionStatus == null ? 0 : this.connectionStatus.hashCode());
        result = result * 31 + this.dataSetType.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignalConfigDTO)) {
            return false;
        }
        SignalConfigDTO signalConfigDTO = (SignalConfigDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)signalConfigDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.connectionId, (Object)signalConfigDTO.connectionId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.domains, signalConfigDTO.domains)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.connectionStatus, (Object)signalConfigDTO.connectionStatus)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.dataSetType, (Object)signalConfigDTO.dataSetType);
    }
}

