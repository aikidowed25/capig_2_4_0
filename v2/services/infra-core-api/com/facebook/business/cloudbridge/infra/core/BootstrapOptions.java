/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="Tested and covered in root")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b.\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u00b1\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\u0019J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\t\u00100\u001a\u00020\u0003H\u00c6\u0003J\t\u00101\u001a\u00020\u0003H\u00c6\u0003J\t\u00102\u001a\u00020\u0007H\u00c6\u0003J\t\u00103\u001a\u00020\u0003H\u00c6\u0003J\t\u00104\u001a\u00020\u0007H\u00c6\u0003J\t\u00105\u001a\u00020\u0003H\u00c6\u0003J\t\u00106\u001a\u00020\u0003H\u00c6\u0003J\t\u00107\u001a\u00020\u0003H\u00c6\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017H\u00c6\u0003J\t\u00109\u001a\u00020\u0007H\u00c6\u0003J\u0015\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\t\u0010;\u001a\u00020\u0007H\u00c6\u0003J\t\u0010<\u001a\u00020\u0003H\u00c6\u0003J\t\u0010=\u001a\u00020\u0007H\u00c6\u0003J\t\u0010>\u001a\u00020\u0007H\u00c6\u0003J\t\u0010?\u001a\u00020\u0003H\u00c6\u0003J\t\u0010@\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00db\u0001\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010C\u001a\u00020\u00072\b\u0010D\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010E\u001a\u00020FH\u00d6\u0001J\t\u0010G\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\t\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\n\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0011\u0010\u0014\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0015\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u001bR\u0011\u0010\f\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0011\u0010\u0018\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0011\u0010\u0012\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001d\u00a8\u0006H"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/BootstrapOptions;", "", "businessId", "", "datasetIdToToken", "", "skipPixelSetup", "", "apiVersion", "activeTelemetryEnabled", "eventEnrichment", "onboardEntryPoint", "isSignalsGatewayInstance", "cognitoUserPoolId", "cognitoAdminAppClientId", "bootstrapInformation", "isSGWTermsAccepted", "schedulerApiKey", "schedulerEnabled", "tenantIdToCreate", "headlessClientId", "headlessClientSecret", "headlessClientRoles", "", "onboardPixelNew", "(Ljava/lang/String;Ljava/util/Map;ZLjava/lang/String;ZZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getActiveTelemetryEnabled", "()Z", "getApiVersion", "()Ljava/lang/String;", "getBootstrapInformation", "getBusinessId", "getCognitoAdminAppClientId", "getCognitoUserPoolId", "getDatasetIdToToken", "()Ljava/util/Map;", "getEventEnrichment", "getHeadlessClientId", "getHeadlessClientRoles", "()Ljava/util/List;", "getHeadlessClientSecret", "getOnboardEntryPoint", "getOnboardPixelNew", "getSchedulerApiKey", "getSchedulerEnabled", "getSkipPixelSetup", "getTenantIdToCreate", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public final class BootstrapOptions {
    @NotNull
    private final String businessId;
    @NotNull
    private final Map<String, String> datasetIdToToken;
    private final boolean skipPixelSetup;
    @NotNull
    private final String apiVersion;
    private final boolean activeTelemetryEnabled;
    private final boolean eventEnrichment;
    @NotNull
    private final String onboardEntryPoint;
    private final boolean isSignalsGatewayInstance;
    @Nullable
    private final String cognitoUserPoolId;
    @NotNull
    private final String cognitoAdminAppClientId;
    @NotNull
    private final String bootstrapInformation;
    private final boolean isSGWTermsAccepted;
    @NotNull
    private final String schedulerApiKey;
    private final boolean schedulerEnabled;
    @NotNull
    private final String tenantIdToCreate;
    @NotNull
    private final String headlessClientId;
    @NotNull
    private final String headlessClientSecret;
    @NotNull
    private final List<String> headlessClientRoles;
    private final boolean onboardPixelNew;

    public BootstrapOptions(@NotNull String businessId, @NotNull Map<String, String> datasetIdToToken, boolean skipPixelSetup, @NotNull String apiVersion, boolean activeTelemetryEnabled, boolean eventEnrichment, @NotNull String onboardEntryPoint, boolean isSignalsGatewayInstance, @Nullable String cognitoUserPoolId, @NotNull String cognitoAdminAppClientId, @NotNull String bootstrapInformation, boolean isSGWTermsAccepted, @NotNull String schedulerApiKey, boolean schedulerEnabled, @NotNull String tenantIdToCreate, @NotNull String headlessClientId, @NotNull String headlessClientSecret, @NotNull List<String> headlessClientRoles, boolean onboardPixelNew) {
        Intrinsics.checkNotNullParameter((Object)businessId, (String)"businessId");
        Intrinsics.checkNotNullParameter(datasetIdToToken, (String)"datasetIdToToken");
        Intrinsics.checkNotNullParameter((Object)apiVersion, (String)"apiVersion");
        Intrinsics.checkNotNullParameter((Object)onboardEntryPoint, (String)"onboardEntryPoint");
        Intrinsics.checkNotNullParameter((Object)cognitoAdminAppClientId, (String)"cognitoAdminAppClientId");
        Intrinsics.checkNotNullParameter((Object)bootstrapInformation, (String)"bootstrapInformation");
        Intrinsics.checkNotNullParameter((Object)schedulerApiKey, (String)"schedulerApiKey");
        Intrinsics.checkNotNullParameter((Object)tenantIdToCreate, (String)"tenantIdToCreate");
        Intrinsics.checkNotNullParameter((Object)headlessClientId, (String)"headlessClientId");
        Intrinsics.checkNotNullParameter((Object)headlessClientSecret, (String)"headlessClientSecret");
        Intrinsics.checkNotNullParameter(headlessClientRoles, (String)"headlessClientRoles");
        this.businessId = businessId;
        this.datasetIdToToken = datasetIdToToken;
        this.skipPixelSetup = skipPixelSetup;
        this.apiVersion = apiVersion;
        this.activeTelemetryEnabled = activeTelemetryEnabled;
        this.eventEnrichment = eventEnrichment;
        this.onboardEntryPoint = onboardEntryPoint;
        this.isSignalsGatewayInstance = isSignalsGatewayInstance;
        this.cognitoUserPoolId = cognitoUserPoolId;
        this.cognitoAdminAppClientId = cognitoAdminAppClientId;
        this.bootstrapInformation = bootstrapInformation;
        this.isSGWTermsAccepted = isSGWTermsAccepted;
        this.schedulerApiKey = schedulerApiKey;
        this.schedulerEnabled = schedulerEnabled;
        this.tenantIdToCreate = tenantIdToCreate;
        this.headlessClientId = headlessClientId;
        this.headlessClientSecret = headlessClientSecret;
        this.headlessClientRoles = headlessClientRoles;
        this.onboardPixelNew = onboardPixelNew;
    }

    @NotNull
    public final String getBusinessId() {
        return this.businessId;
    }

    @NotNull
    public final Map<String, String> getDatasetIdToToken() {
        return this.datasetIdToToken;
    }

    public final boolean getSkipPixelSetup() {
        return this.skipPixelSetup;
    }

    @NotNull
    public final String getApiVersion() {
        return this.apiVersion;
    }

    public final boolean getActiveTelemetryEnabled() {
        return this.activeTelemetryEnabled;
    }

    public final boolean getEventEnrichment() {
        return this.eventEnrichment;
    }

    @NotNull
    public final String getOnboardEntryPoint() {
        return this.onboardEntryPoint;
    }

    public final boolean isSignalsGatewayInstance() {
        return this.isSignalsGatewayInstance;
    }

    @Nullable
    public final String getCognitoUserPoolId() {
        return this.cognitoUserPoolId;
    }

    @NotNull
    public final String getCognitoAdminAppClientId() {
        return this.cognitoAdminAppClientId;
    }

    @NotNull
    public final String getBootstrapInformation() {
        return this.bootstrapInformation;
    }

    public final boolean isSGWTermsAccepted() {
        return this.isSGWTermsAccepted;
    }

    @NotNull
    public final String getSchedulerApiKey() {
        return this.schedulerApiKey;
    }

    public final boolean getSchedulerEnabled() {
        return this.schedulerEnabled;
    }

    @NotNull
    public final String getTenantIdToCreate() {
        return this.tenantIdToCreate;
    }

    @NotNull
    public final String getHeadlessClientId() {
        return this.headlessClientId;
    }

    @NotNull
    public final String getHeadlessClientSecret() {
        return this.headlessClientSecret;
    }

    @NotNull
    public final List<String> getHeadlessClientRoles() {
        return this.headlessClientRoles;
    }

    public final boolean getOnboardPixelNew() {
        return this.onboardPixelNew;
    }

    @NotNull
    public final String component1() {
        return this.businessId;
    }

    @NotNull
    public final Map<String, String> component2() {
        return this.datasetIdToToken;
    }

    public final boolean component3() {
        return this.skipPixelSetup;
    }

    @NotNull
    public final String component4() {
        return this.apiVersion;
    }

    public final boolean component5() {
        return this.activeTelemetryEnabled;
    }

    public final boolean component6() {
        return this.eventEnrichment;
    }

    @NotNull
    public final String component7() {
        return this.onboardEntryPoint;
    }

    public final boolean component8() {
        return this.isSignalsGatewayInstance;
    }

    @Nullable
    public final String component9() {
        return this.cognitoUserPoolId;
    }

    @NotNull
    public final String component10() {
        return this.cognitoAdminAppClientId;
    }

    @NotNull
    public final String component11() {
        return this.bootstrapInformation;
    }

    public final boolean component12() {
        return this.isSGWTermsAccepted;
    }

    @NotNull
    public final String component13() {
        return this.schedulerApiKey;
    }

    public final boolean component14() {
        return this.schedulerEnabled;
    }

    @NotNull
    public final String component15() {
        return this.tenantIdToCreate;
    }

    @NotNull
    public final String component16() {
        return this.headlessClientId;
    }

    @NotNull
    public final String component17() {
        return this.headlessClientSecret;
    }

    @NotNull
    public final List<String> component18() {
        return this.headlessClientRoles;
    }

    public final boolean component19() {
        return this.onboardPixelNew;
    }

    @NotNull
    public final BootstrapOptions copy(@NotNull String businessId, @NotNull Map<String, String> datasetIdToToken, boolean skipPixelSetup, @NotNull String apiVersion, boolean activeTelemetryEnabled, boolean eventEnrichment, @NotNull String onboardEntryPoint, boolean isSignalsGatewayInstance, @Nullable String cognitoUserPoolId, @NotNull String cognitoAdminAppClientId, @NotNull String bootstrapInformation, boolean isSGWTermsAccepted, @NotNull String schedulerApiKey, boolean schedulerEnabled, @NotNull String tenantIdToCreate, @NotNull String headlessClientId, @NotNull String headlessClientSecret, @NotNull List<String> headlessClientRoles, boolean onboardPixelNew) {
        Intrinsics.checkNotNullParameter((Object)businessId, (String)"businessId");
        Intrinsics.checkNotNullParameter(datasetIdToToken, (String)"datasetIdToToken");
        Intrinsics.checkNotNullParameter((Object)apiVersion, (String)"apiVersion");
        Intrinsics.checkNotNullParameter((Object)onboardEntryPoint, (String)"onboardEntryPoint");
        Intrinsics.checkNotNullParameter((Object)cognitoAdminAppClientId, (String)"cognitoAdminAppClientId");
        Intrinsics.checkNotNullParameter((Object)bootstrapInformation, (String)"bootstrapInformation");
        Intrinsics.checkNotNullParameter((Object)schedulerApiKey, (String)"schedulerApiKey");
        Intrinsics.checkNotNullParameter((Object)tenantIdToCreate, (String)"tenantIdToCreate");
        Intrinsics.checkNotNullParameter((Object)headlessClientId, (String)"headlessClientId");
        Intrinsics.checkNotNullParameter((Object)headlessClientSecret, (String)"headlessClientSecret");
        Intrinsics.checkNotNullParameter(headlessClientRoles, (String)"headlessClientRoles");
        return new BootstrapOptions(businessId, datasetIdToToken, skipPixelSetup, apiVersion, activeTelemetryEnabled, eventEnrichment, onboardEntryPoint, isSignalsGatewayInstance, cognitoUserPoolId, cognitoAdminAppClientId, bootstrapInformation, isSGWTermsAccepted, schedulerApiKey, schedulerEnabled, tenantIdToCreate, headlessClientId, headlessClientSecret, headlessClientRoles, onboardPixelNew);
    }

    public static /* synthetic */ BootstrapOptions copy$default(BootstrapOptions bootstrapOptions, String string, Map map, boolean bl, String string2, boolean bl2, boolean bl3, String string3, boolean bl4, String string4, String string5, String string6, boolean bl5, String string7, boolean bl6, String string8, String string9, String string10, List list, boolean bl7, int n, Object object) {
        if ((n & 1) != 0) {
            string = bootstrapOptions.businessId;
        }
        if ((n & 2) != 0) {
            map = bootstrapOptions.datasetIdToToken;
        }
        if ((n & 4) != 0) {
            bl = bootstrapOptions.skipPixelSetup;
        }
        if ((n & 8) != 0) {
            string2 = bootstrapOptions.apiVersion;
        }
        if ((n & 0x10) != 0) {
            bl2 = bootstrapOptions.activeTelemetryEnabled;
        }
        if ((n & 0x20) != 0) {
            bl3 = bootstrapOptions.eventEnrichment;
        }
        if ((n & 0x40) != 0) {
            string3 = bootstrapOptions.onboardEntryPoint;
        }
        if ((n & 0x80) != 0) {
            bl4 = bootstrapOptions.isSignalsGatewayInstance;
        }
        if ((n & 0x100) != 0) {
            string4 = bootstrapOptions.cognitoUserPoolId;
        }
        if ((n & 0x200) != 0) {
            string5 = bootstrapOptions.cognitoAdminAppClientId;
        }
        if ((n & 0x400) != 0) {
            string6 = bootstrapOptions.bootstrapInformation;
        }
        if ((n & 0x800) != 0) {
            bl5 = bootstrapOptions.isSGWTermsAccepted;
        }
        if ((n & 0x1000) != 0) {
            string7 = bootstrapOptions.schedulerApiKey;
        }
        if ((n & 0x2000) != 0) {
            bl6 = bootstrapOptions.schedulerEnabled;
        }
        if ((n & 0x4000) != 0) {
            string8 = bootstrapOptions.tenantIdToCreate;
        }
        if ((n & 0x8000) != 0) {
            string9 = bootstrapOptions.headlessClientId;
        }
        if ((n & 0x10000) != 0) {
            string10 = bootstrapOptions.headlessClientSecret;
        }
        if ((n & 0x20000) != 0) {
            list = bootstrapOptions.headlessClientRoles;
        }
        if ((n & 0x40000) != 0) {
            bl7 = bootstrapOptions.onboardPixelNew;
        }
        return bootstrapOptions.copy(string, map, bl, string2, bl2, bl3, string3, bl4, string4, string5, string6, bl5, string7, bl6, string8, string9, string10, list, bl7);
    }

    @NotNull
    public String toString() {
        return "BootstrapOptions(businessId=" + this.businessId + ", datasetIdToToken=" + this.datasetIdToToken + ", skipPixelSetup=" + this.skipPixelSetup + ", apiVersion=" + this.apiVersion + ", activeTelemetryEnabled=" + this.activeTelemetryEnabled + ", eventEnrichment=" + this.eventEnrichment + ", onboardEntryPoint=" + this.onboardEntryPoint + ", isSignalsGatewayInstance=" + this.isSignalsGatewayInstance + ", cognitoUserPoolId=" + this.cognitoUserPoolId + ", cognitoAdminAppClientId=" + this.cognitoAdminAppClientId + ", bootstrapInformation=" + this.bootstrapInformation + ", isSGWTermsAccepted=" + this.isSGWTermsAccepted + ", schedulerApiKey=" + this.schedulerApiKey + ", schedulerEnabled=" + this.schedulerEnabled + ", tenantIdToCreate=" + this.tenantIdToCreate + ", headlessClientId=" + this.headlessClientId + ", headlessClientSecret=" + this.headlessClientSecret + ", headlessClientRoles=" + this.headlessClientRoles + ", onboardPixelNew=" + this.onboardPixelNew + ")";
    }

    public int hashCode() {
        int result = this.businessId.hashCode();
        result = result * 31 + ((Object)this.datasetIdToToken).hashCode();
        result = result * 31 + Boolean.hashCode(this.skipPixelSetup);
        result = result * 31 + this.apiVersion.hashCode();
        result = result * 31 + Boolean.hashCode(this.activeTelemetryEnabled);
        result = result * 31 + Boolean.hashCode(this.eventEnrichment);
        result = result * 31 + this.onboardEntryPoint.hashCode();
        result = result * 31 + Boolean.hashCode(this.isSignalsGatewayInstance);
        result = result * 31 + (this.cognitoUserPoolId == null ? 0 : this.cognitoUserPoolId.hashCode());
        result = result * 31 + this.cognitoAdminAppClientId.hashCode();
        result = result * 31 + this.bootstrapInformation.hashCode();
        result = result * 31 + Boolean.hashCode(this.isSGWTermsAccepted);
        result = result * 31 + this.schedulerApiKey.hashCode();
        result = result * 31 + Boolean.hashCode(this.schedulerEnabled);
        result = result * 31 + this.tenantIdToCreate.hashCode();
        result = result * 31 + this.headlessClientId.hashCode();
        result = result * 31 + this.headlessClientSecret.hashCode();
        result = result * 31 + ((Object)this.headlessClientRoles).hashCode();
        result = result * 31 + Boolean.hashCode(this.onboardPixelNew);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BootstrapOptions)) {
            return false;
        }
        BootstrapOptions bootstrapOptions = (BootstrapOptions)other;
        if (!Intrinsics.areEqual((Object)this.businessId, (Object)bootstrapOptions.businessId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.datasetIdToToken, bootstrapOptions.datasetIdToToken)) {
            return false;
        }
        if (this.skipPixelSetup != bootstrapOptions.skipPixelSetup) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.apiVersion, (Object)bootstrapOptions.apiVersion)) {
            return false;
        }
        if (this.activeTelemetryEnabled != bootstrapOptions.activeTelemetryEnabled) {
            return false;
        }
        if (this.eventEnrichment != bootstrapOptions.eventEnrichment) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.onboardEntryPoint, (Object)bootstrapOptions.onboardEntryPoint)) {
            return false;
        }
        if (this.isSignalsGatewayInstance != bootstrapOptions.isSignalsGatewayInstance) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cognitoUserPoolId, (Object)bootstrapOptions.cognitoUserPoolId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.cognitoAdminAppClientId, (Object)bootstrapOptions.cognitoAdminAppClientId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.bootstrapInformation, (Object)bootstrapOptions.bootstrapInformation)) {
            return false;
        }
        if (this.isSGWTermsAccepted != bootstrapOptions.isSGWTermsAccepted) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.schedulerApiKey, (Object)bootstrapOptions.schedulerApiKey)) {
            return false;
        }
        if (this.schedulerEnabled != bootstrapOptions.schedulerEnabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantIdToCreate, (Object)bootstrapOptions.tenantIdToCreate)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.headlessClientId, (Object)bootstrapOptions.headlessClientId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.headlessClientSecret, (Object)bootstrapOptions.headlessClientSecret)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.headlessClientRoles, bootstrapOptions.headlessClientRoles)) {
            return false;
        }
        return this.onboardPixelNew == bootstrapOptions.onboardPixelNew;
    }
}

