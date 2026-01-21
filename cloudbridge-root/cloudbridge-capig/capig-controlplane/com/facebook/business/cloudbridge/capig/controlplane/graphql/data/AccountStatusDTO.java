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

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/AccountStatusDTO;", "", "name", "", "status", "", "connectionIds", "", "(Ljava/lang/String;ILjava/util/List;)V", "getConnectionIds", "()Ljava/util/List;", "getName", "()Ljava/lang/String;", "getStatus", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class AccountStatusDTO {
    @NotNull
    private final String name;
    private final int status;
    @NotNull
    private final List<String> connectionIds;

    public AccountStatusDTO(@NotNull String name, int status, @NotNull List<String> connectionIds) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(connectionIds, (String)"connectionIds");
        this.name = name;
        this.status = status;
        this.connectionIds = connectionIds;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final List<String> getConnectionIds() {
        return this.connectionIds;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.status;
    }

    @NotNull
    public final List<String> component3() {
        return this.connectionIds;
    }

    @NotNull
    public final AccountStatusDTO copy(@NotNull String name, int status, @NotNull List<String> connectionIds) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(connectionIds, (String)"connectionIds");
        return new AccountStatusDTO(name, status, connectionIds);
    }

    public static /* synthetic */ AccountStatusDTO copy$default(AccountStatusDTO accountStatusDTO, String string, int n, List list, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = accountStatusDTO.name;
        }
        if ((n2 & 2) != 0) {
            n = accountStatusDTO.status;
        }
        if ((n2 & 4) != 0) {
            list = accountStatusDTO.connectionIds;
        }
        return accountStatusDTO.copy(string, n, list);
    }

    @NotNull
    public String toString() {
        return "AccountStatusDTO(name=" + this.name + ", status=" + this.status + ", connectionIds=" + this.connectionIds + ")";
    }

    public int hashCode() {
        int result = this.name.hashCode();
        result = result * 31 + Integer.hashCode(this.status);
        result = result * 31 + ((Object)this.connectionIds).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountStatusDTO)) {
            return false;
        }
        AccountStatusDTO accountStatusDTO = (AccountStatusDTO)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)accountStatusDTO.name)) {
            return false;
        }
        if (this.status != accountStatusDTO.status) {
            return false;
        }
        return Intrinsics.areEqual(this.connectionIds, accountStatusDTO.connectionIds);
    }
}

