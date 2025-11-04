package com.helpdeskplus.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

@Document(indexName = "tickets")
public class Ticket {
    @Id
    private String id;
    private String title;
}

