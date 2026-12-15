package com.educenter.lesson.dto;

/** Dars: kiruvchi ma'lumot. */
public record LessonRequest(
        String topic,
        String body,
        boolean started
) {
}
