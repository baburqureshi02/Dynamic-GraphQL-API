package com.consumer.consumerApi.config;

import com.consumer.consumerApi.controller.CustomerDataFetcher;
import com.consumer.consumerApi.dto.CustomerSearchCriteria;
import com.fasterxml.jackson.databind.ObjectMapper;
import graphql.GraphQL;
import graphql.schema.GraphQLSchema;
import graphql.schema.idl.RuntimeWiring;
import graphql.schema.idl.SchemaGenerator;
import graphql.schema.idl.SchemaParser;
import graphql.schema.idl.TypeDefinitionRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Map;

@Configuration
public class GraphQLConfig {

    @Value("classpath:graphql/schema.graphqls")
    private Resource schemaResource;

    @Autowired
    private CustomerDataFetcher customerDataFetcher;

    @Autowired
    private ObjectMapper objectMapper;

    @Bean
    public GraphQL graphQL() throws IOException {
        TypeDefinitionRegistry typeRegistry = new SchemaParser().parse(new InputStreamReader(schemaResource.getInputStream()));

        RuntimeWiring runtimeWiring = RuntimeWiring.newRuntimeWiring()
                .type("Query", builder ->
                        builder.dataFetcher("findCustomers", dataFetchingEnvironment -> {
                            Map<String, Object> criteriaMap = dataFetchingEnvironment.getArgument("criteria");
                            CustomerSearchCriteria criteria = objectMapper.convertValue(criteriaMap, CustomerSearchCriteria.class);
                            return customerDataFetcher.findCustomers(criteria);
                        })
                )
                .build();

        SchemaGenerator schemaGenerator = new SchemaGenerator();
        GraphQLSchema graphQLSchema = schemaGenerator.makeExecutableSchema(typeRegistry, runtimeWiring);

        return GraphQL.newGraphQL(graphQLSchema).build();
    }
}