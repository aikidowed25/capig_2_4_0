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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PartnerIntegrationsDTO;", "", "isEnabled", "", "hostUrl", "", "content", "partnerEnabledRedirection", "isCurrentUserAdminPartner", "(ZLjava/lang/String;Ljava/lang/String;ZZ)V", "getContent", "()Ljava/lang/String;", "getHostUrl", "()Z", "getPartnerEnabledRedirection", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class PartnerIntegrationsDTO {
    private final boolean isEnabled;
    @NotNull
    private final String hostUrl;
    @NotNull
    private final String content;
    private final boolean partnerEnabledRedirection;
    private final boolean isCurrentUserAdminPartner;

    public PartnerIntegrationsDTO(boolean isEnabled, @NotNull String hostUrl, @NotNull String content, boolean partnerEnabledRedirection, boolean isCurrentUserAdminPartner) {
        Intrinsics.checkNotNullParameter((Object)hostUrl, (String)"hostUrl");
        Intrinsics.checkNotNullParameter((Object)content, (String)"content");
        this.isEnabled = isEnabled;
        this.hostUrl = hostUrl;
        this.content = content;
        this.partnerEnabledRedirection = partnerEnabledRedirection;
        this.isCurrentUserAdminPartner = isCurrentUserAdminPartner;
    }

    public /* synthetic */ PartnerIntegrationsDTO(boolean bl, String string, String string2, boolean bl2, boolean bl3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = false;
        }
        if ((n & 2) != 0) {
            string = "";
        }
        if ((n & 4) != 0) {
            string2 = "";
        }
        if ((n & 8) != 0) {
            bl2 = false;
        }
        if ((n & 0x10) != 0) {
            bl3 = false;
        }
        this(bl, string, string2, bl2, bl3);
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public final String getHostUrl() {
        return this.hostUrl;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final boolean getPartnerEnabledRedirection() {
        return this.partnerEnabledRedirection;
    }

    public final boolean isCurrentUserAdminPartner() {
        return this.isCurrentUserAdminPartner;
    }

    public final boolean component1() {
        return this.isEnabled;
    }

    @NotNull
    public final String component2() {
        return this.hostUrl;
    }

    @NotNull
    public final String component3() {
        return this.content;
    }

    public final boolean component4() {
        return this.partnerEnabledRedirection;
    }

    public final boolean component5() {
        return this.isCurrentUserAdminPartner;
    }

    @NotNull
    public final PartnerIntegrationsDTO copy(boolean isEnabled, @NotNull String hostUrl, @NotNull String content, boolean partnerEnabledRedirection, boolean isCurrentUserAdminPartner) {
        Intrinsics.checkNotNullParameter((Object)hostUrl, (String)"hostUrl");
        Intrinsics.checkNotNullParameter((Object)content, (String)"content");
        return new PartnerIntegrationsDTO(isEnabled, hostUrl, content, partnerEnabledRedirection, isCurrentUserAdminPartner);
    }

    public static /* synthetic */ PartnerIntegrationsDTO copy$default(PartnerIntegrationsDTO partnerIntegrationsDTO, boolean bl, String string, String string2, boolean bl2, boolean bl3, int n, Object object) {
        if ((n & 1) != 0) {
            bl = partnerIntegrationsDTO.isEnabled;
        }
        if ((n & 2) != 0) {
            string = partnerIntegrationsDTO.hostUrl;
        }
        if ((n & 4) != 0) {
            string2 = partnerIntegrationsDTO.content;
        }
        if ((n & 8) != 0) {
            bl2 = partnerIntegrationsDTO.partnerEnabledRedirection;
        }
        if ((n & 0x10) != 0) {
            bl3 = partnerIntegrationsDTO.isCurrentUserAdminPartner;
        }
        return partnerIntegrationsDTO.copy(bl, string, string2, bl2, bl3);
    }

    @NotNull
    public String toString() {
        return "PartnerIntegrationsDTO(isEnabled=" + this.isEnabled + ", hostUrl=" + this.hostUrl + ", content=" + this.content + ", partnerEnabledRedirection=" + this.partnerEnabledRedirection + ", isCurrentUserAdminPartner=" + this.isCurrentUserAdminPartner + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.isEnabled);
        result = result * 31 + this.hostUrl.hashCode();
        result = result * 31 + this.content.hashCode();
        result = result * 31 + Boolean.hashCode(this.partnerEnabledRedirection);
        result = result * 31 + Boolean.hashCode(this.isCurrentUserAdminPartner);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerIntegrationsDTO)) {
            return false;
        }
        PartnerIntegrationsDTO partnerIntegrationsDTO = (PartnerIntegrationsDTO)other;
        if (this.isEnabled != partnerIntegrationsDTO.isEnabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.hostUrl, (Object)partnerIntegrationsDTO.hostUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.content, (Object)partnerIntegrationsDTO.content)) {
            return false;
        }
        if (this.partnerEnabledRedirection != partnerIntegrationsDTO.partnerEnabledRedirection) {
            return false;
        }
        return this.isCurrentUserAdminPartner == partnerIntegrationsDTO.isCurrentUserAdminPartner;
    }

    public PartnerIntegrationsDTO() {
        this(false, null, null, false, false, 31, null);
    }
}

