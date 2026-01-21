/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.expediagroup.graphql.generator.annotations.GraphQLType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.expediagroup.graphql.generator.annotations.GraphQLType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b+\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0002\u0010\u0014J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\u0010\u0010,\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\u0010\u0010-\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\u0010\u0010.\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\t\u0010/\u001a\u00020\u0005H\u00c6\u0003J\t\u00100\u001a\u00020\u0005H\u00c6\u0003J\t\u00101\u001a\u00020\u0005H\u00c6\u0003J\t\u00102\u001a\u00020\u0005H\u00c6\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u00104\u001a\u00020\u0005H\u00c6\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00b4\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u00c6\u0001\u00a2\u0006\u0002\u00108J\u0013\u00109\u001a\u00020\u00052\b\u0010:\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010;\u001a\u00020<H\u00d6\u0001J\t\u0010=\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\r\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b&\u0010\u001fR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b'\u0010\u001f\u00a8\u0006>"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/ConnectionStatusDTO;", "", "id", "", "connected", "", "active", "eventBridgeActive", "publishingEnabled", "apiErrorCode", "badToken", "pixelID", "pixelName", "accessTokenAvailable", "targetId", "totalEventsPublished", "", "lastPublished", "totalEventsReceived", "lastReceived", "(Ljava/lang/String;ZZZZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getAccessTokenAvailable", "()Z", "getActive", "getApiErrorCode", "()Ljava/lang/String;", "getBadToken", "getConnected", "getEventBridgeActive", "getId", "getLastPublished", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLastReceived", "getPixelID", "getPixelName", "getPublishingEnabled", "getTargetId", "getTotalEventsPublished", "getTotalEventsReceived", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;ZZZZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/ConnectionStatusDTO;", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class ConnectionStatusDTO {
    @NotNull
    private final String id;
    private final boolean connected;
    private final boolean active;
    private final boolean eventBridgeActive;
    private final boolean publishingEnabled;
    @Nullable
    private final String apiErrorCode;
    private final boolean badToken;
    @Nullable
    private final String pixelID;
    @Nullable
    private final String pixelName;
    private final boolean accessTokenAvailable;
    @Nullable
    private final String targetId;
    @Nullable
    private final Long totalEventsPublished;
    @Nullable
    private final Long lastPublished;
    @Nullable
    private final Long totalEventsReceived;
    @Nullable
    private final Long lastReceived;

    public ConnectionStatusDTO(@NotNull String id, boolean connected, boolean active, boolean eventBridgeActive, boolean publishingEnabled, @Nullable String apiErrorCode, boolean badToken, @Nullable String pixelID, @Nullable String pixelName, boolean accessTokenAvailable, @Nullable String targetId, @GraphQLType(typeName="Float") @Nullable Long totalEventsPublished, @GraphQLType(typeName="Float") @Nullable Long lastPublished, @GraphQLType(typeName="Float") @Nullable Long totalEventsReceived, @GraphQLType(typeName="Float") @Nullable Long lastReceived) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        this.id = id;
        this.connected = connected;
        this.active = active;
        this.eventBridgeActive = eventBridgeActive;
        this.publishingEnabled = publishingEnabled;
        this.apiErrorCode = apiErrorCode;
        this.badToken = badToken;
        this.pixelID = pixelID;
        this.pixelName = pixelName;
        this.accessTokenAvailable = accessTokenAvailable;
        this.targetId = targetId;
        this.totalEventsPublished = totalEventsPublished;
        this.lastPublished = lastPublished;
        this.totalEventsReceived = totalEventsReceived;
        this.lastReceived = lastReceived;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final boolean getConnected() {
        return this.connected;
    }

    public final boolean getActive() {
        return this.active;
    }

    public final boolean getEventBridgeActive() {
        return this.eventBridgeActive;
    }

    public final boolean getPublishingEnabled() {
        return this.publishingEnabled;
    }

    @Nullable
    public final String getApiErrorCode() {
        return this.apiErrorCode;
    }

    public final boolean getBadToken() {
        return this.badToken;
    }

    @Nullable
    public final String getPixelID() {
        return this.pixelID;
    }

    @Nullable
    public final String getPixelName() {
        return this.pixelName;
    }

    public final boolean getAccessTokenAvailable() {
        return this.accessTokenAvailable;
    }

    @Nullable
    public final String getTargetId() {
        return this.targetId;
    }

    @Nullable
    public final Long getTotalEventsPublished() {
        return this.totalEventsPublished;
    }

    @Nullable
    public final Long getLastPublished() {
        return this.lastPublished;
    }

    @Nullable
    public final Long getTotalEventsReceived() {
        return this.totalEventsReceived;
    }

    @Nullable
    public final Long getLastReceived() {
        return this.lastReceived;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    public final boolean component2() {
        return this.connected;
    }

    public final boolean component3() {
        return this.active;
    }

    public final boolean component4() {
        return this.eventBridgeActive;
    }

    public final boolean component5() {
        return this.publishingEnabled;
    }

    @Nullable
    public final String component6() {
        return this.apiErrorCode;
    }

    public final boolean component7() {
        return this.badToken;
    }

    @Nullable
    public final String component8() {
        return this.pixelID;
    }

    @Nullable
    public final String component9() {
        return this.pixelName;
    }

    public final boolean component10() {
        return this.accessTokenAvailable;
    }

    @Nullable
    public final String component11() {
        return this.targetId;
    }

    @Nullable
    public final Long component12() {
        return this.totalEventsPublished;
    }

    @Nullable
    public final Long component13() {
        return this.lastPublished;
    }

    @Nullable
    public final Long component14() {
        return this.totalEventsReceived;
    }

    @Nullable
    public final Long component15() {
        return this.lastReceived;
    }

    @NotNull
    public final ConnectionStatusDTO copy(@NotNull String id, boolean connected, boolean active, boolean eventBridgeActive, boolean publishingEnabled, @Nullable String apiErrorCode, boolean badToken, @Nullable String pixelID, @Nullable String pixelName, boolean accessTokenAvailable, @Nullable String targetId, @GraphQLType(typeName="Float") @Nullable Long totalEventsPublished, @GraphQLType(typeName="Float") @Nullable Long lastPublished, @GraphQLType(typeName="Float") @Nullable Long totalEventsReceived, @GraphQLType(typeName="Float") @Nullable Long lastReceived) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        return new ConnectionStatusDTO(id, connected, active, eventBridgeActive, publishingEnabled, apiErrorCode, badToken, pixelID, pixelName, accessTokenAvailable, targetId, totalEventsPublished, lastPublished, totalEventsReceived, lastReceived);
    }

    public static /* synthetic */ ConnectionStatusDTO copy$default(ConnectionStatusDTO connectionStatusDTO, String string, boolean bl, boolean bl2, boolean bl3, boolean bl4, String string2, boolean bl5, String string3, String string4, boolean bl6, String string5, Long l, Long l2, Long l3, Long l4, int n, Object object) {
        if ((n & 1) != 0) {
            string = connectionStatusDTO.id;
        }
        if ((n & 2) != 0) {
            bl = connectionStatusDTO.connected;
        }
        if ((n & 4) != 0) {
            bl2 = connectionStatusDTO.active;
        }
        if ((n & 8) != 0) {
            bl3 = connectionStatusDTO.eventBridgeActive;
        }
        if ((n & 0x10) != 0) {
            bl4 = connectionStatusDTO.publishingEnabled;
        }
        if ((n & 0x20) != 0) {
            string2 = connectionStatusDTO.apiErrorCode;
        }
        if ((n & 0x40) != 0) {
            bl5 = connectionStatusDTO.badToken;
        }
        if ((n & 0x80) != 0) {
            string3 = connectionStatusDTO.pixelID;
        }
        if ((n & 0x100) != 0) {
            string4 = connectionStatusDTO.pixelName;
        }
        if ((n & 0x200) != 0) {
            bl6 = connectionStatusDTO.accessTokenAvailable;
        }
        if ((n & 0x400) != 0) {
            string5 = connectionStatusDTO.targetId;
        }
        if ((n & 0x800) != 0) {
            l = connectionStatusDTO.totalEventsPublished;
        }
        if ((n & 0x1000) != 0) {
            l2 = connectionStatusDTO.lastPublished;
        }
        if ((n & 0x2000) != 0) {
            l3 = connectionStatusDTO.totalEventsReceived;
        }
        if ((n & 0x4000) != 0) {
            l4 = connectionStatusDTO.lastReceived;
        }
        return connectionStatusDTO.copy(string, bl, bl2, bl3, bl4, string2, bl5, string3, string4, bl6, string5, l, l2, l3, l4);
    }

    @NotNull
    public String toString() {
        return "ConnectionStatusDTO(id=" + this.id + ", connected=" + this.connected + ", active=" + this.active + ", eventBridgeActive=" + this.eventBridgeActive + ", publishingEnabled=" + this.publishingEnabled + ", apiErrorCode=" + this.apiErrorCode + ", badToken=" + this.badToken + ", pixelID=" + this.pixelID + ", pixelName=" + this.pixelName + ", accessTokenAvailable=" + this.accessTokenAvailable + ", targetId=" + this.targetId + ", totalEventsPublished=" + this.totalEventsPublished + ", lastPublished=" + this.lastPublished + ", totalEventsReceived=" + this.totalEventsReceived + ", lastReceived=" + this.lastReceived + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + Boolean.hashCode(this.connected);
        result = result * 31 + Boolean.hashCode(this.active);
        result = result * 31 + Boolean.hashCode(this.eventBridgeActive);
        result = result * 31 + Boolean.hashCode(this.publishingEnabled);
        result = result * 31 + (this.apiErrorCode == null ? 0 : this.apiErrorCode.hashCode());
        result = result * 31 + Boolean.hashCode(this.badToken);
        result = result * 31 + (this.pixelID == null ? 0 : this.pixelID.hashCode());
        result = result * 31 + (this.pixelName == null ? 0 : this.pixelName.hashCode());
        result = result * 31 + Boolean.hashCode(this.accessTokenAvailable);
        result = result * 31 + (this.targetId == null ? 0 : this.targetId.hashCode());
        result = result * 31 + (this.totalEventsPublished == null ? 0 : ((Object)this.totalEventsPublished).hashCode());
        result = result * 31 + (this.lastPublished == null ? 0 : ((Object)this.lastPublished).hashCode());
        result = result * 31 + (this.totalEventsReceived == null ? 0 : ((Object)this.totalEventsReceived).hashCode());
        result = result * 31 + (this.lastReceived == null ? 0 : ((Object)this.lastReceived).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectionStatusDTO)) {
            return false;
        }
        ConnectionStatusDTO connectionStatusDTO = (ConnectionStatusDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)connectionStatusDTO.id)) {
            return false;
        }
        if (this.connected != connectionStatusDTO.connected) {
            return false;
        }
        if (this.active != connectionStatusDTO.active) {
            return false;
        }
        if (this.eventBridgeActive != connectionStatusDTO.eventBridgeActive) {
            return false;
        }
        if (this.publishingEnabled != connectionStatusDTO.publishingEnabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.apiErrorCode, (Object)connectionStatusDTO.apiErrorCode)) {
            return false;
        }
        if (this.badToken != connectionStatusDTO.badToken) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pixelID, (Object)connectionStatusDTO.pixelID)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pixelName, (Object)connectionStatusDTO.pixelName)) {
            return false;
        }
        if (this.accessTokenAvailable != connectionStatusDTO.accessTokenAvailable) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.targetId, (Object)connectionStatusDTO.targetId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.totalEventsPublished, (Object)connectionStatusDTO.totalEventsPublished)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastPublished, (Object)connectionStatusDTO.lastPublished)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.totalEventsReceived, (Object)connectionStatusDTO.totalEventsReceived)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.lastReceived, (Object)connectionStatusDTO.lastReceived);
    }
}

