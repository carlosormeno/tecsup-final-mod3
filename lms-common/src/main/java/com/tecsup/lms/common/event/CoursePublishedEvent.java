package com.tecsup.lms.common.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CoursePublishedEvent extends DomainEvent {

    private String courseId;
    private String title;

    @Override
    public String getKey() {
        return courseId;
    }
}
