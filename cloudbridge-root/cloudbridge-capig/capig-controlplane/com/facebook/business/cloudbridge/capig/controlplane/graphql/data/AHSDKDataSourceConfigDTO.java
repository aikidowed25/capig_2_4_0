/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.expediagroup.graphql.generator.annotations.GraphQLName
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigVO
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.expediagroup.graphql.generator.annotations.GraphQLName;
import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos.AhSdkConfigVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@GraphQLName(value="AHSDKDataSourceConfig")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b9\b\u0087\b\u0018\u0000 E2\u00020\u0001:\u0001EB\u00bb\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0014\u001a\u00020\b\u0012\u0006\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\b\u00a2\u0006\u0002\u0010\u0019J\t\u0010-\u001a\u00020\u0003H\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0003J\t\u00101\u001a\u00020\u0003H\u00c6\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0003J\t\u00103\u001a\u00020\bH\u00c6\u0003J\t\u00104\u001a\u00020\bH\u00c6\u0003J\t\u00105\u001a\u00020\u0003H\u00c6\u0003J\t\u00106\u001a\u00020\bH\u00c6\u0003J\t\u00107\u001a\u00020\bH\u00c6\u0003J\t\u00108\u001a\u00020\u0003H\u00c6\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0003J\t\u0010:\u001a\u00020\bH\u00c6\u0003J\t\u0010;\u001a\u00020\bH\u00c6\u0003J\t\u0010<\u001a\u00020\bH\u00c6\u0003J\t\u0010=\u001a\u00020\bH\u00c6\u0003J\t\u0010>\u001a\u00020\rH\u00c6\u0003J\t\u0010?\u001a\u00020\bH\u00c6\u0003J\u00df\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00032\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\bH\u00c6\u0001J\u0013\u0010A\u001a\u00020\b2\b\u0010B\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010C\u001a\u00020\rH\u00d6\u0001J\t\u0010D\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\t\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\u0015\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000e\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001dR\u0011\u0010\u0014\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u001dR\u0011\u0010\u0017\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u001dR\u0011\u0010\u0018\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010#R\u0011\u0010\u0016\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u000b\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001d\u00a8\u0006F"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/AHSDKDataSourceConfigDTO;", "", "id", "", "name", "aamConfigRules", "", "isAutoLogEnabled", "", "appLinkAutoSetUp", "advertiserIDCollectionEnabled", "skAdNetworkReporting", "sessionTimeoutInterval", "", "inAppPurchaseLogging", "inAppPurchaseLoggingSharedSecret", "appLinkParams", "blocklistEvents", "selectedIndustry", "selectedEvents", "isContactDataHashEnabled", "applePayPurchaseLogging", "sdkVersion", "isLinkedWithDataDestination", "isSkAdNetworkConfigEmpty", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZZZIZLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZZLjava/lang/String;ZZ)V", "getAamConfigRules", "()Ljava/util/List;", "getAdvertiserIDCollectionEnabled", "()Z", "getAppLinkAutoSetUp", "getAppLinkParams", "getApplePayPurchaseLogging", "getBlocklistEvents", "getId", "()Ljava/lang/String;", "getInAppPurchaseLogging", "getInAppPurchaseLoggingSharedSecret", "getName", "getSdkVersion", "getSelectedEvents", "getSelectedIndustry", "getSessionTimeoutInterval", "()I", "getSkAdNetworkReporting", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class AHSDKDataSourceConfigDTO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    @NotNull
    private final List<String> aamConfigRules;
    private final boolean isAutoLogEnabled;
    private final boolean appLinkAutoSetUp;
    private final boolean advertiserIDCollectionEnabled;
    private final boolean skAdNetworkReporting;
    private final int sessionTimeoutInterval;
    private final boolean inAppPurchaseLogging;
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
    private final boolean applePayPurchaseLogging;
    @NotNull
    private final String sdkVersion;
    private final boolean isLinkedWithDataDestination;
    private final boolean isSkAdNetworkConfigEmpty;

    public AHSDKDataSourceConfigDTO(@NotNull String id, @NotNull String name, @NotNull List<String> aamConfigRules, boolean isAutoLogEnabled, boolean appLinkAutoSetUp, boolean advertiserIDCollectionEnabled, boolean skAdNetworkReporting, int sessionTimeoutInterval, boolean inAppPurchaseLogging, @NotNull String inAppPurchaseLoggingSharedSecret, @NotNull List<String> appLinkParams, @NotNull List<String> blocklistEvents, @NotNull String selectedIndustry, @NotNull List<String> selectedEvents, boolean isContactDataHashEnabled, boolean applePayPurchaseLogging, @NotNull String sdkVersion, boolean isLinkedWithDataDestination, boolean isSkAdNetworkConfigEmpty) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(aamConfigRules, (String)"aamConfigRules");
        Intrinsics.checkNotNullParameter((Object)inAppPurchaseLoggingSharedSecret, (String)"inAppPurchaseLoggingSharedSecret");
        Intrinsics.checkNotNullParameter(appLinkParams, (String)"appLinkParams");
        Intrinsics.checkNotNullParameter(blocklistEvents, (String)"blocklistEvents");
        Intrinsics.checkNotNullParameter((Object)selectedIndustry, (String)"selectedIndustry");
        Intrinsics.checkNotNullParameter(selectedEvents, (String)"selectedEvents");
        Intrinsics.checkNotNullParameter((Object)sdkVersion, (String)"sdkVersion");
        this.id = id;
        this.name = name;
        this.aamConfigRules = aamConfigRules;
        this.isAutoLogEnabled = isAutoLogEnabled;
        this.appLinkAutoSetUp = appLinkAutoSetUp;
        this.advertiserIDCollectionEnabled = advertiserIDCollectionEnabled;
        this.skAdNetworkReporting = skAdNetworkReporting;
        this.sessionTimeoutInterval = sessionTimeoutInterval;
        this.inAppPurchaseLogging = inAppPurchaseLogging;
        this.inAppPurchaseLoggingSharedSecret = inAppPurchaseLoggingSharedSecret;
        this.appLinkParams = appLinkParams;
        this.blocklistEvents = blocklistEvents;
        this.selectedIndustry = selectedIndustry;
        this.selectedEvents = selectedEvents;
        this.isContactDataHashEnabled = isContactDataHashEnabled;
        this.applePayPurchaseLogging = applePayPurchaseLogging;
        this.sdkVersion = sdkVersion;
        this.isLinkedWithDataDestination = isLinkedWithDataDestination;
        this.isSkAdNetworkConfigEmpty = isSkAdNetworkConfigEmpty;
    }

    public /* synthetic */ AHSDKDataSourceConfigDTO(String string, String string2, List list, boolean bl, boolean bl2, boolean bl3, boolean bl4, int n, boolean bl5, String string3, List list2, List list3, String string4, List list4, boolean bl6, boolean bl7, String string5, boolean bl8, boolean bl9, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 0x10000) != 0) {
            string5 = "";
        }
        if ((n2 & 0x20000) != 0) {
            bl8 = false;
        }
        if ((n2 & 0x40000) != 0) {
            bl9 = false;
        }
        this(string, string2, list, bl, bl2, bl3, bl4, n, bl5, string3, list2, list3, string4, list4, bl6, bl7, string5, bl8, bl9);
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
    public final List<String> getAamConfigRules() {
        return this.aamConfigRules;
    }

    public final boolean isAutoLogEnabled() {
        return this.isAutoLogEnabled;
    }

    public final boolean getAppLinkAutoSetUp() {
        return this.appLinkAutoSetUp;
    }

    public final boolean getAdvertiserIDCollectionEnabled() {
        return this.advertiserIDCollectionEnabled;
    }

    public final boolean getSkAdNetworkReporting() {
        return this.skAdNetworkReporting;
    }

    public final int getSessionTimeoutInterval() {
        return this.sessionTimeoutInterval;
    }

    public final boolean getInAppPurchaseLogging() {
        return this.inAppPurchaseLogging;
    }

    @NotNull
    public final String getInAppPurchaseLoggingSharedSecret() {
        return this.inAppPurchaseLoggingSharedSecret;
    }

    @NotNull
    public final List<String> getAppLinkParams() {
        return this.appLinkParams;
    }

    @NotNull
    public final List<String> getBlocklistEvents() {
        return this.blocklistEvents;
    }

    @NotNull
    public final String getSelectedIndustry() {
        return this.selectedIndustry;
    }

    @NotNull
    public final List<String> getSelectedEvents() {
        return this.selectedEvents;
    }

    public final boolean isContactDataHashEnabled() {
        return this.isContactDataHashEnabled;
    }

    public final boolean getApplePayPurchaseLogging() {
        return this.applePayPurchaseLogging;
    }

    @NotNull
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final boolean isLinkedWithDataDestination() {
        return this.isLinkedWithDataDestination;
    }

    public final boolean isSkAdNetworkConfigEmpty() {
        return this.isSkAdNetworkConfigEmpty;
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
    public final List<String> component3() {
        return this.aamConfigRules;
    }

    public final boolean component4() {
        return this.isAutoLogEnabled;
    }

    public final boolean component5() {
        return this.appLinkAutoSetUp;
    }

    public final boolean component6() {
        return this.advertiserIDCollectionEnabled;
    }

    public final boolean component7() {
        return this.skAdNetworkReporting;
    }

    public final int component8() {
        return this.sessionTimeoutInterval;
    }

    public final boolean component9() {
        return this.inAppPurchaseLogging;
    }

    @NotNull
    public final String component10() {
        return this.inAppPurchaseLoggingSharedSecret;
    }

    @NotNull
    public final List<String> component11() {
        return this.appLinkParams;
    }

    @NotNull
    public final List<String> component12() {
        return this.blocklistEvents;
    }

    @NotNull
    public final String component13() {
        return this.selectedIndustry;
    }

    @NotNull
    public final List<String> component14() {
        return this.selectedEvents;
    }

    public final boolean component15() {
        return this.isContactDataHashEnabled;
    }

    public final boolean component16() {
        return this.applePayPurchaseLogging;
    }

    @NotNull
    public final String component17() {
        return this.sdkVersion;
    }

    public final boolean component18() {
        return this.isLinkedWithDataDestination;
    }

    public final boolean component19() {
        return this.isSkAdNetworkConfigEmpty;
    }

    @NotNull
    public final AHSDKDataSourceConfigDTO copy(@NotNull String id, @NotNull String name, @NotNull List<String> aamConfigRules, boolean isAutoLogEnabled, boolean appLinkAutoSetUp, boolean advertiserIDCollectionEnabled, boolean skAdNetworkReporting, int sessionTimeoutInterval, boolean inAppPurchaseLogging, @NotNull String inAppPurchaseLoggingSharedSecret, @NotNull List<String> appLinkParams, @NotNull List<String> blocklistEvents, @NotNull String selectedIndustry, @NotNull List<String> selectedEvents, boolean isContactDataHashEnabled, boolean applePayPurchaseLogging, @NotNull String sdkVersion, boolean isLinkedWithDataDestination, boolean isSkAdNetworkConfigEmpty) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(aamConfigRules, (String)"aamConfigRules");
        Intrinsics.checkNotNullParameter((Object)inAppPurchaseLoggingSharedSecret, (String)"inAppPurchaseLoggingSharedSecret");
        Intrinsics.checkNotNullParameter(appLinkParams, (String)"appLinkParams");
        Intrinsics.checkNotNullParameter(blocklistEvents, (String)"blocklistEvents");
        Intrinsics.checkNotNullParameter((Object)selectedIndustry, (String)"selectedIndustry");
        Intrinsics.checkNotNullParameter(selectedEvents, (String)"selectedEvents");
        Intrinsics.checkNotNullParameter((Object)sdkVersion, (String)"sdkVersion");
        return new AHSDKDataSourceConfigDTO(id, name, aamConfigRules, isAutoLogEnabled, appLinkAutoSetUp, advertiserIDCollectionEnabled, skAdNetworkReporting, sessionTimeoutInterval, inAppPurchaseLogging, inAppPurchaseLoggingSharedSecret, appLinkParams, blocklistEvents, selectedIndustry, selectedEvents, isContactDataHashEnabled, applePayPurchaseLogging, sdkVersion, isLinkedWithDataDestination, isSkAdNetworkConfigEmpty);
    }

    public static /* synthetic */ AHSDKDataSourceConfigDTO copy$default(AHSDKDataSourceConfigDTO aHSDKDataSourceConfigDTO, String string, String string2, List list, boolean bl, boolean bl2, boolean bl3, boolean bl4, int n, boolean bl5, String string3, List list2, List list3, String string4, List list4, boolean bl6, boolean bl7, String string5, boolean bl8, boolean bl9, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = aHSDKDataSourceConfigDTO.id;
        }
        if ((n2 & 2) != 0) {
            string2 = aHSDKDataSourceConfigDTO.name;
        }
        if ((n2 & 4) != 0) {
            list = aHSDKDataSourceConfigDTO.aamConfigRules;
        }
        if ((n2 & 8) != 0) {
            bl = aHSDKDataSourceConfigDTO.isAutoLogEnabled;
        }
        if ((n2 & 0x10) != 0) {
            bl2 = aHSDKDataSourceConfigDTO.appLinkAutoSetUp;
        }
        if ((n2 & 0x20) != 0) {
            bl3 = aHSDKDataSourceConfigDTO.advertiserIDCollectionEnabled;
        }
        if ((n2 & 0x40) != 0) {
            bl4 = aHSDKDataSourceConfigDTO.skAdNetworkReporting;
        }
        if ((n2 & 0x80) != 0) {
            n = aHSDKDataSourceConfigDTO.sessionTimeoutInterval;
        }
        if ((n2 & 0x100) != 0) {
            bl5 = aHSDKDataSourceConfigDTO.inAppPurchaseLogging;
        }
        if ((n2 & 0x200) != 0) {
            string3 = aHSDKDataSourceConfigDTO.inAppPurchaseLoggingSharedSecret;
        }
        if ((n2 & 0x400) != 0) {
            list2 = aHSDKDataSourceConfigDTO.appLinkParams;
        }
        if ((n2 & 0x800) != 0) {
            list3 = aHSDKDataSourceConfigDTO.blocklistEvents;
        }
        if ((n2 & 0x1000) != 0) {
            string4 = aHSDKDataSourceConfigDTO.selectedIndustry;
        }
        if ((n2 & 0x2000) != 0) {
            list4 = aHSDKDataSourceConfigDTO.selectedEvents;
        }
        if ((n2 & 0x4000) != 0) {
            bl6 = aHSDKDataSourceConfigDTO.isContactDataHashEnabled;
        }
        if ((n2 & 0x8000) != 0) {
            bl7 = aHSDKDataSourceConfigDTO.applePayPurchaseLogging;
        }
        if ((n2 & 0x10000) != 0) {
            string5 = aHSDKDataSourceConfigDTO.sdkVersion;
        }
        if ((n2 & 0x20000) != 0) {
            bl8 = aHSDKDataSourceConfigDTO.isLinkedWithDataDestination;
        }
        if ((n2 & 0x40000) != 0) {
            bl9 = aHSDKDataSourceConfigDTO.isSkAdNetworkConfigEmpty;
        }
        return aHSDKDataSourceConfigDTO.copy(string, string2, list, bl, bl2, bl3, bl4, n, bl5, string3, list2, list3, string4, list4, bl6, bl7, string5, bl8, bl9);
    }

    @NotNull
    public String toString() {
        return "AHSDKDataSourceConfigDTO(id=" + this.id + ", name=" + this.name + ", aamConfigRules=" + this.aamConfigRules + ", isAutoLogEnabled=" + this.isAutoLogEnabled + ", appLinkAutoSetUp=" + this.appLinkAutoSetUp + ", advertiserIDCollectionEnabled=" + this.advertiserIDCollectionEnabled + ", skAdNetworkReporting=" + this.skAdNetworkReporting + ", sessionTimeoutInterval=" + this.sessionTimeoutInterval + ", inAppPurchaseLogging=" + this.inAppPurchaseLogging + ", inAppPurchaseLoggingSharedSecret=" + this.inAppPurchaseLoggingSharedSecret + ", appLinkParams=" + this.appLinkParams + ", blocklistEvents=" + this.blocklistEvents + ", selectedIndustry=" + this.selectedIndustry + ", selectedEvents=" + this.selectedEvents + ", isContactDataHashEnabled=" + this.isContactDataHashEnabled + ", applePayPurchaseLogging=" + this.applePayPurchaseLogging + ", sdkVersion=" + this.sdkVersion + ", isLinkedWithDataDestination=" + this.isLinkedWithDataDestination + ", isSkAdNetworkConfigEmpty=" + this.isSkAdNetworkConfigEmpty + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + ((Object)this.aamConfigRules).hashCode();
        result = result * 31 + Boolean.hashCode(this.isAutoLogEnabled);
        result = result * 31 + Boolean.hashCode(this.appLinkAutoSetUp);
        result = result * 31 + Boolean.hashCode(this.advertiserIDCollectionEnabled);
        result = result * 31 + Boolean.hashCode(this.skAdNetworkReporting);
        result = result * 31 + Integer.hashCode(this.sessionTimeoutInterval);
        result = result * 31 + Boolean.hashCode(this.inAppPurchaseLogging);
        result = result * 31 + this.inAppPurchaseLoggingSharedSecret.hashCode();
        result = result * 31 + ((Object)this.appLinkParams).hashCode();
        result = result * 31 + ((Object)this.blocklistEvents).hashCode();
        result = result * 31 + this.selectedIndustry.hashCode();
        result = result * 31 + ((Object)this.selectedEvents).hashCode();
        result = result * 31 + Boolean.hashCode(this.isContactDataHashEnabled);
        result = result * 31 + Boolean.hashCode(this.applePayPurchaseLogging);
        result = result * 31 + this.sdkVersion.hashCode();
        result = result * 31 + Boolean.hashCode(this.isLinkedWithDataDestination);
        result = result * 31 + Boolean.hashCode(this.isSkAdNetworkConfigEmpty);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AHSDKDataSourceConfigDTO)) {
            return false;
        }
        AHSDKDataSourceConfigDTO aHSDKDataSourceConfigDTO = (AHSDKDataSourceConfigDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)aHSDKDataSourceConfigDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)aHSDKDataSourceConfigDTO.name)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.aamConfigRules, aHSDKDataSourceConfigDTO.aamConfigRules)) {
            return false;
        }
        if (this.isAutoLogEnabled != aHSDKDataSourceConfigDTO.isAutoLogEnabled) {
            return false;
        }
        if (this.appLinkAutoSetUp != aHSDKDataSourceConfigDTO.appLinkAutoSetUp) {
            return false;
        }
        if (this.advertiserIDCollectionEnabled != aHSDKDataSourceConfigDTO.advertiserIDCollectionEnabled) {
            return false;
        }
        if (this.skAdNetworkReporting != aHSDKDataSourceConfigDTO.skAdNetworkReporting) {
            return false;
        }
        if (this.sessionTimeoutInterval != aHSDKDataSourceConfigDTO.sessionTimeoutInterval) {
            return false;
        }
        if (this.inAppPurchaseLogging != aHSDKDataSourceConfigDTO.inAppPurchaseLogging) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.inAppPurchaseLoggingSharedSecret, (Object)aHSDKDataSourceConfigDTO.inAppPurchaseLoggingSharedSecret)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.appLinkParams, aHSDKDataSourceConfigDTO.appLinkParams)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.blocklistEvents, aHSDKDataSourceConfigDTO.blocklistEvents)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.selectedIndustry, (Object)aHSDKDataSourceConfigDTO.selectedIndustry)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.selectedEvents, aHSDKDataSourceConfigDTO.selectedEvents)) {
            return false;
        }
        if (this.isContactDataHashEnabled != aHSDKDataSourceConfigDTO.isContactDataHashEnabled) {
            return false;
        }
        if (this.applePayPurchaseLogging != aHSDKDataSourceConfigDTO.applePayPurchaseLogging) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sdkVersion, (Object)aHSDKDataSourceConfigDTO.sdkVersion)) {
            return false;
        }
        if (this.isLinkedWithDataDestination != aHSDKDataSourceConfigDTO.isLinkedWithDataDestination) {
            return false;
        }
        return this.isSkAdNetworkConfigEmpty == aHSDKDataSourceConfigDTO.isSkAdNetworkConfigEmpty;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J \u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/AHSDKDataSourceConfigDTO$Companion;", "", "()V", "fromObject", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/AHSDKDataSourceConfigDTO;", "sdkObject", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/vos/AhSdkConfigVO;", "isLinkedWithDataDestination", "", "isSkAdNetworkConfigEmpty", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final AHSDKDataSourceConfigDTO fromObject(@Nullable AhSdkConfigVO sdkObject) {
            if (sdkObject == null) {
                throw new NotFoundSGException("Config not Found!", null, 2, null);
            }
            return new AHSDKDataSourceConfigDTO(sdkObject.getId(), sdkObject.getName(), sdkObject.getAamConfigRules(), sdkObject.isAutoLogEnabled(), sdkObject.isAppLinkAutoSetupEnabled(), sdkObject.isAdvertiserIdCollectionEnabled(), sdkObject.isSkAdNetworkReportingEnabled(), sdkObject.getSessionTimeoutInterval(), sdkObject.isInAppPurchaseLoggingEnabled(), sdkObject.getInAppPurchaseLoggingSharedSecret(), sdkObject.getAppLinkParams(), sdkObject.getBlocklistEvents(), sdkObject.getSelectedIndustry(), sdkObject.getSelectedEvents(), sdkObject.isContactDataHashEnabled(), sdkObject.isApplePayPurchaseLoggingEnabled(), null, false, false, 458752, null);
        }

        @NotNull
        public final AHSDKDataSourceConfigDTO fromObject(@Nullable AhSdkConfigVO sdkObject, boolean isLinkedWithDataDestination, boolean isSkAdNetworkConfigEmpty) {
            if (sdkObject == null) {
                throw new NotFoundSGException("Config not Found!", null, 2, null);
            }
            String string = sdkObject.getId();
            String string2 = sdkObject.getName();
            List list = sdkObject.getAamConfigRules();
            boolean bl = sdkObject.isAutoLogEnabled();
            boolean bl2 = sdkObject.isAppLinkAutoSetupEnabled();
            boolean bl3 = sdkObject.isAdvertiserIdCollectionEnabled();
            boolean bl4 = sdkObject.isSkAdNetworkReportingEnabled();
            int n = sdkObject.getSessionTimeoutInterval();
            boolean bl5 = sdkObject.isInAppPurchaseLoggingEnabled();
            String string3 = sdkObject.getInAppPurchaseLoggingSharedSecret();
            List list2 = sdkObject.getAppLinkParams();
            List list3 = sdkObject.getBlocklistEvents();
            String string4 = sdkObject.getSelectedIndustry();
            List list4 = sdkObject.getSelectedEvents();
            boolean bl6 = sdkObject.isContactDataHashEnabled();
            boolean bl7 = sdkObject.isApplePayPurchaseLoggingEnabled();
            String string5 = sdkObject.getDetectedSdkVersion();
            if (string5 == null) {
                string5 = "";
            }
            return new AHSDKDataSourceConfigDTO(string, string2, list, bl, bl2, bl3, bl4, n, bl5, string3, list2, list3, string4, list4, bl6, bl7, string5, isLinkedWithDataDestination, isSkAdNetworkConfigEmpty);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

