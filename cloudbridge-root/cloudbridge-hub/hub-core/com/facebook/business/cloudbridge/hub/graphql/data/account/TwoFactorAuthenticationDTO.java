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

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TwoFactorAuthenticationDTO;", "", "id", "", "enabled", "", "(Ljava/lang/String;Z)V", "getEnabled", "()Z", "setEnabled", "(Z)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TwoFactorAuthenticationDTO {
    @NotNull
    private String id;
    private boolean enabled;

    public TwoFactorAuthenticationDTO(@NotNull String id, boolean enabled) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        this.id = id;
        this.enabled = enabled;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final void setId(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.id = string;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final void setEnabled(boolean bl) {
        this.enabled = bl;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    public final boolean component2() {
        return this.enabled;
    }

    @NotNull
    public final TwoFactorAuthenticationDTO copy(@NotNull String id, boolean enabled) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        return new TwoFactorAuthenticationDTO(id, enabled);
    }

    public static /* synthetic */ TwoFactorAuthenticationDTO copy$default(TwoFactorAuthenticationDTO twoFactorAuthenticationDTO, String string, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = twoFactorAuthenticationDTO.id;
        }
        if ((n & 2) != 0) {
            bl = twoFactorAuthenticationDTO.enabled;
        }
        return twoFactorAuthenticationDTO.copy(string, bl);
    }

    @NotNull
    public String toString() {
        return "TwoFactorAuthenticationDTO(id=" + this.id + ", enabled=" + this.enabled + ")";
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
        if (!(other instanceof TwoFactorAuthenticationDTO)) {
            return false;
        }
        TwoFactorAuthenticationDTO twoFactorAuthenticationDTO = (TwoFactorAuthenticationDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)twoFactorAuthenticationDTO.id)) {
            return false;
        }
        return this.enabled == twoFactorAuthenticationDTO.enabled;
    }
}

