package com.skillclubacademy.data.repository;

import com.skillclubacademy.data.model.AcademyStats;
import com.skillclubacademy.data.model.Testimonial;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bJ\u0006\u0010\f\u001a\u00020\rJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lcom/skillclubacademy/data/repository/HomeRepository;", "", "courseRepository", "Lcom/skillclubacademy/data/repository/CourseRepository;", "branchRepository", "Lcom/skillclubacademy/data/repository/BranchRepository;", "(Lcom/skillclubacademy/data/repository/CourseRepository;Lcom/skillclubacademy/data/repository/BranchRepository;)V", "getBranchesPreview", "", "Lcom/skillclubacademy/data/model/Branch;", "getCoursesPreview", "Lcom/skillclubacademy/data/model/Course;", "getStats", "Lcom/skillclubacademy/data/model/AcademyStats;", "getTestimonials", "Lcom/skillclubacademy/data/model/Testimonial;", "app_debug"})
public final class HomeRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.skillclubacademy.data.repository.CourseRepository courseRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.skillclubacademy.data.repository.BranchRepository branchRepository = null;
    
    @javax.inject.Inject()
    public HomeRepository(@org.jetbrains.annotations.NotNull()
    com.skillclubacademy.data.repository.CourseRepository courseRepository, @org.jetbrains.annotations.NotNull()
    com.skillclubacademy.data.repository.BranchRepository branchRepository) {
        super();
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
}