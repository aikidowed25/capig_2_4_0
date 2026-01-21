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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/InvitationDTO;", "", "username", "", "code", "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getUsername", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class InvitationDTO {
    @NotNull
    private final String username;
    @Nullable
    private final String code;

    public InvitationDTO(@NotNull String username, @Nullable String code) {
        Intrinsics.checkNotNullParameter((Object)username, (String)"username");
        this.username = username;
        this.code = code;
    }

    @NotNull
    public final String getUsername() {
        return this.username;
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final String component1() {
        return this.username;
    }

    @Nullable
    public final String component2() {
        return this.code;
    }

    @NotNull
    public final InvitationDTO copy(@NotNull String username, @Nullable String code) {
        Intrinsics.checkNotNullParameter((Object)username, (String)"username");
        return new InvitationDTO(username, code);
    }

    public static /* synthetic */ InvitationDTO copy$default(InvitationDTO invitationDTO, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = invitationDTO.username;
        }
        if ((n & 2) != 0) {
            string2 = invitationDTO.code;
        }
        return invitationDTO.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "InvitationDTO(username=" + this.username + ", code=" + this.code + ")";
    }

    public int hashCode() {
        int result = this.username.hashCode();
        result = result * 31 + (this.code == null ? 0 : this.code.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvitationDTO)) {
            return false;
        }
        InvitationDTO invitationDTO = (InvitationDTO)other;
        if (!Intrinsics.areEqual((Object)this.username, (Object)invitationDTO.username)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.code, (Object)invitationDTO.code);
    }
}

