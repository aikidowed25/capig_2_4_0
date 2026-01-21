/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonInclude
 *  com.fasterxml.jackson.annotation.JsonInclude$Include
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.CustomConversionsInfo;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventExperimentDetail;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.PixelSDKProfilingInfoData;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@JsonInclude(value=JsonInclude.Include.NON_NULL)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\b@\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 W2\u00020\u0001:\u0001WB\u00d5\u0001\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0003\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0019J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012H\u00c6\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0014H\u00c6\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010H\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001fJ\u000b\u0010I\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003J\u00de\u0001\u0010P\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u000e\b\u0003\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010QJ\u0013\u0010R\u001a\u00020\u00052\b\u0010S\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010T\u001a\u00020UH\u00d6\u0001J\t\u0010V\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR \u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001b\"\u0004\b,\u0010\u001dR \u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001b\"\u0004\b.\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R \u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001b\"\u0004\b4\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001b\"\u0004\b6\u0010\u001dR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001b\"\u0004\b8\u0010\u001dR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001b\"\u0004\b:\u0010\u001dR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010\u001bR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010\u001b\u00a8\u0006X"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventMetaInfoData;", "", "sourceChannel", "", "csEst", "", "estSource", "scriptVersion", "releaseSegment", "consentStatus", "datasetId", "pixelSdkProfilingInfo", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/PixelSDKProfilingInfoData;", "experimentDetail", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventExperimentDetail;", "triggerSource", "integrationMethod", "tags", "", "customConversionsInfo", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/CustomConversionsInfo;", "sgwDataSourceId", "oneTrustId", "oneTrustCookie", "queueMessageId", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/PixelSDKProfilingInfoData;Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventExperimentDetail;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/CustomConversionsInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConsentStatus", "()Ljava/lang/String;", "setConsentStatus", "(Ljava/lang/String;)V", "getCsEst", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCustomConversionsInfo", "()Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/CustomConversionsInfo;", "setCustomConversionsInfo", "(Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/CustomConversionsInfo;)V", "getDatasetId", "getEstSource", "setEstSource", "getExperimentDetail", "()Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventExperimentDetail;", "getIntegrationMethod", "getOneTrustCookie", "setOneTrustCookie", "getOneTrustId", "setOneTrustId", "getPixelSdkProfilingInfo", "()Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/PixelSDKProfilingInfoData;", "setPixelSdkProfilingInfo", "(Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/PixelSDKProfilingInfoData;)V", "getQueueMessageId", "setQueueMessageId", "getReleaseSegment", "setReleaseSegment", "getScriptVersion", "setScriptVersion", "getSgwDataSourceId", "setSgwDataSourceId", "getSourceChannel", "getTags", "()Ljava/util/Set;", "getTriggerSource", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/PixelSDKProfilingInfoData;Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventExperimentDetail;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/CustomConversionsInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventMetaInfoData;", "equals", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.databag.accessor.event-meta-info.jar-java17"})
public final class EventMetaInfoData {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @Nullable
    private final String sourceChannel;
    @Nullable
    private final Boolean csEst;
    @Nullable
    private String estSource;
    @Nullable
    private String scriptVersion;
    @Nullable
    private String releaseSegment;
    @Nullable
    private String consentStatus;
    @Nullable
    private final String datasetId;
    @Nullable
    private PixelSDKProfilingInfoData pixelSdkProfilingInfo;
    @Nullable
    private final EventExperimentDetail experimentDetail;
    @Nullable
    private final String triggerSource;
    @Nullable
    private final String integrationMethod;
    @NotNull
    private final Set<String> tags;
    @Nullable
    private CustomConversionsInfo customConversionsInfo;
    @Nullable
    private String sgwDataSourceId;
    @JsonIgnore
    @Nullable
    private String oneTrustId;
    @JsonIgnore
    @Nullable
    private String oneTrustCookie;
    @JsonIgnore
    @Nullable
    private String queueMessageId;

    public EventMetaInfoData(@JsonProperty(value="source_channel") @Nullable String sourceChannel, @JsonProperty(value="cs_est") @Nullable Boolean csEst, @JsonProperty(value="est_source") @Nullable String estSource, @JsonProperty(value="script_version") @Nullable String scriptVersion, @JsonProperty(value="release_segment") @Nullable String releaseSegment, @JsonProperty(value="consent_status") @Nullable String consentStatus, @JsonProperty(value="dataset_id") @Nullable String datasetId, @JsonProperty(value="pixel_sdk_profiling_info") @Nullable PixelSDKProfilingInfoData pixelSdkProfilingInfo, @JsonProperty(value="experiment_detail") @Nullable EventExperimentDetail experimentDetail, @JsonProperty(value="trigger_source") @Nullable String triggerSource, @JsonProperty(value="integration_method") @Nullable String integrationMethod, @JsonProperty(value="tags") @NotNull Set<String> tags, @JsonProperty(value="custom_conversions_info") @Nullable CustomConversionsInfo customConversionsInfo, @JsonProperty(value="sgw_data_source_id") @Nullable String sgwDataSourceId, @Nullable String oneTrustId, @Nullable String oneTrustCookie, @Nullable String queueMessageId) {
        Intrinsics.checkNotNullParameter(tags, (String)"tags");
        this.sourceChannel = sourceChannel;
        this.csEst = csEst;
        this.estSource = estSource;
        this.scriptVersion = scriptVersion;
        this.releaseSegment = releaseSegment;
        this.consentStatus = consentStatus;
        this.datasetId = datasetId;
        this.pixelSdkProfilingInfo = pixelSdkProfilingInfo;
        this.experimentDetail = experimentDetail;
        this.triggerSource = triggerSource;
        this.integrationMethod = integrationMethod;
        this.tags = tags;
        this.customConversionsInfo = customConversionsInfo;
        this.sgwDataSourceId = sgwDataSourceId;
        this.oneTrustId = oneTrustId;
        this.oneTrustCookie = oneTrustCookie;
        this.queueMessageId = queueMessageId;
    }

    public /* synthetic */ EventMetaInfoData(String string, Boolean bl, String string2, String string3, String string4, String string5, String string6, PixelSDKProfilingInfoData pixelSDKProfilingInfoData, EventExperimentDetail eventExperimentDetail, String string7, String string8, Set set, CustomConversionsInfo customConversionsInfo, String string9, String string10, String string11, String string12, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            bl = null;
        }
        if ((n & 4) != 0) {
            string2 = null;
        }
        if ((n & 8) != 0) {
            string3 = null;
        }
        if ((n & 0x10) != 0) {
            string4 = null;
        }
        if ((n & 0x20) != 0) {
            string5 = null;
        }
        if ((n & 0x40) != 0) {
            string6 = null;
        }
        if ((n & 0x80) != 0) {
            pixelSDKProfilingInfoData = null;
        }
        if ((n & 0x100) != 0) {
            eventExperimentDetail = null;
        }
        if ((n & 0x200) != 0) {
            string7 = null;
        }
        if ((n & 0x400) != 0) {
            string8 = null;
        }
        if ((n & 0x800) != 0) {
            set = new LinkedHashSet();
        }
        if ((n & 0x1000) != 0) {
            customConversionsInfo = null;
        }
        if ((n & 0x2000) != 0) {
            string9 = null;
        }
        if ((n & 0x4000) != 0) {
            string10 = null;
        }
        if ((n & 0x8000) != 0) {
            string11 = null;
        }
        if ((n & 0x10000) != 0) {
            string12 = null;
        }
        this(string, bl, string2, string3, string4, string5, string6, pixelSDKProfilingInfoData, eventExperimentDetail, string7, string8, set, customConversionsInfo, string9, string10, string11, string12);
    }

    @Nullable
    public final String getSourceChannel() {
        return this.sourceChannel;
    }

    @Nullable
    public final Boolean getCsEst() {
        return this.csEst;
    }

    @Nullable
    public final String getEstSource() {
        return this.estSource;
    }

    public final void setEstSource(@Nullable String string) {
        this.estSource = string;
    }

    @Nullable
    public final String getScriptVersion() {
        return this.scriptVersion;
    }

    public final void setScriptVersion(@Nullable String string) {
        this.scriptVersion = string;
    }

    @Nullable
    public final String getReleaseSegment() {
        return this.releaseSegment;
    }

    public final void setReleaseSegment(@Nullable String string) {
        this.releaseSegment = string;
    }

    @Nullable
    public final String getConsentStatus() {
        return this.consentStatus;
    }

    public final void setConsentStatus(@Nullable String string) {
        this.consentStatus = string;
    }

    @Nullable
    public final String getDatasetId() {
        return this.datasetId;
    }

    @Nullable
    public final PixelSDKProfilingInfoData getPixelSdkProfilingInfo() {
        return this.pixelSdkProfilingInfo;
    }

    public final void setPixelSdkProfilingInfo(@Nullable PixelSDKProfilingInfoData pixelSDKProfilingInfoData) {
        this.pixelSdkProfilingInfo = pixelSDKProfilingInfoData;
    }

    @Nullable
    public final EventExperimentDetail getExperimentDetail() {
        return this.experimentDetail;
    }

    @Nullable
    public final String getTriggerSource() {
        return this.triggerSource;
    }

    @Nullable
    public final String getIntegrationMethod() {
        return this.integrationMethod;
    }

    @NotNull
    public final Set<String> getTags() {
        return this.tags;
    }

    @Nullable
    public final CustomConversionsInfo getCustomConversionsInfo() {
        return this.customConversionsInfo;
    }

    public final void setCustomConversionsInfo(@Nullable CustomConversionsInfo customConversionsInfo) {
        this.customConversionsInfo = customConversionsInfo;
    }

    @Nullable
    public final String getSgwDataSourceId() {
        return this.sgwDataSourceId;
    }

    public final void setSgwDataSourceId(@Nullable String string) {
        this.sgwDataSourceId = string;
    }

    @Nullable
    public final String getOneTrustId() {
        return this.oneTrustId;
    }

    public final void setOneTrustId(@Nullable String string) {
        this.oneTrustId = string;
    }

    @Nullable
    public final String getOneTrustCookie() {
        return this.oneTrustCookie;
    }

    public final void setOneTrustCookie(@Nullable String string) {
        this.oneTrustCookie = string;
    }

    @Nullable
    public final String getQueueMessageId() {
        return this.queueMessageId;
    }

    public final void setQueueMessageId(@Nullable String string) {
        this.queueMessageId = string;
    }

    @Nullable
    public final String component1() {
        return this.sourceChannel;
    }

    @Nullable
    public final Boolean component2() {
        return this.csEst;
    }

    @Nullable
    public final String component3() {
        return this.estSource;
    }

    @Nullable
    public final String component4() {
        return this.scriptVersion;
    }

    @Nullable
    public final String component5() {
        return this.releaseSegment;
    }

    @Nullable
    public final String component6() {
        return this.consentStatus;
    }

    @Nullable
    public final String component7() {
        return this.datasetId;
    }

    @Nullable
    public final PixelSDKProfilingInfoData component8() {
        return this.pixelSdkProfilingInfo;
    }

    @Nullable
    public final EventExperimentDetail component9() {
        return this.experimentDetail;
    }

    @Nullable
    public final String component10() {
        return this.triggerSource;
    }

    @Nullable
    public final String component11() {
        return this.integrationMethod;
    }

    @NotNull
    public final Set<String> component12() {
        return this.tags;
    }

    @Nullable
    public final CustomConversionsInfo component13() {
        return this.customConversionsInfo;
    }

    @Nullable
    public final String component14() {
        return this.sgwDataSourceId;
    }

    @Nullable
    public final String component15() {
        return this.oneTrustId;
    }

    @Nullable
    public final String component16() {
        return this.oneTrustCookie;
    }

    @Nullable
    public final String component17() {
        return this.queueMessageId;
    }

    @NotNull
    public final EventMetaInfoData copy(@JsonProperty(value="source_channel") @Nullable String sourceChannel, @JsonProperty(value="cs_est") @Nullable Boolean csEst, @JsonProperty(value="est_source") @Nullable String estSource, @JsonProperty(value="script_version") @Nullable String scriptVersion, @JsonProperty(value="release_segment") @Nullable String releaseSegment, @JsonProperty(value="consent_status") @Nullable String consentStatus, @JsonProperty(value="dataset_id") @Nullable String datasetId, @JsonProperty(value="pixel_sdk_profiling_info") @Nullable PixelSDKProfilingInfoData pixelSdkProfilingInfo, @JsonProperty(value="experiment_detail") @Nullable EventExperimentDetail experimentDetail, @JsonProperty(value="trigger_source") @Nullable String triggerSource, @JsonProperty(value="integration_method") @Nullable String integrationMethod, @JsonProperty(value="tags") @NotNull Set<String> tags, @JsonProperty(value="custom_conversions_info") @Nullable CustomConversionsInfo customConversionsInfo, @JsonProperty(value="sgw_data_source_id") @Nullable String sgwDataSourceId, @Nullable String oneTrustId, @Nullable String oneTrustCookie, @Nullable String queueMessageId) {
        Intrinsics.checkNotNullParameter(tags, (String)"tags");
        return new EventMetaInfoData(sourceChannel, csEst, estSource, scriptVersion, releaseSegment, consentStatus, datasetId, pixelSdkProfilingInfo, experimentDetail, triggerSource, integrationMethod, tags, customConversionsInfo, sgwDataSourceId, oneTrustId, oneTrustCookie, queueMessageId);
    }

    public static /* synthetic */ EventMetaInfoData copy$default(EventMetaInfoData eventMetaInfoData, String string, Boolean bl, String string2, String string3, String string4, String string5, String string6, PixelSDKProfilingInfoData pixelSDKProfilingInfoData, EventExperimentDetail eventExperimentDetail, String string7, String string8, Set set, CustomConversionsInfo customConversionsInfo, String string9, String string10, String string11, String string12, int n, Object object) {
        if ((n & 1) != 0) {
            string = eventMetaInfoData.sourceChannel;
        }
        if ((n & 2) != 0) {
            bl = eventMetaInfoData.csEst;
        }
        if ((n & 4) != 0) {
            string2 = eventMetaInfoData.estSource;
        }
        if ((n & 8) != 0) {
            string3 = eventMetaInfoData.scriptVersion;
        }
        if ((n & 0x10) != 0) {
            string4 = eventMetaInfoData.releaseSegment;
        }
        if ((n & 0x20) != 0) {
            string5 = eventMetaInfoData.consentStatus;
        }
        if ((n & 0x40) != 0) {
            string6 = eventMetaInfoData.datasetId;
        }
        if ((n & 0x80) != 0) {
            pixelSDKProfilingInfoData = eventMetaInfoData.pixelSdkProfilingInfo;
        }
        if ((n & 0x100) != 0) {
            eventExperimentDetail = eventMetaInfoData.experimentDetail;
        }
        if ((n & 0x200) != 0) {
            string7 = eventMetaInfoData.triggerSource;
        }
        if ((n & 0x400) != 0) {
            string8 = eventMetaInfoData.integrationMethod;
        }
        if ((n & 0x800) != 0) {
            set = eventMetaInfoData.tags;
        }
        if ((n & 0x1000) != 0) {
            customConversionsInfo = eventMetaInfoData.customConversionsInfo;
        }
        if ((n & 0x2000) != 0) {
            string9 = eventMetaInfoData.sgwDataSourceId;
        }
        if ((n & 0x4000) != 0) {
            string10 = eventMetaInfoData.oneTrustId;
        }
        if ((n & 0x8000) != 0) {
            string11 = eventMetaInfoData.oneTrustCookie;
        }
        if ((n & 0x10000) != 0) {
            string12 = eventMetaInfoData.queueMessageId;
        }
        return eventMetaInfoData.copy(string, bl, string2, string3, string4, string5, string6, pixelSDKProfilingInfoData, eventExperimentDetail, string7, string8, set, customConversionsInfo, string9, string10, string11, string12);
    }

    @NotNull
    public String toString() {
        return "EventMetaInfoData(sourceChannel=" + this.sourceChannel + ", csEst=" + this.csEst + ", estSource=" + this.estSource + ", scriptVersion=" + this.scriptVersion + ", releaseSegment=" + this.releaseSegment + ", consentStatus=" + this.consentStatus + ", datasetId=" + this.datasetId + ", pixelSdkProfilingInfo=" + this.pixelSdkProfilingInfo + ", experimentDetail=" + this.experimentDetail + ", triggerSource=" + this.triggerSource + ", integrationMethod=" + this.integrationMethod + ", tags=" + this.tags + ", customConversionsInfo=" + this.customConversionsInfo + ", sgwDataSourceId=" + this.sgwDataSourceId + ", oneTrustId=" + this.oneTrustId + ", oneTrustCookie=" + this.oneTrustCookie + ", queueMessageId=" + this.queueMessageId + ")";
    }

    public int hashCode() {
        int result = this.sourceChannel == null ? 0 : this.sourceChannel.hashCode();
        result = result * 31 + (this.csEst == null ? 0 : ((Object)this.csEst).hashCode());
        result = result * 31 + (this.estSource == null ? 0 : this.estSource.hashCode());
        result = result * 31 + (this.scriptVersion == null ? 0 : this.scriptVersion.hashCode());
        result = result * 31 + (this.releaseSegment == null ? 0 : this.releaseSegment.hashCode());
        result = result * 31 + (this.consentStatus == null ? 0 : this.consentStatus.hashCode());
        result = result * 31 + (this.datasetId == null ? 0 : this.datasetId.hashCode());
        result = result * 31 + (this.pixelSdkProfilingInfo == null ? 0 : this.pixelSdkProfilingInfo.hashCode());
        result = result * 31 + (this.experimentDetail == null ? 0 : this.experimentDetail.hashCode());
        result = result * 31 + (this.triggerSource == null ? 0 : this.triggerSource.hashCode());
        result = result * 31 + (this.integrationMethod == null ? 0 : this.integrationMethod.hashCode());
        result = result * 31 + ((Object)this.tags).hashCode();
        result = result * 31 + (this.customConversionsInfo == null ? 0 : this.customConversionsInfo.hashCode());
        result = result * 31 + (this.sgwDataSourceId == null ? 0 : this.sgwDataSourceId.hashCode());
        result = result * 31 + (this.oneTrustId == null ? 0 : this.oneTrustId.hashCode());
        result = result * 31 + (this.oneTrustCookie == null ? 0 : this.oneTrustCookie.hashCode());
        result = result * 31 + (this.queueMessageId == null ? 0 : this.queueMessageId.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventMetaInfoData)) {
            return false;
        }
        EventMetaInfoData eventMetaInfoData = (EventMetaInfoData)other;
        if (!Intrinsics.areEqual((Object)this.sourceChannel, (Object)eventMetaInfoData.sourceChannel)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.csEst, (Object)eventMetaInfoData.csEst)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.estSource, (Object)eventMetaInfoData.estSource)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.scriptVersion, (Object)eventMetaInfoData.scriptVersion)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.releaseSegment, (Object)eventMetaInfoData.releaseSegment)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.consentStatus, (Object)eventMetaInfoData.consentStatus)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.datasetId, (Object)eventMetaInfoData.datasetId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pixelSdkProfilingInfo, (Object)eventMetaInfoData.pixelSdkProfilingInfo)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.experimentDetail, (Object)eventMetaInfoData.experimentDetail)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.triggerSource, (Object)eventMetaInfoData.triggerSource)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.integrationMethod, (Object)eventMetaInfoData.integrationMethod)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.tags, eventMetaInfoData.tags)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.customConversionsInfo, (Object)eventMetaInfoData.customConversionsInfo)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sgwDataSourceId, (Object)eventMetaInfoData.sgwDataSourceId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.oneTrustId, (Object)eventMetaInfoData.oneTrustId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.oneTrustCookie, (Object)eventMetaInfoData.oneTrustCookie)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.queueMessageId, (Object)eventMetaInfoData.queueMessageId);
    }

    public EventMetaInfoData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventMetaInfoData$Companion;", "", "()V", "signals.cloudbridge.v2.libs.databag.accessor.event-meta-info.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

