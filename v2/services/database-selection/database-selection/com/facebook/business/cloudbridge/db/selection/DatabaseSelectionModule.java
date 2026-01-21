/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ConfigDaoSettings
 *  com.facebook.business.cloudbridge.infra.core.DatabaseProviders
 *  com.facebook.business.cloudbridge.infra.core.JdbcMetadata
 *  com.facebook.business.cloudbridge.infra.core.StartupMetadata
 *  com.google.cloud.firestore.DocumentSnapshot
 *  com.google.cloud.firestore.Firestore
 *  dagger.Module
 *  dagger.Provides
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Provider
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.hibernate.SessionFactory
 *  org.jetbrains.annotations.NotNull
 *  software.amazon.awssdk.services.dynamodb.DynamoDbClient
 *  software.amazon.awssdk.services.dynamodb.model.AttributeValue
 *  software.amazon.awssdk.services.dynamodb.model.QueryRequest$Builder
 *  software.amazon.awssdk.services.dynamodb.model.QueryResponse
 *  software.amazon.awssdk.services.dynamodb.model.ScanRequest
 */
package com.facebook.business.cloudbridge.db.selection;

import com.facebook.business.cloudbridge.db.selection.DatabaseSelectionModule;
import com.facebook.business.cloudbridge.infra.core.ConfigDaoSettings;
import com.facebook.business.cloudbridge.infra.core.DatabaseProviders;
import com.facebook.business.cloudbridge.infra.core.JdbcMetadata;
import com.facebook.business.cloudbridge.infra.core.StartupMetadata;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import dagger.Module;
import dagger.Provides;
import io.vertx.core.json.JsonObject;
import java.util.Map;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.hibernate.SessionFactory;
import org.jetbrains.annotations.NotNull;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;
import software.amazon.awssdk.services.dynamodb.model.QueryRequest;
import software.amazon.awssdk.services.dynamodb.model.QueryResponse;
import software.amazon.awssdk.services.dynamodb.model.ScanRequest;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0016\u0010\f\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0002JP\u0010\u0012\u001a\u00020\u00132\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007J \u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0018\u0010\u001a\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0004H\u0002\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/db/selection/DatabaseSelectionModule;", "", "()V", "hasAccessToDynamoDB", "", "configDaoSettings", "Lcom/facebook/business/cloudbridge/infra/core/ConfigDaoSettings;", "dynamoDbClient", "Lsoftware/amazon/awssdk/services/dynamodb/DynamoDbClient;", "hasAccessToFirestore", "firestoreClient", "Lcom/google/cloud/firestore/Firestore;", "hasAccessToMariaDB", "sessionFactory", "Ljavax/inject/Provider;", "Lorg/hibernate/SessionFactory;", "hasCompletedMariaDBToDynamoDBMigration", "hasCompletedMariaDBToFirestoreDBMigration", "provideDatabaseProvider", "Lcom/facebook/business/cloudbridge/infra/core/DatabaseProviders;", "startupMetadata", "Lcom/facebook/business/cloudbridge/infra/core/StartupMetadata;", "jdbcMetadata", "Lcom/facebook/business/cloudbridge/infra/core/JdbcMetadata;", "selectDBProviderForAWS", "hasAccessToMDB", "selectDBProviderForGCP", "Companion", "signals.cloudbridge.v2.services.database-selection.jar-java17"})
public final class DatabaseSelectionModule {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Provides
    @Singleton
    @NotNull
    public final DatabaseProviders provideDatabaseProvider(@NotNull Provider<ConfigDaoSettings> configDaoSettings, @NotNull Provider<DynamoDbClient> dynamoDbClient, @NotNull Provider<Firestore> firestoreClient, @NotNull StartupMetadata startupMetadata, @NotNull JdbcMetadata jdbcMetadata, @NotNull Provider<SessionFactory> sessionFactory) {
        DatabaseProviders databaseProviders;
        Intrinsics.checkNotNullParameter(configDaoSettings, (String)"configDaoSettings");
        Intrinsics.checkNotNullParameter(dynamoDbClient, (String)"dynamoDbClient");
        Intrinsics.checkNotNullParameter(firestoreClient, (String)"firestoreClient");
        Intrinsics.checkNotNullParameter((Object)startupMetadata, (String)"startupMetadata");
        Intrinsics.checkNotNullParameter((Object)jdbcMetadata, (String)"jdbcMetadata");
        Intrinsics.checkNotNullParameter(sessionFactory, (String)"sessionFactory");
        boolean hasAccessToMDB = jdbcMetadata.isPresent() && this.hasAccessToMariaDB(sessionFactory);
        if (startupMetadata.getClusterType().isAws()) {
            Object object = configDaoSettings.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            ConfigDaoSettings configDaoSettings2 = (ConfigDaoSettings)object;
            Object object2 = dynamoDbClient.get();
            Intrinsics.checkNotNullExpressionValue((Object)object2, (String)"get(...)");
            databaseProviders = this.selectDBProviderForAWS(hasAccessToMDB, configDaoSettings2, (DynamoDbClient)object2);
        } else if (startupMetadata.getClusterType().isGcp()) {
            Object object = firestoreClient.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            databaseProviders = this.selectDBProviderForGCP((Firestore)object, hasAccessToMDB);
        } else {
            databaseProviders = DatabaseProviders.MARIA_DB;
        }
        return databaseProviders;
    }

    private final DatabaseProviders selectDBProviderForGCP(Firestore firestoreClient, boolean hasAccessToMDB) {
        DatabaseProviders databaseProviders;
        boolean hasAccessToFirestore2 = this.hasAccessToFirestore(firestoreClient);
        if (hasAccessToFirestore2 && !hasAccessToMDB) {
            logger.info((Function0)selectDBProviderForGCP.1.INSTANCE);
            databaseProviders = DatabaseProviders.FIRESTORE_DB;
        } else if (!hasAccessToFirestore2 && hasAccessToMDB) {
            logger.info((Function0)selectDBProviderForGCP.2.INSTANCE);
            databaseProviders = DatabaseProviders.MARIA_DB;
        } else {
            if (hasAccessToFirestore2 && hasAccessToMDB) {
                if (this.hasCompletedMariaDBToFirestoreDBMigration(firestoreClient)) {
                    logger.info((Function0)selectDBProviderForGCP.3.INSTANCE);
                    return DatabaseProviders.FIRESTORE_DB;
                }
                logger.info((Function0)selectDBProviderForGCP.4.INSTANCE);
                return DatabaseProviders.MARIA_DB;
            }
            databaseProviders = DatabaseProviders.PROVIDER_NOT_AVAILABLE;
        }
        return databaseProviders;
    }

    private final DatabaseProviders selectDBProviderForAWS(boolean hasAccessToMDB, ConfigDaoSettings configDaoSettings, DynamoDbClient dynamoDbClient) {
        DatabaseProviders databaseProviders;
        boolean hasAccessToDDB = this.hasAccessToDynamoDB(configDaoSettings, dynamoDbClient);
        if (hasAccessToDDB && !hasAccessToMDB) {
            logger.info((Function0)selectDBProviderForAWS.1.INSTANCE);
            databaseProviders = DatabaseProviders.DYNAMO_DB;
        } else if (hasAccessToMDB && !hasAccessToDDB) {
            logger.info((Function0)selectDBProviderForAWS.2.INSTANCE);
            databaseProviders = DatabaseProviders.MARIA_DB;
        } else if (hasAccessToMDB && hasAccessToDDB) {
            if (configDaoSettings.getDdbEnabled()) {
                logger.info((Function0)selectDBProviderForAWS.3.INSTANCE);
                databaseProviders = DatabaseProviders.DYNAMO_DB;
            } else {
                boolean hasCompletedMigrationFromMDBToDDB = this.hasCompletedMariaDBToDynamoDBMigration(configDaoSettings, dynamoDbClient);
                if (hasCompletedMigrationFromMDBToDDB) {
                    logger.info((Function0)selectDBProviderForAWS.4.INSTANCE);
                    databaseProviders = DatabaseProviders.DYNAMO_DB;
                } else {
                    logger.info((Function0)selectDBProviderForAWS.5.INSTANCE);
                    databaseProviders = DatabaseProviders.MARIA_DB;
                }
            }
        } else {
            databaseProviders = DatabaseProviders.PROVIDER_NOT_AVAILABLE;
        }
        return databaseProviders;
    }

    private final boolean hasAccessToMariaDB(Provider<SessionFactory> sessionFactory) {
        try {
            sessionFactory.get();
            return true;
        }
        catch (Exception e) {
            return false;
        }
    }

    private final boolean hasAccessToFirestore(Firestore firestoreClient) {
        try {
            firestoreClient.listCollections();
            return true;
        }
        catch (Exception e) {
            logger.info((Function0)new Function0<Object>(e){
                final /* synthetic */ Exception $e;
                {
                    this.$e = $e;
                    super(0);
                }

                public final Object invoke() {
                    return this.$e.getMessage();
                }
            });
            boolean bl = false;
            return bl;
        }
    }

    private final boolean hasAccessToDynamoDB(ConfigDaoSettings configDaoSettings, DynamoDbClient dynamoDbClient) {
        try {
            ScanRequest request = (ScanRequest)ScanRequest.builder().tableName(configDaoSettings.getDdbConfigTableName()).limit(Integer.valueOf(1)).build();
            dynamoDbClient.scan(request).hasItems();
            return true;
        }
        catch (Exception e) {
            logger.info((Function0)new Function0<Object>(e){
                final /* synthetic */ Exception $e;
                {
                    this.$e = $e;
                    super(0);
                }

                public final Object invoke() {
                    return this.$e.getMessage();
                }
            });
            return false;
        }
    }

    private final boolean hasCompletedMariaDBToFirestoreDBMigration(Firestore firestoreClient) {
        boolean bl;
        try {
            String migrationConfig = ((DocumentSnapshot)firestoreClient.collection("config").document("CLASS:MIGRATION_CONFIG~-").get().get()).getString("value");
            Boolean bl2 = new JsonObject(migrationConfig).getBoolean("MARIADB_MIGRATION_COMPLETED");
            Intrinsics.checkNotNull((Object)bl2);
            bl = bl2;
        }
        catch (Exception e) {
            logger.error((Function0)new Function0<Object>(e){
                final /* synthetic */ Exception $e;
                {
                    this.$e = $e;
                    super(0);
                }

                public final Object invoke() {
                    return this.$e.getMessage();
                }
            });
            bl = false;
        }
        return bl;
    }

    private final boolean hasCompletedMariaDBToDynamoDBMigration(ConfigDaoSettings configDaoSettings, DynamoDbClient dynamoDbClient) {
        try {
            QueryResponse result = dynamoDbClient.query(arg_0 -> DatabaseSelectionModule.hasCompletedMariaDBToDynamoDBMigration$lambda$0(configDaoSettings, arg_0));
            Integer n = result.count();
            Intrinsics.checkNotNullExpressionValue((Object)n, (String)"count(...)");
            if (((Number)n).intValue() > 0) {
                Map item = (Map)result.items().get(0);
                Object v = item.get("value");
                Intrinsics.checkNotNull(v);
                JsonObject jsonObject = new JsonObject(((AttributeValue)v).s());
                return Intrinsics.areEqual(jsonObject.getMap().get("MARIADB_MIGRATION_COMPLETED"), (Object)true);
            }
            return false;
        }
        catch (Exception e) {
            logger.info((Function0)new Function0<Object>(e){
                final /* synthetic */ Exception $e;
                {
                    this.$e = $e;
                    super(0);
                }

                public final Object invoke() {
                    return this.$e.getMessage();
                }
            });
            return false;
        }
    }

    private static final void hasCompletedMariaDBToDynamoDBMigration$lambda$0(ConfigDaoSettings $configDaoSettings, QueryRequest.Builder builder) {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)":pk", (Object)AttributeValue.fromS((String)"CLASS:MIGRATION_CONFIG")), TuplesKt.to((Object)":sk", (Object)AttributeValue.fromS((String)"-"))};
        builder.tableName($configDaoSettings.getDdbConfigTableName()).consistentRead(Boolean.valueOf(true)).limit(Integer.valueOf(1)).keyConditionExpression("pk = :pk and sk = :sk").expressionAttributeValues(MapsKt.mutableMapOf((Pair[])pairArray));
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/db/selection/DatabaseSelectionModule$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.services.database-selection.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

