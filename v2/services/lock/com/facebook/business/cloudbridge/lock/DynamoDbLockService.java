/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.amazonaws.services.dynamodbv2.AcquireLockOptions
 *  com.amazonaws.services.dynamodbv2.AmazonDynamoDBLockClient
 *  com.amazonaws.services.dynamodbv2.AmazonDynamoDBLockClientOptions
 *  com.amazonaws.services.dynamodbv2.LockItem
 *  com.facebook.business.cloudbridge.infra.core.DynamoDbConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.time.Duration
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  kotlinx.coroutines.DelayKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.dynamodb.DynamoDbClient
 */
package com.facebook.business.cloudbridge.lock;

import com.amazonaws.services.dynamodbv2.AcquireLockOptions;
import com.amazonaws.services.dynamodbv2.AmazonDynamoDBLockClient;
import com.amazonaws.services.dynamodbv2.AmazonDynamoDBLockClientOptions;
import com.amazonaws.services.dynamodbv2.LockItem;
import com.facebook.business.cloudbridge.infra.core.DynamoDbConfig;
import com.facebook.business.cloudbridge.lock.DynamoDbLockService;
import com.facebook.business.cloudbridge.lock.LockService;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.DelayKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J+\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0014\u0010\u0015JO\u0010\u0016\u001a\u0002H\u0017\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u001c\u0010\u0019\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001aH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001d\u0010\u001eR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/lock/DynamoDbLockService;", "Lcom/facebook/business/cloudbridge/lock/LockService;", "dynamoDBClient", "Lsoftware/amazon/awssdk/services/dynamodb/DynamoDbClient;", "dynamoDBConfig", "Lcom/facebook/business/cloudbridge/infra/core/DynamoDbConfig;", "(Lsoftware/amazon/awssdk/services/dynamodb/DynamoDbClient;Lcom/facebook/business/cloudbridge/infra/core/DynamoDbConfig;)V", "client", "Lcom/amazonaws/services/dynamodbv2/AmazonDynamoDBLockClient;", "options", "Lcom/amazonaws/services/dynamodbv2/AmazonDynamoDBLockClientOptions;", "kotlin.jvm.PlatformType", "acquireLock", "Lcom/amazonaws/services/dynamodbv2/LockItem;", "key", "", "attemptCount", "", "retryDelay", "Lkotlin/time/Duration;", "acquireLock-exY8QGI", "(Ljava/lang/String;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withLock", "T", "lockKey", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "withLock-1Y68eR8", "(Ljava/lang/String;IJLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.services.lock.jar-java17"})
public final class DynamoDbLockService
implements LockService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private final AmazonDynamoDBLockClientOptions options;
    @NotNull
    private final AmazonDynamoDBLockClient client;
    @NotNull
    private static final String PK_PREFIX = "LOCK_KEY";
    @NotNull
    private static final String SK_VALUE = "-";
    private static final boolean createHeartbeatBackgroundThread = true;
    private static final long leaseDuration = DurationKt.toDuration((int)5, (DurationUnit)DurationUnit.MINUTES);
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    /*
     * WARNING - void declaration
     */
    @Inject
    public DynamoDbLockService(@NotNull DynamoDbClient dynamoDBClient, @NotNull DynamoDbConfig dynamoDBConfig) {
        void it;
        AmazonDynamoDBLockClient amazonDynamoDBLockClient;
        Intrinsics.checkNotNullParameter((Object)dynamoDBClient, (String)"dynamoDBClient");
        Intrinsics.checkNotNullParameter((Object)dynamoDBConfig, (String)"dynamoDBConfig");
        this.options = AmazonDynamoDBLockClientOptions.builder((DynamoDbClient)dynamoDBClient, (String)dynamoDBConfig.getConfigTableName()).withPartitionKeyName("pk").withSortKeyName("sk").withCreateHeartbeatBackgroundThread(Boolean.valueOf(true)).withTimeUnit(TimeUnit.SECONDS).withLeaseDuration(Long.valueOf(Duration.getInWholeSeconds-impl((long)leaseDuration))).build();
        AmazonDynamoDBLockClient amazonDynamoDBLockClient2 = amazonDynamoDBLockClient = new AmazonDynamoDBLockClient(this.options);
        DynamoDbLockService dynamoDbLockService = this;
        boolean bl = false;
        it.assertLockTableExists();
        dynamoDbLockService.client = amazonDynamoDBLockClient;
    }

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    public <T> Object withLock-1Y68eR8(@NotNull String var1_1, int var2_2, long var3_3, @NotNull Function1<? super Continuation<? super T>, ? extends Object> var5_4, @NotNull Continuation<? super T> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    private final Object acquireLock-exY8QGI(String var1_1, int var2_2, long var3_3, Continuation<? super LockItem> $completion) {
        if (!($completion instanceof acquireLock.1)) ** GOTO lbl-1000
        var12_5 = $completion;
        if ((var12_5.label & -2147483648) != 0) {
            var12_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                long J$0;
                int I$0;
                int I$1;
                /* synthetic */ Object result;
                final /* synthetic */ DynamoDbLockService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DynamoDbLockService.access$acquireLock-exY8QGI(this.this$0, null, 0, 0L, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var13_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                lockOptions = AcquireLockOptions.builder((String)("LOCK_KEY:" + (String)key)).withSortKey("-").withShouldSkipBlockingWait(true).build();
                var7_9 = attemptCount - true;
                var8_10 = 0;
lbl15:
                // 2 sources

                while (var8_10 < var7_9) {
                    $i$a$-repeat-DynamoDbLockService$acquireLock$2 = false;
                    try {
                        v0 = this.client.acquireLock(lockOptions);
                        Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"acquireLock(...)");
                        return v0;
                    }
                    catch (Exception e) {
                        DynamoDbLockService.logger.info("Failed to acquire lock due to " + e.getMessage() + ". Retrying lock acquisition in " + Duration.toString-impl((long)retryDelay));
                        $continuation.L$0 = this;
                        $continuation.L$1 = lockOptions;
                        $continuation.J$0 = retryDelay;
                        $continuation.I$0 = var7_9;
                        $continuation.I$1 = var8_10;
                        $continuation.label = 1;
                        v1 = DelayKt.delay-VtjQ1oo((long)retryDelay, (Continuation)$continuation);
                        if (v1 == var13_7) {
                            return var13_7;
                        }
                        ** GOTO lbl44
                    }
                }
                break;
            }
            case 1: {
                $i$a$-repeat-DynamoDbLockService$acquireLock$2 = false;
                var8_10 = $continuation.I$1;
                var7_9 = $continuation.I$0;
                retryDelay = $continuation.J$0;
                lockOptions = (AcquireLockOptions)$continuation.L$1;
                this = (DynamoDbLockService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl44:
                // 2 sources

                ++var8_10;
                ** GOTO lbl15
            }
        }
        v2 = this.client.acquireLock(lockOptions);
        Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"acquireLock(...)");
        return v2;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$acquireLock-exY8QGI(DynamoDbLockService $this, String key, int attemptCount, long retryDelay, Continuation $completion) {
        return $this.acquireLock-exY8QGI(key, attemptCount, retryDelay, (Continuation<? super LockItem>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u00020\tX\u0082\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/lock/DynamoDbLockService$Companion;", "", "()V", "PK_PREFIX", "", "SK_VALUE", "createHeartbeatBackgroundThread", "", "leaseDuration", "Lkotlin/time/Duration;", "J", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.services.lock.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

