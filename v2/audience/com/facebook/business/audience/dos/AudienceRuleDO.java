/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.dos;

import com.facebook.business.audience.dos.AudienceCriteriaGroupDO;
import com.facebook.business.audience.vos.AudienceCriteriaGroupOperatorVO;
import com.facebook.business.audience.vos.AudienceRuleStatusVO;
import java.time.Instant;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0010H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u00c6\u0003J\t\u0010'\u001a\u00020\nH\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\t\u0010)\u001a\u00020\fH\u00c6\u0003J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003Jw\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u00c6\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010/\u001a\u000200H\u00d6\u0001J\t\u00101\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\r\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019\u00a8\u00062"}, d2={"Lcom/facebook/business/audience/dos/AudienceRuleDO;", "", "id", "", "storeId", "name", "status", "consumerIds", "", "numRecords", "", "lastScannedTimestamp", "Ljava/time/Instant;", "createdOn", "description", "criteriaGroup", "Lcom/facebook/business/audience/dos/AudienceCriteriaGroupDO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JLjava/time/Instant;Ljava/time/Instant;Ljava/lang/String;Lcom/facebook/business/audience/dos/AudienceCriteriaGroupDO;)V", "getConsumerIds", "()Ljava/util/List;", "getCreatedOn", "()Ljava/time/Instant;", "getCriteriaGroup", "()Lcom/facebook/business/audience/dos/AudienceCriteriaGroupDO;", "getDescription", "()Ljava/lang/String;", "getId", "getLastScannedTimestamp", "getName", "getNumRecords", "()J", "getStatus", "getStoreId", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceRuleDO {
    @Nullable
    private final String id;
    @NotNull
    private final String storeId;
    @NotNull
    private final String name;
    @NotNull
    private final String status;
    @NotNull
    private final List<String> consumerIds;
    private final long numRecords;
    @Nullable
    private final Instant lastScannedTimestamp;
    @NotNull
    private final Instant createdOn;
    @NotNull
    private final String description;
    @NotNull
    private final AudienceCriteriaGroupDO criteriaGroup;

    public AudienceRuleDO(@Nullable String id, @NotNull String storeId, @NotNull String name, @NotNull String status, @NotNull List<String> consumerIds, long numRecords, @Nullable Instant lastScannedTimestamp, @NotNull Instant createdOn, @NotNull String description, @NotNull AudienceCriteriaGroupDO criteriaGroup) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter(consumerIds, (String)"consumerIds");
        Intrinsics.checkNotNullParameter((Object)createdOn, (String)"createdOn");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)criteriaGroup, (String)"criteriaGroup");
        this.id = id;
        this.storeId = storeId;
        this.name = name;
        this.status = status;
        this.consumerIds = consumerIds;
        this.numRecords = numRecords;
        this.lastScannedTimestamp = lastScannedTimestamp;
        this.createdOn = createdOn;
        this.description = description;
        this.criteriaGroup = criteriaGroup;
    }

    public /* synthetic */ AudienceRuleDO(String string, String string2, String string3, String string4, List list, long l, Instant instant, Instant instant2, String string5, AudienceCriteriaGroupDO audienceCriteriaGroupDO, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 8) != 0) {
            string4 = AudienceRuleStatusVO.INIT.toString();
        }
        if ((n & 0x20) != 0) {
            l = 0L;
        }
        if ((n & 0x40) != 0) {
            instant = null;
        }
        if ((n & 0x80) != 0) {
            Instant instant3 = Instant.now();
            Intrinsics.checkNotNullExpressionValue((Object)instant3, (String)"now(...)");
            instant2 = instant3;
        }
        if ((n & 0x100) != 0) {
            string5 = "";
        }
        if ((n & 0x200) != 0) {
            audienceCriteriaGroupDO = new AudienceCriteriaGroupDO(AudienceCriteriaGroupOperatorVO.NO_CRITERIA.toString(), CollectionsKt.emptyList());
        }
        this(string, string2, string3, string4, list, l, instant, instant2, string5, audienceCriteriaGroupDO);
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getStoreId() {
        return this.storeId;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final List<String> getConsumerIds() {
        return this.consumerIds;
    }

    public final long getNumRecords() {
        return this.numRecords;
    }

    @Nullable
    public final Instant getLastScannedTimestamp() {
        return this.lastScannedTimestamp;
    }

    @NotNull
    public final Instant getCreatedOn() {
        return this.createdOn;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final AudienceCriteriaGroupDO getCriteriaGroup() {
        return this.criteriaGroup;
    }

    @Nullable
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.storeId;
    }

    @NotNull
    public final String component3() {
        return this.name;
    }

    @NotNull
    public final String component4() {
        return this.status;
    }

    @NotNull
    public final List<String> component5() {
        return this.consumerIds;
    }

    public final long component6() {
        return this.numRecords;
    }

    @Nullable
    public final Instant component7() {
        return this.lastScannedTimestamp;
    }

    @NotNull
    public final Instant component8() {
        return this.createdOn;
    }

    @NotNull
    public final String component9() {
        return this.description;
    }

    @NotNull
    public final AudienceCriteriaGroupDO component10() {
        return this.criteriaGroup;
    }

    @NotNull
    public final AudienceRuleDO copy(@Nullable String id, @NotNull String storeId, @NotNull String name, @NotNull String status, @NotNull List<String> consumerIds, long numRecords, @Nullable Instant lastScannedTimestamp, @NotNull Instant createdOn, @NotNull String description, @NotNull AudienceCriteriaGroupDO criteriaGroup) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)status, (String)"status");
        Intrinsics.checkNotNullParameter(consumerIds, (String)"consumerIds");
        Intrinsics.checkNotNullParameter((Object)createdOn, (String)"createdOn");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)criteriaGroup, (String)"criteriaGroup");
        return new AudienceRuleDO(id, storeId, name, status, consumerIds, numRecords, lastScannedTimestamp, createdOn, description, criteriaGroup);
    }

    public static /* synthetic */ AudienceRuleDO copy$default(AudienceRuleDO audienceRuleDO, String string, String string2, String string3, String string4, List list, long l, Instant instant, Instant instant2, String string5, AudienceCriteriaGroupDO audienceCriteriaGroupDO, int n, Object object) {
        if ((n & 1) != 0) {
            string = audienceRuleDO.id;
        }
        if ((n & 2) != 0) {
            string2 = audienceRuleDO.storeId;
        }
        if ((n & 4) != 0) {
            string3 = audienceRuleDO.name;
        }
        if ((n & 8) != 0) {
            string4 = audienceRuleDO.status;
        }
        if ((n & 0x10) != 0) {
            list = audienceRuleDO.consumerIds;
        }
        if ((n & 0x20) != 0) {
            l = audienceRuleDO.numRecords;
        }
        if ((n & 0x40) != 0) {
            instant = audienceRuleDO.lastScannedTimestamp;
        }
        if ((n & 0x80) != 0) {
            instant2 = audienceRuleDO.createdOn;
        }
        if ((n & 0x100) != 0) {
            string5 = audienceRuleDO.description;
        }
        if ((n & 0x200) != 0) {
            audienceCriteriaGroupDO = audienceRuleDO.criteriaGroup;
        }
        return audienceRuleDO.copy(string, string2, string3, string4, list, l, instant, instant2, string5, audienceCriteriaGroupDO);
    }

    @NotNull
    public String toString() {
        return "AudienceRuleDO(id=" + this.id + ", storeId=" + this.storeId + ", name=" + this.name + ", status=" + this.status + ", consumerIds=" + this.consumerIds + ", numRecords=" + this.numRecords + ", lastScannedTimestamp=" + this.lastScannedTimestamp + ", createdOn=" + this.createdOn + ", description=" + this.description + ", criteriaGroup=" + this.criteriaGroup + ")";
    }

    public int hashCode() {
        int result = this.id == null ? 0 : this.id.hashCode();
        result = result * 31 + this.storeId.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + this.status.hashCode();
        result = result * 31 + ((Object)this.consumerIds).hashCode();
        result = result * 31 + Long.hashCode(this.numRecords);
        result = result * 31 + (this.lastScannedTimestamp == null ? 0 : this.lastScannedTimestamp.hashCode());
        result = result * 31 + this.createdOn.hashCode();
        result = result * 31 + this.description.hashCode();
        result = result * 31 + this.criteriaGroup.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceRuleDO)) {
            return false;
        }
        AudienceRuleDO audienceRuleDO = (AudienceRuleDO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)audienceRuleDO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.storeId, (Object)audienceRuleDO.storeId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)audienceRuleDO.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.status, (Object)audienceRuleDO.status)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.consumerIds, audienceRuleDO.consumerIds)) {
            return false;
        }
        if (this.numRecords != audienceRuleDO.numRecords) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastScannedTimestamp, (Object)audienceRuleDO.lastScannedTimestamp)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdOn, (Object)audienceRuleDO.createdOn)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.description, (Object)audienceRuleDO.description)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.criteriaGroup, (Object)audienceRuleDO.criteriaGroup);
    }
}

