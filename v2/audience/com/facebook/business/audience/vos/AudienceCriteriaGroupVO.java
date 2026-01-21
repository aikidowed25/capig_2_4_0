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

import com.facebook.business.audience.vos.AudienceCriteriaGroupOperatorVO;
import com.facebook.business.audience.vos.AudienceCriteriaVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/audience/vos/AudienceCriteriaGroupVO;", "", "operator", "Lcom/facebook/business/audience/vos/AudienceCriteriaGroupOperatorVO;", "criteriaList", "", "Lcom/facebook/business/audience/vos/AudienceCriteriaVO;", "(Lcom/facebook/business/audience/vos/AudienceCriteriaGroupOperatorVO;Ljava/util/List;)V", "getCriteriaList", "()Ljava/util/List;", "getOperator", "()Lcom/facebook/business/audience/vos/AudienceCriteriaGroupOperatorVO;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceCriteriaGroupVO {
    @NotNull
    private final AudienceCriteriaGroupOperatorVO operator;
    @NotNull
    private final List<AudienceCriteriaVO> criteriaList;

    public AudienceCriteriaGroupVO(@NotNull AudienceCriteriaGroupOperatorVO operator, @NotNull List<AudienceCriteriaVO> criteriaList) {
        Intrinsics.checkNotNullParameter((Object)((Object)operator), (String)"operator");
        Intrinsics.checkNotNullParameter(criteriaList, (String)"criteriaList");
        this.operator = operator;
        this.criteriaList = criteriaList;
    }

    @NotNull
    public final AudienceCriteriaGroupOperatorVO getOperator() {
        return this.operator;
    }

    @NotNull
    public final List<AudienceCriteriaVO> getCriteriaList() {
        return this.criteriaList;
    }

    @NotNull
    public final AudienceCriteriaGroupOperatorVO component1() {
        return this.operator;
    }

    @NotNull
    public final List<AudienceCriteriaVO> component2() {
        return this.criteriaList;
    }

    @NotNull
    public final AudienceCriteriaGroupVO copy(@NotNull AudienceCriteriaGroupOperatorVO operator, @NotNull List<AudienceCriteriaVO> criteriaList) {
        Intrinsics.checkNotNullParameter((Object)((Object)operator), (String)"operator");
        Intrinsics.checkNotNullParameter(criteriaList, (String)"criteriaList");
        return new AudienceCriteriaGroupVO(operator, criteriaList);
    }

    public static /* synthetic */ AudienceCriteriaGroupVO copy$default(AudienceCriteriaGroupVO audienceCriteriaGroupVO, AudienceCriteriaGroupOperatorVO audienceCriteriaGroupOperatorVO, List list, int n, Object object) {
        if ((n & 1) != 0) {
            audienceCriteriaGroupOperatorVO = audienceCriteriaGroupVO.operator;
        }
        if ((n & 2) != 0) {
            list = audienceCriteriaGroupVO.criteriaList;
        }
        return audienceCriteriaGroupVO.copy(audienceCriteriaGroupOperatorVO, list);
    }

    @NotNull
    public String toString() {
        return "AudienceCriteriaGroupVO(operator=" + this.operator + ", criteriaList=" + this.criteriaList + ")";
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
        if (!(other instanceof AudienceCriteriaGroupVO)) {
            return false;
        }
        AudienceCriteriaGroupVO audienceCriteriaGroupVO = (AudienceCriteriaGroupVO)other;
        if (this.operator != audienceCriteriaGroupVO.operator) {
            return false;
        }
        return Intrinsics.areEqual(this.criteriaList, audienceCriteriaGroupVO.criteriaList);
    }
}

