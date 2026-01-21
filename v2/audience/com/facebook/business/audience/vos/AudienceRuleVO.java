/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.vos;

import com.facebook.business.audience.vos.AudienceCriteriaGroupVO;
import com.facebook.business.audience.vos.AudienceRuleStatusVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u00c6\u0003J\t\u0010\"\u001a\u00020\u000bH\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u000eH\u00c6\u0003J_\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eH\u00c6\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010)\u001a\u00020*H\u00d6\u0001J\t\u0010+\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015\u00a8\u0006,"}, d2={"Lcom/facebook/business/audience/vos/AudienceRuleVO;", "", "id", "", "storeId", "name", "status", "Lcom/facebook/business/audience/vos/AudienceRuleStatusVO;", "consumerIds", "", "numRecords", "", "description", "criteriaGroup", "Lcom/facebook/business/audience/vos/AudienceCriteriaGroupVO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/audience/vos/AudienceRuleStatusVO;Ljava/util/List;JLjava/lang/String;Lcom/facebook/business/audience/vos/AudienceCriteriaGroupVO;)V", "getConsumerIds", "()Ljava/util/List;", "getCriteriaGroup", "()Lcom/facebook/business/audience/vos/AudienceCriteriaGroupVO;", "getDescription", "()Ljava/lang/String;", "getId", "getName", "getNumRecords", "()J", "getStatus", "()Lcom/facebook/business/audience/vos/AudienceRuleStatusVO;", "getStoreId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceRuleVO {
    @NotNull
    private final String id;
    @NotNull
    private final String storeId;
    @NotNull
    private final String name;
    @NotNull
    private final AudienceRuleStatusVO status;
    @NotNull
    private final List<String> consumerIds;
    private final long numRecords;
    @NotNull
    private final String description;
    @NotNull
    private final AudienceCriteriaGroupVO criteriaGroup;

    public AudienceRuleVO(@NotNull String id, @NotNull String storeId, @NotNull String name, @NotNull AudienceRuleStatusVO status, @NotNull List<String> consumerIds, long numRecords, @NotNull String description, @NotNull AudienceCriteriaGroupVO criteriaGroup) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter(consumerIds, (String)"consumerIds");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)criteriaGroup, (String)"criteriaGroup");
        this.id = id;
        this.storeId = storeId;
        this.name = name;
        this.status = status;
        this.consumerIds = consumerIds;
        this.numRecords = numRecords;
        this.description = description;
        this.criteriaGroup = criteriaGroup;
    }

    @NotNull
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
    public final AudienceRuleStatusVO getStatus() {
        return this.status;
    }

    @NotNull
    public final List<String> getConsumerIds() {
        return this.consumerIds;
    }

    public final long getNumRecords() {
        return this.numRecords;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final AudienceCriteriaGroupVO getCriteriaGroup() {
        return this.criteriaGroup;
    }

    @NotNull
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
    public final AudienceRuleStatusVO component4() {
        return this.status;
    }

    @NotNull
    public final List<String> component5() {
        return this.consumerIds;
    }

    public final long component6() {
        return this.numRecords;
    }

    @NotNull
    public final String component7() {
        return this.description;
    }

    @NotNull
    public final AudienceCriteriaGroupVO component8() {
        return this.criteriaGroup;
    }

    @NotNull
    public final AudienceRuleVO copy(@NotNull String id, @NotNull String storeId, @NotNull String name, @NotNull AudienceRuleStatusVO status, @NotNull List<String> consumerIds, long numRecords, @NotNull String description, @NotNull AudienceCriteriaGroupVO criteriaGroup) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter(consumerIds, (String)"consumerIds");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)criteriaGroup, (String)"criteriaGroup");
        return new AudienceRuleVO(id, storeId, name, status, consumerIds, numRecords, description, criteriaGroup);
    }

    public static /* synthetic */ AudienceRuleVO copy$default(AudienceRuleVO audienceRuleVO, String string, String string2, String string3, AudienceRuleStatusVO audienceRuleStatusVO, List list, long l, String string4, AudienceCriteriaGroupVO audienceCriteriaGroupVO, int n, Object object) {
        if ((n & 1) != 0) {
            string = audienceRuleVO.id;
        }
        if ((n & 2) != 0) {
            string2 = audienceRuleVO.storeId;
        }
        if ((n & 4) != 0) {
            string3 = audienceRuleVO.name;
        }
        if ((n & 8) != 0) {
            audienceRuleStatusVO = audienceRuleVO.status;
        }
        if ((n & 0x10) != 0) {
            list = audienceRuleVO.consumerIds;
        }
        if ((n & 0x20) != 0) {
            l = audienceRuleVO.numRecords;
        }
        if ((n & 0x40) != 0) {
            string4 = audienceRuleVO.description;
        }
        if ((n & 0x80) != 0) {
            audienceCriteriaGroupVO = audienceRuleVO.criteriaGroup;
        }
        return audienceRuleVO.copy(string, string2, string3, audienceRuleStatusVO, list, l, string4, audienceCriteriaGroupVO);
    }

    @NotNull
    public String toString() {
        return "AudienceRuleVO(id=" + this.id + ", storeId=" + this.storeId + ", name=" + this.name + ", status=" + this.status + ", consumerIds=" + this.consumerIds + ", numRecords=" + this.numRecords + ", description=" + this.description + ", criteriaGroup=" + this.criteriaGroup + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.storeId.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + this.status.hashCode();
        result = result * 31 + ((Object)this.consumerIds).hashCode();
        result = result * 31 + Long.hashCode(this.numRecords);
        result = result * 31 + this.description.hashCode();
        result = result * 31 + this.criteriaGroup.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceRuleVO)) {
            return false;
        }
        AudienceRuleVO audienceRuleVO = (AudienceRuleVO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)audienceRuleVO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.storeId, (Object)audienceRuleVO.storeId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)audienceRuleVO.name)) {
            return false;
        }
        if (this.status != audienceRuleVO.status) {
            return false;
        }
        if (!Intrinsics.areEqual(this.consumerIds, audienceRuleVO.consumerIds)) {
            return false;
        }
        if (this.numRecords != audienceRuleVO.numRecords) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.description, (Object)audienceRuleVO.description)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.criteriaGroup, (Object)audienceRuleVO.criteriaGroup);
    }
}

