/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.storage.StorageModule
 *  dagger.Binds
 *  dagger.Module
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.pltv;

import com.facebook.business.pltv.daos.impl.PltvDaoImpl;
import com.facebook.business.pltv.daos.impl.PltvServiceImpl;
import com.facebook.business.pltv.daos.interfaces.PltvDao;
import com.facebook.business.pltv.daos.interfaces.PltvService;
import com.facebook.business.storage.StorageModule;
import dagger.Binds;
import dagger.Module;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Module(includes={StorageModule.class})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'\u00a8\u0006\t"}, d2={"Lcom/facebook/business/pltv/PltvModule;", "", "providePltvDao", "Lcom/facebook/business/pltv/daos/interfaces/PltvDao;", "impl", "Lcom/facebook/business/pltv/daos/impl/PltvDaoImpl;", "providePltvService", "Lcom/facebook/business/pltv/daos/interfaces/PltvService;", "Lcom/facebook/business/pltv/daos/impl/PltvServiceImpl;", "signals.cloudbridge.v2.pltv.jar-java17"})
public interface PltvModule {
    @Binds
    @Singleton
    @NotNull
    public PltvService providePltvService(@NotNull PltvServiceImpl var1);

    @Binds
    @Singleton
    @NotNull
    public PltvDao providePltvDao(@NotNull PltvDaoImpl var1);
}

