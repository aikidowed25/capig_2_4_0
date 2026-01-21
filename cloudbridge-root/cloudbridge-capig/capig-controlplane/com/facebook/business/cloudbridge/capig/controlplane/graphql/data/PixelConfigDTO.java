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

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Ji\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010#\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010%\u001a\u00020&H\u00d6\u0001J\t\u0010'\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014\u00a8\u0006("}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PixelConfigDTO;", "", "id", "", "connected", "", "active", "eventBridgeActive", "publishingEnabled", "pixelID", "pixelName", "accessTokenAvailable", "targetId", "(Ljava/lang/String;ZZZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getAccessTokenAvailable", "()Z", "getActive", "getConnected", "getEventBridgeActive", "getId", "()Ljava/lang/String;", "getPixelID", "getPixelName", "getPublishingEnabled", "getTargetId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class PixelConfigDTO {
    @NotNull
    private final String id;
    private final boolean connected;
    private final boolean active;
    private final boolean eventBridgeActive;
    private final boolean publishingEnabled;
    @Nullable
    private final String pixelID;
    @Nullable
    private final String pixelName;
    private final boolean accessTokenAvailable;
    @Nullable
    private final String targetId;

    public PixelConfigDTO(@NotNull String id, boolean connected, boolean active, boolean eventBridgeActive, boolean publishingEnabled, @Nullable String pixelID, @Nullable String pixelName, boolean accessTokenAvailable, @Nullable String targetId) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        this.id = id;
        this.connected = connected;
        this.active = active;
        this.eventBridgeActive = eventBridgeActive;
        this.publishingEnabled = publishingEnabled;
        this.pixelID = pixelID;
        this.pixelName = pixelName;
        this.accessTokenAvailable = accessTokenAvailable;
        this.targetId = targetId;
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
        return this.pixelID;
    }

    @Nullable
    public final String component7() {
        return this.pixelName;
    }

    public final boolean component8() {
        return this.accessTokenAvailable;
    }

    @Nullable
    public final String component9() {
        return this.targetId;
    }

    @NotNull
    public final PixelConfigDTO copy(@NotNull String id, boolean connected, boolean active, boolean eventBridgeActive, boolean publishingEnabled, @Nullable String pixelID, @Nullable String pixelName, boolean accessTokenAvailable, @Nullable String targetId) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        return new PixelConfigDTO(id, connected, active, eventBridgeActive, publishingEnabled, pixelID, pixelName, accessTokenAvailable, targetId);
    }

    public static /* synthetic */ PixelConfigDTO copy$default(PixelConfigDTO pixelConfigDTO, String string, boolean bl, boolean bl2, boolean bl3, boolean bl4, String string2, String string3, boolean bl5, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            string = pixelConfigDTO.id;
        }
        if ((n & 2) != 0) {
            bl = pixelConfigDTO.connected;
        }
        if ((n & 4) != 0) {
            bl2 = pixelConfigDTO.active;
        }
        if ((n & 8) != 0) {
            bl3 = pixelConfigDTO.eventBridgeActive;
        }
        if ((n & 0x10) != 0) {
            bl4 = pixelConfigDTO.publishingEnabled;
        }
        if ((n & 0x20) != 0) {
            string2 = pixelConfigDTO.pixelID;
        }
        if ((n & 0x40) != 0) {
            string3 = pixelConfigDTO.pixelName;
        }
        if ((n & 0x80) != 0) {
            bl5 = pixelConfigDTO.accessTokenAvailable;
        }
        if ((n & 0x100) != 0) {
            string4 = pixelConfigDTO.targetId;
        }
        return pixelConfigDTO.copy(string, bl, bl2, bl3, bl4, string2, string3, bl5, string4);
    }

    @NotNull
    public String toString() {
        return "PixelConfigDTO(id=" + this.id + ", connected=" + this.connected + ", active=" + this.active + ", eventBridgeActive=" + this.eventBridgeActive + ", publishingEnabled=" + this.publishingEnabled + ", pixelID=" + this.pixelID + ", pixelName=" + this.pixelName + ", accessTokenAvailable=" + this.accessTokenAvailable + ", targetId=" + this.targetId + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + Boolean.hashCode(this.connected);
        result = result * 31 + Boolean.hashCode(this.active);
        result = result * 31 + Boolean.hashCode(this.eventBridgeActive);
        result = result * 31 + Boolean.hashCode(this.publishingEnabled);
        result = result * 31 + (this.pixelID == null ? 0 : this.pixelID.hashCode());
        result = result * 31 + (this.pixelName == null ? 0 : this.pixelName.hashCode());
        result = result * 31 + Boolean.hashCode(this.accessTokenAvailable);
        result = result * 31 + (this.targetId == null ? 0 : this.targetId.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixelConfigDTO)) {
            return false;
        }
        PixelConfigDTO pixelConfigDTO = (PixelConfigDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)pixelConfigDTO.id)) {
            return false;
        }
        if (this.connected != pixelConfigDTO.connected) {
            return false;
        }
        if (this.active != pixelConfigDTO.active) {
            return false;
        }
        if (this.eventBridgeActive != pixelConfigDTO.eventBridgeActive) {
            return false;
        }
        if (this.publishingEnabled != pixelConfigDTO.publishingEnabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pixelID, (Object)pixelConfigDTO.pixelID)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pixelName, (Object)pixelConfigDTO.pixelName)) {
            return false;
        }
        if (this.accessTokenAvailable != pixelConfigDTO.accessTokenAvailable) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.targetId, (Object)pixelConfigDTO.targetId);
    }
}

