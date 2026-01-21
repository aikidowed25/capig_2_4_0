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
package com.facebook.business.audience.dos;

import com.facebook.business.audience.dos.AudienceCriteriaDO;
import com.facebook.business.audience.vos.AudienceCriteriaGroupOperatorVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/audience/dos/AudienceCriteriaGroupDO;", "", "operator", "", "criteriaList", "", "Lcom/facebook/business/audience/dos/AudienceCriteriaDO;", "(Ljava/lang/String;Ljava/util/List;)V", "getCriteriaList", "()Ljava/util/List;", "getOperator", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceCriteriaGroupDO {
    @NotNull
    private final String operator;
    @NotNull
    private final List<AudienceCriteriaDO> criteriaList;

    public AudienceCriteriaGroupDO(@NotNull String operator, @NotNull List<AudienceCriteriaDO> criteriaList) {
        Intrinsics.checkNotNullParameter((Object)operator, (String)"operator");
        Intrinsics.checkNotNullParameter(criteriaList, (String)"criteriaList");
        this.operator = operator;
        this.criteriaList = criteriaList;
    }

    public /* synthetic */ AudienceCriteriaGroupDO(String string, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = AudienceCriteriaGroupOperatorVO.NO_CRITERIA.toString();
        }
        this(string, list);
    }

    @NotNull
    public final String getOperator() {
        return this.operator;
    }

    @NotNull
    public final List<AudienceCriteriaDO> getCriteriaList() {
        return this.criteriaList;
    }

    @NotNull
    public final String component1() {
        return this.operator;
    }

    @NotNull
    public final List<AudienceCriteriaDO> component2() {
        return this.criteriaList;
    }

    @NotNull
    public final AudienceCriteriaGroupDO copy(@NotNull String operator, @NotNull List<AudienceCriteriaDO> criteriaList) {
        Intrinsics.checkNotNullParameter((Object)operator, (String)"operator");
        Intrinsics.checkNotNullParameter(criteriaList, (String)"criteriaList");
        return new AudienceCriteriaGroupDO(operator, criteriaList);
    }

    public static /* synthetic */ AudienceCriteriaGroupDO copy$default(AudienceCriteriaGroupDO audienceCriteriaGroupDO, String string, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = audienceCriteriaGroupDO.operator;
        }
        if ((n & 2) != 0) {
            list = audienceCriteriaGroupDO.criteriaList;
        }
        return audienceCriteriaGroupDO.copy(string, list);
    }

    @NotNull
    public String toString() {
        return "AudienceCriteriaGroupDO(operator=" + this.operator + ", criteriaList=" + this.criteriaList + ")";
    }

    public int hashCode() {
        int result = this.operator.hashCode();
        result = result * 31 + ((Object)this.criteriaList).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceCriteriaGroupDO)) {
            return false;
        }
        AudienceCriteriaGroupDO audienceCriteriaGroupDO = (AudienceCriteriaGroupDO)other;
        if (!Intrinsics.areEqual((Object)this.operator, (Object)audienceCriteriaGroupDO.operator)) {
            return false;
        }
        return Intrinsics.areEqual(this.criteriaList, audienceCriteriaGroupDO.criteriaList);
    }
}

