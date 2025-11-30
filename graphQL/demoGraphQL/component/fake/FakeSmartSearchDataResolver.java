package com.udemyCourse.graphQL.demoGraphQL.component.fake;

import com.netflix.dgs.codegen.generated.DgsConstants;
import com.netflix.dgs.codegen.generated.types.SmartSearchResult;
import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsData;
import com.netflix.graphql.dgs.InputArgument;
import com.udemyCourse.graphQL.demoGraphQL.datasource.fake.FakeBookDataSource;
import com.udemyCourse.graphQL.demoGraphQL.datasource.fake.FakeHelloDataSource;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@DgsComponent
public class FakeSmartSearchDataResolver {

    @DgsData(parentType = DgsConstants.QUERY_TYPE,
    field = DgsConstants.QUERY.SmartSearch)
    public List<SmartSearchResult> getSmartSearchResults(@InputArgument(name = "keyword") Optional<String> keyword) {
        var smartSearchList = new ArrayList<SmartSearchResult>();

        smartSearchList.addAll(FakeHelloDataSource.HELLO_LIST);
        smartSearchList.addAll(FakeBookDataSource.BOOK_LIST);

        return smartSearchList;
    }

}
