package com.skillclubacademy.data.repository;

import com.skillclubacademy.data.Constants;
import com.skillclubacademy.data.remote.GalleryParser;
import com.skillclubacademy.data.remote.SkillClubApi;
import com.skillclubacademy.util.NetworkMonitor;
import kotlinx.coroutines.Dispatchers;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002J\"\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\rH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0010"}, d2 = {"Lcom/skillclubacademy/data/repository/GalleryRepository;", "", "api", "Lcom/skillclubacademy/data/remote/SkillClubApi;", "parser", "Lcom/skillclubacademy/data/remote/GalleryParser;", "networkMonitor", "Lcom/skillclubacademy/util/NetworkMonitor;", "(Lcom/skillclubacademy/data/remote/SkillClubApi;Lcom/skillclubacademy/data/remote/GalleryParser;Lcom/skillclubacademy/util/NetworkMonitor;)V", "fallbackImages", "", "", "fetchGalleryImages", "Lkotlin/Result;", "fetchGalleryImages-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class GalleryRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.skillclubacademy.data.remote.SkillClubApi api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.skillclubacademy.data.remote.GalleryParser parser = null;
    @org.jetbrains.annotations.NotNull()
    private final com.skillclubacademy.util.NetworkMonitor networkMonitor = null;
    
    @javax.inject.Inject()
    public GalleryRepository(@org.jetbrains.annotations.NotNull()
    com.skillclubacademy.data.remote.SkillClubApi api, @org.jetbrains.annotations.NotNull()
    com.skillclubacademy.data.remote.GalleryParser parser, @org.jetbrains.annotations.NotNull()
    com.skillclubacademy.util.NetworkMonitor networkMonitor) {
        super();
    }
    
    private final java.util.List<java.lang.String> fallbackImages() {
        return null;
    }
}