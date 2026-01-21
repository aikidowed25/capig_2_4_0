/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/DomainsDTO;", "", "primaryDomain", "", "fallbackDomain", "hubDomain", "hubPrimaryDomain", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFallbackDomain", "()Ljava/lang/String;", "getHubDomain", "getHubPrimaryDomain", "getPrimaryDomain", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class DomainsDTO {
    @NotNull
    private final String primaryDomain;
    @NotNull
    private final String fallbackDomain;
    @NotNull
    private final String hubDomain;
    @NotNull
    private final String hubPrimaryDomain;

    public DomainsDTO(@NotNull String primaryDomain, @NotNull String fallbackDomain, @NotNull String hubDomain, @NotNull String hubPrimaryDomain) {
        Intrinsics.checkNotNullParameter((Object)primaryDomain, (String)"primaryDomain");
        Intrinsics.checkNotNullParameter((Object)fallbackDomain, (String)"fallbackDomain");
        Intrinsics.checkNotNullParameter((Object)hubDomain, (String)"hubDomain");
        Intrinsics.checkNotNullParameter((Object)hubPrimaryDomain, (String)"hubPrimaryDomain");
        this.primaryDomain = primaryDomain;
        this.fallbackDomain = fallbackDomain;
        this.hubDomain = hubDomain;
        this.hubPrimaryDomain = hubPrimaryDomain;
    }

    @NotNull
    public final String getPrimaryDomain() {
        return this.primaryDomain;
    }

    @NotNull
    public final String getFallbackDomain() {
        return this.fallbackDomain;
    }

    @NotNull
    public final String getHubDomain() {
        return this.hubDomain;
    }

    @NotNull
    public final String getHubPrimaryDomain() {
        return this.hubPrimaryDomain;
    }

    @NotNull
    public final String component1() {
        return this.primaryDomain;
    }

    @NotNull
    public final String component2() {
        return this.fallbackDomain;
    }

    @NotNull
    public final String component3() {
        return this.hubDomain;
    }

    @NotNull
    public final String component4() {
        return this.hubPrimaryDomain;
    }

    @NotNull
    public final DomainsDTO copy(@NotNull String primaryDomain, @NotNull String fallbackDomain, @NotNull String hubDomain, @NotNull String hubPrimaryDomain) {
        Intrinsics.checkNotNullParameter((Object)primaryDomain, (String)"primaryDomain");
        Intrinsics.checkNotNullParameter((Object)fallbackDomain, (String)"fallbackDomain");
        Intrinsics.checkNotNullParameter((Object)hubDomain, (String)"hubDomain");
        Intrinsics.checkNotNullParameter((Object)hubPrimaryDomain, (String)"hubPrimaryDomain");
        return new DomainsDTO(primaryDomain, fallbackDomain, hubDomain, hubPrimaryDomain);
    }

    public static /* synthetic */ DomainsDTO copy$default(DomainsDTO domainsDTO, String string, String string2, String string3, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            string = domainsDTO.primaryDomain;
        }
        if ((n & 2) != 0) {
            string2 = domainsDTO.fallbackDomain;
        }
        if ((n & 4) != 0) {
            string3 = domainsDTO.hubDomain;
        }
        if ((n & 8) != 0) {
            string4 = domainsDTO.hubPrimaryDomain;
        }
        return domainsDTO.copy(string, string2, string3, string4);
    }

    @NotNull
    public String toString() {
        return "DomainsDTO(primaryDomain=" + this.primaryDomain + ", fallbackDomain=" + this.fallbackDomain + ", hubDomain=" + this.hubDomain + ", hubPrimaryDomain=" + this.hubPrimaryDomain + ")";
    }

    public int hashCode() {
        int result2 = this.primaryDomain.hashCode();
        result2 = result2 * 31 + this.fallbackDomain.hashCode();
        result2 = result2 * 31 + this.hubDomain.hashCode();
        result2 = result2 * 31 + this.hubPrimaryDomain.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DomainsDTO)) {
            return false;
        }
        DomainsDTO domainsDTO = (DomainsDTO)other;
        if (!Intrinsics.areEqual((Object)this.primaryDomain, (Object)domainsDTO.primaryDomain)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.fallbackDomain, (Object)domainsDTO.fallbackDomain)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.hubDomain, (Object)domainsDTO.hubDomain)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.hubPrimaryDomain, (Object)domainsDTO.hubPrimaryDomain);
    }
}

