/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.DynamoDbConfig
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.dynamodb.DynamoDbClient
 */
package com.facebook.business.cloudbridge.lock;

import com.facebook.business.cloudbridge.infra.core.DynamoDbConfig;
import com.facebook.business.cloudbridge.lock.DynamoDbLockService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DynamoDbLockService_Factory
implements Factory<DynamoDbLockService> {
    private final Provider<DynamoDbClient> dynamoDBClientProvider;
    private final Provider<DynamoDbConfig> dynamoDBConfigProvider;

    public DynamoDbLockService_Factory(Provider<DynamoDbClient> dynamoDBClientProvider, Provider<DynamoDbConfig> dynamoDBConfigProvider) {
        this.dynamoDBClientProvider = dynamoDBClientProvider;
        this.dynamoDBConfigProvider = dynamoDBConfigProvider;
    }

    public DynamoDbLockService get() {
        return DynamoDbLockService_Factory.newInstance((DynamoDbClient)this.dynamoDBClientProvider.get(), (DynamoDbConfig)this.dynamoDBConfigProvider.get());
    }

    public static DynamoDbLockService_Factory create(Provider<DynamoDbClient> dynamoDBClientProvider, Provider<DynamoDbConfig> dynamoDBConfigProvider) {
        return new DynamoDbLockService_Factory(dynamoDBClientProvider, dynamoDBConfigProvider);
    }

    public static DynamoDbLockService newInstance(DynamoDbClient dynamoDBClient, DynamoDbConfig dynamoDBConfig) {
        return new DynamoDbLockService(dynamoDBClient, dynamoDBConfig);
    }
}

