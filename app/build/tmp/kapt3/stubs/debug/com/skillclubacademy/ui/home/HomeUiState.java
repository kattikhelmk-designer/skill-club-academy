package com.skillclubacademy.ui.home;

import androidx.lifecycle.ViewModel;
import com.skillclubacademy.data.model.AcademyStats;
import com.skillclubacademy.data.model.Branch;
import com.skillclubacademy.data.model.Course;
import com.skillclubacademy.data.model.Testimonial;
import com.skillclubacademy.data.repository.HomeRepository;
import com.skillclubacademy.util.NetworkMonitor;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0002\u0010\u0013J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0010H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u00c6\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u00c6\u0003J\t\u0010\'\u001a\u00020\u0010H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003J\u0083\u0001\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u00c6\u0001J\u0013\u0010*\u001a\u00020\u00032\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010,\u001a\u00020-H\u00d6\u0001J\t\u0010.\u001a\u00020\u0010H\u00d6\u0001R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015\u00a8\u0006/"}, d2 = {"Lcom/skillclubacademy/ui/home/HomeUiState;", "", "isLoading", "", "isRefreshing", "isOnline", "stats", "Lcom/skillclubacademy/data/model/AcademyStats;", "testimonials", "", "Lcom/skillclubacademy/data/model/Testimonial;", "coursesPreview", "Lcom/skillclubacademy/data/model/Course;", "branchesPreview", "Lcom/skillclubacademy/data/model/Branch;", "newsletterEmail", "", "newsletterMessage", "error", "(ZZZLcom/skillclubacademy/data/model/AcademyStats;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBranchesPreview", "()Ljava/util/List;", "getCoursesPreview", "getError", "()Ljava/lang/String;", "()Z", "getNewsletterEmail", "getNewsletterMessage", "getStats", "()Lcom/skillclubacademy/data/model/AcademyStats;", "getTestimonials", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class HomeUiState {
    private final boolean isLoading = false;
    private final boolean isRefreshing = false;
    private final boolean isOnline = false;
    @org.jetbrains.annotations.NotNull()
    private final com.skillclubacademy.data.model.AcademyStats stats = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.skillclubacademy.data.model.Testimonial> testimonials = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.skillclubacademy.data.model.Course> coursesPreview = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.skillclubacademy.data.model.Branch> branchesPreview = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String newsletterEmail = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String newsletterMessage = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    
    public HomeUiState(boolean isLoading, boolean isRefreshing, boolean isOnline, @org.jetbrains.annotations.NotNull()
    com.skillclubacademy.data.model.AcademyStats stats, @org.jetbrains.annotations.NotNull()
    java.util.List<com.skillclubacademy.data.model.Testimonial> testimonials, @org.jetbrains.annotations.NotNull()
    java.util.List<com.skillclubacademy.data.model.Course> coursesPreview, @org.jetbrains.annotations.NotNull()
    java.util.List<com.skillclubacademy.data.model.Branch> branchesPreview, @org.jetbrains.annotations.NotNull()
    java.lang.String newsletterEmail, @org.jetbrains.annotations.Nullable()
    java.lang.String newsletterMessage, @org.jetbrains.annotations.Nullable()
    java.lang.String error) {
        super();
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    public final boolean isRefreshing() {
        return false;
    }
    
    public final boolean isOnline() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.skillclubacademy.data.model.AcademyStats getStats() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.skillclubacademy.data.model.Testimonial> getTestimonials() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.skillclubacademy.data.model.Course> getCoursesPreview() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.skillclubacademy.data.model.Branch> getBranchesPreview() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getNewsletterEmail() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getNewsletterMessage() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    public HomeUiState() {
        super();
    }
    
    public final boolean component1() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component10() {
        return null;
    }
    
    public final boolean component2() {
        return false;
    }
    
    public final boolean component3() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.skillclubacademy.data.model.AcademyStats component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.skillclubacademy.data.model.Testimonial> component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.skillclubacademy.data.model.Course> component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.skillclubacademy.data.model.Branch> component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.skillclubacademy.ui.home.HomeUiState copy(boolean isLoading, boolean isRefreshing, boolean isOnline, @org.jetbrains.annotations.NotNull()
    com.skillclubacademy.data.model.AcademyStats stats, @org.jetbrains.annotations.NotNull()
    java.util.List<com.skillclubacademy.data.model.Testimonial> testimonials, @org.jetbrains.annotations.NotNull()
    java.util.List<com.skillclubacademy.data.model.Course> coursesPreview, @org.jetbrains.annotations.NotNull()
    java.util.List<com.skillclubacademy.data.model.Branch> branchesPreview, @org.jetbrains.annotations.NotNull()
    java.lang.String newsletterEmail, @org.jetbrains.annotations.Nullable()
    java.lang.String newsletterMessage, @org.jetbrains.annotations.Nullable()
    java.lang.String error) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}