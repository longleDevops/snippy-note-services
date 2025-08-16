package com.snippy.note;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SnippyNoteApplication {
    private static final Logger logger = LoggerFactory.getLogger(SnippyNoteApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(SnippyNoteApplication.class, args);

        logger.info("Application started successfully");
        logger.warn("This is a warning example");
        logger.error("This is an error example");
    }
}
