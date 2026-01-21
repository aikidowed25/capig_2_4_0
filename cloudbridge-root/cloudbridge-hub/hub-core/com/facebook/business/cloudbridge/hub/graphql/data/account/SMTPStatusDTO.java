/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.account;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/SMTPStatusDTO;", "", "id", "", "enabled", "", "(Ljava/lang/String;Z)V", "getEnabled", "()Z", "getId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class SMTPStatusDTO {
    @NotNull
    private final String id;
    private final boolean enabled;

    public SMTPStatusDTO(@JsonProperty(value="id") @NotNull String id, @JsonProperty(value="enabled") boolean enabled) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        this.id = id;
        this.enabled = enabled;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    public final boolean component2() {
        return this.enabled;
    }

    @NotNull
    public final SMTPStatusDTO copy(@JsonProperty(value="id") @NotNull String id, @JsonProperty(value="enabled") boolean enabled) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        return new SMTPStatusDTO(id, enabled);
    }

    public static /* synthetic */ SMTPStatusDTO copy$default(SMTPStatusDTO sMTPStatusDTO, String string, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = sMTPStatusDTO.id;
        }
        if ((n & 2) != 0) {
            bl = sMTPStatusDTO.enabled;
        }
        return sMTPStatusDTO.copy(string, bl);
    }

    @NotNull
    public String toString() {
        return "SMTPStatusDTO(id=" + this.id + ", enabled=" + this.enabled + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.enabled);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SMTPStatusDTO)) {
            return false;
        }
        SMTPStatusDTO sMTPStatusDTO = (SMTPStatusDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)sMTPStatusDTO.id)) {
            return false;
        }
        return this.enabled == sMTPStatusDTO.enabled;
    }
}

