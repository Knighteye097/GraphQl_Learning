package com.udemyCourse.graphQL.demoGraphQL.datasource.fake;


import com.netflix.dgs.codegen.generated.types.Hello;
import jakarta.annotation.PostConstruct;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class FakeHelloDataSource {
    @Autowired
    Faker faker;

    public static final List<Hello> HELLO_LIST = new ArrayList<>();

    @PostConstruct
    private void initHelloList() {
        for (int i = 0; i < 20; i++) {
            HELLO_LIST.add(new Hello.Builder()
                    .text(faker.company().name())
                    .randomNumber(faker.random().nextInt(5000))
                    .build());
        }
    }
}
