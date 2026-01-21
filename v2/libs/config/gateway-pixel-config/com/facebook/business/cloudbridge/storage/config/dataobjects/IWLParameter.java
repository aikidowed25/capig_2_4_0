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
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLExtractorConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLParameterExtractor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLRuleEventType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010'\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jy\u0010)\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\r\u001a\u00020\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020.H\u00d6\u0001J\t\u0010/\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012\u00a8\u00060"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameter;", "", "iwlParameterId", "", "ruleGroupId", "pixelId", "extractorType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterExtractor;", "extractorConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLExtractorConfig;", "eventType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLRuleEventType;", "domainURI", "creationTime", "creationSourcePlatform", "creationSourceId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterExtractor;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLExtractorConfig;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLRuleEventType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCreationSourceId", "()Ljava/lang/String;", "getCreationSourcePlatform", "getCreationTime", "getDomainURI", "getEventType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLRuleEventType;", "getExtractorConfig", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLExtractorConfig;", "getExtractorType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterExtractor;", "getIwlParameterId", "getPixelId", "getRuleGroupId", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
public final class IWLParameter {
    @NotNull
    private final String iwlParameterId;
    @NotNull
    private final String ruleGroupId;
    @NotNull
    private final String pixelId;
    @Nullable
    private final IWLParameterExtractor extractorType;
    @Nullable
    private final IWLExtractorConfig extractorConfig;
    @Nullable
    private final IWLRuleEventType eventType;
    @Nullable
    private final String domainURI;
    @NotNull
    private final String creationTime;
    @Nullable
    private final String creationSourcePlatform;
    @Nullable
    private final String creationSourceId;

    public IWLParameter(@JsonProperty(value="iwlParameterId") @NotNull String iwlParameterId, @JsonProperty(value="ruleGroupId") @NotNull String ruleGroupId, @JsonProperty(value="pixelId") @NotNull String pixelId, @JsonProperty(value="extractorType") @Nullable IWLParameterExtractor extractorType, @JsonProperty(value="extractorConfig") @Nullable IWLExtractorConfig extractorConfig, @JsonProperty(value="eventType") @Nullable IWLRuleEventType eventType, @JsonProperty(value="domainURI") @Nullable String domainURI, @JsonProperty(value="creationTime") @NotNull String creationTime, @JsonProperty(value="creationSourcePlatform") @Nullable String creationSourcePlatform, @JsonProperty(value="creationSourceId") @Nullable String creationSourceId) {
        Intrinsics.checkNotNullParameter((Object)iwlParameterId, (String)"iwlParameterId");
        Intrinsics.checkNotNullParameter((Object)ruleGroupId, (String)"ruleGroupId");
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        Intrinsics.checkNotNullParameter((Object)creationTime, (String)"creationTime");
        this.iwlParameterId = iwlParameterId;
        this.ruleGroupId = ruleGroupId;
        this.pixelId = pixelId;
        this.extractorType = extractorType;
        this.extractorConfig = extractorConfig;
        this.eventType = eventType;
        this.domainURI = domainURI;
        this.creationTime = creationTime;
        this.creationSourcePlatform = creationSourcePlatform;
        this.creationSourceId = creationSourceId;
    }

    public /* synthetic */ IWLParameter(String string, String string2, String string3, IWLParameterExtractor iWLParameterExtractor, IWLExtractorConfig iWLExtractorConfig, IWLRuleEventType iWLRuleEventType, String string4, String string5, String string6, String string7, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            iWLParameterExtractor = null;
        }
        if ((n & 0x10) != 0) {
            iWLExtractorConfig = null;
        }
        if ((n & 0x20) != 0) {
            iWLRuleEventType = null;
        }
        if ((n & 0x40) != 0) {
            string4 = null;
        }
        if ((n & 0x100) != 0) {
            string6 = null;
        }
        if ((n & 0x200) != 0) {
            string7 = null;
        }
        this(string, string2, string3, iWLParameterExtractor, iWLExtractorConfig, iWLRuleEventType, string4, string5, string6, string7);
    }

    @NotNull
    public final String getIwlParameterId() {
        return this.iwlParameterId;
    }

    @NotNull
    public final String getRuleGroupId() {
        return this.ruleGroupId;
    }

    @NotNull
    public final String getPixelId() {
        return this.pixelId;
    }

    @Nullable
    public final IWLParameterExtractor getExtractorType() {
        return this.extractorType;
    }

    @Nullable
    public final IWLExtractorConfig getExtractorConfig() {
        return this.extractorConfig;
    }

    @Nullable
    public final IWLRuleEventType getEventType() {
        return this.eventType;
    }

    @Nullable
    public final String getDomainURI() {
        return this.domainURI;
    }

    @NotNull
    public final String getCreationTime() {
        return this.creationTime;
    }

    @Nullable
    public final String getCreationSourcePlatform() {
        return this.creationSourcePlatform;
    }

    @Nullable
    public final String getCreationSourceId() {
        return this.creationSourceId;
    }

    @NotNull
    public final String component1() {
        return this.iwlParameterId;
    }

    @NotNull
    public final String component2() {
        return this.ruleGroupId;
    }

    @NotNull
    public final String component3() {
        return this.pixelId;
    }

    @Nullable
    public final IWLParameterExtractor component4() {
        return this.extractorType;
    }

    @Nullable
    public final IWLExtractorConfig component5() {
        return this.extractorConfig;
    }

    @Nullable
    public final IWLRuleEventType component6() {
        return this.eventType;
    }

    @Nullable
    public final String component7() {
        return this.domainURI;
    }

    @NotNull
    public final String component8() {
        return this.creationTime;
    }

    @Nullable
    public final String component9() {
        return this.creationSourcePlatform;
    }

    @Nullable
    public final String component10() {
        return this.creationSourceId;
    }

    @NotNull
    public final IWLParameter copy(@JsonProperty(value="iwlParameterId") @NotNull String iwlParameterId, @JsonProperty(value="ruleGroupId") @NotNull String ruleGroupId, @JsonProperty(value="pixelId") @NotNull String pixelId, @JsonProperty(value="extractorType") @Nullable IWLParameterExtractor extractorType, @JsonProperty(value="extractorConfig") @Nullable IWLExtractorConfig extractorConfig, @JsonProperty(value="eventType") @Nullable IWLRuleEventType eventType, @JsonProperty(value="domainURI") @Nullable String domainURI, @JsonProperty(value="creationTime") @NotNull String creationTime, @JsonProperty(value="creationSourcePlatform") @Nullable String creationSourcePlatform, @JsonProperty(value="creationSourceId") @Nullable String creationSourceId) {
        Intrinsics.checkNotNullParameter((Object)iwlParameterId, (String)"iwlParameterId");
        Intrinsics.checkNotNullParameter((Object)ruleGroupId, (String)"ruleGroupId");
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        Intrinsics.checkNotNullParameter((Object)creationTime, (String)"creationTime");
        return new IWLParameter(iwlParameterId, ruleGroupId, pixelId, extractorType, extractorConfig, eventType, domainURI, creationTime, creationSourcePlatform, creationSourceId);
    }

    public static /* synthetic */ IWLParameter copy$default(IWLParameter iWLParameter, String string, String string2, String string3, IWLParameterExtractor iWLParameterExtractor, IWLExtractorConfig iWLExtractorConfig, IWLRuleEventType iWLRuleEventType, String string4, String string5, String string6, String string7, int n, Object object) {
        if ((n & 1) != 0) {
            string = iWLParameter.iwlParameterId;
        }
        if ((n & 2) != 0) {
            string2 = iWLParameter.ruleGroupId;
        }
        if ((n & 4) != 0) {
            string3 = iWLParameter.pixelId;
        }
        if ((n & 8) != 0) {
            iWLParameterExtractor = iWLParameter.extractorType;
        }
        if ((n & 0x10) != 0) {
            iWLExtractorConfig = iWLParameter.extractorConfig;
        }
        if ((n & 0x20) != 0) {
            iWLRuleEventType = iWLParameter.eventType;
        }
        if ((n & 0x40) != 0) {
            string4 = iWLParameter.domainURI;
        }
        if ((n & 0x80) != 0) {
            string5 = iWLParameter.creationTime;
        }
        if ((n & 0x100) != 0) {
            string6 = iWLParameter.creationSourcePlatform;
        }
        if ((n & 0x200) != 0) {
            string7 = iWLParameter.creationSourceId;
        }
        return iWLParameter.copy(string, string2, string3, iWLParameterExtractor, iWLExtractorConfig, iWLRuleEventType, string4, string5, string6, string7);
    }

    @NotNull
    public String toString() {
        return "IWLParameter(iwlParameterId=" + this.iwlParameterId + ", ruleGroupId=" + this.ruleGroupId + ", pixelId=" + this.pixelId + ", extractorType=" + this.extractorType + ", extractorConfig=" + this.extractorConfig + ", eventType=" + this.eventType + ", domainURI=" + this.domainURI + ", creationTime=" + this.creationTime + ", creationSourcePlatform=" + this.creationSourcePlatform + ", creationSourceId=" + this.creationSourceId + ")";
    }

    public int hashCode() {
        int result = this.iwlParameterId.hashCode();
        result = result * 31 + this.ruleGroupId.hashCode();
        result = result * 31 + this.pixelId.hashCode();
        result = result * 31 + (this.extractorType == null ? 0 : this.extractorType.hashCode());
        result = result * 31 + (this.extractorConfig == null ? 0 : this.extractorConfig.hashCode());
        result = result * 31 + (this.eventType == null ? 0 : this.eventType.hashCode());
        result = result * 31 + (this.domainURI == null ? 0 : this.domainURI.hashCode());
        result = result * 31 + this.creationTime.hashCode();
        result = result * 31 + (this.creationSourcePlatform == null ? 0 : this.creationSourcePlatform.hashCode());
        result = result * 31 + (this.creationSourceId == null ? 0 : this.creationSourceId.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IWLParameter)) {
            return false;
        }
        IWLParameter iWLParameter = (IWLParameter)other;
        if (!Intrinsics.areEqual((Object)this.iwlParameterId, (Object)iWLParameter.iwlParameterId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.ruleGroupId, (Object)iWLParameter.ruleGroupId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pixelId, (Object)iWLParameter.pixelId)) {
            return false;
        }
        if (this.extractorType != iWLParameter.extractorType) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.extractorConfig, (Object)iWLParameter.extractorConfig)) {
            return false;
        }
        if (this.eventType != iWLParameter.eventType) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.domainURI, (Object)iWLParameter.domainURI)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.creationTime, (Object)iWLParameter.creationTime)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.creationSourcePlatform, (Object)iWLParameter.creationSourcePlatform)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.creationSourceId, (Object)iWLParameter.creationSourceId);
    }
}

