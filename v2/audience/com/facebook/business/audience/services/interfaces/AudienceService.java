/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.services.interfaces;

import com.facebook.business.audience.vos.AudienceCriteriaGroupVO;
import com.facebook.business.audience.vos.AudienceRuleStatusVO;
import com.facebook.business.audience.vos.AudienceRuleVO;
import com.facebook.business.audience.vos.PaginatedAudienceVO;
import java.time.Instant;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J(\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J0\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00182\u0006\u0010\t\u001a\u00020\u0005H&J\u000e\u0010\u0019\u001a\u00020\u001aH\u00a6@\u00a2\u0006\u0002\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fH&J\u000e\u0010 \u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u001bJ(\u0010!\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&\u00a8\u0006\""}, d2={"Lcom/facebook/business/audience/services/interfaces/AudienceService;", "", "addConsumerIdToRule", "", "ruleId", "", "consumerId", "createRule", "Lcom/facebook/business/audience/vos/AudienceRuleVO;", "storeId", "name", "description", "criteriaGroup", "Lcom/facebook/business/audience/vos/AudienceCriteriaGroupVO;", "deleteRuleById", "getAudienceByRuleId", "Lcom/facebook/business/audience/vos/PaginatedAudienceVO;", "pageSize", "", "pageToken", "sinceTimestamp", "Ljava/time/Instant;", "getRuleById", "getRulesByStoreId", "", "isAudienceServiceReady", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeConsumerIdFromRule", "setRuleStatus", "status", "Lcom/facebook/business/audience/vos/AudienceRuleStatusVO;", "setupCustomAudienceInfrastructure", "updateRule", "signals.cloudbridge.v2.audience.jar-java17"})
public interface AudienceService {
    @NotNull
    public AudienceRuleVO createRule(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull AudienceCriteriaGroupVO var4);

    @NotNull
    public AudienceRuleVO updateRule(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull AudienceCriteriaGroupVO var4);

    @NotNull
    public List<AudienceRuleVO> getRulesByStoreId(@NotNull String var1);

    @Nullable
    public AudienceRuleVO getRuleById(@NotNull String var1);

    public void setRuleStatus(@NotNull String var1, @NotNull AudienceRuleStatusVO var2);

    public void addConsumerIdToRule(@NotNull String var1, @NotNull String var2);

    public void removeConsumerIdFromRule(@NotNull String var1, @NotNull String var2);

    public void deleteRuleById(@NotNull String var1);

    @NotNull
    public PaginatedAudienceVO getAudienceByRuleId(@NotNull String var1, int var2, @Nullable String var3, @Nullable Instant var4);

    @Nullable
    public Object setupCustomAudienceInfrastructure(@NotNull Continuation<? super Unit> var1);

    @Nullable
    public Object isAudienceServiceReady(@NotNull Continuation<? super Boolean> var1);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ PaginatedAudienceVO getAudienceByRuleId$default(AudienceService audienceService, String string, int n, String string2, Instant instant, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAudienceByRuleId");
            }
            if ((n2 & 4) != 0) {
                string2 = null;
            }
            if ((n2 & 8) != 0) {
                instant = null;
            }
            return audienceService.getAudienceByRuleId(string, n, string2, instant);
        }
    }
}

