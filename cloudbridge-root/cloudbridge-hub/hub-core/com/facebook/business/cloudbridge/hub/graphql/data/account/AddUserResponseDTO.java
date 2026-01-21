/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.account;

import com.facebook.business.cloudbridge.hub.graphql.data.account.UserDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/AddUserResponseDTO;", "", "userAlreadyExist", "", "invitationLink", "", "user", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserDTO;", "(ZLjava/lang/String;Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserDTO;)V", "getInvitationLink", "()Ljava/lang/String;", "getUser", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserDTO;", "getUserAlreadyExist", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class AddUserResponseDTO {
    private final boolean userAlreadyExist;
    @NotNull
    private final String invitationLink;
    @NotNull
    private final UserDTO user;

    public AddUserResponseDTO(boolean userAlreadyExist, @NotNull String invitationLink, @NotNull UserDTO user) {
        Intrinsics.checkNotNullParameter((Object)invitationLink, (String)"invitationLink");
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        this.userAlreadyExist = userAlreadyExist;
        this.invitationLink = invitationLink;
        this.user = user;
    }

    public final boolean getUserAlreadyExist() {
        return this.userAlreadyExist;
    }

    @NotNull
    public final String getInvitationLink() {
        return this.invitationLink;
    }

    @NotNull
    public final UserDTO getUser() {
        return this.user;
    }

    public final boolean component1() {
        return this.userAlreadyExist;
    }

    @NotNull
    public final String component2() {
        return this.invitationLink;
    }

    @NotNull
    public final UserDTO component3() {
        return this.user;
    }

    @NotNull
    public final AddUserResponseDTO copy(boolean userAlreadyExist, @NotNull String invitationLink, @NotNull UserDTO user) {
        Intrinsics.checkNotNullParameter((Object)invitationLink, (String)"invitationLink");
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        return new AddUserResponseDTO(userAlreadyExist, invitationLink, user);
    }

    public static /* synthetic */ AddUserResponseDTO copy$default(AddUserResponseDTO addUserResponseDTO, boolean bl, String string, UserDTO userDTO, int n, Object object) {
        if ((n & 1) != 0) {
            bl = addUserResponseDTO.userAlreadyExist;
        }
        if ((n & 2) != 0) {
            string = addUserResponseDTO.invitationLink;
        }
        if ((n & 4) != 0) {
            userDTO = addUserResponseDTO.user;
        }
        return addUserResponseDTO.copy(bl, string, userDTO);
    }

    @NotNull
    public String toString() {
        return "AddUserResponseDTO(userAlreadyExist=" + this.userAlreadyExist + ", invitationLink=" + this.invitationLink + ", user=" + this.user + ")";
    }

    public int hashCode() {
        int result2 = Boolean.hashCode(this.userAlreadyExist);
        result2 = result2 * 31 + this.invitationLink.hashCode();
        result2 = result2 * 31 + this.user.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddUserResponseDTO)) {
            return false;
        }
        AddUserResponseDTO addUserResponseDTO = (AddUserResponseDTO)other;
        if (this.userAlreadyExist != addUserResponseDTO.userAlreadyExist) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.invitationLink, (Object)addUserResponseDTO.invitationLink)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.user, (Object)addUserResponseDTO.user);
    }
}

