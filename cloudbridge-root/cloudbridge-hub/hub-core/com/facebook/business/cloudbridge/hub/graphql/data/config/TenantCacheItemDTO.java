/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.config;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0007H\u00c6\u0003J\t\u0010 \u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u00c6\u0003JK\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u00c6\u0001J\u0013\u0010#\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010%\u001a\u00020&H\u00d6\u0001J\t\u0010'\u001a\u00020\u0003H\u00d6\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\r\"\u0004\b\u0014\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016\u00a8\u0006("}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/config/TenantCacheItemDTO;", "", "tenantId", "", "name", "status", "canPartnerManage", "", "isSGWTermsAccepted", "ingressDomains", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/List;)V", "getCanPartnerManage", "()Z", "setCanPartnerManage", "(Z)V", "getIngressDomains", "()Ljava/util/List;", "setIngressDomains", "(Ljava/util/List;)V", "setSGWTermsAccepted", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getStatus", "setStatus", "getTenantId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantCacheItemDTO {
    @NotNull
    private final String tenantId;
    @NotNull
    private String name;
    @NotNull
    private String status;
    private boolean canPartnerManage;
    private boolean isSGWTermsAccepted;
    @NotNull
    private List<String> ingressDomains;

    public TenantCacheItemDTO(@NotNull String tenantId, @NotNull String name, @NotNull String status2, boolean canPartnerManage, boolean isSGWTermsAccepted, @NotNull List<String> ingressDomains) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)status2, (String)"status");
        Intrinsics.checkNotNullParameter(ingressDomains, (String)"ingressDomains");
        this.tenantId = tenantId;
        this.name = name;
        this.status = status2;
        this.canPartnerManage = canPartnerManage;
        this.isSGWTermsAccepted = isSGWTermsAccepted;
        this.ingressDomains = ingressDomains;
    }

    @NotNull
    public final String getTenantId() {
        return this.tenantId;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final void setName(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.name = string;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.status = string;
    }

    public final boolean getCanPartnerManage() {
        return this.canPartnerManage;
    }

    public final void setCanPartnerManage(boolean bl) {
        this.canPartnerManage = bl;
    }

    public final boolean isSGWTermsAccepted() {
        return this.isSGWTermsAccepted;
    }

    public final void setSGWTermsAccepted(boolean bl) {
        this.isSGWTermsAccepted = bl;
    }

    @NotNull
    public final List<String> getIngressDomains() {
        return this.ingressDomains;
    }

    public final void setIngressDomains(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
        this.ingressDomains = list;
    }

    @NotNull
    public final String component1() {
        return this.tenantId;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.status;
    }

    public final boolean component4() {
        return this.canPartnerManage;
    }

    public final boolean component5() {
        return this.isSGWTermsAccepted;
    }

    @NotNull
    public final List<String> component6() {
        return this.ingressDomains;
    }

    @NotNull
    public final TenantCacheItemDTO copy(@NotNull String tenantId, @NotNull String name, @NotNull String status2, boolean canPartnerManage, boolean isSGWTermsAccepted, @NotNull List<String> ingressDomains) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)status2, (String)"status");
        Intrinsics.checkNotNullParameter(ingressDomains, (String)"ingressDomains");
        return new TenantCacheItemDTO(tenantId, name, status2, canPartnerManage, isSGWTermsAccepted, ingressDomains);
    }

    public static /* synthetic */ TenantCacheItemDTO copy$default(TenantCacheItemDTO tenantCacheItemDTO, String string, String string2, String string3, boolean bl, boolean bl2, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = tenantCacheItemDTO.tenantId;
        }
        if ((n & 2) != 0) {
            string2 = tenantCacheItemDTO.name;
        }
        if ((n & 4) != 0) {
            string3 = tenantCacheItemDTO.status;
        }
        if ((n & 8) != 0) {
            bl = tenantCacheItemDTO.canPartnerManage;
        }
        if ((n & 0x10) != 0) {
            bl2 = tenantCacheItemDTO.isSGWTermsAccepted;
        }
        if ((n & 0x20) != 0) {
            list = tenantCacheItemDTO.ingressDomains;
        }
        return tenantCacheItemDTO.copy(string, string2, string3, bl, bl2, list);
    }

    @NotNull
    public String toString() {
        return "TenantCacheItemDTO(tenantId=" + this.tenantId + ", name=" + this.name + ", status=" + this.status + ", canPartnerManage=" + this.canPartnerManage + ", isSGWTermsAccepted=" + this.isSGWTermsAccepted + ", ingressDomains=" + this.ingressDomains + ")";
    }

    public int hashCode() {
        int result2 = this.tenantId.hashCode();
        result2 = result2 * 31 + this.name.hashCode();
        result2 = result2 * 31 + this.status.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.canPartnerManage);
        result2 = result2 * 31 + Boolean.hashCode(this.isSGWTermsAccepted);
        result2 = result2 * 31 + ((Object)this.ingressDomains).hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantCacheItemDTO)) {
            return false;
        }
        TenantCacheItemDTO tenantCacheItemDTO = (TenantCacheItemDTO)other;
        if (!Intrinsics.areEqual((Object)this.tenantId, (Object)tenantCacheItemDTO.tenantId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)tenantCacheItemDTO.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)tenantCacheItemDTO.status)) {
            return false;
        }
        if (this.canPartnerManage != tenantCacheItemDTO.canPartnerManage) {
            return false;
        }
        if (this.isSGWTermsAccepted != tenantCacheItemDTO.isSGWTermsAccepted) {
            return false;
        }
        return Intrinsics.areEqual(this.ingressDomains, tenantCacheItemDTO.ingressDomains);
    }
}

