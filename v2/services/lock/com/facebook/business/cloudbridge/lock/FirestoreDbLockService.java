/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.cloud.firestore.CollectionReference
 *  com.google.cloud.firestore.DocumentReference
 *  com.google.cloud.firestore.DocumentSnapshot
 *  com.google.cloud.firestore.Firestore
 *  com.google.cloud.firestore.Transaction
 *  com.google.cloud.firestore.Transaction$Function
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.time.Duration
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.lock;

import com.facebook.business.cloudbridge.lock.FirestoreDbLockService;
import com.facebook.business.cloudbridge.lock.LockNotAcquiredException;
import com.facebook.business.cloudbridge.lock.LockService;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.Transaction;
import java.lang.invoke.LambdaMetafactory;
import java.net.Inet4Address;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002JO\u0010\u0011\u001a\u0002H\u0012\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\b2\u001c\u0010\u0016\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0017H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001a\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/lock/FirestoreDbLockService;", "Lcom/facebook/business/cloudbridge/lock/LockService;", "firestoreClient", "Lcom/google/cloud/firestore/Firestore;", "(Lcom/google/cloud/firestore/Firestore;)V", "hostName", "", "leaseDuration", "Lkotlin/time/Duration;", "J", "lockCollection", "Lcom/google/cloud/firestore/CollectionReference;", "logger", "Lmu/KLogger;", "releaseLock", "", "lockKey", "withLock", "T", "attemptCount", "", "retryDelay", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "withLock-1Y68eR8", "(Ljava/lang/String;IJLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.lock.jar-java17"})
public final class FirestoreDbLockService
implements LockService {
    @NotNull
    private final Firestore firestoreClient;
    @NotNull
    private final KLogger logger;
    @NotNull
    private final String hostName;
    @NotNull
    private final CollectionReference lockCollection;
    private final long leaseDuration;

    @Inject
    public FirestoreDbLockService(@NotNull Firestore firestoreClient) {
        Intrinsics.checkNotNullParameter((Object)firestoreClient, (String)"firestoreClient");
        this.firestoreClient = firestoreClient;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
        this.hostName = Inet4Address.getLocalHost().getHostName() + UUID.randomUUID();
        CollectionReference collectionReference = this.firestoreClient.collection("lock");
        Intrinsics.checkNotNullExpressionValue((Object)collectionReference, (String)"collection(...)");
        this.lockCollection = collectionReference;
        this.leaseDuration = DurationKt.toDuration((int)5, (DurationUnit)DurationUnit.MINUTES);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public <T> Object withLock-1Y68eR8(@NotNull String var1_1, int var2_2, long var3_3, @NotNull Function1<? super Continuation<? super T>, ? extends Object> var5_4, @NotNull Continuation<? super T> $completion) {
        if (!($completion instanceof withLock.1)) ** GOTO lbl-1000
        var10_6 = $completion;
        if ((var10_6.label & -2147483648) != 0) {
            var10_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ FirestoreDbLockService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.withLock-1Y68eR8(null, 0, 0L, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                acquiredLock = (Boolean)this.firestoreClient.runTransaction((Transaction.Function)LambdaMetafactory.metafactory(null, null, null, (Lcom/google/cloud/firestore/Transaction;)Ljava/lang/Object;, withLock_1Y68eR8$lambda$0(com.facebook.business.cloudbridge.lock.FirestoreDbLockService java.lang.String com.google.cloud.firestore.Transaction ), (Lcom/google/cloud/firestore/Transaction;)Ljava/lang/Boolean;)((FirestoreDbLockService)this, (String)lockKey)).get();
                if (!Intrinsics.areEqual((Object)acquiredLock, (Object)Boxing.boxBoolean((boolean)true))) break;
                $continuation.L$0 = this;
                $continuation.L$1 = lockKey;
                $continuation.label = 1;
                v0 = block.invoke($continuation);
                ** if (v0 != var11_8) goto lbl22
lbl21:
                // 1 sources

                return var11_8;
lbl22:
                // 1 sources

                ** GOTO lbl30
            }
            case 1: {
                lockKey = (String)$continuation.L$1;
                this = (FirestoreDbLockService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl30:
                    // 2 sources

                    var8_10 = v0;
                    return var8_10;
                }
                catch (Throwable var8_11) {
                    throw var8_11;
                }
                finally {
                    this.releaseLock(lockKey);
                }
            }
        }
        throw new LockNotAcquiredException("Can't acquire lock for key " + lockKey + ". ");
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final boolean releaseLock(String lockKey) {
        Object object = this.firestoreClient.runTransaction(arg_0 -> FirestoreDbLockService.releaseLock$lambda$1(this, lockKey, arg_0)).get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (Boolean)object;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final Boolean withLock_1Y68eR8$lambda$0(FirestoreDbLockService this$0, String $lockKey, Transaction transaction) {
        boolean bl;
        this$0.logger.info((Function0)new Function0<Object>(this$0){
            final /* synthetic */ FirestoreDbLockService this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final Object invoke() {
                return "Acquiring lock with owner " + FirestoreDbLockService.access$getHostName$p(this.this$0);
            }
        });
        DocumentReference documentReference = this$0.lockCollection.document($lockKey);
        Intrinsics.checkNotNullExpressionValue((Object)documentReference, (String)"document(...)");
        DocumentReference lockRef = documentReference;
        DocumentSnapshot lockDoc = (DocumentSnapshot)transaction.get(lockRef).get();
        String currentOwnerId = lockDoc.getString("ownerId");
        Long leaseExpiry = lockDoc.getLong("expiresAt");
        this$0.logger.info((Function0)new Function0<Object>(currentOwnerId, leaseExpiry){
            final /* synthetic */ String $currentOwnerId;
            final /* synthetic */ Long $leaseExpiry;
            {
                this.$currentOwnerId = $currentOwnerId;
                this.$leaseExpiry = $leaseExpiry;
                super(0);
            }

            public final Object invoke() {
                return "Current lock owner is " + this.$currentOwnerId + ". Lease expires at " + this.$leaseExpiry;
            }
        });
        if (lockDoc.exists()) {
            Long l = leaseExpiry;
            Intrinsics.checkNotNull((Object)l);
            if (l >= Instant.now().toEpochMilli() && !Intrinsics.areEqual((Object)currentOwnerId, (Object)this$0.hostName)) {
                bl = false;
                return bl;
            }
        }
        long expiresAt = Instant.now().plusSeconds(Duration.getInWholeSeconds-impl((long)this$0.leaseDuration)).toEpochMilli();
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"ownerId", (Object)this$0.hostName), TuplesKt.to((Object)"expiresAt", (Object)expiresAt)};
        Map lockInfo = MapsKt.mapOf((Pair[])pairArray);
        transaction.set(lockRef, lockInfo);
        bl = true;
        return bl;
    }

    private static final Boolean releaseLock$lambda$1(FirestoreDbLockService this$0, String $lockKey, Transaction transaction) {
        boolean bl;
        DocumentReference documentReference = this$0.lockCollection.document($lockKey);
        Intrinsics.checkNotNullExpressionValue((Object)documentReference, (String)"document(...)");
        DocumentReference lockRef = documentReference;
        DocumentSnapshot lockDoc = (DocumentSnapshot)transaction.get(lockRef).get();
        String currentOwnerId = lockDoc.getString("ownerId");
        if (lockDoc.exists() && Intrinsics.areEqual((Object)currentOwnerId, (Object)this$0.hostName)) {
            transaction.delete(lockRef);
            bl = true;
        } else {
            bl = false;
        }
        return bl;
    }

    public static final /* synthetic */ String access$getHostName$p(FirestoreDbLockService $this) {
        return $this.hostName;
    }
}

