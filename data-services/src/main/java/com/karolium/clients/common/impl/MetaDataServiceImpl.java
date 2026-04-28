package com.karolium.clients.common.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.karolium.clients.common.MetaDataService;
import com.karolium.config.tenant.context.TenantContext;
import com.karolium.dto.MetadataResponse;
import com.karolium.dto.MetadataSummaryResponse;
import com.karolium.exceptions.MetadataServiceException;
import com.karolium.util.enums.MetadataType;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class MetaDataServiceImpl implements MetaDataService {

    @Autowired
    private RestTemplate restTemplate;

    private static final String BASE_URL = "http://metadata-services/i/metadata";

    @Override
    public Map<String, Object> getByNameAndType(String name, MetadataType type) {

        String url = UriComponentsBuilder
                .fromUriString(BASE_URL + "/{name}/{type}")
                .buildAndExpand(name, type)
                .toUriString();

        try {

            MetadataResponse response = restTemplate.getForEntity(url, MetadataResponse.class).getBody();
            return response.definition();

        } catch (HttpStatusCodeException ex) {
            log.error("Fetch metadata by name and type failed: name={}, type={}, status={}, body={}",
                    name, type, ex.getStatusCode(), ex.getResponseBodyAsString(), ex);
            throw new MetadataServiceException("Failed to fetch metadata with name " + name, ex);
        }
    }

    @Override
    public List<MetadataSummaryResponse> getAllByType(MetadataType type, String tenantId) {

        String url = UriComponentsBuilder
            .fromUriString(BASE_URL + "/type/{type}")
            .buildAndExpand(type)
            .toUriString();

        try {

            if (null != tenantId) {
                TenantContext.setTenantId(tenantId);
                TenantContext.setUsername("system");
            }

            return restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<MetadataSummaryResponse>>() {}
            ).getBody();

        } catch (HttpStatusCodeException ex) {
            log.error("Fetch all metadata type failed: type={}, status={}, body={}",
                type, ex.getStatusCode(), ex.getResponseBodyAsString(), ex);
            throw new MetadataServiceException("Failed fetch all metadata with type " + type, ex);

        } finally {
            if (null != tenantId) {
                TenantContext.clear();
            }
        }
    }


}
