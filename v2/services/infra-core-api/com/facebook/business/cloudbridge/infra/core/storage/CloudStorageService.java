/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core.storage;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import java.io.InputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="This is an interface class.")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001:\u0001\u0014J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\tJ \u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u00a6@\u00a2\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012H\u00a6@\u00a2\u0006\u0002\u0010\u0013R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageService;", "", "tenantDirectory", "", "getTenantDirectory", "()Ljava/lang/String;", "deleteFile", "", "fileName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchFileStream", "Ljava/io/InputStream;", "generatePreSignedUploadUrl", "filePath", "expirationInMinutes", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listDirectory", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CloudStorageProvider", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public interface CloudStorageService {
    @NotNull
    public String getTenantDirectory();

    @Nullable
    public Object listDirectory(@NotNull Continuation<? super List<String>> var1);

    @Nullable
    public Object fetchFileStream(@NotNull String var1, @NotNull Continuation<? super InputStream> var2);

    @Nullable
    public Object deleteFile(@NotNull String var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object generatePreSignedUploadUrl(@NotNull String var1, long var2, @NotNull Continuation<? super String> var4);

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageService$CloudStorageProvider;", "", "(Ljava/lang/String;I)V", "S3", "GCS", "CENTRAILIZED", "UNSET", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
    public static final class CloudStorageProvider
    extends Enum<CloudStorageProvider> {
        public static final /* enum */ CloudStorageProvider S3 = new CloudStorageProvider();
        public static final /* enum */ CloudStorageProvider GCS = new CloudStorageProvider();
        public static final /* enum */ CloudStorageProvider CENTRAILIZED = new CloudStorageProvider();
        public static final /* enum */ CloudStorageProvider UNSET = new CloudStorageProvider();
        private static final /* synthetic */ CloudStorageProvider[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        public static CloudStorageProvider[] values() {
            return (CloudStorageProvider[])$VALUES.clone();
        }

        public static CloudStorageProvider valueOf(String value) {
            return Enum.valueOf(CloudStorageProvider.class, value);
        }

        @NotNull
        public static EnumEntries<CloudStorageProvider> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = cloudStorageProviderArray = new CloudStorageProvider[]{CloudStorageProvider.S3, CloudStorageProvider.GCS, CloudStorageProvider.CENTRAILIZED, CloudStorageProvider.UNSET};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object generatePreSignedUploadUrl$default(CloudStorageService cloudStorageService, String string, long l, Continuation continuation, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generatePreSignedUploadUrl");
            }
            if ((n & 2) != 0) {
                l = 60L;
            }
            return cloudStorageService.generatePreSignedUploadUrl(string, l, (Continuation<? super String>)continuation);
        }
    }
}

