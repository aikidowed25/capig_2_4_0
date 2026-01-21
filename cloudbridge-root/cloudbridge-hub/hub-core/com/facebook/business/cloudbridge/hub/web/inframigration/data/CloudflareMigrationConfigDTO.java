/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.data;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/CloudflareMigrationConfigDTO;", "", "token", "", "zoneId", "isSetupComplete", "", "domain", "hubDomain", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getDomain", "()Ljava/lang/String;", "getHubDomain", "()Z", "getToken", "getZoneId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudflareMigrationConfigDTO {
    @NotNull
    private final String token;
    @NotNull
    private final String zoneId;
    private final boolean isSetupComplete;
    @NotNull
    private final String domain;
    @NotNull
    private final String hubDomain;

    public CloudflareMigrationConfigDTO(@JsonProperty(value="token") @NotNull String token, @JsonProperty(value="zoneId") @NotNull String zoneId, @JsonProperty(value="isSetupComplete") boolean isSetupComplete, @JsonProperty(value="domain") @NotNull String domain, @JsonProperty(value="hubDomain") @NotNull String hubDomain) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)zoneId, (String)"zoneId");
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        Intrinsics.checkNotNullParameter((Object)hubDomain, (String)"hubDomain");
        this.token = token;
        this.zoneId = zoneId;
        this.isSetupComplete = isSetupComplete;
        this.domain = domain;
        this.hubDomain = hubDomain;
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

    @NotNull
    public final String getDomain() {
        return this.domain;
    }

    @NotNull
    public final String getHubDomain() {
        return this.hubDomain;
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

    @NotNull
    public final String component4() {
        return this.domain;
    }

    @NotNull
    public final String component5() {
        return this.hubDomain;
    }

    @NotNull
    public final CloudflareMigrationConfigDTO copy(@JsonProperty(value="token") @NotNull String token, @JsonProperty(value="zoneId") @NotNull String zoneId, @JsonProperty(value="isSetupComplete") boolean isSetupComplete, @JsonProperty(value="domain") @NotNull String domain, @JsonProperty(value="hubDomain") @NotNull String hubDomain) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)zoneId, (String)"zoneId");
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        Intrinsics.checkNotNullParameter((Object)hubDomain, (String)"hubDomain");
        return new CloudflareMigrationConfigDTO(token, zoneId, isSetupComplete, domain, hubDomain);
    }

    public static /* synthetic */ CloudflareMigrationConfigDTO copy$default(CloudflareMigrationConfigDTO cloudflareMigrationConfigDTO, String string, String string2, boolean bl, String string3, String string4, int n, Object object) {
        if ((n & 1) != 0) {
            string = cloudflareMigrationConfigDTO.token;
        }
        if ((n & 2) != 0) {
            string2 = cloudflareMigrationConfigDTO.zoneId;
        }
        if ((n & 4) != 0) {
            bl = cloudflareMigrationConfigDTO.isSetupComplete;
        }
        if ((n & 8) != 0) {
            string3 = cloudflareMigrationConfigDTO.domain;
        }
        if ((n & 0x10) != 0) {
            string4 = cloudflareMigrationConfigDTO.hubDomain;
        }
        return cloudflareMigrationConfigDTO.copy(string, string2, bl, string3, string4);
    }

    @NotNull
    public String toString() {
        return "CloudflareMigrationConfigDTO(token=" + this.token + ", zoneId=" + this.zoneId + ", isSetupComplete=" + this.isSetupComplete + ", domain=" + this.domain + ", hubDomain=" + this.hubDomain + ")";
    }

    public int hashCode() {
        int result2 = this.token.hashCode();
        result2 = result2 * 31 + this.zoneId.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.isSetupComplete);
        result2 = result2 * 31 + this.domain.hashCode();
        result2 = result2 * 31 + this.hubDomain.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudflareMigrationConfigDTO)) {
            return false;
        }
        CloudflareMigrationConfigDTO cloudflareMigrationConfigDTO = (CloudflareMigrationConfigDTO)other;
        if (!Intrinsics.areEqual((Object)this.token, (Object)cloudflareMigrationConfigDTO.token)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.zoneId, (Object)cloudflareMigrationConfigDTO.zoneId)) {
            return false;
        }
        if (this.isSetupComplete != cloudflareMigrationConfigDTO.isSetupComplete) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.domain, (Object)cloudflareMigrationConfigDTO.domain)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.hubDomain, (Object)cloudflareMigrationConfigDTO.hubDomain);
    }
}

