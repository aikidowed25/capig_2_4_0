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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0006J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0004H\u00c6\u0003J#\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0004H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PrepareWebsiteLauncherResponseDTO;", "", "redirectUrls", "", "", "token", "(Ljava/util/List;Ljava/lang/String;)V", "getRedirectUrls", "()Ljava/util/List;", "getToken", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class PrepareWebsiteLauncherResponseDTO {
    @NotNull
    private final List<String> redirectUrls;
    @NotNull
    private final String token;

    public PrepareWebsiteLauncherResponseDTO(@NotNull List<String> redirectUrls, @NotNull String token) {
        Intrinsics.checkNotNullParameter(redirectUrls, (String)"redirectUrls");
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        this.redirectUrls = redirectUrls;
        this.token = token;
    }

    @NotNull
    public final List<String> getRedirectUrls() {
        return this.redirectUrls;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final List<String> component1() {
        return this.redirectUrls;
    }

    @NotNull
    public final String component2() {
        return this.token;
    }

    @NotNull
    public final PrepareWebsiteLauncherResponseDTO copy(@NotNull List<String> redirectUrls, @NotNull String token) {
        Intrinsics.checkNotNullParameter(redirectUrls, (String)"redirectUrls");
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        return new PrepareWebsiteLauncherResponseDTO(redirectUrls, token);
    }

    public static /* synthetic */ PrepareWebsiteLauncherResponseDTO copy$default(PrepareWebsiteLauncherResponseDTO prepareWebsiteLauncherResponseDTO, List list, String string, int n, Object object) {
        if ((n & 1) != 0) {
            list = prepareWebsiteLauncherResponseDTO.redirectUrls;
        }
        if ((n & 2) != 0) {
            string = prepareWebsiteLauncherResponseDTO.token;
        }
        return prepareWebsiteLauncherResponseDTO.copy(list, string);
    }

    @NotNull
    public String toString() {
        return "PrepareWebsiteLauncherResponseDTO(redirectUrls=" + this.redirectUrls + ", token=" + this.token + ")";
    }

    public int hashCode() {
        int result = ((Object)this.redirectUrls).hashCode();
        result = result * 31 + this.token.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrepareWebsiteLauncherResponseDTO)) {
            return false;
        }
        PrepareWebsiteLauncherResponseDTO prepareWebsiteLauncherResponseDTO = (PrepareWebsiteLauncherResponseDTO)other;
        if (!Intrinsics.areEqual(this.redirectUrls, prepareWebsiteLauncherResponseDTO.redirectUrls)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.token, (Object)prepareWebsiteLauncherResponseDTO.token);
    }
}

