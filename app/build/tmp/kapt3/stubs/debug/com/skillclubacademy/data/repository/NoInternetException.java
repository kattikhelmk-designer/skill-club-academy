package com.skillclubacademy.data.repository;

import com.skillclubacademy.data.Constants;
import com.skillclubacademy.data.remote.GalleryParser;
import com.skillclubacademy.data.remote.SkillClubApi;
import com.skillclubacademy.util.NetworkMonitor;
import kotlinx.coroutines.Dispatchers;
import javax.inject.Inject;
import javax.inject.Singleton;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/skillclubacademy/data/repository/NoInternetException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "app_debug"})
public final class NoInternetException extends java.lang.Exception {
    
    public NoInternetException() {
        super();
    }
}