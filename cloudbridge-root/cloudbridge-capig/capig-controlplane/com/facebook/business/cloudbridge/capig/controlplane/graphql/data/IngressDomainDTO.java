/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003JV\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\t\u0010#\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/IngressDomainDTO;", "", "id", "", "tenantName", "ingress", "cnameResolveSuccess", "", "staticDomain", "tenant1pDomain", "tenant1pDomainStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCnameResolveSuccess", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getId", "()Ljava/lang/String;", "getIngress", "getStaticDomain", "getTenant1pDomain", "getTenant1pDomainStatus", "getTenantName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/IngressDomainDTO;", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class IngressDomainDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String tenantName;
    @NotNull
    private final String ingress;
    @Nullable
    private final Boolean cnameResolveSuccess;
    @NotNull
    private final String staticDomain;
    @NotNull
    private final String tenant1pDomain;
    @NotNull
    private final String tenant1pDomainStatus;

    public IngressDomainDTO(@NotNull String id, @NotNull String tenantName, @NotNull String ingress, @Nullable Boolean cnameResolveSuccess, @NotNull String staticDomain, @NotNull String tenant1pDomain, @NotNull String tenant1pDomainStatus) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)tenantName, (String)"tenantName");
        Intrinsics.checkNotNullParameter((Object)ingress, (String)"ingress");
        Intrinsics.checkNotNullParameter((Object)staticDomain, (String)"staticDomain");
        Intrinsics.checkNotNullParameter((Object)tenant1pDomain, (String)"tenant1pDomain");
        Intrinsics.checkNotNullParameter((Object)tenant1pDomainStatus, (String)"tenant1pDomainStatus");
        this.id = id;
        this.tenantName = tenantName;
        this.ingress = ingress;
        this.cnameResolveSuccess = cnameResolveSuccess;
        this.staticDomain = staticDomain;
        this.tenant1pDomain = tenant1pDomain;
        this.tenant1pDomainStatus = tenant1pDomainStatus;
    }

    public /* synthetic */ IngressDomainDTO(String string, String string2, String string3, Boolean bl, String string4, String string5, String string6, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            bl = true;
        }
        if ((n & 0x10) != 0) {
            string4 = "";
        }
        if ((n & 0x20) != 0) {
            string5 = "";
        }
        if ((n & 0x40) != 0) {
            string6 = "DOMAIN_NOT_SELECTED";
        }
        this(string, string2, string3, bl, string4, string5, string6);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getTenantName() {
        return this.tenantName;
    }

    @NotNull
    public final String getIngress() {
        return this.ingress;
    }

    @Nullable
    public final Boolean getCnameResolveSuccess() {
        return this.cnameResolveSuccess;
    }

    @NotNull
    public final String getStaticDomain() {
        return this.staticDomain;
    }

    @NotNull
    public final String getTenant1pDomain() {
        return this.tenant1pDomain;
    }

    @NotNull
    public final String getTenant1pDomainStatus() {
        return this.tenant1pDomainStatus;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.tenantName;
    }

    @NotNull
    public final String component3() {
        return this.ingress;
    }

    @Nullable
    public final Boolean component4() {
        return this.cnameResolveSuccess;
    }

    @NotNull
    public final String component5() {
        return this.staticDomain;
    }

    @NotNull
    public final String component6() {
        return this.tenant1pDomain;
    }

    @NotNull
    public final String component7() {
        return this.tenant1pDomainStatus;
    }

    @NotNull
    public final IngressDomainDTO copy(@NotNull String id, @NotNull String tenantName, @NotNull String ingress, @Nullable Boolean cnameResolveSuccess, @NotNull String staticDomain, @NotNull String tenant1pDomain, @NotNull String tenant1pDomainStatus) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)tenantName, (String)"tenantName");
        Intrinsics.checkNotNullParameter((Object)ingress, (String)"ingress");
        Intrinsics.checkNotNullParameter((Object)staticDomain, (String)"staticDomain");
        Intrinsics.checkNotNullParameter((Object)tenant1pDomain, (String)"tenant1pDomain");
        Intrinsics.checkNotNullParameter((Object)tenant1pDomainStatus, (String)"tenant1pDomainStatus");
        return new IngressDomainDTO(id, tenantName, ingress, cnameResolveSuccess, staticDomain, tenant1pDomain, tenant1pDomainStatus);
    }

    public static /* synthetic */ IngressDomainDTO copy$default(IngressDomainDTO ingressDomainDTO, String string, String string2, String string3, Boolean bl, String string4, String string5, String string6, int n, Object object) {
        if ((n & 1) != 0) {
            string = ingressDomainDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = ingressDomainDTO.tenantName;
        }
        if ((n & 4) != 0) {
            string3 = ingressDomainDTO.ingress;
        }
        if ((n & 8) != 0) {
            bl = ingressDomainDTO.cnameResolveSuccess;
        }
        if ((n & 0x10) != 0) {
            string4 = ingressDomainDTO.staticDomain;
        }
        if ((n & 0x20) != 0) {
            string5 = ingressDomainDTO.tenant1pDomain;
        }
        if ((n & 0x40) != 0) {
            string6 = ingressDomainDTO.tenant1pDomainStatus;
        }
        return ingressDomainDTO.copy(string, string2, string3, bl, string4, string5, string6);
    }

    @NotNull
    public String toString() {
        return "IngressDomainDTO(id=" + this.id + ", tenantName=" + this.tenantName + ", ingress=" + this.ingress + ", cnameResolveSuccess=" + this.cnameResolveSuccess + ", staticDomain=" + this.staticDomain + ", tenant1pDomain=" + this.tenant1pDomain + ", tenant1pDomainStatus=" + this.tenant1pDomainStatus + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.tenantName.hashCode();
        result = result * 31 + this.ingress.hashCode();
        result = result * 31 + (this.cnameResolveSuccess == null ? 0 : ((Object)this.cnameResolveSuccess).hashCode());
        result = result * 31 + this.staticDomain.hashCode();
        result = result * 31 + this.tenant1pDomain.hashCode();
        result = result * 31 + this.tenant1pDomainStatus.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IngressDomainDTO)) {
            return false;
        }
        IngressDomainDTO ingressDomainDTO = (IngressDomainDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)ingressDomainDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantName, (Object)ingressDomainDTO.tenantName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.ingress, (Object)ingressDomainDTO.ingress)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cnameResolveSuccess, (Object)ingressDomainDTO.cnameResolveSuccess)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.staticDomain, (Object)ingressDomainDTO.staticDomain)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenant1pDomain, (Object)ingressDomainDTO.tenant1pDomain)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.tenant1pDomainStatus, (Object)ingressDomainDTO.tenant1pDomainStatus);
    }
}

