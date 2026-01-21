/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.daos.interfaces;

import com.facebook.business.audience.dos.AudienceRecordDO;
import com.facebook.business.audience.dos.PaginatedAudienceDO;
import java.time.Instant;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0007J*\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000fH&J$\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005H&J\u000e\u0010\u0011\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\n\u001a\u00020\u0005H&J\"\u0010\u0016\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u000fH&J\u000e\u0010\u001a\u001a\u00020\u0017H\u00a6@\u00a2\u0006\u0002\u0010\u0012J\"\u0010\u001b\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u000fH&\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/audience/daos/interfaces/AudienceDao;", "", "aggregateAudienceData", "", "tenantId", "", "storeId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchAudienceChanges", "Lcom/facebook/business/audience/dos/PaginatedAudienceDO;", "ruleId", "pageSize", "", "pageToken", "startTimestamp", "Ljava/time/Instant;", "fetchCurrentAudienceSnapshot", "isAudienceDAOReady", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "iterateCurrentAudienceSnapshot", "", "Lcom/facebook/business/audience/dos/AudienceRecordDO;", "newRecordToRuleId", "", "record", "timestamp", "optimizeAudienceStorage", "removeRecordFromRuleId", "signals.cloudbridge.v2.audience.jar-java17"})
public interface AudienceDao {
    @NotNull
    public PaginatedAudienceDO fetchAudienceChanges(@NotNull String var1, int var2, @Nullable String var3, @NotNull Instant var4);

    @NotNull
    public PaginatedAudienceDO fetchCurrentAudienceSnapshot(@NotNull String var1, int var2, @Nullable String var3);

    @NotNull
    public Iterator<AudienceRecordDO> iterateCurrentAudienceSnapshot(@NotNull String var1);

    public void removeRecordFromRuleId(@NotNull String var1, @NotNull AudienceRecordDO var2, @NotNull Instant var3);

    public void newRecordToRuleId(@NotNull String var1, @NotNull AudienceRecordDO var2, @NotNull Instant var3);

    @Nullable
    public Object aggregateAudienceData(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super Boolean> var3);

    @Nullable
    public Object optimizeAudienceStorage(@NotNull Continuation<? super Unit> var1);

    @Nullable
    public Object isAudienceDAOReady(@NotNull Continuation<? super Boolean> var1);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ PaginatedAudienceDO fetchCurrentAudienceSnapshot$default(AudienceDao audienceDao, String string, int n, String string2, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchCurrentAudienceSnapshot");
            }
            if ((n2 & 4) != 0) {
                string2 = null;
            }
            return audienceDao.fetchCurrentAudienceSnapshot(string, n, string2);
        }

        public static /* synthetic */ void removeRecordFromRuleId$default(AudienceDao audienceDao, String string, AudienceRecordDO audienceRecordDO, Instant instant, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeRecordFromRuleId");
            }
            if ((n & 4) != 0) {
                Instant instant2 = Instant.now();
                Intrinsics.checkNotNullExpressionValue((Object)instant2, (String)"now(...)");
                instant = instant2;
            }
            audienceDao.removeRecordFromRuleId(string, audienceRecordDO, instant);
        }

        public static /* synthetic */ void newRecordToRuleId$default(AudienceDao audienceDao, String string, AudienceRecordDO audienceRecordDO, Instant instant, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newRecordToRuleId");
            }
            if ((n & 4) != 0) {
                Instant instant2 = Instant.now();
                Intrinsics.checkNotNullExpressionValue((Object)instant2, (String)"now(...)");
                instant = instant2;
            }
            audienceDao.newRecordToRuleId(string, audienceRecordDO, instant);
        }
    }
}

