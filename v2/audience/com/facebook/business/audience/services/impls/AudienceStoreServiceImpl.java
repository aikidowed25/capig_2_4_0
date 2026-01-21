/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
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

import com.facebook.business.audience.daos.interfaces.AudienceStoreDao;
import com.facebook.business.audience.dos.AudienceStoreDO;
import com.facebook.business.audience.mapping.AudienceDataObjectMapper;
import com.facebook.business.audience.services.impls.AudienceStoreServiceImpl;
import com.facebook.business.audience.services.interfaces.AudienceService;
import com.facebook.business.audience.services.interfaces.AudienceStoreService;
import com.facebook.business.audience.vos.AudienceRuleVO;
import com.facebook.business.audience.vos.AudienceStoreVO;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ(\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000eH\u0016J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\u000eH\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\u0006\u0010\r\u001a\u00020\u000eH\u0016J)\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016\u00a2\u0006\u0002\u0010\u001aR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/audience/services/impls/AudienceStoreServiceImpl;", "Lcom/facebook/business/audience/services/interfaces/AudienceStoreService;", "dataObjectMapper", "Lcom/facebook/business/audience/mapping/AudienceDataObjectMapper;", "audienceStoreDao", "Lcom/facebook/business/audience/daos/interfaces/AudienceStoreDao;", "audienceService", "Lcom/facebook/business/audience/services/interfaces/AudienceService;", "(Lcom/facebook/business/audience/mapping/AudienceDataObjectMapper;Lcom/facebook/business/audience/daos/interfaces/AudienceStoreDao;Lcom/facebook/business/audience/services/interfaces/AudienceService;)V", "logger", "Lmu/KLogger;", "createStore", "Lcom/facebook/business/audience/vos/AudienceStoreVO;", "tenantId", "", "destinationId", "name", "retention", "", "deleteStoreById", "", "storeId", "getStoreById", "getStoresByTenantId", "", "updateStore", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceStoreServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceStoreServiceImpl.kt\ncom/facebook/business/audience/services/impls/AudienceStoreServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,65:1\n1557#2:66\n1628#2,3:67\n*S KotlinDebug\n*F\n+ 1 AudienceStoreServiceImpl.kt\ncom/facebook/business/audience/services/impls/AudienceStoreServiceImpl\n*L\n61#1:66\n61#1:67,3\n*E\n"})
public final class AudienceStoreServiceImpl
implements AudienceStoreService {
    @NotNull
    private final AudienceDataObjectMapper dataObjectMapper;
    @NotNull
    private final AudienceStoreDao audienceStoreDao;
    @NotNull
    private final AudienceService audienceService;
    @NotNull
    private final KLogger logger;

    @Inject
    public AudienceStoreServiceImpl(@NotNull AudienceDataObjectMapper dataObjectMapper, @NotNull AudienceStoreDao audienceStoreDao, @NotNull AudienceService audienceService) {
        Intrinsics.checkNotNullParameter((Object)dataObjectMapper, (String)"dataObjectMapper");
        Intrinsics.checkNotNullParameter((Object)audienceStoreDao, (String)"audienceStoreDao");
        Intrinsics.checkNotNullParameter((Object)audienceService, (String)"audienceService");
        this.dataObjectMapper = dataObjectMapper;
        this.audienceStoreDao = audienceStoreDao;
        this.audienceService = audienceService;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    @Override
    @NotNull
    public AudienceStoreVO createStore(@NotNull String tenantId, @NotNull String destinationId, @NotNull String name, long retention) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)destinationId, (String)"destinationId");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        AudienceStoreDO entity = this.dataObjectMapper.toPersistenceEntity(tenantId, destinationId, name, retention);
        AudienceStoreDO savedEntity = this.audienceStoreDao.saveOrUpdate(entity);
        return this.dataObjectMapper.fromPersistenceEntity(savedEntity);
    }

    @Override
    @NotNull
    public List<AudienceStoreVO> getStoresByTenantId(@NotNull String tenantId) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        List<AudienceStoreDO> list = this.audienceStoreDao.findAllByTenantId(tenantId);
        return this.dataObjectMapper.fromPersistenceEntityList(list, (Function1)new Function1<AudienceStoreDO, AudienceStoreVO>((Object)this.dataObjectMapper){

            public final AudienceStoreVO invoke(AudienceStoreDO p0) {
                Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                return ((AudienceDataObjectMapper)this.receiver).fromPersistenceEntity(p0);
            }
        });
    }

    @Override
    @Nullable
    public AudienceStoreVO getStoreById(@NotNull String storeId) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        AudienceStoreDO audienceStoreDO = this.audienceStoreDao.findById(storeId);
        if (audienceStoreDO == null) {
            return null;
        }
        AudienceStoreDO entity = audienceStoreDO;
        return this.dataObjectMapper.fromPersistenceEntity(entity);
    }

    @Override
    public void updateStore(@NotNull String storeId, @Nullable String name, @Nullable Long retention) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        if (name == null && retention == null) {
            this.logger.warn("No valid inputs provided for updateStore function");
            return;
        }
        AudienceStoreDO audienceStoreDO = this.audienceStoreDao.findById(storeId);
        if (audienceStoreDO == null) {
            AudienceStoreServiceImpl $this$updateStore_u24lambda_u240 = this;
            boolean bl = false;
            $this$updateStore_u24lambda_u240.logger.warn("Cannot find store with StoreID: " + storeId + " to updateStore with name: " + name + " and retention: " + retention);
            return;
        }
        AudienceStoreDO entity = audienceStoreDO;
        AudienceStoreDO updatedEntity = this.dataObjectMapper.toPersistenceEntity(entity, name, retention);
        this.audienceStoreDao.saveOrUpdate(updatedEntity);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void deleteStoreById(@NotNull String storeId) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        List<AudienceRuleVO> rules = this.audienceService.getRulesByStoreId(storeId);
        Iterable $this$map$iv = rules;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            AudienceRuleVO audienceRuleVO = (AudienceRuleVO)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            this.audienceService.deleteRuleById(it.getId());
            collection.add(Unit.INSTANCE);
        }
        List cfr_ignored_0 = (List)destination$iv$iv;
        this.audienceStoreDao.remove(storeId);
    }
}

