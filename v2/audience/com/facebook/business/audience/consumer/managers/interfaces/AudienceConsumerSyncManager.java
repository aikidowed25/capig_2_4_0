/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.consumer.managers.interfaces;

import com.facebook.business.audience.vos.PaginatedAudienceVO;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/audience/consumer/managers/interfaces/AudienceConsumerSyncManager;", "", "fetchAudience", "Lcom/facebook/business/audience/vos/PaginatedAudienceVO;", "ruleId", "", "consumerId", "hasFetchedAllAudience", "", "onFinishBatchFetch", "", "onRuleDeletion", "resetFetchStatus", "shouldTriggerInitialFetch", "signals.cloudbridge.v2.audience.jar-java17"})
public interface AudienceConsumerSyncManager {
    @NotNull
    public PaginatedAudienceVO fetchAudience(@NotNull String var1, @NotNull String var2);

    public void resetFetchStatus(@NotNull String var1, @NotNull String var2);

    public boolean hasFetchedAllAudience(@NotNull String var1, @NotNull String var2);

    public boolean shouldTriggerInitialFetch(@NotNull String var1, @NotNull String var2);

    public void onRuleDeletion(@NotNull String var1, @NotNull String var2);

    public void onFinishBatchFetch(@NotNull String var1, @NotNull String var2);
}

