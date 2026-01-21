/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.jwt;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b/\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u00b9\u0001\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0013J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u0010\u0010/\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u0010\u00100\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u000b\u00101\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00c2\u0001\u00102\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u00103J\u0013\u00104\u001a\u00020\u00072\b\u00105\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00106\u001a\u000207H\u00d6\u0001J\b\u00108\u001a\u00020\u0003H\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\n\u0010\u0019R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\t\u0010\u0019R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u000b\u0010\u0019R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015\u00a8\u00069"}, d2={"Lcom/facebook/business/cloudbridge/service/jwt/JWTToken;", "", "pixelId", "", "accessToken", "businessId", "eventEnrichment", "", "apiVersion", "isSignalsGatewayInstance", "isSGWTermsAccepted", "isSystemHealthInfoEnabled", "onboardingEntryPoint", "tenantIdToCreate", "headlessClientId", "headlessClientSecret", "headlessClientRoles", "onboardPixelNew", "sessionUUID", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getApiVersion", "getBusinessId", "getEventEnrichment", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHeadlessClientId", "getHeadlessClientRoles", "getHeadlessClientSecret", "getOnboardPixelNew", "getOnboardingEntryPoint", "getPixelId", "getSessionUUID", "getTenantIdToCreate", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/facebook/business/cloudbridge/service/jwt/JWTToken;", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.jwt.jar-java17"})
public final class JWTToken {
    @Nullable
    private final String pixelId;
    @Nullable
    private final String accessToken;
    @Nullable
    private final String businessId;
    @Nullable
    private final Boolean eventEnrichment;
    @Nullable
    private final String apiVersion;
    @Nullable
    private final Boolean isSignalsGatewayInstance;
    @Nullable
    private final Boolean isSGWTermsAccepted;
    @Nullable
    private final Boolean isSystemHealthInfoEnabled;
    @Nullable
    private final String onboardingEntryPoint;
    @Nullable
    private final String tenantIdToCreate;
    @Nullable
    private final String headlessClientId;
    @Nullable
    private final String headlessClientSecret;
    @Nullable
    private final String headlessClientRoles;
    @Nullable
    private final Boolean onboardPixelNew;
    @Nullable
    private final String sessionUUID;

    public JWTToken(@JsonProperty(value="PIXEL_ID") @Nullable String pixelId, @JsonProperty(value="ACCESS_TOKEN") @Nullable String accessToken, @JsonProperty(value="BUSINESS_ID") @Nullable String businessId, @JsonProperty(value="EVENT_ENRICHMENT_FLAG") @Nullable Boolean eventEnrichment, @JsonProperty(value="API_VERSION") @Nullable String apiVersion, @JsonProperty(value="IS_SIGNALS_GATEWAY_INSTANCE") @Nullable Boolean isSignalsGatewayInstance, @JsonProperty(value="IS_SGW_TERMS_ACCEPTED") @Nullable Boolean isSGWTermsAccepted, @JsonProperty(value="IS_ENABLED_HEALTH_MONITORING") @Nullable Boolean isSystemHealthInfoEnabled, @JsonProperty(value="ENTRY_POINT") @Nullable String onboardingEntryPoint, @JsonProperty(value="TENANT_ID_TO_CREATE") @Nullable String tenantIdToCreate, @JsonProperty(value="HEADLESS_CLIENT_ID") @Nullable String headlessClientId, @JsonProperty(value="HEADLESS_CLIENT_SECRET") @Nullable String headlessClientSecret, @JsonProperty(value="HEADLESS_CLIENT_ROLES") @Nullable String headlessClientRoles, @JsonProperty(value="ONBOARD_PIXEL_NEW") @Nullable Boolean onboardPixelNew, @JsonProperty(value="SESSION_UUID") @Nullable String sessionUUID) {
        this.pixelId = pixelId;
        this.accessToken = accessToken;
        this.businessId = businessId;
        this.eventEnrichment = eventEnrichment;
        this.apiVersion = apiVersion;
        this.isSignalsGatewayInstance = isSignalsGatewayInstance;
        this.isSGWTermsAccepted = isSGWTermsAccepted;
        this.isSystemHealthInfoEnabled = isSystemHealthInfoEnabled;
        this.onboardingEntryPoint = onboardingEntryPoint;
        this.tenantIdToCreate = tenantIdToCreate;
        this.headlessClientId = headlessClientId;
        this.headlessClientSecret = headlessClientSecret;
        this.headlessClientRoles = headlessClientRoles;
        this.onboardPixelNew = onboardPixelNew;
        this.sessionUUID = sessionUUID;
    }

    public /* synthetic */ JWTToken(String string, String string2, String string3, Boolean bl, String string4, Boolean bl2, Boolean bl3, Boolean bl4, String string5, String string6, String string7, String string8, String string9, Boolean bl5, String string10, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            bl = null;
        }
        if ((n & 0x20) != 0) {
            bl2 = null;
        }
        if ((n & 0x40) != 0) {
            bl3 = null;
        }
        if ((n & 0x80) != 0) {
            bl4 = null;
        }
        if ((n & 0x100) != 0) {
            string5 = null;
        }
        if ((n & 0x200) != 0) {
            string6 = null;
        }
        if ((n & 0x400) != 0) {
            string7 = null;
        }
        if ((n & 0x800) != 0) {
            string8 = null;
        }
        if ((n & 0x1000) != 0) {
            string9 = null;
        }
        if ((n & 0x2000) != 0) {
            bl5 = null;
        }
        if ((n & 0x4000) != 0) {
            string10 = null;
        }
        this(string, string2, string3, bl, string4, bl2, bl3, bl4, string5, string6, string7, string8, string9, bl5, string10);
    }

    @Nullable
    public final String getPixelId() {
        return this.pixelId;
    }

    @Nullable
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public final String getBusinessId() {
        return this.businessId;
    }

    @Nullable
    public final Boolean getEventEnrichment() {
        return this.eventEnrichment;
    }

    @Nullable
    public final String getApiVersion() {
        return this.apiVersion;
    }

    @Nullable
    public final Boolean isSignalsGatewayInstance() {
        return this.isSignalsGatewayInstance;
    }

    @Nullable
    public final Boolean isSGWTermsAccepted() {
        return this.isSGWTermsAccepted;
    }

    @Nullable
    public final Boolean isSystemHealthInfoEnabled() {
        return this.isSystemHealthInfoEnabled;
    }

    @Nullable
    public final String getOnboardingEntryPoint() {
        return this.onboardingEntryPoint;
    }

    @Nullable
    public final String getTenantIdToCreate() {
        return this.tenantIdToCreate;
    }

    @Nullable
    public final String getHeadlessClientId() {
        return this.headlessClientId;
    }

    @Nullable
    public final String getHeadlessClientSecret() {
        return this.headlessClientSecret;
    }

    @Nullable
    public final String getHeadlessClientRoles() {
        return this.headlessClientRoles;
    }

    @Nullable
    public final Boolean getOnboardPixelNew() {
        return this.onboardPixelNew;
    }

    @Nullable
    public final String getSessionUUID() {
        return this.sessionUUID;
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = StringsKt.trimIndent((String)("\n    JWTToken(\n        pixelId='" + this.pixelId + "',\n        accessToken='REDACTED',\n        businessId='" + this.businessId + "',\n        eventEnrichment=" + this.eventEnrichment + ",\n        apiVersion='" + this.apiVersion + "',\n        isSignalsGatewayInstance=" + this.isSignalsGatewayInstance + ",\n        isSGWTermsAccepted=" + this.isSGWTermsAccepted + ",\n        isSystemHealthInfoEnabled=" + this.isSystemHealthInfoEnabled + ",\n        onboardingEntryPoint='" + this.onboardingEntryPoint + "',\n        tenantId='" + this.tenantIdToCreate + "',\n        headlessClientId='" + this.headlessClientId + "',\n        headlessClientSecret='REDACTED',\n        headlessClientRoles='REDACTED',\n        sessionUUID='" + this.sessionUUID + "'\n    )\n"));
        Regex regex = new Regex("\\s+");
        String string = " ";
        return regex.replace(charSequence, string);
    }

    @Nullable
    public final String component1() {
        return this.pixelId;
    }

    @Nullable
    public final String component2() {
        return this.accessToken;
    }

    @Nullable
    public final String component3() {
        return this.businessId;
    }

    @Nullable
    public final Boolean component4() {
        return this.eventEnrichment;
    }

    @Nullable
    public final String component5() {
        return this.apiVersion;
    }

    @Nullable
    public final Boolean component6() {
        return this.isSignalsGatewayInstance;
    }

    @Nullable
    public final Boolean component7() {
        return this.isSGWTermsAccepted;
    }

    @Nullable
    public final Boolean component8() {
        return this.isSystemHealthInfoEnabled;
    }

    @Nullable
    public final String component9() {
        return this.onboardingEntryPoint;
    }

    @Nullable
    public final String component10() {
        return this.tenantIdToCreate;
    }

    @Nullable
    public final String component11() {
        return this.headlessClientId;
    }

    @Nullable
    public final String component12() {
        return this.headlessClientSecret;
    }

    @Nullable
    public final String component13() {
        return this.headlessClientRoles;
    }

    @Nullable
    public final Boolean component14() {
        return this.onboardPixelNew;
    }

    @Nullable
    public final String component15() {
        return this.sessionUUID;
    }

    @NotNull
    public final JWTToken copy(@JsonProperty(value="PIXEL_ID") @Nullable String pixelId, @JsonProperty(value="ACCESS_TOKEN") @Nullable String accessToken, @JsonProperty(value="BUSINESS_ID") @Nullable String businessId, @JsonProperty(value="EVENT_ENRICHMENT_FLAG") @Nullable Boolean eventEnrichment, @JsonProperty(value="API_VERSION") @Nullable String apiVersion, @JsonProperty(value="IS_SIGNALS_GATEWAY_INSTANCE") @Nullable Boolean isSignalsGatewayInstance, @JsonProperty(value="IS_SGW_TERMS_ACCEPTED") @Nullable Boolean isSGWTermsAccepted, @JsonProperty(value="IS_ENABLED_HEALTH_MONITORING") @Nullable Boolean isSystemHealthInfoEnabled, @JsonProperty(value="ENTRY_POINT") @Nullable String onboardingEntryPoint, @JsonProperty(value="TENANT_ID_TO_CREATE") @Nullable String tenantIdToCreate, @JsonProperty(value="HEADLESS_CLIENT_ID") @Nullable String headlessClientId, @JsonProperty(value="HEADLESS_CLIENT_SECRET") @Nullable String headlessClientSecret, @JsonProperty(value="HEADLESS_CLIENT_ROLES") @Nullable String headlessClientRoles, @JsonProperty(value="ONBOARD_PIXEL_NEW") @Nullable Boolean onboardPixelNew, @JsonProperty(value="SESSION_UUID") @Nullable String sessionUUID) {
        return new JWTToken(pixelId, accessToken, businessId, eventEnrichment, apiVersion, isSignalsGatewayInstance, isSGWTermsAccepted, isSystemHealthInfoEnabled, onboardingEntryPoint, tenantIdToCreate, headlessClientId, headlessClientSecret, headlessClientRoles, onboardPixelNew, sessionUUID);
    }

    public static /* synthetic */ JWTToken copy$default(JWTToken jWTToken, String string, String string2, String string3, Boolean bl, String string4, Boolean bl2, Boolean bl3, Boolean bl4, String string5, String string6, String string7, String string8, String string9, Boolean bl5, String string10, int n, Object object) {
        if ((n & 1) != 0) {
            string = jWTToken.pixelId;
        }
        if ((n & 2) != 0) {
            string2 = jWTToken.accessToken;
        }
        if ((n & 4) != 0) {
            string3 = jWTToken.businessId;
        }
        if ((n & 8) != 0) {
            bl = jWTToken.eventEnrichment;
        }
        if ((n & 0x10) != 0) {
            string4 = jWTToken.apiVersion;
        }
        if ((n & 0x20) != 0) {
            bl2 = jWTToken.isSignalsGatewayInstance;
        }
        if ((n & 0x40) != 0) {
            bl3 = jWTToken.isSGWTermsAccepted;
        }
        if ((n & 0x80) != 0) {
            bl4 = jWTToken.isSystemHealthInfoEnabled;
        }
        if ((n & 0x100) != 0) {
            string5 = jWTToken.onboardingEntryPoint;
        }
        if ((n & 0x200) != 0) {
            string6 = jWTToken.tenantIdToCreate;
        }
        if ((n & 0x400) != 0) {
            string7 = jWTToken.headlessClientId;
        }
        if ((n & 0x800) != 0) {
            string8 = jWTToken.headlessClientSecret;
        }
        if ((n & 0x1000) != 0) {
            string9 = jWTToken.headlessClientRoles;
        }
        if ((n & 0x2000) != 0) {
            bl5 = jWTToken.onboardPixelNew;
        }
        if ((n & 0x4000) != 0) {
            string10 = jWTToken.sessionUUID;
        }
        return jWTToken.copy(string, string2, string3, bl, string4, bl2, bl3, bl4, string5, string6, string7, string8, string9, bl5, string10);
    }

    public int hashCode() {
        int result = this.pixelId == null ? 0 : this.pixelId.hashCode();
        result = result * 31 + (this.accessToken == null ? 0 : this.accessToken.hashCode());
        result = result * 31 + (this.businessId == null ? 0 : this.businessId.hashCode());
        result = result * 31 + (this.eventEnrichment == null ? 0 : ((Object)this.eventEnrichment).hashCode());
        result = result * 31 + (this.apiVersion == null ? 0 : this.apiVersion.hashCode());
        result = result * 31 + (this.isSignalsGatewayInstance == null ? 0 : ((Object)this.isSignalsGatewayInstance).hashCode());
        result = result * 31 + (this.isSGWTermsAccepted == null ? 0 : ((Object)this.isSGWTermsAccepted).hashCode());
        result = result * 31 + (this.isSystemHealthInfoEnabled == null ? 0 : ((Object)this.isSystemHealthInfoEnabled).hashCode());
        result = result * 31 + (this.onboardingEntryPoint == null ? 0 : this.onboardingEntryPoint.hashCode());
        result = result * 31 + (this.tenantIdToCreate == null ? 0 : this.tenantIdToCreate.hashCode());
        result = result * 31 + (this.headlessClientId == null ? 0 : this.headlessClientId.hashCode());
        result = result * 31 + (this.headlessClientSecret == null ? 0 : this.headlessClientSecret.hashCode());
        result = result * 31 + (this.headlessClientRoles == null ? 0 : this.headlessClientRoles.hashCode());
        result = result * 31 + (this.onboardPixelNew == null ? 0 : ((Object)this.onboardPixelNew).hashCode());
        result = result * 31 + (this.sessionUUID == null ? 0 : this.sessionUUID.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JWTToken)) {
            return false;
        }
        JWTToken jWTToken = (JWTToken)other;
        if (!Intrinsics.areEqual((Object)this.pixelId, (Object)jWTToken.pixelId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.accessToken, (Object)jWTToken.accessToken)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.businessId, (Object)jWTToken.businessId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventEnrichment, (Object)jWTToken.eventEnrichment)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.apiVersion, (Object)jWTToken.apiVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isSignalsGatewayInstance, (Object)jWTToken.isSignalsGatewayInstance)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isSGWTermsAccepted, (Object)jWTToken.isSGWTermsAccepted)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isSystemHealthInfoEnabled, (Object)jWTToken.isSystemHealthInfoEnabled)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.onboardingEntryPoint, (Object)jWTToken.onboardingEntryPoint)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantIdToCreate, (Object)jWTToken.tenantIdToCreate)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.headlessClientId, (Object)jWTToken.headlessClientId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.headlessClientSecret, (Object)jWTToken.headlessClientSecret)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.headlessClientRoles, (Object)jWTToken.headlessClientRoles)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.onboardPixelNew, (Object)jWTToken.onboardPixelNew)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.sessionUUID, (Object)jWTToken.sessionUUID);
    }
}

