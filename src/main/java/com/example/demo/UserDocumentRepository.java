package com.example.demo;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;


/**
 * UserDocument의 id의 타입과 동일하게 써줘야함 String
 */
public interface UserDocumentRepository extends ElasticsearchRepository<UserDocument, String> {
}
