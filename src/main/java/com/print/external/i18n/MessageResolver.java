package com.print.external.i18n;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MessageResolver {

    private final MessageSource messageSource;

    public String getMessage(String key) {

        return messageSource.getMessage(key, null, LocaleContextHolder.getLocale());
    }
    
    public String getMessage(String key, Object... args) {

        return messageSource.getMessage(key, args, LocaleContextHolder.getLocale());
    }
    
}