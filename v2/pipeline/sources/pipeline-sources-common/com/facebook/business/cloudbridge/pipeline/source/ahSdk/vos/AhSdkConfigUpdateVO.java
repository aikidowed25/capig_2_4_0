/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos;

import com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigBaseVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b:\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u00c5\u0001\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0014J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010!J\u0010\u00109\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010!J\u0010\u0010:\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010!J\u0010\u0010;\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010!J\u0010\u0010<\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010!J\u0010\u0010=\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010!J\u0010\u0010>\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003\u00a2\u0006\u0002\u00100J\u0010\u0010?\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010!J\u000b\u0010@\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u0011\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00ce\u0001\u0010B\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010CJ\u0013\u0010D\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010FH\u00d6\u0003J\t\u0010G\u001a\u00020\u000bH\u00d6\u0001J\t\u0010H\u001a\u00020\u0004H\u00d6\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u0010$\u001a\u0004\b\b\u0010!\"\u0004\b\"\u0010#R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u0010$\u001a\u0004\b\u0007\u0010!\"\u0004\b%\u0010#R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u0010$\u001a\u0004\b\u0013\u0010!\"\u0004\b&\u0010#R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u0010$\u001a\u0004\b\u0005\u0010!\"\u0004\b'\u0010#R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u0010$\u001a\u0004\b\u0012\u0010!\"\u0004\b(\u0010#R\u001e\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u0010$\u001a\u0004\b\f\u0010!\"\u0004\b)\u0010#R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0096\u000e\u00a2\u0006\u0010\n\u0002\u0010$\u001a\u0004\b\t\u0010!\"\u0004\b*\u0010#R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0016\"\u0004\b,\u0010\u0018R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001e\"\u0004\b.\u0010 R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u000e\u00a2\u0006\u0010\n\u0002\u00103\u001a\u0004\b/\u00100\"\u0004\b1\u00102\u00a8\u0006I"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/vos/AhSdkConfigUpdateVO;", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/vos/AhSdkConfigBaseVO;", "aamConfigRules", "", "", "isAutoLogEnabled", "", "isAppLinkAutoSetupEnabled", "isAdvertiserIdCollectionEnabled", "isSkAdNetworkReportingEnabled", "sessionTimeoutInterval", "", "isInAppPurchaseLoggingEnabled", "inAppPurchaseLoggingSharedSecret", "appLinkParams", "blocklistEvents", "selectedIndustry", "selectedEvents", "isContactDataHashEnabled", "isApplePayPurchaseLoggingEnabled", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getAamConfigRules", "()Ljava/util/List;", "setAamConfigRules", "(Ljava/util/List;)V", "getAppLinkParams", "setAppLinkParams", "getBlocklistEvents", "setBlocklistEvents", "getInAppPurchaseLoggingSharedSecret", "()Ljava/lang/String;", "setInAppPurchaseLoggingSharedSecret", "(Ljava/lang/String;)V", "()Ljava/lang/Boolean;", "setAdvertiserIdCollectionEnabled", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setAppLinkAutoSetupEnabled", "setApplePayPurchaseLoggingEnabled", "setAutoLogEnabled", "setContactDataHashEnabled", "setInAppPurchaseLoggingEnabled", "setSkAdNetworkReportingEnabled", "getSelectedEvents", "setSelectedEvents", "getSelectedIndustry", "setSelectedIndustry", "getSessionTimeoutInterval", "()Ljava/lang/Integer;", "setSessionTimeoutInterval", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/vos/AhSdkConfigUpdateVO;", "equals", "other", "", "hashCode", "toString", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class AhSdkConfigUpdateVO
implements AhSdkConfigBaseVO {
    @Nullable
    private List<String> aamConfigRules;
    @Nullable
    private Boolean isAutoLogEnabled;
    @Nullable
    private Boolean isAppLinkAutoSetupEnabled;
    @Nullable
    private Boolean isAdvertiserIdCollectionEnabled;
    @Nullable
    private Boolean isSkAdNetworkReportingEnabled;
    @Nullable
    private Integer sessionTimeoutInterval;
    @Nullable
    private Boolean isInAppPurchaseLoggingEnabled;
    @Nullable
    private String inAppPurchaseLoggingSharedSecret;
    @Nullable
    private List<String> appLinkParams;
    @Nullable
    private List<String> blocklistEvents;
    @Nullable
    private String selectedIndustry;
    @Nullable
    private List<String> selectedEvents;
    @Nullable
    private Boolean isContactDataHashEnabled;
    @Nullable
    private Boolean isApplePayPurchaseLoggingEnabled;

    public AhSdkConfigUpdateVO(@Nullable List<String> aamConfigRules, @Nullable Boolean isAutoLogEnabled, @Nullable Boolean isAppLinkAutoSetupEnabled, @Nullable Boolean isAdvertiserIdCollectionEnabled, @Nullable Boolean isSkAdNetworkReportingEnabled, @Nullable Integer sessionTimeoutInterval, @Nullable Boolean isInAppPurchaseLoggingEnabled, @Nullable String inAppPurchaseLoggingSharedSecret, @Nullable List<String> appLinkParams, @Nullable List<String> blocklistEvents, @Nullable String selectedIndustry, @Nullable List<String> selectedEvents, @Nullable Boolean isContactDataHashEnabled, @Nullable Boolean isApplePayPurchaseLoggingEnabled) {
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
    }

    public /* synthetic */ AhSdkConfigUpdateVO(List list, Boolean bl, Boolean bl2, Boolean bl3, Boolean bl4, Integer n, Boolean bl5, String string, List list2, List list3, String string2, List list4, Boolean bl6, Boolean bl7, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            list = null;
        }
        if ((n2 & 2) != 0) {
            bl = null;
        }
        if ((n2 & 4) != 0) {
            bl2 = null;
        }
        if ((n2 & 8) != 0) {
            bl3 = null;
        }
        if ((n2 & 0x10) != 0) {
            bl4 = null;
        }
        if ((n2 & 0x20) != 0) {
            n = null;
        }
        if ((n2 & 0x40) != 0) {
            bl5 = null;
        }
        if ((n2 & 0x80) != 0) {
            string = null;
        }
        if ((n2 & 0x100) != 0) {
            list2 = null;
        }
        if ((n2 & 0x200) != 0) {
            list3 = null;
        }
        if ((n2 & 0x400) != 0) {
            string2 = null;
        }
        if ((n2 & 0x800) != 0) {
            list4 = null;
        }
        if ((n2 & 0x1000) != 0) {
            bl6 = null;
        }
        if ((n2 & 0x2000) != 0) {
            bl7 = null;
        }
        this(list, bl, bl2, bl3, bl4, n, bl5, string, list2, list3, string2, list4, bl6, bl7);
    }

    @Override
    @Nullable
    public List<String> getAamConfigRules() {
        return this.aamConfigRules;
    }

    public void setAamConfigRules(@Nullable List<String> list) {
        this.aamConfigRules = list;
    }

    @Override
    @Nullable
    public Boolean isAutoLogEnabled() {
        return this.isAutoLogEnabled;
    }

    public void setAutoLogEnabled(@Nullable Boolean bl) {
        this.isAutoLogEnabled = bl;
    }

    @Override
    @Nullable
    public Boolean isAppLinkAutoSetupEnabled() {
        return this.isAppLinkAutoSetupEnabled;
    }

    public void setAppLinkAutoSetupEnabled(@Nullable Boolean bl) {
        this.isAppLinkAutoSetupEnabled = bl;
    }

    @Override
    @Nullable
    public Boolean isAdvertiserIdCollectionEnabled() {
        return this.isAdvertiserIdCollectionEnabled;
    }

    public void setAdvertiserIdCollectionEnabled(@Nullable Boolean bl) {
        this.isAdvertiserIdCollectionEnabled = bl;
    }

    @Override
    @Nullable
    public Boolean isSkAdNetworkReportingEnabled() {
        return this.isSkAdNetworkReportingEnabled;
    }

    public void setSkAdNetworkReportingEnabled(@Nullable Boolean bl) {
        this.isSkAdNetworkReportingEnabled = bl;
    }

    @Override
    @Nullable
    public Integer getSessionTimeoutInterval() {
        return this.sessionTimeoutInterval;
    }

    public void setSessionTimeoutInterval(@Nullable Integer n) {
        this.sessionTimeoutInterval = n;
    }

    @Override
    @Nullable
    public Boolean isInAppPurchaseLoggingEnabled() {
        return this.isInAppPurchaseLoggingEnabled;
    }

    public void setInAppPurchaseLoggingEnabled(@Nullable Boolean bl) {
        this.isInAppPurchaseLoggingEnabled = bl;
    }

    @Override
    @Nullable
    public String getInAppPurchaseLoggingSharedSecret() {
        return this.inAppPurchaseLoggingSharedSecret;
    }

    public void setInAppPurchaseLoggingSharedSecret(@Nullable String string) {
        this.inAppPurchaseLoggingSharedSecret = string;
    }

    @Override
    @Nullable
    public List<String> getAppLinkParams() {
        return this.appLinkParams;
    }

    public void setAppLinkParams(@Nullable List<String> list) {
        this.appLinkParams = list;
    }

    @Override
    @Nullable
    public List<String> getBlocklistEvents() {
        return this.blocklistEvents;
    }

    public void setBlocklistEvents(@Nullable List<String> list) {
        this.blocklistEvents = list;
    }

    @Override
    @Nullable
    public String getSelectedIndustry() {
        return this.selectedIndustry;
    }

    public void setSelectedIndustry(@Nullable String string) {
        this.selectedIndustry = string;
    }

    @Override
    @Nullable
    public List<String> getSelectedEvents() {
        return this.selectedEvents;
    }

    public void setSelectedEvents(@Nullable List<String> list) {
        this.selectedEvents = list;
    }

    @Override
    @Nullable
    public Boolean isContactDataHashEnabled() {
        return this.isContactDataHashEnabled;
    }

    public void setContactDataHashEnabled(@Nullable Boolean bl) {
        this.isContactDataHashEnabled = bl;
    }

    @Override
    @Nullable
    public Boolean isApplePayPurchaseLoggingEnabled() {
        return this.isApplePayPurchaseLoggingEnabled;
    }

    public void setApplePayPurchaseLoggingEnabled(@Nullable Boolean bl) {
        this.isApplePayPurchaseLoggingEnabled = bl;
    }

    @Nullable
    public final List<String> component1() {
        return this.aamConfigRules;
    }

    @Nullable
    public final Boolean component2() {
        return this.isAutoLogEnabled;
    }

    @Nullable
    public final Boolean component3() {
        return this.isAppLinkAutoSetupEnabled;
    }

    @Nullable
    public final Boolean component4() {
        return this.isAdvertiserIdCollectionEnabled;
    }

    @Nullable
    public final Boolean component5() {
        return this.isSkAdNetworkReportingEnabled;
    }

    @Nullable
    public final Integer component6() {
        return this.sessionTimeoutInterval;
    }

    @Nullable
    public final Boolean component7() {
        return this.isInAppPurchaseLoggingEnabled;
    }

    @Nullable
    public final String component8() {
        return this.inAppPurchaseLoggingSharedSecret;
    }

    @Nullable
    public final List<String> component9() {
        return this.appLinkParams;
    }

    @Nullable
    public final List<String> component10() {
        return this.blocklistEvents;
    }

    @Nullable
    public final String component11() {
        return this.selectedIndustry;
    }

    @Nullable
    public final List<String> component12() {
        return this.selectedEvents;
    }

    @Nullable
    public final Boolean component13() {
        return this.isContactDataHashEnabled;
    }

    @Nullable
    public final Boolean component14() {
        return this.isApplePayPurchaseLoggingEnabled;
    }

    @NotNull
    public final AhSdkConfigUpdateVO copy(@Nullable List<String> aamConfigRules, @Nullable Boolean isAutoLogEnabled, @Nullable Boolean isAppLinkAutoSetupEnabled, @Nullable Boolean isAdvertiserIdCollectionEnabled, @Nullable Boolean isSkAdNetworkReportingEnabled, @Nullable Integer sessionTimeoutInterval, @Nullable Boolean isInAppPurchaseLoggingEnabled, @Nullable String inAppPurchaseLoggingSharedSecret, @Nullable List<String> appLinkParams, @Nullable List<String> blocklistEvents, @Nullable String selectedIndustry, @Nullable List<String> selectedEvents, @Nullable Boolean isContactDataHashEnabled, @Nullable Boolean isApplePayPurchaseLoggingEnabled) {
        return new AhSdkConfigUpdateVO(aamConfigRules, isAutoLogEnabled, isAppLinkAutoSetupEnabled, isAdvertiserIdCollectionEnabled, isSkAdNetworkReportingEnabled, sessionTimeoutInterval, isInAppPurchaseLoggingEnabled, inAppPurchaseLoggingSharedSecret, appLinkParams, blocklistEvents, selectedIndustry, selectedEvents, isContactDataHashEnabled, isApplePayPurchaseLoggingEnabled);
    }

    public static /* synthetic */ AhSdkConfigUpdateVO copy$default(AhSdkConfigUpdateVO ahSdkConfigUpdateVO, List list, Boolean bl, Boolean bl2, Boolean bl3, Boolean bl4, Integer n, Boolean bl5, String string, List list2, List list3, String string2, List list4, Boolean bl6, Boolean bl7, int n2, Object object) {
        if ((n2 & 1) != 0) {
            list = ahSdkConfigUpdateVO.aamConfigRules;
        }
        if ((n2 & 2) != 0) {
            bl = ahSdkConfigUpdateVO.isAutoLogEnabled;
        }
        if ((n2 & 4) != 0) {
            bl2 = ahSdkConfigUpdateVO.isAppLinkAutoSetupEnabled;
        }
        if ((n2 & 8) != 0) {
            bl3 = ahSdkConfigUpdateVO.isAdvertiserIdCollectionEnabled;
        }
        if ((n2 & 0x10) != 0) {
            bl4 = ahSdkConfigUpdateVO.isSkAdNetworkReportingEnabled;
        }
        if ((n2 & 0x20) != 0) {
            n = ahSdkConfigUpdateVO.sessionTimeoutInterval;
        }
        if ((n2 & 0x40) != 0) {
            bl5 = ahSdkConfigUpdateVO.isInAppPurchaseLoggingEnabled;
        }
        if ((n2 & 0x80) != 0) {
            string = ahSdkConfigUpdateVO.inAppPurchaseLoggingSharedSecret;
        }
        if ((n2 & 0x100) != 0) {
            list2 = ahSdkConfigUpdateVO.appLinkParams;
        }
        if ((n2 & 0x200) != 0) {
            list3 = ahSdkConfigUpdateVO.blocklistEvents;
        }
        if ((n2 & 0x400) != 0) {
            string2 = ahSdkConfigUpdateVO.selectedIndustry;
        }
        if ((n2 & 0x800) != 0) {
            list4 = ahSdkConfigUpdateVO.selectedEvents;
        }
        if ((n2 & 0x1000) != 0) {
            bl6 = ahSdkConfigUpdateVO.isContactDataHashEnabled;
        }
        if ((n2 & 0x2000) != 0) {
            bl7 = ahSdkConfigUpdateVO.isApplePayPurchaseLoggingEnabled;
        }
        return ahSdkConfigUpdateVO.copy(list, bl, bl2, bl3, bl4, n, bl5, string, list2, list3, string2, list4, bl6, bl7);
    }

    @NotNull
    public String toString() {
        return "AhSdkConfigUpdateVO(aamConfigRules=" + this.aamConfigRules + ", isAutoLogEnabled=" + this.isAutoLogEnabled + ", isAppLinkAutoSetupEnabled=" + this.isAppLinkAutoSetupEnabled + ", isAdvertiserIdCollectionEnabled=" + this.isAdvertiserIdCollectionEnabled + ", isSkAdNetworkReportingEnabled=" + this.isSkAdNetworkReportingEnabled + ", sessionTimeoutInterval=" + this.sessionTimeoutInterval + ", isInAppPurchaseLoggingEnabled=" + this.isInAppPurchaseLoggingEnabled + ", inAppPurchaseLoggingSharedSecret=" + this.inAppPurchaseLoggingSharedSecret + ", appLinkParams=" + this.appLinkParams + ", blocklistEvents=" + this.blocklistEvents + ", selectedIndustry=" + this.selectedIndustry + ", selectedEvents=" + this.selectedEvents + ", isContactDataHashEnabled=" + this.isContactDataHashEnabled + ", isApplePayPurchaseLoggingEnabled=" + this.isApplePayPurchaseLoggingEnabled + ")";
    }

    public int hashCode() {
        int result = this.aamConfigRules == null ? 0 : ((Object)this.aamConfigRules).hashCode();
        result = result * 31 + (this.isAutoLogEnabled == null ? 0 : ((Object)this.isAutoLogEnabled).hashCode());
        result = result * 31 + (this.isAppLinkAutoSetupEnabled == null ? 0 : ((Object)this.isAppLinkAutoSetupEnabled).hashCode());
        result = result * 31 + (this.isAdvertiserIdCollectionEnabled == null ? 0 : ((Object)this.isAdvertiserIdCollectionEnabled).hashCode());
        result = result * 31 + (this.isSkAdNetworkReportingEnabled == null ? 0 : ((Object)this.isSkAdNetworkReportingEnabled).hashCode());
        result = result * 31 + (this.sessionTimeoutInterval == null ? 0 : ((Object)this.sessionTimeoutInterval).hashCode());
        result = result * 31 + (this.isInAppPurchaseLoggingEnabled == null ? 0 : ((Object)this.isInAppPurchaseLoggingEnabled).hashCode());
        result = result * 31 + (this.inAppPurchaseLoggingSharedSecret == null ? 0 : this.inAppPurchaseLoggingSharedSecret.hashCode());
        result = result * 31 + (this.appLinkParams == null ? 0 : ((Object)this.appLinkParams).hashCode());
        result = result * 31 + (this.blocklistEvents == null ? 0 : ((Object)this.blocklistEvents).hashCode());
        result = result * 31 + (this.selectedIndustry == null ? 0 : this.selectedIndustry.hashCode());
        result = result * 31 + (this.selectedEvents == null ? 0 : ((Object)this.selectedEvents).hashCode());
        result = result * 31 + (this.isContactDataHashEnabled == null ? 0 : ((Object)this.isContactDataHashEnabled).hashCode());
        result = result * 31 + (this.isApplePayPurchaseLoggingEnabled == null ? 0 : ((Object)this.isApplePayPurchaseLoggingEnabled).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AhSdkConfigUpdateVO)) {
            return false;
        }
        AhSdkConfigUpdateVO ahSdkConfigUpdateVO = (AhSdkConfigUpdateVO)other;
        if (!Intrinsics.areEqual(this.aamConfigRules, ahSdkConfigUpdateVO.aamConfigRules)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isAutoLogEnabled, (Object)ahSdkConfigUpdateVO.isAutoLogEnabled)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isAppLinkAutoSetupEnabled, (Object)ahSdkConfigUpdateVO.isAppLinkAutoSetupEnabled)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isAdvertiserIdCollectionEnabled, (Object)ahSdkConfigUpdateVO.isAdvertiserIdCollectionEnabled)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isSkAdNetworkReportingEnabled, (Object)ahSdkConfigUpdateVO.isSkAdNetworkReportingEnabled)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sessionTimeoutInterval, (Object)ahSdkConfigUpdateVO.sessionTimeoutInterval)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isInAppPurchaseLoggingEnabled, (Object)ahSdkConfigUpdateVO.isInAppPurchaseLoggingEnabled)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.inAppPurchaseLoggingSharedSecret, (Object)ahSdkConfigUpdateVO.inAppPurchaseLoggingSharedSecret)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.appLinkParams, ahSdkConfigUpdateVO.appLinkParams)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.blocklistEvents, ahSdkConfigUpdateVO.blocklistEvents)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.selectedIndustry, (Object)ahSdkConfigUpdateVO.selectedIndustry)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.selectedEvents, ahSdkConfigUpdateVO.selectedEvents)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.isContactDataHashEnabled, (Object)ahSdkConfigUpdateVO.isContactDataHashEnabled)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.isApplePayPurchaseLoggingEnabled, (Object)ahSdkConfigUpdateVO.isApplePayPurchaseLoggingEnabled);
    }

    public AhSdkConfigUpdateVO() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }
}

