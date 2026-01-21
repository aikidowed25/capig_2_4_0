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

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ0\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/AutoConfigPayloadDTO;", "", "success", "", "message", "", "pendingDNSConfig", "(ZLjava/lang/String;Ljava/lang/Boolean;)V", "getMessage", "()Ljava/lang/String;", "getPendingDNSConfig", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSuccess", "()Z", "component1", "component2", "component3", "copy", "(ZLjava/lang/String;Ljava/lang/Boolean;)Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/AutoConfigPayloadDTO;", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class AutoConfigPayloadDTO {
    private final boolean success;
    @Nullable
    private final String message;
    @Nullable
    private final Boolean pendingDNSConfig;

    public AutoConfigPayloadDTO(boolean success, @Nullable String message, @Nullable Boolean pendingDNSConfig) {
        this.success = success;
        this.message = message;
        this.pendingDNSConfig = pendingDNSConfig;
    }

    public /* synthetic */ AutoConfigPayloadDTO(boolean bl, String string, Boolean bl2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string = null;
        }
        if ((n & 4) != 0) {
            bl2 = false;
        }
        this(bl, string, bl2);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final Boolean getPendingDNSConfig() {
        return this.pendingDNSConfig;
    }

    public final boolean component1() {
        return this.success;
    }

    @Nullable
    public final String component2() {
        return this.message;
    }

    @Nullable
    public final Boolean component3() {
        return this.pendingDNSConfig;
    }

    @NotNull
    public final AutoConfigPayloadDTO copy(boolean success, @Nullable String message, @Nullable Boolean pendingDNSConfig) {
        return new AutoConfigPayloadDTO(success, message, pendingDNSConfig);
    }

    public static /* synthetic */ AutoConfigPayloadDTO copy$default(AutoConfigPayloadDTO autoConfigPayloadDTO, boolean bl, String string, Boolean bl2, int n, Object object) {
        if ((n & 1) != 0) {
            bl = autoConfigPayloadDTO.success;
        }
        if ((n & 2) != 0) {
            string = autoConfigPayloadDTO.message;
        }
        if ((n & 4) != 0) {
            bl2 = autoConfigPayloadDTO.pendingDNSConfig;
        }
        return autoConfigPayloadDTO.copy(bl, string, bl2);
    }

    @NotNull
    public String toString() {
        return "AutoConfigPayloadDTO(success=" + this.success + ", message=" + this.message + ", pendingDNSConfig=" + this.pendingDNSConfig + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.success);
        result = result * 31 + (this.message == null ? 0 : this.message.hashCode());
        result = result * 31 + (this.pendingDNSConfig == null ? 0 : ((Object)this.pendingDNSConfig).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoConfigPayloadDTO)) {
            return false;
        }
        AutoConfigPayloadDTO autoConfigPayloadDTO = (AutoConfigPayloadDTO)other;
        if (this.success != autoConfigPayloadDTO.success) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.message, (Object)autoConfigPayloadDTO.message)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.pendingDNSConfig, (Object)autoConfigPayloadDTO.pendingDNSConfig);
    }
}

