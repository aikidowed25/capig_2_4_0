/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.managers.impls;

import com.facebook.business.audience.dos.AudienceCriterionDO;
import com.facebook.business.audience.dos.AudienceRecordDO;
import com.facebook.business.audience.managers.interfaces.AudienceConditionEvaluator;
import com.facebook.business.audience.vos.AudienceCriterionOperatorVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016\u00a8\u0006\t"}, d2={"Lcom/facebook/business/audience/managers/impls/EventNameConditionEvaluator;", "Lcom/facebook/business/audience/managers/interfaces/AudienceConditionEvaluator;", "()V", "matches", "", "condition", "Lcom/facebook/business/audience/dos/AudienceCriterionDO;", "record", "Lcom/facebook/business/audience/dos/AudienceRecordDO;", "signals.cloudbridge.v2.audience.jar-java17"})
public final class EventNameConditionEvaluator
implements AudienceConditionEvaluator {
    @Inject
    public EventNameConditionEvaluator() {
    }

    @Override
    public boolean matches(@NotNull AudienceCriterionDO condition, @NotNull AudienceRecordDO record) {
        boolean bl;
        Intrinsics.checkNotNullParameter((Object)condition, (String)"condition");
        Intrinsics.checkNotNullParameter((Object)record, (String)"record");
        String string = condition.getOperator();
        if (Intrinsics.areEqual((Object)string, (Object)AudienceCriterionOperatorVO.EQUALS.toString())) {
            bl = Intrinsics.areEqual((Object)record.getEventName(), (Object)condition.getValue());
        } else if (Intrinsics.areEqual((Object)string, (Object)AudienceCriterionOperatorVO.IN.toString())) {
            CharSequence charSequence = condition.getValue();
            String string2 = record.getEventName();
            if (string2 == null) {
                string2 = "";
            }
            bl = StringsKt.contains((CharSequence)charSequence, (CharSequence)string2, (boolean)true);
        } else {
            bl = false;
        }
        return bl;
    }
}

