/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.managers.interfaces;

import com.facebook.business.audience.dos.AudienceCriterionDO;
import com.facebook.business.audience.dos.AudienceRecordDO;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&\u00a8\u0006\b"}, d2={"Lcom/facebook/business/audience/managers/interfaces/AudienceConditionEvaluator;", "", "matches", "", "condition", "Lcom/facebook/business/audience/dos/AudienceCriterionDO;", "record", "Lcom/facebook/business/audience/dos/AudienceRecordDO;", "signals.cloudbridge.v2.audience.jar-java17"})
public interface AudienceConditionEvaluator {
    public boolean matches(@NotNull AudienceCriterionDO var1, @NotNull AudienceRecordDO var2);
}

