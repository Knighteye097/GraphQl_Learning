package com.udemyCourse.graphQL.demoGraphQL.component.fake;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsQuery;
import com.netflix.graphql.dgs.InputArgument;
import com.netflix.dgs.codegen.generated.types.Cat;
import com.netflix.dgs.codegen.generated.types.Dog;
import com.netflix.dgs.codegen.generated.types.Pet;
import com.udemyCourse.graphQL.demoGraphQL.datasource.fake.FakePetDataSource;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@DgsComponent
public class FakePetDataResolver {

    @DgsQuery
    public List<Pet> pets(@InputArgument(name = "petFilter") Map<String, Object> petFilter) {
        if (petFilter == null || petFilter.get("petType") == null) {
            return FakePetDataSource.PET_LIST;
        }

        String petType = petFilter.get("petType").toString().trim();
        if (petType.equalsIgnoreCase("dog")) {
            return FakePetDataSource.PET_LIST.stream()
                    .filter(p -> p instanceof Dog)
                    .collect(Collectors.toList());
        } else if (petType.equalsIgnoreCase("cat")) {
            return FakePetDataSource.PET_LIST.stream()
                    .filter(p -> p instanceof Cat)
                    .collect(Collectors.toList());
        } else {
            return FakePetDataSource.PET_LIST;
        }
    }
}
