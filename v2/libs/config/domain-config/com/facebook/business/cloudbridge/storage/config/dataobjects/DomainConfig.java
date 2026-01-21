/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0003\u0010\b\u001a\u00020\u0003\u0012\b\b\u0003\u0010\t\u001a\u00020\u0003\u0012\b\b\u0003\u0010\n\u001a\u00020\u000b\u0012\b\b\u0003\u0010\f\u001a\u00020\u000b\u0012\b\b\u0003\u0010\r\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u000bH\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u000bH\u00c6\u0003J\t\u0010\"\u001a\u00020\u000bH\u00c6\u0003Jm\u0010#\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\u00032\b\b\u0003\u0010\n\u001a\u00020\u000b2\b\b\u0003\u0010\f\u001a\u00020\u000b2\b\b\u0003\u0010\r\u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010$\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010&H\u00d6\u0003J\b\u0010'\u001a\u00020\u0003H\u0017J\t\u0010(\u001a\u00020)H\u00d6\u0001J\t\u0010*\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\f\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\r\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010\u00a8\u0006+"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "primaryDomainName", "", "fallbackDomainName", "domainManageStatus", "domainSetUpOption", "cloudfrontDomainManageStatus", "hubDomainName", "hubPrimaryDomainName", "isNeedsOBDomainBootstrap", "", "emOBCreated", "is1PCDNDomainNeeded", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZ)V", "getCloudfrontDomainManageStatus", "()Ljava/lang/String;", "getDomainManageStatus", "getDomainSetUpOption", "getEmOBCreated", "()Z", "getFallbackDomainName", "getHubDomainName", "getHubPrimaryDomainName", "getPrimaryDomainName", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.domain-config.jar-java17"})
public final class DomainConfig
extends ConfigObject {
    @NotNull
    private final String primaryDomainName;
    @NotNull
    private final String fallbackDomainName;
    @NotNull
    private final String domainManageStatus;
    @NotNull
    private final String domainSetUpOption;
    @NotNull
    private final String cloudfrontDomainManageStatus;
    @NotNull
    private final String hubDomainName;
    @NotNull
    private final String hubPrimaryDomainName;
    private final boolean isNeedsOBDomainBootstrap;
    private final boolean emOBCreated;
    private final boolean is1PCDNDomainNeeded;

    public DomainConfig(@JsonProperty(value="PRIMARY_DOMAIN_NAME") @NotNull String primaryDomainName, @JsonProperty(value="FALLBACK_DOMAIN_NAME") @NotNull String fallbackDomainName, @NotNull String domainManageStatus, @NotNull String domainSetUpOption, @NotNull String cloudfrontDomainManageStatus, @JsonProperty(value="HUB_DOMAIN_NAME") @NotNull String hubDomainName, @JsonProperty(value="HUB_PRIMARY_DOMAIN_NAME") @NotNull String hubPrimaryDomainName, @JsonProperty(value="IS_NEEDS_OB_DOMAIN_BOOTSTRAP") boolean isNeedsOBDomainBootstrap, @JsonProperty(value="EM_OB_CREATED") boolean emOBCreated, @JsonProperty(value="IS_1P_CDN_DOMAIN_NEEDED") boolean is1PCDNDomainNeeded) {
        Intrinsics.checkNotNullParameter((Object)primaryDomainName, (String)"primaryDomainName");
        Intrinsics.checkNotNullParameter((Object)fallbackDomainName, (String)"fallbackDomainName");
        Intrinsics.checkNotNullParameter((Object)domainManageStatus, (String)"domainManageStatus");
        Intrinsics.checkNotNullParameter((Object)domainSetUpOption, (String)"domainSetUpOption");
        Intrinsics.checkNotNullParameter((Object)cloudfrontDomainManageStatus, (String)"cloudfrontDomainManageStatus");
        Intrinsics.checkNotNullParameter((Object)hubDomainName, (String)"hubDomainName");
        Intrinsics.checkNotNullParameter((Object)hubPrimaryDomainName, (String)"hubPrimaryDomainName");
        this.primaryDomainName = primaryDomainName;
        this.fallbackDomainName = fallbackDomainName;
        this.domainManageStatus = domainManageStatus;
        this.domainSetUpOption = domainSetUpOption;
        this.cloudfrontDomainManageStatus = cloudfrontDomainManageStatus;
        this.hubDomainName = hubDomainName;
        this.hubPrimaryDomainName = hubPrimaryDomainName;
        this.isNeedsOBDomainBootstrap = isNeedsOBDomainBootstrap;
        this.emOBCreated = emOBCreated;
        this.is1PCDNDomainNeeded = is1PCDNDomainNeeded;
    }

    public /* synthetic */ DomainConfig(String string, String string2, String string3, String string4, String string5, String string6, String string7, boolean bl, boolean bl2, boolean bl3, int n, DefaultConstructorMarker defaultConstructorMarker) {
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
            string4 = "EMPTY";
        }
        if ((n & 0x10) != 0) {
            string5 = "DOMAIN_NOT_SELECTED";
        }
        if ((n & 0x20) != 0) {
            string6 = "";
        }
        if ((n & 0x40) != 0) {
            string7 = "";
        }
        if ((n & 0x80) != 0) {
            bl = false;
        }
        if ((n & 0x100) != 0) {
            bl2 = false;
        }
        if ((n & 0x200) != 0) {
            bl3 = false;
        }
        this(string, string2, string3, string4, string5, string6, string7, bl, bl2, bl3);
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
    public final String getDomainSetUpOption() {
        return this.domainSetUpOption;
    }

    @NotNull
    public final String getCloudfrontDomainManageStatus() {
        return this.cloudfrontDomainManageStatus;
    }

    @NotNull
    public final String getHubDomainName() {
        return this.hubDomainName;
    }

    @NotNull
    public final String getHubPrimaryDomainName() {
        return this.hubPrimaryDomainName;
    }

    public final boolean isNeedsOBDomainBootstrap() {
        return this.isNeedsOBDomainBootstrap;
    }

    public final boolean getEmOBCreated() {
        return this.emOBCreated;
    }

    public final boolean is1PCDNDomainNeeded() {
        return this.is1PCDNDomainNeeded;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "DOMAIN_CONFIG";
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
        return this.domainSetUpOption;
    }

    @NotNull
    public final String component5() {
        return this.cloudfrontDomainManageStatus;
    }

    @NotNull
    public final String component6() {
        return this.hubDomainName;
    }

    @NotNull
    public final String component7() {
        return this.hubPrimaryDomainName;
    }

    public final boolean component8() {
        return this.isNeedsOBDomainBootstrap;
    }

    public final boolean component9() {
        return this.emOBCreated;
    }

    public final boolean component10() {
        return this.is1PCDNDomainNeeded;
    }

    @NotNull
    public final DomainConfig copy(@JsonProperty(value="PRIMARY_DOMAIN_NAME") @NotNull String primaryDomainName, @JsonProperty(value="FALLBACK_DOMAIN_NAME") @NotNull String fallbackDomainName, @NotNull String domainManageStatus, @NotNull String domainSetUpOption, @NotNull String cloudfrontDomainManageStatus, @JsonProperty(value="HUB_DOMAIN_NAME") @NotNull String hubDomainName, @JsonProperty(value="HUB_PRIMARY_DOMAIN_NAME") @NotNull String hubPrimaryDomainName, @JsonProperty(value="IS_NEEDS_OB_DOMAIN_BOOTSTRAP") boolean isNeedsOBDomainBootstrap, @JsonProperty(value="EM_OB_CREATED") boolean emOBCreated, @JsonProperty(value="IS_1P_CDN_DOMAIN_NEEDED") boolean is1PCDNDomainNeeded) {
        Intrinsics.checkNotNullParameter((Object)primaryDomainName, (String)"primaryDomainName");
        Intrinsics.checkNotNullParameter((Object)fallbackDomainName, (String)"fallbackDomainName");
        Intrinsics.checkNotNullParameter((Object)domainManageStatus, (String)"domainManageStatus");
        Intrinsics.checkNotNullParameter((Object)domainSetUpOption, (String)"domainSetUpOption");
        Intrinsics.checkNotNullParameter((Object)cloudfrontDomainManageStatus, (String)"cloudfrontDomainManageStatus");
        Intrinsics.checkNotNullParameter((Object)hubDomainName, (String)"hubDomainName");
        Intrinsics.checkNotNullParameter((Object)hubPrimaryDomainName, (String)"hubPrimaryDomainName");
        return new DomainConfig(primaryDomainName, fallbackDomainName, domainManageStatus, domainSetUpOption, cloudfrontDomainManageStatus, hubDomainName, hubPrimaryDomainName, isNeedsOBDomainBootstrap, emOBCreated, is1PCDNDomainNeeded);
    }

    public static /* synthetic */ DomainConfig copy$default(DomainConfig domainConfig, String string, String string2, String string3, String string4, String string5, String string6, String string7, boolean bl, boolean bl2, boolean bl3, int n, Object object) {
        if ((n & 1) != 0) {
            string = domainConfig.primaryDomainName;
        }
        if ((n & 2) != 0) {
            string2 = domainConfig.fallbackDomainName;
        }
        if ((n & 4) != 0) {
            string3 = domainConfig.domainManageStatus;
        }
        if ((n & 8) != 0) {
            string4 = domainConfig.domainSetUpOption;
        }
        if ((n & 0x10) != 0) {
            string5 = domainConfig.cloudfrontDomainManageStatus;
        }
        if ((n & 0x20) != 0) {
            string6 = domainConfig.hubDomainName;
        }
        if ((n & 0x40) != 0) {
            string7 = domainConfig.hubPrimaryDomainName;
        }
        if ((n & 0x80) != 0) {
            bl = domainConfig.isNeedsOBDomainBootstrap;
        }
        if ((n & 0x100) != 0) {
            bl2 = domainConfig.emOBCreated;
        }
        if ((n & 0x200) != 0) {
            bl3 = domainConfig.is1PCDNDomainNeeded;
        }
        return domainConfig.copy(string, string2, string3, string4, string5, string6, string7, bl, bl2, bl3);
    }

    @NotNull
    public String toString() {
        return "DomainConfig(primaryDomainName=" + this.primaryDomainName + ", fallbackDomainName=" + this.fallbackDomainName + ", domainManageStatus=" + this.domainManageStatus + ", domainSetUpOption=" + this.domainSetUpOption + ", cloudfrontDomainManageStatus=" + this.cloudfrontDomainManageStatus + ", hubDomainName=" + this.hubDomainName + ", hubPrimaryDomainName=" + this.hubPrimaryDomainName + ", isNeedsOBDomainBootstrap=" + this.isNeedsOBDomainBootstrap + ", emOBCreated=" + this.emOBCreated + ", is1PCDNDomainNeeded=" + this.is1PCDNDomainNeeded + ")";
    }

    public int hashCode() {
        int result = this.primaryDomainName.hashCode();
        result = result * 31 + this.fallbackDomainName.hashCode();
        result = result * 31 + this.domainManageStatus.hashCode();
        result = result * 31 + this.domainSetUpOption.hashCode();
        result = result * 31 + this.cloudfrontDomainManageStatus.hashCode();
        result = result * 31 + this.hubDomainName.hashCode();
        result = result * 31 + this.hubPrimaryDomainName.hashCode();
        result = result * 31 + Boolean.hashCode(this.isNeedsOBDomainBootstrap);
        result = result * 31 + Boolean.hashCode(this.emOBCreated);
        result = result * 31 + Boolean.hashCode(this.is1PCDNDomainNeeded);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DomainConfig)) {
            return false;
        }
        DomainConfig domainConfig = (DomainConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.primaryDomainName, (Object)domainConfig.primaryDomainName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.fallbackDomainName, (Object)domainConfig.fallbackDomainName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.domainManageStatus, (Object)domainConfig.domainManageStatus)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.domainSetUpOption, (Object)domainConfig.domainSetUpOption)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cloudfrontDomainManageStatus, (Object)domainConfig.cloudfrontDomainManageStatus)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.hubDomainName, (Object)domainConfig.hubDomainName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.hubPrimaryDomainName, (Object)domainConfig.hubPrimaryDomainName)) {
            return false;
        }
        if (this.isNeedsOBDomainBootstrap != domainConfig.isNeedsOBDomainBootstrap) {
            return false;
        }
        if (this.emOBCreated != domainConfig.emOBCreated) {
            return false;
        }
        return this.is1PCDNDomainNeeded == domainConfig.is1PCDNDomainNeeded;
    }

    public DomainConfig() {
        this(null, null, null, null, null, null, null, false, false, false, 1023, null);
    }
}

