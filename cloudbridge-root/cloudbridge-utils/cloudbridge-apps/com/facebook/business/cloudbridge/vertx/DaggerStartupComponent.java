/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.DynamoDBLimitService
 *  com.facebook.business.cloudbridge.DynamoDBLimitServiceImpl
 *  com.facebook.business.cloudbridge.DynamoDBLimitServiceImpl_Factory
 *  com.facebook.business.cloudbridge.DynamoDBLimitServiceNoop_Factory
 *  com.facebook.business.cloudbridge.DynamoDBModule
 *  com.facebook.business.cloudbridge.DynamoDBModule_ProvideClientFactory
 *  com.facebook.business.cloudbridge.DynamoDBModule_ProvideDatabaseLimitServiceFactory
 *  com.facebook.business.cloudbridge.DynamoDBModule_ProvideEnhanceClientFactory
 *  com.facebook.business.cloudbridge.FirestoreDBModule
 *  com.facebook.business.cloudbridge.FirestoreDBModule_ProvideClientFactory
 *  com.facebook.business.cloudbridge.SessionFactoryModule
 *  com.facebook.business.cloudbridge.SessionFactoryModule_ProvideDataSourceFactory
 *  com.facebook.business.cloudbridge.SessionFactoryModule_ProvideSessionFactoryFactory
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  com.facebook.business.cloudbridge.config.access.PaginatedConfigRepository
 *  com.facebook.business.cloudbridge.config.access.dynamodb.ConfigRepositoryDDBImpl
 *  com.facebook.business.cloudbridge.config.access.firestoredb.ConfigRepositoryFirestoreDBImpl
 *  com.facebook.business.cloudbridge.config.access.rdbms.ConfigRepositoryRdbmsImpl
 *  com.facebook.business.cloudbridge.config.module.ConfigRepositoryModule
 *  com.facebook.business.cloudbridge.config.module.ConfigRepositoryModule_ProvideConfigRepositoryFactory
 *  com.facebook.business.cloudbridge.config.module.ConfigRepositoryModule_ProvideDynamoDbConfigFactory
 *  com.facebook.business.cloudbridge.config.module.ConfigRepositoryModule_ProvideFirestoreDbConfigFactory
 *  com.facebook.business.cloudbridge.config.module.ConfigRepositoryModule_ProvidePaginatedConfigRepositoryFactory
 *  com.facebook.business.cloudbridge.db.selection.DatabaseSelectionModule
 *  com.facebook.business.cloudbridge.db.selection.DatabaseSelectionModule_ProvideDatabaseProviderFactory
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.ConfigDaoSettings
 *  com.facebook.business.cloudbridge.infra.core.DatabaseProviders
 *  com.facebook.business.cloudbridge.infra.core.DynamoDbConfig
 *  com.facebook.business.cloudbridge.infra.core.FirestoreDbConfig
 *  com.facebook.business.cloudbridge.infra.core.JdbcMetadata
 *  com.facebook.business.cloudbridge.infra.core.StartupMetadata
 *  com.facebook.business.cloudbridge.infra.core.impl.ClusterDataServiceModule
 *  com.facebook.business.cloudbridge.infra.core.impl.ClusterDataServiceModule_ProvideClusterDataServiceFactory
 *  com.facebook.business.cloudbridge.infra.core.impl.db.DbClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.impl.db.DbClusterDataService_Factory
 *  com.facebook.business.cloudbridge.lock.DynamoDbLockService
 *  com.facebook.business.cloudbridge.lock.DynamoDbLockService_Factory
 *  com.facebook.business.cloudbridge.lock.FirestoreDbLockService
 *  com.facebook.business.cloudbridge.lock.FirestoreDbLockService_Factory
 *  com.facebook.business.cloudbridge.lock.LockService
 *  com.facebook.business.cloudbridge.lock.LockServiceModule
 *  com.facebook.business.cloudbridge.lock.LockServiceModule_ProvideLockServiceFactory
 *  com.facebook.business.cloudbridge.lock.MariaDBLockService
 *  com.facebook.business.cloudbridge.lock.MariaDBLockService_Factory
 *  com.facebook.business.cloudbridge.lock.StandaloneLockService_Factory
 *  com.google.cloud.firestore.Firestore
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.DoubleCheck
 *  dagger.internal.Preconditions
 *  javax.inject.Provider
 *  org.hibernate.SessionFactory
 *  software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient
 *  software.amazon.awssdk.services.dynamodb.DynamoDbClient
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.DynamoDBLimitService;
import com.facebook.business.cloudbridge.DynamoDBLimitServiceImpl;
import com.facebook.business.cloudbridge.DynamoDBLimitServiceImpl_Factory;
import com.facebook.business.cloudbridge.DynamoDBLimitServiceNoop_Factory;
import com.facebook.business.cloudbridge.DynamoDBModule;
import com.facebook.business.cloudbridge.DynamoDBModule_ProvideClientFactory;
import com.facebook.business.cloudbridge.DynamoDBModule_ProvideDatabaseLimitServiceFactory;
import com.facebook.business.cloudbridge.DynamoDBModule_ProvideEnhanceClientFactory;
import com.facebook.business.cloudbridge.FirestoreDBModule;
import com.facebook.business.cloudbridge.FirestoreDBModule_ProvideClientFactory;
import com.facebook.business.cloudbridge.SessionFactoryModule;
import com.facebook.business.cloudbridge.SessionFactoryModule_ProvideDataSourceFactory;
import com.facebook.business.cloudbridge.SessionFactoryModule_ProvideSessionFactoryFactory;
import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import com.facebook.business.cloudbridge.config.access.PaginatedConfigRepository;
import com.facebook.business.cloudbridge.config.access.dynamodb.ConfigRepositoryDDBImpl;
import com.facebook.business.cloudbridge.config.access.dynamodb.ConfigRepositoryDDBImpl_Factory;
import com.facebook.business.cloudbridge.config.access.firestoredb.ConfigRepositoryFirestoreDBImpl;
import com.facebook.business.cloudbridge.config.access.firestoredb.ConfigRepositoryFirestoreDBImpl_Factory;
import com.facebook.business.cloudbridge.config.access.rdbms.ConfigRepositoryRdbmsImpl;
import com.facebook.business.cloudbridge.config.access.rdbms.ConfigRepositoryRdbmsImpl_Factory;
import com.facebook.business.cloudbridge.config.module.ConfigRepositoryModule;
import com.facebook.business.cloudbridge.config.module.ConfigRepositoryModule_ProvideConfigRepositoryFactory;
import com.facebook.business.cloudbridge.config.module.ConfigRepositoryModule_ProvideDynamoDbConfigFactory;
import com.facebook.business.cloudbridge.config.module.ConfigRepositoryModule_ProvideFirestoreDbConfigFactory;
import com.facebook.business.cloudbridge.config.module.ConfigRepositoryModule_ProvidePaginatedConfigRepositoryFactory;
import com.facebook.business.cloudbridge.db.selection.DatabaseSelectionModule;
import com.facebook.business.cloudbridge.db.selection.DatabaseSelectionModule_ProvideDatabaseProviderFactory;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.ConfigDaoSettings;
import com.facebook.business.cloudbridge.infra.core.DatabaseProviders;
import com.facebook.business.cloudbridge.infra.core.DynamoDbConfig;
import com.facebook.business.cloudbridge.infra.core.FirestoreDbConfig;
import com.facebook.business.cloudbridge.infra.core.JdbcMetadata;
import com.facebook.business.cloudbridge.infra.core.StartupMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.ClusterDataServiceModule;
import com.facebook.business.cloudbridge.infra.core.impl.ClusterDataServiceModule_ProvideClusterDataServiceFactory;
import com.facebook.business.cloudbridge.infra.core.impl.db.DbClusterDataService;
import com.facebook.business.cloudbridge.infra.core.impl.db.DbClusterDataService_Factory;
import com.facebook.business.cloudbridge.lock.DynamoDbLockService;
import com.facebook.business.cloudbridge.lock.DynamoDbLockService_Factory;
import com.facebook.business.cloudbridge.lock.FirestoreDbLockService;
import com.facebook.business.cloudbridge.lock.FirestoreDbLockService_Factory;
import com.facebook.business.cloudbridge.lock.LockService;
import com.facebook.business.cloudbridge.lock.LockServiceModule;
import com.facebook.business.cloudbridge.lock.LockServiceModule_ProvideLockServiceFactory;
import com.facebook.business.cloudbridge.lock.MariaDBLockService;
import com.facebook.business.cloudbridge.lock.MariaDBLockService_Factory;
import com.facebook.business.cloudbridge.lock.StandaloneLockService_Factory;
import com.facebook.business.cloudbridge.vertx.StartupComponent;
import com.facebook.business.cloudbridge.vertx.StartupEnvironmentService;
import com.facebook.business.cloudbridge.vertx.StartupSupportModule;
import com.facebook.business.cloudbridge.vertx.StartupSupportModule_ClockFactory;
import com.facebook.business.cloudbridge.vertx.StartupSupportModule_ConfigDaoSettingsFactory;
import com.facebook.business.cloudbridge.vertx.StartupSupportModule_JdbcMetadataFactory;
import com.facebook.business.cloudbridge.vertx.StartupSupportModule_StartupMetadataFactory;
import com.google.cloud.firestore.Firestore;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import java.time.Clock;
import javax.inject.Provider;
import javax.sql.DataSource;
import org.hibernate.SessionFactory;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;

@DaggerGenerated
public final class DaggerStartupComponent {
    private DaggerStartupComponent() {
    }

    public static StartupComponent.Builder builder() {
        return new Builder();
    }

    private static final class Builder
    implements StartupComponent.Builder {
        private StartupSupportModule startupSupportModule;

        private Builder() {
        }

        @Override
        public Builder supportModule(StartupSupportModule module) {
            this.startupSupportModule = (StartupSupportModule)Preconditions.checkNotNull((Object)module);
            return this;
        }

        @Override
        public StartupComponent build() {
            Preconditions.checkBuilderRequirement((Object)this.startupSupportModule, StartupSupportModule.class);
            return new StartupComponentImpl(this.startupSupportModule, new ConfigRepositoryModule(), new DatabaseSelectionModule(), new SessionFactoryModule(), new DynamoDBModule(), new FirestoreDBModule(), new LockServiceModule(), new ClusterDataServiceModule());
        }
    }

    private static final class StartupComponentImpl
    implements StartupComponent {
        private final ClusterDataServiceModule clusterDataServiceModule;
        private final StartupComponentImpl startupComponentImpl = this;
        private Provider<Clock> clockProvider;
        private Provider<ConfigDaoSettings> configDaoSettingsProvider;
        private Provider<JdbcMetadata> jdbcMetadataProvider;
        private Provider<DataSource> provideDataSourceProvider;
        private Provider<SessionFactory> provideSessionFactoryProvider;
        private Provider<DynamoDbConfig> provideDynamoDbConfigProvider;
        private Provider<DynamoDbClient> provideClientProvider;
        private Provider<DynamoDbEnhancedClient> provideEnhanceClientProvider;
        private Provider<ConfigRepositoryDDBImpl> configRepositoryDDBImplProvider;
        private Provider<ConfigRepositoryRdbmsImpl> configRepositoryRdbmsImplProvider;
        private Provider<FirestoreDbConfig> provideFirestoreDbConfigProvider;
        private Provider<StartupMetadata> startupMetadataProvider;
        private Provider<Firestore> provideClientProvider2;
        private Provider<ConfigRepositoryFirestoreDBImpl> configRepositoryFirestoreDBImplProvider;
        private Provider<DatabaseProviders> provideDatabaseProvider;
        private Provider<ConfigRepository> provideConfigRepositoryProvider;
        private Provider<DynamoDbLockService> dynamoDbLockServiceProvider;
        private Provider<MariaDBLockService> mariaDBLockServiceProvider;
        private Provider<FirestoreDbLockService> firestoreDbLockServiceProvider;
        private Provider<LockService> provideLockServiceProvider;
        private Provider<DynamoDBLimitServiceImpl> dynamoDBLimitServiceImplProvider;
        private Provider<DynamoDBLimitService> provideDatabaseLimitServiceProvider;
        private Provider<DbClusterDataService> dbClusterDataServiceProvider;
        private Provider<PaginatedConfigRepository> providePaginatedConfigRepositoryProvider;

        private StartupComponentImpl(StartupSupportModule startupSupportModuleParam, ConfigRepositoryModule configRepositoryModuleParam, DatabaseSelectionModule databaseSelectionModuleParam, SessionFactoryModule sessionFactoryModuleParam, DynamoDBModule dynamoDBModuleParam, FirestoreDBModule firestoreDBModuleParam, LockServiceModule lockServiceModuleParam, ClusterDataServiceModule clusterDataServiceModuleParam) {
            this.clusterDataServiceModule = clusterDataServiceModuleParam;
            this.initialize(startupSupportModuleParam, configRepositoryModuleParam, databaseSelectionModuleParam, sessionFactoryModuleParam, dynamoDBModuleParam, firestoreDBModuleParam, lockServiceModuleParam, clusterDataServiceModuleParam);
        }

        private void initialize(StartupSupportModule startupSupportModuleParam, ConfigRepositoryModule configRepositoryModuleParam, DatabaseSelectionModule databaseSelectionModuleParam, SessionFactoryModule sessionFactoryModuleParam, DynamoDBModule dynamoDBModuleParam, FirestoreDBModule firestoreDBModuleParam, LockServiceModule lockServiceModuleParam, ClusterDataServiceModule clusterDataServiceModuleParam) {
            this.clockProvider = DoubleCheck.provider((Provider)StartupSupportModule_ClockFactory.create(startupSupportModuleParam));
            this.configDaoSettingsProvider = DoubleCheck.provider((Provider)StartupSupportModule_ConfigDaoSettingsFactory.create(startupSupportModuleParam));
            this.jdbcMetadataProvider = DoubleCheck.provider((Provider)StartupSupportModule_JdbcMetadataFactory.create(startupSupportModuleParam));
            this.provideDataSourceProvider = DoubleCheck.provider((Provider)SessionFactoryModule_ProvideDataSourceFactory.create((SessionFactoryModule)sessionFactoryModuleParam, this.jdbcMetadataProvider));
            this.provideSessionFactoryProvider = DoubleCheck.provider((Provider)SessionFactoryModule_ProvideSessionFactoryFactory.create((SessionFactoryModule)sessionFactoryModuleParam, this.jdbcMetadataProvider, this.provideDataSourceProvider));
            this.provideDynamoDbConfigProvider = DoubleCheck.provider((Provider)ConfigRepositoryModule_ProvideDynamoDbConfigFactory.create((ConfigRepositoryModule)configRepositoryModuleParam, this.configDaoSettingsProvider));
            this.provideClientProvider = DoubleCheck.provider((Provider)DynamoDBModule_ProvideClientFactory.create((DynamoDBModule)dynamoDBModuleParam, this.configDaoSettingsProvider));
            this.provideEnhanceClientProvider = DoubleCheck.provider((Provider)DynamoDBModule_ProvideEnhanceClientFactory.create((DynamoDBModule)dynamoDBModuleParam, this.provideClientProvider));
            this.configRepositoryDDBImplProvider = ConfigRepositoryDDBImpl_Factory.create(this.provideDynamoDbConfigProvider, this.provideClientProvider, this.provideEnhanceClientProvider, this.clockProvider);
            this.configRepositoryRdbmsImplProvider = ConfigRepositoryRdbmsImpl_Factory.create(this.provideSessionFactoryProvider, this.clockProvider);
            this.provideFirestoreDbConfigProvider = DoubleCheck.provider((Provider)ConfigRepositoryModule_ProvideFirestoreDbConfigFactory.create((ConfigRepositoryModule)configRepositoryModuleParam));
            this.startupMetadataProvider = DoubleCheck.provider((Provider)StartupSupportModule_StartupMetadataFactory.create(startupSupportModuleParam));
            this.provideClientProvider2 = DoubleCheck.provider((Provider)FirestoreDBModule_ProvideClientFactory.create((FirestoreDBModule)firestoreDBModuleParam, this.startupMetadataProvider));
            this.configRepositoryFirestoreDBImplProvider = ConfigRepositoryFirestoreDBImpl_Factory.create(this.provideFirestoreDbConfigProvider, this.provideClientProvider2, this.clockProvider);
            this.provideDatabaseProvider = DoubleCheck.provider((Provider)DatabaseSelectionModule_ProvideDatabaseProviderFactory.create((DatabaseSelectionModule)databaseSelectionModuleParam, this.configDaoSettingsProvider, this.provideClientProvider, this.provideClientProvider2, this.startupMetadataProvider, this.jdbcMetadataProvider, this.provideSessionFactoryProvider));
            this.provideConfigRepositoryProvider = DoubleCheck.provider((Provider)ConfigRepositoryModule_ProvideConfigRepositoryFactory.create((ConfigRepositoryModule)configRepositoryModuleParam, this.configRepositoryDDBImplProvider, this.configRepositoryRdbmsImplProvider, this.configRepositoryFirestoreDBImplProvider, this.provideDatabaseProvider));
            this.dynamoDbLockServiceProvider = DynamoDbLockService_Factory.create(this.provideClientProvider, this.provideDynamoDbConfigProvider);
            this.mariaDBLockServiceProvider = MariaDBLockService_Factory.create(this.provideDataSourceProvider);
            this.firestoreDbLockServiceProvider = FirestoreDbLockService_Factory.create(this.provideClientProvider2);
            this.provideLockServiceProvider = DoubleCheck.provider((Provider)LockServiceModule_ProvideLockServiceFactory.create((LockServiceModule)lockServiceModuleParam, this.dynamoDbLockServiceProvider, (Provider)StandaloneLockService_Factory.create(), this.mariaDBLockServiceProvider, this.startupMetadataProvider, this.provideDatabaseProvider, this.firestoreDbLockServiceProvider));
            this.dynamoDBLimitServiceImplProvider = DynamoDBLimitServiceImpl_Factory.create(this.provideClientProvider, this.configDaoSettingsProvider);
            this.provideDatabaseLimitServiceProvider = DoubleCheck.provider((Provider)DynamoDBModule_ProvideDatabaseLimitServiceFactory.create((DynamoDBModule)dynamoDBModuleParam, this.configDaoSettingsProvider, this.dynamoDBLimitServiceImplProvider, (Provider)DynamoDBLimitServiceNoop_Factory.create()));
            this.dbClusterDataServiceProvider = DbClusterDataService_Factory.create(this.provideConfigRepositoryProvider);
            this.providePaginatedConfigRepositoryProvider = DoubleCheck.provider((Provider)ConfigRepositoryModule_ProvidePaginatedConfigRepositoryFactory.create((ConfigRepositoryModule)configRepositoryModuleParam, this.configRepositoryDDBImplProvider, this.configRepositoryRdbmsImplProvider, this.configRepositoryFirestoreDBImplProvider, this.provideDatabaseProvider));
        }

        @Override
        public Clock clock() {
            return (Clock)this.clockProvider.get();
        }

        @Override
        public ConfigDaoSettings configDaoSettings() {
            return (ConfigDaoSettings)this.configDaoSettingsProvider.get();
        }

        @Override
        public SessionFactory sessionFactory() {
            return (SessionFactory)this.provideSessionFactoryProvider.get();
        }

        @Override
        public ConfigRepository configRepository() {
            return (ConfigRepository)this.provideConfigRepositoryProvider.get();
        }

        @Override
        public LockService lockService() {
            return (LockService)this.provideLockServiceProvider.get();
        }

        @Override
        public DynamoDBLimitService dynamoDBLimitService() {
            return (DynamoDBLimitService)this.provideDatabaseLimitServiceProvider.get();
        }

        @Override
        public ClusterDataService clusterDataService() {
            return ClusterDataServiceModule_ProvideClusterDataServiceFactory.provideClusterDataService((ClusterDataServiceModule)this.clusterDataServiceModule, this.dbClusterDataServiceProvider);
        }

        @Override
        public StartupEnvironmentService startupEnvironment() {
            return new StartupEnvironmentService(this.clusterDataService());
        }

        @Override
        public DatabaseProviders databaseProvider() {
            return (DatabaseProviders)this.provideDatabaseProvider.get();
        }

        @Override
        public PaginatedConfigRepository paginatedConfigRepository() {
            return (PaginatedConfigRepository)this.providePaginatedConfigRepositoryProvider.get();
        }
    }
}

