package com.le.source_code_springboot_project.configuration;

import org.springframework.http.MediaType;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.accept.ContentNegotiationStrategy;
import org.springframework.web.context.request.NativeWebRequest;

import java.util.List;

/**
 * @author 张佳乐
 * @version 1.0.0
 * @date 2024/3/27  9:52
 */
public class ContextNegotiationConfig implements ContentNegotiationStrategy {
    @Override
    public List<MediaType> resolveMediaTypes(NativeWebRequest webRequest) throws HttpMediaTypeNotAcceptableException {
        return null;
    }
}
