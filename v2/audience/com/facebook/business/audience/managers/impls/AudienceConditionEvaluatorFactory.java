/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.managers.impls;

import com.facebook.business.audience.dos.AudienceCriterionDO;
import com.facebook.business.audience.managers.impls.EventNameConditionEvaluator;
import com.facebook.business.audience.managers.interfaces.AudienceConditionEvaluator;
import com.facebook.business.audience.vos.AudienceCriterionTypeVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/audience/managers/impls/AudienceConditionEvaluatorFactory;", "", "()V", "getEvaluator", "Lcom/facebook/business/audience/managers/interfaces/AudienceConditionEvaluator;", "condition", "Lcom/facebook/business/audience/dos/AudienceCriterionDO;", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceConditionEvaluatorFactory {
    @Inject
    public AudienceConditionEvaluatorFactory() {
    }

    @NotNull
    public final AudienceConditionEvaluator getEvaluator(@NotNull AudienceCriterionDO condition) {
        Intrinsics.checkNotNullParameter((Object)condition, (String)"condition");
        if (!Intrinsics.areEqual((Object)condition.getType(), (Object)AudienceCriterionTypeVO.EVENT_NAME.toString())) {
            throw new IllegalArgumentException("Unsupported condition type: " + condition.getType());
        }
        return new EventNameConditionEvaluator();
    }
}

