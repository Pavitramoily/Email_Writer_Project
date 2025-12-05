package com.email.writer_app;

import lombok.Data;

@Data
public class EmailRequest {
    private String emailContent;
    private String tone;
}

