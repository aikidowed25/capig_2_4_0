/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core.storage;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.storage.CloudStorageService;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="This is an interface class.")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007H&\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageServiceFactory;", "", "createCloudStorageService", "Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageService;", "provider", "Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageService$CloudStorageProvider;", "bucketName", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "credentials", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public interface CloudStorageServiceFactory {
    @NotNull
    public CloudStorageService createCloudStorageService(@NotNull CloudStorageService.CloudStorageProvider var1, @NotNull String var2, @NotNull CloudBridgeScopes var3, @Nullable String var4);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ CloudStorageService createCloudStorageService$default(CloudStorageServiceFactory cloudStorageServiceFactory, CloudStorageService.CloudStorageProvider cloudStorageProvider, String string, CloudBridgeScopes cloudBridgeScopes, String string2, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createCloudStorageService");
            }
            if ((n & 8) != 0) {
                string2 = null;
            }
            return cloudStorageServiceFactory.createCloudStorageService(cloudStorageProvider, string, cloudBridgeScopes, string2);
        }
    }
}

