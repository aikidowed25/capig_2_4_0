/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.consumer.managers.impls;

import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerSyncStatusDAO;
import com.facebook.business.audience.consumer.dos.AudienceRuleSyncStatusDO;
import com.facebook.business.audience.consumer.dos.AudienceSyncJobStatus;
import com.facebook.business.audience.consumer.managers.impls.AudienceConsumerSyncManagerImpl;
import com.facebook.business.audience.consumer.managers.interfaces.AudienceConsumerSyncManager;
import com.facebook.business.audience.services.interfaces.AudienceService;
import com.facebook.business.audience.vos.PaginatedAudienceVO;
import java.time.Duration;
import java.time.Instant;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u0017\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\bH\u0002J\u0018\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/audience/consumer/managers/impls/AudienceConsumerSyncManagerImpl;", "Lcom/facebook/business/audience/consumer/managers/interfaces/AudienceConsumerSyncManager;", "audienceService", "Lcom/facebook/business/audience/services/interfaces/AudienceService;", "audienceConsumerSyncStatusDAO", "Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerSyncStatusDAO;", "(Lcom/facebook/business/audience/services/interfaces/AudienceService;Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerSyncStatusDAO;)V", "fetchAudience", "Lcom/facebook/business/audience/vos/PaginatedAudienceVO;", "ruleId", "", "consumerId", "getOrCreateAudienceRuleSyncStatus", "Lcom/facebook/business/audience/consumer/dos/AudienceRuleSyncStatusDO;", "hasFetchedAllAudience", "", "initAudienceRuleSyncStatus", "isTimeoutSinceLastSync", "lastSyncTime", "Ljava/time/Instant;", "onFinishBatchFetch", "", "onRuleDeletion", "resetFetchStatus", "saveAudienceSyncStatus", "audienceRuleSyncStatus", "paginatedAudience", "shouldTriggerInitialFetch", "Companion", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceConsumerSyncManagerImpl
implements AudienceConsumerSyncManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AudienceService audienceService;
    @NotNull
    private final AudienceConsumerSyncStatusDAO audienceConsumerSyncStatusDAO;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    public static final long PAGE_SIZE = 10000L;
    public static final int TIME_OUT_INTERVAL = 1;

    @Inject
    public AudienceConsumerSyncManagerImpl(@NotNull AudienceService audienceService, @NotNull AudienceConsumerSyncStatusDAO audienceConsumerSyncStatusDAO) {
        Intrinsics.checkNotNullParameter((Object)audienceService, (String)"audienceService");
        Intrinsics.checkNotNullParameter((Object)audienceConsumerSyncStatusDAO, (String)"audienceConsumerSyncStatusDAO");
        this.audienceService = audienceService;
        this.audienceConsumerSyncStatusDAO = audienceConsumerSyncStatusDAO;
    }

    @Override
    @NotNull
    public PaginatedAudienceVO fetchAudience(@NotNull String ruleId, @NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        AudienceRuleSyncStatusDO audienceRuleSyncStatus2 = this.getOrCreateAudienceRuleSyncStatus(ruleId, consumerId);
        PaginatedAudienceVO paginatedAudience = this.audienceService.getAudienceByRuleId(ruleId, (int)audienceRuleSyncStatus2.getPageSize(), audienceRuleSyncStatus2.getPageToken(), audienceRuleSyncStatus2.getBatchStartTimeStamp());
        this.saveAudienceSyncStatus(audienceRuleSyncStatus2, paginatedAudience);
        return paginatedAudience;
    }

    private final AudienceRuleSyncStatusDO getOrCreateAudienceRuleSyncStatus(String ruleId, String consumerId) {
        AudienceRuleSyncStatusDO audienceRuleSyncStatusDO = this.audienceConsumerSyncStatusDAO.getById(ruleId, consumerId);
        if (audienceRuleSyncStatusDO == null) {
            audienceRuleSyncStatusDO = this.initAudienceRuleSyncStatus(ruleId, consumerId);
        }
        return audienceRuleSyncStatusDO;
    }

    private final AudienceRuleSyncStatusDO initAudienceRuleSyncStatus(String ruleId, String consumerId) {
        return new AudienceRuleSyncStatusDO(ruleId, consumerId, Instant.now(), null, null, null, null, 10000L, AudienceSyncJobStatus.RUNNING.toString());
    }

    private final void saveAudienceSyncStatus(AudienceRuleSyncStatusDO audienceRuleSyncStatus2, PaginatedAudienceVO paginatedAudience) {
        AudienceRuleSyncStatusDO updatedSyncStatus = AudienceRuleSyncStatusDO.copy$default(audienceRuleSyncStatus2, null, null, Instant.now(), null, paginatedAudience.getEndTimestamp(), paginatedAudience.getNextPageToken(), audienceRuleSyncStatus2.getPageToken(), 0L, null, 395, null);
        this.audienceConsumerSyncStatusDAO.saveOrUpdate(updatedSyncStatus);
    }

    @Override
    public boolean hasFetchedAllAudience(@NotNull String ruleId, @NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        AudienceRuleSyncStatusDO audienceRuleSyncStatusDO = this.audienceConsumerSyncStatusDAO.getById(ruleId, consumerId);
        if (audienceRuleSyncStatusDO == null) {
            throw new IllegalStateException("audienceRuleSyncStatus not exist for rule: " + ruleId);
        }
        AudienceRuleSyncStatusDO audienceRuleSyncStatus2 = audienceRuleSyncStatusDO;
        return audienceRuleSyncStatus2.getPageToken() == null;
    }

    @Override
    public void resetFetchStatus(@NotNull String ruleId, @NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        AudienceRuleSyncStatusDO audienceRuleSyncStatusDO = this.audienceConsumerSyncStatusDAO.getById(ruleId, consumerId);
        if (audienceRuleSyncStatusDO == null) {
            AudienceConsumerSyncManagerImpl $this$resetFetchStatus_u24lambda_u240 = this;
            boolean bl = false;
            logger.error((Function0)new Function0<Object>(ruleId, consumerId){
                final /* synthetic */ String $ruleId;
                final /* synthetic */ String $consumerId;
                {
                    this.$ruleId = $ruleId;
                    this.$consumerId = $consumerId;
                    super(0);
                }

                public final Object invoke() {
                    return "AudienceRuleSyncStatus does not exist for rule: " + this.$ruleId + " and consumer: " + this.$consumerId;
                }
            });
            return;
        }
        AudienceRuleSyncStatusDO audienceRuleSyncStatus2 = audienceRuleSyncStatusDO;
        AudienceRuleSyncStatusDO updatedSyncStatus = AudienceRuleSyncStatusDO.copy$default(audienceRuleSyncStatus2, null, null, null, null, null, audienceRuleSyncStatus2.getLastPageToken(), null, 0L, null, 479, null);
        this.audienceConsumerSyncStatusDAO.saveOrUpdate(updatedSyncStatus);
    }

    @Override
    public boolean shouldTriggerInitialFetch(@NotNull String ruleId, @NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        AudienceRuleSyncStatusDO audienceRuleSyncStatusDO = this.audienceConsumerSyncStatusDAO.getById(ruleId, consumerId);
        if (audienceRuleSyncStatusDO == null) {
            return true;
        }
        AudienceRuleSyncStatusDO audienceRuleSyncStatus2 = audienceRuleSyncStatusDO;
        if (audienceRuleSyncStatus2.getLastSyncTimestamp() == null) {
            return true;
        }
        if (Intrinsics.areEqual((Object)audienceRuleSyncStatus2.getJobStatus(), (Object)AudienceSyncJobStatus.IDLE.toString())) {
            if (!Intrinsics.areEqual((Object)audienceRuleSyncStatus2.getBatchStartTimeStamp(), (Object)audienceRuleSyncStatus2.getBatchEndTimeStamp())) {
                logger.warn((Function0)new Function0<Object>(ruleId, consumerId){
                    final /* synthetic */ String $ruleId;
                    final /* synthetic */ String $consumerId;
                    {
                        this.$ruleId = $ruleId;
                        this.$consumerId = $consumerId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Last audience fetch job failed for rule " + this.$ruleId + ", consumer: " + this.$consumerId;
                    }
                });
            }
            return true;
        }
        if (this.isTimeoutSinceLastSync(audienceRuleSyncStatus2.getLastSyncTimestamp())) {
            logger.warn((Function0)new Function0<Object>(ruleId, consumerId){
                final /* synthetic */ String $ruleId;
                final /* synthetic */ String $consumerId;
                {
                    this.$ruleId = $ruleId;
                    this.$consumerId = $consumerId;
                    super(0);
                }

                public final Object invoke() {
                    return "Last audience fetch job failed due to timeout for rule " + this.$ruleId + ", consumer: " + this.$consumerId;
                }
            });
            return true;
        }
        return false;
    }

    private final boolean isTimeoutSinceLastSync(Instant lastSyncTime) {
        Instant currentTime = Instant.now();
        Instant thresholdTime = lastSyncTime.plus(Duration.ofHours(1L));
        return currentTime.isAfter(thresholdTime);
    }

    @Override
    public void onRuleDeletion(@NotNull String ruleId, @NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        this.audienceConsumerSyncStatusDAO.remove(ruleId, consumerId);
    }

    @Override
    public void onFinishBatchFetch(@NotNull String ruleId, @NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        AudienceRuleSyncStatusDO audienceRuleSyncStatusDO = this.audienceConsumerSyncStatusDAO.getById(ruleId, consumerId);
        if (audienceRuleSyncStatusDO == null) {
            throw new IllegalStateException("audienceRuleSyncStatus not exist for rule: " + ruleId);
        }
        AudienceRuleSyncStatusDO audienceRuleSyncStatus2 = audienceRuleSyncStatusDO;
        if (audienceRuleSyncStatus2.getPageToken() != null) {
            logger.warn((Function0)new Function0<Object>(ruleId, consumerId){
                final /* synthetic */ String $ruleId;
                final /* synthetic */ String $consumerId;
                {
                    this.$ruleId = $ruleId;
                    this.$consumerId = $consumerId;
                    super(0);
                }

                public final Object invoke() {
                    return "Last audience fetch job failed to fetch all audience for rule " + this.$ruleId + ", consumer: " + this.$consumerId;
                }
            });
            return;
        }
        AudienceRuleSyncStatusDO updatedSyncStatus = AudienceRuleSyncStatusDO.copy$default(audienceRuleSyncStatus2, null, null, null, audienceRuleSyncStatus2.getBatchEndTimeStamp(), null, null, null, 0L, AudienceSyncJobStatus.IDLE.toString(), 247, null);
        this.audienceConsumerSyncStatusDAO.saveOrUpdate(updatedSyncStatus);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/audience/consumer/managers/impls/AudienceConsumerSyncManagerImpl$Companion;", "", "()V", "PAGE_SIZE", "", "TIME_OUT_INTERVAL", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.audience.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

