/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.datamodel.tenant;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="Data model is tested in root folder, can be ignored")
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\bH\u00c6\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u00c6\u0003J\t\u0010\u001b\u001a\u00020\bH\u00c6\u0003JK\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\u000b\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;", "", "id", "", "name", "status", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantStatus;", "canPartnerManage", "", "ingressDomains", "", "isSGWTermsAccepted", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantStatus;ZLjava/util/List;Z)V", "getCanPartnerManage", "()Z", "getId", "()Ljava/lang/String;", "getIngressDomains", "()Ljava/util/List;", "getName", "getStatus", "()Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.hub-datamodels.jar-java17"})
public final class Tenant {
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    @NotNull
    private final TenantStatus status;
    private final boolean canPartnerManage;
    @NotNull
    private final List<String> ingressDomains;
    private final boolean isSGWTermsAccepted;

    public Tenant(@NotNull String id, @NotNull String name, @NotNull TenantStatus status, boolean canPartnerManage, @NotNull List<String> ingressDomains, boolean isSGWTermsAccepted) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter(ingressDomains, (String)"ingressDomains");
        this.id = id;
        this.name = name;
        this.status = status;
        this.canPartnerManage = canPartnerManage;
        this.ingressDomains = ingressDomains;
        this.isSGWTermsAccepted = isSGWTermsAccepted;
    }

    public /* synthetic */ Tenant(String string, String string2, TenantStatus tenantStatus, boolean bl, List list, boolean bl2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x10) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 0x20) != 0) {
            bl2 = false;
        }
        this(string, string2, tenantStatus, bl, list, bl2);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final TenantStatus getStatus() {
        return this.status;
    }

    public final boolean getCanPartnerManage() {
        return this.canPartnerManage;
    }

    @NotNull
    public final List<String> getIngressDomains() {
        return this.ingressDomains;
    }

    public final boolean isSGWTermsAccepted() {
        return this.isSGWTermsAccepted;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final TenantStatus component3() {
        return this.status;
    }

    public final boolean component4() {
        return this.canPartnerManage;
    }

    @NotNull
    public final List<String> component5() {
        return this.ingressDomains;
    }

    public final boolean component6() {
        return this.isSGWTermsAccepted;
    }

    @NotNull
    public final Tenant copy(@NotNull String id, @NotNull String name, @NotNull TenantStatus status, boolean canPartnerManage, @NotNull List<String> ingressDomains, boolean isSGWTermsAccepted) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter(ingressDomains, (String)"ingressDomains");
        return new Tenant(id, name, status, canPartnerManage, ingressDomains, isSGWTermsAccepted);
    }

    public static /* synthetic */ Tenant copy$default(Tenant tenant, String string, String string2, TenantStatus tenantStatus, boolean bl, List list, boolean bl2, int n, Object object) {
        if ((n & 1) != 0) {
            string = tenant.id;
        }
        if ((n & 2) != 0) {
            string2 = tenant.name;
        }
        if ((n & 4) != 0) {
            tenantStatus = tenant.status;
        }
        if ((n & 8) != 0) {
            bl = tenant.canPartnerManage;
        }
        if ((n & 0x10) != 0) {
            list = tenant.ingressDomains;
        }
        if ((n & 0x20) != 0) {
            bl2 = tenant.isSGWTermsAccepted;
        }
        return tenant.copy(string, string2, tenantStatus, bl, list, bl2);
    }

    @NotNull
    public String toString() {
        return "Tenant(id=" + this.id + ", name=" + this.name + ", status=" + this.status + ", canPartnerManage=" + this.canPartnerManage + ", ingressDomains=" + this.ingressDomains + ", isSGWTermsAccepted=" + this.isSGWTermsAccepted + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + this.status.hashCode();
        result = result * 31 + Boolean.hashCode(this.canPartnerManage);
        result = result * 31 + ((Object)this.ingressDomains).hashCode();
        result = result * 31 + Boolean.hashCode(this.isSGWTermsAccepted);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Tenant)) {
            return false;
        }
        Tenant tenant = (Tenant)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)tenant.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)tenant.name)) {
            return false;
        }
        if (this.status != tenant.status) {
            return false;
        }
        if (this.canPartnerManage != tenant.canPartnerManage) {
            return false;
        }
        if (!Intrinsics.areEqual(this.ingressDomains, tenant.ingressDomains)) {
            return false;
        }
        return this.isSGWTermsAccepted == tenant.isSGWTermsAccepted;
    }
}

