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

import com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleCreationSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleStatusType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventRuleType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.IWLRuleEventType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0014J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\u0011\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u008d\u0001\u00101\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0003\u0010\r\u001a\u00020\u00032\u0010\b\u0003\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00105\u001a\u00020\u0010H\u00d6\u0001J\t\u00106\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%\u00a8\u00067"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventRuleGroups;", "", "ruleGroupId", "", "pixelId", "derivedEventName", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLRuleEventType;", "ruleCreationSourceType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventRuleCreationSourceType;", "ruleStatusType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventRuleStatusType;", "rulePurpose", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventRuleType;", "creationTime", "transforms", "", "", "condition", "creationSourcePlatform", "creationSourceId", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLRuleEventType;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventRuleCreationSourceType;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventRuleStatusType;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventRuleType;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCondition", "()Ljava/lang/String;", "getCreationSourceId", "getCreationSourcePlatform", "getCreationTime", "getDerivedEventName", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLRuleEventType;", "getPixelId", "getRuleCreationSourceType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventRuleCreationSourceType;", "getRuleGroupId", "getRulePurpose", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventRuleType;", "getRuleStatusType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventRuleStatusType;", "getTransforms", "()Ljava/util/List;", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
public final class EventRuleGroups {
    @NotNull
    private final String ruleGroupId;
    @NotNull
    private final String pixelId;
    @Nullable
    private final IWLRuleEventType derivedEventName;
    @Nullable
    private final EventRuleCreationSourceType ruleCreationSourceType;
    @Nullable
    private final EventRuleStatusType ruleStatusType;
    @Nullable
    private final EventRuleType rulePurpose;
    @NotNull
    private final String creationTime;
    @Nullable
    private final List<Integer> transforms;
    @Nullable
    private final String condition;
    @Nullable
    private final String creationSourcePlatform;
    @Nullable
    private final String creationSourceId;

    public EventRuleGroups(@JsonProperty(value="ruleGroupId") @NotNull String ruleGroupId, @JsonProperty(value="pixelId") @NotNull String pixelId, @JsonProperty(value="derivedEventName") @Nullable IWLRuleEventType derivedEventName, @JsonProperty(value="ruleCreationSourceType") @Nullable EventRuleCreationSourceType ruleCreationSourceType, @JsonProperty(value="ruleStatusType") @Nullable EventRuleStatusType ruleStatusType, @JsonProperty(value="rulePurpose") @Nullable EventRuleType rulePurpose, @JsonProperty(value="creationTime") @NotNull String creationTime, @JsonProperty(value="transforms") @Nullable List<Integer> transforms, @JsonProperty(value="condition") @Nullable String condition, @JsonProperty(value="creationSourcePlatform") @Nullable String creationSourcePlatform, @JsonProperty(value="creationSourceId") @Nullable String creationSourceId) {
        Intrinsics.checkNotNullParameter((Object)ruleGroupId, (String)"ruleGroupId");
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        Intrinsics.checkNotNullParameter((Object)creationTime, (String)"creationTime");
        this.ruleGroupId = ruleGroupId;
        this.pixelId = pixelId;
        this.derivedEventName = derivedEventName;
        this.ruleCreationSourceType = ruleCreationSourceType;
        this.ruleStatusType = ruleStatusType;
        this.rulePurpose = rulePurpose;
        this.creationTime = creationTime;
        this.transforms = transforms;
        this.condition = condition;
        this.creationSourcePlatform = creationSourcePlatform;
        this.creationSourceId = creationSourceId;
    }

    public /* synthetic */ EventRuleGroups(String string, String string2, IWLRuleEventType iWLRuleEventType, EventRuleCreationSourceType eventRuleCreationSourceType, EventRuleStatusType eventRuleStatusType, EventRuleType eventRuleType, String string3, List list, String string4, String string5, String string6, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            iWLRuleEventType = null;
        }
        if ((n & 8) != 0) {
            eventRuleCreationSourceType = null;
        }
        if ((n & 0x10) != 0) {
            eventRuleStatusType = null;
        }
        if ((n & 0x20) != 0) {
            eventRuleType = null;
        }
        if ((n & 0x80) != 0) {
            list = null;
        }
        if ((n & 0x100) != 0) {
            string4 = null;
        }
        if ((n & 0x200) != 0) {
            string5 = null;
        }
        if ((n & 0x400) != 0) {
            string6 = null;
        }
        this(string, string2, iWLRuleEventType, eventRuleCreationSourceType, eventRuleStatusType, eventRuleType, string3, list, string4, string5, string6);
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
    public final IWLRuleEventType getDerivedEventName() {
        return this.derivedEventName;
    }

    @Nullable
    public final EventRuleCreationSourceType getRuleCreationSourceType() {
        return this.ruleCreationSourceType;
    }

    @Nullable
    public final EventRuleStatusType getRuleStatusType() {
        return this.ruleStatusType;
    }

    @Nullable
    public final EventRuleType getRulePurpose() {
        return this.rulePurpose;
    }

    @NotNull
    public final String getCreationTime() {
        return this.creationTime;
    }

    @Nullable
    public final List<Integer> getTransforms() {
        return this.transforms;
    }

    @Nullable
    public final String getCondition() {
        return this.condition;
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
        return this.ruleGroupId;
    }

    @NotNull
    public final String component2() {
        return this.pixelId;
    }

    @Nullable
    public final IWLRuleEventType component3() {
        return this.derivedEventName;
    }

    @Nullable
    public final EventRuleCreationSourceType component4() {
        return this.ruleCreationSourceType;
    }

    @Nullable
    public final EventRuleStatusType component5() {
        return this.ruleStatusType;
    }

    @Nullable
    public final EventRuleType component6() {
        return this.rulePurpose;
    }

    @NotNull
    public final String component7() {
        return this.creationTime;
    }

    @Nullable
    public final List<Integer> component8() {
        return this.transforms;
    }

    @Nullable
    public final String component9() {
        return this.condition;
    }

    @Nullable
    public final String component10() {
        return this.creationSourcePlatform;
    }

    @Nullable
    public final String component11() {
        return this.creationSourceId;
    }

    @NotNull
    public final EventRuleGroups copy(@JsonProperty(value="ruleGroupId") @NotNull String ruleGroupId, @JsonProperty(value="pixelId") @NotNull String pixelId, @JsonProperty(value="derivedEventName") @Nullable IWLRuleEventType derivedEventName, @JsonProperty(value="ruleCreationSourceType") @Nullable EventRuleCreationSourceType ruleCreationSourceType, @JsonProperty(value="ruleStatusType") @Nullable EventRuleStatusType ruleStatusType, @JsonProperty(value="rulePurpose") @Nullable EventRuleType rulePurpose, @JsonProperty(value="creationTime") @NotNull String creationTime, @JsonProperty(value="transforms") @Nullable List<Integer> transforms, @JsonProperty(value="condition") @Nullable String condition, @JsonProperty(value="creationSourcePlatform") @Nullable String creationSourcePlatform, @JsonProperty(value="creationSourceId") @Nullable String creationSourceId) {
        Intrinsics.checkNotNullParameter((Object)ruleGroupId, (String)"ruleGroupId");
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        Intrinsics.checkNotNullParameter((Object)creationTime, (String)"creationTime");
        return new EventRuleGroups(ruleGroupId, pixelId, derivedEventName, ruleCreationSourceType, ruleStatusType, rulePurpose, creationTime, transforms, condition, creationSourcePlatform, creationSourceId);
    }

    public static /* synthetic */ EventRuleGroups copy$default(EventRuleGroups eventRuleGroups, String string, String string2, IWLRuleEventType iWLRuleEventType, EventRuleCreationSourceType eventRuleCreationSourceType, EventRuleStatusType eventRuleStatusType, EventRuleType eventRuleType, String string3, List list, String string4, String string5, String string6, int n, Object object) {
        if ((n & 1) != 0) {
            string = eventRuleGroups.ruleGroupId;
        }
        if ((n & 2) != 0) {
            string2 = eventRuleGroups.pixelId;
        }
        if ((n & 4) != 0) {
            iWLRuleEventType = eventRuleGroups.derivedEventName;
        }
        if ((n & 8) != 0) {
            eventRuleCreationSourceType = eventRuleGroups.ruleCreationSourceType;
        }
        if ((n & 0x10) != 0) {
            eventRuleStatusType = eventRuleGroups.ruleStatusType;
        }
        if ((n & 0x20) != 0) {
            eventRuleType = eventRuleGroups.rulePurpose;
        }
        if ((n & 0x40) != 0) {
            string3 = eventRuleGroups.creationTime;
        }
        if ((n & 0x80) != 0) {
            list = eventRuleGroups.transforms;
        }
        if ((n & 0x100) != 0) {
            string4 = eventRuleGroups.condition;
        }
        if ((n & 0x200) != 0) {
            string5 = eventRuleGroups.creationSourcePlatform;
        }
        if ((n & 0x400) != 0) {
            string6 = eventRuleGroups.creationSourceId;
        }
        return eventRuleGroups.copy(string, string2, iWLRuleEventType, eventRuleCreationSourceType, eventRuleStatusType, eventRuleType, string3, list, string4, string5, string6);
    }

    @NotNull
    public String toString() {
        return "EventRuleGroups(ruleGroupId=" + this.ruleGroupId + ", pixelId=" + this.pixelId + ", derivedEventName=" + this.derivedEventName + ", ruleCreationSourceType=" + this.ruleCreationSourceType + ", ruleStatusType=" + this.ruleStatusType + ", rulePurpose=" + this.rulePurpose + ", creationTime=" + this.creationTime + ", transforms=" + this.transforms + ", condition=" + this.condition + ", creationSourcePlatform=" + this.creationSourcePlatform + ", creationSourceId=" + this.creationSourceId + ")";
    }

    public int hashCode() {
        int result = this.ruleGroupId.hashCode();
        result = result * 31 + this.pixelId.hashCode();
        result = result * 31 + (this.derivedEventName == null ? 0 : this.derivedEventName.hashCode());
        result = result * 31 + (this.ruleCreationSourceType == null ? 0 : this.ruleCreationSourceType.hashCode());
        result = result * 31 + (this.ruleStatusType == null ? 0 : this.ruleStatusType.hashCode());
        result = result * 31 + (this.rulePurpose == null ? 0 : this.rulePurpose.hashCode());
        result = result * 31 + this.creationTime.hashCode();
        result = result * 31 + (this.transforms == null ? 0 : ((Object)this.transforms).hashCode());
        result = result * 31 + (this.condition == null ? 0 : this.condition.hashCode());
        result = result * 31 + (this.creationSourcePlatform == null ? 0 : this.creationSourcePlatform.hashCode());
        result = result * 31 + (this.creationSourceId == null ? 0 : this.creationSourceId.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventRuleGroups)) {
            return false;
        }
        EventRuleGroups eventRuleGroups = (EventRuleGroups)other;
        if (!Intrinsics.areEqual((Object)this.ruleGroupId, (Object)eventRuleGroups.ruleGroupId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pixelId, (Object)eventRuleGroups.pixelId)) {
            return false;
        }
        if (this.derivedEventName != eventRuleGroups.derivedEventName) {
            return false;
        }
        if (this.ruleCreationSourceType != eventRuleGroups.ruleCreationSourceType) {
            return false;
        }
        if (this.ruleStatusType != eventRuleGroups.ruleStatusType) {
            return false;
        }
        if (this.rulePurpose != eventRuleGroups.rulePurpose) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.creationTime, (Object)eventRuleGroups.creationTime)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.transforms, eventRuleGroups.transforms)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.condition, (Object)eventRuleGroups.condition)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.creationSourcePlatform, (Object)eventRuleGroups.creationSourcePlatform)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.creationSourceId, (Object)eventRuleGroups.creationSourceId);
    }
}

