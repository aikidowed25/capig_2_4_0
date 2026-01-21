/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.services.impls;

import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerDAO;
import com.facebook.business.audience.daos.AudienceTables;
import com.facebook.business.audience.daos.interfaces.AudienceDao;
import com.facebook.business.audience.daos.interfaces.AudienceRuleDao;
import com.facebook.business.audience.dos.AudienceRuleDO;
import com.facebook.business.audience.dos.PaginatedAudienceDO;
import com.facebook.business.audience.mapping.AudienceDataObjectMapper;
import com.facebook.business.audience.services.impls.AudienceServiceImpl;
import com.facebook.business.audience.services.interfaces.AudienceService;
import com.facebook.business.audience.vos.AudienceCriteriaGroupVO;
import com.facebook.business.audience.vos.AudienceRuleStatusVO;
import com.facebook.business.audience.vos.AudienceRuleVO;
import com.facebook.business.audience.vos.PaginatedAudienceVO;
import com.facebook.business.storage.daos.interfaces.StorageTableCreator;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J(\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J,\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010#\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150%2\u0006\u0010\u0016\u001a\u00020\u0012H\u0016J\u000e\u0010&\u001a\u00020'H\u0096@\u00a2\u0006\u0002\u0010(J\u0018\u0010)\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0018\u0010*\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010+\u001a\u00020,H\u0016J\u000e\u0010-\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0002\u0010(J \u0010.\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010/\u001a\u00020'H\u0002J(\u00100\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00061"}, d2={"Lcom/facebook/business/audience/services/impls/AudienceServiceImpl;", "Lcom/facebook/business/audience/services/interfaces/AudienceService;", "dataObjectMapper", "Lcom/facebook/business/audience/mapping/AudienceDataObjectMapper;", "audienceRuleDao", "Lcom/facebook/business/audience/daos/interfaces/AudienceRuleDao;", "audienceDao", "Lcom/facebook/business/audience/daos/interfaces/AudienceDao;", "audienceConsumerDao", "Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerDAO;", "storageTableCreator", "Lcom/facebook/business/storage/daos/interfaces/StorageTableCreator;", "(Lcom/facebook/business/audience/mapping/AudienceDataObjectMapper;Lcom/facebook/business/audience/daos/interfaces/AudienceRuleDao;Lcom/facebook/business/audience/daos/interfaces/AudienceDao;Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerDAO;Lcom/facebook/business/storage/daos/interfaces/StorageTableCreator;)V", "logger", "Lmu/KLogger;", "addConsumerIdToRule", "", "ruleId", "", "consumerId", "createRule", "Lcom/facebook/business/audience/vos/AudienceRuleVO;", "storeId", "name", "description", "criteriaGroup", "Lcom/facebook/business/audience/vos/AudienceCriteriaGroupVO;", "deleteRuleById", "getAudienceByRuleId", "Lcom/facebook/business/audience/vos/PaginatedAudienceVO;", "pageSize", "", "pageToken", "sinceTimestamp", "Ljava/time/Instant;", "getRuleById", "getRulesByStoreId", "", "isAudienceServiceReady", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeConsumerIdFromRule", "setRuleStatus", "status", "Lcom/facebook/business/audience/vos/AudienceRuleStatusVO;", "setupCustomAudienceInfrastructure", "updateConsumersToRule", "isAdding", "updateRule", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceServiceImpl.kt\ncom/facebook/business/audience/services/impls/AudienceServiceImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,175:1\n1#2:176\n1557#3:177\n1628#3,3:178\n1557#3:181\n1628#3,3:182\n*S KotlinDebug\n*F\n+ 1 AudienceServiceImpl.kt\ncom/facebook/business/audience/services/impls/AudienceServiceImpl\n*L\n131#1:177\n131#1:178,3\n162#1:181\n162#1:182,3\n*E\n"})
public final class AudienceServiceImpl
implements AudienceService {
    @NotNull
    private final AudienceDataObjectMapper dataObjectMapper;
    @NotNull
    private final AudienceRuleDao audienceRuleDao;
    @NotNull
    private final AudienceDao audienceDao;
    @NotNull
    private final AudienceConsumerDAO audienceConsumerDao;
    @NotNull
    private final StorageTableCreator storageTableCreator;
    @NotNull
    private final KLogger logger;

    @Inject
    public AudienceServiceImpl(@NotNull AudienceDataObjectMapper dataObjectMapper, @NotNull AudienceRuleDao audienceRuleDao, @NotNull AudienceDao audienceDao, @NotNull AudienceConsumerDAO audienceConsumerDao, @NotNull StorageTableCreator storageTableCreator) {
        Intrinsics.checkNotNullParameter((Object)dataObjectMapper, (String)"dataObjectMapper");
        Intrinsics.checkNotNullParameter((Object)audienceRuleDao, (String)"audienceRuleDao");
        Intrinsics.checkNotNullParameter((Object)audienceDao, (String)"audienceDao");
        Intrinsics.checkNotNullParameter((Object)audienceConsumerDao, (String)"audienceConsumerDao");
        Intrinsics.checkNotNullParameter((Object)storageTableCreator, (String)"storageTableCreator");
        this.dataObjectMapper = dataObjectMapper;
        this.audienceRuleDao = audienceRuleDao;
        this.audienceDao = audienceDao;
        this.audienceConsumerDao = audienceConsumerDao;
        this.storageTableCreator = storageTableCreator;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    @Override
    @NotNull
    public AudienceRuleVO createRule(@NotNull String storeId, @NotNull String name, @NotNull String description, @NotNull AudienceCriteriaGroupVO criteriaGroup) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)criteriaGroup, (String)"criteriaGroup");
        AudienceRuleDO entity = this.dataObjectMapper.toPersistenceEntity(storeId, name, description, criteriaGroup);
        AudienceRuleDO savedEntity = this.audienceRuleDao.saveOrUpdate(entity);
        return this.dataObjectMapper.fromPersistenceEntity(savedEntity);
    }

    @Override
    @NotNull
    public AudienceRuleVO updateRule(@NotNull String ruleId, @NotNull String name, @NotNull String description, @NotNull AudienceCriteriaGroupVO criteriaGroup) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)criteriaGroup, (String)"criteriaGroup");
        if (!(((CharSequence)name).length() > 0)) {
            boolean $i$a$-require-AudienceServiceImpl$updateRule$22 = false;
            String $i$a$-require-AudienceServiceImpl$updateRule$22 = "Expected a non-empty string, received empty name in updateRule";
            throw new IllegalArgumentException($i$a$-require-AudienceServiceImpl$updateRule$22.toString());
        }
        AudienceRuleDO audienceRuleDO = this.audienceRuleDao.findRuleById(ruleId);
        if (audienceRuleDO == null) {
            throw new IllegalArgumentException("Cannot find audience rule with ruleId: " + ruleId + " to update name: " + name);
        }
        AudienceRuleDO entity = audienceRuleDO;
        AudienceRuleDO updatedEntity = AudienceDataObjectMapper.toPersistenceEntity$default(this.dataObjectMapper, entity, null, name, null, description, criteriaGroup, 10, null);
        AudienceRuleDO savedEntity = this.audienceRuleDao.saveOrUpdate(updatedEntity);
        return this.dataObjectMapper.fromPersistenceEntity(savedEntity);
    }

    @Override
    @NotNull
    public List<AudienceRuleVO> getRulesByStoreId(@NotNull String storeId) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        List<AudienceRuleDO> list = this.audienceRuleDao.findAllByStoreId(storeId);
        return this.dataObjectMapper.fromPersistenceEntityList(list, (Function1)new Function1<AudienceRuleDO, AudienceRuleVO>((Object)this.dataObjectMapper){

            public final AudienceRuleVO invoke(AudienceRuleDO p0) {
                Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                return ((AudienceDataObjectMapper)this.receiver).fromPersistenceEntity(p0);
            }
        });
    }

    @Override
    @Nullable
    public AudienceRuleVO getRuleById(@NotNull String ruleId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        AudienceRuleDO audienceRuleDO = this.audienceRuleDao.findRuleById(ruleId);
        if (audienceRuleDO == null) {
            return null;
        }
        AudienceRuleDO entity = audienceRuleDO;
        return this.dataObjectMapper.fromPersistenceEntity(entity);
    }

    @Override
    public void setRuleStatus(@NotNull String ruleId, @NotNull AudienceRuleStatusVO status) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        AudienceRuleDO audienceRuleDO = this.audienceRuleDao.findRuleById(ruleId);
        if (audienceRuleDO == null) {
            AudienceServiceImpl $this$setRuleStatus_u24lambda_u241 = this;
            boolean bl = false;
            $this$setRuleStatus_u24lambda_u241.logger.warn("Cannot find audience rule with ruleId: " + ruleId + " to update status: " + status);
            return;
        }
        AudienceRuleDO entity = audienceRuleDO;
        AudienceRuleDO updatedEntity = AudienceDataObjectMapper.toPersistenceEntity$default(this.dataObjectMapper, entity, status, null, null, null, null, 60, null);
        this.audienceRuleDao.saveOrUpdate(updatedEntity);
    }

    @Override
    public void addConsumerIdToRule(@NotNull String ruleId, @NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        this.updateConsumersToRule(ruleId, consumerId, true);
    }

    @Override
    public void removeConsumerIdFromRule(@NotNull String ruleId, @NotNull String consumerId) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        this.updateConsumersToRule(ruleId, consumerId, false);
    }

    private final void updateConsumersToRule(String ruleId, String consumerId, boolean isAdding) {
        Set $this$updateConsumersToRule_u24lambda_u2422;
        AudienceRuleDO audienceRuleDO = this.audienceRuleDao.findRuleById(ruleId);
        if (audienceRuleDO == null) {
            AudienceServiceImpl $this$updateConsumersToRule_u24lambda_u2422 = this;
            boolean bl = false;
            $this$updateConsumersToRule_u24lambda_u2422.logger.warn("Cannot find rule with ruleID: " + ruleId + " to " + (isAdding ? "add" : "remove") + " consumer");
            return;
        }
        AudienceRuleDO entity = audienceRuleDO;
        Set prevConsumerIdsSet = CollectionsKt.toSet((Iterable)entity.getConsumerIds());
        Set $this$updateConsumersToRule_u24lambda_u243 = $this$updateConsumersToRule_u24lambda_u2422 = CollectionsKt.toMutableSet((Iterable)entity.getConsumerIds());
        boolean bl = false;
        if (isAdding) {
            $this$updateConsumersToRule_u24lambda_u243.add(consumerId);
        } else {
            $this$updateConsumersToRule_u24lambda_u243.remove(consumerId);
        }
        Set newConsumerIdsSet = $this$updateConsumersToRule_u24lambda_u2422;
        if (Intrinsics.areEqual((Object)prevConsumerIdsSet, (Object)newConsumerIdsSet)) {
            this.logger.warn("Consumer is already " + (isAdding ? "added" : "removed"));
            return;
        }
        AudienceRuleDO updatedEntity = AudienceDataObjectMapper.toPersistenceEntity$default(this.dataObjectMapper, entity, null, null, CollectionsKt.toList((Iterable)newConsumerIdsSet), null, null, 54, null);
        this.audienceRuleDao.saveOrUpdate(updatedEntity);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void deleteRuleById(@NotNull String ruleId) {
        List<String> consumerIds;
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        AudienceRuleVO audienceRuleVO = this.getRuleById(ruleId);
        List<String> list = consumerIds = audienceRuleVO != null ? audienceRuleVO.getConsumerIds() : null;
        if (list != null) {
            void $this$mapTo$iv$iv;
            Iterable $this$map$iv = list;
            boolean $i$f$map = false;
            Iterable iterable = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void it;
                String string = (String)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl = false;
                this.audienceConsumerDao.delete((String)it);
                collection.add(Unit.INSTANCE);
            }
            List cfr_ignored_0 = (List)destination$iv$iv;
        }
        this.audienceRuleDao.remove(ruleId);
    }

    @Override
    @NotNull
    public PaginatedAudienceVO getAudienceByRuleId(@NotNull String ruleId, int pageSize, @Nullable String pageToken, @Nullable Instant sinceTimestamp) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        PaginatedAudienceDO entity = sinceTimestamp == null ? this.audienceDao.fetchCurrentAudienceSnapshot(ruleId, pageSize, pageToken) : this.audienceDao.fetchAudienceChanges(ruleId, pageSize, pageToken, sinceTimestamp);
        PaginatedAudienceVO paginatedAudience = this.dataObjectMapper.fromPersistenceEntity(entity, ruleId);
        int delta = paginatedAudience.getAddedRecords().size() - paginatedAudience.getRemovedRecords().size();
        this.audienceRuleDao.incrementNumRecords(ruleId, delta);
        return paginatedAudience;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @Nullable
    public Object setupCustomAudienceInfrastructure(@NotNull Continuation<? super Unit> $completion) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = (Iterable)AudienceTables.getEntries();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            AudienceTables audienceTables = (AudienceTables)((Object)item$iv$iv);
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(it.getTable());
        }
        List tables = (List)destination$iv$iv;
        Object object = this.storageTableCreator.createTables(tables, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Override
    @Nullable
    public Object isAudienceServiceReady(@NotNull Continuation<? super Boolean> $completion) {
        return this.audienceDao.isAudienceDAOReady($completion);
    }
}

