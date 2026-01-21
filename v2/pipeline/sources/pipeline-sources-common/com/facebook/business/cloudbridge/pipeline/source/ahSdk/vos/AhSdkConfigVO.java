/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos;

import com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigBaseVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b0\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u00a7\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0015\u001a\u00020\u0004\u0012\u0006\u0010\u0016\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0017J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0004H\u00c6\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0006H\u00c6\u0003J\t\u0010-\u001a\u00020\u0006H\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\t\u0010/\u001a\u00020\u0004H\u00c6\u0003J\t\u00100\u001a\u00020\u0004H\u00c6\u0003J\t\u00101\u001a\u00020\u0006H\u00c6\u0003J\t\u00102\u001a\u00020\u0006H\u00c6\u0003J\t\u00103\u001a\u00020\u0006H\u00c6\u0003J\t\u00104\u001a\u00020\u0006H\u00c6\u0003J\t\u00105\u001a\u00020\u000bH\u00c6\u0003J\t\u00106\u001a\u00020\u0006H\u00c6\u0003J\t\u00107\u001a\u00020\u0004H\u00c6\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u00cd\u0001\u00109\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00042\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00042\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010:\u001a\u00020\u00062\b\u0010;\u001a\u0004\u0018\u00010<H\u00d6\u0003J\t\u0010=\u001a\u00020\u000bH\u00d6\u0001J\t\u0010>\u001a\u00020\u0004H\u00d6\u0001R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0015\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0014\u0010\r\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0014\u0010\b\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010 R\u0014\u0010\u0007\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010 R\u001a\u0010\u0013\u001a\u00020\u0006X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010 \"\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010 R\u0014\u0010\u0012\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010 R\u0014\u0010\f\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010 R\u0014\u0010\t\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010 R\u0011\u0010\u0016\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0014\u0010\u0010\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010'\u00a8\u0006?"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/vos/AhSdkConfigVO;", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/vos/AhSdkConfigBaseVO;", "aamConfigRules", "", "", "isAutoLogEnabled", "", "isAppLinkAutoSetupEnabled", "isAdvertiserIdCollectionEnabled", "isSkAdNetworkReportingEnabled", "sessionTimeoutInterval", "", "isInAppPurchaseLoggingEnabled", "inAppPurchaseLoggingSharedSecret", "appLinkParams", "blocklistEvents", "selectedIndustry", "selectedEvents", "isContactDataHashEnabled", "isApplePayPurchaseLoggingEnabled", "detectedSdkVersion", "id", "name", "(Ljava/util/List;ZZZZIZLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAamConfigRules", "()Ljava/util/List;", "getAppLinkParams", "getBlocklistEvents", "getDetectedSdkVersion", "()Ljava/lang/String;", "getId", "getInAppPurchaseLoggingSharedSecret", "()Ljava/lang/Boolean;", "setApplePayPurchaseLoggingEnabled", "(Z)V", "getName", "getSelectedEvents", "getSelectedIndustry", "getSessionTimeoutInterval", "()Ljava/lang/Integer;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "toString", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class AhSdkConfigVO
implements AhSdkConfigBaseVO {
    @NotNull
    private final List<String> aamConfigRules;
    private final boolean isAutoLogEnabled;
    private final boolean isAppLinkAutoSetupEnabled;
    private final boolean isAdvertiserIdCollectionEnabled;
    private final boolean isSkAdNetworkReportingEnabled;
    private final int sessionTimeoutInterval;
    private final boolean isInAppPurchaseLoggingEnabled;
    @NotNull
    private final String inAppPurchaseLoggingSharedSecret;
    @NotNull
    private final List<String> appLinkParams;
    @NotNull
    private final List<String> blocklistEvents;
    @NotNull
    private final String selectedIndustry;
    @NotNull
    private final List<String> selectedEvents;
    private final boolean isContactDataHashEnabled;
    private boolean isApplePayPurchaseLoggingEnabled;
    @Nullable
    private final String detectedSdkVersion;
    @NotNull
    private final String id;
    @NotNull
    private final String name;

    public AhSdkConfigVO(@NotNull List<String> aamConfigRules, boolean isAutoLogEnabled, boolean isAppLinkAutoSetupEnabled, boolean isAdvertiserIdCollectionEnabled, boolean isSkAdNetworkReportingEnabled, int sessionTimeoutInterval, boolean isInAppPurchaseLoggingEnabled, @NotNull String inAppPurchaseLoggingSharedSecret, @NotNull List<String> appLinkParams, @NotNull List<String> blocklistEvents, @NotNull String selectedIndustry, @NotNull List<String> selectedEvents, boolean isContactDataHashEnabled, boolean isApplePayPurchaseLoggingEnabled, @Nullable String detectedSdkVersion, @NotNull String id, @NotNull String name) {
        Intrinsics.checkNotNullParameter(aamConfigRules, (String)"aamConfigRules");
        Intrinsics.checkNotNullParameter((Object)inAppPurchaseLoggingSharedSecret, (String)"inAppPurchaseLoggingSharedSecret");
        Intrinsics.checkNotNullParameter(appLinkParams, (String)"appLinkParams");
        Intrinsics.checkNotNullParameter(blocklistEvents, (String)"blocklistEvents");
        Intrinsics.checkNotNullParameter((Object)selectedIndustry, (String)"selectedIndustry");
        Intrinsics.checkNotNullParameter(selectedEvents, (String)"selectedEvents");
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        this.aamConfigRules = aamConfigRules;
        this.isAutoLogEnabled = isAutoLogEnabled;
        this.isAppLinkAutoSetupEnabled = isAppLinkAutoSetupEnabled;
        this.isAdvertiserIdCollectionEnabled = isAdvertiserIdCollectionEnabled;
        this.isSkAdNetworkReportingEnabled = isSkAdNetworkReportingEnabled;
        this.sessionTimeoutInterval = sessionTimeoutInterval;
        this.isInAppPurchaseLoggingEnabled = isInAppPurchaseLoggingEnabled;
        this.inAppPurchaseLoggingSharedSecret = inAppPurchaseLoggingSharedSecret;
        this.appLinkParams = appLinkParams;
        this.blocklistEvents = blocklistEvents;
        this.selectedIndustry = selectedIndustry;
        this.selectedEvents = selectedEvents;
        this.isContactDataHashEnabled = isContactDataHashEnabled;
        this.isApplePayPurchaseLoggingEnabled = isApplePayPurchaseLoggingEnabled;
        this.detectedSdkVersion = detectedSdkVersion;
        this.id = id;
        this.name = name;
    }

    @Override
    @NotNull
    public List<String> getAamConfigRules() {
        return this.aamConfigRules;
    }

    @Override
    @NotNull
    public Boolean isAutoLogEnabled() {
        return this.isAutoLogEnabled;
    }

    @Override
    @NotNull
    public Boolean isAppLinkAutoSetupEnabled() {
        return this.isAppLinkAutoSetupEnabled;
    }

    @Override
    @NotNull
    public Boolean isAdvertiserIdCollectionEnabled() {
        return this.isAdvertiserIdCollectionEnabled;
    }

    @Override
    @NotNull
    public Boolean isSkAdNetworkReportingEnabled() {
        return this.isSkAdNetworkReportingEnabled;
    }

    @Override
    @NotNull
    public Integer getSessionTimeoutInterval() {
        return this.sessionTimeoutInterval;
    }

    @Override
    @NotNull
    public Boolean isInAppPurchaseLoggingEnabled() {
        return this.isInAppPurchaseLoggingEnabled;
    }

    @Override
    @NotNull
    public String getInAppPurchaseLoggingSharedSecret() {
        return this.inAppPurchaseLoggingSharedSecret;
    }

    @Override
    @NotNull
    public List<String> getAppLinkParams() {
        return this.appLinkParams;
    }

    @Override
    @NotNull
    public List<String> getBlocklistEvents() {
        return this.blocklistEvents;
    }

    @Override
    @NotNull
    public String getSelectedIndustry() {
        return this.selectedIndustry;
    }

    @Override
    @NotNull
    public List<String> getSelectedEvents() {
        return this.selectedEvents;
    }

    @Override
    @NotNull
    public Boolean isContactDataHashEnabled() {
        return this.isContactDataHashEnabled;
    }

    @Override
    @NotNull
    public Boolean isApplePayPurchaseLoggingEnabled() {
        return this.isApplePayPurchaseLoggingEnabled;
    }

    public void setApplePayPurchaseLoggingEnabled(boolean bl) {
        this.isApplePayPurchaseLoggingEnabled = bl;
    }

    @Nullable
    public final String getDetectedSdkVersion() {
        return this.detectedSdkVersion;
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
    public final List<String> component1() {
        return this.aamConfigRules;
    }

    public final boolean component2() {
        return this.isAutoLogEnabled;
    }

    public final boolean component3() {
        return this.isAppLinkAutoSetupEnabled;
    }

    public final boolean component4() {
        return this.isAdvertiserIdCollectionEnabled;
    }

    public final boolean component5() {
        return this.isSkAdNetworkReportingEnabled;
    }

    public final int component6() {
        return this.sessionTimeoutInterval;
    }

    public final boolean component7() {
        return this.isInAppPurchaseLoggingEnabled;
    }

    @NotNull
    public final String component8() {
        return this.inAppPurchaseLoggingSharedSecret;
    }

    @NotNull
    public final List<String> component9() {
        return this.appLinkParams;
    }

    @NotNull
    public final List<String> component10() {
        return this.blocklistEvents;
    }

    @NotNull
    public final String component11() {
        return this.selectedIndustry;
    }

    @NotNull
    public final List<String> component12() {
        return this.selectedEvents;
    }

    public final boolean component13() {
        return this.isContactDataHashEnabled;
    }

    public final boolean component14() {
        return this.isApplePayPurchaseLoggingEnabled;
    }

    @Nullable
    public final String component15() {
        return this.detectedSdkVersion;
    }

    @NotNull
    public final String component16() {
        return this.id;
    }

    @NotNull
    public final String component17() {
        return this.name;
    }

    @NotNull
    public final AhSdkConfigVO copy(@NotNull List<String> aamConfigRules, boolean isAutoLogEnabled, boolean isAppLinkAutoSetupEnabled, boolean isAdvertiserIdCollectionEnabled, boolean isSkAdNetworkReportingEnabled, int sessionTimeoutInterval, boolean isInAppPurchaseLoggingEnabled, @NotNull String inAppPurchaseLoggingSharedSecret, @NotNull List<String> appLinkParams, @NotNull List<String> blocklistEvents, @NotNull String selectedIndustry, @NotNull List<String> selectedEvents, boolean isContactDataHashEnabled, boolean isApplePayPurchaseLoggingEnabled, @Nullable String detectedSdkVersion, @NotNull String id, @NotNull String name) {
        Intrinsics.checkNotNullParameter(aamConfigRules, (String)"aamConfigRules");
        Intrinsics.checkNotNullParameter((Object)inAppPurchaseLoggingSharedSecret, (String)"inAppPurchaseLoggingSharedSecret");
        Intrinsics.checkNotNullParameter(appLinkParams, (String)"appLinkParams");
        Intrinsics.checkNotNullParameter(blocklistEvents, (String)"blocklistEvents");
        Intrinsics.checkNotNullParameter((Object)selectedIndustry, (String)"selectedIndustry");
        Intrinsics.checkNotNullParameter(selectedEvents, (String)"selectedEvents");
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        return new AhSdkConfigVO(aamConfigRules, isAutoLogEnabled, isAppLinkAutoSetupEnabled, isAdvertiserIdCollectionEnabled, isSkAdNetworkReportingEnabled, sessionTimeoutInterval, isInAppPurchaseLoggingEnabled, inAppPurchaseLoggingSharedSecret, appLinkParams, blocklistEvents, selectedIndustry, selectedEvents, isContactDataHashEnabled, isApplePayPurchaseLoggingEnabled, detectedSdkVersion, id, name);
    }

    public static /* synthetic */ AhSdkConfigVO copy$default(AhSdkConfigVO ahSdkConfigVO, List list, boolean bl, boolean bl2, boolean bl3, boolean bl4, int n, boolean bl5, String string, List list2, List list3, String string2, List list4, boolean bl6, boolean bl7, String string3, String string4, String string5, int n2, Object object) {
        if ((n2 & 1) != 0) {
            list = ahSdkConfigVO.aamConfigRules;
        }
        if ((n2 & 2) != 0) {
            bl = ahSdkConfigVO.isAutoLogEnabled;
        }
        if ((n2 & 4) != 0) {
            bl2 = ahSdkConfigVO.isAppLinkAutoSetupEnabled;
        }
        if ((n2 & 8) != 0) {
            bl3 = ahSdkConfigVO.isAdvertiserIdCollectionEnabled;
        }
        if ((n2 & 0x10) != 0) {
            bl4 = ahSdkConfigVO.isSkAdNetworkReportingEnabled;
        }
        if ((n2 & 0x20) != 0) {
            n = ahSdkConfigVO.sessionTimeoutInterval;
        }
        if ((n2 & 0x40) != 0) {
            bl5 = ahSdkConfigVO.isInAppPurchaseLoggingEnabled;
        }
        if ((n2 & 0x80) != 0) {
            string = ahSdkConfigVO.inAppPurchaseLoggingSharedSecret;
        }
        if ((n2 & 0x100) != 0) {
            list2 = ahSdkConfigVO.appLinkParams;
        }
        if ((n2 & 0x200) != 0) {
            list3 = ahSdkConfigVO.blocklistEvents;
        }
        if ((n2 & 0x400) != 0) {
            string2 = ahSdkConfigVO.selectedIndustry;
        }
        if ((n2 & 0x800) != 0) {
            list4 = ahSdkConfigVO.selectedEvents;
        }
        if ((n2 & 0x1000) != 0) {
            bl6 = ahSdkConfigVO.isContactDataHashEnabled;
        }
        if ((n2 & 0x2000) != 0) {
            bl7 = ahSdkConfigVO.isApplePayPurchaseLoggingEnabled;
        }
        if ((n2 & 0x4000) != 0) {
            string3 = ahSdkConfigVO.detectedSdkVersion;
        }
        if ((n2 & 0x8000) != 0) {
            string4 = ahSdkConfigVO.id;
        }
        if ((n2 & 0x10000) != 0) {
            string5 = ahSdkConfigVO.name;
        }
        return ahSdkConfigVO.copy(list, bl, bl2, bl3, bl4, n, bl5, string, list2, list3, string2, list4, bl6, bl7, string3, string4, string5);
    }

    @NotNull
    public String toString() {
        return "AhSdkConfigVO(aamConfigRules=" + this.aamConfigRules + ", isAutoLogEnabled=" + this.isAutoLogEnabled + ", isAppLinkAutoSetupEnabled=" + this.isAppLinkAutoSetupEnabled + ", isAdvertiserIdCollectionEnabled=" + this.isAdvertiserIdCollectionEnabled + ", isSkAdNetworkReportingEnabled=" + this.isSkAdNetworkReportingEnabled + ", sessionTimeoutInterval=" + this.sessionTimeoutInterval + ", isInAppPurchaseLoggingEnabled=" + this.isInAppPurchaseLoggingEnabled + ", inAppPurchaseLoggingSharedSecret=" + this.inAppPurchaseLoggingSharedSecret + ", appLinkParams=" + this.appLinkParams + ", blocklistEvents=" + this.blocklistEvents + ", selectedIndustry=" + this.selectedIndustry + ", selectedEvents=" + this.selectedEvents + ", isContactDataHashEnabled=" + this.isContactDataHashEnabled + ", isApplePayPurchaseLoggingEnabled=" + this.isApplePayPurchaseLoggingEnabled + ", detectedSdkVersion=" + this.detectedSdkVersion + ", id=" + this.id + ", name=" + this.name + ")";
    }

    public int hashCode() {
        int result = ((Object)this.aamConfigRules).hashCode();
        result = result * 31 + Boolean.hashCode(this.isAutoLogEnabled);
        result = result * 31 + Boolean.hashCode(this.isAppLinkAutoSetupEnabled);
        result = result * 31 + Boolean.hashCode(this.isAdvertiserIdCollectionEnabled);
        result = result * 31 + Boolean.hashCode(this.isSkAdNetworkReportingEnabled);
        result = result * 31 + Integer.hashCode(this.sessionTimeoutInterval);
        result = result * 31 + Boolean.hashCode(this.isInAppPurchaseLoggingEnabled);
        result = result * 31 + this.inAppPurchaseLoggingSharedSecret.hashCode();
        result = result * 31 + ((Object)this.appLinkParams).hashCode();
        result = result * 31 + ((Object)this.blocklistEvents).hashCode();
        result = result * 31 + this.selectedIndustry.hashCode();
        result = result * 31 + ((Object)this.selectedEvents).hashCode();
        result = result * 31 + Boolean.hashCode(this.isContactDataHashEnabled);
        result = result * 31 + Boolean.hashCode(this.isApplePayPurchaseLoggingEnabled);
        result = result * 31 + (this.detectedSdkVersion == null ? 0 : this.detectedSdkVersion.hashCode());
        result = result * 31 + this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AhSdkConfigVO)) {
            return false;
        }
        AhSdkConfigVO ahSdkConfigVO = (AhSdkConfigVO)other;
        if (!Intrinsics.areEqual(this.aamConfigRules, ahSdkConfigVO.aamConfigRules)) {
            return false;
        }
        if (this.isAutoLogEnabled != ahSdkConfigVO.isAutoLogEnabled) {
            return false;
        }
        if (this.isAppLinkAutoSetupEnabled != ahSdkConfigVO.isAppLinkAutoSetupEnabled) {
            return false;
        }
        if (this.isAdvertiserIdCollectionEnabled != ahSdkConfigVO.isAdvertiserIdCollectionEnabled) {
            return false;
        }
        if (this.isSkAdNetworkReportingEnabled != ahSdkConfigVO.isSkAdNetworkReportingEnabled) {
            return false;
        }
        if (this.sessionTimeoutInterval != ahSdkConfigVO.sessionTimeoutInterval) {
            return false;
        }
        if (this.isInAppPurchaseLoggingEnabled != ahSdkConfigVO.isInAppPurchaseLoggingEnabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.inAppPurchaseLoggingSharedSecret, (Object)ahSdkConfigVO.inAppPurchaseLoggingSharedSecret)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.appLinkParams, ahSdkConfigVO.appLinkParams)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.blocklistEvents, ahSdkConfigVO.blocklistEvents)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.selectedIndustry, (Object)ahSdkConfigVO.selectedIndustry)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.selectedEvents, ahSdkConfigVO.selectedEvents)) {
            return false;
        }
        if (this.isContactDataHashEnabled != ahSdkConfigVO.isContactDataHashEnabled) {
            return false;
        }
        if (this.isApplePayPurchaseLoggingEnabled != ahSdkConfigVO.isApplePayPurchaseLoggingEnabled) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.detectedSdkVersion, (Object)ahSdkConfigVO.detectedSdkVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.id, (Object)ahSdkConfigVO.id)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.name, (Object)ahSdkConfigVO.name);
    }
}

