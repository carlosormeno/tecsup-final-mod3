package com.tecsup.lms.common.event;

public final class KafkaTopics {

    private KafkaTopics() {}

    public static final String COURSE_EVENTS    = "lms.course.events";
    public static final String ENROLLMENT_EVENTS = "lms.enrollment.events";
    public static final String PAYMENT_EVENTS   = "lms.payment.events";
}
