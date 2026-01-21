/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumerAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumerAccessPatternsImpl
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumerPublishStatusAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumerPublishStatusAccessPatternsImpl
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumerSyncStatusAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumerSyncStatusAccessPatternsImpl
 *  com.facebook.business.cloudbridge.config.access.AudienceRecordAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AudienceRecordAccessPatternsImpl
 *  com.facebook.business.cloudbridge.config.access.AudienceRuleAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AudienceRuleAccessPatternsImpl
 *  com.facebook.business.cloudbridge.config.access.AudienceStoreAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AudienceStoreAccessPatternsImpl
 *  com.facebook.business.cloudbridge.config.access.AudienceTableMetadataAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AudienceTableMetadataAccessPatternsImpl
 *  dagger.Binds
 *  dagger.Module
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience;

import com.facebook.business.audience.consumer.daos.impls.AudienceConsumerDAOImpl;
import com.facebook.business.audience.consumer.daos.impls.AudienceConsumerPublishDAOImpl;
import com.facebook.business.audience.consumer.daos.impls.AudienceConsumerSyncStatusDAOImpl;
import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerDAO;
import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerPublishDAO;
import com.facebook.business.audience.consumer.daos.interfaces.AudienceConsumerSyncStatusDAO;
import com.facebook.business.audience.consumer.managers.impls.AudienceConsumerSyncManagerImpl;
import com.facebook.business.audience.consumer.managers.impls.MetaAudienceConsumerPublishManagerImpl;
import com.facebook.business.audience.consumer.managers.interfaces.AudienceConsumerPublishManager;
import com.facebook.business.audience.consumer.managers.interfaces.AudienceConsumerSyncManager;
import com.facebook.business.audience.consumer.services.impls.AudienceConsumerServiceImpl;
import com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService;
import com.facebook.business.audience.daos.impl.AudienceDaoImpl;
import com.facebook.business.audience.daos.impl.AudienceRuleDaoImpl;
import com.facebook.business.audience.daos.impl.AudienceStoreDaoImpl;
import com.facebook.business.audience.daos.impl.AudienceTableMetadataDaoImpl;
import com.facebook.business.audience.daos.interfaces.AudienceDao;
import com.facebook.business.audience.daos.interfaces.AudienceRuleDao;
import com.facebook.business.audience.daos.interfaces.AudienceStoreDao;
import com.facebook.business.audience.daos.interfaces.AudienceTableMetadataDao;
import com.facebook.business.audience.managers.impls.AudienceDataManagerImpl;
import com.facebook.business.audience.managers.impls.AudienceRuleManagerImpl;
import com.facebook.business.audience.managers.interfaces.AudienceDataManager;
import com.facebook.business.audience.managers.interfaces.AudienceRuleManager;
import com.facebook.business.audience.services.impls.AudienceServiceImpl;
import com.facebook.business.audience.services.impls.AudienceStoreServiceImpl;
import com.facebook.business.audience.services.interfaces.AudienceService;
import com.facebook.business.audience.services.interfaces.AudienceStoreService;
import com.facebook.business.cloudbridge.config.access.AudienceConsumerAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceConsumerAccessPatternsImpl;
import com.facebook.business.cloudbridge.config.access.AudienceConsumerPublishStatusAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceConsumerPublishStatusAccessPatternsImpl;
import com.facebook.business.cloudbridge.config.access.AudienceConsumerSyncStatusAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceConsumerSyncStatusAccessPatternsImpl;
import com.facebook.business.cloudbridge.config.access.AudienceRecordAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceRecordAccessPatternsImpl;
import com.facebook.business.cloudbridge.config.access.AudienceRuleAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceRuleAccessPatternsImpl;
import com.facebook.business.cloudbridge.config.access.AudienceStoreAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceStoreAccessPatternsImpl;
import com.facebook.business.cloudbridge.config.access.AudienceTableMetadataAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceTableMetadataAccessPatternsImpl;
import com.facebook.business.storage.StorageModule;
import dagger.Binds;
import dagger.Module;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Module(includes={StorageModule.class})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00f8\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH'J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0010H'J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0013H'J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H'J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u001aH'J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH'J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H'J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H'J\u0010\u0010'\u001a\u00020(2\u0006\u0010\u0004\u001a\u00020)H'J\u0010\u0010*\u001a\u00020+2\u0006\u0010\u0004\u001a\u00020,H'J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H'J\u0010\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H'J\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H'J\u0010\u00109\u001a\u00020:2\u0006\u0010\u0004\u001a\u00020;H'J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H'J\u0010\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH'J\u0010\u0010D\u001a\u00020E2\u0006\u0010\u0004\u001a\u00020FH'J\u0010\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH'J\u0010\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020NH'\u00a8\u0006O"}, d2={"Lcom/facebook/business/audience/AudienceModule;", "", "provideAudienceConsumerAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerAccessPatterns;", "impl", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerAccessPatternsImpl;", "provideAudienceConsumerDao", "Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerDAO;", "audienceConsumerServiceImpl", "Lcom/facebook/business/audience/consumer/daos/impls/AudienceConsumerDAOImpl;", "provideAudienceConsumerPublishDAO", "Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerPublishDAO;", "audienceConsumerPublishDAOImpl", "Lcom/facebook/business/audience/consumer/daos/impls/AudienceConsumerPublishDAOImpl;", "provideAudienceConsumerPublishStatusAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerPublishStatusAccessPatterns;", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerPublishStatusAccessPatternsImpl;", "provideAudienceConsumerService", "Lcom/facebook/business/audience/consumer/services/interfaces/AudienceConsumerService;", "Lcom/facebook/business/audience/consumer/services/impls/AudienceConsumerServiceImpl;", "provideAudienceConsumerSyncManager", "Lcom/facebook/business/audience/consumer/managers/interfaces/AudienceConsumerSyncManager;", "audienceConsumerSyncManagerImpl", "Lcom/facebook/business/audience/consumer/managers/impls/AudienceConsumerSyncManagerImpl;", "provideAudienceConsumerSyncStatusAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerSyncStatusAccessPatterns;", "Lcom/facebook/business/cloudbridge/config/access/AudienceConsumerSyncStatusAccessPatternsImpl;", "provideAudienceConsumerSyncStatusDAO", "Lcom/facebook/business/audience/consumer/daos/interfaces/AudienceConsumerSyncStatusDAO;", "audienceConsumerSyncStatusDAOImpl", "Lcom/facebook/business/audience/consumer/daos/impls/AudienceConsumerSyncStatusDAOImpl;", "provideAudienceDao", "Lcom/facebook/business/audience/daos/interfaces/AudienceDao;", "audienceDaoImpl", "Lcom/facebook/business/audience/daos/impl/AudienceDaoImpl;", "provideAudienceDataManager", "Lcom/facebook/business/audience/managers/interfaces/AudienceDataManager;", "audienceDataManagerImpl", "Lcom/facebook/business/audience/managers/impls/AudienceDataManagerImpl;", "provideAudienceRecordAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/AudienceRecordAccessPatterns;", "Lcom/facebook/business/cloudbridge/config/access/AudienceRecordAccessPatternsImpl;", "provideAudienceRuleAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/AudienceRuleAccessPatterns;", "Lcom/facebook/business/cloudbridge/config/access/AudienceRuleAccessPatternsImpl;", "provideAudienceRuleDao", "Lcom/facebook/business/audience/daos/interfaces/AudienceRuleDao;", "audienceRuleDaoImpl", "Lcom/facebook/business/audience/daos/impl/AudienceRuleDaoImpl;", "provideAudienceRuleManager", "Lcom/facebook/business/audience/managers/interfaces/AudienceRuleManager;", "audienceRuleManagerImpl", "Lcom/facebook/business/audience/managers/impls/AudienceRuleManagerImpl;", "provideAudienceService", "Lcom/facebook/business/audience/services/interfaces/AudienceService;", "audienceServiceImpl", "Lcom/facebook/business/audience/services/impls/AudienceServiceImpl;", "provideAudienceStoreAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/AudienceStoreAccessPatterns;", "Lcom/facebook/business/cloudbridge/config/access/AudienceStoreAccessPatternsImpl;", "provideAudienceStoreDao", "Lcom/facebook/business/audience/daos/interfaces/AudienceStoreDao;", "audienceStoreDaoImpl", "Lcom/facebook/business/audience/daos/impl/AudienceStoreDaoImpl;", "provideAudienceStoreService", "Lcom/facebook/business/audience/services/interfaces/AudienceStoreService;", "audienceStoreServiceImpl", "Lcom/facebook/business/audience/services/impls/AudienceStoreServiceImpl;", "provideAudienceTableMetadataAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/AudienceTableMetadataAccessPatterns;", "Lcom/facebook/business/cloudbridge/config/access/AudienceTableMetadataAccessPatternsImpl;", "provideAudienceTableMetadataDao", "Lcom/facebook/business/audience/daos/interfaces/AudienceTableMetadataDao;", "audienceTableMetadataDaoImpl", "Lcom/facebook/business/audience/daos/impl/AudienceTableMetadataDaoImpl;", "provideMetaAudienceConsumerPublishManager", "Lcom/facebook/business/audience/consumer/managers/interfaces/AudienceConsumerPublishManager;", "metaAudienceConsumerPublishManagerImpl", "Lcom/facebook/business/audience/consumer/managers/impls/MetaAudienceConsumerPublishManagerImpl;", "signals.cloudbridge.v2.audience.jar-java17"})
public interface AudienceModule {
    @Binds
    @Singleton
    @NotNull
    public AudienceConsumerService provideAudienceConsumerService(@NotNull AudienceConsumerServiceImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceStoreService provideAudienceStoreService(@NotNull AudienceStoreServiceImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceService provideAudienceService(@NotNull AudienceServiceImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceDao provideAudienceDao(@NotNull AudienceDaoImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceConsumerDAO provideAudienceConsumerDao(@NotNull AudienceConsumerDAOImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceConsumerSyncManager provideAudienceConsumerSyncManager(@NotNull AudienceConsumerSyncManagerImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceRuleManager provideAudienceRuleManager(@NotNull AudienceRuleManagerImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceConsumerPublishManager provideMetaAudienceConsumerPublishManager(@NotNull MetaAudienceConsumerPublishManagerImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceConsumerPublishDAO provideAudienceConsumerPublishDAO(@NotNull AudienceConsumerPublishDAOImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceConsumerSyncStatusDAO provideAudienceConsumerSyncStatusDAO(@NotNull AudienceConsumerSyncStatusDAOImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceStoreDao provideAudienceStoreDao(@NotNull AudienceStoreDaoImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceRuleDao provideAudienceRuleDao(@NotNull AudienceRuleDaoImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceDataManager provideAudienceDataManager(@NotNull AudienceDataManagerImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceStoreAccessPatterns provideAudienceStoreAccessPatterns(@NotNull AudienceStoreAccessPatternsImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceTableMetadataAccessPatterns provideAudienceTableMetadataAccessPatterns(@NotNull AudienceTableMetadataAccessPatternsImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceRecordAccessPatterns provideAudienceRecordAccessPatterns(@NotNull AudienceRecordAccessPatternsImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceRuleAccessPatterns provideAudienceRuleAccessPatterns(@NotNull AudienceRuleAccessPatternsImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceConsumerAccessPatterns provideAudienceConsumerAccessPatterns(@NotNull AudienceConsumerAccessPatternsImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceConsumerSyncStatusAccessPatterns provideAudienceConsumerSyncStatusAccessPatterns(@NotNull AudienceConsumerSyncStatusAccessPatternsImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceConsumerPublishStatusAccessPatterns provideAudienceConsumerPublishStatusAccessPatterns(@NotNull AudienceConsumerPublishStatusAccessPatternsImpl var1);

    @Binds
    @Singleton
    @NotNull
    public AudienceTableMetadataDao provideAudienceTableMetadataDao(@NotNull AudienceTableMetadataDaoImpl var1);
}

