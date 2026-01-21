/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ConfigDaoSettings
 *  com.facebook.business.cloudbridge.infra.core.DatabaseProviders
 *  com.facebook.business.cloudbridge.infra.core.JdbcMetadata
 *  com.facebook.business.cloudbridge.infra.core.StartupMetadata
 *  com.google.cloud.firestore.Firestore
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  org.hibernate.SessionFactory
 *  software.amazon.awssdk.services.dynamodb.DynamoDbClient
 */
package com.facebook.business.cloudbridge.db.selection;

import com.facebook.business.cloudbridge.db.selection.DatabaseSelectionModule;
import com.facebook.business.cloudbridge.infra.core.ConfigDaoSettings;
import com.facebook.business.cloudbridge.infra.core.DatabaseProviders;
import com.facebook.business.cloudbridge.infra.core.JdbcMetadata;
import com.facebook.business.cloudbridge.infra.core.StartupMetadata;
import com.google.cloud.firestore.Firestore;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import org.hibernate.SessionFactory;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DatabaseSelectionModule_ProvideDatabaseProviderFactory
implements Factory<DatabaseProviders> {
    private final DatabaseSelectionModule module;
    private final Provider<ConfigDaoSettings> configDaoSettingsProvider;
    private final Provider<DynamoDbClient> dynamoDbClientProvider;
    private final Provider<Firestore> firestoreClientProvider;
    private final Provider<StartupMetadata> startupMetadataProvider;
    private final Provider<JdbcMetadata> jdbcMetadataProvider;
    private final Provider<SessionFactory> sessionFactoryProvider;

    public DatabaseSelectionModule_ProvideDatabaseProviderFactory(DatabaseSelectionModule module, Provider<ConfigDaoSettings> configDaoSettingsProvider, Provider<DynamoDbClient> dynamoDbClientProvider, Provider<Firestore> firestoreClientProvider, Provider<StartupMetadata> startupMetadataProvider, Provider<JdbcMetadata> jdbcMetadataProvider, Provider<SessionFactory> sessionFactoryProvider) {
        this.module = module;
        this.configDaoSettingsProvider = configDaoSettingsProvider;
        this.dynamoDbClientProvider = dynamoDbClientProvider;
        this.firestoreClientProvider = firestoreClientProvider;
        this.startupMetadataProvider = startupMetadataProvider;
        this.jdbcMetadataProvider = jdbcMetadataProvider;
        this.sessionFactoryProvider = sessionFactoryProvider;
    }

    public DatabaseProviders get() {
        return DatabaseSelectionModule_ProvideDatabaseProviderFactory.provideDatabaseProvider(this.module, this.configDaoSettingsProvider, this.dynamoDbClientProvider, this.firestoreClientProvider, (StartupMetadata)this.startupMetadataProvider.get(), (JdbcMetadata)this.jdbcMetadataProvider.get(), this.sessionFactoryProvider);
    }

    public static DatabaseSelectionModule_ProvideDatabaseProviderFactory create(DatabaseSelectionModule module, Provider<ConfigDaoSettings> configDaoSettingsProvider, Provider<DynamoDbClient> dynamoDbClientProvider, Provider<Firestore> firestoreClientProvider, Provider<StartupMetadata> startupMetadataProvider, Provider<JdbcMetadata> jdbcMetadataProvider, Provider<SessionFactory> sessionFactoryProvider) {
        return new DatabaseSelectionModule_ProvideDatabaseProviderFactory(module, configDaoSettingsProvider, dynamoDbClientProvider, firestoreClientProvider, startupMetadataProvider, jdbcMetadataProvider, sessionFactoryProvider);
    }

    public static DatabaseProviders provideDatabaseProvider(DatabaseSelectionModule instance, Provider<ConfigDaoSettings> configDaoSettings, Provider<DynamoDbClient> dynamoDbClient, Provider<Firestore> firestoreClient, StartupMetadata startupMetadata, JdbcMetadata jdbcMetadata, Provider<SessionFactory> sessionFactory) {
        return (DatabaseProviders)Preconditions.checkNotNullFromProvides((Object)instance.provideDatabaseProvider(configDaoSettings, dynamoDbClient, firestoreClient, startupMetadata, jdbcMetadata, sessionFactory));
    }
}

