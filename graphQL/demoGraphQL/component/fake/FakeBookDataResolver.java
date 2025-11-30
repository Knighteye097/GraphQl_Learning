package com.udemyCourse.graphQL.demoGraphQL.component.fake;

import com.netflix.dgs.codegen.generated.DgsConstants;
import com.netflix.dgs.codegen.generated.types.Book;
import com.netflix.dgs.codegen.generated.types.ReleaseHistoryInput;
import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsData;
import com.netflix.graphql.dgs.InputArgument;
import com.udemyCourse.graphQL.demoGraphQL.datasource.fake.FakeBookDataSource;
import graphql.schema.DataFetchingEnvironment;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@DgsComponent
public class FakeBookDataResolver {

    // So if DgsQuery is used then method should match else we can use DgsData to map any method to any query
    @DgsData(parentType = "Query", field = "books")
    public List<Book> books(@InputArgument(name = "author") Optional<String> authorNameRequest) {

        String authorName = authorNameRequest.orElse("");
        List<Book> books = FakeBookDataSource.BOOK_LIST;

        if(authorName.isEmpty()){
            return books;
        }

        return books.stream()
                .filter(book -> book.getAuthor().getName().equalsIgnoreCase(authorName))
                .collect(Collectors.toList());
    }

    @DgsData(
            parentType = DgsConstants.QUERY_TYPE,
            field = DgsConstants.QUERY.BooksByRelease
    )
    public List<Book> getBooksByRelease(DataFetchingEnvironment dataFetchingEnvironment) {

        var releaseMap = (Map<String, Object>) dataFetchingEnvironment.getArgument("releaseInput");
        assert releaseMap != null;

        var releaseInput = ReleaseHistoryInput.newBuilder()
                .year((Integer) releaseMap.get(DgsConstants.RELEASEHISTORYINPUT.Year))
                .printedEdition((Boolean) releaseMap.get(DgsConstants.RELEASEHISTORYINPUT.PrintedEdition))
                .build();

        return FakeBookDataSource.BOOK_LIST.stream()
                .filter(book -> matchesReleaseHistory(book, releaseInput))
                .collect(Collectors.toList());
    }

    private boolean matchesReleaseHistory(Book book, ReleaseHistoryInput releaseInput) {
        var bookHistory = book.getReleased();
        if (releaseInput.getYear() != 0 && bookHistory.getYear() != releaseInput.getYear()) {
            return false;
        }
        if (releaseInput.getPrintedEdition() != null && bookHistory.getPrintedEdition() != releaseInput.getPrintedEdition()) {
            return false;
        }
        return true;
    }

}
