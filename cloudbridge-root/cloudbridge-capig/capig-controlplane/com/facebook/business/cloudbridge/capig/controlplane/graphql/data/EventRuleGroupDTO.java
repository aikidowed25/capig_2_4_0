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

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0083\u0001\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010*\u001a\u00020\u000bH\u00d6\u0001J\t\u0010+\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u00a8\u0006,"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventRuleGroupDTO;", "", "pixelId", "", "ruleId", "derivedEventName", "ruleCreationSourceType", "ruleStatusType", "rulePurpose", "transforms", "", "", "condition", "creationSourcePlatform", "creationSourceId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCondition", "()Ljava/lang/String;", "getCreationSourceId", "getCreationSourcePlatform", "getDerivedEventName", "getPixelId", "getRuleCreationSourceType", "getRuleId", "getRulePurpose", "getRuleStatusType", "getTransforms", "()Ljava/util/List;", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class EventRuleGroupDTO {
    @NotNull
    private final String pixelId;
    @NotNull
    private final String ruleId;
    @Nullable
    private final String derivedEventName;
    @Nullable
    private final String ruleCreationSourceType;
    @Nullable
    private final String ruleStatusType;
    @Nullable
    private final String rulePurpose;
    @Nullable
    private final List<Integer> transforms;
    @Nullable
    private final String condition;
    @Nullable
    private final String creationSourcePlatform;
    @Nullable
    private final String creationSourceId;

    public EventRuleGroupDTO(@NotNull String pixelId, @NotNull String ruleId, @Nullable String derivedEventName, @Nullable String ruleCreationSourceType, @Nullable String ruleStatusType, @Nullable String rulePurpose, @Nullable List<Integer> transforms, @Nullable String condition, @Nullable String creationSourcePlatform, @Nullable String creationSourceId) {
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        this.pixelId = pixelId;
        this.ruleId = ruleId;
        this.derivedEventName = derivedEventName;
        this.ruleCreationSourceType = ruleCreationSourceType;
        this.ruleStatusType = ruleStatusType;
        this.rulePurpose = rulePurpose;
        this.transforms = transforms;
        this.condition = condition;
        this.creationSourcePlatform = creationSourcePlatform;
        this.creationSourceId = creationSourceId;
    }

    public /* synthetic */ EventRuleGroupDTO(String string, String string2, String string3, String string4, String string5, String string6, List list, String string7, String string8, String string9, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x100) != 0) {
            string8 = null;
        }
        if ((n & 0x200) != 0) {
            string9 = null;
        }
        this(string, string2, string3, string4, string5, string6, list, string7, string8, string9);
    }

    @NotNull
    public final String getPixelId() {
        return this.pixelId;
    }

    @NotNull
    public final String getRuleId() {
        return this.ruleId;
    }

    @Nullable
    public final String getDerivedEventName() {
        return this.derivedEventName;
    }

    @Nullable
    public final String getRuleCreationSourceType() {
        return this.ruleCreationSourceType;
    }

    @Nullable
    public final String getRuleStatusType() {
        return this.ruleStatusType;
    }

    @Nullable
    public final String getRulePurpose() {
        return this.rulePurpose;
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
        return this.pixelId;
    }

    @NotNull
    public final String component2() {
        return this.ruleId;
    }

    @Nullable
    public final String component3() {
        return this.derivedEventName;
    }

    @Nullable
    public final String component4() {
        return this.ruleCreationSourceType;
    }

    @Nullable
    public final String component5() {
        return this.ruleStatusType;
    }

    @Nullable
    public final String component6() {
        return this.rulePurpose;
    }

    @Nullable
    public final List<Integer> component7() {
        return this.transforms;
    }

    @Nullable
    public final String component8() {
        return this.condition;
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
    public final EventRuleGroupDTO copy(@NotNull String pixelId, @NotNull String ruleId, @Nullable String derivedEventName, @Nullable String ruleCreationSourceType, @Nullable String ruleStatusType, @Nullable String rulePurpose, @Nullable List<Integer> transforms, @Nullable String condition, @Nullable String creationSourcePlatform, @Nullable String creationSourceId) {
        Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        return new EventRuleGroupDTO(pixelId, ruleId, derivedEventName, ruleCreationSourceType, ruleStatusType, rulePurpose, transforms, condition, creationSourcePlatform, creationSourceId);
    }

    public static /* synthetic */ EventRuleGroupDTO copy$default(EventRuleGroupDTO eventRuleGroupDTO, String string, String string2, String string3, String string4, String string5, String string6, List list, String string7, String string8, String string9, int n, Object object) {
        if ((n & 1) != 0) {
            string = eventRuleGroupDTO.pixelId;
        }
        if ((n & 2) != 0) {
            string2 = eventRuleGroupDTO.ruleId;
        }
        if ((n & 4) != 0) {
            string3 = eventRuleGroupDTO.derivedEventName;
        }
        if ((n & 8) != 0) {
            string4 = eventRuleGroupDTO.ruleCreationSourceType;
        }
        if ((n & 0x10) != 0) {
            string5 = eventRuleGroupDTO.ruleStatusType;
        }
        if ((n & 0x20) != 0) {
            string6 = eventRuleGroupDTO.rulePurpose;
        }
        if ((n & 0x40) != 0) {
            list = eventRuleGroupDTO.transforms;
        }
        if ((n & 0x80) != 0) {
            string7 = eventRuleGroupDTO.condition;
        }
        if ((n & 0x100) != 0) {
            string8 = eventRuleGroupDTO.creationSourcePlatform;
        }
        if ((n & 0x200) != 0) {
            string9 = eventRuleGroupDTO.creationSourceId;
        }
        return eventRuleGroupDTO.copy(string, string2, string3, string4, string5, string6, list, string7, string8, string9);
    }

    @NotNull
    public String toString() {
        return "EventRuleGroupDTO(pixelId=" + this.pixelId + ", ruleId=" + this.ruleId + ", derivedEventName=" + this.derivedEventName + ", ruleCreationSourceType=" + this.ruleCreationSourceType + ", ruleStatusType=" + this.ruleStatusType + ", rulePurpose=" + this.rulePurpose + ", transforms=" + this.transforms + ", condition=" + this.condition + ", creationSourcePlatform=" + this.creationSourcePlatform + ", creationSourceId=" + this.creationSourceId + ")";
    }

    public int hashCode() {
        int result = this.pixelId.hashCode();
        result = result * 31 + this.ruleId.hashCode();
        result = result * 31 + (this.derivedEventName == null ? 0 : this.derivedEventName.hashCode());
        result = result * 31 + (this.ruleCreationSourceType == null ? 0 : this.ruleCreationSourceType.hashCode());
        result = result * 31 + (this.ruleStatusType == null ? 0 : this.ruleStatusType.hashCode());
        result = result * 31 + (this.rulePurpose == null ? 0 : this.rulePurpose.hashCode());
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
        if (!(other instanceof EventRuleGroupDTO)) {
            return false;
        }
        EventRuleGroupDTO eventRuleGroupDTO = (EventRuleGroupDTO)other;
        if (!Intrinsics.areEqual((Object)this.pixelId, (Object)eventRuleGroupDTO.pixelId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.ruleId, (Object)eventRuleGroupDTO.ruleId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.derivedEventName, (Object)eventRuleGroupDTO.derivedEventName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.ruleCreationSourceType, (Object)eventRuleGroupDTO.ruleCreationSourceType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.ruleStatusType, (Object)eventRuleGroupDTO.ruleStatusType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.rulePurpose, (Object)eventRuleGroupDTO.rulePurpose)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.transforms, eventRuleGroupDTO.transforms)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.condition, (Object)eventRuleGroupDTO.condition)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.creationSourcePlatform, (Object)eventRuleGroupDTO.creationSourcePlatform)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.creationSourceId, (Object)eventRuleGroupDTO.creationSourceId);
    }
}

