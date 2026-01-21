/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane.processors.entities;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/*
 * Uses 'sealed' constructs - enablewith --sealed true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\u0006\u0082\u0001\u0002\t\n\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/entities/RuleCondition;", "", "()V", "fieldName", "", "getFieldName", "()Ljava/lang/String;", "operator", "getOperator", "Lcom/facebook/business/cloudbridge/dataplane/processors/entities/OrCondition;", "Lcom/facebook/business/cloudbridge/dataplane/processors/entities/SingleCondition;", "signals.cloudbridge.v2.pipeline.processors.ah-integrity-processor.jar-java17"})
public abstract class RuleCondition {
    private RuleCondition() {
    }

    @NotNull
    public abstract String getFieldName();

    @NotNull
    public abstract String getOperator();

    public /* synthetic */ RuleCondition(DefaultConstructorMarker $constructor_marker) {
        this();
    }
}

