package com.educenter.course.dto;

import java.math.BigDecimal;

/** Kurs: kiruvchi ma'lumot. */
public record CourseRequest(String name, BigDecimal price, Integer duration) {
}
