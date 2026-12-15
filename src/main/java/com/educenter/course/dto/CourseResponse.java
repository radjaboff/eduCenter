package com.educenter.course.dto;

import java.math.BigDecimal;

/** Kurs: chiquvchi ma'lumot. */
public record CourseResponse(Integer id, String name, BigDecimal price, Integer duration) {
}
