/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.dynamodb.ConfigRepositoryDDBImpl
 *  com.facebook.business.cloudbridge.infra.core.DynamoDbConfig
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient
 *  software.amazon.awssdk.services.dynamodb.DynamoDbClient
 */
package com.facebook.business.cloudbridge.config.access.dynamodb;

import com.facebook.business.cloudbridge.config.access.dynamodb.ConfigRepositoryDDBImpl;
import com.facebook.business.cloudbridge.infra.core.DynamoDbConfig;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.time.Clock;
import javax.inject.Provider;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ConfigRepositoryDDBImpl_Factory
implements Factory<ConfigRepositoryDDBImpl> {
    private final Provider<DynamoDbConfig> dynamoDbConfigProvider;
    private final Provider<DynamoDbClient> dynamoDbClientProvider;
    private final Provider<DynamoDbEnhancedClient> dynamoDbEnhancedClientProvider;
    private final Provider<Clock> clockProvider;

    public ConfigRepositoryDDBImpl_Factory(Provider<DynamoDbConfig> dynamoDbConfigProvider, Provider<DynamoDbClient> dynamoDbClientProvider, Provider<DynamoDbEnhancedClient> dynamoDbEnhancedClientProvider, Provider<Clock> clockProvider) {
        this.dynamoDbConfigProvider = dynamoDbConfigProvider;
        this.dynamoDbClientProvider = dynamoDbClientProvider;
        this.dynamoDbEnhancedClientProvider = dynamoDbEnhancedClientProvider;
        this.clockProvider = clockProvider;
    }

    public ConfigRepositoryDDBImpl get() {
        return ConfigRepositoryDDBImpl_Factory.newInstance((DynamoDbConfig)this.dynamoDbConfigProvider.get(), (DynamoDbClient)this.dynamoDbClientProvider.get(), (DynamoDbEnhancedClient)this.dynamoDbEnhancedClientProvider.get(), (Clock)this.clockProvider.get());
    }

    public static ConfigRepositoryDDBImpl_Factory create(Provider<DynamoDbConfig> dynamoDbConfigProvider, Provider<DynamoDbClient> dynamoDbClientProvider, Provider<DynamoDbEnhancedClient> dynamoDbEnhancedClientProvider, Provider<Clock> clockProvider) {
        return new ConfigRepositoryDDBImpl_Factory(dynamoDbConfigProvider, dynamoDbClientProvider, dynamoDbEnhancedClientProvider, clockProvider);
    }

    public static ConfigRepositoryDDBImpl newInstance(DynamoDbConfig dynamoDbConfig, DynamoDbClient dynamoDbClient, DynamoDbEnhancedClient dynamoDbEnhancedClient, Clock clock) {
        return new ConfigRepositoryDDBImpl(dynamoDbConfig, dynamoDbClient, dynamoDbEnhancedClient, clock);
    }
}

