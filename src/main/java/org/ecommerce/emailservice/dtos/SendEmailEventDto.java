package org.ecommerce.emailservice.dtos;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SendEmailEventDto {
    private String to;
    private String from;
    private String subject;
    private String body;
}
