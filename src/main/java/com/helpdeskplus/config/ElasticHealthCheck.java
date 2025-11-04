package com.helpdeskplus.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchTemplate;
import org.springframework.stereotype.Component;

import com.helpdeskplus.model.Ticket;

import jakarta.annotation.PostConstruct;

@Component
public class ElasticHealthCheck {

    @Autowired
    private ElasticsearchTemplate elasticsearchTemplate;

    @PostConstruct
    public void checkConnection() {
        try {
        	var ops= elasticsearchTemplate.indexOps(Ticket.class);
        	System.out.println("✅ Elasticsearch conectado, índice 'tickets' existe? " + ops.exists());
        } catch (Exception e) {
            System.err.println("❌ Falha ao conectar ao Elasticsearch: " + e.getMessage());
        }
    }
}
