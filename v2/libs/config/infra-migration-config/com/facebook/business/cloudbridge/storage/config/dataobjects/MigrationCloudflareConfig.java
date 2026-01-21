/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B1\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J5\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MigrationCloudflareConfig;", "", "token", "", "zoneId", "isSetupComplete", "", "domain", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getDomain", "()Ljava/lang/String;", "()Z", "getToken", "getZoneId", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class MigrationCloudflareConfig {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @Nullable
    private final String token;
    @Nullable
    private final String zoneId;
    private final boolean isSetupComplete;
    @NotNull
    private final String domain;

    public MigrationCloudflareConfig(@JsonProperty(value="TOKEN") @Nullable String token, @JsonProperty(value="ZONE_ID") @Nullable String zoneId, @JsonProperty(value="IS_SETUP_COMPLETE") boolean isSetupComplete, @JsonProperty(value="DOMAIN") @NotNull String domain) {
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        this.token = token;
        this.zoneId = zoneId;
        this.isSetupComplete = isSetupComplete;
        this.domain = domain;
    }

    public /* synthetic */ MigrationCloudflareConfig(String string, String string2, boolean bl, String string3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            bl = false;
        }
        if ((n & 8) != 0) {
            string3 = "";
        }
        this(string, string2, bl, string3);
    }

    @Nullable
    public final String getToken() {
        return this.token;
    }

    @Nullable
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

    @Nullable
    public final String component1() {
        return this.token;
    }

    @Nullable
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
    public final MigrationCloudflareConfig copy(@JsonProperty(value="TOKEN") @Nullable String token, @JsonProperty(value="ZONE_ID") @Nullable String zoneId, @JsonProperty(value="IS_SETUP_COMPLETE") boolean isSetupComplete, @JsonProperty(value="DOMAIN") @NotNull String domain) {
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        return new MigrationCloudflareConfig(token, zoneId, isSetupComplete, domain);
    }

    public static /* synthetic */ MigrationCloudflareConfig copy$default(MigrationCloudflareConfig migrationCloudflareConfig, String string, String string2, boolean bl, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = migrationCloudflareConfig.token;
        }
        if ((n & 2) != 0) {
            string2 = migrationCloudflareConfig.zoneId;
        }
        if ((n & 4) != 0) {
            bl = migrationCloudflareConfig.isSetupComplete;
        }
        if ((n & 8) != 0) {
            string3 = migrationCloudflareConfig.domain;
        }
        return migrationCloudflareConfig.copy(string, string2, bl, string3);
    }

    @NotNull
    public String toString() {
        return "MigrationCloudflareConfig(token=" + this.token + ", zoneId=" + this.zoneId + ", isSetupComplete=" + this.isSetupComplete + ", domain=" + this.domain + ")";
    }

    public int hashCode() {
        int result = this.token == null ? 0 : this.token.hashCode();
        result = result * 31 + (this.zoneId == null ? 0 : this.zoneId.hashCode());
        result = result * 31 + Boolean.hashCode(this.isSetupComplete);
        result = result * 31 + this.domain.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MigrationCloudflareConfig)) {
            return false;
        }
        MigrationCloudflareConfig migrationCloudflareConfig = (MigrationCloudflareConfig)other;
        if (!Intrinsics.areEqual((Object)this.token, (Object)migrationCloudflareConfig.token)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.zoneId, (Object)migrationCloudflareConfig.zoneId)) {
            return false;
        }
        if (this.isSetupComplete != migrationCloudflareConfig.isSetupComplete) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.domain, (Object)migrationCloudflareConfig.domain);
    }

    public MigrationCloudflareConfig() {
        this(null, null, false, null, 15, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MigrationCloudflareConfig$Companion;", "", "()V", "from", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MigrationCloudflareConfig;", "cloudflareConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CloudflareConfig;", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final MigrationCloudflareConfig from(@Nullable CloudflareConfig cloudflareConfig) {
            if (cloudflareConfig == null) {
                return null;
            }
            return new MigrationCloudflareConfig(cloudflareConfig.getToken(), cloudflareConfig.getZoneId(), cloudflareConfig.isSetupComplete(), cloudflareConfig.getDomain());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

