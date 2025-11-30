package com.udemyCourse.graphQL.demoGraphQL.datasource.fake;


import com.netflix.dgs.codegen.generated.types.Address;
import com.netflix.dgs.codegen.generated.types.Author;
import com.netflix.dgs.codegen.generated.types.Book;
import com.netflix.dgs.codegen.generated.types.ReleaseHistory;
import jakarta.annotation.PostConstruct;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class FakeBookDataSource {

    @Autowired
    Faker faker;

    public static final List<Book> BOOK_LIST = new ArrayList<>();

    private List<Address> generateAddresses() {
        List<Address> addresses = new ArrayList<>();
        for(int i=0; i<5; i++) {
            addresses.add(new Address.Builder()
                    .street(faker.address().streetAddress())
                    .city(faker.address().city())
                    .country(faker.address().country())
                    .zipCode(faker.address().zipCode())
                    .build());
        }

        return addresses;
    }

    private Author getFakeAuthor(List<Address> addresses) {
        return new Author.Builder()
                .name(faker.book().author())
                .originCountry(faker.country().name())
                .addresses(addresses)
                .build();
    }

    private ReleaseHistory getFakeReleaseHistory() {
        return new ReleaseHistory.Builder()
                .year(faker.number().numberBetween(1900, 2023))
                .printedEdition(faker.bool().bool())
                .releaseCountry(faker.country().name())
                .build();
    }

    @PostConstruct
    private void initBookList() {
        for(int i=0; i<20; i++) {
            List<Address> addresses = generateAddresses();

            Author author = getFakeAuthor(addresses);

            ReleaseHistory releaseHistory = getFakeReleaseHistory();

            BOOK_LIST.add(new Book.Builder()
                    .title(faker.book().title())
                    .publisher(faker.book().publisher())
                    .author(author)
                    .released(releaseHistory)
                    .build());
        }
    }
}
