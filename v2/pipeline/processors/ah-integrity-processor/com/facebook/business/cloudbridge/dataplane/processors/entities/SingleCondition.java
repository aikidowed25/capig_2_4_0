/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.processors.entities;

import com.facebook.business.cloudbridge.dataplane.processors.entities.RuleCondition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/entities/SingleCondition;", "Lcom/facebook/business/cloudbridge/dataplane/processors/entities/RuleCondition;", "fieldName", "", "operator", "fieldValue", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFieldName", "()Ljava/lang/String;", "getFieldValue", "getOperator", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.processors.ah-integrity-processor.jar-java17"})
public final class SingleCondition
extends RuleCondition {
    @NotNull
    private final String fieldName;
    @NotNull
    private final String operator;
    @NotNull
    private final String fieldValue;

    public SingleCondition(@NotNull String fieldName, @NotNull String operator, @NotNull String fieldValue) {
        Intrinsics.checkNotNullParameter((Object)fieldName, (String)"fieldName");
        Intrinsics.checkNotNullParameter((Object)operator, (String)"operator");
        Intrinsics.checkNotNullParameter((Object)fieldValue, (String)"fieldValue");
        super(null);
        this.fieldName = fieldName;
        this.operator = operator;
        this.fieldValue = fieldValue;
    }

    @Override
    @NotNull
    public String getFieldName() {
        return this.fieldName;
    }

    @Override
    @NotNull
    public String getOperator() {
        return this.operator;
    }

    @NotNull
    public final String getFieldValue() {
        return this.fieldValue;
    }

    @NotNull
    public final String component1() {
        return this.fieldName;
    }

    @NotNull
    public final String component2() {
        return this.operator;
    }

    @NotNull
    public final String component3() {
        return this.fieldValue;
    }

    @NotNull
    public final SingleCondition copy(@NotNull String fieldName, @NotNull String operator, @NotNull String fieldValue) {
        Intrinsics.checkNotNullParameter((Object)fieldName, (String)"fieldName");
        Intrinsics.checkNotNullParameter((Object)operator, (String)"operator");
        Intrinsics.checkNotNullParameter((Object)fieldValue, (String)"fieldValue");
        return new SingleCondition(fieldName, operator, fieldValue);
    }

    public static /* synthetic */ SingleCondition copy$default(SingleCondition singleCondition, String string, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = singleCondition.fieldName;
        }
        if ((n & 2) != 0) {
            string2 = singleCondition.operator;
        }
        if ((n & 4) != 0) {
            string3 = singleCondition.fieldValue;
        }
        return singleCondition.copy(string, string2, string3);
    }

    @NotNull
    public String toString() {
        return "SingleCondition(fieldName=" + this.fieldName + ", operator=" + this.operator + ", fieldValue=" + this.fieldValue + ")";
    }

    public int hashCode() {
        int result = this.fieldName.hashCode();
        result = result * 31 + this.operator.hashCode();
        result = result * 31 + this.fieldValue.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SingleCondition)) {
            return false;
        }
        SingleCondition singleCondition = (SingleCondition)other;
        if (!Intrinsics.areEqual((Object)this.fieldName, (Object)singleCondition.fieldName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.operator, (Object)singleCondition.operator)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.fieldValue, (Object)singleCondition.fieldValue);
    }
}

