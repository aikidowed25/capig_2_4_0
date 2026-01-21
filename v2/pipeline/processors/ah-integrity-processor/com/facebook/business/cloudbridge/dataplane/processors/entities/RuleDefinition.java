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

import com.facebook.business.cloudbridge.dataplane.processors.entities.AndCondition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/entities/RuleDefinition;", "", "id", "", "rule", "Lcom/facebook/business/cloudbridge/dataplane/processors/entities/AndCondition;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/dataplane/processors/entities/AndCondition;)V", "getId", "()Ljava/lang/String;", "getRule", "()Lcom/facebook/business/cloudbridge/dataplane/processors/entities/AndCondition;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.processors.ah-integrity-processor.jar-java17"})
public final class RuleDefinition {
    @NotNull
    private final String id;
    @NotNull
    private final AndCondition rule;

    public RuleDefinition(@NotNull String id, @NotNull AndCondition rule) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)rule, (String)"rule");
        this.id = id;
        this.rule = rule;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final AndCondition getRule() {
        return this.rule;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final AndCondition component2() {
        return this.rule;
    }

    @NotNull
    public final RuleDefinition copy(@NotNull String id, @NotNull AndCondition rule) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)rule, (String)"rule");
        return new RuleDefinition(id, rule);
    }

    public static /* synthetic */ RuleDefinition copy$default(RuleDefinition ruleDefinition, String string, AndCondition andCondition, int n, Object object) {
        if ((n & 1) != 0) {
            string = ruleDefinition.id;
        }
        if ((n & 2) != 0) {
            andCondition = ruleDefinition.rule;
        }
        return ruleDefinition.copy(string, andCondition);
    }

    @NotNull
    public String toString() {
        return "RuleDefinition(id=" + this.id + ", rule=" + this.rule + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.rule.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RuleDefinition)) {
            return false;
        }
        RuleDefinition ruleDefinition = (RuleDefinition)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)ruleDefinition.id)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.rule, (Object)ruleDefinition.rule);
    }
}

