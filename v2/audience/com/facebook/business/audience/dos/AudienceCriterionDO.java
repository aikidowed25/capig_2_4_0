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

import com.facebook.business.audience.vos.AudienceCriterionOperatorVO;
import com.facebook.business.audience.vos.AudienceCriterionTypeVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/audience/dos/AudienceCriterionDO;", "", "type", "", "operator", "value", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOperator", "()Ljava/lang/String;", "getType", "getValue", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceCriterionDO {
    @NotNull
    private final String type;
    @NotNull
    private final String operator;
    @NotNull
    private final String value;

    public AudienceCriterionDO(@NotNull String type, @NotNull String operator, @NotNull String value) {
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter((Object)operator, (String)"operator");
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        this.type = type;
        this.operator = operator;
        this.value = value;
    }

    public /* synthetic */ AudienceCriterionDO(String string, String string2, String string3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = AudienceCriterionTypeVO.EVENT_NAME.toString();
        }
        if ((n & 2) != 0) {
            string2 = AudienceCriterionOperatorVO.EQUALS.toString();
        }
        this(string, string2, string3);
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final String getOperator() {
        return this.operator;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    @NotNull
    public final String component2() {
        return this.operator;
    }

    @NotNull
    public final String component3() {
        return this.value;
    }

    @NotNull
    public final AudienceCriterionDO copy(@NotNull String type, @NotNull String operator, @NotNull String value) {
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter((Object)operator, (String)"operator");
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        return new AudienceCriterionDO(type, operator, value);
    }

    public static /* synthetic */ AudienceCriterionDO copy$default(AudienceCriterionDO audienceCriterionDO, String string, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = audienceCriterionDO.type;
        }
        if ((n & 2) != 0) {
            string2 = audienceCriterionDO.operator;
        }
        if ((n & 4) != 0) {
            string3 = audienceCriterionDO.value;
        }
        return audienceCriterionDO.copy(string, string2, string3);
    }

    @NotNull
    public String toString() {
        return "AudienceCriterionDO(type=" + this.type + ", operator=" + this.operator + ", value=" + this.value + ")";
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
        if (!(other instanceof AudienceCriterionDO)) {
            return false;
        }
        AudienceCriterionDO audienceCriterionDO = (AudienceCriterionDO)other;
        if (!Intrinsics.areEqual((Object)this.type, (Object)audienceCriterionDO.type)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.operator, (Object)audienceCriterionDO.operator)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.value, (Object)audienceCriterionDO.value);
    }
}

