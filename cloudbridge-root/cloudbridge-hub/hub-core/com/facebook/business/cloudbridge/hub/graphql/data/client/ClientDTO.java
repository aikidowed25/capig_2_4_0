/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.client;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/client/ClientDTO;", "", "id", "", "enabled", "", "(Ljava/lang/String;Z)V", "secret", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getEnabled", "()Z", "getId", "()Ljava/lang/String;", "getSecret", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class ClientDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String secret;
    private final boolean enabled;

    public ClientDTO(@NotNull String id, @NotNull String secret, boolean enabled) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)secret, (String)"secret");
        this.id = id;
        this.secret = secret;
        this.enabled = enabled;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getSecret() {
        return this.secret;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public ClientDTO(@NotNull String id, boolean enabled) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        this(id, "", enabled);
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.secret;
    }

    public final boolean component3() {
        return this.enabled;
    }

    @NotNull
    public final ClientDTO copy(@NotNull String id, @NotNull String secret, boolean enabled) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)secret, (String)"secret");
        return new ClientDTO(id, secret, enabled);
    }

    public static /* synthetic */ ClientDTO copy$default(ClientDTO clientDTO, String string, String string2, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = clientDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = clientDTO.secret;
        }
        if ((n & 4) != 0) {
            bl = clientDTO.enabled;
        }
        return clientDTO.copy(string, string2, bl);
    }

    @NotNull
    public String toString() {
        return "ClientDTO(id=" + this.id + ", secret=" + this.secret + ", enabled=" + this.enabled + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + this.secret.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.enabled);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientDTO)) {
            return false;
        }
        ClientDTO clientDTO = (ClientDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)clientDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.secret, (Object)clientDTO.secret)) {
            return false;
        }
        return this.enabled == clientDTO.enabled;
    }
}

