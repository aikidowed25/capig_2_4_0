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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0003\u0012\b\b\u0003\u0010\t\u001a\u00020\u0003\u0012\b\b\u0003\u0010\n\u001a\u00020\u0006\u0012\b\b\u0003\u0010\u000b\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0006H\u00c6\u0003JY\u0010\u001d\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\b\u001a\u00020\u00032\b\b\u0003\u0010\t\u001a\u00020\u00032\b\b\u0003\u0010\n\u001a\u00020\u00062\b\b\u0003\u0010\u000b\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u001e\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u00d6\u0003J\b\u0010!\u001a\u00020\u0003H\u0017J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\t\u0010$\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e\u00a8\u0006%"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CloudflareConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "token", "", "zoneId", "isSetupComplete", "", "statusChangedToIncomplete", "domain", "hubDomain", "fallbackDomainCreationFailed", "isMigrated", "(Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;ZZ)V", "getDomain", "()Ljava/lang/String;", "getFallbackDomainCreationFailed", "()Z", "getHubDomain", "getStatusChangedToIncomplete", "getToken", "getZoneId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.domain-config.jar-java17"})
public final class CloudflareConfig
extends ConfigObject {
    @NotNull
    private final String token;
    @NotNull
    private final String zoneId;
    private final boolean isSetupComplete;
    private final boolean statusChangedToIncomplete;
    @NotNull
    private final String domain;
    @NotNull
    private final String hubDomain;
    private final boolean fallbackDomainCreationFailed;
    private final boolean isMigrated;

    public CloudflareConfig(@JsonProperty(value="TOKEN") @NotNull String token, @JsonProperty(value="ZONE_ID") @NotNull String zoneId, @JsonProperty(value="IS_SETUP_COMPLETE") boolean isSetupComplete, @JsonProperty(value="STATUS_CHANGED_TO_INCOMPLETE") boolean statusChangedToIncomplete, @JsonProperty(value="DOMAIN") @NotNull String domain, @JsonProperty(value="HUB_DOMAIN") @NotNull String hubDomain, @JsonProperty(value="FALLBACK_DOMAIN_CREATION_FAILED") boolean fallbackDomainCreationFailed, @JsonProperty(value="IS_MIGRATED") boolean isMigrated) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)zoneId, (String)"zoneId");
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        Intrinsics.checkNotNullParameter((Object)hubDomain, (String)"hubDomain");
        this.token = token;
        this.zoneId = zoneId;
        this.isSetupComplete = isSetupComplete;
        this.statusChangedToIncomplete = statusChangedToIncomplete;
        this.domain = domain;
        this.hubDomain = hubDomain;
        this.fallbackDomainCreationFailed = fallbackDomainCreationFailed;
        this.isMigrated = isMigrated;
    }

    public /* synthetic */ CloudflareConfig(String string, String string2, boolean bl, boolean bl2, String string3, String string4, boolean bl3, boolean bl4, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = "";
        }
        if ((n & 4) != 0) {
            bl = false;
        }
        if ((n & 8) != 0) {
            bl2 = false;
        }
        if ((n & 0x10) != 0) {
            string3 = "";
        }
        if ((n & 0x20) != 0) {
            string4 = "";
        }
        if ((n & 0x40) != 0) {
            bl3 = false;
        }
        if ((n & 0x80) != 0) {
            bl4 = false;
        }
        this(string, string2, bl, bl2, string3, string4, bl3, bl4);
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final String getZoneId() {
        return this.zoneId;
    }

    public final boolean isSetupComplete() {
        return this.isSetupComplete;
    }

    public final boolean getStatusChangedToIncomplete() {
        return this.statusChangedToIncomplete;
    }

    @NotNull
    public final String getDomain() {
        return this.domain;
    }

    @NotNull
    public final String getHubDomain() {
        return this.hubDomain;
    }

    public final boolean getFallbackDomainCreationFailed() {
        return this.fallbackDomainCreationFailed;
    }

    public final boolean isMigrated() {
        return this.isMigrated;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "CLOUDFLARE_DOMAIN_CONFIG";
    }

    @NotNull
    public final String component1() {
        return this.token;
    }

    @NotNull
    public final String component2() {
        return this.zoneId;
    }

    public final boolean component3() {
        return this.isSetupComplete;
    }

    public final boolean component4() {
        return this.statusChangedToIncomplete;
    }

    @NotNull
    public final String component5() {
        return this.domain;
    }

    @NotNull
    public final String component6() {
        return this.hubDomain;
    }

    public final boolean component7() {
        return this.fallbackDomainCreationFailed;
    }

    public final boolean component8() {
        return this.isMigrated;
    }

    @NotNull
    public final CloudflareConfig copy(@JsonProperty(value="TOKEN") @NotNull String token, @JsonProperty(value="ZONE_ID") @NotNull String zoneId, @JsonProperty(value="IS_SETUP_COMPLETE") boolean isSetupComplete, @JsonProperty(value="STATUS_CHANGED_TO_INCOMPLETE") boolean statusChangedToIncomplete, @JsonProperty(value="DOMAIN") @NotNull String domain, @JsonProperty(value="HUB_DOMAIN") @NotNull String hubDomain, @JsonProperty(value="FALLBACK_DOMAIN_CREATION_FAILED") boolean fallbackDomainCreationFailed, @JsonProperty(value="IS_MIGRATED") boolean isMigrated) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)zoneId, (String)"zoneId");
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        Intrinsics.checkNotNullParameter((Object)hubDomain, (String)"hubDomain");
        return new CloudflareConfig(token, zoneId, isSetupComplete, statusChangedToIncomplete, domain, hubDomain, fallbackDomainCreationFailed, isMigrated);
    }

    public static /* synthetic */ CloudflareConfig copy$default(CloudflareConfig cloudflareConfig, String string, String string2, boolean bl, boolean bl2, String string3, String string4, boolean bl3, boolean bl4, int n, Object object) {
        if ((n & 1) != 0) {
            string = cloudflareConfig.token;
        }
        if ((n & 2) != 0) {
            string2 = cloudflareConfig.zoneId;
        }
        if ((n & 4) != 0) {
            bl = cloudflareConfig.isSetupComplete;
        }
        if ((n & 8) != 0) {
            bl2 = cloudflareConfig.statusChangedToIncomplete;
        }
        if ((n & 0x10) != 0) {
            string3 = cloudflareConfig.domain;
        }
        if ((n & 0x20) != 0) {
            string4 = cloudflareConfig.hubDomain;
        }
        if ((n & 0x40) != 0) {
            bl3 = cloudflareConfig.fallbackDomainCreationFailed;
        }
        if ((n & 0x80) != 0) {
            bl4 = cloudflareConfig.isMigrated;
        }
        return cloudflareConfig.copy(string, string2, bl, bl2, string3, string4, bl3, bl4);
    }

    @NotNull
    public String toString() {
        return "CloudflareConfig(token=" + this.token + ", zoneId=" + this.zoneId + ", isSetupComplete=" + this.isSetupComplete + ", statusChangedToIncomplete=" + this.statusChangedToIncomplete + ", domain=" + this.domain + ", hubDomain=" + this.hubDomain + ", fallbackDomainCreationFailed=" + this.fallbackDomainCreationFailed + ", isMigrated=" + this.isMigrated + ")";
    }

    public int hashCode() {
        int result = this.token.hashCode();
        result = result * 31 + this.zoneId.hashCode();
        result = result * 31 + Boolean.hashCode(this.isSetupComplete);
        result = result * 31 + Boolean.hashCode(this.statusChangedToIncomplete);
        result = result * 31 + this.domain.hashCode();
        result = result * 31 + this.hubDomain.hashCode();
        result = result * 31 + Boolean.hashCode(this.fallbackDomainCreationFailed);
        result = result * 31 + Boolean.hashCode(this.isMigrated);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudflareConfig)) {
            return false;
        }
        CloudflareConfig cloudflareConfig = (CloudflareConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.token, (Object)cloudflareConfig.token)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.zoneId, (Object)cloudflareConfig.zoneId)) {
            return false;
        }
        if (this.isSetupComplete != cloudflareConfig.isSetupComplete) {
            return false;
        }
        if (this.statusChangedToIncomplete != cloudflareConfig.statusChangedToIncomplete) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.domain, (Object)cloudflareConfig.domain)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.hubDomain, (Object)cloudflareConfig.hubDomain)) {
            return false;
        }
        if (this.fallbackDomainCreationFailed != cloudflareConfig.fallbackDomainCreationFailed) {
            return false;
        }
        return this.isMigrated == cloudflareConfig.isMigrated;
    }

    public CloudflareConfig() {
        this(null, null, false, false, null, null, false, false, 255, null);
    }
}

