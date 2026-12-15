package com.educenter.course.mapper;

import com.educenter.course.dto.CourseRequest;
import com.educenter.course.dto.CourseResponse;
import com.educenter.course.entity.Course;
import org.springframework.stereotype.Component;

/** Course entity va DTO o'rtasida o'giradi. */
@Component
public class CourseMapper {

      public Course toEntity(CourseRequest request){
          return Course.builder()
                  .name(request.name())
                  .price(request.price())
                  .durationMonths(request.duration())
                  .build();
      }


      public CourseResponse toResponse(Course course){
        return new CourseResponse(
                course.getId(),
                course.getName(),
                course.getPrice(),
                course.getDurationMonths()
        );
      }

}
