package com.spring.QuoraApp.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(indexName = "questions")
public class QuestionElasticDocument {
    @Id
    private String id;
    @Field(type = FieldType.Text)
    private String content;
    @Field(type = FieldType.Text)
    private String title;

}
