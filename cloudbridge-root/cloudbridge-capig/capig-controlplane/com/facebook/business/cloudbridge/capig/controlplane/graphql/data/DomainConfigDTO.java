/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.expediagroup.graphql.generator.annotations.GraphQLName
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.expediagroup.graphql.generator.annotations.GraphQLName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@GraphQLName(value="DomainConfig")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003JO\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DomainConfigDTO;", "", "primaryDomainName", "", "fallbackDomainName", "domainManageStatus", "hubDomainName", "hubPrimaryDomainName", "isCDNEnabled", "", "domainSetupOption", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getDomainManageStatus", "()Ljava/lang/String;", "getDomainSetupOption", "getFallbackDomainName", "getHubDomainName", "getHubPrimaryDomainName", "()Z", "getPrimaryDomainName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DomainConfigDTO {
    @NotNull
    private final String primaryDomainName;
    @NotNull
    private final String fallbackDomainName;
    @NotNull
    private final String domainManageStatus;
    @NotNull
    private final String hubDomainName;
    @NotNull
    private final String hubPrimaryDomainName;
    private final boolean isCDNEnabled;
    @NotNull
    private final String domainSetupOption;

    public DomainConfigDTO(@NotNull String primaryDomainName, @NotNull String fallbackDomainName, @NotNull String domainManageStatus, @NotNull String hubDomainName, @NotNull String hubPrimaryDomainName, boolean isCDNEnabled2, @NotNull String domainSetupOption) {
        Intrinsics.checkNotNullParameter((Object)primaryDomainName, (String)"primaryDomainName");
        Intrinsics.checkNotNullParameter((Object)fallbackDomainName, (String)"fallbackDomainName");
        Intrinsics.checkNotNullParameter((Object)domainManageStatus, (String)"domainManageStatus");
        Intrinsics.checkNotNullParameter((Object)hubDomainName, (String)"hubDomainName");
        Intrinsics.checkNotNullParameter((Object)hubPrimaryDomainName, (String)"hubPrimaryDomainName");
        Intrinsics.checkNotNullParameter((Object)domainSetupOption, (String)"domainSetupOption");
        this.primaryDomainName = primaryDomainName;
        this.fallbackDomainName = fallbackDomainName;
        this.domainManageStatus = domainManageStatus;
        this.hubDomainName = hubDomainName;
        this.hubPrimaryDomainName = hubPrimaryDomainName;
        this.isCDNEnabled = isCDNEnabled2;
        this.domainSetupOption = domainSetupOption;
    }

    public /* synthetic */ DomainConfigDTO(String string, String string2, String string3, String string4, String string5, boolean bl, String string6, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = "";
        }
        if ((n & 4) != 0) {
            string3 = "DOMAIN_NOT_SELECTED";
        }
        if ((n & 8) != 0) {
            string4 = "";
        }
        if ((n & 0x10) != 0) {
            string5 = "";
        }
        if ((n & 0x20) != 0) {
            bl = true;
        }
        if ((n & 0x40) != 0) {
            string6 = "EMPTY";
        }
        this(string, string2, string3, string4, string5, bl, string6);
    }

    @NotNull
    public final String getPrimaryDomainName() {
        return this.primaryDomainName;
    }

    @NotNull
    public final String getFallbackDomainName() {
        return this.fallbackDomainName;
    }

    @NotNull
    public final String getDomainManageStatus() {
        return this.domainManageStatus;
    }

    @NotNull
    public final String getHubDomainName() {
        return this.hubDomainName;
    }

    @NotNull
    public final String getHubPrimaryDomainName() {
        return this.hubPrimaryDomainName;
    }

    public final boolean isCDNEnabled() {
        return this.isCDNEnabled;
    }

    @NotNull
    public final String getDomainSetupOption() {
        return this.domainSetupOption;
    }

    @NotNull
    public final String component1() {
        return this.primaryDomainName;
    }

    @NotNull
    public final String component2() {
        return this.fallbackDomainName;
    }

    @NotNull
    public final String component3() {
        return this.domainManageStatus;
    }

    @NotNull
    public final String component4() {
        return this.hubDomainName;
    }

    @NotNull
    public final String component5() {
        return this.hubPrimaryDomainName;
    }

    public final boolean component6() {
        return this.isCDNEnabled;
    }

    @NotNull
    public final String component7() {
        return this.domainSetupOption;
    }

    @NotNull
    public final DomainConfigDTO copy(@NotNull String primaryDomainName, @NotNull String fallbackDomainName, @NotNull String domainManageStatus, @NotNull String hubDomainName, @NotNull String hubPrimaryDomainName, boolean isCDNEnabled2, @NotNull String domainSetupOption) {
        Intrinsics.checkNotNullParameter((Object)primaryDomainName, (String)"primaryDomainName");
        Intrinsics.checkNotNullParameter((Object)fallbackDomainName, (String)"fallbackDomainName");
        Intrinsics.checkNotNullParameter((Object)domainManageStatus, (String)"domainManageStatus");
        Intrinsics.checkNotNullParameter((Object)hubDomainName, (String)"hubDomainName");
        Intrinsics.checkNotNullParameter((Object)hubPrimaryDomainName, (String)"hubPrimaryDomainName");
        Intrinsics.checkNotNullParameter((Object)domainSetupOption, (String)"domainSetupOption");
        return new DomainConfigDTO(primaryDomainName, fallbackDomainName, domainManageStatus, hubDomainName, hubPrimaryDomainName, isCDNEnabled2, domainSetupOption);
    }

    public static /* synthetic */ DomainConfigDTO copy$default(DomainConfigDTO domainConfigDTO, String string, String string2, String string3, String string4, String string5, boolean bl, String string6, int n, Object object) {
        if ((n & 1) != 0) {
            string = domainConfigDTO.primaryDomainName;
        }
        if ((n & 2) != 0) {
            string2 = domainConfigDTO.fallbackDomainName;
        }
        if ((n & 4) != 0) {
            string3 = domainConfigDTO.domainManageStatus;
        }
        if ((n & 8) != 0) {
            string4 = domainConfigDTO.hubDomainName;
        }
        if ((n & 0x10) != 0) {
            string5 = domainConfigDTO.hubPrimaryDomainName;
        }
        if ((n & 0x20) != 0) {
            bl = domainConfigDTO.isCDNEnabled;
        }
        if ((n & 0x40) != 0) {
            string6 = domainConfigDTO.domainSetupOption;
        }
        return domainConfigDTO.copy(string, string2, string3, string4, string5, bl, string6);
    }

    @NotNull
    public String toString() {
        return "DomainConfigDTO(primaryDomainName=" + this.primaryDomainName + ", fallbackDomainName=" + this.fallbackDomainName + ", domainManageStatus=" + this.domainManageStatus + ", hubDomainName=" + this.hubDomainName + ", hubPrimaryDomainName=" + this.hubPrimaryDomainName + ", isCDNEnabled=" + this.isCDNEnabled + ", domainSetupOption=" + this.domainSetupOption + ")";
    }

    public int hashCode() {
        int result = this.primaryDomainName.hashCode();
        result = result * 31 + this.fallbackDomainName.hashCode();
        result = result * 31 + this.domainManageStatus.hashCode();
        result = result * 31 + this.hubDomainName.hashCode();
        result = result * 31 + this.hubPrimaryDomainName.hashCode();
        result = result * 31 + Boolean.hashCode(this.isCDNEnabled);
        result = result * 31 + this.domainSetupOption.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DomainConfigDTO)) {
            return false;
        }
        DomainConfigDTO domainConfigDTO = (DomainConfigDTO)other;
        if (!Intrinsics.areEqual((Object)this.primaryDomainName, (Object)domainConfigDTO.primaryDomainName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.fallbackDomainName, (Object)domainConfigDTO.fallbackDomainName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.domainManageStatus, (Object)domainConfigDTO.domainManageStatus)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.hubDomainName, (Object)domainConfigDTO.hubDomainName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.hubPrimaryDomainName, (Object)domainConfigDTO.hubPrimaryDomainName)) {
            return false;
        }
        if (this.isCDNEnabled != domainConfigDTO.isCDNEnabled) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.domainSetupOption, (Object)domainConfigDTO.domainSetupOption);
    }

    public DomainConfigDTO() {
        this(null, null, null, null, null, false, null, 127, null);
    }
}

