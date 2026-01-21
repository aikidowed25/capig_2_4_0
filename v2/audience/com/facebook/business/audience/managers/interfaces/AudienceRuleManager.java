/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.managers.interfaces;

import com.facebook.business.audience.dos.AudienceDataDO;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&\u00a8\u0006\t"}, d2={"Lcom/facebook/business/audience/managers/interfaces/AudienceRuleManager;", "", "onAudiencesUpdate", "", "storeId", "", "audiences", "", "Lcom/facebook/business/audience/dos/AudienceDataDO;", "signals.cloudbridge.v2.audience.jar-java17"})
public interface AudienceRuleManager {
    public void onAudiencesUpdate(@NotNull String var1, @NotNull List<AudienceDataDO> var2);
}

