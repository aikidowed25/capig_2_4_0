/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.ahSdk.vos;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u000fX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u000fX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u000fX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u000fX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u000fX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u000fX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0006R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\rR\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/vos/AhSdkConfigBaseVO;", "", "aamConfigRules", "", "", "getAamConfigRules", "()Ljava/util/List;", "appLinkParams", "getAppLinkParams", "blocklistEvents", "getBlocklistEvents", "inAppPurchaseLoggingSharedSecret", "getInAppPurchaseLoggingSharedSecret", "()Ljava/lang/String;", "isAdvertiserIdCollectionEnabled", "", "()Ljava/lang/Boolean;", "isAppLinkAutoSetupEnabled", "isApplePayPurchaseLoggingEnabled", "isAutoLogEnabled", "isContactDataHashEnabled", "isInAppPurchaseLoggingEnabled", "isSkAdNetworkReportingEnabled", "selectedEvents", "getSelectedEvents", "selectedIndustry", "getSelectedIndustry", "sessionTimeoutInterval", "", "getSessionTimeoutInterval", "()Ljava/lang/Integer;", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public interface AhSdkConfigBaseVO {
    @Nullable
    public List<String> getAamConfigRules();

    @Nullable
    public Boolean isAutoLogEnabled();

    @Nullable
    public Boolean isAppLinkAutoSetupEnabled();

    @Nullable
    public Boolean isAdvertiserIdCollectionEnabled();

    @Nullable
    public Boolean isSkAdNetworkReportingEnabled();

    @Nullable
    public Integer getSessionTimeoutInterval();

    @Nullable
    public Boolean isInAppPurchaseLoggingEnabled();

    @Nullable
    public String getInAppPurchaseLoggingSharedSecret();

    @Nullable
    public List<String> getAppLinkParams();

    @Nullable
    public List<String> getBlocklistEvents();

    @Nullable
    public String getSelectedIndustry();

    @Nullable
    public List<String> getSelectedEvents();

    @Nullable
    public Boolean isContactDataHashEnabled();

    @Nullable
    public Boolean isApplePayPurchaseLoggingEnabled();
}

