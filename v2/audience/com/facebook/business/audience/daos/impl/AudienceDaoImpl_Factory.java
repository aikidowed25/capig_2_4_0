/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceAggregator
 *  com.facebook.business.audience.infra.AudienceDatabase
 *  com.facebook.business.audience.infra.AudienceFetcher
 *  com.facebook.business.audience.infra.AudienceTableManager
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.access.AudienceRecordAccessPatterns
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.daos.impl;

import com.facebook.business.audience.daos.impl.AudienceDaoImpl;
import com.facebook.business.audience.daos.interfaces.AudienceRuleDao;
import com.facebook.business.audience.infra.AudienceAggregator;
import com.facebook.business.audience.infra.AudienceDatabase;
import com.facebook.business.audience.infra.AudienceFetcher;
import com.facebook.business.audience.infra.AudienceTableManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.access.AudienceRecordAccessPatterns;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceDaoImpl_Factory
implements Factory<AudienceDaoImpl> {
    private final Provider<AudienceRecordAccessPatterns> audienceRecordAccessPatternsProvider;
    private final Provider<AudienceFetcher> audienceFetcherProvider;
    private final Provider<AudienceAggregator> audienceAggregatorProvider;
    private final Provider<AudienceTableManager> audienceTableManagerProvider;
    private final Provider<AudienceRuleDao> audienceRuleDaoProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<AudienceDatabase> audienceDatabaseProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public AudienceDaoImpl_Factory(Provider<AudienceRecordAccessPatterns> audienceRecordAccessPatternsProvider, Provider<AudienceFetcher> audienceFetcherProvider, Provider<AudienceAggregator> audienceAggregatorProvider, Provider<AudienceTableManager> audienceTableManagerProvider, Provider<AudienceRuleDao> audienceRuleDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AudienceDatabase> audienceDatabaseProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.audienceRecordAccessPatternsProvider = audienceRecordAccessPatternsProvider;
        this.audienceFetcherProvider = audienceFetcherProvider;
        this.audienceAggregatorProvider = audienceAggregatorProvider;
        this.audienceTableManagerProvider = audienceTableManagerProvider;
        this.audienceRuleDaoProvider = audienceRuleDaoProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.audienceDatabaseProvider = audienceDatabaseProvider;
        this.scopesProvider = scopesProvider;
    }

    public AudienceDaoImpl get() {
        return AudienceDaoImpl_Factory.newInstance((AudienceRecordAccessPatterns)this.audienceRecordAccessPatternsProvider.get(), (AudienceFetcher)this.audienceFetcherProvider.get(), (AudienceAggregator)this.audienceAggregatorProvider.get(), (AudienceTableManager)this.audienceTableManagerProvider.get(), (AudienceRuleDao)this.audienceRuleDaoProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (AudienceDatabase)this.audienceDatabaseProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static AudienceDaoImpl_Factory create(Provider<AudienceRecordAccessPatterns> audienceRecordAccessPatternsProvider, Provider<AudienceFetcher> audienceFetcherProvider, Provider<AudienceAggregator> audienceAggregatorProvider, Provider<AudienceTableManager> audienceTableManagerProvider, Provider<AudienceRuleDao> audienceRuleDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AudienceDatabase> audienceDatabaseProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new AudienceDaoImpl_Factory(audienceRecordAccessPatternsProvider, audienceFetcherProvider, audienceAggregatorProvider, audienceTableManagerProvider, audienceRuleDaoProvider, clusterMetadataProvider, audienceDatabaseProvider, scopesProvider);
    }

    public static AudienceDaoImpl newInstance(AudienceRecordAccessPatterns audienceRecordAccessPatterns, AudienceFetcher audienceFetcher, AudienceAggregator audienceAggregator, AudienceTableManager audienceTableManager, AudienceRuleDao audienceRuleDao, ClusterMetadata clusterMetadata, AudienceDatabase audienceDatabase, CloudBridgeScopes scopes) {
        return new AudienceDaoImpl(audienceRecordAccessPatterns, audienceFetcher, audienceAggregator, audienceTableManager, audienceRuleDao, clusterMetadata, audienceDatabase, scopes);
    }
}

