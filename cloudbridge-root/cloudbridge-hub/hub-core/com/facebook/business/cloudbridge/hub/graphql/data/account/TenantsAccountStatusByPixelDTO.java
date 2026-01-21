/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.account;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantsAccountStatusByPixelDTO;", "", "notPublishingToMeta", "", "notPublishingToCloudBridge", "badTokens", "(III)V", "getBadTokens", "()I", "getNotPublishingToCloudBridge", "getNotPublishingToMeta", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantsAccountStatusByPixelDTO {
    private final int notPublishingToMeta;
    private final int notPublishingToCloudBridge;
    private final int badTokens;

    public TenantsAccountStatusByPixelDTO(int notPublishingToMeta, int notPublishingToCloudBridge, int badTokens) {
        this.notPublishingToMeta = notPublishingToMeta;
        this.notPublishingToCloudBridge = notPublishingToCloudBridge;
        this.badTokens = badTokens;
    }

    public /* synthetic */ TenantsAccountStatusByPixelDTO(int n, int n2, int n3, int n4, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n4 & 1) != 0) {
            n = 0;
        }
        if ((n4 & 2) != 0) {
            n2 = 0;
        }
        if ((n4 & 4) != 0) {
            n3 = 0;
        }
        this(n, n2, n3);
    }

    public final int getNotPublishingToMeta() {
        return this.notPublishingToMeta;
    }

    public final int getNotPublishingToCloudBridge() {
        return this.notPublishingToCloudBridge;
    }

    public final int getBadTokens() {
        return this.badTokens;
    }

    public final int component1() {
        return this.notPublishingToMeta;
    }

    public final int component2() {
        return this.notPublishingToCloudBridge;
    }

    public final int component3() {
        return this.badTokens;
    }

    @NotNull
    public final TenantsAccountStatusByPixelDTO copy(int notPublishingToMeta, int notPublishingToCloudBridge, int badTokens) {
        return new TenantsAccountStatusByPixelDTO(notPublishingToMeta, notPublishingToCloudBridge, badTokens);
    }

    public static /* synthetic */ TenantsAccountStatusByPixelDTO copy$default(TenantsAccountStatusByPixelDTO tenantsAccountStatusByPixelDTO, int n, int n2, int n3, int n4, Object object) {
        if ((n4 & 1) != 0) {
            n = tenantsAccountStatusByPixelDTO.notPublishingToMeta;
        }
        if ((n4 & 2) != 0) {
            n2 = tenantsAccountStatusByPixelDTO.notPublishingToCloudBridge;
        }
        if ((n4 & 4) != 0) {
            n3 = tenantsAccountStatusByPixelDTO.badTokens;
        }
        return tenantsAccountStatusByPixelDTO.copy(n, n2, n3);
    }

    @NotNull
    public String toString() {
        return "TenantsAccountStatusByPixelDTO(notPublishingToMeta=" + this.notPublishingToMeta + ", notPublishingToCloudBridge=" + this.notPublishingToCloudBridge + ", badTokens=" + this.badTokens + ")";
    }

    public int hashCode() {
        int result2 = Integer.hashCode(this.notPublishingToMeta);
        result2 = result2 * 31 + Integer.hashCode(this.notPublishingToCloudBridge);
        result2 = result2 * 31 + Integer.hashCode(this.badTokens);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantsAccountStatusByPixelDTO)) {
            return false;
        }
        TenantsAccountStatusByPixelDTO tenantsAccountStatusByPixelDTO = (TenantsAccountStatusByPixelDTO)other;
        if (this.notPublishingToMeta != tenantsAccountStatusByPixelDTO.notPublishingToMeta) {
            return false;
        }
        if (this.notPublishingToCloudBridge != tenantsAccountStatusByPixelDTO.notPublishingToCloudBridge) {
            return false;
        }
        return this.badTokens == tenantsAccountStatusByPixelDTO.badTokens;
    }

    public TenantsAccountStatusByPixelDTO() {
        this(0, 0, 0, 7, null);
    }
}

