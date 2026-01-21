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
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jo\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/IWLParametersDTO;", "", "pixelId", "", "ruleId", "iwlParameterId", "extractorType", "extractorConfig", "eventType", "domainURI", "creationSourcePlatform", "creationSourceId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCreationSourceId", "()Ljava/lang/String;", "getCreationSourcePlatform", "getDomainURI", "getEventType", "getExtractorConfig", "getExtractorType", "getIwlParameterId", "getPixelId", "getRuleId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class IWLParametersDTO {
    @NotNull
    private final String pixelId;
    @NotNull
    private final String ruleId;
    @NotNull
    private final String iwlParameterId;
    @Nullable
    private final String extractorType;
    @Nullable
    private final String extractorConfig;
    @Nullable
    private final String eventType;
    @Nullable
    private final String domainURI;
    @Nullable
    private final String creationSourcePlatform;
    @Nullable
    private final String creationSourceId;

    public IWLParametersDTO(@NotNull String pixelId, @NotNull String ruleId, @NotNull String iwlParameterId, @Nullable String extractorType, @Nullable String extractorConfig, @Nullable String eventType, @Nullable String domainURI, @Nullable String creationSourcePlatform, @Nullable String creationSourceId) {
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)iwlParameterId, (String)"iwlParameterId");
        this.pixelId = pixelId;
        this.ruleId = ruleId;
        this.iwlParameterId = iwlParameterId;
        this.extractorType = extractorType;
        this.extractorConfig = extractorConfig;
        this.eventType = eventType;
        this.domainURI = domainURI;
        this.creationSourcePlatform = creationSourcePlatform;
        this.creationSourceId = creationSourceId;
    }

    public /* synthetic */ IWLParametersDTO(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x80) != 0) {
            string8 = null;
        }
        if ((n & 0x100) != 0) {
            string9 = null;
        }
        this(string, string2, string3, string4, string5, string6, string7, string8, string9);
    }

    @NotNull
    public final String getPixelId() {
        return this.pixelId;
    }

    @NotNull
    public final String getRuleId() {
        return this.ruleId;
    }

    @NotNull
    public final String getIwlParameterId() {
        return this.iwlParameterId;
    }

    @Nullable
    public final String getExtractorType() {
        return this.extractorType;
    }

    @Nullable
    public final String getExtractorConfig() {
        return this.extractorConfig;
    }

    @Nullable
    public final String getEventType() {
        return this.eventType;
    }

    @Nullable
    public final String getDomainURI() {
        return this.domainURI;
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
        return this.pixelId;
    }

    @NotNull
    public final String component2() {
        return this.ruleId;
    }

    @NotNull
    public final String component3() {
        return this.iwlParameterId;
    }

    @Nullable
    public final String component4() {
        return this.extractorType;
    }

    @Nullable
    public final String component5() {
        return this.extractorConfig;
    }

    @Nullable
    public final String component6() {
        return this.eventType;
    }

    @Nullable
    public final String component7() {
        return this.domainURI;
    }

    @Nullable
    public final String component8() {
        return this.creationSourcePlatform;
    }

    @Nullable
    public final String component9() {
        return this.creationSourceId;
    }

    @NotNull
    public final IWLParametersDTO copy(@NotNull String pixelId, @NotNull String ruleId, @NotNull String iwlParameterId, @Nullable String extractorType, @Nullable String extractorConfig, @Nullable String eventType, @Nullable String domainURI, @Nullable String creationSourcePlatform, @Nullable String creationSourceId) {
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)iwlParameterId, (String)"iwlParameterId");
        return new IWLParametersDTO(pixelId, ruleId, iwlParameterId, extractorType, extractorConfig, eventType, domainURI, creationSourcePlatform, creationSourceId);
    }

    public static /* synthetic */ IWLParametersDTO copy$default(IWLParametersDTO iWLParametersDTO, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, int n, Object object) {
        if ((n & 1) != 0) {
            string = iWLParametersDTO.pixelId;
        }
        if ((n & 2) != 0) {
            string2 = iWLParametersDTO.ruleId;
        }
        if ((n & 4) != 0) {
            string3 = iWLParametersDTO.iwlParameterId;
        }
        if ((n & 8) != 0) {
            string4 = iWLParametersDTO.extractorType;
        }
        if ((n & 0x10) != 0) {
            string5 = iWLParametersDTO.extractorConfig;
        }
        if ((n & 0x20) != 0) {
            string6 = iWLParametersDTO.eventType;
        }
        if ((n & 0x40) != 0) {
            string7 = iWLParametersDTO.domainURI;
        }
        if ((n & 0x80) != 0) {
            string8 = iWLParametersDTO.creationSourcePlatform;
        }
        if ((n & 0x100) != 0) {
            string9 = iWLParametersDTO.creationSourceId;
        }
        return iWLParametersDTO.copy(string, string2, string3, string4, string5, string6, string7, string8, string9);
    }

    @NotNull
    public String toString() {
        return "IWLParametersDTO(pixelId=" + this.pixelId + ", ruleId=" + this.ruleId + ", iwlParameterId=" + this.iwlParameterId + ", extractorType=" + this.extractorType + ", extractorConfig=" + this.extractorConfig + ", eventType=" + this.eventType + ", domainURI=" + this.domainURI + ", creationSourcePlatform=" + this.creationSourcePlatform + ", creationSourceId=" + this.creationSourceId + ")";
    }

    public int hashCode() {
        int result = this.pixelId.hashCode();
        result = result * 31 + this.ruleId.hashCode();
        result = result * 31 + this.iwlParameterId.hashCode();
        result = result * 31 + (this.extractorType == null ? 0 : this.extractorType.hashCode());
        result = result * 31 + (this.extractorConfig == null ? 0 : this.extractorConfig.hashCode());
        result = result * 31 + (this.eventType == null ? 0 : this.eventType.hashCode());
        result = result * 31 + (this.domainURI == null ? 0 : this.domainURI.hashCode());
        result = result * 31 + (this.creationSourcePlatform == null ? 0 : this.creationSourcePlatform.hashCode());
        result = result * 31 + (this.creationSourceId == null ? 0 : this.creationSourceId.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IWLParametersDTO)) {
            return false;
        }
        IWLParametersDTO iWLParametersDTO = (IWLParametersDTO)other;
        if (!Intrinsics.areEqual((Object)this.pixelId, (Object)iWLParametersDTO.pixelId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.ruleId, (Object)iWLParametersDTO.ruleId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.iwlParameterId, (Object)iWLParametersDTO.iwlParameterId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.extractorType, (Object)iWLParametersDTO.extractorType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.extractorConfig, (Object)iWLParametersDTO.extractorConfig)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventType, (Object)iWLParametersDTO.eventType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.domainURI, (Object)iWLParametersDTO.domainURI)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.creationSourcePlatform, (Object)iWLParametersDTO.creationSourcePlatform)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.creationSourceId, (Object)iWLParametersDTO.creationSourceId);
    }
}

