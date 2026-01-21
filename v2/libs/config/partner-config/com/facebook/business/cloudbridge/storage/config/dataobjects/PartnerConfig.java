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
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerIntegrationsConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SignalsGatewayPluginConfig;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u00a3\u0001\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b\u0012\b\b\u0003\u0010\t\u001a\u00020\b\u0012\b\b\u0003\u0010\n\u001a\u00020\b\u0012\b\b\u0003\u0010\u000b\u001a\u00020\b\u0012\b\b\u0003\u0010\f\u001a\u00020\b\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u000e\u001a\u00020\b\u0012\u0014\b\u0003\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\b\u0003\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0003\u0010\u0014\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0015J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\bH\u00c6\u0003J\u0015\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0010H\u00c6\u0003J\t\u0010,\u001a\u00020\u0013H\u00c6\u0003J\t\u0010-\u001a\u00020\u0003H\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u00101\u001a\u00020\bH\u00c6\u0003J\t\u00102\u001a\u00020\bH\u00c6\u0003J\t\u00103\u001a\u00020\bH\u00c6\u0003J\t\u00104\u001a\u00020\bH\u00c6\u0003J\t\u00105\u001a\u00020\bH\u00c6\u0003J\u00a7\u0001\u00106\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\b2\b\b\u0003\u0010\n\u001a\u00020\b2\b\b\u0003\u0010\u000b\u001a\u00020\b2\b\b\u0003\u0010\f\u001a\u00020\b2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u000e\u001a\u00020\b2\u0014\b\u0003\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0003\u0010\u0012\u001a\u00020\u00132\b\b\u0003\u0010\u0014\u001a\u00020\u0003H\u00c6\u0001J\u0013\u00107\u001a\u00020\b2\b\u00108\u001a\u0004\u0018\u000109H\u00d6\u0003J\b\u0010:\u001a\u00020\u0003H\u0017J\t\u0010;\u001a\u00020<H\u00d6\u0001J\t\u0010=\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\f\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0014\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0011\u0010\n\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0011\u0010\t\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017\u00a8\u0006>"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "partnerName", "", "partnerDisplayName", "metaBusinessId", "externalId", "smtpEnabled", "", "twoFactorAuthenticationEnabled", "skipCloudflare", "disableGkeScalingReconciliation", "backupEnabled", "privateCapiToken", "signalsGatewayTermsAccepted", "configPerSignalsGatewayPlugin", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/SignalsGatewayPluginConfig;", "partnerIntegrationsConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerIntegrationsConfig;", "mpcRecoveryUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZLjava/lang/String;ZLjava/util/Map;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerIntegrationsConfig;Ljava/lang/String;)V", "getBackupEnabled", "()Z", "getConfigPerSignalsGatewayPlugin", "()Ljava/util/Map;", "getDisableGkeScalingReconciliation", "getExternalId", "()Ljava/lang/String;", "getMetaBusinessId", "getMpcRecoveryUrl", "getPartnerDisplayName", "getPartnerIntegrationsConfig", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerIntegrationsConfig;", "getPartnerName", "getPrivateCapiToken", "getSignalsGatewayTermsAccepted", "getSkipCloudflare", "getSmtpEnabled", "getTwoFactorAuthenticationEnabled", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.partner-config.jar-java17"})
public final class PartnerConfig
extends ConfigObject {
    @NotNull
    private final String partnerName;
    @NotNull
    private final String partnerDisplayName;
    @Nullable
    private final String metaBusinessId;
    @Nullable
    private final String externalId;
    private final boolean smtpEnabled;
    private final boolean twoFactorAuthenticationEnabled;
    private final boolean skipCloudflare;
    private final boolean disableGkeScalingReconciliation;
    private final boolean backupEnabled;
    @Nullable
    private final String privateCapiToken;
    private final boolean signalsGatewayTermsAccepted;
    @NotNull
    private final Map<String, SignalsGatewayPluginConfig> configPerSignalsGatewayPlugin;
    @NotNull
    private final PartnerIntegrationsConfig partnerIntegrationsConfig;
    @NotNull
    private final String mpcRecoveryUrl;

    public PartnerConfig(@JsonProperty(value="PARTNER_NAME") @NotNull String partnerName, @JsonProperty(value="PARTNER_DISPLAY_NAME") @NotNull String partnerDisplayName, @JsonProperty(value="META_BUSINESS_ID") @Nullable String metaBusinessId, @JsonProperty(value="EXTERNAL_ID") @Nullable String externalId, @JsonProperty(value="SMTP_ENABLED") boolean smtpEnabled, @JsonProperty(value="TWO_FACTOR_AUTHENTICATION_ENABLED") boolean twoFactorAuthenticationEnabled, @JsonProperty(value="SKIP_CLOUDFLARE") boolean skipCloudflare, @JsonProperty(value="DISABLE_GKE_SCALING_RECONCILIATION") boolean disableGkeScalingReconciliation, @JsonProperty(value="BACKUP_ENABLED") boolean backupEnabled, @JsonProperty(value="PRIVATE_CAPI_TOKEN") @Nullable String privateCapiToken, @JsonProperty(value="SIGNALS_GATEWAY_TERMS_ACCEPTED") boolean signalsGatewayTermsAccepted, @JsonProperty(value="CONFIG_PER_SIGNALS_GATEWAY_PLUGIN") @NotNull Map<String, SignalsGatewayPluginConfig> configPerSignalsGatewayPlugin, @JsonProperty(value="PARTNER_INTEGRATIONS") @NotNull PartnerIntegrationsConfig partnerIntegrationsConfig, @JsonProperty(value="MPC_RECOVERY_URL") @NotNull String mpcRecoveryUrl) {
        Intrinsics.checkNotNullParameter((Object)partnerName, (String)"partnerName");
        Intrinsics.checkNotNullParameter((Object)partnerDisplayName, (String)"partnerDisplayName");
        Intrinsics.checkNotNullParameter(configPerSignalsGatewayPlugin, (String)"configPerSignalsGatewayPlugin");
        Intrinsics.checkNotNullParameter((Object)partnerIntegrationsConfig, (String)"partnerIntegrationsConfig");
        Intrinsics.checkNotNullParameter((Object)mpcRecoveryUrl, (String)"mpcRecoveryUrl");
        this.partnerName = partnerName;
        this.partnerDisplayName = partnerDisplayName;
        this.metaBusinessId = metaBusinessId;
        this.externalId = externalId;
        this.smtpEnabled = smtpEnabled;
        this.twoFactorAuthenticationEnabled = twoFactorAuthenticationEnabled;
        this.skipCloudflare = skipCloudflare;
        this.disableGkeScalingReconciliation = disableGkeScalingReconciliation;
        this.backupEnabled = backupEnabled;
        this.privateCapiToken = privateCapiToken;
        this.signalsGatewayTermsAccepted = signalsGatewayTermsAccepted;
        this.configPerSignalsGatewayPlugin = configPerSignalsGatewayPlugin;
        this.partnerIntegrationsConfig = partnerIntegrationsConfig;
        this.mpcRecoveryUrl = mpcRecoveryUrl;
    }

    public /* synthetic */ PartnerConfig(String string, String string2, String string3, String string4, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, String string5, boolean bl6, Map map, PartnerIntegrationsConfig partnerIntegrationsConfig, String string6, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = string;
        }
        if ((n & 4) != 0) {
            string3 = null;
        }
        if ((n & 8) != 0) {
            string4 = null;
        }
        if ((n & 0x10) != 0) {
            bl = false;
        }
        if ((n & 0x20) != 0) {
            bl2 = false;
        }
        if ((n & 0x40) != 0) {
            bl3 = false;
        }
        if ((n & 0x80) != 0) {
            bl4 = false;
        }
        if ((n & 0x100) != 0) {
            bl5 = true;
        }
        if ((n & 0x200) != 0) {
            string5 = null;
        }
        if ((n & 0x400) != 0) {
            bl6 = false;
        }
        if ((n & 0x800) != 0) {
            map = new LinkedHashMap();
        }
        if ((n & 0x1000) != 0) {
            partnerIntegrationsConfig = new PartnerIntegrationsConfig(false, null, false, 7, null);
        }
        if ((n & 0x2000) != 0) {
            string6 = "https://demo-2.conversionsapigateway.com";
        }
        this(string, string2, string3, string4, bl, bl2, bl3, bl4, bl5, string5, bl6, map, partnerIntegrationsConfig, string6);
    }

    @NotNull
    public final String getPartnerName() {
        return this.partnerName;
    }

    @NotNull
    public final String getPartnerDisplayName() {
        return this.partnerDisplayName;
    }

    @Nullable
    public final String getMetaBusinessId() {
        return this.metaBusinessId;
    }

    @Nullable
    public final String getExternalId() {
        return this.externalId;
    }

    public final boolean getSmtpEnabled() {
        return this.smtpEnabled;
    }

    public final boolean getTwoFactorAuthenticationEnabled() {
        return this.twoFactorAuthenticationEnabled;
    }

    public final boolean getSkipCloudflare() {
        return this.skipCloudflare;
    }

    public final boolean getDisableGkeScalingReconciliation() {
        return this.disableGkeScalingReconciliation;
    }

    public final boolean getBackupEnabled() {
        return this.backupEnabled;
    }

    @Nullable
    public final String getPrivateCapiToken() {
        return this.privateCapiToken;
    }

    public final boolean getSignalsGatewayTermsAccepted() {
        return this.signalsGatewayTermsAccepted;
    }

    @NotNull
    public final Map<String, SignalsGatewayPluginConfig> getConfigPerSignalsGatewayPlugin() {
        return this.configPerSignalsGatewayPlugin;
    }

    @NotNull
    public final PartnerIntegrationsConfig getPartnerIntegrationsConfig() {
        return this.partnerIntegrationsConfig;
    }

    @NotNull
    public final String getMpcRecoveryUrl() {
        return this.mpcRecoveryUrl;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "PARTNER_CONFIG";
    }

    @NotNull
    public final String component1() {
        return this.partnerName;
    }

    @NotNull
    public final String component2() {
        return this.partnerDisplayName;
    }

    @Nullable
    public final String component3() {
        return this.metaBusinessId;
    }

    @Nullable
    public final String component4() {
        return this.externalId;
    }

    public final boolean component5() {
        return this.smtpEnabled;
    }

    public final boolean component6() {
        return this.twoFactorAuthenticationEnabled;
    }

    public final boolean component7() {
        return this.skipCloudflare;
    }

    public final boolean component8() {
        return this.disableGkeScalingReconciliation;
    }

    public final boolean component9() {
        return this.backupEnabled;
    }

    @Nullable
    public final String component10() {
        return this.privateCapiToken;
    }

    public final boolean component11() {
        return this.signalsGatewayTermsAccepted;
    }

    @NotNull
    public final Map<String, SignalsGatewayPluginConfig> component12() {
        return this.configPerSignalsGatewayPlugin;
    }

    @NotNull
    public final PartnerIntegrationsConfig component13() {
        return this.partnerIntegrationsConfig;
    }

    @NotNull
    public final String component14() {
        return this.mpcRecoveryUrl;
    }

    @NotNull
    public final PartnerConfig copy(@JsonProperty(value="PARTNER_NAME") @NotNull String partnerName, @JsonProperty(value="PARTNER_DISPLAY_NAME") @NotNull String partnerDisplayName, @JsonProperty(value="META_BUSINESS_ID") @Nullable String metaBusinessId, @JsonProperty(value="EXTERNAL_ID") @Nullable String externalId, @JsonProperty(value="SMTP_ENABLED") boolean smtpEnabled, @JsonProperty(value="TWO_FACTOR_AUTHENTICATION_ENABLED") boolean twoFactorAuthenticationEnabled, @JsonProperty(value="SKIP_CLOUDFLARE") boolean skipCloudflare, @JsonProperty(value="DISABLE_GKE_SCALING_RECONCILIATION") boolean disableGkeScalingReconciliation, @JsonProperty(value="BACKUP_ENABLED") boolean backupEnabled, @JsonProperty(value="PRIVATE_CAPI_TOKEN") @Nullable String privateCapiToken, @JsonProperty(value="SIGNALS_GATEWAY_TERMS_ACCEPTED") boolean signalsGatewayTermsAccepted, @JsonProperty(value="CONFIG_PER_SIGNALS_GATEWAY_PLUGIN") @NotNull Map<String, SignalsGatewayPluginConfig> configPerSignalsGatewayPlugin, @JsonProperty(value="PARTNER_INTEGRATIONS") @NotNull PartnerIntegrationsConfig partnerIntegrationsConfig, @JsonProperty(value="MPC_RECOVERY_URL") @NotNull String mpcRecoveryUrl) {
        Intrinsics.checkNotNullParameter((Object)partnerName, (String)"partnerName");
        Intrinsics.checkNotNullParameter((Object)partnerDisplayName, (String)"partnerDisplayName");
        Intrinsics.checkNotNullParameter(configPerSignalsGatewayPlugin, (String)"configPerSignalsGatewayPlugin");
        Intrinsics.checkNotNullParameter((Object)partnerIntegrationsConfig, (String)"partnerIntegrationsConfig");
        Intrinsics.checkNotNullParameter((Object)mpcRecoveryUrl, (String)"mpcRecoveryUrl");
        return new PartnerConfig(partnerName, partnerDisplayName, metaBusinessId, externalId, smtpEnabled, twoFactorAuthenticationEnabled, skipCloudflare, disableGkeScalingReconciliation, backupEnabled, privateCapiToken, signalsGatewayTermsAccepted, configPerSignalsGatewayPlugin, partnerIntegrationsConfig, mpcRecoveryUrl);
    }

    public static /* synthetic */ PartnerConfig copy$default(PartnerConfig partnerConfig, String string, String string2, String string3, String string4, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, String string5, boolean bl6, Map map, PartnerIntegrationsConfig partnerIntegrationsConfig, String string6, int n, Object object) {
        if ((n & 1) != 0) {
            string = partnerConfig.partnerName;
        }
        if ((n & 2) != 0) {
            string2 = partnerConfig.partnerDisplayName;
        }
        if ((n & 4) != 0) {
            string3 = partnerConfig.metaBusinessId;
        }
        if ((n & 8) != 0) {
            string4 = partnerConfig.externalId;
        }
        if ((n & 0x10) != 0) {
            bl = partnerConfig.smtpEnabled;
        }
        if ((n & 0x20) != 0) {
            bl2 = partnerConfig.twoFactorAuthenticationEnabled;
        }
        if ((n & 0x40) != 0) {
            bl3 = partnerConfig.skipCloudflare;
        }
        if ((n & 0x80) != 0) {
            bl4 = partnerConfig.disableGkeScalingReconciliation;
        }
        if ((n & 0x100) != 0) {
            bl5 = partnerConfig.backupEnabled;
        }
        if ((n & 0x200) != 0) {
            string5 = partnerConfig.privateCapiToken;
        }
        if ((n & 0x400) != 0) {
            bl6 = partnerConfig.signalsGatewayTermsAccepted;
        }
        if ((n & 0x800) != 0) {
            map = partnerConfig.configPerSignalsGatewayPlugin;
        }
        if ((n & 0x1000) != 0) {
            partnerIntegrationsConfig = partnerConfig.partnerIntegrationsConfig;
        }
        if ((n & 0x2000) != 0) {
            string6 = partnerConfig.mpcRecoveryUrl;
        }
        return partnerConfig.copy(string, string2, string3, string4, bl, bl2, bl3, bl4, bl5, string5, bl6, map, partnerIntegrationsConfig, string6);
    }

    @NotNull
    public String toString() {
        return "PartnerConfig(partnerName=" + this.partnerName + ", partnerDisplayName=" + this.partnerDisplayName + ", metaBusinessId=" + this.metaBusinessId + ", externalId=" + this.externalId + ", smtpEnabled=" + this.smtpEnabled + ", twoFactorAuthenticationEnabled=" + this.twoFactorAuthenticationEnabled + ", skipCloudflare=" + this.skipCloudflare + ", disableGkeScalingReconciliation=" + this.disableGkeScalingReconciliation + ", backupEnabled=" + this.backupEnabled + ", privateCapiToken=" + this.privateCapiToken + ", signalsGatewayTermsAccepted=" + this.signalsGatewayTermsAccepted + ", configPerSignalsGatewayPlugin=" + this.configPerSignalsGatewayPlugin + ", partnerIntegrationsConfig=" + this.partnerIntegrationsConfig + ", mpcRecoveryUrl=" + this.mpcRecoveryUrl + ")";
    }

    public int hashCode() {
        int result = this.partnerName.hashCode();
        result = result * 31 + this.partnerDisplayName.hashCode();
        result = result * 31 + (this.metaBusinessId == null ? 0 : this.metaBusinessId.hashCode());
        result = result * 31 + (this.externalId == null ? 0 : this.externalId.hashCode());
        result = result * 31 + Boolean.hashCode(this.smtpEnabled);
        result = result * 31 + Boolean.hashCode(this.twoFactorAuthenticationEnabled);
        result = result * 31 + Boolean.hashCode(this.skipCloudflare);
        result = result * 31 + Boolean.hashCode(this.disableGkeScalingReconciliation);
        result = result * 31 + Boolean.hashCode(this.backupEnabled);
        result = result * 31 + (this.privateCapiToken == null ? 0 : this.privateCapiToken.hashCode());
        result = result * 31 + Boolean.hashCode(this.signalsGatewayTermsAccepted);
        result = result * 31 + ((Object)this.configPerSignalsGatewayPlugin).hashCode();
        result = result * 31 + this.partnerIntegrationsConfig.hashCode();
        result = result * 31 + this.mpcRecoveryUrl.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerConfig)) {
            return false;
        }
        PartnerConfig partnerConfig = (PartnerConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.partnerName, (Object)partnerConfig.partnerName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.partnerDisplayName, (Object)partnerConfig.partnerDisplayName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.metaBusinessId, (Object)partnerConfig.metaBusinessId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.externalId, (Object)partnerConfig.externalId)) {
            return false;
        }
        if (this.smtpEnabled != partnerConfig.smtpEnabled) {
            return false;
        }
        if (this.twoFactorAuthenticationEnabled != partnerConfig.twoFactorAuthenticationEnabled) {
            return false;
        }
        if (this.skipCloudflare != partnerConfig.skipCloudflare) {
            return false;
        }
        if (this.disableGkeScalingReconciliation != partnerConfig.disableGkeScalingReconciliation) {
            return false;
        }
        if (this.backupEnabled != partnerConfig.backupEnabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.privateCapiToken, (Object)partnerConfig.privateCapiToken)) {
            return false;
        }
        if (this.signalsGatewayTermsAccepted != partnerConfig.signalsGatewayTermsAccepted) {
            return false;
        }
        if (!Intrinsics.areEqual(this.configPerSignalsGatewayPlugin, partnerConfig.configPerSignalsGatewayPlugin)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.partnerIntegrationsConfig, (Object)partnerConfig.partnerIntegrationsConfig)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.mpcRecoveryUrl, (Object)partnerConfig.mpcRecoveryUrl);
    }

    public PartnerConfig() {
        this(null, null, null, null, false, false, false, false, false, null, false, null, null, null, 16383, null);
    }
}

