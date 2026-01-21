/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.account;

import com.facebook.business.cloudbridge.hub.graphql.data.account.SMTPStatusDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TwoFactorAuthenticationDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.UserDTO;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\bH\u00c6\u0003J\t\u0010$\u001a\u00020\nH\u00c6\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0012J\u0010\u0010&\u001a\u0004\u0018\u00010\fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0012J\t\u0010'\u001a\u00020\u000fH\u00c6\u0003Jd\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u00c6\u0001\u00a2\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010,\u001a\u00020-H\u00d6\u0001J\t\u0010.\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u001d\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f\u00a8\u0006/"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/CurrentUserDTO;", "", "id", "", "user", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserDTO;", "defaultTenantId", "smtpEnabled", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/SMTPStatusDTO;", "twoFactorAuthenticationConfiguration", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TwoFactorAuthenticationDTO;", "twoFactorAuthenticationEnabled", "", "backupEnabled", "clusterType", "Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserDTO;Ljava/lang/String;Lcom/facebook/business/cloudbridge/hub/graphql/data/account/SMTPStatusDTO;Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TwoFactorAuthenticationDTO;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/facebook/business/cloudbridge/infra/core/ClusterType;)V", "getBackupEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getClusterType", "()Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "getDefaultTenantId", "()Ljava/lang/String;", "getId", "getSmtpEnabled", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/account/SMTPStatusDTO;", "getTwoFactorAuthenticationConfiguration", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TwoFactorAuthenticationDTO;", "getTwoFactorAuthenticationEnabled", "getUser", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserDTO;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserDTO;Ljava/lang/String;Lcom/facebook/business/cloudbridge/hub/graphql/data/account/SMTPStatusDTO;Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TwoFactorAuthenticationDTO;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/facebook/business/cloudbridge/infra/core/ClusterType;)Lcom/facebook/business/cloudbridge/hub/graphql/data/account/CurrentUserDTO;", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CurrentUserDTO {
    @NotNull
    private final String id;
    @NotNull
    private final UserDTO user;
    @Nullable
    private final String defaultTenantId;
    @NotNull
    private final SMTPStatusDTO smtpEnabled;
    @NotNull
    private final TwoFactorAuthenticationDTO twoFactorAuthenticationConfiguration;
    @Nullable
    private final Boolean twoFactorAuthenticationEnabled;
    @Nullable
    private final Boolean backupEnabled;
    @NotNull
    private final ClusterType clusterType;

    public CurrentUserDTO(@NotNull String id, @NotNull UserDTO user, @Nullable String defaultTenantId, @NotNull SMTPStatusDTO smtpEnabled, @NotNull TwoFactorAuthenticationDTO twoFactorAuthenticationConfiguration, @Nullable Boolean twoFactorAuthenticationEnabled, @Nullable Boolean backupEnabled, @NotNull ClusterType clusterType) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        Intrinsics.checkNotNullParameter((Object)smtpEnabled, (String)"smtpEnabled");
        Intrinsics.checkNotNullParameter((Object)twoFactorAuthenticationConfiguration, (String)"twoFactorAuthenticationConfiguration");
        Intrinsics.checkNotNullParameter((Object)clusterType, (String)"clusterType");
        this.id = id;
        this.user = user;
        this.defaultTenantId = defaultTenantId;
        this.smtpEnabled = smtpEnabled;
        this.twoFactorAuthenticationConfiguration = twoFactorAuthenticationConfiguration;
        this.twoFactorAuthenticationEnabled = twoFactorAuthenticationEnabled;
        this.backupEnabled = backupEnabled;
        this.clusterType = clusterType;
    }

    public /* synthetic */ CurrentUserDTO(String string, UserDTO userDTO, String string2, SMTPStatusDTO sMTPStatusDTO, TwoFactorAuthenticationDTO twoFactorAuthenticationDTO, Boolean bl, Boolean bl2, ClusterType clusterType, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "currentUserID";
        }
        this(string, userDTO, string2, sMTPStatusDTO, twoFactorAuthenticationDTO, bl, bl2, clusterType);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final UserDTO getUser() {
        return this.user;
    }

    @Nullable
    public final String getDefaultTenantId() {
        return this.defaultTenantId;
    }

    @NotNull
    public final SMTPStatusDTO getSmtpEnabled() {
        return this.smtpEnabled;
    }

    @NotNull
    public final TwoFactorAuthenticationDTO getTwoFactorAuthenticationConfiguration() {
        return this.twoFactorAuthenticationConfiguration;
    }

    @Nullable
    public final Boolean getTwoFactorAuthenticationEnabled() {
        return this.twoFactorAuthenticationEnabled;
    }

    @Nullable
    public final Boolean getBackupEnabled() {
        return this.backupEnabled;
    }

    @NotNull
    public final ClusterType getClusterType() {
        return this.clusterType;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final UserDTO component2() {
        return this.user;
    }

    @Nullable
    public final String component3() {
        return this.defaultTenantId;
    }

    @NotNull
    public final SMTPStatusDTO component4() {
        return this.smtpEnabled;
    }

    @NotNull
    public final TwoFactorAuthenticationDTO component5() {
        return this.twoFactorAuthenticationConfiguration;
    }

    @Nullable
    public final Boolean component6() {
        return this.twoFactorAuthenticationEnabled;
    }

    @Nullable
    public final Boolean component7() {
        return this.backupEnabled;
    }

    @NotNull
    public final ClusterType component8() {
        return this.clusterType;
    }

    @NotNull
    public final CurrentUserDTO copy(@NotNull String id, @NotNull UserDTO user, @Nullable String defaultTenantId, @NotNull SMTPStatusDTO smtpEnabled, @NotNull TwoFactorAuthenticationDTO twoFactorAuthenticationConfiguration, @Nullable Boolean twoFactorAuthenticationEnabled, @Nullable Boolean backupEnabled, @NotNull ClusterType clusterType) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)user, (String)"user");
        Intrinsics.checkNotNullParameter((Object)smtpEnabled, (String)"smtpEnabled");
        Intrinsics.checkNotNullParameter((Object)twoFactorAuthenticationConfiguration, (String)"twoFactorAuthenticationConfiguration");
        Intrinsics.checkNotNullParameter((Object)clusterType, (String)"clusterType");
        return new CurrentUserDTO(id, user, defaultTenantId, smtpEnabled, twoFactorAuthenticationConfiguration, twoFactorAuthenticationEnabled, backupEnabled, clusterType);
    }

    public static /* synthetic */ CurrentUserDTO copy$default(CurrentUserDTO currentUserDTO, String string, UserDTO userDTO, String string2, SMTPStatusDTO sMTPStatusDTO, TwoFactorAuthenticationDTO twoFactorAuthenticationDTO, Boolean bl, Boolean bl2, ClusterType clusterType, int n, Object object) {
        if ((n & 1) != 0) {
            string = currentUserDTO.id;
        }
        if ((n & 2) != 0) {
            userDTO = currentUserDTO.user;
        }
        if ((n & 4) != 0) {
            string2 = currentUserDTO.defaultTenantId;
        }
        if ((n & 8) != 0) {
            sMTPStatusDTO = currentUserDTO.smtpEnabled;
        }
        if ((n & 0x10) != 0) {
            twoFactorAuthenticationDTO = currentUserDTO.twoFactorAuthenticationConfiguration;
        }
        if ((n & 0x20) != 0) {
            bl = currentUserDTO.twoFactorAuthenticationEnabled;
        }
        if ((n & 0x40) != 0) {
            bl2 = currentUserDTO.backupEnabled;
        }
        if ((n & 0x80) != 0) {
            clusterType = currentUserDTO.clusterType;
        }
        return currentUserDTO.copy(string, userDTO, string2, sMTPStatusDTO, twoFactorAuthenticationDTO, bl, bl2, clusterType);
    }

    @NotNull
    public String toString() {
        return "CurrentUserDTO(id=" + this.id + ", user=" + this.user + ", defaultTenantId=" + this.defaultTenantId + ", smtpEnabled=" + this.smtpEnabled + ", twoFactorAuthenticationConfiguration=" + this.twoFactorAuthenticationConfiguration + ", twoFactorAuthenticationEnabled=" + this.twoFactorAuthenticationEnabled + ", backupEnabled=" + this.backupEnabled + ", clusterType=" + this.clusterType + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + this.user.hashCode();
        result2 = result2 * 31 + (this.defaultTenantId == null ? 0 : this.defaultTenantId.hashCode());
        result2 = result2 * 31 + this.smtpEnabled.hashCode();
        result2 = result2 * 31 + this.twoFactorAuthenticationConfiguration.hashCode();
        result2 = result2 * 31 + (this.twoFactorAuthenticationEnabled == null ? 0 : ((Object)this.twoFactorAuthenticationEnabled).hashCode());
        result2 = result2 * 31 + (this.backupEnabled == null ? 0 : ((Object)this.backupEnabled).hashCode());
        result2 = result2 * 31 + this.clusterType.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CurrentUserDTO)) {
            return false;
        }
        CurrentUserDTO currentUserDTO = (CurrentUserDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)currentUserDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.user, (Object)currentUserDTO.user)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.defaultTenantId, (Object)currentUserDTO.defaultTenantId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.smtpEnabled, (Object)currentUserDTO.smtpEnabled)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.twoFactorAuthenticationConfiguration, (Object)currentUserDTO.twoFactorAuthenticationConfiguration)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.twoFactorAuthenticationEnabled, (Object)currentUserDTO.twoFactorAuthenticationEnabled)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.backupEnabled, (Object)currentUserDTO.backupEnabled)) {
            return false;
        }
        return this.clusterType == currentUserDTO.clusterType;
    }
}

