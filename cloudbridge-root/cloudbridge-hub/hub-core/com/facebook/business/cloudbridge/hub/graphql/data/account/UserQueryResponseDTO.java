/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.account;

import com.facebook.business.cloudbridge.hub.graphql.data.account.UserDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserQueryResponseDTO;", "", "id", "", "nextElement", "", "users", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserDTO;", "(Ljava/lang/String;ILjava/util/List;)V", "getId", "()Ljava/lang/String;", "getNextElement", "()I", "getUsers", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class UserQueryResponseDTO {
    @NotNull
    private final String id;
    private final int nextElement;
    @NotNull
    private final List<UserDTO> users;

    public UserQueryResponseDTO(@NotNull String id, int nextElement, @NotNull List<UserDTO> users) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter(users, (String)"users");
        this.id = id;
        this.nextElement = nextElement;
        this.users = users;
    }

    public /* synthetic */ UserQueryResponseDTO(String string, int n, List list, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            string = "";
        }
        if ((n2 & 2) != 0) {
            n = 0;
        }
        if ((n2 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(string, n, list);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getNextElement() {
        return this.nextElement;
    }

    @NotNull
    public final List<UserDTO> getUsers() {
        return this.users;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    public final int component2() {
        return this.nextElement;
    }

    @NotNull
    public final List<UserDTO> component3() {
        return this.users;
    }

    @NotNull
    public final UserQueryResponseDTO copy(@NotNull String id, int nextElement, @NotNull List<UserDTO> users) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter(users, (String)"users");
        return new UserQueryResponseDTO(id, nextElement, users);
    }

    public static /* synthetic */ UserQueryResponseDTO copy$default(UserQueryResponseDTO userQueryResponseDTO, String string, int n, List list, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = userQueryResponseDTO.id;
        }
        if ((n2 & 2) != 0) {
            n = userQueryResponseDTO.nextElement;
        }
        if ((n2 & 4) != 0) {
            list = userQueryResponseDTO.users;
        }
        return userQueryResponseDTO.copy(string, n, list);
    }

    @NotNull
    public String toString() {
        return "UserQueryResponseDTO(id=" + this.id + ", nextElement=" + this.nextElement + ", users=" + this.users + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.nextElement);
        result2 = result2 * 31 + ((Object)this.users).hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserQueryResponseDTO)) {
            return false;
        }
        UserQueryResponseDTO userQueryResponseDTO = (UserQueryResponseDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)userQueryResponseDTO.id)) {
            return false;
        }
        if (this.nextElement != userQueryResponseDTO.nextElement) {
            return false;
        }
        return Intrinsics.areEqual(this.users, userQueryResponseDTO.users);
    }

    public UserQueryResponseDTO() {
        this(null, 0, null, 7, null);
    }
}

