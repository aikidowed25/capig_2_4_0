/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.account;

import com.facebook.business.cloudbridge.hub.graphql.data.account.PartnerSMTPDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.PartnerUsageDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.RoleDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.SMTPStatusDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.SignalsGatewayPluginDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TwoFactorAuthenticationDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.UserDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u00d9\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\f\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0007\u0012\b\b\u0002\u0010\u001c\u001a\u00020\f\u0012\b\b\u0002\u0010\u001d\u001a\u00020\f\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u001fJ\t\u00109\u001a\u00020\u0003H\u00c6\u0003J\t\u0010:\u001a\u00020\u0012H\u00c6\u0003J\t\u0010;\u001a\u00020\u0014H\u00c6\u0003J\t\u0010<\u001a\u00020\u0016H\u00c6\u0003J\t\u0010=\u001a\u00020\fH\u00c6\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010?\u001a\u00020\fH\u00c6\u0003J\u000f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0007H\u00c6\u0003J\t\u0010A\u001a\u00020\fH\u00c6\u0003J\t\u0010B\u001a\u00020\fH\u00c6\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010D\u001a\u00020\u0003H\u00c6\u0003J\t\u0010E\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u00c6\u0003J\t\u0010H\u001a\u00020\fH\u00c6\u0003J\t\u0010I\u001a\u00020\fH\u00c6\u0003J\t\u0010J\u001a\u00020\fH\u00c6\u0003J\t\u0010K\u001a\u00020\u0010H\u00c6\u0003J\u00dd\u0001\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0019\u001a\u00020\f2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00072\b\b\u0002\u0010\u001c\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010M\u001a\u00020\f2\b\u0010N\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010O\u001a\u00020PH\u00d6\u0001J\t\u0010Q\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0017\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000e\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\r\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010#R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0011\u0010\u001d\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010#R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010(R\u0011\u0010\u001c\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010#R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010(R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010(R\u0011\u0010\u0015\u001a\u00020\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010!R\u0011\u0010\u0019\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010#R\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0013\u001a\u00020\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010!\u00a8\u0006R"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/account/PartnerDTO;", "", "id", "", "name", "displayName", "users", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/UserDTO;", "availableRoles", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/RoleDTO;", "canEditTenantListInUI", "", "canEditPartnerUsersInUI", "canEditPartnerSettingsInUI", "smtpConfiguration", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/PartnerSMTPDTO;", "twoFactorAuthenticationConfiguration", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TwoFactorAuthenticationDTO;", "smtpEnabled", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/SMTPStatusDTO;", "partnerUsage", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/PartnerUsageDTO;", "backupEnabled", "clusterType", "signalsGatewayTermsAccepted", "signalsGatewayPlugins", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/SignalsGatewayPluginDTO;", "isAdminPartner", "hasInstanceOnboardedBefore", "metaBusinessId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZZLcom/facebook/business/cloudbridge/hub/graphql/data/account/PartnerSMTPDTO;Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TwoFactorAuthenticationDTO;Lcom/facebook/business/cloudbridge/hub/graphql/data/account/SMTPStatusDTO;Lcom/facebook/business/cloudbridge/hub/graphql/data/account/PartnerUsageDTO;ZLjava/lang/String;ZLjava/util/List;ZZLjava/lang/String;)V", "getAvailableRoles", "()Ljava/util/List;", "getBackupEnabled", "()Z", "getCanEditPartnerSettingsInUI", "getCanEditPartnerUsersInUI", "getCanEditTenantListInUI", "getClusterType", "()Ljava/lang/String;", "getDisplayName", "getHasInstanceOnboardedBefore", "getId", "getMetaBusinessId", "getName", "getPartnerUsage", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/account/PartnerUsageDTO;", "getSignalsGatewayPlugins", "getSignalsGatewayTermsAccepted", "getSmtpConfiguration", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/account/PartnerSMTPDTO;", "getSmtpEnabled", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/account/SMTPStatusDTO;", "getTwoFactorAuthenticationConfiguration", "()Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TwoFactorAuthenticationDTO;", "getUsers", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class PartnerDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    @NotNull
    private final String displayName;
    @NotNull
    private final List<UserDTO> users;
    @NotNull
    private final List<RoleDTO> availableRoles;
    private final boolean canEditTenantListInUI;
    private final boolean canEditPartnerUsersInUI;
    private final boolean canEditPartnerSettingsInUI;
    @NotNull
    private final PartnerSMTPDTO smtpConfiguration;
    @NotNull
    private final TwoFactorAuthenticationDTO twoFactorAuthenticationConfiguration;
    @NotNull
    private final SMTPStatusDTO smtpEnabled;
    @NotNull
    private final PartnerUsageDTO partnerUsage;
    private final boolean backupEnabled;
    @Nullable
    private final String clusterType;
    private final boolean signalsGatewayTermsAccepted;
    @NotNull
    private final List<SignalsGatewayPluginDTO> signalsGatewayPlugins;
    private final boolean isAdminPartner;
    private final boolean hasInstanceOnboardedBefore;
    @Nullable
    private final String metaBusinessId;

    public PartnerDTO(@NotNull String id, @NotNull String name, @NotNull String displayName, @NotNull List<UserDTO> users, @NotNull List<RoleDTO> availableRoles, boolean canEditTenantListInUI, boolean canEditPartnerUsersInUI, boolean canEditPartnerSettingsInUI, @NotNull PartnerSMTPDTO smtpConfiguration, @NotNull TwoFactorAuthenticationDTO twoFactorAuthenticationConfiguration, @NotNull SMTPStatusDTO smtpEnabled, @NotNull PartnerUsageDTO partnerUsage, boolean backupEnabled, @Nullable String clusterType, boolean signalsGatewayTermsAccepted, @NotNull List<SignalsGatewayPluginDTO> signalsGatewayPlugins, boolean isAdminPartner, boolean hasInstanceOnboardedBefore, @Nullable String metaBusinessId) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)displayName, (String)"displayName");
        Intrinsics.checkNotNullParameter(users, (String)"users");
        Intrinsics.checkNotNullParameter(availableRoles, (String)"availableRoles");
        Intrinsics.checkNotNullParameter((Object)smtpConfiguration, (String)"smtpConfiguration");
        Intrinsics.checkNotNullParameter((Object)twoFactorAuthenticationConfiguration, (String)"twoFactorAuthenticationConfiguration");
        Intrinsics.checkNotNullParameter((Object)smtpEnabled, (String)"smtpEnabled");
        Intrinsics.checkNotNullParameter((Object)partnerUsage, (String)"partnerUsage");
        Intrinsics.checkNotNullParameter(signalsGatewayPlugins, (String)"signalsGatewayPlugins");
        this.id = id;
        this.name = name;
        this.displayName = displayName;
        this.users = users;
        this.availableRoles = availableRoles;
        this.canEditTenantListInUI = canEditTenantListInUI;
        this.canEditPartnerUsersInUI = canEditPartnerUsersInUI;
        this.canEditPartnerSettingsInUI = canEditPartnerSettingsInUI;
        this.smtpConfiguration = smtpConfiguration;
        this.twoFactorAuthenticationConfiguration = twoFactorAuthenticationConfiguration;
        this.smtpEnabled = smtpEnabled;
        this.partnerUsage = partnerUsage;
        this.backupEnabled = backupEnabled;
        this.clusterType = clusterType;
        this.signalsGatewayTermsAccepted = signalsGatewayTermsAccepted;
        this.signalsGatewayPlugins = signalsGatewayPlugins;
        this.isAdminPartner = isAdminPartner;
        this.hasInstanceOnboardedBefore = hasInstanceOnboardedBefore;
        this.metaBusinessId = metaBusinessId;
    }

    public /* synthetic */ PartnerDTO(String string, String string2, String string3, List list, List list2, boolean bl, boolean bl2, boolean bl3, PartnerSMTPDTO partnerSMTPDTO, TwoFactorAuthenticationDTO twoFactorAuthenticationDTO, SMTPStatusDTO sMTPStatusDTO, PartnerUsageDTO partnerUsageDTO, boolean bl4, String string4, boolean bl5, List list3, boolean bl6, boolean bl7, String string5, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = "";
        }
        if ((n & 4) != 0) {
            string3 = "";
        }
        if ((n & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 0x10) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        if ((n & 0x20) != 0) {
            bl = false;
        }
        if ((n & 0x40) != 0) {
            bl2 = false;
        }
        if ((n & 0x80) != 0) {
            bl3 = false;
        }
        if ((n & 0x100) != 0) {
            partnerSMTPDTO = new PartnerSMTPDTO("", null, null, null, null, false, false, false, null, null, new SMTPStatusDTO("", false), 1022, null);
        }
        if ((n & 0x200) != 0) {
            twoFactorAuthenticationDTO = new TwoFactorAuthenticationDTO("TwoFactorAuthenticationConfigurationID", false);
        }
        if ((n & 0x400) != 0) {
            sMTPStatusDTO = new SMTPStatusDTO("", false);
        }
        if ((n & 0x800) != 0) {
            partnerUsageDTO = new PartnerUsageDTO(null, 1, null);
        }
        if ((n & 0x1000) != 0) {
            bl4 = false;
        }
        if ((n & 0x2000) != 0) {
            string4 = null;
        }
        if ((n & 0x4000) != 0) {
            bl5 = false;
        }
        if ((n & 0x8000) != 0) {
            list3 = CollectionsKt.emptyList();
        }
        if ((n & 0x10000) != 0) {
            bl6 = false;
        }
        if ((n & 0x20000) != 0) {
            bl7 = false;
        }
        if ((n & 0x40000) != 0) {
            string5 = null;
        }
        this(string, string2, string3, list, list2, bl, bl2, bl3, partnerSMTPDTO, twoFactorAuthenticationDTO, sMTPStatusDTO, partnerUsageDTO, bl4, string4, bl5, list3, bl6, bl7, string5);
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
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    public final List<UserDTO> getUsers() {
        return this.users;
    }

    @NotNull
    public final List<RoleDTO> getAvailableRoles() {
        return this.availableRoles;
    }

    public final boolean getCanEditTenantListInUI() {
        return this.canEditTenantListInUI;
    }

    public final boolean getCanEditPartnerUsersInUI() {
        return this.canEditPartnerUsersInUI;
    }

    public final boolean getCanEditPartnerSettingsInUI() {
        return this.canEditPartnerSettingsInUI;
    }

    @NotNull
    public final PartnerSMTPDTO getSmtpConfiguration() {
        return this.smtpConfiguration;
    }

    @NotNull
    public final TwoFactorAuthenticationDTO getTwoFactorAuthenticationConfiguration() {
        return this.twoFactorAuthenticationConfiguration;
    }

    @NotNull
    public final SMTPStatusDTO getSmtpEnabled() {
        return this.smtpEnabled;
    }

    @NotNull
    public final PartnerUsageDTO getPartnerUsage() {
        return this.partnerUsage;
    }

    public final boolean getBackupEnabled() {
        return this.backupEnabled;
    }

    @Nullable
    public final String getClusterType() {
        return this.clusterType;
    }

    public final boolean getSignalsGatewayTermsAccepted() {
        return this.signalsGatewayTermsAccepted;
    }

    @NotNull
    public final List<SignalsGatewayPluginDTO> getSignalsGatewayPlugins() {
        return this.signalsGatewayPlugins;
    }

    public final boolean isAdminPartner() {
        return this.isAdminPartner;
    }

    public final boolean getHasInstanceOnboardedBefore() {
        return this.hasInstanceOnboardedBefore;
    }

    @Nullable
    public final String getMetaBusinessId() {
        return this.metaBusinessId;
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
    public final String component3() {
        return this.displayName;
    }

    @NotNull
    public final List<UserDTO> component4() {
        return this.users;
    }

    @NotNull
    public final List<RoleDTO> component5() {
        return this.availableRoles;
    }

    public final boolean component6() {
        return this.canEditTenantListInUI;
    }

    public final boolean component7() {
        return this.canEditPartnerUsersInUI;
    }

    public final boolean component8() {
        return this.canEditPartnerSettingsInUI;
    }

    @NotNull
    public final PartnerSMTPDTO component9() {
        return this.smtpConfiguration;
    }

    @NotNull
    public final TwoFactorAuthenticationDTO component10() {
        return this.twoFactorAuthenticationConfiguration;
    }

    @NotNull
    public final SMTPStatusDTO component11() {
        return this.smtpEnabled;
    }

    @NotNull
    public final PartnerUsageDTO component12() {
        return this.partnerUsage;
    }

    public final boolean component13() {
        return this.backupEnabled;
    }

    @Nullable
    public final String component14() {
        return this.clusterType;
    }

    public final boolean component15() {
        return this.signalsGatewayTermsAccepted;
    }

    @NotNull
    public final List<SignalsGatewayPluginDTO> component16() {
        return this.signalsGatewayPlugins;
    }

    public final boolean component17() {
        return this.isAdminPartner;
    }

    public final boolean component18() {
        return this.hasInstanceOnboardedBefore;
    }

    @Nullable
    public final String component19() {
        return this.metaBusinessId;
    }

    @NotNull
    public final PartnerDTO copy(@NotNull String id, @NotNull String name, @NotNull String displayName, @NotNull List<UserDTO> users, @NotNull List<RoleDTO> availableRoles, boolean canEditTenantListInUI, boolean canEditPartnerUsersInUI, boolean canEditPartnerSettingsInUI, @NotNull PartnerSMTPDTO smtpConfiguration, @NotNull TwoFactorAuthenticationDTO twoFactorAuthenticationConfiguration, @NotNull SMTPStatusDTO smtpEnabled, @NotNull PartnerUsageDTO partnerUsage, boolean backupEnabled, @Nullable String clusterType, boolean signalsGatewayTermsAccepted, @NotNull List<SignalsGatewayPluginDTO> signalsGatewayPlugins, boolean isAdminPartner, boolean hasInstanceOnboardedBefore, @Nullable String metaBusinessId) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)displayName, (String)"displayName");
        Intrinsics.checkNotNullParameter(users, (String)"users");
        Intrinsics.checkNotNullParameter(availableRoles, (String)"availableRoles");
        Intrinsics.checkNotNullParameter((Object)smtpConfiguration, (String)"smtpConfiguration");
        Intrinsics.checkNotNullParameter((Object)twoFactorAuthenticationConfiguration, (String)"twoFactorAuthenticationConfiguration");
        Intrinsics.checkNotNullParameter((Object)smtpEnabled, (String)"smtpEnabled");
        Intrinsics.checkNotNullParameter((Object)partnerUsage, (String)"partnerUsage");
        Intrinsics.checkNotNullParameter(signalsGatewayPlugins, (String)"signalsGatewayPlugins");
        return new PartnerDTO(id, name, displayName, users, availableRoles, canEditTenantListInUI, canEditPartnerUsersInUI, canEditPartnerSettingsInUI, smtpConfiguration, twoFactorAuthenticationConfiguration, smtpEnabled, partnerUsage, backupEnabled, clusterType, signalsGatewayTermsAccepted, signalsGatewayPlugins, isAdminPartner, hasInstanceOnboardedBefore, metaBusinessId);
    }

    public static /* synthetic */ PartnerDTO copy$default(PartnerDTO partnerDTO, String string, String string2, String string3, List list, List list2, boolean bl, boolean bl2, boolean bl3, PartnerSMTPDTO partnerSMTPDTO, TwoFactorAuthenticationDTO twoFactorAuthenticationDTO, SMTPStatusDTO sMTPStatusDTO, PartnerUsageDTO partnerUsageDTO, boolean bl4, String string4, boolean bl5, List list3, boolean bl6, boolean bl7, String string5, int n, Object object) {
        if ((n & 1) != 0) {
            string = partnerDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = partnerDTO.name;
        }
        if ((n & 4) != 0) {
            string3 = partnerDTO.displayName;
        }
        if ((n & 8) != 0) {
            list = partnerDTO.users;
        }
        if ((n & 0x10) != 0) {
            list2 = partnerDTO.availableRoles;
        }
        if ((n & 0x20) != 0) {
            bl = partnerDTO.canEditTenantListInUI;
        }
        if ((n & 0x40) != 0) {
            bl2 = partnerDTO.canEditPartnerUsersInUI;
        }
        if ((n & 0x80) != 0) {
            bl3 = partnerDTO.canEditPartnerSettingsInUI;
        }
        if ((n & 0x100) != 0) {
            partnerSMTPDTO = partnerDTO.smtpConfiguration;
        }
        if ((n & 0x200) != 0) {
            twoFactorAuthenticationDTO = partnerDTO.twoFactorAuthenticationConfiguration;
        }
        if ((n & 0x400) != 0) {
            sMTPStatusDTO = partnerDTO.smtpEnabled;
        }
        if ((n & 0x800) != 0) {
            partnerUsageDTO = partnerDTO.partnerUsage;
        }
        if ((n & 0x1000) != 0) {
            bl4 = partnerDTO.backupEnabled;
        }
        if ((n & 0x2000) != 0) {
            string4 = partnerDTO.clusterType;
        }
        if ((n & 0x4000) != 0) {
            bl5 = partnerDTO.signalsGatewayTermsAccepted;
        }
        if ((n & 0x8000) != 0) {
            list3 = partnerDTO.signalsGatewayPlugins;
        }
        if ((n & 0x10000) != 0) {
            bl6 = partnerDTO.isAdminPartner;
        }
        if ((n & 0x20000) != 0) {
            bl7 = partnerDTO.hasInstanceOnboardedBefore;
        }
        if ((n & 0x40000) != 0) {
            string5 = partnerDTO.metaBusinessId;
        }
        return partnerDTO.copy(string, string2, string3, list, list2, bl, bl2, bl3, partnerSMTPDTO, twoFactorAuthenticationDTO, sMTPStatusDTO, partnerUsageDTO, bl4, string4, bl5, list3, bl6, bl7, string5);
    }

    @NotNull
    public String toString() {
        return "PartnerDTO(id=" + this.id + ", name=" + this.name + ", displayName=" + this.displayName + ", users=" + this.users + ", availableRoles=" + this.availableRoles + ", canEditTenantListInUI=" + this.canEditTenantListInUI + ", canEditPartnerUsersInUI=" + this.canEditPartnerUsersInUI + ", canEditPartnerSettingsInUI=" + this.canEditPartnerSettingsInUI + ", smtpConfiguration=" + this.smtpConfiguration + ", twoFactorAuthenticationConfiguration=" + this.twoFactorAuthenticationConfiguration + ", smtpEnabled=" + this.smtpEnabled + ", partnerUsage=" + this.partnerUsage + ", backupEnabled=" + this.backupEnabled + ", clusterType=" + this.clusterType + ", signalsGatewayTermsAccepted=" + this.signalsGatewayTermsAccepted + ", signalsGatewayPlugins=" + this.signalsGatewayPlugins + ", isAdminPartner=" + this.isAdminPartner + ", hasInstanceOnboardedBefore=" + this.hasInstanceOnboardedBefore + ", metaBusinessId=" + this.metaBusinessId + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + this.name.hashCode();
        result2 = result2 * 31 + this.displayName.hashCode();
        result2 = result2 * 31 + ((Object)this.users).hashCode();
        result2 = result2 * 31 + ((Object)this.availableRoles).hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.canEditTenantListInUI);
        result2 = result2 * 31 + Boolean.hashCode(this.canEditPartnerUsersInUI);
        result2 = result2 * 31 + Boolean.hashCode(this.canEditPartnerSettingsInUI);
        result2 = result2 * 31 + this.smtpConfiguration.hashCode();
        result2 = result2 * 31 + this.twoFactorAuthenticationConfiguration.hashCode();
        result2 = result2 * 31 + this.smtpEnabled.hashCode();
        result2 = result2 * 31 + this.partnerUsage.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.backupEnabled);
        result2 = result2 * 31 + (this.clusterType == null ? 0 : this.clusterType.hashCode());
        result2 = result2 * 31 + Boolean.hashCode(this.signalsGatewayTermsAccepted);
        result2 = result2 * 31 + ((Object)this.signalsGatewayPlugins).hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.isAdminPartner);
        result2 = result2 * 31 + Boolean.hashCode(this.hasInstanceOnboardedBefore);
        result2 = result2 * 31 + (this.metaBusinessId == null ? 0 : this.metaBusinessId.hashCode());
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerDTO)) {
            return false;
        }
        PartnerDTO partnerDTO = (PartnerDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)partnerDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)partnerDTO.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.displayName, (Object)partnerDTO.displayName)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.users, partnerDTO.users)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.availableRoles, partnerDTO.availableRoles)) {
            return false;
        }
        if (this.canEditTenantListInUI != partnerDTO.canEditTenantListInUI) {
            return false;
        }
        if (this.canEditPartnerUsersInUI != partnerDTO.canEditPartnerUsersInUI) {
            return false;
        }
        if (this.canEditPartnerSettingsInUI != partnerDTO.canEditPartnerSettingsInUI) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.smtpConfiguration, (Object)partnerDTO.smtpConfiguration)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.twoFactorAuthenticationConfiguration, (Object)partnerDTO.twoFactorAuthenticationConfiguration)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.smtpEnabled, (Object)partnerDTO.smtpEnabled)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.partnerUsage, (Object)partnerDTO.partnerUsage)) {
            return false;
        }
        if (this.backupEnabled != partnerDTO.backupEnabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clusterType, (Object)partnerDTO.clusterType)) {
            return false;
        }
        if (this.signalsGatewayTermsAccepted != partnerDTO.signalsGatewayTermsAccepted) {
            return false;
        }
        if (!Intrinsics.areEqual(this.signalsGatewayPlugins, partnerDTO.signalsGatewayPlugins)) {
            return false;
        }
        if (this.isAdminPartner != partnerDTO.isAdminPartner) {
            return false;
        }
        if (this.hasInstanceOnboardedBefore != partnerDTO.hasInstanceOnboardedBefore) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.metaBusinessId, (Object)partnerDTO.metaBusinessId);
    }

    public PartnerDTO() {
        this(null, null, null, null, null, false, false, false, null, null, null, null, false, null, false, null, false, false, null, 524287, null);
    }
}

