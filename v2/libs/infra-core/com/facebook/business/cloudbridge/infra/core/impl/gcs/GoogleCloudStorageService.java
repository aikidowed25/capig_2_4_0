/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.storage.CloudStorageService
 *  com.google.api.gax.paging.Page
 *  com.google.auth.Credentials
 *  com.google.auth.oauth2.ServiceAccountCredentials
 *  com.google.cloud.Service
 *  com.google.cloud.storage.Blob
 *  com.google.cloud.storage.Blob$BlobSourceOption
 *  com.google.cloud.storage.BlobId
 *  com.google.cloud.storage.BlobInfo
 *  com.google.cloud.storage.HttpMethod
 *  com.google.cloud.storage.Storage
 *  com.google.cloud.storage.Storage$BlobListOption
 *  com.google.cloud.storage.Storage$SignUrlOption
 *  com.google.cloud.storage.StorageException
 *  com.google.cloud.storage.StorageOptions
 *  com.google.cloud.storage.StorageOptions$Builder
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core.impl.gcs;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.impl.gcs.GoogleCloudStorageService;
import com.facebook.business.cloudbridge.infra.core.storage.CloudStorageService;
import com.google.api.gax.paging.Page;
import com.google.auth.Credentials;
import com.google.auth.oauth2.ServiceAccountCredentials;
import com.google.cloud.Service;
import com.google.cloud.storage.Blob;
import com.google.cloud.storage.BlobId;
import com.google.cloud.storage.BlobInfo;
import com.google.cloud.storage.HttpMethod;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageException;
import com.google.cloud.storage.StorageOptions;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003H\u0096@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0003H\u0096@\u00a2\u0006\u0002\u0010\u0012J\u001e\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u001bH\u0096@\u00a2\u0006\u0002\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/gcs/GoogleCloudStorageService;", "Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageService;", "bucketName", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "credentials", "tenantDirectory", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Ljava/lang/String;Ljava/lang/String;)V", "logger", "Lmu/KLogger;", "storage", "Lcom/google/cloud/storage/Storage;", "getTenantDirectory", "()Ljava/lang/String;", "deleteFile", "", "fileName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchFileStream", "Ljava/io/InputStream;", "generatePreSignedUploadUrl", "filePath", "expirationInMinutes", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listDirectory", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class GoogleCloudStorageService
implements CloudStorageService {
    @NotNull
    private final String bucketName;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final String tenantDirectory;
    @NotNull
    private final Storage storage;
    @NotNull
    private final KLogger logger;

    public GoogleCloudStorageService(@NotNull String bucketName, @NotNull CloudBridgeScopes scopes, @Nullable String credentials, @NotNull String tenantDirectory) {
        Intrinsics.checkNotNullParameter((Object)bucketName, (String)"bucketName");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)tenantDirectory, (String)"tenantDirectory");
        this.bucketName = bucketName;
        this.scopes = scopes;
        this.tenantDirectory = tenantDirectory;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
        CharSequence charSequence = credentials;
        if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) {
            Service service = StorageOptions.getDefaultInstance().getService();
            Intrinsics.checkNotNullExpressionValue((Object)service, (String)"getService(...)");
            this.storage = (Storage)service;
        } else {
            Object object;
            Object object2 = this;
            try {
                GoogleCloudStorageService $this$_init__u24lambda_u240 = object2;
                boolean bl = false;
                byte[] byArray = credentials.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
                object = Result.constructor-impl((Object)ServiceAccountCredentials.fromStream((InputStream)new ByteArrayInputStream(byArray)));
            }
            catch (Throwable bl) {
                object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
            }
            object2 = object;
            Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
            if (throwable != null) {
                Object e = object = throwable;
                boolean bl = false;
                this.logger.error((Throwable)e, (Function0)new Function0<Object>(credentials){
                    final /* synthetic */ String $credentials;
                    {
                        this.$credentials = $credentials;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Failed to create service credentials with input: " + this.$credentials;
                    }
                });
            }
            ResultKt.throwOnFailure((Object)object2);
            ServiceAccountCredentials serviceCredential2 = (ServiceAccountCredentials)object2;
            Service service = ((StorageOptions.Builder)StorageOptions.newBuilder().setCredentials((Credentials)serviceCredential2)).build().getService();
            Intrinsics.checkNotNullExpressionValue((Object)service, (String)"getService(...)");
            this.storage = (Storage)service;
        }
    }

    public /* synthetic */ GoogleCloudStorageService(String string, CloudBridgeScopes cloudBridgeScopes, String string2, String string3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            string3 = "";
        }
        this(string, cloudBridgeScopes, string2, string3);
    }

    @NotNull
    public String getTenantDirectory() {
        return this.tenantDirectory;
    }

    @Nullable
    public Object listDirectory(@NotNull Continuation<? super List<String>> $completion) throws StorageException {
        return this.scopes.runBlocking((Function0)new Function0<List<? extends String>>(this){
            final /* synthetic */ GoogleCloudStorageService this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            /*
             * WARNING - void declaration
             */
            public final List<String> invoke() {
                void $this$mapTo$iv$iv;
                Page page;
                if (((CharSequence)this.this$0.getTenantDirectory()).length() == 0) {
                    page = GoogleCloudStorageService.access$getStorage$p(this.this$0).list(GoogleCloudStorageService.access$getBucketName$p(this.this$0), new Storage.BlobListOption[0]);
                } else {
                    Storage.BlobListOption[] blobListOptionArray = new Storage.BlobListOption[]{Storage.BlobListOption.prefix((String)this.this$0.getTenantDirectory())};
                    page = GoogleCloudStorageService.access$getStorage$p(this.this$0).list(GoogleCloudStorageService.access$getBucketName$p(this.this$0), blobListOptionArray);
                }
                Page blobs = page;
                Iterable iterable = blobs.iterateAll();
                Intrinsics.checkNotNullExpressionValue((Object)iterable, (String)"iterateAll(...)");
                Iterable $this$map$iv = iterable;
                boolean $i$f$map = false;
                Iterable iterable2 = $this$map$iv;
                Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                boolean $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    void it;
                    Blob blob = (Blob)item$iv$iv;
                    Collection collection = destination$iv$iv;
                    boolean bl = false;
                    collection.add(it.getName());
                }
                return (List)destination$iv$iv;
            }
        }, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object fetchFileStream(@NotNull String var1_1, @NotNull Continuation<? super InputStream> $completion) throws StorageException {
        if (!($completion instanceof fetchFileStream.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ GoogleCloudStorageService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchFileStream(null, (Continuation<? super InputStream>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<InputStream>(this, (String)fileName){
                    final /* synthetic */ GoogleCloudStorageService this$0;
                    final /* synthetic */ String $fileName;
                    {
                        this.this$0 = $receiver;
                        this.$fileName = $fileName;
                        super(0);
                    }

                    public final InputStream invoke() {
                        return Channels.newInputStream((ReadableByteChannel)GoogleCloudStorageService.access$getStorage$p(this.this$0).get(BlobId.of((String)GoogleCloudStorageService.access$getBucketName$p(this.this$0), (String)this.$fileName)).reader(new Blob.BlobSourceOption[0]));
                    }
                }, (Continuation)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"runBlocking(...)");
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object deleteFile(@NotNull String fileName, @NotNull Continuation<? super Unit> $completion) throws StorageException {
        BlobId blobId = BlobId.of((String)this.bucketName, (String)fileName);
        Object object = this.scopes.runBlocking((Function0)new Function0<Boolean>(this, blobId){
            final /* synthetic */ GoogleCloudStorageService this$0;
            final /* synthetic */ BlobId $blobId;
            {
                this.this$0 = $receiver;
                this.$blobId = $blobId;
                super(0);
            }

            public final Boolean invoke() {
                return GoogleCloudStorageService.access$getStorage$p(this.this$0).delete(this.$blobId);
            }
        }, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object generatePreSignedUploadUrl(@NotNull String var1_1, long var2_2, @NotNull Continuation<? super String> $completion) throws StorageException {
        if (!($completion instanceof generatePreSignedUploadUrl.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ GoogleCloudStorageService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.generatePreSignedUploadUrl(null, 0L, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                fullPath = ((CharSequence)this.getTenantDirectory()).length() == 0 != false ? filePath : this.getTenantDirectory() + (String)filePath;
                blobId = BlobId.of((String)this.bucketName, (String)fullPath);
                blobInfo = BlobInfo.newBuilder((BlobId)blobId).build();
                $continuation.label = 1;
                v0 = this.scopes.runBlocking((Function0)new Function0<String>(this, blobInfo, (long)expirationInMinutes){
                    final /* synthetic */ GoogleCloudStorageService this$0;
                    final /* synthetic */ BlobInfo $blobInfo;
                    final /* synthetic */ long $expirationInMinutes;
                    {
                        this.this$0 = $receiver;
                        this.$blobInfo = $blobInfo;
                        this.$expirationInMinutes = $expirationInMinutes;
                        super(0);
                    }

                    public final String invoke() {
                        Storage.SignUrlOption[] signUrlOptionArray = new Storage.SignUrlOption[]{Storage.SignUrlOption.httpMethod((HttpMethod)HttpMethod.PUT), Storage.SignUrlOption.withV4Signature()};
                        return GoogleCloudStorageService.access$getStorage$p(this.this$0).signUrl(this.$blobInfo, this.$expirationInMinutes, TimeUnit.MINUTES, signUrlOptionArray).toString();
                    }
                }, (Continuation)$continuation);
                if (v0 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl23
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"runBlocking(...)");
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Storage access$getStorage$p(GoogleCloudStorageService $this) {
        return $this.storage;
    }

    public static final /* synthetic */ String access$getBucketName$p(GoogleCloudStorageService $this) {
        return $this.bucketName;
    }
}

