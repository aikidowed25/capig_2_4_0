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
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0003J-\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/entities/OrCondition;", "Lcom/facebook/business/cloudbridge/dataplane/processors/entities/RuleCondition;", "fieldName", "", "operator", "fieldValues", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getFieldName", "()Ljava/lang/String;", "getFieldValues", "()Ljava/util/List;", "getOperator", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.processors.ah-integrity-processor.jar-java17"})
public final class OrCondition
extends RuleCondition {
    @NotNull
    private final String fieldName;
    @NotNull
    private final String operator;
    @NotNull
    private final List<String> fieldValues;

    public OrCondition(@NotNull String fieldName, @NotNull String operator, @NotNull List<String> fieldValues) {
        Intrinsics.checkNotNullParameter((Object)fieldName, (String)"fieldName");
        Intrinsics.checkNotNullParameter((Object)operator, (String)"operator");
        Intrinsics.checkNotNullParameter(fieldValues, (String)"fieldValues");
        super(null);
        this.fieldName = fieldName;
        this.operator = operator;
        this.fieldValues = fieldValues;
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
    public final List<String> getFieldValues() {
        return this.fieldValues;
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
    public final List<String> component3() {
        return this.fieldValues;
    }

    @NotNull
    public final OrCondition copy(@NotNull String fieldName, @NotNull String operator, @NotNull List<String> fieldValues) {
        Intrinsics.checkNotNullParameter((Object)fieldName, (String)"fieldName");
        Intrinsics.checkNotNullParameter((Object)operator, (String)"operator");
        Intrinsics.checkNotNullParameter(fieldValues, (String)"fieldValues");
        return new OrCondition(fieldName, operator, fieldValues);
    }

    public static /* synthetic */ OrCondition copy$default(OrCondition orCondition, String string, String string2, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = orCondition.fieldName;
        }
        if ((n & 2) != 0) {
            string2 = orCondition.operator;
        }
        if ((n & 4) != 0) {
            list = orCondition.fieldValues;
        }
        return orCondition.copy(string, string2, list);
    }

    @NotNull
    public String toString() {
        return "OrCondition(fieldName=" + this.fieldName + ", operator=" + this.operator + ", fieldValues=" + this.fieldValues + ")";
    }

    public int hashCode() {
        int result = this.fieldName.hashCode();
        result = result * 31 + this.operator.hashCode();
        result = result * 31 + ((Object)this.fieldValues).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrCondition)) {
            return false;
        }
        OrCondition orCondition = (OrCondition)other;
        if (!Intrinsics.areEqual((Object)this.fieldName, (Object)orCondition.fieldName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.operator, (Object)orCondition.operator)) {
            return false;
        }
        return Intrinsics.areEqual(this.fieldValues, orCondition.fieldValues);
    }
}

