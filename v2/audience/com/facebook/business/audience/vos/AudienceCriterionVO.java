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

import com.facebook.business.audience.vos.AudienceCriterionOperatorVO;
import com.facebook.business.audience.vos.AudienceCriterionTypeVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/audience/vos/AudienceCriterionVO;", "", "type", "Lcom/facebook/business/audience/vos/AudienceCriterionTypeVO;", "operator", "Lcom/facebook/business/audience/vos/AudienceCriterionOperatorVO;", "value", "", "(Lcom/facebook/business/audience/vos/AudienceCriterionTypeVO;Lcom/facebook/business/audience/vos/AudienceCriterionOperatorVO;Ljava/lang/String;)V", "getOperator", "()Lcom/facebook/business/audience/vos/AudienceCriterionOperatorVO;", "getType", "()Lcom/facebook/business/audience/vos/AudienceCriterionTypeVO;", "getValue", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceCriterionVO {
    @NotNull
    private final AudienceCriterionTypeVO type;
    @NotNull
    private final AudienceCriterionOperatorVO operator;
    @NotNull
    private final String value;

    public AudienceCriterionVO(@NotNull AudienceCriterionTypeVO type, @NotNull AudienceCriterionOperatorVO operator, @NotNull String value) {
        Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
        Intrinsics.checkNotNullParameter((Object)((Object)operator), (String)"operator");
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        this.type = type;
        this.operator = operator;
        this.value = value;
    }

    @NotNull
    public final AudienceCriterionTypeVO getType() {
        return this.type;
    }

    @NotNull
    public final AudienceCriterionOperatorVO getOperator() {
        return this.operator;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final AudienceCriterionTypeVO component1() {
        return this.type;
    }

    @NotNull
    public final AudienceCriterionOperatorVO component2() {
        return this.operator;
    }

    @NotNull
    public final String component3() {
        return this.value;
    }

    @NotNull
    public final AudienceCriterionVO copy(@NotNull AudienceCriterionTypeVO type, @NotNull AudienceCriterionOperatorVO operator, @NotNull String value) {
        Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
        Intrinsics.checkNotNullParameter((Object)((Object)operator), (String)"operator");
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        return new AudienceCriterionVO(type, operator, value);
    }

    public static /* synthetic */ AudienceCriterionVO copy$default(AudienceCriterionVO audienceCriterionVO, AudienceCriterionTypeVO audienceCriterionTypeVO, AudienceCriterionOperatorVO audienceCriterionOperatorVO, String string, int n, Object object) {
        if ((n & 1) != 0) {
            audienceCriterionTypeVO = audienceCriterionVO.type;
        }
        if ((n & 2) != 0) {
            audienceCriterionOperatorVO = audienceCriterionVO.operator;
        }
        if ((n & 4) != 0) {
            string = audienceCriterionVO.value;
        }
        return audienceCriterionVO.copy(audienceCriterionTypeVO, audienceCriterionOperatorVO, string);
    }

    @NotNull
    public String toString() {
        return "AudienceCriterionVO(type=" + this.type + ", operator=" + this.operator + ", value=" + this.value + ")";
    }

    public int hashCode() {
        int result = this.type.hashCode();
        result = result * 31 + this.operator.hashCode();
        result = result * 31 + this.value.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceCriterionVO)) {
            return false;
        }
        AudienceCriterionVO audienceCriterionVO = (AudienceCriterionVO)other;
        if (this.type != audienceCriterionVO.type) {
            return false;
        }
        if (this.operator != audienceCriterionVO.operator) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.value, (Object)audienceCriterionVO.value);
    }
}

