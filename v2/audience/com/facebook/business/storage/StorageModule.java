/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.Binds
 *  dagger.Module
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.storage;

import com.facebook.business.storage.daos.impl.StorageTableCreatorImpl;
import com.facebook.business.storage.daos.interfaces.StorageTableCreator;
import dagger.Binds;
import dagger.Module;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/storage/StorageModule;", "", "provideStorageTableCreator", "Lcom/facebook/business/storage/daos/interfaces/StorageTableCreator;", "impl", "Lcom/facebook/business/storage/daos/impl/StorageTableCreatorImpl;", "signals.cloudbridge.v2.audience.jar-java17"})
public interface StorageModule {
    @Binds
    @Singleton
    @NotNull
    public StorageTableCreator provideStorageTableCreator(@NotNull StorageTableCreatorImpl var1);
}

