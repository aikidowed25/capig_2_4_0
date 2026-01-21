/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u00b9\u0001\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r\u0012\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\u0016\b\u0003\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\u0013J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\rH\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u0017\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011H\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\u0010\u0010,\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017J\u000b\u0010/\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\rH\u00c6\u0003J\u00c2\u0001\u00103\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0010\b\u0003\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0016\b\u0003\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u00112\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\tH\u00c6\u0001\u00a2\u0006\u0002\u00104J\u0013\u00105\u001a\u00020\u00032\b\u00106\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00107\u001a\u000208H\u00d6\u0001J\t\u00109\u001a\u00020\tH\u00d6\u0001R\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u001c\u0010\u0017R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u001f\u0010\u0017R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b \u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001b\u00a8\u0006:"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/AppDataFields;", "", "advertiserTrackingEnabled", "", "applicationTrackingEnabled", "considerViews", "includeDwellData", "includeVideoData", "installReferrer", "", "installerPackage", "receiptData", "urlSchemes", "", "extendedDeviceInfo", "windowsAttributionId", "aamKeys", "", "campaignIds", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getAamKeys", "()Ljava/util/Map;", "getAdvertiserTrackingEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getApplicationTrackingEnabled", "getCampaignIds", "()Ljava/lang/String;", "getConsiderViews", "getExtendedDeviceInfo", "()Ljava/util/List;", "getIncludeDwellData", "getIncludeVideoData", "getInstallReferrer", "getInstallerPackage", "getReceiptData", "getUrlSchemes", "getWindowsAttributionId", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/AppDataFields;", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.databag.accessor.app-data.jar-java17"})
public final class AppDataFields {
    @Nullable
    private final Boolean advertiserTrackingEnabled;
    @Nullable
    private final Boolean applicationTrackingEnabled;
    @Nullable
    private final Boolean considerViews;
    @Nullable
    private final Boolean includeDwellData;
    @Nullable
    private final Boolean includeVideoData;
    @Nullable
    private final String installReferrer;
    @Nullable
    private final String installerPackage;
    @Nullable
    private final String receiptData;
    @Nullable
    private final List<String> urlSchemes;
    @Nullable
    private final List<String> extendedDeviceInfo;
    @Nullable
    private final String windowsAttributionId;
    @Nullable
    private final Map<String, String> aamKeys;
    @Nullable
    private final String campaignIds;

    public AppDataFields(@JsonProperty(value="advertiser_tracking_enabled") @Nullable Boolean advertiserTrackingEnabled, @JsonProperty(value="application_tracking_enabled") @Nullable Boolean applicationTrackingEnabled, @JsonProperty(value="consider_views") @Nullable Boolean considerViews, @JsonProperty(value="include_dwell_data") @Nullable Boolean includeDwellData, @JsonProperty(value="include_video_data") @Nullable Boolean includeVideoData, @JsonProperty(value="install_referrer") @Nullable String installReferrer, @JsonProperty(value="installer_package") @Nullable String installerPackage, @JsonProperty(value="receipt_data") @Nullable String receiptData, @JsonProperty(value="url_schemes") @Nullable List<String> urlSchemes, @JsonProperty(value="extinfo") @Nullable List<String> extendedDeviceInfo, @JsonProperty(value="windows_attribution_id") @Nullable String windowsAttributionId, @JsonProperty(value="aam_keys") @Nullable Map<String, String> aamKeys, @JsonProperty(value="campaign_ids") @Nullable String campaignIds) {
        this.advertiserTrackingEnabled = advertiserTrackingEnabled;
        this.applicationTrackingEnabled = applicationTrackingEnabled;
        this.considerViews = considerViews;
        this.includeDwellData = includeDwellData;
        this.includeVideoData = includeVideoData;
        this.installReferrer = installReferrer;
        this.installerPackage = installerPackage;
        this.receiptData = receiptData;
        this.urlSchemes = urlSchemes;
        this.extendedDeviceInfo = extendedDeviceInfo;
        this.windowsAttributionId = windowsAttributionId;
        this.aamKeys = aamKeys;
        this.campaignIds = campaignIds;
    }

    public /* synthetic */ AppDataFields(Boolean bl, Boolean bl2, Boolean bl3, Boolean bl4, Boolean bl5, String string, String string2, String string3, List list, List list2, String string4, Map map, String string5, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = null;
        }
        if ((n & 2) != 0) {
            bl2 = null;
        }
        if ((n & 4) != 0) {
            bl3 = null;
        }
        if ((n & 8) != 0) {
            bl4 = null;
        }
        if ((n & 0x10) != 0) {
            bl5 = null;
        }
        if ((n & 0x20) != 0) {
            string = null;
        }
        if ((n & 0x40) != 0) {
            string2 = null;
        }
        if ((n & 0x80) != 0) {
            string3 = null;
        }
        if ((n & 0x100) != 0) {
            list = null;
        }
        if ((n & 0x200) != 0) {
            list2 = null;
        }
        if ((n & 0x400) != 0) {
            string4 = null;
        }
        if ((n & 0x800) != 0) {
            map = null;
        }
        if ((n & 0x1000) != 0) {
            string5 = null;
        }
        this(bl, bl2, bl3, bl4, bl5, string, string2, string3, list, list2, string4, map, string5);
    }

    @Nullable
    public final Boolean getAdvertiserTrackingEnabled() {
        return this.advertiserTrackingEnabled;
    }

    @Nullable
    public final Boolean getApplicationTrackingEnabled() {
        return this.applicationTrackingEnabled;
    }

    @Nullable
    public final Boolean getConsiderViews() {
        return this.considerViews;
    }

    @Nullable
    public final Boolean getIncludeDwellData() {
        return this.includeDwellData;
    }

    @Nullable
    public final Boolean getIncludeVideoData() {
        return this.includeVideoData;
    }

    @Nullable
    public final String getInstallReferrer() {
        return this.installReferrer;
    }

    @Nullable
    public final String getInstallerPackage() {
        return this.installerPackage;
    }

    @Nullable
    public final String getReceiptData() {
        return this.receiptData;
    }

    @Nullable
    public final List<String> getUrlSchemes() {
        return this.urlSchemes;
    }

    @Nullable
    public final List<String> getExtendedDeviceInfo() {
        return this.extendedDeviceInfo;
    }

    @Nullable
    public final String getWindowsAttributionId() {
        return this.windowsAttributionId;
    }

    @Nullable
    public final Map<String, String> getAamKeys() {
        return this.aamKeys;
    }

    @Nullable
    public final String getCampaignIds() {
        return this.campaignIds;
    }

    @Nullable
    public final Boolean component1() {
        return this.advertiserTrackingEnabled;
    }

    @Nullable
    public final Boolean component2() {
        return this.applicationTrackingEnabled;
    }

    @Nullable
    public final Boolean component3() {
        return this.considerViews;
    }

    @Nullable
    public final Boolean component4() {
        return this.includeDwellData;
    }

    @Nullable
    public final Boolean component5() {
        return this.includeVideoData;
    }

    @Nullable
    public final String component6() {
        return this.installReferrer;
    }

    @Nullable
    public final String component7() {
        return this.installerPackage;
    }

    @Nullable
    public final String component8() {
        return this.receiptData;
    }

    @Nullable
    public final List<String> component9() {
        return this.urlSchemes;
    }

    @Nullable
    public final List<String> component10() {
        return this.extendedDeviceInfo;
    }

    @Nullable
    public final String component11() {
        return this.windowsAttributionId;
    }

    @Nullable
    public final Map<String, String> component12() {
        return this.aamKeys;
    }

    @Nullable
    public final String component13() {
        return this.campaignIds;
    }

    @NotNull
    public final AppDataFields copy(@JsonProperty(value="advertiser_tracking_enabled") @Nullable Boolean advertiserTrackingEnabled, @JsonProperty(value="application_tracking_enabled") @Nullable Boolean applicationTrackingEnabled, @JsonProperty(value="consider_views") @Nullable Boolean considerViews, @JsonProperty(value="include_dwell_data") @Nullable Boolean includeDwellData, @JsonProperty(value="include_video_data") @Nullable Boolean includeVideoData, @JsonProperty(value="install_referrer") @Nullable String installReferrer, @JsonProperty(value="installer_package") @Nullable String installerPackage, @JsonProperty(value="receipt_data") @Nullable String receiptData, @JsonProperty(value="url_schemes") @Nullable List<String> urlSchemes, @JsonProperty(value="extinfo") @Nullable List<String> extendedDeviceInfo, @JsonProperty(value="windows_attribution_id") @Nullable String windowsAttributionId, @JsonProperty(value="aam_keys") @Nullable Map<String, String> aamKeys, @JsonProperty(value="campaign_ids") @Nullable String campaignIds) {
        return new AppDataFields(advertiserTrackingEnabled, applicationTrackingEnabled, considerViews, includeDwellData, includeVideoData, installReferrer, installerPackage, receiptData, urlSchemes, extendedDeviceInfo, windowsAttributionId, aamKeys, campaignIds);
    }

    public static /* synthetic */ AppDataFields copy$default(AppDataFields appDataFields, Boolean bl, Boolean bl2, Boolean bl3, Boolean bl4, Boolean bl5, String string, String string2, String string3, List list, List list2, String string4, Map map, String string5, int n, Object object) {
        if ((n & 1) != 0) {
            bl = appDataFields.advertiserTrackingEnabled;
        }
        if ((n & 2) != 0) {
            bl2 = appDataFields.applicationTrackingEnabled;
        }
        if ((n & 4) != 0) {
            bl3 = appDataFields.considerViews;
        }
        if ((n & 8) != 0) {
            bl4 = appDataFields.includeDwellData;
        }
        if ((n & 0x10) != 0) {
            bl5 = appDataFields.includeVideoData;
        }
        if ((n & 0x20) != 0) {
            string = appDataFields.installReferrer;
        }
        if ((n & 0x40) != 0) {
            string2 = appDataFields.installerPackage;
        }
        if ((n & 0x80) != 0) {
            string3 = appDataFields.receiptData;
        }
        if ((n & 0x100) != 0) {
            list = appDataFields.urlSchemes;
        }
        if ((n & 0x200) != 0) {
            list2 = appDataFields.extendedDeviceInfo;
        }
        if ((n & 0x400) != 0) {
            string4 = appDataFields.windowsAttributionId;
        }
        if ((n & 0x800) != 0) {
            map = appDataFields.aamKeys;
        }
        if ((n & 0x1000) != 0) {
            string5 = appDataFields.campaignIds;
        }
        return appDataFields.copy(bl, bl2, bl3, bl4, bl5, string, string2, string3, list, list2, string4, map, string5);
    }

    @NotNull
    public String toString() {
        return "AppDataFields(advertiserTrackingEnabled=" + this.advertiserTrackingEnabled + ", applicationTrackingEnabled=" + this.applicationTrackingEnabled + ", considerViews=" + this.considerViews + ", includeDwellData=" + this.includeDwellData + ", includeVideoData=" + this.includeVideoData + ", installReferrer=" + this.installReferrer + ", installerPackage=" + this.installerPackage + ", receiptData=" + this.receiptData + ", urlSchemes=" + this.urlSchemes + ", extendedDeviceInfo=" + this.extendedDeviceInfo + ", windowsAttributionId=" + this.windowsAttributionId + ", aamKeys=" + this.aamKeys + ", campaignIds=" + this.campaignIds + ")";
    }

    public int hashCode() {
        int result = this.advertiserTrackingEnabled == null ? 0 : ((Object)this.advertiserTrackingEnabled).hashCode();
        result = result * 31 + (this.applicationTrackingEnabled == null ? 0 : ((Object)this.applicationTrackingEnabled).hashCode());
        result = result * 31 + (this.considerViews == null ? 0 : ((Object)this.considerViews).hashCode());
        result = result * 31 + (this.includeDwellData == null ? 0 : ((Object)this.includeDwellData).hashCode());
        result = result * 31 + (this.includeVideoData == null ? 0 : ((Object)this.includeVideoData).hashCode());
        result = result * 31 + (this.installReferrer == null ? 0 : this.installReferrer.hashCode());
        result = result * 31 + (this.installerPackage == null ? 0 : this.installerPackage.hashCode());
        result = result * 31 + (this.receiptData == null ? 0 : this.receiptData.hashCode());
        result = result * 31 + (this.urlSchemes == null ? 0 : ((Object)this.urlSchemes).hashCode());
        result = result * 31 + (this.extendedDeviceInfo == null ? 0 : ((Object)this.extendedDeviceInfo).hashCode());
        result = result * 31 + (this.windowsAttributionId == null ? 0 : this.windowsAttributionId.hashCode());
        result = result * 31 + (this.aamKeys == null ? 0 : ((Object)this.aamKeys).hashCode());
        result = result * 31 + (this.campaignIds == null ? 0 : this.campaignIds.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppDataFields)) {
            return false;
        }
        AppDataFields appDataFields = (AppDataFields)other;
        if (!Intrinsics.areEqual((Object)this.advertiserTrackingEnabled, (Object)appDataFields.advertiserTrackingEnabled)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.applicationTrackingEnabled, (Object)appDataFields.applicationTrackingEnabled)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.considerViews, (Object)appDataFields.considerViews)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.includeDwellData, (Object)appDataFields.includeDwellData)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.includeVideoData, (Object)appDataFields.includeVideoData)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.installReferrer, (Object)appDataFields.installReferrer)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.installerPackage, (Object)appDataFields.installerPackage)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.receiptData, (Object)appDataFields.receiptData)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.urlSchemes, appDataFields.urlSchemes)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.extendedDeviceInfo, appDataFields.extendedDeviceInfo)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.windowsAttributionId, (Object)appDataFields.windowsAttributionId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.aamKeys, appDataFields.aamKeys)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.campaignIds, (Object)appDataFields.campaignIds);
    }

    public AppDataFields() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }
}

